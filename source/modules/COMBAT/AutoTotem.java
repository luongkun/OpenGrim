/*
 * Module: Auto Totem
 * ID: 31
 * Category: COMBAT
 * Description: Automatically manages your offhand totem
 *
 * Recovered from grim-client-5.0.jar (class a.he).
 * Recovered surface: 5 field(s), 10 method(s), 9 native.
 * Member dump: 11 field(s), 30 method(s) (module_members.csv).
 */

package recovered.modules.combat;

public class AutoTotem extends h5 {
    // ---- Settings ----
    private final bA setting1;
    private final AQ setting2;
    private final bZ setting3;
    private final ri setting4;
    private final ri setting5;

    public AutoTotem() {
        super(eu.B(31, false, zO.c), false);
        this.setting1 = new bA(this, "");
        this.setting2 = new AQ(this, "");
        this.setting3 = new bZ(this, "");
        this.setting4 = new ri(this.setting3, "");
        this.setting5 = new ri(this.setting3, "");
    }

    @EventHandler
    // native EA: 0x46ef39df1350 (j2cc_a_he_A_1)
    public native void A(Y5 var1);

    // native EA: 0x46ef39e00af0 (j2cc_a_he_U_2)
    private void U(Object[] arg0) {
    if (this != 0) {
    this.i();
    this.B();
    }
    }

    // native EA: 0x46ef39e00c10 (j2cc_a_he_T_3)
    private native boolean T(long var1);

    // native EA: 0x46ef39e05800 (j2cc_a_he_i_4)
    private native boolean i(Object[] var1);

    // native EA: 0x46ef39e0c3e0 (j2cc_a_he_O_5)
    private native void O(Object[] var1);

    // native EA: 0x46ef39e111a0 (j2cc_a_he_z_6)
    private native yW z(long var1);

    // native EA: 0x46ef39e138f0 (j2cc_a_he_t_7)
    private native C0c t(Object[] var1);

    // native EA: 0x46ef39e15e60 (j2cc_a_he_C_8)
    private native C0c C(Object[] var1);

    // native EA: 0x46ef39e222c0 (j2cc_a_he_Z_9)
    private native CNH Z(Object[] var1);

}
