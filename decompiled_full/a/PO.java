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

public class PO extends PC<CNe> {
   public static final PO p;
   private static final long a = odd.DF(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map e = new HashMap(13);

   private PO(char var1, int var2, int var3) {
      long var4 = ((long)var1 << 48 | (long)var2 << 32 >>> 16 | (long)var3 << 48 >>> 48) ^ a;
      super(
         new ma(
            a<"o">(21287, 4591661313015472453L ^ var4),
            List.of(
               new CNr(a<"o">(19086, 6591149634741958893L ^ var4), new lR(f9.g, null, false), true),
               new CNr(a<"o">(21286, 5652803634571403590L ^ var4), new lR(f9.U, null, false), true),
               new CNr(a<"o">(2620, 7501599655309097053L ^ var4), new lR(f9.q, null, false), true),
               new CNr(a<"o">(9858, 4192964669811725543L ^ var4), new lR(f9.q, null, false), true),
               new CNr(a<"o">(31733, 6074571780861381009L ^ var4), new lR(f9.B, a<"o">(2386, 1170562979844569909L ^ var4), false), true)
            ),
            List.of(),
            List.of()
         ),
         CNe.class
      );
   }

   @Override
   public List<_A<?>> s() {
      return List.of(SX.v);
   }

   public HQ p(CNe var1, int var2) {
      try {
         switch (var2) {
            case 0:
               return var1.e;
            case 1:
               return var1.c;
            case 2:
               return var1.L;
            case 3:
               return var1.G;
            case 4:
               return var1.y;
            default:
               throw this.b(var2);
         }
      } catch (Pl var3) {
         throw a(var3);
      }
   }

   public void B(CNe var1, int var2, DA var3) {
      switch (var2) {
         default:
            throw this.F(var2);
      }
   }

   public Object h(CNe var1, int var2) {
      throw this.P(var2);
   }

   static {
      long var9 = a ^ 29016185857446L;
      long var10001 = var9 ^ 3114691614630L;
      int var11 = (int)((var9 ^ 3114691614630L) >>> 48);
      int var12 = (int)((var9 ^ 3114691614630L) << 16 >>> 32);
      int var13 = (int)(var10001 << 48 >>> 48);
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var9 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var9 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var7 = new String[7];
      int var5 = 0;
      String var4 = "\u001b\u009dÝ{Yãîÿ®Â\u0091f\u0081Ø\u008d´\rTñ`Øð\u0098³+v\u001a=ÀØC\u001f\u0010ë~Ý:\u008a`¨\\\u0089A\u0014¡»¼ÔÂ\u0010bhï³¤¾PûJð-¶nDw\u0006(\u0015\u0000\u000b\u0014Ñ.<\u0083~ð4í_þ¢±\u0014R\u0082úÍµü\u001fÛ\u0092Ä¢i\u0014J!ôxö&¥k\bY\u0010ª¯m\u00047óo\r?\u0007+\u009c¢6×¼";
      int var6 = "\u001b\u009dÝ{Yãîÿ®Â\u0091f\u0081Ø\u008d´\rTñ`Øð\u0098³+v\u001a=ÀØC\u001f\u0010ë~Ý:\u008a`¨\\\u0089A\u0014¡»¼ÔÂ\u0010bhï³¤¾PûJð-¶nDw\u0006(\u0015\u0000\u000b\u0014Ñ.<\u0083~ð4í_þ¢±\u0014R\u0082úÍµü\u001fÛ\u0092Ä¢i\u0014J!ôxö&¥k\bY\u0010ª¯m\u00047óo\r?\u0007+\u009c¢6×¼"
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
                     b = var7;
                     c = new ConcurrentHashMap();
                     p = new PO((char)var11, var12, var13);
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

                  var4 = "î`£F´Ñv\u0012UbE§?J÷ó\u000b\u001b\u0099\u0099ÌÎ:¢\u0010D Ü°?1Ì¶ªaè.a²q\u0093";
                  var6 = "î`£F´Ñv\u0012UbE§?J÷ó\u000b\u001b\u0099\u0099ÌÎ:¢\u0010D Ü°?1Ì¶ªaè.a²q\u0093".length();
                  var3 = 24;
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 97;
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
         throw new RuntimeException("a/PO", var11);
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
         throw new RuntimeException("a/PO" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
