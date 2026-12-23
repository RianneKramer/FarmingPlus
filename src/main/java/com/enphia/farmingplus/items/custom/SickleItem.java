package com.enphia.farmingplus.items.custom;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.CropBlock;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Hand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

import java.util.ArrayList;
import java.util.List;

public class SickleItem extends Item {
	public SickleItem(Settings settings) {
		super(settings);
	}

	private boolean isOnFarmland(World world, BlockPos pos) {
		return world.getBlockState(pos.down()).isOf(Blocks.FARMLAND);
	}

	@Override
	public boolean canMine(ItemStack stack, BlockState state, World world, BlockPos pos, LivingEntity user) {
		return state.getBlock() instanceof CropBlock cropBlock && cropBlock.isMature(state) && isOnFarmland(world, pos);
	}

	@Override
	public float getMiningSpeed(ItemStack stack, BlockState state) {
		if (state.getBlock() instanceof CropBlock cropBlock && cropBlock.isMature(state)) {
			return super.getMiningSpeed(stack, state);
		}
		return 0F;
	}

	@Override
	public boolean postMine(ItemStack stack, World world, BlockState state, BlockPos pos, LivingEntity miner) {
		// Get all positions around the block
		List<BlockPos> positions = new ArrayList<>();
		for (int x = -1; x <= 1; x++) {
			for (int z = -1; z <= 1; z++) {
				positions.add(pos.add(x, 0, z));
			}
		}

		int damageCount = 1;

		// Check if the block is a crop and if it is mature
		if (!(state.getBlock() instanceof CropBlock cropBlock) || !cropBlock.isMature(state) || !isOnFarmland(world, pos)) return super.postMine(stack, world, state, pos, miner);

		// Break all crops around the block
		for (BlockPos pos2 : positions) {
			if (!isOnFarmland(world, pos2)) continue;
			BlockState neighborState = world.getBlockState(pos2);

			if (neighborState.getBlock() instanceof CropBlock neighborCropBlock && neighborCropBlock.isMature(neighborState)) {
				Block.dropStacks(neighborState, world, pos2, null, miner, stack);
				world.breakBlock(pos2, false);
				damageCount++;
			}
		}

		stack.damage(damageCount, miner, Hand.MAIN_HAND);

		return super.postMine(stack, world, state, pos, miner);
	}
}
