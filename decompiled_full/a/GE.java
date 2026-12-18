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
import java.util.HashMap;
import java.util.List;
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
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.state.level.LevelRenderState;
import net.minecraft.world.phys.Vec3;

public class GE {
   public static final GE b;
   private final xg m = new xg();
   private final CN6 J = new CN6();
   private final PoseStack A = new PoseStack();
   private static final long a = odd.Vc(MethodHandles.lookup().lookupClass());
   private static final long[] c;
   private static final ConcurrentMap d;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[7];
   private static final String[] g = new String[7];

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public void H(LevelRenderState var1, SubmitNodeCollector var2) {
      long var3 = a ^ 59507632127341L;
      long var5 = var3 ^ 25513252509554L;
      boolean var7 = b<"ú">(-4774345061121344840L, var3);
      if (V3.p.level != null) {
         int var14;
         int var10000 = var14 = QO.j();

         int var15;
         label128: {
            label127: {
               label133: {
                  try {
                     if (!var7) {
                        break label127;
                     }

                     if (var10000 != 0) {
                        break label133;
                     }
                  } catch (Pl var25) {
                     throw b<"ú">(var25, -4774166546892987038L, var3);
                  }

                  var15 = var14 ^ a<"t">(15038, 5856248670602896145L ^ var3);

                  try {
                     if (var7) {
                        break label128;
                     }
                  } catch (Pl var24) {
                     throw b<"ú">(var24, -4774166546892987038L, var3);
                  }
               }

               try {
                  var10000 = var14 ^ a<"t">(23035, 8631370953601073238L ^ var3);
               } catch (Pl var18) {
                  throw b<"ú">(var18, -4774166546892987038L, var3);
               }
            }

            var15 = var10000;
            if (!var7) {
               return;
            }
         }

         label113:
         while (true) {
            switch (var15 ^ var14 ^ a<"t">(464, 3772128830900639864L ^ var3)) {
               case 0:
               case 3:
                  var28 = var2;
                  break label113;
               case 4:
                  return;
               case 5:
                  var10000 = C0l.X();
                  int var10001 = var10000;
                  if (var7) {
                     var14 = var10000;
                     if (var10000 != 0) {
                        var15 = var14 ^ a<"t">(11533, 9068440842974966948L ^ var3);

                        try {
                           if (var7) {
                              break;
                           }
                        } catch (Pl var22) {
                           throw b<"ú">(var22, -4774166546892987038L, var3);
                        }
                     }

                     try {
                        var10000 = var14;
                        var10001 = a<"t">(464, 3772128830900639864L ^ var3);
                     } catch (Pl var17) {
                        throw b<"ú">(var17, -4774166546892987038L, var3);
                     }
                  }

                  var15 = var10000 ^ var10001;

                  try {
                     if (var7) {
                        break;
                     }
                  } catch (Pl var21) {
                     throw b<"ú">(var21, -4774166546892987038L, var3);
                  }
               case 2:
                  label136: {
                     try {
                        var10000 = C0l.S();
                        if (!var7) {
                           break label136;
                        }
                     } catch (Pl var23) {
                        throw b<"ú">(var23, -4774166546892987038L, var3);
                     }

                     var14 = var10000;
                     if (var10000 == 0) {
                        var15 = var14 ^ a<"t">(7128, 6946750408288567926L ^ var3);

                        try {
                           if (var7) {
                              break;
                           }
                        } catch (Pl var20) {
                           throw b<"ú">(var20, -4774166546892987038L, var3);
                        }
                     }

                     try {
                        var10000 = var14 ^ a<"t">(10770, 5753830010564555710L ^ var3);
                     } catch (Pl var16) {
                        throw b<"ú">(var16, -4774166546892987038L, var3);
                     }
                  }

                  var15 = var10000;
                  if (var7) {
                     break;
                  }
               case 1:
                  var28 = k3.s.q();
                  break label113;
               default:
                  throw null;
            }
         }

         SubmitNodeCollector var8 = var28;
         Vec3 var9 = var1.cameraRenderState.pos;
         List var10 = var1.entityRenderStates;
         int var11 = 0;

         while (var11 < var10.size()) {
            Object var13 = var10.get(var11);

            label76: {
               label75: {
                  try {
                     if (!var7) {
                        break label76;
                     }

                     if (!(var13 instanceof AvatarRenderState)) {
                        break label75;
                     }
                  } catch (Pl var19) {
                     throw b<"ú">(var19, -4774166546892987038L, var3);
                  }

                  AvatarRenderState var12 = (AvatarRenderState)var13;
                  double var10002 = var12.x - var9.x();
                  double var10003 = var12.y - var9.y();
                  double var10004 = var12.z - var9.z();
                  PoseStack var10005 = this.A;
                  Object[] var10010 = new Object[]{null, null, null, null, null, null, null, var5};
                  var10010[6] = true;
                  var10010[5] = var8;
                  var10010[4] = var10005;
                  var10010[3] = var10004;
                  var10010[2] = var10003;
                  var10010[1] = var10002;
                  var10010[0] = var12;
                  this.A(var10010);
               }

               var11++;
            }

            if (!var7) {
               break;
            }
         }
      }
   }

   public void b(EntityRenderState param1, double param2, double param4, double param6, PoseStack param8, SubmitNodeCollector param9) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/GE.a J
      // 03: ldc2_w 23766501709656
      // 06: lxor
      // 07: lstore 10
      // 09: lload 10
      // 0b: dup2
      // 0c: ldc2_w 57960163720519
      // 0f: lxor
      // 10: lstore 12
      // 12: pop2
      // 13: ldc2_w -2915168212287303539
      // 16: lload 10
      // 18: invokedynamic ú (JJ)Z bsm=a/GE.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d: istore 14
      // 1f: getstatic a/V3.p Lnet/minecraft/client/Minecraft;
      // 22: getfield net/minecraft/client/Minecraft.level Lnet/minecraft/client/multiplayer/ClientLevel;
      // 25: ifnull 4f
      // 28: invokestatic a/QO.j ()Z
      // 2b: iload 14
      // 2d: ifeq 67
      // 30: goto 3e
      // 33: ldc2_w -2914986386639450281
      // 36: lload 10
      // 38: invokedynamic ú (Ljava/lang/Object;JJ)La/Pl; bsm=a/GE.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d: athrow
      // 3e: ifne 50
      // 41: goto 4f
      // 44: ldc2_w -2914986386639450281
      // 47: lload 10
      // 49: invokedynamic ú (Ljava/lang/Object;JJ)La/Pl; bsm=a/GE.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e: athrow
      // 4f: return
      // 50: aload 1
      // 51: iload 14
      // 53: ifeq 6b
      // 56: instanceof net/minecraft/client/renderer/entity/state/AvatarRenderState
      // 59: goto 67
      // 5c: ldc2_w -2914986386639450281
      // 5f: lload 10
      // 61: invokedynamic ú (Ljava/lang/Object;JJ)La/Pl; bsm=a/GE.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 66: athrow
      // 67: ifeq c4
      // 6a: aload 1
      // 6b: checkcast net/minecraft/client/renderer/entity/state/AvatarRenderState
      // 6e: astore 15
      // 70: aload 0
      // 71: aload 15
      // 73: dload 2
      // 74: dload 4
      // 76: dload 6
      // 78: aload 8
      // 7a: aload 9
      // 7c: bipush 0
      // 7d: lload 12
      // 7f: bipush 8
      // 81: anewarray 4
      // 84: dup_x2
      // 85: dup_x2
      // 86: pop
      // 87: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 8a: bipush 7
      // 8c: swap
      // 8d: aastore
      // 8e: dup_x1
      // 8f: swap
      // 90: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 93: bipush 6
      // 95: swap
      // 96: aastore
      // 97: dup_x1
      // 98: swap
      // 99: bipush 5
      // 9a: swap
      // 9b: aastore
      // 9c: dup_x1
      // 9d: swap
      // 9e: bipush 4
      // 9f: swap
      // a0: aastore
      // a1: dup_x2
      // a2: dup_x2
      // a3: pop
      // a4: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // a7: bipush 3
      // a8: swap
      // a9: aastore
      // aa: dup_x2
      // ab: dup_x2
      // ac: pop
      // ad: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // b0: bipush 2
      // b1: swap
      // b2: aastore
      // b3: dup_x2
      // b4: dup_x2
      // b5: pop
      // b6: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // b9: bipush 1
      // ba: swap
      // bb: aastore
      // bc: dup_x1
      // bd: swap
      // be: bipush 0
      // bf: swap
      // c0: aastore
      // c1: invokevirtual a/GE.A ([Ljava/lang/Object;)V
      // c4: return
      // try (14 -> 20): 21 a/Pl
      // try (17 -> 26): 27 a/Pl
      // try (32 -> 36): 37 a/Pl
   }

   private void A(Object[] param1) {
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
      // 004: checkcast com/mojang/blaze3d/vertex/PoseStack
      // 007: astore 12
      // 009: dup
      // 00a: bipush 6
      // 00c: aaload
      // 00d: checkcast java/lang/Boolean
      // 010: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 013: istore 11
      // 015: dup
      // 016: bipush 1
      // 017: aaload
      // 018: checkcast java/lang/Double
      // 01b: invokevirtual java/lang/Double.doubleValue ()D
      // 01e: dstore 5
      // 020: dup
      // 021: bipush 2
      // 022: aaload
      // 023: checkcast java/lang/Double
      // 026: invokevirtual java/lang/Double.doubleValue ()D
      // 029: dstore 7
      // 02b: dup
      // 02c: bipush 7
      // 02e: aaload
      // 02f: checkcast java/lang/Long
      // 032: invokevirtual java/lang/Long.longValue ()J
      // 035: lstore 2
      // 036: dup
      // 037: bipush 3
      // 038: aaload
      // 039: checkcast java/lang/Double
      // 03c: invokevirtual java/lang/Double.doubleValue ()D
      // 03f: dstore 9
      // 041: dup
      // 042: bipush 0
      // 043: aaload
      // 044: checkcast net/minecraft/client/renderer/entity/state/AvatarRenderState
      // 047: astore 4
      // 049: pop
      // 04a: getstatic a/GE.a J
      // 04d: lload 2
      // 04e: lxor
      // 04f: lstore 2
      // 050: lload 2
      // 051: dup2
      // 052: ldc2_w 38986525257560
      // 055: lxor
      // 056: dup2
      // 057: bipush 48
      // 059: lushr
      // 05a: l2i
      // 05b: istore 14
      // 05d: dup2
      // 05e: bipush 16
      // 060: lshl
      // 061: bipush 48
      // 063: lushr
      // 064: l2i
      // 065: istore 15
      // 067: dup2
      // 068: bipush 32
      // 06a: lshl
      // 06b: bipush 32
      // 06d: lushr
      // 06e: l2i
      // 06f: istore 16
      // 071: pop2
      // 072: pop2
      // 073: ldc2_w 7646660804523748632
      // 076: lload 2
      // 077: invokedynamic ú (JJ)Z bsm=a/GE.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07c: istore 17
      // 07e: aload 4
      // 080: getfield net/minecraft/client/renderer/entity/state/AvatarRenderState.isSpectator Z
      // 083: ifeq 091
      // 086: return
      // 087: ldc2_w 7646755768587334338
      // 08a: lload 2
      // 08b: invokedynamic ú (Ljava/lang/Object;JJ)La/Pl; bsm=a/GE.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 090: athrow
      // 091: getstatic a/V3.p Lnet/minecraft/client/Minecraft;
      // 094: getfield net/minecraft/client/Minecraft.level Lnet/minecraft/client/multiplayer/ClientLevel;
      // 097: aload 4
      // 099: getfield net/minecraft/client/renderer/entity/state/AvatarRenderState.id I
      // 09c: invokevirtual net/minecraft/client/multiplayer/ClientLevel.getEntity (I)Lnet/minecraft/world/entity/Entity;
      // 09f: astore 19
      // 0a1: aload 19
      // 0a3: iload 17
      // 0a5: ifeq 0ca
      // 0a8: instanceof net/minecraft/client/player/AbstractClientPlayer
      // 0ab: ifeq 0d4
      // 0ae: goto 0bb
      // 0b1: ldc2_w 7646755768587334338
      // 0b4: lload 2
      // 0b5: invokedynamic ú (Ljava/lang/Object;JJ)La/Pl; bsm=a/GE.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ba: athrow
      // 0bb: aload 19
      // 0bd: goto 0ca
      // 0c0: ldc2_w 7646755768587334338
      // 0c3: lload 2
      // 0c4: invokedynamic ú (Ljava/lang/Object;JJ)La/Pl; bsm=a/GE.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c9: athrow
      // 0ca: checkcast net/minecraft/client/player/AbstractClientPlayer
      // 0cd: astore 18
      // 0cf: iload 17
      // 0d1: ifne 0df
      // 0d4: return
      // 0d5: ldc2_w 7646755768587334338
      // 0d8: lload 2
      // 0d9: invokedynamic ú (Ljava/lang/Object;JJ)La/Pl; bsm=a/GE.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0de: athrow
      // 0df: getstatic a/V3.p Lnet/minecraft/client/Minecraft;
      // 0e2: invokevirtual net/minecraft/client/Minecraft.getEntityRenderDispatcher ()Lnet/minecraft/client/renderer/entity/EntityRenderDispatcher;
      // 0e5: aload 4
      // 0e7: invokevirtual net/minecraft/client/renderer/entity/EntityRenderDispatcher.getRenderer (Lnet/minecraft/client/renderer/entity/state/EntityRenderState;)Lnet/minecraft/client/renderer/entity/EntityRenderer;
      // 0ea: astore 20
      // 0ec: aload 20
      // 0ee: iload 17
      // 0f0: ifeq 115
      // 0f3: instanceof net/minecraft/client/renderer/entity/player/AvatarRenderer
      // 0f6: ifeq 11d
      // 0f9: goto 106
      // 0fc: ldc2_w 7646755768587334338
      // 0ff: lload 2
      // 100: invokedynamic ú (Ljava/lang/Object;JJ)La/Pl; bsm=a/GE.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 105: athrow
      // 106: aload 20
      // 108: goto 115
      // 10b: ldc2_w 7646755768587334338
      // 10e: lload 2
      // 10f: invokedynamic ú (Ljava/lang/Object;JJ)La/Pl; bsm=a/GE.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 114: athrow
      // 115: checkcast net/minecraft/client/renderer/entity/player/AvatarRenderer
      // 118: astore 19
      // 11a: goto 11e
      // 11d: return
      // 11e: aload 19
      // 120: aload 4
      // 122: invokevirtual net/minecraft/client/renderer/entity/player/AvatarRenderer.getRenderOffset (Lnet/minecraft/client/renderer/entity/state/AvatarRenderState;)Lnet/minecraft/world/phys/Vec3;
      // 125: astore 20
      // 127: iload 17
      // 129: aload 12
      // 12b: invokevirtual com/mojang/blaze3d/vertex/PoseStack.pushPose ()V
      // 12e: aload 12
      // 130: dload 5
      // 132: aload 20
      // 134: invokevirtual net/minecraft/world/phys/Vec3.x ()D
      // 137: dadd
      // 138: dload 7
      // 13a: aload 20
      // 13c: invokevirtual net/minecraft/world/phys/Vec3.y ()D
      // 13f: dadd
      // 140: dload 9
      // 142: aload 20
      // 144: invokevirtual net/minecraft/world/phys/Vec3.z ()D
      // 147: dadd
      // 148: invokevirtual com/mojang/blaze3d/vertex/PoseStack.translate (DDD)V
      // 14b: iload 14
      // 14d: i2s
      // 14e: iload 15
      // 150: i2s
      // 151: aload 19
      // 153: aload 4
      // 155: aload 12
      // 157: iload 16
      // 159: bipush 6
      // 15b: anewarray 4
      // 15e: dup_x1
      // 15f: swap
      // 160: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 163: bipush 5
      // 164: swap
      // 165: aastore
      // 166: dup_x1
      // 167: swap
      // 168: bipush 4
      // 169: swap
      // 16a: aastore
      // 16b: dup_x1
      // 16c: swap
      // 16d: bipush 3
      // 16e: swap
      // 16f: aastore
      // 170: dup_x1
      // 171: swap
      // 172: bipush 2
      // 173: swap
      // 174: aastore
      // 175: dup_x1
      // 176: swap
      // 177: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 17a: bipush 1
      // 17b: swap
      // 17c: aastore
      // 17d: dup_x1
      // 17e: swap
      // 17f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 182: bipush 0
      // 183: swap
      // 184: aastore
      // 185: invokestatic a/GE.d ([Ljava/lang/Object;)V
      // 188: aload 19
      // 18a: invokevirtual net/minecraft/client/renderer/entity/player/AvatarRenderer.getModel ()Lnet/minecraft/client/model/EntityModel;
      // 18d: checkcast net/minecraft/client/model/player/PlayerModel
      // 190: astore 21
      // 192: aload 21
      // 194: aload 4
      // 196: invokevirtual net/minecraft/client/model/player/PlayerModel.setupAnim (Lnet/minecraft/client/renderer/entity/state/AvatarRenderState;)V
      // 199: new a/dD
      // 19c: dup
      // 19d: aload 12
      // 19f: aload 1
      // 1a0: bipush 5
      // 1a1: aaload
      // 1a2: checkcast net/minecraft/client/renderer/SubmitNodeCollector
      // 1a5: aload 4
      // 1a7: getfield net/minecraft/client/renderer/entity/state/AvatarRenderState.lightCoords I
      // 1aa: aload 4
      // 1ac: aload 18
      // 1ae: aload 21
      // 1b0: aload 4
      // 1b2: getfield net/minecraft/client/renderer/entity/state/AvatarRenderState.ageInTicks F
      // 1b5: invokespecial a/dD.<init> (Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;ILnet/minecraft/client/renderer/entity/state/AvatarRenderState;Lnet/minecraft/client/player/AbstractClientPlayer;Lnet/minecraft/client/model/player/PlayerModel;F)V
      // 1b8: astore 22
      // 1ba: lload 2
      // 1bb: ldc2_w -3271293164269905190
      // 1be: lcmp
      // 1bf: ifle 1d6
      // 1c2: ifeq 201
      // 1c5: aload 0
      // 1c6: getfield a/GE.m La/xg;
      // 1c9: aload 22
      // 1cb: invokevirtual a/xg.W (La/dD;)V
      // 1ce: lconst_0
      // 1cf: lload 2
      // 1d0: lcmp
      // 1d1: ifgt 201
      // 1d4: iload 11
      // 1d6: ifeq 1fc
      // 1d9: goto 1e6
      // 1dc: ldc2_w 7646755768587334338
      // 1df: lload 2
      // 1e0: invokedynamic ú (Ljava/lang/Object;JJ)La/Pl; bsm=a/GE.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e5: athrow
      // 1e6: aload 0
      // 1e7: getfield a/GE.J La/CN6;
      // 1ea: aload 22
      // 1ec: invokevirtual a/CN6.a (La/dD;)V
      // 1ef: goto 1fc
      // 1f2: ldc2_w 7646755768587334338
      // 1f5: lload 2
      // 1f6: invokedynamic ú (Ljava/lang/Object;JJ)La/Pl; bsm=a/GE.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fb: athrow
      // 1fc: aload 12
      // 1fe: invokevirtual com/mojang/blaze3d/vertex/PoseStack.popPose ()V
      // 201: return
      // try (75 -> 79): 79 a/Pl
      // try (89 -> 94): 95 a/Pl
      // try (92 -> 100): 101 a/Pl
      // try (107 -> 110): 110 a/Pl
      // try (119 -> 124): 125 a/Pl
      // try (122 -> 130): 131 a/Pl
      // try (231 -> 242): 243 a/Pl
      // try (232 -> 251): 252 a/Pl
   }

   private static void d(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 0
      // 01: dup
      // 02: bipush 3
      // 03: aaload
      // 04: checkcast net/minecraft/client/renderer/entity/state/AvatarRenderState
      // 07: astore 6
      // 09: dup
      // 0a: bipush 5
      // 0b: aaload
      // 0c: checkcast java/lang/Integer
      // 0f: invokevirtual java/lang/Integer.intValue ()I
      // 12: istore 1
      // 13: dup
      // 14: bipush 1
      // 15: aaload
      // 16: checkcast java/lang/Integer
      // 19: invokevirtual java/lang/Integer.intValue ()I
      // 1c: istore 2
      // 1d: dup
      // 1e: bipush 4
      // 1f: aaload
      // 20: checkcast com/mojang/blaze3d/vertex/PoseStack
      // 23: astore 5
      // 25: dup
      // 26: bipush 0
      // 27: aaload
      // 28: checkcast java/lang/Integer
      // 2b: invokevirtual java/lang/Integer.intValue ()I
      // 2e: istore 3
      // 2f: pop
      // 30: iload 3
      // 31: i2l
      // 32: bipush 48
      // 34: lshl
      // 35: iload 2
      // 36: i2l
      // 37: bipush 48
      // 39: lshl
      // 3a: bipush 16
      // 3c: lushr
      // 3d: lor
      // 3e: iload 1
      // 3f: i2l
      // 40: bipush 32
      // 42: lshl
      // 43: bipush 32
      // 45: lushr
      // 46: lor
      // 47: getstatic a/GE.a J
      // 4a: lxor
      // 4b: lstore 7
      // 4d: ldc2_w -4209693334343531886
      // 50: lload 7
      // 52: invokedynamic ú (JJ)Z bsm=a/GE.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57: aload 6
      // 59: getfield net/minecraft/client/renderer/entity/state/AvatarRenderState.bedOrientation Lnet/minecraft/core/Direction;
      // 5c: astore 10
      // 5e: istore 9
      // 60: aload 6
      // 62: iload 9
      // 64: ifeq b8
      // 67: getstatic net/minecraft/world/entity/Pose.SLEEPING Lnet/minecraft/world/entity/Pose;
      // 6a: invokevirtual net/minecraft/client/renderer/entity/state/AvatarRenderState.hasPose (Lnet/minecraft/world/entity/Pose;)Z
      // 6d: ifeq b6
      // 70: goto 7e
      // 73: ldc2_w -4209470848139748024
      // 76: lload 7
      // 78: invokedynamic ú (Ljava/lang/Object;JJ)La/Pl; bsm=a/GE.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7d: athrow
      // 7e: aload 10
      // 80: ifnull b6
      // 83: goto 91
      // 86: ldc2_w -4209470848139748024
      // 89: lload 7
      // 8b: invokedynamic ú (Ljava/lang/Object;JJ)La/Pl; bsm=a/GE.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 90: athrow
      // 91: aload 6
      // 93: getfield net/minecraft/client/renderer/entity/state/AvatarRenderState.eyeHeight F
      // 96: ldc_w 0.1
      // 99: fsub
      // 9a: fstore 11
      // 9c: aload 5
      // 9e: aload 10
      // a0: invokevirtual net/minecraft/core/Direction.getStepX ()I
      // a3: ineg
      // a4: i2f
      // a5: fload 11
      // a7: fmul
      // a8: fconst_0
      // a9: aload 10
      // ab: invokevirtual net/minecraft/core/Direction.getStepZ ()I
      // ae: ineg
      // af: i2f
      // b0: fload 11
      // b2: fmul
      // b3: invokevirtual com/mojang/blaze3d/vertex/PoseStack.translate (FFF)V
      // b6: aload 6
      // b8: getfield net/minecraft/client/renderer/entity/state/AvatarRenderState.scale F
      // bb: fstore 11
      // bd: aload 5
      // bf: fload 11
      // c1: fload 11
      // c3: fload 11
      // c5: invokevirtual com/mojang/blaze3d/vertex/PoseStack.scale (FFF)V
      // c8: aload 0
      // c9: bipush 2
      // ca: aaload
      // cb: checkcast net/minecraft/client/renderer/entity/LivingEntityRenderer
      // ce: astore 12
      // d0: aload 12
      // d2: aload 6
      // d4: aload 5
      // d6: aload 6
      // d8: getfield net/minecraft/client/renderer/entity/state/AvatarRenderState.bodyRot F
      // db: fload 11
      // dd: invokevirtual net/minecraft/client/renderer/entity/LivingEntityRenderer.setupRotations (Lnet/minecraft/client/renderer/entity/state/LivingEntityRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;FF)V
      // e0: aload 5
      // e2: ldc_w -1.0
      // e5: ldc_w -1.0
      // e8: fconst_1
      // e9: invokevirtual com/mojang/blaze3d/vertex/PoseStack.scale (FFF)V
      // ec: aload 12
      // ee: aload 6
      // f0: aload 5
      // f2: invokevirtual net/minecraft/client/renderer/entity/LivingEntityRenderer.scale (Lnet/minecraft/client/renderer/entity/state/LivingEntityRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;)V
      // f5: aload 5
      // f7: fconst_0
      // f8: ldc_w -1.501
      // fb: fconst_0
      // fc: invokevirtual com/mojang/blaze3d/vertex/PoseStack.translate (FFF)V
      // ff: return
      // try (58 -> 64): 65 a/Pl
      // try (61 -> 71): 72 a/Pl
   }

   static {
      a();
      long var0 = a ^ 13531759670592L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[6];
      int var5 = 0;
      String var6 = "ºyvg\u0099ã\f8;m2Á¼+$¤åÒD¥Ï0\u0017Ï\u009bü\u008fÑ¬KÂ½";
      int var7 = "ºyvg\u0099ã\f8;m2Á¼+$¤åÒD¥Ï0\u0017Ï\u009bü\u008fÑ¬KÂ½".length();
      byte var4 = 0;

      label23:
      while (true) {
         int var10001 = var4;
         var4 += 8;
         byte[] var9 = var6.substring(var10001, var4).getBytes("ISO-8859-1");
         long[] var14 = var8;
         var10001 = var5++;
         long var17 = (var9[0] & 255L) << 56
            | (var9[1] & 255L) << 48
            | (var9[2] & 255L) << 40
            | (var9[3] & 255L) << 32
            | (var9[4] & 255L) << 24
            | (var9[5] & 255L) << 16
            | (var9[6] & 255L) << 8
            | var9[7] & 255L;
         byte var19 = -1;

         while (true) {
            long var10 = var17;
            byte[] var12 = var2.doFinal(
               new byte[]{
                  (byte)(var10 >>> 56),
                  (byte)(var10 >>> 48),
                  (byte)(var10 >>> 40),
                  (byte)(var10 >>> 32),
                  (byte)(var10 >>> 24),
                  (byte)(var10 >>> 16),
                  (byte)(var10 >>> 8),
                  (byte)var10
               }
            );
            long var21 = (var12[0] & 255L) << 56
               | (var12[1] & 255L) << 48
               | (var12[2] & 255L) << 40
               | (var12[3] & 255L) << 32
               | (var12[4] & 255L) << 24
               | (var12[5] & 255L) << 16
               | (var12[6] & 255L) << 8
               | var12[7] & 255L;
            switch (var19) {
               case 0:
                  var14[var10001] = var21;
                  if (var4 >= var7) {
                     c = var8;
                     d = new ConcurrentHashMap();
                     b = new GE();
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var21;
                  if (var4 < var7) {
                     continue label23;
                  }

                  var6 = "B\u0007VÕ:\u000bÃî\u008aäàÉÑ\u0099g\u00ad";
                  var7 = "B\u0007VÕ:\u000bÃî\u008aäàÉÑ\u0099g\u00ad".length();
                  var4 = 0;
            }

            byte var16 = var4;
            var4 += 8;
            var9 = var6.substring(var16, var4).getBytes("ISO-8859-1");
            var14 = var8;
            var10001 = var5++;
            var17 = (var9[0] & 255L) << 56
               | (var9[1] & 255L) << 48
               | (var9[2] & 255L) << 40
               | (var9[3] & 255L) << 32
               | (var9[4] & 255L) << 24
               | (var9[5] & 255L) << 16
               | (var9[6] & 255L) << 8
               | var9[7] & 255L;
            var19 = 0;
         }
      }
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 9234;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = d.get(var14);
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
      long var5 = c[var3];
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
      Object[] var9 = (Object[])e.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            e.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/GE", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = d.putIfAbsent(var14, var17);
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
         throw new RuntimeException("a/GE" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (g[var4] != null) {
         return var4;
      }

      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 25;
         case 1 -> 43;
         case 2 -> 45;
         case 3 -> 15;
         case 4 -> 12;
         case 5 -> 46;
         case 6 -> 8;
         case 7 -> 32;
         case 8 -> 63;
         case 9 -> 53;
         case 10 -> 2;
         case 11 -> 9;
         case 12 -> 56;
         case 13 -> 26;
         case 14 -> 60;
         case 15 -> 48;
         case 16 -> 47;
         case 17 -> 35;
         case 18 -> 3;
         case 19 -> 57;
         case 20 -> 11;
         case 21 -> 38;
         case 22 -> 62;
         case 23 -> 31;
         case 24 -> 6;
         case 25 -> 16;
         case 26 -> 50;
         case 27 -> 49;
         case 28 -> 29;
         case 29 -> 40;
         case 30 -> 55;
         case 31 -> 5;
         case 32 -> 14;
         case 33 -> 22;
         case 34 -> 10;
         case 35 -> 30;
         case 36 -> 28;
         case 37 -> 36;
         case 38 -> 1;
         case 39 -> 0;
         case 40 -> 7;
         case 41 -> 44;
         case 42 -> 24;
         case 43 -> 19;
         case 44 -> 59;
         case 45 -> 54;
         case 46 -> 58;
         case 47 -> 61;
         case 48 -> 21;
         case 49 -> 18;
         case 50 -> 51;
         case 51 -> 34;
         case 52 -> 33;
         case 53 -> 13;
         case 54 -> 20;
         case 55 -> 39;
         case 56 -> 52;
         case 57 -> 42;
         case 58 -> 27;
         case 59 -> 37;
         case 60 -> 23;
         case 61 -> 17;
         case 62 -> 4;
         default -> 41;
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

      g[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      f[0] = "$n%<";
      f[1] = "\u0005\u0013[Q";
      f[2] = "@d\u0019E";
      f[3] = boolean.class;
      g[3] = "java/lang/Boolean";
      f[4] = "{\u0016L3V\u0017p\u0019]|7\u0019{\u0012Y&";
      f[5] = "V .SY\u000f\u0015f1Gc\u001eod/Q\u0018\u0011\u0002/,W\\l";
      f[6] = "h\u000fe\u0006S18\fd<QTlInCEijF4]8mk\u001czA\u0005kdFd<";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, GE.class.getClassLoader());
            f[var4] = var5;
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
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = g[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            f[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  f[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(282922556508308L, 0L);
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
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = g[var4];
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
            f[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(282922556508308L, 0L);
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
                  f[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(282922556508308L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 181 && var8 != 'q' && var8 != 229 && var8 != 192) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'H') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 250) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 181) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'q') {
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
         throw new RuntimeException("a/GE" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
