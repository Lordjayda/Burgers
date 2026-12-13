package net.lordjayda.erstemod;

import net.fabricmc.api.ClientModInitializer;
import net.lordjayda.erstemod.block.entity.ModBlockEntities;
import net.lordjayda.erstemod.block.entity.renderer.AssemblerBlockEntityRenderer;
import net.lordjayda.erstemod.menu.ModMenuTypes;
import net.lordjayda.erstemod.menu.custom.AssemblerScreen;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderers;
import net.minecraft.core.WritableRegistry;
import net.minecraft.core.registries.BuiltinRegistryBuilder;

public class ErstemodClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        BlockEntityRenderers.register((WritableRegistry<BlockEntityRendererProvider<?,?>>) BuiltInClientRegistries.BLOCK_ENTITY_RENDERER, ModBlockEntities.cuttingboard_be, AssemblerBlockEntityRenderer::new);
        MenuScreens.register((WritableRegistry<MenuScreens.ScreenConstructor<?,?>>) BuiltInClientRegistries.MENU_SCREEN, ModMenuTypes.ASSEMBLER_MENU, AssemblerScreen::new);
    }
}