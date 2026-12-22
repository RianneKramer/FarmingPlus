package com.enphia.farmingplus.blocks.custom;

import com.enphia.farmingplus.FarmingPlus;
import com.enphia.farmingplus.items.ModItems;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.BooleanProperty;
import net.minecraft.text.Text;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.World;

public class PlanterBlock extends Block {
    public PlanterBlock(Settings settings) {
        super(settings);
        setDefaultState(getDefaultState().with(FERTILIZED, false));
    }

    public static final BooleanProperty FERTILIZED = BooleanProperty.of("fertilized");

    @Override
    protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
        super.appendProperties(builder);
        builder.add(FERTILIZED);
    }

    @Override
    protected ActionResult onUseWithItem(ItemStack stack, BlockState state, World world, BlockPos pos, PlayerEntity player, Hand hand, BlockHitResult hit) {
        if (!stack.isOf(ModItems.FERTILIZER)) {
            return super.onUseWithItem(stack, state, world, pos, player, hand, hit);
        }

        if (world.isClient()) {
            return ActionResult.SUCCESS;
        }

        if (state.get(FERTILIZED)) {
            player.sendMessage(Text.translatable("farmingplus.message.already_fertilized", this.getName()), true);
            return ActionResult.SUCCESS;
        }

        BlockState aboveBlockState = world.getBlockState(pos.up());
        if (!aboveBlockState.isAir()) {
            player.sendMessage(Text.translatable("farmingplus.message.cannot_fertilize"), true);
            return ActionResult.SUCCESS;
        }

        stack.decrementUnlessCreative(1, player);
        world.setBlockState(pos, state.with(FERTILIZED, true), 2);
        world.playSound(null, pos, SoundEvents.ITEM_BONE_MEAL_USE, SoundCategory.BLOCKS, 1.0F, 1.0F);
        if (world instanceof ServerWorld serverWorld) {
            serverWorld.spawnParticles(ParticleTypes.HAPPY_VILLAGER,
                    pos.getX() + 0.5F, pos.getY() + 1.25F, pos.getZ() + 0.5F,
                    10,
                    0.25F, 0.1F, 0.25F,
                    0.0F);
        }
        return ActionResult.SUCCESS;
    }
}
