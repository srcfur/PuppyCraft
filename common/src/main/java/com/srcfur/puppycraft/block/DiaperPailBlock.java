package com.srcfur.puppycraft.block;

import com.mojang.serialization.MapCodec;
import com.srcfur.badhygiene.block.entity.BadHygieneBlockEntities;
import com.srcfur.badhygiene.block.entity.WashingMachineEntity;
import com.srcfur.puppycraft.block.entity.DiaperPailEntity;
import com.srcfur.puppycraft.block.entity.PuppyCraftBlockEntities;
import com.srcfur.puppycraft.item.PuppyCraftItems;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.BlockHitResult;
import org.jetbrains.annotations.NotNull;
import org.jspecify.annotations.Nullable;

public class DiaperPailBlock extends BaseEntityBlock {
    protected DiaperPailBlock(Properties properties) {
        super(properties);
    }
    public static final EnumProperty<@NotNull Direction> FACING = BlockStateProperties.FACING;
    public static final IntegerProperty DIAPERSHELD = IntegerProperty.create("diapers", 0, 8);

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
        if(itemStack.is(PuppyCraftItems.DiaperTrash.get())){
            if(((DiaperPailEntity)level.getBlockEntity(pos)).popInDiaper(itemStack)){
                player.setItemInHand(hand, ItemStack.EMPTY);
                return InteractionResult.SUCCESS;
            }
        }else{
            if(level.isClientSide()) return InteractionResult.SUCCESS;
            player.openMenu((MenuProvider) level.getBlockEntity(pos));
            return InteractionResult.SUCCESS;
        }
        return InteractionResult.FAIL;
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(FACING);
        builder.add(DIAPERSHELD);
    }

    @Override
    public @Nullable BlockState getStateForPlacement(BlockPlaceContext context) {
        return super.getStateForPlacement(context).setValue(FACING, context.getHorizontalDirection().getOpposite()).setValue(DIAPERSHELD, 0);
    }

    @Override
    public @Nullable <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState blockState, BlockEntityType<T> type) {
        return createTickerHelper(type, PuppyCraftBlockEntities.DiaperPail.getType(), DiaperPailEntity::Tick);
    }
}
