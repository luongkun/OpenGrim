/*
 * Module: Auto X-Bow
 * ID: 164
 * Category: COMBAT
 * Description: Automatically performs crossbow cart attacks
 *
 * Recovered from grim-client-5.0.jar (class a.h1).
 * Recovered surface: 8 field(s), 9 method(s), 8 native.
 * Member dump: 11 field(s), 26 method(s) (module_members.csv).
 */

package recovered.modules.combat;

public class AutoXBow extends xC {
    // ---- Settings ----
    private final bE activationKey; // Activation Key
    private final bE doubleCartKey; // Double Cart Key
    private final bu actions; // Actions
    private final rR placeRail; // Place Rail
    private final rR placeFire; // Place Fire
    private final rR placeProtect; // Place Protect

    // ---- Runtime fields ----
    private AV g;
    private C0Y q;

    public AutoXBow() {
        super(eu.B(164, false, zO.c));
        this.activationKey = new bE(this, "Activation Key");
        this.doubleCartKey = new bE(this, "Double Cart Key");
        this.actions = new bu(this, "Actions");
        this.placeRail = new rR(this.actions, "Place Rail");
        this.placeFire = new rR(this.actions, "Place Fire");
        this.placeProtect = new rR(this.actions, "Place Protect");
        this.g = new AV((xr)this);
        this.q = new C0Y((Object)this, AutoXBow::lambda$new$0);
    }

    // native EA: 0x46ef39592640 (j2cc_a_h1_W_1)
    public native void W();

    @EventHandler
    // native EA: 0x46ef39593180 (j2cc_a_h1_j_2)
    public native void j(Yr var1);

    @EventHandler
    // native EA: 0x46ef39593b90 (j2cc_a_h1_c_3)
    public native void c(Ya var1);

    @EventHandler
    // native EA: 0x46ef395945a0 (j2cc_a_h1_f_4)
    public native void f(Yh var1);

    @EventHandler
    // native EA: 0x46ef395aad20 (j2cc_a_h1_R_5)
    public native void R(Y4 var1);

    @EventHandler
    // native EA: 0x46ef395b0270 (j2cc_a_h1_z_6)
    public native void z(Y5 var1);

    // native EA: 0x46ef395b3240 (j2cc_a_h1_r_7)
    private native void r(Object[] var1);

    // native EA: 0x46ef395bd9b0 (j2cc_a_h1_lambda_new_0_8)
    private static native boolean lambda$new$0();

}
