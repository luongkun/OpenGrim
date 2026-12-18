package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;
import native.Loader;

public class UG {
   private final CFY k;
   private int c;
   private int h;
   private int A;
   private mz n;
   private int d;
   private int U;
   private int t;
   private W5 W;
   private static long a;
   private static String b;
   private static long[] e;
   private static ConcurrentMap f;
   private static Map g;
   private static Object[] i;
   private static String[] j;

   public UG() {
      long var1 = a ^ 37136590452518L;
      super();
      this.k = new CFY();
      this.c = a<"b">(16219, 5646837851059771844L ^ var1);
      this.A = a<"b">(7329, 1414897933471218239L ^ var1);
      this.d = a<"b">(16219, 5646837851059771844L ^ var1);
   }

   public native int F(int var1);

   public native mz Q();

   public native W5 u(zr var1, int var2);

   static {
      Loader.initClass(UG.class);
      _54808b41f72782448aeccfcd147ebb3f();
   }

   private static native Pl a(Pl var0);

   private static native String a(byte[] var0);

   private static native int a(int var0, long var1);

   private static native int a(int var0, long var1, int var3, int var4, long var5);

   private static native int a(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite a(Lookup var0, String var1, MethodType var2);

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

   private static native CallSite b(Lookup var0, String var1, MethodType var2);

   private static native void _54808b41f72782448aeccfcd147ebb3f();
}
