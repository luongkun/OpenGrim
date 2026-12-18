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

public class ut extends xC {
   private final AQ I;
   private final bJ O;
   private static long a;
   private static long[] b;
   private static ConcurrentMap c;
   private static Map d;
   private static Object[] f;
   private static String[] g;

   public ut() {
      long var1 = a ^ 101130838502343L;
      super(eu.B(a<"j">(24346, 8668134494082388599L ^ var1), false, zO.P));
      int[] var10004 = new int[a<"j">(6400, 1988456695648261247L ^ var1)];
      var10004[0] = a<"j">(18818, 7687199762270012654L ^ var1);
      var10004[1] = a<"j">(5514, 4383851102278162679L ^ var1);
      var10004[2] = a<"j">(21235, 769785104996851600L ^ var1);
      var10004[3] = a<"j">(23610, 6920118244114682204L ^ var1);
      var10004[4] = a<"j">(27718, 8944464890529308979L ^ var1);
      var10004[5] = a<"j">(3608, 5179495418034062199L ^ var1);
      var10004[a<"j">(7971, 6725923085083644487L ^ var1)] = a<"j">(26488, 45950189963799057L ^ var1);
      var10004[a<"j">(3030, 1081121876444448416L ^ var1)] = a<"j">(27718, 8944464890529308979L ^ var1);
      var10004[a<"j">(18633, 5564021214662739369L ^ var1)] = a<"j">(9082, 1602659358620921358L ^ var1);
      var10004[a<"j">(5311, 6339589261808409038L ^ var1)] = a<"j">(27718, 8944464890529308979L ^ var1);
      var10004[a<"j">(11077, 6700662381433398843L ^ var1)] = a<"j">(18152, 4291850561376799626L ^ var1);
      var10004[a<"j">(12063, 2739660696271725158L ^ var1)] = a<"j">(107, 1648976474013601047L ^ var1);
      var10004[a<"j">(25604, 7933780589815490924L ^ var1)] = a<"j">(1705, 5879529444198255582L ^ var1);
      var10004[a<"j">(20685, 3140414090087128503L ^ var1)] = a<"j">(20512, 2236885445299985746L ^ var1);
      var10004[a<"j">(28959, 7328411895109483623L ^ var1)] = a<"j">(20512, 2236885445299985746L ^ var1);
      var10004[a<"j">(13716, 3250461567975405822L ^ var1)] = a<"j">(1705, 5879529444198255582L ^ var1);
      var10004[a<"j">(9640, 1341458473473124553L ^ var1)] = a<"j">(17467, 1970670384253815125L ^ var1);
      this.I = (AQ)b<"Â">(new AQ(this, b<"h">(var10004, -2046235959201597369L, var1)), false, -2045916672465303698L, var1);
      var10004 = new int[a<"j">(20685, 3140414090087128503L ^ var1)];
      var10004[0] = a<"j">(15869, 1131720826534080662L ^ var1);
      var10004[1] = a<"j">(17467, 1970670384253815125L ^ var1);
      var10004[2] = a<"j">(16032, 7348745595619980251L ^ var1);
      var10004[3] = a<"j">(1705, 5879529444198255582L ^ var1);
      var10004[4] = a<"j">(27718, 8944464890529308979L ^ var1);
      var10004[5] = a<"j">(14044, 8002343021845199803L ^ var1);
      var10004[a<"j">(7971, 6725923085083644487L ^ var1)] = a<"j">(3056, 2843151484631647910L ^ var1);
      var10004[a<"j">(3030, 1081121876444448416L ^ var1)] = a<"j">(20512, 2236885445299985746L ^ var1);
      var10004[a<"j">(18633, 5564021214662739369L ^ var1)] = a<"j">(21678, 3606482251266349515L ^ var1);
      var10004[a<"j">(5311, 6339589261808409038L ^ var1)] = a<"j">(9247, 5383654159840881004L ^ var1);
      var10004[a<"j">(11077, 6700662381433398843L ^ var1)] = a<"j">(5514, 4383851102278162679L ^ var1);
      var10004[a<"j">(12063, 2739660696271725158L ^ var1)] = a<"j">(11281, 8805177191046553953L ^ var1);
      var10004[a<"j">(25604, 7933780589815490924L ^ var1)] = a<"j">(1705, 5879529444198255582L ^ var1);
      this.O = b<"Â">(
         b<"Â">(
            b<"Â">(b<"Â">(new bJ(this, b<"h">(var10004, -2046235959201597369L, var1)), 0.001, -2047137356605866212L, var1), 0.001, -2046532444056827586L, var1),
            0.1,
            -2045989581421156783L,
            var1
         ),
         0.001,
         0.001,
         -2046359797148973324L,
         var1
      );
   }

   @EventHandler
   public native void Y(YC var1);

   private native boolean V(Object[] var1);

   static {
      Loader.initClass(ut.class);
      _0e97aaca372fa50b3b09e8b6c2f527f9();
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

   private static native void _0e97aaca372fa50b3b09e8b6c2f527f9();
}
