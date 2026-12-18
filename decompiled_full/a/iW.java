package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentMap;
import native.Loader;
import org.jspecify.annotations.Nullable;

public class iW {
   public final LA i;
   public final HO D;
   public final HO W;
   public final Lu q;
   public final L0 Q;
   public final L0 d;
   public final L0 E;
   public final Lu P;
   public final Lu y;
   public final LM<CEn> N;
   public final b1 G;
   public final b1 R;
   private final Map<RV, Integer> b;
   private final Set<bD<?>> F;
   private final List<CEn> O;
   private @Nullable bD<?> h;
   private @Nullable RV K;
   private int s;
   private boolean J;
   private static long a;
   private static long[] c;
   private static ConcurrentMap e;
   private static Map f;
   private static Object[] g;
   private static String[] j;

   public iW(Uj var1) {
      long var2 = a ^ 455922082384L;
      b<"U">(640390328723063190L, var2);
      super();
      this.b = new IdentityHashMap<>();

      try {
         this.F = Collections.newSetFromMap(new IdentityHashMap<>());
         this.O = new ArrayList<>();
         this.i = b<"Ù">(var1, a<"c">(14290, 3628690156125157634L ^ var2), 640128425259430100L, var2);
         this.D = b<"Ù">(var1, true, 648063989210686651L, var2);
         this.W = b<"Ù">(var1, true, 648063989210686651L, var2);
         this.q = b<"Ù">(var1, 0, 639612277442207759L, var2);
         this.Q = b<"Ù">(var1, 250.0F, 640251372934999227L, var2);
         this.d = b<"Ù">(var1, 200.0F, 640251372934999227L, var2);
         this.E = b<"Ù">(var1, 200.0F, 640251372934999227L, var2);
         this.P = b<"Ù">(var1, 0, 639612277442207759L, var2);
         this.y = b<"Ù">(var1, 0, 639612277442207759L, var2);
         this.N = b<"Ù">(var1, a<"c">(24236, 1766560141139775614L ^ var2), 641062367359883554L, var2);
         this.G = new b1(var1);
         this.R = new b1(var1);
         b<"Ù">(this.G.b.C, true, 641657684635951787L, var2);
         b<"Ù">(this.R.b.C, true, 641657684635951787L, var2);
         this.G.Z(false);
         this.R.Z(false);
         if (!b<"U">(640546806498702110L, var2)) {
            b<"U">(new AY[2], 647658218191640358L, var2);
         }
      } catch (Pl var5) {
         throw b<"U">(var5, 639705345675302193L, var2);
      }
   }

   native void M(Object[] var1);

   native void R(Object[] var1);

   native void g(Object[] var1);

   native void P(Object[] var1);

   private native void F(Object[] var1);

   native void y(Object[] var1);

   native void s(Object[] var1);

   native void W(Object[] var1);

   private native void p(Object[] var1);

   private static native float o(Object[] var0);

   native void o(long var1);

   native void G(Object[] var1);

   private static native void O(Object[] var0);

   static {
      Loader.initClass(iW.class);
      _3a7ddb3c931a0a1e87413925a9949086();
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

   private static native void _3a7ddb3c931a0a1e87413925a9949086();
}
