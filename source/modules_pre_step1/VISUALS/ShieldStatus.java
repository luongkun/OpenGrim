/*
 * Grim Client 5.0 - recovered module source
 *
 * Module: Shield Status (id 159)
 * Category: VISUALS
 * Original class: a.U0
 * Description: Displays shield status using visual colors
 *
 * Recovered surface: 5 field(s), 5 method(s).
 * Native core: 0 native declaration(s); no native methods.
 * Unrecovered bodies: 2.
 * Setting labels (and some string constants) came from the client's
 * encrypted constant pool; tables that could not be decrypted offline are
 * marked "encrypted option labels".
 */

package recovered.modules.visuals;

import org.jspecify.annotations.Nullable;

public class ShieldStatus extends xC implements F5 {
    private final AQ modeSetting;
    private final AQ modeSetting2;
    private final AG colorSetting;
    private final AG colorSetting2;
    private final AG colorSetting3;

    public ShieldStatus() {
        // Module descriptor and settings.
        super(eu.B("Shield Status", false, zO.Z));
        this.modeSetting = new AQ(this, N9.N(/* encrypted option labels */)).A(false);
        this.modeSetting2 = new AQ(this, N9.N(/* encrypted option labels */));
        this.colorSetting = new AG(this, N9.N(/* encrypted option labels */)).w(od.D).F(false);
        this.colorSetting2 = new AG(this, N9.N(/* encrypted option labels */)).w(od.D).F(false);
        this.colorSetting3 = new AG(this, N9.N(/* encrypted option labels */)).w(od.j).F(false);
    }

    public od u(CEs param1) {
        // Body not recovered from the recovered class file.
        throw new UnsupportedOperationException("not recovered");
    }

    @Nullable
    public oD f(cC param1) {
        if (param1 == cC.A || param1 == cC.o) {
            return oD.o;
        }
        return null;
    }

    public void x(cC var1, J var2, Dw var3) {
        var3.J(() -> ia.N().i().a());
    }

    public void W() {
        super.W();
        ia.N().i().V();
    }

}
