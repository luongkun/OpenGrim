package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Objects;
import java.util.AbstractMap.SimpleImmutableEntry;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public class gb extends g3<gb> {
   private final a0 p;
   private static final long a = odd.KP(MethodHandles.lookup().lookupClass());
   private static final String c;
   private static final Object[] f = new Object[20];
   private static final String[] h = new String[20];

   private gb(a0 var1, oZ var2) {
      super(var2);
      this.p = Objects.requireNonNull(var1, null);
   }

   static gb P(Object[] var0) {
      long var1 = (Long)var0[0];
      var1 = a ^ var1;
      return new gb((a0)var0[1], c<"L">(-4003535852156986152L, var1));
   }

   protected gb y(oZ var1) {
      return new gb(this.p, var1);
   }

   @Override
   protected TD p(p3 var1, CN7 var2) {
      long var3 = a ^ 38786622793097L;
      xu var5 = c<"ÿ">(var1, var2, -4431149155761966053L, var3);
      FO var6 = Objects.requireNonNull(c<"ó">(this.p, var5, -4429781741291962746L, var3), null);
      return new e_(
         c<"ó">(
            this,
            var1,
            c,
            c<"ó">(var2, -4429686286886829589L, var3),
            c<"ó">(var2, -4430989377949519365L, var3),
            c<"ó">(this, var5, -4429793245487907652L, var3),
            -4431214382688532984L,
            var3
         ),
         var6
      );
   }

   static {
      c();
      long var0 = a ^ 12259942406597L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var4 = var2.doFinal("ù©ÉV_)\u008a\rþ \"a#ÿüm\u001a\u0013ÿþ¦¤<§".getBytes("ISO-8859-1"));
      String var5 = a(var4).intern();
      byte var10001 = -1;
      c = var5;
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
      if (h[var4] != null) {
         return var4;
      }

      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 2;
         case 1 -> 28;
         case 2 -> 61;
         case 3 -> 18;
         case 4 -> 14;
         case 5 -> 6;
         case 6 -> 4;
         case 7 -> 38;
         case 8 -> 45;
         case 9 -> 53;
         case 10 -> 44;
         case 11 -> 54;
         case 12 -> 27;
         case 13 -> 25;
         case 14 -> 60;
         case 15 -> 22;
         case 16 -> 11;
         case 17 -> 34;
         case 18 -> 16;
         case 19 -> 0;
         case 20 -> 1;
         case 21 -> 20;
         case 22 -> 51;
         case 23 -> 52;
         case 24 -> 47;
         case 25 -> 23;
         case 26 -> 62;
         case 27 -> 48;
         case 28 -> 10;
         case 29 -> 41;
         case 30 -> 35;
         case 31 -> 26;
         case 32 -> 5;
         case 33 -> 30;
         case 34 -> 59;
         case 35 -> 32;
         case 36 -> 56;
         case 37 -> 17;
         case 38 -> 21;
         case 39 -> 8;
         case 40 -> 3;
         case 41 -> 33;
         case 42 -> 37;
         case 43 -> 42;
         case 44 -> 57;
         case 45 -> 43;
         case 46 -> 24;
         case 47 -> 50;
         case 48 -> 12;
         case 49 -> 19;
         case 50 -> 13;
         case 51 -> 49;
         case 52 -> 55;
         case 53 -> 63;
         case 54 -> 36;
         case 55 -> 58;
         case 56 -> 15;
         case 57 -> 29;
         case 58 -> 7;
         case 59 -> 9;
         case 60 -> 46;
         case 61 -> 40;
         case 62 -> 31;
         default -> 39;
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

      h[var4] = new String(var13);
      return var4;
   }

   private static void c() {
      f[0] = "G\u0014Th";
      f[1] = "/\u001agf";
      f[2] = "\u0005\rlS";
      f[3] = "%\u0005\u0001w";
      f[4] = "F\u0011|n";
      f[5] = "7\u0002)\u000f";
      f[6] = "\fC5\"Kf\u0007L$m6~\u0014K-$";
      f[7] = float.class;
      h[7] = "java/lang/Float";
      f[8] = "Dj\u0001\u0005";
      f[9] = "D%v?";
      f[10] = "\u0007\u0015~\u0007?";
      f[11] = "?\u00172SL\u00014\u0018#\u001c-\u000f?\u0013'F";
      f[12] = "]\rS&t,\u0000IC=J5dM[';%\u000b\u001d\u001a}sE^\u0006G82'T\u0011\u001b~J";
      f[13] = "^\u0002!3+d]\u00131^\u0010\u000e\b\u00189/!aXYcgA0\f\u0001` !|H\u000e=^";
      f[14] = "E1\u0016\u0006L\u0006F \u0006kWl\u0010a\u0016[X\u0017Sh\u0010U&\u0000I(\u0002\u0001L\u0003X8o";
      f[15] = "\u0012\u0005gv\u000ewN\u0018exo9-Vx4Q|T\u00129*\u0005G";
      f[16] = "h\u0005\u001d{X\u00068DG38 RCAj\u0001\u0019k\u0001\u0006p\u0000im\u0010\u001e4YY1\r\u001c:8S(\u001e\rjW\u0003iDE\n";
      f[17] = "\u0004P_&\u0005\t\u0007AOK\u0010cT\rFr\u001fZ\u0016J\\so_\u000fJ\u0019.WX\u0017PXKS\u001e\u0014\u000e\u001d2\u0017_\nZ&w\u0012\u001fV\u000b_3S\u0001\u00020\u0018u\f[\u0016PT1\u0003\u0006h\u000e\\1\u0010\b\u0004\fB9^c";
      f[18] = "cb0(8Q?\u007f2&Y\u0005\\1/jgZ%unt3a";
      f[19] = "\u0017w]-VPT~[#(V.~\u0014d\u0018UU=\u001db\u0016";
   }

   private static Class j(long var0, long var2) {
      Class var5 = null;
      int var4 = i(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(h[var4], false, gb.class.getClassLoader());
            f[var4] = var5;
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
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = h[var4];
      int var7 = var6.indexOf(8);
      Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = j(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = e(var12, var10, var11);
         if (var13 != null) {
            f[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = f(var14[var15], var10, var11);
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
            var12 = j(817560919736202L, 0L);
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
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = h[var4];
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
            f[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = j(817560919736202L, 0L);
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
            var23 = j(817560919736202L, 0L);
         }
      }
   }

   private static MethodHandle c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 's' && var8 != 244 && var8 != 'L' && var8 != 'y') {
            var11 = l(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[i(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 243) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 255) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[i(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 's') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 244) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'L') {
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
         throw new RuntimeException("a/gb" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
