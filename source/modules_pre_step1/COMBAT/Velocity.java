/*
 * Module: Velocity
 * ID: 24
 * Category: COMBAT
 * Description: Modifies the player's received knockback
 *
 * Recovered from grim-client-5.0.jar (class a.hc).
 * Recovered surface: 10 field(s), 9 method(s), 8 native.
 * Member dump: 16 field(s), 27 method(s) (module_members.csv).
 */

package recovered.modules.combat;

public class Velocity extends xC {
    // ---- Settings ----
    private final bZ mode; // Mode
    private final ri normal; // Normal
    private final ri pearl; // Pearl
    private final bJ horizontal; // Horizontal
    private final bJ vertical; // Vertical
    private final AQ disableInFluid; // Disable In Fluid

    // ---- Runtime fields ----
    private AC D;
    private AV Z;
    private long U;
    private int u;

    public Velocity() {
        super(eu.B(24, false, zO.c));
        this.mode = new bZ(this, "Mode"); // options: 998
        this.normal = new ri(this.mode, "Normal");
        this.pearl = new ri(this.mode, "Pearl");
        this.horizontal = new bJ(this, "Horizontal"); // options: 1.0, 0.0, 100.0, 100.0, 100.0
        this.vertical = new bJ(this, "Vertical"); // options: 1.0, 0.0, 100.0, 100.0, 100.0
        this.disableInFluid = new AQ(this, "Disable In Fluid");
        this.D = new AC(this, false, false);
        this.Z = new AV(this);
    }

    // native EA: 0x46ef39bb6b30 (j2cc_a_hc_W_1)
    public native void W();

    @EventHandler
    // native EA: 0x46ef39bb7710 (j2cc_a_hc_i_2)
    public native void i(Yo var1);

    @EventHandler
    // native EA: 0x46ef39be4f20 (j2cc_a_hc_T_3)
    public native void T(Y4 var1);

    @EventHandler
    // native EA: 0x46ef39beb6b0 (j2cc_a_hc_G_4)
    public native void G(Y5 var1);

    // native EA: 0x46ef39bf37a0 (j2cc_a_hc_p_5)
    private native void p(long var1);

    // native EA: 0x46ef39bfe8c0 (j2cc_a_hc_X_6)
    private native boolean X(Object[] var1);

    // native EA: 0x46ef39c0fea0 (j2cc_a_hc_a_7)
    private native double a(Object[] var1);

    // native EA: 0x46ef39c12110 (j2cc_a_hc_q_8)
    private native void q(Object[] var1);

}
