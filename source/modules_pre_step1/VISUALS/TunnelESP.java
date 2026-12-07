/*
 * Grim Client 5.0 - recovered module source
 *
 * Module: Tunnel ESP (id 180)
 * Category: VISUALS
 * Original class: a.UA
 * Description: Highlights tunnels and shafts dug by players
 *
 * Recovered surface: 16 field(s), 12 method(s).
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

public class TunnelESP extends xC implements F5 {
    private final bu groupSetting;
    private final rR groupOption;
    private final rR groupOption2;
    private final rR groupOption3;
    private final rR groupOption4;
    private final bN sliderSetting;
    private final bJ Z;
    private final bN sliderSetting2;
    private final AG colorSetting;
    private final AG colorSetting2;
    private final AQ modeSetting;
    private final CQ<List<vh>> I;
    private final CN_ V;
    private final List<W5> k;
    private final List<W5> a;
    private int o;

    public TunnelESP() {
        // Module descriptor and settings.
        super(eu.B("Tunnel ESP", false, zO.Z));
        this.groupSetting = new bu(this, N9.N(/* encrypted option labels */));
        this.groupOption = new rR(this.groupSetting, N9.N(/* encrypted option labels */)).O();
        this.groupOption2 = new rR(this.groupSetting, N9.N(/* encrypted option labels */)).O();
        this.groupOption3 = new rR(this.groupSetting, N9.N(/* encrypted option labels */)).O();
        this.groupOption4 = new rR(this.groupSetting, N9.N(/* encrypted option labels */)).O();
        this.sliderSetting = new bN(this, N9.N(/* encrypted option labels */)).N(1.0).j(3.0).B(32.0).F(6.0).P(c);
        this.sliderSetting2 = new bN(this, N9.N(/* encrypted option labels */)).N(8.0).j(16.0).B(512.0).F(128.0).P(c);
        this.colorSetting = new AG(this, N9.N(/* encrypted option labels */)).w(od.g(255.0F, 72.0F, 72.0F)).F(false);
        this.colorSetting2 = new AG(this, N9.N(/* encrypted option labels */)).w(od.g(255.0F, 170.0F, 40.0F)).F(false);
        this.modeSetting = new AQ(this, N9.N(/* encrypted option labels */)).A(true);

        // Runtime state and callbacks.
        this.Z = new bJ(this, N9.N(/* encrypted option labels */)).O(1.0).E(-64.0).S(320.0).h(-64.0, 320.0);
        this.I = new CQ(0 /* decoded:20023 */);
        this.V = new CN_(new CJS(new wH()), this.I);
        this.k = new ArrayList<>();
        this.a = new ArrayList<>();
    }

    public void R() {
        super.R();
        _P.F().S(this.V);
        this.o = 0 /* decoded:32213 */;
    }

    public void W() {
        super.W();
        _P.F().t(this.V);
        this.l(new Object[]{var3});
    }

    private void l(Object[] var1) {
        long var2 = (Long)var1[0];
        this.k.clear();
        this.a.clear();
        this.o = 0 /* decoded:32213 */;
    }

    @EventHandler
    public void y(Yr var1) {
        this.l(new Object[]{var4});
    }

    @EventHandler
    public void H(Ya var1) {
        this.l(new Object[]{var4});
    }

    @EventHandler
    public void c(Y5 param1) {
        // Body not recovered from the recovered class file.
        throw new UnsupportedOperationException("not recovered");
    }

    @Nullable
    public oD f(cC var1) {
        try {
            if (var1 == cC.A) {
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

    private void Z(Object[] param1) {
        // Body not recovered from the recovered class file.
        throw new UnsupportedOperationException("not recovered");
    }

    // Body not recovered.
    private boolean K(Object[] var1) {
        long var3 = (Long)var1[1];

        try {
            switch (aL.c[((vh)var1[0]).Td().ordinal()]) {
                case 1:
                    return this.groupOption.P();
                case 2:
                    return this.groupOption2.P();
                case 3:
                    return this.groupOption3.P();
                case 4:
                    return this.groupOption4.P();
                default:
                    throw new MatchException(null, null);
            }
        } catch (MatchException var5) {
            throw N9.N(/* encrypted option labels */);
        }
    }

    // Body not recovered.
    private static boolean N(Object[] var0) {
        long var2 = (Long)var0[0];

        try {
            switch (aL.c[((vh)var0[1]).Td().ordinal()]) {
                case 1:
                case 2:
                    return true;
                case 3:
                case 4:
                    return false;
                default:
                    throw new MatchException(null, null);
            }
        } catch (MatchException var4) {
            throw N9.N(/* encrypted option labels */);
        }
    }

}
