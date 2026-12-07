/*
 * Grim Client 5.0 - recovered module source
 *
 * Module: View Model (id 95)
 * Category: VISUALS
 * Original class: a.ui
 * Description: Changes the first-person view model
 *
 * Recovered surface: 34 field(s), 12 method(s).
 * Native core: 8 native declaration(s); 8/8 annotated with exact native-core EAs.
 * Unrecovered bodies: 2.
 * Setting labels (and some string constants) came from the client's
 * encrypted constant pool; tables that could not be decrypted offline are
 * marked "encrypted option labels".
 */

package recovered.modules.visuals;

import org.jspecify.annotations.Nullable;

public class ViewModel extends xC implements F5 {
    private final AQ modeSetting;
    private final AQ modeSetting2;
    private final bN sliderSetting;
    private final bN sliderSetting2;
    private final bN sliderSetting3;
    private final bN sliderSetting4;
    private final bN sliderSetting5;
    private final bN sliderSetting6;
    private final bN sliderSetting7;
    private final bN sliderSetting8;
    private final bN sliderSetting9;
    private final bN sliderSetting10;
    private final bN sliderSetting11;
    private final bN sliderSetting12;
    private final bN sliderSetting13;
    private final bN sliderSetting14;
    private final AQ modeSetting3;
    private final bN sliderSetting15;
    private final bN sliderSetting16;
    private final bN sliderSetting17;
    private final bN sliderSetting18;
    private final bN sliderSetting19;
    private final bN sliderSetting20;
    private final bN sliderSetting21;
    private final vT D;
    private final vT p;
    private final vT V;
    private final Aj g;
    private final Aj d;
    private final Aj N;
    private final AI r;
    private final AI w;
    private final AI v;
    private final Gw k;

    public ViewModel() {
        // Body not recovered from the recovered class file.
    }

    @EventHandler
    public void T(Y7 var1) {

            if (!Boolean.FALSE) {
                return;
            }

        vT var10000;
{
            
                if (N9.N(/* encrypted option labels */) == null) {
                    var10000 = this.D;
                    /* exit block */;
                }

            var10000 = this.p;
        }

        vT var6 = var10000;
        this.f(new Object[]{var6, N9.N(/* encrypted option labels */), var4});
    }

    @EventHandler
    public void Q(YS param1) {
        // Body not recovered from the recovered class file.
        throw new UnsupportedOperationException("not recovered");
    }

    // Native method: implemented in native-core.dll
    @Nullable
    public native oD f(cC var1);   // native-core EA 0x46ef411b9f10

    public void x(cC var1, J var2, Dw var3) {
        // Body was reduced to an encrypted call in the original class file.
    }

    @EventHandler(
        priority = Priority.HIGH
    )
    // Native method: implemented in native-core.dll
    public native void j(JR var1);   // native-core EA 0x46ef411bba50

    @EventHandler(
        priority = Priority.HIGH
    )
    // Native method: implemented in native-core.dll
    public native void s(J3 var1);   // native-core EA 0x46ef411c2ba0

    @EventHandler(
        priority = Priority.HIGH
    )
    // Native method: implemented in native-core.dll
    public native void w(Ja var1);   // native-core EA 0x46ef411ca590

    @EventHandler(
        priority = Priority.HIGH
    )
    // Native method: implemented in native-core.dll
    public native void K(Jz var1);   // native-core EA 0x46ef411cb840

    // Native method: implemented in native-core.dll
    @EventHandler
    public native void F(J9 var1);   // native-core EA 0x46ef411d12b0

    // Native method: implemented in native-core.dll
    private native void f(Object[] var1);   // native-core EA 0x46ef411d1cc0

    // Native method: implemented in native-core.dll
    private native boolean l(Object[] var1);   // native-core EA 0x46ef411d5450
}
