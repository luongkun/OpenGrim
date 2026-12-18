package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.AbstractMap.SimpleImmutableEntry;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

// $VF: synthetic class
class F8 {
   static final int[] i;
   private static final Object[] a = new Object[20];
   private static final String[] b = new String[20];

   static {
      long var11 = odd.IT(MethodHandles.lookup().lookupClass()) ^ 81287557289296L;
      a();
      Cipher var1;
      Cipher var10000 = var1 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var2 = 1; var2 < 8; var2++) {
         var10003[var2] = (byte)(var11 << var2 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var0 = new long[11];
      int var4 = 0;
      String var5 = "\u0094ÅÙ\u0094K-AÚV#\u00adB\u0083)\u008b7É\u009e<m\u008cn_^\u0003#ôwÝiaf©¬G\u0001¿ÇÉu(kÚÔù KÉ1(\u001fFY®\u0000Éþ\t¨\u0004s®ß¹ÖãI\u0089\u00ad\u009c\u001aæ";
      int var6 = "\u0094ÅÙ\u0094K-AÚV#\u00adB\u0083)\u008b7É\u009e<m\u008cn_^\u0003#ôwÝiaf©¬G\u0001¿ÇÉu(kÚÔù KÉ1(\u001fFY®\u0000Éþ\t¨\u0004s®ß¹ÖãI\u0089\u00ad\u009c\u001aæ"
         .length();
      byte var3 = 0;

      label123:
      while (true) {
         int var10001 = var3;
         var3 += 8;
         byte[] var7 = var5.substring(var10001, var3).getBytes("ISO-8859-1");
         long[] var31 = var0;
         var10001 = var4++;
         long var34 = (var7[0] & 255L) << 56
            | (var7[1] & 255L) << 48
            | (var7[2] & 255L) << 40
            | (var7[3] & 255L) << 32
            | (var7[4] & 255L) << 24
            | (var7[5] & 255L) << 16
            | (var7[6] & 255L) << 8
            | var7[7] & 255L;
         byte var36 = -1;

         while (true) {
            long var8 = var34;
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
            long var38 = (var10[0] & 255L) << 56
               | (var10[1] & 255L) << 48
               | (var10[2] & 255L) << 40
               | (var10[3] & 255L) << 32
               | (var10[4] & 255L) << 24
               | (var10[5] & 255L) << 16
               | (var10[6] & 255L) << 8
               | var10[7] & 255L;
            switch (var36) {
               case 0:
                  var31[var10001] = var38;
                  if (var3 >= var6) {
                     i = new int[a<"Ô">(-4648723848065962834L, var11).length];

                     try {
                        i[a<"U">(-4647893753022604399L, var11).ordinal()] = 1;
                     } catch (NoSuchFieldError var29) {
                     }

                     try {
                        i[a<"U">(-4648829649952310685L, var11).ordinal()] = 2;
                     } catch (NoSuchFieldError var28) {
                     }

                     try {
                        i[a<"U">(-4648376457423784327L, var11).ordinal()] = 3;
                     } catch (NoSuchFieldError var27) {
                     }

                     try {
                        i[a<"U">(-4649653033697171638L, var11).ordinal()] = 4;
                     } catch (NoSuchFieldError var26) {
                     }

                     try {
                        i[a<"U">(-4648081539221771691L, var11).ordinal()] = 5;
                     } catch (NoSuchFieldError var25) {
                     }

                     try {
                        i[a<"U">(-4647743701405139705L, var11).ordinal()] = (int)var0[2];
                     } catch (NoSuchFieldError var24) {
                     }

                     try {
                        i[a<"U">(-4649560208224672314L, var11).ordinal()] = (int)var0[3];
                     } catch (NoSuchFieldError var23) {
                     }

                     try {
                        i[a<"U">(-4648169255433141320L, var11).ordinal()] = (int)var0[10];
                     } catch (NoSuchFieldError var22) {
                     }

                     try {
                        i[a<"U">(-4649457754495047342L, var11).ordinal()] = (int)var0[8];
                     } catch (NoSuchFieldError var21) {
                     }

                     try {
                        i[a<"U">(-4649501463256926934L, var11).ordinal()] = (int)var0[0];
                     } catch (NoSuchFieldError var20) {
                     }

                     try {
                        i[a<"U">(-4648046310845379017L, var11).ordinal()] = (int)var0[1];
                     } catch (NoSuchFieldError var19) {
                     }

                     try {
                        i[a<"U">(-4647826111226427957L, var11).ordinal()] = (int)var0[9];
                     } catch (NoSuchFieldError var18) {
                     }

                     try {
                        i[a<"U">(-4648595184424505233L, var11).ordinal()] = (int)var0[4];
                     } catch (NoSuchFieldError var17) {
                     }

                     try {
                        i[a<"U">(-4648251476646825044L, var11).ordinal()] = (int)var0[6];
                     } catch (NoSuchFieldError var16) {
                     }

                     try {
                        i[a<"U">(-4648690905777772143L, var11).ordinal()] = (int)var0[7];
                     } catch (NoSuchFieldError var15) {
                     }

                     try {
                        i[a<"U">(-4647943586237381483L, var11).ordinal()] = (int)var0[5];
                     } catch (NoSuchFieldError var14) {
                     }

                     return;
                  }
                  break;
               default:
                  var31[var10001] = var38;
                  if (var3 < var6) {
                     continue label123;
                  }

                  var5 = "\t\u008a¦ê\u008c¥Îê«@\u0086ÒYÌßc";
                  var6 = "\t\u008a¦ê\u008c¥Îê«@\u0086ÒYÌßc".length();
                  var3 = 0;
            }

            byte var33 = var3;
            var3 += 8;
            var7 = var5.substring(var33, var3).getBytes("ISO-8859-1");
            var31 = var0;
            var10001 = var4++;
            var34 = (var7[0] & 255L) << 56
               | (var7[1] & 255L) << 48
               | (var7[2] & 255L) << 40
               | (var7[3] & 255L) << 32
               | (var7[4] & 255L) << 24
               | (var7[5] & 255L) << 16
               | (var7[6] & 255L) << 8
               | var7[7] & 255L;
            var36 = 0;
         }
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (b[var4] != null) {
         return var4;
      }

      Object var5 = a[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 57;
         case 1 -> 7;
         case 2 -> 12;
         case 3 -> 30;
         case 4 -> 34;
         case 5 -> 22;
         case 6 -> 20;
         case 7 -> 40;
         case 8 -> 19;
         case 9 -> 23;
         case 10 -> 35;
         case 11 -> 46;
         case 12 -> 33;
         case 13 -> 49;
         case 14 -> 27;
         case 15 -> 50;
         case 16 -> 8;
         case 17 -> 31;
         case 18 -> 6;
         case 19 -> 10;
         case 20 -> 15;
         case 21 -> 51;
         case 22 -> 29;
         case 23 -> 18;
         case 24 -> 62;
         case 25 -> 39;
         case 26 -> 52;
         case 27 -> 54;
         case 28 -> 13;
         case 29 -> 55;
         case 30 -> 21;
         case 31 -> 9;
         case 32 -> 28;
         case 33 -> 14;
         case 34 -> 37;
         case 35 -> 26;
         case 36 -> 5;
         case 37 -> 24;
         case 38 -> 0;
         case 39 -> 17;
         case 40 -> 44;
         case 41 -> 42;
         case 42 -> 4;
         case 43 -> 32;
         case 44 -> 53;
         case 45 -> 25;
         case 46 -> 38;
         case 47 -> 61;
         case 48 -> 60;
         case 49 -> 3;
         case 50 -> 48;
         case 51 -> 11;
         case 52 -> 63;
         case 53 -> 36;
         case 54 -> 2;
         case 55 -> 56;
         case 56 -> 1;
         case 57 -> 59;
         case 58 -> 58;
         case 59 -> 45;
         case 60 -> 16;
         case 61 -> 47;
         case 62 -> 43;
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

      b[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      a[0] = "JWPW";
      a[1] = "\u0005-\u0002rA\u0001e";
      a[2] = "cqgKD\fh~v\u0004%\u0002cur^";
      a[3] = "h5\\$`@~(\u0000\u001fJ|h5\\$`@~(\u0000";
      a[4] = "8\u0000|\u000b\u0017\u0015.\u001d 0\u0003@3\u001fsK}\u0010f\r`\n\u0012\u0013=\u0013\u007f0";
      a[5] = "oA3x\u001a8y\\oC1\u0004oA3x\u001a8y\\o";
      a[6] = "kN0\n\u001bY}Sl1)ekN0\n\u001bY}Sl";
      a[7] = "\u007fn7\u001a\u0017\u0000isk!\u001b<\u007fn7\u001a\u0017\u0000isk";
      a[8] = "\u0003sU/_T\u0015n\t\u0014Xh\u0003sU/_T\u0015n\t";
      a[9] = "w_tf\u0000gaB(]\u0015[w_tf\u0000gaB(";
      a[10] = "]\u0000\u0015#-qK\u001dI\u0018\u000bM]\u0000\u0015#-qK\u001dI";
      a[11] = "\u0012!\u0000\u0003\b\u001f\u0004<\\8\u000e#\u0012!\u0000\u0003\b\u001f\u0004<\\";
      a[12] = ":d\n\n* ,yV1\u000e\u001c:d\n\n* ,yV";
      a[13] = "zG}ns}lZ!UrAzG}ns}lZ!";
      a[14] = "\u001d\u007fNK6\b\u000bb\u0012p\u00154\u001d\u007fNK6\b\u000bb\u0012";
      a[15] = "<~k\u0006\rY*c7=\u0017e<~k\u0006\rY*c7";
      a[16] = "2K\u0015H|\u0010$VIsw,2K\u0015H|\u0010$VI";
      a[17] = "\u001fbLeH\u0005\t\u007f\u0010^H9\u001fbLeH\u0005\t\u007f\u0010";
      a[18] = "f4bEN\u001bp)>~z'f4bEN\u001bp)>";
      a[19] = "N8d|fsX%8GSON8d|fsX%8";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = a[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(b[var4], false, F8.class.getClassLoader());
            a[var4] = var5;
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
      Object var5 = a[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = b[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            a[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  a[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(163872416760184L, 0L);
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
      Object var5 = a[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = b[var4];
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
            a[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(163872416760184L, 0L);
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
                  a[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(163872416760184L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'q' && var8 != 214 && var8 != 'U' && var8 != 224) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)a[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 220) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 212) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)a[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'q') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 214) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'U') {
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

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/F8" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
