package com.enphia.farmingplus.worldgen.tree;

import com.enphia.farmingplus.FarmingPlus;
import com.enphia.farmingplus.worldgen.ModConfiguredFeatures;
import java.util.Optional;
import net.minecraft.block.SaplingGenerator;

public class ModSaplingGenerator {
	public static final SaplingGenerator APPLE = new SaplingGenerator(FarmingPlus.MOD_ID + ":apple",
			Optional.empty(), Optional.of(ModConfiguredFeatures.APPLE_TREE), Optional.empty());
}
