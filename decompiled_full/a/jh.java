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
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public non-sealed class jh implements aA {
   private final iO L;
   private N0 m;
   private int T;
   private long c;
   private static final long a = odd.ZN(MethodHandles.lookup().lookupClass());
   private static final long b;
   private static final Object[] d = new Object[30];
   private static final String[] e = new String[30];

   public jh(iO var1) {
      this.L = var1;
   }

   public void i(N0 var1, long var2) {
      long var4 = a ^ 102762936212662L;
      this.m = var1;
      this.T = (int)b;
      this.c = var2;
      int var6 = 0;

      try {
         while (var6 < a<"ü">(this.L, 6434766953907100787L, var4)) {
            a<"ü">(this.L, var6, a<"ü">(var1, 0, var6, 6434560249556198785L, var4), 0.0, 6435392253523498479L, var4);
            var6++;
         }
      } catch (Pl var7) {
         throw a<"J">(var7, 6435503590533838233L, var4);
      }
   }

   public double b(long var1) {
      long var3 = a ^ 10946810107087L;
      return a<"ü">(a<"ü">(this.m, 1239798879199356824L, var3), var1 - this.c, a<"ü">(this.m, 1240513227826532563L, var3), 1239538003327651102L, var3) / 1.0E9;
   }

   @Override
   public boolean l(long param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/jh.a J
      // 003: ldc2_w 41576924428720
      // 006: lxor
      // 007: lstore 3
      // 008: ldc2_w -267039765866832347
      // 00b: lload 3
      // 00c: invokedynamic J (JJ)[Ljava/lang/String; bsm=a/jh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: aload 0
      // 012: getfield a/jh.m La/N0;
      // 015: ldc2_w -267933314550858324
      // 018: lload 3
      // 019: invokedynamic ü (Ljava/lang/Object;JJ)J bsm=a/jh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01e: lstore 6
      // 020: lload 1
      // 021: aload 0
      // 022: getfield a/jh.c J
      // 025: lsub
      // 026: lstore 8
      // 028: astore 5
      // 02a: aload 0
      // 02b: getfield a/jh.m La/N0;
      // 02e: ldc2_w -266967300166448409
      // 031: lload 3
      // 032: invokedynamic ü (Ljava/lang/Object;JJ)La/Cg; bsm=a/jh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 037: astore 10
      // 039: aload 10
      // 03b: lload 8
      // 03d: lload 6
      // 03f: ldc2_w -267083666330353579
      // 042: lload 3
      // 043: invokedynamic ü (Ljava/lang/Object;JJJJ)Z bsm=a/jh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 048: aload 5
      // 04a: ifnull 05e
      // 04d: ifeq 05f
      // 050: goto 05d
      // 053: ldc2_w -267409143415598945
      // 056: lload 3
      // 057: invokedynamic J (Ljava/lang/Object;JJ)La/Pl; bsm=a/jh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05c: athrow
      // 05d: bipush 1
      // 05e: ireturn
      // 05f: lload 8
      // 061: lload 6
      // 063: ldiv
      // 064: lstore 11
      // 066: aload 10
      // 068: lload 11
      // 06a: ldc2_w -267133758259262501
      // 06d: lload 3
      // 06e: invokedynamic ü (Ljava/lang/Object;JJJ)Z bsm=a/jh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 073: istore 13
      // 075: lload 8
      // 077: lload 11
      // 079: lload 6
      // 07b: lmul
      // 07c: lsub
      // 07d: lstore 14
      // 07f: iload 13
      // 081: ifeq 096
      // 084: lload 6
      // 086: lload 14
      // 088: lsub
      // 089: goto 098
      // 08c: ldc2_w -267409143415598945
      // 08f: lload 3
      // 090: invokedynamic J (Ljava/lang/Object;JJ)La/Pl; bsm=a/jh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 095: athrow
      // 096: lload 14
      // 098: lstore 16
      // 09a: aload 0
      // 09b: aload 0
      // 09c: getfield a/jh.m La/N0;
      // 09f: lload 16
      // 0a1: aload 0
      // 0a2: getfield a/jh.T I
      // 0a5: ldc2_w -267393401492081110
      // 0a8: lload 3
      // 0a9: invokedynamic ü (Ljava/lang/Object;JIJJ)I bsm=a/jh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ae: putfield a/jh.T I
      // 0b1: aload 0
      // 0b2: getfield a/jh.m La/N0;
      // 0b5: aload 0
      // 0b6: getfield a/jh.T I
      // 0b9: ldc2_w -266574964328441428
      // 0bc: lload 3
      // 0bd: invokedynamic ü (Ljava/lang/Object;IJJ)J bsm=a/jh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c2: lstore 18
      // 0c4: aload 0
      // 0c5: getfield a/jh.m La/N0;
      // 0c8: aload 0
      // 0c9: getfield a/jh.T I
      // 0cc: bipush 1
      // 0cd: iadd
      // 0ce: ldc2_w -266574964328441428
      // 0d1: lload 3
      // 0d2: invokedynamic ü (Ljava/lang/Object;IJJ)J bsm=a/jh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d7: lstore 20
      // 0d9: aload 0
      // 0da: getfield a/jh.m La/N0;
      // 0dd: aload 0
      // 0de: getfield a/jh.T I
      // 0e1: ldc2_w -266878478538834842
      // 0e4: lload 3
      // 0e5: invokedynamic ü (Ljava/lang/Object;IJJ)La/IL; bsm=a/jh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ea: astore 22
      // 0ec: aload 22
      // 0ee: ifnonnull 174
      // 0f1: lload 16
      // 0f3: lload 20
      // 0f5: lcmp
      // 0f6: aload 5
      // 0f8: ifnull 12b
      // 0fb: goto 108
      // 0fe: ldc2_w -267409143415598945
      // 101: lload 3
      // 102: invokedynamic J (Ljava/lang/Object;JJ)La/Pl; bsm=a/jh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 107: athrow
      // 108: iflt 12e
      // 10b: goto 118
      // 10e: ldc2_w -267409143415598945
      // 111: lload 3
      // 112: invokedynamic J (Ljava/lang/Object;JJ)La/Pl; bsm=a/jh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 117: athrow
      // 118: aload 0
      // 119: getfield a/jh.T I
      // 11c: bipush 1
      // 11d: iadd
      // 11e: goto 12b
      // 121: ldc2_w -267409143415598945
      // 124: lload 3
      // 125: invokedynamic J (Ljava/lang/Object;JJ)La/Pl; bsm=a/jh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12a: athrow
      // 12b: goto 132
      // 12e: aload 0
      // 12f: getfield a/jh.T I
      // 132: istore 23
      // 134: bipush 0
      // 135: istore 24
      // 137: iload 24
      // 139: aload 0
      // 13a: getfield a/jh.L La/iO;
      // 13d: ldc2_w -267230985680144011
      // 140: lload 3
      // 141: invokedynamic ü (Ljava/lang/Object;JJ)I bsm=a/jh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 146: if_icmpge 172
      // 149: aload 0
      // 14a: getfield a/jh.L La/iO;
      // 14d: iload 24
      // 14f: aload 0
      // 150: getfield a/jh.m La/N0;
      // 153: iload 23
      // 155: iload 24
      // 157: ldc2_w -267296968799829881
      // 15a: lload 3
      // 15b: invokedynamic ü (Ljava/lang/Object;IIJJ)D bsm=a/jh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 160: dconst_0
      // 161: ldc2_w -267573238361411351
      // 164: lload 3
      // 165: invokedynamic ü (Ljava/lang/Object;IDDJJ)V bsm=a/jh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16a: aload 5
      // 16c: iinc 24 1
      // 16f: ifnonnull 137
      // 172: bipush 0
      // 173: ireturn
      // 174: lload 20
      // 176: lload 18
      // 178: lsub
      // 179: lstore 23
      // 17b: lload 16
      // 17d: lload 18
      // 17f: lsub
      // 180: l2d
      // 181: lload 23
      // 183: l2d
      // 184: ddiv
      // 185: dstore 25
      // 187: aload 22
      // 189: dload 25
      // 18b: ldc2_w -267886904528078738
      // 18e: lload 3
      // 18f: invokedynamic ü (Ljava/lang/Object;DJJ)D bsm=a/jh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 194: dstore 27
      // 196: aload 22
      // 198: dload 25
      // 19a: ldc2_w -267624326758748588
      // 19d: lload 3
      // 19e: invokedynamic ü (Ljava/lang/Object;DJJ)D bsm=a/jh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a3: ldc2_w 1.0E9
      // 1a6: dmul
      // 1a7: lload 23
      // 1a9: l2d
      // 1aa: ddiv
      // 1ab: iload 13
      // 1ad: aload 5
      // 1af: ifnull 1c3
      // 1b2: ifeq 1c6
      // 1b5: goto 1c2
      // 1b8: ldc2_w -267409143415598945
      // 1bb: lload 3
      // 1bc: invokedynamic J (Ljava/lang/Object;JJ)La/Pl; bsm=a/jh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c1: athrow
      // 1c2: bipush -1
      // 1c3: goto 1c7
      // 1c6: bipush 1
      // 1c7: i2d
      // 1c8: dmul
      // 1c9: dstore 29
      // 1cb: bipush 0
      // 1cc: istore 31
      // 1ce: iload 31
      // 1d0: aload 0
      // 1d1: getfield a/jh.L La/iO;
      // 1d4: ldc2_w -267230985680144011
      // 1d7: lload 3
      // 1d8: invokedynamic ü (Ljava/lang/Object;JJ)I bsm=a/jh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1dd: if_icmpge 242
      // 1e0: aload 0
      // 1e1: getfield a/jh.m La/N0;
      // 1e4: aload 0
      // 1e5: getfield a/jh.T I
      // 1e8: iload 31
      // 1ea: ldc2_w -267296968799829881
      // 1ed: lload 3
      // 1ee: invokedynamic ü (Ljava/lang/Object;IIJJ)D bsm=a/jh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f3: dstore 32
      // 1f5: aload 5
      // 1f7: aload 0
      // 1f8: getfield a/jh.m La/N0;
      // 1fb: aload 0
      // 1fc: getfield a/jh.T I
      // 1ff: bipush 1
      // 200: iadd
      // 201: iload 31
      // 203: ldc2_w -267296968799829881
      // 206: lload 3
      // 207: invokedynamic ü (Ljava/lang/Object;IIJJ)D bsm=a/jh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20c: dload 32
      // 20e: dsub
      // 20f: dstore 34
      // 211: aload 0
      // 212: getfield a/jh.L La/iO;
      // 215: iload 31
      // 217: dload 32
      // 219: dload 34
      // 21b: dload 27
      // 21d: dmul
      // 21e: dadd
      // 21f: aload 0
      // 220: getfield a/jh.L La/iO;
      // 223: iload 31
      // 225: dload 34
      // 227: dload 29
      // 229: dmul
      // 22a: ldc2_w -267508210030693956
      // 22d: lload 3
      // 22e: invokedynamic ü (Ljava/lang/Object;IDJJ)D bsm=a/jh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 233: ldc2_w -267573238361411351
      // 236: lload 3
      // 237: invokedynamic ü (Ljava/lang/Object;IDDJJ)V bsm=a/jh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23c: iinc 31 1
      // 23f: ifnonnull 1ce
      // 242: bipush 0
      // 243: ireturn
      // try (25 -> 34): 35 a/Pl
      // try (57 -> 63): 63 a/Pl
      // try (105 -> 112): 113 a/Pl
      // try (107 -> 118): 119 a/Pl
      // try (117 -> 127): 128 a/Pl
      // try (182 -> 196): 197 a/Pl
   }

   static {
      a();
      long var0 = a ^ 20057266264197L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var4 = -177135275733765975L;
      byte[] var6 = var2.doFinal(
         new byte[]{
            (byte)(var4 >>> 56),
            (byte)(var4 >>> 48),
            (byte)(var4 >>> 40),
            (byte)(var4 >>> 32),
            (byte)(var4 >>> 24),
            (byte)(var4 >>> 16),
            (byte)(var4 >>> 8),
            (byte)var4
         }
      );
      long var7 = (var6[0] & 255L) << 56
         | (var6[1] & 255L) << 48
         | (var6[2] & 255L) << 40
         | (var6[3] & 255L) << 32
         | (var6[4] & 255L) << 24
         | (var6[5] & 255L) << 16
         | (var6[6] & 255L) << 8
         | var6[7] & 255L;
      byte var10001 = -1;
      b = var7;
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (e[var4] != null) {
         return var4;
      }

      Object var5 = d[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 54;
         case 1 -> 58;
         case 2 -> 18;
         case 3 -> 13;
         case 4 -> 36;
         case 5 -> 26;
         case 6 -> 34;
         case 7 -> 31;
         case 8 -> 15;
         case 9 -> 19;
         case 10 -> 29;
         case 11 -> 24;
         case 12 -> 27;
         case 13 -> 6;
         case 14 -> 35;
         case 15 -> 61;
         case 16 -> 20;
         case 17 -> 32;
         case 18 -> 40;
         case 19 -> 44;
         case 20 -> 55;
         case 21 -> 16;
         case 22 -> 43;
         case 23 -> 3;
         case 24 -> 46;
         case 25 -> 14;
         case 26 -> 52;
         case 27 -> 22;
         case 28 -> 8;
         case 29 -> 12;
         case 30 -> 62;
         case 31 -> 2;
         case 32 -> 49;
         case 33 -> 56;
         case 34 -> 53;
         case 35 -> 17;
         case 36 -> 28;
         case 37 -> 59;
         case 38 -> 30;
         case 39 -> 51;
         case 40 -> 10;
         case 41 -> 5;
         case 42 -> 60;
         case 43 -> 41;
         case 44 -> 0;
         case 45 -> 38;
         case 46 -> 21;
         case 47 -> 39;
         case 48 -> 11;
         case 49 -> 4;
         case 50 -> 50;
         case 51 -> 33;
         case 52 -> 42;
         case 53 -> 37;
         case 54 -> 45;
         case 55 -> 47;
         case 56 -> 23;
         case 57 -> 1;
         case 58 -> 63;
         case 59 -> 25;
         case 60 -> 57;
         case 61 -> 48;
         case 62 -> 7;
         default -> 9;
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

      e[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      d[0] = "\u0003\u0016p$";
      d[1] = int.class;
      e[1] = "java/lang/Integer";
      d[2] = double.class;
      e[2] = "java/lang/Double";
      d[3] = "D/\u00005";
      d[4] = void.class;
      e[4] = "java/lang/Void";
      d[5] = "+N\u0015-";
      d[6] = "3\u0003R5";
      d[7] = " WZ%";
      d[8] = long.class;
      e[8] = "java/lang/Long";
      d[9] = boolean.class;
      e[9] = "java/lang/Boolean";
      d[10] = "9PkW";
      d[11] = ")o|\f_d\\Ow\u0003N+!Wd\u0004GbI";
      d[12] = "r/[T";
      d[13] = "\u001b\u000eEq;)\u0010\u0001T>Z'\u001b\nPd";
      d[14] = "?\u001549vhpVr-\u0012t\u0002\u0015w yj\u007fU*-.\u0018<\u0016,-`e|K!z\u0012&?M!4ofb@vF";
      d[15] = "|@\u0005NA z\u0000F-\u007fD|V\u000fIU{z\u000e\u0015D<zxY\u0015_A:%TB-";
      d[16] = "LwRh\fz\u00034\u0014|hNqw\u0011q\u0003x\f7L|T\nOtJ|\u001aw\u000f)G+h4\u0014yT/\u001aa\u001a5P\u0017";
      d[17] = "KW(\u0014\u001c\"\n\u001fe\u0010,.tWrLH0\u0013\nb\fIB";
      d[18] = "\u0016<(`@\u001c\u0010|k\u0003Fx\u0012}-|Y\b]>kh=";
      d[19] = "q$Q4.hwd\u0012W0\fq2[3:3wjA>S<$'S1*v*jQW";
      d[20] = "g\u007f\u0003%w?a?@Fi[`=\u001e-x& `\u0013z\nb7q\u001c/5dok\u0011F32/d\u0011y5j5ix";
      d[21] = "+lEZ7}-,\u000696\u0019+zO]#&-\"UPJ {bZPu&#xW9s`*zD^%`sc>";
      d[22] = "$V+:{\u001e.V<zG\u001b\u001eT,s#\u001e!Rti.w";
      d[23] = "o\t@E\ns J\u0006Qn\\R\t\u0003\\\u0005q/I^QR\u0003lR\u000eBVq9\\BFn";
      d[24] = ">;gCo\tt5*A\t\f\u000enb\u0002`\ni8b[yp7.#Ss\u0017a.zJ\t";
      d[25] = "VOH\u00157q\\O_U\u000bXlMO\\oqSK\u0017Fb\u0018U\r\u001eDq\u007f\u0003\rG]\u000b!\u0015LOWlw\u0015\u0015V-0)\u0013\r_\u0011ag\b\u0017&";
      d[26] = "s\u00022YK6y\u0002%\u0019w1I\u00005\u0010\u00136v\u0006m\n\u001e_p@d\b\r8&@=\u0011wf0\u00015\u001b\u001000X,a";
      d[27] = "Q\u0011J^\\R\u0005JFW!AjMX\u0001ZTT\u001cV\rB(V\u001d\u0004J]\u0016\u0007\u0013\bR!";
      d[28] = "T4\u001eg*SRt]\u0004\f7Sv\u0003o%J\u0013+\u000e8W";
      d[29] = "#<$)\u000e\bi2i+h>\u0013i!h\u0001\u000bt?!1\u0018q*)`9\u0012\u0016|)9 h";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = d[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(e[var4], false, jh.class.getClassLoader());
            d[var4] = var5;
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
      Object var5 = d[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = e[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            d[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  d[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(960055062111481L, 0L);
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
      Object var5 = d[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = e[var4];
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
            d[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(960055062111481L, 0L);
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
                  d[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(960055062111481L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'y' && var8 != 232 && var8 != 229 && var8 != 209) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)d[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 252) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'J') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)d[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'y') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 232) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 229) {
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
         throw new RuntimeException("a/jh" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
