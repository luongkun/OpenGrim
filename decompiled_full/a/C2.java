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
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentMap;
import java.util.regex.Pattern;
import native.Loader;

public class C2 {
   public static int T;
   private static int p;
   private static String q;
   private final int[] s;
   private final Pattern b;
   private final j0<yR> Q;
   private final j0<int[]> g;
   private final j0<String> n;
   private final Fb L;
   private final j0<D7> S;
   private final j0<yR> i;
   private final Set<String> J;
   private static int e;
   private static long a;
   private static String[] c;
   private static ConcurrentMap d;
   private static Map f;
   private static long[] h;
   private static ConcurrentMap j;
   private static Map k;
   private static Object[] l;
   private static String[] m;

   public C2(Fb var1) {
      long var2 = a ^ 26063564603130L;
      long var10001 = var2 ^ 61559126297706L;
      int var4 = (int)((var2 ^ 61559126297706L) >>> 48);
      int var5 = (int)((var2 ^ 61559126297706L) << 16 >>> 32);
      int var6 = (int)(var10001 << 48 >>> 48);
      super();
      int[] var10 = new int[b<"j">(13466, 6023487093599340793L ^ var2)];
      var10[0] = b<"j">(11617, 4328581958210621710L ^ var2);
      var10[1] = b<"j">(4935, 9056993442855595833L ^ var2);
      var10[2] = b<"j">(26497, 6858698351182568416L ^ var2);
      var10[3] = b<"j">(4935, 9056993442855595833L ^ var2);
      var10[4] = b<"j">(825, 6033391736063573829L ^ var2);
      var10[5] = b<"j">(4888, 2854748622025535346L ^ var2);
      var10[b<"j">(20092, 7359310275936776707L ^ var2)] = b<"j">(4935, 9056993442855595833L ^ var2);
      this.s = c<"Ì">(var10, -1589129683025811444L, var2).k();
      this.b = Pattern.compile(a<"n">(3713, 8949986113325376298L ^ var2));
      this.Q = new j0<>();
      this.g = new j0<>();
      this.n = new j0<>();
      this.S = new j0<>();
      int var10000 = c<"Ì">(-1589202406689796241L, var2);
      this.i = new j0<>();
      this.J = Set.of(
         a<"n">(20044, 2713045522983543800L ^ var2),
         a<"n">(28161, 3254500124253897654L ^ var2),
         a<"n">(3984, 7380035397740831275L ^ var2),
         a<"n">(22783, 3481559174893237568L ^ var2),
         a<"n">(12658, 6934008337499757787L ^ var2),
         a<"n">(9867, 4848528124830681917L ^ var2),
         a<"n">(17701, 2809925816350599319L ^ var2),
         a<"n">(21049, 1334962127160770436L ^ var2)
      );
      this.L = Objects.requireNonNull(var1, null);
      int var7 = var10000;

      try {
         var1.Z(this::X);
         if (c<"Ì">(-1588933064790946179L, var2)) {
            c<"Ì">(++var7, -1588757001736256918L, var2);
         }
      } catch (Pl var8) {
         throw c<"Ì">(var8, -1588677362111525911L, var2);
      }
   }

   public native CompletableFuture<yR> e(String var1);

   public native yR E(String var1);

   public native yR T(String var1, yR var2);

   public native int A();

   public native CompletableFuture<int[]> U(String var1);

   public native int[] v(String var1);

   public native CompletableFuture<D7> H(String var1);

   public native D7 T(String var1);

   public native D7 r(String var1, D7 var2);

   public native CompletableFuture<yR> r(String var1);

   public native yR a(String var1);

   public native yR z(String var1, yR var2);

   public native CompletableFuture<yR> P(int var1);

   public native yR M(int var1);

   public native yR T(int var1, yR var2);

   public native CompletableFuture<yR> k(String var1, int var2);

   public native CompletableFuture<_N> J(String var1, int var2);

   private native CompletableFuture b(Object[] var1);

   public native yR L(String var1, int var2);

   public native yR a(String var1, int var2, yR var3);

   public static native String Q(String var0, int var1);

   private native CompletableFuture P(Object[] var1);

   private native void X(short var1, int var2, short var3, List var4);

   public native CompletableFuture<Void> D(Collection<String> var1);

   private native void d(Object[] var1);

   private native boolean T(Object[] var1);

   private native String E(Object[] var1);

   private native String d(Object[] var1);

   private native String W(Object[] var1);

   private native String h(Object[] var1);

   private static native int X(Object[] var0);

   private native String v(Object[] var1);

   private native String f(Object[] var1);

   private native String o(Object[] var1);

   private static native int[] m(long var0, int[] var2);

   public static void p(int var0) {
      e = var0;
   }

   public static int B() {
      return e;
   }

   public static int x() {
      int var0 = B();
      return var0 == 0 ? 51 : 0;
   }

   static {
      Loader.initClass(C2.class);
      _ae09bb0f3278943b8bd016800711c3f6();
   }

   private static native Pl a(Pl var0);

   private static native String a(byte[] var0);

   private static native String a(int var0, long var1);

   private static native String a(int var0, long var1, String var3, int var4, long var5);

   private static native Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite a(Lookup var0, String var1, MethodType var2);

   private static native int b(int var0, long var1);

   private static native int a(int var0, long var1, int var3, int var4, long var5);

   private static native int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite b(Lookup var0, String var1, MethodType var2);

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

   private static native CallSite c(Lookup var0, String var1, MethodType var2);

   private static native void _ae09bb0f3278943b8bd016800711c3f6();
}
