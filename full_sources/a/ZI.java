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

public class ZI extends Z2<qF> {
   public static final ZI H;
   private static final long a = odd.jH(MethodHandles.lookup().lookupClass());
   private static final String[] c;
   private static final ConcurrentMap d;
   private static final Map e = new HashMap(13);

   private ZI(int var1, char var2, int var3) {
      long var4 = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ a;
      super(
         new C7(
            a<"v">(16020, 8624669626663723876L ^ var4),
            List.of(
               new rr(a<"v">(5889, 5120630104281500400L ^ var4), new lR(f9.g, null, false), false),
               new rr(a<"v">(22590, 8718893830026659274L ^ var4), new lR(f9.q, null, false), false)
            ),
            List.of(
               new Bn(a<"v">(31187, 213056659446244397L ^ var4), null),
               new Bn(a<"v">(5885, 8541427250093181698L ^ var4), null),
               new Bn(a<"v">(28118, 7143344476164304938L ^ var4), null),
               new Bn(a<"v">(18310, 5830909357447518837L ^ var4), null),
               new Bn(a<"v">(23452, 8989569793256457838L ^ var4), null),
               new Bn(a<"v">(25064, 3746147182983691295L ^ var4), null),
               new Bn(a<"v">(23498, 5090524132227778111L ^ var4), null),
               new Bn(a<"v">(25731, 8513176585588160885L ^ var4), null)
            )
         ),
         qF.class
      );
   }

   @Override
   public List<_A<?>> d() {
      return List.of();
   }

   public My c(qF var1, int var2) {
      try {
         switch (var2) {
            case 0:
               return var1.YU;
            case 1:
               return var1.O;
            default:
               throw this.W(var2);
         }
      } catch (Pl var3) {
         throw a(var3);
      }
   }

   public f3 a(qF var1, int var2) {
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

   public qF U() {
      return new qF();
   }

   static {
      long var9 = a ^ 87367168244996L;
      long var10001 = var9 ^ 48277134195719L;
      int var11 = (int)((var9 ^ 48277134195719L) >>> 32);
      int var12 = (int)((var9 ^ 48277134195719L) << 32 >>> 48);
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
      String var4 = "Æwzý\u007fJé\u0010§äão¬\u008c\u0015\u009a A\u0084Haá¶ÃA\u001cwD@v+Ö\u0087bLÔ£¾\u0010Bj¡\u00133\u0095XÊ,> \u008c \u0095ô}{\u0016I?\u0007PéÂ?\u0092\u0014Z\u0093\u008eñ\n\u0002½Å\u0096Ý¥û\u008at\u008d\u0085 \rmh\u009c3\u0080aA°\tÖ²´\u0098\u009b(\u0013\u00ad^Aü¨ Ð-¬r£n\u007f\u0098× ½Çu&µ\u008bá¢cN\u0093¨\u0001uþ[(2\u0003\u000bú\u0080¬-0}\\éÚãÝ·\u0018\u0082[,Î+\u001em;\u0092òØ\u0094ã´k\u0011PæZÖÈáÀ\u0082 è\u0084ëó-\u001d»¾¿\u0012H0¼\"öÙrá9f2çyíý[YëÎb\u0003å\u0010U\fE\u0087ÙmL\u008fÝï÷1ì[çi\u0010\u0094\u009f\"v£KòÑ!A\u009b\u0097sLÉ\u0017";
      int var6 = "Æwzý\u007fJé\u0010§äão¬\u008c\u0015\u009a A\u0084Haá¶ÃA\u001cwD@v+Ö\u0087bLÔ£¾\u0010Bj¡\u00133\u0095XÊ,> \u008c \u0095ô}{\u0016I?\u0007PéÂ?\u0092\u0014Z\u0093\u008eñ\n\u0002½Å\u0096Ý¥û\u008at\u008d\u0085 \rmh\u009c3\u0080aA°\tÖ²´\u0098\u009b(\u0013\u00ad^Aü¨ Ð-¬r£n\u007f\u0098× ½Çu&µ\u008bá¢cN\u0093¨\u0001uþ[(2\u0003\u000bú\u0080¬-0}\\éÚãÝ·\u0018\u0082[,Î+\u001em;\u0092òØ\u0094ã´k\u0011PæZÖÈáÀ\u0082 è\u0084ëó-\u001d»¾¿\u0012H0¼\"öÙrá9f2çyíý[YëÎb\u0003å\u0010U\fE\u0087ÙmL\u008fÝï÷1ì[çi\u0010\u0094\u009f\"v£KòÑ!A\u009b\u0097sLÉ\u0017"
         .length();
      char var3 = 16;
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
                     H = new ZI(var11, (char)var12, var13);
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

                  var4 = "<z8\u009fï)sâXxòR[Ë\u0016Ð\u00ad.Ø¥\u008e1\u0092\n¶ZÔ\u0089A\u0016Ì>\u0018Í\u0097÷\t±a5\u009cÑ\u0096\u0086¼\u0003¬ÔnÑ\u0016\u0093\u0085Ô\u00adi¤";
                  var6 = "<z8\u009fï)sâXxòR[Ë\u0016Ð\u00ad.Ø¥\u008e1\u0092\n¶ZÔ\u0089A\u0016Ì>\u0018Í\u0097÷\t±a5\u009cÑ\u0096\u0086¼\u0003¬ÔnÑ\u0016\u0093\u0085Ô\u00adi¤"
                     .length();
                  var3 = ' ';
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 23797;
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
         throw new RuntimeException("a/ZI", var11);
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
         throw new RuntimeException("a/ZI" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
