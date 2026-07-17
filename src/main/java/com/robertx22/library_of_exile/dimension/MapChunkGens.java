package com.robertx22.library_of_exile.dimension;

import com.mojang.serialization.MapCodec;
import com.robertx22.library_of_exile.events.base.EventConsumer;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.neoforged.bus.api.IEventBus;
import com.robertx22.library_of_exile.main.CommonInit;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;

public class MapChunkGens {

    public static void init() {

    }

    //Simple empty chunk gen all my small map-dimension mods can use
    // the map stuff is generated in the event
    public static void registerMapChunkGenerator(ResourceLocation id, EventConsumer<MapChunkGenEvent> e) {
        IEventBus bus = CommonInit.MOD_BUS;

        DeferredRegister<MapCodec<? extends ChunkGenerator>> DEF = DeferredRegister.create(Registries.CHUNK_GENERATOR, id.getNamespace());

        DEF.register(bus);
        
        MapCodec<MapChunkGenerator> codec = MapChunkGenerator.createCodec();
        DeferredHolder CHUNK_GEN = DEF.register(id.getPath(), () -> codec);

        MapGenEvents.MAP_CHUNK_GEN.register(e);

    }
}
