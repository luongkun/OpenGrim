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
import lombok.Generated;
import native.Loader;

public class hL extends xC {
   private final bc J;
   private final bA o;
   private final AC I;
   private final NJ p;
   private static boolean A;
   private static long a;
   private static long[] b;
   private static ConcurrentMap c;
   private static Map d;
   private static Object[] f;
   private static String[] g;

   public hL() {
      long var1 = a ^ 52191628326909L;
      super(eu.B(a<"e">(19069, 5052683328956363378L ^ var1), false, zO.c));
      this.J = new bc(this);
      int[] var10004 = new int[a<"e">(14438, 7390536621977862246L ^ var1)];
      var10004[0] = a<"e">(12278, 2143555778266667002L ^ var1);
      var10004[1] = a<"e">(17817, 3656294456106122641L ^ var1);
      var10004[2] = a<"e">(17817, 3656294456106122641L ^ var1);
      var10004[3] = a<"e">(32027, 3377380215590929675L ^ var1);
      var10004[4] = a<"e">(7125, 6506294379368948688L ^ var1);
      var10004[5] = a<"e">(18898, 698162955012370880L ^ var1);
      var10004[a<"e">(23882, 7068833796069942605L ^ var1)] = a<"e">(28137, 7755860509325383146L ^ var1);
      var10004[a<"e">(1610, 3034043453079010884L ^ var1)] = a<"e">(4439, 8385818891714079062L ^ var1);
      var10004[a<"e">(1738, 6012297952162889416L ^ var1)] = a<"e">(3231, 3430641727671841945L ^ var1);
      var10004[a<"e">(7606, 688642463621555644L ^ var1)] = a<"e">(7382, 6417464394733003995L ^ var1);
      var10004[a<"e">(17007, 5576466716817160811L ^ var1)] = a<"e">(18898, 698162955012370880L ^ var1);
      var10004[a<"e">(5621, 8491336362598379006L ^ var1)] = a<"e">(24774, 7825472441934862549L ^ var1);
      var10004[a<"e">(11335, 4332995587507491918L ^ var1)] = a<"e">(19069, 5052683328956363378L ^ var1);
      this.o = b<"â">(
         b<"â">(new bA(this, b<"a">(var10004, 471625576493759773L, var1)), CFi.Z, 471714494066538173L, var1),
         new CNc[]{b<"ò">(472631888542001850L, var1), b<"ò">(471007153765320426L, var1), b<"ò">(471496157860919572L, var1)},
         470822654790381440L,
         var1
      );
      this.I = new AC(this, false, false);
      this.p = new NJ(this);
   }

   @Override
   public native void W();

   @EventHandler
   public native void j(Y4 var1);

   @EventHandler
   public native void F(JT var1);

   public native boolean v(Pg var1);

   @Generated
   public native bc B();

   @Generated
   public native bA z();

   @Generated
   public native AC H();

   @Generated
   public native NJ O();

   public static void o(boolean var0) {
      A = var0;
   }

   public static boolean N() {
      return A;
   }

   public static boolean M() {
      boolean var0 = N();
      return !var0;
   }

   static {
      Loader.initClass(hL.class);
      _4bd82fd72e6de7d6292de188c9e0e2db();
   }

   private static native Pl a(Pl var0);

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

   private static native void _4bd82fd72e6de7d6292de188c9e0e2db();
}
