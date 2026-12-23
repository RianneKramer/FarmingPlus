package com.enphia.farmingplus.blocks.trees;

import com.mojang.serialization.MapCodec;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.TintedParticleLeavesBlock;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.Properties;
import net.minecraft.util.ActionResult;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.World;

public class AppleLeavesBlock extends TintedParticleLeavesBlock {
    static final int APPLE_DROPS = 1;
    static final int HARVESTED_AGE = 0;

    public AppleLeavesBlock(Settings settings) {
        super(0.01F, settings);
        setDefaultState(getDefaultState().with(Properties.AGE_2, 0));
    }

    @Override
    protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
        super.appendProperties(builder);
        builder.add(Properties.AGE_2);
    }

    @Override
    protected boolean hasRandomTicks(BlockState state) {
        return state.get(Properties.AGE_2) < Properties.AGE_2_MAX || super.hasRandomTicks(state);
    }

    @Override
    protected void randomTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
        super.randomTick(state, world, pos, random);
        BlockState newState = world.getBlockState(pos);
        if (!newState.isOf(this)) {
            return;
        }
        if (newState.get(Properties.AGE_2) < Properties.AGE_2_MAX) {
            if (random.nextInt(5) == 0) {
                world.setBlockState(pos, newState.with(Properties.AGE_2, newState.get(Properties.AGE_2) + 1), 2);
            }
        }
    }

    @Override
    protected ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, BlockHitResult hit) {
        if (state.get(Properties.AGE_2) != Properties.AGE_2_MAX) {
            return super.onUse(state, world, pos, player, hit);
        }

        if (world.isClient()) {
            return ActionResult.SUCCESS;
        }

        Block.dropStack(world, pos, new ItemStack(Items.APPLE, APPLE_DROPS));
        world.setBlockState(pos, state.with(Properties.AGE_2, HARVESTED_AGE), 2);
        world.playSound(null, pos, SoundEvents.BLOCK_SWEET_BERRY_BUSH_PICK_BERRIES, SoundCategory.BLOCKS, 1.0F, 1.0F);
        return ActionResult.SUCCESS;
    }

    // Codec
    public static final MapCodec<AppleLeavesBlock> CODEC = createCodec(AppleLeavesBlock::new);

    @Override
    public MapCodec<? extends TintedParticleLeavesBlock> getCodec() {
        return CODEC;
    }
}
