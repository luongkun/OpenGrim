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
import java.util.Iterator;
import java.util.Map;
import java.util.UUID;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.function.Predicate;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.jspecify.annotations.Nullable;

public class bc extends bg<Predicate<Pg>> {
   private static final long c = odd.UD(MethodHandles.lookup().lookupClass());
   private static final String k;
   private static final long[] w;
   private static final ConcurrentMap x;
   private static final Map z;
   private static final Object[] C = new Object[7];
   private static final String[] E = new String[7];

   public bc(xr var1) {
      long var2 = c ^ 85927649732795L;
      int[] var10002 = new int[d<"b">(1985, 8213688525073442051L ^ var2)];
      var10002[0] = d<"b">(31929, 8128344128672865906L ^ var2);
      var10002[1] = d<"b">(7529, 3365367120861855663L ^ var2);
      var10002[2] = d<"b">(25535, 3656410846838128997L ^ var2);
      var10002[3] = d<"b">(13854, 8418895540526306514L ^ var2);
      var10002[4] = d<"b">(7529, 3365367120861855663L ^ var2);
      var10002[5] = d<"b">(25535, 3656410846838128997L ^ var2);
      var10002[d<"b">(31945, 9039497465896017425L ^ var2)] = d<"b">(31442, 4851327112061556754L ^ var2);
      var10002[d<"b">(28501, 3924591368900709761L ^ var2)] = d<"b">(28645, 3356239509877624126L ^ var2);
      super(var1, N9.N(var10002));
      this.F(0.0, 10.0, 0.1);
      this.O(k);
      int[] var10001 = new int[d<"b">(22600, 7535809072981916300L ^ var2)];
      var10001[0] = d<"b">(3354, 6543832386664165320L ^ var2);
      var10001[1] = d<"b">(27375, 8065953504301615155L ^ var2);
      var10001[2] = d<"b">(19306, 3627646327444875701L ^ var2);
      var10001[3] = d<"b">(19306, 3627646327444875701L ^ var2);
      var10001[4] = d<"b">(11708, 5395516545719291769L ^ var2);
      var10001[5] = d<"b">(29859, 2271617623134180969L ^ var2);
      var10001[d<"b">(31945, 9039497465896017425L ^ var2)] = d<"b">(25535, 3656410846838128997L ^ var2);
      var10001[d<"b">(28501, 3924591368900709761L ^ var2)] = d<"b">(14161, 47893273507550604L ^ var2);
      var10001[d<"b">(1985, 8213688525073442051L ^ var2)] = d<"b">(31442, 4851327112061556754L ^ var2);
      var10001[d<"b">(32673, 6525943484565560686L ^ var2)] = d<"b">(27375, 8065953504301615155L ^ var2);
      var10001[d<"b">(16996, 363633564870877370L ^ var2)] = d<"b">(6723, 5047197300157970579L ^ var2);
      var10001[d<"b">(30056, 5071661553647556512L ^ var2)] = d<"b">(29057, 9164517912539337542L ^ var2);
      var10001[d<"b">(20335, 8591536061438602682L ^ var2)] = d<"b">(22424, 866863656073409881L ^ var2);
      this.M(N9.N(var10001));
      var10001 = new int[d<"b">(16996, 363633564870877370L ^ var2)];
      var10001[0] = d<"b">(31944, 2872112150548192779L ^ var2);
      var10001[1] = d<"b">(25535, 3656410846838128997L ^ var2);
      var10001[2] = d<"b">(6723, 5047197300157970579L ^ var2);
      var10001[3] = d<"b">(13703, 7574643972588853070L ^ var2);
      var10001[4] = d<"b">(11708, 5395516545719291769L ^ var2);
      var10001[5] = d<"b">(26149, 5979411569063691508L ^ var2);
      var10001[d<"b">(31945, 9039497465896017425L ^ var2)] = d<"b">(22035, 1255947497629758685L ^ var2);
      var10001[d<"b">(28501, 3924591368900709761L ^ var2)] = d<"b">(7529, 3365367120861855663L ^ var2);
      var10001[d<"b">(1985, 8213688525073442051L ^ var2)] = d<"b">(14161, 47893273507550604L ^ var2);
      var10001[d<"b">(32673, 6525943484565560686L ^ var2)] = d<"b">(31442, 4851327112061556754L ^ var2);
      this.N(N9.N(var10001), CFi::q, true, 3.0, 10.0);
      var10001 = new int[d<"b">(31945, 9039497465896017425L ^ var2)];
      var10001[0] = d<"b">(26149, 5979411569063691508L ^ var2);
      var10001[1] = d<"b">(7529, 3365367120861855663L ^ var2);
      var10001[2] = d<"b">(22424, 866863656073409881L ^ var2);
      var10001[3] = d<"b">(27375, 8065953504301615155L ^ var2);
      var10001[4] = d<"b">(29057, 9164517912539337542L ^ var2);
      var10001[5] = d<"b">(17388, 6411823701042209077L ^ var2);
      this.N(N9.N(var10001), CFi::Q, true, 0.0, 10.0);
      var10001 = new int[d<"b">(28501, 3924591368900709761L ^ var2)];
      var10001[0] = d<"b">(29859, 2271617623134180969L ^ var2);
      var10001[1] = d<"b">(22424, 866863656073409881L ^ var2);
      var10001[2] = d<"b">(6723, 5047197300157970579L ^ var2);
      var10001[3] = d<"b">(14161, 47893273507550604L ^ var2);
      var10001[4] = d<"b">(25535, 3656410846838128997L ^ var2);
      var10001[5] = d<"b">(31442, 4851327112061556754L ^ var2);
      var10001[d<"b">(31945, 9039497465896017425L ^ var2)] = d<"b">(28645, 3356239509877624126L ^ var2);
      this.N(N9.N(var10001), CFi::p, false, 1.5, 10.0);
      var10001 = new int[d<"b">(1985, 8213688525073442051L ^ var2)];
      var10001[0] = d<"b">(3354, 6543832386664165320L ^ var2);
      var10001[1] = d<"b">(27375, 8065953504301615155L ^ var2);
      var10001[2] = d<"b">(19306, 3627646327444875701L ^ var2);
      var10001[3] = d<"b">(19306, 3627646327444875701L ^ var2);
      var10001[4] = d<"b">(8638, 5609208552320484205L ^ var2);
      var10001[5] = d<"b">(27375, 8065953504301615155L ^ var2);
      var10001[d<"b">(31945, 9039497465896017425L ^ var2)] = d<"b">(29057, 9164517912539337542L ^ var2);
      var10001[d<"b">(28501, 3924591368900709761L ^ var2)] = d<"b">(14203, 4347276884799509942L ^ var2);
      this.N(N9.N(var10001), var0 -> var0.G(LC.D), true, 0.0, 10.0);
   }

   public @Nullable C01 V() {
      long var1 = c ^ 35802489332731L;
      double var4 = an.L.B().m();
      AY[] var10000 = g<"Q">(3931431155838612945L, var1);
      Iterator var6 = this.z().iterator();
      AY[] var3 = var10000;

      while (var6.hasNext()) {
         CJ0 var7 = (CJ0)var6.next();
         if (this.v(var7, var4)) {
            C01 var8 = zP.o().F((Predicate<Pg>)var7.s());

            try {
               if (var3 != null) {
                  return var8;
               }

               if (var8 != null) {
                  return var8;
               }
            } catch (Pl var9) {
               throw g<"Q">(var9, 3931602099001690516L, var1);
            }
         }

         if (var3 != null) {
            break;
         }
      }

      return null;
   }

   public boolean H() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/bc.c J
      // 03: ldc2_w 20107297123767
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -521558803627623523
      // 0b: lload 1
      // 0c: invokedynamic Q (JJ)[La/AY; bsm=a/bc.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 0
      // 12: invokevirtual a/bc.z ()Ljava/util/List;
      // 15: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 1a: astore 4
      // 1c: astore 3
      // 1d: aload 4
      // 1f: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 24: ifeq 7a
      // 27: aload 4
      // 29: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 2e: checkcast a/CJ0
      // 31: astore 5
      // 33: aload 5
      // 35: invokevirtual a/CJ0.a ()Z
      // 38: aload 3
      // 39: ifnonnull 7b
      // 3c: ifeq 76
      // 3f: goto 4c
      // 42: ldc2_w -521316390514669608
      // 45: lload 1
      // 46: invokedynamic Q (Ljava/lang/Object;JJ)La/Pl; bsm=a/bc.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b: athrow
      // 4c: invokestatic a/zP.o ()La/Nt;
      // 4f: aload 5
      // 51: invokevirtual a/CJ0.s ()Ljava/lang/Object;
      // 54: checkcast java/util/function/Predicate
      // 57: invokevirtual a/Nt.F (Ljava/util/function/Predicate;)La/C0c;
      // 5a: ifnull 76
      // 5d: goto 6a
      // 60: ldc2_w -521316390514669608
      // 63: lload 1
      // 64: invokedynamic Q (Ljava/lang/Object;JJ)La/Pl; bsm=a/bc.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 69: athrow
      // 6a: bipush 1
      // 6b: ireturn
      // 6c: ldc2_w -521316390514669608
      // 6f: lload 1
      // 70: invokedynamic Q (Ljava/lang/Object;JJ)La/Pl; bsm=a/bc.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 75: athrow
      // 76: aload 3
      // 77: ifnull 1d
      // 7a: bipush 0
      // 7b: ireturn
      // try (19 -> 24): 25 a/Pl
      // try (23 -> 35): 36 a/Pl
      // try (29 -> 42): 42 a/Pl
   }

   static {
      b();
      long var11 = c ^ 123784385503195L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var15 = var13.doFinal("³§=1Då-ì".getBytes("ISO-8859-1"));
      String var22 = c(var15).intern();
      int var10001 = -1;
      k = var22;
      z = new HashMap(13);
      Cipher var0;
      var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var6 = new long[30];
      int var3 = 0;
      String var4 = "$êU+ªÛr \tÎ\u0013Å\u00971Ë\u0004J\u0001Þö\bþ\u0088#8ØÅÝoMä \u0081óU\u000fÞÓÓ\u009f\u0000W³Þ\u0014\u0086îIð·\u008c@í\u000e\nÉ_=x5\u0090ÝùC\u008dI×¨èÓ\u008e¡µS1ÅÏH´¨ qI\u0007½~s\u0010\u0096Çvø·K¹\u0080\u0017Áb\u009a\u001d_ÕK\u0090<>L9L0\u0095\u0088Rµ ÐÃ{§9(í[O'\tfâo\u009b\f:aè\u0080&Í\u001c}G\u0005\u0010\u001bßy`ÐE\u0084\t\u0007-\u0088[È\rï3'&\u001f5»V¤Ú\u0018è>ØY\u0096(<Áªî©ö¦Ó\u0010<oáÍ P&.\u001fö\u000eL}Íå² \u009dõ¼\u0001\u008c\r\u0096µo\u0083\u0003\f\u00ad#¶@«mÄZ\u0016hC\u0015";
      int var5 = "$êU+ªÛr \tÎ\u0013Å\u00971Ë\u0004J\u0001Þö\bþ\u0088#8ØÅÝoMä \u0081óU\u000fÞÓÓ\u009f\u0000W³Þ\u0014\u0086îIð·\u008c@í\u000e\nÉ_=x5\u0090ÝùC\u008dI×¨èÓ\u008e¡µS1ÅÏH´¨ qI\u0007½~s\u0010\u0096Çvø·K¹\u0080\u0017Áb\u009a\u001d_ÕK\u0090<>L9L0\u0095\u0088Rµ ÐÃ{§9(í[O'\tfâo\u009b\f:aè\u0080&Í\u001c}G\u0005\u0010\u001bßy`ÐE\u0084\t\u0007-\u0088[È\rï3'&\u001f5»V¤Ú\u0018è>ØY\u0096(<Áªî©ö¦Ó\u0010<oáÍ P&.\u001fö\u000eL}Íå² \u009dõ¼\u0001\u008c\r\u0096µo\u0083\u0003\f\u00ad#¶@«mÄZ\u0016hC\u0015"
         .length();
      byte var2 = 0;

      label29:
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
                     w = var6;
                     x = new ConcurrentHashMap();
                     return;
                  }
                  break;
               default:
                  var18[var10001] = var29;
                  if (var2 < var5) {
                     continue label29;
                  }

                  var4 = "D©±[Ö\u0095øv\u001bÿÅoý Á\u0001";
                  var5 = "D©±[Ö\u0095øv\u001bÿÅoý Á\u0001".length();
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

   private static String c(byte[] var0) {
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

   private static int d(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 7942;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = x.get(var14);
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
      long var5 = w[var3];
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
      Object[] var9 = (Object[])z.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            z.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/bc", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = x.putIfAbsent(var14, var17);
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

   private static int d(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = d(var4, var5);
      var1.setTarget(MethodHandles.insertArguments("b", 0, var4, var5, var7));
      return var7;
   }

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("d".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/bc" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int i(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (E[var4] != null) {
         return var4;
      }

      Object var5 = C[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 58;
         case 1 -> 63;
         case 2 -> 24;
         case 3 -> 56;
         case 4 -> 18;
         case 5 -> 27;
         case 6 -> 12;
         case 7 -> 20;
         case 8 -> 51;
         case 9 -> 55;
         case 10 -> 54;
         case 11 -> 28;
         case 12 -> 43;
         case 13 -> 47;
         case 14 -> 13;
         case 15 -> 8;
         case 16 -> 57;
         case 17 -> 32;
         case 18 -> 44;
         case 19 -> 19;
         case 20 -> 45;
         case 21 -> 17;
         case 22 -> 5;
         case 23 -> 25;
         case 24 -> 21;
         case 25 -> 15;
         case 26 -> 23;
         case 27 -> 52;
         case 28 -> 37;
         case 29 -> 39;
         case 30 -> 26;
         case 31 -> 29;
         case 32 -> 7;
         case 33 -> 3;
         case 34 -> 10;
         case 35 -> 36;
         case 36 -> 16;
         case 37 -> 2;
         case 38 -> 31;
         case 39 -> 14;
         case 40 -> 34;
         case 41 -> 11;
         case 42 -> 61;
         case 43 -> 22;
         case 44 -> 6;
         case 45 -> 59;
         case 46 -> 41;
         case 47 -> 49;
         case 48 -> 4;
         case 49 -> 50;
         case 50 -> 42;
         case 51 -> 46;
         case 52 -> 9;
         case 53 -> 40;
         case 54 -> 1;
         case 55 -> 53;
         case 56 -> 35;
         case 57 -> 33;
         case 58 -> 48;
         case 59 -> 62;
         case 60 -> 60;
         case 61 -> 30;
         case 62 -> 38;
         default -> 0;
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

      E[var4] = new String(var13);
      return var4;
   }

   private static void b() {
      C[0] = "o\u000e5H";
      C[1] = ".-je?dN";
      C[2] = "A\u001bim";
      C[3] = " >*\u000b";
      C[4] = "\"\u001fpl2))\u0010a#S'\"\u001bey";
      C[5] = "\u0002u i\u0006\u007f[eb\f0D\u000bu*tC%Tf7n{";
      C[6] = ".\u0002P$\"(,GX?I<\u0017E\n~x+s\rI\u007f4U-@\u0004~71e\u0003\u00052I";
   }

   private static Class j(long var0, long var2) {
      Class var5 = null;
      int var4 = i(var0, var2);
      Object var6 = C[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(E[var4], false, bc.class.getClassLoader());
            C[var4] = var5;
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
      Object var5 = C[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = E[var4];
      int var7 = var6.indexOf(8);
      Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = j(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = e(var12, var10, var11);
         if (var13 != null) {
            C[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = f(var14[var15], var10, var11);
               if (var13 != null) {
                  C[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = j(342750581958132L, 0L);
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
      Object var5 = C[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = E[var4];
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
            C[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = j(342750581958132L, 0L);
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
                  C[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = j(342750581958132L, 0L);
         }
      }
   }

   private static MethodHandle c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 217 && var8 != 202 && var8 != 228 && var8 != 230) {
            var11 = l(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)C[i(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 226) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'Q') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)C[i(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 217) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 202) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 228) {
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

   private static CallSite g(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/bc" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
