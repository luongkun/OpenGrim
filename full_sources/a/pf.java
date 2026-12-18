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
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.EntityModelSet;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.resources.model.EquipmentAssetManager;
import net.minecraft.client.resources.model.EquipmentClientInfo;
import net.minecraft.client.resources.model.EquipmentClientInfo.LayerType;
import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.equipment.Equippable;

public class pf implements MP {
   private final HumanoidModel<AvatarRenderState> o;
   private final EquipmentAssetManager z;
   private final Go w;
   private static int[] m;
   private static final long a = odd.rd(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[13];
   private static final String[] c = new String[13];

   public pf(EntityModelSet param1, EquipmentAssetManager param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/pf.a J
      // 03: ldc2_w 32185628306710
      // 06: lxor
      // 07: lstore 3
      // 08: aload 0
      // 09: invokespecial java/lang/Object.<init> ()V
      // 0c: aload 0
      // 0d: new a/Go
      // 10: dup
      // 11: invokespecial a/Go.<init> ()V
      // 14: putfield a/pf.w La/Go;
      // 17: aload 0
      // 18: new net/minecraft/client/model/player/PlayerCapeModel
      // 1b: dup
      // 1c: aload 1
      // 1d: getstatic net/minecraft/client/model/geom/ModelLayers.PLAYER_CAPE Lnet/minecraft/client/model/geom/ModelLayerLocation;
      // 20: invokevirtual net/minecraft/client/model/geom/EntityModelSet.bakeLayer (Lnet/minecraft/client/model/geom/ModelLayerLocation;)Lnet/minecraft/client/model/geom/ModelPart;
      // 23: invokespecial net/minecraft/client/model/player/PlayerCapeModel.<init> (Lnet/minecraft/client/model/geom/ModelPart;)V
      // 26: putfield a/pf.o Lnet/minecraft/client/model/HumanoidModel;
      // 29: ldc2_w -5459501477653286015
      // 2c: lload 3
      // 2d: invokedynamic ª (JJ)[I bsm=a/pf.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32: aload 0
      // 33: aload 2
      // 34: putfield a/pf.z Lnet/minecraft/client/resources/model/EquipmentAssetManager;
      // 37: astore 5
      // 39: aload 5
      // 3b: ifnonnull 6f
      // 3e: ldc2_w -5459699650601113741
      // 41: lload 3
      // 42: invokedynamic ª (JJ)Z bsm=a/pf.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47: ifeq 65
      // 4a: goto 57
      // 4d: ldc2_w -5459733766425109683
      // 50: lload 3
      // 51: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/pf.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 56: athrow
      // 57: bipush 0
      // 58: goto 66
      // 5b: ldc2_w -5459733766425109683
      // 5e: lload 3
      // 5f: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/pf.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 64: athrow
      // 65: bipush 1
      // 66: ldc2_w -5459627360303755307
      // 69: lload 3
      // 6a: invokedynamic ª (ZJJ)V bsm=a/pf.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6f: return
      // try (26 -> 32): 33 a/Pl
      // try (28 -> 39): 39 a/Pl
   }

   @Override
   public Fd I() {
      return Fd.b;
   }

   @Override
   public void x(dD param1, Fx param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/pf.a J
      // 03: ldc2_w 102799396558951
      // 06: lxor
      // 07: lstore 3
      // 08: lload 3
      // 09: dup2
      // 0a: ldc2_w 105439891275425
      // 0d: lxor
      // 0e: lstore 5
      // 10: pop2
      // 11: ldc2_w 4704771153748788976
      // 14: lload 3
      // 15: invokedynamic ª (JJ)[I bsm=a/pf.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a: astore 7
      // 1c: aload 1
      // 1d: invokevirtual a/dD.wO ()Lnet/minecraft/client/player/AbstractClientPlayer;
      // 20: invokestatic a/GC.X (Lnet/minecraft/client/player/AbstractClientPlayer;)Z
      // 23: ifne 31
      // 26: return
      // 27: ldc2_w 4704679601970114108
      // 2a: lload 3
      // 2b: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/pf.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30: athrow
      // 31: aload 0
      // 32: aload 2
      // 33: bipush 1
      // 34: anewarray 4
      // 37: dup_x1
      // 38: swap
      // 39: bipush 0
      // 3a: swap
      // 3b: aastore
      // 3c: invokevirtual a/pf.o ([Ljava/lang/Object;)Lnet/minecraft/resources/Identifier;
      // 3f: astore 8
      // 41: aload 7
      // 43: ifnull 8e
      // 46: aload 8
      // 48: ifnonnull 63
      // 4b: goto 58
      // 4e: ldc2_w 4704679601970114108
      // 51: lload 3
      // 52: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/pf.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57: athrow
      // 58: return
      // 59: ldc2_w 4704679601970114108
      // 5c: lload 3
      // 5d: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/pf.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 62: athrow
      // 63: aload 0
      // 64: aload 1
      // 65: aload 8
      // 67: invokestatic a/GC.r ()Z
      // 6a: lload 5
      // 6c: bipush 4
      // 6d: anewarray 4
      // 70: dup_x2
      // 71: dup_x2
      // 72: pop
      // 73: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 76: bipush 3
      // 77: swap
      // 78: aastore
      // 79: dup_x1
      // 7a: swap
      // 7b: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 7e: bipush 2
      // 7f: swap
      // 80: aastore
      // 81: dup_x1
      // 82: swap
      // 83: bipush 1
      // 84: swap
      // 85: aastore
      // 86: dup_x1
      // 87: swap
      // 88: bipush 0
      // 89: swap
      // 8a: aastore
      // 8b: invokevirtual a/pf.Y ([Ljava/lang/Object;)V
      // 8e: return
      // try (14 -> 19): 19 a/Pl
      // try (34 -> 38): 39 a/Pl
      // try (36 -> 44): 44 a/Pl
   }

   public void Z(dD var1, Identifier var2, boolean var3) {
      long var4 = a ^ 18456100598102L;
      long var6 = var4 ^ 20144999995280L;

      try {
         if (var2 != null) {
            Object[] var10006 = new Object[]{null, null, null, var6};
            var10006[2] = var3;
            var10006[1] = var2;
            var10006[0] = var1;
            this.Y(var10006);
         }
      } catch (Pl var8) {
         throw a<"ª">(var8, 7528660250969655053L, var4);
      }
   }

   private Identifier o(Object[] var1) {
      return xP.P.O((Fx)var1[0]);
   }

   private void Y(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 0
      // 003: aaload
      // 004: checkcast a/dD
      // 007: astore 6
      // 009: dup
      // 00a: bipush 3
      // 00b: aaload
      // 00c: checkcast java/lang/Long
      // 00f: invokevirtual java/lang/Long.longValue ()J
      // 012: lstore 2
      // 013: dup
      // 014: bipush 1
      // 015: aaload
      // 016: checkcast net/minecraft/resources/Identifier
      // 019: astore 5
      // 01b: dup
      // 01c: bipush 2
      // 01d: aaload
      // 01e: checkcast java/lang/Boolean
      // 021: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 024: istore 4
      // 026: pop
      // 027: getstatic a/pf.a J
      // 02a: lload 2
      // 02b: lxor
      // 02c: lstore 2
      // 02d: lload 2
      // 02e: dup2
      // 02f: ldc2_w 121462166359559
      // 032: lxor
      // 033: lstore 7
      // 035: pop2
      // 036: ldc2_w 7405255785957466494
      // 039: lload 2
      // 03a: invokedynamic ª (JJ)[I bsm=a/pf.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03f: aload 6
      // 041: invokevirtual a/dD.eP ()Lnet/minecraft/client/renderer/entity/state/AvatarRenderState;
      // 044: astore 10
      // 046: astore 9
      // 048: aload 10
      // 04a: aload 9
      // 04c: ifnull 071
      // 04f: getfield net/minecraft/client/renderer/entity/state/AvatarRenderState.isInvisible Z
      // 052: ifne 089
      // 055: goto 062
      // 058: ldc2_w 7405067477146749362
      // 05b: lload 2
      // 05c: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/pf.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 061: athrow
      // 062: aload 10
      // 064: goto 071
      // 067: ldc2_w 7405067477146749362
      // 06a: lload 2
      // 06b: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/pf.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 070: athrow
      // 071: getfield net/minecraft/client/renderer/entity/state/AvatarRenderState.showCape Z
      // 074: aload 9
      // 076: ifnull 0b1
      // 079: ifne 08a
      // 07c: goto 089
      // 07f: ldc2_w 7405067477146749362
      // 082: lload 2
      // 083: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/pf.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 088: athrow
      // 089: return
      // 08a: aload 0
      // 08b: aload 10
      // 08d: getfield net/minecraft/client/renderer/entity/state/AvatarRenderState.chestEquipment Lnet/minecraft/world/item/ItemStack;
      // 090: lload 7
      // 092: dup2_x1
      // 093: pop2
      // 094: getstatic net/minecraft/client/resources/model/EquipmentClientInfo$LayerType.WINGS Lnet/minecraft/client/resources/model/EquipmentClientInfo$LayerType;
      // 097: bipush 3
      // 098: anewarray 4
      // 09b: dup_x1
      // 09c: swap
      // 09d: bipush 2
      // 09e: swap
      // 09f: aastore
      // 0a0: dup_x1
      // 0a1: swap
      // 0a2: bipush 1
      // 0a3: swap
      // 0a4: aastore
      // 0a5: dup_x2
      // 0a6: dup_x2
      // 0a7: pop
      // 0a8: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0ab: bipush 0
      // 0ac: swap
      // 0ad: aastore
      // 0ae: invokevirtual a/pf.F ([Ljava/lang/Object;)Z
      // 0b1: ifeq 0b5
      // 0b4: return
      // 0b5: aload 6
      // 0b7: invokevirtual a/dD.YF ()Lcom/mojang/blaze3d/vertex/PoseStack;
      // 0ba: astore 11
      // 0bc: aload 11
      // 0be: invokevirtual com/mojang/blaze3d/vertex/PoseStack.pushPose ()V
      // 0c1: aload 0
      // 0c2: aload 10
      // 0c4: getfield net/minecraft/client/renderer/entity/state/AvatarRenderState.chestEquipment Lnet/minecraft/world/item/ItemStack;
      // 0c7: lload 7
      // 0c9: dup2_x1
      // 0ca: pop2
      // 0cb: getstatic net/minecraft/client/resources/model/EquipmentClientInfo$LayerType.HUMANOID Lnet/minecraft/client/resources/model/EquipmentClientInfo$LayerType;
      // 0ce: bipush 3
      // 0cf: anewarray 4
      // 0d2: dup_x1
      // 0d3: swap
      // 0d4: bipush 2
      // 0d5: swap
      // 0d6: aastore
      // 0d7: dup_x1
      // 0d8: swap
      // 0d9: bipush 1
      // 0da: swap
      // 0db: aastore
      // 0dc: dup_x2
      // 0dd: dup_x2
      // 0de: pop
      // 0df: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0e2: bipush 0
      // 0e3: swap
      // 0e4: aastore
      // 0e5: invokevirtual a/pf.F ([Ljava/lang/Object;)Z
      // 0e8: lload 2
      // 0e9: lconst_1
      // 0ea: lcmp
      // 0eb: ifle 11c
      // 0ee: aload 9
      // 0f0: ifnull 11c
      // 0f3: ifeq 11a
      // 0f6: goto 103
      // 0f9: ldc2_w 7405067477146749362
      // 0fc: lload 2
      // 0fd: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/pf.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 102: athrow
      // 103: aload 11
      // 105: fconst_0
      // 106: ldc -0.053125
      // 108: ldc 0.06875
      // 10a: invokevirtual com/mojang/blaze3d/vertex/PoseStack.translate (FFF)V
      // 10d: goto 11a
      // 110: ldc2_w 7405067477146749362
      // 113: lload 2
      // 114: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/pf.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 119: athrow
      // 11a: iload 4
      // 11c: aload 9
      // 11e: ifnull 15f
      // 121: ifeq 162
      // 124: goto 131
      // 127: ldc2_w 7405067477146749362
      // 12a: lload 2
      // 12b: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/pf.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 130: athrow
      // 131: aload 0
      // 132: getfield a/pf.w La/Go;
      // 135: aload 11
      // 137: aload 6
      // 139: invokevirtual a/dD.QW ()Lnet/minecraft/client/renderer/SubmitNodeCollector;
      // 13c: aload 6
      // 13e: invokevirtual a/dD.fk ()I
      // 141: aload 10
      // 143: aload 6
      // 145: invokevirtual a/dD.wO ()Lnet/minecraft/client/player/AbstractClientPlayer;
      // 148: aload 6
      // 14a: invokevirtual a/dD.Iw ()Lnet/minecraft/client/model/player/PlayerModel;
      // 14d: aload 5
      // 14f: invokevirtual a/Go.o (Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;ILnet/minecraft/client/renderer/entity/state/AvatarRenderState;Lnet/minecraft/client/player/AbstractClientPlayer;Lnet/minecraft/client/model/player/PlayerModel;Lnet/minecraft/resources/Identifier;)Z
      // 152: goto 15f
      // 155: ldc2_w 7405067477146749362
      // 158: lload 2
      // 159: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/pf.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15e: athrow
      // 15f: ifne 194
      // 162: aload 6
      // 164: invokevirtual a/dD.QW ()Lnet/minecraft/client/renderer/SubmitNodeCollector;
      // 167: aload 0
      // 168: getfield a/pf.o Lnet/minecraft/client/model/HumanoidModel;
      // 16b: aload 10
      // 16d: aload 11
      // 16f: aload 5
      // 171: invokestatic net/minecraft/client/renderer/rendertype/RenderTypes.entitySolid (Lnet/minecraft/resources/Identifier;)Lnet/minecraft/client/renderer/rendertype/RenderType;
      // 174: aload 6
      // 176: invokevirtual a/dD.fk ()I
      // 179: getstatic net/minecraft/client/renderer/texture/OverlayTexture.NO_OVERLAY I
      // 17c: aload 10
      // 17e: getfield net/minecraft/client/renderer/entity/state/AvatarRenderState.outlineColor I
      // 181: aconst_null
      // 182: invokeinterface net/minecraft/client/renderer/SubmitNodeCollector.submitModel (Lnet/minecraft/client/model/Model;Ljava/lang/Object;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/rendertype/RenderType;IIILnet/minecraft/client/renderer/feature/ModelFeatureRenderer$CrumblingOverlay;)V 9
      // 187: goto 194
      // 18a: ldc2_w 7405067477146749362
      // 18d: lload 2
      // 18e: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/pf.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 193: athrow
      // 194: aload 11
      // 196: invokevirtual com/mojang/blaze3d/vertex/PoseStack.popPose ()V
      // 199: return
      // try (41 -> 46): 47 a/Pl
      // try (44 -> 52): 53 a/Pl
      // try (57 -> 61): 62 a/Pl
      // try (99 -> 135): 136 a/Pl
      // try (134 -> 145): 146 a/Pl
      // try (151 -> 154): 155 a/Pl
      // try (153 -> 173): 174 a/Pl
      // try (178 -> 194): 195 a/Pl
   }

   private boolean F(Object[] var1) {
      long var4 = (Long)var1[0];
      var4 = a ^ var4;
      int[] var10000 = a<"ª">(8209083496404596310L, var4);
      Equippable var7 = (Equippable)((ItemStack)var1[1]).get(DataComponents.EQUIPPABLE);
      int[] var6 = var10000;

      label72: {
         label52: {
            try {
               var13 = var7;
               if (var6 == null) {
                  break label52;
               }

               if (var7 == null) {
                  return false;
               }
            } catch (Pl var11) {
               throw a<"ª">(var11, 8209024964870823578L, var4);
            }

            var13 = var7;
         }

         try {
            boolean var14 = var13.assetId().isEmpty();
            if (var6 == null) {
               return var14;
            }

            if (!var14) {
               break label72;
            }
         } catch (Pl var10) {
            throw a<"ª">(var10, 8209024964870823578L, var4);
         }

         return false;
      }

      EquipmentClientInfo var8 = this.z.get((ResourceKey)var7.assetId().get());

      try {
         boolean var15 = var8.getLayers((LayerType)var1[2]).isEmpty();
         if (var6 == null) {
            return var15;
         }

         if (!var15) {
            return true;
         }
      } catch (Pl var9) {
         throw a<"ª">(var9, 8209024964870823578L, var4);
      }

      return false;
   }

   public static void v(int[] var0) {
      m = var0;
   }

   public static int[] y() {
      return m;
   }

   static {
      long var0 = a ^ 8550572402758L;
      a();
      if (a<"ª">(3561202541660534481L, var0) == null) {
         a<"ª">(new int[2], 3560696446627574498L, var0);
      }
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
         case 0 -> 32;
         case 1 -> 23;
         case 2 -> 16;
         case 3 -> 6;
         case 4 -> 47;
         case 5 -> 42;
         case 6 -> 0;
         case 7 -> 12;
         case 8 -> 22;
         case 9 -> 49;
         case 10 -> 50;
         case 11 -> 38;
         case 12 -> 19;
         case 13 -> 53;
         case 14 -> 31;
         case 15 -> 41;
         case 16 -> 11;
         case 17 -> 15;
         case 18 -> 62;
         case 19 -> 3;
         case 20 -> 61;
         case 21 -> 34;
         case 22 -> 24;
         case 23 -> 26;
         case 24 -> 8;
         case 25 -> 45;
         case 26 -> 5;
         case 27 -> 59;
         case 28 -> 10;
         case 29 -> 20;
         case 30 -> 27;
         case 31 -> 63;
         case 32 -> 14;
         case 33 -> 29;
         case 34 -> 52;
         case 35 -> 1;
         case 36 -> 2;
         case 37 -> 37;
         case 38 -> 28;
         case 39 -> 36;
         case 40 -> 56;
         case 41 -> 4;
         case 42 -> 48;
         case 43 -> 9;
         case 44 -> 13;
         case 45 -> 17;
         case 46 -> 18;
         case 47 -> 60;
         case 48 -> 40;
         case 49 -> 21;
         case 50 -> 35;
         case 51 -> 46;
         case 52 -> 57;
         case 53 -> 43;
         case 54 -> 25;
         case 55 -> 7;
         case 56 -> 44;
         case 57 -> 51;
         case 58 -> 58;
         case 59 -> 33;
         case 60 -> 55;
         case 61 -> 54;
         case 62 -> 30;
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
      b[0] = "\u001e!x.";
      b[1] = "P8";
      b[2] = "|3JX";
      b[3] = "W_";
      b[4] = void.class;
      c[4] = "java/lang/Void";
      b[5] = "lxj\u0000";
      b[6] = boolean.class;
      c[6] = "java/lang/Boolean";
      b[7] = "\u001abSX9A\u0011mB\u0017XO\u001afFM";
      b[8] = "\u000e<M2\\,^;ZRUB\f:\u0000*\u0006\u007f[0E\"<{ZhEh\u0001,P-MR";
      b[9] = "\u0001\u0004+_sY\\\u001an\u000f\u001aw:Ck\u0011 AB\u001f+\\$>";
      b[10] = "]\u0013B\u0005\u00074\u0000\r\u0007Un+fT\u0002KT,\u001e\bB\u0006PS]RDFT*\nT\u0013Qn";
      b[11] = "\u0014\u007fQ\u001b\u000fvDxF{\u001e\u0018\u0015uCE\u0013qKdG\u001ao";
      b[12] = "\r:97ic]=.Ww\r\f0+iudR!/6\t6\fi5mpa\n>\"W";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, pf.class.getClassLoader());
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
            var12 = b(519286373521478L, 0L);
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
            var23 = b(519286373521478L, 0L);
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
            var23 = b(519286373521478L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'q' && var8 != 'S' && var8 != 'k' && var8 != 'j') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'a') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 170) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'q') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'S') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'k') {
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
         throw new RuntimeException("a/pf" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
