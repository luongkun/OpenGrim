/*
 * Grim Client 5.0 - recovered module source
 *
 * Module: Wind Charge Deflect (id 175)
 * Category: COMBAT
 * Original class: a.hV
 * Description: Hits enemy wind charges away to stop pearl catches
 *
 * Recovered surface: 4 field(s), 8 method(s).
 * Member dump: 8 field(s), 29 method(s) (module_members.csv).
 * Native core: 5 native declaration(s); 5/5 annotated with exact native-core EAs.
 * Unrecovered bodies: 3.
 * Setting labels, option tables and constructor initialisers live in
 * the client's encrypted constant pool; settings are declared by type
 * but their labels, options and defaults were not recovered offline.
 */

package recovered.modules.combat;

import org.jspecify.annotations.Nullable;

public class WindChargeDeflect extends xC {
    private final AQ boolSetting;
    private final AQ boolSetting2;
    private final AV sectionAV;
    private QQ p;

    public WindChargeDeflect() {
        super(eu.B("Wind Charge Deflect", false, zO.c));
        // Not recovered: 3 field initialiser(s) were built through the
        // encrypted constant pool (decoder calls removed).
    }

    @EventHandler
    public native void u(Y4 var1);   // native-core EA 0x46ef3acc2250

    @EventHandler(priority = Priority.LOWEST)
    public native void i(Y5 var1);   // native-core EA 0x46ef3acca890

    private boolean e(Object[] var1) {
        // Body not recovered: original body was reduced to encrypted-constant decoder calls.
    }

    @Nullable
    private native QQ C(Object[] var1);   // native-core EA 0x46ef3acd15c0

    @Nullable
    private QQ e(int var1, int var2, char var3, ff var4) {
        // Body not recovered: original body was reduced to encrypted-constant decoder calls.
    }

    private native boolean i(Object[] var1);   // native-core EA 0x46ef3ace24f0

    private native boolean r(Object[] var1);   // native-core EA 0x46ef3ace4010
}
