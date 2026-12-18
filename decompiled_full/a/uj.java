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
import java.util.Iterator;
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
import lombok.Generated;
import org.jspecify.annotations.Nullable;

public class uj extends xC implements F5 {
   private final bu N;
   private final rR G;
   private final rR g;
   private final AG a;
   private final AR R;
   private final jO O;
   private final List<l9> v;
   private static final long b = odd.FB(MethodHandles.lookup().lookupClass());
   private static final long[] c;
   private static final ConcurrentMap d;
   private static final Map f = new HashMap(13);
   private static final Object[] h = new Object[7];
   private static final String[] j = new String[7];

   public uj() {
      long var1 = b ^ 94122196139844L;
      super(eu.B(a<"r">(3202, 8468021729484519189L ^ var1), false, zO.Z));
      int[] var10004 = new int[a<"r">(29315, 8160669134162479377L ^ var1)];
      var10004[0] = a<"r">(25367, 1746626512223688841L ^ var1);
      var10004[1] = a<"r">(2688, 4934318153224761621L ^ var1);
      var10004[2] = a<"r">(13640, 4983259658103099076L ^ var1);
      var10004[3] = a<"r">(8859, 5883979809607063810L ^ var1);
      var10004[4] = a<"r">(22585, 8753251703620428705L ^ var1);
      var10004[5] = a<"r">(16424, 8519343617556773820L ^ var1);
      var10004[a<"r">(16686, 7251178992655956670L ^ var1)] = a<"r">(13640, 4983259658103099076L ^ var1);
      var10004[a<"r">(32159, 861873989515822609L ^ var1)] = a<"r">(9626, 2359409233959460352L ^ var1);
      this.N = new bu(this, N9.N(var10004));
      this.G = new rR(
            this.N,
            N9.N(
               new int[]{
                  a<"r">(25367, 1746626512223688841L ^ var1),
                  a<"r">(4718, 1951815082535168509L ^ var1),
                  a<"r">(1771, 4122214249354509684L ^ var1),
                  a<"r">(2845, 6371397953707126913L ^ var1)
               }
            )
         )
         .O();
      bu var10003 = this.N;
      var10004 = new int[a<"r">(32159, 861873989515822609L ^ var1)];
      var10004[0] = a<"r">(16424, 8519343617556773820L ^ var1);
      var10004[1] = a<"r">(9626, 2359409233959460352L ^ var1);
      var10004[2] = a<"r">(17679, 2628529255002472082L ^ var1);
      var10004[3] = a<"r">(4718, 1951815082535168509L ^ var1);
      var10004[4] = a<"r">(25028, 9085620972184296031L ^ var1);
      var10004[5] = a<"r">(8978, 2573530197276334212L ^ var1);
      var10004[a<"r">(16686, 7251178992655956670L ^ var1)] = a<"r">(6981, 5668017958603825364L ^ var1);
      this.g = new rR(var10003, N9.N(var10004));
      this.a = new AG(
            this,
            N9.N(
               new int[]{
                  a<"r">(6765, 6850386069361041888L ^ var1),
                  a<"r">(13640, 4983259658103099076L ^ var1),
                  a<"r">(1771, 4122214249354509684L ^ var1),
                  a<"r">(13640, 4983259658103099076L ^ var1),
                  a<"r">(9626, 2359409233959460352L ^ var1)
               }
            )
         )
         .Y(_P.y().e().z());
      this.R = new AR(this, () -> false);
      this.O = new jO();
      this.v = new ArrayList<>();
      this.R.P(false);
   }

   @Override
   public @Nullable oD f(cC var1) {
      try {
         if (var1 == cC.A) {
            return oD.R;
         }
      } catch (Pl var2) {
         throw a(var2);
      }

      return null;
   }

   @Override
   public void x(cC param1, J param2, Dw param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/uj.b J
      // 003: ldc2_w 71527863406989
      // 006: lxor
      // 007: lstore 4
      // 009: lload 4
      // 00b: dup2
      // 00c: ldc2_w 22437288091889
      // 00f: lxor
      // 010: lstore 6
      // 012: dup2
      // 013: ldc2_w 5826842438746
      // 016: lxor
      // 017: lstore 8
      // 019: pop2
      // 01a: ldc2_w -5051516779874476132
      // 01d: lload 4
      // 01f: invokedynamic Ä (JJ)[Ljava/lang/String; bsm=a/uj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 024: astore 10
      // 026: aload 0
      // 027: aload 10
      // 029: ifnonnull 052
      // 02c: getfield a/uj.v Ljava/util/List;
      // 02f: invokeinterface java/util/List.isEmpty ()Z 1
      // 034: ifeq 051
      // 037: goto 045
      // 03a: ldc2_w -5051449177715048308
      // 03d: lload 4
      // 03f: invokedynamic Ä (Ljava/lang/Object;JJ)La/Pl; bsm=a/uj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 044: athrow
      // 045: return
      // 046: ldc2_w -5051449177715048308
      // 049: lload 4
      // 04b: invokedynamic Ä (Ljava/lang/Object;JJ)La/Pl; bsm=a/uj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 050: athrow
      // 051: aload 0
      // 052: getfield a/uj.a La/AG;
      // 055: invokevirtual a/AG.C ()La/pD;
      // 058: astore 11
      // 05a: aload 10
      // 05c: ifnonnull 0ee
      // 05f: aload 0
      // 060: getfield a/uj.R La/AR;
      // 063: invokevirtual a/AR.F ()Z
      // 066: ifne 0b5
      // 069: goto 077
      // 06c: ldc2_w -5051449177715048308
      // 06f: lload 4
      // 071: invokedynamic Ä (Ljava/lang/Object;JJ)La/Pl; bsm=a/uj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 076: athrow
      // 077: aload 0
      // 078: aload 0
      // 079: getfield a/uj.v Ljava/util/List;
      // 07c: aload 11
      // 07e: lload 6
      // 080: getstatic a/f_.o La/f_;
      // 083: bipush 4
      // 084: anewarray 255
      // 087: dup_x1
      // 088: swap
      // 089: bipush 3
      // 08a: swap
      // 08b: aastore
      // 08c: dup_x2
      // 08d: dup_x2
      // 08e: pop
      // 08f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 092: bipush 2
      // 093: swap
      // 094: aastore
      // 095: dup_x1
      // 096: swap
      // 097: bipush 1
      // 098: swap
      // 099: aastore
      // 09a: dup_x1
      // 09b: swap
      // 09c: bipush 0
      // 09d: swap
      // 09e: aastore
      // 09f: invokevirtual a/uj.b ([Ljava/lang/Object;)V
      // 0a2: aload 10
      // 0a4: ifnull 14f
      // 0a7: goto 0b5
      // 0aa: ldc2_w -5051449177715048308
      // 0ad: lload 4
      // 0af: invokedynamic Ä (Ljava/lang/Object;JJ)La/Pl; bsm=a/uj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b4: athrow
      // 0b5: aload 0
      // 0b6: aload 0
      // 0b7: getfield a/uj.v Ljava/util/List;
      // 0ba: aload 11
      // 0bc: lload 6
      // 0be: getstatic a/f_.P La/f_;
      // 0c1: bipush 4
      // 0c2: anewarray 255
      // 0c5: dup_x1
      // 0c6: swap
      // 0c7: bipush 3
      // 0c8: swap
      // 0c9: aastore
      // 0ca: dup_x2
      // 0cb: dup_x2
      // 0cc: pop
      // 0cd: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0d0: bipush 2
      // 0d1: swap
      // 0d2: aastore
      // 0d3: dup_x1
      // 0d4: swap
      // 0d5: bipush 1
      // 0d6: swap
      // 0d7: aastore
      // 0d8: dup_x1
      // 0d9: swap
      // 0da: bipush 0
      // 0db: swap
      // 0dc: aastore
      // 0dd: invokevirtual a/uj.b ([Ljava/lang/Object;)V
      // 0e0: goto 0ee
      // 0e3: ldc2_w -5051449177715048308
      // 0e6: lload 4
      // 0e8: invokedynamic Ä (Ljava/lang/Object;JJ)La/Pl; bsm=a/uj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ed: athrow
      // 0ee: aload 0
      // 0ef: getfield a/uj.R La/AR;
      // 0f2: invokevirtual a/AR.G ()La/BT;
      // 0f5: astore 12
      // 0f7: aload 0
      // 0f8: getfield a/uj.O La/jO;
      // 0fb: aload 12
      // 0fd: invokevirtual a/BT.j ()La/bN;
      // 100: invokevirtual a/bN.O ()F
      // 103: invokevirtual a/jO.r (F)La/jO;
      // 106: aload 0
      // 107: getfield a/uj.R La/AR;
      // 10a: aload 11
      // 10c: invokevirtual a/AR.j (La/pD;)La/pD;
      // 10f: invokevirtual a/jO.I (La/pD;)La/jO;
      // 112: aload 12
      // 114: invokevirtual a/BT.R ()La/bN;
      // 117: invokevirtual a/bN.O ()F
      // 11a: invokevirtual a/jO.x (F)La/jO;
      // 11d: aload 12
      // 11f: invokevirtual a/BT.F ()La/bN;
      // 122: invokevirtual a/bN.c ()I
      // 125: invokevirtual a/jO.w (I)La/jO;
      // 128: pop
      // 129: aload 0
      // 12a: getfield a/uj.v Ljava/util/List;
      // 12d: invokestatic java/util/List.copyOf (Ljava/util/Collection;)Ljava/util/List;
      // 130: astore 13
      // 132: invokestatic a/ia.N ()La/ia;
      // 135: invokeinterface a/ia.z ()La/CEv; 1
      // 13a: aload 0
      // 13b: getfield a/uj.O La/jO;
      // 13e: aload 0
      // 13f: aload 13
      // 141: aload 11
      // 143: lload 8
      // 145: invokedynamic run (La/uj;Ljava/util/List;La/pD;J)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, a/uj.lambda$submit$0 (Ljava/util/List;La/pD;J)V, ()V ]
      // 14a: invokeinterface a/CEv.Y (La/jO;Ljava/lang/Runnable;)V 3
      // 14f: aload 0
      // 150: getfield a/uj.v Ljava/util/List;
      // 153: invokeinterface java/util/List.clear ()V 1
      // 158: goto 169
      // 15b: astore 14
      // 15d: aload 0
      // 15e: getfield a/uj.v Ljava/util/List;
      // 161: invokeinterface java/util/List.clear ()V 1
      // 166: aload 14
      // 168: athrow
      // 169: return
      // try (49 -> 118): 119 a/Pl
      // try (40 -> 82): 83 a/Pl
      // try (38 -> 44): 45 a/Pl
      // try (21 -> 30): 30 a/Pl
      // try (18 -> 24): 25 a/Pl
      // try (34 -> 161): 165 null
      // try (165 -> 166): 165 null
   }

   private void b(Object[] var1) {
      long var4 = (Long)var1[2];
      var4 = b ^ var4;
      String[] var10000 = b<"Ä">(-1045658859950287100L, var4);
      Iterator var8 = ((List)var1[0]).iterator();
      String[] var7 = var10000;

      while (var8.hasNext()) {
         l9 var9 = (l9)var8.next();
         T5.O(var9.Bj(), var9.BM(), var9.r1(), (pD)var1[1], (f_)var1[3]);
         if (var7 != null) {
            break;
         }
      }
   }

   public void M(LI var1, LI var2, float var3) {
      this.v.add(new l9(var1, var2, var3));
   }

   @Generated
   public bu M() {
      return this.N;
   }

   @Generated
   public rR C() {
      return this.G;
   }

   @Generated
   public rR o() {
      return this.g;
   }

   @Generated
   public AG K() {
      return this.a;
   }

   @Generated
   public AR O() {
      return this.R;
   }

   @Generated
   public jO S() {
      return this.O;
   }

   @Generated
   public List<l9> E() {
      return this.v;
   }

   static {
      a();
      long var0 = b ^ 12703164347586L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[19];
      int var5 = 0;
      String var6 = "²ÙêLÔ;Z÷×\u0018Ùõ\u0093víûòÆÅ\u008bú»K4)UGs\u0005dåHÕyzWñ¢\u0004a\u0098[\nñÕÇqò@¤\u0001\u0084\u0018\f·\u0011\u008a\u0012½üjÒ¾\"f·\u0095»qØ\u0092\u0086R Ã å¾B²¶\u008fFn\f\u0093WzP\u001a\u0005ò\u0015!\u0001;ø\u0006\u0096äêK\u008c´aÀ\u0096\u0084\u0007\u0090pDû{y¾*\u0099\u0010áþëÿQÆÑO\u0004}^ô\u0003\u0004: ±";
      int var7 = "²ÙêLÔ;Z÷×\u0018Ùõ\u0093víûòÆÅ\u008bú»K4)UGs\u0005dåHÕyzWñ¢\u0004a\u0098[\nñÕÇqò@¤\u0001\u0084\u0018\f·\u0011\u008a\u0012½üjÒ¾\"f·\u0095»qØ\u0092\u0086R Ã å¾B²¶\u008fFn\f\u0093WzP\u001a\u0005ò\u0015!\u0001;ø\u0006\u0096äêK\u008c´aÀ\u0096\u0084\u0007\u0090pDû{y¾*\u0099\u0010áþëÿQÆÑO\u0004}^ô\u0003\u0004: ±"
         .length();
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
                     c = var8;
                     d = new ConcurrentHashMap();
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var21;
                  if (var4 < var7) {
                     continue label23;
                  }

                  var6 = ")Ê¿Q¤y`tÁÌìü\füWj";
                  var7 = ")Ê¿Q¤y`tÁÌìü\füWj".length();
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 11441;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = d.get(var14);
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
      long var5 = c[var3];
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
         throw new RuntimeException("a/uj", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = d.putIfAbsent(var14, var17);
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
         throw new RuntimeException("a/uj" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (j[var4] != null) {
         return var4;
      }

      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 17;
         case 1 -> 34;
         case 2 -> 55;
         case 3 -> 14;
         case 4 -> 39;
         case 5 -> 6;
         case 6 -> 47;
         case 7 -> 33;
         case 8 -> 11;
         case 9 -> 25;
         case 10 -> 0;
         case 11 -> 44;
         case 12 -> 53;
         case 13 -> 16;
         case 14 -> 52;
         case 15 -> 13;
         case 16 -> 50;
         case 17 -> 10;
         case 18 -> 1;
         case 19 -> 41;
         case 20 -> 32;
         case 21 -> 57;
         case 22 -> 18;
         case 23 -> 27;
         case 24 -> 5;
         case 25 -> 42;
         case 26 -> 26;
         case 27 -> 7;
         case 28 -> 23;
         case 29 -> 28;
         case 30 -> 9;
         case 31 -> 15;
         case 32 -> 58;
         case 33 -> 20;
         case 34 -> 4;
         case 35 -> 19;
         case 36 -> 40;
         case 37 -> 45;
         case 38 -> 35;
         case 39 -> 12;
         case 40 -> 36;
         case 41 -> 37;
         case 42 -> 3;
         case 43 -> 59;
         case 44 -> 61;
         case 45 -> 62;
         case 46 -> 30;
         case 47 -> 56;
         case 48 -> 22;
         case 49 -> 60;
         case 50 -> 8;
         case 51 -> 24;
         case 52 -> 38;
         case 53 -> 2;
         case 54 -> 21;
         case 55 -> 51;
         case 56 -> 31;
         case 57 -> 63;
         case 58 -> 54;
         case 59 -> 29;
         case 60 -> 48;
         case 61 -> 43;
         case 62 -> 46;
         default -> 49;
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
      h[0] = "\u0002+\u0010Z";
      h[1] = "mRR\u000f";
      h[2] = "4R:t";
      h[3] = "mG#F\u0004\u0011\u0018g(I\u0015^e\u007f;N\u001c\u0017\r";
      h[4] = "f!P\u001cfDm.AS\u0007Jf%E\t";
      h[5] = "Y\u001dRj%\u0005\r[\u000fjJ\u0005c\u001e^;.\u001dXU\n15f";
      h[6] = "\u007fB;\u0016\u001c\u0003~I&.\u000fl3I;AX\u0006/D:.\u001b]6\u0017}D\u0007P7x";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = h[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(j[var4], false, uj.class.getClassLoader());
            h[var4] = var5;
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
      Object var5 = h[var4];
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
            h[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  h[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(348325444496053L, 0L);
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
      Object var5 = h[var4];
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
            h[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(348325444496053L, 0L);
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
                  h[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(348325444496053L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 164 && var8 != 'Y' && var8 != 241 && var8 != 'a') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)h[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 's') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 196) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)h[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 164) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'Y') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 241) {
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
         throw new RuntimeException("a/uj" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
