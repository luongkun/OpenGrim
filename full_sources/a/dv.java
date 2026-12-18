package a;

import com.mojang.blaze3d.pipeline.BindGroupLayout;
import com.mojang.blaze3d.systems.RenderPass;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;
import java.util.function.Consumer;
import native.Loader;
import net.minecraft.resources.Identifier;
import org.jspecify.annotations.Nullable;

public class dv implements AutoCloseable {
   private final Identifier O;
   private final Identifier s;
   private final String R;
   private final String I;
   private final @Nullable H7 A;
   private final @Nullable H7 i;
   private final RE x;
   private final BindGroupLayout C;
   private boolean F;
   private static boolean g;
   private static long a;
   private static String[] b;
   private static ConcurrentMap c;
   private static Map d;
   private static long e;
   private static Object[] f;
   private static String[] h;

   dv(String param1, s0 param2, s0 param3, long param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/dv.a J
      // 003: lload 4
      // 005: lxor
      // 006: lstore 4
      // 008: lload 4
      // 00a: dup2
      // 00b: ldc2_w 3821628127236
      // 00e: lxor
      // 00f: lstore 6
      // 011: pop2
      // 012: ldc2_w -7579113193246604328
      // 015: lload 4
      // 017: invokedynamic S (JJ)Z bsm=a/dv.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01c: aload 0
      // 01d: invokespecial java/lang/Object.<init> ()V
      // 020: istore 8
      // 022: aload 0
      // 023: aload 2
      // 024: invokevirtual a/s0.oG ()Lnet/minecraft/resources/Identifier;
      // 027: putfield a/dv.O Lnet/minecraft/resources/Identifier;
      // 02a: aload 0
      // 02b: aload 3
      // 02c: invokevirtual a/s0.oG ()Lnet/minecraft/resources/Identifier;
      // 02f: putfield a/dv.s Lnet/minecraft/resources/Identifier;
      // 032: new a/yo
      // 035: dup
      // 036: aload 2
      // 037: invokevirtual a/s0.DO ()Ljava/util/List;
      // 03a: invokespecial a/yo.<init> (Ljava/util/List;)V
      // 03d: astore 9
      // 03f: new a/yo
      // 042: dup
      // 043: aload 3
      // 044: invokevirtual a/s0.DO ()Ljava/util/List;
      // 047: invokespecial a/yo.<init> (Ljava/util/List;)V
      // 04a: astore 10
      // 04c: aload 0
      // 04d: aload 2
      // 04e: invokevirtual a/s0.pT ()Ljava/lang/String;
      // 051: putfield a/dv.R Ljava/lang/String;
      // 054: aload 0
      // 055: aload 3
      // 056: invokevirtual a/s0.pT ()Ljava/lang/String;
      // 059: putfield a/dv.I Ljava/lang/String;
      // 05c: aload 0
      // 05d: aload 1
      // 05e: sipush 21896
      // 061: ldc2_w 3895181079912272784
      // 064: lload 4
      // 066: lxor
      // 067: invokedynamic v (IJ)Ljava/lang/String; bsm=a/dv.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06c: lload 6
      // 06e: aload 9
      // 070: bipush 4
      // 071: anewarray 4
      // 074: dup_x1
      // 075: swap
      // 076: bipush 3
      // 077: swap
      // 078: aastore
      // 079: dup_x2
      // 07a: dup_x2
      // 07b: pop
      // 07c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 07f: bipush 2
      // 080: swap
      // 081: aastore
      // 082: dup_x1
      // 083: swap
      // 084: bipush 1
      // 085: swap
      // 086: aastore
      // 087: dup_x1
      // 088: swap
      // 089: bipush 0
      // 08a: swap
      // 08b: aastore
      // 08c: invokestatic a/dv.U ([Ljava/lang/Object;)La/H7;
      // 08f: putfield a/dv.A La/H7;
      // 092: aload 0
      // 093: aload 1
      // 094: sipush 31437
      // 097: ldc2_w 6498963402580098262
      // 09a: lload 4
      // 09c: lxor
      // 09d: invokedynamic v (IJ)Ljava/lang/String; bsm=a/dv.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a2: lload 6
      // 0a4: aload 10
      // 0a6: bipush 4
      // 0a7: anewarray 4
      // 0aa: dup_x1
      // 0ab: swap
      // 0ac: bipush 3
      // 0ad: swap
      // 0ae: aastore
      // 0af: dup_x2
      // 0b0: dup_x2
      // 0b1: pop
      // 0b2: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0b5: bipush 2
      // 0b6: swap
      // 0b7: aastore
      // 0b8: dup_x1
      // 0b9: swap
      // 0ba: bipush 1
      // 0bb: swap
      // 0bc: aastore
      // 0bd: dup_x1
      // 0be: swap
      // 0bf: bipush 0
      // 0c0: swap
      // 0c1: aastore
      // 0c2: invokestatic a/dv.U ([Ljava/lang/Object;)La/H7;
      // 0c5: putfield a/dv.i La/H7;
      // 0c8: aload 0
      // 0c9: new a/RE
      // 0cc: dup
      // 0cd: aload 9
      // 0cf: aload 0
      // 0d0: getfield a/dv.A La/H7;
      // 0d3: ifnonnull 0e5
      // 0d6: aconst_null
      // 0d7: goto 0f3
      // 0da: ldc2_w -7579057478718192331
      // 0dd: lload 4
      // 0df: invokedynamic S (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/dv.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e4: athrow
      // 0e5: aload 0
      // 0e6: getfield a/dv.A La/H7;
      // 0e9: ldc2_w -7579463497559696673
      // 0ec: lload 4
      // 0ee: invokedynamic í (Ljava/lang/Object;JJ)La/LY; bsm=a/dv.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f3: aload 10
      // 0f5: aload 0
      // 0f6: getfield a/dv.i La/H7;
      // 0f9: ifnonnull 100
      // 0fc: aconst_null
      // 0fd: goto 10e
      // 100: aload 0
      // 101: getfield a/dv.i La/H7;
      // 104: ldc2_w -7579463497559696673
      // 107: lload 4
      // 109: invokedynamic í (Ljava/lang/Object;JJ)La/LY; bsm=a/dv.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10e: invokespecial a/RE.<init> (La/yo;La/LY;La/yo;La/LY;)V
      // 111: putfield a/dv.x La/RE;
      // 114: invokestatic com/mojang/blaze3d/pipeline/BindGroupLayout.builder ()Lcom/mojang/blaze3d/pipeline/BindGroupLayout$Builder;
      // 117: astore 11
      // 119: aload 9
      // 11b: lload 4
      // 11d: lconst_0
      // 11e: lcmp
      // 11f: ifle 15f
      // 122: iload 8
      // 124: ifeq 15f
      // 127: ldc2_w -7577397518811433055
      // 12a: lload 4
      // 12c: invokedynamic Ú (Ljava/lang/Object;JJ)Z bsm=a/dv.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 131: ifne 15d
      // 134: goto 142
      // 137: ldc2_w -7579057478718192331
      // 13a: lload 4
      // 13c: invokedynamic S (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/dv.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 141: athrow
      // 142: aload 11
      // 144: aload 0
      // 145: getfield a/dv.R Ljava/lang/String;
      // 148: getstatic com/mojang/blaze3d/shaders/UniformType.UNIFORM_BUFFER Lcom/mojang/blaze3d/shaders/UniformType;
      // 14b: invokevirtual com/mojang/blaze3d/pipeline/BindGroupLayout$Builder.withUniform (Ljava/lang/String;Lcom/mojang/blaze3d/shaders/UniformType;)Lcom/mojang/blaze3d/pipeline/BindGroupLayout$Builder;
      // 14e: pop
      // 14f: goto 15d
      // 152: ldc2_w -7579057478718192331
      // 155: lload 4
      // 157: invokedynamic S (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/dv.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15c: athrow
      // 15d: aload 10
      // 15f: ldc2_w -7577397518811433055
      // 162: lload 4
      // 164: invokedynamic Ú (Ljava/lang/Object;JJ)Z bsm=a/dv.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 169: lload 4
      // 16b: lconst_0
      // 16c: lcmp
      // 16d: iflt 19f
      // 170: iload 8
      // 172: ifeq 19f
      // 175: ifne 1c8
      // 178: goto 186
      // 17b: ldc2_w -7579057478718192331
      // 17e: lload 4
      // 180: invokedynamic S (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/dv.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 185: athrow
      // 186: aload 0
      // 187: getfield a/dv.I Ljava/lang/String;
      // 18a: aload 0
      // 18b: getfield a/dv.R Ljava/lang/String;
      // 18e: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 191: goto 19f
      // 194: ldc2_w -7579057478718192331
      // 197: lload 4
      // 199: invokedynamic S (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/dv.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19e: athrow
      // 19f: ifeq 1bb
      // 1a2: new java/lang/IllegalArgumentException
      // 1a5: dup
      // 1a6: aload 0
      // 1a7: getfield a/dv.I Ljava/lang/String;
      // 1aa: pop
      // 1ab: aconst_null
      // 1ac: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 1af: athrow
      // 1b0: ldc2_w -7579057478718192331
      // 1b3: lload 4
      // 1b5: invokedynamic S (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/dv.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ba: athrow
      // 1bb: aload 11
      // 1bd: aload 0
      // 1be: getfield a/dv.I Ljava/lang/String;
      // 1c1: getstatic com/mojang/blaze3d/shaders/UniformType.UNIFORM_BUFFER Lcom/mojang/blaze3d/shaders/UniformType;
      // 1c4: invokevirtual com/mojang/blaze3d/pipeline/BindGroupLayout$Builder.withUniform (Ljava/lang/String;Lcom/mojang/blaze3d/shaders/UniformType;)Lcom/mojang/blaze3d/pipeline/BindGroupLayout$Builder;
      // 1c7: pop
      // 1c8: aload 0
      // 1c9: aload 9
      // 1cb: lconst_1
      // 1cc: lload 4
      // 1ce: lcmp
      // 1cf: ifge 202
      // 1d2: iload 8
      // 1d4: ifeq 202
      // 1d7: ldc2_w -7577397518811433055
      // 1da: lload 4
      // 1dc: invokedynamic Ú (Ljava/lang/Object;JJ)Z bsm=a/dv.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e1: ifeq 21e
      // 1e4: goto 1f2
      // 1e7: ldc2_w -7579057478718192331
      // 1ea: lload 4
      // 1ec: invokedynamic S (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/dv.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f1: athrow
      // 1f2: aload 10
      // 1f4: goto 202
      // 1f7: ldc2_w -7579057478718192331
      // 1fa: lload 4
      // 1fc: invokedynamic S (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/dv.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 201: athrow
      // 202: ldc2_w -7577397518811433055
      // 205: lload 4
      // 207: invokedynamic Ú (Ljava/lang/Object;JJ)Z bsm=a/dv.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20c: ifeq 21e
      // 20f: aconst_null
      // 210: goto 223
      // 213: ldc2_w -7579057478718192331
      // 216: lload 4
      // 218: invokedynamic S (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/dv.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21d: athrow
      // 21e: aload 11
      // 220: invokevirtual com/mojang/blaze3d/pipeline/BindGroupLayout$Builder.build ()Lcom/mojang/blaze3d/pipeline/BindGroupLayout;
      // 223: putfield a/dv.C Lcom/mojang/blaze3d/pipeline/BindGroupLayout;
      // 226: iload 8
      // 228: lload 4
      // 22a: lconst_1
      // 22b: lcmp
      // 22c: ifle 23c
      // 22f: ifne 267
      // 232: ldc2_w -7578970700083192970
      // 235: lload 4
      // 237: invokedynamic S (JJ)Z bsm=a/dv.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23c: ifeq 25c
      // 23f: goto 24d
      // 242: ldc2_w -7579057478718192331
      // 245: lload 4
      // 247: invokedynamic S (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/dv.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24c: athrow
      // 24d: bipush 0
      // 24e: goto 25d
      // 251: ldc2_w -7579057478718192331
      // 254: lload 4
      // 256: invokedynamic S (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/dv.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25b: athrow
      // 25c: bipush 1
      // 25d: ldc2_w -7579496573259141618
      // 260: lload 4
      // 262: invokedynamic S (ZJJ)V bsm=a/dv.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 267: return
      // try (36 -> 123): 123 java/lang/IllegalArgumentException
      // try (147 -> 158): 159 java/lang/IllegalArgumentException
      // try (154 -> 169): 170 java/lang/IllegalArgumentException
      // try (175 -> 185): 186 java/lang/IllegalArgumentException
      // try (184 -> 195): 196 java/lang/IllegalArgumentException
      // try (200 -> 209): 209 java/lang/IllegalArgumentException
      // try (219 -> 231): 232 java/lang/IllegalArgumentException
      // try (227 -> 237): 238 java/lang/IllegalArgumentException
      // try (242 -> 248): 248 java/lang/IllegalArgumentException
      // try (254 -> 265): 266 java/lang/IllegalArgumentException
      // try (261 -> 272): 272 java/lang/IllegalArgumentException
   }

   public native Identifier R();

   public native Identifier l();

   public native BindGroupLayout o();

   public void E(RenderPass param1, Consumer<RE> param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/dv.a J
      // 003: ldc2_w 80488109033184
      // 006: lxor
      // 007: lstore 3
      // 008: lload 3
      // 009: dup2
      // 00a: ldc2_w 61296201434216
      // 00d: lxor
      // 00e: lstore 5
      // 010: dup2
      // 011: ldc2_w 99500805685458
      // 014: lxor
      // 015: lstore 7
      // 017: pop2
      // 018: ldc2_w -816809965056976789
      // 01b: lload 3
      // 01c: invokedynamic S (JJ)Z bsm=a/dv.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 021: istore 9
      // 023: aload 0
      // 024: iload 9
      // 026: ifne 07e
      // 029: getfield a/dv.A La/H7;
      // 02c: ifnonnull 07d
      // 02f: goto 03c
      // 032: ldc2_w -816586323780868274
      // 035: lload 3
      // 036: invokedynamic S (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/dv.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03b: athrow
      // 03c: aload 0
      // 03d: iload 9
      // 03f: ifne 07e
      // 042: goto 04f
      // 045: ldc2_w -816586323780868274
      // 048: lload 3
      // 049: invokedynamic S (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/dv.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04e: athrow
      // 04f: getfield a/dv.i La/H7;
      // 052: ifnonnull 07d
      // 055: goto 062
      // 058: ldc2_w -816586323780868274
      // 05b: lload 3
      // 05c: invokedynamic S (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/dv.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 061: athrow
      // 062: new java/lang/IllegalStateException
      // 065: dup
      // 066: aload 0
      // 067: getfield a/dv.s Lnet/minecraft/resources/Identifier;
      // 06a: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 06d: pop
      // 06e: aconst_null
      // 06f: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 072: athrow
      // 073: ldc2_w -816586323780868274
      // 076: lload 3
      // 077: invokedynamic S (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/dv.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07c: athrow
      // 07d: aload 0
      // 07e: iload 9
      // 080: ifne 0c0
      // 083: getfield a/dv.A La/H7;
      // 086: ifnull 0bf
      // 089: goto 096
      // 08c: ldc2_w -816586323780868274
      // 08f: lload 3
      // 090: invokedynamic S (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/dv.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 095: athrow
      // 096: aload 0
      // 097: getfield a/dv.A La/H7;
      // 09a: lload 7
      // 09c: bipush 1
      // 09d: anewarray 4
      // 0a0: dup_x2
      // 0a1: dup_x2
      // 0a2: pop
      // 0a3: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0a6: bipush 0
      // 0a7: swap
      // 0a8: aastore
      // 0a9: ldc2_w -816057015784636725
      // 0ac: lload 3
      // 0ad: invokedynamic Ú (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/dv.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b2: goto 0bf
      // 0b5: ldc2_w -816586323780868274
      // 0b8: lload 3
      // 0b9: invokedynamic S (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/dv.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0be: athrow
      // 0bf: aload 0
      // 0c0: iload 9
      // 0c2: ifne 10c
      // 0c5: getfield a/dv.i La/H7;
      // 0c8: ifnull 101
      // 0cb: goto 0d8
      // 0ce: ldc2_w -816586323780868274
      // 0d1: lload 3
      // 0d2: invokedynamic S (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/dv.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d7: athrow
      // 0d8: aload 0
      // 0d9: getfield a/dv.i La/H7;
      // 0dc: lload 7
      // 0de: bipush 1
      // 0df: anewarray 4
      // 0e2: dup_x2
      // 0e3: dup_x2
      // 0e4: pop
      // 0e5: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0e8: bipush 0
      // 0e9: swap
      // 0ea: aastore
      // 0eb: ldc2_w -816057015784636725
      // 0ee: lload 3
      // 0ef: invokedynamic Ú (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/dv.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f4: goto 101
      // 0f7: ldc2_w -816586323780868274
      // 0fa: lload 3
      // 0fb: invokedynamic S (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/dv.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 100: athrow
      // 101: aload 2
      // 102: aload 0
      // 103: getfield a/dv.x La/RE;
      // 106: invokeinterface java/util/function/Consumer.accept (Ljava/lang/Object;)V 2
      // 10b: aload 0
      // 10c: iload 9
      // 10e: ifne 156
      // 111: getfield a/dv.A La/H7;
      // 114: ifnull 155
      // 117: goto 124
      // 11a: ldc2_w -816586323780868274
      // 11d: lload 3
      // 11e: invokedynamic S (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/dv.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 123: athrow
      // 124: aload 1
      // 125: aload 0
      // 126: getfield a/dv.R Ljava/lang/String;
      // 129: aload 0
      // 12a: getfield a/dv.A La/H7;
      // 12d: lload 5
      // 12f: bipush 1
      // 130: anewarray 4
      // 133: dup_x2
      // 134: dup_x2
      // 135: pop
      // 136: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 139: bipush 0
      // 13a: swap
      // 13b: aastore
      // 13c: ldc2_w -817047548306769319
      // 13f: lload 3
      // 140: invokedynamic Ú (Ljava/lang/Object;Ljava/lang/Object;JJ)Lcom/mojang/blaze3d/buffers/GpuBufferSlice; bsm=a/dv.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 145: invokevirtual com/mojang/blaze3d/systems/RenderPass.setUniform (Ljava/lang/String;Lcom/mojang/blaze3d/buffers/GpuBufferSlice;)V
      // 148: goto 155
      // 14b: ldc2_w -816586323780868274
      // 14e: lload 3
      // 14f: invokedynamic S (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/dv.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 154: athrow
      // 155: aload 0
      // 156: getfield a/dv.i La/H7;
      // 159: ifnull 18d
      // 15c: aload 1
      // 15d: aload 0
      // 15e: getfield a/dv.I Ljava/lang/String;
      // 161: aload 0
      // 162: getfield a/dv.i La/H7;
      // 165: lload 5
      // 167: bipush 1
      // 168: anewarray 4
      // 16b: dup_x2
      // 16c: dup_x2
      // 16d: pop
      // 16e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 171: bipush 0
      // 172: swap
      // 173: aastore
      // 174: ldc2_w -817047548306769319
      // 177: lload 3
      // 178: invokedynamic Ú (Ljava/lang/Object;Ljava/lang/Object;JJ)Lcom/mojang/blaze3d/buffers/GpuBufferSlice; bsm=a/dv.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17d: invokevirtual com/mojang/blaze3d/systems/RenderPass.setUniform (Ljava/lang/String;Lcom/mojang/blaze3d/buffers/GpuBufferSlice;)V
      // 180: goto 18d
      // 183: ldc2_w -816586323780868274
      // 186: lload 3
      // 187: invokedynamic S (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/dv.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18c: athrow
      // 18d: return
      // try (18 -> 23): 24 java/lang/IllegalArgumentException
      // try (21 -> 31): 32 java/lang/IllegalArgumentException
      // try (28 -> 38): 39 java/lang/IllegalArgumentException
      // try (36 -> 52): 52 java/lang/IllegalArgumentException
      // try (57 -> 61): 62 java/lang/IllegalArgumentException
      // try (59 -> 81): 82 java/lang/IllegalArgumentException
      // try (87 -> 91): 92 java/lang/IllegalArgumentException
      // try (89 -> 111): 112 java/lang/IllegalArgumentException
      // try (121 -> 125): 126 java/lang/IllegalArgumentException
      // try (123 -> 149): 150 java/lang/IllegalArgumentException
      // try (155 -> 176): 177 java/lang/IllegalArgumentException
   }

   void q(Object[] param1) {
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
      // 0c: getstatic a/dv.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: ldc2_w -1935798013449719765
      // 15: lload 2
      // 16: invokedynamic S (JJ)Z bsm=a/dv.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: istore 4
      // 1d: aload 0
      // 1e: iload 4
      // 20: ifeq 42
      // 23: getfield a/dv.F Z
      // 26: ifeq 41
      // 29: goto 36
      // 2c: ldc2_w -1935709863197837626
      // 2f: lload 2
      // 30: invokedynamic S (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/dv.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: athrow
      // 36: return
      // 37: ldc2_w -1935709863197837626
      // 3a: lload 2
      // 3b: invokedynamic S (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/dv.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40: athrow
      // 41: aload 0
      // 42: iload 4
      // 44: lload 2
      // 45: lconst_0
      // 46: lcmp
      // 47: iflt 81
      // 4a: ifeq 7f
      // 4d: getfield a/dv.A La/H7;
      // 50: ifnull 7e
      // 53: goto 60
      // 56: ldc2_w -1935709863197837626
      // 59: lload 2
      // 5a: invokedynamic S (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/dv.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f: athrow
      // 60: aload 0
      // 61: getfield a/dv.A La/H7;
      // 64: bipush 0
      // 65: anewarray 4
      // 68: ldc2_w -1935496226103586849
      // 6b: lload 2
      // 6c: invokedynamic Ú (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/dv.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 71: goto 7e
      // 74: ldc2_w -1935709863197837626
      // 77: lload 2
      // 78: invokedynamic S (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/dv.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7d: athrow
      // 7e: aload 0
      // 7f: iload 4
      // 81: ifeq a5
      // 84: getfield a/dv.i La/H7;
      // 87: ifnull b5
      // 8a: goto 97
      // 8d: ldc2_w -1935709863197837626
      // 90: lload 2
      // 91: invokedynamic S (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/dv.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 96: athrow
      // 97: aload 0
      // 98: goto a5
      // 9b: ldc2_w -1935709863197837626
      // 9e: lload 2
      // 9f: invokedynamic S (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/dv.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a4: athrow
      // a5: getfield a/dv.i La/H7;
      // a8: bipush 0
      // a9: anewarray 4
      // ac: ldc2_w -1935496226103586849
      // af: lload 2
      // b0: invokedynamic Ú (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/dv.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b5: return
      // try (16 -> 21): 22 java/lang/IllegalArgumentException
      // try (19 -> 27): 27 java/lang/IllegalArgumentException
      // try (32 -> 40): 41 java/lang/IllegalArgumentException
      // try (38 -> 52): 53 java/lang/IllegalArgumentException
      // try (58 -> 62): 63 java/lang/IllegalArgumentException
      // try (60 -> 68): 69 java/lang/IllegalArgumentException
   }

   @Override
   public native void close();

   private static native @Nullable H7 U(Object[] var0);

   public static void p(boolean var0) {
      g = var0;
   }

   public static boolean k() {
      return g;
   }

   public static boolean I() {
      boolean var0 = k();
      return !var0;
   }

   static {
      Loader.initClass(dv.class);
      _5f5a198a54b850c70b16597b443d97c6();
   }

   private static native IllegalArgumentException a(IllegalArgumentException var0);

   private static native String a(byte[] var0);

   private static native String a(int var0, long var1);

   private static native String a(int var0, long var1, String var3, int var4, long var5);

   private static native Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite a(Lookup var0, String var1, MethodType var2);

   private static native int a(long var0, long var2);

   private static native void a();

   private static native Class b(long var0, long var2);

   private static native Field a(Class var0, String var1, Class var2);

   private static native Field b(Class var0, String var1, Class var2);

   private static native Field c(long var0, long var2);

   private static native Method a(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method b(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method d(long var0, long var2);

   private static native MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6);

   private static native Object a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4);

   private static native CallSite b(Lookup var0, String var1, MethodType var2);

   private static native void _5f5a198a54b850c70b16597b443d97c6();
}
