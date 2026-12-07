/*
 * Module: Anti Invisible
 * ID: 54
 * Category: PLAYER
 * Description: Makes invisible entities visible
 *
 * Recovered from a.uH in grim-client-5.0.jar.
 * Native method addresses are the exact JNINativeMethod function pointers
 * recovered from native-core.dll (image base 0x46EF35AF0000).
 */

package recovered.modules.player;

import java.util.Set;

/**
 * Anti Invisible
 *
 * <p>Makes invisible entities visible</p>
 *
 * <p>Setting labels are stored in the encrypted native string table and are not
 * reproduced here. Every setting object and its type survive. Recovered
 * numeric bounds/defaults are listed per field; values that only exist in the
 * encrypted native table are noted rather than guessed. Names below are
 * structural and map 1:1 to the original fields listed in each comment.</p>
 */
public class AntiInvisible extends xC {

    /* ------------------------------------------------------------------
     * Settings
     * ------------------------------------------------------------------ */

    /** numeric slider (bN: Double). Original field {@code f}; recovered: N(1.0), j(0.0), B(100.0), F(50.0). */
    private final bN visibilityPercent;

    /* ------------------------------------------------------------------
     * Recovered state
     * ------------------------------------------------------------------ */

    /** Original field {@code G}. */
    private final AB component1;

    /** Original field {@code E}. */
    private Set<SI> state1;

    /** Original field {@code q}. */
    private Set<SI> state2;

    public AntiInvisible() {
        super(eu.B(54, false, zO.z));
        this.component1 = new AB(this);
        this.visibilityPercent = new bN(this, null /* label: encrypted in native-core */)
                .N(1.0)
                .j(0.0)
                .B(100.0)
                .F(50.0)
                .P("%");

        // Remaining initialisation used encrypted native callsites and is omitted:
        //   this.state1 (Set<SI>)
        //   this.state2 (Set<SI>)
    }

    public void W() {
        super.W();
        this.state1.clear();
        this.state2.clear();
    }

    @EventHandler
    public void v(Y5 event) {
        // Body not recovered.
    }

    public boolean l(SI event) {
        // Body not recovered.
    }

    public float x() {
        return this.visibilityPercent.O() / 100.0F;
    }

    public AB U() {
        return this.component1;
    }

    public bN X() {
        return this.visibilityPercent;
    }
}
