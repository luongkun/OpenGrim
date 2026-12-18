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

public class _B extends _A<Ll> {
   public static final _B r;
   public static final long f;
   public static final long x;
   public static final long Q;
   private static final long a = odd.gJ(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[25];
   private static final String[] g = new String[25];

   private _B(long var1) {
      var1 = a ^ var1;
      super(
         new QR(
            a<"n">(5532, 7459105038043646480L ^ var1),
            List.of(
               new FC(a<"n">(28424, 1517388255086702725L ^ var1), new lR(b<"º">(2474753609505995131L, var1), null, false)),
               new FC(a<"n">(20878, 2327168885357923840L ^ var1), new lR(b<"º">(2476663715587721814L, var1), null, false)),
               new FC(a<"n">(23925, 3220426166179283706L ^ var1), new lR(b<"º">(2474857604777045574L, var1), null, false))
            ),
            List.of()
         ),
         Ll.class
      );
   }

   @Override
   public List<_A<?>> y() {
      return List.of();
   }

   public boolean m(Ll param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/_B.a J
      // 03: ldc2_w 103064832233179
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w 1512769814273757991
      // 0b: lload 3
      // 0c: invokedynamic à (JJ)Ljava/lang/String; bsm=a/_B.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 5
      // 13: iload 2
      // 14: aload 5
      // 16: ifnonnull 47
      // 19: lookupswitch 49 1 0 29
      // 2c: ldc2_w 1511172387135556750
      // 2f: lload 3
      // 30: invokedynamic à (Ljava/lang/Object;JJ)La/Pl; bsm=a/_B.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: athrow
      // 36: aload 1
      // 37: invokevirtual a/Ll.Ey ()Z
      // 3a: goto 47
      // 3d: ldc2_w 1511172387135556750
      // 40: lload 3
      // 41: invokedynamic à (Ljava/lang/Object;JJ)La/Pl; bsm=a/_B.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46: athrow
      // 47: goto 5f
      // 4a: aload 0
      // 4b: iload 2
      // 4c: ldc2_w 1511008253931835355
      // 4f: lload 3
      // 50: invokedynamic º (JJ)La/f9; bsm=a/_B.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55: ldc2_w 1512695063079104757
      // 58: lload 3
      // 59: invokedynamic h (Ljava/lang/Object;ILjava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/_B.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e: athrow
      // 5f: ireturn
      // try (8 -> 12): 12 a/Pl
      // try (11 -> 18): 19 a/Pl
   }

   public int A(Ll param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/_B.a J
      // 03: ldc2_w 61132191019313
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w 7715820667593682125
      // 0b: lload 3
      // 0c: invokedynamic à (JJ)Ljava/lang/String; bsm=a/_B.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 5
      // 13: iload 2
      // 14: aload 5
      // 16: ifnonnull 47
      // 19: lookupswitch 49 1 1 29
      // 2c: ldc2_w 7715415351179703140
      // 2f: lload 3
      // 30: invokedynamic à (Ljava/lang/Object;JJ)La/Pl; bsm=a/_B.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: athrow
      // 36: aload 1
      // 37: invokevirtual a/Ll.bC ()I
      // 3a: goto 47
      // 3d: ldc2_w 7715415351179703140
      // 40: lload 3
      // 41: invokedynamic à (Ljava/lang/Object;JJ)La/Pl; bsm=a/_B.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46: athrow
      // 47: goto 5f
      // 4a: aload 0
      // 4b: iload 2
      // 4c: ldc2_w 7715989876159005468
      // 4f: lload 3
      // 50: invokedynamic º (JJ)La/f9; bsm=a/_B.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55: ldc2_w 7715869031237963551
      // 58: lload 3
      // 59: invokedynamic h (Ljava/lang/Object;ILjava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/_B.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e: athrow
      // 5f: ireturn
      // try (8 -> 12): 12 a/Pl
      // try (11 -> 18): 19 a/Pl
   }

   public float O(Ll var1, int var2) {
      long var3 = a ^ 120776217705667L;
      throw b<"h">(this, var2, b<"º">(7414813468923630096L, var3), 7414644906060825325L, var3);
   }

   public CharSequence s(Ll var1, int var2) {
      long var3 = a ^ 95792079412908L;

      try {
         switch (var2) {
            case 2:
               return var1.Ow();
         }
      } catch (Pl var5) {
         throw b<"à">(var5, 4940389299015343353L, var3);
      }

      throw b<"h">(this, var2, b<"º">(4940244322821965969L, var3), 4938520826614538370L, var3);
   }

   public Object B(Ll var1, int var2) {
      long var3 = a ^ 106519130463094L;
      throw b<"h">(this, var2, b<"º">(94686513859428901L, var3), 95439230574601560L, var3);
   }

   static {
      long var20 = a ^ 99298340887678L;
      long var22 = var20 ^ 35623372848677L;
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
      String var15 = "@\u000eO\u0017rÓ\u0086Ò\u00ad*OtÄÄm´\u0010£êD%Å¦\u0088D-WÏ^âl\u0001\u009d";
      int var17 = "@\u000eO\u0017rÓ\u0086Ò\u00ad*OtÄÄm´\u0010£êD%Å¦\u0088D-WÏ^âl\u0001\u009d".length();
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
                     String var5 = "\u0096\u0084ó 8VcÇc\u001cþ\u009d/ïüÍb\u0014zOÑs\u0094Á";
                     int var6 = "\u0096\u0084ó 8VcÇc\u001cþ\u009d/ïüÍb\u0014zOÑs\u0094Á".length();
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

                     x = var0[0];
                     Q = var0[2];
                     f = var0[1];
                     r = new _B(var22);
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

                  var15 = "F5¾A.b]Ë4\u008aOÜufÂ\u008d\u0011ãã·¼\u0012ïÊ\u0010W\u0086î\u0084\u008a2\u000f*¬?\u00982\u0002AÔ\t";
                  var17 = "F5¾A.b]Ë4\u008aOÜufÂ\u008d\u0011ãã·¼\u0012ïÊ\u0010W\u0086î\u0084\u008a2\u000f*¬?\u00982\u0002AÔ\t".length();
                  var14 = 24;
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 15829;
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
         throw new RuntimeException("a/_B", var11);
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
         throw new RuntimeException("a/_B" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (g[var4] != null) {
         return var4;
      }

      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 13;
         case 1 -> 53;
         case 2 -> 6;
         case 3 -> 5;
         case 4 -> 19;
         case 5 -> 47;
         case 6 -> 36;
         case 7 -> 46;
         case 8 -> 50;
         case 9 -> 14;
         case 10 -> 10;
         case 11 -> 18;
         case 12 -> 38;
         case 13 -> 33;
         case 14 -> 11;
         case 15 -> 8;
         case 16 -> 54;
         case 17 -> 28;
         case 18 -> 25;
         case 19 -> 16;
         case 20 -> 60;
         case 21 -> 51;
         case 22 -> 21;
         case 23 -> 40;
         case 24 -> 48;
         case 25 -> 32;
         case 26 -> 58;
         case 27 -> 9;
         case 28 -> 15;
         case 29 -> 35;
         case 30 -> 57;
         case 31 -> 49;
         case 32 -> 41;
         case 33 -> 17;
         case 34 -> 27;
         case 35 -> 52;
         case 36 -> 63;
         case 37 -> 39;
         case 38 -> 59;
         case 39 -> 12;
         case 40 -> 29;
         case 41 -> 3;
         case 42 -> 31;
         case 43 -> 43;
         case 44 -> 7;
         case 45 -> 61;
         case 46 -> 26;
         case 47 -> 30;
         case 48 -> 37;
         case 49 -> 2;
         case 50 -> 34;
         case 51 -> 62;
         case 52 -> 24;
         case 53 -> 4;
         case 54 -> 1;
         case 55 -> 45;
         case 56 -> 0;
         case 57 -> 23;
         case 58 -> 20;
         case 59 -> 56;
         case 60 -> 44;
         case 61 -> 55;
         case 62 -> 22;
         default -> 42;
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
      e[0] = "\u007f\u0019HS";
      e[1] = "<o>W";
      e[2] = int.class;
      g[2] = "java/lang/Integer";
      e[3] = "s[\u0012]";
      e[4] = "\\{\u0015w";
      e[5] = "t0NV\u0010";
      e[6] = "\u0017\r\u001c3U\u0019\u001c\u0002\r|(\u0001\u000f\u0005\u00045";
      e[7] = "u9\rR(I~6\u001c\u001dTPq,\u0012^c`g;\u001eCrLp6";
      e[8] = "C\u001dh|R H\u0012y33.C\u0019}i";
      e[9] = "C@Ne\u0005IHO_*hMHSkaZPLO[a";
      e[10] = boolean.class;
      g[10] = "java/lang/Boolean";
      e[11] = float.class;
      g[11] = "java/lang/Float";
      e[12] = "FbG!#/\u0002hXl\u001bM|6K|$(CrAci";
      e[13] = "\u0011}5g\u001d Uw**%f+)9:\u001a'\u0014m3%W";
      e[14] = "c^l_m<hW$ofDi\\r\b6<=_d^\u000f~(@rVw*+V$o";
      e[15] = "\"\r%f\u001b.)\u0004mV0Vo\u00051,\bgu\u00115V@6/\u00165fCip\u0015\\o\u0019kp\u001dllF4st";
      e[16] = "g#<b8+l*tR\u0010S*+((+b0?,Rc3j8,b`l5;Eo();!~-'h>Z";
      e[17] = "Ir\u001f[t6B{WkmN\u0004z\u000b\u0011g\u007f\u001en\u000fk/.Di\u000f[,q\u001bjfUw*\u0004h\u0014\u0002x,\u0004\u000b";
      e[18] = "\u001e\u007f\u001dnM@\u0015vU^h8Sw\t$^\tIc\r^\u0016X\u0013d\rn\u0015\u0007Lgdn\u0014@H6\u001eg\u0017S\u0014\u0006";
      e[19] = "2c:MR@9jr}U8\u007fk.\u0007A\te\u007f*}\tX?x*M\n\u0007`{CB\bH{t(\u0006\\Rc\u001a";
      e[20] = "qioU\u001dW0uj\u0005aTJ'w\r\u001aDvx([\u0002>";
      e[21] = "g\u0018N\u0013Uul\u0011\u0006#T\rn\u0001\nA^=m^UB779\u0003\b\u001b\bs3\u001cE#\nd+\u001b[[\tw:\u00017";
      e[22] = "(Kk\u0018%elAtU\u001d\u0019\u0012\u001fgE\"b-[mZo";
      e[23] = "b\u0005xNWF&\u000fg\u0003o\u0016XQt\u0013PAg\u0015~\f\u001d";
      e[24] = "\u00050\u001a\tRxA:\u0005Dj\r?d\u0016TU\u007f\u0000 \u001cK\u0018";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, _B.class.getClassLoader());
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
            var12 = f(608684460327766L, 0L);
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
            e[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(608684460327766L, 0L);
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
            var23 = f(608684460327766L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 234 && var8 != 'G' && var8 != 186 && var8 != 220) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)e[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'h') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 224) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)e[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 234) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'G') {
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
         throw new RuntimeException("a/_B" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
