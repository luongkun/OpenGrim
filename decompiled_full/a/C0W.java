package a;

import com.mojang.authlib.GameProfile;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.file.Path;
import java.util.AbstractMap.SimpleImmutableEntry;
import net.minecraft.client.player.RemotePlayer;
import net.minecraft.client.server.IntegratedServer;
import org.jspecify.annotations.Nullable;

class C0W implements mx {
   private final sP d = new vv();
   private static final long a = odd.mo(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[8];
   private static final String[] c = new String[8];

   @Override
   public @Nullable z1 B() {
      return su.q(V3.p.player);
   }

   @Override
   public @Nullable CE2 j() {
      return GL.w(V3.p.level);
   }

   @Override
   public boolean Y() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/C0W.a J
      // 03: ldc2_w 69552639350320
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -2796766363360574307
      // 0b: lload 1
      // 0c: invokedynamic n (JJ)I bsm=a/C0W.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 3
      // 12: getstatic a/V3.p Lnet/minecraft/client/Minecraft;
      // 15: iload 3
      // 16: ifne 3c
      // 19: getfield net/minecraft/client/Minecraft.player Lnet/minecraft/client/player/LocalPlayer;
      // 1c: ifnull c5
      // 1f: goto 2c
      // 22: ldc2_w -2796890437153896657
      // 25: lload 1
      // 26: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/C0W.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b: athrow
      // 2c: getstatic a/V3.p Lnet/minecraft/client/Minecraft;
      // 2f: goto 3c
      // 32: ldc2_w -2796890437153896657
      // 35: lload 1
      // 36: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/C0W.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b: athrow
      // 3c: iload 3
      // 3d: ifne 63
      // 40: getfield net/minecraft/client/Minecraft.level Lnet/minecraft/client/multiplayer/ClientLevel;
      // 43: ifnull c5
      // 46: goto 53
      // 49: ldc2_w -2796890437153896657
      // 4c: lload 1
      // 4d: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/C0W.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 52: athrow
      // 53: getstatic a/V3.p Lnet/minecraft/client/Minecraft;
      // 56: goto 63
      // 59: ldc2_w -2796890437153896657
      // 5c: lload 1
      // 5d: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/C0W.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 62: athrow
      // 63: iload 3
      // 64: ifne 8a
      // 67: getfield net/minecraft/client/Minecraft.gameMode Lnet/minecraft/client/multiplayer/MultiPlayerGameMode;
      // 6a: ifnull c5
      // 6d: goto 7a
      // 70: ldc2_w -2796890437153896657
      // 73: lload 1
      // 74: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/C0W.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 79: athrow
      // 7a: getstatic a/V3.p Lnet/minecraft/client/Minecraft;
      // 7d: goto 8a
      // 80: ldc2_w -2796890437153896657
      // 83: lload 1
      // 84: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/C0W.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 89: athrow
      // 8a: iload 3
      // 8b: ifne b1
      // 8e: invokevirtual net/minecraft/client/Minecraft.getConnection ()Lnet/minecraft/client/multiplayer/ClientPacketListener;
      // 91: ifnull c5
      // 94: goto a1
      // 97: ldc2_w -2796890437153896657
      // 9a: lload 1
      // 9b: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/C0W.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a0: athrow
      // a1: getstatic a/V3.p Lnet/minecraft/client/Minecraft;
      // a4: goto b1
      // a7: ldc2_w -2796890437153896657
      // aa: lload 1
      // ab: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/C0W.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b0: athrow
      // b1: invokevirtual net/minecraft/client/Minecraft.getCameraEntity ()Lnet/minecraft/world/entity/Entity;
      // b4: ifnull c5
      // b7: bipush 1
      // b8: goto c6
      // bb: ldc2_w -2796890437153896657
      // be: lload 1
      // bf: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/C0W.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c4: athrow
      // c5: bipush 0
      // c6: ireturn
      // try (8 -> 13): 14 java/lang/IllegalStateException
      // try (11 -> 19): 20 java/lang/IllegalStateException
      // try (24 -> 28): 29 java/lang/IllegalStateException
      // try (26 -> 34): 35 java/lang/IllegalStateException
      // try (39 -> 43): 44 java/lang/IllegalStateException
      // try (41 -> 49): 50 java/lang/IllegalStateException
      // try (54 -> 58): 59 java/lang/IllegalStateException
      // try (56 -> 64): 65 java/lang/IllegalStateException
      // try (69 -> 73): 73 java/lang/IllegalStateException
   }

   @Override
   public boolean U() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/C0W.a J
      // 03: ldc2_w 90452452145286
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 4006461783616492503
      // 0b: lload 1
      // 0c: invokedynamic n (JJ)I bsm=a/C0W.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 3
      // 12: getstatic a/V3.p Lnet/minecraft/client/Minecraft;
      // 15: iload 3
      // 16: ifeq 3c
      // 19: invokevirtual net/minecraft/client/Minecraft.isWindowActive ()Z
      // 1c: ifeq 5a
      // 1f: goto 2c
      // 22: ldc2_w 4006268470715656601
      // 25: lload 1
      // 26: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/C0W.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b: athrow
      // 2c: getstatic a/V3.p Lnet/minecraft/client/Minecraft;
      // 2f: goto 3c
      // 32: ldc2_w 4006268470715656601
      // 35: lload 1
      // 36: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/C0W.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b: athrow
      // 3c: getfield net/minecraft/client/Minecraft.mouseHandler Lnet/minecraft/client/MouseHandler;
      // 3f: invokevirtual net/minecraft/client/MouseHandler.isMouseGrabbed ()Z
      // 42: iload 3
      // 43: ifeq 57
      // 46: ifeq 5a
      // 49: goto 56
      // 4c: ldc2_w 4006268470715656601
      // 4f: lload 1
      // 50: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/C0W.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55: athrow
      // 56: bipush 1
      // 57: goto 5b
      // 5a: bipush 0
      // 5b: ireturn
      // try (8 -> 13): 14 java/lang/IllegalStateException
      // try (11 -> 19): 20 java/lang/IllegalStateException
      // try (24 -> 29): 30 java/lang/IllegalStateException
   }

   @Override
   public @Nullable la m() {
      return PI.Y(V3.p.hitResult);
   }

   @Override
   public void A(@Nullable la var1) {
      V3.p.hitResult = PI.b(var1);
   }

   @Override
   public @Nullable SI s() {
      return su.f(V3.p.crosshairPickEntity);
   }

   @Override
   public void g(@Nullable SI var1) {
      V3.p.crosshairPickEntity = su.b(var1);
   }

   @Override
   public @Nullable SI Q() {
      return su.f(V3.p.getCameraEntity());
   }

   @Override
   public @Nullable sP K() {
      try {
         if (V3.p.gameMode == null) {
            return null;
         }
      } catch (IllegalStateException var1) {
         throw a(var1);
      }

      return this.d;
   }

   @Override
   public boolean t() {
      return V3.p.isLocalServer();
   }

   @Override
   public @Nullable eW T() {
      IntegratedServer var1 = V3.p.getSingleplayerServer();

      try {
         if (var1 == null) {
            return null;
         }
      } catch (IllegalStateException var2) {
         throw a(var2);
      }

      return new gq(var1);
   }

   @Override
   public String M() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/C0W.a J
      // 03: ldc2_w 53242814547405
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 779946141087242080
      // 0b: lload 1
      // 0c: invokedynamic n (JJ)I bsm=a/C0W.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: invokestatic net/minecraft/client/Minecraft.getInstance ()Lnet/minecraft/client/Minecraft;
      // 14: astore 4
      // 16: istore 3
      // 17: aload 4
      // 19: iload 3
      // 1a: ifne 2f
      // 1d: ifnull 46
      // 20: goto 2d
      // 23: ldc2_w 779824061727478994
      // 26: lload 1
      // 27: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/C0W.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c: athrow
      // 2d: aload 4
      // 2f: iload 3
      // 30: ifne 56
      // 33: invokevirtual net/minecraft/client/Minecraft.getUser ()Lnet/minecraft/client/User;
      // 36: ifnonnull 54
      // 39: goto 46
      // 3c: ldc2_w 779824061727478994
      // 3f: lload 1
      // 40: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/C0W.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45: athrow
      // 46: aconst_null
      // 47: goto 5c
      // 4a: ldc2_w 779824061727478994
      // 4d: lload 1
      // 4e: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/C0W.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 53: athrow
      // 54: aload 4
      // 56: invokevirtual net/minecraft/client/Minecraft.getUser ()Lnet/minecraft/client/User;
      // 59: invokevirtual net/minecraft/client/User.getName ()Ljava/lang/String;
      // 5c: areturn
      // try (10 -> 14): 15 java/lang/IllegalStateException
      // try (20 -> 24): 25 java/lang/IllegalStateException
      // try (22 -> 31): 31 java/lang/IllegalStateException
   }

   @Override
   public int R() {
      return V3.p.getFps();
   }

   @Override
   public Path m() {
      return V3.p.gameDirectory.toPath();
   }

   @Override
   public int B() {
      return V3.p.missTime;
   }

   @Override
   public void j(int var1) {
      V3.p.missTime = var1;
   }

   @Override
   public int w() {
      return V3.p.rightClickDelay;
   }

   @Override
   public void s(int var1) {
      V3.p.rightClickDelay = var1;
   }

   @Override
   public int E() {
      return Dr.m(V3.p.player);
   }

   @Override
   public boolean t(KR param1, CuF param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/C0W.a J
      // 003: ldc2_w 63637623657209
      // 006: lxor
      // 007: lstore 3
      // 008: ldc2_w -7068781802670311000
      // 00b: lload 3
      // 00c: invokedynamic n (JJ)I bsm=a/C0W.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: aload 1
      // 012: checkcast a/lj
      // 015: invokevirtual a/lj.rv ()Lnet/minecraft/world/inventory/AbstractContainerMenu;
      // 018: astore 6
      // 01a: istore 5
      // 01c: aload 2
      // 01d: checkcast a/Oa
      // 020: invokevirtual a/Oa.p1 ()Lnet/minecraft/world/inventory/Slot;
      // 023: astore 7
      // 025: getstatic a/V3.p Lnet/minecraft/client/Minecraft;
      // 028: iload 5
      // 02a: ifeq 050
      // 02d: getfield net/minecraft/client/Minecraft.player Lnet/minecraft/client/player/LocalPlayer;
      // 030: ifnull 10a
      // 033: goto 040
      // 036: ldc2_w -7068834650307820570
      // 039: lload 3
      // 03a: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/C0W.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03f: athrow
      // 040: getstatic a/V3.p Lnet/minecraft/client/Minecraft;
      // 043: goto 050
      // 046: ldc2_w -7068834650307820570
      // 049: lload 3
      // 04a: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/C0W.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04f: athrow
      // 050: iload 5
      // 052: ifeq 078
      // 055: invokevirtual net/minecraft/client/Minecraft.getConnection ()Lnet/minecraft/client/multiplayer/ClientPacketListener;
      // 058: ifnull 10a
      // 05b: goto 068
      // 05e: ldc2_w -7068834650307820570
      // 061: lload 3
      // 062: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/C0W.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 067: athrow
      // 068: getstatic a/V3.p Lnet/minecraft/client/Minecraft;
      // 06b: goto 078
      // 06e: ldc2_w -7068834650307820570
      // 071: lload 3
      // 072: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/C0W.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 077: athrow
      // 078: getfield net/minecraft/client/Minecraft.player Lnet/minecraft/client/player/LocalPlayer;
      // 07b: getfield net/minecraft/client/player/LocalPlayer.containerMenu Lnet/minecraft/world/inventory/AbstractContainerMenu;
      // 07e: aload 6
      // 080: if_acmpne 10a
      // 083: aload 7
      // 085: getfield net/minecraft/world/inventory/Slot.index I
      // 088: iload 5
      // 08a: ifeq 118
      // 08d: goto 09a
      // 090: ldc2_w -7068834650307820570
      // 093: lload 3
      // 094: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/C0W.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 099: athrow
      // 09a: iflt 10a
      // 09d: goto 0aa
      // 0a0: ldc2_w -7068834650307820570
      // 0a3: lload 3
      // 0a4: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/C0W.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a9: athrow
      // 0aa: aload 7
      // 0ac: getfield net/minecraft/world/inventory/Slot.index I
      // 0af: iload 5
      // 0b1: ifeq 118
      // 0b4: goto 0c1
      // 0b7: ldc2_w -7068834650307820570
      // 0ba: lload 3
      // 0bb: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/C0W.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c0: athrow
      // 0c1: aload 6
      // 0c3: getfield net/minecraft/world/inventory/AbstractContainerMenu.slots Lnet/minecraft/core/NonNullList;
      // 0c6: invokevirtual net/minecraft/core/NonNullList.size ()I
      // 0c9: if_icmpge 10a
      // 0cc: goto 0d9
      // 0cf: ldc2_w -7068834650307820570
      // 0d2: lload 3
      // 0d3: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/C0W.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d8: athrow
      // 0d9: aload 6
      // 0db: iload 5
      // 0dd: ifeq 11b
      // 0e0: goto 0ed
      // 0e3: ldc2_w -7068834650307820570
      // 0e6: lload 3
      // 0e7: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/C0W.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ec: athrow
      // 0ed: getfield net/minecraft/world/inventory/AbstractContainerMenu.slots Lnet/minecraft/core/NonNullList;
      // 0f0: aload 7
      // 0f2: getfield net/minecraft/world/inventory/Slot.index I
      // 0f5: invokevirtual net/minecraft/core/NonNullList.get (I)Ljava/lang/Object;
      // 0f8: aload 7
      // 0fa: if_acmpeq 119
      // 0fd: goto 10a
      // 100: ldc2_w -7068834650307820570
      // 103: lload 3
      // 104: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/C0W.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 109: athrow
      // 10a: bipush 0
      // 10b: goto 118
      // 10e: ldc2_w -7068834650307820570
      // 111: lload 3
      // 112: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/C0W.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 117: athrow
      // 118: ireturn
      // 119: aload 6
      // 11b: invokevirtual net/minecraft/world/inventory/AbstractContainerMenu.getCarried ()Lnet/minecraft/world/item/ItemStack;
      // 11e: getstatic a/V3.p Lnet/minecraft/client/Minecraft;
      // 121: invokevirtual net/minecraft/client/Minecraft.getConnection ()Lnet/minecraft/client/multiplayer/ClientPacketListener;
      // 124: invokevirtual net/minecraft/client/multiplayer/ClientPacketListener.decoratedHashOpsGenenerator ()Lnet/minecraft/network/HashedPatchMap$HashGenerator;
      // 127: invokestatic net/minecraft/network/HashedStack.create (Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/network/HashedPatchMap$HashGenerator;)Lnet/minecraft/network/HashedStack;
      // 12a: astore 8
      // 12c: getstatic a/V3.p Lnet/minecraft/client/Minecraft;
      // 12f: invokevirtual net/minecraft/client/Minecraft.getConnection ()Lnet/minecraft/client/multiplayer/ClientPacketListener;
      // 132: new net/minecraft/network/protocol/game/ServerboundContainerClickPacket
      // 135: dup
      // 136: aload 6
      // 138: getfield net/minecraft/world/inventory/AbstractContainerMenu.containerId I
      // 13b: aload 6
      // 13d: invokevirtual net/minecraft/world/inventory/AbstractContainerMenu.getStateId ()I
      // 140: aload 7
      // 142: getfield net/minecraft/world/inventory/Slot.index I
      // 145: i2l
      // 146: invokestatic com/google/common/primitives/Shorts.checkedCast (J)S
      // 149: lconst_0
      // 14a: invokestatic com/google/common/primitives/SignedBytes.checkedCast (J)B
      // 14d: getstatic net/minecraft/world/inventory/ContainerInput.PICKUP Lnet/minecraft/world/inventory/ContainerInput;
      // 150: new it/unimi/dsi/fastutil/ints/Int2ObjectOpenHashMap
      // 153: dup
      // 154: invokespecial it/unimi/dsi/fastutil/ints/Int2ObjectOpenHashMap.<init> ()V
      // 157: aload 8
      // 159: invokespecial net/minecraft/network/protocol/game/ServerboundContainerClickPacket.<init> (IISBLnet/minecraft/world/inventory/ContainerInput;Lit/unimi/dsi/fastutil/ints/Int2ObjectMap;Lnet/minecraft/network/HashedStack;)V
      // 15c: invokevirtual net/minecraft/client/multiplayer/ClientPacketListener.send (Lnet/minecraft/network/protocol/Packet;)V
      // 15f: bipush 1
      // 160: ireturn
      // try (16 -> 21): 22 java/lang/IllegalStateException
      // try (19 -> 27): 28 java/lang/IllegalStateException
      // try (32 -> 36): 37 java/lang/IllegalStateException
      // try (34 -> 42): 43 java/lang/IllegalStateException
      // try (47 -> 55): 56 java/lang/IllegalStateException
      // try (51 -> 61): 62 java/lang/IllegalStateException
      // try (60 -> 70): 71 java/lang/IllegalStateException
      // try (66 -> 79): 80 java/lang/IllegalStateException
      // try (75 -> 87): 88 java/lang/IllegalStateException
      // try (84 -> 98): 99 java/lang/IllegalStateException
      // try (92 -> 104): 105 java/lang/IllegalStateException
   }

   @Override
   public CEs w(RR var1, int var2) {
      try {
         if (V3.p.level == null) {
            var1.u();
            throw new IllegalStateException((String)null);
         }
      } catch (IllegalStateException var4) {
         throw a(var4);
      }

      RemotePlayer var3 = new RemotePlayer(V3.p.level, new GameProfile(var1.E(), var1.u()));
      var3.setId(var2);
      return su.K(var3);
   }

   static {
      a();
   }

   private static IllegalStateException a(IllegalStateException var0) {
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
         case 0 -> 13;
         case 1 -> 25;
         case 2 -> 2;
         case 3 -> 23;
         case 4 -> 10;
         case 5 -> 22;
         case 6 -> 31;
         case 7 -> 54;
         case 8 -> 59;
         case 9 -> 53;
         case 10 -> 19;
         case 11 -> 40;
         case 12 -> 58;
         case 13 -> 15;
         case 14 -> 28;
         case 15 -> 33;
         case 16 -> 63;
         case 17 -> 26;
         case 18 -> 18;
         case 19 -> 30;
         case 20 -> 39;
         case 21 -> 27;
         case 22 -> 4;
         case 23 -> 35;
         case 24 -> 42;
         case 25 -> 24;
         case 26 -> 29;
         case 27 -> 49;
         case 28 -> 61;
         case 29 -> 3;
         case 30 -> 1;
         case 31 -> 16;
         case 32 -> 43;
         case 33 -> 32;
         case 34 -> 56;
         case 35 -> 60;
         case 36 -> 41;
         case 37 -> 52;
         case 38 -> 11;
         case 39 -> 6;
         case 40 -> 55;
         case 41 -> 12;
         case 42 -> 46;
         case 43 -> 48;
         case 44 -> 17;
         case 45 -> 20;
         case 46 -> 45;
         case 47 -> 37;
         case 48 -> 62;
         case 49 -> 38;
         case 50 -> 14;
         case 51 -> 44;
         case 52 -> 36;
         case 53 -> 5;
         case 54 -> 34;
         case 55 -> 57;
         case 56 -> 51;
         case 57 -> 50;
         case 58 -> 9;
         case 59 -> 8;
         case 60 -> 47;
         case 61 -> 0;
         case 62 -> 21;
         default -> 7;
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
      b[0] = "cB5\u0006?";
      b[1] = "n S`'Ce/B/@Ch$B`e|p QdLWg$Uu`@j";
      b[2] = "f17R";
      b[3] = int.class;
      c[3] = "java/lang/Integer";
      b[4] = "\u0006k\u0006\u0013<v\rd\u0017\\]x\u0006o\u0013\u0006";
      b[5] = "!@*<-T$VRm\u0016R!K#knT&J9\u0004/UfC=|)RgYR";
      b[6] = "\u001c;y-0*\u001f&#;J\u0018%{(&'#\u0014.>y&A";
      b[7] = "hP\n\np\u0019kMP\u001c\n\u0002Q\u0010[\u0001g\u0010`EM^fr";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, C0W.class.getClassLoader());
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
            var12 = b(330554155638082L, 0L);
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
            var23 = b(330554155638082L, 0L);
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
            var23 = b(330554155638082L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 246 && var8 != 201 && var8 != 'P' && var8 != 'Z') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 186) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'n') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 246) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 201) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'P') {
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
         throw new RuntimeException("a/C0W" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
