/*
 * Module: Auto Crystal
 * ID: 28
 * Category: COMBAT
 * Description: Automatically places and breaks crystals
 *
 * Recovered from grim-client-5.0.jar (class a.ho).
 * Recovered surface: 16 field(s), 25 method(s), 23 native.
 * Member dump: 24 field(s), 49 method(s) (module_members.csv).
 */

package recovered.modules.combat;

public class AutoCrystal extends xC {
    // ---- Settings ----
    private final AQ activateOnKey; // Activate On Key
    private final bE activationKey; // Activation Key
    private final AQ simulateMouse; // Simulate Mouse
    private final bJ placeDelay; // Place Delay
    private final bJ breakDelay; // Break Delay
    private final AQ noCountGlitch; // No Count Glitch
    private final AQ noBounce; // No Bounce
    private final AQ stopOnKill; // Stop on Kill
    private final bN stopTime; // Stop Time
    private final AQ damageTick; // Damage Tick
    private final AQ predictId; // Predict Id

    // ---- Runtime fields ----
    private aZ D;
    private aZ c;
    private int j;
    private Set<Integer> G;
    private zD I;

    public AutoCrystal() {
        super(eu.B(28, false, zO.c));
        this.activateOnKey = new AQ(this, "Activate On Key");
        this.activationKey = new bE(this, "Activation Key");
        this.simulateMouse = new AQ(this, "Simulate Mouse");
        this.placeDelay = new bJ(this, "Place Delay"); // options: 1.0, 0.0, 10.0, 0.0, 0.0
        this.breakDelay = new bJ(this, "Break Delay"); // options: 1.0, 0.0, 10.0, 0.0, 0.0
        this.noCountGlitch = new AQ(this, "No Count Glitch");
        this.noBounce = new AQ(this, "No Bounce");
        this.stopOnKill = new AQ(this, "Stop on Kill");
        this.stopTime = new bN(this, "Stop Time"); // options: 25.0, 0.0, 8000.0, 1000.0
        this.damageTick = new AQ(this, "Damage Tick");
        this.predictId = new AQ(this, "Predict Id");
    }

    // native EA: 0x46ef3a6640d0 (j2cc_a_ho_R_1)
    public native void R();

    // native EA: 0x46ef3a665150 (j2cc_a_ho_W_2)
    public native void W();

    @EventHandler
    // native EA: 0x46ef3a6656b0 (j2cc_a_ho_C_3)
    public native void C(Y5 var1);

    // native EA: 0x46ef3a677720 (j2cc_a_ho_J_4)
    private native void J(Object[] var1);

    // native EA: 0x46ef3a67d980 (j2cc_a_ho_G_5)
    private native void G(Object[] var1);

    // native EA: 0x46ef3a67fa70 (j2cc_a_ho_R_6)
    private native boolean R(Object[] var1);

    // native EA: 0x46ef3a693040 (j2cc_a_ho_P_7)
    private native void P(Object[] var1);

    // native EA: 0x46ef3a69e760 (j2cc_a_ho_Y_8)
    private native void Y(Object[] var1);

    // native EA: 0x46ef3a6addb0 (j2cc_a_ho_t_9)
    private native boolean t(Object[] var1);

    private static boolean E(int var0, char var1, char var2, CEs var3) {
        long var4 = ((long)var0 << 32 | (long)var1 << 48 >>> 32 | (long)var2 << 48 >>> 48) ^ a;
        int[] var10000 = obfuscatedCall("Ê", -6159869016699088370L, var4);
        CEK var7 = obfuscatedCall("â", var3, -6160227789337550389L, var4);
        int[] var6 = var10000;

        label33: {
            try {
                var10 = var7;
                if (var6 != null) {
                    break label33;
                }

                if (var7 == null) {
                    return false;
                }
            } catch (Pl var9) {
                throw obfuscatedCall("Ê", var9, -6160097885302583642L, var4);
            }

            var10 = var7;
        }

        try {
            boolean var11 = obfuscatedCall("â", var10, obfuscatedCall("Æ", -6159647678734175531L, var4), -6157012882781657155L, var4);
            if (var6 != null) {
                return var11;
            }

            if (var11) {
                return true;
            }
        } catch (Pl var8) {
            throw obfuscatedCall("Ê", var8, -6160097885302583642L, var4);
        }

        return false;
    }

    // native EA: 0x46ef3a6bbb60 (j2cc_a_ho_N_11)
    private native boolean N(Object[] var1);

    // native EA: 0x46ef3a6d2ee0 (j2cc_a_ho_g_12)
    private native void g(Object[] var1);

    // native EA: 0x46ef3a6d3c30 (j2cc_a_ho_n_13)
    public AQ n() {
    return this.activateOnKey;
    }

    // native EA: 0x46ef3a6d3d30 (j2cc_a_ho_R_14)
    public native bE R();

    // native EA: 0x46ef3a6d3e30 (j2cc_a_ho_h_15)
    public AQ h() {
    return this.simulateMouse;
    }

    // native EA: 0x46ef3a6d3f30 (j2cc_a_ho_g_16)
    public native bJ g();

    // native EA: 0x46ef3a6d4030 (j2cc_a_ho_f_17)
    public bJ f() {
    return this.breakDelay;
    }

    // native EA: 0x46ef3a6d4130 (j2cc_a_ho_T_18)
    public AQ T() {
    return this.noCountGlitch;
    }

    // native EA: 0x46ef3a6d4230 (j2cc_a_ho_Z_19)
    public AQ Z() {
    return this.noBounce;
    }

    // native EA: 0x46ef3a6d4330 (j2cc_a_ho_G_20)
    public native AQ G();

    // native EA: 0x46ef3a6d4430 (j2cc_a_ho_N_21)
    public native bN N();

    // native EA: 0x46ef3a6d4530 (j2cc_a_ho_c_22)
    public AQ c() {
    return this.predictId;
    }

    // native EA: 0x46ef3a6d4630 (j2cc_a_ho_N_23)
    public native aZ N();

    // native EA: 0x46ef3a6d4730 (j2cc_a_ho_G_24)
    public native aZ G();

}