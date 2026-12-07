/*
 * Module: Projectile Aim Bot
 * ID: 111
 * Category: COMBAT
 * Description: Automatically aims projectiles at targets
 *
 * Recovered from grim-client-5.0.jar (class a.h2).
 * Recovered surface: 9 field(s), 6 method(s), 3 native.
 * Member dump: 12 field(s), 26 method(s) (module_members.csv).
 */

package recovered.modules.combat;

import org.jspecify.annotations.Nullable;
import java.util.function.Predicate;

public class ProjectileAimBot extends xC implements F5 {
    // ---- Settings ----
    private final AQ ignoreWalls; // Ignore Walls
    private final AQ ignoreFriends; // Ignore Friends
    private final AQ renderPrediction; // Render Prediction
    private final AQ filled; // Filled

    // ---- Runtime fields ----
    private A5 D;
    private AG k;
    private AG w;
    private X z;
    private CEs E;

    public ProjectileAimBot() {
        super(eu.B(111, false, zO.c));
        this.ignoreWalls = new AQ(this, "Ignore Walls");
        this.ignoreFriends = new AQ(this, "Ignore Friends");
        this.renderPrediction = new AQ(this, "Render Prediction");
        this.filled = new AQ(this, "Filled");
        this.z = new X(0);
    }

    @EventHandler
    // native EA: 0x46ef395d7030 (j2cc_a_h2_O_1)
    public native void O(Y5 var1);

    @Nullable
    // native EA: 0x46ef395e5b90 (j2cc_a_h2_f_2)
    public native oD f(cC var1);

    public void x(cC param1, J param2, Dw param3) {
        // Body not recovered.
    }

    // native EA: 0x46ef395e7830 (j2cc_a_h2_o_4)
    private native boolean o(Object[] var1);

    private W5 m(Object[] var1) {
        // Body not recovered: decompiler output depended on removed decoder scaffolding.
    }

}
