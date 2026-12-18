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

public class _X extends _A<w4> {
   public static final _X j;
   public static final long e;
   public static final long N;
   public static final long D;
   public static final long y;
   private static final long a = odd.Bn(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final Object[] f = new Object[30];
   private static final String[] g = new String[30];

   private _X(long var1) {
      var1 = a ^ var1;
      super(
         new QR(
            a<"j">(1889, 1129810061703514065L ^ var1),
            List.of(
               new FC(a<"j">(18232, 5772626049853474699L ^ var1), new lR(b<"Õ">(8693540056676257905L, var1), null, false)),
               new FC(a<"j">(4328, 301818773193789529L ^ var1), new lR(b<"Õ">(8692064121056184492L, var1), null, false)),
               new FC("x", new lR(b<"Õ">(8693437996966340766L, var1), null, false)),
               new FC("y", new lR(b<"Õ">(8693437996966340766L, var1), null, false))
            ),
            List.of()
         ),
         w4.class
      );
   }

   @Override
   public List<_A<?>> y() {
      return List.of();
   }

   public boolean o(w4 var1, int var2) {
      long var3 = a ^ 45209470524566L;
      throw b<"o">(this, var2, b<"Õ">(-4624685971980842812L, var3), -4623360790221065804L, var3);
   }

   public int T(w4 param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/_X.a J
      // 03: ldc2_w 63793827966392
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w -8144002661941680456
      // 0b: lload 3
      // 0c: invokedynamic Ð (JJ)[Ljava/lang/String; bsm=a/_X.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 5
      // 13: iload 2
      // 14: aload 5
      // 16: ifnull 4d
      // 19: lookupswitch 55 1 0 29
      // 2c: ldc2_w -8144223806701574221
      // 2f: lload 3
      // 30: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/_X.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: athrow
      // 36: aload 1
      // 37: ldc2_w -8144710532510120342
      // 3a: lload 3
      // 3b: invokedynamic o (Ljava/lang/Object;JJ)I bsm=a/_X.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40: goto 4d
      // 43: ldc2_w -8144223806701574221
      // 46: lload 3
      // 47: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/_X.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c: athrow
      // 4d: goto 65
      // 50: aload 0
      // 51: iload 2
      // 52: ldc2_w -8143978477827152338
      // 55: lload 3
      // 56: invokedynamic Õ (JJ)La/f9; bsm=a/_X.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b: ldc2_w -8144594173371268966
      // 5e: lload 3
      // 5f: invokedynamic o (Ljava/lang/Object;ILjava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/_X.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 64: athrow
      // 65: ireturn
      // try (8 -> 12): 12 a/Pl
      // try (11 -> 20): 21 a/Pl
   }

   public float O(w4 var1, int var2) {
      long var3 = a ^ 83908765630655L;

      try {
         switch (var2) {
            case 2:
               return b<"o">(var1, -6630377310644383074L, var3);
            case 3:
               return b<"o">(var1, -6629819970233613504L, var3);
            default:
               throw b<"o">(this, var2, b<"Õ">(-6630050992955182138L, var3), -6629333191882543715L, var3);
         }
      } catch (Pl var5) {
         throw b<"Ð">(var5, -6629701293296661836L, var3);
      }
   }

   public CharSequence p(w4 var1, int var2) {
      long var3 = a ^ 87527215045318L;

      try {
         switch (var2) {
            case 1:
               return b<"o">(var1, 8757055488872591361L, var3);
         }
      } catch (Pl var5) {
         throw b<"Ð">(var5, 8757128559924744397L, var3);
      }

      throw b<"o">(this, var2, b<"Õ">(8755404476874869133L, var3), 8756936520424142820L, var3);
   }

   public Object L(w4 var1, int var2) {
      long var3 = a ^ 135550028804958L;
      throw b<"o">(this, var2, b<"Õ">(1161163783579285672L, var3), 1161602755762708092L, var3);
   }

   static {
      long var20 = a ^ 122991435081099L;
      long var22 = var20 ^ 137806619483432L;
      b();
      Cipher var11;
      Cipher var10000 = var11 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)(var20 << var12 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var18 = new String[3];
      int var16 = 0;
      String var15 = "dµ5ó\u008dZó\u0083èÎåf«Ñ¤v\u0018O|\u001cr\r\u0007\u0089ÓÆll\n\u0093\u0082*´\u0092\u0010\b\u001e\u001d\b7\"\u0018\u0011´¥sá¹¸6A\u0095\u009fÈ\u0090ÆÜÿtÓâ\u0095ÜôÁ\u0002";
      int var17 = "dµ5ó\u008dZó\u0083èÎåf«Ñ¤v\u0018O|\u001cr\r\u0007\u0089ÓÆll\n\u0093\u0082*´\u0092\u0010\b\u001e\u001d\b7\"\u0018\u0011´¥sá¹¸6A\u0095\u009fÈ\u0090ÆÜÿtÓâ\u0095ÜôÁ\u0002"
         .length();
      char var14 = 16;
      int var13 = -1;

      while (true) {
         byte[] var19 = var11.doFinal(var15.substring(++var13, var13 + var14).getBytes("ISO-8859-1"));
         String var32 = a(var19).intern();
         int var10001 = -1;
         var18[var16++] = var32;
         if ((var13 += var14) >= var17) {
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
            long[] var0 = new long[4];
            int var4 = 0;
            String var5 = "ÿ\u007f&÷\u000e\u000b\u0013g?/ýÏH½\u0010\u0015";
            int var6 = "ÿ\u007f&÷\u000e\u000b\u0013g?/ýÏH½\u0010\u0015".length();
            byte var3 = 0;

            label32:
            while (true) {
               var10001 = var3;
               var3 += 8;
               byte[] var7 = var5.substring(var10001, var3).getBytes("ISO-8859-1");
               long[] var27 = var0;
               var10001 = var4++;
               long var35 = (var7[0] & 255L) << 56
                  | (var7[1] & 255L) << 48
                  | (var7[2] & 255L) << 40
                  | (var7[3] & 255L) << 32
                  | (var7[4] & 255L) << 24
                  | (var7[5] & 255L) << 16
                  | (var7[6] & 255L) << 8
                  | var7[7] & 255L;
               byte var38 = -1;

               while (true) {
                  long var8 = var35;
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
                  long var40 = (var10[0] & 255L) << 56
                     | (var10[1] & 255L) << 48
                     | (var10[2] & 255L) << 40
                     | (var10[3] & 255L) << 32
                     | (var10[4] & 255L) << 24
                     | (var10[5] & 255L) << 16
                     | (var10[6] & 255L) << 8
                     | var10[7] & 255L;
                  switch (var38) {
                     case 0:
                        var27[var10001] = var40;
                        if (var3 >= var6) {
                           N = var0[3];
                           D = var0[2];
                           e = var0[0];
                           y = var0[1];
                           j = new _X(var22);
                           return;
                        }
                        break;
                     default:
                        var27[var10001] = var40;
                        if (var3 < var6) {
                           continue label32;
                        }

                        var5 = "\u0002\u0080u\\ås\u0091\\fM\u0088i*t\u0092÷";
                        var6 = "\u0002\u0080u\\ås\u0091\\fM\u0088i*t\u0092÷".length();
                        var3 = 0;
                  }

                  byte var31 = var3;
                  var3 += 8;
                  var7 = var5.substring(var31, var3).getBytes("ISO-8859-1");
                  var27 = var0;
                  var10001 = var4++;
                  var35 = (var7[0] & 255L) << 56
                     | (var7[1] & 255L) << 48
                     | (var7[2] & 255L) << 40
                     | (var7[3] & 255L) << 32
                     | (var7[4] & 255L) << 24
                     | (var7[5] & 255L) << 16
                     | (var7[6] & 255L) << 8
                     | var7[7] & 255L;
                  var38 = 0;
               }
            }
         }

         var14 = var15.charAt(var13);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 30738;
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
         throw new RuntimeException("a/_X", var11);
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
         throw new RuntimeException("a/_X" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 7;
         case 1 -> 17;
         case 2 -> 15;
         case 3 -> 51;
         case 4 -> 58;
         case 5 -> 49;
         case 6 -> 47;
         case 7 -> 36;
         case 8 -> 20;
         case 9 -> 23;
         case 10 -> 5;
         case 11 -> 61;
         case 12 -> 50;
         case 13 -> 24;
         case 14 -> 11;
         case 15 -> 44;
         case 16 -> 12;
         case 17 -> 14;
         case 18 -> 18;
         case 19 -> 16;
         case 20 -> 25;
         case 21 -> 39;
         case 22 -> 4;
         case 23 -> 41;
         case 24 -> 28;
         case 25 -> 43;
         case 26 -> 3;
         case 27 -> 53;
         case 28 -> 13;
         case 29 -> 37;
         case 30 -> 46;
         case 31 -> 52;
         case 32 -> 54;
         case 33 -> 56;
         case 34 -> 33;
         case 35 -> 0;
         case 36 -> 21;
         case 37 -> 2;
         case 38 -> 40;
         case 39 -> 34;
         case 40 -> 27;
         case 41 -> 59;
         case 42 -> 62;
         case 43 -> 31;
         case 44 -> 6;
         case 45 -> 1;
         case 46 -> 10;
         case 47 -> 45;
         case 48 -> 32;
         case 49 -> 60;
         case 50 -> 35;
         case 51 -> 38;
         case 52 -> 57;
         case 53 -> 9;
         case 54 -> 29;
         case 55 -> 19;
         case 56 -> 22;
         case 57 -> 42;
         case 58 -> 30;
         case 59 -> 48;
         case 60 -> 63;
         case 61 -> 55;
         case 62 -> 8;
         default -> 26;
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
      f[0] = ";71$";
      f[1] = int.class;
      g[1] = "java/lang/Integer";
      f[2] = "\u007fBH.";
      f[3] = "]GFKA!VHW\u0004=8YRYG\n\bOEUZ\u001b$XH";
      f[4] = "|y\"+";
      f[5] = float.class;
      g[5] = "java/lang/Float";
      f[6] = "{ G)";
      f[7] = "\fI\u000eA;\u0003\u0007F\u001f\u000eZ\r\fM\u001bT";
      f[8] = "-\u001aK+\ni&\u0015Zdwq5\u0012S-";
      f[9] = "|=h\u001a";
      f[10] = "kOF\u007flW\u001eoMp}\u0018cw^wtQ\u000b";
      f[11] = "Md\u0007BUjFk\u0016\r8nFw\"F\nsBk\u0012F";
      f[12] = boolean.class;
      g[12] = "java/lang/Boolean";
      f[13] = "Z\u0019\u0010jH\u0010\t\u000fOu:4cGL?T\u001b\u001a\u0014Z`K";
      f[14] = "\t\u000f5\u0019;\u0018Z\u0019j\u0006I\u00180QiL'\u0013I\u0002\u007f\u00138";
      f[15] = "O\u0015hgcKC\u001c(\u0007\u0018u\u0014Djln\u0005S\u0011sx_\u0005\u0012\u0018~v$\u001bMF\u0011<=EW\u0011i<6\r\u0016{";
      f[16] = "p\f*FIA|\u0005j&\r\u007f+](MD\u000fl\b1Yu\u000f-\u0001<W\u000e\u0011r_S\u0019\n\u001c{\u0005c[\f\rvb";
      f[17] = "\\\u0011!RA\u0005\u001bD8Fp\"\n.*\u0004\u0013\u001a\u0016U4[Mu";
      f[18] = "sZ\u00109=M\u007fSPY]s(\u000b\u001220\u0003o^\u000b&\u0001\u0003.W\u0006(z\u001dq\ti)<\u0010|E\u00127cN\u0013";
      f[19] = "G\u0007EQJ~K\u000e\u00051\u0015@WT_^\u0007;I\u000b\u00011O'\u001c\u0007NH\u001c1C\u0018<\u000b\u0014/A\u0005\f\b\u000f\u007fIi";
      f[20] = "\u0014\u0004HE=\u0006SQQQ\f5v;\bL<\u000eEC\bGtO/";
      f[21] = "uN6Z<\r2\u001b/N\r\f\rqs\u000fa\u00120\u0011)MrEN";
      f[22] = "V$Je\u001e\u0011Z-\n\u0005K/\n{R>[VL4\u00034\"\u0013\u0007+\b|[UHz\u0002\u0005";
      f[23] = "'R3R\u001e@+[s2f~|\u00031Y\u0013\u000e;V(M\"\u000ez_%CY\u0010%\u0001J\u000e_\u0019 U)B\u001c\u0012=<";
      f[24] = "a`s>|~mi3^'@:1q5q0}dh!@0<me/;.c3\nn0<ew75/#f\u000e";
      f[25] = "\u00156M\u0004fHF \u0012\u001b\u0014^,h\u0011QzCU;\u0007\u000ee";
      f[26] = "\t\u000eIt=9Z\u0018\u0016kO\u00030P\u0015!!2I\u0003\u0003~>";
      f[27] = "jWz3^/9Ygp\"NT\u000f't\u0013shJ*7]\u0016";
      f[28] = "^\n\r|w)\u0019_\u0014hF\u001a:5Muv!\u000fMM~>`e";
      f[29] = "!Zf\u0013V|rL9\f$O\u0018\u0004:FJwaW,\u0019U";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, _X.class.getClassLoader());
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
            var12 = f(492806746413711L, 0L);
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
            var23 = f(492806746413711L, 0L);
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
            var23 = f(492806746413711L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'C' && var8 != '$' && var8 != 213 && var8 != 'g') {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'o') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 208) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'C') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == '$') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 213) {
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
         throw new RuntimeException("a/_X" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
