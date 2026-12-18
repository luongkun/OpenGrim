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

public class _Q extends _A<CED> {
   public static final _Q R;
   public static final long e;
   public static final long y;
   public static final long S;
   private static final long a = odd.dK(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final Object[] f = new Object[24];
   private static final String[] g = new String[24];

   private _Q(long var1) {
      var1 = a ^ var1;
      super(
         new QR(
            a<"w">(10871, 3826206511351419497L ^ var1),
            List.of(
               new FC(a<"w">(32464, 4344083522777974476L ^ var1), new lR(b<"S">(-2898078999592354080L, var1), null, false)),
               new FC(a<"w">(32231, 1772485736171734522L ^ var1), new lR(b<"S">(-2899801115931886369L, var1), null, false)),
               new FC(a<"w">(19078, 9052845344179761817L ^ var1), new lR(b<"S">(-2899801115931886369L, var1), null, false))
            ),
            List.of()
         ),
         CED.class
      );
   }

   @Override
   public List<_A<?>> y() {
      return List.of();
   }

   public boolean o(CED var1, int var2) {
      long var3 = a ^ 17544712374641L;
      throw b<"s">(this, var2, b<"S">(5692627355709187218L, var3), 5694508703787354564L, var3);
   }

   public int P(CED param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/_Q.a J
      // 03: ldc2_w 76526137376372
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w -574806750462652188
      // 0b: lload 3
      // 0c: invokedynamic Ø (JJ)I bsm=a/_Q.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 5
      // 13: iload 2
      // 14: iload 5
      // 16: ifeq 47
      // 19: lookupswitch 49 1 0 29
      // 2c: ldc2_w -575802111498832052
      // 2f: lload 3
      // 30: invokedynamic Ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/_Q.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: athrow
      // 36: aload 1
      // 37: invokevirtual a/CED.Me ()I
      // 3a: goto 47
      // 3d: ldc2_w -575802111498832052
      // 40: lload 3
      // 41: invokedynamic Ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/_Q.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46: athrow
      // 47: goto 5f
      // 4a: aload 0
      // 4b: iload 2
      // 4c: ldc2_w -575626649729035995
      // 4f: lload 3
      // 50: invokedynamic S (JJ)La/f9; bsm=a/_Q.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55: ldc2_w -575406236481143103
      // 58: lload 3
      // 59: invokedynamic s (Ljava/lang/Object;ILjava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/_Q.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e: athrow
      // 5f: ireturn
      // try (8 -> 12): 12 a/Pl
      // try (11 -> 18): 19 a/Pl
   }

   public float p(CED var1, int var2) {
      long var3 = a ^ 57200541179161L;
      throw b<"s">(this, var2, b<"S">(1976653829299050939L, var3), 1976744387961740716L, var3);
   }

   public CharSequence i(CED var1, int var2) {
      long var3 = a ^ 40539690410332L;

      try {
         switch (var2) {
            case 1:
               return var1.n4();
            case 2:
               return var1.nc();
            default:
               throw b<"s">(this, var2, b<"S">(-6400541522913506254L, var3), -6400777989392670231L, var3);
         }
      } catch (Pl var5) {
         throw b<"Ø">(var5, -6401244269636327324L, var3);
      }
   }

   public Object C(CED var1, int var2) {
      long var3 = a ^ 46332620214524L;
      throw b<"s">(this, var2, b<"S">(-7598790235692566456L, var3), -7598750519328616375L, var3);
   }

   static {
      long var20 = a ^ 92364621665816L;
      long var22 = var20 ^ 121090097414619L;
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
      String var15 = "¹\f2<¾_\u0011;\u0089¿~\u0012\u0085B\u0004,7h£\u001aîÏgÖ°[ú\u0095lÁ]\u0095\u0010Ú\u0085UHñ\u0094\u001a¡D\u0004_ß¦\u0012\u0013\u009b";
      int var17 = "¹\f2<¾_\u0011;\u0089¿~\u0012\u0085B\u0004,7h£\u001aîÏgÖ°[ú\u0095lÁ]\u0095\u0010Ú\u0085UHñ\u0094\u001a¡D\u0004_ß¦\u0012\u0013\u009b".length();
      char var14 = ' ';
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
                     String var5 = "Ò±-t )6\u009ca{gÄ0\u0089\u0091qð¢Ç¯z\u0019¯\u008e";
                     int var6 = "Ò±-t )6\u009ca{gÄ0\u0089\u0091qð¢Ç¯z\u0019¯\u008e".length();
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

                     e = var0[2];
                     S = var0[1];
                     y = var0[0];
                     R = new _Q(var22);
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

                  var15 = "JÝ\u0010z\u009cãIó)\u0087Ñ\u009a´^\u0000æ\u0010>¼\u001c;LñXñçÐµu\u0082\u001b!*";
                  var17 = "JÝ\u0010z\u009cãIó)\u0087Ñ\u009a´^\u0000æ\u0010>¼\u001c;LñXñçÐµu\u0082\u001b!*".length();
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 12253;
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
         throw new RuntimeException("a/_Q", var11);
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
         throw new RuntimeException("a/_Q" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 14;
         case 1 -> 34;
         case 2 -> 53;
         case 3 -> 29;
         case 4 -> 13;
         case 5 -> 3;
         case 6 -> 25;
         case 7 -> 32;
         case 8 -> 17;
         case 9 -> 45;
         case 10 -> 16;
         case 11 -> 21;
         case 12 -> 52;
         case 13 -> 38;
         case 14 -> 7;
         case 15 -> 57;
         case 16 -> 27;
         case 17 -> 42;
         case 18 -> 12;
         case 19 -> 61;
         case 20 -> 47;
         case 21 -> 43;
         case 22 -> 35;
         case 23 -> 8;
         case 24 -> 54;
         case 25 -> 24;
         case 26 -> 33;
         case 27 -> 41;
         case 28 -> 50;
         case 29 -> 5;
         case 30 -> 60;
         case 31 -> 58;
         case 32 -> 62;
         case 33 -> 10;
         case 34 -> 18;
         case 35 -> 22;
         case 36 -> 6;
         case 37 -> 23;
         case 38 -> 26;
         case 39 -> 39;
         case 40 -> 15;
         case 41 -> 20;
         case 42 -> 19;
         case 43 -> 37;
         case 44 -> 9;
         case 45 -> 31;
         case 46 -> 59;
         case 47 -> 2;
         case 48 -> 46;
         case 49 -> 63;
         case 50 -> 28;
         case 51 -> 11;
         case 52 -> 4;
         case 53 -> 56;
         case 54 -> 40;
         case 55 -> 1;
         case 56 -> 44;
         case 57 -> 55;
         case 58 -> 49;
         case 59 -> 48;
         case 60 -> 51;
         case 61 -> 36;
         case 62 -> 30;
         default -> 0;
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
      f[0] = "\u0019A\r\u0015";
      f[1] = "#+}$";
      f[2] = int.class;
      g[2] = "java/lang/Integer";
      f[3] = "J\b6\u001a+\\A\u0007'UWEN\u001d)\u0016`uX\n%\u000bqYO\u0007";
      f[4] = "7\ry\u000f\u000b";
      f[5] = "\u001a}.\u0012";
      f[6] = ">e`C";
      f[7] = "\u001e\u00053A9R\u0015\n\"\u000eTV\u0015\u0016\u0016EfK\u0011\n&E";
      f[8] = float.class;
      g[8] = "java/lang/Float";
      f[9] = "\u0011Z\u00014]\u0016\u001aU\u0010{<\u0018\u0011^\u0014!";
      f[10] = boolean.class;
      g[10] = "java/lang/Boolean";
      f[11] = "`{&zO_)\"\u0016B._aqs~\u0015\u00168";
      f[12] = "R'\u001d<XX\u001b~- 9XS-H8\u0002\u0011\n";
      f[13] = "GB*++`F\u0003j#RT~Di234E\u001f//?\fG\u00198b(u\u0012N(,R5\u0018\u0014c(+`O\u0004-R";
      f[14] = "\n[=%5o\u000b\u001a}-L{3]~<-;\b\u00068!!\u0003\n\u0000/l6z_W?\"L>P\u0006 9qoK\u0003 \\";
      f[15] = "Unf\b\u001d\u000f\u000e\"4\u0006!vn&j\r\u0011H\u0017s=\u001d_2";
      f[16] = "\t>n\u000bT}\b\u007f.\u0003-Z08-\u0012L)\u000bck\u000f@\u0011\te|BWh\\2l\f-/Oa'LDjInlr";
      f[17] = "\u000fHzO\u0004E\u000e\t:G}@6I{PCXS\t|W@)\n\re\b\fLJ\nb\u000b}";
      f[18] = "\fle>e\u0015\r-%6\u001c\u001e5j&'}A\u000e1`:qy\f7wwf\u0000Y`g9\u001cFV;wv|\u0014T>dG";
      f[19] = "z7\u001dY.+3n-\u007fO+{=H]tb\"";
      f[20] = "8\u001d3o6\u0019qD\u0003eW\u00199\u0017fklP`";
      f[21] = "\u001b$af\u001f\u0013\u001ae!nf\u001e\"\"\"\u007f\u0007G\u0019ydb\u000b\u007f\u001b\u007fs/\u001c\u0006N(cafB\u0018s)\u007fZCE\u007f&\u001f";
      f[22] = "jl\u0011$rYk-Q,\u000bVSh\u000e6;O*=Y&u5hkX8j\u000e!2hg0Nli\u0003ar\u0005.Q";
      f[23] = "p\fr<V\u001b9UB\u00137\u001bq\u0006'8\fR(";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, _Q.class.getClassLoader());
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
            var12 = f(701141971359412L, 0L);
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
            var23 = f(701141971359412L, 0L);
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
            var23 = f(701141971359412L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 253 && var8 != 229 && var8 != 'S' && var8 != 'X') {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 's') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 216) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 253) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 229) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'S') {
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
         throw new RuntimeException("a/_Q" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
