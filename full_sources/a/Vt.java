package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.IdentityHashMap;
import java.util.Map;
import java.util.AbstractMap.SimpleImmutableEntry;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.client.gui.components.ChatComponent.ChatMethod;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import org.jspecify.annotations.Nullable;

public class Vt implements eq {
   private final Map<lK, Q8> Q = new IdentityHashMap<>();
   private static final long a = odd.Xo(MethodHandles.lookup().lookupClass());
   private static final long b;
   private static final Object[] c = new Object[8];
   private static final String[] d = new String[8];

   @Override
   public @Nullable Object V() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Vt.a J
      // 03: ldc2_w 17225952858797
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 6218477862542056610
      // 0b: lload 1
      // 0c: invokedynamic C (JJ)I bsm=a/Vt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: getstatic a/V3.p Lnet/minecraft/client/Minecraft;
      // 14: getfield net/minecraft/client/Minecraft.gui Lnet/minecraft/client/gui/Gui;
      // 17: invokevirtual net/minecraft/client/gui/Gui.screen ()Lnet/minecraft/client/gui/screens/Screen;
      // 1a: astore 4
      // 1c: istore 3
      // 1d: aload 4
      // 1f: iload 3
      // 20: ifeq 45
      // 23: instanceof a/Q8
      // 26: ifeq 52
      // 29: goto 36
      // 2c: ldc2_w 6218572846674037525
      // 2f: lload 1
      // 30: invokedynamic C (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/Vt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: athrow
      // 36: aload 4
      // 38: goto 45
      // 3b: ldc2_w 6218572846674037525
      // 3e: lload 1
      // 3f: invokedynamic C (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/Vt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44: athrow
      // 45: checkcast a/Q8
      // 48: astore 5
      // 4a: aload 5
      // 4c: invokevirtual a/Q8.B ()La/yN;
      // 4f: goto 54
      // 52: aload 4
      // 54: areturn
      // try (12 -> 17): 18 java/lang/MatchException
      // try (15 -> 23): 24 java/lang/MatchException
   }

   @Override
   public CT P() {
      return H(V3.p.gui.screen());
   }

   @Override
   public @Nullable km A() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Vt.a J
      // 03: ldc2_w 140410455549881
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 2547046070370934845
      // 0b: lload 1
      // 0c: invokedynamic C (JJ)I bsm=a/Vt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: getstatic a/V3.p Lnet/minecraft/client/Minecraft;
      // 14: getfield net/minecraft/client/Minecraft.gui Lnet/minecraft/client/gui/Gui;
      // 17: invokevirtual net/minecraft/client/gui/Gui.screen ()Lnet/minecraft/client/gui/screens/Screen;
      // 1a: astore 5
      // 1c: istore 3
      // 1d: aload 5
      // 1f: iload 3
      // 20: ifne 45
      // 23: instanceof net/minecraft/client/gui/screens/inventory/AbstractContainerScreen
      // 26: ifeq 56
      // 29: goto 36
      // 2c: ldc2_w 2546995695294561793
      // 2f: lload 1
      // 30: invokedynamic C (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/Vt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: athrow
      // 36: aload 5
      // 38: goto 45
      // 3b: ldc2_w 2546995695294561793
      // 3e: lload 1
      // 3f: invokedynamic C (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/Vt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44: athrow
      // 45: checkcast net/minecraft/client/gui/screens/inventory/AbstractContainerScreen
      // 48: astore 4
      // 4a: new a/zL
      // 4d: dup
      // 4e: aload 4
      // 50: invokespecial a/zL.<init> (Lnet/minecraft/client/gui/screens/inventory/AbstractContainerScreen;)V
      // 53: goto 57
      // 56: aconst_null
      // 57: areturn
      // try (12 -> 17): 18 java/lang/MatchException
      // try (15 -> 23): 24 java/lang/MatchException
   }

   @Override
   public void N(CEs var1) {
      V3.p.gui.setScreen(new InventoryScreen(su.H(var1)));
   }

   public static CT H(@Nullable Screen param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/Vt.a J
      // 003: ldc2_w 40926947729988
      // 006: lxor
      // 007: lstore 1
      // 008: ldc2_w 2784722349341043787
      // 00b: lload 1
      // 00c: invokedynamic C (JJ)I bsm=a/Vt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: aload 0
      // 012: astore 4
      // 014: istore 3
      // 015: bipush 0
      // 016: istore 5
      // 018: aload 4
      // 01a: iload 5
      // 01c: invokedynamic typeSwitch (Lnet/minecraft/client/gui/screens/Screen;I)I bsm=java/lang/runtime/SwitchBootstraps.typeSwitch (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ a/Q8, net/minecraft/client/gui/screens/ChatScreen, net/minecraft/client/gui/screens/inventory/InventoryScreen, net/minecraft/client/gui/screens/inventory/CreativeModeInventoryScreen, net/minecraft/client/gui/screens/inventory/ContainerScreen, net/minecraft/client/gui/screens/inventory/ShulkerBoxScreen, net/minecraft/client/gui/screens/inventory/CraftingScreen, net/minecraft/client/gui/screens/inventory/AnvilScreen, net/minecraft/client/gui/screens/inventory/AbstractContainerScreen, net/minecraft/client/gui/screens/inventory/AbstractSignEditScreen, net/minecraft/client/gui/screens/inventory/BookEditScreen, net/minecraft/client/gui/screens/inventory/BookSignScreen, net/minecraft/client/gui/screens/inventory/AbstractCommandBlockEditScreen, net/minecraft/client/gui/screens/inventory/StructureBlockEditScreen, net/minecraft/client/gui/screens/inventory/JigsawBlockEditScreen, net/minecraft/client/gui/screens/ManageServerScreen, net/minecraft/client/gui/screens/DirectJoinServerScreen, net/minecraft/client/gui/screens/DeathScreen, net/minecraft/client/gui/screens/DisconnectedScreen ]
      // 021: tableswitch 310 -1 18 95 101 107 113 119 150 156 162 168 174 180 186 192 198 204 210 216 216 298 304
      // 080: getstatic a/CT.W La/CT;
      // 083: goto 15d
      // 086: getstatic a/CT.H La/CT;
      // 089: goto 15d
      // 08c: getstatic a/CT.n La/CT;
      // 08f: goto 15d
      // 092: getstatic a/CT.c La/CT;
      // 095: goto 15d
      // 098: getstatic net/minecraft/client/gui/screens/inventory/CreativeModeInventoryScreen.selectedTab Lnet/minecraft/world/item/CreativeModeTab;
      // 09b: invokestatic net/minecraft/world/item/CreativeModeTabs.searchTab ()Lnet/minecraft/world/item/CreativeModeTab;
      // 09e: if_acmpne 0b1
      // 0a1: getstatic a/CT.P La/CT;
      // 0a4: goto 15d
      // 0a7: ldc2_w 2784884410443774972
      // 0aa: lload 1
      // 0ab: invokedynamic C (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/Vt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b0: athrow
      // 0b1: getstatic a/CT.F La/CT;
      // 0b4: goto 15d
      // 0b7: getstatic a/CT.u La/CT;
      // 0ba: goto 15d
      // 0bd: getstatic a/CT.m La/CT;
      // 0c0: goto 15d
      // 0c3: getstatic a/CT.q La/CT;
      // 0c6: goto 15d
      // 0c9: getstatic a/CT.s La/CT;
      // 0cc: goto 15d
      // 0cf: getstatic a/CT.v La/CT;
      // 0d2: goto 15d
      // 0d5: getstatic a/CT.T La/CT;
      // 0d8: goto 15d
      // 0db: getstatic a/CT.z La/CT;
      // 0de: goto 15d
      // 0e1: getstatic a/CT.o La/CT;
      // 0e4: goto 15d
      // 0e7: getstatic a/CT.i La/CT;
      // 0ea: goto 15d
      // 0ed: getstatic a/CT.V La/CT;
      // 0f0: goto 15d
      // 0f3: getstatic a/CT.A La/CT;
      // 0f6: goto 15d
      // 0f9: aload 4
      // 0fb: iload 3
      // 0fc: ifeq 121
      // 0ff: instanceof net/minecraft/client/gui/screens/ManageServerScreen
      // 102: ifeq 11f
      // 105: goto 112
      // 108: ldc2_w 2784884410443774972
      // 10b: lload 1
      // 10c: invokedynamic C (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/Vt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 111: athrow
      // 112: goto 145
      // 115: ldc2_w 2784884410443774972
      // 118: lload 1
      // 119: invokedynamic C (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/Vt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11e: athrow
      // 11f: aload 4
      // 121: instanceof net/minecraft/client/gui/screens/DirectJoinServerScreen
      // 124: iload 3
      // 125: ifeq 13f
      // 128: ifeq 13b
      // 12b: goto 138
      // 12e: ldc2_w 2784884410443774972
      // 131: lload 1
      // 132: invokedynamic C (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/Vt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 137: athrow
      // 138: goto 145
      // 13b: getstatic a/Vt.b J
      // 13e: l2i
      // 13f: istore 5
      // 141: iload 3
      // 142: ifne 018
      // 145: getstatic a/CT.j La/CT;
      // 148: goto 15d
      // 14b: getstatic a/CT.g La/CT;
      // 14e: goto 15d
      // 151: getstatic a/CT.p La/CT;
      // 154: goto 15d
      // 157: getstatic a/CT.L La/CT;
      // 15a: goto 15d
      // 15d: areturn
      // try (24 -> 29): 29 java/lang/MatchException
      // try (57 -> 62): 63 java/lang/MatchException
      // try (60 -> 68): 68 java/lang/MatchException
      // try (73 -> 77): 78 java/lang/MatchException
   }

   @Override
   public boolean o() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Vt.a J
      // 03: ldc2_w 40987290419726
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -8723553759521536630
      // 0b: lload 1
      // 0c: invokedynamic C (JJ)I bsm=a/Vt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: getstatic a/V3.p Lnet/minecraft/client/Minecraft;
      // 14: getfield net/minecraft/client/Minecraft.gui Lnet/minecraft/client/gui/Gui;
      // 17: invokevirtual net/minecraft/client/gui/Gui.screen ()Lnet/minecraft/client/gui/screens/Screen;
      // 1a: astore 4
      // 1c: istore 3
      // 1d: aload 4
      // 1f: iload 3
      // 20: ifne 45
      // 23: ifnull b6
      // 26: goto 33
      // 29: ldc2_w -8723501186351981642
      // 2c: lload 1
      // 2d: invokedynamic C (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/Vt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32: athrow
      // 33: aload 4
      // 35: invokevirtual net/minecraft/client/gui/screens/Screen.getFocused ()Lnet/minecraft/client/gui/components/events/GuiEventListener;
      // 38: goto 45
      // 3b: ldc2_w -8723501186351981642
      // 3e: lload 1
      // 3f: invokedynamic C (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/Vt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44: athrow
      // 45: instanceof net/minecraft/client/gui/components/EditBox
      // 48: iload 3
      // 49: ifne b3
      // 4c: ifne b2
      // 4f: goto 5c
      // 52: ldc2_w -8723501186351981642
      // 55: lload 1
      // 56: invokedynamic C (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/Vt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b: athrow
      // 5c: aload 4
      // 5e: iload 3
      // 5f: ifne 91
      // 62: goto 6f
      // 65: ldc2_w -8723501186351981642
      // 68: lload 1
      // 69: invokedynamic C (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/Vt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6e: athrow
      // 6f: instanceof a/Q8
      // 72: ifeq b6
      // 75: goto 82
      // 78: ldc2_w -8723501186351981642
      // 7b: lload 1
      // 7c: invokedynamic C (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/Vt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 81: athrow
      // 82: aload 4
      // 84: goto 91
      // 87: ldc2_w -8723501186351981642
      // 8a: lload 1
      // 8b: invokedynamic C (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/Vt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 90: athrow
      // 91: checkcast a/Q8
      // 94: astore 5
      // 96: aload 5
      // 98: invokevirtual a/Q8.B ()La/yN;
      // 9b: invokevirtual a/yN.F ()Z
      // 9e: iload 3
      // 9f: ifne b3
      // a2: ifeq b6
      // a5: goto b2
      // a8: ldc2_w -8723501186351981642
      // ab: lload 1
      // ac: invokedynamic C (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/Vt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b1: athrow
      // b2: bipush 1
      // b3: goto b7
      // b6: bipush 0
      // b7: ireturn
      // try (12 -> 16): 17 java/lang/MatchException
      // try (15 -> 23): 24 java/lang/MatchException
      // try (28 -> 32): 33 java/lang/MatchException
      // try (31 -> 40): 41 java/lang/MatchException
      // try (37 -> 47): 48 java/lang/MatchException
      // try (45 -> 53): 54 java/lang/MatchException
      // try (60 -> 66): 67 java/lang/MatchException
   }

   @Override
   public boolean N() {
      try {
         if (V3.p.gui.overlay() != null) {
            return true;
         }
      } catch (MatchException var1) {
         throw a(var1);
      }

      return false;
   }

   @Override
   public boolean b() {
      return V3.p.gui.hud.isHidden();
   }

   @Override
   public boolean S(CP param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Vt.a J
      // 03: ldc2_w 99211705878727
      // 06: lxor
      // 07: lstore 2
      // 08: lload 2
      // 09: dup2
      // 0a: ldc2_w 100076599334107
      // 0d: lxor
      // 0e: lstore 4
      // 10: pop2
      // 11: getstatic a/V3.p Lnet/minecraft/client/Minecraft;
      // 14: getfield net/minecraft/client/Minecraft.gui Lnet/minecraft/client/gui/Gui;
      // 17: invokevirtual net/minecraft/client/gui/Gui.screen ()Lnet/minecraft/client/gui/screens/Screen;
      // 1a: astore 6
      // 1c: lload 4
      // 1e: aload 1
      // 1f: bipush 2
      // 20: anewarray 4
      // 23: dup_x1
      // 24: swap
      // 25: bipush 1
      // 26: swap
      // 27: aastore
      // 28: dup_x2
      // 29: dup_x2
      // 2a: pop
      // 2b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2e: bipush 0
      // 2f: swap
      // 30: aastore
      // 31: invokestatic a/lV.o ([Ljava/lang/Object;)Lnet/minecraft/client/KeyMapping;
      // 34: checkcast net/minecraft/client/KeyMapping
      // 37: getfield net/minecraft/client/KeyMapping.key Lcom/mojang/blaze3d/platform/InputConstants$Key;
      // 3a: astore 7
      // 3c: getstatic a/CEo.v [I
      // 3f: aload 7
      // 41: invokevirtual com/mojang/blaze3d/platform/InputConstants$Key.getType ()Lcom/mojang/blaze3d/platform/InputConstants$Type;
      // 44: invokevirtual com/mojang/blaze3d/platform/InputConstants$Type.ordinal ()I
      // 47: iaload
      // 48: tableswitch 28 1 3 48 65 82
      // 64: new java/lang/MatchException
      // 67: dup
      // 68: aconst_null
      // 69: aconst_null
      // 6a: invokespecial java/lang/MatchException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 6d: athrow
      // 6e: ldc2_w -3736128832037138049
      // 71: lload 2
      // 72: invokedynamic C (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/Vt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 77: athrow
      // 78: new net/minecraft/client/input/KeyEvent
      // 7b: dup
      // 7c: aload 7
      // 7e: invokevirtual com/mojang/blaze3d/platform/InputConstants$Key.getValue ()I
      // 81: bipush 0
      // 82: bipush 0
      // 83: invokespecial net/minecraft/client/input/KeyEvent.<init> (III)V
      // 86: goto 9b
      // 89: new net/minecraft/client/input/KeyEvent
      // 8c: dup
      // 8d: bipush -1
      // 8e: aload 7
      // 90: invokevirtual com/mojang/blaze3d/platform/InputConstants$Key.getValue ()I
      // 93: bipush 0
      // 94: invokespecial net/minecraft/client/input/KeyEvent.<init> (III)V
      // 97: goto 9b
      // 9a: aconst_null
      // 9b: astore 8
      // 9d: aload 6
      // 9f: ifnull b4
      // a2: aload 8
      // a4: ifnonnull c0
      // a7: goto b4
      // aa: ldc2_w -3736128832037138049
      // ad: lload 2
      // ae: invokedynamic C (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/Vt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b3: athrow
      // b4: bipush 0
      // b5: ireturn
      // b6: ldc2_w -3736128832037138049
      // b9: lload 2
      // ba: invokedynamic C (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/Vt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bf: athrow
      // c0: aload 6
      // c2: aload 8
      // c4: invokevirtual net/minecraft/client/gui/screens/Screen.keyPressed (Lnet/minecraft/client/input/KeyEvent;)Z
      // c7: pop
      // c8: aload 6
      // ca: aload 8
      // cc: invokevirtual net/minecraft/client/gui/screens/Screen.keyReleased (Lnet/minecraft/client/input/KeyEvent;)Z
      // cf: pop
      // d0: bipush 1
      // d1: ireturn
      // try (34 -> 46): 46 java/lang/MatchException
      // try (68 -> 72): 73 java/lang/MatchException
      // try (70 -> 79): 79 java/lang/MatchException
   }

   @Override
   public void u() {
      V3.p.gui.openChatScreen(ChatMethod.MESSAGE);
   }

   @Override
   public void X(sa var1) {
      V3.p.gui.hud.getChat().addClientSystemMessage(l6.O(var1));
   }

   @Override
   public void A() {
      V3.p.gui.hud.getChat().clearMessages(false);
   }

   @Override
   public void K() {
      V3.p.gui.setScreen(null);
   }

   @Override
   public boolean i(lK param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Vt.a J
      // 03: ldc2_w 34050839795070
      // 06: lxor
      // 07: lstore 2
      // 08: lload 2
      // 09: dup2
      // 0a: ldc2_w 118034792193585
      // 0d: lxor
      // 0e: lstore 4
      // 10: dup2
      // 11: ldc2_w 20417298909907
      // 14: lxor
      // 15: dup2
      // 16: bipush 48
      // 18: lushr
      // 19: l2i
      // 1a: istore 6
      // 1c: dup2
      // 1d: bipush 16
      // 1f: lshl
      // 20: bipush 48
      // 22: lushr
      // 23: l2i
      // 24: istore 7
      // 26: dup2
      // 27: bipush 32
      // 29: lshl
      // 2a: bipush 32
      // 2c: lushr
      // 2d: l2i
      // 2e: istore 8
      // 30: pop2
      // 31: pop2
      // 32: ldc2_w -7953482646160076038
      // 35: lload 2
      // 36: invokedynamic C (JJ)I bsm=a/Vt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b: istore 9
      // 3d: getstatic a/V3.p Lnet/minecraft/client/Minecraft;
      // 40: iload 9
      // 42: ifne a7
      // 45: getfield net/minecraft/client/Minecraft.level Lnet/minecraft/client/multiplayer/ClientLevel;
      // 48: ifnonnull 8f
      // 4b: goto 58
      // 4e: ldc2_w -7953393926686274362
      // 51: lload 2
      // 52: invokedynamic C (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/Vt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57: athrow
      // 58: getstatic a/V3.p Lnet/minecraft/client/Minecraft;
      // 5b: iload 9
      // 5d: ifne a7
      // 60: goto 6d
      // 63: ldc2_w -7953393926686274362
      // 66: lload 2
      // 67: invokedynamic C (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/Vt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6c: athrow
      // 6d: getfield net/minecraft/client/Minecraft.gui Lnet/minecraft/client/gui/Gui;
      // 70: invokevirtual net/minecraft/client/gui/Gui.canInterruptScreen ()Z
      // 73: ifne 8f
      // 76: goto 83
      // 79: ldc2_w -7953393926686274362
      // 7c: lload 2
      // 7d: invokedynamic C (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/Vt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 82: athrow
      // 83: bipush 0
      // 84: ireturn
      // 85: ldc2_w -7953393926686274362
      // 88: lload 2
      // 89: invokedynamic C (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/Vt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8e: athrow
      // 8f: aload 0
      // 90: getfield a/Vt.Q Ljava/util/Map;
      // 93: aload 1
      // 94: iload 6
      // 96: i2s
      // 97: iload 7
      // 99: i2c
      // 9a: iload 8
      // 9c: aload 1
      // 9d: invokedynamic apply (SCILa/lK;)Ljava/util/function/Function; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, a/Vt.lambda$show$0 (SCILa/lK;La/lK;)La/Q8;, (La/lK;)La/Q8; ]
      // a2: invokeinterface java/util/Map.computeIfAbsent (Ljava/lang/Object;Ljava/util/function/Function;)Ljava/lang/Object; 3
      // a7: checkcast a/Q8
      // aa: astore 10
      // ac: aload 10
      // ae: getstatic a/V3.p Lnet/minecraft/client/Minecraft;
      // b1: getfield net/minecraft/client/Minecraft.gui Lnet/minecraft/client/gui/Gui;
      // b4: invokevirtual net/minecraft/client/gui/Gui.screen ()Lnet/minecraft/client/gui/screens/Screen;
      // b7: lload 4
      // b9: bipush 2
      // ba: anewarray 4
      // bd: dup_x2
      // be: dup_x2
      // bf: pop
      // c0: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // c3: bipush 1
      // c4: swap
      // c5: aastore
      // c6: dup_x1
      // c7: swap
      // c8: bipush 0
      // c9: swap
      // ca: aastore
      // cb: invokevirtual a/Q8.F ([Ljava/lang/Object;)V
      // ce: getstatic a/V3.p Lnet/minecraft/client/Minecraft;
      // d1: getfield net/minecraft/client/Minecraft.gui Lnet/minecraft/client/gui/Gui;
      // d4: aload 10
      // d6: invokevirtual net/minecraft/client/gui/Gui.setScreen (Lnet/minecraft/client/gui/screens/Screen;)V
      // d9: bipush 1
      // da: ireturn
      // try (37 -> 42): 43 java/lang/MatchException
      // try (40 -> 50): 51 java/lang/MatchException
      // try (47 -> 58): 59 java/lang/MatchException
      // try (55 -> 65): 65 java/lang/MatchException
   }

   @Override
   public void V(lK param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Vt.a J
      // 03: ldc2_w 83051991915327
      // 06: lxor
      // 07: lstore 2
      // 08: lload 2
      // 09: dup2
      // 0a: ldc2_w 116440096548178
      // 0d: lxor
      // 0e: lstore 4
      // 10: pop2
      // 11: ldc2_w -6927032617761516240
      // 14: lload 2
      // 15: invokedynamic C (JJ)I bsm=a/Vt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a: getstatic a/V3.p Lnet/minecraft/client/Minecraft;
      // 1d: getfield net/minecraft/client/Minecraft.gui Lnet/minecraft/client/gui/Gui;
      // 20: invokevirtual net/minecraft/client/gui/Gui.screen ()Lnet/minecraft/client/gui/screens/Screen;
      // 23: astore 8
      // 25: istore 6
      // 27: aload 8
      // 29: iload 6
      // 2b: ifeq 50
      // 2e: instanceof a/Q8
      // 31: ifeq 88
      // 34: goto 41
      // 37: ldc2_w -6926946148081892729
      // 3a: lload 2
      // 3b: invokedynamic C (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/Vt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40: athrow
      // 41: aload 8
      // 43: goto 50
      // 46: ldc2_w -6926946148081892729
      // 49: lload 2
      // 4a: invokedynamic C (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/Vt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f: athrow
      // 50: checkcast a/Q8
      // 53: astore 7
      // 55: aload 7
      // 57: invokevirtual a/Q8.B ()La/yN;
      // 5a: aload 1
      // 5b: if_acmpne 88
      // 5e: getstatic a/V3.p Lnet/minecraft/client/Minecraft;
      // 61: getfield net/minecraft/client/Minecraft.gui Lnet/minecraft/client/gui/Gui;
      // 64: aload 7
      // 66: lload 4
      // 68: bipush 1
      // 69: anewarray 4
      // 6c: dup_x2
      // 6d: dup_x2
      // 6e: pop
      // 6f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 72: bipush 0
      // 73: swap
      // 74: aastore
      // 75: invokevirtual a/Q8.Q ([Ljava/lang/Object;)Lnet/minecraft/client/gui/screens/Screen;
      // 78: invokevirtual net/minecraft/client/gui/Gui.setScreen (Lnet/minecraft/client/gui/screens/Screen;)V
      // 7b: goto 88
      // 7e: ldc2_w -6926946148081892729
      // 81: lload 2
      // 82: invokedynamic C (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/Vt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 87: athrow
      // 88: return
      // try (18 -> 23): 24 java/lang/MatchException
      // try (21 -> 29): 30 java/lang/MatchException
      // try (36 -> 55): 56 java/lang/MatchException
   }

   private static yN b(Object[] param0) {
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
      // 0b: dup
      // 0c: bipush 1
      // 0d: aaload
      // 0e: checkcast a/lK
      // 11: astore 3
      // 12: pop
      // 13: getstatic a/Vt.a J
      // 16: lload 1
      // 17: lxor
      // 18: lstore 1
      // 19: ldc2_w -3877102060004357804
      // 1c: lload 1
      // 1d: invokedynamic C (JJ)I bsm=a/Vt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22: istore 4
      // 24: aload 3
      // 25: iload 4
      // 27: ifne 4b
      // 2a: instanceof a/yN
      // 2d: ifeq 55
      // 30: goto 3d
      // 33: ldc2_w -3877150922178439320
      // 36: lload 1
      // 37: invokedynamic C (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/Vt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c: athrow
      // 3d: aload 3
      // 3e: goto 4b
      // 41: ldc2_w -3877150922178439320
      // 44: lload 1
      // 45: invokedynamic C (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/Vt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a: athrow
      // 4b: checkcast a/yN
      // 4e: astore 5
      // 50: iload 4
      // 52: ifeq 72
      // 55: new java/lang/IllegalArgumentException
      // 58: dup
      // 59: aload 3
      // 5a: invokeinterface a/lK.getClass ()Ljava/lang/Class; 1
      // 5f: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 62: pop
      // 63: aconst_null
      // 64: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 67: athrow
      // 68: ldc2_w -3877150922178439320
      // 6b: lload 1
      // 6c: invokedynamic C (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/Vt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 71: athrow
      // 72: aload 5
      // 74: areturn
      // try (21 -> 26): 27 java/lang/MatchException
      // try (24 -> 32): 33 java/lang/MatchException
      // try (39 -> 50): 50 java/lang/MatchException
   }

   static {
      a();
      long var0 = a ^ 98453423721673L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var4 = 8950347313458859533L;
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
      long var7 = (var6[0] & 255L) << 56
         | (var6[1] & 255L) << 48
         | (var6[2] & 255L) << 40
         | (var6[3] & 255L) << 32
         | (var6[4] & 255L) << 24
         | (var6[5] & 255L) << 16
         | (var6[6] & 255L) << 8
         | var6[7] & 255L;
      byte var10001 = -1;
      b = var7;
   }

   private static MatchException a(MatchException var0) {
      return var0;
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (d[var4] != null) {
         return var4;
      }

      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 30;
         case 1 -> 20;
         case 2 -> 29;
         case 3 -> 18;
         case 4 -> 57;
         case 5 -> 25;
         case 6 -> 56;
         case 7 -> 36;
         case 8 -> 41;
         case 9 -> 7;
         case 10 -> 4;
         case 11 -> 28;
         case 12 -> 49;
         case 13 -> 1;
         case 14 -> 34;
         case 15 -> 16;
         case 16 -> 9;
         case 17 -> 47;
         case 18 -> 15;
         case 19 -> 12;
         case 20 -> 6;
         case 21 -> 39;
         case 22 -> 17;
         case 23 -> 48;
         case 24 -> 43;
         case 25 -> 19;
         case 26 -> 37;
         case 27 -> 45;
         case 28 -> 10;
         case 29 -> 26;
         case 30 -> 54;
         case 31 -> 35;
         case 32 -> 42;
         case 33 -> 24;
         case 34 -> 40;
         case 35 -> 3;
         case 36 -> 62;
         case 37 -> 14;
         case 38 -> 60;
         case 39 -> 5;
         case 40 -> 31;
         case 41 -> 27;
         case 42 -> 50;
         case 43 -> 52;
         case 44 -> 61;
         case 45 -> 59;
         case 46 -> 55;
         case 47 -> 33;
         case 48 -> 22;
         case 49 -> 38;
         case 50 -> 8;
         case 51 -> 46;
         case 52 -> 13;
         case 53 -> 21;
         case 54 -> 11;
         case 55 -> 2;
         case 56 -> 44;
         case 57 -> 0;
         case 58 -> 53;
         case 59 -> 23;
         case 60 -> 51;
         case 61 -> 32;
         case 62 -> 58;
         default -> 63;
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

      d[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      c[0] = "o*\t$";
      c[1] = "0u\u0012\u000fy\u0006;z\u0003@\u001a\u000b.w\f+/\t?d\u0010\u00078\u0004";
      c[2] = "c05\u0019";
      c[3] = int.class;
      d[3] = "java/lang/Integer";
      c[4] = "g\u000ba+\rAl\u0004pdlOg\u000ft>";
      c[5] = "\u0007-8c\u001dc^$8is\u0004>zgn\u0015b\u000f~g=\f]";
      c[6] = "-dW\b.\u0010tmW\u0002@^\u00143\b\u0005&\u0011%7\bV?.";
      c[7] = ";)F^C:kw\u0017nEJ?*F\u0002\u0011r6~Z\u001e,s?sJS\u0014zkoVn";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = c[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(d[var4], false, Vt.class.getClassLoader());
            c[var4] = var5;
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
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = d[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            c[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  c[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(331263956852681L, 0L);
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
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = d[var4];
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
            c[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(331263956852681L, 0L);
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
                  c[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(331263956852681L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 205 && var8 != 'z' && var8 != 'l' && var8 != 238) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)c[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'm') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'C') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)c[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 205) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'z') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'l') {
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
         throw new RuntimeException("a/Vt" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
