package net.lordjayda.burgers.block.entity;

import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder;
import net.lordjayda.burgers.Burgers;
import net.lordjayda.burgers.block.ModBlocks;
import net.lordjayda.burgers.block.entity.custom.AssemblerBlockEntity;
import net.lordjayda.burgers.block.entity.custom.CuttingBoardBlockEntity;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.entity.BlockEntityType;

public class ModBlockEntities {

    public static void registerBlockEntities(){
        Burgers.LOGGER.info("Registriere Block enities für"+ Burgers.MOD_ID);
    }

    public static final BlockEntityType<CuttingBoardBlockEntity> cuttingboard_be=
            Registry.register(BuiltInRegistries.BLOCK_ENTITY_TYPE, Burgers.res("cuttingboard_be"),
                    FabricBlockEntityTypeBuilder.create(CuttingBoardBlockEntity::new, ModBlocks.CUTTING_BOARD) .build());
    public static final BlockEntityType<AssemblerBlockEntity> assembler_be=
            Registry.register(BuiltInRegistries.BLOCK_ENTITY_TYPE, Burgers.res("assembler_be"),
                    FabricBlockEntityTypeBuilder.create(AssemblerBlockEntity::new, ModBlocks.ASSEMBLER) .build());

}
