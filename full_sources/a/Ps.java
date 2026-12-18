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

public class Ps extends PC<Jq> {
   public static final Ps U;
   private static final long a = odd.OC(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map e = new HashMap(13);

   private Ps(long var1) {
      var1 = a ^ var1;
      super(
         new ma(
            a<"e">(8323, 8799822454660558523L ^ var1),
            List.of(
               new CNr(a<"e">(7544, 9056730721155896133L ^ var1), new lR(f9.c, a<"e">(364, 8059628056958881631L ^ var1), false), false),
               new CNr(a<"e">(23282, 1203833674935080139L ^ var1), new lR(f9.B, a<"e">(7318, 1056251843416806057L ^ var1), true), true),
               new CNr(a<"e">(7739, 2207516220904493061L ^ var1), new lR(f9.U, null, false), true),
               new CNr(a<"e">(13322, 3532157834557717048L ^ var1), new lR(f9.q, null, false), true),
               new CNr(a<"e">(19577, 9012693566758289989L ^ var1), new lR(f9.U, null, false), true),
               new CNr(a<"e">(28212, 8585468757773950990L ^ var1), new lR(f9.g, null, false), true),
               new CNr(a<"e">(5781, 1765409975068350629L ^ var1), new lR(f9.U, null, false), true),
               new CNr(a<"e">(9066, 240377787529456977L ^ var1), new lR(f9.q, null, false), true)
            ),
            List.of(),
            List.of()
         ),
         Jq.class
      );
   }

   @Override
   public List<_A<?>> s() {
      return List.of(SD.p, _8.P);
   }

   public HQ P(Jq var1, int var2) {
      try {
         switch (var2) {
            case 0:
               return var1.p;
            case 1:
               return var1.U;
            case 2:
               return var1.N;
            case 3:
               return var1.o;
            case 4:
               return var1.B;
            case 5:
               return var1.l;
            case 6:
               return var1.x;
            case 7:
               return var1.z;
            default:
               throw this.b(var2);
         }
      } catch (Pl var3) {
         throw a(var3);
      }
   }

   public void U(Jq var1, int var2, DA var3) {
      switch (var2) {
         default:
            throw this.F(var2);
      }
   }

   public Object C(Jq var1, int var2) {
      throw this.P(var2);
   }

   static {
      long var9 = a ^ 82322504878701L;
      long var11 = var9 ^ 81241720411306L;
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var9 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var9 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var7 = new String[11];
      int var5 = 0;
      String var4 = "®³XYÇ0ÇØmhÝÕýÒ\u000f\u0019\u0010ØànñlÆK\u008cn/\u001a%a\u0091=/(Î\u0093 ¦gB^fÈ³\\ÚeeåtÚ´:5\u00adêÇ£\u001a1¢XZon&SgëÒõîeÌ\u0010\u008e\u0098\u008e\u009c=*sàt\u0092Ó*=¦ñÚ\u0010Ñ>\u009dF.Ç=4mLHí\u0083\u001b\u001f\u0086 è!ò\u0004Ô*°\u0099Ü\u0004¿H©óL=?6\u008cÿ\u009dy\u0093\u000eé\u001b{$7\u0018[8\u0010qYý¯6»ãÊÂõ\u0081\u0015Fb\u0011Q\u0010Z\u0015I\u0093-ÑÓ\u0016ï(\"ò0\u008fMÉ\u0010>¢\u008büþ#\u0084v\u009caÛ¢S¨º/";
      int var6 = "®³XYÇ0ÇØmhÝÕýÒ\u000f\u0019\u0010ØànñlÆK\u008cn/\u001a%a\u0091=/(Î\u0093 ¦gB^fÈ³\\ÚeeåtÚ´:5\u00adêÇ£\u001a1¢XZon&SgëÒõîeÌ\u0010\u008e\u0098\u008e\u009c=*sàt\u0092Ó*=¦ñÚ\u0010Ñ>\u009dF.Ç=4mLHí\u0083\u001b\u001f\u0086 è!ò\u0004Ô*°\u0099Ü\u0004¿H©óL=?6\u008cÿ\u009dy\u0093\u000eé\u001b{$7\u0018[8\u0010qYý¯6»ãÊÂõ\u0081\u0015Fb\u0011Q\u0010Z\u0015I\u0093-ÑÓ\u0016ï(\"ò0\u008fMÉ\u0010>¢\u008büþ#\u0084v\u009caÛ¢S¨º/"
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
                     U = new Ps(var11);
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

                  var4 = "ê\u0083\u008b\u0096XCû\u008dº\u000eûÓ¸\u009f\u0087\u0012`k[¿o©ÃmÑÓ=³\u0094¯£\u0080Ü\u0006íÇ2ß\u008e\u0086\u0010¤ûîra©V\u001bÀ¯é\u0093Ð8\u0096´";
                  var6 = "ê\u0083\u008b\u0096XCû\u008dº\u000eûÓ¸\u009f\u0087\u0012`k[¿o©ÃmÑÓ=³\u0094¯£\u0080Ü\u0006íÇ2ß\u008e\u0086\u0010¤ûîra©V\u001bÀ¯é\u0093Ð8\u0096´"
                     .length();
                  var3 = '(';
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 4349;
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
         throw new RuntimeException("a/Ps", var11);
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
         throw new RuntimeException("a/Ps" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
