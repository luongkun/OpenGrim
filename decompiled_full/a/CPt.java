package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.AbstractMap.SimpleImmutableEntry;
import native.Loader;

public class CPt {
   private static double t;
   private static double z;
   private static double o;
   private static double O;
   private static long a;
   private static Object[] b;
   private static String[] c;

   static double f(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 0
      // 01: dup
      // 02: bipush 4
      // 03: aaload
      // 04: checkcast java/lang/Boolean
      // 07: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 0a: istore 1
      // 0b: dup
      // 0c: bipush 1
      // 0d: aaload
      // 0e: checkcast a/wX
      // 11: astore 6
      // 13: dup
      // 14: bipush 3
      // 15: aaload
      // 16: checkcast java/lang/Boolean
      // 19: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 1c: istore 3
      // 1d: dup
      // 1e: bipush 2
      // 1f: aaload
      // 20: checkcast java/lang/Long
      // 23: invokevirtual java/lang/Long.longValue ()J
      // 26: lstore 4
      // 28: dup
      // 29: bipush 0
      // 2a: aaload
      // 2b: checkcast a/mz
      // 2e: astore 2
      // 2f: pop
      // 30: getstatic a/CPt.a J
      // 33: lload 4
      // 35: lxor
      // 36: lstore 4
      // 38: ldc2_w -1338175180317590046
      // 3b: lload 4
      // 3d: invokedynamic ù (JJ)[Ljava/lang/String; bsm=a/CPt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42: astore 7
      // 44: aload 6
      // 46: ldc2_w -1338344339528868663
      // 49: lload 4
      // 4b: invokedynamic ø (Ljava/lang/Object;JJ)I bsm=a/CPt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50: i2d
      // 51: ldc2_w 1.0E9
      // 54: aload 7
      // 56: ifnonnull 7d
      // 59: dmul
      // 5a: iload 3
      // 5b: ifeq 80
      // 5e: goto 6c
      // 61: ldc2_w -1338744121913634414
      // 64: lload 4
      // 66: invokedynamic ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/CPt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6b: athrow
      // 6c: ldc2_w 5.0E8
      // 6f: goto 7d
      // 72: ldc2_w -1338744121913634414
      // 75: lload 4
      // 77: invokedynamic ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/CPt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7c: athrow
      // 7d: goto 81
      // 80: dconst_0
      // 81: dadd
      // 82: iload 1
      // 83: ifeq 97
      // 86: ldc2_w 2.5E8
      // 89: goto 98
      // 8c: ldc2_w -1338744121913634414
      // 8f: lload 4
      // 91: invokedynamic ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/CPt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 96: athrow
      // 97: dconst_0
      // 98: dsub
      // 99: aload 2
      // 9a: aload 6
      // 9c: ldc2_w -1338780088631772398
      // 9f: lload 4
      // a1: invokedynamic ù (Ljava/lang/Object;JJ)La/mz; bsm=a/CPt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a6: ldc2_w -1339228868953670778
      // a9: lload 4
      // ab: invokedynamic ø (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=a/CPt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b0: dsub
      // b1: dreturn
      // try (38 -> 49): 50 a/Pl
      // try (46 -> 55): 56 a/Pl
      // try (62 -> 67): 67 a/Pl
   }

   static native double c(Object[] var0);

   static boolean d(Object[] var0) {
      long var1 = (Long)var0[0];
      double var3 = (Double)var0[1];
      double var5 = (Double)var0[2];
      var1 = a ^ var1;
      String[] var7 = a<"ù">(-5324428620233070956L, var1);

      try {
         double var10;
         int var10000 = (var10 = Math.floor(var3 / 1.0E9) - Math.floor(var5 / 1.0E9)) == 0.0 ? 0 : (var10 < 0.0 ? -1 : 1);
         if (var7 != null) {
            return (boolean)var10000;
         }

         if (!var10000) {
            return true;
         }
      } catch (Pl var8) {
         throw a<"ù">(var8, -5323852952483706140L, var1);
      }

      return false;
   }

   static {
      Loader.initClass(CPt.class);
      _859affc3d22a5ead25e45c4c1d876429();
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

   private static Method d(long var0, long var2) {
      int var4 = a(var0, var2);
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = c[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      int var11 = -1;
      int var12 = var9;

      do {
         var11++;
         var12++;
      } while ((var12 = var6.indexOf(8, var12)) > -1);

      int var13;
      Class[] var14 = new Class[var13 = var11 - 1];
      Class var15 = null;
      var12 = var9 + 1;

      for (int var16 = 0; var16 < var11; var16++) {
         int var17 = var6.indexOf(8, var12);
         var15 = b(Long.parseLong(var6.substring(var12, var17), 36), 0L);
         if (var16 < var13) {
            var14[var16] = var15;
         }

         var12 = var17 + 1;
      }

      Class var23 = var8;

      while (true) {
         Method var26 = a(var23, var10, var15, var13, var14);
         if (var26 != null) {
            b[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(655313535838835L, 0L);
            break;
         }
      }

      var23 = var8;

      while (true) {
         Class[] var27;
         if ((var27 = var23.getInterfaces()) != null) {
            for (int var18 = 0; var18 < var27.length; var18++) {
               Method var19 = b(var27[var18], var10, var15, var13, var14);
               if (var19 != null) {
                  b[var4] = new SimpleImmutableEntry<>(var19, var8);
                  return var19;
               }
            }
         }

         if (var23.getName().equals("java.lang.Object")) {
            StringBuffer var28 = new StringBuffer();
            var28.append("NoSuchMethodException in ").append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
            int var29 = 0;

            while (var29 < var13) {
               var28.append(var14[var29].getName());
               if (++var29 < var13) {
                  var28.append(", ");
               }
            }

            var28.append(')');
            throw new RuntimeException(var28.toString());
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(655313535838835L, 0L);
         }
      }
   }

   private static native MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6);

   private static native Object a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4);

   private static native CallSite a(Lookup var0, String var1, MethodType var2);

   private static native void _859affc3d22a5ead25e45c4c1d876429();
}
