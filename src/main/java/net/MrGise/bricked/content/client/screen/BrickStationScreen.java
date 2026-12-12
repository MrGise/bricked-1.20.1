package net.MrGise.bricked.content.client.screen;

import net.MrGise.bricked.Bricked;
import net.MrGise.bricked.util.LocationUtil;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class BrickStationScreen extends HandledScreen<BrickStationMenu> {
    private static final Identifier TEXTURE = Bricked.util.loc().idWithType(LocationUtil.Affix.LocationTypes.GUI_TEXTURE, "brick_station.png");
    private float scrollOffs;
    private boolean scrolling;
    private boolean displayRecipes;

    public BrickStationScreen(BrickStationMenu menu, PlayerInventory inventory, Text component) {
        super(menu, inventory, component);
        this.backgroundWidth = 200;
        this.backgroundHeight = 202;
    }

    @Override
    protected void init() {
        super.init();

        this.titleX = 5;
        this.titleY = 5;

        this.playerInventoryTitleX = 20;
        this.playerInventoryTitleY = this.backgroundHeight - 94;
    }

    @Override
    protected void drawBackground(DrawContext gui, float partialTick, int mouseX, int mouseY) {
        int imgX = (this.width - this.backgroundWidth) / 2;
        int imgY = (this.height - this.backgroundHeight) / 2;
        gui.drawTexture(TEXTURE, imgX, imgY, 0, 0, this.backgroundWidth, this.backgroundHeight);
        gui.drawTexture(TEXTURE, imgX + 142, imgY + 14 + (int)(41.0F * this.scrollOffs), 200 + (this.isScrollBarActive() ? 0 : 12), 0, 211 + (this.isScrollBarActive() ? 0 : 12), 14);
    }

    @Override
    public void render(DrawContext gui, int mouseX, int mouseY, float partialTick) {
        this.renderBackground(gui);
        super.render(gui, mouseX, mouseY, partialTick);
        this.drawMouseoverTooltip(gui, mouseX, mouseY);
    }

    @Override
    protected void drawForeground(DrawContext guiGraphics, int i, int j) {
        super.drawForeground(guiGraphics, i, j);
    }

    private boolean isScrollBarActive() {
        return this.displayRecipes && ((BrickStationMenu)this.handler).getRecipeNum() > 12;
    }
}
