package com.robertx22.library_of_exile.packets;

import com.robertx22.library_of_exile.components.ICap;
import com.robertx22.library_of_exile.components.PlayerCapabilities;
import com.robertx22.library_of_exile.main.MyPacket;
import com.robertx22.library_of_exile.main.Ref;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

public class SyncPlayerCapToClient extends MyPacket<SyncPlayerCapToClient> {

    public String capid;
    public CompoundTag nbt;

    /**
     * 클라이언트 수신 시 capid → ICap을 얻기 위한 조회 함수 레지스트리.
     * PlayerCapabilities 맵이 비어있을 때(NeoForge Data Attachment 방식) 사용합니다.
     * 각 Capability 구현체에서 이 맵에 자신의 capid를 등록해야 합니다.
     */
    public static final Map<String, Function<Player, ICap>> ATTACHMENT_LOOKUP = new HashMap<>();

    public SyncPlayerCapToClient() {

    }

    /**
     * 레거시 생성자: PlayerCapabilities 맵에서 ICap을 조회하여 직렬화합니다.
     * PlayerCapabilities.get()이 null을 반환할 경우 빈 패킷을 전송합니다(NPE 방지).
     */
    public SyncPlayerCapToClient(Player player, String capid) {
        this.capid = capid;
        ICap cap = PlayerCapabilities.get(player, capid);
        if (cap != null) {
            this.nbt = cap.serializeNBT();
        } else {
            // PlayerCapabilities 맵이 비어 있으면 ATTACHMENT_LOOKUP 시도
            Function<Player, ICap> lookup = ATTACHMENT_LOOKUP.get(capid);
            if (lookup != null) {
                ICap attachmentCap = lookup.apply(player);
                if (attachmentCap != null) {
                    this.nbt = attachmentCap.serializeNBT();
                }
            }
            if (this.nbt == null) {
                this.nbt = new CompoundTag(); // fallback: 빈 태그 (NPE 방지)
            }
        }
    }

    /**
     * 직접 NBT를 제공하는 새 생성자.
     * PlayerCapabilities 맵을 거치지 않고 직접 직렬화된 데이터를 전송합니다.
     */
    public SyncPlayerCapToClient(String capid, CompoundTag nbt) {
        this.capid = capid;
        this.nbt = nbt != null ? nbt : new CompoundTag();
    }

    @Override
    public ResourceLocation getIdentifier() {
        return ResourceLocation.fromNamespaceAndPath(Ref.MODID, "syncplayercap");
    }

    @Override
    public void loadFromData(FriendlyByteBuf tag) {
        capid = tag.readUtf(100);
        nbt = tag.readNbt();
    }

    @Override
    public void saveToData(FriendlyByteBuf tag) {
        tag.writeUtf(capid, 100);
        tag.writeNbt(nbt);
    }

    @Override
    public void onReceived(ExilePacketContext ctx) {
        try {
            Player player = ctx.getPlayer();

            if (player.level().isClientSide) { // just an extra check

                // 1) 먼저 PlayerCapabilities 맵에서 조회 (레거시 지원)
                ICap cap = PlayerCapabilities.get(player, capid);
                if (cap != null) {
                    cap.deserializeNBT(nbt);
                    return;
                }

                // 2) ATTACHMENT_LOOKUP에서 조회 (NeoForge Data Attachment 지원)
                Function<Player, ICap> lookup = ATTACHMENT_LOOKUP.get(capid);
                if (lookup != null) {
                    ICap attachmentCap = lookup.apply(player);
                    if (attachmentCap != null) {
                        // 1. 역직렬화 전에 player 참조를 먼저 주입하여 registryAccess()가 가능하도록 함
                        attachmentCap.onClientReceived(player);
                        // 2. NeoForge 1.21.1+ Provider 기반 역직렬화 호출
                        attachmentCap.deserializeNBT(player.level().registryAccess(), nbt);
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public MyPacket<SyncPlayerCapToClient> newInstance() {
        return new SyncPlayerCapToClient();
    }
}
