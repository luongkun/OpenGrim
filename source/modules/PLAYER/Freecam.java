/*
 * Module: Freecam
 * ID: 76
 * Category: PLAYER
 * Description: Detaches the camera for free movement
 *
 * Recovered from a.u9 in grim-client-5.0.jar.
 * Native method addresses are the exact JNINativeMethod function pointers
 * recovered from native-core.dll (image base 0x46EF35AF0000).
 */

package recovered.modules.player;

import org.jspecify.annotations.Nullable;

/**
 * Freecam
 *
 * <p>Detaches the camera for free movement</p>
 *
 * <p>Setting labels are stored in the encrypted native string table and are not
 * reproduced here. Every setting object and its type survive. Recovered
 * numeric bounds/defaults are listed per field; values that only exist in the
 * encrypted native table are noted rather than guessed. Names below are
 * structural and map 1:1 to the original fields listed in each comment.</p>
 */
public class Freecam extends xC implements F5 {

    /* ------------------------------------------------------------------
     * Settings
     * ------------------------------------------------------------------ */

    /*numeric slider (bN: Double). Original field {@code j}; recovered: j(0.1), B(10.0), N(1.0), F(3.0). */
    private bN slider1;

    /*boolean toggle (AQ). Original field {@code a}; default false. */
    private AQ toggle1;

    /*boolean toggle (AQ). Original field {@code h}; default false. */
    private AQ toggle2;

    /*boolean toggle (AQ). Original field {@code X}; default false. */
    private AQ toggle3;

    /* ------------------------------------------------------------------
     * Recovered state
     * ------------------------------------------------------------------ */

    /** Original field {@code R}. */
    private PW state1;

    /** Original field {@code q}. */
    private BG state2;

    /** Original field {@code S}. */
    private mz state3;

    /** Original field {@code v}. */
    private mz state4;

    /** Original field {@code k}. */
    private boolean state5;

    /** Original field {@code l}. */
    private boolean state6;

    /** Original field {@code U}. */
    private boolean state7;

    /** Original field {@code b}. */
    private boolean state8;

    /** Original field {@code L}. */
    private boolean state9;

    /** Original field {@code g}. */
    private boolean state10;

    /** Original field {@code M}. */
    private boolean state11;

    /** Original field {@code A}. */
    private TU state12;

    /** Original field {@code E}. */
    private TU state13;

    public Freecam() {
        super(eu.B(76, false, zO.z).A(false).Y(true));
        this.slider1 = new bN(this, null /* label: encrypted in native-core */)
                .j(0.1)
                .B(10.0)
                .N(1.0)
                .F(3.0);
        this.toggle1 = new AQ(this, null /* label: encrypted in native-core */)
                .A(false);
        this.toggle2 = new AQ(this, null /* label: encrypted in native-core */)
                .A(false);
        this.toggle3 = new AQ(this, null /* label: encrypted in native-core */)
                .A(false);

        // Remaining initialisation used encrypted native callsites and is omitted:
        //   this.state1 (PW)
    }

    // native-core: 0x46ef40d126f0
    public native void R();

    // native-core: 0x46ef40d359b0
    public native void W();

    @EventHandler
    // native-core: 0x46ef40d37e60
    public native void f(Yw event);

    // native-core: 0x46ef40d5b910
    public native void F(Yh event);

    @EventHandler
    // native-core: 0x46ef40d787a0
    public native void e(YY event);

    // native-core: 0x46ef40d78d80
    private native void t(Object[] args);

    // native-core: 0x46ef40d7cbd0
    private native void S(Object[] args);

    @EventHandler
    public void j(Yr event) {
        this.m(false);
    }

    @EventHandler
    // native-core: 0x46ef40d89bc0
    public native void q(JV event);

    @EventHandler
    public void g(YA event) {
        long l = c ^ 0x50F6AADE48D6L;
        Freecam.b("t", (Object)yA, (boolean)true, (long)6613961738943172197L, (long)l);
    }

    @EventHandler(priority = Priority.CRITICAL)
    public void r(Yj event) {
        long l = c ^ 0x41FB14205083L;
        try {
            if (!((Boolean)((Object)Freecam.b("t", (Object)this.toggle3, (long)4875865660825071941L, (long)l))).booleanValue()) {
                Freecam.b("t", (Object)yj, (boolean)true, (long)4875768000301972923L, (long)l);
            }
        }
        catch (Pl pl) {
            throw Freecam.b("\u00f8", (Object)((Object)pl), (long)4869591026793657041L, (long)l);
        }
    }

    @EventHandler
    // native-core: 0x46ef40d8c0e0
    public native void i(Ji event);

    @Nullable
    // native-core: 0x46ef40dd0b20
    public native oD f(cC value);

    public void x(cC x, J b, Dw c) {
        Freecam u92;
        long l;
        long l2;
        block4: {
            block5: {
                l2 = c ^ 0x73E476D4AAEEL;
                l = l2 ^ 0x4AEE38F626DCL;
                CallSite callSite = Freecam.b("\u00f8", (long)-5046267127882396256L, (long)l2);
                try {
                    try {
                        u92 = this;
                        if (callSite == false) break block4;
                        if (Freecam.b("t", (Object)((Object)u92), (long)-5047218312460634580L, (long)l2) != false) break block5;
                    }
                    catch (Pl pl) {
                        throw Freecam.b("\u00f8", (Object)((Object)pl), (long)-5045877514576869188L, (long)l2);
                    }
                    return;
                }
                catch (Pl pl) {
                    throw Freecam.b("\u00f8", (Object)((Object)pl), (long)-5045877514576869188L, (long)l2);
                }
            }
            u92 = this;
        }
        Freecam.b("t", (Object)u92.R, (Object)Freecam.b("t", (Object)Freecam.b("t", (Object)Freecam.b("\u00fa", (long)-5048114448924101492L, (long)l2), (long)-5046493270126314991L, (long)l2), (float)Freecam.b("t", (Object)j, (long)-5044339632099130434L, (long)l2), (long)-5050207831214140839L, (long)l2), (Object)Freecam.b("t", (Object)Freecam.b("\u00fa", (long)-5048114448924101492L, (long)l2), (long)-5046493270126314991L, (long)l2), (long)-5047019391671741663L, (long)l2);
        Freecam.b("t", (Object)dw, () -> {
            l = c ^ l;
            Freecam.b("t", (Object)this.state1, (float)Freecam.b("t", (Object)j, (long)-8347156698575817112L, (long)l), (Object)Freecam.b("t", (Object)Freecam.b("\u00fa", (long)-8347588734303108774L, (long)l), (long)-8349295502140141625L, (long)l), (long)-8341274243798858390L, (long)l);
        }, (long)-5061743422385467924L, (long)l2);
    }

    @EventHandler
    // native-core: 0x46ef40dd2600
    public native void M(Y4 event);

    @EventHandler(priority = Priority.LOWEST)
    public void j(Jf event) {
        this.m(false);
    }

    // native-core: 0x46ef40dda6f0
    public native void w(double x, double y);

    // native-core: 0x46ef40ddd210
    public native mz L(float value);

    public TU g(float value) {
        long l = c ^ 0x1E955E4C36DFL;
        return Freecam.b("\u00f8", (float)Freecam.b("\u00f8", (float)f, (float)Freecam.b("t", (Object)this.state13, (long)2720864622381177501L, (long)l), (float)Freecam.b("t", (Object)this.state12, (long)2720864622381177501L, (long)l), (long)2720878065328997375L, (long)l), (float)Freecam.b("\u00f8", (float)f, (float)Freecam.b("t", (Object)this.state13, (long)2722688142490738608L, (long)l), (float)Freecam.b("t", (Object)this.state12, (long)2722688142490738608L, (long)l), (long)2720878065328997375L, (long)l), (long)2721636927383562237L, (long)l);
    }

    public bN x() {
        return this.slider1;
    }

    public AQ g() {
        return this.toggle1;
    }

    // native-core: 0x46ef40ddde30
    public native AQ D();

    // native-core: 0x46ef40dddf30
    public native AQ y();

    // native-core: 0x46ef40dde030
    public native PW G();

    // native-core: 0x46ef40dde130
    public native BG Z();

    // native-core: 0x46ef40dde230
    public native mz a();

    // native-core: 0x46ef40dde330
    public native mz Z();

    // native-core: 0x46ef40dde430
    public native boolean W();

    // native-core: 0x46ef40dde530
    public native boolean p();

    // native-core: 0x46ef40dde630
    public native boolean V();

    // native-core: 0x46ef40dde730
    public native boolean Q();

    // native-core: 0x46ef40dde830
    public native boolean R();

    // native-core: 0x46ef40dde930
    public native boolean N();

    // native-core: 0x46ef40ddea30
    public native boolean o();

    // native-core: 0x46ef40ddeb30
    public native TU F();

    // native-core: 0x46ef40ddec30
    public native TU a();
}