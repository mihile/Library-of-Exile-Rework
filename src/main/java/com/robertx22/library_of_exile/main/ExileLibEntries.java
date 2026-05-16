package com.robertx22.library_of_exile.main;
import com.robertx22.library_of_exile.components.EntityInfoComponent;
import com.robertx22.library_of_exile.components.PlayerDataCapability;
import com.robertx22.library_of_exile.entries.TeleportBackBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.attachment.AttachmentType;
import net.neoforged.neoforge.registries.DeferredHolder;

import java.util.function.Supplier;

public class ExileLibEntries {

    public static DeferredHolder<Block, TeleportBackBlock> TELEPORT_BACK_BLOCK = CommonInit.BLOCKS.register("teleport_back", () -> new TeleportBackBlock());
    public static DeferredHolder<Item, BlockItem> TELEPORT_BACK_BLOCK_ITEM = CommonInit.ITEMS.register("teleport_back", () -> new BlockItem(TELEPORT_BACK_BLOCK.get(), new Item.Properties().stacksTo(64)));

    public static final DeferredHolder<AttachmentType<?>, AttachmentType<PlayerDataCapability>> PLAYER_DATA =
            CommonInit.ATTACHMENT_TYPES.register("player_data",
                    () -> AttachmentType.serializable((Supplier<PlayerDataCapability>) () -> new PlayerDataCapability(null)).copyOnDeath().build());

    public static final java.util.function.Supplier<net.neoforged.neoforge.attachment.AttachmentType<com.robertx22.library_of_exile.components.EntityInfoComponent.DefaultImpl>> ENTITY_INFO = CommonInit.ENTITY_INFO;

    public static final DeferredHolder<AttachmentType<?>, AttachmentType<com.robertx22.library_of_exile.components.LibChunkCap>> CHUNK_DATA =
            CommonInit.ATTACHMENT_TYPES.register("chunk_data",
                    () -> AttachmentType.serializable((Supplier<com.robertx22.library_of_exile.components.LibChunkCap>) () -> new com.robertx22.library_of_exile.components.LibChunkCap(null)).build());

    public static void init() {

    }
}
