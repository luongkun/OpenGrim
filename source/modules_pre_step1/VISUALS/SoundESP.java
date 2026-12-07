/*
 * Grim Client 5.0 - recovered module source
 *
 * Module: Sound ESP (id 85)
 * Category: VISUALS
 * Original class: a.U8
 * Description: Highlights locations of nearby sounds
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

public class SoundESP extends xC {
    private final bN sliderSetting;
    private final bN sliderSetting2;
    private final bN sliderSetting3;
    private final List<j5> q;
    private final Pw<Ld> r;
    private long s;

    public SoundESP() {
        // Module descriptor and settings.
        super(eu.B("Sound ESP", false, zO.Z));
        this.sliderSetting = new bN(this, N9.N(/* encrypted option labels */)).N(1.0).j(1.0).B(15.0).F(8.0).P(false /* decoded:31323 */);
        this.sliderSetting2 = new bN(this, N9.N(/* encrypted option labels */)).N(1.0).j(1.0).B(100.0).F(10.0);
        this.sliderSetting3 = new bN(this, N9.N(/* encrypted option labels */)).N(1.0).j(1.0).B(128.0).F(32.0).P(false /* decoded:4978 */);

        // Runtime state and callbacks.
        this.q = new ArrayList<>();
        this.r = Pw.U("<decoded:31571>");
    }

    public void W() {
        super.W();
        this.q.clear();
        this.r.A();
    }

    @EventHandler
    public void Z(YI param1) {
        // Body not recovered from the recovered class file.
        throw new UnsupportedOperationException("not recovered");
    }

    @EventHandler
    public void P(Y5 param1) {
        // Body not recovered from the recovered class file.
        throw new UnsupportedOperationException("not recovered");
    }

    private static String f(Object[] var0) {
        long var2 = (Long)var0[0];
        return v_.F(
            ((Iz)var0[1])
                .kF()
                .E()
                .replace(0 /* decoded:23230 */, 0 /* decoded:23748 */)
                .replace(0 /* decoded:8148 */, 0 /* decoded:23748 */)
        );
    }

}
