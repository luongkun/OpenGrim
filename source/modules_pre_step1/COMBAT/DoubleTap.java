/*
 * Module: Double Tap
 * ID: 121
 * Category: COMBAT
 * Description: Automatically performs an aerial D-Tap
 *
 * Recovered from grim-client-5.0.jar (class a.hz).
 * Recovered surface: 4 field(s), 5 method(s), 4 native.
 * Member dump: 8 field(s), 23 method(s) (module_members.csv).
 */

package recovered.modules.combat;

public class DoubleTap extends xC {
    // ---- Runtime fields ----
    boolean o;
    int g;
    aZ X;
    NJ M;

    public DoubleTap() {
        super(eu.B(121, false, zO.c));
        this.M = new NJ(this);
    }

    // native EA: 0x46ef3b0d7330 (j2cc_a_hz_W_1)
    public native void W();

    @EventHandler
    // native EA: 0x46ef3b0d8050 (j2cc_a_hz_X_2)
    public native void X(Y4 var1);

    @EventHandler
    // native EA: 0x46ef3b0e2360 (j2cc_a_hz_U_3)
    public native void U(JT var1);

    @EventHandler
    // native EA: 0x46ef3b0ed510 (j2cc_a_hz_b_4)
    public native void b(Y5 var1);

}
