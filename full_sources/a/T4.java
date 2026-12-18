package a;

import com.mojang.blaze3d.IndexType;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.textures.GpuTextureView;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Optional;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.function.Consumer;
import org.joml.Vector4fc;
import org.jspecify.annotations.Nullable;

class T4 {
   private RenderTarget Y;
   private GpuTextureView i;
   private Optional<Vector4fc> H = Optional.empty();
   private @Nullable GpuTextureView T;
   private RenderPipeline M;
   private GpuBufferSlice s;
   private @Nullable GpuBufferSlice u;
   private @Nullable Consumer<RenderPass> Z;
   private tQ N;
   private Gg l;
   private @Nullable Gg v;
   private GpuBuffer F;
   private IndexType A;
   private int E;
   private int h;
   private static final long a = odd.nr(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[12];
   private static final String[] c = new String[12];

   T4 J(Object[] var1) {
      this.Y = (RenderTarget)var1[0];
      this.i = (GpuTextureView)var1[1];
      this.H = (Optional<Vector4fc>)var1[2];
      this.T = (GpuTextureView)var1[3];
      return this;
   }

   T4 B(Object[] var1) {
      this.M = (RenderPipeline)var1[0];
      this.s = (GpuBufferSlice)var1[1];
      this.u = (GpuBufferSlice)var1[2];
      this.Z = (Consumer<RenderPass>)var1[3];
      this.N = (tQ)var1[4];
      return this;
   }

   T4 i(Object[] var1) {
      long var4 = (Long)var1[3];
      var4 = a ^ var4;
      this.l = (Gg)var1[0];
      this.v = (Gg)var1[1];
      int var10000 = a<"I">(-2642132288779887604L, var4);
      this.F = (GpuBuffer)var1[2];
      this.A = (IndexType)var1[4];
      this.E = (Integer)var1[5];
      this.h = (Integer)var1[6];
      int var10 = var10000;

      try {
         if (a<"I">(-2642028594390297568L, var4)) {
            a<"I">(++var10, -2642191020687744281L, var4);
         }

         return this;
      } catch (Pl var11) {
         throw a<"I">(var11, -2641944204653617010L, var4);
      }
   }

   RenderTarget P(Object[] var1) {
      return this.Y;
   }

   GpuTextureView E(Object[] var1) {
      return this.i;
   }

   Optional a(Object[] var1) {
      return this.H;
   }

   @Nullable GpuTextureView J(Object[] var1) {
      return this.T;
   }

   RenderPipeline P(Object[] var1) {
      return this.M;
   }

   GpuBufferSlice j(Object[] var1) {
      return this.s;
   }

   @Nullable GpuBufferSlice H(Object[] var1) {
      return this.u;
   }

   @Nullable Consumer z(Object[] var1) {
      return this.Z;
   }

   tQ k(Object[] var1) {
      return this.N;
   }

   Gg Q(Object[] var1) {
      return this.l;
   }

   @Nullable Gg o(Object[] var1) {
      return this.v;
   }

   GpuBuffer u(Object[] var1) {
      return this.F;
   }

   IndexType a(Object[] var1) {
      return this.A;
   }

   int H(Object[] var1) {
      return this.E;
   }

   int t(Object[] var1) {
      return this.h;
   }

   private void s(Object[] var1) {
      this.Y = null;
      this.i = null;
      this.H = Optional.empty();
      this.T = null;
      this.M = null;
      this.s = null;
      this.u = null;
      this.Z = null;
      this.N = null;
      this.l = null;
      this.v = null;
      this.F = null;
      this.A = null;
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
         case 0 -> 12;
         case 1 -> 44;
         case 2 -> 21;
         case 3 -> 24;
         case 4 -> 58;
         case 5 -> 63;
         case 6 -> 28;
         case 7 -> 54;
         case 8 -> 26;
         case 9 -> 53;
         case 10 -> 3;
         case 11 -> 19;
         case 12 -> 61;
         case 13 -> 14;
         case 14 -> 30;
         case 15 -> 36;
         case 16 -> 37;
         case 17 -> 31;
         case 18 -> 59;
         case 19 -> 51;
         case 20 -> 60;
         case 21 -> 18;
         case 22 -> 62;
         case 23 -> 32;
         case 24 -> 52;
         case 25 -> 7;
         case 26 -> 2;
         case 27 -> 55;
         case 28 -> 17;
         case 29 -> 38;
         case 30 -> 40;
         case 31 -> 25;
         case 32 -> 6;
         case 33 -> 45;
         case 34 -> 23;
         case 35 -> 43;
         case 36 -> 11;
         case 37 -> 16;
         case 38 -> 13;
         case 39 -> 10;
         case 40 -> 29;
         case 41 -> 48;
         case 42 -> 49;
         case 43 -> 15;
         case 44 -> 34;
         case 45 -> 22;
         case 46 -> 50;
         case 47 -> 27;
         case 48 -> 47;
         case 49 -> 8;
         case 50 -> 46;
         case 51 -> 33;
         case 52 -> 4;
         case 53 -> 20;
         case 54 -> 35;
         case 55 -> 56;
         case 56 -> 57;
         case 57 -> 0;
         case 58 -> 1;
         case 59 -> 41;
         case 60 -> 39;
         case 61 -> 5;
         case 62 -> 9;
         default -> 42;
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
      b[0] = "e\u0019H\u0019";
      b[1] = "d2ud";
      b[2] = "\u0016\u000be\u001f";
      b[3] = boolean.class;
      c[3] = "java/lang/Boolean";
      b[4] = "\u001c?x\f";
      b[5] = int.class;
      c[5] = "java/lang/Integer";
      b[6] = void.class;
      c[6] = "java/lang/Void";
      b[7] = "5,o\u0019(a>#~VIo5(z\f";
      b[8] = "\u0018Im\u001c\u001c4\u001bPu\u0001|*\"\bm\u001d\u001b'\u001d\\a\\\u0013I";
      b[9] = "0>\\<T\f3'D!45\n\u007f\\=S\u001f5+P|[q6'B1U\b3'Ov4";
      b[10] = "\u0011Gb\u00144[\f\u001adp-&\u000bIj\u0002;J\u0019\u001ehp<I\u0017Tq\u001c.\u001e\u0015&";
      b[11] = "m\u0002G \u0015\u007f;\n\u0004=g W\u0000\u001a9V;:C\u0004`\u001a@";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, T4.class.getClassLoader());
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
            var12 = b(541266413115318L, 0L);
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
            var23 = b(541266413115318L, 0L);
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
            var23 = b(541266413115318L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 's' && var8 != 212 && var8 != 'Q' && var8 != 'E') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 230) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'I') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 's') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 212) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'Q') {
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
         throw new RuntimeException("a/T4" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
