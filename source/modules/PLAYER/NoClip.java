/*
 * Module: No Clip
 * ID: 55
 * Category: PLAYER
 * Description: Allows targeting through selected entities and blocks
 *
 * Recovered from a.uL in grim-client-5.0.jar.
 * Native method addresses are the exact JNINativeMethod function pointers
 * recovered from native-core.dll (image base 0x46EF35AF0000).
 */

package recovered.modules.player;

/**
 * No Clip
 *
 * <p>Allows targeting through selected entities and blocks</p>
 *
 * <p>Setting labels are stored in the encrypted native string table and are not
 * reproduced here. Every setting object and its type survive. Recovered
 * numeric bounds/defaults are listed per field; values that only exist in the
 * encrypted native table are noted rather than guessed. Names below are
 * structural and map 1:1 to the original fields listed in each comment.</p>
 */
public class NoClip extends xC {

    /* ------------------------------------------------------------------
     * Settings
     * ------------------------------------------------------------------ */

    /*block/item set (bA: Set<jW>). Original field {@code d}. */
    private final bA blockSet1;

    /*select setting (bZ: integer index). Original field {@code N}. */
    private final bZ mode1;

    /*option of a bZ select setting (ri). Original field {@code X}. */
    private final ri option1;

    /*option of a bZ select setting (ri). Original field {@code j}. */
    private final ri option2;

    /*multi-select group (bu: list of rR). Original field {@code D}. */
    private final bu group1;

    /*option of a bu multi-select group (rR). Original field {@code a}. */
    private final rR groupOption1;

    /*option of a bu multi-select group (rR). Original field {@code L}. */
    private final rR groupOption2;

    /*block/item set (bA: Set<jW>). Original field {@code J}. */
    private final bA blockSet2;

    /* ------------------------------------------------------------------
     * Recovered state
     * ------------------------------------------------------------------ */

    /** Original field {@code G}. */
    private final AI component1;

    /** Original field {@code z}. */
    private final AI component2;

    public NoClip() {
        super(eu.B(55, false, zO.z));
        this.blockSet1 = new bA(this, null /* label: encrypted in native-core */);
        this.component1 = new AI(this, null /* label: encrypted in native-core */);
        this.mode1 = new bZ(this, null /* label: encrypted in native-core */);
        this.option1 = new ri(this.mode1, null /* label: encrypted in native-core */);
        this.option2 = new ri(this.mode1, null /* label: encrypted in native-core */);
        this.group1 = new bu(this, null /* label: encrypted in native-core */);
        this.groupOption1 = new rR(this.group1, null /* label: encrypted in native-core */);
        this.groupOption2 = new rR(this.group1, null /* label: encrypted in native-core */);
        this.blockSet2 = new bA(this, null /* label: encrypted in native-core */);
        this.component2 = new AI(this, null /* label: encrypted in native-core */);

        // Conditional visibility/listener bindings recovered from the original constructor:
        //   this.blockSet2 shown when this.option2 is selected
    }

    @EventHandler
    public void X(J6 event) {
        long l;
        block20: {
            NoClip uL2;
            block19: {
                CallSite callSite;
                block17: {
                    block18: {
                        long l2;
                        block15: {
                            block16: {
                                l = b ^ 0x36CD5E5D2DF1L;
                                l2 = l ^ 0x529333EB91B8L;
                                callSite = NoClip.b("\u00e4", (long)6241186627367082956L, (long)l);
                                try {
                                    try {
                                        uL2 = this;
                                        if (callSite != false) break block15;
                                        if (NoClip.b("\u00c4", (Object)((Object)uL2), (long)6233618915115986957L, (long)l) != false) break block16;
                                    }
                                    catch (Pl pl) {
                                        throw NoClip.b("\u00e4", (Object)((Object)pl), (long)6240257644720311675L, (long)l);
                                    }
                                    return;
                                }
                                catch (Pl pl) {
                                    throw NoClip.b("\u00e4", (Object)((Object)pl), (long)6240257644720311675L, (long)l);
                                }
                            }
                            uL2 = this;
                        }
                        try {
                            try {
                                if (callSite != false) break block17;
                                Object[] objectArray = new Object[1];
                                objectArray[0] = l2;
                                if (uL2.B(objectArray)) break block18;
                            }
                            catch (Pl pl) {
                                throw NoClip.b("\u00e4", (Object)((Object)pl), (long)6240257644720311675L, (long)l);
                            }
                            return;
                        }
                        catch (Pl pl) {
                            throw NoClip.b("\u00e4", (Object)((Object)pl), (long)6240257644720311675L, (long)l);
                        }
                    }
                    uL2 = this;
                }
                try {
                    try {
                        if (callSite != false) break block19;
                        if (NoClip.b("\u00c4", (Object)uL2.j, (long)6233085031264643047L, (long)l) == false) break block20;
                    }
                    catch (Pl pl) {
                        throw NoClip.b("\u00e4", (Object)((Object)pl), (long)6240257644720311675L, (long)l);
                    }
                    uL2 = this;
                }
                catch (Pl pl) {
                    throw NoClip.b("\u00e4", (Object)((Object)pl), (long)6240257644720311675L, (long)l);
                }
            }
            try {
                if (NoClip.b("\u00c4", (Object)uL2.J, (Object)NoClip.b("\u00c4", (Object)NoClip.b("\u00c4", (Object)j6, (long)6233988356872610517L, (long)l), (long)6240150942180169648L, (long)l), (long)6233158041945615383L, (long)l) == false) {
                    return;
                }
            }
            catch (Pl pl) {
                throw NoClip.b("\u00e4", (Object)((Object)pl), (long)6240257644720311675L, (long)l);
            }
        }
        NoClip.b("\u00c4", (Object)j6, (boolean)true, (long)6241219287575167433L, (long)l);
        NoClip.b("\u00c4", (Object)j6, (Object)NoClip.b("\u00c4", (Object)NoClip.b("\u00c4", (Object)NoClip.b("\u00e4", (long)6241339520797459436L, (long)l), (long)6233562145281324636L, (long)l), (long)6233903680966448430L, (long)l), (long)6241749650513599734L, (long)l);
    }

    @EventHandler
    public void w(Jf event) {
        NoClip uL2;
        long l;
        block7: {
            block8: {
                l = b ^ 0x3FD07FE8C1D2L;
                CallSite callSite = NoClip.b("\u00e4", (long)-4990499424941115409L, (long)l);
                try {
                    try {
                        uL2 = this;
                        if (callSite != false) break block7;
                        if (NoClip.b("\u00c4", (Object)((Object)uL2), (long)-4998632208843334610L, (long)l) != false) break block8;
                    }
                    catch (Pl pl) {
                        throw NoClip.b("\u00e4", (Object)((Object)pl), (long)-4991448131120029352L, (long)l);
                    }
                    return;
                }
                catch (Pl pl) {
                    throw NoClip.b("\u00e4", (Object)((Object)pl), (long)-4991448131120029352L, (long)l);
                }
            }
            uL2 = this;
        }
        try {
            if (NoClip.b("\u00c4", (Object)uL2.d, (Object)NoClip.b("\u00c4", (Object)NoClip.b("\u00c4", (Object)NoClip.b("T", (long)-4991247455071453921L, (long)l), (long)-4990291628508246065L, (long)l), (long)-4998479847125099377L, (long)l), (long)-4991607772518783574L, (long)l) == false) {
                return;
            }
        }
        catch (Pl pl) {
            throw NoClip.b("\u00e4", (Object)((Object)pl), (long)-4991448131120029352L, (long)l);
        }
        CallSite callSite = NoClip.b("\u00c4", (Object)jf, (long)-4991485262012549307L, (long)l);
        CallSite callSite2 = NoClip.b("\u00c4", (Object)NoClip.b("\u00c4", (Object)NoClip.b("T", (long)-4991247455071453921L, (long)l), (long)-4990291628508246065L, (long)l), (long)-4998365785381042806L, (long)l);
        CallSite callSite3 = NoClip.b("\u00c4", (Object)NoClip.b("T", (long)-4991247455071453921L, (long)l), (long)-4990244264041841182L, (long)l);
        NoClip.b("\u00c4", (Object)NoClip.b("T", (long)-4991247455071453921L, (long)l), (Object)NoClip.b("\u00c4", (Object)NoClip.b("\u00c4", (Object)NoClip.b("\u00e4", (long)-4990348869066248241L, (long)l), (long)-4998339074417823112L, (long)l), (Object)callSite3, (double)callSite2, (float)callSite, (boolean)false, (long)-4990664612132236074L, (long)l), (long)-4998082294500266378L, (long)l);
        NoClip.b("\u00c4", (Object)jf, (boolean)true, (long)-4991022833046701190L, (long)l);
    }

    // native-core: 0x46ef412ce290
    private native boolean B(Object[] args);
}