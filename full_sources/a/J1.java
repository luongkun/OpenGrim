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
import java.util.UUID;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ThreadLocalRandom;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public class J1 {
   private static final ThreadLocalRandom w;
   private static final char N;
   private static final char o;
   private static final long a = odd.Zm(MethodHandles.lookup().lookupClass());
   private static final long[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[7];
   private static final String[] f = new String[7];

   public static String K(int var0) {
      long var1 = a ^ 27487276607804L;
      long var3 = var1 ^ 52256358816023L;
      return IntStream.range(0, var0).mapToObj(var2 -> {
         var3 = a ^ var3;
         return String.valueOf((char)w.nextInt(a<"k">(10138, 2285863657588068638L ^ var3), a<"k">(1071, 1700796366920889001L ^ var3)));
      }).collect(Collectors.joining());
   }

   public static boolean r(int param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/J1.a J
      // 03: ldc2_w 100107447478128
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -5292718137535341876
      // 0b: lload 1
      // 0c: invokedynamic Ë (JJ)[La/AY; bsm=a/J1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: iload 0
      // 13: aload 3
      // 14: ifnull 34
      // 17: ifgt 33
      // 1a: goto 27
      // 1d: ldc2_w -5292662648462315311
      // 20: lload 1
      // 21: invokedynamic Ë (Ljava/lang/Object;JJ)La/Pl; bsm=a/J1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26: athrow
      // 27: bipush 0
      // 28: ireturn
      // 29: ldc2_w -5292662648462315311
      // 2c: lload 1
      // 2d: invokedynamic Ë (Ljava/lang/Object;JJ)La/Pl; bsm=a/J1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32: athrow
      // 33: iload 0
      // 34: aload 3
      // 35: ifnull 74
      // 38: sipush 25239
      // 3b: ldc2_w 6158060678668915380
      // 3e: lload 1
      // 3f: lxor
      // 40: invokedynamic k (IJ)I bsm=a/J1.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45: if_icmplt 61
      // 48: goto 55
      // 4b: ldc2_w -5292662648462315311
      // 4e: lload 1
      // 4f: invokedynamic Ë (Ljava/lang/Object;JJ)La/Pl; bsm=a/J1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54: athrow
      // 55: bipush 1
      // 56: ireturn
      // 57: ldc2_w -5292662648462315311
      // 5a: lload 1
      // 5b: invokedynamic Ë (Ljava/lang/Object;JJ)La/Pl; bsm=a/J1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 60: athrow
      // 61: getstatic a/J1.w Ljava/util/concurrent/ThreadLocalRandom;
      // 64: sipush 25239
      // 67: ldc2_w 6158060678668915380
      // 6a: lload 1
      // 6b: lxor
      // 6c: invokedynamic k (IJ)I bsm=a/J1.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 71: invokevirtual java/util/concurrent/ThreadLocalRandom.nextInt (I)I
      // 74: aload 3
      // 75: ifnull 97
      // 78: iload 0
      // 79: if_icmpge 9a
      // 7c: goto 89
      // 7f: ldc2_w -5292662648462315311
      // 82: lload 1
      // 83: invokedynamic Ë (Ljava/lang/Object;JJ)La/Pl; bsm=a/J1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 88: athrow
      // 89: bipush 1
      // 8a: goto 97
      // 8d: ldc2_w -5292662648462315311
      // 90: lload 1
      // 91: invokedynamic Ë (Ljava/lang/Object;JJ)La/Pl; bsm=a/J1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 96: athrow
      // 97: goto 9b
      // 9a: bipush 0
      // 9b: ireturn
      // try (8 -> 12): 13 a/Pl
      // try (11 -> 19): 19 a/Pl
      // try (24 -> 32): 33 a/Pl
      // try (26 -> 39): 39 a/Pl
      // try (50 -> 54): 55 a/Pl
      // try (52 -> 60): 61 a/Pl
   }

   public static int l(int param0, int param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/J1.a J
      // 03: ldc2_w 50687322594795
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -8352196054301319081
      // 0b: lload 2
      // 0c: invokedynamic Ë (JJ)[La/AY; bsm=a/J1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 4
      // 13: iload 1
      // 14: aload 4
      // 16: ifnull 43
      // 19: iload 0
      // 1a: if_icmpgt 36
      // 1d: goto 2a
      // 20: ldc2_w -8351966974964676022
      // 23: lload 2
      // 24: invokedynamic Ë (Ljava/lang/Object;JJ)La/Pl; bsm=a/J1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: athrow
      // 2a: iload 0
      // 2b: ireturn
      // 2c: ldc2_w -8351966974964676022
      // 2f: lload 2
      // 30: invokedynamic Ë (Ljava/lang/Object;JJ)La/Pl; bsm=a/J1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: athrow
      // 36: getstatic a/J1.w Ljava/util/concurrent/ThreadLocalRandom;
      // 39: iload 1
      // 3a: iload 0
      // 3b: isub
      // 3c: bipush 1
      // 3d: iadd
      // 3e: invokevirtual java/util/concurrent/ThreadLocalRandom.nextInt (I)I
      // 41: iload 0
      // 42: iadd
      // 43: ireturn
      // try (8 -> 13): 14 a/Pl
      // try (11 -> 20): 20 a/Pl
   }

   public static double P(double param0, double param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/J1.a J
      // 03: ldc2_w 53589342236926
      // 06: lxor
      // 07: lstore 4
      // 09: ldc2_w 2378489204672679234
      // 0c: lload 4
      // 0e: invokedynamic Ë (JJ)[La/AY; bsm=a/J1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: astore 6
      // 15: dload 2
      // 16: aload 6
      // 18: ifnull 47
      // 1b: dload 0
      // 1c: dcmpg
      // 1d: ifgt 3b
      // 20: goto 2e
      // 23: ldc2_w 2378680078662985567
      // 26: lload 4
      // 28: invokedynamic Ë (Ljava/lang/Object;JJ)La/Pl; bsm=a/J1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d: athrow
      // 2e: dload 0
      // 2f: dreturn
      // 30: ldc2_w 2378680078662985567
      // 33: lload 4
      // 35: invokedynamic Ë (Ljava/lang/Object;JJ)La/Pl; bsm=a/J1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a: athrow
      // 3b: getstatic a/J1.w Ljava/util/concurrent/ThreadLocalRandom;
      // 3e: invokevirtual java/util/concurrent/ThreadLocalRandom.nextDouble ()D
      // 41: dload 2
      // 42: dload 0
      // 43: dsub
      // 44: dmul
      // 45: dload 0
      // 46: dadd
      // 47: dreturn
      // try (8 -> 14): 15 a/Pl
      // try (11 -> 21): 21 a/Pl
   }

   public static float P(float param0, float param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/J1.a J
      // 03: ldc2_w 136700925763358
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -3539165488154795358
      // 0b: lload 2
      // 0c: invokedynamic Ë (JJ)[La/AY; bsm=a/J1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 4
      // 13: fload 1
      // 14: aload 4
      // 16: ifnull 43
      // 19: fload 0
      // 1a: fcmpg
      // 1b: ifgt 37
      // 1e: goto 2b
      // 21: ldc2_w -3539116802830595905
      // 24: lload 2
      // 25: invokedynamic Ë (Ljava/lang/Object;JJ)La/Pl; bsm=a/J1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a: athrow
      // 2b: fload 0
      // 2c: freturn
      // 2d: ldc2_w -3539116802830595905
      // 30: lload 2
      // 31: invokedynamic Ë (Ljava/lang/Object;JJ)La/Pl; bsm=a/J1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36: athrow
      // 37: getstatic a/J1.w Ljava/util/concurrent/ThreadLocalRandom;
      // 3a: invokevirtual java/util/concurrent/ThreadLocalRandom.nextFloat ()F
      // 3d: fload 1
      // 3e: fload 0
      // 3f: fsub
      // 40: fmul
      // 41: fload 0
      // 42: fadd
      // 43: freturn
      // try (8 -> 14): 15 a/Pl
      // try (11 -> 21): 21 a/Pl
   }

   static {
      a();
      long var0 = a ^ 52919223955768L;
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
      String var6 = "\u0084\u0004\u0007á=9\u001a\u0099\u000f\u009e\u0090\u0018\nl\u0082£\u009d'ÞF¢\u0081O/";
      int var7 = "\u0084\u0004\u0007á=9\u001a\u0099\u000f\u009e\u0090\u0018\nl\u0082£\u009d'ÞF¢\u0081O/".length();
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
                     N = (char)a<"k">(30426, var0 ^ 7124111924770836661L);
                     o = (char)a<"k">(3523, var0 ^ 8130357317118684074L);
                     w = ThreadLocalRandom.current();
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var21;
                  if (var4 < var7) {
                     continue label23;
                  }

                  var6 = "\u008f[\u0011,ÿM\u0007ÄÁ\u0007\u001d¨·iÞÁ";
                  var7 = "\u008f[\u0011,ÿM\u0007ÄÁ\u0007\u001d¨·iÞÁ".length();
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 18094;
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
         throw new RuntimeException("a/J1", var15);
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
         throw new RuntimeException("a/J1" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 43;
         case 1 -> 23;
         case 2 -> 34;
         case 3 -> 52;
         case 4 -> 57;
         case 5 -> 54;
         case 6 -> 24;
         case 7 -> 16;
         case 8 -> 26;
         case 9 -> 2;
         case 10 -> 25;
         case 11 -> 9;
         case 12 -> 44;
         case 13 -> 20;
         case 14 -> 27;
         case 15 -> 30;
         case 16 -> 62;
         case 17 -> 32;
         case 18 -> 21;
         case 19 -> 47;
         case 20 -> 13;
         case 21 -> 35;
         case 22 -> 7;
         case 23 -> 33;
         case 24 -> 59;
         case 25 -> 58;
         case 26 -> 14;
         case 27 -> 11;
         case 28 -> 53;
         case 29 -> 60;
         case 30 -> 31;
         case 31 -> 41;
         case 32 -> 36;
         case 33 -> 29;
         case 34 -> 37;
         case 35 -> 50;
         case 36 -> 38;
         case 37 -> 49;
         case 38 -> 42;
         case 39 -> 51;
         case 40 -> 55;
         case 41 -> 48;
         case 42 -> 3;
         case 43 -> 19;
         case 44 -> 0;
         case 45 -> 8;
         case 46 -> 1;
         case 47 -> 10;
         case 48 -> 5;
         case 49 -> 15;
         case 50 -> 39;
         case 51 -> 61;
         case 52 -> 45;
         case 53 -> 40;
         case 54 -> 46;
         case 55 -> 4;
         case 56 -> 56;
         case 57 -> 18;
         case 58 -> 12;
         case 59 -> 17;
         case 60 -> 63;
         case 61 -> 6;
         case 62 -> 22;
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

      f[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      e[0] = "\u0019w:U";
      e[1] = "}#\n5&Q\u001d";
      e[2] = "\u0007F1y";
      e[3] = "\u001c>Su";
      e[4] = "\u001dnUJ\u0007r\u0016aD\u0005f|\u001dj@_";
      e[5] = "52\b}9C+?\n\u001e2<jl\u000e&$L=&\n'C";
      e[6] = "J')U\tVN?iN`Ys|jH\\K\u0002'j\u0019\u00000Ix9\u0019\u001bA\u0012xhE`";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4], false, J1.class.getClassLoader());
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
            var12 = b(348179445998524L, 0L);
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
            var23 = b(348179445998524L, 0L);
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
            var23 = b(348179445998524L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 164 && var8 != 232 && var8 != 'G' && var8 != 't') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 223) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 203) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 164) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 232) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'G') {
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
         throw new RuntimeException("a/J1" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
