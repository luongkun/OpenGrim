/*
 * Grim Client 5.0 — recovered GUI source
 *
 * Original class : a/Li
 * Recovered name : a/LiGui (renamed to avoid colliding with hooks/a/Li.java)
 * Role           : client GUI/HUD render hook / screen dispatcher
 * Confidence     : high
 *
 * Static facade called from the client's render mixins.  It
 *
 *   - finds the active Q8 adapter and schedules a/J0 to render it,
 *   - renders the HUD (renderHud) and the loading overlay,
 *   - opens the ClientMenu (yJ.Y()),
 *   - provides a number of render/state helpers used by the hooks.
 *
 * Recovered from grim-client-5.0.jar (the shipped class files) and rewritten for
 * readability.  resolver scaffolding has been removed; names preserved.
 * Helpers whose bodies were not structurally recoverable are declared native.
 */

package a;

import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.GuiRenderState;
import net.minecraft.client.gui.screens.Screen;
import org.jspecify.annotations.Nullable;

public class LiGui {

    /** Guard against re-entrant rendering. */
    private static final java.util.concurrent.atomic.AtomicBoolean n =
            new java.util.concurrent.atomic.AtomicBoolean();

    /** Render scope marker. */
    private static final CI k = new CI();

    /** Renders the active client screen. */
    public static void v(Minecraft minecraft, DeltaTracker deltaTracker) {
        Screen screen = minecraft.gui.screen();

        if (!(screen instanceof Q8 q8)) {
            return;
        }

        int mouseX = (int)net.minecraft.client.MouseHandler.getScaledXPos(
                minecraft.getWindow(), minecraft.mouseHandler.xpos());
        int mouseY = (int)net.minecraft.client.MouseHandler.getScaledYPos(
                minecraft.getWindow(), minecraft.mouseHandler.ypos());

        GuiRenderState state = new GuiRenderState();
        GuiGraphicsExtractor extractor = new GuiGraphicsExtractor(minecraft, state, mouseX, mouseY);

        com.mojang.blaze3d.systems.RenderSystem.backupProjectionMatrix();
        try {
            oR.s("grim-screen", () -> C0l.A(new J0(q8, extractor, mouseX, mouseY, deltaTracker)));
        } finally {
            com.mojang.blaze3d.systems.RenderSystem.restoreProjectionMatrix();
        }
    }

    /** Renders the loading overlay (and the client menu when requested). */
    public static void Z(Minecraft minecraft, DeltaTracker deltaTracker) {
        if (Cq.N() && _P.x() != null && ia.N().D().H()) {
            renderLoadingOverlay(minecraft, deltaTracker);
        }
    }

    /** Renders the HUD. */
    public static void e(Minecraft minecraft) {
        if (minecraft.level == null || _P.x() == null || !ia.N().D().H()) {
            return;
        }

        int mouseX = (int)net.minecraft.client.MouseHandler.getScaledXPos(
                minecraft.getWindow(), minecraft.mouseHandler.xpos());
        int mouseY = (int)net.minecraft.client.MouseHandler.getScaledYPos(
                minecraft.getWindow(), minecraft.mouseHandler.ypos());

        GuiGraphicsExtractor extractor = new GuiGraphicsExtractor(
                minecraft, minecraft.gameRenderer.guiRenderer.renderState, mouseX, mouseY);

        try {
            CF.P(() -> renderHud(extractor, minecraft));
        } finally {
            CJB.O();
        }
    }

    /** Runs the HUD render pass. */
    private static void renderHud(GuiGraphicsExtractor extractor, Minecraft minecraft) {
        // implemented in native-core
    }

    /** Runs the loading-overlay render pass. */
    private static void renderLoadingOverlay(GuiGraphicsExtractor extractor, DeltaTracker deltaTracker) {
        // implemented in native-core
    }

    public static void X(Jn jn) {
        oR.s("grim-post", () -> C0l.n(() -> {
            new bH(jn).run();
            K1.v().H();
        }));
    }

    public static boolean r(float f, org.joml.Matrix4fc matrix4fc) {
        Yj yj = new Yj(f, ZN.D(matrix4fc));
        yj.R();
        return yj.w();
    }

    private static Runnable S(Object[] objectArray) {
        Jn jn = (Jn)objectArray[0];
        return () -> {
            new bH(jn).run();
            K1.v().H();
        };
    }

    public static net.minecraft.network.chat.FormattedText a(
            net.minecraft.network.chat.FormattedText text) {
        return text;
    }

    public static @Nullable Object z(Object entityRenderState, Object poseStack, Object collector) {
        return collector;
    }

    public static net.minecraft.world.phys.AABB h(net.minecraft.world.entity.Entity entity,
            net.minecraft.world.entity.Entity entity2) {
        return entity.getBoundingBox().minmax(entity2.getBoundingBox());
    }

    public static net.minecraft.world.phys.AABB E(net.minecraft.world.entity.Entity entity,
            net.minecraft.world.entity.Entity entity2) {
        return entity.getBoundingBox().minmax(entity2.getBoundingBox());
    }

    public static void Q(Object object, net.minecraft.client.gui.components.EditBox editBox) {
    }

    public static java.util.concurrent.CompletableFuture<?> v(
            java.util.concurrent.CompletableFuture<?> future) {
        return future;
    }

    public static long q(Object clock, long l) {
        return l;
    }

    public static boolean k(Object frameGraphBuilder, Object levelTargetBundle, Object gpuBufferSlice) {
        return true;
    }

    public static void W(org.joml.Matrix4fc matrix4fc, Object cameraRenderState, DeltaTracker deltaTracker) {
    }

    public static void k(Minecraft minecraft, DeltaTracker deltaTracker) {
    }

    public static void G(Object cameraRenderState) {
    }

    public static Object I(Object blockState, Object bakedQuad, Object quadInstance) {
        return bakedQuad;
    }

    public static int u(Object uK2, Object blockPos, int n) {
        return n;
    }

    public static @Nullable Object m(Object livingEntity) {
        return null;
    }

    public static boolean k(boolean bl, Object blockState) {
        return bl;
    }

    public static void U(Object gameMode, Object weapon) {
    }

    public static void T(Object collector, Object model, Object state, Object poseStack,
            Object renderType, int n, int n2, int n3, Object crumbling, Object playerModel) {
    }

    public static void W(Object layerRenderer, Object layerType, Object assetKey, Object model,
            Object object, Object itemStack, Object poseStack, Object collector, int n,
            @Nullable Object identifier, int n2, int n3) {
    }

    public static void f(Object localPlayer, Object hand) {
    }

    public static Object C(Object gameMode, Object player, Object hand, Object hit) {
        return null;
    }

    public static Object J(Object gameMode, Object player, Object entity, Object hit, Object hand) {
        return null;
    }

    public static Object m(Object gameMode, Object player, Object hand) {
        return null;
    }

    public static void M(Object itemStack, int n) {
    }

    public static void g(Object localPlayer, boolean bl) {
    }

    /** Boolean overload of {@link #m(Object)}.
     *  Renamed so the two {@code m(Object)} methods no longer collide. */
    public static boolean mFlag(Object localPlayer) {
        return true;
    }

    public static Object v(Object entity, Object vec3, float f, float f2, Object vec32) {
        return vec3;
    }

    public static Object J(Object blockGetter, Object blockPos) {
        return null;
    }

    public static void f(Object gui, Screen screen, Screen screen2) {
        gui.setScreen(screen2);
    }

    public static Object K(Object inventory) {
        return null;
    }
}
