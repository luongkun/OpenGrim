/*
 * Grim Client 5.0 - recovered module source
 *
 * Module: Auto Trap (id 11)
 * Category: COMBAT
 * Original class: a.hi
 * Description: Automatically traps nearby enemies
 *
 * Recovered surface: 17 field(s), 52 method(s).
 * Member dump: 23 field(s), 71 method(s) (module_members.csv).
 * Native core: 37 native declaration(s); 37/37 annotated with exact native-core EAs.
 * Unrecovered bodies: 15.
 * Setting labels, option tables and constructor initialisers live in
 * the client's encrypted constant pool; settings are declared by type
 * but their labels, options and defaults were not recovered offline.
 */

package recovered.modules.combat;

import java.util.Comparator;
import java.util.List;
import java.util.Set;
import java.util.function.Predicate;

public class AutoTrap extends hS {
    private final bZ modeSetting;
    private final ri modeEntry;
    private final ri modeEntry2;
    private final ri modeEntry3;
    private final bA blockListSetting;
    private final AQ boolSetting;
    private final bA blockListSetting2;
    private final bu groupSetting;
    private final rR groupOption;
    private final rR groupOption2;
    private final bZ modeSetting2;
    private final ri modeEntry4;
    private final ri modeEntry5;
    private final bN numberSetting;
    private final Predicate<wX> _t;
    private final Predicate<i9> _j;
    private final Comparator<wX> n;

    public AutoTrap() {
        super(11);
        // encrypted constant pool (decoder calls removed).
    }

    protected native Priority Q();   // native-core EA 0x46ef3a09a6f0

    protected native boolean V();   // native-core EA 0x46ef3a09aff0

    protected native boolean v();   // native-core EA 0x46ef3a09bac0

    protected native boolean D();   // native-core EA 0x46ef3a09bd20

    protected native boolean E();   // native-core EA 0x46ef3a09d360

    protected native boolean W(Pg var1);   // native-core EA 0x46ef3a09d370

    protected native C01 D();   // native-core EA 0x46ef3a09ffd0

    protected native boolean i(F_ var1);   // native-core EA 0x46ef3a0a4c10

    protected mK Z(F_ f_) {
        List<wX> list;
        block4: {
            List<wX> list2;
            long l;
            long l2;
            block5: {
                long l3;
                long l4 = l3 = cb ^ 0x4AA214DB052FL;
                l2 = l4 ^ 0x71017E4BAC06L;
                l = l4 ^ 0x3153F375D446L;
                list2 = this.V();
                CallSite callSite = AutoTrap.f("\u00ba", (long)3196511169692286843L, (long)l3);
                try {
                    try {
                        list = list2;
                        if (callSite == false) break block4;
                        if (!list.isEmpty()) break block5;
                    }
                    catch (Pl pl) {
                        throw AutoTrap.f("\u00ba", (Object)((Object)pl), (long)3199699785519419678L, (long)l3);
                    }
                    return null;
                }
                catch (Pl pl) {
                    throw AutoTrap.f("\u00ba", (Object)((Object)pl), (long)3199699785519419678L, (long)l3);
                }
            }
            list = list2.stream().map(wX2 -> {
                l2 = cb ^ l2;
                return AutoTrap.f("\u00dc", (Object)AutoTrap.f("\u00dc", (Object)AutoTrap.f("\u00dc", (Object)AutoTrap.f("\u00dc", (Object)AutoTrap.f("\u00ba", (Object)wX2, (long)-6251787600758059012L, (long)l2), (Object)f_, (long)-6265411448962731237L, (long)l2), this._j, (long)-6253470323915545347L, (long)l2), (Object)this.Y(), (long)-6255174045499342295L, (long)l2), (long)-6265741773836958045L, (long)l2);
            }).filter(mK2 -> {
                int n;
                block5: {
                    block4: {
                        l = cb ^ l;
                        CallSite callSite = AutoTrap.f("\u00ba", (long)-3364616541924067378L, (long)l);
                        try {
                            try {
                                if (mK2 == null) break block4;
                                double d = this.E((mK)mK2) - (double)AutoTrap.f("\u00dc", (Object)this.a, (long)-3354150253572397427L, (long)l);
                                n = d == 0.0 ? 0 : (d < 0.0 ? -1 : 1);
                                if (callSite != false) break block5;
                            }
                            catch (Pl pl) {
                                throw AutoTrap.f("\u00ba", (Object)((Object)pl), (long)-3354392188976976885L, (long)l);
                            }
                            if (n >= 0) break block4;
                        }
                        catch (Pl pl) {
                            throw AutoTrap.f("\u00ba", (Object)((Object)pl), (long)-3354392188976976885L, (long)l);
                        }
                        n = 1;
                        break block5;
                    }
                    n = 0;
                }
                return n != 0;
            }).toList();
        }
        List<wX> list3 = list;
        return this.z(list3);
    }

    protected native boolean o(F_ var1);   // native-core EA 0x46ef3a0b62b0

    protected native void j(F_ var1);   // native-core EA 0x46ef3a0bb450

    protected native List<wX> V();   // native-core EA 0x46ef3a0c0ec0

    private List X(Object[] local1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         *
         * org.benf.cfr.reader.util.ConfusedCFRException: Extractable last case doesn't follow previous, and can't clone.
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.SwitchReplacer.examineSwitchContiguity(SwitchReplacer.java:611)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.SwitchReplacer.replaceRawSwitches(SwitchReplacer.java:94)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:517)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doClass(Driver.java:84)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:78)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    private native boolean p(Object[] var1);   // native-core EA 0x46ef3a0c3900

    private native boolean d(int var1, int var2, short var3);   // native-core EA 0x46ef3a0ca1a0

    private native boolean n(long var1, Pg var3);   // native-core EA 0x46ef3a0cde70

    private native boolean u(Object[] var1);   // native-core EA 0x46ef3a0d1880

    private static native Set p(Object[] var0);   // native-core EA 0x46ef3a0dd800

    private List R(Object[] objectArray) {
        long l = (Long)objectArray[1];
        long l2 = (l = cb ^ l) ^ 0x62B16D2A00D4L;
        int n = (int)(l2 >>> 48);
        long l3 = l2 << 16 >>> 16;
        ArrayList arrayList = new ArrayList();
        ((List)objectArray[0]).stream().map(wX::W).filter(this._t).filter(arg_0 -> AutoTrap.lambda$addHelpers$0((char)n, l3, arg_0)).forEach(arrayList::add);
        return arrayList;
    }

    public native bZ s();   // native-core EA 0x46ef3a0ded10

    public native ri n();   // native-core EA 0x46ef3a0dee10

    public native ri h();   // native-core EA 0x46ef3a0def10

    public native ri L();   // native-core EA 0x46ef3a0df010

    public native bA w();   // native-core EA 0x46ef3a0df110

    public native AQ U();   // native-core EA 0x46ef3a0df210

    public native bA m();   // native-core EA 0x46ef3a0df310

    public native bu y();   // native-core EA 0x46ef3a0df410

    public native rR S();   // native-core EA 0x46ef3a0df510

    public native rR j();   // native-core EA 0x46ef3a0df610

    public native bZ N();   // native-core EA 0x46ef3a0df710

    public native ri w();   // native-core EA 0x46ef3a0df810

    public native ri D();   // native-core EA 0x46ef3a0df910

    public native bN L();   // native-core EA 0x46ef3a0dfa10

    public native Predicate<wX> T();   // native-core EA 0x46ef3a0dfb10

    public native Predicate<i9> s();   // native-core EA 0x46ef3a0dfc10

    public native Comparator<wX> A();   // native-core EA 0x46ef3a0dfd10

    private static boolean lambda$addHelpers$0(char c, long l, wX wX2) {
        Object object;
        block9: {
            long l2 = ((long)c << 48 | l << 16 >>> 16) ^ cb;
            CallSite callSite = AutoTrap.f("\u00ba", (long)-7455841472865901985L, (long)l2);
            int n = ((CallSite)callSite).length;
            CallSite callSite2 = AutoTrap.f("\u00ba", (long)-7456177369300517370L, (long)l2);
            int n2 = 0;
            while (n2 < n) {
                CallSite callSite3;
                block7: {
                    block8: {
                        block10: {
                            CallSite callSite4 = callSite[n2];
                            try {
                                try {
                                    try {
                                        callSite3 = callSite2;
                                        if (1L >= l) break block7;
                                        if (callSite3 != false) break block8;
                                        object = AutoTrap.f("\u00dc", (Object)AutoTrap.f("\u00dc", (Object)AutoTrap.f("\u00dc", (Object)AutoTrap.f("\u00f8", (long)-7440447114980528540L, (long)l2), (long)-7457405429454738932L, (long)l2), (Object)AutoTrap.f("\u00dc", (Object)wX2, (Object)AutoTrap.f("\u00dc", (Object)AutoTrap.f("\u00dc", (Object)callSite4, (long)-7455237196356552687L, (long)l2), (long)-7442172647148671019L, (long)l2), (long)-7456123907764121116L, (long)l2), (long)-7441719482026279027L, (long)l2), (long)-7455312311890022251L, (long)l2);
                                        if (callSite2 != false) break block9;
                                    }
                                    catch (Pl pl) {
                                        throw AutoTrap.f("\u00ba", (Object)((Object)pl), (long)-7441385670669376061L, (long)l2);
                                    }
                                    if (object) break block10;
                                }
                                catch (Pl pl) {
                                    throw AutoTrap.f("\u00ba", (Object)((Object)pl), (long)-7441385670669376061L, (long)l2);
                                }
                                return false;
                            }
                            catch (Pl pl) {
                                throw AutoTrap.f("\u00ba", (Object)((Object)pl), (long)-7441385670669376061L, (long)l2);
                            }
                        }
                        ++n2;
                    }
                    callSite3 = callSite2;
                }
                if (callSite3 == false) continue;
            }
            object = true;
        }
        return object;
    }

    private boolean lambda$getBlocks$9(long l, wX wX2) {
        boolean bl;
        block2: {
            block3: {
                l = cb ^ l;
                CallSite callSite = AutoTrap.f("\u00dc", (Object)AutoTrap.f("\u00dc", (Object)AutoTrap.f("\u00f8", (long)7659569648099302550L, (long)l), (long)7670619192186640638L, (long)l), (Object)wX2, (long)7659436908680564095L, (long)l);
                CallSite callSite2 = AutoTrap.f("\u00ba", (long)7670805446879005940L, (long)l);
                try {
                    bl = this._j.test((i9)callSite);
                    if (callSite2 != false) break block2;
                    if (bl) break block3;
                }
                catch (Pl pl) {
                    throw AutoTrap.f("\u00ba", (Object)((Object)pl), (long)7658540418082150193L, (long)l);
                }
                bl = true;
                break block2;
            }
            bl = false;
        }
        return bl;
    }

    private static wX lambda$getBlocks$8(int n, byte by, int n2, wX wX2) {
        long l = ((long)n << 32 | (long)by << 56 >>> 32 | (long)n2 << 40 >>> 40) ^ cb;
        return AutoTrap.f("\u00dc", (Object)wX2, (int)2, (long)-8088364683539524794L, (long)l);
    }

    private static wX lambda$getBlocks$7(long l, int n, wX wX2) {
        l = cb ^ l;
        return AutoTrap.f("\u00dc", (Object)wX2, (int)(n + 1), (long)-8730583519142058212L, (long)l);
    }

    private static wX lambda$getBlocks$6(int n, long l, wX wX2) {
        l = cb ^ l;
        return AutoTrap.f("\u00dc", (Object)wX2, (int)n, (long)4279968278557874863L, (long)l);
    }

    private static void lambda$getBlocks$5(long l, List list, wX wX2) {
        l = cb ^ l;
        list.add(wX2);
        list.add(AutoTrap.f("\u00dc", (Object)wX2, (long)2575745626904898474L, (long)l));
        list.add(AutoTrap.f("\u00dc", (Object)wX2, (int)3, (long)2558208757910913610L, (long)l));
    }

    private static wX lambda$getBlocks$4(int n, int n2, int n3, int n4, wX wX2) {
        long l = ((long)n << 32 | (long)n2 << 48 >>> 32 | (long)n3 << 48 >>> 48) ^ cb;
        return AutoTrap.f("\u00dc", (Object)wX2, (int)n4, (long)1519914936880002269L, (long)l);
    }

    private static void lambda$getBlocks$3(List list, long l, int n, wX wX2) {
        l = cb ^ l;
        list.add(wX2);
        list.add(AutoTrap.f("\u00dc", (Object)wX2, (long)1961558367724802860L, (long)l));
        list.add(AutoTrap.f("\u00dc", (Object)wX2, (int)n, (long)1947433824511261388L, (long)l));
    }

    private static wX lambda$getBlocks$2(int n, long l, wX wX2) {
        l = cb ^ l;
        return AutoTrap.f("\u00dc", (Object)wX2, (int)n, (long)-1675351893508224651L, (long)l);
    }

    private static void lambda$getBlocks$1(List list, byte by, int n, int n2, wX wX2) {
        long l = ((long)by << 56 | (long)n << 32 >>> 8 | (long)n2 << 40 >>> 40) ^ cb;
        list.add(wX2);
        list.add(AutoTrap.f("\u00dc", (Object)wX2, (long)-6930851216486189191L, (long)l));
    }

    private static wX lambda$getBlocks$0(long l, int n, wX wX2) {
        l = cb ^ l;
        return AutoTrap.f("\u00dc", (Object)wX2, (int)n, (long)1461414916658820493L, (long)l);
    }

    private native Boolean lambda$new$3(long var1);   // native-core EA 0x46ef3a0dfe10

    private static native Double lambda$new$2(long var0, wX var2);   // native-core EA 0x46ef3a0e2f20

    private native boolean lambda$new$1(long var1, i9 var3);   // native-core EA 0x46ef3a0e5ba0

    private native boolean lambda$new$0(long var1, wX var3);   // native-core EA 0x46ef3a0fac90
}