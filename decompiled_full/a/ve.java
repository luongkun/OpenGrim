package a;

import com.mojang.blaze3d.GpuFormat;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTexture;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.function.Consumer;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.client.renderer.texture.AbstractTexture;
import net.minecraft.client.renderer.texture.MissingTextureAtlasSprite;

public class ve {
   private static final int v;
   private static final ArrayDeque<RJ> d;
   private static final long a = odd.tr(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map e = new HashMap(13);
   private static final long[] f;
   private static final ConcurrentMap g;
   private static final Map h;
   private static final Object[] i = new Object[8];
   private static final String[] j = new String[8];

   public static void l(RenderPass var0, String var1) {
      AbstractTexture var2 = V3.p.getTextureManager().getTexture(MissingTextureAtlasSprite.getLocation());
      var0.bindTexture(var1, var2.getTextureView(), var2.getSampler());
   }

   public static void R(GpuTexture param0, int param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/ve.a J
      // 003: ldc2_w 42943824245771
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w 5170829712148
      // 00d: lxor
      // 00e: dup2
      // 00f: bipush 48
      // 011: lushr
      // 012: l2i
      // 013: istore 4
      // 015: dup2
      // 016: bipush 16
      // 018: lshl
      // 019: bipush 32
      // 01b: lushr
      // 01c: l2i
      // 01d: istore 5
      // 01f: dup2
      // 020: bipush 48
      // 022: lshl
      // 023: bipush 48
      // 025: lushr
      // 026: l2i
      // 027: istore 6
      // 029: pop2
      // 02a: pop2
      // 02b: ldc2_w 4132833642565360289
      // 02e: lload 2
      // 02f: invokedynamic à (JJ)Z bsm=a/ve.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 034: istore 9
      // 036: aload 0
      // 037: iload 9
      // 039: ifeq 04d
      // 03c: ifnull 089
      // 03f: goto 04c
      // 042: ldc2_w 4132725377528936249
      // 045: lload 2
      // 046: invokedynamic à (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/ve.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04b: athrow
      // 04c: aload 0
      // 04d: invokevirtual com/mojang/blaze3d/textures/GpuTexture.getMipLevels ()I
      // 050: iload 9
      // 052: ifeq 074
      // 055: bipush 1
      // 056: if_icmple 089
      // 059: goto 066
      // 05c: ldc2_w 4132725377528936249
      // 05f: lload 2
      // 060: invokedynamic à (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/ve.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 065: athrow
      // 066: iload 1
      // 067: goto 074
      // 06a: ldc2_w 4132725377528936249
      // 06d: lload 2
      // 06e: invokedynamic à (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/ve.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 073: athrow
      // 074: iload 9
      // 076: ifeq 094
      // 079: ifgt 08a
      // 07c: goto 089
      // 07f: ldc2_w 4132725377528936249
      // 082: lload 2
      // 083: invokedynamic à (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/ve.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 088: athrow
      // 089: return
      // 08a: aload 0
      // 08b: invokevirtual com/mojang/blaze3d/textures/GpuTexture.getMipLevels ()I
      // 08e: bipush 1
      // 08f: isub
      // 090: iload 1
      // 091: invokestatic java/lang/Math.min (II)I
      // 094: istore 10
      // 096: bipush 1
      // 097: istore 11
      // 099: iload 11
      // 09b: iload 10
      // 09d: if_icmpgt 169
      // 0a0: invokestatic com/mojang/blaze3d/systems/RenderSystem.getDevice ()Lcom/mojang/blaze3d/systems/GpuDevice;
      // 0a3: aload 0
      // 0a4: iload 11
      // 0a6: bipush 1
      // 0a7: isub
      // 0a8: bipush 1
      // 0a9: invokevirtual com/mojang/blaze3d/systems/GpuDevice.createTextureView (Lcom/mojang/blaze3d/textures/GpuTexture;II)Lcom/mojang/blaze3d/textures/GpuTextureView;
      // 0ac: astore 12
      // 0ae: invokestatic com/mojang/blaze3d/systems/RenderSystem.getDevice ()Lcom/mojang/blaze3d/systems/GpuDevice;
      // 0b1: aload 0
      // 0b2: iload 11
      // 0b4: bipush 1
      // 0b5: invokevirtual com/mojang/blaze3d/systems/GpuDevice.createTextureView (Lcom/mojang/blaze3d/textures/GpuTexture;II)Lcom/mojang/blaze3d/textures/GpuTextureView;
      // 0b8: astore 13
      // 0ba: aload 13
      // 0bc: iload 9
      // 0be: ifeq 117
      // 0c1: aload 12
      // 0c3: astore 7
      // 0c5: astore 8
      // 0c7: iload 4
      // 0c9: i2c
      // 0ca: aload 8
      // 0cc: iload 5
      // 0ce: iload 6
      // 0d0: i2s
      // 0d1: aload 7
      // 0d3: invokedynamic run (CLcom/mojang/blaze3d/textures/GpuTextureView;ISLcom/mojang/blaze3d/textures/GpuTextureView;)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, a/ve.lambda$generateMipmaps$0 (CLcom/mojang/blaze3d/textures/GpuTextureView;ISLcom/mojang/blaze3d/textures/GpuTextureView;)V, ()V ]
      // 0d8: invokestatic a/CJB.R (Ljava/lang/Runnable;)V
      // 0db: aload 13
      // 0dd: ifnull 115
      // 0e0: aload 13
      // 0e2: invokevirtual com/mojang/blaze3d/textures/GpuTextureView.close ()V
      // 0e5: goto 115
      // 0e8: astore 14
      // 0ea: iload 9
      // 0ec: ifeq 106
      // 0ef: aload 13
      // 0f1: ifnull 112
      // 0f4: goto 101
      // 0f7: ldc2_w 4132725377528936249
      // 0fa: lload 2
      // 0fb: invokedynamic à (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/ve.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 100: athrow
      // 101: aload 13
      // 103: invokevirtual com/mojang/blaze3d/textures/GpuTextureView.close ()V
      // 106: goto 112
      // 109: astore 15
      // 10b: aload 14
      // 10d: aload 15
      // 10f: invokevirtual java/lang/Throwable.addSuppressed (Ljava/lang/Throwable;)V
      // 112: aload 14
      // 114: athrow
      // 115: aload 12
      // 117: iload 9
      // 119: ifeq 12e
      // 11c: ifnull 161
      // 11f: goto 12c
      // 122: ldc2_w 4132725377528936249
      // 125: lload 2
      // 126: invokedynamic à (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/ve.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12b: athrow
      // 12c: aload 12
      // 12e: invokevirtual com/mojang/blaze3d/textures/GpuTextureView.close ()V
      // 131: goto 161
      // 134: astore 13
      // 136: iload 9
      // 138: ifeq 152
      // 13b: aload 12
      // 13d: ifnull 15e
      // 140: goto 14d
      // 143: ldc2_w 4132725377528936249
      // 146: lload 2
      // 147: invokedynamic à (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/ve.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14c: athrow
      // 14d: aload 12
      // 14f: invokevirtual com/mojang/blaze3d/textures/GpuTextureView.close ()V
      // 152: goto 15e
      // 155: astore 14
      // 157: aload 13
      // 159: aload 14
      // 15b: invokevirtual java/lang/Throwable.addSuppressed (Ljava/lang/Throwable;)V
      // 15e: aload 13
      // 160: athrow
      // 161: iinc 11 1
      // 164: iload 9
      // 166: ifne 099
      // 169: return
      // try (59 -> 62): 63 java/lang/Throwable
      // try (46 -> 54): 55 java/lang/Throwable
      // try (43 -> 48): 49 java/lang/Throwable
      // try (33 -> 37): 38 java/lang/Throwable
      // try (94 -> 109): 114 java/lang/Throwable
      // try (115 -> 119): 120 java/lang/Throwable
      // try (124 -> 126): 127 java/lang/Throwable
      // try (88 -> 133): 145 java/lang/Throwable
      // try (146 -> 150): 151 java/lang/Throwable
      // try (134 -> 137): 138 java/lang/Throwable
      // try (155 -> 157): 158 java/lang/Throwable
   }

   public static void U(GpuTexture var0, GpuTexture var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8) {
      long var9 = a ^ 95216714944458L;
      CommandEncoder var11 = RenderSystem.getDevice().createCommandEncoder();
      oR.s(a<"w">(25699, 4493377156619006645L ^ var9), () -> var11.copyTextureToTexture(var0, var1, var2, var3, var4, var5, var6, var7, var8));
   }

   public static int g(GpuFormat var0) {
      long var1 = a ^ 125035452454337L;
      return Math.clamp(Integer.lowestOneBit(var0.blockSize()), 1, b<"l">(3839, 4006042472947876749L ^ var1));
   }

   public static boolean z(GpuTexture param0, int param1, int param2, Consumer<ByteBuffer> param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/ve.a J
      // 003: ldc2_w 5380036959221
      // 006: lxor
      // 007: lstore 4
      // 009: lload 4
      // 00b: dup2
      // 00c: ldc2_w 109552815909439
      // 00f: lxor
      // 010: lstore 6
      // 012: pop2
      // 013: ldc2_w -7591690565935762081
      // 016: lload 4
      // 018: invokedynamic à (JJ)Z bsm=a/ve.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01d: istore 8
      // 01f: aload 0
      // 020: ifnull 0c1
      // 023: iload 1
      // 024: iload 8
      // 026: ifeq 0d0
      // 029: goto 037
      // 02c: ldc2_w -7591872429534209849
      // 02f: lload 4
      // 031: invokedynamic à (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/ve.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 036: athrow
      // 037: iflt 0c1
      // 03a: goto 048
      // 03d: ldc2_w -7591872429534209849
      // 040: lload 4
      // 042: invokedynamic à (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/ve.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 047: athrow
      // 048: iload 2
      // 049: iload 8
      // 04b: ifeq 0d0
      // 04e: goto 05c
      // 051: ldc2_w -7591872429534209849
      // 054: lload 4
      // 056: invokedynamic à (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/ve.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05b: athrow
      // 05c: iflt 0c1
      // 05f: goto 06d
      // 062: ldc2_w -7591872429534209849
      // 065: lload 4
      // 067: invokedynamic à (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/ve.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06c: athrow
      // 06d: iload 1
      // 06e: iload 8
      // 070: ifeq 0d0
      // 073: goto 081
      // 076: ldc2_w -7591872429534209849
      // 079: lload 4
      // 07b: invokedynamic à (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/ve.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 080: athrow
      // 081: aload 0
      // 082: bipush 0
      // 083: invokevirtual com/mojang/blaze3d/textures/GpuTexture.getWidth (I)I
      // 086: if_icmpge 0c1
      // 089: goto 097
      // 08c: ldc2_w -7591872429534209849
      // 08f: lload 4
      // 091: invokedynamic à (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/ve.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 096: athrow
      // 097: iload 2
      // 098: iload 8
      // 09a: ifeq 0da
      // 09d: goto 0ab
      // 0a0: ldc2_w -7591872429534209849
      // 0a3: lload 4
      // 0a5: invokedynamic à (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/ve.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0aa: athrow
      // 0ab: aload 0
      // 0ac: bipush 0
      // 0ad: invokevirtual com/mojang/blaze3d/textures/GpuTexture.getHeight (I)I
      // 0b0: if_icmplt 0d1
      // 0b3: goto 0c1
      // 0b6: ldc2_w -7591872429534209849
      // 0b9: lload 4
      // 0bb: invokedynamic à (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/ve.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c0: athrow
      // 0c1: bipush 0
      // 0c2: goto 0d0
      // 0c5: ldc2_w -7591872429534209849
      // 0c8: lload 4
      // 0ca: invokedynamic à (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/ve.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cf: athrow
      // 0d0: ireturn
      // 0d1: invokestatic a/ve.s ()V
      // 0d4: getstatic a/ve.d Ljava/util/ArrayDeque;
      // 0d7: invokevirtual java/util/ArrayDeque.size ()I
      // 0da: iload 8
      // 0dc: ifeq 105
      // 0df: bipush 2
      // 0e0: if_icmplt 0fe
      // 0e3: goto 0f1
      // 0e6: ldc2_w -7591872429534209849
      // 0e9: lload 4
      // 0eb: invokedynamic à (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/ve.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f0: athrow
      // 0f1: bipush 0
      // 0f2: ireturn
      // 0f3: ldc2_w -7591872429534209849
      // 0f6: lload 4
      // 0f8: invokedynamic à (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/ve.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fd: athrow
      // 0fe: aload 0
      // 0ff: invokevirtual com/mojang/blaze3d/textures/GpuTexture.getFormat ()Lcom/mojang/blaze3d/GpuFormat;
      // 102: invokevirtual com/mojang/blaze3d/GpuFormat.blockSize ()I
      // 105: istore 9
      // 107: invokestatic com/mojang/blaze3d/systems/RenderSystem.getDevice ()Lcom/mojang/blaze3d/systems/GpuDevice;
      // 10a: lload 6
      // 10c: invokedynamic get (J)Ljava/util/function/Supplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, a/ve.lambda$readPixelAsync$0 (J)Ljava/lang/String;, ()Ljava/lang/String; ]
      // 111: sipush 29735
      // 114: ldc2_w 8579385916017522530
      // 117: lload 4
      // 119: lxor
      // 11a: invokedynamic l (IJ)I bsm=a/ve.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11f: iload 9
      // 121: i2l
      // 122: invokevirtual com/mojang/blaze3d/systems/GpuDevice.createBuffer (Ljava/util/function/Supplier;IJ)Lcom/mojang/blaze3d/buffers/GpuBuffer;
      // 125: astore 10
      // 127: aconst_null
      // 128: astore 11
      // 12a: invokestatic com/mojang/blaze3d/systems/RenderSystem.getDevice ()Lcom/mojang/blaze3d/systems/GpuDevice;
      // 12d: invokevirtual com/mojang/blaze3d/systems/GpuDevice.createCommandEncoder ()Lcom/mojang/blaze3d/systems/CommandEncoder;
      // 130: astore 12
      // 132: aload 12
      // 134: aload 0
      // 135: aload 10
      // 137: lconst_0
      // 138: invokedynamic run ()Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, a/ve.lambda$readPixelAsync$1 ()V, ()V ]
      // 13d: bipush 0
      // 13e: iload 1
      // 13f: iload 2
      // 140: bipush 1
      // 141: bipush 1
      // 142: invokevirtual com/mojang/blaze3d/systems/CommandEncoder.copyTextureToBuffer (Lcom/mojang/blaze3d/textures/GpuTexture;Lcom/mojang/blaze3d/buffers/GpuBuffer;JLjava/lang/Runnable;IIIII)V
      // 145: aload 12
      // 147: invokevirtual com/mojang/blaze3d/systems/CommandEncoder.createFence ()Lcom/mojang/blaze3d/buffers/GpuFence;
      // 14a: astore 11
      // 14c: aload 12
      // 14e: invokevirtual com/mojang/blaze3d/systems/CommandEncoder.submit ()V
      // 151: getstatic a/ve.d Ljava/util/ArrayDeque;
      // 154: new a/RJ
      // 157: dup
      // 158: aload 10
      // 15a: aload 11
      // 15c: iload 9
      // 15e: aload 3
      // 15f: invokespecial a/RJ.<init> (Lcom/mojang/blaze3d/buffers/GpuBuffer;Lcom/mojang/blaze3d/buffers/GpuFence;ILjava/util/function/Consumer;)V
      // 162: invokevirtual java/util/ArrayDeque.addLast (Ljava/lang/Object;)V
      // 165: bipush 1
      // 166: ireturn
      // 167: astore 12
      // 169: iload 8
      // 16b: ifeq 19b
      // 16e: aload 11
      // 170: ifnull 196
      // 173: goto 181
      // 176: ldc2_w -7591872429534209849
      // 179: lload 4
      // 17b: invokedynamic à (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/ve.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 180: athrow
      // 181: aload 11
      // 183: invokeinterface com/mojang/blaze3d/buffers/GpuFence.close ()V 1
      // 188: goto 196
      // 18b: ldc2_w -7591872429534209849
      // 18e: lload 4
      // 190: invokedynamic à (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/ve.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 195: athrow
      // 196: aload 10
      // 198: invokevirtual com/mojang/blaze3d/buffers/GpuBuffer.close ()V
      // 19b: aload 12
      // 19d: athrow
      // try (90 -> 99): 99 java/lang/RuntimeException
      // try (88 -> 92): 93 java/lang/RuntimeException
      // try (69 -> 79): 80 java/lang/RuntimeException
      // try (61 -> 73): 74 java/lang/RuntimeException
      // try (52 -> 64): 65 java/lang/RuntimeException
      // try (44 -> 56): 57 java/lang/RuntimeException
      // try (38 -> 47): 48 java/lang/RuntimeException
      // try (30 -> 39): 40 java/lang/RuntimeException
      // try (24 -> 33): 34 java/lang/RuntimeException
      // try (16 -> 25): 26 java/lang/RuntimeException
      // try (14 -> 19): 20 java/lang/RuntimeException
      // try (121 -> 150): 151 java/lang/RuntimeException
      // try (152 -> 156): 157 java/lang/RuntimeException
      // try (154 -> 163): 164 java/lang/RuntimeException
   }

   public static boolean c(GpuTexture var0, int var1, int var2, Consumer<od> var3) {
      long var4 = a ^ 102778361412772L;
      long var10001 = var4 ^ 53921525933314L;
      int var6 = (int)((var4 ^ 53921525933314L) >>> 32);
      int var7 = (int)((var4 ^ 53921525933314L) << 32 >>> 56);
      int var8 = (int)(var10001 << 40 >>> 40);
      return z(
         var0,
         var1,
         var2,
         var4x -> {
            long var5 = ((long)var6 << 32 | (long)var2x << 56 >>> 32 | (long)var8 << 40 >>> 40) ^ a;

            try {
               if (var4x.remaining() >= 3) {
                  var3.accept(
                     od.g(
                        var4x.get() & b<"l">(16722, 4602287560345177365L ^ var5),
                        var4x.get() & b<"l">(16722, 4602287560345177365L ^ var5),
                        var4x.get() & b<"l">(16722, 4602287560345177365L ^ var5)
                     )
                  );
               }
            } catch (RuntimeException var7x) {
               throw c<"à">(var7x, -2763233080921008188L, var5);
            }
         }
      );
   }

   public static void s() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/ve.a J
      // 03: ldc2_w 67872391631758
      // 06: lxor
      // 07: lstore 0
      // 08: ldc2_w -6998718852669300246
      // 0b: lload 0
      // 0c: invokedynamic à (JJ)Z bsm=a/ve.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 2
      // 12: getstatic a/ve.d Ljava/util/ArrayDeque;
      // 15: invokevirtual java/util/ArrayDeque.isEmpty ()Z
      // 18: ifne 53
      // 1b: getstatic a/ve.d Ljava/util/ArrayDeque;
      // 1e: invokevirtual java/util/ArrayDeque.peekFirst ()Ljava/lang/Object;
      // 21: checkcast a/RJ
      // 24: astore 3
      // 25: iload 2
      // 26: ifne 4f
      // 29: aload 3
      // 2a: invokevirtual a/RJ.X ()Z
      // 2d: ifne 48
      // 30: goto 3d
      // 33: ldc2_w -6998741834777096004
      // 36: lload 0
      // 37: invokedynamic à (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/ve.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c: athrow
      // 3d: return
      // 3e: ldc2_w -6998741834777096004
      // 41: lload 0
      // 42: invokedynamic à (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/ve.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47: athrow
      // 48: getstatic a/ve.d Ljava/util/ArrayDeque;
      // 4b: invokevirtual java/util/ArrayDeque.removeFirst ()Ljava/lang/Object;
      // 4e: pop
      // 4f: iload 2
      // 50: ifeq 12
      // 53: return
      // try (15 -> 20): 21 java/lang/RuntimeException
      // try (17 -> 26): 26 java/lang/RuntimeException
   }

   public static void E() {
      long var0 = a ^ 1030967790859L;
      boolean var2 = c<"à">(-9197791126981975135L, var0);

      while (!d.isEmpty()) {
         d.removeFirst().B();
         if (!var2) {
            break;
         }
      }
   }

   static {
      a();
      long var11 = a ^ 34462638333657L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[3];
      int var18 = 0;
      String var17 = "®+9\u008b\u0019¬\u0094Æ8û³EÊZUë®\u0097zkÓ!6[\u008b³òÄ8\u0012\u0011\f J\u0004ð\u0095:¾(ÊÚ\u0007m\u0083\r \u00adÇ\u0090a0â\u001c»ÀäI\u001f>Ë\u0090\bZn\u0018x\u0002\u0096@\u0019¨vE´ô°'Z\u001dR¢æ\u0082\u0089\u0007ºËâ\u00ad";
      int var19 = "®+9\u008b\u0019¬\u0094Æ8û³EÊZUë®\u0097zkÓ!6[\u008b³òÄ8\u0012\u0011\f J\u0004ð\u0095:¾(ÊÚ\u0007m\u0083\r \u00adÇ\u0090a0â\u001c»ÀäI\u001f>Ë\u0090\bZn\u0018x\u0002\u0096@\u0019¨vE´ô°'Z\u001dR¢æ\u0082\u0089\u0007ºËâ\u00ad"
         .length();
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
            long[] var6 = new long[4];
            int var3 = 0;
            String var4 = "T¼\u0082\u0083e§<ïÝã\u001d;\u0082âD1";
            int var5 = "T¼\u0082\u0083e§<ïÝã\u001d;\u0082âD1".length();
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
                           v = b<"l">(6984, var11 ^ 1637616442674224419L);
                           d = new ArrayDeque<>();
                           return;
                        }
                        break;
                     default:
                        var25[var10001] = var38;
                        if (var2 < var5) {
                           continue label32;
                        }

                        var4 = "0\u0013]ÙJØ\u009c»·\u00119§f\n×Õ";
                        var5 = "0\u0013]ÙJØ\u009c»·\u00119§f\n×Õ".length();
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

   private static String a(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 5196;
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
         throw new RuntimeException("a/ve", var11);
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
         throw new RuntimeException("a/ve" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 21985;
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
         throw new RuntimeException("a/ve", var15);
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
         throw new RuntimeException("a/ve" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (j[var4] != null) {
         return var4;
      }

      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 41;
         case 1 -> 33;
         case 2 -> 30;
         case 3 -> 59;
         case 4 -> 10;
         case 5 -> 52;
         case 6 -> 51;
         case 7 -> 44;
         case 8 -> 48;
         case 9 -> 6;
         case 10 -> 49;
         case 11 -> 25;
         case 12 -> 45;
         case 13 -> 5;
         case 14 -> 19;
         case 15 -> 35;
         case 16 -> 39;
         case 17 -> 54;
         case 18 -> 58;
         case 19 -> 47;
         case 20 -> 31;
         case 21 -> 16;
         case 22 -> 28;
         case 23 -> 23;
         case 24 -> 22;
         case 25 -> 63;
         case 26 -> 8;
         case 27 -> 27;
         case 28 -> 42;
         case 29 -> 55;
         case 30 -> 20;
         case 31 -> 9;
         case 32 -> 3;
         case 33 -> 57;
         case 34 -> 53;
         case 35 -> 13;
         case 36 -> 62;
         case 37 -> 38;
         case 38 -> 0;
         case 39 -> 21;
         case 40 -> 50;
         case 41 -> 17;
         case 42 -> 32;
         case 43 -> 2;
         case 44 -> 18;
         case 45 -> 1;
         case 46 -> 40;
         case 47 -> 43;
         case 48 -> 61;
         case 49 -> 7;
         case 50 -> 60;
         case 51 -> 56;
         case 52 -> 14;
         case 53 -> 34;
         case 54 -> 24;
         case 55 -> 4;
         case 56 -> 11;
         case 57 -> 46;
         case 58 -> 29;
         case 59 -> 37;
         case 60 -> 15;
         case 61 -> 36;
         case 62 -> 12;
         default -> 26;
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

      j[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      i[0] = "NEil";
      i[1] = "\\_<\u0011\u0000=WP-^z9DQ=\u0011L=S";
      i[2] = "3z\\(";
      i[3] = boolean.class;
      j[3] = "java/lang/Boolean";
      i[4] = "\u0001\r,f\u001d1\n\u0002=)|?\u0001\t9s";
      i[5] = "tExj} +[b\u001auRs\tkf'?s\\\u007f*\u001ckvXz!qk#L6\u001a";
      i[6] = "+Y\u0015y\u0007q+JO8ai\u0012\r\u00113\u0000{jLH8\u001c\u0017";
      i[7] = "pq,Qa,pbv\u0010\u0007\u0015I%(\u001bf&1dq\u0010zJ";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = i[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(j[var4], false, ve.class.getClassLoader());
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

      String var6 = j[var4];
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
            var12 = b(347931000089344L, 0L);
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

      String var6 = j[var4];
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
            var23 = b(347931000089344L, 0L);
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
            var23 = b(347931000089344L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'k' && var8 != 'E' && var8 != 181 && var8 != 'N') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)i[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 254) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 224) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)i[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'k') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'E') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 181) {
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
         throw new RuntimeException("a/ve" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
