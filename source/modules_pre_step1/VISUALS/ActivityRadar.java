/*
 * Grim Client 5.0 - recovered module source
 *
 * Module: Activity Radar (id 179)
 * Category: VISUALS
 * Original class: a.Ut
 * Description: Shows where other players are active from what the server sends
 *
 * Recovered surface: 20 field(s), 16 method(s).
 * Native core: 0 native declaration(s); no native methods.
 * Unrecovered bodies: 5.
 * Setting labels (and some string constants) came from the client's
 * encrypted constant pool; tables that could not be decrypted offline are
 * marked "encrypted option labels".
 */

package recovered.modules.visuals;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import org.jspecify.annotations.Nullable;

public class ActivityRadar extends xC implements F5 {
    private final AQ modeSetting;
    private final AQ modeSetting2;
    private final AQ modeSetting3;
    private final AQ modeSetting4;
    private final AG colorSetting;
    private final AG colorSetting2;
    private final bN sliderSetting;
    private final kx g;
    private final CFP j;
    private final S9 b;
    private final Ql E;
    private final ZE r;
    private final sq k;
    private final List<cY> X;
    private final List<cY> s;
    private final List<W5> D;
    @Nullable
    private n5 N;
    private double L;
    private boolean w;
    private WeakReference<il> f;

    public ActivityRadar() {
        // Module descriptor and settings.
        super(eu.B("Activity Radar", false, zO.Z));
        this.modeSetting = new AQ(this, N9.N(/* encrypted option labels */)).A(false);
        this.modeSetting2 = new AQ(this, N9.N(/* encrypted option labels */)).A(false);
        this.modeSetting3 = new AQ(this, N9.N(/* encrypted option labels */)).A(true);
        this.modeSetting4 = new AQ(this, N9.N(/* encrypted option labels */)).A(true);
        this.colorSetting = new AG(this, N9.N(/* encrypted option labels */)).w(od.g(255.0F, 40.0F, 40.0F)).F(false);
        this.colorSetting2 = new AG(this, N9.N(/* encrypted option labels */)).w(od.g(0.0F, 255.0F, 255.0F)).F(false).P(this.modeSetting4::f);
        this.sliderSetting = new bN(this, N9.N(/* encrypted option labels */)).N(1.0).j(-64.0).B(320.0).F(63.0);

        // Runtime state and callbacks.
        this.g = new kx();
        this.j = ActivityRadar::y;
        this.b = new S9(this::g);
        this.E = new Ql();
        this.r = new ZE();
        this.k = new sq();
        this.X = new ArrayList<>();
        this.s = new ArrayList<>();
        this.D = new ArrayList<>();
        this.L = Double.NaN;
        this.f = new WeakReference<>(null);
    }

    public void R() {
        super.R();
        this.U(new Object[]{var3});
        _P.F().S(this.b);
    }

    public void W() {
        super.W();
        _P.F().t(this.b);
        this.U(new Object[]{var3});
    }

    @EventHandler
    public void H(Yr var1) {
        this.C(new Object[0]);
    }

    @EventHandler
    public void m(Ya var1) {
        this.C(new Object[0]);
    }

    @EventHandler
    public void e(Yw param1) {
        // Body not recovered from the recovered class file.
        throw new UnsupportedOperationException("not recovered");
    }

    // Body not recovered.
    @Nullable
    public oD f(cC var1) {
        try {
            switch (SQ.N[var1.ordinal()]) {
                case 1:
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

    private void U(Object[] param1) {
        // Body not recovered from the recovered class file.
        throw new UnsupportedOperationException("not recovered");
    }

    private void C(Object[] var1) {
        this.f = new WeakReference<>(an.L.j());
        this.g.n();
        this.E.g();
        this.D.clear();
        this.X.clear();
        this.s.clear();
        this.k.P();
        this.N = null;
        this.L = Double.NaN;
    }

    private void g(long param1, yV param3) {
        // Body not recovered from the recovered class file.
        throw new UnsupportedOperationException("not recovered");
    }

    private void s(Object[] param1) {
        // Body not recovered from the recovered class file.
        throw new UnsupportedOperationException("not recovered");
    }

    private cY r(Object[] var1) {
        long var2 = (Long)var1[0];
        return new cY(a.M.n(var2), a.M.m(var2), (Double)var1[1], 1.0F, this.k.P(var2, (Long)var1[2]));
    }

    private static boolean R(Object[] var0) {
        long var1 = (Long)var0[0];
        return TV.M(0 /* decoded:3916 */);
    }

    @Nullable

    private static void V(Object[] var0) {
        String var1 = var0[0];
        long var2 = (Long)var0[1];
        ia.N().g().X(sa.w(0 /* decoded:8163 */ + var1));
    }

    @Nullable
    public n5 i() {
        return this.N;
    }

}
