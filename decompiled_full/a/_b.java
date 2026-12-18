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

public class _b extends _A<Sn> {
   public static final _b b;
   public static final long a;
   public static final long S;
   public static final long M;
   public static final long h;
   public static final long f;
   private static final long c = odd.II(MethodHandles.lookup().lookupClass());
   private static final String[] d;
   private static final ConcurrentMap e;
   private static final Map g = new HashMap(13);
   private static final Object[] i = new Object[24];
   private static final String[] j = new String[24];

   private _b(long var1) {
      var1 = c ^ var1;
      super(
         new QR(
            a<"w">(13583, 1793396998801148967L ^ var1),
            List.of(
               new FC(a<"w">(19580, 3501595687587165520L ^ var1), new lR(b<"t">(-356188569236900768L, var1), null, false)),
               new FC(a<"w">(11708, 4190444227086505105L ^ var1), new lR(b<"t">(-356188569236900768L, var1), null, false)),
               new FC(a<"w">(17808, 1679328582287965369L ^ var1), new lR(b<"t">(-356188569236900768L, var1), null, false)),
               new FC(a<"w">(14404, 4690067857647714666L ^ var1), new lR(b<"t">(-357681506421497369L, var1), null, false)),
               new FC(a<"w">(26631, 8454220543122182440L ^ var1), new lR(b<"t">(-356188569236900768L, var1), null, false))
            ),
            List.of()
         ),
         Sn.class
      );
   }

   @Override
   public List<_A<?>> y() {
      return List.of();
   }

   public boolean E(Sn param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/_b.c J
      // 03: ldc2_w 134160345686832
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w -7350748993094402070
      // 0b: lload 3
      // 0c: invokedynamic î (JJ)[I bsm=a/_b.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 5
      // 13: iload 2
      // 14: aload 5
      // 16: ifnull 4b
      // 19: lookupswitch 53 1 3 29
      // 2c: ldc2_w -7350896592017977320
      // 2f: lload 3
      // 30: invokedynamic î (Ljava/lang/Object;JJ)La/Pl; bsm=a/_b.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: athrow
      // 36: aload 1
      // 37: bipush 0
      // 38: anewarray 108
      // 3b: invokevirtual a/Sn.r ([Ljava/lang/Object;)Z
      // 3e: goto 4b
      // 41: ldc2_w -7350896592017977320
      // 44: lload 3
      // 45: invokedynamic î (Ljava/lang/Object;JJ)La/Pl; bsm=a/_b.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a: athrow
      // 4b: goto 63
      // 4e: aload 0
      // 4f: iload 2
      // 50: ldc2_w -7350936599902207214
      // 53: lload 3
      // 54: invokedynamic t (JJ)La/f9; bsm=a/_b.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 59: ldc2_w -7350827587676677657
      // 5c: lload 3
      // 5d: invokedynamic $ (Ljava/lang/Object;ILjava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/_b.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 62: athrow
      // 63: ireturn
      // try (8 -> 12): 12 a/Pl
      // try (11 -> 20): 21 a/Pl
   }

   public int p(Sn param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/_b.c J
      // 03: ldc2_w 25280629249049
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w -1236932687862806333
      // 0b: lload 3
      // 0c: invokedynamic î (JJ)[I bsm=a/_b.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 5
      // 13: iload 2
      // 14: aload 5
      // 16: ifnull 5b
      // 19: tableswitch 102 0 4 45 69 80 102 91
      // 3c: ldc2_w -1237026972787153103
      // 3f: lload 3
      // 40: invokedynamic î (Ljava/lang/Object;JJ)La/Pl; bsm=a/_b.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45: athrow
      // 46: aload 1
      // 47: bipush 0
      // 48: anewarray 108
      // 4b: invokevirtual a/Sn.L ([Ljava/lang/Object;)I
      // 4e: goto 5b
      // 51: ldc2_w -1237026972787153103
      // 54: lload 3
      // 55: invokedynamic î (Ljava/lang/Object;JJ)La/Pl; bsm=a/_b.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a: athrow
      // 5b: goto 94
      // 5e: aload 1
      // 5f: bipush 0
      // 60: anewarray 108
      // 63: invokevirtual a/Sn.M ([Ljava/lang/Object;)I
      // 66: goto 94
      // 69: aload 1
      // 6a: bipush 0
      // 6b: anewarray 108
      // 6e: invokevirtual a/Sn.h ([Ljava/lang/Object;)I
      // 71: goto 94
      // 74: aload 1
      // 75: bipush 0
      // 76: anewarray 108
      // 79: invokevirtual a/Sn.G ([Ljava/lang/Object;)I
      // 7c: goto 94
      // 7f: aload 0
      // 80: iload 2
      // 81: ldc2_w -1237781726950170180
      // 84: lload 3
      // 85: invokedynamic t (JJ)La/f9; bsm=a/_b.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8a: ldc2_w -1236816733320139058
      // 8d: lload 3
      // 8e: invokedynamic $ (Ljava/lang/Object;ILjava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/_b.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 93: athrow
      // 94: ireturn
      // try (8 -> 12): 12 a/Pl
      // try (11 -> 20): 21 a/Pl
   }

   public float K(Sn var1, int var2) {
      long var3 = c ^ 76688426808203L;
      throw b<"$">(this, var2, b<"t">(-3944825208635829520L, var3), -3943003751586166436L, var3);
   }

   public CharSequence q(Sn var1, int var2) {
      long var3 = c ^ 40065004739332L;
      throw b<"$">(this, var2, b<"t">(-2177046473214987116L, var3), -2177275784736235053L, var3);
   }

   public Object b(Sn var1, int var2) {
      long var3 = c ^ 101327709592391L;
      throw b<"$">(this, var2, b<"t">(2417720194358864103L, var3), 2417231705313010064L, var3);
   }

   static {
      long var20 = c ^ 65678705571390L;
      long var22 = var20 ^ 119602234379572L;
      b();
      Cipher var11;
      Cipher var10000 = var11 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)(var20 << var12 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var18 = new String[6];
      int var16 = 0;
      String var15 = "#} ¿f\u0004pf#^tU°ß'3\u0010\u0088 \u0001§:Ç.ùh-\u0092\u001aì2Eß\u0018\u0001;\bÂí²Ô$\u008fánlAEÀp\\\u0098TöÄ\b\u008aö\u0010\u001f2\u0095.n+L#íÃ8ÿF·ì=";
      int var17 = "#} ¿f\u0004pf#^tU°ß'3\u0010\u0088 \u0001§:Ç.ùh-\u0092\u001aì2Eß\u0018\u0001;\bÂí²Ô$\u008fánlAEÀp\\\u0098TöÄ\b\u008aö\u0010\u001f2\u0095.n+L#íÃ8ÿF·ì="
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
                     d = var18;
                     e = new ConcurrentHashMap();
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
                     String var5 = "+1ÎÅ7º2ð$C\u007fÇCS\u0080\u0001x#W¹\u0084÷ü\u0085";
                     int var6 = "+1ÎÅ7º2ð$C\u007fÇCS\u0080\u0001x#W¹\u0084÷ü\u0085".length();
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
                                    a = var0[1];
                                    h = var0[4];
                                    f = var0[0];
                                    M = var0[2];
                                    S = var0[3];
                                    b = new _b(var22);
                                    return;
                                 }
                                 break;
                              default:
                                 var30[var10001] = var47;
                                 if (var3 < var6) {
                                    continue label36;
                                 }

                                 var5 = "\u0085fõ>\u0091ãk?ÛMB+AL\u001c¡";
                                 var6 = "\u0085fõ>\u0091ãk?ÛMB+AL\u001c¡".length();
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

                  var15 = "êìç\u0014Ü}a[°ÑWúj\u0081m-D\bÑ°Â\u0007rZ\u0010x\u0084½xÛÚ\u009c9j\u001fdyî»*ñ";
                  var17 = "êìç\u0014Ü}a[°ÑWúj\u0081m-D\bÑ°Â\u0007rZ\u0010x\u0084½xÛÚ\u009c9j\u001fdyî»*ñ".length();
                  var14 = 24;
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 550;
      UUID var10 = new UUID(var5, var1);
      Object var10000 = e.get(var10);
      if (var10000 != null) {
         return (String)var10000;
      }

      Object[] var4;
      try {
         Long var3 = Thread.currentThread().threadId();
         var4 = (Object[])g.get(var3);
         if (var4 == null) {
            var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            g.put(var3, var4);
         }
      } catch (Exception var11) {
         throw new RuntimeException("a/_b", var11);
      }

      byte[] var6 = new byte[8];
      var6[0] = (byte)(var1 >>> 56);

      for (int var7 = 1; var7 < 8; var7++) {
         var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
      }

      DESKeySpec var12 = new DESKeySpec(var6);
      SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var12);
      ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
      byte[] var9 = d[var5].getBytes("ISO-8859-1");
      String var13 = a(((Cipher)var4[0]).doFinal(var9));
      var10000 = e.putIfAbsent(var10, var13);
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
         throw new RuntimeException("a/_b" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (j[var4] != null) {
         return var4;
      }

      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 28;
         case 1 -> 48;
         case 2 -> 0;
         case 3 -> 41;
         case 4 -> 9;
         case 5 -> 33;
         case 6 -> 25;
         case 7 -> 10;
         case 8 -> 16;
         case 9 -> 29;
         case 10 -> 55;
         case 11 -> 34;
         case 12 -> 46;
         case 13 -> 52;
         case 14 -> 36;
         case 15 -> 54;
         case 16 -> 13;
         case 17 -> 17;
         case 18 -> 62;
         case 19 -> 35;
         case 20 -> 43;
         case 21 -> 23;
         case 22 -> 2;
         case 23 -> 6;
         case 24 -> 39;
         case 25 -> 57;
         case 26 -> 32;
         case 27 -> 30;
         case 28 -> 45;
         case 29 -> 44;
         case 30 -> 63;
         case 31 -> 50;
         case 32 -> 14;
         case 33 -> 1;
         case 34 -> 12;
         case 35 -> 4;
         case 36 -> 58;
         case 37 -> 7;
         case 38 -> 3;
         case 39 -> 37;
         case 40 -> 22;
         case 41 -> 5;
         case 42 -> 24;
         case 43 -> 47;
         case 44 -> 19;
         case 45 -> 15;
         case 46 -> 18;
         case 47 -> 26;
         case 48 -> 31;
         case 49 -> 27;
         case 50 -> 60;
         case 51 -> 42;
         case 52 -> 40;
         case 53 -> 51;
         case 54 -> 61;
         case 55 -> 11;
         case 56 -> 49;
         case 57 -> 21;
         case 58 -> 8;
         case 59 -> 59;
         case 60 -> 38;
         case 61 -> 20;
         case 62 -> 56;
         default -> 53;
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

      j[var4] = new String(var13);
      return var4;
   }

   private static void b() {
      i[0] = "=p\u000b\\";
      i[1] = " \t\u0004\u0001";
      i[2] = int.class;
      j[2] = "java/lang/Integer";
      i[3] = "|mzSUhwbk\u001c8lw~_W\nqsboW";
      i[4] = "\u0003\u00139Q";
      i[5] = "\u001ei\u0019-C\n\u0015f\bb?\u0013\u001a|\u0006!\b#\fk\n<\u0019\u000f\u001bf";
      i[6] = "p9\u0014r";
      i[7] = "%\u0003";
      i[8] = boolean.class;
      j[8] = "java/lang/Boolean";
      i[9] = float.class;
      j[9] = "java/lang/Float";
      i[10] = "ku\u001c<\u0015x`z\rstvkq\t)";
      i[11] = "$?\b\u0006\u0016A~n^\u0003q{\u001fo\t\r\u0010Ax5X[\u0015";
      i[12] = "/y\u00033{#u(U6\u001c=\u0014)\u00028}#ssSnx";
      i[13] = "gr+Y\u0017Q}?7+\u000720$'K\u0000Y~??Mn\u000eg3;E\u0005@|+=+";
      i[14] = " K\u007fD\u001cn:\u0006c6\u0006\rr\u0007}\u0006\nl{\u001f>Ke6 \u001cnQ\u0002lqJk6^q*\u000b>\bU<p\u0016\u000f";
      i[15] = "ZxBXchB A:VQ\u0019k\u0002\u0001c?\u0018'\bF\u0018";
      i[16] = "%\u007f*\"^\r?26Pjn1#a2\\W){bP\u001e\u001f<r51\u0017\u0007\u007f?ZmVRp2:<K\rpB";
      i[17] = "#r:\u0010]\u001f9?&b\\|7.q\u0000_E/vrb\u001d\r:\u007f%\u0003\u0014\u0015y2J[U\u000ex +RMM5O";
      i[18] = "*i\u0005BAx0$\u00190R\u001b>5NRC\"&mM0\u0001j3d\u001aQ\brp)u\u000f\bg/;E\u0000Az!T";
      i[19] = "{\u001bYJl !J\u000fO\u000b\u0004@KXAj '\u0011\t\u0017o";
      i[20] = "-~{+|\u007fw/-.\u001bw\u0016.z z\u007fqt+v\u007f";
      i[21] = "(\bA\u000e\u000fRrY\u0017\u000bh\u007f\u0013X@\u0005\tRt\u0002\u0011S\f";
      i[22] = "[K\tm.:A\u0006\u0015\u001f\u0014YO\u0017B},`WOA\u001fn(BF\u0016~g0\u0001\u000by!=;\\\u001b\u0003qlb[v";
      i[23] = "\u0011.5\u0001PI\u000bc)sP*\u0005r~\u0011R\u0013\u001d*}s\u0010[\b#*\u0012\u0019CKnEIL\u001b\u0004\u007f*\u0015\u0014R\u001f\u0013";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = i[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(j[var4], false, _b.class.getClassLoader());
            i[var4] = var5;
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
      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = j[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = c(var12, var10, var11);
         if (var13 != null) {
            i[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
               if (var13 != null) {
                  i[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = f(735794769735737L, 0L);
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
      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = j[var4];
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
            i[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(735794769735737L, 0L);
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
                  i[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = f(735794769735737L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 209 && var8 != 210 && var8 != 't' && var8 != 'l') {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)i[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == '$') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 238) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)i[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 209) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 210) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 't') {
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
         throw new RuntimeException("a/_b" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
