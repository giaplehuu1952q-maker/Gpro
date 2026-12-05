package vn.gpro.client.gui;

import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;
import vn.gpro.client.config.GproConfig;
import vn.gpro.client.module.GproModule;
import vn.gpro.client.module.ModuleRegistry;

import java.util.List;

public final class GproClickGui extends Screen {
    private static final int BG = 0xF208111E;
    private static final int PANEL = 0xF2112032;
    private static final int PANEL_2 = 0xF2192D43;
    private static final int CYAN = 0xFF68DFFF;
    private static final int CYAN_HOT = 0xFF20BFFF;
    private static final int WHITE = 0xFFF0F7FF;
    private static final int MUTED = 0xFF9CB4CC;
    private static final int GREEN = 0xFF43E58B;

    private static final String[] CATEGORIES = {"HUD", "Visual", "Utility", "Performance", "Misc"};
    private String selectedCategory = "HUD";
    private int panelX, panelY, panelW, panelH;
    private int listX, listY, listW;

    public GproClickGui() {
        super(Text.literal("Gpro Client"));
        ModuleRegistry.init();
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        renderBackground(context, mouseX, mouseY, delta);
        panelW = Math.min(940, width - 28);
        panelH = Math.min(590, height - 28);
        panelX = (width - panelW) / 2;
        panelY = (height - panelH) / 2;

        context.fill(0, 0, width, height, 0x99030A13);
        panel(context, panelX, panelY, panelW, panelH, BG, CYAN_HOT);
        drawHeader(context);
        drawSidebar(context, mouseX, mouseY);
        drawModules(context, mouseX, mouseY);
        drawStatus(context);
        drawFooter(context);
        super.render(context, mouseX, mouseY, delta);
    }

    private void drawHeader(DrawContext ctx) {
        ctx.fill(panelX + 2, panelY + 2, panelX + panelW - 2, panelY + 76, 0xF20D1A2B);
        ctx.fill(panelX + 2, panelY + 74, panelX + panelW - 2, panelY + 76, CYAN_HOT);
        ctx.drawTextWithShadow(textRenderer, "GPRO CLIENT", panelX + 22, panelY + 17, CYAN);
        ctx.drawTextWithShadow(textRenderer, "ICE BLUE EDITION  |  PLAY SMARTER", panelX + 24, panelY + 43, MUTED);
        String version = "VERSION 1.0.0  •  MC 1.21.11";
        ctx.drawTextWithShadow(textRenderer, version,
                panelX + panelW - textRenderer.getWidth(version) - 20, panelY + 31, WHITE);
    }

    private void drawSidebar(DrawContext ctx, int mouseX, int mouseY) {
        int x = panelX + 14;
        int y = panelY + 92;
        int w = 146;
        ctx.fill(x - 4, y - 8, x + w + 4, panelY + panelH - 48, 0x88202F43);
        for (int i = 0; i < CATEGORIES.length; i++) {
            String category = CATEGORIES[i];
            int rowY = y + i * 45;
            boolean active = selectedCategory.equals(category);
            boolean hover = inside(mouseX, mouseY, x, rowY, w, 36);
            if (active || hover) {
                ctx.fill(x, rowY, x + w, rowY + 36, active ? 0xFF123C5A : PANEL_2);
                if (active) ctx.fill(x, rowY, x + 3, rowY + 36, CYAN_HOT);
            }
            ctx.drawTextWithShadow(textRenderer, category, x + 14, rowY + 12, active ? CYAN : WHITE);
        }
        ctx.drawTextWithShadow(textRenderer, "GPRO  •  ICE BLUE", x + 3, panelY + panelH - 38, CYAN);
    }

    private void drawModules(DrawContext ctx, int mouseX, int mouseY) {
        listX = panelX + 178;
        listY = panelY + 94;
        listW = panelW - 360;
        int rightX = listX + listW + 14;
        int rightW = panelX + panelW - 16 - rightX;
        panel(ctx, listX, listY, listW, panelH - 150, PANEL, 0xFF28658C);
        ctx.drawTextWithShadow(textRenderer, selectedCategory.toUpperCase(), listX + 16, listY + 14, CYAN);
        ctx.drawTextWithShadow(textRenderer, "Chọn module để bật/tắt tùy chọn", listX + 16, listY + 32, MUTED);
        ctx.fill(listX + 12, listY + 53, listX + listW - 12, listY + 54, 0xFF31516B);

        List<GproModule> modules = ModuleRegistry.byCategory(selectedCategory);
        int rowY = listY + 68;
        int rowH = 36;
        for (int i = 0; i < modules.size(); i++) {
            GproModule module = modules.get(i);
            int y = rowY + i * rowH;
            if (y + rowH > listY + panelH - 92) break;
            if (inside(mouseX, mouseY, listX + 10, y, listW - 20, 30)) {
                ctx.fill(listX + 10, y, listX + listW - 10, y + 30, 0x663A789F);
            }
            ctx.drawTextWithShadow(textRenderer, module.name(), listX + 18, y + 3,
                    module.enabled() ? CYAN : WHITE);
            ctx.drawTextWithShadow(textRenderer, module.description(), listX + 18, y + 17, MUTED);
            drawSwitch(ctx, listX + listW - 58, y + 6, module.enabled());
        }
        if (modules.isEmpty()) {
            ctx.drawTextWithShadow(textRenderer, "Không có module trong mục này.", listX + 18, rowY + 6, MUTED);
        }

        panel(ctx, rightX, listY, rightW, 116, PANEL, 0xFF28658C);
        ctx.drawTextWithShadow(textRenderer, "GPRO STATUS", rightX + 12, listY + 14, CYAN);
        ctx.drawTextWithShadow(textRenderer, "Menu: OPEN", rightX + 12, listY + 40, GREEN);
        ctx.drawTextWithShadow(textRenderer, "Key: RIGHT ALT", rightX + 12, listY + 64, WHITE);
        ctx.drawTextWithShadow(textRenderer, "Fabric 1.21.11", rightX + 12, listY + 87, MUTED);

        panel(ctx, rightX, listY + 130, rightW, 132, PANEL, 0xFF28658C);
        ctx.drawTextWithShadow(textRenderer, "ABOUT", rightX + 12, listY + 144, CYAN);
        ctx.drawWrappedTextWithShadow(textRenderer,
                Text.literal("Gpro Client giao diện Ice Blue. Một số mục hiện là tùy chọn giao diện và sẽ cần module riêng để thực hiện tác vụ trong game."),
                rightX + 12, listY + 168, Math.max(80, rightW - 24), MUTED);
    }

    private void drawStatus(DrawContext ctx) {
        String status = "●  READY";
        ctx.drawTextWithShadow(textRenderer, status, panelX + 20, panelY + panelH - 52, GREEN);
    }

    private void drawFooter(DrawContext ctx) {
        int y = panelY + panelH - 34;
        ctx.fill(panelX + 2, y, panelX + panelW - 2, panelY + panelH - 2, 0xF20D1A2B);
        ctx.fill(panelX + 2, y, panelX + panelW - 2, y + 1, CYAN_HOT);
        String center = "GPRO CLIENT  •  ICE BLUE";
        ctx.drawCenteredTextWithShadow(textRenderer, center, panelX + panelW / 2, y + 12, WHITE);
        ctx.drawTextWithShadow(textRenderer, "ESC  •  CLOSE", panelX + panelW - 112, y + 12, MUTED);
        ctx.drawTextWithShadow(textRenderer, "AUTO SAVE", panelX + 18, y + 12, CYAN);
    }

    private void drawSwitch(DrawContext ctx, int x, int y, boolean enabled) {
        ctx.fill(x, y, x + 38, y + 18, enabled ? CYAN_HOT : 0xFF34465D);
        int knobX = enabled ? x + 21 : x + 3;
        ctx.fill(knobX, y + 3, knobX + 14, y + 15, 0xFFF3F9FF);
    }

    private void panel(DrawContext ctx, int x, int y, int w, int h, int fill, int border) {
        ctx.fill(x, y, x + w, y + h, border);
        ctx.fill(x + 1, y + 1, x + w - 1, y + h - 1, fill);
    }

    private boolean inside(double mx, double my, int x, int y, int w, int h) {
        return mx >= x && mx <= x + w && my >= y && my <= y + h;
    }

    @Override
    public boolean mouseClicked(Click click, boolean doubled) {
        if (click.button() == GLFW.GLFW_MOUSE_BUTTON_1) {
            double mouseX = click.x();
            double mouseY = click.y();
            int sideX = panelX + 14;
            int sideY = panelY + 92;
            for (int i = 0; i < CATEGORIES.length; i++) {
                if (inside(mouseX, mouseY, sideX, sideY + i * 45, 146, 36)) {
                    selectedCategory = CATEGORIES[i];
                    return true;
                }
            }

            int rowY = listY + 68;
            List<GproModule> modules = ModuleRegistry.byCategory(selectedCategory);
            for (int i = 0; i < modules.size(); i++) {
                int y = rowY + i * 36;
                if (inside(mouseX, mouseY, listX + 10, y, listW - 20, 30)) {
                    modules.get(i).toggle();
                    return true;
                }
            }
        }
        return super.mouseClicked(click, doubled);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
