package com.enphia.farmingplus.blocks.crops;

import com.enphia.farmingplus.items.ModItems;
import com.mojang.serialization.MapCodec;
import net.minecraft.block.*;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.Properties;
import net.minecraft.util.ActionResult;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;
import net.minecraft.world.WorldView;

public class WildStrawberryBushBlock extends PlantBlock implements Fertilizable {
    public WildStrawberryBushBlock(Settings settings) {
        super(settings);
        setDefaultState(getDefaultState().with(Properties.AGE_3, 0));
    }

    private static final int HARVESTED_AGE = 2;

    @Override
    protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
        super.appendProperties(builder);
        builder.add(Properties.AGE_3);
    }

    @Override
    protected boolean canPlantOnTop(BlockState floor, BlockView world, BlockPos pos) {
        if (floor.isIn(BlockTags.DIRT)) {
            return super.canPlantOnTop(floor, world, pos);
        }
        return false;
    }

    @Override
    protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
        return switch (state.get(Properties.AGE_3)) {
            case 0 -> Block.createCuboidShape(4, 0, 3, 13, 4, 12);
            case 1 -> Block.createCuboidShape(0, 0, 0, 16, 6, 16);
            case 2 -> Block.createCuboidShape(0, 0, 0, 16, 9, 16);
            case 3 -> Block.createCuboidShape(0, 0, 0, 16, 10, 16);
            default -> super.getOutlineShape(state, world, pos, context);
        };
    }

    @Override
    protected boolean hasRandomTicks(BlockState state) {
        if (state.get(Properties.AGE_3) < Properties.AGE_3_MAX) {
            return super.hasRandomTicks(state);
        }
        return false;
    }

    @Override
    protected void randomTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
        super.randomTick(state, world, pos, random);
        if (state.get(Properties.AGE_3) < Properties.AGE_3_MAX) {
            if (random.nextInt(5) == 0) {
                world.setBlockState(pos, state.with(Properties.AGE_3, state.get(Properties.AGE_3) + 1), 2);
            }
        }
    }

    @Override
    protected ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, BlockHitResult hit) {
        if (state.get(Properties.AGE_3) >= Properties.AGE_3_MAX) {
            if (!world.isClient()) {
                Block.dropStack(world, pos, new ItemStack(ModItems.STRAWBERRY, world.random.nextBetween(1, 2)));
                Block.dropStack(world, pos, new ItemStack(ModItems.STRAWBERRY_SEEDS, world.random.nextInt(2)));
                world.setBlockState(pos, state.with(Properties.AGE_3, HARVESTED_AGE));
                world.playSound(null, pos, SoundEvents.BLOCK_SWEET_BERRY_BUSH_PICK_BERRIES, SoundCategory.BLOCKS, 1.0F, 1.0F);
            }
            return ActionResult.SUCCESS;
        }
        return super.onUse(state, world, pos, player, hit);
    }

    @Override
    public boolean isFertilizable(WorldView world, BlockPos pos, BlockState state) {
        return state.get(Properties.AGE_3) < Properties.AGE_3_MAX;
    }

    @Override
    public boolean canGrow(World world, Random random, BlockPos pos, BlockState state) {
        return state.get(Properties.AGE_3) < Properties.AGE_3_MAX;
    }

    @Override
    public void grow(ServerWorld world, Random random, BlockPos pos, BlockState state) {
        if (state.get(Properties.AGE_3) < Properties.AGE_3_MAX) {
            world.setBlockState(pos, state.with(Properties.AGE_3, state.get(Properties.AGE_3) + 1), 2);
        }
    }

    // Codec
    public static final MapCodec<WildStrawberryBushBlock> CODEC = createCodec(WildStrawberryBushBlock::new);

    @Override
    public MapCodec<? extends PlantBlock> getCodec() {
        return CODEC;
    }
}
