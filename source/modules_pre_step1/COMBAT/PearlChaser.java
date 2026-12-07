/*
 * Module: Pearl Chaser
 * ID: 145
 * Category: COMBAT
 * Description: Automatically throws pearls toward players
 *
 * Recovered from grim-client-5.0.jar (class a.ht).
 * Recovered surface: 11 field(s), 13 method(s), 8 native.
 * Member dump: 18 field(s), 35 method(s) (module_members.csv).
 */

package recovered.modules.combat;

import java.util.List;

public class PearlChaser extends xC {
    // ---- Settings ----
    private final bN minimalHealthToThrow; // Minimal Health To Throw
    private final AQ ignoreFriends; // Ignore Friends

    // ---- Runtime fields ----
    private aZ h;
    private aZ b;
    private wX D;
    private int V;
    private int q;
    private TU l;
    private int s;
    private boolean n;
    private int U;

    public PearlChaser() {
        super(eu.B(145, false, zO.c));
        this.minimalHealthToThrow = new bN(this, "Minimal Health To Throw"); // options: 0.1, 1.0, 100.0, 25.0
        this.ignoreFriends = new AQ(this, "Ignore Friends");
    }

    @EventHandler
    // native EA: 0x46ef3ab2da30 (j2cc_a_ht_G_1)
    public native void G(Y4 var1);

    @EventHandler
    // native EA: 0x46ef3ab39160 (j2cc_a_ht_B_2)
    public native void B(Y5 var1);

    // native EA: 0x46ef3ab459f0 (j2cc_a_ht_n_3)
    private native void n(Object[] var1);

    // native EA: 0x46ef3ab48e90 (j2cc_a_ht_J_4)
    private native boolean J(Object[] var1);

    // native EA: 0x46ef3ab55f30 (j2cc_a_ht_j_5)
    private native void j(Object[] var1);

    // native EA: 0x46ef3ab4eed0 (j2cc_a_ht_T_6)
    private native void T(Object[] var1);

    private void X(Object[] objectArray) {
        // Body not recovered: decompiler output depended on removed decoder scaffolding.
    }

    private wX m(Object[] objectArray) {
        // Body not recovered: decompiler output depended on removed decoder scaffolding.
    }

    // native EA: 0x46ef3ab67600 (j2cc_a_ht_U_9)
    private native double U(Object[] var1);

    // native EA: 0x46ef3ab71670 (j2cc_a_ht_R_10)
    private native float R(Object[] var1);

    private wX q(Object[] objectArray) {
        // Body not recovered: decompiler output depended on removed decoder scaffolding.
    }

    private boolean X(Object[] objectArray) {
        // Body not recovered: decompiler output depended on removed decoder scaffolding.
    }

}
