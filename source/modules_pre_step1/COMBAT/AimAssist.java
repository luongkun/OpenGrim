/*
 * Module: Aim Assist
 * ID: 8
 * Category: COMBAT
 * Description: Automatically aims toward entities
 *
 * Recovered from grim-client-5.0.jar (class a.x6).
 * Recovered surface: 22 field(s), 32 method(s), 26 native.
 * Member dump: 31 field(s), 54 method(s) (module_members.csv).
 */

package recovered.modules.combat;

import org.jspecify.annotations.Nullable;

public class AimAssist extends xC implements F5 {
    // ---- Settings ----
    private final bZ activation; // Activation
    private final ri assisted; // Assisted
    private final ri onAttack; // On Attack
    private final ri alwaysOn; // Always On
    private final bN strength; // Strength
    private final bv target; // Target
    private final bN range; // Range
    private final b2 range2; // Range
    private final AQ randomize; // Randomize
    private final bu targetOptions; // Target Options
    private final rR ignoreFriends; // Ignore Friends
    private final rR ignoreNaked; // Ignore Naked
    private final rR ignoreWalls; // Ignore Walls

    // ---- Runtime fields ----
    private AV J;
    private bt p;
    private A5 R;
    private AL I;
    private Ae O;
    private d3 r;
    private Fc S;
    private zr N;
    private float v;

    public AimAssist() {
        super(eu.B(8, false, zO.c));
        this.activation = new bZ(this, "Activation");
        this.assisted = new ri(this.activation, "Assisted");
        this.onAttack = new ri(this.activation, "On Attack");
        this.alwaysOn = new ri(this.activation, "Always On");
        this.strength = new bN(this, "Strength"); // options: 1.0, 0.0, 500.0, 100.0
        this.target = new bv(this, "Target");
        this.range = new bN(this, "Range"); // options: 0.1, 1.0, 50.0, 6.0
        this.range2 = new b2(this, "Range");
        this.randomize = new AQ(this, "Randomize");
        this.targetOptions = new bu(this, "Target Options");
        this.ignoreFriends = new rR(this.targetOptions, "Ignore Friends");
        this.ignoreNaked = new rR(this.targetOptions, "Ignore Naked");
        this.ignoreWalls = new rR(this.targetOptions, "Ignore Walls");
        this.J = new AV(this);
        this.p = new bt(this);
        this.I = new AL(this);
        this.O = new Ae(this);
        this.r = new d3();
        this.S = new Fc();
    }

    // native EA: 0x46ef4264cd00 (j2cc_a_x6_W_1)
    public native void W();

    @Nullable
    public oD f(cC var1) {
        try {
            if (var1 == obfuscatedCall("W", 8336585227533028486L, 0x1ed646f673bcL)) {
                return obfuscatedCall("W", 8334885979789938177L, 0x1ed646f673bcL);
            }
        } catch (Pl var4) {
            throw obfuscatedCall("Ú", var4, 8334419494535353694L, 0x1ed646f673bcL);
        }

        return null;
    }

    public void x(cC var1, J var2, Dw var3) {
        obfuscatedCall("P", this.R, obfuscatedCall("P", var3, -5045064272033309676L, 0x2febd8b1b9e4L), -5046316508298479698L, 0x2febd8b1b9e4L);
    }

    @EventHandler( priority = Priority.HIGH )
    public void x(YT param1) {
        // Body not recovered.
    }

    @EventHandler
    // native EA: 0x46ef4264d1e0 (j2cc_a_x6_I_5)
    public native void I(Yw var1);

    @EventHandler
    // native EA: 0x46ef4264d2d0 (j2cc_a_x6_k_6)
    public native void k(Ya var1);

    private TU R(Object[] param1) {
        // Body not recovered.
    }

    // native EA: 0x46ef4264d590 (j2cc_a_x6_a_8)
    private native zr a(Object[] var1);

    // native EA: 0x46ef42651680 (j2cc_a_x6_r_9)
    private native void r(Object[] var1);

    // native EA: 0x46ef426524e0 (j2cc_a_x6_D_10)
    public native bZ D();

    // native EA: 0x46ef426525e0 (j2cc_a_x6_Y_11)
    public native ri Y();

    // native EA: 0x46ef426526e0 (j2cc_a_x6_C_12)
    public native ri C();

    // native EA: 0x46ef426527e0 (j2cc_a_x6_A_13)
    public native ri A();

    // native EA: 0x46ef426528e0 (j2cc_a_x6_u_14)
    public native bN u();

    // native EA: 0x46ef426529e0 (j2cc_a_x6_Q_15)
    public native bv Q();

    // native EA: 0x46ef42652ae0 (j2cc_a_x6_k_16)
    public native bN k();

    // native EA: 0x46ef42652be0 (j2cc_a_x6_w_17)
    public native AV w();

    public bt x() {
        return this.p;
    }

    // native EA: 0x46ef42652ce0 (j2cc_a_x6_C_19)
    public native b2 C();

    // native EA: 0x46ef42652de0 (j2cc_a_x6_s_20)
    public native AQ s();

    // native EA: 0x46ef42652ee0 (j2cc_a_x6_g_21)
    public native A5 g();

    // native EA: 0x46ef42652fe0 (j2cc_a_x6_C_22)
    public native bu C();

    // native EA: 0x46ef426530e0 (j2cc_a_x6_o_23)
    public native rR o();

    // native EA: 0x46ef426531e0 (j2cc_a_x6_G_24)
    public native rR G();

    // native EA: 0x46ef426532e0 (j2cc_a_x6_b_25)
    public native rR b();

    // native EA: 0x46ef426533e0 (j2cc_a_x6_I_26)
    public native AL I();

    // native EA: 0x46ef426534e0 (j2cc_a_x6_w_27)
    public native Ae w();

    // native EA: 0x46ef426535e0 (j2cc_a_x6_o_28)
    public native d3 o();

    // native EA: 0x46ef426536e0 (j2cc_a_x6_V_29)
    public native Fc V();

    // native EA: 0x46ef426537e0 (j2cc_a_x6_t_30)
    public native zr t();

    // native EA: 0x46ef426538e0 (j2cc_a_x6_w_31)
    public native float w();

}
