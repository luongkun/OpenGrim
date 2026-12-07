/*
 * Module: Trident Boost
 * ID: 40
 * Category: MOVEMENT
 * Description: Allows trident boosting without water or rain
 *
 * Recovered from a.ug in grim-client-5.0.jar.
 * Native method addresses are the exact JNINativeMethod function pointers
 * recovered from native-core.dll (image base 0x46EF35AF0000).
 */

package recovered.modules.movement;

/**
 * Trident Boost
 *
 * <p>Allows trident boosting without water or rain</p>
 *
 * <p>Setting labels are stored in the encrypted native string table and are not
 * reproduced here. Every setting object and its type survive. Recovered
 * numeric bounds/defaults are listed per field; values that only exist in the
 * encrypted native table are noted rather than guessed. Names below are
 * structural and map 1:1 to the original fields listed in each comment.</p>
 */
public class TridentBoost extends xC {

    /* ------------------------------------------------------------------
     * Settings
     * ------------------------------------------------------------------ */

    /** numeric slider (bN: Double). Original field {@code E}; recovered: j(0.0), B(20.0), N(1.0), F(10.0). */
    private final bN speedSlider;

    /** boolean toggle (AQ). Original field {@code s}; default false. */
    private final AQ toggle1;

    public TridentBoost() {
        super(eu.B(40, false, zO.P));
        this.speedSlider = new bN(this, null /* label: encrypted in native-core */)
                .j(0.0)
                .B(20.0)
                .N(1.0)
                .F(10.0);
        this.toggle1 = new AQ(this, null /* label: encrypted in native-core */)
                .A(false);
    }

    @EventHandler
    // native-core: 0x46ef40ff7f40
    public native void m(YK event);

    // native-core: 0x46ef41020a10
    public native bN A();

    // native-core: 0x46ef41020b10
    public native AQ c();
}
