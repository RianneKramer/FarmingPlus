package com.enphia.farmingplus.mixin;

import com.enphia.farmingplus.attachments.ModAttachments;
import net.minecraft.block.BlockState;
import net.minecraft.block.CropBlock;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(CropBlock.class)
public class CropBlockMixin {
    // True while the extra attempt runs, so that attempt doesn't trigger another extra attempt (infinite recursion).
    @Unique
    private static boolean farmingplus$boosting = false;

    // Helper function
    @Unique
    private static void farmingplus$useUpFertilizer(BlockPos pos, World world) {
        BlockState after = world.getBlockState(pos);
        if (after.getBlock() instanceof CropBlock crop && crop.isMature(after)) {
            ModAttachments.setFertilized(world, pos.down(), after, false);
        }
    }

    // randomTick function
    @Inject(at = @At("TAIL"), method = "randomTick")
    private void farmingplus$fertilizerBoost(BlockState state, ServerWorld world, BlockPos pos, Random random, CallbackInfo ci) {
        BlockState blockStateDown = world.getBlockState(pos.down());
        if (farmingplus$boosting || !ModAttachments.isFertilized(blockStateDown)) {
            return;
        }

        farmingplus$boosting = true;
        try {
            // Vanilla's attempt may have changed or removed the crop, so read the current state.
            BlockState current = world.getBlockState(pos);
            if (current.getBlock() instanceof CropBlock) {
                current.randomTick(world, pos, random);
            }
        } finally {
            farmingplus$boosting = false;
        }

        farmingplus$useUpFertilizer(pos, world);
    }

    // applyGrowth function
    @Inject(at = @At("TAIL"), method = "applyGrowth")
    private void farmingplus$growth(World world, BlockPos pos, BlockState state, CallbackInfo ci) {
        BlockState blockStateDown = world.getBlockState(pos.down());
        if (!ModAttachments.isFertilized(blockStateDown)) {
            return;
        }

        farmingplus$useUpFertilizer(pos, world);
    }
}
