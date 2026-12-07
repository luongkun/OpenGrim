/*
 * Grim Client 5.0 - recovered module source
 *
 * Module: Friend Indicator (id 137)
 * Category: VISUALS
 * Original class: a.u7
 * Description: Visually highlights players marked as friends
 *
 * Recovered surface: 1 field(s), 3 method(s).
 * Native core: 0 native declaration(s); no native methods.
 * Unrecovered bodies: 1.
 * Setting labels (and some string constants) came from the client's
 * encrypted constant pool; tables that could not be decrypted offline are
 * marked "encrypted option labels".
 */

package recovered.modules.visuals;

import org.jspecify.annotations.Nullable;

public class FriendIndicator extends xC implements F5 {
    private final bN sliderSetting;

    public FriendIndicator() {
        // Module descriptor and settings.
        super(eu.B("Friend Indicator", false, zO.Z));
        this.sliderSetting = new bN(this, N9.N(/* encrypted option labels */)).N(0.1F).j(0.4F).B(1.6F).F(1.2F).P(b);
    }

    @Nullable
    public oD f(cC var1) {
        try {
            if (var1 == cC.A) {
                return oD.R;
            }
        } catch (Pl var2) {
            throw a(var2);
        }

        return null;
    }

    public void x(cC param1, J param2, Dw param3) {
        // Body not recovered from the recovered class file.
        throw new UnsupportedOperationException("not recovered");
    }

}
