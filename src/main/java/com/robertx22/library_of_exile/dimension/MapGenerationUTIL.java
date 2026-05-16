package com.robertx22.library_of_exile.dimension;

import com.robertx22.library_of_exile.main.ExileLog;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplateManager;
import net.neoforged.neoforge.server.ServerLifecycleHooks;

import java.util.Random;

public class MapGenerationUTIL {
    public static Random createRandom(Level level, ChunkPos start) {
        long worldSeed = level.getServer().getWorldData().worldGenOptions().seed();
        int chunkX = start.x;
        int chunkZ = start.z;
        long newSeed = (worldSeed + (long) (chunkX * chunkX * 4987142) + (long) (chunkX * 5947611) + (long) (chunkZ * chunkZ) * 4392871L + (long) (chunkZ * 389711) ^ worldSeed);
        return new Random(newSeed);
    }

    public static Random createRandom(ChunkPos start) {
        return createRandom(ServerLifecycleHooks.getCurrentServer().overworld(), start);
    }

    public static boolean spawnStructure(ServerLevelAccessor level, ChunkPos cpos, StructureTemplateManager man, int y, ResourceLocation room, boolean errorIfMissing) {

        try {
            // Using the template manager from the level if not provided, though it's usually passed.
            if (man == null && level instanceof ServerLevel sl) {
                man = sl.getStructureManager();
            }

            var opt = man.get(room);
            if (opt.isPresent()) {
                var template = opt.get();
                
                // IMPORTANT: Use bounding box to restrict placement to the current chunk
                // This is the key to fixing "setBlock in a far chunk" in 1.21.1
                var chunkBB = new net.minecraft.world.level.levelgen.structure.BoundingBox(
                    cpos.getMinBlockX(), level.getMinBuildHeight(), cpos.getMinBlockZ(),
                    cpos.getMaxBlockX(), level.getMaxBuildHeight(), cpos.getMaxBlockZ()
                );

                StructurePlaceSettings settings = new StructurePlaceSettings()
                        .setMirror(Mirror.NONE)
                        .setRotation(Rotation.NONE)
                        .setIgnoreEntities(false)
                        .setBoundingBox(chunkBB); // Restrict to current chunk
                
                BlockPos position = cpos.getBlockAt(0, y, 0);

                if (template.getSize().getX() > 16 || template.getSize().getZ() > 16) {
                    // If it's bigger than 16x16, we still let it try but restricted to BB
                }

                template.placeInWorld(level, position, position, settings, level.getRandom(), 2 | 16); // 2: Block.UPDATE_CLIENTS, 16: Block.UPDATE_INVISIBLE
            } else {
                if (errorIfMissing) {
                    ExileLog.get().warn("FATAL ERROR: Structure does not exist (" + room.toString() + ")");
                }
                return false;
            }

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }

        return true;
    }

}
