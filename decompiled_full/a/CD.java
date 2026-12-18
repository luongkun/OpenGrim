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
import org.jspecify.annotations.Nullable;

public enum CD {
   y,
   W,
   e,
   J,
   E,
   d,
   B,
   K,
   x,
   k,
   q,
   T,
   M;

   private static final int p;
   private final String A;
   private static final long b = odd.mZ(MethodHandles.lookup().lookupClass());
   private static final long[] c;
   private static final ConcurrentMap f;
   private static final Map g;
   private static final Object[] h = new Object[9];
   private static final String[] i = new String[9];

   CD(String var3) {
      this.A = var3;
   }

   public static int i(int var0) {
      long var1 = b ^ 49207012089837L;

      try {
         if ((var0 & ~p) != 0) {
            int var10002 = b<"Ù">(63584909209020623L, var1).length;
            Integer.toBinaryString(var0);
            throw new IllegalArgumentException((String)null);
         } else {
            return var0;
         }
      } catch (IllegalArgumentException var3) {
         throw b<"Ù">(var3, 63698520913375004L, var1);
      }
   }

   public static @Nullable CD c(String var0) {
      long var1 = b ^ 95495663153336L;

      for (CD var6 : b<"Ù">(-5785827848860792934L, var1)) {
         try {
            if (var6.A.equals(var0)) {
               return var6;
            }
         } catch (IllegalArgumentException var7) {
            throw b<"Ù">(var7, -5785094254360543159L, var1);
         }
      }

      return null;
   }

   public String u() {
      return this.A;
   }

   public int Y() {
      return 1 << this.ordinal();
   }

   public boolean V() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 0
      // 01: getstatic a/CD.y La/CD;
      // 04: if_acmpeq 15
      // 07: aload 0
      // 08: getstatic a/CD.K La/CD;
      // 0b: if_acmpne 1d
      // 0e: goto 15
      // 11: invokestatic a/CD.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 14: athrow
      // 15: bipush 1
      // 16: goto 1e
      // 19: invokestatic a/CD.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 1c: athrow
      // 1d: bipush 0
      // 1e: ireturn
      // try (0 -> 6): 7 java/lang/IllegalArgumentException
      // try (3 -> 11): 11 java/lang/IllegalArgumentException
   }

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      long var20 = b ^ 10460185057631L;
      long var22 = var20 ^ 59864495368405L;
      a();
      Cipher var12;
      Cipher var10000 = var12 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var13 = 1; var13 < 8; var13++) {
         var10003[var13] = (byte)(var20 << var13 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var11 = new String[26];
      int var17 = 0;
      String var16 = "µ¡©!~\u0012ÅD\bôð\u008aÄ\u0093\rÏè\u0010\"r3kD\u001f\u007f\u00ad\u0011\u009c\u0096ðp\u008c[\u000f\u0010F4YKcH\u0086#à`\u0003yîí\u000bÈ\b$\u0015\u0097\u000ebÎaº\u0010\u008eþëÆÒÉ'y\u0083ÑÖIØ¾\u009e¹\u0010i|\u0096³\u0004\u00924¨R0TÑ\u000fËw\u0015\u0010¸!v-üð7<ÐOTúv#þÉ\u0010@¤3©\u0017?÷\u0017\u0085\u009c<dxãf\u0018\u0010AAYâ\u0019\u0015Þ\bYágTû}9,\b'ä±Ïµ\u001eÍ`\u0010\u008d\u0090'°0Ö-XË|Ýuî6\u0001T\u0010r\u000bÂì\u0016tÑ½\u008cÇ^«{òwÏ\b\u008dâ\u0005\u0092\u0098\u009aËÐ\u0010{ÅÅy\u001f^\u0080¡á×\"zÕ|\u008d6\u0010rkGuU*Ê\nêº6\u0016,DaÐ\bl;\u0096?\r\u0006ÆL\bñ;\u0096`F\u0098¼\u001b\u0010øY7¦\u0096\u009d>²\u0086½öÃ\u0001\u001a¼®\u0010Z3(\u008cý²OGCì\\ù\u0011¾\u001e\u0080\b! \u0017õò4t\u0084\bmÚ¦bNå+\u009d\bÓà\u009cUÊïMA\b\u007fÇ_$.\u0088.;";
      int var18 = "µ¡©!~\u0012ÅD\bôð\u008aÄ\u0093\rÏè\u0010\"r3kD\u001f\u007f\u00ad\u0011\u009c\u0096ðp\u008c[\u000f\u0010F4YKcH\u0086#à`\u0003yîí\u000bÈ\b$\u0015\u0097\u000ebÎaº\u0010\u008eþëÆÒÉ'y\u0083ÑÖIØ¾\u009e¹\u0010i|\u0096³\u0004\u00924¨R0TÑ\u000fËw\u0015\u0010¸!v-üð7<ÐOTúv#þÉ\u0010@¤3©\u0017?÷\u0017\u0085\u009c<dxãf\u0018\u0010AAYâ\u0019\u0015Þ\bYágTû}9,\b'ä±Ïµ\u001eÍ`\u0010\u008d\u0090'°0Ö-XË|Ýuî6\u0001T\u0010r\u000bÂì\u0016tÑ½\u008cÇ^«{òwÏ\b\u008dâ\u0005\u0092\u0098\u009aËÐ\u0010{ÅÅy\u001f^\u0080¡á×\"zÕ|\u008d6\u0010rkGuU*Ê\nêº6\u0016,DaÐ\bl;\u0096?\r\u0006ÆL\bñ;\u0096`F\u0098¼\u001b\u0010øY7¦\u0096\u009d>²\u0086½öÃ\u0001\u001a¼®\u0010Z3(\u008cý²OGCì\\ù\u0011¾\u001e\u0080\b! \u0017õò4t\u0084\bmÚ¦bNå+\u009d\bÓà\u009cUÊïMA\b\u007fÇ_$.\u0088.;"
         .length();
      char var15 = '\b';
      int var26 = -1;

      label54:
      while (true) {
         String var27 = var16.substring(++var26, var26 + var15);
         int var10001 = -1;

         while (true) {
            byte[] var19 = var12.doFinal(var27.getBytes("ISO-8859-1"));
            String var38 = a(var19).intern();
            switch (var10001) {
               case 0:
                  var11[var17++] = var38;
                  if ((var26 += var15) >= var18) {
                     g = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var20 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[8];
                     int var3 = 0;
                     String var4 = "\u0014nô0éö\u009cWG¦\u008f^×î±2dßô\u0084K\tÞåþ\t¦Æ\u008fÈÊ\u0013/Dy\u001ex\u009bEì\u009dfçà\u0002ÁDç";
                     int var5 = "\u0014nô0éö\u009cWG¦\u008f^×î±2dßô\u0084K\tÞåþ\t¦Æ\u008fÈÊ\u0013/Dy\u001ex\u009bEì\u009dfçà\u0002ÁDç".length();
                     byte var2 = 0;

                     label36:
                     while (true) {
                        var10001 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
                        long[] var30 = var6;
                        var10001 = var3++;
                        long var42 = (var7[0] & 255L) << 56
                           | (var7[1] & 255L) << 48
                           | (var7[2] & 255L) << 40
                           | (var7[3] & 255L) << 32
                           | (var7[4] & 255L) << 24
                           | (var7[5] & 255L) << 16
                           | (var7[6] & 255L) << 8
                           | var7[7] & 255L;
                        byte var45 = -1;

                        while (true) {
                           long var8 = var42;
                           byte[] var10 = var0.doFinal(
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
                           long var47 = (var10[0] & 255L) << 56
                              | (var10[1] & 255L) << 48
                              | (var10[2] & 255L) << 40
                              | (var10[3] & 255L) << 32
                              | (var10[4] & 255L) << 24
                              | (var10[5] & 255L) << 16
                              | (var10[6] & 255L) << 8
                              | var10[7] & 255L;
                           switch (var45) {
                              case 0:
                                 var30[var10001] = var47;
                                 if (var2 >= var5) {
                                    c = var6;
                                    f = new ConcurrentHashMap();
                                    y = new CD(var11[16]);
                                    W = new CD(var11[23]);
                                    e = new CD(var11[17]);
                                    J = new CD(var11[7]);
                                    E = new CD(var11[9]);
                                    d = new CD(var11[8]);
                                    B = new CD(var11[11]);
                                    K = new CD(var11[15]);
                                    x = new CD(var11[6]);
                                    k = new CD(var11[10]);
                                    q = new CD(var11[1]);
                                    T = new CD(var11[4]);
                                    M = new CD(var11[18]);
                                    p = (1 << b<"Ù">(-8767449229194023299L, var20).length) - 1;
                                    return;
                                 }
                                 break;
                              default:
                                 var30[var10001] = var47;
                                 if (var2 < var5) {
                                    continue label36;
                                 }

                                 var4 = "\u0005ê\u0002\u009a\u008dz\u001eÍ)B÷s\fü/î";
                                 var5 = "\u0005ê\u0002\u009a\u008dz\u001eÍ)B÷s\fü/î".length();
                                 var2 = 0;
                           }

                           byte var36 = var2;
                           var2 += 8;
                           var7 = var4.substring(var36, var2).getBytes("ISO-8859-1");
                           var30 = var6;
                           var10001 = var3++;
                           var42 = (var7[0] & 255L) << 56
                              | (var7[1] & 255L) << 48
                              | (var7[2] & 255L) << 40
                              | (var7[3] & 255L) << 32
                              | (var7[4] & 255L) << 24
                              | (var7[5] & 255L) << 16
                              | (var7[6] & 255L) << 8
                              | var7[7] & 255L;
                           var45 = 0;
                        }
                     }
                  }

                  var15 = var16.charAt(var26);
                  break;
               default:
                  var11[var17++] = var38;
                  if ((var26 += var15) < var18) {
                     var15 = var16.charAt(var26);
                     continue label54;
                  }

                  var16 = "+\u009e]\u00801\u0097^m\u0010ö(\u0085¡\u0085}'\u0091´rßÆ\u001a}lk";
                  var18 = "+\u009e]\u00801\u0097^m\u0010ö(\u0085¡\u0085}'\u0091´rßÆ\u001a}lk".length();
                  var15 = '\b';
                  var26 = -1;
            }

            var27 = var16.substring(++var26, var26 + var15);
            var10001 = 0;
         }
      }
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

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 29787;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = f.get(var14);
      if (var10000 != null) {
         return (Integer)var10000;
      }

      byte[] var4 = new byte[]{
         (byte)(var1 >>> 56),
         (byte)(var1 >>> 48),
         (byte)(var1 >>> 40),
         (byte)(var1 >>> 32),
         (byte)(var1 >>> 24),
         (byte)(var1 >>> 16),
         (byte)(var1 >>> 8),
         (byte)var1
      };
      long var5 = c[var3];
      byte[] var7 = new byte[]{
         (byte)(var5 >>> 56),
         (byte)(var5 >>> 48),
         (byte)(var5 >>> 40),
         (byte)(var5 >>> 32),
         (byte)(var5 >>> 24),
         (byte)(var5 >>> 16),
         (byte)(var5 >>> 8),
         (byte)var5
      };
      Long var8 = Thread.currentThread().threadId();
      Object[] var9 = (Object[])g.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            g.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/CD", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = f.putIfAbsent(var14, var17);
      if (var10000 == null) {
         var10000 = var17;
      }

      return (Integer)var10000;
   }

   private static int a(int var0, long var1, int var3, int var4, long var5) {
      if (var0 == var4 && var1 == var5) {
         return var3;
      } else {
         throw new IllegalArgumentException();
      }
   }

   private static int a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = a(var4, var5);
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
         throw new RuntimeException("a/CD" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (i[var4] != null) {
         return var4;
      }

      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 5;
         case 1 -> 2;
         case 2 -> 9;
         case 3 -> 44;
         case 4 -> 10;
         case 5 -> 40;
         case 6 -> 57;
         case 7 -> 19;
         case 8 -> 25;
         case 9 -> 12;
         case 10 -> 11;
         case 11 -> 37;
         case 12 -> 62;
         case 13 -> 46;
         case 14 -> 28;
         case 15 -> 4;
         case 16 -> 23;
         case 17 -> 24;
         case 18 -> 54;
         case 19 -> 45;
         case 20 -> 38;
         case 21 -> 53;
         case 22 -> 14;
         case 23 -> 15;
         case 24 -> 0;
         case 25 -> 36;
         case 26 -> 22;
         case 27 -> 47;
         case 28 -> 30;
         case 29 -> 63;
         case 30 -> 56;
         case 31 -> 58;
         case 32 -> 59;
         case 33 -> 35;
         case 34 -> 48;
         case 35 -> 29;
         case 36 -> 39;
         case 37 -> 6;
         case 38 -> 26;
         case 39 -> 1;
         case 40 -> 20;
         case 41 -> 33;
         case 42 -> 27;
         case 43 -> 32;
         case 44 -> 34;
         case 45 -> 52;
         case 46 -> 55;
         case 47 -> 49;
         case 48 -> 7;
         case 49 -> 13;
         case 50 -> 16;
         case 51 -> 61;
         case 52 -> 8;
         case 53 -> 21;
         case 54 -> 50;
         case 55 -> 51;
         case 56 -> 3;
         case 57 -> 17;
         case 58 -> 42;
         case 59 -> 18;
         case 60 -> 31;
         case 61 -> 43;
         case 62 -> 60;
         default -> 41;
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

      i[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      h[0] = "^\u001frg";
      h[1] = "JS\n@aS*";
      h[2] = "M$\u001cDJ08\u0004\u0017K[\u007fY\n\u001c@_%-";
      h[3] = "\u0003\u0019%N?0c";
      h[4] = "\"</Ae\u000b)3>\u000e\u0002\u000b$8>A'&::,M.\t<\u0018!C.\u0017<46N";
      h[5] = "%\f%7v3.\u00034x\u0017=%\b0\"";
      h[6] = "5J\u0017aR7$U\u0019\nFn<FEq8==IYwBh8\u0000N\n";
      h[7] = "c\u001bn\u0005wUr\u0004`nZe7\u0013/\u0014{[4S \u0002\u001d_k\u0018 \u0013g\nnQ7n";
      h[8] = "}d<\\?Bl{27<r*h3Li\u0019pd|\u0006UHm%x\u000b>\u0012aj27";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = h[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(i[var4], false, CD.class.getClassLoader());
            h[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field a(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field b(Class var0, String var1, Class var2) {
      Field var3 = a(var0, var1, var2);
      if (var3 != null) {
         return var3;
      }

      Class[] var4 = var0.getInterfaces();
      if (var4 != null) {
         for (int var5 = 0; var5 < var4.length; var5++) {
            var3 = b(var4[var5], var1, var2);
            if (var3 != null) {
               return var3;
            }
         }
      }

      return null;
   }

   private static Field c(long var0, long var2) {
      int var4 = a(var0, var2);
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = i[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            h[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  h[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(413666845624343L, 0L);
         }
      }
   }

   private static Method a(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method b(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = a(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      }

      Class[] var6 = var0.getInterfaces();
      if (var6 != null) {
         for (int var7 = 0; var7 < var6.length; var7++) {
            var5 = b(var6[var7], var1, var2, var3, var4);
            if (var5 != null) {
               return var5;
            }
         }
      }

      return null;
   }

   private static Method d(long var0, long var2) {
      int var4 = a(var0, var2);
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = i[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
         var15 = b(Long.parseLong(var6.substring(var12, var17), 36), 0L);
         if (var16 < var13) {
            var14[var16] = var15;
         }

         var12 = var17 + 1;
      }

      Class var23 = var8;

      while (true) {
         Method var26 = a(var23, var10, var15, var13, var14);
         if (var26 != null) {
            h[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(413666845624343L, 0L);
            break;
         }
      }

      var23 = var8;

      while (true) {
         Class[] var27;
         if ((var27 = var23.getInterfaces()) != null) {
            for (int var18 = 0; var18 < var27.length; var18++) {
               Method var19 = b(var27[var18], var10, var15, var13, var14);
               if (var19 != null) {
                  h[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(413666845624343L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 232 && var8 != 204 && var8 != 200 && var8 != 202) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)h[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 222) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 217) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)h[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 232) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 204) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 200) {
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

   private static Object a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = a(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/CD" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
