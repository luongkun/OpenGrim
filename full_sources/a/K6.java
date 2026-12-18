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
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.client.Camera;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.jspecify.annotations.Nullable;

class K6 implements nf {
   private final Matrix4f K = new Matrix4f();
   private static final long a = odd.gp(MethodHandles.lookup().lookupClass());
   private static final long b;
   private static final Object[] c = new Object[7];
   private static final String[] d = new String[7];

   @Override
   public void e(Runnable var1) {
      C.P(var1);
   }

   @Override
   public LI I() {
      return ZN.D(C02.M());
   }

   @Override
   public boolean s(float[] param1, double[] param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/K6.a J
      // 03: ldc2_w 61747010267236
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w 1123917675743252866
      // 0b: lload 3
      // 0c: invokedynamic Þ (JJ)I bsm=a/K6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 5
      // 13: aload 1
      // 14: arraylength
      // 15: iload 5
      // 17: ifeq 3d
      // 1a: getstatic a/K6.b J
      // 1d: l2i
      // 1e: if_icmpne 41
      // 21: goto 2e
      // 24: ldc2_w 1123674672124606073
      // 27: lload 3
      // 28: invokedynamic Þ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/K6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d: athrow
      // 2e: aload 2
      // 2f: arraylength
      // 30: goto 3d
      // 33: ldc2_w 1123674672124606073
      // 36: lload 3
      // 37: invokedynamic Þ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/K6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c: athrow
      // 3d: bipush 3
      // 3e: if_icmpeq 5a
      // 41: new java/lang/IllegalArgumentException
      // 44: dup
      // 45: aload 1
      // 46: arraylength
      // 47: aload 2
      // 48: arraylength
      // 49: pop
      // 4a: pop
      // 4b: aconst_null
      // 4c: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 4f: athrow
      // 50: ldc2_w 1123674672124606073
      // 53: lload 3
      // 54: invokedynamic Þ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/K6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 59: athrow
      // 5a: aload 0
      // 5b: getfield a/K6.K Lorg/joml/Matrix4f;
      // 5e: invokestatic a/C02.J (Lorg/joml/Matrix4f;)Lorg/joml/Matrix4f;
      // 61: aload 1
      // 62: invokevirtual org/joml/Matrix4f.get ([F)[F
      // 65: pop
      // 66: getstatic a/V3.p Lnet/minecraft/client/Minecraft;
      // 69: getfield net/minecraft/client/Minecraft.gameRenderer Lnet/minecraft/client/renderer/GameRenderer;
      // 6c: invokevirtual net/minecraft/client/renderer/GameRenderer.mainCamera ()Lnet/minecraft/client/Camera;
      // 6f: invokevirtual net/minecraft/client/Camera.position ()Lnet/minecraft/world/phys/Vec3;
      // 72: astore 6
      // 74: aload 2
      // 75: bipush 0
      // 76: aload 6
      // 78: getfield net/minecraft/world/phys/Vec3.x D
      // 7b: dastore
      // 7c: aload 2
      // 7d: bipush 1
      // 7e: aload 6
      // 80: getfield net/minecraft/world/phys/Vec3.y D
      // 83: dastore
      // 84: aload 2
      // 85: bipush 2
      // 86: aload 6
      // 88: getfield net/minecraft/world/phys/Vec3.z D
      // 8b: dastore
      // 8c: invokestatic com/mojang/blaze3d/systems/RenderSystem.getDevice ()Lcom/mojang/blaze3d/systems/GpuDevice;
      // 8f: invokevirtual com/mojang/blaze3d/systems/GpuDevice.getDeviceInfo ()Lcom/mojang/blaze3d/systems/DeviceInfo;
      // 92: invokevirtual com/mojang/blaze3d/systems/DeviceInfo.isZZeroToOne ()Z
      // 95: ireturn
      // try (8 -> 15): 16 java/lang/IllegalArgumentException
      // try (12 -> 22): 23 java/lang/IllegalArgumentException
      // try (27 -> 40): 40 java/lang/IllegalArgumentException
   }

   @Override
   public g8 v() {
      return ZN.x(C02.h().last().pose());
   }

   @Override
   public g8 L() {
      return ZN.x(C02.F());
   }

   @Override
   public eo D(float var1) {
      return new CJg(C02.h().last().pose(), V3.p.gameRenderer.mainCamera(), var1);
   }

   @Override
   public s1 k() {
      Quaternionf var1 = V3.p.gameRenderer.mainCamera().rotation();
      return new s1(var1.x(), var1.y(), var1.z(), var1.w());
   }

   @Override
   public s1 S() {
      Camera var1 = V3.p.gameRenderer.mainCamera();
      Object[] var10003 = new Object[]{null, (double)var1.yRot()};
      var10003[0] = (double)var1.xRot();
      return c(var10003);
   }

   @Override
   public wl O() {
      long var1 = a ^ 24144483519013L;
      long var3 = var1 ^ 81925527908773L;
      return KP.k(new Object[]{var3});
   }

   @Override
   public @Nullable eX f(mz param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/K6.a J
      // 03: ldc2_w 52308227080729
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -6492534172322481153
      // 0b: lload 2
      // 0c: invokedynamic Þ (JJ)I bsm=a/K6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 1
      // 12: invokestatic a/pi.m (La/mz;)Lnet/minecraft/world/phys/Vec3;
      // 15: invokestatic a/C02.P (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec2;
      // 18: astore 5
      // 1a: istore 4
      // 1c: aload 5
      // 1e: iload 4
      // 20: ifeq 43
      // 23: ifnonnull 41
      // 26: goto 33
      // 29: ldc2_w -6492766162563064828
      // 2c: lload 2
      // 2d: invokedynamic Þ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/K6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32: athrow
      // 33: aconst_null
      // 34: goto 46
      // 37: ldc2_w -6492766162563064828
      // 3a: lload 2
      // 3b: invokedynamic Þ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/K6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40: athrow
      // 41: aload 5
      // 43: invokestatic a/pi.h (Lnet/minecraft/world/phys/Vec2;)La/eX;
      // 46: areturn
      // try (12 -> 16): 17 java/lang/IllegalArgumentException
      // try (15 -> 23): 23 java/lang/IllegalArgumentException
   }

   @Override
   public mz E() {
      return pi.x(V3.p.gameRenderer.mainCamera().position());
   }

   @Override
   public float X() {
      return V3.p.gameRenderer.mainCamera().getFov();
   }

   @Override
   public void p(boolean var1) {
      V3.p.smartCull = var1;
   }

   static s1 c(Object[] var0) {
      double var3 = (Double)var0[1];
      return s1.V(cI.p, Math.toRadians(-var3)).I(s1.V(cI.S, Math.toRadians((Double)var0[0])));
   }

   @Override
   public void b() {
      V3.p.levelExtractor.allChanged();
   }

   static {
      a();
      long var0 = a ^ 96673134980541L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var4 = 5912044856097396672L;
      byte[] var6 = var2.doFinal(
         new byte[]{
            (byte)(var4 >>> 56),
            (byte)(var4 >>> 48),
            (byte)(var4 >>> 40),
            (byte)(var4 >>> 32),
            (byte)(var4 >>> 24),
            (byte)(var4 >>> 16),
            (byte)(var4 >>> 8),
            (byte)var4
         }
      );
      long var7 = (var6[0] & 255L) << 56
         | (var6[1] & 255L) << 48
         | (var6[2] & 255L) << 40
         | (var6[3] & 255L) << 32
         | (var6[4] & 255L) << 24
         | (var6[5] & 255L) << 16
         | (var6[6] & 255L) << 8
         | var6[7] & 255L;
      byte var10001 = -1;
      b = var7;
   }

   private static IllegalArgumentException a(IllegalArgumentException var0) {
      return var0;
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (d[var4] != null) {
         return var4;
      }

      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 16;
         case 1 -> 46;
         case 2 -> 52;
         case 3 -> 23;
         case 4 -> 34;
         case 5 -> 15;
         case 6 -> 5;
         case 7 -> 50;
         case 8 -> 0;
         case 9 -> 45;
         case 10 -> 2;
         case 11 -> 21;
         case 12 -> 29;
         case 13 -> 63;
         case 14 -> 38;
         case 15 -> 48;
         case 16 -> 59;
         case 17 -> 22;
         case 18 -> 44;
         case 19 -> 53;
         case 20 -> 1;
         case 21 -> 3;
         case 22 -> 27;
         case 23 -> 7;
         case 24 -> 33;
         case 25 -> 37;
         case 26 -> 17;
         case 27 -> 60;
         case 28 -> 25;
         case 29 -> 31;
         case 30 -> 11;
         case 31 -> 61;
         case 32 -> 36;
         case 33 -> 8;
         case 34 -> 56;
         case 35 -> 57;
         case 36 -> 12;
         case 37 -> 18;
         case 38 -> 35;
         case 39 -> 4;
         case 40 -> 20;
         case 41 -> 39;
         case 42 -> 43;
         case 43 -> 55;
         case 44 -> 24;
         case 45 -> 41;
         case 46 -> 32;
         case 47 -> 42;
         case 48 -> 6;
         case 49 -> 40;
         case 50 -> 9;
         case 51 -> 14;
         case 52 -> 49;
         case 53 -> 19;
         case 54 -> 58;
         case 55 -> 62;
         case 56 -> 54;
         case 57 -> 30;
         case 58 -> 28;
         case 59 -> 51;
         case 60 -> 13;
         case 61 -> 47;
         case 62 -> 26;
         default -> 10;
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

      d[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      c[0] = "Z\u0013\fB";
      c[1] = ")Tnyoc\"[\u007f6\bc/P\u007fy-N1Rmu$a7p`{$\u007f7\\wv";
      c[2] = "b'H\u001a";
      c[3] = int.class;
      d[3] = "java/lang/Integer";
      c[4] = ",b~+\u00125'mods;,fk>";
      c[5] = "k48\u0006&^i6y?37=ea\u00049\rke8\\Z\u000e>9<\\`X>`d?";
      c[6] = "eh\u000b`4\u0003;\u007f\u000ft\u000b3\\,\u0015lv\u00063vOr6j";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = c[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(d[var4], false, K6.class.getClassLoader());
            c[var4] = var5;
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
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = d[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            c[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  c[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(337661818170614L, 0L);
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
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = d[var4];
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
            c[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(337661818170614L, 0L);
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
                  c[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(337661818170614L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'u' && var8 != 'U' && var8 != 227 && var8 != 248) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)c[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 229) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 222) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)c[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'u') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'U') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 227) {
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
         throw new RuntimeException("a/K6" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
