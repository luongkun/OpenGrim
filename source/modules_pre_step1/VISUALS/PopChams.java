/*
 * Grim Client 5.0 - recovered module source
 *
 * Module: Pop Chams (id 129)
 * Category: VISUALS
 * Original class: a.UX
 * Description: Highlights players after totem pops
 *
 * Recovered surface: 9 field(s), 9 method(s).
 * Native core: 0 native declaration(s); no native methods.
 * Unrecovered bodies: 3.
 * Setting labels (and some string constants) came from the client's
 * encrypted constant pool; tables that could not be decrypted offline are
 * marked "encrypted option labels".
 */

package recovered.modules.visuals;

import java.util.concurrent.CopyOnWriteArrayList;
import org.jspecify.annotations.Nullable;

public class PopChams extends xC implements F5 {
    private final AB boolSetting;
    private final bZ selectSetting;
    private final QU h;
    private final AG colorSetting;
    private final bN sliderSetting;
    private final bN sliderSetting2;
    private final CopyOnWriteArrayList<Rm> V;
    private final a9 E;
    private static String[] O;

    public PopChams() {
        // Module descriptor and settings.
        super(eu.B("Pop Chams", false, zO.Z));
        this.boolSetting = new AB(this).U(true).G(true).I(true).p(true);
        this.selectSetting = new bZ(this, N9.N(/* encrypted option labels */));
        this.colorSetting = new AG(this, N9.N(/* encrypted option labels */)).w(C0b.S(_P.y().e().z())).F(false);
        this.sliderSetting = new bN(this, N9.N(/* encrypted option labels */)).N(1.0).j(1.0).B(10.0).F(3.0).P(c);
        this.sliderSetting2 = new bN(this, N9.N(/* encrypted option labels */)).N(0.01).j(-2.0).B(2.0).F(0.4);

        // Runtime state and callbacks.
        this.h = new QU(this, this.selectSetting);
        this.V = new CopyOnWriteArrayList<>();
        this.E = ia.N().z().a();
        this.boolSetting.T().A(true);
        
    }

    @EventHandler
    public void b(Y5 param1) {
        // Body not recovered from the recovered class file.
        throw new UnsupportedOperationException("not recovered");
    }

    @Nullable
    public oD f(cC var1) {
        try {
            if (var1 == cC.A) {
                return oD.Q;
            }
        } catch (Pl var2) {
            throw a(var2);
        }

        return null;
    }

    public void x(cC var1, J var2, Dw var3) {
        try {
            if (!this.k()) {
                return;
            }
        } catch (Pl var5) {
            throw a(var5);
        }

        float var4 = var2.q();
        ia.N().z().w(this.E, () -> this.z(new Object[]{var4}));
        var3.J(() -> {
            this.h.Z(this.E, true);
            this.V.forEach(var1x -> var1x.G.Z((Double)this.sliderSetting2.f() / 50.0));
        });
    }

    private void z(Object[] var1) {
        float var2 = (Float)var1[0];
        od var3 = C0b.k(this.colorSetting.C());
        this.V.forEach(var2x -> var2x.G.G(var3.k(var2x.v()), var2));
    }

    @EventHandler
    public void R(Yo param1) {
        // Body not recovered from the recovered class file.
        throw new UnsupportedOperationException("not recovered");
    }

    private void W(Object[] param1) {
        // Body not recovered from the recovered class file.
        throw new UnsupportedOperationException("not recovered");
    }

    public static void I(String[] var0) {
        O = var0;
    }

    public static String[] N() {
        return O;
    }

}
