package com.enphia.farmingplus.blocks.trees;

import com.enphia.farmingplus.worldgen.tree.ModSaplingGenerator;
import net.minecraft.block.SaplingBlock;

public class AppleSaplingBlock extends SaplingBlock {
    public AppleSaplingBlock(Settings settings) {
        super(ModSaplingGenerator.APPLE, settings);
    }
}
