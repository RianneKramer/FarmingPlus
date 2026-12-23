package com.enphia.farmingplus.items;

import com.enphia.farmingplus.FarmingPlus;
import com.enphia.farmingplus.blocks.ModBlocks;
import com.enphia.farmingplus.components.ModComponents;
import com.enphia.farmingplus.items.custom.PruningShearsItem;
import com.enphia.farmingplus.items.custom.SickleItem;
import com.enphia.farmingplus.items.custom.WateringCanItem;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.fabricmc.fabric.api.registry.CompostingChanceRegistry;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.item.Items;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;

import java.util.function.Function;

public class ModItems {

	public static final Item TOMATO = register("tomato", Item::new, new Item.Settings().food(ModFoodComponents.BASE_FOOD));
	public static final Item TOMATO_SEEDS = register("tomato_seeds", settings -> new BlockItem(ModBlocks.TOMATO_CROP, settings), new Item.Settings().useItemPrefixedTranslationKey());
	public static final Item TOMATO_SOUP = register("tomato_soup", Item::new, new Item.Settings().food(ModFoodComponents.TOMATO_SOUP).useRemainder(Items.BOWL).maxCount(1));
	public static final Item SICKLE = register("sickle", SickleItem::new, new Item.Settings().maxDamage(250).enchantable(14));
	public static final Item PRUNING_SHEARS = register("pruning_shears", PruningShearsItem::new, new Item.Settings().maxDamage(238).enchantable(14));
	public static final Item WATERING_CAN = register("watering_can", WateringCanItem::new, new Item.Settings().maxCount(1).component(ModComponents.WATER_LEVEL, 0));

	public static final Item STRAWBERRY = register("strawberry", Item::new, new Item.Settings().food(ModFoodComponents.BASE_FOOD));
	public static final Item STRAWBERRY_SEEDS = register("strawberry_seeds", settings -> new BlockItem(ModBlocks.STRAWBERRY_BUSH, settings), new Item.Settings().useItemPrefixedTranslationKey());

	public static final Item SPRINKLER_HEAD = register("sprinkler_head", Item::new, new Item.Settings());

	public static final Item FERTILIZER = register("fertilizer", Item::new, new Item.Settings());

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
			entries.add(STRAWBERRY);
		});

		ItemGroupEvents.modifyEntriesEvent(ItemGroups.NATURAL).register(entries -> {
			entries.add(TOMATO_SEEDS);
			entries.add(STRAWBERRY_SEEDS);
		});

		ItemGroupEvents.modifyEntriesEvent(ItemGroups.TOOLS).register(entries -> {
			entries.add(SICKLE);
			entries.add(PRUNING_SHEARS);
			entries.add(WATERING_CAN);
		});

		ItemGroupEvents.modifyEntriesEvent(ItemGroups.INGREDIENTS).register(entries -> {
			entries.add(SPRINKLER_HEAD);
			entries.add(FERTILIZER);
		});

		compostingChance(TOMATO, 0.65F);
		compostingChance(STRAWBERRY, 0.65F);
		compostingChance(TOMATO_SEEDS, 0.3F);
		compostingChance(STRAWBERRY_SEEDS, 0.3F);
	}

	private static void compostingChance(Item item, float chance) {
		CompostingChanceRegistry.INSTANCE.add(item,chance);
	}
}
