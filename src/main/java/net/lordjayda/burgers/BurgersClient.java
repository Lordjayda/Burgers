package net.lordjayda.burgers;

import dev.architectury.registry.client.gui.MenuScreenRegistry;
import dev.architectury.registry.client.rendering.BlockEntityRendererRegistry;
import net.fabricmc.api.ClientModInitializer;
import net.lordjayda.burgers.block.entity.ModBlockEntities;
import net.lordjayda.burgers.block.entity.renderer.CuttingBoardBlockEntityRenderer;
import net.lordjayda.burgers.menu.ModMenuTypes;
import net.lordjayda.burgers.menu.custom.AssemblerScreen;

public class BurgersClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        BlockEntityRendererRegistry.register(
                ModBlockEntities.cuttingboard_be,
                CuttingBoardBlockEntityRenderer::new
        );
        MenuScreenRegistry.registerScreenFactory(
                ModMenuTypes.ASSEMBLER_MENU,
                AssemblerScreen::new
        );
    }
}
