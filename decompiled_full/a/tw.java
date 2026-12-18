package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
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

public class tw {
   private static final int T;
   private static final int D;
   private static final int V;
   private final FloatBuffer J;
   private final double[] i;
   private float v;
   private float P;
   private int E;
   private static final long a = odd.dt(MethodHandles.lookup().lookupClass());
   private static final long[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[7];
   private static final String[] f = new String[7];

   public tw() {
      long var1 = a ^ 50163719354353L;
      super();
      this.J = ByteBuffer.allocateDirect(a<"t">(13138, 6527690699521227314L ^ var1)).order(ByteOrder.nativeOrder()).asFloatBuffer();
      this.i = new double[a<"t">(27105, 2573225583881003140L ^ var1)];
      this.v = -1.0F;
      this.P = 1.0F;
   }

   public void X(float param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/tw.a J
      // 03: ldc2_w 76670782616108
      // 06: lxor
      // 07: lstore 2
      // 08: lload 2
      // 09: dup2
      // 0a: ldc2_w 66763290816636
      // 0d: lxor
      // 0e: lstore 4
      // 10: pop2
      // 11: ldc2_w -6246549255103460303
      // 14: lload 2
      // 15: invokedynamic Ä (JJ)[Ljava/lang/String; bsm=a/tw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a: astore 6
      // 1c: aload 0
      // 1d: aload 6
      // 1f: ifnull 5f
      // 22: getfield a/tw.v F
      // 25: fload 1
      // 26: fcmpl
      // 27: ifne 42
      // 2a: goto 37
      // 2d: ldc2_w -6246715017920519829
      // 30: lload 2
      // 31: invokedynamic Ä (Ljava/lang/Object;JJ)La/Pl; bsm=a/tw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36: athrow
      // 37: return
      // 38: ldc2_w -6246715017920519829
      // 3b: lload 2
      // 3c: invokedynamic Ä (Ljava/lang/Object;JJ)La/Pl; bsm=a/tw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41: athrow
      // 42: aload 0
      // 43: lload 4
      // 45: fload 1
      // 46: bipush 2
      // 47: anewarray 4
      // 4a: dup_x1
      // 4b: swap
      // 4c: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 4f: bipush 1
      // 50: swap
      // 51: aastore
      // 52: dup_x2
      // 53: dup_x2
      // 54: pop
      // 55: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 58: bipush 0
      // 59: swap
      // 5a: aastore
      // 5b: invokevirtual a/tw.V ([Ljava/lang/Object;)V
      // 5e: aload 0
      // 5f: fload 1
      // 60: putfield a/tw.v F
      // 63: return
      // try (14 -> 21): 22 a/Pl
      // try (17 -> 27): 27 a/Pl
   }

   public FloatBuffer k() {
      return this.J;
   }

   public float R() {
      return this.P;
   }

   public int R() {
      return this.E;
   }

   private void V(Object[] param1) {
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
      // 00c: bipush 1
      // 00d: aaload
      // 00e: checkcast java/lang/Float
      // 011: invokevirtual java/lang/Float.floatValue ()F
      // 014: fstore 4
      // 016: pop
      // 017: getstatic a/tw.a J
      // 01a: lload 2
      // 01b: lxor
      // 01c: lstore 2
      // 01d: fload 4
      // 01f: f2i
      // 020: i2l
      // 021: bipush 0
      // 022: sipush 29171
      // 025: ldc2_w 1582563714425263699
      // 028: lload 2
      // 029: lxor
      // 02a: invokedynamic t (IJ)I bsm=a/tw.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02f: invokestatic java/lang/Math.clamp (JII)I
      // 032: istore 6
      // 034: ldc2_w -9056224019630856401
      // 037: lload 2
      // 038: invokedynamic Ä (JJ)[Ljava/lang/String; bsm=a/tw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03d: fload 4
      // 03f: f2d
      // 040: ldc2_w 2.0
      // 043: ddiv
      // 044: ldc2_w 1.0E-4
      // 047: invokestatic java/lang/Math.max (DD)D
      // 04a: dstore 7
      // 04c: astore 5
      // 04e: dconst_0
      // 04f: dstore 9
      // 051: bipush 0
      // 052: istore 11
      // 054: iload 11
      // 056: iload 6
      // 058: if_icmpgt 0c3
      // 05b: aload 5
      // 05d: ifnull 0d4
      // 060: aload 0
      // 061: getfield a/tw.i [D
      // 064: iload 11
      // 066: iload 11
      // 068: i2d
      // 069: dload 7
      // 06b: bipush 2
      // 06c: anewarray 4
      // 06f: dup_x2
      // 070: dup_x2
      // 071: pop
      // 072: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 075: bipush 1
      // 076: swap
      // 077: aastore
      // 078: dup_x2
      // 079: dup_x2
      // 07a: pop
      // 07b: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 07e: bipush 0
      // 07f: swap
      // 080: aastore
      // 081: invokestatic a/tw.w ([Ljava/lang/Object;)D
      // 084: dastore
      // 085: dload 9
      // 087: iload 11
      // 089: ifne 0ad
      // 08c: goto 099
      // 08f: ldc2_w -9056407375373219211
      // 092: lload 2
      // 093: invokedynamic Ä (Ljava/lang/Object;JJ)La/Pl; bsm=a/tw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 098: athrow
      // 099: aload 0
      // 09a: getfield a/tw.i [D
      // 09d: iload 11
      // 09f: daload
      // 0a0: goto 0b8
      // 0a3: ldc2_w -9056407375373219211
      // 0a6: lload 2
      // 0a7: invokedynamic Ä (Ljava/lang/Object;JJ)La/Pl; bsm=a/tw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ac: athrow
      // 0ad: ldc2_w 2.0
      // 0b0: aload 0
      // 0b1: getfield a/tw.i [D
      // 0b4: iload 11
      // 0b6: daload
      // 0b7: dmul
      // 0b8: dadd
      // 0b9: dstore 9
      // 0bb: aload 5
      // 0bd: iinc 11 1
      // 0c0: ifnonnull 054
      // 0c3: aload 0
      // 0c4: getfield a/tw.J Ljava/nio/FloatBuffer;
      // 0c7: invokevirtual java/nio/FloatBuffer.clear ()Ljava/nio/FloatBuffer;
      // 0ca: pop
      // 0cb: lconst_0
      // 0cc: lload 2
      // 0cd: lcmp
      // 0ce: ifgt 05b
      // 0d1: bipush 0
      // 0d2: istore 11
      // 0d4: bipush 1
      // 0d5: istore 12
      // 0d7: iload 12
      // 0d9: iload 6
      // 0db: if_icmpgt 194
      // 0de: aload 0
      // 0df: getfield a/tw.i [D
      // 0e2: iload 12
      // 0e4: daload
      // 0e5: dstore 13
      // 0e7: aload 5
      // 0e9: ifnull 1dd
      // 0ec: iload 12
      // 0ee: bipush 1
      // 0ef: iadd
      // 0f0: iload 6
      // 0f2: if_icmpgt 118
      // 0f5: goto 102
      // 0f8: ldc2_w -9056407375373219211
      // 0fb: lload 2
      // 0fc: invokedynamic Ä (Ljava/lang/Object;JJ)La/Pl; bsm=a/tw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 101: athrow
      // 102: aload 0
      // 103: getfield a/tw.i [D
      // 106: iload 12
      // 108: bipush 1
      // 109: iadd
      // 10a: daload
      // 10b: goto 119
      // 10e: ldc2_w -9056407375373219211
      // 111: lload 2
      // 112: invokedynamic Ä (Ljava/lang/Object;JJ)La/Pl; bsm=a/tw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 117: athrow
      // 118: dconst_0
      // 119: dstore 15
      // 11b: aload 5
      // 11d: dload 13
      // 11f: dload 15
      // 121: dadd
      // 122: dstore 17
      // 124: ifnull 189
      // 127: dload 17
      // 129: dconst_0
      // 12a: dcmpg
      // 12b: ifgt 153
      // 12e: goto 13b
      // 131: ldc2_w -9056407375373219211
      // 134: lload 2
      // 135: invokedynamic Ä (Ljava/lang/Object;JJ)La/Pl; bsm=a/tw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13a: athrow
      // 13b: aload 5
      // 13d: lload 2
      // 13e: lconst_1
      // 13f: lcmp
      // 140: iflt 191
      // 143: ifnonnull 18c
      // 146: goto 153
      // 149: ldc2_w -9056407375373219211
      // 14c: lload 2
      // 14d: invokedynamic Ä (Ljava/lang/Object;JJ)La/Pl; bsm=a/tw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 152: athrow
      // 153: aload 0
      // 154: getfield a/tw.J Ljava/nio/FloatBuffer;
      // 157: iload 12
      // 159: i2d
      // 15a: dload 13
      // 15c: dmul
      // 15d: iload 12
      // 15f: bipush 1
      // 160: iadd
      // 161: i2d
      // 162: dload 15
      // 164: dmul
      // 165: dadd
      // 166: dload 17
      // 168: ddiv
      // 169: d2f
      // 16a: invokevirtual java/nio/FloatBuffer.put (F)Ljava/nio/FloatBuffer;
      // 16d: pop
      // 16e: aload 0
      // 16f: getfield a/tw.J Ljava/nio/FloatBuffer;
      // 172: dload 17
      // 174: dload 9
      // 176: ddiv
      // 177: d2f
      // 178: invokevirtual java/nio/FloatBuffer.put (F)Ljava/nio/FloatBuffer;
      // 17b: pop
      // 17c: goto 189
      // 17f: ldc2_w -9056407375373219211
      // 182: lload 2
      // 183: invokedynamic Ä (Ljava/lang/Object;JJ)La/Pl; bsm=a/tw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 188: athrow
      // 189: iinc 11 1
      // 18c: iinc 12 2
      // 18f: aload 5
      // 191: ifnonnull 0d7
      // 194: lload 2
      // 195: lconst_0
      // 196: lcmp
      // 197: ifle 1dd
      // 19a: iload 11
      // 19c: bipush 1
      // 19d: iand
      // 19e: bipush 1
      // 19f: if_icmpne 1c1
      // 1a2: aload 0
      // 1a3: getfield a/tw.J Ljava/nio/FloatBuffer;
      // 1a6: fconst_0
      // 1a7: invokevirtual java/nio/FloatBuffer.put (F)Ljava/nio/FloatBuffer;
      // 1aa: pop
      // 1ab: aload 0
      // 1ac: getfield a/tw.J Ljava/nio/FloatBuffer;
      // 1af: fconst_0
      // 1b0: invokevirtual java/nio/FloatBuffer.put (F)Ljava/nio/FloatBuffer;
      // 1b3: pop
      // 1b4: goto 1c1
      // 1b7: ldc2_w -9056407375373219211
      // 1ba: lload 2
      // 1bb: invokedynamic Ä (Ljava/lang/Object;JJ)La/Pl; bsm=a/tw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c0: athrow
      // 1c1: aload 0
      // 1c2: getfield a/tw.J Ljava/nio/FloatBuffer;
      // 1c5: invokevirtual java/nio/FloatBuffer.flip ()Ljava/nio/FloatBuffer;
      // 1c8: pop
      // 1c9: aload 0
      // 1ca: aload 0
      // 1cb: getfield a/tw.i [D
      // 1ce: bipush 0
      // 1cf: daload
      // 1d0: dload 9
      // 1d2: ddiv
      // 1d3: d2f
      // 1d4: putfield a/tw.P F
      // 1d7: aload 0
      // 1d8: iload 11
      // 1da: putfield a/tw.E I
      // 1dd: return
      // try (47 -> 76): 77 a/Pl
      // try (49 -> 86): 86 a/Pl
      // try (121 -> 128): 129 a/Pl
      // try (123 -> 140): 140 a/Pl
      // try (151 -> 156): 157 a/Pl
      // try (152 -> 167): 168 a/Pl
      // try (161 -> 198): 199 a/Pl
      // try (211 -> 226): 227 a/Pl
   }

   private static double w(Object[] var0) {
      double var3 = (Double)var0[1];
      double var1 = (Double)var0[0];
      double var5 = 1.0 / Math.sqrt((Math.PI * 2) * (var3 * var3));
      return var5 * Math.exp(-(var1 * var1) / (2.0 * (var3 * var3)));
   }

   static {
      a();
      long var0 = a ^ 2323557935857L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[6];
      int var5 = 0;
      String var6 = "°Çez<(Îïq\u0092Çºà<\f\u0090À\u0016ÿ 6:h\u0012\u0081ö¾\n¬\u0016Ý&";
      int var7 = "°Çez<(Îïq\u0092Çºà<\f\u0090À\u0016ÿ 6:h\u0012\u0081ö¾\n¬\u0016Ý&".length();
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
                     D = a<"t">(5738, var0 ^ 8174337426556355080L);
                     V = a<"t">(23384, var0 ^ 4664480905608777532L);
                     T = a<"t">(26172, var0 ^ 7174400802714153565L);
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var21;
                  if (var4 < var7) {
                     continue label23;
                  }

                  var6 = "\u007f#gþ()¬2\u007fBÄk\u008b \u008f ";
                  var7 = "\u007f#gþ()¬2\u007fBÄk\u008b \u008f ".length();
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 26098;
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
         throw new RuntimeException("a/tw", var15);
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
         throw new RuntimeException("a/tw" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 45;
         case 1 -> 56;
         case 2 -> 47;
         case 3 -> 20;
         case 4 -> 46;
         case 5 -> 55;
         case 6 -> 57;
         case 7 -> 17;
         case 8 -> 34;
         case 9 -> 4;
         case 10 -> 58;
         case 11 -> 35;
         case 12 -> 8;
         case 13 -> 10;
         case 14 -> 43;
         case 15 -> 49;
         case 16 -> 40;
         case 17 -> 29;
         case 18 -> 26;
         case 19 -> 3;
         case 20 -> 33;
         case 21 -> 18;
         case 22 -> 62;
         case 23 -> 11;
         case 24 -> 9;
         case 25 -> 63;
         case 26 -> 1;
         case 27 -> 5;
         case 28 -> 50;
         case 29 -> 23;
         case 30 -> 24;
         case 31 -> 16;
         case 32 -> 14;
         case 33 -> 19;
         case 34 -> 15;
         case 35 -> 48;
         case 36 -> 32;
         case 37 -> 31;
         case 38 -> 59;
         case 39 -> 54;
         case 40 -> 60;
         case 41 -> 6;
         case 42 -> 51;
         case 43 -> 0;
         case 44 -> 39;
         case 45 -> 27;
         case 46 -> 12;
         case 47 -> 38;
         case 48 -> 7;
         case 49 -> 25;
         case 50 -> 30;
         case 51 -> 28;
         case 52 -> 36;
         case 53 -> 61;
         case 54 -> 52;
         case 55 -> 2;
         case 56 -> 37;
         case 57 -> 53;
         case 58 -> 22;
         case 59 -> 21;
         case 60 -> 41;
         case 61 -> 42;
         case 62 -> 44;
         default -> 13;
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
      e[0] = ".JN>";
      e[1] = "qB\u0011\u0018";
      e[2] = "\u0017\u0010b\u001d";
      e[3] = "vK\tE\u0002K\u0003k\u0002J\u0013\u0004~s\u0011M\u001aM\u0016";
      e[4] = "\u0017 \u001b\u001e(C\u001c/\nQIM\u0017$\u000e\u000b";
      e[5] = "Hdn\u0012\beHblo\u001f\u001b\u000ex6\u000b\u000b~\u001b*\"o\rx\u0013\u007f-\n\u0018*\u0007\u001b";
      e[6] = "\u0015K6,>O\u001f\u0019+|B\r/H0:(O\u0016\tk18w";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4], false, tw.class.getClassLoader());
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
            var12 = b(295276051221827L, 0L);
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
            var23 = b(295276051221827L, 0L);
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
            var23 = b(295276051221827L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 201 && var8 != 'p' && var8 != 181 && var8 != 195) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 236) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 196) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 201) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'p') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 181) {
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
         throw new RuntimeException("a/tw" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
