package a;

import com.mojang.blaze3d.GpuFormat;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.pipeline.TextureTarget;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.jspecify.annotations.Nullable;

public class jf extends TextureTarget implements jI {
   private static final int s;
   private static final Set<jf> o;
   private final boolean j;
   private final GpuFormat R;
   private boolean t;
   private GpuTextureView[] d;
   private static final long a = odd.wr(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map e = new HashMap(13);
   private static final long[] f;
   private static final ConcurrentMap g;
   private static final Map h;
   private static final Object[] i = new Object[8];
   private static final String[] k = new String[8];

   public jf() {
      this(GpuFormat.RGBA8_UNORM, true, false);
   }

   public jf(boolean var1) {
      this(GpuFormat.RGBA8_UNORM, true, var1);
   }

   public jf(GpuFormat var1, boolean var2) {
      this(var1, var2, false);
   }

   public jf(GpuFormat param1, boolean param2, boolean param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/jf.a J
      // 03: ldc2_w 133356187877724
      // 06: lxor
      // 07: lstore 4
      // 09: ldc2_w -6826164854635959794
      // 0c: lload 4
      // 0e: invokedynamic G (JJ)Z bsm=a/jf.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: aload 0
      // 14: sipush 12501
      // 17: ldc2_w 3825796408038106294
      // 1a: lload 4
      // 1c: lxor
      // 1d: invokedynamic a (IJ)I bsm=a/jf.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22: invokestatic a/J1.K (I)Ljava/lang/String;
      // 25: getstatic a/V3.p Lnet/minecraft/client/Minecraft;
      // 28: invokevirtual net/minecraft/client/Minecraft.getWindow ()Lcom/mojang/blaze3d/platform/Window;
      // 2b: invokevirtual com/mojang/blaze3d/platform/Window.getWidth ()I
      // 2e: getstatic a/V3.p Lnet/minecraft/client/Minecraft;
      // 31: invokevirtual net/minecraft/client/Minecraft.getWindow ()Lcom/mojang/blaze3d/platform/Window;
      // 34: invokevirtual com/mojang/blaze3d/platform/Window.getHeight ()I
      // 37: iload 2
      // 38: aload 1
      // 39: invokespecial com/mojang/blaze3d/pipeline/TextureTarget.<init> (Ljava/lang/String;IIZLcom/mojang/blaze3d/GpuFormat;)V
      // 3c: istore 6
      // 3e: aload 0
      // 3f: aload 1
      // 40: putfield a/jf.R Lcom/mojang/blaze3d/GpuFormat;
      // 43: aload 0
      // 44: iload 6
      // 46: ifne 6e
      // 49: iload 3
      // 4a: putfield a/jf.j Z
      // 4d: iload 3
      // 4e: ifeq 79
      // 51: goto 5f
      // 54: ldc2_w -6826209249423251519
      // 57: lload 4
      // 59: invokedynamic G (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jf.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e: athrow
      // 5f: aload 0
      // 60: goto 6e
      // 63: ldc2_w -6826209249423251519
      // 66: lload 4
      // 68: invokedynamic G (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jf.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6d: athrow
      // 6e: aload 0
      // 6f: getfield a/jf.width I
      // 72: aload 0
      // 73: getfield a/jf.height I
      // 76: invokevirtual a/jf.resize (II)V
      // 79: return
      // try (24 -> 34): 35 java/lang/IllegalArgumentException
      // try (30 -> 40): 41 java/lang/IllegalArgumentException
   }

   public void createBuffers(int param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/jf.a J
      // 003: ldc2_w 117820179800327
      // 006: lxor
      // 007: lstore 3
      // 008: lload 3
      // 009: dup2
      // 00a: ldc2_w 132448168996156
      // 00d: lxor
      // 00e: dup2
      // 00f: bipush 32
      // 011: lushr
      // 012: l2i
      // 013: istore 5
      // 015: dup2
      // 016: bipush 32
      // 018: lshl
      // 019: bipush 48
      // 01b: lushr
      // 01c: l2i
      // 01d: istore 6
      // 01f: dup2
      // 020: bipush 48
      // 022: lshl
      // 023: bipush 48
      // 025: lushr
      // 026: l2i
      // 027: istore 7
      // 029: pop2
      // 02a: pop2
      // 02b: ldc2_w 4692615960365435477
      // 02e: lload 3
      // 02f: invokedynamic G (JJ)Z bsm=a/jf.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 034: istore 8
      // 036: aload 0
      // 037: getfield a/jf.j Z
      // 03a: iload 8
      // 03c: ifne 06f
      // 03f: ifne 060
      // 042: goto 04f
      // 045: ldc2_w 4692606483377407898
      // 048: lload 3
      // 049: invokedynamic G (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jf.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04e: athrow
      // 04f: aload 0
      // 050: iload 1
      // 051: iload 2
      // 052: invokespecial com/mojang/blaze3d/pipeline/TextureTarget.createBuffers (II)V
      // 055: return
      // 056: ldc2_w 4692606483377407898
      // 059: lload 3
      // 05a: invokedynamic G (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jf.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05f: athrow
      // 060: invokestatic com/mojang/blaze3d/systems/RenderSystem.assertOnRenderThread ()V
      // 063: invokestatic com/mojang/blaze3d/systems/RenderSystem.getDevice ()Lcom/mojang/blaze3d/systems/GpuDevice;
      // 066: invokevirtual com/mojang/blaze3d/systems/GpuDevice.getDeviceInfo ()Lcom/mojang/blaze3d/systems/DeviceInfo;
      // 069: invokevirtual com/mojang/blaze3d/systems/DeviceInfo.limits ()Lcom/mojang/blaze3d/systems/DeviceLimits;
      // 06c: invokevirtual com/mojang/blaze3d/systems/DeviceLimits.maxTextureSize ()I
      // 06f: istore 9
      // 071: iload 1
      // 072: iload 8
      // 074: ifne 088
      // 077: ifle 0da
      // 07a: goto 087
      // 07d: ldc2_w 4692606483377407898
      // 080: lload 3
      // 081: invokedynamic G (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jf.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 086: athrow
      // 087: iload 1
      // 088: iload 8
      // 08a: ifne 0ad
      // 08d: iload 9
      // 08f: if_icmpgt 0da
      // 092: goto 09f
      // 095: ldc2_w 4692606483377407898
      // 098: lload 3
      // 099: invokedynamic G (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jf.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09e: athrow
      // 09f: iload 2
      // 0a0: goto 0ad
      // 0a3: ldc2_w 4692606483377407898
      // 0a6: lload 3
      // 0a7: invokedynamic G (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jf.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ac: athrow
      // 0ad: iload 8
      // 0af: ifne 0c3
      // 0b2: ifle 0da
      // 0b5: goto 0c2
      // 0b8: ldc2_w 4692606483377407898
      // 0bb: lload 3
      // 0bc: invokedynamic G (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jf.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c1: athrow
      // 0c2: iload 2
      // 0c3: iload 8
      // 0c5: ifne 114
      // 0c8: iload 9
      // 0ca: if_icmple 0f4
      // 0cd: goto 0da
      // 0d0: ldc2_w 4692606483377407898
      // 0d3: lload 3
      // 0d4: invokedynamic G (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jf.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d9: athrow
      // 0da: new java/lang/IllegalArgumentException
      // 0dd: dup
      // 0de: iload 1
      // 0df: iload 2
      // 0e0: iload 9
      // 0e2: pop
      // 0e3: pop
      // 0e4: pop
      // 0e5: aconst_null
      // 0e6: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 0e9: athrow
      // 0ea: ldc2_w 4692606483377407898
      // 0ed: lload 3
      // 0ee: invokedynamic G (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jf.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f3: athrow
      // 0f4: aload 0
      // 0f5: iload 8
      // 0f7: ifne 1d3
      // 0fa: iload 1
      // 0fb: putfield a/jf.width I
      // 0fe: aload 0
      // 0ff: iload 2
      // 100: putfield a/jf.height I
      // 103: aload 0
      // 104: getfield a/jf.useDepth Z
      // 107: goto 114
      // 10a: ldc2_w 4692606483377407898
      // 10d: lload 3
      // 10e: invokedynamic G (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jf.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 113: athrow
      // 114: ifeq 166
      // 117: aload 0
      // 118: invokestatic com/mojang/blaze3d/systems/RenderSystem.getDevice ()Lcom/mojang/blaze3d/systems/GpuDevice;
      // 11b: aload 0
      // 11c: getfield a/jf.label Ljava/lang/String;
      // 11f: sipush 396
      // 122: ldc2_w 8200542007245146436
      // 125: lload 3
      // 126: lxor
      // 127: invokedynamic p (IJ)Ljava/lang/String; bsm=a/jf.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12c: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 131: sipush 31075
      // 134: ldc2_w 6557254216923254106
      // 137: lload 3
      // 138: lxor
      // 139: invokedynamic a (IJ)I bsm=a/jf.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13e: getstatic com/mojang/blaze3d/GpuFormat.D32_FLOAT Lcom/mojang/blaze3d/GpuFormat;
      // 141: iload 1
      // 142: iload 2
      // 143: bipush 1
      // 144: bipush 1
      // 145: invokevirtual com/mojang/blaze3d/systems/GpuDevice.createTexture (Ljava/lang/String;ILcom/mojang/blaze3d/GpuFormat;IIII)Lcom/mojang/blaze3d/textures/GpuTexture;
      // 148: putfield a/jf.depthTexture Lcom/mojang/blaze3d/textures/GpuTexture;
      // 14b: aload 0
      // 14c: invokestatic com/mojang/blaze3d/systems/RenderSystem.getDevice ()Lcom/mojang/blaze3d/systems/GpuDevice;
      // 14f: aload 0
      // 150: getfield a/jf.depthTexture Lcom/mojang/blaze3d/textures/GpuTexture;
      // 153: invokevirtual com/mojang/blaze3d/systems/GpuDevice.createTextureView (Lcom/mojang/blaze3d/textures/GpuTexture;)Lcom/mojang/blaze3d/textures/GpuTextureView;
      // 156: putfield a/jf.depthTextureView Lcom/mojang/blaze3d/textures/GpuTextureView;
      // 159: goto 166
      // 15c: ldc2_w 4692606483377407898
      // 15f: lload 3
      // 160: invokedynamic G (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jf.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 165: athrow
      // 166: aload 0
      // 167: invokestatic com/mojang/blaze3d/systems/RenderSystem.getDevice ()Lcom/mojang/blaze3d/systems/GpuDevice;
      // 16a: aload 0
      // 16b: getfield a/jf.label Ljava/lang/String;
      // 16e: sipush 12788
      // 171: ldc2_w 4841599860357773629
      // 174: lload 3
      // 175: lxor
      // 176: invokedynamic p (IJ)Ljava/lang/String; bsm=a/jf.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17b: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 180: sipush 31075
      // 183: ldc2_w 6557254216923254106
      // 186: lload 3
      // 187: lxor
      // 188: invokedynamic a (IJ)I bsm=a/jf.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18d: aload 0
      // 18e: getfield a/jf.R Lcom/mojang/blaze3d/GpuFormat;
      // 191: iload 1
      // 192: iload 2
      // 193: bipush 1
      // 194: iload 1
      // 195: iload 5
      // 197: iload 6
      // 199: i2c
      // 19a: iload 2
      // 19b: iload 7
      // 19d: bipush 5
      // 19e: anewarray 215
      // 1a1: dup_x1
      // 1a2: swap
      // 1a3: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1a6: bipush 4
      // 1a7: swap
      // 1a8: aastore
      // 1a9: dup_x1
      // 1aa: swap
      // 1ab: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1ae: bipush 3
      // 1af: swap
      // 1b0: aastore
      // 1b1: dup_x1
      // 1b2: swap
      // 1b3: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1b6: bipush 2
      // 1b7: swap
      // 1b8: aastore
      // 1b9: dup_x1
      // 1ba: swap
      // 1bb: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1be: bipush 1
      // 1bf: swap
      // 1c0: aastore
      // 1c1: dup_x1
      // 1c2: swap
      // 1c3: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1c6: bipush 0
      // 1c7: swap
      // 1c8: aastore
      // 1c9: invokestatic a/jf.B ([Ljava/lang/Object;)I
      // 1cc: invokevirtual com/mojang/blaze3d/systems/GpuDevice.createTexture (Ljava/lang/String;ILcom/mojang/blaze3d/GpuFormat;IIII)Lcom/mojang/blaze3d/textures/GpuTexture;
      // 1cf: putfield a/jf.colorTexture Lcom/mojang/blaze3d/textures/GpuTexture;
      // 1d2: aload 0
      // 1d3: invokestatic com/mojang/blaze3d/systems/RenderSystem.getDevice ()Lcom/mojang/blaze3d/systems/GpuDevice;
      // 1d6: aload 0
      // 1d7: getfield a/jf.colorTexture Lcom/mojang/blaze3d/textures/GpuTexture;
      // 1da: invokevirtual com/mojang/blaze3d/systems/GpuDevice.createTextureView (Lcom/mojang/blaze3d/textures/GpuTexture;)Lcom/mojang/blaze3d/textures/GpuTextureView;
      // 1dd: putfield a/jf.colorTextureView Lcom/mojang/blaze3d/textures/GpuTextureView;
      // 1e0: return
      // try (33 -> 38): 39 java/lang/IllegalArgumentException
      // try (37 -> 48): 48 java/lang/IllegalArgumentException
      // try (58 -> 62): 63 java/lang/IllegalArgumentException
      // try (68 -> 72): 73 java/lang/IllegalArgumentException
      // try (70 -> 78): 79 java/lang/IllegalArgumentException
      // try (83 -> 86): 87 java/lang/IllegalArgumentException
      // try (92 -> 96): 97 java/lang/IllegalArgumentException
      // try (94 -> 112): 112 java/lang/IllegalArgumentException
      // try (116 -> 126): 127 java/lang/IllegalArgumentException
      // try (131 -> 160): 161 java/lang/IllegalArgumentException
   }

   public void A() {
      this.D(V3.p.gameRenderer.mainRenderTarget());
   }

   public void D(RenderTarget var1) {
      this.Z(var1.width, var1.height);
   }

   public void Z(int param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/jf.a J
      // 03: ldc2_w 108667222271480
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w 423493015239216810
      // 0b: lload 3
      // 0c: invokedynamic G (JJ)Z bsm=a/jf.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 5
      // 13: aload 0
      // 14: iload 5
      // 16: ifne 79
      // 19: getfield a/jf.width I
      // 1c: iload 1
      // 1d: if_icmpne 54
      // 20: goto 2d
      // 23: ldc2_w 423467312150971237
      // 26: lload 3
      // 27: invokedynamic G (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jf.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c: athrow
      // 2d: aload 0
      // 2e: iload 5
      // 30: ifne 79
      // 33: goto 40
      // 36: ldc2_w 423467312150971237
      // 39: lload 3
      // 3a: invokedynamic G (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jf.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f: athrow
      // 40: getfield a/jf.height I
      // 43: iload 2
      // 44: if_icmpeq 7c
      // 47: goto 54
      // 4a: ldc2_w 423467312150971237
      // 4d: lload 3
      // 4e: invokedynamic G (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jf.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 53: athrow
      // 54: aload 0
      // 55: sipush 13337
      // 58: ldc2_w 3344307421038216409
      // 5b: lload 3
      // 5c: lxor
      // 5d: invokedynamic a (IJ)I bsm=a/jf.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 62: putfield a/jf.t Z
      // 65: aload 0
      // 66: iload 1
      // 67: iload 2
      // 68: invokevirtual a/jf.resize (II)V
      // 6b: aload 0
      // 6c: goto 79
      // 6f: ldc2_w 423467312150971237
      // 72: lload 3
      // 73: invokedynamic G (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jf.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 78: athrow
      // 79: invokevirtual a/jf.r ()V
      // 7c: return
      // try (8 -> 14): 15 java/lang/IllegalArgumentException
      // try (11 -> 22): 23 java/lang/IllegalArgumentException
      // try (19 -> 30): 31 java/lang/IllegalArgumentException
      // try (27 -> 47): 48 java/lang/IllegalArgumentException
   }

   @Override
   public void r() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/jf.a J
      // 03: ldc2_w 2260768436160
      // 06: lxor
      // 07: lstore 1
      // 08: lload 1
      // 09: dup2
      // 0a: ldc2_w 89131050654952
      // 0d: lxor
      // 0e: lstore 3
      // 0f: pop2
      // 10: ldc2_w 1141922523887387794
      // 13: lload 1
      // 14: invokedynamic G (JJ)Z bsm=a/jf.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19: istore 5
      // 1b: aload 0
      // 1c: iload 5
      // 1e: ifne 40
      // 21: getfield a/jf.colorTexture Lcom/mojang/blaze3d/textures/GpuTexture;
      // 24: ifnonnull 3f
      // 27: goto 34
      // 2a: ldc2_w 1141686272643664221
      // 2d: lload 1
      // 2e: invokedynamic G (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jf.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33: athrow
      // 34: return
      // 35: ldc2_w 1141686272643664221
      // 38: lload 1
      // 39: invokedynamic G (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jf.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e: athrow
      // 3f: aload 0
      // 40: iload 5
      // 42: ifne 76
      // 45: getfield a/jf.useDepth Z
      // 48: ifeq 75
      // 4b: goto 58
      // 4e: ldc2_w 1141686272643664221
      // 51: lload 1
      // 52: invokedynamic G (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jf.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57: athrow
      // 58: aload 0
      // 59: lload 3
      // 5a: bipush 1
      // 5b: anewarray 215
      // 5e: dup_x2
      // 5f: dup_x2
      // 60: pop
      // 61: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 64: bipush 0
      // 65: swap
      // 66: aastore
      // 67: invokevirtual a/jf.C ([Ljava/lang/Object;)V
      // 6a: return
      // 6b: ldc2_w 1141686272643664221
      // 6e: lload 1
      // 6f: invokedynamic G (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jf.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 74: athrow
      // 75: aload 0
      // 76: sipush 15421
      // 79: ldc2_w 8730671087572977348
      // 7c: lload 1
      // 7d: lxor
      // 7e: invokedynamic a (IJ)I bsm=a/jf.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 83: putfield a/jf.t Z
      // 86: getstatic a/jf.o Ljava/util/Set;
      // 89: aload 0
      // 8a: invokeinterface java/util/Set.add (Ljava/lang/Object;)Z 2
      // 8f: pop
      // 90: return
      // try (14 -> 19): 20 java/lang/IllegalArgumentException
      // try (17 -> 25): 25 java/lang/IllegalArgumentException
      // try (30 -> 34): 35 java/lang/IllegalArgumentException
      // try (32 -> 52): 52 java/lang/IllegalArgumentException
   }

   public static void Q(GpuTextureView param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/jf.a J
      // 03: ldc2_w 12828510817303
      // 06: lxor
      // 07: lstore 1
      // 08: lload 1
      // 09: dup2
      // 0a: ldc2_w 19946966825437
      // 0d: lxor
      // 0e: lstore 3
      // 0f: pop2
      // 10: ldc2_w 3174965218186025546
      // 13: lload 1
      // 14: invokedynamic G (JJ)Z bsm=a/jf.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19: istore 5
      // 1b: getstatic a/jf.o Ljava/util/Set;
      // 1e: iload 5
      // 20: ifeq 46
      // 23: invokeinterface java/util/Set.isEmpty ()Z 1
      // 28: ifeq 43
      // 2b: goto 38
      // 2e: ldc2_w 3174787293647317642
      // 31: lload 1
      // 32: invokedynamic G (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jf.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: athrow
      // 38: return
      // 39: ldc2_w 3174787293647317642
      // 3c: lload 1
      // 3d: invokedynamic G (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jf.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42: athrow
      // 43: getstatic a/jf.o Ljava/util/Set;
      // 46: invokestatic java/util/List.copyOf (Ljava/util/Collection;)Ljava/util/List;
      // 49: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 4e: astore 6
      // 50: aload 6
      // 52: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 57: ifeq a6
      // 5a: aload 6
      // 5c: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 61: checkcast a/jf
      // 64: astore 7
      // 66: aload 7
      // 68: iload 5
      // 6a: ifeq 90
      // 6d: invokevirtual a/jf.M ()Lcom/mojang/blaze3d/textures/GpuTextureView;
      // 70: aload 0
      // 71: if_acmpeq a1
      // 74: goto 81
      // 77: ldc2_w 3174787293647317642
      // 7a: lload 1
      // 7b: invokedynamic G (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jf.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 80: athrow
      // 81: aload 7
      // 83: goto 90
      // 86: ldc2_w 3174787293647317642
      // 89: lload 1
      // 8a: invokedynamic G (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jf.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8f: athrow
      // 90: lload 3
      // 91: bipush 1
      // 92: anewarray 215
      // 95: dup_x2
      // 96: dup_x2
      // 97: pop
      // 98: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 9b: bipush 0
      // 9c: swap
      // 9d: aastore
      // 9e: invokevirtual a/jf.p ([Ljava/lang/Object;)V
      // a1: iload 5
      // a3: ifne 50
      // a6: return
      // try (14 -> 19): 20 java/lang/IllegalArgumentException
      // try (17 -> 25): 25 java/lang/IllegalArgumentException
      // try (40 -> 46): 47 java/lang/IllegalArgumentException
      // try (43 -> 52): 53 java/lang/IllegalArgumentException
   }

   public GpuTextureView M() {
      return super.getColorTextureView();
   }

   public boolean m() {
      long var1 = a ^ 121446505212124L;
      boolean var3 = this.t;
      this.t = (boolean)b<"a">(13337, 3344293533926050301L ^ var1);
      o.remove(this);
      return var3;
   }

   public GpuTextureView getColorTextureView() {
      long var1 = a ^ 72865658126381L;
      long var3 = var1 ^ 100930768926183L;
      this.p(new Object[]{var3});
      return super.getColorTextureView();
   }

   public GpuTexture getColorTexture() {
      long var1 = a ^ 66633570386661L;
      long var3 = var1 ^ 40771239589679L;
      this.p(new Object[]{var3});
      return super.getColorTexture();
   }

   public @Nullable GpuTextureView q(int param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/jf.a J
      // 003: ldc2_w 45793620751828
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w 118962685981808
      // 00d: lxor
      // 00e: lstore 4
      // 010: pop2
      // 011: ldc2_w -3040884091775278199
      // 014: lload 2
      // 015: invokedynamic G (JJ)Z bsm=a/jf.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01a: aload 0
      // 01b: invokevirtual a/jf.getColorTexture ()Lcom/mojang/blaze3d/textures/GpuTexture;
      // 01e: astore 7
      // 020: istore 6
      // 022: aload 7
      // 024: ifnull 053
      // 027: iload 1
      // 028: iload 6
      // 02a: ifeq 04b
      // 02d: goto 03a
      // 030: ldc2_w -3040987246767484087
      // 033: lload 2
      // 034: invokedynamic G (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jf.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 039: athrow
      // 03a: iflt 053
      // 03d: goto 04a
      // 040: ldc2_w -3040987246767484087
      // 043: lload 2
      // 044: invokedynamic G (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jf.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 049: athrow
      // 04a: iload 1
      // 04b: aload 7
      // 04d: invokevirtual com/mojang/blaze3d/textures/GpuTexture.getMipLevels ()I
      // 050: if_icmplt 05f
      // 053: aconst_null
      // 054: areturn
      // 055: ldc2_w -3040987246767484087
      // 058: lload 2
      // 059: invokedynamic G (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jf.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05e: athrow
      // 05f: aload 0
      // 060: iload 6
      // 062: ifeq 0c5
      // 065: getfield a/jf.d [Lcom/mojang/blaze3d/textures/GpuTextureView;
      // 068: ifnull 0a4
      // 06b: goto 078
      // 06e: ldc2_w -3040987246767484087
      // 071: lload 2
      // 072: invokedynamic G (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jf.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 077: athrow
      // 078: aload 0
      // 079: iload 6
      // 07b: ifeq 0d1
      // 07e: goto 08b
      // 081: ldc2_w -3040987246767484087
      // 084: lload 2
      // 085: invokedynamic G (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jf.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08a: athrow
      // 08b: getfield a/jf.d [Lcom/mojang/blaze3d/textures/GpuTextureView;
      // 08e: arraylength
      // 08f: aload 7
      // 091: invokevirtual com/mojang/blaze3d/textures/GpuTexture.getMipLevels ()I
      // 094: if_icmpeq 0d0
      // 097: goto 0a4
      // 09a: ldc2_w -3040987246767484087
      // 09d: lload 2
      // 09e: invokedynamic G (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jf.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a3: athrow
      // 0a4: aload 0
      // 0a5: lload 4
      // 0a7: bipush 1
      // 0a8: anewarray 215
      // 0ab: dup_x2
      // 0ac: dup_x2
      // 0ad: pop
      // 0ae: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0b1: bipush 0
      // 0b2: swap
      // 0b3: aastore
      // 0b4: invokevirtual a/jf.y ([Ljava/lang/Object;)V
      // 0b7: aload 0
      // 0b8: goto 0c5
      // 0bb: ldc2_w -3040987246767484087
      // 0be: lload 2
      // 0bf: invokedynamic G (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jf.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c4: athrow
      // 0c5: aload 7
      // 0c7: invokevirtual com/mojang/blaze3d/textures/GpuTexture.getMipLevels ()I
      // 0ca: anewarray 333
      // 0cd: putfield a/jf.d [Lcom/mojang/blaze3d/textures/GpuTextureView;
      // 0d0: aload 0
      // 0d1: iload 6
      // 0d3: ifeq 109
      // 0d6: getfield a/jf.d [Lcom/mojang/blaze3d/textures/GpuTextureView;
      // 0d9: iload 1
      // 0da: aaload
      // 0db: ifnonnull 108
      // 0de: goto 0eb
      // 0e1: ldc2_w -3040987246767484087
      // 0e4: lload 2
      // 0e5: invokedynamic G (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jf.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ea: athrow
      // 0eb: aload 0
      // 0ec: getfield a/jf.d [Lcom/mojang/blaze3d/textures/GpuTextureView;
      // 0ef: iload 1
      // 0f0: invokestatic com/mojang/blaze3d/systems/RenderSystem.getDevice ()Lcom/mojang/blaze3d/systems/GpuDevice;
      // 0f3: aload 7
      // 0f5: iload 1
      // 0f6: bipush 1
      // 0f7: invokevirtual com/mojang/blaze3d/systems/GpuDevice.createTextureView (Lcom/mojang/blaze3d/textures/GpuTexture;II)Lcom/mojang/blaze3d/textures/GpuTextureView;
      // 0fa: aastore
      // 0fb: goto 108
      // 0fe: ldc2_w -3040987246767484087
      // 101: lload 2
      // 102: invokedynamic G (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jf.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 107: athrow
      // 108: aload 0
      // 109: getfield a/jf.d [Lcom/mojang/blaze3d/textures/GpuTextureView;
      // 10c: iload 1
      // 10d: aaload
      // 10e: areturn
      // try (17 -> 22): 23 java/lang/IllegalArgumentException
      // try (19 -> 28): 29 java/lang/IllegalArgumentException
      // try (34 -> 39): 39 java/lang/IllegalArgumentException
      // try (43 -> 48): 49 java/lang/IllegalArgumentException
      // try (46 -> 56): 57 java/lang/IllegalArgumentException
      // try (53 -> 66): 67 java/lang/IllegalArgumentException
      // try (61 -> 84): 85 java/lang/IllegalArgumentException
      // try (94 -> 100): 101 java/lang/IllegalArgumentException
      // try (96 -> 114): 115 java/lang/IllegalArgumentException
   }

   public void destroyBuffers() {
      long var1 = a ^ 112786122292676L;
      long var3 = var1 ^ 38483177372768L;
      this.y(new Object[]{var3});
      super.destroyBuffers();
   }

   @Override
   public int T() {
      return this.width;
   }

   @Override
   public int n() {
      return this.height;
   }

   @Override
   public @Nullable FR T() {
      return La.a(this.getColorTextureView());
   }

   @Override
   public @Nullable FR U() {
      return La.a(this.getDepthTextureView());
   }

   @Override
   public boolean U() {
      try {
         if (this.M() != null) {
            return true;
         }
      } catch (IllegalArgumentException var1) {
         throw a(var1);
      }

      return false;
   }

   @Override
   public int E() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/jf.a J
      // 03: ldc2_w 82947451210391
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -1544735972493943606
      // 0b: lload 1
      // 0c: invokedynamic G (JJ)Z bsm=a/jf.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 0
      // 12: invokevirtual a/jf.getColorTexture ()Lcom/mojang/blaze3d/textures/GpuTexture;
      // 15: astore 4
      // 17: istore 3
      // 18: aload 4
      // 1a: iload 3
      // 1b: ifeq 3e
      // 1e: ifnonnull 3c
      // 21: goto 2e
      // 24: ldc2_w -1544914015513449462
      // 27: lload 1
      // 28: invokedynamic G (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jf.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d: athrow
      // 2e: bipush 0
      // 2f: goto 44
      // 32: ldc2_w -1544914015513449462
      // 35: lload 1
      // 36: invokedynamic G (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jf.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b: athrow
      // 3c: aload 4
      // 3e: invokevirtual com/mojang/blaze3d/textures/GpuTexture.getFormat ()Lcom/mojang/blaze3d/GpuFormat;
      // 41: invokevirtual com/mojang/blaze3d/GpuFormat.blockSize ()I
      // 44: ireturn
      // try (11 -> 15): 16 java/lang/IllegalArgumentException
      // try (14 -> 22): 22 java/lang/IllegalArgumentException
   }

   @Override
   public void l(int var1, int var2) {
      this.Z(var1, var2);
   }

   @Override
   public void f(rq var1) {
      this.Z(var1.T(), var1.n());
   }

   @Override
   public void X(rq var1) {
      this.copyDepthFrom(La.g(var1));
   }

   @Override
   public int U() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/jf.a J
      // 03: ldc2_w 6586520496943
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 5419994585777618290
      // 0b: lload 1
      // 0c: invokedynamic G (JJ)Z bsm=a/jf.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 0
      // 12: invokevirtual a/jf.getColorTexture ()Lcom/mojang/blaze3d/textures/GpuTexture;
      // 15: astore 4
      // 17: istore 3
      // 18: aload 4
      // 1a: iload 3
      // 1b: ifeq 3e
      // 1e: ifnonnull 3c
      // 21: goto 2e
      // 24: ldc2_w 5419820941807439282
      // 27: lload 1
      // 28: invokedynamic G (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jf.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d: athrow
      // 2e: bipush 0
      // 2f: goto 41
      // 32: ldc2_w 5419820941807439282
      // 35: lload 1
      // 36: invokedynamic G (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jf.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b: athrow
      // 3c: aload 4
      // 3e: invokevirtual com/mojang/blaze3d/textures/GpuTexture.getMipLevels ()I
      // 41: ireturn
      // try (11 -> 15): 16 java/lang/IllegalArgumentException
      // try (14 -> 22): 22 java/lang/IllegalArgumentException
   }

   @Override
   public @Nullable FR o(int var1) {
      return La.a(this.q(var1));
   }

   @Override
   public void Q() {
      this.destroyBuffers();
   }

   private void y(Object[] param1) {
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
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 2
      // 0b: pop
      // 0c: getstatic a/jf.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: ldc2_w -4492911893065004305
      // 15: lload 2
      // 16: invokedynamic G (JJ)Z bsm=a/jf.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: istore 4
      // 1d: aload 0
      // 1e: iload 4
      // 20: ifne 42
      // 23: getfield a/jf.d [Lcom/mojang/blaze3d/textures/GpuTextureView;
      // 26: ifnonnull 41
      // 29: goto 36
      // 2c: ldc2_w -4493183328698677472
      // 2f: lload 2
      // 30: invokedynamic G (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jf.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: athrow
      // 36: return
      // 37: ldc2_w -4493183328698677472
      // 3a: lload 2
      // 3b: invokedynamic G (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jf.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40: athrow
      // 41: aload 0
      // 42: getfield a/jf.d [Lcom/mojang/blaze3d/textures/GpuTextureView;
      // 45: astore 5
      // 47: aload 5
      // 49: arraylength
      // 4a: istore 6
      // 4c: bipush 0
      // 4d: istore 7
      // 4f: iload 7
      // 51: iload 6
      // 53: if_icmpge ae
      // 56: aload 5
      // 58: iload 7
      // 5a: aaload
      // 5b: astore 8
      // 5d: iload 4
      // 5f: lload 2
      // 60: lconst_0
      // 61: lcmp
      // 62: iflt 6a
      // 65: ifne b9
      // 68: iload 4
      // 6a: lload 2
      // 6b: ldc2_w 1852482165585076656
      // 6e: lcmp
      // 6f: ifgt ab
      // 72: ifne a9
      // 75: goto 82
      // 78: ldc2_w -4493183328698677472
      // 7b: lload 2
      // 7c: invokedynamic G (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jf.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 81: athrow
      // 82: aload 8
      // 84: ifnull a6
      // 87: goto 94
      // 8a: ldc2_w -4493183328698677472
      // 8d: lload 2
      // 8e: invokedynamic G (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jf.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 93: athrow
      // 94: aload 8
      // 96: invokevirtual com/mojang/blaze3d/textures/GpuTextureView.close ()V
      // 99: goto a6
      // 9c: ldc2_w -4493183328698677472
      // 9f: lload 2
      // a0: invokedynamic G (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jf.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a5: athrow
      // a6: iinc 7 1
      // a9: iload 4
      // ab: ifeq 4f
      // ae: lconst_0
      // af: lload 2
      // b0: lcmp
      // b1: ifge b9
      // b4: aload 0
      // b5: aconst_null
      // b6: putfield a/jf.d [Lcom/mojang/blaze3d/textures/GpuTextureView;
      // b9: return
      // try (16 -> 21): 22 java/lang/IllegalArgumentException
      // try (19 -> 27): 27 java/lang/IllegalArgumentException
      // try (46 -> 58): 59 java/lang/IllegalArgumentException
      // try (52 -> 65): 66 java/lang/IllegalArgumentException
      // try (63 -> 72): 73 java/lang/IllegalArgumentException
   }

   private void p(Object[] param1) {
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
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 2
      // 0b: pop
      // 0c: getstatic a/jf.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: lload 2
      // 13: dup2
      // 14: ldc2_w 27517295748859
      // 17: lxor
      // 18: lstore 4
      // 1a: pop2
      // 1b: ldc2_w -5346999354925449599
      // 1e: lload 2
      // 1f: invokedynamic G (JJ)Z bsm=a/jf.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24: istore 6
      // 26: aload 0
      // 27: iload 6
      // 29: ifne 4d
      // 2c: invokevirtual a/jf.m ()Z
      // 2f: ifeq 5f
      // 32: goto 3f
      // 35: ldc2_w -5347077280522685618
      // 38: lload 2
      // 39: invokedynamic G (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jf.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e: athrow
      // 3f: aload 0
      // 40: goto 4d
      // 43: ldc2_w -5347077280522685618
      // 46: lload 2
      // 47: invokedynamic G (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jf.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c: athrow
      // 4d: lload 4
      // 4f: bipush 1
      // 50: anewarray 215
      // 53: dup_x2
      // 54: dup_x2
      // 55: pop
      // 56: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 59: bipush 0
      // 5a: swap
      // 5b: aastore
      // 5c: invokevirtual a/jf.C ([Ljava/lang/Object;)V
      // 5f: return
      // try (22 -> 27): 28 java/lang/IllegalArgumentException
      // try (25 -> 33): 34 java/lang/IllegalArgumentException
   }

   private void C(Object[] param1) {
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
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 2
      // 0b: pop
      // 0c: getstatic a/jf.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: ldc2_w 8298426546431408227
      // 15: lload 2
      // 16: invokedynamic G (JJ)Z bsm=a/jf.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: istore 4
      // 1d: aload 0
      // 1e: iload 4
      // 20: ifne 42
      // 23: getfield a/jf.colorTexture Lcom/mojang/blaze3d/textures/GpuTexture;
      // 26: ifnonnull 41
      // 29: goto 36
      // 2c: ldc2_w 8298189195658786220
      // 2f: lload 2
      // 30: invokedynamic G (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jf.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: athrow
      // 36: return
      // 37: ldc2_w 8298189195658786220
      // 3a: lload 2
      // 3b: invokedynamic G (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jf.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40: athrow
      // 41: aload 0
      // 42: invokestatic a/fk.J (La/rq;)V
      // 45: invokestatic com/mojang/blaze3d/systems/RenderSystem.getDevice ()Lcom/mojang/blaze3d/systems/GpuDevice;
      // 48: invokevirtual com/mojang/blaze3d/systems/GpuDevice.createCommandEncoder ()Lcom/mojang/blaze3d/systems/CommandEncoder;
      // 4b: astore 5
      // 4d: aload 0
      // 4e: lload 2
      // 4f: lconst_0
      // 50: lcmp
      // 51: ifle 7a
      // 54: iload 4
      // 56: ifne 7a
      // 59: getfield a/jf.useDepth Z
      // 5c: ifeq a3
      // 5f: goto 6c
      // 62: ldc2_w 8298189195658786220
      // 65: lload 2
      // 66: invokedynamic G (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jf.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6b: athrow
      // 6c: aload 0
      // 6d: goto 7a
      // 70: ldc2_w 8298189195658786220
      // 73: lload 2
      // 74: invokedynamic G (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jf.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 79: athrow
      // 7a: getfield a/jf.depthTexture Lcom/mojang/blaze3d/textures/GpuTexture;
      // 7d: ifnull a3
      // 80: aload 5
      // 82: aload 0
      // 83: getfield a/jf.colorTexture Lcom/mojang/blaze3d/textures/GpuTexture;
      // 86: getstatic net/minecraft/client/gui/render/GuiRenderer.CLEAR_COLOR Lorg/joml/Vector4fc;
      // 89: aload 0
      // 8a: getfield a/jf.depthTexture Lcom/mojang/blaze3d/textures/GpuTexture;
      // 8d: dconst_0
      // 8e: invokevirtual com/mojang/blaze3d/systems/CommandEncoder.clearColorAndDepthTextures (Lcom/mojang/blaze3d/textures/GpuTexture;Lorg/joml/Vector4fc;Lcom/mojang/blaze3d/textures/GpuTexture;D)V
      // 91: iload 4
      // 93: ifeq bc
      // 96: goto a3
      // 99: ldc2_w 8298189195658786220
      // 9c: lload 2
      // 9d: invokedynamic G (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jf.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a2: athrow
      // a3: aload 5
      // a5: aload 0
      // a6: getfield a/jf.colorTexture Lcom/mojang/blaze3d/textures/GpuTexture;
      // a9: getstatic net/minecraft/client/gui/render/GuiRenderer.CLEAR_COLOR Lorg/joml/Vector4fc;
      // ac: invokevirtual com/mojang/blaze3d/systems/CommandEncoder.clearColorTexture (Lcom/mojang/blaze3d/textures/GpuTexture;Lorg/joml/Vector4fc;)V
      // af: goto bc
      // b2: ldc2_w 8298189195658786220
      // b5: lload 2
      // b6: invokedynamic G (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jf.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bb: athrow
      // bc: return
      // try (16 -> 21): 22 java/lang/IllegalArgumentException
      // try (19 -> 27): 27 java/lang/IllegalArgumentException
      // try (36 -> 45): 46 java/lang/IllegalArgumentException
      // try (43 -> 51): 52 java/lang/IllegalArgumentException
      // try (56 -> 68): 69 java/lang/IllegalArgumentException
      // try (58 -> 78): 79 java/lang/IllegalArgumentException
   }

   private static int B(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 0
      // 01: dup
      // 02: bipush 2
      // 03: aaload
      // 04: checkcast java/lang/Integer
      // 07: invokevirtual java/lang/Integer.intValue ()I
      // 0a: istore 2
      // 0b: dup
      // 0c: bipush 4
      // 0d: aaload
      // 0e: checkcast java/lang/Integer
      // 11: invokevirtual java/lang/Integer.intValue ()I
      // 14: istore 4
      // 16: dup
      // 17: bipush 1
      // 18: aaload
      // 19: checkcast java/lang/Integer
      // 1c: invokevirtual java/lang/Integer.intValue ()I
      // 1f: istore 5
      // 21: pop
      // 22: iload 5
      // 24: i2l
      // 25: bipush 32
      // 27: lshl
      // 28: iload 2
      // 29: i2l
      // 2a: bipush 48
      // 2c: lshl
      // 2d: bipush 32
      // 2f: lushr
      // 30: lor
      // 31: iload 4
      // 33: i2l
      // 34: bipush 48
      // 36: lshl
      // 37: bipush 48
      // 39: lushr
      // 3a: lor
      // 3b: getstatic a/jf.a J
      // 3e: lxor
      // 3f: lstore 6
      // 41: ldc2_w -8342085524093633921
      // 44: lload 6
      // 46: invokedynamic G (JJ)Z bsm=a/jf.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b: bipush 1
      // 4c: istore 9
      // 4e: istore 8
      // 50: aload 0
      // 51: bipush 0
      // 52: aaload
      // 53: checkcast java/lang/Integer
      // 56: invokevirtual java/lang/Integer.intValue ()I
      // 59: aload 0
      // 5a: bipush 3
      // 5b: aaload
      // 5c: checkcast java/lang/Integer
      // 5f: invokevirtual java/lang/Integer.intValue ()I
      // 62: invokestatic java/lang/Math.min (II)I
      // 65: istore 10
      // 67: iload 10
      // 69: bipush 1
      // 6a: if_icmple b9
      // 6d: iload 9
      // 6f: iload 8
      // 71: iload 4
      // 73: ifle 7b
      // 76: ifeq bf
      // 79: iload 8
      // 7b: ifeq bf
      // 7e: goto 8c
      // 81: ldc2_w -8342259322720417089
      // 84: lload 6
      // 86: invokedynamic G (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jf.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8b: athrow
      // 8c: sipush 28585
      // 8f: ldc2_w 4724882974985377456
      // 92: lload 6
      // 94: lxor
      // 95: invokedynamic a (IJ)I bsm=a/jf.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9a: if_icmpge b9
      // 9d: goto ab
      // a0: ldc2_w -8342259322720417089
      // a3: lload 6
      // a5: invokedynamic G (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jf.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // aa: athrow
      // ab: iload 10
      // ad: bipush 1
      // ae: ishr
      // af: istore 10
      // b1: iload 8
      // b3: iinc 9 1
      // b6: ifne 67
      // b9: iload 2
      // ba: iflt 9d
      // bd: iload 9
      // bf: ireturn
      // try (62 -> 69): 70 java/lang/IllegalArgumentException
      // try (67 -> 80): 81 java/lang/IllegalArgumentException
   }

   static {
      a();
      long var11 = a ^ 42368463734117L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[2];
      int var18 = 0;
      String var17 = "©¸Êól\u0090\u0085\u0010nK@©Ïê\u008a\u008fd^\u001d\u001aK%wÄ9\u0013p¶\u009e<\u0084]\u0018#lçà\u001cèÖïÿ;+¾\u009eIü@DT{zÓôäÿ";
      int var19 = "©¸Êól\u0090\u0085\u0010nK@©Ïê\u008a\u008fd^\u001d\u001aK%wÄ9\u0013p¶\u009e<\u0084]\u0018#lçà\u001cèÖïÿ;+¾\u009eIü@DT{zÓôäÿ".length();
      char var16 = ' ';
      int var15 = -1;

      while (true) {
         byte[] var21 = var13.doFinal(var17.substring(++var15, var15 + var16).getBytes("ISO-8859-1"));
         String var30 = a(var21).intern();
         int var10001 = -1;
         var20[var18++] = var30;
         if ((var15 += var16) >= var19) {
            b = var20;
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
            long[] var6 = new long[6];
            int var3 = 0;
            String var4 = "\u008f\u0096vÍ\u0091e\u0013²ì\u008bg¼¬xÔ*päKç\"²\t\u001e\u0099r\u008f¹Pô\u0018Ð";
            int var5 = "\u008f\u0096vÍ\u0091e\u0013²ì\u008bg¼¬xÔ*päKç\"²\t\u001e\u0099r\u008f¹Pô\u0018Ð".length();
            byte var2 = 0;

            label32:
            while (true) {
               var10001 = var2;
               var2 += 8;
               byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
               long[] var25 = var6;
               var10001 = var3++;
               long var33 = (var7[0] & 255L) << 56
                  | (var7[1] & 255L) << 48
                  | (var7[2] & 255L) << 40
                  | (var7[3] & 255L) << 32
                  | (var7[4] & 255L) << 24
                  | (var7[5] & 255L) << 16
                  | (var7[6] & 255L) << 8
                  | var7[7] & 255L;
               byte var36 = -1;

               while (true) {
                  long var8 = var33;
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
                  long var38 = (var10[0] & 255L) << 56
                     | (var10[1] & 255L) << 48
                     | (var10[2] & 255L) << 40
                     | (var10[3] & 255L) << 32
                     | (var10[4] & 255L) << 24
                     | (var10[5] & 255L) << 16
                     | (var10[6] & 255L) << 8
                     | var10[7] & 255L;
                  switch (var36) {
                     case 0:
                        var25[var10001] = var38;
                        if (var2 >= var5) {
                           f = var6;
                           g = new ConcurrentHashMap();
                           s = b<"a">(20712, var11 ^ 116421362392088759L);
                           o = Collections.newSetFromMap(new IdentityHashMap<>());
                           return;
                        }
                        break;
                     default:
                        var25[var10001] = var38;
                        if (var2 < var5) {
                           continue label32;
                        }

                        var4 = "U±Ü¤tS\u0004\u0000¬½î%±æÆ`";
                        var5 = "U±Ü¤tS\u0004\u0000¬½î%±æÆ`".length();
                        var2 = 0;
                  }

                  byte var29 = var2;
                  var2 += 8;
                  var7 = var4.substring(var29, var2).getBytes("ISO-8859-1");
                  var25 = var6;
                  var10001 = var3++;
                  var33 = (var7[0] & 255L) << 56
                     | (var7[1] & 255L) << 48
                     | (var7[2] & 255L) << 40
                     | (var7[3] & 255L) << 32
                     | (var7[4] & 255L) << 24
                     | (var7[5] & 255L) << 16
                     | (var7[6] & 255L) << 8
                     | var7[7] & 255L;
                  var36 = 0;
               }
            }
         }

         var16 = var17.charAt(var15);
      }
   }

   private static IllegalArgumentException a(IllegalArgumentException var0) {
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

   private static String a(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 18902;
      UUID var10 = new UUID(var5, var1);
      Object var10000 = c.get(var10);
      if (var10000 != null) {
         return (String)var10000;
      }

      Object[] var4;
      try {
         Long var3 = Thread.currentThread().threadId();
         var4 = (Object[])e.get(var3);
         if (var4 == null) {
            var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            e.put(var3, var4);
         }
      } catch (Exception var11) {
         throw new RuntimeException("a/jf", var11);
      }

      byte[] var6 = new byte[8];
      var6[0] = (byte)(var1 >>> 56);

      for (int var7 = 1; var7 < 8; var7++) {
         var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
      }

      DESKeySpec var12 = new DESKeySpec(var6);
      SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var12);
      ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
      byte[] var9 = b[var5].getBytes("ISO-8859-1");
      String var13 = a(((Cipher)var4[0]).doFinal(var9));
      var10000 = c.putIfAbsent(var10, var13);
      if (var10000 == null) {
         var10000 = var13;
      }

      return (String)var10000;
   }

   private static String a(int var0, long var1, String var3, int var4, long var5) {
      if (var0 == var4 && var1 == var5) {
         return var3;
      } else {
         throw new IllegalArgumentException();
      }
   }

   private static Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = a(var4, var5);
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
         throw new RuntimeException("a/jf" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 13603;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = g.get(var14);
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
         throw new RuntimeException("a/jf", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = g.putIfAbsent(var14, var17);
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

   private static int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = b(var4, var5);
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
         throw new RuntimeException("a/jf" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (k[var4] != null) {
         return var4;
      }

      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 37;
         case 1 -> 16;
         case 2 -> 31;
         case 3 -> 43;
         case 4 -> 60;
         case 5 -> 12;
         case 6 -> 20;
         case 7 -> 8;
         case 8 -> 7;
         case 9 -> 26;
         case 10 -> 6;
         case 11 -> 63;
         case 12 -> 24;
         case 13 -> 5;
         case 14 -> 49;
         case 15 -> 56;
         case 16 -> 23;
         case 17 -> 35;
         case 18 -> 27;
         case 19 -> 54;
         case 20 -> 25;
         case 21 -> 52;
         case 22 -> 29;
         case 23 -> 44;
         case 24 -> 61;
         case 25 -> 41;
         case 26 -> 42;
         case 27 -> 48;
         case 28 -> 40;
         case 29 -> 2;
         case 30 -> 46;
         case 31 -> 3;
         case 32 -> 0;
         case 33 -> 10;
         case 34 -> 57;
         case 35 -> 15;
         case 36 -> 50;
         case 37 -> 39;
         case 38 -> 9;
         case 39 -> 14;
         case 40 -> 32;
         case 41 -> 19;
         case 42 -> 34;
         case 43 -> 45;
         case 44 -> 47;
         case 45 -> 58;
         case 46 -> 30;
         case 47 -> 13;
         case 48 -> 62;
         case 49 -> 33;
         case 50 -> 28;
         case 51 -> 17;
         case 52 -> 53;
         case 53 -> 18;
         case 54 -> 38;
         case 55 -> 11;
         case 56 -> 51;
         case 57 -> 59;
         case 58 -> 55;
         case 59 -> 1;
         case 60 -> 21;
         case 61 -> 4;
         case 62 -> 22;
         default -> 36;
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

      k[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      i[0] = "\u0013:$m";
      i[1] = "\u001c9;z;Y\u00176*5\\Y\u001a=*zyt\u0004?8vp[\u0002\u001d5xpE\u00021\"u";
      i[2] = "E\u0005V\u0005";
      i[3] = boolean.class;
      k[3] = "java/lang/Boolean";
      i[4] = "\u0006~\u001bR(^\rq\n\u001dIP\u0006z\u000eG";
      i[5] = "4@$o^\u0015'R-\u000b\u000bil\u0006wl\f\u0007j@!bbPnV{e\fV(\u0000u\u000b";
      i[6] = "\u001eYPflFDY\u0012c\u0001H'\u0001\u0007w>_\u001aU\fjx6";
      i[7] = ":('6Tq`(e39^\u0003pp'\u0006h>${:@\u0001";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = i[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(k[var4], false, jf.class.getClassLoader());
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

      String var6 = k[var4];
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
            var12 = b(329382626215480L, 0L);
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

      String var6 = k[var4];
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
            var23 = b(329382626215480L, 0L);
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
            var23 = b(329382626215480L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 's' && var8 != 231 && var8 != 'd' && var8 != 214) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)i[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'Y') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'G') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)i[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 's') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 231) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'd') {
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
         throw new RuntimeException("a/jf" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
