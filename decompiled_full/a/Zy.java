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

public class Zy extends Z2<Od> {
   public static final Zy z;
   private static final long a = odd.VF(MethodHandles.lookup().lookupClass());
   private static final String[] c;
   private static final ConcurrentMap d;
   private static final Map e = new HashMap(13);

   private Zy(long var1) {
      var1 = a ^ var1;
      super(
         new C7(
            a<"w">(19148, 6758195099624912920L ^ var1),
            List.of(
               new rr(a<"w">(20638, 617293434491085384L ^ var1), new lR(f9.g, null, false), false),
               new rr(a<"w">(31736, 1647977431030761775L ^ var1), new lR(f9.q, null, false), false),
               new rr(a<"w">(16095, 6323584274718575626L ^ var1), new lR(f9.g, null, false), false),
               new rr(a<"w">(8139, 6160622266099199248L ^ var1), new lR(f9.B, a<"w">(27416, 1131274922643855817L ^ var1), false), false)
            ),
            List.of(
               new Bn(a<"w">(13687, 5902441072760801199L ^ var1), null),
               new Bn(a<"w">(12772, 7313114877515219774L ^ var1), null),
               new Bn(a<"w">(5676, 4057817965254108402L ^ var1), null),
               new Bn(a<"w">(18034, 3713508583344485538L ^ var1), null),
               new Bn(a<"w">(29604, 1120998674602754429L ^ var1), null),
               new Bn(a<"w">(20918, 3991320177979990889L ^ var1), null),
               new Bn(a<"w">(16262, 3233987231043669339L ^ var1), null),
               new Bn(a<"w">(13414, 2290658098770200250L ^ var1), null)
            )
         ),
         Od.class
      );
   }

   @Override
   public List<_A<?>> d() {
      return List.of(SX.v);
   }

   public My v(Od var1, int var2) {
      try {
         switch (var2) {
            case 0:
               return var1.Hx;
            case 1:
               return var1.O;
            case 2:
               return var1.HB;
            case 3:
               return var1.H2;
            default:
               throw this.W(var2);
         }
      } catch (Pl var3) {
         throw a(var3);
      }
   }

   public f3 I(Od var1, int var2) {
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

   public Od Q() {
      return new Od();
   }

   static {
      long var9 = a ^ 85703551177466L;
      long var11 = var9 ^ 85183112221826L;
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
      String var4 = "\u0014\tXm£5\u0099hþü\u0014Å²H-\u0002ôÚ[+þ\u0004*|¢\u0096:÷\u0092P£6\u0010´»¯ÄÊ¹!²ÊÝIW$Ê@è\u0018R;\u0093¤º\nÑK\u00867\u0016\u0012Da×ñ\u000b\u0096ºH\u0010\u00ade» ¶TÇîÙfìØk\u001f\u008bÍ\u0087ªÑE±sïà\u0019w7\u0080$jpSLp\u0087© \u0000îú\u0006¾m\b\u0014\u008b(\u0099t¿KÕ±\u0086\u001d\u008cã¥ÉRÃ\u009b,\t.\u0082Òµ=\u0010Á\u001d*&ë\u001d\\\fPR\fú <BØ\u0010\u008díðãVnùç%µd¢é3\u001cò\u0018Æ\u0084ÓA±u>Tö\u0098HI¼à\u009e\u0083¯¯åL²ÅÞ\u0082\u0010MÚ÷\u0003ä¢élPU¿W¯(dÆ ô\u008d\u00059\\¡ \u000e¯±\u008a\u0018¸\u0006Ü\u0005W\u0098WH¹Ì\u0011\u0018·c£A!ê;\u001e E\u0087\u0003ÌÏ\u00077\rÿnu}àB¯îB\u009aÞÙ2.\u0089NBÖ2#÷r;`\u0010\u008e)\u001fu×\u0098µÓ©\"wÈß:sG";
      int var6 = "\u0014\tXm£5\u0099hþü\u0014Å²H-\u0002ôÚ[+þ\u0004*|¢\u0096:÷\u0092P£6\u0010´»¯ÄÊ¹!²ÊÝIW$Ê@è\u0018R;\u0093¤º\nÑK\u00867\u0016\u0012Da×ñ\u000b\u0096ºH\u0010\u00ade» ¶TÇîÙfìØk\u001f\u008bÍ\u0087ªÑE±sïà\u0019w7\u0080$jpSLp\u0087© \u0000îú\u0006¾m\b\u0014\u008b(\u0099t¿KÕ±\u0086\u001d\u008cã¥ÉRÃ\u009b,\t.\u0082Òµ=\u0010Á\u001d*&ë\u001d\\\fPR\fú <BØ\u0010\u008díðãVnùç%µd¢é3\u001cò\u0018Æ\u0084ÓA±u>Tö\u0098HI¼à\u009e\u0083¯¯åL²ÅÞ\u0082\u0010MÚ÷\u0003ä¢élPU¿W¯(dÆ ô\u008d\u00059\\¡ \u000e¯±\u008a\u0018¸\u0006Ü\u0005W\u0098WH¹Ì\u0011\u0018·c£A!ê;\u001e E\u0087\u0003ÌÏ\u00077\rÿnu}àB¯îB\u009aÞÙ2.\u0089NBÖ2#÷r;`\u0010\u008e)\u001fu×\u0098µÓ©\"wÈß:sG"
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
                     z = new Zy(var11);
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

                  var4 = "\ró[\u0019õ6\u0095\u0087Cô&ù\u0005cTÇ\u0018O¥\"\u0016\u008e/¬cÉX&S²½\u009d}R?T>æ\u0080wY";
                  var6 = "\ró[\u0019õ6\u0095\u0087Cô&ù\u0005cTÇ\u0018O¥\"\u0016\u008e/¬cÉX&S²½\u009d}R?T>æ\u0080wY".length();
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 13477;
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
         throw new RuntimeException("a/Zy", var11);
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
         throw new RuntimeException("a/Zy" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
