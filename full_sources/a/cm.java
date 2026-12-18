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

public abstract class cm {
   private static final float i = -1.0F;
   public final Lu H;
   public final HO O;
   public final HO x;
   public final L0 w;
   public final L0 h;
   public final L0 Q;
   private static boolean j;
   private static final long d = odd.GE(MethodHandles.lookup().lookupClass());
   private static final Object[] J = new Object[17];
   private static final String[] T = new String[17];

   protected cm(Uj var1, int var2) {
      long var3 = d ^ 85682141950720L;
      super();
      this.H = b<"Ò">(var1, var2, -3408264990116296814L, var3);
      this.O = b<"Ò">(var1, true, -3408508059009113924L, var3);
      this.x = b<"Ò">(var1, false, -3408508059009113924L, var3);
      this.w = b<"Ò">(var1, 1.0F, -3408204593336800378L, var3);
      this.h = b<"Ò">(var1, -1.0F, -3408204593336800378L, var3);
      this.Q = b<"Ò">(var1, -1.0F, -3408204593336800378L, var3);
   }

   public final void d(boolean var1, float var2) {
      long var3 = d ^ 31063110148955L;
      b<"Ò">(this.O, var1, -4545938781752924216L, var3);
      b<"Ò">(this.w, var2, -4546248382907700859L, var3);
   }

   public final void J(boolean var1) {
      long var2 = d ^ 40002543323358L;
      b<"Ò">(this.x, var1, 3129065931237887053L, var2);
   }

   public final void c(float var1, float var2) {
      long var3 = d ^ 121970668816443L;
      b<"Ò">(this.h, var1, -1474918431532678427L, var3);
      b<"Ò">(this.Q, var2, -1474918431532678427L, var3);
   }

   public static void F(boolean var0) {
      j = var0;
   }

   public static boolean I() {
      return j;
   }

   public static boolean X() {
      boolean var0 = I();
      return !var0;
   }

   static {
      long var0 = d ^ 115844722762548L;
      a();
      if (b<"p">(36120754149435976L, var0)) {
         b<"p">(true, 38276291171924555L, var0);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (T[var4] != null) {
         return var4;
      }

      Object var5 = J[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 8;
         case 1 -> 50;
         case 2 -> 49;
         case 3 -> 19;
         case 4 -> 31;
         case 5 -> 53;
         case 6 -> 18;
         case 7 -> 16;
         case 8 -> 57;
         case 9 -> 55;
         case 10 -> 10;
         case 11 -> 3;
         case 12 -> 14;
         case 13 -> 54;
         case 14 -> 30;
         case 15 -> 0;
         case 16 -> 62;
         case 17 -> 48;
         case 18 -> 20;
         case 19 -> 7;
         case 20 -> 60;
         case 21 -> 21;
         case 22 -> 56;
         case 23 -> 27;
         case 24 -> 1;
         case 25 -> 38;
         case 26 -> 24;
         case 27 -> 23;
         case 28 -> 45;
         case 29 -> 58;
         case 30 -> 25;
         case 31 -> 29;
         case 32 -> 51;
         case 33 -> 37;
         case 34 -> 35;
         case 35 -> 13;
         case 36 -> 6;
         case 37 -> 5;
         case 38 -> 47;
         case 39 -> 26;
         case 40 -> 61;
         case 41 -> 32;
         case 42 -> 33;
         case 43 -> 36;
         case 44 -> 43;
         case 45 -> 42;
         case 46 -> 15;
         case 47 -> 12;
         case 48 -> 59;
         case 49 -> 11;
         case 50 -> 44;
         case 51 -> 9;
         case 52 -> 52;
         case 53 -> 28;
         case 54 -> 4;
         case 55 -> 63;
         case 56 -> 46;
         case 57 -> 41;
         case 58 -> 34;
         case 59 -> 40;
         case 60 -> 39;
         case 61 -> 2;
         case 62 -> 22;
         default -> 17;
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

      T[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      J[0] = "\u000fx\u000bM";
      J[1] = boolean.class;
      T[1] = "java/lang/Boolean";
      J[2] = "\u0016H!y";
      J[3] = float.class;
      T[3] = "java/lang/Float";
      J[4] = "\u001363o";
      J[5] = int.class;
      T[5] = "java/lang/Integer";
      J[6] = "V/EL";
      J[7] = "~Q \u001a";
      J[8] = void.class;
      T[8] = "java/lang/Void";
      J[9] = "J;\u0001?\u0003\u0015A4\u0010pb\u001bJ?\u0014*";
      J[10] = "@.'~Qv\u001e=0h7Vy50x[\"\u0015-$m7!\u0001r&,\rzG+s\u0011";
      J[11] = "dh?*gg#qq\u0017+\u0002\"bh{hn:v}\u0017oc=\u007fg}1p*i\u0001";
      J[12] = "c3hB@\u0000$*&\u007f\u001ded1-\u000f\r[#w;NqY9;i\u001e\t\u0003`1(\u007f";
      J[13] = "[A[$MkY\u001cAk5\r`E\nf\\h[\u000e[fIQ]\u0007\fp\bk\u0006AU%5";
      J[14] = ",9='8\u001dlj3n]i\u0011.qu1\u0019}6e`]\u001aiig!gA/02\u001c";
      J[15] = "\u0010\u001e\b(qeW\u0007F\u0015\u0011\u0000\u0016]D|y;]\fDi@;\u0012\f\u0006mz9O\u0016I\u0015";
      J[16] = "+78JI)kd6\u0003,R\u0016 t\u0018@-z8`\r,";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = J[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(T[var4], false, cm.class.getClassLoader());
            J[var4] = var5;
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
      Object var5 = J[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = T[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            J[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  J[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(654077992547509L, 0L);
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
      Object var5 = J[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = T[var4];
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
            J[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(654077992547509L, 0L);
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
                  J[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(654077992547509L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'B' && var8 != 'y' && var8 != 165 && var8 != 216) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)J[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 210) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'p') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)J[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'B') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'y') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 165) {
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
         throw new RuntimeException("a/cm" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
