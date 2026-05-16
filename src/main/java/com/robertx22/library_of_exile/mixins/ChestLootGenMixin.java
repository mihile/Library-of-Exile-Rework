package com.robertx22.library_of_exile.mixins;

import com.robertx22.library_of_exile.mixin_methods.ChestGenLootMixin;
import com.robertx22.library_of_exile.mixin_methods.OnBlockDropFarming;
import com.robertx22.library_of_exile.mixin_methods.OnBlockDropMining;
import net.minecraft.world.Container;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.LootTable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.List;

@Mixin(LootTable.class)
public abstract class ChestLootGenMixin {

    @Inject(method = "fill", at = @At(value = "HEAD"), remap = false, require = 0)
    public void onLootGen(Container pContainer, LootParams pParams, long pSeed, CallbackInfo ci) {
        onLootGenInternal(pContainer, pParams, ci);
    }

    @Inject(method = "m_79123_", at = @At(value = "HEAD"), remap = false, require = 0)
    public void onLootGenObf(Container pContainer, LootParams pParams, long pSeed, CallbackInfo ci) {
        onLootGenInternal(pContainer, pParams, ci);
    }

    private void onLootGenInternal(Container pContainer, LootParams pParams, CallbackInfo ci) {
        com.robertx22.library_of_exile.main.ExileLog.get().log("ChestLootGenMixin: fill called for chest!");
        try {
            ChestGenLootMixin.onLootGen(pContainer, pParams);
        } catch (Exception e) {
            com.robertx22.library_of_exile.main.ExileLog.get().warn("ChestLootGenMixin fill error", e);
        }
    }

    @Inject(method = "getRandomItems(Lnet/minecraft/world/level/storage/loot/LootParams;)Lit/unimi/dsi/fastutil/objects/ObjectArrayList;", at = @At(value = "HEAD"), remap = false, require = 0)
    public void onLootGenDebug(LootParams params, CallbackInfoReturnable<List<ItemStack>> ci) {
        System.out.println("ChestLootGenMixin: getRandomItems(LootParams) HEAD called!");
    }

    @Inject(method = "m_230922_", at = @At(value = "HEAD"), remap = false, require = 0)
    public void onLootGenDebugObf(LootParams params, CallbackInfoReturnable<List<ItemStack>> ci) {
        System.out.println("ChestLootGenMixin: getRandomItems(LootParams) HEAD called!");
    }

    @Inject(method = "getRandomItems(Lnet/minecraft/world/level/storage/loot/LootParams;)Lit/unimi/dsi/fastutil/objects/ObjectArrayList;", at = @At(value = "TAIL"), remap = false, require = 0)
    public void onLootGen(LootParams params, CallbackInfoReturnable<List<ItemStack>> ci) {
        onLootGenTailInternal(params, ci);
    }

    @Inject(method = "m_230922_", at = @At(value = "TAIL"), remap = false, require = 0)
    public void onLootGenTailObf(LootParams params, CallbackInfoReturnable<List<ItemStack>> ci) {
        onLootGenTailInternal(params, ci);
    }

    private void onLootGenTailInternal(LootParams params, CallbackInfoReturnable<List<ItemStack>> ci) {
        try {
            // Convert LootParams to LootContext for 1.21.1
            var context = new net.minecraft.world.level.storage.loot.LootContext.Builder(params).create(java.util.Optional.empty());
            // This is used for block drops like mining/farming
            OnBlockDropMining.run(context, ci);
            OnBlockDropFarming.run(context, ci);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}