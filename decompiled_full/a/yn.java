package a;

import com.mojang.blaze3d.systems.GpuSurface;
import com.mojang.blaze3d.textures.GpuTextureView;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.AbstractMap.SimpleImmutableEntry;
import org.lwjgl.glfw.GLFW;

public abstract class yn {
   private long J;
   private static AY[] X;
   private static final long a = odd.ov(MethodHandles.lookup().lookupClass());
   private static final Object[] i = new Object[13];
   private static final String[] j = new String[13];

   public abstract int z();

   public abstract boolean i();

   public abstract long R(long var1);

   public long Z(int var1, int var2, CharSequence var3, long var4) {
      return GLFW.glfwCreateWindow(var1, var2, var3, 0L, var4);
   }

   public abstract void d();

   public abstract boolean A();

   public void n() {
   }

   public boolean J(GpuTextureView var1) {
      return true;
   }

   public abstract boolean n(GpuSurface var1, GpuTextureView var2);

   public abstract void C();

   public boolean w(long var1) {
      this.J = var1;
      return true;
   }

   public long Y() {
      return this.J;
   }

   public int[] y() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/yn.a J
      // 03: ldc2_w 129688098291764
      // 06: lxor
      // 07: lstore 1
      // 08: bipush 1
      // 09: newarray 10
      // 0b: astore 4
      // 0d: ldc2_w 8936373588988700584
      // 10: lload 1
      // 11: invokedynamic D (JJ)[La/AY; bsm=a/yn.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16: bipush 1
      // 17: newarray 10
      // 19: astore 5
      // 1b: astore 3
      // 1c: aload 0
      // 1d: getfield a/yn.J J
      // 20: aload 4
      // 22: aload 5
      // 24: invokestatic org/lwjgl/glfw/GLFW.glfwGetFramebufferSize (J[I[I)V
      // 27: bipush 2
      // 28: newarray 10
      // 2a: dup
      // 2b: bipush 0
      // 2c: aload 4
      // 2e: bipush 0
      // 2f: iaload
      // 30: iastore
      // 31: dup
      // 32: bipush 1
      // 33: aload 5
      // 35: bipush 0
      // 36: iaload
      // 37: iastore
      // 38: aload 3
      // 39: ifnull 6d
      // 3c: ldc2_w 8936678392495206335
      // 3f: lload 1
      // 40: invokedynamic D (JJ)Z bsm=a/yn.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45: ifeq 63
      // 48: goto 55
      // 4b: ldc2_w 8936726038180193073
      // 4e: lload 1
      // 4f: invokedynamic D (Ljava/lang/Object;JJ)La/Pl; bsm=a/yn.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54: athrow
      // 55: bipush 0
      // 56: goto 64
      // 59: ldc2_w 8936726038180193073
      // 5c: lload 1
      // 5d: invokedynamic D (Ljava/lang/Object;JJ)La/Pl; bsm=a/yn.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 62: athrow
      // 63: bipush 1
      // 64: ldc2_w 8936587411005903606
      // 67: lload 1
      // 68: invokedynamic D (ZJJ)V bsm=a/yn.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6d: areturn
      // try (14 -> 39): 40 a/Pl
      // try (35 -> 46): 46 a/Pl
   }

   public static void f(AY[] var0) {
      X = var0;
   }

   public static AY[] k() {
      return X;
   }

   static {
      long var0 = a ^ 60727471071273L;
      a();
      if (c<"D">(-2586998411139348555L, var0) != null) {
         c<"D">(new AY[3], -2587145537724939168L, var0);
      }
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (j[var4] != null) {
         return var4;
      }

      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 53;
         case 1 -> 58;
         case 2 -> 42;
         case 3 -> 45;
         case 4 -> 36;
         case 5 -> 28;
         case 6 -> 44;
         case 7 -> 12;
         case 8 -> 19;
         case 9 -> 56;
         case 10 -> 21;
         case 11 -> 18;
         case 12 -> 31;
         case 13 -> 10;
         case 14 -> 52;
         case 15 -> 60;
         case 16 -> 62;
         case 17 -> 6;
         case 18 -> 40;
         case 19 -> 61;
         case 20 -> 15;
         case 21 -> 46;
         case 22 -> 22;
         case 23 -> 23;
         case 24 -> 2;
         case 25 -> 8;
         case 26 -> 29;
         case 27 -> 24;
         case 28 -> 20;
         case 29 -> 27;
         case 30 -> 39;
         case 31 -> 57;
         case 32 -> 38;
         case 33 -> 4;
         case 34 -> 33;
         case 35 -> 3;
         case 36 -> 1;
         case 37 -> 48;
         case 38 -> 50;
         case 39 -> 63;
         case 40 -> 7;
         case 41 -> 32;
         case 42 -> 25;
         case 43 -> 13;
         case 44 -> 14;
         case 45 -> 30;
         case 46 -> 54;
         case 47 -> 49;
         case 48 -> 55;
         case 49 -> 5;
         case 50 -> 9;
         case 51 -> 37;
         case 52 -> 59;
         case 53 -> 16;
         case 54 -> 0;
         case 55 -> 47;
         case 56 -> 43;
         case 57 -> 41;
         case 58 -> 34;
         case 59 -> 35;
         case 60 -> 11;
         case 61 -> 17;
         case 62 -> 26;
         default -> 51;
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

      j[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      i[0] = "\u0015Evr";
      i[1] = boolean.class;
      j[1] = "java/lang/Boolean";
      i[2] = void.class;
      j[2] = "java/lang/Void";
      i[3] = "\u001f\u0012]\u000e";
      i[4] = "|}@z";
      i[5] = "\u0016UoT\u0005Bv";
      i[6] = "-92R*zM";
      i[7] = "=P`\u0013%\b6_q\\D\u0006=Tu\u0006";
      i[8] = "3do\u0012\fjfg?q;\u0003$:h\u0010\u0003e;{fq";
      i[9] = "\u001cJ\u000b\u00001:II[c7S\u000b\u0014\f\u0002>5\u0014U\u0002cv(\u001a\u0018\u0004\u0004r>\u001bFk";
      i[10] = "X>g\u0015`\"Yf|\r\u0018<b9k\u001cg2[z7K{R[~jFw5_hk\u0018\u0018";
      i[11] = "dQ]@NNe\tFX6W^QPF\u000bSg\u0010T\u001a\\>e\u0007Y\u001f[\u0007$\u0003\u0005H6";
      i[12] = "*5\n\u0005{{+m\u0011\u001d\u0003h\u00102\u0006\f|k)qZ[`\u000b";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = i[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(j[var4], false, yn.class.getClassLoader());
            i[var4] = var5;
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
      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = j[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            i[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  i[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(518128022883828L, 0L);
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
      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = j[var4];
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
            i[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(518128022883828L, 0L);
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
                  i[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(518128022883828L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 243 && var8 != 'X' && var8 != 'U' && var8 != 229) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)i[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'R') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'D') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)i[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 243) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'X') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'U') {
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

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/yn" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
