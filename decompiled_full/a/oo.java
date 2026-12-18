package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Collection;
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

public class oo {
   private static int b;
   private static final long a = odd.ws(MethodHandles.lookup().lookupClass());
   private static final String c;
   private static final long[] d;
   private static final ConcurrentMap e;
   private static final Map f;
   private static final Object[] g = new Object[13];
   private static final String[] h = new String[13];

   public static void h(float param0, boolean param1, CNw param2, Collection<? extends Collection<Rv>> param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/oo.a J
      // 003: ldc2_w 51161511284535
      // 006: lxor
      // 007: lstore 4
      // 009: lload 4
      // 00b: dup2
      // 00c: ldc2_w 114970477451940
      // 00f: lxor
      // 010: lstore 6
      // 012: pop2
      // 013: bipush 0
      // 014: istore 9
      // 016: ldc2_w -794965497022107188
      // 019: lload 4
      // 01b: invokedynamic H (JJ)I bsm=a/oo.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 020: aload 3
      // 021: invokeinterface java/util/Collection.iterator ()Ljava/util/Iterator; 1
      // 026: astore 10
      // 028: istore 8
      // 02a: aload 10
      // 02c: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 031: ifeq 07d
      // 034: aload 10
      // 036: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 03b: checkcast java/util/Collection
      // 03e: astore 11
      // 040: iload 9
      // 042: iload 8
      // 044: ifeq 07f
      // 047: aload 11
      // 049: invokeinterface java/util/Collection.size ()I 1
      // 04e: iadd
      // 04f: istore 9
      // 051: iload 8
      // 053: ifne 02a
      // 056: ldc2_w -795887209942611039
      // 059: lload 4
      // 05b: invokedynamic H (JJ)Z bsm=a/oo.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 060: ifeq 072
      // 063: bipush 0
      // 064: goto 073
      // 067: ldc2_w -795759447302151216
      // 06a: lload 4
      // 06c: invokedynamic H (Ljava/lang/Object;JJ)La/Pl; bsm=a/oo.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 071: athrow
      // 072: bipush 1
      // 073: ldc2_w -795800170464500876
      // 076: lload 4
      // 078: invokedynamic H (ZJJ)V bsm=a/oo.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07d: iload 9
      // 07f: dup
      // 080: istore 18
      // 082: iload 8
      // 084: ifeq 0cf
      // 087: ifle 0b0
      // 08a: goto 098
      // 08d: ldc2_w -795759447302151216
      // 090: lload 4
      // 092: invokedynamic H (Ljava/lang/Object;JJ)La/Pl; bsm=a/oo.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 097: athrow
      // 098: iload 18
      // 09a: sipush 29893
      // 09d: ldc2_w 9205904908868269206
      // 0a0: lload 4
      // 0a2: lxor
      // 0a3: invokedynamic p (IJ)I bsm=a/oo.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a8: ixor
      // 0a9: istore 19
      // 0ab: iload 8
      // 0ad: ifne 214
      // 0b0: iload 18
      // 0b2: sipush 31289
      // 0b5: ldc2_w 7169113991107066475
      // 0b8: lload 4
      // 0ba: lxor
      // 0bb: invokedynamic p (IJ)I bsm=a/oo.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c0: ixor
      // 0c1: goto 0cf
      // 0c4: ldc2_w -795759447302151216
      // 0c7: lload 4
      // 0c9: invokedynamic H (Ljava/lang/Object;JJ)La/Pl; bsm=a/oo.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ce: athrow
      // 0cf: istore 19
      // 0d1: iload 8
      // 0d3: ifne 214
      // 0d6: aload 2
      // 0d7: invokevirtual a/CNw.e ()Z
      // 0da: dup
      // 0db: iload 8
      // 0dd: ifeq 129
      // 0e0: goto 0ee
      // 0e3: ldc2_w -795759447302151216
      // 0e6: lload 4
      // 0e8: invokedynamic H (Ljava/lang/Object;JJ)La/Pl; bsm=a/oo.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ed: athrow
      // 0ee: istore 18
      // 0f0: ifne 10b
      // 0f3: iload 18
      // 0f5: sipush 3008
      // 0f8: ldc2_w 7401815313329736593
      // 0fb: lload 4
      // 0fd: lxor
      // 0fe: invokedynamic p (IJ)I bsm=a/oo.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 103: ixor
      // 104: istore 19
      // 106: iload 8
      // 108: ifne 214
      // 10b: iload 18
      // 10d: sipush 12100
      // 110: ldc2_w 1229348823333564180
      // 113: lload 4
      // 115: lxor
      // 116: invokedynamic p (IJ)I bsm=a/oo.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11b: goto 129
      // 11e: ldc2_w -795759447302151216
      // 121: lload 4
      // 123: invokedynamic H (Ljava/lang/Object;JJ)La/Pl; bsm=a/oo.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 128: athrow
      // 129: ixor
      // 12a: istore 19
      // 12c: iload 8
      // 12e: ifne 214
      // 131: return
      // 132: invokestatic a/ia.N ()La/ia;
      // 135: invokeinterface a/ia.R ()La/nf; 1
      // 13a: fload 0
      // 13b: invokeinterface a/nf.D (F)La/eo; 2
      // 140: astore 10
      // 142: invokestatic java/lang/System.currentTimeMillis ()J
      // 145: lstore 11
      // 147: bipush 0
      // 148: istore 13
      // 14a: aload 3
      // 14b: invokeinterface java/util/Collection.iterator ()Ljava/util/Iterator; 1
      // 150: astore 14
      // 152: aload 14
      // 154: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 159: ifeq 1b8
      // 15c: aload 14
      // 15e: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 163: checkcast java/util/Collection
      // 166: astore 15
      // 168: iload 8
      // 16a: ifeq 1d1
      // 16d: aload 15
      // 16f: invokeinterface java/util/Collection.iterator ()Ljava/util/Iterator; 1
      // 174: astore 16
      // 176: aload 16
      // 178: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 17d: ifeq 1b3
      // 180: aload 16
      // 182: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 187: iload 8
      // 189: ifeq 163
      // 18c: checkcast a/Rv
      // 18f: astore 17
      // 191: aload 17
      // 193: aload 10
      // 195: lload 11
      // 197: invokevirtual a/Rv.h (La/eo;J)Z
      // 19a: ifeq 1ae
      // 19d: iinc 13 1
      // 1a0: goto 1ae
      // 1a3: ldc2_w -795759447302151216
      // 1a6: lload 4
      // 1a8: invokedynamic H (Ljava/lang/Object;JJ)La/Pl; bsm=a/oo.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ad: athrow
      // 1ae: iload 8
      // 1b0: ifne 176
      // 1b3: iload 8
      // 1b5: ifne 152
      // 1b8: iload 13
      // 1ba: iload 8
      // 1bc: ifeq 1d2
      // 1bf: ifgt 1d1
      // 1c2: goto 1d0
      // 1c5: ldc2_w -795759447302151216
      // 1c8: lload 4
      // 1ca: invokedynamic H (Ljava/lang/Object;JJ)La/Pl; bsm=a/oo.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cf: athrow
      // 1d0: return
      // 1d1: iload 1
      // 1d2: ifeq 1e6
      // 1d5: getstatic a/n_.C La/n_;
      // 1d8: goto 1e9
      // 1db: ldc2_w -795759447302151216
      // 1de: lload 4
      // 1e0: invokedynamic H (Ljava/lang/Object;JJ)La/Pl; bsm=a/oo.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e5: athrow
      // 1e6: getstatic a/n_.V La/n_;
      // 1e9: astore 14
      // 1eb: invokestatic a/ia.N ()La/ia;
      // 1ee: invokeinterface a/ia.K ()La/pX; 1
      // 1f3: aload 14
      // 1f5: iload 13
      // 1f7: bipush 4
      // 1f8: imul
      // 1f9: aload 3
      // 1fa: lload 6
      // 1fc: aload 10
      // 1fe: lload 11
      // 200: invokedynamic accept (Ljava/util/Collection;JLa/eo;J)Ljava/util/function/Consumer; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)V, a/oo.lambda$render$0 (Ljava/util/Collection;JLa/eo;JLjava/nio/ByteBuffer;)V, (Ljava/nio/ByteBuffer;)V ]
      // 205: getstatic a/oo.c Ljava/lang/String;
      // 208: aload 2
      // 209: invokedynamic accept (La/CNw;)Ljava/util/function/Consumer; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)V, a/oo.lambda$render$1 (La/CNw;La/So;)V, (La/So;)V ]
      // 20e: invokeinterface a/pX.b (La/n_;ILjava/util/function/Consumer;Ljava/lang/String;Ljava/util/function/Consumer;)V 6
      // 213: return
      // 214: iload 19
      // 216: iload 18
      // 218: ixor
      // 219: sipush 29893
      // 21c: ldc2_w 9205904908868269206
      // 21f: lload 4
      // 221: lxor
      // 222: invokedynamic p (IJ)I bsm=a/oo.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 227: ixor
      // 228: tableswitch 32 0 3 -338 -247 -246 -247
      // 248: aconst_null
      // 249: athrow
      // try (35 -> 41): 41 a/Pl
      // try (52 -> 55): 56 a/Pl
      // try (68 -> 77): 78 a/Pl
      // try (83 -> 90): 91 a/Pl
      // try (105 -> 113): 114 a/Pl
      // try (156 -> 162): 163 a/Pl
      // try (171 -> 175): 176 a/Pl
      // try (182 -> 185): 185 a/Pl
   }

   public static void R(int var0) {
      b = var0;
   }

   public static int b() {
      return b;
   }

   public static int x() {
      int var0 = b();
      return var0 == 0 ? 67 : 0;
   }

   static {
      long var14 = a ^ 12026570469902L;
      a();
      if (b<"H">(-3905611812171876906L, var14) != 0) {
         b<"H">(43, -3905414368175694942L, var14);
      }

      Cipher var11;
      Cipher var10000 = var11 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var14 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)(var14 << var12 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var13 = var11.doFinal("A4'\u0085þG¶Z()\u001d\u0081|ä\u00adFìçzù`Ê\u0007Z\u009f8ßB\u008d\u0006\u0088Ö".getBytes("ISO-8859-1"));
      String var22 = a(var13).intern();
      int var10001 = -1;
      c = var22;
      f = new HashMap(13);
      Cipher var0;
      var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)(var14 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var14 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var6 = new long[4];
      int var3 = 0;
      String var4 = "¿\u001fJ$\u0097Øò°çµ|\u0002\u0001³Ùy";
      int var5 = "¿\u001fJ$\u0097Øò°çµ|\u0002\u0001³Ùy".length();
      byte var2 = 0;

      label33:
      while (true) {
         var10001 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
         long[] var18 = var6;
         var10001 = var3++;
         long var24 = (var7[0] & 255L) << 56
            | (var7[1] & 255L) << 48
            | (var7[2] & 255L) << 40
            | (var7[3] & 255L) << 32
            | (var7[4] & 255L) << 24
            | (var7[5] & 255L) << 16
            | (var7[6] & 255L) << 8
            | var7[7] & 255L;
         byte var27 = -1;

         while (true) {
            long var8 = var24;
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
            long var29 = (var10[0] & 255L) << 56
               | (var10[1] & 255L) << 48
               | (var10[2] & 255L) << 40
               | (var10[3] & 255L) << 32
               | (var10[4] & 255L) << 24
               | (var10[5] & 255L) << 16
               | (var10[6] & 255L) << 8
               | var10[7] & 255L;
            switch (var27) {
               case 0:
                  var18[var10001] = var29;
                  if (var2 >= var5) {
                     d = var6;
                     e = new ConcurrentHashMap();
                     return;
                  }
                  break;
               default:
                  var18[var10001] = var29;
                  if (var2 < var5) {
                     continue label33;
                  }

                  var4 = "[A\u0017å]sß«ÃøÃ³7õ{¨";
                  var5 = "[A\u0017å]sß«ÃøÃ³7õ{¨".length();
                  var2 = 0;
            }

            byte var21 = var2;
            var2 += 8;
            var7 = var4.substring(var21, var2).getBytes("ISO-8859-1");
            var18 = var6;
            var10001 = var3++;
            var24 = (var7[0] & 255L) << 56
               | (var7[1] & 255L) << 48
               | (var7[2] & 255L) << 40
               | (var7[3] & 255L) << 32
               | (var7[4] & 255L) << 24
               | (var7[5] & 255L) << 16
               | (var7[6] & 255L) << 8
               | var7[7] & 255L;
            var27 = 0;
         }
      }
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static String a(byte[] var0) {
      int var1 = 0;
      int var2;
      char[] var3 = new char[var2 = var0.length];

      for (int var4 = 0; var4 < var2; var4++) {
         int var5;
         if ((var5 = 255 & var0[var4]) < 192) {
            var3[var1++] = (char)var5;
         } else if (var5 < 224) {
            char var6 = (char)((char)(var5 & 31) << 6);
            byte var8 = var0[++var4];
            var6 = (char)(var6 | (char)(var8 & 63));
            var3[var1++] = var6;
         } else if (var4 < var2 - 2) {
            char var12 = (char)((char)(var5 & 15) << '\f');
            byte var9 = var0[++var4];
            var12 = (char)(var12 | (char)(var9 & 63) << 6);
            var9 = var0[++var4];
            var12 = (char)(var12 | (char)(var9 & 63));
            var3[var1++] = var12;
         }
      }

      return new String(var3, 0, var1);
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 13478;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = e.get(var14);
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
      long var5 = d[var3];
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
      Object[] var9 = (Object[])f.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            f.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/oo", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = e.putIfAbsent(var14, var17);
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
         throw new RuntimeException("a/oo" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (h[var4] != null) {
         return var4;
      }

      Object var5 = g[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 49;
         case 1 -> 9;
         case 2 -> 41;
         case 3 -> 42;
         case 4 -> 24;
         case 5 -> 63;
         case 6 -> 36;
         case 7 -> 8;
         case 8 -> 4;
         case 9 -> 45;
         case 10 -> 50;
         case 11 -> 38;
         case 12 -> 6;
         case 13 -> 11;
         case 14 -> 29;
         case 15 -> 25;
         case 16 -> 19;
         case 17 -> 56;
         case 18 -> 62;
         case 19 -> 35;
         case 20 -> 15;
         case 21 -> 30;
         case 22 -> 47;
         case 23 -> 32;
         case 24 -> 54;
         case 25 -> 55;
         case 26 -> 60;
         case 27 -> 40;
         case 28 -> 7;
         case 29 -> 43;
         case 30 -> 46;
         case 31 -> 18;
         case 32 -> 51;
         case 33 -> 23;
         case 34 -> 21;
         case 35 -> 10;
         case 36 -> 16;
         case 37 -> 13;
         case 38 -> 57;
         case 39 -> 58;
         case 40 -> 44;
         case 41 -> 52;
         case 42 -> 59;
         case 43 -> 53;
         case 44 -> 33;
         case 45 -> 12;
         case 46 -> 61;
         case 47 -> 22;
         case 48 -> 26;
         case 49 -> 0;
         case 50 -> 20;
         case 51 -> 37;
         case 52 -> 1;
         case 53 -> 39;
         case 54 -> 3;
         case 55 -> 31;
         case 56 -> 14;
         case 57 -> 5;
         case 58 -> 28;
         case 59 -> 27;
         case 60 -> 34;
         case 61 -> 17;
         case 62 -> 48;
         default -> 2;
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

      h[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      g[0] = "38ge";
      g[1] = "-q8c";
      g[2] = "A\u0011;T";
      g[3] = boolean.class;
      h[3] = "java/lang/Boolean";
      g[4] = void.class;
      h[4] = "java/lang/Void";
      g[5] = int.class;
      h[5] = "java/lang/Integer";
      g[6] = "\u0010\u0010%?F<\u001b\u001f4p'2\u0010\u00140*";
      g[7] = "x\u0013=G(ra\fr+8\u0002\"\u000bs\u00155ppMgIR";
      g[8] = "\u0010n\u0018\u0000W\u0007Xn\u0000\u0007m\u007f)7\\\u0016UX\u0019f\u0003G\u001c6";
      g[9] = "F\"\bz\u001eM_=G\u0016>=\u001c:F(\u0003ON|Rtd\u0007Z\u007f\u0007|\u001eT\u001fyT\u0016";
      g[10] = "h\u0019mY\u0001\u0013q\u0006\"5\u0012c0\u00155NK\nk\u00167X{Z`\u001a(\u0005\u0012\u0001c\u0018>5";
      g[11] = "\nxy%?YBxa\"\u0005\u00103!=3=\u0006\u0003pbbth\tf9no\u0012Z#?=\u0005";
      g[12] = "\u000bR\u000e \u0012y\u0012MAL\u0018\tQJ@r\u000f{\u0003\fT.h";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = g[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(h[var4], false, oo.class.getClassLoader());
            g[var4] = var5;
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
      Object var5 = g[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = h[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            g[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  g[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(468025837244811L, 0L);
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
      Object var5 = g[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = h[var4];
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
            g[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(468025837244811L, 0L);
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
                  g[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(468025837244811L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 231 && var8 != 'o' && var8 != 194 && var8 != 245) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)g[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 's') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'H') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)g[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 231) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'o') {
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
         throw new RuntimeException("a/oo" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
