package a;

import com.mojang.blaze3d.GpuFormat;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Builder;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.blaze3d.vertex.VertexFormatElement;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.IdentityHashMap;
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
import org.joml.Matrix4f;
import org.joml.Matrix4fc;

public class je {
   private static je M;
   private final BK P;
   private final Map<RenderPipeline, RenderPipeline> w;
   private dv T;
   private float[] n;
   private static final long a = odd.Ts(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final long e;
   private static final Object[] f = new Object[12];
   private static final String[] g = new String[12];

   public je() {
      long var1 = a ^ 57742461740888L;
      long var10001 = var1 ^ 106521499390237L;
      int var3 = (int)((var1 ^ 106521499390237L) >>> 48);
      int var4 = (int)((var1 ^ 106521499390237L) << 16 >>> 32);
      int var5 = (int)(var10001 << 48 >>> 48);
      super();
      this.P = new BK((char)var3, GpuFormat.RGBA16_FLOAT, var4, var5);
      this.w = new IdentityHashMap<>();
      this.n = new Matrix4f().get(new float[(int)e]);
   }

   void L(Object[] param1) {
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
      // 04: checkcast java/lang/Runnable
      // 07: astore 4
      // 09: dup
      // 0a: bipush 2
      // 0b: aaload
      // 0c: checkcast java/lang/Integer
      // 0f: invokevirtual java/lang/Integer.intValue ()I
      // 12: istore 5
      // 14: dup
      // 15: bipush 3
      // 16: aaload
      // 17: checkcast java/lang/Long
      // 1a: invokevirtual java/lang/Long.longValue ()J
      // 1d: lstore 2
      // 1e: pop
      // 1f: iload 5
      // 21: i2l
      // 22: bipush 48
      // 24: lshl
      // 25: lload 2
      // 26: bipush 16
      // 28: lshl
      // 29: bipush 16
      // 2b: lushr
      // 2c: lor
      // 2d: getstatic a/je.a J
      // 30: lxor
      // 31: lstore 7
      // 33: ldc2_w -8090966978814767661
      // 36: lload 7
      // 38: invokedynamic Á (JJ)Z bsm=a/je.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d: istore 9
      // 3f: aload 0
      // 40: iload 9
      // 42: ifeq 81
      // 45: getfield a/je.T La/dv;
      // 48: getstatic a/RX.z La/RX;
      // 4b: invokestatic a/FL.R (La/RX;)La/dv;
      // 4e: if_acmpeq 80
      // 51: goto 5f
      // 54: ldc2_w -8090920149974913448
      // 57: lload 7
      // 59: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/je.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e: athrow
      // 5f: aload 0
      // 60: getfield a/je.w Ljava/util/Map;
      // 63: invokeinterface java/util/Map.clear ()V 1
      // 68: aload 0
      // 69: getstatic a/RX.z La/RX;
      // 6c: invokestatic a/FL.R (La/RX;)La/dv;
      // 6f: putfield a/je.T La/dv;
      // 72: goto 80
      // 75: ldc2_w -8090920149974913448
      // 78: lload 7
      // 7a: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/je.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7f: athrow
      // 80: aload 0
      // 81: getfield a/je.P La/BK;
      // 84: aload 0
      // 85: aload 4
      // 87: invokedynamic run (La/je;Ljava/lang/Runnable;)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, a/je.lambda$capture$0 (Ljava/lang/Runnable;)V, ()V ]
      // 8c: aload 1
      // 8d: bipush 1
      // 8e: aaload
      // 8f: checkcast java/lang/Boolean
      // 92: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 95: invokevirtual a/BK.y (Ljava/lang/Runnable;Z)La/jf;
      // 98: pop
      // 99: return
      // try (36 -> 43): 44 java/lang/IllegalArgumentException
      // try (39 -> 55): 56 java/lang/IllegalArgumentException
   }

   jf O(Object[] var1) {
      return this.P.T();
   }

   public static RenderPipeline c(RenderPipeline param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/je.a J
      // 03: ldc2_w 110368160524905
      // 06: lxor
      // 07: lstore 1
      // 08: lload 1
      // 09: dup2
      // 0a: ldc2_w 138418160295325
      // 0d: lxor
      // 0e: lstore 3
      // 0f: pop2
      // 10: ldc2_w 549578718420469188
      // 13: lload 1
      // 14: invokedynamic Á (JJ)Z bsm=a/je.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19: istore 5
      // 1b: getstatic a/je.M La/je;
      // 1e: iload 5
      // 20: ifeq 5b
      // 23: ifnonnull 41
      // 26: goto 33
      // 29: ldc2_w 549479241875744335
      // 2c: lload 1
      // 2d: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/je.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32: athrow
      // 33: aload 0
      // 34: goto 5e
      // 37: ldc2_w 549479241875744335
      // 3a: lload 1
      // 3b: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/je.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40: athrow
      // 41: getstatic a/je.M La/je;
      // 44: getfield a/je.w Ljava/util/Map;
      // 47: aload 0
      // 48: getstatic a/je.M La/je;
      // 4b: dup
      // 4c: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 4f: pop
      // 50: lload 3
      // 51: invokedynamic apply (La/je;J)Ljava/util/function/Function; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, a/je.d (JLcom/mojang/blaze3d/pipeline/RenderPipeline;)Lcom/mojang/blaze3d/pipeline/RenderPipeline;, (Lcom/mojang/blaze3d/pipeline/RenderPipeline;)Lcom/mojang/blaze3d/pipeline/RenderPipeline; ]
      // 56: invokeinterface java/util/Map.computeIfAbsent (Ljava/lang/Object;Ljava/util/function/Function;)Ljava/lang/Object; 3
      // 5b: checkcast com/mojang/blaze3d/pipeline/RenderPipeline
      // 5e: areturn
      // try (14 -> 18): 19 java/lang/IllegalArgumentException
      // try (17 -> 25): 25 java/lang/IllegalArgumentException
   }

   public static boolean V() {
      try {
         if (M != null) {
            return true;
         }
      } catch (IllegalArgumentException var0) {
         throw a(var0);
      }

      return false;
   }

   public static void M(Matrix4fc param0, Runnable param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/je.a J
      // 03: ldc2_w 129343995000116
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -7422316025384803738
      // 0b: lload 2
      // 0c: invokedynamic Á (JJ)Z bsm=a/je.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 4
      // 13: getstatic a/je.M La/je;
      // 16: iload 4
      // 18: ifne 3f
      // 1b: ifnonnull 3c
      // 1e: goto 2b
      // 21: ldc2_w -7422717547946641134
      // 24: lload 2
      // 25: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/je.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a: athrow
      // 2b: aload 1
      // 2c: invokeinterface java/lang/Runnable.run ()V 1
      // 31: return
      // 32: ldc2_w -7422717547946641134
      // 35: lload 2
      // 36: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/je.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b: athrow
      // 3c: getstatic a/je.M La/je;
      // 3f: astore 5
      // 41: aload 5
      // 43: getfield a/je.n [F
      // 46: astore 6
      // 48: aload 5
      // 4a: new org/joml/Matrix4f
      // 4d: dup
      // 4e: aload 0
      // 4f: invokespecial org/joml/Matrix4f.<init> (Lorg/joml/Matrix4fc;)V
      // 52: invokevirtual org/joml/Matrix4f.invert ()Lorg/joml/Matrix4f;
      // 55: getstatic a/je.e J
      // 58: l2i
      // 59: newarray 6
      // 5b: invokevirtual org/joml/Matrix4f.get ([F)[F
      // 5e: putfield a/je.n [F
      // 61: aload 1
      // 62: invokeinterface java/lang/Runnable.run ()V 1
      // 67: invokestatic a/Hm.Q ()Z
      // 6a: pop
      // 6b: invokestatic a/C.H ()V
      // 6e: aload 5
      // 70: aload 6
      // 72: putfield a/je.n [F
      // 75: goto 84
      // 78: astore 7
      // 7a: aload 5
      // 7c: aload 6
      // 7e: putfield a/je.n [F
      // 81: aload 7
      // 83: athrow
      // 84: return
      // try (11 -> 20): 20 java/lang/IllegalArgumentException
      // try (8 -> 12): 13 java/lang/IllegalArgumentException
      // try (40 -> 45): 49 null
      // try (49 -> 50): 49 null
   }

   public static void d(RenderPass var0) {
      long var1 = a ^ 135790994615458L;
      long var3 = var1 ^ 32927022960767L;
      boolean var5 = b<"Á">(-4509403880979774705L, var1);

      je var10000;
      label20: {
         try {
            var10000 = M;
            if (!var5) {
               break label20;
            }

            if (M == null) {
               return;
            }
         } catch (IllegalArgumentException var6) {
            throw b<"Á">(var6, -4509445091457523580L, var1);
         }

         var10000 = M;
      }

      var10000.T.E(var0, var2 -> {
         var3 = a ^ var3;
         var2.q(a<"p">(3021, 3080671234530197632L ^ var3), M.n);
      });
   }

   private RenderPipeline d(long var1, RenderPipeline var3) {
      var1 = a ^ var1;
      long var4 = var1 ^ 98100289066603L;
      RenderPipeline var6 = K(new Object[]{var3, var4}).withVertexShader(this.T.R()).withFragmentShader(this.T.l()).withBindGroupLayout(this.T.o()).build();
      Ks.P(var6, this.T);
      return var6;
   }

   static Builder K(Object[] param0) {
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
      // 004: checkcast com/mojang/blaze3d/pipeline/RenderPipeline
      // 007: astore 1
      // 008: dup
      // 009: bipush 1
      // 00a: aaload
      // 00b: checkcast java/lang/Long
      // 00e: invokevirtual java/lang/Long.longValue ()J
      // 011: lstore 2
      // 012: pop
      // 013: getstatic a/je.a J
      // 016: lload 2
      // 017: lxor
      // 018: lstore 2
      // 019: lload 2
      // 01a: dup2
      // 01b: ldc2_w 10188715197375
      // 01e: lxor
      // 01f: lstore 4
      // 021: pop2
      // 022: ldc2_w -8334374874538144206
      // 025: lload 2
      // 026: invokedynamic Á (JJ)Z bsm=a/je.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02b: aload 1
      // 02c: bipush 0
      // 02d: invokevirtual com/mojang/blaze3d/pipeline/RenderPipeline.getVertexFormatBinding (I)Lcom/mojang/blaze3d/vertex/VertexFormat;
      // 030: astore 7
      // 032: istore 6
      // 034: aload 7
      // 036: iload 6
      // 038: ifeq 04d
      // 03b: ifnull 09a
      // 03e: goto 04b
      // 041: ldc2_w -8334473310077981255
      // 044: lload 2
      // 045: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/je.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04a: athrow
      // 04b: aload 7
      // 04d: sipush 20619
      // 050: ldc2_w 7889024537256569678
      // 053: lload 2
      // 054: lxor
      // 055: invokedynamic p (IJ)Ljava/lang/String; bsm=a/je.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05a: lload 2
      // 05b: lconst_0
      // 05c: lcmp
      // 05d: iflt 094
      // 060: iload 6
      // 062: ifeq 094
      // 065: invokevirtual com/mojang/blaze3d/vertex/VertexFormat.contains (Ljava/lang/String;)Z
      // 068: ifeq 09a
      // 06b: goto 078
      // 06e: ldc2_w -8334473310077981255
      // 071: lload 2
      // 072: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/je.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 077: athrow
      // 078: aload 7
      // 07a: sipush 21100
      // 07d: ldc2_w 9063487223296698795
      // 080: lload 2
      // 081: lxor
      // 082: invokedynamic p (IJ)Ljava/lang/String; bsm=a/je.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 087: goto 094
      // 08a: ldc2_w -8334473310077981255
      // 08d: lload 2
      // 08e: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/je.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 093: athrow
      // 094: invokevirtual com/mojang/blaze3d/vertex/VertexFormat.contains (Ljava/lang/String;)Z
      // 097: ifne 0b5
      // 09a: new java/lang/IllegalArgumentException
      // 09d: dup
      // 09e: aload 1
      // 09f: invokevirtual com/mojang/blaze3d/pipeline/RenderPipeline.getLocation ()Lnet/minecraft/resources/Identifier;
      // 0a2: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 0a5: pop
      // 0a6: aconst_null
      // 0a7: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 0aa: athrow
      // 0ab: ldc2_w -8334473310077981255
      // 0ae: lload 2
      // 0af: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/je.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b4: athrow
      // 0b5: aload 1
      // 0b6: invokevirtual com/mojang/blaze3d/pipeline/RenderPipeline.getDepthStencilState ()Lcom/mojang/blaze3d/pipeline/DepthStencilState;
      // 0b9: astore 8
      // 0bb: bipush 1
      // 0bc: anewarray 11
      // 0bf: dup
      // 0c0: bipush 0
      // 0c1: getstatic a/QD.m Lcom/mojang/blaze3d/pipeline/RenderPipeline$Snippet;
      // 0c4: aastore
      // 0c5: invokestatic com/mojang/blaze3d/pipeline/RenderPipeline.builder ([Lcom/mojang/blaze3d/pipeline/RenderPipeline$Snippet;)Lcom/mojang/blaze3d/pipeline/RenderPipeline$Builder;
      // 0c8: aload 1
      // 0c9: invokevirtual com/mojang/blaze3d/pipeline/RenderPipeline.getLocation ()Lnet/minecraft/resources/Identifier;
      // 0cc: sipush 17635
      // 0cf: ldc2_w 2789915795636567840
      // 0d2: lload 2
      // 0d3: lxor
      // 0d4: invokedynamic p (IJ)Ljava/lang/String; bsm=a/je.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d9: invokevirtual net/minecraft/resources/Identifier.withSuffix (Ljava/lang/String;)Lnet/minecraft/resources/Identifier;
      // 0dc: invokevirtual com/mojang/blaze3d/pipeline/RenderPipeline$Builder.withLocation (Lnet/minecraft/resources/Identifier;)Lcom/mojang/blaze3d/pipeline/RenderPipeline$Builder;
      // 0df: invokestatic com/mojang/blaze3d/pipeline/BindGroupLayout.builder ()Lcom/mojang/blaze3d/pipeline/BindGroupLayout$Builder;
      // 0e2: sipush 26978
      // 0e5: ldc2_w 3706053991649252004
      // 0e8: lload 2
      // 0e9: lxor
      // 0ea: invokedynamic p (IJ)Ljava/lang/String; bsm=a/je.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ef: invokevirtual com/mojang/blaze3d/pipeline/BindGroupLayout$Builder.withSampler (Ljava/lang/String;)Lcom/mojang/blaze3d/pipeline/BindGroupLayout$Builder;
      // 0f2: invokevirtual com/mojang/blaze3d/pipeline/BindGroupLayout$Builder.build ()Lcom/mojang/blaze3d/pipeline/BindGroupLayout;
      // 0f5: invokevirtual com/mojang/blaze3d/pipeline/RenderPipeline$Builder.withBindGroupLayout (Lcom/mojang/blaze3d/pipeline/BindGroupLayout;)Lcom/mojang/blaze3d/pipeline/RenderPipeline$Builder;
      // 0f8: bipush 0
      // 0f9: aload 7
      // 0fb: lload 4
      // 0fd: bipush 2
      // 0fe: anewarray 4
      // 101: dup_x2
      // 102: dup_x2
      // 103: pop
      // 104: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 107: bipush 1
      // 108: swap
      // 109: aastore
      // 10a: dup_x1
      // 10b: swap
      // 10c: bipush 0
      // 10d: swap
      // 10e: aastore
      // 10f: invokestatic a/je.S ([Ljava/lang/Object;)Lcom/mojang/blaze3d/vertex/VertexFormat;
      // 112: invokevirtual com/mojang/blaze3d/pipeline/RenderPipeline$Builder.withVertexBinding (ILcom/mojang/blaze3d/vertex/VertexFormat;)Lcom/mojang/blaze3d/pipeline/RenderPipeline$Builder;
      // 115: aload 1
      // 116: invokevirtual com/mojang/blaze3d/pipeline/RenderPipeline.getPrimitiveTopology ()Lcom/mojang/blaze3d/PrimitiveTopology;
      // 119: invokevirtual com/mojang/blaze3d/pipeline/RenderPipeline$Builder.withPrimitiveTopology (Lcom/mojang/blaze3d/PrimitiveTopology;)Lcom/mojang/blaze3d/pipeline/RenderPipeline$Builder;
      // 11c: aload 1
      // 11d: invokevirtual com/mojang/blaze3d/pipeline/RenderPipeline.isCull ()Z
      // 120: invokevirtual com/mojang/blaze3d/pipeline/RenderPipeline$Builder.withCull (Z)Lcom/mojang/blaze3d/pipeline/RenderPipeline$Builder;
      // 123: aload 1
      // 124: invokevirtual com/mojang/blaze3d/pipeline/RenderPipeline.getPolygonMode ()Lcom/mojang/blaze3d/platform/PolygonMode;
      // 127: invokevirtual com/mojang/blaze3d/pipeline/RenderPipeline$Builder.withPolygonMode (Lcom/mojang/blaze3d/platform/PolygonMode;)Lcom/mojang/blaze3d/pipeline/RenderPipeline$Builder;
      // 12a: aload 8
      // 12c: iload 6
      // 12e: ifeq 144
      // 131: ifnonnull 147
      // 134: goto 141
      // 137: ldc2_w -8334473310077981255
      // 13a: lload 2
      // 13b: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/je.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 140: athrow
      // 141: getstatic com/mojang/blaze3d/pipeline/DepthStencilState.DEFAULT Lcom/mojang/blaze3d/pipeline/DepthStencilState;
      // 144: goto 15e
      // 147: new com/mojang/blaze3d/pipeline/DepthStencilState
      // 14a: dup
      // 14b: aload 8
      // 14d: invokevirtual com/mojang/blaze3d/pipeline/DepthStencilState.depthTest ()Lcom/mojang/blaze3d/platform/CompareOp;
      // 150: bipush 1
      // 151: aload 8
      // 153: invokevirtual com/mojang/blaze3d/pipeline/DepthStencilState.depthBiasScaleFactor ()F
      // 156: aload 8
      // 158: invokevirtual com/mojang/blaze3d/pipeline/DepthStencilState.depthBiasConstant ()F
      // 15b: invokespecial com/mojang/blaze3d/pipeline/DepthStencilState.<init> (Lcom/mojang/blaze3d/platform/CompareOp;ZFF)V
      // 15e: invokestatic java/util/Optional.of (Ljava/lang/Object;)Ljava/util/Optional;
      // 161: invokevirtual com/mojang/blaze3d/pipeline/RenderPipeline$Builder.withDepthStencilState (Ljava/util/Optional;)Lcom/mojang/blaze3d/pipeline/RenderPipeline$Builder;
      // 164: new com/mojang/blaze3d/pipeline/ColorTargetState
      // 167: dup
      // 168: invokestatic java/util/Optional.empty ()Ljava/util/Optional;
      // 16b: getstatic com/mojang/blaze3d/GpuFormat.RGBA16_FLOAT Lcom/mojang/blaze3d/GpuFormat;
      // 16e: getstatic com/mojang/blaze3d/pipeline/ColorTargetState.DEFAULT Lcom/mojang/blaze3d/pipeline/ColorTargetState;
      // 171: invokevirtual com/mojang/blaze3d/pipeline/ColorTargetState.writeMask ()I
      // 174: invokespecial com/mojang/blaze3d/pipeline/ColorTargetState.<init> (Ljava/util/Optional;Lcom/mojang/blaze3d/GpuFormat;I)V
      // 177: invokevirtual com/mojang/blaze3d/pipeline/RenderPipeline$Builder.withColorTargetState (Lcom/mojang/blaze3d/pipeline/ColorTargetState;)Lcom/mojang/blaze3d/pipeline/RenderPipeline$Builder;
      // 17a: iload 6
      // 17c: ldc2_w 1628371265614574831
      // 17f: lload 2
      // 180: lcmp
      // 181: iflt 190
      // 184: ifne 1b8
      // 187: ldc2_w -8334322883887393460
      // 18a: lload 2
      // 18b: invokedynamic Á (JJ)Z bsm=a/je.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 190: ifeq 1ae
      // 193: goto 1a0
      // 196: ldc2_w -8334473310077981255
      // 199: lload 2
      // 19a: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/je.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19f: athrow
      // 1a0: bipush 0
      // 1a1: goto 1af
      // 1a4: ldc2_w -8334473310077981255
      // 1a7: lload 2
      // 1a8: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/je.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ad: athrow
      // 1ae: bipush 1
      // 1af: ldc2_w -8334251397461682572
      // 1b2: lload 2
      // 1b3: invokedynamic Á (ZJJ)V bsm=a/je.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b8: areturn
      // try (31 -> 35): 36 java/lang/IllegalArgumentException
      // try (41 -> 54): 55 java/lang/IllegalArgumentException
      // try (52 -> 65): 66 java/lang/IllegalArgumentException
      // try (70 -> 81): 81 java/lang/IllegalArgumentException
      // try (88 -> 145): 146 java/lang/IllegalArgumentException
      // try (162 -> 182): 183 java/lang/IllegalArgumentException
      // try (178 -> 189): 189 java/lang/IllegalArgumentException
   }

   static VertexFormat S(Object[] var0) {
      long var1 = (Long)var0[1];
      VertexFormat var3 = (VertexFormat)var0[0];
      var1 = a ^ var1;
      VertexFormatElement var4 = var3.getElement(a<"p">(20619, 7889029069208421690L ^ var1));
      VertexFormatElement var5 = var3.getElement(a<"p">(21100, 9063491762248910815L ^ var1));
      return VertexFormat.builder(var3.getStepRate())
         .addAttribute(a<"p">(20619, 7889029069208421690L ^ var1), var4.offset(), var4.format().blockSize(), var4.format(), 1)
         .addAttribute(a<"p">(21100, 9063491762248910815L ^ var1), var5.offset(), var3.getVertexSize() - var5.offset(), var5.format(), 1)
         .build();
   }

   static {
      a();
      long var5 = a ^ 8519314508571L;
      Cipher var7;
      Cipher var10000 = var7 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var8 = 1; var8 < 8; var8++) {
         var10003[var8] = (byte)(var5 << var8 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var14 = new String[5];
      int var12 = 0;
      String var11 = "ìuäåp<#\u0089ö¨\u0087]¼è\u008d]\u0018\u0011\u0001ï\u00ad\u009d¾\u0013\u008d{¯ö0'¯iäan[\u0090TÀÇq ÃÌaóÿ¨3k¸dOÕÑæ6\u008e'\u008d¬ó\u0018Eq\u0088wíbûº| M";
      int var13 = "ìuäåp<#\u0089ö¨\u0087]¼è\u008d]\u0018\u0011\u0001ï\u00ad\u009d¾\u0013\u008d{¯ö0'¯iäan[\u0090TÀÇq ÃÌaóÿ¨3k¸dOÕÑæ6\u008e'\u008d¬ó\u0018Eq\u0088wíbûº| M"
         .length();
      char var10 = 16;
      int var17 = -1;

      label37:
      while (true) {
         String var18 = var11.substring(++var17, var17 + var10);
         byte var10001 = -1;

         while (true) {
            byte[] var15 = var7.doFinal(var18.getBytes("ISO-8859-1"));
            String var26 = a(var15).intern();
            switch (var10001) {
               case 0:
                  var14[var12++] = var26;
                  if ((var17 += var10) >= var13) {
                     b = var14;
                     c = new ConcurrentHashMap();
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var5 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var2 = 9053070920305542213L;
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
                     long var30 = (var4[0] & 255L) << 56
                        | (var4[1] & 255L) << 48
                        | (var4[2] & 255L) << 40
                        | (var4[3] & 255L) << 32
                        | (var4[4] & 255L) << 24
                        | (var4[5] & 255L) << 16
                        | (var4[6] & 255L) << 8
                        | var4[7] & 255L;
                     var10001 = -1;
                     e = var30;
                     return;
                  }

                  var10 = var11.charAt(var17);
                  break;
               default:
                  var14[var12++] = var26;
                  if ((var17 += var10) < var13) {
                     var10 = var11.charAt(var17);
                     continue label37;
                  }

                  var11 = "~Ë\u008f.Ãë§\u0083¹_\u00023rZ'N±]0RVÔ\u0083\u0005V>)EÀÓ¾.låNÚÃÕü¶t\u0082Út_òóu(\u0090i@*³ã^×\u0083Á\u0017\u0001õ\u0096QTDäy¿æ©Õ\u009d\u0017\u000b2$\u008f²\u0097\u0083ÍáÀ©a1ú\u000e";
                  var13 = "~Ë\u008f.Ãë§\u0083¹_\u00023rZ'N±]0RVÔ\u0083\u0005V>)EÀÓ¾.låNÚÃÕü¶t\u0082Út_òóu(\u0090i@*³ã^×\u0083Á\u0017\u0001õ\u0096QTDäy¿æ©Õ\u009d\u0017\u000b2$\u008f²\u0097\u0083ÍáÀ©a1ú\u000e"
                     .length();
                  var10 = '0';
                  var17 = -1;
            }

            var18 = var11.substring(++var17, var17 + var10);
            var10001 = 0;
         }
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 30611;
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
         throw new RuntimeException("a/je", var11);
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
         throw new RuntimeException("a/je" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (g[var4] != null) {
         return var4;
      }

      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 52;
         case 1 -> 33;
         case 2 -> 13;
         case 3 -> 39;
         case 4 -> 42;
         case 5 -> 60;
         case 6 -> 9;
         case 7 -> 23;
         case 8 -> 8;
         case 9 -> 36;
         case 10 -> 7;
         case 11 -> 0;
         case 12 -> 58;
         case 13 -> 17;
         case 14 -> 56;
         case 15 -> 11;
         case 16 -> 2;
         case 17 -> 63;
         case 18 -> 21;
         case 19 -> 41;
         case 20 -> 3;
         case 21 -> 34;
         case 22 -> 61;
         case 23 -> 29;
         case 24 -> 31;
         case 25 -> 62;
         case 26 -> 35;
         case 27 -> 48;
         case 28 -> 16;
         case 29 -> 27;
         case 30 -> 32;
         case 31 -> 26;
         case 32 -> 59;
         case 33 -> 38;
         case 34 -> 25;
         case 35 -> 49;
         case 36 -> 53;
         case 37 -> 22;
         case 38 -> 43;
         case 39 -> 5;
         case 40 -> 10;
         case 41 -> 14;
         case 42 -> 57;
         case 43 -> 1;
         case 44 -> 19;
         case 45 -> 46;
         case 46 -> 24;
         case 47 -> 40;
         case 48 -> 44;
         case 49 -> 28;
         case 50 -> 4;
         case 51 -> 12;
         case 52 -> 30;
         case 53 -> 47;
         case 54 -> 55;
         case 55 -> 20;
         case 56 -> 51;
         case 57 -> 37;
         case 58 -> 6;
         case 59 -> 50;
         case 60 -> 54;
         case 61 -> 18;
         case 62 -> 45;
         default -> 15;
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

      g[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      f[0] = "-^K}";
      f[1] = boolean.class;
      g[1] = "java/lang/Boolean";
      f[2] = "Xia\u0010";
      f[3] = "7 .2R\t</?}5\t1$?2\u0010$/&->\u0019\u000b)\u0004 0\u0019\u0015)(7=";
      f[4] = "v\u007f,N";
      f[5] = void.class;
      g[5] = "java/lang/Void";
      f[6] = "X\u0007(fw\"S\b9)\u0016,X\u0003=s";
      f[7] = "9\u0019T\nDTkTO6yj<\u001a\u0016VDP<\u001f\u0011L6";
      f[8] = "u9\u001d$2\u001c't\u0006\u0018-\"p:_x2\u0018p?Xb@";
      f[9] = "47h\u0003~,o&`^\u0012%\rbn\u0006\"(pipJxL7;3\bv1<%\u007fR\u0012";
      f[10] = "way(|J4`|;\u0006\nM)9{f\u0000w)<||rvly-yI7vdx\u0006";
      f[11] = "J'\u001b=dL\t&\u001e.\u001e\u0014po[n~\u0006Jo^idt";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, je.class.getClassLoader());
            f[var4] = var5;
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
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = g[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            f[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  f[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(459488704623064L, 0L);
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
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = g[var4];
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
            f[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(459488704623064L, 0L);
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
                  f[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(459488704623064L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 202 && var8 != 233 && var8 != 218 && var8 != 201) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'F') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 193) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 202) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 233) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 218) {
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
         throw new RuntimeException("a/je" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
