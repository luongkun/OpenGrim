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

public class Xu extends PC<CNh> {
   public static final Xu L;
   private static final long a = odd.sG(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map e = new HashMap(13);

   private Xu(long var1) {
      var1 = a ^ var1;
      super(
         new ma(
            a<"l">(11781, 4284949459588669653L ^ var1),
            List.of(
               new CNr(a<"l">(10681, 1666487176719230828L ^ var1), new lR(f9.K, null, false), true),
               new CNr(a<"l">(25337, 7149263351015484459L ^ var1), new lR(f9.U, null, false), true),
               new CNr(a<"l">(4583, 4325217692601769788L ^ var1), new lR(f9.q, null, false), true),
               new CNr(a<"l">(26838, 7472054236742919682L ^ var1), new lR(f9.q, null, false), true),
               new CNr(a<"l">(9294, 5318777779674409631L ^ var1), new lR(f9.q, null, false), true),
               new CNr(a<"l">(8222, 30902182896004809L ^ var1), new lR(f9.U, null, false), true),
               new CNr(a<"l">(14316, 2572405335982242111L ^ var1), new lR(f9.B, a<"l">(8203, 7350140674634641117L ^ var1), false), true),
               new CNr(a<"l">(25693, 5463634697024350855L ^ var1), new lR(f9.K, null, false), true)
            ),
            List.of(),
            List.of()
         ),
         CNh.class
      );
   }

   @Override
   public List<_A<?>> s() {
      return List.of(SX.v);
   }

   public HQ l(CNh var1, int var2) {
      try {
         switch (var2) {
            case 0:
               return var1.P;
            case 1:
               return var1.z;
            case 2:
               return var1.t;
            case 3:
               return var1.L;
            case 4:
               return var1.G;
            case 5:
               return var1.Z;
            case 6:
               return var1.c;
            case 7:
               return var1.p;
            default:
               throw this.b(var2);
         }
      } catch (Pl var3) {
         throw a(var3);
      }
   }

   public void a(CNh var1, int var2, DA var3) {
      switch (var2) {
         default:
            throw this.F(var2);
      }
   }

   public Object V(CNh var1, int var2) {
      throw this.P(var2);
   }

   static {
      long var9 = a ^ 119955133963804L;
      long var11 = var9 ^ 69154049546468L;
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var9 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var9 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var7 = new String[10];
      int var5 = 0;
      String var4 = "\u009c\u0096n\u0003rwYw=ÎÖ1½î@³\u0010\u000efõYµUIþ´\u0088»As\u009e\u0084å ô\u0098\u0099\u0083(!ÃG\u008b4Î\u0080Z\"ÒÒ\u0093M\u0097k\u0015O\b¬o1\u0002\u008eó\u0010×\u0011\u0010R?¨,`Û\u0090Ã/\u009c\u0082 ?ÅR°\u0010x\u0002\u0002á\u0090G2=¹\u000f©\u001e¬Ö\u0000E\u0010\u008c&Ûóoúa\u00068S\u0093\u009eÊÝ\u0095º\u0018æ#E\u008b\u0095ù©\u00adá~²¾\u001f\u001bãÀb/\u0003ø\u001e\u009c]\u001a\u0010\u0083\u0019¾Ñ¼\fqL\tzc@ãE§G";
      int var6 = "\u009c\u0096n\u0003rwYw=ÎÖ1½î@³\u0010\u000efõYµUIþ´\u0088»As\u009e\u0084å ô\u0098\u0099\u0083(!ÃG\u008b4Î\u0080Z\"ÒÒ\u0093M\u0097k\u0015O\b¬o1\u0002\u008eó\u0010×\u0011\u0010R?¨,`Û\u0090Ã/\u009c\u0082 ?ÅR°\u0010x\u0002\u0002á\u0090G2=¹\u000f©\u001e¬Ö\u0000E\u0010\u008c&Ûóoúa\u00068S\u0093\u009eÊÝ\u0095º\u0018æ#E\u008b\u0095ù©\u00adá~²¾\u001f\u001bãÀb/\u0003ø\u001e\u009c]\u001a\u0010\u0083\u0019¾Ñ¼\fqL\tzc@ãE§G"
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
                     L = new Xu(var11);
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

                  var4 = "[\u0087;\u0005ð¿\u0004\u0003\\S£lý¸\u001fÉ\u0010õã.\u0011Ê^Ê½w+\u0087[^\u0087G8";
                  var6 = "[\u0087;\u0005ð¿\u0004\u0003\\S£lý¸\u001fÉ\u0010õã.\u0011Ê^Ê½w+\u0087[^\u0087G8".length();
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 2090;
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
         throw new RuntimeException("a/Xu", var11);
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
         throw new RuntimeException("a/Xu" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
