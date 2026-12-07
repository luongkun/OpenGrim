/*
 * Module: Auto Double Hand
 * ID: 30
 * Category: COMBAT
 * Description: Automatically performs double hand
 *
 * Recovered from grim-client-5.0.jar (class a.hW).
 * Recovered surface: 12 field(s), 9 method(s), 8 native.
 * Member dump: 19 field(s), 36 method(s) (module_members.csv).
 */

package recovered.modules.combat;

public class AutoDoubleHand extends xC {
    // ---- Settings ----
    private final bA totemItem; // Totem Item
    private final bN threatDistance; // Threat Distance
    private final bu reactOn; // React On
    private final rR afterPop; // After Pop
    private final rR crystals; // Crystals
    private final rR anchors; // Anchors
    private final rR swordPop; // Sword Pop
    private final rR pearls; // Pearls
    private final AQ checkPlayersLook; // Check Players Look
    private final AQ totemOnInventory; // Totem On Inventory
    private final bN totemSlot; // Totem Slot

    // ---- Runtime fields ----
    private boolean G;

    public AutoDoubleHand() {
        super(eu.B(30, false, zO.c));
        this.totemItem = new bA(this, "Totem Item");
        this.threatDistance = new bN(this, "Threat Distance"); // options: 0.1, 2.0, 10.0, 5.0
        this.reactOn = new bu(this, "React On");
        this.afterPop = new rR(this.reactOn, "After Pop");
        this.crystals = new rR(this.reactOn, "Crystals");
        this.anchors = new rR(this.reactOn, "Anchors");
        this.swordPop = new rR(this.reactOn, "Sword Pop");
        this.pearls = new rR(this.reactOn, "Pearls");
        this.checkPlayersLook = new AQ(this, "Check Players Look");
        this.totemOnInventory = new AQ(this, "Totem On Inventory");
        this.totemSlot = new bN(this, "Totem Slot"); // options: 1.0, 1.0, 9.0, 1.0
    }

    @EventHandler
    // native EA: 0x46ef3ae46370 (j2cc_a_hW_Z_1)
    public native void Z(Y5 var1);

    // native EA: 0x46ef3ae66250 (j2cc_a_hW_t_2)
    private native CNH t(Object[] var1);

    @EventHandler
    // native EA: 0x46ef3ae683b0 (j2cc_a_hW_Q_3)
    public native void Q(Yo var1);

    // native EA: 0x46ef3ae71f10 (j2cc_a_hW_u_4)
    private native void u(Object[] var1);

    // native EA: 0x46ef3ae7ee30 (j2cc_a_hW_r_5)
    private native void r(Object[] var1);

    // native EA: 0x46ef3ae85920 (j2cc_a_hW_y_6)
    private native void y(Object[] var1);

    // native EA: 0x46ef3ae8f460 (j2cc_a_hW_Q_7)
    private native void Q(Object[] var1);

    // native EA: 0x46ef3ae930e0 (j2cc_a_hW_I_8)
    private native boolean I(Object[] var1);

}
