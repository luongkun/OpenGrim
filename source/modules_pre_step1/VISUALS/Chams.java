/*
 * Grim Client 5.0 - recovered module source
 *
 * Module: Chams (id 101)
 * Category: VISUALS
 * Original class: a.UD
 * Description: Renders selected entities through walls
 *
 * Recovered surface: 4 field(s), 7 method(s).
 * Native core: 0 native declaration(s); no native methods.
 * Unrecovered bodies: 4.
 * Setting labels (and some string constants) came from the client's
 * encrypted constant pool; tables that could not be decrypted offline are
 * marked "encrypted option labels".
 */

package recovered.modules.visuals;

import org.jspecify.annotations.Nullable;

public class Chams extends xC implements F5 {
    private final AB boolSetting;
    private final AQ modeSetting;
    private final bZ selectSetting;
    private final QU n;

    public Chams() {
        // Module descriptor and settings.
        super(eu.B("Chams", false, zO.Z));
        this.boolSetting = new AB(this).G(true);
        this.modeSetting = new AQ(this, N9.N(/* encrypted option labels */)).A(true);
        this.selectSetting = new bZ(this, N9.N(/* encrypted option labels */));

        // Runtime state and callbacks.
        this.n = new QU(this, this.selectSetting).O();
    }

    @Nullable
    public oD f(cC var1) {
        try {
            if (var1 == cC.A) {
                return oD.u;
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

    @EventHandler
    public void J(Yi param1) {
        // Body not recovered from the recovered class file.
        throw new UnsupportedOperationException("not recovered");
    }

    @EventHandler
    public void Y(YQ var1) {
        try {
            if (ia.N().z().B()) {
                var1.e(true);
            }
        } catch (Pl var2) {
            throw a(var2);
        }
    }

    public static boolean b(SI param0) {
        // Body not recovered from the recovered class file.
        throw new UnsupportedOperationException("not recovered");
    }

    private boolean M(Object[] param1) {
        // Body not recovered from the recovered class file.
        throw new UnsupportedOperationException("not recovered");
    }

}
