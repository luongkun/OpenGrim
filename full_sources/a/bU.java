package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public enum bU {
   private static final long b = odd.PO(MethodHandles.lookup().lookupClass());
   private static final long[] c;
   private static final ConcurrentMap d;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[70];
   private static final String[] g = new String[70];

   public static od V(od var0, od var1, KO var2) {
      long var3 = b ^ 6549628233967L;
      Objects.requireNonNull(var0, null);
      Objects.requireNonNull(var1, null);
      Objects.requireNonNull(var2, null);
      return b<"p">(
         b<"þ">(b<"þ">(var0, 6713591225597588249L, var3), b<"þ">(var1, 6713591225597588249L, var3), var2, 6713600926063717992L, var3),
         6716304364663721898L,
         var3
      );
   }

   public static CEZ F(CEZ var0, CEZ var1, KO var2) {
      long var3 = b ^ 105129467940607L;
      return b<"þ">(var0, var1, b<"Ü">(8879320093855266002L, var3), var2, 8878981761683591558L, var3);
   }

   public static CEZ J(CEZ var0, CEZ var1, CEZ var2, KO var3) {
      long var4 = b ^ 129576992785738L;
      long var6 = var4 ^ 79479712273345L;
      Objects.requireNonNull(var0, null);
      Objects.requireNonNull(var1, null);
      int[] var10000 = b<"þ">(-5724350946332208651L, var4);
      Objects.requireNonNull(var2, null);
      Objects.requireNonNull(var3, null);
      double var9 = b<"p">(var0, -5724945314859556680L, var4);
      double var11 = b<"p">(var1, -5724945314859556680L, var4);
      double var13 = b<"p">(var2, -5724945314859556680L, var4);
      double var15 = var11 + var13 * (1.0 - var11);
      double[] var17 = new double[]{
         b<"p">(var1, -5724711718615757608L, var4) + b<"p">(var2, -5724711718615757608L, var4) * (1.0 - var11),
         b<"p">(var1, -5724237732043326114L, var4) + b<"p">(var2, -5724237732043326114L, var4) * (1.0 - var11),
         b<"p">(var1, -5724171902040226804L, var4) + b<"p">(var2, -5724171902040226804L, var4) * (1.0 - var11)
      };
      int[] var8 = var10000;
      Object[] var10004 = new Object[]{null, null, var15};
      var10004[1] = var6;
      var10004[0] = var17;
      double[] var18 = b<"þ">(var10004, -5723860258104699929L, var4);
      double[] var19 = b<"p">(var0, -5724005798108104852L, var4);
      double[] var20 = b<"þ">(var18, var19, var3, -5724476460273869300L, var4);
      double var21 = var9 + var11 * (1.0 - var9);
      double[] var23 = new double[3];
      int var24 = 0;

      while (var24 < var23.length) {
         double var25 = (1.0 - var9) * var17[var24] + (1.0 - var15) * var9 * var19[var24] + var9 * var15 * var20[var24];
         var23[var24] = var25 - b<"p">(var2, var24, -5725162327073162803L, var4) * (1.0 - var21);
         var24++;
         if (var8 == null) {
            label20: {
               try {
                  if (b<"þ">(-5725241673002130577L, var4)) {
                     var28 = false;
                     break label20;
                  }
               } catch (IllegalArgumentException var27) {
                  throw b<"þ">(var27, -5724855841152200415L, var4);
               }

               var28 = true;
            }

            b<"þ">(var28, -5725761444282187108L, var4);
            break;
         }
      }

      return b<"p">(new CEZ(var23[0], var23[1], var23[2], var21), -5725381712441665975L, var4);
   }

   private static double[] l(Object[] param0) {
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
      // 0a: lstore 2
      // 0b: dup
      // 0c: bipush 2
      // 0d: aaload
      // 0e: checkcast java/lang/Double
      // 11: invokevirtual java/lang/Double.doubleValue ()D
      // 14: dstore 4
      // 16: dup
      // 17: bipush 0
      // 18: aaload
      // 19: checkcast [D
      // 1c: astore 1
      // 1d: pop
      // 1e: getstatic a/bU.b J
      // 21: lload 2
      // 22: lxor
      // 23: lstore 2
      // 24: ldc2_w 1622440284189177854
      // 27: lload 2
      // 28: invokedynamic þ (JJ)[I bsm=a/bU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d: astore 6
      // 2f: dload 4
      // 31: dconst_0
      // 32: dcmpg
      // 33: aload 6
      // 35: ifnull 57
      // 38: ifgt 56
      // 3b: goto 48
      // 3e: ldc2_w 1623033105761580842
      // 41: lload 2
      // 42: invokedynamic þ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/bU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47: athrow
      // 48: bipush 3
      // 49: newarray 7
      // 4b: areturn
      // 4c: ldc2_w 1623033105761580842
      // 4f: lload 2
      // 50: invokedynamic þ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/bU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55: athrow
      // 56: bipush 3
      // 57: newarray 7
      // 59: dup
      // 5a: bipush 0
      // 5b: aload 1
      // 5c: bipush 0
      // 5d: daload
      // 5e: dload 4
      // 60: ddiv
      // 61: dastore
      // 62: dup
      // 63: bipush 1
      // 64: aload 1
      // 65: bipush 1
      // 66: daload
      // 67: dload 4
      // 69: ddiv
      // 6a: dastore
      // 6b: dup
      // 6c: bipush 2
      // 6d: aload 1
      // 6e: bipush 2
      // 6f: daload
      // 70: dload 4
      // 72: ddiv
      // 73: dastore
      // 74: areturn
      // try (27 -> 33): 34 java/lang/IllegalArgumentException
      // try (32 -> 41): 41 java/lang/IllegalArgumentException
   }

   public static double[] L(double[] param0, double[] param1, KO param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/bU.b J
      // 003: ldc2_w 82417652496833
      // 006: lxor
      // 007: lstore 3
      // 008: lload 3
      // 009: dup2
      // 00a: ldc2_w 84555457930875
      // 00d: lxor
      // 00e: lstore 5
      // 010: dup2
      // 011: ldc2_w 33531908492557
      // 014: lxor
      // 015: lstore 7
      // 017: dup2
      // 018: ldc2_w 133267581560508
      // 01b: lxor
      // 01c: lstore 9
      // 01e: dup2
      // 01f: ldc2_w 90601497483014
      // 022: lxor
      // 023: lstore 11
      // 025: dup2
      // 026: ldc2_w 71335762479033
      // 029: lxor
      // 02a: dup2
      // 02b: bipush 56
      // 02d: lushr
      // 02e: l2i
      // 02f: istore 13
      // 031: dup2
      // 032: bipush 8
      // 034: lshl
      // 035: bipush 32
      // 037: lushr
      // 038: l2i
      // 039: istore 14
      // 03b: dup2
      // 03c: bipush 40
      // 03e: lshl
      // 03f: bipush 40
      // 041: lushr
      // 042: l2i
      // 043: istore 15
      // 045: pop2
      // 046: dup2
      // 047: ldc2_w 116932542591168
      // 04a: lxor
      // 04b: lstore 16
      // 04d: dup2
      // 04e: ldc2_w 70126329291501
      // 051: lxor
      // 052: dup2
      // 053: bipush 48
      // 055: lushr
      // 056: l2i
      // 057: istore 18
      // 059: dup2
      // 05a: bipush 16
      // 05c: lshl
      // 05d: bipush 32
      // 05f: lushr
      // 060: l2i
      // 061: istore 19
      // 063: dup2
      // 064: bipush 48
      // 066: lshl
      // 067: bipush 48
      // 069: lushr
      // 06a: l2i
      // 06b: istore 20
      // 06d: pop2
      // 06e: dup2
      // 06f: ldc2_w 38329123025229
      // 072: lxor
      // 073: lstore 21
      // 075: dup2
      // 076: ldc2_w 102633902236472
      // 079: lxor
      // 07a: lstore 23
      // 07c: pop2
      // 07d: ldc2_w -8357491200068637314
      // 080: lload 3
      // 081: invokedynamic þ (JJ)[I bsm=a/bU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 086: astore 25
      // 088: aload 0
      // 089: arraylength
      // 08a: bipush 3
      // 08b: swap
      // 08c: dup_x1
      // 08d: istore 26
      // 08f: aload 25
      // 091: ifnull 0d7
      // 094: if_icmpne 0bb
      // 097: goto 0a4
      // 09a: ldc2_w -8356984509974205014
      // 09d: lload 3
      // 09e: invokedynamic þ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/bU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a3: athrow
      // 0a4: iload 26
      // 0a6: sipush 17580
      // 0a9: ldc2_w 7370248927526037874
      // 0ac: lload 3
      // 0ad: lxor
      // 0ae: invokedynamic j (IJ)I bsm=a/bU.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b3: ixor
      // 0b4: istore 27
      // 0b6: aload 25
      // 0b8: ifnonnull 63c
      // 0bb: iload 26
      // 0bd: sipush 28670
      // 0c0: ldc2_w 9175218225709089316
      // 0c3: lload 3
      // 0c4: lxor
      // 0c5: invokedynamic j (IJ)I bsm=a/bU.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ca: goto 0d7
      // 0cd: ldc2_w -8356984509974205014
      // 0d0: lload 3
      // 0d1: invokedynamic þ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/bU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d6: athrow
      // 0d7: ixor
      // 0d8: istore 27
      // 0da: aload 25
      // 0dc: ifnonnull 63c
      // 0df: aload 1
      // 0e0: arraylength
      // 0e1: bipush 3
      // 0e2: aload 25
      // 0e4: ifnull 12e
      // 0e7: goto 0f4
      // 0ea: ldc2_w -8356984509974205014
      // 0ed: lload 3
      // 0ee: invokedynamic þ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/bU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f3: athrow
      // 0f4: swap
      // 0f5: dup_x1
      // 0f6: istore 26
      // 0f8: if_icmpeq 112
      // 0fb: iload 26
      // 0fd: sipush 8415
      // 100: ldc2_w 4401036311636856071
      // 103: lload 3
      // 104: lxor
      // 105: invokedynamic j (IJ)I bsm=a/bU.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10a: ixor
      // 10b: istore 27
      // 10d: aload 25
      // 10f: ifnonnull 63c
      // 112: iload 26
      // 114: sipush 2435
      // 117: ldc2_w 1613959216904430687
      // 11a: lload 3
      // 11b: lxor
      // 11c: invokedynamic j (IJ)I bsm=a/bU.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 121: goto 12e
      // 124: ldc2_w -8356984509974205014
      // 127: lload 3
      // 128: invokedynamic þ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/bU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12d: athrow
      // 12e: ixor
      // 12f: istore 27
      // 131: aload 25
      // 133: ifnonnull 63c
      // 136: new java/lang/IllegalArgumentException
      // 139: dup
      // 13a: aload 0
      // 13b: arraylength
      // 13c: aload 1
      // 13d: arraylength
      // 13e: pop
      // 13f: pop
      // 140: aconst_null
      // 141: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 144: athrow
      // 145: ldc2_w -8356629776914200738
      // 148: lload 3
      // 149: invokedynamic Ü (JJ)[I bsm=a/bU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14e: aload 2
      // 14f: invokevirtual a/KO.ordinal ()I
      // 152: iaload
      // 153: tableswitch 89 1 19 109 109 119 170 221 272 325 376 427 478 537 590 643 696 747 798 949 1100 1161
      // 1ac: new java/lang/MatchException
      // 1af: dup
      // 1b0: aconst_null
      // 1b1: aconst_null
      // 1b2: invokespecial java/lang/MatchException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 1b5: athrow
      // 1b6: ldc2_w -8356984509974205014
      // 1b9: lload 3
      // 1ba: invokedynamic þ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/bU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bf: athrow
      // 1c0: aload 1
      // 1c1: invokevirtual [D.clone ()Ljava/lang/Object;
      // 1c4: checkcast [D
      // 1c7: goto 616
      // 1ca: aload 0
      // 1cb: aload 1
      // 1cc: invokedynamic g ()La/A; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (DD)D, java/lang/Math.min (DD)D, (DD)D ]
      // 1d1: lload 21
      // 1d3: dup2_x1
      // 1d4: pop2
      // 1d5: bipush 4
      // 1d6: anewarray 120
      // 1d9: dup_x1
      // 1da: swap
      // 1db: bipush 3
      // 1dc: swap
      // 1dd: aastore
      // 1de: dup_x2
      // 1df: dup_x2
      // 1e0: pop
      // 1e1: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1e4: bipush 2
      // 1e5: swap
      // 1e6: aastore
      // 1e7: dup_x1
      // 1e8: swap
      // 1e9: bipush 1
      // 1ea: swap
      // 1eb: aastore
      // 1ec: dup_x1
      // 1ed: swap
      // 1ee: bipush 0
      // 1ef: swap
      // 1f0: aastore
      // 1f1: ldc2_w -8357885043366946947
      // 1f4: lload 3
      // 1f5: invokedynamic þ (Ljava/lang/Object;JJ)[D bsm=a/bU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fa: goto 616
      // 1fd: aload 0
      // 1fe: aload 1
      // 1ff: invokedynamic g ()La/A; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (DD)D, a/bU.lambda$function$0 (DD)D, (DD)D ]
      // 204: lload 21
      // 206: dup2_x1
      // 207: pop2
      // 208: bipush 4
      // 209: anewarray 120
      // 20c: dup_x1
      // 20d: swap
      // 20e: bipush 3
      // 20f: swap
      // 210: aastore
      // 211: dup_x2
      // 212: dup_x2
      // 213: pop
      // 214: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 217: bipush 2
      // 218: swap
      // 219: aastore
      // 21a: dup_x1
      // 21b: swap
      // 21c: bipush 1
      // 21d: swap
      // 21e: aastore
      // 21f: dup_x1
      // 220: swap
      // 221: bipush 0
      // 222: swap
      // 223: aastore
      // 224: ldc2_w -8357885043366946947
      // 227: lload 3
      // 228: invokedynamic þ (Ljava/lang/Object;JJ)[D bsm=a/bU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22d: goto 616
      // 230: aload 0
      // 231: aload 1
      // 232: invokedynamic g ()La/A; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (DD)D, a/bU.lambda$function$1 (DD)D, (DD)D ]
      // 237: lload 21
      // 239: dup2_x1
      // 23a: pop2
      // 23b: bipush 4
      // 23c: anewarray 120
      // 23f: dup_x1
      // 240: swap
      // 241: bipush 3
      // 242: swap
      // 243: aastore
      // 244: dup_x2
      // 245: dup_x2
      // 246: pop
      // 247: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 24a: bipush 2
      // 24b: swap
      // 24c: aastore
      // 24d: dup_x1
      // 24e: swap
      // 24f: bipush 1
      // 250: swap
      // 251: aastore
      // 252: dup_x1
      // 253: swap
      // 254: bipush 0
      // 255: swap
      // 256: aastore
      // 257: ldc2_w -8357885043366946947
      // 25a: lload 3
      // 25b: invokedynamic þ (Ljava/lang/Object;JJ)[D bsm=a/bU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 260: goto 616
      // 263: aload 0
      // 264: aload 1
      // 265: lload 16
      // 267: invokedynamic g (J)La/A; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (DD)D, a/bU.V (JDD)D, (DD)D ]
      // 26c: lload 21
      // 26e: dup2_x1
      // 26f: pop2
      // 270: bipush 4
      // 271: anewarray 120
      // 274: dup_x1
      // 275: swap
      // 276: bipush 3
      // 277: swap
      // 278: aastore
      // 279: dup_x2
      // 27a: dup_x2
      // 27b: pop
      // 27c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 27f: bipush 2
      // 280: swap
      // 281: aastore
      // 282: dup_x1
      // 283: swap
      // 284: bipush 1
      // 285: swap
      // 286: aastore
      // 287: dup_x1
      // 288: swap
      // 289: bipush 0
      // 28a: swap
      // 28b: aastore
      // 28c: ldc2_w -8357885043366946947
      // 28f: lload 3
      // 290: invokedynamic þ (Ljava/lang/Object;JJ)[D bsm=a/bU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 295: goto 616
      // 298: aload 0
      // 299: aload 1
      // 29a: invokedynamic g ()La/A; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (DD)D, java/lang/Math.max (DD)D, (DD)D ]
      // 29f: lload 21
      // 2a1: dup2_x1
      // 2a2: pop2
      // 2a3: bipush 4
      // 2a4: anewarray 120
      // 2a7: dup_x1
      // 2a8: swap
      // 2a9: bipush 3
      // 2aa: swap
      // 2ab: aastore
      // 2ac: dup_x2
      // 2ad: dup_x2
      // 2ae: pop
      // 2af: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2b2: bipush 2
      // 2b3: swap
      // 2b4: aastore
      // 2b5: dup_x1
      // 2b6: swap
      // 2b7: bipush 1
      // 2b8: swap
      // 2b9: aastore
      // 2ba: dup_x1
      // 2bb: swap
      // 2bc: bipush 0
      // 2bd: swap
      // 2be: aastore
      // 2bf: ldc2_w -8357885043366946947
      // 2c2: lload 3
      // 2c3: invokedynamic þ (Ljava/lang/Object;JJ)[D bsm=a/bU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c8: goto 616
      // 2cb: aload 0
      // 2cc: aload 1
      // 2cd: invokedynamic g ()La/A; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (DD)D, a/bU.lambda$function$2 (DD)D, (DD)D ]
      // 2d2: lload 21
      // 2d4: dup2_x1
      // 2d5: pop2
      // 2d6: bipush 4
      // 2d7: anewarray 120
      // 2da: dup_x1
      // 2db: swap
      // 2dc: bipush 3
      // 2dd: swap
      // 2de: aastore
      // 2df: dup_x2
      // 2e0: dup_x2
      // 2e1: pop
      // 2e2: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2e5: bipush 2
      // 2e6: swap
      // 2e7: aastore
      // 2e8: dup_x1
      // 2e9: swap
      // 2ea: bipush 1
      // 2eb: swap
      // 2ec: aastore
      // 2ed: dup_x1
      // 2ee: swap
      // 2ef: bipush 0
      // 2f0: swap
      // 2f1: aastore
      // 2f2: ldc2_w -8357885043366946947
      // 2f5: lload 3
      // 2f6: invokedynamic þ (Ljava/lang/Object;JJ)[D bsm=a/bU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2fb: goto 616
      // 2fe: aload 0
      // 2ff: aload 1
      // 300: invokedynamic g ()La/A; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (DD)D, a/bU.lambda$function$3 (DD)D, (DD)D ]
      // 305: lload 21
      // 307: dup2_x1
      // 308: pop2
      // 309: bipush 4
      // 30a: anewarray 120
      // 30d: dup_x1
      // 30e: swap
      // 30f: bipush 3
      // 310: swap
      // 311: aastore
      // 312: dup_x2
      // 313: dup_x2
      // 314: pop
      // 315: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 318: bipush 2
      // 319: swap
      // 31a: aastore
      // 31b: dup_x1
      // 31c: swap
      // 31d: bipush 1
      // 31e: swap
      // 31f: aastore
      // 320: dup_x1
      // 321: swap
      // 322: bipush 0
      // 323: swap
      // 324: aastore
      // 325: ldc2_w -8357885043366946947
      // 328: lload 3
      // 329: invokedynamic þ (Ljava/lang/Object;JJ)[D bsm=a/bU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32e: goto 616
      // 331: aload 0
      // 332: aload 1
      // 333: iload 18
      // 335: i2s
      // 336: iload 19
      // 338: iload 20
      // 33a: i2s
      // 33b: invokedynamic g (SIS)La/A; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (DD)D, a/bU.x (SISDD)D, (DD)D ]
      // 340: lload 21
      // 342: dup2_x1
      // 343: pop2
      // 344: bipush 4
      // 345: anewarray 120
      // 348: dup_x1
      // 349: swap
      // 34a: bipush 3
      // 34b: swap
      // 34c: aastore
      // 34d: dup_x2
      // 34e: dup_x2
      // 34f: pop
      // 350: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 353: bipush 2
      // 354: swap
      // 355: aastore
      // 356: dup_x1
      // 357: swap
      // 358: bipush 1
      // 359: swap
      // 35a: aastore
      // 35b: dup_x1
      // 35c: swap
      // 35d: bipush 0
      // 35e: swap
      // 35f: aastore
      // 360: ldc2_w -8357885043366946947
      // 363: lload 3
      // 364: invokedynamic þ (Ljava/lang/Object;JJ)[D bsm=a/bU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 369: goto 616
      // 36c: aload 0
      // 36d: aload 1
      // 36e: lload 11
      // 370: invokedynamic g (J)La/A; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (DD)D, a/bU.T (JDD)D, (DD)D ]
      // 375: lload 21
      // 377: dup2_x1
      // 378: pop2
      // 379: bipush 4
      // 37a: anewarray 120
      // 37d: dup_x1
      // 37e: swap
      // 37f: bipush 3
      // 380: swap
      // 381: aastore
      // 382: dup_x2
      // 383: dup_x2
      // 384: pop
      // 385: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 388: bipush 2
      // 389: swap
      // 38a: aastore
      // 38b: dup_x1
      // 38c: swap
      // 38d: bipush 1
      // 38e: swap
      // 38f: aastore
      // 390: dup_x1
      // 391: swap
      // 392: bipush 0
      // 393: swap
      // 394: aastore
      // 395: ldc2_w -8357885043366946947
      // 398: lload 3
      // 399: invokedynamic þ (Ljava/lang/Object;JJ)[D bsm=a/bU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39e: goto 616
      // 3a1: aload 0
      // 3a2: aload 1
      // 3a3: lload 7
      // 3a5: invokedynamic g (J)La/A; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (DD)D, a/bU.t (JDD)D, (DD)D ]
      // 3aa: lload 21
      // 3ac: dup2_x1
      // 3ad: pop2
      // 3ae: bipush 4
      // 3af: anewarray 120
      // 3b2: dup_x1
      // 3b3: swap
      // 3b4: bipush 3
      // 3b5: swap
      // 3b6: aastore
      // 3b7: dup_x2
      // 3b8: dup_x2
      // 3b9: pop
      // 3ba: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3bd: bipush 2
      // 3be: swap
      // 3bf: aastore
      // 3c0: dup_x1
      // 3c1: swap
      // 3c2: bipush 1
      // 3c3: swap
      // 3c4: aastore
      // 3c5: dup_x1
      // 3c6: swap
      // 3c7: bipush 0
      // 3c8: swap
      // 3c9: aastore
      // 3ca: ldc2_w -8357885043366946947
      // 3cd: lload 3
      // 3ce: invokedynamic þ (Ljava/lang/Object;JJ)[D bsm=a/bU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d3: goto 616
      // 3d6: aload 0
      // 3d7: aload 1
      // 3d8: lload 23
      // 3da: invokedynamic g (J)La/A; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (DD)D, a/bU.lambda$function$4 (JDD)D, (DD)D ]
      // 3df: lload 21
      // 3e1: dup2_x1
      // 3e2: pop2
      // 3e3: bipush 4
      // 3e4: anewarray 120
      // 3e7: dup_x1
      // 3e8: swap
      // 3e9: bipush 3
      // 3ea: swap
      // 3eb: aastore
      // 3ec: dup_x2
      // 3ed: dup_x2
      // 3ee: pop
      // 3ef: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3f2: bipush 2
      // 3f3: swap
      // 3f4: aastore
      // 3f5: dup_x1
      // 3f6: swap
      // 3f7: bipush 1
      // 3f8: swap
      // 3f9: aastore
      // 3fa: dup_x1
      // 3fb: swap
      // 3fc: bipush 0
      // 3fd: swap
      // 3fe: aastore
      // 3ff: ldc2_w -8357885043366946947
      // 402: lload 3
      // 403: invokedynamic þ (Ljava/lang/Object;JJ)[D bsm=a/bU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 408: goto 616
      // 40b: aload 0
      // 40c: aload 1
      // 40d: invokedynamic g ()La/A; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (DD)D, a/bU.lambda$function$5 (DD)D, (DD)D ]
      // 412: lload 21
      // 414: dup2_x1
      // 415: pop2
      // 416: bipush 4
      // 417: anewarray 120
      // 41a: dup_x1
      // 41b: swap
      // 41c: bipush 3
      // 41d: swap
      // 41e: aastore
      // 41f: dup_x2
      // 420: dup_x2
      // 421: pop
      // 422: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 425: bipush 2
      // 426: swap
      // 427: aastore
      // 428: dup_x1
      // 429: swap
      // 42a: bipush 1
      // 42b: swap
      // 42c: aastore
      // 42d: dup_x1
      // 42e: swap
      // 42f: bipush 0
      // 430: swap
      // 431: aastore
      // 432: ldc2_w -8357885043366946947
      // 435: lload 3
      // 436: invokedynamic þ (Ljava/lang/Object;JJ)[D bsm=a/bU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43b: goto 616
      // 43e: aload 0
      // 43f: aload 1
      // 440: invokedynamic g ()La/A; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (DD)D, a/bU.lambda$function$6 (DD)D, (DD)D ]
      // 445: lload 21
      // 447: dup2_x1
      // 448: pop2
      // 449: bipush 4
      // 44a: anewarray 120
      // 44d: dup_x1
      // 44e: swap
      // 44f: bipush 3
      // 450: swap
      // 451: aastore
      // 452: dup_x2
      // 453: dup_x2
      // 454: pop
      // 455: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 458: bipush 2
      // 459: swap
      // 45a: aastore
      // 45b: dup_x1
      // 45c: swap
      // 45d: bipush 1
      // 45e: swap
      // 45f: aastore
      // 460: dup_x1
      // 461: swap
      // 462: bipush 0
      // 463: swap
      // 464: aastore
      // 465: ldc2_w -8357885043366946947
      // 468: lload 3
      // 469: invokedynamic þ (Ljava/lang/Object;JJ)[D bsm=a/bU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46e: goto 616
      // 471: iload 13
      // 473: i2b
      // 474: iload 14
      // 476: aload 1
      // 477: lload 5
      // 479: aload 0
      // 47a: bipush 2
      // 47b: anewarray 120
      // 47e: dup_x1
      // 47f: swap
      // 480: bipush 1
      // 481: swap
      // 482: aastore
      // 483: dup_x2
      // 484: dup_x2
      // 485: pop
      // 486: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 489: bipush 0
      // 48a: swap
      // 48b: aastore
      // 48c: ldc2_w -8351264690249591144
      // 48f: lload 3
      // 490: invokedynamic þ (Ljava/lang/Object;JJ)D bsm=a/bU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 495: iload 15
      // 497: bipush 5
      // 498: anewarray 120
      // 49b: dup_x1
      // 49c: swap
      // 49d: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 4a0: bipush 4
      // 4a1: swap
      // 4a2: aastore
      // 4a3: dup_x2
      // 4a4: dup_x2
      // 4a5: pop
      // 4a6: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 4a9: bipush 3
      // 4aa: swap
      // 4ab: aastore
      // 4ac: dup_x1
      // 4ad: swap
      // 4ae: bipush 2
      // 4af: swap
      // 4b0: aastore
      // 4b1: dup_x1
      // 4b2: swap
      // 4b3: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 4b6: bipush 1
      // 4b7: swap
      // 4b8: aastore
      // 4b9: dup_x1
      // 4ba: swap
      // 4bb: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 4be: bipush 0
      // 4bf: swap
      // 4c0: aastore
      // 4c1: ldc2_w -8356723471431525881
      // 4c4: lload 3
      // 4c5: invokedynamic þ (Ljava/lang/Object;JJ)[D bsm=a/bU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4ca: lload 9
      // 4cc: dup2_x1
      // 4cd: pop2
      // 4ce: aload 0
      // 4cf: bipush 1
      // 4d0: anewarray 120
      // 4d3: dup_x1
      // 4d4: swap
      // 4d5: bipush 0
      // 4d6: swap
      // 4d7: aastore
      // 4d8: ldc2_w -8357324470916202923
      // 4db: lload 3
      // 4dc: invokedynamic þ (Ljava/lang/Object;JJ)D bsm=a/bU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e1: bipush 3
      // 4e2: anewarray 120
      // 4e5: dup_x2
      // 4e6: dup_x2
      // 4e7: pop
      // 4e8: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 4eb: bipush 2
      // 4ec: swap
      // 4ed: aastore
      // 4ee: dup_x1
      // 4ef: swap
      // 4f0: bipush 1
      // 4f1: swap
      // 4f2: aastore
      // 4f3: dup_x2
      // 4f4: dup_x2
      // 4f5: pop
      // 4f6: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 4f9: bipush 0
      // 4fa: swap
      // 4fb: aastore
      // 4fc: ldc2_w -8357174718905185913
      // 4ff: lload 3
      // 500: invokedynamic þ (Ljava/lang/Object;JJ)[D bsm=a/bU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 505: goto 616
      // 508: iload 13
      // 50a: i2b
      // 50b: iload 14
      // 50d: aload 0
      // 50e: lload 5
      // 510: aload 1
      // 511: bipush 2
      // 512: anewarray 120
      // 515: dup_x1
      // 516: swap
      // 517: bipush 1
      // 518: swap
      // 519: aastore
      // 51a: dup_x2
      // 51b: dup_x2
      // 51c: pop
      // 51d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 520: bipush 0
      // 521: swap
      // 522: aastore
      // 523: ldc2_w -8351264690249591144
      // 526: lload 3
      // 527: invokedynamic þ (Ljava/lang/Object;JJ)D bsm=a/bU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 52c: iload 15
      // 52e: bipush 5
      // 52f: anewarray 120
      // 532: dup_x1
      // 533: swap
      // 534: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 537: bipush 4
      // 538: swap
      // 539: aastore
      // 53a: dup_x2
      // 53b: dup_x2
      // 53c: pop
      // 53d: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 540: bipush 3
      // 541: swap
      // 542: aastore
      // 543: dup_x1
      // 544: swap
      // 545: bipush 2
      // 546: swap
      // 547: aastore
      // 548: dup_x1
      // 549: swap
      // 54a: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 54d: bipush 1
      // 54e: swap
      // 54f: aastore
      // 550: dup_x1
      // 551: swap
      // 552: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 555: bipush 0
      // 556: swap
      // 557: aastore
      // 558: ldc2_w -8356723471431525881
      // 55b: lload 3
      // 55c: invokedynamic þ (Ljava/lang/Object;JJ)[D bsm=a/bU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 561: lload 9
      // 563: dup2_x1
      // 564: pop2
      // 565: aload 0
      // 566: bipush 1
      // 567: anewarray 120
      // 56a: dup_x1
      // 56b: swap
      // 56c: bipush 0
      // 56d: swap
      // 56e: aastore
      // 56f: ldc2_w -8357324470916202923
      // 572: lload 3
      // 573: invokedynamic þ (Ljava/lang/Object;JJ)D bsm=a/bU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 578: bipush 3
      // 579: anewarray 120
      // 57c: dup_x2
      // 57d: dup_x2
      // 57e: pop
      // 57f: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 582: bipush 2
      // 583: swap
      // 584: aastore
      // 585: dup_x1
      // 586: swap
      // 587: bipush 1
      // 588: swap
      // 589: aastore
      // 58a: dup_x2
      // 58b: dup_x2
      // 58c: pop
      // 58d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 590: bipush 0
      // 591: swap
      // 592: aastore
      // 593: ldc2_w -8357174718905185913
      // 596: lload 3
      // 597: invokedynamic þ (Ljava/lang/Object;JJ)[D bsm=a/bU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 59c: goto 616
      // 59f: lload 9
      // 5a1: aload 1
      // 5a2: aload 0
      // 5a3: bipush 1
      // 5a4: anewarray 120
      // 5a7: dup_x1
      // 5a8: swap
      // 5a9: bipush 0
      // 5aa: swap
      // 5ab: aastore
      // 5ac: ldc2_w -8357324470916202923
      // 5af: lload 3
      // 5b0: invokedynamic þ (Ljava/lang/Object;JJ)D bsm=a/bU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b5: bipush 3
      // 5b6: anewarray 120
      // 5b9: dup_x2
      // 5ba: dup_x2
      // 5bb: pop
      // 5bc: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 5bf: bipush 2
      // 5c0: swap
      // 5c1: aastore
      // 5c2: dup_x1
      // 5c3: swap
      // 5c4: bipush 1
      // 5c5: swap
      // 5c6: aastore
      // 5c7: dup_x2
      // 5c8: dup_x2
      // 5c9: pop
      // 5ca: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 5cd: bipush 0
      // 5ce: swap
      // 5cf: aastore
      // 5d0: ldc2_w -8357174718905185913
      // 5d3: lload 3
      // 5d4: invokedynamic þ (Ljava/lang/Object;JJ)[D bsm=a/bU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5d9: goto 616
      // 5dc: lload 9
      // 5de: aload 0
      // 5df: aload 1
      // 5e0: bipush 1
      // 5e1: anewarray 120
      // 5e4: dup_x1
      // 5e5: swap
      // 5e6: bipush 0
      // 5e7: swap
      // 5e8: aastore
      // 5e9: ldc2_w -8357324470916202923
      // 5ec: lload 3
      // 5ed: invokedynamic þ (Ljava/lang/Object;JJ)D bsm=a/bU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f2: bipush 3
      // 5f3: anewarray 120
      // 5f6: dup_x2
      // 5f7: dup_x2
      // 5f8: pop
      // 5f9: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 5fc: bipush 2
      // 5fd: swap
      // 5fe: aastore
      // 5ff: dup_x1
      // 600: swap
      // 601: bipush 1
      // 602: swap
      // 603: aastore
      // 604: dup_x2
      // 605: dup_x2
      // 606: pop
      // 607: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 60a: bipush 0
      // 60b: swap
      // 60c: aastore
      // 60d: ldc2_w -8357174718905185913
      // 610: lload 3
      // 611: invokedynamic þ (Ljava/lang/Object;JJ)[D bsm=a/bU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 616: ldc2_w -8358529608663971437
      // 619: lload 3
      // 61a: invokedynamic þ (JJ)Z bsm=a/bU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 61f: ifeq 63b
      // 622: bipush 2
      // 623: newarray 10
      // 625: ldc2_w -8351349344148345116
      // 628: lload 3
      // 629: invokedynamic þ (Ljava/lang/Object;JJ)V bsm=a/bU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 62e: goto 63b
      // 631: ldc2_w -8356984509974205014
      // 634: lload 3
      // 635: invokedynamic þ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/bU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 63a: athrow
      // 63b: areturn
      // 63c: iload 27
      // 63e: iload 26
      // 640: ixor
      // 641: sipush 28670
      // 644: ldc2_w 9175218225709089316
      // 647: lload 3
      // 648: lxor
      // 649: invokedynamic j (IJ)I bsm=a/bU.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 64e: ixor
      // 64f: tableswitch 29 0 3 -1305 -1392 -1290 -1305
      // 66c: aconst_null
      // 66d: athrow
      // try (90 -> 93): 94 java/lang/IllegalArgumentException
      // try (106 -> 114): 115 java/lang/IllegalArgumentException
      // try (121 -> 128): 129 java/lang/IllegalArgumentException
      // try (145 -> 153): 154 java/lang/IllegalArgumentException
      // try (173 -> 186): 186 java/lang/IllegalArgumentException
      // try (916 -> 925): 926 java/lang/IllegalArgumentException
   }

   private static double[] V(Object[] var0) {
      double[] var5 = (double[])var0[0];
      double[] var4 = (double[])var0[1];
      long var2 = (Long)var0[2];
      A var1 = (A)var0[3];
      var2 = b ^ var2;
      return new double[]{
         b<"p">(var1, var5[0], var4[0], 5225841134665156475L, var2),
         b<"p">(var1, var5[1], var4[1], 5225841134665156475L, var2),
         b<"p">(var1, var5[2], var4[2], 5225841134665156475L, var2)
      };
   }

   private static double V(long param0, double param2, double param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/bU.b J
      // 03: lload 0
      // 04: lxor
      // 05: lstore 0
      // 06: ldc2_w -8570897735076894604
      // 09: lload 0
      // 0a: invokedynamic þ (JJ)[I bsm=a/bU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f: astore 6
      // 11: dload 2
      // 12: aload 6
      // 14: ifnull 37
      // 17: dconst_1
      // 18: dcmpl
      // 19: iflt 35
      // 1c: goto 29
      // 1f: ldc2_w -8571421845726320480
      // 22: lload 0
      // 23: invokedynamic þ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/bU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28: athrow
      // 29: dconst_1
      // 2a: dreturn
      // 2b: ldc2_w -8571421845726320480
      // 2e: lload 0
      // 2f: invokedynamic þ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/bU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34: athrow
      // 35: dload 4
      // 37: aload 6
      // 39: ifnull 5d
      // 3c: dconst_0
      // 3d: dcmpg
      // 3e: ifgt 5c
      // 41: goto 4e
      // 44: ldc2_w -8571421845726320480
      // 47: lload 0
      // 48: invokedynamic þ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/bU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d: athrow
      // 4e: dconst_0
      // 4f: goto 68
      // 52: ldc2_w -8571421845726320480
      // 55: lload 0
      // 56: invokedynamic þ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/bU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b: athrow
      // 5c: dconst_1
      // 5d: dconst_1
      // 5e: dconst_1
      // 5f: dload 2
      // 60: dsub
      // 61: dload 4
      // 63: ddiv
      // 64: invokestatic java/lang/Math.min (DD)D
      // 67: dsub
      // 68: dreturn
      // try (8 -> 14): 15 java/lang/IllegalArgumentException
      // try (11 -> 21): 21 java/lang/IllegalArgumentException
      // try (26 -> 31): 32 java/lang/IllegalArgumentException
      // try (28 -> 38): 38 java/lang/IllegalArgumentException
   }

   private static double x(short param0, int param1, short param2, double param3, double param5) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: iload 0
      // 01: i2l
      // 02: bipush 48
      // 04: lshl
      // 05: iload 1
      // 06: i2l
      // 07: bipush 32
      // 09: lshl
      // 0a: bipush 16
      // 0c: lushr
      // 0d: lor
      // 0e: iload 2
      // 0f: i2l
      // 10: bipush 48
      // 12: lshl
      // 13: bipush 48
      // 15: lushr
      // 16: lor
      // 17: getstatic a/bU.b J
      // 1a: lxor
      // 1b: lstore 7
      // 1d: ldc2_w 1955503924132788825
      // 20: lload 7
      // 22: invokedynamic þ (JJ)[I bsm=a/bU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27: astore 9
      // 29: dload 3
      // 2a: aload 9
      // 2c: ifnull 51
      // 2f: dconst_0
      // 30: dcmpg
      // 31: ifgt 4f
      // 34: goto 42
      // 37: ldc2_w 1954954353042143885
      // 3a: lload 7
      // 3c: invokedynamic þ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/bU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41: athrow
      // 42: dconst_0
      // 43: dreturn
      // 44: ldc2_w 1954954353042143885
      // 47: lload 7
      // 49: invokedynamic þ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/bU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e: athrow
      // 4f: dload 5
      // 51: aload 9
      // 53: ifnull 79
      // 56: dconst_1
      // 57: dcmpl
      // 58: iflt 78
      // 5b: goto 69
      // 5e: ldc2_w 1954954353042143885
      // 61: lload 7
      // 63: invokedynamic þ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/bU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 68: athrow
      // 69: dconst_1
      // 6a: goto 82
      // 6d: ldc2_w 1954954353042143885
      // 70: lload 7
      // 72: invokedynamic þ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/bU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 77: athrow
      // 78: dconst_1
      // 79: dload 3
      // 7a: dconst_1
      // 7b: dload 5
      // 7d: dsub
      // 7e: ddiv
      // 7f: invokestatic java/lang/Math.min (DD)D
      // 82: dreturn
      // try (25 -> 31): 32 java/lang/IllegalArgumentException
      // try (28 -> 38): 38 java/lang/IllegalArgumentException
      // try (43 -> 48): 49 java/lang/IllegalArgumentException
      // try (45 -> 55): 55 java/lang/IllegalArgumentException
   }

   private static double T(long param0, double param2, double param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/bU.b J
      // 03: lload 0
      // 04: lxor
      // 05: lstore 0
      // 06: ldc2_w -5852368530813382734
      // 09: lload 0
      // 0a: invokedynamic þ (JJ)[I bsm=a/bU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f: astore 6
      // 11: dload 2
      // 12: aload 6
      // 14: ifnull 41
      // 17: ldc2_w 0.5
      // 1a: dcmpg
      // 1b: ifge 40
      // 1e: goto 2b
      // 21: ldc2_w -5851854865549062298
      // 24: lload 0
      // 25: invokedynamic þ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/bU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a: athrow
      // 2b: ldc2_w 2.0
      // 2e: dload 2
      // 2f: dmul
      // 30: dload 4
      // 32: dmul
      // 33: goto 4e
      // 36: ldc2_w -5851854865549062298
      // 39: lload 0
      // 3a: invokedynamic þ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/bU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f: athrow
      // 40: dconst_1
      // 41: ldc2_w 2.0
      // 44: dconst_1
      // 45: dload 2
      // 46: dsub
      // 47: dmul
      // 48: dconst_1
      // 49: dload 4
      // 4b: dsub
      // 4c: dmul
      // 4d: dsub
      // 4e: dreturn
      // try (8 -> 14): 15 java/lang/IllegalArgumentException
      // try (11 -> 25): 25 java/lang/IllegalArgumentException
   }

   private static double t(long param0, double param2, double param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/bU.b J
      // 03: lload 0
      // 04: lxor
      // 05: lstore 0
      // 06: ldc2_w -809669583981128263
      // 09: lload 0
      // 0a: invokedynamic þ (JJ)[I bsm=a/bU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f: astore 6
      // 11: dload 4
      // 13: aload 6
      // 15: ifnull 48
      // 18: ldc2_w 0.5
      // 1b: dcmpg
      // 1c: ifgt 47
      // 1f: goto 2c
      // 22: ldc2_w -810290485974084243
      // 25: lload 0
      // 26: invokedynamic þ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/bU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b: athrow
      // 2c: dload 2
      // 2d: dconst_1
      // 2e: ldc2_w 2.0
      // 31: dload 4
      // 33: dmul
      // 34: dsub
      // 35: dload 2
      // 36: dmul
      // 37: dconst_1
      // 38: dload 2
      // 39: dsub
      // 3a: dmul
      // 3b: dsub
      // 3c: dreturn
      // 3d: ldc2_w -810290485974084243
      // 40: lload 0
      // 41: invokedynamic þ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/bU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46: athrow
      // 47: dload 2
      // 48: aload 6
      // 4a: ifnull 80
      // 4d: ldc2_w 0.25
      // 50: dcmpg
      // 51: ifgt 7f
      // 54: goto 61
      // 57: ldc2_w -810290485974084243
      // 5a: lload 0
      // 5b: invokedynamic þ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/bU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 60: athrow
      // 61: ldc2_w 16.0
      // 64: dload 2
      // 65: dmul
      // 66: ldc2_w 12.0
      // 69: dsub
      // 6a: dload 2
      // 6b: dmul
      // 6c: ldc2_w 4.0
      // 6f: dadd
      // 70: dload 2
      // 71: dmul
      // 72: goto 83
      // 75: ldc2_w -810290485974084243
      // 78: lload 0
      // 79: invokedynamic þ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/bU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7e: athrow
      // 7f: dload 2
      // 80: invokestatic java/lang/Math.sqrt (D)D
      // 83: dstore 7
      // 85: dload 2
      // 86: ldc2_w 2.0
      // 89: dload 4
      // 8b: dmul
      // 8c: dconst_1
      // 8d: dsub
      // 8e: dload 7
      // 90: dload 2
      // 91: dsub
      // 92: dmul
      // 93: dadd
      // 94: dreturn
      // try (8 -> 14): 15 java/lang/IllegalArgumentException
      // try (11 -> 33): 33 java/lang/IllegalArgumentException
      // try (38 -> 43): 44 java/lang/IllegalArgumentException
      // try (40 -> 60): 60 java/lang/IllegalArgumentException
   }

   private static double l(Object[] var0) {
      double[] var1 = (double[])var0[0];
      return 0.3 * var1[0] + 0.59 * var1[1] + 0.11 * var1[2];
   }

   private static double G(Object[] var0) {
      double[] var3 = (double[])var0[1];
      long var1 = (Long)var0[0];
      var1 = b ^ var1;
      return b<"þ">(new Object[]{var3}, -2328084752200685333L, var1) - b<"þ">(new Object[]{var3}, -2329847971367114279L, var1);
   }

   private static double[] T(Object[] var0) {
      long var1 = (Long)var0[0];
      double[] var5 = (double[])var0[1];
      double var3 = (Double)var0[2];
      var1 = b ^ var1;
      long var6 = var1 ^ 10369475218281L;
      double var8 = var3 - b<"þ">(new Object[]{var5}, -6957228945224749789L, var1);
      return b<"þ">(new Object[]{var6, new double[]{var5[0] + var8, var5[1] + var8, var5[2] + var8}}, -6955977704375420563L, var1);
   }

   private static double[] w(Object[] param0) {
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
      // 04: checkcast java/lang/Integer
      // 07: invokevirtual java/lang/Integer.intValue ()I
      // 0a: istore 1
      // 0b: dup
      // 0c: bipush 3
      // 0d: aaload
      // 0e: checkcast java/lang/Double
      // 11: invokevirtual java/lang/Double.doubleValue ()D
      // 14: dstore 2
      // 15: dup
      // 16: bipush 0
      // 17: aaload
      // 18: checkcast java/lang/Integer
      // 1b: invokevirtual java/lang/Integer.intValue ()I
      // 1e: istore 4
      // 20: dup
      // 21: bipush 2
      // 22: aaload
      // 23: checkcast [D
      // 26: astore 5
      // 28: dup
      // 29: bipush 1
      // 2a: aaload
      // 2b: checkcast java/lang/Integer
      // 2e: invokevirtual java/lang/Integer.intValue ()I
      // 31: istore 6
      // 33: pop
      // 34: iload 4
      // 36: i2l
      // 37: bipush 56
      // 39: lshl
      // 3a: iload 6
      // 3c: i2l
      // 3d: bipush 32
      // 3f: lshl
      // 40: bipush 8
      // 42: lushr
      // 43: lor
      // 44: iload 1
      // 45: i2l
      // 46: bipush 40
      // 48: lshl
      // 49: bipush 40
      // 4b: lushr
      // 4c: lor
      // 4d: getstatic a/bU.b J
      // 50: lxor
      // 51: lstore 7
      // 53: ldc2_w 4501109594225581837
      // 56: lload 7
      // 58: invokedynamic þ (JJ)[I bsm=a/bU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5d: aload 5
      // 5f: bipush 1
      // 60: anewarray 120
      // 63: dup_x1
      // 64: swap
      // 65: bipush 0
      // 66: swap
      // 67: aastore
      // 68: ldc2_w 4497050502478907419
      // 6b: lload 7
      // 6d: invokedynamic þ (Ljava/lang/Object;JJ)D bsm=a/bU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 72: dstore 10
      // 74: astore 9
      // 76: aload 5
      // 78: bipush 1
      // 79: anewarray 120
      // 7c: dup_x1
      // 7d: swap
      // 7e: bipush 0
      // 7f: swap
      // 80: aastore
      // 81: ldc2_w 4499930860246780201
      // 84: lload 7
      // 86: invokedynamic þ (Ljava/lang/Object;JJ)D bsm=a/bU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8b: dstore 12
      // 8d: dload 12
      // 8f: dload 10
      // 91: dcmpg
      // 92: aload 9
      // 94: ifnull b8
      // 97: ifgt b7
      // 9a: goto a8
      // 9d: ldc2_w 4500533669212200921
      // a0: lload 7
      // a2: invokedynamic þ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/bU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a7: athrow
      // a8: bipush 3
      // a9: newarray 7
      // ab: areturn
      // ac: ldc2_w 4500533669212200921
      // af: lload 7
      // b1: invokedynamic þ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/bU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b6: athrow
      // b7: bipush 3
      // b8: newarray 7
      // ba: dup
      // bb: bipush 0
      // bc: aload 5
      // be: bipush 0
      // bf: daload
      // c0: dload 10
      // c2: dsub
      // c3: dload 2
      // c4: dmul
      // c5: dload 12
      // c7: dload 10
      // c9: dsub
      // ca: ddiv
      // cb: dastore
      // cc: dup
      // cd: bipush 1
      // ce: aload 5
      // d0: bipush 1
      // d1: daload
      // d2: dload 10
      // d4: dsub
      // d5: dload 2
      // d6: dmul
      // d7: dload 12
      // d9: dload 10
      // db: dsub
      // dc: ddiv
      // dd: dastore
      // de: dup
      // df: bipush 2
      // e0: aload 5
      // e2: bipush 2
      // e3: daload
      // e4: dload 10
      // e6: dsub
      // e7: dload 2
      // e8: dmul
      // e9: dload 12
      // eb: dload 10
      // ed: dsub
      // ee: ddiv
      // ef: dastore
      // f0: areturn
      // try (80 -> 86): 87 java/lang/IllegalArgumentException
      // try (85 -> 94): 94 java/lang/IllegalArgumentException
   }

   private static double[] v(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 0
      // 001: dup
      // 002: bipush 0
      // 003: aaload
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 1
      // 00b: dup
      // 00c: bipush 1
      // 00d: aaload
      // 00e: checkcast [D
      // 011: astore 3
      // 012: pop
      // 013: getstatic a/bU.b J
      // 016: lload 1
      // 017: lxor
      // 018: lstore 1
      // 019: ldc2_w 7048496608334069931
      // 01c: lload 1
      // 01d: invokedynamic þ (JJ)[I bsm=a/bU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 022: aload 3
      // 023: bipush 1
      // 024: anewarray 120
      // 027: dup_x1
      // 028: swap
      // 029: bipush 0
      // 02a: swap
      // 02b: aastore
      // 02c: ldc2_w 7048592972503634816
      // 02f: lload 1
      // 030: invokedynamic þ (Ljava/lang/Object;JJ)D bsm=a/bU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 035: dstore 5
      // 037: astore 4
      // 039: aload 3
      // 03a: bipush 1
      // 03b: anewarray 120
      // 03e: dup_x1
      // 03f: swap
      // 040: bipush 0
      // 041: swap
      // 042: aastore
      // 043: ldc2_w 7047806427814434749
      // 046: lload 1
      // 047: invokedynamic þ (Ljava/lang/Object;JJ)D bsm=a/bU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04c: dstore 7
      // 04e: aload 3
      // 04f: bipush 1
      // 050: anewarray 120
      // 053: dup_x1
      // 054: swap
      // 055: bipush 0
      // 056: swap
      // 057: aastore
      // 058: ldc2_w 7049428948361713295
      // 05b: lload 1
      // 05c: invokedynamic þ (Ljava/lang/Object;JJ)D bsm=a/bU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 061: dstore 9
      // 063: dload 7
      // 065: dconst_0
      // 066: dcmpg
      // 067: dup
      // 068: istore 14
      // 06a: aload 4
      // 06c: ifnull 0b9
      // 06f: ifge 09c
      // 072: goto 07f
      // 075: ldc2_w 7049108164422353023
      // 078: lload 1
      // 079: invokedynamic þ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/bU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07e: athrow
      // 07f: iload 14
      // 081: lload 1
      // 082: lconst_0
      // 083: lcmp
      // 084: ifle 0ac
      // 087: sipush 14220
      // 08a: ldc2_w 1339487545287554946
      // 08d: lload 1
      // 08e: lxor
      // 08f: invokedynamic j (IJ)I bsm=a/bU.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 094: ixor
      // 095: istore 15
      // 097: aload 4
      // 099: ifnonnull 206
      // 09c: iload 14
      // 09e: sipush 23487
      // 0a1: ldc2_w 4650573294715231159
      // 0a4: lload 1
      // 0a5: lxor
      // 0a6: invokedynamic j (IJ)I bsm=a/bU.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ab: ixor
      // 0ac: goto 0b9
      // 0af: ldc2_w 7049108164422353023
      // 0b2: lload 1
      // 0b3: invokedynamic þ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/bU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b8: athrow
      // 0b9: istore 15
      // 0bb: lconst_1
      // 0bc: lload 1
      // 0bd: lcmp
      // 0be: ifgt 0c6
      // 0c1: aload 4
      // 0c3: ifnonnull 206
      // 0c6: dload 5
      // 0c8: dload 7
      // 0ca: dsub
      // 0cb: dstore 11
      // 0cd: bipush 0
      // 0ce: istore 13
      // 0d0: iload 13
      // 0d2: aload 3
      // 0d3: arraylength
      // 0d4: if_icmpge 135
      // 0d7: aload 4
      // 0d9: lload 1
      // 0da: lconst_0
      // 0db: lcmp
      // 0dc: ifle 196
      // 0df: ifnull 194
      // 0e2: aload 3
      // 0e3: iload 13
      // 0e5: dload 11
      // 0e7: aload 4
      // 0e9: ifnull 11e
      // 0ec: goto 0f9
      // 0ef: ldc2_w 7049108164422353023
      // 0f2: lload 1
      // 0f3: invokedynamic þ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/bU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f8: athrow
      // 0f9: ldc2_w 1.0E-12
      // 0fc: dcmpg
      // 0fd: ifgt 11c
      // 100: goto 10d
      // 103: ldc2_w 7049108164422353023
      // 106: lload 1
      // 107: invokedynamic þ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/bU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10c: athrow
      // 10d: dload 5
      // 10f: goto 12c
      // 112: ldc2_w 7049108164422353023
      // 115: lload 1
      // 116: invokedynamic þ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/bU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11b: athrow
      // 11c: dload 5
      // 11e: aload 3
      // 11f: iload 13
      // 121: daload
      // 122: dload 5
      // 124: dsub
      // 125: dload 5
      // 127: dmul
      // 128: dload 11
      // 12a: ddiv
      // 12b: dadd
      // 12c: dastore
      // 12d: aload 4
      // 12f: iinc 13 1
      // 132: ifnonnull 0d0
      // 135: dload 9
      // 137: lconst_1
      // 138: lload 1
      // 139: lcmp
      // 13a: ifgt 0cb
      // 13d: dconst_1
      // 13e: dcmpl
      // 13f: aload 4
      // 141: ifnull 192
      // 144: dup
      // 145: lload 1
      // 146: lconst_1
      // 147: lcmp
      // 148: ifle 218
      // 14b: ldc2_w 5643197941101873590
      // 14e: lload 1
      // 14f: lcmp
      // 150: ifle 184
      // 153: istore 14
      // 155: ifle 175
      // 158: iload 14
      // 15a: sipush 9349
      // 15d: ldc2_w 4506582548902945929
      // 160: lload 1
      // 161: lconst_1
      // 162: lcmp
      // 163: ifle 213
      // 166: lload 1
      // 167: lxor
      // 168: invokedynamic j (IJ)I bsm=a/bU.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16d: ixor
      // 16e: istore 15
      // 170: aload 4
      // 172: ifnonnull 206
      // 175: iload 14
      // 177: sipush 31979
      // 17a: ldc2_w 3779099127899749601
      // 17d: lload 1
      // 17e: lxor
      // 17f: invokedynamic j (IJ)I bsm=a/bU.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 184: ixor
      // 185: goto 192
      // 188: ldc2_w 7049108164422353023
      // 18b: lload 1
      // 18c: invokedynamic þ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/bU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 191: athrow
      // 192: istore 15
      // 194: aload 4
      // 196: ifnonnull 206
      // 199: dload 9
      // 19b: dload 5
      // 19d: dsub
      // 19e: dstore 11
      // 1a0: bipush 0
      // 1a1: istore 13
      // 1a3: iload 13
      // 1a5: aload 3
      // 1a6: arraylength
      // 1a7: if_icmpge 204
      // 1aa: aload 3
      // 1ab: aload 4
      // 1ad: ifnull 205
      // 1b0: iload 13
      // 1b2: dload 11
      // 1b4: aload 4
      // 1b6: ifnull 1eb
      // 1b9: goto 1c6
      // 1bc: ldc2_w 7049108164422353023
      // 1bf: lload 1
      // 1c0: invokedynamic þ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/bU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c5: athrow
      // 1c6: ldc2_w 1.0E-12
      // 1c9: dcmpg
      // 1ca: ifgt 1e9
      // 1cd: goto 1da
      // 1d0: ldc2_w 7049108164422353023
      // 1d3: lload 1
      // 1d4: invokedynamic þ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/bU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d9: athrow
      // 1da: dload 5
      // 1dc: goto 1fb
      // 1df: ldc2_w 7049108164422353023
      // 1e2: lload 1
      // 1e3: invokedynamic þ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/bU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e8: athrow
      // 1e9: dload 5
      // 1eb: aload 3
      // 1ec: iload 13
      // 1ee: daload
      // 1ef: dload 5
      // 1f1: dsub
      // 1f2: dconst_1
      // 1f3: dload 5
      // 1f5: dsub
      // 1f6: dmul
      // 1f7: dload 11
      // 1f9: ddiv
      // 1fa: dadd
      // 1fb: dastore
      // 1fc: aload 4
      // 1fe: iinc 13 1
      // 201: ifnonnull 1a3
      // 204: aload 3
      // 205: areturn
      // 206: iload 15
      // 208: iload 14
      // 20a: ixor
      // 20b: sipush 23487
      // 20e: ldc2_w 4650573294715231159
      // 211: lload 1
      // 212: lxor
      // 213: invokedynamic j (IJ)I bsm=a/bU.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 218: ixor
      // 219: tableswitch 31 0 3 -228 -21 -128 -339
      // 238: aconst_null
      // 239: athrow
      // try (62 -> 65): 66 java/lang/IllegalArgumentException
      // try (82 -> 91): 92 java/lang/IllegalArgumentException
      // try (113 -> 124): 125 java/lang/IllegalArgumentException
      // try (119 -> 132): 133 java/lang/IllegalArgumentException
      // try (129 -> 139): 139 java/lang/IllegalArgumentException
      // try (190 -> 199): 200 java/lang/IllegalArgumentException
      // try (217 -> 224): 225 java/lang/IllegalArgumentException
      // try (220 -> 232): 233 java/lang/IllegalArgumentException
      // try (229 -> 239): 239 java/lang/IllegalArgumentException
   }

   private static double s(Object[] var0) {
      double[] var1 = (double[])var0[0];
      return Math.min(var1[0], Math.min(var1[1], var1[2]));
   }

   private static double K(Object[] var0) {
      double[] var1 = (double[])var0[0];
      return Math.max(var1[0], Math.max(var1[1], var1[2]));
   }

   static {
      long var11 = b ^ 117236699324790L;
      a();
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var6 = new long[8];
      int var3 = 0;
      String var4 = "¿\u00915ÄQño;Z\b\u0086\u009bC\u0084\u00860þQ<X(v0Hæ\u0003'°\fÜö\u0016iE\u008c±k¨¼çL$[\u0092ò\u0019TÂ";
      int var5 = "¿\u00915ÄQño;Z\b\u0086\u009bC\u0084\u00860þQ<X(v0Hæ\u0003'°\fÜö\u0016iE\u008c±k¨¼çL$[\u0092ò\u0019TÂ".length();
      byte var2 = 0;

      label23:
      while (true) {
         int var10001 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
         long[] var14 = var6;
         var10001 = var3++;
         long var17 = (var7[0] & 255L) << 56
            | (var7[1] & 255L) << 48
            | (var7[2] & 255L) << 40
            | (var7[3] & 255L) << 32
            | (var7[4] & 255L) << 24
            | (var7[5] & 255L) << 16
            | (var7[6] & 255L) << 8
            | var7[7] & 255L;
         byte var19 = -1;

         while (true) {
            long var8 = var17;
            byte[] var10 = var0.doFinal(
               new byte[]{
                  (byte)(var8 >>> 56),
                  (byte)(var8 >>> 48),
                  (byte)(var8 >>> 40),
                  (byte)(var8 >>> 32),
                  (byte)(var8 >>> 24),
                  (byte)(var8 >>> 16),
                  (byte)(var8 >>> 8),
                  (byte)var8
               }
            );
            long var21 = (var10[0] & 255L) << 56
               | (var10[1] & 255L) << 48
               | (var10[2] & 255L) << 40
               | (var10[3] & 255L) << 32
               | (var10[4] & 255L) << 24
               | (var10[5] & 255L) << 16
               | (var10[6] & 255L) << 8
               | var10[7] & 255L;
            switch (var19) {
               case 0:
                  var14[var10001] = var21;
                  if (var2 >= var5) {
                     c = var6;
                     d = new ConcurrentHashMap();
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var21;
                  if (var2 < var5) {
                     continue label23;
                  }

                  var4 = "÷Lxù_ªC*[\u0097~lEe\u00060";
                  var5 = "÷Lxù_ªC*[\u0097~lEe\u00060".length();
                  var2 = 0;
            }

            byte var16 = var2;
            var2 += 8;
            var7 = var4.substring(var16, var2).getBytes("ISO-8859-1");
            var14 = var6;
            var10001 = var3++;
            var17 = (var7[0] & 255L) << 56
               | (var7[1] & 255L) << 48
               | (var7[2] & 255L) << 40
               | (var7[3] & 255L) << 32
               | (var7[4] & 255L) << 24
               | (var7[5] & 255L) << 16
               | (var7[6] & 255L) << 8
               | var7[7] & 255L;
            var19 = 0;
         }
      }
   }

   private static IllegalArgumentException a(IllegalArgumentException var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 25041;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = d.get(var14);
      if (var10000 != null) {
         return (Integer)var10000;
      }

      byte[] var4 = new byte[]{
         (byte)(var1 >>> 56),
         (byte)(var1 >>> 48),
         (byte)(var1 >>> 40),
         (byte)(var1 >>> 32),
         (byte)(var1 >>> 24),
         (byte)(var1 >>> 16),
         (byte)(var1 >>> 8),
         (byte)var1
      };
      long var5 = c[var3];
      byte[] var7 = new byte[]{
         (byte)(var5 >>> 56),
         (byte)(var5 >>> 48),
         (byte)(var5 >>> 40),
         (byte)(var5 >>> 32),
         (byte)(var5 >>> 24),
         (byte)(var5 >>> 16),
         (byte)(var5 >>> 8),
         (byte)var5
      };
      Long var8 = Thread.currentThread().threadId();
      Object[] var9 = (Object[])e.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            e.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/bU", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = d.putIfAbsent(var14, var17);
      if (var10000 == null) {
         var10000 = var17;
      }

      return (Integer)var10000;
   }

   private static int a(int var0, long var1, int var3, int var4, long var5) {
      if (var0 == var4 && var1 == var5) {
         return var3;
      } else {
         throw new IllegalArgumentException();
      }
   }

   private static int a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = a(var4, var5);
      var1.setTarget(MethodHandles.insertArguments("a", 0, var4, var5, var7));
      return var7;
   }

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/bU" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (g[var4] != null) {
         return var4;
      }

      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 46;
         case 1 -> 49;
         case 2 -> 4;
         case 3 -> 5;
         case 4 -> 10;
         case 5 -> 58;
         case 6 -> 9;
         case 7 -> 14;
         case 8 -> 25;
         case 9 -> 2;
         case 10 -> 35;
         case 11 -> 44;
         case 12 -> 51;
         case 13 -> 55;
         case 14 -> 47;
         case 15 -> 48;
         case 16 -> 18;
         case 17 -> 56;
         case 18 -> 27;
         case 19 -> 52;
         case 20 -> 42;
         case 21 -> 8;
         case 22 -> 13;
         case 23 -> 21;
         case 24 -> 41;
         case 25 -> 20;
         case 26 -> 3;
         case 27 -> 33;
         case 28 -> 37;
         case 29 -> 7;
         case 30 -> 22;
         case 31 -> 29;
         case 32 -> 23;
         case 33 -> 45;
         case 34 -> 16;
         case 35 -> 36;
         case 36 -> 50;
         case 37 -> 32;
         case 38 -> 31;
         case 39 -> 38;
         case 40 -> 19;
         case 41 -> 63;
         case 42 -> 12;
         case 43 -> 53;
         case 44 -> 57;
         case 45 -> 15;
         case 46 -> 34;
         case 47 -> 11;
         case 48 -> 24;
         case 49 -> 39;
         case 50 -> 54;
         case 51 -> 17;
         case 52 -> 59;
         case 53 -> 40;
         case 54 -> 26;
         case 55 -> 62;
         case 56 -> 1;
         case 57 -> 43;
         case 58 -> 61;
         case 59 -> 60;
         case 60 -> 0;
         case 61 -> 6;
         case 62 -> 30;
         default -> 28;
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

      g[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      f[0] = "\u0000]z\u000fG";
      f[1] = "rP\u0015k";
      f[2] = "d{{\u0001";
      f[3] = "gX\u001b#";
      f[4] = "\u0013\"\u000b";
      f[5] = double.class;
      g[5] = "java/lang/Double";
      f[6] = "\ni&y";
      f[7] = "IO";
      f[8] = "G{\u001f\u0005\u0017\u0006Lt\u000eJp\u0006A\u007f\u000e\u0005U+_}\u001c\t\\\u0004Y_\u0011\u0007\\\u001aYs\u0006\n";
      f[9] = "w\u001eQ$\u0012i\u0002>Z+\u0003&c0Q \u0007|\u0017";
      f[10] = "]G*&MK=";
      f[11] = "\u0005QmD|\u0014pqfKm[\u0011\u007fm@i\u0001e";
      f[12] = "],\u007ftQ\u0017(\ft{@XI\u0002\u007fpD\u0002=";
      f[13] = "I[9\u001d";
      f[14] = boolean.class;
      g[14] = "java/lang/Boolean";
      f[15] = void.class;
      g[15] = "java/lang/Void";
      f[16] = "\u00161";
      f[17] = int.class;
      g[17] = "java/lang/Integer";
      f[18] = "H\u0000\u0013P,l= \u0018_=#\\.\u0013T9y(";
      f[19] = "y&";
      f[20] = "zr";
      f[21] = ",L";
      f[22] = "S\u001f";
      f[23] = long.class;
      g[23] = "java/lang/Long";
      f[24] = "LPnzsb9peub-X~n~fw,";
      f[25] = ":5";
      f[26] = "\u001b\u0017\u001e\u001d03n7\u0015\u0012!|\u000f9\u001e\u0019%&{";
      f[27] = "F0f\u001e";
      f[28] = "p?";
      f[29] = ",F!\b\u007f\"Yf*\u0007nm8h!\fj7L";
      f[30] = ")i";
      f[31] = "_E}9Et*ev6T;Kk}=Pa?";
      f[32] = ",\u0003";
      f[33] = "\r3";
      f[34] = "\"zHZl#WZCU}l6TH^y6B";
      f[35] = "oU\nneJ\u001au\u0001at\u0005{{\njp_\u000f";
      f[36] = "vn";
      f[37] = "&r_i\t5-}N&h;&vJ|";
      f[38] = "{l\u000e^\u007f\n+a\u0012@\u0000\u0007@<\u001c\u0004eU%l]\u0004jh{wQ\\=\r+6QS\u0000S0:\t\u0004e\u0003q:\u00069";
      f[39] = "]tT+<{\u000fi\u0003>\u0007\u0019djB:<+Yc\nhmG\u001c6\u0003:|w\u00154\u000e'\u0007";
      f[40] = "\u001b+){\"\r\u0011!gtI\t*~g$v\u0015I,it7qC {5(\u0000G=x-I";
      f[41] = "%\rN#w<w\u0010\u00196L~\u001c\u0013X2wl!\u001a\u0010`&\u0000dO\u0019270mM\u0014/L";
      f[42] = "T~,\u0004\u0007]\u0006c{\u0011<\u001em`:\u0015\u0007\rPirGVaRkz\u0007L\u001a\u0003v3\t<";
      f[43] = "?cU/a\u0001m~\u0002:Z~\u0006}C>aQ;t\u000bl0==j\u000e6gXm+\u000e9Z";
      f[44] = "kJ\u001f`\u0002H9WHu9(R\\CmI\u001f8LCq\u0004tiCDy\u0004\u00119\u0002Dv9O\"\u000e\u001c!\\\u001fc\u000e\u0013\u001c\u0002\u0004oVDyREoYy";
      f[45] = "a\ff\u0014\u001aC2\u0019x+\u007f,a\ff\u0014\u001aC2\u0019x+";
      f[46] = "\rqx*\u0006\u0006\u0007{6%m\u001a<$6uR\u001e_v8%\u0013z";
      f[47] = "T]H D\u001b^W\u0006//.e\b\u0006\u007f\u0010\u0003\u0006Z\b/Qg";
      f[48] = "Sk`\u0006<.\u0000~~9fA\u0005veTdx\u0014 pR\u0006z\u001e&d\u0004c*_&k9";
      f[49] = "[N)\u001bh9E\u000e&\u001b\t!9\u0012>\u0019v1FM6\u00017";
      f[50] = "T}c\u000fXU\u0007h}0\":T}c\u000fXU\u0007h}";
      f[51] = "3u\\\b:G``B7~u\u000e>M\ne\u0015kn\f\nj(";
      f[52] = "\u0019o\u0011*\n#KrF?1v +\f2L'\\q\u001b'Z\u001f\u001dm\u0013+\tcGz\u0006=1";
      f[53] = "8r0A\f)jogT7W\u00016&\\\b/ne3B7(qji\u0007X{dtV\u0000Gt>19SRj\u000114\rO.8e$YI\u0015<{7\u0002\rzon)=";
      f[54] = "97=\u0018j_j\"#'.\u0001\u0004|,\u001a5\ra,m\u001a:0";
      f[55] = "QrU#\u0018?\u0003o\u00026#|hlC2\u0018oUe\u000b`I\u0003\u00100\u00022X3\u00192\u000f/#";
      f[56] = "d\u001a\"\u0003\u0002w7\u000f<<]\u0018`R(RA\u007f9\u000ez\u00028%)\u000b|\u0006Wv<\u0015C";
      f[57] = "/<yFdl}!.S_\f\u0016\"oWd<++'\u00055Pn~.W$`g|#J_";
      f[58] = "\u0000O\r!\b^RRZ43&9NPl^\u0019\tGRaCbA\rZ0HRH\u000fW-3X[\u0006\u0013f\n\fKR\u0015]KY\b[\u0010mB[\u0005Fk";
      f[59] = "]<\n4\u007f\u0007\u000f!]!Dudx\u001c){\u0001\u000b+\t7D\u0006\u0014$Sr+U\u0001:lr&\u000b\u001c~U&6_\u001aEQ8%\u0004^*\u0002-;;";
      f[60] = "H\"=\u0005oz\bubX\u001e9t!p\u0005a8\u000b~x\u001d A";
      f[61] = "bDk\fQA1Qu3\u0015c_\u000fz\u000e\u000e\u0013:_;\u000e\u0001.";
      f[62] = "z\u001cn6w\u000f)\tp\t3\u0011GW\u007f4(]\"\u0007>4'`";
      f[63] = "\u0004}>{\u000e\u0003V`in5[=c(j\u000eS\u0000j`8_?\u0006teb\bZV5em5";
      f[64] = "\u0006W\u000bFgUUB\u0015y/:C\u001c[\u0014&\nJ\u001eV\t]";
      f[65] = "io~k!\u001a:z`TEum't:b\u00124{&j\u001b";
      f[66] = "IO\u0001x\u0000\u001e\u001bRVm;YpQ\u0017i\u0000NMX_;Q\"KFZa\u0006G\u001b\u0007Zn;";
      f[67] = "\u0015>\u0013/:\u001eG#D:\u0001F, \u0005>:N\u0011)Mlk\"T|D>z\u0012]~I#\u0001";
      f[68] = "TZ}vEU\u0014\r\"+4)hY0vK\u0017\u0017\u00068n\nn\u0001S,lU\u001f\u0005N/t4";
      f[69] = "$X<Z2kvEkO\t\u0018\u001dF*K2; Ob\u0019cW&QgC42v\u0010gL\t";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, bU.class.getClassLoader());
            f[var4] = var5;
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
            var12 = b(2668594578562799L, 0L);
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
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = g[var4];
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
            f[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(2668594578562799L, 0L);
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
                  f[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(2668594578562799L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 't' && var8 != 'W' && var8 != 220 && var8 != 'q') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'p') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 254) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 't') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'W') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 220) {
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

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/bU" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
