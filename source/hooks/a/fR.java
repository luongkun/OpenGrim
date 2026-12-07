/*
 * Grim Client 5.0 - Hook/Mixin source (recovered)
 *
 * Original class : a.fR
 * Original path  : recovery-bundle/hooks/a/fR.java
 * Kind           : native module-state bridge
 *
 * Role:
 *   Maps the numeric module ids used by the native core to the offline module
 *   registry. The original class initializer called native.Loader.initClass and
 *   a private native decoder bootstrap; that bootstrapper and its private
 *   reflection helpers are removed here. The six public native entry points
 *   and the delegating isEnabled check are preserved.
 *
 * Recovered from grim-client-5.0.jar with CFR 0.152. Native declarations are
 * marked below. This file is a reference copy, not compilable source.
 */

package a;

import java.lang.invoke.MethodHandle;

public class fR {
    private static vP T;
    private static long a;
    private static Object[] b;
    private static String[] c;

    // Native method: implemented in native-core.dll
    public static native void T(MethodHandle[] var0);

    // Native method: implemented in native-core.dll
    public static native int B();

    // Native method: implemented in native-core.dll
    public static native int B(int var0);

    // Native method: implemented in native-core.dll
    public static native boolean p(int var0);

    // Native method: implemented in native-core.dll
    public static native void c(int var0);

    public static boolean t(int n) {
        return OfflineModuleState.isEnabled(n);
    }

    // Native method: implemented in native-core.dll
    public static native void G();
}