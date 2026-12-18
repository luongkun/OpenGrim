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
import net.minecraft.client.gui.Font;
import net.minecraft.network.chat.Component;
import net.minecraft.util.FormattedCharSequence;
import org.joml.Matrix3x2f;
import org.jspecify.annotations.Nullable;

public enum CNJ {
   private static final long a = odd.Jt(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[7];
   private static final String[] c = new String[7];

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public static void T(_F var0, Font var1, @Nullable String var2, float var3, float var4, int var5, boolean var6) {
      long var7 = a ^ 70886201095525L;
      int[] var9 = a<"f">(8091064918990210314L, var7);

      label31: {
         label30: {
            String var10000;
            label29: {
               try {
                  var10000 = var2;
                  if (var9 == null) {
                     break label29;
                  }

                  if (var2 == null) {
                     break label30;
                  }
               } catch (Pl var12) {
                  throw a<"f">(var12, 8091231337946040650L, var7);
               }

               var10000 = var2;
            }

            try {
               if (!var10000.isEmpty()) {
                  break label31;
               }
            } catch (Pl var11) {
               throw a<"f">(var11, 8091231337946040650L, var7);
            }
         }

         try {
            return;
         } catch (Pl var10) {
            throw a<"f">(var10, 8091231337946040650L, var7);
         }
      }

      W7 var10003 = W7.s;
      Object[] var10009 = new Object[]{null, null, null, null, null, null, null, var6};
      var10009[6] = var5;
      var10009[5] = var4;
      var10009[4] = var3;
      var10009[3] = var10003;
      var10009[2] = var2;
      var10009[1] = var1;
      var10009[0] = var0;
      d(var10009);
   }

   public static void U(_F var0, Font var1, @Nullable FormattedCharSequence var2, float var3, float var4, int var5, boolean var6) {
      try {
         if (var2 == null) {
            return;
         }
      } catch (Pl var7) {
         throw a(var7);
      }

      W7 var10003 = W7.Q;
      Object[] var10009 = new Object[]{null, null, null, null, null, null, null, var6};
      var10009[6] = var5;
      var10009[5] = var4;
      var10009[4] = var3;
      var10009[3] = var10003;
      var10009[2] = var2;
      var10009[1] = var1;
      var10009[0] = var0;
      d(var10009);
   }

   public static void G(_F var0, Font var1, @Nullable Component var2, float var3, float var4, int var5, boolean var6) {
      try {
         if (var2 == null) {
            return;
         }
      } catch (Pl var7) {
         throw a(var7);
      }

      FormattedCharSequence var10002 = var2.getVisualOrderText();
      W7 var10003 = W7.Q;
      Object[] var10009 = new Object[]{null, null, null, null, null, null, null, var6};
      var10009[6] = var5;
      var10009[5] = var4;
      var10009[4] = var3;
      var10009[3] = var10003;
      var10009[2] = var10002;
      var10009[1] = var1;
      var10009[0] = var0;
      d(var10009);
   }

   private static void d(Object[] var0) {
      _F var6 = (_F)var0[0];
      var6.c(new QJ(new Matrix3x2f(Vk.p(var6)), (Font)var0[1], var0[2], (W7)var0[3], (Float)var0[4], (Float)var0[5], (Integer)var0[6], (Boolean)var0[7]));
   }

   static {
      a();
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
         case 0 -> 48;
         case 1 -> 62;
         case 2 -> 4;
         case 3 -> 20;
         case 4 -> 26;
         case 5 -> 23;
         case 6 -> 39;
         case 7 -> 12;
         case 8 -> 7;
         case 9 -> 28;
         case 10 -> 50;
         case 11 -> 61;
         case 12 -> 42;
         case 13 -> 10;
         case 14 -> 31;
         case 15 -> 6;
         case 16 -> 2;
         case 17 -> 8;
         case 18 -> 57;
         case 19 -> 13;
         case 20 -> 36;
         case 21 -> 38;
         case 22 -> 59;
         case 23 -> 56;
         case 24 -> 41;
         case 25 -> 21;
         case 26 -> 43;
         case 27 -> 49;
         case 28 -> 11;
         case 29 -> 58;
         case 30 -> 60;
         case 31 -> 45;
         case 32 -> 24;
         case 33 -> 30;
         case 34 -> 17;
         case 35 -> 9;
         case 36 -> 54;
         case 37 -> 46;
         case 38 -> 35;
         case 39 -> 32;
         case 40 -> 40;
         case 41 -> 0;
         case 42 -> 27;
         case 43 -> 63;
         case 44 -> 14;
         case 45 -> 29;
         case 46 -> 3;
         case 47 -> 18;
         case 48 -> 1;
         case 49 -> 5;
         case 50 -> 33;
         case 51 -> 34;
         case 52 -> 51;
         case 53 -> 47;
         case 54 -> 25;
         case 55 -> 55;
         case 56 -> 15;
         case 57 -> 44;
         case 58 -> 52;
         case 59 -> 37;
         case 60 -> 16;
         case 61 -> 53;
         case 62 -> 19;
         default -> 22;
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
      b[0] = "C</\u0012";
      b[1] = "J&";
      b[2] = "6BY\u00112";
      b[3] = "${R\u000f";
      b[4] = "eLNJ\u0012+nC_\u0005s%eH[_";
      b[5] = "t!Ug\u000b,t:NV$Hs9\u00182\u0004%wmD.`";
      b[6] = "\u0004\u0011k,1\bM\u0018h=_\u0006=D*~6\u0004E\u0017(<<o\u0007A*(4\u0017TCh\"_";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, CNJ.class.getClassLoader());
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
            var12 = b(309741430813166L, 0L);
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
            var23 = b(309741430813166L, 0L);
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
            var23 = b(309741430813166L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'V' && var8 != 'X' && var8 != 206 && var8 != 196) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 246) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'f') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'V') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'X') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 206) {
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
         throw new RuntimeException("a/CNJ" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
