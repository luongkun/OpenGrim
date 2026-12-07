/*
 * Module: Blink
 * ID: 45
 * Category: MOVEMENT
 * Description: Temporarily stops sending movement packets
 *
 * Recovered from a.h7 in grim-client-5.0.jar.
 * Native method addresses are the exact JNINativeMethod function pointers
 * recovered from native-core.dll (image base 0x46EF35AF0000).
 */

package recovered.modules.movement;

import org.jspecify.annotations.Nullable;

/**
 * Blink
 *
 * <p>Temporarily stops sending movement packets</p>
 *
 * <p>Setting labels are stored in the encrypted native string table and are not
 * reproduced here. Every setting object and its type survive. Recovered
 * numeric bounds/defaults are listed per field; values that only exist in the
 * encrypted native table are noted rather than guessed. Names below are
 * structural and map 1:1 to the original fields listed in each comment.</p>
 */
public class Blink extends xC implements F5 {

    /* ------------------------------------------------------------------
     * Settings
     * ------------------------------------------------------------------ */

    /*boolean toggle (AQ). Original field {@code b}; default false. */
    private final AQ toggle1;

    /*boolean toggle (AQ). Original field {@code I}; default false. */
    private final AQ toggle2;

    /*numeric slider (bN: Double). Original field {@code v}; recovered: j(1.0), B(1000.0), N(1.0), F(17.0). */
    private final bN slider1;

    /*boolean toggle (AQ). Original field {@code U}; default false. */
    private final AQ toggle3;

    /*numeric slider (bN: Double). Original field {@code F}; recovered: j(1.0), B(1000.0), N(1.0), F(17.0). */
    private final bN slider2;

    /*keybind (bE: fS key). Original field {@code G}. */
    private final bE keybind1;

    /* ------------------------------------------------------------------
     * Recovered state
     * ------------------------------------------------------------------ */

    /** Original field {@code l}. */
    private final PW state1;

    /** Original field {@code O}. */
    private mz state2;

    /** Original field {@code k}. */
    private nI state3;

    /** Original field {@code Z}. */
    private mz state4;

    /** Original field {@code V}. */
    private W5 state5;

    /** Original field {@code A}. */
    private float state6;

    /** Original field {@code N}. */
    private boolean state7;

    public Blink() {
        super(eu.B(45, false, zO.P).A(false));
        this.toggle1 = new AQ(this, null /* label: encrypted in native-core */)
                .A(false);
        this.toggle2 = new AQ(this, null /* label: encrypted in native-core */)
                .A(false);
        this.slider1 = new bN(this, null /* label: encrypted in native-core */)
                .j(1.0)
                .B(1000.0)
                .N(1.0)
                .F(17.0);
        this.toggle3 = new AQ(this, null /* label: encrypted in native-core */)
                .A(false);
        this.slider2 = new bN(this, null /* label: encrypted in native-core */)
                .j(1.0)
                .B(1000.0)
                .N(1.0)
                .F(17.0);
        this.keybind1 = new bE(this, null /* label: encrypted in native-core */);

        // Conditional visibility/listener bindings recovered from the original constructor:
        //   this.slider1 listener bound to this.toggle2::f
        //   this.slider2 listener bound to this.toggle3::f

        // Remaining initialisation used encrypted native callsites and is omitted:
        //   this.state1 (PW)
        //   this.state2 (mz)
        //   this.state4 (mz)
        //   this.state5 (W5)
    }

    // native-core: 0x46ef3984fc60
    public native void R();

    // native-core: 0x46ef3985c520
    public native void W();

    @EventHandler
    // native-core: 0x46ef39860f40
    public native void M(Yr event);

    @EventHandler
    // native-core: 0x46ef39862ee0
    public native void I(Yo event);

    // native-core: 0x46ef398703d0
    private native void k(long value);

    @EventHandler
    // native-core: 0x46ef39890250
    public native void H(Y5 event);

    @Nullable
    // native-core: 0x46ef398b48f0
    public native oD f(cC value);

    public void x(cC x, J b, Dw c) {
        Blink h72;
        long l;
        long l2;
        block7: {
            block8: {
                l2 = a ^ 0x47AAD0937AD8L;
                l = l2 ^ 0x551168E70965L;
                CallSite callSite = Blink.b("\u00df", (long)-5047378397717027372L, (long)l2);
                try {
                    try {
                        h72 = this;
                        if (callSite != null) break block7;
                        if (Blink.b("\u00a4", (Object)((Object)h72), (long)-5050286001071424838L, (long)l2) != false) break block8;
                    }
                    catch (Pl pl) {
                        throw Blink.b("\u00df", (Object)((Object)pl), (long)-5049710698000523860L, (long)l2);
                    }
                    return;
                }
                catch (Pl pl) {
                    throw Blink.b("\u00df", (Object)((Object)pl), (long)-5049710698000523860L, (long)l2);
                }
            }
            h72 = this;
        }
        try {
            if (h72.V == null) {
                return;
            }
        }
        catch (Pl pl) {
            throw Blink.b("\u00df", (Object)((Object)pl), (long)-5049710698000523860L, (long)l2);
        }
        Blink.b("\u00a4", (Object)dw, () -> {
            l = a ^ l;
            Blink.b("\u00a4", (Object)this.state1, (float)Blink.b("\u00a4", (Object)j, (long)8338078510924554657L, (long)l), (Object)Blink.b("\u00a4", (Object)Blink.b("M", (long)8335196918113901485L, (long)l), (long)8336808127537366212L, (long)l), (long)8336215171719414210L, (long)l);
        }, (long)-5046406568689438366L, (long)l2);
    }

    // native-core: 0x46ef398b63d0
    private native void V(Object[] args);

    // native-core: 0x46ef398bd6f0
    private native boolean c(long x, YW b);

    // native-core: 0x46ef398c62c0
    private native void S(Object[] args);

    // native-core: 0x46ef398c9ab0
    private native void s(Object[] args);
}