/*
 * Module: Elytra Swapper
 * ID: 67
 * Category: COMBAT
 * Description: Swaps your chestplate with an elytra
 *
 * Recovered from grim-client-5.0.jar (class a.hK).
 * Recovered surface: 11 field(s), 19 method(s), 18 native.
 * Member dump: 19 field(s), 54 method(s) (module_members.csv).
 */

package recovered.modules.combat;

public class ElytraSwapper extends hw {
    // ---- Settings ----
    private final bE activationKey; // Activation Key
    private final AQ allowAfterQuick; // Allow After Quick
    private final bJ clickSlot; // Click Slot
    private final AQ autoFirework; // Auto Firework
    private final AQ swapBackAfter; // Swap Back After
    private final AQ swapFirework; // Swap Firework
    private final AQ activationArrow; // Activation Arrow

    // ---- Runtime fields ----
    private boolean E;
    private int EX;
    private int Ea;
    private boolean Eg;

    public ElytraSwapper() {
        super(eu.B(67, false, zO.c));
        this.activationKey = new bE(this, "Activation Key");
        this.allowAfterQuick = new AQ(this, "Allow After Quick");
        this.clickSlot = new bJ(this, "Click Slot");
        this.autoFirework = new AQ(this, "Auto Firework");
        this.swapBackAfter = new AQ(this, "Swap Back After");
        this.swapFirework = new AQ(this, "Swap Firework");
        this.activationArrow = new AQ(this, "Activation Arrow");
    }

    // native EA: 0x46ef3a315670 (j2cc_a_hK_W_1)
    public native void W();

    @EventHandler
    // native EA: 0x46ef3a3164b0 (j2cc_a_hK_C_2)
    public native void C(Yh var1);

    @EventHandler
    // native EA: 0x46ef3a323780 (j2cc_a_hK_M_3)
    public native void M(Y5 var1);

    // native EA: 0x46ef3a332d50 (j2cc_a_hK_M_4)
    private native boolean M(Object[] var1);

    // native EA: 0x46ef3a33ffc0 (j2cc_a_hK_Q_5)
    private native void Q(Object[] var1);

    // native EA: 0x46ef3a3452e0 (j2cc_a_hK_f_6)
    private native yW f(long var1);

    // native EA: 0x46ef3a3587f0 (j2cc_a_hK_e_7)
    private native boolean e(Object[] var1);

    // native EA: 0x46ef3a371350 (j2cc_a_hK_Q_8)
    private native yW Q(long var1);

    // native EA: 0x46ef3a375fc0 (j2cc_a_hK_B_9)
    private native boolean B(long var1);

    // native EA: 0x46ef3a380bb0 (j2cc_a_hK_j_10)
    private native void j(long var1, IR var3);

    // native EA: 0x46ef3a384f70 (j2cc_a_hK_p_11)
    private native boolean p(Object[] var1);

    // native EA: 0x46ef3a393250 (j2cc_a_hK_L_12)
    private native yW L(Object[] var1);

    // native EA: 0x46ef3a39ad70 (j2cc_a_hK_U_13)
    private native void U(Object[] var1);

    // native EA: 0x46ef3a39f420 (j2cc_a_hK_i_14)
    private native void i(char var1, int var2, int var3, IR var4);

    // native EA: 0x46ef3a3ad330 (j2cc_a_hK_K_15)
    private native void K(Object[] var1);

    // native EA: 0x46ef3a3bb230 (j2cc_a_hK_H_16)
    private native void H(long var1, M3 var3);

    // native EA: 0x46ef3a3be9a0 (j2cc_a_hK_y_17)
    private native void y(Object[] var1);

    // native EA: 0x46ef3a3bf760 (j2cc_a_hK_Z_18)
    private native void Z(Object[] var1);

}
