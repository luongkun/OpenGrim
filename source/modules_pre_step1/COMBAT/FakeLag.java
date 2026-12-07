/*
 * Module: Fake Lag
 * ID: 18
 * Category: COMBAT
 * Description: Creates an artificial lag effect
 *
 * Recovered from grim-client-5.0.jar (class a.hF).
 * Recovered surface: 16 field(s), 31 method(s), 28 native.
 * Member dump: 23 field(s), 55 method(s) (module_members.csv).
 */

package recovered.modules.combat;

import org.jspecify.annotations.Nullable;

public class FakeLag extends xC implements F5 {
    // ---- Settings ----
    private final bZ mode; // Mode
    private final ri normal; // Normal
    private final ri lagRange; // Lag Range
    private final bJ packetInterval; // Packet Interval
    private final bJ lagRangeDistance; // Lag Range Distance
    private final AQ resetOnKnockback; // Reset On Knockback
    private final bN resetTime; // Reset Time
    private final AQ resetOnExplosion; // Reset On Explosion
    private final AQ resetOnHealthUpdate; // Reset On Health Update

    // ---- Runtime fields ----
    private PW v;
    private aZ o;
    private nI d;
    private mz M;
    private int f;
    private W5 Z;
    private boolean X;

    public FakeLag() {
        super(eu.B(18, false, zO.c).A(false));
        this.mode = new bZ(this, "Mode");
        this.normal = new ri(this.mode, "Normal");
        this.lagRange = new ri(this.mode, "Lag Range");
        this.packetInterval = new bJ(this, "Packet Interval"); // options: 5.0, 0.0, 2000.0, 100.0, 150.0
        this.lagRangeDistance = new bJ(this, "Lag Range Distance"); // options: 0.1, 1.0, 6.0, 1.0, 3.6
        this.resetOnKnockback = new AQ(this, "Reset On Knockback");
        this.resetTime = new bN(this, "Reset Time"); // options: 5.0, 0.0, 1000.0, 100.0
        this.resetOnExplosion = new AQ(this, "Reset On Explosion");
        this.resetOnHealthUpdate = new AQ(this, "Reset On Health Update");
    }

    // native EA: 0x46ef39f019c0 (j2cc_a_hF_R_1)
    public native void R();

    // native EA: 0x46ef39f13990 (j2cc_a_hF_W_2)
    public native void W();

    @EventHandler
    // native EA: 0x46ef39f17aa0 (j2cc_a_hF_n_3)
    public native void n(Yr var1);

    @EventHandler
    // native EA: 0x46ef39f19b00 (j2cc_a_hF_Z_4)
    public native void Z(Jb var1);

    @EventHandler
    // native EA: 0x46ef39f1eac0 (j2cc_a_hF_U_5)
    public native void U(Yo var1);

    // native EA: 0x46ef39f36370 (j2cc_a_hF_l_6)
    private native void l(Object[] var1);

    // native EA: 0x46ef39f38980 (j2cc_a_hF_y_7)
    private native boolean y(long var1, YW var3);

    @EventHandler
    // native EA: 0x46ef39f4bac0 (j2cc_a_hF_K_8)
    public native void K(Y5 var1);

    @Nullable
    // native EA: 0x46ef39f55820 (j2cc_a_hF_f_9)
    public native oD f(cC var1);

    public void x(cC param1, J param2, Dw param3) {
        // Body not recovered.
    }

    // native EA: 0x46ef39f57300 (j2cc_a_hF_k_11)
    private native void k(Object[] var1);

    // native EA: 0x46ef39f5f080 (j2cc_a_hF_f_12)
    private native boolean f(Object[] var1);

    private zr x(Object[] var1) {
        // Body not recovered: decompiler output depended on removed decoder scaffolding.
    }

    // native EA: 0x46ef39f6c6c0 (j2cc_a_hF_U_14)
    private native void U(Object[] var1);

    // native EA: 0x46ef39f6d3f0 (j2cc_a_hF_O_15)
    public native bZ O();

    // native EA: 0x46ef39f6d4f0 (j2cc_a_hF_D_16)
    public native ri D();

    // native EA: 0x46ef39f6d5f0 (j2cc_a_hF_O_17)
    public native ri O();

    // native EA: 0x46ef39f6d6f0 (j2cc_a_hF_o_18)
    public native bJ o();

    // native EA: 0x46ef39f6d7f0 (j2cc_a_hF_P_19)
    public native bJ P();

    // native EA: 0x46ef39f6d8f0 (j2cc_a_hF_v_20)
    public native AQ v();

    // native EA: 0x46ef39f6d9f0 (j2cc_a_hF_b_21)
    public native bN b();

    // native EA: 0x46ef39f6daf0 (j2cc_a_hF_E_22)
    public native AQ E();

    // native EA: 0x46ef39f6dbf0 (j2cc_a_hF_e_23)
    public native AQ e();

    // native EA: 0x46ef39f6dcf0 (j2cc_a_hF_G_24)
    public native PW G();

    // native EA: 0x46ef39f6ddf0 (j2cc_a_hF_v_25)
    public native aZ v();

    // native EA: 0x46ef39f6def0 (j2cc_a_hF_N_26)
    public native nI N();

    // native EA: 0x46ef39f6dff0 (j2cc_a_hF_M_27)
    public native mz M();

    // native EA: 0x46ef39f729a0 (j2cc_a_hF_f_28)
    public native int f();

    // native EA: 0x46ef39f6e0f0 (j2cc_a_hF_N_29)
    public native W5 N();

    // native EA: 0x46ef39f6e1f0 (j2cc_a_hF_d_30)
    public native boolean d();

}
