/*
 * Module: Spear Reach
 * ID: 128
 * Category: COMBAT
 * Description: Extends reach through spear attribute swapping
 *
 * Recovered from grim-client-5.0.jar (class a.hf).
 * Recovered surface: 3 field(s), 11 method(s), 10 native.
 * Member dump: 7 field(s), 29 method(s) (module_members.csv).
 */

package recovered.modules.combat;

public class SpearReach extends xC {
    // ---- Settings ----
    private final bA allowedItems; // Allowed Items

    // ---- Runtime fields ----
    private AC l;
    private NJ z;

    public SpearReach() {
        super(eu.B(128, false, zO.c));
        this.allowedItems = new bA(this, "Allowed Items");
        this.l = new AC(this, false, false);
        this.z = new NJ(this);
    }

    // native EA: 0x46ef39ec4230 (j2cc_a_hf_W_1)
    public native void W();

    @EventHandler
    // native EA: 0x46ef39ec4480 (j2cc_a_hf_G_2)
    public native void G(Y4 var1);

    @EventHandler
    // native EA: 0x46ef39ec9fa0 (j2cc_a_hf_v_3)
    public native void v(YF var1);

    @EventHandler
    // native EA: 0x46ef39ecb6e0 (j2cc_a_hf_L_4)
    public native void L(JT var1);

    // native EA: 0x46ef39ecec00 (j2cc_a_hf_B_5)
    private native C01 B(Object[] var1);

    // native EA: 0x46ef39ee0b60 (j2cc_a_hf_f_6)
    private native C01 f(Object[] var1);

    // native EA: 0x46ef39ee3840 (j2cc_a_hf_n_7)
    private native float n(Object[] var1);

    // native EA: 0x46ef39ee6560 (j2cc_a_hf_z_8)
    public bA z() {
    return this.allowedItems;
    }

    // native EA: 0x46ef39ee6660 (j2cc_a_hf_C_9)
    public AC C() {
    return this.l;
    }

    // native EA: 0x46ef39ee6760 (j2cc_a_hf_x_10)
    public NJ x() {
    return this.z;
    }

}
