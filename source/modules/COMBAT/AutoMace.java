/*
 * Module: Auto Mace
 * ID: 172
 * Category: COMBAT
 * Description: Makes fighting with Mace much easier
 *
 * Recovered from grim-client-5.0.jar (class a.h3).
 * Recovered surface: 24 field(s), 49 method(s), 44 native.
 * Member dump: 32 field(s), 73 method(s) (module_members.csv).
 */

package recovered.modules.combat;

import org.jspecify.annotations.Nullable;

public class AutoMace extends xC implements zC, F5 {
    // ---- Settings ----
    private final bN fallDistance; // Fall Distance
    private final bJ cps; // CPS
    private final AQ simulateMouse; // Simulate Mouse
    private final AQ workWithMaceSwap; // Work With Mace Swap
    private final AQ autoAim; // Auto Aim
    private final AQ cancelWhileGliding; // Cancel While Gliding
    private final AQ cancelInScreens; // Cancel In Screens
    private final bv target; // Target
    private final bu targetOptions; // Target Options
    private final rR ignoreFriends; // Ignore Friends
    private final rR ignoreNaked; // Ignore Naked
    private final rR ignoreWalls; // Ignore Walls
    private final bN range; // Range
    private final bN limitFOV; // Limit FOV
    private final AQ randomize; // Randomize

    // ---- Runtime fields ----
    private Aw X;
    private AV b;
    private bt w;
    private b2 u;
    private A5 z;
    private d3 R;
    private Fc d;
    private Sz p;
    private zr k;

    public AutoMace() {
        super(eu.B(172, false, zO.c));
        this.fallDistance = new bN(this, "Fall Distance");
        this.cps = new bJ(this, "CPS");
        this.simulateMouse = new AQ(this, "Simulate Mouse");
        this.workWithMaceSwap = new AQ(this, "Work With Mace Swap");
        this.autoAim = new AQ(this, "Auto Aim");
        this.cancelWhileGliding = new AQ(this, "Cancel While Gliding");
        this.cancelInScreens = new AQ(this, "Cancel In Screens");
        this.target = new bv(this, "Target");
        this.targetOptions = new bu(this, "Target Options");
        this.ignoreFriends = new rR(this, "Ignore Friends");
        this.ignoreNaked = new rR(this, "Ignore Naked");
        this.ignoreWalls = new rR(this, "Ignore Walls");
        this.range = new bN(this, "Range");
        this.limitFOV = new bN(this, "Limit FOV");
        this.randomize = new AQ(this, "Randomize");
    }

    // native EA: 0x46ef3961be00 (j2cc_a_h3_W_1)
    public native void W();

    @Nullable
    public oD f(cC var1) {
        try {
            if (var1 == obfuscatedCall("Ï", 8335104881869071278L, 0x1ed646f673bcL)) {
                return obfuscatedCall("Ï", 8332219469549719822L, 0x1ed646f673bcL);
            }
        } catch (Pl var4) {
            throw obfuscatedCall("Æ", var4, 8333898592174901253L, 0x1ed646f673bcL);
        }

        return null;
    }

    public void x(cC var1, J var2, Dw var3) {
        obfuscatedCall("Ô", this.z, obfuscatedCall("Ô", var3, -5045613656301589336L, 0x2febd8b1b9e4L), -5044954277499313995L, 0x2febd8b1b9e4L);
    }

    // native EA: 0x46ef3961c450 (j2cc_a_h3_y_4)
    public native void y(Y4 var1);

    @EventHandler
    // native EA: 0x46ef3962ea70 (j2cc_a_h3_C_5)
    public native void C(Y5 var1);

    @EventHandler
    // native EA: 0x46ef39639800 (j2cc_a_h3_v_6)
    public native void v(Yr var1);

    // native EA: 0x46ef39639ac0 (j2cc_a_h3_N_7)
    public native zr N();

    // native EA: 0x46ef3963c400 (j2cc_a_h3_l_8)
    public native dy l();

    @Nullable
    // native EA: 0x46ef3963db70 (j2cc_a_h3_V_9)
    public native dy V(double var1);

    // native EA: 0x46ef396429c0 (j2cc_a_h3_O_10)
    public native boolean O();

    // native EA: 0x46ef39644fe0 (j2cc_a_h3_J_11)
    public native float J();

    // native EA: 0x46ef396473b0 (j2cc_a_h3_n_12)
    public native boolean n();

    // native EA: 0x46ef39647e50 (j2cc_a_h3_S_13)
    public native boolean S();

    @EventHandler
    public void x(Ya var1) {
        this.I(new Object[]{var4});
    }

    // native EA: 0x46ef39647e60 (j2cc_a_h3_G_15)
    private native zr G(Object[] var1);

    // native EA: 0x46ef3964b400 (j2cc_a_h3_p_16)
    private native zr p(Object[] var1);

    // native EA: 0x46ef39651630 (j2cc_a_h3_M_17)
    private native NY M(Object[] var1);

    @Nullable
    // native EA: 0x46ef39653140 (j2cc_a_h3_k_18)
    private native dy k(Object[] var1);

    // native EA: 0x46ef3965b260 (j2cc_a_h3_l_19)
    private native boolean l(Object[] var1);

    // native EA: 0x46ef39660f20 (j2cc_a_h3_A_20)
    private native boolean A(Object[] var1);

    private boolean x(Object[] param1) {
        Object object;
        block8: {
            block7: {
                CallSite callSite;
                long l;
                block6: {
                    l = (Long)objectArray[0];
                    l = c ^ l;
                    callSite = AutoMace.d("\u00c6", (long)-8102299485986188355L, (long)l);
                    try {
                        try {
                            object = AutoMace.d("\u00d4", (Object)AutoMace.d("\u00d4", (Object)AutoMace.d("\u00cf", (long)-8103784862285411330L, (long)l), (long)-8103019154013451952L, (long)l), (long)-8105818123720472589L, (long)l);
                            if (callSite == false) break block6;
                            if (object == false) break block7;
                        }
                        catch (Pl pl) {
                            throw AutoMace.d("\u00c6", (Object)((Object)pl), (long)-8104854524066302937L, (long)l);
                        }
                        object = AutoMace.d("\u00d4", (Object)this.X, (Object)AutoMace.d("\u00d4", (Object)AutoMace.d("\u00d4", (Object)AutoMace.d("\u00d4", (Object)AutoMace.d("\u00cf", (long)-8103784862285411330L, (long)l), (long)-8103019154013451952L, (long)l), (long)-8104913540660918240L, (long)l), (long)-8105282918132425479L, (long)l), (long)-8102244866907785978L, (long)l);
                    }
                    catch (Pl pl) {
                        throw AutoMace.d("\u00c6", (Object)((Object)pl), (long)-8104854524066302937L, (long)l);
                    }
                }
                try {
                    if (callSite == false) break block8;
                    if (object == false) break block7;
                }
                catch (Pl pl) {
                    throw AutoMace.d("\u00c6", (Object)((Object)pl), (long)-8104854524066302937L, (long)l);
                }
                object = true;
                break block8;
            }
            object = false;
        }
        return (boolean)object;
    }

    // native EA: 0x46ef39668ce0 (j2cc_a_h3_i_22)
    private native boolean i(Object[] var1);

    // native EA: 0x46ef3966d1b0 (j2cc_a_h3_I_23)
    private native void I(Object[] var1);

    // native EA: 0x46ef3966dfd0 (j2cc_a_h3_e_24)
    private void e(Object[] arg0) {
    if (this.d != 0) {
    this.d.A();
    this.k = 0;
    }
    }

    // native EA: 0x46ef3966e260 (j2cc_a_h3_k_25)
    private native void k(Object[] var1);

    // native EA: 0x46ef3966ed80 (j2cc_a_h3_N_26)
    public native bN N();

    // native EA: 0x46ef3966ee80 (j2cc_a_h3_j_27)
    public native bJ j();

    // native EA: 0x46ef3966ef80 (j2cc_a_h3_h_28)
    public native AQ h();

    // native EA: 0x46ef3966f080 (j2cc_a_h3_v_29)
    public native AQ v();

    // native EA: 0x46ef3966f180 (j2cc_a_h3_E_30)
    public AQ E() {
    return this.autoAim;
    }

    // native EA: 0x46ef3966f280 (j2cc_a_h3_r_31)
    public AQ r() {
    return this.cancelWhileGliding;
    }

    // native EA: 0x46ef3966f380 (j2cc_a_h3_L_32)
    public native AQ L();

    // native EA: 0x46ef3966f480 (j2cc_a_h3_I_33)
    public native Aw I();

    // native EA: 0x46ef3966f580 (j2cc_a_h3_j_34)
    public native bv j();

    // native EA: 0x46ef3966f680 (j2cc_a_h3_L_35)
    public native bu L();

    // native EA: 0x46ef3966f780 (j2cc_a_h3_A_36)
    public native rR A();

    // native EA: 0x46ef3966f880 (j2cc_a_h3_W_37)
    public native rR W();

    // native EA: 0x46ef3966f980 (j2cc_a_h3_T_38)
    public rR T() {
    return this.ignoreWalls;
    }

    // native EA: 0x46ef3966fa80 (j2cc_a_h3_N_39)
    public native AV N();

    // native EA: 0x46ef3966fb80 (j2cc_a_h3_Z_40)
    public bt Z() {
    return this.w;
    }

    // native EA: 0x46ef3966fc80 (j2cc_a_h3_I_41)
    public native b2 I();

    // native EA: 0x46ef3966fd80 (j2cc_a_h3_C_42)
    public native bN C();

    // native EA: 0x46ef3966fe80 (j2cc_a_h3_O_43)
    public native A5 O();

    // native EA: 0x46ef3966ff80 (j2cc_a_h3_Y_44)
    public bN Y() {
    return this.limitFOV;
    }

    // native EA: 0x46ef39670080 (j2cc_a_h3_C_45)
    public native AQ C();

    // native EA: 0x46ef39670180 (j2cc_a_h3_h_46)
    public native d3 h();

    // native EA: 0x46ef39670280 (j2cc_a_h3_s_47)
    public Fc s() {
    return this.d;
    }

    // native EA: 0x46ef39670380 (j2cc_a_h3_u_48)
    public Sz u() {
    return this.p;
    }

}