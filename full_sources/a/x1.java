package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import native.Loader;

public class x1 {
   private final CNH j;
   private final Pg a;
   private int A;
   private int g;
   private int O;
   private static long b;
   private static Object[] c;
   private static String[] d;

   private x1(CNH var1, long var2) {
      var2 = b ^ var2;
      super();
      this.j = var1;
      this.a = a<"ä">(a<"ä">(a<"É">(1841250150934850546L, var2), 1841391475522632763L, var2), var1, 1841301481935502170L, var2);
   }

   public native CNH u();

   public Pg N() {
      return this.a;
   }

   public int P() {
      return this.g;
   }

   public native int E();

   public int N() {
      return Math.max(0, this.g - this.O);
   }

   static {
      Loader.initClass(x1.class);
      _fecac108500aac00307ad8d1275232a0();
   }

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

   private static native void _fecac108500aac00307ad8d1275232a0();
}
