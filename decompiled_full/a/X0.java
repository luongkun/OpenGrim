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

public class X0 extends PC<CN3> {
   public static final X0 b;
   private static final long a = odd.dG(MethodHandles.lookup().lookupClass());
   private static final String[] c;
   private static final ConcurrentMap e;
   private static final Map f = new HashMap(13);

   private X0(long var1) {
      var1 = a ^ var1;
      super(
         new ma(
            a<"s">(4326, 6781576605528056376L ^ var1),
            List.of(
               new CNr(a<"s">(20373, 8763867890628705612L ^ var1), new lR(f9.B, a<"s">(8917, 3417337006829195272L ^ var1), false), true),
               new CNr(a<"s">(1168, 861300024301483596L ^ var1), new lR(f9.U, null, false), true),
               new CNr(a<"s">(7757, 2365859790764993686L ^ var1), new lR(f9.K, null, false), true),
               new CNr(a<"s">(20826, 2124402275126551424L ^ var1), new lR(f9.q, null, false), true),
               new CNr(a<"s">(17825, 343928964593629049L ^ var1), new lR(f9.q, null, false), true)
            ),
            List.of(),
            List.of()
         ),
         CN3.class
      );
   }

   @Override
   public List<_A<?>> s() {
      return List.of(SD.p);
   }

   public HQ E(CN3 var1, int var2) {
      try {
         switch (var2) {
            case 0:
               return var1.O;
            case 1:
               return var1.Q;
            case 2:
               return var1.s;
            case 3:
               return var1.L;
            case 4:
               return var1.G;
            default:
               throw this.b(var2);
         }
      } catch (Pl var3) {
         throw a(var3);
      }
   }

   public void o(CN3 var1, int var2, DA var3) {
      switch (var2) {
         default:
            throw this.F(var2);
      }
   }

   public Object u(CN3 var1, int var2) {
      throw this.P(var2);
   }

   static {
      long var9 = a ^ 128813000688162L;
      long var11 = var9 ^ 52920845463644L;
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
      String var4 = " \u001e#9÷\u009c\u0090\u001eG} \bcEz·\u0010<\u0014Yh\n\u000e\u0018¥Þ\u009e>þê\u0097Ê  Îxäò\u009a7´Æ\u0084dÖì\u0089×LÜÔ\u001fPÈÙÏÜ ¸Ó\u0089,¼\nÝ\u001b\u0010r¡\u001d9\u001dû\u0007ç&\u0081ÑôùßÚð\u0010\u0080(dõêÜ_Ü¯\u009f}ý\u0012\u001d\u0094\u001f";
      int var6 = " \u001e#9÷\u009c\u0090\u001eG} \bcEz·\u0010<\u0014Yh\n\u000e\u0018¥Þ\u009e>þê\u0097Ê  Îxäò\u009a7´Æ\u0084dÖì\u0089×LÜÔ\u001fPÈÙÏÜ ¸Ó\u0089,¼\nÝ\u001b\u0010r¡\u001d9\u001dû\u0007ç&\u0081ÑôùßÚð\u0010\u0080(dõêÜ_Ü¯\u009f}ý\u0012\u001d\u0094\u001f"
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
                     e = new ConcurrentHashMap();
                     b = new X0(var11);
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

                  var4 = "³\u009b%\u008a\r9]¸ \u001dS\u000f\u0087àé@¬\u000bw\u0096\u0014SÅL Y\u008bò\u0015(\u0092r \u001c~f\u0090\u00976ál&!JAÜÆ\u0002î\u009d\u0080[êÅì¼\u00853e\u0093\u0013\u0011$¥Û";
                  var6 = "³\u009b%\u008a\r9]¸ \u001dS\u000f\u0087àé@¬\u000bw\u0096\u0014SÅL Y\u008bò\u0015(\u0092r \u001c~f\u0090\u00976ál&!JAÜÆ\u0002î\u009d\u0080[êÅì¼\u00853e\u0093\u0013\u0011$¥Û"
                     .length();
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 166;
      UUID var10 = new UUID(var5, var1);
      Object var10000 = e.get(var10);
      if (var10000 != null) {
         return (String)var10000;
      }

      Object[] var4;
      try {
         Long var3 = Thread.currentThread().threadId();
         var4 = (Object[])f.get(var3);
         if (var4 == null) {
            var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            f.put(var3, var4);
         }
      } catch (Exception var11) {
         throw new RuntimeException("a/X0", var11);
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
      var10000 = e.putIfAbsent(var10, var13);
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
         throw new RuntimeException("a/X0" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
