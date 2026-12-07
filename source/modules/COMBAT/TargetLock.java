/*
 * Module: Target Lock
 * ID: 136
 * Category: COMBAT
 * Description: Locks combat features onto one target
 *
 * Recovered from grim-client-5.0.jar (class a.hD).
 * Recovered surface: 4 field(s), 4 method(s), 3 native.
 * Member dump: 8 field(s), 22 method(s) (module_members.csv).
 */

package recovered.modules.combat;

public class TargetLock extends xC {
    // ---- Settings ----
    private final bE lockKeybind; // Lock Keybind
    private final bN selectRange; // Select Range
    private final AQ selectThroughWalls; // Select Through Walls

    // ---- Runtime fields ----
    private CEs I;

    public TargetLock() {
        super(eu.B(136, false, zO.c));
        this.lockKeybind = new bE(this, "Lock Keybind");
        this.selectRange = new bN(this, "Select Range"); // options: 0.1, 3.0, 10.0, 5.0
        this.selectThroughWalls = new AQ(this, "Select Through Walls");
    }

    @EventHandler
    // native EA: 0x46ef39d0a550 (j2cc_a_hD_k_1)
    public native void k(Yh var1);

    // native EA: 0x46ef39da3c20 (j2cc_a_hD_i_2)
    public native boolean i(SI var1);

    // native EA: 0x46ef39da6190 (j2cc_a_hD_z_3)
    public CEs z() {
    return this.I;
    }

}
