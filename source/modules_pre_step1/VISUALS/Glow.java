/*
 * Grim Client 5.0 - recovered module source
 *
 * Module: Glow (id 86)
 * Category: VISUALS
 * Original class: a.ud
 * Description: Adds a glowing effect to entities
 *
 * Recovered surface: 1 field(s), 2 method(s).
 * Native core: 0 native declaration(s); no native methods.
 * Unrecovered bodies: 1.
 * Setting labels (and some string constants) came from the client's
 * encrypted constant pool; tables that could not be decrypted offline are
 * marked "encrypted option labels".
 */

package recovered.modules.visuals;

public class Glow extends xC {
    private final AB boolSetting;

    public Glow() {
        // Module descriptor and settings.
        super(eu.B("Glow", false, zO.Z).Y(true));
        this.boolSetting = new AB(this).U(true).G(true);
    }

    public boolean P(SI param1) {
        O3 entity = cB.M().j(param1);
        return entity != null && this.boolSetting.f(entity);
    }

}
