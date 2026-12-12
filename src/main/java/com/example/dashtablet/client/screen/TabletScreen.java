package com.example.dashtablet.client.screen;

import com.example.dashtablet.asset.ModTextures;
import com.example.dashtablet.client.ui.NavigationState;
import com.example.dashtablet.client.ui.Rect;
import com.example.dashtablet.client.ui.StatusKind;
import com.example.dashtablet.client.ui.TabletLayout;
import com.example.dashtablet.client.ui.TabletTheme;
import com.example.dashtablet.feature.FeatureCatalog;
import com.example.dashtablet.feature.FeatureInfo;
import com.example.dashtablet.feature.TabletPage;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.resources.language.I18n;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.util.Mth;
import org.lwjgl.glfw.GLFW;

/**
 * The tablet window: a custom {@link Screen} (not a container menu). Stage 2 shell: header, sidebar, dashboard,
 * category pages, search, status footer. It contains NO feature actions; features are listed as planned only.
 */
public class TabletScreen extends Screen {
    private record Hit(Rect rect, Runnable action, boolean inContent) {}

    private record Result(String label, String tag, TabletPage target) {}

    private final List<Hit> hits = new ArrayList<>();
    private final NavigationState nav = new NavigationState(TabletPage.values().length, 9);

    private TabletLayout layout;
    private EditBox searchBox;
    private TabletPage page = TabletPage.DASHBOARD;
    private String searchText = "";
    private int ticks;
    private float anim;
    private int scroll;
    /** Bottom of the current page's content in unscrolled coordinates (used for scroll limits). */
    private int contentEnd;
    private boolean swallowSlash;

    public TabletScreen() {
        super(Component.translatable("screen.dashtablet.title"));
    }

    // ---------------------------------------------------------------- lifecycle

    @Override
    protected void init() {
        layout = TabletLayout.compute(width, height);
        nav.setVisibleRows(layout.navVisibleRows());
        nav.select(page.ordinal());

        Rect s = layout.search();
        searchBox = new EditBox(font, s.x() + 4, s.y() + Math.max(0, (s.h() - 10) / 2), Math.max(10, s.w() - 8), 10,
            Component.translatable("screen.dashtablet.search"));
        searchBox.setBordered(false);
        searchBox.setMaxLength(32);
        searchBox.setHint(Component.translatable("screen.dashtablet.search.hint"));
        searchBox.setValue(searchText);
        searchBox.setResponder(v -> {
            searchText = v;
            scroll = 0;
        });
        addWidget(searchBox);
    }

    @Override
    public void tick() {
        ticks++;
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }

    // ---------------------------------------------------------------- input

    @Override
    public boolean keyPressed(int key, int scan, int mods) {
        if (searchBox != null && searchBox.isFocused()) {
            if (key == GLFW.GLFW_KEY_ESCAPE) {
                if (!searchText.isEmpty()) searchBox.setValue("");
                setFocused(null);
                return true;
            }
            if (key == GLFW.GLFW_KEY_ENTER || key == GLFW.GLFW_KEY_KP_ENTER) {
                List<Result> r = buildResults();
                if (!r.isEmpty()) openPage(r.get(0).target());
                return true;
            }
            if (key == GLFW.GLFW_KEY_DOWN || key == GLFW.GLFW_KEY_UP) {
                setFocused(null);
                return true;
            }
            searchBox.keyPressed(key, scan, mods);
            return true;
        }
        switch (key) {
            case GLFW.GLFW_KEY_DOWN -> { stepPage(1); return true; }
            case GLFW.GLFW_KEY_UP -> { stepPage(-1); return true; }
            case GLFW.GLFW_KEY_PAGE_DOWN -> { scrollBy(layout.content().h() - 20); return true; }
            case GLFW.GLFW_KEY_PAGE_UP -> { scrollBy(-(layout.content().h() - 20)); return true; }
            case GLFW.GLFW_KEY_HOME -> { scroll = 0; return true; }
            case GLFW.GLFW_KEY_END -> { scrollBy(Integer.MAX_VALUE / 2); return true; }
            case GLFW.GLFW_KEY_SLASH -> { focusSearch(true); return true; }
            case GLFW.GLFW_KEY_F -> {
                if ((mods & GLFW.GLFW_MOD_CONTROL) != 0) { focusSearch(false); return true; }
            }
            default -> { }
        }
        if (key >= GLFW.GLFW_KEY_1 && key <= GLFW.GLFW_KEY_9) {
            openPageIndex(key - GLFW.GLFW_KEY_1);
            return true;
        }
        if (key == GLFW.GLFW_KEY_0) {
            openPageIndex(9);
            return true;
        }
        return super.keyPressed(key, scan, mods);
    }

    @Override
    public boolean charTyped(char c, int mods) {
        if (swallowSlash) {
            swallowSlash = false;
            if (c == '/') return true;
        }
        return super.charTyped(c, mods);
    }

    @Override
    public boolean mouseClicked(double mx, double my, int button) {
        if (button == 0) {
            if (layout.search().contains(mx, my)) {
                setFocused(searchBox);
                return searchBox.mouseClicked(mx, my, button);
            }
            setFocused(null);
            for (int i = hits.size() - 1; i >= 0; i--) {
                Hit h = hits.get(i);
                if (h.rect().contains(mx, my) && (!h.inContent() || layout.content().contains(mx, my))) {
                    Minecraft.getInstance().getSoundManager()
                        .play(SimpleSoundInstance.forUI(SoundEvents.UI_BUTTON_CLICK, 1.0F));
                    h.action().run();
                    return true;
                }
            }
        }
        return super.mouseClicked(mx, my, button);
    }

    @Override
    public boolean mouseScrolled(double mx, double my, double scrollX, double scrollY) {
        if (layout.sidebar().contains(mx, my)) {
            nav.scrollBy(scrollY > 0 ? -1 : 1);
            return true;
        }
        if (layout.content().contains(mx, my)) {
            scrollBy((int) (-scrollY * 12));
            return true;
        }
        return super.mouseScrolled(mx, my, scrollX, scrollY);
    }

    private void focusSearch(boolean fromSlash) {
        swallowSlash = fromSlash;
        setFocused(searchBox);
    }

    private void stepPage(int delta) {
        nav.move(delta);
        applyNavSelection();
    }

    private void openPageIndex(int index) {
        nav.select(index);
        applyNavSelection();
    }

    private void applyNavSelection() {
        page = TabletPage.values()[nav.selected()];
        scroll = 0;
        searchText = "";
        if (searchBox != null) searchBox.setValue("");
    }

    private void openPage(TabletPage target) {
        nav.select(target.ordinal());
        applyNavSelection();
    }

    private void scrollBy(int delta) {
        int max = Math.max(0, contentEnd - (layout.content().bottom() - 4));
        scroll = Mth.clamp(scroll + delta, 0, max);
    }

    // ---------------------------------------------------------------- rendering

    @Override
    public void renderBackground(GuiGraphics g, int mx, int my, float partialTick) {
        // Deliberately no blur: vanilla allows only one blur per frame.
        g.fill(0, 0, width, height, TabletTheme.DIM_OVERLAY);
    }

    @Override
    public void render(GuiGraphics g, int mx, int my, float partialTick) {
        anim = ticks + partialTick;
        hits.clear();
        renderBackground(g, mx, my, partialTick);

        Rect p = layout.panel();
        ModTextures.background(g, p.x(), p.y(), p.w(), p.h());
        drawHeader(g);
        drawSidebar(g, mx, my);
        drawContent(g, mx, my);
        drawFooter(g);
        drawFrame(g);
        searchBox.render(g, mx, my, partialTick);
    }

    private float pulse() {
        return 0.5f + 0.5f * Mth.sin(anim * 0.15f);
    }

    private void text(GuiGraphics g, String s, int x, int y, int color) {
        g.drawString(font, s, x, y, color, false);
    }

    private String fit(String s, int maxW) {
        if (maxW <= 0) return "";
        if (font.width(s) <= maxW) return s;
        return font.plainSubstrByWidth(s, Math.max(0, maxW - font.width(".."))) + "..";
    }

    private void drawFrame(GuiGraphics g) {
        Rect p = layout.panel();
        int glow = TabletTheme.withAlpha(TabletTheme.NEON_PURPLE, (int) (0x90 + 0x60 * pulse()));
        ModTextures.outline(g, p.x(), p.y(), p.w(), p.h(), glow);
        int c = TabletTheme.NEON_CYAN;
        int len = 6;
        g.fill(p.x(), p.y(), p.x() + len, p.y() + 1, c);
        g.fill(p.x(), p.y(), p.x() + 1, p.y() + len, c);
        g.fill(p.right() - len, p.bottom() - 1, p.right(), p.bottom(), c);
        g.fill(p.right() - 1, p.bottom() - len, p.right(), p.bottom(), c);
    }

    private void drawHeader(GuiGraphics g) {
        Rect h = layout.header();
        g.fill(h.x(), h.y(), h.right(), h.bottom(), TabletTheme.HEADER_BG);
        g.fill(h.x(), h.bottom() - 1, h.right(), h.bottom(), TabletTheme.withAlpha(TabletTheme.NEON_PURPLE, 0x80));
        String title = I18n.get("screen.dashtablet.title");
        int ty = h.y() + (h.h() - font.lineHeight) / 2;
        g.drawString(font, title, h.x() + 8, ty, TabletTheme.NEON_PURPLE, true);
        if ((ticks / 10) % 2 == 0) {
            text(g, "_", h.x() + 8 + font.width(title) + 2, ty, TabletTheme.NEON_GREEN);
        }
        Rect s = layout.search();
        ModTextures.searchField(g, s.x(), s.y(), s.w(), s.h(), searchBox.isFocused());
    }

    private void drawSidebar(GuiGraphics g, int mx, int my) {
        Rect sb = layout.sidebar();
        g.fill(sb.x(), sb.y(), sb.right(), sb.bottom(), TabletTheme.SIDEBAR_BG);
        g.fill(sb.right() - 1, sb.y(), sb.right(), sb.bottom(), TabletTheme.withAlpha(TabletTheme.NEON_PURPLE, 0x60));

        TabletPage[] pages = TabletPage.values();
        int rows = Math.min(nav.visibleRows(), pages.length - nav.first());
        for (int r = 0; r < rows; r++) {
            TabletPage pg = pages[nav.first() + r];
            Rect row = new Rect(sb.x() + 2, sb.y() + 2 + r * layout.navRowHeight(), sb.w() - 5, layout.navRowHeight() - 1);
            boolean sel = pg == page;
            boolean hov = row.contains(mx, my);
            ModTextures.tab(g, row.x(), row.y(), row.w(), row.h(), sel, hov);
            if (sel) {
                int a = (int) (0xB0 + 0x4F * pulse());
                g.fill(row.x(), row.y(), row.x() + 2, row.bottom(), TabletTheme.withAlpha(TabletTheme.NEON_MAGENTA, a));
            }
            int color = sel ? TabletTheme.TEXT : hov ? TabletTheme.NEON_CYAN : TabletTheme.TEXT_DIM;
            ModTextures.icon(g, font, pg, row.x() + 4, row.y() + 1, 11, color);
            if (!layout.compact()) {
                String num = (pg.ordinal() + 1) % 10 + " ";
                String label = num + I18n.get(pg.nameKey());
                text(g, fit(label, row.w() - 20), row.x() + 18, row.y() + (row.h() - font.lineHeight) / 2 + 1, color);
            }
            hits.add(new Hit(row, () -> openPage(pg), false));
        }
        if (nav.hasMoreAbove()) text(g, "^", sb.right() - 9, sb.y() + 1, TabletTheme.NEON_CYAN);
        if (nav.hasMoreBelow()) text(g, "v", sb.right() - 9, sb.bottom() - 9, TabletTheme.NEON_CYAN);
    }

    private void drawFooter(GuiGraphics g) {
        Rect f = layout.footer();
        g.fill(f.x(), f.y(), f.right(), f.bottom(), TabletTheme.FOOTER_BG);
        g.fill(f.x(), f.y(), f.right(), f.y() + 1, TabletTheme.withAlpha(TabletTheme.NEON_PURPLE, 0x60));
        int ty = f.y() + (f.h() - font.lineHeight) / 2 + 1;
        int dy = f.y() + (f.h() - 8) / 2;
        int x = f.x() + 6;

        Minecraft mc = Minecraft.getInstance();
        ClientPacketListener conn = mc.getConnection();
        boolean connected = conn != null;
        String mode = !connected ? I18n.get("status.dashtablet.net.offline")
            : mc.getSingleplayerServer() != null ? I18n.get("status.dashtablet.net.singleplayer")
            : I18n.get("status.dashtablet.net.multiplayer");
        int count = connected ? conn.getOnlinePlayers().size() : 0;

        String[] labels = {
            I18n.get("status.dashtablet.net") + " " + mode,
            I18n.get("status.dashtablet.players", count),
            I18n.get("status.dashtablet.consent")
        };
        StatusKind[] kinds = {
            connected ? StatusKind.ONLINE : StatusKind.OFFLINE,
            connected ? StatusKind.ACTIVE : StatusKind.OFFLINE,
            StatusKind.OFFLINE
        };
        for (int i = 0; i < labels.length; i++) {
            int w = 11 + font.width(labels[i]) + 10;
            if (x + w > f.right() - 4) break;
            ModTextures.statusDot(g, x, dy, kinds[i], pulse());
            text(g, labels[i], x + 11, ty, TabletTheme.TEXT_DIM);
            x += w;
        }
        String hint = I18n.get("screen.dashtablet.hint");
        int hw = font.width(hint);
        if (x + hw + 8 < f.right()) text(g, hint, f.right() - hw - 6, ty, TabletTheme.withAlpha(TabletTheme.TEXT_DIM, 0xA0));
    }

    private void drawContent(GuiGraphics g, int mx, int my) {
        Rect c = layout.content();
        g.fill(c.x(), c.y(), c.right(), c.bottom(), TabletTheme.withAlpha(TabletTheme.PANEL_BG, 0x60));
        g.enableScissor(c.x(), c.y(), c.right(), c.bottom());

        int x = c.x() + 6;
        int w = c.w() - 12 - 4;
        int y = c.y() + 6 - scroll;
        int end;
        if (!searchText.isBlank()) end = drawSearchResults(g, mx, my, x, y, w);
        else if (page == TabletPage.DASHBOARD) end = drawDashboard(g, mx, my, x, y, w);
        else if (page.isCategory()) end = drawCategory(g, x, y, w);
        else if (page == TabletPage.PLAYERS) end = drawPlayers(g, x, y, w);
        else end = drawInfo(g, x, y, w);
        contentEnd = end;

        // animated scanline sweep
        int bandY = c.y() + (int) ((anim * 1.2f) % Math.max(1, c.h()));
        if (!ModTextures.scanlineTexture(g, c.x(), bandY, c.w())) {
            g.fill(c.x(), bandY, c.right(), bandY + 2, TabletTheme.withAlpha(TabletTheme.NEON_PURPLE, 0x30));
        }
        g.disableScissor();

        int max = Math.max(0, contentEnd - (c.bottom() - 4));
        scroll = Mth.clamp(scroll, 0, max);
        if (max > 0) {
            int trackH = c.h() - 4;
            int thumbH = Math.max(10, trackH * trackH / (trackH + max));
            int thumbY = c.y() + 2 + (int) ((trackH - thumbH) * (scroll / (float) max));
            g.fill(c.right() - 3, c.y() + 2, c.right() - 1, c.bottom() - 2, TabletTheme.withAlpha(TabletTheme.NEON_PURPLE, 0x30));
            g.fill(c.right() - 3, thumbY, c.right() - 1, thumbY + thumbH, TabletTheme.NEON_PURPLE);
        }
    }

    private int heading(GuiGraphics g, String s, int x, int y, int w) {
        text(g, fit(s, w), x, y, TabletTheme.NEON_PURPLE);
        g.fill(x, y + 10, x + w, y + 11, TabletTheme.withAlpha(TabletTheme.NEON_PURPLE, 0x60));
        return y + 15;
    }

    private int wrapped(GuiGraphics g, String s, int x, int y, int w, int color) {
        for (FormattedCharSequence line : font.split(Component.literal(s), Math.max(10, w))) {
            g.drawString(font, line, x, y, color, false);
            y += 10;
        }
        return y;
    }

    private int drawDashboard(GuiGraphics g, int mx, int my, int x, int y, int w) {
        String name = Minecraft.getInstance().getUser().getName();
        Minecraft mc = Minecraft.getInstance();
        String link = mc.getConnection() == null ? I18n.get("status.dashtablet.net.offline")
            : mc.getSingleplayerServer() != null ? I18n.get("status.dashtablet.net.singleplayer")
            : I18n.get("status.dashtablet.net.multiplayer");

        text(g, "> " + I18n.get("dash.cmd") + ((ticks / 10) % 2 == 0 ? "_" : " "), x, y, TabletTheme.NEON_GREEN);
        y += 12;

        String[] lines = {
            I18n.get("dash.line.shell"),
            I18n.get("dash.line.operator", name),
            I18n.get("dash.line.link", link),
            I18n.get("dash.line.consent", 4),
            I18n.get("dash.line.effects", 5),
            I18n.get("dash.line.world", 7)
        };
        int budget = (int) (anim * 2.5f);
        for (int i = 0; i < lines.length; i++) {
            String full = fit(lines[i], w);
            int n = Math.max(0, Math.min(full.length(), budget));
            budget -= full.length();
            int color = i < 3 ? TabletTheme.NEON_GREEN : TabletTheme.WARN;
            if (n > 0) text(g, full.substring(0, n), x, y, color);
            y += 10;
        }
        y += 6;

        // selected player panel (placeholder: selection is Stage 4)
        int ph = 38;
        ModTextures.panel(g, x, y, w, ph, TabletTheme.NEON_PURPLE);
        text(g, fit(I18n.get("dash.target.title"), w - 12), x + 6, y + 5, TabletTheme.NEON_CYAN);
        text(g, fit(I18n.get("dash.target.none"), w - 12), x + 6, y + 16, TabletTheme.TEXT);
        text(g, fit(I18n.get("dash.target.note"), w - 12), x + 6, y + 26, TabletTheme.TEXT_DIM);
        y += ph + 8;

        y = heading(g, I18n.get("dash.categories"), x, y, w);
        int cols = w >= 230 ? 3 : 2;
        int gap = 4;
        int cw = (w - gap * (cols - 1)) / cols;
        int ch = 28;
        int i = 0;
        for (TabletPage pg : TabletPage.values()) {
            if (!pg.isCategory()) continue;
            int cx = x + (i % cols) * (cw + gap);
            int cy = y + (i / cols) * (ch + gap);
            Rect r = new Rect(cx, cy, cw, ch);
            boolean hov = r.contains(mx, my) && layout.content().contains(mx, my);
            ModTextures.panel(g, cx, cy, cw, ch, hov ? TabletTheme.NEON_CYAN : TabletTheme.NEON_PURPLE);
            if (hov) g.fill(cx + 1, cy + 1, cx + cw - 1, cy + ch - 1, TabletTheme.withAlpha(TabletTheme.NEON_PURPLE, 0x30));
            ModTextures.icon(g, font, pg, cx + 4, cy + 6, 16, TabletTheme.NEON_PURPLE);
            text(g, fit(I18n.get(pg.nameKey()), cw - 26), cx + 24, cy + 5, TabletTheme.TEXT);
            text(g, fit(I18n.get("dash.category.count", FeatureCatalog.forPage(pg).size()), cw - 26), cx + 24, cy + 16,
                TabletTheme.TEXT_DIM);
            hits.add(new Hit(r, () -> openPage(pg), true));
            i++;
        }
        int rowsUsed = (i + cols - 1) / cols;
        return y + rowsUsed * (ch + gap) + 4 + scroll;
    }

    private int drawCategory(GuiGraphics g, int x, int y, int w) {
        ModTextures.icon(g, font, page, x, y - 1, 10, TabletTheme.NEON_PURPLE);
        y = heading(g, "   " + I18n.get(page.nameKey()), x, y, w);
        y = wrapped(g, I18n.get(page.descKey()), x, y, w, TabletTheme.TEXT_DIM);
        String safety = page == TabletPage.WORLD_CONTROLS ? I18n.get("category.safety.world") : I18n.get("category.safety.consent");
        y = wrapped(g, safety, x, y + 2, w, TabletTheme.WARN);
        y += 6;

        List<FeatureInfo> features = FeatureCatalog.forPage(page);
        text(g, I18n.get("category.features", features.size()), x, y, TabletTheme.NEON_CYAN);
        y += 12;
        for (FeatureInfo f : features) {
            Rect row = new Rect(x, y - 2, w, 13);
            ModTextures.statusDot(g, x + 2, y - 1, StatusKind.OFFLINE, 0f);
            // Explicit status + stage on every row: nothing listed here is active yet.
            String badge = I18n.get("category.badge.planned", f.plannedStage());
            int bw = font.width(badge);
            text(g, badge, x + w - bw - 2, y, TabletTheme.WARN);
            text(g, fit(I18n.get(f.nameKey()), w - bw - 22), x + 14, y, TabletTheme.TEXT);
            y += row.h();
        }
        return y + 4 + scroll;
    }

    private int drawPlayers(GuiGraphics g, int x, int y, int w) {
        y = heading(g, I18n.get(page.nameKey()), x, y, w);
        y = wrapped(g, I18n.get(page.descKey()), x, y, w, TabletTheme.TEXT_DIM);
        y += 4;
        ClientPacketListener conn = Minecraft.getInstance().getConnection();
        if (conn == null) {
            y = wrapped(g, I18n.get("players.none"), x, y, w, TabletTheme.WARN);
        } else {
            List<String> names = new ArrayList<>();
            conn.getOnlinePlayers().forEach(info -> names.add(info.getProfile().getName()));
            names.sort(String.CASE_INSENSITIVE_ORDER);
            text(g, I18n.get("players.online", names.size()), x, y, TabletTheme.NEON_CYAN);
            y += 12;
            for (String n : names) {
                ModTextures.statusDot(g, x + 2, y - 1, StatusKind.ONLINE, 0f);
                text(g, fit(n, w - 16), x + 14, y, TabletTheme.TEXT);
                y += 11;
            }
            y = wrapped(g, I18n.get("players.note"), x, y + 4, w, TabletTheme.TEXT_DIM);
        }
        return y + 4 + scroll;
    }

    private int drawInfo(GuiGraphics g, int x, int y, int w) {
        y = heading(g, I18n.get(page.nameKey()), x, y, w);
        y = wrapped(g, I18n.get(page.descKey()), x, y, w, TabletTheme.TEXT_DIM);
        y += 4;
        String note = page == TabletPage.LOGS ? I18n.get("logs.empty") : I18n.get("settings.note");
        y = wrapped(g, note, x, y, w, TabletTheme.WARN);
        return y + 4 + scroll;
    }

    private List<Result> buildResults() {
        List<Result> out = new ArrayList<>();
        String q = searchText.trim().toLowerCase(java.util.Locale.ROOT);
        if (q.isEmpty()) return out;
        for (TabletPage pg : TabletPage.values()) {
            if (I18n.get(pg.nameKey()).toLowerCase(java.util.Locale.ROOT).contains(q)) {
                out.add(new Result(I18n.get(pg.nameKey()), I18n.get("search.tag.page"), pg));
            }
        }
        for (FeatureInfo f : FeatureCatalog.search(searchText, fi -> I18n.get(fi.nameKey()))) {
            out.add(new Result(I18n.get(f.nameKey()), I18n.get(f.category().nameKey()), f.category()));
        }
        return out;
    }

    private int drawSearchResults(GuiGraphics g, int mx, int my, int x, int y, int w) {
        List<Result> results = buildResults();
        y = heading(g, I18n.get("search.results", results.size()), x, y, w);
        if (results.isEmpty()) {
            y = wrapped(g, I18n.get("search.none"), x, y, w, TabletTheme.TEXT_DIM);
            return y + 4 + scroll;
        }
        for (Result r : results) {
            Rect row = new Rect(x, y - 2, w, 13);
            boolean hov = row.contains(mx, my) && layout.content().contains(mx, my);
            if (hov) g.fill(row.x(), row.y(), row.right(), row.bottom(), TabletTheme.ROW_HOVER);
            int tw = font.width(r.tag());
            text(g, r.tag(), x + w - tw - 2, y, TabletTheme.NEON_CYAN);
            text(g, fit(r.label(), w - tw - 10), x + 4, y, hov ? TabletTheme.NEON_CYAN : TabletTheme.TEXT);
            hits.add(new Hit(row, () -> openPage(r.target()), true));
            y += 13;
        }
        return y + 4 + scroll;
    }
}
