/*
 * Module: Spear Double Tap
 * ID: 150
 * Category: COMBAT
 * Description: Performs spear and mace double taps
 *
 * Recovered from grim-client-5.0.jar (class a.h_).
 * Recovered surface: 9 field(s), 19 method(s), 18 native.
 * Member dump: 12 field(s), 36 method(s) (module_members.csv).
 */

package recovered.modules.combat;

public class SpearDoubleTap extends xC {
    // ---- Settings ----
    private final AQ changeArmor; // Change Armor
    private final bZ armorChangeTiming; // Armor Change Timing
    private final ri afterSpearHit; // After Spear Hit
    private final ri beforeMaceHit; // Before Mace Hit

    // ---- Runtime fields ----
    private bc V;
    private AC S;
    private boolean o;
    private CEs z;
    private zD N;

    public SpearDoubleTap() {
        super(eu.B(150, false, zO.c));
        this.changeArmor = new AQ(this, "Change Armor");
        this.armorChangeTiming = new bZ(this, "Armor Change Timing");
        this.afterSpearHit = new ri(this.armorChangeTiming, "After Spear Hit");
        this.beforeMaceHit = new ri(this.armorChangeTiming, "Before Mace Hit");
        this.V = new bc(this);
        this.S = new AC(this, false, true);
    }

    // native EA: 0x46ef3b146b30 (j2cc_a_h__W_1)
    public native void W();

    @EventHandler
    // native EA: 0x46ef3b147130 (j2cc_a_h__c_2)
    public native void c(Yr var1);

    @EventHandler
    // native EA: 0x46ef3b147510 (j2cc_a_h__F_3)
    public native void F(Yo var1);

    @EventHandler
    // native EA: 0x46ef3b159bf0 (j2cc_a_h__Y_4)
    public native void Y(Y5 var1);

    // native EA: 0x46ef3b173a90 (j2cc_a_h__d_5)
    private native void d(Object[] var1);

    // native EA: 0x46ef3b176db0 (j2cc_a_h__B_6)
    private native boolean B(Object[] var1);

    // native EA: 0x46ef3b17a900 (j2cc_a_h__l_7)
    private native void l(Object[] var1);

    // native EA: 0x46ef3b17cc10 (j2cc_a_h__S_8)
    private native void S(Object[] var1);

    // native EA: 0x46ef3b17d280 (j2cc_a_h__I_9)
    private native void I(Object[] var1);

    // native EA: 0x46ef3b17d180 (j2cc_a_h__S_10)
    public native AQ S();

    // native EA: 0x46ef3b181730 (j2cc_a_h__n_11)
    public native bZ n();

    // native EA: 0x46ef3b181830 (j2cc_a_h__O_12)
    public ri O() {
    return this.afterSpearHit;
    }

    // native EA: 0x46ef3b181930 (j2cc_a_h__S_13)
    public native ri S();

    // native EA: 0x46ef3b181a30 (j2cc_a_h__j_14)
    public bc j() {
    return this.V;
    }

    // native EA: 0x46ef3b181b30 (j2cc_a_h__n_15)
    public native AC n();

    // native EA: 0x46ef3b181c30 (j2cc_a_h__m_16)
    public boolean m() {
    return (this.o != 0);
    }

    // native EA: 0x46ef3b181d30 (j2cc_a_h__S_17)
    public native CEs S();

    // native EA: 0x46ef3b181e30 (j2cc_a_h__z_18)
    public zD z() {
    return this.N;
    }

}
