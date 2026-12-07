/*
 * Module: No Slow
 * ID: 39
 * Category: MOVEMENT
 * Description: Reduces slowdown while using items
 *
 * Recovered from a.uM in grim-client-5.0.jar.
 * Native method addresses are the exact JNINativeMethod function pointers
 * recovered from native-core.dll (image base 0x46EF35AF0000).
 */

package recovered.modules.movement;

/**
 * No Slow
 *
 * <p>Reduces slowdown while using items</p>
 *
 * <p>Setting labels are stored in the encrypted native string table and are not
 * reproduced here. Every setting object and its type survive. Recovered
 * numeric bounds/defaults are listed per field; values that only exist in the
 * encrypted native table are noted rather than guessed. Names below are
 * structural and map 1:1 to the original fields listed in each comment.</p>
 */
public class NoSlow extends xC {

    /* ------------------------------------------------------------------
     * Settings
     * ------------------------------------------------------------------ */

    /** select setting (bZ: integer index). Original field {@code o}. */
    private final bZ mode1;

    /** option of a bZ select setting (ri). Original field {@code s}. */
    private final ri option1;

    /** option of a bZ select setting (ri). Original field {@code b}. */
    private final ri option2;

    /** option of a bZ select setting (ri). Original field {@code U}. */
    private final ri option3;

    /** option of a bZ select setting (ri). Original field {@code q}. */
    private final ri option4;

    /** option of a bZ select setting (ri). Original field {@code N}. */
    private final ri option5;

    /** option of a bZ select setting (ri). Original field {@code R}. */
    private final ri option6;

    /** boolean toggle (AQ). Original field {@code z}; default true. */
    private final AQ toggle1;

    /** multi-select group (bu: list of rR). Original field {@code w}. */
    private final bu group1;

    /** option of a bu multi-select group (rR). Original field {@code X}. */
    private final rR groupOption1;

    /** option of a bu multi-select group (rR). Original field {@code n}. */
    private final rR groupOption2;

    /** option of a bu multi-select group (rR). Original field {@code d}. */
    private final rR groupOption3;

    /** multi-select group (bu: list of rR). Original field {@code f}. */
    private final bu group2;

    /** option of a bu multi-select group (rR). Original field {@code D}. */
    private final rR groupOption4;

    /** option of a bu multi-select group (rR). Original field {@code r}. */
    private final rR groupOption5;

    /** option of a bu multi-select group (rR). Original field {@code M}. */
    private final rR groupOption6;

    /** option of a bu multi-select group (rR). Original field {@code l}. */
    private final rR groupOption7;

    /** option of a bu multi-select group (rR). Original field {@code k}. */
    private final rR groupOption8;

    /** multi-select group (bu: list of rR). Original field {@code E}. */
    private final bu group3;

    /** option of a bu multi-select group (rR). Original field {@code u}. */
    private final rR groupOption9;

    /** option of a bu multi-select group (rR). Original field {@code G}. */
    private final rR groupOption10;

    public NoSlow() {
        super(eu.B(39, false, zO.P));
        this.mode1 = new bZ(this, null /* label: encrypted in native-core */);
        this.option1 = new ri(this.mode1, null /* label: encrypted in native-core */);
        this.option2 = new ri(this.mode1, null /* label: encrypted in native-core */);
        this.option3 = new ri(this.mode1, null /* label: encrypted in native-core */);
        this.option4 = new ri(this.mode1, null /* label: encrypted in native-core */);
        this.option5 = new ri(this.mode1, null /* label: encrypted in native-core */);
        this.option6 = new ri(this.mode1, null /* label: encrypted in native-core */);
        this.toggle1 = new AQ(this, null /* label: encrypted in native-core */)
                .A(true);
        this.group1 = new bu(this, null /* label: encrypted in native-core */);
        this.groupOption1 = new rR(this.group1, null /* label: encrypted in native-core */);
        this.groupOption2 = new rR(this.group1, null /* label: encrypted in native-core */);
        this.groupOption3 = new rR(this.group1, null /* label: encrypted in native-core */);
        this.group2 = new bu(this, null /* label: encrypted in native-core */);
        this.groupOption4 = new rR(this.group2, null /* label: encrypted in native-core */);
        this.groupOption5 = new rR(this.group2, null /* label: encrypted in native-core */);
        this.groupOption6 = new rR(this.group2, null /* label: encrypted in native-core */);
        this.groupOption7 = new rR(this.group2, null /* label: encrypted in native-core */);
        this.groupOption8 = new rR(this.group2, null /* label: encrypted in native-core */);
        this.group3 = new bu(this, null /* label: encrypted in native-core */);
        this.groupOption9 = new rR(this.group3, null /* label: encrypted in native-core */);
        this.groupOption10 = new rR(this.group3, null /* label: encrypted in native-core */);
    }

    @EventHandler
    // native-core: 0x46ef412f1430
    public native void E(YE event);

    @EventHandler
    // native-core: 0x46ef4134e490
    public native void T(Yh event);

    // native-core: 0x46ef41361b50
    public native boolean S();

    // native-core: 0x46ef413a3180
    public native bZ e();

    // native-core: 0x46ef413a3280
    public native ri Y();

    // native-core: 0x46ef413a3380
    public native ri f();

    // native-core: 0x46ef413a3480
    public native ri o();

    // native-core: 0x46ef413a3580
    public native ri u();

    // native-core: 0x46ef413a3680
    public native ri P();

    // native-core: 0x46ef413a3780
    public native ri q();

    // native-core: 0x46ef413a3880
    public native AQ N();

    // native-core: 0x46ef413a3980
    public native bu y();

    // native-core: 0x46ef413a3a80
    public native rR U();

    // native-core: 0x46ef413a3b80
    public native rR q();

    // native-core: 0x46ef413a3c80
    public native rR d();

    // native-core: 0x46ef413a3d80
    public native bu X();

    // native-core: 0x46ef413a3e80
    public native rR R();

    // native-core: 0x46ef413a3f80
    public native rR G();

    // native-core: 0x46ef413a4080
    public native rR r();

    // native-core: 0x46ef413a4180
    public native rR w();

    // native-core: 0x46ef413a4280
    public native rR s();

    // native-core: 0x46ef413a4380
    public native bu v();

    // native-core: 0x46ef413a4480
    public native rR D();

    // native-core: 0x46ef413a4580
    public native rR L();
}
