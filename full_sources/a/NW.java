package a;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.vertex.PoseStack;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.AbstractMap.SimpleImmutableEntry;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.client.model.Model;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.texture.AbstractTexture;
import net.minecraft.world.entity.Entity;
import org.jspecify.annotations.Nullable;

public class NW {
   private static final SubmitNodeCollector W;
   private static final SubmitNodeCollector j;
   private static final Map<Entity, EntityRenderState> m;
   private static long S;
   private static int t;
   private static Ki A;
   private static final long a = odd.et(MethodHandles.lookup().lookupClass());
   private static final String b;
   private static final long c;
   private static final long d;
   private static final Object[] e = new Object[14];
   private static final String[] f = new String[14];

   public static void X(Runnable var0) {
      t++;

      try {
         var0.run();
      } finally {
         t--;
      }
   }

   public static boolean K() {
      long var0 = a ^ 57441753509472L;
      int var2 = a<"£">(-6145029637200024129L, var0);

      try {
         if (var2 == 0) {
            return (boolean)t;
         }

         if (t > 0) {
            return true;
         }
      } catch (Pl var3) {
         throw a<"£">(var3, -6144758905466706408L, var0);
      }

      return false;
   }

   public static C0J A(Entity var0, float var1) {
      return new JF(var0, var1, Wk.z(C02.h()));
   }

   public static AvatarRenderState L(PlayerModel param0, AbstractClientPlayer param1, float param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/NW.a J
      // 03: ldc2_w 116114048523304
      // 06: lxor
      // 07: lstore 3
      // 08: getstatic a/V3.p Lnet/minecraft/client/Minecraft;
      // 0b: invokevirtual net/minecraft/client/Minecraft.getEntityRenderDispatcher ()Lnet/minecraft/client/renderer/entity/EntityRenderDispatcher;
      // 0e: aload 1
      // 0f: invokevirtual net/minecraft/client/renderer/entity/EntityRenderDispatcher.getPlayerRenderer (Lnet/minecraft/client/player/AbstractClientPlayer;)Lnet/minecraft/client/renderer/entity/player/AvatarRenderer;
      // 12: astore 6
      // 14: ldc2_w 1796977751840546807
      // 17: lload 3
      // 18: invokedynamic £ (JJ)I bsm=a/NW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d: new net/minecraft/client/renderer/entity/state/AvatarRenderState
      // 20: dup
      // 21: invokespecial net/minecraft/client/renderer/entity/state/AvatarRenderState.<init> ()V
      // 24: astore 7
      // 26: aload 6
      // 28: aload 1
      // 29: aload 7
      // 2b: fload 2
      // 2c: invokevirtual net/minecraft/client/renderer/entity/player/AvatarRenderer.extractRenderState (Lnet/minecraft/world/entity/Avatar;Lnet/minecraft/client/renderer/entity/state/AvatarRenderState;F)V
      // 2f: aload 1
      // 30: getfield net/minecraft/client/player/AbstractClientPlayer.walkAnimation Lnet/minecraft/world/entity/WalkAnimationState;
      // 33: checkcast net/minecraft/world/entity/WalkAnimationState
      // 36: astore 8
      // 38: istore 5
      // 3a: aload 7
      // 3c: aload 1
      // 3d: getfield net/minecraft/client/player/AbstractClientPlayer.walkAnimation Lnet/minecraft/world/entity/WalkAnimationState;
      // 40: invokevirtual net/minecraft/world/entity/WalkAnimationState.speed ()F
      // 43: putfield net/minecraft/client/renderer/entity/state/AvatarRenderState.walkAnimationSpeed F
      // 46: aload 7
      // 48: aload 8
      // 4a: getfield net/minecraft/world/entity/WalkAnimationState.position F
      // 4d: putfield net/minecraft/client/renderer/entity/state/AvatarRenderState.walkAnimationPos F
      // 50: aload 0
      // 51: aload 7
      // 53: invokevirtual net/minecraft/client/model/player/PlayerModel.setupAnim (Lnet/minecraft/client/renderer/entity/state/AvatarRenderState;)V
      // 56: aload 7
      // 58: iload 5
      // 5a: ifne 8e
      // 5d: ldc2_w 1797309928545961092
      // 60: lload 3
      // 61: invokedynamic £ (JJ)Z bsm=a/NW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 66: ifeq 84
      // 69: goto 76
      // 6c: ldc2_w 1797274832903115856
      // 6f: lload 3
      // 70: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/NW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 75: athrow
      // 76: bipush 0
      // 77: goto 85
      // 7a: ldc2_w 1797274832903115856
      // 7d: lload 3
      // 7e: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/NW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 83: athrow
      // 84: bipush 1
      // 85: ldc2_w 1797065507388713801
      // 88: lload 3
      // 89: invokedynamic £ (ZJJ)V bsm=a/NW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8e: areturn
      // try (26 -> 45): 46 a/Pl
      // try (41 -> 52): 52 a/Pl
   }

   public static void h(RenderPipeline param0, Model<?> param1, PoseStack param2, AbstractTexture param3, int param4, int param5, int param6) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/NW.a J
      // 003: ldc2_w 7538011866473
      // 006: lxor
      // 007: lstore 7
      // 009: lload 7
      // 00b: dup2
      // 00c: ldc2_w 14685318745932
      // 00f: lxor
      // 010: lstore 9
      // 012: pop2
      // 013: ldc2_w -9101410911055984970
      // 016: lload 7
      // 018: invokedynamic £ (JJ)I bsm=a/NW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01d: getstatic com/mojang/blaze3d/vertex/DefaultVertexFormat.POSITION_TEX Lcom/mojang/blaze3d/vertex/VertexFormat;
      // 020: invokevirtual com/mojang/blaze3d/vertex/VertexFormat.getVertexSize ()I
      // 023: getstatic a/NW.c J
      // 026: l2i
      // 027: imul
      // 028: invokestatic a/s9.B (I)La/ir;
      // 02b: astore 12
      // 02d: istore 11
      // 02f: new com/mojang/blaze3d/vertex/BufferBuilder
      // 032: dup
      // 033: aload 12
      // 035: invokevirtual a/ir.j ()Lcom/mojang/blaze3d/vertex/ByteBufferBuilder;
      // 038: getstatic com/mojang/blaze3d/PrimitiveTopology.QUADS Lcom/mojang/blaze3d/PrimitiveTopology;
      // 03b: getstatic com/mojang/blaze3d/vertex/DefaultVertexFormat.POSITION_TEX Lcom/mojang/blaze3d/vertex/VertexFormat;
      // 03e: invokespecial com/mojang/blaze3d/vertex/BufferBuilder.<init> (Lcom/mojang/blaze3d/vertex/ByteBufferBuilder;Lcom/mojang/blaze3d/PrimitiveTopology;Lcom/mojang/blaze3d/vertex/VertexFormat;)V
      // 041: astore 13
      // 043: aload 1
      // 044: aload 2
      // 045: aload 13
      // 047: iload 4
      // 049: iload 5
      // 04b: iload 6
      // 04d: invokevirtual net/minecraft/client/model/Model.renderToBuffer (Lcom/mojang/blaze3d/vertex/PoseStack;Lcom/mojang/blaze3d/vertex/VertexConsumer;III)V
      // 050: aload 13
      // 052: invokevirtual com/mojang/blaze3d/vertex/BufferBuilder.build ()Lcom/mojang/blaze3d/vertex/MeshData;
      // 055: astore 14
      // 057: aload 14
      // 059: iload 11
      // 05b: ifeq 08d
      // 05e: ifnull 08b
      // 061: goto 06f
      // 064: ldc2_w -9101672928031273711
      // 067: lload 7
      // 069: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/NW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06e: athrow
      // 06f: aload 0
      // 070: aload 14
      // 072: aload 3
      // 073: lload 9
      // 075: invokedynamic accept (Lnet/minecraft/client/renderer/texture/AbstractTexture;J)Ljava/util/function/Consumer; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)V, a/NW.lambda$renderModel$0 (Lnet/minecraft/client/renderer/texture/AbstractTexture;JLcom/mojang/blaze3d/systems/RenderPass;)V, (Lcom/mojang/blaze3d/systems/RenderPass;)V ]
      // 07a: invokestatic a/C.i (Lcom/mojang/blaze3d/pipeline/RenderPipeline;Lcom/mojang/blaze3d/vertex/MeshData;Ljava/util/function/Consumer;)V
      // 07d: goto 08b
      // 080: ldc2_w -9101672928031273711
      // 083: lload 7
      // 085: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/NW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08a: athrow
      // 08b: aload 14
      // 08d: iload 11
      // 08f: ifeq 0a5
      // 092: ifnull 0d9
      // 095: goto 0a3
      // 098: ldc2_w -9101672928031273711
      // 09b: lload 7
      // 09d: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/NW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a2: athrow
      // 0a3: aload 14
      // 0a5: invokevirtual com/mojang/blaze3d/vertex/MeshData.close ()V
      // 0a8: goto 0d9
      // 0ab: astore 15
      // 0ad: iload 11
      // 0af: ifeq 0ca
      // 0b2: aload 14
      // 0b4: ifnull 0d6
      // 0b7: goto 0c5
      // 0ba: ldc2_w -9101672928031273711
      // 0bd: lload 7
      // 0bf: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/NW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c4: athrow
      // 0c5: aload 14
      // 0c7: invokevirtual com/mojang/blaze3d/vertex/MeshData.close ()V
      // 0ca: goto 0d6
      // 0cd: astore 16
      // 0cf: aload 15
      // 0d1: aload 16
      // 0d3: invokevirtual java/lang/Throwable.addSuppressed (Ljava/lang/Throwable;)V
      // 0d6: aload 15
      // 0d8: athrow
      // 0d9: aload 12
      // 0db: iload 11
      // 0dd: ifeq 0f3
      // 0e0: ifnull 127
      // 0e3: goto 0f1
      // 0e6: ldc2_w -9101672928031273711
      // 0e9: lload 7
      // 0eb: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/NW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f0: athrow
      // 0f1: aload 12
      // 0f3: invokevirtual a/ir.close ()V
      // 0f6: goto 127
      // 0f9: astore 13
      // 0fb: iload 11
      // 0fd: ifeq 118
      // 100: aload 12
      // 102: ifnull 124
      // 105: goto 113
      // 108: ldc2_w -9101672928031273711
      // 10b: lload 7
      // 10d: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/NW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 112: athrow
      // 113: aload 12
      // 115: invokevirtual a/ir.close ()V
      // 118: goto 124
      // 11b: astore 14
      // 11d: aload 13
      // 11f: aload 14
      // 121: invokevirtual java/lang/Throwable.addSuppressed (Ljava/lang/Throwable;)V
      // 124: aload 13
      // 126: athrow
      // 127: ldc2_w -9101708212673225275
      // 12a: lload 7
      // 12c: invokedynamic £ (JJ)Z bsm=a/NW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 131: ifeq 151
      // 134: iinc 11 1
      // 137: iload 11
      // 139: ldc2_w -9101265213242400504
      // 13c: lload 7
      // 13e: invokedynamic £ (IJJ)V bsm=a/NW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 143: goto 151
      // 146: ldc2_w -9101672928031273711
      // 149: lload 7
      // 14b: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/NW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 150: athrow
      // 151: return
      // try (42 -> 54): 55 java/lang/Throwable
      // try (39 -> 43): 44 java/lang/Throwable
      // try (39 -> 59): 71 java/lang/Throwable
      // try (72 -> 76): 77 java/lang/Throwable
      // try (60 -> 63): 64 java/lang/Throwable
      // try (81 -> 83): 84 java/lang/Throwable
      // try (21 -> 90): 102 java/lang/Throwable
      // try (103 -> 107): 108 java/lang/Throwable
      // try (90 -> 94): 95 java/lang/Throwable
      // try (112 -> 114): 115 java/lang/Throwable
      // try (121 -> 130): 131 java/lang/Throwable
   }

   public static void m(List<EntityRenderState> param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/NW.a J
      // 03: ldc2_w 91581248532756
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -735178079363091765
      // 0b: lload 1
      // 0c: invokedynamic £ (JJ)I bsm=a/NW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: getstatic a/NW.m Ljava/util/Map;
      // 14: invokeinterface java/util/Map.clear ()V 1
      // 19: istore 3
      // 1a: bipush 0
      // 1b: istore 4
      // 1d: iload 4
      // 1f: aload 0
      // 20: invokeinterface java/util/List.size ()I 1
      // 25: if_icmpge 77
      // 28: iload 3
      // 29: ifeq 87
      // 2c: aload 0
      // 2d: iload 4
      // 2f: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 34: checkcast net/minecraft/client/renderer/entity/state/EntityRenderState
      // 37: astore 5
      // 39: iload 3
      // 3a: aload 5
      // 3c: invokestatic a/Dr.H (Ljava/lang/Object;)Lnet/minecraft/world/entity/Entity;
      // 3f: astore 6
      // 41: ifeq 73
      // 44: aload 6
      // 46: ifnull 70
      // 49: goto 56
      // 4c: ldc2_w -734921130449274516
      // 4f: lload 1
      // 50: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/NW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55: athrow
      // 56: getstatic a/NW.m Ljava/util/Map;
      // 59: aload 6
      // 5b: aload 5
      // 5d: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 62: pop
      // 63: goto 70
      // 66: ldc2_w -734921130449274516
      // 69: lload 1
      // 6a: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/NW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6f: athrow
      // 70: iinc 4 1
      // 73: iload 3
      // 74: ifne 1d
      // 77: invokestatic a/ia.N ()La/ia;
      // 7a: invokeinterface a/ia.K ()La/pX; 1
      // 7f: invokeinterface a/pX.M ()J 1
      // 84: putstatic a/NW.S J
      // 87: return
      // try (27 -> 30): 31 a/Pl
      // try (28 -> 40): 41 a/Pl
   }

   public static void y() {
      long var0 = a ^ 127190129734976L;
      m.clear();
      S = d;
   }

   public static @Nullable EntityRenderState p(Entity var0) {
      try {
         if (S == ia.N().K().M()) {
            return m.get(var0);
         }
      } catch (Pl var1) {
         throw a(var1);
      }

      return null;
   }

   static @Nullable EntityRenderState P(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 0
      // 01: dup
      // 02: bipush 0
      // 03: aaload
      // 04: checkcast net/minecraft/world/entity/Entity
      // 07: astore 4
      // 09: dup
      // 0a: bipush 1
      // 0b: aaload
      // 0c: checkcast java/lang/Long
      // 0f: invokevirtual java/lang/Long.longValue ()J
      // 12: lstore 1
      // 13: pop
      // 14: getstatic a/NW.a J
      // 17: lload 1
      // 18: lxor
      // 19: lstore 1
      // 1a: ldc2_w -2084002243306478573
      // 1d: lload 1
      // 1e: invokedynamic £ (JJ)I bsm=a/NW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23: aload 4
      // 25: invokestatic a/NW.p (Lnet/minecraft/world/entity/Entity;)Lnet/minecraft/client/renderer/entity/state/EntityRenderState;
      // 28: astore 6
      // 2a: istore 5
      // 2c: aload 6
      // 2e: iload 5
      // 30: ifeq 64
      // 33: ifnull 50
      // 36: goto 43
      // 39: ldc2_w -2083700639475077196
      // 3c: lload 1
      // 3d: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/NW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42: athrow
      // 43: aload 6
      // 45: areturn
      // 46: ldc2_w -2083700639475077196
      // 49: lload 1
      // 4a: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/NW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f: athrow
      // 50: getstatic a/V3.p Lnet/minecraft/client/Minecraft;
      // 53: invokevirtual net/minecraft/client/Minecraft.getEntityRenderDispatcher ()Lnet/minecraft/client/renderer/entity/EntityRenderDispatcher;
      // 56: aload 4
      // 58: aload 0
      // 59: bipush 2
      // 5a: aaload
      // 5b: checkcast java/lang/Float
      // 5e: invokevirtual java/lang/Float.floatValue ()F
      // 61: invokevirtual net/minecraft/client/renderer/entity/EntityRenderDispatcher.extractEntity (Lnet/minecraft/world/entity/Entity;F)Lnet/minecraft/client/renderer/entity/state/EntityRenderState;
      // 64: areturn
      // 65: astore 7
      // 67: aconst_null
      // 68: areturn
      // try (27 -> 35): 35 java/lang/Throwable
      // try (24 -> 28): 29 java/lang/Throwable
      // try (39 -> 48): 49 java/lang/Throwable
   }

   static void I(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 0
      // 001: dup
      // 002: bipush 1
      // 003: aaload
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 2
      // 00b: dup
      // 00c: bipush 2
      // 00d: aaload
      // 00e: checkcast net/minecraft/client/renderer/entity/state/EntityRenderState
      // 011: astore 4
      // 013: dup
      // 014: bipush 4
      // 015: aaload
      // 016: checkcast com/mojang/blaze3d/vertex/PoseStack
      // 019: astore 5
      // 01b: dup
      // 01c: bipush 0
      // 01d: aaload
      // 01e: checkcast net/minecraft/world/entity/Entity
      // 021: astore 1
      // 022: dup
      // 023: bipush 3
      // 024: aaload
      // 025: checkcast java/lang/Float
      // 028: invokevirtual java/lang/Float.floatValue ()F
      // 02b: fstore 6
      // 02d: pop
      // 02e: getstatic a/NW.a J
      // 031: lload 2
      // 032: lxor
      // 033: lstore 2
      // 034: lload 2
      // 035: dup2
      // 036: ldc2_w 60884664070675
      // 039: lxor
      // 03a: lstore 7
      // 03c: pop2
      // 03d: ldc2_w -7801609291069532996
      // 040: lload 2
      // 041: invokedynamic £ (JJ)I bsm=a/NW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 046: getstatic a/V3.p Lnet/minecraft/client/Minecraft;
      // 049: getfield net/minecraft/client/Minecraft.levelRenderer Lnet/minecraft/client/renderer/LevelRenderer;
      // 04c: checkcast net/minecraft/client/renderer/LevelRenderer
      // 04f: getfield net/minecraft/client/renderer/LevelRenderer.levelRenderState Lnet/minecraft/client/renderer/state/level/LevelRenderState;
      // 052: astore 10
      // 054: istore 9
      // 056: aload 10
      // 058: getfield net/minecraft/client/renderer/state/level/LevelRenderState.cameraRenderState Lnet/minecraft/client/renderer/state/level/CameraRenderState;
      // 05b: getfield net/minecraft/client/renderer/state/level/CameraRenderState.pos Lnet/minecraft/world/phys/Vec3;
      // 05e: astore 11
      // 060: aload 1
      // 061: instanceof net/minecraft/world/entity/LivingEntity
      // 064: ifeq 077
      // 067: getstatic a/NW.W Lnet/minecraft/client/renderer/SubmitNodeCollector;
      // 06a: goto 07a
      // 06d: ldc2_w -7801910341253390565
      // 070: lload 2
      // 071: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/NW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 076: athrow
      // 077: getstatic a/NW.j Lnet/minecraft/client/renderer/SubmitNodeCollector;
      // 07a: astore 12
      // 07c: aload 4
      // 07e: getfield net/minecraft/client/renderer/entity/state/EntityRenderState.x D
      // 081: aload 11
      // 083: getfield net/minecraft/world/phys/Vec3.x D
      // 086: dsub
      // 087: dstore 13
      // 089: aload 4
      // 08b: getfield net/minecraft/client/renderer/entity/state/EntityRenderState.y D
      // 08e: aload 11
      // 090: getfield net/minecraft/world/phys/Vec3.y D
      // 093: dsub
      // 094: dstore 15
      // 096: aload 4
      // 098: getfield net/minecraft/client/renderer/entity/state/EntityRenderState.z D
      // 09b: aload 11
      // 09d: getfield net/minecraft/world/phys/Vec3.z D
      // 0a0: dsub
      // 0a1: dstore 17
      // 0a3: aload 4
      // 0a5: aload 10
      // 0a7: dload 13
      // 0a9: dload 15
      // 0ab: dload 17
      // 0ad: aload 5
      // 0af: aload 12
      // 0b1: invokedynamic run (Lnet/minecraft/client/renderer/entity/state/EntityRenderState;Lnet/minecraft/client/renderer/state/level/LevelRenderState;DDDLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, a/NW.lambda$submit$0 (Lnet/minecraft/client/renderer/entity/state/EntityRenderState;Lnet/minecraft/client/renderer/state/level/LevelRenderState;DDDLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;)V, ()V ]
      // 0b6: astore 19
      // 0b8: invokestatic a/je.V ()Z
      // 0bb: iload 9
      // 0bd: ifeq 0f3
      // 0c0: ifeq 15a
      // 0c3: goto 0d0
      // 0c6: ldc2_w -7801910341253390565
      // 0c9: lload 2
      // 0ca: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/NW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cf: athrow
      // 0d0: aload 1
      // 0d1: iload 9
      // 0d3: ifeq 10f
      // 0d6: goto 0e3
      // 0d9: ldc2_w -7801910341253390565
      // 0dc: lload 2
      // 0dd: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/NW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e2: athrow
      // 0e3: instanceof net/minecraft/world/entity/LivingEntity
      // 0e6: goto 0f3
      // 0e9: ldc2_w -7801910341253390565
      // 0ec: lload 2
      // 0ed: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/NW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f2: athrow
      // 0f3: ifeq 10e
      // 0f6: aload 1
      // 0f7: checkcast net/minecraft/world/entity/LivingEntity
      // 0fa: astore 21
      // 0fc: fload 6
      // 0fe: aload 21
      // 100: getfield net/minecraft/world/entity/LivingEntity.yBodyRotO F
      // 103: aload 21
      // 105: getfield net/minecraft/world/entity/LivingEntity.yBodyRot F
      // 108: invokestatic net/minecraft/util/Mth.rotLerp (FFF)F
      // 10b: goto 114
      // 10e: aload 1
      // 10f: fload 6
      // 111: invokevirtual net/minecraft/world/entity/Entity.getYRot (F)F
      // 114: fstore 20
      // 116: lload 2
      // 117: lconst_0
      // 118: lcmp
      // 119: iflt 161
      // 11c: iload 9
      // 11e: new org/joml/Matrix4f
      // 121: dup
      // 122: aload 5
      // 124: invokevirtual com/mojang/blaze3d/vertex/PoseStack.last ()Lcom/mojang/blaze3d/vertex/PoseStack$Pose;
      // 127: invokevirtual com/mojang/blaze3d/vertex/PoseStack$Pose.pose ()Lorg/joml/Matrix4f;
      // 12a: invokespecial org/joml/Matrix4f.<init> (Lorg/joml/Matrix4fc;)V
      // 12d: dload 13
      // 12f: d2f
      // 130: dload 15
      // 132: d2f
      // 133: dload 17
      // 135: d2f
      // 136: invokevirtual org/joml/Matrix4f.translate (FFF)Lorg/joml/Matrix4f;
      // 139: ldc_w 180.0
      // 13c: fload 20
      // 13e: fsub
      // 13f: f2d
      // 140: invokestatic java/lang/Math.toRadians (D)D
      // 143: d2f
      // 144: invokevirtual org/joml/Matrix4f.rotateY (F)Lorg/joml/Matrix4f;
      // 147: astore 21
      // 149: aload 21
      // 14b: aload 19
      // 14d: lload 7
      // 14f: invokedynamic run (Ljava/lang/Runnable;J)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, a/NW.lambda$submit$1 (Ljava/lang/Runnable;J)V, ()V ]
      // 154: invokestatic a/je.M (Lorg/joml/Matrix4fc;Ljava/lang/Runnable;)V
      // 157: ifne 16e
      // 15a: aload 19
      // 15c: invokeinterface java/lang/Runnable.run ()V 1
      // 161: goto 16e
      // 164: ldc2_w -7801910341253390565
      // 167: lload 2
      // 168: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/NW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16d: athrow
      // 16e: goto 173
      // 171: astore 11
      // 173: return
      // try (154 -> 162): 163 java/lang/Throwable
      // try (99 -> 108): 109 java/lang/Throwable
      // try (93 -> 102): 103 java/lang/Throwable
      // try (90 -> 94): 95 java/lang/Throwable
      // try (52 -> 57): 57 java/lang/Throwable
      // try (48 -> 167): 168 java/lang/Throwable
   }

   static void e(long var0) {
      var0 = a ^ var0;
      long var2 = var0 ^ 96218983202175L;
      T(new Object[]{var2}).g();
   }

   private static Ki T(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 0
      // 01: dup
      // 02: bipush 0
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 1
      // 0b: pop
      // 0c: getstatic a/NW.a J
      // 0f: lload 1
      // 10: lxor
      // 11: lstore 1
      // 12: ldc2_w -4713980696543229947
      // 15: lload 1
      // 16: invokedynamic £ (JJ)I bsm=a/NW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: istore 3
      // 1c: getstatic a/NW.A La/Ki;
      // 1f: iload 3
      // 20: ifne 4d
      // 23: ifnonnull 4a
      // 26: goto 33
      // 29: ldc2_w -4713734090312043980
      // 2c: lload 1
      // 2d: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/NW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32: athrow
      // 33: new a/Ki
      // 36: dup
      // 37: invokespecial a/Ki.<init> ()V
      // 3a: putstatic a/NW.A La/Ki;
      // 3d: goto 4a
      // 40: ldc2_w -4713734090312043980
      // 43: lload 1
      // 44: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/NW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49: athrow
      // 4a: getstatic a/NW.A La/Ki;
      // 4d: areturn
      // try (16 -> 20): 21 a/Pl
      // try (19 -> 29): 30 a/Pl
   }

   static {
      long var13 = a ^ 77399491232975L;
      long var15 = var13 ^ 6619423632611L;
      long var17 = var13 ^ 49336126251212L;
      a();
      Cipher var10;
      Cipher var10000 = var10 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var13 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var11 = 1; var11 < 8; var11++) {
         var10003[var11] = (byte)(var13 << var11 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var12 = var10.doFinal("8q\u000fv¢`F±xUO~fIú\u0084".getBytes("ISO-8859-1"));
      String var23 = a(var12).intern();
      byte var10001 = -1;
      b = var23;
      Cipher var5;
      var10000 = var5 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)(var13 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var6 = 1; var6 < 8; var6++) {
         var10003[var6] = (byte)(var13 << var6 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var7 = 7488682319785934856L;
      byte[] var9 = var5.doFinal(
         new byte[]{
            (byte)(var7 >>> 56),
            (byte)(var7 >>> 48),
            (byte)(var7 >>> 40),
            (byte)(var7 >>> 32),
            (byte)(var7 >>> 24),
            (byte)(var7 >>> 16),
            (byte)(var7 >>> 8),
            (byte)var7
         }
      );
      long var25 = (var9[0] & 255L) << 56
         | (var9[1] & 255L) << 48
         | (var9[2] & 255L) << 40
         | (var9[3] & 255L) << 32
         | (var9[4] & 255L) << 24
         | (var9[5] & 255L) << 16
         | (var9[6] & 255L) << 8
         | var9[7] & 255L;
      var10001 = -1;
      c = var25;
      Cipher var0;
      var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)(var13 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var13 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var2 = 81792653243988689L;
      byte[] var4 = var0.doFinal(
         new byte[]{
            (byte)(var2 >>> 56),
            (byte)(var2 >>> 48),
            (byte)(var2 >>> 40),
            (byte)(var2 >>> 32),
            (byte)(var2 >>> 24),
            (byte)(var2 >>> 16),
            (byte)(var2 >>> 8),
            (byte)var2
         }
      );
      long var27 = (var4[0] & 255L) << 56
         | (var4[1] & 255L) << 48
         | (var4[2] & 255L) << 40
         | (var4[3] & 255L) << 32
         | (var4[4] & 255L) << 24
         | (var4[5] & 255L) << 16
         | (var4[6] & 255L) << 8
         | var4[7] & 255L;
      var10001 = -1;
      d = var27;
      W = new Mn(() -> {
         var17 = a ^ var17;
         long var2x = var17 ^ 73673457917519L;
         return T(new Object[]{var2x}).u();
      }, false);
      j = new Mn(() -> {
         var15 = a ^ var15;
         long var2x = var15 ^ 116388017115744L;
         return T(new Object[]{var2x}).u();
      }, true);
      m = new IdentityHashMap<>();
      S = d;
   }

   private static Throwable a(Throwable var0) {
      return var0;
   }

   private static String a(byte[] var0) {
      int var1 = 0;
      int var2;
      char[] var3 = new char[var2 = var0.length];

      for (int var4 = 0; var4 < var2; var4++) {
         int var5;
         if ((var5 = 255 & var0[var4]) < 192) {
            var3[var1++] = (char)var5;
         } else if (var5 < 224) {
            char var6 = (char)((char)(var5 & 31) << 6);
            byte var8 = var0[++var4];
            var6 = (char)(var6 | (char)(var8 & 63));
            var3[var1++] = var6;
         } else if (var4 < var2 - 2) {
            char var12 = (char)((char)(var5 & 15) << '\f');
            byte var9 = var0[++var4];
            var12 = (char)(var12 | (char)(var9 & 63) << 6);
            var9 = var0[++var4];
            var12 = (char)(var12 | (char)(var9 & 63));
            var3[var1++] = var12;
         }
      }

      return new String(var3, 0, var1);
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (f[var4] != null) {
         return var4;
      }

      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 28;
         case 1 -> 14;
         case 2 -> 47;
         case 3 -> 10;
         case 4 -> 30;
         case 5 -> 61;
         case 6 -> 34;
         case 7 -> 12;
         case 8 -> 38;
         case 9 -> 20;
         case 10 -> 17;
         case 11 -> 44;
         case 12 -> 31;
         case 13 -> 19;
         case 14 -> 54;
         case 15 -> 41;
         case 16 -> 32;
         case 17 -> 63;
         case 18 -> 43;
         case 19 -> 22;
         case 20 -> 62;
         case 21 -> 53;
         case 22 -> 39;
         case 23 -> 50;
         case 24 -> 55;
         case 25 -> 18;
         case 26 -> 9;
         case 27 -> 25;
         case 28 -> 7;
         case 29 -> 51;
         case 30 -> 48;
         case 31 -> 23;
         case 32 -> 27;
         case 33 -> 45;
         case 34 -> 49;
         case 35 -> 26;
         case 36 -> 56;
         case 37 -> 24;
         case 38 -> 6;
         case 39 -> 33;
         case 40 -> 8;
         case 41 -> 16;
         case 42 -> 29;
         case 43 -> 52;
         case 44 -> 57;
         case 45 -> 13;
         case 46 -> 21;
         case 47 -> 4;
         case 48 -> 11;
         case 49 -> 2;
         case 50 -> 46;
         case 51 -> 60;
         case 52 -> 42;
         case 53 -> 0;
         case 54 -> 40;
         case 55 -> 35;
         case 56 -> 37;
         case 57 -> 59;
         case 58 -> 15;
         case 59 -> 5;
         case 60 -> 36;
         case 61 -> 3;
         case 62 -> 58;
         default -> 1;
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

      f[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      e[0] = "S\u00072\\";
      e[1] = "1Od\"(B:@umRF)Ae\"dB>";
      e[2] = "?\u001c\u0015Y";
      e[3] = int.class;
      f[3] = "java/lang/Integer";
      e[4] = "j\u0014\t\u007f";
      e[5] = boolean.class;
      f[5] = "java/lang/Boolean";
      e[6] = void.class;
      f[6] = "java/lang/Void";
      e[7] = " 7mP\u001d +8|\u001f|. 3xE";
      e[8] = "z=\u000bi\u001a\u0017'5Nod/CaWl\u0016Tz6\u000f:\u0016k";
      e[9] = "s#2B[y,.6\r4`HquC\u000eavw/G[\u0018tspQOd55$\\4";
      e[10] = "\u0010k_;VnMc\u001a=(s)7\u0003>Z-\u0010`[hZ\u0012\u00153Z4SnTu\u000e9(";
      e[11] = "\u001b\u0012i?\u001ezF\u001a,9`d\"N5:\u00129\u001b\u0019ml\u0012\u0006";
      e[12] = "-#umgphu2\u0004n\u0010l|r|khpnf\u0004ypide|eb}\u001c";
      e[13] = ";mF4x4d`B{\u00175\u0000?\u00015-,>9[1xU";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4], false, NW.class.getClassLoader());
            e[var4] = var5;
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = f[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            e[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  e[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(514159271145206L, 0L);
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = f[var4];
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
            e[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(514159271145206L, 0L);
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
                  e[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(514159271145206L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 214 && var8 != 'a' && var8 != 209 && var8 != 'f') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'T') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 163) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 214) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'a') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 209) {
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
         throw new RuntimeException("a/NW" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
