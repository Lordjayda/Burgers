package net.lordjayda.burgers.block.custom;

import net.lordjayda.burgers.block.entity.custom.AssemblerBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

public class Assembler extends BaseEntityBlock {
    private static final VoxelShape SHAPE = Shapes.or(
            // Kleine Bodenplatte
            Block.box(6, 0, 6, 10, 1, 10),

            // Mittlerer Ständer
            Block.box(7, 1, 7, 9, 9, 9),

            // Große Tischplatte
            Block.box(3, 9, 3, 13, 10, 13)
    );

    public Assembler(Properties properties) {
        super(properties);
    }


    @Override
    protected @NonNull VoxelShape getShape(@NonNull BlockState state, @NonNull BlockGetter level, @NonNull BlockPos pos, @NonNull CollisionContext context) {
        return SHAPE;
    }

    @Override
    public @Nullable BlockEntity newBlockEntity(@NonNull BlockPos worldPosition, @NonNull BlockState blockState) {
        return new AssemblerBlockEntity(worldPosition, blockState);
    }

    @Override
    public void playerDestroy(ServerLevel level, @NonNull ServerPlayer player, @NonNull BlockPos pos, @NonNull BlockState state,
                              @Nullable BlockEntity blockEntity, @NonNull ItemStack destroyedWith) {
        if(level.getBlockEntity(pos) instanceof AssemblerBlockEntity pedestalBlockEntity) {
            pedestalBlockEntity.drops();
            level.updateNeighbourForOutputSignal(pos, this);
        }

        super.playerDestroy(level, player, pos, state, blockEntity, destroyedWith);
    }

    @Override
    protected @NonNull InteractionResult useWithoutItem(@NonNull BlockState state, Level level, @NonNull BlockPos pos, @NonNull Player player, @NonNull BlockHitResult hitResult) {
        if (!level.isClientSide()) {
            BlockEntity blockEntity = level.getBlockEntity(pos);

            if (blockEntity instanceof AssemblerBlockEntity assembler) {
                player.openMenu(assembler);
            }
        }
        return InteractionResult.SUCCESS;
    }
}