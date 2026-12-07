/*
 * Grim Client 5.0 - recovered module source
 *
 * Module: 2D ESP (id 158)
 * Category: VISUALS
 * Original class: a.Ur
 * Description: Displays 2D target boxes through walls
 *
 * Recovered surface: 4 field(s), 11 method(s).
 * Native core: 0 native declaration(s); no native methods.
 * Unrecovered bodies: 4.
 * Setting labels (and some string constants) came from the client's
 * encrypted constant pool; tables that could not be decrypted offline are
 * marked "encrypted option labels".
 */

package recovered.modules.visuals;

import java.util.Iterator;
import java.util.List;
import org.jspecify.annotations.Nullable;

public class TwoDESP extends xC implements F5 {
    private final AB boolSetting;
    private final Aj N;
    private final bX o;
    private final QI I;

    public TwoDESP() {
        // Module descriptor and settings.
        super(eu.B("2D ESP", false, zO.Z));
        this.boolSetting = new AB(this).U(true).G(true).p(true);

        // Runtime state and callbacks.
        this.N = new Aj(this, N9.N(/* encrypted option labels */));
        this.o = (bX)new bX(this, N9.N(/* encrypted option labels */)).P(() -> false);
        this.I = new QI();
        this.N.x(this.o);
    }

    @EventHandler
    public void q(Yo param1) {
        // Body not recovered from the recovered class file.
        throw new UnsupportedOperationException("not recovered");
    }

    @EventHandler
    public void y(Yr var1) {
        xe.M();
        x9.Q();
    }

    @EventHandler
    public void h(Yl var1) {
        xe.M();
        x9.Q();
    }

    @EventHandler
    public void j(YQ param1) {
        // Body not recovered from the recovered class file.
        throw new UnsupportedOperationException("not recovered");
    }

    @Nullable
    public oD f(cC var1) {
        try {
            if (var1 == cC.W) {
                return oD.r;
            }
        } catch (Pl var2) {
            throw a(var2);
        }

        return null;
    }

    public void x(cC var1, J var2, Dw var3) {
        AY[] var10 = new AY[0];

        try {
            if (!this.k()) {
                return;
            }
        } catch (Throwable var27) {
            throw N9.N(/* encrypted option labels */);
        }

        xe.a();
        _F var11 = var3.k();
        float var12 = var11.i();
        ea var13 = ea.W(var11);

        try {
            Iterator var14 = var2.X().iterator();

while (true) {
                Iterator var10000 = var14;

                do {
                    if (!var10000.hasNext()) {
                        /* exit block */;
                    }

                    var10000 = var14;
                } while (var10 == null);

                O3 var15 = (O3)var14.next();

                try {
                    if (var10 == null) {
                        return;
                    }

                    if (!this.boolSetting.f(var15)) {
                        continue;
                    }
                } catch (Throwable var22) {
                    throw N9.N(/* encrypted option labels */);
                }

                SI var17 = var15.S();

{
                    try {
                        var29 = var17;
                        if (var10 == null) {
                            /* exit block */;
                        }

                        if (!(var17 instanceof CEs)) {
                            continue;
                        }
                    } catch (Throwable var25) {
                        throw N9.N(/* encrypted option labels */);
                    }

                    var29 = var17;
                }

                CEs var16 = (CEs)var29;

                try {
                    if (x9.K(var16) && var10 != null) {
                        continue;
                    }
                } catch (Throwable var24) {
                    throw N9.N(/* encrypted option labels */);
                }

                Object[] var10005 = new Object[]{null, var16, var12};
                var10005[0] = var8;
                Ra var28 = this.X(var10005);

                try {
                    if (var28 == null && var10 != null) {
                        continue;
                    }
                } catch (Throwable var23) {
                    throw N9.N(/* encrypted option labels */);
                }

                db var30 = _P.x();
                boolean var10001 = var15.d();
                Object[] var10004 = new Object[]{null, var6};
                var10004[0] = var10001;
                List var18 = var30.n(F(var10004));
                fC.u(var11, var28, var16, var18, false);
                if (var10 == null) {
                    break;
                }
            }
        } catch (Throwable var26) {
            try {
                if (var10 == null || var13 == null) {
                    throw var26;
                }
            } catch (Throwable var20) {
                throw N9.N(/* encrypted option labels */);
            }

            try {
                var13.close();
            } catch (Throwable var19) {
                var26.addSuppressed(var19);
            }

            throw var26;
        }

        ea var31;
{
            try {
                var31 = var13;
                if (var10 == null) {
                    /* exit block */;
                }

                if (var13 == null) {
                    return;
                }
            } catch (Throwable var21) {
                throw N9.N(/* encrypted option labels */);
            }

            var31 = var13;
        }

        var31.close();
    }

    @Nullable
    private Ra X(Object[] var1) {
        CEs var2 = (CEs)var1[1];
        float var3 = (Float)var1[2];
        long var4 = (Long)var1[0];
        AY[] var10000 = new AY[0];
        Ra var9 = ia.N().i().K(var2, var3);
        AY[] var8 = var10000;

            if (var8 == null) {
                return var9;
            }

            if (var9 != null) {
                return var9;
            }

        Object[] var10005 = new Object[]{null, null, var3};
        var10005[1] = var6;
        var10005[0] = var2;
        return this.g(var10005);
    }

    @Nullable
    private Ra g(Object[] param1) {
        // Body not recovered from the recovered class file.
        throw new UnsupportedOperationException("not recovered");
    }

    private boolean r(Object[] param1) {
        // Body not recovered from the recovered class file.
        throw new UnsupportedOperationException("not recovered");
    }

    private static nx F(Object[] var0) {
        long var1 = (Long)var0[1];
        boolean var3 = (Boolean)var0[0];

            if (var3) {
                return nx.W;
            }

        return nx.j;
    }

}
