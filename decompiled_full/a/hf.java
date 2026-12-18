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

public class hf extends xC {
   private final bA b;
   private final AC l;
   private final NJ z;
   private static long a;
   private static long[] c;
   private static ConcurrentMap d;
   private static Map f;
   private static Object[] g;
   private static String[] h;

   public hf() {
      long var1 = a ^ 139132219315994L;
      super(eu.B(a<"g">(25498, 7183263864705184338L ^ var1), false, zO.c));
      int[] var10004 = new int[a<"g">(5316, 7052506027380999443L ^ var1)];
      var10004[0] = a<"g">(9175, 7816019275065504271L ^ var1);
      var10004[1] = a<"g">(32283, 5039850292138799049L ^ var1);
      var10004[2] = a<"g">(32283, 5039850292138799049L ^ var1);
      var10004[3] = a<"g">(28668, 5371895867680423456L ^ var1);
      var10004[4] = a<"g">(3476, 3603186092560718926L ^ var1);
      var10004[5] = a<"g">(26120, 4533295949427177409L ^ var1);
      var10004[a<"g">(10458, 3852483385021806863L ^ var1)] = a<"g">(905, 3192376733647147615L ^ var1);
      var10004[a<"g">(10824, 8792655536911530904L ^ var1)] = a<"g">(19618, 2327922276179762556L ^ var1);
      var10004[a<"g">(25320, 6191050143436108578L ^ var1)] = a<"g">(19994, 5353465886608613319L ^ var1);
      var10004[a<"g">(19982, 2457471184467615706L ^ var1)] = a<"g">(8737, 8982644524546667514L ^ var1);
      var10004[a<"g">(5611, 2421474663370523704L ^ var1)] = a<"g">(26120, 4533295949427177409L ^ var1);
      var10004[a<"g">(1394, 5079682526694347947L ^ var1)] = a<"g">(23197, 9167098473693334358L ^ var1);
      var10004[a<"g">(32258, 6906975944584327123L ^ var1)] = a<"g">(21126, 595609515891016537L ^ var1);
      this.b = b<"Â">(
         b<"Â">(new bA(this, b<"Ø">(var10004, 4298644689336422139L, var1)), CFi.Z, 4298561849757786077L, var1),
         new CNc[]{b<"Ó">(4304308786022191993L, var1), b<"Ó">(4296733767863707078L, var1)},
         4298496149568783457L,
         var1
      );
      this.l = new AC(this, false, false);
      this.z = new NJ(this);
   }

   @Override
   public native void W();

   @EventHandler
   public native void G(Y4 var1);

   @EventHandler
   public native void v(YF var1);

   @EventHandler
   public native void L(JT var1);

   private native C01 B(Object[] var1);

   private native C01 f(Object[] var1);

   private native float n(Object[] var1);

   @Generated
   public native bA z();

   @Generated
   public native AC C();

   @Generated
   public native NJ x();

   static {
      Loader.initClass(hf.class);
      _567fc79d58142e0a1defc4cdbb2e3f05();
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

   private static native void _567fc79d58142e0a1defc4cdbb2e3f05();
}
