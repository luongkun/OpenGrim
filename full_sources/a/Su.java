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

public class Su extends _A<yK> {
   public static final Su l;
   public static final long N;
   public static final long M;
   public static final long m;
   private static final long a = odd.kL(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[27];
   private static final String[] f = new String[27];

   private Su(char var1, int var2, char var3) {
      long var4 = ((long)var1 << 48 | (long)var2 << 32 >>> 16 | (long)var3 << 48 >>> 48) ^ a;
      super(
         new QR(
            a<"s">(28584, 4329925831645988569L ^ var4),
            List.of(
               new FC(a<"s">(9670, 3870858899039112374L ^ var4), new lR(b<"U">(-2947231399874629311L, var4), a<"s">(6960, 4679007087374561859L ^ var4), false)),
               new FC(a<"s">(16332, 8404730835435083454L ^ var4), new lR(b<"U">(-2947004906831195931L, var4), null, false)),
               new FC(a<"s">(19197, 8442743108826997642L ^ var4), new lR(b<"U">(-2946324484978205410L, var4), null, false))
            ),
            List.of()
         ),
         yK.class
      );
   }

   @Override
   public List<_A<?>> y() {
      long var1 = a ^ 123874901229942L;
      return List.of(b<"U">(-3014518237759320936L, var1));
   }

   public boolean V(yK param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Su.a J
      // 03: ldc2_w 102370258888955
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w 9198239031052330593
      // 0b: lload 3
      // 0c: invokedynamic u (JJ)[Ljava/lang/String; bsm=a/Su.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 5
      // 13: iload 2
      // 14: aload 5
      // 16: ifnull 47
      // 19: lookupswitch 49 1 2 29
      // 2c: ldc2_w 9197943440468460819
      // 2f: lload 3
      // 30: invokedynamic u (Ljava/lang/Object;JJ)La/Pl; bsm=a/Su.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: athrow
      // 36: aload 1
      // 37: invokevirtual a/yK.W ()Z
      // 3a: goto 47
      // 3d: ldc2_w 9197943440468460819
      // 40: lload 3
      // 41: invokedynamic u (Ljava/lang/Object;JJ)La/Pl; bsm=a/Su.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46: athrow
      // 47: goto 5f
      // 4a: aload 0
      // 4b: iload 2
      // 4c: ldc2_w 9196615797989455266
      // 4f: lload 3
      // 50: invokedynamic U (JJ)La/f9; bsm=a/Su.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55: ldc2_w 9198548586045486529
      // 58: lload 3
      // 59: invokedynamic À (Ljava/lang/Object;ILjava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/Su.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e: athrow
      // 5f: ireturn
      // try (8 -> 12): 12 a/Pl
      // try (11 -> 18): 19 a/Pl
   }

   public int q(yK param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Su.a J
      // 03: ldc2_w 99127096827986
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w 3967586159027007176
      // 0b: lload 3
      // 0c: invokedynamic u (JJ)[Ljava/lang/String; bsm=a/Su.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 5
      // 13: iload 2
      // 14: aload 5
      // 16: ifnull 47
      // 19: lookupswitch 49 1 1 29
      // 2c: ldc2_w 3966738811577142714
      // 2f: lload 3
      // 30: invokedynamic u (Ljava/lang/Object;JJ)La/Pl; bsm=a/Su.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: athrow
      // 36: aload 1
      // 37: invokevirtual a/yK.D ()I
      // 3a: goto 47
      // 3d: ldc2_w 3966738811577142714
      // 40: lload 3
      // 41: invokedynamic u (Ljava/lang/Object;JJ)La/Pl; bsm=a/Su.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46: athrow
      // 47: goto 5f
      // 4a: aload 0
      // 4b: iload 2
      // 4c: ldc2_w 3967488416103182576
      // 4f: lload 3
      // 50: invokedynamic U (JJ)La/f9; bsm=a/Su.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55: ldc2_w 3967328287535398248
      // 58: lload 3
      // 59: invokedynamic À (Ljava/lang/Object;ILjava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/Su.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e: athrow
      // 5f: ireturn
      // try (8 -> 12): 12 a/Pl
      // try (11 -> 18): 19 a/Pl
   }

   public float R(yK var1, int var2) {
      long var3 = a ^ 24478254992434L;
      throw b<"À">(this, var2, b<"U">(6588582390792209438L, var3), 6588348897288163592L, var3);
   }

   public CharSequence o(yK var1, int var2) {
      long var3 = a ^ 136173913201068L;
      throw b<"À">(this, var2, b<"U">(-8144835646800553812L, var3), -8146754507247041386L, var3);
   }

   public Object o(yK var1, int var2) {
      long var3 = a ^ 74785347752248L;

      try {
         switch (var2) {
            case 0:
               return var1.C();
         }
      } catch (Pl var5) {
         throw b<"u">(var5, -8762120530074714928L, var3);
      }

      throw b<"À">(this, var2, b<"U">(-8762261476664008642L, var3), -8762643485043635198L, var3);
   }

   static {
      long var20 = a ^ 127021223700826L;
      long var10001 = var20 ^ 29676139920965L;
      int var22 = (int)((var20 ^ 29676139920965L) >>> 48);
      int var23 = (int)((var20 ^ 29676139920965L) << 16 >>> 32);
      int var24 = (int)(var10001 << 48 >>> 48);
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
      String var15 = "w¯\u0007\u0005crS1l`\u00ad\u0080\u0004\u00adÈp\u00102Ð\u0090z\u0011ãÐÜ¸\u000eÇ\u000bkaøb\u0018é\u0000í\u001c`Z\u0010\u009eé\u0010ß¨AÔæ¼Ö~<Íóh÷\u0099";
      int var17 = "w¯\u0007\u0005crS1l`\u00ad\u0080\u0004\u00adÈp\u00102Ð\u0090z\u0011ãÐÜ¸\u000eÇ\u000bkaøb\u0018é\u0000í\u001c`Z\u0010\u009eé\u0010ß¨AÔæ¼Ö~<Íóh÷\u0099"
         .length();
      char var14 = 16;
      int var26 = -1;

      label45:
      while (true) {
         String var27 = var15.substring(++var26, var26 + var14);
         byte var30 = -1;

         while (true) {
            byte[] var19 = var11.doFinal(var27.getBytes("ISO-8859-1"));
            String var37 = a(var19).intern();
            switch (var30) {
               case 0:
                  var18[var16++] = var37;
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
                     long[] var0 = new long[3];
                     int var4 = 0;
                     String var5 = ",$\u009b:B\u00984âµ³\u0017è¶@-·°x_h¦Ô\u0099è";
                     int var6 = ",$\u009b:B\u00984âµ³\u0017è¶@-·°x_h¦Ô\u0099è".length();
                     byte var3 = 0;

                     do {
                        byte var34 = var3;
                        var3 += 8;
                        byte[] var7 = var5.substring(var34, var3).getBytes("ISO-8859-1");
                        int var35 = var4++;
                        long var8 = (var7[0] & 255L) << 56
                           | (var7[1] & 255L) << 48
                           | (var7[2] & 255L) << 40
                           | (var7[3] & 255L) << 32
                           | (var7[4] & 255L) << 24
                           | (var7[5] & 255L) << 16
                           | (var7[6] & 255L) << 8
                           | var7[7] & 255L;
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
                        long var10004 = (var10[0] & 255L) << 56
                           | (var10[1] & 255L) << 48
                           | (var10[2] & 255L) << 40
                           | (var10[3] & 255L) << 32
                           | (var10[4] & 255L) << 24
                           | (var10[5] & 255L) << 16
                           | (var10[6] & 255L) << 8
                           | var10[7] & 255L;
                        byte var42 = -1;
                        var0[var35] = var10004;
                     } while (var3 < var6);

                     M = var0[1];
                     m = var0[2];
                     N = var0[0];
                     l = new Su((char)var22, var23, (char)var24);
                     return;
                  }

                  var14 = var15.charAt(var26);
                  break;
               default:
                  var18[var16++] = var37;
                  if ((var26 += var14) < var17) {
                     var14 = var15.charAt(var26);
                     continue label45;
                  }

                  var15 = "\t\u0018\u0011¯4)'\tM\u008aºÑ\u0012St×\u0018µ\u0088þj¨jÉ\u009bzÃ¥\u0088±{\u0082«ü2W~5Í>\u000e";
                  var17 = "\t\u0018\u0011¯4)'\tM\u008aºÑ\u0012St×\u0018µ\u0088þj¨jÉ\u009bzÃ¥\u0088±{\u0082«ü2W~5Í>\u000e".length();
                  var14 = 16;
                  var26 = -1;
            }

            var27 = var15.substring(++var26, var26 + var14);
            var30 = 0;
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 15980;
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
         throw new RuntimeException("a/Su", var11);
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
         throw new RuntimeException("a/Su" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 16;
         case 1 -> 21;
         case 2 -> 44;
         case 3 -> 58;
         case 4 -> 28;
         case 5 -> 62;
         case 6 -> 22;
         case 7 -> 52;
         case 8 -> 48;
         case 9 -> 24;
         case 10 -> 6;
         case 11 -> 41;
         case 12 -> 39;
         case 13 -> 7;
         case 14 -> 26;
         case 15 -> 23;
         case 16 -> 45;
         case 17 -> 33;
         case 18 -> 11;
         case 19 -> 2;
         case 20 -> 43;
         case 21 -> 57;
         case 22 -> 32;
         case 23 -> 63;
         case 24 -> 46;
         case 25 -> 29;
         case 26 -> 20;
         case 27 -> 59;
         case 28 -> 49;
         case 29 -> 47;
         case 30 -> 12;
         case 31 -> 5;
         case 32 -> 55;
         case 33 -> 3;
         case 34 -> 9;
         case 35 -> 13;
         case 36 -> 54;
         case 37 -> 27;
         case 38 -> 40;
         case 39 -> 10;
         case 40 -> 38;
         case 41 -> 37;
         case 42 -> 61;
         case 43 -> 56;
         case 44 -> 17;
         case 45 -> 19;
         case 46 -> 31;
         case 47 -> 30;
         case 48 -> 8;
         case 49 -> 51;
         case 50 -> 15;
         case 51 -> 25;
         case 52 -> 34;
         case 53 -> 14;
         case 54 -> 36;
         case 55 -> 0;
         case 56 -> 18;
         case 57 -> 4;
         case 58 -> 42;
         case 59 -> 1;
         case 60 -> 35;
         case 61 -> 50;
         case 62 -> 53;
         default -> 60;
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
      e[0] = "sBX\u007f";
      e[1] = int.class;
      f[1] = "java/lang/Integer";
      e[2] = "2>k7";
      e[3] = "cd\"C\u000b8hk3\fw!gq=O@\u0011qf1RQ=fk";
      e[4] = "\u001e\u001diz";
      e[5] = "\u001c?\u001e\u0014O\"\u00170\u000f[\"&\u0017,;\u0010\u0010;\u00130\u000b\u0010";
      e[6] = "\rTU7";
      e[7] = ";|}B";
      e[8] = boolean.class;
      f[8] = "java/lang/Boolean";
      e[9] = "<\\>P";
      e[10] = "I\u000e$I:Y<./F+\u0016A6<A\"_)";
      e[11] = float.class;
      f[11] = "java/lang/Float";
      e[12] = "hSf(~wc\\wg\u001fyhWs=";
      e[13] = "\u000b}7\u000e}g\b%'c%X\\n>\u0003 `\u001dv,\tB \u001ez2\t;?\u001emUX=6\u0018\"j\u001f84\u001b\u001f";
      e[14] = "<U`g[8>V\u007fr+\u001a\u0005\u001e\u007ffG7z\u001c|yR";
      e[15] = "M\u001bv\rh\nO\u0018i\u0018\u0018\ftPi\ft\u0005\u000bRj\u0013a";
      e[16] = "2|\u0004GV\u001c1$\u0014*\u000e#eo\rJ\u000b\u001b$w\u001f@i['{\u0001@\u0010D'lf\u001a\u0019C n\rL\u0016D;\u001e";
      e[17] = "Ww/R[P\u0019dz\u00018Gk10XWZ\u0002\u007f#\r\u0004";
      e[18] = "/d?]tW,</02hxw6P)P9o$ZK\u0010:c:Z2\u000f:t]H3\r%l$W3\u001aB";
      e[19] = "M\u0016\u0015\"G\tNN\u0005O\u001b6X\f\u0012(\u0012OG\f\u0005OADM\u0018\u00070CGR\rwu\u001a\u000fGIFq\u0014O\u001et";
      e[20] = "u),/Q(w*3:!8Lb3.M'3`01X";
      e[21] = "A0\u0006'|\u0018C3\u00192\f$x{\u0019&`\u0017\u0007y\u001a9u";
      e[22] = "O}A\u0011ytN`KQ\u0005Rq/NAus@hDPd\u0014";
      e[23] = "L\u007f\u0019<\"AO'\tQC~\u001bl\u00101\u007fFZt\u0002;\u001d\u0006Yx\u001c;d\u0019Yo{ld\u001d^|\u001d?s\fZ\u001d";
      e[24] = "\u0012_{[M0\u0010\\dN=\u0005+\u0014dZQ?T\u0016gED";
      e[25] = "A/A\u0014NrBwQy+M\u0016<H\u0019\u0013uW$Z\u0013q5T(D\u0013\b*T?#F\u000e-P#SDKuWM";
      e[26] = "wcfI`%t;v$6\u001a':cO4f+9h\u001c_'!foO#+\"m<$";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4], false, Su.class.getClassLoader());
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
            var12 = f(906980144772405L, 0L);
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
            var23 = f(906980144772405L, 0L);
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
            var23 = f(906980144772405L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'j' && var8 != 241 && var8 != 'U' && var8 != 'y') {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)e[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 192) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'u') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)e[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'j') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 241) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'U') {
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
         throw new RuntimeException("a/Su" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
