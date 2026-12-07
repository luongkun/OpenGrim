/*
 * Module: Auto Pearl Catch
 * ID: 118
 * Category: COMBAT
 * Description: Catches airborne pearls using wind charges
 *
 * Recovered from grim-client-5.0.jar (class a.h4).
 * Recovered surface: 20 field(s), 14 method(s), 10 native.
 * Member dump: 25 field(s), 36 method(s) (module_members.csv).
 */

package recovered.modules.combat;

public class AutoPearlCatch extends xC {
    // ---- Settings ----
    private final AQ autoAir; // Auto Air
    private final AQ autoJump; // Auto Jump
    private final bJ catchDelay; // Catch Delay
    private final bN predictionRange; // Prediction Range
    private final bE delayedCatch; // Delayed Catch
    private final bE quickCatch; // Quick Catch
    private final bE simultaneousCatch; // Simultaneous Catch
    private final bN upwardCatchDelay; // Upward Catch Delay
    private final bE upwardCatch; // Upward Catch
    private final bE simultaneousUpward; // Simultaneous Upward
    private final AQ restoreOffhand; // Restore Offhand

    // ---- Runtime fields ----
    private AC l;
    private AV w;
    private BX p;
    private Bg z;
    private BA h;
    private Bv L;
    private BD v;
    private B2 R;

    public AutoPearlCatch() {
        super(eu.B(118, false, zO.c));
        this.autoAir = new AQ(this, "Auto Air");
        this.autoJump = new AQ(this, "Auto Jump");
        this.catchDelay = new bJ(this, "Catch Delay");
        this.predictionRange = new bN(this, "Prediction Range");
        this.delayedCatch = new bE(this, "Delayed Catch");
        this.quickCatch = new bE(this, "Quick Catch");
        this.simultaneousCatch = new bE(this, "Simultaneous Catch");
        this.upwardCatchDelay = new bN(this, "Upward Catch Delay");
        this.upwardCatch = new bE(this, "Upward Catch");
        this.simultaneousUpward = new bE(this, "Simultaneous Upward");
        this.restoreOffhand = new AQ(this, "Restore Offhand");
    }

    // native EA: 0x46ef3969b520 (j2cc_a_h4_W_1)
    public native void W();

    @EventHandler
    // native EA: 0x46ef3969ba00 (j2cc_a_h4_S_2)
    public native void S(Yr var1);

    @EventHandler
    // native EA: 0x46ef396ad4f0 (j2cc_a_h4_r_3)
    public native void r(Ya var1);

    @EventHandler
    // native EA: 0x46ef3969bcc0 (j2cc_a_h4_G_4)
    public native void G(Yh var1);

    @EventHandler
    // native EA: 0x46ef396ad7b0 (j2cc_a_h4_x_5)
    public native void x(Y4 var1);

    @EventHandler
    // native EA: 0x46ef396b5570 (j2cc_a_h4_W_6)
    public native void W(Y5 var1);

    // native EA: 0x46ef396bc8d0 (j2cc_a_h4_d_7)
    private native void d(Object[] var1);

    // native EA: 0x46ef396c20c0 (j2cc_a_h4_U_8)
    private native boolean U(Object[] var1);

    // native EA: 0x46ef396c6430 (j2cc_a_h4_c_9)
    private native void c(Object[] var1);

    // native EA: 0x46ef396c87b0 (j2cc_a_h4_y_10)
    private native void y(Object[] var1);

    public static void j(int var0) {
        Z = var0;
    }

    public static int B() {
        return Z;
    }

    public static int z() {
        int var0 = B();
        return var0 == 0 ? 19 : 0;
    }

}
