package com.enphia.farmingplus.worldgen;

import com.enphia.farmingplus.FarmingPlus;
import net.minecraft.registry.Registerable;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.Identifier;
import net.minecraft.world.gen.feature.*;
import net.minecraft.world.gen.placementmodifier.BiomePlacementModifier;
import net.minecraft.world.gen.placementmodifier.PlacementModifier;
import net.minecraft.world.gen.placementmodifier.RarityFilterPlacementModifier;
import net.minecraft.world.gen.placementmodifier.SquarePlacementModifier;

import java.util.List;

public class ModPlacedFeatures {
    public static final RegistryKey<PlacedFeature> WILD_STRAWBERRY_BUSH_PLACED = registryKey("wild_strawberry_bush_placed");

    public static void bootstrap(Registerable<PlacedFeature> featureRegistry) {
        var configuredFeatures = featureRegistry.getRegistryLookup(RegistryKeys.CONFIGURED_FEATURE);

        register(featureRegistry, WILD_STRAWBERRY_BUSH_PLACED, configuredFeatures.getOrThrow(ModConfiguredFeatures.WILD_STRAWBERRY_BUSH_PATCH),
                RarityFilterPlacementModifier.of(12), SquarePlacementModifier.of(), PlacedFeatures.WORLD_SURFACE_WG_HEIGHTMAP, BiomePlacementModifier.of());
    }

    public static RegistryKey<PlacedFeature> registryKey(String name) {
        return RegistryKey.of(RegistryKeys.PLACED_FEATURE, Identifier.of(FarmingPlus.MOD_ID, name));
    }

    private static <FC extends FeatureConfig, F extends Feature<FC>> void register(Registerable<PlacedFeature> featureRegistry,
                                                                                   RegistryKey<PlacedFeature> featureKey,
                                                                                   RegistryEntry<ConfiguredFeature<?,?>> config,
                                                                                   PlacementModifier... modifiers) {
        featureRegistry.register(featureKey, new PlacedFeature(config, List.of(modifiers)));
    }
}
