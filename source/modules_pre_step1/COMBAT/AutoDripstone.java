/*
 * Module: Auto Dripstone
 * ID: 15
 * Category: COMBAT
 * Description: Automatically places dripstone and opens trapdoors
 *
 * Recovered from grim-client-5.0.jar (class a.xp).
 * Recovered surface: 4 field(s), 12 method(s), 11 native.
 * Member dump: 8 field(s), 30 method(s) (module_members.csv).
 */

package recovered.modules.combat;

public class AutoDripstone extends xC {
    // ---- Settings ----
    private final bN cooldown; // Cooldown

    // ---- Runtime fields ----
    private aZ v;
    private boolean M;
    private wX N;

    public AutoDripstone() {
        super(eu.B(15, false, zO.c));
        this.cooldown = new bN(this, "Cooldown"); // options: 1.0, 0.0, 10.0, 0.0
    }

    // native EA: 0x46ef42aba8c0 (j2cc_a_xp_W_1)
    public native void W();

    @EventHandler
    // native EA: 0x46ef42abada0 (j2cc_a_xp_y_2)
    public native void y(Y4 var1);

    @EventHandler
    // native EA: 0x46ef42ac20c0 (j2cc_a_xp_g_3)
    public native void g(Y5 var1);

    // native EA: 0x46ef42afabe0 (j2cc_a_xp_K_4)
    private native zA K(Object[] var1);

    // native EA: 0x46ef42afe5a0 (j2cc_a_xp_G_5)
    private native zA G(Object[] var1);

    // native EA: 0x46ef42b07ca0 (j2cc_a_xp_r_6)
    private native lz r(Object[] var1);

    // native EA: 0x46ef42b08660 (j2cc_a_xp_M_7)
    private native mz M(Object[] var1);

    // native EA: 0x46ef42b12f20 (j2cc_a_xp_D_8)
    private native boolean D(Object[] var1);

    // native EA: 0x46ef42b181a0 (j2cc_a_xp_x_9)
    private native boolean x(Object[] var1);

    // native EA: 0x46ef42b1e290 (j2cc_a_xp_f_10)
    private native iq f(Object[] var1);

    // native EA: 0x46ef42b23470 (j2cc_a_xp_O_11)
    private native void O(Object[] var1);

}
