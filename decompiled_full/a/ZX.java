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

public class ZX extends Z2<O_> {
   public static final ZX D;
   private static final long a = odd.rF(MethodHandles.lookup().lookupClass());
   private static final String[] c;
   private static final ConcurrentMap d;
   private static final Map e = new HashMap(13);

   private ZX(long var1) {
      var1 = a ^ var1;
      super(
         new C7(
            a<"m">(4212, 2379957281902723002L ^ var1),
            List.of(
               new rr(a<"m">(11641, 1398518253308887732L ^ var1), new lR(f9.B, a<"m">(7032, 7322605708631766206L ^ var1), false), false),
               new rr(a<"m">(8366, 3366759991411199850L ^ var1), new lR(f9.q, null, false), false),
               new rr(a<"m">(7349, 4327000141735687039L ^ var1), new lR(f9.q, null, false), false),
               new rr(a<"m">(27385, 2280298898723996981L ^ var1), new lR(f9.q, null, false), false),
               new rr(a<"m">(21898, 2620417088100284997L ^ var1), new lR(f9.B, a<"m">(12026, 5699878194441044275L ^ var1), true), false)
            ),
            List.of(
               new Bn(a<"m">(13377, 2295609653744491401L ^ var1), null),
               new Bn(a<"m">(22666, 4997234198814340929L ^ var1), null),
               new Bn(a<"m">(2377, 7422308991658780299L ^ var1), null),
               new Bn(a<"m">(25646, 2648790707512445943L ^ var1), null),
               new Bn(a<"m">(29507, 2577809614214962307L ^ var1), null),
               new Bn(a<"m">(8134, 4131967919323836417L ^ var1), null),
               new Bn(a<"m">(32188, 7202029999154893439L ^ var1), null),
               new Bn(a<"m">(336, 1992554300137762449L ^ var1), null),
               new Bn(a<"m">(132, 3335239740842536769L ^ var1), null)
            )
         ),
         O_.class
      );
   }

   @Override
   public List<_A<?>> d() {
      return List.of(SX.v, _Y.X);
   }

   public My q(O_ var1, int var2) {
      try {
         switch (var2) {
            case 0:
               return var1.ii;
            case 1:
               return var1.iN;
            case 2:
               return var1.is;
            case 3:
               return var1.O;
            case 4:
               return var1.iw;
            default:
               throw this.W(var2);
         }
      } catch (Pl var3) {
         throw a(var3);
      }
   }

   public f3 i(O_ var1, int var2) {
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
               return var1.ih;
            case 7:
               return var1.H;
            case 8:
               return var1.Hw;
            default:
               throw this.i(var2);
         }
      } catch (Pl var3) {
         throw a(var3);
      }
   }

   public O_ T() {
      return new O_();
   }

   static {
      long var9 = a ^ 102536279143631L;
      long var11 = var9 ^ 34937937844729L;
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var9 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var9 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var7 = new String[17];
      int var5 = 0;
      String var4 = "\u0095T×f\u0087ÀÏ\u001834Ø\u0093\u001c ú\u00adpÃ$R\u007fº\u0082\u0082\u008bü\u0084ØÎ.¬\u009c\u0010\u000f\fìâÆFWí\u009f\u0087Ì#ñ\u0006\u0085\u0084 Í/ \u0091ìT\u0091S\u000eo\u0086\u0099¾\fÂá\u001dz\u0001´ñ\u0096\u0092\u0088Lµ\u008eP6\u008f\u009a\u0099  &~\u0003\u0094U:\u009f/-÷ù\u0091X\u001cõ\u0014;\u0011\u0095-Ü\u009dMý\u00888c\u0090\u0002\u008eÝ\u0010Ø\u009eI_hø´\u0096z\u0085?f\u008a\u0099pV\u0018eV!G6ì©\u0090á(Ù÷4ÉÁU\u008dxbý\tLÞ\b\u0010\u008akÁä5=Wâh'X\u000bôòäI\u0010\u008eý®ÐÅ\u001d\u0096fÖ\u0087\u008c\u0007,e\u001f\u001b B¬iNJmÇJyôçï\u009eÐÊ\u001d®\u0091\u0085Jñ\u000f¸èP\f.\fûE&! &øâ%ê ¿~\u0096´ÍK@åu\u00ad\u0094õÂªá4¹¬\u0000/ñÅæ\u0002Lî\u0010ìî¹B0 \u008aÄÍG\u0015\u009cp·}\u0013\u0018ñ[\t½\u008a\u0086\u0004¾\u0081ï\u009c\u0004;\u008fª\u0091%\u001d\u009f\u0088\f\u009bÍT\u0010²9mzÑ';·0*l\u0084ÔNµÂ\u0018Ê\u0082Êw|{\u001f¾~q\u001d£n\u0003Ä]Îß(fj\u0015Â\u0090\u0018\u0000£¸×m\u0012I\u0017NÖØ\u001eóWF\u001cæ\u0005fÛU~6È";
      int var6 = "\u0095T×f\u0087ÀÏ\u001834Ø\u0093\u001c ú\u00adpÃ$R\u007fº\u0082\u0082\u008bü\u0084ØÎ.¬\u009c\u0010\u000f\fìâÆFWí\u009f\u0087Ì#ñ\u0006\u0085\u0084 Í/ \u0091ìT\u0091S\u000eo\u0086\u0099¾\fÂá\u001dz\u0001´ñ\u0096\u0092\u0088Lµ\u008eP6\u008f\u009a\u0099  &~\u0003\u0094U:\u009f/-÷ù\u0091X\u001cõ\u0014;\u0011\u0095-Ü\u009dMý\u00888c\u0090\u0002\u008eÝ\u0010Ø\u009eI_hø´\u0096z\u0085?f\u008a\u0099pV\u0018eV!G6ì©\u0090á(Ù÷4ÉÁU\u008dxbý\tLÞ\b\u0010\u008akÁä5=Wâh'X\u000bôòäI\u0010\u008eý®ÐÅ\u001d\u0096fÖ\u0087\u008c\u0007,e\u001f\u001b B¬iNJmÇJyôçï\u009eÐÊ\u001d®\u0091\u0085Jñ\u000f¸èP\f.\fûE&! &øâ%ê ¿~\u0096´ÍK@åu\u00ad\u0094õÂªá4¹¬\u0000/ñÅæ\u0002Lî\u0010ìî¹B0 \u008aÄÍG\u0015\u009cp·}\u0013\u0018ñ[\t½\u008a\u0086\u0004¾\u0081ï\u009c\u0004;\u008fª\u0091%\u001d\u009f\u0088\f\u009bÍT\u0010²9mzÑ';·0*l\u0084ÔNµÂ\u0018Ê\u0082Êw|{\u001f¾~q\u001d£n\u0003Ä]Îß(fj\u0015Â\u0090\u0018\u0000£¸×m\u0012I\u0017NÖØ\u001eóWF\u001cæ\u0005fÛU~6È"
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
                     D = new ZX(var11);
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

                  var4 = "\u0086 é?ö¨]õuA\u0011a¶\näÐ\u0018.\u009ft\u0007åþ¬Î|òÈñ\u0096ô\u009aÄÏ  \u0080°ÅT\u001e";
                  var6 = "\u0086 é?ö¨]õuA\u0011a¶\näÐ\u0018.\u009ft\u0007åþ¬Î|òÈñ\u0096ô\u009aÄÏ  \u0080°ÅT\u001e".length();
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 767;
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
         throw new RuntimeException("a/ZX", var11);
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
         throw new RuntimeException("a/ZX" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
