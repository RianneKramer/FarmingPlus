package com.enphia.farmingplus.attachments;

import com.enphia.farmingplus.items.ModItems;
import net.fabricmc.fabric.api.event.player.UseBlockCallback;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.state.property.BooleanProperty;
import net.minecraft.text.Text;
import net.minecraft.util.ActionResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class ModAttachments {
    public static final BooleanProperty FERTILIZED = BooleanProperty.of("fertilized");

    public static boolean isFertilized(BlockState state) {
        return state.isOf(Blocks.FARMLAND) && state.get(FERTILIZED);
    }

    public static void setFertilized(World world, BlockPos pos, BlockState state, boolean fertilized) {
        if (!state.isOf(Blocks.FARMLAND)) {
            return;
        }
        world.setBlockState(pos, state.with(FERTILIZED, fertilized), 2);
    }

    public static void initialize() {
        fertilizeFarmland();
    }

    private static void fertilizeFarmland() {
        UseBlockCallback.EVENT.register(((player, world, hand, hitResult) -> {
            if (player.getStackInHand(hand).isOf(ModItems.FERTILIZER)) {
                BlockPos pos = hitResult.getBlockPos();
                BlockState blockState = world.getBlockState(pos);

                if (!blockState.isOf(Blocks.FARMLAND)) {
                    return ActionResult.PASS;
                }
                if (world.isClient()) {
                    return ActionResult.SUCCESS;
                }
                if (isFertilized(blockState)) {
                    player.sendMessage(Text.translatable("farmingplus.message.already_fertilized", Blocks.FARMLAND.getName()), true);
                    return ActionResult.SUCCESS;
                }

                BlockState aboveBlockState = world.getBlockState(pos.up());
                if (!aboveBlockState.isAir()) {
                    player.sendMessage(Text.translatable("farmingplus.message.cannot_fertilize"), true);
                    return ActionResult.SUCCESS;
                }

                player.getStackInHand(hand).decrementUnlessCreative(1, player);
                setFertilized(world, pos, blockState, true);
                world.playSound(null, pos, SoundEvents.ITEM_BONE_MEAL_USE, SoundCategory.BLOCKS, 1.0F, 1.0F);
                if (world instanceof ServerWorld serverWorld) {
                    serverWorld.spawnParticles(ParticleTypes.HAPPY_VILLAGER,
                            pos.getX() + 0.5F, pos.getY() + 1.25F, hitResult.getBlockPos().getZ() + 0.5F,
                            10,
                            0.25F, 0.1F, 0.25F,
                            0.0F);
                }
                return  ActionResult.SUCCESS;
            }
            return ActionResult.PASS;
        }));
    }
}
