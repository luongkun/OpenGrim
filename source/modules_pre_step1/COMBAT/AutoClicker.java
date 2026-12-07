/*
 * Module: Auto Clicker
 * ID: 161
 * Category: COMBAT
 * Description: Automatically clicks while holding the attack key
 *
 * Recovered from grim-client-5.0.jar (class a.xf).
 * Recovered surface: 20 field(s), 14 method(s), 13 native.
 * Member dump: 24 field(s), 36 method(s) (module_members.csv).
 */

package recovered.modules.combat;

public class AutoClicker extends xC {
    // ---- Settings ----
    private final bu mouseButtons; // Mouse Buttons
    private final rR leftClick; // Left Click
    private final rR rightClick; // Right Click
    private final bZ clickPattern; // Click Pattern
    private final bN leftCPS; // Left CPS
    private final bN rightCPS; // Right CPS
    private final AQ randomize; // Randomize
    private final AQ simulateExhaust; // Simulate Exhaust
    private final AQ allowBreakingBlocks; // Allow Breaking Blocks
    private final AQ inventory; // Inventory
    private final AQ randomizeSpeed; // Randomize Speed
    private final bu conditions; // Conditions
    private final rR holdingWeapon; // Holding Weapon
    private final rR notUsingItem; // Not Using Item

    // ---- Runtime fields ----
    private Sz V;
    private Sz h;
    private Random s;
    private int J;
    private double notUsingItem2;

    public AutoClicker() {
        super(eu.B(161, false, zO.c));
        this.mouseButtons = new bu(this, "Mouse Buttons"); // options: 1
        this.conditions = new bu(this, "Conditions");
        this.leftClick = new rR(this.conditions, "Left Click");
        this.rightClick = new rR(this.conditions, "Right Click");
        this.clickPattern = new bZ(this, "Click Pattern");
        this.leftCPS = new bN(this, "Left CPS"); // options: 1.0, 1.0, 20.0, 12.0
        this.rightCPS = new bN(this, "Right CPS"); // options: 1.0, 1.0, 20.0, 12.0
        this.randomize = new AQ(this, "Randomize");
        this.simulateExhaust = new AQ(this, "Simulate Exhaust");
        this.allowBreakingBlocks = new AQ(this, "Allow Breaking Blocks");
        this.inventory = new AQ(this, "Inventory");
        this.randomizeSpeed = new AQ(this, "Randomize Speed");
        this.holdingWeapon = new rR(this.conditions, "Holding Weapon");
        this.notUsingItem = new rR(this.conditions, "Not Using Item");
        this.V = new Sz(this, HK.Q, 12.0, 12.0, false);
        this.h = new Sz(this, HK.Q, 12.0, 12.0, false);
        this.s = new Random();
    }

    // native EA: 0x46ef427b9b90 (j2cc_a_xf_W_1)
    public native void W();

    @EventHandler
    // native EA: 0x46ef427ba9d0 (j2cc_a_xf_i_2)
    public native void i(Y5 var1);

    // native EA: 0x46ef427c4f90 (j2cc_a_xf_Z_3)
    private native void Z(Object[] var1);

    // native EA: 0x46ef427ca9e0 (j2cc_a_xf_G_4)
    private native void G(Object[] var1);

    // native EA: 0x46ef427cf4d0 (j2cc_a_xf_r_5)
    private native void r(Object[] var1);

    // native EA: 0x46ef427d04a0 (j2cc_a_xf_g_6)
    private native void g(Object[] var1);

    // native EA: 0x46ef427d4b30 (j2cc_a_xf_L_7)
    private native void L(Object[] var1);

    // native EA: 0x46ef427dcf40 (j2cc_a_xf_J_8)
    private native int J(Object[] var1);

    // native EA: 0x46ef427ddbc0 (j2cc_a_xf_m_9)
    private native HK m(Object[] var1);

    // native EA: 0x46ef427dfc80 (j2cc_a_xf_o_10)
    private native boolean o(Object[] var1);

    // native EA: 0x46ef427e8b40 (j2cc_a_xf_Q_11)
    private native boolean Q(Object[] var1);

    // native EA: 0x46ef427f1220 (j2cc_a_xf_W_12)
    private native void W(Object[] var1);

    // native EA: 0x46ef427fc680 (j2cc_a_xf_T_13)
    private native boolean T(Object[] var1);

}
