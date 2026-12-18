package a;

import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Iterator;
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

public enum C0X {
   private static final int C;
   private static final int l;
   private static final Map<CPq, fq> I;
   private static final long a = odd.Lp(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final ConcurrentMap f;
   private static final Map g;
   private static final Object[] h = new Object[7];
   private static final String[] i = new String[7];

   public static R6 X(CPq param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/C0X.a J
      // 03: ldc2_w 35530620690497
      // 06: lxor
      // 07: lstore 1
      // 08: lload 1
      // 09: dup2
      // 0a: ldc2_w 18707663578454
      // 0d: lxor
      // 0e: lstore 3
      // 0f: dup2
      // 10: ldc2_w 92594152843360
      // 13: lxor
      // 14: lstore 5
      // 16: pop2
      // 17: ldc2_w 7694867204596697551
      // 1a: lload 1
      // 1b: invokedynamic f (JJ)[La/AY; bsm=a/C0X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20: astore 7
      // 22: aload 0
      // 23: aload 7
      // 25: ifnull bb
      // 28: invokevirtual a/CPq.W ()La/nG;
      // 2b: getstatic a/nG.V La/nG;
      // 2e: if_acmpne ba
      // 31: goto 3e
      // 34: ldc2_w 7694755820711785956
      // 37: lload 1
      // 38: invokedynamic f (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d: athrow
      // 3e: aload 0
      // 3f: aload 7
      // 41: ifnull 7b
      // 44: goto 51
      // 47: ldc2_w 7694755820711785956
      // 4a: lload 1
      // 4b: invokedynamic f (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50: athrow
      // 51: invokevirtual a/CPq.r ()La/CPh;
      // 54: getstatic a/CPh.a La/CPh;
      // 57: if_acmpeq 7a
      // 5a: goto 67
      // 5d: ldc2_w 7694755820711785956
      // 60: lload 1
      // 61: invokedynamic f (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 66: athrow
      // 67: new java/lang/IllegalArgumentException
      // 6a: dup
      // 6b: aconst_null
      // 6c: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 6f: athrow
      // 70: ldc2_w 7694755820711785956
      // 73: lload 1
      // 74: invokedynamic f (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 79: athrow
      // 7a: aload 0
      // 7b: lload 5
      // 7d: bipush 2
      // 7e: anewarray 112
      // 81: dup_x2
      // 82: dup_x2
      // 83: pop
      // 84: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 87: bipush 1
      // 88: swap
      // 89: aastore
      // 8a: dup_x1
      // 8b: swap
      // 8c: bipush 0
      // 8d: swap
      // 8e: aastore
      // 8f: invokestatic a/C0X.y ([Ljava/lang/Object;)La/Gg;
      // 92: astore 8
      // 94: aload 0
      // 95: invokevirtual a/CPq.D ()I
      // 98: istore 9
      // 9a: getstatic com/mojang/blaze3d/PrimitiveTopology.DEBUG_LINES Lcom/mojang/blaze3d/PrimitiveTopology;
      // 9d: invokestatic com/mojang/blaze3d/systems/RenderSystem.getSequentialBuffer (Lcom/mojang/blaze3d/PrimitiveTopology;)Lcom/mojang/blaze3d/systems/RenderSystem$AutoStorageIndexBuffer;
      // a0: astore 10
      // a2: new a/R6
      // a5: dup
      // a6: aload 8
      // a8: aload 10
      // aa: iload 9
      // ac: invokevirtual com/mojang/blaze3d/systems/RenderSystem$AutoStorageIndexBuffer.getBuffer (I)Lcom/mojang/blaze3d/buffers/GpuBuffer;
      // af: aload 10
      // b1: invokevirtual com/mojang/blaze3d/systems/RenderSystem$AutoStorageIndexBuffer.type ()Lcom/mojang/blaze3d/IndexType;
      // b4: iload 9
      // b6: invokespecial a/R6.<init> (La/Gg;Lcom/mojang/blaze3d/buffers/GpuBuffer;Lcom/mojang/blaze3d/IndexType;I)V
      // b9: areturn
      // ba: aload 0
      // bb: lload 3
      // bc: bipush 2
      // bd: anewarray 112
      // c0: dup_x2
      // c1: dup_x2
      // c2: pop
      // c3: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // c6: bipush 1
      // c7: swap
      // c8: aastore
      // c9: dup_x1
      // ca: swap
      // cb: bipush 0
      // cc: swap
      // cd: aastore
      // ce: invokestatic a/C0X.J ([Ljava/lang/Object;)La/fq;
      // d1: astore 8
      // d3: new a/R6
      // d6: dup
      // d7: new a/Gg
      // da: dup
      // db: aload 8
      // dd: invokevirtual a/fq.Jq ()Lcom/mojang/blaze3d/buffers/GpuBuffer;
      // e0: lconst_0
      // e1: aload 8
      // e3: invokevirtual a/fq.qP ()I
      // e6: bipush 0
      // e7: invokespecial a/Gg.<init> (Lcom/mojang/blaze3d/buffers/GpuBuffer;JII)V
      // ea: aload 8
      // ec: invokevirtual a/fq.Js ()Lcom/mojang/blaze3d/buffers/GpuBuffer;
      // ef: aload 8
      // f1: invokevirtual a/fq.mP ()Lcom/mojang/blaze3d/IndexType;
      // f4: aload 8
      // f6: invokevirtual a/fq.qV ()I
      // f9: invokespecial a/R6.<init> (La/Gg;Lcom/mojang/blaze3d/buffers/GpuBuffer;Lcom/mojang/blaze3d/IndexType;I)V
      // fc: areturn
      // try (18 -> 24): 25 java/lang/IllegalArgumentException
      // try (21 -> 32): 33 java/lang/IllegalArgumentException
      // try (29 -> 40): 41 java/lang/IllegalArgumentException
      // try (37 -> 50): 50 java/lang/IllegalArgumentException
   }

   private static fq J(Object[] param0) {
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
      // 0e: checkcast a/CPq
      // 11: astore 3
      // 12: pop
      // 13: getstatic a/C0X.a J
      // 16: lload 1
      // 17: lxor
      // 18: lstore 1
      // 19: lload 1
      // 1a: dup2
      // 1b: ldc2_w 113121785418363
      // 1e: lxor
      // 1f: lstore 4
      // 21: pop2
      // 22: ldc2_w 366623471233361424
      // 25: lload 1
      // 26: invokedynamic f (JJ)[La/AY; bsm=a/C0X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b: astore 6
      // 2d: aload 3
      // 2e: aload 6
      // 30: ifnull 65
      // 33: invokevirtual a/CPq.W ()La/nG;
      // 36: getstatic a/nG.C La/nG;
      // 39: if_acmpeq 5c
      // 3c: goto 49
      // 3f: ldc2_w 366596180387322427
      // 42: lload 1
      // 43: invokedynamic f (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48: athrow
      // 49: new java/lang/IllegalArgumentException
      // 4c: dup
      // 4d: aconst_null
      // 4e: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 51: athrow
      // 52: ldc2_w 366596180387322427
      // 55: lload 1
      // 56: invokedynamic f (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b: athrow
      // 5c: getstatic a/C0X.I Ljava/util/Map;
      // 5f: aload 3
      // 60: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 65: checkcast a/fq
      // 68: astore 7
      // 6a: lload 1
      // 6b: lconst_0
      // 6c: lcmp
      // 6d: ifle 75
      // 70: aload 6
      // 72: ifnull f0
      // 75: aload 7
      // 77: lload 1
      // 78: lconst_1
      // 79: lcmp
      // 7a: ifle ef
      // 7d: ifnull ca
      // 80: goto 8d
      // 83: ldc2_w 366596180387322427
      // 86: lload 1
      // 87: invokedynamic f (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8c: athrow
      // 8d: aload 7
      // 8f: aload 6
      // 91: ifnull f2
      // 94: goto a1
      // 97: ldc2_w 366596180387322427
      // 9a: lload 1
      // 9b: invokedynamic f (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a0: athrow
      // a1: invokevirtual a/fq.Jq ()Lcom/mojang/blaze3d/buffers/GpuBuffer;
      // a4: lload 1
      // a5: lconst_1
      // a6: lcmp
      // a7: iflt ef
      // aa: invokevirtual com/mojang/blaze3d/buffers/GpuBuffer.isClosed ()Z
      // ad: ifne ca
      // b0: goto bd
      // b3: ldc2_w 366596180387322427
      // b6: lload 1
      // b7: invokedynamic f (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bc: athrow
      // bd: aload 7
      // bf: areturn
      // c0: ldc2_w 366596180387322427
      // c3: lload 1
      // c4: invokedynamic f (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c9: athrow
      // ca: lload 4
      // cc: aload 3
      // cd: bipush 2
      // ce: anewarray 112
      // d1: dup_x1
      // d2: swap
      // d3: bipush 1
      // d4: swap
      // d5: aastore
      // d6: dup_x2
      // d7: dup_x2
      // d8: pop
      // d9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // dc: bipush 0
      // dd: swap
      // de: aastore
      // df: invokestatic a/C0X.c ([Ljava/lang/Object;)La/fq;
      // e2: astore 7
      // e4: getstatic a/C0X.I Ljava/util/Map;
      // e7: aload 3
      // e8: aload 7
      // ea: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // ef: pop
      // f0: aload 7
      // f2: areturn
      // try (27 -> 33): 34 java/lang/IllegalArgumentException
      // try (30 -> 43): 43 java/lang/IllegalArgumentException
      // try (56 -> 64): 65 java/lang/IllegalArgumentException
      // try (58 -> 72): 73 java/lang/IllegalArgumentException
      // try (69 -> 84): 85 java/lang/IllegalArgumentException
      // try (77 -> 91): 91 java/lang/IllegalArgumentException
   }

   private static void J(Object[] param0) {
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
      // 0e: checkcast a/fq
      // 11: astore 3
      // 12: pop
      // 13: getstatic a/C0X.a J
      // 16: lload 1
      // 17: lxor
      // 18: lstore 1
      // 19: ldc2_w 3899536182753580315
      // 1c: lload 1
      // 1d: invokedynamic f (JJ)[La/AY; bsm=a/C0X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22: astore 4
      // 24: aload 3
      // 25: aload 4
      // 27: ifnull 55
      // 2a: invokevirtual a/fq.Jq ()Lcom/mojang/blaze3d/buffers/GpuBuffer;
      // 2d: invokevirtual com/mojang/blaze3d/buffers/GpuBuffer.isClosed ()Z
      // 30: ifne 54
      // 33: goto 40
      // 36: ldc2_w 3899277443908790576
      // 39: lload 1
      // 3a: invokedynamic f (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f: athrow
      // 40: aload 3
      // 41: invokevirtual a/fq.Jq ()Lcom/mojang/blaze3d/buffers/GpuBuffer;
      // 44: invokevirtual com/mojang/blaze3d/buffers/GpuBuffer.close ()V
      // 47: goto 54
      // 4a: ldc2_w 3899277443908790576
      // 4d: lload 1
      // 4e: invokedynamic f (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 53: athrow
      // 54: aload 3
      // 55: aload 4
      // 57: ifnull 7e
      // 5a: invokevirtual a/fq.Js ()Lcom/mojang/blaze3d/buffers/GpuBuffer;
      // 5d: invokevirtual com/mojang/blaze3d/buffers/GpuBuffer.isClosed ()Z
      // 60: ifne 84
      // 63: goto 70
      // 66: ldc2_w 3899277443908790576
      // 69: lload 1
      // 6a: invokedynamic f (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6f: athrow
      // 70: aload 3
      // 71: goto 7e
      // 74: ldc2_w 3899277443908790576
      // 77: lload 1
      // 78: invokedynamic f (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7d: athrow
      // 7e: invokevirtual a/fq.Js ()Lcom/mojang/blaze3d/buffers/GpuBuffer;
      // 81: invokevirtual com/mojang/blaze3d/buffers/GpuBuffer.close ()V
      // 84: return
      // try (21 -> 27): 28 java/lang/IllegalArgumentException
      // try (24 -> 35): 36 java/lang/IllegalArgumentException
      // try (41 -> 46): 47 java/lang/IllegalArgumentException
      // try (43 -> 52): 53 java/lang/IllegalArgumentException
   }

   private static Gg y(Object[] param0) {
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
      // 0e: checkcast a/CPq
      // 11: astore 1
      // 12: pop
      // 13: getstatic a/C0X.a J
      // 16: lload 2
      // 17: lxor
      // 18: lstore 2
      // 19: lload 2
      // 1a: dup2
      // 1b: ldc2_w 111917766528937
      // 1e: lxor
      // 1f: lstore 4
      // 21: pop2
      // 22: ldc2_w -4025999058985440474
      // 25: lload 2
      // 26: invokedynamic f (JJ)[La/AY; bsm=a/C0X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b: astore 6
      // 2d: aload 1
      // 2e: aload 6
      // 30: ifnull 5d
      // 33: invokevirtual a/CPq.W ()La/nG;
      // 36: getstatic a/nG.V La/nG;
      // 39: if_acmpeq 5c
      // 3c: goto 49
      // 3f: ldc2_w -4026169147960158451
      // 42: lload 2
      // 43: invokedynamic f (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48: athrow
      // 49: new java/lang/IllegalArgumentException
      // 4c: dup
      // 4d: aconst_null
      // 4e: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 51: athrow
      // 52: ldc2_w -4026169147960158451
      // 55: lload 2
      // 56: invokedynamic f (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b: athrow
      // 5c: aload 1
      // 5d: lload 4
      // 5f: bipush 2
      // 60: anewarray 112
      // 63: dup_x2
      // 64: dup_x2
      // 65: pop
      // 66: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 69: bipush 1
      // 6a: swap
      // 6b: aastore
      // 6c: dup_x1
      // 6d: swap
      // 6e: bipush 0
      // 6f: swap
      // 70: aastore
      // 71: invokestatic a/C0X.b ([Ljava/lang/Object;)Ljava/nio/ByteBuffer;
      // 74: getstatic a/C0X.C I
      // 77: sipush 15592
      // 7a: ldc2_w 4194466825560978606
      // 7d: lload 2
      // 7e: lxor
      // 7f: invokedynamic d (IJ)Ljava/lang/String; bsm=a/C0X.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 84: invokestatic a/xE.N (Ljava/nio/ByteBuffer;ILjava/lang/String;)La/Gg;
      // 87: areturn
      // try (27 -> 33): 34 java/lang/IllegalArgumentException
      // try (30 -> 43): 43 java/lang/IllegalArgumentException
   }

   private static fq c(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 0
      // 001: dup
      // 002: bipush 0
      // 003: aaload
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 2
      // 00b: dup
      // 00c: bipush 1
      // 00d: aaload
      // 00e: checkcast a/CPq
      // 011: astore 1
      // 012: pop
      // 013: getstatic a/C0X.a J
      // 016: lload 2
      // 017: lxor
      // 018: lstore 2
      // 019: lload 2
      // 01a: dup2
      // 01b: ldc2_w 18168136286732
      // 01e: lxor
      // 01f: lstore 4
      // 021: dup2
      // 022: ldc2_w 20885121084224
      // 025: lxor
      // 026: lstore 6
      // 028: dup2
      // 029: ldc2_w 138486087817837
      // 02c: lxor
      // 02d: lstore 8
      // 02f: pop2
      // 030: ldc2_w 2154091805555588834
      // 033: lload 2
      // 034: invokedynamic f (JJ)[La/AY; bsm=a/C0X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 039: aload 1
      // 03a: lload 8
      // 03c: bipush 2
      // 03d: anewarray 112
      // 040: dup_x2
      // 041: dup_x2
      // 042: pop
      // 043: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 046: bipush 1
      // 047: swap
      // 048: aastore
      // 049: dup_x1
      // 04a: swap
      // 04b: bipush 0
      // 04c: swap
      // 04d: aastore
      // 04e: invokestatic a/C0X.b ([Ljava/lang/Object;)Ljava/nio/ByteBuffer;
      // 051: astore 11
      // 053: aload 11
      // 055: invokevirtual java/nio/ByteBuffer.remaining ()I
      // 058: istore 12
      // 05a: invokestatic com/mojang/blaze3d/systems/RenderSystem.getDevice ()Lcom/mojang/blaze3d/systems/GpuDevice;
      // 05d: lload 6
      // 05f: invokedynamic get (J)Ljava/util/function/Supplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, a/C0X.lambda$upload$0 (J)Ljava/lang/String;, ()Ljava/lang/String; ]
      // 064: sipush 11308
      // 067: ldc2_w 5084003486147843010
      // 06a: lload 2
      // 06b: lxor
      // 06c: invokedynamic s (IJ)I bsm=a/C0X.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 071: aload 11
      // 073: invokevirtual com/mojang/blaze3d/systems/GpuDevice.createBuffer (Ljava/util/function/Supplier;ILjava/nio/ByteBuffer;)Lcom/mojang/blaze3d/buffers/GpuBuffer;
      // 076: astore 13
      // 078: astore 10
      // 07a: aload 1
      // 07b: invokevirtual a/CPq.e ()[I
      // 07e: astore 14
      // 080: aload 1
      // 081: invokevirtual a/CPq.Z ()La/GP;
      // 084: getstatic a/GP.E La/GP;
      // 087: if_acmpne 098
      // 08a: bipush 1
      // 08b: goto 099
      // 08e: ldc2_w 2153904005608587977
      // 091: lload 2
      // 092: invokedynamic f (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 097: athrow
      // 098: bipush 0
      // 099: istore 15
      // 09b: aload 14
      // 09d: arraylength
      // 09e: iload 15
      // 0a0: aload 10
      // 0a2: ifnull 0b6
      // 0a5: ifeq 0b9
      // 0a8: goto 0b5
      // 0ab: ldc2_w 2153904005608587977
      // 0ae: lload 2
      // 0af: invokedynamic f (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b4: athrow
      // 0b5: bipush 2
      // 0b6: goto 0ba
      // 0b9: bipush 4
      // 0ba: imul
      // 0bb: invokestatic java/nio/ByteBuffer.allocateDirect (I)Ljava/nio/ByteBuffer;
      // 0be: invokestatic java/nio/ByteOrder.nativeOrder ()Ljava/nio/ByteOrder;
      // 0c1: invokevirtual java/nio/ByteBuffer.order (Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;
      // 0c4: astore 16
      // 0c6: aload 14
      // 0c8: astore 17
      // 0ca: aload 17
      // 0cc: arraylength
      // 0cd: istore 18
      // 0cf: bipush 0
      // 0d0: istore 19
      // 0d2: iload 19
      // 0d4: iload 18
      // 0d6: if_icmpge 153
      // 0d9: aload 17
      // 0db: iload 19
      // 0dd: iaload
      // 0de: istore 20
      // 0e0: aload 10
      // 0e2: lload 2
      // 0e3: lconst_1
      // 0e4: lcmp
      // 0e5: ifle 0ed
      // 0e8: ifnull 15f
      // 0eb: aload 10
      // 0ed: lload 2
      // 0ee: lconst_0
      // 0ef: lcmp
      // 0f0: iflt 12d
      // 0f3: ifnull 12b
      // 0f6: goto 103
      // 0f9: ldc2_w 2153904005608587977
      // 0fc: lload 2
      // 0fd: invokedynamic f (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 102: athrow
      // 103: iload 15
      // 105: ifeq 136
      // 108: goto 115
      // 10b: ldc2_w 2153904005608587977
      // 10e: lload 2
      // 10f: invokedynamic f (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 114: athrow
      // 115: aload 16
      // 117: iload 20
      // 119: i2s
      // 11a: invokevirtual java/nio/ByteBuffer.putShort (S)Ljava/nio/ByteBuffer;
      // 11d: pop
      // 11e: goto 12b
      // 121: ldc2_w 2153904005608587977
      // 124: lload 2
      // 125: invokedynamic f (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12a: athrow
      // 12b: aload 10
      // 12d: lload 2
      // 12e: lconst_0
      // 12f: lcmp
      // 130: iflt 150
      // 133: ifnonnull 14b
      // 136: aload 16
      // 138: iload 20
      // 13a: invokevirtual java/nio/ByteBuffer.putInt (I)Ljava/nio/ByteBuffer;
      // 13d: pop
      // 13e: goto 14b
      // 141: ldc2_w 2153904005608587977
      // 144: lload 2
      // 145: invokedynamic f (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14a: athrow
      // 14b: iinc 19 1
      // 14e: aload 10
      // 150: ifnonnull 0d2
      // 153: lload 2
      // 154: lconst_0
      // 155: lcmp
      // 156: iflt 15f
      // 159: aload 16
      // 15b: invokevirtual java/nio/ByteBuffer.flip ()Ljava/nio/ByteBuffer;
      // 15e: pop
      // 15f: invokestatic com/mojang/blaze3d/systems/RenderSystem.getDevice ()Lcom/mojang/blaze3d/systems/GpuDevice;
      // 162: lload 4
      // 164: invokedynamic get (J)Ljava/util/function/Supplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, a/C0X.lambda$upload$1 (J)Ljava/lang/String;, ()Ljava/lang/String; ]
      // 169: sipush 841
      // 16c: ldc2_w 2162915186660097190
      // 16f: lload 2
      // 170: lxor
      // 171: invokedynamic s (IJ)I bsm=a/C0X.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 176: aload 16
      // 178: invokevirtual com/mojang/blaze3d/systems/GpuDevice.createBuffer (Ljava/util/function/Supplier;ILjava/nio/ByteBuffer;)Lcom/mojang/blaze3d/buffers/GpuBuffer;
      // 17b: astore 17
      // 17d: new a/fq
      // 180: dup
      // 181: aload 13
      // 183: iload 12
      // 185: aload 17
      // 187: iload 15
      // 189: ifeq 19c
      // 18c: getstatic com/mojang/blaze3d/IndexType.SHORT Lcom/mojang/blaze3d/IndexType;
      // 18f: goto 19f
      // 192: ldc2_w 2153904005608587977
      // 195: lload 2
      // 196: invokedynamic f (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19b: athrow
      // 19c: getstatic com/mojang/blaze3d/IndexType.INT Lcom/mojang/blaze3d/IndexType;
      // 19f: aload 14
      // 1a1: arraylength
      // 1a2: invokespecial a/fq.<init> (Lcom/mojang/blaze3d/buffers/GpuBuffer;ILcom/mojang/blaze3d/buffers/GpuBuffer;Lcom/mojang/blaze3d/IndexType;I)V
      // 1a5: areturn
      // try (70 -> 76): 76 java/lang/IllegalArgumentException
      // try (82 -> 88): 89 java/lang/IllegalArgumentException
      // try (115 -> 127): 128 java/lang/IllegalArgumentException
      // try (121 -> 134): 135 java/lang/IllegalArgumentException
      // try (132 -> 144): 145 java/lang/IllegalArgumentException
      // try (149 -> 159): 160 java/lang/IllegalArgumentException
      // try (185 -> 194): 194 java/lang/IllegalArgumentException
   }

   private static ByteBuffer b(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 0
      // 001: dup
      // 002: bipush 0
      // 003: aaload
      // 004: checkcast a/CPq
      // 007: astore 3
      // 008: dup
      // 009: bipush 1
      // 00a: aaload
      // 00b: checkcast java/lang/Long
      // 00e: invokevirtual java/lang/Long.longValue ()J
      // 011: lstore 1
      // 012: pop
      // 013: getstatic a/C0X.a J
      // 016: lload 1
      // 017: lxor
      // 018: lstore 1
      // 019: aload 3
      // 01a: invokevirtual a/CPq.D ()I
      // 01d: istore 5
      // 01f: ldc2_w 936916995837488646
      // 022: lload 1
      // 023: invokedynamic f (JJ)[La/AY; bsm=a/C0X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 028: aload 3
      // 029: invokevirtual a/CPq.Y ()[F
      // 02c: astore 6
      // 02e: aload 3
      // 02f: invokevirtual a/CPq.h ()[F
      // 032: astore 7
      // 034: astore 4
      // 036: aload 3
      // 037: invokevirtual a/CPq.G ()[F
      // 03a: astore 8
      // 03c: iload 5
      // 03e: getstatic a/C0X.C I
      // 041: imul
      // 042: invokestatic java/nio/ByteBuffer.allocateDirect (I)Ljava/nio/ByteBuffer;
      // 045: invokestatic java/nio/ByteOrder.nativeOrder ()Ljava/nio/ByteOrder;
      // 048: invokevirtual java/nio/ByteBuffer.order (Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;
      // 04b: astore 9
      // 04d: bipush 0
      // 04e: istore 10
      // 050: iload 10
      // 052: iload 5
      // 054: if_icmpge 1b2
      // 057: aload 9
      // 059: lconst_1
      // 05a: lload 1
      // 05b: lcmp
      // 05c: ifgt 1c0
      // 05f: aload 6
      // 061: iload 10
      // 063: bipush 3
      // 064: imul
      // 065: faload
      // 066: invokevirtual java/nio/ByteBuffer.putFloat (F)Ljava/nio/ByteBuffer;
      // 069: pop
      // 06a: aload 4
      // 06c: ifnull 1be
      // 06f: aload 9
      // 071: aload 4
      // 073: ifnull 102
      // 076: goto 083
      // 079: ldc2_w 936874450643866157
      // 07c: lload 1
      // 07d: invokedynamic f (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 082: athrow
      // 083: aload 6
      // 085: iload 10
      // 087: bipush 3
      // 088: imul
      // 089: bipush 1
      // 08a: iadd
      // 08b: faload
      // 08c: invokevirtual java/nio/ByteBuffer.putFloat (F)Ljava/nio/ByteBuffer;
      // 08f: pop
      // 090: aload 9
      // 092: aload 6
      // 094: iload 10
      // 096: bipush 3
      // 097: imul
      // 098: bipush 2
      // 099: iadd
      // 09a: faload
      // 09b: lload 1
      // 09c: lconst_1
      // 09d: lcmp
      // 09e: ifle 0f2
      // 0a1: invokevirtual java/nio/ByteBuffer.putFloat (F)Ljava/nio/ByteBuffer;
      // 0a4: pop
      // 0a5: aload 7
      // 0a7: ifnull 0eb
      // 0aa: goto 0b7
      // 0ad: ldc2_w 936874450643866157
      // 0b0: lload 1
      // 0b1: invokedynamic f (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b6: athrow
      // 0b7: aload 9
      // 0b9: aload 7
      // 0bb: iload 10
      // 0bd: bipush 2
      // 0be: imul
      // 0bf: faload
      // 0c0: invokevirtual java/nio/ByteBuffer.putFloat (F)Ljava/nio/ByteBuffer;
      // 0c3: pop
      // 0c4: lload 1
      // 0c5: lconst_1
      // 0c6: lcmp
      // 0c7: iflt 103
      // 0ca: aload 4
      // 0cc: aload 9
      // 0ce: aload 7
      // 0d0: iload 10
      // 0d2: bipush 2
      // 0d3: imul
      // 0d4: bipush 1
      // 0d5: iadd
      // 0d6: faload
      // 0d7: invokevirtual java/nio/ByteBuffer.putFloat (F)Ljava/nio/ByteBuffer;
      // 0da: pop
      // 0db: ifnonnull 103
      // 0de: goto 0eb
      // 0e1: ldc2_w 936874450643866157
      // 0e4: lload 1
      // 0e5: invokedynamic f (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ea: athrow
      // 0eb: aload 9
      // 0ed: fconst_0
      // 0ee: invokevirtual java/nio/ByteBuffer.putFloat (F)Ljava/nio/ByteBuffer;
      // 0f1: fconst_0
      // 0f2: invokevirtual java/nio/ByteBuffer.putFloat (F)Ljava/nio/ByteBuffer;
      // 0f5: goto 102
      // 0f8: ldc2_w 936874450643866157
      // 0fb: lload 1
      // 0fc: invokedynamic f (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 101: athrow
      // 102: pop
      // 103: aload 8
      // 105: ifnull 196
      // 108: aload 9
      // 10a: aload 8
      // 10c: iload 10
      // 10e: bipush 4
      // 10f: imul
      // 110: faload
      // 111: bipush 1
      // 112: anewarray 112
      // 115: dup_x1
      // 116: swap
      // 117: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 11a: bipush 0
      // 11b: swap
      // 11c: aastore
      // 11d: invokestatic a/C0X.T ([Ljava/lang/Object;)B
      // 120: invokevirtual java/nio/ByteBuffer.put (B)Ljava/nio/ByteBuffer;
      // 123: pop
      // 124: lconst_0
      // 125: lload 1
      // 126: lcmp
      // 127: ifge 1ad
      // 12a: aload 4
      // 12c: aload 9
      // 12e: aload 8
      // 130: iload 10
      // 132: bipush 4
      // 133: imul
      // 134: bipush 1
      // 135: iadd
      // 136: faload
      // 137: bipush 1
      // 138: anewarray 112
      // 13b: dup_x1
      // 13c: swap
      // 13d: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 140: bipush 0
      // 141: swap
      // 142: aastore
      // 143: invokestatic a/C0X.T ([Ljava/lang/Object;)B
      // 146: invokevirtual java/nio/ByteBuffer.put (B)Ljava/nio/ByteBuffer;
      // 149: pop
      // 14a: aload 9
      // 14c: aload 8
      // 14e: iload 10
      // 150: bipush 4
      // 151: imul
      // 152: bipush 2
      // 153: iadd
      // 154: faload
      // 155: bipush 1
      // 156: anewarray 112
      // 159: dup_x1
      // 15a: swap
      // 15b: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 15e: bipush 0
      // 15f: swap
      // 160: aastore
      // 161: invokestatic a/C0X.T ([Ljava/lang/Object;)B
      // 164: invokevirtual java/nio/ByteBuffer.put (B)Ljava/nio/ByteBuffer;
      // 167: pop
      // 168: aload 9
      // 16a: aload 8
      // 16c: iload 10
      // 16e: bipush 4
      // 16f: imul
      // 170: bipush 3
      // 171: iadd
      // 172: faload
      // 173: bipush 1
      // 174: anewarray 112
      // 177: dup_x1
      // 178: swap
      // 179: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 17c: bipush 0
      // 17d: swap
      // 17e: aastore
      // 17f: invokestatic a/C0X.T ([Ljava/lang/Object;)B
      // 182: invokevirtual java/nio/ByteBuffer.put (B)Ljava/nio/ByteBuffer;
      // 185: pop
      // 186: ifnonnull 1aa
      // 189: goto 196
      // 18c: ldc2_w 936874450643866157
      // 18f: lload 1
      // 190: invokedynamic f (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 195: athrow
      // 196: aload 9
      // 198: bipush -1
      // 199: invokevirtual java/nio/ByteBuffer.putInt (I)Ljava/nio/ByteBuffer;
      // 19c: pop
      // 19d: goto 1aa
      // 1a0: ldc2_w 936874450643866157
      // 1a3: lload 1
      // 1a4: invokedynamic f (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a9: athrow
      // 1aa: iinc 10 1
      // 1ad: aload 4
      // 1af: ifnonnull 050
      // 1b2: lload 1
      // 1b3: lconst_0
      // 1b4: lcmp
      // 1b5: ifle 06a
      // 1b8: aload 9
      // 1ba: invokevirtual java/nio/ByteBuffer.flip ()Ljava/nio/ByteBuffer;
      // 1bd: pop
      // 1be: aload 9
      // 1c0: areturn
      // try (45 -> 62): 63 java/lang/IllegalArgumentException
      // try (59 -> 92): 93 java/lang/IllegalArgumentException
      // try (67 -> 121): 122 java/lang/IllegalArgumentException
      // try (97 -> 131): 132 java/lang/IllegalArgumentException
      // try (137 -> 219): 220 java/lang/IllegalArgumentException
      // try (139 -> 228): 229 java/lang/IllegalArgumentException
   }

   private static byte T(Object[] var0) {
      return (byte)Math.round(Math.clamp((Float)var0[0], 0.0F, 1.0F) * 255.0F);
   }

   public static void h() {
      long var0 = a ^ 118437684536096L;
      long var2 = var0 ^ 61029025273148L;
      AY[] var10000 = c<"f">(7613584842454796974L, var0);
      Iterator var5 = I.values().iterator();
      AY[] var4 = var10000;

      while (true) {
         if (var5.hasNext()) {
            fq var6 = (fq)var5.next();

            try {
               if (var4 == null) {
                  break;
               }

               J(new Object[]{var2, var6});
               if (var4 != null) {
                  continue;
               }
            } catch (IllegalArgumentException var7) {
               throw c<"f">(var7, 7613344245553706629L, var0);
            }
         }

         I.clear();
         break;
      }
   }

   static {
      long var20 = a ^ 12164917009967L;
      a();
      Cipher var11;
      Cipher var10000 = var11 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)(var20 << var12 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var18 = new String[3];
      int var16 = 0;
      String var15 = "kã¶xyï\u0090\u0097x¿]ñ8³\u001a\u0085é\u0019^\u0002i,§°HýÚê\u001ec; X\u0086çr?{äÛ(Ä¥,a9gb»¬ÁÃ¾\u000e\u0080A\u0016üOJ\u0004O\u001d\fùZ±3\u0015\u001dùR`â èæÿ\u0091*\u00028¥e\u001f$\fµ¼w%Î\u0006\u0090ò¼TM\u001d\u001a\u0005\u0086Ù\u00001ÎÈ\u0013fb'¡\u0004íµ\u000fð-GN)\u0083îPE¨?=¸6±pàfÇ9AP";
      int var17 = "kã¶xyï\u0090\u0097x¿]ñ8³\u001a\u0085é\u0019^\u0002i,§°HýÚê\u001ec; X\u0086çr?{äÛ(Ä¥,a9gb»¬ÁÃ¾\u000e\u0080A\u0016üOJ\u0004O\u001d\fùZ±3\u0015\u001dùR`â èæÿ\u0091*\u00028¥e\u001f$\fµ¼w%Î\u0006\u0090ò¼TM\u001d\u001a\u0005\u0086Ù\u00001ÎÈ\u0013fb'¡\u0004íµ\u000fð-GN)\u0083îPE¨?=¸6±pàfÇ9AP"
         .length();
      char var14 = '(';
      int var13 = -1;

      while (true) {
         byte[] var19 = var11.doFinal(var15.substring(++var13, var13 + var14).getBytes("ISO-8859-1"));
         String var27 = a(var19).intern();
         int var10001 = -1;
         var18[var16++] = var27;
         if ((var13 += var14) >= var17) {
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
            long[] var6 = new long[3];
            int var3 = 0;
            String var4 = "z\u0006\u001aù\u0007\u0098oÉ§!£\u0015®3\u0089\u009b¨\u0083o¢öùó ";
            int var5 = "z\u0006\u001aù\u0007\u0098oÉ§!£\u0015®3\u0089\u009b¨\u0083o¢öùó ".length();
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
               byte var31 = -1;
               var6[var10001] = var10004;
            } while (var2 < var5);

            e = var6;
            f = new ConcurrentHashMap();
            l = b<"s">(3587, var20 ^ 5385441184382630061L);
            C = DefaultVertexFormat.POSITION_TEX_COLOR.getVertexSize();
            I = new Ny(b<"s">(841, 2162971670910252517L ^ var20), 0.75F, true);
            return;
         }

         var14 = var15.charAt(var13);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 101;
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
         throw new RuntimeException("a/C0X", var11);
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
         throw new RuntimeException("a/C0X" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 8714;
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
         throw new RuntimeException("a/C0X", var15);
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
         throw new RuntimeException("a/C0X" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 30;
         case 1 -> 44;
         case 2 -> 37;
         case 3 -> 7;
         case 4 -> 53;
         case 5 -> 50;
         case 6 -> 46;
         case 7 -> 32;
         case 8 -> 26;
         case 9 -> 10;
         case 10 -> 24;
         case 11 -> 36;
         case 12 -> 49;
         case 13 -> 41;
         case 14 -> 28;
         case 15 -> 18;
         case 16 -> 62;
         case 17 -> 38;
         case 18 -> 57;
         case 19 -> 11;
         case 20 -> 19;
         case 21 -> 9;
         case 22 -> 27;
         case 23 -> 20;
         case 24 -> 25;
         case 25 -> 16;
         case 26 -> 14;
         case 27 -> 40;
         case 28 -> 54;
         case 29 -> 58;
         case 30 -> 43;
         case 31 -> 4;
         case 32 -> 6;
         case 33 -> 35;
         case 34 -> 5;
         case 35 -> 56;
         case 36 -> 34;
         case 37 -> 12;
         case 38 -> 22;
         case 39 -> 23;
         case 40 -> 15;
         case 41 -> 45;
         case 42 -> 21;
         case 43 -> 31;
         case 44 -> 63;
         case 45 -> 13;
         case 46 -> 17;
         case 47 -> 51;
         case 48 -> 29;
         case 49 -> 60;
         case 50 -> 3;
         case 51 -> 61;
         case 52 -> 0;
         case 53 -> 59;
         case 54 -> 55;
         case 55 -> 2;
         case 56 -> 33;
         case 57 -> 39;
         case 58 -> 52;
         case 59 -> 47;
         case 60 -> 8;
         case 61 -> 48;
         case 62 -> 42;
         default -> 1;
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
      h[0] = "1)>m{";
      h[1] = ",9\u001c}\u001e\u0017'6\r2y\u0017*=\r}\\:4?\u001fqU\u00152\u001d\u0012\u007fU\u000b21\u0005r";
      h[2] = "\\H/\u0011";
      h[3] = "zQ_\u0001\u0015~\u001a";
      h[4] = "\\#^\u0010O\u0007W,O_.\t\\'K\u0005";
      h[5] = "\\w\"ZR\u007fZ,`fB\u0019Y)c[Bt\u0011*7\u0014+ \\,g\u000fFh_x(f";
      h[6] = "\u001b0|\u001f6=\u001bh \u0018\u000f\u001b\"m5\u001du&A7/\u000fw@";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = h[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(i[var4], false, C0X.class.getClassLoader());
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
            var12 = b(302775794240288L, 0L);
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
            var23 = b(302775794240288L, 0L);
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
            var23 = b(302775794240288L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'U' && var8 != 'V' && var8 != 194 && var8 != 'k') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)h[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 209) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'f') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)h[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'U') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'V') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 194) {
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
         throw new RuntimeException("a/C0X" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
