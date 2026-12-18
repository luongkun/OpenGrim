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

public class _6 extends _A<lY> {
   public static final _6 e;
   public static final long b;
   public static final long G;
   public static final long C;
   private static final long a = odd.yJ(MethodHandles.lookup().lookupClass());
   private static final String[] c;
   private static final ConcurrentMap d;
   private static final Map f = new HashMap(13);
   private static final Object[] g = new Object[27];
   private static final String[] h = new String[27];

   private _6(long var1) {
      var1 = a ^ var1;
      super(
         new QR(
            a<"y">(9163, 8528581837100124646L ^ var1),
            List.of(
               new FC(a<"y">(9399, 8231855364951150236L ^ var1), new lR(b<"z">(-8175309284740156051L, var1), null, false)),
               new FC(a<"y">(21925, 3890980114642141071L ^ var1), new lR(b<"z">(-8174903253551385455L, var1), a<"y">(5420, 6353291810267741957L ^ var1), false)),
               new FC(a<"y">(13462, 3629076774473506494L ^ var1), new lR(b<"z">(-8175401120814350336L, var1), null, false))
            ),
            List.of()
         ),
         lY.class
      );
   }

   @Override
   public List<_A<?>> y() {
      long var1 = a ^ 124902541659587L;
      return List.of(b<"z">(-3014524800226210616L, var1));
   }

   public boolean r(lY param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/_6.a J
      // 03: ldc2_w 17659513897651
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w -2783900050893935265
      // 0b: lload 3
      // 0c: invokedynamic Ó (JJ)Z bsm=a/_6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 5
      // 13: iload 2
      // 14: iload 5
      // 16: ifeq 47
      // 19: lookupswitch 49 1 0 29
      // 2c: ldc2_w -2783854650099855529
      // 2f: lload 3
      // 30: invokedynamic Ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/_6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: athrow
      // 36: aload 1
      // 37: invokevirtual a/lY.Uc ()Z
      // 3a: goto 47
      // 3d: ldc2_w -2783854650099855529
      // 40: lload 3
      // 41: invokedynamic Ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/_6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46: athrow
      // 47: goto 5f
      // 4a: aload 0
      // 4b: iload 2
      // 4c: ldc2_w -2784043969998658885
      // 4f: lload 3
      // 50: invokedynamic z (JJ)La/f9; bsm=a/_6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55: ldc2_w -2784397536016203415
      // 58: lload 3
      // 59: invokedynamic M (Ljava/lang/Object;ILjava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/_6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e: athrow
      // 5f: ireturn
      // try (8 -> 12): 12 a/Pl
      // try (11 -> 18): 19 a/Pl
   }

   public int Q(lY var1, int var2) {
      long var3 = a ^ 128596342119948L;
      throw b<"M">(this, var2, b<"z">(-4187216805078262230L, var3), -4187026268009587242L, var3);
   }

   public float O(lY var1, int var2) {
      long var3 = a ^ 72527904058396L;
      throw b<"M">(this, var2, b<"z">(8643614385134498983L, var3), 8643679581954420678L, var3);
   }

   public CharSequence X(lY var1, int var2) {
      long var3 = a ^ 21559474877411L;

      try {
         switch (var2) {
            case 2:
               return var1.Aw();
         }
      } catch (Pl var5) {
         throw b<"Ó">(var5, 2886175579569159687L, var3);
      }

      throw b<"M">(this, var2, b<"z">(2886034599277258374L, var3), 2885635992995426361L, var3);
   }

   public Object c(lY var1, int var2) {
      long var3 = a ^ 36830808842300L;

      try {
         switch (var2) {
            case 1:
               return var1.Cv();
         }
      } catch (Pl var5) {
         throw b<"Ó">(var5, 8922461547153862104L, var3);
      }

      throw b<"M">(this, var2, b<"z">(8923731900227251802L, var3), 8923007731598795750L, var3);
   }

   static {
      long var20 = a ^ 7547702109528L;
      long var22 = var20 ^ 69195111328720L;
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
      String var15 = " \u0097¶5{ç\u001e\u001eg>r&ÎP\u009bÓ\u0010\\\u001b5¾<ò\u00845\u0082T\u0090¾¾JB\u0011\u0010¡:,Ê©!8\u0004\u0088¤i*Ð\u000f+C";
      int var17 = " \u0097¶5{ç\u001e\u001eg>r&ÎP\u009bÓ\u0010\\\u001b5¾<ò\u00845\u0082T\u0090¾¾JB\u0011\u0010¡:,Ê©!8\u0004\u0088¤i*Ð\u000f+C".length();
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
                     long[] var0 = new long[3];
                     int var4 = 0;
                     String var5 = "ý\u001br\u009c\b¬`\u0011üüÏÛIgPJ\u0080\u0082ð\u0012\u0092 \u0087a";
                     int var6 = "ý\u001br\u009c\b¬`\u0011üüÏÛIgPJ\u0080\u0082ð\u0012\u0092 \u0087a".length();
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

                     C = var0[2];
                     b = var0[0];
                     G = var0[1];
                     e = new _6(var22);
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

                  var15 = "Ï!Ú<ä£`»F$°\u007f.U\u001cÜ\u0018àVÄ¦\u001c\u0095\u008b+\u0088<¹2xëxgºtvÕ<\u0091³ø";
                  var17 = "Ï!Ú<ä£`»F$°\u007f.U\u001cÜ\u0018àVÄ¦\u001c\u0095\u008b+\u0088<¹2xëxgºtvÕ<\u0091³ø".length();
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 9377;
      UUID var10 = new UUID(var5, var1);
      Object var10000 = d.get(var10);
      if (var10000 != null) {
         return (String)var10000;
      }

      Object[] var4;
      try {
         Long var3 = Thread.currentThread().threadId();
         var4 = (Object[])f.get(var3);
         if (var4 == null) {
            var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            f.put(var3, var4);
         }
      } catch (Exception var11) {
         throw new RuntimeException("a/_6", var11);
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
         throw new RuntimeException("a/_6" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (h[var4] != null) {
         return var4;
      }

      Object var5 = g[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 7;
         case 1 -> 50;
         case 2 -> 13;
         case 3 -> 24;
         case 4 -> 14;
         case 5 -> 12;
         case 6 -> 52;
         case 7 -> 48;
         case 8 -> 36;
         case 9 -> 39;
         case 10 -> 3;
         case 11 -> 44;
         case 12 -> 30;
         case 13 -> 54;
         case 14 -> 28;
         case 15 -> 1;
         case 16 -> 2;
         case 17 -> 26;
         case 18 -> 19;
         case 19 -> 32;
         case 20 -> 9;
         case 21 -> 40;
         case 22 -> 22;
         case 23 -> 6;
         case 24 -> 16;
         case 25 -> 49;
         case 26 -> 21;
         case 27 -> 10;
         case 28 -> 61;
         case 29 -> 47;
         case 30 -> 60;
         case 31 -> 55;
         case 32 -> 4;
         case 33 -> 38;
         case 34 -> 15;
         case 35 -> 11;
         case 36 -> 25;
         case 37 -> 46;
         case 38 -> 18;
         case 39 -> 29;
         case 40 -> 59;
         case 41 -> 62;
         case 42 -> 33;
         case 43 -> 45;
         case 44 -> 53;
         case 45 -> 8;
         case 46 -> 17;
         case 47 -> 42;
         case 48 -> 23;
         case 49 -> 51;
         case 50 -> 37;
         case 51 -> 41;
         case 52 -> 5;
         case 53 -> 27;
         case 54 -> 0;
         case 55 -> 56;
         case 56 -> 43;
         case 57 -> 63;
         case 58 -> 31;
         case 59 -> 34;
         case 60 -> 20;
         case 61 -> 58;
         case 62 -> 35;
         default -> 57;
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
      g[0] = "t[\u0016q";
      g[1] = "^\u0012|A";
      g[2] = "\u0003~k\u001b";
      g[3] = "\u001e)`\\\u001a";
      g[4] = boolean.class;
      h[4] = "java/lang/Boolean";
      g[5] = int.class;
      h[5] = "java/lang/Integer";
      g[6] = "f.Kb\u0005Xm!Z-yAb;TnNqt,Xs_]c!";
      g[7] = "\rF\u0018t";
      g[8] = float.class;
      h[8] = "java/lang/Float";
      g[9] = " =7B|O+2&\r\u0011K+.\u0012F#V/2\"F";
      g[10] = "\u0011+\u007f>G1\u001a$nq&?\u0011/j+";
      g[11] = "^}@v";
      g[12] = "p$m\rZaso =<\\p$m\rZaso ";
      g[13] = "ctE^dp`?\bn&MctE^dp`?\b";
      g[14] = "){\u0001FwBj?I?{\u007fo#OQ+El&PX\u0012F4>^\u0006(E1!W?";
      g[15] = "1ivL'\u00032})NY\b\u000b+1M#\u00037`=B=b";
      g[16] = "\\\u001eh\fG\u001a\u001fZ ur'\u001e\u0015d\n\u001d\u001fN\\#\u0018\"\u001b\u0018K5EX\u0018\u0012M4u\u001cIZU+\u001bBZ\u0018[Y";
      g[17] = "Z8^\u0014\nZ\u001c'O\u0001qzex@\u001f\u001bY\u001d>_\u000e\u000e";
      g[18] = "K\u0007)@v\u000b\bCa9x6\t\f%F,\u000eYEbT\u0013\n\u000fRt\ti\t\u0005Tu9,X\u000f\u0005vFaI[T\u0018";
      g[19] = "/g'B\\!,,jr\f\u001c/g'B\\!,,j";
      g[20] = "0jL-(\u001a3!\u0001\u001dP'0jL-(\u001a3!\u0001";
      g[21] = "\t/6l7a\nd{\\c\\\t/6l7a\nd{";
      g[22] = "\nc)\tH\u0019I'apN$Ibw\u001c\u001d^Jhq\u001d-\u0019Ed(K\u0010\u001a\u000e)\u0018LT\u001a\u0015'(\u0010@[\u000eY";
      g[23] = "6\u0001\u001b;L+uESBn\u0016t\n\u0017=\u0016.$CP/)*rTFrS)xRGB\u0014d&TH-Wt(\u0005*";
      g[24] = "\u0019\u00020vHn\u001aI}F9S\u0019\u00020vHn\u001aI}";
      g[25] = "\u0002{=\be\u001cA?uqz!@p1\u000e?\u0019\u00109v\u001c\u0000\u001dF.`Az\u001eL(aq:\\\u001b;mMqP\u0014%\f";
      g[26] = "J\bq\u001c1&\tL9e\r\u001b\b\u0003}\u001ak#XJ:\bT'\u000e],U.$\u0004[-eh Z^p\u001fk*\\_@";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = g[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(h[var4], false, _6.class.getClassLoader());
            g[var4] = var5;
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
      Object var5 = g[var4];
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
            g[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
               if (var13 != null) {
                  g[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = f(753472400198410L, 0L);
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
      Object var5 = g[var4];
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
            g[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(753472400198410L, 0L);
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
                  g[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = f(753472400198410L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 241 && var8 != 232 && var8 != 'z' && var8 != 'l') {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)g[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'M') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 211) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)g[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 241) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 232) {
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
         throw new RuntimeException("a/_6" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
