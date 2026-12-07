/*
 * Grim Client 5.0 — HUD widget (recovered source)
 *
 * Original class : a/Ui
 * Component      : TargetCard
 * Widget id      : 1008
 * Display label  : Target Hud
 * Enabled        : true
 * Superclass     : a/UI (HUD widget base)
 *
 * Target HUD card.  The card can either follow the combat module's locked
 * target ("Follow Target") or the entity under the crosshair ("Look"), and it
 * displays health, armour and a small animated player preview.
 *
 * Recovered from grim-client-5.0.jar (the shipped class files) and rewritten for
 * readability.  resolver scaffolding has been removed; names and behaviour are
 * preserved.
 *
 * Unrecovered: {@code z(...)} (health/armour row builder) failed to
 * decompile; its signature and call site are kept.
 */

package a;

public class TargetCard
extends UI<dP> {

    /** "Look" toggle: use the crosshair entity when no target is locked. */
    private final AQ e;

    /** "Follow Target" toggle: keep showing the last locked target. */
    private final AQ D;

    /** "Health Format" option group. */
    private final bZ Y;

    /** "Absolute" health mode. */
    private final ri J;

    /** "Percentage" health mode. */
    private final ri S;

    /** "Armor Display Mode" option group. */
    private final bZ E;

    /** "None" armour mode. */
    private final ri M;

    /** "Value" armour mode (selected by default). */
    private final ri T;

    /** "Icon" armour mode. */
    private final ri r;

    /** Preview animation. */
    private final ZE I;

    /** Animated preview scale. */
    private final Le i;

    /** Cached preview model. */
    private N3<GY> Q;

    /** Whether the preview model has been created. */
    private boolean W;

    public TargetCard() {
        super(1008, De.NI, "TargetCard", dP::new);

        this.e = new AQ(this, "Look").A(true);
        this.D = new AQ(this, "Follow Target");

        this.Y = new bZ(this, "Health Format");
        this.J = new ri(this.Y, "Absolute");
        this.S = new ri(this.Y, "Percentage");

        this.E = new bZ(this, "Armor Display Mode");
        this.M = new ri(this.E, "None").a();
        this.T = new ri(this.E, "Value");
        this.r = new ri(this.E, "Icon");

        this.I = new ZE();
        this.i = this.I.X(0.0f);
    }

    @Override
    protected void X(dP dP2, z1 z12, boolean bl) {
        zr target = M(z12, bl);
        boolean visible = this.p() && this.D.f() && target != null;

        // Fade the preview in/out.
        float opacity = visible ? 1.0f : 0.0f;
        this.i.s(opacity, O);

        if (!visible) {
            if (this.Q != null) {
                this.Q = null;
            }
            dP2.J(false);
            return;
        }

        N3<GY> preview = this.d(target);
        if (preview != null) {
            preview.Z(_P.x().u());
        }

        if (target != null) {
            dP2.c.X(this.z(target, z12));          // health / armour rows
        }

        dP2.J(true);

        if (preview != null) {
            preview.o();
        }
    }

    /**
     * Resolves the target to display.
     *
     * <p>Order: the combat module's locked target; the crosshair player when
     * "Look" is enabled; the local player in preview mode.</p>
     */
    private zr M(z1 z12, boolean preview) {
        hD combat = _P.w().m(hD.class);

        if (combat.L() && combat.z() != null) {
            return combat.z();
        }

        zr crosshair = _P.l().N();
        if (crosshair != null) {
            return this.e.f() ? crosshair : null;
        }

        return preview && this.e.f() ? z12 : null;
    }

    /**
     * Lazily creates the animated player preview model.
     */
    private N3 d(zr target) {
        if (this.Q == null) {
            HUD hud = _P.x();
            if (!this.W) {
                hud.T().K(Xy.s, GY::new);
                this.W = true;
            }
            this.Q = _P.U().z(hud.o(), "target_preview", GY.class, jR.e);
        }
        return this.Q;
    }

    /** Health/armour rows for the card. */
    private L3 z(zr target, z1 z12) {
        // Unrecovered body: the decompiler could not structure this method.  The original
        // built the L3 row list from the target's health and armour values,
        // respecting the J/S (health format) and M/T/r (armour mode) options.
        return null;
    }
}
