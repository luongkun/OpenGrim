package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Collection;
import java.util.List;
import native.Loader;
import org.jspecify.annotations.Nullable;

public record k7(List<CharSequence> wH, CharSequence B2, @Nullable xC S1, @Nullable AY Qi) {
   private static long a;
   private static Object[] b;
   private static String[] c;

   public k7(List<CharSequence> wH, CharSequence B2, @Nullable xC S1, @Nullable AY Qi) {
      wH = List.copyOf(wH);
      if (S1 == null == (Qi == null)) {
         throw new IllegalArgumentException((String)null);
      }

      this.wH = wH;
      this.B2 = B2;
      this.S1 = S1;
      this.Qi = Qi;
   }

   public static native k7 Z(List<CharSequence> var0, CharSequence var1, xC var2);

   public static native k7 z(List<CharSequence> var0, CharSequence var1, AY var2);

   public static native List<k7> A(Collection<xC> var0);

   private static native void n(List<CharSequence> var0, List<AY> var1, List<k7> var2);

   native List<? extends v4> wf();

   native @Nullable v4 m(cS var1);

   native void A(v4 var1);

   native void U();

   native boolean A(k7 var1);

   @Override
   public final native String toString();

   @Override
   public final native int hashCode();

   @Override
   public final native boolean equals(Object var1);

   public native List<CharSequence> wH();

   public native CharSequence B2();

   public native @Nullable xC S1();

   public native @Nullable AY Qi();

   static {
      Loader.initClass(k7.class);
      _c7ff5348903054282a6049f0e7177aa8();
   }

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

   private static native void _c7ff5348903054282a6049f0e7177aa8();
}
