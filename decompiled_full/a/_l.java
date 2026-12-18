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

public class _l extends _A<fl> {
   public static final _l x;
   public static final long y;
   public static final long N;
   public static final long X;
   private static final long a = odd.BE(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[25];
   private static final String[] f = new String[25];

   private _l(long var1) {
      var1 = a ^ var1;
      super(
         new QR(
            a<"z">(16825, 970138455230994350L ^ var1),
            List.of(
               new FC(a<"z">(3161, 9151204758461913676L ^ var1), new lR(b<"J">(-7822393887457750503L, var1), null, false)),
               new FC(a<"z">(21880, 6738553046223635308L ^ var1), new lR(b<"J">(-7820836304683210085L, var1), null, false)),
               new FC(a<"z">(31266, 5416349331379743796L ^ var1), new lR(b<"J">(-7822393887457750503L, var1), null, false))
            ),
            List.of()
         ),
         fl.class
      );
   }

   @Override
   public List<_A<?>> y() {
      return List.of();
   }

   public boolean O(fl var1, int var2) {
      long var3 = a ^ 131054238567218L;
      throw b<"Ò">(this, var2, b<"J">(-5881339376978992235L, var3), -5881191115692380087L, var3);
   }

   public int k(fl param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/_l.a J
      // 03: ldc2_w 90667324757758
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w -889405784083474171
      // 0b: lload 3
      // 0c: invokedynamic á (JJ)[Ljava/lang/String; bsm=a/_l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 5
      // 13: iload 2
      // 14: aload 5
      // 16: ifnull 47
      // 19: lookupswitch 49 1 1 29
      // 2c: ldc2_w -888441652358954042
      // 2f: lload 3
      // 30: invokedynamic á (Ljava/lang/Object;JJ)La/Pl; bsm=a/_l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: athrow
      // 36: aload 1
      // 37: invokevirtual a/fl.Ex ()I
      // 3a: goto 47
      // 3d: ldc2_w -888441652358954042
      // 40: lload 3
      // 41: invokedynamic á (Ljava/lang/Object;JJ)La/Pl; bsm=a/_l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46: athrow
      // 47: goto 5f
      // 4a: aload 0
      // 4b: iload 2
      // 4c: ldc2_w -888737067046368697
      // 4f: lload 3
      // 50: invokedynamic J (JJ)La/f9; bsm=a/_l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55: ldc2_w -887795646184968827
      // 58: lload 3
      // 59: invokedynamic Ò (Ljava/lang/Object;ILjava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/_l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e: athrow
      // 5f: ireturn
      // try (8 -> 12): 12 a/Pl
      // try (11 -> 18): 19 a/Pl
   }

   public float s(fl var1, int var2) {
      long var3 = a ^ 35597910873170L;
      throw b<"Ò">(this, var2, b<"J">(-5690690849918508832L, var3), -5692100751963459799L, var3);
   }

   public CharSequence E(fl var1, int var2) {
      long var3 = a ^ 140142357338961L;

      try {
         switch (var2) {
            case 0:
               return var1.oz();
            case 2:
               return var1.uT();
            default:
               throw b<"Ò">(this, var2, b<"J">(-143490944958939286L, var3), -143332803767721942L, var3);
         }
      } catch (Pl var5) {
         throw b<"á">(var5, -142793551649321367L, var3);
      }
   }

   public Object D(fl var1, int var2) {
      long var3 = a ^ 118372620765828L;
      throw b<"Ò">(this, var2, b<"J">(-5777590519395169472L, var3), -5775915662372376065L, var3);
   }

   static {
      long var20 = a ^ 56999316441573L;
      long var22 = var20 ^ 118582954154647L;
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
      String var15 = "®\u0082 ùÏ[yÏúÚí8=\u0083\u008f\u0098 )\u0099úPÛAT«\u0015\u0095yt\u0082\fa*?ÂxÂW\u009a-\u008f»\u0001¹oOÚK$";
      int var17 = "®\u0082 ùÏ[yÏúÚí8=\u0083\u008f\u0098 )\u0099úPÛAT«\u0015\u0095yt\u0082\fa*?ÂxÂW\u009a-\u008f»\u0001¹oOÚK$".length();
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
                     String var5 = "úebàòÿT\u0084â\u001a(\u008e^fÍÄ&\u009cÕ|^Á°ø";
                     int var6 = "úebàòÿT\u0084â\u001a(\u008e^fÍÄ&\u009cÕ|^Á°ø".length();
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

                     N = var0[2];
                     y = var0[1];
                     X = var0[0];
                     x = new _l(var22);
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

                  var15 = "?\u0092CÛX®¨\u009aJùÈÍy;ça\u0010Ïtûw¥§U wGt\u0081ÚÞ´\t";
                  var17 = "?\u0092CÛX®¨\u009aJùÈÍy;ça\u0010Ïtûw¥§U wGt\u0081ÚÞ´\t".length();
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 1380;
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
         throw new RuntimeException("a/_l", var11);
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
         throw new RuntimeException("a/_l" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 52;
         case 1 -> 50;
         case 2 -> 62;
         case 3 -> 21;
         case 4 -> 59;
         case 5 -> 23;
         case 6 -> 29;
         case 7 -> 17;
         case 8 -> 18;
         case 9 -> 33;
         case 10 -> 5;
         case 11 -> 1;
         case 12 -> 32;
         case 13 -> 16;
         case 14 -> 42;
         case 15 -> 54;
         case 16 -> 35;
         case 17 -> 36;
         case 18 -> 61;
         case 19 -> 63;
         case 20 -> 46;
         case 21 -> 39;
         case 22 -> 7;
         case 23 -> 55;
         case 24 -> 31;
         case 25 -> 9;
         case 26 -> 10;
         case 27 -> 41;
         case 28 -> 58;
         case 29 -> 60;
         case 30 -> 45;
         case 31 -> 19;
         case 32 -> 47;
         case 33 -> 14;
         case 34 -> 37;
         case 35 -> 15;
         case 36 -> 24;
         case 37 -> 57;
         case 38 -> 12;
         case 39 -> 51;
         case 40 -> 34;
         case 41 -> 13;
         case 42 -> 2;
         case 43 -> 49;
         case 44 -> 26;
         case 45 -> 38;
         case 46 -> 44;
         case 47 -> 11;
         case 48 -> 22;
         case 49 -> 53;
         case 50 -> 48;
         case 51 -> 3;
         case 52 -> 4;
         case 53 -> 40;
         case 54 -> 8;
         case 55 -> 0;
         case 56 -> 28;
         case 57 -> 27;
         case 58 -> 6;
         case 59 -> 20;
         case 60 -> 43;
         case 61 -> 56;
         case 62 -> 30;
         default -> 25;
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
      e[0] = "\u001cavD";
      e[1] = int.class;
      f[1] = "java/lang/Integer";
      e[2] = "_J9\u0001";
      e[3] = "Eo#t/aN`2;SxAz<xdHWm0eud@`";
      e[4] = "\u007f\n\u001a&";
      e[5] = "14\u0000x";
      e[6] = "AO{\u001b\"04op\u00143\u007fIwc\u0013:6!";
      e[7] = "<\u000e\u0012u";
      e[8] = "\u001f\u000f,LA|\u0014\u0000=\u0003 r\u001f\u000b9Y";
      e[9] = "-b?f|,&m.)\u0011(&q\u001ab#5\"m*b";
      e[10] = boolean.class;
      f[10] = "java/lang/Boolean";
      e[11] = float.class;
      f[11] = "java/lang/Float";
      e[12] = "\u0007i*U\u0016>\u0005s-\u0000y\u000f>*2\u000e@=R((\t\u0015";
      e[13] = ",\u001f@Xv\t.\u0005G\r\u0019\u001c\u0015\\X\u0003 \ny^B\u0004u";
      e[14] = "`\niBALm_x(l32\u0010i\u0013[R5SzO!\n0\u0001fT_L5\u000f<(\u001f_>\u001e~\u0012QRd\r\u0004";
      e[15] = "H3?\u0017@`Ef.}C\u001f\u001fh<\u001f\\aYm2E &\\4k\u0012L$F3>}\u001a\u007f\\3j@_'\u0016fR";
      e[16] = "I:yAVfDoh+z\u0019\u001b y\u0010Lx\u001ccjL6 \u00191vWHf\u001c?,+\b#\u001aoo\u001bXv\u00163\u0014";
      e[17] = "P6G\nm!]cV`J^\u0002,G[w?\u0005oT\u0007\rg\u0000=H\u001cs!\u00053\u0012`2`L)\u0012\t\u007f3Y<*";
      e[18] = "\u00131r\u001d]T\u0011+uH2{*rjF\u000bWFppA^";
      e[19] = "EW{\th*GM|\\\u0007)|\u0014cR>)\u0010\u0016yUk";
      e[20] = "UILs\u001d)X\u001c]\u0019\u001eV\u0007SL\"\u00077\u0000\u0010_~}o\u0005BCe\u0003)\u0000L\u0019\u0019DhUN]g\u0002m[\u0014!";
      e[21] = "\u0018J\u0006t(T\u0015\u001f\u0017\u001e3+JP\u0006%2JM\u0013\u0015yH\u0012HA\tb6TMOS\u001ewW\u0018A\u0004d(Y\u0014Jk";
      e[22] = "\u0002dl6<+\u000f1}\\5TWk1'bj\u0014xge\\o\u00061zbb,\u0015g8\\";
      e[23] = "\u001bcW*.p\u0019yP\u007fAV\" OqxsN\"Uv-";
      e[24] = "p:\u007f4\"tvl8qMzL?/lts=:%1(\u0013";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4], false, _l.class.getClassLoader());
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
            var12 = f(615412902115345L, 0L);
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
            var23 = f(615412902115345L, 0L);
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
            var23 = f(615412902115345L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'm' && var8 != 250 && var8 != 'J' && var8 != 'X') {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)e[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 210) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 225) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)e[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'm') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 250) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'J') {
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
         throw new RuntimeException("a/_l" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
