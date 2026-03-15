package com.cyber.anvil_cell_workbench.gui.widget;

import appeng.client.gui.widgets.ITooltip;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.text.translation.I18n;

import java.util.regex.Pattern;

public class GuiCycleButtonWithTooltip extends GuiButton implements ITooltip {
    private static final Pattern PATTERN_NEW_LINE = Pattern.compile("\\n", Pattern.LITERAL);

    private final String displayName;
    private final int[] iconIndices;
    private final String[] descriptions;

    private int currentState;

    public GuiCycleButtonWithTooltip(final int x, final int y, final int[] iconIndices, final String displayName, final String[] descriptions) {
        super(0, 0, 16, "");
        this.iconIndices = iconIndices;
        this.displayName = displayName;
        this.descriptions = descriptions;
        this.currentState = 0;
        this.x = x;
        this.y = y;
        this.width = 16;
        this.height = 16;
    }

    public void setState(final int state) {
        this.currentState = state;
    }

    public int getState() {
        return this.currentState;
    }

    public void setVisibility(boolean vis) {
        this.visible = vis;
        this.enabled = vis;
    }

    @Override
    public void drawButton(final Minecraft par1Minecraft, final int par2, final int par3, final float partial) {
        if (this.visible) {
            final int iconIndex = this.iconIndices[this.currentState];

            GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
            par1Minecraft.renderEngine.bindTexture(new ResourceLocation("appliedenergistics2", "textures/guis/states.png"));
            this.hovered = par2 >= this.x && par3 >= this.y && par2 < this.x + this.width && par3 < this.y + this.height;

            final int uv_y = (int) Math.floor(iconIndex / 16);
            final int uv_x = iconIndex - uv_y * 16;

            this.drawTexturedModalRect(this.x, this.y, 256 - 16, 256 - 16, 16, 16);
            this.drawTexturedModalRect(this.x, this.y, uv_x * 16, uv_y * 16, 16, 16);
            this.mouseDragged(par1Minecraft, par2, par3);
        }
    }

    @Override
    public String getMessage() {
        if (this.displayName != null) {
            String name = I18n.translateToLocal(this.displayName);
            if (name == null || name.isEmpty()) {
                name = this.displayName;
            }

            String desc = I18n.translateToLocal(this.descriptions[this.currentState]);
            if (desc == null || desc.isEmpty()) {
                desc = this.descriptions[this.currentState];
            }
            desc = PATTERN_NEW_LINE.matcher(desc).replaceAll("\n");

            final StringBuilder sb = new StringBuilder(desc);

            int i = sb.lastIndexOf("\n");
            if (i <= 0) {
                i = 0;
            }
            while (i + 30 < sb.length() && (i = sb.lastIndexOf(" ", i + 30)) != -1) {
                sb.replace(i, i + 1, "\n");
            }

            return name + '\n' + sb;
        }
        return null;
    }

    @Override
    public int xPos() {
        return this.x;
    }

    @Override
    public int yPos() {
        return this.y;
    }

    @Override
    public int getWidth() {
        return 16;
    }

    @Override
    public int getHeight() {
        return 16;
    }

    @Override
    public boolean isVisible() {
        return this.visible;
    }
}
