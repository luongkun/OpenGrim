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

public class Sc extends _A<KU> {
   public static final Sc e;
   public static final long k;
   public static final long z;
   private static final long a = odd.SV(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final Object[] f = new Object[27];
   private static final String[] g = new String[27];

   private Sc(byte var1, int var2, int var3) {
      long var4 = ((long)var1 << 56 | (long)var2 << 32 >>> 8 | (long)var3 << 40 >>> 40) ^ a;
      super(
         new QR(
            a<"v">(26497, 6708575657653313283L ^ var4),
            List.of(
               new FC(a<"v">(133, 1808438791342782469L ^ var4), new lR(b<"ð">(5354047648974910697L, var4), null, false)),
               new FC(a<"v">(9666, 2214721649069251907L ^ var4), new lR(b<"ð">(5354047648974910697L, var4), null, false))
            ),
            List.of()
         ),
         KU.class
      );
   }

   @Override
   public List<_A<?>> y() {
      return List.of();
   }

   public boolean x(KU var1, int var2) {
      long var3 = a ^ 98733620937413L;
      throw b<"V">(this, var2, b<"ð">(-350207930448915666L, var3), -349640672218942081L, var3);
   }

   public int x(KU param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Sc.a J
      // 03: ldc2_w 124011299734536
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w -4761688270728842521
      // 0b: lload 3
      // 0c: invokedynamic I (JJ)[La/AY; bsm=a/Sc.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 5
      // 13: iload 2
      // 14: aload 5
      // 16: ifnonnull 55
      // 19: lookupswitch 76 2 0 37 1 63
      // 34: ldc2_w -4760805261180292519
      // 37: lload 3
      // 38: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/Sc.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d: athrow
      // 3e: aload 1
      // 3f: ldc2_w -4762267867305668596
      // 42: lload 3
      // 43: invokedynamic V (Ljava/lang/Object;JJ)I bsm=a/Sc.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48: goto 55
      // 4b: ldc2_w -4760805261180292519
      // 4e: lload 3
      // 4f: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/Sc.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54: athrow
      // 55: goto 7a
      // 58: aload 1
      // 59: ldc2_w -4762088758958994144
      // 5c: lload 3
      // 5d: invokedynamic V (Ljava/lang/Object;JJ)I bsm=a/Sc.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 62: goto 7a
      // 65: aload 0
      // 66: iload 2
      // 67: ldc2_w -4761580517381389489
      // 6a: lload 3
      // 6b: invokedynamic ð (JJ)La/f9; bsm=a/Sc.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 70: ldc2_w -4762280986446449742
      // 73: lload 3
      // 74: invokedynamic V (Ljava/lang/Object;ILjava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/Sc.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 79: athrow
      // 7a: ireturn
      // try (8 -> 12): 12 a/Pl
      // try (11 -> 20): 21 a/Pl
   }

   public float s(KU var1, int var2) {
      long var3 = a ^ 113233895223734L;
      throw b<"V">(this, var2, b<"ð">(5212542219688414060L, var3), 5212613762097530380L, var3);
   }

   public CharSequence G(KU var1, int var2) {
      long var3 = a ^ 44338203521068L;
      throw b<"V">(this, var2, b<"ð">(5317085225008273047L, var3), 5317803613935224726L, var3);
   }

   public Object Q(KU var1, int var2) {
      long var3 = a ^ 28041975372724L;
      throw b<"V">(this, var2, b<"ð">(-6748740683378558121L, var3), -6749607333845783538L, var3);
   }

   static {
      long var20 = a ^ 5079407729562L;
      long var10001 = var20 ^ 137288445284817L;
      int var22 = (int)((var20 ^ 137288445284817L) >>> 56);
      int var23 = (int)((var20 ^ 137288445284817L) << 8 >>> 32);
      int var24 = (int)(var10001 << 40 >>> 40);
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
      String var15 = "°\u009b~jû_\u009c;4¬á\u008c\u008dÈê\u0019\u00106\u009e+ö~a¶÷·áüø\u0083\u00ad>/\u0010Lz²É;¾\f\u0096Ð\u001a\u0080\u0012Ä¦\u0011÷";
      int var17 = "°\u009b~jû_\u009c;4¬á\u008c\u008dÈê\u0019\u00106\u009e+ö~a¶÷·áüø\u0083\u00ad>/\u0010Lz²É;¾\f\u0096Ð\u001a\u0080\u0012Ä¦\u0011÷".length();
      char var14 = 16;
      int var13 = -1;

      while (true) {
         byte[] var19 = var11.doFinal(var15.substring(++var13, var13 + var14).getBytes("ISO-8859-1"));
         String var31 = a(var19).intern();
         byte var27 = -1;
         var18[var16++] = var31;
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
            String var5 = "\u0089£nÃâ\u0096P)ù/àú\u0018fÆÄ";
            int var6 = "\u0089£nÃâ\u0096P)ù/àú\u0018fÆÄ".length();
            byte var3 = 0;

            do {
               byte var29 = var3;
               var3 += 8;
               byte[] var7 = var5.substring(var29, var3).getBytes("ISO-8859-1");
               int var30 = var4++;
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
               byte var35 = -1;
               var0[var30] = var10004;
            } while (var3 < var6);

            z = var0[0];
            k = var0[1];
            e = new Sc((byte)var22, var23, var24);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 13003;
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
         throw new RuntimeException("a/Sc", var11);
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
         throw new RuntimeException("a/Sc" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 39;
         case 1 -> 15;
         case 2 -> 21;
         case 3 -> 58;
         case 4 -> 5;
         case 5 -> 1;
         case 6 -> 42;
         case 7 -> 38;
         case 8 -> 2;
         case 9 -> 32;
         case 10 -> 11;
         case 11 -> 0;
         case 12 -> 22;
         case 13 -> 33;
         case 14 -> 54;
         case 15 -> 4;
         case 16 -> 41;
         case 17 -> 51;
         case 18 -> 62;
         case 19 -> 60;
         case 20 -> 13;
         case 21 -> 26;
         case 22 -> 49;
         case 23 -> 56;
         case 24 -> 57;
         case 25 -> 24;
         case 26 -> 40;
         case 27 -> 29;
         case 28 -> 8;
         case 29 -> 23;
         case 30 -> 19;
         case 31 -> 46;
         case 32 -> 34;
         case 33 -> 17;
         case 34 -> 16;
         case 35 -> 27;
         case 36 -> 6;
         case 37 -> 55;
         case 38 -> 59;
         case 39 -> 28;
         case 40 -> 53;
         case 41 -> 12;
         case 42 -> 36;
         case 43 -> 30;
         case 44 -> 61;
         case 45 -> 48;
         case 46 -> 20;
         case 47 -> 14;
         case 48 -> 43;
         case 49 -> 45;
         case 50 -> 63;
         case 51 -> 25;
         case 52 -> 47;
         case 53 -> 31;
         case 54 -> 35;
         case 55 -> 37;
         case 56 -> 50;
         case 57 -> 3;
         case 58 -> 44;
         case 59 -> 18;
         case 60 -> 10;
         case 61 -> 7;
         case 62 -> 52;
         default -> 9;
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
      f[0] = "\u000fQ4)";
      f[1] = "S(9\t";
      f[2] = int.class;
      g[2] = "java/lang/Integer";
      f[3] = "FUG\u0018\u0005`MZVWyyB@X\u0014NITWT\t_eCZ";
      f[4] = "j[\u0005\u001b";
      f[5] = "E>l)";
      f[6] = "j(c\u0018";
      f[7] = "\n J_~Kj";
      f[8] = "f=\u0011o\u001cym2\u0000 }wf9\u0004z";
      f[9] = float.class;
      g[9] = "java/lang/Float";
      f[10] = boolean.class;
      g[10] = "java/lang/Boolean";
      f[11] = "apo)\u0003\u0014j\u007f~fn\u0010jcJ-\\\rn\u007fz-";
      f[12] = "\u001e\u0003\u001aEj\rO\t\u0017'K6\u001e\u0003\u001aEj\rO\t\u0017";
      f[13] = "|P;2vQy\u0001%:\u001aFE\u00015hgS&P>v%/~Q=vfL/Z#4\u001a";
      f[14] = "K9l\u0019A@\u001a3a{D{K9l\u0019A@\u001a3a";
      f[15] = ">#\f\u001b\u001e\u007f;r\u0012\u0013rq\u0007r\u0019\u0012\u0016xg4\u0003@\u000b\u0001>5U^\u0019e<w\nYr>;7\u000eP\u0015b8)\u001b\"";
      f[16] = "&w\u0018gIW#&\u0006o%Y\u001f&\rnAP\u007f`\u0017<\\)&aA\"NM$#\u001e%%\u0010c!\u00015A\u0012!~\u0006^";
      f[17] = "E23IO,\u0003(aT6\r\u0014B:Q\n0\u0015&8\u0013U7~";
      f[18] = "\u001a=|=6\\\u001flb5ZY#li4>[C*sf#\"\u001a+%x1F\u0018iz\u007fZ\u001c_n)= X[%c\u0004";
      f[19] = "vb\nHGJ0xXU>k6\u0012\u0003P\u0002V&v\u0001\u0012]QM";
      f[20] = "/VZ\u0014f7*\u0007D\u001c\n\u0006\u0016\u0007O\u001dn0vAUOsI/@\u0003Qa--\u0002\\V\nvdXY\u0013eq*[V-";
      f[21] = "\u001d\u007fhe}B\u0018.vm\u0011e$.}luEDhg>h<\u001di1 zX\u001f+n'\u0011\u0001^t`?nMKi7\\";
      f[22] = ">z2\u0005r/;+,\r\u001e2\u0007)+\u0000b:c+i_eQ8u'^bji\u007f*<$>h\u007f-@w<=uW";
      f[23] = "o\u0006\u001f|\u0013\u0013>\f\u0012\u001e\u0000(o\u0006\u001f|\u0013\u0013>\f\u0012";
      f[24] = "&\u0016\t\t#Ow\u001c\u0004k\u001ct&\u0016\t\t#Ow\u001c\u0004";
      f[25] = "}\u001fQz\u00028{\u0006D=x\bACK8\bi\"\u001f[?\u0015T";
      f[26] = "q\"puzQ (}\u0017Ljq\"puzQ (}";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, Sc.class.getClassLoader());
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
            var12 = f(585412045429142L, 0L);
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
            var23 = f(585412045429142L, 0L);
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
            var23 = f(585412045429142L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'Z' && var8 != 'k' && var8 != 240 && var8 != 'L') {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'V') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'I') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'Z') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'k') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 240) {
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
         throw new RuntimeException("a/Sc" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
