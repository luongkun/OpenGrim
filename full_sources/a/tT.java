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
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public class tT {
   private static final CFO X;
   private static final CFO o;
   private static final long w;
   private final ZE l;
   private final Le T;
   private final Le v;
   private long x;
   private static final long a = odd.ln(MethodHandles.lookup().lookupClass());
   private static final long[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[25];
   private static final String[] f = new String[25];

   public tT() {
      this(new ZE());
   }

   public tT(ZE var1) {
      long var2 = a ^ 94624575887228L;
      super();
      this.x = a<"o">(11142, 6853067291478176084L ^ var2);
      this.l = var1;
      this.T = b<"æ">(var1, 0.0F, -1410139084221906747L, var2);
      this.v = b<"æ">(var1, 0.0F, -1410139084221906747L, var2);
   }

   public void n(long param1, long param3, boolean param5) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/tT.a J
      // 003: ldc2_w 124802858152599
      // 006: lxor
      // 007: lstore 6
      // 009: ldc2_w -8537333362617226995
      // 00c: lload 6
      // 00e: invokedynamic À (JJ)I bsm=a/tT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 013: aload 0
      // 014: getfield a/tT.l La/ZE;
      // 017: ldc2_w -8537440113311736109
      // 01a: lload 6
      // 01c: invokedynamic æ (Ljava/lang/Object;JJ)J bsm=a/tT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 021: lstore 9
      // 023: istore 8
      // 025: aload 0
      // 026: getfield a/tT.x J
      // 029: lconst_0
      // 02a: lcmp
      // 02b: iload 8
      // 02d: ifne 07c
      // 030: iflt 07b
      // 033: goto 041
      // 036: ldc2_w -8537588872999545530
      // 039: lload 6
      // 03b: invokedynamic À (Ljava/lang/Object;JJ)La/Pl; bsm=a/tT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 040: athrow
      // 041: lload 9
      // 043: aload 0
      // 044: getfield a/tT.x J
      // 047: lsub
      // 048: sipush 24396
      // 04b: ldc2_w 6698943334433890422
      // 04e: lload 6
      // 050: lxor
      // 051: invokedynamic o (IJ)J bsm=a/tT.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 056: lcmp
      // 057: iload 8
      // 059: ifne 07c
      // 05c: goto 06a
      // 05f: ldc2_w -8537588872999545530
      // 062: lload 6
      // 064: invokedynamic À (Ljava/lang/Object;JJ)La/Pl; bsm=a/tT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 069: athrow
      // 06a: ifle 07f
      // 06d: goto 07b
      // 070: ldc2_w -8537588872999545530
      // 073: lload 6
      // 075: invokedynamic À (Ljava/lang/Object;JJ)La/Pl; bsm=a/tT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07a: athrow
      // 07b: bipush 1
      // 07c: goto 080
      // 07f: bipush 0
      // 080: istore 11
      // 082: aload 0
      // 083: lload 9
      // 085: putfield a/tT.x J
      // 088: lload 3
      // 089: iload 8
      // 08b: ifne 0b1
      // 08e: lconst_0
      // 08f: lcmp
      // 090: ifgt 0b0
      // 093: goto 0a1
      // 096: ldc2_w -8537588872999545530
      // 099: lload 6
      // 09b: invokedynamic À (Ljava/lang/Object;JJ)La/Pl; bsm=a/tT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a0: athrow
      // 0a1: fconst_0
      // 0a2: goto 0bb
      // 0a5: ldc2_w -8537588872999545530
      // 0a8: lload 6
      // 0aa: invokedynamic À (Ljava/lang/Object;JJ)La/Pl; bsm=a/tT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0af: athrow
      // 0b0: lload 1
      // 0b1: l2d
      // 0b2: lload 3
      // 0b3: l2d
      // 0b4: ddiv
      // 0b5: dconst_0
      // 0b6: dconst_1
      // 0b7: invokestatic java/lang/Math.clamp (DDD)D
      // 0ba: d2f
      // 0bb: fstore 12
      // 0bd: iload 8
      // 0bf: ifne 106
      // 0c2: iload 5
      // 0c4: ifne 0e8
      // 0c7: goto 0d5
      // 0ca: ldc2_w -8537588872999545530
      // 0cd: lload 6
      // 0cf: invokedynamic À (Ljava/lang/Object;JJ)La/Pl; bsm=a/tT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d4: athrow
      // 0d5: iload 11
      // 0d7: ifeq 10b
      // 0da: goto 0e8
      // 0dd: ldc2_w -8537588872999545530
      // 0e0: lload 6
      // 0e2: invokedynamic À (Ljava/lang/Object;JJ)La/Pl; bsm=a/tT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e7: athrow
      // 0e8: aload 0
      // 0e9: getfield a/tT.T La/Le;
      // 0ec: fload 12
      // 0ee: ldc2_w -8537665444429251706
      // 0f1: lload 6
      // 0f3: invokedynamic æ (Ljava/lang/Object;FJJ)V bsm=a/tT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f8: goto 106
      // 0fb: ldc2_w -8537588872999545530
      // 0fe: lload 6
      // 100: invokedynamic À (Ljava/lang/Object;JJ)La/Pl; bsm=a/tT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 105: athrow
      // 106: iload 8
      // 108: ifeq 12c
      // 10b: aload 0
      // 10c: getfield a/tT.T La/Le;
      // 10f: fload 12
      // 111: getstatic a/tT.X La/CFO;
      // 114: ldc2_w -8537532980650562770
      // 117: lload 6
      // 119: invokedynamic æ (Ljava/lang/Object;FLjava/lang/Object;JJ)V bsm=a/tT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11e: goto 12c
      // 121: ldc2_w -8537588872999545530
      // 124: lload 6
      // 126: invokedynamic À (Ljava/lang/Object;JJ)La/Pl; bsm=a/tT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12b: athrow
      // 12c: aload 0
      // 12d: getfield a/tT.v La/Le;
      // 130: iload 5
      // 132: ifeq 144
      // 135: fconst_1
      // 136: goto 145
      // 139: ldc2_w -8537588872999545530
      // 13c: lload 6
      // 13e: invokedynamic À (Ljava/lang/Object;JJ)La/Pl; bsm=a/tT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 143: athrow
      // 144: fconst_0
      // 145: getstatic a/tT.o La/CFO;
      // 148: ldc2_w -8537532980650562770
      // 14b: lload 6
      // 14d: invokedynamic æ (Ljava/lang/Object;FLjava/lang/Object;JJ)V bsm=a/tT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 152: ldc2_w -8537184435748421071
      // 155: lload 6
      // 157: invokedynamic À (JJ)Z bsm=a/tT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15c: ifeq 17c
      // 15f: iinc 8 1
      // 162: iload 8
      // 164: ldc2_w -8537795203249526614
      // 167: lload 6
      // 169: invokedynamic À (IJJ)V bsm=a/tT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16e: goto 17c
      // 171: ldc2_w -8537588872999545530
      // 174: lload 6
      // 176: invokedynamic À (Ljava/lang/Object;JJ)La/Pl; bsm=a/tT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17b: athrow
      // 17c: return
      // try (14 -> 21): 22 a/Pl
      // try (20 -> 38): 39 a/Pl
      // try (26 -> 44): 45 a/Pl
      // try (53 -> 62): 63 a/Pl
      // try (59 -> 69): 69 a/Pl
      // try (83 -> 87): 88 a/Pl
      // try (85 -> 94): 95 a/Pl
      // try (92 -> 105): 106 a/Pl
      // try (110 -> 119): 120 a/Pl
      // try (124 -> 130): 130 a/Pl
      // try (135 -> 148): 149 a/Pl
   }

   public float C(float var1) {
      long var2 = a ^ 2732052660793L;
      float var4 = b<"æ">(this.v, 4119608676772045112L, var2);
      return (var1 + 2.0F * var4) * (1.0F + 0.08F * var4);
   }

   public float C() {
      long var1 = a ^ 121937884187539L;
      return Math.clamp(b<"æ">(this.T, -1116427780936980334L, var1), 0.0F, 1.0F);
   }

   static {
      long var11 = a ^ 55953398079177L;
      a();
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var6 = new long[3];
      int var3 = 0;
      String var4 = ";Áe<¿\u0087ÃkNï\u0096Ë\rIBù\u0012\u001cVÒ\u001e\u009cø³";
      int var5 = ";Áe<¿\u0087ÃkNï\u0096Ë\rIBù\u0012\u001cVÒ\u001e\u009cø³".length();
      byte var2 = 0;

      do {
         int var10001 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
         var10001 = var3++;
         long var8 = (var7[0] & 255L) << 56
            | (var7[1] & 255L) << 48
            | (var7[2] & 255L) << 40
            | (var7[3] & 255L) << 32
            | (var7[4] & 255L) << 24
            | (var7[5] & 255L) << 16
            | (var7[6] & 255L) << 8
            | var7[7] & 255L;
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
         long var10004 = (var10[0] & 255L) << 56
            | (var10[1] & 255L) << 48
            | (var10[2] & 255L) << 40
            | (var10[3] & 255L) << 32
            | (var10[4] & 255L) << 24
            | (var10[5] & 255L) << 16
            | (var10[6] & 255L) << 8
            | var10[7] & 255L;
         byte var14 = -1;
         var6[var10001] = var10004;
      } while (var2 < var5);

      b = var6;
      c = new ConcurrentHashMap();
      w = a<"o">(32144, var11 ^ 9020722725086719733L);
      X = b<"À">(0.5, 1.0, -1884741247589886012L, var11);
      o = b<"À">(0.333, 0.78, -1884741247589886012L, var11);
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static long a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 30395;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = c.get(var14);
      if (var10000 != null) {
         return (Long)var10000;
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
         throw new RuntimeException("a/tT", var15);
      }

      long var16 = (var10[0] & 255L) << 56
         | (var10[1] & 255L) << 48
         | (var10[2] & 255L) << 40
         | (var10[3] & 255L) << 32
         | (var10[4] & 255L) << 24
         | (var10[5] & 255L) << 16
         | (var10[6] & 255L) << 8
         | var10[7] & 255L;
      Long var17 = var16;
      var10000 = c.putIfAbsent(var14, var17);
      if (var10000 == null) {
         var10000 = var17;
      }

      return (Long)var10000;
   }

   private static long a(int var0, long var1, long var3, int var5, long var6) {
      if (var0 == var5 && var1 == var6) {
         return var3;
      } else {
         throw new IllegalArgumentException();
      }
   }

   private static long a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      long var7 = a(var4, var5);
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
         throw new RuntimeException("a/tT" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 46;
         case 1 -> 58;
         case 2 -> 31;
         case 3 -> 52;
         case 4 -> 53;
         case 5 -> 1;
         case 6 -> 32;
         case 7 -> 27;
         case 8 -> 34;
         case 9 -> 40;
         case 10 -> 4;
         case 11 -> 10;
         case 12 -> 23;
         case 13 -> 9;
         case 14 -> 55;
         case 15 -> 63;
         case 16 -> 19;
         case 17 -> 37;
         case 18 -> 14;
         case 19 -> 7;
         case 20 -> 8;
         case 21 -> 43;
         case 22 -> 49;
         case 23 -> 12;
         case 24 -> 30;
         case 25 -> 20;
         case 26 -> 0;
         case 27 -> 26;
         case 28 -> 17;
         case 29 -> 41;
         case 30 -> 38;
         case 31 -> 59;
         case 32 -> 15;
         case 33 -> 25;
         case 34 -> 2;
         case 35 -> 28;
         case 36 -> 22;
         case 37 -> 36;
         case 38 -> 3;
         case 39 -> 51;
         case 40 -> 11;
         case 41 -> 35;
         case 42 -> 39;
         case 43 -> 33;
         case 44 -> 21;
         case 45 -> 61;
         case 46 -> 6;
         case 47 -> 47;
         case 48 -> 13;
         case 49 -> 50;
         case 50 -> 42;
         case 51 -> 44;
         case 52 -> 60;
         case 53 -> 29;
         case 54 -> 5;
         case 55 -> 18;
         case 56 -> 16;
         case 57 -> 45;
         case 58 -> 56;
         case 59 -> 24;
         case 60 -> 57;
         case 61 -> 62;
         case 62 -> 48;
         default -> 54;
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
      e[0] = "F\u0001T-";
      e[1] = int.class;
      f[1] = "java/lang/Integer";
      e[2] = "O\tw4";
      e[3] = boolean.class;
      f[3] = "java/lang/Boolean";
      e[4] = void.class;
      f[4] = "java/lang/Void";
      e[5] = "\r\"4:";
      e[6] = "5UhP";
      e[7] = "fb! ";
      e[8] = float.class;
      f[8] = "java/lang/Float";
      e[9] = "cy\t\u001a";
      e[10] = long.class;
      f[10] = "java/lang/Long";
      e[11] = "{0$";
      e[12] = "\\d\u0006k]";
      e[13] = double.class;
      f[13] = "java/lang/Double";
      e[14] = "\u007f~[A&ytqJ\u000eGw\u007fzNT";
      e[15] = "{\u0005&6\n\u0011:\u0006a]n-=\ba7[\u0010x\n$]\u000f_t\u0004`3R\u00125Q\u0018";
      e[16] = "j\f3\nZ72\u00022\u00150$QQ3\u0011\u000f/+Q}W\tMm\\\u007fSR7m\u00129U0";
      e[17] = "Amh=;\u0016\u0011`*=B%|>n;!\u0007\u0000sv>~dFq 7:\n\u001b<abB";
      e[18] = "\u001bFd/F*L\u0010g2#8%\u0015b:\u001ag\u0018Z4{\\X";
      e[19] = "aTqFi{1Y3F\u0010r\\\u0007w@sj JoE,\tcGtD/o5\\vJ\u00103.\ndY~ncK1!";
      e[20] = "'\u0015\u0016\t5zf\u0016QbNFa\u0018Q\bd{$\u001a\u0014b";
      e[21] = "\\_!\r^r\u000b\t\"\u0010;{b\u000e6\u0000Xc\u001eC.\u0005\u0007\u0000_]0\u0006Br\u000fPr\u0006;";
      e[22] = "'$BjbT'$L#\u0004N\u001ec\u0013`;N~a\u001d-i.";
      e[23] = "\n/ydw\u0016Z\";d\u000e(7|\u007fbm\u0007K1gg2d";
      e[24] = "q%\u0014[M. f\u0015\u0001-\u0013An\u000b\u0002\u001diy\"\u0012\u0004_Sp8S\r\u0017k<!UO-c;'\n]P2x&P=";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4], false, tT.class.getClassLoader());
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
            var12 = b(1039396183559850L, 0L);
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
            var23 = b(1039396183559850L, 0L);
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
            var23 = b(1039396183559850L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'U' && var8 != 238 && var8 != 'z' && var8 != 227) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 230) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 192) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'U') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 238) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'z') {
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
         throw new RuntimeException("a/tT" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
