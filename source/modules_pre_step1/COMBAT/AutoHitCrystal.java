/*
 * Grim Client 5.0 - recovered module source
 *
 * Module: Auto Hit Crystal (id 29)
 * Category: COMBAT
 * Original class: a.hY
 * Description: Automatically breaks nearby crystals
 *
 * Recovered surface: 17 field(s), 10 method(s).
 * Member dump: 23 field(s), 29 method(s) (module_members.csv).
 * Native core: 8 native declaration(s); 8/8 annotated with exact native-core EAs.
 * Unrecovered bodies: 1.
 * Setting labels, option tables and constructor initialisers live in
 * the client's encrypted constant pool; settings are declared by type
 * but their labels, options and defaults were not recovered offline.
 */

package recovered.modules.combat;

public class AutoHitCrystal extends xC {
    private final bJ rangeSetting;
    private final AC toggleGroup;
    private final AQ boolSetting;
    private final bE keybindSetting;
    private final bA blockListSetting;
    private final bZ modeSetting;
    private final ri modeEntry;
    private final ri modeEntry2;
    private final ri modeEntry3;
    private final Aw sectionAw;
    private final aZ R;
    private boolean u;
    private boolean b;
    private boolean n;
    private zD d;
    private int o;
    private static int[] N;

    public AutoHitCrystal() {
        super(eu.B("Auto Hit Crystal", false, zO.c));
        // Not recovered: 11 field initialiser(s) were built through the
        // encrypted constant pool (decoder calls removed).
    }

    public native void R();   // native-core EA 0x46ef3b057000

    public native void W();   // native-core EA 0x46ef3b0574e0

    @EventHandler
    public native void S(Y5 var1);   // native-core EA 0x46ef3b057830

    @EventHandler
    public native void W(Yy var1);   // native-core EA 0x46ef3b09b8d0

    public native boolean N();   // native-core EA 0x46ef3b0a7f70

    public native void c();   // native-core EA 0x46ef3b0ac410

    private native boolean d(Object[] var1);   // native-core EA 0x46ef3b0ac580

    private native void E(Object[] var1);   // native-core EA 0x46ef3b0b0030

    public static int[] M() {
        return N;
    }
}
