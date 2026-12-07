/*
 * Grim Client 5.0 - recovered module source
 *
 * Module: Logout Spots (id 99)
 * Category: VISUALS
 * Original class: a.uO
 * Description: Marks locations where players logged out
 *
 * Recovered surface: 14 field(s), 11 method(s).
 * Native core: 0 native declaration(s); no native methods.
 * Unrecovered bodies: 6.
 * Setting labels (and some string constants) came from the client's
 * encrypted constant pool; tables that could not be decrypted offline are
 * marked "encrypted option labels".
 */

package recovered.modules.visuals;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.jspecify.annotations.Nullable;

public class LogoutSpots extends xC implements F5 {
    private final bN sliderSetting;
    private final AQ modeSetting;
    private final bZ selectSetting;
    private final ri modeEntry;
    private final ri modeEntry2;
    private final AG colorSetting;
    private final bN sliderSetting2;
    private final AQ modeSetting2;
    private final bE o;
    private final List<CEs> D;
    private final List<dH> J;
    private final Map<UUID, jo> n;
    private final Pw<Ld> U;
    private final aZ r;

    public LogoutSpots() {
        // Module descriptor and settings.
        super(eu.B("Logout Spots", false, zO.Z));
        this.sliderSetting = new bN(this, N9.N(/* encrypted option labels */)).N(1.0).j(0.0).B(100.0).F(5.0).P(false /* decoded:5872 */);
        this.modeSetting = new AQ(this, N9.N(/* encrypted option labels */)).A(false);
        this.selectSetting = new bZ(this, N9.N(/* encrypted option labels */));
        this.modeEntry = new ri(this.selectSetting, N9.N(/* encrypted option labels */));
        this.modeEntry2 = new ri(this.selectSetting, N9.N(/* encrypted option labels */));
        this.colorSetting = new AG(this, N9.N(/* encrypted option labels */)).w(od.T).F(false).m(false);
        this.sliderSetting2 = new bN(this, N9.N(/* encrypted option labels */)).N(0.1).j(0.1).B(3.0).F(2.8).P(false /* decoded:14158 */);
        this.modeSetting2 = new AQ(this, N9.N(/* encrypted option labels */)).A(true);

        // Runtime state and callbacks.
        this.o = new bE(this, N9.N(/* encrypted option labels */)).i(fS.NONE);
        this.D = new ArrayList<>();
        this.J = new ArrayList<>();
        this.n = new LinkedHashMap<>();
        this.U = Pw.L();
        this.r = aZ.I();
        this.sliderSetting2.P(this.modeSetting2::f);
    }

    public void R() {
        // Body not recovered from the recovered class file.
        throw new UnsupportedOperationException("not recovered");
    }

    public void W() {
        super.W();
        this.U.A();
    }

    @EventHandler
    public void h(Yr var1) {
        this.n.clear();
        this.D.clear();
        this.J.clear();
    }

    @EventHandler
    public void q(JC param1) {
        // Body not recovered from the recovered class file.
        throw new UnsupportedOperationException("not recovered");
    }

    @EventHandler
    public void p(Y5 param1) {
        // Body not recovered from the recovered class file.
        throw new UnsupportedOperationException("not recovered");
    }

    // Body not recovered.
    @Nullable
    public oD f(cC var1) {
        try {
            switch (gc.Q[var1.ordinal()]) {
                case 1:
                    return oD.R;
            }
        } catch (Pl var2) {
            throw a(var2);
        }

        return null;
    }

    // Body not recovered.
    public void x(cC var1, J var2, Dw var3) {
        String[] var6 = new String[0];
        int var14;
        int var10000 = var14 = this.k();

{
            int var15;
{
{
{
                        
                            if (var6 != null) {
                                /* exit block */;
                            }

                            if (var10000 != 0) {
                                /* exit block */;
                            }

                            if (var6 == null) {
                                /* exit block */;
                            }
                        
                    }

                    
                }

                var15 = var10000;

                    if (var6 != null) {
                        /* exit block */;
                    }
                
            }

while (true) {
                switch (var15 ^ var14 ^ 0 /* decoded:32649 */) {
                    case 0:
                        var10000 = this.n.isEmpty();
                        if (var6 == null) {
                            var14 = var10000;
                            if (var10000 != 0) {

                                    if (var6 == null) {
                                        break;
                                    }
                                
                            }

                            
                        }

                        var15 = var10000;
                        if (var6 != null) {
                            return;
                        }
                        break;
                    case 1:
                        /* exit block */;
                    case 2:
                        float var7 = var2.q();

                        od var10001;
                        CNW var10002;
{
                            
                                var26 = br.P();
                                var10001 = C0b.k(this.colorSetting.C());
                                if (this.modeEntry2.P()) {
                                    var10002 = CNW.C;
                                    /* exit block */;
                                }

                            var10002 = CNW.o;
                        }

                        float var10003;
{
                            
                                if (this.modeEntry2.P()) {
                                    var10003 = 0.5F;
                                    /* exit block */;
                                }

                            var10003 = 0.0F;
                        }

                        br var8 = var26.z(var10001, var10002, var10003);

                        for (jo var10 : this.n.values()) {
                            CEs var11 = var10.zi();
                            W5 var12 = var11.r();

                                if (!ia.N().R().O().y(var12.Z, var12.p, var12.c, var12.U, var12.I, var12.D) && var6 == null) {
                                    continue;
                                }

                            EY var13 = var10.lc();
                            var3.J(() -> var13.A(var8).m(var7, var11));
                            if (var6 != null) {
                                break;
                            }
                        }

                        return;
                    case 3:
                        return;
                    default:
                        throw null;
                }
            }
        }

            ;
        
    }

    private void c(Object[] param1) {
        // Body not recovered from the recovered class file.
        throw new UnsupportedOperationException("not recovered");
    }

    @EventHandler
    public void Z(Yh param1) {
        // Body not recovered from the recovered class file.
        throw new UnsupportedOperationException("not recovered");
    }

    private void E(Object[] param1) {
        // Body not recovered from the recovered class file.
        throw new UnsupportedOperationException("not recovered");
    }

}
