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

public class _L extends _A<Cuu> {
   public static final _L i;
   public static final long D;
   public static final long S;
   public static final long B;
   public static final long l;
   public static final long M;
   public static final long u;
   public static final long a;
   public static final long C;
   public static final long G;
   private static final long b = odd.WI(MethodHandles.lookup().lookupClass());
   private static final String[] c;
   private static final ConcurrentMap d;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[27];
   private static final String[] g = new String[27];

   private _L(long var1) {
      var1 = b ^ var1;
      super(
         new QR(
            a<"z">(937, 8840934646539683678L ^ var1),
            List.of(
               new FC(a<"z">(27795, 8680805710315350120L ^ var1), new lR(b<"å">(-4106651322253298790L, var1), null, false)),
               new FC(a<"z">(29969, 2952911889008357865L ^ var1), new lR(b<"å">(-4106102024279474473L, var1), null, false)),
               new FC(a<"z">(5669, 6326898008881500886L ^ var1), new lR(b<"å">(-4106480614257236488L, var1), null, false)),
               new FC(a<"z">(26598, 8389325025111237394L ^ var1), new lR(b<"å">(-4106651322253298790L, var1), null, false)),
               new FC(a<"z">(20140, 6753228346843351646L ^ var1), new lR(b<"å">(-4105075272968505113L, var1), a<"z">(16729, 3854433572137813423L ^ var1), true)),
               new FC(a<"z">(2801, 6596781827622637057L ^ var1), new lR(b<"å">(-4106480614257236488L, var1), null, false)),
               new FC(a<"z">(13596, 6717943572361621993L ^ var1), new lR(b<"å">(-4105075272968505113L, var1), a<"z">(16729, 3854433572137813423L ^ var1), true)),
               new FC(a<"z">(803, 8210601699206793170L ^ var1), new lR(b<"å">(-4106651322253298790L, var1), null, false)),
               new FC(a<"z">(23341, 1435693889127374807L ^ var1), new lR(b<"å">(-4106480614257236488L, var1), null, false))
            ),
            List.of()
         ),
         Cuu.class
      );
   }

   @Override
   public List<_A<?>> y() {
      long var1 = b ^ 54875965264152L;
      return List.of(b<"å">(-3013690744230667581L, var1));
   }

   public boolean m(Cuu param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/_L.b J
      // 03: ldc2_w 105360297522905
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w 3597126800880227937
      // 0b: lload 3
      // 0c: invokedynamic á (JJ)Z bsm=a/_L.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 5
      // 13: iload 2
      // 14: iload 5
      // 16: ifne 57
      // 19: lookupswitch 79 3 2 45 5 65 8 72
      // 3c: ldc2_w 3597227885591587158
      // 3f: lload 3
      // 40: invokedynamic á (Ljava/lang/Object;JJ)La/Pl; bsm=a/_L.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45: athrow
      // 46: aload 1
      // 47: invokevirtual a/Cuu.ZS ()Z
      // 4a: goto 57
      // 4d: ldc2_w 3597227885591587158
      // 50: lload 3
      // 51: invokedynamic á (Ljava/lang/Object;JJ)La/Pl; bsm=a/_L.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 56: athrow
      // 57: goto 7d
      // 5a: aload 1
      // 5b: invokevirtual a/Cuu.ZL ()Z
      // 5e: goto 7d
      // 61: aload 1
      // 62: invokevirtual a/Cuu.ZR ()Z
      // 65: goto 7d
      // 68: aload 0
      // 69: iload 2
      // 6a: ldc2_w 3597487720571638550
      // 6d: lload 3
      // 6e: invokedynamic å (JJ)La/f9; bsm=a/_L.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 73: ldc2_w 3596880871791891173
      // 76: lload 3
      // 77: invokedynamic ý (Ljava/lang/Object;ILjava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/_L.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7c: athrow
      // 7d: ireturn
      // try (8 -> 12): 12 a/Pl
      // try (11 -> 18): 19 a/Pl
   }

   public int C(Cuu param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/_L.b J
      // 03: ldc2_w 125766282434761
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w -6918510175341998554
      // 0b: lload 3
      // 0c: invokedynamic á (JJ)Z bsm=a/_L.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 5
      // 13: iload 2
      // 14: iload 5
      // 16: ifeq 47
      // 19: lookupswitch 49 1 1 29
      // 2c: ldc2_w -6918718686918523066
      // 2f: lload 3
      // 30: invokedynamic á (Ljava/lang/Object;JJ)La/Pl; bsm=a/_L.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: athrow
      // 36: aload 1
      // 37: invokevirtual a/Cuu.m9 ()I
      // 3a: goto 47
      // 3d: ldc2_w -6918718686918523066
      // 40: lload 3
      // 41: invokedynamic á (Ljava/lang/Object;JJ)La/Pl; bsm=a/_L.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46: athrow
      // 47: goto 5f
      // 4a: aload 0
      // 4b: iload 2
      // 4c: ldc2_w -6919185025155373527
      // 4f: lload 3
      // 50: invokedynamic å (JJ)La/f9; bsm=a/_L.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55: ldc2_w -6919044525591610123
      // 58: lload 3
      // 59: invokedynamic ý (Ljava/lang/Object;ILjava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/_L.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e: athrow
      // 5f: ireturn
      // try (8 -> 12): 12 a/Pl
      // try (11 -> 18): 19 a/Pl
   }

   public float R(Cuu var1, int var2) {
      long var3 = b ^ 34325043997580L;
      throw b<"ý">(this, var2, b<"å">(-5999069002690604441L, var3), -5998811211605798992L, var3);
   }

   public CharSequence n(Cuu var1, int var2) {
      long var3 = b ^ 5885889624785L;

      try {
         switch (var2) {
            case 0:
               return var1.U2();
            case 3:
               return var1.U7();
            case 7:
               return var1.UI();
            default:
               throw b<"ý">(this, var2, b<"å">(9071486939329759612L, var3), 9071070512126025453L, var3);
         }
      } catch (Pl var5) {
         throw b<"á">(var5, 9071288939428947294L, var3);
      }
   }

   public Object a(Cuu var1, int var2) {
      long var3 = b ^ 133391995448063L;

      try {
         switch (var2) {
            case 4:
               return var1.WW();
            case 6:
               return var1.W_();
            default:
               throw b<"ý">(this, var2, b<"å">(7912807974186865199L, var3), 7911864234141011651L, var3);
         }
      } catch (Pl var5) {
         throw b<"á">(var5, 7912205732262098288L, var3);
      }
   }

   static {
      long var20 = b ^ 136057964968077L;
      long var22 = var20 ^ 49209670926220L;
      b();
      Cipher var11;
      Cipher var10000 = var11 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)(var20 << var12 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var18 = new String[11];
      int var16 = 0;
      String var15 = "Ò\u0082\u008eìRz\u0081ö15K\u0004\u0004£\u0094Î\u0010\u0096Uâ\u008e¡\u0001£(tÐòÌ\f\u0004¿i\u0010¥\u008eõ³Y´!@¢\u008b?s¬þ*½\u0010¨o>y*o\u0097ÙÂéF\u0094¹Dml\u0010ýÎüJ«¯9¯Z\u0087IÃ¨n\u0094x\u0010\u0095nßÀº²=(\u0007\u0014\u0092}u¯ÂC\u0010!³§{f\u0091©\u0005Ä«\u001c\u0094\u008f\u0085F\u0013\u0010º·\rfF\u009eÚÎe'¬Â\u000eÈ6\f\u0010_\u0000\u0013#@:\u00adä\u0093úú7\b¡×/";
      int var17 = "Ò\u0082\u008eìRz\u0081ö15K\u0004\u0004£\u0094Î\u0010\u0096Uâ\u008e¡\u0001£(tÐòÌ\f\u0004¿i\u0010¥\u008eõ³Y´!@¢\u008b?s¬þ*½\u0010¨o>y*o\u0097ÙÂéF\u0094¹Dml\u0010ýÎüJ«¯9¯Z\u0087IÃ¨n\u0094x\u0010\u0095nßÀº²=(\u0007\u0014\u0092}u¯ÂC\u0010!³§{f\u0091©\u0005Ä«\u001c\u0094\u008f\u0085F\u0013\u0010º·\rfF\u009eÚÎe'¬Â\u000eÈ6\f\u0010_\u0000\u0013#@:\u00adä\u0093úú7\b¡×/"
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
                     long[] var0 = new long[9];
                     int var4 = 0;
                     String var5 = "¬O\u009b))p_lù4t\u0015dï'¶»ê\u0098\u0095\tå\u000eúÕØxé\u000e\u000bí'%ØÇ\u009fW=MI\nz`Õ\"bá6\u0090è\tg\u008båÎÕ";
                     int var6 = "¬O\u009b))p_lù4t\u0015dï'¶»ê\u0098\u0095\tå\u000eúÕØxé\u000e\u000bí'%ØÇ\u009fW=MI\nz`Õ\"bá6\u0090è\tg\u008båÎÕ".length();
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
                                    B = var0[6];
                                    l = var0[0];
                                    M = var0[2];
                                    C = var0[5];
                                    u = var0[1];
                                    G = var0[3];
                                    a = var0[4];
                                    S = var0[8];
                                    D = var0[7];
                                    i = new _L(var22);
                                    return;
                                 }
                                 break;
                              default:
                                 var30[var10001] = var47;
                                 if (var3 < var6) {
                                    continue label36;
                                 }

                                 var5 = "ú§ò\u000bÚNE`\u0012ó\u009e{\u0010áa3";
                                 var6 = "ú§ò\u000bÚNE`\u0012ó\u009e{\u0010áa3".length();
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

                  var15 = "³\t\bú¶B»\u0014\u008eòm\u009eiõ\u00928\u0010TÅ½ÛK\u0085Òõ¤ª(\fè\u009bó¾";
                  var17 = "³\t\bú¶B»\u0014\u008eòm\u009eiõ\u00928\u0010TÅ½ÛK\u0085Òõ¤ª(\fè\u009bó¾".length();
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 17395;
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
         throw new RuntimeException("a/_L", var11);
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
         throw new RuntimeException("a/_L" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 52;
         case 1 -> 42;
         case 2 -> 11;
         case 3 -> 17;
         case 4 -> 20;
         case 5 -> 15;
         case 6 -> 56;
         case 7 -> 54;
         case 8 -> 53;
         case 9 -> 23;
         case 10 -> 58;
         case 11 -> 57;
         case 12 -> 24;
         case 13 -> 60;
         case 14 -> 14;
         case 15 -> 4;
         case 16 -> 51;
         case 17 -> 13;
         case 18 -> 2;
         case 19 -> 21;
         case 20 -> 59;
         case 21 -> 26;
         case 22 -> 41;
         case 23 -> 16;
         case 24 -> 19;
         case 25 -> 6;
         case 26 -> 10;
         case 27 -> 47;
         case 28 -> 63;
         case 29 -> 31;
         case 30 -> 39;
         case 31 -> 9;
         case 32 -> 49;
         case 33 -> 36;
         case 34 -> 30;
         case 35 -> 34;
         case 36 -> 25;
         case 37 -> 38;
         case 38 -> 43;
         case 39 -> 46;
         case 40 -> 28;
         case 41 -> 45;
         case 42 -> 0;
         case 43 -> 29;
         case 44 -> 35;
         case 45 -> 40;
         case 46 -> 8;
         case 47 -> 5;
         case 48 -> 62;
         case 49 -> 3;
         case 50 -> 12;
         case 51 -> 50;
         case 52 -> 37;
         case 53 -> 1;
         case 54 -> 61;
         case 55 -> 44;
         case 56 -> 22;
         case 57 -> 55;
         case 58 -> 18;
         case 59 -> 7;
         case 60 -> 32;
         case 61 -> 33;
         case 62 -> 48;
         default -> 27;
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
      f[0] = "P%8\u0001";
      f[1] = "1\u0006\u0007*";
      f[2] = int.class;
      g[2] = "java/lang/Integer";
      f[3] = "\u0011r\fmLM\u001a}\u001d\"0T\u0015g\u0013a\u0007d\u0003p\u001f|\u0016H\u0014}";
      f[4] = "?\t\u0000z";
      f[5] = "l!X\u0018";
      f[6] = boolean.class;
      g[6] = "java/lang/Boolean";
      f[7] = "/2[:\u001a";
      f[8] = float.class;
      g[8] = "java/lang/Float";
      f[9] = "4@c_";
      f[10] = "n1\u0017\u0003I[e>\u0006L$_e\"2\u0007\u0016Ba>\u0002\u0007";
      f[11] = "K\u0016d*<\u0014@\u0019ue]\u001aK\u0012q?";
      f[12] = "QM\u0015B\u000bZ\u0016_Q@m[o\r\u0017A\u0012W\u0004J\u0005\u0005\u0010";
      f[13] = "!4\u007fU>vjme-\n\u0019!4\u007fU>vjme";
      f[14] = "\u0001L3@B0J\u0015)8R_\u0001L3@B0J\u0015)";
      f[15] = "ZSU\u0005\u0018K]\b\\\u000e{}a\f\u0003\u0006\u0017JYLPMB!";
      f[16] = "5\u001bg\u00056wp_<\u0016\nP\f\u0019c^tu=I=\u001f`\u001b5UeP4'v\u001e{R\n\"}@>Q6a6^<o";
      f[17] = "p}`W\u0002m59;D>dI\u007fd\f@ox/:MT\u0001p3b\u0002\u0000=3x|\u0000>='8jV\u0006}ts?=";
      f[18] = "\u0019\u001e\u0012l\u0018P\\ZI\u007f$U \u001aNvY\u0005\u001a@\u0016b\u001d<\u001b\u001b\u0004{\u001d\u0006AC\u0010?$";
      f[19] = "U|fgy3R'ol\u001a3n#0dv2Vcc/#Y";
      f[20] = ";u]I\b.p,G1\u000eA;u]I\b.p,G";
      f[21] = "sfPM\f78?J5&XsfPM\f78?J";
      f[22] = "m1G\nG (u\u001c\u0019{\u0016T3CQ\u0005\"ec\u001d\u0010\u0011Lm\u007fE_Ep.4[]{q&eH\u000fK5o7\u0010`";
      f[23] = "\u0010URM;7U\u0011\t^\u00078)SEC8e\u0015\u0010\u000e]:[\u0019\tN_n4RPT'=\"I\t_\u0017h9HV4";
      f[24] = "9\u001bx\u0007\u0001\u0019|_#\u0014=\u001c\u0000\u0019|\\C\u001b1I\"\u001dWu9UzR\u0003Iz\u001edP=Jq\u0014p\u0006\r\u0011lIem";
      f[25] = "^)~>J\t\u001bm%-v\u0003g+ze\b\u000bV{$$\u001ce^g|kHY\u001d,bivZXzxk\u000e\n\u0005/uT";
      f[26] = "]D\"\u001b/R\u0016\u001d8c\f=]D\"\u001b/R\u0016\u001d8";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, _L.class.getClassLoader());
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
            var12 = f(807497738608420L, 0L);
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
            var23 = f(807497738608420L, 0L);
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
            var23 = f(807497738608420L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 186 && var8 != 'b' && var8 != 229 && var8 != 'P') {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 253) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 225) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 186) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'b') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 229) {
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
         throw new RuntimeException("a/_L" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
