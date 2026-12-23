package com.enphia.farmingplus.datagen;

import com.enphia.farmingplus.blocks.ModBlocks;
import com.enphia.farmingplus.blocks.crops.PlanterCropBlock;
import com.enphia.farmingplus.items.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootTableProvider;
import net.minecraft.block.Block;
import net.minecraft.block.CropBlock;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.loot.LootPool;
import net.minecraft.loot.LootTable;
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
import net.minecraft.state.property.Properties;
import net.minecraft.util.math.BlockPos;

import java.util.concurrent.CompletableFuture;

public class ModBlockLootTableProvider extends FabricBlockLootTableProvider {
	public ModBlockLootTableProvider(FabricDataOutput dataOutput, CompletableFuture<RegistryWrapper.WrapperLookup> registryLookup) {
		super(dataOutput, registryLookup);
	}

	@Override
	public void generate() {
		addDrop(ModBlocks.TOMATO_CROP, cropLootTable(ModBlocks.TOMATO_CROP, ModItems.TOMATO, ModItems.TOMATO_SEEDS));
		addDrop(ModBlocks.STRAWBERRY_BUSH, cropLootTable(ModBlocks.STRAWBERRY_BUSH, ModItems.STRAWBERRY, ModItems.STRAWBERRY_SEEDS));

		addDrop(ModBlocks.WILD_STRAWBERRY_BUSH, LootTable.builder());

		addDrop(ModBlocks.PLANTER);
		addDrop(ModBlocks.APPLE_SAPLING);

		BlockStatePropertyLootCondition.Builder ripeLeave = BlockStatePropertyLootCondition.builder(ModBlocks.APPLE_LEAVES)
				.properties(StatePredicate.Builder.create().exactMatch(Properties.AGE_2, Properties.AGE_2_MAX));
		LootPool.Builder builder = LootPool.builder()
				.rolls(ConstantLootNumberProvider.create(1.0F))
				.conditionally(ripeLeave)
				.with(ItemEntry.builder(Items.APPLE));

		addDrop(ModBlocks.APPLE_LEAVES, leavesDrops(ModBlocks.APPLE_LEAVES, ModBlocks.APPLE_SAPLING, 0F).pool(builder));
	}

	// Loot table for a crop that grows in a planter: normal drops, +3 on a planter, +1 when watered.
	private LootTable.Builder cropLootTable(Block crop, Item food, Item seeds) {
		BlockStatePropertyLootCondition.Builder ripe = BlockStatePropertyLootCondition.builder(crop)
				.properties(StatePredicate.Builder.create().exactMatch(CropBlock.AGE, CropBlock.MAX_AGE));

		BlockStatePropertyLootCondition.Builder isWatered = BlockStatePropertyLootCondition.builder(crop)
				.properties(StatePredicate.Builder.create().exactMatch(PlanterCropBlock.WATERED, true));

		var fortune = this.registries.getOrThrow(RegistryKeys.ENCHANTMENT).getOrThrow(Enchantments.FORTUNE);
		LootPool.Builder fortunePool = LootPool.builder()
				.rolls(ConstantLootNumberProvider.create(1.0F))
				.conditionally(ripe)
				.with(ItemEntry.builder(food))
				.apply(ApplyBonusLootFunction.binomialWithBonusCount(fortune, 0.125F, 0).build());

		var blocks = this.registries.getOrThrow(RegistryKeys.BLOCK);
		LootCondition.Builder onPlanter = LocationCheckLootCondition.builder(
				LocationPredicate.Builder.create().block(
						BlockPredicate.Builder.create().blocks(blocks, ModBlocks.PLANTER)
				), new BlockPos(0, -1, 0)
		);

		LootPool.Builder planterPool = LootPool.builder()
				.rolls(ConstantLootNumberProvider.create(1.0F))
				.conditionally(ripe)
				.conditionally(onPlanter)
				.with(ItemEntry.builder(food))
				.apply(SetCountLootFunction.builder(ConstantLootNumberProvider.create(3.0F)).build());

		LootPool.Builder wateredPool = LootPool.builder()
				.rolls(ConstantLootNumberProvider.create(1.0F))
				.conditionally(ripe)
				.conditionally(onPlanter)
				.conditionally(isWatered)
				.with(ItemEntry.builder(food))
				.apply(SetCountLootFunction.builder(ConstantLootNumberProvider.create(1.0F)).build());

		return this.cropDrops(crop, food, seeds, ripe)
				.pool(fortunePool)
				.pool(planterPool)
				.pool(wateredPool);
	}
}
