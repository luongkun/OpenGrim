/*
 * Grim Client 5.0 - recovered module source
 *
 * Module: Arrows (id 88)
 * Category: VISUALS
 * Original class: a.us
 * Description: Draws directional arrows toward entities
 *
 * Recovered surface: 11 field(s), 7 method(s).
 * Native core: 0 native declaration(s); no native methods.
 * Unrecovered bodies: 3.
 * Setting labels (and some string constants) came from the client's
 * encrypted constant pool; tables that could not be decrypted offline are
 * marked "encrypted option labels".
 */

package recovered.modules.visuals;

import java.util.ArrayList;
import java.util.List;
import org.jspecify.annotations.Nullable;

public class Arrows extends xC implements F5 {
    private static final vQ p;
    private static final vQ s;
    private final AB boolSetting;
    private final bN sliderSetting;
    private final bN sliderSetting2;
    private final AG colorSetting;
    private final AG colorSetting2;
    private final List<b3> O;
    private float J;
    private final ZE c;
    private final Le F;

    public Arrows() {
        // Module descriptor and settings.
        super(eu.B("Arrows", false, zO.Z));
        this.boolSetting = new AB(this).U(true);
        this.sliderSetting = new bN(this, N9.N(/* encrypted option labels */)).N(0.1).j(1.0).B(10.0).F(3.0);
        this.sliderSetting2 = new bN(this, N9.N(/* encrypted option labels */)).N(1.0).j(40.0).B(200.0).F(100.0);
        this.colorSetting = new AG(this, N9.N(/* encrypted option labels */)).Y(_P.y().e().z());
        this.colorSetting2 = new AG(this, N9.N(/* encrypted option labels */)).w(Kf.I);

        // Runtime state and callbacks.
        this.O = new ArrayList<>();
        this.c = new ZE();
        this.F = this.c.e(0.0F);
        this.boolSetting.J().O();
    }

    public void W() {
        super.W();
        this.O.clear();
    }

    @EventHandler
    public void b(Y5 param1) {
        // Body not recovered from the recovered class file.
        throw new UnsupportedOperationException("not recovered");
    }

    @EventHandler
    public void H(YY param1) {
        // Body not recovered from the recovered class file.
        throw new UnsupportedOperationException("not recovered");
    }

    @Nullable
    public oD f(cC var1) {
        try {
            if (var1 == cC.W) {
                return oD.r;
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

    private float f(Object[] var1) {
        float var3 = (Float)var1[1];
        mz var4 = an.L.B().h(var3);
        mz var5 = ((SI)var1[0]).h(var3);
        double var6 = var5.l - var4.l;
        double var8 = var5.T - var4.T;
        return (-(Math.atan2(var6, var8) * (180.0 / Math.PI)));
    }

}
