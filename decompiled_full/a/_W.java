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

public class _W extends _A<M0> {
   public static final _W H;
   public static final long o;
   public static final long A;
   public static final long F;
   public static final long O;
   public static final long q;
   public static final long R;
   public static final long y;
   private static final long a = odd.eF(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[7];
   private static final String[] f = new String[7];

   private _W(char var1, char var2, int var3) {
      long var4 = ((long)var1 << 48 | (long)var2 << 48 >>> 16 | (long)var3 << 32 >>> 32) ^ a;
      super(
         new QR(
            a<"w">(5852, 4790314297543938475L ^ var4),
            List.of(
               new FC(a<"w">(14194, 4723588720078057474L ^ var4), new lR(f9.g, null, false)),
               new FC(a<"w">(24338, 7871274380578461793L ^ var4), new lR(f9.U, null, false)),
               new FC(a<"w">(24983, 4195882004856350438L ^ var4), new lR(f9.U, null, false)),
               new FC(a<"w">(12643, 8392027590018397719L ^ var4), new lR(f9.q, null, false)),
               new FC(a<"w">(16427, 4883661775522367321L ^ var4), new lR(f9.U, null, false)),
               new FC(a<"w">(16654, 6763182318302070395L ^ var4), new lR(f9.U, null, false)),
               new FC(a<"w">(16852, 2588345751148988066L ^ var4), new lR(f9.q, null, false))
            ),
            List.of()
         ),
         M0.class
      );
   }

   @Override
   public List<_A<?>> y() {
      return List.of();
   }

   public boolean r(M0 param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/_W.a J
      // 03: ldc2_w 136098292491630
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w 3165737975162643886
      // 0b: lload 3
      // 0c: invokedynamic ¥ (JJ)Z bsm=a/_W.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 5
      // 13: iload 2
      // 14: iload 5
      // 16: ifeq 4f
      // 19: lookupswitch 64 2 3 37 6 57
      // 34: ldc2_w 3165477717129788780
      // 37: lload 3
      // 38: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/_W.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d: athrow
      // 3e: aload 1
      // 3f: invokevirtual a/M0.ba ()Z
      // 42: goto 4f
      // 45: ldc2_w 3165477717129788780
      // 48: lload 3
      // 49: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/_W.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e: athrow
      // 4f: goto 62
      // 52: aload 1
      // 53: invokevirtual a/M0.br ()Z
      // 56: goto 62
      // 59: aload 0
      // 5a: iload 2
      // 5b: getstatic a/f9.q La/f9;
      // 5e: invokevirtual a/_W.k (ILa/f9;)Ljava/lang/RuntimeException;
      // 61: athrow
      // 62: ireturn
      // try (8 -> 12): 12 a/Pl
      // try (11 -> 18): 19 a/Pl
   }

   public int U(M0 var1, int var2) {
      throw this.k(var2, f9.K);
   }

   public float y(M0 var1, int var2) {
      try {
         switch (var2) {
            case 0:
               return var1.lN();
         }
      } catch (Pl var3) {
         throw a(var3);
      }

      throw this.k(var2, f9.g);
   }

   public CharSequence N(M0 var1, int var2) {
      try {
         switch (var2) {
            case 1:
               return var1.zV();
            case 2:
               return var1.z3();
            case 3:
            default:
               throw this.k(var2, f9.U);
            case 4:
               return var1.zg();
            case 5:
         }
      } catch (Pl var3) {
         throw a(var3);
      }

      return var1.zy();
   }

   public Object v(M0 var1, int var2) {
      throw this.k(var2, f9.B);
   }

   static {
      long var20 = a ^ 99050131075919L;
      long var10001 = var20 ^ 28728298325644L;
      int var22 = (int)((var20 ^ 28728298325644L) >>> 48);
      int var23 = (int)((var20 ^ 28728298325644L) << 16 >>> 48);
      int var24 = (int)(var10001 << 32 >>> 32);
      b();
      Cipher var11;
      Cipher var10000 = var11 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)(var20 << var12 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var18 = new String[8];
      int var16 = 0;
      String var15 = "<Â~{Ùç\u00105R2oºÉcÏÎ\u00100±u\u0081Ò]\u0011(\u0012©Õ-Â$\u0098\u0093\u0010Y\b»\u008a0\\\u0092h+{ý8w)\u0094Ê\u00101W îý«\u008d\u008d\u008aäÜ*Ù2\u0083q ìñøÜ¡\u0083\u008bç\u0088ÀYi\u0085ÿ\u0088àNû\b®¤¨\u000f$ÆÛ<UCfÿ:\u0010ù\u0099¬\u001eb\u0012\u001fl\u0081õ\u0004G4D}\u0002";
      int var17 = "<Â~{Ùç\u00105R2oºÉcÏÎ\u00100±u\u0081Ò]\u0011(\u0012©Õ-Â$\u0098\u0093\u0010Y\b»\u008a0\\\u0092h+{ý8w)\u0094Ê\u00101W îý«\u008d\u008d\u008aäÜ*Ù2\u0083q ìñøÜ¡\u0083\u008bç\u0088ÀYi\u0085ÿ\u0088àNû\b®¤¨\u000f$ÆÛ<UCfÿ:\u0010ù\u0099¬\u001eb\u0012\u001fl\u0081õ\u0004G4D}\u0002"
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
                     String var5 = "dB*èPÛÁ¹âjÔ\u0005Ô\u0082\u001bÂeùs¿\u0098Ñx\"\u009f%°\u0011¬\u0007\u0012Å®1¤ÐÅØR²";
                     int var6 = "dB*èPÛÁ¹âjÔ\u0005Ô\u0082\u001bÂeùs¿\u0098Ñx\"\u009f%°\u0011¬\u0007\u0012Å®1¤ÐÅØR²".length();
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
                                    A = var0[4];
                                    y = var0[2];
                                    F = var0[3];
                                    O = var0[5];
                                    o = var0[6];
                                    q = var0[1];
                                    R = var0[0];
                                    H = new _W((char)var22, (char)var23, var24);
                                    return;
                                 }
                                 break;
                              default:
                                 var31[var37] = var49;
                                 if (var3 < var6) {
                                    continue label36;
                                 }

                                 var5 = "\u0015\u0088±³W¿ àôå\u00adwÆÚkÑ";
                                 var6 = "\u0015\u0088±³W¿ àôå\u00adwÆÚkÑ".length();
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

                  var15 = "\u0096âl]\u0011¼ø¥\u001b'¬{×þ.è\u0010Ò\u008d\u0089dÉ\u008d¼LÁª 0%7Ð¨";
                  var17 = "\u0096âl]\u0011¼ø¥\u001b'¬{×þ.è\u0010Ò\u008d\u0089dÉ\u008d¼LÁª 0%7Ð¨".length();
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 12980;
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
         throw new RuntimeException("a/_W", var11);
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
         throw new RuntimeException("a/_W" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (f[var4] != null) {
         return var4;
      }

      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 26;
         case 1 -> 58;
         case 2 -> 5;
         case 3 -> 32;
         case 4 -> 2;
         case 5 -> 15;
         case 6 -> 51;
         case 7 -> 62;
         case 8 -> 50;
         case 9 -> 27;
         case 10 -> 22;
         case 11 -> 7;
         case 12 -> 8;
         case 13 -> 42;
         case 14 -> 57;
         case 15 -> 56;
         case 16 -> 21;
         case 17 -> 37;
         case 18 -> 45;
         case 19 -> 18;
         case 20 -> 36;
         case 21 -> 33;
         case 22 -> 52;
         case 23 -> 31;
         case 24 -> 23;
         case 25 -> 59;
         case 26 -> 53;
         case 27 -> 34;
         case 28 -> 17;
         case 29 -> 49;
         case 30 -> 43;
         case 31 -> 44;
         case 32 -> 28;
         case 33 -> 29;
         case 34 -> 1;
         case 35 -> 30;
         case 36 -> 38;
         case 37 -> 39;
         case 38 -> 40;
         case 39 -> 60;
         case 40 -> 12;
         case 41 -> 6;
         case 42 -> 61;
         case 43 -> 14;
         case 44 -> 55;
         case 45 -> 16;
         case 46 -> 19;
         case 47 -> 63;
         case 48 -> 11;
         case 49 -> 0;
         case 50 -> 47;
         case 51 -> 41;
         case 52 -> 54;
         case 53 -> 20;
         case 54 -> 25;
         case 55 -> 4;
         case 56 -> 24;
         case 57 -> 3;
         case 58 -> 46;
         case 59 -> 35;
         case 60 -> 48;
         case 61 -> 10;
         case 62 -> 9;
         default -> 13;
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

      f[var4] = new String(var13);
      return var4;
   }

   private static void b() {
      e[0] = "5G\b\u0012";
      e[1] = boolean.class;
      f[1] = "java/lang/Boolean";
      e[2] = "/,R*";
      e[3] = "\u0006\u0007\r'";
      e[4] = "_*N\u0001R\u0012T%_N3\u001c_.[\u0014";
      e[5] = "%^2S\u0003>a\bpQq.\u001c\u00028O\u001e|uRoB\u001aG&\tgNJ.v^jJq";
      e[6] = "'TgZfV%[?4p3|\u0018 \u0005&O\"H:^\u001e";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4], false, _W.class.getClassLoader());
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

      String var6 = f[var4];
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
            var12 = f(323833730878361L, 0L);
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

      String var6 = f[var4];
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
            var23 = f(323833730878361L, 0L);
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
            var23 = f(323833730878361L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 213 && var8 != 'U' && var8 != 't' && var8 != 'J') {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)e[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 244) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 165) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)e[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 213) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'U') {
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
         throw new RuntimeException("a/_W" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
