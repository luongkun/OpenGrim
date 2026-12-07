/*
 * Module: Fast Accel
 * ID: 181
 * Category: MOVEMENT
 * Description: Speeds up acceleration while moving on the ground
 *
 * Recovered from a.hO in grim-client-5.0.jar.
 * Native method addresses are the exact JNINativeMethod function pointers
 * recovered from native-core.dll (image base 0x46EF35AF0000).
 */

package recovered.modules.movement;

/**
 * Fast Accel
 *
 * <p>Speeds up acceleration while moving on the ground</p>
 *
 * <p>Setting labels are stored in the encrypted native string table and are not
 * reproduced here. Every setting object and its type survive. Recovered
 * numeric bounds/defaults are listed per field; values that only exist in the
 * encrypted native table are noted rather than guessed. Names below are
 * structural and map 1:1 to the original fields listed in each comment.</p>
 */
public class FastAccel extends xC {

    /* ------------------------------------------------------------------
     * Settings
     * ------------------------------------------------------------------ */

    /** numeric slider (bN: Double). Original field {@code G}; recovered: j(0.0), B(100.0), N(1.0), F(100.0). */
    private final bN accelSlider;

    /** boolean toggle (AQ). Original field {@code h}. */
    private final AQ toggle1;

    /** boolean toggle (AQ). Original field {@code X}. */
    private final AQ toggle2;

    public FastAccel() {
        super(eu.B(181, false, zO.P));
        this.accelSlider = new bN(this, null /* label: encrypted in native-core */)
                .j(0.0)
                .B(100.0)
                .N(1.0)
                .F(100.0);
        this.toggle1 = new AQ(this, null /* label: encrypted in native-core */);
        this.toggle2 = new AQ(this, null /* label: encrypted in native-core */);
    }

    @EventHandler(priority = Priority.LOWEST)
    public void i(YN event) {
        // Body not recovered.
    }

    static double r(Object[] args) {
        float x = (Float) args[0];
        float speed = (Float) args[2];
        float factor = (Float) args[3];
        boolean boost = (Boolean) args[4];

        float length = (float) Math.sqrt(x * x + speed * speed);
        float scale = factor / Math.max(1.0F, length);
        float scaledX = x * scale;
        float scaledZ = speed * scale;

        double base = Math.sqrt(scaledX * scaledX + scaledZ * scaledZ);
        double result = base;
        // Loop bound is an encrypted native integer; the recovered body uses
        // the original 0.546 damping and 0.2 boost constants.
        int iterations = /* native loop bound */ 1;
        for (int i = 0; i < iterations; i++) {
            result = result * 0.546 + base;
        }
        return boost ? result + 0.2 : result;
    }

    static mz z(Object[] args) {
        // Body not recovered.
    }
}
