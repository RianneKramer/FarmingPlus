package com.enphia.farmingplus.items.custom;

import com.enphia.farmingplus.components.ModComponents;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.LeveledCauldronBlock;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemUsageContext;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.World;

public class WateringCanItem extends Item {
	public WateringCanItem(Settings settings) {
		super(settings);
	}

	public static final int MAX_WATER_LEVEL = 8;

	@Override
	public boolean isItemBarVisible(ItemStack stack) {
		return true;
	}

	@Override
	public int getItemBarStep(ItemStack stack) {
		return Math.round(stack.getOrDefault(ModComponents.WATER_LEVEL, 0) * 13F / MAX_WATER_LEVEL);
	}

	@Override
	public int getItemBarColor(ItemStack stack) {
		return 0x3F76E4;
	}

	@Override
	public ActionResult use(World world, PlayerEntity user, Hand hand) {
		BlockHitResult hit = Item.raycast(world, user, RaycastContext.FluidHandling.SOURCE_ONLY);
		BlockPos pos = hit.getBlockPos();
		if (world.getFluidState(pos).isIn(FluidTags.WATER)) {
			if (!world.isClient()) {
				ItemStack stack = user.getStackInHand(hand);
				stack.set(ModComponents.WATER_LEVEL, MAX_WATER_LEVEL);
				world.playSound(null, pos, SoundEvents.ITEM_BUCKET_FILL, SoundCategory.BLOCKS, 1.0F, 1.0F);
			}
			return ActionResult.SUCCESS;
		}

		return super.use(world, user, hand);
	}

	@Override
	public ActionResult useOnBlock(ItemUsageContext context) {
		World world = context.getWorld();
		ItemStack stack = context.getStack();
		BlockPos pos = context.getBlockPos();

		BlockState state = world.getBlockState(pos);

		if (state.isOf(Blocks.WATER_CAULDRON)) {
			if (!(MAX_WATER_LEVEL >= stack.getOrDefault(ModComponents.WATER_LEVEL, 0))) {
				return ActionResult.PASS;
			}
			if (!world.isClient()) {
				stack.set(ModComponents.WATER_LEVEL, MAX_WATER_LEVEL);
				LeveledCauldronBlock.decrementFluidLevel(state, world, pos);
				world.playSound(null, pos, SoundEvents.ITEM_BUCKET_FILL, SoundCategory.BLOCKS, 1.0F, 1.0F);
			}
			return ActionResult.SUCCESS;
		}
		return super.useOnBlock(context);
	}
}
