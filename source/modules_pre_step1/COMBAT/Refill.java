/*
 * Module: Refill
 * ID: 168
 * Category: COMBAT
 * Description: Automatically refills selected hotbar items
 *
 * Recovered from grim-client-5.0.jar (class a.h9).
 * Recovered surface: 4 field(s), 10 method(s), 6 native.
 * Member dump: 10 field(s), 32 method(s) (module_members.csv).
 */

package recovered.modules.combat;

import java.util.List;
import java.util.function.Predicate;

public class Refill extends h5 {
    // ---- Settings ----
    private final bZ setting1;
    private final ri setting2;
    private final ri setting3;

    // ---- Runtime fields ----
    private bD<RC> sV;

    public Refill() {
        super(eu.B(168, false, zO.c), true);
        this.setting1 = new bZ(this, "");
        this.setting2 = new ri(this.setting1, "");
        this.setting3 = new ri(this.setting1, "");
    }

    @EventHandler
    // native EA: 0x46ef39940100 (j2cc_a_h9_N_1)
    public native void N(Y5 var1);

    // native EA: 0x46ef3994a660 (j2cc_a_h9_W_2)
    private native void W(long var1, IR var3);

    private id C(Object[] param1) {
        // Body not recovered.
    }

    private id s(Object[] param1) {
        // Body not recovered.
    }

    // native EA: 0x46ef3994b550 (j2cc_a_h9_S_5)
    private native yW S(Object[] var1);

    private List C(Object[] var1) {
        // Body not recovered: decompiler output depended on removed decoder scaffolding.
    }

    // native EA: 0x46ef39950ef0 (j2cc_a_h9_j_7)
    private native C0c j(Object[] var1);

    // native EA: 0x46ef3995d2d0 (j2cc_a_h9_f_8)
    private native boolean f(Object[] var1);

    // native EA: 0x46ef39960900 (j2cc_a_h9_Y_9)
    private native void Y(Object[] var1);

}
