package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.function.Predicate;
import native.Loader;

public class jn {
   private final boolean O;
   private final boolean f;
   private final boolean s;
   private final boolean U;
   private final boolean V;
   private final boolean F;
   private final boolean D;
   private final boolean K;
   private final boolean B;
   private final boolean x;
   private final int I;
   private final int h;
   private final double G;
   private final Ow X;
   private final double p;
   private final double v;
   private final int e;
   private final double w;
   private final int N;
   private final dG q;
   private final B3 A;
   private final iX m;
   private final nF n;
   private final Predicate<Pg> Q;
   private static String[] l;
   private static long a;
   private static Object[] b;
   private static String[] c;

   private jn(tL var1) {
      this.O = var1.j;
      this.f = var1.p;
      this.s = var1.U;
      this.U = var1.c;
      this.V = var1.i;
      this.F = var1.E;
      this.D = var1.F;
      this.K = var1.y;
      this.B = var1.w;
      this.x = var1.k;
      this.I = var1.z;
      this.h = var1.q;
      this.G = var1.Z;
      this.X = var1.s;
      this.p = var1.o;
      this.v = var1.G;
      this.e = var1.Q;
      this.w = var1.O;
      this.N = var1.V;
      this.q = var1.D;
      this.A = var1.v;
      this.m = var1.C;
      this.n = var1.a;
      this.Q = var1.W;
   }

   public static tL B() {
      long var0 = a ^ 87484469295607L;
      long var2 = var0 ^ 52840819959959L;
      return new tL(var2);
   }

   public native tL l();

   public boolean i() {
      return this.O;
   }

   public boolean E() {
      return this.f;
   }

   public boolean F() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/jn.a J
      // 03: ldc2_w 27333493275106
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -8186661066845174214
      // 0b: lload 1
      // 0c: invokedynamic g (JJ)[Ljava/lang/String; bsm=a/jn.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: aload 0
      // 13: aload 3
      // 14: ifnonnull 38
      // 17: getfield a/jn.f Z
      // 1a: ifeq 53
      // 1d: goto 2a
      // 20: ldc2_w -8186361971385772560
      // 23: lload 1
      // 24: invokedynamic g (Ljava/lang/Object;JJ)La/Pl; bsm=a/jn.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: athrow
      // 2a: aload 0
      // 2b: goto 38
      // 2e: ldc2_w -8186361971385772560
      // 31: lload 1
      // 32: invokedynamic g (Ljava/lang/Object;JJ)La/Pl; bsm=a/jn.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: athrow
      // 38: getfield a/jn.s Z
      // 3b: aload 3
      // 3c: ifnonnull 50
      // 3f: ifeq 53
      // 42: goto 4f
      // 45: ldc2_w -8186361971385772560
      // 48: lload 1
      // 49: invokedynamic g (Ljava/lang/Object;JJ)La/Pl; bsm=a/jn.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e: athrow
      // 4f: bipush 1
      // 50: goto 54
      // 53: bipush 0
      // 54: ireturn
      // try (8 -> 13): 14 a/Pl
      // try (11 -> 19): 20 a/Pl
      // try (24 -> 28): 29 a/Pl
   }

   public native boolean L();

   public boolean p() {
      return this.V;
   }

   public boolean g() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/jn.a J
      // 03: ldc2_w 10371344770374
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -7870266226640528738
      // 0b: lload 1
      // 0c: invokedynamic g (JJ)[Ljava/lang/String; bsm=a/jn.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: aload 0
      // 13: aload 3
      // 14: ifnonnull 38
      // 17: getfield a/jn.V Z
      // 1a: ifeq 53
      // 1d: goto 2a
      // 20: ldc2_w -7872254095976642220
      // 23: lload 1
      // 24: invokedynamic g (Ljava/lang/Object;JJ)La/Pl; bsm=a/jn.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: athrow
      // 2a: aload 0
      // 2b: goto 38
      // 2e: ldc2_w -7872254095976642220
      // 31: lload 1
      // 32: invokedynamic g (Ljava/lang/Object;JJ)La/Pl; bsm=a/jn.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: athrow
      // 38: getfield a/jn.F Z
      // 3b: aload 3
      // 3c: ifnonnull 50
      // 3f: ifeq 53
      // 42: goto 4f
      // 45: ldc2_w -7872254095976642220
      // 48: lload 1
      // 49: invokedynamic g (Ljava/lang/Object;JJ)La/Pl; bsm=a/jn.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e: athrow
      // 4f: bipush 1
      // 50: goto 54
      // 53: bipush 0
      // 54: ireturn
      // try (8 -> 13): 14 a/Pl
      // try (11 -> 19): 20 a/Pl
      // try (24 -> 28): 29 a/Pl
   }

   public boolean r() {
      return this.D;
   }

   public native boolean h();

   public boolean f() {
      return this.B;
   }

   public boolean c() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/jn.a J
      // 03: ldc2_w 76684628103657
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 2767600788472655409
      // 0b: lload 1
      // 0c: invokedynamic g (JJ)[Ljava/lang/String; bsm=a/jn.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: aload 0
      // 13: getfield a/jn.B Z
      // 16: aload 3
      // 17: ifnonnull 50
      // 1a: ifne 4f
      // 1d: goto 2a
      // 20: ldc2_w 2769553566940298747
      // 23: lload 1
      // 24: invokedynamic g (Ljava/lang/Object;JJ)La/Pl; bsm=a/jn.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: athrow
      // 2a: aload 0
      // 2b: getfield a/jn.x Z
      // 2e: aload 3
      // 2f: ifnonnull 50
      // 32: goto 3f
      // 35: ldc2_w 2769553566940298747
      // 38: lload 1
      // 39: invokedynamic g (Ljava/lang/Object;JJ)La/Pl; bsm=a/jn.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e: athrow
      // 3f: ifeq 53
      // 42: goto 4f
      // 45: ldc2_w 2769553566940298747
      // 48: lload 1
      // 49: invokedynamic g (Ljava/lang/Object;JJ)La/Pl; bsm=a/jn.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e: athrow
      // 4f: bipush 1
      // 50: goto 54
      // 53: bipush 0
      // 54: ireturn
      // try (8 -> 13): 14 a/Pl
      // try (12 -> 22): 23 a/Pl
      // try (18 -> 28): 29 a/Pl
   }

   public int Y() {
      return this.I;
   }

   public int p() {
      return this.h;
   }

   public double w() {
      return this.G;
   }

   public Ow E() {
      return this.X;
   }

   public double s() {
      return this.p;
   }

   public double G() {
      return this.v;
   }

   public int V() {
      return this.e;
   }

   public double k() {
      return this.w;
   }

   public native int Z();

   public boolean F(int param1, int param2, int param3, i9 param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/jn.a J
      // 03: ldc2_w 49823806079993
      // 06: lxor
      // 07: lstore 5
      // 09: ldc2_w -830889190386877407
      // 0c: lload 5
      // 0e: invokedynamic g (JJ)[Ljava/lang/String; bsm=a/jn.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: astore 7
      // 15: aload 0
      // 16: aload 7
      // 18: ifnonnull 3e
      // 1b: getfield a/jn.K Z
      // 1e: ifeq 6a
      // 21: goto 2f
      // 24: ldc2_w -828936498162978837
      // 27: lload 5
      // 29: invokedynamic g (Ljava/lang/Object;JJ)La/Pl; bsm=a/jn.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e: athrow
      // 2f: aload 0
      // 30: goto 3e
      // 33: ldc2_w -828936498162978837
      // 36: lload 5
      // 38: invokedynamic g (Ljava/lang/Object;JJ)La/Pl; bsm=a/jn.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d: athrow
      // 3e: getfield a/jn.q La/dG;
      // 41: iload 1
      // 42: iload 2
      // 43: iload 3
      // 44: aload 4
      // 46: ldc2_w -830768700472679993
      // 49: lload 5
      // 4b: invokedynamic Ò (Ljava/lang/Object;IIILjava/lang/Object;JJ)Z bsm=a/jn.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50: aload 7
      // 52: ifnonnull 67
      // 55: ifeq 6a
      // 58: goto 66
      // 5b: ldc2_w -828936498162978837
      // 5e: lload 5
      // 60: invokedynamic g (Ljava/lang/Object;JJ)La/Pl; bsm=a/jn.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 65: athrow
      // 66: bipush 1
      // 67: goto 6b
      // 6a: bipush 0
      // 6b: ireturn
      // try (8 -> 13): 14 a/Pl
      // try (11 -> 19): 20 a/Pl
      // try (24 -> 35): 36 a/Pl
   }

   public native boolean q(int var1, int var2, int var3, i9 var4);

   public boolean K(int var1, int var2, int var3) {
      long var4 = a ^ 109094248732951L;
      return a<"Ò">(this.m, var1, var2, var3, -1254340910867058425L, var4);
   }

   public native boolean C(int var1, int var2, int var3);

   public native boolean d(Pg var1);

   public static void u(String[] var0) {
      l = var0;
   }

   public static String[] y() {
      return l;
   }

   static {
      Loader.initClass(jn.class);
      _d58637172f61950bccaf27f8e37bbb52();
   }

   private static native Pl a(Pl var0);

   private static native int a(long var0, long var2);

   private static native void a();

   private static native Class b(long var0, long var2);

   private static native Field a(Class var0, String var1, Class var2);

   private static native Field b(Class var0, String var1, Class var2);

   private static Field c(long var0, long var2) {
      int var4 = a(var0, var2);
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = c[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            b[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  b[var4] = new SimpleImmutableEntry<>(var13, var8);
                  return var13;
               }
            }
         }

         if (var12.getName().equals("java.lang.Object")) {
            StringBuffer var19 = new StringBuffer();
            var19.append("NoSuchFieldException in ").append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
            throw new RuntimeException(var19.toString());
         }

         var12 = var12.getSuperclass();
         if (var12 == null) {
            var12 = b(719501658792873L, 0L);
         }
      }
   }

   private static native Method a(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method b(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method d(long var0, long var2);

   private static native MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6);

   private static native Object a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4);

   private static native CallSite a(Lookup var0, String var1, MethodType var2);

   private static native void _d58637172f61950bccaf27f8e37bbb52();
}
