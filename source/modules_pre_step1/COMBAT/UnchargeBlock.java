/*
 * Module: Uncharge Block
 * ID: 19
 * Category: COMBAT
 * Description: Prevents attacks below the set threshold
 *
 * Recovered from grim-client-5.0.jar (class a.hg).
 * Recovered surface: 2 field(s), 2 method(s), 1 native.
 * Member dump: 5 field(s), 19 method(s) (module_members.csv).
 */

package recovered.modules.combat;

public class UnchargeBlock extends xC {
    // ---- Settings ----
    private final bJ threshold; // Threshold

    // ---- Runtime fields ----
    private AL v;

    public UnchargeBlock() {
        super(eu.B(19, false, zO.c));
        this.threshold = new bJ(this, "Threshold"); // options: 0.01, 0.25, 1.0, 0.9, 0.9
        this.v = new AL(this);
    }

    @EventHandler
    // native EA: 0x46ef39f96a30 (j2cc_a_hg_I_1)
    public native void I(Yb var1);

}
