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

public class SE extends _A<mQ> {
   public static final SE C;
   public static final long O;
   public static final long D;
   public static final long x;
   private static final long a = odd.CK(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[25];
   private static final String[] f = new String[25];

   private SE(long var1) {
      var1 = a ^ var1;
      super(
         new QR(
            a<"t">(10311, 3904993124890434L ^ var1),
            List.of(
               new FC(a<"t">(32082, 5480876339254813268L ^ var1), new lR(b<"ý">(6251879026352938358L, var1), null, false)),
               new FC(a<"t">(17839, 2585301043263068843L ^ var1), new lR(b<"ý">(6251960944632292058L, var1), null, false)),
               new FC(a<"t">(8424, 3338050782930354159L ^ var1), new lR(b<"ý">(6251879026352938358L, var1), null, false))
            ),
            List.of()
         ),
         mQ.class
      );
   }

   @Override
   public List<_A<?>> y() {
      return List.of();
   }

   public boolean M(mQ param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/SE.a J
      // 03: ldc2_w 79468406196276
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w -2978484897774893814
      // 0b: lload 3
      // 0c: invokedynamic K (JJ)Ljava/lang/String; bsm=a/SE.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 5
      // 13: iload 2
      // 14: aload 5
      // 16: ifnull 4f
      // 19: lookupswitch 64 2 0 37 2 57
      // 34: ldc2_w -2978290208762715651
      // 37: lload 3
      // 38: invokedynamic K (Ljava/lang/Object;JJ)La/Pl; bsm=a/SE.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d: athrow
      // 3e: aload 1
      // 3f: invokevirtual a/mQ.kW ()Z
      // 42: goto 4f
      // 45: ldc2_w -2978290208762715651
      // 48: lload 3
      // 49: invokedynamic K (Ljava/lang/Object;JJ)La/Pl; bsm=a/SE.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e: athrow
      // 4f: goto 6e
      // 52: aload 1
      // 53: invokevirtual a/mQ.ki ()Z
      // 56: goto 6e
      // 59: aload 0
      // 5a: iload 2
      // 5b: ldc2_w -2977881392326779623
      // 5e: lload 3
      // 5f: invokedynamic ý (JJ)La/f9; bsm=a/SE.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 64: ldc2_w -2977740409598496388
      // 67: lload 3
      // 68: invokedynamic ò (Ljava/lang/Object;ILjava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/SE.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6d: athrow
      // 6e: ireturn
      // try (8 -> 12): 12 a/Pl
      // try (11 -> 18): 19 a/Pl
   }

   public int k(mQ var1, int var2) {
      long var3 = a ^ 106164994182621L;
      throw b<"ò">(this, var2, b<"ý">(-7835455803856249013L, var3), -7834618383104117611L, var3);
   }

   public float F(mQ var1, int var2) {
      long var3 = a ^ 127708457790704L;
      throw b<"ò">(this, var2, b<"ý">(8245573481656283065L, var3), 8244064238945146296L, var3);
   }

   public CharSequence M(mQ var1, int var2) {
      long var3 = a ^ 45120328374003L;

      try {
         switch (var2) {
            case 1:
               return var1.dG();
         }
      } catch (Pl var5) {
         throw b<"K">(var5, -8616057225198764230L, var3);
      }

      throw b<"ò">(this, var2, b<"ý">(-8616689650835080078L, var3), -8616633414252728389L, var3);
   }

   public Object i(mQ var1, int var2) {
      long var3 = a ^ 91997230377747L;
      throw b<"ò">(this, var2, b<"ý">(3859057570411920892L, var3), 3858436108516708955L, var3);
   }

   static {
      long var20 = a ^ 99407429537391L;
      long var22 = var20 ^ 67072077256879L;
      b();
      Cipher var11;
      Cipher var10000 = var11 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)(var20 << var12 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var18 = new String[4];
      int var16 = 0;
      String var15 = "³JßÙ\u0089\u00141°$W\u0019\u0091õO\u0017\u0091\u0010¦)^ì=Ñ\u008e¶\u0018£4Q\u008aíPl";
      int var17 = "³JßÙ\u0089\u00141°$W\u0019\u0091õO\u0017\u0091\u0010¦)^ì=Ñ\u008e¶\u0018£4Q\u008aíPl".length();
      char var14 = 16;
      int var25 = -1;

      label45:
      while (true) {
         String var26 = var15.substring(++var25, var25 + var14);
         int var10001 = -1;

         while (true) {
            byte[] var19 = var11.doFinal(var26.getBytes("ISO-8859-1"));
            String var35 = a(var19).intern();
            switch (var10001) {
               case 0:
                  var18[var16++] = var35;
                  if ((var25 += var14) >= var17) {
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
                     String var5 = "Ó³\u0091\u0096¡p1\")©¹P\rJh´ð|\u0093\u0019d\u009e\u009eq";
                     int var6 = "Ó³\u0091\u0096¡p1\")©¹P\rJh´ð|\u0093\u0019d\u009e\u009eq".length();
                     byte var3 = 0;

                     do {
                        var10001 = var3;
                        var3 += 8;
                        byte[] var7 = var5.substring(var10001, var3).getBytes("ISO-8859-1");
                        var10001 = var4++;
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
                        byte var40 = -1;
                        var0[var10001] = var10004;
                     } while (var3 < var6);

                     D = var0[2];
                     x = var0[0];
                     O = var0[1];
                     C = new SE(var22);
                     return;
                  }

                  var14 = var15.charAt(var25);
                  break;
               default:
                  var18[var16++] = var35;
                  if ((var25 += var14) < var17) {
                     var14 = var15.charAt(var25);
                     continue label45;
                  }

                  var15 = "|½·7½\u0086¯¢EYÑQ²\u009b°ú \u009csÈ1\u001e¤Æ[#\u0090\u0016s¬\u0091lÅ\u0085'àÙ¤\f\u009a\u000f\u0086ÛGëû\u0012fV";
                  var17 = "|½·7½\u0086¯¢EYÑQ²\u009b°ú \u009csÈ1\u001e¤Æ[#\u0090\u0016s¬\u0091lÅ\u0085'àÙ¤\f\u009a\u000f\u0086ÛGëû\u0012fV".length();
                  var14 = 16;
                  var25 = -1;
            }

            var26 = var15.substring(++var25, var25 + var14);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 18886;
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
         throw new RuntimeException("a/SE", var11);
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
         throw new RuntimeException("a/SE" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 36;
         case 1 -> 61;
         case 2 -> 22;
         case 3 -> 24;
         case 4 -> 15;
         case 5 -> 28;
         case 6 -> 27;
         case 7 -> 32;
         case 8 -> 58;
         case 9 -> 44;
         case 10 -> 34;
         case 11 -> 41;
         case 12 -> 12;
         case 13 -> 26;
         case 14 -> 45;
         case 15 -> 40;
         case 16 -> 37;
         case 17 -> 59;
         case 18 -> 25;
         case 19 -> 57;
         case 20 -> 7;
         case 21 -> 21;
         case 22 -> 63;
         case 23 -> 51;
         case 24 -> 46;
         case 25 -> 49;
         case 26 -> 62;
         case 27 -> 42;
         case 28 -> 4;
         case 29 -> 31;
         case 30 -> 52;
         case 31 -> 3;
         case 32 -> 38;
         case 33 -> 5;
         case 34 -> 1;
         case 35 -> 35;
         case 36 -> 16;
         case 37 -> 18;
         case 38 -> 48;
         case 39 -> 11;
         case 40 -> 23;
         case 41 -> 14;
         case 42 -> 8;
         case 43 -> 17;
         case 44 -> 30;
         case 45 -> 54;
         case 46 -> 33;
         case 47 -> 60;
         case 48 -> 55;
         case 49 -> 0;
         case 50 -> 29;
         case 51 -> 2;
         case 52 -> 20;
         case 53 -> 50;
         case 54 -> 9;
         case 55 -> 13;
         case 56 -> 43;
         case 57 -> 39;
         case 58 -> 19;
         case 59 -> 10;
         case 60 -> 47;
         case 61 -> 56;
         case 62 -> 6;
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

      f[var4] = new String(var13);
      return var4;
   }

   private static void b() {
      e[0] = "!11\u0013";
      e[1] = int.class;
      f[1] = "java/lang/Integer";
      e[2] = "\f>7:";
      e[3] = "~K\u0005\u0000o\u001cuD\u0014O\u0013\u0005z^\u001a\f$5lI\u0016\u00115\u0019{D";
      e[4] = "ZB$Z";
      e[5] = float.class;
      f[5] = "java/lang/Float";
      e[6] = "4\u001a}\n";
      e[7] = "\u0013\u001c\\\u0011[\u0016\u0018\u0013M^&\u000e\u000b\u0014D\u0017";
      e[8] = "s0h\u001b";
      e[9] = "\u0016b?}I\f\u001dm.2(\u0002\u0016f*h";
      e[10] = boolean.class;
      f[10] = "java/lang/Boolean";
      e[11] = "C\u0005\u0016\u0016\"mH\n\u0007YOiH\u00163\u0012}tL\n\u0003\u0012";
      e[12] = "\u0001]\u001bn<qVK\u0012cZQ8\u0015\u000e6fjEB\u0018?k";
      e[13] = "J)nE2\u000e\u001d?gHT\nsa{\u001dh\u0015\u000e6m\u0014e";
      e[14] = "8.t|Ut| xD\"\u0014?z\";\tuivwxl-:w1%W.ap9DWot+ >\\tk}I";
      e[15] = "\r*tS~;I$xk$[\b*.\u0013&`\u000bq)\u001bGb@pu\r:5Vyxk}`K(1\u0011\u007f0\u000bjI";
      e[16] = "N\nA\u0000\u001bf\n\u0004M8C\u0006I^\u0017GGg\u001fRB\u0004\"?LS\u0004Y\u0019<\u0017T\f8\u001c|M\u0004\u0005G\u001a7H_|";
      e[17] = "O\u001ee\u001cEm\u000b\u0010i$\u001f\rHJ3[\u0019l\u001eFf\u0018|4MG EG7\u0016@($E3\u0014X9\u001fFh\u0013PX";
      e[18] = "Sp\u0002J\u0002m\u0017~\u000er~\rT$T\r^l\u0002(\u0001N;4Q)G\u0013\u00007\n.Or\u000b7\u0017+G\n\u000bu\u0002%?";
      e[19] = "\u000f\u00009K\u000f#X\u00160Fi\u001d6H,\u0013U8K\u001f:\u001aX";
      e[20] = "yzE@om.lLM\t\u007f@2P\u00185v=eF\u00118";
      e[21] = "cn\u000e9\u0012\u001bbk\u0005\",j_*Z<\u0016G\"qL3]*";
      e[22] = "cj|;A\"'dp\u0003=Bd>*|\u001d#22\u007f?x{a39bCx:41\u0003Gz;o$:Gr87A";
      e[23] = "/(V|`]k&ZD0=-,\u000e&<Oh-\u0001?Y\u0003)s\t!+F(|\u0010D";
      e[24] = "\u000b\u0007Ad\u0016)\\\u0011Hip\u001e2OT<L2O\u0018B5A";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4], false, SE.class.getClassLoader());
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
            var12 = f(686097296799204L, 0L);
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
            var23 = f(686097296799204L, 0L);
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
            var23 = f(686097296799204L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 239 && var8 != 181 && var8 != 253 && var8 != 222) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)e[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 242) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'K') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)e[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 239) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 181) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 253) {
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
         throw new RuntimeException("a/SE" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
