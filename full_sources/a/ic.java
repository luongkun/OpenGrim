package a;

import com.mojang.blaze3d.textures.GpuTexture;
import java.io.IOException;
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

public class ic {
   private static final long a = odd.ur(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[8];
   private static final String[] f = new String[8];

   public static void R(GpuTexture param0, long param1) throws IOException {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/ic.a J
      // 03: ldc2_w 43379169775762
      // 06: lxor
      // 07: lstore 3
      // 08: lload 3
      // 09: dup2
      // 0a: ldc2_w 17245954015069
      // 0d: lxor
      // 0e: lstore 5
      // 10: dup2
      // 11: ldc2_w 121543717127925
      // 14: lxor
      // 15: lstore 7
      // 17: pop2
      // 18: ldc2_w -1980314312861654392
      // 1b: lload 3
      // 1c: invokedynamic å (JJ)Z bsm=a/ic.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21: istore 9
      // 23: aload 0
      // 24: iload 9
      // 26: ifeq 4a
      // 29: instanceof com/mojang/blaze3d/vulkan/VulkanGpuTexture
      // 2c: ifeq 8c
      // 2f: goto 3c
      // 32: ldc2_w -1980421878291656286
      // 35: lload 3
      // 36: invokedynamic å (Ljava/lang/Object;JJ)Ljava/io/IOException; bsm=a/ic.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b: athrow
      // 3c: aload 0
      // 3d: goto 4a
      // 40: ldc2_w -1980421878291656286
      // 43: lload 3
      // 44: invokedynamic å (Ljava/lang/Object;JJ)Ljava/io/IOException; bsm=a/ic.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49: athrow
      // 4a: checkcast com/mojang/blaze3d/vulkan/VulkanGpuTexture
      // 4d: astore 10
      // 4f: iload 9
      // 51: lload 7
      // 53: aload 10
      // 55: bipush 2
      // 56: anewarray 4
      // 59: dup_x1
      // 5a: swap
      // 5b: bipush 1
      // 5c: swap
      // 5d: aastore
      // 5e: dup_x2
      // 5f: dup_x2
      // 60: pop
      // 61: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 64: bipush 0
      // 65: swap
      // 66: aastore
      // 67: invokestatic a/ic.e ([Ljava/lang/Object;)La/Gt;
      // 6a: astore 11
      // 6c: lload 1
      // 6d: aload 11
      // 6f: invokevirtual a/Gt.sW ()J
      // 72: aload 11
      // 74: invokevirtual a/Gt.su ()J
      // 77: aload 11
      // 79: invokevirtual a/Gt.sg ()J
      // 7c: aload 11
      // 7e: invokevirtual a/Gt.fI ()I
      // 81: aload 11
      // 83: invokevirtual a/Gt.s1 ()J
      // 86: invokestatic a/da.x (JJJJIJ)V
      // 89: ifne b5
      // 8c: lload 1
      // 8d: aload 0
      // 8e: lload 5
      // 90: bipush 2
      // 91: anewarray 4
      // 94: dup_x2
      // 95: dup_x2
      // 96: pop
      // 97: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 9a: bipush 1
      // 9b: swap
      // 9c: aastore
      // 9d: dup_x1
      // 9e: swap
      // 9f: bipush 0
      // a0: swap
      // a1: aastore
      // a2: invokestatic a/ic.f ([Ljava/lang/Object;)I
      // a5: invokestatic a/da.L (JI)V
      // a8: goto b5
      // ab: ldc2_w -1980421878291656286
      // ae: lload 3
      // af: invokedynamic å (Ljava/lang/Object;JJ)Ljava/io/IOException; bsm=a/ic.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b4: athrow
      // b5: return
      // try (18 -> 23): 24 java/io/IOException
      // try (21 -> 29): 30 java/io/IOException
      // try (55 -> 87): 88 java/io/IOException
   }

   public static void Z(GpuTexture param0, String param1) throws IOException {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/ic.a J
      // 03: ldc2_w 47599738022569
      // 06: lxor
      // 07: lstore 2
      // 08: lload 2
      // 09: dup2
      // 0a: ldc2_w 3924787381606
      // 0d: lxor
      // 0e: lstore 4
      // 10: dup2
      // 11: ldc2_w 108532605992142
      // 14: lxor
      // 15: lstore 6
      // 17: pop2
      // 18: ldc2_w 6827332383519987891
      // 1b: lload 2
      // 1c: invokedynamic å (JJ)Z bsm=a/ic.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21: istore 8
      // 23: aload 0
      // 24: iload 8
      // 26: ifeq 4a
      // 29: instanceof com/mojang/blaze3d/vulkan/VulkanGpuTexture
      // 2c: ifeq 8c
      // 2f: goto 3c
      // 32: ldc2_w 6827224994963729305
      // 35: lload 2
      // 36: invokedynamic å (Ljava/lang/Object;JJ)Ljava/io/IOException; bsm=a/ic.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b: athrow
      // 3c: aload 0
      // 3d: goto 4a
      // 40: ldc2_w 6827224994963729305
      // 43: lload 2
      // 44: invokedynamic å (Ljava/lang/Object;JJ)Ljava/io/IOException; bsm=a/ic.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49: athrow
      // 4a: checkcast com/mojang/blaze3d/vulkan/VulkanGpuTexture
      // 4d: astore 9
      // 4f: iload 8
      // 51: lload 6
      // 53: aload 9
      // 55: bipush 2
      // 56: anewarray 4
      // 59: dup_x1
      // 5a: swap
      // 5b: bipush 1
      // 5c: swap
      // 5d: aastore
      // 5e: dup_x2
      // 5f: dup_x2
      // 60: pop
      // 61: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 64: bipush 0
      // 65: swap
      // 66: aastore
      // 67: invokestatic a/ic.e ([Ljava/lang/Object;)La/Gt;
      // 6a: astore 10
      // 6c: aload 1
      // 6d: aload 10
      // 6f: invokevirtual a/Gt.sW ()J
      // 72: aload 10
      // 74: invokevirtual a/Gt.su ()J
      // 77: aload 10
      // 79: invokevirtual a/Gt.sg ()J
      // 7c: aload 10
      // 7e: invokevirtual a/Gt.fI ()I
      // 81: aload 10
      // 83: invokevirtual a/Gt.s1 ()J
      // 86: invokestatic a/da.V (Ljava/lang/String;JJJIJ)V
      // 89: ifne b5
      // 8c: aload 1
      // 8d: aload 0
      // 8e: lload 4
      // 90: bipush 2
      // 91: anewarray 4
      // 94: dup_x2
      // 95: dup_x2
      // 96: pop
      // 97: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 9a: bipush 1
      // 9b: swap
      // 9c: aastore
      // 9d: dup_x1
      // 9e: swap
      // 9f: bipush 0
      // a0: swap
      // a1: aastore
      // a2: invokestatic a/ic.f ([Ljava/lang/Object;)I
      // a5: invokestatic a/da.M (Ljava/lang/String;I)V
      // a8: goto b5
      // ab: ldc2_w 6827224994963729305
      // ae: lload 2
      // af: invokedynamic å (Ljava/lang/Object;JJ)Ljava/io/IOException; bsm=a/ic.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b4: athrow
      // b5: return
      // try (18 -> 23): 24 java/io/IOException
      // try (21 -> 29): 30 java/io/IOException
      // try (55 -> 87): 88 java/io/IOException
   }

   public static void K(GpuTexture param0, String param1, int param2) throws IOException {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/ic.a J
      // 03: ldc2_w 34910201959465
      // 06: lxor
      // 07: lstore 3
      // 08: lload 3
      // 09: dup2
      // 0a: ldc2_w 60590325824486
      // 0d: lxor
      // 0e: lstore 5
      // 10: dup2
      // 11: ldc2_w 94829392101966
      // 14: lxor
      // 15: lstore 7
      // 17: pop2
      // 18: ldc2_w 6935478536775007909
      // 1b: lload 3
      // 1c: invokedynamic å (JJ)Z bsm=a/ic.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21: istore 9
      // 23: aload 0
      // 24: iload 9
      // 26: ifne 4a
      // 29: instanceof com/mojang/blaze3d/vulkan/VulkanGpuTexture
      // 2c: ifeq 8d
      // 2f: goto 3c
      // 32: ldc2_w 6935288886879655193
      // 35: lload 3
      // 36: invokedynamic å (Ljava/lang/Object;JJ)Ljava/io/IOException; bsm=a/ic.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b: athrow
      // 3c: aload 0
      // 3d: goto 4a
      // 40: ldc2_w 6935288886879655193
      // 43: lload 3
      // 44: invokedynamic å (Ljava/lang/Object;JJ)Ljava/io/IOException; bsm=a/ic.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49: athrow
      // 4a: checkcast com/mojang/blaze3d/vulkan/VulkanGpuTexture
      // 4d: astore 10
      // 4f: iload 9
      // 51: lload 7
      // 53: aload 10
      // 55: bipush 2
      // 56: anewarray 4
      // 59: dup_x1
      // 5a: swap
      // 5b: bipush 1
      // 5c: swap
      // 5d: aastore
      // 5e: dup_x2
      // 5f: dup_x2
      // 60: pop
      // 61: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 64: bipush 0
      // 65: swap
      // 66: aastore
      // 67: invokestatic a/ic.e ([Ljava/lang/Object;)La/Gt;
      // 6a: astore 11
      // 6c: aload 1
      // 6d: iload 2
      // 6e: aload 11
      // 70: invokevirtual a/Gt.sW ()J
      // 73: aload 11
      // 75: invokevirtual a/Gt.su ()J
      // 78: aload 11
      // 7a: invokevirtual a/Gt.sg ()J
      // 7d: aload 11
      // 7f: invokevirtual a/Gt.fI ()I
      // 82: aload 11
      // 84: invokevirtual a/Gt.s1 ()J
      // 87: invokestatic a/jN.P (Ljava/lang/String;IJJJIJ)V
      // 8a: ifeq b7
      // 8d: aload 1
      // 8e: iload 2
      // 8f: aload 0
      // 90: lload 5
      // 92: bipush 2
      // 93: anewarray 4
      // 96: dup_x2
      // 97: dup_x2
      // 98: pop
      // 99: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 9c: bipush 1
      // 9d: swap
      // 9e: aastore
      // 9f: dup_x1
      // a0: swap
      // a1: bipush 0
      // a2: swap
      // a3: aastore
      // a4: invokestatic a/ic.f ([Ljava/lang/Object;)I
      // a7: invokestatic a/jN.c (Ljava/lang/String;II)V
      // aa: goto b7
      // ad: ldc2_w 6935288886879655193
      // b0: lload 3
      // b1: invokedynamic å (Ljava/lang/Object;JJ)Ljava/io/IOException; bsm=a/ic.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b6: athrow
      // b7: return
      // try (18 -> 23): 24 java/io/IOException
      // try (21 -> 29): 30 java/io/IOException
      // try (55 -> 89): 90 java/io/IOException
   }

   public static void D(GpuTexture param0, long param1, int param3) throws IOException {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/ic.a J
      // 03: ldc2_w 104606590800868
      // 06: lxor
      // 07: lstore 4
      // 09: lload 4
      // 0b: dup2
      // 0c: ldc2_w 131911269268523
      // 0f: lxor
      // 10: lstore 6
      // 12: dup2
      // 13: ldc2_w 25136375481731
      // 16: lxor
      // 17: lstore 8
      // 19: pop2
      // 1a: ldc2_w 2878508352459094376
      // 1d: lload 4
      // 1f: invokedynamic å (JJ)Z bsm=a/ic.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24: istore 10
      // 26: aload 0
      // 27: iload 10
      // 29: ifne 4f
      // 2c: instanceof com/mojang/blaze3d/vulkan/VulkanGpuTexture
      // 2f: ifeq 92
      // 32: goto 40
      // 35: ldc2_w 2878460542130672340
      // 38: lload 4
      // 3a: invokedynamic å (Ljava/lang/Object;JJ)Ljava/io/IOException; bsm=a/ic.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f: athrow
      // 40: aload 0
      // 41: goto 4f
      // 44: ldc2_w 2878460542130672340
      // 47: lload 4
      // 49: invokedynamic å (Ljava/lang/Object;JJ)Ljava/io/IOException; bsm=a/ic.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e: athrow
      // 4f: checkcast com/mojang/blaze3d/vulkan/VulkanGpuTexture
      // 52: astore 11
      // 54: iload 10
      // 56: lload 8
      // 58: aload 11
      // 5a: bipush 2
      // 5b: anewarray 4
      // 5e: dup_x1
      // 5f: swap
      // 60: bipush 1
      // 61: swap
      // 62: aastore
      // 63: dup_x2
      // 64: dup_x2
      // 65: pop
      // 66: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 69: bipush 0
      // 6a: swap
      // 6b: aastore
      // 6c: invokestatic a/ic.e ([Ljava/lang/Object;)La/Gt;
      // 6f: astore 12
      // 71: lload 1
      // 72: iload 3
      // 73: aload 12
      // 75: invokevirtual a/Gt.sW ()J
      // 78: aload 12
      // 7a: invokevirtual a/Gt.su ()J
      // 7d: aload 12
      // 7f: invokevirtual a/Gt.sg ()J
      // 82: aload 12
      // 84: invokevirtual a/Gt.fI ()I
      // 87: aload 12
      // 89: invokevirtual a/Gt.s1 ()J
      // 8c: invokestatic a/da.C (JIJJJIJ)V
      // 8f: ifeq bd
      // 92: lload 1
      // 93: iload 3
      // 94: aload 0
      // 95: lload 6
      // 97: bipush 2
      // 98: anewarray 4
      // 9b: dup_x2
      // 9c: dup_x2
      // 9d: pop
      // 9e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // a1: bipush 1
      // a2: swap
      // a3: aastore
      // a4: dup_x1
      // a5: swap
      // a6: bipush 0
      // a7: swap
      // a8: aastore
      // a9: invokestatic a/ic.f ([Ljava/lang/Object;)I
      // ac: invokestatic a/da.i (JII)V
      // af: goto bd
      // b2: ldc2_w 2878460542130672340
      // b5: lload 4
      // b7: invokedynamic å (Ljava/lang/Object;JJ)Ljava/io/IOException; bsm=a/ic.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bc: athrow
      // bd: return
      // try (18 -> 23): 24 java/io/IOException
      // try (21 -> 29): 30 java/io/IOException
      // try (55 -> 89): 90 java/io/IOException
   }

   public static void U(GpuTexture param0, long param1) throws IOException {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/ic.a J
      // 03: ldc2_w 110068541757462
      // 06: lxor
      // 07: lstore 3
      // 08: lload 3
      // 09: dup2
      // 0a: ldc2_w 84388434032601
      // 0d: lxor
      // 0e: lstore 5
      // 10: dup2
      // 11: ldc2_w 50458588728945
      // 14: lxor
      // 15: lstore 7
      // 17: pop2
      // 18: ldc2_w -6052624659661837812
      // 1b: lload 3
      // 1c: invokedynamic å (JJ)Z bsm=a/ic.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21: istore 9
      // 23: aload 0
      // 24: iload 9
      // 26: ifeq 4a
      // 29: instanceof com/mojang/blaze3d/vulkan/VulkanGpuTexture
      // 2c: ifeq 8c
      // 2f: goto 3c
      // 32: ldc2_w -6052728342969853658
      // 35: lload 3
      // 36: invokedynamic å (Ljava/lang/Object;JJ)Ljava/io/IOException; bsm=a/ic.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b: athrow
      // 3c: aload 0
      // 3d: goto 4a
      // 40: ldc2_w -6052728342969853658
      // 43: lload 3
      // 44: invokedynamic å (Ljava/lang/Object;JJ)Ljava/io/IOException; bsm=a/ic.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49: athrow
      // 4a: checkcast com/mojang/blaze3d/vulkan/VulkanGpuTexture
      // 4d: astore 10
      // 4f: iload 9
      // 51: lload 7
      // 53: aload 10
      // 55: bipush 2
      // 56: anewarray 4
      // 59: dup_x1
      // 5a: swap
      // 5b: bipush 1
      // 5c: swap
      // 5d: aastore
      // 5e: dup_x2
      // 5f: dup_x2
      // 60: pop
      // 61: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 64: bipush 0
      // 65: swap
      // 66: aastore
      // 67: invokestatic a/ic.e ([Ljava/lang/Object;)La/Gt;
      // 6a: astore 11
      // 6c: lload 1
      // 6d: aload 11
      // 6f: invokevirtual a/Gt.sW ()J
      // 72: aload 11
      // 74: invokevirtual a/Gt.su ()J
      // 77: aload 11
      // 79: invokevirtual a/Gt.sg ()J
      // 7c: aload 11
      // 7e: invokevirtual a/Gt.fI ()I
      // 81: aload 11
      // 83: invokevirtual a/Gt.s1 ()J
      // 86: invokestatic a/bL.j (JJJJIJ)V
      // 89: ifne b5
      // 8c: lload 1
      // 8d: aload 0
      // 8e: lload 5
      // 90: bipush 2
      // 91: anewarray 4
      // 94: dup_x2
      // 95: dup_x2
      // 96: pop
      // 97: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 9a: bipush 1
      // 9b: swap
      // 9c: aastore
      // 9d: dup_x1
      // 9e: swap
      // 9f: bipush 0
      // a0: swap
      // a1: aastore
      // a2: invokestatic a/ic.f ([Ljava/lang/Object;)I
      // a5: invokestatic a/bL.F (JI)V
      // a8: goto b5
      // ab: ldc2_w -6052728342969853658
      // ae: lload 3
      // af: invokedynamic å (Ljava/lang/Object;JJ)Ljava/io/IOException; bsm=a/ic.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b4: athrow
      // b5: return
      // try (18 -> 23): 24 java/io/IOException
      // try (21 -> 29): 30 java/io/IOException
      // try (55 -> 87): 88 java/io/IOException
   }

   private static Gt e(Object[] param0) throws IOException {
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
      // 0b: pop
      // 0c: getstatic a/ic.a J
      // 0f: lload 1
      // 10: lxor
      // 11: lstore 1
      // 12: ldc2_w -2997451890451199748
      // 15: lload 1
      // 16: invokedynamic å (JJ)Z bsm=a/ic.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: invokestatic com/mojang/blaze3d/systems/RenderSystem.getDevice ()Lcom/mojang/blaze3d/systems/GpuDevice;
      // 1e: checkcast com/mojang/blaze3d/systems/GpuDevice
      // 21: getfield com/mojang/blaze3d/systems/GpuDevice.backend Lcom/mojang/blaze3d/systems/GpuDeviceBackend;
      // 24: astore 5
      // 26: istore 4
      // 28: aload 5
      // 2a: iload 4
      // 2c: ifne 51
      // 2f: instanceof com/mojang/blaze3d/vulkan/VulkanDevice
      // 32: ifeq 5b
      // 35: goto 42
      // 38: ldc2_w -2997649232750861504
      // 3b: lload 1
      // 3c: invokedynamic å (Ljava/lang/Object;JJ)Ljava/io/IOException; bsm=a/ic.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41: athrow
      // 42: aload 5
      // 44: goto 51
      // 47: ldc2_w -2997649232750861504
      // 4a: lload 1
      // 4b: invokedynamic å (Ljava/lang/Object;JJ)Ljava/io/IOException; bsm=a/ic.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50: athrow
      // 51: checkcast com/mojang/blaze3d/vulkan/VulkanDevice
      // 54: astore 6
      // 56: iload 4
      // 58: ifeq 7a
      // 5b: new java/io/IOException
      // 5e: dup
      // 5f: sipush 27674
      // 62: ldc2_w 1510688473707368743
      // 65: lload 1
      // 66: lxor
      // 67: invokedynamic k (IJ)Ljava/lang/String; bsm=a/ic.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6c: invokespecial java/io/IOException.<init> (Ljava/lang/String;)V
      // 6f: athrow
      // 70: ldc2_w -2997649232750861504
      // 73: lload 1
      // 74: invokedynamic å (Ljava/lang/Object;JJ)Ljava/io/IOException; bsm=a/ic.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 79: athrow
      // 7a: aload 6
      // 7c: invokevirtual com/mojang/blaze3d/vulkan/VulkanDevice.vkDevice ()Lorg/lwjgl/vulkan/VkDevice;
      // 7f: astore 7
      // 81: aload 6
      // 83: invokevirtual com/mojang/blaze3d/vulkan/VulkanDevice.graphicsQueue ()Lcom/mojang/blaze3d/vulkan/VulkanQueue;
      // 86: astore 8
      // 88: new a/Gt
      // 8b: dup
      // 8c: aload 7
      // 8e: invokevirtual org/lwjgl/vulkan/VkDevice.address ()J
      // 91: aload 7
      // 93: invokevirtual org/lwjgl/vulkan/VkDevice.getPhysicalDevice ()Lorg/lwjgl/vulkan/VkPhysicalDevice;
      // 96: invokevirtual org/lwjgl/vulkan/VkPhysicalDevice.address ()J
      // 99: aload 8
      // 9b: invokevirtual com/mojang/blaze3d/vulkan/VulkanQueue.vkQueue ()Lorg/lwjgl/vulkan/VkQueue;
      // 9e: invokevirtual org/lwjgl/vulkan/VkQueue.address ()J
      // a1: aload 8
      // a3: invokevirtual com/mojang/blaze3d/vulkan/VulkanQueue.queueFamilyIndex ()I
      // a6: aload 0
      // a7: bipush 1
      // a8: aaload
      // a9: checkcast com/mojang/blaze3d/vulkan/VulkanGpuTexture
      // ac: invokevirtual com/mojang/blaze3d/vulkan/VulkanGpuTexture.vkImage ()J
      // af: invokespecial a/Gt.<init> (JJJIJ)V
      // b2: areturn
      // try (20 -> 25): 26 java/io/IOException
      // try (23 -> 31): 32 java/io/IOException
      // try (38 -> 49): 49 java/io/IOException
   }

   private static int f(Object[] param0) throws IOException {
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
      // 0a: lstore 1
      // 0b: dup
      // 0c: bipush 0
      // 0d: aaload
      // 0e: checkcast com/mojang/blaze3d/textures/GpuTexture
      // 11: astore 3
      // 12: pop
      // 13: getstatic a/ic.a J
      // 16: lload 1
      // 17: lxor
      // 18: lstore 1
      // 19: ldc2_w 3444961895282092482
      // 1c: lload 1
      // 1d: invokedynamic å (JJ)Z bsm=a/ic.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22: istore 4
      // 24: aload 3
      // 25: iload 4
      // 27: ifeq 4b
      // 2a: instanceof com/mojang/blaze3d/opengl/GlTexture
      // 2d: ifeq 56
      // 30: goto 3d
      // 33: ldc2_w 3444783964840680168
      // 36: lload 1
      // 37: invokedynamic å (Ljava/lang/Object;JJ)Ljava/io/IOException; bsm=a/ic.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c: athrow
      // 3d: aload 3
      // 3e: goto 4b
      // 41: ldc2_w 3444783964840680168
      // 44: lload 1
      // 45: invokedynamic å (Ljava/lang/Object;JJ)Ljava/io/IOException; bsm=a/ic.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a: athrow
      // 4b: checkcast com/mojang/blaze3d/opengl/GlTexture
      // 4e: astore 5
      // 50: aload 5
      // 52: invokevirtual com/mojang/blaze3d/opengl/GlTexture.glId ()I
      // 55: ireturn
      // 56: new java/io/IOException
      // 59: dup
      // 5a: sipush 4949
      // 5d: ldc2_w 6880823257796564929
      // 60: lload 1
      // 61: lxor
      // 62: invokedynamic k (IJ)Ljava/lang/String; bsm=a/ic.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 67: invokespecial java/io/IOException.<init> (Ljava/lang/String;)V
      // 6a: athrow
      // try (21 -> 26): 27 java/io/IOException
      // try (24 -> 32): 33 java/io/IOException
   }

   static {
      a();
      long var0 = a ^ 135843185789542L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[2];
      int var7 = 0;
      String var6 = "¡qGa¾[\u0003ó¿ÕGSF\u008eb*\u0014 \u000f\u001d5\u0018.Ã¢\u009a\bÞÑ\u0086×î¼Õ\f&\u000b«õ^¦ª\fÝó\u009fD\u008e(óÒä£-1·\u0090y\u0014\u0004°cçoæ¸å4CíbþHîr\u008aè_Í¬\u009bÍ\u001c\u009c\u0010^\nä\u0090";
      int var8 = "¡qGa¾[\u0003ó¿ÕGSF\u008eb*\u0014 \u000f\u001d5\u0018.Ã¢\u009a\bÞÑ\u0086×î¼Õ\f&\u000b«õ^¦ª\fÝó\u009fD\u008e(óÒä£-1·\u0090y\u0014\u0004°cçoæ¸å4CíbþHîr\u008aè_Í¬\u009bÍ\u001c\u009c\u0010^\nä\u0090"
         .length();
      char var5 = '0';
      int var4 = -1;

      while (true) {
         byte[] var10 = var2.doFinal(var6.substring(++var4, var4 + var5).getBytes("ISO-8859-1"));
         String var13 = a(var10).intern();
         byte var10001 = -1;
         var9[var7++] = var13;
         if ((var4 += var5) >= var8) {
            b = var9;
            c = new ConcurrentHashMap();
            return;
         }

         var5 = var6.charAt(var4);
      }
   }

   private static IOException a(IOException var0) {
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 27483;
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
         throw new RuntimeException("a/ic", var11);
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
         throw new RuntimeException("a/ic" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 28;
         case 1 -> 7;
         case 2 -> 35;
         case 3 -> 50;
         case 4 -> 41;
         case 5 -> 13;
         case 6 -> 42;
         case 7 -> 59;
         case 8 -> 9;
         case 9 -> 29;
         case 10 -> 54;
         case 11 -> 39;
         case 12 -> 45;
         case 13 -> 60;
         case 14 -> 0;
         case 15 -> 58;
         case 16 -> 15;
         case 17 -> 27;
         case 18 -> 47;
         case 19 -> 52;
         case 20 -> 25;
         case 21 -> 11;
         case 22 -> 26;
         case 23 -> 53;
         case 24 -> 55;
         case 25 -> 46;
         case 26 -> 17;
         case 27 -> 23;
         case 28 -> 38;
         case 29 -> 40;
         case 30 -> 51;
         case 31 -> 16;
         case 32 -> 30;
         case 33 -> 32;
         case 34 -> 33;
         case 35 -> 12;
         case 36 -> 49;
         case 37 -> 21;
         case 38 -> 18;
         case 39 -> 57;
         case 40 -> 3;
         case 41 -> 31;
         case 42 -> 48;
         case 43 -> 22;
         case 44 -> 2;
         case 45 -> 20;
         case 46 -> 8;
         case 47 -> 4;
         case 48 -> 24;
         case 49 -> 37;
         case 50 -> 36;
         case 51 -> 10;
         case 52 -> 63;
         case 53 -> 6;
         case 54 -> 62;
         case 55 -> 43;
         case 56 -> 14;
         case 57 -> 34;
         case 58 -> 56;
         case 59 -> 44;
         case 60 -> 1;
         case 61 -> 5;
         case 62 -> 61;
         default -> 19;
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
      e[0] = "\u0017u\u0016\"";
      e[1] = "1\u001c\u0002,L34S=\u0002'\"8\u0018\u00049\u000b55";
      e[2] = "p\u007f\r\u0014";
      e[3] = boolean.class;
      f[3] = "java/lang/Boolean";
      e[4] = "uf3]u?~i\"\u0012\u00141ub&H";
      e[5] = "J\u000b6\u0001= \u0014\u00141m;\u001f\u0001\u00022\u001c;~F\u0017!m(o\u0004\u0003$\foz\u0017r";
      e[6] = "!G27\u000ea~[:j2n\u0018\f<{\b h\r7m]\u0010";
      e[7] = "/o\u0019sU\u001bps\u0011.i5\u0016$\u0017?SZf%\u001c)\u0006j";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4], false, ic.class.getClassLoader());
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
            var12 = b(341794306788239L, 0L);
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
            var23 = b(341794306788239L, 0L);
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
            var23 = b(341794306788239L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 255 && var8 != 233 && var8 != 'O' && var8 != 'F') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 214) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 229) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 255) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 233) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'O') {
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
         throw new RuntimeException("a/ic" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
