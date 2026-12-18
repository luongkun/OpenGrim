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

public class rx extends r3 {
   private static final long c = odd.mG(MethodHandles.lookup().lookupClass());
   private static final String[] d;
   private static final ConcurrentMap g;
   private static final Map i = new HashMap(13);
   private static final long[] j;
   private static final ConcurrentMap k;
   private static final Map l;

   public rx(bu var1) {
      long var2 = c ^ 5676319581750L;
      int[] var10002 = new int[c<"f">(24623, 1265846001512958264L ^ var2)];
      var10002[0] = c<"f">(14693, 7958805975560851574L ^ var2);
      var10002[1] = c<"f">(6087, 6567533068465684167L ^ var2);
      var10002[2] = c<"f">(32542, 2042223757417666074L ^ var2);
      var10002[3] = c<"f">(6586, 8150785190891335858L ^ var2);
      var10002[4] = c<"f">(31304, 9055410519232762703L ^ var2);
      var10002[5] = c<"f">(23934, 4839017197628388463L ^ var2);
      var10002[c<"f">(21046, 9077516205712210736L ^ var2)] = c<"f">(6087, 6567533068465684167L ^ var2);
      var10002[c<"f">(9838, 180436139425435500L ^ var2)] = c<"f">(15830, 4052662976333386967L ^ var2);
      var10002[c<"f">(28544, 1568507969528972942L ^ var2)] = c<"f">(31304, 9055410519232762703L ^ var2);
      var10002[c<"f">(97, 1394723052897479010L ^ var2)] = c<"f">(21012, 6621371527122483993L ^ var2);
      var10002[c<"f">(2726, 7346675324619891625L ^ var2)] = c<"f">(20393, 5829517291796227746L ^ var2);
      var10002[c<"f">(5424, 2993380063364103208L ^ var2)] = c<"f">(17820, 7925292072196762766L ^ var2);
      var10002[c<"f">(29487, 7368768322739329571L ^ var2)] = c<"f">(3169, 2943645414548186475L ^ var2);
      var10002[c<"f">(3477, 1042294782494942339L ^ var2)] = c<"f">(26453, 3532904850204446277L ^ var2);
      var10002[c<"f">(29070, 7077739728794572939L ^ var2)] = c<"f">(3169, 2943645414548186475L ^ var2);
      var10002[c<"f">(5495, 5966848616631254142L ^ var2)] = c<"f">(17820, 7925292072196762766L ^ var2);
      var10002[c<"f">(26033, 9141365735517277348L ^ var2)] = c<"f">(19223, 1658686087094166019L ^ var2);
      super(var1, N9.N(var10002));
   }

   @Override
   public CN5 n(cp var1) {
      return var1.P;
   }

   @Override
   public boolean z() {
      return _P.w().m(hF.class).L();
   }

   @Override
   public void F(cp var1) {
      long var2 = c ^ 105442159057983L;
      hF var4 = _P.w().m(hF.class);
      long var5 = var4.v().J();
      int var7 = (int)wK.W(var4.f() - var5, 0L, var4.f());
      int var8 = v_.v(Math.max(var4.f(), v_.v(var4.o().w())));
      var1.P.I(a<"v">(28159, 3389191325299255947L ^ var2), var7, a<"v">(14818, 8492563407368257175L ^ var2), U, false, var8);
   }

   static {
      long var11 = c ^ 18571598932811L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[2];
      int var18 = 0;
      String var17 = "yØ\u0097¤æÑul\u0095\u0003\u0007æÔD\u001d\u001e]¾O\u008b\u000fæ%ûQ}=ºVGGÙ\u0010Ùñ\u0086\u001f\u0006\u000fáÂ\u009fW\u008b·®\u0081t.";
      int var19 = "yØ\u0097¤æÑul\u0095\u0003\u0007æÔD\u001d\u001e]¾O\u008b\u000fæ%ûQ}=ºVGGÙ\u0010Ùñ\u0086\u001f\u0006\u000fáÂ\u009fW\u008b·®\u0081t.".length();
      char var16 = ' ';
      int var15 = -1;

      while (true) {
         byte[] var21 = var13.doFinal(var17.substring(++var15, var15 + var16).getBytes("ISO-8859-1"));
         String var30 = a(var21).intern();
         int var10001 = -1;
         var20[var18++] = var30;
         if ((var15 += var16) >= var19) {
            d = var20;
            g = new ConcurrentHashMap();
            l = new HashMap(13);
            Cipher var0;
            var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
            var10002 = SecretKeyFactory.getInstance("DES");
            var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

            for (int var1 = 1; var1 < 8; var1++) {
               var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
            }

            var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
            long[] var6 = new long[25];
            int var3 = 0;
            String var4 = "#'o\u0094¸$6__tóé\u00154×\u0007\u008dßÂâås\u009cOÙ\u007f\r\"e\u0086;\u0007\u0011\u0089v\u0006Äÿ\u0005½À¬=¯9ZÀÚ¼\u001bÜ\u000f\u0089éú\u000ek·l8R\u0082\u0093O?\u0099¢îø\bßßUg\u0087\tÜ'<w\u0080ðmßqÆrÑ\u008eÈ'L½;\n7Î%Ã:\u0082\u0000â´uî\u0018Z\tOÚhx_ZyWq4È£\u0010\u0093ÓK:\u007f,£\r÷ÉÌLÎç\f,A\u0090ödl·g\u0098¡îÈÚñ%?§Ñ\u000e\u009bÝ\u009dJu1Æ+&«mç`B²ÂÙ\rÜpÒCw\u0091\u009aÝÂ6";
            int var5 = "#'o\u0094¸$6__tóé\u00154×\u0007\u008dßÂâås\u009cOÙ\u007f\r\"e\u0086;\u0007\u0011\u0089v\u0006Äÿ\u0005½À¬=¯9ZÀÚ¼\u001bÜ\u000f\u0089éú\u000ek·l8R\u0082\u0093O?\u0099¢îø\bßßUg\u0087\tÜ'<w\u0080ðmßqÆrÑ\u008eÈ'L½;\n7Î%Ã:\u0082\u0000â´uî\u0018Z\tOÚhx_ZyWq4È£\u0010\u0093ÓK:\u007f,£\r÷ÉÌLÎç\f,A\u0090ödl·g\u0098¡îÈÚñ%?§Ñ\u000e\u009bÝ\u009dJu1Æ+&«mç`B²ÂÙ\rÜpÒCw\u0091\u009aÝÂ6"
               .length();
            byte var2 = 0;

            label32:
            while (true) {
               var10001 = var2;
               var2 += 8;
               byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
               long[] var25 = var6;
               var10001 = var3++;
               long var33 = (var7[0] & 255L) << 56
                  | (var7[1] & 255L) << 48
                  | (var7[2] & 255L) << 40
                  | (var7[3] & 255L) << 32
                  | (var7[4] & 255L) << 24
                  | (var7[5] & 255L) << 16
                  | (var7[6] & 255L) << 8
                  | var7[7] & 255L;
               byte var36 = -1;

               while (true) {
                  long var8 = var33;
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
                  long var38 = (var10[0] & 255L) << 56
                     | (var10[1] & 255L) << 48
                     | (var10[2] & 255L) << 40
                     | (var10[3] & 255L) << 32
                     | (var10[4] & 255L) << 24
                     | (var10[5] & 255L) << 16
                     | (var10[6] & 255L) << 8
                     | var10[7] & 255L;
                  switch (var36) {
                     case 0:
                        var25[var10001] = var38;
                        if (var2 >= var5) {
                           j = var6;
                           k = new ConcurrentHashMap();
                           return;
                        }
                        break;
                     default:
                        var25[var10001] = var38;
                        if (var2 < var5) {
                           continue label32;
                        }

                        var4 = "a\u0094¬Ò¡\u009c,\u000fz\u0098§ |\u0003\u0082ì";
                        var5 = "a\u0094¬Ò¡\u009c,\u000fz\u0098§ |\u0003\u0082ì".length();
                        var2 = 0;
                  }

                  byte var29 = var2;
                  var2 += 8;
                  var7 = var4.substring(var29, var2).getBytes("ISO-8859-1");
                  var25 = var6;
                  var10001 = var3++;
                  var33 = (var7[0] & 255L) << 56
                     | (var7[1] & 255L) << 48
                     | (var7[2] & 255L) << 40
                     | (var7[3] & 255L) << 32
                     | (var7[4] & 255L) << 24
                     | (var7[5] & 255L) << 16
                     | (var7[6] & 255L) << 8
                     | var7[7] & 255L;
                  var36 = 0;
               }
            }
         }

         var16 = var17.charAt(var15);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 12808;
      UUID var10 = new UUID(var5, var1);
      Object var10000 = g.get(var10);
      if (var10000 != null) {
         return (String)var10000;
      }

      Object[] var4;
      try {
         Long var3 = Thread.currentThread().threadId();
         var4 = (Object[])i.get(var3);
         if (var4 == null) {
            var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            i.put(var3, var4);
         }
      } catch (Exception var11) {
         throw new RuntimeException("a/rx", var11);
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
      var10000 = g.putIfAbsent(var10, var13);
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
         throw new RuntimeException("a/rx" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int c(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 9844;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = k.get(var14);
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
      long var5 = j[var3];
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
      Object[] var9 = (Object[])l.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            l.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/rx", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = k.putIfAbsent(var14, var17);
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

   private static int c(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = c(var4, var5);
      var1.setTarget(MethodHandles.insertArguments("b", 0, var4, var5, var7));
      return var7;
   }

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/rx" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
