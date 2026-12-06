package z3roco01.noobnouns.network;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;
import z3roco01.noobnouns.Noobnouns;

/**
 * Requests all the online nouns on player join, will add the player to a list of users with the mod on the server side
 */
public record ServerboundRequestNouns() implements CustomPacketPayload {
    public static final Identifier ID = Noobnouns.id("request_nouns");
    public static final CustomPacketPayload.Type<ServerboundRequestNouns> TYPE = new CustomPacketPayload.Type<>(ID);
    public static final ServerboundRequestNouns INSTANCE = new ServerboundRequestNouns();
    public static final StreamCodec<RegistryFriendlyByteBuf, ServerboundRequestNouns> CODEC = StreamCodec.unit(INSTANCE);

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
