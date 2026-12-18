package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Objects;
import java.util.AbstractMap.SimpleImmutableEntry;

class lD extends Vb {
   final qT this$0;
   private static final long a = odd.AV(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[24];
   private static final String[] c = new String[24];

   private lD(qT var1) {
      Objects.requireNonNull(var1);
      this.this$0 = var1;
      super();
   }

   @Override
   protected boolean Z() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/lD.a J
      // 003: ldc2_w 35520442768694
      // 006: lxor
      // 007: lstore 1
      // 008: lload 1
      // 009: dup2
      // 00a: ldc2_w 47200816183118
      // 00d: lxor
      // 00e: lstore 3
      // 00f: pop2
      // 010: ldc2_w 4968123227140479711
      // 013: lload 1
      // 014: invokedynamic x (JJ)I bsm=a/lD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 019: istore 5
      // 01b: aload 0
      // 01c: iload 5
      // 01e: ifne 04b
      // 021: getfield a/lD.this$0 La/qT;
      // 024: ldc2_w 4968695926532595552
      // 027: lload 1
      // 028: invokedynamic i (Ljava/lang/Object;JJ)La/cJ; bsm=a/lD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02d: ifnonnull 067
      // 030: goto 03d
      // 033: ldc2_w 4968052176188950656
      // 036: lload 1
      // 037: invokedynamic x (Ljava/lang/Object;JJ)La/Pl; bsm=a/lD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03c: athrow
      // 03d: aload 0
      // 03e: goto 04b
      // 041: ldc2_w 4968052176188950656
      // 044: lload 1
      // 045: invokedynamic x (Ljava/lang/Object;JJ)La/Pl; bsm=a/lD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04a: athrow
      // 04b: getfield a/lD.this$0 La/qT;
      // 04e: lload 3
      // 04f: bipush 1
      // 050: anewarray 60
      // 053: dup_x2
      // 054: dup_x2
      // 055: pop
      // 056: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 059: bipush 0
      // 05a: swap
      // 05b: aastore
      // 05c: ldc2_w 4969043628133134857
      // 05f: lload 1
      // 060: invokedynamic i (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/lD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 065: bipush 0
      // 066: ireturn
      // 067: bipush 0
      // 068: istore 6
      // 06a: aload 0
      // 06b: getfield a/lD.this$0 La/qT;
      // 06e: ldc2_w 4968635373930619333
      // 071: lload 1
      // 072: invokedynamic G (Ljava/lang/Object;JJ)La/Le; bsm=a/lD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 077: astore 7
      // 079: aload 7
      // 07b: iload 5
      // 07d: ifne 105
      // 080: ifnull 0f8
      // 083: goto 090
      // 086: ldc2_w 4968052176188950656
      // 089: lload 1
      // 08a: invokedynamic x (Ljava/lang/Object;JJ)La/Pl; bsm=a/lD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08f: athrow
      // 090: aload 7
      // 092: ldc2_w 4968774028764393240
      // 095: lload 1
      // 096: invokedynamic i (Ljava/lang/Object;JJ)F bsm=a/lD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09b: fstore 8
      // 09d: fload 8
      // 09f: aload 0
      // 0a0: getfield a/lD.this$0 La/qT;
      // 0a3: ldc2_w 4969127628919833564
      // 0a6: lload 1
      // 0a7: invokedynamic G (Ljava/lang/Object;JJ)F bsm=a/lD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ac: fcmpl
      // 0ad: iload 5
      // 0af: ifne 0f6
      // 0b2: ifeq 0eb
      // 0b5: goto 0c2
      // 0b8: ldc2_w 4968052176188950656
      // 0bb: lload 1
      // 0bc: invokedynamic x (Ljava/lang/Object;JJ)La/Pl; bsm=a/lD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c1: athrow
      // 0c2: aload 0
      // 0c3: getfield a/lD.this$0 La/qT;
      // 0c6: fload 8
      // 0c8: ldc2_w 4969127628919833564
      // 0cb: lload 1
      // 0cc: invokedynamic Ì (Ljava/lang/Object;FJJ)V bsm=a/lD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d1: aload 0
      // 0d2: getfield a/lD.this$0 La/qT;
      // 0d5: ldc2_w 4968260767037917928
      // 0d8: lload 1
      // 0d9: invokedynamic x (Ljava/lang/Object;JJ)V bsm=a/lD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0de: goto 0eb
      // 0e1: ldc2_w 4968052176188950656
      // 0e4: lload 1
      // 0e5: invokedynamic x (Ljava/lang/Object;JJ)La/Pl; bsm=a/lD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ea: athrow
      // 0eb: aload 7
      // 0ed: ldc2_w 4968878733937517241
      // 0f0: lload 1
      // 0f1: invokedynamic i (Ljava/lang/Object;JJ)Z bsm=a/lD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f6: istore 6
      // 0f8: aload 0
      // 0f9: getfield a/lD.this$0 La/qT;
      // 0fc: ldc2_w 4968179225394036790
      // 0ff: lload 1
      // 100: invokedynamic G (Ljava/lang/Object;JJ)La/Le; bsm=a/lD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 105: astore 8
      // 107: aload 8
      // 109: ifnull 17b
      // 10c: fconst_0
      // 10d: aload 8
      // 10f: ldc2_w 4968774028764393240
      // 112: lload 1
      // 113: invokedynamic i (Ljava/lang/Object;JJ)F bsm=a/lD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 118: invokestatic java/lang/Math.max (FF)F
      // 11b: fstore 9
      // 11d: fload 9
      // 11f: aload 0
      // 120: getfield a/lD.this$0 La/qT;
      // 123: ldc2_w 4968967494426845905
      // 126: lload 1
      // 127: invokedynamic G (Ljava/lang/Object;JJ)F bsm=a/lD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12c: fcmpl
      // 12d: iload 5
      // 12f: ifne 179
      // 132: ifeq 16b
      // 135: goto 142
      // 138: ldc2_w 4968052176188950656
      // 13b: lload 1
      // 13c: invokedynamic x (Ljava/lang/Object;JJ)La/Pl; bsm=a/lD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 141: athrow
      // 142: aload 0
      // 143: getfield a/lD.this$0 La/qT;
      // 146: fload 9
      // 148: ldc2_w 4968967494426845905
      // 14b: lload 1
      // 14c: invokedynamic Ì (Ljava/lang/Object;FJJ)V bsm=a/lD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 151: aload 0
      // 152: getfield a/lD.this$0 La/qT;
      // 155: ldc2_w 4968870294865373767
      // 158: lload 1
      // 159: invokedynamic x (Ljava/lang/Object;JJ)V bsm=a/lD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15e: goto 16b
      // 161: ldc2_w 4968052176188950656
      // 164: lload 1
      // 165: invokedynamic x (Ljava/lang/Object;JJ)La/Pl; bsm=a/lD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16a: athrow
      // 16b: iload 6
      // 16d: aload 8
      // 16f: ldc2_w 4968878733937517241
      // 172: lload 1
      // 173: invokedynamic i (Ljava/lang/Object;JJ)Z bsm=a/lD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 178: ior
      // 179: istore 6
      // 17b: iload 6
      // 17d: ireturn
      // try (14 -> 22): 23 a/Pl
      // try (17 -> 28): 29 a/Pl
      // try (57 -> 61): 62 a/Pl
      // try (71 -> 81): 82 a/Pl
      // try (80 -> 97): 98 a/Pl
      // try (122 -> 132): 133 a/Pl
      // try (131 -> 148): 149 a/Pl
   }

   static {
      b();
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int e(long var0, long var2) {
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
         case 0 -> 15;
         case 1 -> 25;
         case 2 -> 13;
         case 3 -> 21;
         case 4 -> 51;
         case 5 -> 20;
         case 6 -> 7;
         case 7 -> 56;
         case 8 -> 11;
         case 9 -> 31;
         case 10 -> 6;
         case 11 -> 39;
         case 12 -> 44;
         case 13 -> 62;
         case 14 -> 38;
         case 15 -> 32;
         case 16 -> 2;
         case 17 -> 52;
         case 18 -> 45;
         case 19 -> 47;
         case 20 -> 46;
         case 21 -> 60;
         case 22 -> 24;
         case 23 -> 5;
         case 24 -> 53;
         case 25 -> 18;
         case 26 -> 55;
         case 27 -> 3;
         case 28 -> 59;
         case 29 -> 50;
         case 30 -> 23;
         case 31 -> 42;
         case 32 -> 41;
         case 33 -> 29;
         case 34 -> 14;
         case 35 -> 19;
         case 36 -> 54;
         case 37 -> 48;
         case 38 -> 28;
         case 39 -> 27;
         case 40 -> 10;
         case 41 -> 49;
         case 42 -> 43;
         case 43 -> 12;
         case 44 -> 34;
         case 45 -> 63;
         case 46 -> 9;
         case 47 -> 22;
         case 48 -> 40;
         case 49 -> 58;
         case 50 -> 36;
         case 51 -> 4;
         case 52 -> 16;
         case 53 -> 57;
         case 54 -> 61;
         case 55 -> 17;
         case 56 -> 26;
         case 57 -> 37;
         case 58 -> 1;
         case 59 -> 35;
         case 60 -> 33;
         case 61 -> 30;
         case 62 -> 0;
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

   private static void b() {
      b[0] = "\u000eBr\u0002";
      b[1] = int.class;
      c[1] = "java/lang/Integer";
      b[2] = "\f1\u001ck";
      b[3] = ")i&K";
      b[4] = "\\ o\u0006";
      b[5] = "rPhV";
      b[6] = boolean.class;
      c[6] = "java/lang/Boolean";
      b[7] = "`il,";
      b[8] = void.class;
      c[8] = "java/lang/Void";
      b[9] = float.class;
      c[9] = "java/lang/Float";
      b[10] = "e\u0015z\u0007</\u00105q\b-`q;z\u0003):\u0005";
      b[11] = "<\u0001\u0013s_87\u000e\u0002<>6<\u0005\u0006f";
      b[12] = "oi@N\u0000\u001bnl\u001f~t sxC\u001cRQv*\u0019~";
      b[13] = "n\u0010Zt\u0004\u000f:\u0018Aoi[WM_*U\n/\u0006\u001fx\b2m\r\u001a)QJ&MHti";
      b[14] = "\u0019Y]#*-_U\u0003\u007fU7\"_\\~4-]\u0019P hR\u001f\u0000^<o;K\\\u0011\u007fU";
      b[15] = ",\br\tvHj\u0004,U\tqP5u\u00195Je\u0005)\u0005q\r";
      b[16] = "HW~K1m\u000e[ \u0017NT\u001aj|Dt-\u000b\n \u001bsm";
      b[17] = "$g1!O\tx{uf=z\u001f*o3V\u0002y&q,\f9";
      b[18] = "\r:L^\u0005fK6\u0012\u0002z_\\\u0007NQ@&Ng\u0012\u000eGf";
      b[19] = "u\\-\u0013=\"3PsOB;N^/\u0011&b%\u0001|\fx]s\u0005.\fx4'YaOB";
      b[20] = "e\rRJ[q#\u0001\f\u0016$I^\f\u001f\u0015Ar#]\u000e\u001a\u0018\u000e";
      b[21] = "\u0018fn\fEk^j0P:R\u0018[i\u001c\u0006iQk5\u0000B.";
      b[22] = "X\u000b@ Cz\u001e\u0007\u001e|<Lc\rA}]z\u001cKM#\u0001\u0005^RC?\u0006l\n\u000e\f|<";
      b[23] = "zfBA`\u0014&z\u0006\u0006\u0012hA)\u0010\u0006-\\!uO\u0001m$";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, lD.class.getClassLoader());
            b[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field c(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field d(Class var0, String var1, Class var2) {
      Field var3 = c(var0, var1, var2);
      if (var3 != null) {
         return var3;
      }

      Class[] var4 = var0.getInterfaces();
      if (var4 != null) {
         for (int var5 = 0; var5 < var4.length; var5++) {
            var3 = d(var4[var5], var1, var2);
            if (var3 != null) {
               return var3;
            }
         }
      }

      return null;
   }

   private static Field g(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = c[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = c(var12, var10, var11);
         if (var13 != null) {
            b[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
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
            var12 = f(795183376007396L, 0L);
         }
      }
   }

   private static Method c(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method d(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = c(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      }

      Class[] var6 = var0.getInterfaces();
      if (var6 != null) {
         for (int var7 = 0; var7 < var6.length; var7++) {
            var5 = d(var6[var7], var1, var2, var3, var4);
            if (var5 != null) {
               return var5;
            }
         }
      }

      return null;
   }

   private static Method h(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = c[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
         var15 = f(Long.parseLong(var6.substring(var12, var17), 36), 0L);
         if (var16 < var13) {
            var14[var16] = var15;
         }

         var12 = var17 + 1;
      }

      Class var23 = var8;

      while (true) {
         Method var26 = c(var23, var10, var15, var13, var14);
         if (var26 != null) {
            b[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(795183376007396L, 0L);
            break;
         }
      }

      var23 = var8;

      while (true) {
         Class[] var27;
         if ((var27 = var23.getInterfaces()) != null) {
            for (int var18 = 0; var18 < var27.length; var18++) {
               Method var19 = d(var27[var18], var10, var15, var13, var14);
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
            var23 = f(795183376007396L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'G' && var8 != 204 && var8 != 'D' && var8 != 197) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'i') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'x') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'G') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 204) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'D') {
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

   private static Object b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = b(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/lD" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
