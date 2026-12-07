/*
 * Module: Custom Camera Distance
 * ID: 74
 * Category: PLAYER
 * Description: Changes the camera distance from player
 *
 * Recovered from a.uI in grim-client-5.0.jar.
 * Native method addresses are the exact JNINativeMethod function pointers
 * recovered from native-core.dll (image base 0x46EF35AF0000).
 */

package recovered.modules.player;

/**
 * Custom Camera Distance
 *
 * <p>Changes the camera distance from player</p>
 *
 * <p>Setting labels are stored in the encrypted native string table and are not
 * reproduced here. Every setting object and its type survive. Recovered
 * numeric bounds/defaults are listed per field; values that only exist in the
 * encrypted native table are noted rather than guessed. Names below are
 * structural and map 1:1 to the original fields listed in each comment.</p>
 */
public class CustomCameraDistance extends xC {

    /* ------------------------------------------------------------------
     * Settings
     * ------------------------------------------------------------------ */

    /** numeric slider (bN: Double). Original field {@code A}; recovered: N(1.0), j(4.0), B(100.0), F(4.0). */
    private final bN distanceSlider;

    /** boolean toggle (AQ). Original field {@code p}; default false. */
    private final AQ smoothToggle;

    public CustomCameraDistance() {
        super(eu.B(74, false, zO.z));
        this.distanceSlider = new bN(this, null /* label: encrypted in native-core */)
                .N(1.0)
                .j(4.0)
                .B(100.0)
                .F(4.0);
        this.smoothToggle = new AQ(this, null /* label: encrypted in native-core */)
                .A(false);
    }

    public bN F() {
        return this.distanceSlider;
    }

    public AQ u() {
        return this.smoothToggle;
    }
}
