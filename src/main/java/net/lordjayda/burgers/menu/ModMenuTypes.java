package net.lordjayda.burgers.menu;

import net.fabricmc.fabric.api.menu.v1.ExtendedMenuType;
import net.lordjayda.burgers.Burgers;
import net.lordjayda.burgers.menu.custom.AssemblerMenu;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.inventory.MenuType;

public class ModMenuTypes {
    public static final MenuType<AssemblerMenu> ASSEMBLER_MENU =
            Registry.register(BuiltInRegistries.MENU, Burgers.res("assembler_menu"),
                    new ExtendedMenuType<>(AssemblerMenu::new, BlockPos.STREAM_CODEC));


    public static void registerModMenuTypes() {
        Burgers.LOGGER.info("Registering ModMenuTypes for " + Burgers.MOD_ID);
    }
}