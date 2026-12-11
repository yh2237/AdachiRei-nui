package dev._0yh.adachireiNui.item;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.level.block.Block;

/**
 * Block item for the plushies. The client renders it with
 * {@code AdachireiNuiItemRenderer}, registered from {@code AdachireiNuiClient}, so this
 * class has no client-only references and is safe to load on a dedicated server.
 */
public class AdachireiNuiBlockItem extends BlockItem {
    private final ResourceLocation modelId;

    public AdachireiNuiBlockItem(Block block, Properties props, ResourceLocation modelId) {
        super(block, props);
        this.modelId = modelId;
    }

    public ResourceLocation modelId() {
        return modelId;
    }
}
