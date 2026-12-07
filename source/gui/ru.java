/*
 * Grim Client 5.0 — recovered GUI source
 *
 * Original class : a/ru
 * Role           : ClientMenu body (category/module panel controller)
 * Confidence     : high
 *
 * The body of the ClientMenu.  It builds the category tabs, the module list,
 * the search box, the option rows and the context menu.  Layout is driven by
 * the widget factory (a/Uj); most of the actual painting/scroll logic lives in
 * native code, so the methods that remain as `native` below are the real
 * native entry points of the shipped class.
 *
 * Recovered from grim-client-5.0.jar (the shipped class files) and rewritten for
 * readability.  resolver/obfuscation/reflection scaffolding has been removed; field
 * and method names are preserved.
 */

package a;

import java.util.ArrayList;
import java.util.List;
import org.jspecify.annotations.Nullable;

public class ru {

    /** Category indices/ids (static option table). */
    public static int I;
    public static int c;
    public static int u;
    public static int Z;
    public static int V;
    public static int K;
    public static int o;
    public static int B;
    public static int T;

    /** Main window. */
    public final HO j;

    /** Category icon. */
    final Lu G;

    /** Header/page container. */
    final HO J;

    /** Category label slots. */
    final LA W;
    final LA P;
    final LA l;

    /** Module list. */
    final LM<MT> x;

    /** Value buttons (search mode / sort mode). */
    final L2<@Nullable Bt> N;
    final L2<@Nullable Bt> k;

    /** Text labels. */
    final LA Q;
    final LA d;

    /** Search field. */
    final nn S;

    /** Scroll pane. */
    final CES r;

    /** Category tab strip. */
    final tn X;

    /** Option/context menu host. */
    final we U;

    /** Page switch. */
    final fx b;

    /** Settings panel. */
    final iG h;

    /** Colour/preview panel. */
    final CE5 z;

    /** Footer/info bar. */
    final C06 R;

    /** Small icon. */
    final Lu C;

    /** Currently selected category index. */
    private int O;

    /** Currently hovered/selected module entry. */
    private @Nullable AY Y;

    /** Module entries. */
    private final List<xC> e;

    /** Module rows. */
    private final List<MT> A;

    /** Scroll offset. */
    private int t;

    /** Page index. */
    private int F;

    /** Two page containers (category pages). */
    private final b1[] f;

    /** Two page windows. */
    private final HO[] y;

    /** Per-page state (-1 = unset). */
    private final int[] w;

    /** Selected row/scroll positions. */
    private int s;
    private int a;

    /** Context menu. */
    private @Nullable yR p;

    /** Whether the body is closing. */
    private boolean q;

    /** Close callback installed by yJ. */
    private Runnable E;

    public ru(Uj uj) {
        this.O = 0;
        this.e = new ArrayList<xC>();
        this.A = new ArrayList<MT>();
        this.F = 0;
        this.f = new b1[2];
        this.y = new HO[2];
        this.w = new int[]{-1, -1};
        this.s = 0;
        this.a = 0;
        this.E = ru::lambda$new$0;

        this.j = uj.u(false);
        this.G = uj.d(0);
        this.J = uj.u(false);

        this.W = uj.O(0);
        this.P = uj.O(0);
        this.l = uj.O(0);
        this.x = uj.c(0);
        this.N = uj.w(null);
        this.Q = uj.O(0);
        this.d = uj.O(0);
        this.k = uj.w(null);

        this.S = new nn(uj);
        this.r = new CES(uj);
        this.X = new tn(uj);
        this.b = new fx(uj);
        this.U = new we(uj,
                (arg0, arg1) -> this.S(0L, arg0, arg1),
                this.b,
                arg0 -> this.m(0L, 0, arg0));
        this.C = uj.d(0);

        this.h = new iG(uj);
        this.h.M(() -> ru.lambda$new$1(0L));

        this.z = new CE5(uj);
        this.R = new C06(uj, uj.O(0), () -> ru.lambda$new$2(0L));

        this.r.l(() -> this.X.A());

        for (int i = 0; i < this.f.length; ++i) {
            this.f[i] = new b1(uj);
            this.f[i].b.D(arg0 -> this.s(0L, arg0));
            this.y[i] = uj.u(false);
        }
    }

    /** Installs the close callback used by the menu. */
    public native void f(Runnable var1);

    /** Resets the body to its default state. */
    public void P() {
        for (int i = 0; i < this.f.length; ++i) {
            this.y[i].B(false);
            this.w[i] = -1;
        }

        this.s = 0;
        this.S.v();
        this.r.d();
        this.X.G();
        this.U.S();
        this.z.l();

        this.O = 0;
        this.Y = null;
        this.A(new Object[0]);
        this.j.B(true);
    }

    /** Rebuilds labels/module rows from the current game state. */
    public native void O();

    /**
     * Per-frame refresh: updates the header/UID text, the search results, the
     * category tabs and the module list.
     */
    public void r() {
        this.J.B(true);

        // Profile/UID header.
        this.Q.W(Bm.C().lS());
        this.d.W("UID: " + Bm.C().mW());

        // Sync the filter controls with the current selection.
        this.N(new Object[]{0L, 0L});
        this.r.c(this.Q.X(), this.d.X(), (Bt)this.k.f());
        this.r.T();
        this.S.T();
        this.X.T();
        this.z.T();
        this.R.T();

        // Refresh category + module rows.
        for (int i = 0; i < this.A.size(); ++i) {
            MT row = this.A.get(i);
            xC entry = this.e.get(i);

            boolean active = entry.O() == this.O;

            MT updated = new MT(entry.Wk(), entry.WS(), entry.JK(), entry.JX(),
                    row.rF(), row.rQ(), row.r_(), active, entry.Wd());

            if (updated != row) {
                this.A.set(i, updated);
            }
        }

        this.x.N(this.A, MT::Wk);
    }

    private native void N(Object[] var1);

    /** Icon-returning helper.
     *  Renamed from the {@code Lu N(Object[])} overload; the void
     *  {@code N(Object[])} above is the one used by {@link #r()}. */
    native Lu NIcon(Object[] var1);

    /** Closes the body/screen. */
    public native void Y();

    private native void S(long var1, @Nullable xC var3, AY var4);

    private native void m(long var1, int var3, HS var4);

    private static native int m(Object[] var0);

    native void x(Object[] var1);

    native void M(Object[] var1);

    native void V(Object[] var1);

    b1 r(Object[] objectArray) {
        return this.f[0];
    }

    /** Page-container variant of {@code Y(Object[])}; renamed to keep the two
     *  {@code Y(Object[])} declarations from colliding. */
    native b1 YPage(Object[] var1);

    native HO H(Object[] var1);

    native HO L(Object[] var1);

    native void Y(Object[] var1);

    private native void Q(Object[] var1);

    private native void Z(Object[] var1);

    /** Whether the given page/category index is currently selected. */
    private boolean P(Object[] objectArray) {
        int index = (Integer)objectArray[0];
        return this.w[0] == index || this.w[1] == index;
    }

    private native int p(Object[] var1);

    native void E(Object[] var1);

    private native void s(long var1, AY var3);

    private native void A(Object[] var1);

    private native void S(Object[] var1);

    private native MT W(Object[] var1);

    private native @Nullable xC c(Object[] var1);

    private static native @Nullable zO U(Object[] var0);

    private native /* synthetic */ void lambda$options$1(int var1, long var2);

    private native /* synthetic */ void lambda$options$0(int var1);

    private static /* synthetic */ long lambda$new$2(long var0);

    private static /* synthetic */ Collection lambda$new$1(long var0);

    private static /* synthetic */ void lambda$new$0();
}
