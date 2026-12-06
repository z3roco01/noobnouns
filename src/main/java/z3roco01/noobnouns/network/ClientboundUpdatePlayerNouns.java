package z3roco01.noobnouns.network;

import com.mojang.serialization.Codec;
import net.fabricmc.fabric.api.networking.v1.FriendlyByteBufs;
import net.minecraft.core.UUIDUtil;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.ExtraCodecs;
import z3roco01.noobnouns.Noobnouns;

import java.util.UUID;

/**
 * Updates/adds a players nouns to a client, used when theyre changed or a plater joins
 */
public record ClientboundUpdatePlayerNouns(UUID playerUUID, String name, String pronouns) implements CustomPacketPayload {
    public static final Identifier ID = Noobnouns.id("update_player_nouns");
    public static final CustomPacketPayload.Type<ClientboundUpdatePlayerNouns> TYPE = new CustomPacketPayload.Type<>(ID);
    public static final StreamCodec<FriendlyByteBuf, ClientboundUpdatePlayerNouns> CODEC = StreamCodec.composite(
            UUIDUtil.STREAM_CODEC, ClientboundUpdatePlayerNouns::playerUUID,
            ByteBufCodecs.STRING_UTF8, ClientboundUpdatePlayerNouns::name,
            ByteBufCodecs.STRING_UTF8, ClientboundUpdatePlayerNouns::pronouns,
            ClientboundUpdatePlayerNouns::new
    );

    public ClientboundUpdatePlayerNouns(UUID player) {
        this(player, Noobnouns.nounStore.getName(player), Noobnouns.nounStore.getPronouns(player));
    }

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
