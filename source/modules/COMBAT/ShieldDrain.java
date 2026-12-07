/*
 * Module: Shield Drain
 * ID: 156
 * Category: COMBAT
 * Description: Rapidly attacks enemy shields to break them
 *
 * Recovered from grim-client-5.0.jar (class a.hT).
 * Recovered surface: 6 field(s), 7 method(s), 6 native.
 * Member dump: 11 field(s), 25 method(s) (module_members.csv).
 */

package recovered.modules.combat;

public class ShieldDrain extends xC {
    // ---- Settings ----
    private final bN minFallDistance; // Min Fall Distance
    private final bZ clickMode; // Click Mode
    private final ri vanilla; // Vanilla
    private final ri blatant; // Blatant
    private final bN hitPerTick; // Hit Per Tick

    // ---- Runtime fields ----
    private zD j;

    public ShieldDrain() {
        super(eu.B(156, false, zO.c));
        this.minFallDistance = new bN(this, "Min Fall Distance"); // options: 0.1, 0.0, 12.0, 1.5
        this.clickMode = new bZ(this, "Click Mode");
        this.vanilla = new ri(this.clickMode, "Vanilla");
        this.blatant = new ri(this.clickMode, "Blatant");
        this.hitPerTick = new bN(this, "Hit Per Tick"); // options: 10.0, 1.0, 50.0, 1.0
    }

    // native EA: 0x46ef3aba2960 (j2cc_a_hT_W_1)
    public native void W();

    @EventHandler
    // native EA: 0x46ef3ab9cbb0 (j2cc_a_hT_l_2)
    public native void l(Y4 var1);

    @EventHandler
    // native EA: 0x46ef3aba2ce0 (j2cc_a_hT_i_3)
    public native void i(Y5 var1);

    // native EA: 0x46ef3abad650 (j2cc_a_hT_Y_4)
    private native CEs Y(Object[] var1);

    // native EA: 0x46ef3abb0a90 (j2cc_a_hT_y_5)
    private native boolean y(Object[] var1);

    // native EA: 0x46ef3abbc910 (j2cc_a_hT_s_6)
    private native void s(Object[] var1);

}
