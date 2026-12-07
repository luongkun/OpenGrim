/*
 * Grim Client 5.0 - recovered module source
 *
 * Module: Hole ESP (id 147)
 * Category: VISUALS
 * Original class: a.U1
 * Description: Highlights nearby safe hole locations
 *
 * Recovered surface: 23 field(s), 9 method(s).
 * Native core: 0 native declaration(s); no native methods.
 * Unrecovered bodies: 6.
 * Setting labels (and some string constants) came from the client's
 * encrypted constant pool; tables that could not be decrypted offline are
 * marked "encrypted option labels".
 */

package recovered.modules.visuals;

import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public class HoleESP extends xC implements F5 {
    private static final long a;
    private static final vQ V;
    private final bZ selectSetting;
    private final ri modeEntry;
    private final ri modeEntry2;
    private final bN sliderSetting;
    private final bN sliderSetting2;
    private final AQ modeSetting;
    private final bN sliderSetting3;
    private final AQ modeSetting2;
    private final AQ modeSetting3;
    private final AQ modeSetting4;
    private final AQ modeSetting5;
    private final AQ modeSetting6;
    private final AQ modeSetting7;
    private final AQ modeSetting8;
    private final AG colorSetting;
    private final AG colorSetting2;
    private final AG colorSetting3;
    private final AG colorSetting4;
    private final vs D;
    private final RS A;
    private final Map<B5, Pz> S;

    public HoleESP() {
        // Body not recovered from the recovered class file.
    }

    public void W() {
        super.W();
        this.S.clear();
        this.D.P();
    }

    @EventHandler
    public void D(Y5 param1) {
        // Body not recovered from the recovered class file.
        throw new UnsupportedOperationException("not recovered");
    }

    @Nullable
    public oD f(cC var1) {
        try {
            if (var1 == cC.A) {
                return oD.R;
            }
        } catch (MatchException var2) {
            throw a(var2);
        }

        return null;
    }

    public void x(cC param1, J param2, Dw param3) {
        // Body not recovered from the recovered class file.
        throw new UnsupportedOperationException("not recovered");
    }

    private List F(Object[] param1) {
        // Body not recovered from the recovered class file.
        throw new UnsupportedOperationException("not recovered");
    }

    private boolean s(Object[] param1) {
        // Body not recovered from the recovered class file.
        throw new UnsupportedOperationException("not recovered");
    }

    private pD c(Object[] param1) {
        // Body not recovered from the recovered class file.
        throw new UnsupportedOperationException("not recovered");
    }

    private double U(Object[] var1) {
        return (Double)this.sliderSetting.f() * (Double)this.sliderSetting.f();
    }

}
