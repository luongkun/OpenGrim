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

public class _x extends _A<z2> {
   public static final _x d;
   public static final long j;
   public static final long N;
   public static final long W;
   public static final long p;
   public static final long u;
   public static final long y;
   private static final long a = odd.jJ(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[27];
   private static final String[] g = new String[27];

   private _x(long var1) {
      var1 = a ^ var1;
      super(
         new QR(
            a<"p">(23548, 2757222496853571651L ^ var1),
            List.of(
               new FC(a<"p">(31758, 5045169503004925878L ^ var1), new lR(b<"l">(5705245722457474588L, var1), null, false)),
               new FC(a<"p">(28605, 961382674295327750L ^ var1), new lR(b<"l">(5704653290575470394L, var1), null, false)),
               new FC(a<"p">(5531, 3351752137126409762L ^ var1), new lR(b<"l">(5705844078023543390L, var1), a<"p">(24887, 8416769277312467593L ^ var1), true)),
               new FC(a<"p">(28906, 3133591081340605264L ^ var1), new lR(b<"l">(5704951514470836489L, var1), null, false)),
               new FC(a<"p">(14158, 2907136989778597107L ^ var1), new lR(b<"l">(5704653290575470394L, var1), null, false)),
               new FC(a<"p">(32192, 8907317273385672316L ^ var1), new lR(b<"l">(5704653290575470394L, var1), null, false))
            ),
            List.of()
         ),
         z2.class
      );
   }

   @Override
   public List<_A<?>> y() {
      long var1 = a ^ 61829405583299L;
      return List.of(b<"l">(-3013676819543731021L, var1));
   }

   public boolean b(z2 param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/_x.a J
      // 03: ldc2_w 100716659195410
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w -3460261443241765011
      // 0b: lload 3
      // 0c: invokedynamic Ò (JJ)[Ljava/lang/String; bsm=a/_x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 5
      // 13: iload 2
      // 14: aload 5
      // 16: ifnonnull 47
      // 19: lookupswitch 49 1 0 29
      // 2c: ldc2_w -3460646790240845597
      // 2f: lload 3
      // 30: invokedynamic Ò (Ljava/lang/Object;JJ)La/Pl; bsm=a/_x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: athrow
      // 36: aload 1
      // 37: invokevirtual a/z2.L6 ()Z
      // 3a: goto 47
      // 3d: ldc2_w -3460646790240845597
      // 40: lload 3
      // 41: invokedynamic Ò (Ljava/lang/Object;JJ)La/Pl; bsm=a/_x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46: athrow
      // 47: goto 5f
      // 4a: aload 0
      // 4b: iload 2
      // 4c: ldc2_w -3460131735894849846
      // 4f: lload 3
      // 50: invokedynamic l (JJ)La/f9; bsm=a/_x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55: ldc2_w -3459693375849249117
      // 58: lload 3
      // 59: invokedynamic Î (Ljava/lang/Object;ILjava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/_x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e: athrow
      // 5f: ireturn
      // try (8 -> 12): 12 a/Pl
      // try (11 -> 18): 19 a/Pl
   }

   public int Q(z2 param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/_x.a J
      // 03: ldc2_w 64778093689271
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w 603429570463060168
      // 0b: lload 3
      // 0c: invokedynamic Ò (JJ)[Ljava/lang/String; bsm=a/_x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 5
      // 13: iload 2
      // 14: aload 5
      // 16: ifnonnull 47
      // 19: lookupswitch 49 1 3 29
      // 2c: ldc2_w 602410772394116934
      // 2f: lload 3
      // 30: invokedynamic Ò (Ljava/lang/Object;JJ)La/Pl; bsm=a/_x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: athrow
      // 36: aload 1
      // 37: invokevirtual a/z2.N8 ()I
      // 3a: goto 47
      // 3d: ldc2_w 602410772394116934
      // 40: lload 3
      // 41: invokedynamic Ò (Ljava/lang/Object;JJ)La/Pl; bsm=a/_x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46: athrow
      // 47: goto 5f
      // 4a: aload 0
      // 4b: iload 2
      // 4c: ldc2_w 603288954428796538
      // 4f: lload 3
      // 50: invokedynamic l (JJ)La/f9; bsm=a/_x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55: ldc2_w 601743231025742086
      // 58: lload 3
      // 59: invokedynamic Î (Ljava/lang/Object;ILjava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/_x.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e: athrow
      // 5f: ireturn
      // try (8 -> 12): 12 a/Pl
      // try (11 -> 18): 19 a/Pl
   }

   public float C(z2 var1, int var2) {
      long var3 = a ^ 131034115637619L;
      throw b<"Î">(this, var2, b<"l">(-1109052401049844456L, var3), -1108554555355760190L, var3);
   }

   public CharSequence x(z2 var1, int var2) {
      long var3 = a ^ 109387623884185L;

      try {
         switch (var2) {
            case 1:
               return var1.ku();
            case 2:
            case 3:
            default:
               throw b<"Î">(this, var2, b<"l">(-7748450505972562841L, var3), -7748570902719324888L, var3);
            case 4:
               return var1.kc();
            case 5:
         }
      } catch (Pl var5) {
         throw b<"Ò">(var5, -7750016622435361944L, var3);
      }

      return var1.kt();
   }

   public Object M(z2 var1, int var2) {
      long var3 = a ^ 65328234261786L;

      try {
         switch (var2) {
            case 2:
               return var1.wU();
         }
      } catch (Pl var5) {
         throw b<"Ò">(var5, 2085501874770449387L, var3);
      }

      throw b<"Î">(this, var2, b<"l">(2085558344836471168L, var3), 2086525383095096747L, var3);
   }

   static {
      long var20 = a ^ 27000796607789L;
      long var22 = var20 ^ 138037910419972L;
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
      String var15 = "\u0019°V4´\u000b\u0092É9Ç\u0095O÷É\tÔ\u0010\u0006\u0006wõ\u001c.½£\u0083\u0095\u00ads\u0091Gc¸\u0010¼;\u0003Õ\u009e%\u0085«ÂÏr\u007foø\u0011ª\u0010ÿy5\u0019\u0096\u008e³\u0084\u008fÀ\u001dq\u0098ïVõ\u0010Û?\u0088úoP\u0085\u0097x)$y\fÙ¡¢ «Gh ã~û3I\u0094Á\u000b\u0004lÄvÒµ\r¼¼TdÈÕº\u0080ê\u0012Û\u0017Þ";
      int var17 = "\u0019°V4´\u000b\u0092É9Ç\u0095O÷É\tÔ\u0010\u0006\u0006wõ\u001c.½£\u0083\u0095\u00ads\u0091Gc¸\u0010¼;\u0003Õ\u009e%\u0085«ÂÏr\u007foø\u0011ª\u0010ÿy5\u0019\u0096\u008e³\u0084\u008fÀ\u001dq\u0098ïVõ\u0010Û?\u0088úoP\u0085\u0097x)$y\fÙ¡¢ «Gh ã~û3I\u0094Á\u000b\u0004lÄvÒµ\r¼¼TdÈÕº\u0080ê\u0012Û\u0017Þ"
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
                     String var5 = "3\u008eNâÊ~á6üðÌ\u009esÔzÜj£ æ\u0013÷¸_\u009cÑä,¹_\\K";
                     int var6 = "3\u008eNâÊ~á6üðÌ\u009esÔzÜj£ æ\u0013÷¸_\u009cÑä,¹_\\K".length();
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
                                    j = var0[4];
                                    y = var0[3];
                                    p = var0[2];
                                    u = var0[1];
                                    W = var0[5];
                                    N = var0[0];
                                    d = new _x(var22);
                                    return;
                                 }
                                 break;
                              default:
                                 var30[var10001] = var47;
                                 if (var3 < var6) {
                                    continue label36;
                                 }

                                 var5 = "&ØÜ\u0012¿\nþxíáµ¤\u0005/ªð";
                                 var6 = "&ØÜ\u0012¿\nþxíáµ¤\u0005/ªð".length();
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

                  var15 = "\u0015\u0080£ÞÏ\u0002LeÐ*º?.\u0096²W\u0010\u0006\u0011µ\u0098}ËÏ\u0089Î®>¶7!8ë";
                  var17 = "\u0015\u0080£ÞÏ\u0002LeÐ*º?.\u0096²W\u0010\u0006\u0011µ\u0098}ËÏ\u0089Î®>¶7!8ë".length();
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 11411;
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
         throw new RuntimeException("a/_x", var11);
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
         throw new RuntimeException("a/_x" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 26;
         case 1 -> 9;
         case 2 -> 49;
         case 3 -> 38;
         case 4 -> 3;
         case 5 -> 37;
         case 6 -> 27;
         case 7 -> 30;
         case 8 -> 34;
         case 9 -> 40;
         case 10 -> 18;
         case 11 -> 63;
         case 12 -> 42;
         case 13 -> 60;
         case 14 -> 55;
         case 15 -> 12;
         case 16 -> 62;
         case 17 -> 13;
         case 18 -> 11;
         case 19 -> 1;
         case 20 -> 50;
         case 21 -> 43;
         case 22 -> 51;
         case 23 -> 47;
         case 24 -> 7;
         case 25 -> 59;
         case 26 -> 23;
         case 27 -> 53;
         case 28 -> 17;
         case 29 -> 29;
         case 30 -> 32;
         case 31 -> 10;
         case 32 -> 48;
         case 33 -> 39;
         case 34 -> 6;
         case 35 -> 56;
         case 36 -> 21;
         case 37 -> 15;
         case 38 -> 41;
         case 39 -> 28;
         case 40 -> 31;
         case 41 -> 0;
         case 42 -> 54;
         case 43 -> 36;
         case 44 -> 20;
         case 45 -> 58;
         case 46 -> 19;
         case 47 -> 45;
         case 48 -> 22;
         case 49 -> 52;
         case 50 -> 35;
         case 51 -> 16;
         case 52 -> 24;
         case 53 -> 2;
         case 54 -> 4;
         case 55 -> 33;
         case 56 -> 46;
         case 57 -> 57;
         case 58 -> 25;
         case 59 -> 5;
         case 60 -> 44;
         case 61 -> 8;
         case 62 -> 14;
         default -> 61;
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
      f[0] = "\u001a}Re";
      f[1] = "H\u0004Z\u0012";
      f[2] = int.class;
      g[2] = "java/lang/Integer";
      f[3] = "\biC(K\u0007\u0003fRg7\u001e\f|\\$\u0000.\u001akP9\u0011\u0002\rf";
      f[4] = "\u001ej}\u007f";
      f[5] = "^)\u00030";
      f[6] = "\u000bu\u001cNP\u0000~U\u0017AAO\u0003M\u0004FH\u0006k";
      f[7] = "\u0001>,I";
      f[8] = "{uO\u0014_Vpz^[2Rpfj\u0010\u0000OtzZ\u0010";
      f[9] = boolean.class;
      g[9] = "java/lang/Boolean";
      f[10] = float.class;
      g[10] = "java/lang/Float";
      f[11] = "\u000e\fcD";
      f[12] = "gH\u0014\u0004-\blG\u0005KL\u0006gL\u0001\u0011";
      f[13] = "N\r~\u0011\u0013#\u000fF.\u001dsq~\u0007~N\u0016{FF5\u001e\u001a";
      f[14] = "^X$<\u001e\t\u0004M/F\"b^X$<\u001e\t\u0004M/";
      f[15] = "\u0002Q\u0016w\rwBIH\u0017\u0012KDW\f|\u000b(\u001aX\u001f*q(\rB\u000bv\u001ar\u0018Iq-\u0011tF\u0003I&\u001c0\u001e8";
      f[16] = "x|\u001dY~\b8dC9h4:*K\u0005yRh%\u0014W\u0002\rhh\u0011CaSg{G9<I\u007f/\u0006DlL|zz";
      f[17] = "\u0005@<\u0011aH_U7ky#\u0005@<\u0011aH_U7";
      f[18] = "(r\f\u0011+\u000fhjRq'3j$ZM,U8+\u0005\u001fW\n8f\u0000\u000b4T7uVqjA4{T\u001flL:xk";
      f[19] = "0R_\u000fq\u0018pJ\u0001oH$r\u0004\tSvB \u000bV\u0001\r\u001d FS\u0015nC/U\u0005o=Y7Y\u0002\u0016w^*\u00058";
      f[20] = "Hky\u000e x\bs'n\u0017D\n=/R'\"X2p\u0000\\}X\u007fu\u0014?#Wl#nc{Rpl\u001ef>Ih\u001e";
      f[21] = "E\r\\\u0003\\j\u001f\u0018Wy~\u0001E\r\\\u0003\\j\u001f\u0018W";
      f[22] = "oyzh.\u00015lq\u0012 joyzh.\u00015lq";
      f[23] = "\u0002Vp\u001c\u0011xYW\u007fW!b9\rrH\u001akWKjBQ\u0002";
      f[24] = "N{}i\u0019_\u000ec#\t\fc\n+ub\u0000Y[n+xeX\b}ql_\tM#k\t";
      f[25] = "$#0(2+~6;R\u0019@$#0(2+~6;";
      f[26] = "I^euk\u001b\tF;\u0015N'\u000b\b3)lAY\u0007l{\u0017\u001eYJiot@VY?\u0015.HK\\xvpGX\n\u0002";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, _x.class.getClassLoader());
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
            var12 = f(899113579435662L, 0L);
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
            var23 = f(899113579435662L, 0L);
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
            var23 = f(899113579435662L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'c' && var8 != 209 && var8 != 'l' && var8 != 'W') {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 206) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 210) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'c') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 209) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'l') {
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
         throw new RuntimeException("a/_x" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
