/*
 * Module: Trigger Bot
 * ID: 1
 * Category: COMBAT
 * Description: Automatically hits entities when in range
 *
 * Recovered from grim-client-5.0.jar (class a.hX).
 * Recovered surface: 27 field(s), 18 method(s), 17 native.
 * Member dump: 33 field(s), 36 method(s) (module_members.csv).
 */

package recovered.modules.combat;

public class TriggerBot extends xC implements zC {
    // ---- Settings ----
    private final bv target; // Target
    private final bZ hitDelayMode; // Hit Delay Mode
    private final ri itemCooldown; // Item Cooldown
    private final ri timer; // Timer
    private final bJ cooldown; // Cooldown
    private final bJ timer2; // Timer
    private final bu attackOptions; // Attack Options
    private final rR unPressShield; // Un Press Shield
    private final rR simulateMouse; // Simulate Mouse
    private final bu targetOptions; // Target Options
    private final rR ignoreWalls; // Ignore Walls
    private final rR ignoreFriends; // Ignore Friends
    private final rR ignoreNaked; // Ignore Naked
    private final rR ignoreInDamageTick; // Ignore In Damage Tick
    private final rR ignoreWhenShielding; // Ignore When Shielding
    private final bZ criticalMode; // Critical Mode
    private final ri none; // None
    private final ri prioritizeCrits; // Prioritize Crits
    private final ri onlyCrits; // Only Crits
    private final AQ cancelInScreens; // Cancel In Screens
    private final AQ whenHolding; // When Holding
    private final bE holdKey; // Hold Key
    private final AQ upperCut; // Upper Cut

    // ---- Runtime fields ----
    private AL O;
    private Aw E;
    private A3 N;
    private zr A;

    public TriggerBot() {
        super(eu.B(1, false, zO.c));
        this.target = new bv(this, "Target");
        this.hitDelayMode = new bZ(this, "Hit Delay Mode");
        this.itemCooldown = new ri(this.hitDelayMode, "Item Cooldown");
        this.timer = new ri(this.hitDelayMode, "Timer");
        this.cooldown = new bJ(this, "Cooldown"); // options: 0.01, 0.0, 1.0, 0.9, 0.9
        this.timer2 = new bJ(this, "Timer"); // options: 1.0, 0.0, 1000.0, 600.0, 600.0
        this.attackOptions = new bu(this, "Attack Options");
        this.unPressShield = new rR(this.attackOptions, "Un Press Shield");
        this.simulateMouse = new rR(this.attackOptions, "Simulate Mouse");
        this.targetOptions = new bu(this, "Target Options");
        this.ignoreWalls = new rR(this.targetOptions, "Ignore Walls");
        this.ignoreFriends = new rR(this.targetOptions, "Ignore Friends");
        this.ignoreNaked = new rR(this.targetOptions, "Ignore Naked");
        this.ignoreInDamageTick = new rR(this.targetOptions, "Ignore In Damage Tick");
        this.ignoreWhenShielding = new rR(this.targetOptions, "Ignore When Shielding");
        this.criticalMode = new bZ(this, "Critical Mode");
        this.none = new ri(this.criticalMode, "None");
        this.prioritizeCrits = new ri(this.criticalMode, "Prioritize Crits");
        this.onlyCrits = new ri(this.criticalMode, "Only Crits");
        this.cancelInScreens = new AQ(this, "Cancel In Screens");
        this.whenHolding = new AQ(this, "When Holding");
        this.holdKey = new bE(this, "Hold Key");
        this.upperCut = new AQ(this, "Upper Cut");
        this.O = new AL((xr)this);
        this.E = new Aw((xr)this);
        this.N = new A3((xr)this);
    }

    // native EA: 0x46ef3aefec00 (j2cc_a_hX_W_1)
    public void W() {
    if (this != 0) {
    super.W();
    this.A = 0;
    }
    }

    @EventHandler(priority=Priority.HIGH)
    // native EA: 0x46ef3aefed90 (j2cc_a_hX_E_2)
    public native void E(Y5 var1);

    // native EA: 0x46ef3af11600 (j2cc_a_hX_n_3)
    public native boolean n();

    // native EA: 0x46ef3af120a0 (j2cc_a_hX_N_4)
    public native zr N();

    // native EA: 0x46ef3af121a0 (j2cc_a_hX_l_5)
    public native dy l();

    // native EA: 0x46ef3af15c30 (j2cc_a_hX_O_6)
    public native boolean O();

    // native EA: 0x46ef3af19f60 (j2cc_a_hX_J_7)
    public native float J();

    // native EA: 0x46ef3af1f610 (j2cc_a_hX_L_8)
    private native float L(Object[] var1);

    // native EA: 0x46ef3af20480 (j2cc_a_hX_X_9)
    private native boolean X(Object[] var1);

    // native EA: 0x46ef3af3b4a0 (j2cc_a_hX_Z_10)
    private native zr Z(Object[] var1);

    // native EA: 0x46ef3af41c40 (j2cc_a_hX_J_11)
    private native CJA J(Object[] var1);

    // native EA: 0x46ef3af493c0 (j2cc_a_hX_N_12)
    private native CEp N(Object[] var1);

    // native EA: 0x46ef3af49e60 (j2cc_a_hX_r_13)
    private native lQ r(Object[] var1);

    // native EA: 0x46ef3af4a320 (j2cc_a_hX_t_14)
    private native float t(Object[] var1);

    // native EA: 0x46ef3af4a8b0 (j2cc_a_hX_X_15)
    private native int X(Object[] var1);

    // native EA: 0x46ef3af4ae70 (j2cc_a_hX_lambda_new_1_16)
    private native Boolean lambda$new$1(long var1);

    // native EA: 0x46ef3af4bb00 (j2cc_a_hX_lambda_new_0_17)
    private native Boolean lambda$new$0(long var1);

}
