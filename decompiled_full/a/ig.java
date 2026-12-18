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

public class ig {
   private static String[] L;
   private static final long a = odd.Jb(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[9];
   private static final String[] c = new String[9];

   static Object f(Object[] param0) {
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
      // 008: checkcast java/lang/Long
      // 00b: invokevirtual java/lang/Long.longValue ()J
      // 00e: lstore 1
      // 00f: pop
      // 010: getstatic a/ig.a J
      // 013: lload 1
      // 014: lxor
      // 015: lstore 1
      // 016: ldc2_w -5558414842978643021
      // 019: lload 1
      // 01a: invokedynamic ñ (JJ)[Ljava/lang/String; bsm=a/ig.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01f: astore 4
      // 021: aload 3
      // 022: aload 4
      // 024: ifnonnull 1ea
      // 027: instanceof java/lang/Byte
      // 02a: ifne 1dc
      // 02d: goto 03a
      // 030: ldc2_w -5557593370293949649
      // 033: lload 1
      // 034: invokedynamic ñ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/ig.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 039: athrow
      // 03a: aload 3
      // 03b: aload 4
      // 03d: ifnonnull 1ea
      // 040: goto 04d
      // 043: ldc2_w -5557593370293949649
      // 046: lload 1
      // 047: invokedynamic ñ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/ig.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04c: athrow
      // 04d: instanceof java/lang/Short
      // 050: ifne 1dc
      // 053: goto 060
      // 056: ldc2_w -5557593370293949649
      // 059: lload 1
      // 05a: invokedynamic ñ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/ig.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05f: athrow
      // 060: aload 3
      // 061: aload 4
      // 063: ifnonnull 1ea
      // 066: goto 073
      // 069: ldc2_w -5557593370293949649
      // 06c: lload 1
      // 06d: invokedynamic ñ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/ig.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 072: athrow
      // 073: instanceof java/lang/Integer
      // 076: ifne 1dc
      // 079: goto 086
      // 07c: ldc2_w -5557593370293949649
      // 07f: lload 1
      // 080: invokedynamic ñ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/ig.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 085: athrow
      // 086: aload 3
      // 087: aload 4
      // 089: ifnonnull 1ea
      // 08c: goto 099
      // 08f: ldc2_w -5557593370293949649
      // 092: lload 1
      // 093: invokedynamic ñ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/ig.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 098: athrow
      // 099: instanceof java/lang/Long
      // 09c: ifne 1dc
      // 09f: goto 0ac
      // 0a2: ldc2_w -5557593370293949649
      // 0a5: lload 1
      // 0a6: invokedynamic ñ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/ig.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ab: athrow
      // 0ac: aload 3
      // 0ad: aload 4
      // 0af: ifnonnull 1ea
      // 0b2: goto 0bf
      // 0b5: ldc2_w -5557593370293949649
      // 0b8: lload 1
      // 0b9: invokedynamic ñ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/ig.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0be: athrow
      // 0bf: instanceof java/lang/Float
      // 0c2: ifne 1dc
      // 0c5: goto 0d2
      // 0c8: ldc2_w -5557593370293949649
      // 0cb: lload 1
      // 0cc: invokedynamic ñ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/ig.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d1: athrow
      // 0d2: aload 3
      // 0d3: aload 4
      // 0d5: ifnonnull 1ea
      // 0d8: goto 0e5
      // 0db: ldc2_w -5557593370293949649
      // 0de: lload 1
      // 0df: invokedynamic ñ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/ig.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e4: athrow
      // 0e5: instanceof java/lang/Double
      // 0e8: ifne 1dc
      // 0eb: goto 0f8
      // 0ee: ldc2_w -5557593370293949649
      // 0f1: lload 1
      // 0f2: invokedynamic ñ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/ig.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f7: athrow
      // 0f8: aload 3
      // 0f9: aload 4
      // 0fb: ifnonnull 1ea
      // 0fe: goto 10b
      // 101: ldc2_w -5557593370293949649
      // 104: lload 1
      // 105: invokedynamic ñ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/ig.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10a: athrow
      // 10b: instanceof java/lang/String
      // 10e: ifne 1dc
      // 111: goto 11e
      // 114: ldc2_w -5557593370293949649
      // 117: lload 1
      // 118: invokedynamic ñ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/ig.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11d: athrow
      // 11e: aload 3
      // 11f: aload 4
      // 121: ifnonnull 1ea
      // 124: goto 131
      // 127: ldc2_w -5557593370293949649
      // 12a: lload 1
      // 12b: invokedynamic ñ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/ig.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 130: athrow
      // 131: instanceof [B
      // 134: ifne 1dc
      // 137: goto 144
      // 13a: ldc2_w -5557593370293949649
      // 13d: lload 1
      // 13e: invokedynamic ñ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/ig.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 143: athrow
      // 144: aload 3
      // 145: aload 4
      // 147: ifnonnull 1ea
      // 14a: goto 157
      // 14d: ldc2_w -5557593370293949649
      // 150: lload 1
      // 151: invokedynamic ñ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/ig.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 156: athrow
      // 157: instanceof [I
      // 15a: ifne 1dc
      // 15d: goto 16a
      // 160: ldc2_w -5557593370293949649
      // 163: lload 1
      // 164: invokedynamic ñ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/ig.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 169: athrow
      // 16a: aload 3
      // 16b: aload 4
      // 16d: ifnonnull 1ea
      // 170: goto 17d
      // 173: ldc2_w -5557593370293949649
      // 176: lload 1
      // 177: invokedynamic ñ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/ig.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17c: athrow
      // 17d: instanceof [J
      // 180: ifne 1dc
      // 183: goto 190
      // 186: ldc2_w -5557593370293949649
      // 189: lload 1
      // 18a: invokedynamic ñ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/ig.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18f: athrow
      // 190: aload 3
      // 191: aload 4
      // 193: ifnonnull 1ea
      // 196: goto 1a3
      // 199: ldc2_w -5557593370293949649
      // 19c: lload 1
      // 19d: invokedynamic ñ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/ig.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a2: athrow
      // 1a3: instanceof a/CuJ
      // 1a6: ifne 1dc
      // 1a9: goto 1b6
      // 1ac: ldc2_w -5557593370293949649
      // 1af: lload 1
      // 1b0: invokedynamic ñ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/ig.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b5: athrow
      // 1b6: aload 3
      // 1b7: aload 4
      // 1b9: ifnonnull 1ea
      // 1bc: goto 1c9
      // 1bf: ldc2_w -5557593370293949649
      // 1c2: lload 1
      // 1c3: invokedynamic ñ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/ig.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c8: athrow
      // 1c9: instanceof a/sG
      // 1cc: ifeq 1eb
      // 1cf: goto 1dc
      // 1d2: ldc2_w -5557593370293949649
      // 1d5: lload 1
      // 1d6: invokedynamic ñ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/ig.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1db: athrow
      // 1dc: aload 3
      // 1dd: goto 1ea
      // 1e0: ldc2_w -5557593370293949649
      // 1e3: lload 1
      // 1e4: invokedynamic ñ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/ig.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e9: athrow
      // 1ea: areturn
      // 1eb: new java/lang/IllegalArgumentException
      // 1ee: dup
      // 1ef: aconst_null
      // 1f0: aload 3
      // 1f1: ifnonnull 202
      // 1f4: aconst_null
      // 1f5: goto 209
      // 1f8: ldc2_w -5557593370293949649
      // 1fb: lload 1
      // 1fc: invokedynamic ñ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/ig.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 201: athrow
      // 202: aload 3
      // 203: invokevirtual java/lang/Object.getClass ()Ljava/lang/Class;
      // 206: invokevirtual java/lang/Class.getName ()Ljava/lang/String;
      // 209: pop
      // 20a: pop
      // 20b: aconst_null
      // 20c: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 20f: athrow
      // try (20 -> 25): 26 java/lang/IllegalArgumentException
      // try (23 -> 33): 34 java/lang/IllegalArgumentException
      // try (30 -> 40): 41 java/lang/IllegalArgumentException
      // try (38 -> 48): 49 java/lang/IllegalArgumentException
      // try (45 -> 55): 56 java/lang/IllegalArgumentException
      // try (53 -> 63): 64 java/lang/IllegalArgumentException
      // try (60 -> 70): 71 java/lang/IllegalArgumentException
      // try (68 -> 78): 79 java/lang/IllegalArgumentException
      // try (75 -> 85): 86 java/lang/IllegalArgumentException
      // try (83 -> 93): 94 java/lang/IllegalArgumentException
      // try (90 -> 100): 101 java/lang/IllegalArgumentException
      // try (98 -> 108): 109 java/lang/IllegalArgumentException
      // try (105 -> 115): 116 java/lang/IllegalArgumentException
      // try (113 -> 123): 124 java/lang/IllegalArgumentException
      // try (120 -> 130): 131 java/lang/IllegalArgumentException
      // try (128 -> 138): 139 java/lang/IllegalArgumentException
      // try (135 -> 145): 146 java/lang/IllegalArgumentException
      // try (143 -> 153): 154 java/lang/IllegalArgumentException
      // try (150 -> 160): 161 java/lang/IllegalArgumentException
      // try (158 -> 168): 169 java/lang/IllegalArgumentException
      // try (165 -> 175): 176 java/lang/IllegalArgumentException
      // try (173 -> 183): 184 java/lang/IllegalArgumentException
      // try (180 -> 190): 191 java/lang/IllegalArgumentException
      // try (188 -> 196): 197 java/lang/IllegalArgumentException
      // try (202 -> 209): 209 java/lang/IllegalArgumentException
   }

   public static void l(String[] var0) {
      L = var0;
   }

   public static String[] G() {
      return L;
   }

   static {
      long var0 = a ^ 98518194225162L;
      a();
      if (a<"ñ">(-2244893453107953225L, var0) != null) {
         a<"ñ">(new String[5], -2244818590704734527L, var0);
      }
   }

   private static IllegalArgumentException a(IllegalArgumentException var0) {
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
         case 0 -> 40;
         case 1 -> 39;
         case 2 -> 47;
         case 3 -> 3;
         case 4 -> 49;
         case 5 -> 10;
         case 6 -> 8;
         case 7 -> 18;
         case 8 -> 41;
         case 9 -> 9;
         case 10 -> 11;
         case 11 -> 34;
         case 12 -> 33;
         case 13 -> 21;
         case 14 -> 53;
         case 15 -> 46;
         case 16 -> 55;
         case 17 -> 7;
         case 18 -> 57;
         case 19 -> 15;
         case 20 -> 37;
         case 21 -> 58;
         case 22 -> 35;
         case 23 -> 56;
         case 24 -> 63;
         case 25 -> 29;
         case 26 -> 12;
         case 27 -> 14;
         case 28 -> 60;
         case 29 -> 24;
         case 30 -> 2;
         case 31 -> 22;
         case 32 -> 13;
         case 33 -> 6;
         case 34 -> 52;
         case 35 -> 27;
         case 36 -> 44;
         case 37 -> 45;
         case 38 -> 36;
         case 39 -> 50;
         case 40 -> 26;
         case 41 -> 23;
         case 42 -> 19;
         case 43 -> 62;
         case 44 -> 48;
         case 45 -> 54;
         case 46 -> 38;
         case 47 -> 0;
         case 48 -> 42;
         case 49 -> 30;
         case 50 -> 61;
         case 51 -> 5;
         case 52 -> 59;
         case 53 -> 1;
         case 54 -> 32;
         case 55 -> 31;
         case 56 -> 43;
         case 57 -> 25;
         case 58 -> 28;
         case 59 -> 51;
         case 60 -> 4;
         case 61 -> 17;
         case 62 -> 16;
         default -> 20;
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
      b[0] = "3\u00149R";
      b[1] = "'~]&\fzR^V)\u001d5/FE.\u0014|G";
      b[2] = void.class;
      c[2] = "java/lang/Void";
      b[3] = "\u0013J#{q5fj(t`z\u001br;si3s";
      b[4] = "e\u000fJj\\\rn\u0000[%;\rc\u000b[j\u001e }\tIf\u0017\u000f{+Dh\u0017\u0011{\u0007Se";
      b[5] = "z\u0006~F(\u0014q\to\tI\u001az\u0002kS";
      b[6] = "\u007fjQR?ir{\u0000/c\u0003uu\u0017O~i~ \u0013E\u0007:5z\u0014^:m\"*\b/";
      b[7] = "\u000b-y^\u00142\u0006<(#cX\u00012?CU2\ng;I,";
      b[8] = "pF/4N_}W~I\u001f5{\u000f\u007fuM\\p\n!xv\u000eyX-r\u001f\u0005|\u0006 I";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, ig.class.getClassLoader());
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
            var12 = b(401284478618118L, 0L);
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
            var23 = b(401284478618118L, 0L);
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
            var23 = b(401284478618118L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 162 && var8 != 220 && var8 != 'q' && var8 != 'U') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'F') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 241) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 162) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 220) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'q') {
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
         throw new RuntimeException("a/ig" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
