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

public class SM extends _A<mB> {
   public static final SM j;
   public static final long m;
   public static final long P;
   public static final long r;
   public static final long g;
   public static final long w;
   public static final long x;
   public static final long e;
   private static final long a = odd.mL(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final Object[] f = new Object[29];
   private static final String[] h = new String[29];

   private SM(long var1) {
      var1 = a ^ var1;
      super(
         new QR(
            a<"v">(3572, 821851024331049224L ^ var1),
            List.of(
               new FC(a<"v">(14783, 6061417450932518210L ^ var1), new lR(b<"H">(7001173554310666982L, var1), a<"v">(26472, 2102982932846207890L ^ var1), false)),
               new FC(a<"v">(16059, 1977857959138245188L ^ var1), new lR(b<"H">(7002448940113048449L, var1), null, false)),
               new FC(a<"v">(1692, 327573368584864356L ^ var1), new lR(b<"H">(7001970333664761654L, var1), null, false)),
               new FC(a<"v">(11732, 6305077361710475567L ^ var1), new lR(b<"H">(7002448940113048449L, var1), null, false)),
               new FC(a<"v">(12054, 3123534762462522340L ^ var1), new lR(b<"H">(7002448940113048449L, var1), null, false)),
               new FC(a<"v">(1164, 7150577097474867314L ^ var1), new lR(b<"H">(7001724407650010659L, var1), null, false)),
               new FC(a<"v">(23492, 5277305828052721469L ^ var1), new lR(b<"H">(7001452138142925251L, var1), null, false))
            ),
            List.of()
         ),
         mB.class
      );
   }

   @Override
   public List<_A<?>> y() {
      long var1 = a ^ 27659174624905L;
      return List.of(b<"H">(-3014438928675432255L, var1));
   }

   public boolean w(mB param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/SM.a J
      // 03: ldc2_w 132186649797189
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w -3825842524354432739
      // 0b: lload 3
      // 0c: invokedynamic l (JJ)[Ljava/lang/String; bsm=a/SM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 5
      // 13: iload 2
      // 14: aload 5
      // 16: ifnull 47
      // 19: lookupswitch 49 1 6 29
      // 2c: ldc2_w -3826932988054993625
      // 2f: lload 3
      // 30: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/SM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: athrow
      // 36: aload 1
      // 37: invokevirtual a/mB.h ()Z
      // 3a: goto 47
      // 3d: ldc2_w -3826932988054993625
      // 40: lload 3
      // 41: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/SM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46: athrow
      // 47: goto 5f
      // 4a: aload 0
      // 4b: iload 2
      // 4c: ldc2_w -3826249510725408241
      // 4f: lload 3
      // 50: invokedynamic H (JJ)La/f9; bsm=a/SM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55: ldc2_w -3826764832260445794
      // 58: lload 3
      // 59: invokedynamic Ý (Ljava/lang/Object;ILjava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/SM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e: athrow
      // 5f: ireturn
      // try (8 -> 12): 12 a/Pl
      // try (11 -> 18): 19 a/Pl
   }

   public int M(mB param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/SM.a J
      // 03: ldc2_w 105986586069363
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w -6786370332118001109
      // 0b: lload 3
      // 0c: invokedynamic l (JJ)[Ljava/lang/String; bsm=a/SM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 5
      // 13: iload 2
      // 14: aload 5
      // 16: ifnull 47
      // 19: lookupswitch 49 1 2 29
      // 2c: ldc2_w -6786334317248483823
      // 2f: lload 3
      // 30: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/SM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: athrow
      // 36: aload 1
      // 37: invokevirtual a/mB.B ()I
      // 3a: goto 47
      // 3d: ldc2_w -6786334317248483823
      // 40: lload 3
      // 41: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/SM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46: athrow
      // 47: goto 5f
      // 4a: aload 0
      // 4b: iload 2
      // 4c: ldc2_w -6786450207204927540
      // 4f: lload 3
      // 50: invokedynamic H (JJ)La/f9; bsm=a/SM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55: ldc2_w -6786218799080750424
      // 58: lload 3
      // 59: invokedynamic Ý (Ljava/lang/Object;ILjava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/SM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e: athrow
      // 5f: ireturn
      // try (8 -> 12): 12 a/Pl
      // try (11 -> 18): 19 a/Pl
   }

   public float e(mB var1, int var2) {
      long var3 = a ^ 87182345421459L;

      try {
         switch (var2) {
            case 5:
               return var1.Q();
         }
      } catch (Pl var5) {
         throw b<"l">(var5, 3040554041453503985L, var3);
      }

      throw b<"Ý">(this, var2, b<"H">(3040318955475832121L, var3), 3040684955607517512L, var3);
   }

   public CharSequence W(mB var1, int var2) {
      long var3 = a ^ 11286637481842L;
      long var5 = var3 ^ 119466928776189L;
      long var7 = var3 ^ 66102494794111L;

      try {
         switch (var2) {
            case 1:
               return var1.L(new Object[]{var7});
            case 2:
            default:
               throw b<"Ý">(this, var2, b<"H">(7482319045676414330L, var3), 7481582693241717929L, var3);
            case 3:
               return var1.U(new Object[]{var5});
            case 4:
         }
      } catch (Pl var9) {
         throw b<"l">(var9, 7481449591352109072L, var3);
      }

      return b<"Ý">(var1, 7482403907156275818L, var3);
   }

   public Object b(mB var1, int var2) {
      long var3 = a ^ 34423155609353L;

      try {
         switch (var2) {
            case 0:
               return var1.k();
         }
      } catch (Pl var5) {
         throw b<"l">(var5, -6365723934759163797L, var3);
      }

      throw b<"Ý">(this, var2, b<"H">(-6365551103623816090L, var3), -6365557838893234990L, var3);
   }

   static {
      long var20 = a ^ 127009138468099L;
      long var22 = var20 ^ 109641266857005L;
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
      String var15 = "n\u008aãÎla¿Y\u0083\u008b±¹ö?l \u0010\u0088\u001aÂ\u009aÖý:É\u0094§\u0086\u001e8F\u0099\u0085\u0010¼X×\u0018\u0018üý\u0004hb>JÇ¡\u00155 ²[ÜöfQ1?k(µ\u0019\u0088îï¦Ok\u0086O\u0007\u0088¿VãÚÁ¹:\u00ad\u007f\u0086\u0018_ü''~¬xf<*p\u0083Ë¾\u009f¾\\Xu\u008fÇ~\"k\u0010§ÞÒ¯@/I\u0002á¿©Z \u008c{;\u0018\u0088Dz\u0012²&©ÒBÄ\u0091{\u0005\u0085E\u0091Á©ÿ\u0016Å\b´R";
      int var17 = "n\u008aãÎla¿Y\u0083\u008b±¹ö?l \u0010\u0088\u001aÂ\u009aÖý:É\u0094§\u0086\u001e8F\u0099\u0085\u0010¼X×\u0018\u0018üý\u0004hb>JÇ¡\u00155 ²[ÜöfQ1?k(µ\u0019\u0088îï¦Ok\u0086O\u0007\u0088¿VãÚÁ¹:\u00ad\u007f\u0086\u0018_ü''~¬xf<*p\u0083Ë¾\u009f¾\\Xu\u008fÇ~\"k\u0010§ÞÒ¯@/I\u0002á¿©Z \u008c{;\u0018\u0088Dz\u0012²&©ÒBÄ\u0091{\u0005\u0085E\u0091Á©ÿ\u0016Å\b´R"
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
                     long[] var0 = new long[7];
                     int var4 = 0;
                     String var5 = "Æ\u0013\u008a>E÷Ëö\u0081\u0000°ó\u0002\u008b%ú\u0013 O\u009bïÀV\u001aâ\\\u0002g\u0081V\u009aåÊÞk=â'§\u0011";
                     int var6 = "Æ\u0013\u008a>E÷Ëö\u0081\u0000°ó\u0002\u008b%ú\u0013 O\u009bïÀV\u001aâ\\\u0002g\u0081V\u009aåÊÞk=â'§\u0011".length();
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
                                    r = var0[5];
                                    m = var0[1];
                                    g = var0[4];
                                    P = var0[3];
                                    w = var0[0];
                                    x = var0[6];
                                    e = var0[2];
                                    j = new SM(var22);
                                    return;
                                 }
                                 break;
                              default:
                                 var30[var10001] = var47;
                                 if (var3 < var6) {
                                    continue label36;
                                 }

                                 var5 = "§,XövÂã-ã_¡\u0088\räF\u0000";
                                 var6 = "§,XövÂã-ã_¡\u0088\räF\u0000".length();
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

                  var15 = "ø\u0088MÑÏ\tûí´\u0000£«C\u0019Üd\u0010À\u0017\f\u00027Ðô\u007fØ#¾\u0092\u001a×>V";
                  var17 = "ø\u0088MÑÏ\tûí´\u0000£«C\u0019Üd\u0010À\u0017\f\u00027Ðô\u007fØ#¾\u0092\u001a×>V".length();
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 26068;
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
         throw new RuntimeException("a/SM", var11);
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
         throw new RuntimeException("a/SM" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (h[var4] != null) {
         return var4;
      }

      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 33;
         case 1 -> 17;
         case 2 -> 47;
         case 3 -> 9;
         case 4 -> 24;
         case 5 -> 20;
         case 6 -> 46;
         case 7 -> 21;
         case 8 -> 14;
         case 9 -> 22;
         case 10 -> 10;
         case 11 -> 0;
         case 12 -> 6;
         case 13 -> 60;
         case 14 -> 50;
         case 15 -> 7;
         case 16 -> 57;
         case 17 -> 11;
         case 18 -> 42;
         case 19 -> 25;
         case 20 -> 29;
         case 21 -> 1;
         case 22 -> 18;
         case 23 -> 39;
         case 24 -> 43;
         case 25 -> 59;
         case 26 -> 8;
         case 27 -> 36;
         case 28 -> 27;
         case 29 -> 45;
         case 30 -> 51;
         case 31 -> 23;
         case 32 -> 28;
         case 33 -> 52;
         case 34 -> 49;
         case 35 -> 61;
         case 36 -> 4;
         case 37 -> 41;
         case 38 -> 30;
         case 39 -> 32;
         case 40 -> 63;
         case 41 -> 31;
         case 42 -> 19;
         case 43 -> 34;
         case 44 -> 16;
         case 45 -> 35;
         case 46 -> 37;
         case 47 -> 2;
         case 48 -> 44;
         case 49 -> 38;
         case 50 -> 56;
         case 51 -> 26;
         case 52 -> 5;
         case 53 -> 15;
         case 54 -> 58;
         case 55 -> 55;
         case 56 -> 62;
         case 57 -> 54;
         case 58 -> 40;
         case 59 -> 53;
         case 60 -> 48;
         case 61 -> 12;
         case 62 -> 3;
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

      h[var4] = new String(var13);
      return var4;
   }

   private static void b() {
      f[0] = "\u0003z\u001d\u0005";
      f[1] = "\n2\u000b.";
      f[2] = ">\b\u0016\u00015'5\u0007\u0007NH?&\u0000\u000e\u0007";
      f[3] = "m`\u0018\u0019";
      f[4] = "uA'i";
      f[5] = int.class;
      h[5] = "java/lang/Integer";
      f[6] = "\u001a\u001e\u000ep-#\u0011\u0011\u001f?Q:\u001e\u000b\u0011|f\n\b\u001c\u001daw&\u001f\u0011";
      f[7] = "s[x\u0018";
      f[8] = "}vp\u0017I9\bV{\u0018XvuNh\u001fQ?\u001d";
      f[9] = ".m\u0018b";
      f[10] = "Mda\u001d\u007fcFkpR\u001emM`t\b";
      f[11] = float.class;
      h[11] = "java/lang/Float";
      f[12] = "\b\u001c*\f(\r\u0003\u0013;CE\t\u0003\u000f\u000f\bw\u0014\u0007\u0013?\b";
      f[13] = boolean.class;
      h[13] = "java/lang/Boolean";
      f[14] = "k!\u0018\u001cU\u0016eh\u0018l3xk!\u0018\u001cU\u0016eh\u0018";
      f[15] = "(\u0016qU,K|Tz\u0010\u0016T\u0011\u0012x\u0010n\u0000a\u0010~\u0016):";
      f[16] = "S\u0007\u0005;6W]N\u0005Kt9S\u0007\u0005;6W]N\u0005";
      f[17] = "X\u0011^iUi\u0012\u0012\u0014}*Qb\u0017\u0011pP4\u0013CS{\u0015\u000eYSAyP4Z^T0*>\u0000\u0017TeJb\u0004\u0013H\u0000";
      f[18] = "w\u0000'T\u0010{x\nzGr:IFb\u0005\u001e&vIhX\r";
      f[19] = "yo\u001e;\u000ba3lT/tlCiQ\"\u000e<2=\u0013)K\u0006x-\u0001+\u000e<{ \u0014bt9|5\u00104\u000bf&=\bR";
      f[20] = "\u000f9v\u0017vb\u0001pvg\"\f\u000f9v\u0017vb\u0001pv";
      f[21] = "rK!\u0015(\u00128Hk\u0001W0HMn\f-O9\u0019,\u0007hus\t>\u0005-Op\u0004+LWN5\u0019*\u0006mM8\fc|";
      f[22] = "?q\\i47q4SeZ\u0014\u00033Gr<mq0\u0019j(R";
      f[23] = "L3l;\u0004\u0005BzlK|kL3l;\u0004\u0005Bzl";
      f[24] = "8\r\tqb\fr\u000eCe\u001d\u0014\u0002\u000bFhgQs_\u0004c\"k9O\u0016agQ:B\u0003(\u001dZd\u000f\u001fboWx[E\u0018";
      f[25] = "$\b2Hz\\n\u000bx\\\u0005R\u001e\f)]8Iq\u0007yYx;%^<\u001cwT.\u000e8\\\u0005";
      f[26] = "oN5\u001a\"z%M\u007f\u000e]pUHz\u0003''$\u001c8\bb\u001dn\f*\n''m\u0001?C]\"*\u0013|\u0019=s1\u001c%s";
      f[27] = "l\u00173\u0004m?&\u0014y\u0010\u0012;V\u0013<\u0000k\"l\u00101\u0015\"X4Z-\u001d)6:\u0013-m.!kV \\)#:UA";
      f[28] = "vcX8vpx*XH\u0007\u001evcX8vpx*X";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(h[var4], false, SM.class.getClassLoader());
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
            var12 = f(732456049620909L, 0L);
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
            f[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(732456049620909L, 0L);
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
            var23 = f(732456049620909L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 234 && var8 != 245 && var8 != 'H' && var8 != 203) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 221) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'l') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 234) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 245) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'H') {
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
         throw new RuntimeException("a/SM" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
