package com.enphia.farmingplus.mixin;

import com.enphia.farmingplus.attachments.ModAttachments;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.FarmlandBlock;
import net.minecraft.state.StateManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(FarmlandBlock.class)
public abstract class FarmlandBlockMixin extends Block{
    public FarmlandBlockMixin(Settings settings) {
        super(settings);
    }

    @Inject(at = @At("TAIL"), method = "appendProperties")
    private void farmingplus$appendFertilizedProperty(StateManager.Builder<Block, BlockState> builder, CallbackInfo ci) {
        builder.add(ModAttachments.FERTILIZED);
    }
    @Inject(method = "<init>", at = @At("TAIL"))
    private void farmingplus$onConstruct(AbstractBlock.Settings settings, CallbackInfo ci){
        setDefaultState(getDefaultState().with(ModAttachments.FERTILIZED, false));
    }
}
