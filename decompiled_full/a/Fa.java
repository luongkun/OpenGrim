package a;

import com.mojang.blaze3d.PrimitiveTopology;
import com.mojang.blaze3d.pipeline.BindGroupLayout;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.ColorTargetState;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Builder;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.BlendFactor;
import com.mojang.blaze3d.platform.CompareOp;
import com.mojang.blaze3d.vertex.VertexFormat;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.AbstractMap.SimpleImmutableEntry;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.jspecify.annotations.Nullable;

public class Fa {
   private final Builder f;
   private final com.mojang.blaze3d.pipeline.BindGroupLayout.Builder v = BindGroupLayout.builder();
   private Kk R = Kk.V;
   private boolean y;
   private dv N;
   private static final long a = odd.Zr(MethodHandles.lookup().lookupClass());
   private static final String b;
   private static final long c;
   private static final Object[] d = new Object[13];
   private static final String[] e = new String[13];

   private Fa(String var1, Snippet... var2) {
      this.f = RenderPipeline.builder(var2).withLocation(var1);
   }

   public static Fa F(String var0, Snippet... var1) {
      return new Fa(var0, var1);
   }

   public Fa v(VertexFormat var1, PrimitiveTopology var2) {
      this.f.withVertexBinding(0, var1).withPrimitiveTopology(var2);
      return this;
   }

   public Fa a(int var1, VertexFormat var2) {
      this.f.withVertexBinding(var1, var2);
      return this;
   }

   public Fa f(String var1) {
      this.f.withVertexShader(var1);
      return this;
   }

   public Fa F(String var1) {
      this.f.withFragmentShader(var1);
      return this;
   }

   public Fa Q(CPx param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/Fa.a J
      // 003: ldc2_w 25046005121713
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w 94796611696943
      // 00d: lxor
      // 00e: lstore 4
      // 010: dup2
      // 011: ldc2_w 17696507538329
      // 014: lxor
      // 015: lstore 6
      // 017: pop2
      // 018: ldc2_w 5939012606749385868
      // 01b: lload 2
      // 01c: invokedynamic ù (JJ)I bsm=a/Fa.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 021: istore 8
      // 023: aload 0
      // 024: iload 8
      // 026: ifeq 069
      // 029: aload 1
      // 02a: invokevirtual a/CPx.d ()La/Kk;
      // 02d: putfield a/Fa.R La/Kk;
      // 030: aload 1
      // 031: invokevirtual a/CPx.d ()La/Kk;
      // 034: ifnull 05b
      // 037: goto 044
      // 03a: ldc2_w 5938579678994123820
      // 03d: lload 2
      // 03e: invokedynamic ù (Ljava/lang/Object;JJ)Ljava/lang/NumberFormatException; bsm=a/Fa.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 043: athrow
      // 044: aload 1
      // 045: invokevirtual a/CPx.d ()La/Kk;
      // 048: getstatic a/Kk.z La/Kk;
      // 04b: if_acmpne 078
      // 04e: goto 05b
      // 051: ldc2_w 5938579678994123820
      // 054: lload 2
      // 055: invokedynamic ù (Ljava/lang/Object;JJ)Ljava/lang/NumberFormatException; bsm=a/Fa.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05a: athrow
      // 05b: aload 0
      // 05c: goto 069
      // 05f: ldc2_w 5938579678994123820
      // 062: lload 2
      // 063: invokedynamic ù (Ljava/lang/Object;JJ)Ljava/lang/NumberFormatException; bsm=a/Fa.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 068: athrow
      // 069: getfield a/Fa.f Lcom/mojang/blaze3d/pipeline/RenderPipeline$Builder;
      // 06c: getstatic com/mojang/blaze3d/pipeline/ColorTargetState.DEFAULT Lcom/mojang/blaze3d/pipeline/ColorTargetState;
      // 06f: invokevirtual com/mojang/blaze3d/pipeline/RenderPipeline$Builder.withColorTargetState (Lcom/mojang/blaze3d/pipeline/ColorTargetState;)Lcom/mojang/blaze3d/pipeline/RenderPipeline$Builder;
      // 072: pop
      // 073: iload 8
      // 075: ifne 0af
      // 078: aload 0
      // 079: getfield a/Fa.f Lcom/mojang/blaze3d/pipeline/RenderPipeline$Builder;
      // 07c: new com/mojang/blaze3d/pipeline/ColorTargetState
      // 07f: dup
      // 080: aload 1
      // 081: invokevirtual a/CPx.d ()La/Kk;
      // 084: lload 4
      // 086: bipush 2
      // 087: anewarray 4
      // 08a: dup_x2
      // 08b: dup_x2
      // 08c: pop
      // 08d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 090: bipush 1
      // 091: swap
      // 092: aastore
      // 093: dup_x1
      // 094: swap
      // 095: bipush 0
      // 096: swap
      // 097: aastore
      // 098: invokestatic a/Fa.X ([Ljava/lang/Object;)Lcom/mojang/blaze3d/pipeline/BlendFunction;
      // 09b: invokespecial com/mojang/blaze3d/pipeline/ColorTargetState.<init> (Lcom/mojang/blaze3d/pipeline/BlendFunction;)V
      // 09e: invokevirtual com/mojang/blaze3d/pipeline/RenderPipeline$Builder.withColorTargetState (Lcom/mojang/blaze3d/pipeline/ColorTargetState;)Lcom/mojang/blaze3d/pipeline/RenderPipeline$Builder;
      // 0a1: pop
      // 0a2: goto 0af
      // 0a5: ldc2_w 5938579678994123820
      // 0a8: lload 2
      // 0a9: invokedynamic ù (Ljava/lang/Object;JJ)Ljava/lang/NumberFormatException; bsm=a/Fa.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ae: athrow
      // 0af: aload 1
      // 0b0: iload 8
      // 0b2: ifeq 0d9
      // 0b5: invokevirtual a/CPx.n ()La/Fw;
      // 0b8: getstatic a/Fw.s La/Fw;
      // 0bb: if_acmpne 0fc
      // 0be: goto 0cb
      // 0c1: ldc2_w 5938579678994123820
      // 0c4: lload 2
      // 0c5: invokedynamic ù (Ljava/lang/Object;JJ)Ljava/lang/NumberFormatException; bsm=a/Fa.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ca: athrow
      // 0cb: aload 1
      // 0cc: goto 0d9
      // 0cf: ldc2_w 5938579678994123820
      // 0d2: lload 2
      // 0d3: invokedynamic ù (Ljava/lang/Object;JJ)Ljava/lang/NumberFormatException; bsm=a/Fa.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d8: athrow
      // 0d9: invokevirtual a/CPx.a ()Z
      // 0dc: ifne 0fc
      // 0df: aload 0
      // 0e0: getfield a/Fa.f Lcom/mojang/blaze3d/pipeline/RenderPipeline$Builder;
      // 0e3: invokestatic java/util/Optional.empty ()Ljava/util/Optional;
      // 0e6: invokevirtual com/mojang/blaze3d/pipeline/RenderPipeline$Builder.withDepthStencilState (Ljava/util/Optional;)Lcom/mojang/blaze3d/pipeline/RenderPipeline$Builder;
      // 0e9: pop
      // 0ea: iload 8
      // 0ec: ifne 137
      // 0ef: goto 0fc
      // 0f2: ldc2_w 5938579678994123820
      // 0f5: lload 2
      // 0f6: invokedynamic ù (Ljava/lang/Object;JJ)Ljava/lang/NumberFormatException; bsm=a/Fa.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fb: athrow
      // 0fc: aload 0
      // 0fd: getfield a/Fa.f Lcom/mojang/blaze3d/pipeline/RenderPipeline$Builder;
      // 100: new com/mojang/blaze3d/pipeline/DepthStencilState
      // 103: dup
      // 104: aload 1
      // 105: invokevirtual a/CPx.n ()La/Fw;
      // 108: lload 6
      // 10a: bipush 2
      // 10b: anewarray 4
      // 10e: dup_x2
      // 10f: dup_x2
      // 110: pop
      // 111: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 114: bipush 1
      // 115: swap
      // 116: aastore
      // 117: dup_x1
      // 118: swap
      // 119: bipush 0
      // 11a: swap
      // 11b: aastore
      // 11c: invokestatic a/Fa.X ([Ljava/lang/Object;)Lcom/mojang/blaze3d/platform/CompareOp;
      // 11f: aload 1
      // 120: invokevirtual a/CPx.a ()Z
      // 123: invokespecial com/mojang/blaze3d/pipeline/DepthStencilState.<init> (Lcom/mojang/blaze3d/platform/CompareOp;Z)V
      // 126: invokevirtual com/mojang/blaze3d/pipeline/RenderPipeline$Builder.withDepthStencilState (Lcom/mojang/blaze3d/pipeline/DepthStencilState;)Lcom/mojang/blaze3d/pipeline/RenderPipeline$Builder;
      // 129: pop
      // 12a: goto 137
      // 12d: ldc2_w 5938579678994123820
      // 130: lload 2
      // 131: invokedynamic ù (Ljava/lang/Object;JJ)Ljava/lang/NumberFormatException; bsm=a/Fa.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 136: athrow
      // 137: aload 0
      // 138: getfield a/Fa.f Lcom/mojang/blaze3d/pipeline/RenderPipeline$Builder;
      // 13b: aload 1
      // 13c: invokevirtual a/CPx.k ()Z
      // 13f: invokevirtual com/mojang/blaze3d/pipeline/RenderPipeline$Builder.withCull (Z)Lcom/mojang/blaze3d/pipeline/RenderPipeline$Builder;
      // 142: pop
      // 143: aload 0
      // 144: ldc2_w 5938894570703051648
      // 147: lload 2
      // 148: invokedynamic ù (JJ)Z bsm=a/Fa.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14d: ifne 16b
      // 150: iinc 8 1
      // 153: iload 8
      // 155: ldc2_w 5939057225471804333
      // 158: lload 2
      // 159: invokedynamic ù (IJJ)V bsm=a/Fa.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15e: goto 16b
      // 161: ldc2_w 5938579678994123820
      // 164: lload 2
      // 165: invokedynamic ù (Ljava/lang/Object;JJ)Ljava/lang/NumberFormatException; bsm=a/Fa.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16a: athrow
      // 16b: areturn
      // try (18 -> 27): 28 java/lang/NumberFormatException
      // try (21 -> 36): 37 java/lang/NumberFormatException
      // try (32 -> 42): 43 java/lang/NumberFormatException
      // try (47 -> 78): 79 java/lang/NumberFormatException
      // try (83 -> 89): 90 java/lang/NumberFormatException
      // try (86 -> 95): 96 java/lang/NumberFormatException
      // try (100 -> 109): 110 java/lang/NumberFormatException
      // try (102 -> 141): 142 java/lang/NumberFormatException
      // try (146 -> 162): 163 java/lang/NumberFormatException
   }

   public Fa W(dv var1) {
      this.N = var1;
      this.f.withVertexShader(var1.R());
      this.f.withFragmentShader(var1.l());
      BindGroupLayout var2 = var1.o();

      try {
         if (var2 != null) {
            this.f.withBindGroupLayout(var2);
         }

         return this;
      } catch (NumberFormatException var3) {
         throw a(var3);
      }
   }

   public Fa c(String var1) {
      long var2 = a ^ 126358055247691L;
      this.v.withSampler(var1);
      this.y = (boolean)((int)c);
      return this;
   }

   public Fa e(ColorTargetState var1) {
      this.f.withColorTargetState(var1);
      return this;
   }

   public RenderPipeline n() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Fa.a J
      // 03: ldc2_w 139694673283480
      // 06: lxor
      // 07: lstore 1
      // 08: lload 1
      // 09: dup2
      // 0a: ldc2_w 122073082393140
      // 0d: lxor
      // 0e: lstore 3
      // 0f: pop2
      // 10: ldc2_w -7403334694044355230
      // 13: lload 1
      // 14: invokedynamic ù (JJ)I bsm=a/Fa.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19: istore 5
      // 1b: aload 0
      // 1c: iload 5
      // 1e: ifne 51
      // 21: getfield a/Fa.y Z
      // 24: ifeq 50
      // 27: goto 34
      // 2a: ldc2_w -7402938074124941563
      // 2d: lload 1
      // 2e: invokedynamic ù (Ljava/lang/Object;JJ)Ljava/lang/NumberFormatException; bsm=a/Fa.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33: athrow
      // 34: aload 0
      // 35: getfield a/Fa.f Lcom/mojang/blaze3d/pipeline/RenderPipeline$Builder;
      // 38: aload 0
      // 39: getfield a/Fa.v Lcom/mojang/blaze3d/pipeline/BindGroupLayout$Builder;
      // 3c: invokevirtual com/mojang/blaze3d/pipeline/BindGroupLayout$Builder.build ()Lcom/mojang/blaze3d/pipeline/BindGroupLayout;
      // 3f: invokevirtual com/mojang/blaze3d/pipeline/RenderPipeline$Builder.withBindGroupLayout (Lcom/mojang/blaze3d/pipeline/BindGroupLayout;)Lcom/mojang/blaze3d/pipeline/RenderPipeline$Builder;
      // 42: pop
      // 43: goto 50
      // 46: ldc2_w -7402938074124941563
      // 49: lload 1
      // 4a: invokedynamic ù (Ljava/lang/Object;JJ)Ljava/lang/NumberFormatException; bsm=a/Fa.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f: athrow
      // 50: aload 0
      // 51: getfield a/Fa.f Lcom/mojang/blaze3d/pipeline/RenderPipeline$Builder;
      // 54: invokevirtual com/mojang/blaze3d/pipeline/RenderPipeline$Builder.build ()Lcom/mojang/blaze3d/pipeline/RenderPipeline;
      // 57: astore 6
      // 59: iload 5
      // 5b: aload 6
      // 5d: aload 0
      // 5e: getfield a/Fa.R La/Kk;
      // 61: invokestatic a/H3.g (Lcom/mojang/blaze3d/pipeline/RenderPipeline;La/Kk;)V
      // 64: aload 0
      // 65: lload 3
      // 66: aload 6
      // 68: bipush 2
      // 69: anewarray 4
      // 6c: dup_x1
      // 6d: swap
      // 6e: bipush 1
      // 6f: swap
      // 70: aastore
      // 71: dup_x2
      // 72: dup_x2
      // 73: pop
      // 74: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 77: bipush 0
      // 78: swap
      // 79: aastore
      // 7a: invokevirtual a/Fa.w ([Ljava/lang/Object;)Lcom/mojang/blaze3d/pipeline/RenderPipeline;
      // 7d: astore 7
      // 7f: ifne be
      // 82: aload 0
      // 83: getfield a/Fa.N La/dv;
      // 86: ifnull d9
      // 89: goto 96
      // 8c: ldc2_w -7402938074124941563
      // 8f: lload 1
      // 90: invokedynamic ù (Ljava/lang/Object;JJ)Ljava/lang/NumberFormatException; bsm=a/Fa.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 95: athrow
      // 96: aload 6
      // 98: iload 5
      // 9a: ifne db
      // 9d: goto aa
      // a0: ldc2_w -7402938074124941563
      // a3: lload 1
      // a4: invokedynamic ù (Ljava/lang/Object;JJ)Ljava/lang/NumberFormatException; bsm=a/Fa.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a9: athrow
      // aa: aload 0
      // ab: getfield a/Fa.N La/dv;
      // ae: invokestatic a/Ks.P (Lcom/mojang/blaze3d/pipeline/RenderPipeline;La/dv;)V
      // b1: goto be
      // b4: ldc2_w -7402938074124941563
      // b7: lload 1
      // b8: invokedynamic ù (Ljava/lang/Object;JJ)Ljava/lang/NumberFormatException; bsm=a/Fa.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bd: athrow
      // be: aload 7
      // c0: ifnull d9
      // c3: aload 7
      // c5: aload 0
      // c6: getfield a/Fa.N La/dv;
      // c9: invokestatic a/Ks.P (Lcom/mojang/blaze3d/pipeline/RenderPipeline;La/dv;)V
      // cc: goto d9
      // cf: ldc2_w -7402938074124941563
      // d2: lload 1
      // d3: invokedynamic ù (Ljava/lang/Object;JJ)Ljava/lang/NumberFormatException; bsm=a/Fa.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d8: athrow
      // d9: aload 6
      // db: areturn
      // try (14 -> 19): 20 java/lang/NumberFormatException
      // try (17 -> 31): 32 java/lang/NumberFormatException
      // try (64 -> 68): 69 java/lang/NumberFormatException
      // try (65 -> 76): 77 java/lang/NumberFormatException
      // try (73 -> 84): 85 java/lang/NumberFormatException
      // try (89 -> 95): 96 java/lang/NumberFormatException
   }

   private @Nullable RenderPipeline w(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 0
      // 003: aaload
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 2
      // 00b: dup
      // 00c: bipush 1
      // 00d: aaload
      // 00e: checkcast com/mojang/blaze3d/pipeline/RenderPipeline
      // 011: astore 4
      // 013: pop
      // 014: getstatic a/Fa.a J
      // 017: lload 2
      // 018: lxor
      // 019: lstore 2
      // 01a: lload 2
      // 01b: dup2
      // 01c: ldc2_w 85144796025066
      // 01f: lxor
      // 020: lstore 5
      // 022: dup2
      // 023: ldc2_w 47055698978845
      // 026: lxor
      // 027: lstore 7
      // 029: pop2
      // 02a: ldc2_w -4922848667094561463
      // 02d: lload 2
      // 02e: invokedynamic ù (JJ)I bsm=a/Fa.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 033: istore 9
      // 035: aload 0
      // 036: getfield a/Fa.R La/Kk;
      // 039: getstatic a/Kk.V La/Kk;
      // 03c: if_acmpeq 04b
      // 03f: aconst_null
      // 040: areturn
      // 041: ldc2_w -4922705393009580567
      // 044: lload 2
      // 045: invokedynamic ù (Ljava/lang/Object;JJ)Ljava/lang/NumberFormatException; bsm=a/Fa.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04a: athrow
      // 04b: bipush 0
      // 04c: anewarray 15
      // 04f: invokestatic com/mojang/blaze3d/pipeline/RenderPipeline.builder ([Lcom/mojang/blaze3d/pipeline/RenderPipeline$Snippet;)Lcom/mojang/blaze3d/pipeline/RenderPipeline$Builder;
      // 052: aload 4
      // 054: invokevirtual com/mojang/blaze3d/pipeline/RenderPipeline.getLocation ()Lnet/minecraft/resources/Identifier;
      // 057: getstatic a/Fa.b Ljava/lang/String;
      // 05a: invokevirtual net/minecraft/resources/Identifier.withSuffix (Ljava/lang/String;)Lnet/minecraft/resources/Identifier;
      // 05d: invokevirtual com/mojang/blaze3d/pipeline/RenderPipeline$Builder.withLocation (Lnet/minecraft/resources/Identifier;)Lcom/mojang/blaze3d/pipeline/RenderPipeline$Builder;
      // 060: aload 4
      // 062: invokevirtual com/mojang/blaze3d/pipeline/RenderPipeline.getVertexShader ()Lnet/minecraft/resources/Identifier;
      // 065: invokevirtual com/mojang/blaze3d/pipeline/RenderPipeline$Builder.withVertexShader (Lnet/minecraft/resources/Identifier;)Lcom/mojang/blaze3d/pipeline/RenderPipeline$Builder;
      // 068: aload 4
      // 06a: invokevirtual com/mojang/blaze3d/pipeline/RenderPipeline.getFragmentShader ()Lnet/minecraft/resources/Identifier;
      // 06d: invokevirtual com/mojang/blaze3d/pipeline/RenderPipeline$Builder.withFragmentShader (Lnet/minecraft/resources/Identifier;)Lcom/mojang/blaze3d/pipeline/RenderPipeline$Builder;
      // 070: new com/mojang/blaze3d/pipeline/ColorTargetState
      // 073: dup
      // 074: getstatic a/Kk.Q La/Kk;
      // 077: lload 5
      // 079: bipush 2
      // 07a: anewarray 4
      // 07d: dup_x2
      // 07e: dup_x2
      // 07f: pop
      // 080: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 083: bipush 1
      // 084: swap
      // 085: aastore
      // 086: dup_x1
      // 087: swap
      // 088: bipush 0
      // 089: swap
      // 08a: aastore
      // 08b: invokestatic a/Fa.X ([Ljava/lang/Object;)Lcom/mojang/blaze3d/pipeline/BlendFunction;
      // 08e: invokespecial com/mojang/blaze3d/pipeline/ColorTargetState.<init> (Lcom/mojang/blaze3d/pipeline/BlendFunction;)V
      // 091: invokevirtual com/mojang/blaze3d/pipeline/RenderPipeline$Builder.withColorTargetState (Lcom/mojang/blaze3d/pipeline/ColorTargetState;)Lcom/mojang/blaze3d/pipeline/RenderPipeline$Builder;
      // 094: aload 4
      // 096: invokevirtual com/mojang/blaze3d/pipeline/RenderPipeline.getDepthStencilState ()Lcom/mojang/blaze3d/pipeline/DepthStencilState;
      // 099: invokestatic java/util/Optional.ofNullable (Ljava/lang/Object;)Ljava/util/Optional;
      // 09c: invokevirtual com/mojang/blaze3d/pipeline/RenderPipeline$Builder.withDepthStencilState (Ljava/util/Optional;)Lcom/mojang/blaze3d/pipeline/RenderPipeline$Builder;
      // 09f: aload 4
      // 0a1: invokevirtual com/mojang/blaze3d/pipeline/RenderPipeline.getPolygonMode ()Lcom/mojang/blaze3d/platform/PolygonMode;
      // 0a4: invokevirtual com/mojang/blaze3d/pipeline/RenderPipeline$Builder.withPolygonMode (Lcom/mojang/blaze3d/platform/PolygonMode;)Lcom/mojang/blaze3d/pipeline/RenderPipeline$Builder;
      // 0a7: aload 4
      // 0a9: invokevirtual com/mojang/blaze3d/pipeline/RenderPipeline.isCull ()Z
      // 0ac: invokevirtual com/mojang/blaze3d/pipeline/RenderPipeline$Builder.withCull (Z)Lcom/mojang/blaze3d/pipeline/RenderPipeline$Builder;
      // 0af: aload 4
      // 0b1: invokevirtual com/mojang/blaze3d/pipeline/RenderPipeline.getPrimitiveTopology ()Lcom/mojang/blaze3d/PrimitiveTopology;
      // 0b4: invokevirtual com/mojang/blaze3d/pipeline/RenderPipeline$Builder.withPrimitiveTopology (Lcom/mojang/blaze3d/PrimitiveTopology;)Lcom/mojang/blaze3d/pipeline/RenderPipeline$Builder;
      // 0b7: astore 10
      // 0b9: aload 4
      // 0bb: invokevirtual com/mojang/blaze3d/pipeline/RenderPipeline.getVertexFormatBindings ()[Lcom/mojang/blaze3d/vertex/VertexFormat;
      // 0be: astore 11
      // 0c0: bipush 0
      // 0c1: istore 12
      // 0c3: iload 12
      // 0c5: aload 11
      // 0c7: arraylength
      // 0c8: if_icmpge 107
      // 0cb: iload 9
      // 0cd: ifeq 132
      // 0d0: aload 11
      // 0d2: iload 12
      // 0d4: aaload
      // 0d5: ifnull 0ff
      // 0d8: goto 0e5
      // 0db: ldc2_w -4922705393009580567
      // 0de: lload 2
      // 0df: invokedynamic ù (Ljava/lang/Object;JJ)Ljava/lang/NumberFormatException; bsm=a/Fa.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e4: athrow
      // 0e5: aload 10
      // 0e7: iload 12
      // 0e9: aload 11
      // 0eb: iload 12
      // 0ed: aaload
      // 0ee: invokevirtual com/mojang/blaze3d/pipeline/RenderPipeline$Builder.withVertexBinding (ILcom/mojang/blaze3d/vertex/VertexFormat;)Lcom/mojang/blaze3d/pipeline/RenderPipeline$Builder;
      // 0f1: pop
      // 0f2: goto 0ff
      // 0f5: ldc2_w -4922705393009580567
      // 0f8: lload 2
      // 0f9: invokedynamic ù (Ljava/lang/Object;JJ)Ljava/lang/NumberFormatException; bsm=a/Fa.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fe: athrow
      // 0ff: iinc 12 1
      // 102: iload 9
      // 104: ifne 0c3
      // 107: ldc2_w -2316861652631529640
      // 10a: lload 2
      // 10b: lcmp
      // 10c: ifge 0cb
      // 10f: aload 4
      // 111: invokevirtual com/mojang/blaze3d/pipeline/RenderPipeline.getShaderDefines ()Lnet/minecraft/client/renderer/ShaderDefines;
      // 114: aload 10
      // 116: lload 7
      // 118: bipush 3
      // 119: anewarray 4
      // 11c: dup_x2
      // 11d: dup_x2
      // 11e: pop
      // 11f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 122: bipush 2
      // 123: swap
      // 124: aastore
      // 125: dup_x1
      // 126: swap
      // 127: bipush 1
      // 128: swap
      // 129: aastore
      // 12a: dup_x1
      // 12b: swap
      // 12c: bipush 0
      // 12d: swap
      // 12e: aastore
      // 12f: invokestatic a/Fa.j ([Ljava/lang/Object;)V
      // 132: aload 4
      // 134: invokevirtual com/mojang/blaze3d/pipeline/RenderPipeline.getBindGroupLayouts ()Ljava/util/List;
      // 137: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 13c: astore 12
      // 13e: aload 12
      // 140: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 145: ifeq 17f
      // 148: aload 12
      // 14a: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 14f: checkcast com/mojang/blaze3d/pipeline/BindGroupLayout
      // 152: astore 13
      // 154: lload 2
      // 155: lconst_1
      // 156: lcmp
      // 157: ifle 167
      // 15a: aload 10
      // 15c: iload 9
      // 15e: ifeq 181
      // 161: aload 13
      // 163: invokevirtual com/mojang/blaze3d/pipeline/RenderPipeline$Builder.withBindGroupLayout (Lcom/mojang/blaze3d/pipeline/BindGroupLayout;)Lcom/mojang/blaze3d/pipeline/RenderPipeline$Builder;
      // 166: pop
      // 167: iload 9
      // 169: ifne 13e
      // 16c: lload 2
      // 16d: lconst_0
      // 16e: lcmp
      // 16f: iflt 15a
      // 172: goto 17f
      // 175: ldc2_w -4922705393009580567
      // 178: lload 2
      // 179: invokedynamic ù (Ljava/lang/Object;JJ)Ljava/lang/NumberFormatException; bsm=a/Fa.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17e: athrow
      // 17f: aload 10
      // 181: invokevirtual com/mojang/blaze3d/pipeline/RenderPipeline$Builder.build ()Lcom/mojang/blaze3d/pipeline/RenderPipeline;
      // 184: astore 12
      // 186: aload 12
      // 188: getstatic a/Kk.Q La/Kk;
      // 18b: invokestatic a/H3.g (Lcom/mojang/blaze3d/pipeline/RenderPipeline;La/Kk;)V
      // 18e: aload 4
      // 190: aload 12
      // 192: invokestatic a/H3.g (Lcom/mojang/blaze3d/pipeline/RenderPipeline;Lcom/mojang/blaze3d/pipeline/RenderPipeline;)V
      // 195: aload 12
      // 197: areturn
      // try (31 -> 37): 37 java/lang/NumberFormatException
      // try (99 -> 105): 106 java/lang/NumberFormatException
      // try (101 -> 117): 118 java/lang/NumberFormatException
      // try (168 -> 176): 181 java/lang/NumberFormatException
   }

   static void j(Object[] param0) {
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
      // 04: checkcast com/mojang/blaze3d/pipeline/RenderPipeline$Builder
      // 07: astore 4
      // 09: dup
      // 0a: bipush 0
      // 0b: aaload
      // 0c: checkcast net/minecraft/client/renderer/ShaderDefines
      // 0f: astore 1
      // 10: dup
      // 11: bipush 2
      // 12: aaload
      // 13: checkcast java/lang/Long
      // 16: invokevirtual java/lang/Long.longValue ()J
      // 19: lstore 2
      // 1a: pop
      // 1b: getstatic a/Fa.a J
      // 1e: lload 2
      // 1f: lxor
      // 20: lstore 2
      // 21: ldc2_w 246386916455853899
      // 24: lload 2
      // 25: invokedynamic ù (JJ)I bsm=a/Fa.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a: aload 1
      // 2b: invokevirtual net/minecraft/client/renderer/ShaderDefines.flags ()Ljava/util/Set;
      // 2e: invokeinterface java/util/Set.iterator ()Ljava/util/Iterator; 1
      // 33: astore 6
      // 35: istore 5
      // 37: aload 6
      // 39: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 3e: ifeq 78
      // 41: aload 6
      // 43: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 48: checkcast java/lang/String
      // 4b: astore 7
      // 4d: lconst_0
      // 4e: lload 2
      // 4f: lcmp
      // 50: ifge 60
      // 53: aload 4
      // 55: aload 7
      // 57: invokevirtual com/mojang/blaze3d/pipeline/RenderPipeline$Builder.withShaderDefine (Ljava/lang/String;)Lcom/mojang/blaze3d/pipeline/RenderPipeline$Builder;
      // 5a: iload 5
      // 5c: ifne 99
      // 5f: pop
      // 60: iload 5
      // 62: ifeq 37
      // 65: lload 2
      // 66: lconst_1
      // 67: lcmp
      // 68: iflt 53
      // 6b: goto 78
      // 6e: ldc2_w 246078128783301932
      // 71: lload 2
      // 72: invokedynamic ù (Ljava/lang/Object;JJ)Ljava/lang/NumberFormatException; bsm=a/Fa.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 77: athrow
      // 78: aload 1
      // 79: invokevirtual net/minecraft/client/renderer/ShaderDefines.values ()Ljava/util/Map;
      // 7c: invokeinterface java/util/Map.entrySet ()Ljava/util/Set; 1
      // 81: invokeinterface java/util/Set.iterator ()Ljava/util/Iterator; 1
      // 86: astore 6
      // 88: aload 6
      // 8a: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 8f: ifeq f3
      // 92: aload 6
      // 94: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 99: checkcast java/util/Map$Entry
      // 9c: astore 7
      // 9e: aload 7
      // a0: invokeinterface java/util/Map$Entry.getValue ()Ljava/lang/Object; 1
      // a5: checkcast java/lang/String
      // a8: astore 8
      // aa: aload 4
      // ac: aload 7
      // ae: invokeinterface java/util/Map$Entry.getKey ()Ljava/lang/Object; 1
      // b3: checkcast java/lang/String
      // b6: aload 8
      // b8: invokestatic java/lang/Integer.parseInt (Ljava/lang/String;)I
      // bb: invokevirtual com/mojang/blaze3d/pipeline/RenderPipeline$Builder.withShaderDefine (Ljava/lang/String;I)Lcom/mojang/blaze3d/pipeline/RenderPipeline$Builder;
      // be: pop
      // bf: goto ee
      // c2: astore 9
      // c4: aload 4
      // c6: aload 7
      // c8: invokeinterface java/util/Map$Entry.getKey ()Ljava/lang/Object; 1
      // cd: checkcast java/lang/String
      // d0: aload 8
      // d2: invokestatic java/lang/Float.parseFloat (Ljava/lang/String;)F
      // d5: invokevirtual com/mojang/blaze3d/pipeline/RenderPipeline$Builder.withShaderDefine (Ljava/lang/String;F)Lcom/mojang/blaze3d/pipeline/RenderPipeline$Builder;
      // d8: pop
      // d9: goto ee
      // dc: astore 10
      // de: aload 4
      // e0: aload 7
      // e2: invokeinterface java/util/Map$Entry.getKey ()Ljava/lang/Object; 1
      // e7: checkcast java/lang/String
      // ea: invokevirtual com/mojang/blaze3d/pipeline/RenderPipeline$Builder.withShaderDefine (Ljava/lang/String;)Lcom/mojang/blaze3d/pipeline/RenderPipeline$Builder;
      // ed: pop
      // ee: iload 5
      // f0: ifeq 88
      // f3: return
      // try (41 -> 49): 54 java/lang/NumberFormatException
      // try (74 -> 82): 83 java/lang/NumberFormatException
      // try (84 -> 92): 93 java/lang/NumberFormatException
   }

   private static BlendFunction X(Object[] var0) {
      Kk var1 = (Kk)var0[0];
      long var2 = (Long)var0[1];
      var2 = a ^ var2;
      long var4 = var2 ^ 119873737125547L;

      try {
         if (var1 == Kk.z) {
            throw new IllegalStateException((String)null);
         }
      } catch (NumberFormatException var6) {
         throw a<"ù">(var6, -4927684022551337509L, var2);
      }

      return new BlendFunction(
         K(new Object[]{var4, var1.q()}), K(new Object[]{var4, var1.p()}), K(new Object[]{var4, var1.o()}), K(new Object[]{var4, var1.i()})
      );
   }

   private static BlendFactor K(Object[] var0) {
      long var1 = (Long)var0[0];
      var1 = a ^ var1;

      try {
         switch (e1.H[((CNG)var0[1]).ordinal()]) {
            case 1:
               return BlendFactor.ZERO;
            case 2:
               return BlendFactor.ONE;
            case 3:
               return BlendFactor.SRC_ALPHA;
            case 4:
               return BlendFactor.ONE_MINUS_SRC_ALPHA;
            case 5:
               return BlendFactor.DST_ALPHA;
            case 6:
               return BlendFactor.DST_COLOR;
            case 7:
               return BlendFactor.ONE_MINUS_DST_COLOR;
            default:
               throw new MatchException(null, null);
         }
      } catch (NumberFormatException var3) {
         throw a<"ù">(var3, 427325128722160552L, var1);
      }
   }

   private static CompareOp X(Object[] var0) {
      long var2 = (Long)var0[1];
      var2 = a ^ var2;

      try {
         switch (e1.q[((Fw)var0[0]).ordinal()]) {
            case 1:
               return CompareOp.ALWAYS_PASS;
            case 2:
               return CompareOp.GREATER_THAN_OR_EQUAL;
            default:
               throw new MatchException(null, null);
         }
      } catch (NumberFormatException var4) {
         throw a<"ù">(var4, -6256872817935796371L, var2);
      }
   }

   static {
      a();
      long var5 = a ^ 129271181696355L;
      Cipher var7;
      Cipher var10000 = var7 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var8 = 1; var8 < 8; var8++) {
         var10003[var8] = (byte)(var5 << var8 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var9 = var7.doFinal("Ü\u001ae\u0012\u0011Mª\u0010îóï\u0005¦\u009a}²õ§þ\u009a\u001e\u0003µ\u008e".getBytes("ISO-8859-1"));
      String var12 = a(var9).intern();
      byte var10001 = -1;
      b = var12;
      Cipher var0;
      var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var5 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var2 = -8859693917795111514L;
      byte[] var4 = var0.doFinal(
         new byte[]{
            (byte)(var2 >>> 56),
            (byte)(var2 >>> 48),
            (byte)(var2 >>> 40),
            (byte)(var2 >>> 32),
            (byte)(var2 >>> 24),
            (byte)(var2 >>> 16),
            (byte)(var2 >>> 8),
            (byte)var2
         }
      );
      long var14 = (var4[0] & 255L) << 56
         | (var4[1] & 255L) << 48
         | (var4[2] & 255L) << 40
         | (var4[3] & 255L) << 32
         | (var4[4] & 255L) << 24
         | (var4[5] & 255L) << 16
         | (var4[6] & 255L) << 8
         | var4[7] & 255L;
      var10001 = -1;
      c = var14;
   }

   private static NumberFormatException a(NumberFormatException var0) {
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

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (e[var4] != null) {
         return var4;
      }

      Object var5 = d[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 37;
         case 1 -> 32;
         case 2 -> 1;
         case 3 -> 20;
         case 4 -> 58;
         case 5 -> 6;
         case 6 -> 3;
         case 7 -> 44;
         case 8 -> 38;
         case 9 -> 11;
         case 10 -> 28;
         case 11 -> 22;
         case 12 -> 0;
         case 13 -> 2;
         case 14 -> 39;
         case 15 -> 49;
         case 16 -> 18;
         case 17 -> 54;
         case 18 -> 53;
         case 19 -> 36;
         case 20 -> 25;
         case 21 -> 15;
         case 22 -> 55;
         case 23 -> 26;
         case 24 -> 12;
         case 25 -> 10;
         case 26 -> 24;
         case 27 -> 19;
         case 28 -> 30;
         case 29 -> 7;
         case 30 -> 35;
         case 31 -> 23;
         case 32 -> 52;
         case 33 -> 50;
         case 34 -> 48;
         case 35 -> 17;
         case 36 -> 45;
         case 37 -> 51;
         case 38 -> 13;
         case 39 -> 60;
         case 40 -> 57;
         case 41 -> 46;
         case 42 -> 9;
         case 43 -> 59;
         case 44 -> 56;
         case 45 -> 5;
         case 46 -> 34;
         case 47 -> 21;
         case 48 -> 40;
         case 49 -> 61;
         case 50 -> 42;
         case 51 -> 33;
         case 52 -> 41;
         case 53 -> 47;
         case 54 -> 16;
         case 55 -> 43;
         case 56 -> 8;
         case 57 -> 27;
         case 58 -> 62;
         case 59 -> 31;
         case 60 -> 4;
         case 61 -> 14;
         case 62 -> 29;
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

      e[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      d[0] = "\u0000>\u001c\u0005l";
      d[1] = int.class;
      e[1] = "java/lang/Integer";
      d[2] = void.class;
      e[2] = "java/lang/Void";
      d[3] = "2wQ/";
      d[4] = boolean.class;
      e[4] = "java/lang/Boolean";
      d[5] = "B76^";
      d[6] = ".:!\u000eJx%50A*a)92\u001d\"{666\u001b!l'>'\u001b\r{*";
      d[7] = "\u000f\u0017R*!7\u0004\u0018Ce@9\u000f\u0013G?";
      d[8] = "\u0014\u0018YH\u0019r\u0015\u0014SKd\u0003.F\u0007\u000b\u0018)^\u001ePP\u0016J";
      d[9] = "NEga\u000b0N\u0007WQ2w\u001f\u0000ovYs\u0016\u0003W";
      d[10] = "\u0001v]'\u000b\u0006\u00014m\t2AP3U0YEY0m";
      d[11] = "\u0018\u0016(d3\u0017\u0018T\u0018e\nPIS saT@P\u0018,q\u0014I\u0003s)n\u0017Zj";
      d[12] = "\u001al90H#M2\u007f 1#&l<%K.\u001a<\u007fiIJ\u001a)9#UvJju!1";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = d[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(e[var4], false, Fa.class.getClassLoader());
            d[var4] = var5;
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
      Object var5 = d[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = e[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            d[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  d[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(537778429519513L, 0L);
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
      Object var5 = d[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = e[var4];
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
            d[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(537778429519513L, 0L);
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
                  d[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(537778429519513L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 200 && var8 != 198 && var8 != 223 && var8 != 201) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)d[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'd') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 249) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)d[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 200) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 198) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 223) {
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
         throw new RuntimeException("a/Fa" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
