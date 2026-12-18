package a;

import com.mojang.blaze3d.GpuFormat;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.EnumMap;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.AbstractMap.SimpleImmutableEntry;

public class Rs {
   private final Map<RenderPipeline, EnumMap<GpuFormat, RenderPipeline>> c = new WeakHashMap<>();
   private static final long a = odd.gs(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[8];
   private static final String[] d = new String[8];

   public RenderPipeline c(RenderPipeline param1, GpuFormat param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Rs.a J
      // 03: ldc2_w 121507213147002
      // 06: lxor
      // 07: lstore 3
      // 08: lload 3
      // 09: dup2
      // 0a: ldc2_w 137467528063672
      // 0d: lxor
      // 0e: lstore 5
      // 10: pop2
      // 11: ldc2_w -2733161904481438955
      // 14: lload 3
      // 15: invokedynamic V (JJ)I bsm=a/Rs.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a: aload 1
      // 1b: invokevirtual com/mojang/blaze3d/pipeline/RenderPipeline.getColorTargetStates ()[Lcom/mojang/blaze3d/pipeline/ColorTargetState;
      // 1e: astore 8
      // 20: istore 7
      // 22: aload 8
      // 24: iload 7
      // 26: ifeq 4a
      // 29: arraylength
      // 2a: bipush 1
      // 2b: if_icmpne 61
      // 2e: goto 3b
      // 31: ldc2_w -2733201471884145441
      // 34: lload 3
      // 35: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/Rs.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a: athrow
      // 3b: aload 8
      // 3d: goto 4a
      // 40: ldc2_w -2733201471884145441
      // 43: lload 3
      // 44: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/Rs.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49: athrow
      // 4a: iload 7
      // 4c: ifeq 7e
      // 4f: bipush 0
      // 50: aaload
      // 51: ifnonnull 7c
      // 54: goto 61
      // 57: ldc2_w -2733201471884145441
      // 5a: lload 3
      // 5b: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/Rs.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 60: athrow
      // 61: new java/lang/IllegalStateException
      // 64: dup
      // 65: aload 1
      // 66: invokevirtual com/mojang/blaze3d/pipeline/RenderPipeline.getLocation ()Lnet/minecraft/resources/Identifier;
      // 69: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 6c: pop
      // 6d: aconst_null
      // 6e: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 71: athrow
      // 72: ldc2_w -2733201471884145441
      // 75: lload 3
      // 76: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/Rs.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7b: athrow
      // 7c: aload 8
      // 7e: bipush 0
      // 7f: aaload
      // 80: invokevirtual com/mojang/blaze3d/pipeline/ColorTargetState.format ()Lcom/mojang/blaze3d/GpuFormat;
      // 83: aload 2
      // 84: if_acmpne 93
      // 87: aload 1
      // 88: areturn
      // 89: ldc2_w -2733201471884145441
      // 8c: lload 3
      // 8d: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/Rs.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 92: athrow
      // 93: aload 0
      // 94: getfield a/Rs.c Ljava/util/Map;
      // 97: dup
      // 98: astore 9
      // 9a: monitorenter
      // 9b: aload 0
      // 9c: getfield a/Rs.c Ljava/util/Map;
      // 9f: aload 1
      // a0: invokedynamic apply ()Ljava/util/function/Function; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, a/Rs.lambda$resolve$0 (Lcom/mojang/blaze3d/pipeline/RenderPipeline;)Ljava/util/EnumMap;, (Lcom/mojang/blaze3d/pipeline/RenderPipeline;)Ljava/util/EnumMap; ]
      // a5: invokeinterface java/util/Map.computeIfAbsent (Ljava/lang/Object;Ljava/util/function/Function;)Ljava/lang/Object; 3
      // aa: checkcast java/util/EnumMap
      // ad: aload 2
      // ae: aload 0
      // af: aload 1
      // b0: lload 5
      // b2: invokedynamic apply (La/Rs;Lcom/mojang/blaze3d/pipeline/RenderPipeline;J)Ljava/util/function/Function; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, a/Rs.lambda$resolve$1 (Lcom/mojang/blaze3d/pipeline/RenderPipeline;JLcom/mojang/blaze3d/GpuFormat;)Lcom/mojang/blaze3d/pipeline/RenderPipeline;, (Lcom/mojang/blaze3d/GpuFormat;)Lcom/mojang/blaze3d/pipeline/RenderPipeline; ]
      // b7: invokevirtual java/util/EnumMap.computeIfAbsent (Ljava/lang/Object;Ljava/util/function/Function;)Ljava/lang/Object;
      // ba: checkcast com/mojang/blaze3d/pipeline/RenderPipeline
      // bd: aload 9
      // bf: monitorexit
      // c0: areturn
      // c1: astore 10
      // c3: aload 9
      // c5: monitorexit
      // c6: aload 10
      // c8: athrow
      // try (58 -> 65): 65 java/lang/IllegalStateException
      // try (36 -> 53): 53 java/lang/IllegalStateException
      // try (34 -> 39): 40 java/lang/IllegalStateException
      // try (20 -> 29): 30 java/lang/IllegalStateException
      // try (17 -> 23): 24 java/lang/IllegalStateException
      // try (74 -> 89): 90 null
      // try (90 -> 93): 90 null
   }

   private RenderPipeline l(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IllegalStateException: Could not find destination nodes for stat id {Do}:66 from source 59_tail
      //   at org.jetbrains.java.decompiler.modules.decompiler.flow.FlattenStatementsHelper.setEdges(FlattenStatementsHelper.java:563)
      //   at org.jetbrains.java.decompiler.modules.decompiler.flow.FlattenStatementsHelper.buildDirectGraph(FlattenStatementsHelper.java:50)
      //   at org.jetbrains.java.decompiler.modules.decompiler.sforms.SFormsConstructor.splitVariables(SFormsConstructor.java:74)
      //   at org.jetbrains.java.decompiler.modules.decompiler.StackVarsProcessor.simplifyStackVars(StackVarsProcessor.java:54)
      //   at org.jetbrains.java.decompiler.modules.decompiler.StackVarsProcessor.simplifyStackVars(StackVarsProcessor.java:43)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:317)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 1
      // 003: aaload
      // 004: checkcast com/mojang/blaze3d/GpuFormat
      // 007: astore 2
      // 008: dup
      // 009: bipush 2
      // 00a: aaload
      // 00b: checkcast java/lang/Long
      // 00e: invokevirtual java/lang/Long.longValue ()J
      // 011: lstore 3
      // 012: dup
      // 013: bipush 0
      // 014: aaload
      // 015: checkcast com/mojang/blaze3d/pipeline/RenderPipeline
      // 018: astore 5
      // 01a: pop
      // 01b: getstatic a/Rs.a J
      // 01e: lload 3
      // 01f: lxor
      // 020: lstore 3
      // 021: lload 3
      // 022: dup2
      // 023: ldc2_w 16114558894982
      // 026: lxor
      // 027: lstore 6
      // 029: pop2
      // 02a: bipush 0
      // 02b: anewarray 8
      // 02e: invokestatic com/mojang/blaze3d/pipeline/RenderPipeline.builder ([Lcom/mojang/blaze3d/pipeline/RenderPipeline$Snippet;)Lcom/mojang/blaze3d/pipeline/RenderPipeline$Builder;
      // 031: aload 5
      // 033: invokevirtual com/mojang/blaze3d/pipeline/RenderPipeline.getLocation ()Lnet/minecraft/resources/Identifier;
      // 036: aload 2
      // 037: invokevirtual com/mojang/blaze3d/GpuFormat.name ()Ljava/lang/String;
      // 03a: getstatic java/util/Locale.ROOT Ljava/util/Locale;
      // 03d: invokevirtual java/lang/String.toLowerCase (Ljava/util/Locale;)Ljava/lang/String;
      // 040: invokedynamic makeConcatWithConstants (Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "_\u0001" ]
      // 045: invokevirtual net/minecraft/resources/Identifier.withSuffix (Ljava/lang/String;)Lnet/minecraft/resources/Identifier;
      // 048: invokevirtual com/mojang/blaze3d/pipeline/RenderPipeline$Builder.withLocation (Lnet/minecraft/resources/Identifier;)Lcom/mojang/blaze3d/pipeline/RenderPipeline$Builder;
      // 04b: aload 5
      // 04d: invokevirtual com/mojang/blaze3d/pipeline/RenderPipeline.getVertexShader ()Lnet/minecraft/resources/Identifier;
      // 050: invokevirtual com/mojang/blaze3d/pipeline/RenderPipeline$Builder.withVertexShader (Lnet/minecraft/resources/Identifier;)Lcom/mojang/blaze3d/pipeline/RenderPipeline$Builder;
      // 053: aload 5
      // 055: invokevirtual com/mojang/blaze3d/pipeline/RenderPipeline.getFragmentShader ()Lnet/minecraft/resources/Identifier;
      // 058: invokevirtual com/mojang/blaze3d/pipeline/RenderPipeline$Builder.withFragmentShader (Lnet/minecraft/resources/Identifier;)Lcom/mojang/blaze3d/pipeline/RenderPipeline$Builder;
      // 05b: aload 5
      // 05d: invokevirtual com/mojang/blaze3d/pipeline/RenderPipeline.getDepthStencilState ()Lcom/mojang/blaze3d/pipeline/DepthStencilState;
      // 060: invokestatic java/util/Optional.ofNullable (Ljava/lang/Object;)Ljava/util/Optional;
      // 063: invokevirtual com/mojang/blaze3d/pipeline/RenderPipeline$Builder.withDepthStencilState (Ljava/util/Optional;)Lcom/mojang/blaze3d/pipeline/RenderPipeline$Builder;
      // 066: aload 5
      // 068: invokevirtual com/mojang/blaze3d/pipeline/RenderPipeline.getPolygonMode ()Lcom/mojang/blaze3d/platform/PolygonMode;
      // 06b: invokevirtual com/mojang/blaze3d/pipeline/RenderPipeline$Builder.withPolygonMode (Lcom/mojang/blaze3d/platform/PolygonMode;)Lcom/mojang/blaze3d/pipeline/RenderPipeline$Builder;
      // 06e: aload 5
      // 070: invokevirtual com/mojang/blaze3d/pipeline/RenderPipeline.isCull ()Z
      // 073: invokevirtual com/mojang/blaze3d/pipeline/RenderPipeline$Builder.withCull (Z)Lcom/mojang/blaze3d/pipeline/RenderPipeline$Builder;
      // 076: aload 5
      // 078: invokevirtual com/mojang/blaze3d/pipeline/RenderPipeline.getPrimitiveTopology ()Lcom/mojang/blaze3d/PrimitiveTopology;
      // 07b: invokevirtual com/mojang/blaze3d/pipeline/RenderPipeline$Builder.withPrimitiveTopology (Lcom/mojang/blaze3d/PrimitiveTopology;)Lcom/mojang/blaze3d/pipeline/RenderPipeline$Builder;
      // 07e: astore 9
      // 080: ldc2_w 5779914964951937437
      // 083: lload 3
      // 084: invokedynamic V (JJ)I bsm=a/Rs.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 089: aload 5
      // 08b: invokevirtual com/mojang/blaze3d/pipeline/RenderPipeline.getColorTargetState ()Lcom/mojang/blaze3d/pipeline/ColorTargetState;
      // 08e: astore 10
      // 090: aload 9
      // 092: new com/mojang/blaze3d/pipeline/ColorTargetState
      // 095: dup
      // 096: aload 10
      // 098: invokevirtual com/mojang/blaze3d/pipeline/ColorTargetState.blendFunction ()Ljava/util/Optional;
      // 09b: aload 2
      // 09c: aload 10
      // 09e: invokevirtual com/mojang/blaze3d/pipeline/ColorTargetState.writeMask ()I
      // 0a1: invokespecial com/mojang/blaze3d/pipeline/ColorTargetState.<init> (Ljava/util/Optional;Lcom/mojang/blaze3d/GpuFormat;I)V
      // 0a4: invokevirtual com/mojang/blaze3d/pipeline/RenderPipeline$Builder.withColorTargetState (Lcom/mojang/blaze3d/pipeline/ColorTargetState;)Lcom/mojang/blaze3d/pipeline/RenderPipeline$Builder;
      // 0a7: pop
      // 0a8: istore 8
      // 0aa: aload 5
      // 0ac: invokevirtual com/mojang/blaze3d/pipeline/RenderPipeline.getVertexFormatBindings ()[Lcom/mojang/blaze3d/vertex/VertexFormat;
      // 0af: astore 11
      // 0b1: bipush 0
      // 0b2: istore 12
      // 0b4: iload 12
      // 0b6: aload 11
      // 0b8: arraylength
      // 0b9: if_icmpge 0e6
      // 0bc: aload 11
      // 0be: iload 12
      // 0c0: aaload
      // 0c1: ifnull 0de
      // 0c4: aload 9
      // 0c6: iload 12
      // 0c8: aload 11
      // 0ca: iload 12
      // 0cc: aaload
      // 0cd: invokevirtual com/mojang/blaze3d/pipeline/RenderPipeline$Builder.withVertexBinding (ILcom/mojang/blaze3d/vertex/VertexFormat;)Lcom/mojang/blaze3d/pipeline/RenderPipeline$Builder;
      // 0d0: pop
      // 0d1: goto 0de
      // 0d4: ldc2_w 5780019251168855800
      // 0d7: lload 3
      // 0d8: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/Rs.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dd: athrow
      // 0de: iinc 12 1
      // 0e1: iload 8
      // 0e3: ifeq 0b4
      // 0e6: lload 3
      // 0e7: lconst_1
      // 0e8: lcmp
      // 0e9: ifle 0bc
      // 0ec: aload 5
      // 0ee: invokevirtual com/mojang/blaze3d/pipeline/RenderPipeline.getBindGroupLayouts ()Ljava/util/List;
      // 0f1: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 0f6: astore 12
      // 0f8: aload 12
      // 0fa: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 0ff: ifeq 139
      // 102: aload 12
      // 104: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 109: checkcast com/mojang/blaze3d/pipeline/BindGroupLayout
      // 10c: astore 13
      // 10e: lconst_1
      // 10f: lload 3
      // 110: lcmp
      // 111: ifgt 121
      // 114: iload 8
      // 116: ifne 15c
      // 119: aload 9
      // 11b: aload 13
      // 11d: invokevirtual com/mojang/blaze3d/pipeline/RenderPipeline$Builder.withBindGroupLayout (Lcom/mojang/blaze3d/pipeline/BindGroupLayout;)Lcom/mojang/blaze3d/pipeline/RenderPipeline$Builder;
      // 120: pop
      // 121: iload 8
      // 123: ifeq 0f8
      // 126: lconst_1
      // 127: lload 3
      // 128: lcmp
      // 129: ifgt 114
      // 12c: goto 139
      // 12f: ldc2_w 5780019251168855800
      // 132: lload 3
      // 133: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/Rs.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 138: athrow
      // 139: aload 5
      // 13b: invokevirtual com/mojang/blaze3d/pipeline/RenderPipeline.getShaderDefines ()Lnet/minecraft/client/renderer/ShaderDefines;
      // 13e: aload 9
      // 140: lload 6
      // 142: bipush 3
      // 143: anewarray 4
      // 146: dup_x2
      // 147: dup_x2
      // 148: pop
      // 149: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 14c: bipush 2
      // 14d: swap
      // 14e: aastore
      // 14f: dup_x1
      // 150: swap
      // 151: bipush 1
      // 152: swap
      // 153: aastore
      // 154: dup_x1
      // 155: swap
      // 156: bipush 0
      // 157: swap
      // 158: aastore
      // 159: invokestatic a/Fa.j ([Ljava/lang/Object;)V
      // 15c: aload 9
      // 15e: invokevirtual com/mojang/blaze3d/pipeline/RenderPipeline$Builder.build ()Lcom/mojang/blaze3d/pipeline/RenderPipeline;
      // 161: astore 12
      // 163: aload 5
      // 165: aload 12
      // 167: invokestatic a/Ks.Y (Lcom/mojang/blaze3d/pipeline/RenderPipeline;Lcom/mojang/blaze3d/pipeline/RenderPipeline;)V
      // 16a: aload 12
      // 16c: areturn
      // try (87 -> 98): 99 java/lang/IllegalStateException
      // try (125 -> 133): 138 java/lang/IllegalStateException
   }

   private RenderPipeline lambda$resolve$1(RenderPipeline var1, long var2, GpuFormat var4) {
      var2 = a ^ var2;
      long var5 = var2 ^ 11382254608543L;
      return this.l(new Object[]{var1, var4, var5});
   }

   private static EnumMap lambda$resolve$0(RenderPipeline var0) {
      return new EnumMap(GpuFormat.class);
   }

   static {
      a();
   }

   private static IllegalStateException a(IllegalStateException var0) {
      return var0;
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (d[var4] != null) {
         return var4;
      }

      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 53;
         case 1 -> 34;
         case 2 -> 7;
         case 3 -> 14;
         case 4 -> 3;
         case 5 -> 4;
         case 6 -> 54;
         case 7 -> 10;
         case 8 -> 46;
         case 9 -> 45;
         case 10 -> 33;
         case 11 -> 30;
         case 12 -> 12;
         case 13 -> 52;
         case 14 -> 42;
         case 15 -> 49;
         case 16 -> 37;
         case 17 -> 9;
         case 18 -> 61;
         case 19 -> 51;
         case 20 -> 32;
         case 21 -> 15;
         case 22 -> 5;
         case 23 -> 18;
         case 24 -> 22;
         case 25 -> 40;
         case 26 -> 62;
         case 27 -> 48;
         case 28 -> 19;
         case 29 -> 20;
         case 30 -> 17;
         case 31 -> 13;
         case 32 -> 26;
         case 33 -> 63;
         case 34 -> 1;
         case 35 -> 47;
         case 36 -> 35;
         case 37 -> 29;
         case 38 -> 58;
         case 39 -> 31;
         case 40 -> 2;
         case 41 -> 8;
         case 42 -> 24;
         case 43 -> 36;
         case 44 -> 41;
         case 45 -> 21;
         case 46 -> 44;
         case 47 -> 16;
         case 48 -> 6;
         case 49 -> 43;
         case 50 -> 28;
         case 51 -> 38;
         case 52 -> 57;
         case 53 -> 39;
         case 54 -> 25;
         case 55 -> 27;
         case 56 -> 50;
         case 57 -> 11;
         case 58 -> 59;
         case 59 -> 0;
         case 60 -> 23;
         case 61 -> 56;
         case 62 -> 55;
         default -> 60;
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
      b[0] = "\u0011Xr>\u001e";
      b[1] = int.class;
      d[1] = "java/lang/Integer";
      b[2] = "_\u0019!m";
      b[3] = "\u0002jozg\n\te~5\u0000\n\u0004n~z%5\u001cjm~\f\u001e\u000bnio \t\u0006";
      b[4] = "NK\u0011/~,ED\u0000`\u001f\"NO\u0004:";
      b[5] = "Pq\u0012JR}I:\u001a }\u0013He\u0004X\u0000aZo\u0003 ";
      b[6] = "8]ll~-!\u0016d\u0006OC Iz~,12C}\u0006";
      b[7] = "jY%N\u0010z6\u0007d\u0014}vPZ,NFn5Qg@\u001f\u001fjQ}\u0015\fza\u001asL}";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(d[var4], false, Rs.class.getClassLoader());
            b[var4] = var5;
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
      Object var5 = b[var4];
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
            b[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  b[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(323863931977453L, 0L);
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
      Object var5 = b[var4];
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
            b[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(323863931977453L, 0L);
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
                  b[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(323863931977453L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'G' && var8 != 'Z' && var8 != 242 && var8 != 'E') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 204) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'V') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'G') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'Z') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 242) {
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
         throw new RuntimeException("a/Rs" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
