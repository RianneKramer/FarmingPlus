package com.enphia.farmingplus.blocks.crops;

import com.enphia.farmingplus.blocks.ModBlocks;
import com.enphia.farmingplus.blocks.custom.PlanterBlock;
import com.enphia.farmingplus.components.ModComponents;
import com.enphia.farmingplus.items.ModItems;
import net.minecraft.block.*;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.BooleanProperty;
import net.minecraft.text.Text;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;

public abstract class PlanterCropBlock extends CropBlock {
	public static final BooleanProperty WATERED = BooleanProperty.of("watered");
	public static final int PRUNE_BREAK_CHANCE = 8;

	protected static final int PRUNED_AGE = 5;
	protected static final int PRUNE_DROPS = 5;
	protected static final int WATERING_BONUS = 1;

	protected static final int FERTILIZER_MULTIPLIER = 2;

	protected PlanterCropBlock(Settings settings) {
		super(settings);
		setDefaultState(getDefaultState().with(WATERED, false));
	}

	protected abstract Item getHarvestItem();

	protected boolean breaksCrop(World world) {
		return world.random.nextInt(PRUNE_BREAK_CHANCE) == 0;
	}

	protected boolean isInPlanter(World world, BlockPos pos) {
		return world.getBlockState(pos.down()).isOf(ModBlocks.PLANTER);
	}

	protected boolean isFertilized(World world, BlockPos pos) {
		return isInPlanter(world, pos) && world.getBlockState(pos.down()).get(PlanterBlock.FERTILIZED);
	}

	// The fertilizer is used up when the crop ripens.
	protected void useUpFertilizer(World world, BlockPos pos) {
		BlockState after = world.getBlockState(pos);
		if (isFertilized(world, pos) && after.isOf(this) && isMature(after)) {
			world.setBlockState(pos.down(), world.getBlockState(pos.down()).with(PlanterBlock.FERTILIZED, false));
		}
	}

	protected boolean allowsFarmland() {
		return false;
	}

	protected boolean isOnHydratedFarmland(World world, BlockPos pos) {
		BlockState blockBelow = world.getBlockState(pos.down());
		return blockBelow.isOf(Blocks.FARMLAND) && blockBelow.get(FarmlandBlock.MOISTURE) == FarmlandBlock.MAX_MOISTURE;
	}

	@Override
	protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
		super.appendProperties(builder);
		builder.add(WATERED);
	}

	@Override
	public void applyGrowth(World world, BlockPos pos, BlockState state) {
		boolean wasWatered = state.get(WATERED);

		super.applyGrowth(world, pos, state);
		if (world.getBlockState(pos).isOf(this) && wasWatered){
			world.setBlockState(pos, world.getBlockState(pos).with(WATERED, true));
		}

		useUpFertilizer(world, pos);
	}

	@Override
	protected void randomTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
		int attempts = isFertilized(world, pos) ? FERTILIZER_MULTIPLIER : 1;

		for (int i = 0; i < attempts; i++) {
			// The first attempt may have changed or removed the crop, so always read the current state.
			BlockState current = world.getBlockState(pos);
			if (!current.isOf(this)) {
				return;
			}
			boolean wasWatered = current.get(WATERED);
			super.randomTick(current, world, pos, random);

			// withAge() inside super rebuilds the state and wipes WATERED, so put it back after every attempt.
			BlockState grown = world.getBlockState(pos);
			if (wasWatered && grown.isOf(this)) {
				world.setBlockState(pos, grown.with(WATERED, true));
			}
		}

		BlockState afterLoopState = world.getBlockState(pos);
		if (afterLoopState.isOf(this) && isOnHydratedFarmland(world, pos) && !afterLoopState.get(WATERED)) {
			world.setBlockState(pos, afterLoopState.with(WATERED, true));
		}

		useUpFertilizer(world, pos);
	}


	@Override
	protected boolean canPlantOnTop(BlockState floor, BlockView world, BlockPos pos) {
		if (floor.isOf(ModBlocks.PLANTER)) {
			return true;
		}
		if (allowsFarmland()) {
			return super.canPlantOnTop(floor, world, pos);
		}
		return false;
	}

	@Override
	protected ActionResult onUseWithItem(ItemStack stack, BlockState state, World world, BlockPos pos, PlayerEntity player, Hand hand, BlockHitResult hit) {
		if (!isInPlanter(world, pos)) {
			return super.onUseWithItem(stack, state, world, pos, player, hand, hit);
		}

		if (world.isClient()) {
			return ActionResult.SUCCESS;
		}

		if (stack.isOf(ModItems.PRUNING_SHEARS) && this.isMature(state)) {
			boolean wasWatered = state.get(WATERED);
			Block.dropStack(world, pos, new ItemStack(getHarvestItem(), PRUNE_DROPS));
			if (world.getBlockState(pos).isOf(this) && wasWatered) {
				Block.dropStack(world, pos, new ItemStack(getHarvestItem(), WATERING_BONUS));
			}
			if (breaksCrop(world)) {
				world.setBlockState(pos, Blocks.AIR.getDefaultState());
			} else {
				world.setBlockState(pos, state.with(AGE, PRUNED_AGE).with(WATERED, false));
			}
			stack.damage(1, player, hand);
			return ActionResult.SUCCESS;
		}

		if (stack.isOf(ModItems.WATERING_CAN)) {
			if (stack.getOrDefault(ModComponents.WATER_LEVEL, 0) == 0) {
				player.sendMessage(Text.translatable("farmingplus.message.is_empty", stack.getName()), true);
				return ActionResult.SUCCESS;
			}

			if (state.get(WATERED)) {
				player.sendMessage(Text.translatable("farmingplus.message.already_watered", this.getName()), true);
				return ActionResult.SUCCESS;
			}
			world.setBlockState(pos, state.with(WATERED, true));
			stack.set(ModComponents.WATER_LEVEL, stack.getOrDefault(ModComponents.WATER_LEVEL, 0) - 1);
			if (world instanceof ServerWorld serverWorld) {
				serverWorld.spawnParticles(ParticleTypes.SPLASH,
						pos.getX() + .5, pos.getY() + 0.5F, pos.getZ() + .5,
						10,
						0.5F, 0.1F, 0.5F,
						0.0F);
			}
			return ActionResult.SUCCESS;
		}
		return super.onUseWithItem(stack, state, world, pos, player, hand, hit);
	}
}
