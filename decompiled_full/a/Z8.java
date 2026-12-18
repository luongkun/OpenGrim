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

public class Z8 extends Z2<OQ> {
   public static final Z8 u;
   private static final long a = odd.YF(MethodHandles.lookup().lookupClass());
   private static final String[] c;
   private static final ConcurrentMap d;
   private static final Map e = new HashMap(13);

   private Z8(long var1) {
      var1 = a ^ var1;
      super(
         new C7(
            a<"f">(27718, 3403035327140534119L ^ var1),
            List.of(
               new rr(a<"f">(12, 6378671706741078825L ^ var1), new lR(f9.q, null, false), false),
               new rr(a<"f">(25328, 8349600968130238938L ^ var1), new lR(f9.g, null, false), false),
               new rr(a<"f">(14721, 7613129541256004261L ^ var1), new lR(f9.U, null, false), false)
            ),
            List.of(
               new Bn(a<"f">(1691, 8972634657624882608L ^ var1), null),
               new Bn(a<"f">(11046, 2762196076295671822L ^ var1), null),
               new Bn(a<"f">(15988, 5001964862097966422L ^ var1), null),
               new Bn(a<"f">(13339, 1401506305666535218L ^ var1), null),
               new Bn(a<"f">(3995, 2330904740950373565L ^ var1), null),
               new Bn(a<"f">(2489, 2877206264142623385L ^ var1), null),
               new Bn(a<"f">(1491, 3278344808783740660L ^ var1), null),
               new Bn(a<"f">(32477, 3317966557331064318L ^ var1), null)
            )
         ),
         OQ.class
      );
   }

   @Override
   public List<_A<?>> d() {
      return List.of();
   }

   public My z(OQ var1, int var2) {
      try {
         switch (var2) {
            case 0:
               return var1.O;
            case 1:
               return var1.nx;
            case 2:
               return var1.nm;
            default:
               throw this.W(var2);
         }
      } catch (Pl var3) {
         throw a(var3);
      }
   }

   public f3 M(OQ var1, int var2) {
      try {
         switch (var2) {
            case 0:
               return var1.q;
            case 1:
               return var1.i;
            case 2:
               return var1.V;
            case 3:
               return var1.g;
            case 4:
               return var1.p;
            case 5:
               return var1.Y;
            case 6:
               return var1.H;
            case 7:
               return var1.Hw;
            default:
               throw this.i(var2);
         }
      } catch (Pl var3) {
         throw a(var3);
      }
   }

   public OQ x() {
      return new OQ();
   }

   static {
      long var9 = a ^ 82022906378349L;
      long var11 = var9 ^ 126736170460658L;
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
      String var4 = "°YH\"rÚ\u0000\u009ao\u0013\u0095\u0000k¦%» S\u000f\u0003òÇïnFDÑoâùèÅk.\u00ad\u0011±Â/og\t§üÊ\u008e#\u008cA\u0018èsõ*Cy\u008dT·Ê+<\u0003Ã.>û\u0091`Fm=¦\u0004\u0018·úT %øñØíbf\u0091â4\u0002Í¾ù]\u008cÊ¹ÍË \n\u0084\u001e·/|´\u0094KR)?\u008cÔþä\u0081ã¶\u008dcÑ[Àø\u0002n\u001b°ðÁ\b Üú\u0090\u009b\u001d}|\u0089\u009cõî¿\fÚ\u0011eüyÑ¾\u001flF\u008d\u0088\u0000$_äLÙ\u0005 \u0002AÆ*2±6tÇëM)súËó\u0097¾-L6D\u0099j¹?D\u001fR\u001fAn\u0010\u001eJ@Ã\u000f\u0001h\u0007VpÎ\u0083å/\u001br\u0010\u0093Û;glÑ¥3×ßë\u0019bJ@Ô\u0010#±\u0000â¿é\u001b¡\u001a:\n\\þ\u0010F¹";
      int var6 = "°YH\"rÚ\u0000\u009ao\u0013\u0095\u0000k¦%» S\u000f\u0003òÇïnFDÑoâùèÅk.\u00ad\u0011±Â/og\t§üÊ\u008e#\u008cA\u0018èsõ*Cy\u008dT·Ê+<\u0003Ã.>û\u0091`Fm=¦\u0004\u0018·úT %øñØíbf\u0091â4\u0002Í¾ù]\u008cÊ¹ÍË \n\u0084\u001e·/|´\u0094KR)?\u008cÔþä\u0081ã¶\u008dcÑ[Àø\u0002n\u001b°ðÁ\b Üú\u0090\u009b\u001d}|\u0089\u009cõî¿\fÚ\u0011eüyÑ¾\u001flF\u008d\u0088\u0000$_äLÙ\u0005 \u0002AÆ*2±6tÇëM)súËó\u0097¾-L6D\u0099j¹?D\u001fR\u001fAn\u0010\u001eJ@Ã\u000f\u0001h\u0007VpÎ\u0083å/\u001br\u0010\u0093Û;glÑ¥3×ßë\u0019bJ@Ô\u0010#±\u0000â¿é\u001b¡\u001a:\n\\þ\u0010F¹"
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
                     c = var7;
                     d = new ConcurrentHashMap();
                     u = new Z8(var11);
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

                  var4 = "=z\u0094Ë \u0082]z&\u00ad\u0088â\u0089\f:c\u008c»\u0013/j\u0000\u0016.\\ñ\u0095bg\u0005Ð°\u00184\u008aiÍ,-§Å\u008c\u0087\u001fo]\u0095'ÿt8^Tó^K\u0092";
                  var6 = "=z\u0094Ë \u0082]z&\u00ad\u0088â\u0089\f:c\u008c»\u0013/j\u0000\u0016.\\ñ\u0095bg\u0005Ð°\u00184\u008aiÍ,-§Å\u008c\u0087\u001fo]\u0095'ÿt8^Tó^K\u0092"
                     .length();
                  var3 = ' ';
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 26300;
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
         throw new RuntimeException("a/Z8", var11);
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
         throw new RuntimeException("a/Z8" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
