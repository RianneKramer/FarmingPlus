package com.enphia.farmingplus.datagen;

import com.enphia.farmingplus.FarmingPlus;
import com.enphia.farmingplus.blocks.ModBlocks;
import com.enphia.farmingplus.blocks.crops.StrawberryBushBlock;
import com.enphia.farmingplus.blocks.crops.TomatoCropBlock;
import com.enphia.farmingplus.blocks.custom.PlanterBlock;
import com.enphia.farmingplus.items.ModItems;
import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.minecraft.client.data.*;
import net.minecraft.client.render.model.json.WeightedVariant;
import net.minecraft.state.property.Properties;
import net.minecraft.util.Identifier;

public class ModModelProvider extends FabricModelProvider {
	public ModModelProvider(FabricDataOutput output) {
		super(output);
	}

	@Override
	public void generateBlockStateModels(BlockStateModelGenerator blockStateModelGenerator) {
		blockStateModelGenerator.registerCrop(ModBlocks.TOMATO_CROP, TomatoCropBlock.AGE, 0, 0, 1, 1, 2, 2, 2, 3);
		blockStateModelGenerator.registerCrop(ModBlocks.STRAWBERRY_BUSH, StrawberryBushBlock.AGE, 0, 0, 1, 1, 2, 2, 2, 3);

		blockStateModelGenerator.registerTintableCrossBlockStateWithStages(ModBlocks.WILD_STRAWBERRY_BUSH, BlockStateModelGenerator.CrossType.NOT_TINTED, Properties.AGE_3, 0, 1, 2, 3);

		WeightedVariant planterTrueModel = BlockStateModelGenerator.createWeightedVariant(FarmingPlus.id("block/planter_fertilized"));
		WeightedVariant planterFalseModel = BlockStateModelGenerator.createWeightedVariant(FarmingPlus.id("block/planter"));

		blockStateModelGenerator.blockStateCollector.accept(
				VariantsBlockModelDefinitionCreator.of(ModBlocks.PLANTER)
						.with(BlockStateModelGenerator.createBooleanModelMap(PlanterBlock.FERTILIZED, planterTrueModel, planterFalseModel)));

		blockStateModelGenerator.registerParentedItemModel(ModBlocks.PLANTER, FarmingPlus.id("block/planter"));
	}

	@Override
	public void generateItemModels(ItemModelGenerator itemModelGenerator) {
		itemModelGenerator.register(ModItems.TOMATO, Models.GENERATED);
		itemModelGenerator.register(ModItems.TOMATO_SOUP, Models.GENERATED);
		itemModelGenerator.register(ModItems.STRAWBERRY, Models.GENERATED);

		itemModelGenerator.register(ModItems.SPRINKLER_HEAD, Models.GENERATED);
		itemModelGenerator.register(ModItems.FERTILIZER, Models.GENERATED);

		itemModelGenerator.register(ModItems.SICKLE, Models.HANDHELD);
		itemModelGenerator.register(ModItems.PRUNING_SHEARS, Models.HANDHELD);
		itemModelGenerator.register(ModItems.WATERING_CAN, Models.HANDHELD);
	}

	@Override
	public String getName() {
		return "Farming Plus Models";
	}
}
