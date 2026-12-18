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

public class _C extends _A<dU> {
   public static final _C F;
   public static final long r;
   public static final long V;
   private static final long a = odd.dJ(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[25];
   private static final String[] f = new String[25];

   private _C(long var1) {
      var1 = a ^ var1;
      super(
         new QR(
            a<"a">(2287, 6891818566498805108L ^ var1),
            List.of(
               new FC(a<"a">(21758, 6304963267495737702L ^ var1), new lR(b<"$">(6858115050442275347L, var1), null, false)),
               new FC(a<"a">(3944, 3607851183308301041L ^ var1), new lR(b<"$">(6857549068339192224L, var1), null, false))
            ),
            List.of()
         ),
         dU.class
      );
   }

   @Override
   public List<_A<?>> y() {
      return List.of();
   }

   public boolean h(dU var1, int var2) {
      long var3 = a ^ 58974649089363L;
      throw b<"s">(this, var2, b<"$">(-870801766964520914L, var3), -869914070883213266L, var3);
   }

   public int P(dU param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/_C.a J
      // 03: ldc2_w 82659698996907
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w 8652371187301090575
      // 0b: lload 3
      // 0c: invokedynamic ü (JJ)Ljava/lang/String; bsm=a/_C.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 5
      // 13: iload 2
      // 14: aload 5
      // 16: ifnonnull 47
      // 19: lookupswitch 49 1 0 29
      // 2c: ldc2_w 8652935421301676404
      // 2f: lload 3
      // 30: invokedynamic ü (Ljava/lang/Object;JJ)La/Pl; bsm=a/_C.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: athrow
      // 36: aload 1
      // 37: invokevirtual a/dU.IO ()I
      // 3a: goto 47
      // 3d: ldc2_w 8652935421301676404
      // 40: lload 3
      // 41: invokedynamic ü (Ljava/lang/Object;JJ)La/Pl; bsm=a/_C.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46: athrow
      // 47: goto 5f
      // 4a: aload 0
      // 4b: iload 2
      // 4c: ldc2_w 8652429658452794668
      // 4f: lload 3
      // 50: invokedynamic $ (JJ)La/f9; bsm=a/_C.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55: ldc2_w 8652839079716121558
      // 58: lload 3
      // 59: invokedynamic s (Ljava/lang/Object;ILjava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/_C.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e: athrow
      // 5f: ireturn
      // try (8 -> 12): 12 a/Pl
      // try (11 -> 18): 19 a/Pl
   }

   public float s(dU var1, int var2) {
      long var3 = a ^ 23834556480971L;
      throw b<"s">(this, var2, b<"$">(3707480313026794673L, var3), 3707959807016411318L, var3);
   }

   public CharSequence r(dU var1, int var2) {
      long var3 = a ^ 133325104831679L;

      try {
         switch (var2) {
            case 1:
               return var1.mX();
         }
      } catch (Pl var5) {
         throw b<"ü">(var5, -3314274923825237152L, var3);
      }

      throw b<"s">(this, var2, b<"$">(-3314179528931431285L, var3), -3314300626956631614L, var3);
   }

   public Object M(dU var1, int var2) {
      long var3 = a ^ 103569563484837L;
      throw b<"s">(this, var2, b<"$">(873171153465124372L, var3), 872319899897995224L, var3);
   }

   static {
      long var20 = a ^ 19445626556575L;
      long var22 = var20 ^ 114100240617398L;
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
      String var15 = "÷Rô[þ9·\u0098;\u009eÒÄ·'\u0089É\u0010´è1î²\u009e\fsJÚm\u009c-ÔLv Pb\u0080Â^ãMbµ\u0016\\¡ÆH·÷£02ªý\u0080ºÝ\"\u0093\u0095\u0089Æ1#¼";
      int var17 = "÷Rô[þ9·\u0098;\u009eÒÄ·'\u0089É\u0010´è1î²\u009e\fsJÚm\u009c-ÔLv Pb\u0080Â^ãMbµ\u0016\\¡ÆH·÷£02ªý\u0080ºÝ\"\u0093\u0095\u0089Æ1#¼".length();
      char var14 = 16;
      int var13 = -1;

      while (true) {
         byte[] var19 = var11.doFinal(var15.substring(++var13, var13 + var14).getBytes("ISO-8859-1"));
         String var29 = a(var19).intern();
         int var10001 = -1;
         var18[var16++] = var29;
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
            long[] var0 = new long[2];
            int var4 = 0;
            String var5 = "\u0084x\u00196pöî\u0081ò\u0003\u009e6\u0013PH\u008b";
            int var6 = "\u0084x\u00196pöî\u0081ò\u0003\u009e6\u0013PH\u008b".length();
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
               byte var33 = -1;
               var0[var10001] = var10004;
            } while (var3 < var6);

            r = var0[0];
            V = var0[1];
            F = new _C(var22);
            return;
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 12976;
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
         throw new RuntimeException("a/_C", var11);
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
         throw new RuntimeException("a/_C" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 4;
         case 1 -> 63;
         case 2 -> 33;
         case 3 -> 31;
         case 4 -> 61;
         case 5 -> 36;
         case 6 -> 30;
         case 7 -> 43;
         case 8 -> 14;
         case 9 -> 25;
         case 10 -> 9;
         case 11 -> 47;
         case 12 -> 26;
         case 13 -> 23;
         case 14 -> 8;
         case 15 -> 40;
         case 16 -> 41;
         case 17 -> 18;
         case 18 -> 38;
         case 19 -> 27;
         case 20 -> 55;
         case 21 -> 53;
         case 22 -> 51;
         case 23 -> 32;
         case 24 -> 50;
         case 25 -> 15;
         case 26 -> 17;
         case 27 -> 21;
         case 28 -> 0;
         case 29 -> 57;
         case 30 -> 56;
         case 31 -> 11;
         case 32 -> 10;
         case 33 -> 45;
         case 34 -> 59;
         case 35 -> 37;
         case 36 -> 35;
         case 37 -> 7;
         case 38 -> 44;
         case 39 -> 54;
         case 40 -> 6;
         case 41 -> 20;
         case 42 -> 5;
         case 43 -> 62;
         case 44 -> 46;
         case 45 -> 19;
         case 46 -> 1;
         case 47 -> 3;
         case 48 -> 28;
         case 49 -> 52;
         case 50 -> 60;
         case 51 -> 22;
         case 52 -> 42;
         case 53 -> 24;
         case 54 -> 58;
         case 55 -> 39;
         case 56 -> 2;
         case 57 -> 34;
         case 58 -> 12;
         case 59 -> 49;
         case 60 -> 48;
         case 61 -> 13;
         case 62 -> 16;
         default -> 29;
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
      e[0] = "T0Rm";
      e[1] = "\u0014|N\b";
      e[2] = ")Gke";
      e[3] = int.class;
      f[3] = "java/lang/Integer";
      e[4] = "-~.vF=&q?9+9&m\u000br\u0019$\"q;r";
      e[5] = "LK&kS\u0006GD7$/\u001fH^9g\u0018/^I5z\t\u0003ID";
      e[6] = "\u0011\r%\u0017\u001cE\u001a\u00024X}K\u0011\t0\u0002";
      e[7] = "qq\u0006r";
      e[8] = float.class;
      f[8] = "java/lang/Float";
      e[9] = "bg8\u0002`";
      e[10] = "Q\"e.\rvZ-tapnI*}(";
      e[11] = boolean.class;
      f[11] = "java/lang/Boolean";
      e[12] = "^p\u0004_j}\tyE\u0007\u000etgs\u001b\u001dv{[+\u001a\u000bi\u0017X,\u0000\u0004ih\u00197\u0007e5jV0\u001d\u000fmx\u0006*{";
      e[13] = "CZE>|R\u0014S\u0004f\u0018Qz^Qf`WA\u001e\u0003jf8G\bX|w\u0003\u0007ZTz\u0018";
      e[14] = "\u0011\u0014k\u0016($P\u000flw\u0012[\u0011\u0014k\u0016($P\u000fl";
      e[15] = "-9>@K\u001dz0\u007f\u0018/\u0017\u00149=CS\u0018td~\u001bSw.`9\u0002CKva/\u001d/Hsn=\u000bT\u0017tq<z";
      e[16] = "|_L|RQ=DK\u001dL.|_L|RQ=DK";
      e[17] = "\u001c\u0017\u001a4IUK\u001e[l-z%\u0017\u00197QPEJZoQ?\u001fN\u001dvA\u0003GO\u000bi-\u0003GP\u0004oFECC\u0001\u000e";
      e[18] = "\u00050'jjCR9f2\u000eR<0$irF\\mg1r)\u0006i (b\u0015^h67\u000e\u0017\u000736*bYXr;P";
      e[19] = "jLyHu.=E8\u0010\u0011>SLzKm+3\u00119\u0013mDi\u0015~\n}x1\u0014h\u0015\u0011\u007f>\u0016j\tr=m\u0012~r";
      e[20] = "~ZDF\u0016;)S\u0005\u001er\tGZGE\u000e>'\u0007\u0004\u001d\u000eQ}\u0003C\u0004\u001em%\u0002U\u001brk'\u001bC\u0010N3&\r\\|";
      e[21] = "9\u000b\tc<\u0005?\u001c\u0013~@\u0005\u0007LI*2\u0016=\u000eHc!o";
      e[22] = "Yt\u0014F{s\u0018o\u0013'_\fYt\u0014F{s\u0018o\u0013";
      e[23] = "\\2K@td\u001d)L!|\u001b\\2K@td\u001d)L";
      e[24] = "\u0006G-kU\u0005G\\*\nxz\u0006G-kU\u0005G\\*";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4], false, _C.class.getClassLoader());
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
            var12 = f(462310495920957L, 0L);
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
            var23 = f(462310495920957L, 0L);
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
            var23 = f(462310495920957L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'K' && var8 != 'X' && var8 != '$' && var8 != 192) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)e[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 's') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 252) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)e[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'K') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'X') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == '$') {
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
         throw new RuntimeException("a/_C" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
