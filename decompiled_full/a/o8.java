package a;

import com.mojang.blaze3d.systems.GpuSurface;
import com.mojang.blaze3d.systems.SurfaceException;
import com.mojang.blaze3d.vulkan.VulkanGpuSurface;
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

public class o8 {
   private static int[] U;
   private static final long a = odd.rv(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final ConcurrentMap f;
   private static final Map g;
   private static final Object[] h = new Object[29];
   private static final String[] i = new String[29];

   public static boolean p(GpuSurface param0, GpuSurface param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/o8.a J
      // 03: ldc2_w 42874298259507
      // 06: lxor
      // 07: lstore 2
      // 08: lload 2
      // 09: dup2
      // 0a: ldc2_w 89341952498580
      // 0d: lxor
      // 0e: lstore 4
      // 10: pop2
      // 11: lload 4
      // 13: aload 0
      // 14: bipush 2
      // 15: anewarray 4
      // 18: dup_x1
      // 19: swap
      // 1a: bipush 1
      // 1b: swap
      // 1c: aastore
      // 1d: dup_x2
      // 1e: dup_x2
      // 1f: pop
      // 20: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 23: bipush 0
      // 24: swap
      // 25: aastore
      // 26: ldc2_w -960808818600719390
      // 29: lload 2
      // 2a: invokedynamic s (Ljava/lang/Object;JJ)Lcom/mojang/blaze3d/vulkan/VulkanGpuSurface; bsm=a/o8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f: astore 7
      // 31: ldc2_w -961381842421543075
      // 34: lload 2
      // 35: invokedynamic s (JJ)[I bsm=a/o8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a: lload 4
      // 3c: aload 1
      // 3d: bipush 2
      // 3e: anewarray 4
      // 41: dup_x1
      // 42: swap
      // 43: bipush 1
      // 44: swap
      // 45: aastore
      // 46: dup_x2
      // 47: dup_x2
      // 48: pop
      // 49: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 4c: bipush 0
      // 4d: swap
      // 4e: aastore
      // 4f: ldc2_w -960808818600719390
      // 52: lload 2
      // 53: invokedynamic s (Ljava/lang/Object;JJ)Lcom/mojang/blaze3d/vulkan/VulkanGpuSurface; bsm=a/o8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58: astore 8
      // 5a: astore 6
      // 5c: aload 7
      // 5e: aload 6
      // 60: ifnonnull 75
      // 63: ifnull 8a
      // 66: goto 73
      // 69: ldc2_w -960430838464303513
      // 6c: lload 2
      // 6d: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/o8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 72: athrow
      // 73: aload 8
      // 75: aload 6
      // 77: ifnonnull aa
      // 7a: ifnonnull 96
      // 7d: goto 8a
      // 80: ldc2_w -960430838464303513
      // 83: lload 2
      // 84: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/o8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 89: athrow
      // 8a: bipush 0
      // 8b: ireturn
      // 8c: ldc2_w -960430838464303513
      // 8f: lload 2
      // 90: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/o8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 95: athrow
      // 96: aload 7
      // 98: bipush 1
      // 99: anewarray 4
      // 9c: dup_x1
      // 9d: swap
      // 9e: bipush 0
      // 9f: swap
      // a0: aastore
      // a1: ldc2_w -960682801527814008
      // a4: lload 2
      // a5: invokedynamic s (Ljava/lang/Object;JJ)Lcom/mojang/blaze3d/vulkan/VulkanGpuSurface; bsm=a/o8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // aa: astore 9
      // ac: aload 8
      // ae: bipush 1
      // af: anewarray 4
      // b2: dup_x1
      // b3: swap
      // b4: bipush 0
      // b5: swap
      // b6: aastore
      // b7: ldc2_w -960682801527814008
      // ba: lload 2
      // bb: invokedynamic s (Ljava/lang/Object;JJ)Lcom/mojang/blaze3d/vulkan/VulkanGpuSurface; bsm=a/o8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c0: astore 10
      // c2: aload 9
      // c4: getfield com/mojang/blaze3d/vulkan/VulkanGpuSurface.presentQueue Lorg/lwjgl/vulkan/VkQueue;
      // c7: invokevirtual org/lwjgl/vulkan/VkQueue.address ()J
      // ca: aload 10
      // cc: getfield com/mojang/blaze3d/vulkan/VulkanGpuSurface.presentQueue Lorg/lwjgl/vulkan/VkQueue;
      // cf: invokevirtual org/lwjgl/vulkan/VkQueue.address ()J
      // d2: lcmp
      // d3: aload 6
      // d5: ifnonnull e9
      // d8: ifne ec
      // db: goto e8
      // de: ldc2_w -960430838464303513
      // e1: lload 2
      // e2: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/o8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e7: athrow
      // e8: bipush 1
      // e9: goto ed
      // ec: bipush 0
      // ed: ireturn
      // try (54 -> 58): 59 java/lang/IllegalStateException
      // try (64 -> 67): 68 java/lang/IllegalStateException
      // try (66 -> 74): 74 java/lang/IllegalStateException
      // try (102 -> 112): 113 java/lang/IllegalStateException
   }

   public static boolean g(GpuSurface param0) throws SurfaceException {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/o8.a J
      // 003: ldc2_w 124148200192077
      // 006: lxor
      // 007: lstore 1
      // 008: lload 1
      // 009: dup2
      // 00a: ldc2_w 8067984522218
      // 00d: lxor
      // 00e: lstore 3
      // 00f: dup2
      // 010: ldc2_w 74875103364063
      // 013: lxor
      // 014: lstore 5
      // 016: pop2
      // 017: ldc2_w -7866053136761589981
      // 01a: lload 1
      // 01b: invokedynamic s (JJ)[I bsm=a/o8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 020: astore 7
      // 022: aload 0
      // 023: aload 7
      // 025: ifnonnull 04f
      // 028: invokevirtual com/mojang/blaze3d/systems/GpuSurface.isAcquired ()Z
      // 02b: ifeq 04e
      // 02e: goto 03b
      // 031: ldc2_w -7866228160553071079
      // 034: lload 1
      // 035: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/o8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03a: athrow
      // 03b: new java/lang/IllegalStateException
      // 03e: dup
      // 03f: aconst_null
      // 040: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 043: athrow
      // 044: ldc2_w -7866228160553071079
      // 047: lload 1
      // 048: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/o8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04d: athrow
      // 04e: aload 0
      // 04f: lload 3
      // 050: dup2_x1
      // 051: pop2
      // 052: bipush 2
      // 053: anewarray 4
      // 056: dup_x1
      // 057: swap
      // 058: bipush 1
      // 059: swap
      // 05a: aastore
      // 05b: dup_x2
      // 05c: dup_x2
      // 05d: pop
      // 05e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 061: bipush 0
      // 062: swap
      // 063: aastore
      // 064: ldc2_w -7866430172659733604
      // 067: lload 1
      // 068: invokedynamic s (Ljava/lang/Object;JJ)Lcom/mojang/blaze3d/vulkan/VulkanGpuSurface; bsm=a/o8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06d: bipush 1
      // 06e: anewarray 4
      // 071: dup_x1
      // 072: swap
      // 073: bipush 0
      // 074: swap
      // 075: aastore
      // 076: ldc2_w -7866471321015293706
      // 079: lload 1
      // 07a: invokedynamic s (Ljava/lang/Object;JJ)Lcom/mojang/blaze3d/vulkan/VulkanGpuSurface; bsm=a/o8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07f: astore 8
      // 081: aload 7
      // 083: aload 8
      // 085: getfield com/mojang/blaze3d/vulkan/VulkanGpuSurface.eatenException Lcom/mojang/blaze3d/systems/SurfaceException;
      // 088: astore 9
      // 08a: ifnonnull 0b2
      // 08d: aload 9
      // 08f: ifnull 0bc
      // 092: goto 09f
      // 095: ldc2_w -7866228160553071079
      // 098: lload 1
      // 099: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/o8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09e: athrow
      // 09f: aload 8
      // 0a1: aconst_null
      // 0a2: putfield com/mojang/blaze3d/vulkan/VulkanGpuSurface.eatenException Lcom/mojang/blaze3d/systems/SurfaceException;
      // 0a5: goto 0b2
      // 0a8: ldc2_w -7866228160553071079
      // 0ab: lload 1
      // 0ac: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/o8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b1: athrow
      // 0b2: new com/mojang/blaze3d/systems/SurfaceException
      // 0b5: dup
      // 0b6: aload 9
      // 0b8: invokespecial com/mojang/blaze3d/systems/SurfaceException.<init> (Ljava/lang/Throwable;)V
      // 0bb: athrow
      // 0bc: aload 8
      // 0be: aload 7
      // 0c0: ifnonnull 0eb
      // 0c3: getfield com/mojang/blaze3d/vulkan/VulkanGpuSurface.swapchainOutOfDate Z
      // 0c6: ifeq 0e9
      // 0c9: goto 0d6
      // 0cc: ldc2_w -7866228160553071079
      // 0cf: lload 1
      // 0d0: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/o8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d5: athrow
      // 0d6: new java/lang/IllegalStateException
      // 0d9: dup
      // 0da: aconst_null
      // 0db: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 0de: athrow
      // 0df: ldc2_w -7866228160553071079
      // 0e2: lload 1
      // 0e3: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/o8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e8: athrow
      // 0e9: aload 8
      // 0eb: getfield com/mojang/blaze3d/vulkan/VulkanGpuSurface.acquireSemaphores [J
      // 0ee: astore 10
      // 0f0: aload 8
      // 0f2: getfield com/mojang/blaze3d/vulkan/VulkanGpuSurface.currentAcquireSemaphore I
      // 0f5: bipush 1
      // 0f6: iadd
      // 0f7: aload 10
      // 0f9: arraylength
      // 0fa: irem
      // 0fb: istore 11
      // 0fd: invokestatic org/lwjgl/system/MemoryStack.stackPush ()Lorg/lwjgl/system/MemoryStack;
      // 100: astore 12
      // 102: aload 12
      // 104: bipush -1
      // 105: invokevirtual org/lwjgl/system/MemoryStack.ints (I)Ljava/nio/IntBuffer;
      // 108: astore 13
      // 10a: aload 8
      // 10c: getfield com/mojang/blaze3d/vulkan/VulkanGpuSurface.device Lcom/mojang/blaze3d/vulkan/VulkanDevice;
      // 10f: invokevirtual com/mojang/blaze3d/vulkan/VulkanDevice.vkDevice ()Lorg/lwjgl/vulkan/VkDevice;
      // 112: aload 8
      // 114: getfield com/mojang/blaze3d/vulkan/VulkanGpuSurface.swapchain J
      // 117: lconst_0
      // 118: aload 10
      // 11a: iload 11
      // 11c: laload
      // 11d: lconst_0
      // 11e: aload 13
      // 120: invokestatic org/lwjgl/vulkan/KHRSwapchain.vkAcquireNextImageKHR (Lorg/lwjgl/vulkan/VkDevice;JJJJLjava/nio/IntBuffer;)I
      // 123: istore 14
      // 125: iload 14
      // 127: aload 7
      // 129: ifnonnull 180
      // 12c: lload 5
      // 12e: bipush 2
      // 12f: anewarray 4
      // 132: dup_x2
      // 133: dup_x2
      // 134: pop
      // 135: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 138: bipush 1
      // 139: swap
      // 13a: aastore
      // 13b: dup_x1
      // 13c: swap
      // 13d: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 140: bipush 0
      // 141: swap
      // 142: aastore
      // 143: ldc2_w -7865664732228101725
      // 146: lload 1
      // 147: invokedynamic s (Ljava/lang/Object;JJ)Z bsm=a/o8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14c: ifeq 17e
      // 14f: goto 15c
      // 152: ldc2_w -7866228160553071079
      // 155: lload 1
      // 156: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/o8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15b: athrow
      // 15c: bipush 0
      // 15d: istore 15
      // 15f: aload 12
      // 161: aload 7
      // 163: ifnonnull 178
      // 166: ifnull 17b
      // 169: goto 176
      // 16c: ldc2_w -7866228160553071079
      // 16f: lload 1
      // 170: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/o8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 175: athrow
      // 176: aload 12
      // 178: invokevirtual org/lwjgl/system/MemoryStack.close ()V
      // 17b: iload 15
      // 17d: ireturn
      // 17e: iload 14
      // 180: aload 7
      // 182: ifnonnull 1cf
      // 185: sipush 16916
      // 188: ldc2_w 4897366385910323603
      // 18b: lload 1
      // 18c: lxor
      // 18d: invokedynamic g (IJ)I bsm=a/o8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 192: if_icmpne 1cd
      // 195: goto 1a2
      // 198: ldc2_w -7866228160553071079
      // 19b: lload 1
      // 19c: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/o8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a1: athrow
      // 1a2: aload 8
      // 1a4: bipush 1
      // 1a5: putfield com/mojang/blaze3d/vulkan/VulkanGpuSurface.swapchainSuboptimal Z
      // 1a8: aload 8
      // 1aa: bipush 1
      // 1ab: putfield com/mojang/blaze3d/vulkan/VulkanGpuSurface.swapchainOutOfDate Z
      // 1ae: new com/mojang/blaze3d/systems/SurfaceException
      // 1b1: dup
      // 1b2: sipush 16283
      // 1b5: ldc2_w 2285785770839985545
      // 1b8: lload 1
      // 1b9: lxor
      // 1ba: invokedynamic k (IJ)Ljava/lang/String; bsm=a/o8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bf: invokespecial com/mojang/blaze3d/systems/SurfaceException.<init> (Ljava/lang/String;)V
      // 1c2: athrow
      // 1c3: ldc2_w -7866228160553071079
      // 1c6: lload 1
      // 1c7: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/o8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cc: athrow
      // 1cd: iload 14
      // 1cf: aload 7
      // 1d1: ifnonnull 218
      // 1d4: sipush 5610
      // 1d7: ldc2_w 5939436448903220844
      // 1da: lload 1
      // 1db: lxor
      // 1dc: invokedynamic g (IJ)I bsm=a/o8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e1: if_icmpne 209
      // 1e4: goto 1f1
      // 1e7: ldc2_w -7866228160553071079
      // 1ea: lload 1
      // 1eb: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/o8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f0: athrow
      // 1f1: aload 8
      // 1f3: bipush 1
      // 1f4: putfield com/mojang/blaze3d/vulkan/VulkanGpuSurface.swapchainSuboptimal Z
      // 1f7: aload 7
      // 1f9: ifnull 228
      // 1fc: goto 209
      // 1ff: ldc2_w -7866228160553071079
      // 202: lload 1
      // 203: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/o8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 208: athrow
      // 209: iload 14
      // 20b: goto 218
      // 20e: ldc2_w -7866228160553071079
      // 211: lload 1
      // 212: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/o8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 217: athrow
      // 218: sipush 8965
      // 21b: ldc2_w 690596936666140945
      // 21e: lload 1
      // 21f: lxor
      // 220: invokedynamic k (IJ)Ljava/lang/String; bsm=a/o8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 225: invokestatic com/mojang/blaze3d/vulkan/VulkanGpuSurface.throwIfFailure (ILjava/lang/String;)V
      // 228: aload 8
      // 22a: iload 11
      // 22c: putfield com/mojang/blaze3d/vulkan/VulkanGpuSurface.currentAcquireSemaphore I
      // 22f: aload 7
      // 231: aload 8
      // 233: aload 13
      // 235: bipush 0
      // 236: invokevirtual java/nio/IntBuffer.get (I)I
      // 239: putfield com/mojang/blaze3d/vulkan/VulkanGpuSurface.currentImageIndex I
      // 23c: ifnonnull 256
      // 23f: aload 12
      // 241: ifnull 286
      // 244: aload 12
      // 246: invokevirtual org/lwjgl/system/MemoryStack.close ()V
      // 249: goto 256
      // 24c: ldc2_w -7866228160553071079
      // 24f: lload 1
      // 250: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/o8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 255: athrow
      // 256: goto 286
      // 259: astore 13
      // 25b: aload 7
      // 25d: ifnonnull 277
      // 260: aload 12
      // 262: ifnull 283
      // 265: goto 272
      // 268: ldc2_w -7866228160553071079
      // 26b: lload 1
      // 26c: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/o8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 271: athrow
      // 272: aload 12
      // 274: invokevirtual org/lwjgl/system/MemoryStack.close ()V
      // 277: goto 283
      // 27a: astore 14
      // 27c: aload 13
      // 27e: aload 14
      // 280: invokevirtual java/lang/Throwable.addSuppressed (Ljava/lang/Throwable;)V
      // 283: aload 13
      // 285: athrow
      // 286: aload 0
      // 287: bipush 1
      // 288: anewarray 4
      // 28b: dup_x1
      // 28c: swap
      // 28d: bipush 0
      // 28e: swap
      // 28f: aastore
      // 290: ldc2_w -7866635973803521531
      // 293: lload 1
      // 294: invokedynamic s (Ljava/lang/Object;JJ)Lcom/mojang/blaze3d/systems/GpuSurface; bsm=a/o8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 299: astore 12
      // 29b: aload 12
      // 29d: bipush 1
      // 29e: putfield com/mojang/blaze3d/systems/GpuSurface.hasImageAcquired Z
      // 2a1: aload 12
      // 2a3: bipush 0
      // 2a4: putfield com/mojang/blaze3d/systems/GpuSurface.hasBlittedTexture Z
      // 2a7: bipush 1
      // 2a8: ldc2_w -7866130210595136668
      // 2ab: lload 1
      // 2ac: invokedynamic s (JJ)Z bsm=a/o8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b1: ifne 2cd
      // 2b4: bipush 1
      // 2b5: newarray 10
      // 2b7: ldc2_w -7865715257886060999
      // 2ba: lload 1
      // 2bb: invokedynamic s (Ljava/lang/Object;JJ)V bsm=a/o8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c0: goto 2cd
      // 2c3: ldc2_w -7866228160553071079
      // 2c6: lload 1
      // 2c7: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/o8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2cc: athrow
      // 2cd: ireturn
      // try (143 -> 166): 167 java/lang/Throwable
      // try (97 -> 109): 109 java/lang/Throwable
      // try (94 -> 99): 100 java/lang/Throwable
      // try (74 -> 84): 85 java/lang/Throwable
      // try (73 -> 76): 77 java/lang/Throwable
      // try (21 -> 33): 33 java/lang/Throwable
      // try (18 -> 23): 24 java/lang/Throwable
      // try (126 -> 173): 275 java/lang/Throwable
      // try (233 -> 244): 245 java/lang/Throwable
      // try (222 -> 238): 239 java/lang/Throwable
      // try (220 -> 228): 229 java/lang/Throwable
      // try (189 -> 215): 215 java/lang/Throwable
      // try (187 -> 195): 196 java/lang/Throwable
      // try (173 -> 177): 178 java/lang/Throwable
      // try (186 -> 265): 275 java/lang/Throwable
      // try (276 -> 280): 281 java/lang/Throwable
      // try (265 -> 269): 270 java/lang/Throwable
      // try (285 -> 287): 288 java/lang/Throwable
      // try (306 -> 322): 323 java/lang/Throwable
   }

   static boolean F(Object[] param0) {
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
      // 0e: checkcast java/lang/Integer
      // 11: invokevirtual java/lang/Integer.intValue ()I
      // 14: istore 1
      // 15: pop
      // 16: getstatic a/o8.a J
      // 19: lload 2
      // 1a: lxor
      // 1b: lstore 2
      // 1c: ldc2_w 8905033991132579424
      // 1f: lload 2
      // 20: invokedynamic s (JJ)[I bsm=a/o8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25: astore 4
      // 27: iload 1
      // 28: aload 4
      // 2a: ifnonnull 70
      // 2d: bipush 1
      // 2e: if_icmpeq 62
      // 31: goto 3e
      // 34: ldc2_w 8905490342724872026
      // 37: lload 2
      // 38: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/o8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d: athrow
      // 3e: iload 1
      // 3f: aload 4
      // 41: ifnonnull 70
      // 44: goto 51
      // 47: ldc2_w 8905490342724872026
      // 4a: lload 2
      // 4b: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/o8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50: athrow
      // 51: bipush 2
      // 52: if_icmpne 73
      // 55: goto 62
      // 58: ldc2_w 8905490342724872026
      // 5b: lload 2
      // 5c: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/o8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 61: athrow
      // 62: bipush 1
      // 63: goto 70
      // 66: ldc2_w 8905490342724872026
      // 69: lload 2
      // 6a: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/o8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6f: athrow
      // 70: goto 74
      // 73: bipush 0
      // 74: ireturn
      // try (22 -> 27): 28 java/lang/IllegalStateException
      // try (25 -> 35): 36 java/lang/IllegalStateException
      // try (32 -> 42): 43 java/lang/IllegalStateException
      // try (40 -> 48): 49 java/lang/IllegalStateException
   }

   public static void i(GpuSurface param0, GpuSurface param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/o8.a J
      // 003: ldc2_w 108988157082206
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w 22678239312377
      // 00d: lxor
      // 00e: lstore 4
      // 010: dup2
      // 011: ldc2_w 45103271871577
      // 014: lxor
      // 015: lstore 6
      // 017: dup2
      // 018: ldc2_w 42447748896086
      // 01b: lxor
      // 01c: lstore 8
      // 01e: pop2
      // 01f: ldc2_w -8014936536178594512
      // 022: lload 2
      // 023: invokedynamic s (JJ)[I bsm=a/o8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 028: lload 4
      // 02a: aload 0
      // 02b: bipush 2
      // 02c: anewarray 4
      // 02f: dup_x1
      // 030: swap
      // 031: bipush 1
      // 032: swap
      // 033: aastore
      // 034: dup_x2
      // 035: dup_x2
      // 036: pop
      // 037: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 03a: bipush 0
      // 03b: swap
      // 03c: aastore
      // 03d: ldc2_w -8014225244542752369
      // 040: lload 2
      // 041: invokedynamic s (Ljava/lang/Object;JJ)Lcom/mojang/blaze3d/vulkan/VulkanGpuSurface; bsm=a/o8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 046: bipush 1
      // 047: anewarray 4
      // 04a: dup_x1
      // 04b: swap
      // 04c: bipush 0
      // 04d: swap
      // 04e: aastore
      // 04f: ldc2_w -8014228150807827739
      // 052: lload 2
      // 053: invokedynamic s (Ljava/lang/Object;JJ)Lcom/mojang/blaze3d/vulkan/VulkanGpuSurface; bsm=a/o8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 058: astore 11
      // 05a: lload 4
      // 05c: aload 1
      // 05d: bipush 2
      // 05e: anewarray 4
      // 061: dup_x1
      // 062: swap
      // 063: bipush 1
      // 064: swap
      // 065: aastore
      // 066: dup_x2
      // 067: dup_x2
      // 068: pop
      // 069: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 06c: bipush 0
      // 06d: swap
      // 06e: aastore
      // 06f: ldc2_w -8014225244542752369
      // 072: lload 2
      // 073: invokedynamic s (Ljava/lang/Object;JJ)Lcom/mojang/blaze3d/vulkan/VulkanGpuSurface; bsm=a/o8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 078: bipush 1
      // 079: anewarray 4
      // 07c: dup_x1
      // 07d: swap
      // 07e: bipush 0
      // 07f: swap
      // 080: aastore
      // 081: ldc2_w -8014228150807827739
      // 084: lload 2
      // 085: invokedynamic s (Ljava/lang/Object;JJ)Lcom/mojang/blaze3d/vulkan/VulkanGpuSurface; bsm=a/o8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08a: astore 12
      // 08c: astore 10
      // 08e: aload 11
      // 090: getfield com/mojang/blaze3d/vulkan/VulkanGpuSurface.currentImageIndex I
      // 093: istore 13
      // 095: aload 12
      // 097: getfield com/mojang/blaze3d/vulkan/VulkanGpuSurface.currentImageIndex I
      // 09a: istore 14
      // 09c: iload 13
      // 09e: aload 10
      // 0a0: ifnonnull 0b5
      // 0a3: iflt 0b8
      // 0a6: goto 0b3
      // 0a9: ldc2_w -8014550416044635126
      // 0ac: lload 2
      // 0ad: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/o8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b2: athrow
      // 0b3: iload 14
      // 0b5: ifge 0cb
      // 0b8: new java/lang/IllegalStateException
      // 0bb: dup
      // 0bc: aconst_null
      // 0bd: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 0c0: athrow
      // 0c1: ldc2_w -8014550416044635126
      // 0c4: lload 2
      // 0c5: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/o8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ca: athrow
      // 0cb: invokestatic org/lwjgl/system/MemoryStack.stackPush ()Lorg/lwjgl/system/MemoryStack;
      // 0ce: astore 15
      // 0d0: aload 15
      // 0d2: bipush 2
      // 0d3: invokevirtual org/lwjgl/system/MemoryStack.callocInt (I)Ljava/nio/IntBuffer;
      // 0d6: astore 16
      // 0d8: aload 10
      // 0da: aload 15
      // 0dc: invokestatic org/lwjgl/vulkan/VkPresentInfoKHR.calloc (Lorg/lwjgl/system/MemoryStack;)Lorg/lwjgl/vulkan/VkPresentInfoKHR;
      // 0df: invokevirtual org/lwjgl/vulkan/VkPresentInfoKHR.sType$Default ()Lorg/lwjgl/vulkan/VkPresentInfoKHR;
      // 0e2: aload 15
      // 0e4: aload 11
      // 0e6: getfield com/mojang/blaze3d/vulkan/VulkanGpuSurface.presentSemaphores [J
      // 0e9: iload 13
      // 0eb: laload
      // 0ec: aload 12
      // 0ee: getfield com/mojang/blaze3d/vulkan/VulkanGpuSurface.presentSemaphores [J
      // 0f1: iload 14
      // 0f3: laload
      // 0f4: invokevirtual org/lwjgl/system/MemoryStack.longs (JJ)Ljava/nio/LongBuffer;
      // 0f7: invokevirtual org/lwjgl/vulkan/VkPresentInfoKHR.pWaitSemaphores (Ljava/nio/LongBuffer;)Lorg/lwjgl/vulkan/VkPresentInfoKHR;
      // 0fa: bipush 2
      // 0fb: invokevirtual org/lwjgl/vulkan/VkPresentInfoKHR.swapchainCount (I)Lorg/lwjgl/vulkan/VkPresentInfoKHR;
      // 0fe: aload 15
      // 100: aload 11
      // 102: getfield com/mojang/blaze3d/vulkan/VulkanGpuSurface.swapchain J
      // 105: aload 12
      // 107: getfield com/mojang/blaze3d/vulkan/VulkanGpuSurface.swapchain J
      // 10a: invokevirtual org/lwjgl/system/MemoryStack.longs (JJ)Ljava/nio/LongBuffer;
      // 10d: invokevirtual org/lwjgl/vulkan/VkPresentInfoKHR.pSwapchains (Ljava/nio/LongBuffer;)Lorg/lwjgl/vulkan/VkPresentInfoKHR;
      // 110: aload 15
      // 112: iload 13
      // 114: iload 14
      // 116: invokevirtual org/lwjgl/system/MemoryStack.ints (II)Ljava/nio/IntBuffer;
      // 119: invokevirtual org/lwjgl/vulkan/VkPresentInfoKHR.pImageIndices (Ljava/nio/IntBuffer;)Lorg/lwjgl/vulkan/VkPresentInfoKHR;
      // 11c: aload 16
      // 11e: invokevirtual org/lwjgl/vulkan/VkPresentInfoKHR.pResults (Ljava/nio/IntBuffer;)Lorg/lwjgl/vulkan/VkPresentInfoKHR;
      // 121: astore 17
      // 123: aload 11
      // 125: bipush -1
      // 126: putfield com/mojang/blaze3d/vulkan/VulkanGpuSurface.currentImageIndex I
      // 129: aload 12
      // 12b: bipush -1
      // 12c: putfield com/mojang/blaze3d/vulkan/VulkanGpuSurface.currentImageIndex I
      // 12f: aload 11
      // 131: getfield com/mojang/blaze3d/vulkan/VulkanGpuSurface.presentQueue Lorg/lwjgl/vulkan/VkQueue;
      // 134: aload 17
      // 136: invokestatic org/lwjgl/vulkan/KHRSwapchain.vkQueuePresentKHR (Lorg/lwjgl/vulkan/VkQueue;Lorg/lwjgl/vulkan/VkPresentInfoKHR;)I
      // 139: istore 18
      // 13b: aload 11
      // 13d: aload 12
      // 13f: lload 6
      // 141: aload 16
      // 143: iload 18
      // 145: bipush 5
      // 146: anewarray 4
      // 149: dup_x1
      // 14a: swap
      // 14b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 14e: bipush 4
      // 14f: swap
      // 150: aastore
      // 151: dup_x1
      // 152: swap
      // 153: bipush 3
      // 154: swap
      // 155: aastore
      // 156: dup_x2
      // 157: dup_x2
      // 158: pop
      // 159: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 15c: bipush 2
      // 15d: swap
      // 15e: aastore
      // 15f: dup_x1
      // 160: swap
      // 161: bipush 1
      // 162: swap
      // 163: aastore
      // 164: dup_x1
      // 165: swap
      // 166: bipush 0
      // 167: swap
      // 168: aastore
      // 169: ldc2_w -8014339062446354587
      // 16c: lload 2
      // 16d: invokedynamic s (Ljava/lang/Object;JJ)V bsm=a/o8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 172: aload 11
      // 174: aload 16
      // 176: bipush 0
      // 177: invokevirtual java/nio/IntBuffer.get (I)I
      // 17a: lload 8
      // 17c: bipush 3
      // 17d: anewarray 4
      // 180: dup_x2
      // 181: dup_x2
      // 182: pop
      // 183: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 186: bipush 2
      // 187: swap
      // 188: aastore
      // 189: dup_x1
      // 18a: swap
      // 18b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 18e: bipush 1
      // 18f: swap
      // 190: aastore
      // 191: dup_x1
      // 192: swap
      // 193: bipush 0
      // 194: swap
      // 195: aastore
      // 196: ldc2_w -8015058040023621919
      // 199: lload 2
      // 19a: invokedynamic s (Ljava/lang/Object;JJ)V bsm=a/o8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19f: ifnonnull 237
      // 1a2: aload 12
      // 1a4: aload 16
      // 1a6: bipush 1
      // 1a7: invokevirtual java/nio/IntBuffer.get (I)I
      // 1aa: lload 8
      // 1ac: bipush 3
      // 1ad: anewarray 4
      // 1b0: dup_x2
      // 1b1: dup_x2
      // 1b2: pop
      // 1b3: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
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
      // 1c3: bipush 0
      // 1c4: swap
      // 1c5: aastore
      // 1c6: ldc2_w -8015058040023621919
      // 1c9: lload 2
      // 1ca: invokedynamic s (Ljava/lang/Object;JJ)V bsm=a/o8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cf: aload 15
      // 1d1: ifnull 209
      // 1d4: aload 15
      // 1d6: invokevirtual org/lwjgl/system/MemoryStack.close ()V
      // 1d9: goto 209
      // 1dc: astore 16
      // 1de: aload 10
      // 1e0: ifnonnull 1fa
      // 1e3: aload 15
      // 1e5: ifnull 206
      // 1e8: goto 1f5
      // 1eb: ldc2_w -8014550416044635126
      // 1ee: lload 2
      // 1ef: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/o8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f4: athrow
      // 1f5: aload 15
      // 1f7: invokevirtual org/lwjgl/system/MemoryStack.close ()V
      // 1fa: goto 206
      // 1fd: astore 17
      // 1ff: aload 16
      // 201: aload 17
      // 203: invokevirtual java/lang/Throwable.addSuppressed (Ljava/lang/Throwable;)V
      // 206: aload 16
      // 208: athrow
      // 209: aload 0
      // 20a: bipush 1
      // 20b: anewarray 4
      // 20e: dup_x1
      // 20f: swap
      // 210: bipush 0
      // 211: swap
      // 212: aastore
      // 213: ldc2_w -8014424141524514794
      // 216: lload 2
      // 217: invokedynamic s (Ljava/lang/Object;JJ)Lcom/mojang/blaze3d/systems/GpuSurface; bsm=a/o8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21c: bipush 0
      // 21d: putfield com/mojang/blaze3d/systems/GpuSurface.hasImageAcquired Z
      // 220: aload 1
      // 221: bipush 1
      // 222: anewarray 4
      // 225: dup_x1
      // 226: swap
      // 227: bipush 0
      // 228: swap
      // 229: aastore
      // 22a: ldc2_w -8014424141524514794
      // 22d: lload 2
      // 22e: invokedynamic s (Ljava/lang/Object;JJ)Lcom/mojang/blaze3d/systems/GpuSurface; bsm=a/o8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 233: bipush 0
      // 234: putfield com/mojang/blaze3d/systems/GpuSurface.hasImageAcquired Z
      // 237: aload 10
      // 239: ifnull 26d
      // 23c: ldc2_w -8014446124565915273
      // 23f: lload 2
      // 240: invokedynamic s (JJ)Z bsm=a/o8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 245: ifeq 263
      // 248: goto 255
      // 24b: ldc2_w -8014550416044635126
      // 24e: lload 2
      // 24f: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/o8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 254: athrow
      // 255: bipush 0
      // 256: goto 264
      // 259: ldc2_w -8014550416044635126
      // 25c: lload 2
      // 25d: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/o8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 262: athrow
      // 263: bipush 1
      // 264: ldc2_w -8015239161265341595
      // 267: lload 2
      // 268: invokedynamic s (ZJJ)V bsm=a/o8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26d: return
      // try (98 -> 104): 104 java/lang/Throwable
      // try (88 -> 92): 93 java/lang/Throwable
      // try (110 -> 252): 257 java/lang/Throwable
      // try (258 -> 262): 263 java/lang/Throwable
      // try (267 -> 269): 270 java/lang/Throwable
      // try (302 -> 308): 309 java/lang/Throwable
      // try (304 -> 315): 315 java/lang/Throwable
   }

   private static void y(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 0
      // 001: dup
      // 002: bipush 3
      // 003: aaload
      // 004: checkcast java/nio/IntBuffer
      // 007: astore 4
      // 009: dup
      // 00a: bipush 1
      // 00b: aaload
      // 00c: checkcast com/mojang/blaze3d/vulkan/VulkanGpuSurface
      // 00f: astore 3
      // 010: dup
      // 011: bipush 0
      // 012: aaload
      // 013: checkcast com/mojang/blaze3d/vulkan/VulkanGpuSurface
      // 016: astore 1
      // 017: dup
      // 018: bipush 4
      // 019: aaload
      // 01a: checkcast java/lang/Integer
      // 01d: invokevirtual java/lang/Integer.intValue ()I
      // 020: istore 2
      // 021: dup
      // 022: bipush 2
      // 023: aaload
      // 024: checkcast java/lang/Long
      // 027: invokevirtual java/lang/Long.longValue ()J
      // 02a: lstore 5
      // 02c: pop
      // 02d: getstatic a/o8.a J
      // 030: lload 5
      // 032: lxor
      // 033: lstore 5
      // 035: lload 5
      // 037: dup2
      // 038: ldc2_w 62694952620464
      // 03b: lxor
      // 03c: dup2
      // 03d: bipush 48
      // 03f: lushr
      // 040: l2i
      // 041: istore 7
      // 043: dup2
      // 044: bipush 16
      // 046: lshl
      // 047: bipush 16
      // 049: lushr
      // 04a: lstore 8
      // 04c: pop2
      // 04d: pop2
      // 04e: ldc2_w -4755669462801234955
      // 051: lload 5
      // 053: invokedynamic s (JJ)[I bsm=a/o8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 058: astore 10
      // 05a: iload 2
      // 05b: aload 10
      // 05d: ifnonnull 16c
      // 060: sipush 16916
      // 063: ldc2_w 4897292199784002885
      // 066: lload 5
      // 068: lxor
      // 069: invokedynamic g (IJ)I bsm=a/o8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06e: if_icmpne 15d
      // 071: goto 07f
      // 074: ldc2_w -4754720787641244977
      // 077: lload 5
      // 079: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/o8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07e: athrow
      // 07f: aload 4
      // 081: bipush 0
      // 082: invokevirtual java/nio/IntBuffer.get (I)I
      // 085: aload 10
      // 087: ifnonnull 16c
      // 08a: goto 098
      // 08d: ldc2_w -4754720787641244977
      // 090: lload 5
      // 092: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/o8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 097: athrow
      // 098: sipush 16916
      // 09b: ldc2_w 4897292199784002885
      // 09e: lload 5
      // 0a0: lxor
      // 0a1: invokedynamic g (IJ)I bsm=a/o8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a6: if_icmpeq 15d
      // 0a9: goto 0b7
      // 0ac: ldc2_w -4754720787641244977
      // 0af: lload 5
      // 0b1: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/o8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b6: athrow
      // 0b7: aload 4
      // 0b9: bipush 1
      // 0ba: invokevirtual java/nio/IntBuffer.get (I)I
      // 0bd: lload 5
      // 0bf: lconst_0
      // 0c0: lcmp
      // 0c1: ifle 16c
      // 0c4: aload 10
      // 0c6: ifnonnull 16c
      // 0c9: goto 0d7
      // 0cc: ldc2_w -4754720787641244977
      // 0cf: lload 5
      // 0d1: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/o8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d6: athrow
      // 0d7: sipush 16916
      // 0da: ldc2_w 4897292199784002885
      // 0dd: lload 5
      // 0df: lxor
      // 0e0: invokedynamic g (IJ)I bsm=a/o8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e5: if_icmpeq 15d
      // 0e8: goto 0f6
      // 0eb: ldc2_w -4754720787641244977
      // 0ee: lload 5
      // 0f0: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/o8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f5: athrow
      // 0f6: iload 7
      // 0f8: i2s
      // 0f9: lload 8
      // 0fb: aload 1
      // 0fc: bipush 3
      // 0fd: anewarray 4
      // 100: dup_x1
      // 101: swap
      // 102: bipush 2
      // 103: swap
      // 104: aastore
      // 105: dup_x2
      // 106: dup_x2
      // 107: pop
      // 108: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 10b: bipush 1
      // 10c: swap
      // 10d: aastore
      // 10e: dup_x1
      // 10f: swap
      // 110: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 113: bipush 0
      // 114: swap
      // 115: aastore
      // 116: ldc2_w -4754935593785929520
      // 119: lload 5
      // 11b: invokedynamic s (Ljava/lang/Object;JJ)V bsm=a/o8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 120: aload 10
      // 122: iload 7
      // 124: i2s
      // 125: lload 8
      // 127: aload 3
      // 128: bipush 3
      // 129: anewarray 4
      // 12c: dup_x1
      // 12d: swap
      // 12e: bipush 2
      // 12f: swap
      // 130: aastore
      // 131: dup_x2
      // 132: dup_x2
      // 133: pop
      // 134: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 137: bipush 1
      // 138: swap
      // 139: aastore
      // 13a: dup_x1
      // 13b: swap
      // 13c: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 13f: bipush 0
      // 140: swap
      // 141: aastore
      // 142: ldc2_w -4754935593785929520
      // 145: lload 5
      // 147: invokedynamic s (Ljava/lang/Object;JJ)V bsm=a/o8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14c: ifnull 2b9
      // 14f: goto 15d
      // 152: ldc2_w -4754720787641244977
      // 155: lload 5
      // 157: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/o8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15c: athrow
      // 15d: iload 2
      // 15e: goto 16c
      // 161: ldc2_w -4754720787641244977
      // 164: lload 5
      // 166: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/o8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16b: athrow
      // 16c: aload 10
      // 16e: ifnonnull 233
      // 171: sipush 5610
      // 174: ldc2_w 5939474348528591546
      // 177: lload 5
      // 179: lxor
      // 17a: invokedynamic g (IJ)I bsm=a/o8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17f: if_icmpne 224
      // 182: goto 190
      // 185: ldc2_w -4754720787641244977
      // 188: lload 5
      // 18a: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/o8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18f: athrow
      // 190: aload 4
      // 192: bipush 0
      // 193: invokevirtual java/nio/IntBuffer.get (I)I
      // 196: aload 10
      // 198: ifnonnull 233
      // 19b: goto 1a9
      // 19e: ldc2_w -4754720787641244977
      // 1a1: lload 5
      // 1a3: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/o8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a8: athrow
      // 1a9: sipush 5610
      // 1ac: ldc2_w 5939474348528591546
      // 1af: lload 5
      // 1b1: lxor
      // 1b2: invokedynamic g (IJ)I bsm=a/o8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b7: if_icmpeq 224
      // 1ba: goto 1c8
      // 1bd: ldc2_w -4754720787641244977
      // 1c0: lload 5
      // 1c2: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/o8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c7: athrow
      // 1c8: aload 4
      // 1ca: bipush 1
      // 1cb: invokevirtual java/nio/IntBuffer.get (I)I
      // 1ce: lload 5
      // 1d0: lconst_0
      // 1d1: lcmp
      // 1d2: iflt 233
      // 1d5: aload 10
      // 1d7: ifnonnull 233
      // 1da: goto 1e8
      // 1dd: ldc2_w -4754720787641244977
      // 1e0: lload 5
      // 1e2: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/o8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e7: athrow
      // 1e8: sipush 5610
      // 1eb: ldc2_w 5939474348528591546
      // 1ee: lload 5
      // 1f0: lxor
      // 1f1: invokedynamic g (IJ)I bsm=a/o8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f6: if_icmpeq 224
      // 1f9: goto 207
      // 1fc: ldc2_w -4754720787641244977
      // 1ff: lload 5
      // 201: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/o8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 206: athrow
      // 207: aload 1
      // 208: bipush 1
      // 209: putfield com/mojang/blaze3d/vulkan/VulkanGpuSurface.swapchainSuboptimal Z
      // 20c: aload 10
      // 20e: aload 3
      // 20f: bipush 1
      // 210: putfield com/mojang/blaze3d/vulkan/VulkanGpuSurface.swapchainSuboptimal Z
      // 213: ifnull 2b9
      // 216: goto 224
      // 219: ldc2_w -4754720787641244977
      // 21c: lload 5
      // 21e: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/o8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 223: athrow
      // 224: iload 2
      // 225: goto 233
      // 228: ldc2_w -4754720787641244977
      // 22b: lload 5
      // 22d: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/o8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 232: athrow
      // 233: aload 10
      // 235: lload 5
      // 237: lconst_1
      // 238: lcmp
      // 239: ifle 253
      // 23c: ifnonnull 251
      // 23f: ifeq 2b9
      // 242: goto 250
      // 245: ldc2_w -4754720787641244977
      // 248: lload 5
      // 24a: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/o8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24f: athrow
      // 250: iload 2
      // 251: aload 10
      // 253: ifnonnull 284
      // 256: sipush 16916
      // 259: ldc2_w 4897292199784002885
      // 25c: lload 5
      // 25e: lxor
      // 25f: invokedynamic g (IJ)I bsm=a/o8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 264: if_icmpeq 2b9
      // 267: goto 275
      // 26a: ldc2_w -4754720787641244977
      // 26d: lload 5
      // 26f: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/o8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 274: athrow
      // 275: iload 2
      // 276: goto 284
      // 279: ldc2_w -4754720787641244977
      // 27c: lload 5
      // 27e: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/o8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 283: athrow
      // 284: sipush 5610
      // 287: ldc2_w 5939474348528591546
      // 28a: lload 5
      // 28c: lxor
      // 28d: invokedynamic g (IJ)I bsm=a/o8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 292: if_icmpeq 2b9
      // 295: aload 1
      // 296: getfield com/mojang/blaze3d/vulkan/VulkanGpuSurface.device Lcom/mojang/blaze3d/vulkan/VulkanDevice;
      // 299: iload 2
      // 29a: sipush 17092
      // 29d: ldc2_w 8178504762609474565
      // 2a0: lload 5
      // 2a2: lxor
      // 2a3: invokedynamic k (IJ)Ljava/lang/String; bsm=a/o8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a8: invokestatic com/mojang/blaze3d/vulkan/VulkanUtils.crashIfFailure (Lcom/mojang/blaze3d/vulkan/VulkanDevice;ILjava/lang/String;)V
      // 2ab: goto 2b9
      // 2ae: ldc2_w -4754720787641244977
      // 2b1: lload 5
      // 2b3: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/o8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b8: athrow
      // 2b9: return
      // try (54 -> 63): 64 java/lang/IllegalStateException
      // try (57 -> 73): 74 java/lang/IllegalStateException
      // try (68 -> 84): 85 java/lang/IllegalStateException
      // try (78 -> 98): 99 java/lang/IllegalStateException
      // try (89 -> 109): 110 java/lang/IllegalStateException
      // try (103 -> 170): 171 java/lang/IllegalStateException
      // try (114 -> 176): 177 java/lang/IllegalStateException
      // try (181 -> 189): 190 java/lang/IllegalStateException
      // try (183 -> 199): 200 java/lang/IllegalStateException
      // try (194 -> 210): 211 java/lang/IllegalStateException
      // try (204 -> 224): 225 java/lang/IllegalStateException
      // try (215 -> 235): 236 java/lang/IllegalStateException
      // try (229 -> 248): 249 java/lang/IllegalStateException
      // try (240 -> 254): 255 java/lang/IllegalStateException
      // try (259 -> 266): 267 java/lang/IllegalStateException
      // try (272 -> 280): 281 java/lang/IllegalStateException
      // try (274 -> 286): 287 java/lang/IllegalStateException
      // try (291 -> 306): 307 java/lang/IllegalStateException
   }

   private static void S(Object[] param0) {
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
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 2
      // 0b: dup
      // 0c: bipush 0
      // 0d: aaload
      // 0e: checkcast com/mojang/blaze3d/vulkan/VulkanGpuSurface
      // 11: astore 4
      // 13: dup
      // 14: bipush 1
      // 15: aaload
      // 16: checkcast java/lang/Integer
      // 19: invokevirtual java/lang/Integer.intValue ()I
      // 1c: istore 1
      // 1d: pop
      // 1e: getstatic a/o8.a J
      // 21: lload 2
      // 22: lxor
      // 23: lstore 2
      // 24: lload 2
      // 25: dup2
      // 26: ldc2_w 60039362527423
      // 29: lxor
      // 2a: dup2
      // 2b: bipush 48
      // 2d: lushr
      // 2e: l2i
      // 2f: istore 5
      // 31: dup2
      // 32: bipush 16
      // 34: lshl
      // 35: bipush 16
      // 37: lushr
      // 38: lstore 6
      // 3a: pop2
      // 3b: pop2
      // 3c: ldc2_w -5832310708669361414
      // 3f: lload 2
      // 40: invokedynamic s (JJ)[I bsm=a/o8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45: astore 8
      // 47: iload 1
      // 48: aload 8
      // 4a: ifnonnull b4
      // 4d: sipush 16916
      // 50: ldc2_w 4897280664550483018
      // 53: lload 2
      // 54: lxor
      // 55: invokedynamic g (IJ)I bsm=a/o8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a: if_icmpne a6
      // 5d: goto 6a
      // 60: ldc2_w -5833048562124229696
      // 63: lload 2
      // 64: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/o8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 69: athrow
      // 6a: iload 5
      // 6c: i2s
      // 6d: lload 6
      // 6f: aload 4
      // 71: bipush 3
      // 72: anewarray 4
      // 75: dup_x1
      // 76: swap
      // 77: bipush 2
      // 78: swap
      // 79: aastore
      // 7a: dup_x2
      // 7b: dup_x2
      // 7c: pop
      // 7d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 80: bipush 1
      // 81: swap
      // 82: aastore
      // 83: dup_x1
      // 84: swap
      // 85: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 88: bipush 0
      // 89: swap
      // 8a: aastore
      // 8b: ldc2_w -5833255688750087713
      // 8e: lload 2
      // 8f: invokedynamic s (Ljava/lang/Object;JJ)V bsm=a/o8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 94: aload 8
      // 96: ifnull ff
      // 99: goto a6
      // 9c: ldc2_w -5833048562124229696
      // 9f: lload 2
      // a0: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/o8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a5: athrow
      // a6: iload 1
      // a7: goto b4
      // aa: ldc2_w -5833048562124229696
      // ad: lload 2
      // ae: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/o8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b3: athrow
      // b4: sipush 5610
      // b7: ldc2_w 5939491366220755893
      // ba: lload 2
      // bb: lxor
      // bc: invokedynamic g (IJ)I bsm=a/o8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c1: if_icmpne dc
      // c4: aload 4
      // c6: bipush 1
      // c7: putfield com/mojang/blaze3d/vulkan/VulkanGpuSurface.swapchainSuboptimal Z
      // ca: aload 8
      // cc: ifnull ff
      // cf: goto dc
      // d2: ldc2_w -5833048562124229696
      // d5: lload 2
      // d6: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/o8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // db: athrow
      // dc: aload 4
      // de: getfield com/mojang/blaze3d/vulkan/VulkanGpuSurface.device Lcom/mojang/blaze3d/vulkan/VulkanDevice;
      // e1: iload 1
      // e2: sipush 14806
      // e5: ldc2_w 5171849695701104153
      // e8: lload 2
      // e9: lxor
      // ea: invokedynamic k (IJ)Ljava/lang/String; bsm=a/o8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ef: invokestatic com/mojang/blaze3d/vulkan/VulkanUtils.crashIfFailure (Lcom/mojang/blaze3d/vulkan/VulkanDevice;ILjava/lang/String;)V
      // f2: goto ff
      // f5: ldc2_w -5833048562124229696
      // f8: lload 2
      // f9: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/o8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // fe: athrow
      // ff: return
      // try (44 -> 53): 54 java/lang/IllegalStateException
      // try (47 -> 87): 88 java/lang/IllegalStateException
      // try (58 -> 93): 94 java/lang/IllegalStateException
      // try (98 -> 109): 110 java/lang/IllegalStateException
      // try (104 -> 123): 124 java/lang/IllegalStateException
   }

   private static void r(Object[] var0) {
      long var3 = (Long)var0[1];
      VulkanGpuSurface var1 = (VulkanGpuSurface)var0[2];
      int var2 = (Integer)var0[0];
      long var5 = ((long)var2 << 48 | var3 << 16 >>> 16) ^ a;
      var1.swapchainSuboptimal = true;
      var1.swapchainOutOfDate = true;
      var1.eatenException = new SurfaceException(a<"k">(17756, 4027613591394115763L ^ var5));
   }

   private static VulkanGpuSurface z(Object[] param0) {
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
      // 04: checkcast com/mojang/blaze3d/systems/GpuSurface
      // 07: astore 1
      // 08: dup
      // 09: bipush 0
      // 0a: aaload
      // 0b: checkcast java/lang/Long
      // 0e: invokevirtual java/lang/Long.longValue ()J
      // 11: lstore 2
      // 12: pop
      // 13: getstatic a/o8.a J
      // 16: lload 2
      // 17: lxor
      // 18: lstore 2
      // 19: ldc2_w -4350395375201993131
      // 1c: lload 2
      // 1d: invokedynamic s (JJ)[I bsm=a/o8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22: aload 1
      // 23: bipush 1
      // 24: anewarray 4
      // 27: dup_x1
      // 28: swap
      // 29: bipush 0
      // 2a: swap
      // 2b: aastore
      // 2c: ldc2_w -4349781870501782669
      // 2f: lload 2
      // 30: invokedynamic s (Ljava/lang/Object;JJ)Lcom/mojang/blaze3d/systems/GpuSurface; bsm=a/o8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: getfield com/mojang/blaze3d/systems/GpuSurface.backend Lcom/mojang/blaze3d/systems/GpuSurfaceBackend;
      // 38: astore 5
      // 3a: astore 4
      // 3c: aload 5
      // 3e: aload 4
      // 40: ifnonnull 65
      // 43: instanceof com/mojang/blaze3d/vulkan/VulkanGpuSurface
      // 46: ifeq 6f
      // 49: goto 56
      // 4c: ldc2_w -4349374396551389329
      // 4f: lload 2
      // 50: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/o8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55: athrow
      // 56: aload 5
      // 58: goto 65
      // 5b: ldc2_w -4349374396551389329
      // 5e: lload 2
      // 5f: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/o8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 64: athrow
      // 65: checkcast com/mojang/blaze3d/vulkan/VulkanGpuSurface
      // 68: astore 6
      // 6a: aload 6
      // 6c: goto 70
      // 6f: aconst_null
      // 70: areturn
      // try (34 -> 39): 40 java/lang/IllegalStateException
      // try (37 -> 45): 46 java/lang/IllegalStateException
   }

   private static GpuSurface t(Object[] var0) {
      return (GpuSurface)var0[0];
   }

   private static VulkanGpuSurface Y(Object[] var0) {
      return (VulkanGpuSurface)var0[0];
   }

   public static void o(int[] var0) {
      U = var0;
   }

   public static int[] k() {
      return U;
   }

   static {
      long var20 = a ^ 137634393388456L;
      a();
      c<"s">(null, -2363738473834511396L, var20);
      Cipher var11;
      Cipher var10000 = var11 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)(var20 << var12 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var18 = new String[5];
      int var16 = 0;
      String var15 = "/6³\u008f\u0019L$z!Zú¦\u007fá6¿Í\u007f\u0091+ß~\u009d)p%\t\u0007¯¬\trò\u0090ìÞoFIÛ8\u008fLnÒ\u0017n¾ÊÞ\u0092Çô0\u0010'úaÒt¢KµÍÑ(â\u0015&X.Ê\u0094~3oËd£\u0018<\u0003½%â\u0080íV\u0019çÍ\u0083\u0082Qó+m(\u009fÌñâ¶ý\bnòíÜ\u0002¯ëÄ°\u0099y\u0082¬\u0084Y5+\u0088âçÍ\u009b\u0096\u0018dîè\u001bÀ1°\u0098¹";
      int var17 = "/6³\u008f\u0019L$z!Zú¦\u007fá6¿Í\u007f\u0091+ß~\u009d)p%\t\u0007¯¬\trò\u0090ìÞoFIÛ8\u008fLnÒ\u0017n¾ÊÞ\u0092Çô0\u0010'úaÒt¢KµÍÑ(â\u0015&X.Ê\u0094~3oËd£\u0018<\u0003½%â\u0080íV\u0019çÍ\u0083\u0082Qó+m(\u009fÌñâ¶ý\bnòíÜ\u0002¯ëÄ°\u0099y\u0082¬\u0084Y5+\u0088âçÍ\u009b\u0096\u0018dîè\u001bÀ1°\u0098¹"
         .length();
      char var14 = '(';
      int var23 = -1;

      label45:
      while (true) {
         String var24 = var15.substring(++var23, var23 + var14);
         int var10001 = -1;

         while (true) {
            byte[] var19 = var11.doFinal(var24.getBytes("ISO-8859-1"));
            String var33 = a(var19).intern();
            switch (var10001) {
               case 0:
                  var18[var16++] = var33;
                  if ((var23 += var14) >= var17) {
                     b = var18;
                     c = new ConcurrentHashMap();
                     g = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var20 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[2];
                     int var3 = 0;
                     String var4 = "+Ï:ÅÍ\u0002Í\u0004\u00adGEªóä\u0085\u0098";
                     int var5 = "+Ï:ÅÍ\u0002Í\u0004\u00adGEªóä\u0085\u0098".length();
                     byte var2 = 0;

                     do {
                        var10001 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
                        var10001 = var3++;
                        long var8 = (var7[0] & 255L) << 56
                           | (var7[1] & 255L) << 48
                           | (var7[2] & 255L) << 40
                           | (var7[3] & 255L) << 32
                           | (var7[4] & 255L) << 24
                           | (var7[5] & 255L) << 16
                           | (var7[6] & 255L) << 8
                           | var7[7] & 255L;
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
                        long var10004 = (var10[0] & 255L) << 56
                           | (var10[1] & 255L) << 48
                           | (var10[2] & 255L) << 40
                           | (var10[3] & 255L) << 32
                           | (var10[4] & 255L) << 24
                           | (var10[5] & 255L) << 16
                           | (var10[6] & 255L) << 8
                           | var10[7] & 255L;
                        byte var38 = -1;
                        var6[var10001] = var10004;
                     } while (var2 < var5);

                     e = var6;
                     f = new ConcurrentHashMap();
                     return;
                  }

                  var14 = var15.charAt(var23);
                  break;
               default:
                  var18[var16++] = var33;
                  if ((var23 += var14) < var17) {
                     var14 = var15.charAt(var23);
                     continue label45;
                  }

                  var15 = "í¶ÍÚa_\u0096\u0090Ûåè¤C\u0002<\u009fx>\u0083 \u009d,\u0090î9\u0096\u0002«2\u0098\fA\u0095:Þj\u0095\u0082T Öó\u0016»Vt\u0088\u00ad§\u0003&\u00801Ê|¦QÀ¡óåJy\u0088¾N\u0015¾\u0097þ£\u008e$z¥\u0010,Ä¬5Xs©c¥Û(u\u0098,ì$ÑZKÏ5Æ\u0001¶Xà\u008eý=,l\u009a\u0011ÿ;B\bF\u0088;<\u0090\u00ad·Å-ÔS\u0007å5ùÒ\u009e6i´\u0081<ð7×¿:ÎFð_pñ\u0099\u0002 Ð©\u001a£&lì\u009b\u0090hûYã\u0083\u0005þt¤áí";
                  var17 = "í¶ÍÚa_\u0096\u0090Ûåè¤C\u0002<\u009fx>\u0083 \u009d,\u0090î9\u0096\u0002«2\u0098\fA\u0095:Þj\u0095\u0082T Öó\u0016»Vt\u0088\u00ad§\u0003&\u00801Ê|¦QÀ¡óåJy\u0088¾N\u0015¾\u0097þ£\u008e$z¥\u0010,Ä¬5Xs©c¥Û(u\u0098,ì$ÑZKÏ5Æ\u0001¶Xà\u008eý=,l\u009a\u0011ÿ;B\bF\u0088;<\u0090\u00ad·Å-ÔS\u0007å5ùÒ\u009e6i´\u0081<ð7×¿:ÎFð_pñ\u0099\u0002 Ð©\u001a£&lì\u009b\u0090hûYã\u0083\u0005þt¤áí"
                     .length();
                  var14 = 'P';
                  var23 = -1;
            }

            var24 = var15.substring(++var23, var23 + var14);
            var10001 = 0;
         }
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 24775;
      UUID var10 = new UUID(var5, var1);
      Object var10000 = c.get(var10);
      if (var10000 != null) {
         return (String)var10000;
      }

      Object[] var4;
      try {
         Long var3 = Thread.currentThread().threadId();
         var4 = (Object[])d.get(var3);
         if (var4 == null) {
            var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            d.put(var3, var4);
         }
      } catch (Exception var11) {
         throw new RuntimeException("a/o8", var11);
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
         throw new RuntimeException("a/o8" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 18775;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = f.get(var14);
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
      long var5 = e[var3];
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
      Object[] var9 = (Object[])g.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            g.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/o8", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = f.putIfAbsent(var14, var17);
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
         throw new RuntimeException("a/o8" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (i[var4] != null) {
         return var4;
      }

      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 50;
         case 1 -> 28;
         case 2 -> 59;
         case 3 -> 46;
         case 4 -> 4;
         case 5 -> 41;
         case 6 -> 60;
         case 7 -> 58;
         case 8 -> 56;
         case 9 -> 8;
         case 10 -> 29;
         case 11 -> 42;
         case 12 -> 39;
         case 13 -> 62;
         case 14 -> 22;
         case 15 -> 34;
         case 16 -> 3;
         case 17 -> 21;
         case 18 -> 55;
         case 19 -> 27;
         case 20 -> 48;
         case 21 -> 17;
         case 22 -> 14;
         case 23 -> 2;
         case 24 -> 26;
         case 25 -> 38;
         case 26 -> 18;
         case 27 -> 16;
         case 28 -> 36;
         case 29 -> 15;
         case 30 -> 30;
         case 31 -> 49;
         case 32 -> 31;
         case 33 -> 44;
         case 34 -> 11;
         case 35 -> 52;
         case 36 -> 37;
         case 37 -> 19;
         case 38 -> 25;
         case 39 -> 51;
         case 40 -> 12;
         case 41 -> 24;
         case 42 -> 23;
         case 43 -> 7;
         case 44 -> 33;
         case 45 -> 0;
         case 46 -> 1;
         case 47 -> 5;
         case 48 -> 32;
         case 49 -> 35;
         case 50 -> 63;
         case 51 -> 13;
         case 52 -> 47;
         case 53 -> 45;
         case 54 -> 6;
         case 55 -> 9;
         case 56 -> 20;
         case 57 -> 54;
         case 58 -> 43;
         case 59 -> 61;
         case 60 -> 10;
         case 61 -> 53;
         case 62 -> 40;
         default -> 57;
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

      i[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      h[0] = "w\u000bE\u001a";
      h[1] = "bT1Uo\u0006i[ \u001a\u0015\u0002zZ0U#\u0006m";
      h[2] = "tNKU\u000fC\u0001n@Z\u001e\f``KQ\u001aV\u0014";
      h[3] = "W`Ix-l^nJ1naXn^3sg\u001a|]%4fY|\n\u00110vgzV0!`Q";
      h[4] = "8\n";
      h[5] = "Z\u0002\rRc3/\"\u0006]r|N,\rVv&:";
      h[6] = "\rv\u0017\r4\u001d\u0004x\u0014Dw\u0010\u0002x\u0000Fj\u0016@o\u000fO2\u0013\u00007,V5\u0019\u000fw=S,!\u001bk\u001cB:\u0017";
      h[7] = "R\u0017\u0017R\\<'7\u001c]MsF9\u0017VI)2";
      h[8] = "5tLN>Q@TGA/\u001e!ZLJ+DU";
      h[9] = boolean.class;
      i[9] = "java/lang/Boolean";
      h[10] = "Z7\bt";
      h[11] = "\u000f(";
      h[12] = void.class;
      i[12] = "java/lang/Void";
      h[13] = "+eLZQ<^EGU@s?KL^D)K";
      h[14] = "M\u000fO<\u0019:8/D3\buY!O8\f/-";
      h[15] = "n-S\u0012=Q\u001b\rX\u001d,\u001ez\u0003S\u0016(D\u000e";
      h[16] = "CZ \u0012\u0019\u0003HU1]x\rC^5\u0007";
      h[17] = "/\\_\u0013\u007f&*\u0007\u0016i=A|\u001a\u0012\u001bz*gYTPGqy\u0013\u0014\b9\u007f|Y_i";
      h[18] = "Vf\u0019\u001a6zS=P`g\u001dU2\u0018\u00060`\u0006*P\u0003\u000e$\u0006hN^sw\u001e K`";
      h[19] = "Gt+\u001dg\u0012\u0003dzF\u0001jx+9MyG\u0000j.Bd#";
      h[20] = "~j}\u00013I{14{w.-,0\t6E6ovB\u000b\u0014.(}\u001ejI;$'{";
      h[21] = "\u001e!7B\rJ\u001bz~8D-MgzJ\bFV$<\u00015\u001dHn|YK\u0013M$78";
      h[22] = "\u0003 3\u0002CI\u0006{zx*.Pf~\nFEK%8A{\u0012W%~@\u001a\u0012^ahx";
      h[23] = "N\fv7\u007fEKW?M5\"\u001dJ;?zI\u0006\t}tG\u001e\u001a\t;u&\u001e\u0013M-M";
      h[24] = "=Rs=qVyB\"f\u0017\u001f\u0002\ramo\u0003zLvbrg2_lvv\u0019<Z&=\u0017";
      h[25] = "=s{L2^8(26m985&Dz\u0000;':F\n\tk<0Wt\u0007nv{6";
      h[26] = "|<\u001e|SPygW\u0006%7/zStV\\49\u0015?k\t:cWb\u0013H-lJ\u0006";
      h[27] = "n;b:?yk`+@\\\u001e=}/2:u&>iy\u0007.8t)!y =>b@";
      h[28] = "%%{_i? ~2%2X c&W!a#q:UQ";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = h[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(i[var4], false, o8.class.getClassLoader());
            h[var4] = var5;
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
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = i[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            h[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  h[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(1172309417404940L, 0L);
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
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = i[var4];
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
            h[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(1172309417404940L, 0L);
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
                  h[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(1172309417404940L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'i' && var8 != 181 && var8 != 237 && var8 != 'B') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)h[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 197) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 's') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)h[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'i') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 181) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 237) {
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
         throw new RuntimeException("a/o8" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
