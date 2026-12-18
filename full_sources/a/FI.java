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
import net.minecraft.network.PacketListener;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket.Action;

public class FI {
   private static final byte K;
   static final lI<oC, Action> Q;
   private static final long a = odd.Ko(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[8];
   private static final String[] c = new String[8];

   public static Di z(Packet<?> param0, PacketListener param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/FI.a J
      // 003: ldc2_w 40518614205825
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 3753330117779255700
      // 00b: lload 2
      // 00c: invokedynamic r (JJ)I bsm=a/FI.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: aload 0
      // 012: dup
      // 013: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 016: pop
      // 017: astore 5
      // 019: bipush 0
      // 01a: istore 6
      // 01c: istore 4
      // 01e: aload 5
      // 020: iload 4
      // 022: ifne 0dd
      // 025: iload 6
      // 027: invokedynamic typeSwitch (Lnet/minecraft/network/protocol/Packet;I)I bsm=java/lang/runtime/SwitchBootstraps.typeSwitch (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ net/minecraft/network/protocol/game/ClientboundEntityEventPacket, net/minecraft/network/protocol/game/ClientboundSetEntityMotionPacket, net/minecraft/network/protocol/game/ClientboundDamageEventPacket, net/minecraft/network/protocol/common/ClientboundDisconnectPacket, net/minecraft/network/protocol/game/ClientboundLevelChunkWithLightPacket, net/minecraft/network/protocol/game/ClientboundSoundPacket, net/minecraft/network/protocol/game/ClientboundPlayerPositionPacket, net/minecraft/network/protocol/game/ClientboundMoveEntityPacket, net/minecraft/network/protocol/game/ClientboundAnimatePacket, net/minecraft/network/protocol/game/ClientboundTeleportEntityPacket, net/minecraft/network/protocol/game/ClientboundEntityPositionSyncPacket, net/minecraft/network/protocol/game/ClientboundSetHealthPacket, net/minecraft/network/protocol/game/ClientboundBundlePacket, net/minecraft/network/protocol/game/ClientboundLightUpdatePacket, net/minecraft/network/protocol/game/ClientboundLevelEventPacket, net/minecraft/network/protocol/game/ClientboundBlockEventPacket, net/minecraft/network/protocol/game/ClientboundSetHeldSlotPacket, net/minecraft/network/protocol/game/ClientboundPlayerRotationPacket, net/minecraft/network/protocol/common/ClientboundResourcePackPushPacket, net/minecraft/network/protocol/game/ClientboundGameEventPacket, net/minecraft/network/protocol/game/ClientboundBlockEntityDataPacket, net/minecraft/network/protocol/game/ClientboundSetEntityDataPacket, net/minecraft/network/protocol/common/ClientboundPingPacket, net/minecraft/network/protocol/game/ClientboundSetTimePacket, net/minecraft/network/protocol/game/ClientboundContainerClosePacket, net/minecraft/network/protocol/game/ClientboundOpenScreenPacket, net/minecraft/network/protocol/game/ClientboundSystemChatPacket, net/minecraft/network/protocol/game/ClientboundPlayerChatPacket, net/minecraft/network/protocol/game/ClientboundDeleteChatPacket, net/minecraft/network/protocol/game/ClientboundSetPlayerTeamPacket, net/minecraft/network/protocol/game/ClientboundDisguisedChatPacket, net/minecraft/network/protocol/game/ClientboundCustomChatCompletionsPacket, net/minecraft/network/protocol/game/ClientboundHurtAnimationPacket, net/minecraft/network/protocol/game/ClientboundExplodePacket ]
      // 02c: tableswitch 855 0 33 162 195 215 235 255 275 295 315 335 355 375 395 415 435 455 475 495 515 535 555 575 595 615 635 655 675 695 715 735 755 775 795 815 835
      // 0c4: ldc2_w 3753451731159329888
      // 0c7: lload 2
      // 0c8: invokedynamic r (Ljava/lang/Object;JJ)La/Pl; bsm=a/FI.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cd: athrow
      // 0ce: aload 5
      // 0d0: goto 0dd
      // 0d3: ldc2_w 3753451731159329888
      // 0d6: lload 2
      // 0d7: invokedynamic r (Ljava/lang/Object;JJ)La/Pl; bsm=a/FI.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dc: athrow
      // 0dd: checkcast net/minecraft/network/protocol/game/ClientboundEntityEventPacket
      // 0e0: astore 7
      // 0e2: new a/p4
      // 0e5: dup
      // 0e6: aload 7
      // 0e8: aload 1
      // 0e9: invokespecial a/p4.<init> (Lnet/minecraft/network/protocol/game/ClientboundEntityEventPacket;Lnet/minecraft/network/PacketListener;)V
      // 0ec: goto 38c
      // 0ef: aload 5
      // 0f1: checkcast net/minecraft/network/protocol/game/ClientboundSetEntityMotionPacket
      // 0f4: astore 8
      // 0f6: new a/OF
      // 0f9: dup
      // 0fa: aload 8
      // 0fc: aload 1
      // 0fd: invokespecial a/OF.<init> (Lnet/minecraft/network/protocol/game/ClientboundSetEntityMotionPacket;Lnet/minecraft/network/PacketListener;)V
      // 100: goto 38c
      // 103: aload 5
      // 105: checkcast net/minecraft/network/protocol/game/ClientboundDamageEventPacket
      // 108: astore 9
      // 10a: new a/wL
      // 10d: dup
      // 10e: aload 9
      // 110: aload 1
      // 111: invokespecial a/wL.<init> (Lnet/minecraft/network/protocol/game/ClientboundDamageEventPacket;Lnet/minecraft/network/PacketListener;)V
      // 114: goto 38c
      // 117: aload 5
      // 119: checkcast net/minecraft/network/protocol/common/ClientboundDisconnectPacket
      // 11c: astore 10
      // 11e: new a/Dc
      // 121: dup
      // 122: aload 10
      // 124: aload 1
      // 125: invokespecial a/Dc.<init> (Lnet/minecraft/network/protocol/common/ClientboundDisconnectPacket;Lnet/minecraft/network/PacketListener;)V
      // 128: goto 38c
      // 12b: aload 5
      // 12d: checkcast net/minecraft/network/protocol/game/ClientboundLevelChunkWithLightPacket
      // 130: astore 11
      // 132: new a/wM
      // 135: dup
      // 136: aload 11
      // 138: aload 1
      // 139: invokespecial a/wM.<init> (Lnet/minecraft/network/protocol/game/ClientboundLevelChunkWithLightPacket;Lnet/minecraft/network/PacketListener;)V
      // 13c: goto 38c
      // 13f: aload 5
      // 141: checkcast net/minecraft/network/protocol/game/ClientboundSoundPacket
      // 144: astore 12
      // 146: new a/I7
      // 149: dup
      // 14a: aload 12
      // 14c: aload 1
      // 14d: invokespecial a/I7.<init> (Lnet/minecraft/network/protocol/game/ClientboundSoundPacket;Lnet/minecraft/network/PacketListener;)V
      // 150: goto 38c
      // 153: aload 5
      // 155: checkcast net/minecraft/network/protocol/game/ClientboundPlayerPositionPacket
      // 158: astore 13
      // 15a: new a/C0M
      // 15d: dup
      // 15e: aload 13
      // 160: aload 1
      // 161: invokespecial a/C0M.<init> (Lnet/minecraft/network/protocol/game/ClientboundPlayerPositionPacket;Lnet/minecraft/network/PacketListener;)V
      // 164: goto 38c
      // 167: aload 5
      // 169: checkcast net/minecraft/network/protocol/game/ClientboundMoveEntityPacket
      // 16c: astore 14
      // 16e: new a/RP
      // 171: dup
      // 172: aload 14
      // 174: aload 1
      // 175: invokespecial a/RP.<init> (Lnet/minecraft/network/protocol/game/ClientboundMoveEntityPacket;Lnet/minecraft/network/PacketListener;)V
      // 178: goto 38c
      // 17b: aload 5
      // 17d: checkcast net/minecraft/network/protocol/game/ClientboundAnimatePacket
      // 180: astore 15
      // 182: new a/Fz
      // 185: dup
      // 186: aload 15
      // 188: aload 1
      // 189: invokespecial a/Fz.<init> (Lnet/minecraft/network/protocol/game/ClientboundAnimatePacket;Lnet/minecraft/network/PacketListener;)V
      // 18c: goto 38c
      // 18f: aload 5
      // 191: checkcast net/minecraft/network/protocol/game/ClientboundTeleportEntityPacket
      // 194: astore 16
      // 196: new a/CEQ
      // 199: dup
      // 19a: aload 16
      // 19c: aload 1
      // 19d: invokespecial a/CEQ.<init> (Lnet/minecraft/network/protocol/game/ClientboundTeleportEntityPacket;Lnet/minecraft/network/PacketListener;)V
      // 1a0: goto 38c
      // 1a3: aload 5
      // 1a5: checkcast net/minecraft/network/protocol/game/ClientboundEntityPositionSyncPacket
      // 1a8: astore 17
      // 1aa: new a/F
      // 1ad: dup
      // 1ae: aload 17
      // 1b0: aload 1
      // 1b1: invokespecial a/F.<init> (Lnet/minecraft/network/protocol/game/ClientboundEntityPositionSyncPacket;Lnet/minecraft/network/PacketListener;)V
      // 1b4: goto 38c
      // 1b7: aload 5
      // 1b9: checkcast net/minecraft/network/protocol/game/ClientboundSetHealthPacket
      // 1bc: astore 18
      // 1be: new a/XO
      // 1c1: dup
      // 1c2: aload 18
      // 1c4: aload 1
      // 1c5: invokespecial a/XO.<init> (Lnet/minecraft/network/protocol/game/ClientboundSetHealthPacket;Lnet/minecraft/network/PacketListener;)V
      // 1c8: goto 38c
      // 1cb: aload 5
      // 1cd: checkcast net/minecraft/network/protocol/game/ClientboundBundlePacket
      // 1d0: astore 19
      // 1d2: new a/B0
      // 1d5: dup
      // 1d6: aload 19
      // 1d8: aload 1
      // 1d9: invokespecial a/B0.<init> (Lnet/minecraft/network/protocol/game/ClientboundBundlePacket;Lnet/minecraft/network/PacketListener;)V
      // 1dc: goto 38c
      // 1df: aload 5
      // 1e1: checkcast net/minecraft/network/protocol/game/ClientboundLightUpdatePacket
      // 1e4: astore 20
      // 1e6: new a/ep
      // 1e9: dup
      // 1ea: aload 20
      // 1ec: aload 1
      // 1ed: invokespecial a/ep.<init> (Lnet/minecraft/network/protocol/game/ClientboundLightUpdatePacket;Lnet/minecraft/network/PacketListener;)V
      // 1f0: goto 38c
      // 1f3: aload 5
      // 1f5: checkcast net/minecraft/network/protocol/game/ClientboundLevelEventPacket
      // 1f8: astore 21
      // 1fa: new a/GI
      // 1fd: dup
      // 1fe: aload 21
      // 200: aload 1
      // 201: invokespecial a/GI.<init> (Lnet/minecraft/network/protocol/game/ClientboundLevelEventPacket;Lnet/minecraft/network/PacketListener;)V
      // 204: goto 38c
      // 207: aload 5
      // 209: checkcast net/minecraft/network/protocol/game/ClientboundBlockEventPacket
      // 20c: astore 22
      // 20e: new a/S1
      // 211: dup
      // 212: aload 22
      // 214: aload 1
      // 215: invokespecial a/S1.<init> (Lnet/minecraft/network/protocol/game/ClientboundBlockEventPacket;Lnet/minecraft/network/PacketListener;)V
      // 218: goto 38c
      // 21b: aload 5
      // 21d: checkcast net/minecraft/network/protocol/game/ClientboundSetHeldSlotPacket
      // 220: astore 23
      // 222: new a/es
      // 225: dup
      // 226: aload 23
      // 228: aload 1
      // 229: invokespecial a/es.<init> (Lnet/minecraft/network/protocol/game/ClientboundSetHeldSlotPacket;Lnet/minecraft/network/PacketListener;)V
      // 22c: goto 38c
      // 22f: aload 5
      // 231: checkcast net/minecraft/network/protocol/game/ClientboundPlayerRotationPacket
      // 234: astore 24
      // 236: new a/ca
      // 239: dup
      // 23a: aload 24
      // 23c: aload 1
      // 23d: invokespecial a/ca.<init> (Lnet/minecraft/network/protocol/game/ClientboundPlayerRotationPacket;Lnet/minecraft/network/PacketListener;)V
      // 240: goto 38c
      // 243: aload 5
      // 245: checkcast net/minecraft/network/protocol/common/ClientboundResourcePackPushPacket
      // 248: astore 25
      // 24a: new a/ik
      // 24d: dup
      // 24e: aload 25
      // 250: aload 1
      // 251: invokespecial a/ik.<init> (Lnet/minecraft/network/protocol/common/ClientboundResourcePackPushPacket;Lnet/minecraft/network/PacketListener;)V
      // 254: goto 38c
      // 257: aload 5
      // 259: checkcast net/minecraft/network/protocol/game/ClientboundGameEventPacket
      // 25c: astore 26
      // 25e: new a/QT
      // 261: dup
      // 262: aload 26
      // 264: aload 1
      // 265: invokespecial a/QT.<init> (Lnet/minecraft/network/protocol/game/ClientboundGameEventPacket;Lnet/minecraft/network/PacketListener;)V
      // 268: goto 38c
      // 26b: aload 5
      // 26d: checkcast net/minecraft/network/protocol/game/ClientboundBlockEntityDataPacket
      // 270: astore 27
      // 272: new a/PV
      // 275: dup
      // 276: aload 27
      // 278: aload 1
      // 279: invokespecial a/PV.<init> (Lnet/minecraft/network/protocol/game/ClientboundBlockEntityDataPacket;Lnet/minecraft/network/PacketListener;)V
      // 27c: goto 38c
      // 27f: aload 5
      // 281: checkcast net/minecraft/network/protocol/game/ClientboundSetEntityDataPacket
      // 284: astore 28
      // 286: new a/EL
      // 289: dup
      // 28a: aload 28
      // 28c: aload 1
      // 28d: invokespecial a/EL.<init> (Lnet/minecraft/network/protocol/game/ClientboundSetEntityDataPacket;Lnet/minecraft/network/PacketListener;)V
      // 290: goto 38c
      // 293: aload 5
      // 295: checkcast net/minecraft/network/protocol/common/ClientboundPingPacket
      // 298: astore 29
      // 29a: new a/pn
      // 29d: dup
      // 29e: aload 29
      // 2a0: aload 1
      // 2a1: invokespecial a/pn.<init> (Lnet/minecraft/network/protocol/common/ClientboundPingPacket;Lnet/minecraft/network/PacketListener;)V
      // 2a4: goto 38c
      // 2a7: aload 5
      // 2a9: checkcast net/minecraft/network/protocol/game/ClientboundSetTimePacket
      // 2ac: astore 30
      // 2ae: new a/MC
      // 2b1: dup
      // 2b2: aload 30
      // 2b4: aload 1
      // 2b5: invokespecial a/MC.<init> (Lnet/minecraft/network/protocol/Packet;Lnet/minecraft/network/PacketListener;)V
      // 2b8: goto 38c
      // 2bb: aload 5
      // 2bd: checkcast net/minecraft/network/protocol/game/ClientboundContainerClosePacket
      // 2c0: astore 31
      // 2c2: new a/zh
      // 2c5: dup
      // 2c6: aload 31
      // 2c8: aload 1
      // 2c9: invokespecial a/zh.<init> (Lnet/minecraft/network/protocol/Packet;Lnet/minecraft/network/PacketListener;)V
      // 2cc: goto 38c
      // 2cf: aload 5
      // 2d1: checkcast net/minecraft/network/protocol/game/ClientboundOpenScreenPacket
      // 2d4: astore 32
      // 2d6: new a/rO
      // 2d9: dup
      // 2da: aload 32
      // 2dc: aload 1
      // 2dd: invokespecial a/rO.<init> (Lnet/minecraft/network/protocol/Packet;Lnet/minecraft/network/PacketListener;)V
      // 2e0: goto 38c
      // 2e3: aload 5
      // 2e5: checkcast net/minecraft/network/protocol/game/ClientboundSystemChatPacket
      // 2e8: astore 33
      // 2ea: new a/R1
      // 2ed: dup
      // 2ee: aload 33
      // 2f0: aload 1
      // 2f1: invokespecial a/R1.<init> (Lnet/minecraft/network/protocol/Packet;Lnet/minecraft/network/PacketListener;)V
      // 2f4: goto 38c
      // 2f7: aload 5
      // 2f9: checkcast net/minecraft/network/protocol/game/ClientboundPlayerChatPacket
      // 2fc: astore 34
      // 2fe: new a/iv
      // 301: dup
      // 302: aload 34
      // 304: aload 1
      // 305: invokespecial a/iv.<init> (Lnet/minecraft/network/protocol/Packet;Lnet/minecraft/network/PacketListener;)V
      // 308: goto 38c
      // 30b: aload 5
      // 30d: checkcast net/minecraft/network/protocol/game/ClientboundDeleteChatPacket
      // 310: astore 35
      // 312: new a/OH
      // 315: dup
      // 316: aload 35
      // 318: aload 1
      // 319: invokespecial a/OH.<init> (Lnet/minecraft/network/protocol/Packet;Lnet/minecraft/network/PacketListener;)V
      // 31c: goto 38c
      // 31f: aload 5
      // 321: checkcast net/minecraft/network/protocol/game/ClientboundSetPlayerTeamPacket
      // 324: astore 36
      // 326: new a/CL
      // 329: dup
      // 32a: aload 36
      // 32c: aload 1
      // 32d: invokespecial a/CL.<init> (Lnet/minecraft/network/protocol/Packet;Lnet/minecraft/network/PacketListener;)V
      // 330: goto 38c
      // 333: aload 5
      // 335: checkcast net/minecraft/network/protocol/game/ClientboundDisguisedChatPacket
      // 338: astore 37
      // 33a: new a/K0
      // 33d: dup
      // 33e: aload 37
      // 340: aload 1
      // 341: invokespecial a/K0.<init> (Lnet/minecraft/network/protocol/Packet;Lnet/minecraft/network/PacketListener;)V
      // 344: goto 38c
      // 347: aload 5
      // 349: checkcast net/minecraft/network/protocol/game/ClientboundCustomChatCompletionsPacket
      // 34c: astore 38
      // 34e: new a/RF
      // 351: dup
      // 352: aload 38
      // 354: aload 1
      // 355: invokespecial a/RF.<init> (Lnet/minecraft/network/protocol/Packet;Lnet/minecraft/network/PacketListener;)V
      // 358: goto 38c
      // 35b: aload 5
      // 35d: checkcast net/minecraft/network/protocol/game/ClientboundHurtAnimationPacket
      // 360: astore 39
      // 362: new a/bB
      // 365: dup
      // 366: aload 39
      // 368: aload 1
      // 369: invokespecial a/bB.<init> (Lnet/minecraft/network/protocol/Packet;Lnet/minecraft/network/PacketListener;)V
      // 36c: goto 38c
      // 36f: aload 5
      // 371: checkcast net/minecraft/network/protocol/game/ClientboundExplodePacket
      // 374: astore 40
      // 376: new a/p5
      // 379: dup
      // 37a: aload 40
      // 37c: aload 1
      // 37d: invokespecial a/p5.<init> (Lnet/minecraft/network/protocol/game/ClientboundExplodePacket;Lnet/minecraft/network/PacketListener;)V
      // 380: goto 38c
      // 383: new a/g9
      // 386: dup
      // 387: aload 0
      // 388: aload 1
      // 389: invokespecial a/g9.<init> (Lnet/minecraft/network/protocol/Packet;Lnet/minecraft/network/PacketListener;)V
      // 38c: areturn
      // try (15 -> 21): 21 a/Pl
      // try (18 -> 26): 27 a/Pl
   }

   public static dY b(Packet<?> param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/FI.a J
      // 003: ldc2_w 89467868019487
      // 006: lxor
      // 007: lstore 1
      // 008: ldc2_w -8464475808368765462
      // 00b: lload 1
      // 00c: invokedynamic r (JJ)I bsm=a/FI.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: aload 0
      // 012: dup
      // 013: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 016: pop
      // 017: astore 4
      // 019: istore 3
      // 01a: bipush 0
      // 01b: istore 5
      // 01d: aload 4
      // 01f: iload 3
      // 020: ifeq 0a9
      // 023: iload 5
      // 025: invokedynamic typeSwitch (Lnet/minecraft/network/protocol/Packet;I)I bsm=java/lang/runtime/SwitchBootstraps.typeSwitch (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ net/minecraft/network/protocol/game/ServerboundMovePlayerPacket, net/minecraft/network/protocol/game/ServerboundContainerClickPacket, net/minecraft/network/protocol/game/ServerboundUseItemPacket, net/minecraft/network/protocol/game/ServerboundInteractPacket, net/minecraft/network/protocol/game/ServerboundAttackPacket, net/minecraft/network/protocol/game/ServerboundSetCarriedItemPacket, net/minecraft/network/protocol/game/ServerboundPlayerCommandPacket, net/minecraft/network/protocol/game/ServerboundSwingPacket, net/minecraft/network/protocol/game/ServerboundUseItemOnPacket, net/minecraft/network/protocol/game/ServerboundPlayerActionPacket, net/minecraft/network/protocol/game/ServerboundContainerClosePacket, net/minecraft/network/protocol/game/ServerboundMoveVehiclePacket, net/minecraft/network/protocol/common/ServerboundResourcePackPacket, net/minecraft/network/protocol/common/ServerboundPongPacket, net/minecraft/network/protocol/game/ServerboundChatPacket, net/minecraft/network/protocol/game/ServerboundAcceptTeleportationPacket, net/minecraft/network/protocol/common/ServerboundKeepAlivePacket, net/minecraft/network/protocol/game/ServerboundSeenAdvancementsPacket, net/minecraft/network/protocol/game/ServerboundClientCommandPacket, net/minecraft/network/protocol/game/ServerboundContainerButtonClickPacket, net/minecraft/network/protocol/game/ServerboundSetCreativeModeSlotPacket, net/minecraft/network/protocol/game/ServerboundContainerSlotStateChangedPacket ]
      // 02a: tableswitch 543 0 21 112 144 163 182 201 220 239 258 277 296 315 334 353 372 391 410 429 448 467 486 505 524
      // 090: ldc2_w -8464368228020972802
      // 093: lload 1
      // 094: invokedynamic r (Ljava/lang/Object;JJ)La/Pl; bsm=a/FI.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 099: athrow
      // 09a: aload 4
      // 09c: goto 0a9
      // 09f: ldc2_w -8464368228020972802
      // 0a2: lload 1
      // 0a3: invokedynamic r (Ljava/lang/Object;JJ)La/Pl; bsm=a/FI.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a8: athrow
      // 0a9: checkcast net/minecraft/network/protocol/game/ServerboundMovePlayerPacket
      // 0ac: astore 6
      // 0ae: new a/f5
      // 0b1: dup
      // 0b2: aload 6
      // 0b4: invokespecial a/f5.<init> (Lnet/minecraft/network/protocol/game/ServerboundMovePlayerPacket;)V
      // 0b7: goto 251
      // 0ba: aload 4
      // 0bc: checkcast net/minecraft/network/protocol/game/ServerboundContainerClickPacket
      // 0bf: astore 7
      // 0c1: new a/ax
      // 0c4: dup
      // 0c5: aload 7
      // 0c7: invokespecial a/ax.<init> (Lnet/minecraft/network/protocol/game/ServerboundContainerClickPacket;)V
      // 0ca: goto 251
      // 0cd: aload 4
      // 0cf: checkcast net/minecraft/network/protocol/game/ServerboundUseItemPacket
      // 0d2: astore 8
      // 0d4: new a/wB
      // 0d7: dup
      // 0d8: aload 8
      // 0da: invokespecial a/wB.<init> (Lnet/minecraft/network/protocol/game/ServerboundUseItemPacket;)V
      // 0dd: goto 251
      // 0e0: aload 4
      // 0e2: checkcast net/minecraft/network/protocol/game/ServerboundInteractPacket
      // 0e5: astore 9
      // 0e7: new a/lC
      // 0ea: dup
      // 0eb: aload 9
      // 0ed: invokespecial a/lC.<init> (Lnet/minecraft/network/protocol/game/ServerboundInteractPacket;)V
      // 0f0: goto 251
      // 0f3: aload 4
      // 0f5: checkcast net/minecraft/network/protocol/game/ServerboundAttackPacket
      // 0f8: astore 10
      // 0fa: new a/CFg
      // 0fd: dup
      // 0fe: aload 10
      // 100: invokespecial a/CFg.<init> (Lnet/minecraft/network/protocol/game/ServerboundAttackPacket;)V
      // 103: goto 251
      // 106: aload 4
      // 108: checkcast net/minecraft/network/protocol/game/ServerboundSetCarriedItemPacket
      // 10b: astore 11
      // 10d: new a/dl
      // 110: dup
      // 111: aload 11
      // 113: invokespecial a/dl.<init> (Lnet/minecraft/network/protocol/game/ServerboundSetCarriedItemPacket;)V
      // 116: goto 251
      // 119: aload 4
      // 11b: checkcast net/minecraft/network/protocol/game/ServerboundPlayerCommandPacket
      // 11e: astore 12
      // 120: new a/zk
      // 123: dup
      // 124: aload 12
      // 126: invokespecial a/zk.<init> (Lnet/minecraft/network/protocol/game/ServerboundPlayerCommandPacket;)V
      // 129: goto 251
      // 12c: aload 4
      // 12e: checkcast net/minecraft/network/protocol/game/ServerboundSwingPacket
      // 131: astore 13
      // 133: new a/d6
      // 136: dup
      // 137: aload 13
      // 139: invokespecial a/d6.<init> (Lnet/minecraft/network/protocol/Packet;)V
      // 13c: goto 251
      // 13f: aload 4
      // 141: checkcast net/minecraft/network/protocol/game/ServerboundUseItemOnPacket
      // 144: astore 14
      // 146: new a/v9
      // 149: dup
      // 14a: aload 14
      // 14c: invokespecial a/v9.<init> (Lnet/minecraft/network/protocol/Packet;)V
      // 14f: goto 251
      // 152: aload 4
      // 154: checkcast net/minecraft/network/protocol/game/ServerboundPlayerActionPacket
      // 157: astore 15
      // 159: new a/QS
      // 15c: dup
      // 15d: aload 15
      // 15f: invokespecial a/QS.<init> (Lnet/minecraft/network/protocol/Packet;)V
      // 162: goto 251
      // 165: aload 4
      // 167: checkcast net/minecraft/network/protocol/game/ServerboundContainerClosePacket
      // 16a: astore 16
      // 16c: new a/_t
      // 16f: dup
      // 170: aload 16
      // 172: invokespecial a/_t.<init> (Lnet/minecraft/network/protocol/Packet;)V
      // 175: goto 251
      // 178: aload 4
      // 17a: checkcast net/minecraft/network/protocol/game/ServerboundMoveVehiclePacket
      // 17d: astore 17
      // 17f: new a/Mp
      // 182: dup
      // 183: aload 17
      // 185: invokespecial a/Mp.<init> (Lnet/minecraft/network/protocol/Packet;)V
      // 188: goto 251
      // 18b: aload 4
      // 18d: checkcast net/minecraft/network/protocol/common/ServerboundResourcePackPacket
      // 190: astore 18
      // 192: new a/Kt
      // 195: dup
      // 196: aload 18
      // 198: invokespecial a/Kt.<init> (Lnet/minecraft/network/protocol/Packet;)V
      // 19b: goto 251
      // 19e: aload 4
      // 1a0: checkcast net/minecraft/network/protocol/common/ServerboundPongPacket
      // 1a3: astore 19
      // 1a5: new a/J5
      // 1a8: dup
      // 1a9: aload 19
      // 1ab: invokespecial a/J5.<init> (Lnet/minecraft/network/protocol/Packet;)V
      // 1ae: goto 251
      // 1b1: aload 4
      // 1b3: checkcast net/minecraft/network/protocol/game/ServerboundChatPacket
      // 1b6: astore 20
      // 1b8: new a/Ip
      // 1bb: dup
      // 1bc: aload 20
      // 1be: invokespecial a/Ip.<init> (Lnet/minecraft/network/protocol/Packet;)V
      // 1c1: goto 251
      // 1c4: aload 4
      // 1c6: checkcast net/minecraft/network/protocol/game/ServerboundAcceptTeleportationPacket
      // 1c9: astore 21
      // 1cb: new a/aw
      // 1ce: dup
      // 1cf: aload 21
      // 1d1: invokespecial a/aw.<init> (Lnet/minecraft/network/protocol/Packet;)V
      // 1d4: goto 251
      // 1d7: aload 4
      // 1d9: checkcast net/minecraft/network/protocol/common/ServerboundKeepAlivePacket
      // 1dc: astore 22
      // 1de: new a/OA
      // 1e1: dup
      // 1e2: aload 22
      // 1e4: invokespecial a/OA.<init> (Lnet/minecraft/network/protocol/Packet;)V
      // 1e7: goto 251
      // 1ea: aload 4
      // 1ec: checkcast net/minecraft/network/protocol/game/ServerboundSeenAdvancementsPacket
      // 1ef: astore 23
      // 1f1: new a/bK
      // 1f4: dup
      // 1f5: aload 23
      // 1f7: invokespecial a/bK.<init> (Lnet/minecraft/network/protocol/Packet;)V
      // 1fa: goto 251
      // 1fd: aload 4
      // 1ff: checkcast net/minecraft/network/protocol/game/ServerboundClientCommandPacket
      // 202: astore 24
      // 204: new a/tE
      // 207: dup
      // 208: aload 24
      // 20a: invokespecial a/tE.<init> (Lnet/minecraft/network/protocol/Packet;)V
      // 20d: goto 251
      // 210: aload 4
      // 212: checkcast net/minecraft/network/protocol/game/ServerboundContainerButtonClickPacket
      // 215: astore 25
      // 217: new a/jj
      // 21a: dup
      // 21b: aload 25
      // 21d: invokespecial a/jj.<init> (Lnet/minecraft/network/protocol/Packet;)V
      // 220: goto 251
      // 223: aload 4
      // 225: checkcast net/minecraft/network/protocol/game/ServerboundSetCreativeModeSlotPacket
      // 228: astore 26
      // 22a: new a/Or
      // 22d: dup
      // 22e: aload 26
      // 230: invokespecial a/Or.<init> (Lnet/minecraft/network/protocol/Packet;)V
      // 233: goto 251
      // 236: aload 4
      // 238: checkcast net/minecraft/network/protocol/game/ServerboundContainerSlotStateChangedPacket
      // 23b: astore 27
      // 23d: new a/Ol
      // 240: dup
      // 241: aload 27
      // 243: invokespecial a/Ol.<init> (Lnet/minecraft/network/protocol/Packet;)V
      // 246: goto 251
      // 249: new a/C0j
      // 24c: dup
      // 24d: aload 0
      // 24e: invokespecial a/C0j.<init> (Lnet/minecraft/network/protocol/Packet;)V
      // 251: areturn
      // try (15 -> 21): 21 a/Pl
      // try (18 -> 26): 27 a/Pl
   }

   public static Packet<?> S(dY var0) {
      return ((NF)var0).packet();
   }

   public static void M(Di var0) {
      O0 var1 = (O0)var0;
      var1.packet().handle(var1.listener());
   }

   static {
      long var7 = a ^ 49042641141459L;
      long var9 = var7 ^ 59986800294619L;
      a();
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var7 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var7 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var4 = 7546513241296149979L;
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
      long var11 = (var6[0] & 255L) << 56
         | (var6[1] & 255L) << 48
         | (var6[2] & 255L) << 40
         | (var6[3] & 255L) << 32
         | (var6[4] & 255L) << 24
         | (var6[5] & 255L) << 16
         | (var6[6] & 255L) << 8
         | var6[7] & 255L;
      byte var10001 = -1;
      long var0 = var11;
      K = (byte)((int)var0);
      Q = new lI<>(var9, oC.class, Action.class);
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
         case 0 -> 41;
         case 1 -> 30;
         case 2 -> 1;
         case 3 -> 10;
         case 4 -> 45;
         case 5 -> 6;
         case 6 -> 59;
         case 7 -> 17;
         case 8 -> 8;
         case 9 -> 33;
         case 10 -> 24;
         case 11 -> 61;
         case 12 -> 7;
         case 13 -> 20;
         case 14 -> 53;
         case 15 -> 21;
         case 16 -> 36;
         case 17 -> 4;
         case 18 -> 37;
         case 19 -> 2;
         case 20 -> 48;
         case 21 -> 40;
         case 22 -> 13;
         case 23 -> 42;
         case 24 -> 0;
         case 25 -> 9;
         case 26 -> 12;
         case 27 -> 52;
         case 28 -> 44;
         case 29 -> 15;
         case 30 -> 28;
         case 31 -> 32;
         case 32 -> 22;
         case 33 -> 29;
         case 34 -> 19;
         case 35 -> 35;
         case 36 -> 3;
         case 37 -> 11;
         case 38 -> 49;
         case 39 -> 54;
         case 40 -> 27;
         case 41 -> 23;
         case 42 -> 34;
         case 43 -> 62;
         case 44 -> 43;
         case 45 -> 47;
         case 46 -> 57;
         case 47 -> 14;
         case 48 -> 31;
         case 49 -> 16;
         case 50 -> 51;
         case 51 -> 39;
         case 52 -> 56;
         case 53 -> 55;
         case 54 -> 63;
         case 55 -> 58;
         case 56 -> 5;
         case 57 -> 18;
         case 58 -> 26;
         case 59 -> 50;
         case 60 -> 25;
         case 61 -> 60;
         case 62 -> 46;
         default -> 38;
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
      b[0] = "\u0016\f5\u001c";
      b[1] = int.class;
      c[1] = "java/lang/Integer";
      b[2] = "L-Q^";
      b[3] = "(_S}";
      b[4] = "Z Yy=HQ/H6\\FZ$Ll";
      b[5] = "3\r\u0003\tx^!WGe['#\n\u001c\u0003rV,Q\u0006e";
      b[6] = "\u0011&dm\u000f\u0004\u0003| \u0001\u0005}\u0001!{g\u0005\f\u000eza\u0001";
      b[7] = "!=fQx&'/4Z\u00011\u0018xdZf`i?l]1X\"+hX9)e#o\u000f\u0001";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, FI.class.getClassLoader());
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
            var12 = b(323867009505861L, 0L);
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
            var23 = b(323867009505861L, 0L);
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
            var23 = b(323867009505861L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'H' && var8 != 'v' && var8 != 'J' && var8 != 217) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 234) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'r') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'H') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'v') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'J') {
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
         throw new RuntimeException("a/FI" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
