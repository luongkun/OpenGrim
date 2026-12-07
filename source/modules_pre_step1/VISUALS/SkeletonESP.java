/*
 * Grim Client 5.0 - recovered module source
 *
 * Module: Skeleton ESP (id 126)
 * Category: VISUALS
 * Original class: a.Uy
 * Description: Renders skeleton overlays on player models
 *
 * Recovered surface: 3 field(s), 3 method(s).
 * Native core: 0 native declaration(s); no native methods.
 * Unrecovered bodies: 1.
 * Setting labels (and some string constants) came from the client's
 * encrypted constant pool; tables that could not be decrypted offline are
 * marked "encrypted option labels".
 */

package recovered.modules.visuals;

import org.jspecify.annotations.Nullable;

public class SkeletonESP extends xC implements F5 {
    private final AB boolSetting;
    private final AG colorSetting;
    private final bN sliderSetting;

    public SkeletonESP() {
        // Module descriptor and settings.
        super(eu.B("Skeleton ESP", false, zO.Z));
        this.boolSetting = new AB(this).G(true).p(true);
        this.colorSetting = new AG(this, N9.N(/* encrypted option labels */)).Y(_P.y().e().z());
        this.sliderSetting = new bN(this, N9.N(/* encrypted option labels */)).N(0.1).j(1.0).B(3.0).F(1.0);
    }

    @Nullable
    public oD f(cC var1) {
        try {
            if (var1 == cC.A) {
                return oD.R;
            }
        } catch (Pl var2) {
            throw a(var2);
        }

        return null;
    }

    public void x(cC param1, J param2, Dw param3) {
        // Body not recovered from the recovered class file.
        throw new UnsupportedOperationException("not recovered");
    }

}
