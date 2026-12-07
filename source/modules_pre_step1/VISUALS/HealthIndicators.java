/*
 * Grim Client 5.0 - recovered module source
 *
 * Module: Health Indicators (id 91)
 * Category: VISUALS
 * Original class: a.uQ
 * Description: Displays player health above their heads
 *
 * Recovered surface: 3 field(s), 2 method(s).
 * Native core: 0 native declaration(s); no native methods.
 * Unrecovered bodies: 1.
 * Setting labels (and some string constants) came from the client's
 * encrypted constant pool; tables that could not be decrypted offline are
 * marked "encrypted option labels".
 */

package recovered.modules.visuals;

public class HealthIndicators extends xC {
    private final AB boolSetting;
    private final bN sliderSetting;
    private final AQ modeSetting;

    public HealthIndicators() {
        // Module descriptor and settings.
        super(eu.B("Health Indicators", false, zO.Z));
        this.boolSetting = new AB(this).U(true).p(true);
        this.sliderSetting = new bN(this, N9.N(/* encrypted option labels */)).N(1.0).j(1.0).B(30.0).F(10.0);
        this.modeSetting = new AQ(this, N9.N(/* encrypted option labels */)).A(false);

        // Runtime state and callbacks.
        this.boolSetting.H().O();
    }

    @EventHandler
    public void s(YQ param1) {
        // Body not recovered from the recovered class file.
        throw new UnsupportedOperationException("not recovered");
    }

}
