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
      super(eu.B(a<"r">(27182, 2224499200147233499L ^ var1), false, zO.c));
      int[] var10004 = new int[a<"r">(7581, 4515473985657204035L ^ var1)];
      var10004[0] = a<"r">(21235, 4807547353560228384L ^ var1);
      var10004[1] = a<"r">(27611, 2882495809588501261L ^ var1);
      var10004[2] = a<"r">(21269, 5716478438736929782L ^ var1);
      var10004[3] = a<"r">(16027, 5175387104053612138L ^ var1);
      var10004[4] = a<"r">(12522, 3447785100662259734L ^ var1);
      var10004[5] = a<"r">(27611, 2882495809588501261L ^ var1);
      var10004[a<"r">(26727, 5484144725850331295L ^ var1)] = a<"r">(8356, 549911857547202658L ^ var1);
      var10004[a<"r">(7025, 3580253319433972661L ^ var1)] = a<"r">(23246, 7964469482392889883L ^ var1);
      var10004[a<"r">(29913, 1077881406503715843L ^ var1)] = a<"r">(27940, 2044424008413683178L ^ var1);
      this.O = b<"e">(
         b<"e">(
            b<"e">(
               b<"e">(b<"e">(new bN(this, b<"í">(var10004, -431629463719793163L, var1)), 0.1, -431122366102418136L, var1), 3.0, -430905195380095425L, var1),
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
      var10004 = new int[a<"r">(22503, 4104157528055654180L ^ var1)];
      var10004[0] = a<"r">(4033, 8910305365703229246L ^ var1);
      var10004[1] = a<"r">(29940, 3428983079740834879L ^ var1);
      var10004[2] = a<"r">(9372, 3457397198707086427L ^ var1);
      var10004[3] = a<"r">(27611, 2882495809588501261L ^ var1);
      var10004[4] = a<"r">(8356, 549911857547202658L ^ var1);
      var10004[5] = a<"r">(21269, 5716478438736929782L ^ var1);
      var10004[a<"r">(26727, 5484144725850331295L ^ var1)] = a<"r">(23987, 7062628597795204426L ^ var1);
      var10004[a<"r">(7025, 3580253319433972661L ^ var1)] = a<"r">(10822, 1722883544403303046L ^ var1);
      var10004[a<"r">(29913, 1077881406503715843L ^ var1)] = a<"r">(23246, 7964469482392889883L ^ var1);
      var10004[a<"r">(7581, 4515473985657204035L ^ var1)] = a<"r">(18722, 9039987603571227090L ^ var1);
      var10004[a<"r">(26499, 4850272739506427735L ^ var1)] = a<"r">(13455, 5573288490457580655L ^ var1);
      var10004[a<"r">(9537, 4357272375131100594L ^ var1)] = a<"r">(16027, 5175387104053612138L ^ var1);
      var10004[a<"r">(11749, 5082168787238706456L ^ var1)] = a<"r">(21269, 5716478438736929782L ^ var1);
      this.G = (AQ)b<"e">(new AQ(this, b<"í">(var10004, -431629463719793163L, var1)), false, -429809573286958452L, var1);
      this.v = new bZ(
         this,
         b<"í">(
            new int[]{
               a<"r">(5361, 8230235468805923847L ^ var1),
               a<"r">(8356, 549911857547202658L ^ var1),
               a<"r">(27940, 2044424008413683178L ^ var1),
               a<"r">(16027, 5175387104053612138L ^ var1)
            },
            -431629463719793163L,
            var1
         )
      );
      bZ var10003 = this.v;
      var10004 = new int[a<"r">(26727, 5484144725850331295L ^ var1)];
      var10004[0] = a<"r">(7597, 3248743985632406881L ^ var1);
      var10004[1] = a<"r">(18569, 5162031050468866133L ^ var1);
      var10004[2] = a<"r">(9372, 3457397198707086427L ^ var1);
      var10004[3] = a<"r">(25875, 1493507158603371982L ^ var1);
      var10004[4] = a<"r">(16027, 5175387104053612138L ^ var1);
      var10004[5] = a<"r">(5575, 1327237152574170374L ^ var1);
      this.g = new ri(var10003, b<"í">(var10004, -431629463719793163L, var1));
      this.J = new ri(
         this.v,
         b<"í">(
            new int[]{
               a<"r">(16056, 3689931332961160800L ^ var1),
               a<"r">(23246, 7964469482392889883L ^ var1),
               a<"r">(9988, 3675996231743756255L ^ var1),
               a<"r">(20611, 6974897843373056075L ^ var1),
               a<"r">(16027, 5175387104053612138L ^ var1)
            },
            -431629463719793163L,
            var1
         )
      );
      this.R = new ri(
         this.v,
         b<"í">(
            new int[]{
               a<"r">(25964, 4865368625862415790L ^ var1),
               a<"r">(8356, 549911857547202658L ^ var1),
               a<"r">(29940, 3428983079740834879L ^ var1),
               a<"r">(16027, 5175387104053612138L ^ var1),
               a<"r">(13455, 5573288490457580655L ^ var1)
            },
            -431629463719793163L,
            var1
         )
      );
      var10003 = this.v;
      var10004 = new int[a<"r">(26727, 5484144725850331295L ^ var1)];
      var10004[0] = a<"r">(22251, 1761560641326392882L ^ var1);
      var10004[1] = a<"r">(8356, 549911857547202658L ^ var1);
      var10004[2] = a<"r">(8038, 9042543378744012689L ^ var1);
      var10004[3] = a<"r">(11316, 3347342875271683325L ^ var1);
      var10004[4] = a<"r">(16027, 5175387104053612138L ^ var1);
      var10004[5] = a<"r">(8038, 9042543378744012689L ^ var1);
      this.F = new ri(var10003, b<"í">(var10004, -431629463719793163L, var1));
      var10003 = this.v;
      var10004 = new int[a<"r">(7025, 3580253319433972661L ^ var1)];
      var10004[0] = a<"r">(25964, 4865368625862415790L ^ var1);
      var10004[1] = a<"r">(18722, 9039987603571227090L ^ var1);
      var10004[2] = a<"r">(13455, 5573288490457580655L ^ var1);
      var10004[3] = a<"r">(7597, 3248743985632406881L ^ var1);
      var10004[4] = a<"r">(18722, 9039987603571227090L ^ var1);
      var10004[5] = a<"r">(23246, 7964469482392889883L ^ var1);
      var10004[a<"r">(26727, 5484144725850331295L ^ var1)] = a<"r">(16027, 5175387104053612138L ^ var1);
      this.k = new ri(var10003, b<"í">(var10004, -431629463719793163L, var1));
      var10003 = this.v;
      var10004 = new int[a<"r">(26727, 5484144725850331295L ^ var1)];
      var10004[0] = a<"r">(22251, 1761560641326392882L ^ var1);
      var10004[1] = a<"r">(27611, 2882495809588501261L ^ var1);
      var10004[2] = a<"r">(16027, 5175387104053612138L ^ var1);
      var10004[3] = a<"r">(21269, 5716478438736929782L ^ var1);
      var10004[4] = a<"r">(21269, 5716478438736929782L ^ var1);
      var10004[5] = a<"r">(13455, 5573288490457580655L ^ var1);
      this.o = new ri(var10003, b<"í">(var10004, -431629463719793163L, var1));
      var10004 = new int[a<"r">(7025, 3580253319433972661L ^ var1)];
      var10004[0] = a<"r">(10822, 1722883544403303046L ^ var1);
      var10004[1] = a<"r">(9988, 3675996231743756255L ^ var1);
      var10004[2] = a<"r">(9372, 3457397198707086427L ^ var1);
      var10004[3] = a<"r">(25875, 1493507158603371982L ^ var1);
      var10004[4] = a<"r">(23987, 7062628597795204426L ^ var1);
      var10004[5] = a<"r">(4464, 1640526914826002848L ^ var1);
      var10004[a<"r">(26727, 5484144725850331295L ^ var1)] = a<"r">(12097, 6173046939955879861L ^ var1);
      this.L = (AQ)b<"e">(
         (AQ)b<"e">(new AQ(this, b<"í">(var10004, -431629463719793163L, var1)), false, -429809573286958452L, var1), this.g::P, -430584973747575004L, var1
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
