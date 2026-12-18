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

public class IE extends OB {
   private static final long ab = odd.JW(MethodHandles.lookup().lookupClass());
   private static final Object[] bb = new Object[18];
   private static final String[] db = new String[18];

   @Override
   protected void I(float param1, float param2, float param3, float param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/IE.ab J
      // 003: ldc2_w 118603150165695
      // 006: lxor
      // 007: lstore 5
      // 009: fconst_0
      // 00a: fstore 8
      // 00c: ldc2_w -9072871041238015502
      // 00f: lload 5
      // 011: invokedynamic Ô (JJ)[Ljava/lang/String; bsm=a/IE.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 016: bipush 0
      // 017: istore 9
      // 019: astore 7
      // 01b: iload 9
      // 01d: aload 0
      // 01e: ldc2_w -9072618822257122123
      // 021: lload 5
      // 023: invokedynamic Ú (Ljava/lang/Object;JJ)I bsm=a/IE.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 028: if_icmpge 06b
      // 02b: aload 0
      // 02c: iload 9
      // 02e: ldc2_w -9072535281434059499
      // 031: lload 5
      // 033: invokedynamic Ú (Ljava/lang/Object;IJJ)La/OB; bsm=a/IE.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 038: astore 10
      // 03a: aload 7
      // 03c: ifnull 142
      // 03f: aload 10
      // 041: fconst_0
      // 042: fload 2
      // 043: fconst_0
      // 044: fload 4
      // 046: ldc2_w -9072822153916436140
      // 049: lload 5
      // 04b: invokedynamic Ú (Ljava/lang/Object;FFFFJJ)V bsm=a/IE.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 050: aload 7
      // 052: fload 8
      // 054: aload 10
      // 056: ldc2_w -9074736007586909256
      // 059: lload 5
      // 05b: invokedynamic Ú (Ljava/lang/Object;JJ)F bsm=a/IE.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 060: invokestatic java/lang/Math.max (FF)F
      // 063: fstore 8
      // 065: iinc 9 1
      // 068: ifnonnull 01b
      // 06b: aload 0
      // 06c: aload 7
      // 06e: ifnull 0a7
      // 071: ldc2_w -9072618822257122123
      // 074: lload 5
      // 076: invokedynamic Ú (Ljava/lang/Object;JJ)I bsm=a/IE.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07b: bipush 3
      // 07c: if_icmpne 142
      // 07f: goto 08d
      // 082: ldc2_w -9072769088147091944
      // 085: lload 5
      // 087: invokedynamic Ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/IE.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08c: athrow
      // 08d: aload 0
      // 08e: bipush 0
      // 08f: ldc2_w -9072535281434059499
      // 092: lload 5
      // 094: invokedynamic Ú (Ljava/lang/Object;IJJ)La/OB; bsm=a/IE.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 099: goto 0a7
      // 09c: ldc2_w -9072769088147091944
      // 09f: lload 5
      // 0a1: invokedynamic Ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/IE.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a6: athrow
      // 0a7: astore 10
      // 0a9: aload 0
      // 0aa: bipush 1
      // 0ab: ldc2_w -9072535281434059499
      // 0ae: lload 5
      // 0b0: invokedynamic Ú (Ljava/lang/Object;IJJ)La/OB; bsm=a/IE.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b5: astore 11
      // 0b7: aload 0
      // 0b8: bipush 2
      // 0b9: ldc2_w -9072535281434059499
      // 0bc: lload 5
      // 0be: invokedynamic Ú (Ljava/lang/Object;IJJ)La/OB; bsm=a/IE.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c3: astore 12
      // 0c5: aload 10
      // 0c7: ldc2_w -9072679280026387517
      // 0ca: lload 5
      // 0cc: invokedynamic Ú (Ljava/lang/Object;JJ)F bsm=a/IE.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d1: aload 12
      // 0d3: ldc2_w -9072679280026387517
      // 0d6: lload 5
      // 0d8: invokedynamic Ú (Ljava/lang/Object;JJ)F bsm=a/IE.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dd: invokestatic java/lang/Math.max (FF)F
      // 0e0: fstore 13
      // 0e2: aload 0
      // 0e3: aload 10
      // 0e5: fload 13
      // 0e7: aload 10
      // 0e9: ldc2_w -9072679280026387517
      // 0ec: lload 5
      // 0ee: invokedynamic Ú (Ljava/lang/Object;JJ)F bsm=a/IE.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f3: fsub
      // 0f4: fconst_0
      // 0f5: ldc2_w -9073015147798803482
      // 0f8: lload 5
      // 0fa: invokedynamic Ú (Ljava/lang/Object;Ljava/lang/Object;FFJJ)V bsm=a/IE.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ff: aload 0
      // 100: aload 11
      // 102: fload 13
      // 104: fconst_0
      // 105: ldc2_w -9073015147798803482
      // 108: lload 5
      // 10a: invokedynamic Ú (Ljava/lang/Object;Ljava/lang/Object;FFJJ)V bsm=a/IE.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10f: aload 0
      // 110: aload 12
      // 112: fload 13
      // 114: aload 11
      // 116: ldc2_w -9072679280026387517
      // 119: lload 5
      // 11b: invokedynamic Ú (Ljava/lang/Object;JJ)F bsm=a/IE.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 120: fadd
      // 121: fconst_0
      // 122: ldc2_w -9073015147798803482
      // 125: lload 5
      // 127: invokedynamic Ú (Ljava/lang/Object;Ljava/lang/Object;FFJJ)V bsm=a/IE.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12c: aload 11
      // 12e: ldc2_w -9072679280026387517
      // 131: lload 5
      // 133: invokedynamic Ú (Ljava/lang/Object;JJ)F bsm=a/IE.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 138: fconst_2
      // 139: fload 13
      // 13b: fmul
      // 13c: fadd
      // 13d: fstore 9
      // 13f: goto 1aa
      // 142: fconst_0
      // 143: fstore 9
      // 145: bipush 0
      // 146: istore 10
      // 148: iload 10
      // 14a: aload 0
      // 14b: ldc2_w -9072618822257122123
      // 14e: lload 5
      // 150: invokedynamic Ú (Ljava/lang/Object;JJ)I bsm=a/IE.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 155: if_icmpge 1aa
      // 158: aload 0
      // 159: aload 0
      // 15a: iload 10
      // 15c: ldc2_w -9072535281434059499
      // 15f: lload 5
      // 161: invokedynamic Ú (Ljava/lang/Object;IJJ)La/OB; bsm=a/IE.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 166: fload 9
      // 168: fconst_0
      // 169: ldc2_w -9073015147798803482
      // 16c: lload 5
      // 16e: invokedynamic Ú (Ljava/lang/Object;Ljava/lang/Object;FFJJ)V bsm=a/IE.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 173: aload 7
      // 175: fload 9
      // 177: aload 0
      // 178: iload 10
      // 17a: ldc2_w -9072535281434059499
      // 17d: lload 5
      // 17f: invokedynamic Ú (Ljava/lang/Object;IJJ)La/OB; bsm=a/IE.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 184: ldc2_w -9072679280026387517
      // 187: lload 5
      // 189: invokedynamic Ú (Ljava/lang/Object;JJ)F bsm=a/IE.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18e: fadd
      // 18f: fstore 9
      // 191: ifnull 1c4
      // 194: iinc 10 1
      // 197: aload 7
      // 199: ifnonnull 148
      // 19c: goto 1aa
      // 19f: ldc2_w -9072769088147091944
      // 1a2: lload 5
      // 1a4: invokedynamic Ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/IE.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a9: athrow
      // 1aa: aload 0
      // 1ab: fload 9
      // 1ad: fload 1
      // 1ae: fload 2
      // 1af: invokestatic java/lang/Math.clamp (FFF)F
      // 1b2: fload 8
      // 1b4: fload 3
      // 1b5: fload 4
      // 1b7: invokestatic java/lang/Math.clamp (FFF)F
      // 1ba: ldc2_w -9074655244876159270
      // 1bd: lload 5
      // 1bf: invokedynamic Ú (Ljava/lang/Object;FFJJ)V bsm=a/IE.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c4: return
      // try (44 -> 52): 53 a/Pl
      // try (47 -> 62): 63 a/Pl
      // try (164 -> 168): 169 a/Pl
   }

   static {
      c();
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (db[var4] != null) {
         return var4;
      }

      Object var5 = bb[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 41;
         case 1 -> 7;
         case 2 -> 17;
         case 3 -> 35;
         case 4 -> 11;
         case 5 -> 0;
         case 6 -> 8;
         case 7 -> 6;
         case 8 -> 38;
         case 9 -> 29;
         case 10 -> 15;
         case 11 -> 22;
         case 12 -> 24;
         case 13 -> 39;
         case 14 -> 23;
         case 15 -> 63;
         case 16 -> 60;
         case 17 -> 54;
         case 18 -> 49;
         case 19 -> 14;
         case 20 -> 45;
         case 21 -> 21;
         case 22 -> 20;
         case 23 -> 57;
         case 24 -> 12;
         case 25 -> 10;
         case 26 -> 4;
         case 27 -> 47;
         case 28 -> 62;
         case 29 -> 28;
         case 30 -> 58;
         case 31 -> 36;
         case 32 -> 61;
         case 33 -> 46;
         case 34 -> 42;
         case 35 -> 51;
         case 36 -> 19;
         case 37 -> 31;
         case 38 -> 37;
         case 39 -> 18;
         case 40 -> 40;
         case 41 -> 2;
         case 42 -> 55;
         case 43 -> 25;
         case 44 -> 50;
         case 45 -> 43;
         case 46 -> 9;
         case 47 -> 52;
         case 48 -> 59;
         case 49 -> 56;
         case 50 -> 5;
         case 51 -> 53;
         case 52 -> 26;
         case 53 -> 1;
         case 54 -> 34;
         case 55 -> 13;
         case 56 -> 3;
         case 57 -> 30;
         case 58 -> 44;
         case 59 -> 16;
         case 60 -> 48;
         case 61 -> 32;
         case 62 -> 27;
         default -> 33;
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

      db[var4] = new String(var13);
      return var4;
   }

   private static void c() {
      bb[0] = "m=o%";
      bb[1] = ";O(\u0000";
      bb[2] = float.class;
      db[2] = "java/lang/Float";
      bb[3] = void.class;
      db[3] = "java/lang/Void";
      bb[4] = "lOV9";
      bb[5] = int.class;
      db[5] = "java/lang/Integer";
      bb[6] = "?\u00112.";
      bb[7] = "n\u001f<jW>\u001b?7eFqf'$bO8\u000e";
      bb[8] = "\u001b\u0000\u0018i\u0000_\u0010\u000f\t&aQ\u001b\u0004\r|";
      bb[9] = "%y2\u007f:Agaa\u001b\u00100%k6b4\t-2+uQ\tqg:kiK\u007fn?\u001bh]yh #*SpmP!`\u000end\"*-\f&\u0002";
      bb[10] = "\u0002Ig-Q'\n\u0010z:4d;\u0019l1^n\u0003[b8[\u001e\u0002Md>D&@Cm;4'VEk$\feXLnT\rs^JqlO}WO\u0001n\u0005 IFseH\"\u0001 ";
      bb[11] = "%C=C\u0018-\u007f_b\u001d$8\u0019\u001a<IV|`L&U\u001eC";
      bb[12] = "?Yi\u001d\u000fw7\u0000t\nj\u0016\u0006\tb\u0001\u0000>>Kl\b\u0005N";
      bb[13] = "\u0000`G2g\u0001Bx\u0014Vep\u0003k\u001c<f\u0011Za^:\fJI\"O<m\u0013C`IV";
      bb[14] = "tAO\u0015p/6Y\u001cqX^q\u0001B\u0017g/1YN\u0012\u001bg$\\T\u0014\"o}ACq";
      bb[15] = "\u0004'T|q\u001fF?\u0007\u0018jn\u0001gY~f\u001fA?U{\u001a";
      bb[16] = "a@f\fER#X5ho#aVa\u0002^\u001b#Xh\u0007.\u001a5^n\u0018\u0016X;Wkh\u0014\u0012fIb\u001a\u001f_d\u0001\u0004";
      bb[17] = "?`\u000f\\\")79\u0012KGk\u00060\u0004@-`>r\nI(\u0010";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = bb[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(db[var4], false, IE.class.getClassLoader());
            bb[var4] = var5;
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
      Object var5 = bb[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = db[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = c(var12, var10, var11);
         if (var13 != null) {
            bb[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
               if (var13 != null) {
                  bb[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = f(563846040021980L, 0L);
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
      Object var5 = bb[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = db[var4];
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
            bb[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(563846040021980L, 0L);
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
                  bb[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = f(563846040021980L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 170 && var8 != 162 && var8 != 250 && var8 != 249) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)bb[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 218) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 212) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)bb[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 170) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 162) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 250) {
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

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/IE" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
