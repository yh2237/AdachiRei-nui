package dev._0yh.adachireiNui.item;

import dev._0yh.adachireiNui.client.render.AdachireiNuiItemRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.client.extensions.common.IClientItemExtensions;

import java.util.function.Consumer;

public class AdachireiNuiBlockItem extends BlockItem {
    private final ResourceLocation modelId;

    public AdachireiNuiBlockItem(Block block, Properties props, ResourceLocation modelId) {
        super(block, props);
        this.modelId = modelId;
    }

    // Forge only calls this on the physical client; the renderer lives in a client-only class
    // so that a dedicated server never loads rendering code.
    // It runs inside Item's constructor, before modelId is assigned, so the renderer reads it lazily.
    @Override
    public void initializeClient(Consumer<IClientItemExtensions> consumer) {
        consumer.accept(AdachireiNuiItemRenderer.extensions(() -> modelId));
    }
}
