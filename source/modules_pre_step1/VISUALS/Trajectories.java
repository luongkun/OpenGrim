/*
 * Grim Client 5.0 - recovered module source
 *
 * Module: Trajectories (id 87)
 * Category: VISUALS
 * Original class: a.UM
 * Description: Displays projected item trajectories
 *
 * Recovered surface: 7 field(s), 15 method(s).
 * Native core: 0 native declaration(s); no native methods.
 * Unrecovered bodies: 6.
 * Setting labels (and some string constants) came from the client's
 * encrypted constant pool; tables that could not be decrypted offline are
 * marked "encrypted option labels".
 */

package recovered.modules.visuals;

import java.util.ArrayList;
import java.util.List;
import org.jspecify.annotations.Nullable;

public class Trajectories extends xC implements F5 {
    private final AG colorSetting;
    private final AG colorSetting2;
    private final AG colorSetting3;
    private final AQ modeSetting;
    private final Wo[] q;
    private final List<mz> s;
    private final List<W5> O;

    public Trajectories() {
        // Module descriptor and settings.
        super(eu.B("Trajectories", false, zO.Z));
        this.colorSetting = new AG(this, N9.N(/* encrypted option labels */)).Y(_P.y().e().z());
        this.colorSetting2 = new AG(this, N9.N(/* encrypted option labels */)).Y(_P.y().e().z());
        this.colorSetting3 = new AG(this, N9.N(/* encrypted option labels */)).Y(_P.y().e().z().c(0.5));
        this.modeSetting = new AQ(this, N9.N(/* encrypted option labels */)).A(true);

        // Runtime state and callbacks.
        this.q = new Wo[]{new Wo(0L /* decoded key */, this), new Wo(0L /* decoded key */, this), new Wo(0L /* decoded key */, this)};
        this.s = new ArrayList<>();
        this.O = new ArrayList<>(2);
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

    private Pg c(Object[] param1) {
        // Body not recovered from the recovered class file.
        throw new UnsupportedOperationException("not recovered");
    }

    private boolean Z(Object[] param1) {
        // Body not recovered from the recovered class file.
        throw new UnsupportedOperationException("not recovered");
    }

    private void T(Object[] param1) {
        // Body not recovered from the recovered class file.
        throw new UnsupportedOperationException("not recovered");
    }

    private List E(Object[] param1) {
        // Body not recovered from the recovered class file.
        throw new UnsupportedOperationException("not recovered");
    }

    private boolean M(Object[] param1) {
        // Body not recovered from the recovered class file.
        throw new UnsupportedOperationException("not recovered");
    }

    private W5 r(Object[] var1) {
        SI var3 = (SI)var1[0];
        return var3.r().o(var3.h((Float)var1[1]).b(var3.f()));
    }

    private W5 h(Object[] var1) {
        return W5.u((mz)var1[0], 0.6, 0.6, 0.6);
    }

    private void w(Object[] var1) {
        BW.v((List)var1[0], this.colorSetting.C());
        BW.T((List)var1[1], this.colorSetting2.C(), this.colorSetting3.C(), (Boolean)this.modeSetting.f());
    }

    public AG e() {
        return this.colorSetting;
    }

    public AG r() {
        return this.colorSetting2;
    }

    public AG w() {
        return this.colorSetting3;
    }

    public AQ s() {
        return this.modeSetting;
    }

}
