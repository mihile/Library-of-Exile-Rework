package com.robertx22.orbs_of_crafting.register.reqs.vanilla;

import com.robertx22.library_of_exile.localization.ExileTranslation;
import com.robertx22.library_of_exile.localization.TranslationBuilder;
import com.robertx22.library_of_exile.localization.TranslationType;
import com.robertx22.library_of_exile.main.Ref;
import com.robertx22.orbs_of_crafting.misc.StackHolder;
import com.robertx22.orbs_of_crafting.register.reqs.ItemReqSers;
import com.robertx22.orbs_of_crafting.register.reqs.base.ItemRequirement;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;

import java.util.Optional;

// tool param is the stack being modified
public class VanillaRequirement extends ItemRequirement {
    transient String desc;
    transient LootItemCondition function;

    public VanillaRequirement(String id, String desc, LootItemCondition function) {
        super(ItemReqSers.VANILLA_CONDITION, id);
        this.desc = desc;
        this.function = function;
    }


    @Override
    public Class<?> getClassForSerialization() {
        return VanillaRequirement.class;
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
        if (function == null) return true;
        if (p.level() instanceof ServerLevel sl) {
            LootParams params = new LootParams.Builder(sl)
                    .withParameter(LootContextParams.ORIGIN, p.position())
                    .withParameter(LootContextParams.THIS_ENTITY, p)
                    .withParameter(LootContextParams.TOOL, obj.stack)
                    .withParameter(LootContextParams.BLOCK_STATE, net.minecraft.world.level.block.Blocks.AIR.defaultBlockState())
                    .create(LootContextParamSets.BLOCK);
            LootContext context = new LootContext.Builder(params).create(Optional.empty());
            return function.test(context);
        }
        return true;
    }

}
