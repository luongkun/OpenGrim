package a;

import com.mojang.blaze3d.PrimitiveTopology;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.MeshData;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.function.Consumer;
import org.joml.Matrix3x2f;

record e4(RenderPipeline wi, dv uS, float lq, float ld, float lZ, float lh, int Gd, Consumer<RE> uh) {
   private static final long a = odd.tm(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[17];
   private static final String[] c = new String[17];

   void m(Matrix3x2f var1) {
      long var2 = a ^ 140406898024922L;
      ir var4 = a<"l">(DefaultVertexFormat.POSITION_COLOR.getVertexSize() * 4, -4344460085815457742L, var2);

      try {
         BufferBuilder var5 = new BufferBuilder(a<"V">(var4, -4344520441721342062L, var2), PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION_COLOR);
         var5.addVertexWith2DPose(var1, this.lq, this.ld).setColor(this.Gd);
         var5.addVertexWith2DPose(var1, this.lq, this.ld + this.lh).setColor(this.Gd);
         var5.addVertexWith2DPose(var1, this.lq + this.lZ, this.ld + this.lh).setColor(this.Gd);
         var5.addVertexWith2DPose(var1, this.lq + this.lZ, this.ld).setColor(this.Gd);
         MeshData var6 = var5.buildOrThrow();

         try {
            a<"l">(this.wi, var6, this::lambda$execute$0, -4344344786865865238L, var2);
         } catch (Throwable var11) {
            if (var6 != null) {
               try {
                  var6.close();
               } catch (Throwable var10) {
                  var11.addSuppressed(var10);
               }
            }

            throw var11;
         }

         if (var6 != null) {
            var6.close();
         }
      } catch (Throwable var12) {
         if (var4 != null) {
            try {
               a<"V">(var4, -4344420086701096322L, var2);
            } catch (Throwable var9) {
               var12.addSuppressed(var9);
            }
         }

         throw var12;
      }

      if (var4 != null) {
         a<"V">(var4, -4344420086701096322L, var2);
      }
   }

   private void lambda$execute$0(RenderPass var1) {
      long var2 = a ^ 25754721818925L;
      a<"V">(this.uS, var1, this.uh, -4952547167442780675L, var2);
   }

   static {
      a();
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
         case 0 -> 37;
         case 1 -> 3;
         case 2 -> 63;
         case 3 -> 35;
         case 4 -> 39;
         case 5 -> 48;
         case 6 -> 24;
         case 7 -> 59;
         case 8 -> 51;
         case 9 -> 36;
         case 10 -> 33;
         case 11 -> 61;
         case 12 -> 29;
         case 13 -> 26;
         case 14 -> 58;
         case 15 -> 22;
         case 16 -> 42;
         case 17 -> 17;
         case 18 -> 43;
         case 19 -> 32;
         case 20 -> 20;
         case 21 -> 4;
         case 22 -> 23;
         case 23 -> 47;
         case 24 -> 7;
         case 25 -> 19;
         case 26 -> 11;
         case 27 -> 21;
         case 28 -> 0;
         case 29 -> 14;
         case 30 -> 46;
         case 31 -> 6;
         case 32 -> 56;
         case 33 -> 30;
         case 34 -> 38;
         case 35 -> 2;
         case 36 -> 44;
         case 37 -> 49;
         case 38 -> 60;
         case 39 -> 15;
         case 40 -> 31;
         case 41 -> 54;
         case 42 -> 25;
         case 43 -> 34;
         case 44 -> 57;
         case 45 -> 16;
         case 46 -> 28;
         case 47 -> 55;
         case 48 -> 13;
         case 49 -> 40;
         case 50 -> 1;
         case 51 -> 53;
         case 52 -> 10;
         case 53 -> 41;
         case 54 -> 8;
         case 55 -> 62;
         case 56 -> 50;
         case 57 -> 45;
         case 58 -> 12;
         case 59 -> 9;
         case 60 -> 5;
         case 61 -> 18;
         case 62 -> 27;
         default -> 52;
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
      b[0] = "'\u0004\u0010N";
      b[1] = "\f\rL\u00120\u0014\u0005\u0003O[s\u0019\u0003\u0003[Yn\u001fA\u0011XO)\u001e\u0002\u0011\u000fn8\u0015\u000b\u0007Sl<\b\u001c";
      b[2] = "\n/\r\t\u0005<\u0014'\u0017FM<\u000e-\u000f\u0001D'N\r\u0014\u0006X<\r+\t";
      b[3] = void.class;
      c[3] = "java/lang/Void";
      b[4] = "\n2ns";
      b[5] = int.class;
      c[5] = "java/lang/Integer";
      b[6] = "[\u00182;";
      b[7] = "d\u0013K;Gem\u001dHr\u0004hk\u001d\\p\u0019n)\nCg^o\u007fRdl^oE\t@sOxE\tOyNou";
      b[8] = "Q9m";
      b[9] = "X`:@\u000f3Qn9\tL>Wn-\u000bQ8\u0015\u007f>\u001e\u00070Ra2@09Uk2\u001c25Kj;\u0007\f9";
      b[10] = ".\u0019B\u001dk3'\u0017AT(>!\u0017UV58c\u0000JAr95XbVu4\t\u0017[R";
      b[11] = "\b8 \u0013S\f\u000371\\2\u0002\b<5\u0006";
      b[12] = "\u0001]5T\u0007i\nKiRl\u0013:\bl\u000f\u00112JXd^\rY\u0006^qG\u000f?\u0005\t0\u0005l";
      b[13] = "\u0003r/b6w\u0000%n Us?#*c3pQ$4g,\u0011";
      b[14] = "\u0001#t~\"UCc~q^p<lofcEY,*a#>\u00031nn#E\u0000ckc^\u0007C-}g:SL2}\u0001d\u000f\u0006?`\u007f Q[c\u0010";
      b[15] = "uSD?0Nv\u0004\u0005}SC-YE*S\u0012x\u0004S7-V&Y\u000fG";
      b[16] = " N.E$\n,[2/\u0015wp\u0000q\u00159\u00181\u000f&VXN6A%I<\u001a9^%/bFsS8Q&\u0018.\u000fH";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, e4.class.getClassLoader());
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
            var12 = b(795386002211818L, 0L);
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
            var23 = b(795386002211818L, 0L);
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
            var23 = b(795386002211818L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'C' && var8 != 'G' && var8 != 235 && var8 != 249) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'V') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'l') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'C') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'G') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 235) {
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
         throw new RuntimeException("a/e4" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
