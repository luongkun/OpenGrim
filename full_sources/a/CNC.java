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

public record CNC(a8 dc, float Uf, float UA, float UT) {
   public static final CNC d;
   public static final CNC m;
   private static final long a = odd.TT(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[15];
   private static final String[] c = new String[15];

   public CNC(a8 dc, float Uf, float UA, float UT) {
      long var5 = a ^ 111990871691352L;
      long var7 = var5 ^ 97842778274152L;
      super();
      a8 var10000 = Objects.requireNonNull(dc, null);
      Object[] var10004 = new Object[]{null, Uf};
      var10004[0] = var7;
      a<"Î">(var10000, var10004, -6379690348084077138L, var5);
      a<"A">(UA, "a minimum", -6379872388932071881L, var5);
      if (!Float.isNaN(UT) && !(UT < UA)) {
         this.dc = dc;
         this.Uf = Uf;
         this.UA = UA;
         this.UT = UT;
      } else {
         throw new IllegalArgumentException((String)null);
      }
   }

   public static CNC X(float var0) {
      long var1 = a ^ 68694883993869L;
      return new CNC(a<"Þ">(4477379906966073514L, var1), var0, 0.0F, Float.POSITIVE_INFINITY);
   }

   public static CNC B(float var0) {
      long var1 = a ^ 92316999680371L;
      return new CNC(a<"Þ">(-5306243321667404955L, var1), var0, 0.0F, Float.POSITIVE_INFINITY);
   }

   public CNC Q(float var1) {
      return new CNC(this.dc, this.Uf, var1, Math.max(this.UT, var1));
   }

   public CNC t(float var1) {
      return new CNC(this.dc, this.Uf, this.UA, var1);
   }

   public boolean y() {
      long var1 = a ^ 42468245935198L;
      return this.dc == a<"Þ">(2553851849215454792L, var1);
   }

   public boolean v() {
      long var1 = a ^ 102303185623545L;
      return this.dc == a<"Þ">(7986934446854354890L, var1);
   }

   public float A(float var1, float var2) {
      long var3 = a ^ 135084262169909L;
      float var5 = Math.clamp(this.UA, var1, var2);
      return this.dc == a<"Þ">(-6189461100519381870L, var3) ? Math.clamp(this.Uf, var5, Math.clamp(this.UT, var1, var2)) : var5;
   }

   public float s(float var1, float var2) {
      long var3 = a ^ 33034565123787L;
      return this.dc == a<"Þ">(5324654698446407532L, var3) ? a<"Î">(this, var1, var2, 5324492274203304988L, var3) : Math.clamp(this.UT, var1, var2);
   }

   static {
      long var0 = a ^ 99525384609118L;
      a();
      d = new CNC(a<"Þ">(-6164881566832747538L, var0), 0.0F, 0.0F, Float.POSITIVE_INFINITY);
      m = new CNC(a<"Þ">(-6165343090922065043L, var0), 0.0F, 0.0F, Float.POSITIVE_INFINITY);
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
         case 0 -> 17;
         case 1 -> 8;
         case 2 -> 63;
         case 3 -> 27;
         case 4 -> 50;
         case 5 -> 34;
         case 6 -> 42;
         case 7 -> 46;
         case 8 -> 53;
         case 9 -> 55;
         case 10 -> 41;
         case 11 -> 48;
         case 12 -> 62;
         case 13 -> 18;
         case 14 -> 11;
         case 15 -> 22;
         case 16 -> 20;
         case 17 -> 2;
         case 18 -> 25;
         case 19 -> 52;
         case 20 -> 57;
         case 21 -> 38;
         case 22 -> 6;
         case 23 -> 14;
         case 24 -> 16;
         case 25 -> 12;
         case 26 -> 7;
         case 27 -> 13;
         case 28 -> 1;
         case 29 -> 24;
         case 30 -> 3;
         case 31 -> 61;
         case 32 -> 28;
         case 33 -> 10;
         case 34 -> 5;
         case 35 -> 37;
         case 36 -> 26;
         case 37 -> 31;
         case 38 -> 47;
         case 39 -> 56;
         case 40 -> 43;
         case 41 -> 0;
         case 42 -> 51;
         case 43 -> 19;
         case 44 -> 54;
         case 45 -> 49;
         case 46 -> 21;
         case 47 -> 32;
         case 48 -> 58;
         case 49 -> 60;
         case 50 -> 45;
         case 51 -> 9;
         case 52 -> 15;
         case 53 -> 4;
         case 54 -> 40;
         case 55 -> 39;
         case 56 -> 29;
         case 57 -> 33;
         case 58 -> 35;
         case 59 -> 36;
         case 60 -> 23;
         case 61 -> 44;
         case 62 -> 59;
         default -> 30;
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
      b[0] = "_?N{w";
      b[1] = float.class;
      c[1] = "java/lang/Float";
      b[2] = "\u0017]*6";
      b[3] = "v\u0013a5";
      b[4] = "\\GFr$\nWHW=Y\u0012DO^t";
      b[5] = "l^Y>`R\u0019~R1q\u001dxpY:uG\f";
      b[6] = void.class;
      c[6] = "java/lang/Void";
      b[7] = "M]\u001cl\u0010-FR\r#q#MY\ty";
      b[8] = "N)|\u000b\u0012}\u001d,.JyZwhh[Eq\u0010;m\t\u0004";
      b[9] = "e$WD>]bdK \u000fe$=\\P<\f!nX :\u00061.OI?U5^IC/\u0015\"7L\u0010+e";
      b[10] = "qrFd \u0012\"w\u0014%K7H3R4w\u001e/`Wf6";
      b[11] = "\u0002u\u0014ie\u001cQpF(\u000e?;4\u000092\u0010\\g\u0005ks";
      b[12] = "\u007f4:>Bb,1h\u007f)xFu.n\u0015n!&+<T";
      b[13] = "\u0001T?P!zE\u00105T\u0011E;\u0016'Ra{R\u0013tV\u0011;D\u0000?\u0002`qE\r ;mbR\u001a>Rh1Vj";
      b[14] = "\u0014\u000b\u0014\u001c\u0003)G\u000eF]h\u0017-OEA\u0015sS\u0011\u0003@\u0003N\u0011\n\u0018CQ \\\u0011I^h";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, CNC.class.getClassLoader());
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
            var12 = b(539129824424164L, 0L);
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
            var23 = b(539129824424164L, 0L);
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
            var23 = b(539129824424164L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'J' && var8 != 'j' && var8 != 222 && var8 != 'X') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 206) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'A') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'J') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'j') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 222) {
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
         throw new RuntimeException("a/CNC" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
