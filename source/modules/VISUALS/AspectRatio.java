/*
 * Grim Client 5.0 - recovered module source
 *
 * Module: Aspect Ratio (id 92)
 * Category: VISUALS
 * Original class: a.uf
 * Description: Changes the game's display aspect ratio
 *
 * Recovered surface: 9 field(s), 8 method(s).
 * Native core: 0 native declaration(s); no native methods.
 * Unrecovered bodies: 1.
 * Setting labels (and some string constants) came from the client's
 * encrypted constant pool; tables that could not be decrypted offline are
 * marked "encrypted option labels".
 */

package recovered.modules.visuals;

public class AspectRatio extends xC {
    private final bZ selectSetting;
    private final ri modeEntry;
    private final ri modeEntry2;
    private final ri modeEntry3;
    private final ri modeEntry4;
    private final bN sliderSetting;
    static double I;
    static double E;
    static double f;

    public AspectRatio() {
        // Module descriptor and settings.
        super(eu.B("Aspect Ratio", false, zO.Z));
        this.selectSetting = new bZ(this, N9.N(/* encrypted option labels */));
        this.modeEntry = new ri(this.selectSetting, N9.N(/* encrypted option labels */));
        this.modeEntry2 = new ri(this.selectSetting, N9.N(/* encrypted option labels */));
        this.modeEntry3 = new ri(this.selectSetting, N9.N(/* encrypted option labels */));
        this.modeEntry4 = new ri(this.selectSetting, N9.N(/* encrypted option labels */));
        this.sliderSetting = new bN(this, N9.N(/* encrypted option labels */)).N(0.001).j(0.1F).B(5.0).F(I);

        // Runtime state and callbacks.
        this.sliderSetting.P(this.modeEntry::P);
    }

    public float q() {
        AspectRatio uf2;
        block17: {
            ri ri2;
            long l;
            block15: {
                CallSite callSite;
                block16: {
                    AspectRatio uf3;
                    block13: {
                        block14: {
                            l = b ^ 0x53D9ECA9DF44L;
                            callSite = AspectRatio.b("\u00f4", (long)-2478968638463666799L, (long)l);
                            try {
                                try {
                                    uf3 = this;
                                    if (callSite != null) break block13;
                                    if (!uf3.P()) break block14;
                                }
                                catch (Pl pl) {
                                    throw AspectRatio.b("\u00f4", (Object)((Object)pl), (long)-2479207442979696652L, (long)l);
                                }
                                return (float)I;
                            }
                            catch (Pl pl) {
                                throw AspectRatio.b("\u00f4", (Object)((Object)pl), (long)-2479207442979696652L, (long)l);
                            }
                        }
                        uf3 = this;
                    }
                    try {
                        try {
                            ri2 = uf3.F;
                            if (callSite != null) break block15;
                            if (!ri2.P()) break block16;
                        }
                        catch (Pl pl) {
                            throw AspectRatio.b("\u00f4", (Object)((Object)pl), (long)-2479207442979696652L, (long)l);
                        }
                        return (float)E;
                    }
                    catch (Pl pl) {
                        throw AspectRatio.b("\u00f4", (Object)((Object)pl), (long)-2479207442979696652L, (long)l);
                    }
                }
                try {
                    uf2 = this;
                    if (callSite != null) break block17;
                    ri2 = uf2.q;
                }
                catch (Pl pl) {
                    throw AspectRatio.b("\u00f4", (Object)((Object)pl), (long)-2479207442979696652L, (long)l);
                }
            }
            try {
                if (ri2.P()) {
                    return (float)f;
                }
            }
            catch (Pl pl) {
                throw AspectRatio.b("\u00f4", (Object)((Object)pl), (long)-2479207442979696652L, (long)l);
            }
            uf2 = this;
        }
        return uf2.g.O();
    }

    public bZ i() {
        return this.selectSetting;
    }

    public ri A() {
        return this.modeEntry;
    }

    public ri n() {
        return this.modeEntry2;
    }

    public ri z() {
        return this.modeEntry3;
    }

    public ri O() {
        return this.modeEntry4;
    }

    public bN d() {
        return this.sliderSetting;
    }

}