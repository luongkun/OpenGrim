package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public class _S extends _A<f6> {
   public static final _S u;
   public static final long a;
   public static final long H;
   public static final long k;
   public static final long i;
   public static final long j;
   private static final long b = odd.fJ(MethodHandles.lookup().lookupClass());
   private static final String[] c;
   private static final ConcurrentMap d;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[28];
   private static final String[] g = new String[28];

   private _S(long var1) {
      var1 = b ^ var1;
      super(
         new QR(
            a<"p">(24321, 4248478723540263012L ^ var1),
            List.of(
               new FC(a<"p">(15275, 8430066101688747213L ^ var1), new lR(b<"Ò">(-3821097308349526193L, var1), null, false)),
               new FC(a<"p">(24377, 3729439207978541149L ^ var1), new lR(b<"Ò">(-3819528799069578156L, var1), null, false)),
               new FC(a<"p">(9761, 5102292993766283590L ^ var1), new lR(b<"Ò">(-3819528799069578156L, var1), null, false)),
               new FC(a<"p">(6858, 6050840866667128234L ^ var1), new lR(b<"Ò">(-3821264311354573212L, var1), a<"p">(6486, 111704732820235831L ^ var1), false)),
               new FC(a<"p">(20291, 627373749958979617L ^ var1), new lR(b<"Ò">(-3819528799069578156L, var1), null, false))
            ),
            List.of()
         ),
         f6.class
      );
   }

   @Override
   public List<_A<?>> y() {
      long var1 = b ^ 12203184749330L;
      return List.of(b<"Ò">(-3014473205687796312L, var1));
   }

   public boolean R(f6 var1, int var2) {
      long var3 = b ^ 7168295772906L;
      throw b<"s">(this, var2, b<"Ò">(1140985751506126716L, var3), 1141097847406098313L, var3);
   }

   public int w(f6 param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/_S.b J
      // 03: ldc2_w 117220681824224
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w -7288831771436415396
      // 0b: lload 3
      // 0c: invokedynamic ¤ (JJ)Ljava/lang/String; bsm=a/_S.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 5
      // 13: iload 2
      // 14: aload 5
      // 16: ifnonnull 47
      // 19: lookupswitch 49 1 0 29
      // 2c: ldc2_w -7288653308662824237
      // 2f: lload 3
      // 30: invokedynamic ¤ (Ljava/lang/Object;JJ)La/Pl; bsm=a/_S.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: athrow
      // 36: aload 1
      // 37: invokevirtual a/f6.i4 ()I
      // 3a: goto 47
      // 3d: ldc2_w -7288653308662824237
      // 40: lload 3
      // 41: invokedynamic ¤ (Ljava/lang/Object;JJ)La/Pl; bsm=a/_S.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46: athrow
      // 47: goto 5f
      // 4a: aload 0
      // 4b: iload 2
      // 4c: ldc2_w -7288556031856386194
      // 4f: lload 3
      // 50: invokedynamic Ò (JJ)La/f9; bsm=a/_S.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55: ldc2_w -7286944687456591229
      // 58: lload 3
      // 59: invokedynamic s (Ljava/lang/Object;ILjava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/_S.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e: athrow
      // 5f: ireturn
      // try (8 -> 12): 12 a/Pl
      // try (11 -> 18): 19 a/Pl
   }

   public float S(f6 var1, int var2) {
      long var3 = b ^ 37389940936544L;
      throw b<"s">(this, var2, b<"Ò">(-2136537181212614251L, var3), -2134746943136032253L, var3);
   }

   public CharSequence t(f6 var1, int var2) {
      long var3 = b ^ 116673081027790L;

      try {
         switch (var2) {
            case 1:
               return var1.NO();
            case 2:
               return var1.Na();
            case 3:
            default:
               throw b<"s">(this, var2, b<"Ò">(-9083432161733044389L, var3), -9083317432618059347L, var3);
            case 4:
         }
      } catch (Pl var5) {
         throw b<"¤">(var5, -9081648358397289987L, var3);
      }

      return var1.NV();
   }

   public Object S(f6 var1, int var2) {
      long var3 = b ^ 84768143134028L;

      try {
         switch (var2) {
            case 3:
               return var1.iY();
         }
      } catch (Pl var5) {
         throw b<"¤">(var5, 6950646226739771519L, var3);
      }

      throw b<"s">(this, var2, b<"Ò">(6950936284112237648L, var3), 6950098684443629615L, var3);
   }

   static {
      long var20 = b ^ 74352590241525L;
      long var22 = var20 ^ 138681898791944L;
      b();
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
      String var15 = "×g>*dêÅýºbA\u0004L¦\u0095x \u0016fÐÍVÙS<]£\rä¦Ávgo\u0014Ó½ç\u009b¤\b«teY3\u0007_\u008d\u0010{à\u008d/Gæ!\u001d¹ÕÛ;\u00852\u001c\u0092\u0010®B6%Pº»ì¦í\u0093Ã\u00857ýÔ\u0010×\u0013H\u0080Mµ\u0081\u008fÇ§«S\u0010g\u0098Ë";
      int var17 = "×g>*dêÅýºbA\u0004L¦\u0095x \u0016fÐÍVÙS<]£\rä¦Ávgo\u0014Ó½ç\u009b¤\b«teY3\u0007_\u008d\u0010{à\u008d/Gæ!\u001d¹ÕÛ;\u00852\u001c\u0092\u0010®B6%Pº»ì¦í\u0093Ã\u00857ýÔ\u0010×\u0013H\u0080Mµ\u0081\u008fÇ§«S\u0010g\u0098Ë"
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
                     c = var18;
                     d = new ConcurrentHashMap();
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
                     String var5 = "ê\u008f\u009bïáê=\u00812]\u0000ýÑ\u0083²Á\u001e,\u0094óÎÝT.";
                     int var6 = "ê\u008f\u009bïáê=\u00812]\u0000ýÑ\u0083²Á\u001e,\u0094óÎÝT.".length();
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
                                    H = var0[2];
                                    k = var0[0];
                                    i = var0[4];
                                    a = var0[3];
                                    j = var0[1];
                                    u = new _S(var22);
                                    return;
                                 }
                                 break;
                              default:
                                 var30[var10001] = var47;
                                 if (var3 < var6) {
                                    continue label36;
                                 }

                                 var5 = "\u009a]zëãþË\u0088ó¯õ0\u0092ow\u0086";
                                 var6 = "\u009a]zëãþË\u0088ó¯õ0\u0092ow\u0086".length();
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

                  var15 = "Õ5åÛÃ°DÌ\u0015BÈæ¤´b?1\u008b\u007f§S¼°\u009c\u009f×ä\u009bTåñq\u0010 \u0016\u000bÉr\u001fFò¹\u0096\u008b1\u008f\u000f\u0015\u0086";
                  var17 = "Õ5åÛÃ°DÌ\u0015BÈæ¤´b?1\u008b\u007f§S¼°\u009c\u009f×ä\u009bTåñq\u0010 \u0016\u000bÉr\u001fFò¹\u0096\u008b1\u008f\u000f\u0015\u0086"
                     .length();
                  var14 = ' ';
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 13721;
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
         throw new RuntimeException("a/_S", var11);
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
         throw new RuntimeException("a/_S" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (g[var4] != null) {
         return var4;
      }

      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 53;
         case 1 -> 50;
         case 2 -> 22;
         case 3 -> 10;
         case 4 -> 34;
         case 5 -> 2;
         case 6 -> 35;
         case 7 -> 37;
         case 8 -> 31;
         case 9 -> 7;
         case 10 -> 15;
         case 11 -> 18;
         case 12 -> 63;
         case 13 -> 52;
         case 14 -> 1;
         case 15 -> 24;
         case 16 -> 14;
         case 17 -> 56;
         case 18 -> 11;
         case 19 -> 44;
         case 20 -> 39;
         case 21 -> 58;
         case 22 -> 28;
         case 23 -> 45;
         case 24 -> 16;
         case 25 -> 17;
         case 26 -> 48;
         case 27 -> 30;
         case 28 -> 62;
         case 29 -> 26;
         case 30 -> 4;
         case 31 -> 36;
         case 32 -> 29;
         case 33 -> 61;
         case 34 -> 8;
         case 35 -> 59;
         case 36 -> 9;
         case 37 -> 55;
         case 38 -> 49;
         case 39 -> 60;
         case 40 -> 40;
         case 41 -> 57;
         case 42 -> 27;
         case 43 -> 12;
         case 44 -> 42;
         case 45 -> 33;
         case 46 -> 32;
         case 47 -> 3;
         case 48 -> 5;
         case 49 -> 38;
         case 50 -> 19;
         case 51 -> 6;
         case 52 -> 21;
         case 53 -> 41;
         case 54 -> 23;
         case 55 -> 25;
         case 56 -> 0;
         case 57 -> 43;
         case 58 -> 51;
         case 59 -> 46;
         case 60 -> 20;
         case 61 -> 47;
         case 62 -> 13;
         default -> 54;
      };
      int[] var7 = new int[6];

      for (int var8 = 0; var8 < 6; var8++) {
         int var9 = 7 * (5 - var8);
         int var10 = (int)(var0 >>> var9 & 127L);
         var10 -= var6;
         if (var10 < 0) {
            var10 += 128;
         }

         var7[var8] = var10;
      }

      char[] var13 = ((String)var5).toCharArray();

      for (int var14 = 0; var14 < var13.length; var14++) {
         int var16 = var7[var14 % var7.length];
         if (var16 == 0) {
            break;
         }

         var13[var14] = (char)(var13[var14] ^ var16);
      }

      g[var4] = new String(var13);
      return var4;
   }

   private static void b() {
      f[0] = "\u0015\u0003j+";
      f[1] = int.class;
      g[1] = "java/lang/Integer";
      f[2] = "^{\u001e\"";
      f[3] = "=\u001c\u0018FQ\u00016\u0013\t\t-\u00189\t\u0007J\u001a(/\u001e\u000bW\u000b\u00048\u0013";
      f[4] = "iZ\u0016>7";
      f[5] = "n+\u0014\nfNe$\u0005E\u001bVv#\f\f";
      f[6] = "PDY/";
      f[7] = "X{\u001e%";
      f[8] = float.class;
      g[8] = "java/lang/Float";
      f[9] = "\u007f\u0006p;l*t\tat\r$\u007f\u0002e.";
      f[10] = "%\u001bQ\u0000";
      f[11] = boolean.class;
      g[11] = "java/lang/Boolean";
      f[12] = "co\u00169E=h`\u0007v(9h|3=\u001a$l`\u0003=";
      f[13] = "\u0001d\u007f7X\u0003@d96g>8-q6\u0018\\Xlqp\u0019";
      f[14] = "%uBG2vdu\u0004F\ro\u001c<LFr)|}L\u0000s";
      f[15] = " ye7i+6w#R6D8)'3k%#tjRl487d2-4~6[h3z//6lm<!H";
      f[16] = "\b\f.<8n\u001e\u0002hY_\u0001S\fm#?l\u0002\\z%\u0004\u007f\u000fAqgedR\f\u0010gms\u0017Wl6u\u007fT=";
      f[17] = "4?yE!\u001213a\u001bD\t\u000bczF'\u0016jfv^y";
      f[18] = "\u00003z`\u001b%^'~8t!:u<r\u001d9Uw3g\u0019K";
      f[19] = ";ms~\u0001e-c5\u001bA\n`m0a\u0006g1='g=t< ,%\\oamM+M;!7u\"\u00052<\\";
      f[20] = "(XX+q\u001eiX\u001e*N\u0015\u0011\u0011V*1AqPVl0";
      f[21] = "xhyO^C9h?NaLA!wN\u001e\u001c!`w\b\u001f";
      f[22] = "\"\b\u001byY}c\b]xf^\u001bA\u0015x\u0019\"{\u0000\u0015>\u0018";
      f[23] = "d?yq-\u001fr1?\u0014xp>w7z-A23:.\u0011L{~)( @?s}\u0014";
      f[24] = "Ty\u000f\u0003EJBwIf\u0006%\u000fyL\u001cBH^)[\u001ay[S4PX\u0018@\u000ey1\u0018\u0018YSvP\u0003E\u00142";
      f[25] = "#F\u0006q(\u00035H@\u0014OlxFEn/\u0001)\u0016Rh\u0014\u0012$\u000bY*u\tyF8*+\u000e\u007f\u0017IkeW\u007fw";
      f[26] = "Z\u000e\u001e`aKL\u0000X\u0005\u0007$\u0001\u000e]\u007ffIP^Jy]Z]CA;<A\u0000\u000e 5g[AERc1\\]?";
      f[27] = "'t\r7$cftK6\u001bI\u001e=\u00036d<~|\u0003pe";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, _S.class.getClassLoader());
            f[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field c(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field d(Class var0, String var1, Class var2) {
      Field var3 = c(var0, var1, var2);
      if (var3 != null) {
         return var3;
      }

      Class[] var4 = var0.getInterfaces();
      if (var4 != null) {
         for (int var5 = 0; var5 < var4.length; var5++) {
            var3 = d(var4[var5], var1, var2);
            if (var3 != null) {
               return var3;
            }
         }
      }

      return null;
   }

   private static Field g(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = g[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = c(var12, var10, var11);
         if (var13 != null) {
            f[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
               if (var13 != null) {
                  f[var4] = new SimpleImmutableEntry<>(var13, var8);
                  return var13;
               }
            }
         }

         if (var12.getName().equals("java.lang.Object")) {
            StringBuffer var19 = new StringBuffer();
            var19.append("NoSuchFieldException in ").append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
            throw new RuntimeException(var19.toString());
         }

         var12 = var12.getSuperclass();
         if (var12 == null) {
            var12 = f(640370895797630L, 0L);
         }
      }
   }

   private static Method c(Class var0, String var1, Class var2, int var3, Class[] var4) {
      label33:
      for (Method var8 : var0.getDeclaredMethods()) {
         if (var8.getName().equals(var1) && var8.getReturnType() == var2) {
            Class[] var9 = var8.getParameterTypes();
            if (var9.length == var3) {
               for (int var10 = 0; var10 < var3; var10++) {
                  if (var9[var10] != var4[var10]) {
                     continue label33;
                  }
               }

               return var8;
            }
         }
      }

      return null;
   }

   private static Method d(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = c(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      }

      Class[] var6 = var0.getInterfaces();
      if (var6 != null) {
         for (int var7 = 0; var7 < var6.length; var7++) {
            var5 = d(var6[var7], var1, var2, var3, var4);
            if (var5 != null) {
               return var5;
            }
         }
      }

      return null;
   }

   private static Method h(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = g[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      int var11 = -1;
      int var12 = var9;

      do {
         var11++;
         var12++;
      } while ((var12 = var6.indexOf(8, var12)) > -1);

      int var13;
      Class[] var14 = new Class[var13 = var11 - 1];
      Class var15 = null;
      var12 = var9 + 1;

      for (int var16 = 0; var16 < var11; var16++) {
         int var17 = var6.indexOf(8, var12);
         var15 = f(Long.parseLong(var6.substring(var12, var17), 36), 0L);
         if (var16 < var13) {
            var14[var16] = var15;
         }

         var12 = var17 + 1;
      }

      Class var23 = var8;

      while (true) {
         Method var26 = c(var23, var10, var15, var13, var14);
         if (var26 != null) {
            f[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(640370895797630L, 0L);
            break;
         }
      }

      var23 = var8;

      while (true) {
         Class[] var27;
         if ((var27 = var23.getInterfaces()) != null) {
            for (int var18 = 0; var18 < var27.length; var18++) {
               Method var19 = d(var27[var18], var10, var15, var13, var14);
               if (var19 != null) {
                  f[var4] = new SimpleImmutableEntry<>(var19, var8);
                  return var19;
               }
            }
         }

         if (var23.getName().equals("java.lang.Object")) {
            StringBuffer var28 = new StringBuffer();
            var28.append("NoSuchMethodException in ").append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
            int var29 = 0;

            while (var29 < var13) {
               var28.append(var14[var29].getName());
               if (++var29 < var13) {
                  var28.append(", ");
               }
            }

            var28.append(')');
            throw new RuntimeException(var28.toString());
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(640370895797630L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'k' && var8 != 222 && var8 != 210 && var8 != 208) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 's') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 164) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'k') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 222) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 210) {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments(var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append(" : ")
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : " null "))
            .append(" : ")
            .append(var15.toString());
         throw new RuntimeException(var13.toString());
      }
   }

   private static Object b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = b(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/_S" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
