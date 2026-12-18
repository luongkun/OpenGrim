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
import java.util.function.Consumer;
import native.Loader;
import org.jspecify.annotations.Nullable;

public class po {
   private static int u;
   private final C0i O;
   private final ev I;
   private final ja o;
   private @Nullable tt r;
   private @Nullable Tb m;
   private boolean l;
   private static long a;
   private static long[] b;
   private static ConcurrentMap c;
   private static Map d;
   private static Object[] e;
   private static String[] f;

   public po() {
      long var1 = a ^ 52056757383360L;
      super();
      this.O = new C0i();
      this.I = new ev();
      this.o = new ja();
      b<"d">(this, 8463600306396917898L, var1);
   }

   public native @Nullable tt j();

   public native @Nullable Tb u();

   public native C0i q();

   public ja g() {
      return this.o;
   }

   public native boolean G();

   public native void U(String var1, Consumer<@Nullable Nh> var2);

   public native void N(Nh var1, wX var2);

   public native void O();

   public native void H(wX var1);

   public native void m(_J var1);

   public native void k(NN var1);

   public native void Z();

   public native void v();

   public native boolean M();

   public ev h() {
      return this.I;
   }

   public void p(float var1) {
      long var2 = a ^ 24320061222148L;
      b<"Ô">(this.I, this.l, var1, 7544882719165480576L, var2);
   }

   @EventHandler
   public native void u(Y5 var1);

   @EventHandler
   public native void f(Yj var1);

   @EventHandler
   public void o(YA var1) {
      long var2 = a ^ 44701082747768L;

      try {
         if (b<"Ô">(this.I, -4123028952254821477L, var2)) {
            b<"Ô">(var1, true, -4123383966699638680L, var2);
         }
      } catch (Pl var4) {
         throw b<"d">(var4, -4123487306555183440L, var2);
      }
   }

   @EventHandler
   public native void B(Ya var1);

   @EventHandler
   public native void N(Yr var1);

   private static native wX m(Object[] var0);

   static {
      Loader.initClass(po.class);
      _811eba86aff3c855526c1ab49fd9d0bc();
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

   private static native void _811eba86aff3c855526c1ab49fd9d0bc();
}
