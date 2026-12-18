package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayDeque;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.function.BooleanSupplier;
import native.Loader;
import org.jspecify.annotations.Nullable;

public class g2 {
   private static ThreadLocal<Integer> L;
   private static ThreadLocal<ArrayDeque<Object>> Q;
   private static long a;
   private static Object[] b;
   private static String[] c;

   public static boolean M(Object var0, SI var1, boolean var2, BooleanSupplier var3) {
      long var4 = a ^ 113004531311447L;
      long var6 = var4 ^ 89420467029619L;
      Object var10001 = G1.J(var0);
      Object[] var10007 = new Object[]{null, null, null, null, var2, var3};
      var10007[3] = var6;
      var10007[2] = var1;
      var10007[1] = var10001;
      var10007[0] = var0;
      return a<"ª">(var10007, 3884614919782535070L, var4);
   }

   public static boolean l(SI var0, boolean var1, BooleanSupplier var2) {
      long var3 = a ^ 80743464644184L;
      long var5 = var3 ^ 139615232658300L;
      long var10001 = var3 ^ 71744250685111L;
      int var7 = (int)((var3 ^ 71744250685111L) >>> 48);
      int var8 = (int)((var3 ^ 71744250685111L) << 16 >>> 48);
      int var9 = (int)(var10001 << 32 >>> 32);
      char var10 = (char)var7;
      short var10002 = (short)var8;
      Object[] var10005 = new Object[]{null, null, var9};
      var10005[1] = Integer.valueOf(var10002);
      var10005[0] = Integer.valueOf(var10);
      var10001 = (long)a<"ª">(var10005, 8711923036060690036L, var3);
      Object[] var10007 = new Object[]{null, null, null, null, var1, var2};
      var10007[3] = var5;
      var10007[2] = var0;
      var10007[1] = var10001;
      var10007[0] = null;
      return a<"ª">(var10007, 8712146518354117265L, var3);
   }

   public static boolean s(SI var0) {
      long var1 = a ^ 68923452019220L;
      long var3 = var1 ^ 62595246236881L;
      long var10001 = var1 ^ 59926383385339L;
      int var5 = (int)((var1 ^ 59926383385339L) >>> 48);
      int var6 = (int)((var1 ^ 59926383385339L) << 16 >>> 48);
      int var7 = (int)(var10001 << 32 >>> 32);
      char var8 = (char)var5;
      short var10002 = (short)var6;
      Object[] var10005 = new Object[]{null, null, var7};
      var10005[1] = Integer.valueOf(var10002);
      var10005[0] = Integer.valueOf(var8);
      var10001 = (long)a<"ª">(var10005, -8887150078345061832L, var1);
      Object[] var10006 = new Object[]{null, null, null, null, var3};
      var10006[3] = false;
      var10006[2] = var0;
      var10006[1] = var10001;
      var10006[0] = null;
      return a<"ª">(var10006, -8887407729727849142L, var1);
   }

   public static void a(SI var0) {
      long var1 = a ^ 25516693882593L;

      try {
         a<"s">(new Jb(var0), -3432071162885617141L, var1);
      } finally {
         Q.get().pop();
      }
   }

   public static boolean X() {
      long var0 = a ^ 68108678023859L;
      String var2 = a<"ª">(2021609423161545200L, var0);

      try {
         int var10000 = L.get();
         if (var2 != null) {
            return (boolean)var10000;
         }

         if (var10000 > 0) {
            return true;
         }
      } catch (Pl var3) {
         throw a<"ª">(var3, 2021790776498970609L, var0);
      }

      return false;
   }

   private static boolean Y(Object @Nullable [] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 0
      // 001: dup
      // 002: bipush 1
      // 003: aaload
      // 004: astore 3
      // 005: dup
      // 006: bipush 0
      // 007: aaload
      // 008: astore 1
      // 009: dup
      // 00a: bipush 4
      // 00b: aaload
      // 00c: checkcast java/lang/Boolean
      // 00f: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 012: istore 7
      // 014: dup
      // 015: bipush 2
      // 016: aaload
      // 017: checkcast a/SI
      // 01a: astore 2
      // 01b: dup
      // 01c: bipush 3
      // 01d: aaload
      // 01e: checkcast java/lang/Long
      // 021: invokevirtual java/lang/Long.longValue ()J
      // 024: lstore 5
      // 026: dup
      // 027: bipush 5
      // 028: aaload
      // 029: checkcast java/util/function/BooleanSupplier
      // 02c: astore 4
      // 02e: pop
      // 02f: getstatic a/g2.a J
      // 032: lload 5
      // 034: lxor
      // 035: lstore 5
      // 037: lload 5
      // 039: dup2
      // 03a: ldc2_w 45697188016849
      // 03d: lxor
      // 03e: lstore 8
      // 040: dup2
      // 041: ldc2_w 27067964851546
      // 044: lxor
      // 045: lstore 10
      // 047: pop2
      // 048: ldc2_w 2675718866112637148
      // 04b: lload 5
      // 04d: invokedynamic ª (JJ)Ljava/lang/String; bsm=a/g2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 052: astore 12
      // 054: aload 1
      // 055: aload 3
      // 056: aload 2
      // 057: iload 7
      // 059: lload 10
      // 05b: bipush 5
      // 05c: anewarray 4
      // 05f: dup_x2
      // 060: dup_x2
      // 061: pop
      // 062: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 065: bipush 4
      // 066: swap
      // 067: aastore
      // 068: dup_x1
      // 069: swap
      // 06a: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 06d: bipush 3
      // 06e: swap
      // 06f: aastore
      // 070: dup_x1
      // 071: swap
      // 072: bipush 2
      // 073: swap
      // 074: aastore
      // 075: dup_x1
      // 076: swap
      // 077: bipush 1
      // 078: swap
      // 079: aastore
      // 07a: dup_x1
      // 07b: swap
      // 07c: bipush 0
      // 07d: swap
      // 07e: aastore
      // 07f: ldc2_w 2675900902715825345
      // 082: lload 5
      // 084: invokedynamic ª (Ljava/lang/Object;JJ)Z bsm=a/g2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 089: aload 12
      // 08b: ifnonnull 0cc
      // 08e: ifne 0ac
      // 091: goto 09f
      // 094: ldc2_w 2675970307905677021
      // 097: lload 5
      // 099: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/g2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09e: athrow
      // 09f: bipush 0
      // 0a0: ireturn
      // 0a1: ldc2_w 2675970307905677021
      // 0a4: lload 5
      // 0a6: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/g2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ab: athrow
      // 0ac: aload 4
      // 0ae: lload 8
      // 0b0: bipush 2
      // 0b1: anewarray 4
      // 0b4: dup_x2
      // 0b5: dup_x2
      // 0b6: pop
      // 0b7: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0ba: bipush 1
      // 0bb: swap
      // 0bc: aastore
      // 0bd: dup_x1
      // 0be: swap
      // 0bf: bipush 0
      // 0c0: swap
      // 0c1: aastore
      // 0c2: ldc2_w 2675225887350644804
      // 0c5: lload 5
      // 0c7: invokedynamic ª (Ljava/lang/Object;JJ)Z bsm=a/g2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cc: istore 13
      // 0ce: iload 13
      // 0d0: aload 12
      // 0d2: ifnonnull 108
      // 0d5: ifeq 106
      // 0d8: goto 0e6
      // 0db: ldc2_w 2675970307905677021
      // 0de: lload 5
      // 0e0: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/g2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e5: athrow
      // 0e6: new a/Jb
      // 0e9: dup
      // 0ea: aload 2
      // 0eb: invokespecial a/Jb.<init> (La/SI;)V
      // 0ee: ldc2_w 2675380742035718005
      // 0f1: lload 5
      // 0f3: invokedynamic s (Ljava/lang/Object;JJ)V bsm=a/g2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f8: goto 106
      // 0fb: ldc2_w 2675970307905677021
      // 0fe: lload 5
      // 100: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/g2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 105: athrow
      // 106: iload 13
      // 108: istore 14
      // 10a: getstatic a/g2.Q Ljava/lang/ThreadLocal;
      // 10d: invokevirtual java/lang/ThreadLocal.get ()Ljava/lang/Object;
      // 110: checkcast java/util/ArrayDeque
      // 113: invokevirtual java/util/ArrayDeque.pop ()Ljava/lang/Object;
      // 116: pop
      // 117: iload 14
      // 119: ireturn
      // 11a: astore 15
      // 11c: getstatic a/g2.Q Ljava/lang/ThreadLocal;
      // 11f: invokevirtual java/lang/ThreadLocal.get ()Ljava/lang/Object;
      // 122: checkcast java/util/ArrayDeque
      // 125: invokevirtual java/util/ArrayDeque.pop ()Ljava/lang/Object;
      // 128: pop
      // 129: aload 15
      // 12b: athrow
      // try (125 -> 138): 139 a/Pl
      // try (122 -> 126): 127 a/Pl
      // try (90 -> 98): 98 a/Pl
      // try (50 -> 91): 92 a/Pl
      // try (102 -> 145): 152 null
      // try (152 -> 153): 152 null
   }

   private static boolean c(Object @Nullable [] param0) {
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
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 4
      // 0c: dup
      // 0d: bipush 2
      // 0e: aaload
      // 0f: checkcast a/SI
      // 12: astore 1
      // 13: pop
      // 14: getstatic a/g2.a J
      // 17: lload 4
      // 19: lxor
      // 1a: lstore 4
      // 1c: ldc2_w 8557721055334972221
      // 1f: lload 4
      // 21: invokedynamic ª (JJ)Ljava/lang/String; bsm=a/g2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26: getstatic a/g2.Q Ljava/lang/ThreadLocal;
      // 29: invokevirtual java/lang/ThreadLocal.get ()Ljava/lang/Object;
      // 2c: checkcast java/util/ArrayDeque
      // 2f: astore 8
      // 31: astore 7
      // 33: aload 8
      // 35: aload 0
      // 36: bipush 1
      // 37: aaload
      // 38: invokevirtual java/util/ArrayDeque.push (Ljava/lang/Object;)V
      // 3b: bipush 0
      // 3c: istore 9
      // 3e: aload 1
      // 3f: ldc2_w 8557093997996005509
      // 42: lload 4
      // 44: invokedynamic ª (Ljava/lang/Object;JJ)Z bsm=a/g2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49: pop
      // 4a: new a/JL
      // 4d: dup
      // 4e: aload 0
      // 4f: bipush 0
      // 50: aaload
      // 51: aload 1
      // 52: aload 0
      // 53: bipush 3
      // 54: aaload
      // 55: checkcast java/lang/Boolean
      // 58: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 5b: invokespecial a/JL.<init> (Ljava/lang/Object;La/SI;Z)V
      // 5e: astore 10
      // 60: aload 10
      // 62: ldc2_w 8557799779489097678
      // 65: lload 4
      // 67: invokedynamic s (Ljava/lang/Object;JJ)V bsm=a/g2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6c: aload 10
      // 6e: ldc2_w 8556964244477810023
      // 71: lload 4
      // 73: invokedynamic s (Ljava/lang/Object;JJ)Z bsm=a/g2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 78: aload 7
      // 7a: ifnonnull 8f
      // 7d: ifne 92
      // 80: goto 8e
      // 83: ldc2_w 8557900343866733884
      // 86: lload 4
      // 88: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/g2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8d: athrow
      // 8e: bipush 1
      // 8f: goto 93
      // 92: bipush 0
      // 93: istore 9
      // 95: iload 9
      // 97: istore 11
      // 99: iload 9
      // 9b: aload 7
      // 9d: ifnonnull c7
      // a0: ifne c5
      // a3: goto b1
      // a6: ldc2_w 8557900343866733884
      // a9: lload 4
      // ab: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/g2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b0: athrow
      // b1: aload 8
      // b3: invokevirtual java/util/ArrayDeque.pop ()Ljava/lang/Object;
      // b6: pop
      // b7: goto c5
      // ba: ldc2_w 8557900343866733884
      // bd: lload 4
      // bf: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/g2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c4: athrow
      // c5: iload 11
      // c7: ireturn
      // c8: astore 12
      // ca: lconst_0
      // cb: lload 4
      // cd: lcmp
      // ce: ifgt dc
      // d1: iload 9
      // d3: ifne ea
      // d6: aload 8
      // d8: invokevirtual java/util/ArrayDeque.pop ()Ljava/lang/Object;
      // db: pop
      // dc: goto ea
      // df: ldc2_w 8557900343866733884
      // e2: lload 4
      // e4: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/g2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e9: athrow
      // ea: aload 12
      // ec: athrow
      // try (50 -> 61): 62 a/Pl
      // try (32 -> 72): 91 null
      // try (75 -> 84): 85 a/Pl
      // try (72 -> 76): 77 a/Pl
      // try (91 -> 96): 91 null
      // try (96 -> 101): 102 a/Pl
   }

   private static boolean N(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 0
      // 01: dup
      // 02: bipush 1
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 1
      // 0b: pop
      // 0c: getstatic a/g2.a J
      // 0f: lload 1
      // 10: lxor
      // 11: lstore 1
      // 12: ldc2_w -4519343652700844874
      // 15: lload 1
      // 16: invokedynamic ª (JJ)Ljava/lang/String; bsm=a/g2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: getstatic a/g2.L Ljava/lang/ThreadLocal;
      // 1e: invokevirtual java/lang/ThreadLocal.get ()Ljava/lang/Object;
      // 21: checkcast java/lang/Integer
      // 24: invokevirtual java/lang/Integer.intValue ()I
      // 27: istore 5
      // 29: astore 4
      // 2b: getstatic a/g2.L Ljava/lang/ThreadLocal;
      // 2e: iload 5
      // 30: bipush 1
      // 31: iadd
      // 32: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 35: invokevirtual java/lang/ThreadLocal.set (Ljava/lang/Object;)V
      // 38: aload 0
      // 39: bipush 0
      // 3a: aaload
      // 3b: checkcast java/util/function/BooleanSupplier
      // 3e: invokeinterface java/util/function/BooleanSupplier.getAsBoolean ()Z 1
      // 43: istore 6
      // 45: aload 4
      // 47: ifnonnull 62
      // 4a: iload 5
      // 4c: ifne 67
      // 4f: getstatic a/g2.L Ljava/lang/ThreadLocal;
      // 52: invokevirtual java/lang/ThreadLocal.remove ()V
      // 55: goto 62
      // 58: ldc2_w -4519093856786447689
      // 5b: lload 1
      // 5c: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/g2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 61: athrow
      // 62: aload 4
      // 64: ifnull 7f
      // 67: getstatic a/g2.L Ljava/lang/ThreadLocal;
      // 6a: iload 5
      // 6c: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 6f: invokevirtual java/lang/ThreadLocal.set (Ljava/lang/Object;)V
      // 72: goto 7f
      // 75: ldc2_w -4519093856786447689
      // 78: lload 1
      // 79: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/g2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7e: athrow
      // 7f: iload 6
      // 81: ireturn
      // 82: astore 7
      // 84: lload 1
      // 85: lconst_1
      // 86: lcmp
      // 87: iflt b4
      // 8a: aload 4
      // 8c: ifnonnull b4
      // 8f: iload 5
      // 91: ifne b9
      // 94: goto a1
      // 97: ldc2_w -4519093856786447689
      // 9a: lload 1
      // 9b: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/g2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a0: athrow
      // a1: getstatic a/g2.L Ljava/lang/ThreadLocal;
      // a4: invokevirtual java/lang/ThreadLocal.remove ()V
      // a7: goto b4
      // aa: ldc2_w -4519093856786447689
      // ad: lload 1
      // ae: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/g2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b3: athrow
      // b4: aload 4
      // b6: ifnull d1
      // b9: getstatic a/g2.L Ljava/lang/ThreadLocal;
      // bc: iload 5
      // be: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // c1: invokevirtual java/lang/ThreadLocal.set (Ljava/lang/Object;)V
      // c4: goto d1
      // c7: ldc2_w -4519093856786447689
      // ca: lload 1
      // cb: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/g2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d0: athrow
      // d1: aload 7
      // d3: athrow
      // try (27 -> 35): 57 null
      // try (35 -> 39): 40 a/Pl
      // try (44 -> 50): 51 a/Pl
      // try (62 -> 66): 67 a/Pl
      // try (64 -> 73): 74 a/Pl
      // try (78 -> 84): 85 a/Pl
   }

   private static Object g(Object[] var0) {
      int var1 = (Integer)var0[2];
      int var2 = (Integer)var0[0];
      int var3 = (Integer)var0[1];
      long var4 = ((long)var2 << 48 | (long)var3 << 48 >>> 16 | (long)var1 << 32 >>> 32) ^ a;
      String var10000 = a<"ª">(-8581275271611628265L, var4);
      Object var7 = a<"ª">(-8581007930827441466L, var4).b();
      String var6 = var10000;

      try {
         if (var6 != null) {
            return var7;
         }

         if (var7 != null) {
            return var7;
         }
      } catch (Pl var8) {
         throw a<"ª">(var8, -8581103951217210602L, var4);
      }

      return G1.J(null);
   }

   static {
      Loader.initClass(g2.class);
      _41e6038595b7fcfd22e0f63c18985bb0();
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (c[var4] != null) {
         return var4;
      }

      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 34;
         case 1 -> 37;
         case 2 -> 62;
         case 3 -> 2;
         case 4 -> 35;
         case 5 -> 45;
         case 6 -> 22;
         case 7 -> 26;
         case 8 -> 25;
         case 9 -> 6;
         case 10 -> 9;
         case 11 -> 46;
         case 12 -> 4;
         case 13 -> 63;
         case 14 -> 52;
         case 15 -> 21;
         case 16 -> 42;
         case 17 -> 14;
         case 18 -> 43;
         case 19 -> 55;
         case 20 -> 18;
         case 21 -> 15;
         case 22 -> 20;
         case 23 -> 54;
         case 24 -> 53;
         case 25 -> 44;
         case 26 -> 16;
         case 27 -> 30;
         case 28 -> 5;
         case 29 -> 40;
         case 30 -> 12;
         case 31 -> 19;
         case 32 -> 47;
         case 33 -> 24;
         case 34 -> 61;
         case 35 -> 36;
         case 36 -> 31;
         case 37 -> 10;
         case 38 -> 0;
         case 39 -> 27;
         case 40 -> 50;
         case 41 -> 13;
         case 42 -> 59;
         case 43 -> 33;
         case 44 -> 56;
         case 45 -> 49;
         case 46 -> 39;
         case 47 -> 41;
         case 48 -> 38;
         case 49 -> 23;
         case 50 -> 28;
         case 51 -> 58;
         case 52 -> 29;
         case 53 -> 7;
         case 54 -> 57;
         case 55 -> 60;
         case 56 -> 32;
         case 57 -> 51;
         case 58 -> 11;
         case 59 -> 48;
         case 60 -> 3;
         case 61 -> 17;
         case 62 -> 1;
         default -> 8;
      };
      int[] var7 = new int[6];

      for (int var8 = 0; var8 < 6; var8++) {
         int var9 = 7 * (5 - var8);
         int var10 = (int)(var0 >>> var9 & 127L);
         var10 -= var6;
         if (var10 < 0) {
            var10 += 128;
         }

         var7[var8] = var10;
      }

      char[] var13 = ((String)var5).toCharArray();

      for (int var14 = 0; var14 < var13.length; var14++) {
         int var16 = var7[var14 % var7.length];
         if (var16 == 0) {
            break;
         }

         var13[var14] = (char)(var13[var14] ^ var16);
      }

      c[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      b[0] = "\u007fooT";
      b[1] = "\u0018f\bv]1mF\u0003yL~\fH\brH$x";
      b[2] = " o}B3\u0000+`l\rR\u000e khW";
      b[3] = "G4\u0004u\u000b\u007f2\u0014\u000fz\u001a0S\u001a\u0004q\u001ej'";
      b[4] = boolean.class;
      c[4] = "java/lang/Boolean";
      b[5] = "D|n5";
      b[6] = void.class;
      c[6] = "java/lang/Void";
      b[7] = "\u0010\u000fcL\u001a\u001ee/hC\u000bQ\u0004!cH\u000f\u000bp";
      b[8] = "\r\u000e{(";
      b[9] = "x3yJX5s<h\u0005%-`;aL";
      b[10] = "\u0000=\u001e]";
      b[11] = "`\u000b@X";
      b[12] = "0ts\u001c";
      b[13] = "\b@\u0002V";
      b[14] = "^\f\u001a\u001c";
      b[15] = "\u0015]6W";
      b[16] = "\u000eV\u00063\u0000\u001b{v\r<\u0011T\u001ax\u00067\u0015\u000en";
      b[17] = "IJ:#M:\u000e\u0003n\u001f0\\\u001c\u001d=/\u000beI\u0016*#vf\u0006H;x\u001fe\u0010\u00014\u001f";
      b[18] = "\u0002-dVq.Ed0j\u001bHWzcZ7q\u0002qtVJrM/e\r#q[fjj";
      b[19] = "e|_\u0012Y62tL\u001b!\u0014^2URF#:wEMDN";
      b[20] = "5V4AmA.\u001f!\u001cSJ\\\u000e)B?E2\r&P>(";
      b[21] = "l\u0003\u0012\u001c+\u00163[\u0014\u001a\u0017\r\\\u0000[X}\u00155\u0003M\u0011rr";
      b[22] = "C-:u\u0000c\u0004dnIT\u0005\u0016z=yF<Cq*u;?Fs<)DlBz)I";
      b[23] = "$&v;\nYs%p%4Z\u0014z!!\tE%%'1\b(.;' SA--n/4";
      b[24] = "F}-W,\u001b\u0002',W\u001d\u001dx~*Lm\u0007C;'\u0011qz";
      b[25] = "ck@t0\u0001<3Fr\f?Sn\u0002rk\b7+\u0012mie";
      b[26] = "\"-8\u0005wXedl9'>wz?\t1\u0007\"q(\u0005L\u0004m/9^%\u0007{f69";
      b[27] = "u+J=R=2b\u001e\u0001\u0000[u,Cj\u0002k*nO<idtpJjY;6|\u001c\u0001";
   }

   private static native Class b(long var0, long var2);

   private static Field a(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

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
            var12 = b(210674430190357L, 0L);
         }
      }
   }

   private static Method a(Class var0, String var1, Class var2, int var3, Class[] var4) {
      label33:
      for (Method var8 : var0.getDeclaredMethods()) {
         if (var8.getName().equals(var1) && var8.getReturnType() == var2) {
            Class[] var9 = var8.getParameterTypes();
            if (var9.length == var3) {
               for (int var10 = 0; var10 < var3; var10++) {
                  if (var9[var10] != var4[var10]) {
                     continue label33;
                  }
               }

               return var8;
            }
         }
      }

      return null;
   }

   private static native Method b(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method d(long var0, long var2);

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'p' && var8 != 227 && var8 != 'h' && var8 != 217) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 's') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 170) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'p') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 227) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'h') {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments(var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append(" : ")
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : " null "))
            .append(" : ")
            .append(var15.toString());
         throw new RuntimeException(var13.toString());
      }
   }

   private static Object a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = a(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/g2" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static native void _41e6038595b7fcfd22e0f63c18985bb0();

   public static Object w() {
      Object var0 = Q.get().peekFirst();
      if (var0 != null) {
         return var0;
      }

      var0 = QO.a();
      return var0 instanceof hu ? OfflineCombatState.class : null;
   }
}
