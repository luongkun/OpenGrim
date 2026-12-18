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

public class _R extends _A<MT> {
   public static final _R C;
   public static final long B;
   public static final long p;
   public static final long T;
   public static final long X;
   public static final long d;
   public static final long L;
   public static final long A;
   public static final long D;
   public static final long J;
   private static final long a = odd.fI(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[25];
   private static final String[] g = new String[25];

   private _R(long var1) {
      var1 = a ^ var1;
      super(
         new QR(
            a<"s">(22693, 2009293076656740715L ^ var1),
            List.of(
               new FC(a<"s">(11859, 8505171746263642010L ^ var1), new lR(b<"I">(-4457422916098247980L, var1), null, false)),
               new FC(a<"s">(1679, 4361766219966383946L ^ var1), new lR(b<"I">(-4457422916098247980L, var1), null, false)),
               new FC(a<"s">(19258, 1911684917578386167L ^ var1), new lR(b<"I">(-4457893820526600750L, var1), null, false)),
               new FC(a<"s">(3227, 1949004421456498001L ^ var1), new lR(b<"I">(-4456889218663447380L, var1), null, false)),
               new FC(a<"s">(24680, 5012892882126332332L ^ var1), new lR(b<"I">(-4457893820526600750L, var1), null, false)),
               new FC(a<"s">(11503, 6136394910745636131L ^ var1), new lR(b<"I">(-4457893820526600750L, var1), null, false)),
               new FC(a<"s">(9932, 2399950672060032775L ^ var1), new lR(b<"I">(-4456889218663447380L, var1), null, false)),
               new FC(a<"s">(4584, 2278028504706060320L ^ var1), new lR(b<"I">(-4457422916098247980L, var1), null, false)),
               new FC(a<"s">(289, 3256052956886368494L ^ var1), new lR(b<"I">(-4457422916098247980L, var1), null, false))
            ),
            List.of()
         ),
         MT.class
      );
   }

   @Override
   public List<_A<?>> y() {
      return List.of();
   }

   public boolean M(MT param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/_R.a J
      // 03: ldc2_w 130704020377900
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w 6573432003870040839
      // 0b: lload 3
      // 0c: invokedynamic ò (JJ)I bsm=a/_R.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 5
      // 13: iload 2
      // 14: iload 5
      // 16: ifeq 67
      // 19: tableswitch 102 0 8 61 81 102 102 102 102 102 88 95
      // 4c: ldc2_w 6574785491686930090
      // 4f: lload 3
      // 50: invokedynamic ò (Ljava/lang/Object;JJ)La/Pl; bsm=a/_R.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55: athrow
      // 56: aload 1
      // 57: invokevirtual a/MT.ri ()Z
      // 5a: goto 67
      // 5d: ldc2_w 6574785491686930090
      // 60: lload 3
      // 61: invokedynamic ò (Ljava/lang/Object;JJ)La/Pl; bsm=a/_R.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 66: athrow
      // 67: goto 94
      // 6a: aload 1
      // 6b: invokevirtual a/MT.r_ ()Z
      // 6e: goto 94
      // 71: aload 1
      // 72: invokevirtual a/MT.rQ ()Z
      // 75: goto 94
      // 78: aload 1
      // 79: invokevirtual a/MT.rF ()Z
      // 7c: goto 94
      // 7f: aload 0
      // 80: iload 2
      // 81: ldc2_w 6573406060686257097
      // 84: lload 3
      // 85: invokedynamic I (JJ)La/f9; bsm=a/_R.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8a: ldc2_w 6574878112359983157
      // 8d: lload 3
      // 8e: invokedynamic n (Ljava/lang/Object;ILjava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/_R.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 93: athrow
      // 94: ireturn
      // try (8 -> 12): 12 a/Pl
      // try (11 -> 18): 19 a/Pl
   }

   public int v(MT param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/_R.a J
      // 03: ldc2_w 22616833059586
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w 2382926690394591873
      // 0b: lload 3
      // 0c: invokedynamic ò (JJ)I bsm=a/_R.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 5
      // 13: iload 2
      // 14: iload 5
      // 16: ifne 53
      // 19: tableswitch 75 2 5 41 75 61 68
      // 38: ldc2_w 2382464538187156612
      // 3b: lload 3
      // 3c: invokedynamic ò (Ljava/lang/Object;JJ)La/Pl; bsm=a/_R.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41: athrow
      // 42: aload 1
      // 43: invokevirtual a/MT.Wd ()I
      // 46: goto 53
      // 49: ldc2_w 2382464538187156612
      // 4c: lload 3
      // 4d: invokedynamic ò (Ljava/lang/Object;JJ)La/Pl; bsm=a/_R.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 52: athrow
      // 53: goto 79
      // 56: aload 1
      // 57: invokevirtual a/MT.WS ()I
      // 5a: goto 79
      // 5d: aload 1
      // 5e: invokevirtual a/MT.Wk ()I
      // 61: goto 79
      // 64: aload 0
      // 65: iload 2
      // 66: ldc2_w 2382795608017583841
      // 69: lload 3
      // 6a: invokedynamic I (JJ)La/f9; bsm=a/_R.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6f: ldc2_w 2382626857646117403
      // 72: lload 3
      // 73: invokedynamic n (Ljava/lang/Object;ILjava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/_R.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 78: athrow
      // 79: ireturn
      // try (8 -> 12): 12 a/Pl
      // try (11 -> 18): 19 a/Pl
   }

   public float R(MT var1, int var2) {
      long var3 = a ^ 58835582899333L;
      throw b<"n">(this, var2, b<"I">(2204089862401421112L, var3), 2204489561428815260L, var3);
   }

   public CharSequence F(MT var1, int var2) {
      long var3 = a ^ 67588374886287L;

      try {
         switch (var2) {
            case 3:
               return var1.JX();
            case 6:
               return var1.JK();
            default:
               throw b<"n">(this, var2, b<"I">(-4783990499739010286L, var3), -4783417186484826474L, var3);
         }
      } catch (Pl var5) {
         throw b<"ò">(var5, -4783632909560721399L, var3);
      }
   }

   public Object q(MT var1, int var2) {
      long var3 = a ^ 74298791161813L;
      throw b<"n">(this, var2, b<"I">(2721669978989470602L, var3), 2722317682363619020L, var3);
   }

   static {
      long var20 = a ^ 22942431389432L;
      long var22 = var20 ^ 56413352027359L;
      b();
      Cipher var11;
      Cipher var10000 = var11 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)(var20 << var12 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var18 = new String[10];
      int var16 = 0;
      String var15 = "K!3\u0004oxú|PÜP8e\u0093\"e\u0010\u0083Èw\u0018Ê¤i\u0085MÒ\u009b.P8üÒ \u0081\u0017\u0004«ýºV5÷ú\u0083\u0081\\ªTû\u007fM°0v~,s\u009e¯úÇ\u00adïÀÚ\u0010¶~ð\r)X§t\u0017\"\u0006g\u0001ß\u008b\f\u0010þ\u0092#\u0094õ\u0010ÉÐ,\u009e·¸\u001f½}J\u0010\\¡ÿv°¦\u009f¦6\u0086àqo\u0004ë\u0007 Wxà©$\u0017öó\u0099ý\u0082\nÇY\u0011\u0088\u000f\u0014£\u0080+~vfìOúÐ-/2O\u0010×Ú#èÒn\u0080¹K3\u001dz\u0083P\u00adì";
      int var17 = "K!3\u0004oxú|PÜP8e\u0093\"e\u0010\u0083Èw\u0018Ê¤i\u0085MÒ\u009b.P8üÒ \u0081\u0017\u0004«ýºV5÷ú\u0083\u0081\\ªTû\u007fM°0v~,s\u009e¯úÇ\u00adïÀÚ\u0010¶~ð\r)X§t\u0017\"\u0006g\u0001ß\u008b\f\u0010þ\u0092#\u0094õ\u0010ÉÐ,\u009e·¸\u001f½}J\u0010\\¡ÿv°¦\u009f¦6\u0086àqo\u0004ë\u0007 Wxà©$\u0017öó\u0099ý\u0082\nÇY\u0011\u0088\u000f\u0014£\u0080+~vfìOúÐ-/2O\u0010×Ú#èÒn\u0080¹K3\u001dz\u0083P\u00adì"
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
                     long[] var0 = new long[9];
                     int var4 = 0;
                     String var5 = "Ýdó¢ø'\u0099L¼lO2fC2êîjf\u001b\u000fÔ¾{H\u0097&\u009a·\u0012ÃÓ\u008b3çÏ\u008f\u009epÈQ£\u0012f:\u00adhX'\u001aKOQ \u0095#";
                     int var6 = "Ýdó¢ø'\u0099L¼lO2fC2êîjf\u001b\u000fÔ¾{H\u0097&\u009a·\u0012ÃÓ\u008b3çÏ\u008f\u009epÈQ£\u0012f:\u00adhX'\u001aKOQ \u0095#"
                        .length();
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
                                    B = var0[1];
                                    D = var0[0];
                                    d = var0[5];
                                    X = var0[4];
                                    A = var0[3];
                                    p = var0[6];
                                    L = var0[2];
                                    J = var0[8];
                                    T = var0[7];
                                    C = new _R(var22);
                                    return;
                                 }
                                 break;
                              default:
                                 var30[var10001] = var47;
                                 if (var3 < var6) {
                                    continue label36;
                                 }

                                 var5 = "Å\u009eV\\à®Ñzk$\u0089\u0019\u0089,×r";
                                 var6 = "Å\u009eV\\à®Ñzk$\u0089\u0019\u0089,×r".length();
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

                  var15 = "\u0097!{å\u0089¼¶y°çJS~\u000fkX\u0010¢¹ý\u0003¸î\u001b\u008c\u0013\t0·ÎEIV";
                  var17 = "\u0097!{å\u0089¼¶y°çJS~\u000fkX\u0010¢¹ý\u0003¸î\u001b\u008c\u0013\t0·ÎEIV".length();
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 17387;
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
         throw new RuntimeException("a/_R", var11);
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
         throw new RuntimeException("a/_R" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 54;
         case 1 -> 0;
         case 2 -> 8;
         case 3 -> 1;
         case 4 -> 56;
         case 5 -> 6;
         case 6 -> 5;
         case 7 -> 61;
         case 8 -> 18;
         case 9 -> 7;
         case 10 -> 45;
         case 11 -> 10;
         case 12 -> 57;
         case 13 -> 62;
         case 14 -> 38;
         case 15 -> 28;
         case 16 -> 36;
         case 17 -> 9;
         case 18 -> 21;
         case 19 -> 24;
         case 20 -> 14;
         case 21 -> 60;
         case 22 -> 40;
         case 23 -> 15;
         case 24 -> 37;
         case 25 -> 27;
         case 26 -> 48;
         case 27 -> 52;
         case 28 -> 19;
         case 29 -> 20;
         case 30 -> 51;
         case 31 -> 53;
         case 32 -> 59;
         case 33 -> 17;
         case 34 -> 11;
         case 35 -> 2;
         case 36 -> 43;
         case 37 -> 46;
         case 38 -> 42;
         case 39 -> 25;
         case 40 -> 39;
         case 41 -> 12;
         case 42 -> 55;
         case 43 -> 30;
         case 44 -> 4;
         case 45 -> 49;
         case 46 -> 41;
         case 47 -> 33;
         case 48 -> 31;
         case 49 -> 34;
         case 50 -> 13;
         case 51 -> 50;
         case 52 -> 35;
         case 53 -> 63;
         case 54 -> 23;
         case 55 -> 58;
         case 56 -> 3;
         case 57 -> 47;
         case 58 -> 32;
         case 59 -> 22;
         case 60 -> 29;
         case 61 -> 26;
         case 62 -> 16;
         default -> 44;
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
      f[0] = "2P\u0006_";
      f[1] = "\u0005st\u007f";
      f[2] = "WEcx";
      f[3] = int.class;
      g[3] = "java/lang/Integer";
      f[4] = "\bl`E\u000b\u0003\u0003cq\nw\u001a\fy\u007fI@*\u001ansTQ\u0006\rc";
      f[5] = "AH\u001b1";
      f[6] = "\u0001\u0006?5";
      f[7] = "\u001cJl\t}&\u0017E}F\u001c(\u001cNy\u001c";
      f[8] = boolean.class;
      g[8] = "java/lang/Boolean";
      f[9] = "y7\u0012xA~r8\u00037,zr$7|\u001egv8\u0007|";
      f[10] = float.class;
      g[10] = "java/lang/Float";
      f[11] = "\u0003U\u0010V=$[\u0014\u00188\u001bD\u0003U\u0010V=$[\u0014\u0018";
      f[12] = "Y\u0001RpG.\u0001@Z\u001eENY\u0001RpG.\u0001@Z";
      f[13] = "\\\u0019W\u000e^[]J\u0017H9]e\u001cC\\\\N\u0003\u001c\u001d\u000fF#_NMW\u0001N\u0007HB\u00079\u0019\u000eDM\u000eTA\bK\u001d6";
      f[14] = "0\n]C@k1Y\u001d\u0005'V\t\u000fI\u0011B~o\u000f\u0017BX\u00133]G\u001a\u001f~k[HJ'.lS\\\u0001\\xsQV{";
      f[15] = "\u00058\u0014\u001c`&\u00068H\u001fYF9:EA8.TbCNh\u0016";
      f[16] = "\trS1L(\b!\u0013w+90rRmQ.A6Yu\u0017P\f4LsU!H?T5+";
      f[17] = "\u0001\u00172>f2\u0000Drx\u0001\u00108\u0012&ld'^\u0012x?~J\u0002@(g9'ZF'7\u0001u]\u001a)y{t\u0003E5\u0006";
      f[18] = "R [(7tSs\u001bnPBk%Oz5a\r%\u0011)/\fQwAqha\tqN!P2\t`]n7m\u000bc@\u0010";
      f[19] = "TCKW?\tU\u0010\u000b\u0011X\u0012mE[\u000e9I\u0000\u001d]\u0001iq\f\u0002@\u0001#\u0011TCHocN\u000f\u0000\r\u000e:\f\u0013\u00000";
      f[20] = "i\u0002\u001b\u001bWThQ[]0UP\u0007\u000fIUA6\u0007Q\u001aO,jU\u0001B\bA2S\u000e\u00120\u00119Q\u0010GQ\u0017;@\r#";
      f[21] = "\"]\fKE\u0004z\u001c\u0004%}d\"]\fKE\u0004z\u001c\u0004";
      f[22] = "\u001e:L\u0018!rF{Dv5\u0012\u001e:L\u0018!rF{D";
      f[23] = "\u00155,\u0019\nQ\u00165p\u001a3\u001d)7}DRYDo{K\u0002a";
      f[24] = "]\u00190H\t_\u0005X8&8?]\u00190H\t_\u0005X8";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, _R.class.getClassLoader());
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
            var12 = f(537337843038698L, 0L);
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
            var23 = f(537337843038698L, 0L);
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
            var23 = f(537337843038698L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 240 && var8 != 213 && var8 != 'I' && var8 != 239) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'n') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 242) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 240) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 213) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'I') {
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
         throw new RuntimeException("a/_R" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
