package com.enphia.farmingplus.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider;
import net.minecraft.registry.RegistryWrapper;

import java.util.concurrent.CompletableFuture;

public class ModEnglishLangProvider extends FabricLanguageProvider {
	public ModEnglishLangProvider(FabricDataOutput dataOutput, CompletableFuture<RegistryWrapper.WrapperLookup> registryLookup) {
		super(dataOutput, "en_us", registryLookup);
	}

	@Override
	public void generateTranslations(RegistryWrapper.WrapperLookup registryLookup, TranslationBuilder translationBuilder) {
		translationBuilder.add("item.farmingplus.tomato", "Tomato");
		translationBuilder.add("item.farmingplus.tomato_seeds", "Tomato Seeds");
		translationBuilder.add("item.farmingplus.tomato_soup", "Tomato Soup");
		translationBuilder.add("item.farmingplus.strawberry", "Strawberry");
		translationBuilder.add("item.farmingplus.strawberry_seeds", "Strawberry Seeds");

		translationBuilder.add("item.farmingplus.sickle", "Sickle");
		translationBuilder.add("item.farmingplus.pruning_shears", "Pruning Shears");
		translationBuilder.add("item.farmingplus.watering_can", "Watering Can");
		translationBuilder.add("item.farmingplus.sprinkler_head", "Sprinkler Head");
		translationBuilder.add("item.farmingplus.fertilizer", "Fertilizer");

		translationBuilder.add("block.farmingplus.tomato_crop", "Tomato Crop");
		translationBuilder.add("block.farmingplus.strawberry_bush", "Strawberry Bush");
		translationBuilder.add("block.farmingplus.wild_strawberry_bush", "Wild Strawberry Bush");

		translationBuilder.add("block.farmingplus.planter", "Planter");

		translationBuilder.add("block.farmingplus.apple_leaves", "Apple Leaves");
		translationBuilder.add("block.farmingplus.apple_sapling", "Apple Sapling");

		translationBuilder.add("farmingplus.watering_can.tooltip", "Water: %s/%s");
		translationBuilder.add("farmingplus.message.already_fertilized", "This %s is already fertilized");
		translationBuilder.add("farmingplus.message.cannot_fertilize", "Can't fertilize with a crop on top");
		translationBuilder.add("farmingplus.message.already_watered", "This %s is already watered");
		translationBuilder.add("farmingplus.message.is_empty", "%s is empty");
	}
}
