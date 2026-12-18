package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.function.Supplier;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public class gS extends gT<gS> {
   private List<? extends gT<?>> a = List.of();
   private float f;
   private float K;
   private boolean G;
   private static final long b = odd.NP(MethodHandles.lookup().lookupClass());
   private static final String c;
   private static final long d;
   private static final Object[] e = new Object[24];
   private static final String[] g = new String[24];

   public static gS R(gT<?>... var0) {
      long var1 = b ^ 23231726233954L;
      return c<"ª">(new gS(), var0, -5525765140172299944L, var1);
   }

   public static gh q(Z0 var0) {
      long var1 = b ^ 77580761602137L;
      long var3 = var1 ^ 32315165099083L;
      return c<"Ó">(new Object[]{var0, var3}, 174439935891938731L, var1);
   }

   public static gh S(Supplier<List<? extends gT<?>>> var0) {
      long var1 = b ^ 55385592421318L;
      Objects.requireNonNull(var0, null);
      return c<"Ó">((Z0)var1x -> (List<? extends gT<?>>)var0.get(), 4752546260518632763L, var1);
   }

   public gS a(gT<?>... var1) {
      long var2 = b ^ 83146561343183L;
      c<"ª">(this, 6123994103854443138L, var2);
      this.a = List.of(Objects.requireNonNull(var1, null));
      this.f = 0.0F;
      this.K = 0.0F;
      this.G = (boolean)((int)d);
      return this;
   }

   public gS n(float var1, float var2) {
      this.f = var1;
      this.K = var2;
      return this;
   }

   public gS E(boolean var1) {
      this.G = var1;
      return this;
   }

   @Override
   protected TD p(p3 var1, CN7 var2) {
      long var3 = b ^ 131873491146931L;
      long var5 = var3 ^ 39750124061131L;
      String var10000 = c<"Ó">(-4431390173790645761L, var3);
      ArrayList var8 = new ArrayList(this.a.size());
      int var9 = 0;
      String var7 = var10000;

      while (var9 < this.a.size()) {
         var8.add(c<"ª">(this.a.get(var9), new Object[]{var1, null, var5}, -4431534470303637857L, var3));
         var9++;
         if (var7 != null) {
            break;
         }
      }

      return new cu(c<"ª">(this, var1, c, this.f, this.K, c<"ª">(this, -4431160827049599672L, var3), -4431441703128497588L, var3), List.copyOf(var8), this.G);
   }

   static {
      a();
      long var5 = b ^ 35538358516247L;
      Cipher var7;
      Cipher var10000 = var7 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var8 = 1; var8 < 8; var8++) {
         var10003[var8] = (byte)(var5 << var8 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var9 = var7.doFinal("RÙ.u¸ìkî\u001fãj¨ï¸^\u009b".getBytes("ISO-8859-1"));
      String var12 = a(var9).intern();
      byte var10001 = -1;
      c = var12;
      Cipher var0;
      var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var5 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var2 = 6503488685734238901L;
      byte[] var4 = var0.doFinal(
         new byte[]{
            (byte)(var2 >>> 56),
            (byte)(var2 >>> 48),
            (byte)(var2 >>> 40),
            (byte)(var2 >>> 32),
            (byte)(var2 >>> 24),
            (byte)(var2 >>> 16),
            (byte)(var2 >>> 8),
            (byte)var2
         }
      );
      long var14 = (var4[0] & 255L) << 56
         | (var4[1] & 255L) << 48
         | (var4[2] & 255L) << 40
         | (var4[3] & 255L) << 32
         | (var4[4] & 255L) << 24
         | (var4[5] & 255L) << 16
         | (var4[6] & 255L) << 8
         | var4[7] & 255L;
      var10001 = -1;
      d = var14;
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
      if (g[var4] != null) {
         return var4;
      }

      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 16;
         case 1 -> 29;
         case 2 -> 52;
         case 3 -> 39;
         case 4 -> 8;
         case 5 -> 6;
         case 6 -> 11;
         case 7 -> 57;
         case 8 -> 23;
         case 9 -> 1;
         case 10 -> 63;
         case 11 -> 3;
         case 12 -> 28;
         case 13 -> 46;
         case 14 -> 31;
         case 15 -> 47;
         case 16 -> 40;
         case 17 -> 13;
         case 18 -> 43;
         case 19 -> 12;
         case 20 -> 44;
         case 21 -> 4;
         case 22 -> 60;
         case 23 -> 25;
         case 24 -> 58;
         case 25 -> 34;
         case 26 -> 35;
         case 27 -> 15;
         case 28 -> 0;
         case 29 -> 33;
         case 30 -> 55;
         case 31 -> 62;
         case 32 -> 17;
         case 33 -> 59;
         case 34 -> 26;
         case 35 -> 20;
         case 36 -> 41;
         case 37 -> 56;
         case 38 -> 7;
         case 39 -> 50;
         case 40 -> 24;
         case 41 -> 48;
         case 42 -> 18;
         case 43 -> 9;
         case 44 -> 38;
         case 45 -> 5;
         case 46 -> 42;
         case 47 -> 30;
         case 48 -> 61;
         case 49 -> 51;
         case 50 -> 10;
         case 51 -> 22;
         case 52 -> 32;
         case 53 -> 14;
         case 54 -> 36;
         case 55 -> 2;
         case 56 -> 54;
         case 57 -> 21;
         case 58 -> 53;
         case 59 -> 19;
         case 60 -> 45;
         case 61 -> 49;
         case 62 -> 37;
         default -> 27;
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

   private static void a() {
      e[0] = "e\u0001 <";
      e[1] = ",\u001f>JYcY?5EH,81>NLvL";
      e[2] = "ty\u000f[";
      e[3] = "+'\"T+7K";
      e[4] = "w\u000b\u0005v";
      e[5] = "\u0004\u0010yK";
      e[6] = "\u0017v|\"l\u0011\u001cymm\u0011\t\u000f~d$";
      e[7] = "\u00185m\u000b";
      e[8] = float.class;
      g[8] = "java/lang/Float";
      e[9] = "KXy7";
      e[10] = "\u0007;{1";
      e[11] = "5@:U\u0011\u0003@`1Z\u0000L!n:Q\u0004\u0016U";
      e[12] = ".f5\u0001";
      e[13] = void.class;
      g[13] = "java/lang/Void";
      e[14] = "\u0013pQ7";
      e[15] = "M<AjruF3P%\u0013{M8T\u007f";
      e[16] = "\u000f\u0004|KgoP\u0002?X\u0019o5\u0006:K(|M^sDz\u0017";
      e[17] = "]4mk\u001aN\u00022.xdOg<ls\u0015\t\u000bk}d\u001e6W\u007fpnUY\u0007f\u0012";
      e[18] = "\u0012Y\u0015)\u001f!M_V:a0(Z\trY<C\u000fU4_Y\u0012Y\u0015)\u001f!M_V:a";
      e[19] = "fF\u0017A0i6_ul\u00016n[JVy9?P\u0007&1t4SDIamV";
      e[20] = "\u001e\u0017\u0005\u0011%kA\u0011F\u0002[l$\u0013F\u00194mAT\u0002N;\u0013\u0018O\u0017M:|VT\u0010\u000b[.A\u0010\u001cN#(BVCsfv\u001aHG\u000b`u\\\u0017zHbq\u0015E\u0002\u0010+~G.D\u001f'hGRB\u001e4x$";
      e[21] = "\ti\u001f\f\u007f\u0001\r;\u000e\u0015\u001d\u00146:Y\u0003\"\u000fN5\b\bo\u007f\u0006n\u001aQ%\u0002Lz_U\u001d";
      e[22] = "6\u0014`\u0013<9i\u0012#\u0000B8\f\u001c{\b8;nA|\u001f{A";
      e[23] = "Z*\u001a v\u0015\u000eh\u001cc\u00194ajE|'\f\u000e$^{am";
   }

   private static Class j(long var0, long var2) {
      Class var5 = null;
      int var4 = i(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, gS.class.getClassLoader());
            e[var4] = var5;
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = g[var4];
      int var7 = var6.indexOf(8);
      Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = j(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = e(var12, var10, var11);
         if (var13 != null) {
            e[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = f(var14[var15], var10, var11);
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
            var12 = j(1063026103912396L, 0L);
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = g[var4];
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
            e[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = j(1063026103912396L, 0L);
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
            var23 = j(1063026103912396L, 0L);
         }
      }
   }

   private static MethodHandle c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 164 && var8 != 243 && var8 != 240 && var8 != 162) {
            var11 = l(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)e[i(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 170) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 211) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)e[i(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 164) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 243) {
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
         throw new RuntimeException("a/gS" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
