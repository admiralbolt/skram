package com.avi.skram.client.screens;

import com.avi.skram.SkramClient;
import com.avi.skram.magic.FavoriteSpells;
import com.avi.skram.magic.SkramMagic;
import com.avi.skram.magic.SpellCastingInfo;
import com.avi.skram.magic.Spellbook;
import com.avi.skram.magic.spells.Spell;
import com.avi.skram.magic.spells.Spells;
import com.avi.skram.network.SpellEquipPacket;
import com.avi.skram.utils.StringUtils;
import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.network.chat.Component;
import net.neoforged.neoforge.client.network.ClientPacketDistributor;

import java.util.List;

public class FavoriteSpellRadialScreen extends Screen {

  private static final int ICON_SIZE = 16;
  private static final int ICON_PADDING = 4;
  private static final int DEAD_ZONE_RADIUS = 18;

  private final List<Spell> favorites;
  private Spell selectedSpell;

  public FavoriteSpellRadialScreen() {
    super(Component.translatable("gui.skram.favorite_spell.radial.title"));
    Minecraft minecraft = Minecraft.getInstance();
    if (minecraft.player == null) {
      this.favorites = List.of();
      return;
    }

    Spellbook spellbook = minecraft.player.getData(SkramMagic.SPELLBOOK);
    FavoriteSpells favoriteSpells = minecraft.player.getData(SkramMagic.FAVORITE_SPELLS);
    this.favorites = favoriteSpells.getSpellNames().stream()
      .filter(spellbook.knownSpells::contains)
      .map(Spells.SPELLS_BY_NAME::get)
      .filter(spell -> spell != null)
      .toList();
  }

  @Override
  public void tick() {
    super.tick();
    if (!this.isOpenKeyDown()) {
      if (this.selectedSpell != null) {
        SpellCastingInfo castingInfo = Minecraft.getInstance().player.getData(SkramMagic.SPELL_CASTING_INFO);
        castingInfo.equippedSpellName = this.selectedSpell.name;
        ClientPacketDistributor.sendToServer(new SpellEquipPacket(this.selectedSpell.name));
      }
      this.onClose();
    }
  }

  @Override
  public void extractBackground(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float partialTick) {
    super.extractBackground(graphics, mouseX, mouseY, partialTick);
    graphics.fill(0, 0, this.width, this.height, 0xA0000000);
  }

  @Override
  public void extractRenderState(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float partialTick) {
    super.extractRenderState(graphics, mouseX, mouseY, partialTick);
    this.selectedSpell = this.getSpellAt(mouseX, mouseY);

    int centerX = this.width / 2;
    int centerY = this.height / 2;
    int radius = this.getRadius();

    for (int i = 0; i < this.favorites.size(); i++) {
      Spell spell = this.favorites.get(i);
      double angle = -Math.PI / 2 + i * (Math.PI * 2 / this.favorites.size());
      int iconX = centerX + (int) Math.round(Math.cos(angle) * radius) - ICON_SIZE / 2;
      int iconY = centerY + (int) Math.round(Math.sin(angle) * radius) - ICON_SIZE / 2;
      boolean selected = spell == this.selectedSpell;

      graphics.fill(
        iconX - ICON_PADDING,
        iconY - ICON_PADDING,
        iconX + ICON_SIZE + ICON_PADDING,
        iconY + ICON_SIZE + ICON_PADDING,
        selected ? 0xE0A08040 : 0xC0303040
      );
      graphics.blit(
        RenderPipelines.GUI_TEXTURED,
        spell.spellIcon,
        iconX,
        iconY,
        0,
        0,
        ICON_SIZE,
        ICON_SIZE,
        16,
        16
      );
    }

    Component centerText = this.selectedSpell == null
      ? Component.translatable("gui.skram.favorite_spell.radial.choose")
      : Component.literal(StringUtils.snakeToTitle(this.selectedSpell.name));
    graphics.text(
      Minecraft.getInstance().font,
      centerText,
      centerX - Minecraft.getInstance().font.width(centerText) / 2,
      centerY - 4,
      0xFFFFFFFF
    );

    if (this.favorites.isEmpty()) {
      Component emptyText = Component.translatable("gui.skram.favorite_spell.radial.empty");
      graphics.text(
        Minecraft.getInstance().font,
        emptyText,
        centerX - Minecraft.getInstance().font.width(emptyText) / 2,
        centerY + 18,
        0xFFFFFFFF
      );
    }
  }

  @Override
  public boolean isPauseScreen() {
    return false;
  }

  private int getRadius() {
    if (this.favorites.isEmpty()) return 56;
    return Math.max(56, (int) Math.ceil(this.favorites.size() * 24.0 / (Math.PI * 2)));
  }

  private boolean isOpenKeyDown() {
    var key = SkramClient.OPEN_FAVORITE_SPELLS.get().getKey();
    return !key.equals(InputConstants.UNKNOWN) && InputConstants.isKeyDown(key.getValue());
  }

  private Spell getSpellAt(int mouseX, int mouseY) {
    if (this.favorites.isEmpty()) return null;

    int deltaX = mouseX - this.width / 2;
    int deltaY = mouseY - this.height / 2;
    if (Math.hypot(deltaX, deltaY) < DEAD_ZONE_RADIUS) return null;

    double angle = Math.atan2(deltaY, deltaX) + Math.PI / 2;
    angle = (angle + Math.PI * 2) % (Math.PI * 2);
    int selectedIndex = (int) Math.round(angle / (Math.PI * 2 / this.favorites.size()));
    return this.favorites.get(Math.floorMod(selectedIndex, this.favorites.size()));
  }
}
