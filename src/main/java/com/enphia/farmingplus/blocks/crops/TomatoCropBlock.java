package com.enphia.farmingplus.blocks.crops;

import com.enphia.farmingplus.FarmingPlus;
import com.enphia.farmingplus.blocks.ModBlocks;
import com.enphia.farmingplus.items.ModItems;
import com.mojang.serialization.MapCodec;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.CropBlock;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemConvertible;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;

public class TomatoCropBlock extends CropBlock {
	public TomatoCropBlock(Settings settings) {
		super(settings);
	}

	private static final int PRUNED_AGE = 5;
	private static final int PRUNE_DROPS = 5;
	public static final int PRUNE_BREAK_CHANCE = 8;

	private boolean isInPlanter(World world, BlockPos pos) {
		return world.getBlockState(pos.down()).isOf(ModBlocks.PLANTER);
	}

	private boolean breaksCrop(World world) {
		return world.random.nextInt(PRUNE_BREAK_CHANCE) == 0;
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
				if (breaksCrop(world)) {
					world.setBlockState(pos, Blocks.AIR.getDefaultState());
				} else {
					world.setBlockState(pos, state.with(AGE, PRUNED_AGE));
				}
			}
			stack.damage(1, player, hand);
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
