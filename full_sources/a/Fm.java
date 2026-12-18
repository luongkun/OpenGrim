package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.AbstractMap.SimpleImmutableEntry;

public class Fm {
   private static final ThreadLocal<KW> A = new ThreadLocal<>();
   private static final ThreadLocal<Boolean> J = new ThreadLocal<>();
   private static final long a = odd.fD(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[7];
   private static final String[] c = new String[7];

   public static void F(Runnable var0) {
      long var1 = a ^ 70700136493527L;
      long var3 = var1 ^ 60899199490030L;
      Object[] var10004 = new Object[]{null, null, false};
      var10004[1] = var3;
      var10004[0] = var0;
      J(var10004);
   }

   public static void u(Runnable var0) {
      long var1 = a ^ 30018794436161L;
      long var3 = var1 ^ 119173803298936L;
      Object[] var10004 = new Object[]{null, null, true};
      var10004[1] = var3;
      var10004[0] = var0;
      J(var10004);
   }

   static void V(Object[] var0) {
      AY var1 = (AY)var0[1];
      long var2 = (Long)var0[0];
      var2 = a ^ var2;
      long var4 = var2 ^ 32718079992756L;
      KW var6 = A.get();

      try {
         if (var6 != null) {
            var6.U.add(var1);
            return;
         }
      } catch (Pl var7) {
         throw a<"ª">(var7, 3184102341249519388L, var2);
      }

      Object[] var10004 = new Object[]{null, var1, Boolean.TRUE.equals(J.get())};
      var10004[0] = var4;
      o(var10004);
   }

   private static void J(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 0
      // 001: dup
      // 002: bipush 2
      // 003: aaload
      // 004: checkcast java/lang/Boolean
      // 007: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 00a: istore 2
      // 00b: dup
      // 00c: bipush 1
      // 00d: aaload
      // 00e: checkcast java/lang/Long
      // 011: invokevirtual java/lang/Long.longValue ()J
      // 014: lstore 3
      // 015: pop
      // 016: getstatic a/Fm.a J
      // 019: lload 3
      // 01a: lxor
      // 01b: lstore 3
      // 01c: lload 3
      // 01d: dup2
      // 01e: ldc2_w 32817530694076
      // 021: lxor
      // 022: lstore 5
      // 024: pop2
      // 025: ldc2_w 7365880977762501492
      // 028: lload 3
      // 029: invokedynamic ª (JJ)[Ljava/lang/String; bsm=a/Fm.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02e: astore 7
      // 030: aload 7
      // 032: getstatic a/Fm.A Ljava/lang/ThreadLocal;
      // 035: invokevirtual java/lang/ThreadLocal.get ()Ljava/lang/Object;
      // 038: checkcast a/KW
      // 03b: astore 8
      // 03d: ifnonnull 0a0
      // 040: aload 8
      // 042: lload 3
      // 043: lconst_1
      // 044: lcmp
      // 045: iflt 092
      // 048: ifnonnull 069
      // 04b: goto 058
      // 04e: ldc2_w 7365694557274604820
      // 051: lload 3
      // 052: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fm.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 057: athrow
      // 058: new a/KW
      // 05b: dup
      // 05c: invokespecial a/KW.<init> ()V
      // 05f: astore 8
      // 061: getstatic a/Fm.A Ljava/lang/ThreadLocal;
      // 064: aload 8
      // 066: invokevirtual java/lang/ThreadLocal.set (Ljava/lang/Object;)V
      // 069: aload 8
      // 06b: dup
      // 06c: getfield a/KW.R Z
      // 06f: iload 2
      // 070: ior
      // 071: putfield a/KW.R Z
      // 074: aload 8
      // 076: dup
      // 077: getfield a/KW.T I
      // 07a: bipush 1
      // 07b: lload 3
      // 07c: lconst_0
      // 07d: lcmp
      // 07e: iflt 09c
      // 081: iadd
      // 082: putfield a/KW.T I
      // 085: aload 0
      // 086: bipush 0
      // 087: aaload
      // 088: checkcast java/lang/Runnable
      // 08b: invokeinterface java/lang/Runnable.run ()V 1
      // 090: aload 8
      // 092: aload 7
      // 094: ifnonnull 0bd
      // 097: dup
      // 098: getfield a/KW.T I
      // 09b: bipush 1
      // 09c: isub
      // 09d: putfield a/KW.T I
      // 0a0: aload 8
      // 0a2: lconst_1
      // 0a3: lload 3
      // 0a4: lcmp
      // 0a5: ifge 0b0
      // 0a8: getfield a/KW.T I
      // 0ab: ifne 1cf
      // 0ae: aload 8
      // 0b0: goto 0bd
      // 0b3: ldc2_w 7365694557274604820
      // 0b6: lload 3
      // 0b7: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fm.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bc: athrow
      // 0bd: getfield a/KW.U Ljava/util/Set;
      // 0c0: invokestatic java/util/List.copyOf (Ljava/util/Collection;)Ljava/util/List;
      // 0c3: astore 9
      // 0c5: getstatic a/Fm.A Ljava/lang/ThreadLocal;
      // 0c8: invokevirtual java/lang/ThreadLocal.remove ()V
      // 0cb: aload 9
      // 0cd: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 0d2: astore 10
      // 0d4: aload 10
      // 0d6: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 0db: ifeq 135
      // 0de: aload 10
      // 0e0: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 0e5: checkcast a/AY
      // 0e8: astore 11
      // 0ea: ldc2_w 101885392018960860
      // 0ed: lload 3
      // 0ee: lcmp
      // 0ef: ifle 11d
      // 0f2: aload 7
      // 0f4: ifnonnull 1cf
      // 0f7: lload 5
      // 0f9: aload 11
      // 0fb: aload 8
      // 0fd: getfield a/KW.R Z
      // 100: bipush 3
      // 101: anewarray 4
      // 104: dup_x1
      // 105: swap
      // 106: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 109: bipush 2
      // 10a: swap
      // 10b: aastore
      // 10c: dup_x1
      // 10d: swap
      // 10e: bipush 1
      // 10f: swap
      // 110: aastore
      // 111: dup_x2
      // 112: dup_x2
      // 113: pop
      // 114: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 117: bipush 0
      // 118: swap
      // 119: aastore
      // 11a: invokestatic a/Fm.o ([Ljava/lang/Object;)V
      // 11d: aload 7
      // 11f: ifnull 0d4
      // 122: lload 3
      // 123: lconst_1
      // 124: lcmp
      // 125: ifle 0f2
      // 128: goto 135
      // 12b: ldc2_w 7365694557274604820
      // 12e: lload 3
      // 12f: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fm.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 134: athrow
      // 135: goto 1cf
      // 138: astore 12
      // 13a: lconst_0
      // 13b: lload 3
      // 13c: lcmp
      // 13d: ifgt 150
      // 140: aload 8
      // 142: aload 7
      // 144: ifnonnull 174
      // 147: dup
      // 148: getfield a/KW.T I
      // 14b: bipush 1
      // 14c: isub
      // 14d: putfield a/KW.T I
      // 150: aload 8
      // 152: getfield a/KW.T I
      // 155: ifne 1cc
      // 158: goto 165
      // 15b: ldc2_w 7365694557274604820
      // 15e: lload 3
      // 15f: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fm.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 164: athrow
      // 165: aload 8
      // 167: goto 174
      // 16a: ldc2_w 7365694557274604820
      // 16d: lload 3
      // 16e: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fm.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 173: athrow
      // 174: getfield a/KW.U Ljava/util/Set;
      // 177: invokestatic java/util/List.copyOf (Ljava/util/Collection;)Ljava/util/List;
      // 17a: astore 13
      // 17c: getstatic a/Fm.A Ljava/lang/ThreadLocal;
      // 17f: invokevirtual java/lang/ThreadLocal.remove ()V
      // 182: aload 13
      // 184: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 189: astore 14
      // 18b: aload 14
      // 18d: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 192: ifeq 1cc
      // 195: aload 14
      // 197: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 19c: checkcast a/AY
      // 19f: astore 15
      // 1a1: aload 7
      // 1a3: lload 5
      // 1a5: aload 15
      // 1a7: aload 8
      // 1a9: getfield a/KW.R Z
      // 1ac: bipush 3
      // 1ad: anewarray 4
      // 1b0: dup_x1
      // 1b1: swap
      // 1b2: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 1b5: bipush 2
      // 1b6: swap
      // 1b7: aastore
      // 1b8: dup_x1
      // 1b9: swap
      // 1ba: bipush 1
      // 1bb: swap
      // 1bc: aastore
      // 1bd: dup_x2
      // 1be: dup_x2
      // 1bf: pop
      // 1c0: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1c3: bipush 0
      // 1c4: swap
      // 1c5: aastore
      // 1c6: invokestatic a/Fm.o ([Ljava/lang/Object;)V
      // 1c9: ifnull 18b
      // 1cc: aload 12
      // 1ce: athrow
      // 1cf: return
      // try (33 -> 40): 41 a/Pl
      // try (68 -> 73): 152 null
      // try (113 -> 142): 147 a/Pl
      // try (81 -> 89): 90 a/Pl
      // try (152 -> 157): 152 null
      // try (157 -> 168): 169 a/Pl
      // try (160 -> 174): 175 a/Pl
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static void o(Object[] var0) {
      AY var2 = (AY)var0[1];
      boolean var1 = (Boolean)var0[2];
      long var3 = (Long)var0[0];
      var3 = a ^ var3;
      long var5 = var3 ^ 12973378832131L;
      Boolean var7 = J.get();

      try {
         if (var1) {
            J.set(true);
         }
      } catch (Pl var15) {
         throw a<"ª">(var15, -6727724413536616050L, var3);
      }

      boolean var12 = false /* VF: Semaphore variable */;

      try {
         var12 = true;
         Object[] var10004 = new Object[]{null, var5};
         var10004[0] = var1;
         var2.M(var10004);
         if (var3 >= 3814337882842431343L) {
            var12 = false;
            return;
         }

         var12 = false;
      } finally {
         if (var12) {
            label62:
            if (0L < var3) {
               try {
                  if (var7 == null) {
                     J.remove();
                     break label62;
                  }
               } catch (Pl var13) {
                  throw a<"ª">(var13, -6727724413536616050L, var3);
               }

               J.set(var7);
            }
         }
      }

      if (var7 == null) {
         J.remove();
         if (-674146251164497297L <= var3) {
            return;
         }
      }

      J.set(var7);
   }

   static {
      a();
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
         case 0 -> 19;
         case 1 -> 3;
         case 2 -> 2;
         case 3 -> 12;
         case 4 -> 10;
         case 5 -> 6;
         case 6 -> 52;
         case 7 -> 55;
         case 8 -> 22;
         case 9 -> 37;
         case 10 -> 36;
         case 11 -> 15;
         case 12 -> 14;
         case 13 -> 20;
         case 14 -> 18;
         case 15 -> 60;
         case 16 -> 40;
         case 17 -> 35;
         case 18 -> 26;
         case 19 -> 33;
         case 20 -> 39;
         case 21 -> 53;
         case 22 -> 1;
         case 23 -> 16;
         case 24 -> 58;
         case 25 -> 41;
         case 26 -> 21;
         case 27 -> 49;
         case 28 -> 4;
         case 29 -> 17;
         case 30 -> 11;
         case 31 -> 47;
         case 32 -> 54;
         case 33 -> 44;
         case 34 -> 50;
         case 35 -> 25;
         case 36 -> 51;
         case 37 -> 56;
         case 38 -> 34;
         case 39 -> 57;
         case 40 -> 29;
         case 41 -> 5;
         case 42 -> 48;
         case 43 -> 38;
         case 44 -> 8;
         case 45 -> 30;
         case 46 -> 28;
         case 47 -> 63;
         case 48 -> 9;
         case 49 -> 59;
         case 50 -> 62;
         case 51 -> 23;
         case 52 -> 43;
         case 53 -> 27;
         case 54 -> 31;
         case 55 -> 32;
         case 56 -> 0;
         case 57 -> 61;
         case 58 -> 46;
         case 59 -> 45;
         case 60 -> 7;
         case 61 -> 13;
         case 62 -> 24;
         default -> 42;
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
      b[0] = "_73k";
      b[1] = "\u0018/T\t";
      b[2] = "+\u0004wz";
      b[3] = "f\b\u0002J\u0010^\u0013(\tE\u0001\u0011n0\u001aB\bX\u0006";
      b[4] = "$\u0004}+\u001e\u0001/\u000bld\u007f\u000f$\u0000h>";
      b[5] = "\\j\u001cQd}Ul\to\u007f\r\t;\u0005Wq}Af\u001eT\u00164\u0001aV\bf|\\zUo";
      b[6] = "\u0013'P\u001dorGv]\u0010\u0012n*qET|nX*U\\,\u0015";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, Fm.class.getClassLoader());
            b[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field a(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field b(Class var0, String var1, Class var2) {
      Field var3 = a(var0, var1, var2);
      if (var3 != null) {
         return var3;
      }

      Class[] var4 = var0.getInterfaces();
      if (var4 != null) {
         for (int var5 = 0; var5 < var4.length; var5++) {
            var3 = b(var4[var5], var1, var2);
            if (var3 != null) {
               return var3;
            }
         }
      }

      return null;
   }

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
            var12 = b(297791875554937L, 0L);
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

   private static Method b(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = a(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      }

      Class[] var6 = var0.getInterfaces();
      if (var6 != null) {
         for (int var7 = 0; var7 < var6.length; var7++) {
            var5 = b(var6[var7], var1, var2, var3, var4);
            if (var5 != null) {
               return var5;
            }
         }
      }

      return null;
   }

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
            var23 = b(297791875554937L, 0L);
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
            var23 = b(297791875554937L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'L' && var8 != 235 && var8 != 227 && var8 != 202) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 204) {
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
            if (var8 == 'L') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 235) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 227) {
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
         throw new RuntimeException("a/Fm" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
