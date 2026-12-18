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

public class X1 extends PC<mn> {
   public static final X1 a;
   private static final long b = odd.OH(MethodHandles.lookup().lookupClass());
   private static final String[] c;
   private static final ConcurrentMap e;
   private static final Map f = new HashMap(13);

   private X1(long var1) {
      var1 = b ^ var1;
      super(
         new ma(
            a<"e">(32237, 545865425234104489L ^ var1),
            List.of(
               new CNr(a<"e">(8186, 7824000515666375357L ^ var1), new lR(f9.g, null, false), true),
               new CNr(a<"e">(10382, 6231604383322359246L ^ var1), new lR(f9.q, null, false), true),
               new CNr(a<"e">(19319, 8861880637751535163L ^ var1), new lR(f9.U, null, false), true),
               new CNr(a<"e">(31805, 3244633104525169022L ^ var1), new lR(f9.U, null, false), true),
               new CNr(a<"e">(21762, 8447991399206500431L ^ var1), new lR(f9.c, a<"e">(19100, 6866192487525459923L ^ var1), false), false),
               new CNr(a<"e">(27894, 4408853753532252595L ^ var1), new lR(f9.U, null, false), true),
               new CNr(a<"e">(17270, 2596064590913285687L ^ var1), new lR(f9.q, null, false), true),
               new CNr(a<"e">(29909, 5876560313249667475L ^ var1), new lR(f9.q, null, false), true),
               new CNr(a<"e">(31451, 4800329238602225561L ^ var1), new lR(f9.g, null, false), true)
            ),
            List.of(),
            List.of()
         ),
         mn.class
      );
   }

   @Override
   public List<_A<?>> s() {
      return List.of(_U.z);
   }

   public HQ J(mn var1, int var2) {
      try {
         switch (var2) {
            case 0:
               return var1.T;
            case 1:
               return var1.d;
            case 2:
               return var1.b;
            case 3:
               return var1.J;
            case 4:
               return var1.o;
            case 5:
               return var1.E;
            case 6:
               return var1.Z;
            case 7:
               return var1.z;
            case 8:
               return var1.f;
            default:
               throw this.b(var2);
         }
      } catch (Pl var3) {
         throw a(var3);
      }
   }

   public void v(mn var1, int var2, DA var3) {
      switch (var2) {
         default:
            throw this.F(var2);
      }
   }

   public Object A(mn var1, int var2) {
      throw this.P(var2);
   }

   static {
      long var9 = b ^ 47798011130232L;
      long var11 = var9 ^ 64760757411945L;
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
      String var4 = "Õ\u0012 \u009b(5¼þ£\u0089Â</°¡&\u0018¾&õq>~¶\u0094î\u001d·%\u008d{òï\"=,»F\u0001\u001c\u0095 4|\"ðNÕ\u0016¸_7\u0098<\u0011 \t\u0091ÀS\u008dBp~ÖH²*zz\u0098Ä:ä\u0010Ý@\u001c\u009c\bÍ\u0001G°\u0087SY\"\u0016y\u0016\u0010Jv2\u0088¾+*ìÉ\u0019\u0015-¾\u0018:\t\u0010M\u0015\u009b\u000fNÐÒFQëD\n·\u0082å\u001b\u0010&\u0093.Ó:=ôlÚ1ÊãvMþ=\u0018\u000e)\u0004jXB$ñãgþ\u0091ÿ\u00046\u0001x¬E\u0017°\u0006¶<\u0010´/\bj\u0094\u0019_)Xï\u0004\u0014)MmB";
      int var6 = "Õ\u0012 \u009b(5¼þ£\u0089Â</°¡&\u0018¾&õq>~¶\u0094î\u001d·%\u008d{òï\"=,»F\u0001\u001c\u0095 4|\"ðNÕ\u0016¸_7\u0098<\u0011 \t\u0091ÀS\u008dBp~ÖH²*zz\u0098Ä:ä\u0010Ý@\u001c\u009c\bÍ\u0001G°\u0087SY\"\u0016y\u0016\u0010Jv2\u0088¾+*ìÉ\u0019\u0015-¾\u0018:\t\u0010M\u0015\u009b\u000fNÐÒFQëD\n·\u0082å\u001b\u0010&\u0093.Ó:=ôlÚ1ÊãvMþ=\u0018\u000e)\u0004jXB$ñãgþ\u0091ÿ\u00046\u0001x¬E\u0017°\u0006¶<\u0010´/\bj\u0094\u0019_)Xï\u0004\u0014)MmB"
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
                     a = new X1(var11);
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

                  var4 = "®\u0010\u0017r\u0010\u0010\u0000ö\u000bÉ1\u008c¥d{_ 1kü\u0099è²Ø8$ù\u0011õî6\u0005ã\u001e\u000er¸oÑ´±Ë©½{}¡éæ";
                  var6 = "®\u0010\u0017r\u0010\u0010\u0000ö\u000bÉ1\u008c¥d{_ 1kü\u0099è²Ø8$ù\u0011õî6\u0005ã\u001e\u000er¸oÑ´±Ë©½{}¡éæ".length();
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 31828;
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
         throw new RuntimeException("a/X1", var11);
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
         throw new RuntimeException("a/X1" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
