/*
 * Grim Client 5.0 - recovered module source
 *
 * Module: Anti Packet Kick (id 160)
 * Category: CLIENT
 * Original class: a.xB
 * Description: Prevents disconnects from invalid server packets
 *
 * Recovered surface: 1 field(s), 3 method(s).
 * Native core: 0 native declaration(s); no native methods.
 * Unrecovered bodies: 0.
 * Setting labels (and some string constants) came from the client's
 * encrypted constant pool; tables that could not be decrypted offline are
 * marked "encrypted option labels".
 */

package recovered.modules.client;

public class AntiPacketKick extends xC {
    private static String g;

    public AntiPacketKick() {
        // Module descriptor and settings.
        super(eu.B("Anti Packet Kick", true, zO.r));
    }

    public static void z(String var0) {
        g = var0;
    }

    public static String M() {
        return g;
    }
}
