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

public class n1 {
   private final bZ Y;
   private final bN g;
   private final AU h;
   private static long a;
   private static String b;
   private static long[] c;
   private static ConcurrentMap d;
   private static Map e;
   private static Object[] f;
   private static String[] i;

   public n1(xr var1) {
      long var2 = a ^ 120366819083702L;
      super();
      int[] var10003 = new int[a<"z">(1308, 8607257101069704046L ^ var2)];
      var10003[0] = a<"z">(10061, 9053760155925346610L ^ var2);
      var10003[1] = a<"z">(27851, 1658093594836579005L ^ var2);
      var10003[2] = a<"z">(10623, 5245012783375316760L ^ var2);
      var10003[3] = a<"z">(31498, 1106550639362516332L ^ var2);
      var10003[4] = a<"z">(11052, 1441290526597084498L ^ var2);
      var10003[5] = a<"z">(10051, 4433858366244059442L ^ var2);
      var10003[a<"z">(847, 7242089852167544124L ^ var2)] = a<"z">(2852, 554068353754256728L ^ var2);
      var10003[a<"z">(7791, 1087648171925684235L ^ var2)] = a<"z">(6505, 7885169926448400140L ^ var2);
      var10003[a<"z">(11722, 3906353437345510321L ^ var2)] = a<"z">(25310, 6015498087510195364L ^ var2);
      var10003[a<"z">(29013, 2879573050026700605L ^ var2)] = a<"z">(19973, 4609746492879868004L ^ var2);
      this.Y = new bZ(b<"Ê">(var10003, -6093727371683873290L, var2));
      var10003 = new int[a<"z">(22528, 4447602556072134251L ^ var2)];
      var10003[0] = a<"z">(10061, 9053760155925346610L ^ var2);
      var10003[1] = a<"z">(27851, 1658093594836579005L ^ var2);
      var10003[2] = a<"z">(10623, 5245012783375316760L ^ var2);
      var10003[3] = a<"z">(31498, 1106550639362516332L ^ var2);
      var10003[4] = a<"z">(11052, 1441290526597084498L ^ var2);
      var10003[5] = a<"z">(10051, 4433858366244059442L ^ var2);
      var10003[a<"z">(847, 7242089852167544124L ^ var2)] = a<"z">(22276, 6812388325978147172L ^ var2);
      var10003[a<"z">(7791, 1087648171925684235L ^ var2)] = a<"z">(27851, 1658093594836579005L ^ var2);
      var10003[a<"z">(11722, 3906353437345510321L ^ var2)] = a<"z">(21081, 1398763667866749984L ^ var2);
      var10003[a<"z">(29013, 2879573050026700605L ^ var2)] = a<"z">(10623, 5245012783375316760L ^ var2);
      var10003[a<"z">(1308, 8607257101069704046L ^ var2)] = a<"z">(30421, 4934982354208729256L ^ var2);
      var10003[a<"z">(1547, 3493211947471624315L ^ var2)] = a<"z">(19973, 4609746492879868004L ^ var2);
      this.g = b<"ô">(
         b<"ô">(
            b<"ô">(
               b<"ô">(b<"ô">(new bN(b<"Ê">(var10003, -6093727371683873290L, var2)), 1.0, -6093397027247576496L, var2), 0.0, -6097528626485829164L, var2),
               100.0,
               -6093649701273953211L,
               var2
            ),
            30.0,
            -6093982476370609991L,
            var2
         ),
         b,
         -6093845052806276495L,
         var2
      );
      bZ var10002 = this.Y;
      var10003 = new int[a<"z">(847, 7242089852167544124L ^ var2)];
      var10003[0] = a<"z">(20335, 8427101460763611394L ^ var2);
      var10003[1] = a<"z">(27851, 1658093594836579005L ^ var2);
      var10003[2] = a<"z">(6970, 6520769111624238414L ^ var2);
      var10003[3] = a<"z">(30421, 4934982354208729256L ^ var2);
      var10003[4] = a<"z">(13877, 7104503727724783702L ^ var2);
      var10003[5] = a<"z">(21081, 1398763667866749984L ^ var2);
      new ri(var10002, b<"Ê">(var10003, -6093727371683873290L, var2));
      var10002 = this.Y;
      var10003 = new int[a<"z">(847, 7242089852167544124L ^ var2)];
      var10003[0] = a<"z">(32146, 3210459612796986366L ^ var2);
      var10003[1] = a<"z">(10623, 5245012783375316760L ^ var2);
      var10003[2] = a<"z">(12876, 7550743745008430137L ^ var2);
      var10003[3] = a<"z">(12876, 7550743745008430137L ^ var2);
      var10003[4] = a<"z">(21081, 1398763667866749984L ^ var2);
      var10003[5] = a<"z">(19973, 4609746492879868004L ^ var2);
      new ri(var10002, b<"Ê">(var10003, -6093727371683873290L, var2));
      int[] var10004 = new int[a<"z">(16874, 4838010281215926152L ^ var2)];
      var10004[0] = a<"z">(32755, 5755878740095377803L ^ var2);
      var10004[1] = a<"z">(21081, 1398763667866749984L ^ var2);
      var10004[2] = a<"z">(8926, 8259813057729559721L ^ var2);
      var10004[3] = a<"z">(19973, 4609746492879868004L ^ var2);
      var10004[4] = a<"z">(31498, 1106550639362516332L ^ var2);
      var10004[5] = a<"z">(538, 325581077232606320L ^ var2);
      var10004[a<"z">(847, 7242089852167544124L ^ var2)] = a<"z">(10051, 4433858366244059442L ^ var2);
      var10004[a<"z">(7791, 1087648171925684235L ^ var2)] = a<"z">(10061, 9053760155925346610L ^ var2);
      var10004[a<"z">(11722, 3906353437345510321L ^ var2)] = a<"z">(27851, 1658093594836579005L ^ var2);
      var10004[a<"z">(29013, 2879573050026700605L ^ var2)] = a<"z">(10623, 5245012783375316760L ^ var2);
      var10004[a<"z">(1308, 8607257101069704046L ^ var2)] = a<"z">(31498, 1106550639362516332L ^ var2);
      var10004[a<"z">(1547, 3493211947471624315L ^ var2)] = a<"z">(11052, 1441290526597084498L ^ var2);
      var10004[a<"z">(22528, 4447602556072134251L ^ var2)] = a<"z">(804, 5102675366368271693L ^ var2);
      this.h = (AU)b<"ô">(
         b<"ô">(
            b<"ô">(new AU(var1, b<"Ê">(var10004, -6093727371683873290L, var2)), true, -6093466476029465513L, var2),
            new AY[]{this.Y, this.g},
            -6094379816957624776L,
            var2
         ),
         b<"h">(-6094249896931087827L, var2),
         -6097510696688009870L,
         var2
      );
   }

   native void D(Object[] var1);

   native boolean r(Object[] var1);

   native void s(Object[] var1);

   native zl F(Object[] var1);

   native void v(Object[] var1);

   native float U(Object[] var1);

   native void c(Object[] var1);

   static {
      Loader.initClass(n1.class);
      _cad9c618cc944e6bfca0371ae7667a7e();
   }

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

   private static native void _cad9c618cc944e6bfca0371ae7667a7e();
}
