/*
 * Module: Mace Elytra Target
 * ID: 152
 * Category: COMBAT
 * Description: Follows targets with fireworks and mace attacks
 *
 * Recovered from grim-client-5.0.jar (class a.hb).
 * Recovered surface: 15 field(s), 27 method(s), 26 native.
 * Member dump: 22 field(s), 49 method(s) (module_members.csv).
 */

package recovered.modules.combat;

import org.jspecify.annotations.Nullable;

public class MaceElytraTarget extends xC {
    // ---- Settings ----
    private final bZ hitMode; // Hit Mode
    private final ri armorSwap; // Armor Swap
    private final ri forceSmash; // Force Smash
    private final bN flyUpFor; // Fly Up For
    private final bN followDistance; // Follow Distance
    private final bZ fireworkUseMode; // Firework Use Mode
    private final ri none; // None
    private final ri onBind; // On Bind
    private final ri auto; // Auto
    private final bN fireworkCooldown; // Firework Cooldown
    private final bE fireworkKey; // Firework Key

    // ---- Runtime fields ----
    private aZ M;
    private HV k;
    private boolean L;
    private boolean X;

    public MaceElytraTarget() {
        super(eu.B(152, false, zO.c));
        this.hitMode = new bZ(this, "Hit Mode");
        this.armorSwap = new ri(this, "Armor Swap");
        this.forceSmash = new ri(this, "Force Smash");
        this.flyUpFor = new bN(this, "Fly Up For");
        this.followDistance = new bN(this, "Follow Distance");
        this.fireworkUseMode = new bZ(this, "Firework Use Mode");
        this.none = new ri(this, "None");
        this.onBind = new ri(this, "On Bind");
        this.auto = new ri(this, "Auto");
        this.fireworkCooldown = new bN(this, "Firework Cooldown");
        this.fireworkKey = new bE(this, "Firework Key");
    }

    // native EA: 0x46ef39b0cab0 (j2cc_a_hb_W_1)
    public native void W();

    @EventHandler
    // native EA: 0x46ef39b0da80 (j2cc_a_hb_m_2)
    public native void m(Yr var1);

    @EventHandler
    // native EA: 0x46ef39b0e850 (j2cc_a_hb_m_3)
    public native void m(Y5 var1);

    @EventHandler
    // native EA: 0x46ef39b20e80 (j2cc_a_hb_u_4)
    public native void u(JL var1);

    @EventHandler
    // native EA: 0x46ef39b30440 (j2cc_a_hb_F_5)
    public native void F(Jb var1);

    @EventHandler
    // native EA: 0x46ef39b371c0 (j2cc_a_hb_k_6)
    public native void k(Yh var1);

    // native EA: 0x46ef39b3ee80 (j2cc_a_hb_w_7)
    native void w(@Nullable Object[] var1);

    // native EA: 0x46ef39b41ea0 (j2cc_a_hb_c_8)
    native float c(Object[] var1);

    // native EA: 0x46ef39b43500 (j2cc_a_hb_O_9)
    private native void O(Object[] var1);

    // native EA: 0x46ef39b4f880 (j2cc_a_hb_V_10)
    private native boolean V(Object[] var1);

    // native EA: 0x46ef39b565f0 (j2cc_a_hb_Z_11)
    private native boolean Z(Object[] var1);

    // native EA: 0x46ef39b61d50 (j2cc_a_hb_X_12)
    public bZ X() {
    return this.hitMode;
    }

    // native EA: 0x46ef39b61e50 (j2cc_a_hb_O_13)
    public native ri O();

    // native EA: 0x46ef39b61f50 (j2cc_a_hb_j_14)
    public ri j() {
    return this.forceSmash;
    }

    // native EA: 0x46ef39b62050 (j2cc_a_hb_U_15)
    public bN U() {
    return this.flyUpFor;
    }

    // native EA: 0x46ef39b62150 (j2cc_a_hb_J_16)
    public native bN J();

    // native EA: 0x46ef39b62250 (j2cc_a_hb_V_17)
    public native bZ V();

    // native EA: 0x46ef39b62350 (j2cc_a_hb_J_18)
    public native ri J();

    // native EA: 0x46ef39b62450 (j2cc_a_hb_S_19)
    public ri S() {
    return this.onBind;
    }

    // native EA: 0x46ef39b62550 (j2cc_a_hb_n_20)
    public ri n() {
    return this.auto;
    }

    // native EA: 0x46ef39b62650 (j2cc_a_hb_p_21)
    public native bN p();

    // native EA: 0x46ef39b62750 (j2cc_a_hb_O_22)
    public native bE O();

    // native EA: 0x46ef39b62850 (j2cc_a_hb_y_23)
    public aZ y() {
    return this.M;
    }

    // native EA: 0x46ef39b62950 (j2cc_a_hb_p_24)
    public native boolean p();

    // native EA: 0x46ef39b62a50 (j2cc_a_hb_J_25)
    public native boolean J();

    // native EA: 0x46ef39b62b50 (j2cc_a_hb_o_26)
    HV o(Object[] arg0) {
    return this.k;
    }

}
