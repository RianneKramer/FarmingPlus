package com.enphia.farmingplus.blocks.crops;

import com.enphia.farmingplus.items.ModItems;
import com.mojang.serialization.MapCodec;
import net.minecraft.block.CropBlock;
import net.minecraft.item.Item;
import net.minecraft.item.ItemConvertible;

public class StrawberryBushBlock extends PlanterCropBlock {
	public StrawberryBushBlock(Settings settings) {
		super(settings);
	}

	@Override
	protected Item getHarvestItem() {
		return ModItems.STRAWBERRY;
	}

	@Override
	protected ItemConvertible getSeedsItem() {
		return ModItems.STRAWBERRY_SEEDS;
	}

	// Codec
	public static final MapCodec<StrawberryBushBlock> CODEC = createCodec(StrawberryBushBlock::new);

	@Override
	public MapCodec<? extends CropBlock> getCodec() {
		return CODEC;
	}
}
