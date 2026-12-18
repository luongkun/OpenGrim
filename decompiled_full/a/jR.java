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

public enum jR {
   E,
   h,
   R,
   y,
   D,
   i,
   V,
   e,
   H,
   W,
   A,
   d,
   b,
   P,
   c,
   n,
   I,
   w,
   x,
   v,
   F;

   private final @Nullable String N;
   private static final long a = odd.nZ(MethodHandles.lookup().lookupClass());
   private static final long[] f;
   private static final ConcurrentMap g;
   private static final Map j;
   private static final Object[] k = new Object[12];
   private static final String[] l = new String[12];

   jR(@Nullable String var3) {
      this.N = var3;
   }

   public @Nullable String k() {
      return this.N;
   }

   public static @Nullable jR t(String param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/jR.a J
      // 03: ldc2_w 64004835589203
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -458494095808422407
      // 0b: lload 1
      // 0c: invokedynamic Û (JJ)[La/jR; bsm=a/jR.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 4
      // 13: ldc2_w -458420199626843264
      // 16: lload 1
      // 17: invokedynamic Û (JJ)Ljava/lang/String; bsm=a/jR.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c: aload 4
      // 1e: arraylength
      // 1f: istore 5
      // 21: astore 3
      // 22: bipush 0
      // 23: istore 6
      // 25: iload 6
      // 27: iload 5
      // 29: if_icmpge 64
      // 2c: aload 4
      // 2e: iload 6
      // 30: aaload
      // 31: astore 7
      // 33: aload 3
      // 34: ifnonnull 60
      // 37: aload 0
      // 38: aload 7
      // 3a: getfield a/jR.N Ljava/lang/String;
      // 3d: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 40: ifeq 5d
      // 43: goto 50
      // 46: ldc2_w -458308153935160022
      // 49: lload 1
      // 4a: invokedynamic Û (Ljava/lang/Object;JJ)La/Pl; bsm=a/jR.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f: athrow
      // 50: aload 7
      // 52: areturn
      // 53: ldc2_w -458308153935160022
      // 56: lload 1
      // 57: invokedynamic Û (Ljava/lang/Object;JJ)La/Pl; bsm=a/jR.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c: athrow
      // 5d: iinc 6 1
      // 60: aload 3
      // 61: ifnull 25
      // 64: aconst_null
      // 65: areturn
      // try (24 -> 31): 32 a/Pl
      // try (26 -> 38): 38 a/Pl
   }

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      long var20 = a ^ 48101932583425L;
      long var22 = var20 ^ 71638516205761L;
      a();
      Cipher var12;
      Cipher var10000 = var12 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var13 = 1; var13 < 8; var13++) {
         var10003[var13] = (byte)(var20 << var13 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var11 = new String[40];
      int var17 = 0;
      String var16 = "pwÁM×ÊÛ+\bV\u0001\u0084B¨\u0095ð3\b\u00adaxà\u0004Ù\u000eÊ\b§g¯W\u0094nßz\u0010È\\³Jbn\u0019+\u0086nâàü\u0096Â\f\b5^\noùÔÐH\b\u009c{ñ#\u0007\u007f\u009aV\b÷÷B¿\u0090\u0011\u008a`\u0010£\u0018FJÔ«\u008e\\ò\u0088èôr\u008fB¢\u0010¨0u\\\u0081\u0097Äý\u000eJ¾`LÜ¤:\b\u000f\u000e>ÀêR\u008e\u001a\b\u0015<äÏ\u0086ã£½\u0010\u001cO\u001f\u009egþA\u0017´Ú°óÏ$°×\b°\u0017$R\u0005ì§k\bo7@kÿ\u0085r÷\b\fH`®_¤\u0017\u0013\b¶\u008eW\u008e\u009c\u009b_]\bä\u008eñ\u000e£:·:\bÀþl\u0086Òt\\\u000f\bûZkc\u0081ÉXæ\béWÛÊRõó,\b(\u009bn®ô\u0088¾è\b¬é\u0010\u0006§\u0089e/\u0010a\u0015é\u0097ü¡Í¡\u0090LÜé!4K$\b\u0082\u0010\u0083Ê\u0095ß\u0007d\b\u001a^\u001d\u008b\u00ad³É=\bÈDà<v&³\u007f\u0010Ãµ´ÿ\u0007\u0006ÒöÂÞåü®á#\u0098\bÐª\u0094«\u001fê\u000b\u0001\b!4^¬\u00ad'Òo\b\u0096]¡\u008fH\u008a\u0090ë\bl£\u008eGrE\u001cë\bº·\u0096e´)\u0007 \u0010[¦êO+ª×Ô\b1Ô\u0089¸1lc\u0010]Òdå{\u0004tà\u0082üÞ\u000e\tû\u00159\bÅ¢\u0084ªÜ\u0095\u0002\u0094\u0010Ò\u0084\u008eÏó?·¬Í¡Ûv¿\u001e\u000e_\u0010v\bf\n\u0090ï<\u0087m\u000eØ1\u0094B|\u0013";
      int var18 = "pwÁM×ÊÛ+\bV\u0001\u0084B¨\u0095ð3\b\u00adaxà\u0004Ù\u000eÊ\b§g¯W\u0094nßz\u0010È\\³Jbn\u0019+\u0086nâàü\u0096Â\f\b5^\noùÔÐH\b\u009c{ñ#\u0007\u007f\u009aV\b÷÷B¿\u0090\u0011\u008a`\u0010£\u0018FJÔ«\u008e\\ò\u0088èôr\u008fB¢\u0010¨0u\\\u0081\u0097Äý\u000eJ¾`LÜ¤:\b\u000f\u000e>ÀêR\u008e\u001a\b\u0015<äÏ\u0086ã£½\u0010\u001cO\u001f\u009egþA\u0017´Ú°óÏ$°×\b°\u0017$R\u0005ì§k\bo7@kÿ\u0085r÷\b\fH`®_¤\u0017\u0013\b¶\u008eW\u008e\u009c\u009b_]\bä\u008eñ\u000e£:·:\bÀþl\u0086Òt\\\u000f\bûZkc\u0081ÉXæ\béWÛÊRõó,\b(\u009bn®ô\u0088¾è\b¬é\u0010\u0006§\u0089e/\u0010a\u0015é\u0097ü¡Í¡\u0090LÜé!4K$\b\u0082\u0010\u0083Ê\u0095ß\u0007d\b\u001a^\u001d\u008b\u00ad³É=\bÈDà<v&³\u007f\u0010Ãµ´ÿ\u0007\u0006ÒöÂÞåü®á#\u0098\bÐª\u0094«\u001fê\u000b\u0001\b!4^¬\u00ad'Òo\b\u0096]¡\u008fH\u008a\u0090ë\bl£\u008eGrE\u001cë\bº·\u0096e´)\u0007 \u0010[¦êO+ª×Ô\b1Ô\u0089¸1lc\u0010]Òdå{\u0004tà\u0082üÞ\u000e\tû\u00159\bÅ¢\u0084ªÜ\u0095\u0002\u0094\u0010Ò\u0084\u008eÏó?·¬Í¡Ûv¿\u001e\u000e_\u0010v\bf\n\u0090ï<\u0087m\u000eØ1\u0094B|\u0013"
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
                     j = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var20 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[16];
                     int var3 = 0;
                     String var4 = "M\u009bcâWt\nk[&\u0085qÁaÑÝè}±èAê|^äÍ\u009bßÔçBÅô\u0092\u008e}÷Üp×\u008eXrÛöååWÃUØïþìÏ2\u0005\u0005\u0086Å#\u0082Ö\u007fì -\nÍT¯ïj*l·óù$\u0007êá¸@\u0015\tß\u008e¬\u001b¬@Ê\u0094,\u0089\n0\b\b-\u009b\u0002»_3robå\u0098©";
                     int var5 = "M\u009bcâWt\nk[&\u0085qÁaÑÝè}±èAê|^äÍ\u009bßÔçBÅô\u0092\u008e}÷Üp×\u008eXrÛöååWÃUØïþìÏ2\u0005\u0005\u0086Å#\u0082Ö\u007fì -\nÍT¯ïj*l·óù$\u0007êá¸@\u0015\tß\u008e¬\u001b¬@Ê\u0094,\u0089\n0\b\b-\u009b\u0002»_3robå\u0098©"
                        .length();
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
                                    f = var6;
                                    g = new ConcurrentHashMap();
                                    E = new jR(null);
                                    h = new jR(var11[10]);
                                    R = new jR(var11[14]);
                                    y = new jR(var11[8]);
                                    D = new jR(var11[32]);
                                    i = new jR(var11[7]);
                                    V = new jR(var11[19]);
                                    e = new jR(var11[28]);
                                    H = new jR(var11[37]);
                                    W = new jR(var11[34]);
                                    A = new jR(var11[2]);
                                    d = new jR(var11[1]);
                                    b = new jR(var11[15]);
                                    P = new jR(var11[12]);
                                    c = new jR(var11[27]);
                                    n = new jR(var11[3]);
                                    I = new jR(var11[24]);
                                    w = new jR(var11[38]);
                                    x = new jR(var11[29]);
                                    v = new jR(null);
                                    F = new jR(var11[22]);
                                    return;
                                 }
                                 break;
                              default:
                                 var30[var10001] = var47;
                                 if (var2 < var5) {
                                    continue label36;
                                 }

                                 var4 = "\u008aÁA«\u0087>åÛb\u0012°Âa\u0090éþ";
                                 var5 = "\u008aÁA«\u0087>åÛb\u0012°Âa\u0090éþ".length();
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

                  var16 = "Z°\u00ad\bv\u000e[\u0012\bvñÌ¸\u0085¹[ü";
                  var18 = "Z°\u00ad\bv\u000e[\u0012\bvñÌ¸\u0085¹[ü".length();
                  var15 = '\b';
                  var26 = -1;
            }

            var27 = var16.substring(++var26, var26 + var15);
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

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 28855;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = g.get(var14);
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
      long var5 = f[var3];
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
      Object[] var9 = (Object[])j.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            j.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/jR", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = g.putIfAbsent(var14, var17);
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
         throw new RuntimeException("a/jR" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (l[var4] != null) {
         return var4;
      }

      Object var5 = k[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 30;
         case 1 -> 32;
         case 2 -> 36;
         case 3 -> 27;
         case 4 -> 48;
         case 5 -> 34;
         case 6 -> 63;
         case 7 -> 18;
         case 8 -> 33;
         case 9 -> 51;
         case 10 -> 39;
         case 11 -> 29;
         case 12 -> 0;
         case 13 -> 24;
         case 14 -> 26;
         case 15 -> 49;
         case 16 -> 62;
         case 17 -> 41;
         case 18 -> 3;
         case 19 -> 5;
         case 20 -> 31;
         case 21 -> 37;
         case 22 -> 23;
         case 23 -> 60;
         case 24 -> 20;
         case 25 -> 43;
         case 26 -> 2;
         case 27 -> 8;
         case 28 -> 55;
         case 29 -> 25;
         case 30 -> 6;
         case 31 -> 56;
         case 32 -> 16;
         case 33 -> 61;
         case 34 -> 28;
         case 35 -> 54;
         case 36 -> 13;
         case 37 -> 42;
         case 38 -> 21;
         case 39 -> 38;
         case 40 -> 40;
         case 41 -> 15;
         case 42 -> 7;
         case 43 -> 10;
         case 44 -> 22;
         case 45 -> 52;
         case 46 -> 14;
         case 47 -> 45;
         case 48 -> 4;
         case 49 -> 12;
         case 50 -> 19;
         case 51 -> 35;
         case 52 -> 53;
         case 53 -> 9;
         case 54 -> 58;
         case 55 -> 44;
         case 56 -> 46;
         case 57 -> 17;
         case 58 -> 50;
         case 59 -> 57;
         case 60 -> 1;
         case 61 -> 11;
         case 62 -> 59;
         default -> 47;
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

      l[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      k[0] = "G\u0002qG";
      k[1] = "\u0014\u0017mVtra7fYe=\u00009mRagt";
      k[2] = "j*U\u0012O\u0002\n";
      k[3] = "V~\u0007N\u0014$6";
      k[4] = "\u000f\u0018t<";
      k[5] = "\u0018m\u0016R\u001c#\u0013b\u0007\u001da;\u0000e\u000eT";
      k[6] = ")I)R";
      k[7] = "xDq\bjFsK`G\u000bHx@d\u001d";
      k[8] = "\u000f-\tQRcL.\\E,I4*\u0007B\u0011m^s\u001fQH\t";
      k[9] = "\u001aC[\u001dc\u007f\u0001X\u0019o|{\u001b[\u000e\u0014\u0002(\u001f\u0016\u000e\bsb@\\\to";
      k[10] = "\u0011Jg2]\u0013\nQ%@U~HD/2\\G\rA/><B\u001f_- \u0005\u0007\u001a_!@";
      k[11] = "\u0003nWH\u0003s\u0018u\u0015:'\u001e_1\nC\u001ed\u001fv\u0004\\b$\u0006;\u0002]\u0013nYq\u0005:";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = k[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(l[var4], false, jR.class.getClassLoader());
            k[var4] = var5;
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
      Object var5 = k[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = l[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            k[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  k[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(498023243016246L, 0L);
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
      Object var5 = k[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = l[var4];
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
            k[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(498023243016246L, 0L);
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
                  k[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(498023243016246L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'X' && var8 != 253 && var8 != 'W' && var8 != 227) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)k[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 's') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 219) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)k[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'X') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 253) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'W') {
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
         throw new RuntimeException("a/jR" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
