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

public class Pp extends PC<c6> {
   public static final Pp Q;
   private static final long a = odd.ME(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map e = new HashMap(13);
   private static final long[] f;
   private static final ConcurrentMap g;
   private static final Map h;

   private Pp(long var1) {
      var1 = a ^ var1;
      String var10003 = a<"r">(27566, 8625316789039686233L ^ var1);
      CNr[] var10004 = new CNr[b<"n">(25956, 6629186794079021824L ^ var1)];
      var10004[0] = new CNr(a<"r">(26123, 7257358679207899133L ^ var1), new lR(f9.g, null, false), true);
      var10004[1] = new CNr(a<"r">(10979, 3824987588449772319L ^ var1), new lR(f9.q, null, false), true);
      var10004[2] = new CNr(a<"r">(16385, 7326639512970152440L ^ var1), new lR(f9.g, null, false), true);
      var10004[3] = new CNr(a<"r">(2662, 8126426831145829269L ^ var1), new lR(f9.U, null, false), true);
      var10004[4] = new CNr(a<"r">(32699, 1011466359316051534L ^ var1), new lR(f9.K, null, false), true);
      var10004[5] = new CNr(a<"r">(14837, 6311135652856442893L ^ var1), new lR(f9.q, null, false), true);
      var10004[b<"n">(6909, 4664640312989815965L ^ var1)] = new CNr(a<"r">(23245, 2241332108062577469L ^ var1), new lR(f9.q, null, false), true);
      var10004[b<"n">(30983, 3466624710908114788L ^ var1)] = new CNr(
         a<"r">(16236, 1454317671672002193L ^ var1), new lR(f9.c, a<"r">(7250, 1698697345572705702L ^ var1), false), false
      );
      var10004[b<"n">(118, 4315552564067503636L ^ var1)] = new CNr(a<"r">(27112, 550289332778098713L ^ var1), new lR(f9.g, null, false), true);
      var10004[b<"n">(28089, 3999203328871097311L ^ var1)] = new CNr(a<"r">(32745, 6252330054463616539L ^ var1), new lR(f9.q, null, false), true);
      var10004[b<"n">(27962, 158632520084480861L ^ var1)] = new CNr(a<"r">(8338, 816719074020927852L ^ var1), new lR(f9.q, null, false), true);
      var10004[b<"n">(5806, 1308761339076778187L ^ var1)] = new CNr(a<"r">(20273, 1712586582243821262L ^ var1), new lR(f9.U, null, false), true);
      super(new ma(var10003, List.of(var10004), List.of(), List.of()), c6.class);
   }

   @Override
   public List<_A<?>> s() {
      return List.of(_r.F);
   }

   public HQ a(c6 var1, int var2) {
      try {
         switch (var2) {
            case 0:
               return var1.h;
            case 1:
               return var1.F;
            case 2:
               return var1.Q;
            case 3:
               return var1.k;
            case 4:
               return var1.H;
            case 5:
               return var1.c;
            case 6:
               return var1.O;
            case 7:
               return var1.n;
            case 8:
               return var1.w;
            case 9:
               return var1.x;
            case 10:
               return var1.b;
            case 11:
               return var1.A;
            default:
               throw this.b(var2);
         }
      } catch (Pl var3) {
         throw a(var3);
      }
   }

   public void F(c6 var1, int var2, DA var3) {
      switch (var2) {
         default:
            throw this.F(var2);
      }
   }

   public Object j(c6 var1, int var2) {
      throw this.P(var2);
   }

   static {
      long var20 = a ^ 22645158301196L;
      long var22 = var20 ^ 69668402934442L;
      Cipher var11;
      Cipher var10000 = var11 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)(var20 << var12 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var18 = new String[14];
      int var16 = 0;
      String var15 = "\u0085L×\u008aú\u0094êÑ:\u0098@Á²àÛ\u009c\u0088sÞ\t\u00051NgFÇ\u001f\u0095åï\u0081\u0096\u0010\u000bùl»\u009fXcÚÂ:¿ºÈ?ù\u0083\u0010ã\u009cÁ\u0019Ë5TZ9ül\u0000\u008c\u0081;Í sÕ¼sÁèÙ\u001bd\u007fø8ÑªqQÈÃ.\u0005hÖ»û2\u0083ãÌL*\u0094\u0085\u0010\u008aà[fôJJ\\Z%\u00ad*O5½ð\u0010\u0085°vSçÆ\u0083\u0095\u001fzD]BIRÉ\u0010éºSÛ\t\u001fÃ2Ëºe÷k¡ðW\u0010àïË\u0003ì~f¶Þâp\u009cÞ\u0088õ\u0094 s-yä¶T\u0097Ýß:\u0081E\t\u0013M¿Ò²´NÆZ\u008a}¥\u0000\u001df@\u009f*L\u0010Ê4\u000e\u000fmBé±O\fZ\u0003}\u0090óæ\u0010h7-Ú\u0019\u0093Ü1(\u0089Zí\u0014\u0084\u0089<\u0010\u0018h\"D\u00110à\u001bå{Õ*Û\u009e\u0015X";
      int var17 = "\u0085L×\u008aú\u0094êÑ:\u0098@Á²àÛ\u009c\u0088sÞ\t\u00051NgFÇ\u001f\u0095åï\u0081\u0096\u0010\u000bùl»\u009fXcÚÂ:¿ºÈ?ù\u0083\u0010ã\u009cÁ\u0019Ë5TZ9ül\u0000\u008c\u0081;Í sÕ¼sÁèÙ\u001bd\u007fø8ÑªqQÈÃ.\u0005hÖ»û2\u0083ãÌL*\u0094\u0085\u0010\u008aà[fôJJ\\Z%\u00ad*O5½ð\u0010\u0085°vSçÆ\u0083\u0095\u001fzD]BIRÉ\u0010éºSÛ\t\u001fÃ2Ëºe÷k¡ðW\u0010àïË\u0003ì~f¶Þâp\u009cÞ\u0088õ\u0094 s-yä¶T\u0097Ýß:\u0081E\t\u0013M¿Ò²´NÆZ\u008a}¥\u0000\u001df@\u009f*L\u0010Ê4\u000e\u000fmBé±O\fZ\u0003}\u0090óæ\u0010h7-Ú\u0019\u0093Ü1(\u0089Zí\u0014\u0084\u0089<\u0010\u0018h\"D\u00110à\u001bå{Õ*Û\u009e\u0015X"
         .length();
      char var14 = ' ';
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
                     String var4 = "\u008bÎÐ\u007fÐ³\u0087\u001cV@ø\u0096ÿ{Í\u0013¿´\u0080Í\u0003\u008cæ\u0012\u009eW\u008f!\u0003ú°N4\u0016Á9óa\u0005\u0097";
                     int var5 = "\u008bÎÐ\u007fÐ³\u0087\u001cV@ø\u0096ÿ{Í\u0013¿´\u0080Í\u0003\u008cæ\u0012\u009eW\u008f!\u0003ú°N4\u0016Á9óa\u0005\u0097"
                        .length();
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
                                    Q = new Pp(var22);
                                    return;
                                 }
                                 break;
                              default:
                                 var30[var10001] = var47;
                                 if (var2 < var5) {
                                    continue label36;
                                 }

                                 var4 = "ë\u0086R \\\u001b\u0010Ô<üé\u0085\u008e6í}";
                                 var5 = "ë\u0086R \\\u001b\u0010Ô<üé\u0085\u008e6í}".length();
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

                  var15 = "ê\u0088à>²xiµ±êäáDå\b<\u0010\u000b*ÈÒ\u0091\u0004ä\u0002\u0094*Ô¶í\u0017Q<";
                  var17 = "ê\u0088à>²xiµ±êäáDå\b<\u0010\u000b*ÈÒ\u0091\u0004ä\u0002\u0094*Ô¶í\u0017Q<".length();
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 30034;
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
         throw new RuntimeException("a/Pp", var11);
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
         throw new RuntimeException("a/Pp" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 29376;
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
         throw new RuntimeException("a/Pp", var15);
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
         throw new RuntimeException("a/Pp" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
