/*
 * Grim Client 5.0 - recovered module source
 *
 * Module: Middle Click Friend (id 107)
 * Category: CLIENT
 * Original class: a.x4
 * Description: Adds players as friends with middle click
 *
 * Recovered surface: 0 field(s), 2 method(s).
 * Native core: 1 native declaration(s); 1/1 annotated with exact native-core EAs.
 * Unrecovered bodies: 0.
 * Setting labels (and some string constants) came from the client's
 * encrypted constant pool; tables that could not be decrypted offline are
 * marked "encrypted option labels".
 */

package recovered.modules.client;

public class MiddleClickFriend extends xC {

    public MiddleClickFriend() {
        // Module descriptor and settings.
        super(eu.B("Middle Click Friend", false, zO.r));
    }

    // Native method: implemented in native-core.dll
    @EventHandler
    public native void s(YL var1);   // native-core EA 0x46ef4257ae90
}
