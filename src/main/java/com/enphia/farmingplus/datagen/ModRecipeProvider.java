package com.enphia.farmingplus.datagen;

import com.enphia.farmingplus.blocks.ModBlocks;
import com.enphia.farmingplus.items.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.block.Blocks;
import net.minecraft.data.recipe.RecipeExporter;
import net.minecraft.data.recipe.RecipeGenerator;
import net.minecraft.item.Items;
import net.minecraft.recipe.book.RecipeCategory;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.tag.ItemTags;

import java.util.concurrent.CompletableFuture;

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

				createShapeless(RecipeCategory.MISC, ModItems.FERTILIZER, 2)
						.input(Items.BONE_MEAL)
						.input(Items.ROTTEN_FLESH)
						.input(Blocks.DIRT)
						.criterion(hasItem(Items.ROTTEN_FLESH), conditionsFromItem(Items.ROTTEN_FLESH))
						.criterion(hasItem(Items.BONE_MEAL), conditionsFromItem(Items.BONE_MEAL))
						.offerTo(exporter);

				createShapeless(RecipeCategory.MISC, ModBlocks.APPLE_SAPLING, 1)
						.input(Blocks.OAK_SAPLING)
						.input(Items.APPLE)
						.criterion(hasItem(Items.APPLE), conditionsFromItem(Items.APPLE))
						.offerTo(exporter);

				createShaped(RecipeCategory.TOOLS, ModItems.SICKLE, 1)
						.pattern(" II")
						.pattern(" I ")
						.pattern("S  ")
						.input('I', Items.IRON_INGOT)
						.input('S', Items.STICK)
						.criterion(hasItem(Items.IRON_INGOT), conditionsFromItem(Items.IRON_INGOT))
						.offerTo(exporter);

				createShaped(RecipeCategory.TOOLS, ModItems.PRUNING_SHEARS, 1)
						.pattern(" I")
						.pattern("IS")
						.input('I', Items.IRON_INGOT)
						.input('S', Items.STICK)
						.criterion(hasItem(Items.IRON_INGOT), conditionsFromItem(Items.IRON_INGOT))
						.offerTo(exporter);

				createShaped(RecipeCategory.MISC, ModBlocks.PLANTER, 1)
						.pattern("SDS")
						.pattern("SDS")
						.pattern("SSS")
						.input('D', Items.DIRT)
						.input('S', ItemTags.WOODEN_SLABS)
						.criterion("has_wooden_slabs", conditionsFromTag(ItemTags.WOODEN_SLABS))
						.offerTo(exporter);

				createShaped(RecipeCategory.MISC, ModItems.SPRINKLER_HEAD, 1)
						.pattern("  I")
						.pattern(" I ")
						.pattern("  I")
						.input('I', Items.IRON_INGOT)
						.criterion(hasItem(Items.IRON_INGOT), conditionsFromItem(Items.IRON_INGOT))
						.offerTo(exporter);

				createShaped(RecipeCategory.MISC, ModItems.WATERING_CAN, 1)
						.pattern(" S")
						.pattern("BN")
						.input('S', ModItems.SPRINKLER_HEAD)
						.input('B', Items.BUCKET)
						.input('N', Items.IRON_NUGGET)
						.criterion(hasItem(ModItems.SPRINKLER_HEAD), conditionsFromItem(ModItems.SPRINKLER_HEAD))
						.offerTo(exporter);
			}
		};
	}

	@Override
	public String getName() {
		return "Farming Plus Recipes";
	}
}
