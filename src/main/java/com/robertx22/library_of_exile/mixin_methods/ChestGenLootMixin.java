package com.robertx22.library_of_exile.mixin_methods;

import com.robertx22.library_of_exile.events.base.ExileEvents;
import net.minecraft.core.BlockPos;
import net.minecraft.world.Container;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.RandomizableContainerBlockEntity;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;

public class ChestGenLootMixin {

    public static void onLootGen(Container inventory, LootParams context) {
        com.robertx22.library_of_exile.main.ExileLog.get().log("ChestGenLootMixin: onLootGen called!");
        try {
            boolean hasEntity = context.hasParam(LootContextParams.THIS_ENTITY);
            boolean hasOrigin = context.hasParam(LootContextParams.ORIGIN);
            
            com.robertx22.library_of_exile.main.ExileLog.get().log("ChestGenLootMixin: hasEntity=" + hasEntity + ", hasOrigin=" + hasOrigin);

            if (hasEntity && hasOrigin && context.getParamOrNull(LootContextParams.THIS_ENTITY) instanceof Player player) {
                com.robertx22.library_of_exile.main.ExileLog.get().log("ChestGenLootMixin: Found player " + player.getName().getString());
                BlockEntity chest = null;
                var p = context.getParamOrNull(LootContextParams.ORIGIN);

                BlockPos pos = BlockPos.containing(p);
                com.robertx22.library_of_exile.main.ExileLog.get().log("ChestGenLootMixin: Origin pos=" + pos);

                Level world = player.level();

                if (world == null) {
                    com.robertx22.library_of_exile.main.ExileLog.get().log("ChestGenLootMixin: world is null!");
                    return;
                }
                if (inventory instanceof BlockEntity) {
                    chest = (BlockEntity) inventory;
                }
                if (chest == null) {
                    chest = world.getBlockEntity(pos);
                    com.robertx22.library_of_exile.main.ExileLog.get().log("ChestGenLootMixin: chest lookup by pos=" + (chest != null));
                }

                if (chest instanceof RandomizableContainerBlockEntity) {
                    com.robertx22.library_of_exile.main.ExileLog.get().log("ChestGenLootMixin: Chest is RandomizableContainerBlockEntity, calling ON_CHEST_LOOTED");
                    ExileEvents.ON_CHEST_LOOTED.callEvents(new ExileEvents.OnChestLooted(player, context, inventory, pos));
                } else {
                    com.robertx22.library_of_exile.main.ExileLog.get().log("ChestGenLootMixin: Chest is NOT RandomizableContainerBlockEntity! class=" + (chest != null ? chest.getClass().getName() : "null"));
                }

            } else {
                com.robertx22.library_of_exile.main.ExileLog.get().log("ChestGenLootMixin: Conditions not met. hasEntity=" + hasEntity + ", hasOrigin=" + hasOrigin + ", entity=" + context.getParamOrNull(LootContextParams.THIS_ENTITY));
            }
        } catch (Exception e) {
            com.robertx22.library_of_exile.main.ExileLog.get().warn("ChestGenLootMixin Error", e);
        }
    }

}
