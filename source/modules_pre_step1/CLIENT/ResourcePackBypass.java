/*
 * Grim Client 5.0 - recovered module source
 *
 * Module: Resource Pack Bypass (id 78)
 * Category: CLIENT
 * Original class: a.xm
 * Description: Bypasses mandatory server resource packs
 *
 * Recovered surface: 4 field(s), 15 method(s).
 * Native core: 13 native declaration(s); 13/13 annotated with exact native-core EAs.
 * Unrecovered bodies: 1.
 * Setting labels (and some string constants) came from the client's
 * encrypted constant pool; tables that could not be decrypted offline are
 * marked "encrypted option labels".
 */

package recovered.modules.client;

public class ResourcePackBypass extends xC {
    private final bZ selectSetting;
    private final ri modeEntry;
    private final ri modeEntry2;
    private final bF keybindSetting;

    public ResourcePackBypass() {
        // Module descriptor and settings.
        super(eu.B("Resource Pack Bypass", true, zO.r));
        this.selectSetting = new bZ(this, N9.N(/* encrypted option labels */));
        this.modeEntry = new ri(this.selectSetting, N9.N(/* encrypted option labels */));
        this.modeEntry2 = new ri(this.selectSetting, N9.N(/* encrypted option labels */));
        this.keybindSetting = new bF(this, N9.N(/* encrypted option labels */));

    }

    // Native method: implemented in native-core.dll
    public native void W();   // native-core EA 0x46ef4296b3b0

    @EventHandler
    public void m(Yo param1) {
        // Body not recovered from the recovered class file.
        throw new UnsupportedOperationException("not recovered");
    }

    // Native method: implemented in native-core.dll
    private native void F(Object[] var1);   // native-core EA 0x46ef4296be60

    // Native method: implemented in native-core.dll
    private native boolean l(Object[] var1);   // native-core EA 0x46ef429711f0

    // Native method: implemented in native-core.dll
    private native boolean P(Object[] var1);   // native-core EA 0x46ef42974900

    // Native method: implemented in native-core.dll
    private native boolean x(Object[] var1);   // native-core EA 0x46ef4297a160

    // Native method: implemented in native-core.dll
    private native String k(Object[] var1);   // native-core EA 0x46ef429828b0

    // Native method: implemented in native-core.dll
    private native String s(Object[] var1);   // native-core EA 0x46ef42985a70

    // Native method: implemented in native-core.dll
    private native boolean H(Object[] var1);   // native-core EA 0x46ef4298a1a0

    // Native method: implemented in native-core.dll
    private native boolean Q(Object[] var1);   // native-core EA 0x46ef42990490

    // Native method: implemented in native-core.dll
    public native bZ D();   // native-core EA 0x46ef42996670

    // Native method: implemented in native-core.dll
    public native ri u();   // native-core EA 0x46ef42996770

    // Native method: implemented in native-core.dll
    public native ri b();   // native-core EA 0x46ef42996870

    // Native method: implemented in native-core.dll
    public native bF p();   // native-core EA 0x46ef42996970
}
