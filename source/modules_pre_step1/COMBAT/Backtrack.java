/*
 * Module: Backtrack
 * ID: 9
 * Category: COMBAT
 * Description: Delays incoming packets for an advantage
 *
 * Recovered from grim-client-5.0.jar (class a.hJ).
 * Recovered surface: 25 field(s), 46 method(s), 43 native.
 * Member dump: 32 field(s), 71 method(s) (module_members.csv).
 */

package recovered.modules.combat;

import org.jspecify.annotations.Nullable;

public class Backtrack extends xC implements F5 {
    // ---- Settings ----
    private final bJ minMaxDistance; // Min-Max Distance
    private final bJ latency; // Latency
    private final bJ trackDelay; // Track Delay
    private final bN chance; // Chance
    private final AQ pauseOnHurtTime; // Pause On Hurt Time
    private final bN hurtTime; // Hurt Time
    private final bN lastAttackTime; // Last Attack Time
    private final bN targetDelay; // Target Delay
    private final bZ targetMode; // Target Mode
    private final ri hit; // Hit
    private final ri distance; // Distance
    private final AQ delayKnockback; // Delay Knockback
    private final bJ knockDelay; // Knock Delay

    // ---- Runtime fields ----
    private PW M;
    private aZ V;
    private aZ X;
    private aZ L;
    private nI l;
    private CEs z;
    private mz f;
    private mz G;
    private int q;
    private int w;
    private boolean j;
    private dp A;

    public Backtrack() {
        super(eu.B(9, false, zO.c).A(false));
        this.minMaxDistance = new bJ(this, "Min-Max Distance"); // options: 0.1, 0.0, 10.0, 2.0, 3.5
        this.latency = new bJ(this, "Latency"); // options: 10.0, 0.0, 2500.0, 100.0, 500.0
        this.trackDelay = new bJ(this, "Track Delay"); // options: 10.0, 0.0, 2000.0, 500.0, 500.0
        this.chance = new bN(this, "Chance"); // options: 1.0, 1.0, 100.0, 100.0
        this.pauseOnHurtTime = new AQ(this, "Pause On Hurt Time");
        this.hurtTime = new bN(this, "Hurt Time"); // options: 1.0, 0.0, 10.0, 3.0
        this.lastAttackTime = new bN(this, "Last Attack Time"); // options: 10.0, 0.0, 5000.0, 1000.0
        this.targetDelay = new bN(this, "Target Delay"); // options: 10.0, 0.0, 2000.0, 150.0
        this.targetMode = new bZ(this, "Target Mode");
        this.hit = new ri(this.targetMode, "Hit");
        this.distance = new ri(this.targetMode, "Distance");
        this.delayKnockback = new AQ(this, "Delay Knockback");
        this.knockDelay = new bJ(this, "Knock Delay"); // options: 25.0, 0.0, 9000.0, 2500.0, 2500.0
        this.A = new dp();
    }

    // native EA: 0x46ef3a16be60 (j2cc_a_hJ_R_1)
    public native void R();

    // native EA: 0x46ef3a16d2b0 (j2cc_a_hJ_W_2)
    public native void W();

    @EventHandler
    // native EA: 0x46ef3a170520 (j2cc_a_hJ_b_3)
    public native void b(Yr var1);

    @EventHandler
    public void x(Yo param1) {
        // Body not recovered.
    }

    @Nullable
    // native EA: 0x46ef3a1736f0 (j2cc_a_hJ_l_5)
    private native mz l(Object[] var1);

    @Nullable
    // native EA: 0x46ef3a17fc20 (j2cc_a_hJ_f_6)
    public native oD f(cC var1);

    public void x(cC param1, J param2, Dw param3) {
        // Body not recovered.
    }

    @EventHandler
    // native EA: 0x46ef3a181700 (j2cc_a_hJ_R_8)
    public native void R(JL var1);

    @EventHandler
    // native EA: 0x46ef3a189850 (j2cc_a_hJ_Q_9)
    public native void Q(Y5 var1);

    // native EA: 0x46ef3a195290 (j2cc_a_hJ_H_10)
    private native CEs H(Object[] var1);

    // native EA: 0x46ef3a197e70 (j2cc_a_hJ_s_11)
    public native boolean s();

    // native EA: 0x46ef3a19c2f0 (j2cc_a_hJ_B_12)
    private native void B(Object[] var1);

    // native EA: 0x46ef3a1a5f70 (j2cc_a_hJ_e_13)
    private native void e(Object[] var1);

    // native EA: 0x46ef3a1a9940 (j2cc_a_hJ_A_14)
    private native int A(long var1, mZ var3);

    // native EA: 0x46ef3a1adf50 (j2cc_a_hJ_D_15)
    private native void D(Object[] var1);

    // native EA: 0x46ef3a1b47c0 (j2cc_a_hJ_v_16)
    private native boolean v(Object[] var1);

    // native EA: 0x46ef3a1c8660 (j2cc_a_hJ_R_17)
    private native boolean R(Object[] var1);

    // native EA: 0x46ef3a1cb6f0 (j2cc_a_hJ_Z_18)
    private native boolean Z(Object[] var1);

    @EventHandler
    // native EA: 0x46ef3a1d0130 (j2cc_a_hJ_B_19)
    public native void B(Yn var1);

    // native EA: 0x46ef3a1d8380 (j2cc_a_hJ_u_20)
    private native void u(Object[] var1);

    // native EA: 0x46ef3a1dbc20 (j2cc_a_hJ_N_21)
    private native void N(Object[] var1);

    // native EA: 0x46ef3a1ddc10 (j2cc_a_hJ_l_22)
    public native bJ l();

    // native EA: 0x46ef3a1ddd10 (j2cc_a_hJ_m_23)
    public native bJ m();

    // native EA: 0x46ef3a1dde10 (j2cc_a_hJ_e_24)
    public native bJ e();

    // native EA: 0x46ef3a1ddf10 (j2cc_a_hJ_N_25)
    public native bN N();

    // native EA: 0x46ef3a1de010 (j2cc_a_hJ_e_26)
    public native AQ e();

    // native EA: 0x46ef3a1de110 (j2cc_a_hJ_L_27)
    public native bN L();

    // native EA: 0x46ef3a1de210 (j2cc_a_hJ_C_28)
    public native bN C();

    // native EA: 0x46ef3a1de310 (j2cc_a_hJ_R_29)
    public native bN R();

    // native EA: 0x46ef3a1de410 (j2cc_a_hJ_P_30)
    public native bZ P();

    // native EA: 0x46ef3a1de510 (j2cc_a_hJ_g_31)
    public native ri g();

    // native EA: 0x46ef3a1de610 (j2cc_a_hJ_T_32)
    public native ri T();

    // native EA: 0x46ef3a207cf0 (j2cc_a_hJ_E_33)
    public native AQ E();

    // native EA: 0x46ef3a1de710 (j2cc_a_hJ_o_34)
    public native bJ o();

    // native EA: 0x46ef3a1de810 (j2cc_a_hJ_A_35)
    public native PW A();

    // native EA: 0x46ef3a1de910 (j2cc_a_hJ_B_36)
    public native aZ B();

    // native EA: 0x46ef3a1dea10 (j2cc_a_hJ_R_37)
    public native aZ R();

    // native EA: 0x46ef3a1deb10 (j2cc_a_hJ_m_38)
    public native aZ m();

    // native EA: 0x46ef3a1dec10 (j2cc_a_hJ_p_39)
    public native nI p();

    // native EA: 0x46ef3a1ded10 (j2cc_a_hJ_j_40)
    public native CEs j();

    // native EA: 0x46ef3a1dee10 (j2cc_a_hJ_y_41)
    public native mz y();

    // native EA: 0x46ef3a1def10 (j2cc_a_hJ_L_42)
    public native mz L();

    // native EA: 0x46ef3a1df010 (j2cc_a_hJ_F_43)
    public native int F();

    // native EA: 0x46ef3a1df110 (j2cc_a_hJ_D_44)
    public native int D();

    // native EA: 0x46ef3a1df210 (j2cc_a_hJ_A_45)
    public native dp A();

}
