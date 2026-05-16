package com.robertx22.library_of_exile.dimension.teleport;

import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;

public class SavedTeleportPos {

    public long pos = 0;
    public double x = 0;
    public double y = 0;
    public double z = 0;
    public String dim = "";

    public ResourceLocation getDimensionId() {
        if (dim.isEmpty()) return ResourceLocation.parse("minecraft:overworld");
        return ResourceLocation.parse(dim);
    }

    public BlockPos getPos() {
        if (x == 0 && y == 0 && z == 0 && pos != 0) {
            return BlockPos.of(pos);
        }
        return BlockPos.containing(x, y, z);
    }

    public double getX() {
        if (x == 0 && y == 0 && z == 0 && pos != 0) return getPos().getX() + 0.5;
        return x;
    }

    public double getY() {
        if (x == 0 && y == 0 && z == 0 && pos != 0) return getPos().getY();
        return y;
    }

    public double getZ() {
        if (x == 0 && y == 0 && z == 0 && pos != 0) return getPos().getZ() + 0.5;
        return z;
    }

    public static SavedTeleportPos from(ResourceLocation dim, BlockPos pos) {
        SavedTeleportPos d = new SavedTeleportPos();
        d.x = pos.getX() + 0.5;
        d.y = pos.getY();
        d.z = pos.getZ() + 0.5;
        d.dim = dim.toString();
        return d;
    }

    public void setFrom(Player p) {
        this.x = p.getX();
        this.y = p.getY();
        this.z = p.getZ();
        this.dim = p.level().dimension().location().toString();
    }

    public boolean isEmpty() {
        return x == 0 && y == 0 && z == 0 && pos == 0 && dim.isEmpty();
    }
}
