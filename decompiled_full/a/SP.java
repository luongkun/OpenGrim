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

public class SP extends _A<v5> {
   public static final SP f;
   public static final long A;
   public static final long z;
   public static final long q;
   public static final long D;
   private static final long a = odd.iL(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[25];
   private static final String[] g = new String[25];

   private SP(long var1) {
      var1 = a ^ var1;
      super(
         new QR(
            a<"w">(27397, 1221662262954479605L ^ var1),
            List.of(
               new FC(a<"w">(12514, 1565306940302660630L ^ var1), new lR(b<"z">(-7794878999052621565L, var1), null, false)),
               new FC(a<"w">(19669, 8325322062060972070L ^ var1), new lR(b<"z">(-7794218244272025081L, var1), null, false)),
               new FC(a<"w">(7196, 3539854543989127406L ^ var1), new lR(b<"z">(-7794139349575617956L, var1), null, false)),
               new FC(a<"w">(3242, 5401371621911603291L ^ var1), new lR(b<"z">(-7794218244272025081L, var1), null, false))
            ),
            List.of()
         ),
         v5.class
      );
   }

   @Override
   public List<_A<?>> y() {
      return List.of();
   }

   public boolean N(v5 param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/SP.a J
      // 03: ldc2_w 96028871011097
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w -4474379035739552093
      // 0b: lload 3
      // 0c: invokedynamic e (JJ)[Ljava/lang/String; bsm=a/SP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 5
      // 13: iload 2
      // 14: aload 5
      // 16: ifnull 47
      // 19: lookupswitch 49 1 2 29
      // 2c: ldc2_w -4476566405604602137
      // 2f: lload 3
      // 30: invokedynamic e (Ljava/lang/Object;JJ)La/Pl; bsm=a/SP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: athrow
      // 36: aload 1
      // 37: invokevirtual a/v5.B ()Z
      // 3a: goto 47
      // 3d: ldc2_w -4476566405604602137
      // 40: lload 3
      // 41: invokedynamic e (Ljava/lang/Object;JJ)La/Pl; bsm=a/SP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46: athrow
      // 47: goto 5f
      // 4a: aload 0
      // 4b: iload 2
      // 4c: ldc2_w -4476419919555731351
      // 4f: lload 3
      // 50: invokedynamic z (JJ)La/f9; bsm=a/SP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55: ldc2_w -4474503846784749634
      // 58: lload 3
      // 59: invokedynamic l (Ljava/lang/Object;ILjava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/SP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e: athrow
      // 5f: ireturn
      // try (8 -> 12): 12 a/Pl
      // try (11 -> 18): 19 a/Pl
   }

   public int d(v5 param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/SP.a J
      // 03: ldc2_w 61885227618706
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w 4281974262303489064
      // 0b: lload 3
      // 0c: invokedynamic e (JJ)[Ljava/lang/String; bsm=a/SP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 5
      // 13: iload 2
      // 14: aload 5
      // 16: ifnull 4b
      // 19: lookupswitch 53 1 0 29
      // 2c: ldc2_w 4281627526436058220
      // 2f: lload 3
      // 30: invokedynamic e (Ljava/lang/Object;JJ)La/Pl; bsm=a/SP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: athrow
      // 36: aload 1
      // 37: bipush 0
      // 38: anewarray 125
      // 3b: invokevirtual a/v5.P ([Ljava/lang/Object;)I
      // 3e: goto 4b
      // 41: ldc2_w 4281627526436058220
      // 44: lload 3
      // 45: invokedynamic e (Ljava/lang/Object;JJ)La/Pl; bsm=a/SP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a: athrow
      // 4b: goto 63
      // 4e: aload 0
      // 4f: iload 2
      // 50: ldc2_w 4282150862806008253
      // 53: lload 3
      // 54: invokedynamic z (JJ)La/f9; bsm=a/SP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 59: ldc2_w 4281851685178594613
      // 5c: lload 3
      // 5d: invokedynamic l (Ljava/lang/Object;ILjava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/SP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 62: athrow
      // 63: ireturn
      // try (8 -> 12): 12 a/Pl
      // try (11 -> 20): 21 a/Pl
   }

   public float U(v5 var1, int var2) {
      long var3 = a ^ 122976091351058L;
      throw b<"l">(this, var2, b<"z">(-4400783497175240643L, var3), -4401029504424366923L, var3);
   }

   public CharSequence y(v5 var1, int var2) {
      long var3 = a ^ 131120015099437L;

      try {
         switch (var2) {
            case 1:
               return var1.u();
            case 3:
               return var1.N();
            default:
               throw b<"l">(this, var2, b<"z">(3230303149535112454L, var3), 3230064325264949898L, var3);
         }
      } catch (Pl var5) {
         throw b<"e">(var5, 3230253582832853971L, var3);
      }
   }

   public Object q(v5 var1, int var2) {
      long var3 = a ^ 5224339020298L;
      throw b<"l">(this, var2, b<"z">(8139564729546664864L, var3), 8139145696351035053L, var3);
   }

   static {
      long var20 = a ^ 118732717926046L;
      long var22 = var20 ^ 117086273221960L;
      b();
      Cipher var11;
      Cipher var10000 = var11 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)(var20 << var12 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var18 = new String[5];
      int var16 = 0;
      String var15 = "@ó\f\u0000ÌÃ6qjÕµÝ3k\u0015Jür\b§Tg\u001a0\u008c\u0014ET\u0015Ñ\u0011k\u0010E\u0001«yPe$·¨ËÈ¨¬g\u008b7\u0018)\u009d8÷ìÑj[´\u001aÂê·Æ\u0007\u0092¬1\u0017\u001f°ök ";
      int var17 = "@ó\f\u0000ÌÃ6qjÕµÝ3k\u0015Jür\b§Tg\u001a0\u008c\u0014ET\u0015Ñ\u0011k\u0010E\u0001«yPe$·¨ËÈ¨¬g\u008b7\u0018)\u009d8÷ìÑj[´\u001aÂê·Æ\u0007\u0092¬1\u0017\u001f°ök "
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
                     Cipher var1;
                     var10000 = var1 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var2 = 1; var2 < 8; var2++) {
                        var10003[var2] = (byte)(var20 << var2 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var0 = new long[4];
                     int var4 = 0;
                     String var5 = "e\u000f}\u0089±\u0080zdT\u0093\u0087}k&°c";
                     int var6 = "e\u000f}\u0089±\u0080zdT\u0093\u0087}k&°c".length();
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
                                    z = var0[1];
                                    D = var0[2];
                                    A = var0[0];
                                    q = var0[3];
                                    f = new SP(var22);
                                    return;
                                 }
                                 break;
                              default:
                                 var30[var10001] = var47;
                                 if (var3 < var6) {
                                    continue label36;
                                 }

                                 var5 = "\u009f\u008bjðuÓ¤J\u0086ÀB\u0083\u00848ÞÀ";
                                 var6 = "\u009f\u008bjðuÓ¤J\u0086ÀB\u0083\u00848ÞÀ".length();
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

                  var15 = "K¨Ó/.\u008dü¡\u0014pOº¸B/H\u0010Ê³_\u0099¼\u0014·ß\u001dZ¨,°VÝl";
                  var17 = "K¨Ó/.\u008dü¡\u0014pOº¸B/H\u0010Ê³_\u0099¼\u0014·ß\u001dZ¨,°VÝl".length();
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 14118;
      UUID var10 = new UUID(var5, var1);
      Object var10000 = c.get(var10);
      if (var10000 != null) {
         return (String)var10000;
      }

      Object[] var4;
      try {
         Long var3 = Thread.currentThread().threadId();
         var4 = (Object[])d.get(var3);
         if (var4 == null) {
            var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            d.put(var3, var4);
         }
      } catch (Exception var11) {
         throw new RuntimeException("a/SP", var11);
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
         throw new RuntimeException("a/SP" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (g[var4] != null) {
         return var4;
      }

      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 42;
         case 1 -> 48;
         case 2 -> 4;
         case 3 -> 43;
         case 4 -> 32;
         case 5 -> 52;
         case 6 -> 16;
         case 7 -> 62;
         case 8 -> 19;
         case 9 -> 59;
         case 10 -> 9;
         case 11 -> 44;
         case 12 -> 31;
         case 13 -> 61;
         case 14 -> 58;
         case 15 -> 25;
         case 16 -> 53;
         case 17 -> 26;
         case 18 -> 29;
         case 19 -> 6;
         case 20 -> 60;
         case 21 -> 20;
         case 22 -> 33;
         case 23 -> 45;
         case 24 -> 0;
         case 25 -> 34;
         case 26 -> 63;
         case 27 -> 57;
         case 28 -> 54;
         case 29 -> 27;
         case 30 -> 37;
         case 31 -> 3;
         case 32 -> 23;
         case 33 -> 8;
         case 34 -> 50;
         case 35 -> 22;
         case 36 -> 7;
         case 37 -> 5;
         case 38 -> 39;
         case 39 -> 21;
         case 40 -> 46;
         case 41 -> 51;
         case 42 -> 38;
         case 43 -> 17;
         case 44 -> 41;
         case 45 -> 55;
         case 46 -> 10;
         case 47 -> 11;
         case 48 -> 14;
         case 49 -> 15;
         case 50 -> 13;
         case 51 -> 12;
         case 52 -> 28;
         case 53 -> 2;
         case 54 -> 56;
         case 55 -> 18;
         case 56 -> 40;
         case 57 -> 47;
         case 58 -> 1;
         case 59 -> 49;
         case 60 -> 30;
         case 61 -> 36;
         case 62 -> 24;
         default -> 35;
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
      e[0] = " Du\u0001";
      e[1] = "\u001b~\u00034";
      e[2] = int.class;
      g[2] = "java/lang/Integer";
      e[3] = boolean.class;
      g[3] = "java/lang/Boolean";
      e[4] = "Y4z(H\u001bR;kg%\u001fR'_,\u0017\u0002V;o,";
      e[5] = "N}\u001aA";
      e[6] = "rg<L";
      e[7] = "\u0012X[<k0\u0019WJs\u0017)\u0016MD0 \u0019\u0000ZH-15\u0017W";
      e[8] = "\u0004U\u001c\u0003";
      e[9] = ">\u0013\u001eb.-K3\u0015m?b6+\u0006j6+^";
      e[10] = float.class;
      g[10] = "java/lang/Float";
      e[11] = "Tx9]FK_w(\u0012'ET|,H";
      e[12] = "4l'\u0016q\u001d>q\u007fnjyc8#\u0012d\u0013n>,\u0001\u0003Ed`<\tiHbo/n";
      e[13] = "(u<4 Fj)ds^q\u0014*<ngR~h`6 ";
      e[14] = ":)KTf5xu\u0013\u0013\u0018&\u0006vK\u000e!!l4\u0017Vf";
      e[15] = "]\u000fsC(TW\u0012+;\u00070I\u0010.T1\fW^j;cIH\u001e,\u00054H_\u0001\u0014\u00047\r\u0007\fz\u0002=L_`";
      e[16] = "J\u000eE16@@\u0013\u001dI=$^\u0011\u0018&/\u0018@_\\I}]_\u001f\u001aw*\\H\u0000\"v=IQ\u0013_*&\\\u0019a";
      e[17] = "85`\n;.2(8r*Jj#y\fqt=\"n\u0013Iv09>\f#4layrtsh1`H {0=\u0007";
      e[18] = "C T4$mI=\fL\u0010\tW?\t#=5IqMLopV1\u000br8qA.3v4vVwA4ipCO";
      e[19] = "-\u000b>\u00121'(\u001dr\u0016W_\u0010M)\u0016>r \u001es\u0013/\u0019";
      e[20] = "\u000f1O 3GMm\u0017gMn3nOztSY,\u0013\"3";
      e[21] = "^]\by'#\u001c\u0001P>Y&b\u0002\b#`7\b@T{'";
      e[22] = "dH4,h\u0015nUlTkqpWi;qMn\u0019-T#\bqYkjt\tfFSov\u001ciAj%!N?'";
      e[23] = "C`E/nP\u0001<\u001dh\u0010p\u007f?Eu)D\u0015}\u0019-n";
      e[24] = "\f\f\u0005\u0012=$\u0006\u0011]j#@\u0018\u0013X\u0005$|\u0006]\u001cjv9\u0019\u001dZT!8\u000e\u0002bS6>\u0019[\\\u00047)\u0006c";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, SP.class.getClassLoader());
            e[var4] = var5;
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
      Object var5 = e[var4];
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
            e[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
               if (var13 != null) {
                  e[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = f(785439654050484L, 0L);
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
      Object var5 = e[var4];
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
            e[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(785439654050484L, 0L);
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
                  e[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = f(785439654050484L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 242 && var8 != 225 && var8 != 'z' && var8 != 195) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)e[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'l') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'e') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)e[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 242) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 225) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'z') {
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
         throw new RuntimeException("a/SP" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
