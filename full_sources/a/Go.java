package a;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.WeakHashMap;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.Identifier;
import org.joml.Matrix4f;
import org.joml.Vector4f;

public class Go {
   private static final float e = 0.625F;
   private static final float w = 0.3125F;
   private static final float z = 1.0F;
   private static final float O = 0.0625F;
   private static final float k = 0.0625F;
   private static final float D = 0.03F;
   private final Map<AbstractClientPlayer, bQ> r = new WeakHashMap<>();
   private final WS[] A = new WS[]{new WS(), new WS(), new WS(), new WS()};
   private final vE[] l = new vE[]{new vE(0.0F, 0.0F, 0.0F), new vE(0.0F, 0.0F, 0.0F), new vE(0.0F, 0.0F, 0.0F)};
   private final Vector4f J = new Vector4f();
   private static final long a = odd.td(MethodHandles.lookup().lookupClass());
   private static final long[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final long[] f;
   private static final ConcurrentMap g;
   private static final Map h;
   private static final Object[] i = new Object[8];
   private static final String[] j = new String[8];

   public boolean o(
      PoseStack param1, SubmitNodeCollector param2, int param3, AvatarRenderState param4, AbstractClientPlayer param5, PlayerModel param6, Identifier param7
   ) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/Go.a J
      // 003: ldc2_w 17901134003641
      // 006: lxor
      // 007: lstore 8
      // 009: lload 8
      // 00b: dup2
      // 00c: ldc2_w 112483077441583
      // 00f: lxor
      // 010: dup2
      // 011: bipush 16
      // 013: lushr
      // 014: lstore 10
      // 016: dup2
      // 017: bipush 48
      // 019: lshl
      // 01a: bipush 48
      // 01c: lushr
      // 01d: l2i
      // 01e: istore 12
      // 020: pop2
      // 021: dup2
      // 022: ldc2_w 20779773339999
      // 025: lxor
      // 026: lstore 13
      // 028: pop2
      // 029: ldc2_w 1605766024312758234
      // 02c: lload 8
      // 02e: invokedynamic Ü (JJ)I bsm=a/Go.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 033: istore 15
      // 035: aload 1
      // 036: ifnull 097
      // 039: aload 2
      // 03a: ifnull 097
      // 03d: goto 04b
      // 040: ldc2_w 1605706030672461795
      // 043: lload 8
      // 045: invokedynamic Ü (Ljava/lang/Object;JJ)La/Pl; bsm=a/Go.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04a: athrow
      // 04b: aload 4
      // 04d: ifnull 097
      // 050: goto 05e
      // 053: ldc2_w 1605706030672461795
      // 056: lload 8
      // 058: invokedynamic Ü (Ljava/lang/Object;JJ)La/Pl; bsm=a/Go.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05d: athrow
      // 05e: aload 5
      // 060: ifnull 097
      // 063: goto 071
      // 066: ldc2_w 1605706030672461795
      // 069: lload 8
      // 06b: invokedynamic Ü (Ljava/lang/Object;JJ)La/Pl; bsm=a/Go.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 070: athrow
      // 071: aload 6
      // 073: ifnull 097
      // 076: goto 084
      // 079: ldc2_w 1605706030672461795
      // 07c: lload 8
      // 07e: invokedynamic Ü (Ljava/lang/Object;JJ)La/Pl; bsm=a/Go.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 083: athrow
      // 084: aload 7
      // 086: ifnonnull 0a4
      // 089: goto 097
      // 08c: ldc2_w 1605706030672461795
      // 08f: lload 8
      // 091: invokedynamic Ü (Ljava/lang/Object;JJ)La/Pl; bsm=a/Go.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 096: athrow
      // 097: bipush 0
      // 098: ireturn
      // 099: ldc2_w 1605706030672461795
      // 09c: lload 8
      // 09e: invokedynamic Ü (Ljava/lang/Object;JJ)La/Pl; bsm=a/Go.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a3: athrow
      // 0a4: invokestatic net/minecraft/client/Minecraft.getInstance ()Lnet/minecraft/client/Minecraft;
      // 0a7: invokevirtual net/minecraft/client/Minecraft.getDeltaTracker ()Lnet/minecraft/client/DeltaTracker;
      // 0aa: bipush 0
      // 0ab: invokeinterface net/minecraft/client/DeltaTracker.getGameTimeDeltaPartialTick (Z)F 2
      // 0b0: fstore 16
      // 0b2: iload 15
      // 0b4: aload 0
      // 0b5: getfield a/Go.r Ljava/util/Map;
      // 0b8: aload 5
      // 0ba: invokedynamic apply ()Ljava/util/function/Function; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, a/Go.lambda$render$0 (Lnet/minecraft/client/player/AbstractClientPlayer;)La/bQ;, (Lnet/minecraft/client/player/AbstractClientPlayer;)La/bQ; ]
      // 0bf: invokeinterface java/util/Map.computeIfAbsent (Ljava/lang/Object;Ljava/util/function/Function;)Ljava/lang/Object; 3
      // 0c4: checkcast a/bQ
      // 0c7: aload 5
      // 0c9: invokestatic a/su.K (Lnet/minecraft/world/entity/player/Player;)La/CEs;
      // 0cc: fload 16
      // 0ce: lload 13
      // 0d0: bipush 3
      // 0d1: anewarray 4
      // 0d4: dup_x2
      // 0d5: dup_x2
      // 0d6: pop
      // 0d7: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0da: bipush 2
      // 0db: swap
      // 0dc: aastore
      // 0dd: dup_x1
      // 0de: swap
      // 0df: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0e2: bipush 1
      // 0e3: swap
      // 0e4: aastore
      // 0e5: dup_x1
      // 0e6: swap
      // 0e7: bipush 0
      // 0e8: swap
      // 0e9: aastore
      // 0ea: invokevirtual a/bQ.W ([Ljava/lang/Object;)La/B_;
      // 0ed: astore 17
      // 0ef: ifne 153
      // 0f2: aload 17
      // 0f4: bipush 0
      // 0f5: anewarray 4
      // 0f8: invokevirtual a/B_.o ([Ljava/lang/Object;)Z
      // 0fb: ifne 119
      // 0fe: goto 10c
      // 101: ldc2_w 1605706030672461795
      // 104: lload 8
      // 106: invokedynamic Ü (Ljava/lang/Object;JJ)La/Pl; bsm=a/Go.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10b: athrow
      // 10c: bipush 0
      // 10d: ireturn
      // 10e: ldc2_w 1605706030672461795
      // 111: lload 8
      // 113: invokedynamic Ü (Ljava/lang/Object;JJ)La/Pl; bsm=a/Go.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 118: athrow
      // 119: aload 1
      // 11a: invokevirtual com/mojang/blaze3d/vertex/PoseStack.pushPose ()V
      // 11d: aload 6
      // 11f: invokevirtual net/minecraft/client/model/player/PlayerModel.root ()Lnet/minecraft/client/model/geom/ModelPart;
      // 122: aload 1
      // 123: invokevirtual net/minecraft/client/model/geom/ModelPart.translateAndRotate (Lcom/mojang/blaze3d/vertex/PoseStack;)V
      // 126: aload 6
      // 128: getfield net/minecraft/client/model/player/PlayerModel.body Lnet/minecraft/client/model/geom/ModelPart;
      // 12b: aload 1
      // 12c: invokevirtual net/minecraft/client/model/geom/ModelPart.translateAndRotate (Lcom/mojang/blaze3d/vertex/PoseStack;)V
      // 12f: aload 2
      // 130: aload 1
      // 131: aload 7
      // 133: invokestatic net/minecraft/client/renderer/rendertype/RenderTypes.entitySolid (Lnet/minecraft/resources/Identifier;)Lnet/minecraft/client/renderer/rendertype/RenderType;
      // 136: aload 0
      // 137: lload 10
      // 139: iload 12
      // 13b: i2s
      // 13c: aload 4
      // 13e: aload 5
      // 140: aload 17
      // 142: iload 3
      // 143: fload 16
      // 145: invokedynamic render (La/Go;JSLnet/minecraft/client/renderer/entity/state/AvatarRenderState;Lnet/minecraft/client/player/AbstractClientPlayer;La/B_;IF)Lnet/minecraft/client/renderer/SubmitNodeCollector$CustomGeometryRenderer; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Lcom/mojang/blaze3d/vertex/PoseStack$Pose;Lcom/mojang/blaze3d/vertex/VertexConsumer;)V, a/Go.lambda$render$1 (JSLnet/minecraft/client/renderer/entity/state/AvatarRenderState;Lnet/minecraft/client/player/AbstractClientPlayer;La/B_;IFLcom/mojang/blaze3d/vertex/PoseStack$Pose;Lcom/mojang/blaze3d/vertex/VertexConsumer;)V, (Lcom/mojang/blaze3d/vertex/PoseStack$Pose;Lcom/mojang/blaze3d/vertex/VertexConsumer;)V ]
      // 14a: invokeinterface net/minecraft/client/renderer/SubmitNodeCollector.submitCustomGeometry (Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/rendertype/RenderType;Lnet/minecraft/client/renderer/SubmitNodeCollector$CustomGeometryRenderer;)V 4
      // 14f: aload 1
      // 150: invokevirtual com/mojang/blaze3d/vertex/PoseStack.popPose ()V
      // 153: bipush 1
      // 154: ireturn
      // try (29 -> 33): 34 a/Pl
      // try (31 -> 40): 41 a/Pl
      // try (38 -> 47): 48 a/Pl
      // try (45 -> 54): 55 a/Pl
      // try (52 -> 61): 62 a/Pl
      // try (59 -> 68): 68 a/Pl
      // try (110 -> 116): 117 a/Pl
      // try (111 -> 123): 123 a/Pl
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   private void o(Object[] var1) {
      B_ var3 = (B_)var1[2];
      VertexConsumer var7 = (VertexConsumer)var1[4];
      AbstractClientPlayer var6 = (AbstractClientPlayer)var1[1];
      PoseStack var2 = (PoseStack)var1[3];
      int var4 = (Integer)var1[5];
      float var10 = (Float)var1[6];
      AvatarRenderState var5 = (AvatarRenderState)var1[0];
      long var8 = (Long)var1[7];
      var8 = a ^ var8;
      long var11 = var8 ^ 9504001081648L;
      long var13 = var8 ^ 41572875141317L;
      int var10000 = c<"Ü">(7876996099060327618L, var8);
      Matrix4f[] var16 = new Matrix4f[a<"w">(17575, 66849216185729675L ^ var8)];
      int var17 = 0;
      int var15 = var10000;

      label56:
      while (true) {
         if (var17 < a<"w">(17575, 66849216185729675L ^ var8)) {
            try {
               Object[] var10009 = new Object[]{null, null, null, null, null, null, var17};
               var10009[5] = var10;
               var10009[4] = var13;
               var10009[3] = var2;
               var10009[2] = var3;
               var10009[1] = var6;
               var10009[0] = var5;
               this.B(var10009);
            } catch (Pl var18) {
               throw c<"Ü">(var18, 7877069146859652347L, var8);
            }

            do {
               try {
                  if (var8 < 1L || var15 != 0) {
                     break label56;
                  }

                  var16[var17] = new Matrix4f(var2.last().pose());
                  var2.popPose();
                  var17++;
                  if (var15 == 0) {
                     continue label56;
                  }
               } catch (Pl var20) {
                  throw c<"Ü">(var20, 7877069146859652347L, var8);
               }
            } while (0L > var8);
         }

         var17 = 0;
         break;
      }

      do {
         try {
            do {
               var10000 = var17;
               if (0L <= var8) {
                  if (var17 >= a<"w">(17575, 66849216185729675L ^ var8)) {
                     return;
                  }

                  Object[] var10007 = new Object[]{null, null, null, var16, var17};
                  var10007[2] = var11;
                  var10007[1] = var4;
                  var10007[0] = var7;
                  this.a(var10007);
                  var10000 = var15;
                  var17++;
               }
            } while (var10000 == 0);
         } catch (Pl var19) {
            throw c<"Ü">(var19, 7877069146859652347L, var8);
         }
      } while (var8 < 0L);
   }

   private void a(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 4
      // 003: aaload
      // 004: checkcast java/lang/Integer
      // 007: invokevirtual java/lang/Integer.intValue ()I
      // 00a: istore 6
      // 00c: dup
      // 00d: bipush 3
      // 00e: aaload
      // 00f: checkcast [Lorg/joml/Matrix4f;
      // 012: astore 5
      // 014: dup
      // 015: bipush 1
      // 016: aaload
      // 017: checkcast java/lang/Integer
      // 01a: invokevirtual java/lang/Integer.intValue ()I
      // 01d: istore 7
      // 01f: dup
      // 020: bipush 0
      // 021: aaload
      // 022: checkcast com/mojang/blaze3d/vertex/VertexConsumer
      // 025: astore 4
      // 027: dup
      // 028: bipush 2
      // 029: aaload
      // 02a: checkcast java/lang/Long
      // 02d: invokevirtual java/lang/Long.longValue ()J
      // 030: lstore 2
      // 031: pop
      // 032: getstatic a/Go.a J
      // 035: lload 2
      // 036: lxor
      // 037: lstore 2
      // 038: lload 2
      // 039: dup2
      // 03a: ldc2_w 115234315094366
      // 03d: lxor
      // 03e: lstore 8
      // 040: dup2
      // 041: ldc2_w 50494049208714
      // 044: lxor
      // 045: lstore 10
      // 047: dup2
      // 048: ldc2_w 116911316983817
      // 04b: lxor
      // 04c: lstore 12
      // 04e: pop2
      // 04f: ldc2_w 545146061019516418
      // 052: lload 2
      // 053: invokedynamic Ü (JJ)I bsm=a/Go.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 058: aload 5
      // 05a: iload 6
      // 05c: bipush 1
      // 05d: isub
      // 05e: bipush 0
      // 05f: invokestatic java/lang/Math.max (II)I
      // 062: aaload
      // 063: astore 15
      // 065: istore 14
      // 067: aload 5
      // 069: iload 6
      // 06b: aaload
      // 06c: astore 16
      // 06e: iload 6
      // 070: i2f
      // 071: ldc 0.0625
      // 073: fmul
      // 074: fstore 17
      // 076: iload 6
      // 078: bipush 1
      // 079: iadd
      // 07a: i2f
      // 07b: ldc 0.0625
      // 07d: fmul
      // 07e: fstore 18
      // 080: ldc_w 0.03125
      // 083: iload 6
      // 085: bipush 1
      // 086: iadd
      // 087: i2f
      // 088: fmul
      // 089: fstore 19
      // 08b: fload 19
      // 08d: ldc_w 0.03125
      // 090: fadd
      // 091: fstore 20
      // 093: iload 6
      // 095: dup
      // 096: istore 21
      // 098: iload 14
      // 09a: ifne 0e7
      // 09d: ifne 0ca
      // 0a0: goto 0ad
      // 0a3: ldc2_w 545201516897054267
      // 0a6: lload 2
      // 0a7: invokedynamic Ü (Ljava/lang/Object;JJ)La/Pl; bsm=a/Go.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ac: athrow
      // 0ad: iload 21
      // 0af: sipush 23593
      // 0b2: ldc2_w 702002701480751302
      // 0b5: lload 2
      // 0b6: lxor
      // 0b7: invokedynamic w (IJ)I bsm=a/Go.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bc: ixor
      // 0bd: istore 22
      // 0bf: iload 14
      // 0c1: lconst_0
      // 0c2: lload 2
      // 0c3: lcmp
      // 0c4: ifgt 754
      // 0c7: ifeq 741
      // 0ca: iload 21
      // 0cc: sipush 20275
      // 0cf: ldc2_w 170754545977582557
      // 0d2: lload 2
      // 0d3: lxor
      // 0d4: invokedynamic w (IJ)I bsm=a/Go.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d9: ixor
      // 0da: goto 0e7
      // 0dd: ldc2_w 545201516897054267
      // 0e0: lload 2
      // 0e1: invokedynamic Ü (Ljava/lang/Object;JJ)La/Pl; bsm=a/Go.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e6: athrow
      // 0e7: istore 22
      // 0e9: iload 14
      // 0eb: lload 2
      // 0ec: lconst_1
      // 0ed: lcmp
      // 0ee: ifle 754
      // 0f1: ifeq 741
      // 0f4: aload 0
      // 0f5: aload 4
      // 0f7: iload 7
      // 0f9: aload 16
      // 0fb: lload 10
      // 0fd: bipush 4
      // 0fe: anewarray 4
      // 101: dup_x2
      // 102: dup_x2
      // 103: pop
      // 104: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 107: bipush 3
      // 108: swap
      // 109: aastore
      // 10a: dup_x1
      // 10b: swap
      // 10c: bipush 2
      // 10d: swap
      // 10e: aastore
      // 10f: dup_x1
      // 110: swap
      // 111: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 114: bipush 1
      // 115: swap
      // 116: aastore
      // 117: dup_x1
      // 118: swap
      // 119: bipush 0
      // 11a: swap
      // 11b: aastore
      // 11c: invokevirtual a/Go.z ([Ljava/lang/Object;)V
      // 11f: goto 12c
      // 122: ldc2_w 545201516897054267
      // 125: lload 2
      // 126: invokedynamic Ü (Ljava/lang/Object;JJ)La/Pl; bsm=a/Go.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12b: athrow
      // 12c: iload 6
      // 12e: sipush 23987
      // 131: ldc2_w 2038563078354006366
      // 134: lload 2
      // 135: lxor
      // 136: invokedynamic w (IJ)I bsm=a/Go.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13b: swap
      // 13c: iload 14
      // 13e: ifne 18e
      // 141: dup_x1
      // 142: istore 21
      // 144: lload 2
      // 145: ldc2_w 2377976928741385010
      // 148: lcmp
      // 149: ifge 753
      // 14c: lconst_0
      // 14d: lload 2
      // 14e: lcmp
      // 14f: ifge 181
      // 152: if_icmpne 172
      // 155: iload 21
      // 157: lconst_1
      // 158: lload 2
      // 159: lcmp
      // 15a: ifge 754
      // 15d: sipush 10497
      // 160: ldc2_w 1107111332518102505
      // 163: lload 2
      // 164: lxor
      // 165: invokedynamic w (IJ)I bsm=a/Go.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16a: ixor
      // 16b: istore 22
      // 16d: iload 14
      // 16f: ifeq 741
      // 172: iload 21
      // 174: sipush 17115
      // 177: ldc2_w 727668835883642418
      // 17a: lload 2
      // 17b: lxor
      // 17c: invokedynamic w (IJ)I bsm=a/Go.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 181: goto 18e
      // 184: ldc2_w 545201516897054267
      // 187: lload 2
      // 188: invokedynamic Ü (Ljava/lang/Object;JJ)La/Pl; bsm=a/Go.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18d: athrow
      // 18e: ixor
      // 18f: lload 2
      // 190: lconst_1
      // 191: lcmp
      // 192: ifle 754
      // 195: istore 22
      // 197: iload 14
      // 199: ifeq 741
      // 19c: aload 0
      // 19d: aload 4
      // 19f: iload 7
      // 1a1: lload 8
      // 1a3: aload 16
      // 1a5: bipush 4
      // 1a6: anewarray 4
      // 1a9: dup_x1
      // 1aa: swap
      // 1ab: bipush 3
      // 1ac: swap
      // 1ad: aastore
      // 1ae: dup_x2
      // 1af: dup_x2
      // 1b0: pop
      // 1b1: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1b4: bipush 2
      // 1b5: swap
      // 1b6: aastore
      // 1b7: dup_x1
      // 1b8: swap
      // 1b9: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1bc: bipush 1
      // 1bd: swap
      // 1be: aastore
      // 1bf: dup_x1
      // 1c0: swap
      // 1c1: bipush 0
      // 1c2: swap
      // 1c3: aastore
      // 1c4: invokevirtual a/Go.p ([Ljava/lang/Object;)V
      // 1c7: goto 1d4
      // 1ca: ldc2_w 545201516897054267
      // 1cd: lload 2
      // 1ce: invokedynamic Ü (Ljava/lang/Object;JJ)La/Pl; bsm=a/Go.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d3: athrow
      // 1d4: aload 0
      // 1d5: aload 4
      // 1d7: iload 7
      // 1d9: aload 0
      // 1da: getfield a/Go.A [La/WS;
      // 1dd: bipush 0
      // 1de: aaload
      // 1df: aload 16
      // 1e1: ldc_w -0.3125
      // 1e4: fload 18
      // 1e6: fconst_0
      // 1e7: fconst_0
      // 1e8: fload 20
      // 1ea: bipush 6
      // 1ec: anewarray 4
      // 1ef: dup_x1
      // 1f0: swap
      // 1f1: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 1f4: bipush 5
      // 1f5: swap
      // 1f6: aastore
      // 1f7: dup_x1
      // 1f8: swap
      // 1f9: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 1fc: bipush 4
      // 1fd: swap
      // 1fe: aastore
      // 1ff: dup_x1
      // 200: swap
      // 201: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 204: bipush 3
      // 205: swap
      // 206: aastore
      // 207: dup_x1
      // 208: swap
      // 209: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 20c: bipush 2
      // 20d: swap
      // 20e: aastore
      // 20f: dup_x1
      // 210: swap
      // 211: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 214: bipush 1
      // 215: swap
      // 216: aastore
      // 217: dup_x1
      // 218: swap
      // 219: bipush 0
      // 21a: swap
      // 21b: aastore
      // 21c: invokevirtual a/WS.Z ([Ljava/lang/Object;)La/WS;
      // 21f: aload 0
      // 220: getfield a/Go.A [La/WS;
      // 223: bipush 1
      // 224: aaload
      // 225: aload 16
      // 227: ldc_w -0.3125
      // 22a: fload 18
      // 22c: ldc_w -0.0625
      // 22f: ldc_w 0.015625
      // 232: fload 20
      // 234: bipush 6
      // 236: anewarray 4
      // 239: dup_x1
      // 23a: swap
      // 23b: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 23e: bipush 5
      // 23f: swap
      // 240: aastore
      // 241: dup_x1
      // 242: swap
      // 243: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 246: bipush 4
      // 247: swap
      // 248: aastore
      // 249: dup_x1
      // 24a: swap
      // 24b: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 24e: bipush 3
      // 24f: swap
      // 250: aastore
      // 251: dup_x1
      // 252: swap
      // 253: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 256: bipush 2
      // 257: swap
      // 258: aastore
      // 259: dup_x1
      // 25a: swap
      // 25b: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 25e: bipush 1
      // 25f: swap
      // 260: aastore
      // 261: dup_x1
      // 262: swap
      // 263: bipush 0
      // 264: swap
      // 265: aastore
      // 266: invokevirtual a/WS.Z ([Ljava/lang/Object;)La/WS;
      // 269: aload 0
      // 26a: getfield a/Go.A [La/WS;
      // 26d: bipush 2
      // 26e: aaload
      // 26f: aload 15
      // 271: ldc_w -0.3125
      // 274: fload 17
      // 276: ldc_w -0.0625
      // 279: ldc_w 0.015625
      // 27c: fload 19
      // 27e: bipush 6
      // 280: anewarray 4
      // 283: dup_x1
      // 284: swap
      // 285: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 288: bipush 5
      // 289: swap
      // 28a: aastore
      // 28b: dup_x1
      // 28c: swap
      // 28d: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 290: bipush 4
      // 291: swap
      // 292: aastore
      // 293: dup_x1
      // 294: swap
      // 295: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 298: bipush 3
      // 299: swap
      // 29a: aastore
      // 29b: dup_x1
      // 29c: swap
      // 29d: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 2a0: bipush 2
      // 2a1: swap
      // 2a2: aastore
      // 2a3: dup_x1
      // 2a4: swap
      // 2a5: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 2a8: bipush 1
      // 2a9: swap
      // 2aa: aastore
      // 2ab: dup_x1
      // 2ac: swap
      // 2ad: bipush 0
      // 2ae: swap
      // 2af: aastore
      // 2b0: invokevirtual a/WS.Z ([Ljava/lang/Object;)La/WS;
      // 2b3: aload 0
      // 2b4: getfield a/Go.A [La/WS;
      // 2b7: bipush 3
      // 2b8: aaload
      // 2b9: aload 15
      // 2bb: ldc_w -0.3125
      // 2be: fload 17
      // 2c0: fconst_0
      // 2c1: fconst_0
      // 2c2: fload 19
      // 2c4: bipush 6
      // 2c6: anewarray 4
      // 2c9: dup_x1
      // 2ca: swap
      // 2cb: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 2ce: bipush 5
      // 2cf: swap
      // 2d0: aastore
      // 2d1: dup_x1
      // 2d2: swap
      // 2d3: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 2d6: bipush 4
      // 2d7: swap
      // 2d8: aastore
      // 2d9: dup_x1
      // 2da: swap
      // 2db: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 2de: bipush 3
      // 2df: swap
      // 2e0: aastore
      // 2e1: dup_x1
      // 2e2: swap
      // 2e3: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 2e6: bipush 2
      // 2e7: swap
      // 2e8: aastore
      // 2e9: dup_x1
      // 2ea: swap
      // 2eb: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 2ee: bipush 1
      // 2ef: swap
      // 2f0: aastore
      // 2f1: dup_x1
      // 2f2: swap
      // 2f3: bipush 0
      // 2f4: swap
      // 2f5: aastore
      // 2f6: invokevirtual a/WS.Z ([Ljava/lang/Object;)La/WS;
      // 2f9: lload 12
      // 2fb: bipush 7
      // 2fd: anewarray 4
      // 300: dup_x2
      // 301: dup_x2
      // 302: pop
      // 303: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 306: bipush 6
      // 308: swap
      // 309: aastore
      // 30a: dup_x1
      // 30b: swap
      // 30c: bipush 5
      // 30d: swap
      // 30e: aastore
      // 30f: dup_x1
      // 310: swap
      // 311: bipush 4
      // 312: swap
      // 313: aastore
      // 314: dup_x1
      // 315: swap
      // 316: bipush 3
      // 317: swap
      // 318: aastore
      // 319: dup_x1
      // 31a: swap
      // 31b: bipush 2
      // 31c: swap
      // 31d: aastore
      // 31e: dup_x1
      // 31f: swap
      // 320: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 323: bipush 1
      // 324: swap
      // 325: aastore
      // 326: dup_x1
      // 327: swap
      // 328: bipush 0
      // 329: swap
      // 32a: aastore
      // 32b: invokevirtual a/Go.V ([Ljava/lang/Object;)V
      // 32e: aload 0
      // 32f: aload 4
      // 331: iload 7
      // 333: aload 0
      // 334: getfield a/Go.A [La/WS;
      // 337: bipush 0
      // 338: aaload
      // 339: aload 16
      // 33b: ldc 0.3125
      // 33d: fload 18
      // 33f: ldc_w -0.0625
      // 342: ldc_w 0.171875
      // 345: fload 20
      // 347: bipush 6
      // 349: anewarray 4
      // 34c: dup_x1
      // 34d: swap
      // 34e: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 351: bipush 5
      // 352: swap
      // 353: aastore
      // 354: dup_x1
      // 355: swap
      // 356: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 359: bipush 4
      // 35a: swap
      // 35b: aastore
      // 35c: dup_x1
      // 35d: swap
      // 35e: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 361: bipush 3
      // 362: swap
      // 363: aastore
      // 364: dup_x1
      // 365: swap
      // 366: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 369: bipush 2
      // 36a: swap
      // 36b: aastore
      // 36c: dup_x1
      // 36d: swap
      // 36e: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 371: bipush 1
      // 372: swap
      // 373: aastore
      // 374: dup_x1
      // 375: swap
      // 376: bipush 0
      // 377: swap
      // 378: aastore
      // 379: invokevirtual a/WS.Z ([Ljava/lang/Object;)La/WS;
      // 37c: aload 0
      // 37d: getfield a/Go.A [La/WS;
      // 380: bipush 1
      // 381: aaload
      // 382: aload 16
      // 384: ldc 0.3125
      // 386: fload 18
      // 388: fconst_0
      // 389: ldc_w 0.1875
      // 38c: fload 20
      // 38e: bipush 6
      // 390: anewarray 4
      // 393: dup_x1
      // 394: swap
      // 395: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 398: bipush 5
      // 399: swap
      // 39a: aastore
      // 39b: dup_x1
      // 39c: swap
      // 39d: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 3a0: bipush 4
      // 3a1: swap
      // 3a2: aastore
      // 3a3: dup_x1
      // 3a4: swap
      // 3a5: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 3a8: bipush 3
      // 3a9: swap
      // 3aa: aastore
      // 3ab: dup_x1
      // 3ac: swap
      // 3ad: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 3b0: bipush 2
      // 3b1: swap
      // 3b2: aastore
      // 3b3: dup_x1
      // 3b4: swap
      // 3b5: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 3b8: bipush 1
      // 3b9: swap
      // 3ba: aastore
      // 3bb: dup_x1
      // 3bc: swap
      // 3bd: bipush 0
      // 3be: swap
      // 3bf: aastore
      // 3c0: invokevirtual a/WS.Z ([Ljava/lang/Object;)La/WS;
      // 3c3: aload 0
      // 3c4: getfield a/Go.A [La/WS;
      // 3c7: bipush 2
      // 3c8: aaload
      // 3c9: aload 15
      // 3cb: ldc 0.3125
      // 3cd: fload 17
      // 3cf: fconst_0
      // 3d0: ldc_w 0.1875
      // 3d3: fload 19
      // 3d5: bipush 6
      // 3d7: anewarray 4
      // 3da: dup_x1
      // 3db: swap
      // 3dc: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 3df: bipush 5
      // 3e0: swap
      // 3e1: aastore
      // 3e2: dup_x1
      // 3e3: swap
      // 3e4: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 3e7: bipush 4
      // 3e8: swap
      // 3e9: aastore
      // 3ea: dup_x1
      // 3eb: swap
      // 3ec: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 3ef: bipush 3
      // 3f0: swap
      // 3f1: aastore
      // 3f2: dup_x1
      // 3f3: swap
      // 3f4: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 3f7: bipush 2
      // 3f8: swap
      // 3f9: aastore
      // 3fa: dup_x1
      // 3fb: swap
      // 3fc: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 3ff: bipush 1
      // 400: swap
      // 401: aastore
      // 402: dup_x1
      // 403: swap
      // 404: bipush 0
      // 405: swap
      // 406: aastore
      // 407: invokevirtual a/WS.Z ([Ljava/lang/Object;)La/WS;
      // 40a: aload 0
      // 40b: getfield a/Go.A [La/WS;
      // 40e: bipush 3
      // 40f: aaload
      // 410: aload 15
      // 412: ldc 0.3125
      // 414: fload 17
      // 416: ldc_w -0.0625
      // 419: ldc_w 0.171875
      // 41c: fload 19
      // 41e: bipush 6
      // 420: anewarray 4
      // 423: dup_x1
      // 424: swap
      // 425: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 428: bipush 5
      // 429: swap
      // 42a: aastore
      // 42b: dup_x1
      // 42c: swap
      // 42d: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 430: bipush 4
      // 431: swap
      // 432: aastore
      // 433: dup_x1
      // 434: swap
      // 435: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 438: bipush 3
      // 439: swap
      // 43a: aastore
      // 43b: dup_x1
      // 43c: swap
      // 43d: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 440: bipush 2
      // 441: swap
      // 442: aastore
      // 443: dup_x1
      // 444: swap
      // 445: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 448: bipush 1
      // 449: swap
      // 44a: aastore
      // 44b: dup_x1
      // 44c: swap
      // 44d: bipush 0
      // 44e: swap
      // 44f: aastore
      // 450: invokevirtual a/WS.Z ([Ljava/lang/Object;)La/WS;
      // 453: lload 12
      // 455: bipush 7
      // 457: anewarray 4
      // 45a: dup_x2
      // 45b: dup_x2
      // 45c: pop
      // 45d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 460: bipush 6
      // 462: swap
      // 463: aastore
      // 464: dup_x1
      // 465: swap
      // 466: bipush 5
      // 467: swap
      // 468: aastore
      // 469: dup_x1
      // 46a: swap
      // 46b: bipush 4
      // 46c: swap
      // 46d: aastore
      // 46e: dup_x1
      // 46f: swap
      // 470: bipush 3
      // 471: swap
      // 472: aastore
      // 473: dup_x1
      // 474: swap
      // 475: bipush 2
      // 476: swap
      // 477: aastore
      // 478: dup_x1
      // 479: swap
      // 47a: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 47d: bipush 1
      // 47e: swap
      // 47f: aastore
      // 480: dup_x1
      // 481: swap
      // 482: bipush 0
      // 483: swap
      // 484: aastore
      // 485: invokevirtual a/Go.V ([Ljava/lang/Object;)V
      // 488: aload 0
      // 489: aload 4
      // 48b: iload 7
      // 48d: aload 0
      // 48e: getfield a/Go.A [La/WS;
      // 491: bipush 0
      // 492: aaload
      // 493: aload 15
      // 495: ldc 0.3125
      // 497: fload 17
      // 499: ldc_w -0.0625
      // 49c: ldc_w 0.171875
      // 49f: fload 19
      // 4a1: bipush 6
      // 4a3: anewarray 4
      // 4a6: dup_x1
      // 4a7: swap
      // 4a8: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 4ab: bipush 5
      // 4ac: swap
      // 4ad: aastore
      // 4ae: dup_x1
      // 4af: swap
      // 4b0: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 4b3: bipush 4
      // 4b4: swap
      // 4b5: aastore
      // 4b6: dup_x1
      // 4b7: swap
      // 4b8: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 4bb: bipush 3
      // 4bc: swap
      // 4bd: aastore
      // 4be: dup_x1
      // 4bf: swap
      // 4c0: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 4c3: bipush 2
      // 4c4: swap
      // 4c5: aastore
      // 4c6: dup_x1
      // 4c7: swap
      // 4c8: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 4cb: bipush 1
      // 4cc: swap
      // 4cd: aastore
      // 4ce: dup_x1
      // 4cf: swap
      // 4d0: bipush 0
      // 4d1: swap
      // 4d2: aastore
      // 4d3: invokevirtual a/WS.Z ([Ljava/lang/Object;)La/WS;
      // 4d6: aload 0
      // 4d7: getfield a/Go.A [La/WS;
      // 4da: bipush 1
      // 4db: aaload
      // 4dc: aload 15
      // 4de: ldc_w -0.3125
      // 4e1: fload 17
      // 4e3: ldc_w -0.0625
      // 4e6: ldc_w 0.015625
      // 4e9: fload 19
      // 4eb: bipush 6
      // 4ed: anewarray 4
      // 4f0: dup_x1
      // 4f1: swap
      // 4f2: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 4f5: bipush 5
      // 4f6: swap
      // 4f7: aastore
      // 4f8: dup_x1
      // 4f9: swap
      // 4fa: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 4fd: bipush 4
      // 4fe: swap
      // 4ff: aastore
      // 500: dup_x1
      // 501: swap
      // 502: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 505: bipush 3
      // 506: swap
      // 507: aastore
      // 508: dup_x1
      // 509: swap
      // 50a: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 50d: bipush 2
      // 50e: swap
      // 50f: aastore
      // 510: dup_x1
      // 511: swap
      // 512: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 515: bipush 1
      // 516: swap
      // 517: aastore
      // 518: dup_x1
      // 519: swap
      // 51a: bipush 0
      // 51b: swap
      // 51c: aastore
      // 51d: invokevirtual a/WS.Z ([Ljava/lang/Object;)La/WS;
      // 520: aload 0
      // 521: getfield a/Go.A [La/WS;
      // 524: bipush 2
      // 525: aaload
      // 526: aload 16
      // 528: ldc_w -0.3125
      // 52b: fload 18
      // 52d: ldc_w -0.0625
      // 530: ldc_w 0.015625
      // 533: fload 20
      // 535: bipush 6
      // 537: anewarray 4
      // 53a: dup_x1
      // 53b: swap
      // 53c: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 53f: bipush 5
      // 540: swap
      // 541: aastore
      // 542: dup_x1
      // 543: swap
      // 544: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 547: bipush 4
      // 548: swap
      // 549: aastore
      // 54a: dup_x1
      // 54b: swap
      // 54c: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 54f: bipush 3
      // 550: swap
      // 551: aastore
      // 552: dup_x1
      // 553: swap
      // 554: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 557: bipush 2
      // 558: swap
      // 559: aastore
      // 55a: dup_x1
      // 55b: swap
      // 55c: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 55f: bipush 1
      // 560: swap
      // 561: aastore
      // 562: dup_x1
      // 563: swap
      // 564: bipush 0
      // 565: swap
      // 566: aastore
      // 567: invokevirtual a/WS.Z ([Ljava/lang/Object;)La/WS;
      // 56a: aload 0
      // 56b: getfield a/Go.A [La/WS;
      // 56e: bipush 3
      // 56f: aaload
      // 570: aload 16
      // 572: ldc 0.3125
      // 574: fload 18
      // 576: ldc_w -0.0625
      // 579: ldc_w 0.171875
      // 57c: fload 20
      // 57e: bipush 6
      // 580: anewarray 4
      // 583: dup_x1
      // 584: swap
      // 585: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 588: bipush 5
      // 589: swap
      // 58a: aastore
      // 58b: dup_x1
      // 58c: swap
      // 58d: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 590: bipush 4
      // 591: swap
      // 592: aastore
      // 593: dup_x1
      // 594: swap
      // 595: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 598: bipush 3
      // 599: swap
      // 59a: aastore
      // 59b: dup_x1
      // 59c: swap
      // 59d: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 5a0: bipush 2
      // 5a1: swap
      // 5a2: aastore
      // 5a3: dup_x1
      // 5a4: swap
      // 5a5: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 5a8: bipush 1
      // 5a9: swap
      // 5aa: aastore
      // 5ab: dup_x1
      // 5ac: swap
      // 5ad: bipush 0
      // 5ae: swap
      // 5af: aastore
      // 5b0: invokevirtual a/WS.Z ([Ljava/lang/Object;)La/WS;
      // 5b3: lload 12
      // 5b5: bipush 7
      // 5b7: anewarray 4
      // 5ba: dup_x2
      // 5bb: dup_x2
      // 5bc: pop
      // 5bd: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 5c0: bipush 6
      // 5c2: swap
      // 5c3: aastore
      // 5c4: dup_x1
      // 5c5: swap
      // 5c6: bipush 5
      // 5c7: swap
      // 5c8: aastore
      // 5c9: dup_x1
      // 5ca: swap
      // 5cb: bipush 4
      // 5cc: swap
      // 5cd: aastore
      // 5ce: dup_x1
      // 5cf: swap
      // 5d0: bipush 3
      // 5d1: swap
      // 5d2: aastore
      // 5d3: dup_x1
      // 5d4: swap
      // 5d5: bipush 2
      // 5d6: swap
      // 5d7: aastore
      // 5d8: dup_x1
      // 5d9: swap
      // 5da: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 5dd: bipush 1
      // 5de: swap
      // 5df: aastore
      // 5e0: dup_x1
      // 5e1: swap
      // 5e2: bipush 0
      // 5e3: swap
      // 5e4: aastore
      // 5e5: invokevirtual a/Go.V ([Ljava/lang/Object;)V
      // 5e8: aload 0
      // 5e9: aload 4
      // 5eb: iload 7
      // 5ed: aload 0
      // 5ee: getfield a/Go.A [La/WS;
      // 5f1: bipush 0
      // 5f2: aaload
      // 5f3: aload 15
      // 5f5: ldc 0.3125
      // 5f7: fload 17
      // 5f9: fconst_0
      // 5fa: ldc_w 0.1875
      // 5fd: fload 19
      // 5ff: bipush 6
      // 601: anewarray 4
      // 604: dup_x1
      // 605: swap
      // 606: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 609: bipush 5
      // 60a: swap
      // 60b: aastore
      // 60c: dup_x1
      // 60d: swap
      // 60e: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 611: bipush 4
      // 612: swap
      // 613: aastore
      // 614: dup_x1
      // 615: swap
      // 616: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 619: bipush 3
      // 61a: swap
      // 61b: aastore
      // 61c: dup_x1
      // 61d: swap
      // 61e: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 621: bipush 2
      // 622: swap
      // 623: aastore
      // 624: dup_x1
      // 625: swap
      // 626: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 629: bipush 1
      // 62a: swap
      // 62b: aastore
      // 62c: dup_x1
      // 62d: swap
      // 62e: bipush 0
      // 62f: swap
      // 630: aastore
      // 631: invokevirtual a/WS.Z ([Ljava/lang/Object;)La/WS;
      // 634: aload 0
      // 635: getfield a/Go.A [La/WS;
      // 638: bipush 1
      // 639: aaload
      // 63a: aload 16
      // 63c: ldc 0.3125
      // 63e: fload 18
      // 640: fconst_0
      // 641: ldc_w 0.1875
      // 644: fload 20
      // 646: bipush 6
      // 648: anewarray 4
      // 64b: dup_x1
      // 64c: swap
      // 64d: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 650: bipush 5
      // 651: swap
      // 652: aastore
      // 653: dup_x1
      // 654: swap
      // 655: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 658: bipush 4
      // 659: swap
      // 65a: aastore
      // 65b: dup_x1
      // 65c: swap
      // 65d: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 660: bipush 3
      // 661: swap
      // 662: aastore
      // 663: dup_x1
      // 664: swap
      // 665: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 668: bipush 2
      // 669: swap
      // 66a: aastore
      // 66b: dup_x1
      // 66c: swap
      // 66d: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 670: bipush 1
      // 671: swap
      // 672: aastore
      // 673: dup_x1
      // 674: swap
      // 675: bipush 0
      // 676: swap
      // 677: aastore
      // 678: invokevirtual a/WS.Z ([Ljava/lang/Object;)La/WS;
      // 67b: aload 0
      // 67c: getfield a/Go.A [La/WS;
      // 67f: bipush 2
      // 680: aaload
      // 681: aload 16
      // 683: ldc_w -0.3125
      // 686: fload 18
      // 688: fconst_0
      // 689: ldc_w 0.34375
      // 68c: fload 20
      // 68e: bipush 6
      // 690: anewarray 4
      // 693: dup_x1
      // 694: swap
      // 695: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 698: bipush 5
      // 699: swap
      // 69a: aastore
      // 69b: dup_x1
      // 69c: swap
      // 69d: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 6a0: bipush 4
      // 6a1: swap
      // 6a2: aastore
      // 6a3: dup_x1
      // 6a4: swap
      // 6a5: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 6a8: bipush 3
      // 6a9: swap
      // 6aa: aastore
      // 6ab: dup_x1
      // 6ac: swap
      // 6ad: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 6b0: bipush 2
      // 6b1: swap
      // 6b2: aastore
      // 6b3: dup_x1
      // 6b4: swap
      // 6b5: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 6b8: bipush 1
      // 6b9: swap
      // 6ba: aastore
      // 6bb: dup_x1
      // 6bc: swap
      // 6bd: bipush 0
      // 6be: swap
      // 6bf: aastore
      // 6c0: invokevirtual a/WS.Z ([Ljava/lang/Object;)La/WS;
      // 6c3: aload 0
      // 6c4: getfield a/Go.A [La/WS;
      // 6c7: bipush 3
      // 6c8: aaload
      // 6c9: aload 15
      // 6cb: ldc_w -0.3125
      // 6ce: fload 17
      // 6d0: fconst_0
      // 6d1: ldc_w 0.34375
      // 6d4: fload 19
      // 6d6: bipush 6
      // 6d8: anewarray 4
      // 6db: dup_x1
      // 6dc: swap
      // 6dd: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 6e0: bipush 5
      // 6e1: swap
      // 6e2: aastore
      // 6e3: dup_x1
      // 6e4: swap
      // 6e5: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 6e8: bipush 4
      // 6e9: swap
      // 6ea: aastore
      // 6eb: dup_x1
      // 6ec: swap
      // 6ed: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 6f0: bipush 3
      // 6f1: swap
      // 6f2: aastore
      // 6f3: dup_x1
      // 6f4: swap
      // 6f5: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 6f8: bipush 2
      // 6f9: swap
      // 6fa: aastore
      // 6fb: dup_x1
      // 6fc: swap
      // 6fd: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 700: bipush 1
      // 701: swap
      // 702: aastore
      // 703: dup_x1
      // 704: swap
      // 705: bipush 0
      // 706: swap
      // 707: aastore
      // 708: invokevirtual a/WS.Z ([Ljava/lang/Object;)La/WS;
      // 70b: lload 12
      // 70d: bipush 7
      // 70f: anewarray 4
      // 712: dup_x2
      // 713: dup_x2
      // 714: pop
      // 715: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 718: bipush 6
      // 71a: swap
      // 71b: aastore
      // 71c: dup_x1
      // 71d: swap
      // 71e: bipush 5
      // 71f: swap
      // 720: aastore
      // 721: dup_x1
      // 722: swap
      // 723: bipush 4
      // 724: swap
      // 725: aastore
      // 726: dup_x1
      // 727: swap
      // 728: bipush 3
      // 729: swap
      // 72a: aastore
      // 72b: dup_x1
      // 72c: swap
      // 72d: bipush 2
      // 72e: swap
      // 72f: aastore
      // 730: dup_x1
      // 731: swap
      // 732: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 735: bipush 1
      // 736: swap
      // 737: aastore
      // 738: dup_x1
      // 739: swap
      // 73a: bipush 0
      // 73b: swap
      // 73c: aastore
      // 73d: invokevirtual a/Go.V ([Ljava/lang/Object;)V
      // 740: return
      // 741: iload 22
      // 743: iload 21
      // 745: ixor
      // 746: sipush 23593
      // 749: ldc2_w 702002701480751302
      // 74c: lload 2
      // 74d: lxor
      // 74e: invokedynamic w (IJ)I bsm=a/Go.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 753: ixor
      // 754: tableswitch 32 0 3 -1632 -1464 -1408 -1576
      // 774: aconst_null
      // 775: athrow
      // try (90 -> 93): 94 a/Pl
      // try (106 -> 119): 120 a/Pl
      // try (125 -> 162): 163 a/Pl
      // try (199 -> 207): 208 a/Pl
      // try (218 -> 251): 252 a/Pl
   }

   private void z(Object[] var1) {
      VertexConsumer var2 = (VertexConsumer)var1[0];
      Matrix4f var4 = (Matrix4f)var1[2];
      int var3 = (Integer)var1[1];
      long var5 = (Long)var1[3];
      var5 = a ^ var5;
      long var7 = var5 ^ 77375390319219L;
      WS var10003 = this.A[0];
      Object[] var10011 = new Object[]{null, null, null, null, null, 0.03125F};
      var10011[4] = 0.171875F;
      var10011[3] = 0.0F;
      var10011[2] = 0.0F;
      var10011[1] = 0.3125F;
      var10011[0] = var4;
      var10003 = var10003.Z(var10011);
      WS var10004 = this.A[1];
      Object[] var10012 = new Object[]{null, null, null, null, null, 0.03125F};
      var10012[4] = 0.015625F;
      var10012[3] = 0.0F;
      var10012[2] = 0.0F;
      var10012[1] = -0.3125F;
      var10012[0] = var4;
      var10004 = var10004.Z(var10012);
      WS var10005 = this.A[2];
      Object[] var10013 = new Object[]{null, null, null, null, null, 0.0F};
      var10013[4] = 0.015625F;
      var10013[3] = -0.0625F;
      var10013[2] = 0.0F;
      var10013[1] = -0.3125F;
      var10013[0] = var4;
      var10005 = var10005.Z(var10013);
      WS var10006 = this.A[3];
      Object[] var10014 = new Object[]{null, null, null, null, null, 0.0F};
      var10014[4] = 0.171875F;
      var10014[3] = -0.0625F;
      var10014[2] = 0.0F;
      var10014[1] = 0.3125F;
      var10014[0] = var4;
      Object[] var10009 = new Object[]{null, null, var10003, var10004, var10005, var10006.Z(var10014), var7};
      var10009[1] = var3;
      var10009[0] = var2;
      this.V(var10009);
   }

   private void p(Object[] var1) {
      Matrix4f var6 = (Matrix4f)var1[3];
      long var4 = (Long)var1[2];
      VertexConsumer var2 = (VertexConsumer)var1[0];
      int var3 = (Integer)var1[1];
      var4 = a ^ var4;
      long var7 = var4 ^ 3838745543335L;
      WS var10003 = this.A[0];
      Object[] var10011 = new Object[]{null, null, null, null, null, 0.0F};
      var10011[4] = 0.328125F;
      var10011[3] = -0.0625F;
      var10011[2] = 1.0F;
      var10011[1] = 0.3125F;
      var10011[0] = var6;
      var10003 = var10003.Z(var10011);
      WS var10004 = this.A[1];
      Object[] var10012 = new Object[]{null, null, null, null, null, 0.0F};
      var10012[4] = 0.171875F;
      var10012[3] = -0.0625F;
      var10012[2] = 1.0F;
      var10012[1] = -0.3125F;
      var10012[0] = var6;
      var10004 = var10004.Z(var10012);
      WS var10005 = this.A[2];
      Object[] var10013 = new Object[]{null, null, null, null, null, 0.03125F};
      var10013[4] = 0.171875F;
      var10013[3] = 0.0F;
      var10013[2] = 1.0F;
      var10013[1] = -0.3125F;
      var10013[0] = var6;
      var10005 = var10005.Z(var10013);
      WS var10006 = this.A[3];
      Object[] var10014 = new Object[]{null, null, null, null, null, 0.03125F};
      var10014[4] = 0.328125F;
      var10014[3] = 0.0F;
      var10014[2] = 1.0F;
      var10014[1] = 0.3125F;
      var10014[0] = var6;
      Object[] var10009 = new Object[]{null, null, var10003, var10004, var10005, var10006.Z(var10014), var7};
      var10009[1] = var3;
      var10009[0] = var2;
      this.V(var10009);
   }

   private void B(Object[] var1) {
      AvatarRenderState var7 = (AvatarRenderState)var1[0];
      float var2 = (Float)var1[5];
      B_ var6 = (B_)var1[2];
      PoseStack var5 = (PoseStack)var1[3];
      int var4 = (Integer)var1[6];
      long var8 = (Long)var1[4];
      var8 = a ^ var8;
      long var10 = var8 ^ 91948327607897L;
      long var12 = var8 ^ 95225158471503L;
      var5.pushPose();
      var5.translate(0.0, 0.0, 0.125);
      int var10000 = c<"Ü">(5072526981040562100L, var8);
      O2 var15 = var6.Q(new Object[]{0});
      O2 var16 = var6.Q(new Object[]{var4});
      int var14 = var10000;
      float var17 = var16.v(new Object[]{var2}) - var15.v(new Object[]{var2});

      label27: {
         float var10001;
         label26: {
            label25: {
               try {
                  var23 = var17;
                  if (var14 == 0) {
                     break label27;
                  }

                  var10001 = 0.0F;
                  if (2490524839973978235L < var8) {
                     break label26;
                  }

                  if (!(var17 > 0.0F)) {
                     break label25;
                  }
               } catch (Pl var21) {
                  throw c<"Ü">(var21, 5072703065183252430L, var8);
               }

               var17 = 0.0F;
            }

            var23 = var15.S(new Object[]{var2}) - var4;
            var10001 = var16.S(new Object[]{var2});
         }

         var23 -= var10001;
      }

      float var18 = var23;
      float var19 = var15.c(new Object[]{var2}) - var16.c(new Object[]{var2});
      boolean var10002 = ((AbstractClientPlayer)var1[1]).isUnderWater();
      Object[] var10005 = new Object[]{null, null, var12};
      var10005[1] = var10002;
      var10005[0] = var4;
      float var20 = this.Q(var10005);
      var5.mulPose(Axis.XP.rotationDegrees(6.0F + var20));
      var5.mulPose(Axis.ZP.rotationDegrees(var7.capeLean2 / 4.0F));
      var5.mulPose(Axis.YP.rotationDegrees(180.0F - var7.capeLean2 / 4.0F));
      var5.translate(-var19 / 16.0F, var18 / 16.0F, var17 / 16.0F);
      var5.translate(0.0F, 0.03F, -0.03F);
      var5.translate(0.0F, var4 * 0.0625F, 0.0F);
      Axis var24 = Axis.XP;
      Object[] var10008 = new Object[]{null, null, null, var2};
      var10008[2] = var4;
      var10008[1] = var10;
      var10008[0] = var6;
      var5.mulPose(var24.rotationDegrees(-this.i(var10008)));
      var5.translate(0.0F, -var4 * 0.0625F, 0.0F);
      var5.translate(0.0F, -0.03F, 0.03F);
   }

   private float Q(Object[] var1) {
      long var2 = (Long)var1[2];
      int var4 = (Integer)var1[0];
      boolean var5 = (Boolean)var1[1];
      var2 = a ^ var2;

      long var10000;
      long var10001;
      label17: {
         try {
            var10000 = System.currentTimeMillis();
            if (var5) {
               var10001 = b<"c">(10541, 8925311460292617855L ^ var2);
               break label17;
            }
         } catch (Pl var9) {
            throw c<"Ü">(var9, 7123159639453617009L, var2);
         }

         var10001 = b<"c">(19724, 8248370028279202396L ^ var2);
      }

      long var6 = var10000 / var10001 % b<"c">(28001, 4785522966586139186L ^ var2);
      float var8 = (var4 + 1.0F) / 16.0F;
      return (float)Math.sin(Math.toRadians(var8 * 360.0F - (float)var6)) * 1.5F;
   }

   private float i(Object[] var1) {
      float var2 = (Float)var1[3];
      int var3 = (Integer)var1[2];
      B_ var4 = (B_)var1[0];
      long var5 = (Long)var1[1];
      var5 = a ^ var5;
      long var7 = var5 ^ 2093175712752L;

      try {
         if (var3 == a<"w">(23987, 2038461010761876738L ^ var5)) {
            int var10003 = var3 - 1;
            Object[] var10006 = new Object[]{null, null, null, var2};
            var10006[2] = var10003;
            var10006[1] = var7;
            var10006[0] = var4;
            return this.i(var10006);
         }
      } catch (Pl var12) {
         throw c<"Ü">(var12, 8344201201450048103L, var5);
      }

      vE var9 = var4.Q(new Object[]{var3}).U(new Object[]{var2});
      vE var10 = var4.Q(new Object[]{var3 + 1}).U(new Object[]{var2});
      vE var11 = var10.e(new Object[]{var9});
      return (float)Math.toDegrees(Math.atan2(var11.z, var11.B)) + 180.0F;
   }

   private void V(Object[] var1) {
      WS var6 = (WS)var1[5];
      WS var7 = (WS)var1[4];
      VertexConsumer var5 = (VertexConsumer)var1[0];
      int var4 = (Integer)var1[1];
      WS var9 = (WS)var1[2];
      long var2 = (Long)var1[6];
      WS var8 = (WS)var1[3];
      var2 = a ^ var2;
      long var10 = var2 ^ 129276494477312L;
      long var12 = var2 ^ 42859386203577L;
      vE var14 = this.J(new Object[]{var10, var9, var8, var7});
      Object[] var10007 = new Object[]{null, var5, var9, var14, var4};
      var10007[0] = var12;
      this.P(var10007);
      var10007 = new Object[]{null, var5, var8, var14, var4};
      var10007[0] = var12;
      this.P(var10007);
      var10007 = new Object[]{null, var5, var7, var14, var4};
      var10007[0] = var12;
      this.P(var10007);
      var10007 = new Object[]{null, var5, var6, var14, var4};
      var10007[0] = var12;
      this.P(var10007);
   }

   private vE J(Object[] var1) {
      WS var2 = (WS)var1[3];
      WS var4 = (WS)var1[1];
      WS var3 = (WS)var1[2];
      long var5 = (Long)var1[0];
      var5 = a ^ var5;
      long var7 = var5 ^ 36681553039761L;
      long var9 = var5 ^ 33265677147966L;
      vE var11 = this.h(new Object[]{var4, this.l[0]});
      vE var12 = this.h(new Object[]{var3, this.l[1]});
      vE var13 = this.h(new Object[]{var2, this.l[2]});
      var12.e(new Object[]{var11});
      var13.e(new Object[]{var11});
      return var12.C(new Object[]{var7, var13}).h(new Object[]{var9});
   }

   private vE h(Object[] var1) {
      WS var2 = (WS)var1[0];
      vE var3 = (vE)var1[1];
      Vector4f var4 = var2.x.transform(this.J.set(var2.z, var2.H, var2.g, 1.0F));
      var3.z = var4.x;
      var3.B = var4.y;
      var3.y = var4.z;
      return var3;
   }

   private void P(Object[] var1) {
      vE var7 = (vE)var1[3];
      WS var6 = (WS)var1[2];
      long var4 = (Long)var1[0];
      var4 = a ^ var4;
      ((VertexConsumer)var1[1])
         .addVertex(var6.x, var6.z, var6.H, var6.g)
         .setColor(
            a<"w">(13401, 4137026635997615363L ^ var4),
            a<"w">(13401, 4137026635997615363L ^ var4),
            a<"w">(13401, 4137026635997615363L ^ var4),
            a<"w">(13401, 4137026635997615363L ^ var4)
         )
         .setUv(var6.R, var6.J)
         .setOverlay(OverlayTexture.NO_OVERLAY)
         .setLight((Integer)var1[4])
         .setNormal(var7.z, var7.B, var7.y);
   }

   static {
      a();
      long var11 = a ^ 95427617168541L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var19 = new long[7];
      int var16 = 0;
      String var17 = "^*\u0094\u009eê\u009côfzó&ø]ðî\u0084EæB¦I%.á²\u009f\u0088ïc<Z¦\u0000ÙXo:ÙÑ5";
      int var18 = "^*\u0094\u009eê\u009côfzó&ø]ðî\u0084EæB¦I%.á²\u009f\u0088ïc<Z¦\u0000ÙXo:ÙÑ5".length();
      byte var15 = 0;

      label41:
      while (true) {
         int var10001 = var15;
         var15 += 8;
         byte[] var20 = var17.substring(var10001, var15).getBytes("ISO-8859-1");
         long[] var25 = var19;
         var10001 = var16++;
         long var31 = (var20[0] & 255L) << 56
            | (var20[1] & 255L) << 48
            | (var20[2] & 255L) << 40
            | (var20[3] & 255L) << 32
            | (var20[4] & 255L) << 24
            | (var20[5] & 255L) << 16
            | (var20[6] & 255L) << 8
            | var20[7] & 255L;
         byte var34 = -1;

         while (true) {
            long var21 = var31;
            byte[] var23 = var13.doFinal(
               new byte[]{
                  (byte)(var21 >>> 56),
                  (byte)(var21 >>> 48),
                  (byte)(var21 >>> 40),
                  (byte)(var21 >>> 32),
                  (byte)(var21 >>> 24),
                  (byte)(var21 >>> 16),
                  (byte)(var21 >>> 8),
                  (byte)var21
               }
            );
            long var38 = (var23[0] & 255L) << 56
               | (var23[1] & 255L) << 48
               | (var23[2] & 255L) << 40
               | (var23[3] & 255L) << 32
               | (var23[4] & 255L) << 24
               | (var23[5] & 255L) << 16
               | (var23[6] & 255L) << 8
               | var23[7] & 255L;
            switch (var34) {
               case 0:
                  var25[var10001] = var38;
                  if (var15 >= var18) {
                     b = var19;
                     c = new ConcurrentHashMap();
                     h = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[3];
                     int var3 = 0;
                     String var4 = "ý\u0088h=(\nßb¿<V&'Ï}»BÆwÃ4ùá\u009a";
                     int var5 = "ý\u0088h=(\nßb¿<V&'Ï}»BÆwÃ4ùá\u009a".length();
                     byte var2 = 0;

                     do {
                        int var29 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var29, var2).getBytes("ISO-8859-1");
                        var29 = var3++;
                        long var8 = (var7[0] & 255L) << 56
                           | (var7[1] & 255L) << 48
                           | (var7[2] & 255L) << 40
                           | (var7[3] & 255L) << 32
                           | (var7[4] & 255L) << 24
                           | (var7[5] & 255L) << 16
                           | (var7[6] & 255L) << 8
                           | var7[7] & 255L;
                        byte[] var10 = var0.doFinal(
                           new byte[]{
                              (byte)(var8 >>> 56),
                              (byte)(var8 >>> 48),
                              (byte)(var8 >>> 40),
                              (byte)(var8 >>> 32),
                              (byte)(var8 >>> 24),
                              (byte)(var8 >>> 16),
                              (byte)(var8 >>> 8),
                              (byte)var8
                           }
                        );
                        var38 = (var10[0] & 255L) << 56
                           | (var10[1] & 255L) << 48
                           | (var10[2] & 255L) << 40
                           | (var10[3] & 255L) << 32
                           | (var10[4] & 255L) << 24
                           | (var10[5] & 255L) << 16
                           | (var10[6] & 255L) << 8
                           | var10[7] & 255L;
                        byte var37 = -1;
                        var6[var29] = var38;
                     } while (var2 < var5);

                     f = var6;
                     g = new ConcurrentHashMap();
                     return;
                  }
                  break;
               default:
                  var25[var10001] = var38;
                  if (var15 < var18) {
                     continue label41;
                  }

                  var17 = "È\u0007ê\u00158\u008c¬Nçp~\u0019¡1aU";
                  var18 = "È\u0007ê\u00158\u008c¬Nçp~\u0019¡1aU".length();
                  var15 = 0;
            }

            byte var28 = var15;
            var15 += 8;
            var20 = var17.substring(var28, var15).getBytes("ISO-8859-1");
            var25 = var19;
            var10001 = var16++;
            var31 = (var20[0] & 255L) << 56
               | (var20[1] & 255L) << 48
               | (var20[2] & 255L) << 40
               | (var20[3] & 255L) << 32
               | (var20[4] & 255L) << 24
               | (var20[5] & 255L) << 16
               | (var20[6] & 255L) << 8
               | var20[7] & 255L;
            var34 = 0;
         }
      }
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 11133;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = c.get(var14);
      if (var10000 != null) {
         return (Integer)var10000;
      }

      byte[] var4 = new byte[]{
         (byte)(var1 >>> 56),
         (byte)(var1 >>> 48),
         (byte)(var1 >>> 40),
         (byte)(var1 >>> 32),
         (byte)(var1 >>> 24),
         (byte)(var1 >>> 16),
         (byte)(var1 >>> 8),
         (byte)var1
      };
      long var5 = b[var3];
      byte[] var7 = new byte[]{
         (byte)(var5 >>> 56),
         (byte)(var5 >>> 48),
         (byte)(var5 >>> 40),
         (byte)(var5 >>> 32),
         (byte)(var5 >>> 24),
         (byte)(var5 >>> 16),
         (byte)(var5 >>> 8),
         (byte)var5
      };
      Long var8 = Thread.currentThread().threadId();
      Object[] var9 = (Object[])d.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            d.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/Go", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = c.putIfAbsent(var14, var17);
      if (var10000 == null) {
         var10000 = var17;
      }

      return (Integer)var10000;
   }

   private static int a(int var0, long var1, int var3, int var4, long var5) {
      if (var0 == var4 && var1 == var5) {
         return var3;
      } else {
         throw new IllegalArgumentException();
      }
   }

   private static int a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = a(var4, var5);
      var1.setTarget(MethodHandles.insertArguments("a", 0, var4, var5, var7));
      return var7;
   }

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/Go" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static long b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 11657;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = g.get(var14);
      if (var10000 != null) {
         return (Long)var10000;
      }

      byte[] var4 = new byte[]{
         (byte)(var1 >>> 56),
         (byte)(var1 >>> 48),
         (byte)(var1 >>> 40),
         (byte)(var1 >>> 32),
         (byte)(var1 >>> 24),
         (byte)(var1 >>> 16),
         (byte)(var1 >>> 8),
         (byte)var1
      };
      long var5 = f[var3];
      byte[] var7 = new byte[]{
         (byte)(var5 >>> 56),
         (byte)(var5 >>> 48),
         (byte)(var5 >>> 40),
         (byte)(var5 >>> 32),
         (byte)(var5 >>> 24),
         (byte)(var5 >>> 16),
         (byte)(var5 >>> 8),
         (byte)var5
      };
      Long var8 = Thread.currentThread().threadId();
      Object[] var9 = (Object[])h.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            h.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/Go", var15);
      }

      long var16 = (var10[0] & 255L) << 56
         | (var10[1] & 255L) << 48
         | (var10[2] & 255L) << 40
         | (var10[3] & 255L) << 32
         | (var10[4] & 255L) << 24
         | (var10[5] & 255L) << 16
         | (var10[6] & 255L) << 8
         | var10[7] & 255L;
      Long var17 = var16;
      var10000 = g.putIfAbsent(var14, var17);
      if (var10000 == null) {
         var10000 = var17;
      }

      return (Long)var10000;
   }

   private static long a(int var0, long var1, long var3, int var5, long var6) {
      if (var0 == var5 && var1 == var6) {
         return var3;
      } else {
         throw new IllegalArgumentException();
      }
   }

   private static long b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      long var7 = b(var4, var5);
      var1.setTarget(MethodHandles.insertArguments("a", 0, var4, var5, var7));
      return var7;
   }

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/Go" + " : " + var1 + " : " + var2.toString(), var5);
      }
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
         case 0 -> 29;
         case 1 -> 1;
         case 2 -> 39;
         case 3 -> 6;
         case 4 -> 62;
         case 5 -> 14;
         case 6 -> 56;
         case 7 -> 28;
         case 8 -> 36;
         case 9 -> 33;
         case 10 -> 5;
         case 11 -> 15;
         case 12 -> 11;
         case 13 -> 16;
         case 14 -> 47;
         case 15 -> 27;
         case 16 -> 8;
         case 17 -> 2;
         case 18 -> 55;
         case 19 -> 59;
         case 20 -> 40;
         case 21 -> 43;
         case 22 -> 22;
         case 23 -> 44;
         case 24 -> 34;
         case 25 -> 49;
         case 26 -> 45;
         case 27 -> 48;
         case 28 -> 58;
         case 29 -> 10;
         case 30 -> 54;
         case 31 -> 32;
         case 32 -> 57;
         case 33 -> 20;
         case 34 -> 4;
         case 35 -> 30;
         case 36 -> 38;
         case 37 -> 51;
         case 38 -> 41;
         case 39 -> 50;
         case 40 -> 25;
         case 41 -> 37;
         case 42 -> 12;
         case 43 -> 42;
         case 44 -> 52;
         case 45 -> 60;
         case 46 -> 46;
         case 47 -> 3;
         case 48 -> 13;
         case 49 -> 24;
         case 50 -> 18;
         case 51 -> 0;
         case 52 -> 61;
         case 53 -> 9;
         case 54 -> 23;
         case 55 -> 35;
         case 56 -> 53;
         case 57 -> 19;
         case 58 -> 17;
         case 59 -> 31;
         case 60 -> 63;
         case 61 -> 26;
         case 62 -> 7;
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

      j[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      i[0] = "\\!LN";
      i[1] = int.class;
      j[1] = "java/lang/Integer";
      i[2] = "@a7i";
      i[3] = "@F)\n";
      i[4] = ">7cb(~58r-Ip>3vw";
      i[5] = "i]77zO8F+VF(%X4fgW*]+V";
      i[6] = "C\u0010l?\u0007`\u001c\u0014,8=mzQ)aMxC\u0011icG\u0004@UtrA=\u0000\u0015vx=";
      i[7] = "\u0000\u001f%|\u007fiQ\u00049\u001dS\u000eL\u001a&-bqC\u001f9\u001d";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = i[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(j[var4], false, Go.class.getClassLoader());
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
            var12 = b(328537940821399L, 0L);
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
            var23 = b(328537940821399L, 0L);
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
            var23 = b(328537940821399L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 218 && var8 != 181 && var8 != 202 && var8 != 198) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)i[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 195) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 220) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)i[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 218) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 181) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 202) {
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
         throw new RuntimeException("a/Go" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
