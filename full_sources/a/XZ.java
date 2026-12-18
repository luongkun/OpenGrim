package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public class XZ extends PC<cd> {
   public static final XZ T;
   private static final long a = odd.yG(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map e = new HashMap(13);

   private XZ(long var1) {
      var1 = a ^ var1;
      super(
         new ma(
            a<"n">(20149, 9192629183474529618L ^ var1),
            List.of(
               new CNr(a<"n">(29903, 3901097075291213606L ^ var1), new lR(f9.g, null, false), true),
               new CNr(a<"n">(297, 5421170660289198787L ^ var1), new lR(f9.g, null, false), true),
               new CNr(a<"n">(19029, 8696867208887595449L ^ var1), new lR(f9.K, null, false), true),
               new CNr(a<"n">(27869, 1473057975943354168L ^ var1), new lR(f9.c, a<"n">(29610, 5475165830892144706L ^ var1), false), false),
               new CNr(a<"n">(2259, 3916242264396804925L ^ var1), new lR(f9.q, null, false), true),
               new CNr(a<"n">(27561, 7616782404949758031L ^ var1), new lR(f9.q, null, false), true),
               new CNr(a<"n">(15407, 6505970154675570624L ^ var1), new lR(f9.g, null, false), true),
               new CNr(a<"n">(8000, 4920200489880757421L ^ var1), new lR(f9.q, null, false), true),
               new CNr(a<"n">(27546, 2735555302023286897L ^ var1), new lR(f9.c, a<"n">(29610, 5475165830892144706L ^ var1), false), false),
               new CNr(a<"n">(22705, 4564753358856741717L ^ var1), new lR(f9.q, null, false), true)
            ),
            List.of(),
            List.of()
         ),
         cd.class
      );
   }

   @Override
   public List<_A<?>> s() {
      return List.of(_I.U);
   }

   public HQ H(cd var1, int var2) {
      try {
         switch (var2) {
            case 0:
               return var1.h;
            case 1:
               return var1.Q;
            case 2:
               return var1.H;
            case 3:
               return var1.G;
            case 4:
               return var1.D;
            case 5:
               return var1.O;
            case 6:
               return var1.w;
            case 7:
               return var1.x;
            case 8:
               return var1.M;
            case 9:
               return var1.p;
            default:
               throw this.b(var2);
         }
      } catch (Pl var3) {
         throw a(var3);
      }
   }

   public void p(cd var1, int var2, DA var3) {
      switch (var2) {
         default:
            throw this.F(var2);
      }
   }

   public Object j(cd var1, int var2) {
      throw this.P(var2);
   }

   static {
      long var9 = a ^ 51504620823958L;
      long var11 = var9 ^ 115179907776143L;
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var9 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var9 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var7 = new String[12];
      int var5 = 0;
      String var4 = "\u0090'ØUI~\u007f\u0015å\u0091Nu\u0018Y\u009c1\u0010N!m\u007fªú:,\rÛ\u0000\u0012Åî%å\u0018Â\u000fO0\u0085\u0092Þ\u0084vÏ\u0094l\u0012K.°\u0098ú¿\u001cÖ/{\u009f\u0010\u001cß,/\u0094ñ\u008a´=c)È\u0001W/\u0086 øö¥¨,\u001a\u0091Ö¿\u001cç'\u0003E÷\u000bg\u0093`ßu×-Ó\u001a×\u009bj\u0091\u008dSR\u0010\u008fðÆÜ3w·\u009b\tÁ13°µ¨\u009d\u0010*ÔECzÔû!r©{p¾h\u0098A\u0010\r?:LÊK\u001e|Hî/-ëW\u0089Ê ëóõÆ*©´\u0083\u0094\u009fß®-VMÏç~á\u0005\u0012\u0083\u001c\u0085(Øåí\u008a\u0005k\u007f\u0010u+/[\u008f\u0099.WS\u009eÉÐ_ø0\u001b";
      int var6 = "\u0090'ØUI~\u007f\u0015å\u0091Nu\u0018Y\u009c1\u0010N!m\u007fªú:,\rÛ\u0000\u0012Åî%å\u0018Â\u000fO0\u0085\u0092Þ\u0084vÏ\u0094l\u0012K.°\u0098ú¿\u001cÖ/{\u009f\u0010\u001cß,/\u0094ñ\u008a´=c)È\u0001W/\u0086 øö¥¨,\u001a\u0091Ö¿\u001cç'\u0003E÷\u000bg\u0093`ßu×-Ó\u001a×\u009bj\u0091\u008dSR\u0010\u008fðÆÜ3w·\u009b\tÁ13°µ¨\u009d\u0010*ÔECzÔû!r©{p¾h\u0098A\u0010\r?:LÊK\u001e|Hî/-ëW\u0089Ê ëóõÆ*©´\u0083\u0094\u009fß®-VMÏç~á\u0005\u0012\u0083\u001c\u0085(Øåí\u008a\u0005k\u007f\u0010u+/[\u008f\u0099.WS\u009eÉÐ_ø0\u001b"
         .length();
      char var3 = 16;
      int var14 = -1;

      label27:
      while (true) {
         String var15 = var4.substring(++var14, var14 + var3);
         byte var10001 = -1;

         while (true) {
            byte[] var8 = var0.doFinal(var15.getBytes("ISO-8859-1"));
            String var21 = a(var8).intern();
            switch (var10001) {
               case 0:
                  var7[var5++] = var21;
                  if ((var14 += var3) >= var6) {
                     b = var7;
                     c = new ConcurrentHashMap();
                     T = new XZ(var11);
                     return;
                  }

                  var3 = var4.charAt(var14);
                  break;
               default:
                  var7[var5++] = var21;
                  if ((var14 += var3) < var6) {
                     var3 = var4.charAt(var14);
                     continue label27;
                  }

                  var4 = "6q2Ñ¦eY\u0013W\u0087ào8·ô_ C.>@s¯«z|¥E\u001c1*CäD\u0090µ\u0086öÅQ0X©Y_Ð\u001fiÄ";
                  var6 = "6q2Ñ¦eY\u0013W\u0087ào8·ô_ C.>@s¯«z|¥E\u001c1*CäD\u0090µ\u0086öÅQ0X©Y_Ð\u001fiÄ".length();
                  var3 = 16;
                  var14 = -1;
            }

            var15 = var4.substring(++var14, var14 + var3);
            var10001 = 0;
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

   private static String a(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 8437;
      UUID var10 = new UUID(var5, var1);
      Object var10000 = c.get(var10);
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
         throw new RuntimeException("a/XZ", var11);
      }

      byte[] var6 = new byte[8];
      var6[0] = (byte)(var1 >>> 56);

      for (int var7 = 1; var7 < 8; var7++) {
         var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
      }

      DESKeySpec var12 = new DESKeySpec(var6);
      SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var12);
      ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
      byte[] var9 = b[var5].getBytes("ISO-8859-1");
      String var13 = a(((Cipher)var4[0]).doFinal(var9));
      var10000 = c.putIfAbsent(var10, var13);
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
         throw new RuntimeException("a/XZ" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
