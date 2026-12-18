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

public class nZ {
   private float[] J = new float[0];
   private float[] h = new float[0];
   private float[] O = new float[0];
   private boolean[] f = new boolean[0];
   private float[] m = new float[0];
   private static String[] c;
   private static final long a = odd.UW(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[9];
   private static final String[] d = new String[9];

   void r(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 1
      // 01: dup
      // 02: bipush 1
      // 03: aaload
      // 04: checkcast java/lang/Integer
      // 07: invokevirtual java/lang/Integer.intValue ()I
      // 0a: istore 2
      // 0b: dup
      // 0c: bipush 0
      // 0d: aaload
      // 0e: checkcast java/lang/Long
      // 11: invokevirtual java/lang/Long.longValue ()J
      // 14: lstore 3
      // 15: pop
      // 16: getstatic a/nZ.a J
      // 19: lload 3
      // 1a: lxor
      // 1b: lstore 3
      // 1c: ldc2_w -272883198468020383
      // 1f: lload 3
      // 20: invokedynamic è (JJ)[Ljava/lang/String; bsm=a/nZ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25: astore 5
      // 27: aload 0
      // 28: aload 5
      // 2a: ifnull 6c
      // 2d: getfield a/nZ.J [F
      // 30: arraylength
      // 31: iload 2
      // 32: if_icmpge 72
      // 35: goto 42
      // 38: ldc2_w -272790773339412701
      // 3b: lload 3
      // 3c: invokedynamic è (Ljava/lang/Object;JJ)La/Pl; bsm=a/nZ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41: athrow
      // 42: aload 0
      // 43: iload 2
      // 44: newarray 6
      // 46: putfield a/nZ.J [F
      // 49: aload 0
      // 4a: iload 2
      // 4b: newarray 6
      // 4d: putfield a/nZ.h [F
      // 50: aload 0
      // 51: iload 2
      // 52: newarray 6
      // 54: putfield a/nZ.O [F
      // 57: aload 0
      // 58: iload 2
      // 59: newarray 4
      // 5b: putfield a/nZ.f [Z
      // 5e: aload 0
      // 5f: goto 6c
      // 62: ldc2_w -272790773339412701
      // 65: lload 3
      // 66: invokedynamic è (Ljava/lang/Object;JJ)La/Pl; bsm=a/nZ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6b: athrow
      // 6c: iload 2
      // 6d: newarray 6
      // 6f: putfield a/nZ.m [F
      // 72: return
      // try (22 -> 29): 30 a/Pl
      // try (25 -> 51): 52 a/Pl
   }

   void a(Object[] var1) {
      float var5 = (Float)var1[3];
      float var3 = (Float)var1[1];
      int var2 = (Integer)var1[0];
      float var4 = (Float)var1[2];
      this.J[var2] = var3;
      this.h[var2] = var4;
      this.O[var2] = var5;
   }

   float L(Object[] var1) {
      int var2 = (Integer)var1[0];
      return this.m[var2];
   }

   void w(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 3
      // 003: aaload
      // 004: checkcast java/lang/Integer
      // 007: invokevirtual java/lang/Integer.intValue ()I
      // 00a: istore 3
      // 00b: dup
      // 00c: bipush 1
      // 00d: aaload
      // 00e: checkcast java/lang/Integer
      // 011: invokevirtual java/lang/Integer.intValue ()I
      // 014: istore 6
      // 016: dup
      // 017: bipush 2
      // 018: aaload
      // 019: checkcast java/lang/Long
      // 01c: invokevirtual java/lang/Long.longValue ()J
      // 01f: lstore 4
      // 021: dup
      // 022: bipush 0
      // 023: aaload
      // 024: checkcast java/lang/Float
      // 027: invokevirtual java/lang/Float.floatValue ()F
      // 02a: fstore 2
      // 02b: pop
      // 02c: getstatic a/nZ.a J
      // 02f: lload 4
      // 031: lxor
      // 032: lstore 4
      // 034: ldc2_w -4228349520900186618
      // 037: lload 4
      // 039: invokedynamic è (JJ)[Ljava/lang/String; bsm=a/nZ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03e: iload 6
      // 040: istore 8
      // 042: astore 7
      // 044: iload 8
      // 046: iload 3
      // 047: if_icmpge 07d
      // 04a: aload 0
      // 04b: getfield a/nZ.f [Z
      // 04e: iload 8
      // 050: aload 0
      // 051: getfield a/nZ.J [F
      // 054: iload 8
      // 056: faload
      // 057: fconst_0
      // 058: fcmpg
      // 059: aload 7
      // 05b: ifnull 070
      // 05e: ifgt 073
      // 061: goto 06f
      // 064: ldc2_w -4228389038170530236
      // 067: lload 4
      // 069: invokedynamic è (Ljava/lang/Object;JJ)La/Pl; bsm=a/nZ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06e: athrow
      // 06f: bipush 1
      // 070: goto 074
      // 073: bipush 0
      // 074: bastore
      // 075: aload 7
      // 077: iinc 8 1
      // 07a: ifnonnull 044
      // 07d: fload 2
      // 07e: fstore 8
      // 080: fconst_0
      // 081: fstore 9
      // 083: iload 6
      // 085: istore 10
      // 087: iload 10
      // 089: iload 3
      // 08a: if_icmpge 126
      // 08d: aload 0
      // 08e: aload 7
      // 090: ifnull 0f1
      // 093: getfield a/nZ.J [F
      // 096: iload 10
      // 098: faload
      // 099: fconst_0
      // 09a: lconst_1
      // 09b: lload 4
      // 09d: lcmp
      // 09e: ifgt 143
      // 0a1: aload 7
      // 0a3: ifnull 143
      // 0a6: goto 0b4
      // 0a9: ldc2_w -4228389038170530236
      // 0ac: lload 4
      // 0ae: invokedynamic è (Ljava/lang/Object;JJ)La/Pl; bsm=a/nZ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b3: athrow
      // 0b4: fcmpg
      // 0b5: ifgt 0e2
      // 0b8: goto 0c6
      // 0bb: ldc2_w -4228389038170530236
      // 0be: lload 4
      // 0c0: invokedynamic è (Ljava/lang/Object;JJ)La/Pl; bsm=a/nZ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c5: athrow
      // 0c6: aload 7
      // 0c8: lload 4
      // 0ca: ldc2_w 2508777920985374063
      // 0cd: lcmp
      // 0ce: ifgt 123
      // 0d1: ifnonnull 11e
      // 0d4: goto 0e2
      // 0d7: ldc2_w -4228389038170530236
      // 0da: lload 4
      // 0dc: invokedynamic è (Ljava/lang/Object;JJ)La/Pl; bsm=a/nZ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e1: athrow
      // 0e2: aload 0
      // 0e3: goto 0f1
      // 0e6: ldc2_w -4228389038170530236
      // 0e9: lload 4
      // 0eb: invokedynamic è (Ljava/lang/Object;JJ)La/Pl; bsm=a/nZ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f0: athrow
      // 0f1: getfield a/nZ.f [Z
      // 0f4: iload 10
      // 0f6: baload
      // 0f7: ifeq 112
      // 0fa: fload 8
      // 0fc: aload 0
      // 0fd: getfield a/nZ.m [F
      // 100: iload 10
      // 102: faload
      // 103: fsub
      // 104: fstore 8
      // 106: lload 4
      // 108: lconst_1
      // 109: lcmp
      // 10a: ifle 121
      // 10d: aload 7
      // 10f: ifnonnull 11e
      // 112: fload 9
      // 114: aload 0
      // 115: getfield a/nZ.J [F
      // 118: iload 10
      // 11a: faload
      // 11b: fadd
      // 11c: fstore 9
      // 11e: iinc 10 1
      // 121: aload 7
      // 123: ifnonnull 087
      // 126: lconst_0
      // 127: lload 4
      // 129: lcmp
      // 12a: ifge 08d
      // 12d: fload 9
      // 12f: aload 7
      // 131: ifnull 154
      // 134: fconst_0
      // 135: goto 143
      // 138: ldc2_w -4228389038170530236
      // 13b: lload 4
      // 13d: invokedynamic è (Ljava/lang/Object;JJ)La/Pl; bsm=a/nZ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 142: athrow
      // 143: fcmpg
      // 144: ifgt 153
      // 147: return
      // 148: ldc2_w -4228389038170530236
      // 14b: lload 4
      // 14d: invokedynamic è (Ljava/lang/Object;JJ)La/Pl; bsm=a/nZ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 152: athrow
      // 153: fconst_0
      // 154: fstore 10
      // 156: iload 6
      // 158: istore 11
      // 15a: iload 11
      // 15c: iload 3
      // 15d: if_icmpge 1c0
      // 160: aload 7
      // 162: ifnull 1e2
      // 165: aload 0
      // 166: goto 174
      // 169: ldc2_w -4228389038170530236
      // 16c: lload 4
      // 16e: invokedynamic è (Ljava/lang/Object;JJ)La/Pl; bsm=a/nZ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 173: athrow
      // 174: getfield a/nZ.f [Z
      // 177: iload 11
      // 179: baload
      // 17a: ifne 1b8
      // 17d: fload 8
      // 17f: aload 0
      // 180: getfield a/nZ.J [F
      // 183: iload 11
      // 185: faload
      // 186: fmul
      // 187: fload 9
      // 189: fdiv
      // 18a: fstore 12
      // 18c: aload 0
      // 18d: getfield a/nZ.m [F
      // 190: iload 11
      // 192: fload 12
      // 194: aload 0
      // 195: getfield a/nZ.h [F
      // 198: iload 11
      // 19a: faload
      // 19b: invokestatic java/lang/Math.max (FF)F
      // 19e: aload 0
      // 19f: getfield a/nZ.O [F
      // 1a2: iload 11
      // 1a4: faload
      // 1a5: invokestatic java/lang/Math.min (FF)F
      // 1a8: fastore
      // 1a9: fload 10
      // 1ab: aload 0
      // 1ac: getfield a/nZ.m [F
      // 1af: iload 11
      // 1b1: faload
      // 1b2: fload 12
      // 1b4: fsub
      // 1b5: fadd
      // 1b6: fstore 10
      // 1b8: iinc 11 1
      // 1bb: aload 7
      // 1bd: ifnonnull 15a
      // 1c0: fload 10
      // 1c2: lconst_1
      // 1c3: lload 4
      // 1c5: lcmp
      // 1c6: ifgt 081
      // 1c9: fconst_0
      // 1ca: fcmpl
      // 1cb: aload 7
      // 1cd: ifnull 1e4
      // 1d0: ifne 1e2
      // 1d3: goto 1e1
      // 1d6: ldc2_w -4228389038170530236
      // 1d9: lload 4
      // 1db: invokedynamic è (Ljava/lang/Object;JJ)La/Pl; bsm=a/nZ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e0: athrow
      // 1e1: return
      // 1e2: iload 6
      // 1e4: istore 11
      // 1e6: iload 11
      // 1e8: iload 3
      // 1e9: if_icmpge 2a7
      // 1ec: aload 0
      // 1ed: aload 7
      // 1ef: ifnull 174
      // 1f2: getfield a/nZ.f [Z
      // 1f5: lload 4
      // 1f7: lconst_1
      // 1f8: lcmp
      // 1f9: ifle 177
      // 1fc: iload 11
      // 1fe: baload
      // 1ff: ifne 29f
      // 202: fload 8
      // 204: aload 0
      // 205: getfield a/nZ.J [F
      // 208: iload 11
      // 20a: faload
      // 20b: fmul
      // 20c: fload 9
      // 20e: fdiv
      // 20f: fstore 12
      // 211: aload 0
      // 212: getfield a/nZ.f [Z
      // 215: iload 11
      // 217: fload 10
      // 219: lload 4
      // 21b: lconst_1
      // 21c: lcmp
      // 21d: iflt 280
      // 220: aload 7
      // 222: ifnull 280
      // 225: fconst_0
      // 226: fcmpl
      // 227: ifle 279
      // 22a: goto 238
      // 22d: ldc2_w -4228389038170530236
      // 230: lload 4
      // 232: invokedynamic è (Ljava/lang/Object;JJ)La/Pl; bsm=a/nZ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 237: athrow
      // 238: aload 0
      // 239: getfield a/nZ.m [F
      // 23c: iload 11
      // 23e: faload
      // 23f: fload 12
      // 241: fcmpl
      // 242: aload 7
      // 244: ifnull 276
      // 247: goto 255
      // 24a: ldc2_w -4228389038170530236
      // 24d: lload 4
      // 24f: invokedynamic è (Ljava/lang/Object;JJ)La/Pl; bsm=a/nZ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 254: athrow
      // 255: ifle 275
      // 258: goto 266
      // 25b: ldc2_w -4228389038170530236
      // 25e: lload 4
      // 260: invokedynamic è (Ljava/lang/Object;JJ)La/Pl; bsm=a/nZ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 265: athrow
      // 266: bipush 1
      // 267: goto 29e
      // 26a: ldc2_w -4228389038170530236
      // 26d: lload 4
      // 26f: invokedynamic è (Ljava/lang/Object;JJ)La/Pl; bsm=a/nZ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 274: athrow
      // 275: bipush 0
      // 276: goto 29e
      // 279: aload 0
      // 27a: getfield a/nZ.m [F
      // 27d: iload 11
      // 27f: faload
      // 280: fload 12
      // 282: fcmpg
      // 283: aload 7
      // 285: ifnull 29a
      // 288: ifge 29d
      // 28b: goto 299
      // 28e: ldc2_w -4228389038170530236
      // 291: lload 4
      // 293: invokedynamic è (Ljava/lang/Object;JJ)La/Pl; bsm=a/nZ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 298: athrow
      // 299: bipush 1
      // 29a: goto 29e
      // 29d: bipush 0
      // 29e: bastore
      // 29f: iinc 11 1
      // 2a2: aload 7
      // 2a4: ifnonnull 1e6
      // 2a7: lload 4
      // 2a9: lconst_1
      // 2aa: lcmp
      // 2ab: ifle 1bb
      // 2ae: goto 07d
      // try (39 -> 51): 52 a/Pl
      // try (72 -> 85): 86 a/Pl
      // try (75 -> 92): 93 a/Pl
      // try (90 -> 103): 104 a/Pl
      // try (97 -> 109): 110 a/Pl
      // try (141 -> 149): 150 a/Pl
      // try (154 -> 157): 157 a/Pl
      // try (168 -> 171): 172 a/Pl
      // try (216 -> 226): 227 a/Pl
      // try (257 -> 270): 271 a/Pl
      // try (267 -> 283): 284 a/Pl
      // try (275 -> 289): 290 a/Pl
      // try (288 -> 296): 296 a/Pl
      // try (306 -> 311): 312 a/Pl
   }

   public static void o(String[] var0) {
      c = var0;
   }

   public static String[] s() {
      return c;
   }

   static {
      long var0 = a ^ 61134095388364L;
      a();
      if (a<"è">(8728492740382532214L, var0) == null) {
         a<"è">(new String[3], 8728623361811385654L, var0);
      }
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (d[var4] != null) {
         return var4;
      }

      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 13;
         case 1 -> 61;
         case 2 -> 45;
         case 3 -> 63;
         case 4 -> 39;
         case 5 -> 38;
         case 6 -> 24;
         case 7 -> 18;
         case 8 -> 27;
         case 9 -> 54;
         case 10 -> 49;
         case 11 -> 33;
         case 12 -> 10;
         case 13 -> 0;
         case 14 -> 59;
         case 15 -> 37;
         case 16 -> 22;
         case 17 -> 57;
         case 18 -> 35;
         case 19 -> 42;
         case 20 -> 2;
         case 21 -> 5;
         case 22 -> 26;
         case 23 -> 28;
         case 24 -> 46;
         case 25 -> 30;
         case 26 -> 6;
         case 27 -> 34;
         case 28 -> 44;
         case 29 -> 40;
         case 30 -> 60;
         case 31 -> 32;
         case 32 -> 25;
         case 33 -> 52;
         case 34 -> 56;
         case 35 -> 51;
         case 36 -> 7;
         case 37 -> 55;
         case 38 -> 43;
         case 39 -> 58;
         case 40 -> 47;
         case 41 -> 48;
         case 42 -> 12;
         case 43 -> 17;
         case 44 -> 20;
         case 45 -> 8;
         case 46 -> 31;
         case 47 -> 1;
         case 48 -> 36;
         case 49 -> 11;
         case 50 -> 29;
         case 51 -> 9;
         case 52 -> 14;
         case 53 -> 50;
         case 54 -> 53;
         case 55 -> 23;
         case 56 -> 41;
         case 57 -> 21;
         case 58 -> 4;
         case 59 -> 62;
         case 60 -> 15;
         case 61 -> 16;
         case 62 -> 3;
         default -> 19;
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

      d[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      b[0] = "\u001cw\r\u0000";
      b[1] = "\u0010,o+{\u0011e\fd$j^\u0018\u0014w#c\u0017p";
      b[2] = ":<dh";
      b[3] = "7bW5,oBB\\:= ?ZO=4iW";
      b[4] = void.class;
      d[4] = "java/lang/Void";
      b[5] = "Ol,5\u0004qDc=ze\u007fOh9 ";
      b[6] = "\u0003\u0014(es\u0010\u000e\u000f/\u001ct/_\u0006uqiF\u001fViz\u000f";
      b[7] = "e\n7SW6h\u00110*B\t:\tbPWbsI9\u0013+0|\u001dsV@y<F0*";
      b[8] = "\u0015k\u0011aYl\u0018p\u0016\u0018BSIyLuC:\t)P~%hL/K|Ab\u0013}@\u0018";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(d[var4], false, nZ.class.getClassLoader());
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

      String var6 = d[var4];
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
            var12 = b(389895805774923L, 0L);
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

      String var6 = d[var4];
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
            var23 = b(389895805774923L, 0L);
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
            var23 = b(389895805774923L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 162 && var8 != 203 && var8 != 206 && var8 != 201) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 250) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 232) {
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
            } else if (var8 == 203) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 206) {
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
         throw new RuntimeException("a/nZ" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
