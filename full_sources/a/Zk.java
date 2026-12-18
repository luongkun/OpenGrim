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

public class Zk extends Z2<qE> {
   public static final Zk Z;
   private static final long a = odd.UG(MethodHandles.lookup().lookupClass());
   private static final String[] c;
   private static final ConcurrentMap d;
   private static final Map e = new HashMap(13);

   private Zk(long var1) {
      var1 = a ^ var1;
      super(
         new C7(
            a<"b">(22419, 654717959711980429L ^ var1),
            List.of(
               new rr(a<"b">(13507, 3652975277249730768L ^ var1), new lR(f9.B, a<"b">(30466, 1741930885008349983L ^ var1), true), false),
               new rr(a<"b">(18153, 2940358429192579824L ^ var1), new lR(f9.q, null, false), false)
            ),
            List.of(
               new Bn(a<"b">(12224, 4488344504249844696L ^ var1), null),
               new Bn(a<"b">(3199, 7586735456809001056L ^ var1), null),
               new Bn(a<"b">(787, 3593457432519356161L ^ var1), null),
               new Bn(a<"b">(2928, 3072274633619515243L ^ var1), null),
               new Bn(a<"b">(24516, 666962156274283477L ^ var1), null),
               new Bn(a<"b">(28791, 7337079037020658791L ^ var1), null),
               new Bn(a<"b">(2757, 6370556409651504857L ^ var1), null),
               new Bn(a<"b">(31133, 6997635506893936007L ^ var1), null)
            )
         ),
         qE.class
      );
   }

   @Override
   public List<_A<?>> d() {
      return List.of(_q.K);
   }

   public My n(qE var1, int var2) {
      try {
         switch (var2) {
            case 0:
               return var1.FL;
            case 1:
               return var1.O;
            default:
               throw this.W(var2);
         }
      } catch (Pl var3) {
         throw a(var3);
      }
   }

   public f3 c(qE var1, int var2) {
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

   public qE K() {
      return new qE();
   }

   static {
      long var9 = a ^ 106429320133911L;
      long var11 = var9 ^ 58699590320079L;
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
      String var4 = "|Q\u0093\u0007âÁ\u0090ï|\u009d\u0001©ûÙ\u0002ÄXß)t\u0012ù\u001a:\u0018\u0087_?0íqÑ©\u0085\u0017î\u0019s\u0004'?Ï\u008c\\¨ÓÄpO Î&+ØëÊÑ¤õ\u0098\u009c\u0092(\u0007va\u0090|B\u0087ÏÌÇ² Z\u0095\"}!kÆ\u0010VÌ¦\u007f\u001cö\u0001s\u009fï õ\u0018^)] =gëV\u007f\u0099\u008d\u0015ä&\u008f\u008bQFÿ\u001cÔ«\u0089ú%ñÒrÆ\\iT.ú¾\u0098 ¿er\u0097\u0080\u0017L;¶\u001bÍ)³äb³\n,\u008b\u001b \u0012¡5:Û\u0093(\rÈ\u0089e \u001e.\u001dz6]\u001c\u0092-«ÖÂzl¢\u008cö\u001aÒÌí\u007fXÜ)`3\u000fj\u0093U` :çtTWV\u009eÚ\u009cìÆâ\u0010ËY»\r\u001c\u009b6w«U\u0092gg)¬¤±1»\u0010\u0082\u0099dT3úÂ\u000bCåT;Ù+\u008a\u000b µ®\u0089cDx\u0006é\u0092U\tÆì.2PQÈaS*\u0092Í2q´èïÀ¦Ç6";
      int var6 = "|Q\u0093\u0007âÁ\u0090ï|\u009d\u0001©ûÙ\u0002ÄXß)t\u0012ù\u001a:\u0018\u0087_?0íqÑ©\u0085\u0017î\u0019s\u0004'?Ï\u008c\\¨ÓÄpO Î&+ØëÊÑ¤õ\u0098\u009c\u0092(\u0007va\u0090|B\u0087ÏÌÇ² Z\u0095\"}!kÆ\u0010VÌ¦\u007f\u001cö\u0001s\u009fï õ\u0018^)] =gëV\u007f\u0099\u008d\u0015ä&\u008f\u008bQFÿ\u001cÔ«\u0089ú%ñÒrÆ\\iT.ú¾\u0098 ¿er\u0097\u0080\u0017L;¶\u001bÍ)³äb³\n,\u008b\u001b \u0012¡5:Û\u0093(\rÈ\u0089e \u001e.\u001dz6]\u001c\u0092-«ÖÂzl¢\u008cö\u001aÒÌí\u007fXÜ)`3\u000fj\u0093U` :çtTWV\u009eÚ\u009cìÆâ\u0010ËY»\r\u001c\u009b6w«U\u0092gg)¬¤±1»\u0010\u0082\u0099dT3úÂ\u000bCåT;Ù+\u008a\u000b µ®\u0089cDx\u0006é\u0092U\tÆì.2PQÈaS*\u0092Í2q´èïÀ¦Ç6"
         .length();
      char var3 = 24;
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
                     Z = new Zk(var11);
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

                  var4 = "Ü2ëóNóyË=ê/Ü{®A¡\u001e]\u001d\u0019×\u009c¦ñ`Ã!±\bËãS\u0018¨ö:Íå ñ\u0097Å0\u0015\u0016VåÀ\u0011ÃÔÊõÌ´®»";
                  var6 = "Ü2ëóNóyË=ê/Ü{®A¡\u001e]\u001d\u0019×\u009c¦ñ`Ã!±\bËãS\u0018¨ö:Íå ñ\u0097Å0\u0015\u0016VåÀ\u0011ÃÔÊõÌ´®»".length();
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 28355;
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
         throw new RuntimeException("a/Zk", var11);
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
         throw new RuntimeException("a/Zk" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
