package com.srcfur.puppycraft.block;

import com.mojang.serialization.MapCodec;
import com.srcfur.badhygiene.block.entity.BadHygieneBlockEntities;
import com.srcfur.badhygiene.block.entity.WashingMachineEntity;
import com.srcfur.puppycraft.block.entity.DiaperPailEntity;
import com.srcfur.puppycraft.block.entity.PuppyCraftBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import org.jspecify.annotations.Nullable;

public class DiaperPailBlock extends BaseEntityBlock {
    protected DiaperPailBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected MapCodec<? extends BaseEntityBlock> codec() {
        return simpleCodec(DiaperBagBlock::new);
    }

    @Override
    public @Nullable BlockEntity newBlockEntity(BlockPos blockPos, BlockState blockState) {
        return new DiaperPailEntity(blockPos, blockState);
    }

    @Override
    protected InteractionResult useItemOn(ItemStack itemStack, BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hitResult) {
        if(hand != InteractionHand.MAIN_HAND) return InteractionResult.PASS;
        if(level.isClientSide()) return InteractionResult.CONSUME;
        player.openMenu((MenuProvider) level.getBlockEntity(pos));
        return InteractionResult.CONSUME;
    }

    @Override
    public @Nullable <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState blockState, BlockEntityType<T> type) {
        return createTickerHelper(type, PuppyCraftBlockEntities.DiaperPail.getType(), DiaperPailEntity::Tick);
    }
}
