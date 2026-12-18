package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.function.Consumer;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

class EW implements Consumer<So> {
   private final Consumer<RE> K;
   private final float[] c;
   private final float[] a;
   private float l;
   private float Q;
   private float n;
   private float G;
   private static final long b = odd.tq(MethodHandles.lookup().lookupClass());
   private static final String[] d;
   private static final ConcurrentMap e;
   private static final Map f = new HashMap(13);
   private static final long[] g;
   private static final ConcurrentMap h;
   private static final Map i;

   private EW(long var1) {
      var1 = b ^ var1;
      long var3 = var1 ^ 103128032937322L;
      super();
      this.K = this::l;
      this.c = new float[b<"a">(1284, 526398116562158525L ^ var1)];
      this.a = new float[4];
   }

   void V(Object[] var1) {
      double var3 = (Double)var1[1];
      double var11 = (Double)var1[5];
      double var9 = (Double)var1[4];
      double var7 = (Double)var1[3];
      long var13 = (Long)var1[7];
      By var15 = (By)var1[0];
      double var5 = (Double)var1[2];
      var13 = b ^ var13;
      this.c[0] = (float)(var15.aL().v5() - var3);
      this.c[1] = (float)(var15.aL().vD() - var5);
      this.c[2] = (float)(var15.au().v5() - var3);
      this.c[3] = (float)(var15.au().vD() - var5);
      this.c[4] = (float)(var15.a0().v5() - var3);
      this.c[5] = (float)(var15.a0().vD() - var5);
      this.c[b<"a">(8174, 5021447463906036174L ^ var13)] = (float)(var15.aT().v5() - var3);
      this.c[b<"a">(19117, 8432153852531154062L ^ var13)] = (float)(var15.aT().vD() - var5);
      this.l = (float)var7;
      this.Q = (float)var9;
      this.n = (float)var11;
      this.G = (float)var15.pP();
      System.arraycopy(var1[6], 0, this.a, 0, this.a.length);
   }

   public void Y(So var1) {
      var1.H(this.K);
   }

   private void l(long var1, RE var3) {
      var1 = b ^ var1;
      var3.l(a<"l">(15964, 3298089345984310538L ^ var1), this.l, this.Q);
      var3.l(a<"l">(13352, 6502121282626824059L ^ var1), this.c[0], this.c[1]);
      var3.l(a<"l">(6634, 2137701919237966527L ^ var1), this.c[2], this.c[3]);
      var3.l(a<"l">(29740, 5423220726209144699L ^ var1), this.c[4], this.c[5]);
      var3.l(a<"l">(19770, 8042713454107549294L ^ var1), this.c[b<"a">(8174, 5021494966458530039L ^ var1)], this.c[b<"a">(19117, 8432193761421061559L ^ var1)]);
      var3.O(a<"l">(16748, 4484920448899011134L ^ var1), this.n);
      var3.O(a<"l">(2220, 2959076018892184572L ^ var1), this.G);
      var3.q(a<"l">(27347, 8697287808663320962L ^ var1), this.a);
   }

   static {
      long var11 = b ^ 97674801829347L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[8];
      int var18 = 0;
      String var17 = "È¨\u001f\u0018ÔsÖW\t%5\u001bÌi\u008c \u0010Æ2:Ü\u0019Ü¶óÐ\u0092\u009d¸\u0091\u00940@\u0010¡9a®Å\u0083âò5æØf\u0004y\u0015ÿ\u0010éÓ»ê1%ôºærÀ\u009d«\\ßÛ Ð\u0014\u009c( \u0004\u000ef¼\u0084\u0006üÅ*\bÞ4y\u0016Ûó\u0017\u0087hy\u00052i²Ò\u0094# ÷ñ_:/L\u001d\u001a\u00145zgo,mxn\u000fµD<\u0096ÄÊ[¥\u0085aÏ7\u009f\u0011";
      int var19 = "È¨\u001f\u0018ÔsÖW\t%5\u001bÌi\u008c \u0010Æ2:Ü\u0019Ü¶óÐ\u0092\u009d¸\u0091\u00940@\u0010¡9a®Å\u0083âò5æØf\u0004y\u0015ÿ\u0010éÓ»ê1%ôºærÀ\u009d«\\ßÛ Ð\u0014\u009c( \u0004\u000ef¼\u0084\u0006üÅ*\bÞ4y\u0016Ûó\u0017\u0087hy\u00052i²Ò\u0094# ÷ñ_:/L\u001d\u001a\u00145zgo,mxn\u000fµD<\u0096ÄÊ[¥\u0085aÏ7\u009f\u0011"
         .length();
      char var16 = 16;
      int var23 = -1;

      label45:
      while (true) {
         String var24 = var17.substring(++var23, var23 + var16);
         int var10001 = -1;

         while (true) {
            byte[] var21 = var13.doFinal(var24.getBytes("ISO-8859-1"));
            String var33 = a(var21).intern();
            switch (var10001) {
               case 0:
                  var20[var18++] = var33;
                  if ((var23 += var16) >= var19) {
                     d = var20;
                     e = new ConcurrentHashMap();
                     i = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[3];
                     int var3 = 0;
                     String var4 = "#ùqÂ^HÙ«*ûâ\u0099Mb{ð\u0003Ò×Gd²\u0089ô";
                     int var5 = "#ùqÂ^HÙ«*ûâ\u0099Mb{ð\u0003Ò×Gd²\u0089ô".length();
                     byte var2 = 0;

                     do {
                        var10001 = var2;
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
                        byte var38 = -1;
                        var6[var10001] = var10004;
                     } while (var2 < var5);

                     g = var6;
                     h = new ConcurrentHashMap();
                     return;
                  }

                  var16 = var17.charAt(var23);
                  break;
               default:
                  var20[var18++] = var33;
                  if ((var23 += var16) < var19) {
                     var16 = var17.charAt(var23);
                     continue label45;
                  }

                  var17 = "/\u0000»â}¦`\u009bs\u0091;\u00189V\u009f\u001a ±uJÏR\u0096³\bÒê{p.(¯ÿ):ÔrW÷\u0017\u0098\u001eÎï×¼UK'";
                  var19 = "/\u0000»â}¦`\u009bs\u0091;\u00189V\u009f\u001a ±uJÏR\u0096³\bÒê{p.(¯ÿ):ÔrW÷\u0017\u0098\u001eÎï×¼UK'".length();
                  var16 = 16;
                  var23 = -1;
            }

            var24 = var17.substring(++var23, var23 + var16);
            var10001 = 0;
         }
      }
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 30325;
      UUID var10 = new UUID(var5, var1);
      Object var10000 = e.get(var10);
      if (var10000 != null) {
         return (String)var10000;
      }

      Object[] var4;
      try {
         Long var3 = Thread.currentThread().threadId();
         var4 = (Object[])f.get(var3);
         if (var4 == null) {
            var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            f.put(var3, var4);
         }
      } catch (Exception var11) {
         throw new RuntimeException("a/EW", var11);
      }

      byte[] var6 = new byte[8];
      var6[0] = (byte)(var1 >>> 56);

      for (int var7 = 1; var7 < 8; var7++) {
         var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
      }

      DESKeySpec var12 = new DESKeySpec(var6);
      SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var12);
      ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
      byte[] var9 = d[var5].getBytes("ISO-8859-1");
      String var13 = a(((Cipher)var4[0]).doFinal(var9));
      var10000 = e.putIfAbsent(var10, var13);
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
         throw new RuntimeException("a/EW" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 16955;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = h.get(var14);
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
      long var5 = g[var3];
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
      Object[] var9 = (Object[])i.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            i.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/EW", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = h.putIfAbsent(var14, var17);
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

   private static int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = b(var4, var5);
      var1.setTarget(MethodHandles.insertArguments("a", 0, var4, var5, var7));
      return var7;
   }

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/EW" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
