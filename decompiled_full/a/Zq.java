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

public class Zq extends Z2<O6> {
   public static final Zq g;
   private static final long a = odd.kF(MethodHandles.lookup().lookupClass());
   private static final String[] c;
   private static final ConcurrentMap d;
   private static final Map e = new HashMap(13);

   private Zq(long var1) {
      var1 = a ^ var1;
      super(
         new C7(
            a<"e">(26708, 2770590916229455838L ^ var1),
            List.of(
               new rr(a<"e">(7983, 7310092147822012582L ^ var1), new lR(f9.q, null, false), false),
               new rr(a<"e">(379, 7868680828305127160L ^ var1), new lR(f9.B, a<"e">(21813, 477623546690233013L ^ var1), true), false)
            ),
            List.of(
               new Bn(a<"e">(14528, 6073890128692940616L ^ var1), null),
               new Bn(a<"e">(22455, 3703890000368558137L ^ var1), null),
               new Bn(a<"e">(25874, 7805718460488110745L ^ var1), null),
               new Bn(a<"e">(1685, 8173127168655405332L ^ var1), null),
               new Bn(a<"e">(1930, 6748661504106770439L ^ var1), null),
               new Bn(a<"e">(17305, 8114933387016991765L ^ var1), null),
               new Bn(a<"e">(5500, 4184775732909810430L ^ var1), null),
               new Bn(a<"e">(2699, 8372459842114305284L ^ var1), null)
            )
         ),
         O6.class
      );
   }

   @Override
   public List<_A<?>> d() {
      return List.of(_Y.X);
   }

   public My d(O6 var1, int var2) {
      try {
         switch (var2) {
            case 0:
               return var1.O;
            case 1:
               return var1.ss;
            default:
               throw this.W(var2);
         }
      } catch (Pl var3) {
         throw a(var3);
      }
   }

   public f3 g(O6 var1, int var2) {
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

   public O6 e() {
      return new O6();
   }

   static {
      long var9 = a ^ 60738102943311L;
      long var11 = var9 ^ 8740502506117L;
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
      String var4 = "kh\u0090ð\u0098TN\b¯z\u0003\u0014ÔÏJÍ\"Ö\u008cÖàúù\u00835&¶ù\u00adk\u00165\u0018\u009dÙpç\u0090ª\u009c\u0096b<ð>tñ\u001e=Ð]ªãìL\u0085ü\u0018\u0013´~\u0099î&¨9ÇåZ¢WJÃ\u0086|®ö$°4\n\u001d\u0010Û\u0093d}Lß ³V:\u009d(Ü\u0015\u008eª\u0010xÛ\f$¬¶\u0095Ñ3ûùf£\u0093öå ýj\u0016Xê\"Äp#\u0095Ç\\Ù«\u0091ë\u0089\u0087;\t|<\u0091\u0082\u008c\u0014)ÈaÉ\u0001v\u0018Õ\u008d_\u0096ª\u0088q\u0090\u008bý<O\u001dÓ$\u0019¾ü£ôP\u0082=O ÕT\u009a\u0099Ì,0@)fc\u0086ß!\rî[/k\u0092ö\u009f\u0014\n)*TçVÒ8#\u0010N\u009f\u0084C\u0089;yüÊV=a\u001c0}Z\u0018\u008c\u009c\u0085Xë¯¾ðs\fF©\u0015A©úæ\u0098\u001e\u008f\u008c\u0086Ú\u009f";
      int var6 = "kh\u0090ð\u0098TN\b¯z\u0003\u0014ÔÏJÍ\"Ö\u008cÖàúù\u00835&¶ù\u00adk\u00165\u0018\u009dÙpç\u0090ª\u009c\u0096b<ð>tñ\u001e=Ð]ªãìL\u0085ü\u0018\u0013´~\u0099î&¨9ÇåZ¢WJÃ\u0086|®ö$°4\n\u001d\u0010Û\u0093d}Lß ³V:\u009d(Ü\u0015\u008eª\u0010xÛ\f$¬¶\u0095Ñ3ûùf£\u0093öå ýj\u0016Xê\"Äp#\u0095Ç\\Ù«\u0091ë\u0089\u0087;\t|<\u0091\u0082\u008c\u0014)ÈaÉ\u0001v\u0018Õ\u008d_\u0096ª\u0088q\u0090\u008bý<O\u001dÓ$\u0019¾ü£ôP\u0082=O ÕT\u009a\u0099Ì,0@)fc\u0086ß!\rî[/k\u0092ö\u009f\u0014\n)*TçVÒ8#\u0010N\u009f\u0084C\u0089;yüÊV=a\u001c0}Z\u0018\u008c\u009c\u0085Xë¯¾ðs\fF©\u0015A©úæ\u0098\u001e\u008f\u008c\u0086Ú\u009f"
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
                     g = new Zq(var11);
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

                  var4 = "kú\u0000\u000fWÕ\u008fö\u008cî¶@*ÝÞ,©\u0087\u007f'J\u008c\u0087ß¢Ùh/¿ø\u0088Õ\u0018rò\u0015\u008eDéÚ§t#Ä\u0094ùµ0º×á¨Dq\u00ad\fp";
                  var6 = "kú\u0000\u000fWÕ\u008fö\u008cî¶@*ÝÞ,©\u0087\u007f'J\u008c\u0087ß¢Ùh/¿ø\u0088Õ\u0018rò\u0015\u008eDéÚ§t#Ä\u0094ùµ0º×á¨Dq\u00ad\fp"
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 25409;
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
         throw new RuntimeException("a/Zq", var11);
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
         throw new RuntimeException("a/Zq" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
