package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.function.BiConsumer;
import native.Loader;
import org.jspecify.annotations.Nullable;

public class cH {
   final LM<C0m> A;
   final Lu t;
   private final List<C0m> B;
   private final List<C0m> a;
   private final Runnable u;
   private final BiConsumer<CharSequence, List<AY>> h;
   private @Nullable bg<?> D;
   private int G;
   private static long b;
   private static long c;
   private static long d;
   private static Object[] e;
   private static String[] f;

   cH(Uj var1, Runnable var2, long var3, BiConsumer var5) {
      var3 = b ^ var3;
      super();
      this.B = new ArrayList<>();
      this.a = new ArrayList<>();
      this.u = var2;
      this.h = var5;
      this.A = a<"Ç">(var1, (int)c, -3742452977275501970L, var3);
      this.t = a<"Ç">(var1, 0, -3741927397889591896L, var3);
   }

   native void K(Object[] var1);

   native void P(Object[] var1);

   native void X(Object[] var1);

   native void V(Object[] var1);

   native void p(Object[] var1);

   native void n(Object[] var1);

   native void b(Object[] var1);

   private native @Nullable C0m X(Object[] var1);

   static {
      Loader.initClass(cH.class);
      _96aa749d76d88c4cca9541a3f86c332c();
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

   private static native void _96aa749d76d88c4cca9541a3f86c332c();
}
