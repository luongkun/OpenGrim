package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentMap;
import java.util.function.Predicate;
import native.Loader;

public class H6 {
   private static int p;
   private final Predicate<d7> l;
   private final Hq Y;
   private final QC c;
   private final Jo G;
   private final CFX D;
   private final cl a;
   private int L;
   private static long b;
   private static long[] d;
   private static ConcurrentMap e;
   private static Map f;
   private static Object[] g;
   private static String[] h;

   public H6(Predicate<d7> var1) {
      long var2 = b ^ 86093390077556L;
      b<"Ú">(-2119732035809963538L, var2);
      super();
      this.Y = new Hq();
      this.c = new QC();

      try {
         this.G = new Jo();
         this.D = new CFX(this::R);
         this.a = new cl();
         this.l = Objects.requireNonNull(var1, null);
         if (!b<"Ú">(-2119080664698064737L, var2)) {
            b<"Ú">(new AY[3], -2120973394394886766L, var2);
         }
      } catch (Pl var5) {
         throw b<"Ú">(var5, -2120909159253297127L, var2);
      }
   }

   public native void O(rF var1);

   public native void k(rF var1);

   public native QC l();

   public native void g();

   @EventHandler
   public native void R(Yo var1);

   @EventHandler
   public native void o(YD var1);

   @EventHandler
   public native void X(Yt var1);

   @EventHandler
   public native void W(Y5 var1);

   @EventHandler
   public native void W(Yr var1);

   @EventHandler
   public native void o(Ya var1);

   private native void K(M1 var1, long var2);

   private native void R(M var1, CEY var2);

   static {
      Loader.initClass(H6.class);
      _5453b47d7de537ebfafeb6711c059acb();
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

   private static native void _5453b47d7de537ebfafeb6711c059acb();
}
