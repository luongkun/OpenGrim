/*
 * Grim Client 5.0 - recovered module source
 *
 * Module: XRay (id 96)
 * Category: VISUALS
 * Original class: a.UZ
 * Description: Allows viewing selected blocks through walls
 *
 * Recovered surface: 4 field(s), 15 method(s).
 * Native core: 0 native declaration(s); no native methods.
 * Unrecovered bodies: 4.
 * Setting labels (and some string constants) came from the client's
 * encrypted constant pool; tables that could not be decrypted offline are
 * marked "encrypted option labels".
 */

package recovered.modules.visuals;

public class XRay extends xC {
    private final bA u;
    private final AQ modeSetting;
    private final AQ modeSetting2;
    private final bN sliderSetting;

    public XRay() {
        // Module descriptor and settings.
        super(eu.B("XRay", false, zO.Z).Y(true).A(false));
        this.modeSetting = new AQ(this, N9.N(/* encrypted option labels */)).A(false);
        this.modeSetting2 = new AQ(this, N9.N(/* encrypted option labels */)).A(false);
        this.sliderSetting = new bN(this, N9.N(/* encrypted option labels */)).N(1.0).j(0.0).B(100.0).F(5.0).P("%");

        // Runtime state and callbacks.
        this.u = new bA(this, N9.N(/* encrypted option labels */)).d(CFi.X);
        this.y.forEach(var0 -> var0.Z(TV::F));
    }

    public void R() {
        super.R();
        ia.N().R().p(false);
        TV.F();
    }

    public void W() {
        super.W();
        ia.N().R().p(true);
        TV.F();
    }

    @EventHandler
    public void m(YB var1) {
        try {
            if (!this.p(var1.p())) {
                var1.e(true);
            }
        } catch (Pl var2) {
            throw a(var2);
        }
    }

    @EventHandler
    public void i(Yx var1) {
        try {
            if (!this.p(var1.R())) {
                var1.e(true);
            }
        } catch (Pl var2) {
            throw a(var2);
        }
    }

    @EventHandler
    public void X(Yf param1) {
        // Body not recovered from the recovered class file.
        throw new UnsupportedOperationException("not recovered");
    }

    @EventHandler
    public void P(YA var1) {
        var1.e(true);
    }

    @EventHandler
    public void T(YJ var1) {
        var1.e(true);
        var1.V(1.0F);
    }

    public boolean p(i9 param1) {
        if (this.u.m(param1)) {
            return true;
        }
        return ((Double) this.sliderSetting.f()).doubleValue() > 0.0D;
    }

    public boolean p(i9 param1, boolean param2) {
        return this.u.m(param1)
                || (((Double) this.sliderSetting.f()).doubleValue() > 0.0D && param2);
    }

    public float V(i9 param1) {
        if (this.u.m(param1)) {
            return 1.0F;
        }
        return this.sliderSetting.O() / 100.0F;
    }

    public bA V() {
        return this.u;
    }

    public AQ w() {
        return this.modeSetting;
    }

    public AQ J() {
        return this.modeSetting2;
    }

    public bN m() {
        return this.sliderSetting;
    }

}
