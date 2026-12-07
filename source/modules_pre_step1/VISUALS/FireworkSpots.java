/*
 * Grim Client 5.0 - recovered module source
 *
 * Module: Firework Spots (id 98)
 * Category: VISUALS
 * Original class: a.up
 * Description: Marks locations where fireworks were used
 *
 * Recovered surface: 6 field(s), 5 method(s).
 * Native core: 0 native declaration(s); no native methods.
 * Unrecovered bodies: 2.
 * Setting labels (and some string constants) came from the client's
 * encrypted constant pool; tables that could not be decrypted offline are
 * marked "encrypted option labels".
 */

package recovered.modules.visuals;

import java.util.ArrayList;
import java.util.List;
import org.jspecify.annotations.Nullable;

public class FireworkSpots extends xC {
    private final bN sliderSetting;
    private final bN sliderSetting2;
    private final List<KE> L;
    private final Pw<Ld> r;
    private long k;
    @Nullable
    private mt D;

    public FireworkSpots() {
        // Module descriptor and settings.
        super(eu.B("Firework Spots", false, zO.Z));
        this.sliderSetting = new bN(this, N9.N(/* encrypted option labels */)).N(1.0).j(1.0).B(15.0).F(8.0).P(false /* decoded:24890 */);
        this.sliderSetting2 = new bN(this, N9.N(/* encrypted option labels */)).N(1.0).j(1.0).B(100.0).F(10.0);

        // Runtime state and callbacks.
        this.L = new ArrayList<>();
        this.r = Pw.U("<decoded:32423>");
    }

    public void W() {
        super.W();
        this.L.clear();
        this.r.A();
    }

    @EventHandler
    public void z(Y5 param1) {
        // Body not recovered from the recovered class file.
        throw new UnsupportedOperationException("not recovered");
    }

    @EventHandler
    public void O(JC param1) {
        // Body not recovered from the recovered class file.
        throw new UnsupportedOperationException("not recovered");
    }

    private mt o(Object[] var1) {
        long var2 = (Long)var1[0];
        String[] var10000 = new String[0];
        mt var5 = this.D;
        String[] var4 = var10000;

            if (var4 != null) {
                return var5;
            }

            if (var5 != null) {
                return var5;
            }

        var5 = new mt(ia.N().J().F(LC.M9));
        this.D = var5;
        return var5;
    }

}
