package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.function.Supplier;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public class Pq<T> {
   private final Supplier<? extends T> J;
   private final List<T> a;
   private long V;
   private int q;
   private static final long b = odd.or(MethodHandles.lookup().lookupClass());
   private static final String[] c;
   private static final ConcurrentMap d;
   private static final Map e = new HashMap(13);
   private static final long g;
   private static final long h;
   private static final Object[] i = new Object[12];
   private static final String[] j = new String[12];

   public Pq(Supplier<? extends T> var1) {
      long var2 = b ^ 61091993381723L;
      super();
      this.a = new ArrayList<>();
      this.V = h;
      this.J = Objects.requireNonNull(var1, null);
   }

   public T K(long param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/Pq.b J
      // 003: ldc2_w 116599071213195
      // 006: lxor
      // 007: lstore 3
      // 008: ldc2_w -5797664081158035686
      // 00b: lload 3
      // 00c: invokedynamic ë (JJ)I bsm=a/Pq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: istore 5
      // 013: getstatic a/Pq.f Z
      // 016: iload 5
      // 018: ifne 08d
      // 01b: ifne 087
      // 01e: goto 02b
      // 021: ldc2_w -5797811568813415239
      // 024: lload 3
      // 025: invokedynamic ë (Ljava/lang/Object;JJ)La/Pl; bsm=a/Pq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02a: athrow
      // 02b: lload 1
      // 02c: aload 0
      // 02d: getfield a/Pq.V J
      // 030: iload 5
      // 032: ifne 08c
      // 035: goto 042
      // 038: ldc2_w -5797811568813415239
      // 03b: lload 3
      // 03c: invokedynamic ë (Ljava/lang/Object;JJ)La/Pl; bsm=a/Pq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 041: athrow
      // 042: lcmp
      // 043: ifge 087
      // 046: goto 053
      // 049: ldc2_w -5797811568813415239
      // 04c: lload 3
      // 04d: invokedynamic ë (Ljava/lang/Object;JJ)La/Pl; bsm=a/Pq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 052: athrow
      // 053: new java/lang/AssertionError
      // 056: dup
      // 057: lload 1
      // 058: aload 0
      // 059: getfield a/Pq.V J
      // 05c: lstore 6
      // 05e: lstore 8
      // 060: sipush 32244
      // 063: ldc2_w 154799202321961243
      // 066: lload 3
      // 067: lxor
      // 068: invokedynamic l (IJ)Ljava/lang/String; bsm=a/Pq.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06d: lload 8
      // 06f: sipush 23363
      // 072: ldc2_w 178796634132821933
      // 075: lload 3
      // 076: lxor
      // 077: invokedynamic l (IJ)Ljava/lang/String; bsm=a/Pq.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07c: lload 6
      // 07e: invokedynamic makeConcatWithConstants (Ljava/lang/String;JLjava/lang/String;J)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001\u0001\u0001" ]
      // 083: invokespecial java/lang/AssertionError.<init> (Ljava/lang/Object;)V
      // 086: athrow
      // 087: lload 1
      // 088: aload 0
      // 089: getfield a/Pq.V J
      // 08c: lcmp
      // 08d: iload 5
      // 08f: ifne 0d2
      // 092: ifeq 0bc
      // 095: goto 0a2
      // 098: ldc2_w -5797811568813415239
      // 09b: lload 3
      // 09c: invokedynamic ë (Ljava/lang/Object;JJ)La/Pl; bsm=a/Pq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a1: athrow
      // 0a2: aload 0
      // 0a3: lload 1
      // 0a4: putfield a/Pq.V J
      // 0a7: aload 0
      // 0a8: getstatic a/Pq.g J
      // 0ab: l2i
      // 0ac: putfield a/Pq.q I
      // 0af: goto 0bc
      // 0b2: ldc2_w -5797811568813415239
      // 0b5: lload 3
      // 0b6: invokedynamic ë (Ljava/lang/Object;JJ)La/Pl; bsm=a/Pq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bb: athrow
      // 0bc: aload 0
      // 0bd: iload 5
      // 0bf: ifne 112
      // 0c2: getfield a/Pq.q I
      // 0c5: goto 0d2
      // 0c8: ldc2_w -5797811568813415239
      // 0cb: lload 3
      // 0cc: invokedynamic ë (Ljava/lang/Object;JJ)La/Pl; bsm=a/Pq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d1: athrow
      // 0d2: aload 0
      // 0d3: getfield a/Pq.a Ljava/util/List;
      // 0d6: invokeinterface java/util/List.size ()I 1
      // 0db: if_icmpne 0fe
      // 0de: aload 0
      // 0df: getfield a/Pq.a Ljava/util/List;
      // 0e2: aload 0
      // 0e3: getfield a/Pq.J Ljava/util/function/Supplier;
      // 0e6: invokeinterface java/util/function/Supplier.get ()Ljava/lang/Object; 1
      // 0eb: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 0f0: pop
      // 0f1: goto 0fe
      // 0f4: ldc2_w -5797811568813415239
      // 0f7: lload 3
      // 0f8: invokedynamic ë (Ljava/lang/Object;JJ)La/Pl; bsm=a/Pq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fd: athrow
      // 0fe: aload 0
      // 0ff: getfield a/Pq.a Ljava/util/List;
      // 102: aload 0
      // 103: dup
      // 104: getfield a/Pq.q I
      // 107: dup_x1
      // 108: bipush 1
      // 109: iadd
      // 10a: putfield a/Pq.q I
      // 10d: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 112: iload 5
      // 114: ifeq 148
      // 117: ldc2_w -5797599516951417486
      // 11a: lload 3
      // 11b: invokedynamic ë (JJ)Z bsm=a/Pq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 120: ifeq 13e
      // 123: goto 130
      // 126: ldc2_w -5797811568813415239
      // 129: lload 3
      // 12a: invokedynamic ë (Ljava/lang/Object;JJ)La/Pl; bsm=a/Pq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12f: athrow
      // 130: bipush 0
      // 131: goto 13f
      // 134: ldc2_w -5797811568813415239
      // 137: lload 3
      // 138: invokedynamic ë (Ljava/lang/Object;JJ)La/Pl; bsm=a/Pq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13d: athrow
      // 13e: bipush 1
      // 13f: ldc2_w -5797721356137382409
      // 142: lload 3
      // 143: invokedynamic ë (ZJJ)V bsm=a/Pq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 148: areturn
      // try (8 -> 12): 13 a/Pl
      // try (11 -> 22): 23 a/Pl
      // try (17 -> 29): 30 a/Pl
      // try (60 -> 63): 64 a/Pl
      // try (62 -> 75): 76 a/Pl
      // try (80 -> 84): 85 a/Pl
      // try (89 -> 100): 101 a/Pl
      // try (115 -> 121): 122 a/Pl
      // try (117 -> 128): 128 a/Pl
   }

   static {
      a();
      long var10 = b ^ 90815405598957L;
      Cipher var12;
      Cipher var10000 = var12 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var10 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var13 = 1; var13 < 8; var13++) {
         var10003[var13] = (byte)(var10 << var13 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var19 = new String[2];
      int var17 = 0;
      String var16 = "Xüµ2\u0098>6VA³Üû\u008e\u0081UU(¡<6-jcJ\u0098³Úò\u001d5\u0014+¯ ó´¤z±-\u0014<\u0014Å¸^{¯ÞwÉlÅ´°ë¢";
      int var18 = "Xüµ2\u0098>6VA³Üû\u008e\u0081UU(¡<6-jcJ\u0098³Úò\u001d5\u0014+¯ ó´¤z±-\u0014<\u0014Å¸^{¯ÞwÉlÅ´°ë¢".length();
      char var15 = 16;
      int var14 = -1;

      while (true) {
         byte[] var20 = var12.doFinal(var16.substring(++var14, var14 + var15).getBytes("ISO-8859-1"));
         String var29 = a(var20).intern();
         byte var10001 = -1;
         var19[var17++] = var29;
         if ((var14 += var15) >= var18) {
            c = var19;
            d = new ConcurrentHashMap();
            Cipher var5;
            var10000 = var5 = Cipher.getInstance("DES/CBC/NoPadding");
            var10002 = SecretKeyFactory.getInstance("DES");
            var10003 = new byte[]{(byte)(var10 >>> 56), 0, 0, 0, 0, 0, 0, 0};

            for (int var6 = 1; var6 < 8; var6++) {
               var10003[var6] = (byte)(var10 << var6 * 8 >>> 56);
            }

            var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
            long var7 = 3727203452513464262L;
            byte[] var9 = var5.doFinal(
               new byte[]{
                  (byte)(var7 >>> 56),
                  (byte)(var7 >>> 48),
                  (byte)(var7 >>> 40),
                  (byte)(var7 >>> 32),
                  (byte)(var7 >>> 24),
                  (byte)(var7 >>> 16),
                  (byte)(var7 >>> 8),
                  (byte)var7
               }
            );
            long var32 = (var9[0] & 255L) << 56
               | (var9[1] & 255L) << 48
               | (var9[2] & 255L) << 40
               | (var9[3] & 255L) << 32
               | (var9[4] & 255L) << 24
               | (var9[5] & 255L) << 16
               | (var9[6] & 255L) << 8
               | var9[7] & 255L;
            var10001 = -1;
            g = var32;
            Cipher var0;
            var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
            var10002 = SecretKeyFactory.getInstance("DES");
            var10003 = new byte[]{(byte)(var10 >>> 56), 0, 0, 0, 0, 0, 0, 0};

            for (int var1 = 1; var1 < 8; var1++) {
               var10003[var1] = (byte)(var10 << var1 * 8 >>> 56);
            }

            var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
            long var2 = -4226948749947751130L;
            byte[] var4 = var0.doFinal(
               new byte[]{
                  (byte)(var2 >>> 56),
                  (byte)(var2 >>> 48),
                  (byte)(var2 >>> 40),
                  (byte)(var2 >>> 32),
                  (byte)(var2 >>> 24),
                  (byte)(var2 >>> 16),
                  (byte)(var2 >>> 8),
                  (byte)var2
               }
            );
            long var34 = (var4[0] & 255L) << 56
               | (var4[1] & 255L) << 48
               | (var4[2] & 255L) << 40
               | (var4[3] & 255L) << 32
               | (var4[4] & 255L) << 24
               | (var4[5] & 255L) << 16
               | (var4[6] & 255L) << 8
               | var4[7] & 255L;
            var10001 = -1;
            h = var34;

            label37: {
               try {
                  if (!Pq.class.desiredAssertionStatus()) {
                     var25 = true;
                     break label37;
                  }
               } catch (Pl var21) {
                  throw a(var21);
               }

               var25 = false;
            }

            f = var25;
            return;
         }

         var15 = var16.charAt(var14);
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

   private static String a(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 17255;
      UUID var10 = new UUID(var5, var1);
      Object var10000 = d.get(var10);
      if (var10000 != null) {
         return (String)var10000;
      }

      Object[] var4;
      try {
         Long var3 = Thread.currentThread().threadId();
         var4 = (Object[])e.get(var3);
         if (var4 == null) {
            var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            e.put(var3, var4);
         }
      } catch (Exception var11) {
         throw new RuntimeException("a/Pq", var11);
      }

      byte[] var6 = new byte[8];
      var6[0] = (byte)(var1 >>> 56);

      for (int var7 = 1; var7 < 8; var7++) {
         var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
      }

      DESKeySpec var12 = new DESKeySpec(var6);
      SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var12);
      ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
      byte[] var9 = c[var5].getBytes("ISO-8859-1");
      String var13 = a(((Cipher)var4[0]).doFinal(var9));
      var10000 = d.putIfAbsent(var10, var13);
      if (var10000 == null) {
         var10000 = var13;
      }

      return (String)var10000;
   }

   private static String a(int var0, long var1, String var3, int var4, long var5) {
      if (var0 == var4 && var1 == var5) {
         return var3;
      } else {
         throw new IllegalArgumentException();
      }
   }

   private static Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = a(var4, var5);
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
         throw new RuntimeException("a/Pq" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (j[var4] != null) {
         return var4;
      }

      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 50;
         case 1 -> 41;
         case 2 -> 1;
         case 3 -> 5;
         case 4 -> 51;
         case 5 -> 17;
         case 6 -> 28;
         case 7 -> 33;
         case 8 -> 24;
         case 9 -> 9;
         case 10 -> 16;
         case 11 -> 13;
         case 12 -> 47;
         case 13 -> 6;
         case 14 -> 21;
         case 15 -> 8;
         case 16 -> 48;
         case 17 -> 40;
         case 18 -> 49;
         case 19 -> 46;
         case 20 -> 42;
         case 21 -> 60;
         case 22 -> 27;
         case 23 -> 44;
         case 24 -> 34;
         case 25 -> 11;
         case 26 -> 32;
         case 27 -> 55;
         case 28 -> 18;
         case 29 -> 59;
         case 30 -> 38;
         case 31 -> 22;
         case 32 -> 35;
         case 33 -> 39;
         case 34 -> 43;
         case 35 -> 57;
         case 36 -> 19;
         case 37 -> 30;
         case 38 -> 45;
         case 39 -> 23;
         case 40 -> 14;
         case 41 -> 12;
         case 42 -> 37;
         case 43 -> 63;
         case 44 -> 56;
         case 45 -> 20;
         case 46 -> 15;
         case 47 -> 7;
         case 48 -> 25;
         case 49 -> 52;
         case 50 -> 3;
         case 51 -> 53;
         case 52 -> 62;
         case 53 -> 26;
         case 54 -> 54;
         case 55 -> 0;
         case 56 -> 4;
         case 57 -> 31;
         case 58 -> 36;
         case 59 -> 29;
         case 60 -> 61;
         case 61 -> 10;
         case 62 -> 2;
         default -> 58;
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

      j[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      i[0] = "g\u00028L";
      i[1] = boolean.class;
      j[1] = "java/lang/Boolean";
      i[2] = void.class;
      j[2] = "java/lang/Void";
      i[3] = "\u0007\u000bJ\u0010";
      i[4] = int.class;
      j[4] = "java/lang/Integer";
      i[5] = "\u0004oM1";
      i[6] = "Mq\u0013u";
      i[7] = "gctA&]lle\u000eGSggaT";
      i[8] = "\\Gd\u0005W\u001b\u0019\n3ySv\u0018\u00028\u0005B\r\u0000\u00189y\u0012\u0013\r\u0015:CJ\t\u0014E\\";
      i[9] = ">u\u0001{\u001dwnn\u000f~sw\u0005(_?B!4oT:K\u001e9%\u0013sL/~.\u0016zs";
      i[10] = ":vD*,(\u007f;\u0013V0E~3\u0018*9>f)\u0019V";
      i[11] = "^\u0015\u0016\u0012~e\u0007\u001b\tA\u0019{dJ\u000eQx \u0006MYEf\u001a";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = i[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(j[var4], false, Pq.class.getClassLoader());
            i[var4] = var5;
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
      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = j[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            i[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  i[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(499227248893541L, 0L);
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
      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = j[var4];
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
            i[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(499227248893541L, 0L);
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
                  i[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(499227248893541L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 248 && var8 != 225 && var8 != 's' && var8 != 163) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)i[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 216) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 235) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)i[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 248) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 225) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 's') {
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
         throw new RuntimeException("a/Pq" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
