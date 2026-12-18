package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.AbstractMap.SimpleImmutableEntry;
import net.minecraft.client.Camera;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Vector3f;

class CJg implements eo {
   private final Matrix4f k;
   private final Vector3f H = new Vector3f(1.0F, 0.0F, 0.0F);
   private final Vector3f J = new Vector3f(0.0F, 1.0F, 0.0F);
   private final Vector3f u = new Vector3f();
   private final Vector3f T = new Vector3f();
   private final double p;
   private final double K;
   private final double x;
   private final float B;
   private static final long a = odd.hp(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[12];
   private static final String[] c = new String[12];

   private CJg(Matrix4f var1, Camera var2, float var3) {
      Vec3 var4 = var2.position();
      this.k = var1;
      this.p = var4.x;
      this.K = var4.y;
      this.x = var4.z;
      this.B = var3;
      var1.transformDirection(this.H.rotate(var2.rotation()));
      var1.transformDirection(this.J.rotate(var2.rotation()));
      this.u.set(var2.forwardVector());
   }

   @Override
   public float u() {
      return this.B;
   }

   @Override
   public boolean M(double var1, double var3, double var5, float var7) {
      long var8 = a ^ 39920082915926L;
      double var11 = var1 - this.p;
      int var10000 = a<"ò">(3775045726686224269L, var8);
      double var13 = var3 - this.K;
      double var15 = var5 - this.x;
      int var10 = var10000;

      try {
         double var19;
         var10000 = (var19 = var11 * this.u.x + var13 * this.u.y + var15 * this.u.z - -var7) == 0.0 ? 0 : (var19 < 0.0 ? -1 : 1);
         if (var10 == 0) {
            return (boolean)var10000;
         }

         if (var10000 < 0) {
            return true;
         }
      } catch (Pl var17) {
         throw a<"ò">(var17, 3775088679489204526L, var8);
      }

      return false;
   }

   @Override
   public void m(ByteBuffer var1, double var2, double var4, double var6, float var8, float var9, float var10, int var11) {
      long var12 = a ^ 34487334700441L;
      int var10000 = a<"ò">(2570591139001534530L, var12);
      Vector3f var15 = this.k.transformPosition((float)(var2 - this.p), (float)(var4 - this.K), (float)(var6 - this.x), this.T);
      float var16 = var15.x;
      float var17 = var15.y;
      int var14 = var10000;
      float var18 = var15.z;
      float var19 = this.H.x * var8;
      float var20 = this.H.y * var8;
      float var21 = this.H.z * var8;
      float var22 = this.J.x * var8;
      float var23 = this.J.y * var8;
      float var24 = this.J.z * var8;

      try {
         float var10001 = var16 - var19 - var22;
         float var10002 = var17 - var20 - var23;
         float var10003 = var18 - var21 - var24;
         Object[] var10008 = new Object[]{null, null, null, null, null, null, var11};
         var10008[5] = var10;
         var10008[4] = var9;
         var10008[3] = var10003;
         var10008[2] = var10002;
         var10008[1] = var10001;
         var10008[0] = var1;
         s(var10008);
         var10001 = var16 + var19 - var22;
         var10002 = var17 + var20 - var23;
         var10003 = var18 + var21 - var24;
         var10008 = new Object[]{null, null, null, null, null, null, var11};
         var10008[5] = var10;
         var10008[4] = var9;
         var10008[3] = var10003;
         var10008[2] = var10002;
         var10008[1] = var10001;
         var10008[0] = var1;
         s(var10008);
         var10001 = var16 + var19 + var22;
         var10002 = var17 + var20 + var23;
         var10003 = var18 + var21 + var24;
         var10008 = new Object[]{null, null, null, null, null, null, var11};
         var10008[5] = var10;
         var10008[4] = var9;
         var10008[3] = var10003;
         var10008[2] = var10002;
         var10008[1] = var10001;
         var10008[0] = var1;
         s(var10008);
         var10001 = var16 - var19 + var22;
         var10002 = var17 - var20 + var23;
         var10003 = var18 - var21 + var24;
         var10008 = new Object[]{null, null, null, null, null, null, var11};
         var10008[5] = var10;
         var10008[4] = var9;
         var10008[3] = var10003;
         var10008[2] = var10002;
         var10008[1] = var10001;
         var10008[0] = var1;
         s(var10008);
         if (!a<"ò">(2570542203494827648L, var12)) {
            a<"ò">(++var14, 2570451327908884114L, var12);
         }
      } catch (Pl var25) {
         throw a<"ò">(var25, 2570697992361502433L, var12);
      }
   }

   private static void s(Object[] var0) {
      ((ByteBuffer)var0[0])
         .putFloat((Float)var0[1])
         .putFloat((Float)var0[2])
         .putFloat((Float)var0[3])
         .putFloat((Float)var0[4])
         .putFloat((Float)var0[5])
         .putInt((Integer)var0[6]);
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
         case 0 -> 2;
         case 1 -> 35;
         case 2 -> 33;
         case 3 -> 32;
         case 4 -> 13;
         case 5 -> 56;
         case 6 -> 50;
         case 7 -> 30;
         case 8 -> 20;
         case 9 -> 3;
         case 10 -> 53;
         case 11 -> 22;
         case 12 -> 8;
         case 13 -> 10;
         case 14 -> 62;
         case 15 -> 1;
         case 16 -> 14;
         case 17 -> 42;
         case 18 -> 40;
         case 19 -> 59;
         case 20 -> 9;
         case 21 -> 37;
         case 22 -> 19;
         case 23 -> 17;
         case 24 -> 31;
         case 25 -> 45;
         case 26 -> 24;
         case 27 -> 36;
         case 28 -> 5;
         case 29 -> 41;
         case 30 -> 43;
         case 31 -> 61;
         case 32 -> 46;
         case 33 -> 47;
         case 34 -> 16;
         case 35 -> 18;
         case 36 -> 55;
         case 37 -> 54;
         case 38 -> 52;
         case 39 -> 4;
         case 40 -> 34;
         case 41 -> 44;
         case 42 -> 60;
         case 43 -> 7;
         case 44 -> 21;
         case 45 -> 11;
         case 46 -> 15;
         case 47 -> 26;
         case 48 -> 29;
         case 49 -> 49;
         case 50 -> 25;
         case 51 -> 57;
         case 52 -> 6;
         case 53 -> 38;
         case 54 -> 51;
         case 55 -> 12;
         case 56 -> 27;
         case 57 -> 63;
         case 58 -> 23;
         case 59 -> 0;
         case 60 -> 28;
         case 61 -> 48;
         case 62 -> 58;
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

      c[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      b[0] = "\u0005\u001f\u00005";
      b[1] = int.class;
      c[1] = "java/lang/Integer";
      b[2] = "\u0014t,C\u001f";
      b[3] = "o,6x";
      b[4] = void.class;
      c[4] = "java/lang/Void";
      b[5] = "59^C";
      b[6] = boolean.class;
      c[6] = "java/lang/Boolean";
      b[7] = "J<'\u0015\\\u001bA36Z=\u0015J82\u0000";
      b[8] = "[:\u0001)qR['SBs M.J\"o_\u00063QB5\u0010V'F/\u007fDVo8";
      b[9] = "\b\u0013a\u0010\u0014dW\u000f/J-H3TsGF<\n\u000ecRL\u0001";
      b[10] = "B!?IB0B<m\"dBT5tB\\=\u001f(o\"";
      b[11] = "4<X->ww$ZkQ\u007f\r{_i,/n#\u0007e/\u00167|_)huo$S*Q";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, CJg.class.getClassLoader());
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
            var12 = b(552508085309735L, 0L);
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
            var23 = b(552508085309735L, 0L);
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
            var23 = b(552508085309735L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'J' && var8 != 'F' && var8 != 'q' && var8 != 'p') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 209) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 242) {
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
            } else if (var8 == 'F') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'q') {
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
         throw new RuntimeException("a/CJg" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
