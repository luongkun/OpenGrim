/*
 * Module: Auto Stun Slam
 * ID: 117
 * Category: COMBAT
 * Description: Breaks shields then performs a mace slam
 *
 * Recovered from grim-client-5.0.jar (class a.ha).
 * Recovered surface: 18 field(s), 41 method(s), 40 native.
 * Member dump: 28 field(s), 64 method(s) (module_members.csv).
 */

package recovered.modules.combat;

import org.jspecify.annotations.Nullable;

public class AutoStunSlam extends xC {
    // ---- Settings ----
    private final bZ trigger; // Trigger
    private final ri auto; // Auto
    private final ri onAttack; // On Attack
    private final AQ changeArmor; // Change Armor
    private final bN minFallDistance; // Min Fall Distance
    private final bJ maceDelay; // Mace Delay
    private final bN chance; // Chance

    // ---- Runtime fields ----
    private AC l;
    private dp a;
    private boolean F;
    private int R;
    private int E;
    private int G;
    private long J;
    private boolean v;
    private boolean u;
    private int A;
    private zD w;

    public AutoStunSlam() {
        super(eu.B(117, false, zO.c));
        this.trigger = new bZ(this, "Trigger");
        this.auto = new ri(this.trigger, "Auto");
        this.onAttack = new ri(this.trigger, "On Attack");
        this.changeArmor = new AQ(this, "Change Armor");
        this.minFallDistance = new bN(this, "Min Fall Distance"); // options: 0.1, 0.0, 12.0, 1.5
        this.maceDelay = new bJ(this, "Mace Delay"); // options: 1.0, 1.0, 4.0, 1.0, 1.0
        this.chance = new bN(this, "Chance"); // options: 1.0, 1.0, 100.0, 100.0
        this.l = new AC(this, false, false);
        this.a = new dp();
    }

    // native EA: 0x46ef399c8800 (j2cc_a_ha_W_1)
    public native void W();

    @EventHandler
    // native EA: 0x46ef399c8ce0 (j2cc_a_ha_E_2)
    public native void E(Yr var1);

    @EventHandler
    // native EA: 0x46ef399c8fa0 (j2cc_a_ha_O_3)
    public native void O(YF var1);

    @EventHandler
    // native EA: 0x46ef399d2b10 (j2cc_a_ha_n_4)
    public native void n(Y4 var1);

    @EventHandler
    // native EA: 0x46ef399dcfe0 (j2cc_a_ha_M_5)
    public native void M(Y5 var1);

    // native EA: 0x46ef399fbcc0 (j2cc_a_ha_u_6)
    private native CEs u(Object[] var1);

    @Nullable
    // native EA: 0x46ef399fe4c0 (j2cc_a_ha_C_7)
    private native CEs C(Object[] var1);

    // native EA: 0x46ef39a031e0 (j2cc_a_ha_Z_8)
    private native boolean Z(Object[] var1);

    @Nullable
    // native EA: 0x46ef39a06e50 (j2cc_a_ha_w_9)
    private native C01 w(Object[] var1);

    // native EA: 0x46ef39a16440 (j2cc_a_ha_s_10)
    private native boolean s(Object[] var1);

    // native EA: 0x46ef39a262f0 (j2cc_a_ha_B_11)
    private native void B(Object[] var1);

    // native EA: 0x46ef39a2d880 (j2cc_a_ha_a_12)
    private native void a(Object[] var1);

    // native EA: 0x46ef39a31b30 (j2cc_a_ha_u_13)
    private native void u(Object[] var1);

    // native EA: 0x46ef39a321a0 (j2cc_a_ha_w_14)
    private native void w(Object[] var1);

    // native EA: 0x46ef39a36190 (j2cc_a_ha_W_15)
    private native boolean W(Object[] var1);

    // native EA: 0x46ef39a39740 (j2cc_a_ha_B_16)
    private native boolean B(Object[] var1);

    // native EA: 0x46ef39a3c130 (j2cc_a_ha_M_17)
    private native void M(Object[] var1);

    // native EA: 0x46ef39a3e2d0 (j2cc_a_ha_P_18)
    private native boolean P(Object[] var1);

    // native EA: 0x46ef39a46020 (j2cc_a_ha_c_19)
    private native void c(Object[] var1);

    // native EA: 0x46ef39a475f0 (j2cc_a_ha_d_20)
    private native boolean d(Object[] var1);

    // native EA: 0x46ef39a4d5b0 (j2cc_a_ha_n_21)
    private native boolean n(Object[] var1);

    // native EA: 0x46ef39a559f0 (j2cc_a_ha_X_22)
    private native boolean X(Object[] var1);

    // native EA: 0x46ef39a59be0 (j2cc_a_ha_B_23)
    public native bZ B();

    // native EA: 0x46ef39a59ce0 (j2cc_a_ha_q_24)
    public native ri q();

    // native EA: 0x46ef39a59de0 (j2cc_a_ha_h_25)
    public native ri h();

    // native EA: 0x46ef39a59ee0 (j2cc_a_ha_j_26)
    public AQ j() {
    return this.changeArmor;
    }

    // native EA: 0x46ef39a59fe0 (j2cc_a_ha_S_27)
    public bN S() {
    return this.minFallDistance;
    }

    // native EA: 0x46ef39a5a0e0 (j2cc_a_ha_m_28)
    public native bJ m();

    // native EA: 0x46ef39a5a1e0 (j2cc_a_ha_O_29)
    public native AC O();

    // native EA: 0x46ef39a5a2e0 (j2cc_a_ha_I_30)
    public bN I() {
    return this.chance;
    }

    // native EA: 0x46ef39a5a3e0 (j2cc_a_ha_c_31)
    public native dp c();

    // native EA: 0x46ef39a5a4e0 (j2cc_a_ha_p_32)
    public boolean p() {
    return (this.F != 0);
    }

    // native EA: 0x46ef39a5a5e0 (j2cc_a_ha_V_33)
    public int V() {
    return this.R;
    }

    // native EA: 0x46ef39a5a6e0 (j2cc_a_ha_w_34)
    public native int w();

    // native EA: 0x46ef39a5a7e0 (j2cc_a_ha_m_35)
    public native int m();

    // native EA: 0x46ef39a5a8e0 (j2cc_a_ha_q_36)
    public native long q();

    // native EA: 0x46ef39a5a9d0 (j2cc_a_ha_T_37)
    public boolean T() {
    return (this.v != 0);
    }

    // native EA: 0x46ef39a5aad0 (j2cc_a_ha_m_38)
    public native boolean m();

    // native EA: 0x46ef39a5abd0 (j2cc_a_ha_h_39)
    public native int h();

    // native EA: 0x46ef39a5b480 (j2cc_a_ha_i_40)
    public zD i() {
    return this.w;
    }

}
