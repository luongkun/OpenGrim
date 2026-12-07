/*
 * Module: Auto Shield Break
 * ID: 3
 * Category: COMBAT
 * Description: Automatically breaks enemy shields
 *
 * Recovered from grim-client-5.0.jar (class a.hE).
 * Recovered surface: 18 field(s), 12 method(s), 11 native.
 * Member dump: 26 field(s), 38 method(s) (module_members.csv).
 */

package recovered.modules.combat;

import org.jspecify.annotations.Nullable;

public class AutoShieldBreak extends xC {
    // ---- Settings ----
    private final bZ attackMode; // Attack Mode
    private final ri auto; // Auto
    private final ri manual; // Manual
    private final bJ range; // Range
    private final bZ disableMode; // Disable Mode
    private final ri single; // Single
    private final ri stun; // Stun
    private final ri spam; // Spam
    private final bN stunChance; // Stun Chance
    private final bJ spamCPS; // Spam CPS
    private final AQ ignoreWalls; // Ignore Walls
    private final AQ simulateMouse; // Simulate Mouse
    private final AQ ignoreFriends; // Ignore Friends

    // ---- Runtime fields ----
    private AC Z;
    private Aw g;
    private CEs V;
    private dp q;
    private Set<CEs> c;

    public AutoShieldBreak() {
        super(eu.B(3, false, zO.c));
        this.attackMode = new bZ(this, "Attack Mode");
        this.auto = new ri(this.attackMode, "Auto");
        this.manual = new ri(this.attackMode, "Manual");
        this.range = new bJ(this, "Range"); // options: 0.1, 1.0, 6.0, 2.5, 3.0, 265, 475
        this.disableMode = new bZ(this, "Disable Mode"); // options: 1
        this.single = new ri(this.disableMode, "Single");
        this.stun = new ri(this.disableMode, "Stun");
        this.spam = new ri(this.disableMode, "Spam");
        this.stunChance = new bN(this, "Stun Chance"); // options: 1.0, 1.0, 100.0, 100.0
        this.spamCPS = new bJ(this, "Spam CPS"); // options: 1.0, 1.0, 20.0, 4.0, 6.0
        this.ignoreWalls = new AQ(this, "Ignore Walls");
        this.simulateMouse = new AQ(this, "Simulate Mouse");
        this.ignoreFriends = new AQ(this, "Ignore Friends");
        this.Z = new AC(this, true, true);
        this.g = new Aw(this);
        this.q = new dp();
    }

    // native EA: 0x46ef39e40af0 (j2cc_a_hE_W_1)
    public native void W();

    @EventHandler
    // native EA: 0x46ef39e42c20 (j2cc_a_hE_C_2)
    public void C(Yr arg0) {
    if (this.c != 0) {
    this.c.clear();
    this.V = 0;
    }
    }

    @EventHandler
    // native EA: 0x46ef39e42eb0 (j2cc_a_hE_V_3)
    public native void V(JT var1);

    @EventHandler
    // native EA: 0x46ef39e49760 (j2cc_a_hE_n_4)
    public native void n(Jb var1);

    @EventHandler
    // native EA: 0x46ef39e4d310 (j2cc_a_hE_f_5)
    public native void f(Y5 var1);

    // native EA: 0x46ef39e69bf0 (j2cc_a_hE_P_6)
    private native boolean P(Object[] var1);

    @Nullable
    // native EA: 0x46ef39e6dfa0 (j2cc_a_hE_H_7)
    private native CEs H(@Nullable Object[] var1);

    // native EA: 0x46ef39e775d0 (j2cc_a_hE_X_8)
    private native boolean X(Object[] var1);

    // native EA: 0x46ef39e7e2e0 (j2cc_a_hE_B_9)
    private native void B(Object[] var1);

    // native EA: 0x46ef39e8b040 (j2cc_a_hE_G_10)
    private native void G(Object[] var1);

    // native EA: 0x46ef39e90830 (j2cc_a_hE_F_11)
    private native boolean F(Object[] var1);

}
