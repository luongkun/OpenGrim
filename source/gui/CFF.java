/*
 * Grim Client 5.0 — recovered GUI source
 *
 * Original class : a/CFF
 * Role           : HUD/UI element group container
 * Confidence     : medium-high
 *
 * Holds a list of low-level elements (lN) plus the OB root they are attached
 * to.  Used by N3/l0 as the per-group container.
 */

package a;

import java.util.ArrayList;
import java.util.List;
import org.jspecify.annotations.Nullable;

public class CFF {

    /** Maximum number of elements. */
    static final int z = 64;

    /** Elements in this group. */
    private final List<lN> R = new ArrayList<lN>();

    /** Root node. */
    private @Nullable OB Q;

    /** Enabled flag. */
    private boolean P;

    /** Current element index. */
    private int d;

    static @Nullable f U(Object[] objectArray) {
        return null;
    }

    static boolean L(Object[] objectArray) {
        return false;
    }

    static boolean N(Object[] objectArray) {
        return false;
    }

    /** Adds an element. */
    void c(lN element) {
        if (this.R.size() < z) {
            this.R.add(element);
        }
    }

    /** Removes an element. */
    void o(lN element) {
        this.R.remove(element);
    }

    /** Elements. */
    List<lN> s() {
        return this.R;
    }

    /** Root node. */
    @Nullable OB q() {
        return this.Q;
    }

    /** Binds the root node. */
    void z(OB node) {
        this.Q = node;
    }

    /** Enabled flag. */
    boolean P() {
        return this.P;
    }

    void B(boolean bl) {
        this.P = bl;
    }

    /** Clears all children. */
    void v() {
        this.R.clear();
    }
}
