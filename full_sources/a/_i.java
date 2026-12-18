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

public class _i extends _A<lw> {
   public static final _i O;
   public static final long a;
   public static final long H;
   public static final long r;
   public static final long J;
   private static final long b = odd.vJ(MethodHandles.lookup().lookupClass());
   private static final String[] c;
   private static final ConcurrentMap d;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[28];
   private static final String[] g = new String[28];

   private _i(long var1, short var3) {
      long var4 = (var1 << 16 | (long)var3 << 48 >>> 48) ^ b;
      super(
         new QR(
            a<"s">(12923, 2472133755768610697L ^ var4),
            List.of(
               new FC(a<"s">(2883, 7945171469878765236L ^ var4), new lR(b<"ÿ">(-6902071878148144154L, var4), a<"s">(19261, 7724593862818260686L ^ var4), false)),
               new FC(a<"s">(14003, 6720734108521438023L ^ var4), new lR(b<"ÿ">(-6902503153383143820L, var4), null, false)),
               new FC(a<"s">(24926, 7577900365087067304L ^ var4), new lR(b<"ÿ">(-6902503153383143820L, var4), null, false)),
               new FC(a<"s">(9930, 8520650868624886591L ^ var4), new lR(b<"ÿ">(-6901935219180937031L, var4), null, false))
            ),
            List.of()
         ),
         lw.class
      );
   }

   @Override
   public List<_A<?>> y() {
      long var1 = b ^ 80602001519531L;
      return List.of(b<"ÿ">(-3014504525947299559L, var1));
   }

   public boolean K(lw param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/_i.b J
      // 03: ldc2_w 116627442043611
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w -1199984780020175672
      // 0b: lload 3
      // 0c: invokedynamic B (JJ)[Ljava/lang/String; bsm=a/_i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 5
      // 13: iload 2
      // 14: aload 5
      // 16: ifnull 47
      // 19: lookupswitch 49 1 3 29
      // 2c: ldc2_w -1198554852270948442
      // 2f: lload 3
      // 30: invokedynamic B (Ljava/lang/Object;JJ)La/Pl; bsm=a/_i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: athrow
      // 36: aload 1
      // 37: invokevirtual a/lw.DS ()Z
      // 3a: goto 47
      // 3d: ldc2_w -1198554852270948442
      // 40: lload 3
      // 41: invokedynamic B (Ljava/lang/Object;JJ)La/Pl; bsm=a/_i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46: athrow
      // 47: goto 5f
      // 4a: aload 0
      // 4b: iload 2
      // 4c: ldc2_w -1199588078618791980
      // 4f: lload 3
      // 50: invokedynamic ÿ (JJ)La/f9; bsm=a/_i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55: ldc2_w -1199376387863994676
      // 58: lload 3
      // 59: invokedynamic f (Ljava/lang/Object;ILjava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/_i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e: athrow
      // 5f: ireturn
      // try (8 -> 12): 12 a/Pl
      // try (11 -> 18): 19 a/Pl
   }

   public int a(lw param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/_i.b J
      // 03: ldc2_w 69488741387976
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w -1491930548384585509
      // 0b: lload 3
      // 0c: invokedynamic B (JJ)[Ljava/lang/String; bsm=a/_i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 5
      // 13: iload 2
      // 14: aload 5
      // 16: ifnull 4f
      // 19: lookupswitch 64 2 1 37 2 57
      // 34: ldc2_w -1491054765924172875
      // 37: lload 3
      // 38: invokedynamic B (Ljava/lang/Object;JJ)La/Pl; bsm=a/_i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d: athrow
      // 3e: aload 1
      // 3f: invokevirtual a/lw.HP ()I
      // 42: goto 4f
      // 45: ldc2_w -1491054765924172875
      // 48: lload 3
      // 49: invokedynamic B (Ljava/lang/Object;JJ)La/Pl; bsm=a/_i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e: athrow
      // 4f: goto 6e
      // 52: aload 1
      // 53: invokevirtual a/lw.H1 ()I
      // 56: goto 6e
      // 59: aload 0
      // 5a: iload 2
      // 5b: ldc2_w -1491986351589962486
      // 5e: lload 3
      // 5f: invokedynamic ÿ (JJ)La/f9; bsm=a/_i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 64: ldc2_w -1492485163255457057
      // 67: lload 3
      // 68: invokedynamic f (Ljava/lang/Object;ILjava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/_i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6d: athrow
      // 6e: ireturn
      // try (8 -> 12): 12 a/Pl
      // try (11 -> 18): 19 a/Pl
   }

   public float d(lw var1, int var2) {
      long var3 = b ^ 62486204097967L;
      throw b<"f">(this, var2, b<"ÿ">(4625058988591124081L, var3), 4624817766646329784L, var3);
   }

   public CharSequence E(lw var1, int var2) {
      long var3 = b ^ 19654593149750L;
      throw b<"f">(this, var2, b<"ÿ">(2211519356670854474L, var3), 2213394378815958817L, var3);
   }

   public Object T(lw var1, int var2) {
      long var3 = b ^ 138126584000055L;

      try {
         switch (var2) {
            case 0:
               return var1.xF();
         }
      } catch (Pl var5) {
         throw b<"B">(var5, -3768959816007312566L, var3);
      }

      throw b<"f">(this, var2, b<"ÿ">(-3768215043217942403L, var3), -3767575317601306080L, var3);
   }

   static {
      long var20 = b ^ 102793406681572L;
      long var22 = (var20 ^ 22267958800855L) >>> 16;
      int var24 = (int)((var20 ^ 22267958800855L) << 48 >>> 48);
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
      String var15 = "@Èo\u001fÊ¬Ô3Ðd\u0015Xâáv\u000b\u0010)\u001a[\u009cãÂÝÔ;ß\u0094ºé5]3\u001083\ro\u0086Ã1*Ô`£Dëú´È\u0010\u0006.ªÝ\u0016)\u0015\u0095Þ=ïI×·ÿ½";
      int var17 = "@Èo\u001fÊ¬Ô3Ðd\u0015Xâáv\u000b\u0010)\u001a[\u009cãÂÝÔ;ß\u0094ºé5]3\u001083\ro\u0086Ã1*Ô`£Dëú´È\u0010\u0006.ªÝ\u0016)\u0015\u0095Þ=ïI×·ÿ½"
         .length();
      char var14 = 16;
      int var27 = -1;

      label54:
      while (true) {
         String var28 = var15.substring(++var27, var27 + var14);
         int var10001 = -1;

         while (true) {
            byte[] var19 = var11.doFinal(var28.getBytes("ISO-8859-1"));
            String var39 = a(var19).intern();
            switch (var10001) {
               case 0:
                  var18[var16++] = var39;
                  if ((var27 += var14) >= var17) {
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
                     long[] var0 = new long[4];
                     int var4 = 0;
                     String var5 = "À¶\b2eþ\u0087\u007fS\u00079³XÚ¯4";
                     int var6 = "À¶\b2eþ\u0087\u007fS\u00079³XÚ¯4".length();
                     byte var3 = 0;

                     label36:
                     while (true) {
                        var10001 = var3;
                        var3 += 8;
                        byte[] var7 = var5.substring(var10001, var3).getBytes("ISO-8859-1");
                        long[] var31 = var0;
                        var10001 = var4++;
                        long var43 = (var7[0] & 255L) << 56
                           | (var7[1] & 255L) << 48
                           | (var7[2] & 255L) << 40
                           | (var7[3] & 255L) << 32
                           | (var7[4] & 255L) << 24
                           | (var7[5] & 255L) << 16
                           | (var7[6] & 255L) << 8
                           | var7[7] & 255L;
                        byte var46 = -1;

                        while (true) {
                           long var8 = var43;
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
                           long var48 = (var10[0] & 255L) << 56
                              | (var10[1] & 255L) << 48
                              | (var10[2] & 255L) << 40
                              | (var10[3] & 255L) << 32
                              | (var10[4] & 255L) << 24
                              | (var10[5] & 255L) << 16
                              | (var10[6] & 255L) << 8
                              | var10[7] & 255L;
                           switch (var46) {
                              case 0:
                                 var31[var10001] = var48;
                                 if (var3 >= var6) {
                                    J = var0[0];
                                    H = var0[2];
                                    r = var0[3];
                                    a = var0[1];
                                    O = new _i(var22, (short)var24);
                                    return;
                                 }
                                 break;
                              default:
                                 var31[var10001] = var48;
                                 if (var3 < var6) {
                                    continue label36;
                                 }

                                 var5 = "!\u001cû¢F\u008a\u001a?éøï²ìo¯\f";
                                 var6 = "!\u001cû¢F\u008a\u001a?éøï²ìo¯\f".length();
                                 var3 = 0;
                           }

                           byte var37 = var3;
                           var3 += 8;
                           var7 = var5.substring(var37, var3).getBytes("ISO-8859-1");
                           var31 = var0;
                           var10001 = var4++;
                           var43 = (var7[0] & 255L) << 56
                              | (var7[1] & 255L) << 48
                              | (var7[2] & 255L) << 40
                              | (var7[3] & 255L) << 32
                              | (var7[4] & 255L) << 24
                              | (var7[5] & 255L) << 16
                              | (var7[6] & 255L) << 8
                              | var7[7] & 255L;
                           var46 = 0;
                        }
                     }
                  }

                  var14 = var15.charAt(var27);
                  break;
               default:
                  var18[var16++] = var39;
                  if ((var27 += var14) < var17) {
                     var14 = var15.charAt(var27);
                     continue label54;
                  }

                  var15 = "\u007fþç\u008e\b\nN\u009d\u009cý¶$p1÷r£tÂ\u000bp³²Û\u0018äÊØTyÅ\f\u0091<\u0081&$\u0017 ¬ílCðØ0y\u00844";
                  var17 = "\u007fþç\u008e\b\nN\u009d\u009cý¶$p1÷r£tÂ\u000bp³²Û\u0018äÊØTyÅ\f\u0091<\u0081&$\u0017 ¬ílCðØ0y\u00844".length();
                  var14 = 24;
                  var27 = -1;
            }

            var28 = var15.substring(++var27, var27 + var14);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 3524;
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
         throw new RuntimeException("a/_i", var11);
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
         throw new RuntimeException("a/_i" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 22;
         case 1 -> 26;
         case 2 -> 59;
         case 3 -> 20;
         case 4 -> 29;
         case 5 -> 3;
         case 6 -> 49;
         case 7 -> 38;
         case 8 -> 32;
         case 9 -> 30;
         case 10 -> 36;
         case 11 -> 33;
         case 12 -> 10;
         case 13 -> 55;
         case 14 -> 24;
         case 15 -> 53;
         case 16 -> 4;
         case 17 -> 56;
         case 18 -> 42;
         case 19 -> 58;
         case 20 -> 39;
         case 21 -> 7;
         case 22 -> 41;
         case 23 -> 23;
         case 24 -> 11;
         case 25 -> 47;
         case 26 -> 9;
         case 27 -> 40;
         case 28 -> 16;
         case 29 -> 63;
         case 30 -> 6;
         case 31 -> 2;
         case 32 -> 5;
         case 33 -> 57;
         case 34 -> 19;
         case 35 -> 8;
         case 36 -> 61;
         case 37 -> 31;
         case 38 -> 51;
         case 39 -> 62;
         case 40 -> 50;
         case 41 -> 18;
         case 42 -> 25;
         case 43 -> 34;
         case 44 -> 21;
         case 45 -> 13;
         case 46 -> 14;
         case 47 -> 35;
         case 48 -> 43;
         case 49 -> 28;
         case 50 -> 46;
         case 51 -> 44;
         case 52 -> 60;
         case 53 -> 27;
         case 54 -> 15;
         case 55 -> 17;
         case 56 -> 52;
         case 57 -> 12;
         case 58 -> 0;
         case 59 -> 54;
         case 60 -> 37;
         case 61 -> 1;
         case 62 -> 48;
         default -> 45;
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
      f[0] = "hl\u001b5";
      f[1] = "HMc\u001a";
      f[2] = int.class;
      g[2] = "java/lang/Integer";
      f[3] = "f-!u";
      f[4] = "E<\u0016z";
      f[5] = "K\u001d\f<g|@\u0012\u001ds\u001beO\b\u00130,UY\u001f\u001f-=yN\u0012";
      f[6] = boolean.class;
      g[6] = "java/lang/Boolean";
      f[7] = "\u0018\u000fiL\bZ\u0013\u0000x\u0003iT\u0018\u000b|Y";
      f[8] = "\u007fU\u0002f";
      f[9] = "t\u0013hy";
      f[10] = "i`\u0010\u001e\u0003Y\u001c@\u001b\u0011\u0012\u0016aX\b\u0016\u001b_\t";
      f[11] = float.class;
      g[11] = "java/lang/Float";
      f[12] = "e@=\u001a\u0019vnO,UtrnS\u0018\u001eFojO(\u001e";
      f[13] = ":\u000eO<P\u0000c\u001e\u0014_]~)\u0016\r1N\u0014jEI_\r\u0018%E\u001fnUGj\u0014ufR\u0000a\u0015D>\rO0\u007f";
      f[14] = "G\u0001J>\u001dxB\u000bA\"v\u0015|\nJp\b#L\u000f@{\u0014";
      f[15] = "X/\u001d\"\u001d>\u0001?FA\u0010@\u0003=^~\u001a:\u0005>\u001a*yzZ'\u0018\"\u0003|YcLA";
      f[16] = "tA\u0019`\u0003QqK\u0012|h\u0018OJ\u0019.\u0016\n\u007fO\u0013%\n";
      f[17] = "B,=>EvO):1~G\u007fo*4\u001d<\u000eb/3\u0012";
      f[18] = "0]^HS\u0013iM\u0005+tm#E\u001cEM\u0007`\u0016X+\u000e\u000b/\u0016\u000e\u001aVT`Gd\u0017V\u000e0U\u0018WK\u0010a,";
      f[19] = "x\u001bxbA*!\u000b#\u0001FT \f<;OexSsj%o)Z<j\u0015j#Q \u0001\u001e2dS)z\u0015$|\u0004B";
      f[20] = "3m8)H\u0012j}cJ@l uz$V\u0006c&>J\u0015\n,&h{MUcw\u0002uS\tj$}*\u0014\u000b>\u001c";
      f[21] = "j('J(X38|)\u0001&y0eG6L:c!)u@ucw\u0018-\u001f:2\u001d\u0019-\u001dm6fV,\u001f0Y";
      f[22] = "\u001cr\u0001;v\u001b\u0019x\n'\u001d@'y\u0001uc@\u0017|\u000b~\u007f";
      f[23] = "~\u0014I+\r\u0015{\u001eB7fJE\u001fIe\u0018Nu\u001aCn\u0004";
      f[24] = "F\u0006EbK\u001bC\fN~ h}\rE,^@M\bO'B";
      f[25] = "6\u0011<KNeo\u0001g(v\u001b%\t~FPqfZ:(\u0013})Zl\u0019K\"f\u000b\u0006\u0015Kw=\u0010gTTpl`";
      f[26] = "c\u001fN<\t*f\u0015E bPX\u0014Nr\u001cqh\u0011Dy\u0000";
      f[27] = "`X\\w\u0003\u0015%\n_<d6^\fZ:\u001aO>]V;Zs";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, _i.class.getClassLoader());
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
            var12 = f(559624467425763L, 0L);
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
            var23 = f(559624467425763L, 0L);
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
            var23 = f(559624467425763L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 230 && var8 != 'Y' && var8 != 255 && var8 != 252) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'f') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'B') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 230) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'Y') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 255) {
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
         throw new RuntimeException("a/_i" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
