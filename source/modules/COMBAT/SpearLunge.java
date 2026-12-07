/*
 * Module: Spear Lunge
 * ID: 148
 * Category: COMBAT
 * Description: Automatically performs lunges with a spear
 *
 * Recovered from grim-client-5.0.jar (class a.hs).
 * Recovered surface: 7 field(s), 18 method(s), 17 native.
 * Member dump: 10 field(s), 35 method(s) (module_members.csv).
 */

package recovered.modules.combat;

public class SpearLunge extends xC {
    // ---- Settings ----
    private final bE activationKey; // Activation Key
    private final AQ checkCooldown; // Check Cooldown

    // ---- Runtime fields ----
    private R4 r;
    private AC X;
    private aZ s;
    private boolean g;
    private zD l;

    public SpearLunge() {
        super(eu.B(148, false, zO.c));
        this.activationKey = new bE(this, "Activation Key");
        this.checkCooldown = new AQ(this, "Check Cooldown");
        this.r = new R4(this);
        this.X = new AC(this, false, true);
    }

    // native EA: 0x46ef3aa3a5e0 (j2cc_a_hs_W_1)
    public native void W();

    @EventHandler
    // native EA: 0x46ef3aa3aac0 (j2cc_a_hs_U_2)
    public native void U(Yr var1);

    @EventHandler
    // native EA: 0x46ef3aa3ad80 (j2cc_a_hs_y_3)
    public native void y(Yh var1);

    @EventHandler
    // native EA: 0x46ef3aa488f0 (j2cc_a_hs_G_4)
    public native void G(Y5 var1);

    // native EA: 0x46ef3aa69860 (j2cc_a_hs_c_5)
    private native boolean c(Object[] var1);

    // native EA: 0x46ef3aa6e340 (j2cc_a_hs_j_6)
    private native boolean j(Object[] var1);

    // native EA: 0x46ef3aa71e90 (j2cc_a_hs_Y_7)
    private native void Y(Object[] var1);

    // native EA: 0x46ef3aa74030 (j2cc_a_hs_F_8)
    private native void F(Object[] var1);

    // native EA: 0x46ef3aa74eb0 (j2cc_a_hs_z_9)
    private native void z(Object[] var1);

    // native EA: 0x46ef3aa77bc0 (j2cc_a_hs_I_10)
    private native void I(Object[] var1);

    // native EA: 0x46ef3aa795e0 (j2cc_a_hs_g_11)
    public bE g() {
    return this.activationKey;
    }

    // native EA: 0x46ef3aa796e0 (j2cc_a_hs_r_12)
    public R4 r() {
    return this.r;
    }

    // native EA: 0x46ef3aa797e0 (j2cc_a_hs_J_13)
    public AQ J() {
    return this.checkCooldown;
    }

    // native EA: 0x46ef3aa798e0 (j2cc_a_hs_c_14)
    public native AC c();

    // native EA: 0x46ef3aa799e0 (j2cc_a_hs_W_15)
    public native aZ W();

    // native EA: 0x46ef3aa79ae0 (j2cc_a_hs_m_16)
    public boolean m() {
    return (this.g != 0);
    }

    // native EA: 0x46ef3aa79be0 (j2cc_a_hs_e_17)
    public zD e() {
    return this.l;
    }

}
