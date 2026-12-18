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

public class _k extends _A<C0d> {
   public static final _k q;
   public static final long w;
   public static final long p;
   public static final long M;
   public static final long G;
   public static final long O;
   public static final long t;
   private static final long a = odd.SE(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[7];
   private static final String[] f = new String[7];

   private _k(long var1) {
      var1 = a ^ var1;
      super(
         new QR(
            a<"u">(19241, 2255571340410159132L ^ var1),
            List.of(
               new FC(a<"u">(8104, 515816437678888089L ^ var1), new lR(f9.B, a<"u">(11474, 6216120516637157349L ^ var1), false)),
               new FC(a<"u">(6170, 1120114956329341736L ^ var1), new lR(f9.q, null, false)),
               new FC(a<"u">(28430, 5162938171650057274L ^ var1), new lR(f9.K, null, false)),
               new FC(a<"u">(29188, 8560108411454372146L ^ var1), new lR(f9.U, null, false)),
               new FC(a<"u">(7608, 6005329995833104008L ^ var1), new lR(f9.U, null, false)),
               new FC(a<"u">(6127, 6350990511605046492L ^ var1), new lR(f9.B, a<"u">(11474, 6216120516637157349L ^ var1), false))
            ),
            List.of()
         ),
         C0d.class
      );
   }

   @Override
   public List<_A<?>> y() {
      return List.of(Sg.U);
   }

   public boolean B(C0d param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/_k.a J
      // 03: ldc2_w 74652798550131
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w -9024663486673620692
      // 0b: lload 3
      // 0c: invokedynamic a (JJ)Ljava/lang/String; bsm=a/_k.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 5
      // 13: iload 2
      // 14: aload 5
      // 16: ifnonnull 47
      // 19: lookupswitch 49 1 1 29
      // 2c: ldc2_w -9024876321714890384
      // 2f: lload 3
      // 30: invokedynamic a (Ljava/lang/Object;JJ)La/Pl; bsm=a/_k.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: athrow
      // 36: aload 1
      // 37: invokevirtual a/C0d.Bq ()Z
      // 3a: goto 47
      // 3d: ldc2_w -9024876321714890384
      // 40: lload 3
      // 41: invokedynamic a (Ljava/lang/Object;JJ)La/Pl; bsm=a/_k.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46: athrow
      // 47: goto 53
      // 4a: aload 0
      // 4b: iload 2
      // 4c: getstatic a/f9.q La/f9;
      // 4f: invokevirtual a/_k.k (ILa/f9;)Ljava/lang/RuntimeException;
      // 52: athrow
      // 53: ireturn
      // try (8 -> 12): 12 a/Pl
      // try (11 -> 18): 19 a/Pl
   }

   public int T(C0d param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/_k.a J
      // 03: ldc2_w 45212145371353
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w -3860817828005922426
      // 0b: lload 3
      // 0c: invokedynamic a (JJ)Ljava/lang/String; bsm=a/_k.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 5
      // 13: iload 2
      // 14: aload 5
      // 16: ifnonnull 47
      // 19: lookupswitch 49 1 2 29
      // 2c: ldc2_w -3860895263668383270
      // 2f: lload 3
      // 30: invokedynamic a (Ljava/lang/Object;JJ)La/Pl; bsm=a/_k.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: athrow
      // 36: aload 1
      // 37: invokevirtual a/C0d.FH ()I
      // 3a: goto 47
      // 3d: ldc2_w -3860895263668383270
      // 40: lload 3
      // 41: invokedynamic a (Ljava/lang/Object;JJ)La/Pl; bsm=a/_k.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46: athrow
      // 47: goto 53
      // 4a: aload 0
      // 4b: iload 2
      // 4c: getstatic a/f9.K La/f9;
      // 4f: invokevirtual a/_k.k (ILa/f9;)Ljava/lang/RuntimeException;
      // 52: athrow
      // 53: ireturn
      // try (8 -> 12): 12 a/Pl
      // try (11 -> 18): 19 a/Pl
   }

   public float h(C0d var1, int var2) {
      throw this.k(var2, f9.g);
   }

   public CharSequence L(C0d var1, int var2) {
      try {
         switch (var2) {
            case 3:
               return var1.Pm();
            case 4:
               return var1.Ai();
            default:
               throw this.k(var2, f9.U);
         }
      } catch (Pl var3) {
         throw a(var3);
      }
   }

   public Object V(C0d var1, int var2) {
      try {
         switch (var2) {
            case 0:
               return var1.Ce();
            case 5:
               return var1.C3();
            default:
               throw this.k(var2, f9.B);
         }
      } catch (Pl var3) {
         throw a(var3);
      }
   }

   static {
      long var20 = a ^ 129663032255135L;
      long var22 = var20 ^ 55289829304507L;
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
      String var15 = "¯ÀkXú_Ò\u008e\u0098}Ü\u0017¤^\u0084\u0005\u0010\\\u0097É\u0089ÆÜ\u0018\f \u0097Vm\u0014B´Ê\u0010Õïñï\u0098\u0098\u0000(×/C·\u0007(uQ\u0010b\u008e\u0093`«EØ¨>ñ\u009fÖ\u008e!^,\u0018eà?ò490D\u0087£.iåP~[×\u0015\u009fÛÚÐÊB\u0010í\u0016è\\ÿ8\u008fõºÍk\bpþM½";
      int var17 = "¯ÀkXú_Ò\u008e\u0098}Ü\u0017¤^\u0084\u0005\u0010\\\u0097É\u0089ÆÜ\u0018\f \u0097Vm\u0014B´Ê\u0010Õïñï\u0098\u0098\u0000(×/C·\u0007(uQ\u0010b\u008e\u0093`«EØ¨>ñ\u009fÖ\u008e!^,\u0018eà?ò490D\u0087£.iåP~[×\u0015\u009fÛÚÐÊB\u0010í\u0016è\\ÿ8\u008fõºÍk\bpþM½"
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
                     long[] var0 = new long[6];
                     int var4 = 0;
                     String var5 = "F¯y¡£ýÀÕú\u0086nl®¬:O\u0005½\u001aÎ\u007f,\tc\u001f·)éÖÑR\u0094";
                     int var6 = "F¯y¡£ýÀÕú\u0086nl®¬:O\u0005½\u001aÎ\u007f,\tc\u001f·)éÖÑR\u0094".length();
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
                                    O = var0[4];
                                    M = var0[2];
                                    G = var0[1];
                                    w = var0[3];
                                    t = var0[5];
                                    p = var0[0];
                                    q = new _k(var22);
                                    return;
                                 }
                                 break;
                              default:
                                 var30[var10001] = var47;
                                 if (var3 < var6) {
                                    continue label36;
                                 }

                                 var5 = "\u001f\u009aÐ\u009fþXj\u0004£p\u001aþk\u009aÝQ";
                                 var6 = "\u001f\u009aÐ\u009fþXj\u0004£p\u001aþk\u009aÝQ".length();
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

                  var15 = "Å\u001b\u0004\u0005\b'W\u0018¹-\u0002R¶÷Öò\u0010I9ª¶3uöy\tî ?÷°×\u0010";
                  var17 = "Å\u001b\u0004\u0005\b'W\u0018¹-\u0002R¶÷Öò\u0010I9ª¶3uöy\tî ?÷°×\u0010".length();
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 277;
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
         throw new RuntimeException("a/_k", var11);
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
         throw new RuntimeException("a/_k" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 0;
         case 1 -> 16;
         case 2 -> 39;
         case 3 -> 40;
         case 4 -> 30;
         case 5 -> 26;
         case 6 -> 4;
         case 7 -> 15;
         case 8 -> 59;
         case 9 -> 50;
         case 10 -> 24;
         case 11 -> 34;
         case 12 -> 53;
         case 13 -> 32;
         case 14 -> 36;
         case 15 -> 58;
         case 16 -> 38;
         case 17 -> 48;
         case 18 -> 31;
         case 19 -> 2;
         case 20 -> 45;
         case 21 -> 56;
         case 22 -> 19;
         case 23 -> 25;
         case 24 -> 23;
         case 25 -> 17;
         case 26 -> 10;
         case 27 -> 43;
         case 28 -> 35;
         case 29 -> 62;
         case 30 -> 22;
         case 31 -> 37;
         case 32 -> 5;
         case 33 -> 13;
         case 34 -> 6;
         case 35 -> 33;
         case 36 -> 28;
         case 37 -> 27;
         case 38 -> 46;
         case 39 -> 57;
         case 40 -> 9;
         case 41 -> 41;
         case 42 -> 20;
         case 43 -> 49;
         case 44 -> 60;
         case 45 -> 51;
         case 46 -> 7;
         case 47 -> 47;
         case 48 -> 12;
         case 49 -> 1;
         case 50 -> 21;
         case 51 -> 18;
         case 52 -> 29;
         case 53 -> 54;
         case 54 -> 14;
         case 55 -> 42;
         case 56 -> 63;
         case 57 -> 61;
         case 58 -> 44;
         case 59 -> 3;
         case 60 -> 11;
         case 61 -> 8;
         case 62 -> 52;
         default -> 55;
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
      e[0] = "JT`[";
      e[1] = "}l5d~\"vc$+\u0003:ed-b";
      e[2] = "_\u0006\u00029";
      e[3] = ",\u0018)\u0006";
      e[4] = "+1\u007f]\u001d! >n\u0012|/+5jH";
      e[5] = "D y\u0004cd\f,k\b\u001cl}z}\bc=\u0010!`Xw\u0005G95F$h\u001c$eR\u001c";
      e[6] = "\"bet[Cvy{\fQ1&oqnF\bd:`0<";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4], false, _k.class.getClassLoader());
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
            var12 = f(288681985515997L, 0L);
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
            var23 = f(288681985515997L, 0L);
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
            var23 = f(288681985515997L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 212 && var8 != 'V' && var8 != 254 && var8 != 200) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)e[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 163) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'a') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)e[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 212) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'V') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 254) {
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
         throw new RuntimeException("a/_k" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
