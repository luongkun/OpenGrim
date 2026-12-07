/*
 * Module: Auto Jump Reset
 * ID: 23
 * Category: COMBAT
 * Description: Reduces knockback by jumping when hit
 *
 * Recovered from grim-client-5.0.jar (class a.xd).
 * Recovered surface: 6 field(s), 7 method(s), 6 native.
 * Member dump: 10 field(s), 25 method(s) (module_members.csv).
 */

package recovered.modules.combat;

public class AutoJumpReset extends xC {
    // ---- Settings ----
    private final bN chance; // Chance
    private final AQ cancelInFire; // Cancel In Fire
    private final AQ onlyFromPlayers; // Only From Players
    private final AQ onlyWhileLookingAtTarget; // Only While Looking At Target

    // ---- Runtime fields ----
    private boolean q;
    private dp g;

    public AutoJumpReset() {
        super(eu.B(23, false, zO.c));
        this.chance = new bN(this, "Chance"); // options: 1.0, 1.0, 100.0, 100.0
        this.cancelInFire = new AQ(this, "Cancel In Fire");
        this.onlyFromPlayers = new AQ(this, "Only From Players");
        this.onlyWhileLookingAtTarget = new AQ(this, "Only While Looking At Target");
        this.g = new dp();
    }

    // native EA: 0x46ef4276aad0 (j2cc_a_xd_W_1)
    public native void W();

    @EventHandler
    // native EA: 0x46ef4276c990 (j2cc_a_xd_t_2)
    public native void t(Jx var1);

    @EventHandler
    // native EA: 0x46ef42780250 (j2cc_a_xd_j_3)
    public native void j(YE var1);

    // native EA: 0x46ef4278c980 (j2cc_a_xd_i_4)
    private static native boolean i(Object[] var0);

    // native EA: 0x46ef42792d70 (j2cc_a_xd_o_5)
    private static native boolean o(Object[] var0);

    // native EA: 0x46ef42799ab0 (j2cc_a_xd_S_6)
    private static native boolean S(Object[] var0);

}
