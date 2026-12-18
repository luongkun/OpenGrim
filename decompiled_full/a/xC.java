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
import java.util.Set;
import java.util.AbstractMap.SimpleImmutableEntry;
import lombok.Generated;
import native.Loader;

public abstract class xC extends xr implements pV {
   protected final int P;
   protected final int K;
   protected vS H;
   protected final List<vS> e;
   protected final Set<vS> C;
   protected boolean W;
   protected boolean t;
   protected final boolean T;
   protected boolean i;
   protected String Y;
   protected zO Q;
   protected iD B;
   private static int[] x;
   private static long bb;
   private static long jb;
   private static Object[] ub;
   private static String[] vb;

   public xC(eu var1) {
      long var2 = bb ^ 34232676994318L;
      e<"e">(7091290699112329972L, var2);
      super();
      this.e = new ArrayList<>();
      this.C = Collections.newSetFromMap(new IdentityHashMap<>());
      this.P = var1.j();
      this.K = fR.B(this.P);
      this.T = var1.d();
      this.t = var1.K();
      this.i = var1.M();
      this.Y = var1.S();
      this.Q = var1.v();
      if (var1.k() != e<"ð">(7091202687688070147L, var2)) {
         vS var5 = new vS();
         var5.z(var1.k());
         this.e.add(var5);
         v4.b();
      }

      try {
         if (!e<"e">(7091413508055225124L, var2)) {
            e<"e">(new int[3], 7092631779725886438L, var2);
         }
      } catch (Pl var6) {
         throw e<"e">(var6, 7092899534566231381L, var2);
      }
   }

   @Override
   public native boolean G();

   @Override
   public vS w() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/xC.bb J
      // 03: ldc2_w 128708599127071
      // 06: lxor
      // 07: lstore 1
      // 08: lload 1
      // 09: dup2
      // 0a: ldc2_w 50065643847735
      // 0d: lxor
      // 0e: dup2
      // 0f: bipush 56
      // 11: lushr
      // 12: l2i
      // 13: istore 3
      // 14: dup2
      // 15: bipush 8
      // 17: lshl
      // 18: bipush 8
      // 1a: lushr
      // 1b: lstore 4
      // 1d: pop2
      // 1e: pop2
      // 1f: ldc2_w -5514594535029152795
      // 22: lload 1
      // 23: invokedynamic e (JJ)[I bsm=a/xC.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28: astore 6
      // 2a: aload 0
      // 2b: aload 6
      // 2d: ifnull ab
      // 30: getfield a/xC.H La/vS;
      // 33: ifnull 8a
      // 36: goto 43
      // 39: ldc2_w -5512862648619541436
      // 3c: lload 1
      // 3d: invokedynamic e (Ljava/lang/Object;JJ)La/Pl; bsm=a/xC.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42: athrow
      // 43: aload 0
      // 44: aload 6
      // 46: ifnull 82
      // 49: goto 56
      // 4c: ldc2_w -5512862648619541436
      // 4f: lload 1
      // 50: invokedynamic e (Ljava/lang/Object;JJ)La/Pl; bsm=a/xC.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55: athrow
      // 56: aload 0
      // 57: getfield a/xC.H La/vS;
      // 5a: iload 3
      // 5b: i2b
      // 5c: swap
      // 5d: lload 4
      // 5f: dup2_x1
      // 60: pop2
      // 61: invokevirtual a/xC.g (BJLa/vS;)Z
      // 64: ifeq 88
      // 67: goto 74
      // 6a: ldc2_w -5512862648619541436
      // 6d: lload 1
      // 6e: invokedynamic e (Ljava/lang/Object;JJ)La/Pl; bsm=a/xC.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 73: athrow
      // 74: aload 0
      // 75: goto 82
      // 78: ldc2_w -5512862648619541436
      // 7b: lload 1
      // 7c: invokedynamic e (Ljava/lang/Object;JJ)La/Pl; bsm=a/xC.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 81: athrow
      // 82: getfield a/xC.H La/vS;
      // 85: goto 89
      // 88: aconst_null
      // 89: areturn
      // 8a: aload 0
      // 8b: getfield a/xC.e Ljava/util/List;
      // 8e: invokeinterface java/util/List.stream ()Ljava/util/stream/Stream; 1
      // 93: aload 0
      // 94: iload 3
      // 95: i2b
      // 96: lload 4
      // 98: invokedynamic test (La/xC;BJ)Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, a/xC.g (BJLa/vS;)Z, (La/vS;)Z ]
      // 9d: invokeinterface java/util/stream/Stream.filter (Ljava/util/function/Predicate;)Ljava/util/stream/Stream; 2
      // a2: invokeinterface java/util/stream/Stream.findFirst ()Ljava/util/Optional; 1
      // a7: aconst_null
      // a8: invokevirtual java/util/Optional.orElse (Ljava/lang/Object;)Ljava/lang/Object;
      // ab: checkcast a/vS
      // ae: areturn
      // try (25 -> 30): 31 a/Pl
      // try (28 -> 38): 39 a/Pl
      // try (35 -> 53): 54 a/Pl
      // try (43 -> 59): 60 a/Pl
   }

   private boolean g(byte param1, long param2, vS param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: iload 1
      // 01: i2l
      // 02: bipush 56
      // 04: lshl
      // 05: lload 2
      // 06: bipush 8
      // 08: lshl
      // 09: bipush 8
      // 0b: lushr
      // 0c: lor
      // 0d: getstatic a/xC.bb J
      // 10: lxor
      // 11: lstore 5
      // 13: ldc2_w 6641509059892743350
      // 16: lload 5
      // 18: invokedynamic e (JJ)[I bsm=a/xC.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d: astore 7
      // 1f: aload 4
      // 21: ifnull d0
      // 24: aload 0
      // 25: getfield a/xC.e Ljava/util/List;
      // 28: aload 4
      // 2a: invokeinterface java/util/List.contains (Ljava/lang/Object;)Z 2
      // 2f: iload 1
      // 30: iflt 81
      // 33: aload 7
      // 35: ifnull 81
      // 38: goto 46
      // 3b: ldc2_w 6642027220623143703
      // 3e: lload 5
      // 40: invokedynamic e (Ljava/lang/Object;JJ)La/Pl; bsm=a/xC.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45: athrow
      // 46: ifeq d0
      // 49: goto 57
      // 4c: ldc2_w 6642027220623143703
      // 4f: lload 5
      // 51: invokedynamic e (Ljava/lang/Object;JJ)La/Pl; bsm=a/xC.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 56: athrow
      // 57: aload 4
      // 59: iload 1
      // 5a: iflt 9d
      // 5d: aload 7
      // 5f: ifnull 9d
      // 62: goto 70
      // 65: ldc2_w 6642027220623143703
      // 68: lload 5
      // 6a: invokedynamic e (Ljava/lang/Object;JJ)La/Pl; bsm=a/xC.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6f: athrow
      // 70: invokevirtual a/vS.t ()Z
      // 73: goto 81
      // 76: ldc2_w 6642027220623143703
      // 79: lload 5
      // 7b: invokedynamic e (Ljava/lang/Object;JJ)La/Pl; bsm=a/xC.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 80: athrow
      // 81: ifeq d0
      // 84: aload 4
      // 86: iload 1
      // 87: iflt b3
      // 8a: aload 7
      // 8c: ifnull b3
      // 8f: goto 9d
      // 92: ldc2_w 6642027220623143703
      // 95: lload 5
      // 97: invokedynamic e (Ljava/lang/Object;JJ)La/Pl; bsm=a/xC.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9c: athrow
      // 9d: invokevirtual a/vS.D ()Z
      // a0: ifne d0
      // a3: aload 4
      // a5: goto b3
      // a8: ldc2_w 6642027220623143703
      // ab: lload 5
      // ad: invokedynamic e (Ljava/lang/Object;JJ)La/Pl; bsm=a/xC.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b2: athrow
      // b3: invokevirtual a/vS.K ()Z
      // b6: aload 7
      // b8: ifnull cd
      // bb: ifne d0
      // be: goto cc
      // c1: ldc2_w 6642027220623143703
      // c4: lload 5
      // c6: invokedynamic e (Ljava/lang/Object;JJ)La/Pl; bsm=a/xC.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cb: athrow
      // cc: bipush 1
      // cd: goto d1
      // d0: bipush 0
      // d1: ireturn
      // try (17 -> 27): 28 a/Pl
      // try (19 -> 33): 34 a/Pl
      // try (32 -> 43): 44 a/Pl
      // try (38 -> 49): 50 a/Pl
      // try (54 -> 60): 61 a/Pl
      // try (65 -> 68): 69 a/Pl
      // try (73 -> 77): 78 a/Pl
   }

   @Override
   public boolean r() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/xC.bb J
      // 03: ldc2_w 15722365860028
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 1719040521174402886
      // 0b: lload 1
      // 0c: invokedynamic e (JJ)[I bsm=a/xC.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: aload 0
      // 13: aload 3
      // 14: ifnull 6b
      // 17: getfield a/xC.H La/vS;
      // 1a: ifnull 6a
      // 1d: goto 2a
      // 20: ldc2_w 1719561293655963879
      // 23: lload 1
      // 24: invokedynamic e (Ljava/lang/Object;JJ)La/Pl; bsm=a/xC.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: athrow
      // 2a: aload 0
      // 2b: getfield a/xC.e Ljava/util/List;
      // 2e: aload 3
      // 2f: ifnull 7f
      // 32: goto 3f
      // 35: ldc2_w 1719561293655963879
      // 38: lload 1
      // 39: invokedynamic e (Ljava/lang/Object;JJ)La/Pl; bsm=a/xC.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e: athrow
      // 3f: aload 0
      // 40: getfield a/xC.H La/vS;
      // 43: invokeinterface java/util/List.contains (Ljava/lang/Object;)Z 2
      // 48: ifeq 6a
      // 4b: goto 58
      // 4e: ldc2_w 1719561293655963879
      // 51: lload 1
      // 52: invokedynamic e (Ljava/lang/Object;JJ)La/Pl; bsm=a/xC.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57: athrow
      // 58: aload 0
      // 59: getfield a/xC.H La/vS;
      // 5c: invokevirtual a/vS.D ()Z
      // 5f: ireturn
      // 60: ldc2_w 1719561293655963879
      // 63: lload 1
      // 64: invokedynamic e (Ljava/lang/Object;JJ)La/Pl; bsm=a/xC.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 69: athrow
      // 6a: aload 0
      // 6b: aload 3
      // 6c: ifnull 95
      // 6f: getfield a/xC.e Ljava/util/List;
      // 72: goto 7f
      // 75: ldc2_w 1719561293655963879
      // 78: lload 1
      // 79: invokedynamic e (Ljava/lang/Object;JJ)La/Pl; bsm=a/xC.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7e: athrow
      // 7f: invokeinterface java/util/List.isEmpty ()Z 1
      // 84: ifne bf
      // 87: aload 0
      // 88: goto 95
      // 8b: ldc2_w 1719561293655963879
      // 8e: lload 1
      // 8f: invokedynamic e (Ljava/lang/Object;JJ)La/Pl; bsm=a/xC.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 94: athrow
      // 95: getfield a/xC.e Ljava/util/List;
      // 98: invokeinterface java/util/List.stream ()Ljava/util/stream/Stream; 1
      // 9d: invokedynamic test ()Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, a/vS.D ()Z, (La/vS;)Z ]
      // a2: invokeinterface java/util/stream/Stream.allMatch (Ljava/util/function/Predicate;)Z 2
      // a7: aload 3
      // a8: ifnull bc
      // ab: ifeq bf
      // ae: goto bb
      // b1: ldc2_w 1719561293655963879
      // b4: lload 1
      // b5: invokedynamic e (Ljava/lang/Object;JJ)La/Pl; bsm=a/xC.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ba: athrow
      // bb: bipush 1
      // bc: goto c0
      // bf: bipush 0
      // c0: ireturn
      // try (8 -> 13): 14 a/Pl
      // try (11 -> 22): 23 a/Pl
      // try (18 -> 31): 32 a/Pl
      // try (27 -> 40): 40 a/Pl
      // try (45 -> 48): 49 a/Pl
      // try (53 -> 56): 57 a/Pl
      // try (61 -> 68): 69 a/Pl
   }

   public native vS E();

   public native boolean W(vS var1);

   public native boolean K();

   public native void D(vS var1);

   public native void D();

   public native boolean T(vS var1);

   public native void F(vS var1);

   public native void m();

   @Override
   public boolean L() {
      return fR.t(this.K);
   }

   @Override
   public int[] U() {
      return mf.a(this.K);
   }

   public int[] X() {
      return mf.h(this.K);
   }

   private boolean g(Object[] var1) {
      return fR.p(this.K);
   }

   native void A(Object[] var1);

   protected native void R();

   protected native void W();

   public native void m(boolean var1);

   public native void b();

   protected boolean k() {
      return an.L.Y();
   }

   @Generated
   public native int t();

   @Generated
   public native int O();

   @Generated
   public native vS G();

   @Generated
   public native List<vS> A();

   @Generated
   public native Set<vS> Q();

   @Generated
   public native boolean q();

   @Generated
   public native boolean h();

   @Generated
   public native boolean H();

   @Generated
   public native boolean u();

   @Generated
   public String w() {
      return this.Y;
   }

   @Generated
   public native zO s();

   @Generated
   public native iD H();

   @Generated
   public native xC D(vS var1);

   @Generated
   public xC r(boolean var1) {
      this.W = var1;
      return this;
   }

   @Generated
   public native xC b(boolean var1);

   @Generated
   public native xC D(boolean var1);

   @Generated
   public native xC p(String var1);

   @Generated
   public native xC D(zO var1);

   @Generated
   public native xC O(iD var1);

   public static void y(int[] var0) {
      x = var0;
   }

   public static int[] P() {
      return x;
   }

   static {
      Loader.initClass(xC.class);
      _d979516e6f06a5426d314022f956b4e3();
   }

   private static native Pl b(Pl var0);

   private static native int i(long var0, long var2);

   private static native void bb();

   private static native Class j(long var0, long var2);

   private static native Field e(Class var0, String var1, Class var2);

   private static native Field f(Class var0, String var1, Class var2);

   private static Field k(long var0, long var2) {
      int var4 = i(var0, var2);
      Object var5 = ub[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = vb[var4];
      int var7 = var6.indexOf(8);
      Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = j(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = e(var12, var10, var11);
         if (var13 != null) {
            ub[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = f(var14[var15], var10, var11);
               if (var13 != null) {
                  ub[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = j(282761774974443L, 0L);
         }
      }
   }

   private static native Method e(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method f(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method l(long var0, long var2);

   private static native MethodHandle c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6);

   private static native Object c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4);

   private static native CallSite e(Lookup var0, String var1, MethodType var2);

   private static native void _d979516e6f06a5426d314022f956b4e3();
}
