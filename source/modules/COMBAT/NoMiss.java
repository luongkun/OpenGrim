/*
 * Module: No Miss
 * ID: 17
 * Category: COMBAT
 * Description: Cancels attacks that would miss
 *
 * Recovered from grim-client-5.0.jar (class a.hZ).
 * Recovered surface: 2 field(s), 2 method(s), 1 native.
 * Member dump: 5 field(s), 19 method(s) (module_members.csv).
 */

package recovered.modules.combat;

public class NoMiss extends xC {
    // ---- Settings ----
    private final AQ ignoreFriends; // Ignore Friends

    // ---- Runtime fields ----
    private AL k;

    public NoMiss() {
        super(eu.B(17, false, zO.c));
        this.ignoreFriends = new AQ(this, "Ignore Friends");
        this.k = new AL(this);
    }

    @EventHandler
    // native EA: 0x46ef3b11d5c0 (j2cc_a_hZ_h_1)
    public native void h(Yb var1);

}
