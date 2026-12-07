/*
 * Module: Reach
 * ID: 20
 * Category: COMBAT
 * Description: Extends the player's attack reach
 *
 * Recovered from grim-client-5.0.jar (class a.hv).
 * Recovered surface: 2 field(s), 3 method(s), 2 native.
 * Member dump: 6 field(s), 20 method(s) (module_members.csv).
 */

package recovered.modules.combat;

public class Reach extends xC {
    // ---- Settings ----
    private final bN entityValue; // Entity Value
    private final bN blocksValue; // Blocks Value

    public Reach() {
        super(eu.B(20, false, zO.c));
        this.entityValue = new bN(this, "Entity Value"); // options: 0.01, 3.0, 6.0, 3.0
        this.blocksValue = new bN(this, "Blocks Value"); // options: 0.01, 4.5, 6.0, 4.5
    }

    // native EA: 0x46ef3acab080 (j2cc_a_hv_C_1)
    public native double C();

    // native EA: 0x46ef3acabbc0 (j2cc_a_hv_c_2)
    public native double c();

}
