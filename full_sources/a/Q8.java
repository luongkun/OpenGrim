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
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.CharacterEvent;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.client.input.PreeditEvent;
import net.minecraft.network.chat.Component;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

public class Q8 extends Screen {
   private final yN v;
   private final CI q = new CI();
   private @Nullable Screen G;
   private static final long a = odd.Jn(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[8];
   private static final String[] c = new String[8];

   Q8(yN var1) {
      super(Component.empty());
      this.v = var1;
   }

   public yN B() {
      return this.v;
   }

   void F(Object @Nullable [] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 1
      // 01: dup
      // 02: bipush 0
      // 03: aaload
      // 04: checkcast net/minecraft/client/gui/screens/Screen
      // 07: astore 2
      // 08: dup
      // 09: bipush 1
      // 0a: aaload
      // 0b: checkcast java/lang/Long
      // 0e: invokevirtual java/lang/Long.longValue ()J
      // 11: lstore 3
      // 12: pop
      // 13: getstatic a/Q8.a J
      // 16: lload 3
      // 17: lxor
      // 18: lstore 3
      // 19: ldc2_w 8081781060529314968
      // 1c: lload 3
      // 1d: invokedynamic ¥ (JJ)I bsm=a/Q8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22: istore 5
      // 24: aload 0
      // 25: aload 2
      // 26: iload 5
      // 28: ifeq 4c
      // 2b: instanceof a/Q8
      // 2e: ifeq 59
      // 31: goto 3e
      // 34: ldc2_w 8081891437914915944
      // 37: lload 3
      // 38: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Q8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d: athrow
      // 3e: aload 2
      // 3f: goto 4c
      // 42: ldc2_w 8081891437914915944
      // 45: lload 3
      // 46: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Q8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b: athrow
      // 4c: checkcast a/Q8
      // 4f: astore 6
      // 51: aload 6
      // 53: getfield a/Q8.G Lnet/minecraft/client/gui/screens/Screen;
      // 56: goto 5a
      // 59: aload 2
      // 5a: putfield a/Q8.G Lnet/minecraft/client/gui/screens/Screen;
      // 5d: aload 0
      // 5e: getfield a/Q8.v La/yN;
      // 61: invokevirtual a/yN.T ()V
      // 64: return
      // try (21 -> 27): 28 a/Pl
      // try (25 -> 33): 34 a/Pl
   }

   @Nullable Screen Q(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;

      try {
         if (V3.p.level == null) {
            return this.G;
         }
      } catch (Pl var4) {
         throw a<"¥">(var4, -4248316406095466166L, var2);
      }

      return null;
   }

   protected void init() {
      this.v.R();
   }

   public void tick() {
      this.v.U();
   }

   public void removed() {
      this.v.Q();
   }

   public void onClose() {
      this.v.A();
   }

   public boolean isPauseScreen() {
      return false;
   }

   public void extractBackground(@NonNull GuiGraphicsExtractor param1, int param2, int param3, float param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Q8.a J
      // 03: ldc2_w 46197268815030
      // 06: lxor
      // 07: lstore 5
      // 09: lload 5
      // 0b: dup2
      // 0c: ldc2_w 72028578372029
      // 0f: lxor
      // 10: lstore 7
      // 12: pop2
      // 13: ldc2_w -2075690013845979347
      // 16: lload 5
      // 18: invokedynamic ¥ (JJ)I bsm=a/Q8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d: istore 9
      // 1f: iload 9
      // 21: aload 0
      // 22: lload 7
      // 24: bipush 1
      // 25: anewarray 123
      // 28: dup_x2
      // 29: dup_x2
      // 2a: pop
      // 2b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2e: bipush 0
      // 2f: swap
      // 30: aastore
      // 31: invokevirtual a/Q8.Q ([Ljava/lang/Object;)Lnet/minecraft/client/gui/screens/Screen;
      // 34: astore 10
      // 36: ifne 72
      // 39: aload 10
      // 3b: ifnull 77
      // 3e: goto 4c
      // 41: ldc2_w -2075601629647595663
      // 44: lload 5
      // 46: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Q8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b: athrow
      // 4c: aload 10
      // 4e: aload 1
      // 4f: iload 2
      // 50: iload 3
      // 51: fload 4
      // 53: invokevirtual net/minecraft/client/gui/screens/Screen.extractBackground (Lnet/minecraft/client/gui/GuiGraphicsExtractor;IIF)V
      // 56: aload 1
      // 57: invokevirtual net/minecraft/client/gui/GuiGraphicsExtractor.nextStratum ()V
      // 5a: aload 10
      // 5c: aload 1
      // 5d: bipush -1
      // 5e: bipush -1
      // 5f: fload 4
      // 61: invokevirtual net/minecraft/client/gui/screens/Screen.extractRenderState (Lnet/minecraft/client/gui/GuiGraphicsExtractor;IIF)V
      // 64: goto 72
      // 67: ldc2_w -2075601629647595663
      // 6a: lload 5
      // 6c: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Q8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 71: athrow
      // 72: iload 9
      // 74: ifeq b7
      // 77: aload 0
      // 78: iload 9
      // 7a: ifne b1
      // 7d: goto 8b
      // 80: ldc2_w -2075601629647595663
      // 83: lload 5
      // 85: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Q8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8a: athrow
      // 8b: getfield a/Q8.minecraft Lnet/minecraft/client/Minecraft;
      // 8e: getfield net/minecraft/client/Minecraft.level Lnet/minecraft/client/multiplayer/ClientLevel;
      // 91: ifnonnull b7
      // 94: goto a2
      // 97: ldc2_w -2075601629647595663
      // 9a: lload 5
      // 9c: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Q8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a1: athrow
      // a2: aload 0
      // a3: goto b1
      // a6: ldc2_w -2075601629647595663
      // a9: lload 5
      // ab: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Q8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b0: athrow
      // b1: aload 1
      // b2: fload 4
      // b4: invokevirtual a/Q8.extractPanorama (Lnet/minecraft/client/gui/GuiGraphicsExtractor;F)V
      // b7: return
      // try (28 -> 31): 32 a/Pl
      // try (29 -> 50): 51 a/Pl
      // try (55 -> 60): 61 a/Pl
      // try (57 -> 68): 69 a/Pl
      // try (65 -> 74): 75 a/Pl
   }

   public void added() {
      long var1 = a ^ 1738140343248L;
      long var3 = var1 ^ 116629419794139L;
      int var10000 = a<"¥">(2618704089157122123L, var1);
      super.added();
      Screen var6 = this.Q(new Object[]{var3});
      int var5 = var10000;

      label20: {
         try {
            var8 = var6;
            if (var5 != 0) {
               break label20;
            }

            if (var6 == null) {
               return;
            }
         } catch (Pl var7) {
            throw a<"¥">(var7, 2618791231581507607L, var1);
         }

         var8 = var6;
      }

      var8.clearFocus();
   }

   protected void repositionElements() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Q8.a J
      // 03: ldc2_w 133676003624023
      // 06: lxor
      // 07: lstore 1
      // 08: lload 1
      // 09: dup2
      // 0a: ldc2_w 19883696439644
      // 0d: lxor
      // 0e: lstore 3
      // 0f: pop2
      // 10: ldc2_w -301656820873898144
      // 13: lload 1
      // 14: invokedynamic ¥ (JJ)I bsm=a/Q8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19: istore 5
      // 1b: iload 5
      // 1d: aload 0
      // 1e: lload 3
      // 1f: bipush 1
      // 20: anewarray 123
      // 23: dup_x2
      // 24: dup_x2
      // 25: pop
      // 26: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 29: bipush 0
      // 2a: swap
      // 2b: aastore
      // 2c: invokevirtual a/Q8.Q ([Ljava/lang/Object;)Lnet/minecraft/client/gui/screens/Screen;
      // 2f: astore 6
      // 31: ifeq 64
      // 34: aload 6
      // 36: ifnull 60
      // 39: goto 46
      // 3c: ldc2_w -301555600689983600
      // 3f: lload 1
      // 40: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Q8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45: athrow
      // 46: aload 6
      // 48: aload 0
      // 49: getfield a/Q8.width I
      // 4c: aload 0
      // 4d: getfield a/Q8.height I
      // 50: invokevirtual net/minecraft/client/gui/screens/Screen.resize (II)V
      // 53: goto 60
      // 56: ldc2_w -301555600689983600
      // 59: lload 1
      // 5a: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Q8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f: athrow
      // 60: aload 0
      // 61: invokespecial net/minecraft/client/gui/screens/Screen.repositionElements ()V
      // 64: return
      // try (28 -> 31): 32 a/Pl
      // try (29 -> 42): 43 a/Pl
   }

   public void extractRenderState(@NonNull GuiGraphicsExtractor var1, int var2, int var3, float var4) {
      CF.L(this.v.L());
      C0B var5 = G6.f();
      _F var6 = Vk.W(var1, var5.nk(), var5.nL(), var4);

      try {
         jX.x(this.q, () -> {
            try {
               this.v.k(var6);
            } finally {
               var6.y();
            }
         });
      } finally {
         CF.n();
      }
   }

   public boolean mouseClicked(MouseButtonEvent param1, boolean param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Q8.a J
      // 03: ldc2_w 85662998132067
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w 784885014479775316
      // 0b: lload 3
      // 0c: invokedynamic ¥ (JJ)I bsm=a/Q8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 0
      // 12: getfield a/Q8.v La/yN;
      // 15: invokevirtual a/yN.L ()D
      // 18: invokestatic a/G6.f (D)La/C0B;
      // 1b: astore 6
      // 1d: istore 5
      // 1f: aload 0
      // 20: iload 5
      // 22: ifeq 5e
      // 25: getfield a/Q8.v La/yN;
      // 28: aload 6
      // 2a: invokevirtual a/C0B.nk ()F
      // 2d: f2d
      // 2e: aload 6
      // 30: invokevirtual a/C0B.nL ()F
      // 33: f2d
      // 34: aload 1
      // 35: invokevirtual net/minecraft/client/input/MouseButtonEvent.button ()I
      // 38: invokestatic a/aW.s (I)La/aW;
      // 3b: invokestatic a/QM.w (DDLa/aW;)La/QM;
      // 3e: invokevirtual a/yN.v (La/QM;)Z
      // 41: ifeq 5d
      // 44: goto 51
      // 47: ldc2_w 784924567460970148
      // 4a: lload 3
      // 4b: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Q8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50: athrow
      // 51: bipush 1
      // 52: ireturn
      // 53: ldc2_w 784924567460970148
      // 56: lload 3
      // 57: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Q8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c: athrow
      // 5d: aload 0
      // 5e: aload 1
      // 5f: iload 2
      // 60: invokespecial net/minecraft/client/gui/screens/Screen.mouseClicked (Lnet/minecraft/client/input/MouseButtonEvent;Z)Z
      // 63: ireturn
      // try (13 -> 29): 30 a/Pl
      // try (16 -> 36): 36 a/Pl
   }

   public boolean mouseReleased(MouseButtonEvent param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Q8.a J
      // 03: ldc2_w 45217284052020
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -6074480462239267069
      // 0b: lload 2
      // 0c: invokedynamic ¥ (JJ)I bsm=a/Q8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 0
      // 12: getfield a/Q8.v La/yN;
      // 15: invokevirtual a/yN.L ()D
      // 18: invokestatic a/G6.f (D)La/C0B;
      // 1b: astore 5
      // 1d: istore 4
      // 1f: aload 0
      // 20: iload 4
      // 22: ifeq 5e
      // 25: getfield a/Q8.v La/yN;
      // 28: aload 5
      // 2a: invokevirtual a/C0B.nk ()F
      // 2d: f2d
      // 2e: aload 5
      // 30: invokevirtual a/C0B.nL ()F
      // 33: f2d
      // 34: aload 1
      // 35: invokevirtual net/minecraft/client/input/MouseButtonEvent.button ()I
      // 38: invokestatic a/aW.s (I)La/aW;
      // 3b: invokestatic a/QM.I (DDLa/aW;)La/QM;
      // 3e: invokevirtual a/yN.A (La/QM;)Z
      // 41: ifeq 5d
      // 44: goto 51
      // 47: ldc2_w -6074238470274326541
      // 4a: lload 2
      // 4b: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Q8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50: athrow
      // 51: bipush 1
      // 52: ireturn
      // 53: ldc2_w -6074238470274326541
      // 56: lload 2
      // 57: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Q8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c: athrow
      // 5d: aload 0
      // 5e: aload 1
      // 5f: invokespecial net/minecraft/client/gui/screens/Screen.mouseReleased (Lnet/minecraft/client/input/MouseButtonEvent;)Z
      // 62: ireturn
      // try (13 -> 29): 30 a/Pl
      // try (16 -> 36): 36 a/Pl
   }

   public boolean keyPressed(KeyEvent param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Q8.a J
      // 03: ldc2_w 125295517639715
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -2619703969689352264
      // 0b: lload 2
      // 0c: invokedynamic ¥ (JJ)I bsm=a/Q8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 4
      // 13: aload 0
      // 14: iload 4
      // 16: ifne 52
      // 19: getfield a/Q8.v La/yN;
      // 1c: new a/TT
      // 1f: dup
      // 20: aload 1
      // 21: invokevirtual net/minecraft/client/input/KeyEvent.key ()I
      // 24: invokestatic a/fS.O (I)La/fS;
      // 27: aload 1
      // 28: invokevirtual net/minecraft/client/input/KeyEvent.scancode ()I
      // 2b: aload 1
      // 2c: invokevirtual net/minecraft/client/input/KeyEvent.modifiers ()I
      // 2f: invokespecial a/TT.<init> (La/fS;II)V
      // 32: invokevirtual a/yN.c (La/TT;)Z
      // 35: ifeq 51
      // 38: goto 45
      // 3b: ldc2_w -2619792473752588316
      // 3e: lload 2
      // 3f: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Q8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44: athrow
      // 45: bipush 1
      // 46: ireturn
      // 47: ldc2_w -2619792473752588316
      // 4a: lload 2
      // 4b: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Q8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50: athrow
      // 51: aload 0
      // 52: aload 1
      // 53: invokespecial net/minecraft/client/gui/screens/Screen.keyPressed (Lnet/minecraft/client/input/KeyEvent;)Z
      // 56: ireturn
      // try (8 -> 24): 25 a/Pl
      // try (11 -> 31): 31 a/Pl
   }

   public boolean keyReleased(KeyEvent param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Q8.a J
      // 03: ldc2_w 31588197949671
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -6962519319718939696
      // 0b: lload 2
      // 0c: invokedynamic ¥ (JJ)I bsm=a/Q8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: new a/TT
      // 14: dup
      // 15: aload 1
      // 16: invokevirtual net/minecraft/client/input/KeyEvent.key ()I
      // 19: invokestatic a/fS.O (I)La/fS;
      // 1c: aload 1
      // 1d: invokevirtual net/minecraft/client/input/KeyEvent.scancode ()I
      // 20: aload 1
      // 21: invokevirtual net/minecraft/client/input/KeyEvent.modifiers ()I
      // 24: invokespecial a/TT.<init> (La/fS;II)V
      // 27: astore 5
      // 29: istore 4
      // 2b: aload 0
      // 2c: iload 4
      // 2e: ifeq 56
      // 31: getfield a/Q8.v La/yN;
      // 34: aload 5
      // 36: invokevirtual a/yN.m (La/TT;)Z
      // 39: ifeq 55
      // 3c: goto 49
      // 3f: ldc2_w -6962338601673725152
      // 42: lload 2
      // 43: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Q8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48: athrow
      // 49: bipush 1
      // 4a: ireturn
      // 4b: ldc2_w -6962338601673725152
      // 4e: lload 2
      // 4f: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Q8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54: athrow
      // 55: aload 0
      // 56: aload 1
      // 57: invokespecial net/minecraft/client/gui/screens/Screen.keyReleased (Lnet/minecraft/client/input/KeyEvent;)Z
      // 5a: ireturn
      // try (19 -> 26): 27 a/Pl
      // try (22 -> 33): 33 a/Pl
   }

   public boolean charTyped(CharacterEvent param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Q8.a J
      // 03: ldc2_w 71266327850359
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 1364802045974515436
      // 0b: lload 2
      // 0c: invokedynamic ¥ (JJ)I bsm=a/Q8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 4
      // 13: aload 0
      // 14: iload 4
      // 16: ifne 40
      // 19: getfield a/Q8.v La/yN;
      // 1c: aload 1
      // 1d: invokevirtual net/minecraft/client/input/CharacterEvent.codepoint ()I
      // 20: invokevirtual a/yN.o (I)Z
      // 23: ifeq 3f
      // 26: goto 33
      // 29: ldc2_w 1364750684394219184
      // 2c: lload 2
      // 2d: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Q8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32: athrow
      // 33: bipush 1
      // 34: ireturn
      // 35: ldc2_w 1364750684394219184
      // 38: lload 2
      // 39: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Q8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e: athrow
      // 3f: aload 0
      // 40: aload 1
      // 41: invokespecial net/minecraft/client/gui/screens/Screen.charTyped (Lnet/minecraft/client/input/CharacterEvent;)Z
      // 44: ireturn
      // try (8 -> 16): 17 a/Pl
      // try (11 -> 23): 23 a/Pl
   }

   public boolean preeditUpdated(@Nullable PreeditEvent param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Q8.a J
      // 03: ldc2_w 130811171033875
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 3212267008752812068
      // 0b: lload 2
      // 0c: invokedynamic ¥ (JJ)I bsm=a/Q8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 4
      // 13: aload 1
      // 14: ifnonnull 25
      // 17: aconst_null
      // 18: goto 3c
      // 1b: ldc2_w 3212376793060202708
      // 1e: lload 2
      // 1f: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Q8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24: athrow
      // 25: new a/Wj
      // 28: dup
      // 29: aload 1
      // 2a: invokevirtual net/minecraft/client/input/PreeditEvent.fullText ()Ljava/lang/String;
      // 2d: aload 1
      // 2e: invokevirtual net/minecraft/client/input/PreeditEvent.caretPosition ()I
      // 31: aload 1
      // 32: invokevirtual net/minecraft/client/input/PreeditEvent.blocks ()Ljava/util/List;
      // 35: aload 1
      // 36: invokevirtual net/minecraft/client/input/PreeditEvent.focusedBlock ()I
      // 39: invokespecial a/Wj.<init> (Ljava/lang/String;ILjava/util/List;I)V
      // 3c: astore 5
      // 3e: aload 0
      // 3f: iload 4
      // 41: ifeq 69
      // 44: getfield a/Q8.v La/yN;
      // 47: aload 5
      // 49: invokevirtual a/yN.G (La/Wj;)Z
      // 4c: ifeq 68
      // 4f: goto 5c
      // 52: ldc2_w 3212376793060202708
      // 55: lload 2
      // 56: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Q8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b: athrow
      // 5c: bipush 1
      // 5d: ireturn
      // 5e: ldc2_w 3212376793060202708
      // 61: lload 2
      // 62: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Q8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 67: athrow
      // 68: aload 0
      // 69: aload 1
      // 6a: invokespecial net/minecraft/client/gui/screens/Screen.preeditUpdated (Lnet/minecraft/client/input/PreeditEvent;)Z
      // 6d: ireturn
      // try (8 -> 12): 12 a/Pl
      // try (28 -> 35): 36 a/Pl
      // try (31 -> 42): 42 a/Pl
   }

   public boolean mouseDragged(MouseButtonEvent param1, double param2, double param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Q8.a J
      // 03: ldc2_w 15720055924011
      // 06: lxor
      // 07: lstore 6
      // 09: ldc2_w -7301395578123733476
      // 0c: lload 6
      // 0e: invokedynamic ¥ (JJ)I bsm=a/Q8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: aload 0
      // 14: getfield a/Q8.v La/yN;
      // 17: invokevirtual a/yN.L ()D
      // 1a: invokestatic a/G6.f (D)La/C0B;
      // 1d: astore 9
      // 1f: istore 8
      // 21: aload 1
      // 22: invokevirtual net/minecraft/client/input/MouseButtonEvent.button ()I
      // 25: invokestatic a/aW.s (I)La/aW;
      // 28: astore 10
      // 2a: aload 0
      // 2b: iload 8
      // 2d: ifeq 69
      // 30: getfield a/Q8.v La/yN;
      // 33: aload 9
      // 35: invokevirtual a/C0B.nk ()F
      // 38: f2d
      // 39: aload 9
      // 3b: invokevirtual a/C0B.nL ()F
      // 3e: f2d
      // 3f: aload 10
      // 41: dload 2
      // 42: dload 4
      // 44: invokestatic a/QM.i (DDLa/aW;DD)La/QM;
      // 47: invokevirtual a/yN.Q (La/QM;)Z
      // 4a: ifeq 68
      // 4d: goto 5b
      // 50: ldc2_w -7301215598913556756
      // 53: lload 6
      // 55: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Q8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a: athrow
      // 5b: bipush 1
      // 5c: ireturn
      // 5d: ldc2_w -7301215598913556756
      // 60: lload 6
      // 62: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Q8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 67: athrow
      // 68: aload 0
      // 69: aload 1
      // 6a: dload 2
      // 6b: dload 4
      // 6d: invokespecial net/minecraft/client/gui/screens/Screen.mouseDragged (Lnet/minecraft/client/input/MouseButtonEvent;DD)Z
      // 70: ireturn
      // try (17 -> 33): 34 a/Pl
      // try (20 -> 40): 40 a/Pl
   }

   public void mouseMoved(double param1, double param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Q8.a J
      // 03: ldc2_w 13527047463029
      // 06: lxor
      // 07: lstore 5
      // 09: ldc2_w 2302057011345720302
      // 0c: lload 5
      // 0e: invokedynamic ¥ (JJ)I bsm=a/Q8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: aload 0
      // 14: getfield a/Q8.v La/yN;
      // 17: invokevirtual a/yN.L ()D
      // 1a: invokestatic a/G6.f (D)La/C0B;
      // 1d: astore 8
      // 1f: istore 7
      // 21: aload 0
      // 22: iload 7
      // 24: ifne 5c
      // 27: getfield a/Q8.v La/yN;
      // 2a: aload 8
      // 2c: invokevirtual a/C0B.nk ()F
      // 2f: f2d
      // 30: aload 8
      // 32: invokevirtual a/C0B.nL ()F
      // 35: f2d
      // 36: invokestatic a/QM.H (DD)La/QM;
      // 39: invokevirtual a/yN.X (La/QM;)Z
      // 3c: ifne 61
      // 3f: goto 4d
      // 42: ldc2_w 2302145459935112114
      // 45: lload 5
      // 47: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Q8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c: athrow
      // 4d: aload 0
      // 4e: goto 5c
      // 51: ldc2_w 2302145459935112114
      // 54: lload 5
      // 56: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Q8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b: athrow
      // 5c: dload 1
      // 5d: dload 3
      // 5e: invokespecial net/minecraft/client/gui/screens/Screen.mouseMoved (DD)V
      // 61: return
      // try (13 -> 26): 27 a/Pl
      // try (16 -> 32): 33 a/Pl
   }

   public boolean mouseScrolled(double param1, double param3, double param5, double param7) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Q8.a J
      // 03: ldc2_w 83592007498225
      // 06: lxor
      // 07: lstore 9
      // 09: ldc2_w 5077470947796572778
      // 0c: lload 9
      // 0e: invokedynamic ¥ (JJ)I bsm=a/Q8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: aload 0
      // 14: getfield a/Q8.v La/yN;
      // 17: invokevirtual a/yN.L ()D
      // 1a: invokestatic a/G6.f (D)La/C0B;
      // 1d: astore 12
      // 1f: istore 11
      // 21: aload 0
      // 22: iload 11
      // 24: ifne 5d
      // 27: getfield a/Q8.v La/yN;
      // 2a: aload 12
      // 2c: invokevirtual a/C0B.nk ()F
      // 2f: f2d
      // 30: aload 12
      // 32: invokevirtual a/C0B.nL ()F
      // 35: f2d
      // 36: dload 7
      // 38: invokestatic a/QM.J (DDD)La/QM;
      // 3b: invokevirtual a/yN.J (La/QM;)Z
      // 3e: ifeq 5c
      // 41: goto 4f
      // 44: ldc2_w 5077418607525737014
      // 47: lload 9
      // 49: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Q8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e: athrow
      // 4f: bipush 1
      // 50: ireturn
      // 51: ldc2_w 5077418607525737014
      // 54: lload 9
      // 56: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Q8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b: athrow
      // 5c: aload 0
      // 5d: dload 1
      // 5e: dload 3
      // 5f: dload 5
      // 61: dload 7
      // 63: invokespecial net/minecraft/client/gui/screens/Screen.mouseScrolled (DDDD)Z
      // 66: ireturn
      // try (13 -> 27): 28 a/Pl
      // try (16 -> 34): 34 a/Pl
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
         case 0 -> 19;
         case 1 -> 36;
         case 2 -> 52;
         case 3 -> 41;
         case 4 -> 17;
         case 5 -> 16;
         case 6 -> 42;
         case 7 -> 35;
         case 8 -> 8;
         case 9 -> 48;
         case 10 -> 5;
         case 11 -> 62;
         case 12 -> 9;
         case 13 -> 22;
         case 14 -> 39;
         case 15 -> 11;
         case 16 -> 29;
         case 17 -> 31;
         case 18 -> 4;
         case 19 -> 33;
         case 20 -> 55;
         case 21 -> 50;
         case 22 -> 18;
         case 23 -> 51;
         case 24 -> 6;
         case 25 -> 28;
         case 26 -> 43;
         case 27 -> 1;
         case 28 -> 2;
         case 29 -> 60;
         case 30 -> 12;
         case 31 -> 45;
         case 32 -> 3;
         case 33 -> 56;
         case 34 -> 32;
         case 35 -> 44;
         case 36 -> 25;
         case 37 -> 34;
         case 38 -> 47;
         case 39 -> 30;
         case 40 -> 49;
         case 41 -> 15;
         case 42 -> 59;
         case 43 -> 53;
         case 44 -> 46;
         case 45 -> 20;
         case 46 -> 58;
         case 47 -> 0;
         case 48 -> 14;
         case 49 -> 61;
         case 50 -> 37;
         case 51 -> 7;
         case 52 -> 10;
         case 53 -> 63;
         case 54 -> 13;
         case 55 -> 26;
         case 56 -> 38;
         case 57 -> 21;
         case 58 -> 24;
         case 59 -> 57;
         case 60 -> 40;
         case 61 -> 27;
         case 62 -> 54;
         default -> 23;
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
      b[0] = "\u0015-}(";
      b[1] = " 5wE";
      b[2] = "7n'\u0019";
      b[3] = int.class;
      c[3] = "java/lang/Integer";
      b[4] = "; $F\u0012,0/5\ts\";$1S";
      b[5] = "JXcj^f\u0017@>1$Us\u001c3bGkJ\u0016=fE\f";
      b[6] = "MNr\u001f\\e\u001aO{|X\u001a\u000b\b!\u0000La\u000f\u0015!|Je\u0013\u000b?\u0007Nx\u0013w";
      b[7] = "ZT\u0018\u0014a\u001a\u0007LEO\u001b\u0000c\u0010H\u001cx\u0017Z\u001aF\u0018zp";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, Q8.class.getClassLoader());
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
            var12 = b(342212207405398L, 0L);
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
            var23 = b(342212207405398L, 0L);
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
            var23 = b(342212207405398L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 224 && var8 != 210 && var8 != 'F' && var8 != 'H') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 212) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 165) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 224) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 210) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'F') {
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
         throw new RuntimeException("a/Q8" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
