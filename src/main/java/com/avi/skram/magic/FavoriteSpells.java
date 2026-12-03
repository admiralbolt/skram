package com.avi.skram.magic;

import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.neoforged.neoforge.common.util.ValueIOSerializable;

import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;

public class FavoriteSpells implements ValueIOSerializable {

  public static final String NAME = "favorite_spells";
  public static final int MAX_FAVORITES = 8;
  public static final StreamCodec<ByteBuf, FavoriteSpells> STREAM_CODEC =
    StreamCodec.ofMember(FavoriteSpells::encode, FavoriteSpells::new);

  private final Set<String> spellNames = new LinkedHashSet<>();

  public FavoriteSpells() {
  }

  public FavoriteSpells(ByteBuf buffer) {
    int totalSpells = buffer.readInt();
    for (int i = 0; i < totalSpells; i++) {
      int length = buffer.readInt();
      this.addFavorite(buffer.readCharSequence(length, StandardCharsets.UTF_8).toString());
    }
  }

  public void encode(ByteBuf buffer) {
    buffer.writeInt(this.spellNames.size());
    for (String spellName : this.spellNames) {
      byte[] bytes = spellName.getBytes(StandardCharsets.UTF_8);
      buffer.writeInt(bytes.length);
      buffer.writeBytes(bytes);
    }
  }

  public Set<String> getSpellNames() {
    return Collections.unmodifiableSet(this.spellNames);
  }

  public boolean contains(String spellName) {
    return this.spellNames.contains(spellName);
  }

  public boolean addFavorite(String spellName) {
    if (this.spellNames.contains(spellName)) return true;
    if (this.spellNames.size() >= MAX_FAVORITES) return false;
    return this.spellNames.add(spellName);
  }

  public void removeFavorite(String spellName) {
    this.spellNames.remove(spellName);
  }

  @Override
  public void serialize(ValueOutput output) {
    output.putInt("totalSpells", this.spellNames.size());
    int i = 0;
    for (String spellName : this.spellNames) {
      output.putString("spell_" + i, spellName);
      i++;
    }
  }

  @Override
  public void deserialize(ValueInput input) {
    this.spellNames.clear();
    int totalSpells = input.getIntOr("totalSpells", 0);
    for (int i = 0; i < totalSpells; i++) {
      String spellName = input.getStringOr("spell_" + i, "");
      if (!spellName.isEmpty()) this.addFavorite(spellName);
    }
  }
}
