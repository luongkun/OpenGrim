/*
 * Module: Stun Web
 * ID: 183
 * Category: COMBAT
 * Description: Places a web at an enemy's feet right after you hit them
 *
 * Recovered from grim-client-5.0.jar (class a.hm).
 * Recovered surface: 12 field(s), 25 method(s), 24 native.
 * Member dump: 18 field(s), 42 method(s) (module_members.csv).
 */

package recovered.modules.combat;

import org.jspecify.annotations.Nullable;
import java.util.List;

public class StunWeb extends hB {
    // ---- Settings ----
    private final AQ afterShieldStun; // After Shield Stun
    private final AQ predictKnockback; // Predict Knockback

    // ---- Runtime fields ----
    private List<wX> fx;
    private boolean fI;
    private boolean s;
    private int f1;
    private int ft;
    private long ff;
    private long fF;
    private wX fv;
    private wX f8;

    public StunWeb() {
        super(eu.B(183, false, zO.c));
        this.afterShieldStun = new AQ(this, "After Shield Stun");
        this.predictKnockback = new AQ(this, "Predict Knockback");
    }

    // native EA: 0x46ef3a4c21a0 (j2cc_a_hm_W_1)
    public void W() {
    if (this != 0) {
    super.W();
    this.f2 = 0;
    }
    }

    @EventHandler
    // native EA: 0x46ef3a4c2330 (j2cc_a_hm_s_2)
    public native void s(JL var1);

    @EventHandler(priority=Priority.HIGH)
    // native EA: 0x46ef3a4d0790 (j2cc_a_hm_L_3)
    public native void L(Jb var1);

    // native EA: 0x46ef3a4eda50 (j2cc_a_hm_v_4)
    protected native boolean v();

    // native EA: 0x46ef3a4eda60 (j2cc_a_hm_D_5)
    protected native boolean D();

    // native EA: 0x46ef3a4f26d0 (j2cc_a_hm_o_6)
    protected native boolean o(F_ var1);

    // native EA: 0x46ef3a4f76f0 (j2cc_a_hm_Z_7)
    protected native mK Z(F_ var1);

    // native EA: 0x46ef3a4f8530 (j2cc_a_hm_V_8)
    protected native List<wX> V();

    // native EA: 0x46ef3a5026a0 (j2cc_a_hm_i_9)
    private native boolean i(Object[] var1);

    // native EA: 0x46ef3a507810 (j2cc_a_hm_T_10)
    private native void T(Object[] var1);

    // native EA: 0x46ef3a50b050 (j2cc_a_hm_H_11)
    private native boolean H(Object[] var1);

    // native EA: 0x46ef3a512c60 (j2cc_a_hm_d_12)
    private native boolean d(Object[] var1);

    // native EA: 0x46ef3a517480 (j2cc_a_hm_K_13)
    private native int K(Object[] var1);

    // native EA: 0x46ef3a518040 (j2cc_a_hm_b_14)
    private native boolean b(Object[] var1);

    // native EA: 0x46ef3a51ac10 (j2cc_a_hm_e_15)
    private native boolean e(Object[] var1);

    // native EA: 0x46ef3a51dfe0 (j2cc_a_hm_d_16)
    private native @Nullable xq d(Object[] var1);

    // native EA: 0x46ef3a528790 (j2cc_a_hm_lambda_onAttack_0_17)
    private static native boolean lambda$onAttack$0(long var0, CEs var2, CEs var3);

    // native EA: 0x46ef3a52b880 (j2cc_a_hm_lambda_new_6_18)
    private static Boolean lambda$new$6() {
    long v5;
    
    v5 = 0;
    return v5 = Boolean.valueOf(v5);
    }

    // native EA: 0x46ef3a52b930 (j2cc_a_hm_lambda_new_5_19)
    private static Boolean lambda$new$5() {
    long v5;
    
    v5 = 0;
    return v5 = Boolean.valueOf(v5);
    }

    // native EA: 0x46ef3a52b9e0 (j2cc_a_hm_lambda_new_4_20)
    private static Boolean lambda$new$4() {
    long v5;
    
    v5 = 0;
    return v5 = Boolean.valueOf(v5);
    }

    // native EA: 0x46ef3a52ba90 (j2cc_a_hm_lambda_new_3_21)
    private static Boolean lambda$new$3() {
    long v5;
    
    v5 = 0;
    return v5 = Boolean.valueOf(v5);
    }

    // native EA: 0x46ef3a52bb40 (j2cc_a_hm_lambda_new_2_22)
    private static Boolean lambda$new$2() {
    long v5;
    
    v5 = 0;
    return v5 = Boolean.valueOf(v5);
    }

    // native EA: 0x46ef3a52bbf0 (j2cc_a_hm_lambda_new_1_23)
    private static Boolean lambda$new$1() {
    long v5;
    
    v5 = 0;
    return v5 = Boolean.valueOf(v5);
    }

    // native EA: 0x46ef3a52bca0 (j2cc_a_hm_lambda_new_0_24)
    private static Boolean lambda$new$0() {
    long v5;
    
    v5 = 0;
    return v5 = Boolean.valueOf(v5);
    }

}
