/*
 * Module: Mace Swap
 * ID: 115
 * Category: COMBAT
 * Description: Automatically performs breach and windburst swaps
 *
 * Recovered from grim-client-5.0.jar (class a.hL).
 * Recovered surface: 5 field(s), 12 method(s), 8 native.
 * Member dump: 8 field(s), 29 method(s) (module_members.csv).
 */

package recovered.modules.combat;

public class MaceSwap extends xC {
    // ---- Settings ----
    private final bA allowedItems; // Allowed Items

    // ---- Runtime fields ----
    private bc J;
    private AC I;
    private NJ p;

    public MaceSwap() {
        super(eu.B(115, false, zO.c));
        this.allowedItems = new bA(this, "Allowed Items");
        this.J = new bc(this);
        this.I = new AC(this, false, false);
        this.p = new NJ(this);
    }

    // native EA: 0x46ef3a476390 (j2cc_a_hL_W_1)
    public native void W();

    @EventHandler
    // native EA: 0x46ef3a4770c0 (j2cc_a_hL_j_2)
    public native void j(Y4 var1);

    @EventHandler
    // native EA: 0x46ef3a483a50 (j2cc_a_hL_F_3)
    public native void F(JT var1);

    // native EA: 0x46ef3a48f920 (j2cc_a_hL_v_4)
    public native boolean v(Pg var1);

    // native EA: 0x46ef3a4979c0 (j2cc_a_hL_B_5)
    public bc B() {
    return this.J;
    }

    // native EA: 0x46ef3a497ac0 (j2cc_a_hL_z_6)
    public bA z() {
    return this.allowedItems;
    }

    // native EA: 0x46ef3a497bc0 (j2cc_a_hL_H_7)
    public AC H() {
    return this.I;
    }

    // native EA: 0x46ef3a497cc0 (j2cc_a_hL_O_8)
    public NJ O() {
    return this.p;
    }

    public static void o(boolean var0) {
        A = var0;
    }

    public static boolean N() {
        return A;
    }

    public static boolean M() {
        boolean var0 = N();
        return !var0;
    }

}
