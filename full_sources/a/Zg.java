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

public class Zg extends Z2<Op> {
   public static final Zg w;
   private static final long a = odd.yF(MethodHandles.lookup().lookupClass());
   private static final String[] c;
   private static final ConcurrentMap d;
   private static final Map e = new HashMap(13);

   private Zg(long var1) {
      var1 = a ^ var1;
      super(
         new C7(
            a<"b">(10117, 4453093936908147809L ^ var1),
            List.of(
               new rr(a<"b">(2316, 5563725401929233135L ^ var1), new lR(f9.K, null, false), false),
               new rr(a<"b">(15532, 1425276622815889222L ^ var1), new lR(f9.q, null, false), false),
               new rr(a<"b">(28040, 7133677236801001059L ^ var1), new lR(f9.B, a<"b">(508, 3778099414125361691L ^ var1), false), false)
            ),
            List.of(
               new Bn(a<"b">(21884, 1805603745741598365L ^ var1), null),
               new Bn(a<"b">(9293, 5935551119096618912L ^ var1), null),
               new Bn(a<"b">(15757, 5338195585142687336L ^ var1), null),
               new Bn(a<"b">(2501, 1747861696664384045L ^ var1), null),
               new Bn(a<"b">(1567, 8020155846436306429L ^ var1), null),
               new Bn(a<"b">(30496, 2861750813696609472L ^ var1), null),
               new Bn(a<"b">(9658, 9006280156218695260L ^ var1), null),
               new Bn(a<"b">(20879, 7174404869712996966L ^ var1), null)
            )
         ),
         Op.class
      );
   }

   @Override
   public List<_A<?>> d() {
      return List.of(SX.v);
   }

   public My D(Op var1, int var2) {
      try {
         switch (var2) {
            case 0:
               return var1.Cu;
            case 1:
               return var1.O;
            case 2:
               return var1.Cl;
            default:
               throw this.W(var2);
         }
      } catch (Pl var3) {
         throw a(var3);
      }
   }

   public f3 m(Op var1, int var2) {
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

   public Op N() {
      return new Op();
   }

   static {
      long var9 = a ^ 133204912490206L;
      long var11 = var9 ^ 121678157479240L;
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var9 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var9 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var7 = new String[13];
      int var5 = 0;
      String var4 = "tßÇÑÞ*\u0004ùíéò\u009b?\u001a,¼\u0018\u001cé\u0014\u0017)jæõð\n\u0011ä,/\u0000\u0003ß~Ff\u000bÌä·\u0010|¨$\n-\u001a}l\u001at§_zç÷Ê âäÌÆ\u0080Ué²d°\b4¯¬ãÃsºû-ìÊ\u0095¾\u008eÂ\u007fÖ\u0080¦,  ßÞÌU\u0011\u001d/\u009d·\u0089+¿~\"Ç\u001d\u009aë5Âs¶ó7yÎ\u0083ÔkEQ\u009c \tÍ\u008c\"Ëû\u008d,2Ë \u001c\u009d\u000e\u0088N\u0082\u0080K\u0099èx\u0084z:\réEäR\u000bØ\u00106r\u001c\u000f=ªQÙ\u0007j\u008b\u0005\u0005ý\u0090\u009a Gº\u008e×asÚ×A\u001b^ÿ#,I~=¸$·\u009d\u007fÍ\u0089Ø2?i\u0097Å\t\u0001\u0010YÄ\u008d\u0082Ånê\u0002©ÖìU´\u0094ý¡ ÓÙl\u0085q\u0098OO(\u007f\u0086H\u001b3\u0017|Ã¢±dT\u000e\u0000,¤ ¦\u008b\u0086é\u008b°\u0010\u00997\u0015*o\f\u0093ý\u0001QäÍ'ò\u0091È";
      int var6 = "tßÇÑÞ*\u0004ùíéò\u009b?\u001a,¼\u0018\u001cé\u0014\u0017)jæõð\n\u0011ä,/\u0000\u0003ß~Ff\u000bÌä·\u0010|¨$\n-\u001a}l\u001at§_zç÷Ê âäÌÆ\u0080Ué²d°\b4¯¬ãÃsºû-ìÊ\u0095¾\u008eÂ\u007fÖ\u0080¦,  ßÞÌU\u0011\u001d/\u009d·\u0089+¿~\"Ç\u001d\u009aë5Âs¶ó7yÎ\u0083ÔkEQ\u009c \tÍ\u008c\"Ëû\u008d,2Ë \u001c\u009d\u000e\u0088N\u0082\u0080K\u0099èx\u0084z:\réEäR\u000bØ\u00106r\u001c\u000f=ªQÙ\u0007j\u008b\u0005\u0005ý\u0090\u009a Gº\u008e×asÚ×A\u001b^ÿ#,I~=¸$·\u009d\u007fÍ\u0089Ø2?i\u0097Å\t\u0001\u0010YÄ\u008d\u0082Ånê\u0002©ÖìU´\u0094ý¡ ÓÙl\u0085q\u0098OO(\u007f\u0086H\u001b3\u0017|Ã¢±dT\u000e\u0000,¤ ¦\u008b\u0086é\u008b°\u0010\u00997\u0015*o\f\u0093ý\u0001QäÍ'ò\u0091È"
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
                     w = new Zg(var11);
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

                  var4 = "XÑf¼ZÂîÆþ6¥è\u001d\u0090\bè³¾Ô}Ö\u0007\u009bH ó\u0095¢\u0082\u000f\u0086?æ\u0086Ø9\u009f3Él¢Ý¡äþ5Øo\u0000Ê2\u008a¡óSí\u009c";
                  var6 = "XÑf¼ZÂîÆþ6¥è\u001d\u0090\bè³¾Ô}Ö\u0007\u009bH ó\u0095¢\u0082\u000f\u0086?æ\u0086Ø9\u009f3Él¢Ý¡äþ5Øo\u0000Ê2\u008a¡óSí\u009c".length();
                  var3 = 24;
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 119;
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
         throw new RuntimeException("a/Zg", var11);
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
         throw new RuntimeException("a/Zg" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
