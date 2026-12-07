/*
 * Grim Client 5.0 - recovered module source
 *
 * Module: Leak ESP (id 177)
 * Category: VISUALS
 * Original class: a.Uv
 * Description: Reveals hidden storage, spawners and underground light
 *
 * Recovered surface: 31 field(s), 24 method(s).
 * Native core: 0 native declaration(s); no native methods.
 * Unrecovered bodies: 11.
 * Setting labels (and some string constants) came from the client's
 * encrypted constant pool; tables that could not be decrypted offline are
 * marked "encrypted option labels".
 */

package recovered.modules.visuals;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.stream.Stream;
import org.jspecify.annotations.Nullable;

public class LeakESP extends xC implements F5 {
    private final bu groupSetting;
    private final rR groupOption;
    private final rR groupOption2;
    private final rR groupOption3;
    private final rR groupOption4;
    private final rR groupOption5;
    private final AQ modeSetting;
    private final bJ S;
    private final bN sliderSetting;
    private final AG colorSetting;
    private final AG colorSetting2;
    private final AK L;
    private final AQ modeSetting2;
    private final AQ modeSetting3;
    private final AT s;
    private final Hd N;
    private final OR p;
    private final CNp l;
    private final Consumer<Fe> E;
    private volatile int R;
    private final List<W5> g;
    private final List<W5> d;
    private final List<mz> w;
    private final List<bi> A;
    private final Pw<Ld> O;
    private final List<cD> c;
    private final List<List<W5>> z;
    @Nullable
    private n5 M;
    private int J;
    private int G;
    private static String a;

    public LeakESP() {
        // Module descriptor and settings.
        super(eu.B("Leak ESP", false, zO.Z));
        this.groupSetting = new bu(this, N9.N(/* encrypted option labels */));
        this.groupOption = new rR(this.groupSetting, N9.N(/* encrypted option labels */)).O();
        this.groupOption2 = new rR(this.groupSetting, N9.N(/* encrypted option labels */)).O();
        this.groupOption3 = new rR(this.groupSetting, N9.N(/* encrypted option labels */));
        this.groupOption4 = new rR(this.groupSetting, N9.N(/* encrypted option labels */));
        this.groupOption5 = new rR(this.groupSetting, N9.N(/* encrypted option labels */)).O();
        this.modeSetting = new AQ(this, N9.N(/* encrypted option labels */)).A(true);
        this.sliderSetting = new bN(this, N9.N(/* encrypted option labels */)).N(8.0).j(16.0).B(512.0).F(160.0).P(false /* decoded:6762 */);
        this.colorSetting = new AG(this, N9.N(/* encrypted option labels */)).w(od.g(255.0F, 64.0F, 64.0F)).F(false);
        this.colorSetting2 = new AG(this, N9.N(/* encrypted option labels */)).w(od.g(64.0F, 200.0F, 255.0F)).F(false);
        this.modeSetting2 = new AQ(this, N9.N(/* encrypted option labels */)).A(true);
        this.modeSetting3 = new AQ(this, N9.N(/* encrypted option labels */)).A(false);

        // Runtime state and callbacks.
        this.S = new bJ(this, N9.N(/* encrypted option labels */)).O(1.0).E(-64.0).S(320.0).h(-64.0, 320.0);
        this.L = (AK)new AK(this, this.colorSetting::C).P(true);
        this.s = (AT)new AT(this).P(this.groupOption5::P);
        this.N = new Hd();
        this.p = new OR(this.N, this::l);
        this.l = new CNp();
        this.E = this::d;
        this.g = new ArrayList<>();
        this.d = new ArrayList<>();
        this.w = new ArrayList<>();
        this.A = new ArrayList<>();
        this.O = Pw.L();
        this.c = new ArrayList<>();
        this.z = Stream.generate(ArrayList::new).limit(cb).toList();
        
    }

    public void R() {
        super.R();
        _P.F().S(this.p);
        this.J = 0 /* decoded:14085 */;
        this.G = 0 /* decoded:14085 */;
    }

    public void W() {
        super.W();
        _P.F().t(this.p);
        Object[] var10005 = new Object[]{null, null, var5};
        var10005[1] = var4;
        var10005[0] = var3;
        this.V(var10005);
    }

    private void V(Object[] var1) {
        int var4 = (Integer)var1[2];
        int var3 = (Integer)var1[0];
        int var2 = (Integer)var1[1];
        this.R++;
        this.l.a();
        this.M = null;
        this.J = 0 /* decoded:14085 */;
        this.G = 0 /* decoded:14085 */;
        this.c(new Object[]{var7});
    }

    @EventHandler
    public void E(Yr var1) {
        Object[] var10005 = new Object[]{null, null, var6};
        var10005[1] = var5;
        var10005[0] = var4;
        this.V(var10005);
    }

    @EventHandler
    public void J(Ya var1) {
        Object[] var10005 = new Object[]{null, null, var6};
        var10005[1] = var5;
        var10005[0] = var4;
        this.V(var10005);
    }

    @EventHandler
    public void D(Yo param1) {
        // Body not recovered from the recovered class file.
        throw new UnsupportedOperationException("not recovered");
    }

    @EventHandler
    public void U(Y5 param1) {
        // Body not recovered from the recovered class file.
        throw new UnsupportedOperationException("not recovered");
    }

    // Body not recovered.
    @Nullable
    public oD f(cC var1) {
        try {
            switch (gN.S[var1.ordinal()]) {
                case 1:
                    return oD.R;
            }
        } catch (MatchException var2) {
            throw a(var2);
        }

        return null;
    }

    public void x(cC param1, J param2, Dw param3) {
        // Body not recovered from the recovered class file.
        throw new UnsupportedOperationException("not recovered");
    }

    private void d(long param1, Fe param3) {
        // Body not recovered from the recovered class file.
        throw new UnsupportedOperationException("not recovered");
    }

    private void l(short param1, int param2, char param3, M param4, DH param5) {
        // Body not recovered from the recovered class file.
        throw new UnsupportedOperationException("not recovered");
    }

    private void S(Object[] param1) {
        // Body not recovered from the recovered class file.
        throw new UnsupportedOperationException("not recovered");
    }

    private void M(Object[] param1) {
        // Body not recovered from the recovered class file.
        throw new UnsupportedOperationException("not recovered");
    }

    private void L(Object[] param1) {
        // Body not recovered from the recovered class file.
        throw new UnsupportedOperationException("not recovered");
    }

    private void Q(Object[] param1) {
        // Body not recovered from the recovered class file.
        throw new UnsupportedOperationException("not recovered");
    }

    private void K(Object[] param1) {
        // Body not recovered from the recovered class file.
        throw new UnsupportedOperationException("not recovered");
    }

    private boolean E(Object[] param1) {
        // Body not recovered from the recovered class file.
        throw new UnsupportedOperationException("not recovered");
    }

    private void c(Object[] var1) {
        long var2 = (Long)var1[0];
        this.g.clear();
        this.d.clear();
        this.w.clear();
        this.A.clear();
        this.Q(new Object[]{var4});
        this.O.A();
    }

    private static void b(Object[] var0) {
        String var1 = var0[1];
        long var2 = (Long)var0[0];
        ia.N().g().X(sa.w(0 /* decoded:8209 */ + var1));
    }

    private static String W(Object[] var0) {
        wX var1 = (wX)var0[0];
        return var1.W() + " " + var1.O() + " " + var1.S();
    }

    @Nullable
    public n5 M() {
        return this.M;
    }

    public static void n(String var0) {
        a = var0;
    }

    public static String i() {
        return a;
    }

}
