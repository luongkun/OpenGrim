/*
 * Grim Client 5.0 - recovered module source
 *
 * Module: Tracers (id 79)
 * Category: VISUALS
 * Original class: a.Uu
 * Description: Draws lines toward selected entities
 *
 * Recovered surface: 9 field(s), 3 method(s).
 * Native core: 0 native declaration(s); no native methods.
 * Unrecovered bodies: 1.
 * Setting labels (and some string constants) came from the client's
 * encrypted constant pool; tables that could not be decrypted offline are
 * marked "encrypted option labels".
 */

package recovered.modules.visuals;

import org.jspecify.annotations.Nullable;

public class Tracers extends xC implements F5 {
    private final AB boolSetting;
    private final bN sliderSetting;
    private final AG colorSetting;
    private final AG colorSetting2;
    private final bZ selectSetting;
    private final ri modeEntry;
    private final ri modeEntry2;
    private final ri modeEntry3;
    private final ri modeEntry4;

    public Tracers() {
        // Module descriptor and settings.
        super(eu.B("Tracers", false, zO.Z));
        this.boolSetting = new AB(this).U(true);
        this.sliderSetting = new bN(this, N9.N(/* encrypted option labels */)).N(0.1).j(1.0).B(3.0).F(1.0);
        this.colorSetting = new AG(this, N9.N(/* encrypted option labels */)).Y(_P.y().e().z());
        this.colorSetting2 = new AG(this, N9.N(/* encrypted option labels */)).w(Kf.I);
        this.selectSetting = new bZ(this, N9.N(/* encrypted option labels */));
        this.modeEntry = new ri(this.selectSetting, N9.N(/* encrypted option labels */));
        this.modeEntry2 = new ri(this.selectSetting, N9.N(/* encrypted option labels */));
        this.modeEntry3 = new ri(this.selectSetting, N9.N(/* encrypted option labels */));
        this.modeEntry4 = new ri(this.selectSetting, N9.N(/* encrypted option labels */));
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
