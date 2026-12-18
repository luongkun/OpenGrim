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

public class ZA extends Z2<Om> {
   public static final ZA S;
   private static final long a = odd.ZE(MethodHandles.lookup().lookupClass());
   private static final String[] c;
   private static final ConcurrentMap d;
   private static final Map e = new HashMap(13);

   private ZA(long var1) {
      var1 = a ^ var1;
      super(
         new C7(
            a<"g">(18787, 1372748564484837227L ^ var1),
            List.of(
               new rr(a<"g">(27800, 8716703333451491991L ^ var1), new lR(f9.B, a<"g">(16863, 4437352807945291732L ^ var1), true), false),
               new rr(a<"g">(29650, 678446931060159954L ^ var1), new lR(f9.q, null, false), false)
            ),
            List.of(
               new Bn(a<"g">(13607, 1433646595260298020L ^ var1), null),
               new Bn(a<"g">(6980, 6139198740823743813L ^ var1), null),
               new Bn(a<"g">(30698, 6147563334642692580L ^ var1), null),
               new Bn(a<"g">(8487, 2763764496488441645L ^ var1), null),
               new Bn(a<"g">(13150, 5213879350088414547L ^ var1), null),
               new Bn(a<"g">(26135, 306877745126334491L ^ var1), null),
               new Bn(a<"g">(2671, 641335671573679206L ^ var1), null),
               new Bn(a<"g">(16255, 7590182410682448253L ^ var1), null)
            )
         ),
         Om.class
      );
   }

   @Override
   public List<_A<?>> d() {
      return List.of(_o.t);
   }

   public My b(Om var1, int var2) {
      try {
         switch (var2) {
            case 0:
               return var1.VI;
            case 1:
               return var1.O;
            default:
               throw this.W(var2);
         }
      } catch (Pl var3) {
         throw a(var3);
      }
   }

   public f3 V(Om var1, int var2) {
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

   public Om P() {
      return new Om();
   }

   static {
      long var9 = a ^ 89637237198805L;
      long var11 = var9 ^ 104774873951528L;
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
      String var4 = "Bkx«ì§ÿúäÃðD\u001f|ÕUo\u0088\u0083\fJ\u0088õk ªGtèý\u001e\u00972B\u0007î\b½c|Ð~D\u0094|¯\u001d\u0088\u0018Ä\u0092$?Í\u0015ðß(V\u0005\u0011\u0011Ðc'\u0096\u008b\u000b'Àñ\u0007¡\u0086\u0015$ÿ,V^¹5Þ4¼º»\u0082ù©°Tl2× iú ¡\u0089\u001eæî<=ù¯+\ni\u0090cÉ$~Â\u001c\u0085:-º\u001b<TÊ6å\u0081ám ½no\u0005½\u0080ä÷¼Rö9ç,µ\u009dBtÛà\u0096PªÂâSÚ÷RðÄí\u0018I[\u009e\u0011uhâç:O\u00994á\u0086}\u008a\u0006\u000fÓ'¯¸\u0016&\u0010\u0005÷lî\u0088âéáé4 °/\u009c\u001d\u0096  \u0011â\u0002v¨\u0004ÛBøÆ®\u0003ªÓ>JI¼s\u009c'\u0098 \u0088\u009bHÚQåÿ¶ h\u0004Î\\ç\u0086=À\u0004Q\u00adþã3 \u0090\u0017Wcâã×\u009d\u0000ª}_yP\u007f!Æ \u000e×\u0090\u0093\nÎï\u008es£>\u0091`ÓX\u0083?ñçwV¶S\u0082ø\u0002\u0013\u008f\u0016\u000e£\r";
      int var6 = "Bkx«ì§ÿúäÃðD\u001f|ÕUo\u0088\u0083\fJ\u0088õk ªGtèý\u001e\u00972B\u0007î\b½c|Ð~D\u0094|¯\u001d\u0088\u0018Ä\u0092$?Í\u0015ðß(V\u0005\u0011\u0011Ðc'\u0096\u008b\u000b'Àñ\u0007¡\u0086\u0015$ÿ,V^¹5Þ4¼º»\u0082ù©°Tl2× iú ¡\u0089\u001eæî<=ù¯+\ni\u0090cÉ$~Â\u001c\u0085:-º\u001b<TÊ6å\u0081ám ½no\u0005½\u0080ä÷¼Rö9ç,µ\u009dBtÛà\u0096PªÂâSÚ÷RðÄí\u0018I[\u009e\u0011uhâç:O\u00994á\u0086}\u008a\u0006\u000fÓ'¯¸\u0016&\u0010\u0005÷lî\u0088âéáé4 °/\u009c\u001d\u0096  \u0011â\u0002v¨\u0004ÛBøÆ®\u0003ªÓ>JI¼s\u009c'\u0098 \u0088\u009bHÚQåÿ¶ h\u0004Î\\ç\u0086=À\u0004Q\u00adþã3 \u0090\u0017Wcâã×\u009d\u0000ª}_yP\u007f!Æ \u000e×\u0090\u0093\nÎï\u008es£>\u0091`ÓX\u0083?ñçwV¶S\u0082ø\u0002\u0013\u008f\u0016\u000e£\r"
         .length();
      char var3 = 24;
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
                     S = new ZA(var11);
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

                  var4 = "HË\u000e\u0014\"<5y\u0081±\u0099/@SÞ\u0001\u0010ÞÑ6M®ô\u0087L~Ïuã\b\u00ad\u0088S";
                  var6 = "HË\u000e\u0014\"<5y\u0081±\u0099/@SÞ\u0001\u0010ÞÑ6M®ô\u0087L~Ïuã\b\u00ad\u0088S".length();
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 9460;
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
         throw new RuntimeException("a/ZA", var11);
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
         throw new RuntimeException("a/ZA" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
