package com.enphia.farmingplus.blocks.crops;

import com.enphia.farmingplus.items.ModItems;
import com.mojang.serialization.MapCodec;
import net.minecraft.block.CropBlock;
import net.minecraft.item.ItemConvertible;

public class TomatoCropBlock extends CropBlock {
	public TomatoCropBlock(Settings settings) {
		super(settings);
	}

	@Override
	protected ItemConvertible getSeedsItem() {
		return ModItems.TOMATO_SEEDS;
	}

	// Codec
	public static final MapCodec<TomatoCropBlock> CODEC = createCodec(TomatoCropBlock::new);

	@Override
	public MapCodec<? extends CropBlock> getCodec() {
		return CODEC;
	}
}
