package com.enphia.farmingplus.utils;

import com.enphia.farmingplus.items.ModItems;
import net.fabricmc.fabric.api.loot.v3.LootTableEvents;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.loot.LootPool;
import net.minecraft.loot.condition.RandomChanceLootCondition;
import net.minecraft.loot.entry.ItemEntry;
import net.minecraft.loot.function.ApplyBonusLootFunction;
import net.minecraft.loot.function.SetCountLootFunction;
import net.minecraft.loot.provider.number.ConstantLootNumberProvider;
import net.minecraft.loot.provider.number.UniformLootNumberProvider;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;

public class ModLootTableModifiers {
	public static final Identifier TALL_GRASS_ID
			= Identifier.of("minecraft", "blocks/tall_grass");
	public static final Identifier SHORT_GRASS_ID
			= Identifier.of("minecraft", "blocks/short_grass");

	public static void modifyLootTables() {
		LootTableEvents.MODIFY.register(((key, tableBuilder, source, registries) -> {
			if ((TALL_GRASS_ID.equals(key.getValue())  || SHORT_GRASS_ID.equals(key.getValue())) && source.isBuiltin()) {
				LootPool.Builder poolBuilder = LootPool.builder()
						.rolls(ConstantLootNumberProvider.create(1.0F))
						.conditionally(RandomChanceLootCondition.builder(0.125F))
						.with(ItemEntry.builder(ModItems.TOMATO_SEEDS))
						.apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(1.0F, 2.0F)).build());
				tableBuilder.pool(poolBuilder);
			}
		}));
	}
}
