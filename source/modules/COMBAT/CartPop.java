/*
 * Module: Cart Pop
 * ID: 173
 * Category: COMBAT
 * Description: Automatically carts enemies after they pop a totem
 *
 * Recovered from grim-client-5.0.jar (class a.hl).
 * Recovered surface: 8 field(s), 13 method(s), 12 native.
 * Member dump: 13 field(s), 31 method(s) (module_members.csv).
 */

package recovered.modules.combat;

public class CartPop extends xC {
    // ---- Settings ----
    private final bN range; // Range
    private final bN cartDistance; // Cart Distance
    private final AQ placeProtect; // Place Protect
    private final AQ ignoreFriends; // Ignore Friends

    // ---- Runtime fields ----
    private AV w;
    private C0Y Z;
    private CEs F;
    private CEs b;

    public CartPop() {
        super(eu.B(173, false, zO.c));
        this.range = new bN(this, "Range"); // options: 0.1, 2.0, 8.0, 5.0
        this.cartDistance = new bN(this, "Cart Distance"); // options: 0.1, 1.0, 3.0, 2.0
        this.placeProtect = new AQ(this, "Place Protect");
        this.ignoreFriends = new AQ(this, "Ignore Friends");
        this.w = new AV((xr)this);
        this.Z = new C0Y((Object)this, CartPop::lambda$new$0);
    }

    // native EA: 0x46ef3a430510 (j2cc_a_hl_W_1)
    public native void W();

    @EventHandler
    // native EA: 0x46ef3a4309f0 (j2cc_a_hl_G_2)
    public native void G(Yr var1);

    @EventHandler
    // native EA: 0x46ef3a430cb0 (j2cc_a_hl_I_3)
    public native void I(Ya var1);

    @EventHandler
    // native EA: 0x46ef3a430f70 (j2cc_a_hl_X_4)
    public native void X(Yo var1);

    @EventHandler
    // native EA: 0x46ef3a437160 (j2cc_a_hl_N_5)
    public native void N(Y4 var1);

    @EventHandler
    // native EA: 0x46ef3a43c970 (j2cc_a_hl_j_6)
    public native void j(Y5 var1);

    // native EA: 0x46ef3a4439e0 (j2cc_a_hl_T_7)
    private native void T(Object[] var1);

    // native EA: 0x46ef3a4499d0 (j2cc_a_hl_w_8)
    private native void w(Object[] var1);

    // native EA: 0x46ef3a454b40 (j2cc_a_hl_D_9)
    private native boolean D(Object[] var1);

    // native EA: 0x46ef3a459350 (j2cc_a_hl_u_10)
    private native void u(Object[] var1);

    // native EA: 0x46ef3a45a0f0 (j2cc_a_hl_lambda_onPacket_0_11)
    private native void lambda$onPacket$0(vx var1, long var2);

    // native EA: 0x46ef3a45a430 (j2cc_a_hl_lambda_new_0_12)
    private static native boolean lambda$new$0();

}
