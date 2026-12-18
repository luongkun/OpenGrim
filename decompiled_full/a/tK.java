package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;
import java.util.AbstractMap.SimpleImmutableEntry;

public class tK {
   private static final c5[] A = c5.values();
   private static final long a = odd.qp(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[11];
   private static final String[] c = new String[11];

   public static K4 r(_0 param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/tK.a J
      // 003: ldc2_w 41516142152216
      // 006: lxor
      // 007: lstore 1
      // 008: ldc2_w -9160803122328551994
      // 00b: lload 1
      // 00c: invokedynamic ¥ (JJ)Z bsm=a/tK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: aload 0
      // 012: invokestatic a/GH.K (La/_0;)La/GH;
      // 015: astore 4
      // 017: istore 3
      // 018: aload 0
      // 019: invokevirtual a/_0.r ()I
      // 01c: bipush 1
      // 01d: iadd
      // 01e: istore 5
      // 020: aload 4
      // 022: aload 0
      // 023: invokevirtual a/_0.y ()La/mz;
      // 026: invokevirtual a/GH.f (La/mz;)La/GH;
      // 029: aload 0
      // 02a: invokevirtual a/_0.n ()La/mz;
      // 02d: invokevirtual a/GH.f (La/mz;)La/GH;
      // 030: aload 0
      // 031: invokevirtual a/_0.r ()I
      // 034: i2d
      // 035: invokevirtual a/GH.r (D)La/GH;
      // 038: aload 0
      // 039: invokevirtual a/_0.y ()D
      // 03c: invokevirtual a/GH.r (D)La/GH;
      // 03f: aload 0
      // 040: invokevirtual a/_0.h ()D
      // 043: invokevirtual a/GH.r (D)La/GH;
      // 046: aload 0
      // 047: invokevirtual a/_0.D ()D
      // 04a: invokevirtual a/GH.r (D)La/GH;
      // 04d: aload 0
      // 04e: invokevirtual a/_0.Z ()D
      // 051: invokevirtual a/GH.r (D)La/GH;
      // 054: aload 0
      // 055: invokevirtual a/_0.c ()Z
      // 058: invokevirtual a/GH.N (Z)La/GH;
      // 05b: aload 0
      // 05c: invokevirtual a/_0.v ()La/Ls;
      // 05f: invokevirtual a/Ls.ordinal ()I
      // 062: i2d
      // 063: invokevirtual a/GH.r (D)La/GH;
      // 066: aload 0
      // 067: invokevirtual a/_0.x ()D
      // 06a: invokevirtual a/GH.r (D)La/GH;
      // 06d: aload 0
      // 06e: invokevirtual a/_0.q ()La/Ov;
      // 071: invokevirtual a/GH.F (La/Ov;)La/GH;
      // 074: aload 0
      // 075: invokevirtual a/_0.A ()I
      // 078: i2d
      // 079: invokevirtual a/GH.r (D)La/GH;
      // 07c: aload 0
      // 07d: invokevirtual a/_0.P ()Z
      // 080: invokevirtual a/GH.N (Z)La/GH;
      // 083: aload 0
      // 084: invokevirtual a/_0.i ()Z
      // 087: invokevirtual a/GH.N (Z)La/GH;
      // 08a: pop
      // 08b: aload 4
      // 08d: aload 4
      // 08f: invokevirtual a/GH.u ()I
      // 092: aload 4
      // 094: invokevirtual a/GH.K ()Ljava/lang/foreign/MemorySegment;
      // 097: aload 4
      // 099: iload 5
      // 09b: invokevirtual a/GH.I (I)Ljava/lang/foreign/MemorySegment;
      // 09e: iload 5
      // 0a0: invokestatic a/vI.L (ILjava/lang/foreign/MemorySegment;Ljava/lang/foreign/MemorySegment;I)I
      // 0a3: invokevirtual a/GH.I (I)I
      // 0a6: istore 6
      // 0a8: getstatic a/tK.A [La/c5;
      // 0ab: aload 4
      // 0ad: bipush 3
      // 0ae: invokevirtual a/GH.Q (I)D
      // 0b1: d2i
      // 0b2: aaload
      // 0b3: astore 7
      // 0b5: aload 7
      // 0b7: iload 3
      // 0b8: ifeq 0dd
      // 0bb: getstatic a/c5.A La/c5;
      // 0be: if_acmpeq 0e3
      // 0c1: goto 0ce
      // 0c4: ldc2_w -9160674207104874011
      // 0c7: lload 1
      // 0c8: invokedynamic ¥ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/tK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cd: athrow
      // 0ce: aload 7
      // 0d0: goto 0dd
      // 0d3: ldc2_w -9160674207104874011
      // 0d6: lload 1
      // 0d7: invokedynamic ¥ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/tK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dc: athrow
      // 0dd: getstatic a/c5.O La/c5;
      // 0e0: if_acmpne 0f1
      // 0e3: bipush 1
      // 0e4: goto 0f2
      // 0e7: ldc2_w -9160674207104874011
      // 0ea: lload 1
      // 0eb: invokedynamic ¥ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/tK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f0: athrow
      // 0f1: bipush 0
      // 0f2: istore 8
      // 0f4: new a/K4
      // 0f7: dup
      // 0f8: aload 4
      // 0fa: iload 6
      // 0fc: invokevirtual a/GH.w (I)Ljava/util/List;
      // 0ff: aload 4
      // 101: bipush 0
      // 102: invokevirtual a/GH.R (I)La/mz;
      // 105: iload 8
      // 107: ifeq 11c
      // 10a: aload 4
      // 10c: invokevirtual a/GH.V ()La/la;
      // 10f: goto 11d
      // 112: ldc2_w -9160674207104874011
      // 115: lload 1
      // 116: invokedynamic ¥ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/tK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11b: athrow
      // 11c: aconst_null
      // 11d: aload 7
      // 11f: invokespecial a/K4.<init> (Ljava/util/List;La/mz;La/la;La/c5;)V
      // 122: astore 9
      // 124: aload 4
      // 126: iload 3
      // 127: ifeq 13c
      // 12a: ifnull 13f
      // 12d: goto 13a
      // 130: ldc2_w -9160674207104874011
      // 133: lload 1
      // 134: invokedynamic ¥ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/tK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 139: athrow
      // 13a: aload 4
      // 13c: invokevirtual a/GH.close ()V
      // 13f: aload 9
      // 141: iload 3
      // 142: ifne 176
      // 145: ldc2_w -9160938763668050746
      // 148: lload 1
      // 149: invokedynamic ¥ (JJ)Z bsm=a/tK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14e: ifeq 16c
      // 151: goto 15e
      // 154: ldc2_w -9160674207104874011
      // 157: lload 1
      // 158: invokedynamic ¥ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/tK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15d: athrow
      // 15e: bipush 0
      // 15f: goto 16d
      // 162: ldc2_w -9160674207104874011
      // 165: lload 1
      // 166: invokedynamic ¥ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/tK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16b: athrow
      // 16c: bipush 1
      // 16d: ldc2_w -9160840381294567917
      // 170: lload 1
      // 171: invokedynamic ¥ (ZJJ)V bsm=a/tK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 176: areturn
      // 177: astore 5
      // 179: iload 3
      // 17a: ifeq 194
      // 17d: aload 4
      // 17f: ifnull 1a0
      // 182: goto 18f
      // 185: ldc2_w -9160674207104874011
      // 188: lload 1
      // 189: invokedynamic ¥ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/tK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18e: athrow
      // 18f: aload 4
      // 191: invokevirtual a/GH.close ()V
      // 194: goto 1a0
      // 197: astore 6
      // 199: aload 5
      // 19b: aload 6
      // 19d: invokevirtual java/lang/Throwable.addSuppressed (Ljava/lang/Throwable;)V
      // 1a0: aload 5
      // 1a2: athrow
      // try (109 -> 122): 122 java/lang/Throwable
      // try (99 -> 103): 103 java/lang/Throwable
      // try (86 -> 94): 95 java/lang/Throwable
      // try (83 -> 88): 89 java/lang/Throwable
      // try (11 -> 130): 164 java/lang/Throwable
      // try (165 -> 169): 170 java/lang/Throwable
      // try (144 -> 155): 155 java/lang/Throwable
      // try (141 -> 148): 149 java/lang/Throwable
      // try (130 -> 134): 135 java/lang/Throwable
      // try (174 -> 176): 177 java/lang/Throwable
   }

   public static mz U(_0 var0) {
      return r(var0).lQ();
   }

   public static List<mz> C(_0 var0) {
      return r(var0).Hj();
   }

   static {
      a();
   }

   private static Throwable a(Throwable var0) {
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
         case 0 -> 30;
         case 1 -> 5;
         case 2 -> 41;
         case 3 -> 53;
         case 4 -> 50;
         case 5 -> 7;
         case 6 -> 52;
         case 7 -> 51;
         case 8 -> 32;
         case 9 -> 62;
         case 10 -> 56;
         case 11 -> 48;
         case 12 -> 36;
         case 13 -> 4;
         case 14 -> 12;
         case 15 -> 23;
         case 16 -> 14;
         case 17 -> 35;
         case 18 -> 24;
         case 19 -> 57;
         case 20 -> 33;
         case 21 -> 49;
         case 22 -> 19;
         case 23 -> 43;
         case 24 -> 17;
         case 25 -> 46;
         case 26 -> 42;
         case 27 -> 1;
         case 28 -> 9;
         case 29 -> 38;
         case 30 -> 28;
         case 31 -> 13;
         case 32 -> 29;
         case 33 -> 10;
         case 34 -> 59;
         case 35 -> 16;
         case 36 -> 20;
         case 37 -> 3;
         case 38 -> 55;
         case 39 -> 44;
         case 40 -> 15;
         case 41 -> 21;
         case 42 -> 58;
         case 43 -> 0;
         case 44 -> 34;
         case 45 -> 40;
         case 46 -> 47;
         case 47 -> 27;
         case 48 -> 2;
         case 49 -> 61;
         case 50 -> 26;
         case 51 -> 8;
         case 52 -> 22;
         case 53 -> 6;
         case 54 -> 60;
         case 55 -> 54;
         case 56 -> 37;
         case 57 -> 63;
         case 58 -> 31;
         case 59 -> 25;
         case 60 -> 39;
         case 61 -> 18;
         case 62 -> 11;
         default -> 45;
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
      b[0] = "?KJ0";
      b[1] = boolean.class;
      c[1] = "java/lang/Boolean";
      b[2] = void.class;
      c[2] = "java/lang/Void";
      b[3] = "O<FO";
      b[4] = "12A%";
      b[5] = "ER\u0018]\u0016\rN]\t\u0012l\t]\\\u0019]Z\rJ";
      b[6] = "e1X\u0017\u000e\nn>IXo\u0004e5M\u0002";
      b[7] = "\u0007L_V$&^DQ&\u0013\u001c\u001aROOjx\u0019UP&";
      b[8] = "huU>o\u00191}[Ni#ukE'!GvlZN(E1h@-pCg39";
      b[9] = "\r4\u0019un\u0016P=\u0002kQ/7.\u0000q8AS-\u0007nQ";
      b[10] = "\u0000lA4\u0010U[(B)uE;o\\)\nIDlN?\f,\u0000,C1\u0010S\u0003>U7u";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, tK.class.getClassLoader());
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
            var12 = b(471127946006630L, 0L);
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
            var23 = b(471127946006630L, 0L);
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
            var23 = b(471127946006630L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'n' && var8 != 'x' && var8 != 192 && var8 != 'U') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 196) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 165) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'n') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'x') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 192) {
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
         throw new RuntimeException("a/tK" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
