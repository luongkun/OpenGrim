/*
 * Module: Auto Drain
 * ID: 14
 * Category: COMBAT
 * Description: Automatically picks up liquid from cobwebs
 *
 * Recovered from grim-client-5.0.jar (class a.xj).
 * Recovered surface: 16 field(s), 17 method(s), 0 native.
 * Member dump: 20 field(s), 35 method(s) (module_members.csv).
 */

package recovered.modules.combat;

public class AutoDrain extends xC {
    // ---- Settings ----
    private final bu useForDrain; // Use For Drain
    private final rR bucket; // Bucket
    private final rR blocks; // Blocks
    private final bA drainBlocks; // Drain Blocks
    private final bZ mode; // Mode
    private final ri blatant; // Blatant
    private final ri legit; // Legit
    private final bu stealMode; // Steal Mode
    private final rR waterCobweb; // Water Cobweb
    private final rR lavaCobweb; // Lava Cobweb
    private final rR water; // Water
    private final rR lava; // Lava
    private final bM cancelFor; // Cancel For
    private final AQ cancelInScreens; // Cancel In Screens

    // ---- Runtime fields ----
    private AC U;
    private DJ o;

    public AutoDrain() {
        super(eu.B(14, false, zO.c));
        this.useForDrain = new bu(this, "Use For Drain"); // options: 1
        this.bucket = new rR(this.useForDrain, "Bucket");
        this.blocks = new rR(this.useForDrain, "Blocks");
        this.drainBlocks = new bA(this, "Drain Blocks");
        this.mode = new bZ(this, "Mode");
        this.blatant = new ri(this.mode, "Blatant");
        this.legit = new ri(this.mode, "Legit");
        this.stealMode = new bu(this, "Steal Mode"); // options: 1
        this.waterCobweb = new rR(this.stealMode, "Water Cobweb");
        this.lavaCobweb = new rR(this.stealMode, "Lava Cobweb");
        this.water = new rR(this.stealMode, "Water");
        this.lava = new rR(this.stealMode, "Lava");
        this.cancelFor = new bM(this, "Cancel For");
        this.cancelInScreens = new AQ(this, "Cancel In Screens");
        this.U = new AC(this, true, true);
        this.o = new DJ();
    }

    @EventHandler
    public void n(Y4 param1) {
        // Body not recovered.
    }

    @EventHandler
    public void J(Y5 param1) {
        // Body not recovered.
    }

    @EventHandler
    public void k(YM param1) {
        // Body not recovered.
    }

    private void x(Object[] param1) {
        // Body not recovered.
    }

    private boolean f(Object[] param1) {
        // Body not recovered.
    }

    private mK A(Object[] param1) {
        // Body not recovered.
    }

    private mK v(Object[] param1) {
        // Body not recovered.
    }

    private boolean Z(Object[] param1) {
        // Body not recovered.
    }

    private boolean j(Object[] var1) {
        mK var2 = (mK)var1[0];
        return var2.nQ().equals(var2.mc().b());
    }

    private boolean X(long param1, Pg param3) {
        // Body not recovered.
    }

    private boolean s(Object[] param1) {
        // Body not recovered.
    }

    private C01 R(Object[] var1) {
        // Body not recovered: decompiler output depended on removed decoder scaffolding.
    }

    private C01 e(Object[] var1) {
        return (C01)zP.o().y(LC.m);
    }

    private boolean z(Object[] param1) {
        // Body not recovered.
    }

    private boolean B(Object[] var1) {
        return this.u.i((wX)var1[0]);
    }

    private boolean G(Object[] param1) {
        // Body not recovered.
    }

}
