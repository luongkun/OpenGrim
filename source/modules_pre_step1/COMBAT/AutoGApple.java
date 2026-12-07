/*
 * Module: Auto GApple
 * ID: 144
 * Category: COMBAT
 * Description: Automatically eats golden apples when needed
 *
 * Recovered from grim-client-5.0.jar (class a.x7).
 * Recovered surface: 15 field(s), 15 method(s), 14 native.
 * Member dump: 18 field(s), 35 method(s) (module_members.csv).
 */

package recovered.modules.combat;

public class AutoGApple extends xC {
    // ---- Settings ----
    private final bN eatBelow; // Eat Below
    private final bZ eatUntil; // Eat Until
    private final ri eatOne; // Eat One
    private final ri reachesThreshold; // Reaches Threshold
    private final bN eatThreshold; // Eat Threshold
    private final ri fullHealth; // Full Health
    private final AQ eatEnchanted; // Eat Enchanted
    private final AQ whenPlayerAway; // When Player Away
    private final bN distanceThreshold; // Distance Threshold

    // ---- Runtime fields ----
    private boolean w;
    private boolean g;
    private int v;
    private CNH Z;
    private boolean I;
    private int X;

    public AutoGApple() {
        super(eu.B(144, false, zO.c));
        this.eatBelow = new bN(this, "Eat Below"); // options: 0.1, 1.0, 100.0, 40.0
        this.eatUntil = new bZ(this, "Eat Until");
        this.eatOne = new ri(this.eatUntil, "Eat One");
        this.reachesThreshold = new ri(this.eatUntil, "Reaches Threshold");
        this.eatThreshold = new bN(this, "Eat Threshold"); // options: 0.1, 1.0, 100.0, 60.0
        this.fullHealth = new ri(this.eatUntil, "Full Health");
        this.eatEnchanted = new AQ(this, "Eat Enchanted");
        this.whenPlayerAway = new AQ(this, "When Player Away");
        this.distanceThreshold = new bN(this, "Distance Threshold"); // options: 0.1, 1.0, 30.0, 6.0
    }

    // native EA: 0x46ef426763c0 (j2cc_a_x7_W_1)
    public native void W();

    @EventHandler
    // native EA: 0x46ef42677e60 (j2cc_a_x7_M_2)
    public native void M(Y5 var1);

    // native EA: 0x46ef4268b6a0 (j2cc_a_x7_u_3)
    private native void u(Object[] var1);

    // native EA: 0x46ef426980e0 (j2cc_a_x7_F_4)
    private native void F(Object[] var1);

    // native EA: 0x46ef42699ed0 (j2cc_a_x7_j_5)
    private native void j(Object[] var1);

    // native EA: 0x46ef4269ece0 (j2cc_a_x7_b_6)
    private native boolean b(Object[] var1);

    // native EA: 0x46ef426a5260 (j2cc_a_x7_W_7)
    private native boolean W(Object[] var1);

    // native EA: 0x46ef426b7220 (j2cc_a_x7_J_8)
    private native C01 J(Object[] var1);

    // native EA: 0x46ef426b9320 (j2cc_a_x7_J_9)
    private native boolean J(long var1, Pg var3);

    // native EA: 0x46ef426be8d0 (j2cc_a_x7_J_10)
    private native void J(Object[] var1);

    // native EA: 0x46ef426cf3a0 (j2cc_a_x7_j_11)
    private native boolean j(long var1);

    // native EA: 0x46ef426d4e10 (j2cc_a_x7_y_12)
    private native void y(Object[] var1);

    // native EA: 0x46ef426e1190 (j2cc_a_x7_t_13)
    private native void t(Object[] var1);

    // native EA: 0x46ef426e32b0 (j2cc_a_x7_P_14)
    private native Pg P(Object[] var1);

}
