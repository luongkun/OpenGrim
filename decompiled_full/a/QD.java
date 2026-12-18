package a;

import com.mojang.blaze3d.GpuFormat;
import com.mojang.blaze3d.PrimitiveTopology;
import com.mojang.blaze3d.pipeline.BindGroupLayout;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.ColorTargetState;
import com.mojang.blaze3d.pipeline.DepthStencilState;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.CompareOp;
import com.mojang.blaze3d.shaders.UniformType;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.blaze3d.vertex.VertexFormat.Builder;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.EnumMap;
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

public class QD {
   public static final Snippet m;
   public static final Snippet T;
   public static final Snippet X;
   private static final Map<dz, VertexFormat> I;
   private static final int r;
   private static final int F;
   private static String[] w;
   private static final RenderPipeline[] P;
   private static final Map<String, RenderPipeline> A;
   private static final long a = odd.fs(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final ConcurrentMap f;
   private static final Map g;
   private static final Object[] h = new Object[7];
   private static final String[] i = new String[7];

   public static String[] p() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/QD.a J
      // 03: ldc2_w 28290147831255
      // 06: lxor
      // 07: lstore 0
      // 08: ldc2_w 7320398439930727188
      // 0b: lload 0
      // 0c: invokedynamic ï (JJ)I bsm=a/QD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 2
      // 12: getstatic a/QD.w [Ljava/lang/String;
      // 15: iload 2
      // 16: ifne ca
      // 19: ifnonnull c7
      // 1c: goto 29
      // 1f: ldc2_w 7320509666714509770
      // 22: lload 0
      // 23: invokedynamic ï (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/QD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28: athrow
      // 29: sipush 7815
      // 2c: ldc2_w 5218520788372833792
      // 2f: lload 0
      // 30: lxor
      // 31: invokedynamic s (IJ)Ljava/lang/String; bsm=a/QD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36: invokestatic com/mojang/blaze3d/systems/RenderSystem.getDevice ()Lcom/mojang/blaze3d/systems/GpuDevice;
      // 39: invokevirtual com/mojang/blaze3d/systems/GpuDevice.getDeviceInfo ()Lcom/mojang/blaze3d/systems/DeviceInfo;
      // 3c: invokevirtual com/mojang/blaze3d/systems/DeviceInfo.backendName ()Ljava/lang/String;
      // 3f: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 42: iload 2
      // 43: ifne 70
      // 46: goto 53
      // 49: ldc2_w 7320509666714509770
      // 4c: lload 0
      // 4d: invokedynamic ï (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/QD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 52: athrow
      // 53: ifeq 73
      // 56: goto 63
      // 59: ldc2_w 7320509666714509770
      // 5c: lload 0
      // 5d: invokedynamic ï (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/QD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 62: athrow
      // 63: sipush 3288
      // 66: ldc2_w 4508361973622122363
      // 69: lload 0
      // 6a: lxor
      // 6b: invokedynamic h (IJ)I bsm=a/QD.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 70: goto 80
      // 73: sipush 23814
      // 76: ldc2_w 4670996809661839014
      // 79: lload 0
      // 7a: lxor
      // 7b: invokedynamic h (IJ)I bsm=a/QD.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 80: istore 3
      // 81: iload 3
      // 82: anewarray 115
      // 85: astore 4
      // 87: bipush 0
      // 88: istore 5
      // 8a: iload 5
      // 8c: iload 3
      // 8d: if_icmpge c2
      // 90: aload 4
      // 92: iload 5
      // 94: iload 5
      // 96: sipush 7572
      // 99: ldc2_w 576552705589789975
      // 9c: lload 0
      // 9d: lxor
      // 9e: invokedynamic s (IJ)Ljava/lang/String; bsm=a/QD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a3: swap
      // a4: invokedynamic makeConcatWithConstants (Ljava/lang/String;I)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // a9: aastore
      // aa: iload 2
      // ab: ifne c7
      // ae: iinc 5 1
      // b1: iload 2
      // b2: ifeq 8a
      // b5: goto c2
      // b8: ldc2_w 7320509666714509770
      // bb: lload 0
      // bc: invokedynamic ï (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/QD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c1: athrow
      // c2: aload 4
      // c4: putstatic a/QD.w [Ljava/lang/String;
      // c7: getstatic a/QD.w [Ljava/lang/String;
      // ca: areturn
      // try (8 -> 12): 13 java/lang/MatchException
      // try (11 -> 28): 29 java/lang/MatchException
      // try (17 -> 34): 35 java/lang/MatchException
      // try (59 -> 75): 76 java/lang/MatchException
   }

   public static RenderPipeline J(gv var0) {
      long var1 = a ^ 73745595085707L;
      long var3 = var1 ^ 84792053861098L;
      int var5 = c<"ï">(-7220645483521444536L, var1);

      label27: {
         try {
            if (var5 != 0) {
               return (RenderPipeline)var0;
            }

            if (var0 instanceof n_) {
               break label27;
            }
         } catch (MatchException var7) {
            throw c<"ï">(var7, -7220406644702896234L, var1);
         }

         return A.computeIfAbsent(var0.y(), var3x -> {
            var3 = a ^ var3;
            long var4 = var3 ^ 124091243196140L;
            return M(new Object[]{var4, var0});
         });
      }

      n_ var6 = (n_)var0;
      return P[var6.ordinal()];
   }

   public static void x() {
      A.clear();
   }

   public static void H() {
      long var0 = a ^ 20267842715884L;
      long var2 = var0 ^ 117810680119072L;
      int var10000 = c<"ï">(-1680884668464658897L, var0);
      on.A();
      int var4 = var10000;

      for (n_ var8 : n_.values()) {
         P[var8.ordinal()] = M(new Object[]{var2, var8});
         if (var4 != 0) {
            break;
         }
      }
   }

   private static RenderPipeline M(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 0
      // 001: dup
      // 002: bipush 1
      // 003: aaload
      // 004: checkcast a/gv
      // 007: astore 1
      // 008: dup
      // 009: bipush 0
      // 00a: aaload
      // 00b: checkcast java/lang/Long
      // 00e: invokevirtual java/lang/Long.longValue ()J
      // 011: lstore 2
      // 012: pop
      // 013: getstatic a/QD.a J
      // 016: lload 2
      // 017: lxor
      // 018: lstore 2
      // 019: lload 2
      // 01a: dup2
      // 01b: ldc2_w 104511876045814
      // 01e: lxor
      // 01f: lstore 4
      // 021: dup2
      // 022: ldc2_w 32919680150737
      // 025: lxor
      // 026: lstore 6
      // 028: dup2
      // 029: ldc2_w 73852863482908
      // 02c: lxor
      // 02d: lstore 8
      // 02f: pop2
      // 030: ldc2_w -14318998051843762
      // 033: lload 2
      // 034: invokedynamic ï (JJ)I bsm=a/QD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 039: lload 8
      // 03b: aload 1
      // 03c: bipush 2
      // 03d: anewarray 4
      // 040: dup_x1
      // 041: swap
      // 042: bipush 1
      // 043: swap
      // 044: aastore
      // 045: dup_x2
      // 046: dup_x2
      // 047: pop
      // 048: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 04b: bipush 0
      // 04c: swap
      // 04d: aastore
      // 04e: invokestatic a/QD.V ([Ljava/lang/Object;)La/Fa;
      // 051: astore 11
      // 053: istore 10
      // 055: aload 1
      // 056: iload 10
      // 058: ifne 0c0
      // 05b: invokeinterface a/gv.a ()La/a5; 1
      // 060: ifnull 0bf
      // 063: goto 070
      // 066: ldc2_w -14131286521840752
      // 069: lload 2
      // 06a: invokedynamic ï (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/QD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06f: athrow
      // 070: aload 11
      // 072: aload 1
      // 073: invokeinterface a/gv.a ()La/a5; 1
      // 078: lload 6
      // 07a: dup2_x1
      // 07b: pop2
      // 07c: bipush 2
      // 07d: anewarray 4
      // 080: dup_x1
      // 081: swap
      // 082: bipush 1
      // 083: swap
      // 084: aastore
      // 085: dup_x2
      // 086: dup_x2
      // 087: pop
      // 088: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 08b: bipush 0
      // 08c: swap
      // 08d: aastore
      // 08e: invokestatic a/QD.T ([Ljava/lang/Object;)Lcom/mojang/blaze3d/vertex/VertexFormat;
      // 091: aload 1
      // 092: invokeinterface a/gv.r ()La/KV; 1
      // 097: lload 4
      // 099: bipush 2
      // 09a: anewarray 4
      // 09d: dup_x2
      // 09e: dup_x2
      // 09f: pop
      // 0a0: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0a3: bipush 1
      // 0a4: swap
      // 0a5: aastore
      // 0a6: dup_x1
      // 0a7: swap
      // 0a8: bipush 0
      // 0a9: swap
      // 0aa: aastore
      // 0ab: invokestatic a/QD.V ([Ljava/lang/Object;)Lcom/mojang/blaze3d/PrimitiveTopology;
      // 0ae: invokevirtual a/Fa.v (Lcom/mojang/blaze3d/vertex/VertexFormat;Lcom/mojang/blaze3d/PrimitiveTopology;)La/Fa;
      // 0b1: pop
      // 0b2: goto 0bf
      // 0b5: ldc2_w -14131286521840752
      // 0b8: lload 2
      // 0b9: invokedynamic ï (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/QD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0be: athrow
      // 0bf: aload 1
      // 0c0: iload 10
      // 0c2: lload 2
      // 0c3: lconst_0
      // 0c4: lcmp
      // 0c5: iflt 109
      // 0c8: ifne 107
      // 0cb: invokeinterface a/gv.o ()La/dz; 1
      // 0d0: ifnull 106
      // 0d3: goto 0e0
      // 0d6: ldc2_w -14131286521840752
      // 0d9: lload 2
      // 0da: invokedynamic ï (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/QD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0df: athrow
      // 0e0: aload 11
      // 0e2: bipush 1
      // 0e3: aload 1
      // 0e4: invokeinterface a/gv.o ()La/dz; 1
      // 0e9: bipush 1
      // 0ea: anewarray 4
      // 0ed: dup_x1
      // 0ee: swap
      // 0ef: bipush 0
      // 0f0: swap
      // 0f1: aastore
      // 0f2: invokestatic a/QD.a ([Ljava/lang/Object;)Lcom/mojang/blaze3d/vertex/VertexFormat;
      // 0f5: invokevirtual a/Fa.a (ILcom/mojang/blaze3d/vertex/VertexFormat;)La/Fa;
      // 0f8: pop
      // 0f9: goto 106
      // 0fc: ldc2_w -14131286521840752
      // 0ff: lload 2
      // 100: invokedynamic ï (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/QD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 105: athrow
      // 106: aload 1
      // 107: iload 10
      // 109: ifne 150
      // 10c: invokeinterface a/gv.J ()Ljava/lang/String; 1
      // 111: ifnull 143
      // 114: goto 121
      // 117: ldc2_w -14131286521840752
      // 11a: lload 2
      // 11b: invokedynamic ï (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/QD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 120: athrow
      // 121: aload 11
      // 123: aload 1
      // 124: invokeinterface a/gv.J ()Ljava/lang/String; 1
      // 129: invokevirtual a/Fa.f (Ljava/lang/String;)La/Fa;
      // 12c: aload 1
      // 12d: invokeinterface a/gv.J ()Ljava/lang/String; 1
      // 132: invokevirtual a/Fa.F (Ljava/lang/String;)La/Fa;
      // 135: pop
      // 136: goto 143
      // 139: ldc2_w -14131286521840752
      // 13c: lload 2
      // 13d: invokedynamic ï (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/QD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 142: athrow
      // 143: aload 11
      // 145: aload 1
      // 146: invokeinterface a/gv.t ()La/CPx; 1
      // 14b: invokevirtual a/Fa.Q (La/CPx;)La/Fa;
      // 14e: pop
      // 14f: aload 1
      // 150: invokeinterface a/gv.d ()Ljava/util/List; 1
      // 155: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 15a: astore 12
      // 15c: aload 12
      // 15e: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 163: ifeq 19d
      // 166: aload 12
      // 168: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 16d: checkcast java/lang/String
      // 170: astore 13
      // 172: lload 2
      // 173: lconst_1
      // 174: lcmp
      // 175: iflt 185
      // 178: aload 11
      // 17a: aload 13
      // 17c: invokevirtual a/Fa.c (Ljava/lang/String;)La/Fa;
      // 17f: iload 10
      // 181: ifne 22e
      // 184: pop
      // 185: iload 10
      // 187: ifeq 15c
      // 18a: lconst_1
      // 18b: lload 2
      // 18c: lcmp
      // 18d: ifge 178
      // 190: goto 19d
      // 193: ldc2_w -14131286521840752
      // 196: lload 2
      // 197: invokedynamic ï (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/QD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19c: athrow
      // 19d: aload 1
      // 19e: lconst_0
      // 19f: lload 2
      // 1a0: lcmp
      // 1a1: ifgt 208
      // 1a4: iload 10
      // 1a6: ifne 208
      // 1a9: invokeinterface a/gv.i ()Z 1
      // 1ae: ifeq 207
      // 1b1: goto 1be
      // 1b4: ldc2_w -14131286521840752
      // 1b7: lload 2
      // 1b8: invokedynamic ï (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/QD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bd: athrow
      // 1be: invokestatic a/QD.p ()[Ljava/lang/String;
      // 1c1: astore 12
      // 1c3: aload 12
      // 1c5: arraylength
      // 1c6: istore 13
      // 1c8: bipush 0
      // 1c9: istore 14
      // 1cb: iload 14
      // 1cd: iload 13
      // 1cf: if_icmpge 207
      // 1d2: aload 12
      // 1d4: iload 14
      // 1d6: aaload
      // 1d7: astore 15
      // 1d9: lconst_1
      // 1da: lload 2
      // 1db: lcmp
      // 1dc: ifge 1ec
      // 1df: aload 11
      // 1e1: iload 10
      // 1e3: ifne 22e
      // 1e6: aload 15
      // 1e8: invokevirtual a/Fa.c (Ljava/lang/String;)La/Fa;
      // 1eb: pop
      // 1ec: iload 10
      // 1ee: iinc 14 1
      // 1f1: ifeq 1cb
      // 1f4: lload 2
      // 1f5: lconst_0
      // 1f6: lcmp
      // 1f7: ifle 1df
      // 1fa: goto 207
      // 1fd: ldc2_w -14131286521840752
      // 200: lload 2
      // 201: invokedynamic ï (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/QD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 206: athrow
      // 207: aload 1
      // 208: invokeinterface a/gv.s ()La/RX; 1
      // 20d: ifnull 22c
      // 210: aload 11
      // 212: aload 1
      // 213: invokeinterface a/gv.s ()La/RX; 1
      // 218: invokestatic a/FL.R (La/RX;)La/dv;
      // 21b: invokevirtual a/Fa.W (La/dv;)La/Fa;
      // 21e: pop
      // 21f: goto 22c
      // 222: ldc2_w -14131286521840752
      // 225: lload 2
      // 226: invokedynamic ï (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/QD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22b: athrow
      // 22c: aload 11
      // 22e: invokevirtual a/Fa.n ()Lcom/mojang/blaze3d/pipeline/RenderPipeline;
      // 231: areturn
      // try (53 -> 58): 59 java/lang/MatchException
      // try (56 -> 104): 105 java/lang/MatchException
      // try (110 -> 118): 119 java/lang/MatchException
      // try (116 -> 137): 138 java/lang/MatchException
      // try (143 -> 147): 148 java/lang/MatchException
      // try (145 -> 160): 161 java/lang/MatchException
      // try (185 -> 193): 198 java/lang/MatchException
      // try (202 -> 211): 212 java/lang/MatchException
      // try (234 -> 243): 248 java/lang/MatchException
      // try (253 -> 261): 262 java/lang/MatchException
   }

   private static Fa V(Object[] var0) {
      gv var1 = (gv)var0[1];
      long var2 = (Long)var0[0];
      var2 = a ^ var2;

      try {
         switch (j3.B[var1.q().ordinal()]) {
            case 1:
               return Fa.F(var1.y());
            case 2:
               return Fa.F(var1.y(), m);
            case 3:
               return Fa.F(var1.y(), T);
            case 4:
               return Fa.F(var1.y(), X);
            default:
               throw new MatchException(null, null);
         }
      } catch (MatchException var4) {
         throw c<"ï">(var4, 6597930801851981773L, var2);
      }
   }

   private static VertexFormat T(Object[] var0) {
      long var2 = (Long)var0[0];
      var2 = a ^ var2;

      try {
         switch (j3.x[((a5)var0[1]).ordinal()]) {
            case 1:
               return DefaultVertexFormat.POSITION;
            case 2:
               return DefaultVertexFormat.POSITION_COLOR;
            case 3:
               return DefaultVertexFormat.POSITION_TEX;
            case 4:
               return DefaultVertexFormat.POSITION_TEX_COLOR;
            case 5:
               return DefaultVertexFormat.POSITION_COLOR_TEX_LIGHTMAP;
            default:
               throw new MatchException(null, null);
         }
      } catch (MatchException var4) {
         throw c<"ï">(var4, -4945566189450936576L, var2);
      }
   }

   private static PrimitiveTopology V(Object[] var0) {
      long var1 = (Long)var0[1];
      var1 = a ^ var1;

      try {
         switch (j3.e[((KV)var0[0]).ordinal()]) {
            case 1:
               return PrimitiveTopology.QUADS;
            case 2:
               return PrimitiveTopology.TRIANGLES;
            case 3:
               return PrimitiveTopology.TRIANGLE_STRIP;
            case 4:
               return PrimitiveTopology.TRIANGLE_FAN;
            case 5:
               return PrimitiveTopology.DEBUG_LINES;
            default:
               throw new MatchException(null, null);
         }
      } catch (MatchException var3) {
         throw c<"ï">(var3, -3712493049315571673L, var1);
      }
   }

   private static VertexFormat a(Object[] var0) {
      return I.get(var0[0]);
   }

   private static Map R(Object[] var0) {
      long var1 = (Long)var0[0];
      var1 = a ^ var1;
      long var3 = var1 ^ 92830539252291L;
      EnumMap var5 = new EnumMap<>(dz.class);

      for (dz var9 : dz.values()) {
         Builder var10 = VertexFormat.builder(1);
         Iterator var11 = var9.v().iterator();

         while (true) {
            if (var11.hasNext()) {
               Object var10000 = var11.next();
               if (var1 <= 0L) {
                  break;
               }

               Gb var12 = (Gb)var10000;
               var10.addAttribute(var12.kX(), R(new Object[]{var12.Oq(), var3}));
               if (var1 >= 0L) {
                  continue;
               }
            }

            var5.put(var9, var10.build());
            break;
         }

         if (1L >= var1) {
            break;
         }
      }

      return Map.copyOf(var5);
   }

   private static GpuFormat R(Object[] var0) {
      long var1 = (Long)var0[1];
      var1 = a ^ var1;

      try {
         switch (j3.f[((et)var0[0]).ordinal()]) {
            case 1:
               return GpuFormat.RGBA32_FLOAT;
            case 2:
               return GpuFormat.RGBA8_UNORM;
            case 3:
               return GpuFormat.RGBA32_UINT;
            default:
               throw new MatchException(null, null);
         }
      } catch (MatchException var3) {
         throw c<"ï">(var3, -7970645010091535041L, var1);
      }
   }

   static {
      long var20 = a ^ 137426496014622L;
      long var22 = var20 ^ 10429917622911L;
      a();
      Cipher var11;
      Cipher var10000 = var11 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)(var20 << var12 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var18 = new String[7];
      int var16 = 0;
      String var15 = "\u0016a!Å\u001a4\u001ezUçæÙªÆ:ý\u000frM¯v\u000f§< ÀGN\u009cÇhoX\u0006í0*gáêÛ!)\u0081\u008al\u0098\u001aÜ5\u0017¼¶ç\u008c£{ ,ÎÆ\u0083vXEíNÑw¼\u0000Ô\u0098Zp¨\u0095Ä*®\u0093dä\u0000¡w Çá8(Y-¡B\u0095\u0013jÐÄ\u008aq;MRG9nO\u00adFSÂ\u000e±\\×\u0005Í \u008a½Ë\u0095\u0010\u0014/\u0002jÄ=(\u001cË.B½ØJ® \u0094»ü´±ÌÄ\u0083!\u00185±NS\u008a\u0016µ²ûD\u009a\u009bõöè\u008d\u00ad?¤WO";
      int var17 = "\u0016a!Å\u001a4\u001ezUçæÙªÆ:ý\u000frM¯v\u000f§< ÀGN\u009cÇhoX\u0006í0*gáêÛ!)\u0081\u008al\u0098\u001aÜ5\u0017¼¶ç\u008c£{ ,ÎÆ\u0083vXEíNÑw¼\u0000Ô\u0098Zp¨\u0095Ä*®\u0093dä\u0000¡w Çá8(Y-¡B\u0095\u0013jÐÄ\u008aq;MRG9nO\u00adFSÂ\u000e±\\×\u0005Í \u008a½Ë\u0095\u0010\u0014/\u0002jÄ=(\u001cË.B½ØJ® \u0094»ü´±ÌÄ\u0083!\u00185±NS\u008a\u0016µ²ûD\u009a\u009bõöè\u008d\u00ad?¤WO"
         .length();
      char var14 = 24;
      int var26 = -1;

      label54:
      while (true) {
         String var27 = var15.substring(++var26, var26 + var14);
         int var10001 = -1;

         while (true) {
            byte[] var19 = var11.doFinal(var27.getBytes("ISO-8859-1"));
            String var38 = a(var19).intern();
            switch (var10001) {
               case 0:
                  var18[var16++] = var38;
                  if ((var26 += var14) >= var17) {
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
                     long[] var6 = new long[4];
                     int var3 = 0;
                     String var4 = "\u0002\u0082Q ÙGf\u0094\u0004Ö\u008f¦NDàÑ";
                     int var5 = "\u0002\u0082Q ÙGf\u0094\u0004Ö\u008f¦NDàÑ".length();
                     byte var2 = 0;

                     label36:
                     while (true) {
                        var10001 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
                        long[] var30 = var6;
                        var10001 = var3++;
                        long var42 = (var7[0] & 255L) << 56
                           | (var7[1] & 255L) << 48
                           | (var7[2] & 255L) << 40
                           | (var7[3] & 255L) << 32
                           | (var7[4] & 255L) << 24
                           | (var7[5] & 255L) << 16
                           | (var7[6] & 255L) << 8
                           | var7[7] & 255L;
                        byte var45 = -1;

                        while (true) {
                           long var8 = var42;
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
                           long var47 = (var10[0] & 255L) << 56
                              | (var10[1] & 255L) << 48
                              | (var10[2] & 255L) << 40
                              | (var10[3] & 255L) << 32
                              | (var10[4] & 255L) << 24
                              | (var10[5] & 255L) << 16
                              | (var10[6] & 255L) << 8
                              | var10[7] & 255L;
                           switch (var45) {
                              case 0:
                                 var30[var10001] = var47;
                                 if (var2 >= var5) {
                                    e = var6;
                                    f = new ConcurrentHashMap();
                                    F = b<"h">(7112, var20 ^ 1499261015339316387L);
                                    r = b<"h">(16674, var20 ^ 6630127861003775562L);
                                    m = RenderPipeline.builder(new Snippet[0])
                                       .withBindGroupLayout(
                                          BindGroupLayout.builder()
                                             .withUniform(a<"s">(13336, 5694154384487147604L ^ var20), UniformType.UNIFORM_BUFFER)
                                             .withUniform(a<"s">(19101, 764222070692484820L ^ var20), UniformType.UNIFORM_BUFFER)
                                             .build()
                                       )
                                       .buildSnippet();
                                    T = RenderPipeline.builder(new Snippet[]{m})
                                       .withVertexShader(a<"s">(10312, 3838813837300462595L ^ var20))
                                       .withFragmentShader(a<"s">(10312, 3838813837300462595L ^ var20))
                                       .withBindGroupLayout(BindGroupLayout.builder().withSampler(a<"s">(25114, 975167855647866450L ^ var20)).build())
                                       .withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT))
                                       .withVertexBinding(0, DefaultVertexFormat.POSITION_TEX_COLOR)
                                       .withPrimitiveTopology(PrimitiveTopology.QUADS)
                                       .withDepthStencilState(new DepthStencilState(CompareOp.ALWAYS_PASS, false))
                                       .buildSnippet();
                                    X = RenderPipeline.builder(new Snippet[]{m})
                                       .withVertexShader(a<"s">(23025, 2352608472409834940L ^ var20))
                                       .withFragmentShader(a<"s">(23025, 2352608472409834940L ^ var20))
                                       .withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT))
                                       .withDepthStencilState(new DepthStencilState(CompareOp.GREATER_THAN_OR_EQUAL, false))
                                       .withVertexBinding(0, DefaultVertexFormat.POSITION_COLOR)
                                       .withPrimitiveTopology(PrimitiveTopology.QUADS)
                                       .buildSnippet();
                                    I = R(new Object[]{var22});
                                    P = new RenderPipeline[n_.values().length];
                                    A = new ConcurrentHashMap<>();
                                    return;
                                 }
                                 break;
                              default:
                                 var30[var10001] = var47;
                                 if (var2 < var5) {
                                    continue label36;
                                 }

                                 var4 = "Ü»?\u0018\u001e±¯~\u001cæÿÛ~\u0017}\u009f";
                                 var5 = "Ü»?\u0018\u001e±¯~\u001cæÿÛ~\u0017}\u009f".length();
                                 var2 = 0;
                           }

                           byte var36 = var2;
                           var2 += 8;
                           var7 = var4.substring(var36, var2).getBytes("ISO-8859-1");
                           var30 = var6;
                           var10001 = var3++;
                           var42 = (var7[0] & 255L) << 56
                              | (var7[1] & 255L) << 48
                              | (var7[2] & 255L) << 40
                              | (var7[3] & 255L) << 32
                              | (var7[4] & 255L) << 24
                              | (var7[5] & 255L) << 16
                              | (var7[6] & 255L) << 8
                              | var7[7] & 255L;
                           var45 = 0;
                        }
                     }
                  }

                  var14 = var15.charAt(var26);
                  break;
               default:
                  var18[var16++] = var38;
                  if ((var26 += var14) < var17) {
                     var14 = var15.charAt(var26);
                     continue label54;
                  }

                  var15 = "Ü%öD\u0003Ä°!\u0087[\u0095áÂz¡\u0096Ùa%Û#«\u000eÅuËM\u0090b\u0087~ÙÈnÝ.»ã\u0000Ð\u0010ÊD1IÀ\u0004Ï\u008cß¥Ê\u009bµ\u0081ó¡";
                  var17 = "Ü%öD\u0003Ä°!\u0087[\u0095áÂz¡\u0096Ùa%Û#«\u000eÅuËM\u0090b\u0087~ÙÈnÝ.»ã\u0000Ð\u0010ÊD1IÀ\u0004Ï\u008cß¥Ê\u009bµ\u0081ó¡".length();
                  var14 = '(';
                  var26 = -1;
            }

            var27 = var15.substring(++var26, var26 + var14);
            var10001 = 0;
         }
      }
   }

   private static MatchException a(MatchException var0) {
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 15639;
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
         throw new RuntimeException("a/QD", var11);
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
         throw new RuntimeException("a/QD" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 20023;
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
         throw new RuntimeException("a/QD", var15);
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
         throw new RuntimeException("a/QD" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 62;
         case 1 -> 3;
         case 2 -> 46;
         case 3 -> 40;
         case 4 -> 35;
         case 5 -> 38;
         case 6 -> 41;
         case 7 -> 31;
         case 8 -> 15;
         case 9 -> 61;
         case 10 -> 32;
         case 11 -> 36;
         case 12 -> 13;
         case 13 -> 58;
         case 14 -> 44;
         case 15 -> 27;
         case 16 -> 2;
         case 17 -> 57;
         case 18 -> 29;
         case 19 -> 24;
         case 20 -> 34;
         case 21 -> 45;
         case 22 -> 1;
         case 23 -> 49;
         case 24 -> 21;
         case 25 -> 33;
         case 26 -> 20;
         case 27 -> 5;
         case 28 -> 0;
         case 29 -> 43;
         case 30 -> 16;
         case 31 -> 56;
         case 32 -> 8;
         case 33 -> 12;
         case 34 -> 55;
         case 35 -> 14;
         case 36 -> 28;
         case 37 -> 7;
         case 38 -> 53;
         case 39 -> 39;
         case 40 -> 63;
         case 41 -> 23;
         case 42 -> 60;
         case 43 -> 11;
         case 44 -> 19;
         case 45 -> 4;
         case 46 -> 30;
         case 47 -> 37;
         case 48 -> 18;
         case 49 -> 54;
         case 50 -> 10;
         case 51 -> 22;
         case 52 -> 26;
         case 53 -> 9;
         case 54 -> 42;
         case 55 -> 52;
         case 56 -> 59;
         case 57 -> 6;
         case 58 -> 48;
         case 59 -> 51;
         case 60 -> 25;
         case 61 -> 50;
         case 62 -> 47;
         default -> 17;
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
      h[0] = "(bn~";
      h[1] = "(9*R:\n#6;\u001dY\u00076;4vl\u0005'((Z{\b";
      h[2] = "l0T}W";
      h[3] = int.class;
      i[3] = "java/lang/Integer";
      h[4] = "F\u0005QIG\u001aM\n@\u0006&\u0014F\u0001D\\";
      h[5] = "\u0007|{\u0005*1\u0006\u007fk\rTH>'e\u001dn{\u000flv\u0013m\t";
      h[6] = "{\u001b\u0001y\u0012\"!D\u0018\u0007\u0014AxGGx\u0019~8\u0010@u}x}E\u0006cB8*B\u000b\u0007";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = h[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(i[var4], false, QD.class.getClassLoader());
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
            var12 = b(297558722480286L, 0L);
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
            var23 = b(297558722480286L, 0L);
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
            var23 = b(297558722480286L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 252 && var8 != 205 && var8 != 248 && var8 != 'j') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)h[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 204) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 239) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)h[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 252) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 205) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 248) {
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
         throw new RuntimeException("a/QD" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
