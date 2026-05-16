package com.robertx22.orbs_of_crafting.register.reqs;

import com.robertx22.library_of_exile.localization.ExileTranslation;
import com.robertx22.library_of_exile.localization.TranslationBuilder;
import com.robertx22.library_of_exile.localization.TranslationType;
import com.robertx22.library_of_exile.main.Ref;
import com.robertx22.orbs_of_crafting.misc.StackHolder;
import com.robertx22.orbs_of_crafting.register.reqs.base.ItemRequirement;
import com.robertx22.orbs_of_crafting.register.reqs.ItemReqSers;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.player.Player;

public class ItemTagRequirement extends ItemRequirement {
    public String tag;
    public String desc;

    public ItemTagRequirement(String id, String tag, String desc) {
        super(ItemReqSers.ITEM_TAG, id);
        this.tag = tag;
        this.desc = desc;
    }

    @Override
    public Class<?> getClassForSerialization() {
        return ItemTagRequirement.class;
    }

    @Override
    public MutableComponent getDescWithParams() {
        return getTranslation(TranslationType.DESCRIPTION).getTranslatedName();
    }

    @Override
    public TranslationBuilder createTranslationBuilder() {
        return TranslationBuilder.of(Ref.MODID)
                .desc(ExileTranslation.registry(this, desc)
                );
    }

    @Override
    public boolean isValid(Player p, StackHolder obj) {
        if (tag == null || tag.isEmpty()) return true;
        boolean hasTag = obj.stack.is(TagKey.create(Registries.ITEM, ResourceLocation.parse(tag)));
        if (!hasTag && tag.equals("minecraft:tools")) {
            // fallback for tools if tag fails for some reason
            // SwordItem is a TieredItem, so we MUST explicitly exclude it here
            return (obj.stack.getItem() instanceof net.minecraft.world.item.TieredItem && !(obj.stack.getItem() instanceof net.minecraft.world.item.SwordItem)) 
                   || obj.stack.getItem() instanceof net.minecraft.world.item.DiggerItem;
        }
        return hasTag;
    }
}
