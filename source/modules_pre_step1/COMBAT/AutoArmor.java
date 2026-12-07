/*
 * Module: Auto Armor
 * ID: 16
 * Category: COMBAT
 * Description: Automatically replaces worn armor
 *
 * Recovered from grim-client-5.0.jar (class a.hn).
 * Recovered surface: 2 field(s), 17 method(s), 5 native.
 * Member dump: 8 field(s), 36 method(s) (module_members.csv).
 */

package recovered.modules.combat;

import java.util.function.Predicate;

public class AutoArmor extends h5 {
    // ---- Settings ----
    private final bN minimumDurability; // Minimum Durability
    private final AQ ignoreElytra; // Ignore Elytra

    public AutoArmor() {
        super(eu.B(16, false, zO.c), false);
        this.minimumDurability = new bN(this, "Minimum Durability"); // options: 1.0, 0.0, 50.0, 15.0
        this.ignoreElytra = new AQ(this, "Ignore Elytra");
    }

    @EventHandler
    // native EA: 0x46ef3a5fba70 (j2cc_a_hn_F_1)
    public native void F(Y5 var1);

    // native EA: 0x46ef3a6063d0 (j2cc_a_hn_N_2)
    private native void N(long var1, IR var3);

    // native EA: 0x46ef3a6072c0 (j2cc_a_hn_f_3)
    private native void f(Object[] var1);

    private yW l(long l) {
        // Body not recovered: decompiler output depended on removed decoder scaffolding.
    }

    private boolean T(Object[] objectArray) {
        // Body not recovered: decompiler output depended on removed decoder scaffolding.
    }

    private C0c c(Object[] objectArray) {
        // Body not recovered: decompiler output depended on removed decoder scaffolding.
    }

    private Predicate M(Object[] objectArray) {
        // Body not recovered: decompiler output depended on removed decoder scaffolding.
    }

    private Predicate i(Object[] objectArray) {
        // Body not recovered: decompiler output depended on removed decoder scaffolding.
    }

    private boolean U(Object[] objectArray) {
        Pg entity = (Pg) objectArray[1];
        return CFi.A(entity) > this.minimumDurability.f();
    }

    // native EA: 0x46ef3a6073e0 (j2cc_a_hn_x_10)
    private native Zu x(Object[] var1);

    private boolean lambda$eligibleReplacementPredicate$1(Predicate var1_1, boolean var2_2, boolean var3_3, long var4_4, Pg var6_5) {
        // Body not recovered: decompiler output depended on removed decoder scaffolding.
    }

    private boolean lambda$eligibleReplacementPredicate$0(Predicate predicate, long l, C0c c0c) {
        // Body not recovered: decompiler output depended on removed decoder scaffolding.
    }

    private static boolean lambda$findReplacement$2(long l, Predicate predicate, C0c c0c) {
        // Body not recovered: decompiler output depended on removed decoder scaffolding.
    }

    private boolean lambda$findReplacement$0(Predicate predicate, long l, Pg pg) {
        // Body not recovered: decompiler output depended on removed decoder scaffolding.
    }

    private boolean lambda$findArmorCandidate$0(C0c c0c, Predicate predicate, int n, char c, char c2, int n2) {
        // Body not recovered: decompiler output depended on removed decoder scaffolding.
    }

    // native EA: 0x46ef3a609ef0 (j2cc_a_hn_lambda_completeArmorSwap_0_18)
    private native boolean lambda$completeArmorSwap$0(long var1);

}
