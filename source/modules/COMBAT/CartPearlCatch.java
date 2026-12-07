/*
 * Module: Cart Pearl Catch
 * ID: 174
 * Category: COMBAT
 * Description: Places TNT carts where enemy pearls land
 *
 * Recovered from grim-client-5.0.jar (class a.h8).
 * Recovered surface: 12 field(s), 12 method(s), 10 native.
 * Member dump: 16 field(s), 31 method(s) (module_members.csv).
 */

package recovered.modules.combat;

public class CartPearlCatch extends xC {
    // ---- Settings ----
    private final bZ mode; // Mode
    private final ri autoXBow; // Auto X-Bow
    private final ri cartAssist; // Cart Assist
    private final bN cartDistance; // Cart Distance
    private final AQ placeProtect; // Place Protect
    private final AQ ignoreFriends; // Ignore Friends

    // ---- Runtime fields ----
    private AV v;
    private C0Y V;
    private ff q;
    private CEs d;
    private mz D;
    private int n;

    public CartPearlCatch() {
        super(eu.B(174, false, zO.c));
        this.mode = new bZ(this, "Mode");
        this.autoXBow = new ri(this.mode, "Auto X-Bow");
        this.cartAssist = new ri(this.mode, "Cart Assist");
        this.cartDistance = new bN(this, "Cart Distance"); // options: 0.1, 1.0, 3.0, 2.0
        this.placeProtect = new AQ(this, "Place Protect");
        this.ignoreFriends = new AQ(this, "Ignore Friends");
        this.v = new AV((xr)this);
        this.V = new C0Y((Object)this, () -> this.N(l2));
    }

    // native EA: 0x46ef398e88b0 (j2cc_a_h8_W_1)
    public native void W();

    @EventHandler
    // native EA: 0x46ef398e8d90 (j2cc_a_h8_j_2)
    public native void j(Yr var1);

    @EventHandler
    // native EA: 0x46ef398e9050 (j2cc_a_h8_A_3)
    public native void A(Ya var1);

    @EventHandler
    // native EA: 0x46ef398e9310 (j2cc_a_h8_m_4)
    public native void m(Y4 var1);

    @EventHandler
    // native EA: 0x46ef398f0990 (j2cc_a_h8_O_5)
    public native void O(Y5 var1);

    // native EA: 0x46ef398f3960 (j2cc_a_h8_e_6)
    private native void e(Object[] var1);

    // native EA: 0x46ef398fb7a0 (j2cc_a_h8_R_7)
    private native boolean R(Object[] var1);

    private K4 x(Object[] objectArray) {
        long l = (Long)objectArray[0];
        CEs cEs = (CEs)objectArray[2];
        long l2 = (l = a ^ l) ^ 0x7AE33699570FL;
        return CartPearlCatch.b("c", (Object)CartPearlCatch.b("\u00d5", (Object)CartPearlCatch.b("\u00d5", (Object)CartPearlCatch.b("\u00d5", (Object)CartPearlCatch.b("c", (Object)((ff)objectArray[1]), (long)-1671709718812067846L, (long)l), (Object)CartPearlCatch.b("D", (long)-1667471163543386548L, (long)l), (long)-1669561966817389155L, (long)l), sI -> {
            Object object;
            block8: {
                block7: {
                    SI sI2;
                    CallSite callSite;
                    block6: {
                        l2 = a ^ l2;
                        callSite = CartPearlCatch.b("c", (long)-2371562781704417025L, (long)l2);
                        try {
                            try {
                                sI2 = sI;
                                if (callSite == null) break block6;
                                if (sI2 == cEs) break block7;
                            }
                            catch (Pl pl) {
                                throw CartPearlCatch.b("c", (Object)((Object)pl), (long)-2373755387331349571L, (long)l2);
                            }
                            sI2 = sI;
                        }
                        catch (Pl pl) {
                            throw CartPearlCatch.b("c", (Object)((Object)pl), (long)-2373755387331349571L, (long)l2);
                        }
                    }
                    try {
                        object = CartPearlCatch.b("\u00d5", (Object)sI2, (long)-2372535971625040177L, (long)l2);
                        if (callSite == null) break block8;
                        if (!object) break block7;
                    }
                    catch (Pl pl) {
                        throw CartPearlCatch.b("c", (Object)((Object)pl), (long)-2373755387331349571L, (long)l2);
                    }
                    object = 1;
                    break block8;
                }
                object = false;
            }
            return object;
        }, (long)-1668819480198831948L, (long)l), (double)((double)CartPearlCatch.b("\u00d5", (Object)CartPearlCatch.b("\u00d5", (Object)CartPearlCatch.b("D", (long)-1669800157968947958L, (long)l), (long)-1669634060920972680L, (long)l), (long)-1670274683292806150L, (long)l)), (long)-1669701610475525740L, (long)l), (long)-1668130563049860219L, (long)l);
    }

    // native EA: 0x46ef3990b1d0 (j2cc_a_h8_y_9)
    private native mz y(Object[] var1);

    // native EA: 0x46ef39918ca0 (j2cc_a_h8_N_10)
    private native boolean N(long var1);

    // native EA: 0x46ef3991f7d0 (j2cc_a_h8_U_11)
    private native void U(Object[] var1);

}