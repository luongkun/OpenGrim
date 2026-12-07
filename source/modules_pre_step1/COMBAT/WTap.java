/*
 * Module: W-Tap
 * ID: 13
 * Category: COMBAT
 * Description: Automatically performs W-Taps
 *
 * Recovered from grim-client-5.0.jar (class a.hH).
 * Recovered surface: 11 field(s), 6 method(s), 5 native.
 * Member dump: 17 field(s), 28 method(s) (module_members.csv).
 */

package recovered.modules.combat;

public class WTap extends xC {
    // ---- Settings ----
    private final bZ mode; // Mode
    private final ri wTap; // WTap
    private final ri sTap; // STap
    private final ri sneakTap; // SneakTap
    private final AQ onlyOnGround; // Only On Ground
    private final bJ tapStart; // Tap Start
    private final bJ tapStop; // Tap Stop
    private final bN tapDelay; // Tap Delay

    // ---- Runtime fields ----
    private boolean S;
    private boolean b;
    private long N;

    public WTap() {
        super(eu.B(13, false, zO.c));
        this.mode = new bZ(this, "Mode");
        this.wTap = new ri(this.mode, "WTap"); // options: 886
        this.sTap = new ri(this.mode, "STap");
        this.sneakTap = new ri(this.mode, "SneakTap");
        this.onlyOnGround = new AQ(this, "Only On Ground");
        this.tapStart = new bJ(this, "Tap Start"); // options: 5.0, 0.0, 1000.0, 120.0, 120.0
        this.tapStop = new bJ(this, "Tap Stop"); // options: 5.0, 1.0, 1000.0, 450.0, 450.0
        this.tapDelay = new bN(this, "Tap Delay"); // options: 10.0, 0.0, 2500.0, 0.0
    }

    // native EA: 0x46ef3a03dfd0 (j2cc_a_hH_R_1)
    public native void R();

    // native EA: 0x46ef3a03f610 (j2cc_a_hH_W_2)
    public native void W();

    @EventHandler
    // native EA: 0x46ef3a041dd0 (j2cc_a_hH_x_3)
    public native void x(JL var1);

    // native EA: 0x46ef3a061480 (j2cc_a_hH_l_4)
    private native void l(Object[] var1);

    @EventHandler
    // native EA: 0x46ef3a065550 (j2cc_a_hH_y_5)
    public native void y(Yh var1);

}
