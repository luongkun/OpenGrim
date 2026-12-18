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
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public class U4 extends UV {
   private static final vQ O;
   private final rm s;
   private final rm q;
   private final ZE d;
   private final Le v;
   private final Le b;
   private static final long e = odd.CH(MethodHandles.lookup().lookupClass());
   private static final String[] i;
   private static final ConcurrentMap j;
   private static final Map k = new HashMap(13);
   private static final long[] p;
   private static final ConcurrentMap w;
   private static final Map z;

   public U4() {
      long var1 = e ^ 7232806169367L;
      super(d<"e">(24939, 3013833418929987223L ^ var1), De.NM, false);
      this.s = this.r(
         N9.N(new int[]{d<"e">(27953, 3895354265276043979L ^ var1), d<"e">(11719, 6411541152169366076L ^ var1), d<"e">(12115, 215873852568932522L ^ var1)}),
         a<"z">(13627, 8572906919125914256L ^ var1)
      );
      this.q = this.r(
         N9.N(new int[]{d<"e">(25946, 8170870338376719010L ^ var1), d<"e">(11719, 6411541152169366076L ^ var1), d<"e">(12115, 215873852568932522L ^ var1)}),
         a<"z">(28178, 45283416335206840L ^ var1)
      );
      this.d = new ZE();
      this.v = this.d.X(0.0F);
      this.b = this.d.X(0.0F);
   }

   @Override
   protected void T(z1 var1) {
      this.v.s(an.L.R(), O);
      this.b.s(yt.R(), O);
      this.s.W(String.valueOf((int)this.v.D()));
      this.q.W(v_.c(this.b.D()));
   }

   static {
      long var27 = e ^ 16844237474454L;
      Cipher var18;
      Cipher var10000 = var18 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var27 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var19 = 1; var19 < 8; var19++) {
         var10003[var19] = (byte)(var27 << var19 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var25 = new String[2];
      int var23 = 0;
      String var22 = "rÿ\u0001É\u0085IûÊ,ßh£>&-ï\u0010!\u0016º>ÌÕ½¼1Ç\tN\u000bJNG";
      int var24 = "rÿ\u0001É\u0085IûÊ,ßh£>&-ï\u0010!\u0016º>ÌÕ½¼1Ç\tN\u000bJNG".length();
      char var21 = 16;
      int var20 = -1;

      while (true) {
         byte[] var26 = var18.doFinal(var22.substring(++var20, var20 + var21).getBytes("ISO-8859-1"));
         String var39 = b(var26).intern();
         int var10001 = -1;
         var25[var23++] = var39;
         if ((var20 += var21) >= var24) {
            i = var25;
            j = new ConcurrentHashMap();
            z = new HashMap(13);
            Cipher var7;
            var10000 = var7 = Cipher.getInstance("DES/CBC/NoPadding");
            var10002 = SecretKeyFactory.getInstance("DES");
            var10003 = new byte[]{(byte)(var27 >>> 56), 0, 0, 0, 0, 0, 0, 0};

            for (int var8 = 1; var8 < 8; var8++) {
               var10003[var8] = (byte)(var27 << var8 * 8 >>> 56);
            }

            var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
            long[] var13 = new long[5];
            int var10 = 0;
            String var11 = "Ô\u0081ÄW¹\u0087\r¡Á\u009aÔðOÛÏ(×)\u0013Õ Ñ¯\u0007";
            int var12 = "Ô\u0081ÄW¹\u0087\r¡Á\u009aÔðOÛÏ(×)\u0013Õ Ñ¯\u0007".length();
            byte var9 = 0;

            label42:
            while (true) {
               var10001 = var9;
               var9 += 8;
               byte[] var14 = var11.substring(var10001, var9).getBytes("ISO-8859-1");
               long[] var32 = var13;
               var10001 = var10++;
               long var42 = (var14[0] & 255L) << 56
                  | (var14[1] & 255L) << 48
                  | (var14[2] & 255L) << 40
                  | (var14[3] & 255L) << 32
                  | (var14[4] & 255L) << 24
                  | (var14[5] & 255L) << 16
                  | (var14[6] & 255L) << 8
                  | var14[7] & 255L;
               byte var47 = -1;

               while (true) {
                  long var15 = var42;
                  byte[] var17 = var7.doFinal(
                     new byte[]{
                        (byte)(var15 >>> 56),
                        (byte)(var15 >>> 48),
                        (byte)(var15 >>> 40),
                        (byte)(var15 >>> 32),
                        (byte)(var15 >>> 24),
                        (byte)(var15 >>> 16),
                        (byte)(var15 >>> 8),
                        (byte)var15
                     }
                  );
                  long var50 = (var17[0] & 255L) << 56
                     | (var17[1] & 255L) << 48
                     | (var17[2] & 255L) << 40
                     | (var17[3] & 255L) << 32
                     | (var17[4] & 255L) << 24
                     | (var17[5] & 255L) << 16
                     | (var17[6] & 255L) << 8
                     | var17[7] & 255L;
                  switch (var47) {
                     case 0:
                        var32[var10001] = var50;
                        if (var9 >= var12) {
                           p = var13;
                           w = new ConcurrentHashMap();
                           Cipher var2;
                           var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
                           var10002 = SecretKeyFactory.getInstance("DES");
                           var10003 = new byte[]{(byte)(var27 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                           for (int var3 = 1; var3 < 8; var3++) {
                              var10003[var3] = (byte)(var27 << var3 * 8 >>> 56);
                           }

                           var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                           long var4 = -7459307186963859970L;
                           byte[] var6 = var2.doFinal(
                              new byte[]{
                                 (byte)(var4 >>> 56),
                                 (byte)(var4 >>> 48),
                                 (byte)(var4 >>> 40),
                                 (byte)(var4 >>> 32),
                                 (byte)(var4 >>> 24),
                                 (byte)(var4 >>> 16),
                                 (byte)(var4 >>> 8),
                                 (byte)var4
                              }
                           );
                           long var45 = (var6[0] & 255L) << 56
                              | (var6[1] & 255L) << 48
                              | (var6[2] & 255L) << 40
                              | (var6[3] & 255L) << 32
                              | (var6[4] & 255L) << 24
                              | (var6[5] & 255L) << 16
                              | (var6[6] & 255L) << 8
                              | var6[7] & 255L;
                           byte var38 = -1;
                           long var0 = var45;
                           O = vQ.Q(var0, Lx.w);
                           return;
                        }
                        break;
                     default:
                        var32[var10001] = var50;
                        if (var9 < var12) {
                           continue label42;
                        }

                        var11 = "\u001b\u0017*\u0001\u0006Îé³\u008f>q4?ÇøO";
                        var12 = "\u001b\u0017*\u0001\u0006Îé³\u008f>q4?ÇøO".length();
                        var9 = 0;
                  }

                  byte var37 = var9;
                  var9 += 8;
                  var14 = var11.substring(var37, var9).getBytes("ISO-8859-1");
                  var32 = var13;
                  var10001 = var10++;
                  var42 = (var14[0] & 255L) << 56
                     | (var14[1] & 255L) << 48
                     | (var14[2] & 255L) << 40
                     | (var14[3] & 255L) << 32
                     | (var14[4] & 255L) << 24
                     | (var14[5] & 255L) << 16
                     | (var14[6] & 255L) << 8
                     | var14[7] & 255L;
                  var47 = 0;
               }
            }
         }

         var21 = var22.charAt(var20);
      }
   }

   private static String b(byte[] var0) {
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 20252;
      UUID var10 = new UUID(var5, var1);
      Object var10000 = j.get(var10);
      if (var10000 != null) {
         return (String)var10000;
      }

      Object[] var4;
      try {
         Long var3 = Thread.currentThread().threadId();
         var4 = (Object[])k.get(var3);
         if (var4 == null) {
            var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            k.put(var3, var4);
         }
      } catch (Exception var11) {
         throw new RuntimeException("a/U4", var11);
      }

      byte[] var6 = new byte[8];
      var6[0] = (byte)(var1 >>> 56);

      for (int var7 = 1; var7 < 8; var7++) {
         var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
      }

      DESKeySpec var12 = new DESKeySpec(var6);
      SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var12);
      ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
      byte[] var9 = i[var5].getBytes("ISO-8859-1");
      String var13 = b(((Cipher)var4[0]).doFinal(var9));
      var10000 = j.putIfAbsent(var10, var13);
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
         throw new RuntimeException("a/U4" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int d(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 22350;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = w.get(var14);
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
      long var5 = p[var3];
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
         throw new RuntimeException("a/U4", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = w.putIfAbsent(var14, var17);
      if (var10000 == null) {
         var10000 = var17;
      }

      return (Integer)var10000;
   }

   private static int c(int var0, long var1, int var3, int var4, long var5) {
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
      var1.setTarget(MethodHandles.insertArguments("c", 0, var4, var5, var7));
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
         throw new RuntimeException("a/U4" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
