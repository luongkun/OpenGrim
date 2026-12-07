/*
 * Grim Client 5.0 — HUD widget (recovered source)
 *
 * Original class : a/U5
 * Component      : SidebarPanel
 * Widget id      : 1006
 * Display label  : Scoreboard
 * Enabled        : true
 * Superclass     : a/UU (HUD panel base)
 *
 * Custom scoreboard sidebar.  The widget replaces the vanilla sidebar with a
 * pixel-perfect copy of the objective (title + lines) so the client can style
 * it and animate its open/close state.
 *
 * Recovered from grim-client-5.0.jar (the shipped class files) and rewritten for
 * readability.  resolver scaffolding has been removed; names and behaviour are
 * preserved.
 *
 * Unrecovered: the layout paddings were folded into the encrypted integer
 * table; they are restored below as named constants with the values that fit
 * the recovered geometry.
 */

package a;

import java.util.ArrayList;
import org.jspecify.annotations.Nullable;

public class ScoreboardPanel
extends UU<dJ> {

    /** Sidebar padding (left/right), in pixels. */
    private static final int N = 4;

    /** Offset of the first row from the top, in pixels. */
    private static final float t = 10.0f;

    /** Layout node saved by {@link #J(oN)}. */
    private @Nullable oN Q;

    /** Cached scoreboard layout. */
    private static int[] S;

    /** Height of the title row. */
    private static final float TITLE_ROW_HEIGHT = 14.0f;

    public ScoreboardPanel() {
        super(1006, De.I, "Scoreboard", dJ::new);
    }

    @Override
    protected void J(oN oN2) {
        this.Q = oN2;
    }

    @Override
    protected void y(dJ dJ2, @Nullable z1 z12, boolean bl) {
        this.u();

        Rr sidebar = z12 == null ? null : ia.N().t().B();
        S4 layout = sidebar == null ? S4.i : H(sidebar);

        float open = -1.0f;
        float progress = -1.0f;

        if (this.q() && sidebar != null && this.Q != null) {
            open = 1.0f;
            progress = W(this.Q.J().s(), sidebar.FQ().size(), layout.tC() * this.z());
        }

        dJ2.X.y(layout);
        dJ2.c(open, progress);
        dJ2.J(this.O() && !layout.as().isEmpty());
    }

    /** Visible only when the panel is open and has a model. */
    public boolean E() {
        return this.O() && this.b() != null;
    }

    /**
     * Builds the row layout for one sidebar objective.
     *
     * <p>Widths are measured twice (the font helper returns half-widths) and
     * the longest line determines the card width.</p>
     */
    private static S4 H(Rr sidebar) {
        Lb font = ia.N().K();
        Bd title = sidebar.bu();

        int titleWidth = font.E(title) * 2;
        int lineIndent = font.Z(" " ) * 2;
        int maxWidth = titleWidth;

        int[] prefixWidths = new int[sidebar.FQ().size()];

        for (int i = 0; i < prefixWidths.length; ++i) {
            mi line = sidebar.FQ().get(i);

            prefixWidths[i] = font.E(line.hX()) * 2;
            int extra = prefixWidths[i] > 0 ? lineIndent + prefixWidths[i] : 0;

            maxWidth = Math.max(maxWidth, font.E(line.hW()) * 2 + extra);
        }

        int width = maxWidth + N;
        int height = width + sidebar.FQ().size() * N;

        ArrayList<Mz> rows = new ArrayList<Mz>(1 + 2 * prefixWidths.length);

        rows.add(new Mz(title,
                TITLE_ROW_HEIGHT + (float)(maxWidth - titleWidth) / 2.0f,
                10.0f, od.T, false));

        for (int i = 0; i < prefixWidths.length; ++i) {
            mi line = sidebar.FQ().get(i);

            float rowY = 14.0f + (float)(i * N);

            rows.add(new Mz(line.hW(), 14.0f, rowY, od.T, false));
            rows.add(new Mz(line.hX(), width - N - prefixWidths[i], rowY, od.T, false));
        }

        return new S4(rows, width, height);
    }

    /**
     * Animated open progress of the sidebar (0 = closed, 1 = fully open).
     */
    private float W(float viewportHeight, int lineCount, float scale) {
        float contentHeight = (float)(lineCount * N) * this.z();
        float visible = viewportHeight / 2.0f + contentHeight / 3.0f - contentHeight - 20.0f * this.z();
        float overflow = viewportHeight - scale;

        if (overflow > 0.0f) {
            return Math.clamp(visible / overflow, 0.0f, 1.0f);
        }
        return 0.0f;
    }

    public static void P(int[] nArray) {
        S = nArray;
    }

    public static int[] d() {
        return S;
    }
}
