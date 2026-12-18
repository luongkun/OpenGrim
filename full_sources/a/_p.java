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

public class _p extends _A<lU> {
   public static final _p i;
   public static final long e;
   public static final long y;
   private static final long a = odd.YJ(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final Object[] f = new Object[24];
   private static final String[] g = new String[24];

   private _p(long var1) {
      var1 = a ^ var1;
      super(
         new QR(
            a<"g">(23257, 4704642745662011685L ^ var1),
            List.of(
               new FC(a<"g">(13922, 1760624672607114653L ^ var1), new lR(b<"ü">(7668099709518368058L, var1), null, false)),
               new FC(a<"g">(8501, 947448662821831371L ^ var1), new lR(b<"ü">(7668862337066777880L, var1), null, false))
            ),
            List.of()
         ),
         lU.class
      );
   }

   @Override
   public List<_A<?>> y() {
      return List.of();
   }

   public boolean C(lU var1, int var2) {
      long var3 = a ^ 52567011532771L;
      throw b<"Ç">(this, var2, b<"ü">(-7254893317573087144L, var3), -7253560129767916705L, var3);
   }

   public int I(lU param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/_p.a J
      // 03: ldc2_w 7186987788043
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w -6649068078508261035
      // 0b: lload 3
      // 0c: invokedynamic E (JJ)I bsm=a/_p.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 5
      // 13: iload 2
      // 14: iload 5
      // 16: ifeq 47
      // 19: lookupswitch 49 1 0 29
      // 2c: ldc2_w -6649304802383413643
      // 2f: lload 3
      // 30: invokedynamic E (Ljava/lang/Object;JJ)La/Pl; bsm=a/_p.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: athrow
      // 36: aload 1
      // 37: invokevirtual a/lU.Ix ()I
      // 3a: goto 47
      // 3d: ldc2_w -6649304802383413643
      // 40: lload 3
      // 41: invokedynamic E (Ljava/lang/Object;JJ)La/Pl; bsm=a/_p.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46: athrow
      // 47: goto 5f
      // 4a: aload 0
      // 4b: iload 2
      // 4c: ldc2_w -6647662043580103442
      // 4f: lload 3
      // 50: invokedynamic ü (JJ)La/f9; bsm=a/_p.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55: ldc2_w -6647871359845596233
      // 58: lload 3
      // 59: invokedynamic Ç (Ljava/lang/Object;ILjava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/_p.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e: athrow
      // 5f: ireturn
      // try (8 -> 12): 12 a/Pl
      // try (11 -> 18): 19 a/Pl
   }

   public float x(lU var1, int var2) {
      long var3 = a ^ 19038456748130L;
      throw b<"Ç">(this, var2, b<"ü">(-7145096360818885442L, var3), -7145220423519552290L, var3);
   }

   public CharSequence r(lU var1, int var2) {
      long var3 = a ^ 24760518540330L;

      try {
         switch (var2) {
            case 1:
               return var1.iO();
         }
      } catch (Pl var5) {
         throw b<"E">(var5, 8690254648618050900L, var3);
      }

      throw b<"Ç">(this, var2, b<"ü">(8689703449008189421L, var3), 8691688019483875478L, var3);
   }

   public Object u(lU var1, int var2) {
      long var3 = a ^ 135657013283403L;
      throw b<"Ç">(this, var2, b<"ü">(-8142740995084842905L, var3), -8142937141473366281L, var3);
   }

   static {
      long var20 = a ^ 11821561517061L;
      long var22 = var20 ^ 98825022865003L;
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
      String var15 = "fG\u0092a\u0019`/-\u0015Ã!\u0003äá¶\u0016\u0010\u0013\u0011M)¦¦²¯¾8X$}ø4` 0\u0097\u008f°ÆÎº`7ó)\u0017ÃI±»Äµ\u0093ýu\u0081\\\u0014ÌÖë±Ù\tÄÿ";
      int var17 = "fG\u0092a\u0019`/-\u0015Ã!\u0003äá¶\u0016\u0010\u0013\u0011M)¦¦²¯¾8X$}ø4` 0\u0097\u008f°ÆÎº`7ó)\u0017ÃI±»Äµ\u0093ýu\u0081\\\u0014ÌÖë±Ù\tÄÿ"
         .length();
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
            String var5 = "j\u00810\u009c\u0080ªæ\u001d©ÎB\u008dGs[\u0017";
            int var6 = "j\u00810\u009c\u0080ªæ\u001d©ÎB\u008dGs[\u0017".length();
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

            e = var0[1];
            y = var0[0];
            i = new _p(var22);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 18832;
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
         throw new RuntimeException("a/_p", var11);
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
         throw new RuntimeException("a/_p" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 9;
         case 1 -> 25;
         case 2 -> 1;
         case 3 -> 50;
         case 4 -> 23;
         case 5 -> 55;
         case 6 -> 10;
         case 7 -> 45;
         case 8 -> 31;
         case 9 -> 34;
         case 10 -> 11;
         case 11 -> 51;
         case 12 -> 63;
         case 13 -> 0;
         case 14 -> 29;
         case 15 -> 12;
         case 16 -> 58;
         case 17 -> 49;
         case 18 -> 3;
         case 19 -> 52;
         case 20 -> 54;
         case 21 -> 48;
         case 22 -> 37;
         case 23 -> 15;
         case 24 -> 24;
         case 25 -> 53;
         case 26 -> 61;
         case 27 -> 46;
         case 28 -> 7;
         case 29 -> 19;
         case 30 -> 2;
         case 31 -> 56;
         case 32 -> 16;
         case 33 -> 35;
         case 34 -> 60;
         case 35 -> 21;
         case 36 -> 13;
         case 37 -> 30;
         case 38 -> 26;
         case 39 -> 41;
         case 40 -> 20;
         case 41 -> 17;
         case 42 -> 36;
         case 43 -> 33;
         case 44 -> 40;
         case 45 -> 43;
         case 46 -> 6;
         case 47 -> 62;
         case 48 -> 14;
         case 49 -> 4;
         case 50 -> 5;
         case 51 -> 42;
         case 52 -> 27;
         case 53 -> 38;
         case 54 -> 57;
         case 55 -> 39;
         case 56 -> 18;
         case 57 -> 22;
         case 58 -> 32;
         case 59 -> 28;
         case 60 -> 47;
         case 61 -> 59;
         case 62 -> 8;
         default -> 44;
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
      f[0] = "I\u000e\u0019N";
      f[1] = int.class;
      g[1] = "java/lang/Integer";
      f[2] = "\f=r'";
      f[3] = "/<\u0014k44$3\u0005$H-+)\u000bg\u007f\u001d=>\u0007zn1*3";
      f[4] = "\u0013\u000b.v";
      f[5] = "\u001a\u000e\u0017g_\u0010\u0011\u0001\u0006(>\u001e\u001a\n\u0002r";
      f[6] = "\u00038V\u001b";
      f[7] = ";^V\t";
      f[8] = "\u0010\u0001!\u001f\bf\u001b\u000e0Peb\u001b\u0012\u0004\u001bW\u007f\u001f\u000e4\u001b";
      f[9] = boolean.class;
      g[9] = "java/lang/Boolean";
      f[10] = float.class;
      g[10] = "java/lang/Float";
      f[11] = "`i ?k\\b-v\u0006~;?tqywP?p\u007ff\u0017\u0007dsnf|\u0007`}q\u0006";
      f[12] = "+\u0016B6\u0004EwOF>\u007fj\u0012KZ(\u001dL`\u0017\u0003,\u0015";
      f[13] = "m\u0001\u0012dB\u001f1X\u0016l9\u0014T\\\nz[\u0016&\u0000S~S";
      f[14] = "r V\f^apd\u00005X\u0006+&VG\u0018\u007f &\nZ\"?*;\u0004VKxj&\u00075\u001c<`1\t\u0004\u0012lmgg";
      f[15] = "u\u0018\u0016n_\u000f+\u0005\u0014z?-HAHp\\\n!\u0006\bm_i";
      f[16] = "|\u001b_XS\u001b~_\taL|&Z\u000f\u0002L\u0015a\u001a\u0012\u0001/E{\u001d\f\u001a]\u0019\"\u0019\u0004a\u0015\u0019n\b\n\u000e@\u001d.\u0013n";
      f[17] = "Mka%#\u007fO/7\u001c\u0014\u0018\u0014manea\u001fm=s_!\u0015p3\u007f6fUm0\u001ca~Ar3l5&OxP";
      f[18] = "|3]/@\u001a jY';\u0007EnE1Y\u001372\u001c5Q";
      f[19] = "f\u001c*`3<:E.hH\r_A2~*5-\u001dkz\"";
      f[20] = "FB\u0011\"gAD\u0006G\u001bk&\u001fD\u0011i!_\u0014DMt\u001b\u001f\u001eYCxrX^D@\u001b$D\u0015\u0006Qv YIQ ";
      f[21] = "gq?f$\u001d;(;n_%^,'x=\u0014,p~|5";
      f[22] = "!$(y`.#`~@aIx\"(2&0s\"t/\u001cpy?z#u79\"y@ pz%%0c*8e\u0019";
      f[23] = "}v,\u001f:p\u007f2z&\u0007\u0017$p,T|n/ppIF.%m~E/iep}&\u007f,\u007fo~O8lbl\u001d";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, _p.class.getClassLoader());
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
            var12 = f(409122185298447L, 0L);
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
            var23 = f(409122185298447L, 0L);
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
            var23 = f(409122185298447L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 249 && var8 != 221 && var8 != 252 && var8 != 'w') {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 199) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'E') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 249) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 221) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 252) {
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
         throw new RuntimeException("a/_p" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
