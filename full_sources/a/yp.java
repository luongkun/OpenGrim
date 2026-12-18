package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import lombok.Generated;
import native.Loader;

public class yp {
   private final Map<d9, pd> O;
   private final f2<pd> G;
   private final f2<pd> k;
   private final List<pd> g;
   private static long a;
   private static Object[] b;
   private static String[] c;

   public yp() {
      long var1 = a ^ 24001392883501L;
      super();
      this.O = new ConcurrentHashMap<>();
      this.G = new f2<>();
      this.k = new f2<>();
      this.g = List.of(
         a<"m">(7469065824148205674L, var1),
         a<"m">(7468618873087406824L, var1),
         a<"m">(7467769859085814164L, var1),
         a<"m">(7468418287002256209L, var1),
         a<"m">(7468504605160601936L, var1),
         a<"m">(7468551132184112002L, var1),
         a<"m">(7467635078384278227L, var1)
      );
   }

   public native void L(Dy<pQ> var1);

   private native void M(Object[] var1);

   public native int k();

   public native List<pd> u();

   private native void V(Object[] var1);

   private native void K(Object[] var1);

   public native void o(pd var1);

   public native void n(pd var1);

   @Generated
   public native Map<d9, pd> w();

   @Generated
   public native f2<pd> R();

   @Generated
   public native f2<pd> v();

   @Generated
   public native List<pd> m();

   static {
      Loader.initClass(yp.class);
      _4b5cb99b73c2ce28b36db7791cee5d0e();
   }

   private static native Pl a(Pl var0);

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

   private static native CallSite a(Lookup var0, String var1, MethodType var2);

   private static native void _4b5cb99b73c2ce28b36db7791cee5d0e();
}
