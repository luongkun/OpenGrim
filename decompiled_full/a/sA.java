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

public class sA {
   private static final CFO o;
   private static final float[] K;
   private final Le h;
   private final Le j;
   private boolean W;
   private static final long a = odd.dn(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[21];
   private static final String[] c = new String[21];

   public sA() {
      this(new ZE());
   }

   public sA(ZE var1) {
      long var2 = a ^ 29727514755348L;
      super();
      this.h = a<"º">(var1, 0.0F, 6035345729923886633L, var2);
      this.j = a<"º">(var1, 0.0F, 6035345729923886633L, var2);
   }

   public void a(int var1, int var2, boolean var3) {
      long var4 = a ^ 43378756761678L;
      this.W = var3;
      a<"º">(this.h, var1, o, 7681743301026944403L, var4);
      a<"º">(this.j, var2, o, 7681743301026944403L, var4);
   }

   public void F(int var1, int var2, boolean var3) {
      long var4 = a ^ 54253389031256L;
      this.W = var3;
      a<"º">(this.h, var1, 8469730311080688722L, var4);
      a<"º">(this.j, var2, 8469730311080688722L, var4);
   }

   public float O() {
      long var1 = a ^ 74512550657864L;
      return a<"º">(this.h, -5936852757117879102L, var1);
   }

   public float k(int var1) {
      long var2 = a ^ 113937736122438L;
      long var10001 = var2 ^ 85974253299283L;
      int var4 = (int)((var2 ^ 85974253299283L) >>> 32);
      int var5 = (int)((var2 ^ 85974253299283L) << 32 >>> 40);
      int var6 = (int)(var10001 << 56 >>> 56);
      byte var10003 = (byte)var6;
      Object[] var10006 = new Object[]{null, null, null, var1};
      var10006[2] = Integer.valueOf(var10003);
      var10006[1] = var5;
      var10006[0] = var4;
      float var7 = Math.min(a<"º">(this, var10006, -7884551213352305531L, var2), K.length - 1.0F);
      int var8 = (int)var7;
      int var9 = Math.min(var8 + 1, K.length - 1);
      return K[var8] + (K[var9] - K[var8]) * (var7 - var8);
   }

   public float i(int var1) {
      long var2 = a ^ 24215185718015L;
      long var10001 = var2 ^ 69919032007914L;
      int var4 = (int)((var2 ^ 69919032007914L) >>> 32);
      int var5 = (int)((var2 ^ 69919032007914L) << 32 >>> 40);
      int var6 = (int)(var10001 << 56 >>> 56);
      byte var10005 = (byte)var6;
      Object[] var10008 = new Object[]{null, null, null, var1};
      var10008[2] = Integer.valueOf(var10005);
      var10008[1] = var5;
      var10008[0] = var4;
      return 1.0F - 0.100000024F * Math.min(a<"º">(this, var10008, -6328397691629763012L, var2), 1.0F);
   }

   public float K(int var1) {
      long var2 = a ^ 50373585158202L;
      long var10001 = var2 ^ 4680461346351L;
      int var4 = (int)((var2 ^ 4680461346351L) >>> 32);
      int var5 = (int)((var2 ^ 4680461346351L) << 32 >>> 40);
      int var6 = (int)(var10001 << 56 >>> 56);
      byte var10004 = (byte)var6;
      Object[] var10007 = new Object[]{null, null, null, var1};
      var10007[2] = Integer.valueOf(var10004);
      var10007[1] = var5;
      var10007[0] = var4;
      return Math.min(1.7F * Math.max(a<"º">(this, var10007, 1362400471258316025L, var2) - 1.0F, 0.0F), 6.0F);
   }

   private float s(Object[] var1) {
      int var3 = (Integer)var1[1];
      int var5 = (Integer)var1[0];
      int var2 = (Integer)var1[3];
      int var4 = (Integer)var1[2];
      long var6 = ((long)var5 << 32 | (long)var3 << 40 >>> 32 | (long)var4 << 56 >>> 56) ^ a;
      int var8 = a<"u">(2744572674607449813L, var6);

      try {
         if (var8 == 0) {
            return Math.abs(this.W - a<"º">(this.j, 2742749192163571534L, var6));
         }

         if (!this.W) {
            return 1.0F;
         }
      } catch (Pl var9) {
         throw a<"u">(var9, 2743024628581319588L, var6);
      }

      return Math.abs(var2 - a<"º">(this.j, 2742749192163571534L, var6));
   }

   static {
      long var7 = a ^ 91524060308105L;
      a();
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var7 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var7 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var4 = 942574832560414511L;
      byte[] var6 = var2.doFinal(
         new byte[]{
            (byte)(var4 >>> 56),
            (byte)(var4 >>> 48),
            (byte)(var4 >>> 40),
            (byte)(var4 >>> 32),
            (byte)(var4 >>> 24),
            (byte)(var4 >>> 16),
            (byte)(var4 >>> 8),
            (byte)var4
         }
      );
      long var10 = (var6[0] & 255L) << 56
         | (var6[1] & 255L) << 48
         | (var6[2] & 255L) << 40
         | (var6[3] & 255L) << 32
         | (var6[4] & 255L) << 24
         | (var6[5] & 255L) << 16
         | (var6[6] & 255L) << 8
         | var6[7] & 255L;
      byte var10001 = -1;
      long var0 = var10;
      o = a<"u">(0.6, 0.92, 3484904289992442841L, var7);
      float[] var9 = new float[(int)var0];
      var9[0] = 1.0F;
      var9[1] = 0.48F;
      var9[2] = 0.32F;
      var9[3] = 0.18F;
      var9[4] = 0.07F;
      var9[5] = 0.0F;
      K = var9;
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (c[var4] != null) {
         return var4;
      }

      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 39;
         case 1 -> 50;
         case 2 -> 9;
         case 3 -> 19;
         case 4 -> 51;
         case 5 -> 60;
         case 6 -> 42;
         case 7 -> 49;
         case 8 -> 35;
         case 9 -> 15;
         case 10 -> 4;
         case 11 -> 34;
         case 12 -> 45;
         case 13 -> 55;
         case 14 -> 36;
         case 15 -> 2;
         case 16 -> 3;
         case 17 -> 30;
         case 18 -> 25;
         case 19 -> 59;
         case 20 -> 10;
         case 21 -> 29;
         case 22 -> 52;
         case 23 -> 56;
         case 24 -> 11;
         case 25 -> 31;
         case 26 -> 41;
         case 27 -> 24;
         case 28 -> 7;
         case 29 -> 17;
         case 30 -> 43;
         case 31 -> 1;
         case 32 -> 40;
         case 33 -> 14;
         case 34 -> 48;
         case 35 -> 8;
         case 36 -> 21;
         case 37 -> 27;
         case 38 -> 47;
         case 39 -> 20;
         case 40 -> 58;
         case 41 -> 5;
         case 42 -> 37;
         case 43 -> 0;
         case 44 -> 22;
         case 45 -> 61;
         case 46 -> 32;
         case 47 -> 18;
         case 48 -> 13;
         case 49 -> 57;
         case 50 -> 6;
         case 51 -> 53;
         case 52 -> 26;
         case 53 -> 44;
         case 54 -> 23;
         case 55 -> 12;
         case 56 -> 16;
         case 57 -> 33;
         case 58 -> 62;
         case 59 -> 38;
         case 60 -> 54;
         case 61 -> 28;
         case 62 -> 46;
         default -> 63;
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

      c[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      b[0] = "B3#\u0014";
      b[1] = "leZ1]\u001c\u0019EQ>LSxKZ5H\t\f";
      b[2] = float.class;
      c[2] = "java/lang/Float";
      b[3] = "H\nQ=4";
      b[4] = double.class;
      c[4] = "java/lang/Double";
      b[5] = "\u001d\"\"}";
      b[6] = "\u0006((\u001a";
      b[7] = int.class;
      c[7] = "java/lang/Integer";
      b[8] = "\u001cdi1";
      b[9] = "@G&8";
      b[10] = "g\u001fK";
      b[11] = void.class;
      c[11] = "java/lang/Void";
      b[12] = "\u001c^\"\u0012\u0002#\u0017Q3]c-\u001cZ7\u0007";
      b[13] = "\u0005U\u0007\u001a/>\fE\u0003a*\u0007\\N@\n;k\u000e\u001aF\bQ>\u0003B\u000b\u0010><\u0003[\u0019a";
      b[14] = "Y\u0011\u001e\b\nZ\n\u000b@\n;teQA\tXB\t\u0016C\bI:";
      b[15] = "\u001fi\r/t|B0\u001ba\u000b\u0002\"2\u0019:{2M0\u0019#iC\u0012:\u00185f$\u001d7Ed\u000b";
      b[16] = "/m\u000b\u001aoN&}\u000faxwt~\u0013\u0000j\u00067gH\u000e\u0011L.{\u0016\u001a`\u000f7 \u0018a";
      b[17] = "&;-$$V{b;j[\u0012\u001b`91+\u0018tb9(9i$0'h9\u0018d'c6[Y*>59<V'cdT";
      b[18] = "l&\bm\ff.\u007fWth'R|\u000eq\u0018(=~\u000eh\nYo'\u001ad\u0017f2~\f*h";
      b[19] = "II:;&[\u0003\u001998X\"sCz$g\f\u000f\n5 bbHF)v6\u001e\u0001\t-sXXB\u000667a\u0012\u0012\u00055I";
      b[20] = "*\u0014c>\u000f\u0006wMuppu\u0017Ow+\u0000HxMw2\u00129";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, sA.class.getClassLoader());
            b[var4] = var5;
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
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = c[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            b[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  b[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(863456482406274L, 0L);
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
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = c[var4];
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
            b[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(863456482406274L, 0L);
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
                  b[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(863456482406274L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'p' && var8 != 'n' && var8 != 217 && var8 != 222) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 186) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'u') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'p') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'n') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 217) {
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
         throw new RuntimeException("a/sA" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
