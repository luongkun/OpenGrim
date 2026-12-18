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

public class CN6 {
   private static final long a = odd.bd(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[7];
   private static final String[] c = new String[7];

   public void a(dD param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/CN6.a J
      // 003: ldc2_w 105197705519840
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -894597808674957338
      // 00b: lload 2
      // 00c: invokedynamic Ë (JJ)[La/AY; bsm=a/CN6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: invokestatic a/_P.w ()La/gt;
      // 014: ldc a/uj
      // 016: invokevirtual a/gt.m (Ljava/lang/Class;)La/xC;
      // 019: checkcast a/uj
      // 01c: astore 5
      // 01e: astore 4
      // 020: aload 5
      // 022: invokevirtual a/uj.L ()Z
      // 025: ifne 033
      // 028: return
      // 029: ldc2_w -894764901468163960
      // 02c: lload 2
      // 02d: invokedynamic Ë (Ljava/lang/Object;JJ)La/Pl; bsm=a/CN6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 032: athrow
      // 033: aload 1
      // 034: invokevirtual a/dD.wO ()Lnet/minecraft/client/player/AbstractClientPlayer;
      // 037: astore 6
      // 039: aload 6
      // 03b: aload 4
      // 03d: ifnull 060
      // 040: invokevirtual net/minecraft/client/player/AbstractClientPlayer.isInvisible ()Z
      // 043: ifeq 05e
      // 046: goto 053
      // 049: ldc2_w -894764901468163960
      // 04c: lload 2
      // 04d: invokedynamic Ë (Ljava/lang/Object;JJ)La/Pl; bsm=a/CN6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 052: athrow
      // 053: return
      // 054: ldc2_w -894764901468163960
      // 057: lload 2
      // 058: invokedynamic Ë (Ljava/lang/Object;JJ)La/Pl; bsm=a/CN6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05d: athrow
      // 05e: aload 6
      // 060: getstatic a/V3.p Lnet/minecraft/client/Minecraft;
      // 063: getfield net/minecraft/client/Minecraft.player Lnet/minecraft/client/player/LocalPlayer;
      // 066: if_acmpne 0b0
      // 069: aload 5
      // 06b: invokevirtual a/uj.C ()La/rR;
      // 06e: invokevirtual a/rR.P ()Z
      // 071: aload 4
      // 073: ifnull 0ac
      // 076: goto 083
      // 079: ldc2_w -894764901468163960
      // 07c: lload 2
      // 07d: invokedynamic Ë (Ljava/lang/Object;JJ)La/Pl; bsm=a/CN6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 082: athrow
      // 083: ifeq 0af
      // 086: goto 093
      // 089: ldc2_w -894764901468163960
      // 08c: lload 2
      // 08d: invokedynamic Ë (Ljava/lang/Object;JJ)La/Pl; bsm=a/CN6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 092: athrow
      // 093: getstatic a/V3.p Lnet/minecraft/client/Minecraft;
      // 096: getfield net/minecraft/client/Minecraft.options Lnet/minecraft/client/Options;
      // 099: invokevirtual net/minecraft/client/Options.getCameraType ()Lnet/minecraft/client/CameraType;
      // 09c: invokevirtual net/minecraft/client/CameraType.isFirstPerson ()Z
      // 09f: goto 0ac
      // 0a2: ldc2_w -894764901468163960
      // 0a5: lload 2
      // 0a6: invokedynamic Ë (Ljava/lang/Object;JJ)La/Pl; bsm=a/CN6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ab: athrow
      // 0ac: ifeq 0e9
      // 0af: return
      // 0b0: aload 5
      // 0b2: invokevirtual a/uj.o ()La/rR;
      // 0b5: invokevirtual a/rR.P ()Z
      // 0b8: aload 4
      // 0ba: ifnull 0e5
      // 0bd: ifeq 0e8
      // 0c0: goto 0cd
      // 0c3: ldc2_w -894764901468163960
      // 0c6: lload 2
      // 0c7: invokedynamic Ë (Ljava/lang/Object;JJ)La/Pl; bsm=a/CN6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cc: athrow
      // 0cd: invokestatic a/_P.l ()La/Gr;
      // 0d0: aload 6
      // 0d2: invokestatic a/su.K (Lnet/minecraft/world/entity/player/Player;)La/CEs;
      // 0d5: invokevirtual a/Gr.V (La/CEs;)Z
      // 0d8: goto 0e5
      // 0db: ldc2_w -894764901468163960
      // 0de: lload 2
      // 0df: invokedynamic Ë (Ljava/lang/Object;JJ)La/Pl; bsm=a/CN6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e4: athrow
      // 0e5: ifne 0e9
      // 0e8: return
      // 0e9: aload 1
      // 0ea: invokevirtual a/dD.YF ()Lcom/mojang/blaze3d/vertex/PoseStack;
      // 0ed: astore 7
      // 0ef: aload 7
      // 0f1: invokevirtual com/mojang/blaze3d/vertex/PoseStack.pushPose ()V
      // 0f4: aload 1
      // 0f5: invokevirtual a/dD.eP ()Lnet/minecraft/client/renderer/entity/state/AvatarRenderState;
      // 0f8: getfield net/minecraft/client/renderer/entity/state/AvatarRenderState.headEquipment Lnet/minecraft/world/item/ItemStack;
      // 0fb: invokevirtual net/minecraft/world/item/ItemStack.isEmpty ()Z
      // 0fe: ifeq 110
      // 101: ldc -0.43
      // 103: goto 112
      // 106: ldc2_w -894764901468163960
      // 109: lload 2
      // 10a: invokedynamic Ë (Ljava/lang/Object;JJ)La/Pl; bsm=a/CN6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10f: athrow
      // 110: ldc -0.5
      // 112: fstore 8
      // 114: aload 1
      // 115: invokevirtual a/dD.Iw ()Lnet/minecraft/client/model/player/PlayerModel;
      // 118: invokevirtual net/minecraft/client/model/player/PlayerModel.getHead ()Lnet/minecraft/client/model/geom/ModelPart;
      // 11b: aload 7
      // 11d: invokevirtual net/minecraft/client/model/geom/ModelPart.translateAndRotate (Lcom/mojang/blaze3d/vertex/PoseStack;)V
      // 120: aload 7
      // 122: fconst_0
      // 123: fload 8
      // 125: fconst_0
      // 126: invokevirtual com/mojang/blaze3d/vertex/PoseStack.translate (FFF)V
      // 129: aload 7
      // 12b: getstatic com/mojang/math/Axis.ZN Lcom/mojang/math/Axis;
      // 12e: ldc 180.0
      // 130: invokeinterface com/mojang/math/Axis.rotationDegrees (F)Lorg/joml/Quaternionf; 2
      // 135: invokevirtual com/mojang/blaze3d/vertex/PoseStack.mulPose (Lorg/joml/Quaternionfc;)V
      // 138: aload 7
      // 13a: getstatic com/mojang/math/Axis.YP Lcom/mojang/math/Axis;
      // 13d: ldc 90.0
      // 13f: invokeinterface com/mojang/math/Axis.rotationDegrees (F)Lorg/joml/Quaternionf; 2
      // 144: invokevirtual com/mojang/blaze3d/vertex/PoseStack.mulPose (Lorg/joml/Quaternionfc;)V
      // 147: new org/joml/Matrix4f
      // 14a: dup
      // 14b: aload 7
      // 14d: invokevirtual com/mojang/blaze3d/vertex/PoseStack.last ()Lcom/mojang/blaze3d/vertex/PoseStack$Pose;
      // 150: invokevirtual com/mojang/blaze3d/vertex/PoseStack$Pose.pose ()Lorg/joml/Matrix4f;
      // 153: invokespecial org/joml/Matrix4f.<init> (Lorg/joml/Matrix4fc;)V
      // 156: astore 9
      // 158: aload 5
      // 15a: new org/joml/Matrix4f
      // 15d: dup
      // 15e: invokestatic com/mojang/blaze3d/systems/RenderSystem.getModelViewMatrixCopy ()Lorg/joml/Matrix4f;
      // 161: invokespecial org/joml/Matrix4f.<init> (Lorg/joml/Matrix4fc;)V
      // 164: aload 9
      // 166: invokevirtual org/joml/Matrix4f.mul (Lorg/joml/Matrix4fc;)Lorg/joml/Matrix4f;
      // 169: invokestatic a/ZN.D (Lorg/joml/Matrix4fc;)La/LI;
      // 16c: aload 9
      // 16e: invokestatic a/ZN.D (Lorg/joml/Matrix4fc;)La/LI;
      // 171: aload 6
      // 173: invokevirtual net/minecraft/client/player/AbstractClientPlayer.getBbWidth ()F
      // 176: invokevirtual a/uj.M (La/LI;La/LI;F)V
      // 179: aload 7
      // 17b: invokevirtual com/mojang/blaze3d/vertex/PoseStack.popPose ()V
      // 17e: return
      // try (13 -> 17): 17 a/Pl
      // try (24 -> 29): 30 a/Pl
      // try (27 -> 35): 35 a/Pl
      // try (40 -> 48): 49 a/Pl
      // try (43 -> 54): 55 a/Pl
      // try (53 -> 63): 64 a/Pl
      // try (70 -> 76): 77 a/Pl
      // try (75 -> 85): 86 a/Pl
      // try (95 -> 104): 104 a/Pl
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
         case 0 -> 30;
         case 1 -> 49;
         case 2 -> 39;
         case 3 -> 9;
         case 4 -> 1;
         case 5 -> 21;
         case 6 -> 11;
         case 7 -> 55;
         case 8 -> 51;
         case 9 -> 24;
         case 10 -> 4;
         case 11 -> 28;
         case 12 -> 62;
         case 13 -> 53;
         case 14 -> 26;
         case 15 -> 0;
         case 16 -> 5;
         case 17 -> 33;
         case 18 -> 54;
         case 19 -> 20;
         case 20 -> 38;
         case 21 -> 29;
         case 22 -> 32;
         case 23 -> 34;
         case 24 -> 36;
         case 25 -> 35;
         case 26 -> 15;
         case 27 -> 37;
         case 28 -> 14;
         case 29 -> 31;
         case 30 -> 18;
         case 31 -> 43;
         case 32 -> 19;
         case 33 -> 50;
         case 34 -> 22;
         case 35 -> 12;
         case 36 -> 25;
         case 37 -> 59;
         case 38 -> 46;
         case 39 -> 56;
         case 40 -> 42;
         case 41 -> 45;
         case 42 -> 41;
         case 43 -> 52;
         case 44 -> 7;
         case 45 -> 23;
         case 46 -> 17;
         case 47 -> 2;
         case 48 -> 47;
         case 49 -> 57;
         case 50 -> 16;
         case 51 -> 63;
         case 52 -> 61;
         case 53 -> 44;
         case 54 -> 58;
         case 55 -> 10;
         case 56 -> 27;
         case 57 -> 3;
         case 58 -> 48;
         case 59 -> 40;
         case 60 -> 6;
         case 61 -> 13;
         case 62 -> 8;
         default -> 60;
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
      b[0] = "+CLMV";
      b[1] = "/\tn0";
      b[2] = "\u0004B%R";
      b[3] = ":u7+gHZ";
      b[4] = "V\r9\u0002gM]\u0002(M\u0006CV\t,\u0017";
      b[5] = "\u001d%[6S\t\r+\u000b]\u0003p\f$T>\t\u000e\u001b8\b]\u0012\u0001\u00156V#\u0005\u001dIU";
      b[6] = "<\u0003r<\u00039<I*;:\u0014\u0005B.>\u0000-9\u0003r<ET";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, CN6.class.getClassLoader());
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
            var12 = b(346004398240187L, 0L);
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
            var23 = b(346004398240187L, 0L);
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
            var23 = b(346004398240187L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'g' && var8 != 250 && var8 != 'W' && var8 != 233) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 's') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 203) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'g') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 250) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'W') {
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
         throw new RuntimeException("a/CN6" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
