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

public class Zr extends Z2<IP> {
   public static final Zr z;
   private static final long a = odd.RG(MethodHandles.lookup().lookupClass());
   private static final String[] c;
   private static final ConcurrentMap d;
   private static final Map e = new HashMap(13);

   private Zr(int var1, char var2, short var3) {
      long var4 = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ a;
      super(
         new C7(
            a<"w">(18430, 8512186653091879069L ^ var4),
            List.of(
               new rr(a<"w">(12850, 7001864214654037335L ^ var4), new lR(f9.K, null, false), false),
               new rr(a<"w">(23730, 2379641188173562832L ^ var4), new lR(f9.q, null, false), false)
            ),
            List.of(
               new Bn(a<"w">(8704, 1723314760436530542L ^ var4), null),
               new Bn(a<"w">(2773, 3648552692721128890L ^ var4), null),
               new Bn(a<"w">(2275, 1433351151402719106L ^ var4), null),
               new Bn(a<"w">(26427, 2972051286746986588L ^ var4), null),
               new Bn(a<"w">(25870, 7746359130323057256L ^ var4), null),
               new Bn(a<"w">(20707, 8057859577055301511L ^ var4), null),
               new Bn(a<"w">(16111, 6263678065461305743L ^ var4), null),
               new Bn(a<"w">(29897, 8667286249770675108L ^ var4), null)
            )
         ),
         IP.class
      );
   }

   @Override
   public List<_A<?>> d() {
      return List.of();
   }

   public My T(IP var1, int var2) {
      try {
         switch (var2) {
            case 0:
               return var1.kG;
            case 1:
               return var1.O;
            default:
               throw this.W(var2);
         }
      } catch (Pl var3) {
         throw a(var3);
      }
   }

   public f3 E(IP var1, int var2) {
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

   public IP r() {
      return new IP();
   }

   static {
      long var9 = a ^ 81449193309479L;
      long var10001 = var9 ^ 113765782115763L;
      int var11 = (int)((var9 ^ 113765782115763L) >>> 32);
      int var12 = (int)((var9 ^ 113765782115763L) << 32 >>> 48);
      int var13 = (int)(var10001 << 48 >>> 48);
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
      String var4 = "\u000e\u0017)¿)Ðqcô\u0098\u009cT\ry£ù\u009aÁO6\u0090È34\u0085FISeÕ\u000f\u000e ©V\n\r¦tKþÂ0W\u0011mº\u0080\f\"®ÒVpzwl!?¸ëßßsS\u00104Ç%bê\u0015°\\µ\f2Ó\u0000ç³\u0094 ªûßEiüp\u0088z\u001eÁª\u0018ß\u0081\u0002\u009b\u009càoFn¾\u0084 \u0086£÷Ý%i5 \u0084©Ñ_\u0013Ò\u001b`+0§],g|\bM#;ìÞ\u009a\u0013*Ç\u007f/ås+Ë² Ë\u0019$Ã7ÅªgÀÇ\u0002\rÒ±´µ1\u001a\u008f|¨\u009aâhÿ 1âF\u0082êo\u0018ç\u009a\u009fx¢¶\u0019\u00ad'4f§a\u0093ZDû\u0017\\½¢³\u008a\u007f |Ý\u001cô\u0015{\u0090l£Ào·.\u000b\u0013é\u00adÄ$ãn\u001f¯deEñ¹9ú%» ácy4\u000e®Íåè\u008b8òF\u0082~\\\u009fÉ»Þ\u0017\u008dW®Ãªc?\u0016?ãc";
      int var6 = "\u000e\u0017)¿)Ðqcô\u0098\u009cT\ry£ù\u009aÁO6\u0090È34\u0085FISeÕ\u000f\u000e ©V\n\r¦tKþÂ0W\u0011mº\u0080\f\"®ÒVpzwl!?¸ëßßsS\u00104Ç%bê\u0015°\\µ\f2Ó\u0000ç³\u0094 ªûßEiüp\u0088z\u001eÁª\u0018ß\u0081\u0002\u009b\u009càoFn¾\u0084 \u0086£÷Ý%i5 \u0084©Ñ_\u0013Ò\u001b`+0§],g|\bM#;ìÞ\u009a\u0013*Ç\u007f/ås+Ë² Ë\u0019$Ã7ÅªgÀÇ\u0002\rÒ±´µ1\u001a\u008f|¨\u009aâhÿ 1âF\u0082êo\u0018ç\u009a\u009fx¢¶\u0019\u00ad'4f§a\u0093ZDû\u0017\\½¢³\u008a\u007f |Ý\u001cô\u0015{\u0090l£Ào·.\u000b\u0013é\u00adÄ$ãn\u001f¯deEñ¹9ú%» ácy4\u000e®Íåè\u008b8òF\u0082~\\\u009fÉ»Þ\u0017\u008dW®Ãªc?\u0016?ãc"
         .length();
      char var3 = ' ';
      int var15 = -1;

      label27:
      while (true) {
         String var16 = var4.substring(++var15, var15 + var3);
         byte var18 = -1;

         while (true) {
            byte[] var8 = var0.doFinal(var16.getBytes("ISO-8859-1"));
            String var23 = a(var8).intern();
            switch (var18) {
               case 0:
                  var7[var5++] = var23;
                  if ((var15 += var3) >= var6) {
                     c = var7;
                     d = new ConcurrentHashMap();
                     z = new Zr(var11, (char)var12, (short)var13);
                     return;
                  }

                  var3 = var4.charAt(var15);
                  break;
               default:
                  var7[var5++] = var23;
                  if ((var15 += var3) < var6) {
                     var3 = var4.charAt(var15);
                     continue label27;
                  }

                  var4 = "-Æ'5H\u0015ù.£\u001c\u0011\u001a þUR\u0010\u0094\u008eû®²,çòè}gÓ\u0087\\zR";
                  var6 = "-Æ'5H\u0015ù.£\u001c\u0011\u001a þUR\u0010\u0094\u008eû®²,çòè}gÓ\u0087\\zR".length();
                  var3 = 16;
                  var15 = -1;
            }

            var16 = var4.substring(++var15, var15 + var3);
            var18 = 0;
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 20467;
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
         throw new RuntimeException("a/Zr", var11);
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
         throw new RuntimeException("a/Zr" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
