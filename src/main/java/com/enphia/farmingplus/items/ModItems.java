package com.enphia.farmingplus.items;

import com.enphia.farmingplus.FarmingPlus;
import com.enphia.farmingplus.blocks.ModBlocks;
import java.util.function.Function;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.item.Items;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;

public class ModItems {

	public static final Item TOMATO = register("tomato", Item::new, new Item.Settings().food(ModFoodComponents.TOMATO));
	public static final Item TOMATO_SEEDS = register("tomato_seeds", settings -> new BlockItem(ModBlocks.TOMATO_CROP, settings), new Item.Settings().useItemPrefixedTranslationKey());
	public static final Item TOMATO_SOUP = register("tomato_soup", Item::new, new Item.Settings().food(ModFoodComponents.TOMATO_SOUP).useRemainder(Items.BOWL).maxCount(1));

	public static Item register(String name, Function<Item.Settings, Item> itemFactory, Item.Settings settings) {
		// Create item key
		RegistryKey<Item> itemKey = RegistryKey.of(RegistryKeys.ITEM, Identifier.of(FarmingPlus.MOD_ID, name));

		// Create item instance
		Item item = itemFactory.apply(settings.registryKey(itemKey));

		// Register item
		Registry.register(Registries.ITEM, itemKey, item);

		return item;
	}

	public static void initialize() {
		ItemGroupEvents.modifyEntriesEvent(ItemGroups.FOOD_AND_DRINK).register(entries -> {
			entries.add(TOMATO);
			entries.add(TOMATO_SOUP);
		});

		ItemGroupEvents.modifyEntriesEvent(ItemGroups.NATURAL).register(entries -> {
			entries.add(TOMATO_SEEDS);
		});
	}
}
