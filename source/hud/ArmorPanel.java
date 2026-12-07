/*
 * Grim Client 5.0 — HUD widget (recovered source)
 *
 * Original class : a/U3
 * Component      : ArmorPanel
 * Widget id      : 1012
 * Display label  : Armor
 * Enabled        : true
 * Superclass     : a/UI (HUD widget base)
 *
 * Armour durability panel.  Every frame the four armour slots are read from
 * the local player, converted into {@link CJY} rows and pushed to the panel
 * model.  Previously built rows are cached in {@code A} and updated in place
 * (that keeps the per-row animation state alive).
 *
 * Recovered from grim-client-5.0.jar (the shipped class files) and rewritten for
 * readability.  resolver scaffolding has been removed; names and behaviour are
 * preserved.
 */

package a;

import java.util.ArrayList;
import java.util.List;
import org.jspecify.annotations.Nullable;

public class ArmorPanel
extends UI<c7> {

    /** Rows that are actually drawn (empty armour slots are filtered out). */
    private final List<CJY> B;

    /** Row cache, indexed by armour slot (reused across frames for animation). */
    private final List<CJY> A;

    public ArmorPanel() {
        super(1012, De.Nk, "ArmorPanel", c7::new);

        this.B = new ArrayList<CJY>(4);
        this.A = new ArrayList<CJY>(4);
    }

    @Override
    protected void c(c7 local1_1, @Nullable z1 local2_2, boolean local3_3) {
        this.B.clear();

        if (local2_2 != null) {
            List<CJY> items = zP.C(local2_2).A();

            // Armour slots are rendered bottom-up (helmet last).
            for (int i = items.size() - 1; i >= 0; --i) {
                int index = items.size() - 1 - i;

                CJY cached = index < this.A.size() ? this.A.get(index) : null;
                CJY row = cached == null
                        ? CJY.W(index, items.get(i), 0.0f)
                        : cached.H(items.get(i), 0.0f);

                if (cached == null) {
                    this.A.add(row);
                } else {
                    this.A.set(index, row);
                }

                if (!row.it()) {
                    this.B.add(row);
                }
            }
        }

        local1_1.c.N(this.B, CJY::AR);

        // Keep the panel alive for the closing animation when the last piece
        // of armour breaks.
        local1_1.J(!this.B.isEmpty() || local3_3);
    }
}