package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentMap;
import native.Loader;
import org.jspecify.annotations.Nullable;

public enum Sm {
   m,
   a,
   n,
   A,
   U,
   G,
   N,
   o,
   d,
   t,
   z,
   l,
   F,
   c;

   private static Set<CNM> W;
   private static Set<CNM> Z;
   private static Set<CNM> P;
   private static Set<CNM> D;
   private final double j;
   private final CFr Q;
   private final String M;
   private final int L;
   private final Set<CNM> q;
   private static long b;
   private static long[] e;
   private static ConcurrentMap g;
   private static Map h;
   private static Object[] i;
   private static String[] k;

   Sm(double var3, CFr var5, String var6) {
      this(var3, var5, var6, 1, Set.of());
   }

   Sm(double var3, CFr var5, String var6, int var7, Set<CNM> var8) {
      this.j = var3;
      this.Q = var5;
      this.M = var6;
      this.L = var7;
      this.q = var8;
   }

   public double Z() {
      return this.j;
   }

   public native CFr L();

   public String j() {
      return this.M;
   }

   public native int H();

   public native boolean H(i9 var1);

   public static native boolean u(i9 var0);

   public static native boolean R(i9 var0);

   public static native @Nullable Sm R(dw var0, int var1, int var2, int var3, i9 var4);

   private static boolean j(CNM param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Sm.b J
      // 03: ldc2_w 42815680606523
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 5688317975292008688
      // 0b: lload 1
      // 0c: invokedynamic Æ (JJ)Z bsm=a/Sm.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 3
      // 12: aload 0
      // 13: iload 3
      // 14: ifeq 3e
      // 17: ldc2_w 5688081456603904204
      // 1a: lload 1
      // 1b: invokedynamic ù (JJ)La/CNM; bsm=a/Sm.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20: if_acmpeq 4a
      // 23: goto 30
      // 26: ldc2_w 5691376530463958293
      // 29: lload 1
      // 2a: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Sm.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f: athrow
      // 30: aload 0
      // 31: goto 3e
      // 34: ldc2_w 5691376530463958293
      // 37: lload 1
      // 38: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Sm.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d: athrow
      // 3e: ldc2_w 5688566831578969804
      // 41: lload 1
      // 42: invokedynamic ù (JJ)La/CNM; bsm=a/Sm.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47: if_acmpne 58
      // 4a: bipush 1
      // 4b: goto 59
      // 4e: ldc2_w 5691376530463958293
      // 51: lload 1
      // 52: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Sm.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57: athrow
      // 58: bipush 0
      // 59: ireturn
      // try (8 -> 15): 16 a/Pl
      // try (11 -> 21): 22 a/Pl
      // try (26 -> 32): 32 a/Pl
   }

   private static native boolean x(i9 var0);

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      Loader.initClass(Sm.class);
      _c833540b2d37cd93ec30978436f0ba7c();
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

   private static native void _c833540b2d37cd93ec30978436f0ba7c();
}
