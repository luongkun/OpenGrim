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

public class Zl extends Z2<OG> {
   public static final Zl W;
   private static final long a = odd.qG(MethodHandles.lookup().lookupClass());
   private static final String[] c;
   private static final ConcurrentMap d;
   private static final Map e = new HashMap(13);

   private Zl(long var1) {
      var1 = a ^ var1;
      super(
         new C7(
            a<"j">(31104, 3480221754906296813L ^ var1),
            List.of(
               new rr(a<"j">(12080, 1105659609212884818L ^ var1), new lR(f9.K, null, false), false),
               new rr(a<"j">(30967, 3523626468750999703L ^ var1), new lR(f9.U, null, false), false),
               new rr(a<"j">(1119, 6240708502146202675L ^ var1), new lR(f9.q, null, false), false),
               new rr(a<"j">(4220, 5687193824918186008L ^ var1), new lR(f9.q, null, false), false),
               new rr(a<"j">(27081, 5334179224342319521L ^ var1), new lR(f9.q, null, false), false),
               new rr(a<"j">(27134, 8700421099471851920L ^ var1), new lR(f9.U, null, false), false),
               new rr(a<"j">(10658, 6188171442921116097L ^ var1), new lR(f9.B, a<"j">(6632, 298987687097934232L ^ var1), false), false),
               new rr(a<"j">(5981, 6734227658762465083L ^ var1), new lR(f9.K, null, false), false)
            ),
            List.of(
               new Bn(a<"j">(25120, 4370353102406474321L ^ var1), null),
               new Bn(a<"j">(32352, 7644089001868281351L ^ var1), null),
               new Bn(a<"j">(28210, 8897707178992522840L ^ var1), null),
               new Bn(a<"j">(16019, 7179033433706465020L ^ var1), null),
               new Bn(a<"j">(19568, 4698412916762735641L ^ var1), null),
               new Bn(a<"j">(29316, 5972043313040313057L ^ var1), null),
               new Bn(a<"j">(11459, 5050057900206658728L ^ var1), null),
               new Bn(a<"j">(16268, 5898115901953148909L ^ var1), null)
            )
         ),
         OG.class
      );
   }

   @Override
   public List<_A<?>> d() {
      return List.of(SX.v);
   }

   public My g(OG var1, int var2) {
      try {
         switch (var2) {
            case 0:
               return var1.ZS;
            case 1:
               return var1.ZO;
            case 2:
               return var1.ZV;
            case 3:
               return var1.O;
            case 4:
               return var1.ZP;
            case 5:
               return var1.Z0;
            case 6:
               return var1.Zz;
            case 7:
               return var1.ZM;
            default:
               throw this.W(var2);
         }
      } catch (Pl var3) {
         throw a(var3);
      }
   }

   public f3 u(OG var1, int var2) {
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

   public OG R() {
      return new OG();
   }

   static {
      long var9 = a ^ 69978174934174L;
      long var11 = var9 ^ 70982427714979L;
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var9 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var9 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var7 = new String[18];
      int var5 = 0;
      String var4 = "q[UwÁ\u001b\u001fC\u0006ªIEÖ¬ÐÛ\u0010òýÖ X\u008c ýøÈ³Û9_Lõ\u0010o»)¹\u0089Q\u0006\u0083p´\u0004\u0097Ù<ÝW\u0010\u008cn\u008b±Wâij\u0012ËçV6\bz~ ®\"yD\u0015o1Y\u0018±\u0080ãèî@-Én@8è\u0087ö¿¦¶\u0014Áú©j\u0001 \u0005¬`ëÇL\u00143ý\u009c\u0098*\u000fý\u0018¿£½Íebd}\u008d¹ Gù^×ÜE \u0017ö\u0003êv>7\u000eÎhr¿ÆSe\u0010Æ¥©N¾»\r°GNò@%\u009afL\u0010§\u0086\u000b¡æ<Õ\u00adv\u0083H\u0013E\n¸p\u0018\u0085\u0092¿c\u0003q\r\u0083æÂ÷\n²\u001eZa?r\u0097Ó\fÉXº\u0010B\u0092L¬\u0095.FÄ'ê\u0016\"\u0087æ±Ï \u0019vo\u0091U98\u008d×Ï\u000b\u000f\u0095\u008fx@Õ\"\u0012mz«¾TY\u0000\u0012n§\u0012¯z lË\u0006t\bÞ!\u0098)/C\u001d\u008c\u000f\u001dáî\u009dm_Â\t\u0094ÉÁ5À\u0081]æ\u001dî\u0018\u009aîý\u0082Êß\u0012m^ÿÔ!Q\u009e\u001d°ä¾c\u0016)\u009dá®\u0010a®ô\u0081\u0001\u0088\u001a\u0097±¹Qú\u0094¥@\u0015\u00188\u0010¤ùÝGZiÏLuÂ¬¡W\u0004µ&ëfjAa÷\u0010b\u0010ReYsÞ,Ì\u0010·\b|ÛÊá";
      int var6 = "q[UwÁ\u001b\u001fC\u0006ªIEÖ¬ÐÛ\u0010òýÖ X\u008c ýøÈ³Û9_Lõ\u0010o»)¹\u0089Q\u0006\u0083p´\u0004\u0097Ù<ÝW\u0010\u008cn\u008b±Wâij\u0012ËçV6\bz~ ®\"yD\u0015o1Y\u0018±\u0080ãèî@-Én@8è\u0087ö¿¦¶\u0014Áú©j\u0001 \u0005¬`ëÇL\u00143ý\u009c\u0098*\u000fý\u0018¿£½Íebd}\u008d¹ Gù^×ÜE \u0017ö\u0003êv>7\u000eÎhr¿ÆSe\u0010Æ¥©N¾»\r°GNò@%\u009afL\u0010§\u0086\u000b¡æ<Õ\u00adv\u0083H\u0013E\n¸p\u0018\u0085\u0092¿c\u0003q\r\u0083æÂ÷\n²\u001eZa?r\u0097Ó\fÉXº\u0010B\u0092L¬\u0095.FÄ'ê\u0016\"\u0087æ±Ï \u0019vo\u0091U98\u008d×Ï\u000b\u000f\u0095\u008fx@Õ\"\u0012mz«¾TY\u0000\u0012n§\u0012¯z lË\u0006t\bÞ!\u0098)/C\u001d\u008c\u000f\u001dáî\u009dm_Â\t\u0094ÉÁ5À\u0081]æ\u001dî\u0018\u009aîý\u0082Êß\u0012m^ÿÔ!Q\u009e\u001d°ä¾c\u0016)\u009dá®\u0010a®ô\u0081\u0001\u0088\u001a\u0097±¹Qú\u0094¥@\u0015\u00188\u0010¤ùÝGZiÏLuÂ¬¡W\u0004µ&ëfjAa÷\u0010b\u0010ReYsÞ,Ì\u0010·\b|ÛÊá"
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
                     W = new Zl(var11);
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

                  var4 = "e¶î@Ü&84Û[ÚÞ×È é\u0010V5Dj\u00902fi\u008d\u0081\u009dð:¦ò¹";
                  var6 = "e¶î@Ü&84Û[ÚÞ×È é\u0010V5Dj\u00902fi\u008d\u0081\u009dð:¦ò¹".length();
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 20828;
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
         throw new RuntimeException("a/Zl", var11);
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
         throw new RuntimeException("a/Zl" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
