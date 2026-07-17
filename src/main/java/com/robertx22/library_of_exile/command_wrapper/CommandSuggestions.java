package com.robertx22.library_of_exile.command_wrapper;

import com.mojang.brigadier.Message;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.suggestion.SuggestionProvider;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.SharedSuggestionProvider;

import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

public abstract class CommandSuggestions implements SuggestionProvider<CommandSourceStack> {

    public abstract List<String> suggestions();

    public Map<String, Message> suggestionsWithTooltips() {
        return null;
    }

    @Override
    public CompletableFuture<Suggestions> getSuggestions(CommandContext<CommandSourceStack> context,

                                                         SuggestionsBuilder builder) {
        Map<String, Message> tooltips = suggestionsWithTooltips();
        if (tooltips != null) {
            return SharedSuggestionProvider.suggest(tooltips.entrySet(), builder, Map.Entry::getKey, Map.Entry::getValue);
        }
        SharedSuggestionProvider.suggest(this.suggestions(), builder);
        return builder.buildFuture();
    }
}

