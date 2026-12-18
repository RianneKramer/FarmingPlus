package com.enphia.farmingplus.blocks.crops;

import com.enphia.farmingplus.blocks.ModBlocks;
import com.enphia.farmingplus.items.ModItems;
import com.mojang.serialization.MapCodec;
import net.minecraft.block.BlockState;
import net.minecraft.block.CropBlock;
import net.minecraft.item.ItemConvertible;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.BlockView;

public class TomatoCropBlock extends CropBlock {
	public TomatoCropBlock(Settings settings) {
		super(settings);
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

	// Codec
	public static final MapCodec<TomatoCropBlock> CODEC = createCodec(TomatoCropBlock::new);

	@Override
	public MapCodec<? extends CropBlock> getCodec() {
		return CODEC;
	}
}
