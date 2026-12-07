/*
 * Module: Shield Block
 * ID: 155
 * Category: COMBAT
 * Description: Automatically equips a shield on right click
 *
 * Recovered from grim-client-5.0.jar (class a.hA).
 * Recovered surface: 2 field(s), 12 method(s), 11 native.
 * Member dump: 5 field(s), 29 method(s) (module_members.csv).
 */

package recovered.modules.combat;

public class ShieldBlock extends xC {
    // ---- Settings ----
    private final bE activationKey; // Activation Key

    // ---- Runtime fields ----
    boolean l;

    public ShieldBlock() {
        super(eu.B(155, false, zO.c));
        this.activationKey = new bE(this, "Activation Key");
    }

    // native EA: 0x46ef39a7ef90 (j2cc_a_hA_W_1)
    public native void W();

    @EventHandler
    // native EA: 0x46ef39ac2270 (j2cc_a_hA_V_2)
    public native void V(Yr var1);

    @EventHandler
    // native EA: 0x46ef39a7f470 (j2cc_a_hA_H_3)
    public native void H(Y5 var1);

    // native EA: 0x46ef39a83f90 (j2cc_a_hA_B_4)
    private native void B(Object[] var1);

    // native EA: 0x46ef39a8b230 (j2cc_a_hA_Z_5)
    private native void Z(Object[] var1);

    // native EA: 0x46ef39a95060 (j2cc_a_hA_l_6)
    private native boolean l(Object[] var1);

    // native EA: 0x46ef39aa6b20 (j2cc_a_hA_d_7)
    private native boolean d(Object[] var1);

    // native EA: 0x46ef39ab64c0 (j2cc_a_hA_U_8)
    private native boolean U(Object[] var1);

    // native EA: 0x46ef39ac2530 (j2cc_a_hA_r_9)
    private native boolean r(Object[] var1);

    // native EA: 0x46ef39acecc0 (j2cc_a_hA_D_10)
    private native boolean D(Object[] var1);

    // native EA: 0x46ef39ad7640 (j2cc_a_hA_q_11)
    private native void q(Object[] var1);

}
