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
import org.jspecify.annotations.Nullable;

class ft {
   private int[] w = new int[0];
   private CharSequence O = "";
   private @Nullable nY C;
   private static final long a = odd.GG(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[7];
   private static final String[] c = new String[7];

   nY I(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 1
      // 003: aaload
      // 004: checkcast [I
      // 007: astore 7
      // 009: dup
      // 00a: bipush 0
      // 00b: aaload
      // 00c: checkcast a/v4
      // 00f: astore 2
      // 010: dup
      // 011: bipush 3
      // 012: aaload
      // 013: checkcast a/CJl
      // 016: astore 3
      // 017: dup
      // 018: bipush 4
      // 019: aaload
      // 01a: checkcast java/lang/Long
      // 01d: invokevirtual java/lang/Long.longValue ()J
      // 020: lstore 5
      // 022: dup
      // 023: bipush 2
      // 024: aaload
      // 025: checkcast a/CJl
      // 028: astore 4
      // 02a: pop
      // 02b: getstatic a/ft.a J
      // 02e: lload 5
      // 030: lxor
      // 031: lstore 5
      // 033: ldc2_w -4277519916117812427
      // 036: lload 5
      // 038: invokedynamic ë (JJ)Ljava/lang/String; bsm=a/ft.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03d: astore 8
      // 03f: aload 0
      // 040: aload 8
      // 042: ifnonnull 079
      // 045: getfield a/ft.w [I
      // 048: aload 7
      // 04a: invokestatic java/util/Arrays.equals ([I[I)Z
      // 04d: ifne 083
      // 050: goto 05e
      // 053: ldc2_w -4277304419507190398
      // 056: lload 5
      // 058: invokedynamic ë (Ljava/lang/Object;JJ)La/Pl; bsm=a/ft.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05d: athrow
      // 05e: aload 0
      // 05f: aload 7
      // 061: invokevirtual [I.clone ()Ljava/lang/Object;
      // 064: checkcast [I
      // 067: putfield a/ft.w [I
      // 06a: aload 0
      // 06b: goto 079
      // 06e: ldc2_w -4277304419507190398
      // 071: lload 5
      // 073: invokedynamic ë (Ljava/lang/Object;JJ)La/Pl; bsm=a/ft.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 078: athrow
      // 079: aload 0
      // 07a: getfield a/ft.w [I
      // 07d: invokestatic a/N9.N ([I)La/N9;
      // 080: putfield a/ft.O Ljava/lang/CharSequence;
      // 083: aload 2
      // 084: invokevirtual a/v4.G ()La/fS;
      // 087: invokevirtual a/fS.Y ()Ljava/lang/String;
      // 08a: astore 9
      // 08c: aload 2
      // 08d: invokevirtual a/v4.E ()La/vL;
      // 090: getstatic a/vL.n La/vL;
      // 093: if_acmpne 0a5
      // 096: bipush 1
      // 097: goto 0a6
      // 09a: ldc2_w -4277304419507190398
      // 09d: lload 5
      // 09f: invokedynamic ë (Ljava/lang/Object;JJ)La/Pl; bsm=a/ft.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a4: athrow
      // 0a5: bipush 0
      // 0a6: istore 10
      // 0a8: aload 8
      // 0aa: aload 0
      // 0ab: getfield a/ft.C La/nY;
      // 0ae: astore 11
      // 0b0: ifnonnull 1f5
      // 0b3: aload 11
      // 0b5: lload 5
      // 0b7: lconst_1
      // 0b8: lcmp
      // 0b9: iflt 1e5
      // 0bc: ifnull 1d2
      // 0bf: goto 0cd
      // 0c2: ldc2_w -4277304419507190398
      // 0c5: lload 5
      // 0c7: invokedynamic ë (Ljava/lang/Object;JJ)La/Pl; bsm=a/ft.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cc: athrow
      // 0cd: aload 11
      // 0cf: aload 8
      // 0d1: ifnonnull 1f3
      // 0d4: goto 0e2
      // 0d7: ldc2_w -4277304419507190398
      // 0da: lload 5
      // 0dc: invokedynamic ë (Ljava/lang/Object;JJ)La/Pl; bsm=a/ft.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e1: athrow
      // 0e2: invokevirtual a/nY.D5 ()La/v4;
      // 0e5: aload 2
      // 0e6: if_acmpne 1d2
      // 0e9: goto 0f7
      // 0ec: ldc2_w -4277304419507190398
      // 0ef: lload 5
      // 0f1: invokedynamic ë (Ljava/lang/Object;JJ)La/Pl; bsm=a/ft.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f6: athrow
      // 0f7: aload 11
      // 0f9: aload 8
      // 0fb: ifnonnull 1f3
      // 0fe: goto 10c
      // 101: ldc2_w -4277304419507190398
      // 104: lload 5
      // 106: invokedynamic ë (Ljava/lang/Object;JJ)La/Pl; bsm=a/ft.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10b: athrow
      // 10c: invokevirtual a/nY.f3 ()Ljava/lang/String;
      // 10f: aload 9
      // 111: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 114: ifeq 1d2
      // 117: goto 125
      // 11a: ldc2_w -4277304419507190398
      // 11d: lload 5
      // 11f: invokedynamic ë (Ljava/lang/Object;JJ)La/Pl; bsm=a/ft.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 124: athrow
      // 125: aload 11
      // 127: aload 8
      // 129: ifnonnull 1f3
      // 12c: goto 13a
      // 12f: ldc2_w -4277304419507190398
      // 132: lload 5
      // 134: invokedynamic ë (Ljava/lang/Object;JJ)La/Pl; bsm=a/ft.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 139: athrow
      // 13a: invokevirtual a/nY.yj ()Ljava/lang/CharSequence;
      // 13d: aload 0
      // 13e: getfield a/ft.O Ljava/lang/CharSequence;
      // 141: if_acmpne 1d2
      // 144: goto 152
      // 147: ldc2_w -4277304419507190398
      // 14a: lload 5
      // 14c: invokedynamic ë (Ljava/lang/Object;JJ)La/Pl; bsm=a/ft.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 151: athrow
      // 152: aload 11
      // 154: aload 8
      // 156: ifnonnull 1f3
      // 159: goto 167
      // 15c: ldc2_w -4277304419507190398
      // 15f: lload 5
      // 161: invokedynamic ë (Ljava/lang/Object;JJ)La/Pl; bsm=a/ft.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 166: athrow
      // 167: invokevirtual a/nY.SM ()Z
      // 16a: iload 10
      // 16c: if_icmpne 1d2
      // 16f: goto 17d
      // 172: ldc2_w -4277304419507190398
      // 175: lload 5
      // 177: invokedynamic ë (Ljava/lang/Object;JJ)La/Pl; bsm=a/ft.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17c: athrow
      // 17d: aload 11
      // 17f: aload 8
      // 181: ifnonnull 1f3
      // 184: goto 192
      // 187: ldc2_w -4277304419507190398
      // 18a: lload 5
      // 18c: invokedynamic ë (Ljava/lang/Object;JJ)La/Pl; bsm=a/ft.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 191: athrow
      // 192: invokevirtual a/nY.xh ()La/CJl;
      // 195: aload 4
      // 197: if_acmpne 1d2
      // 19a: goto 1a8
      // 19d: ldc2_w -4277304419507190398
      // 1a0: lload 5
      // 1a2: invokedynamic ë (Ljava/lang/Object;JJ)La/Pl; bsm=a/ft.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a7: athrow
      // 1a8: aload 11
      // 1aa: aload 8
      // 1ac: ifnonnull 1fd
      // 1af: goto 1bd
      // 1b2: ldc2_w -4277304419507190398
      // 1b5: lload 5
      // 1b7: invokedynamic ë (Ljava/lang/Object;JJ)La/Pl; bsm=a/ft.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bc: athrow
      // 1bd: invokevirtual a/nY.xB ()La/CJl;
      // 1c0: aload 3
      // 1c1: if_acmpeq 1fb
      // 1c4: goto 1d2
      // 1c7: ldc2_w -4277304419507190398
      // 1ca: lload 5
      // 1cc: invokedynamic ë (Ljava/lang/Object;JJ)La/Pl; bsm=a/ft.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d1: athrow
      // 1d2: new a/nY
      // 1d5: dup
      // 1d6: aload 2
      // 1d7: aload 9
      // 1d9: aload 0
      // 1da: getfield a/ft.O Ljava/lang/CharSequence;
      // 1dd: iload 10
      // 1df: aload 4
      // 1e1: aload 3
      // 1e2: invokespecial a/nY.<init> (La/v4;Ljava/lang/String;Ljava/lang/CharSequence;ZLa/CJl;La/CJl;)V
      // 1e5: goto 1f3
      // 1e8: ldc2_w -4277304419507190398
      // 1eb: lload 5
      // 1ed: invokedynamic ë (Ljava/lang/Object;JJ)La/Pl; bsm=a/ft.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f2: athrow
      // 1f3: astore 11
      // 1f5: aload 0
      // 1f6: aload 11
      // 1f8: putfield a/ft.C La/nY;
      // 1fb: aload 11
      // 1fd: areturn
      // try (36 -> 43): 44 a/Pl
      // try (39 -> 54): 55 a/Pl
      // try (67 -> 73): 73 a/Pl
      // try (83 -> 90): 91 a/Pl
      // try (84 -> 98): 99 a/Pl
      // try (95 -> 106): 107 a/Pl
      // try (103 -> 114): 115 a/Pl
      // try (111 -> 123): 124 a/Pl
      // try (119 -> 131): 132 a/Pl
      // try (128 -> 140): 141 a/Pl
      // try (136 -> 148): 149 a/Pl
      // try (145 -> 156): 157 a/Pl
      // try (153 -> 164): 165 a/Pl
      // try (161 -> 172): 173 a/Pl
      // try (169 -> 180): 181 a/Pl
      // try (177 -> 188): 189 a/Pl
      // try (185 -> 203): 204 a/Pl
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
         case 0 -> 1;
         case 1 -> 34;
         case 2 -> 42;
         case 3 -> 53;
         case 4 -> 2;
         case 5 -> 31;
         case 6 -> 21;
         case 7 -> 43;
         case 8 -> 33;
         case 9 -> 23;
         case 10 -> 52;
         case 11 -> 29;
         case 12 -> 62;
         case 13 -> 49;
         case 14 -> 57;
         case 15 -> 17;
         case 16 -> 37;
         case 17 -> 25;
         case 18 -> 58;
         case 19 -> 46;
         case 20 -> 48;
         case 21 -> 0;
         case 22 -> 15;
         case 23 -> 14;
         case 24 -> 16;
         case 25 -> 55;
         case 26 -> 61;
         case 27 -> 20;
         case 28 -> 36;
         case 29 -> 35;
         case 30 -> 40;
         case 31 -> 32;
         case 32 -> 44;
         case 33 -> 9;
         case 34 -> 13;
         case 35 -> 3;
         case 36 -> 19;
         case 37 -> 60;
         case 38 -> 26;
         case 39 -> 38;
         case 40 -> 6;
         case 41 -> 12;
         case 42 -> 24;
         case 43 -> 51;
         case 44 -> 5;
         case 45 -> 41;
         case 46 -> 54;
         case 47 -> 18;
         case 48 -> 59;
         case 49 -> 30;
         case 50 -> 47;
         case 51 -> 56;
         case 52 -> 11;
         case 53 -> 7;
         case 54 -> 8;
         case 55 -> 22;
         case 56 -> 28;
         case 57 -> 27;
         case 58 -> 45;
         case 59 -> 4;
         case 60 -> 63;
         case 61 -> 50;
         case 62 -> 39;
         default -> 10;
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
      b[0] = "D\u0005I(";
      b[1] = "\u0012de3";
      b[2] = "|aZ\u001e";
      b[3] = "uI\\\t\\u~FMF!mmAD\u000f";
      b[4] = "\u0007Ec\u0010)-\fJr_H#\u0007Av\u0005";
      b[5] = "n\u0017-@\u007f\u0005g\u001e7\u001d\u00127W@<\u0017y\u0002k\bo]\"z";
      b[6] = "\u0014X@\u0018\u0016a\t\u001f\u0005s\u0018\u001fJ_\u0007\u000b\u000e$\t\rC\u0003q&M_A\fJe\u001f\u001bIs";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, ft.class.getClassLoader());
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
            var12 = b(285264528049218L, 0L);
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
            var23 = b(285264528049218L, 0L);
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
            var23 = b(285264528049218L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'r' && var8 != 236 && var8 != 'S' && var8 != 243) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 186) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 235) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'r') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 236) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'S') {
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
         throw new RuntimeException("a/ft" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
