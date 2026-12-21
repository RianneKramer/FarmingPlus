package com.enphia.farmingplus;

import com.enphia.farmingplus.blocks.ModBlocks;
import com.enphia.farmingplus.components.ModComponents;
import com.enphia.farmingplus.items.ModItems;
import com.enphia.farmingplus.items.custom.WateringCanItem;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.item.v1.ItemTooltipCallback;
import net.fabricmc.fabric.api.client.rendering.v1.BlockRenderLayerMap;
import net.minecraft.client.render.BlockRenderLayer;
import net.minecraft.text.Text;

public class FarmingPlusClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		BlockRenderLayerMap.putBlock(ModBlocks.TOMATO_CROP, BlockRenderLayer.CUTOUT);
		BlockRenderLayerMap.putBlock(ModBlocks.STRAWBERRY_BUSH, BlockRenderLayer.CUTOUT);
		BlockRenderLayerMap.putBlock(ModBlocks.WILD_STRAWBERRY_BUSH, BlockRenderLayer.CUTOUT);

		// Runs every time any item's tooltip is built, so we only act on the watering can.
		ItemTooltipCallback.EVENT.register((stack, context, flag, lines) -> {
			if (stack.isOf(ModItems.WATERING_CAN)) {
				int level = stack.getOrDefault(ModComponents.WATER_LEVEL, 0);
				lines.add(Text.translatable("farmingplus.watering_can.tooltip", level, WateringCanItem.MAX_WATER_LEVEL));
			}
		});
	}
}
