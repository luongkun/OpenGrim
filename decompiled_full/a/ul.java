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

public class ul extends xC {
   private final bu A;
   private final rR Z;
   private final rR p;
   private final AQ c;
   private Rp R;
   private float v;
   private static long a;
   private static long[] b;
   private static ConcurrentMap d;
   private static Map f;
   private static Object[] g;
   private static String[] h;

   public ul() {
      long var1 = a ^ 99182190989956L;
      super(eu.B(a<"t">(18275, 7873649200307331106L ^ var1), false, zO.z));
      int[] var10004 = new int[a<"t">(19789, 4037893734916188673L ^ var1)];
      var10004[0] = a<"t">(4964, 5956605301664658483L ^ var1);
      var10004[1] = a<"t">(825, 6623611170136859772L ^ var1);
      var10004[2] = a<"t">(20729, 4378216030245779362L ^ var1);
      var10004[3] = a<"t">(4698, 7207351159657608454L ^ var1);
      var10004[4] = a<"t">(27828, 5880285039955299302L ^ var1);
      var10004[5] = a<"t">(4964, 5956605301664658483L ^ var1);
      var10004[a<"t">(6272, 7526005614715322329L ^ var1)] = a<"t">(865, 2849690340063028229L ^ var1);
      var10004[a<"t">(2523, 6576599961406287509L ^ var1)] = a<"t">(18168, 431480970101186989L ^ var1);
      var10004[a<"t">(15656, 8970745189899082347L ^ var1)] = a<"t">(13177, 6604152670784721969L ^ var1);
      this.A = new bu(this, b<"ú">(var10004, 5514110572038320496L, var1));
      bu var10003 = this.A;
      var10004 = new int[a<"t">(19789, 4037893734916188673L ^ var1)];
      var10004[0] = a<"t">(10897, 7313529948130971074L ^ var1);
      var10004[1] = a<"t">(23732, 2138632902439271406L ^ var1);
      var10004[2] = a<"t">(18168, 431480970101186989L ^ var1);
      var10004[3] = a<"t">(825, 6623611170136859772L ^ var1);
      var10004[4] = a<"t">(27828, 5880285039955299302L ^ var1);
      var10004[5] = a<"t">(8012, 1906418548979316748L ^ var1);
      var10004[a<"t">(6272, 7526005614715322329L ^ var1)] = a<"t">(20729, 4378216030245779362L ^ var1);
      var10004[a<"t">(2523, 6576599961406287509L ^ var1)] = a<"t">(167, 4066612697733310437L ^ var1);
      var10004[a<"t">(15656, 8970745189899082347L ^ var1)] = a<"t">(13357, 2193948020168594293L ^ var1);
      this.Z = new rR(var10003, b<"ú">(var10004, 5514110572038320496L, var1));
      var10003 = this.A;
      var10004 = new int[a<"t">(15656, 8970745189899082347L ^ var1)];
      var10004[0] = a<"t">(10897, 7313529948130971074L ^ var1);
      var10004[1] = a<"t">(23732, 2138632902439271406L ^ var1);
      var10004[2] = a<"t">(18168, 431480970101186989L ^ var1);
      var10004[3] = a<"t">(825, 6623611170136859772L ^ var1);
      var10004[4] = a<"t">(27828, 5880285039955299302L ^ var1);
      var10004[5] = a<"t">(4964, 5956605301664658483L ^ var1);
      var10004[a<"t">(6272, 7526005614715322329L ^ var1)] = a<"t">(19027, 1212156234374868250L ^ var1);
      var10004[a<"t">(2523, 6576599961406287509L ^ var1)] = a<"t">(17445, 4782598208434234222L ^ var1);
      this.p = new rR(var10003, b<"ú">(var10004, 5514110572038320496L, var1));
      var10004 = new int[a<"t">(10917, 3752097979627572706L ^ var1)];
      var10004[0] = a<"t">(31620, 8005333148225199312L ^ var1);
      var10004[1] = a<"t">(22746, 73349658153582468L ^ var1);
      var10004[2] = a<"t">(32308, 3240491028451875170L ^ var1);
      var10004[3] = a<"t">(825, 6623611170136859772L ^ var1);
      var10004[4] = a<"t">(20729, 4378216030245779362L ^ var1);
      var10004[5] = a<"t">(19027, 1212156234374868250L ^ var1);
      var10004[a<"t">(6272, 7526005614715322329L ^ var1)] = a<"t">(27828, 5880285039955299302L ^ var1);
      var10004[a<"t">(2523, 6576599961406287509L ^ var1)] = a<"t">(4964, 5956605301664658483L ^ var1);
      var10004[a<"t">(15656, 8970745189899082347L ^ var1)] = a<"t">(167, 4066612697733310437L ^ var1);
      var10004[a<"t">(19789, 4037893734916188673L ^ var1)] = a<"t">(15953, 9146790842267015447L ^ var1);
      var10004[a<"t">(27160, 5099933020214054229L ^ var1)] = a<"t">(15953, 9146790842267015447L ^ var1);
      var10004[a<"t">(25522, 6423691524528162007L ^ var1)] = a<"t">(16104, 1956466057421724066L ^ var1);
      this.c = (AQ)b<"Ù">(new AQ(this, b<"ú">(var10004, 5514110572038320496L, var1)), true, 5514527641016678855L, var1);
   }

   @Override
   public native void W();

   @EventHandler
   public native void O(Y4 var1);

   @EventHandler
   public native void y(Y5 var1);

   private native void C(Object[] var1);

   @EventHandler
   public native void o(Yt var1);

   private native void N(Object[] var1);

   private native void B(Object[] var1);

   private native void S(Object[] var1);

   @Generated
   public native bu N();

   @Generated
   public native rR J();

   @Generated
   public native rR g();

   @Generated
   public native AQ p();

   @Generated
   public native Rp d();

   @Generated
   public native float S();

   static {
      Loader.initClass(ul.class);
      _eaf7d3066a6ce7015f6a72b479998f8f();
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

   private static native void _eaf7d3066a6ce7015f6a72b479998f8f();
}
