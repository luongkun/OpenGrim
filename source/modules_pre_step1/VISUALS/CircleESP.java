/*
 * Grim Client 5.0 - recovered module source
 *
 * Module: Circle ESP (id 84)
 * Category: VISUALS
 * Original class: a.Uc
 * Description: Draws circles around selected entities
 *
 * Recovered surface: 15 field(s), 7 method(s).
 * Native core: 0 native declaration(s); no native methods.
 * Unrecovered bodies: 3.
 * Setting labels (and some string constants) came from the client's
 * encrypted constant pool; tables that could not be decrypted offline are
 * marked "encrypted option labels".
 */

package recovered.modules.visuals;

import java.util.List;
import org.jspecify.annotations.Nullable;

public class CircleESP extends xC implements F5 {
    private final AB boolSetting;
    private final AQ modeSetting;
    private final bN sliderSetting;
    private final bN sliderSetting2;
    private final AG colorSetting;
    private final bZ selectSetting;
    private final ri modeEntry;
    private final ri modeEntry2;
    private final bF keybindSetting;
    private final bZ selectSetting2;
    private final ri modeEntry3;
    private final ri modeEntry4;
    private final aZ c;
    private yR o;
    private String N;

    public CircleESP() {
        // Module descriptor and settings.
        super(eu.B("Circle ESP", false, zO.Z));
        this.boolSetting = new AB(this).G(true);
        this.modeSetting = new AQ(this, N9.N(/* encrypted option labels */)).A(true);
        this.sliderSetting = new bN(this, N9.N(/* encrypted option labels */)).N(0.1).j(0.5).B(5.0).F(1.0);
        this.sliderSetting2 = new bN(this, N9.N(/* encrypted option labels */)).N(1.0).j(10.0).B(40.0).F(20.0);
        this.colorSetting = new AG(this, N9.N(/* encrypted option labels */)).w(C0b.S(_P.y().e().z())).F(false);
        this.selectSetting = new bZ(this, N9.N(/* encrypted option labels */));
        this.modeEntry = new ri(this.selectSetting2, N9.N(/* encrypted option labels */));
        this.modeEntry2 = new ri(this.selectSetting2, N9.N(/* encrypted option labels */));
        this.keybindSetting = new bF(this, N9.N(/* encrypted option labels */)).M(0 /* decoded:30152 */).A("");
        this.selectSetting2 = new bZ(this, N9.N(/* encrypted option labels */)).u(1);
        this.modeEntry3 = new ri(this.selectSetting2, N9.N(/* encrypted option labels */));
        this.modeEntry4 = new ri(this.selectSetting2, N9.N(/* encrypted option labels */));

        // Runtime state and callbacks.
        this.c = aZ.T();
        this.N = "";
    }

    @EventHandler
    public void k(Y5 param1) {
        // Body not recovered from the recovered class file.
        throw new UnsupportedOperationException("not recovered");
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

    private List O(Object[] param1) {
        // Body not recovered from the recovered class file.
        throw new UnsupportedOperationException("not recovered");
    }

    private void q(Object[] var1) {
        ia.N().n().K((SI)var1[0], C0b.k(this.colorSetting.C()).m(), (Float)var1[2], (Float)var1[1]);
    }

    private void N(Object[] var1) {
        SI var5 = (SI)var1[0];
        int var6 = (Integer)var1[4];
        long var2 = (Long)var1[1];
        AY[] var10000 = new AY[0];
        mz var9 = var5.h((Float)var1[2]);
        double var10 = System.currentTimeMillis() % var6;
        AY[] var8 = var10000;
        double var12 = Math.sin(var10 / var6 * Math.PI) * var5.T();

{
            
                if (var8 == null) {
                    return;
                }

                if (!(Boolean)this.modeSetting.f()) {
                    /* exit block */;
                }

            var9 = var9.x(0.0, var12, 0.0);
        }

        ia.N().n().C(var9, (Float)var1[3], C0b.k(this.colorSetting.C()).m(), this.o);
    }

}
