package com.robertx22.library_of_exile.command_wrapper;

import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.arguments.ResourceLocationArgument;
import net.minecraft.resources.ResourceLocation;

import static net.minecraft.commands.Commands.argument;

public class ResourceLocationWrapper extends ArgumentWrapper<ResourceLocation> {

    public ResourceLocationWrapper(String argName) {
        super(argName);
    }

    @Override
    public ResourceLocation getter(CommandContext<CommandSourceStack> ctx) {
        return ResourceLocationArgument.getId(ctx, argName);
    }

    @Override
    public String id() {
        return "resource_location";
    }

    @Override
    public RequiredArgumentBuilder getType() {
        return argument(argName, ResourceLocationArgument.id());
    }
}
