package a;

import com.mojang.blaze3d.IndexType;
import com.mojang.blaze3d.PrimitiveTopology;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.pipeline.BindGroupLayout;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.pipeline.BindGroupLayout.UniformDescription;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.systems.RenderSystem.AutoStorageIndexBuffer;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.MeshData;
import com.mojang.blaze3d.vertex.MeshData.DrawState;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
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
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector4f;
import org.joml.Vector4fc;

public class C {
   private static final ThreadLocal<CJx> C;
   private static final ThreadLocal<CJx> k;
   private static final ThreadLocal<CJx> l;
   private static final ThreadLocal<RenderTarget> M;
   private static final Rs o;
   private static final Map<RenderPipeline, Set<String>> z;
   private static Gg I;
   private static Gg N;
   private static long q;
   private static long J;
   private static final Gg[] e;
   private static float A;
   private static float U;
   private static final Optional<Vector4fc> v;
   private static final Matrix4f Y;
   private static final Matrix4f F;
   private static final Vector3f P;
   private static final Matrix4f G;
   private static final long a = odd.jr(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final long[] f;
   private static final ConcurrentMap g;
   private static final Map h;
   private static final Object[] i = new Object[13];
   private static final String[] j = new String[13];

   public static void z(C0J param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/C.a J
      // 03: ldc2_w 22582889641573
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -7988575686598376207
      // 0b: lload 1
      // 0c: invokedynamic Ü (JJ)I bsm=a/C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 3
      // 12: aload 0
      // 13: iload 3
      // 14: ifeq 55
      // 17: instanceof a/sK
      // 1a: ifeq 54
      // 1d: goto 2a
      // 20: ldc2_w -7988649084923695228
      // 23: lload 1
      // 24: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: athrow
      // 2a: invokestatic a/Hm.Q ()Z
      // 2d: ifeq 4d
      // 30: goto 3d
      // 33: ldc2_w -7988649084923695228
      // 36: lload 1
      // 37: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c: athrow
      // 3d: invokestatic a/oR.W ()V
      // 40: goto 4d
      // 43: ldc2_w -7988649084923695228
      // 46: lload 1
      // 47: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c: athrow
      // 4d: aload 0
      // 4e: invokeinterface a/C0J.k ()V 1
      // 53: return
      // 54: aload 0
      // 55: invokestatic a/Hm.q (La/C0J;)V
      // 58: return
      // try (8 -> 13): 14 java/lang/IllegalArgumentException
      // try (11 -> 20): 21 java/lang/IllegalArgumentException
      // try (18 -> 26): 27 java/lang/IllegalArgumentException
   }

   public static void P(Runnable var0) {
      Hm.q(new Cy(oR.w(var0)));
   }

   public static void U(Runnable param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/C.a J
      // 003: ldc2_w 130194899697252
      // 006: lxor
      // 007: lstore 1
      // 008: lload 1
      // 009: dup2
      // 00a: ldc2_w 30758375281366
      // 00d: lxor
      // 00e: lstore 3
      // 00f: dup2
      // 010: ldc2_w 72033638725860
      // 013: lxor
      // 014: lstore 5
      // 016: pop2
      // 017: ldc2_w -7412053380684556234
      // 01a: lload 1
      // 01b: invokedynamic Ü (JJ)I bsm=a/C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 020: getstatic a/C.C Ljava/lang/ThreadLocal;
      // 023: invokevirtual java/lang/ThreadLocal.get ()Ljava/lang/Object;
      // 026: checkcast a/CJx
      // 029: astore 8
      // 02b: istore 7
      // 02d: aload 8
      // 02f: iload 7
      // 031: ifne 05e
      // 034: ifnull 055
      // 037: goto 044
      // 03a: ldc2_w -7411800070284269691
      // 03d: lload 1
      // 03e: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 043: athrow
      // 044: aload 0
      // 045: invokeinterface java/lang/Runnable.run ()V 1
      // 04a: return
      // 04b: ldc2_w -7411800070284269691
      // 04e: lload 1
      // 04f: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 054: athrow
      // 055: getstatic a/C.k Ljava/lang/ThreadLocal;
      // 058: invokevirtual java/lang/ThreadLocal.get ()Ljava/lang/Object;
      // 05b: checkcast a/CJx
      // 05e: astore 9
      // 060: iload 7
      // 062: getstatic a/C.C Ljava/lang/ThreadLocal;
      // 065: aload 9
      // 067: invokevirtual java/lang/ThreadLocal.set (Ljava/lang/Object;)V
      // 06a: bipush 0
      // 06b: istore 10
      // 06d: ifne 09e
      // 070: aload 0
      // 071: invokeinterface java/lang/Runnable.run ()V 1
      // 076: bipush 1
      // 077: istore 10
      // 079: iload 10
      // 07b: ifeq 0a3
      // 07e: aload 9
      // 080: lload 3
      // 081: bipush 1
      // 082: anewarray 4
      // 085: dup_x2
      // 086: dup_x2
      // 087: pop
      // 088: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 08b: bipush 0
      // 08c: swap
      // 08d: aastore
      // 08e: invokevirtual a/CJx.a ([Ljava/lang/Object;)V
      // 091: goto 09e
      // 094: ldc2_w -7411800070284269691
      // 097: lload 1
      // 098: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09d: athrow
      // 09e: iload 7
      // 0a0: ifeq 0c4
      // 0a3: aload 9
      // 0a5: lload 5
      // 0a7: bipush 1
      // 0a8: anewarray 4
      // 0ab: dup_x2
      // 0ac: dup_x2
      // 0ad: pop
      // 0ae: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0b1: bipush 0
      // 0b2: swap
      // 0b3: aastore
      // 0b4: invokevirtual a/CJx.X ([Ljava/lang/Object;)V
      // 0b7: goto 0c4
      // 0ba: ldc2_w -7411800070284269691
      // 0bd: lload 1
      // 0be: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c3: athrow
      // 0c4: getstatic a/C.C Ljava/lang/ThreadLocal;
      // 0c7: aconst_null
      // 0c8: invokevirtual java/lang/ThreadLocal.set (Ljava/lang/Object;)V
      // 0cb: goto 0da
      // 0ce: astore 11
      // 0d0: getstatic a/C.C Ljava/lang/ThreadLocal;
      // 0d3: aconst_null
      // 0d4: invokevirtual java/lang/ThreadLocal.set (Ljava/lang/Object;)V
      // 0d7: aload 11
      // 0d9: athrow
      // 0da: goto 148
      // 0dd: astore 12
      // 0df: iload 7
      // 0e1: ifne 109
      // 0e4: iload 10
      // 0e6: ifeq 10e
      // 0e9: aload 9
      // 0eb: lload 3
      // 0ec: bipush 1
      // 0ed: anewarray 4
      // 0f0: dup_x2
      // 0f1: dup_x2
      // 0f2: pop
      // 0f3: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0f6: bipush 0
      // 0f7: swap
      // 0f8: aastore
      // 0f9: invokevirtual a/CJx.a ([Ljava/lang/Object;)V
      // 0fc: goto 109
      // 0ff: ldc2_w -7411800070284269691
      // 102: lload 1
      // 103: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 108: athrow
      // 109: iload 7
      // 10b: ifeq 12f
      // 10e: aload 9
      // 110: lload 5
      // 112: bipush 1
      // 113: anewarray 4
      // 116: dup_x2
      // 117: dup_x2
      // 118: pop
      // 119: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 11c: bipush 0
      // 11d: swap
      // 11e: aastore
      // 11f: invokevirtual a/CJx.X ([Ljava/lang/Object;)V
      // 122: goto 12f
      // 125: ldc2_w -7411800070284269691
      // 128: lload 1
      // 129: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12e: athrow
      // 12f: getstatic a/C.C Ljava/lang/ThreadLocal;
      // 132: aconst_null
      // 133: invokevirtual java/lang/ThreadLocal.set (Ljava/lang/Object;)V
      // 136: goto 145
      // 139: astore 13
      // 13b: getstatic a/C.C Ljava/lang/ThreadLocal;
      // 13e: aconst_null
      // 13f: invokevirtual java/lang/ThreadLocal.set (Ljava/lang/Object;)V
      // 142: aload 13
      // 144: athrow
      // 145: aload 12
      // 147: athrow
      // 148: return
      // try (72 -> 86): 87 java/lang/IllegalArgumentException
      // try (53 -> 67): 68 java/lang/IllegalArgumentException
      // try (25 -> 34): 34 java/lang/IllegalArgumentException
      // try (22 -> 26): 27 java/lang/IllegalArgumentException
      // try (53 -> 91): 95 null
      // try (95 -> 96): 95 null
      // try (49 -> 53): 102 null
      // try (124 -> 138): 139 java/lang/IllegalArgumentException
      // try (105 -> 119): 120 java/lang/IllegalArgumentException
      // try (105 -> 143): 147 null
      // try (147 -> 148): 147 null
      // try (102 -> 105): 102 null
   }

   public static void H() {
      long var0 = a ^ 80928782147432L;
      long var2 = var0 ^ 39627817284570L;
      int var10000 = c<"Ü">(4048663146337529340L, var0);
      CJx var5 = C.get();
      int var4 = var10000;

      label20: {
         try {
            var7 = var5;
            if (var4 == 0) {
               break label20;
            }

            if (var5 == null) {
               return;
            }
         } catch (IllegalArgumentException var6) {
            throw c<"Ü">(var6, 4048666696713307785L, var0);
         }

         var7 = var5;
      }

      var7.a(new Object[]{var2});
   }

   private static void o(Object[] var0) {
      Hm.Q();
      H();
   }

   public static GpuTextureView l(RenderTarget var0) {
      long var1 = a ^ 68969892198954L;
      int var3 = c<"Ü">(6732125440716283000L, var1);

      label33: {
         try {
            if (var3 != 0) {
               return var0.getColorTextureView();
            }

            if (var0 instanceof jf) {
               break label33;
            }
         } catch (IllegalArgumentException var5) {
            throw c<"Ü">(var5, 6732239087898354635L, var1);
         }

         return var0.getColorTextureView();
      }

      jf var4 = (jf)var0;
      return var4.M();
   }

   static Optional Y(Object[] param0) {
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
      // 0e: checkcast com/mojang/blaze3d/pipeline/RenderTarget
      // 11: astore 1
      // 12: pop
      // 13: getstatic a/C.a J
      // 16: lload 2
      // 17: lxor
      // 18: lstore 2
      // 19: ldc2_w 8429710802956432873
      // 1c: lload 2
      // 1d: invokedynamic Ü (JJ)I bsm=a/C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22: istore 4
      // 24: aload 1
      // 25: iload 4
      // 27: ifne 4b
      // 2a: instanceof a/jf
      // 2d: ifeq 68
      // 30: goto 3d
      // 33: ldc2_w 8429822555649493594
      // 36: lload 2
      // 37: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c: athrow
      // 3d: aload 1
      // 3e: goto 4b
      // 41: ldc2_w 8429822555649493594
      // 44: lload 2
      // 45: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a: athrow
      // 4b: checkcast a/jf
      // 4e: astore 5
      // 50: aload 5
      // 52: invokevirtual a/jf.m ()Z
      // 55: ifeq 68
      // 58: getstatic a/C.v Ljava/util/Optional;
      // 5b: goto 6b
      // 5e: ldc2_w 8429822555649493594
      // 61: lload 2
      // 62: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 67: athrow
      // 68: invokestatic java/util/Optional.empty ()Ljava/util/Optional;
      // 6b: areturn
      // try (21 -> 26): 27 java/lang/IllegalArgumentException
      // try (24 -> 32): 33 java/lang/IllegalArgumentException
      // try (39 -> 44): 44 java/lang/IllegalArgumentException
   }

   private static boolean O(Object[] var0) {
      long var2 = (Long)var0[2];
      int var1 = (Integer)var0[0];
      RenderTarget var4 = (RenderTarget)var0[1];
      long var5 = ((long)var1 << 32 | var2 << 32 >>> 32) ^ a;
      int var7 = c<"Ü">(6931615883879686439L, var5);

      try {
         boolean var10000 = var4 instanceof jf;
         if (var7 != 0) {
            return var10000;
         }

         if (!var10000) {
            return true;
         }
      } catch (IllegalArgumentException var10) {
         throw c<"Ü">(var10, 6931862571976187540L, var5);
      }

      jf var8 = (jf)var4;

      try {
         if (var7 != 0) {
            return var8.useDepth;
         }

         if (!var8.useDepth) {
            return true;
         }
      } catch (IllegalArgumentException var9) {
         throw c<"Ü">(var9, 6931862571976187540L, var5);
      }

      return false;
   }

   public static boolean v(RenderTarget var0, Runnable var1) {
      long var2 = a ^ 19934143448760L;
      int var10000 = c<"Ü">(-2161756315151748052L, var2);
      o(new Object[0]);
      long var5 = q;
      y(var0, var1);
      int var4 = var10000;

      try {
         long var9;
         var10000 = (var9 = q - var5) == 0L ? 0 : (var9 < 0L ? -1 : 1);
         if (var4 == 0) {
            return (boolean)var10000;
         }

         if (var10000) {
            return true;
         }
      } catch (IllegalArgumentException var7) {
         throw c<"Ü">(var7, -2161838514872197287L, var2);
      }

      return false;
   }

   public static void y(RenderTarget param0, Runnable param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/C.a J
      // 03: ldc2_w 140624816075773
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -7729712079659908759
      // 0b: lload 2
      // 0c: invokedynamic Ü (JJ)I bsm=a/C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 4
      // 13: aload 0
      // 14: iload 4
      // 16: ifeq 45
      // 19: ifnonnull 3c
      // 1c: goto 29
      // 1f: ldc2_w -7729594679461172708
      // 22: lload 2
      // 23: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28: athrow
      // 29: new java/lang/IllegalArgumentException
      // 2c: dup
      // 2d: aconst_null
      // 2e: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 31: athrow
      // 32: ldc2_w -7729594679461172708
      // 35: lload 2
      // 36: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b: athrow
      // 3c: getstatic a/C.M Ljava/lang/ThreadLocal;
      // 3f: invokevirtual java/lang/ThreadLocal.get ()Ljava/lang/Object;
      // 42: checkcast com/mojang/blaze3d/pipeline/RenderTarget
      // 45: astore 5
      // 47: iload 4
      // 49: ifeq 93
      // 4c: aload 5
      // 4e: aload 0
      // 4f: if_acmpne 70
      // 52: goto 5f
      // 55: ldc2_w -7729594679461172708
      // 58: lload 2
      // 59: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e: athrow
      // 5f: aload 1
      // 60: invokeinterface java/lang/Runnable.run ()V 1
      // 65: return
      // 66: ldc2_w -7729594679461172708
      // 69: lload 2
      // 6a: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6f: athrow
      // 70: bipush 0
      // 71: anewarray 4
      // 74: invokestatic a/C.o ([Ljava/lang/Object;)V
      // 77: getstatic a/C.M Ljava/lang/ThreadLocal;
      // 7a: aload 0
      // 7b: invokevirtual java/lang/ThreadLocal.set (Ljava/lang/Object;)V
      // 7e: aload 1
      // 7f: invokeinterface java/lang/Runnable.run ()V 1
      // 84: bipush 0
      // 85: anewarray 4
      // 88: invokestatic a/C.o ([Ljava/lang/Object;)V
      // 8b: getstatic a/C.M Ljava/lang/ThreadLocal;
      // 8e: aload 5
      // 90: invokevirtual java/lang/ThreadLocal.set (Ljava/lang/Object;)V
      // 93: goto a3
      // 96: astore 6
      // 98: getstatic a/C.M Ljava/lang/ThreadLocal;
      // 9b: aload 5
      // 9d: invokevirtual java/lang/ThreadLocal.set (Ljava/lang/Object;)V
      // a0: aload 6
      // a2: athrow
      // a3: return
      // try (32 -> 43): 43 java/lang/IllegalArgumentException
      // try (30 -> 35): 36 java/lang/IllegalArgumentException
      // try (11 -> 22): 22 java/lang/IllegalArgumentException
      // try (8 -> 12): 13 java/lang/IllegalArgumentException
      // try (53 -> 58): 62 null
   }

   public static void F(RenderPipeline var0, MeshData var1, Consumer<RenderPass> var2) {
      c(new Object[]{DV.g, var0, var1, 4, var2});
   }

   public static void F(RenderPipeline var0, MeshData var1) {
      c(new Object[]{DV.g, var0, var1, 4, null});
   }

   public static void z(RenderPipeline var0, MeshData var1, Consumer<RenderPass> var2) {
      c(new Object[]{DV.r, var0, var1, 4, var2});
   }

   public static void r(RenderPipeline var0, MeshData var1) {
      c(new Object[]{DV.r, var0, var1, 4, null});
   }

   public static void d(RenderTarget var0, DV var1, RenderPipeline var2, MeshData var3, Consumer<RenderPass> var4) {
      long var5 = a ^ 22052304099292L;
      long var7 = var5 ^ 45897368971631L;
      j(new Object[]{var0, var1, var2, var3, var7, var4});
   }

   public static void p(RenderTarget var0, DV var1, RenderPipeline var2, MeshData var3) {
      long var4 = a ^ 83762479184192L;
      long var6 = var4 ^ 124924950611955L;
      j(new Object[]{var0, var1, var2, var3, var6, null});
   }

   public static void L(RenderTarget param0, RenderPipeline param1, MeshData param2, Consumer<RenderPass> param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/C.a J
      // 003: ldc2_w 24755380067775
      // 006: lxor
      // 007: lstore 4
      // 009: lload 4
      // 00b: dup2
      // 00c: ldc2_w 87794134935873
      // 00f: lxor
      // 010: lstore 6
      // 012: dup2
      // 013: ldc2_w 117242783765402
      // 016: lxor
      // 017: lstore 8
      // 019: dup2
      // 01a: ldc2_w 32310860643727
      // 01d: lxor
      // 01e: dup2
      // 01f: bipush 32
      // 021: lushr
      // 022: l2i
      // 023: istore 10
      // 025: dup2
      // 026: bipush 32
      // 028: lshl
      // 029: bipush 32
      // 02b: lushr
      // 02c: lstore 11
      // 02e: pop2
      // 02f: pop2
      // 030: ldc2_w 8860964560552442861
      // 033: lload 4
      // 035: invokedynamic Ü (JJ)I bsm=a/C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03a: invokestatic a/C.H ()V
      // 03d: istore 13
      // 03f: aload 1
      // 040: ifnull 068
      // 043: aload 0
      // 044: iload 13
      // 046: ifne 07a
      // 049: goto 057
      // 04c: ldc2_w 8861008126759945310
      // 04f: lload 4
      // 051: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 056: athrow
      // 057: ifnonnull 069
      // 05a: goto 068
      // 05d: ldc2_w 8861008126759945310
      // 060: lload 4
      // 062: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 067: athrow
      // 068: return
      // 069: aload 1
      // 06a: aload 0
      // 06b: invokestatic a/C0l.O (Lcom/mojang/blaze3d/pipeline/RenderPipeline;Lcom/mojang/blaze3d/pipeline/RenderTarget;)Lcom/mojang/blaze3d/pipeline/RenderTarget;
      // 06e: astore 0
      // 06f: aload 1
      // 070: iload 13
      // 072: ifne 07e
      // 075: invokestatic a/C0l.u (Lcom/mojang/blaze3d/pipeline/RenderPipeline;)Lcom/mojang/blaze3d/pipeline/RenderPipeline;
      // 078: astore 1
      // 079: aload 0
      // 07a: ifnull 081
      // 07d: aload 1
      // 07e: ifnonnull 082
      // 081: return
      // 082: aload 0
      // 083: invokestatic a/C.l (Lcom/mojang/blaze3d/pipeline/RenderTarget;)Lcom/mojang/blaze3d/textures/GpuTextureView;
      // 086: astore 14
      // 088: aload 14
      // 08a: ifnonnull 099
      // 08d: return
      // 08e: ldc2_w 8861008126759945310
      // 091: lload 4
      // 093: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 098: athrow
      // 099: invokestatic a/CJB.E ()Z
      // 09c: iload 13
      // 09e: ifne 0e2
      // 0a1: ifeq 0e6
      // 0a4: goto 0b2
      // 0a7: ldc2_w 8861008126759945310
      // 0aa: lload 4
      // 0ac: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b1: athrow
      // 0b2: iload 10
      // 0b4: aload 0
      // 0b5: lload 11
      // 0b7: bipush 3
      // 0b8: anewarray 4
      // 0bb: dup_x2
      // 0bc: dup_x2
      // 0bd: pop
      // 0be: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0c1: bipush 2
      // 0c2: swap
      // 0c3: aastore
      // 0c4: dup_x1
      // 0c5: swap
      // 0c6: bipush 1
      // 0c7: swap
      // 0c8: aastore
      // 0c9: dup_x1
      // 0ca: swap
      // 0cb: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0ce: bipush 0
      // 0cf: swap
      // 0d0: aastore
      // 0d1: invokestatic a/C.O ([Ljava/lang/Object;)Z
      // 0d4: goto 0e2
      // 0d7: ldc2_w 8861008126759945310
      // 0da: lload 4
      // 0dc: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e1: athrow
      // 0e2: ifeq 0e6
      // 0e5: return
      // 0e6: lload 8
      // 0e8: aload 14
      // 0ea: aload 0
      // 0eb: invokevirtual com/mojang/blaze3d/pipeline/RenderTarget.getDepthTextureView ()Lcom/mojang/blaze3d/textures/GpuTextureView;
      // 0ee: aload 0
      // 0ef: lload 6
      // 0f1: bipush 2
      // 0f2: anewarray 4
      // 0f5: dup_x2
      // 0f6: dup_x2
      // 0f7: pop
      // 0f8: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0fb: bipush 1
      // 0fc: swap
      // 0fd: aastore
      // 0fe: dup_x1
      // 0ff: swap
      // 100: bipush 0
      // 101: swap
      // 102: aastore
      // 103: invokestatic a/C.Y ([Ljava/lang/Object;)Ljava/util/Optional;
      // 106: aload 1
      // 107: aload 2
      // 108: aload 3
      // 109: bipush 7
      // 10b: anewarray 4
      // 10e: dup_x1
      // 10f: swap
      // 110: bipush 6
      // 112: swap
      // 113: aastore
      // 114: dup_x1
      // 115: swap
      // 116: bipush 5
      // 117: swap
      // 118: aastore
      // 119: dup_x1
      // 11a: swap
      // 11b: bipush 4
      // 11c: swap
      // 11d: aastore
      // 11e: dup_x1
      // 11f: swap
      // 120: bipush 3
      // 121: swap
      // 122: aastore
      // 123: dup_x1
      // 124: swap
      // 125: bipush 2
      // 126: swap
      // 127: aastore
      // 128: dup_x1
      // 129: swap
      // 12a: bipush 1
      // 12b: swap
      // 12c: aastore
      // 12d: dup_x2
      // 12e: dup_x2
      // 12f: pop
      // 130: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 133: bipush 0
      // 134: swap
      // 135: aastore
      // 136: invokestatic a/C.B ([Ljava/lang/Object;)V
      // 139: return
      // try (34 -> 39): 40 java/lang/IllegalArgumentException
      // try (36 -> 45): 46 java/lang/IllegalArgumentException
      // try (68 -> 71): 71 java/lang/IllegalArgumentException
      // try (75 -> 79): 80 java/lang/IllegalArgumentException
      // try (78 -> 108): 109 java/lang/IllegalArgumentException
   }

   public static void L(GpuTextureView param0, RenderPipeline param1, MeshData param2, Consumer<RenderPass> param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/C.a J
      // 03: ldc2_w 133280156008905
      // 06: lxor
      // 07: lstore 4
      // 09: lload 4
      // 0b: dup2
      // 0c: ldc2_w 5591200354284
      // 0f: lxor
      // 10: lstore 6
      // 12: pop2
      // 13: invokestatic a/C.H ()V
      // 16: aload 0
      // 17: ifnull 2c
      // 1a: aload 1
      // 1b: ifnonnull 38
      // 1e: goto 2c
      // 21: ldc2_w 2778422203179866152
      // 24: lload 4
      // 26: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b: athrow
      // 2c: return
      // 2d: ldc2_w 2778422203179866152
      // 30: lload 4
      // 32: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: athrow
      // 38: lload 6
      // 3a: aload 0
      // 3b: aconst_null
      // 3c: invokestatic java/util/Optional.empty ()Ljava/util/Optional;
      // 3f: aload 1
      // 40: aload 2
      // 41: aload 3
      // 42: bipush 7
      // 44: anewarray 4
      // 47: dup_x1
      // 48: swap
      // 49: bipush 6
      // 4b: swap
      // 4c: aastore
      // 4d: dup_x1
      // 4e: swap
      // 4f: bipush 5
      // 50: swap
      // 51: aastore
      // 52: dup_x1
      // 53: swap
      // 54: bipush 4
      // 55: swap
      // 56: aastore
      // 57: dup_x1
      // 58: swap
      // 59: bipush 3
      // 5a: swap
      // 5b: aastore
      // 5c: dup_x1
      // 5d: swap
      // 5e: bipush 2
      // 5f: swap
      // 60: aastore
      // 61: dup_x1
      // 62: swap
      // 63: bipush 1
      // 64: swap
      // 65: aastore
      // 66: dup_x2
      // 67: dup_x2
      // 68: pop
      // 69: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 6c: bipush 0
      // 6d: swap
      // 6e: aastore
      // 6f: invokestatic a/C.B ([Ljava/lang/Object;)V
      // 72: return
      // try (10 -> 15): 16 java/lang/IllegalArgumentException
      // try (13 -> 21): 21 java/lang/IllegalArgumentException
   }

   public static void i(RenderTarget var0, RenderPipeline var1, Consumer<RenderPass> var2) {
      long var3 = a ^ 53412905240086L;
      long var5 = var3 ^ 43045006675138L;
      long var7 = var3 ^ 77258425097483L;
      k(new Object[]{var0, var1, g(new Object[]{var5}), var2, var7});
   }

   public static void k(GpuTextureView param0, RenderPipeline param1, Consumer<RenderPass> param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/C.a J
      // 03: ldc2_w 86670471555146
      // 06: lxor
      // 07: lstore 3
      // 08: lload 3
      // 09: dup2
      // 0a: ldc2_w 98275591987870
      // 0d: lxor
      // 0e: lstore 5
      // 10: dup2
      // 11: ldc2_w 76903803501853
      // 14: lxor
      // 15: lstore 7
      // 17: pop2
      // 18: invokestatic a/C.H ()V
      // 1b: aload 0
      // 1c: ifnull 30
      // 1f: aload 1
      // 20: ifnonnull 3b
      // 23: goto 30
      // 26: ldc2_w -8138629453687705173
      // 29: lload 3
      // 2a: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f: athrow
      // 30: return
      // 31: ldc2_w -8138629453687705173
      // 34: lload 3
      // 35: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a: athrow
      // 3b: aload 0
      // 3c: aconst_null
      // 3d: invokestatic java/util/Optional.empty ()Ljava/util/Optional;
      // 40: lload 7
      // 42: aload 1
      // 43: lload 5
      // 45: bipush 1
      // 46: anewarray 4
      // 49: dup_x2
      // 4a: dup_x2
      // 4b: pop
      // 4c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 4f: bipush 0
      // 50: swap
      // 51: aastore
      // 52: invokestatic a/C.g ([Ljava/lang/Object;)La/Gg;
      // 55: getstatic com/mojang/blaze3d/PrimitiveTopology.QUADS Lcom/mojang/blaze3d/PrimitiveTopology;
      // 58: bipush 4
      // 59: aload 2
      // 5a: bipush 9
      // 5c: anewarray 4
      // 5f: dup_x1
      // 60: swap
      // 61: bipush 8
      // 63: swap
      // 64: aastore
      // 65: dup_x1
      // 66: swap
      // 67: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 6a: bipush 7
      // 6c: swap
      // 6d: aastore
      // 6e: dup_x1
      // 6f: swap
      // 70: bipush 6
      // 72: swap
      // 73: aastore
      // 74: dup_x1
      // 75: swap
      // 76: bipush 5
      // 77: swap
      // 78: aastore
      // 79: dup_x1
      // 7a: swap
      // 7b: bipush 4
      // 7c: swap
      // 7d: aastore
      // 7e: dup_x2
      // 7f: dup_x2
      // 80: pop
      // 81: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 84: bipush 3
      // 85: swap
      // 86: aastore
      // 87: dup_x1
      // 88: swap
      // 89: bipush 2
      // 8a: swap
      // 8b: aastore
      // 8c: dup_x1
      // 8d: swap
      // 8e: bipush 1
      // 8f: swap
      // 90: aastore
      // 91: dup_x1
      // 92: swap
      // 93: bipush 0
      // 94: swap
      // 95: aastore
      // 96: invokestatic a/C.Y ([Ljava/lang/Object;)V
      // 99: return
      // try (14 -> 19): 20 java/lang/IllegalArgumentException
      // try (17 -> 25): 25 java/lang/IllegalArgumentException
   }

   public static void Z(RenderTarget var0, RenderPipeline var1, float var2, float var3, boolean var4, Consumer<RenderPass> var5) {
      long var6 = a ^ 86107604446384L;
      long var8 = var6 ^ 134828216687143L;
      long var10 = var6 ^ 62124368426925L;
      Object[] var10007 = new Object[]{null, null, null, var4};
      var10007[2] = var8;
      var10007[1] = var3;
      var10007[0] = var2;
      k(new Object[]{var0, var1, d(var10007), var5, var10});
   }

   public static void I(GpuTextureView param0, RenderPipeline param1, float param2, float param3, boolean param4, Consumer<RenderPass> param5) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/C.a J
      // 03: ldc2_w 50115088748258
      // 06: lxor
      // 07: lstore 6
      // 09: lload 6
      // 0b: dup2
      // 0c: ldc2_w 27917468498037
      // 0f: lxor
      // 10: lstore 8
      // 12: dup2
      // 13: ldc2_w 42564490681269
      // 16: lxor
      // 17: lstore 10
      // 19: pop2
      // 1a: invokestatic a/C.H ()V
      // 1d: aload 0
      // 1e: ifnull 33
      // 21: aload 1
      // 22: ifnonnull 3f
      // 25: goto 33
      // 28: ldc2_w -1610699983817615613
      // 2b: lload 6
      // 2d: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32: athrow
      // 33: return
      // 34: ldc2_w -1610699983817615613
      // 37: lload 6
      // 39: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e: athrow
      // 3f: aload 0
      // 40: aconst_null
      // 41: invokestatic java/util/Optional.empty ()Ljava/util/Optional;
      // 44: lload 10
      // 46: aload 1
      // 47: fload 2
      // 48: fload 3
      // 49: lload 8
      // 4b: iload 4
      // 4d: bipush 4
      // 4e: anewarray 4
      // 51: dup_x1
      // 52: swap
      // 53: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 56: bipush 3
      // 57: swap
      // 58: aastore
      // 59: dup_x2
      // 5a: dup_x2
      // 5b: pop
      // 5c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 5f: bipush 2
      // 60: swap
      // 61: aastore
      // 62: dup_x1
      // 63: swap
      // 64: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 67: bipush 1
      // 68: swap
      // 69: aastore
      // 6a: dup_x1
      // 6b: swap
      // 6c: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 6f: bipush 0
      // 70: swap
      // 71: aastore
      // 72: invokestatic a/C.d ([Ljava/lang/Object;)La/Gg;
      // 75: getstatic com/mojang/blaze3d/PrimitiveTopology.QUADS Lcom/mojang/blaze3d/PrimitiveTopology;
      // 78: bipush 4
      // 79: aload 5
      // 7b: bipush 9
      // 7d: anewarray 4
      // 80: dup_x1
      // 81: swap
      // 82: bipush 8
      // 84: swap
      // 85: aastore
      // 86: dup_x1
      // 87: swap
      // 88: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 8b: bipush 7
      // 8d: swap
      // 8e: aastore
      // 8f: dup_x1
      // 90: swap
      // 91: bipush 6
      // 93: swap
      // 94: aastore
      // 95: dup_x1
      // 96: swap
      // 97: bipush 5
      // 98: swap
      // 99: aastore
      // 9a: dup_x1
      // 9b: swap
      // 9c: bipush 4
      // 9d: swap
      // 9e: aastore
      // 9f: dup_x2
      // a0: dup_x2
      // a1: pop
      // a2: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // a5: bipush 3
      // a6: swap
      // a7: aastore
      // a8: dup_x1
      // a9: swap
      // aa: bipush 2
      // ab: swap
      // ac: aastore
      // ad: dup_x1
      // ae: swap
      // af: bipush 1
      // b0: swap
      // b1: aastore
      // b2: dup_x1
      // b3: swap
      // b4: bipush 0
      // b5: swap
      // b6: aastore
      // b7: invokestatic a/C.Y ([Ljava/lang/Object;)V
      // ba: return
      // try (14 -> 19): 20 java/lang/IllegalArgumentException
      // try (17 -> 25): 25 java/lang/IllegalArgumentException
   }

   private static void k(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 0
      // 001: dup
      // 002: bipush 2
      // 003: aaload
      // 004: checkcast a/Gg
      // 007: astore 1
      // 008: dup
      // 009: bipush 3
      // 00a: aaload
      // 00b: checkcast java/util/function/Consumer
      // 00e: astore 4
      // 010: dup
      // 011: bipush 4
      // 012: aaload
      // 013: checkcast java/lang/Long
      // 016: invokevirtual java/lang/Long.longValue ()J
      // 019: lstore 2
      // 01a: dup
      // 01b: bipush 1
      // 01c: aaload
      // 01d: checkcast com/mojang/blaze3d/pipeline/RenderPipeline
      // 020: astore 5
      // 022: dup
      // 023: bipush 0
      // 024: aaload
      // 025: checkcast com/mojang/blaze3d/pipeline/RenderTarget
      // 028: astore 6
      // 02a: pop
      // 02b: getstatic a/C.a J
      // 02e: lload 2
      // 02f: lxor
      // 030: lstore 2
      // 031: lload 2
      // 032: dup2
      // 033: ldc2_w 71819639326886
      // 036: lxor
      // 037: lstore 7
      // 039: dup2
      // 03a: ldc2_w 21067632781583
      // 03d: lxor
      // 03e: lstore 9
      // 040: dup2
      // 041: ldc2_w 21896002280552
      // 044: lxor
      // 045: dup2
      // 046: bipush 32
      // 048: lushr
      // 049: l2i
      // 04a: istore 11
      // 04c: dup2
      // 04d: bipush 32
      // 04f: lshl
      // 050: bipush 32
      // 052: lushr
      // 053: lstore 12
      // 055: pop2
      // 056: pop2
      // 057: ldc2_w -7268831514829631796
      // 05a: lload 2
      // 05b: invokedynamic Ü (JJ)I bsm=a/C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 060: invokestatic a/C.H ()V
      // 063: istore 14
      // 065: aload 5
      // 067: ifnull 08e
      // 06a: aload 6
      // 06c: iload 14
      // 06e: ifeq 0ac
      // 071: goto 07e
      // 074: ldc2_w -7268931322908858951
      // 077: lload 2
      // 078: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07d: athrow
      // 07e: ifnonnull 08f
      // 081: goto 08e
      // 084: ldc2_w -7268931322908858951
      // 087: lload 2
      // 088: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08d: athrow
      // 08e: return
      // 08f: aload 5
      // 091: lload 2
      // 092: lconst_0
      // 093: lcmp
      // 094: iflt 0a8
      // 097: aload 6
      // 099: invokestatic a/C0l.O (Lcom/mojang/blaze3d/pipeline/RenderPipeline;Lcom/mojang/blaze3d/pipeline/RenderTarget;)Lcom/mojang/blaze3d/pipeline/RenderTarget;
      // 09c: astore 6
      // 09e: aload 5
      // 0a0: iload 14
      // 0a2: ifeq 0b1
      // 0a5: invokestatic a/C0l.u (Lcom/mojang/blaze3d/pipeline/RenderPipeline;)Lcom/mojang/blaze3d/pipeline/RenderPipeline;
      // 0a8: astore 5
      // 0aa: aload 6
      // 0ac: ifnull 0b4
      // 0af: aload 5
      // 0b1: ifnonnull 0b5
      // 0b4: return
      // 0b5: aload 6
      // 0b7: invokestatic a/C.l (Lcom/mojang/blaze3d/pipeline/RenderTarget;)Lcom/mojang/blaze3d/textures/GpuTextureView;
      // 0ba: astore 15
      // 0bc: lconst_0
      // 0bd: lload 2
      // 0be: lcmp
      // 0bf: ifgt 0d2
      // 0c2: aload 15
      // 0c4: ifnonnull 0d2
      // 0c7: return
      // 0c8: ldc2_w -7268931322908858951
      // 0cb: lload 2
      // 0cc: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d1: athrow
      // 0d2: invokestatic a/CJB.E ()Z
      // 0d5: iload 14
      // 0d7: ifeq 11a
      // 0da: ifeq 11e
      // 0dd: goto 0ea
      // 0e0: ldc2_w -7268931322908858951
      // 0e3: lload 2
      // 0e4: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e9: athrow
      // 0ea: iload 11
      // 0ec: aload 6
      // 0ee: lload 12
      // 0f0: bipush 3
      // 0f1: anewarray 4
      // 0f4: dup_x2
      // 0f5: dup_x2
      // 0f6: pop
      // 0f7: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0fa: bipush 2
      // 0fb: swap
      // 0fc: aastore
      // 0fd: dup_x1
      // 0fe: swap
      // 0ff: bipush 1
      // 100: swap
      // 101: aastore
      // 102: dup_x1
      // 103: swap
      // 104: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 107: bipush 0
      // 108: swap
      // 109: aastore
      // 10a: invokestatic a/C.O ([Ljava/lang/Object;)Z
      // 10d: goto 11a
      // 110: ldc2_w -7268931322908858951
      // 113: lload 2
      // 114: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 119: athrow
      // 11a: ifeq 11e
      // 11d: return
      // 11e: aload 15
      // 120: aload 6
      // 122: invokevirtual com/mojang/blaze3d/pipeline/RenderTarget.getDepthTextureView ()Lcom/mojang/blaze3d/textures/GpuTextureView;
      // 125: aload 6
      // 127: lload 7
      // 129: bipush 2
      // 12a: anewarray 4
      // 12d: dup_x2
      // 12e: dup_x2
      // 12f: pop
      // 130: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 133: bipush 1
      // 134: swap
      // 135: aastore
      // 136: dup_x1
      // 137: swap
      // 138: bipush 0
      // 139: swap
      // 13a: aastore
      // 13b: invokestatic a/C.Y ([Ljava/lang/Object;)Ljava/util/Optional;
      // 13e: lload 9
      // 140: aload 5
      // 142: aload 1
      // 143: getstatic com/mojang/blaze3d/PrimitiveTopology.QUADS Lcom/mojang/blaze3d/PrimitiveTopology;
      // 146: bipush 4
      // 147: aload 4
      // 149: bipush 9
      // 14b: anewarray 4
      // 14e: dup_x1
      // 14f: swap
      // 150: bipush 8
      // 152: swap
      // 153: aastore
      // 154: dup_x1
      // 155: swap
      // 156: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 159: bipush 7
      // 15b: swap
      // 15c: aastore
      // 15d: dup_x1
      // 15e: swap
      // 15f: bipush 6
      // 161: swap
      // 162: aastore
      // 163: dup_x1
      // 164: swap
      // 165: bipush 5
      // 166: swap
      // 167: aastore
      // 168: dup_x1
      // 169: swap
      // 16a: bipush 4
      // 16b: swap
      // 16c: aastore
      // 16d: dup_x2
      // 16e: dup_x2
      // 16f: pop
      // 170: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 173: bipush 3
      // 174: swap
      // 175: aastore
      // 176: dup_x1
      // 177: swap
      // 178: bipush 2
      // 179: swap
      // 17a: aastore
      // 17b: dup_x1
      // 17c: swap
      // 17d: bipush 1
      // 17e: swap
      // 17f: aastore
      // 180: dup_x1
      // 181: swap
      // 182: bipush 0
      // 183: swap
      // 184: aastore
      // 185: invokestatic a/C.Y ([Ljava/lang/Object;)V
      // 188: return
      // try (62 -> 67): 68 java/lang/IllegalArgumentException
      // try (64 -> 73): 74 java/lang/IllegalArgumentException
      // try (104 -> 107): 107 java/lang/IllegalArgumentException
      // try (111 -> 115): 116 java/lang/IllegalArgumentException
      // try (114 -> 144): 145 java/lang/IllegalArgumentException
   }

   private static void B(Object[] var0) {
      long var5 = (Long)var0[0];
      GpuTextureView var4 = (GpuTextureView)var0[2];
      GpuTextureView var1 = (GpuTextureView)var0[1];
      RenderPipeline var7 = (RenderPipeline)var0[4];
      Consumer var8 = (Consumer)var0[6];
      MeshData var3 = (MeshData)var0[5];
      Optional var2 = (Optional)var0[3];
      var5 = a ^ var5;
      long var9 = var5 ^ 28429476510775L;
      DrawState var11 = var3.drawState();
      Object[] var10010 = new Object[]{
         null,
         null,
         null,
         null,
         var7,
         xE.N(var3.vertexBuffer(), var11.format().getVertexSize(), a<"p">(15769, 645907785116153330L ^ var5)),
         var11.primitiveTopology(),
         var11.vertexCount(),
         var8
      };
      var10010[3] = var9;
      var10010[2] = var2;
      var10010[1] = var4;
      var10010[0] = var1;
      Y(var10010);
   }

   private static void Y(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 0
      // 001: dup
      // 002: bipush 4
      // 003: aaload
      // 004: checkcast com/mojang/blaze3d/pipeline/RenderPipeline
      // 007: astore 7
      // 009: dup
      // 00a: bipush 2
      // 00b: aaload
      // 00c: checkcast java/util/Optional
      // 00f: astore 10
      // 011: dup
      // 012: bipush 0
      // 013: aaload
      // 014: checkcast com/mojang/blaze3d/textures/GpuTextureView
      // 017: astore 4
      // 019: dup
      // 01a: bipush 5
      // 01b: aaload
      // 01c: checkcast a/Gg
      // 01f: astore 9
      // 021: dup
      // 022: bipush 6
      // 024: aaload
      // 025: checkcast com/mojang/blaze3d/PrimitiveTopology
      // 028: astore 2
      // 029: dup
      // 02a: bipush 3
      // 02b: aaload
      // 02c: checkcast java/lang/Long
      // 02f: invokevirtual java/lang/Long.longValue ()J
      // 032: lstore 5
      // 034: dup
      // 035: bipush 8
      // 037: aaload
      // 038: checkcast java/util/function/Consumer
      // 03b: astore 3
      // 03c: pop
      // 03d: getstatic a/C.a J
      // 040: lload 5
      // 042: lxor
      // 043: lstore 5
      // 045: lload 5
      // 047: dup2
      // 048: ldc2_w 121225185227853
      // 04b: lxor
      // 04c: lstore 11
      // 04e: dup2
      // 04f: ldc2_w 100060930645331
      // 052: lxor
      // 053: lstore 13
      // 055: dup2
      // 056: ldc2_w 15638150735506
      // 059: lxor
      // 05a: lstore 15
      // 05c: dup2
      // 05d: ldc2_w 117920929088421
      // 060: lxor
      // 061: lstore 17
      // 063: pop2
      // 064: ldc2_w -3074390857619144570
      // 067: lload 5
      // 069: invokedynamic Ü (JJ)I bsm=a/C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06e: istore 19
      // 070: aload 10
      // 072: invokevirtual java/util/Optional.isEmpty ()Z
      // 075: iload 19
      // 077: ifeq 0d3
      // 07a: ifeq 0b3
      // 07d: goto 08b
      // 080: ldc2_w -3074291087158547469
      // 083: lload 5
      // 085: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08a: athrow
      // 08b: invokestatic a/CJB.E ()Z
      // 08e: iload 19
      // 090: ifeq 0d3
      // 093: goto 0a1
      // 096: ldc2_w -3074291087158547469
      // 099: lload 5
      // 09b: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a0: athrow
      // 0a1: ifeq 0b3
      // 0a4: goto 0b2
      // 0a7: ldc2_w -3074291087158547469
      // 0aa: lload 5
      // 0ac: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b1: athrow
      // 0b2: return
      // 0b3: getstatic a/C.o La/Rs;
      // 0b6: aload 7
      // 0b8: aload 4
      // 0ba: invokevirtual com/mojang/blaze3d/textures/GpuTextureView.texture ()Lcom/mojang/blaze3d/textures/GpuTexture;
      // 0bd: invokevirtual com/mojang/blaze3d/textures/GpuTexture.getFormat ()Lcom/mojang/blaze3d/GpuFormat;
      // 0c0: invokevirtual a/Rs.c (Lcom/mojang/blaze3d/pipeline/RenderPipeline;Lcom/mojang/blaze3d/GpuFormat;)Lcom/mojang/blaze3d/pipeline/RenderPipeline;
      // 0c3: astore 7
      // 0c5: aload 2
      // 0c6: aload 0
      // 0c7: bipush 7
      // 0c9: aaload
      // 0ca: checkcast java/lang/Integer
      // 0cd: invokevirtual java/lang/Integer.intValue ()I
      // 0d0: invokevirtual com/mojang/blaze3d/PrimitiveTopology.indexCount (I)I
      // 0d3: istore 20
      // 0d5: aload 2
      // 0d6: invokestatic com/mojang/blaze3d/systems/RenderSystem.getSequentialBuffer (Lcom/mojang/blaze3d/PrimitiveTopology;)Lcom/mojang/blaze3d/systems/RenderSystem$AutoStorageIndexBuffer;
      // 0d9: iload 20
      // 0db: invokevirtual com/mojang/blaze3d/systems/RenderSystem$AutoStorageIndexBuffer.getBuffer (I)Lcom/mojang/blaze3d/buffers/GpuBuffer;
      // 0de: astore 21
      // 0e0: lload 17
      // 0e2: aload 7
      // 0e4: bipush 2
      // 0e5: anewarray 4
      // 0e8: dup_x1
      // 0e9: swap
      // 0ea: bipush 1
      // 0eb: swap
      // 0ec: aastore
      // 0ed: dup_x2
      // 0ee: dup_x2
      // 0ef: pop
      // 0f0: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0f3: bipush 0
      // 0f4: swap
      // 0f5: aastore
      // 0f6: lload 5
      // 0f8: lconst_1
      // 0f9: lcmp
      // 0fa: ifle 11a
      // 0fd: invokestatic a/C.j ([Ljava/lang/Object;)Z
      // 100: ifeq 12b
      // 103: getstatic a/DV.g La/DV;
      // 106: lload 15
      // 108: bipush 2
      // 109: anewarray 4
      // 10c: dup_x2
      // 10d: dup_x2
      // 10e: pop
      // 10f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 112: bipush 1
      // 113: swap
      // 114: aastore
      // 115: dup_x1
      // 116: swap
      // 117: bipush 0
      // 118: swap
      // 119: aastore
      // 11a: invokestatic a/C.F ([Ljava/lang/Object;)Lcom/mojang/blaze3d/buffers/GpuBufferSlice;
      // 11d: goto 12c
      // 120: ldc2_w -3074291087158547469
      // 123: lload 5
      // 125: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12a: athrow
      // 12b: aconst_null
      // 12c: astore 22
      // 12e: aload 4
      // 130: invokestatic a/jf.Q (Lcom/mojang/blaze3d/textures/GpuTextureView;)V
      // 133: invokestatic com/mojang/blaze3d/systems/RenderSystem.getDevice ()Lcom/mojang/blaze3d/systems/GpuDevice;
      // 136: invokevirtual com/mojang/blaze3d/systems/GpuDevice.createCommandEncoder ()Lcom/mojang/blaze3d/systems/CommandEncoder;
      // 139: astore 23
      // 13b: aload 23
      // 13d: lload 11
      // 13f: invokedynamic get (J)Ljava/util/function/Supplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, a/C.lambda$executePostEffect$0 (J)Ljava/lang/String;, ()Ljava/lang/String; ]
      // 144: aload 4
      // 146: aload 10
      // 148: aload 0
      // 149: bipush 1
      // 14a: aaload
      // 14b: checkcast com/mojang/blaze3d/textures/GpuTextureView
      // 14e: invokestatic java/util/OptionalDouble.empty ()Ljava/util/OptionalDouble;
      // 151: invokevirtual com/mojang/blaze3d/systems/CommandEncoder.createRenderPass (Ljava/util/function/Supplier;Lcom/mojang/blaze3d/textures/GpuTextureView;Ljava/util/Optional;Lcom/mojang/blaze3d/textures/GpuTextureView;Ljava/util/OptionalDouble;)Lcom/mojang/blaze3d/systems/RenderPass;
      // 154: astore 24
      // 156: invokestatic a/oR.q ()V
      // 159: aload 7
      // 15b: invokestatic a/Ks.c (Lcom/mojang/blaze3d/pipeline/RenderPipeline;)V
      // 15e: aload 24
      // 160: lconst_1
      // 161: lload 5
      // 163: lcmp
      // 164: ifge 1cd
      // 167: iload 19
      // 169: ifeq 1cd
      // 16c: aload 7
      // 16e: invokevirtual com/mojang/blaze3d/systems/RenderPass.setPipeline (Lcom/mojang/blaze3d/pipeline/RenderPipeline;)V
      // 171: invokestatic a/oR.f ()V
      // 174: lload 13
      // 176: aload 24
      // 178: aload 7
      // 17a: invokestatic com/mojang/blaze3d/systems/RenderSystem.getProjectionMatrixBuffer ()Lcom/mojang/blaze3d/buffers/GpuBufferSlice;
      // 17d: aload 22
      // 17f: bipush 5
      // 180: anewarray 4
      // 183: dup_x1
      // 184: swap
      // 185: bipush 4
      // 186: swap
      // 187: aastore
      // 188: dup_x1
      // 189: swap
      // 18a: bipush 3
      // 18b: swap
      // 18c: aastore
      // 18d: dup_x1
      // 18e: swap
      // 18f: bipush 2
      // 190: swap
      // 191: aastore
      // 192: dup_x1
      // 193: swap
      // 194: bipush 1
      // 195: swap
      // 196: aastore
      // 197: dup_x2
      // 198: dup_x2
      // 199: pop
      // 19a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 19d: bipush 0
      // 19e: swap
      // 19f: aastore
      // 1a0: invokestatic a/C.E ([Ljava/lang/Object;)V
      // 1a3: aload 3
      // 1a4: ifnull 1cb
      // 1a7: goto 1b5
      // 1aa: ldc2_w -3074291087158547469
      // 1ad: lload 5
      // 1af: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b4: athrow
      // 1b5: aload 3
      // 1b6: aload 24
      // 1b8: invokeinterface java/util/function/Consumer.accept (Ljava/lang/Object;)V 2
      // 1bd: goto 1cb
      // 1c0: ldc2_w -3074291087158547469
      // 1c3: lload 5
      // 1c5: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ca: athrow
      // 1cb: aload 24
      // 1cd: iload 19
      // 1cf: lload 5
      // 1d1: lconst_1
      // 1d2: lcmp
      // 1d3: iflt 237
      // 1d6: ifeq 235
      // 1d9: aload 4
      // 1db: invokestatic a/GN.T (Lcom/mojang/blaze3d/systems/RenderPass;Lcom/mojang/blaze3d/textures/GpuTextureView;)Z
      // 1de: ifeq 233
      // 1e1: goto 1ef
      // 1e4: ldc2_w -3074291087158547469
      // 1e7: lload 5
      // 1e9: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ee: athrow
      // 1ef: aload 24
      // 1f1: bipush 0
      // 1f2: aload 9
      // 1f4: invokevirtual a/Gg.eS ()Lcom/mojang/blaze3d/buffers/GpuBuffer;
      // 1f7: invokevirtual com/mojang/blaze3d/buffers/GpuBuffer.slice ()Lcom/mojang/blaze3d/buffers/GpuBufferSlice;
      // 1fa: invokevirtual com/mojang/blaze3d/systems/RenderPass.setVertexBuffer (ILcom/mojang/blaze3d/buffers/GpuBufferSlice;)V
      // 1fd: aload 24
      // 1ff: aload 21
      // 201: aload 2
      // 202: invokestatic com/mojang/blaze3d/systems/RenderSystem.getSequentialBuffer (Lcom/mojang/blaze3d/PrimitiveTopology;)Lcom/mojang/blaze3d/systems/RenderSystem$AutoStorageIndexBuffer;
      // 205: invokevirtual com/mojang/blaze3d/systems/RenderSystem$AutoStorageIndexBuffer.type ()Lcom/mojang/blaze3d/IndexType;
      // 208: invokevirtual com/mojang/blaze3d/systems/RenderPass.setIndexBuffer (Lcom/mojang/blaze3d/buffers/GpuBuffer;Lcom/mojang/blaze3d/IndexType;)V
      // 20b: aload 24
      // 20d: iload 20
      // 20f: bipush 1
      // 210: bipush 0
      // 211: aload 9
      // 213: invokevirtual a/Gg.KN ()I
      // 216: bipush 0
      // 217: invokevirtual com/mojang/blaze3d/systems/RenderPass.drawIndexed (IIIII)V
      // 21a: getstatic a/C.q J
      // 21d: lconst_1
      // 21e: ladd
      // 21f: putstatic a/C.q J
      // 222: invokestatic a/oR.S ()V
      // 225: goto 233
      // 228: ldc2_w -3074291087158547469
      // 22b: lload 5
      // 22d: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 232: athrow
      // 233: aload 24
      // 235: iload 19
      // 237: ifeq 24d
      // 23a: ifnull 281
      // 23d: goto 24b
      // 240: ldc2_w -3074291087158547469
      // 243: lload 5
      // 245: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24a: athrow
      // 24b: aload 24
      // 24d: invokevirtual com/mojang/blaze3d/systems/RenderPass.close ()V
      // 250: goto 281
      // 253: astore 25
      // 255: iload 19
      // 257: ifeq 272
      // 25a: aload 24
      // 25c: ifnull 27e
      // 25f: goto 26d
      // 262: ldc2_w -3074291087158547469
      // 265: lload 5
      // 267: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26c: athrow
      // 26d: aload 24
      // 26f: invokevirtual com/mojang/blaze3d/systems/RenderPass.close ()V
      // 272: goto 27e
      // 275: astore 26
      // 277: aload 25
      // 279: aload 26
      // 27b: invokevirtual java/lang/Throwable.addSuppressed (Ljava/lang/Throwable;)V
      // 27e: aload 25
      // 280: athrow
      // 281: return
      // try (242 -> 275): 276 java/lang/Throwable
      // try (236 -> 245): 246 java/lang/Throwable
      // try (182 -> 230): 231 java/lang/Throwable
      // try (172 -> 222): 223 java/lang/Throwable
      // try (109 -> 149): 149 java/lang/Throwable
      // try (74 -> 83): 84 java/lang/Throwable
      // try (68 -> 77): 78 java/lang/Throwable
      // try (64 -> 69): 70 java/lang/Throwable
      // try (172 -> 280): 292 java/lang/Throwable
      // try (293 -> 297): 298 java/lang/Throwable
      // try (281 -> 284): 285 java/lang/Throwable
      // try (302 -> 304): 305 java/lang/Throwable
   }

   public static void w(RenderPipeline var0, MeshData var1, int var2, Consumer<RenderPass> var3) {
      c(new Object[]{DV.g, var0, var1, var2, var3});
   }

   public static void T(RenderPipeline var0, MeshData var1, int var2, Consumer<RenderPass> var3) {
      c(new Object[]{DV.q, var0, var1, var2, var3});
   }

   public static void K(RenderPipeline var0, MeshData var1, int var2, Consumer<RenderPass> var3) {
      c(new Object[]{DV.r, var0, var1, var2, var3});
   }

   private static void c(Object[] var0) {
      z(new sK((DV)var0[0], (RenderPipeline)var0[1], (MeshData)var0[2], (Integer)var0[3], (Consumer<RenderPass>)var0[4]));
   }

   public static void Z(DV var0, RenderPipeline var1, MeshData var2, int var3, Consumer<RenderPass> var4) {
      long var5 = a ^ 114662049829536L;
      long var7 = var5 ^ 130269468160482L;
      Object[] var10008 = new Object[]{null, null, null, null, var4, var7, a<"p">(7771, 8540729201074105855L ^ var5)};
      var10008[3] = var3;
      var10008[2] = var2;
      var10008[1] = var1;
      var10008[0] = var0;
      p(var10008);
   }

   public static void N(RenderPipeline var0, MeshData var1, Consumer<RenderPass> var2) {
      J(new Object[]{DV.g, var0, var1, var2});
   }

   public static void i(RenderPipeline var0, MeshData var1, Consumer<RenderPass> var2) {
      J(new Object[]{DV.q, var0, var1, var2});
   }

   public static void U(RenderPipeline var0, MeshData var1, Consumer<RenderPass> var2) {
      J(new Object[]{DV.r, var0, var1, var2});
   }

   private static void J(Object[] var0) {
      z(new sK((DV)var0[0], (RenderPipeline)var0[1], (MeshData)var0[2], (Consumer<RenderPass>)var0[3]));
   }

   public static void a(DV var0, RenderPipeline var1, MeshData var2, Consumer<RenderPass> var3) {
      long var4 = a ^ 93999108538556L;
      long var6 = var4 ^ 82805637342206L;
      int var10003 = var2.drawState().vertexCount();
      Object[] var10008 = new Object[]{null, null, null, null, var3, var6, a<"p">(25504, 6095234767748039188L ^ var4)};
      var10008[3] = var10003;
      var10008[2] = var2;
      var10008[1] = var1;
      var10008[0] = var0;
      p(var10008);
   }

   public static void X(RenderPipeline param0, Gg param1, int param2, Consumer<RenderPass> param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/C.a J
      // 003: ldc2_w 132833238137995
      // 006: lxor
      // 007: lstore 4
      // 009: lload 4
      // 00b: dup2
      // 00c: ldc2_w 56977382929269
      // 00f: lxor
      // 010: lstore 6
      // 012: dup2
      // 013: ldc2_w 18083779178754
      // 016: lxor
      // 017: dup2
      // 018: bipush 32
      // 01a: lushr
      // 01b: l2i
      // 01c: istore 8
      // 01e: dup2
      // 01f: bipush 32
      // 021: lshl
      // 022: bipush 48
      // 024: lushr
      // 025: l2i
      // 026: istore 9
      // 028: dup2
      // 029: bipush 48
      // 02b: lshl
      // 02c: bipush 48
      // 02e: lushr
      // 02f: l2i
      // 030: istore 10
      // 032: pop2
      // 033: dup2
      // 034: ldc2_w 36924914026613
      // 037: lxor
      // 038: lstore 11
      // 03a: dup2
      // 03b: ldc2_w 20957671680011
      // 03e: lxor
      // 03f: lstore 13
      // 041: dup2
      // 042: ldc2_w 6367788692599
      // 045: lxor
      // 046: lstore 15
      // 048: dup2
      // 049: ldc2_w 84579964777717
      // 04c: lxor
      // 04d: lstore 17
      // 04f: dup2
      // 050: ldc2_w 118086353513313
      // 053: lxor
      // 054: lstore 19
      // 056: pop2
      // 057: ldc2_w -2608555072977695201
      // 05a: lload 4
      // 05c: invokedynamic Ü (JJ)I bsm=a/C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 061: istore 21
      // 063: iload 2
      // 064: ifgt 073
      // 067: return
      // 068: ldc2_w -2608444285921794710
      // 06b: lload 4
      // 06d: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 072: athrow
      // 073: aload 1
      // 074: iload 21
      // 076: ifeq 08b
      // 079: ifnull 0a4
      // 07c: goto 08a
      // 07f: ldc2_w -2608444285921794710
      // 082: lload 4
      // 084: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 089: athrow
      // 08a: aload 1
      // 08b: iload 21
      // 08d: ifeq 0be
      // 090: invokevirtual a/Gg.Kt ()I
      // 093: ifgt 0b8
      // 096: goto 0a4
      // 099: ldc2_w -2608444285921794710
      // 09c: lload 4
      // 09e: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a3: athrow
      // 0a4: new java/lang/IllegalArgumentException
      // 0a7: dup
      // 0a8: aconst_null
      // 0a9: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 0ac: athrow
      // 0ad: ldc2_w -2608444285921794710
      // 0b0: lload 4
      // 0b2: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b7: athrow
      // 0b8: getstatic a/C.M Ljava/lang/ThreadLocal;
      // 0bb: invokevirtual java/lang/ThreadLocal.get ()Ljava/lang/Object;
      // 0be: checkcast com/mojang/blaze3d/pipeline/RenderTarget
      // 0c1: astore 22
      // 0c3: iload 21
      // 0c5: ifeq 0eb
      // 0c8: aload 22
      // 0ca: ifnonnull 0e1
      // 0cd: goto 0db
      // 0d0: ldc2_w -2608444285921794710
      // 0d3: lload 4
      // 0d5: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0da: athrow
      // 0db: aload 0
      // 0dc: invokestatic a/C0l.c (Lcom/mojang/blaze3d/pipeline/RenderPipeline;)Lcom/mojang/blaze3d/pipeline/RenderTarget;
      // 0df: astore 22
      // 0e1: aload 0
      // 0e2: iload 21
      // 0e4: ifeq 0ff
      // 0e7: invokestatic a/C0l.u (Lcom/mojang/blaze3d/pipeline/RenderPipeline;)Lcom/mojang/blaze3d/pipeline/RenderPipeline;
      // 0ea: astore 0
      // 0eb: aload 22
      // 0ed: ifnull 102
      // 0f0: aload 0
      // 0f1: goto 0ff
      // 0f4: ldc2_w -2608444285921794710
      // 0f7: lload 4
      // 0f9: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fe: athrow
      // 0ff: ifnonnull 103
      // 102: return
      // 103: aload 22
      // 105: invokestatic a/C.l (Lcom/mojang/blaze3d/pipeline/RenderTarget;)Lcom/mojang/blaze3d/textures/GpuTextureView;
      // 108: astore 23
      // 10a: aload 23
      // 10c: iload 21
      // 10e: ifeq 128
      // 111: ifnonnull 123
      // 114: goto 122
      // 117: ldc2_w -2608444285921794710
      // 11a: lload 4
      // 11c: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 121: athrow
      // 122: return
      // 123: aload 22
      // 125: invokevirtual com/mojang/blaze3d/pipeline/RenderTarget.getDepthTextureView ()Lcom/mojang/blaze3d/textures/GpuTextureView;
      // 128: astore 24
      // 12a: getstatic a/C.o La/Rs;
      // 12d: aload 0
      // 12e: aload 23
      // 130: invokevirtual com/mojang/blaze3d/textures/GpuTextureView.texture ()Lcom/mojang/blaze3d/textures/GpuTexture;
      // 133: invokevirtual com/mojang/blaze3d/textures/GpuTexture.getFormat ()Lcom/mojang/blaze3d/GpuFormat;
      // 136: invokevirtual a/Rs.c (Lcom/mojang/blaze3d/pipeline/RenderPipeline;Lcom/mojang/blaze3d/GpuFormat;)Lcom/mojang/blaze3d/pipeline/RenderPipeline;
      // 139: astore 0
      // 13a: getstatic com/mojang/blaze3d/PrimitiveTopology.QUADS Lcom/mojang/blaze3d/PrimitiveTopology;
      // 13d: astore 25
      // 13f: aload 25
      // 141: bipush 4
      // 142: invokevirtual com/mojang/blaze3d/PrimitiveTopology.indexCount (I)I
      // 145: istore 26
      // 147: lload 19
      // 149: bipush 1
      // 14a: anewarray 4
      // 14d: dup_x2
      // 14e: dup_x2
      // 14f: pop
      // 150: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 153: bipush 0
      // 154: swap
      // 155: aastore
      // 156: invokestatic a/C.C ([Ljava/lang/Object;)La/Gg;
      // 159: astore 27
      // 15b: aload 25
      // 15d: invokestatic com/mojang/blaze3d/systems/RenderSystem.getSequentialBuffer (Lcom/mojang/blaze3d/PrimitiveTopology;)Lcom/mojang/blaze3d/systems/RenderSystem$AutoStorageIndexBuffer;
      // 160: astore 28
      // 162: lload 17
      // 164: bipush 1
      // 165: anewarray 4
      // 168: dup_x2
      // 169: dup_x2
      // 16a: pop
      // 16b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 16e: bipush 0
      // 16f: swap
      // 170: aastore
      // 171: invokestatic a/C.n ([Ljava/lang/Object;)La/CJx;
      // 174: astore 29
      // 176: aload 29
      // 178: lload 6
      // 17a: bipush 1
      // 17b: anewarray 4
      // 17e: dup_x2
      // 17f: dup_x2
      // 180: pop
      // 181: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 184: bipush 0
      // 185: swap
      // 186: aastore
      // 187: invokevirtual a/CJx.x ([Ljava/lang/Object;)La/T4;
      // 18a: aload 22
      // 18c: aload 23
      // 18e: aload 22
      // 190: lload 11
      // 192: bipush 2
      // 193: anewarray 4
      // 196: dup_x2
      // 197: dup_x2
      // 198: pop
      // 199: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 19c: bipush 1
      // 19d: swap
      // 19e: aastore
      // 19f: dup_x1
      // 1a0: swap
      // 1a1: bipush 0
      // 1a2: swap
      // 1a3: aastore
      // 1a4: invokestatic a/C.Y ([Ljava/lang/Object;)Ljava/util/Optional;
      // 1a7: aload 24
      // 1a9: bipush 4
      // 1aa: anewarray 4
      // 1ad: dup_x1
      // 1ae: swap
      // 1af: bipush 3
      // 1b0: swap
      // 1b1: aastore
      // 1b2: dup_x1
      // 1b3: swap
      // 1b4: bipush 2
      // 1b5: swap
      // 1b6: aastore
      // 1b7: dup_x1
      // 1b8: swap
      // 1b9: bipush 1
      // 1ba: swap
      // 1bb: aastore
      // 1bc: dup_x1
      // 1bd: swap
      // 1be: bipush 0
      // 1bf: swap
      // 1c0: aastore
      // 1c1: invokevirtual a/T4.J ([Ljava/lang/Object;)La/T4;
      // 1c4: aload 0
      // 1c5: invokestatic com/mojang/blaze3d/systems/RenderSystem.getProjectionMatrixBuffer ()Lcom/mojang/blaze3d/buffers/GpuBufferSlice;
      // 1c8: getstatic a/DV.g La/DV;
      // 1cb: lload 13
      // 1cd: bipush 2
      // 1ce: anewarray 4
      // 1d1: dup_x2
      // 1d2: dup_x2
      // 1d3: pop
      // 1d4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1d7: bipush 1
      // 1d8: swap
      // 1d9: aastore
      // 1da: dup_x1
      // 1db: swap
      // 1dc: bipush 0
      // 1dd: swap
      // 1de: aastore
      // 1df: invokestatic a/C.F ([Ljava/lang/Object;)Lcom/mojang/blaze3d/buffers/GpuBufferSlice;
      // 1e2: aload 3
      // 1e3: invokestatic a/tQ.k ()La/tQ;
      // 1e6: bipush 5
      // 1e7: anewarray 4
      // 1ea: dup_x1
      // 1eb: swap
      // 1ec: bipush 4
      // 1ed: swap
      // 1ee: aastore
      // 1ef: dup_x1
      // 1f0: swap
      // 1f1: bipush 3
      // 1f2: swap
      // 1f3: aastore
      // 1f4: dup_x1
      // 1f5: swap
      // 1f6: bipush 2
      // 1f7: swap
      // 1f8: aastore
      // 1f9: dup_x1
      // 1fa: swap
      // 1fb: bipush 1
      // 1fc: swap
      // 1fd: aastore
      // 1fe: dup_x1
      // 1ff: swap
      // 200: bipush 0
      // 201: swap
      // 202: aastore
      // 203: invokevirtual a/T4.B ([Ljava/lang/Object;)La/T4;
      // 206: aload 27
      // 208: aload 1
      // 209: aload 28
      // 20b: iload 26
      // 20d: invokevirtual com/mojang/blaze3d/systems/RenderSystem$AutoStorageIndexBuffer.getBuffer (I)Lcom/mojang/blaze3d/buffers/GpuBuffer;
      // 210: aload 28
      // 212: invokevirtual com/mojang/blaze3d/systems/RenderSystem$AutoStorageIndexBuffer.type ()Lcom/mojang/blaze3d/IndexType;
      // 215: lload 15
      // 217: dup2_x1
      // 218: pop2
      // 219: iload 26
      // 21b: iload 2
      // 21c: bipush 7
      // 21e: anewarray 4
      // 221: dup_x1
      // 222: swap
      // 223: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 226: bipush 6
      // 228: swap
      // 229: aastore
      // 22a: dup_x1
      // 22b: swap
      // 22c: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 22f: bipush 5
      // 230: swap
      // 231: aastore
      // 232: dup_x1
      // 233: swap
      // 234: bipush 4
      // 235: swap
      // 236: aastore
      // 237: dup_x2
      // 238: dup_x2
      // 239: pop
      // 23a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 23d: bipush 3
      // 23e: swap
      // 23f: aastore
      // 240: dup_x1
      // 241: swap
      // 242: bipush 2
      // 243: swap
      // 244: aastore
      // 245: dup_x1
      // 246: swap
      // 247: bipush 1
      // 248: swap
      // 249: aastore
      // 24a: dup_x1
      // 24b: swap
      // 24c: bipush 0
      // 24d: swap
      // 24e: aastore
      // 24f: invokevirtual a/T4.i ([Ljava/lang/Object;)La/T4;
      // 252: pop
      // 253: iload 8
      // 255: iload 9
      // 257: i2c
      // 258: aload 29
      // 25a: iload 10
      // 25c: i2s
      // 25d: bipush 4
      // 25e: anewarray 4
      // 261: dup_x1
      // 262: swap
      // 263: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 266: bipush 3
      // 267: swap
      // 268: aastore
      // 269: dup_x1
      // 26a: swap
      // 26b: bipush 2
      // 26c: swap
      // 26d: aastore
      // 26e: dup_x1
      // 26f: swap
      // 270: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 273: bipush 1
      // 274: swap
      // 275: aastore
      // 276: dup_x1
      // 277: swap
      // 278: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 27b: bipush 0
      // 27c: swap
      // 27d: aastore
      // 27e: invokestatic a/C.K ([Ljava/lang/Object;)V
      // 281: return
      // try (57 -> 60): 60 java/lang/IllegalArgumentException
      // try (64 -> 68): 69 java/lang/IllegalArgumentException
      // try (74 -> 78): 79 java/lang/IllegalArgumentException
      // try (76 -> 88): 88 java/lang/IllegalArgumentException
      // try (96 -> 100): 101 java/lang/IllegalArgumentException
      // try (113 -> 116): 117 java/lang/IllegalArgumentException
      // try (126 -> 130): 131 java/lang/IllegalArgumentException
   }

   public static void M(
      RenderPipeline param0, Gg param1, GpuBuffer param2, IndexType param3, int param4, Gg param5, int param6, Matrix4f param7, Consumer<RenderPass> param8
   ) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/C.a J
      // 003: ldc2_w 107658178004365
      // 006: lxor
      // 007: lstore 9
      // 009: lload 9
      // 00b: dup2
      // 00c: ldc2_w 47243267099251
      // 00f: lxor
      // 010: lstore 11
      // 012: dup2
      // 013: ldc2_w 10272751732740
      // 016: lxor
      // 017: dup2
      // 018: bipush 32
      // 01a: lushr
      // 01b: l2i
      // 01c: istore 13
      // 01e: dup2
      // 01f: bipush 32
      // 021: lshl
      // 022: bipush 48
      // 024: lushr
      // 025: l2i
      // 026: istore 14
      // 028: dup2
      // 029: bipush 48
      // 02b: lshl
      // 02c: bipush 48
      // 02e: lushr
      // 02f: l2i
      // 030: istore 15
      // 032: pop2
      // 033: dup2
      // 034: ldc2_w 62332775330163
      // 037: lxor
      // 038: lstore 16
      // 03a: dup2
      // 03b: ldc2_w 31813481549169
      // 03e: lxor
      // 03f: lstore 18
      // 041: dup2
      // 042: ldc2_w 94323728010739
      // 045: lxor
      // 046: lstore 20
      // 048: pop2
      // 049: ldc2_w -2104705091359262951
      // 04c: lload 9
      // 04e: invokedynamic Ü (JJ)I bsm=a/C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 053: istore 22
      // 055: iload 6
      // 057: iload 22
      // 059: ifeq 06f
      // 05c: ifle 072
      // 05f: goto 06d
      // 062: ldc2_w -2104614135173489556
      // 065: lload 9
      // 067: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06c: athrow
      // 06d: iload 4
      // 06f: ifgt 073
      // 072: return
      // 073: getstatic a/C.M Ljava/lang/ThreadLocal;
      // 076: invokevirtual java/lang/ThreadLocal.get ()Ljava/lang/Object;
      // 079: checkcast com/mojang/blaze3d/pipeline/RenderTarget
      // 07c: astore 23
      // 07e: iload 22
      // 080: ifeq 0a6
      // 083: aload 23
      // 085: ifnonnull 09c
      // 088: goto 096
      // 08b: ldc2_w -2104614135173489556
      // 08e: lload 9
      // 090: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 095: athrow
      // 096: aload 0
      // 097: invokestatic a/C0l.c (Lcom/mojang/blaze3d/pipeline/RenderPipeline;)Lcom/mojang/blaze3d/pipeline/RenderTarget;
      // 09a: astore 23
      // 09c: aload 0
      // 09d: iload 22
      // 09f: ifeq 0ba
      // 0a2: invokestatic a/C0l.u (Lcom/mojang/blaze3d/pipeline/RenderPipeline;)Lcom/mojang/blaze3d/pipeline/RenderPipeline;
      // 0a5: astore 0
      // 0a6: aload 23
      // 0a8: ifnull 0bd
      // 0ab: aload 0
      // 0ac: goto 0ba
      // 0af: ldc2_w -2104614135173489556
      // 0b2: lload 9
      // 0b4: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b9: athrow
      // 0ba: ifnonnull 0be
      // 0bd: return
      // 0be: aload 23
      // 0c0: invokestatic a/C.l (Lcom/mojang/blaze3d/pipeline/RenderTarget;)Lcom/mojang/blaze3d/textures/GpuTextureView;
      // 0c3: astore 24
      // 0c5: iload 22
      // 0c7: ifeq 0f9
      // 0ca: aload 24
      // 0cc: ifnonnull 0e9
      // 0cf: goto 0dd
      // 0d2: ldc2_w -2104614135173489556
      // 0d5: lload 9
      // 0d7: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dc: athrow
      // 0dd: return
      // 0de: ldc2_w -2104614135173489556
      // 0e1: lload 9
      // 0e3: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e8: athrow
      // 0e9: getstatic a/C.o La/Rs;
      // 0ec: aload 0
      // 0ed: aload 24
      // 0ef: invokevirtual com/mojang/blaze3d/textures/GpuTextureView.texture ()Lcom/mojang/blaze3d/textures/GpuTexture;
      // 0f2: invokevirtual com/mojang/blaze3d/textures/GpuTexture.getFormat ()Lcom/mojang/blaze3d/GpuFormat;
      // 0f5: invokevirtual a/Rs.c (Lcom/mojang/blaze3d/pipeline/RenderPipeline;Lcom/mojang/blaze3d/GpuFormat;)Lcom/mojang/blaze3d/pipeline/RenderPipeline;
      // 0f8: astore 0
      // 0f9: lload 20
      // 0fb: bipush 1
      // 0fc: anewarray 4
      // 0ff: dup_x2
      // 100: dup_x2
      // 101: pop
      // 102: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 105: bipush 0
      // 106: swap
      // 107: aastore
      // 108: invokestatic a/C.n ([Ljava/lang/Object;)La/CJx;
      // 10b: astore 25
      // 10d: aload 25
      // 10f: lload 11
      // 111: bipush 1
      // 112: anewarray 4
      // 115: dup_x2
      // 116: dup_x2
      // 117: pop
      // 118: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 11b: bipush 0
      // 11c: swap
      // 11d: aastore
      // 11e: invokevirtual a/CJx.x ([Ljava/lang/Object;)La/T4;
      // 121: aload 23
      // 123: aload 24
      // 125: aload 23
      // 127: lload 16
      // 129: bipush 2
      // 12a: anewarray 4
      // 12d: dup_x2
      // 12e: dup_x2
      // 12f: pop
      // 130: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 133: bipush 1
      // 134: swap
      // 135: aastore
      // 136: dup_x1
      // 137: swap
      // 138: bipush 0
      // 139: swap
      // 13a: aastore
      // 13b: invokestatic a/C.Y ([Ljava/lang/Object;)Ljava/util/Optional;
      // 13e: aload 23
      // 140: invokevirtual com/mojang/blaze3d/pipeline/RenderTarget.getDepthTextureView ()Lcom/mojang/blaze3d/textures/GpuTextureView;
      // 143: bipush 4
      // 144: anewarray 4
      // 147: dup_x1
      // 148: swap
      // 149: bipush 3
      // 14a: swap
      // 14b: aastore
      // 14c: dup_x1
      // 14d: swap
      // 14e: bipush 2
      // 14f: swap
      // 150: aastore
      // 151: dup_x1
      // 152: swap
      // 153: bipush 1
      // 154: swap
      // 155: aastore
      // 156: dup_x1
      // 157: swap
      // 158: bipush 0
      // 159: swap
      // 15a: aastore
      // 15b: invokevirtual a/T4.J ([Ljava/lang/Object;)La/T4;
      // 15e: aload 0
      // 15f: invokestatic com/mojang/blaze3d/systems/RenderSystem.getProjectionMatrixBuffer ()Lcom/mojang/blaze3d/buffers/GpuBufferSlice;
      // 162: invokestatic com/mojang/blaze3d/systems/RenderSystem.getDynamicUniforms ()Lnet/minecraft/client/renderer/DynamicUniforms;
      // 165: aload 7
      // 167: bipush 0
      // 168: anewarray 4
      // 16b: invokestatic a/C.s ([Ljava/lang/Object;)Lorg/joml/Vector4f;
      // 16e: getstatic a/C.P Lorg/joml/Vector3f;
      // 171: getstatic a/C.G Lorg/joml/Matrix4f;
      // 174: invokevirtual net/minecraft/client/renderer/DynamicUniforms.writeTransform (Lorg/joml/Matrix4f;Lorg/joml/Vector4f;Lorg/joml/Vector3f;Lorg/joml/Matrix4f;)Lcom/mojang/blaze3d/buffers/GpuBufferSlice;
      // 177: aload 8
      // 179: invokestatic a/tQ.k ()La/tQ;
      // 17c: bipush 5
      // 17d: anewarray 4
      // 180: dup_x1
      // 181: swap
      // 182: bipush 4
      // 183: swap
      // 184: aastore
      // 185: dup_x1
      // 186: swap
      // 187: bipush 3
      // 188: swap
      // 189: aastore
      // 18a: dup_x1
      // 18b: swap
      // 18c: bipush 2
      // 18d: swap
      // 18e: aastore
      // 18f: dup_x1
      // 190: swap
      // 191: bipush 1
      // 192: swap
      // 193: aastore
      // 194: dup_x1
      // 195: swap
      // 196: bipush 0
      // 197: swap
      // 198: aastore
      // 199: invokevirtual a/T4.B ([Ljava/lang/Object;)La/T4;
      // 19c: aload 1
      // 19d: aload 5
      // 19f: aload 2
      // 1a0: lload 18
      // 1a2: aload 3
      // 1a3: iload 4
      // 1a5: iload 6
      // 1a7: bipush 7
      // 1a9: anewarray 4
      // 1ac: dup_x1
      // 1ad: swap
      // 1ae: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1b1: bipush 6
      // 1b3: swap
      // 1b4: aastore
      // 1b5: dup_x1
      // 1b6: swap
      // 1b7: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1ba: bipush 5
      // 1bb: swap
      // 1bc: aastore
      // 1bd: dup_x1
      // 1be: swap
      // 1bf: bipush 4
      // 1c0: swap
      // 1c1: aastore
      // 1c2: dup_x2
      // 1c3: dup_x2
      // 1c4: pop
      // 1c5: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1c8: bipush 3
      // 1c9: swap
      // 1ca: aastore
      // 1cb: dup_x1
      // 1cc: swap
      // 1cd: bipush 2
      // 1ce: swap
      // 1cf: aastore
      // 1d0: dup_x1
      // 1d1: swap
      // 1d2: bipush 1
      // 1d3: swap
      // 1d4: aastore
      // 1d5: dup_x1
      // 1d6: swap
      // 1d7: bipush 0
      // 1d8: swap
      // 1d9: aastore
      // 1da: invokevirtual a/T4.i ([Ljava/lang/Object;)La/T4;
      // 1dd: pop
      // 1de: iload 13
      // 1e0: iload 14
      // 1e2: i2c
      // 1e3: aload 25
      // 1e5: iload 15
      // 1e7: i2s
      // 1e8: bipush 4
      // 1e9: anewarray 4
      // 1ec: dup_x1
      // 1ed: swap
      // 1ee: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1f1: bipush 3
      // 1f2: swap
      // 1f3: aastore
      // 1f4: dup_x1
      // 1f5: swap
      // 1f6: bipush 2
      // 1f7: swap
      // 1f8: aastore
      // 1f9: dup_x1
      // 1fa: swap
      // 1fb: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1fe: bipush 1
      // 1ff: swap
      // 200: aastore
      // 201: dup_x1
      // 202: swap
      // 203: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 206: bipush 0
      // 207: swap
      // 208: aastore
      // 209: invokestatic a/C.K ([Ljava/lang/Object;)V
      // 20c: return
      // try (49 -> 53): 54 java/lang/IllegalArgumentException
      // try (65 -> 69): 70 java/lang/IllegalArgumentException
      // try (82 -> 85): 86 java/lang/IllegalArgumentException
      // try (95 -> 99): 100 java/lang/IllegalArgumentException
      // try (97 -> 105): 105 java/lang/IllegalArgumentException
   }

   private static void p(Object[] var0) {
      DV var3 = (DV)var0[0];
      MeshData var1 = (MeshData)var0[2];
      Consumer var2 = (Consumer)var0[4];
      long var4 = (Long)var0[5];
      RenderPipeline var7 = (RenderPipeline)var0[1];
      int var8 = (Integer)var0[3];
      var4 = a ^ var4;
      long var10001 = var4 ^ 107986059641150L;
      int var9 = (int)((var4 ^ 107986059641150L) >>> 48);
      int var10 = (int)((var4 ^ 107986059641150L) << 16 >>> 32);
      int var11 = (int)(var10001 << 48 >>> 48);
      DrawState var12 = var1.drawState();
      Gg var10002 = xE.N(var1.vertexBuffer(), var12.format().getVertexSize(), (String)var0[6]);
      PrimitiveTopology var10003 = var12.primitiveTopology();
      short var10005 = (short)var9;
      Object[] var10010 = new Object[]{null, null, null, null, null, null, null, null, Integer.valueOf((char)var11)};
      var10010[7] = var10;
      var10010[6] = var2;
      var10010[5] = Integer.valueOf(var10005);
      var10010[4] = var8;
      var10010[3] = var10003;
      var10010[2] = var10002;
      var10010[1] = var7;
      var10010[0] = var3;
      O(var10010);
   }

   public static void l(RenderPipeline var0, Gg var1, PrimitiveTopology var2, int var3, Consumer<RenderPass> var4) {
      long var5 = a ^ 123270981152492L;
      long var10001 = var5 ^ 108587076217813L;
      int var7 = (int)((var5 ^ 108587076217813L) >>> 48);
      int var8 = (int)((var5 ^ 108587076217813L) << 16 >>> 32);
      int var9 = (int)(var10001 << 48 >>> 48);
      DV var10000 = DV.q;
      short var10005 = (short)var7;
      Object[] var10010 = new Object[]{null, null, null, null, null, null, null, null, Integer.valueOf((char)var9)};
      var10010[7] = var8;
      var10010[6] = var4;
      var10010[5] = Integer.valueOf(var10005);
      var10010[4] = var3;
      var10010[3] = var2;
      var10010[2] = var1;
      var10010[1] = var0;
      var10010[0] = var10000;
      O(var10010);
   }

   private static void O(Object[] var0) {
      Gg var3 = (Gg)var0[2];
      DV var1 = (DV)var0[0];
      Consumer var4 = (Consumer)var0[6];
      int var5 = (Integer)var0[5];
      PrimitiveTopology var7 = (PrimitiveTopology)var0[3];
      RenderPipeline var9 = (RenderPipeline)var0[1];
      int var8 = (Integer)var0[8];
      int var6 = (Integer)var0[7];
      long var10 = ((long)var5 << 48 | (long)var6 << 32 >>> 16 | (long)var8 << 48 >>> 48) ^ a;
      long var12 = var10 ^ 60583333047682L;
      long var10001 = var10 ^ 22788183896053L;
      int var14 = (int)((var10 ^ 22788183896053L) >>> 32);
      int var15 = (int)((var10 ^ 22788183896053L) << 32 >>> 48);
      int var16 = (int)(var10001 << 48 >>> 48);
      long var17 = var10 ^ 41089897764482L;
      long var19 = var10 ^ 26131289061116L;
      long var21 = var10 ^ 1104367102592L;
      long var23 = var10 ^ 79334259927554L;
      int var25 = c<"Ü">(377044737426706664L, var10);
      int var10000 = var25;
      RenderTarget var26 = M.get();

      label61: {
         label66: {
            label59: {
               try {
                  if (var10000 == 0) {
                     break label66;
                  }

                  if (var26 != null) {
                     break label59;
                  }
               } catch (IllegalArgumentException var35) {
                  throw c<"Ü">(var35, 377164882138315677L, var10);
               }

               var26 = C0l.c(var9);
            }

            var37 = var9;
            if (var8 >= 0) {
               if (var25 == 0) {
                  break label61;
               }

               var37 = C0l.u(var9);
            }

            var9 = var37;
         }

         try {
            if (var26 == null) {
               return;
            }

            var37 = var9;
         } catch (IllegalArgumentException var34) {
            throw c<"Ü">(var34, 377164882138315677L, var10);
         }
      }

      if (var37 != null) {
         GpuTextureView var27 = l(var26);

         label40: {
            try {
               var38 = var27;
               if (var25 == 0) {
                  break label40;
               }

               if (var27 == null) {
                  return;
               }
            } catch (IllegalArgumentException var33) {
               throw c<"Ü">(var33, 377164882138315677L, var10);
            }

            var38 = var26.getDepthTextureView();
         }

         GpuTextureView var28 = var38;
         var9 = o.c(var9, var27.texture().getFormat());
         int var29 = var7.indexCount((Integer)var0[4]);
         AutoStorageIndexBuffer var30 = RenderSystem.getSequentialBuffer(var7);
         GpuBuffer var31 = var30.getBuffer(var29);
         CJx var32 = n(new Object[]{var23});
         T4 var39 = var32.x(new Object[]{var12})
            .J(new Object[]{var26, var27, Y(new Object[]{var26, var17}), var28})
            .B(new Object[]{var9, RenderSystem.getProjectionMatrixBuffer(), F(new Object[]{var1, var19}), var4, tQ.k()});
         IndexType var10005 = var30.type();
         Object[] var10009 = new Object[]{null, null, null, null, null, null, 1};
         var10009[5] = var29;
         var10009[4] = var10005;
         var10009[3] = var21;
         var10009[2] = var31;
         var10009[1] = null;
         var10009[0] = var3;
         var39.i(var10009);
         char var40 = (char)var15;
         Object[] var41 = new Object[]{null, null, var32, Integer.valueOf((short)var16)};
         var41[1] = Integer.valueOf(var40);
         var41[0] = var14;
         K(var41);
      }
   }

   private static void j(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 0
      // 001: dup
      // 002: bipush 2
      // 003: aaload
      // 004: checkcast com/mojang/blaze3d/pipeline/RenderPipeline
      // 007: astore 5
      // 009: dup
      // 00a: bipush 5
      // 00b: aaload
      // 00c: checkcast java/util/function/Consumer
      // 00f: astore 2
      // 010: dup
      // 011: bipush 3
      // 012: aaload
      // 013: checkcast com/mojang/blaze3d/vertex/MeshData
      // 016: astore 6
      // 018: dup
      // 019: bipush 0
      // 01a: aaload
      // 01b: checkcast com/mojang/blaze3d/pipeline/RenderTarget
      // 01e: astore 1
      // 01f: dup
      // 020: bipush 1
      // 021: aaload
      // 022: checkcast a/DV
      // 025: astore 7
      // 027: dup
      // 028: bipush 4
      // 029: aaload
      // 02a: checkcast java/lang/Long
      // 02d: invokevirtual java/lang/Long.longValue ()J
      // 030: lstore 3
      // 031: pop
      // 032: getstatic a/C.a J
      // 035: lload 3
      // 036: lxor
      // 037: lstore 3
      // 038: lload 3
      // 039: dup2
      // 03a: ldc2_w 120479854491319
      // 03d: lxor
      // 03e: lstore 8
      // 040: dup2
      // 041: ldc2_w 11209769069832
      // 044: lxor
      // 045: lstore 10
      // 047: dup2
      // 048: ldc2_w 62307841117558
      // 04b: lxor
      // 04c: lstore 12
      // 04e: dup2
      // 04f: ldc2_w 86440102200368
      // 052: lxor
      // 053: lstore 14
      // 055: pop2
      // 056: ldc2_w 4517459773917626276
      // 059: lload 3
      // 05a: invokedynamic Ü (JJ)I bsm=a/C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05f: invokestatic a/C.H ()V
      // 062: aload 5
      // 064: invokestatic a/C0l.u (Lcom/mojang/blaze3d/pipeline/RenderPipeline;)Lcom/mojang/blaze3d/pipeline/RenderPipeline;
      // 067: astore 5
      // 069: istore 20
      // 06b: aload 5
      // 06d: ifnull 093
      // 070: aload 1
      // 071: iload 20
      // 073: ifne 095
      // 076: goto 083
      // 079: ldc2_w 4517631703263739927
      // 07c: lload 3
      // 07d: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 082: athrow
      // 083: ifnonnull 094
      // 086: goto 093
      // 089: ldc2_w 4517631703263739927
      // 08c: lload 3
      // 08d: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 092: athrow
      // 093: return
      // 094: aload 1
      // 095: invokestatic a/C.l (Lcom/mojang/blaze3d/pipeline/RenderTarget;)Lcom/mojang/blaze3d/textures/GpuTextureView;
      // 098: astore 21
      // 09a: aload 21
      // 09c: iload 20
      // 09e: ifne 0b6
      // 0a1: ifnonnull 0b2
      // 0a4: goto 0b1
      // 0a7: ldc2_w 4517631703263739927
      // 0aa: lload 3
      // 0ab: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b0: athrow
      // 0b1: return
      // 0b2: aload 1
      // 0b3: invokevirtual com/mojang/blaze3d/pipeline/RenderTarget.getDepthTextureView ()Lcom/mojang/blaze3d/textures/GpuTextureView;
      // 0b6: astore 22
      // 0b8: getstatic a/C.o La/Rs;
      // 0bb: aload 5
      // 0bd: aload 21
      // 0bf: invokevirtual com/mojang/blaze3d/textures/GpuTextureView.texture ()Lcom/mojang/blaze3d/textures/GpuTexture;
      // 0c2: invokevirtual com/mojang/blaze3d/textures/GpuTexture.getFormat ()Lcom/mojang/blaze3d/GpuFormat;
      // 0c5: invokevirtual a/Rs.c (Lcom/mojang/blaze3d/pipeline/RenderPipeline;Lcom/mojang/blaze3d/GpuFormat;)Lcom/mojang/blaze3d/pipeline/RenderPipeline;
      // 0c8: astore 5
      // 0ca: aload 6
      // 0cc: invokevirtual com/mojang/blaze3d/vertex/MeshData.drawState ()Lcom/mojang/blaze3d/vertex/MeshData$DrawState;
      // 0cf: astore 23
      // 0d1: aload 23
      // 0d3: invokevirtual com/mojang/blaze3d/vertex/MeshData$DrawState.primitiveTopology ()Lcom/mojang/blaze3d/PrimitiveTopology;
      // 0d6: astore 24
      // 0d8: aload 23
      // 0da: invokevirtual com/mojang/blaze3d/vertex/MeshData$DrawState.vertexCount ()I
      // 0dd: istore 25
      // 0df: aload 24
      // 0e1: iload 25
      // 0e3: invokevirtual com/mojang/blaze3d/PrimitiveTopology.indexCount (I)I
      // 0e6: istore 26
      // 0e8: aload 6
      // 0ea: invokevirtual com/mojang/blaze3d/vertex/MeshData.vertexBuffer ()Ljava/nio/ByteBuffer;
      // 0ed: aload 23
      // 0ef: invokevirtual com/mojang/blaze3d/vertex/MeshData$DrawState.format ()Lcom/mojang/blaze3d/vertex/VertexFormat;
      // 0f2: invokevirtual com/mojang/blaze3d/vertex/VertexFormat.getVertexSize ()I
      // 0f5: sipush 17220
      // 0f8: ldc2_w 3793752783393962928
      // 0fb: lload 3
      // 0fc: lxor
      // 0fd: invokedynamic p (IJ)Ljava/lang/String; bsm=a/C.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 102: invokestatic a/xE.N (Ljava/nio/ByteBuffer;ILjava/lang/String;)La/Gg;
      // 105: astore 27
      // 107: aload 24
      // 109: invokestatic com/mojang/blaze3d/systems/RenderSystem.getSequentialBuffer (Lcom/mojang/blaze3d/PrimitiveTopology;)Lcom/mojang/blaze3d/systems/RenderSystem$AutoStorageIndexBuffer;
      // 10c: iload 26
      // 10e: invokevirtual com/mojang/blaze3d/systems/RenderSystem$AutoStorageIndexBuffer.getBuffer (I)Lcom/mojang/blaze3d/buffers/GpuBuffer;
      // 111: astore 28
      // 113: aload 7
      // 115: lload 12
      // 117: bipush 2
      // 118: anewarray 4
      // 11b: dup_x2
      // 11c: dup_x2
      // 11d: pop
      // 11e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 121: bipush 1
      // 122: swap
      // 123: aastore
      // 124: dup_x1
      // 125: swap
      // 126: bipush 0
      // 127: swap
      // 128: aastore
      // 129: invokestatic a/C.F ([Ljava/lang/Object;)Lcom/mojang/blaze3d/buffers/GpuBufferSlice;
      // 12c: astore 29
      // 12e: aload 21
      // 130: invokestatic a/jf.Q (Lcom/mojang/blaze3d/textures/GpuTextureView;)V
      // 133: invokestatic com/mojang/blaze3d/systems/RenderSystem.getDevice ()Lcom/mojang/blaze3d/systems/GpuDevice;
      // 136: invokevirtual com/mojang/blaze3d/systems/GpuDevice.createCommandEncoder ()Lcom/mojang/blaze3d/systems/CommandEncoder;
      // 139: astore 30
      // 13b: aload 30
      // 13d: lload 14
      // 13f: invokedynamic get (J)Ljava/util/function/Supplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, a/C.lambda$executeToTarget$0 (J)Ljava/lang/String;, ()Ljava/lang/String; ]
      // 144: aload 21
      // 146: aload 1
      // 147: lload 10
      // 149: bipush 2
      // 14a: anewarray 4
      // 14d: dup_x2
      // 14e: dup_x2
      // 14f: pop
      // 150: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 153: bipush 1
      // 154: swap
      // 155: aastore
      // 156: dup_x1
      // 157: swap
      // 158: bipush 0
      // 159: swap
      // 15a: aastore
      // 15b: invokestatic a/C.Y ([Ljava/lang/Object;)Ljava/util/Optional;
      // 15e: aload 22
      // 160: invokestatic java/util/OptionalDouble.empty ()Ljava/util/OptionalDouble;
      // 163: invokevirtual com/mojang/blaze3d/systems/CommandEncoder.createRenderPass (Ljava/util/function/Supplier;Lcom/mojang/blaze3d/textures/GpuTextureView;Ljava/util/Optional;Lcom/mojang/blaze3d/textures/GpuTextureView;Ljava/util/OptionalDouble;)Lcom/mojang/blaze3d/systems/RenderPass;
      // 166: astore 31
      // 168: invokestatic a/oR.q ()V
      // 16b: aload 5
      // 16d: invokestatic a/Ks.c (Lcom/mojang/blaze3d/pipeline/RenderPipeline;)V
      // 170: aload 31
      // 172: aload 5
      // 174: invokevirtual com/mojang/blaze3d/systems/RenderPass.setPipeline (Lcom/mojang/blaze3d/pipeline/RenderPipeline;)V
      // 177: invokestatic a/oR.f ()V
      // 17a: aload 31
      // 17c: lconst_1
      // 17d: lload 3
      // 17e: lcmp
      // 17f: ifge 238
      // 182: iload 20
      // 184: ifne 238
      // 187: aload 5
      // 189: invokestatic com/mojang/blaze3d/systems/RenderSystem.getProjectionMatrixBuffer ()Lcom/mojang/blaze3d/buffers/GpuBufferSlice;
      // 18c: aload 29
      // 18e: astore 16
      // 190: astore 17
      // 192: astore 18
      // 194: astore 19
      // 196: lload 3
      // 197: lconst_0
      // 198: lcmp
      // 199: ifle 1d4
      // 19c: lload 8
      // 19e: aload 19
      // 1a0: aload 18
      // 1a2: aload 17
      // 1a4: aload 16
      // 1a6: bipush 5
      // 1a7: anewarray 4
      // 1aa: dup_x1
      // 1ab: swap
      // 1ac: bipush 4
      // 1ad: swap
      // 1ae: aastore
      // 1af: dup_x1
      // 1b0: swap
      // 1b1: bipush 3
      // 1b2: swap
      // 1b3: aastore
      // 1b4: dup_x1
      // 1b5: swap
      // 1b6: bipush 2
      // 1b7: swap
      // 1b8: aastore
      // 1b9: dup_x1
      // 1ba: swap
      // 1bb: bipush 1
      // 1bc: swap
      // 1bd: aastore
      // 1be: dup_x2
      // 1bf: dup_x2
      // 1c0: pop
      // 1c1: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1c4: bipush 0
      // 1c5: swap
      // 1c6: aastore
      // 1c7: invokestatic a/C.E ([Ljava/lang/Object;)V
      // 1ca: aload 31
      // 1cc: aload 21
      // 1ce: invokestatic a/GN.T (Lcom/mojang/blaze3d/systems/RenderPass;Lcom/mojang/blaze3d/textures/GpuTextureView;)Z
      // 1d1: ifeq 236
      // 1d4: aload 2
      // 1d5: iload 20
      // 1d7: ifne 1f8
      // 1da: goto 1e7
      // 1dd: ldc2_w 4517631703263739927
      // 1e0: lload 3
      // 1e1: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e6: athrow
      // 1e7: ifnull 1ff
      // 1ea: goto 1f7
      // 1ed: ldc2_w 4517631703263739927
      // 1f0: lload 3
      // 1f1: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f6: athrow
      // 1f7: aload 2
      // 1f8: aload 31
      // 1fa: invokeinterface java/util/function/Consumer.accept (Ljava/lang/Object;)V 2
      // 1ff: aload 31
      // 201: bipush 0
      // 202: aload 27
      // 204: invokevirtual a/Gg.eS ()Lcom/mojang/blaze3d/buffers/GpuBuffer;
      // 207: invokevirtual com/mojang/blaze3d/buffers/GpuBuffer.slice ()Lcom/mojang/blaze3d/buffers/GpuBufferSlice;
      // 20a: invokevirtual com/mojang/blaze3d/systems/RenderPass.setVertexBuffer (ILcom/mojang/blaze3d/buffers/GpuBufferSlice;)V
      // 20d: aload 31
      // 20f: aload 28
      // 211: aload 24
      // 213: invokestatic com/mojang/blaze3d/systems/RenderSystem.getSequentialBuffer (Lcom/mojang/blaze3d/PrimitiveTopology;)Lcom/mojang/blaze3d/systems/RenderSystem$AutoStorageIndexBuffer;
      // 216: invokevirtual com/mojang/blaze3d/systems/RenderSystem$AutoStorageIndexBuffer.type ()Lcom/mojang/blaze3d/IndexType;
      // 219: invokevirtual com/mojang/blaze3d/systems/RenderPass.setIndexBuffer (Lcom/mojang/blaze3d/buffers/GpuBuffer;Lcom/mojang/blaze3d/IndexType;)V
      // 21c: aload 31
      // 21e: iload 26
      // 220: bipush 1
      // 221: bipush 0
      // 222: aload 27
      // 224: invokevirtual a/Gg.KN ()I
      // 227: bipush 0
      // 228: invokevirtual com/mojang/blaze3d/systems/RenderPass.drawIndexed (IIIII)V
      // 22b: getstatic a/C.q J
      // 22e: lconst_1
      // 22f: ladd
      // 230: putstatic a/C.q J
      // 233: invokestatic a/oR.S ()V
      // 236: aload 31
      // 238: iload 20
      // 23a: ifne 24f
      // 23d: ifnull 282
      // 240: goto 24d
      // 243: ldc2_w 4517631703263739927
      // 246: lload 3
      // 247: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24c: athrow
      // 24d: aload 31
      // 24f: invokevirtual com/mojang/blaze3d/systems/RenderPass.close ()V
      // 252: goto 282
      // 255: astore 32
      // 257: iload 20
      // 259: ifne 273
      // 25c: aload 31
      // 25e: ifnull 27f
      // 261: goto 26e
      // 264: ldc2_w 4517631703263739927
      // 267: lload 3
      // 268: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26d: athrow
      // 26e: aload 31
      // 270: invokevirtual com/mojang/blaze3d/systems/RenderPass.close ()V
      // 273: goto 27f
      // 276: astore 33
      // 278: aload 32
      // 27a: aload 33
      // 27c: invokevirtual java/lang/Throwable.addSuppressed (Ljava/lang/Throwable;)V
      // 27f: aload 32
      // 281: athrow
      // 282: return
      // try (245 -> 254): 255 java/lang/Throwable
      // try (206 -> 248): 249 java/lang/Throwable
      // try (83 -> 87): 88 java/lang/Throwable
      // try (65 -> 74): 75 java/lang/Throwable
      // try (63 -> 68): 69 java/lang/Throwable
      // try (181 -> 287): 299 java/lang/Throwable
      // try (300 -> 304): 305 java/lang/Throwable
      // try (288 -> 291): 292 java/lang/Throwable
      // try (309 -> 311): 312 java/lang/Throwable
   }

   public static void P(RenderPipeline var0, MeshData var1) {
      N(var0, var1, null);
   }

   public static void v(RenderPipeline var0, MeshData var1) {
      i(var0, var1, null);
   }

   public static void w(RenderPipeline var0, MeshData var1) {
      U(var0, var1, null);
   }

   public static RenderTarget C(RenderPipeline var0) {
      long var1 = a ^ 26526726434047L;
      int var10000 = c<"Ü">(-3767130306730784083L, var1);
      RenderTarget var4 = M.get();
      int var3 = var10000;

      try {
         if (var3 != 0) {
            return var4;
         }

         if (var4 != null) {
            return var4;
         }
      } catch (IllegalArgumentException var5) {
         throw c<"Ü">(var5, -3767101305297177314L, var1);
      }

      return C0l.c(var0);
   }

   public static long W() {
      return J;
   }

   public static void U() {
      J++;
      ve.s();
      oR.D(xE.B(), gW.U());
      xE.L();
      Rc.v();
      Ks.R();
   }

   public static void K() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/C.a J
      // 003: ldc2_w 138126658580249
      // 006: lxor
      // 007: lstore 0
      // 008: lload 0
      // 009: dup2
      // 00a: ldc2_w 56498763698494
      // 00d: lxor
      // 00e: lstore 2
      // 00f: pop2
      // 010: ldc2_w -4008615345780875891
      // 013: lload 0
      // 014: invokedynamic Ü (JJ)I bsm=a/C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 019: invokestatic a/C.H ()V
      // 01c: istore 4
      // 01e: invokestatic a/Qs.K ()V
      // 021: iload 4
      // 023: invokestatic a/CFk.x ()V
      // 026: getstatic a/eI.m La/eI;
      // 029: invokevirtual a/eI.F ()V
      // 02c: getstatic a/AA.w La/AA;
      // 02f: invokevirtual a/AA.y ()V
      // 032: invokestatic a/Ki.p ()V
      // 035: invokestatic a/jX.j ()V
      // 038: ifeq 0bd
      // 03b: invokestatic a/BY.g ()V
      // 03e: invokestatic a/BK.m ()V
      // 041: invokestatic a/gW.c ()V
      // 044: invokestatic a/_P.M ()La/gF;
      // 047: invokevirtual a/gF.T ()V
      // 04a: invokestatic a/C0X.h ()V
      // 04d: invokestatic a/QD.x ()V
      // 050: invokestatic a/ve.E ()V
      // 053: getstatic a/C.I La/Gg;
      // 056: ifnull 0a7
      // 059: goto 066
      // 05c: ldc2_w -4008497434414418184
      // 05f: lload 0
      // 060: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 065: athrow
      // 066: getstatic a/C.I La/Gg;
      // 069: iload 4
      // 06b: ifeq 0c0
      // 06e: goto 07b
      // 071: ldc2_w -4008497434414418184
      // 074: lload 0
      // 075: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07a: athrow
      // 07b: invokevirtual a/Gg.eS ()Lcom/mojang/blaze3d/buffers/GpuBuffer;
      // 07e: invokevirtual com/mojang/blaze3d/buffers/GpuBuffer.isClosed ()Z
      // 081: ifne 0a7
      // 084: goto 091
      // 087: ldc2_w -4008497434414418184
      // 08a: lload 0
      // 08b: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 090: athrow
      // 091: getstatic a/C.I La/Gg;
      // 094: invokevirtual a/Gg.eS ()Lcom/mojang/blaze3d/buffers/GpuBuffer;
      // 097: invokevirtual com/mojang/blaze3d/buffers/GpuBuffer.close ()V
      // 09a: goto 0a7
      // 09d: ldc2_w -4008497434414418184
      // 0a0: lload 0
      // 0a1: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a6: athrow
      // 0a7: aconst_null
      // 0a8: iload 4
      // 0aa: ifeq 105
      // 0ad: putstatic a/C.I La/Gg;
      // 0b0: goto 0bd
      // 0b3: ldc2_w -4008497434414418184
      // 0b6: lload 0
      // 0b7: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bc: athrow
      // 0bd: getstatic a/C.N La/Gg;
      // 0c0: ifnull 104
      // 0c3: getstatic a/C.N La/Gg;
      // 0c6: iload 4
      // 0c8: ifeq 0fe
      // 0cb: goto 0d8
      // 0ce: ldc2_w -4008497434414418184
      // 0d1: lload 0
      // 0d2: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d7: athrow
      // 0d8: invokevirtual a/Gg.eS ()Lcom/mojang/blaze3d/buffers/GpuBuffer;
      // 0db: invokevirtual com/mojang/blaze3d/buffers/GpuBuffer.isClosed ()Z
      // 0de: ifne 104
      // 0e1: goto 0ee
      // 0e4: ldc2_w -4008497434414418184
      // 0e7: lload 0
      // 0e8: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ed: athrow
      // 0ee: getstatic a/C.N La/Gg;
      // 0f1: goto 0fe
      // 0f4: ldc2_w -4008497434414418184
      // 0f7: lload 0
      // 0f8: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fd: athrow
      // 0fe: invokevirtual a/Gg.eS ()Lcom/mojang/blaze3d/buffers/GpuBuffer;
      // 101: invokevirtual com/mojang/blaze3d/buffers/GpuBuffer.close ()V
      // 104: aconst_null
      // 105: putstatic a/C.N La/Gg;
      // 108: lload 2
      // 109: bipush 1
      // 10a: anewarray 4
      // 10d: dup_x2
      // 10e: dup_x2
      // 10f: pop
      // 110: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 113: bipush 0
      // 114: swap
      // 115: aastore
      // 116: invokestatic a/C.x ([Ljava/lang/Object;)V
      // 119: invokestatic a/xE.q ()V
      // 11c: invokestatic a/s9.R ()V
      // 11f: invokestatic a/oR.A ()V
      // 122: iload 4
      // 124: ifne 158
      // 127: ldc2_w -4008439250329572223
      // 12a: lload 0
      // 12b: invokedynamic Ü (JJ)Z bsm=a/C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 130: ifeq 14e
      // 133: goto 140
      // 136: ldc2_w -4008497434414418184
      // 139: lload 0
      // 13a: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13f: athrow
      // 140: bipush 0
      // 141: goto 14f
      // 144: ldc2_w -4008497434414418184
      // 147: lload 0
      // 148: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14d: athrow
      // 14e: bipush 1
      // 14f: ldc2_w -4008666577699371647
      // 152: lload 0
      // 153: invokedynamic Ü (ZJJ)V bsm=a/C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 158: return
      // try (15 -> 35): 36 java/lang/IllegalArgumentException
      // try (25 -> 43): 44 java/lang/IllegalArgumentException
      // try (40 -> 51): 52 java/lang/IllegalArgumentException
      // try (48 -> 59): 60 java/lang/IllegalArgumentException
      // try (64 -> 68): 69 java/lang/IllegalArgumentException
      // try (74 -> 78): 79 java/lang/IllegalArgumentException
      // try (75 -> 86): 87 java/lang/IllegalArgumentException
      // try (83 -> 92): 93 java/lang/IllegalArgumentException
      // try (100 -> 121): 122 java/lang/IllegalArgumentException
      // try (117 -> 128): 128 java/lang/IllegalArgumentException
   }

   private static GpuBufferSlice F(Object[] var0) {
      long var1 = (Long)var0[1];
      var1 = a ^ var1;

      Matrix4f var10000;
      label26: {
         label25: {
            label24: {
               try {
                  switch (oQ.J[((DV)var0[0]).ordinal()]) {
                     case 1:
                        break label25;
                     case 2:
                        break label24;
                     case 3:
                        break;
                     default:
                        throw new MatchException(null, null);
                  }
               } catch (IllegalArgumentException var5) {
                  throw c<"Ü">(var5, 6089584030165068324L, var1);
               }

               var10000 = RenderSystem.getModelViewMatrixCopy();
               break label26;
            }

            var10000 = F;
            break label26;
         }

         var10000 = Y;
      }

      Matrix4f var4 = var10000;
      return RenderSystem.getDynamicUniforms().writeTransform(var4, s(new Object[0]), P, G);
   }

   private static Vector4f s(Object[] var0) {
      float[] var1 = fo.d();
      return new Vector4f(var1[0], var1[1], var1[2], var1[3]);
   }

   static void E(Object[] param0) {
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
      // 00a: lstore 5
      // 00c: dup
      // 00d: bipush 3
      // 00e: aaload
      // 00f: checkcast com/mojang/blaze3d/buffers/GpuBufferSlice
      // 012: astore 1
      // 013: dup
      // 014: bipush 4
      // 015: aaload
      // 016: checkcast com/mojang/blaze3d/buffers/GpuBufferSlice
      // 019: astore 2
      // 01a: dup
      // 01b: bipush 2
      // 01c: aaload
      // 01d: checkcast com/mojang/blaze3d/pipeline/RenderPipeline
      // 020: astore 3
      // 021: dup
      // 022: bipush 1
      // 023: aaload
      // 024: checkcast com/mojang/blaze3d/systems/RenderPass
      // 027: astore 4
      // 029: pop
      // 02a: getstatic a/C.a J
      // 02d: lload 5
      // 02f: lxor
      // 030: lstore 5
      // 032: lload 5
      // 034: dup2
      // 035: ldc2_w 120396390924810
      // 038: lxor
      // 039: lstore 7
      // 03b: pop2
      // 03c: ldc2_w 3405634954705366614
      // 03f: lload 5
      // 041: invokedynamic Ü (JJ)I bsm=a/C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 046: lload 7
      // 048: aload 3
      // 049: bipush 2
      // 04a: anewarray 4
      // 04d: dup_x1
      // 04e: swap
      // 04f: bipush 1
      // 050: swap
      // 051: aastore
      // 052: dup_x2
      // 053: dup_x2
      // 054: pop
      // 055: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 058: bipush 0
      // 059: swap
      // 05a: aastore
      // 05b: invokestatic a/C.p ([Ljava/lang/Object;)Ljava/util/Set;
      // 05e: astore 10
      // 060: istore 9
      // 062: aload 10
      // 064: sipush 25720
      // 067: ldc2_w 5223446796084546933
      // 06a: lload 5
      // 06c: lxor
      // 06d: invokedynamic p (IJ)Ljava/lang/String; bsm=a/C.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 072: iload 9
      // 074: ifne 0ab
      // 077: invokeinterface java/util/Set.contains (Ljava/lang/Object;)Z 2
      // 07c: ifne 0ec
      // 07f: goto 08d
      // 082: ldc2_w 3405804685568774629
      // 085: lload 5
      // 087: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08c: athrow
      // 08d: aload 10
      // 08f: sipush 5393
      // 092: ldc2_w 5571635707596733461
      // 095: lload 5
      // 097: lxor
      // 098: invokedynamic p (IJ)Ljava/lang/String; bsm=a/C.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09d: goto 0ab
      // 0a0: ldc2_w 3405804685568774629
      // 0a3: lload 5
      // 0a5: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0aa: athrow
      // 0ab: iload 9
      // 0ad: ifne 0e4
      // 0b0: invokeinterface java/util/Set.contains (Ljava/lang/Object;)Z 2
      // 0b5: ifne 0ec
      // 0b8: goto 0c6
      // 0bb: ldc2_w 3405804685568774629
      // 0be: lload 5
      // 0c0: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c5: athrow
      // 0c6: aload 10
      // 0c8: sipush 30704
      // 0cb: ldc2_w 4626540794686086899
      // 0ce: lload 5
      // 0d0: lxor
      // 0d1: invokedynamic p (IJ)Ljava/lang/String; bsm=a/C.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d6: goto 0e4
      // 0d9: ldc2_w 3405804685568774629
      // 0dc: lload 5
      // 0de: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e3: athrow
      // 0e4: invokeinterface java/util/Set.contains (Ljava/lang/Object;)Z 2
      // 0e9: ifeq 0ff
      // 0ec: aload 4
      // 0ee: invokestatic com/mojang/blaze3d/systems/RenderSystem.bindDefaultUniforms (Lcom/mojang/blaze3d/systems/RenderPass;)V
      // 0f1: goto 0ff
      // 0f4: ldc2_w 3405804685568774629
      // 0f7: lload 5
      // 0f9: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fe: athrow
      // 0ff: aload 1
      // 100: lload 5
      // 102: lconst_1
      // 103: lcmp
      // 104: ifle 166
      // 107: iload 9
      // 109: ifne 166
      // 10c: ifnull 165
      // 10f: goto 11d
      // 112: ldc2_w 3405804685568774629
      // 115: lload 5
      // 117: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11c: athrow
      // 11d: aload 10
      // 11f: sipush 20975
      // 122: ldc2_w 4862983715749279976
      // 125: lload 5
      // 127: lxor
      // 128: invokedynamic p (IJ)Ljava/lang/String; bsm=a/C.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12d: invokeinterface java/util/Set.contains (Ljava/lang/Object;)Z 2
      // 132: ifeq 165
      // 135: goto 143
      // 138: ldc2_w 3405804685568774629
      // 13b: lload 5
      // 13d: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 142: athrow
      // 143: aload 4
      // 145: sipush 20975
      // 148: ldc2_w 4862983715749279976
      // 14b: lload 5
      // 14d: lxor
      // 14e: invokedynamic p (IJ)Ljava/lang/String; bsm=a/C.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 153: aload 1
      // 154: invokevirtual com/mojang/blaze3d/systems/RenderPass.setUniform (Ljava/lang/String;Lcom/mojang/blaze3d/buffers/GpuBufferSlice;)V
      // 157: goto 165
      // 15a: ldc2_w 3405804685568774629
      // 15d: lload 5
      // 15f: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 164: athrow
      // 165: aload 2
      // 166: ifnull 1b1
      // 169: aload 10
      // 16b: sipush 9568
      // 16e: ldc2_w 2238761861178084462
      // 171: lload 5
      // 173: lxor
      // 174: invokedynamic p (IJ)Ljava/lang/String; bsm=a/C.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 179: invokeinterface java/util/Set.contains (Ljava/lang/Object;)Z 2
      // 17e: ifeq 1b1
      // 181: goto 18f
      // 184: ldc2_w 3405804685568774629
      // 187: lload 5
      // 189: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18e: athrow
      // 18f: aload 4
      // 191: sipush 9568
      // 194: ldc2_w 2238761861178084462
      // 197: lload 5
      // 199: lxor
      // 19a: invokedynamic p (IJ)Ljava/lang/String; bsm=a/C.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19f: aload 2
      // 1a0: invokevirtual com/mojang/blaze3d/systems/RenderPass.setUniform (Ljava/lang/String;Lcom/mojang/blaze3d/buffers/GpuBufferSlice;)V
      // 1a3: goto 1b1
      // 1a6: ldc2_w 3405804685568774629
      // 1a9: lload 5
      // 1ab: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b0: athrow
      // 1b1: return
      // try (60 -> 70): 71 java/lang/IllegalArgumentException
      // try (68 -> 81): 82 java/lang/IllegalArgumentException
      // try (86 -> 90): 91 java/lang/IllegalArgumentException
      // try (88 -> 101): 102 java/lang/IllegalArgumentException
      // try (106 -> 110): 111 java/lang/IllegalArgumentException
      // try (115 -> 123): 124 java/lang/IllegalArgumentException
      // try (122 -> 136): 137 java/lang/IllegalArgumentException
      // try (128 -> 149): 150 java/lang/IllegalArgumentException
      // try (155 -> 164): 165 java/lang/IllegalArgumentException
      // try (156 -> 177): 178 java/lang/IllegalArgumentException
   }

   static boolean j(Object[] var0) {
      RenderPipeline var1 = (RenderPipeline)var0[1];
      long var2 = (Long)var0[0];
      var2 = a ^ var2;
      long var4 = var2 ^ 102534344613116L;
      return p(new Object[]{var4, var1}).contains(a<"p">(9568, 2238744435873239704L ^ var2));
   }

   private static Set p(Object[] var0) {
      RenderPipeline var1 = (RenderPipeline)var0[1];
      long var2 = (Long)var0[0];
      var2 = a ^ var2;
      long var4 = var2 ^ 70501929716949L;
      return z.computeIfAbsent(var1, var2x -> {
         var4 = a ^ var4;
         int var10000 = c<"Ü">(2421961844902327375L, var4);
         HashSet var4x = new HashSet();
         int var3 = var10000;

         label40:
         for (UniformDescription var6x : BindGroupLayout.flattenUniforms(var2x.getBindGroupLayouts())) {
            if (1L > var4) {
               try {
                  if (var3 != 0) {
                     continue;
                  }
               } catch (IllegalArgumentException var9) {
                  throw c<"Ü">(var9, 2422079194731585338L, var4);
               }

               if (-2147352313516427189L < var4) {
                  break;
               }
            }

            do {
               try {
                  if (var3 == 0) {
                     return var4x;
                  }

                  var4x.add(var6x.name());
               } catch (IllegalArgumentException var8) {
                  throw c<"Ü">(var8, 2422079194731585338L, var4);
               }

               try {
                  if (var3 != 0) {
                     continue label40;
                  }
               } catch (IllegalArgumentException var7) {
                  throw c<"Ü">(var7, 2422079194731585338L, var4);
               }
            } while (-2147352313516427189L >= var4);
            break;
         }

         return Set.copyOf(var4x);
      });
   }

   private static Gg C(Object[] param0) {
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
      // 0c: getstatic a/C.a J
      // 0f: lload 1
      // 10: lxor
      // 11: lstore 1
      // 12: lload 1
      // 13: dup2
      // 14: ldc2_w 87276841682697
      // 17: lxor
      // 18: lstore 3
      // 19: pop2
      // 1a: ldc2_w 6334334468009531133
      // 1d: lload 1
      // 1e: invokedynamic Ü (JJ)I bsm=a/C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23: istore 5
      // 25: getstatic a/C.I La/Gg;
      // 28: iload 5
      // 2a: ifne f3
      // 2d: ifnull 7c
      // 30: goto 3d
      // 33: ldc2_w 6334581160396810574
      // 36: lload 1
      // 37: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c: athrow
      // 3d: getstatic a/C.I La/Gg;
      // 40: iload 5
      // 42: ifne f3
      // 45: goto 52
      // 48: ldc2_w 6334581160396810574
      // 4b: lload 1
      // 4c: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51: athrow
      // 52: invokevirtual a/Gg.eS ()Lcom/mojang/blaze3d/buffers/GpuBuffer;
      // 55: invokevirtual com/mojang/blaze3d/buffers/GpuBuffer.isClosed ()Z
      // 58: lload 1
      // 59: lconst_1
      // 5a: lcmp
      // 5b: ifle 7f
      // 5e: ifne 7c
      // 61: goto 6e
      // 64: ldc2_w 6334581160396810574
      // 67: lload 1
      // 68: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6d: athrow
      // 6e: getstatic a/C.I La/Gg;
      // 71: areturn
      // 72: ldc2_w 6334581160396810574
      // 75: lload 1
      // 76: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7b: athrow
      // 7c: sipush 16485
      // 7f: ldc2_w 455960231539921355
      // 82: lload 1
      // 83: lxor
      // 84: invokedynamic p (IJ)Ljava/lang/String; bsm=a/C.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 89: sipush 28569
      // 8c: ldc2_w 5071570227352241297
      // 8f: lload 1
      // 90: lxor
      // 91: invokedynamic a (IJ)I bsm=a/C.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 96: newarray 6
      // 98: dup
      // 99: bipush 0
      // 9a: fconst_0
      // 9b: fastore
      // 9c: dup
      // 9d: bipush 1
      // 9e: fconst_0
      // 9f: fastore
      // a0: dup
      // a1: bipush 2
      // a2: fconst_0
      // a3: fastore
      // a4: dup
      // a5: bipush 3
      // a6: fconst_1
      // a7: fastore
      // a8: dup
      // a9: bipush 4
      // aa: fconst_1
      // ab: fastore
      // ac: dup
      // ad: bipush 5
      // ae: fconst_1
      // af: fastore
      // b0: dup
      // b1: sipush 29075
      // b4: ldc2_w 5832008114132327066
      // b7: lload 1
      // b8: lxor
      // b9: invokedynamic a (IJ)I bsm=a/C.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // be: fconst_1
      // bf: fastore
      // c0: dup
      // c1: sipush 2055
      // c4: ldc2_w 4533958471921230594
      // c7: lload 1
      // c8: lxor
      // c9: invokedynamic a (IJ)I bsm=a/C.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ce: fconst_0
      // cf: fastore
      // d0: lload 3
      // d1: dup2_x1
      // d2: pop2
      // d3: bipush 3
      // d4: anewarray 4
      // d7: dup_x1
      // d8: swap
      // d9: bipush 2
      // da: swap
      // db: aastore
      // dc: dup_x2
      // dd: dup_x2
      // de: pop
      // df: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // e2: bipush 1
      // e3: swap
      // e4: aastore
      // e5: dup_x1
      // e6: swap
      // e7: bipush 0
      // e8: swap
      // e9: aastore
      // ea: invokestatic a/C.u ([Ljava/lang/Object;)La/Gg;
      // ed: putstatic a/C.I La/Gg;
      // f0: getstatic a/C.I La/Gg;
      // f3: areturn
      // try (22 -> 26): 27 java/lang/IllegalArgumentException
      // try (25 -> 34): 35 java/lang/IllegalArgumentException
      // try (31 -> 46): 47 java/lang/IllegalArgumentException
      // try (39 -> 53): 53 java/lang/IllegalArgumentException
   }

   private static Gg g(Object[] param0) {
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
      // 0c: getstatic a/C.a J
      // 0f: lload 1
      // 10: lxor
      // 11: lstore 1
      // 12: lload 1
      // 13: dup2
      // 14: ldc2_w 82992065174071
      // 17: lxor
      // 18: lstore 3
      // 19: pop2
      // 1a: ldc2_w 5392653038030987013
      // 1d: lload 1
      // 1e: invokedynamic Ü (JJ)I bsm=a/C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23: istore 5
      // 25: getstatic a/C.N La/Gg;
      // 28: iload 5
      // 2a: ifeq fb
      // 2d: ifnull 7c
      // 30: goto 3d
      // 33: ldc2_w 5392761604655838320
      // 36: lload 1
      // 37: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c: athrow
      // 3d: getstatic a/C.N La/Gg;
      // 40: iload 5
      // 42: ifeq fb
      // 45: goto 52
      // 48: ldc2_w 5392761604655838320
      // 4b: lload 1
      // 4c: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51: athrow
      // 52: invokevirtual a/Gg.eS ()Lcom/mojang/blaze3d/buffers/GpuBuffer;
      // 55: invokevirtual com/mojang/blaze3d/buffers/GpuBuffer.isClosed ()Z
      // 58: lload 1
      // 59: lconst_1
      // 5a: lcmp
      // 5b: ifle 7f
      // 5e: ifne 7c
      // 61: goto 6e
      // 64: ldc2_w 5392761604655838320
      // 67: lload 1
      // 68: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6d: athrow
      // 6e: getstatic a/C.N La/Gg;
      // 71: areturn
      // 72: ldc2_w 5392761604655838320
      // 75: lload 1
      // 76: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7b: athrow
      // 7c: sipush 27833
      // 7f: ldc2_w 3504728480432906286
      // 82: lload 1
      // 83: lxor
      // 84: invokedynamic p (IJ)Ljava/lang/String; bsm=a/C.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 89: sipush 28569
      // 8c: ldc2_w 5071565947965413807
      // 8f: lload 1
      // 90: lxor
      // 91: invokedynamic a (IJ)I bsm=a/C.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 96: newarray 6
      // 98: dup
      // 99: bipush 0
      // 9a: ldc_w -1.0
      // 9d: fastore
      // 9e: dup
      // 9f: bipush 1
      // a0: ldc_w -1.0
      // a3: fastore
      // a4: dup
      // a5: bipush 2
      // a6: fconst_1
      // a7: fastore
      // a8: dup
      // a9: bipush 3
      // aa: ldc_w -1.0
      // ad: fastore
      // ae: dup
      // af: bipush 4
      // b0: fconst_1
      // b1: fastore
      // b2: dup
      // b3: bipush 5
      // b4: fconst_1
      // b5: fastore
      // b6: dup
      // b7: sipush 29075
      // ba: ldc2_w 5832003602834032548
      // bd: lload 1
      // be: lxor
      // bf: invokedynamic a (IJ)I bsm=a/C.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c4: ldc_w -1.0
      // c7: fastore
      // c8: dup
      // c9: sipush 2055
      // cc: ldc2_w 4533962842575601212
      // cf: lload 1
      // d0: lxor
      // d1: invokedynamic a (IJ)I bsm=a/C.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d6: fconst_1
      // d7: fastore
      // d8: lload 3
      // d9: dup2_x1
      // da: pop2
      // db: bipush 3
      // dc: anewarray 4
      // df: dup_x1
      // e0: swap
      // e1: bipush 2
      // e2: swap
      // e3: aastore
      // e4: dup_x2
      // e5: dup_x2
      // e6: pop
      // e7: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // ea: bipush 1
      // eb: swap
      // ec: aastore
      // ed: dup_x1
      // ee: swap
      // ef: bipush 0
      // f0: swap
      // f1: aastore
      // f2: invokestatic a/C.u ([Ljava/lang/Object;)La/Gg;
      // f5: putstatic a/C.N La/Gg;
      // f8: getstatic a/C.N La/Gg;
      // fb: areturn
      // try (22 -> 26): 27 java/lang/IllegalArgumentException
      // try (25 -> 34): 35 java/lang/IllegalArgumentException
      // try (31 -> 46): 47 java/lang/IllegalArgumentException
      // try (39 -> 53): 53 java/lang/IllegalArgumentException
   }

   private static Gg d(Object[] param0) {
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
      // 004: checkcast java/lang/Float
      // 007: invokevirtual java/lang/Float.floatValue ()F
      // 00a: fstore 1
      // 00b: dup
      // 00c: bipush 3
      // 00d: aaload
      // 00e: checkcast java/lang/Boolean
      // 011: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 014: istore 3
      // 015: dup
      // 016: bipush 2
      // 017: aaload
      // 018: checkcast java/lang/Long
      // 01b: invokevirtual java/lang/Long.longValue ()J
      // 01e: lstore 4
      // 020: dup
      // 021: bipush 1
      // 022: aaload
      // 023: checkcast java/lang/Float
      // 026: invokevirtual java/lang/Float.floatValue ()F
      // 029: fstore 2
      // 02a: pop
      // 02b: getstatic a/C.a J
      // 02e: lload 4
      // 030: lxor
      // 031: lstore 4
      // 033: lload 4
      // 035: dup2
      // 036: ldc2_w 54380021811346
      // 039: lxor
      // 03a: lstore 6
      // 03c: dup2
      // 03d: ldc2_w 22994588381173
      // 040: lxor
      // 041: lstore 8
      // 043: pop2
      // 044: ldc2_w -678577917646850176
      // 047: lload 4
      // 049: invokedynamic Ü (JJ)I bsm=a/C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04e: istore 10
      // 050: getstatic a/C.A F
      // 053: fload 1
      // 054: fcmpl
      // 055: dup
      // 056: istore 19
      // 058: iload 10
      // 05a: ifne 0ac
      // 05d: ifne 08d
      // 060: goto 06e
      // 063: ldc2_w -678403788598294477
      // 066: lload 4
      // 068: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06d: athrow
      // 06e: iload 19
      // 070: sipush 11432
      // 073: ldc2_w 4218016494876714715
      // 076: lload 4
      // 078: lxor
      // 079: invokedynamic a (IJ)I bsm=a/C.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07e: ixor
      // 07f: istore 20
      // 081: iload 10
      // 083: lload 4
      // 085: lconst_0
      // 086: lcmp
      // 087: ifle 321
      // 08a: ifeq 30d
      // 08d: iload 19
      // 08f: sipush 27673
      // 092: ldc2_w 2536193135416977001
      // 095: lload 4
      // 097: lxor
      // 098: invokedynamic a (IJ)I bsm=a/C.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09d: ixor
      // 09e: goto 0ac
      // 0a1: ldc2_w -678403788598294477
      // 0a4: lload 4
      // 0a6: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ab: athrow
      // 0ac: istore 20
      // 0ae: iload 10
      // 0b0: lload 4
      // 0b2: lconst_1
      // 0b3: lcmp
      // 0b4: iflt 321
      // 0b7: ifeq 30d
      // 0ba: getstatic a/C.U F
      // 0bd: fload 2
      // 0be: fcmpl
      // 0bf: iload 10
      // 0c1: ifne 126
      // 0c4: lconst_1
      // 0c5: lload 4
      // 0c7: lcmp
      // 0c8: ifge 12a
      // 0cb: goto 0d9
      // 0ce: ldc2_w -678403788598294477
      // 0d1: lload 4
      // 0d3: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d8: athrow
      // 0d9: dup
      // 0da: lconst_0
      // 0db: lload 4
      // 0dd: lcmp
      // 0de: ifge 117
      // 0e1: istore 19
      // 0e3: ifeq 107
      // 0e6: iload 19
      // 0e8: sipush 25825
      // 0eb: ldc2_w 4886572243099070103
      // 0ee: lload 4
      // 0f0: lxor
      // 0f1: invokedynamic a (IJ)I bsm=a/C.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f6: ixor
      // 0f7: ldc2_w -7482758862050683854
      // 0fa: lload 4
      // 0fc: lcmp
      // 0fd: ifgt 321
      // 100: istore 20
      // 102: iload 10
      // 104: ifeq 30d
      // 107: iload 19
      // 109: sipush 27336
      // 10c: ldc2_w 2033476531288580281
      // 10f: lload 4
      // 111: lxor
      // 112: invokedynamic a (IJ)I bsm=a/C.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 117: ixor
      // 118: goto 126
      // 11b: ldc2_w -678403788598294477
      // 11e: lload 4
      // 120: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 125: athrow
      // 126: istore 20
      // 128: iload 10
      // 12a: lload 4
      // 12c: lconst_1
      // 12d: lcmp
      // 12e: ifle 321
      // 131: ifeq 30d
      // 134: lload 8
      // 136: bipush 1
      // 137: anewarray 4
      // 13a: dup_x2
      // 13b: dup_x2
      // 13c: pop
      // 13d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 140: bipush 0
      // 141: swap
      // 142: aastore
      // 143: invokestatic a/C.x ([Ljava/lang/Object;)V
      // 146: fload 1
      // 147: putstatic a/C.A F
      // 14a: fload 2
      // 14b: putstatic a/C.U F
      // 14e: iload 3
      // 14f: iload 10
      // 151: ifne 1a6
      // 154: dup
      // 155: lload 4
      // 157: lconst_0
      // 158: lcmp
      // 159: ifle 320
      // 15c: lload 4
      // 15e: lconst_0
      // 15f: lcmp
      // 160: iflt 197
      // 163: istore 19
      // 165: ifeq 187
      // 168: iload 19
      // 16a: sipush 25924
      // 16d: ldc2_w 2060503753103486771
      // 170: lconst_1
      // 171: lload 4
      // 173: lcmp
      // 174: ifgt 31b
      // 177: lload 4
      // 179: lxor
      // 17a: invokedynamic a (IJ)I bsm=a/C.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17f: ixor
      // 180: istore 20
      // 182: iload 10
      // 184: ifeq 30d
      // 187: iload 19
      // 189: sipush 9953
      // 18c: ldc2_w 1626356023910427795
      // 18f: lload 4
      // 191: lxor
      // 192: invokedynamic a (IJ)I bsm=a/C.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 197: ixor
      // 198: goto 1a6
      // 19b: ldc2_w -678403788598294477
      // 19e: lload 4
      // 1a0: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a5: athrow
      // 1a6: istore 20
      // 1a8: iload 10
      // 1aa: lload 4
      // 1ac: lconst_0
      // 1ad: lcmp
      // 1ae: iflt 321
      // 1b1: ifeq 30d
      // 1b4: bipush 1
      // 1b5: goto 1c4
      // 1b8: ldc2_w -678403788598294477
      // 1bb: lload 4
      // 1bd: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c2: athrow
      // 1c3: bipush 0
      // 1c4: istore 11
      // 1c6: getstatic a/C.e [La/Gg;
      // 1c9: iload 11
      // 1cb: aaload
      // 1cc: astore 12
      // 1ce: aload 12
      // 1d0: ldc2_w 6404116544016235317
      // 1d3: lload 4
      // 1d5: lcmp
      // 1d6: iflt 1f1
      // 1d9: iload 10
      // 1db: ifne 1f1
      // 1de: ifnull 224
      // 1e1: goto 1ef
      // 1e4: ldc2_w -678403788598294477
      // 1e7: lload 4
      // 1e9: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ee: athrow
      // 1ef: aload 12
      // 1f1: invokevirtual a/Gg.eS ()Lcom/mojang/blaze3d/buffers/GpuBuffer;
      // 1f4: invokevirtual com/mojang/blaze3d/buffers/GpuBuffer.isClosed ()Z
      // 1f7: ldc2_w 6178475915702503285
      // 1fa: lload 4
      // 1fc: lcmp
      // 1fd: ifle 225
      // 200: iload 10
      // 202: ifne 225
      // 205: ifne 224
      // 208: goto 216
      // 20b: ldc2_w -678403788598294477
      // 20e: lload 4
      // 210: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 215: athrow
      // 216: aload 12
      // 218: areturn
      // 219: ldc2_w -678403788598294477
      // 21c: lload 4
      // 21e: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 223: athrow
      // 224: iload 3
      // 225: ifeq 237
      // 228: fload 2
      // 229: goto 238
      // 22c: ldc2_w -678403788598294477
      // 22f: lload 4
      // 231: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 236: athrow
      // 237: fconst_0
      // 238: fstore 13
      // 23a: iload 3
      // 23b: ifeq 24d
      // 23e: fconst_0
      // 23f: goto 24e
      // 242: ldc2_w -678403788598294477
      // 245: lload 4
      // 247: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24c: athrow
      // 24d: fload 2
      // 24e: fstore 14
      // 250: getstatic com/mojang/blaze3d/vertex/DefaultVertexFormat.POSITION_TEX Lcom/mojang/blaze3d/vertex/VertexFormat;
      // 253: invokevirtual com/mojang/blaze3d/vertex/VertexFormat.getVertexSize ()I
      // 256: istore 15
      // 258: iload 15
      // 25a: bipush 4
      // 25b: imul
      // 25c: invokestatic java/nio/ByteBuffer.allocateDirect (I)Ljava/nio/ByteBuffer;
      // 25f: invokestatic java/nio/ByteOrder.nativeOrder ()Ljava/nio/ByteOrder;
      // 262: invokevirtual java/nio/ByteBuffer.order (Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;
      // 265: astore 16
      // 267: aload 16
      // 269: fconst_0
      // 26a: invokevirtual java/nio/ByteBuffer.putFloat (F)Ljava/nio/ByteBuffer;
      // 26d: fload 13
      // 26f: invokevirtual java/nio/ByteBuffer.putFloat (F)Ljava/nio/ByteBuffer;
      // 272: fconst_0
      // 273: invokevirtual java/nio/ByteBuffer.putFloat (F)Ljava/nio/ByteBuffer;
      // 276: fconst_0
      // 277: invokevirtual java/nio/ByteBuffer.putFloat (F)Ljava/nio/ByteBuffer;
      // 27a: fconst_1
      // 27b: invokevirtual java/nio/ByteBuffer.putFloat (F)Ljava/nio/ByteBuffer;
      // 27e: pop
      // 27f: aload 16
      // 281: fconst_0
      // 282: invokevirtual java/nio/ByteBuffer.putFloat (F)Ljava/nio/ByteBuffer;
      // 285: fload 14
      // 287: invokevirtual java/nio/ByteBuffer.putFloat (F)Ljava/nio/ByteBuffer;
      // 28a: fconst_0
      // 28b: invokevirtual java/nio/ByteBuffer.putFloat (F)Ljava/nio/ByteBuffer;
      // 28e: fconst_0
      // 28f: invokevirtual java/nio/ByteBuffer.putFloat (F)Ljava/nio/ByteBuffer;
      // 292: fconst_0
      // 293: invokevirtual java/nio/ByteBuffer.putFloat (F)Ljava/nio/ByteBuffer;
      // 296: pop
      // 297: aload 16
      // 299: fload 1
      // 29a: invokevirtual java/nio/ByteBuffer.putFloat (F)Ljava/nio/ByteBuffer;
      // 29d: fload 14
      // 29f: invokevirtual java/nio/ByteBuffer.putFloat (F)Ljava/nio/ByteBuffer;
      // 2a2: fconst_0
      // 2a3: invokevirtual java/nio/ByteBuffer.putFloat (F)Ljava/nio/ByteBuffer;
      // 2a6: fconst_1
      // 2a7: invokevirtual java/nio/ByteBuffer.putFloat (F)Ljava/nio/ByteBuffer;
      // 2aa: fconst_0
      // 2ab: invokevirtual java/nio/ByteBuffer.putFloat (F)Ljava/nio/ByteBuffer;
      // 2ae: pop
      // 2af: aload 16
      // 2b1: fload 1
      // 2b2: invokevirtual java/nio/ByteBuffer.putFloat (F)Ljava/nio/ByteBuffer;
      // 2b5: fload 13
      // 2b7: invokevirtual java/nio/ByteBuffer.putFloat (F)Ljava/nio/ByteBuffer;
      // 2ba: fconst_0
      // 2bb: invokevirtual java/nio/ByteBuffer.putFloat (F)Ljava/nio/ByteBuffer;
      // 2be: fconst_1
      // 2bf: invokevirtual java/nio/ByteBuffer.putFloat (F)Ljava/nio/ByteBuffer;
      // 2c2: fconst_1
      // 2c3: invokevirtual java/nio/ByteBuffer.putFloat (F)Ljava/nio/ByteBuffer;
      // 2c6: pop
      // 2c7: aload 16
      // 2c9: invokevirtual java/nio/ByteBuffer.flip ()Ljava/nio/ByteBuffer;
      // 2cc: pop
      // 2cd: aload 16
      // 2cf: invokevirtual java/nio/ByteBuffer.remaining ()I
      // 2d2: istore 17
      // 2d4: invokestatic com/mojang/blaze3d/systems/RenderSystem.getDevice ()Lcom/mojang/blaze3d/systems/GpuDevice;
      // 2d7: lload 6
      // 2d9: invokedynamic get (J)Ljava/util/function/Supplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, a/C.lambda$texturedQuad$0 (J)Ljava/lang/String;, ()Ljava/lang/String; ]
      // 2de: sipush 20970
      // 2e1: ldc2_w 7285564296945703827
      // 2e4: lload 4
      // 2e6: lxor
      // 2e7: invokedynamic a (IJ)I bsm=a/C.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ec: aload 16
      // 2ee: invokevirtual com/mojang/blaze3d/systems/GpuDevice.createBuffer (Ljava/util/function/Supplier;ILjava/nio/ByteBuffer;)Lcom/mojang/blaze3d/buffers/GpuBuffer;
      // 2f1: astore 18
      // 2f3: getstatic a/C.e [La/Gg;
      // 2f6: iload 11
      // 2f8: new a/Gg
      // 2fb: dup
      // 2fc: aload 18
      // 2fe: lconst_0
      // 2ff: iload 17
      // 301: bipush 0
      // 302: invokespecial a/Gg.<init> (Lcom/mojang/blaze3d/buffers/GpuBuffer;JII)V
      // 305: aastore
      // 306: getstatic a/C.e [La/Gg;
      // 309: iload 11
      // 30b: aaload
      // 30c: areturn
      // 30d: iload 20
      // 30f: iload 19
      // 311: ixor
      // 312: sipush 25825
      // 315: ldc2_w 4886572243099070103
      // 318: lload 4
      // 31a: lxor
      // 31b: invokedynamic a (IJ)I bsm=a/C.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 320: ixor
      // 321: tableswitch 39 0 5 -493 -365 -615 -467 -350 -493
      // 348: aconst_null
      // 349: athrow
      // try (49 -> 52): 53 java/lang/IllegalArgumentException
      // try (65 -> 78): 79 java/lang/IllegalArgumentException
      // try (84 -> 95): 100 java/lang/IllegalArgumentException
      // try (123 -> 132): 133 java/lang/IllegalArgumentException
      // try (185 -> 194): 195 java/lang/IllegalArgumentException
      // try (200 -> 208): 208 java/lang/IllegalArgumentException
      // try (218 -> 226): 227 java/lang/IllegalArgumentException
      // try (232 -> 241): 242 java/lang/IllegalArgumentException
      // try (240 -> 248): 248 java/lang/IllegalArgumentException
      // try (253 -> 256): 256 java/lang/IllegalArgumentException
      // try (262 -> 266): 266 java/lang/IllegalArgumentException
   }

   private static void x(Object[] param0) {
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
      // 0c: getstatic a/C.a J
      // 0f: lload 1
      // 10: lxor
      // 11: lstore 1
      // 12: ldc2_w -4745153340588332042
      // 15: lload 1
      // 16: invokedynamic Ü (JJ)I bsm=a/C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: bipush 0
      // 1c: istore 4
      // 1e: istore 3
      // 1f: iload 4
      // 21: getstatic a/C.e [La/Gg;
      // 24: arraylength
      // 25: if_icmpge a2
      // 28: getstatic a/C.e [La/Gg;
      // 2b: iload 3
      // 2c: lload 1
      // 2d: lconst_1
      // 2e: lcmp
      // 2f: ifle 37
      // 32: ifeq 97
      // 35: iload 4
      // 37: aaload
      // 38: ifnull 94
      // 3b: goto 48
      // 3e: ldc2_w -4745200351674793853
      // 41: lload 1
      // 42: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47: athrow
      // 48: getstatic a/C.e [La/Gg;
      // 4b: iload 3
      // 4c: lload 1
      // 4d: lconst_1
      // 4e: lcmp
      // 4f: iflt 99
      // 52: ifeq 97
      // 55: goto 62
      // 58: ldc2_w -4745200351674793853
      // 5b: lload 1
      // 5c: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 61: athrow
      // 62: iload 4
      // 64: aaload
      // 65: invokevirtual a/Gg.eS ()Lcom/mojang/blaze3d/buffers/GpuBuffer;
      // 68: invokevirtual com/mojang/blaze3d/buffers/GpuBuffer.isClosed ()Z
      // 6b: ifne 94
      // 6e: goto 7b
      // 71: ldc2_w -4745200351674793853
      // 74: lload 1
      // 75: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7a: athrow
      // 7b: getstatic a/C.e [La/Gg;
      // 7e: iload 4
      // 80: aaload
      // 81: invokevirtual a/Gg.eS ()Lcom/mojang/blaze3d/buffers/GpuBuffer;
      // 84: invokevirtual com/mojang/blaze3d/buffers/GpuBuffer.close ()V
      // 87: goto 94
      // 8a: ldc2_w -4745200351674793853
      // 8d: lload 1
      // 8e: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 93: athrow
      // 94: getstatic a/C.e [La/Gg;
      // 97: iload 4
      // 99: aconst_null
      // 9a: aastore
      // 9b: iload 3
      // 9c: iinc 4 1
      // 9f: ifne 1f
      // a2: lconst_1
      // a3: lload 1
      // a4: lcmp
      // a5: ifge 28
      // a8: return
      // try (22 -> 32): 33 java/lang/IllegalArgumentException
      // try (29 -> 44): 45 java/lang/IllegalArgumentException
      // try (37 -> 54): 55 java/lang/IllegalArgumentException
      // try (49 -> 64): 65 java/lang/IllegalArgumentException
   }

   private static Gg u(Object... var0) {
      float[] var1 = (float[])var0[2];
      long var2 = (Long)var0[1];
      String var4 = (String)var0[0];
      var2 = a ^ var2;
      int var10000 = c<"Ü">(-602170641350843785L, var2);
      int var6 = DefaultVertexFormat.POSITION.getVertexSize();
      ByteBuffer var7 = ByteBuffer.allocateDirect(var6 * 4).order(ByteOrder.nativeOrder());
      int var5 = var10000;
      int var8 = 0;

      label26:
      while (true) {
         if (var8 < 4) {
            do {
               try {
                  var13 = var7.putFloat(var1[var8 * 2]).putFloat(var1[var8 * 2 + 1]).putFloat(0.0F);
                  if (var5 == 0) {
                     break label26;
                  }

                  var8++;
                  if (var5 != 0) {
                     continue label26;
                  }
               } catch (IllegalArgumentException var10) {
                  throw c<"Ü">(var10, -602121449427580670L, var2);
               }
            } while (var2 < 1L);
         }

         var7.flip();
         var13 = var7;
         break;
      }

      var8 = var13.remaining();
      GpuBuffer var9 = RenderSystem.getDevice().createBuffer(() -> var4, b<"a">(20970, 7285558396183354018L ^ var2), var7);
      return new Gg(var9, 0L, var8, 0);
   }

   private static void G(Object[] param0) {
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
      // 0e: checkcast java/lang/Runnable
      // 11: astore 3
      // 12: pop
      // 13: getstatic a/C.a J
      // 16: lload 1
      // 17: lxor
      // 18: lstore 1
      // 19: lload 1
      // 1a: dup2
      // 1b: ldc2_w 132009884394687
      // 1e: lxor
      // 1f: lstore 4
      // 21: pop2
      // 22: ldc2_w -1203901825022608743
      // 25: lload 1
      // 26: invokedynamic Ü (JJ)I bsm=a/C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b: istore 6
      // 2d: iload 6
      // 2f: getstatic a/C.C Ljava/lang/ThreadLocal;
      // 32: invokevirtual java/lang/ThreadLocal.get ()Ljava/lang/Object;
      // 35: checkcast a/CJx
      // 38: astore 7
      // 3a: ifeq 8f
      // 3d: aload 7
      // 3f: lconst_1
      // 40: lload 1
      // 41: lcmp
      // 42: ifgt 68
      // 45: ifnonnull 66
      // 48: goto 55
      // 4b: ldc2_w -1203977406294928916
      // 4e: lload 1
      // 4f: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54: athrow
      // 55: aload 3
      // 56: invokeinterface java/lang/Runnable.run ()V 1
      // 5b: return
      // 5c: ldc2_w -1203977406294928916
      // 5f: lload 1
      // 60: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 65: athrow
      // 66: aload 7
      // 68: lload 4
      // 6a: bipush 1
      // 6b: anewarray 4
      // 6e: dup_x2
      // 6f: dup_x2
      // 70: pop
      // 71: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 74: bipush 0
      // 75: swap
      // 76: aastore
      // 77: invokevirtual a/CJx.a ([Ljava/lang/Object;)V
      // 7a: getstatic a/C.C Ljava/lang/ThreadLocal;
      // 7d: aconst_null
      // 7e: invokevirtual java/lang/ThreadLocal.set (Ljava/lang/Object;)V
      // 81: aload 3
      // 82: invokeinterface java/lang/Runnable.run ()V 1
      // 87: getstatic a/C.C Ljava/lang/ThreadLocal;
      // 8a: aload 7
      // 8c: invokevirtual java/lang/ThreadLocal.set (Ljava/lang/Object;)V
      // 8f: goto 9f
      // 92: astore 8
      // 94: getstatic a/C.C Ljava/lang/ThreadLocal;
      // 97: aload 7
      // 99: invokevirtual java/lang/ThreadLocal.set (Ljava/lang/Object;)V
      // 9c: aload 8
      // 9e: athrow
      // 9f: return
      // try (33 -> 47): 47 java/lang/IllegalArgumentException
      // try (32 -> 39): 40 java/lang/IllegalArgumentException
      // try (66 -> 68): 72 null
   }

   private static CJx n(Object[] param0) {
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
      // 0c: getstatic a/C.a J
      // 0f: lload 1
      // 10: lxor
      // 11: lstore 1
      // 12: ldc2_w 5223107021223397737
      // 15: lload 1
      // 16: invokedynamic Ü (JJ)I bsm=a/C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: getstatic a/C.C Ljava/lang/ThreadLocal;
      // 1e: invokevirtual java/lang/ThreadLocal.get ()Ljava/lang/Object;
      // 21: checkcast a/CJx
      // 24: astore 4
      // 26: istore 3
      // 27: aload 4
      // 29: iload 3
      // 2a: ifne 52
      // 2d: ifnull 4c
      // 30: goto 3d
      // 33: ldc2_w 5223282257698191066
      // 36: lload 1
      // 37: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c: athrow
      // 3d: aload 4
      // 3f: goto 55
      // 42: ldc2_w 5223282257698191066
      // 45: lload 1
      // 46: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b: athrow
      // 4c: getstatic a/C.l Ljava/lang/ThreadLocal;
      // 4f: invokevirtual java/lang/ThreadLocal.get ()Ljava/lang/Object;
      // 52: checkcast a/CJx
      // 55: areturn
      // try (20 -> 24): 25 java/lang/IllegalArgumentException
      // try (23 -> 31): 31 java/lang/IllegalArgumentException
   }

   private static void K(Object[] param0) {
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
      // 04: checkcast java/lang/Integer
      // 07: invokevirtual java/lang/Integer.intValue ()I
      // 0a: istore 2
      // 0b: dup
      // 0c: bipush 3
      // 0d: aaload
      // 0e: checkcast java/lang/Integer
      // 11: invokevirtual java/lang/Integer.intValue ()I
      // 14: istore 1
      // 15: dup
      // 16: bipush 2
      // 17: aaload
      // 18: checkcast a/CJx
      // 1b: astore 4
      // 1d: dup
      // 1e: bipush 1
      // 1f: aaload
      // 20: checkcast java/lang/Integer
      // 23: invokevirtual java/lang/Integer.intValue ()I
      // 26: istore 3
      // 27: pop
      // 28: iload 2
      // 29: i2l
      // 2a: bipush 32
      // 2c: lshl
      // 2d: iload 3
      // 2e: i2l
      // 2f: bipush 48
      // 31: lshl
      // 32: bipush 32
      // 34: lushr
      // 35: lor
      // 36: iload 1
      // 37: i2l
      // 38: bipush 48
      // 3a: lshl
      // 3b: bipush 48
      // 3d: lushr
      // 3e: lor
      // 3f: getstatic a/C.a J
      // 42: lxor
      // 43: lstore 5
      // 45: lload 5
      // 47: dup2
      // 48: ldc2_w 118707766167166
      // 4b: lxor
      // 4c: lstore 7
      // 4e: pop2
      // 4f: ldc2_w -3635697138376897378
      // 52: lload 5
      // 54: invokedynamic Ü (JJ)I bsm=a/C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 59: getstatic a/C.q J
      // 5c: lconst_1
      // 5d: ladd
      // 5e: putstatic a/C.q J
      // 61: invokestatic a/oR.R ()V
      // 64: istore 9
      // 66: aload 4
      // 68: iload 9
      // 6a: ifne 9d
      // 6d: bipush 0
      // 6e: anewarray 4
      // 71: invokevirtual a/CJx.k ([Ljava/lang/Object;)V
      // 74: getstatic a/C.C Ljava/lang/ThreadLocal;
      // 77: invokevirtual java/lang/ThreadLocal.get ()Ljava/lang/Object;
      // 7a: aload 4
      // 7c: if_acmpeq af
      // 7f: goto 8d
      // 82: ldc2_w -3635654955151789267
      // 85: lload 5
      // 87: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8c: athrow
      // 8d: aload 4
      // 8f: goto 9d
      // 92: ldc2_w -3635654955151789267
      // 95: lload 5
      // 97: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9c: athrow
      // 9d: lload 7
      // 9f: bipush 1
      // a0: anewarray 4
      // a3: dup_x2
      // a4: dup_x2
      // a5: pop
      // a6: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // a9: bipush 0
      // aa: swap
      // ab: aastore
      // ac: invokevirtual a/CJx.a ([Ljava/lang/Object;)V
      // af: return
      // try (61 -> 71): 72 java/lang/IllegalArgumentException
      // try (64 -> 77): 78 java/lang/IllegalArgumentException
   }

   static {
      long var20 = a ^ 122611851675586L;
      long var22 = var20 ^ 121485542179554L;
      a();
      Cipher var11;
      Cipher var10000 = var11 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)(var20 << var12 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var18 = new String[14];
      int var16 = 0;
      String var15 = "ý\u0094ð\u001aË. ¨©¼æñÂf`;(É;ÆO\u0096»DÒìàkÉppk\u0011®\u0096$\u0092Ùº\u0090wÐÈEì:§ [¨]ìvö\u0096Ä.0y\u008eA\\pbP\u00831ý\u0096\u00ad7\u0005½Ñ3\u0006P~\u0000¤ÈË×Í-nØ×r\u0017Û\u0091\u0091f(\u0014\u0089ü\t6¦i¢ñ\u0000Ó GÛáCZ\u0019ù¨(^ÇÑ\u000f\u0095\u001a\u0003ÁNà9(±)\u0089;\u0089F\u000fö\u0091\u0006é(¤ñ\u009f\u0013ê\u0095\u009a\u0095\u0004ÿóðp³c\u001eÆ¥\bH\u008d\u0013ä\u0081\u009aû5L${u±5\u008c~\u0014\u0007úg¾8ØÎo\u0004ÊCæ°ÁQT\u001c\u0012Æ\u001aL\u0095Üt~\u0098\u0010IS¾éëó\u000bIø·G\fê\u0086ØÙÆRZVÉ\u008dÿ¨a¼(:S¯'ôút8õ\u00adëß\u0011\u0099{\u00987ÇÁ\u0081\t\u000bÕöÝ\u009a\u001eu5´Ê\u0084\u001b§.\u0001\u0095`Ü\u0010q\u008dþP cPá\u0002 ¹ô³*Ø® -øu>\u009b?¦ s\u008fû\u0080Ñ\u008aóçÓ\u0094æ`×n&£{\u0096é\u009c<\u009f}X\u008b{¿\u0012\u009dPe\u007f(ßTõ@¡í\u0002ÍÖ4°ÁKfw\u0001þ\u0091)\u0016¥Þ¬m²\u0090\u009fÍ¥\u0017n\u001b²¿\u0089\t$îð0\u0010Ê\u0013vøá\u0081\u0001\u00107,\u0001\u008d\u007fRÈ8(|\u0019`4£\u0014?¢Õ\u0080ýj\u000bcÚ²hÐu²þEºÙð¼þ\u000e\u0099\"ý6ß²´ãã\u0097ß+0\u009c½\u0096A[Áo\u0010-s\u0015»\u0088}zl?ø´\u0004;\u00adC¾:\u0082L\u0086\u009a0É\u0095ÇÎ,\u0001\u0016QÇäa:}î\u009ayê\u007f";
      int var17 = "ý\u0094ð\u001aË. ¨©¼æñÂf`;(É;ÆO\u0096»DÒìàkÉppk\u0011®\u0096$\u0092Ùº\u0090wÐÈEì:§ [¨]ìvö\u0096Ä.0y\u008eA\\pbP\u00831ý\u0096\u00ad7\u0005½Ñ3\u0006P~\u0000¤ÈË×Í-nØ×r\u0017Û\u0091\u0091f(\u0014\u0089ü\t6¦i¢ñ\u0000Ó GÛáCZ\u0019ù¨(^ÇÑ\u000f\u0095\u001a\u0003ÁNà9(±)\u0089;\u0089F\u000fö\u0091\u0006é(¤ñ\u009f\u0013ê\u0095\u009a\u0095\u0004ÿóðp³c\u001eÆ¥\bH\u008d\u0013ä\u0081\u009aû5L${u±5\u008c~\u0014\u0007úg¾8ØÎo\u0004ÊCæ°ÁQT\u001c\u0012Æ\u001aL\u0095Üt~\u0098\u0010IS¾éëó\u000bIø·G\fê\u0086ØÙÆRZVÉ\u008dÿ¨a¼(:S¯'ôút8õ\u00adëß\u0011\u0099{\u00987ÇÁ\u0081\t\u000bÕöÝ\u009a\u001eu5´Ê\u0084\u001b§.\u0001\u0095`Ü\u0010q\u008dþP cPá\u0002 ¹ô³*Ø® -øu>\u009b?¦ s\u008fû\u0080Ñ\u008aóçÓ\u0094æ`×n&£{\u0096é\u009c<\u009f}X\u008b{¿\u0012\u009dPe\u007f(ßTõ@¡í\u0002ÍÖ4°ÁKfw\u0001þ\u0091)\u0016¥Þ¬m²\u0090\u009fÍ¥\u0017n\u001b²¿\u0089\t$îð0\u0010Ê\u0013vøá\u0081\u0001\u00107,\u0001\u008d\u007fRÈ8(|\u0019`4£\u0014?¢Õ\u0080ýj\u000bcÚ²hÐu²þEºÙð¼þ\u000e\u0099\"ý6ß²´ãã\u0097ß+0\u009c½\u0096A[Áo\u0010-s\u0015»\u0088}zl?ø´\u0004;\u00adC¾:\u0082L\u0086\u009a0É\u0095ÇÎ,\u0001\u0016QÇäa:}î\u009ayê\u007f"
         .length();
      char var14 = 16;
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
                     h = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var20 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[10];
                     int var3 = 0;
                     String var4 = "çì«âÈ;t\u0011\u0089\u0017\u00866õy°¶{\u0003\u0007\u0088ê\u0093à-«ß8(\tÛ±k\u0080d\u008b\bð@\nA\u0013\n]Z]Ï.6@eÖä\u008a[d!ë\u0003\u0000\u0004}B¾S";
                     int var5 = "çì«âÈ;t\u0011\u0089\u0017\u00866õy°¶{\u0003\u0007\u0088ê\u0093à-«ß8(\tÛ±k\u0080d\u008b\bð@\nA\u0013\n]Z]Ï.6@eÖä\u008a[d!ë\u0003\u0000\u0004}B¾S"
                        .length();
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
                                    f = var6;
                                    g = new ConcurrentHashMap();
                                    C = new ThreadLocal<>();
                                    k = ThreadLocal.withInitial(var22::new);
                                    l = ThreadLocal.withInitial(var22::new);
                                    M = new ThreadLocal<>();
                                    o = new Rs();
                                    z = new IdentityHashMap<>();
                                    e = new Gg[2];
                                    v = Optional.of(new Vector4f(0.0F));
                                    Y = new Matrix4f().setTranslation(0.0F, 0.0F, -11000.0F);
                                    F = new Matrix4f();
                                    P = new Vector3f();
                                    G = new Matrix4f();
                                    return;
                                 }
                                 break;
                              default:
                                 var30[var10001] = var47;
                                 if (var2 < var5) {
                                    continue label36;
                                 }

                                 var4 = "¢Eä3uJ\u001a½|Ü@\u0082\u0088©yÆ";
                                 var5 = "¢Eä3uJ\u001a½|Ü@\u0082\u0088©yÆ".length();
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

                  var15 = "ë\f\u007f¬\bõ¾Îqù,¬\u000fÏ\u0012\u008cg?\u0081\u009fr\u0019äÌå\u0013\u008b3\u0019y\u0019S\u0015i¾µ æõw E!9dr¶/\ftEV£¡wóÿ4jI\u008d\t\u0003 ¡N\u0083?²uà½|";
                  var17 = "ë\f\u007f¬\bõ¾Îqù,¬\u000fÏ\u0012\u008cg?\u0081\u009fr\u0019äÌå\u0013\u008b3\u0019y\u0019S\u0015i¾µ æõw E!9dr¶/\ftEV£¡wóÿ4jI\u008d\t\u0003 ¡N\u0083?²uà½|"
                     .length();
                  var14 = '(';
                  var26 = -1;
            }

            var27 = var15.substring(++var26, var26 + var14);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 17989;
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
         throw new RuntimeException("a/C", var11);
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
         throw new RuntimeException("a/C" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 15591;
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
         throw new RuntimeException("a/C", var15);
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
         throw new RuntimeException("a/C" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 11;
         case 1 -> 10;
         case 2 -> 7;
         case 3 -> 9;
         case 4 -> 35;
         case 5 -> 45;
         case 6 -> 33;
         case 7 -> 3;
         case 8 -> 43;
         case 9 -> 13;
         case 10 -> 37;
         case 11 -> 60;
         case 12 -> 12;
         case 13 -> 0;
         case 14 -> 46;
         case 15 -> 2;
         case 16 -> 19;
         case 17 -> 25;
         case 18 -> 31;
         case 19 -> 55;
         case 20 -> 40;
         case 21 -> 32;
         case 22 -> 14;
         case 23 -> 36;
         case 24 -> 17;
         case 25 -> 24;
         case 26 -> 20;
         case 27 -> 48;
         case 28 -> 6;
         case 29 -> 52;
         case 30 -> 5;
         case 31 -> 29;
         case 32 -> 42;
         case 33 -> 1;
         case 34 -> 39;
         case 35 -> 18;
         case 36 -> 38;
         case 37 -> 23;
         case 38 -> 47;
         case 39 -> 51;
         case 40 -> 57;
         case 41 -> 62;
         case 42 -> 63;
         case 43 -> 44;
         case 44 -> 16;
         case 45 -> 22;
         case 46 -> 50;
         case 47 -> 53;
         case 48 -> 56;
         case 49 -> 30;
         case 50 -> 58;
         case 51 -> 41;
         case 52 -> 21;
         case 53 -> 15;
         case 54 -> 4;
         case 55 -> 26;
         case 56 -> 49;
         case 57 -> 54;
         case 58 -> 28;
         case 59 -> 27;
         case 60 -> 34;
         case 61 -> 8;
         case 62 -> 61;
         default -> 59;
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
      i[0] = "9]\u000f\u001c";
      i[1] = int.class;
      j[1] = "java/lang/Integer";
      i[2] = "\u001aAz";
      i[3] = "bz;eYbiu**#fzt:e\u0015bm";
      i[4] = "\u007ff ?";
      i[5] = boolean.class;
      j[5] = "java/lang/Boolean";
      i[6] = void.class;
      j[6] = "java/lang/Void";
      i[7] = "s\u001f\nc(\u001ex\u0010\u001b,I\u0010s\u001b\u001fv";
      i[8] = "\u001aS{f\u000ec\fLl\u0018\u001c\u0004\u0006P(j\u0007m\fK.\u0018";
      i[9] = "\"9)d\u001bZ|5!gtN\u0019o)a\u0011N(5r L6%/c<\u0011Y!/q<t";
      i[10] = "B:\tf\u0005MT%\u001e\u0018.*^9Zj\fCT\"\\\u0018";
      i[11] = "\rQ;\u000f*\u0014\u000eQ!\u0011O\u000f7R}\u001b~\fS\u0012=G>f\rS#O%\u0002M\u0013\u007f\u000fO";
      i[12] = "\u0019Zuz|KGV}y\u0013G\"\fu\u007fv_\u0013V.>+'";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = i[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(j[var4], false, C.class.getClassLoader());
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
            var12 = b(525126370529292L, 0L);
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
            var23 = b(525126370529292L, 0L);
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
            var23 = b(525126370529292L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'D' && var8 != 221 && var8 != 163 && var8 != 227) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)i[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'Z') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 220) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)i[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'D') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 221) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 163) {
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
         throw new RuntimeException("a/C" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
