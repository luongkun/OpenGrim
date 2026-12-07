/*
 * Module: Auto MLG
 * ID: 21
 * Category: COMBAT
 * Description: Places blocks below you to prevent fall damage
 *
 * Recovered from grim-client-5.0.jar (class a.xG).
 * Recovered surface: 13 field(s), 13 method(s), 12 native.
 * Member dump: 18 field(s), 31 method(s) (module_members.csv).
 */

package recovered.modules.combat;

import org.jspecify.annotations.Nullable;

public class AutoMLG extends xC {
    // ---- Settings ----
    private final bN threshold; // Threshold
    private final AQ anchorPlayer; // Anchor Player
    private final bZ mode; // Mode
    private final ri bucket; // Bucket
    private final ri slime; // Slime
    private final ri honey; // Honey
    private final ri cobweb; // Cobweb
    private final ri hayBale; // HayBale
    private final ri cherry; // Cherry
    private final AQ pickUp; // Pick Up

    // ---- Runtime fields ----
    private lz q;
    private int I;
    private double c;

    public AutoMLG() {
        super(eu.B(21, false, zO.c));
        this.threshold = new bN(this, "Threshold"); // options: 0.1, 3.0, 15.0, 4.0
        this.anchorPlayer = new AQ(this, "Anchor Player");
        this.mode = new bZ(this, "Mode");
        this.bucket = new ri(this.mode, "Bucket");
        this.slime = new ri(this.mode, "Slime");
        this.honey = new ri(this.mode, "Honey");
        this.cobweb = new ri(this.mode, "Cobweb");
        this.hayBale = new ri(this.mode, "HayBale");
        this.cherry = new ri(this.mode, "Cherry");
        this.pickUp = new AQ(this, "Pick Up");
    }

    // native EA: 0x46ef428605e0 (j2cc_a_xG_W_1)
    public native void W();

    @EventHandler
    // native EA: 0x46ef428611b0 (j2cc_a_xG_t_2)
    public native void t(Y4 var1);

    @EventHandler
    // native EA: 0x46ef42886750 (j2cc_a_xG_e_3)
    public native void e(Y5 var1);

    @EventHandler
    // native EA: 0x46ef428bcf30 (j2cc_a_xG_O_4)
    public native void O(Jb var1);

    // native EA: 0x46ef428c4010 (j2cc_a_xG_m_5)
    private native double m(Object[] var1);

    // native EA: 0x46ef428c7a60 (j2cc_a_xG_r_6)
    private native boolean r(Object[] var1);

    // native EA: 0x46ef428ce8e0 (j2cc_a_xG_g_7)
    private native int g(Object[] var1);

    // native EA: 0x46ef428d2bb0 (j2cc_a_xG_J_8)
    private native boolean J(Object[] var1);

    // native EA: 0x46ef428d4c60 (j2cc_a_xG_Q_9)
    private native boolean Q(Object[] var1);

    @Nullable
    // native EA: 0x46ef428d8770 (j2cc_a_xG_K_10)
    private native wX K(Object[] var1);

    @Nullable
    // native EA: 0x46ef428e07b0 (j2cc_a_xG_c_11)
    private native lz c(Object[] var1);

    // native EA: 0x46ef428e48f0 (j2cc_a_xG_k_12)
    private native void k(Object[] var1);

}
