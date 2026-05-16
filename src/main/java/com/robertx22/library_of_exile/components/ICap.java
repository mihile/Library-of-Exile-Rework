package com.robertx22.library_of_exile.components;

import com.robertx22.library_of_exile.main.Packets;
import com.robertx22.library_of_exile.packets.SyncPlayerCapToClient;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.player.Player;
import com.robertx22.library_of_exile.compat.capability.ICapabilitySerializable;
import net.neoforged.neoforge.common.util.INBTSerializable;

public interface ICap extends ICapabilitySerializable<CompoundTag>, INBTSerializable<CompoundTag> {
    public String getCapIdForSyncing();

    @Override
    default CompoundTag serializeNBT(HolderLookup.Provider provider) {
        return serializeNBT();
    }

    @Override
    default void deserializeNBT(HolderLookup.Provider provider, CompoundTag nbt) {
        deserializeNBT(nbt);
    }

    public default void syncToClient(Player player) {
        Packets.sendToClient(player, new SyncPlayerCapToClient(player, getCapIdForSyncing()));
    }

    /**
     * 클라이언트가 SyncPlayerCapToClient 패킷을 수신하여 deserializeNBT()를 완료한 직후 호출됩니다.
     * player 참조 주입, cachedStats 재구성 등 클라이언트 init 후처리에 사용합니다.
     * PlayerData / EntityData에서 override하여 사용하세요.
     */
    public default void onClientReceived(Player player) {
        // 기본 구현: 아무것도 하지 않음. 필요한 구현체에서 override.
    }
}
