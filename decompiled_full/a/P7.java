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

public class P7 extends PC<cj> {
   public static final P7 P;
   private static final long a = odd.RE(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map e = new HashMap(13);
   private static final long[] f;
   private static final ConcurrentMap g;
   private static final Map h;

   private P7(long var1) {
      var1 = a ^ var1;
      String var10003 = a<"y">(21387, 5731422284529541424L ^ var1);
      CNr[] var10004 = new CNr[b<"v">(4665, 4727912628079101074L ^ var1)];
      var10004[0] = new CNr(a<"y">(23618, 4395768412860100337L ^ var1), new lR(f9.g, null, false), true);
      var10004[1] = new CNr(a<"y">(8165, 704508121069940061L ^ var1), new lR(f9.q, null, false), true);
      var10004[2] = new CNr(a<"y">(8252, 1736103444504859276L ^ var1), new lR(f9.g, null, false), true);
      var10004[3] = new CNr(a<"y">(27983, 6854946075652497397L ^ var1), new lR(f9.q, null, false), true);
      var10004[4] = new CNr(a<"y">(29313, 6960068796837396543L ^ var1), new lR(f9.K, null, false), true);
      var10004[5] = new CNr(a<"y">(12785, 7338435135211127630L ^ var1), new lR(f9.B, a<"y">(2209, 2447540146207750677L ^ var1), true), true);
      var10004[b<"v">(14902, 4175132644911819930L ^ var1)] = new CNr(a<"y">(6378, 5435479211518618200L ^ var1), new lR(f9.q, null, false), true);
      var10004[b<"v">(17824, 6807198814805250831L ^ var1)] = new CNr(a<"y">(15920, 4980484726540553345L ^ var1), new lR(f9.q, null, false), true);
      var10004[b<"v">(30116, 3496495788722676489L ^ var1)] = new CNr(
         a<"y">(651, 2987490685907202110L ^ var1), new lR(f9.c, a<"y">(17250, 6947034083637998046L ^ var1), false), false
      );
      var10004[b<"v">(25389, 5159610703613457797L ^ var1)] = new CNr(a<"y">(24864, 4758531341337400214L ^ var1), new lR(f9.g, null, false), true);
      var10004[b<"v">(23380, 1272938789104995837L ^ var1)] = new CNr(a<"y">(32741, 2177557316280978780L ^ var1), new lR(f9.q, null, false), true);
      var10004[b<"v">(27621, 3289577971306593615L ^ var1)] = new CNr(a<"y">(26413, 840972825061496208L ^ var1), new lR(f9.K, null, false), true);
      super(new ma(var10003, List.of(var10004), List.of(), List.of()), cj.class);
   }

   @Override
   public List<_A<?>> s() {
      return List.of(_o.t, _k.q);
   }

   public HQ G(cj var1, int var2) {
      try {
         switch (var2) {
            case 0:
               return var1.h;
            case 1:
               return var1.l;
            case 2:
               return var1.Q;
            case 3:
               return var1.V;
            case 4:
               return var1.H;
            case 5:
               return var1.S;
            case 6:
               return var1.O;
            case 7:
               return var1.N;
            case 8:
               return var1.K;
            case 9:
               return var1.w;
            case 10:
               return var1.x;
            case 11:
               return var1.X;
            default:
               throw this.b(var2);
         }
      } catch (Pl var3) {
         throw a(var3);
      }
   }

   public void P(cj var1, int var2, DA var3) {
      switch (var2) {
         default:
            throw this.F(var2);
      }
   }

   public Object M(cj var1, int var2) {
      throw this.P(var2);
   }

   static {
      long var20 = a ^ 103790295539143L;
      long var22 = var20 ^ 26781183181070L;
      Cipher var11;
      Cipher var10000 = var11 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)(var20 << var12 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var18 = new String[15];
      int var16 = 0;
      String var15 = "ä\u0095IÏJÂÕm{×=\u0013ßH\u0012\u0012\u0010î\u008c¥Æ\u001d°ú\u0090ç%óèß[·B\u0010@\u009e\u001a\u001d\u009f¢ê\u0007\u0099\u0098\u0010¨\u008c\u0014ò\"\u0018xS¯2\u008aÊ}lGÅÜ¶-*n\u00920\u001eß\u001c\u000b8\u00156 £\u00adPÚê\u008b\u0095ªy¤\u0002xLo\u0011\u0083ÑUh\u008alÎÀ-2\u009e5\u0019*þ»Ì\u0010Ë\u0099].\u0006Û\\~Üzàd\bo¾X\u0010È\u008cX½\u0018¢»^x)ºwXè0â\u0010\u0087ñNÀ\u0084\u001aEKjòá\u0004è\u000b(\u0000\u0010öè)\u009e'l@ ¼\u0084'b\u007fÏéé\u0010!ù+Ú\u008c©ÿÀÞ\u001e\u0002\u0013\u008e´Eu\u0010\u009cC!-ß\u0097Þ(\u0012y«ë\u0098ß¸Ä\u0010ÑÕ-ô\u0098ªx·\u0017ï\u0097°=Éqx(oì\r{º\"\u0092\u0088`,ã]þ/eÒ\u0083¤\u009e\u009c/ª\u0000Q¶>qì\u0099¶ÝW53©,æ\u00adÅ\u009b";
      int var17 = "ä\u0095IÏJÂÕm{×=\u0013ßH\u0012\u0012\u0010î\u008c¥Æ\u001d°ú\u0090ç%óèß[·B\u0010@\u009e\u001a\u001d\u009f¢ê\u0007\u0099\u0098\u0010¨\u008c\u0014ò\"\u0018xS¯2\u008aÊ}lGÅÜ¶-*n\u00920\u001eß\u001c\u000b8\u00156 £\u00adPÚê\u008b\u0095ªy¤\u0002xLo\u0011\u0083ÑUh\u008alÎÀ-2\u009e5\u0019*þ»Ì\u0010Ë\u0099].\u0006Û\\~Üzàd\bo¾X\u0010È\u008cX½\u0018¢»^x)ºwXè0â\u0010\u0087ñNÀ\u0084\u001aEKjòá\u0004è\u000b(\u0000\u0010öè)\u009e'l@ ¼\u0084'b\u007fÏéé\u0010!ù+Ú\u008c©ÿÀÞ\u001e\u0002\u0013\u008e´Eu\u0010\u009cC!-ß\u0097Þ(\u0012y«ë\u0098ß¸Ä\u0010ÑÕ-ô\u0098ªx·\u0017ï\u0097°=Éqx(oì\r{º\"\u0092\u0088`,ã]þ/eÒ\u0083¤\u009e\u009c/ª\u0000Q¶>qì\u0099¶ÝW53©,æ\u00adÅ\u009b"
         .length();
      char var14 = 16;
      int var26 = -1;

      label54:
      while (true) {
         String var27 = var15.substring(++var26, var26 + var14);
         int var10001 = -1;

         while (true) {
            byte[] var19 = var11.doFinal(var27.getBytes("ISO-8859-1"));
            String var38 = a(var19).intern();
            switch (var10001) {
               case 0:
                  var18[var16++] = var38;
                  if ((var26 += var14) >= var17) {
                     b = var18;
                     c = new ConcurrentHashMap();
                     h = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var20 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[7];
                     int var3 = 0;
                     String var4 = "»ü^\u0000\u000bp\u0003¯\u0092¥¨è+\u007fâÓ\u001dý\u009c\u0015\u0081z\u0081k\u0086/\u0098W¸}Y\u0003\u001dÞ\rrIDÉc";
                     int var5 = "»ü^\u0000\u000bp\u0003¯\u0092¥¨è+\u007fâÓ\u001dý\u009c\u0015\u0081z\u0081k\u0086/\u0098W¸}Y\u0003\u001dÞ\rrIDÉc".length();
                     byte var2 = 0;

                     label36:
                     while (true) {
                        var10001 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
                        long[] var30 = var6;
                        var10001 = var3++;
                        long var42 = (var7[0] & 255L) << 56
                           | (var7[1] & 255L) << 48
                           | (var7[2] & 255L) << 40
                           | (var7[3] & 255L) << 32
                           | (var7[4] & 255L) << 24
                           | (var7[5] & 255L) << 16
                           | (var7[6] & 255L) << 8
                           | var7[7] & 255L;
                        byte var45 = -1;

                        while (true) {
                           long var8 = var42;
                           byte[] var10 = var0.doFinal(
                              new byte[]{
                                 (byte)(var8 >>> 56),
                                 (byte)(var8 >>> 48),
                                 (byte)(var8 >>> 40),
                                 (byte)(var8 >>> 32),
                                 (byte)(var8 >>> 24),
                                 (byte)(var8 >>> 16),
                                 (byte)(var8 >>> 8),
                                 (byte)var8
                              }
                           );
                           long var47 = (var10[0] & 255L) << 56
                              | (var10[1] & 255L) << 48
                              | (var10[2] & 255L) << 40
                              | (var10[3] & 255L) << 32
                              | (var10[4] & 255L) << 24
                              | (var10[5] & 255L) << 16
                              | (var10[6] & 255L) << 8
                              | var10[7] & 255L;
                           switch (var45) {
                              case 0:
                                 var30[var10001] = var47;
                                 if (var2 >= var5) {
                                    f = var6;
                                    g = new ConcurrentHashMap();
                                    P = new P7(var22);
                                    return;
                                 }
                                 break;
                              default:
                                 var30[var10001] = var47;
                                 if (var2 < var5) {
                                    continue label36;
                                 }

                                 var4 = "ÖèJãhö=×þ\u0096\u0097Øp\u0086ìu";
                                 var5 = "ÖèJãhö=×þ\u0096\u0097Øp\u0086ìu".length();
                                 var2 = 0;
                           }

                           byte var36 = var2;
                           var2 += 8;
                           var7 = var4.substring(var36, var2).getBytes("ISO-8859-1");
                           var30 = var6;
                           var10001 = var3++;
                           var42 = (var7[0] & 255L) << 56
                              | (var7[1] & 255L) << 48
                              | (var7[2] & 255L) << 40
                              | (var7[3] & 255L) << 32
                              | (var7[4] & 255L) << 24
                              | (var7[5] & 255L) << 16
                              | (var7[6] & 255L) << 8
                              | var7[7] & 255L;
                           var45 = 0;
                        }
                     }
                  }

                  var14 = var15.charAt(var26);
                  break;
               default:
                  var18[var16++] = var38;
                  if ((var26 += var14) < var17) {
                     var14 = var15.charAt(var26);
                     continue label54;
                  }

                  var15 = ";à¨\f©T\u0001\u001b¤sIÖ\u009e\u0095\u008b·\u00109\b6cÎ\u0003Îú\u0016\u0011Ú\u0092A°\u0095I";
                  var17 = ";à¨\f©T\u0001\u001b¤sIÖ\u009e\u0095\u008b·\u00109\b6cÎ\u0003Îú\u0016\u0011Ú\u0092A°\u0095I".length();
                  var14 = 16;
                  var26 = -1;
            }

            var27 = var15.substring(++var26, var26 + var14);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 11889;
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
         throw new RuntimeException("a/P7", var11);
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
         throw new RuntimeException("a/P7" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 19040;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = g.get(var14);
      if (var10000 != null) {
         return (Integer)var10000;
      }

      byte[] var4 = new byte[]{
         (byte)(var1 >>> 56),
         (byte)(var1 >>> 48),
         (byte)(var1 >>> 40),
         (byte)(var1 >>> 32),
         (byte)(var1 >>> 24),
         (byte)(var1 >>> 16),
         (byte)(var1 >>> 8),
         (byte)var1
      };
      long var5 = f[var3];
      byte[] var7 = new byte[]{
         (byte)(var5 >>> 56),
         (byte)(var5 >>> 48),
         (byte)(var5 >>> 40),
         (byte)(var5 >>> 32),
         (byte)(var5 >>> 24),
         (byte)(var5 >>> 16),
         (byte)(var5 >>> 8),
         (byte)var5
      };
      Long var8 = Thread.currentThread().threadId();
      Object[] var9 = (Object[])h.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            h.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/P7", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = g.putIfAbsent(var14, var17);
      if (var10000 == null) {
         var10000 = var17;
      }

      return (Integer)var10000;
   }

   private static int a(int var0, long var1, int var3, int var4, long var5) {
      if (var0 == var4 && var1 == var5) {
         return var3;
      } else {
         throw new IllegalArgumentException();
      }
   }

   private static int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = b(var4, var5);
      var1.setTarget(MethodHandles.insertArguments("a", 0, var4, var5, var7));
      return var7;
   }

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/P7" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
