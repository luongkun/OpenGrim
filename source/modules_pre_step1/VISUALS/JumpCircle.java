/*
 * Grim Client 5.0 - recovered module source
 *
 * Module: Jump Circle (id 89)
 * Category: VISUALS
 * Original class: a.uG
 * Description: Draws a circle whenever you jump
 *
 * Recovered surface: 13 field(s), 9 method(s).
 * Native core: 0 native declaration(s); no native methods.
 * Unrecovered bodies: 3.
 * Setting labels (and some string constants) came from the client's
 * encrypted constant pool; tables that could not be decrypted offline are
 * marked "encrypted option labels".
 */

package recovered.modules.visuals;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public class JumpCircle extends xC implements F5 {
    private final AB boolSetting;
    private final bN sliderSetting;
    private final bN sliderSetting2;
    private final bN sliderSetting3;
    private final Aa d;
    private final bN sliderSetting4;
    private final bN sliderSetting5;
    private final AR R;
    private final AG colorSetting;
    private final jO E;
    private final CNw S;
    private final List<iL> n;
    private final Map<CEs, mz> w;

    public JumpCircle() {
        // Module descriptor and settings.
        super(eu.B("Jump Circle", false, zO.Z));
        this.boolSetting = new AB(this).U(true).G(true).I(true).p(true);
        this.sliderSetting = new bN(this, N9.N(/* encrypted option labels */)).N(0.1).j(0.5).B(5.0).F(1.5).P(false /* decoded:11796 */);
        this.sliderSetting2 = new bN(this, N9.N(/* encrypted option labels */)).N(0.05).j(0.05).B(2.0).F(0.35).P(false /* decoded:11796 */);
        this.sliderSetting3 = new bN(this, N9.N(/* encrypted option labels */)).N(0.01).j(0.01).B(0.5).F(0.12);
        this.sliderSetting4 = new bN(this, N9.N(/* encrypted option labels */)).N(25.0).j(100.0).B(1500.0).F(600.0).P(false /* decoded:24047 */);
        this.sliderSetting5 = new bN(this, N9.N(/* encrypted option labels */)).N(25.0).j(100.0).B(2000.0).F(700.0).P(false /* decoded:24047 */);
        this.colorSetting = new AG(this, N9.N(/* encrypted option labels */)).Y(_P.y().e().z());

        // Runtime state and callbacks.
        this.d = new Aa(this);
        this.R = new AR(this, () -> false);
        this.E = new jO();
        this.S = new CNw(od.L);
        this.n = new ArrayList<>();
        this.w = new HashMap<>();
        this.boolSetting.T().A(true);
    }

    public void W() {
        super.W();
        this.w(new Object[0]);
    }

    @EventHandler
    public void T(Yr var1) {
        this.w(new Object[0]);
    }

    @EventHandler
    public void j(Y5 param1) {
        // Body not recovered from the recovered class file.
        throw new UnsupportedOperationException("not recovered");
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

    private vK J(Object[] param1) {
        // Body not recovered from the recovered class file.
        throw new UnsupportedOperationException("not recovered");
    }

    private long l(Object[] var1) {
        return this.sliderSetting4.c() + this.sliderSetting5.c();
    }

    private void w(Object[] var1) {
        this.n.clear();
        this.w.clear();
    }

}
