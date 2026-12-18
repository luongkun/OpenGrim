package a;

import com.mojang.blaze3d.GpuFormat;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuSampler;
import com.mojang.blaze3d.textures.GpuTextureView;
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
import java.util.List;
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
import net.minecraft.resources.Identifier;
import org.joml.Matrix3x2fc;
import org.jspecify.annotations.Nullable;
import org.lwjgl.glfw.GLFW;

public class La implements pX {
   public static final La L;
   private static final fe<RenderTarget, CFa> E;
   private static final fe<GpuTextureView, jc> y;
   private static final fe<AbstractTexture, xt> f;
   private final yB l = new yB();
   private final Pq<yS> K = new Pq<>(yS::new);
   private final Pq<Ij> e = new Pq<>(Ij::new);
   private final Dx s = new Dx();
   private final W1 C = new CPQ();
   private @Nullable List<String> F;
   private @Nullable GpuDevice Y;
   private @Nullable CEq Z;
   private static final long a = odd.Qo(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final long[] g;
   private static final ConcurrentMap h;
   private static final Map i;
   private static final Object[] j = new Object[8];
   private static final String[] k = new String[8];

   public static @Nullable rq R(@Nullable RenderTarget param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/La.a J
      // 03: ldc2_w 101991666051699
      // 06: lxor
      // 07: lstore 1
      // 08: lload 1
      // 09: dup2
      // 0a: ldc2_w 71701890912854
      // 0d: lxor
      // 0e: lstore 3
      // 0f: pop2
      // 10: ldc2_w -5983570842347409089
      // 13: lload 1
      // 14: invokedynamic Ï (JJ)I bsm=a/La.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19: istore 5
      // 1b: aload 0
      // 1c: iload 5
      // 1e: ifeq 3e
      // 21: ifnonnull 3d
      // 24: goto 31
      // 27: ldc2_w -5983350287258971532
      // 2a: lload 1
      // 2b: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/La.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30: athrow
      // 31: aconst_null
      // 32: areturn
      // 33: ldc2_w -5983350287258971532
      // 36: lload 1
      // 37: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/La.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c: athrow
      // 3d: aload 0
      // 3e: iload 5
      // 40: ifeq 7b
      // 43: instanceof a/jf
      // 46: ifeq 61
      // 49: goto 56
      // 4c: ldc2_w -5983350287258971532
      // 4f: lload 1
      // 50: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/La.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55: athrow
      // 56: aload 0
      // 57: checkcast a/jf
      // 5a: astore 6
      // 5c: aload 6
      // 5e: goto 7e
      // 61: getstatic a/La.E La/fe;
      // 64: lload 3
      // 65: aload 0
      // 66: bipush 2
      // 67: anewarray 4
      // 6a: dup_x1
      // 6b: swap
      // 6c: bipush 1
      // 6d: swap
      // 6e: aastore
      // 6f: dup_x2
      // 70: dup_x2
      // 71: pop
      // 72: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 75: bipush 0
      // 76: swap
      // 77: aastore
      // 78: invokevirtual a/fe.s ([Ljava/lang/Object;)Ljava/lang/Object;
      // 7b: checkcast a/rq
      // 7e: areturn
      // try (14 -> 18): 19 java/lang/UnsupportedOperationException
      // try (17 -> 25): 25 java/lang/UnsupportedOperationException
      // try (30 -> 34): 35 java/lang/UnsupportedOperationException
   }

   public static RenderTarget g(rq var0) {
      long var1 = a ^ 26998961338808L;
      int var3 = c<"Ï">(4556888873787384564L, var1);

      try {
         if (var3 == 0) {
            return ((CFa)var0).b;
         }

         if (var0 instanceof jf) {
            return (jf)var0;
         }
      } catch (UnsupportedOperationException var5) {
         throw c<"Ï">(var5, 4556968622811709887L, var1);
      }

      return ((CFa)var0).b;
   }

   public static @Nullable FR a(@Nullable GpuTextureView param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/La.a J
      // 03: ldc2_w 126974359524150
      // 06: lxor
      // 07: lstore 1
      // 08: lload 1
      // 09: dup2
      // 0a: ldc2_w 121561149532947
      // 0d: lxor
      // 0e: lstore 3
      // 0f: pop2
      // 10: ldc2_w -7659715061042034566
      // 13: lload 1
      // 14: invokedynamic Ï (JJ)I bsm=a/La.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19: istore 5
      // 1b: aload 0
      // 1c: iload 5
      // 1e: ifeq 59
      // 21: ifnonnull 3f
      // 24: goto 31
      // 27: ldc2_w -7659513403673892047
      // 2a: lload 1
      // 2b: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/La.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30: athrow
      // 31: aconst_null
      // 32: goto 5c
      // 35: ldc2_w -7659513403673892047
      // 38: lload 1
      // 39: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/La.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e: athrow
      // 3f: getstatic a/La.y La/fe;
      // 42: lload 3
      // 43: aload 0
      // 44: bipush 2
      // 45: anewarray 4
      // 48: dup_x1
      // 49: swap
      // 4a: bipush 1
      // 4b: swap
      // 4c: aastore
      // 4d: dup_x2
      // 4e: dup_x2
      // 4f: pop
      // 50: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 53: bipush 0
      // 54: swap
      // 55: aastore
      // 56: invokevirtual a/fe.s ([Ljava/lang/Object;)Ljava/lang/Object;
      // 59: checkcast a/FR
      // 5c: areturn
      // try (14 -> 18): 19 java/lang/UnsupportedOperationException
      // try (17 -> 25): 25 java/lang/UnsupportedOperationException
   }

   public static @Nullable GpuTextureView Z(@Nullable FR param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/La.a J
      // 03: ldc2_w 121348013165414
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -3611002231618203606
      // 0b: lload 1
      // 0c: invokedynamic Ï (JJ)I bsm=a/La.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 3
      // 12: aload 0
      // 13: iload 3
      // 14: ifeq 36
      // 17: ifnonnull 35
      // 1a: goto 27
      // 1d: ldc2_w -3610782982198201503
      // 20: lload 1
      // 21: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/La.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26: athrow
      // 27: aconst_null
      // 28: goto 3c
      // 2b: ldc2_w -3610782982198201503
      // 2e: lload 1
      // 2f: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/La.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34: athrow
      // 35: aload 0
      // 36: checkcast a/jc
      // 39: getfield a/jc.f Lcom/mojang/blaze3d/textures/GpuTextureView;
      // 3c: areturn
      // try (8 -> 12): 13 java/lang/UnsupportedOperationException
      // try (11 -> 19): 19 java/lang/UnsupportedOperationException
   }

   public static @Nullable yZ a(@Nullable AbstractTexture param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/La.a J
      // 03: ldc2_w 1808387805534
      // 06: lxor
      // 07: lstore 1
      // 08: lload 1
      // 09: dup2
      // 0a: ldc2_w 31136917662075
      // 0d: lxor
      // 0e: lstore 3
      // 0f: pop2
      // 10: ldc2_w -2892635448555271662
      // 13: lload 1
      // 14: invokedynamic Ï (JJ)I bsm=a/La.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19: istore 5
      // 1b: aload 0
      // 1c: iload 5
      // 1e: ifeq 59
      // 21: ifnonnull 3f
      // 24: goto 31
      // 27: ldc2_w -2892573222998054567
      // 2a: lload 1
      // 2b: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/La.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30: athrow
      // 31: aconst_null
      // 32: goto 5c
      // 35: ldc2_w -2892573222998054567
      // 38: lload 1
      // 39: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/La.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e: athrow
      // 3f: getstatic a/La.f La/fe;
      // 42: lload 3
      // 43: aload 0
      // 44: bipush 2
      // 45: anewarray 4
      // 48: dup_x1
      // 49: swap
      // 4a: bipush 1
      // 4b: swap
      // 4c: aastore
      // 4d: dup_x2
      // 4e: dup_x2
      // 4f: pop
      // 50: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 53: bipush 0
      // 54: swap
      // 55: aastore
      // 56: invokevirtual a/fe.s ([Ljava/lang/Object;)Ljava/lang/Object;
      // 59: checkcast a/yZ
      // 5c: areturn
      // try (14 -> 18): 19 java/lang/UnsupportedOperationException
      // try (17 -> 25): 25 java/lang/UnsupportedOperationException
   }

   public static @Nullable AbstractTexture L(@Nullable yZ param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/La.a J
      // 03: ldc2_w 68385322017544
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 7317760278463860334
      // 0b: lload 1
      // 0c: invokedynamic Ï (JJ)I bsm=a/La.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 3
      // 12: aload 0
      // 13: iload 3
      // 14: ifne 36
      // 17: ifnonnull 35
      // 1a: goto 27
      // 1d: ldc2_w 7317712148349016847
      // 20: lload 1
      // 21: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/La.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26: athrow
      // 27: aconst_null
      // 28: goto 3c
      // 2b: ldc2_w 7317712148349016847
      // 2e: lload 1
      // 2f: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/La.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34: athrow
      // 35: aload 0
      // 36: checkcast a/xt
      // 39: getfield a/xt.R Lnet/minecraft/client/renderer/texture/AbstractTexture;
      // 3c: areturn
      // try (8 -> 12): 13 java/lang/UnsupportedOperationException
      // try (11 -> 19): 19 java/lang/UnsupportedOperationException
   }

   public static iC j(Matrix3x2fc var0) {
      return new iC(var0.m00(), var0.m01(), var0.m10(), var0.m11(), var0.m20(), var0.m21());
   }

   public static So r(RenderPass var0, @Nullable dv var1) {
      return new y4(var0, var1);
   }

   @Override
   public rq Z() {
      return R(V3.p.gameRenderer.mainRenderTarget());
   }

   @Override
   public @Nullable rq t(n_ var1) {
      return R(a.C.C(QD.J(var1)));
   }

   @Override
   public void S(rq var1, Runnable var2) {
      a.C.y(g(var1), var2);
   }

   @Override
   public jI A(ef var1, boolean var2) {
      long var3 = a ^ 11664856427707L;
      long var5 = var3 ^ 105571701524203L;
      return new jf(A(new Object[]{var1, var5}), var2);
   }

   @Override
   public jI M(ef var1) {
      long var2 = a ^ 77202064596675L;
      long var4 = var2 ^ 49103253402771L;
      return new jf(A(new Object[]{var1, var4}), false, true);
   }

   @Override
   public void h(n_ var1, rq var2, Consumer<So> var3) {
      VI.q(QD.J(var1), g(var2), this.l.I(new Object[]{var1, var3}));
   }

   @Override
   public void X(n_ var1, FR var2, Consumer<So> var3) {
      a.C.k(Z(var2), QD.J(var1), this.l.I(new Object[]{var1, var3}));
   }

   @Override
   public void K(n_ var1, rq var2, int var3, int var4, Consumer<So> var5) {
      VI.K(QD.J(var1), g(var2), var3, var4, this.l.I(new Object[]{var1, var5}));
   }

   @Override
   public void v(n_ var1, int var2, Consumer<B7> var3, @Nullable Consumer<So> var4) {
      long var5 = a ^ 31614689276759L;
      long var7 = var5 ^ 1782858157028L;
      Object[] var10008 = new Object[]{null, null, null, var2, var3, var4};
      var10008[2] = var7;
      var10008[1] = var1;
      var10008[0] = null;
      this.B(var10008);
   }

   @Override
   public void U(DV var1, n_ var2, int var3, Consumer<B7> var4, @Nullable Consumer<So> var5) {
      long var6 = a ^ 68548142987053L;
      long var8 = var6 ^ 38516717522846L;
      Object[] var10008 = new Object[]{null, null, null, var3, var4, var5};
      var10008[2] = var8;
      var10008[1] = var2;
      var10008[0] = var1;
      this.B(var10008);
   }

   @Override
   public void b(n_ var1, int var2, Consumer<ByteBuffer> var3, String var4, Consumer<So> var5) {
      long var6 = a ^ 32223972116734L;
      long var8 = var6 ^ 84578482018922L;
      RenderPipeline var10 = QD.J(var1);
      int var11 = var10.getVertexFormatBindings()[0].getVertexSize();
      Gg var12 = xE.V(var11 * var2, var11, var4, var3);
      a.C.z(this.e.K(this.M()).t(new Object[]{var10, var12, var2, this.n(new Object[]{var1, var8, var5})}));
   }

   @Override
   public Oy i(dz var1, int var2, Consumer<ByteBuffer> var3, String var4) {
      int var5 = var1.F();
      return new SR(xE.V(Math.multiplyExact(var2, var5), var5, var4, var3), var5, var2);
   }

   @Override
   public void c(gv var1, CPq var2, Oy var3, g8 var4, Consumer<So> var5) {
      long var6 = a ^ 76553796381317L;
      long var8 = var6 ^ 22002544932881L;
      R6 var10 = C0X.X(var2);
      SR var11 = (SR)var3;
      a.C.M(QD.J(var1), var10.cG(), var10.eJ(), var10.Ee(), var10.z2(), var11.Hu(), var11.K(), ZN.h(var4), this.n(new Object[]{var1, var8, var5}));
   }

   @Override
   public void n(n_ var1, ByteBuffer var2, int var3, int var4, String var5, Consumer<So> var6) {
      long var7 = a ^ 30947711368386L;
      long var9 = var7 ^ 85243815964246L;
      a.C.X(QD.J(var1), xE.N(var2, var3, var5), var4, this.n(new Object[]{var1, var9, var6}));
   }

   @Override
   public List<String> F() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/La.a J
      // 03: ldc2_w 109255558914765
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -6608833031302443093
      // 0b: lload 1
      // 0c: invokedynamic Ï (JJ)I bsm=a/La.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 3
      // 12: aload 0
      // 13: iload 3
      // 14: ifne 42
      // 17: getfield a/La.F Ljava/util/List;
      // 1a: ifnonnull 41
      // 1d: goto 2a
      // 20: ldc2_w -6608785055886894390
      // 23: lload 1
      // 24: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/La.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: athrow
      // 2a: aload 0
      // 2b: invokestatic a/QD.p ()[Ljava/lang/String;
      // 2e: invokestatic java/util/List.of ([Ljava/lang/Object;)Ljava/util/List;
      // 31: putfield a/La.F Ljava/util/List;
      // 34: goto 41
      // 37: ldc2_w -6608785055886894390
      // 3a: lload 1
      // 3b: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/La.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40: athrow
      // 41: aload 0
      // 42: getfield a/La.F Ljava/util/List;
      // 45: areturn
      // try (8 -> 13): 14 java/lang/UnsupportedOperationException
      // try (11 -> 22): 23 java/lang/UnsupportedOperationException
   }

   @Override
   public CEq w() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/La.a J
      // 003: ldc2_w 91180018206307
      // 006: lxor
      // 007: lstore 1
      // 008: ldc2_w 4676451832357297455
      // 00b: lload 1
      // 00c: invokedynamic Ï (JJ)I bsm=a/La.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: invokestatic com/mojang/blaze3d/systems/RenderSystem.getDevice ()Lcom/mojang/blaze3d/systems/GpuDevice;
      // 014: astore 4
      // 016: istore 3
      // 017: aload 4
      // 019: iload 3
      // 01a: ifeq 042
      // 01d: aload 0
      // 01e: getfield a/La.Y Lcom/mojang/blaze3d/systems/GpuDevice;
      // 021: if_acmpne 040
      // 024: goto 031
      // 027: ldc2_w 4676654726541770340
      // 02a: lload 1
      // 02b: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/La.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 030: athrow
      // 031: aload 0
      // 032: getfield a/La.Z La/CEq;
      // 035: areturn
      // 036: ldc2_w 4676654726541770340
      // 039: lload 1
      // 03a: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/La.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03f: athrow
      // 040: aload 4
      // 042: invokevirtual com/mojang/blaze3d/systems/GpuDevice.getDeviceInfo ()Lcom/mojang/blaze3d/systems/DeviceInfo;
      // 045: invokevirtual com/mojang/blaze3d/systems/DeviceInfo.backendName ()Ljava/lang/String;
      // 048: astore 5
      // 04a: aload 5
      // 04c: astore 7
      // 04e: bipush -1
      // 04f: istore 8
      // 051: aload 7
      // 053: invokevirtual java/lang/String.hashCode ()I
      // 056: iload 3
      // 057: ifeq 0f0
      // 05a: lookupswitch 148 2 -1926713137 36 -1721484981 94
      // 074: ldc2_w 4676654726541770340
      // 077: lload 1
      // 078: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/La.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07d: athrow
      // 07e: aload 7
      // 080: sipush 2940
      // 083: ldc2_w 5566975528661594819
      // 086: lload 1
      // 087: lxor
      // 088: invokedynamic e (IJ)Ljava/lang/String; bsm=a/La.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08d: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 090: iload 3
      // 091: ifeq 0f0
      // 094: goto 0a1
      // 097: ldc2_w 4676654726541770340
      // 09a: lload 1
      // 09b: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/La.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a0: athrow
      // 0a1: ifeq 0ee
      // 0a4: goto 0b1
      // 0a7: ldc2_w 4676654726541770340
      // 0aa: lload 1
      // 0ab: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/La.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b0: athrow
      // 0b1: bipush 0
      // 0b2: istore 8
      // 0b4: iload 3
      // 0b5: ifne 0ee
      // 0b8: aload 7
      // 0ba: sipush 2076
      // 0bd: ldc2_w 4118103177987142050
      // 0c0: lload 1
      // 0c1: lxor
      // 0c2: invokedynamic e (IJ)Ljava/lang/String; bsm=a/La.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c7: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 0ca: iload 3
      // 0cb: ifeq 0f0
      // 0ce: goto 0db
      // 0d1: ldc2_w 4676654726541770340
      // 0d4: lload 1
      // 0d5: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/La.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0da: athrow
      // 0db: ifeq 0ee
      // 0de: goto 0eb
      // 0e1: ldc2_w 4676654726541770340
      // 0e4: lload 1
      // 0e5: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/La.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ea: athrow
      // 0eb: bipush 1
      // 0ec: istore 8
      // 0ee: iload 8
      // 0f0: lookupswitch 50 2 0 28 1 44
      // 10c: getstatic a/Df.T La/Df;
      // 10f: goto 12d
      // 112: ldc2_w 4676654726541770340
      // 115: lload 1
      // 116: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/La.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11b: athrow
      // 11c: getstatic a/Df.I La/Df;
      // 11f: goto 12d
      // 122: new java/lang/UnsupportedOperationException
      // 125: dup
      // 126: aconst_null
      // 127: pop
      // 128: aconst_null
      // 129: invokespecial java/lang/UnsupportedOperationException.<init> (Ljava/lang/String;)V
      // 12c: athrow
      // 12d: astore 6
      // 12f: aload 4
      // 131: invokevirtual com/mojang/blaze3d/systems/GpuDevice.getDeviceInfo ()Lcom/mojang/blaze3d/systems/DeviceInfo;
      // 134: invokevirtual com/mojang/blaze3d/systems/DeviceInfo.limits ()Lcom/mojang/blaze3d/systems/DeviceLimits;
      // 137: astore 7
      // 139: getstatic a/ef.f La/ef;
      // 13c: getstatic a/ef.I La/ef;
      // 13f: getstatic a/ef.U La/ef;
      // 142: invokestatic java/util/EnumSet.of (Ljava/lang/Enum;Ljava/lang/Enum;Ljava/lang/Enum;)Ljava/util/EnumSet;
      // 145: astore 8
      // 147: aload 7
      // 149: iload 3
      // 14a: ifeq 17b
      // 14d: getstatic com/mojang/blaze3d/GpuFormat.R16_FLOAT Lcom/mojang/blaze3d/GpuFormat;
      // 150: invokevirtual com/mojang/blaze3d/systems/DeviceLimits.maxTextureSizeForFormat (Lcom/mojang/blaze3d/GpuFormat;)I
      // 153: ifle 179
      // 156: goto 163
      // 159: ldc2_w 4676654726541770340
      // 15c: lload 1
      // 15d: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/La.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 162: athrow
      // 163: aload 8
      // 165: getstatic a/ef.O La/ef;
      // 168: invokevirtual java/util/EnumSet.add (Ljava/lang/Object;)Z
      // 16b: pop
      // 16c: goto 179
      // 16f: ldc2_w 4676654726541770340
      // 172: lload 1
      // 173: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/La.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 178: athrow
      // 179: aload 7
      // 17b: getstatic com/mojang/blaze3d/GpuFormat.R32_FLOAT Lcom/mojang/blaze3d/GpuFormat;
      // 17e: invokevirtual com/mojang/blaze3d/systems/DeviceLimits.maxTextureSizeForFormat (Lcom/mojang/blaze3d/GpuFormat;)I
      // 181: iload 3
      // 182: ifeq 1aa
      // 185: ifle 1ab
      // 188: goto 195
      // 18b: ldc2_w 4676654726541770340
      // 18e: lload 1
      // 18f: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/La.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 194: athrow
      // 195: aload 8
      // 197: getstatic a/ef.D La/ef;
      // 19a: invokevirtual java/util/EnumSet.add (Ljava/lang/Object;)Z
      // 19d: goto 1aa
      // 1a0: ldc2_w 4676654726541770340
      // 1a3: lload 1
      // 1a4: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/La.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a9: athrow
      // 1aa: pop
      // 1ab: aload 0
      // 1ac: aload 4
      // 1ae: putfield a/La.Y Lcom/mojang/blaze3d/systems/GpuDevice;
      // 1b1: aload 0
      // 1b2: new a/CEq
      // 1b5: dup
      // 1b6: aload 6
      // 1b8: invokestatic a/Ie.values ()[La/Ie;
      // 1bb: invokestatic java/util/Set.of ([Ljava/lang/Object;)Ljava/util/Set;
      // 1be: aload 8
      // 1c0: aload 7
      // 1c2: invokevirtual com/mojang/blaze3d/systems/DeviceLimits.maxTextureSize ()I
      // 1c5: sipush 17381
      // 1c8: ldc2_w 3741133340406353045
      // 1cb: lload 1
      // 1cc: lxor
      // 1cd: invokedynamic j (IJ)I bsm=a/La.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d2: sipush 16148
      // 1d5: ldc2_w 6711383376819253349
      // 1d8: lload 1
      // 1d9: lxor
      // 1da: invokedynamic j (IJ)I bsm=a/La.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1df: invokespecial a/CEq.<init> (La/Df;Ljava/util/Set;Ljava/util/Set;III)V
      // 1e2: putfield a/La.Z La/CEq;
      // 1e5: aload 0
      // 1e6: getfield a/La.Z La/CEq;
      // 1e9: areturn
      // try (10 -> 16): 17 java/lang/UnsupportedOperationException
      // try (13 -> 24): 24 java/lang/UnsupportedOperationException
      // try (36 -> 41): 41 java/lang/UnsupportedOperationException
      // try (40 -> 54): 55 java/lang/UnsupportedOperationException
      // try (45 -> 60): 61 java/lang/UnsupportedOperationException
      // try (67 -> 78): 79 java/lang/UnsupportedOperationException
      // try (69 -> 84): 85 java/lang/UnsupportedOperationException
      // try (92 -> 95): 95 java/lang/UnsupportedOperationException
      // try (118 -> 124): 125 java/lang/UnsupportedOperationException
      // try (121 -> 133): 134 java/lang/UnsupportedOperationException
      // try (139 -> 144): 145 java/lang/UnsupportedOperationException
      // try (143 -> 152): 153 java/lang/UnsupportedOperationException
   }

   @Override
   public @Nullable yZ c(String var1) {
      Object var10000 = OfflineImageState.gameResource(var1);
      if (var10000 != null) {
         return (yZ)var10000;
      }

      Identifier var2;
      try {
         var2 = Identifier.parse(var1);
      } catch (RuntimeException var4) {
         return null;
      }

      return a(V3.p.getTextureManager().getTexture(var2));
   }

   @Override
   public yZ E() {
      return a(V3.p.getTextureManager().getTexture(MissingTextureAtlasSprite.getLocation()));
   }

   @Override
   public yZ n(String var1) {
      return a(Jt.d(var1));
   }

   @Override
   public yZ y(String var1, int var2, int var3) {
      R3 var4 = Jt.q(var1, var2, var3);
      var4.I(Dq.G());
      return a(var4);
   }

   @Override
   public void f(rq var1, rq var2) {
      RenderTarget var3 = g(var1);
      ve.U(var3.getColorTexture(), g(var2).getColorTexture(), 0, 0, 0, 0, 0, var3.width, var3.height);
   }

   @Override
   public void A(rq var1, Runnable var2) {
      Py.t(g(var1), var2);
   }

   @Override
   public boolean O(rq var1, Runnable var2) {
      return a.C.v(g(var1), var2);
   }

   @Override
   public void C(Runnable var1) {
      CF.P(var1);
   }

   @Override
   public boolean t() {
      return RenderSystem.getDevice().getDeviceInfo().isZZeroToOne();
   }

   @Override
   public boolean g() {
      return true;
   }

   @Override
   public double P() {
      return GLFW.glfwGetTime();
   }

   @Override
   public long M() {
      return a.C.W();
   }

   @Override
   public W1 l() {
      return this.C;
   }

   private void B(Object @Nullable [] param1) {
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
      // 004: checkcast a/DV
      // 007: astore 5
      // 009: dup
      // 00a: bipush 5
      // 00b: aaload
      // 00c: checkcast java/util/function/Consumer
      // 00f: astore 8
      // 011: dup
      // 012: bipush 1
      // 013: aaload
      // 014: checkcast a/n_
      // 017: astore 2
      // 018: dup
      // 019: bipush 3
      // 01a: aaload
      // 01b: checkcast java/lang/Integer
      // 01e: invokevirtual java/lang/Integer.intValue ()I
      // 021: istore 3
      // 022: dup
      // 023: bipush 2
      // 024: aaload
      // 025: checkcast java/lang/Long
      // 028: invokevirtual java/lang/Long.longValue ()J
      // 02b: lstore 6
      // 02d: pop
      // 02e: getstatic a/La.a J
      // 031: lload 6
      // 033: lxor
      // 034: lstore 6
      // 036: lload 6
      // 038: dup2
      // 039: ldc2_w 104040198089891
      // 03c: lxor
      // 03d: lstore 9
      // 03f: pop2
      // 040: aload 2
      // 041: invokestatic a/QD.J (La/gv;)Lcom/mojang/blaze3d/pipeline/RenderPipeline;
      // 044: astore 12
      // 046: ldc2_w 8697090774065259899
      // 049: lload 6
      // 04b: invokedynamic Ï (JJ)I bsm=a/La.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 050: aload 12
      // 052: invokevirtual com/mojang/blaze3d/pipeline/RenderPipeline.getVertexFormatBindings ()[Lcom/mojang/blaze3d/vertex/VertexFormat;
      // 055: bipush 0
      // 056: aaload
      // 057: astore 13
      // 059: aload 13
      // 05b: invokevirtual com/mojang/blaze3d/vertex/VertexFormat.getVertexSize ()I
      // 05e: iload 3
      // 05f: imul
      // 060: invokestatic a/s9.B (I)La/ir;
      // 063: astore 14
      // 065: istore 11
      // 067: new com/mojang/blaze3d/vertex/BufferBuilder
      // 06a: dup
      // 06b: aload 14
      // 06d: invokevirtual a/ir.j ()Lcom/mojang/blaze3d/vertex/ByteBufferBuilder;
      // 070: aload 12
      // 072: invokevirtual com/mojang/blaze3d/pipeline/RenderPipeline.getPrimitiveTopology ()Lcom/mojang/blaze3d/PrimitiveTopology;
      // 075: aload 13
      // 077: invokespecial com/mojang/blaze3d/vertex/BufferBuilder.<init> (Lcom/mojang/blaze3d/vertex/ByteBufferBuilder;Lcom/mojang/blaze3d/PrimitiveTopology;Lcom/mojang/blaze3d/vertex/VertexFormat;)V
      // 07a: astore 15
      // 07c: aload 0
      // 07d: getfield a/La.s La/Dx;
      // 080: getfield a/Dx.J Lcom/mojang/blaze3d/vertex/BufferBuilder;
      // 083: astore 16
      // 085: aload 1
      // 086: bipush 4
      // 087: aaload
      // 088: checkcast java/util/function/Consumer
      // 08b: aload 0
      // 08c: getfield a/La.s La/Dx;
      // 08f: aload 15
      // 091: bipush 1
      // 092: anewarray 4
      // 095: dup_x1
      // 096: swap
      // 097: bipush 0
      // 098: swap
      // 099: aastore
      // 09a: invokevirtual a/Dx.T ([Ljava/lang/Object;)La/Dx;
      // 09d: invokeinterface java/util/function/Consumer.accept (Ljava/lang/Object;)V 2
      // 0a2: aload 0
      // 0a3: getfield a/La.s La/Dx;
      // 0a6: aload 16
      // 0a8: putfield a/Dx.J Lcom/mojang/blaze3d/vertex/BufferBuilder;
      // 0ab: goto 0bc
      // 0ae: astore 17
      // 0b0: aload 0
      // 0b1: getfield a/La.s La/Dx;
      // 0b4: aload 16
      // 0b6: putfield a/Dx.J Lcom/mojang/blaze3d/vertex/BufferBuilder;
      // 0b9: aload 17
      // 0bb: athrow
      // 0bc: aload 15
      // 0be: invokevirtual com/mojang/blaze3d/vertex/BufferBuilder.build ()Lcom/mojang/blaze3d/vertex/MeshData;
      // 0c1: astore 17
      // 0c3: aload 17
      // 0c5: ldc2_w -1044743064924118554
      // 0c8: lload 6
      // 0ca: lcmp
      // 0cb: ifge 0d8
      // 0ce: iload 11
      // 0d0: ifeq 0d8
      // 0d3: ifnonnull 111
      // 0d6: aload 17
      // 0d8: iload 11
      // 0da: ifeq 0f0
      // 0dd: ifnull 0f3
      // 0e0: goto 0ee
      // 0e3: ldc2_w 8697169285995382320
      // 0e6: lload 6
      // 0e8: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/La.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ed: athrow
      // 0ee: aload 17
      // 0f0: invokevirtual com/mojang/blaze3d/vertex/MeshData.close ()V
      // 0f3: aload 14
      // 0f5: iload 11
      // 0f7: ifeq 10d
      // 0fa: ifnull 110
      // 0fd: goto 10b
      // 100: ldc2_w 8697169285995382320
      // 103: lload 6
      // 105: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/La.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10a: athrow
      // 10b: aload 14
      // 10d: invokevirtual a/ir.close ()V
      // 110: return
      // 111: aload 8
      // 113: ifnonnull 125
      // 116: aconst_null
      // 117: goto 145
      // 11a: ldc2_w 8697169285995382320
      // 11d: lload 6
      // 11f: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/La.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 124: athrow
      // 125: aload 0
      // 126: aload 2
      // 127: lload 9
      // 129: aload 8
      // 12b: bipush 3
      // 12c: anewarray 4
      // 12f: dup_x1
      // 130: swap
      // 131: bipush 2
      // 132: swap
      // 133: aastore
      // 134: dup_x2
      // 135: dup_x2
      // 136: pop
      // 137: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 13a: bipush 1
      // 13b: swap
      // 13c: aastore
      // 13d: dup_x1
      // 13e: swap
      // 13f: bipush 0
      // 140: swap
      // 141: aastore
      // 142: invokevirtual a/La.n ([Ljava/lang/Object;)Ljava/util/function/Consumer;
      // 145: astore 18
      // 147: aload 5
      // 149: iload 11
      // 14b: ifeq 192
      // 14e: ifnonnull 182
      // 151: goto 15f
      // 154: ldc2_w 8697169285995382320
      // 157: lload 6
      // 159: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/La.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15e: athrow
      // 15f: aload 12
      // 161: aload 17
      // 163: aload 18
      // 165: invokestatic a/C.N (Lcom/mojang/blaze3d/pipeline/RenderPipeline;Lcom/mojang/blaze3d/vertex/MeshData;Ljava/util/function/Consumer;)V
      // 168: lload 6
      // 16a: lconst_1
      // 16b: lcmp
      // 16c: ifle 19b
      // 16f: iload 11
      // 171: ifne 19b
      // 174: goto 182
      // 177: ldc2_w 8697169285995382320
      // 17a: lload 6
      // 17c: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/La.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 181: athrow
      // 182: aload 5
      // 184: goto 192
      // 187: ldc2_w 8697169285995382320
      // 18a: lload 6
      // 18c: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/La.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 191: athrow
      // 192: aload 12
      // 194: aload 17
      // 196: aload 18
      // 198: invokestatic a/C.a (La/DV;Lcom/mojang/blaze3d/pipeline/RenderPipeline;Lcom/mojang/blaze3d/vertex/MeshData;Ljava/util/function/Consumer;)V
      // 19b: aload 17
      // 19d: iload 11
      // 19f: ifeq 1b5
      // 1a2: ifnull 1e9
      // 1a5: goto 1b3
      // 1a8: ldc2_w 8697169285995382320
      // 1ab: lload 6
      // 1ad: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/La.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b2: athrow
      // 1b3: aload 17
      // 1b5: invokevirtual com/mojang/blaze3d/vertex/MeshData.close ()V
      // 1b8: goto 1e9
      // 1bb: astore 18
      // 1bd: iload 11
      // 1bf: ifeq 1da
      // 1c2: aload 17
      // 1c4: ifnull 1e6
      // 1c7: goto 1d5
      // 1ca: ldc2_w 8697169285995382320
      // 1cd: lload 6
      // 1cf: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/La.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d4: athrow
      // 1d5: aload 17
      // 1d7: invokevirtual com/mojang/blaze3d/vertex/MeshData.close ()V
      // 1da: goto 1e6
      // 1dd: astore 19
      // 1df: aload 18
      // 1e1: aload 19
      // 1e3: invokevirtual java/lang/Throwable.addSuppressed (Ljava/lang/Throwable;)V
      // 1e6: aload 18
      // 1e8: athrow
      // 1e9: aload 14
      // 1eb: iload 11
      // 1ed: ifeq 203
      // 1f0: ifnull 237
      // 1f3: goto 201
      // 1f6: ldc2_w 8697169285995382320
      // 1f9: lload 6
      // 1fb: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/La.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 200: athrow
      // 201: aload 14
      // 203: invokevirtual a/ir.close ()V
      // 206: goto 237
      // 209: astore 15
      // 20b: iload 11
      // 20d: ifeq 228
      // 210: aload 14
      // 212: ifnull 234
      // 215: goto 223
      // 218: ldc2_w 8697169285995382320
      // 21b: lload 6
      // 21d: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/La.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 222: athrow
      // 223: aload 14
      // 225: invokevirtual a/ir.close ()V
      // 228: goto 234
      // 22b: astore 16
      // 22d: aload 15
      // 22f: aload 16
      // 231: invokevirtual java/lang/Throwable.addSuppressed (Ljava/lang/Throwable;)V
      // 234: aload 15
      // 236: athrow
      // 237: return
      // try (70 -> 86): 91 null
      // try (91 -> 92): 91 null
      // try (101 -> 109): 211 java/lang/Throwable
      // try (174 -> 190): 191 java/lang/Throwable
      // try (168 -> 184): 185 java/lang/Throwable
      // try (165 -> 169): 170 java/lang/Throwable
      // try (132 -> 136): 136 java/lang/Throwable
      // try (110 -> 113): 114 java/lang/Throwable
      // try (132 -> 199): 211 java/lang/Throwable
      // try (221 -> 223): 224 java/lang/Throwable
      // try (57 -> 120): 242 java/lang/Throwable
      // try (212 -> 216): 217 java/lang/Throwable
      // try (199 -> 203): 204 java/lang/Throwable
      // try (120 -> 124): 125 java/lang/Throwable
      // try (132 -> 230): 242 java/lang/Throwable
      // try (243 -> 247): 248 java/lang/Throwable
      // try (230 -> 234): 235 java/lang/Throwable
      // try (252 -> 254): 255 java/lang/Throwable
   }

   private Consumer n(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 1
      // 01: dup
      // 02: bipush 1
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 4
      // 0c: dup
      // 0d: bipush 2
      // 0e: aaload
      // 0f: checkcast java/util/function/Consumer
      // 12: astore 3
      // 13: dup
      // 14: bipush 0
      // 15: aaload
      // 16: checkcast a/gv
      // 19: astore 2
      // 1a: pop
      // 1b: getstatic a/La.a J
      // 1e: lload 4
      // 20: lxor
      // 21: lstore 4
      // 23: ldc2_w 1339141124473764214
      // 26: lload 4
      // 28: invokedynamic Ï (JJ)I bsm=a/La.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d: istore 6
      // 2f: aload 2
      // 30: iload 6
      // 32: ifne 5b
      // 35: invokeinterface a/gv.s ()La/RX; 1
      // 3a: ifnonnull 5a
      // 3d: goto 4b
      // 40: ldc2_w 1339189356544011287
      // 43: lload 4
      // 45: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/La.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a: athrow
      // 4b: aconst_null
      // 4c: goto 63
      // 4f: ldc2_w 1339189356544011287
      // 52: lload 4
      // 54: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/La.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 59: athrow
      // 5a: aload 2
      // 5b: invokeinterface a/gv.s ()La/RX; 1
      // 60: invokestatic a/FL.R (La/RX;)La/dv;
      // 63: astore 7
      // 65: aload 0
      // 66: getfield a/La.K La/Pq;
      // 69: aload 0
      // 6a: invokevirtual a/La.M ()J
      // 6d: invokevirtual a/Pq.K (J)Ljava/lang/Object;
      // 70: checkcast a/yS
      // 73: aload 7
      // 75: aload 3
      // 76: bipush 2
      // 77: anewarray 4
      // 7a: dup_x1
      // 7b: swap
      // 7c: bipush 1
      // 7d: swap
      // 7e: aastore
      // 7f: dup_x1
      // 80: swap
      // 81: bipush 0
      // 82: swap
      // 83: aastore
      // 84: invokevirtual a/yS.l ([Ljava/lang/Object;)La/yS;
      // 87: areturn
      // try (26 -> 31): 32 java/lang/UnsupportedOperationException
      // try (29 -> 38): 38 java/lang/UnsupportedOperationException
   }

   private static GpuFormat A(Object[] var0) {
      long var1 = (Long)var0[1];
      var1 = a ^ var1;

      try {
         switch (F3.t[((ef)var0[0]).ordinal()]) {
            case 1:
               return GpuFormat.R8_UNORM;
            case 2:
               return GpuFormat.R16_FLOAT;
            case 3:
               return GpuFormat.R32_FLOAT;
            case 4:
            case 5:
               return GpuFormat.RGBA8_UNORM;
            case 6:
               return GpuFormat.RGBA16_FLOAT;
            default:
               throw new MatchException(null, null);
         }
      } catch (UnsupportedOperationException var3) {
         throw c<"Ï">(var3, 3049493999277053139L, var1);
      }
   }

   private static GpuSampler S(Object[] param0) {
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
      // 0c: getstatic a/La.a J
      // 0f: lload 1
      // 10: lxor
      // 11: lstore 1
      // 12: ldc2_w -5907568912646966323
      // 15: lload 1
      // 16: invokedynamic Ï (JJ)I bsm=a/La.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: istore 4
      // 1d: getstatic a/F3.j [I
      // 20: aload 0
      // 21: bipush 1
      // 22: aaload
      // 23: checkcast a/CB
      // 26: invokevirtual a/CB.ordinal ()I
      // 29: iaload
      // 2a: iload 4
      // 2c: ifeq 73
      // 2f: tableswitch 35 1 3 55 61 67
      // 48: ldc2_w -5907366155759873914
      // 4b: lload 1
      // 4c: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/La.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51: athrow
      // 52: new java/lang/MatchException
      // 55: dup
      // 56: aconst_null
      // 57: aconst_null
      // 58: invokespecial java/lang/MatchException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 5b: athrow
      // 5c: ldc2_w -5907366155759873914
      // 5f: lload 1
      // 60: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/La.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 65: athrow
      // 66: invokestatic a/Dq.G ()Lcom/mojang/blaze3d/textures/GpuSampler;
      // 69: goto 76
      // 6c: invokestatic a/Dq.N ()Lcom/mojang/blaze3d/textures/GpuSampler;
      // 6f: goto 76
      // 72: bipush 0
      // 73: invokestatic a/Dq.w (Z)Lcom/mojang/blaze3d/textures/GpuSampler;
      // 76: areturn
      // try (16 -> 26): 26 java/lang/UnsupportedOperationException
      // try (25 -> 36): 36 java/lang/UnsupportedOperationException
   }

   static {
      long var20 = a ^ 38570271898659L;
      long var22 = var20 ^ 94588587715505L;
      a();
      Cipher var11;
      Cipher var10000 = var11 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)(var20 << var12 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var18 = new String[2];
      int var16 = 0;
      String var15 = "÷g%\u0093H\u00060Þú\u008f·I\u0096G\u0005Û\u0010/!Ídb7ÃÃA8r\u008e\u001aÊâf";
      int var17 = "÷g%\u0093H\u00060Þú\u008f·I\u0096G\u0005Û\u0010/!Ídb7ÃÃA8r\u008e\u001aÊâf".length();
      char var14 = 16;
      int var13 = -1;

      while (true) {
         byte[] var19 = var11.doFinal(var15.substring(++var13, var13 + var14).getBytes("ISO-8859-1"));
         String var29 = a(var19).intern();
         int var10001 = -1;
         var18[var16++] = var29;
         if ((var13 += var14) >= var17) {
            b = var18;
            c = new ConcurrentHashMap();
            i = new HashMap(13);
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
            String var4 = "lÊ\u0092\u0099K\")z½\u0084aH÷«sm";
            int var5 = "lÊ\u0092\u0099K\")z½\u0084aH÷«sm".length();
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
               byte var33 = -1;
               var6[var10001] = var10004;
            } while (var2 < var5);

            g = var6;
            h = new ConcurrentHashMap();
            L = new La();
            E = new fe<>(var22, CFa::new);
            y = new fe<>(var22, jc::new);
            f = new fe<>(var22, xt::new);
            return;
         }

         var14 = var15.charAt(var13);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 31064;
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
         throw new RuntimeException("a/La", var11);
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
         throw new RuntimeException("a/La" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 3991;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = h.get(var14);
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
      long var5 = g[var3];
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
      Object[] var9 = (Object[])i.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            i.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/La", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = h.putIfAbsent(var14, var17);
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
         throw new RuntimeException("a/La" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (k[var4] != null) {
         return var4;
      }

      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 34;
         case 1 -> 36;
         case 2 -> 24;
         case 3 -> 2;
         case 4 -> 21;
         case 5 -> 5;
         case 6 -> 57;
         case 7 -> 29;
         case 8 -> 56;
         case 9 -> 4;
         case 10 -> 22;
         case 11 -> 30;
         case 12 -> 3;
         case 13 -> 61;
         case 14 -> 59;
         case 15 -> 46;
         case 16 -> 8;
         case 17 -> 26;
         case 18 -> 13;
         case 19 -> 51;
         case 20 -> 0;
         case 21 -> 47;
         case 22 -> 35;
         case 23 -> 41;
         case 24 -> 54;
         case 25 -> 14;
         case 26 -> 49;
         case 27 -> 19;
         case 28 -> 44;
         case 29 -> 18;
         case 30 -> 55;
         case 31 -> 40;
         case 32 -> 23;
         case 33 -> 31;
         case 34 -> 52;
         case 35 -> 1;
         case 36 -> 63;
         case 37 -> 43;
         case 38 -> 32;
         case 39 -> 16;
         case 40 -> 50;
         case 41 -> 12;
         case 42 -> 7;
         case 43 -> 33;
         case 44 -> 58;
         case 45 -> 62;
         case 46 -> 9;
         case 47 -> 53;
         case 48 -> 17;
         case 49 -> 45;
         case 50 -> 20;
         case 51 -> 6;
         case 52 -> 42;
         case 53 -> 15;
         case 54 -> 60;
         case 55 -> 38;
         case 56 -> 27;
         case 57 -> 10;
         case 58 -> 39;
         case 59 -> 11;
         case 60 -> 48;
         case 61 -> 25;
         case 62 -> 28;
         default -> 37;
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

      k[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      j[0] = "]\u0011CU";
      j[1] = "h\n\t}\u0018Nc\u0005\u00182bJp\u0004\b}TNg";
      j[2] = " @CA";
      j[3] = int.class;
      k[3] = "java/lang/Integer";
      j[4] = "-\fIiXP&\u0003X&9^-\b\\|";
      j[5] = "C\u001e\u0014qk@IB\u0001s\u0010ty\u001c\u0012zmMFCMk,-";
      j[6] = "&s\u001d&N\":y\nE_L0qJ9L5;b\u001bEF'}f\r<M4,\u001a";
      j[7] = "m6{\u001eYPgjn\u001c\"MW4}\u0015_]hk\"\u0004\u001e=";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = j[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(k[var4], false, La.class.getClassLoader());
            j[var4] = var5;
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
      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = k[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            j[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  j[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(338798555781625L, 0L);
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
      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = k[var4];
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
            j[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(338798555781625L, 0L);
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
                  j[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(338798555781625L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'b' && var8 != 'K' && var8 != 196 && var8 != 'G') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)j[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 225) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 207) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)j[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'b') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'K') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 196) {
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
         throw new RuntimeException("a/La" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
