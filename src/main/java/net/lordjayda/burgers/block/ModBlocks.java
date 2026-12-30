package net.lordjayda.burgers.block;

import net.lordjayda.burgers.Burgers;
import net.lordjayda.burgers.block.custom.Assembler;
import net.lordjayda.burgers.block.custom.LettuceCropBlock;
import net.lordjayda.burgers.block.custom.CuttingBoard;
import net.lordjayda.burgers.block.custom.TomatoCropBlock;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.PushReaction;

import java.util.function.Function;

public class ModBlocks {



    public static final Block CUTTING_BOARD =registerBlock("cutting_board",
            properties -> new CuttingBoard(properties.strength(0.2f)
                    .sound(SoundType.BAMBOO_WOOD)));

    public static final Block ASSEMBLER =registerBlock("assembler",
            properties -> new Assembler(properties.strength(0.2f)
                    .sound(SoundType.BAMBOO_WOOD)));

    public static final Block lettuce_headcrop =registerBlockwithoutBlockItem("lettuce_headcrop",
            properties -> new LettuceCropBlock(properties.noCollision().randomTicks().instabreak().sound(SoundType.CROP)
                    .pushReaction(PushReaction.POPPED)));
    public static final Block tomatocrop =registerBlockwithoutBlockItem("tomatocrop",
            properties -> new TomatoCropBlock(properties.noCollision().randomTicks().instabreak().sound(SoundType.CROP)
                    .pushReaction(PushReaction.POPPED)));
// das kopieren für neuen block

    private static Block registerBlock(String name, Function<BlockBehaviour.Properties, Block> function){
        Block toRegister = function.apply(BlockBehaviour.Properties.of().setId(ResourceKey.create(Registries.BLOCK, Burgers.res(name))));
        registerBlockItems(name, toRegister);
        return Registry.register(BuiltInRegistries.BLOCK, Burgers.res(name),toRegister);
    }

    //block mit blockitem registrierer

    private static Block registerBlockwithoutBlockItem(String name, Function<BlockBehaviour.Properties, Block> function){
        Block toRegister = function.apply(BlockBehaviour.Properties.of().setId(ResourceKey.create(Registries.BLOCK, Burgers.res(name))));
        return Registry.register(BuiltInRegistries.BLOCK, Burgers.res(name),toRegister);
    }
    //block ohne blockitem

    private static void registerBlockItems(String name, Block block) {
        Registry.register(BuiltInRegistries.ITEM, Burgers.res(name),
                new BlockItem(block, new Item.Properties().useBlockDescriptionPrefix()
                        .setId(ResourceKey.create(Registries.ITEM, Burgers.res(name)))));
    }

    public static ResourceKey<Block> getRK(Block block) {
        return BuiltInRegistries.BLOCK.getResourceKey(block).get();
    }


    public static void registerModBlocks (){
        Burgers.LOGGER.info("Registering Mod Blöcke für" + Burgers.MOD_ID);
    }
}
