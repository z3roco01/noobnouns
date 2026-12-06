package z3roco01.noobnouns.network;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;
import z3roco01.noobnouns.Noobnouns;

/**
 * Sends all the format strings, used in reponse to ServerboundRequestNouns only
 */
public record ClientboundFormatStrings(String formattingString, String playerListFormat) implements CustomPacketPayload {
    public static final Identifier ID = Noobnouns.id("format_strings");
    public static final CustomPacketPayload.Type<ClientboundFormatStrings> TYPE = new CustomPacketPayload.Type<>(ID);
    public static final StreamCodec<FriendlyByteBuf, ClientboundFormatStrings> CODEC = StreamCodec.composite(
            ByteBufCodecs.STRING_UTF8, ClientboundFormatStrings::formattingString,
            ByteBufCodecs.STRING_UTF8, ClientboundFormatStrings::playerListFormat,
            ClientboundFormatStrings::new
    );

    public ClientboundFormatStrings() {
        this(Noobnouns.CONFIG.formattingString, Noobnouns.CONFIG.playerListFormat);
    }

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
