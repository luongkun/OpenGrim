package a;

import com.mojang.math.MatrixUtil;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.AbstractMap.SimpleImmutableEntry;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import org.joml.Matrix3x2fStack;
import org.joml.Matrix4f;
import org.joml.Vector3f;

public class Vk implements lf {
   private final GuiGraphicsExtractor F;
   private static String[] E;
   private static final Object[] a = new Object[7];
   private static final String[] b = new String[7];

   private Vk(GuiGraphicsExtractor var1) {
      this.F = var1;
   }

   public static _F W(GuiGraphicsExtractor var0, double var1, double var3, float var5) {
      return _F.f(new Vk(var0), z3.N, var1, var3, var5);
   }

   public static GuiGraphicsExtractor o(_F var0) {
      return ((Vk)var0.S()).F;
   }

   public static Matrix3x2fStack p(_F var0) {
      return o(var0).pose();
   }

   public static Matrix4f o(_F var0) {
      return C02.S(p(var0));
   }

   @Override
   public void T() {
      this.F.pose().pushMatrix();
   }

   @Override
   public void e() {
      this.F.pose().popMatrix();
   }

   @Override
   public void O(float var1, float var2) {
      this.F.pose().translate(var1, var2);
   }

   @Override
   public void p(float var1, float var2) {
      this.F.pose().scale(var1, var2);
   }

   @Override
   public void l(float var1) {
      this.F.pose().rotate(var1);
   }

   @Override
   public void e(float var1, float var2, float var3) {
      this.F.pose().rotateAbout(var1, var2, var3);
   }

   @Override
   public Gz k() {
      Matrix3x2fStack var1 = this.F.pose();
      return new Gz(var1.m00(), var1.m10(), var1.m20(), var1.m01(), var1.m11(), var1.m21());
   }

   @Override
   public void z(Gz var1) {
      this.F.pose().set((float)var1.p(), (float)var1.q(), (float)var1.P(), (float)var1.D(), (float)var1.A(), (float)var1.L());
   }

   @Override
   public Ra R(float var1, float var2, float var3, float var4) {
      Matrix4f var5 = C02.S(this.F.pose());

      try {
         if (MatrixUtil.isIdentity(var5)) {
            return new Ra(var1, var2, var3, var4);
         }
      } catch (Pl var14) {
         throw a(var14);
      }

      Vector3f var6 = new Vector3f(var1, var2, 0.0F);
      Vector3f var7 = new Vector3f(var1 + var3, var2, 0.0F);
      Vector3f var8 = new Vector3f(var1, var2 + var4, 0.0F);
      Vector3f var9 = new Vector3f(var1 + var3, var2 + var4, 0.0F);
      var5.transformPosition(var6);
      var5.transformPosition(var7);
      var5.transformPosition(var8);
      var5.transformPosition(var9);
      float var10 = Math.min(Math.min(var6.x, var7.x), Math.min(var8.x, var9.x));
      float var11 = Math.min(Math.min(var6.y, var7.y), Math.min(var8.y, var9.y));
      float var12 = Math.max(Math.max(var6.x, var7.x), Math.max(var8.x, var9.x));
      float var13 = Math.max(Math.max(var6.y, var7.y), Math.max(var8.y, var9.y));
      return new Ra(var10, var11, var12 - var10, var13 - var11);
   }

   public static void L(String[] var0) {
      E = var0;
   }

   public static String[] H() {
      return E;
   }

   static {
      long var0 = odd.Np(MethodHandles.lookup().lookupClass()) ^ 62422745257959L;
      a();
      if (a<"Ù">(8053353283089737355L, var0) != null) {
         a<"Ù">(new String[4], 8053429626302867175L, var0);
      }
   }

   private static Pl a(Pl var0) {
      return var0;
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
         case 0 -> 45;
         case 1 -> 21;
         case 2 -> 6;
         case 3 -> 18;
         case 4 -> 17;
         case 5 -> 30;
         case 6 -> 26;
         case 7 -> 43;
         case 8 -> 0;
         case 9 -> 24;
         case 10 -> 59;
         case 11 -> 46;
         case 12 -> 16;
         case 13 -> 19;
         case 14 -> 20;
         case 15 -> 55;
         case 16 -> 3;
         case 17 -> 47;
         case 18 -> 41;
         case 19 -> 11;
         case 20 -> 4;
         case 21 -> 36;
         case 22 -> 29;
         case 23 -> 62;
         case 24 -> 58;
         case 25 -> 37;
         case 26 -> 44;
         case 27 -> 40;
         case 28 -> 42;
         case 29 -> 14;
         case 30 -> 32;
         case 31 -> 8;
         case 32 -> 61;
         case 33 -> 33;
         case 34 -> 48;
         case 35 -> 31;
         case 36 -> 63;
         case 37 -> 56;
         case 38 -> 22;
         case 39 -> 25;
         case 40 -> 39;
         case 41 -> 28;
         case 42 -> 10;
         case 43 -> 9;
         case 44 -> 12;
         case 45 -> 34;
         case 46 -> 7;
         case 47 -> 50;
         case 48 -> 60;
         case 49 -> 2;
         case 50 -> 53;
         case 51 -> 54;
         case 52 -> 57;
         case 53 -> 52;
         case 54 -> 38;
         case 55 -> 5;
         case 56 -> 15;
         case 57 -> 51;
         case 58 -> 1;
         case 59 -> 49;
         case 60 -> 35;
         case 61 -> 23;
         case 62 -> 27;
         default -> 13;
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
      a[0] = "&uy|";
      a[1] = "%`\u0010v\u0006\tP@\u001by\u0017F-X\b~\u001e\u000fE";
      a[2] = "f!CuZ\f\u0013\u0001HzKCn\u0019[}B\n\u0006";
      a[3] = void.class;
      b[3] = "java/lang/Void";
      a[4] = "r`K E1yoZo$?rd^5";
      a[5] = "1=z\tZx2;,r+\u0012i9,IQun$~Ik";
      a[6] = "\u001dV7!l\n\u001ePaZ\u0019`ERaag\u0007BO3a]Z\u001fM:7-\u000bCJhZ";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = a[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(b[var4], false, Vk.class.getClassLoader());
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
            var12 = b(309588674396919L, 0L);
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
            var23 = b(309588674396919L, 0L);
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
            var23 = b(309588674396919L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 202 && var8 != 194 && var8 != 222 && var8 != 'p') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)a[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 200) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 217) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)a[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 202) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 194) {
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
         throw new RuntimeException("a/Vk" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
