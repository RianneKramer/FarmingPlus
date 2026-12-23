package com.enphia.farmingplus.worldgen;

import com.enphia.farmingplus.FarmingPlus;
import com.enphia.farmingplus.blocks.ModBlocks;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.registry.Registerable;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.state.property.Properties;
import net.minecraft.util.Identifier;
import net.minecraft.util.collection.WeightedPool;
import net.minecraft.util.math.intprovider.ConstantIntProvider;
import net.minecraft.world.gen.feature.*;
import net.minecraft.world.gen.feature.size.TwoLayersFeatureSize;
import net.minecraft.world.gen.foliage.BlobFoliagePlacer;
import net.minecraft.world.gen.stateprovider.BlockStateProvider;
import net.minecraft.world.gen.stateprovider.WeightedBlockStateProvider;
import net.minecraft.world.gen.trunk.StraightTrunkPlacer;

import java.util.List;

public class ModConfiguredFeatures {
	public static final RegistryKey<ConfiguredFeature<?, ?>> WILD_STRAWBERRY_BUSH_PATCH = registryKey("wild_strawberry_patch");
	public static final RegistryKey<ConfiguredFeature<?, ?>> APPLE_TREE = registryKey("apple_sapling");

	public static void bootstrap(Registerable<ConfiguredFeature<?, ?>> featureRegistry) {
		register(featureRegistry, WILD_STRAWBERRY_BUSH_PATCH, Feature.RANDOM_PATCH,
				ConfiguredFeatures.createRandomPatchFeatureConfig(Feature.SIMPLE_BLOCK,
						new SimpleBlockFeatureConfig(weightedBushProvider(ModBlocks.WILD_STRAWBERRY_BUSH)),
						List.of(Blocks.GRASS_BLOCK)));

		register(featureRegistry, APPLE_TREE, Feature.TREE, new TreeFeatureConfig.Builder(
				BlockStateProvider.of(Blocks.OAK_LOG),
				new StraightTrunkPlacer(4, 2, 0),

				weightedTreeProvider(ModBlocks.APPLE_LEAVES, Blocks.OAK_LEAVES),
				new BlobFoliagePlacer(ConstantIntProvider.create(2), ConstantIntProvider.create(0), 3),

				new TwoLayersFeatureSize(1, 0, 1)).ignoreVines().build()
		);
	}

	public static RegistryKey<ConfiguredFeature<?, ?>> registryKey(String name) {
		return RegistryKey.of(RegistryKeys.CONFIGURED_FEATURE, Identifier.of(FarmingPlus.MOD_ID, name));
	}

	private static BlockStateProvider weightedBushProvider(Block bush) {
		BlockState young = bush.getDefaultState().with(Properties.AGE_3,0);
		BlockState ripe = bush.getDefaultState().with(Properties.AGE_3,Properties.AGE_3_MAX);
		return new WeightedBlockStateProvider(WeightedPool.<BlockState>builder()
				.add(young)
				.add(ripe));
	}

	private static BlockStateProvider weightedTreeProvider(Block modLeaves, Block vanillaLeaves) {
		BlockState modLeavesYoungState = modLeaves.getDefaultState().with(Properties.AGE_2,0);
		BlockState modLeavesOldState = modLeaves.getDefaultState().with(Properties.AGE_2, 1);
		BlockState vanillaLeavesState = vanillaLeaves.getDefaultState();
		return new WeightedBlockStateProvider(WeightedPool.<BlockState>builder()
				.add(modLeavesYoungState, 1)
				.add(modLeavesOldState, 1)
				.add(vanillaLeavesState, 2));
	}

	private static <FC extends FeatureConfig, F extends Feature<FC>> void register(Registerable<ConfiguredFeature<?, ?>> featureRegistry,
																				RegistryKey<ConfiguredFeature<?, ?>> featureKey,
																				F feature, FC config) {
		featureRegistry.register(featureKey, new ConfiguredFeature<>(feature, config));
	}
}
