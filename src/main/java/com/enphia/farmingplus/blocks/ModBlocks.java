package com.enphia.farmingplus.blocks;

import com.enphia.farmingplus.FarmingPlus;
import com.enphia.farmingplus.blocks.bushes.WildStrawberryBushBlock;
import com.enphia.farmingplus.blocks.crops.StrawberryBushBlock;
import com.enphia.farmingplus.blocks.crops.TomatoCropBlock;
import com.enphia.farmingplus.blocks.custom.PlanterBlock;
import com.enphia.farmingplus.blocks.trees.AppleLeavesBlock;
import com.enphia.farmingplus.blocks.trees.AppleSaplingBlock;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;

import java.util.function.Function;

public class ModBlocks {
	public static final Block TOMATO_CROP = register("tomato_crop", TomatoCropBlock::new, AbstractBlock.Settings.copy(Blocks.WHEAT), false);
	public static final Block STRAWBERRY_BUSH = register("strawberry_bush", StrawberryBushBlock::new, AbstractBlock.Settings.copy(Blocks.WHEAT), false);
	public static final Block WILD_STRAWBERRY_BUSH = register("wild_strawberry_bush", WildStrawberryBushBlock::new, AbstractBlock.Settings.copy(Blocks.SWEET_BERRY_BUSH), false);
	public static final Block PLANTER = register("planter", PlanterBlock::new, AbstractBlock.Settings.copy(Blocks.COMPOSTER), true);

	public static final Block APPLE_LEAVES = register("apple_leaves", AppleLeavesBlock::new, AbstractBlock.Settings.copy(Blocks.OAK_LEAVES), true);
	public static final Block APPLE_SAPLING = register("apple_sapling", AppleSaplingBlock::new, AbstractBlock.Settings.copy(Blocks.OAK_SAPLING), true);

	private static Block register(String name, Function<Block.Settings, Block> blockFactory, Block.Settings settings, boolean shouldRegisterItem) {
		RegistryKey<Block> blockKey = RegistryKey.of(RegistryKeys.BLOCK, Identifier.of(FarmingPlus.MOD_ID, name));

		Block block = blockFactory.apply(settings.registryKey(blockKey));

		Registry.register(Registries.BLOCK, blockKey, block);

		if (shouldRegisterItem) {
			RegistryKey<Item> itemKey = RegistryKey.of(RegistryKeys.ITEM, Identifier.of(FarmingPlus.MOD_ID, name));

			BlockItem blockItem = new BlockItem(block, new Item.Settings().useBlockPrefixedTranslationKey().registryKey(itemKey));
			Registry.register(Registries.ITEM, itemKey, blockItem);
		}
		return block;
	}

	public static void initialize() {
		ItemGroupEvents.modifyEntriesEvent(ItemGroups.FUNCTIONAL).register(entries -> {
			entries.add(PLANTER);
		});

		ItemGroupEvents.modifyEntriesEvent(ItemGroups.NATURAL).register(entries -> {
			entries.add(APPLE_LEAVES);
			entries.add(APPLE_SAPLING);
		});
	}
}
