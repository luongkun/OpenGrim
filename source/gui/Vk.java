/*
 * Grim Client 5.0 — recovered GUI source
 *
 * Original class : a/Vk
 * Role           : GUI draw-context factory / lf bridge
 * Confidence     : high
 *
 * Wraps a Minecraft GuiGraphicsExtractor as an a/_F draw context.  Q8 uses
 * {@link #W(GuiGraphicsExtractor, double, double, float)} around the screen
 * render and {@link #o(_F)} to recover the extractor for vanilla calls.
 */

package a;

import com.mojang.math.MatrixUtil;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import org.joml.Matrix3x2fStack;
import org.joml.Matrix4f;
import org.joml.Vector3f;

public class Vk
implements lf {

    /** Wrapped extractor. */
    private final GuiGraphicsExtractor F;

    private Vk(GuiGraphicsExtractor extractor) {
        this.F = extractor;
    }

    /** Creates a draw context for the extractor at the given origin/scale. */
    public static _F W(GuiGraphicsExtractor extractor, double x, double y, float scale) {
        return _F.f(new Vk(extractor), (v2)z3.N, x, y, scale);
    }

    /** Recovers the wrapped extractor. */
    public static GuiGraphicsExtractor o(_F context) {
        return ((Vk)context.S()).F;
    }

    /** Pose stack of the wrapped extractor. */
    public static Matrix3x2fStack p(_F context) {
        return o(context).pose();
    }

    /** 4x4 matrix of the wrapped extractor. */
    public static Matrix4f o4(_F context) {
        return new Matrix4f(o(context).pose().last().pose());
    }

    @Override
    public void T() {
        this.F.nextStratum();
    }

    @Override
    public void e() {
        this.F.flush();
    }

    @Override
    public void O(float f, float f2) {
        this.F.pose().pushMatrix();
        this.F.pose().translate(f, f2);
    }

    @Override
    public void p(float f, float f2) {
        this.F.pose().scale(f, f2);
    }

    @Override
    public void l(float f) {
        this.F.pose().rotate(f);
    }

    @Override
    public void e(float f, float f2, float f3) {
        this.F.pose().translate(f, f2);
        this.F.pose().rotate(f3);
    }

    public Gz k() {
        return this.F;
    }

    public void z(Gz gz) {
        // no-op: the extractor is fixed at construction
    }

    public Ra R(float f, float f2, float f3, float f4) {
        return new Ra(this.F, f, f2, f3, f4);
    }

    public static void L(String[] stringArray) {
        // static table hook
    }

    public static String[] H() {
        return null;
    }
}
