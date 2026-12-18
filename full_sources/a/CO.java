package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.time.Instant;
import java.time.format.DateTimeParseException;
import java.util.Collection;
import java.util.List;
import java.util.function.Function;
import native.Loader;
import org.jspecify.annotations.Nullable;

public class CO {
   private static dt[] z;
   private static CEm[] w;
   private static du[] d;
   private static zl[] L;
   private static iZ[] v;
   private static gu[] R;
   private static Y[] G;
   private static OJ[] u;
   private static ie[] M;
   private static long a;
   private static Object[] b;
   private static String[] c;

   public static native CEr i(O5 var0);

   public static native bl b(O5 var0);

   public static native boolean d(O5 var0);

   public static native int @Nullable [] b(O5 var0);

   public static native List<NZ> o(O5 var0);

   public static native L6<HB> o(O5 var0);

   public static native <T> L6<T> Q(O5 var0, Function<String, T> var1);

   public static native bj r(O5 var0);

   public static native Dy<HS> p(O5 var0);

   public static native <T> Dy<T> M(O5 var0, Function<String, T> var1);

   public static native dg l(O5 var0);

   public static native yH g(OK var0);

   public static native yH A(List<Q9> var0);

   public static native yH t(@Nullable String var0);

   public static native yH U(boolean var0);

   public static native yH C(int[] var0);

   public static native yH Z(Collection<String> var0);

   public static native yH a(wf var0);

   public static native yH q(w3 var0);

   public static native yH a(int[] var0, wf var1);

   public static native yH Y(int[] var0, String var1);

   private static native void j(Object[] var0);

   private static native L6 j(Object[] var0);

   private static native Dy w(Object[] var0);

   private static native String L(Object[] var0);

   private static native HB v(long var0, O5 var2);

   private static native HS W(long var0, O5 var2);

   private static native void W(Object[] var0);

   private static native p u(Object[] var0);

   private static native rl r(Object[] var0);

   private static native OK h(Object[] var0);

   private static native List m(Object[] var0);

   private static native List U(Object[] var0);

   private static native List R(Object[] var0);

   private static native @Nullable Instant n(Object @Nullable [] var0);

   private static native Object F(Object[] var0);

   static {
      Loader.initClass(CO.class);
      _ca8da112fa41eacb9f7ec36b44517dad();
   }

   private static native DateTimeParseException a(DateTimeParseException var0);

   private static native int a(long var0, long var2);

   private static native void a();

   private static native Class b(long var0, long var2);

   private static native Field a(Class var0, String var1, Class var2);

   private static native Field b(Class var0, String var1, Class var2);

   private static native Field c(long var0, long var2);

   private static native Method a(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method b(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method d(long var0, long var2);

   private static native MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6);

   private static native Object a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4);

   private static native CallSite a(Lookup var0, String var1, MethodType var2);

   private static native void _ca8da112fa41eacb9f7ec36b44517dad();
}
