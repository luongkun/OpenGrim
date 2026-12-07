/*
 * Module: Totem Hit
 * ID: 171
 * Category: COMBAT
 * Description: Switches to given slot after hitting with totem
 *
 * Recovered from grim-client-5.0.jar (class a.hU).
 * Recovered surface: 3 field(s), 4 method(s), 3 native.
 * Member dump: 6 field(s), 22 method(s) (module_members.csv).
 */

package recovered.modules.combat;

public class TotemHit extends xC {
    // ---- Settings ----
    private final bA totemItem; // Totem Item
    private final bN targetSlot; // Target Slot

    // ---- Runtime fields ----
    NJ l;

    public TotemHit() {
        super(eu.B(171, false, zO.c));
        this.totemItem = new bA(this, "Totem Item");
        this.targetSlot = new bN(this, "Target Slot"); // options: 1.0, 1.0, 9.0, 1.0
        this.l = new NJ(this);
    }

    // native EA: 0x46ef3ac7bf80 (j2cc_a_hU_W_1)
    public native void W();

    @EventHandler
    // native EA: 0x46ef3ac7c1d0 (j2cc_a_hU_o_2)
    public native void o(Y4 var1);

    @EventHandler
    // native EA: 0x46ef3ac86e40 (j2cc_a_hU_R_3)
    public native void R(JT var1);

}
