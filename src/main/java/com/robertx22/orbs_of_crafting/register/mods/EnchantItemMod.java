package com.robertx22.orbs_of_crafting.register.mods;

import com.robertx22.library_of_exile.localization.ExileTranslation;
import com.robertx22.library_of_exile.localization.TranslationBuilder;
import com.robertx22.library_of_exile.localization.TranslationType;
import com.robertx22.library_of_exile.main.Ref;
import com.robertx22.orbs_of_crafting.misc.StackHolder;
import com.robertx22.orbs_of_crafting.register.mods.base.ItemModification;
import com.robertx22.orbs_of_crafting.register.mods.base.ItemModificationResult;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.enchantment.EnchantmentHelper;

import java.util.Optional;

public class EnchantItemMod extends ItemModification {

    public int levels = 30;

    public EnchantItemMod(String id, int levels) {
        super("enchant_item", id);
        this.levels = levels;
    }

    @Override
    public Class<?> getClassForSerialization() {
        return EnchantItemMod.class;
    }

    @Override
    public void applyMod(Player p, StackHolder stack, ItemModificationResult r) {
        net.minecraft.world.item.ItemStack dummy = new net.minecraft.world.item.ItemStack(net.minecraft.world.item.Items.DIAMOND_PICKAXE);
        if (stack.stack.getItem() instanceof net.minecraft.world.item.SwordItem) {
            dummy = new net.minecraft.world.item.ItemStack(net.minecraft.world.item.Items.DIAMOND_SWORD);
        } else if (stack.stack.getItem() instanceof net.minecraft.world.item.AxeItem) {
            dummy = new net.minecraft.world.item.ItemStack(net.minecraft.world.item.Items.DIAMOND_AXE);
        } else if (stack.stack.getItem() instanceof net.minecraft.world.item.HoeItem) {
            dummy = new net.minecraft.world.item.ItemStack(net.minecraft.world.item.Items.DIAMOND_HOE);
        } else if (stack.stack.getItem() instanceof net.minecraft.world.item.ShovelItem) {
            dummy = new net.minecraft.world.item.ItemStack(net.minecraft.world.item.Items.DIAMOND_SHOVEL);
        }

        dummy = EnchantmentHelper.enchantItem(p.level().getRandom(), dummy, levels, p.level().registryAccess(), Optional.empty());
        
        net.minecraft.world.item.enchantment.ItemEnchantments enchantments = dummy.get(net.minecraft.core.component.DataComponents.ENCHANTMENTS);
        if (enchantments != null && !enchantments.isEmpty()) {
            stack.stack.set(net.minecraft.core.component.DataComponents.ENCHANTMENTS, enchantments);
        } else {
            // fallback to original behavior if dummy failed
            stack.stack = EnchantmentHelper.enchantItem(p.level().getRandom(), stack.stack, levels, p.level().registryAccess(), Optional.empty());
        }

        super.applyMod(p, stack, r);
    }

    @Override
    public void applyINTERNAL(StackHolder stack, ItemModificationResult r) {
    }

    @Override
    public OutcomeType getOutcomeType() {
        return OutcomeType.GOOD;
    }

    @Override
    public MutableComponent getDescWithParams() {
        return this.getTranslation(TranslationType.DESCRIPTION).getTranslatedName();
    }

    @Override
    public TranslationBuilder createTranslationBuilder() {
        return TranslationBuilder.of(Ref.MODID)
                .desc(ExileTranslation.registry(this, "Enchants with " + levels + " levels"));
    }

}
