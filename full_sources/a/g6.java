package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Objects;
import java.util.AbstractMap.SimpleImmutableEntry;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.jspecify.annotations.Nullable;

public class g6 extends gT<g6> {
   private static final ny g;
   private float e;
   private float Y;
   private float F;
   private float S;
   private G4 V;
   private static final long a = odd.TP(MethodHandles.lookup().lookupClass());
   private static final String b;
   private static final Object[] c = new Object[33];
   private static final String[] d = new String[33];

   public g6() {
      long var1 = a ^ 127669116085658L;
      super();
      this.V = c<"Z">(-4126954813267374395L, var1);
   }

   public static g6 a(CN7 param0, @Nullable G4 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/g6.a J
      // 03: ldc2_w 80329947659517
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 6908054373653348803
      // 0b: lload 2
      // 0c: invokedynamic ð (JJ)Ljava/lang/String; bsm=a/g6.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 0
      // 12: aconst_null
      // 13: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 16: pop
      // 17: astore 4
      // 19: aload 0
      // 1a: aload 4
      // 1c: ifnonnull 48
      // 1f: ldc2_w 6907412428713549813
      // 22: lload 2
      // 23: invokedynamic º (Ljava/lang/Object;JJ)F bsm=a/g6.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28: fconst_0
      // 29: fcmpg
      // 2a: ifle 56
      // 2d: goto 3a
      // 30: ldc2_w 6908495411323676454
      // 33: lload 2
      // 34: invokedynamic ð (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/g6.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39: athrow
      // 3a: aload 0
      // 3b: goto 48
      // 3e: ldc2_w 6908495411323676454
      // 41: lload 2
      // 42: invokedynamic ð (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/g6.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47: athrow
      // 48: ldc2_w 6907658748973985440
      // 4b: lload 2
      // 4c: invokedynamic º (Ljava/lang/Object;JJ)F bsm=a/g6.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51: fconst_0
      // 52: fcmpg
      // 53: ifgt 69
      // 56: new java/lang/IllegalArgumentException
      // 59: dup
      // 5a: aconst_null
      // 5b: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 5e: athrow
      // 5f: ldc2_w 6908495411323676454
      // 62: lload 2
      // 63: invokedynamic ð (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/g6.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 68: athrow
      // 69: new a/g6
      // 6c: dup
      // 6d: invokespecial a/g6.<init> ()V
      // 70: aload 0
      // 71: ldc2_w 6908233096192074185
      // 74: lload 2
      // 75: invokedynamic º (Ljava/lang/Object;JJ)F bsm=a/g6.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7a: aload 0
      // 7b: ldc2_w 6907957845040926625
      // 7e: lload 2
      // 7f: invokedynamic º (Ljava/lang/Object;JJ)F bsm=a/g6.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 84: aload 0
      // 85: ldc2_w 6907412428713549813
      // 88: lload 2
      // 89: invokedynamic º (Ljava/lang/Object;JJ)F bsm=a/g6.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8e: aload 0
      // 8f: ldc2_w 6907658748973985440
      // 92: lload 2
      // 93: invokedynamic º (Ljava/lang/Object;JJ)F bsm=a/g6.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 98: aload 1
      // 99: aload 4
      // 9b: ifnonnull b7
      // 9e: ifnonnull ba
      // a1: goto ae
      // a4: ldc2_w 6908495411323676454
      // a7: lload 2
      // a8: invokedynamic ð (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/g6.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ad: athrow
      // ae: ldc2_w 6907714118760961954
      // b1: lload 2
      // b2: invokedynamic Z (JJ)La/G4; bsm=a/g6.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b7: goto bb
      // ba: aload 1
      // bb: ldc2_w 6908008372712752209
      // be: lload 2
      // bf: invokedynamic º (Ljava/lang/Object;FFFFLjava/lang/Object;JJ)La/g6; bsm=a/g6.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c4: areturn
      // try (12 -> 21): 22 java/lang/IllegalArgumentException
      // try (15 -> 27): 28 java/lang/IllegalArgumentException
      // try (32 -> 43): 43 java/lang/IllegalArgumentException
      // try (47 -> 70): 71 java/lang/IllegalArgumentException
   }

   public g6 U(float var1, float var2, float var3, float var4, G4 var5) {
      long var6 = a ^ 74930946719882L;
      c<"º">(this, -6653410080987279484L, var6);
      c<"º">(this, c<"ð">(g, -6653612140628798513L, var6), -6653086483366452927L, var6);
      this.e = var1;
      this.Y = var2;
      this.F = var3;
      this.S = var4;
      this.V = Objects.requireNonNull(var5, null);
      return this;
   }

   @Override
   protected TD p(p3 var1, CN7 var2) {
      long var3 = a ^ 46009392177571L;
      return new e_(
         c<"º">(this, var1, b, this.e, this.Y, c<"º">(this, -4431033105829373764L, var3), -4430443168537731562L, var3),
         new fI(this.F, this.S, this.V, 0.0, 1.5)
      );
   }

   static {
      long var3 = a ^ 38710306414538L;
      a();
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var3 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var3 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var2 = var0.doFinal("T\u0097TèlgÓëLD\u0080\u0098Så2ôÅbïµ\u0006ú\u0084\\ìr\u000e)\u0000´àÆ".getBytes("ISO-8859-1"));
      String var5 = a(var2).intern();
      byte var10001 = -1;
      b = var5;
      g = new ny(c<"ð">(c<"Z">(-223952363390425396L, var3), c<"Z">(-223952363390425396L, var3), -221824664414297267L, var3));
   }

   private static IllegalArgumentException a(IllegalArgumentException var0) {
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

   private static int i(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (d[var4] != null) {
         return var4;
      }

      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 52;
         case 1 -> 19;
         case 2 -> 4;
         case 3 -> 12;
         case 4 -> 9;
         case 5 -> 57;
         case 6 -> 7;
         case 7 -> 25;
         case 8 -> 44;
         case 9 -> 16;
         case 10 -> 43;
         case 11 -> 61;
         case 12 -> 39;
         case 13 -> 58;
         case 14 -> 29;
         case 15 -> 55;
         case 16 -> 24;
         case 17 -> 42;
         case 18 -> 62;
         case 19 -> 0;
         case 20 -> 20;
         case 21 -> 13;
         case 22 -> 36;
         case 23 -> 40;
         case 24 -> 1;
         case 25 -> 60;
         case 26 -> 6;
         case 27 -> 56;
         case 28 -> 26;
         case 29 -> 53;
         case 30 -> 34;
         case 31 -> 33;
         case 32 -> 3;
         case 33 -> 50;
         case 34 -> 59;
         case 35 -> 47;
         case 36 -> 37;
         case 37 -> 30;
         case 38 -> 10;
         case 39 -> 28;
         case 40 -> 48;
         case 41 -> 27;
         case 42 -> 51;
         case 43 -> 63;
         case 44 -> 14;
         case 45 -> 32;
         case 46 -> 8;
         case 47 -> 31;
         case 48 -> 5;
         case 49 -> 45;
         case 50 -> 41;
         case 51 -> 38;
         case 52 -> 23;
         case 53 -> 54;
         case 54 -> 11;
         case 55 -> 2;
         case 56 -> 17;
         case 57 -> 15;
         case 58 -> 22;
         case 59 -> 21;
         case 60 -> 18;
         case 61 -> 35;
         case 62 -> 49;
         default -> 46;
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

      d[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      c[0] = "nTv5";
      c[1] = "\"\\!\u001f";
      c[2] = "[\fl]";
      c[3] = "~y4_\t\u0006uv%\u0010t\u001efq,Y";
      c[4] = float.class;
      d[4] = "java/lang/Float";
      c[5] = ".,8I";
      c[6] = "_6j\u00107oT9{_PoY2{\u0010uBG0i\u001c|mA\u0012d\u0012|sA>s\u001f";
      c[7] = "`\u001f/1";
      c[8] = "y^\u000b5";
      c[9] = "\u007f\u0018G'Q";
      c[10] = "m\u000fl ";
      c[11] = "\u0017\u0016+}";
      c[12] = void.class;
      d[12] = "java/lang/Void";
      c[13] = "Gd7\u000f";
      c[14] = "!v\u0016\u0012";
      c[15] = "\u0013=\u000f)";
      c[16] = ".\u0017KK";
      c[17] = "\np)Hu\b\u0001\u007f8\u0007\u0014\u0006\nt<]";
      c[18] = "Y}Im6z\u00027@\u000et\u0001\u0007rUcbe\u0007q\td\f";
      c[19] = "-\u000f1\fi\u0014vE8o:ov\\.\u00022\u00127Y5\u0016SS)X$\u000e.\u0012,C0o";
      c[20] = "4\u00016A9-oK?\"^Vh\u000etX81bL4P\u0003ml\u000b4\u0019dg.K<\"8iiKuE2+)CN\u0019<l)\n)\u0013~,!1sB:-hC4F`iSV~Z`l(\r4S\u0003";
      c[21] = "m%?\u0018\u007f\u001fl&1\\\u0010%Pd9\u0019q\u0012/7i\u001eo|";
      c[22] = "q\u007f\u0013\u00167$$0\u0018TL6N\u007fNJ,1u\u007fWK4Oq\u007f\u0013\u00167$$0\u0018TL";
      c[23] = "^~[\u0001j\u0002Zk\u0007\u0012Q\u0019`)\u0006T+\\\u0007#D\u0014#g";
      c[24] = "{\tRu`F<\r\b1[tFT\u000b7 \u000f4\u0013\u000fmd";
      c[25] = "!\u0006zvyhzLs\u0015:\u0013vVds=i<Dl{C";
      c[26] = "z:\u00145L+!p\u001dV\tP'0\u0000o\u001dk#4V?vjp2\r8\t9 5\u0013VMo'pW1G-gxlmIjg1\u000bg\u000b*o\nUi\u0012=snUjN:\u001d1\u0011k\u00061-2\u0007m\u0017P";
      c[27] = "\u0002yaz=\u0005\u0006l=i\u0006\u0004<.</|[[$~ot`";
      c[28] = "%u\u0007y\u007f\u0017!`[jD\u0019\u001b\"Z,>I|(\u0018l6r";
      c[29] = "\u0010)\u001dUV?Kc\u00146'DH&_\u0006\u0017/\u001diTDluN X\u0006\u0012'\u0013x\u00156";
      c[30] = "\u0004\u001e\\\\f\u0001\u0004\u0013I\u001a\u0018<m\u001dU\u0003t@\u0002\u0014N_%z\u0004\rL\u000f\"\u0015\r\u0016\u0010^\u0018\u0010\u0003\u001dEYwCP\u000bRc";
      c[31] = "\u0003&9%b\u0007\u00073e6Y\u0004=qdp#YZ{&0+b";
      c[32] = "2Ga~%d;\\=/\u001fO[Wxrs14^c.\"";
   }

   private static Class j(long var0, long var2) {
      Class var5 = null;
      int var4 = i(var0, var2);
      Object var6 = c[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(d[var4], false, g6.class.getClassLoader());
            c[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field e(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field f(Class var0, String var1, Class var2) {
      Field var3 = e(var0, var1, var2);
      if (var3 != null) {
         return var3;
      }

      Class[] var4 = var0.getInterfaces();
      if (var4 != null) {
         for (int var5 = 0; var5 < var4.length; var5++) {
            var3 = f(var4[var5], var1, var2);
            if (var3 != null) {
               return var3;
            }
         }
      }

      return null;
   }

   private static Field k(long var0, long var2) {
      int var4 = i(var0, var2);
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = d[var4];
      int var7 = var6.indexOf(8);
      Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = j(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = e(var12, var10, var11);
         if (var13 != null) {
            c[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = f(var14[var15], var10, var11);
               if (var13 != null) {
                  c[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = j(1254183644137497L, 0L);
         }
      }
   }

   private static Method e(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method f(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = e(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      }

      Class[] var6 = var0.getInterfaces();
      if (var6 != null) {
         for (int var7 = 0; var7 < var6.length; var7++) {
            var5 = f(var6[var7], var1, var2, var3, var4);
            if (var5 != null) {
               return var5;
            }
         }
      }

      return null;
   }

   private static Method l(long var0, long var2) {
      int var4 = i(var0, var2);
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = d[var4];
      int var7 = var6.indexOf(8);
      Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
         var15 = j(Long.parseLong(var6.substring(var12, var17), 36), 0L);
         if (var16 < var13) {
            var14[var16] = var15;
         }

         var12 = var17 + 1;
      }

      Class var23 = var8;

      while (true) {
         Method var26 = e(var23, var10, var15, var13, var14);
         if (var26 != null) {
            c[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = j(1254183644137497L, 0L);
            break;
         }
      }

      var23 = var8;

      while (true) {
         Class[] var27;
         if ((var27 = var23.getInterfaces()) != null) {
            for (int var18 = 0; var18 < var27.length; var18++) {
               Method var19 = f(var27[var18], var10, var15, var13, var14);
               if (var19 != null) {
                  c[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = j(1254183644137497L, 0L);
         }
      }
   }

   private static MethodHandle c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'j' && var8 != 229 && var8 != 'Z' && var8 != 's') {
            var11 = l(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)c[i(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 186) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 240) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)c[i(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'j') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 229) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'Z') {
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

   private static Object c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = c(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/g6" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
