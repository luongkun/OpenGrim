/*
 * Module: Hitbox
 * ID: 4
 * Category: COMBAT
 * Description: Displays visible entity hitboxes
 *
 * Recovered from grim-client-5.0.jar (class a.hP).
 * Recovered surface: 17 field(s), 34 method(s), 32 native.
 * Member dump: 24 field(s), 56 method(s) (module_members.csv).
 */

package recovered.modules.combat;

public class Hitbox extends xC {
    private static <T> T c(String site, Object... args) { return rec.support.NativeMember.access(Hitbox.class, site, args); }
    private static <T> T a(String site, Object... args) { return rec.support.NativeMember.decoder(Hitbox.class, site, args); }

    // ---- Settings ----
    private final bZ mode; // Mode
    private final ri vanilla; // Vanilla
    private final ri silent; // Silent
    private final bN width; // Width
    private final bN height; // Height
    private final AQ ignoreFriends; // Ignore Friends
    private final AQ disableIfHoldingCobweb; // Disable If Holding Cobweb
    private final AQ onlyForSlots; // Only For Slots
    private final b0 slots; // Slots
    private final AQ invisible; // Invisible
    private final AQ visible; // Visible
    private final bN retryTimeout; // Retry Timeout
    private final AQ staticHeight; // Static Height

    // ---- Runtime fields ----
    private float p;
    private float l;
    private SI J;
    private aZ G;

    public Hitbox() {
        super(eu.B(4, false, zO.c));
        this.mode = new bZ(this, "Mode");
        this.vanilla = new ri(this.mode, "Vanilla");
        this.silent = new ri(this.mode, "Silent");
        this.width = new bN(this, "Width"); // options: 0.01, 0.0, 2.0, 0.0
        this.height = new bN(this, "Height"); // options: 0.01, 0.0, 2.0, 0.0
        this.ignoreFriends = new AQ(this, "Ignore Friends");
        this.disableIfHoldingCobweb = new AQ(this, "Disable If Holding Cobweb");
        this.onlyForSlots = new AQ(this, "Only For Slots");
        this.slots = new b0(this, "Slots");
        this.invisible = new AQ(this, "Invisible");
        this.visible = new AQ(this, "Visible");
        this.retryTimeout = new bN(this, "Retry Timeout"); // options: 10.0, 0.0, 1000.0, 100.0
        this.staticHeight = new AQ(this, "Static Height");
    }

    // native EA: 0x46ef3a73dc50 (j2cc_a_hP_W_1)
    public void W() {
    if (this != 0) {
    super.W();
    this.v(new Object[0]);
    }
    }

    @EventHandler
    // native EA: 0x46ef3a73df90 (j2cc_a_hP_n_2)
    public native void n(YF var1);

    @EventHandler
    // native EA: 0x46ef3a748df0 (j2cc_a_hP_d_3)
    public native void d(Y4 var1);

    @EventHandler
    // native EA: 0x46ef3a7520f0 (j2cc_a_hP_C_4)
    public native void C(Y5 var1);

    // native EA: 0x46ef3a75f180 (j2cc_a_hP_F_5)
    public native boolean F(SI var1);

    // native EA: 0x46ef3a76f730 (j2cc_a_hP_r_6)
    public native W5 r(SI var1, W5 var2);

    // native EA: 0x46ef3a784780 (j2cc_a_hP_U_7)
    private native lh U(Object[] var1);

    // native EA: 0x46ef3a799760 (j2cc_a_hP_C_8)
    private native lh C(Object[] var1);

    // native EA: 0x46ef3a79e8c0 (j2cc_a_hP_n_9)
    private native mz n(Object[] var1);

    // native EA: 0x46ef3a7a0d90 (j2cc_a_hP_Q_10)
    private native boolean Q(Object[] var1);

    private boolean y(long l, SI sI) {
        Object object;
        block13: {
            block11: {
                CallSite callSite;
                block12: {
                    SI sI2;
                    block10: {
                        l = b ^ l;
                        callSite = Hitbox.c("\u00c4", (long)-8825250871537794351L, (long)l);
                        try {
                            try {
                                sI2 = sI;
                                if (callSite == false) break block10;
                                if (Hitbox.c("S", (Object)sI2, (long)-8822652047066776940L, (long)l) == false) break block11;
                            }
                            catch (Pl pl) {
                                throw Hitbox.c("\u00c4", (Object)((Object)pl), (long)-8824225944687959162L, (long)l);
                            }
                            sI2 = sI;
                        }
                        catch (Pl pl) {
                            throw Hitbox.c("\u00c4", (Object)((Object)pl), (long)-8824225944687959162L, (long)l);
                        }
                    }
                    try {
                        try {
                            object = Hitbox.c("S", (Object)sI2, (long)-8824018529493330999L, (long)l);
                            if (0L >= l || callSite == false) break block12;
                            if (object) break block11;
                        }
                        catch (Pl pl) {
                            throw Hitbox.c("\u00c4", (Object)((Object)pl), (long)-8824225944687959162L, (long)l);
                        }
                        object = this.F(sI);
                    }
                    catch (Pl pl) {
                        throw Hitbox.c("\u00c4", (Object)((Object)pl), (long)-8824225944687959162L, (long)l);
                    }
                }
                try {
                    if (callSite == false) break block13;
                    if (!object) break block11;
                }
                catch (Pl pl) {
                    throw Hitbox.c("\u00c4", (Object)((Object)pl), (long)-8824225944687959162L, (long)l);
                }
                object = 1;
                break block13;
            }
            object = false;
        }
        return object;
    }

    // native EA: 0x46ef3a7a9da0 (j2cc_a_hP_v_12)
    private native void v(Object[] var1);

    // native EA: 0x46ef3a7a9e90 (j2cc_a_hP_f_13)
    private native mz f(Object[] var1);

    // native EA: 0x46ef3a7b0af0 (j2cc_a_hP_o_14)
    public native bZ o();

    // native EA: 0x46ef3a7b0bf0 (j2cc_a_hP_S_15)
    public ri S() {
    return this.vanilla;
    }

    // native EA: 0x46ef3a7b0cf0 (j2cc_a_hP_V_16)
    public ri V() {
    return this.silent;
    }

    // native EA: 0x46ef3a7b0df0 (j2cc_a_hP_J_17)
    public native bN J();

    // native EA: 0x46ef3a7b0ef0 (j2cc_a_hP_R_18)
    public native bN R();

    // native EA: 0x46ef3a7b0ff0 (j2cc_a_hP_z_19)
    public AQ z() {
    return this.ignoreFriends;
    }

    // native EA: 0x46ef3a7b10f0 (j2cc_a_hP_R_20)
    public native AQ R();

    // native EA: 0x46ef3a7b11f0 (j2cc_a_hP_M_21)
    public AQ M() {
    return this.onlyForSlots;
    }

    // native EA: 0x46ef3a7b12f0 (j2cc_a_hP_r_22)
    public native b0 r();

    // native EA: 0x46ef3a7b13f0 (j2cc_a_hP_E_23)
    public AQ E() {
    return this.invisible;
    }

    // native EA: 0x46ef3a7b14f0 (j2cc_a_hP_v_24)
    public native AQ v();

    // native EA: 0x46ef3a7b15f0 (j2cc_a_hP_n_25)
    public native bN n();

    // native EA: 0x46ef3a7b16f0 (j2cc_a_hP_J_26)
    public native AQ J();

    // native EA: 0x46ef3a7b17f0 (j2cc_a_hP_o_27)
    public native float o();

    // native EA: 0x46ef3a7b1900 (j2cc_a_hP_H_28)
    public float H() {
    return this.l;
    }

    // native EA: 0x46ef3a7b1a10 (j2cc_a_hP_L_29)
    public SI L() {
    return this.J;
    }

    // native EA: 0x46ef3a7b1b10 (j2cc_a_hP_I_30)
    public aZ I() {
    return this.G;
    }

    // native EA: 0x46ef3a7b1c10 (j2cc_a_hP_lambda_raycastRealHit_0_31)
    private static boolean lambda$raycastRealHit$0(int arg0, SI arg1, int arg2, short arg3, SI arg4) {
    return arg4 == arg1;
    }

    // native EA: 0x46ef3a7b1cc0 (j2cc_a_hP_lambda_new_1_32)
    private native void lambda$new$1(int var1, short var2, int var3);

    // native EA: 0x46ef3a7b2870 (j2cc_a_hP_lambda_new_0_33)
    private native void lambda$new$0(int var1, int var2, byte var3);

}