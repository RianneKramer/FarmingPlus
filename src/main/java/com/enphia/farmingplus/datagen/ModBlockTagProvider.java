package com.enphia.farmingplus.datagen;

import com.enphia.farmingplus.blocks.ModBlocks;
import com.enphia.farmingplus.items.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.registry.tag.ItemTags;

import java.util.concurrent.CompletableFuture;

public class ModBlockTagProvider extends FabricTagProvider.BlockTagProvider {
    public ModBlockTagProvider(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected void configure(RegistryWrapper.WrapperLookup registries) {
        valueLookupBuilder(BlockTags.MAINTAINS_FARMLAND)
                .add(ModBlocks.TOMATO_CROP);

        valueLookupBuilder(BlockTags.AXE_MINEABLE)
                .add(ModBlocks.PLANTER);

        valueLookupBuilder(BlockTags.CROPS)
                .add(ModBlocks.TOMATO_CROP)
                .add(ModBlocks.STRAWBERRY_BUSH);


        valueLookupBuilder(BlockTags.BEE_GROWABLES)
                .add(ModBlocks.TOMATO_CROP)
                .add(ModBlocks.STRAWBERRY_BUSH);
    }
}
