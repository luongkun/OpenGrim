/*
 * Module: Anti Bot
 * ID: 12
 * Category: COMBAT
 * Description: Distinguishes real players from bots
 *
 * Recovered from grim-client-5.0.jar (class a.x_).
 * Recovered surface: 37 field(s), 24 method(s), 19 native.
 * Member dump: 46 field(s), 46 method(s) (module_members.csv).
 */

package recovered.modules.combat;

import java.util.List;
import java.util.Map;
import java.util.function.Predicate;

public class AntiBot extends xC {
    private static <T> T c(String site, Object... args) { return rec.support.NativeMember.access(AntiBot.class, site, args); }
    private static <T> T a(String site, Object... args) { return rec.support.NativeMember.decoder(AntiBot.class, site, args); }

    // ---- Settings ----
    private final bu checks; // Checks
    private final rR ping; // Ping
    private final rR name; // Name
    private final rR ticksExisted; // Ticks Existed
    private final bN ticksExisted2; // Ticks Existed
    private final rR touchedGround; // Touched Ground
    private final bZ groundCheckMode; // Ground Check Mode
    private final ri onGround; // On Ground
    private final ri offGround; // Off Ground
    private final rR sleep; // Sleep
    private final rR dead; // Dead
    private final rR swing; // Swing
    private final bZ swingMode; // Swing Mode
    private final ri mainHand; // Main Hand
    private final ri offHand; // Off Hand
    private final rR movement; // Movement
    private final rR sound; // Sound
    private final bN soundDistance; // Sound Distance
    private final bN minimalVolume; // Minimal Volume
    private final rR velocity; // Velocity

    // ---- Runtime fields ----
    private Set<CEs> V;
    private Set<CEs> s;
    private Set<CEs> l;
    private Set<CEs> q;
    private Set<CEs> F;
    private List<Collection<CEs>> R;
    private Predicate<CEs> Z;
    private Predicate<CEs> G;
    private Predicate<CEs> a;
    private Predicate<CEs> o;
    private Predicate<CEs> k;
    private Predicate<CEs> J;
    private Predicate<CEs> d;
    private Predicate<CEs> r;
    private Predicate<CEs> X;

    public AntiBot() {
        super(eu.B(12, false, zO.c));
        this.checks = new bu(this, "Checks");
        this.ping = new rR(this.checks, "Ping");
        this.name = new rR(this.checks, "Name");
        this.ticksExisted = new rR(this.checks, "Ticks Existed");
        this.ticksExisted2 = new bN(this, "Ticks Existed"); // options: 1.0, 0.0, 120.0, 20.0
        this.touchedGround = new rR(this.checks, "Touched Ground");
        this.groundCheckMode = new bZ(this, "Ground Check Mode");
        this.onGround = new ri(this.groundCheckMode, "On Ground");
        this.offGround = new ri(this.groundCheckMode, "Off Ground");
        this.sleep = new rR(this.checks, "Sleep");
        this.dead = new rR(this.checks, "Dead");
        this.swing = new rR(this.checks, "Swing");
        this.swingMode = new bZ(this, "Swing Mode");
        this.mainHand = new ri(this.swingMode, "Main Hand");
        this.offHand = new ri(this.swingMode, "Off Hand");
        this.movement = new rR(this.checks, "Movement");
        this.sound = new rR(this.checks, "Sound");
        this.soundDistance = new bN(this, "Sound Distance"); // options: 0.1, 0.0, 1.0, 1.0
        this.minimalVolume = new bN(this, "Minimal Volume"); // options: 0.1, 0.0, 1.0, 0.0
        this.velocity = new rR(this.checks, "Velocity");
    }

    @EventHandler
    // native EA: 0x46ef42c6b8b0 (j2cc_a_x__E_1)
    public native void E(Ya var1);

    @EventHandler
    // native EA: 0x46ef42c6bcd0 (j2cc_a_x__x_2)
    public native void x(Jm var1);

    // native EA: 0x46ef42c6e870 (j2cc_a_x__R_3)
    protected native void R();

    // native EA: 0x46ef42c6ebf0 (j2cc_a_x__W_4)
    public native void W();

    @EventHandler
    // native EA: 0x46ef42c6ef40 (j2cc_a_x__y_5)
    public native void y(Yo var1);

    // native EA: 0x46ef42c75370 (j2cc_a_x__S_6)
    private native void S(Object[] var1);

    @EventHandler
    // native EA: 0x46ef42ca7400 (j2cc_a_x__e_7)
    public native void e(Y5 var1);

    // native EA: 0x46ef42cc9aa0 (j2cc_a_x__K_8)
    private native void K(Object[] var1);

    // native EA: 0x46ef42ccdde0 (j2cc_a_x__M_9)
    private native void M(Object[] var1);

    public boolean c(CEs cEs) {
        boolean bl;
        block8: {
            block7: {
                AntiBot x_2;
                CallSite callSite;
                long l;
                block6: {
                    l = ab ^ 0x441C2DDE4AAEL;
                    callSite = AntiBot.c("\u00dd", (long)-283609225781136499L, (long)l);
                    try {
                        try {
                            x_2 = this;
                            if (callSite == false) break block6;
                            if (AntiBot.c("\u00f1", (Object)((Object)x_2), (long)-281528454604145702L, (long)l) == false) break block7;
                        }
                        catch (Pl pl) {
                            throw AntiBot.c("\u00dd", (Object)((Object)pl), (long)-283085079943771724L, (long)l);
                        }
                        x_2 = this;
                    }
                    catch (Pl pl) {
                        throw AntiBot.c("\u00dd", (Object)((Object)pl), (long)-283085079943771724L, (long)l);
                    }
                }
                try {
                    bl = x_2.V.contains(cEs);
                    if (callSite == false) break block8;
                    if (!bl) break block7;
                }
                catch (Pl pl) {
                    throw AntiBot.c("\u00dd", (Object)((Object)pl), (long)-283085079943771724L, (long)l);
                }
                bl = true;
                break block8;
            }
            bl = false;
        }
        return bl;
    }

    // native EA: 0x46ef42ccecc0 (j2cc_a_x__lambda_record_1_11)
    private native boolean lambda$record$1(mz var1, long var2, CEs var4);

    // native EA: 0x46ef42cd27e0 (j2cc_a_x__lambda_record_0_12)
    private native boolean lambda$record$0(long var1, CEs var3);

    // native EA: 0x46ef42cd3c80 (j2cc_a_x__lambda_onPacket_0_13)
    private native void lambda$onPacket$0(Di var1, long var2);

    // native EA: 0x46ef42cd3fb0 (j2cc_a_x__lambda_new_6_14)
    private native boolean lambda$new$6(short var1, long var2, CEs var4);

    // native EA: 0x46ef42cd5470 (j2cc_a_x__lambda_new_5_15)
    private native boolean lambda$new$5(char var1, int var2, char var3, CEs var4);

    // native EA: 0x46ef42cd6940 (j2cc_a_x__lambda_new_4_16)
    private native boolean lambda$new$4(long var1, CEs var3);

    // native EA: 0x46ef42cd7de0 (j2cc_a_x__lambda_new_3_17)
    private native boolean lambda$new$3(int var1, int var2, char var3, CEs var4);

    // native EA: 0x46ef42cd92b0 (j2cc_a_x__lambda_new_2_18)
    private native boolean lambda$new$2(long var1, CEs var3);

    // native EA: 0x46ef42cdc350 (j2cc_a_x__lambda_new_1_19)
    private static native boolean lambda$new$1(long var0, CEs var2);

    // native EA: 0x46ef42cdf130 (j2cc_a_x__lambda_new_0_20)
    private static native boolean lambda$new$0(long var0, CEs var2);

    public static void Y(int n) {
        O = n;
    }

    public static int l() {
        return O;
    }

    public static int z() {
        int n = AntiBot.l();
        if (n == 0) {
            return 119;
        }
        return 0;
    }

}