/*
 * Grim Client 5.0 - recovered module source
 *
 * Module: No Friend Damage (id 170)
 * Category: CLIENT
 * Original class: a.xS
 * Description: Cancels attacks against marked friends
 *
 * Recovered surface: 0 field(s), 2 method(s).
 * Native core: 1 native declaration(s); 1/1 annotated with exact native-core EAs.
 * Unrecovered bodies: 0.
 * Setting labels (and some string constants) came from the client's
 * encrypted constant pool; tables that could not be decrypted offline are
 * marked "encrypted option labels".
 */

package recovered.modules.client;

public class NoFriendDamage extends xC {

    public NoFriendDamage() {
        // Module descriptor and settings.
        super(eu.B("No Friend Damage", false, zO.r));
    }

    // Native method: implemented in native-core.dll
    @EventHandler
    public native void b(JL var1);   // native-core EA 0x46ef42be5020
}
