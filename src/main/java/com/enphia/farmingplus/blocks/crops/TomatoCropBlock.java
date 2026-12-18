package com.enphia.farmingplus.blocks.crops;

import com.enphia.farmingplus.blocks.ModBlocks;
import com.enphia.farmingplus.components.ModComponents;
import com.enphia.farmingplus.items.ModItems;
import com.mojang.serialization.MapCodec;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.CropBlock;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemConvertible;
import net.minecraft.item.ItemStack;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.BooleanProperty;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;

public class TomatoCropBlock extends CropBlock {
	public TomatoCropBlock(Settings settings) {
		super(settings);
		setDefaultState(getDefaultState().with(WATERED, false));
	}

	private static final int PRUNED_AGE = 5;
	private static final int PRUNE_DROPS = 5;
	private static final int WATERING_BONUS = 1;
	public static final int PRUNE_BREAK_CHANCE = 8;

	public static final BooleanProperty WATERED = BooleanProperty.of("watered");

	private boolean isInPlanter(World world, BlockPos pos) {
		return world.getBlockState(pos.down()).isOf(ModBlocks.PLANTER);
	}

	private boolean breaksCrop(World world) {
		return world.random.nextInt(PRUNE_BREAK_CHANCE) == 0;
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
	}

	@Override
	protected void randomTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
		boolean wasWatered = state.get(WATERED);
		super.randomTick(state, world, pos, random);
		if (world.getBlockState(pos).isOf(this) && wasWatered){
			world.setBlockState(pos, world.getBlockState(pos).with(WATERED, true));
		}
	}

	@Override
	protected ItemConvertible getSeedsItem() {
		return ModItems.TOMATO_SEEDS;
	}

	@Override
	protected boolean canPlantOnTop(BlockState floor, BlockView world, BlockPos pos) {
		if (floor.isOf(ModBlocks.PLANTER)) {
			return true;
		}

		return super.canPlantOnTop(floor, world, pos);
	}

	@Override
	protected ActionResult onUseWithItem(ItemStack stack, BlockState state, World world, BlockPos pos, PlayerEntity player, Hand hand, BlockHitResult hit) {
		if (stack.isOf(ModItems.PRUNING_SHEARS) && this.isMature(state) && isInPlanter(world, pos)) {
			if (!world.isClient()) {
				Block.dropStack(world, pos, new ItemStack(ModItems.TOMATO, PRUNE_DROPS));
				if (state.get(WATERED)) Block.dropStack(world, pos, new ItemStack(ModItems.TOMATO, WATERING_BONUS));
				if (breaksCrop(world)) {
					world.setBlockState(pos, Blocks.AIR.getDefaultState());
				} else {
					world.setBlockState(pos, state.with(AGE, PRUNED_AGE).with(WATERED, false));
				}
			}
			stack.damage(1, player, hand);
			return ActionResult.SUCCESS;
		}

		if (isInPlanter(world, pos) && stack.isOf(ModItems.WATERING_CAN) && !state.get(WATERED) && stack.getOrDefault(ModComponents.WATER_LEVEL, 0) > 0) {
			if (!world.isClient()) {
				world.setBlockState(pos, state.with(WATERED, true));
				stack.set(ModComponents.WATER_LEVEL, stack.getOrDefault(ModComponents.WATER_LEVEL, 0) - 1);
			}
			return ActionResult.SUCCESS;
		}

		return super.onUseWithItem(stack, state, world, pos, player, hand, hit);
	}

	// Codec
	public static final MapCodec<TomatoCropBlock> CODEC = createCodec(TomatoCropBlock::new);

	@Override
	public MapCodec<? extends CropBlock> getCodec() {
		return CODEC;
	}
}
