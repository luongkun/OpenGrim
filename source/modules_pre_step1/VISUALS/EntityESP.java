/*
 * Grim Client 5.0 - recovered module source
 *
 * Module: Entity ESP (id 80)
 * Category: VISUALS
 * Original class: a.UH
 * Description: Draws boxes around nearby entities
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

public class EntityESP extends xC implements F5 {
    private final AB boolSetting;
    private final AQ modeSetting;
    private final AG colorSetting;
    private final AG colorSetting2;
    private final AG colorSetting3;
    private final AG colorSetting4;
    private final bZ selectSetting;
    private final ri modeEntry;
    private final ri modeEntry2;

    public EntityESP() {
        // Module descriptor and settings.
        super(eu.B("Entity ESP", false, zO.Z));
        this.boolSetting = new AB(this).G(true);
        this.modeSetting = new AQ(this, N9.N(/* encrypted option labels */)).A(false);
        this.colorSetting = new AG(this, N9.N(/* encrypted option labels */)).Y(_P.y().e().z());
        this.colorSetting2 = new AG(this, N9.N(/* encrypted option labels */)).Y(_P.y().e().z().c(0.5));
        this.colorSetting3 = new AG(this, N9.N(/* encrypted option labels */)).w(Kf.I);
        this.colorSetting4 = new AG(this, N9.N(/* encrypted option labels */)).w(Kf.I.k(0.5));
        this.selectSetting = new bZ(this, N9.N(/* encrypted option labels */));
        this.modeEntry = new ri(this.selectSetting, N9.N(/* encrypted option labels */));
        this.modeEntry2 = new ri(this.selectSetting, N9.N(/* encrypted option labels */)).a();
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
