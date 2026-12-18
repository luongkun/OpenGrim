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
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.AbstractMap.SimpleImmutableEntry;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.client.model.Model;
import net.minecraft.client.renderer.RenderBuffers;
import net.minecraft.client.renderer.SubmitNodeStorage;
import net.minecraft.client.renderer.feature.FeatureRenderDispatcher;
import net.minecraft.client.renderer.rendertype.RenderType;
import org.jspecify.annotations.Nullable;

public class Ki implements AutoCloseable {
   private static final Set<Ki> B;
   private final SubmitNodeStorage r;
   private final RenderBuffers o;
   private final FeatureRenderDispatcher g;
   private final Runnable T;
   private FeatureRenderDispatcher.@Nullable PreparedFrame x;
   private boolean u;
   private static final long a = odd.Gt(MethodHandles.lookup().lookupClass());
   private static final long b;
   private static final Object[] c = new Object[12];
   private static final String[] d = new String[12];

   public Ki() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Ki.a J
      // 03: ldc2_w 83065737809948
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 8910294229600271815
      // 0b: lload 1
      // 0c: invokedynamic Ç (JJ)[Ljava/lang/String; bsm=a/Ki.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 0
      // 12: invokespecial java/lang/Object.<init> ()V
      // 15: astore 3
      // 16: aload 0
      // 17: new net/minecraft/client/renderer/SubmitNodeStorage
      // 1a: dup
      // 1b: invokespecial net/minecraft/client/renderer/SubmitNodeStorage.<init> ()V
      // 1e: putfield a/Ki.r Lnet/minecraft/client/renderer/SubmitNodeStorage;
      // 21: aload 0
      // 22: new net/minecraft/client/renderer/RenderBuffers
      // 25: dup
      // 26: bipush 1
      // 27: invokespecial net/minecraft/client/renderer/RenderBuffers.<init> (I)V
      // 2a: putfield a/Ki.o Lnet/minecraft/client/renderer/RenderBuffers;
      // 2d: aload 0
      // 2e: new net/minecraft/client/renderer/feature/FeatureRenderDispatcher
      // 31: dup
      // 32: aload 0
      // 33: getfield a/Ki.o Lnet/minecraft/client/renderer/RenderBuffers;
      // 36: getstatic a/V3.p Lnet/minecraft/client/Minecraft;
      // 39: invokevirtual net/minecraft/client/Minecraft.getModelManager ()Lnet/minecraft/client/resources/model/ModelManager;
      // 3c: getstatic a/V3.p Lnet/minecraft/client/Minecraft;
      // 3f: invokevirtual net/minecraft/client/Minecraft.getAtlasManager ()Lnet/minecraft/client/resources/model/sprite/AtlasManager;
      // 42: getstatic a/V3.p Lnet/minecraft/client/Minecraft;
      // 45: getfield net/minecraft/client/Minecraft.font Lnet/minecraft/client/gui/Font;
      // 48: getstatic a/V3.p Lnet/minecraft/client/Minecraft;
      // 4b: getfield net/minecraft/client/Minecraft.gameRenderer Lnet/minecraft/client/renderer/GameRenderer;
      // 4e: invokevirtual net/minecraft/client/renderer/GameRenderer.gameRenderState ()Lnet/minecraft/client/renderer/state/GameRenderState;
      // 51: invokespecial net/minecraft/client/renderer/feature/FeatureRenderDispatcher.<init> (Lnet/minecraft/client/renderer/RenderBuffers;Lnet/minecraft/client/resources/model/ModelManager;Lnet/minecraft/client/resources/model/sprite/AtlasManager;Lnet/minecraft/client/gui/Font;Lnet/minecraft/client/renderer/state/GameRenderState;)V
      // 54: putfield a/Ki.g Lnet/minecraft/client/renderer/feature/FeatureRenderDispatcher;
      // 57: aload 0
      // 58: aload 0
      // 59: invokedynamic run (La/Ki;)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, a/Ki.O ()V, ()V ]
      // 5e: putfield a/Ki.T Ljava/lang/Runnable;
      // 61: getstatic a/Ki.B Ljava/util/Set;
      // 64: dup
      // 65: astore 4
      // 67: monitorenter
      // 68: getstatic a/Ki.B Ljava/util/Set;
      // 6b: aload 0
      // 6c: invokeinterface java/util/Set.add (Ljava/lang/Object;)Z 2
      // 71: pop
      // 72: aload 4
      // 74: monitorexit
      // 75: goto 80
      // 78: astore 5
      // 7a: aload 4
      // 7c: monitorexit
      // 7d: aload 5
      // 7f: athrow
      // 80: aload 3
      // 81: ifnull b5
      // 84: ldc2_w 8910363233192641246
      // 87: lload 1
      // 88: invokedynamic Ç (JJ)Z bsm=a/Ki.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8d: ifeq ab
      // 90: goto 9d
      // 93: ldc2_w 8910150361392361540
      // 96: lload 1
      // 97: invokedynamic Ç (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Ki.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9c: athrow
      // 9d: bipush 0
      // 9e: goto ac
      // a1: ldc2_w 8910150361392361540
      // a4: lload 1
      // a5: invokedynamic Ç (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Ki.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // aa: athrow
      // ab: bipush 1
      // ac: ldc2_w 8910210782982936260
      // af: lload 1
      // b0: invokedynamic Ç (ZJJ)V bsm=a/Ki.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b5: return
      // try (45 -> 51): 52 null
      // try (52 -> 55): 52 null
      // try (57 -> 63): 64 a/Pl
      // try (59 -> 70): 70 a/Pl
   }

   public SubmitNodeStorage u() {
      return this.r;
   }

   public FeatureRenderDispatcher e() {
      return this.g;
   }

   public void L() {
      this.r.getSubmitsPerOrder().clear();
   }

   public void s(Model<?> var1, PoseStack var2, RenderType var3, int var4, int var5, int var6) {
      this.r.submitCustomGeometry(var2, var3, (var4x, var5x) -> {
         PoseStack var6x = new PoseStack();
         var6x.last().set(var4x);
         var1.renderToBuffer(var6x, var5x, var4, var5, var6);
      });
   }

   public void g() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Ki.a J
      // 03: ldc2_w 140719329755841
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 2988856417167552282
      // 0b: lload 1
      // 0c: invokedynamic Ç (JJ)[Ljava/lang/String; bsm=a/Ki.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: aload 0
      // 13: aload 3
      // 14: ifnonnull 36
      // 17: getfield a/Ki.u Z
      // 1a: ifeq 35
      // 1d: goto 2a
      // 20: ldc2_w 2988704585285001881
      // 23: lload 1
      // 24: invokedynamic Ç (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Ki.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: athrow
      // 2a: return
      // 2b: ldc2_w 2988704585285001881
      // 2e: lload 1
      // 2f: invokedynamic Ç (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Ki.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34: athrow
      // 35: aload 0
      // 36: getfield a/Ki.g Lnet/minecraft/client/renderer/feature/FeatureRenderDispatcher;
      // 39: aload 0
      // 3a: getfield a/Ki.r Lnet/minecraft/client/renderer/SubmitNodeStorage;
      // 3d: invokevirtual net/minecraft/client/renderer/feature/FeatureRenderDispatcher.prepareFrame (Lnet/minecraft/client/renderer/SubmitNodeStorage;)Lnet/minecraft/client/renderer/feature/FeatureRenderDispatcher$PreparedFrame;
      // 40: astore 4
      // 42: aload 3
      // 43: ifnonnull 9a
      // 46: aload 0
      // 47: aload 4
      // 49: putfield a/Ki.x Lnet/minecraft/client/renderer/feature/FeatureRenderDispatcher$PreparedFrame;
      // 4c: aload 0
      // 4d: getfield a/Ki.T Ljava/lang/Runnable;
      // 50: bipush 1
      // 51: anewarray 4
      // 54: dup_x1
      // 55: swap
      // 56: bipush 0
      // 57: swap
      // 58: aastore
      // 59: invokestatic a/F0.S ([Ljava/lang/Object;)V
      // 5c: aload 4
      // 5e: ifnull 95
      // 61: aload 4
      // 63: invokevirtual net/minecraft/client/renderer/feature/FeatureRenderDispatcher$PreparedFrame.close ()V
      // 66: goto 95
      // 69: astore 5
      // 6b: aload 3
      // 6c: ifnonnull 86
      // 6f: aload 4
      // 71: ifnull 92
      // 74: goto 81
      // 77: ldc2_w 2988704585285001881
      // 7a: lload 1
      // 7b: invokedynamic Ç (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Ki.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 80: athrow
      // 81: aload 4
      // 83: invokevirtual net/minecraft/client/renderer/feature/FeatureRenderDispatcher$PreparedFrame.close ()V
      // 86: goto 92
      // 89: astore 6
      // 8b: aload 5
      // 8d: aload 6
      // 8f: invokevirtual java/lang/Throwable.addSuppressed (Ljava/lang/Throwable;)V
      // 92: aload 5
      // 94: athrow
      // 95: aload 0
      // 96: aconst_null
      // 97: putfield a/Ki.x Lnet/minecraft/client/renderer/feature/FeatureRenderDispatcher$PreparedFrame;
      // 9a: goto a7
      // 9d: astore 7
      // 9f: aload 0
      // a0: aconst_null
      // a1: putfield a/Ki.x Lnet/minecraft/client/renderer/feature/FeatureRenderDispatcher$PreparedFrame;
      // a4: aload 7
      // a6: athrow
      // a7: return
      // try (11 -> 19): 19 java/lang/Throwable
      // try (8 -> 13): 14 java/lang/Throwable
      // try (31 -> 44): 49 java/lang/Throwable
      // try (50 -> 54): 55 java/lang/Throwable
      // try (59 -> 61): 62 java/lang/Throwable
      // try (23 -> 68): 72 null
      // try (72 -> 73): 72 null
   }

   private void O() {
      FeatureRenderDispatcher.PreparedFrame var1 = Objects.requireNonNull(this.x, null);
      var1.executeSolid();
      var1.executeTranslucent();
      var1.executeTranslucentAfterTerrain();
      var1.executeAlwaysOnTop();
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void E() {
      long var0 = a ^ 78332459292216L;
      String[] var10000 = a<"Ç">(-179099626984703005L, var0);
      Set var3 = B;
      synchronized (B){} // $VF: monitorenter 
      String[] var2 = var10000;

      try {
         Iterator var4 = B.iterator();

         while (true) {
            if (var4.hasNext()) {
               Ki var5 = (Ki)var4.next();

               try {
                  if (var2 != null) {
                     break;
                  }

                  var5.o.endFrame();
                  if (var2 == null) {
                     continue;
                  }
               } catch (Pl var9) {
                  throw a<"Ç">(var9, -179235540460194208L, var0);
               }
            }

            // $VF: monitorexit
            break;
         }
      } finally {
         // $VF: monitorexit
      }
   }

   @Override
   public void close() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/Ki.a J
      // 003: ldc2_w 30738198566556
      // 006: lxor
      // 007: lstore 1
      // 008: ldc2_w -204938949755733177
      // 00b: lload 1
      // 00c: invokedynamic Ç (JJ)[Ljava/lang/String; bsm=a/Ki.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: astore 3
      // 012: aload 0
      // 013: aload 3
      // 014: ifnonnull 048
      // 017: getfield a/Ki.u Z
      // 01a: ifeq 035
      // 01d: goto 02a
      // 020: ldc2_w -205082062972012860
      // 023: lload 1
      // 024: invokedynamic Ç (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Ki.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 029: athrow
      // 02a: return
      // 02b: ldc2_w -205082062972012860
      // 02e: lload 1
      // 02f: invokedynamic Ç (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Ki.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 034: athrow
      // 035: aload 0
      // 036: invokevirtual a/Ki.g ()V
      // 039: aload 0
      // 03a: getfield a/Ki.g Lnet/minecraft/client/renderer/feature/FeatureRenderDispatcher;
      // 03d: invokevirtual net/minecraft/client/renderer/feature/FeatureRenderDispatcher.close ()V
      // 040: aload 0
      // 041: getfield a/Ki.o Lnet/minecraft/client/renderer/RenderBuffers;
      // 044: invokevirtual net/minecraft/client/renderer/RenderBuffers.close ()V
      // 047: aload 0
      // 048: getstatic a/Ki.b J
      // 04b: l2i
      // 04c: putfield a/Ki.u Z
      // 04f: getstatic a/Ki.B Ljava/util/Set;
      // 052: dup
      // 053: astore 4
      // 055: monitorenter
      // 056: getstatic a/Ki.B Ljava/util/Set;
      // 059: aload 0
      // 05a: invokeinterface java/util/Set.remove (Ljava/lang/Object;)Z 2
      // 05f: pop
      // 060: aload 4
      // 062: monitorexit
      // 063: goto 06e
      // 066: astore 5
      // 068: aload 4
      // 06a: monitorexit
      // 06b: aload 5
      // 06d: athrow
      // 06e: goto 09d
      // 071: astore 6
      // 073: aload 0
      // 074: getstatic a/Ki.b J
      // 077: l2i
      // 078: putfield a/Ki.u Z
      // 07b: getstatic a/Ki.B Ljava/util/Set;
      // 07e: dup
      // 07f: astore 7
      // 081: monitorenter
      // 082: getstatic a/Ki.B Ljava/util/Set;
      // 085: aload 0
      // 086: invokeinterface java/util/Set.remove (Ljava/lang/Object;)Z 2
      // 08b: pop
      // 08c: aload 7
      // 08e: monitorexit
      // 08f: goto 09a
      // 092: astore 8
      // 094: aload 7
      // 096: monitorexit
      // 097: aload 8
      // 099: athrow
      // 09a: aload 6
      // 09c: athrow
      // 09d: goto 102
      // 0a0: astore 9
      // 0a2: aload 0
      // 0a3: getfield a/Ki.o Lnet/minecraft/client/renderer/RenderBuffers;
      // 0a6: invokevirtual net/minecraft/client/renderer/RenderBuffers.close ()V
      // 0a9: aload 0
      // 0aa: getstatic a/Ki.b J
      // 0ad: l2i
      // 0ae: putfield a/Ki.u Z
      // 0b1: getstatic a/Ki.B Ljava/util/Set;
      // 0b4: dup
      // 0b5: astore 10
      // 0b7: monitorenter
      // 0b8: getstatic a/Ki.B Ljava/util/Set;
      // 0bb: aload 0
      // 0bc: invokeinterface java/util/Set.remove (Ljava/lang/Object;)Z 2
      // 0c1: pop
      // 0c2: aload 10
      // 0c4: monitorexit
      // 0c5: goto 0d0
      // 0c8: astore 11
      // 0ca: aload 10
      // 0cc: monitorexit
      // 0cd: aload 11
      // 0cf: athrow
      // 0d0: goto 0ff
      // 0d3: astore 12
      // 0d5: aload 0
      // 0d6: getstatic a/Ki.b J
      // 0d9: l2i
      // 0da: putfield a/Ki.u Z
      // 0dd: getstatic a/Ki.B Ljava/util/Set;
      // 0e0: dup
      // 0e1: astore 13
      // 0e3: monitorenter
      // 0e4: getstatic a/Ki.B Ljava/util/Set;
      // 0e7: aload 0
      // 0e8: invokeinterface java/util/Set.remove (Ljava/lang/Object;)Z 2
      // 0ed: pop
      // 0ee: aload 13
      // 0f0: monitorexit
      // 0f1: goto 0fc
      // 0f4: astore 14
      // 0f6: aload 13
      // 0f8: monitorexit
      // 0f9: aload 14
      // 0fb: athrow
      // 0fc: aload 12
      // 0fe: athrow
      // 0ff: aload 9
      // 101: athrow
      // 102: goto 1d3
      // 105: astore 15
      // 107: aload 0
      // 108: getfield a/Ki.g Lnet/minecraft/client/renderer/feature/FeatureRenderDispatcher;
      // 10b: invokevirtual net/minecraft/client/renderer/feature/FeatureRenderDispatcher.close ()V
      // 10e: aload 0
      // 10f: getfield a/Ki.o Lnet/minecraft/client/renderer/RenderBuffers;
      // 112: invokevirtual net/minecraft/client/renderer/RenderBuffers.close ()V
      // 115: aload 0
      // 116: getstatic a/Ki.b J
      // 119: l2i
      // 11a: putfield a/Ki.u Z
      // 11d: getstatic a/Ki.B Ljava/util/Set;
      // 120: dup
      // 121: astore 16
      // 123: monitorenter
      // 124: getstatic a/Ki.B Ljava/util/Set;
      // 127: aload 0
      // 128: invokeinterface java/util/Set.remove (Ljava/lang/Object;)Z 2
      // 12d: pop
      // 12e: aload 16
      // 130: monitorexit
      // 131: goto 13c
      // 134: astore 17
      // 136: aload 16
      // 138: monitorexit
      // 139: aload 17
      // 13b: athrow
      // 13c: goto 16b
      // 13f: astore 18
      // 141: aload 0
      // 142: getstatic a/Ki.b J
      // 145: l2i
      // 146: putfield a/Ki.u Z
      // 149: getstatic a/Ki.B Ljava/util/Set;
      // 14c: dup
      // 14d: astore 19
      // 14f: monitorenter
      // 150: getstatic a/Ki.B Ljava/util/Set;
      // 153: aload 0
      // 154: invokeinterface java/util/Set.remove (Ljava/lang/Object;)Z 2
      // 159: pop
      // 15a: aload 19
      // 15c: monitorexit
      // 15d: goto 168
      // 160: astore 20
      // 162: aload 19
      // 164: monitorexit
      // 165: aload 20
      // 167: athrow
      // 168: aload 18
      // 16a: athrow
      // 16b: goto 1d0
      // 16e: astore 21
      // 170: aload 0
      // 171: getfield a/Ki.o Lnet/minecraft/client/renderer/RenderBuffers;
      // 174: invokevirtual net/minecraft/client/renderer/RenderBuffers.close ()V
      // 177: aload 0
      // 178: getstatic a/Ki.b J
      // 17b: l2i
      // 17c: putfield a/Ki.u Z
      // 17f: getstatic a/Ki.B Ljava/util/Set;
      // 182: dup
      // 183: astore 22
      // 185: monitorenter
      // 186: getstatic a/Ki.B Ljava/util/Set;
      // 189: aload 0
      // 18a: invokeinterface java/util/Set.remove (Ljava/lang/Object;)Z 2
      // 18f: pop
      // 190: aload 22
      // 192: monitorexit
      // 193: goto 19e
      // 196: astore 23
      // 198: aload 22
      // 19a: monitorexit
      // 19b: aload 23
      // 19d: athrow
      // 19e: goto 1cd
      // 1a1: astore 24
      // 1a3: aload 0
      // 1a4: getstatic a/Ki.b J
      // 1a7: l2i
      // 1a8: putfield a/Ki.u Z
      // 1ab: getstatic a/Ki.B Ljava/util/Set;
      // 1ae: dup
      // 1af: astore 25
      // 1b1: monitorenter
      // 1b2: getstatic a/Ki.B Ljava/util/Set;
      // 1b5: aload 0
      // 1b6: invokeinterface java/util/Set.remove (Ljava/lang/Object;)Z 2
      // 1bb: pop
      // 1bc: aload 25
      // 1be: monitorexit
      // 1bf: goto 1ca
      // 1c2: astore 26
      // 1c4: aload 25
      // 1c6: monitorexit
      // 1c7: aload 26
      // 1c9: athrow
      // 1ca: aload 24
      // 1cc: athrow
      // 1cd: aload 21
      // 1cf: athrow
      // 1d0: aload 15
      // 1d2: athrow
      // 1d3: return
      // try (11 -> 19): 19 a/Pl
      // try (8 -> 13): 14 a/Pl
      // try (39 -> 45): 46 null
      // try (46 -> 49): 46 null
      // try (28 -> 31): 52 null
      // try (61 -> 67): 68 null
      // try (68 -> 71): 68 null
      // try (25 -> 28): 76 null
      // try (88 -> 94): 95 null
      // try (95 -> 98): 95 null
      // try (77 -> 80): 101 null
      // try (110 -> 116): 117 null
      // try (117 -> 120): 117 null
      // try (101 -> 102): 101 null
      // try (76 -> 77): 76 null
      // try (23 -> 25): 127 null
      // try (142 -> 148): 149 null
      // try (149 -> 152): 149 null
      // try (131 -> 134): 155 null
      // try (164 -> 170): 171 null
      // try (171 -> 174): 171 null
      // try (155 -> 156): 155 null
      // try (128 -> 131): 179 null
      // try (191 -> 197): 198 null
      // try (198 -> 201): 198 null
      // try (180 -> 183): 204 null
      // try (213 -> 219): 220 null
      // try (220 -> 223): 220 null
      // try (204 -> 205): 204 null
      // try (179 -> 180): 179 null
      // try (127 -> 128): 127 null
   }

   public static void p() {
      List var0;
      synchronized (B) {
         var0 = List.copyOf(B);
      }

      var0.forEach(Ki::close);
   }

   static {
      a();
      long var0 = a ^ 67885683517624L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var4 = 4969969548086717755L;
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
      B = Collections.newSetFromMap(new IdentityHashMap<>());
   }

   private static Throwable a(Throwable var0) {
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
         case 0 -> 31;
         case 1 -> 54;
         case 2 -> 59;
         case 3 -> 18;
         case 4 -> 12;
         case 5 -> 6;
         case 6 -> 46;
         case 7 -> 1;
         case 8 -> 38;
         case 9 -> 26;
         case 10 -> 63;
         case 11 -> 53;
         case 12 -> 40;
         case 13 -> 9;
         case 14 -> 60;
         case 15 -> 17;
         case 16 -> 14;
         case 17 -> 57;
         case 18 -> 42;
         case 19 -> 19;
         case 20 -> 24;
         case 21 -> 56;
         case 22 -> 21;
         case 23 -> 44;
         case 24 -> 11;
         case 25 -> 33;
         case 26 -> 22;
         case 27 -> 10;
         case 28 -> 4;
         case 29 -> 43;
         case 30 -> 39;
         case 31 -> 34;
         case 32 -> 30;
         case 33 -> 52;
         case 34 -> 27;
         case 35 -> 37;
         case 36 -> 62;
         case 37 -> 13;
         case 38 -> 5;
         case 39 -> 61;
         case 40 -> 8;
         case 41 -> 16;
         case 42 -> 32;
         case 43 -> 25;
         case 44 -> 35;
         case 45 -> 45;
         case 46 -> 48;
         case 47 -> 23;
         case 48 -> 47;
         case 49 -> 55;
         case 50 -> 28;
         case 51 -> 58;
         case 52 -> 36;
         case 53 -> 0;
         case 54 -> 29;
         case 55 -> 7;
         case 56 -> 49;
         case 57 -> 3;
         case 58 -> 2;
         case 59 -> 15;
         case 60 -> 20;
         case 61 -> 41;
         case 62 -> 50;
         default -> 51;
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
      c[0] = "iG'6";
      c[1] = "\u0010qI4\u000e\u0007\u001b~X{t\u0003\b\u007fH4B\u0007\u001f";
      c[2] = "[m?Q";
      c[3] = "\u00154\u000e\"\u0007\u0014`\u0014\u0005-\u0016[\u001d\f\u0016*\u001f\u0012u";
      c[4] = "$iEw";
      c[5] = boolean.class;
      d[5] = "java/lang/Boolean";
      c[6] = void.class;
      d[6] = "java/lang/Void";
      c[7] = "\u0015Nf7K1\u001eAwx*?\u0015Js\"";
      c[8] = "\u0003V|tl?\u000eX$\u0018gX\u0018H|rw5\u001fY3\u0018u9\\C:ur(\u0013)";
      c[9] = "R0ysV!Rg,v10ie.w\u000b0Y:,*RHUi-.K+\u0007&t41";
      c[10] = "oqa`\u0010L6y<:aEV/l6\u0001V7$c#\u001d7";
      c[11] = "&0\u000f\u00001\u0006&gZ\u0005V\u000f\u001deX\u0004l\u0017-:ZY5o";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = c[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(d[var4], false, Ki.class.getClassLoader());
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
            var12 = b(536609226634207L, 0L);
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
            var23 = b(536609226634207L, 0L);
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
            var23 = b(536609226634207L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 193 && var8 != 225 && var8 != 186 && var8 != 212) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)c[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 230) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 199) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)c[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 193) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 225) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 186) {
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
         throw new RuntimeException("a/Ki" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
