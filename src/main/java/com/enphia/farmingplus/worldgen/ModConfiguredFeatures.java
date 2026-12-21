package com.enphia.farmingplus.worldgen;

import com.enphia.farmingplus.FarmingPlus;
import com.enphia.farmingplus.blocks.ModBlocks;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.registry.Registerable;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.state.property.Properties;
import net.minecraft.util.Identifier;
import net.minecraft.util.collection.WeightedPool;
import net.minecraft.world.gen.feature.*;
import net.minecraft.world.gen.stateprovider.BlockStateProvider;
import net.minecraft.world.gen.stateprovider.WeightedBlockStateProvider;

public class ModConfiguredFeatures {
	public static final RegistryKey<ConfiguredFeature<?, ?>> WILD_STRAWBERRY_BUSH_PATCH = registryKey("wild_strawberry_patch");

	public static void bootstrap(Registerable<ConfiguredFeature<?, ?>> featureRegistry) {
		register(featureRegistry, WILD_STRAWBERRY_BUSH_PATCH, Feature.RANDOM_PATCH,
				ConfiguredFeatures.createRandomPatchFeatureConfig(Feature.SIMPLE_BLOCK,
						new SimpleBlockFeatureConfig(weightedBushProvider(ModBlocks.WILD_STRAWBERRY_BUSH)),
						List.of(Blocks.GRASS_BLOCK)));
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

	private static <FC extends FeatureConfig, F extends Feature<FC>> void register(Registerable<ConfiguredFeature<?, ?>> featureRegistry,
																				RegistryKey<ConfiguredFeature<?, ?>> featureKey,
																				F feature, FC config) {
		featureRegistry.register(featureKey, new ConfiguredFeature<>(feature, config));
	}
}
