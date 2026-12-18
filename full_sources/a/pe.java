package a;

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
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.client.player.AbstractClientPlayer;

public class pe {
   private static int C;
   private static final long a = odd.Cs(MethodHandles.lookup().lookupClass());
   private static final long[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[12];
   private static final String[] f = new String[12];

   public static void Z(float param0, AbstractClientPlayer param1, bT param2, od param3, float param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/pe.a J
      // 003: ldc2_w 92804789626887
      // 006: lxor
      // 007: lstore 5
      // 009: lload 5
      // 00b: dup2
      // 00c: ldc2_w 79299000919202
      // 00f: lxor
      // 010: lstore 7
      // 012: pop2
      // 013: getstatic a/V3.p Lnet/minecraft/client/Minecraft;
      // 016: invokevirtual net/minecraft/client/Minecraft.getEntityRenderDispatcher ()Lnet/minecraft/client/renderer/entity/EntityRenderDispatcher;
      // 019: aload 1
      // 01a: invokevirtual net/minecraft/client/renderer/entity/EntityRenderDispatcher.getPlayerRenderer (Lnet/minecraft/client/player/AbstractClientPlayer;)Lnet/minecraft/client/renderer/entity/player/AvatarRenderer;
      // 01d: astore 10
      // 01f: aload 10
      // 021: invokevirtual net/minecraft/client/renderer/entity/player/AvatarRenderer.getModel ()Lnet/minecraft/client/model/EntityModel;
      // 024: checkcast net/minecraft/client/model/player/PlayerModel
      // 027: astore 11
      // 029: fload 0
      // 02a: aload 1
      // 02b: getfield net/minecraft/client/player/AbstractClientPlayer.yBodyRotO F
      // 02e: aload 1
      // 02f: getfield net/minecraft/client/player/AbstractClientPlayer.yBodyRot F
      // 032: invokestatic net/minecraft/util/Mth.rotLerp (FFF)F
      // 035: fstore 12
      // 037: aload 1
      // 038: fload 0
      // 039: invokevirtual net/minecraft/client/player/AbstractClientPlayer.getViewXRot (F)F
      // 03c: fstore 13
      // 03e: aload 1
      // 03f: invokevirtual net/minecraft/client/player/AbstractClientPlayer.isVisuallySwimming ()Z
      // 042: istore 14
      // 044: aload 1
      // 045: invokevirtual net/minecraft/client/player/AbstractClientPlayer.isCrouching ()Z
      // 048: istore 15
      // 04a: aload 1
      // 04b: invokevirtual net/minecraft/client/player/AbstractClientPlayer.isFallFlying ()Z
      // 04e: istore 16
      // 050: aload 11
      // 052: getfield net/minecraft/client/model/player/PlayerModel.head Lnet/minecraft/client/model/geom/ModelPart;
      // 055: astore 17
      // 057: aload 11
      // 059: getfield net/minecraft/client/model/player/PlayerModel.leftArm Lnet/minecraft/client/model/geom/ModelPart;
      // 05c: astore 18
      // 05e: aload 11
      // 060: getfield net/minecraft/client/model/player/PlayerModel.rightArm Lnet/minecraft/client/model/geom/ModelPart;
      // 063: astore 19
      // 065: aload 11
      // 067: getfield net/minecraft/client/model/player/PlayerModel.leftLeg Lnet/minecraft/client/model/geom/ModelPart;
      // 06a: astore 20
      // 06c: ldc2_w 8374567333997408349
      // 06f: lload 5
      // 071: invokedynamic ó (JJ)I bsm=a/pe.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 076: aload 11
      // 078: getfield net/minecraft/client/model/player/PlayerModel.rightLeg Lnet/minecraft/client/model/geom/ModelPart;
      // 07b: astore 21
      // 07d: new com/mojang/blaze3d/vertex/PoseStack
      // 080: dup
      // 081: invokespecial com/mojang/blaze3d/vertex/PoseStack.<init> ()V
      // 084: astore 22
      // 086: new net/minecraft/client/renderer/entity/state/AvatarRenderState
      // 089: dup
      // 08a: invokespecial net/minecraft/client/renderer/entity/state/AvatarRenderState.<init> ()V
      // 08d: astore 23
      // 08f: aload 10
      // 091: aload 1
      // 092: aload 23
      // 094: fload 0
      // 095: invokevirtual net/minecraft/client/renderer/entity/player/AvatarRenderer.extractRenderState (Lnet/minecraft/world/entity/Avatar;Lnet/minecraft/client/renderer/entity/state/AvatarRenderState;F)V
      // 098: aload 11
      // 09a: aload 23
      // 09c: invokevirtual net/minecraft/client/model/player/PlayerModel.setupAnim (Lnet/minecraft/client/renderer/entity/state/AvatarRenderState;)V
      // 09f: istore 9
      // 0a1: new a/CN0
      // 0a4: dup
      // 0a5: aload 2
      // 0a6: aload 1
      // 0a7: fload 0
      // 0a8: invokevirtual net/minecraft/client/player/AbstractClientPlayer.getPosition (F)Lnet/minecraft/world/phys/Vec3;
      // 0ab: invokestatic a/pi.x (Lnet/minecraft/world/phys/Vec3;)La/mz;
      // 0ae: aload 3
      // 0af: new a/CFo
      // 0b2: dup
      // 0b3: fload 4
      // 0b5: f2d
      // 0b6: dconst_0
      // 0b7: dconst_1
      // 0b8: dconst_0
      // 0b9: invokespecial a/CFo.<init> (DDDD)V
      // 0bc: invokespecial a/CN0.<init> (La/bT;La/mz;La/od;La/CFo;)V
      // 0bf: astore 24
      // 0c1: iload 14
      // 0c3: dup
      // 0c4: istore 25
      // 0c6: iload 9
      // 0c8: ifeq 13a
      // 0cb: ifeq 129
      // 0ce: goto 0dc
      // 0d1: ldc2_w 8375536841329802024
      // 0d4: lload 5
      // 0d6: invokedynamic ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/pe.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0db: athrow
      // 0dc: iload 25
      // 0de: sipush 18272
      // 0e1: ldc2_w 5794292465897007453
      // 0e4: lload 5
      // 0e6: lxor
      // 0e7: invokedynamic a (IJ)I bsm=a/pe.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ec: ixor
      // 0ed: istore 26
      // 0ef: iload 9
      // 0f1: ifne 56d
      // 0f4: ldc2_w 8374677768559619556
      // 0f7: lload 5
      // 0f9: invokedynamic ó (JJ)Z bsm=a/pe.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fe: ifeq 11e
      // 101: goto 10f
      // 104: ldc2_w 8375536841329802024
      // 107: lload 5
      // 109: invokedynamic ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/pe.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10e: athrow
      // 10f: bipush 0
      // 110: goto 11f
      // 113: ldc2_w 8375536841329802024
      // 116: lload 5
      // 118: invokedynamic ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/pe.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11d: athrow
      // 11e: bipush 1
      // 11f: ldc2_w 8374458024754171690
      // 122: lload 5
      // 124: invokedynamic ó (ZJJ)V bsm=a/pe.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 129: iload 25
      // 12b: sipush 22095
      // 12e: ldc2_w 8753384067852564597
      // 131: lload 5
      // 133: lxor
      // 134: invokedynamic a (IJ)I bsm=a/pe.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 139: ixor
      // 13a: istore 26
      // 13c: iload 9
      // 13e: ifne 56d
      // 141: aload 22
      // 143: fconst_0
      // 144: ldc 0.35
      // 146: fconst_0
      // 147: invokevirtual com/mojang/blaze3d/vertex/PoseStack.translate (FFF)V
      // 14a: goto 158
      // 14d: ldc2_w 8375536841329802024
      // 150: lload 5
      // 152: invokedynamic ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/pe.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 157: athrow
      // 158: aload 22
      // 15a: new org/joml/Quaternionf
      // 15d: dup
      // 15e: invokespecial org/joml/Quaternionf.<init> ()V
      // 161: fload 12
      // 163: ldc 180.0
      // 165: fadd
      // 166: f2d
      // 167: ldc2_w 3.141592653589793
      // 16a: dmul
      // 16b: ldc2_w 180.0
      // 16e: ddiv
      // 16f: d2f
      // 170: fconst_0
      // 171: ldc -1.0
      // 173: fconst_0
      // 174: invokevirtual org/joml/Quaternionf.rotationAxis (FFFF)Lorg/joml/Quaternionf;
      // 177: invokevirtual com/mojang/blaze3d/vertex/PoseStack.mulPose (Lorg/joml/Quaternionfc;)V
      // 17a: iload 14
      // 17c: iload 9
      // 17e: ifeq 1be
      // 181: dup
      // 182: istore 25
      // 184: ifne 19f
      // 187: iload 25
      // 189: sipush 5761
      // 18c: ldc2_w 6199963225720567997
      // 18f: lload 5
      // 191: lxor
      // 192: invokedynamic a (IJ)I bsm=a/pe.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 197: ixor
      // 198: istore 26
      // 19a: iload 9
      // 19c: ifne 56d
      // 19f: iload 25
      // 1a1: sipush 23934
      // 1a4: ldc2_w 6721876575679214400
      // 1a7: lload 5
      // 1a9: lxor
      // 1aa: invokedynamic a (IJ)I bsm=a/pe.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1af: ixor
      // 1b0: goto 1be
      // 1b3: ldc2_w 8375536841329802024
      // 1b6: lload 5
      // 1b8: invokedynamic ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/pe.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bd: athrow
      // 1be: istore 26
      // 1c0: iload 9
      // 1c2: ifne 56d
      // 1c5: iload 16
      // 1c7: iload 9
      // 1c9: ifeq 217
      // 1cc: goto 1da
      // 1cf: ldc2_w 8375536841329802024
      // 1d2: lload 5
      // 1d4: invokedynamic ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/pe.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d9: athrow
      // 1da: dup
      // 1db: istore 25
      // 1dd: ifeq 1f8
      // 1e0: iload 25
      // 1e2: sipush 13827
      // 1e5: ldc2_w 7454389216396253242
      // 1e8: lload 5
      // 1ea: lxor
      // 1eb: invokedynamic a (IJ)I bsm=a/pe.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f0: ixor
      // 1f1: istore 26
      // 1f3: iload 9
      // 1f5: ifne 56d
      // 1f8: iload 25
      // 1fa: sipush 24219
      // 1fd: ldc2_w 6511439373780971683
      // 200: lload 5
      // 202: lxor
      // 203: invokedynamic a (IJ)I bsm=a/pe.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 208: ixor
      // 209: goto 217
      // 20c: ldc2_w 8375536841329802024
      // 20f: lload 5
      // 211: invokedynamic ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/pe.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 216: athrow
      // 217: istore 26
      // 219: iload 9
      // 21b: ifne 56d
      // 21e: aload 22
      // 220: new org/joml/Quaternionf
      // 223: dup
      // 224: invokespecial org/joml/Quaternionf.<init> ()V
      // 227: ldc 90.0
      // 229: fload 13
      // 22b: fadd
      // 22c: f2d
      // 22d: ldc2_w 3.141592653589793
      // 230: dmul
      // 231: ldc2_w 180.0
      // 234: ddiv
      // 235: d2f
      // 236: ldc -1.0
      // 238: fconst_0
      // 239: fconst_0
      // 23a: invokevirtual org/joml/Quaternionf.rotationAxis (FFFF)Lorg/joml/Quaternionf;
      // 23d: invokevirtual com/mojang/blaze3d/vertex/PoseStack.mulPose (Lorg/joml/Quaternionfc;)V
      // 240: iload 14
      // 242: dup
      // 243: iload 9
      // 245: ifeq 283
      // 248: istore 25
      // 24a: ifeq 265
      // 24d: iload 25
      // 24f: sipush 13476
      // 252: ldc2_w 8889953482516830875
      // 255: lload 5
      // 257: lxor
      // 258: invokedynamic a (IJ)I bsm=a/pe.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25d: ixor
      // 25e: istore 26
      // 260: iload 9
      // 262: ifne 56d
      // 265: iload 25
      // 267: sipush 29083
      // 26a: ldc2_w 4108320647225040800
      // 26d: lload 5
      // 26f: lxor
      // 270: invokedynamic a (IJ)I bsm=a/pe.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 275: goto 283
      // 278: ldc2_w 8375536841329802024
      // 27b: lload 5
      // 27d: invokedynamic ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/pe.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 282: athrow
      // 283: ixor
      // 284: istore 26
      // 286: iload 9
      // 288: ifne 56d
      // 28b: aload 22
      // 28d: fconst_0
      // 28e: ldc -0.95
      // 290: fconst_0
      // 291: invokevirtual com/mojang/blaze3d/vertex/PoseStack.translate (FFF)V
      // 294: goto 2a2
      // 297: ldc2_w 8375536841329802024
      // 29a: lload 5
      // 29c: invokedynamic ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/pe.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a1: athrow
      // 2a2: aload 24
      // 2a4: aload 22
      // 2a6: fconst_0
      // 2a7: iload 15
      // 2a9: ifeq 2bc
      // 2ac: ldc 0.6
      // 2ae: goto 2be
      // 2b1: ldc2_w 8375536841329802024
      // 2b4: lload 5
      // 2b6: invokedynamic ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/pe.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2bb: athrow
      // 2bc: ldc 0.7
      // 2be: iload 15
      // 2c0: ifeq 2d3
      // 2c3: ldc 0.23
      // 2c5: goto 2d4
      // 2c8: ldc2_w 8375536841329802024
      // 2cb: lload 5
      // 2cd: invokedynamic ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/pe.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d2: athrow
      // 2d3: fconst_0
      // 2d4: fconst_0
      // 2d5: iload 15
      // 2d7: ifeq 2ea
      // 2da: ldc 1.05
      // 2dc: goto 2ec
      // 2df: ldc2_w 8375536841329802024
      // 2e2: lload 5
      // 2e4: invokedynamic ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/pe.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e9: athrow
      // 2ea: ldc 1.4
      // 2ec: fconst_0
      // 2ed: invokevirtual a/CN0.t (Lcom/mojang/blaze3d/vertex/PoseStack;FFFFFF)V
      // 2f0: aload 24
      // 2f2: aload 22
      // 2f4: ldc -0.37
      // 2f6: iload 15
      // 2f8: ifeq 30b
      // 2fb: ldc 1.05
      // 2fd: goto 30d
      // 300: ldc2_w 8375536841329802024
      // 303: lload 5
      // 305: invokedynamic ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/pe.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30a: athrow
      // 30b: ldc 1.35
      // 30d: fconst_0
      // 30e: ldc 0.37
      // 310: iload 15
      // 312: ifeq 325
      // 315: ldc 1.05
      // 317: goto 327
      // 31a: ldc2_w 8375536841329802024
      // 31d: lload 5
      // 31f: invokedynamic ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/pe.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 324: athrow
      // 325: ldc 1.35
      // 327: fconst_0
      // 328: invokevirtual a/CN0.t (Lcom/mojang/blaze3d/vertex/PoseStack;FFFFFF)V
      // 32b: aload 24
      // 32d: aload 22
      // 32f: ldc -0.15
      // 331: iload 15
      // 333: ifeq 346
      // 336: ldc 0.6
      // 338: goto 348
      // 33b: ldc2_w 8375536841329802024
      // 33e: lload 5
      // 340: invokedynamic ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/pe.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 345: athrow
      // 346: ldc 0.7
      // 348: iload 15
      // 34a: ifeq 35d
      // 34d: ldc 0.23
      // 34f: goto 35e
      // 352: ldc2_w 8375536841329802024
      // 355: lload 5
      // 357: invokedynamic ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/pe.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35c: athrow
      // 35d: fconst_0
      // 35e: ldc 0.15
      // 360: iload 15
      // 362: ifeq 375
      // 365: ldc 0.6
      // 367: goto 377
      // 36a: ldc2_w 8375536841329802024
      // 36d: lload 5
      // 36f: invokedynamic ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/pe.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 374: athrow
      // 375: ldc 0.7
      // 377: iload 15
      // 379: ifeq 38c
      // 37c: ldc 0.23
      // 37e: goto 38d
      // 381: ldc2_w 8375536841329802024
      // 384: lload 5
      // 386: invokedynamic ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/pe.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38b: athrow
      // 38c: fconst_0
      // 38d: invokevirtual a/CN0.t (Lcom/mojang/blaze3d/vertex/PoseStack;FFFFFF)V
      // 390: aload 22
      // 392: invokevirtual com/mojang/blaze3d/vertex/PoseStack.pushPose ()V
      // 395: aload 22
      // 397: fconst_0
      // 398: iload 15
      // 39a: ifeq 3ad
      // 39d: ldc 1.05
      // 39f: goto 3af
      // 3a2: ldc2_w 8375536841329802024
      // 3a5: lload 5
      // 3a7: invokedynamic ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/pe.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ac: athrow
      // 3ad: ldc 1.4
      // 3af: fconst_0
      // 3b0: invokevirtual com/mojang/blaze3d/vertex/PoseStack.translate (FFF)V
      // 3b3: aload 22
      // 3b5: lload 7
      // 3b7: aload 17
      // 3b9: bipush 3
      // 3ba: anewarray 4
      // 3bd: dup_x1
      // 3be: swap
      // 3bf: bipush 2
      // 3c0: swap
      // 3c1: aastore
      // 3c2: dup_x2
      // 3c3: dup_x2
      // 3c4: pop
      // 3c5: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3c8: bipush 1
      // 3c9: swap
      // 3ca: aastore
      // 3cb: dup_x1
      // 3cc: swap
      // 3cd: bipush 0
      // 3ce: swap
      // 3cf: aastore
      // 3d0: invokestatic a/pe.F ([Ljava/lang/Object;)V
      // 3d3: aload 24
      // 3d5: aload 22
      // 3d7: fconst_0
      // 3d8: fconst_0
      // 3d9: fconst_0
      // 3da: fconst_0
      // 3db: ldc 0.15
      // 3dd: fconst_0
      // 3de: invokevirtual a/CN0.t (Lcom/mojang/blaze3d/vertex/PoseStack;FFFFFF)V
      // 3e1: aload 22
      // 3e3: invokevirtual com/mojang/blaze3d/vertex/PoseStack.popPose ()V
      // 3e6: aload 22
      // 3e8: invokevirtual com/mojang/blaze3d/vertex/PoseStack.pushPose ()V
      // 3eb: aload 22
      // 3ed: ldc 0.15
      // 3ef: iload 15
      // 3f1: ifeq 404
      // 3f4: ldc 0.6
      // 3f6: goto 406
      // 3f9: ldc2_w 8375536841329802024
      // 3fc: lload 5
      // 3fe: invokedynamic ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/pe.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 403: athrow
      // 404: ldc 0.7
      // 406: iload 15
      // 408: ifeq 41b
      // 40b: ldc 0.23
      // 40d: goto 41c
      // 410: ldc2_w 8375536841329802024
      // 413: lload 5
      // 415: invokedynamic ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/pe.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41a: athrow
      // 41b: fconst_0
      // 41c: invokevirtual com/mojang/blaze3d/vertex/PoseStack.translate (FFF)V
      // 41f: aload 22
      // 421: lload 7
      // 423: aload 21
      // 425: bipush 3
      // 426: anewarray 4
      // 429: dup_x1
      // 42a: swap
      // 42b: bipush 2
      // 42c: swap
      // 42d: aastore
      // 42e: dup_x2
      // 42f: dup_x2
      // 430: pop
      // 431: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 434: bipush 1
      // 435: swap
      // 436: aastore
      // 437: dup_x1
      // 438: swap
      // 439: bipush 0
      // 43a: swap
      // 43b: aastore
      // 43c: invokestatic a/pe.F ([Ljava/lang/Object;)V
      // 43f: aload 24
      // 441: aload 22
      // 443: fconst_0
      // 444: fconst_0
      // 445: fconst_0
      // 446: fconst_0
      // 447: ldc -0.6
      // 449: fconst_0
      // 44a: invokevirtual a/CN0.t (Lcom/mojang/blaze3d/vertex/PoseStack;FFFFFF)V
      // 44d: aload 22
      // 44f: invokevirtual com/mojang/blaze3d/vertex/PoseStack.popPose ()V
      // 452: aload 22
      // 454: invokevirtual com/mojang/blaze3d/vertex/PoseStack.pushPose ()V
      // 457: aload 22
      // 459: ldc -0.15
      // 45b: iload 15
      // 45d: ifeq 470
      // 460: ldc 0.6
      // 462: goto 472
      // 465: ldc2_w 8375536841329802024
      // 468: lload 5
      // 46a: invokedynamic ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/pe.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46f: athrow
      // 470: ldc 0.7
      // 472: iload 15
      // 474: ifeq 487
      // 477: ldc 0.23
      // 479: goto 488
      // 47c: ldc2_w 8375536841329802024
      // 47f: lload 5
      // 481: invokedynamic ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/pe.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 486: athrow
      // 487: fconst_0
      // 488: invokevirtual com/mojang/blaze3d/vertex/PoseStack.translate (FFF)V
      // 48b: aload 22
      // 48d: lload 7
      // 48f: aload 20
      // 491: bipush 3
      // 492: anewarray 4
      // 495: dup_x1
      // 496: swap
      // 497: bipush 2
      // 498: swap
      // 499: aastore
      // 49a: dup_x2
      // 49b: dup_x2
      // 49c: pop
      // 49d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 4a0: bipush 1
      // 4a1: swap
      // 4a2: aastore
      // 4a3: dup_x1
      // 4a4: swap
      // 4a5: bipush 0
      // 4a6: swap
      // 4a7: aastore
      // 4a8: invokestatic a/pe.F ([Ljava/lang/Object;)V
      // 4ab: aload 24
      // 4ad: aload 22
      // 4af: fconst_0
      // 4b0: fconst_0
      // 4b1: fconst_0
      // 4b2: fconst_0
      // 4b3: ldc -0.6
      // 4b5: fconst_0
      // 4b6: invokevirtual a/CN0.t (Lcom/mojang/blaze3d/vertex/PoseStack;FFFFFF)V
      // 4b9: aload 22
      // 4bb: invokevirtual com/mojang/blaze3d/vertex/PoseStack.popPose ()V
      // 4be: aload 22
      // 4c0: invokevirtual com/mojang/blaze3d/vertex/PoseStack.pushPose ()V
      // 4c3: aload 22
      // 4c5: ldc 0.37
      // 4c7: iload 15
      // 4c9: ifeq 4dc
      // 4cc: ldc 1.05
      // 4ce: goto 4de
      // 4d1: ldc2_w 8375536841329802024
      // 4d4: lload 5
      // 4d6: invokedynamic ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/pe.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4db: athrow
      // 4dc: ldc 1.35
      // 4de: fconst_0
      // 4df: invokevirtual com/mojang/blaze3d/vertex/PoseStack.translate (FFF)V
      // 4e2: aload 22
      // 4e4: lload 7
      // 4e6: aload 19
      // 4e8: bipush 3
      // 4e9: anewarray 4
      // 4ec: dup_x1
      // 4ed: swap
      // 4ee: bipush 2
      // 4ef: swap
      // 4f0: aastore
      // 4f1: dup_x2
      // 4f2: dup_x2
      // 4f3: pop
      // 4f4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 4f7: bipush 1
      // 4f8: swap
      // 4f9: aastore
      // 4fa: dup_x1
      // 4fb: swap
      // 4fc: bipush 0
      // 4fd: swap
      // 4fe: aastore
      // 4ff: invokestatic a/pe.F ([Ljava/lang/Object;)V
      // 502: aload 24
      // 504: aload 22
      // 506: fconst_0
      // 507: fconst_0
      // 508: fconst_0
      // 509: fconst_0
      // 50a: ldc -0.55
      // 50c: fconst_0
      // 50d: invokevirtual a/CN0.t (Lcom/mojang/blaze3d/vertex/PoseStack;FFFFFF)V
      // 510: aload 22
      // 512: invokevirtual com/mojang/blaze3d/vertex/PoseStack.popPose ()V
      // 515: aload 22
      // 517: invokevirtual com/mojang/blaze3d/vertex/PoseStack.pushPose ()V
      // 51a: aload 22
      // 51c: ldc -0.37
      // 51e: iload 15
      // 520: ifeq 533
      // 523: ldc 1.05
      // 525: goto 535
      // 528: ldc2_w 8375536841329802024
      // 52b: lload 5
      // 52d: invokedynamic ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/pe.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 532: athrow
      // 533: ldc 1.35
      // 535: fconst_0
      // 536: invokevirtual com/mojang/blaze3d/vertex/PoseStack.translate (FFF)V
      // 539: aload 22
      // 53b: lload 7
      // 53d: aload 18
      // 53f: bipush 3
      // 540: anewarray 4
      // 543: dup_x1
      // 544: swap
      // 545: bipush 2
      // 546: swap
      // 547: aastore
      // 548: dup_x2
      // 549: dup_x2
      // 54a: pop
      // 54b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 54e: bipush 1
      // 54f: swap
      // 550: aastore
      // 551: dup_x1
      // 552: swap
      // 553: bipush 0
      // 554: swap
      // 555: aastore
      // 556: invokestatic a/pe.F ([Ljava/lang/Object;)V
      // 559: aload 24
      // 55b: aload 22
      // 55d: fconst_0
      // 55e: fconst_0
      // 55f: fconst_0
      // 560: fconst_0
      // 561: ldc -0.55
      // 563: fconst_0
      // 564: invokevirtual a/CN0.t (Lcom/mojang/blaze3d/vertex/PoseStack;FFFFFF)V
      // 567: aload 22
      // 569: invokevirtual com/mojang/blaze3d/vertex/PoseStack.popPose ()V
      // 56c: return
      // 56d: iload 26
      // 56f: iload 25
      // 571: ixor
      // 572: sipush 5761
      // 575: ldc2_w 6199963225720567997
      // 578: lload 5
      // 57a: lxor
      // 57b: invokedynamic a (IJ)I bsm=a/pe.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 580: ixor
      // 581: tableswitch 47 0 7 -956 -1065 -735 -833 -1088 -758 -867 -867
      // 5b0: aconst_null
      // 5b1: athrow
      // try (95 -> 98): 99 a/Pl
      // try (111 -> 117): 118 a/Pl
      // try (113 -> 124): 124 a/Pl
      // try (140 -> 147): 148 a/Pl
      // try (184 -> 193): 194 a/Pl
      // try (199 -> 204): 205 a/Pl
      // try (220 -> 229): 230 a/Pl
      // try (269 -> 277): 278 a/Pl
      // try (284 -> 291): 292 a/Pl
      // try (296 -> 303): 303 a/Pl
      // try (308 -> 312): 312 a/Pl
      // try (317 -> 322): 322 a/Pl
      // try (327 -> 336): 336 a/Pl
      // try (341 -> 347): 347 a/Pl
      // try (352 -> 361): 361 a/Pl
      // try (366 -> 370): 370 a/Pl
      // try (375 -> 380): 380 a/Pl
      // try (385 -> 389): 389 a/Pl
      // try (394 -> 403): 403 a/Pl
      // try (408 -> 452): 452 a/Pl
      // try (457 -> 461): 461 a/Pl
      // try (466 -> 509): 509 a/Pl
      // try (514 -> 518): 518 a/Pl
      // try (523 -> 566): 566 a/Pl
      // try (571 -> 615): 615 a/Pl
   }

   private static void F(Object[] param0) {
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
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 2
      // 0b: dup
      // 0c: bipush 0
      // 0d: aaload
      // 0e: checkcast com/mojang/blaze3d/vertex/PoseStack
      // 11: astore 1
      // 12: dup
      // 13: bipush 2
      // 14: aaload
      // 15: checkcast net/minecraft/client/model/geom/ModelPart
      // 18: astore 4
      // 1a: pop
      // 1b: getstatic a/pe.a J
      // 1e: lload 2
      // 1f: lxor
      // 20: lstore 2
      // 21: ldc2_w 911779031493445826
      // 24: lload 2
      // 25: invokedynamic ó (JJ)I bsm=a/pe.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a: istore 5
      // 2c: aload 4
      // 2e: iload 5
      // 30: ifeq 68
      // 33: getfield net/minecraft/client/model/geom/ModelPart.zRot F
      // 36: fconst_0
      // 37: fcmpl
      // 38: ifeq 66
      // 3b: goto 48
      // 3e: ldc2_w 911091402869867447
      // 41: lload 2
      // 42: invokedynamic ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/pe.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47: athrow
      // 48: aload 1
      // 49: getstatic com/mojang/math/Axis.ZP Lcom/mojang/math/Axis;
      // 4c: aload 4
      // 4e: getfield net/minecraft/client/model/geom/ModelPart.zRot F
      // 51: invokeinterface com/mojang/math/Axis.rotation (F)Lorg/joml/Quaternionf; 2
      // 56: invokevirtual com/mojang/blaze3d/vertex/PoseStack.mulPose (Lorg/joml/Quaternionfc;)V
      // 59: goto 66
      // 5c: ldc2_w 911091402869867447
      // 5f: lload 2
      // 60: invokedynamic ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/pe.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 65: athrow
      // 66: aload 4
      // 68: getfield net/minecraft/client/model/geom/ModelPart.yRot F
      // 6b: fconst_0
      // 6c: ldc2_w -4054718645676278837
      // 6f: lload 2
      // 70: lcmp
      // 71: ifgt ae
      // 74: iload 5
      // 76: ifeq ae
      // 79: fcmpl
      // 7a: ifeq a8
      // 7d: goto 8a
      // 80: ldc2_w 911091402869867447
      // 83: lload 2
      // 84: invokedynamic ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/pe.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 89: athrow
      // 8a: aload 1
      // 8b: getstatic com/mojang/math/Axis.YN Lcom/mojang/math/Axis;
      // 8e: aload 4
      // 90: getfield net/minecraft/client/model/geom/ModelPart.yRot F
      // 93: invokeinterface com/mojang/math/Axis.rotation (F)Lorg/joml/Quaternionf; 2
      // 98: invokevirtual com/mojang/blaze3d/vertex/PoseStack.mulPose (Lorg/joml/Quaternionfc;)V
      // 9b: goto a8
      // 9e: ldc2_w 911091402869867447
      // a1: lload 2
      // a2: invokedynamic ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/pe.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a7: athrow
      // a8: aload 4
      // aa: getfield net/minecraft/client/model/geom/ModelPart.xRot F
      // ad: fconst_0
      // ae: fcmpl
      // af: ifeq d0
      // b2: aload 1
      // b3: getstatic com/mojang/math/Axis.XN Lcom/mojang/math/Axis;
      // b6: aload 4
      // b8: getfield net/minecraft/client/model/geom/ModelPart.xRot F
      // bb: invokeinterface com/mojang/math/Axis.rotation (F)Lorg/joml/Quaternionf; 2
      // c0: invokevirtual com/mojang/blaze3d/vertex/PoseStack.mulPose (Lorg/joml/Quaternionfc;)V
      // c3: goto d0
      // c6: ldc2_w 911091402869867447
      // c9: lload 2
      // ca: invokedynamic ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/pe.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cf: athrow
      // d0: return
      // try (26 -> 33): 34 a/Pl
      // try (29 -> 44): 45 a/Pl
      // try (50 -> 60): 61 a/Pl
      // try (58 -> 71): 72 a/Pl
      // try (79 -> 87): 88 a/Pl
   }

   public static void R(int var0) {
      C = var0;
   }

   public static int K() {
      return C;
   }

   public static int c() {
      int var0 = K();
      return var0 == 0 ? 56 : 0;
   }

   static {
      long var11 = a ^ 59846837325433L;
      a();
      b<"ó">(108, 5928703133493138901L, var11);
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var6 = new long[8];
      int var3 = 0;
      String var4 = "b\u0088ç'î\u0003¹ª*\u0019´I\u00ad\u009e\u00137WXçÞ~ä^<\u0001Ôªr¥Å\u0089\u009cû\f» ¬\u009d§æg\u0014&\"\f\u0003»¢";
      int var5 = "b\u0088ç'î\u0003¹ª*\u0019´I\u00ad\u009e\u00137WXçÞ~ä^<\u0001Ôªr¥Å\u0089\u009cû\f» ¬\u009d§æg\u0014&\"\f\u0003»¢".length();
      byte var2 = 0;

      label23:
      while (true) {
         int var10001 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
         long[] var14 = var6;
         var10001 = var3++;
         long var17 = (var7[0] & 255L) << 56
            | (var7[1] & 255L) << 48
            | (var7[2] & 255L) << 40
            | (var7[3] & 255L) << 32
            | (var7[4] & 255L) << 24
            | (var7[5] & 255L) << 16
            | (var7[6] & 255L) << 8
            | var7[7] & 255L;
         byte var19 = -1;

         while (true) {
            long var8 = var17;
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
            long var21 = (var10[0] & 255L) << 56
               | (var10[1] & 255L) << 48
               | (var10[2] & 255L) << 40
               | (var10[3] & 255L) << 32
               | (var10[4] & 255L) << 24
               | (var10[5] & 255L) << 16
               | (var10[6] & 255L) << 8
               | var10[7] & 255L;
            switch (var19) {
               case 0:
                  var14[var10001] = var21;
                  if (var2 >= var5) {
                     b = var6;
                     c = new ConcurrentHashMap();
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var21;
                  if (var2 < var5) {
                     continue label23;
                  }

                  var4 = "$«¿÷\u001c\u0011²çùðF\u0006Ðd\u0011\u0083";
                  var5 = "$«¿÷\u001c\u0011²çùðF\u0006Ðd\u0011\u0083".length();
                  var2 = 0;
            }

            byte var16 = var2;
            var2 += 8;
            var7 = var4.substring(var16, var2).getBytes("ISO-8859-1");
            var14 = var6;
            var10001 = var3++;
            var17 = (var7[0] & 255L) << 56
               | (var7[1] & 255L) << 48
               | (var7[2] & 255L) << 40
               | (var7[3] & 255L) << 32
               | (var7[4] & 255L) << 24
               | (var7[5] & 255L) << 16
               | (var7[6] & 255L) << 8
               | var7[7] & 255L;
            var19 = 0;
         }
      }
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 23045;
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
         throw new RuntimeException("a/pe", var15);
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
         throw new RuntimeException("a/pe" + " : " + var1 + " : " + var2.toString(), var5);
      }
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
         case 0 -> 38;
         case 1 -> 59;
         case 2 -> 26;
         case 3 -> 1;
         case 4 -> 9;
         case 5 -> 35;
         case 6 -> 8;
         case 7 -> 63;
         case 8 -> 5;
         case 9 -> 39;
         case 10 -> 3;
         case 11 -> 17;
         case 12 -> 47;
         case 13 -> 56;
         case 14 -> 19;
         case 15 -> 51;
         case 16 -> 40;
         case 17 -> 6;
         case 18 -> 60;
         case 19 -> 23;
         case 20 -> 22;
         case 21 -> 2;
         case 22 -> 52;
         case 23 -> 50;
         case 24 -> 24;
         case 25 -> 13;
         case 26 -> 0;
         case 27 -> 7;
         case 28 -> 42;
         case 29 -> 18;
         case 30 -> 34;
         case 31 -> 58;
         case 32 -> 21;
         case 33 -> 46;
         case 34 -> 55;
         case 35 -> 10;
         case 36 -> 62;
         case 37 -> 44;
         case 38 -> 14;
         case 39 -> 27;
         case 40 -> 12;
         case 41 -> 43;
         case 42 -> 36;
         case 43 -> 57;
         case 44 -> 31;
         case 45 -> 20;
         case 46 -> 61;
         case 47 -> 25;
         case 48 -> 30;
         case 49 -> 49;
         case 50 -> 28;
         case 51 -> 54;
         case 52 -> 16;
         case 53 -> 37;
         case 54 -> 41;
         case 55 -> 33;
         case 56 -> 29;
         case 57 -> 32;
         case 58 -> 15;
         case 59 -> 45;
         case 60 -> 4;
         case 61 -> 53;
         case 62 -> 11;
         default -> 48;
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
      e[0] = "I\u001c:u";
      e[1] = "\u0002PS\u0010";
      e[2] = "=$H\u000f";
      e[3] = boolean.class;
      f[3] = "java/lang/Boolean";
      e[4] = void.class;
      f[4] = "java/lang/Void";
      e[5] = int.class;
      f[5] = "java/lang/Integer";
      e[6] = "f\u0000AlLdm\u000fP#-jf\u0004Ty";
      e[7] = "P\u00145H^\n\u000fFj5\fiT\u0012h\n\nP\nF5KePU\u0016kZ\\\u000e\u0001K*5";
      e[8] = "H~71\u0002i\u001f323{}q5c>\u001dj\u0018inj\u0012\u0005Jb38\u000b4\u00173ja{";
      e[9] = "r\u0017C35\u000e-E\u001cNMmtJO51\u00004CXv\u000e";
      e[10] = "i4OWa?6f\u0010*\u0000\\oiCQe1/`T\u0012Zg95GZk:hl\u001e*";
      e[11] = "FN\rt^>\u0011\u0003\bv'2\u007f\u0005Y{A=\u0016YT/NR";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4], false, pe.class.getClassLoader());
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
            var12 = b(486301674672069L, 0L);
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
            var23 = b(486301674672069L, 0L);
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
            var23 = b(486301674672069L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'E' && var8 != 252 && var8 != 239 && var8 != 206) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'm') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 243) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'E') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 252) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 239) {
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

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/pe" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
