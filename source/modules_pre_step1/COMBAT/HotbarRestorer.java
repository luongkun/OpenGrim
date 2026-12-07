/*
 * Module: Hotbar Restorer
 * ID: 141
 * Category: COMBAT
 * Description: Restores the hotbar to a saved state
 *
 * Recovered from grim-client-5.0.jar (class a.hR).
 * Recovered surface: 6 field(s), 22 method(s), 21 native.
 * Member dump: 12 field(s), 47 method(s) (module_members.csv).
 */

package recovered.modules.combat;

import java.util.List;
import java.util.function.Predicate;

public class HotbarRestorer extends hw {
    // ---- Settings ----
    private final bE setting1;
    private final bE setting2;
    private final AQ setting3;

    // ---- Runtime fields ----
    private Pg[] kJ;
    private boolean D;
    private int j;

    public HotbarRestorer() {
        super(eu.B(141, false, zO.c), false);
        this.setting1 = new bE(this, "");
        this.setting2 = new bE(this, "");
        this.setting3 = new AQ(this, "");
    }

    // native EA: 0x46ef3a8f7840 (j2cc_a_hR_W_1)
    public native void W();

    @EventHandler
    // native EA: 0x46ef3a8f8e50 (j2cc_a_hR_p_2)
    public native void p(Yh var1);

    @EventHandler
    // native EA: 0x46ef3a9035c0 (j2cc_a_hR_v_3)
    public native void v(Y5 var1);

    @EventHandler
    // native EA: 0x46ef3a90f100 (j2cc_a_hR_o_4)
    public native void o(Ym var1);

    // native EA: 0x46ef3a91a4c0 (j2cc_a_hR_Z_5)
    private native void Z(Object[] var1);

    // native EA: 0x46ef3a9328e0 (j2cc_a_hR_P_6)
    private native void P(Object[] var1);

    // native EA: 0x46ef3a9b76a0 (j2cc_a_hR_s_7)
    private native void s(Object[] var1);

    // native EA: 0x46ef3a9c9e30 (j2cc_a_hR_L_8)
    private native void L(Object[] var1);

    // native EA: 0x46ef3a9cb500 (j2cc_a_hR_V_9)
    private native int V(Object[] var1);

    // native EA: 0x46ef3a9d2880 (j2cc_a_hR_d_10)
    private native yW d(Object[] var1);

    // native EA: 0x46ef3a9d7ba0 (j2cc_a_hR_v_11)
    private native boolean v(Object[] var1);

    // native EA: 0x46ef3a9df8a0 (j2cc_a_hR_i_12)
    private native Predicate i(Object[] var1);

    // native EA: 0x46ef3a9e8210 (j2cc_a_hR_c_13)
    private native List c(Object[] var1);

    // native EA: 0x46ef3a9e9ed0 (j2cc_a_hR_f_14)
    private native boolean f(Object[] var1);

    // native EA: 0x46ef3a9ecf80 (j2cc_a_hR_b_15)
    private native boolean b(Object[] var1);

    // native EA: 0x46ef3a9f1780 (j2cc_a_hR_E_16)
    private native void E(Object[] var1);

    // native EA: 0x46ef3a9fc6d0 (j2cc_a_hR_S_17)
    private native void S(Object[] var1);

    // native EA: 0x46ef3aa029e0 (j2cc_a_hR_M_18)
    private native boolean M(Object[] var1);

    // native EA: 0x46ef3aa05ee0 (j2cc_a_hR_E_19)
    private native boolean E(Object[] var1);

    // native EA: 0x46ef3aa0b140 (j2cc_a_hR_R_20)
    private native boolean R(Object[] var1);

    // native EA: 0x46ef3aa102f0 (j2cc_a_hR_s_21)
    private native boolean s(Object[] var1);

}
