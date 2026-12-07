/*
 * Grim Client 5.0 - recovered module source
 *
 * Module: Target ESP (id 83)
 * Category: VISUALS
 * Original class: a.Uk
 * Description: Highlights the currently selected target
 *
 * Recovered surface: 21 field(s), 30 method(s).
 * Native core: 0 native declaration(s); no native methods.
 * Unrecovered bodies: 3.
 * Setting labels (and some string constants) came from the client's
 * encrypted constant pool; tables that could not be decrypted offline are
 * marked "encrypted option labels".
 */

package recovered.modules.visuals;

import org.jspecify.annotations.Nullable;

public class TargetESP extends xC implements F5 {
    private final AG colorSetting;
    private final bZ selectSetting;
    private final rs l;
    private final rd n;
    private final rj L;
    private final rf u;
    private final rp v;
    private final r_ f;
    private final r_ q;
    private final r_ X;
    private final r_ o;
    private final r7 r;
    private final bN sliderSetting;
    private final AQ modeSetting;
    private final AQ modeSetting2;
    private final AR O;
    private final An w;
    private final AZ z;
    private zr h;
    private zr J;
    private static String[] a;

    public TargetESP() {
        // Body not recovered from the recovered class file.
    }

    public void W() {
        super.W();
        this.z.i();
        this.h = null;
    }

    @EventHandler
    public void s(Yr var1) {
        this.z.i();
        this.h = null;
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

    private static zr l(Object[] var0) {
        boolean var1 = (Boolean)var0[0];
        long var2 = (Long)var0[1];
        String[] var10000 = new String[0];
        zr var7 = _P.l().N();
        String[] var6 = var10000;

{
            
                if (var6 != null) {
                    return var7;
                }

                if (var7 == null) {
                    /* exit block */;
                }

            return var7;
        }

            if (var1) {
                return C(new Object[]{var4});
            }

        return null;
    }

    private static zr C(Object[] param0) {
        SI entity = an.L.B().s();
        return entity instanceof zr ? (zr) entity : null;
    }

    private r6 j(Object[] var1) {
        return (r6)this.selectSetting.f();
    }

    public AG o() {
        return this.colorSetting;
    }

    public bZ J() {
        return this.selectSetting;
    }

    public rs r() {
        return this.l;
    }

    public rd Z() {
        return this.n;
    }

    public rj o() {
        return this.L;
    }

    public rf Q() {
        return this.u;
    }

    public rp l() {
        return this.v;
    }

    public r_ c() {
        return this.f;
    }

    public r_ L() {
        return this.q;
    }

    public r_ u() {
        return this.X;
    }

    public r_ I() {
        return this.o;
    }

    public r7 Z() {
        return this.r;
    }

    public bN c() {
        return this.sliderSetting;
    }

    public AQ H() {
        return this.modeSetting;
    }

    public AQ v() {
        return this.modeSetting2;
    }

    public AR V() {
        return this.O;
    }

    public An u() {
        return this.w;
    }

    public AZ b() {
        return this.z;
    }

    public zr L() {
        return this.h;
    }

    public zr E() {
        return this.J;
    }

    public static void n(String[] var0) {
        a = var0;
    }

    public static String[] d() {
        return a;
    }

}
