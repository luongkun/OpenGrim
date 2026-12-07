/*
 * Module: Attribute Swap
 * ID: 139
 * Category: COMBAT
 * Description: Automatically performs item attribute swaps
 *
 * Recovered from grim-client-5.0.jar (class a.xs).
 * Recovered surface: 7 field(s), 5 method(s), 4 native.
 * Member dump: 12 field(s), 24 method(s) (module_members.csv).
 */

package recovered.modules.combat;

public class AttributeSwap extends xC {
    // ---- Settings ----
    private final bZ swapMode; // Swap Mode
    private final ri slot; // Slot
    private final ri item; // Item
    private final bN targetSlot; // Target Slot
    private final bJ returnDelay; // Return Delay

    // ---- Runtime fields ----
    bD<RV> I;
    NJ c;

    public AttributeSwap() {
        super(eu.B(139, false, zO.c));
        this.swapMode = new bZ(this, "Swap Mode");
        this.slot = new ri(this.swapMode, "Slot");
        this.item = new ri(this.swapMode, "Item");
        this.targetSlot = new bN(this, "Target Slot"); // options: 1.0, 1.0, 9.0, 1.0
        this.returnDelay = new bJ(this, "Return Delay"); // options: 10.0, 0.0, 1000.0, 50.0, 100.0
        this.c = new NJ(this);
    }

    // native EA: 0x46ef42bb46c0 (j2cc_a_xs_W_1)
    public native void W();

    @EventHandler
    // native EA: 0x46ef42bb4910 (j2cc_a_xs_O_2)
    public native void O(Y4 var1);

    @EventHandler
    // native EA: 0x46ef42bbacd0 (j2cc_a_xs_q_3)
    public native void q(JT var1);

    // native EA: 0x46ef42bbf720 (j2cc_a_xs_a_4)
    private native int a(Object[] var1);

}
