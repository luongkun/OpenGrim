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

public class _T extends _A<CFI> {
   public static final _T l;
   public static final long o;
   public static final long V;
   public static final long q;
   private static final long a = odd.ZI(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[25];
   private static final String[] f = new String[25];

   private _T(int var1, long var2) {
      long var4 = ((long)var1 << 32 | var2 << 32 >>> 32) ^ a;
      super(
         new QR(
            a<"a">(16680, 4619398060725760429L ^ var4),
            List.of(
               new FC(a<"a">(23440, 3368110276396870420L ^ var4), new lR(b<"I">(-7039551727629539225L, var4), null, false)),
               new FC(a<"a">(192, 2641079770156478535L ^ var4), new lR(b<"I">(-7041304811182129679L, var4), null, false)),
               new FC(a<"a">(6301, 9185293218298341403L ^ var4), new lR(b<"I">(-7039645654260083117L, var4), null, false))
            ),
            List.of()
         ),
         CFI.class
      );
   }

   @Override
   public List<_A<?>> y() {
      return List.of();
   }

   public boolean p(CFI param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/_T.a J
      // 03: ldc2_w 16033046282283
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w 8741435493412121276
      // 0b: lload 3
      // 0c: invokedynamic ¢ (JJ)Ljava/lang/String; bsm=a/_T.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 5
      // 13: iload 2
      // 14: aload 5
      // 16: ifnonnull 47
      // 19: lookupswitch 49 1 0 29
      // 2c: ldc2_w 8739457083428921925
      // 2f: lload 3
      // 30: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/_T.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: athrow
      // 36: aload 1
      // 37: invokevirtual a/CFI.Zq ()Z
      // 3a: goto 47
      // 3d: ldc2_w 8739457083428921925
      // 40: lload 3
      // 41: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/_T.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46: athrow
      // 47: goto 5f
      // 4a: aload 0
      // 4b: iload 2
      // 4c: ldc2_w 8739256769775243105
      // 4f: lload 3
      // 50: invokedynamic I (JJ)La/f9; bsm=a/_T.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55: ldc2_w 8741306827924504440
      // 58: lload 3
      // 59: invokedynamic æ (Ljava/lang/Object;ILjava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/_T.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e: athrow
      // 5f: ireturn
      // try (8 -> 12): 12 a/Pl
      // try (11 -> 18): 19 a/Pl
   }

   public int W(CFI param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/_T.a J
      // 03: ldc2_w 93530901245673
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w -2914520825460587394
      // 0b: lload 3
      // 0c: invokedynamic ¢ (JJ)Ljava/lang/String; bsm=a/_T.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 5
      // 13: iload 2
      // 14: aload 5
      // 16: ifnonnull 47
      // 19: lookupswitch 49 1 1 29
      // 2c: ldc2_w -2915356808502653817
      // 2f: lload 3
      // 30: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/_T.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: athrow
      // 36: aload 1
      // 37: invokevirtual a/CFI.pG ()I
      // 3a: goto 47
      // 3d: ldc2_w -2915356808502653817
      // 40: lload 3
      // 41: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/_T.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46: athrow
      // 47: goto 5f
      // 4a: aload 0
      // 4b: iload 2
      // 4c: ldc2_w -2914823284676086731
      // 4f: lload 3
      // 50: invokedynamic I (JJ)La/f9; bsm=a/_T.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55: ldc2_w -2914664883041513030
      // 58: lload 3
      // 59: invokedynamic æ (Ljava/lang/Object;ILjava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/_T.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e: athrow
      // 5f: ireturn
      // try (8 -> 12): 12 a/Pl
      // try (11 -> 18): 19 a/Pl
   }

   public float c(CFI var1, int var2) {
      long var3 = a ^ 116102273173167L;
      throw b<"æ">(this, var2, b<"I">(4596645640592194533L, var3), 4596832938278369788L, var3);
   }

   public CharSequence U(CFI var1, int var2) {
      long var3 = a ^ 104555233259255L;

      try {
         switch (var2) {
            case 2:
               return var1.tu();
         }
      } catch (Pl var5) {
         throw b<"¢">(var5, -7524221493207397223L, var3);
      }

      throw b<"æ">(this, var2, b<"I">(-7524361956464222327L, var3), -7524655450048163420L, var3);
   }

   public Object v(CFI var1, int var2) {
      long var3 = a ^ 33161203755506L;
      throw b<"æ">(this, var2, b<"I">(1194716634427661835L, var3), 1195226876954580641L, var3);
   }

   static {
      long var20 = a ^ 106779723901047L;
      int var22 = (int)((var20 ^ 70889119462970L) >>> 32);
      long var23 = (var20 ^ 70889119462970L) << 32 >>> 32;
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
      String var15 = "\u00131OÌ'°`\u0091\u0084Pu\u0080ú={%\u0010{à\u0014M\u0004Çê\u0005z\u0089ªÌB\u0093\f\u0089";
      int var17 = "\u00131OÌ'°`\u0091\u0084Pu\u0080ú={%\u0010{à\u0014M\u0004Çê\u0005z\u0089ªÌB\u0093\f\u0089".length();
      char var14 = 16;
      int var26 = -1;

      label45:
      while (true) {
         String var27 = var15.substring(++var26, var26 + var14);
         int var10001 = -1;

         while (true) {
            byte[] var19 = var11.doFinal(var27.getBytes("ISO-8859-1"));
            String var36 = a(var19).intern();
            switch (var10001) {
               case 0:
                  var18[var16++] = var36;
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
                     String var5 = "=¦ß\u0096ß¨FÍ\u0092ø*ï\u0019}=_îMXF\u0090¶vù";
                     int var6 = "=¦ß\u0096ß¨FÍ\u0092ø*ï\u0019}=_îMXF\u0090¶vù".length();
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
                        byte var41 = -1;
                        var0[var10001] = var10004;
                     } while (var3 < var6);

                     q = var0[1];
                     o = var0[0];
                     V = var0[2];
                     l = new _T(var22, var23);
                     return;
                  }

                  var14 = var15.charAt(var26);
                  break;
               default:
                  var18[var16++] = var36;
                  if ((var26 += var14) < var17) {
                     var14 = var15.charAt(var26);
                     continue label45;
                  }

                  var15 = "R Ê{â2©ª+h\u0016Ïþ!\u0093\u0007 ?o«èÙ0\u001f\u0080¡v~)[Ë`¤\u0012zDã5 î\t\u0018ÙOúfb§Ó";
                  var17 = "R Ê{â2©ª+h\u0016Ïþ!\u0093\u0007 ?o«èÙ0\u001f\u0080¡v~)[Ë`¤\u0012zDã5 î\t\u0018ÙOúfb§Ó".length();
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 11979;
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
         throw new RuntimeException("a/_T", var11);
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
         throw new RuntimeException("a/_T" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 32;
         case 1 -> 58;
         case 2 -> 0;
         case 3 -> 57;
         case 4 -> 23;
         case 5 -> 8;
         case 6 -> 56;
         case 7 -> 3;
         case 8 -> 60;
         case 9 -> 34;
         case 10 -> 49;
         case 11 -> 44;
         case 12 -> 17;
         case 13 -> 20;
         case 14 -> 61;
         case 15 -> 27;
         case 16 -> 52;
         case 17 -> 13;
         case 18 -> 15;
         case 19 -> 51;
         case 20 -> 7;
         case 21 -> 46;
         case 22 -> 28;
         case 23 -> 25;
         case 24 -> 63;
         case 25 -> 53;
         case 26 -> 62;
         case 27 -> 41;
         case 28 -> 36;
         case 29 -> 54;
         case 30 -> 4;
         case 31 -> 29;
         case 32 -> 11;
         case 33 -> 37;
         case 34 -> 50;
         case 35 -> 59;
         case 36 -> 43;
         case 37 -> 33;
         case 38 -> 55;
         case 39 -> 35;
         case 40 -> 12;
         case 41 -> 22;
         case 42 -> 40;
         case 43 -> 42;
         case 44 -> 5;
         case 45 -> 19;
         case 46 -> 26;
         case 47 -> 47;
         case 48 -> 18;
         case 49 -> 16;
         case 50 -> 39;
         case 51 -> 31;
         case 52 -> 21;
         case 53 -> 48;
         case 54 -> 45;
         case 55 -> 6;
         case 56 -> 1;
         case 57 -> 38;
         case 58 -> 24;
         case 59 -> 14;
         case 60 -> 30;
         case 61 -> 2;
         case 62 -> 9;
         default -> 10;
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
      e[0] = "A*Xo";
      e[1] = "J\u0007(f";
      e[2] = int.class;
      f[2] = "java/lang/Integer";
      e[3] = "Pi\u000e<";
      e[4] = "\u0019\u000bT\u0006r*\u0012\u0004EI\u000e3\u001d\u001eK\n9\u0003\u000b\tG\u0017(/\u001c\u0004";
      e[5] = "`Qo:j";
      e[6] = "G\u0000H\u007fY\u000eL\u000fY0$\u0016_\bPy";
      e[7] = "&G\u0007;5";
      e[8] = "\u00178\rp\u0003:\u001c7\u001c?n>\u001c+(t\\#\u00187\u0018t";
      e[9] = "\u000e{\u001bgbh\u0005t\n(\u0003f\u000e\u007f\u000er";
      e[10] = boolean.class;
      f[10] = "java/lang/Boolean";
      e[11] = float.class;
      f[11] = "java/lang/Float";
      e[12] = "\u0016V\u0001(>\u0011\\\u0006\u0013v^1,\f\u0011:<\fQFA(b";
      e[13] = "AG^p;d\u000b\u0017L.[`{\u001dNb9y\u0006W\u001epg";
      e[14] = "C6k?|\u0018O`$Spa\u0010`'7w\u0010X3dm\u0019X\u0014!?=h\u0010GbeS";
      e[15] = "\u0006\u001f+!Pl\nIdM^\u0015Q\u001aa7Kv\u0002\u0011v+5,\u001e\u001dqvNd\u0002DdM\no\u0005\u000by7YqT\u001d\u001b";
      e[16] = "\u0007\u001d~C\u0018m\u000bK1/\u001e\u0014T\u0004'EFo\u001c\u0018~P}.\r\u0006,O\u0000d]\u0014r/Gh\u0013\buFMf\u0006\tN";
      e[17] = "rrS\u001614~$\u001cz\tM%w\u0019\u0000*.v|\u000e\u001cTtjp\tA/<v)\u001czi7uf\u001bEl(#xc";
      e[18] = "\u0003\u0007%\"22\u0006\u0018e#\f68Kx o ZHx<f\\";
      e[19] = "D.y\u001e.2Hx6r3K\u0013+3\b5(@ $\u0014Kr\\,#I0:@u6rt)J.)\u00152w\u001f7I";
      e[20] = "g\u000bjG#ok]%+\u0019\u00160\u000e Q8uc\u00057MF/\u007f\t0\u0010=gcP%+\u007fdd\naP7x=\u001fZ";
      e[21] = "\r*tv`\bGzf(\u000067pddb\u0015J:4v<";
      e[22] = "UiZE\u0006e\u001f9H\u001bfwo3JW\u0004x\u0012y\u001aEZ";
      e[23] = ")N&\u001bV{%\u0018iwM\u0002~Kl\rMa-@{\u00113;1L|LHs-\u0015iw\rmz\u0014y\u0007Q9\"G\u0016";
      e[24] = "\u0014'$,\t(^w6ri\u001f.}4>\u000b5S7d,U";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4], false, _T.class.getClassLoader());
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
            var12 = f(654596477512075L, 0L);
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
            var23 = f(654596477512075L, 0L);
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
            var23 = f(654596477512075L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 219 && var8 != 223 && var8 != 'I' && var8 != 229) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)e[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 230) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 162) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)e[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 219) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 223) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'I') {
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
         throw new RuntimeException("a/_T" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
