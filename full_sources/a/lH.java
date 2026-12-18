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

class lH extends Vb {
   final IN this$0;
   private static final long a = odd.YW(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[30];
   private static final String[] c = new String[30];

   private lH(IN var1) {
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
      // 000: getstatic a/lH.a J
      // 003: ldc2_w 37619153299890
      // 006: lxor
      // 007: lstore 1
      // 008: lload 1
      // 009: dup2
      // 00a: ldc2_w 129283891094397
      // 00d: lxor
      // 00e: lstore 3
      // 00f: dup2
      // 010: ldc2_w 112001342050463
      // 013: lxor
      // 014: lstore 5
      // 016: dup2
      // 017: ldc2_w 8002670973310
      // 01a: lxor
      // 01b: lstore 7
      // 01d: pop2
      // 01e: ldc2_w 4969587703990680730
      // 021: lload 1
      // 022: invokedynamic ã (JJ)[Ljava/lang/String; bsm=a/lH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 027: aload 0
      // 028: getfield a/lH.this$0 La/IN;
      // 02b: ldc2_w 4969116751363693497
      // 02e: lload 1
      // 02f: invokedynamic ú (Ljava/lang/Object;JJ)La/Le; bsm=a/lH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 034: astore 10
      // 036: astore 9
      // 038: aload 0
      // 039: aload 9
      // 03b: ifnull 068
      // 03e: getfield a/lH.this$0 La/IN;
      // 041: ldc2_w 4969711389579472889
      // 044: lload 1
      // 045: invokedynamic Ü (Ljava/lang/Object;JJ)La/cJ; bsm=a/lH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04a: ifnonnull 085
      // 04d: goto 05a
      // 050: ldc2_w 4969018861341870221
      // 053: lload 1
      // 054: invokedynamic ã (Ljava/lang/Object;JJ)La/Pl; bsm=a/lH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 059: athrow
      // 05a: aload 0
      // 05b: goto 068
      // 05e: ldc2_w 4969018861341870221
      // 061: lload 1
      // 062: invokedynamic ã (Ljava/lang/Object;JJ)La/Pl; bsm=a/lH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 067: athrow
      // 068: getfield a/lH.this$0 La/IN;
      // 06b: lload 5
      // 06d: bipush 1
      // 06e: anewarray 70
      // 071: dup_x2
      // 072: dup_x2
      // 073: pop
      // 074: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 077: bipush 0
      // 078: swap
      // 079: aastore
      // 07a: ldc2_w 4968882176419969682
      // 07d: lload 1
      // 07e: invokedynamic Ü (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/lH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 083: bipush 0
      // 084: ireturn
      // 085: aload 10
      // 087: ifnull 0c8
      // 08a: aload 0
      // 08b: getfield a/lH.this$0 La/IN;
      // 08e: aload 9
      // 090: ifnull 0f0
      // 093: goto 0a0
      // 096: ldc2_w 4969018861341870221
      // 099: lload 1
      // 09a: invokedynamic ã (Ljava/lang/Object;JJ)La/Pl; bsm=a/lH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09f: athrow
      // 0a0: lload 7
      // 0a2: bipush 1
      // 0a3: anewarray 70
      // 0a6: dup_x2
      // 0a7: dup_x2
      // 0a8: pop
      // 0a9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0ac: bipush 0
      // 0ad: swap
      // 0ae: aastore
      // 0af: ldc2_w 4969502970067925942
      // 0b2: lload 1
      // 0b3: invokedynamic Ü (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/lH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b8: ifne 0d4
      // 0bb: goto 0c8
      // 0be: ldc2_w 4969018861341870221
      // 0c1: lload 1
      // 0c2: invokedynamic ã (Ljava/lang/Object;JJ)La/Pl; bsm=a/lH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c7: athrow
      // 0c8: bipush 0
      // 0c9: ireturn
      // 0ca: ldc2_w 4969018861341870221
      // 0cd: lload 1
      // 0ce: invokedynamic ã (Ljava/lang/Object;JJ)La/Pl; bsm=a/lH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d3: athrow
      // 0d4: aload 0
      // 0d5: getfield a/lH.this$0 La/IN;
      // 0d8: aload 10
      // 0da: ldc2_w 4969202582275658603
      // 0dd: lload 1
      // 0de: invokedynamic Ü (Ljava/lang/Object;JJ)F bsm=a/lH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e3: ldc2_w 4969298637907442373
      // 0e6: lload 1
      // 0e7: invokedynamic Í (Ljava/lang/Object;FJJ)V bsm=a/lH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ec: aload 0
      // 0ed: getfield a/lH.this$0 La/IN;
      // 0f0: ldc2_w 4969014444266743652
      // 0f3: lload 1
      // 0f4: invokedynamic ã (Ljava/lang/Object;JJ)V bsm=a/lH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f9: aload 10
      // 0fb: ldc2_w 4968845208484643467
      // 0fe: lload 1
      // 0ff: invokedynamic Ü (Ljava/lang/Object;JJ)Z bsm=a/lH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 104: aload 9
      // 106: ifnull 16e
      // 109: ifne 16d
      // 10c: goto 119
      // 10f: ldc2_w 4969018861341870221
      // 112: lload 1
      // 113: invokedynamic ã (Ljava/lang/Object;JJ)La/Pl; bsm=a/lH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 118: athrow
      // 119: aload 0
      // 11a: getfield a/lH.this$0 La/IN;
      // 11d: aload 0
      // 11e: getfield a/lH.this$0 La/IN;
      // 121: ldc2_w 4968685067173145212
      // 124: lload 1
      // 125: invokedynamic ú (Ljava/lang/Object;JJ)I bsm=a/lH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12a: lload 3
      // 12b: dup2_x1
      // 12c: pop2
      // 12d: bipush 2
      // 12e: anewarray 70
      // 131: dup_x1
      // 132: swap
      // 133: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 136: bipush 1
      // 137: swap
      // 138: aastore
      // 139: dup_x2
      // 13a: dup_x2
      // 13b: pop
      // 13c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 13f: bipush 0
      // 140: swap
      // 141: aastore
      // 142: ldc2_w 4968751204477822341
      // 145: lload 1
      // 146: invokedynamic Ü (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/lH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14b: aload 0
      // 14c: getfield a/lH.this$0 La/IN;
      // 14f: ldc2_w 4969513347295645751
      // 152: lload 1
      // 153: invokedynamic ú (Ljava/lang/Object;JJ)La/fL; bsm=a/lH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 158: ldc2_w 4968646284722784388
      // 15b: lload 1
      // 15c: invokedynamic Ü (Ljava/lang/Object;JJ)V bsm=a/lH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 161: bipush 0
      // 162: ireturn
      // 163: ldc2_w 4969018861341870221
      // 166: lload 1
      // 167: invokedynamic ã (Ljava/lang/Object;JJ)La/Pl; bsm=a/lH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16c: athrow
      // 16d: bipush 1
      // 16e: ireturn
      // try (28 -> 36): 37 a/Pl
      // try (31 -> 42): 43 a/Pl
      // try (63 -> 69): 70 a/Pl
      // try (65 -> 88): 89 a/Pl
      // try (74 -> 95): 95 a/Pl
      // try (110 -> 120): 121 a/Pl
      // try (119 -> 163): 163 a/Pl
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
         case 0 -> 48;
         case 1 -> 26;
         case 2 -> 43;
         case 3 -> 34;
         case 4 -> 22;
         case 5 -> 4;
         case 6 -> 59;
         case 7 -> 36;
         case 8 -> 5;
         case 9 -> 31;
         case 10 -> 57;
         case 11 -> 19;
         case 12 -> 27;
         case 13 -> 28;
         case 14 -> 35;
         case 15 -> 24;
         case 16 -> 17;
         case 17 -> 51;
         case 18 -> 42;
         case 19 -> 15;
         case 20 -> 32;
         case 21 -> 11;
         case 22 -> 38;
         case 23 -> 7;
         case 24 -> 39;
         case 25 -> 2;
         case 26 -> 10;
         case 27 -> 37;
         case 28 -> 56;
         case 29 -> 0;
         case 30 -> 58;
         case 31 -> 41;
         case 32 -> 46;
         case 33 -> 55;
         case 34 -> 61;
         case 35 -> 60;
         case 36 -> 50;
         case 37 -> 6;
         case 38 -> 20;
         case 39 -> 9;
         case 40 -> 33;
         case 41 -> 23;
         case 42 -> 21;
         case 43 -> 1;
         case 44 -> 16;
         case 45 -> 63;
         case 46 -> 40;
         case 47 -> 30;
         case 48 -> 18;
         case 49 -> 44;
         case 50 -> 13;
         case 51 -> 12;
         case 52 -> 53;
         case 53 -> 45;
         case 54 -> 29;
         case 55 -> 62;
         case 56 -> 47;
         case 57 -> 52;
         case 58 -> 3;
         case 59 -> 54;
         case 60 -> 8;
         case 61 -> 49;
         case 62 -> 25;
         default -> 14;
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
      b[0] = "\u0007s\u0012s";
      b[1] = void.class;
      c[1] = "java/lang/Void";
      b[2] = "2k9\n\\^GK2\u0005M\u0011&E9\u000eIKR";
      b[3] = "\u0018u\u007f%";
      b[4] = ":^\u0005>";
      b[5] = "i\u0002V!";
      b[6] = int.class;
      c[6] = "java/lang/Integer";
      b[7] = "ro\u0017\u0001";
      b[8] = boolean.class;
      c[8] = "java/lang/Boolean";
      b[9] = "\u0001JR?s\\tjY0b\u0013\u0015dR;fIa";
      b[10] = "\b\u0013xW:*}3sX+e\u001c=xS/?h";
      b[11] = "'\u000f,l";
      b[12] = "\t!0\t";
      b[13] = "7=\u0012\rK@B\u001d\u0019\u0002Z\u000f?\u0005\n\u0005SFW";
      b[14] = float.class;
      c[14] = "java/lang/Float";
      b[15] = "\u0012V{_zx\u0019Yj\u0010\u001bv\u0012RnJ";
      b[16] = "H50\u001b[\u0012\u00175+dCsH50\u001b[\u0012\u00175+d\u001cLRvk\u001eWMC7Z";
      b[17] = "`\u00041\u001f%S?\u0004*`\u00072?\r4^)BdD7\u0004[\u000b>\u0006aQ!@?\u0017 `";
      b[18] = "\u0011\u0001\u001eBkNN\u0001\u0005=mSpB\u0019Pg\u001eN\n\u0015\ft";
      b[19] = "-\t\u001dC\u000e\u0016)H\u000e\u0006w\u0002\u0017O\u001dPH\u0014'\u0016\fZIk,\u0005\u0002\u0001\b[u\u0014\b\u0000w";
      b[20] = "\u0005b8\u001dR=Zb#bT\u0000d'c\u0013\u0013 \u0016rk\u0000\u001d";
      b[21] = "&o\u0015Qu\u000fecIY\u0005\u0000\u001a$M\u0012?S`oL\u0003~b";
      b[22] = "X0j[AP\u0010<6Hp-bc:\u0017\u0017\u001e\u0004\"hI\u000en";
      b[23] = "\u00149l2g*K9wMfKK0isk;\u0010yj)\u0019rJ;<|c9K*}M";
      b[24] = "9H\u0019_pJfH\u0002 v`X\r\u0001G6[5N\r\u001b>";
      b[25] = "y8Da\u001b_&8_\u001e!>&1A \u0017N}xBze\u0000%\u007fIn\u0003Aw!P\u001e";
      b[26] = "RD\u0000al%\rD\u001b\u001eUD\f@Vs~~\u000fZ\u000f\u007f\u0012";
      b[27] = "A+_T\r8\u0012#^Cj.q~_@\u000e*\u00147\u001cBUU";
      b[28] = "8b\b\u0018\u0014sgb\u0013g\u0012QYr_XR\"'\"\u000f\r\u000f";
      b[29] = "jnk>\u0011%\"b7- WPj;s\u0018+.:k&E\u001b";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, lH.class.getClassLoader());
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
            var12 = f(1117709485340333L, 0L);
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
            var23 = f(1117709485340333L, 0L);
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
            var23 = f(1117709485340333L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 250 && var8 != 205 && var8 != 194 && var8 != 'k') {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 220) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 227) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 250) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 205) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 194) {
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
         throw new RuntimeException("a/lH" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
