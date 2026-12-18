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

public class xp extends xC {
   private final bN d;
   private final aZ v;
   private boolean M;
   private wX N;
   private static long a;
   private static String b;
   private static long[] c;
   private static ConcurrentMap f;
   private static Map g;
   private static Object[] h;
   private static String[] j;

   public xp() {
      long var1 = a ^ 21711215433909L;
      super(eu.B(a<"o">(29915, 1553938275444561800L ^ var1), false, zO.c));
      int[] var10004 = new int[a<"o">(23111, 2671053248061028619L ^ var1)];
      var10004[0] = a<"o">(1164, 7562819780250691549L ^ var1);
      var10004[1] = a<"o">(12446, 2060891767956132802L ^ var1);
      var10004[2] = a<"o">(12446, 2060891767956132802L ^ var1);
      var10004[3] = a<"o">(13621, 1736807380754650733L ^ var1);
      var10004[4] = a<"o">(18966, 240360541988301132L ^ var1);
      var10004[5] = a<"o">(12446, 2060891767956132802L ^ var1);
      var10004[a<"o">(509, 1491021206905643683L ^ var1)] = a<"o">(14316, 2379398722993378494L ^ var1);
      var10004[a<"o">(28239, 3042327962359991579L ^ var1)] = a<"o">(21620, 6359014684390635298L ^ var1);
      this.d = b<"å">(
         b<"å">(
            b<"å">(
               b<"å">(b<"å">(new bN(this, b<"W">(var10004, 7820156262892820643L, var1)), 1.0, 7825799326750253701L, var1), 0.0, 7826579494439343238L, var1),
               10.0,
               7825639345153146455L,
               var1
            ),
            0.0,
            7822935390421336541L,
            var1
         ),
         b,
         7826859705384979816L,
         var1
      );
      this.v = b<"W">(7826928724344981032L, var1);
   }

   @Override
   public native void W();

   @EventHandler
   public native void y(Y4 var1);

   @EventHandler
   public native void g(Y5 var1);

   private native zA K(Object[] var1);

   private native zA G(Object[] var1);

   private native lz r(Object[] var1);

   private native mz M(Object[] var1);

   private native boolean D(Object[] var1);

   private native boolean x(Object[] var1);

   private native iq f(Object[] var1);

   private native void O(Object[] var1);

   static {
      Loader.initClass(xp.class);
      _73ed2fb7b99c3e8be5a9cd619914e067();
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

   private static native void _73ed2fb7b99c3e8be5a9cd619914e067();
}
