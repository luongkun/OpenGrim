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

public class ZU extends Z2<qP> {
   public static final ZU A;
   private static final long a = odd.rH(MethodHandles.lookup().lookupClass());
   private static final String[] c;
   private static final ConcurrentMap d;
   private static final Map e = new HashMap(13);

   private ZU(long var1) {
      var1 = a ^ var1;
      super(
         new C7(
            a<"e">(13266, 253385653779113933L ^ var1),
            List.of(
               new rr(a<"e">(15386, 7664681096413620224L ^ var1), new lR(f9.g, null, false), false),
               new rr(a<"e">(20078, 8565972250021845618L ^ var1), new lR(f9.q, null, false), false)
            ),
            List.of(
               new Bn(a<"e">(20232, 2264791208181029661L ^ var1), null),
               new Bn(a<"e">(30422, 5306038951320150733L ^ var1), null),
               new Bn(a<"e">(28227, 7230864220216425053L ^ var1), null),
               new Bn(a<"e">(8944, 3146416130711795437L ^ var1), null),
               new Bn(a<"e">(21584, 581362158924349513L ^ var1), null),
               new Bn(a<"e">(28180, 4839354841428261388L ^ var1), null),
               new Bn(a<"e">(18940, 7885234710686522859L ^ var1), null),
               new Bn(a<"e">(23460, 2274413920334434224L ^ var1), null),
               new Bn(a<"e">(19330, 4233322576115359636L ^ var1), new lR(f9.K, null, false))
            )
         ),
         qP.class
      );
   }

   @Override
   public List<_A<?>> d() {
      return List.of();
   }

   public My l(qP var1, int var2) {
      try {
         switch (var2) {
            case 0:
               return var1.FQ;
            case 1:
               return var1.O;
            default:
               throw this.W(var2);
         }
      } catch (Pl var3) {
         throw a(var3);
      }
   }

   public f3 b(qP var1, int var2) {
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
            case 8:
               return var1.Fi;
            default:
               throw this.i(var2);
         }
      } catch (Pl var3) {
         throw a(var3);
      }
   }

   public qP n() {
      return new qP();
   }

   static {
      long var9 = a ^ 42027852970555L;
      long var11 = var9 ^ 93878340130524L;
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
      String var4 = "è¤J\u0003Ùê84FâÝ®c»ö\u0010]\u00927m_\u0007\u0095#â$é^?%·\u001e \n_!\u001d\u00149Q\u00145[\u0089ü\f§ä:\u009d^Áu\u0017\u0096Î\nD®\u009dw¼\u0015Ú6 ëk%I\u009a\u001f2\u008f\t¼ªö¦Õj*<´\u0098fH'ÏÈÁ+Þ#óÁSM Å°¦Ñ¶ùY\u0012áñmÿ\n\u0011\u000e\fþùCðñ¡\u00989=\u0016È\u0017,ô]Ä\u0018¨g+^/ößÙ\u0090±\u0006\u007f)[\u0016µ¬\u009bÅð«ëc\u009e ÿ-zÍpÙ\u0006´P\u0085\u00955GP\u007fD=?[\u001c,\u0017\bÍýä&:\u0083Ïi¶ É}Òj8®òæ#{¶ÔëâÍT>%\u0012æÖ\u0099\u0015:n¥\u0090\u00adÊ©*ù\u0010ÖÇü'¾\u0094^E\u0015\bbû@~Ûù\u0010.^\u008d\u008eÖ\u0017gä=Ì\bæÿ\u0007ô÷\u0010\u0010\u0005xþÓ\u008d=åÄ¥\u0084B¡WÁ\u001e";
      int var6 = "è¤J\u0003Ùê84FâÝ®c»ö\u0010]\u00927m_\u0007\u0095#â$é^?%·\u001e \n_!\u001d\u00149Q\u00145[\u0089ü\f§ä:\u009d^Áu\u0017\u0096Î\nD®\u009dw¼\u0015Ú6 ëk%I\u009a\u001f2\u008f\t¼ªö¦Õj*<´\u0098fH'ÏÈÁ+Þ#óÁSM Å°¦Ñ¶ùY\u0012áñmÿ\n\u0011\u000e\fþùCðñ¡\u00989=\u0016È\u0017,ô]Ä\u0018¨g+^/ößÙ\u0090±\u0006\u007f)[\u0016µ¬\u009bÅð«ëc\u009e ÿ-zÍpÙ\u0006´P\u0085\u00955GP\u007fD=?[\u001c,\u0017\bÍýä&:\u0083Ïi¶ É}Òj8®òæ#{¶ÔëâÍT>%\u0012æÖ\u0099\u0015:n¥\u0090\u00adÊ©*ù\u0010ÖÇü'¾\u0094^E\u0015\bbû@~Ûù\u0010.^\u008d\u008eÖ\u0017gä=Ì\bæÿ\u0007ô÷\u0010\u0010\u0005xþÓ\u008d=åÄ¥\u0084B¡WÁ\u001e"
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
                     A = new ZU(var11);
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

                  var4 = "\u0082©W\u0095G1)^¨Ç\u000b8ç\u001cÚ{\u001fä\u0016¾ÕÝ¼\u0090\u0010L\\*NL\u0084ÌÜ\u0014A9@ \u0099{\u0092";
                  var6 = "\u0082©W\u0095G1)^¨Ç\u000b8ç\u001cÚ{\u001fä\u0016¾ÕÝ¼\u0090\u0010L\\*NL\u0084ÌÜ\u0014A9@ \u0099{\u0092".length();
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 14586;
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
         throw new RuntimeException("a/ZU", var11);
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
         throw new RuntimeException("a/ZU" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
