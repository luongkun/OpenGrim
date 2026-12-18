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

public class _5 extends _A<bY> {
   public static final _5 m;
   public static final long F;
   public static final long w;
   public static final long i;
   public static final long d;
   public static final long W;
   private static final long a = odd.gH(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map e = new HashMap(13);

   private _5(long var1) {
      var1 = a ^ var1;
      super(
         new QR(
            a<"p">(7253, 7966079243645543475L ^ var1),
            List.of(
               new FC(a<"p">(325, 7481874334023842080L ^ var1), new lR(f9.U, null, false)),
               new FC(a<"p">(26965, 1951815060333793590L ^ var1), new lR(f9.U, null, false)),
               new FC(a<"p">(21627, 3948441092939852831L ^ var1), new lR(f9.U, null, false)),
               new FC(a<"p">(10740, 8001367604633653651L ^ var1), new lR(f9.B, a<"p">(26611, 7062416703908913042L ^ var1), false)),
               new FC(a<"p">(10187, 43947046044622761L ^ var1), new lR(f9.U, null, false))
            ),
            List.of()
         ),
         bY.class
      );
   }

   @Override
   public List<_A<?>> y() {
      return List.of(SX.v);
   }

   public boolean W(bY var1, int var2) {
      throw this.k(var2, f9.q);
   }

   public int m(bY var1, int var2) {
      throw this.k(var2, f9.K);
   }

   public float S(bY var1, int var2) {
      throw this.k(var2, f9.g);
   }

   public CharSequence f(bY var1, int var2) {
      try {
         switch (var2) {
            case 0:
               return var1.xx();
            case 1:
               return var1.wZ();
            case 2:
               return var1.xd();
            case 3:
            default:
               throw this.k(var2, f9.U);
            case 4:
         }
      } catch (Pl var3) {
         throw a(var3);
      }

      return var1.wI();
   }

   public Object c(bY var1, int var2) {
      try {
         switch (var2) {
            case 3:
               return var1.Op();
         }
      } catch (Pl var3) {
         throw a(var3);
      }

      throw this.k(var2, f9.B);
   }

   static {
      long var20 = a ^ 42117775442092L;
      long var22 = var20 ^ 137841830584888L;
      Cipher var11;
      Cipher var10000 = var11 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)(var20 << var12 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var18 = new String[7];
      int var16 = 0;
      String var15 = "ñÇ,óéT\u0017J¦w\u001a\u00adÐýVy 39\u0017ïÇ\u001e\u007f/Qëzfä\u001f\u008fT3!Sl\u0002\u009a÷\u001e\u0014ë\u0002\u0012\u00896{Õ\u0010\u0094\\µÅFõÙ\u000ex\u008eÁó?\u0010\u0090Â\u0010qq\u008e\u0003å\\¥\u00907fÓ%P\u000b\u0095\u0002\u0010SéÛ\u0080{$&\u0096£0\u007fRó¬*Â";
      int var17 = "ñÇ,óéT\u0017J¦w\u001a\u00adÐýVy 39\u0017ïÇ\u001e\u007f/Qëzfä\u001f\u008fT3!Sl\u0002\u009a÷\u001e\u0014ë\u0002\u0012\u00896{Õ\u0010\u0094\\µÅFõÙ\u000ex\u008eÁó?\u0010\u0090Â\u0010qq\u008e\u0003å\\¥\u00907fÓ%P\u000b\u0095\u0002\u0010SéÛ\u0080{$&\u0096£0\u007fRó¬*Â"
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
                     Cipher var1;
                     var10000 = var1 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var2 = 1; var2 < 8; var2++) {
                        var10003[var2] = (byte)(var20 << var2 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var0 = new long[5];
                     int var4 = 0;
                     String var5 = "dî+\u009azr\\\u0095¹3Æ\u0007\u0095\u00ad\u009d?\u008a~«[²HN\u0092";
                     int var6 = "dî+\u009azr\\\u0095¹3Æ\u0007\u0095\u00ad\u009d?\u008a~«[²HN\u0092".length();
                     byte var3 = 0;

                     label36:
                     while (true) {
                        var10001 = var3;
                        var3 += 8;
                        byte[] var7 = var5.substring(var10001, var3).getBytes("ISO-8859-1");
                        long[] var30 = var0;
                        var10001 = var4++;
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
                           byte[] var10 = var1.doFinal(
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
                                 if (var3 >= var6) {
                                    w = var0[1];
                                    i = var0[3];
                                    W = var0[4];
                                    F = var0[2];
                                    d = var0[0];
                                    m = new _5(var22);
                                    return;
                                 }
                                 break;
                              default:
                                 var30[var10001] = var47;
                                 if (var3 < var6) {
                                    continue label36;
                                 }

                                 var5 = "ï\u008cÅÁ\u001du\u00ad$ù¿îæ\u008f×[h";
                                 var6 = "ï\u008cÅÁ\u001du\u00ad$ù¿îæ\u008f×[h".length();
                                 var3 = 0;
                           }

                           byte var36 = var3;
                           var3 += 8;
                           var7 = var5.substring(var36, var3).getBytes("ISO-8859-1");
                           var30 = var0;
                           var10001 = var4++;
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

                  var15 = "\u001aÊ_\u00023l,\u001báQD\\³»á¨\u0010\u0093áz×U5úq\u008fþ\u0094#å#\u00144";
                  var17 = "\u001aÊ_\u00023l,\u001báQD\\³»á¨\u0010\u0093áz×U5úq\u008fþ\u0094#å#\u00144".length();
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 23283;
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
         throw new RuntimeException("a/_5", var11);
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
         throw new RuntimeException("a/_5" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
