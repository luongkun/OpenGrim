/*
 * Module: Target Margin
 * ID: 6
 * Category: COMBAT
 * Description: Invisible extension of entity hitboxes
 *
 * Recovered from grim-client-5.0.jar (class a.hq).
 * Recovered surface: 7 field(s), 4 method(s), 1 native.
 * Member dump: 11 field(s), 22 method(s) (module_members.csv).
 */

package recovered.modules.combat;

public class TargetMargin extends xC {
    // ---- Settings ----
    private final bJ size; // Size
    private final AQ ignoreFriends; // Ignore Friends
    private final AQ disableIfHoldingCobweb; // Disable If Holding Cobweb
    private final AQ onlyForSlots; // Only For Slots
    private final b0 slots; // Slots
    private final AQ disableIfInCobweb; // Disable If In Cobweb

    // ---- Runtime fields ----
    private float u;

    public TargetMargin() {
        super(eu.B(6, false, zO.c));
        this.size = new bJ(this, "Size"); // options: 0.01, 0.0, 2.0, 0.0, 0.0, 330
        this.ignoreFriends = new AQ(this, "Ignore Friends");
        this.disableIfHoldingCobweb = new AQ(this, "Disable If Holding Cobweb");
        this.onlyForSlots = new AQ(this, "Only For Slots");
        this.slots = new b0(this, "Slots");
        this.disableIfInCobweb = new AQ(this, "Disable If In Cobweb");
    }

    @EventHandler
    // native EA: 0x46ef3a7d8c40 (j2cc_a_hq_p_1)
    public native void p(JL var1);

    @EventHandler
    public void Y(JB var1) {
        try {
            if (!obfuscatedCall("Ý", this, 918543129176489939L, 0xa6c33a50cb6L)) {
                return;
            }
        } catch (Pl var5) {
            throw obfuscatedCall("n", var5, 918422374547891005L, 0xa6c33a50cb6L);
        }

        SI var4 = obfuscatedCall("Ý", var1, 917878594458492467L, 0xa6c33a50cb6L);
        obfuscatedCall("Ý", var1, obfuscatedCall("Ý", this, var4, 918340202684058506L, 0xa6c33a50cb6L), 917990730037727673L, 0xa6c33a50cb6L);
    }

    public float d(SI param1) {
        // Body not recovered.
    }

}
