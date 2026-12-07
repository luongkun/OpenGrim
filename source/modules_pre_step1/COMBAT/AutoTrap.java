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
        // Not recovered: 17 field initialiser(s) were built through the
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
        // Body not recovered: decompiler produced unstructured control flow.
    }

    protected native boolean o(F_ var1);   // native-core EA 0x46ef3a0b62b0

    protected native void j(F_ var1);   // native-core EA 0x46ef3a0bb450

    protected native List<wX> V();   // native-core EA 0x46ef3a0c0ec0

    private List X(Object[] var1_1) {
        // Body not recovered: original body was reduced to encrypted-constant decoder calls.
    }

    private native boolean p(Object[] var1);   // native-core EA 0x46ef3a0c3900

    private native boolean d(int var1, int var2, short var3);   // native-core EA 0x46ef3a0ca1a0

    private native boolean n(long var1, Pg var3);   // native-core EA 0x46ef3a0cde70

    private native boolean u(Object[] var1);   // native-core EA 0x46ef3a0d1880

    private static native Set p(Object[] var0);   // native-core EA 0x46ef3a0dd800

    private List R(Object[] objectArray) {
        // Body not recovered: original body was reduced to encrypted-constant decoder calls.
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
        // Body not recovered: decompiler produced unstructured control flow.
    }

    private boolean lambda$getBlocks$9(long l, wX wX2) {
        // Body not recovered: decompiler produced unstructured control flow.
    }

    private static wX lambda$getBlocks$8(int n, byte by, int n2, wX wX2) {
        // Body not recovered: original body was reduced to encrypted-constant decoder calls.
    }

    private static wX lambda$getBlocks$7(long l, int n, wX wX2) {
        // Body not recovered: original body was reduced to encrypted-constant decoder calls.
    }

    private static wX lambda$getBlocks$6(int n, long l, wX wX2) {
        // Body not recovered: original body was reduced to encrypted-constant decoder calls.
    }

    private static void lambda$getBlocks$5(long l, List list, wX wX2) {
        // Body not recovered: original body was reduced to encrypted-constant decoder calls.
    }

    private static wX lambda$getBlocks$4(int n, int n2, int n3, int n4, wX wX2) {
        // Body not recovered: original body was reduced to encrypted-constant decoder calls.
    }

    private static void lambda$getBlocks$3(List list, long l, int n, wX wX2) {
        // Body not recovered: original body was reduced to encrypted-constant decoder calls.
    }

    private static wX lambda$getBlocks$2(int n, long l, wX wX2) {
        // Body not recovered: original body was reduced to encrypted-constant decoder calls.
    }

    private static void lambda$getBlocks$1(List list, byte by, int n, int n2, wX wX2) {
        // Body not recovered: original body was reduced to encrypted-constant decoder calls.
    }

    private static wX lambda$getBlocks$0(long l, int n, wX wX2) {
        // Body not recovered: original body was reduced to encrypted-constant decoder calls.
    }

    private native Boolean lambda$new$3(long var1);   // native-core EA 0x46ef3a0dfe10

    private static native Double lambda$new$2(long var0, wX var2);   // native-core EA 0x46ef3a0e2f20

    private native boolean lambda$new$1(long var1, i9 var3);   // native-core EA 0x46ef3a0e5ba0

    private native boolean lambda$new$0(long var1, wX var3);   // native-core EA 0x46ef3a0fac90
}
