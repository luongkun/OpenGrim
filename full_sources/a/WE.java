package a;

import java.lang.foreign.MemorySegment;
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
import java.util.UUID;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

class WE {
   private final long[] O;
   private final MemorySegment[] I;
   private int P;
   private int C;
   private static final long a = odd.lT(MethodHandles.lookup().lookupClass());
   private static final long[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[7];
   private static final String[] f = new String[7];

   WE(long var1) {
      var1 = a ^ var1;
      super();
      this.O = new long[a<"b">(25226, 8898960263552220756L ^ var1)];
      this.I = new MemorySegment[a<"b">(25226, 8898960263552220756L ^ var1)];
   }

   MemorySegment K(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 0
      // 003: aaload
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 2
      // 00b: dup
      // 00c: bipush 2
      // 00d: aaload
      // 00e: checkcast java/lang/Long
      // 011: invokevirtual java/lang/Long.longValue ()J
      // 014: lstore 6
      // 016: dup
      // 017: bipush 1
      // 018: aaload
      // 019: checkcast java/lang/Long
      // 01c: invokevirtual java/lang/Long.longValue ()J
      // 01f: lstore 4
      // 021: pop
      // 022: getstatic a/WE.a J
      // 025: lload 6
      // 027: lxor
      // 028: lstore 6
      // 02a: ldc2_w 1654704303098089975
      // 02d: lload 6
      // 02f: invokedynamic ÿ (JJ)[Ljava/lang/String; bsm=a/WE.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 034: astore 8
      // 036: lload 2
      // 037: lconst_0
      // 038: lcmp
      // 039: ifne 04b
      // 03c: getstatic java/lang/foreign/MemorySegment.NULL Ljava/lang/foreign/MemorySegment;
      // 03f: areturn
      // 040: ldc2_w 1654627950302276389
      // 043: lload 6
      // 045: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/WE.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04a: athrow
      // 04b: aload 0
      // 04c: getfield a/WE.I [Ljava/lang/foreign/MemorySegment;
      // 04f: aload 0
      // 050: getfield a/WE.C I
      // 053: aaload
      // 054: astore 9
      // 056: aload 9
      // 058: ifnull 151
      // 05b: aload 0
      // 05c: getfield a/WE.O [J
      // 05f: aload 0
      // 060: getfield a/WE.C I
      // 063: laload
      // 064: lload 2
      // 065: lcmp
      // 066: dup
      // 067: istore 12
      // 069: aload 8
      // 06b: ifnonnull 0bd
      // 06e: ifne 09e
      // 071: goto 07f
      // 074: ldc2_w 1654627950302276389
      // 077: lload 6
      // 079: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/WE.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07e: athrow
      // 07f: iload 12
      // 081: sipush 21180
      // 084: ldc2_w 1273049602743178611
      // 087: lconst_0
      // 088: lload 6
      // 08a: lcmp
      // 08b: ifge 0a9
      // 08e: lload 6
      // 090: lxor
      // 091: invokedynamic b (IJ)I bsm=a/WE.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 096: ixor
      // 097: istore 13
      // 099: aload 8
      // 09b: ifnull 24e
      // 09e: iload 12
      // 0a0: sipush 3764
      // 0a3: ldc2_w 1639172746914548093
      // 0a6: lload 6
      // 0a8: lxor
      // 0a9: invokedynamic b (IJ)I bsm=a/WE.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ae: ixor
      // 0af: goto 0bd
      // 0b2: ldc2_w 1654627950302276389
      // 0b5: lload 6
      // 0b7: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/WE.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bc: athrow
      // 0bd: istore 13
      // 0bf: aload 8
      // 0c1: ifnull 24e
      // 0c4: aload 9
      // 0c6: invokeinterface java/lang/foreign/MemorySegment.byteSize ()J 1
      // 0cb: lload 4
      // 0cd: lcmp
      // 0ce: aload 8
      // 0d0: ifnonnull 135
      // 0d3: lconst_1
      // 0d4: lload 6
      // 0d6: lcmp
      // 0d7: ifgt 262
      // 0da: goto 0e8
      // 0dd: ldc2_w 1654627950302276389
      // 0e0: lload 6
      // 0e2: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/WE.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e7: athrow
      // 0e8: dup
      // 0e9: lload 6
      // 0eb: ldc2_w 8408405710636878800
      // 0ee: lcmp
      // 0ef: ifge 126
      // 0f2: istore 12
      // 0f4: iflt 116
      // 0f7: iload 12
      // 0f9: sipush 3330
      // 0fc: ldc2_w 6537694878403480266
      // 0ff: lload 6
      // 101: lxor
      // 102: lload 6
      // 104: lconst_0
      // 105: lcmp
      // 106: iflt 25c
      // 109: invokedynamic b (IJ)I bsm=a/WE.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10e: ixor
      // 10f: istore 13
      // 111: aload 8
      // 113: ifnull 24e
      // 116: iload 12
      // 118: sipush 27421
      // 11b: ldc2_w 1830816993278995670
      // 11e: lload 6
      // 120: lxor
      // 121: invokedynamic b (IJ)I bsm=a/WE.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 126: ixor
      // 127: goto 135
      // 12a: ldc2_w 1654627950302276389
      // 12d: lload 6
      // 12f: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/WE.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 134: athrow
      // 135: istore 13
      // 137: lconst_0
      // 138: lload 6
      // 13a: lcmp
      // 13b: ifge 143
      // 13e: aload 8
      // 140: ifnull 24e
      // 143: aload 9
      // 145: areturn
      // 146: ldc2_w 1654627950302276389
      // 149: lload 6
      // 14b: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/WE.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 150: athrow
      // 151: bipush 0
      // 152: istore 10
      // 154: iload 10
      // 156: aload 0
      // 157: getfield a/WE.I [Ljava/lang/foreign/MemorySegment;
      // 15a: arraylength
      // 15b: if_icmpge 208
      // 15e: aload 0
      // 15f: getfield a/WE.I [Ljava/lang/foreign/MemorySegment;
      // 162: iload 10
      // 164: aaload
      // 165: aload 8
      // 167: ifnonnull 21c
      // 16a: astore 11
      // 16c: aload 8
      // 16e: ldc2_w 5267574379768334095
      // 171: lload 6
      // 173: lcmp
      // 174: iflt 205
      // 177: ifnonnull 203
      // 17a: aload 0
      // 17b: getfield a/WE.O [J
      // 17e: iload 10
      // 180: laload
      // 181: lload 2
      // 182: lcmp
      // 183: ifne 200
      // 186: goto 194
      // 189: ldc2_w 1654627950302276389
      // 18c: lload 6
      // 18e: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/WE.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 193: athrow
      // 194: aload 11
      // 196: lconst_1
      // 197: lload 6
      // 199: lcmp
      // 19a: ifgt 1c3
      // 19d: aload 8
      // 19f: ifnonnull 1c3
      // 1a2: goto 1b0
      // 1a5: ldc2_w 1654627950302276389
      // 1a8: lload 6
      // 1aa: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/WE.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1af: athrow
      // 1b0: ifnull 200
      // 1b3: goto 1c1
      // 1b6: ldc2_w 1654627950302276389
      // 1b9: lload 6
      // 1bb: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/WE.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c0: athrow
      // 1c1: aload 11
      // 1c3: aload 8
      // 1c5: ifnonnull 1ff
      // 1c8: invokeinterface java/lang/foreign/MemorySegment.byteSize ()J 1
      // 1cd: lload 4
      // 1cf: lcmp
      // 1d0: ifge 1f7
      // 1d3: goto 1e1
      // 1d6: ldc2_w 1654627950302276389
      // 1d9: lload 6
      // 1db: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/WE.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e0: athrow
      // 1e1: lload 2
      // 1e2: invokestatic java/lang/foreign/MemorySegment.ofAddress (J)Ljava/lang/foreign/MemorySegment;
      // 1e5: lload 4
      // 1e7: invokeinterface java/lang/foreign/MemorySegment.reinterpret (J)Ljava/lang/foreign/MemorySegment; 3
      // 1ec: astore 11
      // 1ee: aload 0
      // 1ef: getfield a/WE.I [Ljava/lang/foreign/MemorySegment;
      // 1f2: iload 10
      // 1f4: aload 11
      // 1f6: aastore
      // 1f7: aload 0
      // 1f8: iload 10
      // 1fa: putfield a/WE.C I
      // 1fd: aload 11
      // 1ff: areturn
      // 200: iinc 10 1
      // 203: aload 8
      // 205: ifnull 154
      // 208: lload 2
      // 209: invokestatic java/lang/foreign/MemorySegment.ofAddress (J)Ljava/lang/foreign/MemorySegment;
      // 20c: ldc2_w -7652337072946351554
      // 20f: lload 6
      // 211: lcmp
      // 212: ifge 165
      // 215: lload 4
      // 217: invokeinterface java/lang/foreign/MemorySegment.reinterpret (J)Ljava/lang/foreign/MemorySegment; 3
      // 21c: astore 10
      // 21e: aload 0
      // 21f: getfield a/WE.I [Ljava/lang/foreign/MemorySegment;
      // 222: aload 0
      // 223: getfield a/WE.P I
      // 226: aload 10
      // 228: aastore
      // 229: aload 0
      // 22a: getfield a/WE.O [J
      // 22d: aload 0
      // 22e: getfield a/WE.P I
      // 231: lload 2
      // 232: lastore
      // 233: aload 0
      // 234: aload 0
      // 235: getfield a/WE.P I
      // 238: putfield a/WE.C I
      // 23b: aload 0
      // 23c: aload 0
      // 23d: getfield a/WE.P I
      // 240: bipush 1
      // 241: iadd
      // 242: aload 0
      // 243: getfield a/WE.I [Ljava/lang/foreign/MemorySegment;
      // 246: arraylength
      // 247: irem
      // 248: putfield a/WE.P I
      // 24b: aload 10
      // 24d: areturn
      // 24e: iload 13
      // 250: iload 12
      // 252: ixor
      // 253: sipush 3330
      // 256: ldc2_w 6537694878403480266
      // 259: lload 6
      // 25b: lxor
      // 25c: invokedynamic b (IJ)I bsm=a/WE.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 261: ixor
      // 262: tableswitch 30 0 3 -287 -273 -414 -273
      // 280: aconst_null
      // 281: athrow
      // try (28 -> 34): 34 a/Pl
      // try (55 -> 58): 59 a/Pl
      // try (75 -> 84): 85 a/Pl
      // try (90 -> 98): 103 a/Pl
      // try (126 -> 135): 136 a/Pl
      // try (145 -> 149): 149 a/Pl
      // try (167 -> 180): 181 a/Pl
      // try (173 -> 192): 193 a/Pl
      // try (185 -> 198): 199 a/Pl
      // try (204 -> 210): 211 a/Pl
   }

   static {
      a();
      long var0 = a ^ 87479802049092L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[5];
      int var5 = 0;
      String var6 = "Fw\u001aºëÀ\u001co.\u0000o SRø\u001c\u0085¶\u0006À\u0094ºå5";
      int var7 = "Fw\u001aºëÀ\u001co.\u0000o SRø\u001c\u0085¶\u0006À\u0094ºå5".length();
      byte var4 = 0;

      label23:
      while (true) {
         int var10001 = var4;
         var4 += 8;
         byte[] var9 = var6.substring(var10001, var4).getBytes("ISO-8859-1");
         long[] var14 = var8;
         var10001 = var5++;
         long var17 = (var9[0] & 255L) << 56
            | (var9[1] & 255L) << 48
            | (var9[2] & 255L) << 40
            | (var9[3] & 255L) << 32
            | (var9[4] & 255L) << 24
            | (var9[5] & 255L) << 16
            | (var9[6] & 255L) << 8
            | var9[7] & 255L;
         byte var19 = -1;

         while (true) {
            long var10 = var17;
            byte[] var12 = var2.doFinal(
               new byte[]{
                  (byte)(var10 >>> 56),
                  (byte)(var10 >>> 48),
                  (byte)(var10 >>> 40),
                  (byte)(var10 >>> 32),
                  (byte)(var10 >>> 24),
                  (byte)(var10 >>> 16),
                  (byte)(var10 >>> 8),
                  (byte)var10
               }
            );
            long var21 = (var12[0] & 255L) << 56
               | (var12[1] & 255L) << 48
               | (var12[2] & 255L) << 40
               | (var12[3] & 255L) << 32
               | (var12[4] & 255L) << 24
               | (var12[5] & 255L) << 16
               | (var12[6] & 255L) << 8
               | var12[7] & 255L;
            switch (var19) {
               case 0:
                  var14[var10001] = var21;
                  if (var4 >= var7) {
                     b = var8;
                     c = new ConcurrentHashMap();
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var21;
                  if (var4 < var7) {
                     continue label23;
                  }

                  var6 = "/7\n>4\bK©\u0005L\u0093\u0085ñCåR";
                  var7 = "/7\n>4\bK©\u0005L\u0093\u0085ñCåR".length();
                  var4 = 0;
            }

            byte var16 = var4;
            var4 += 8;
            var9 = var6.substring(var16, var4).getBytes("ISO-8859-1");
            var14 = var8;
            var10001 = var5++;
            var17 = (var9[0] & 255L) << 56
               | (var9[1] & 255L) << 48
               | (var9[2] & 255L) << 40
               | (var9[3] & 255L) << 32
               | (var9[4] & 255L) << 24
               | (var9[5] & 255L) << 16
               | (var9[6] & 255L) << 8
               | var9[7] & 255L;
            var19 = 0;
         }
      }
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 20796;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = c.get(var14);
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
      long var5 = b[var3];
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
      Object[] var9 = (Object[])d.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            d.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/WE", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = c.putIfAbsent(var14, var17);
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
         throw new RuntimeException("a/WE" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (f[var4] != null) {
         return var4;
      }

      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 58;
         case 1 -> 7;
         case 2 -> 30;
         case 3 -> 36;
         case 4 -> 49;
         case 5 -> 5;
         case 6 -> 11;
         case 7 -> 33;
         case 8 -> 45;
         case 9 -> 16;
         case 10 -> 35;
         case 11 -> 44;
         case 12 -> 63;
         case 13 -> 46;
         case 14 -> 27;
         case 15 -> 10;
         case 16 -> 40;
         case 17 -> 52;
         case 18 -> 56;
         case 19 -> 48;
         case 20 -> 57;
         case 21 -> 31;
         case 22 -> 24;
         case 23 -> 17;
         case 24 -> 32;
         case 25 -> 23;
         case 26 -> 51;
         case 27 -> 6;
         case 28 -> 25;
         case 29 -> 4;
         case 30 -> 19;
         case 31 -> 28;
         case 32 -> 37;
         case 33 -> 34;
         case 34 -> 50;
         case 35 -> 15;
         case 36 -> 8;
         case 37 -> 54;
         case 38 -> 9;
         case 39 -> 26;
         case 40 -> 2;
         case 41 -> 53;
         case 42 -> 3;
         case 43 -> 21;
         case 44 -> 41;
         case 45 -> 55;
         case 46 -> 61;
         case 47 -> 47;
         case 48 -> 1;
         case 49 -> 20;
         case 50 -> 14;
         case 51 -> 18;
         case 52 -> 59;
         case 53 -> 39;
         case 54 -> 62;
         case 55 -> 60;
         case 56 -> 22;
         case 57 -> 0;
         case 58 -> 13;
         case 59 -> 12;
         case 60 -> 29;
         case 61 -> 43;
         case 62 -> 38;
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

      f[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      e[0] = "F\u00165V";
      e[1] = "(\u0011 \u0006";
      e[2] = "oiSa";
      e[3] = "WH/\u0017F\u0000\"h$\u0018WO_p7\u001f^\u00067";
      e[4] = "nC\ne'xeL\u001b*FvnG\u001fp";
      e[5] = "\u007f(\"tl@{}.D::#ri{8Zs<:|S\u0003%wl/3Sk$kD";
      e[6] = "2].776iD-sY\t\u000b\u0001v|<2y^.r$K";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4], false, WE.class.getClassLoader());
            e[var4] = var5;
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = f[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            e[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  e[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(308390746376735L, 0L);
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = f[var4];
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
            e[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(308390746376735L, 0L);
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
                  e[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(308390746376735L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'W' && var8 != 218 && var8 != 'E' && var8 != 'x') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'm') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 255) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'W') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 218) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'E') {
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
         throw new RuntimeException("a/WE" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
