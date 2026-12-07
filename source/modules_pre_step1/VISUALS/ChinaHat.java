/*
 * Grim Client 5.0 - recovered module source
 *
 * Module: China Hat (id 122)
 * Category: VISUALS
 * Original class: a.uj
 * Description: Renders a hat above your player
 *
 * Recovered surface: 7 field(s), 12 method(s).
 * Native core: 0 native declaration(s); no native methods.
 * Unrecovered bodies: 1.
 * Setting labels (and some string constants) came from the client's
 * encrypted constant pool; tables that could not be decrypted offline are
 * marked "encrypted option labels".
 */

package recovered.modules.visuals;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.jspecify.annotations.Nullable;

public class ChinaHat extends xC implements F5 {
    private final bu groupSetting;
    private final rR groupOption;
    private final rR groupOption2;
    private final AG colorSetting;
    private final AR R;
    private final jO O;
    private final List<l9> v;

    public ChinaHat() {
        // Module descriptor and settings.
        super(eu.B("China Hat", false, zO.Z));
        this.groupSetting = new bu(this, N9.N(/* encrypted option labels */));
        this.groupOption = new rR(this.groupSetting, N9.N(/* encrypted option labels */)).O();
        this.groupOption2 = new rR(this.groupSetting, N9.N(/* encrypted option labels */));
        this.colorSetting = new AG(this, N9.N(/* encrypted option labels */)).Y(_P.y().e().z());

        // Runtime state and callbacks.
        this.R = new AR(this, () -> false);
        this.O = new jO();
        this.v = new ArrayList<>();
        this.R.P(false);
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

    private void b(Object[] var1) {
        long var4 = (Long)var1[2];
        String[] var10000 = new String[0];
        Iterator var8 = ((List)var1[0]).iterator();
        String[] var7 = var10000;

        while (var8.hasNext()) {
            l9 var9 = (l9)var8.next();
            T5.O(var9.Bj(), var9.BM(), var9.r1(), (pD)var1[1], (f_)var1[3]);
            if (var7 != null) {
                break;
            }
        }
    }

    public void M(LI var1, LI var2, float var3) {
        this.v.add(new l9(var1, var2, var3));
    }

    public bu M() {
        return this.groupSetting;
    }

    public rR C() {
        return this.groupOption;
    }

    public rR o() {
        return this.groupOption2;
    }

    public AG K() {
        return this.colorSetting;
    }

    public AR O() {
        return this.R;
    }

    public jO S() {
        return this.O;
    }

    public List<l9> E() {
        return this.v;
    }

}
