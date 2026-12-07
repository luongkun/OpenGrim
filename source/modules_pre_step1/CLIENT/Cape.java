/*
 * Grim Client 5.0 - recovered module source
 *
 * Module: Cape (id 73)
 * Category: CLIENT
 * Original class: a.uo
 * Description: Allows setting a custom player cape
 *
 * Recovered surface: 5 field(s), 9 method(s).
 * Native core: 8 native declaration(s); 8/8 annotated with exact native-core EAs.
 * Unrecovered bodies: 0.
 * Setting labels (and some string constants) came from the client's
 * encrypted constant pool; tables that could not be decrypted offline are
 * marked "encrypted option labels".
 */

package recovered.modules.client;

import java.util.List;

public class Cape extends xC {
    private static List<i0> S;
    private final bF keybindSetting;
    private final AQ modeSetting;
    private final bZ selectSetting;
    private final AQ modeSetting2;

    public Cape() {
        // Module descriptor and settings.
        super(eu.B("Cape", false, zO.r));
        this.keybindSetting = new bF(this, N9.N(/* encrypted option labels */));
        this.modeSetting = new AQ(this, N9.N(/* encrypted option labels */)).A(true);
        this.selectSetting = new bZ(this, N9.N(/* encrypted option labels */));
        this.modeSetting2 = new AQ(this, N9.N(/* encrypted option labels */)).A(true);

        // Runtime state and callbacks.
        for (i0 entry : S) {
            new ri(this.selectSetting, N9.N(entry.Sf()));
        }
    }

    // Native method: implemented in native-core.dll
    public native D7 Z();   // native-core EA 0x46ef4142a220

    // Native method: implemented in native-core.dll
    public native void W();   // native-core EA 0x46ef4142c020

    // Native method: implemented in native-core.dll
    private native String W(Object[] var1);   // native-core EA 0x46ef4142dab0

    // Native method: implemented in native-core.dll
    public native bF t();   // native-core EA 0x46ef414339b0

    // Native method: implemented in native-core.dll
    public native AQ M();   // native-core EA 0x46ef41433ab0

    // Native method: implemented in native-core.dll
    public native bZ K();   // native-core EA 0x46ef41433cb0

    // Native method: implemented in native-core.dll
    public native AQ h();   // native-core EA 0x46ef41433bb0

    // Native method: implemented in native-core.dll
    private native  Boolean lambda$new$0(long var1);   // native-core EA 0x46ef41433db0
}
