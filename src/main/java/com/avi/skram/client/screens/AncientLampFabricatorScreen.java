package com.avi.skram.client.screens;

import com.avi.skram.Skram;
import com.avi.skram.inventory.AncientLampFabricatorMenu;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.MultiLineTextWidget;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Inventory;

public class AncientLampFabricatorScreen extends AbstractContainerScreen<AncientLampFabricatorMenu> {

  private static final Identifier BACKGROUND = Identifier.fromNamespaceAndPath(
    Skram.MODID,
    "textures/gui/container/ancient_lamp_fabricator.png"
  );
  private static final int BACKGROUND_WIDTH = 176;
  private static final int BACKGROUND_HEIGHT = 166;
  private Button craftButton;

  public AncientLampFabricatorScreen(AncientLampFabricatorMenu menu, Inventory inventory, Component title) {
    super(menu, inventory, Component.translatable("container.ancient_lamp_fabricator"), BACKGROUND_WIDTH, BACKGROUND_HEIGHT);
    this.titleLabelY = 10;
    this.inventoryLabelY = -20;
  }

  @Override
  protected void init() {
    super.init();
    this.craftButton = this.addRenderableWidget(Button.builder(
      Component.translatable("container.ancient_lamp_fabricator.craft"),
      button -> this.minecraft.gameMode.handleInventoryButtonClick(
        this.menu.containerId,
        AncientLampFabricatorMenu.CRAFT_BUTTON_ID
      )
    ).bounds(this.leftPos + 44, this.topPos + 61, 88, 18).build());

    Component xpCost = Component.translatable("container.ancient_lamp_fabricator.xp_cost")
      .withStyle(style -> style.withColor(0x55FF55));
    MultiLineTextWidget xpCostWidget = new MultiLineTextWidget(xpCost, this.font);
    xpCostWidget.setPosition(this.leftPos + 42, this.topPos + 50);
    this.addRenderableWidget(xpCostWidget);

    this.updateCraftButton();
  }

  @Override
  protected void containerTick() {
    super.containerTick();
    this.updateCraftButton();
  }

  private void updateCraftButton() {
    this.craftButton.active = this.minecraft.player != null && this.menu.canCraft(this.minecraft.player);
  }

  @Override
  public void extractBackground(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float partialTick) {
    super.extractBackground(graphics, mouseX, mouseY, partialTick);
    graphics.blit(
      RenderPipelines.GUI_TEXTURED,
      BACKGROUND,
      this.leftPos,
      this.topPos,
      0.0F,
      0.0F,
      BACKGROUND_WIDTH,
      BACKGROUND_HEIGHT,
      256,
      256
    );
  }
}
