package a;

import com.mojang.blaze3d.vertex.PoseStack;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;
import java.util.AbstractMap.SimpleImmutableEntry;
import net.minecraft.client.gui.Font.DisplayMode;
import net.minecraft.client.model.Model;
import net.minecraft.client.renderer.OrderedSubmitNodeCollector;
import net.minecraft.client.renderer.SubmitNodeCollector.CustomGeometryRenderer;
import net.minecraft.client.renderer.block.MovingBlockRenderState;
import net.minecraft.client.renderer.block.dispatch.BlockStateModelPart;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.entity.state.EntityRenderState.LeashState;
import net.minecraft.client.renderer.entity.state.EntityRenderState.ShadowPiece;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer.CrumblingOverlay;
import net.minecraft.client.renderer.gizmos.DrawableGizmoPrimitives.Group;
import net.minecraft.client.renderer.item.ItemStackRenderState.FoilType;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.state.level.QuadParticleRenderState;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.resources.model.geometry.BakedQuad;
import net.minecraft.network.chat.Component;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.joml.Quaternionf;

abstract class Mw implements OrderedSubmitNodeCollector {
   final boolean Q;
   private static final long a = odd.it(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[8];
   private static final String[] c = new String[8];

   Mw(boolean var1) {
      this.Q = var1;
   }

   abstract OrderedSubmitNodeCollector A(Object[] var1);

   public void submitShadow(PoseStack var1, float var2, List<ShadowPiece> var3) {
   }

   public void submitNameTag(PoseStack var1, Vec3 var2, int var3, Component var4, boolean var5, int var6, CameraRenderState var7) {
   }

   public void submitText(
      PoseStack var1, float var2, float var3, FormattedCharSequence var4, boolean var5, DisplayMode var6, int var7, int var8, int var9, int var10
   ) {
   }

   public void submitFlame(PoseStack var1, EntityRenderState var2, Quaternionf var3) {
   }

   public void submitLeash(PoseStack var1, LeashState var2) {
   }

   public <S> void submitModel(
      Model<? super S> var1, S var2, PoseStack var3, RenderType var4, int var5, int var6, int var7, TextureAtlasSprite var8, int var9, CrumblingOverlay var10
   ) {
      long var11 = a ^ 39643551336890L;
      long var13 = var11 ^ 30631528236135L;

      try {
         if (T(new Object[]{var13, var4})) {
            this.A(new Object[0]).submitModel(var1, var2, var3, var4, var5, var6, var7, var8, 0, var10);
         }
      } catch (Pl var15) {
         throw a<"N">(var15, 1558718923988878995L, var11);
      }
   }

   public void submitMovingBlock(PoseStack param1, MovingBlockRenderState param2, int param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Mw.a J
      // 03: ldc2_w 52670438836866
      // 06: lxor
      // 07: lstore 4
      // 09: ldc2_w -7594922916409872973
      // 0c: lload 4
      // 0e: invokedynamic N (JJ)I bsm=a/Mw.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: istore 6
      // 15: aload 0
      // 16: iload 6
      // 18: ifeq 45
      // 1b: getfield a/Mw.Q Z
      // 1e: ifeq 4d
      // 21: goto 2f
      // 24: ldc2_w -7594857382571752021
      // 27: lload 4
      // 29: invokedynamic N (Ljava/lang/Object;JJ)La/Pl; bsm=a/Mw.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e: athrow
      // 2f: aload 0
      // 30: bipush 0
      // 31: anewarray 4
      // 34: invokevirtual a/Mw.A ([Ljava/lang/Object;)Lnet/minecraft/client/renderer/OrderedSubmitNodeCollector;
      // 37: goto 45
      // 3a: ldc2_w -7594857382571752021
      // 3d: lload 4
      // 3f: invokedynamic N (Ljava/lang/Object;JJ)La/Pl; bsm=a/Mw.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44: athrow
      // 45: aload 1
      // 46: aload 2
      // 47: bipush 0
      // 48: invokeinterface net/minecraft/client/renderer/OrderedSubmitNodeCollector.submitMovingBlock (Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/block/MovingBlockRenderState;I)V 4
      // 4d: return
      // try (8 -> 13): 14 a/Pl
      // try (11 -> 22): 23 a/Pl
   }

   public void submitBreakingBlockModel(PoseStack var1, List<BlockStateModelPart> var2, int var3) {
   }

   public void submitBlockModel(PoseStack param1, RenderType param2, List<BlockStateModelPart> param3, int[] param4, int param5, int param6, int param7) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Mw.a J
      // 03: ldc2_w 65035644573851
      // 06: lxor
      // 07: lstore 8
      // 09: ldc2_w -8898884096647349891
      // 0c: lload 8
      // 0e: invokedynamic N (JJ)I bsm=a/Mw.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: istore 10
      // 15: aload 0
      // 16: iload 10
      // 18: ifne 45
      // 1b: getfield a/Mw.Q Z
      // 1e: ifeq 54
      // 21: goto 2f
      // 24: ldc2_w -8898917484938340430
      // 27: lload 8
      // 29: invokedynamic N (Ljava/lang/Object;JJ)La/Pl; bsm=a/Mw.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e: athrow
      // 2f: aload 0
      // 30: bipush 0
      // 31: anewarray 4
      // 34: invokevirtual a/Mw.A ([Ljava/lang/Object;)Lnet/minecraft/client/renderer/OrderedSubmitNodeCollector;
      // 37: goto 45
      // 3a: ldc2_w -8898917484938340430
      // 3d: lload 8
      // 3f: invokedynamic N (Ljava/lang/Object;JJ)La/Pl; bsm=a/Mw.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44: athrow
      // 45: aload 1
      // 46: aload 2
      // 47: aload 3
      // 48: aload 4
      // 4a: iload 5
      // 4c: iload 6
      // 4e: bipush 0
      // 4f: invokeinterface net/minecraft/client/renderer/OrderedSubmitNodeCollector.submitBlockModel (Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/rendertype/RenderType;Ljava/util/List;[IIII)V 8
      // 54: return
      // try (8 -> 13): 14 a/Pl
      // try (11 -> 22): 23 a/Pl
   }

   public void submitShapeOutline(PoseStack var1, VoxelShape var2, RenderType var3, int var4, float var5, boolean var6) {
   }

   public void submitItem(PoseStack var1, ItemDisplayContext var2, int var3, int var4, int var5, int[] var6, List<BakedQuad> var7, FoilType var8) {
      this.A(new Object[0]).submitItem(var1, var2, var3, var4, 0, var6, var7, FoilType.NONE);
   }

   public void submitCustomGeometry(PoseStack var1, RenderType var2, CustomGeometryRenderer var3) {
      long var4 = a ^ 17027149342832L;
      long var6 = var4 ^ 53505623041453L;

      try {
         if (T(new Object[]{var6, var2})) {
            this.A(new Object[0]).submitCustomGeometry(var1, var2, var3);
         }
      } catch (Pl var8) {
         throw a<"N">(var8, -5446112092560890023L, var4);
      }
   }

   public void submitQuadParticleGroup(QuadParticleRenderState var1) {
   }

   public void submitGizmoPrimitives(Group var1, CameraRenderState var2, boolean var3) {
   }

   private static boolean T(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 0
      // 01: dup
      // 02: bipush 1
      // 03: aaload
      // 04: checkcast net/minecraft/client/renderer/rendertype/RenderType
      // 07: astore 1
      // 08: dup
      // 09: bipush 0
      // 0a: aaload
      // 0b: checkcast java/lang/Long
      // 0e: invokevirtual java/lang/Long.longValue ()J
      // 11: lstore 2
      // 12: pop
      // 13: getstatic a/Mw.a J
      // 16: lload 2
      // 17: lxor
      // 18: lstore 2
      // 19: ldc2_w -8224457406999023583
      // 1c: lload 2
      // 1d: invokedynamic N (JJ)I bsm=a/Mw.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22: istore 4
      // 24: aload 1
      // 25: iload 4
      // 27: ifne 56
      // 2a: invokestatic net/minecraft/client/renderer/rendertype/RenderTypes.armorEntityGlint ()Lnet/minecraft/client/renderer/rendertype/RenderType;
      // 2d: if_acmpeq ea
      // 30: goto 3d
      // 33: ldc2_w -8224494113153294610
      // 36: lload 2
      // 37: invokedynamic N (Ljava/lang/Object;JJ)La/Pl; bsm=a/Mw.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c: athrow
      // 3d: aload 1
      // 3e: lload 2
      // 3f: lconst_0
      // 40: lcmp
      // 41: iflt 75
      // 44: iload 4
      // 46: ifne 75
      // 49: goto 56
      // 4c: ldc2_w -8224494113153294610
      // 4f: lload 2
      // 50: invokedynamic N (Ljava/lang/Object;JJ)La/Pl; bsm=a/Mw.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55: athrow
      // 56: invokestatic net/minecraft/client/renderer/rendertype/RenderTypes.entityGlint ()Lnet/minecraft/client/renderer/rendertype/RenderType;
      // 59: if_acmpeq ea
      // 5c: aload 1
      // 5d: lload 2
      // 5e: lconst_1
      // 5f: lcmp
      // 60: iflt 94
      // 63: iload 4
      // 65: ifne 94
      // 68: goto 75
      // 6b: ldc2_w -8224494113153294610
      // 6e: lload 2
      // 6f: invokedynamic N (Ljava/lang/Object;JJ)La/Pl; bsm=a/Mw.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 74: athrow
      // 75: invokestatic net/minecraft/client/renderer/rendertype/RenderTypes.glint ()Lnet/minecraft/client/renderer/rendertype/RenderType;
      // 78: if_acmpeq ea
      // 7b: aload 1
      // 7c: lconst_0
      // 7d: lload 2
      // 7e: lcmp
      // 7f: ifge a8
      // 82: iload 4
      // 84: ifne a8
      // 87: goto 94
      // 8a: ldc2_w -8224494113153294610
      // 8d: lload 2
      // 8e: invokedynamic N (Ljava/lang/Object;JJ)La/Pl; bsm=a/Mw.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 93: athrow
      // 94: invokestatic net/minecraft/client/renderer/rendertype/RenderTypes.glintTranslucent ()Lnet/minecraft/client/renderer/rendertype/RenderType;
      // 97: if_acmpeq ea
      // 9a: aload 1
      // 9b: goto a8
      // 9e: ldc2_w -8224494113153294610
      // a1: lload 2
      // a2: invokedynamic N (Ljava/lang/Object;JJ)La/Pl; bsm=a/Mw.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a7: athrow
      // a8: bipush 0
      // a9: lconst_1
      // aa: lload 2
      // ab: lcmp
      // ac: ifgt d6
      // af: iload 4
      // b1: ifne d6
      // b4: invokestatic net/minecraft/client/renderer/Sheets.armorTrimsSheet (Z)Lnet/minecraft/client/renderer/rendertype/RenderType;
      // b7: if_acmpeq ea
      // ba: goto c7
      // bd: ldc2_w -8224494113153294610
      // c0: lload 2
      // c1: invokedynamic N (Ljava/lang/Object;JJ)La/Pl; bsm=a/Mw.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c6: athrow
      // c7: aload 1
      // c8: bipush 1
      // c9: goto d6
      // cc: ldc2_w -8224494113153294610
      // cf: lload 2
      // d0: invokedynamic N (Ljava/lang/Object;JJ)La/Pl; bsm=a/Mw.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d5: athrow
      // d6: invokestatic net/minecraft/client/renderer/Sheets.armorTrimsSheet (Z)Lnet/minecraft/client/renderer/rendertype/RenderType;
      // d9: if_acmpeq ea
      // dc: bipush 1
      // dd: goto eb
      // e0: ldc2_w -8224494113153294610
      // e3: lload 2
      // e4: invokedynamic N (Ljava/lang/Object;JJ)La/Pl; bsm=a/Mw.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e9: athrow
      // ea: bipush 0
      // eb: ireturn
      // try (21 -> 26): 27 a/Pl
      // try (24 -> 38): 39 a/Pl
      // try (43 -> 52): 53 a/Pl
      // try (57 -> 66): 67 a/Pl
      // try (71 -> 74): 75 a/Pl
      // try (79 -> 88): 89 a/Pl
      // try (86 -> 95): 96 a/Pl
      // try (100 -> 104): 104 a/Pl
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
         case 0 -> 22;
         case 1 -> 10;
         case 2 -> 54;
         case 3 -> 6;
         case 4 -> 28;
         case 5 -> 62;
         case 6 -> 44;
         case 7 -> 31;
         case 8 -> 26;
         case 9 -> 32;
         case 10 -> 56;
         case 11 -> 35;
         case 12 -> 0;
         case 13 -> 57;
         case 14 -> 2;
         case 15 -> 52;
         case 16 -> 61;
         case 17 -> 43;
         case 18 -> 3;
         case 19 -> 15;
         case 20 -> 41;
         case 21 -> 30;
         case 22 -> 12;
         case 23 -> 17;
         case 24 -> 36;
         case 25 -> 4;
         case 26 -> 25;
         case 27 -> 53;
         case 28 -> 29;
         case 29 -> 16;
         case 30 -> 47;
         case 31 -> 39;
         case 32 -> 34;
         case 33 -> 14;
         case 34 -> 63;
         case 35 -> 33;
         case 36 -> 7;
         case 37 -> 49;
         case 38 -> 42;
         case 39 -> 11;
         case 40 -> 48;
         case 41 -> 27;
         case 42 -> 18;
         case 43 -> 1;
         case 44 -> 46;
         case 45 -> 45;
         case 46 -> 37;
         case 47 -> 40;
         case 48 -> 24;
         case 49 -> 13;
         case 50 -> 59;
         case 51 -> 23;
         case 52 -> 58;
         case 53 -> 8;
         case 54 -> 9;
         case 55 -> 20;
         case 56 -> 51;
         case 57 -> 50;
         case 58 -> 55;
         case 59 -> 5;
         case 60 -> 60;
         case 61 -> 19;
         case 62 -> 38;
         default -> 21;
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
      b[0] = "dza|";
      b[1] = "SE(@";
      b[2] = "N<*n";
      b[3] = int.class;
      c[3] = "java/lang/Integer";
      b[4] = "HZ\b.iTCU\u0019a\bZH^\u001d;";
      b[5] = "\u0016]IdFPFSGe{d/\b\u0014$CJ\u0016M\t~\t ";
      b[6] = "X\u0006^\u0015\u007fB\\\fEwy-\u0000\u0016^\u001d}\u001dV\u001cW\u000f\u0010\u0014S\rE\u001a BY\u0004Ww";
      b[7] = "gJ;\f|27D5\rA ^\u001ffLy(gZ{\u00163B";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, Mw.class.getClassLoader());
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
            var12 = b(293325169065710L, 0L);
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
            var23 = b(293325169065710L, 0L);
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
            var23 = b(293325169065710L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'v' && var8 != 192 && var8 != 229 && var8 != 235) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 186) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'N') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'v') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 192) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 229) {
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
         throw new RuntimeException("a/Mw" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
