/*
 * Grim Client 5.0 - recovered module source
 *
 * Module: Trap ESP (id 140)
 * Category: VISUALS
 * Original class: a.Ul
 * Description: Highlights potential player trap locations
 *
 * Recovered surface: 17 field(s), 9 method(s).
 * Native core: 0 native declaration(s); no native methods.
 * Unrecovered bodies: 4.
 * Setting labels (and some string constants) came from the client's
 * encrypted constant pool; tables that could not be decrypted offline are
 * marked "encrypted option labels".
 */

package recovered.modules.visuals;

import java.util.ArrayList;
import java.util.List;

public class TrapESP extends xC {
    private final bu groupSetting;
    private final rR groupOption;
    private final rR groupOption2;
    private final rR groupOption3;
    private final rR groupOption4;
    private final rR groupOption5;
    private final rR groupOption6;
    private final rR groupOption7;
    private final rR groupOption8;
    private final rR groupOption9;
    private final bN sliderSetting;
    private final bN sliderSetting2;
    private final bN sliderSetting3;
    private final List<Iw> q;
    private final zJ k;
    private final Pw<FN> N;
    private long F;

    public TrapESP() {
        // Module descriptor and settings.
        super(eu.B("Trap ESP", false, zO.Z));
        this.groupSetting = new bu(this, N9.N(/* encrypted option labels */));
        this.groupOption = new rR(this.groupSetting, N9.N(/* encrypted option labels */)).O();
        this.groupOption2 = new rR(this.groupSetting, N9.N(/* encrypted option labels */)).O();
        this.groupOption3 = new rR(this.groupSetting, N9.N(/* encrypted option labels */));
        this.groupOption4 = new rR(this.groupSetting, N9.N(/* encrypted option labels */));
        this.groupOption5 = new rR(this.groupSetting, N9.N(/* encrypted option labels */)).O();
        this.groupOption6 = new rR(this.groupSetting, N9.N(/* encrypted option labels */)).O();
        this.groupOption7 = new rR(this.groupSetting, N9.N(/* encrypted option labels */)).O();
        this.groupOption8 = new rR(this.groupSetting, N9.N(/* encrypted option labels */)).O();
        this.groupOption9 = new rR(this.groupSetting, N9.N(/* encrypted option labels */));
        this.sliderSetting = new bN(this, N9.N(/* encrypted option labels */)).N(1.0).j(1.0).B(100.0).F(6.0);
        this.sliderSetting2 = new bN(this, N9.N(/* encrypted option labels */)).N(1.0).j(8.0).B(32.0).F(16.0);
        this.sliderSetting3 = new bN(this, N9.N(/* encrypted option labels */)).N(1.0).j(1.0).B(128.0).F(100.0).P(false /* decoded:5890 */);

        // Runtime state and callbacks.
        this.q = new ArrayList<>();
        this.k = new zJ();
        this.N = Pw.c("<decoded:27978>", P_.L, FN::new);
        
    }

    public void W() {
        super.W();
        this.d(new Object[0]);
    }

    @EventHandler
    public void Q(Yr var1) {
        this.d(new Object[0]);
    }

    @EventHandler
    public void z(Y5 param1) {
        // Body not recovered from the recovered class file.
        throw new UnsupportedOperationException("not recovered");
    }

    private void j(Object[] var1) {
        long var2 = (Long)var1[0];
        AY[] var10000 = new AY[0];
        mz var5 = an.L.B().f();
        float var6 = this.sliderSetting.s();
        this.N.f();
        AY[] var4 = var10000;

        for (Iw var8 : this.q) {
            do {
                var10000 = var4;
                mz var9 = var8.Y;
                FN var10 = (FN)this.N.W(var8.l, var9);

                    LA var10001 = var10.f;
                    if (1L < var2) {
                        var10.f.M(Math.round(var5.F(var9)) + "m");
                        if (var10000 == null) {
                            return;
                        }

                        var10.y.M(String.valueOf(var8.Q));
                        var10000 = var4;
                        var10.a.T(Math.min(v_.e(var8.Q, 0.0F, var6), 1.0F));
                        var10001 = var10.X;
                    }

                    var10001.M(Math.round(var9.l) + " " + Math.round(var9.W) + " " + Math.round(var9.T));
                    if (var10000 != null) {
                        break;
                    }
                
            } while (0L > var2);
            break;
        }

        this.N.L();
    }

    private void d(Object[] var1) {
        this.q.clear();
        this.k.m();
        this.N.A();
    }

    private boolean p(long param1, i9 param3) {
        // Body not recovered from the recovered class file.
        throw new UnsupportedOperationException("not recovered");
    }

    private boolean Q(int param1, byte param2, int param3, SI param4) {
        // Body not recovered from the recovered class file.
        throw new UnsupportedOperationException("not recovered");
    }

    private List H(Object[] param1) {
        // Body not recovered from the recovered class file.
        throw new UnsupportedOperationException("not recovered");
    }

}
