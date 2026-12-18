package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;
import native.Loader;

public class Re {
   private static int o;
   static int b;
   private static String O;
   private final long x;
   private final long S;
   private static boolean M;
   private static long a;
   private static String[] c;
   private static ConcurrentMap d;
   private static Map e;
   private static long[] f;
   private static ConcurrentMap g;
   private static Map h;
   private static Object[] i;
   private static String[] j;

   public Re(long var1) {
      long var3 = a ^ 5962115530212L;
      super();
      fX var5 = fX.x(var1);
      long var6 = var5.y();
      long var8 = var5.y();
      ByteBuffer var10 = ByteBuffer.wrap(G(a<"u">(8070, 2708967297076289659L ^ var3)));
      fX var11 = new fX(var10.getLong(0) ^ var6, var10.getLong(b<"l">(4375, 4933340142302318357L ^ var3)) ^ var8);
      this.x = var11.y();
      this.S = var11.y();
   }

   public static native boolean q(int var0);

   public static native boolean U(int var0);

   public native boolean N(int var1, int var2, int var3);

   private static native byte[] G(String var0);

   public static void r(boolean var0) {
      M = var0;
   }

   public static boolean j() {
      return M;
   }

   public static boolean D() {
      boolean var0 = j();
      return !var0;
   }

   static {
      Loader.initClass(Re.class);
      _f53afee06d0875405f53a2c723318a09();
   }

   private static native IllegalStateException a(IllegalStateException var0);

   private static native String a(byte[] var0);

   private static native String a(int var0, long var1);

   private static native String a(int var0, long var1, String var3, int var4, long var5);

   private static native Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite a(Lookup var0, String var1, MethodType var2);

   private static native int b(int var0, long var1);

   private static native int a(int var0, long var1, int var3, int var4, long var5);

   private static native int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite b(Lookup var0, String var1, MethodType var2);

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

   private static native CallSite c(Lookup var0, String var1, MethodType var2);

   private static native void _f53afee06d0875405f53a2c723318a09();
}
