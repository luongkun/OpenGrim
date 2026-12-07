/*
 * Module: Air Anchor
 * ID: 114
 * Category: COMBAT
 * Description: Allows placing anchors without block support
 *
 * Recovered from grim-client-5.0.jar (class a.hr).
 * Recovered surface: 5 field(s), 8 method(s), 7 native.
 * Member dump: 10 field(s), 27 method(s) (module_members.csv).
 */

package recovered.modules.combat;

public class AirAnchor extends xC {
    // ---- Settings ----
    private final AQ doubleAnchor; // Double Anchor
    private final bN chance; // Chance

    // ---- Runtime fields ----
    private wX j;
    private boolean b;
    private dp n;

    public AirAnchor() {
        super(eu.B(114, false, zO.c));
        this.doubleAnchor = new AQ(this, "Double Anchor");
        this.chance = new bN(this, "Chance"); // options: 1.0, 1.0, 100.0, 100.0
        this.n = new dp();
    }

    // native EA: 0x46ef3a8ab420 (j2cc_a_hr_W_1)
    public native void W();

    @EventHandler
    // native EA: 0x46ef3a8ac9a0 (j2cc_a_hr_P_2)
    public native void P(Y5 var1);

    // native EA: 0x46ef3a8d90b0 (j2cc_a_hr_X_3)
    public AQ X() {
    return this.doubleAnchor;
    }

    // native EA: 0x46ef3a8d91b0 (j2cc_a_hr_d_4)
    public bN d() {
    return this.chance;
    }

    // native EA: 0x46ef3a8d92b0 (j2cc_a_hr_F_5)
    public wX F() {
    return this.j;
    }

    // native EA: 0x46ef3a8d93b0 (j2cc_a_hr_C_6)
    public boolean C() {
    return (this.b != 0);
    }

    // native EA: 0x46ef3a8d94b0 (j2cc_a_hr_i_7)
    public dp i() {
    return this.n;
    }

}
