package com.enphia.farmingplus.datagen;

import com.enphia.farmingplus.items.ModItems;
import java.util.concurrent.CompletableFuture;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.data.recipe.RecipeExporter;
import net.minecraft.data.recipe.RecipeGenerator;
import net.minecraft.item.Items;
import net.minecraft.recipe.book.RecipeCategory;
import net.minecraft.registry.RegistryWrapper;

public class ModRecipeProvider extends FabricRecipeProvider {
	public ModRecipeProvider(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture) {
		super(output, registriesFuture);
	}

	@Override
	protected RecipeGenerator getRecipeGenerator(RegistryWrapper.WrapperLookup registries, RecipeExporter exporter) {
		return new RecipeGenerator(registries, exporter) {
			@Override
			public void generate() {
				createShapeless(RecipeCategory.FOOD, ModItems.TOMATO_SOUP, 1)
						.input(Items.BOWL)
						.input(ModItems.TOMATO, 2)
						.criterion(hasItem(ModItems.TOMATO), conditionsFromItem(ModItems.TOMATO))
						.offerTo(exporter);
			}
		};
	}

	@Override
	public String getName() {
		return "Farming Plus Recipes";
	}
}
