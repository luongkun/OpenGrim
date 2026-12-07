/*
 * Module: Auto Potion
 * ID: 127
 * Category: COMBAT
 * Description: Automatically uses selected potions
 *
 * Recovered from grim-client-5.0.jar (class a.xO).
 * Recovered surface: 34 field(s), 21 method(s), 20 native.
 * Member dump: 45 field(s), 49 method(s) (module_members.csv).
 */

package recovered.modules.combat;

import java.util.Map;

public class AutoPotion extends xC {
    // ---- Settings ----
    private final bZ mode; // Mode
    private final ri heal; // Heal
    private final ri buff; // Buff
    private final ri both; // Both
    private final bZ activation; // Activation
    private final ri auto; // Auto
    private final ri look; // Look
    private final bZ throwAngle; // Throw Angle
    private final ri up; // Up
    private final ri down; // Down
    private final bu buffs; // Buffs
    private final rR strength; // Strength
    private final rR speed; // Speed
    private final rR fireResistance; // Fire Resistance
    private final bu healings; // Healings
    private final rR instantHealing; // Instant Healing
    private final rR regeneration; // Regeneration
    private final bZ regenerationTrigger; // Regeneration Trigger
    private final ri noEffect; // No Effect
    private final ri threshold; // Threshold
    private final bN regenerationThreshold; // Regeneration Threshold
    private final bN requiredAngle; // Required Angle
    private final bZ healUntil; // Heal Until
    private final ri reachesThreshold; // Reaches Threshold
    private final bN healThreshold; // Heal Threshold
    private final ri fullHealth; // Full Health
    private final bN potionTypeDelay; // Potion Type Delay
    private final bN perPotionDelay; // Per Potion Delay

    // ---- Runtime fields ----
    private aZ v;

    public AutoPotion() {
        super(eu.B(127, false, zO.c));
        this.mode = new bZ(this, "Mode");
        this.heal = new ri(this.mode, "Heal");
        this.buff = new ri(this.mode, "Buff");
        this.both = new ri(this.mode, "Both");
        this.activation = new bZ(this, "Activation");
        this.auto = new ri(this.activation, "Auto");
        this.look = new ri(this.activation, "Look");
        this.throwAngle = new bZ(this, "Throw Angle");
        this.up = new ri(this.throwAngle, "Up");
        this.down = new ri(this.throwAngle, "Down"); // options: 228
        this.buffs = new bu(this, "Buffs");
        this.strength = new rR(this.buffs, "Strength");
        this.speed = new rR(this.buffs, "Speed");
        this.fireResistance = new rR(this.buffs, "Fire Resistance");
        this.healings = new bu(this, "Healings");
        this.instantHealing = new rR(this.healings, "Instant Healing");
        this.regeneration = new rR(this.healings, "Regeneration");
        this.regenerationTrigger = new bZ(this, "Regeneration Trigger");
        this.noEffect = new ri(this.regenerationTrigger, "No Effect");
        this.threshold = new ri(this.regenerationTrigger, "Threshold");
        this.regenerationThreshold = new bN(this, "Regeneration Threshold"); // options: 0.1, 1.0, 100.0, 60.0
        this.requiredAngle = new bN(this, "Required Angle"); // options: 0.1, 1.0, 45.0, 25.0
        this.healUntil = new bZ(this, "Heal Until");
        this.reachesThreshold = new ri(this.healUntil, "Reaches Threshold");
        this.healThreshold = new bN(this, "Heal Threshold"); // options: 0.1, 1.0, 100.0, 60.0
        this.fullHealth = new ri(this.healUntil, "Full Health");
        this.potionTypeDelay = new bN(this, "Potion Type Delay"); // options: 10.0, 200.0, 500.0, 250.0
        this.perPotionDelay = new bN(this, "Per Potion Delay"); // options: 10.0, 0.0, 1500.0, 100.0
    }

    // native EA: 0x46ef42a01840 (j2cc_a_xO_W_1)
    public native void W();

    @EventHandler
    // native EA: 0x46ef42a02450 (j2cc_a_xO_y_2)
    public native void y(Y5 var1);

    // native EA: 0x46ef42a16ff0 (j2cc_a_xO_c_3)
    private native void c(Object[] var1);

    // native EA: 0x46ef42a1e820 (j2cc_a_xO_c_4)
    private native boolean c(long var1);

    // native EA: 0x46ef42a21e70 (j2cc_a_xO_M_5)
    private native boolean M(Object[] var1);

    // native EA: 0x46ef42a2bde0 (j2cc_a_xO_D_6)
    private native boolean D(long var1);

    // native EA: 0x46ef42a2fd60 (j2cc_a_xO_l_7)
    private native boolean l(char var1, int var2, int var3);

    // native EA: 0x46ef42a33d20 (j2cc_a_xO_N_8)
    private native PT N(Object[] var1);

    // native EA: 0x46ef42a53780 (j2cc_a_xO_n_9)
    private native boolean n(Object[] var1);

    // native EA: 0x46ef42a67f50 (j2cc_a_xO_d_10)
    private native void d(Object[] var1);

    // native EA: 0x46ef42a70630 (j2cc_a_xO_f_11)
    private native boolean f(Object[] var1);

    // native EA: 0x46ef42a76480 (j2cc_a_xO_G_12)
    private native CFZ G(Object[] var1);

    // native EA: 0x46ef42a7cfa0 (j2cc_a_xO_lambda_findPotionSource_0_13)
    private static boolean lambda$findPotionSource$0(CN2 arg0, Pg arg1) {
    return (CP8.h(arg1, arg0) != 0);
    }

    // native EA: 0x46ef42a7f610 (j2cc_a_xO_lambda_submitThrow_0_15)
    private native boolean lambda$submitThrow$0(long var1);

    // native EA: 0x46ef42a817b0 (j2cc_a_xO_lambda_new_5_17)
    private native Boolean lambda$new$5(long var1);

    // native EA: 0x46ef42a82440 (j2cc_a_xO_lambda_new_4_18)
    private native Boolean lambda$new$4(long var1);

    // native EA: 0x46ef42a854e0 (j2cc_a_xO_lambda_new_3_19)
    private native Boolean lambda$new$3(char var1, int var2, short var3);

    // native EA: 0x46ef42a885b0 (j2cc_a_xO_lambda_new_2_20)
    private native Boolean lambda$new$2(long var1);

    // native EA: 0x46ef42a8b650 (j2cc_a_xO_lambda_new_1_21)
    private native Boolean lambda$new$1(long var1);

    // native EA: 0x46ef42a8e6f0 (j2cc_a_xO_lambda_new_0_22)
    private native Boolean lambda$new$0(int var1, int var2, int var3);

}
