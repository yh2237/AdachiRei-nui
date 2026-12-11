package dev._0yh.adachireiNui.client;

import dev._0yh.adachireiNui.AdachireiNui;
import dev._0yh.adachireiNui.client.render.AdachireiNuiBlockEntityRenderer;
import dev._0yh.adachireiNui.client.render.AdachireiNuiItemRenderer;
import dev._0yh.adachireiNui.config.AdachireiConfig;
import dev._0yh.adachireiNui.item.AdachireiNuiBlockItem;
import net.minecraft.client.renderer.ItemBlockRenderTypes;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderers;
import net.minecraft.world.level.block.Block;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;

/** Client-only setup. Only called on the physical client, so a dedicated server never loads this class. */
public final class AdachireiNuiClient {
    private AdachireiNuiClient() {
    }

    public static void init(IEventBus modBus, ModContainer modContainer) {
        modContainer.registerExtensionPoint(
                IConfigScreenFactory.class,
                (IConfigScreenFactory) (container, parent) -> new AdachireiConfigScreen(parent));
        modBus.addListener(AdachireiNuiClient::onClientSetup);
        modBus.addListener(AdachireiNuiClient::onRegisterClientExtensions);
    }

    private static Block[] plushBlocks() {
        return new Block[] {
                AdachireiNui.ADACHI_BLOCK_5.get(),
                AdachireiNui.ADACHI_BLOCK_6.get(),
                AdachireiNui.ADACHI_BLOCK_7.get()
        };
    }

    private static void onRegisterClientExtensions(final RegisterClientExtensionsEvent event) {
        for (Block block : plushBlocks()) {
            if (block.asItem() instanceof AdachireiNuiBlockItem item) {
                event.registerItem(AdachireiNuiItemRenderer.extensions(item.modelId()), item);
            }
        }
    }

    private static void onClientSetup(final FMLClientSetupEvent event) {
        event.enqueueWork(() -> {
            for (Block block : plushBlocks()) {
                ItemBlockRenderTypes.setRenderLayer(block, RenderType.cutout());
            }

            BlockEntityRenderers.register(
                    AdachireiNui.ADACHIREI_NUI_BLOCK_ENTITY_TYPE.get(),
                    AdachireiNuiBlockEntityRenderer::new);

            if (AdachireiConfig.get().enableCustomSplash) {
                AdachireiSplashFetcher.prefetch();
            }
        });
    }
}
