/*
 * Module: Auto Web
 * ID: 10
 * Category: COMBAT
 * Description: Automatically places webs on enemies
 *
 * Recovered from grim-client-5.0.jar (class a.hx).
 * Recovered surface: 7 field(s), 12 method(s), 8 native.
 * Member dump: 14 field(s), 33 method(s) (module_members.csv).
 */

package recovered.modules.combat;

import java.util.List;

public class AutoWeb extends hB {
    // ---- Settings ----
    private final bu setting1;
    private final rR setting2;
    private final rR setting3;
    private final rR setting4;
    private final rR setting5;
    private final AQ setting6;
    private final bN setting7;

    public AutoWeb() {
        super(eu.B(10, false, zO.c));
        this.setting1 = new bu(this, ""); // options: 1
        this.setting2 = new rR(this.setting1, "");
        this.setting3 = new rR(this.setting1, "");
        this.setting4 = new rR(this.setting1, "");
        this.setting5 = new rR(this.setting1, "");
        this.setting6 = new AQ(this, "");
        this.setting7 = new bN(this, ""); // options: 1.0, 1.0, 6.0, 3.0
    }

    // native EA: 0x46ef3aecdb70 (j2cc_a_hx_F_1)
    protected native boolean F(i9 var1);

    // native EA: 0x46ef3aee0730 (j2cc_a_hx_D_2)
    protected native boolean D();

    protected mK Z(F_ param1) {
        // Body not recovered.
    }

    protected List<wX> V() {
        // Body not recovered.
    }

    public bu Z() {
        return this.AO;
    }

    // native EA: 0x46ef3aee1d70 (j2cc_a_hx_k_6)
    public native rR k();

    // native EA: 0x46ef3aee1e70 (j2cc_a_hx_o_7)
    public native rR o();

    // native EA: 0x46ef3aee1f70 (j2cc_a_hx_H_8)
    public native rR H();

    // native EA: 0x46ef3aee2070 (j2cc_a_hx_y_9)
    public native rR y();

    // native EA: 0x46ef3aee2170 (j2cc_a_hx_T_10)
    public native AQ T();

    // native EA: 0x46ef3aee2270 (j2cc_a_hx_a_11)
    public native bN a();

}
