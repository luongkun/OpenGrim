/*
 * Module: Custom FOV
 * ID: 53
 * Category: PLAYER
 * Description: Allows setting a custom field of view
 *
 * Recovered from a.uU in grim-client-5.0.jar.
 * Native method addresses are the exact JNINativeMethod function pointers
 * recovered from native-core.dll (image base 0x46EF35AF0000).
 */

package recovered.modules.player;

/**
 * Custom FOV
 *
 * <p>Allows setting a custom field of view</p>
 *
 * <p>Setting labels are stored in the encrypted native string table and are not
 * reproduced here. Every setting object and its type survive. Recovered
 * numeric bounds/defaults are listed per field; values that only exist in the
 * encrypted native table are noted rather than guessed. Names below are
 * structural and map 1:1 to the original fields listed in each comment.</p>
 */
public class CustomFOV extends xC {

    /* ------------------------------------------------------------------
     * Settings
     * ------------------------------------------------------------------ */

    /** numeric slider (bN: Double). Original field {@code z}; recovered: j(1.0), B(150.0), N(30.0), F(90.0). */
    private final bN fovSlider;

    /* ------------------------------------------------------------------
     * Recovered state
     * ------------------------------------------------------------------ */

    /** Original field {@code u}. */
    private int defaultFov;

    public CustomFOV() {
        super(eu.B(53, false, zO.z));
        this.fovSlider = new bN(this, null /* label: encrypted in native-core */)
                .j(1.0)
                .B(150.0)
                .N(30.0)
                .F(90.0);

        // Remaining initialisation used encrypted native callsites and is omitted:
        //   this.defaultFov (int)
    }

    // native-core: 0x46ef4195a790
    public native void R();

    // native-core: 0x46ef4195e750
    public native void W();

    // native-core: 0x46ef41960e50
    public native bN r();

    // native-core: 0x46ef41960f50
    public native int M();
}
