package com.enphia.farmingplus.datagen;

import com.enphia.farmingplus.blocks.ModBlocks;
import com.enphia.farmingplus.blocks.crops.TomatoCropBlock;
import com.enphia.farmingplus.items.ModItems;
import java.util.concurrent.CompletableFuture;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootTableProvider;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.loot.LootPool;
import net.minecraft.loot.condition.BlockStatePropertyLootCondition;
import net.minecraft.loot.condition.LocationCheckLootCondition;
import net.minecraft.loot.condition.LootCondition;
import net.minecraft.loot.entry.ItemEntry;
import net.minecraft.loot.function.ApplyBonusLootFunction;
import net.minecraft.loot.function.SetCountLootFunction;
import net.minecraft.loot.provider.number.ConstantLootNumberProvider;
import net.minecraft.predicate.BlockPredicate;
import net.minecraft.predicate.StatePredicate;
import net.minecraft.predicate.entity.LocationPredicate;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.util.math.BlockPos;

public class ModBlockLootTableProvider extends FabricBlockLootTableProvider {
	public ModBlockLootTableProvider(FabricDataOutput dataOutput, CompletableFuture<RegistryWrapper.WrapperLookup> registryLookup) {
		super(dataOutput, registryLookup);
	}

	@Override
	public void generate() {
		BlockStatePropertyLootCondition.Builder builder = BlockStatePropertyLootCondition.builder(ModBlocks.TOMATO_CROP)
				.properties(StatePredicate.Builder.create().exactMatch(TomatoCropBlock.AGE, TomatoCropBlock.MAX_AGE));

		var fortune = this.registries.getOrThrow(RegistryKeys.ENCHANTMENT).getOrThrow(Enchantments.FORTUNE);
		LootPool.Builder poolBuilder = LootPool.builder()
				.rolls(ConstantLootNumberProvider.create(1.0F))
				.conditionally(builder)
				.with(ItemEntry.builder(ModItems.TOMATO))
				.apply(ApplyBonusLootFunction.binomialWithBonusCount(fortune, 0.125F, 0).build());

		var block = this.registries.getOrThrow(RegistryKeys.BLOCK);
		LootCondition.Builder onPlanter = LocationCheckLootCondition.builder(
				LocationPredicate.Builder.create().block(
						BlockPredicate.Builder.create().blocks(block, ModBlocks.PLANTER)
				), new BlockPos(0, -1, 0)
		);

		LootPool.Builder planterPool = LootPool.builder()
				.rolls(ConstantLootNumberProvider.create(1.0F))
				.conditionally(builder)
				.conditionally(onPlanter)
				.with(ItemEntry.builder(ModItems.TOMATO))
				.apply(SetCountLootFunction.builder(ConstantLootNumberProvider.create(3.0F)).build());

		BlockStatePropertyLootCondition.Builder wateredBuilder = BlockStatePropertyLootCondition.builder(
				ModBlocks.TOMATO_CROP).properties(
						StatePredicate.Builder.create().exactMatch(
								TomatoCropBlock.WATERED, true));

		LootPool.Builder wateredPool = LootPool.builder()
				.rolls(ConstantLootNumberProvider.create(1.0F))
				.conditionally(builder)
				.conditionally(onPlanter)
				.conditionally(wateredBuilder)
				.with(ItemEntry.builder(ModItems.TOMATO))
				.apply(SetCountLootFunction.builder(ConstantLootNumberProvider.create(1.0F)).build());

		this.addDrop(ModBlocks.TOMATO_CROP, this.cropDrops(ModBlocks.TOMATO_CROP, ModItems.TOMATO, ModItems.TOMATO_SEEDS, builder)
				.pool(poolBuilder)
				.pool(planterPool)
				.pool(wateredPool));

		addDrop(ModBlocks.PLANTER);
	}


}
