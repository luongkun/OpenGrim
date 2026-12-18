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

public class Pi extends PC<w> {
   public static final Pi k;
   private static final long a = odd.jC(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map e = new HashMap(13);

   private Pi(long var1) {
      var1 = a ^ var1;
      super(
         new ma(
            a<"e">(23600, 665539808104678921L ^ var1),
            List.of(
               new CNr(a<"e">(17141, 3686047663006783690L ^ var1), new lR(f9.K, null, false), true),
               new CNr(a<"e">(23139, 2685162107431813202L ^ var1), new lR(f9.U, null, false), true),
               new CNr(a<"e">(21451, 5012286545325197811L ^ var1), new lR(f9.U, null, false), true),
               new CNr(a<"e">(32128, 1689781429230774195L ^ var1), new lR(f9.U, null, false), true),
               new CNr(a<"e">(21470, 4103512072447855076L ^ var1), new lR(f9.U, null, false), true),
               new CNr(a<"e">(10006, 970025198407548205L ^ var1), new lR(f9.q, null, false), true),
               new CNr(a<"e">(30976, 1982815296524428094L ^ var1), new lR(f9.c, a<"e">(30984, 2383988265621332794L ^ var1), false), false),
               new CNr(a<"e">(14008, 1143674416458493060L ^ var1), new lR(f9.U, null, false), true),
               new CNr(a<"e">(23417, 3389326027959959881L ^ var1), new lR(f9.U, null, false), true),
               new CNr(a<"e">(27872, 3615196788814001885L ^ var1), new lR(f9.U, null, false), true)
            ),
            List.of(),
            List.of()
         ),
         w.class
      );
   }

   @Override
   public List<_A<?>> s() {
      return List.of(_y.M);
   }

   public HQ h(w var1, int var2) {
      try {
         switch (var2) {
            case 0:
               return var1.O;
            case 1:
               return var1.r;
            case 2:
               return var1.C;
            case 3:
               return var1.u;
            case 4:
               return var1.Y;
            case 5:
               return var1.S;
            case 6:
               return var1.h;
            case 7:
               return var1.e;
            case 8:
               return var1.d;
            case 9:
               return var1.a;
            default:
               throw this.b(var2);
         }
      } catch (Pl var3) {
         throw a(var3);
      }
   }

   public void M(w var1, int var2, DA var3) {
      switch (var2) {
         default:
            throw this.F(var2);
      }
   }

   public Object h(w var1, int var2) {
      throw this.P(var2);
   }

   static {
      long var9 = a ^ 119815263400229L;
      long var11 = var9 ^ 9974583337897L;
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
      String var4 = "f\u0013ñ8\u001bÎÜÌ·@ØgJ`@\u00ad\u0010\u0093s\u0006>Ó\u0002~\u009a\\´y\tÈ\u0082\"Z ¼\u001bçÌt\u0081)\u0082e>_«^\u0094Jkb|\u0006\u001cøv\ts,âIÒÚ²Ìî µ\u009aÜø\fÞå\u0017\u0011\u0002m»óD|1§[rðÎ\u008cÇ|b\u0011õEÚÎ %\u0010g\u009dôÑùH3\u001f³*1\u0090\u0093\u0099\u0089\u000e\u0018`tuð\u0081ù+ýyî\u0011à\u009736\u001dÉ áK\u008eÆ\u0089:\u0010è§#ÕC>\u001e\b¨§\u0090ÿ[ÛD7\u0010\u0012Ý\ré(Í\u0094\u008eµAßJ\u0085ò,b -\u0011>\r9¶!ã5\u008aÍ¥¡\u0095MVÒ3\u007f\u0004T\u0018~.C\u0092!éb\u0007O\u001a\u0010º¢J]\u008fé$\u00888\u009e=J\u0094Ï,Ü";
      int var6 = "f\u0013ñ8\u001bÎÜÌ·@ØgJ`@\u00ad\u0010\u0093s\u0006>Ó\u0002~\u009a\\´y\tÈ\u0082\"Z ¼\u001bçÌt\u0081)\u0082e>_«^\u0094Jkb|\u0006\u001cøv\ts,âIÒÚ²Ìî µ\u009aÜø\fÞå\u0017\u0011\u0002m»óD|1§[rðÎ\u008cÇ|b\u0011õEÚÎ %\u0010g\u009dôÑùH3\u001f³*1\u0090\u0093\u0099\u0089\u000e\u0018`tuð\u0081ù+ýyî\u0011à\u009736\u001dÉ áK\u008eÆ\u0089:\u0010è§#ÕC>\u001e\b¨§\u0090ÿ[ÛD7\u0010\u0012Ý\ré(Í\u0094\u008eµAßJ\u0085ò,b -\u0011>\r9¶!ã5\u008aÍ¥¡\u0095MVÒ3\u007f\u0004T\u0018~.C\u0092!éb\u0007O\u001a\u0010º¢J]\u008fé$\u00888\u009e=J\u0094Ï,Ü"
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
                     k = new Pi(var11);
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

                  var4 = "\u0092ÚWêG\u001cq\u000b\u0092$Æ\u0096\u008aM|1\u0010\"r\u0095¼{q\u0002ÖA\r¾\u0093ôð)\n";
                  var6 = "\u0092ÚWêG\u001cq\u000b\u0092$Æ\u0096\u008aM|1\u0010\"r\u0095¼{q\u0002ÖA\r¾\u0093ôð)\n".length();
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 18614;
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
         throw new RuntimeException("a/Pi", var11);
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
         throw new RuntimeException("a/Pi" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
