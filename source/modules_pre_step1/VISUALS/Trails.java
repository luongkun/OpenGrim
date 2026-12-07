/*
 * Grim Client 5.0 - recovered module source
 *
 * Module: Trails (id 124)
 * Category: VISUALS
 * Original class: a.UW
 * Description: Renders visual trails behind players
 *
 * Recovered surface: 16 field(s), 29 method(s).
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

public class Trails extends xC implements F5 {
    private final List<HW> f;
    private final bZ selectSetting;
    private final bu groupSetting;
    private final rR groupOption;
    private final rR groupOption2;
    private final rR groupOption3;
    private final rR groupOption4;
    private final AG colorSetting;
    private final bN sliderSetting;
    private final HI w;
    private final HY N;
    private final AR g;
    private final AQ modeSetting;
    private final Map<CEs, List<HZ>> v;
    private final Ou U;
    private static AY[] L;

    public Trails() {
        // Body not recovered from the recovered class file.
    }

    public void W() {
        super.W();
        this.o();
    }

    @EventHandler
    public void y(Yw param1) {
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

    public void x(cC param1, J param2, Dw param3) {
        // Body not recovered from the recovered class file.
        throw new UnsupportedOperationException("not recovered");
    }

    public void o() {
        this.v.clear();
        this.z();
    }

    public long F() {
        return (125.0F * this.sliderSetting.O());
    }

    public boolean W(CEs param1, Gr param2) {
        // Body not recovered from the recovered class file.
        throw new UnsupportedOperationException("not recovered");
    }

    public boolean b(CEs param1) {
        // Body not recovered from the recovered class file.
        throw new UnsupportedOperationException("not recovered");
    }

    private void j(Object[] param1) {
        // Body not recovered from the recovered class file.
        throw new UnsupportedOperationException("not recovered");
    }

    private void z() {
        this.f.forEach(HW::D);
    }

    private HW m(Object[] var1) {
        return this.f.get(this.selectSetting.X());
    }

    public List<HW> z() {
        return this.f;
    }

    public bZ S() {
        return this.selectSetting;
    }

    public bu o() {
        return this.groupSetting;
    }

    public rR o() {
        return this.groupOption;
    }

    public rR V() {
        return this.groupOption2;
    }

    public rR t() {
        return this.groupOption3;
    }

    public rR i() {
        return this.groupOption4;
    }

    public AG Y() {
        return this.colorSetting;
    }

    public bN U() {
        return this.sliderSetting;
    }

    public HI k() {
        return this.w;
    }

    public HY Y() {
        return this.N;
    }

    public AR O() {
        return this.g;
    }

    public AQ q() {
        return this.modeSetting;
    }

    public Map<CEs, List<HZ>> p() {
        return this.v;
    }

    public Ou o() {
        return this.U;
    }

    public static void v(AY[] var0) {
        L = var0;
    }

    public static AY[] n() {
        return L;
    }

}
