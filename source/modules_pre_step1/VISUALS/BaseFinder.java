/*
 * Grim Client 5.0 - recovered module source
 *
 * Module: Base Finder (id 178)
 * Category: VISUALS
 * Original class: a.U2
 * Description: Finds likely bases and shows the evidence
 *
 * Recovered surface: 63 field(s), 30 method(s).
 * Native core: 0 native declaration(s); no native methods.
 * Unrecovered bodies: 15.
 * Setting labels (and some string constants) came from the client's
 * encrypted constant pool; tables that could not be decrypted offline are
 * marked "encrypted option labels".
 */

package recovered.modules.visuals;

import java.util.EnumSet;
import java.util.Iterator;
import java.util.List;
import java.util.OptionalLong;
import org.jspecify.annotations.Nullable;

public class BaseFinder extends xC implements F5 {
    static vQ c;
    static vQ G;
    private final bu groupSetting;
    private final rR groupOption;
    private final rR groupOption2;
    private final rR groupOption3;
    private final rR groupOption4;
    private final rR groupOption5;
    private final rR groupOption6;
    private final bu groupSetting2;
    private final rR groupOption7;
    private final rR groupOption8;
    private final rR groupOption9;
    private final rR groupOption10;
    private final rR groupOption11;
    private final rR groupOption12;
    private final rR groupOption13;
    private final rR groupOption14;
    private final rR groupOption15;
    private final rR groupOption16;
    private final rR groupOption17;
    private final rR groupOption18;
    private final bF keybindSetting;
    private final bu groupSetting3;
    private final rR groupOption19;
    private final rR groupOption20;
    private final rR groupOption21;
    private final rR groupOption22;
    private final bu groupSetting4;
    private final rR groupOption23;
    private final rR groupOption24;
    private final rR groupOption25;
    private final bN sliderSetting;
    private final bN sliderSetting2;
    private final AQ modeSetting;
    private final AG colorSetting;
    private final AQ modeSetting2;
    private final AK L;
    private final Ah R;
    @Nullable
    private n5 I;
    private final WJ KillAura;
    private final cn WTap;
    private final H6 N;
    private final EnumSet<jw> hX;
    private final EnumSet<Sm> J;
    private final Cv Velocity;
    private final JU hn;
    private final Nz SpearDash;
    private final List<cY> M;
    private final List<W5> O;
    private final Pw<w> AutoStunSlam;
    private final Pw<m3> Criticals;
    private final ZE MaceSwap;
    private final sq z;
    private final Le u;
    private List<CFj> q;
    @Nullable
    private CFj AutoPearlCatch;
    @Nullable
    private CFj D;
    @Nullable
    private zY AutoWeb;
    private double s;
    private String h1;
    private boolean h8;
    private int S;

    public BaseFinder() {
        // Body not recovered from the recovered class file.
    }

    public void R() {
        super.R();
        this.a(new Object[]{var3});
        _P.F().S(this.WTap);
        this.N.O(_P.F());
        this.S = 0 /* decoded:22364 */;
    }

    public void W() {
        super.W();
        _P.F().t(this.WTap);
        this.N.k(_P.F());
        this.p(new Object[]{var3});
    }

    private void p(Object[] var1) {
        long var2 = (Long)var1[0];
        this.I = null;
        this.SpearDash.X();
        this.h8 = 0 /* decoded:22364 */;
        this.S = 0 /* decoded:22364 */;
        this.S(new Object[0]);
    }

    @EventHandler
    public void X(Y5 param1) {
        // Body not recovered from the recovered class file.
        throw new UnsupportedOperationException("not recovered");
    }

    public double w() {
        return (Double)this.sliderSetting.f();
    }

    @EventHandler
    public void v(Ya var1) {
        this.p(new Object[]{var4});
    }

    @EventHandler
    public void G(Yr var1) {
        this.p(new Object[]{var4});
    }

    // Body not recovered.
    @Nullable
    public oD f(cC var1) {
        try {
            switch (wv.B[var1.ordinal()]) {
                case 1:
                    return oD.R;
            }
        } catch (NumberFormatException var2) {
            throw a(var2);
        }

        return null;
    }

    public void x(cC param1, J param2, Dw param3) {
        // Body not recovered from the recovered class file.
        throw new UnsupportedOperationException("not recovered");
    }

    private void h(Object[] param1) {
        // Body not recovered from the recovered class file.
        throw new UnsupportedOperationException("not recovered");
    }

    private void l(@Nullable Object[] param1) {
        // Body not recovered from the recovered class file.
        throw new UnsupportedOperationException("not recovered");
    }

    private void Z(Object[] param1) {
        // Body not recovered from the recovered class file.
        throw new UnsupportedOperationException("not recovered");
    }

    private void o(Object[] param1) {
        // Body not recovered from the recovered class file.
        throw new UnsupportedOperationException("not recovered");
    }

    private void a(Object[] var1) {
        long var2 = (Long)var1[0];
        this.h1 = (this.keybindSetting.f()).trim();
        this.h8 = 0 /* decoded:22364 */;
        OptionalLong var6 = H(new Object[]{this.h1, var4});

        cn var10000;
        Re var10001;
{
            try {
                var10000 = this.WTap;
                if (var6.isPresent()) {
                    var10001 = new Re(var6.getAsLong());
                    /* exit block */;
                }
            } catch (NumberFormatException var7) {
                throw N9.N(/* encrypted option labels */);
            }

            var10001 = null;
        }

        var10000.t(var10001);
    }

    private static OptionalLong H(Object[] param0) {
        String text = ((String) param0[0]).trim();
        if (text.isEmpty()) {
            return OptionalLong.empty();
        }
        try {
            return OptionalLong.of(Long.parseLong(text));
        } catch (NumberFormatException error) {
            return OptionalLong.of(text.hashCode());
        }
    }

    private void Y(Object[] param1) {
        // Body not recovered from the recovered class file.
        throw new UnsupportedOperationException("not recovered");
    }

    @Nullable
    private C0x s(Object[] param1) {
        // Body not recovered from the recovered class file.
        throw new UnsupportedOperationException("not recovered");
    }

    // Body not recovered.
    private boolean H(long var1, d7 var3) {

        try {
            switch (wv.K[var3.ordinal()]) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                    return this.groupOption25.P();
                case 6:
                case 7:
                    return false;
                default:
                    throw new MatchException(null, null);
            }
        } catch (NumberFormatException var4) {
            throw N9.N(/* encrypted option labels */);
        }
    }

    @Nullable
    private CFj V(Object[] param1) {
        // Body not recovered from the recovered class file.
        throw new UnsupportedOperationException("not recovered");
    }

    private double i(Object[] var1) {
        return this.R.S(this.s, this.KillAura.h(((CFj)var1[0]).F(), Math.floor(this.s)));
    }

    private void S(Object[] var1) {
        this.M.clear();
        this.z.P();
        this.O.clear();
        this.q = List.of();
        this.AutoPearlCatch = null;
        this.D = null;
        this.AutoWeb = null;
        this.u.I(0.0F);
        this.AutoStunSlam.A();
        this.Criticals.A();
    }

    // Body not recovered.
    private void J(Object[] var1) {
        long var2 = (Long)var1[0];
        String var10000 = "";
        CFj var7 = this.D;
        this.Criticals.f();
        Iterator var8 = this.q.iterator();
        String var6 = var10000;

while (true) {
            if (var8.hasNext()) {
                var10000 = var8.next();
            } else {
                var10000 = this.Criticals;
                if (1L <= var2) {
                    this.Criticals.L();
                    break;
                }
            }

            do {
                CFj var9 = (CFj)var10000;
                var10000 = var6;
                if (1L < var2) {
                    if (var6 != null) {
                        return;
                    }

                    var10000 = this.Criticals.W(var9.F(), new mz(var9.I(), this.i(new Object[]{var9}), var9.g()));
                }

                m3 var10 = (m3)var10000;
                var10.W.B(t(new Object[]{var9, var7, var4}));
                if (var6 == null) {
                    continue label28;
                }

                var10000 = this.Criticals;
            } while (1L > var2);

            this.Criticals.L();
            break;
        }
    }

    private void g(Object[] param1) {
        // Body not recovered from the recovered class file.
        throw new UnsupportedOperationException("not recovered");
    }

    private void d(Object[] param1) {
        // Body not recovered from the recovered class file.
        throw new UnsupportedOperationException("not recovered");
    }

    private static boolean t(@Nullable Object[] param0) {
        // Body not recovered from the recovered class file.
        throw new UnsupportedOperationException("not recovered");
    }

    private static void H(Object[] param0) {
        if (((rR) param0[2]).P()) {
            ((EnumSet) param0[1]).add(param0[4]);
        }
    }

    @Nullable
    public n5 P() {
        return this.I;
    }

    public List<CFj> p() {
        return this.q;
    }

    @Nullable
    public CFj D() {
        return this.D;
    }

}
