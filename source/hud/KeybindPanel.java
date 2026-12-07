/*
 * Grim Client 5.0 — HUD widget (recovered source)
 *
 * Original class : a/Uz
 * Component      : KeybindPanel
 * Widget id      : 1013
 * Display label  : Keybinds
 * Enabled        : true
 * Superclass     : a/UI (HUD widget base)
 *
 * Keybind overlay.  Shows every module bind (and, optionally, only the active
 * ones) with its key, an animated press flash and a configurable
 * active/inactive colour.
 *
 * Recovered from grim-client-5.0.jar (the shipped class files) and rewritten for
 * readability.  resolver scaffolding has been removed; names and behaviour are
 * preserved.
 */

package a;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public class KeybindPanel
extends UI<cs> {

    /** Per-widget model refresh helper. */
    private final OD C;

    /** "Only Active" toggle. */
    private final AQ b;

    /** "Dynamic Color" toggle. */
    private final AQ G;

    /** "Hide Mode Icon" toggle. */
    private final AQ A;

    /** Colour used for enabled modules. */
    private final AG O;

    /** Colour used for disabled modules. */
    private final AG M;

    /** Colour for the "enabled" state (kept as a palette pair). */
    private final Kv W;

    /** Colour for the "disabled" state. */
    private final Kv q;

    /** Rendered rows. */
    private final List<nY> c;

    /** Per-bind press animation, keyed by module identity. */
    private final Map<v4, ft> r;

    /** Module bind list, rebuilt when the player changes. */
    private List<nH> B;

    /** Player identity hash used by the last rebuild. */
    private long k;

    /** Static string backing {@link #E()}. */
    private static String I;

    /** Sentinel "no player" hash. */
    private static final long p = -1L;

    public KeybindPanel() {
        super(1013, De.Nz, "KeybindPanel", cs::new);

        this.C = new OD(this, false);

        this.b = new AQ(this, "Only Active").A(true);
        this.G = new AQ(this, "Dynamic Color").A(true);
        this.A = new AQ(this, "Hide Mode Icon").A(false);

        this.O = new AG(this, "Enabled Color").w(Kf.I);
        this.M = new AG(this, "Disabled Color").w(Kf.G);

        this.W = new Kv();
        this.q = new Kv();

        this.c = new ArrayList<nY>();
        this.r = new IdentityHashMap<v4, ft>();

        this.B = List.of();
        this.k = p;

        // "Dynamic Color" and the colour pickers are only meaningful when
        // "Only Active" is off (active-only mode uses the fixed accent).
        this.G.P(() -> !this.b.f());
        this.O.P(() -> !(this.G.f() && this.b.f()));
        this.M.P(() -> !(this.G.f() && this.b.f()));
    }

    @Override
    protected void X(cs cs2, @Nullable z1 z12, boolean bl) {
        this.C.Q(cs2);

        cs2.M.B(this.A.f());

        b();   // rebuild the module list if the player changed

        boolean onlyActive = this.b.f();
        boolean dynamic = this.G.f();

        this.c.clear();

        for (nH bind : this.B) {
            boolean visible = bind.U(onlyActive) || onlyActive;
            if (!visible) {
                continue;
            }

            Kv palette = bind.z() ? this.W : this.q;
            ft animation = this.r.computeIfAbsent(bind.uk(), key -> new ft());

            this.c.add(animation.I(
                    bind.uk(),
                    bind.BA(),
                    palette.C().k,
                    palette.C().O));
        }

        cs2.f.c(this.c, nY::D5);
        cs2.f(!this.c.isEmpty(), bl);
    }

    /**
     * Rebuilds {@link #B} when the local player changes.
     *
     * <p>Rows are sorted by rendered width so the panel does not jump while
     * scrolling; width = module name + bind label + fixed icon/gap.</p>
     */
    private void b() {
        long hash = v4.w();
        if (this.k == hash) {
            return;
        }

        wi font = Gp.A.M(14.0f);

        this.B = nH.P(_P.w().L().values())
                .stream()
                .sorted(Comparator.comparingDouble(bind ->
                        font.G(bind.uk().G().Y()) + font.w(bind.BA()) + 62.0f))
                .toList();

        this.r.clear();
        this.k = hash;
    }

    private static /* synthetic */ ft lambda$update$0(v4 key) {
        return new ft();
    }

    public static void f(String string) {
        I = string;
    }

    public static String E() {
        return I;
    }
}
