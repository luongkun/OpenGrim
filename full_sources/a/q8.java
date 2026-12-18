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
import org.jspecify.annotations.Nullable;

public class q8 extends OB {
   private static final float Uw = 20.0F;
   public final MW<@Nullable gJ> Un;
   private final KJ UV;
   private @Nullable Po Ub;
   private static final long ab = odd.sM(MethodHandles.lookup().lookupClass());
   private static final Object[] bb = new Object[18];
   private static final String[] db = new String[18];

   public q8() {
      long var1 = ab ^ 136550484612891L;
      super();
      this.Un = new MW<>(this, null, b<"x">(-1014723916708157162L, var1));
      this.UV = new KJ();
   }

   @Override
   protected void l(MQ var1, long var2, Po var4) {
      this.Ub = var4;
   }

   @Override
   protected void I(float var1, float var2, float var3, float var4) {
      long var5 = ab ^ 34380071134438L;
      b<"ÿ">(this, Math.clamp(20.0F, var1, var2), Math.clamp(20.0F, var3, var4), -9072677660842124869L, var5);
   }

   @Override
   protected int W() {
      return 0;
   }

   @Override
   public void A(KN var1) {
      long var2 = ab ^ 65686262990599L;
      Po var4 = this.Ub;
      gJ var5 = (gJ)b<"ÿ">(this.Un, -6775992957346937613L, var2);

      try {
         if (var4 == null || var5 == null) {
            return;
         }
      } catch (Pl var7) {
         throw b<"î">(var7, -6777514279458116750L, var2);
      }

      float var6 = Math.min(b<"ÿ">(this, -6776197268895354906L, var2), b<"ÿ">(this, -6777591019487625932L, var2));
      b<"ÿ">(
         this.UV,
         var1,
         var4,
         var5,
         (b<"ÿ">(this, -6776197268895354906L, var2) - var6) / 2.0F,
         (b<"ÿ">(this, -6777591019487625932L, var2) - var6) / 2.0F,
         var6,
         -6775760779799538702L,
         var2
      );
   }

   static {
      c();
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (db[var4] != null) {
         return var4;
      }

      Object var5 = bb[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 8;
         case 1 -> 35;
         case 2 -> 49;
         case 3 -> 36;
         case 4 -> 39;
         case 5 -> 27;
         case 6 -> 41;
         case 7 -> 26;
         case 8 -> 61;
         case 9 -> 15;
         case 10 -> 33;
         case 11 -> 40;
         case 12 -> 3;
         case 13 -> 58;
         case 14 -> 43;
         case 15 -> 12;
         case 16 -> 38;
         case 17 -> 60;
         case 18 -> 7;
         case 19 -> 25;
         case 20 -> 34;
         case 21 -> 18;
         case 22 -> 29;
         case 23 -> 14;
         case 24 -> 13;
         case 25 -> 31;
         case 26 -> 5;
         case 27 -> 23;
         case 28 -> 45;
         case 29 -> 9;
         case 30 -> 28;
         case 31 -> 37;
         case 32 -> 62;
         case 33 -> 10;
         case 34 -> 21;
         case 35 -> 0;
         case 36 -> 11;
         case 37 -> 19;
         case 38 -> 22;
         case 39 -> 30;
         case 40 -> 54;
         case 41 -> 53;
         case 42 -> 59;
         case 43 -> 4;
         case 44 -> 63;
         case 45 -> 44;
         case 46 -> 55;
         case 47 -> 42;
         case 48 -> 17;
         case 49 -> 2;
         case 50 -> 20;
         case 51 -> 52;
         case 52 -> 32;
         case 53 -> 51;
         case 54 -> 1;
         case 55 -> 24;
         case 56 -> 46;
         case 57 -> 16;
         case 58 -> 47;
         case 59 -> 6;
         case 60 -> 50;
         case 61 -> 57;
         case 62 -> 48;
         default -> 56;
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

      db[var4] = new String(var13);
      return var4;
   }

   private static void c() {
      bb[0] = ";{T-";
      bb[1] = "\u001d|\u0000!";
      bb[2] = "\u001d&s.";
      bb[3] = "' 1q";
      bb[4] = "O\u001a\u0012m";
      bb[5] = "0?\r0";
      bb[6] = float.class;
      db[6] = "java/lang/Float";
      bb[7] = void.class;
      db[7] = "java/lang/Void";
      bb[8] = "{YC^";
      bb[9] = "];;)\u001a%V4*f{+]?.<";
      bb[10] = "3!L@";
      bb[11] = "W\u0011#t\u0007bVX (kvnR(u\u000f>U\u000e)4\u000e\u000eT\u0017kr\u0010h\u0012T1sk5\u0016\u0011itZkU\u0005>NWo\u000fR2\"\u0006wP\u0014Qr\noT\u000b=#\u00120\u0012hm/\n4\r\u0004<7UrnUa!\u00022\rXh1T\u000e";
      bb[12] = "\u0005rD_sK\u001cuJeOv[nF_m\u001a\nv\u0019\u0019\u000eJ\u0006n\u001d\u0006b\u001b\u001e1[e3F\bf\u001b\u0006>O\u00180'";
      bb[13] = "Z~|\u0001pICyr;Ut\u0004b~\u0001n\u0018Uz!G\r";
      bb[14] = "y5Lqcd(=\u00102\u001d0D{\u00165e&|.M2`Y";
      bb[15] = "el\u0007u\u001cr4gG0u\u0003Z?U4\n*kn^tO";
      bb[16] = "iK1\t\u000eXpL?3\u001ae2\u0007;\t\u000eYuX4Js\\:_hNO\u001beP+3";
      bb[17] = "]'\"vi\u0011D ,Lo,\u0003; vw@R#\u007f0\u0014";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = bb[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(db[var4], false, q8.class.getClassLoader());
            bb[var4] = var5;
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
      Object var5 = bb[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = db[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = c(var12, var10, var11);
         if (var13 != null) {
            bb[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
               if (var13 != null) {
                  bb[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = f(662625362471142L, 0L);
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
      Object var5 = bb[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = db[var4];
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
            bb[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(662625362471142L, 0L);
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
                  bb[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = f(662625362471142L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 213 && var8 != 218 && var8 != 'x' && var8 != 228) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)bb[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 255) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 238) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)bb[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 213) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 218) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'x') {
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
         throw new RuntimeException("a/q8" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
