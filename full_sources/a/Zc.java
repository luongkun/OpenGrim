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

public class Zc extends Z2<O7> {
   public static final Zc H;
   private static final long a = odd.BF(MethodHandles.lookup().lookupClass());
   private static final String[] c;
   private static final ConcurrentMap d;
   private static final Map e = new HashMap(13);

   private Zc(long var1) {
      var1 = a ^ var1;
      super(
         new C7(
            a<"q">(2398, 4614022992167264946L ^ var1),
            List.of(
               new rr(a<"q">(8328, 7601471116016601963L ^ var1), new lR(f9.g, null, false), false),
               new rr(a<"q">(29685, 361515426437535774L ^ var1), new lR(f9.q, null, false), false),
               new rr(a<"q">(3145, 8469449598537689004L ^ var1), new lR(f9.q, null, false), false),
               new rr(a<"q">(21460, 1792600906819057721L ^ var1), new lR(f9.B, a<"q">(10184, 5698206584655367201L ^ var1), false), false)
            ),
            List.of(
               new Bn(a<"q">(21245, 144269303821875482L ^ var1), null),
               new Bn(a<"q">(28698, 8921342027712338940L ^ var1), null),
               new Bn(a<"q">(13910, 7863975617924423095L ^ var1), null),
               new Bn(a<"q">(22192, 6904903220960083284L ^ var1), null),
               new Bn(a<"q">(7398, 8465302617059751684L ^ var1), null),
               new Bn(a<"q">(17314, 3320740855724681288L ^ var1), null),
               new Bn(a<"q">(24616, 5000496662695414728L ^ var1), null),
               new Bn(a<"q">(4060, 6947934775563936820L ^ var1), null)
            )
         ),
         O7.class
      );
   }

   @Override
   public List<_A<?>> d() {
      return List.of(SX.v);
   }

   public My n(O7 var1, int var2) {
      try {
         switch (var2) {
            case 0:
               return var1.wm;
            case 1:
               return var1.O;
            case 2:
               return var1.wZ;
            case 3:
               return var1.wQ;
            default:
               throw this.W(var2);
         }
      } catch (Pl var3) {
         throw a(var3);
      }
   }

   public f3 p(O7 var1, int var2) {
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

   public O7 v() {
      return new O7();
   }

   static {
      long var9 = a ^ 95216216594990L;
      long var11 = var9 ^ 115279206989883L;
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var9 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var9 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var7 = new String[14];
      int var5 = 0;
      String var4 = "È\u0082PRÝ½\u0085â\u009e \u0090\u008e~d)]\u0003\u0081\u0093\u000e´¥CúO¯N=ÂÂ 4 oºÎ\u009f¬ûZ*\u00103ÅOh\u0001$»\u001aÀU\u0015m\u009dÄ\u0018R°¨ÊÏG5d\u0010¥ýø»OÀ\u0099óÖäLehPÇ}\u0018g¨GV\u009b\u009aÙj\tì¦P\u0080\u007f$\u0091ñ|\"C\u0086âÊ\u001f\u0010[6ú5ß\u009d V¶Á\u0013Ç\u0005Z4õ ªïÚ\u0018Å¥ß£\u001e5½8ê\u007f÷5S\u009bÎïK\u008c\u009d\u0090aÿ~JÓ\u007fÿ\u0085\u0010\u008b¥åçµÇ}ó~XË^+Yáä ÙÃ\u001d\u0083y§£Eâ~=\u0096\u0014f1Dk\u0093r\u001bDw\t\u00100/\u000b\u008cZ\u0016t\u0000\u0010îB\u0085T=Ôt\rãM\u0019³Èü \u009c\u0010Ð\u0004l$Kþ\u009cé\u000bM\u0002\u0003î\u000e¸O Î\u0098û<>¥\r.\u0091*Bùáje×!*M\"]¬fyÕMRÚú\u0000Ï( IØ9\u00878¹b°éÆÁ\u000eA\u0097\u009b%n\u0001¹¨@\u0097UR\u0092f\u0013Ö£MlÍ";
      int var6 = "È\u0082PRÝ½\u0085â\u009e \u0090\u008e~d)]\u0003\u0081\u0093\u000e´¥CúO¯N=ÂÂ 4 oºÎ\u009f¬ûZ*\u00103ÅOh\u0001$»\u001aÀU\u0015m\u009dÄ\u0018R°¨ÊÏG5d\u0010¥ýø»OÀ\u0099óÖäLehPÇ}\u0018g¨GV\u009b\u009aÙj\tì¦P\u0080\u007f$\u0091ñ|\"C\u0086âÊ\u001f\u0010[6ú5ß\u009d V¶Á\u0013Ç\u0005Z4õ ªïÚ\u0018Å¥ß£\u001e5½8ê\u007f÷5S\u009bÎïK\u008c\u009d\u0090aÿ~JÓ\u007fÿ\u0085\u0010\u008b¥åçµÇ}ó~XË^+Yáä ÙÃ\u001d\u0083y§£Eâ~=\u0096\u0014f1Dk\u0093r\u001bDw\t\u00100/\u000b\u008cZ\u0016t\u0000\u0010îB\u0085T=Ôt\rãM\u0019³Èü \u009c\u0010Ð\u0004l$Kþ\u009cé\u000bM\u0002\u0003î\u000e¸O Î\u0098û<>¥\r.\u0091*Bùáje×!*M\"]¬fyÕMRÚú\u0000Ï( IØ9\u00878¹b°éÆÁ\u000eA\u0097\u009b%n\u0001¹¨@\u0097UR\u0092f\u0013Ö£MlÍ"
         .length();
      char var3 = ' ';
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
                     H = new Zc(var11);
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

                  var4 = "\u008aÒ\u009e«ã±k2·uY/ýë%$ QÖºbÇ\u0094LÎT'gxð;ó\u0096¨ÿ6ô\"6Û\u008ca>\u001f#\u0002%\u0017È";
                  var6 = "\u008aÒ\u009e«ã±k2·uY/ýë%$ QÖºbÇ\u0094LÎT'gxð;ó\u0096¨ÿ6ô\"6Û\u008ca>\u001f#\u0002%\u0017È".length();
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 29172;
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
         throw new RuntimeException("a/Zc", var11);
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
         throw new RuntimeException("a/Zc" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
