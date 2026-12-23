package com.enphia.farmingplus.datagen;

import com.enphia.farmingplus.items.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.tag.ItemTags;

import java.util.concurrent.CompletableFuture;

public class ModItemTagProvider extends FabricTagProvider.ItemTagProvider {
	public ModItemTagProvider(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture) {
		super(output, registriesFuture);
	}

	@Override
	protected void configure(RegistryWrapper.WrapperLookup registries) {
		valueLookupBuilder(ItemTags.MINING_LOOT_ENCHANTABLE)
				.add(ModItems.SICKLE)
				.add(ModItems.PRUNING_SHEARS);

		valueLookupBuilder(ItemTags.DURABILITY_ENCHANTABLE)
				.add(ModItems.SICKLE)
				.add(ModItems.PRUNING_SHEARS);

		valueLookupBuilder(ItemTags.CHICKEN_FOOD)
				.add(ModItems.TOMATO_SEEDS)
				.add(ModItems.STRAWBERRY_SEEDS);
	}
}
