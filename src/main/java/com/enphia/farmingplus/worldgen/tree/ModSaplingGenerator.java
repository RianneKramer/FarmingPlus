package com.enphia.farmingplus.worldgen.tree;

import com.enphia.farmingplus.FarmingPlus;
import com.enphia.farmingplus.worldgen.ModConfiguredFeatures;
import net.minecraft.block.SaplingGenerator;

import java.util.Optional;

public class ModSaplingGenerator {
    public static final SaplingGenerator APPLE = new SaplingGenerator(FarmingPlus.MOD_ID + ":apple",
            Optional.empty(), Optional.of(ModConfiguredFeatures.APPLE_TREE), Optional.empty());
}
