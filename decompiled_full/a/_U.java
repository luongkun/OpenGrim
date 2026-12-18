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

public class _U extends _A<CJY> {
   public static final _U z;
   public static final long f;
   public static final long t;
   public static final long T;
   public static final long d;
   public static final long l;
   public static final long F;
   public static final long q;
   private static final long a = odd.DG(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map e = new HashMap(13);
   private static final Object[] g = new Object[7];
   private static final String[] h = new String[7];

   private _U(int var1, byte var2, int var3) {
      long var4 = ((long)var1 << 32 | (long)var2 << 56 >>> 32 | (long)var3 << 40 >>> 40) ^ a;
      super(
         new QR(
            a<"p">(12839, 3384149383271597182L ^ var4),
            List.of(
               new FC(a<"p">(28583, 6475219658838645232L ^ var4), new lR(f9.g, null, false)),
               new FC(a<"p">(10043, 2933551185241002340L ^ var4), new lR(f9.K, null, false)),
               new FC(a<"p">(25800, 2157922541796266643L ^ var4), new lR(f9.q, null, false)),
               new FC(a<"p">(14341, 8754646684259896925L ^ var4), new lR(f9.K, null, false)),
               new FC(a<"p">(23947, 3814273502940572625L ^ var4), new lR(f9.B, a<"p">(21977, 926984054484116357L ^ var4), false)),
               new FC(a<"p">(23949, 2823379333924006864L ^ var4), new lR(f9.K, null, false)),
               new FC(a<"p">(3004, 1765652347999026658L ^ var4), new lR(f9.g, null, false))
            ),
            List.of()
         ),
         CJY.class
      );
   }

   @Override
   public List<_A<?>> y() {
      return List.of(SD.p);
   }

   public boolean q(CJY param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/_U.a J
      // 03: ldc2_w 48286090092082
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w 1651737992264032580
      // 0b: lload 3
      // 0c: invokedynamic e (JJ)[Ljava/lang/String; bsm=a/_U.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 5
      // 13: iload 2
      // 14: aload 5
      // 16: ifnonnull 47
      // 19: lookupswitch 49 1 2 29
      // 2c: ldc2_w 1651916621127387236
      // 2f: lload 3
      // 30: invokedynamic e (Ljava/lang/Object;JJ)La/Pl; bsm=a/_U.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: athrow
      // 36: aload 1
      // 37: invokevirtual a/CJY.it ()Z
      // 3a: goto 47
      // 3d: ldc2_w 1651916621127387236
      // 40: lload 3
      // 41: invokedynamic e (Ljava/lang/Object;JJ)La/Pl; bsm=a/_U.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46: athrow
      // 47: goto 53
      // 4a: aload 0
      // 4b: iload 2
      // 4c: getstatic a/f9.q La/f9;
      // 4f: invokevirtual a/_U.k (ILa/f9;)Ljava/lang/RuntimeException;
      // 52: athrow
      // 53: ireturn
      // try (8 -> 12): 12 a/Pl
      // try (11 -> 18): 19 a/Pl
   }

   public int S(CJY param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/_U.a J
      // 03: ldc2_w 121325167432435
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w -7337099084167860859
      // 0b: lload 3
      // 0c: invokedynamic e (JJ)[Ljava/lang/String; bsm=a/_U.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 5
      // 13: iload 2
      // 14: aload 5
      // 16: ifnonnull 57
      // 19: tableswitch 79 1 5 45 79 65 79 72
      // 3c: ldc2_w -7337053356891700059
      // 3f: lload 3
      // 40: invokedynamic e (Ljava/lang/Object;JJ)La/Pl; bsm=a/_U.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45: athrow
      // 46: aload 1
      // 47: invokevirtual a/CJY.Ao ()I
      // 4a: goto 57
      // 4d: ldc2_w -7337053356891700059
      // 50: lload 3
      // 51: invokedynamic e (Ljava/lang/Object;JJ)La/Pl; bsm=a/_U.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 56: athrow
      // 57: goto 71
      // 5a: aload 1
      // 5b: invokevirtual a/CJY.AR ()I
      // 5e: goto 71
      // 61: aload 1
      // 62: invokevirtual a/CJY.Ax ()I
      // 65: goto 71
      // 68: aload 0
      // 69: iload 2
      // 6a: getstatic a/f9.K La/f9;
      // 6d: invokevirtual a/_U.k (ILa/f9;)Ljava/lang/RuntimeException;
      // 70: athrow
      // 71: ireturn
      // try (8 -> 12): 12 a/Pl
      // try (11 -> 18): 19 a/Pl
   }

   public float F(CJY var1, int var2) {
      try {
         switch (var2) {
            case 0:
               return var1.Wi();
            case 6:
               return var1.Wt();
            default:
               throw this.k(var2, f9.g);
         }
      } catch (Pl var3) {
         throw a(var3);
      }
   }

   public CharSequence a(CJY var1, int var2) {
      throw this.k(var2, f9.U);
   }

   public Object F(CJY var1, int var2) {
      try {
         switch (var2) {
            case 4:
               return var1.RH();
         }
      } catch (Pl var3) {
         throw a(var3);
      }

      throw this.k(var2, f9.B);
   }

   static {
      long var20 = a ^ 52488802535162L;
      long var10001 = var20 ^ 79964455056063L;
      int var22 = (int)((var20 ^ 79964455056063L) >>> 32);
      int var23 = (int)((var20 ^ 79964455056063L) << 32 >>> 56);
      int var24 = (int)(var10001 << 40 >>> 40);
      b();
      Cipher var11;
      Cipher var10000 = var11 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)(var20 << var12 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var18 = new String[9];
      int var16 = 0;
      String var15 = ".<\fÛ°!ô\u007fÑ«y_H`l<\u0018e\u0088([\u008b(Â\\É4\u0086k9Ë%è\u0089Æ¼Â\u0019Óè\u0089\u0010ÒÈH(!\n#1¶r\u0003pGü\u0080¦ \u009a\u0015Sà'l\u0007\u0099\u0006ÿ3|\u0082Ý°)z.?\u008e\u009d,i\u0081ZM\u0006©Õ\u008fGE\u0010ÏØ7\u0095«û3Gð¶6\u0087\u0014\u0085¶,\u0010É¬ZEþÖ\u0010H&Yns¾¢ª\u000e b*¹[ü¥´òû\u0091ö\u0091È\u0004dcÝ\u0010~\u00ad\u0093g¹\u008f\u0087\u0010Ì\u0089\u0005ôQ\u00ad";
      int var17 = ".<\fÛ°!ô\u007fÑ«y_H`l<\u0018e\u0088([\u008b(Â\\É4\u0086k9Ë%è\u0089Æ¼Â\u0019Óè\u0089\u0010ÒÈH(!\n#1¶r\u0003pGü\u0080¦ \u009a\u0015Sà'l\u0007\u0099\u0006ÿ3|\u0082Ý°)z.?\u008e\u009d,i\u0081ZM\u0006©Õ\u008fGE\u0010ÏØ7\u0095«û3Gð¶6\u0087\u0014\u0085¶,\u0010É¬ZEþÖ\u0010H&Yns¾¢ª\u000e b*¹[ü¥´òû\u0091ö\u0091È\u0004dcÝ\u0010~\u00ad\u0093g¹\u008f\u0087\u0010Ì\u0089\u0005ôQ\u00ad"
         .length();
      char var14 = 16;
      int var27 = -1;

      label54:
      while (true) {
         String var28 = var15.substring(++var27, var27 + var14);
         byte var32 = -1;

         while (true) {
            byte[] var19 = var11.doFinal(var28.getBytes("ISO-8859-1"));
            String var40 = a(var19).intern();
            switch (var32) {
               case 0:
                  var18[var16++] = var40;
                  if ((var27 += var14) >= var17) {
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
                     long[] var0 = new long[7];
                     int var4 = 0;
                     String var5 = "ÿ3Ò\u00170²kO\u00ad&ÀÇÈ\u0096Äë\u0081\u00917u,bÀ÷;\u0081\u009f\u000bà§ÆF\"\u001d%\u0002\f|\u0094L";
                     int var6 = "ÿ3Ò\u00170²kO\u00ad&ÀÇÈ\u0096Äë\u0081\u00917u,bÀ÷;\u0081\u009f\u000bà§ÆF\"\u001d%\u0002\f|\u0094L".length();
                     byte var3 = 0;

                     label36:
                     while (true) {
                        byte var36 = var3;
                        var3 += 8;
                        byte[] var7 = var5.substring(var36, var3).getBytes("ISO-8859-1");
                        long[] var31 = var0;
                        int var37 = var4++;
                        long var44 = (var7[0] & 255L) << 56
                           | (var7[1] & 255L) << 48
                           | (var7[2] & 255L) << 40
                           | (var7[3] & 255L) << 32
                           | (var7[4] & 255L) << 24
                           | (var7[5] & 255L) << 16
                           | (var7[6] & 255L) << 8
                           | var7[7] & 255L;
                        byte var47 = -1;

                        while (true) {
                           long var8 = var44;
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
                           long var49 = (var10[0] & 255L) << 56
                              | (var10[1] & 255L) << 48
                              | (var10[2] & 255L) << 40
                              | (var10[3] & 255L) << 32
                              | (var10[4] & 255L) << 24
                              | (var10[5] & 255L) << 16
                              | (var10[6] & 255L) << 8
                              | var10[7] & 255L;
                           switch (var47) {
                              case 0:
                                 var31[var37] = var49;
                                 if (var3 >= var6) {
                                    t = var0[4];
                                    T = var0[5];
                                    f = var0[6];
                                    d = var0[0];
                                    l = var0[1];
                                    F = var0[2];
                                    q = var0[3];
                                    z = new _U(var22, (byte)var23, var24);
                                    return;
                                 }
                                 break;
                              default:
                                 var31[var37] = var49;
                                 if (var3 < var6) {
                                    continue label36;
                                 }

                                 var5 = "\u008f\u0015\u0085.³ß\u0012\u009bÕ\u008dF ODÞÖ";
                                 var6 = "\u008f\u0015\u0085.³ß\u0012\u009bÕ\u008dF ODÞÖ".length();
                                 var3 = 0;
                           }

                           byte var38 = var3;
                           var3 += 8;
                           var7 = var5.substring(var38, var3).getBytes("ISO-8859-1");
                           var31 = var0;
                           var37 = var4++;
                           var44 = (var7[0] & 255L) << 56
                              | (var7[1] & 255L) << 48
                              | (var7[2] & 255L) << 40
                              | (var7[3] & 255L) << 32
                              | (var7[4] & 255L) << 24
                              | (var7[5] & 255L) << 16
                              | (var7[6] & 255L) << 8
                              | var7[7] & 255L;
                           var47 = 0;
                        }
                     }
                  }

                  var14 = var15.charAt(var27);
                  break;
               default:
                  var18[var16++] = var40;
                  if ((var27 += var14) < var17) {
                     var14 = var15.charAt(var27);
                     continue label54;
                  }

                  var15 = "\u0003é\u0010ÑH\u0013tõ\u0017^g~3b\u0003\u0083\u0010¢\u0093\u0087cé¿÷Ñ?Î\u001dü\u0083U&b";
                  var17 = "\u0003é\u0010ÑH\u0013tõ\u0017^g~3b\u0003\u0083\u0010¢\u0093\u0087cé¿÷Ñ?Î\u001dü\u0083U&b".length();
                  var14 = 16;
                  var27 = -1;
            }

            var28 = var15.substring(++var27, var27 + var14);
            var32 = 0;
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 16922;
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
         throw new RuntimeException("a/_U", var11);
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
         throw new RuntimeException("a/_U" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (h[var4] != null) {
         return var4;
      }

      Object var5 = g[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 61;
         case 1 -> 58;
         case 2 -> 59;
         case 3 -> 0;
         case 4 -> 60;
         case 5 -> 40;
         case 6 -> 53;
         case 7 -> 35;
         case 8 -> 20;
         case 9 -> 39;
         case 10 -> 17;
         case 11 -> 62;
         case 12 -> 4;
         case 13 -> 52;
         case 14 -> 49;
         case 15 -> 29;
         case 16 -> 6;
         case 17 -> 44;
         case 18 -> 28;
         case 19 -> 33;
         case 20 -> 32;
         case 21 -> 54;
         case 22 -> 63;
         case 23 -> 9;
         case 24 -> 38;
         case 25 -> 8;
         case 26 -> 30;
         case 27 -> 7;
         case 28 -> 22;
         case 29 -> 43;
         case 30 -> 10;
         case 31 -> 16;
         case 32 -> 41;
         case 33 -> 42;
         case 34 -> 26;
         case 35 -> 46;
         case 36 -> 15;
         case 37 -> 1;
         case 38 -> 47;
         case 39 -> 37;
         case 40 -> 11;
         case 41 -> 2;
         case 42 -> 36;
         case 43 -> 3;
         case 44 -> 19;
         case 45 -> 34;
         case 46 -> 56;
         case 47 -> 55;
         case 48 -> 57;
         case 49 -> 23;
         case 50 -> 12;
         case 51 -> 48;
         case 52 -> 13;
         case 53 -> 24;
         case 54 -> 50;
         case 55 -> 45;
         case 56 -> 21;
         case 57 -> 14;
         case 58 -> 5;
         case 59 -> 51;
         case 60 -> 18;
         case 61 -> 27;
         case 62 -> 31;
         default -> 25;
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

      h[var4] = new String(var13);
      return var4;
   }

   private static void b() {
      g[0] = "\b]@x";
      g[1] = "k\u0017\u000e\u0001WT\u001e7\u0005\u000eF\u001bc/\u0016\tOR\u000b";
      g[2] = "70TP";
      g[3] = "\u001f|Y:";
      g[4] = "\u001e\u000f?\u00124\u0006\u0015\u0000.]U\b\u001e\u000b*\u0007";
      g[5] = "s\u0011H (p:HI_'\u0000z\u0019\u0014={l%\u0019\u0014dF";
      g[6] = "%!.{Y\u000e\"2+&:\u001f\u001ca*rG\u0012c8rgGv&=!b^\t\u007fe4b:";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = g[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(h[var4], false, _U.class.getClassLoader());
            g[var4] = var5;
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
      Object var5 = g[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = h[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = c(var12, var10, var11);
         if (var13 != null) {
            g[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
               if (var13 != null) {
                  g[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = f(291896992443045L, 0L);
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
      Object var5 = g[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = h[var4];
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
            g[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(291896992443045L, 0L);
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
                  g[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = f(291896992443045L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 241 && var8 != 237 && var8 != 'M' && var8 != 170) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)g[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'g') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'e') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)g[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 241) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 237) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'M') {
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
         throw new RuntimeException("a/_U" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
