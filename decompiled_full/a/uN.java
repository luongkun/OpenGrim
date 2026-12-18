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

public class uN extends xC {
   private final bZ j;
   private final ri O;
   private final ri n;
   private final bN v;
   private final bN q;
   private static long a;
   private static long[] b;
   private static ConcurrentMap c;
   private static Map d;
   private static Object[] f;
   private static String[] g;

   public uN() {
      long var1 = a ^ 112252450873721L;
      super(eu.B(a<"m">(32122, 2685630967999152106L ^ var1), false, zO.P).A(false));
      this.j = new bZ(
         this,
         b<"Õ">(
            new int[]{
               a<"m">(8491, 8389633300575445929L ^ var1),
               a<"m">(31813, 5680210057534717642L ^ var1),
               a<"m">(22831, 1222788507146066873L ^ var1),
               a<"m">(1041, 8388152370285856407L ^ var1)
            },
            -3942944844336291737L,
            var1
         )
      );
      bZ var10003 = this.j;
      int[] var10004 = new int[a<"m">(7189, 1106254160064503482L ^ var1)];
      var10004[0] = a<"m">(2547, 870772158208691054L ^ var1);
      var10004[1] = a<"m">(31717, 1721878723270031737L ^ var1);
      var10004[2] = a<"m">(25728, 4404790879735883307L ^ var1);
      var10004[3] = a<"m">(1776, 3052644894403511401L ^ var1);
      var10004[4] = a<"m">(21295, 544900205110333876L ^ var1);
      var10004[5] = a<"m">(21295, 544900205110333876L ^ var1);
      var10004[a<"m">(26922, 6402738840266451887L ^ var1)] = a<"m">(31717, 1721878723270031737L ^ var1);
      this.O = new ri(var10003, b<"Õ">(var10004, -3942944844336291737L, var1));
      var10003 = this.j;
      var10004 = new int[a<"m">(26496, 5524551013069301018L ^ var1)];
      var10004[0] = a<"m">(220, 8039397527810523730L ^ var1);
      var10004[1] = a<"m">(7806, 9175652152666741999L ^ var1);
      var10004[2] = a<"m">(1776, 3052644894403511401L ^ var1);
      var10004[3] = a<"m">(14097, 2065509672113108357L ^ var1);
      var10004[4] = a<"m">(2903, 5895294484087491013L ^ var1);
      var10004[5] = a<"m">(14366, 7712525890106915477L ^ var1);
      var10004[a<"m">(26922, 6402738840266451887L ^ var1)] = a<"m">(23415, 2568573041152596470L ^ var1);
      var10004[a<"m">(7189, 1106254160064503482L ^ var1)] = a<"m">(18924, 4239039839815895874L ^ var1);
      var10004[a<"m">(6711, 7512388605502740635L ^ var1)] = a<"m">(21295, 544900205110333876L ^ var1);
      var10004[a<"m">(27130, 1275474230504729456L ^ var1)] = a<"m">(24515, 4418015449603611996L ^ var1);
      var10004[a<"m">(1745, 4952774535210419285L ^ var1)] = a<"m">(1041, 8388152370285856407L ^ var1);
      var10004[a<"m">(12513, 7947551799962890850L ^ var1)] = a<"m">(7806, 9175652152666741999L ^ var1);
      this.n = b<"à">(new ri(var10003, b<"Õ">(var10004, -3942944844336291737L, var1)), -3943205230468120987L, var1);
      var10004 = new int[a<"m">(12513, 7947551799962890850L ^ var1)];
      var10004[0] = a<"m">(32573, 7396654343073447345L ^ var1);
      var10004[1] = a<"m">(18924, 4239039839815895874L ^ var1);
      var10004[2] = a<"m">(14097, 2065509672113108357L ^ var1);
      var10004[3] = a<"m">(1531, 2041436205593708398L ^ var1);
      var10004[4] = a<"m">(2903, 5895294484087491013L ^ var1);
      var10004[5] = a<"m">(22304, 5351751983916062093L ^ var1);
      var10004[a<"m">(26922, 6402738840266451887L ^ var1)] = a<"m">(1041, 8388152370285856407L ^ var1);
      var10004[a<"m">(7189, 1106254160064503482L ^ var1)] = a<"m">(1776, 3052644894403511401L ^ var1);
      var10004[a<"m">(6711, 7512388605502740635L ^ var1)] = a<"m">(22367, 4504827807220143575L ^ var1);
      var10004[a<"m">(27130, 1275474230504729456L ^ var1)] = a<"m">(23415, 2568573041152596470L ^ var1);
      var10004[a<"m">(1745, 4952774535210419285L ^ var1)] = a<"m">(9364, 8337586035215066627L ^ var1);
      this.v = (bN)b<"à">(
         b<"à">(
            b<"à">(
               b<"à">(b<"à">(new bN(this, b<"Õ">(var10004, -3942944844336291737L, var1)), 0.01, -3944514439422896987L, var1), 1.0, -3944448422884645373L, var1),
               3.0,
               -3944267568387229845L,
               var1
            ),
            1.6,
            -3943320920100406148L,
            var1
         ),
         this.O::P,
         -3943917675162840781L,
         var1
      );
      var10004 = new int[a<"m">(739, 2079310369525186660L ^ var1)];
      var10004[0] = a<"m">(2547, 870772158208691054L ^ var1);
      var10004[1] = a<"m">(1041, 8388152370285856407L ^ var1);
      var10004[2] = a<"m">(7806, 9175652152666741999L ^ var1);
      var10004[3] = a<"m">(9364, 8337586035215066627L ^ var1);
      var10004[4] = a<"m">(1776, 3052644894403511401L ^ var1);
      var10004[5] = a<"m">(20743, 1664417238638007214L ^ var1);
      var10004[a<"m">(26922, 6402738840266451887L ^ var1)] = a<"m">(31717, 1721878723270031737L ^ var1);
      var10004[a<"m">(7189, 1106254160064503482L ^ var1)] = a<"m">(21295, 544900205110333876L ^ var1);
      var10004[a<"m">(6711, 7512388605502740635L ^ var1)] = a<"m">(2903, 5895294484087491013L ^ var1);
      var10004[a<"m">(27130, 1275474230504729456L ^ var1)] = a<"m">(18489, 7097333227243440801L ^ var1);
      var10004[a<"m">(1745, 4952774535210419285L ^ var1)] = a<"m">(31813, 5680210057534717642L ^ var1);
      var10004[a<"m">(12513, 7947551799962890850L ^ var1)] = a<"m">(31813, 5680210057534717642L ^ var1);
      var10004[a<"m">(26496, 5524551013069301018L ^ var1)] = a<"m">(9198, 3988778162680848710L ^ var1);
      var10004[a<"m">(31465, 7579127299941972064L ^ var1)] = a<"m">(9364, 8337586035215066627L ^ var1);
      this.q = (bN)b<"à">(
         b<"à">(
            b<"à">(
               b<"à">(b<"à">(new bN(this, b<"Õ">(var10004, -3942944844336291737L, var1)), 0.01, -3944514439422896987L, var1), 0.1, -3944448422884645373L, var1),
               3.0,
               -3944267568387229845L,
               var1
            ),
            1.0,
            -3943320920100406148L,
            var1
         ),
         this.n::P,
         -3943917675162840781L,
         var1
      );
   }

   @EventHandler
   public native void E(JS var1);

   @EventHandler
   public native void t(Y5 var1);

   private native boolean f(Object[] var1);

   static {
      Loader.initClass(uN.class);
      _cada772e55b9bb5ee0a648c842117312();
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

   private static native void _cada772e55b9bb5ee0a648c842117312();
}
