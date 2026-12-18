package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.concurrent.ConcurrentMap;
import native.Loader;

public class ex {
   private static int d;
   private final int[] i;
   private final CP[] D;
   private final int[] C;
   private final int[] m;
   private int S;
   private static int p;
   private static long a;
   private static long[] b;
   private static ConcurrentMap c;
   private static Map e;
   private static Object[] f;
   private static String[] g;

   public ex() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/ex.a J
      // 03: ldc2_w 110105140785236
      // 06: lxor
      // 07: lstore 1
      // 08: aload 0
      // 09: invokespecial java/lang/Object.<init> ()V
      // 0c: aload 0
      // 0d: ldc2_w -2758632131248724922
      // 10: lload 1
      // 11: invokedynamic l (JJ)[La/CP; bsm=a/ex.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16: arraylength
      // 17: newarray 10
      // 19: putfield a/ex.i [I
      // 1c: ldc2_w -2759573604738131652
      // 1f: lload 1
      // 20: invokedynamic l (JJ)I bsm=a/ex.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25: aload 0
      // 26: sipush 23688
      // 29: ldc2_w 493387811338574939
      // 2c: lload 1
      // 2d: lxor
      // 2e: invokedynamic c (IJ)I bsm=a/ex.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33: anewarray 63
      // 36: putfield a/ex.D [La/CP;
      // 39: aload 0
      // 3a: sipush 23688
      // 3d: ldc2_w 493387811338574939
      // 40: lload 1
      // 41: lxor
      // 42: invokedynamic c (IJ)I bsm=a/ex.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47: newarray 10
      // 49: putfield a/ex.C [I
      // 4c: aload 0
      // 4d: sipush 23688
      // 50: ldc2_w 493387811338574939
      // 53: lload 1
      // 54: lxor
      // 55: invokedynamic c (IJ)I bsm=a/ex.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a: newarray 10
      // 5c: putfield a/ex.m [I
      // 5f: aload 0
      // 60: getfield a/ex.i [I
      // 63: bipush -1
      // 64: invokestatic java/util/Arrays.fill ([II)V
      // 67: aload 0
      // 68: getfield a/ex.C [I
      // 6b: sipush 8101
      // 6e: ldc2_w 9210736129205149556
      // 71: lload 1
      // 72: lxor
      // 73: invokedynamic c (IJ)I bsm=a/ex.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 78: invokestatic java/util/Arrays.fill ([II)V
      // 7b: istore 3
      // 7c: aload 0
      // 7d: ldc2_w -2758257758800489651
      // 80: lload 1
      // 81: invokedynamic l (Ljava/lang/Object;JJ)V bsm=a/ex.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 86: iload 3
      // 87: ifeq bb
      // 8a: ldc2_w -2759356131373463124
      // 8d: lload 1
      // 8e: invokedynamic l (JJ)Z bsm=a/ex.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 93: ifeq b1
      // 96: goto a3
      // 99: ldc2_w -2757347221271145025
      // 9c: lload 1
      // 9d: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/ex.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a2: athrow
      // a3: bipush 0
      // a4: goto b2
      // a7: ldc2_w -2757347221271145025
      // aa: lload 1
      // ab: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/ex.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b0: athrow
      // b1: bipush 1
      // b2: ldc2_w -2758687847001385910
      // b5: lload 1
      // b6: invokedynamic l (ZJJ)V bsm=a/ex.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bb: return
      // try (53 -> 63): 64 a/Pl
      // try (59 -> 70): 70 a/Pl
   }

   public void w(Object var1, CP var2, boolean var3, Priority var4) {
      long var5 = a ^ 61860133692852L;
      long var7 = var5 ^ 71520983991516L;
      Object[] var10009 = new Object[]{null, null, null, null, null, null, 0};
      var10009[5] = false;
      var10009[4] = var7;
      var10009[3] = var4;
      var10009[2] = var3;
      var10009[1] = var2;
      var10009[0] = var1;
      this.K(var10009);
   }

   public native void Z(Object var1, CP var2, boolean var3, int var4, Priority var5);

   public void c(Object param1, CP param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/ex.a J
      // 03: ldc2_w 29657829662880
      // 06: lxor
      // 07: lstore 3
      // 08: lload 3
      // 09: dup2
      // 0a: ldc2_w 83711519200573
      // 0d: lxor
      // 0e: dup2
      // 0f: bipush 16
      // 11: lushr
      // 12: lstore 5
      // 14: dup2
      // 15: bipush 48
      // 17: lshl
      // 18: bipush 48
      // 1a: lushr
      // 1b: l2i
      // 1c: istore 7
      // 1e: pop2
      // 1f: pop2
      // 20: ldc2_w -3945020541913462328
      // 23: lload 3
      // 24: invokedynamic l (JJ)I bsm=a/ex.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: istore 8
      // 2b: aload 1
      // 2c: ifnull 40
      // 2f: aload 2
      // 30: ifnonnull 4b
      // 33: goto 40
      // 36: ldc2_w -3940771079117470389
      // 39: lload 3
      // 3a: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/ex.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f: athrow
      // 40: return
      // 41: ldc2_w -3940771079117470389
      // 44: lload 3
      // 45: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/ex.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a: athrow
      // 4b: aload 0
      // 4c: getfield a/ex.i [I
      // 4f: aload 2
      // 50: invokevirtual a/CP.ordinal ()I
      // 53: iaload
      // 54: istore 9
      // 56: iload 8
      // 58: ifne b0
      // 5b: iload 9
      // 5d: ifge 78
      // 60: goto 6d
      // 63: ldc2_w -3940771079117470389
      // 66: lload 3
      // 67: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/ex.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6c: athrow
      // 6d: return
      // 6e: ldc2_w -3940771079117470389
      // 71: lload 3
      // 72: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/ex.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 77: athrow
      // 78: aload 0
      // 79: lload 5
      // 7b: iload 7
      // 7d: i2c
      // 7e: aload 2
      // 7f: aload 1
      // 80: iload 9
      // 82: ldc2_w -3944139472574440780
      // 85: lload 3
      // 86: invokedynamic l (Ljava/lang/Object;IJJ)I bsm=a/ex.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8b: bipush 4
      // 8c: anewarray 4
      // 8f: dup_x1
      // 90: swap
      // 91: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 94: bipush 3
      // 95: swap
      // 96: aastore
      // 97: dup_x1
      // 98: swap
      // 99: bipush 2
      // 9a: swap
      // 9b: aastore
      // 9c: dup_x1
      // 9d: swap
      // 9e: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // a1: bipush 1
      // a2: swap
      // a3: aastore
      // a4: dup_x2
      // a5: dup_x2
      // a6: pop
      // a7: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // aa: bipush 0
      // ab: swap
      // ac: aastore
      // ad: invokevirtual a/ex.E ([Ljava/lang/Object;)V
      // b0: return
      // try (25 -> 29): 30 a/Pl
      // try (27 -> 35): 35 a/Pl
      // try (45 -> 49): 50 a/Pl
      // try (47 -> 55): 55 a/Pl
   }

   public native void O(Object var1);

   public native boolean M(Object var1, CP var2);

   @EventHandler(priority = Priority.LOWEST)
   public native void E(Y5 var1);

   @EventHandler
   public native void q(Yr var1);

   private native void K(Object[] var1);

   private native void E(Object[] var1);

   private native void Y(Object[] var1);

   private native int G(Object[] var1);

   private native void B(Object[] var1);

   private static native void a(Object[] var0);

   private native Priority f(Object[] var1);

   public static void i(int var0) {
      p = var0;
   }

   public static int k() {
      return p;
   }

   public static int J() {
      int var0 = k();
      return var0 == 0 ? 67 : 0;
   }

   static {
      Loader.initClass(ex.class);
      _78a128a9a68921d577b8e7d4c8c3569c();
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

   private static Field c(long var0, long var2) {
      int var4 = a(var0, var2);
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = g[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            f[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  f[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(928040613184438L, 0L);
         }
      }
   }

   private static native Method a(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method b(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method d(long var0, long var2);

   private static native MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6);

   private static native Object a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4);

   private static native CallSite b(Lookup var0, String var1, MethodType var2);

   private static native void _78a128a9a68921d577b8e7d4c8c3569c();
}
