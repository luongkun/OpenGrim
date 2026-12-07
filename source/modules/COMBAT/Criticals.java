/*
 * Module: Criticals
 * ID: 135
 * Category: COMBAT
 * Description: Makes critical hits easier to perform
 *
 * Recovered from grim-client-5.0.jar (class a.h0).
 * Recovered surface: 37 field(s), 15 method(s), 14 native.
 * Member dump: 46 field(s), 37 method(s) (module_members.csv).
 */

package recovered.modules.combat;

public class Criticals extends xC implements CEW {
    // ---- Settings ----
    private final bZ mode; // Mode
    private final ri vanilla; // Vanilla
    private final ri custom; // Custom
    private final ri packet; // Packet
    private final ri webLag; // Web Lag
    private final ri legit; // Legit
    private final bJ lagDelay; // Lag Delay
    private final AQ sendPacket1; // Send Packet 1
    private final AQ ground1; // Ground 1
    private final AQ full1; // Full 1
    private final bN offset1; // Offset 1
    private final AQ sendPacket2; // Send Packet 2
    private final AQ ground2; // Ground 2
    private final AQ full2; // Full 2
    private final bN offset2; // Offset 2
    private final AQ sendPacket3; // Send Packet 3
    private final AQ ground3; // Ground 3
    private final AQ full3; // Full 3
    private final bN offset3; // Offset 3
    private final AQ sendPacket4; // Send Packet 4
    private final AQ ground4; // Ground 4
    private final AQ full4; // Full 4
    private final bN offset4; // Offset 4
    private final AQ sendPacket5; // Send Packet 5
    private final AQ ground5; // Ground 5
    private final AQ full5; // Full 5
    private final bN offset5; // Offset 5

    // ---- Runtime fields ----
    private AI G;
    private AI f;
    private AI L;
    private AI I;
    private AI v;
    private vY[] a;
    private aZ p;
    private X s;
    private nI w;
    private int g;

    public Criticals() {
        super(eu.B(135, false, zO.c));
        this.mode = new bZ(this, "Mode");
        this.vanilla = new ri(this.mode, "Vanilla");
        this.custom = new ri(this.mode, "Custom");
        this.packet = new ri(this.mode, "Packet");
        this.webLag = new ri(this.mode, "Web Lag");
        this.legit = new ri(this.mode, "Legit"); // options: 441
        this.lagDelay = new bJ(this, "Lag Delay"); // options: 5.0, 0.0, 2000.0, 100.0, 150.0
        this.sendPacket1 = new AQ(this, "Send Packet 1");
        this.ground1 = new AQ(this, "Ground 1");
        this.full1 = new AQ(this, "Full 1");
        this.offset1 = new bN(this, "Offset 1"); // options: 0.01, 1.0, 1.0, 0.0
        this.sendPacket2 = new AQ(this, "Send Packet 2");
        this.ground2 = new AQ(this, "Ground 2");
        this.full2 = new AQ(this, "Full 2");
        this.offset2 = new bN(this, "Offset 2"); // options: 0.01, 1.0, 1.0, 0.0625
        this.sendPacket3 = new AQ(this, "Send Packet 3");
        this.ground3 = new AQ(this, "Ground 3");
        this.full3 = new AQ(this, "Full 3");
        this.offset3 = new bN(this, "Offset 3"); // options: 0.01, 1.0, 1.0, 0.04535
        this.sendPacket4 = new AQ(this, "Send Packet 4");
        this.ground4 = new AQ(this, "Ground 4");
        this.full4 = new AQ(this, "Full 4");
        this.offset4 = new bN(this, "Offset 4"); // options: 0.01, 1.0, 1.0, 0.0
        this.sendPacket5 = new AQ(this, "Send Packet 5");
        this.ground5 = new AQ(this, "Ground 5");
        this.full5 = new AQ(this, "Full 5");
        this.offset5 = new bN(this, "Offset 5"); // options: 0.01, 1.0, 1.0, 0.0
        this.s = new X(0);
    }

    // native EA: 0x46ef394d3b70 (j2cc_a_h0_W_1)
    public native void W();

    @EventHandler
    // native EA: 0x46ef394d6f90 (j2cc_a_h0_B_2)
    public native void B(Yr var1);

    @EventHandler
    // native EA: 0x46ef394d90b0 (j2cc_a_h0_o_3)
    public native void o(JL var1);

    // native EA: 0x46ef39502350 (j2cc_a_h0_t_4)
    public native boolean t();

    // native EA: 0x46ef395090f0 (j2cc_a_h0_j_5)
    public native void j(JO var1);

    @EventHandler
    // native EA: 0x46ef3950fcd0 (j2cc_a_h0_I_6)
    public native void I(Y5 var1);

    @EventHandler
    // native EA: 0x46ef395185e0 (j2cc_a_h0_Q_7)
    public native void Q(YW var1);

    // native EA: 0x46ef3951cb70 (j2cc_a_h0_z_8)
    private native boolean z(byte var1, int var2, int var3, YW var4);

    // native EA: 0x46ef3952c460 (j2cc_a_h0_A_9)
    private native boolean A(Object[] var1);

    // native EA: 0x46ef395387b0 (j2cc_a_h0_M_10)
    private native boolean M(Object[] var1);

    // native EA: 0x46ef3953e550 (j2cc_a_h0_b_11)
    private native boolean b(Object[] var1);

    // native EA: 0x46ef3954b470 (j2cc_a_h0_D_12)
    private native void D(Object[] var1);

    // native EA: 0x46ef39563380 (j2cc_a_h0_Y_13)
    private native void Y(Object[] var1);

    // native EA: 0x46ef39569350 (j2cc_a_h0_C_14)
    private native void C(Object[] var1);

}
