package com.avi.skram.network;

import com.avi.skram.Skram;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;
import org.jetbrains.annotations.NotNull;

public record FavoriteSpellPacket(String name, boolean favorite) implements CustomPacketPayload {
  public static final CustomPacketPayload.Type<@NotNull FavoriteSpellPacket> TYPE =
    new CustomPacketPayload.Type<>(Identifier.fromNamespaceAndPath(Skram.MODID, "favorite_spell_packet"));

  public static final StreamCodec<ByteBuf, FavoriteSpellPacket> STREAM_CODEC = StreamCodec.composite(
    ByteBufCodecs.STRING_UTF8,
    FavoriteSpellPacket::name,
    ByteBufCodecs.BOOL,
    FavoriteSpellPacket::favorite,
    FavoriteSpellPacket::new
  );

  @Override
  public @NotNull CustomPacketPayload.Type<? extends @NotNull CustomPacketPayload> type() {
    return TYPE;
  }
}
