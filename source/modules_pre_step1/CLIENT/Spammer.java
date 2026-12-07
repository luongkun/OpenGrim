/*
 * Grim Client 5.0 - recovered module source
 *
 * Module: Spammer (id 146)
 * Category: CLIENT
 * Original class: a.ux
 * Description: Automatically sends configured chat messages
 *
 * Recovered surface: 20 field(s), 18 method(s).
 * Native core: 17 native declaration(s); 17/17 annotated with exact native-core EAs.
 * Unrecovered bodies: 0.
 * Setting labels (and some string constants) came from the client's
 * encrypted constant pool; tables that could not be decrypted offline are
 * marked "encrypted option labels".
 */

package recovered.modules.client;

import java.util.List;

public class Spammer extends xC {
    private bN sliderSetting;
    private bF keybindSetting;
    private bF keybindSetting2;
    private bF keybindSetting3;
    private bF keybindSetting4;
    private bF keybindSetting5;
    private bN sliderSetting2;
    private AQ modeSetting;
    private AQ modeSetting2;
    private AQ modeSetting3;
    private AQ modeSetting4;
    private bN sliderSetting3;
    private bN sliderSetting4;
    private AQ modeSetting5;
    private AQ modeSetting6;
    private bN sliderSetting5;
    private int j;
    private int N;
    private int A;
    private String q;

    public Spammer() {
        // Module descriptor and settings.
        super(eu.B("Spammer", false, zO.r));
        this.sliderSetting = new bN(this, N9.N(/* encrypted option labels */)).N(1.0).j(1.0).B(5.0).F(1.0);
        this.keybindSetting = new bF(this, N9.N(/* encrypted option labels */));
        this.keybindSetting2 = new bF(this, N9.N(/* encrypted option labels */));
        this.keybindSetting3 = new bF(this, N9.N(/* encrypted option labels */));
        this.keybindSetting4 = new bF(this, N9.N(/* encrypted option labels */));
        this.keybindSetting5 = new bF(this, N9.N(/* encrypted option labels */));
        this.sliderSetting2 = new bN(this, N9.N(/* encrypted option labels */)).N(0.1).j(0.1).B(60.0).F(1.0);
        this.modeSetting = new AQ(this, N9.N(/* encrypted option labels */)).A(true);
        this.modeSetting2 = new AQ(this, N9.N(/* encrypted option labels */)).A(true);
        this.modeSetting3 = new AQ(this, N9.N(/* encrypted option labels */)).A(false);
        this.modeSetting4 = new AQ(this, N9.N(/* encrypted option labels */)).A(false);
        this.sliderSetting3 = new bN(this, N9.N(/* encrypted option labels */)).N(1.0).j(1.0).B(256.0).F(256.0);
        this.sliderSetting4 = new bN(this, N9.N(/* encrypted option labels */)).N(0.1).j(0.0).B(10.0).F(1.0);
        this.modeSetting5 = new AQ(this, N9.N(/* encrypted option labels */)).A(false);
        this.modeSetting6 = new AQ(this, N9.N(/* encrypted option labels */)).A(true);
        this.sliderSetting5 = new bN(this, N9.N(/* encrypted option labels */)).N(1.0).j(1.0).B(256.0).F(16.0);

        // Runtime state and callbacks.
        this.keybindSetting2.visibleWhen(() -> this.lambda$new$0(0L));
        this.keybindSetting3.visibleWhen(() -> this.lambda$new$1(0L));
        this.keybindSetting4.visibleWhen(() -> this.lambda$new$2(0L));
        this.keybindSetting5.visibleWhen(() -> this.lambda$new$3(0L));
        this.sliderSetting3.visibleWhen(() -> ((AQ)this.modeSetting4).f());
        this.sliderSetting4.visibleWhen(() -> ((AQ)this.modeSetting4).f());
        this.modeSetting6.visibleWhen(() -> ((AQ)this.modeSetting5).f());
        this.sliderSetting5.visibleWhen(() -> ((AQ)this.modeSetting5).f());
    }

    // Native method: implemented in native-core.dll
    public native void R();   // native-core EA 0x46ef41a96580

    // Native method: implemented in native-core.dll
    public native void W();   // native-core EA 0x46ef41a96a60

    // Native method: implemented in native-core.dll
    @EventHandler
    public native void C(YY var1);   // native-core EA 0x46ef41a96db0

    // Native method: implemented in native-core.dll
    @EventHandler
    public native void e(Yr var1);   // native-core EA 0x46ef41a9a100

    // Native method: implemented in native-core.dll
    @EventHandler
    public native void Y(Yw var1);   // native-core EA 0x46ef41a9c960

    // Native method: implemented in native-core.dll
    private native void Q(Object[] var1);   // native-core EA 0x46ef41aab580

    // Native method: implemented in native-core.dll
    private native int R(Object[] var1);   // native-core EA 0x46ef41aad010

    // Native method: implemented in native-core.dll
    private native int T(Object[] var1);   // native-core EA 0x46ef41aae5c0

    // Native method: implemented in native-core.dll
    private native List y(Object[] var1);   // native-core EA 0x46ef41aafb10

    // Native method: implemented in native-core.dll
    private native void G(Object[] var1);   // native-core EA 0x46ef41ab7330

    // Native method: implemented in native-core.dll
    private native String L(Object[] var1);   // native-core EA 0x46ef41ab9f20

    // Native method: implemented in native-core.dll
    private native String q(Object[] var1);   // native-core EA 0x46ef41ac0040

    // Native method: implemented in native-core.dll
    private native void U(Object[] var1);   // native-core EA 0x46ef41ac69b0

    // Native method: implemented in native-core.dll
    private native  Boolean lambda$new$3(long var1);   // native-core EA 0x46ef41acd430

    // Native method: implemented in native-core.dll
    private native  Boolean lambda$new$2(long var1);   // native-core EA 0x46ef41acfc80

    // Native method: implemented in native-core.dll
    private native  Boolean lambda$new$1(long var1);   // native-core EA 0x46ef41ad24d0

    // Native method: implemented in native-core.dll
    private native  Boolean lambda$new$0(long var1);   // native-core EA 0x46ef41ad4d20
}
