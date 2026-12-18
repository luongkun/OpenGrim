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
import org.jspecify.annotations.Nullable;

public class xG extends xC {
   private final bN O;
   private final AQ G;
   private final bZ v;
   private final ri g;
   private final ri J;
   private final ri R;
   private final ri F;
   private final ri k;
   private final ri o;
   private final AQ L;
   private @Nullable lz q;
   private int I;
   private double c;
   private static long a;
   private static String b;
   private static long[] d;
   private static ConcurrentMap f;
   private static Map h;
   private static Object[] j;
   private static String[] l;

   public xG() {
      long var1 = a ^ 82367778909983L;
      super(eu.B(21, false, zO.c));
      this.O = b<"e">(
         b<"e">(
            b<"e">(
               b<"e">(b<"e">(new bN(this, "Threshold"), 0.1, -431122366102418136L, var1), 3.0, -430905195380095425L, var1),
               15.0,
               -430249135888243045L,
               var1
            ),
            4.0,
            -428154444474487407L,
            var1
         ),
         b,
         -429595912455814540L,
         var1
      );
      this.G = (AQ)b<"e">(new AQ(this, "Anchor Player"), false, -429809573286958452L, var1);
      this.v = new bZ(
         this,
         b<"í">(
            new int[]{
               77,
               111,
               100,
               101
            },
            -431629463719793163L,
            var1
         )
      );
      bZ var10003 = this.v;
      this.g = new ri(var10003, "Bucket");
      this.J = new ri(
         this.v,
         b<"í">(
            new int[]{
               83,
               108,
               105,
               109,
               101
            },
            -431629463719793163L,
            var1
         )
      );
      this.R = new ri(
         this.v,
         b<"í">(
            new int[]{
               72,
               111,
               110,
               101,
               121
            },
            -431629463719793163L,
            var1
         )
      );
      var10003 = this.v;
      this.F = new ri(var10003, "Cobweb");
      var10003 = this.v;
      this.k = new ri(var10003, "HayBale");
      var10003 = this.v;
      this.o = new ri(var10003, "Cherry");
      this.L = (AQ)b<"e">(
         (AQ)b<"e">(new AQ(this, "Pick Up"), false, -429809573286958452L, var1), this.g::P, -430584973747575004L, var1
      );
   }

   @Override
   public native void W();

   @EventHandler
   public native void t(Y4 var1);

   @EventHandler
   public native void e(Y5 var1);

   @EventHandler
   public native void O(Jb var1);

   private native double m(Object[] var1);

   private native boolean r(Object[] var1);

   private native int g(Object[] var1);

   private native boolean J(Object[] var1);

   private native boolean Q(Object[] var1);

   private native @Nullable wX K(Object[] var1);

   private native @Nullable lz c(Object[] var1);

   private native void k(Object[] var1);

   static {
      Loader.initClass(xG.class);
      _c2dc310922667994df42cd2b356a9a50();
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

   private static native void _c2dc310922667994df42cd2b356a9a50();
}
