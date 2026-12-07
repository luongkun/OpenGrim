/*
 * Grim Client 5.0 — HUD widget (recovered source)
 *
 * Original class : a/Ua
 * Component      : InventoryPanel
 * Widget id      : 1016
 * Display label  : Inventory
 * Enabled        : true
 * Superclass     : a/UI (HUD widget base)
 *
 * Renders the 27 main inventory slots as a grid of item rows.  Slot 9..35 of
 * the player inventory is shown; empty slots are represented by the
 * {@code Pg.q} sentinel.  Like {@link ArmorPanel}, rows are cached in the
 * visual model and updated in place.
 *
 * Recovered from grim-client-5.0.jar (the shipped class files) and rewritten for
 * readability.  resolver scaffolding has been removed; names and behaviour are
 * preserved.
 *
 * Unrecovered: the original source obtained the slot count and the first slot
 * index from the encrypted integer table.  They are restored here as the
 * standard 27-slot main-inventory window starting at slot 9 (the constants
 * match the model's 27-entry list and the vanilla inventory layout).
 */

package a;

import java.util.ArrayList;
import java.util.List;
import org.jspecify.annotations.Nullable;

public class InventoryPanel
extends UI<cQ> {

    /** Slot count of the main inventory (27). */
    public static final int q = 27;

    /** First inventory slot rendered (hotbar starts at slot 0, main inventory at 9). */
    private static final int FIRST_SLOT = 9;

    /** Cached item rows. */
    private final List<CJY> W;

    public InventoryPanel() {
        super(1016, De.NB, "InventoryPanel", cQ::new);

        this.W = new ArrayList<CJY>(27);
    }

    @Override
    protected void C(cQ cQ2, @Nullable z1 z12, boolean bl) {
        List<Pg> slots = z12 == null ? List.of() : z12.j().t();
        float scale = ia.N().M().x(true);

        this.W.clear();

        for (int i = 0; i < q; ++i) {
            Pg stack = FIRST_SLOT + i < slots.size()
                    ? slots.get(FIRST_SLOT + i)
                    : Pg.q;

            float durability = stack.W() || z12 == null
                    ? 0.0f
                    : z12.F().Z(stack, scale);

            CJY cached = i < cQ2.u.K() ? cQ2.u.e(i) : null;
            CJY row = cached == null
                    ? CJY.W(i, stack, durability)
                    : cached.H(stack, durability);

            this.W.add(row);
        }

        cQ2.u.N(this.W, CJY::AR);
        cQ2.J(true);
    }

    public static void d(String[] stringArray) {
        // static table hook of the obfuscated class
    }

    public static String[] i() {
        return null;
    }
}
