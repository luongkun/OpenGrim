/*
 * Module: Auto Logout
 * ID: 2
 * Category: COMBAT
 * Description: Logs you out when a player is nearby
 *
 * Recovered from grim-client-5.0.jar (class a.xQ).
 * Recovered surface: 13 field(s), 5 method(s), 4 native.
 * Member dump: 20 field(s), 27 method(s) (module_members.csv).
 */

package recovered.modules.combat;

public class AutoLogout extends xC {
    // ---- Settings ----
    private final bN distance; // Distance
    private final bu logoutFrom; // Logout From
    private final rR pearls; // Pearls
    private final rR snowballs; // Snowballs
    private final rR arrows; // Arrows
    private final rR fishRods; // Fish Rods
    private final rR potions; // Potions
    private final AQ ignoreFriends; // Ignore Friends
    private final AQ invisible; // Invisible
    private final bF disconnectMessage; // Disconnect Message
    private final AQ logoutOnKey; // Logout on Key
    private final bE logoutKey; // Logout Key
    private final AQ disableOnLogout; // Disable On Logout

    public AutoLogout() {
        super(eu.B(2, false, zO.c));
        this.distance = new bN(this, "Distance"); // options: 1.0, 1.0, 100.0, 16.0
        this.logoutFrom = new bu(this, "Logout From");
        this.pearls = new rR(this.logoutFrom, "Pearls");
        this.snowballs = new rR(this.logoutFrom, "Snowballs");
        this.arrows = new rR(this.logoutFrom, "Arrows");
        this.fishRods = new rR(this.logoutFrom, "Fish Rods");
        this.potions = new rR(this.logoutFrom, "Potions");
        this.ignoreFriends = new AQ(this, "Ignore Friends");
        this.invisible = new AQ(this, "Invisible");
        this.disconnectMessage = new bF(this, "Disconnect Message");
        this.logoutOnKey = new AQ(this, "Logout on Key");
        this.logoutKey = new bE(this, "Logout Key");
        this.disableOnLogout = new AQ(this, "Disable On Logout");
    }

    @EventHandler
    // native EA: 0x46ef42b57280 (j2cc_a_xQ_j_1)
    public native void j(Y5 var1);

    @EventHandler
    // native EA: 0x46ef42b631c0 (j2cc_a_xQ_W_2)
    public native void W(Yh var1);

    // native EA: 0x46ef42b6a350 (j2cc_a_xQ_z_3)
    private native boolean z(long var1, ff var3);

    // native EA: 0x46ef42b8d9e0 (j2cc_a_xQ_J_4)
    private native void J(Object[] var1);

}
