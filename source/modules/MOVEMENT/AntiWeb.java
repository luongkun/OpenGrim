/*
 * Module: Anti Web
 * ID: 42
 * Category: MOVEMENT
 * Description: Allows faster movement through webs
 *
 * Recovered from a.hp in grim-client-5.0.jar.
 * Native method addresses are the exact JNINativeMethod function pointers
 * recovered from native-core.dll (image base 0x46EF35AF0000).
 */

package recovered.modules.movement;

/**
 * Anti Web
 *
 * <p>Allows faster movement through webs</p>
 *
 * <p>Setting labels are stored in the encrypted native string table and are not
 * reproduced here. Every setting object and its type survive. Recovered
 * numeric bounds/defaults are listed per field; values that only exist in the
 * encrypted native table are noted rather than guessed. Names below are
 * structural and map 1:1 to the original fields listed in each comment.</p>
 */
public class AntiWeb extends xC {

    /* ------------------------------------------------------------------
     * Settings
     * ------------------------------------------------------------------ */

    /*select setting (bZ: integer index). Original field {@code F}. */
    private final bZ mode1;

    /*option of a bZ select setting (ri). Original field {@code M}. */
    private final ri option1;

    /*option of a bZ select setting (ri). Original field {@code s}. */
    private final ri option2;

    /*option of a bZ select setting (ri). Original field {@code I}. */
    private final ri option3;

    /*numeric slider (bN: Double). Original field {@code w}; recovered: j(0.01), B(2.0), N(0.1), F(0.64). */
    private final bN speedSlider;

    /*numeric slider (bN: Double). Original field {@code r}; recovered: j(0.01), B(2.0), N(0.1), F(0.64). */
    private final bN rangeSlider;

    public AntiWeb() {
        super(eu.B(42, false, zO.P));
        this.mode1 = new bZ(this, null /* label: encrypted in native-core */);
        this.option1 = new ri(this.mode1, null /* label: encrypted in native-core */);
        this.option2 = new ri(this.mode1, null /* label: encrypted in native-core */);
        this.option3 = new ri(this.mode1, null /* label: encrypted in native-core */);
        this.speedSlider = new bN(this, null /* label: encrypted in native-core */)
                .j(0.01)
                .B(2.0)
                .N(0.1)
                .F(0.64);
        this.rangeSlider = new bN(this, null /* label: encrypted in native-core */)
                .j(0.01)
                .B(2.0)
                .N(0.1)
                .F(0.64);
    }

    @EventHandler
    // native-core: 0x46ef3a6fff20
    public native void t(Y5 event);

    @EventHandler
    public void S(Yq event) {
        block11: {
            CallSite callSite;
            long l;
            block10: {
                l = a ^ 0x4CFB99F012D1L;
                CallSite callSite2 = AntiWeb.b("\u00fb", (long)2518928316944202571L, (long)l);
                try {
                    if (AntiWeb.b("\u00e1", (Object)((Object)this), (long)2517890566627873273L, (long)l) == false) {
                        return;
                    }
                }
                catch (Pl pl) {
                    throw AntiWeb.b("\u00fb", (Object)((Object)pl), (long)2518207680950500651L, (long)l);
                }
                CallSite callSite3 = AntiWeb.b("\u00e1", (Object)yq, (long)2519277868956945159L, (long)l);
                try {
                    try {
                        callSite = AntiWeb.b("\u00e1", (Object)callSite3, (Object)AntiWeb.b("z", (long)2518550176058890417L, (long)l), (long)2518293683871902846L, (long)l);
                        if (callSite2 != null) break block10;
                        if (callSite == false) break block11;
                    }
                    catch (Pl pl) {
                        throw AntiWeb.b("\u00fb", (Object)((Object)pl), (long)2518207680950500651L, (long)l);
                    }
                    callSite = AntiWeb.b("\u00e1", (Object)this.mode1, (int)2, (long)2517941144487690745L, (long)l);
                }
                catch (Pl pl) {
                    throw AntiWeb.b("\u00fb", (Object)((Object)pl), (long)2518207680950500651L, (long)l);
                }
            }
            try {
                if (callSite != false) {
                    AntiWeb.b("\u00e1", (Object)yq, (Object)AntiWeb.b("\u00e1", (Object)AntiWeb.b("\u00e1", (Object)AntiWeb.b("\u00fb", (long)2518771494454228395L, (long)l), (long)2518052018060694813L, (long)l), (Object)AntiWeb.b("z", (long)2515353302667896062L, (long)l), (long)2519538703576142003L, (long)l), (long)2519032920823174643L, (long)l);
                }
            }
            catch (Pl pl) {
                throw AntiWeb.b("\u00fb", (Object)((Object)pl), (long)2518207680950500651L, (long)l);
            }
        }
    }

    // native-core: 0x46ef3a71edb0
    public native bZ O();

    // native-core: 0x46ef3a71eeb0
    public native ri f();

    // native-core: 0x46ef3a71efb0
    public native ri Z();

    // native-core: 0x46ef3a71f0b0
    public native ri A();

    // native-core: 0x46ef3a71f1b0
    public native bN e();

    // native-core: 0x46ef3a71f2b0
    public native bN p();
}