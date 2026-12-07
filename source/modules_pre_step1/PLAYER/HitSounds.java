/*
 * Module: Hit Sounds
 * ID: 63
 * Category: PLAYER
 * Description: Plays a sound after successful hits
 *
 * Recovered from a.u3 in grim-client-5.0.jar.
 * Native method addresses are the exact JNINativeMethod function pointers
 * recovered from native-core.dll (image base 0x46EF35AF0000).
 */

package recovered.modules.player;

/**
 * Hit Sounds
 *
 * <p>Plays a sound after successful hits</p>
 *
 * <p>Setting labels are stored in the encrypted native string table and are not
 * reproduced here. Every setting object and its type survive. Recovered
 * numeric bounds/defaults are listed per field; values that only exist in the
 * encrypted native table are noted rather than guessed. Names below are
 * structural and map 1:1 to the original fields listed in each comment.</p>
 */
public class HitSounds extends xC {

    /* ------------------------------------------------------------------
     * Settings
     * ------------------------------------------------------------------ */

    /** select setting (bZ: integer index). Original field {@code u}. */
    private final bZ mode1;

    /** option of a bZ select setting (ri). Original field {@code p}. */
    private final ri option1;

    /** option of a bZ select setting (ri). Original field {@code U}. */
    private final ri option2;

    /** option of a bZ select setting (ri). Original field {@code k}. */
    private final ri option3;

    /** option of a bZ select setting (ri). Original field {@code r}. */
    private final ri option4;

    /** option of a bZ select setting (ri). Original field {@code S}. */
    private final ri option5;

    /** option of a bZ select setting (ri). Original field {@code O}. */
    private final ri option6;

    /** option of a bZ select setting (ri). Original field {@code d}. */
    private final ri option7;

    /** select setting (bZ: integer index). Original field {@code J}. */
    private final bZ mode2;

    /** option of a bZ select setting (ri). Original field {@code R}. */
    private final ri option8;

    /** option of a bZ select setting (ri). Original field {@code o}. */
    private final ri option9;

    /** numeric slider (bN: Double). Original field {@code b}; recovered: j(0.0), B(100.0), N(1.0), F(50.0). */
    private final bN slider1;

    /** boolean toggle (AQ). Original field {@code s}; default true. */
    private final AQ toggle1;

    /** text field (bF: String). Original field {@code q}. */
    private final bF text1;

    public HitSounds() {
        super(eu.B(63, false, zO.z));
        this.mode1 = new bZ(this, null /* label: encrypted in native-core */);
        this.option1 = new ri(this.mode1, null /* label: encrypted in native-core */);
        this.option2 = new ri(this.mode1, null /* label: encrypted in native-core */);
        this.option3 = new ri(this.mode1, null /* label: encrypted in native-core */);
        this.option4 = new ri(this.mode1, null /* label: encrypted in native-core */);
        this.option5 = new ri(this.mode1, null /* label: encrypted in native-core */);
        this.option6 = new ri(this.mode1, null /* label: encrypted in native-core */);
        this.option7 = new ri(this.mode1, null /* label: encrypted in native-core */);
        this.mode2 = new bZ(this, null /* label: encrypted in native-core */).A(1);
        this.option8 = new ri(this.mode2, null /* label: encrypted in native-core */);
        this.option9 = new ri(this.mode2, null /* label: encrypted in native-core */);
        this.slider1 = new bN(this, null /* label: encrypted in native-core */)
                .j(0.0)
                .B(100.0)
                .N(1.0)
                .F(50.0);
        this.toggle1 = new AQ(this, null /* label: encrypted in native-core */)
                .A(true);
        this.text1 = new bF(this, null /* label: encrypted in native-core */);
    }

    @EventHandler(priority = Priority.LOWEST)
    // native-core: 0x46ef40b4d950
    public native void u(YI event);
}
