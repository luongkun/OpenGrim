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

public class S0 extends _A<CEn> {
   public static final S0 r;
   public static final long S;
   public static final long p;
   public static final long w;
   public static final long W;
   public static final long u;
   public static final long k;
   private static final long a = odd.XK(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[27];
   private static final String[] f = new String[27];

   private S0(long var1) {
      var1 = a ^ var1;
      super(
         new QR(
            a<"n">(30766, 4547831861148204077L ^ var1),
            List.of(
               new FC(a<"n">(30265, 229620717524857406L ^ var1), new lR(b<"º">(1586703848974030676L, var1), null, false)),
               new FC(a<"n">(32650, 6293779824900782984L ^ var1), new lR(b<"º">(1586674301669460438L, var1), null, false)),
               new FC(a<"n">(1061, 5763412291542499364L ^ var1), new lR(b<"º">(1587434464298107019L, var1), a<"n">(12376, 5494517590756488285L ^ var1), false)),
               new FC(a<"n">(27269, 6651097225330503297L ^ var1), new lR(b<"º">(1585919918319006666L, var1), null, false)),
               new FC(a<"n">(21488, 5129813746835855344L ^ var1), new lR(b<"º">(1586703848974030676L, var1), null, false)),
               new FC(a<"n">(26244, 1221983168404857474L ^ var1), new lR(b<"º">(1586703848974030676L, var1), null, false))
            ),
            List.of()
         ),
         CEn.class
      );
   }

   @Override
   public List<_A<?>> y() {
      long var1 = a ^ 27241331414802L;
      return List.of(b<"º">(-3014424759948909663L, var1));
   }

   public boolean O(CEn param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/S0.a J
      // 03: ldc2_w 137406017050620
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w 1640765027601864680
      // 0b: lload 3
      // 0c: invokedynamic M (JJ)[La/AY; bsm=a/S0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 5
      // 13: iload 2
      // 14: aload 5
      // 16: ifnull 5b
      // 19: lookupswitch 91 3 0 45 4 69 5 80
      // 3c: ldc2_w 1640445508655601770
      // 3f: lload 3
      // 40: invokedynamic M (Ljava/lang/Object;JJ)La/Pl; bsm=a/S0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45: athrow
      // 46: aload 1
      // 47: bipush 0
      // 48: anewarray 127
      // 4b: invokevirtual a/CEn.b ([Ljava/lang/Object;)Z
      // 4e: goto 5b
      // 51: ldc2_w 1640445508655601770
      // 54: lload 3
      // 55: invokedynamic M (Ljava/lang/Object;JJ)La/Pl; bsm=a/S0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a: athrow
      // 5b: goto 89
      // 5e: aload 1
      // 5f: bipush 0
      // 60: anewarray 127
      // 63: invokevirtual a/CEn.h ([Ljava/lang/Object;)Z
      // 66: goto 89
      // 69: aload 1
      // 6a: bipush 0
      // 6b: anewarray 127
      // 6e: invokevirtual a/CEn.t ([Ljava/lang/Object;)Z
      // 71: goto 89
      // 74: aload 0
      // 75: iload 2
      // 76: ldc2_w 1640563581450622869
      // 79: lload 3
      // 7a: invokedynamic º (JJ)La/f9; bsm=a/S0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7f: ldc2_w 1640340330700430145
      // 82: lload 3
      // 83: invokedynamic ¢ (Ljava/lang/Object;ILjava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/S0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 88: athrow
      // 89: ireturn
      // try (8 -> 12): 12 a/Pl
      // try (11 -> 20): 21 a/Pl
   }

   public int b(CEn param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/S0.a J
      // 03: ldc2_w 125544384524986
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w 8323538110364299950
      // 0b: lload 3
      // 0c: invokedynamic M (JJ)[La/AY; bsm=a/S0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 5
      // 13: iload 2
      // 14: aload 5
      // 16: ifnull 47
      // 19: lookupswitch 49 1 1 29
      // 2c: ldc2_w 8323222386005130540
      // 2f: lload 3
      // 30: invokedynamic M (Ljava/lang/Object;JJ)La/Pl; bsm=a/S0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: athrow
      // 36: aload 1
      // 37: invokevirtual a/CEn.A ()I
      // 3a: goto 47
      // 3d: ldc2_w 8323222386005130540
      // 40: lload 3
      // 41: invokedynamic M (Ljava/lang/Object;JJ)La/Pl; bsm=a/S0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46: athrow
      // 47: goto 5f
      // 4a: aload 0
      // 4b: iload 2
      // 4c: ldc2_w 8323664026135538769
      // 4f: lload 3
      // 50: invokedynamic º (JJ)La/f9; bsm=a/S0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55: ldc2_w 8324242012752723463
      // 58: lload 3
      // 59: invokedynamic ¢ (Ljava/lang/Object;ILjava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/S0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e: athrow
      // 5f: ireturn
      // try (8 -> 12): 12 a/Pl
      // try (11 -> 18): 19 a/Pl
   }

   public float j(CEn var1, int var2) {
      long var3 = a ^ 78213629460290L;
      throw b<"¢">(this, var2, b<"º">(-4720904073713748141L, var3), -4720455146857106433L, var3);
   }

   public CharSequence F(CEn var1, int var2) {
      long var3 = a ^ 11453021150586L;

      try {
         switch (var2) {
            case 3:
               return var1.f(new Object[0]);
         }
      } catch (Pl var5) {
         throw b<"M">(var5, -2575356478896827668L, var3);
      }

      throw b<"¢">(this, var2, b<"º">(-2574565792182945395L, var3), -2574407220620783161L, var3);
   }

   public Object Y(CEn var1, int var2) {
      long var3 = a ^ 5077752301864L;

      try {
         switch (var2) {
            case 2:
               return var1.V(new Object[0]);
         }
      } catch (Pl var5) {
         throw b<"M">(var5, 5192773626214221502L, var3);
      }

      throw b<"¢">(this, var2, b<"º">(5193391470989794974L, var3), 5194850154215900565L, var3);
   }

   static {
      long var20 = a ^ 71411630069216L;
      long var22 = var20 ^ 129133467976673L;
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
      String var15 = "é\u008b5{óî\u0082èqù|,v·\u0010ó\u0018Æ\u0092c\u0094\u0093}Ì/h¿}\u0010þ\u0092\u0013àk¶]P\u001aÈûË H¼\u0003XÁ\u007f\u008a\u0014\u000btÕ6(þI@fëÌ¡\u0093ï\u0000àá+\u001dôÎ¬\u0014\u009c\u0010?þ\u0004Å=º\u001aÎÅ%\u0003gQ¤]¬\u0010ýê·íeåu\u0001,°\u0099ü¢\u0006Ú\u0085\u0010\u000bSÑ#Gðz\u0005ÎvïØò\u0016ìh";
      int var17 = "é\u008b5{óî\u0082èqù|,v·\u0010ó\u0018Æ\u0092c\u0094\u0093}Ì/h¿}\u0010þ\u0092\u0013àk¶]P\u001aÈûË H¼\u0003XÁ\u007f\u008a\u0014\u000btÕ6(þI@fëÌ¡\u0093ï\u0000àá+\u001dôÎ¬\u0014\u009c\u0010?þ\u0004Å=º\u001aÎÅ%\u0003gQ¤]¬\u0010ýê·íeåu\u0001,°\u0099ü¢\u0006Ú\u0085\u0010\u000bSÑ#Gðz\u0005ÎvïØò\u0016ìh"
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
                     String var5 = "\u001dEI\u0080%û\u00825i>sf?\u008a\u008bg\u001d®hªÀ Ò\f÷c\u001d\"ÿJ\t\u0019";
                     int var6 = "\u001dEI\u0080%û\u00825i>sf?\u008a\u008bg\u001d®hªÀ Ò\f÷c\u001d\"ÿJ\t\u0019".length();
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
                                    p = var0[2];
                                    w = var0[0];
                                    W = var0[4];
                                    k = var0[3];
                                    S = var0[5];
                                    u = var0[1];
                                    r = new S0(var22);
                                    return;
                                 }
                                 break;
                              default:
                                 var30[var10001] = var47;
                                 if (var3 < var6) {
                                    continue label36;
                                 }

                                 var5 = "I¡ùÒ\u0095ÑÑ»ÏsZòrP²\u009b";
                                 var6 = "I¡ùÒ\u0095ÑÑ»ÏsZòrP²\u009b".length();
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

                  var15 = "Fþ%ÏAº\u0089\u0080M¡G£$\u0004Û\\ a\tË^Ü(Hè\u000eÄa\u0093ÔÙÍ5LdtsV\u0095¯wa;\u0097e}ô£$";
                  var17 = "Fþ%ÏAº\u0089\u0080M¡G£$\u0004Û\\ a\tË^Ü(Hè\u000eÄa\u0093ÔÙÍ5LdtsV\u0095¯wa;\u0097e}ô£$".length();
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 20997;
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
         throw new RuntimeException("a/S0", var11);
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
         throw new RuntimeException("a/S0" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 29;
         case 1 -> 34;
         case 2 -> 42;
         case 3 -> 0;
         case 4 -> 46;
         case 5 -> 36;
         case 6 -> 56;
         case 7 -> 20;
         case 8 -> 43;
         case 9 -> 16;
         case 10 -> 3;
         case 11 -> 25;
         case 12 -> 38;
         case 13 -> 17;
         case 14 -> 27;
         case 15 -> 50;
         case 16 -> 23;
         case 17 -> 51;
         case 18 -> 45;
         case 19 -> 60;
         case 20 -> 37;
         case 21 -> 12;
         case 22 -> 15;
         case 23 -> 57;
         case 24 -> 35;
         case 25 -> 47;
         case 26 -> 55;
         case 27 -> 61;
         case 28 -> 48;
         case 29 -> 18;
         case 30 -> 10;
         case 31 -> 63;
         case 32 -> 54;
         case 33 -> 53;
         case 34 -> 28;
         case 35 -> 7;
         case 36 -> 22;
         case 37 -> 39;
         case 38 -> 14;
         case 39 -> 40;
         case 40 -> 41;
         case 41 -> 4;
         case 42 -> 21;
         case 43 -> 31;
         case 44 -> 6;
         case 45 -> 30;
         case 46 -> 33;
         case 47 -> 8;
         case 48 -> 44;
         case 49 -> 1;
         case 50 -> 26;
         case 51 -> 13;
         case 52 -> 32;
         case 53 -> 2;
         case 54 -> 62;
         case 55 -> 11;
         case 56 -> 19;
         case 57 -> 9;
         case 58 -> 52;
         case 59 -> 59;
         case 60 -> 58;
         case 61 -> 49;
         case 62 -> 24;
         default -> 5;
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
      e[0] = "gT]?";
      e[1] = int.class;
      f[1] = "java/lang/Integer";
      e[2] = "\u001b3.h";
      e[3] = "C\u0006+7:NH\t:xFWG\u00134;qgQ\u00048&`KF\t";
      e[4] = "\u0017+;e";
      e[5] = "4\u00018Y";
      e[6] = "g\u0004?.N";
      e[7] = "9b/Z\u0000~2m>\u0015mz2q\n^_g6m:^";
      e[8] = "\u001b]ct";
      e[9] = "lN\u0012Vqs\f";
      e[10] = "\u0018jS\u007f{\u0013\u0013eB0\u001a\u001d\u0018nFj";
      e[11] = boolean.class;
      f[11] = "java/lang/Boolean";
      e[12] = float.class;
      f[12] = "java/lang/Float";
      e[13] = "hum\u0011np7as\\\u0014IQ=sO%n5bgQh";
      e[14] = "=Ixl7Q?_)V\u0012h=Qj6h\u0013j\fm1U\u0013;Nz1l\u00050]\u0016i+So\u000ezm5\r{3";
      e[15] = "d\re\u001e\u0000af\u001b4$\u0001X#MvH\u0005a5Fe$[)7Fq@\u0004=)\u000b\u000b\u001e\u000e6(\tlN\u0019;7w";
      e[16] = "\u007f)%`\u001bP =;-aMFa;>PN\">/ \u001d";
      e[17] = "<\\1C{/>J`yp\u0016;\u001b!\u0001$|=E2\u0017\u0019-=X'Ds+cK1y";
      e[18] = "0\n#\u000f\u000bhk\r:Ho{\f\nt\u0019\u0012ggQs\u0000U";
      e[19] = "xIF\u0003C?z_\u00179p\u0006xQTY\u001c}/\fS^!}~ND^\u0018ku](\u0006Ab:\t\u0015R\u0018=u3";
      e[20] = "\u0005Nqn\u0016j\u0007X T\u001eS\u0005Vc4I(R\u000bd3t(\u0003Is3M>\bZ\u001f/N.US&9E=9";
      e[21] = "S7shHrP2{rxtnsaf\u0019d\u00122sb\u0014\u001e";
      e[22] = "!2\u001cT\u0018i~&\u0002\u0019bb\u0018z\u0002\nSw|%\u0016\u0014\u001e";
      e[23] = "\u0000?E\u0000WQ_+[M-v9w[^\u001cO](O@Q";
      e[24] = "\u0017)\u000fJ{\u001b\u0015?^pW\"\u00171\u001d\u0010$Y@l\u001a\u0017\u0019Y\u0011.\r\u0017 O\u001a=aM\"LSbQ\u0011}\u0013\u0013S";
      e[25] = "\fCT}o\u0005\u000eU\u0005Go<\f[F'0G[\u0006A \rG\nDV 4Q\u0001W:wmE]K\u0002xu\u0006\u000e9";
      e[26] = "\u0013c\\\u0014\n9LwBYp\u0017*+BJA'NtVT\f";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4], false, S0.class.getClassLoader());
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
            var12 = f(760591822695813L, 0L);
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
            var23 = f(760591822695813L, 0L);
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
            var23 = f(760591822695813L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 250 && var8 != 'r' && var8 != 186 && var8 != 230) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)e[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 162) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'M') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)e[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 250) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'r') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 186) {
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
         throw new RuntimeException("a/S0" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
