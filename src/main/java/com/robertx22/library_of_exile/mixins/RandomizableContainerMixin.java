package com.robertx22.library_of_exile.mixins;

import com.robertx22.library_of_exile.mixin_methods.ChestGenLootMixin;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.entity.RandomizableContainerBlockEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(RandomizableContainerBlockEntity.class)
public abstract class RandomizableContainerMixin {

    static {
        System.out.println("DEBUG: RandomizableContainerMixin class loaded!");
    }

    @Inject(method = "unpackLootTable", at = @At(value = "TAIL"), remap = false, require = 0)
    public void onUnpackLootTable(Player pPlayer, CallbackInfo ci) {
        onUnpackLootTableInternal(pPlayer, ci);
    }

    @Inject(method = "m_307513_", at = @At(value = "TAIL"), remap = false, require = 0)
    public void onUnpackLootTableObf(Player pPlayer, CallbackInfo ci) {
        onUnpackLootTableInternal(pPlayer, ci);
    }

    private void onUnpackLootTableInternal(Player pPlayer, CallbackInfo ci) {
        com.robertx22.library_of_exile.main.ExileLog.get().log("RandomizableContainerMixin: unpackLootTable triggered for player: " + (pPlayer != null ? pPlayer.getName().getString() : "null"));
        RandomizableContainerBlockEntity chest = (RandomizableContainerBlockEntity)(Object)this;
        try {
            if (pPlayer != null && chest.getLevel() != null && !chest.getLevel().isClientSide) {
                com.robertx22.library_of_exile.main.ExileLog.get().log("RandomizableContainerMixin: Calling ON_CHEST_LOOTED at " + chest.getBlockPos());
                com.robertx22.library_of_exile.events.base.ExileEvents.ON_CHEST_LOOTED.callEvents(
                    new com.robertx22.library_of_exile.events.base.ExileEvents.OnChestLooted(pPlayer, null, chest, chest.getBlockPos())
                );
            }
        } catch (Exception e) {
            com.robertx22.library_of_exile.main.ExileLog.get().warn("RandomizableContainerMixin Error", e);
        }
    }
}
