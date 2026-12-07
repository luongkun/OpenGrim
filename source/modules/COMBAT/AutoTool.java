/*
 * Module: Auto Tool
 * ID: 22
 * Category: COMBAT
 * Description: Automatically selects the best mining tool
 *
 * Recovered from grim-client-5.0.jar (class a.hN).
 * Recovered surface: 3 field(s), 7 method(s), 6 native.
 * Member dump: 6 field(s), 24 method(s) (module_members.csv).
 */

package recovered.modules.combat;

public class AutoTool extends xC {
    // ---- Runtime fields ----
    private AC w;
    private boolean S;
    private zD r;

    public AutoTool() {
        super(eu.B(22, false, zO.c));
        this.w = new AC(this, false, true);
    }

    // native EA: 0x46ef3a6250b0 (j2cc_a_hN_W_1)
    public native void W();

    @EventHandler
    // native EA: 0x46ef3a625590 (j2cc_a_hN_x_2)
    public native void x(Y5 var1);

    // native EA: 0x46ef3a634980 (j2cc_a_hN_K_3)
    private native void K(Object[] var1);

    // native EA: 0x46ef3a644bd0 (j2cc_a_hN_w_4)
    private native boolean w(Object[] var1);

    // native EA: 0x46ef3a648690 (j2cc_a_hN_X_5)
    private native void X(Object[] var1);

    // native EA: 0x46ef3a64a830 (j2cc_a_hN_G_6)
    private native void G(Object[] var1);

}
