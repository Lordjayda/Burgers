package net.lordjayda.burgers.creativemodetab;

import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.lordjayda.burgers.Burgers;
import net.lordjayda.burgers.block.ModBlocks;
import net.lordjayda.burgers.block.entity.ModBlockEntities;
import net.lordjayda.burgers.item.ModItems;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;

public class ModCreativeModeTabs {
    public static final CreativeModeTab burger_tab = Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB,
            Burgers.res("burgers"),
            FabricCreativeModeTab.builder().icon(()-> new ItemStack(ModItems.BURGER))
                            .title(Component.translatable("creativemodetab.burgers.burgers"))
                            .displayItems((parameters, output) ->{
                                output.accept(ModItems.BURGER);
                                output.accept(ModItems.TOMATO);
                                output.accept(ModItems.TOMATO_SLICE);
                                output.accept(ModItems.TOMATO_SEED);
                                output.accept(ModItems.LETTUCEHEAD);
                                output.accept(ModItems.LETTUCE);
                                output.accept(ModItems.LETTUCE_SEED);
                                output.accept(ModItems.BUN);
                                output.accept(ModItems.TOP_BUN);
                                output.accept(ModItems.BOTTOM_BUN);
                                output.accept(ModItems.PATTY);
                                output.accept(ModItems.RAW_PATTY);
                                output.accept(ModItems.PATTY_CHICKEN);
                                output.accept(ModItems.RAW_PATTY_CHICKEN);
                                output.accept(ModBlocks.CUTTING_BOARD);
                                output.accept(ModBlocks.ASSEMBLER);
                                output.accept(ModItems.FRIES);
                                output.accept(ModItems.SALT);
                            }).build());
//hier neuen output für etwas im creative tab
    public static void registerModCreativeModeTabs(){
        Burgers.LOGGER.info("Tabs registriert für" + Burgers.MOD_ID);
    }
}