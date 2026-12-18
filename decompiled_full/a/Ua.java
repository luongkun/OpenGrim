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
import java.util.UUID;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.jspecify.annotations.Nullable;

public class Ua extends UI<cQ> {
   public static final int q;
   private static final int I;
   private final List<CJY> W;
   private static String[] F;
   private static final long b = odd.AG(MethodHandles.lookup().lookupClass());
   private static final String c;
   private static final long[] d;
   private static final ConcurrentMap e;
   private static final Map f;
   private static final Object[] i = new Object[9];
   private static final String[] j = new String[9];

   public Ua() {
      long var1 = b ^ 120951023340990L;
      super(a<"j">(23397, 8271637937298923156L ^ var1), De.NB, c, cQ::new);
      this.W = new ArrayList<>(a<"j">(23480, 6996212957652344392L ^ var1));
   }

   protected void C(cQ param1, @Nullable z1 param2, boolean param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/Ua.b J
      // 003: ldc2_w 16491215314483
      // 006: lxor
      // 007: lstore 4
      // 009: ldc2_w 6648417707693172985
      // 00c: lload 4
      // 00e: invokedynamic é (JJ)[Ljava/lang/String; bsm=a/Ua.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 013: astore 6
      // 015: aload 2
      // 016: aload 6
      // 018: ifnonnull 03e
      // 01b: ifnonnull 03d
      // 01e: goto 02c
      // 021: ldc2_w 6647439478005592975
      // 024: lload 4
      // 026: invokedynamic é (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ua.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02b: athrow
      // 02c: invokestatic java/util/List.of ()Ljava/util/List;
      // 02f: goto 048
      // 032: ldc2_w 6647439478005592975
      // 035: lload 4
      // 037: invokedynamic é (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ua.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03c: athrow
      // 03d: aload 2
      // 03e: invokeinterface a/z1.j ()La/CJT; 1
      // 043: invokeinterface a/CJT.t ()Ljava/util/List; 1
      // 048: astore 7
      // 04a: invokestatic a/ia.N ()La/ia;
      // 04d: invokeinterface a/ia.M ()La/jp; 1
      // 052: bipush 1
      // 053: invokeinterface a/jp.x (Z)F 2
      // 058: fstore 8
      // 05a: aload 0
      // 05b: getfield a/Ua.W Ljava/util/List;
      // 05e: invokeinterface java/util/List.clear ()V 1
      // 063: bipush 0
      // 064: istore 9
      // 066: iload 9
      // 068: sipush 23480
      // 06b: ldc2_w 6996318246900436421
      // 06e: lload 4
      // 070: lxor
      // 071: invokedynamic j (IJ)I bsm=a/Ua.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 076: if_icmpge 197
      // 079: aload 6
      // 07b: ifnonnull 1ac
      // 07e: sipush 17193
      // 081: ldc2_w 5022870317828347223
      // 084: lload 4
      // 086: lxor
      // 087: invokedynamic j (IJ)I bsm=a/Ua.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08c: iload 9
      // 08e: iadd
      // 08f: aload 7
      // 091: invokeinterface java/util/List.size ()I 1
      // 096: if_icmpge 0d0
      // 099: goto 0a7
      // 09c: ldc2_w 6647439478005592975
      // 09f: lload 4
      // 0a1: invokedynamic é (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ua.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a6: athrow
      // 0a7: aload 7
      // 0a9: sipush 17193
      // 0ac: ldc2_w 5022870317828347223
      // 0af: lload 4
      // 0b1: lxor
      // 0b2: invokedynamic j (IJ)I bsm=a/Ua.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b7: iload 9
      // 0b9: iadd
      // 0ba: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 0bf: checkcast a/Pg
      // 0c2: goto 0d3
      // 0c5: ldc2_w 6647439478005592975
      // 0c8: lload 4
      // 0ca: invokedynamic é (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ua.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cf: athrow
      // 0d0: getstatic a/Pg.q La/Pg;
      // 0d3: astore 10
      // 0d5: aload 10
      // 0d7: invokeinterface a/Pg.W ()Z 1
      // 0dc: ifne 104
      // 0df: aload 2
      // 0e0: aload 6
      // 0e2: ifnonnull 114
      // 0e5: goto 0f3
      // 0e8: ldc2_w 6647439478005592975
      // 0eb: lload 4
      // 0ed: invokedynamic é (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ua.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f2: athrow
      // 0f3: ifnonnull 113
      // 0f6: goto 104
      // 0f9: ldc2_w 6647439478005592975
      // 0fc: lload 4
      // 0fe: invokedynamic é (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ua.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 103: athrow
      // 104: fconst_0
      // 105: goto 122
      // 108: ldc2_w 6647439478005592975
      // 10b: lload 4
      // 10d: invokedynamic é (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ua.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 112: athrow
      // 113: aload 2
      // 114: invokeinterface a/z1.F ()La/nJ; 1
      // 119: aload 10
      // 11b: fload 8
      // 11d: invokeinterface a/nJ.Z (La/Pg;F)F 3
      // 122: fstore 11
      // 124: iload 9
      // 126: aload 1
      // 127: getfield a/cQ.u La/LM;
      // 12a: invokevirtual a/LM.K ()I
      // 12d: if_icmpge 14a
      // 130: aload 1
      // 131: getfield a/cQ.u La/LM;
      // 134: iload 9
      // 136: invokevirtual a/LM.e (I)Ljava/lang/Object;
      // 139: checkcast a/CJY
      // 13c: goto 14b
      // 13f: ldc2_w 6647439478005592975
      // 142: lload 4
      // 144: invokedynamic é (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ua.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 149: athrow
      // 14a: aconst_null
      // 14b: astore 12
      // 14d: aload 0
      // 14e: getfield a/Ua.W Ljava/util/List;
      // 151: aload 12
      // 153: aload 6
      // 155: ifnonnull 182
      // 158: ifnonnull 180
      // 15b: goto 169
      // 15e: ldc2_w 6647439478005592975
      // 161: lload 4
      // 163: invokedynamic é (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ua.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 168: athrow
      // 169: iload 9
      // 16b: aload 10
      // 16d: fload 11
      // 16f: invokestatic a/CJY.W (ILa/Pg;F)La/CJY;
      // 172: goto 189
      // 175: ldc2_w 6647439478005592975
      // 178: lload 4
      // 17a: invokedynamic é (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ua.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17f: athrow
      // 180: aload 12
      // 182: aload 10
      // 184: fload 11
      // 186: invokevirtual a/CJY.H (La/Pg;F)La/CJY;
      // 189: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 18e: pop
      // 18f: aload 6
      // 191: iinc 9 1
      // 194: ifnull 066
      // 197: aload 1
      // 198: getfield a/cQ.u La/LM;
      // 19b: aload 0
      // 19c: getfield a/Ua.W Ljava/util/List;
      // 19f: invokedynamic applyAsInt ()Ljava/util/function/ToIntFunction; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)I, a/CJY.AR ()I, (La/CJY;)I ]
      // 1a4: invokevirtual a/LM.N (Ljava/util/List;Ljava/util/function/ToIntFunction;)V
      // 1a7: aload 1
      // 1a8: bipush 1
      // 1a9: invokevirtual a/cQ.J (Z)V
      // 1ac: return
      // try (8 -> 12): 13 a/Pl
      // try (11 -> 19): 19 a/Pl
      // try (44 -> 56): 57 a/Pl
      // try (46 -> 72): 72 a/Pl
      // try (78 -> 84): 85 a/Pl
      // try (81 -> 90): 91 a/Pl
      // try (89 -> 97): 97 a/Pl
      // try (107 -> 118): 118 a/Pl
      // try (124 -> 130): 131 a/Pl
      // try (129 -> 140): 140 a/Pl
   }

   public static void d(String[] var0) {
      F = var0;
   }

   public static String[] i() {
      return F;
   }

   static {
      long var14 = b ^ 64073263627484L;
      d();
      if (c<"é">(-4707149914118944234L, var14) != null) {
         c<"é">(new String[4], -4707210723679692683L, var14);
      }

      Cipher var11;
      Cipher var10000 = var11 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var14 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)(var14 << var12 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var13 = var11.doFinal("Íx\u001fÁx(\u001fG\u0086Ö\u0093ªJÃ\u0092'".getBytes("ISO-8859-1"));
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
      long[] var6 = new long[5];
      int var3 = 0;
      String var4 = "ÀÔ¾\b\u0004»Y¨ì:\u008bc\u0013)ª é\u001a\u0004÷×\u0093¶\u00ad";
      int var5 = "ÀÔ¾\b\u0004»Y¨ì:\u008bc\u0013)ª é\u001a\u0004÷×\u0093¶\u00ad".length();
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
                     I = a<"j">(29696, var14 ^ 1580396780736659606L);
                     q = a<"j">(18753, var14 ^ 4224604265935764945L);
                     return;
                  }
                  break;
               default:
                  var18[var10001] = var29;
                  if (var2 < var5) {
                     continue label33;
                  }

                  var4 = "¥èÃv9LÜ-(o¤;\u0085ßñ\t";
                  var5 = "¥èÃv9LÜ-(o¤;\u0085ßñ\t".length();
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 2623;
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
         throw new RuntimeException("a/Ua", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = e.putIfAbsent(var14, var17);
      if (var10000 == null) {
         var10000 = var17;
      }

      return (Integer)var10000;
   }

   private static int b(int var0, long var1, int var3, int var4, long var5) {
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
      var1.setTarget(MethodHandles.insertArguments("b", 0, var4, var5, var7));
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
         throw new RuntimeException("a/Ua" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int i(long var0, long var2) {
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
         case 0 -> 8;
         case 1 -> 43;
         case 2 -> 5;
         case 3 -> 62;
         case 4 -> 44;
         case 5 -> 9;
         case 6 -> 12;
         case 7 -> 7;
         case 8 -> 6;
         case 9 -> 10;
         case 10 -> 34;
         case 11 -> 0;
         case 12 -> 14;
         case 13 -> 48;
         case 14 -> 11;
         case 15 -> 20;
         case 16 -> 13;
         case 17 -> 31;
         case 18 -> 26;
         case 19 -> 59;
         case 20 -> 60;
         case 21 -> 24;
         case 22 -> 18;
         case 23 -> 53;
         case 24 -> 35;
         case 25 -> 57;
         case 26 -> 16;
         case 27 -> 19;
         case 28 -> 23;
         case 29 -> 28;
         case 30 -> 52;
         case 31 -> 49;
         case 32 -> 45;
         case 33 -> 42;
         case 34 -> 58;
         case 35 -> 54;
         case 36 -> 38;
         case 37 -> 39;
         case 38 -> 22;
         case 39 -> 21;
         case 40 -> 25;
         case 41 -> 3;
         case 42 -> 37;
         case 43 -> 56;
         case 44 -> 61;
         case 45 -> 47;
         case 46 -> 46;
         case 47 -> 63;
         case 48 -> 4;
         case 49 -> 15;
         case 50 -> 29;
         case 51 -> 2;
         case 52 -> 51;
         case 53 -> 50;
         case 54 -> 1;
         case 55 -> 30;
         case 56 -> 41;
         case 57 -> 32;
         case 58 -> 55;
         case 59 -> 36;
         case 60 -> 17;
         case 61 -> 27;
         case 62 -> 33;
         default -> 40;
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

   private static void d() {
      i[0] = "\bqJ\u0001";
      i[1] = "Sl@x8\u0000&LKw)O[TXp \u00063";
      i[2] = "'UK-TPRu@\"E\u001f/mS%LVG";
      i[3] = void.class;
      j[3] = "java/lang/Void";
      i[4] = "g\u007f\u0014\u0015";
      i[5] = "\u00001\u0014\u0012G\\\u000b>\u0005]&R\u00005\u0001\u0007";
      i[6] = "\bOJZ_nH]\n8F\t\r@Q\u0005G1JCQR'";
      i[7] = "h\u0019}\tL((\u000b=kXOm\u0016fVTw*\u0015f\u00014u:\u0015\u007f\u0005_-$\u0019fk";
      i[8] = "\u0007[Si&+GI\u0013\u000b7L\u0001N^a#4\u0007LQk^vAEEv&pCJO\u000b";
   }

   private static Class j(long var0, long var2) {
      Class var5 = null;
      int var4 = i(var0, var2);
      Object var6 = i[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(j[var4], false, Ua.class.getClassLoader());
            i[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field e(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field f(Class var0, String var1, Class var2) {
      Field var3 = e(var0, var1, var2);
      if (var3 != null) {
         return var3;
      }

      Class[] var4 = var0.getInterfaces();
      if (var4 != null) {
         for (int var5 = 0; var5 < var4.length; var5++) {
            var3 = f(var4[var5], var1, var2);
            if (var3 != null) {
               return var3;
            }
         }
      }

      return null;
   }

   private static Field k(long var0, long var2) {
      int var4 = i(var0, var2);
      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = j[var4];
      int var7 = var6.indexOf(8);
      Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = j(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = e(var12, var10, var11);
         if (var13 != null) {
            i[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = f(var14[var15], var10, var11);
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
            var12 = j(409253739479756L, 0L);
         }
      }
   }

   private static Method e(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method f(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = e(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      }

      Class[] var6 = var0.getInterfaces();
      if (var6 != null) {
         for (int var7 = 0; var7 < var6.length; var7++) {
            var5 = f(var6[var7], var1, var2, var3, var4);
            if (var5 != null) {
               return var5;
            }
         }
      }

      return null;
   }

   private static Method l(long var0, long var2) {
      int var4 = i(var0, var2);
      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = j[var4];
      int var7 = var6.indexOf(8);
      Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
         var15 = j(Long.parseLong(var6.substring(var12, var17), 36), 0L);
         if (var16 < var13) {
            var14[var16] = var15;
         }

         var12 = var17 + 1;
      }

      Class var23 = var8;

      while (true) {
         Method var26 = e(var23, var10, var15, var13, var14);
         if (var26 != null) {
            i[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = j(409253739479756L, 0L);
            break;
         }
      }

      var23 = var8;

      while (true) {
         Class[] var27;
         if ((var27 = var23.getInterfaces()) != null) {
            for (int var18 = 0; var18 < var27.length; var18++) {
               Method var19 = f(var27[var18], var10, var15, var13, var14);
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
            var23 = j(409253739479756L, 0L);
         }
      }
   }

   private static MethodHandle c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 231 && var8 != 'j' && var8 != '$' && var8 != 242) {
            var11 = l(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)i[i(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 207) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 233) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)i[i(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 231) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'j') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == '$') {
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

   private static Object c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = c(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/Ua" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
