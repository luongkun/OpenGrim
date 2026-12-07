/*
 * Grim Client 5.0 - recovered module source
 *
 * Module: Ambience (id 123)
 * Category: VISUALS
 * Original class: a.u6
 * Description: Changes the world's visual ambience
 *
 * Recovered surface: 40 field(s), 56 method(s).
 * Native core: 0 native declaration(s); no native methods.
 * Unrecovered bodies: 11.
 * Setting labels (and some string constants) came from the client's
 * encrypted constant pool; tables that could not be decrypted offline are
 * marked "encrypted option labels".
 */

package recovered.modules.visuals;

import java.time.LocalTime;
import java.time.ZoneId;
import java.util.List;
import org.jspecify.annotations.Nullable;

public class Ambience extends xC implements F5 {
    private final bZ selectSetting;
    private final ri modeEntry;
    private final ri modeEntry2;
    private final AG colorSetting;
    private final AR F;
    private final AU w;
    private final bZ selectSetting2;
    private final ri modeEntry3;
    private final ri modeEntry4;
    private final bZ selectSetting3;
    private final ri modeEntry5;
    private final ri modeEntry6;
    private final ri modeEntry7;
    private final ri modeEntry8;
    private final ri modeEntry9;
    private final ri modeEntry10;
    private final ri modeEntry11;
    private final bN sliderSetting;
    private final AU X;
    private final bZ selectSetting4;
    private final ri modeEntry12;
    private final ri modeEntry13;
    private final ri modeEntry14;
    private final ri modeEntry15;
    private final AU l;
    private final bZ selectSetting5;
    private final ri modeEntry16;
    private final ri modeEntry17;
    private final ri modeEntry18;
    private final AG colorSetting2;
    private final bJ sD;
    private final bN sliderSetting2;
    private final bN sliderSetting3;
    private final AQ modeSetting;
    private final AQ modeSetting2;
    private final AU G;
    private final e2 I;
    private final List<Hz> S;
    private final jO f;
    private long R;

    public Ambience() {
        // Body not recovered from the recovered class file.
    }

    public boolean f() {
        return this.G.F() && (this.modeEntry17.P() || this.modeEntry18.P());
    }

    public boolean b() {
        return this.G.F() && this.modeEntry16.P();
    }

    public boolean w() {
        return this.G.F() && this.modeEntry18.P();
    }

    private boolean Y(long param1) {
        return this.modeEntry17.P() || this.modeEntry18.P();
    }

    public boolean E() {
        // Body not recovered from the recovered class file.
        throw new UnsupportedOperationException("not recovered");
    }

    public void R() {
        super.R();
        this.R = this.K();
    }

    public void W() {
        super.W();
        if (an.L.B().j() != null) {
            this.I.F(an.L.B().j());
        }
        this.I.v();
        this.S.clear();
    }

    @EventHandler
    public void T(Yr var1) {
        this.I.v();
        this.S.clear();
    }

    @EventHandler
    public void Y(Y5 param1) {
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

    private void I(Object[] var1) {
        float var2;
        String[] var8;
        boolean var10;
        bT var11;
        long var23;
{
            boolean var7 = (Boolean)var1[4];
            long var5 = (Long)var1[2];
            C0D var4 = (C0D)var1[0];
            var2 = (Float)var1[3];
            pD var3 = (pD)var1[1];
            String[] var10000 = new String[0];
            s1 var9 = ia.N().R().k();
            var8 = var10000;
            var10 = this.modeEntry.P();
            if (var7) {
                var11 = var4.x(a2.C, a2.T(Fh.h(0 /* decoded:17351 */), var3), i3.o);
                float var12 = this.F.w();

                for (Hz var14 : this.S) {
                    if (1L > var23 || var8 != null) {
                        /* exit block */;
                    }

                    float var15 = var14.B.D();
                    mz var16 = BS.k(var14.o, var14.C, var2);
                    float var17 = this.F.l(var14.K);
                    var11.r(a2.B(var16, var9, -var17 / 2.0, -var17 / 2.0, 0.0, var17, var17), od.T.m(255.0F * var15 * var12));
                    if (var8 != null) {
                        break;
                    }
                }
            }

            var11 = var4.x(a2.L, a2.r(var3.h(KO.Z)).g(false), i3.o);
            if (-6428151744491742630L <= var23) {
            }
        }

        CPq var30;
{
            
                if (var10) {
                    var30 = a2.h;
                    /* exit block */;
                }

            var30 = a2.s;
        }

        CPq var24 = var30;

{
            
                if (var10) {
                    var30 = a2.n;
                    /* exit block */;
                }

            var30 = a2.c;
        }

        CPq var25 = var30;
        CFo var26 = new CFo(1.0, 0.0, 1.0, 0.0);

        for (Hz var28 : this.S) {
            float var29 = var28.B.D();
            mz var18 = BS.k(var28.o, var28.C, var2);
            mz var19 = BS.k(var28.F, var28.k, var2);
            CJ5 var20 = Cut.g(
                    new cI(var18.l, var18.W, var18.T), s1.V(cI.S, var19.l).I(s1.V(cI.p, var19.W)).I(s1.V(cI.n, var19.T)), new cI(var28.K, var28.K, var28.K)
                )
                .J();
            a2.r(var11, var24, var20, od.T.m(255.0F * var29 * 0.4F), var26);
            a2.r(var11, var25, var20, od.T.m(205.0F * var29), var26);
            if (var8 != null) {
                break;
            }
        }
    }

    @EventHandler
    public void y(Yo param1) {
        // Body not recovered from the recovered class file.
        throw new UnsupportedOperationException("not recovered");
    }

    public long K() {
        // Body not recovered from the recovered class file.
        throw new UnsupportedOperationException("not recovered");
    }

    private long C(Object[] var1) {
        long var2 = (Long)var1[1];
        String[] var10000 = new String[0];
        LocalTime var6 = LocalTime.now((ZoneId)var1[0]);
        int var7 = var6.getHour() * 0 /* decoded:7138 */ + var6.getMinute();
        long var8 = Math.round(var7 / 1440.0 * 24000.0) + 0 /* decoded:15545 */;
        String[] var5 = var10000;
        long var12 = var8;
        if (var5 == null) {
{
                long var10001 = 0 /* decoded:28169 */;
                if (var2 < 6412497084010308000L) {
                    var8 %= var10001;
                    if (var8 >= 0L) {
                        /* exit block */;
                    }

                    var12 = var8;
                }

                var8 = var12 + var10001;
            }

            var12 = var8;
        }

        return var12;
    }

    public bZ T() {
        return this.selectSetting;
    }

    public ri f() {
        return this.modeEntry;
    }

    public ri F() {
        return this.modeEntry2;
    }

    public AG u() {
        return this.colorSetting;
    }

    public AR R() {
        return this.F;
    }

    public AU E() {
        return this.w;
    }

    public bZ u() {
        return this.selectSetting2;
    }

    public ri M() {
        return this.modeEntry3;
    }

    public ri R() {
        return this.modeEntry4;
    }

    public bZ j() {
        return this.selectSetting3;
    }

    public ri U() {
        return this.modeEntry5;
    }

    public ri W() {
        return this.modeEntry6;
    }

    public ri G() {
        return this.modeEntry7;
    }

    public ri g() {
        return this.modeEntry8;
    }

    public ri E() {
        return this.modeEntry9;
    }

    public ri q() {
        return this.modeEntry10;
    }

    public ri u() {
        return this.modeEntry11;
    }

    public bN P() {
        return this.sliderSetting;
    }

    public AU x() {
        return this.X;
    }

    public bZ L() {
        return this.selectSetting4;
    }

    public ri m() {
        return this.modeEntry12;
    }

    public ri n() {
        return this.modeEntry13;
    }

    public ri p() {
        return this.modeEntry14;
    }

    public ri w() {
        return this.modeEntry15;
    }

    public AU w() {
        return this.l;
    }

    public bZ P() {
        return this.selectSetting5;
    }

    public ri e() {
        return this.modeEntry16;
    }

    public ri Y() {
        return this.modeEntry17;
    }

    public ri D() {
        return this.modeEntry18;
    }

    public AG v() {
        return this.colorSetting2;
    }

    public bJ X() {
        return this.sD;
    }

    public bN X() {
        return this.sliderSetting2;
    }

    public bN x() {
        return this.sliderSetting3;
    }

    public AQ H() {
        return this.modeSetting;
    }

    public AQ i() {
        return this.modeSetting2;
    }

    public AU y() {
        return this.G;
    }

    public e2 Q() {
        return this.I;
    }

    public List<Hz> m() {
        return this.S;
    }

    public jO c() {
        return this.f;
    }

    public long A() {
        return this.R;
    }

}
