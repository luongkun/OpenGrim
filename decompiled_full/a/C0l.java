package a;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.systems.GpuSurface;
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
import net.minecraft.client.renderer.GameRenderer;
import org.jspecify.annotations.Nullable;

public class C0l {
   private static final C0l l;
   private static final ThreadLocal<CFS> L;
   private static final ThreadLocal<CuM> F;
   private final CEk u;
   private final CEk n;
   private final CEk o;
   private final CEk C;
   private static final long V;
   private volatile boolean j;
   private volatile boolean R;
   private long t;
   private oy I;
   private CEd c;
   private SY P;
   private boolean v;
   private oy X;
   private boolean N;
   private boolean B;
   private final Runnable J;
   private final Runnable r;
   private static final long a = odd.kv(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap d;
   private static final Map e = new HashMap(13);
   private static final long[] f;
   private static final ConcurrentMap g;
   private static final Map h;
   private static final long[] i;
   private static final ConcurrentMap k;
   private static final Map m;
   private static final Object[] p = new Object[7];
   private static final String[] q = new String[7];

   public C0l() {
      long var1 = a ^ 8217706166693L;
      long var3 = var1 ^ 125637616158013L;
      long var5 = var1 ^ 8568578322300L;
      super();
      this.u = new CEk(a<"g">(3565, 4218702730030999672L ^ var1), true);
      this.n = new CEk(a<"g">(6690, 6138582200064081842L ^ var1), true);
      this.o = new CEk(a<"g">(27710, 7467159542788950445L ^ var1), true);
      this.C = new CEk(a<"g">(15042, 5929611787180367702L ^ var1), true);
      this.J = this::R;
      this.r = this::b;
   }

   public static void U(boolean var0) {
      long var1 = a ^ 46527599094274L;
      long var3 = var1 ^ 37614345270659L;
      C0l var10000 = l;
      Object[] var10004 = new Object[]{null, var0};
      var10004[0] = var3;
      var10000.D(var10004);
   }

   public static boolean X() {
      return l.j;
   }

   public static boolean o() {
      return l.R;
   }

   public static boolean S() {
      try {
         if (L.get() != null) {
            return true;
         }
      } catch (RuntimeException var0) {
         throw a(var0);
      }

      return false;
   }

   public static boolean x() {
      try {
         if (F.get() == CuM.b) {
            return true;
         }
      } catch (RuntimeException var0) {
         throw a(var0);
      }

      return false;
   }

   public static boolean F() {
      long var0 = a ^ 32377882904047L;
      String var2 = d<"Y">(2245262450398044115L, var0);

      try {
         boolean var10000 = Te.x();
         if (var2 != null) {
            return var10000;
         }

         if (!var10000) {
            return true;
         }
      } catch (RuntimeException var3) {
         throw d<"Y">(var3, 2245095870728327719L, var0);
      }

      return false;
   }

   public static void K() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/C0l.a J
      // 03: ldc2_w 100176302040743
      // 06: lxor
      // 07: lstore 0
      // 08: lload 0
      // 09: dup2
      // 0a: ldc2_w 17731532031042
      // 0d: lxor
      // 0e: lstore 2
      // 0f: pop2
      // 10: invokestatic a/C0l.F ()Z
      // 13: ifeq 54
      // 16: getstatic a/La.L La/La;
      // 19: invokevirtual a/La.w ()La/CEq;
      // 1c: invokevirtual a/CEq.qn ()La/Df;
      // 1f: getstatic a/Df.T La/Df;
      // 22: if_acmpne 54
      // 25: goto 32
      // 28: ldc2_w 8962278304159969647
      // 2b: lload 0
      // 2c: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31: athrow
      // 32: getstatic a/C0l.l La/C0l;
      // 35: lload 2
      // 36: bipush 1
      // 37: anewarray 4
      // 3a: dup_x2
      // 3b: dup_x2
      // 3c: pop
      // 3d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 40: bipush 0
      // 41: swap
      // 42: aastore
      // 43: invokevirtual a/C0l.n ([Ljava/lang/Object;)La/SY;
      // 46: pop
      // 47: goto 54
      // 4a: ldc2_w 8962278304159969647
      // 4d: lload 0
      // 4e: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 53: athrow
      // 54: return
      // try (10 -> 17): 18 java/lang/RuntimeException
      // try (12 -> 35): 36 java/lang/RuntimeException
   }

   public static SY t() {
      long var0 = a ^ 38053425947132L;
      long var2 = var0 ^ 116137754968857L;
      return l.n(new Object[]{var2});
   }

   public static RenderTarget w() {
      long var0 = a ^ 46336171084207L;
      String var10000 = d<"Y">(1398632785053127571L, var0);
      CFS var3 = L.get();
      String var2 = var10000;

      try {
         if (var2 != null) {
            return var3.DH();
         }

         if (var3 == null) {
            return V3.p.gameRenderer.mainRenderTarget();
         }
      } catch (RuntimeException var4) {
         throw d<"Y">(var4, 1398395834827300455L, var0);
      }

      return var3.DH();
   }

   public static RenderTarget g() {
      long var0 = a ^ 74673429030061L;
      long var2 = var0 ^ 15115935493231L;
      CFS var4 = L.get();

      try {
         if (var4 == null) {
            return null;
         }
      } catch (RuntimeException var5) {
         throw d<"Y">(var5, -4725841350904843419L, var0);
      }

      return l.N(new Object[]{var4.pz(), var2});
   }

   public static RenderTarget J() {
      long var0 = a ^ 19177992301820L;
      long var2 = var0 ^ 5108964270733L;
      CFS var4 = L.get();

      try {
         if (var4 == null) {
            return null;
         }
      } catch (RuntimeException var5) {
         throw d<"Y">(var5, -5315616662522954956L, var0);
      }

      return l.c(new Object[]{var2, var4.pz()});
   }

   public static RenderTarget l() {
      long var0 = a ^ 435937470426L;
      long var2 = var0 ^ 88590180150621L;
      return l.P(new Object[]{l.u.L(new Object[0]), var2});
   }

   public static RenderTarget T() {
      long var0 = a ^ 35644178960324L;
      long var2 = var0 ^ 123819401545027L;
      return l.P(new Object[]{l.u.Q(new Object[0]), var2});
   }

   public static RenderTarget O() {
      long var0 = a ^ 97985714437912L;
      long var2 = var0 ^ 10900331410847L;
      return l.P(new Object[]{l.n.L(new Object[0]), var2});
   }

   public static RenderTarget y() {
      long var0 = a ^ 90407336036467L;
      long var2 = var0 ^ 3085480248052L;
      return l.P(new Object[]{l.n.Q(new Object[0]), var2});
   }

   public static void Y() {
      long var0 = a ^ 104578446342348L;
      long var2 = var0 ^ 69185033447623L;
      l.y(new Object[]{var2});
   }

   public static void X() {
      long var0 = a ^ 68966339587459L;
      long var2 = var0 ^ 45713987230286L;
      l.x(new Object[]{var2});
   }

   public static void v() {
      long var0 = a ^ 72923946430689L;
      long var2 = var0 ^ 57267572234034L;
      l.F(new Object[]{var2});
   }

   public static void F(GpuSurface param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/C0l.a J
      // 03: ldc2_w 10721433117782
      // 06: lxor
      // 07: lstore 1
      // 08: lload 1
      // 09: dup2
      // 0a: ldc2_w 79060168703890
      // 0d: lxor
      // 0e: lstore 3
      // 0f: dup2
      // 10: ldc2_w 44564998195880
      // 13: lxor
      // 14: dup2
      // 15: bipush 32
      // 17: lushr
      // 18: l2i
      // 19: istore 5
      // 1b: dup2
      // 1c: bipush 32
      // 1e: lshl
      // 1f: bipush 48
      // 21: lushr
      // 22: l2i
      // 23: istore 6
      // 25: dup2
      // 26: bipush 48
      // 28: lshl
      // 29: bipush 48
      // 2b: lushr
      // 2c: l2i
      // 2d: istore 7
      // 2f: pop2
      // 30: pop2
      // 31: ldc2_w -103069320967586198
      // 34: lload 1
      // 35: invokedynamic Y (JJ)Ljava/lang/String; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a: astore 8
      // 3c: getstatic a/C0l.l La/C0l;
      // 3f: aload 8
      // 41: ifnonnull 67
      // 44: getfield a/C0l.j Z
      // 47: ifne 83
      // 4a: goto 57
      // 4d: ldc2_w -103237001692138594
      // 50: lload 1
      // 51: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 56: athrow
      // 57: getstatic a/C0l.l La/C0l;
      // 5a: goto 67
      // 5d: ldc2_w -103237001692138594
      // 60: lload 1
      // 61: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 66: athrow
      // 67: aload 0
      // 68: lload 3
      // 69: bipush 2
      // 6a: anewarray 4
      // 6d: dup_x2
      // 6e: dup_x2
      // 6f: pop
      // 70: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 73: bipush 1
      // 74: swap
      // 75: aastore
      // 76: dup_x1
      // 77: swap
      // 78: bipush 0
      // 79: swap
      // 7a: aastore
      // 7b: invokevirtual a/C0l.M ([Ljava/lang/Object;)V
      // 7e: aload 8
      // 80: ifnull ad
      // 83: sipush 28759
      // 86: ldc2_w 1378884660102400053
      // 89: lload 1
      // 8a: lxor
      // 8b: invokedynamic g (IJ)Ljava/lang/String; bsm=a/C0l.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 90: aload 0
      // 91: iload 5
      // 93: iload 6
      // 95: i2s
      // 96: iload 7
      // 98: invokedynamic run (Lcom/mojang/blaze3d/systems/GpuSurface;ISI)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, a/C0l.lambda$presentFrame$0 (Lcom/mojang/blaze3d/systems/GpuSurface;ISI)V, ()V ]
      // 9d: invokestatic a/oR.s (Ljava/lang/String;Ljava/lang/Runnable;)V
      // a0: goto ad
      // a3: ldc2_w -103237001692138594
      // a6: lload 1
      // a7: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ac: athrow
      // ad: return
      // try (37 -> 42): 43 java/lang/RuntimeException
      // try (40 -> 48): 49 java/lang/RuntimeException
      // try (53 -> 84): 85 java/lang/RuntimeException
   }

   public static void y(GpuSurface var0) {
      long var1 = a ^ 140403125774297L;
      long var3 = var1 ^ 1133667131580L;
      l.k(new Object[]{var0, var3});
   }

   public static void i() {
      long var0 = a ^ 137537735393028L;
      long var2 = var0 ^ 129133416308869L;
      int var4 = (int)((var0 ^ 16398541828272L) >>> 32);
      long var5 = (var0 ^ 16398541828272L) << 32 >>> 32;
      long var7 = var0 ^ 32895166928596L;
      C0l var10000 = l;
      Object[] var10004 = new Object[]{null, false};
      var10004[0] = var2;
      var10000.D(var10004);
      l.I(new Object[]{l::m, var7});
   }

   public static RenderTarget c(RenderPipeline var0) {
      long var1 = a ^ 130753122112859L;
      long var3 = var1 ^ 81133065042812L;
      return l.r(new Object[]{var0, V3.p.gameRenderer.mainRenderTarget(), var3});
   }

   public static RenderTarget O(RenderPipeline var0, RenderTarget var1) {
      long var2 = a ^ 95982137653065L;
      long var4 = var2 ^ 114806687848814L;
      return l.r(new Object[]{var0, var1, var4});
   }

   public static RenderPipeline u(RenderPipeline var0) {
      try {
         if (S()) {
            return H3.n(var0);
         }
      } catch (RuntimeException var1) {
         throw a(var1);
      }

      return var0;
   }

   public static void A(Runnable var0) {
      long var1 = a ^ 20631983420480L;
      long var3 = var1 ^ 57373700111968L;
      CuM var10001 = CuM.I;
      q(new Object[]{var3, var10001, var0});
   }

   public static void Y(Runnable var0) {
      long var1 = a ^ 4158557865623L;
      long var3 = var1 ^ 40843600989367L;
      CuM var10001 = CuM.b;
      q(new Object[]{var3, var10001, var0});
   }

   public static void n(Runnable var0) {
      long var1 = a ^ 18249114544742L;
      long var3 = var1 ^ 59877933457478L;
      CuM var10001 = CuM.O;
      q(new Object[]{var3, var10001, var0});
   }

   public static void f(Runnable param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/C0l.a J
      // 03: ldc2_w 129662468627905
      // 06: lxor
      // 07: lstore 1
      // 08: lload 1
      // 09: dup2
      // 0a: ldc2_w 83615386023760
      // 0d: lxor
      // 0e: lstore 3
      // 0f: dup2
      // 10: ldc2_w 91263699998689
      // 13: lxor
      // 14: lstore 5
      // 16: pop2
      // 17: ldc2_w -8717087809444771843
      // 1a: lload 1
      // 1b: invokedynamic Y (JJ)Ljava/lang/String; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20: astore 7
      // 22: getstatic a/C0l.l La/C0l;
      // 25: lload 3
      // 26: bipush 1
      // 27: anewarray 4
      // 2a: dup_x2
      // 2b: dup_x2
      // 2c: pop
      // 2d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 30: bipush 0
      // 31: swap
      // 32: aastore
      // 33: invokevirtual a/C0l.p ([Ljava/lang/Object;)Z
      // 36: ifeq 6b
      // 39: lload 5
      // 3b: getstatic a/CuM.F La/CuM;
      // 3e: aload 0
      // 3f: bipush 3
      // 40: anewarray 4
      // 43: dup_x1
      // 44: swap
      // 45: bipush 2
      // 46: swap
      // 47: aastore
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
      // 56: invokestatic a/C0l.q ([Ljava/lang/Object;)V
      // 59: aload 7
      // 5b: ifnull 7e
      // 5e: goto 6b
      // 61: ldc2_w -8717202705088329207
      // 64: lload 1
      // 65: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6a: athrow
      // 6b: aload 0
      // 6c: invokeinterface java/lang/Runnable.run ()V 1
      // 71: goto 7e
      // 74: ldc2_w -8717202705088329207
      // 77: lload 1
      // 78: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7d: athrow
      // 7e: return
      // try (18 -> 56): 57 java/lang/RuntimeException
      // try (31 -> 63): 64 java/lang/RuntimeException
   }

   private static void q(Object[] param0) {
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
      // 04: checkcast java/lang/Runnable
      // 07: astore 1
      // 08: dup
      // 09: bipush 0
      // 0a: aaload
      // 0b: checkcast java/lang/Long
      // 0e: invokevirtual java/lang/Long.longValue ()J
      // 11: lstore 3
      // 12: dup
      // 13: bipush 1
      // 14: aaload
      // 15: checkcast a/CuM
      // 18: astore 2
      // 19: pop
      // 1a: getstatic a/C0l.a J
      // 1d: lload 3
      // 1e: lxor
      // 1f: lstore 3
      // 20: lload 3
      // 21: dup2
      // 22: ldc2_w 81183843427548
      // 25: lxor
      // 26: lstore 5
      // 28: pop2
      // 29: ldc2_w 5341727618323040986
      // 2c: lload 3
      // 2d: invokedynamic Y (JJ)Ljava/lang/String; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32: invokestatic a/Hm.Q ()Z
      // 35: pop
      // 36: astore 7
      // 38: invokestatic a/C.H ()V
      // 3b: getstatic a/C0l.F Ljava/lang/ThreadLocal;
      // 3e: invokevirtual java/lang/ThreadLocal.get ()Ljava/lang/Object;
      // 41: checkcast a/CuM
      // 44: astore 8
      // 46: getstatic a/C0l.F Ljava/lang/ThreadLocal;
      // 49: aload 7
      // 4b: ifnonnull a6
      // 4e: aload 2
      // 4f: invokevirtual java/lang/ThreadLocal.set (Ljava/lang/Object;)V
      // 52: lconst_0
      // 53: lload 3
      // 54: lcmp
      // 55: ifge 91
      // 58: getstatic a/C0l.l La/C0l;
      // 5b: aload 2
      // 5c: aload 1
      // 5d: invokedynamic run (Ljava/lang/Runnable;)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, a/C0l.lambda$captureCommands$0 (Ljava/lang/Runnable;)V, ()V ]
      // 62: lload 5
      // 64: dup2_x1
      // 65: pop2
      // 66: bipush 3
      // 67: anewarray 4
      // 6a: dup_x1
      // 6b: swap
      // 6c: bipush 2
      // 6d: swap
      // 6e: aastore
      // 6f: dup_x2
      // 70: dup_x2
      // 71: pop
      // 72: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 75: bipush 1
      // 76: swap
      // 77: aastore
      // 78: dup_x1
      // 79: swap
      // 7a: bipush 0
      // 7b: swap
      // 7c: aastore
      // 7d: invokevirtual a/C0l.z ([Ljava/lang/Object;)V
      // 80: aload 8
      // 82: ifnonnull 96
      // 85: getstatic a/C0l.F Ljava/lang/ThreadLocal;
      // 88: lload 3
      // 89: lconst_0
      // 8a: lcmp
      // 8b: ifle 99
      // 8e: invokevirtual java/lang/ThreadLocal.remove ()V
      // 91: aload 7
      // 93: ifnull fd
      // 96: getstatic a/C0l.F Ljava/lang/ThreadLocal;
      // 99: goto a6
      // 9c: ldc2_w 5341630305805731630
      // 9f: lload 3
      // a0: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a5: athrow
      // a6: aload 8
      // a8: invokevirtual java/lang/ThreadLocal.set (Ljava/lang/Object;)V
      // ab: goto fd
      // ae: astore 9
      // b0: lload 3
      // b1: lconst_0
      // b2: lcmp
      // b3: iflt e0
      // b6: aload 7
      // b8: ifnonnull e0
      // bb: aload 8
      // bd: ifnonnull e5
      // c0: goto cd
      // c3: ldc2_w 5341630305805731630
      // c6: lload 3
      // c7: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cc: athrow
      // cd: getstatic a/C0l.F Ljava/lang/ThreadLocal;
      // d0: invokevirtual java/lang/ThreadLocal.remove ()V
      // d3: goto e0
      // d6: ldc2_w 5341630305805731630
      // d9: lload 3
      // da: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // df: athrow
      // e0: aload 7
      // e2: ifnull fa
      // e5: getstatic a/C0l.F Ljava/lang/ThreadLocal;
      // e8: aload 8
      // ea: invokevirtual java/lang/ThreadLocal.set (Ljava/lang/Object;)V
      // ed: goto fa
      // f0: ldc2_w 5341630305805731630
      // f3: lload 3
      // f4: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // f9: athrow
      // fa: aload 9
      // fc: athrow
      // fd: return
      // try (48 -> 75): 94 null
      // try (77 -> 86): 87 java/lang/RuntimeException
      // try (99 -> 103): 104 java/lang/RuntimeException
      // try (101 -> 110): 111 java/lang/RuntimeException
      // try (115 -> 120): 121 java/lang/RuntimeException
   }

   private synchronized void D(Object[] param1) {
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
      // 00e: checkcast java/lang/Boolean
      // 011: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 014: istore 4
      // 016: pop
      // 017: getstatic a/C0l.a J
      // 01a: lload 2
      // 01b: lxor
      // 01c: lstore 2
      // 01d: lload 2
      // 01e: dup2
      // 01f: ldc2_w 59085204466839
      // 022: lxor
      // 023: lstore 5
      // 025: dup2
      // 026: ldc2_w 34897380858669
      // 029: lxor
      // 02a: lstore 7
      // 02c: pop2
      // 02d: ldc2_w 2269970887379033979
      // 030: lload 2
      // 031: invokedynamic Y (JJ)Ljava/lang/String; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 036: astore 9
      // 038: iload 4
      // 03a: aload 9
      // 03c: ifnonnull 052
      // 03f: ifeq 06b
      // 042: goto 04f
      // 045: ldc2_w 2269927457911886479
      // 048: lload 2
      // 049: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04e: athrow
      // 04f: invokestatic a/C0l.F ()Z
      // 052: aload 9
      // 054: ifnonnull 068
      // 057: ifeq 06b
      // 05a: goto 067
      // 05d: ldc2_w 2269927457911886479
      // 060: lload 2
      // 061: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 066: athrow
      // 067: bipush 1
      // 068: goto 06c
      // 06b: bipush 0
      // 06c: istore 10
      // 06e: aload 0
      // 06f: lconst_0
      // 070: lload 2
      // 071: lcmp
      // 072: ifgt 09b
      // 075: aload 9
      // 077: ifnonnull 09b
      // 07a: getfield a/C0l.j Z
      // 07d: iload 10
      // 07f: if_icmpne 09a
      // 082: goto 08f
      // 085: ldc2_w 2269927457911886479
      // 088: lload 2
      // 089: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08e: athrow
      // 08f: return
      // 090: ldc2_w 2269927457911886479
      // 093: lload 2
      // 094: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 099: athrow
      // 09a: aload 0
      // 09b: aload 9
      // 09d: ifnonnull 10a
      // 0a0: iload 10
      // 0a2: putfield a/C0l.j Z
      // 0a5: iload 10
      // 0a7: ifeq 0fc
      // 0aa: goto 0b7
      // 0ad: ldc2_w 2269927457911886479
      // 0b0: lload 2
      // 0b1: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b6: athrow
      // 0b7: aload 0
      // 0b8: sipush 16714
      // 0bb: ldc2_w 396642694338470538
      // 0be: lload 2
      // 0bf: lxor
      // 0c0: invokedynamic d (IJ)I bsm=a/C0l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c5: putfield a/C0l.R Z
      // 0c8: aload 9
      // 0ca: aload 0
      // 0cb: sipush 16714
      // 0ce: ldc2_w 396642694338470538
      // 0d1: lload 2
      // 0d2: lxor
      // 0d3: invokedynamic d (IJ)I bsm=a/C0l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d8: putfield a/C0l.B Z
      // 0db: aload 0
      // 0dc: sipush 9092
      // 0df: ldc2_w 5468738559765846049
      // 0e2: lload 2
      // 0e3: lxor
      // 0e4: invokedynamic i (IJ)J bsm=a/C0l.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e9: putfield a/C0l.t J
      // 0ec: ifnull 129
      // 0ef: goto 0fc
      // 0f2: ldc2_w 2269927457911886479
      // 0f5: lload 2
      // 0f6: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fb: athrow
      // 0fc: aload 0
      // 0fd: goto 10a
      // 100: ldc2_w 2269927457911886479
      // 103: lload 2
      // 104: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 109: athrow
      // 10a: aload 0
      // 10b: lload 7
      // 10d: invokedynamic run (La/C0l;J)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, a/C0l.B (J)V, ()V ]
      // 112: lload 5
      // 114: bipush 2
      // 115: anewarray 4
      // 118: dup_x2
      // 119: dup_x2
      // 11a: pop
      // 11b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 11e: bipush 1
      // 11f: swap
      // 120: aastore
      // 121: dup_x1
      // 122: swap
      // 123: bipush 0
      // 124: swap
      // 125: aastore
      // 126: invokevirtual a/C0l.I ([Ljava/lang/Object;)V
      // 129: return
      // try (32 -> 36): 37 java/lang/RuntimeException
      // try (42 -> 45): 46 java/lang/RuntimeException
      // try (54 -> 64): 65 java/lang/RuntimeException
      // try (61 -> 70): 70 java/lang/RuntimeException
      // try (75 -> 81): 82 java/lang/RuntimeException
      // try (77 -> 109): 110 java/lang/RuntimeException
      // try (86 -> 115): 116 java/lang/RuntimeException
   }

   private synchronized SY n(Object[] param1) {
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
      // 0c: getstatic a/C0l.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: lload 2
      // 13: dup2
      // 14: ldc2_w 11389061641856
      // 17: lxor
      // 18: lstore 4
      // 1a: pop2
      // 1b: ldc2_w -2097325961521503713
      // 1e: lload 2
      // 1f: invokedynamic Y (JJ)Ljava/lang/String; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24: astore 6
      // 26: aload 0
      // 27: aload 6
      // 29: ifnonnull 8b
      // 2c: getfield a/C0l.P La/SY;
      // 2f: ifnonnull 8a
      // 32: goto 3f
      // 35: ldc2_w -2097510124183310357
      // 38: lload 2
      // 39: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e: athrow
      // 3f: new a/SY
      // 42: dup
      // 43: invokespecial a/SY.<init> ()V
      // 46: aload 6
      // 48: ifnonnull 8e
      // 4b: goto 58
      // 4e: ldc2_w -2097510124183310357
      // 51: lload 2
      // 52: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57: athrow
      // 58: astore 7
      // 5a: lconst_1
      // 5b: lload 2
      // 5c: lcmp
      // 5d: ifgt 7d
      // 60: aload 7
      // 62: lload 4
      // 64: bipush 1
      // 65: anewarray 4
      // 68: dup_x2
      // 69: dup_x2
      // 6a: pop
      // 6b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 6e: bipush 0
      // 6f: swap
      // 70: aastore
      // 71: invokevirtual a/SY.T ([Ljava/lang/Object;)Z
      // 74: ifeq 8a
      // 77: aload 0
      // 78: aload 7
      // 7a: putfield a/C0l.P La/SY;
      // 7d: goto 8a
      // 80: ldc2_w -2097510124183310357
      // 83: lload 2
      // 84: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 89: athrow
      // 8a: aload 0
      // 8b: getfield a/C0l.P La/SY;
      // 8e: areturn
      // try (22 -> 27): 28 java/lang/RuntimeException
      // try (25 -> 37): 38 java/lang/RuntimeException
      // try (47 -> 63): 64 java/lang/RuntimeException
   }

   private void y(Object[] param1) {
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
      // 00b: pop
      // 00c: getstatic a/C0l.a J
      // 00f: lload 2
      // 010: lxor
      // 011: lstore 2
      // 012: lload 2
      // 013: dup2
      // 014: ldc2_w 65062258462341
      // 017: lxor
      // 018: lstore 4
      // 01a: dup2
      // 01b: ldc2_w 10119115815357
      // 01e: lxor
      // 01f: lstore 6
      // 021: dup2
      // 022: ldc2_w 1223369301106
      // 025: lxor
      // 026: lstore 8
      // 028: dup2
      // 029: ldc2_w 53253928381487
      // 02c: lxor
      // 02d: lstore 10
      // 02f: pop2
      // 030: aload 0
      // 031: sipush 16714
      // 034: ldc2_w 396670777439218944
      // 037: lload 2
      // 038: lxor
      // 039: invokedynamic d (IJ)I bsm=a/C0l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03e: putfield a/C0l.v Z
      // 041: aload 0
      // 042: sipush 16714
      // 045: ldc2_w 396670777439218944
      // 048: lload 2
      // 049: lxor
      // 04a: invokedynamic d (IJ)I bsm=a/C0l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04f: putfield a/C0l.N Z
      // 052: aload 0
      // 053: getfield a/C0l.j Z
      // 056: ifeq 06c
      // 059: invokestatic com/mojang/blaze3d/systems/RenderSystem.tryGetDevice ()Lcom/mojang/blaze3d/systems/GpuDevice;
      // 05c: ifnonnull 077
      // 05f: goto 06c
      // 062: ldc2_w -8067618831612715771
      // 065: lload 2
      // 066: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06b: athrow
      // 06c: return
      // 06d: ldc2_w -8067618831612715771
      // 070: lload 2
      // 071: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 076: athrow
      // 077: aload 0
      // 078: lload 6
      // 07a: bipush 1
      // 07b: anewarray 4
      // 07e: dup_x2
      // 07f: dup_x2
      // 080: pop
      // 081: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 084: bipush 0
      // 085: swap
      // 086: aastore
      // 087: invokevirtual a/C0l.A ([Ljava/lang/Object;)V
      // 08a: aload 0
      // 08b: lload 4
      // 08d: bipush 1
      // 08e: anewarray 4
      // 091: dup_x2
      // 092: dup_x2
      // 093: pop
      // 094: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 097: bipush 0
      // 098: swap
      // 099: aastore
      // 09a: invokevirtual a/C0l.u ([Ljava/lang/Object;)V
      // 09d: aload 0
      // 09e: getfield a/C0l.u La/CEk;
      // 0a1: lload 10
      // 0a3: bipush 1
      // 0a4: anewarray 4
      // 0a7: dup_x2
      // 0a8: dup_x2
      // 0a9: pop
      // 0aa: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0ad: bipush 0
      // 0ae: swap
      // 0af: aastore
      // 0b0: invokevirtual a/CEk.b ([Ljava/lang/Object;)V
      // 0b3: aload 0
      // 0b4: getfield a/C0l.n La/CEk;
      // 0b7: lload 10
      // 0b9: bipush 1
      // 0ba: anewarray 4
      // 0bd: dup_x2
      // 0be: dup_x2
      // 0bf: pop
      // 0c0: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0c3: bipush 0
      // 0c4: swap
      // 0c5: aastore
      // 0c6: invokevirtual a/CEk.b ([Ljava/lang/Object;)V
      // 0c9: aload 0
      // 0ca: getfield a/C0l.o La/CEk;
      // 0cd: lload 10
      // 0cf: bipush 1
      // 0d0: anewarray 4
      // 0d3: dup_x2
      // 0d4: dup_x2
      // 0d5: pop
      // 0d6: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0d9: bipush 0
      // 0da: swap
      // 0db: aastore
      // 0dc: invokevirtual a/CEk.b ([Ljava/lang/Object;)V
      // 0df: aload 0
      // 0e0: getfield a/C0l.C La/CEk;
      // 0e3: lload 10
      // 0e5: bipush 1
      // 0e6: anewarray 4
      // 0e9: dup_x2
      // 0ea: dup_x2
      // 0eb: pop
      // 0ec: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0ef: bipush 0
      // 0f0: swap
      // 0f1: aastore
      // 0f2: invokevirtual a/CEk.b ([Ljava/lang/Object;)V
      // 0f5: goto 114
      // 0f8: astore 12
      // 0fa: aload 0
      // 0fb: aload 12
      // 0fd: lload 8
      // 0ff: bipush 2
      // 100: anewarray 4
      // 103: dup_x2
      // 104: dup_x2
      // 105: pop
      // 106: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 109: bipush 1
      // 10a: swap
      // 10b: aastore
      // 10c: dup_x1
      // 10d: swap
      // 10e: bipush 0
      // 10f: swap
      // 110: aastore
      // 111: invokevirtual a/C0l.f ([Ljava/lang/Object;)V
      // 114: return
      // try (47 -> 55): 55 java/lang/RuntimeException
      // try (30 -> 49): 50 java/lang/RuntimeException
      // try (59 -> 135): 136 java/lang/RuntimeException
   }

   private void x(Object[] param1) {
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
      // 00b: pop
      // 00c: getstatic a/C0l.a J
      // 00f: lload 2
      // 010: lxor
      // 011: lstore 2
      // 012: lload 2
      // 013: dup2
      // 014: ldc2_w 127467459004314
      // 017: lxor
      // 018: lstore 4
      // 01a: dup2
      // 01b: ldc2_w 41641924605062
      // 01e: lxor
      // 01f: lstore 6
      // 021: dup2
      // 022: ldc2_w 131697754045364
      // 025: lxor
      // 026: lstore 8
      // 028: dup2
      // 029: ldc2_w 75934774410471
      // 02c: lxor
      // 02d: lstore 10
      // 02f: dup2
      // 030: ldc2_w 69350459378773
      // 033: lxor
      // 034: lstore 12
      // 036: dup2
      // 037: ldc2_w 55149575397237
      // 03a: lxor
      // 03b: lstore 14
      // 03d: pop2
      // 03e: ldc2_w 8632434224996349751
      // 041: lload 2
      // 042: invokedynamic Y (JJ)Ljava/lang/String; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 047: astore 16
      // 049: aload 0
      // 04a: aload 16
      // 04c: ifnonnull 081
      // 04f: sipush 16714
      // 052: ldc2_w 396658869904607942
      // 055: lload 2
      // 056: lxor
      // 057: invokedynamic d (IJ)I bsm=a/C0l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05c: putfield a/C0l.N Z
      // 05f: aload 0
      // 060: getfield a/C0l.B Z
      // 063: ifne 10d
      // 066: goto 073
      // 069: ldc2_w 8632408387916544707
      // 06c: lload 2
      // 06d: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 072: athrow
      // 073: aload 0
      // 074: goto 081
      // 077: ldc2_w 8632408387916544707
      // 07a: lload 2
      // 07b: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 080: athrow
      // 081: lload 4
      // 083: bipush 1
      // 084: anewarray 4
      // 087: dup_x2
      // 088: dup_x2
      // 089: pop
      // 08a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 08d: bipush 0
      // 08e: swap
      // 08f: aastore
      // 090: invokevirtual a/C0l.p ([Ljava/lang/Object;)Z
      // 093: ifeq 10d
      // 096: invokestatic com/mojang/blaze3d/systems/RenderSystem.tryGetDevice ()Lcom/mojang/blaze3d/systems/GpuDevice;
      // 099: ifnull 10d
      // 09c: goto 0a9
      // 09f: ldc2_w 8632408387916544707
      // 0a2: lload 2
      // 0a3: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a8: athrow
      // 0a9: aload 0
      // 0aa: getfield a/C0l.u La/CEk;
      // 0ad: lload 2
      // 0ae: lconst_1
      // 0af: lcmp
      // 0b0: ifle 0f8
      // 0b3: aload 16
      // 0b5: ifnonnull 0f8
      // 0b8: goto 0c5
      // 0bb: ldc2_w 8632408387916544707
      // 0be: lload 2
      // 0bf: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c4: athrow
      // 0c5: lload 10
      // 0c7: bipush 1
      // 0c8: anewarray 4
      // 0cb: dup_x2
      // 0cc: dup_x2
      // 0cd: pop
      // 0ce: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0d1: bipush 0
      // 0d2: swap
      // 0d3: aastore
      // 0d4: invokevirtual a/CEk.M ([Ljava/lang/Object;)Z
      // 0d7: ifne 118
      // 0da: goto 0e7
      // 0dd: ldc2_w 8632408387916544707
      // 0e0: lload 2
      // 0e1: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e6: athrow
      // 0e7: aload 0
      // 0e8: getfield a/C0l.C La/CEk;
      // 0eb: goto 0f8
      // 0ee: ldc2_w 8632408387916544707
      // 0f1: lload 2
      // 0f2: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f7: athrow
      // 0f8: lload 10
      // 0fa: bipush 1
      // 0fb: anewarray 4
      // 0fe: dup_x2
      // 0ff: dup_x2
      // 100: pop
      // 101: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 104: bipush 0
      // 105: swap
      // 106: aastore
      // 107: invokevirtual a/CEk.M ([Ljava/lang/Object;)Z
      // 10a: ifne 118
      // 10d: return
      // 10e: ldc2_w 8632408387916544707
      // 111: lload 2
      // 112: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 117: athrow
      // 118: getstatic a/V3.p Lnet/minecraft/client/Minecraft;
      // 11b: getfield net/minecraft/client/Minecraft.gameRenderer Lnet/minecraft/client/renderer/GameRenderer;
      // 11e: invokevirtual net/minecraft/client/renderer/GameRenderer.mainRenderTarget ()Lcom/mojang/blaze3d/pipeline/RenderTarget;
      // 121: astore 17
      // 123: lconst_0
      // 124: lload 2
      // 125: lcmp
      // 126: ifgt 132
      // 129: aload 17
      // 12b: invokevirtual com/mojang/blaze3d/pipeline/RenderTarget.getColorTexture ()Lcom/mojang/blaze3d/textures/GpuTexture;
      // 12e: ifnonnull 132
      // 131: return
      // 132: aload 0
      // 133: aload 16
      // 135: ifnonnull 18c
      // 138: getfield a/C0l.X La/oy;
      // 13b: ifnonnull 17e
      // 13e: goto 14b
      // 141: ldc2_w 8632408387916544707
      // 144: lload 2
      // 145: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14a: athrow
      // 14b: aload 0
      // 14c: lconst_0
      // 14d: lload 2
      // 14e: lcmp
      // 14f: ifge 1e4
      // 152: new a/oy
      // 155: dup
      // 156: lload 14
      // 158: sipush 7696
      // 15b: ldc2_w 2954079849557815081
      // 15e: lload 2
      // 15f: lxor
      // 160: invokedynamic g (IJ)Ljava/lang/String; bsm=a/C0l.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 165: bipush 1
      // 166: invokespecial a/oy.<init> (JLjava/lang/String;Z)V
      // 169: putfield a/C0l.X La/oy;
      // 16c: aload 16
      // 16e: ifnull 1a1
      // 171: goto 17e
      // 174: ldc2_w 8632408387916544707
      // 177: lload 2
      // 178: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17d: athrow
      // 17e: aload 0
      // 17f: goto 18c
      // 182: ldc2_w 8632408387916544707
      // 185: lload 2
      // 186: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18b: athrow
      // 18c: getfield a/C0l.X La/oy;
      // 18f: lload 12
      // 191: bipush 1
      // 192: anewarray 4
      // 195: dup_x2
      // 196: dup_x2
      // 197: pop
      // 198: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 19b: bipush 0
      // 19c: swap
      // 19d: aastore
      // 19e: invokevirtual a/oy.n ([Ljava/lang/Object;)V
      // 1a1: aload 0
      // 1a2: aload 17
      // 1a4: aload 0
      // 1a5: getfield a/C0l.X La/oy;
      // 1a8: bipush 2
      // 1a9: anewarray 4
      // 1ac: dup_x1
      // 1ad: swap
      // 1ae: bipush 1
      // 1af: swap
      // 1b0: aastore
      // 1b1: dup_x1
      // 1b2: swap
      // 1b3: bipush 0
      // 1b4: swap
      // 1b5: aastore
      // 1b6: invokevirtual a/C0l.p ([Ljava/lang/Object;)V
      // 1b9: aload 0
      // 1ba: lload 6
      // 1bc: aload 17
      // 1be: aload 0
      // 1bf: getfield a/C0l.X La/oy;
      // 1c2: bipush 3
      // 1c3: anewarray 4
      // 1c6: dup_x1
      // 1c7: swap
      // 1c8: bipush 2
      // 1c9: swap
      // 1ca: aastore
      // 1cb: dup_x1
      // 1cc: swap
      // 1cd: bipush 1
      // 1ce: swap
      // 1cf: aastore
      // 1d0: dup_x2
      // 1d1: dup_x2
      // 1d2: pop
      // 1d3: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1d6: bipush 0
      // 1d7: swap
      // 1d8: aastore
      // 1d9: invokevirtual a/C0l.g ([Ljava/lang/Object;)V
      // 1dc: aload 0
      // 1dd: getfield a/C0l.J Ljava/lang/Runnable;
      // 1e0: invokestatic a/CF.P (Ljava/lang/Runnable;)V
      // 1e3: aload 0
      // 1e4: sipush 31289
      // 1e7: ldc2_w 7059762201182646708
      // 1ea: lload 2
      // 1eb: lxor
      // 1ec: invokedynamic d (IJ)I bsm=a/C0l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f1: putfield a/C0l.N Z
      // 1f4: goto 213
      // 1f7: astore 17
      // 1f9: aload 0
      // 1fa: aload 17
      // 1fc: lload 8
      // 1fe: bipush 2
      // 1ff: anewarray 4
      // 202: dup_x2
      // 203: dup_x2
      // 204: pop
      // 205: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 208: bipush 1
      // 209: swap
      // 20a: aastore
      // 20b: dup_x1
      // 20c: swap
      // 20d: bipush 0
      // 20e: swap
      // 20f: aastore
      // 210: invokevirtual a/C0l.f ([Ljava/lang/Object;)V
      // 213: return
      // try (121 -> 134): 134 java/lang/RuntimeException
      // try (97 -> 116): 117 java/lang/RuntimeException
      // try (84 -> 109): 110 java/lang/RuntimeException
      // try (77 -> 92): 93 java/lang/RuntimeException
      // try (65 -> 79): 80 java/lang/RuntimeException
      // try (45 -> 60): 61 java/lang/RuntimeException
      // try (42 -> 54): 55 java/lang/RuntimeException
      // try (138 -> 149): 254 java/lang/RuntimeException
      // try (160 -> 184): 185 java/lang/RuntimeException
      // try (153 -> 178): 179 java/lang/RuntimeException
      // try (150 -> 155): 156 java/lang/RuntimeException
      // try (150 -> 253): 254 java/lang/RuntimeException
   }

   private void R(long var1) {
      var1 = a ^ var1;
      long var3 = var1 ^ 17164964090654L;
      CEk var10003 = this.u;
      this.c(new Object[]{this.X, var3, var10003});
      RenderTarget var10001 = V3.p.gameRenderer.mainRenderTarget();
      var10003 = this.C;
      this.c(new Object[]{var10001, var3, var10003});
   }

   private void F(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      long var4 = var2 ^ 107069302206246L;

      try {
         if (!this.N) {
            return;
         }
      } catch (RuntimeException var14) {
         throw d<"Y">(var14, -1742302770206430499L, var2);
      }

      GameRenderer var6 = V3.p.gameRenderer;
      RenderTarget var7 = V3.p.gameRenderer.mainRenderTarget();

      try {
         var6.mainRenderTarget = this.X;

         try {
            var6.guiRenderer.draw();
         } finally {
            var6.mainRenderTarget = var7;
         }
      } catch (RuntimeException var13) {
         this.d(new Object[]{var13, var4});
      }
   }

   private void d(Object[] var1) {
      long var3 = (Long)var1[1];
      var3 = a ^ var3;
      this.B = (boolean)b<"d">(31289, 7059688700392756298L ^ var3);
      this.N = (boolean)b<"d">(16714, 396714836558049080L ^ var3);
      H9.y((RuntimeException)var1[0]);
   }

   private void k(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 1
      // 003: aaload
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 3
      // 00b: pop
      // 00c: getstatic a/C0l.a J
      // 00f: lload 3
      // 010: lxor
      // 011: lstore 3
      // 012: lload 3
      // 013: dup2
      // 014: ldc2_w 40032803166699
      // 017: lxor
      // 018: lstore 5
      // 01a: dup2
      // 01b: ldc2_w 54910017493919
      // 01e: lxor
      // 01f: dup2
      // 020: bipush 48
      // 022: lushr
      // 023: l2i
      // 024: istore 7
      // 026: dup2
      // 027: bipush 16
      // 029: lshl
      // 02a: bipush 32
      // 02c: lushr
      // 02d: l2i
      // 02e: istore 8
      // 030: dup2
      // 031: bipush 48
      // 033: lshl
      // 034: bipush 48
      // 036: lushr
      // 037: l2i
      // 038: istore 9
      // 03a: pop2
      // 03b: dup2
      // 03c: ldc2_w 24673169665747
      // 03f: lxor
      // 040: lstore 10
      // 042: dup2
      // 043: ldc2_w 33365314030364
      // 046: lxor
      // 047: lstore 12
      // 049: dup2
      // 04a: ldc2_w 86463895565047
      // 04d: lxor
      // 04e: lstore 14
      // 050: dup2
      // 051: ldc2_w 87239441046840
      // 054: lxor
      // 055: lstore 16
      // 057: dup2
      // 058: ldc2_w 44590144870903
      // 05b: lxor
      // 05c: lstore 18
      // 05e: dup2
      // 05f: ldc2_w 14653453484748
      // 062: lxor
      // 063: lstore 20
      // 065: pop2
      // 066: ldc2_w 5144510108452833183
      // 069: lload 3
      // 06a: invokedynamic Y (JJ)Ljava/lang/String; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06f: astore 22
      // 071: aload 0
      // 072: getfield a/C0l.j Z
      // 075: ifeq 0b6
      // 078: invokestatic com/mojang/blaze3d/systems/RenderSystem.tryGetDevice ()Lcom/mojang/blaze3d/systems/GpuDevice;
      // 07b: ifnull 0b6
      // 07e: goto 08b
      // 081: ldc2_w 5144254464382077547
      // 084: lload 3
      // 085: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08a: athrow
      // 08b: aload 1
      // 08c: bipush 0
      // 08d: aaload
      // 08e: checkcast com/mojang/blaze3d/systems/GpuSurface
      // 091: invokevirtual com/mojang/blaze3d/systems/GpuSurface.isAcquired ()Z
      // 094: aload 22
      // 096: ifnonnull 0f5
      // 099: goto 0a6
      // 09c: ldc2_w 5144254464382077547
      // 09f: lload 3
      // 0a0: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a5: athrow
      // 0a6: ifne 0b7
      // 0a9: goto 0b6
      // 0ac: ldc2_w 5144254464382077547
      // 0af: lload 3
      // 0b0: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b5: athrow
      // 0b6: return
      // 0b7: aload 0
      // 0b8: lconst_1
      // 0b9: lload 3
      // 0ba: lcmp
      // 0bb: ifgt 0f9
      // 0be: lload 10
      // 0c0: bipush 1
      // 0c1: anewarray 4
      // 0c4: dup_x2
      // 0c5: dup_x2
      // 0c6: pop
      // 0c7: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0ca: bipush 0
      // 0cb: swap
      // 0cc: aastore
      // 0cd: invokevirtual a/C0l.A ([Ljava/lang/Object;)V
      // 0d0: aload 0
      // 0d1: aload 22
      // 0d3: ifnonnull 0f9
      // 0d6: lload 16
      // 0d8: bipush 1
      // 0d9: anewarray 4
      // 0dc: dup_x2
      // 0dd: dup_x2
      // 0de: pop
      // 0df: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0e2: bipush 0
      // 0e3: swap
      // 0e4: aastore
      // 0e5: invokevirtual a/C0l.z ([Ljava/lang/Object;)Z
      // 0e8: goto 0f5
      // 0eb: ldc2_w 5144254464382077547
      // 0ee: lload 3
      // 0ef: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f4: athrow
      // 0f5: ifeq 123
      // 0f8: aload 0
      // 0f9: getfield a/C0l.c La/CEd;
      // 0fc: aload 22
      // 0fe: ifnonnull 155
      // 101: lload 18
      // 103: bipush 1
      // 104: anewarray 4
      // 107: dup_x2
      // 108: dup_x2
      // 109: pop
      // 10a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 10d: bipush 0
      // 10e: swap
      // 10f: aastore
      // 110: invokevirtual a/CEd.n ([Ljava/lang/Object;)Z
      // 113: ifne 124
      // 116: goto 123
      // 119: ldc2_w 5144254464382077547
      // 11c: lload 3
      // 11d: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 122: athrow
      // 123: return
      // 124: aload 0
      // 125: lload 3
      // 126: ldc2_w 1058934167210032257
      // 129: lcmp
      // 12a: ifgt 145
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
      // 13c: invokevirtual a/C0l.u ([Ljava/lang/Object;)V
      // 13f: aload 22
      // 141: ifnonnull 1c1
      // 144: aload 0
      // 145: getfield a/C0l.c La/CEd;
      // 148: goto 155
      // 14b: ldc2_w 5144254464382077547
      // 14e: lload 3
      // 14f: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 154: athrow
      // 155: iload 7
      // 157: i2s
      // 158: iload 8
      // 15a: iload 9
      // 15c: bipush 3
      // 15d: anewarray 4
      // 160: dup_x1
      // 161: swap
      // 162: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 165: bipush 2
      // 166: swap
      // 167: aastore
      // 168: dup_x1
      // 169: swap
      // 16a: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 16d: bipush 1
      // 16e: swap
      // 16f: aastore
      // 170: dup_x1
      // 171: swap
      // 172: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 175: bipush 0
      // 176: swap
      // 177: aastore
      // 178: invokevirtual a/CEd.L ([Ljava/lang/Object;)Z
      // 17b: ifne 17f
      // 17e: return
      // 17f: aload 0
      // 180: lload 20
      // 182: bipush 1
      // 183: anewarray 4
      // 186: dup_x2
      // 187: dup_x2
      // 188: pop
      // 189: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 18c: bipush 0
      // 18d: swap
      // 18e: aastore
      // 18f: invokevirtual a/C0l.J ([Ljava/lang/Object;)V
      // 192: aload 0
      // 193: getfield a/C0l.r Ljava/lang/Runnable;
      // 196: invokestatic a/CF.P (Ljava/lang/Runnable;)V
      // 199: aload 0
      // 19a: aload 0
      // 19b: getfield a/C0l.c La/CEd;
      // 19e: aload 0
      // 19f: getfield a/C0l.I La/oy;
      // 1a2: invokevirtual a/oy.getColorTextureView ()Lcom/mojang/blaze3d/textures/GpuTextureView;
      // 1a5: lload 14
      // 1a7: dup2_x1
      // 1a8: pop2
      // 1a9: bipush 2
      // 1aa: anewarray 4
      // 1ad: dup_x1
      // 1ae: swap
      // 1af: bipush 1
      // 1b0: swap
      // 1b1: aastore
      // 1b2: dup_x2
      // 1b3: dup_x2
      // 1b4: pop
      // 1b5: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1b8: bipush 0
      // 1b9: swap
      // 1ba: aastore
      // 1bb: invokevirtual a/CEd.r ([Ljava/lang/Object;)Z
      // 1be: putfield a/C0l.v Z
      // 1c1: goto 1e0
      // 1c4: astore 23
      // 1c6: aload 0
      // 1c7: aload 23
      // 1c9: lload 12
      // 1cb: bipush 2
      // 1cc: anewarray 4
      // 1cf: dup_x2
      // 1d0: dup_x2
      // 1d1: pop
      // 1d2: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1d5: bipush 1
      // 1d6: swap
      // 1d7: aastore
      // 1d8: dup_x1
      // 1d9: swap
      // 1da: bipush 0
      // 1db: swap
      // 1dc: aastore
      // 1dd: invokevirtual a/C0l.f ([Ljava/lang/Object;)V
      // 1e0: return
      // try (135 -> 150): 151 java/lang/RuntimeException
      // try (98 -> 128): 129 java/lang/RuntimeException
      // try (79 -> 92): 93 java/lang/RuntimeException
      // try (72 -> 86): 87 java/lang/RuntimeException
      // try (69 -> 74): 75 java/lang/RuntimeException
      // try (98 -> 155): 249 java/lang/RuntimeException
      // try (156 -> 176): 177 java/lang/RuntimeException
      // try (156 -> 207): 249 java/lang/RuntimeException
      // try (208 -> 248): 249 java/lang/RuntimeException
   }

   private void Y(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 1
      // 003: aaload
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 3
      // 00b: dup
      // 00c: bipush 0
      // 00d: aaload
      // 00e: checkcast com/mojang/blaze3d/systems/GpuSurface
      // 011: astore 2
      // 012: pop
      // 013: getstatic a/C0l.a J
      // 016: lload 3
      // 017: lxor
      // 018: lstore 3
      // 019: lload 3
      // 01a: dup2
      // 01b: ldc2_w 53395990806076
      // 01e: lxor
      // 01f: lstore 5
      // 021: dup2
      // 022: ldc2_w 74215191835463
      // 025: lxor
      // 026: lstore 7
      // 028: dup2
      // 029: ldc2_w 133678695809541
      // 02c: lxor
      // 02d: lstore 9
      // 02f: pop2
      // 030: ldc2_w -989430277642358081
      // 033: lload 3
      // 034: invokedynamic Y (JJ)Ljava/lang/String; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 039: astore 11
      // 03b: aload 0
      // 03c: aload 11
      // 03e: ifnonnull 075
      // 041: getfield a/C0l.j Z
      // 044: ifeq 067
      // 047: goto 054
      // 04a: ldc2_w -989596859459256501
      // 04d: lload 3
      // 04e: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 053: athrow
      // 054: invokestatic com/mojang/blaze3d/systems/RenderSystem.tryGetDevice ()Lcom/mojang/blaze3d/systems/GpuDevice;
      // 057: ifnonnull 08e
      // 05a: goto 067
      // 05d: ldc2_w -989596859459256501
      // 060: lload 3
      // 061: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 066: athrow
      // 067: aload 0
      // 068: goto 075
      // 06b: ldc2_w -989596859459256501
      // 06e: lload 3
      // 06f: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 074: athrow
      // 075: aload 2
      // 076: lload 7
      // 078: bipush 2
      // 079: anewarray 4
      // 07c: dup_x2
      // 07d: dup_x2
      // 07e: pop
      // 07f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 082: bipush 1
      // 083: swap
      // 084: aastore
      // 085: dup_x1
      // 086: swap
      // 087: bipush 0
      // 088: swap
      // 089: aastore
      // 08a: invokevirtual a/C0l.M ([Ljava/lang/Object;)V
      // 08d: return
      // 08e: aload 0
      // 08f: aload 11
      // 091: ifnonnull 0f4
      // 094: getfield a/C0l.v Z
      // 097: ifne 0cb
      // 09a: goto 0a7
      // 09d: ldc2_w -989596859459256501
      // 0a0: lload 3
      // 0a1: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a6: athrow
      // 0a7: aload 0
      // 0a8: aload 2
      // 0a9: lload 7
      // 0ab: bipush 2
      // 0ac: anewarray 4
      // 0af: dup_x2
      // 0b0: dup_x2
      // 0b1: pop
      // 0b2: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0b5: bipush 1
      // 0b6: swap
      // 0b7: aastore
      // 0b8: dup_x1
      // 0b9: swap
      // 0ba: bipush 0
      // 0bb: swap
      // 0bc: aastore
      // 0bd: invokevirtual a/C0l.M ([Ljava/lang/Object;)V
      // 0c0: return
      // 0c1: ldc2_w -989596859459256501
      // 0c4: lload 3
      // 0c5: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ca: athrow
      // 0cb: aload 0
      // 0cc: getfield a/C0l.c La/CEd;
      // 0cf: aload 2
      // 0d0: aload 0
      // 0d1: getfield a/C0l.I La/oy;
      // 0d4: invokevirtual a/oy.getColorTextureView ()Lcom/mojang/blaze3d/textures/GpuTextureView;
      // 0d7: lload 9
      // 0d9: bipush 3
      // 0da: anewarray 4
      // 0dd: dup_x2
      // 0de: dup_x2
      // 0df: pop
      // 0e0: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0e3: bipush 2
      // 0e4: swap
      // 0e5: aastore
      // 0e6: dup_x1
      // 0e7: swap
      // 0e8: bipush 1
      // 0e9: swap
      // 0ea: aastore
      // 0eb: dup_x1
      // 0ec: swap
      // 0ed: bipush 0
      // 0ee: swap
      // 0ef: aastore
      // 0f0: invokevirtual a/CEd.k ([Ljava/lang/Object;)V
      // 0f3: aload 0
      // 0f4: sipush 16714
      // 0f7: ldc2_w 396721887874682702
      // 0fa: lload 3
      // 0fb: lxor
      // 0fc: invokedynamic d (IJ)I bsm=a/C0l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 101: putfield a/C0l.v Z
      // 104: goto 14d
      // 107: astore 12
      // 109: aload 0
      // 10a: aload 12
      // 10c: lload 5
      // 10e: bipush 2
      // 10f: anewarray 4
      // 112: dup_x2
      // 113: dup_x2
      // 114: pop
      // 115: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 118: bipush 1
      // 119: swap
      // 11a: aastore
      // 11b: dup_x1
      // 11c: swap
      // 11d: bipush 0
      // 11e: swap
      // 11f: aastore
      // 120: invokevirtual a/C0l.f ([Ljava/lang/Object;)V
      // 123: aload 0
      // 124: sipush 16714
      // 127: ldc2_w 396721887874682702
      // 12a: lload 3
      // 12b: lxor
      // 12c: invokedynamic d (IJ)I bsm=a/C0l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 131: putfield a/C0l.v Z
      // 134: goto 14d
      // 137: astore 13
      // 139: aload 0
      // 13a: sipush 16714
      // 13d: ldc2_w 396721887874682702
      // 140: lload 3
      // 141: lxor
      // 142: invokedynamic d (IJ)I bsm=a/C0l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 147: putfield a/C0l.v Z
      // 14a: aload 13
      // 14c: athrow
      // 14d: return
      // try (79 -> 105): 105 java/lang/RuntimeException
      // try (76 -> 81): 82 java/lang/RuntimeException
      // try (45 -> 53): 54 java/lang/RuntimeException
      // try (38 -> 47): 48 java/lang/RuntimeException
      // try (35 -> 40): 41 java/lang/RuntimeException
      // try (109 -> 136): 144 java/lang/RuntimeException
      // try (109 -> 136): 171 null
      // try (144 -> 163): 171 null
   }

   private void M(Object[] param1) {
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
      // 0a: lstore 2
      // 0b: dup
      // 0c: bipush 0
      // 0d: aaload
      // 0e: checkcast com/mojang/blaze3d/systems/GpuSurface
      // 11: astore 4
      // 13: pop
      // 14: getstatic a/C0l.a J
      // 17: lload 2
      // 18: lxor
      // 19: lstore 2
      // 1a: lload 2
      // 1b: dup2
      // 1c: ldc2_w 68575216003540
      // 1f: lxor
      // 20: lstore 5
      // 22: pop2
      // 23: ldc2_w 2001225777620949822
      // 26: lload 2
      // 27: invokedynamic Y (JJ)Ljava/lang/String; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c: astore 7
      // 2e: aload 0
      // 2f: aload 7
      // 31: ifnonnull 6c
      // 34: getfield a/C0l.c La/CEd;
      // 37: ifnonnull 5e
      // 3a: goto 47
      // 3d: ldc2_w 2001041602276579018
      // 40: lload 2
      // 41: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46: athrow
      // 47: aload 4
      // 49: invokevirtual com/mojang/blaze3d/systems/GpuSurface.present ()V
      // 4c: aload 7
      // 4e: ifnull 88
      // 51: goto 5e
      // 54: ldc2_w 2001041602276579018
      // 57: lload 2
      // 58: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5d: athrow
      // 5e: aload 0
      // 5f: goto 6c
      // 62: ldc2_w 2001041602276579018
      // 65: lload 2
      // 66: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6b: athrow
      // 6c: getfield a/C0l.c La/CEd;
      // 6f: lload 5
      // 71: aload 4
      // 73: bipush 2
      // 74: anewarray 4
      // 77: dup_x1
      // 78: swap
      // 79: bipush 1
      // 7a: swap
      // 7b: aastore
      // 7c: dup_x2
      // 7d: dup_x2
      // 7e: pop
      // 7f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 82: bipush 0
      // 83: swap
      // 84: aastore
      // 85: invokevirtual a/CEd.o ([Ljava/lang/Object;)V
      // 88: return
      // try (27 -> 32): 33 java/lang/RuntimeException
      // try (30 -> 41): 42 java/lang/RuntimeException
      // try (37 -> 47): 48 java/lang/RuntimeException
   }

   private void z(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 2
      // 003: aaload
      // 004: checkcast java/lang/Runnable
      // 007: astore 4
      // 009: dup
      // 00a: bipush 1
      // 00b: aaload
      // 00c: checkcast java/lang/Long
      // 00f: invokevirtual java/lang/Long.longValue ()J
      // 012: lstore 2
      // 013: dup
      // 014: bipush 0
      // 015: aaload
      // 016: checkcast a/CuM
      // 019: astore 5
      // 01b: pop
      // 01c: getstatic a/C0l.a J
      // 01f: lload 2
      // 020: lxor
      // 021: lstore 2
      // 022: lload 2
      // 023: dup2
      // 024: ldc2_w 115188487072436
      // 027: lxor
      // 028: lstore 6
      // 02a: dup2
      // 02b: ldc2_w 1009379063665
      // 02e: lxor
      // 02f: lstore 8
      // 031: dup2
      // 032: ldc2_w 91206892222531
      // 035: lxor
      // 036: lstore 10
      // 038: dup2
      // 039: ldc2_w 49261771903932
      // 03c: lxor
      // 03d: lstore 12
      // 03f: dup2
      // 040: ldc2_w 47186715047277
      // 043: lxor
      // 044: lstore 14
      // 046: dup2
      // 047: ldc2_w 36759550191166
      // 04a: lxor
      // 04b: lstore 16
      // 04d: pop2
      // 04e: ldc2_w -847886173939075904
      // 051: lload 2
      // 052: invokedynamic Y (JJ)Ljava/lang/String; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 057: astore 18
      // 059: aload 0
      // 05a: aload 18
      // 05c: ifnonnull 085
      // 05f: getfield a/C0l.j Z
      // 062: ifne 084
      // 065: goto 072
      // 068: ldc2_w -847982375400916684
      // 06b: lload 2
      // 06c: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 071: athrow
      // 072: aload 4
      // 074: invokeinterface java/lang/Runnable.run ()V 1
      // 079: return
      // 07a: ldc2_w -847982375400916684
      // 07d: lload 2
      // 07e: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 083: athrow
      // 084: aload 0
      // 085: aload 18
      // 087: ifnonnull 0ea
      // 08a: lload 12
      // 08c: bipush 1
      // 08d: anewarray 4
      // 090: dup_x2
      // 091: dup_x2
      // 092: pop
      // 093: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 096: bipush 0
      // 097: swap
      // 098: aastore
      // 099: invokevirtual a/C0l.Z ([Ljava/lang/Object;)Z
      // 09c: ifeq 0e4
      // 09f: goto 0ac
      // 0a2: ldc2_w -847982375400916684
      // 0a5: lload 2
      // 0a6: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ab: athrow
      // 0ac: aload 5
      // 0ae: lload 2
      // 0af: lconst_0
      // 0b0: lcmp
      // 0b1: ifle 0ea
      // 0b4: aload 18
      // 0b6: ifnonnull 0ea
      // 0b9: goto 0c6
      // 0bc: ldc2_w -847982375400916684
      // 0bf: lload 2
      // 0c0: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c5: athrow
      // 0c6: getstatic a/CuM.I La/CuM;
      // 0c9: if_acmpeq 0e4
      // 0cc: goto 0d9
      // 0cf: ldc2_w -847982375400916684
      // 0d2: lload 2
      // 0d3: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d8: athrow
      // 0d9: return
      // 0da: ldc2_w -847982375400916684
      // 0dd: lload 2
      // 0de: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e3: athrow
      // 0e4: getstatic a/C0l.L Ljava/lang/ThreadLocal;
      // 0e7: invokevirtual java/lang/ThreadLocal.get ()Ljava/lang/Object;
      // 0ea: ifnull 0ff
      // 0ed: aload 4
      // 0ef: invokeinterface java/lang/Runnable.run ()V 1
      // 0f4: return
      // 0f5: ldc2_w -847982375400916684
      // 0f8: lload 2
      // 0f9: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fe: athrow
      // 0ff: aload 0
      // 100: lload 6
      // 102: bipush 1
      // 103: anewarray 4
      // 106: dup_x2
      // 107: dup_x2
      // 108: pop
      // 109: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 10c: bipush 0
      // 10d: swap
      // 10e: aastore
      // 10f: invokevirtual a/C0l.u ([Ljava/lang/Object;)V
      // 112: aload 0
      // 113: aload 5
      // 115: lload 16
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
      // 129: invokevirtual a/C0l.N ([Ljava/lang/Object;)La/oy;
      // 12c: astore 19
      // 12e: aload 19
      // 130: ldc2_w 7861394762967776493
      // 133: lload 2
      // 134: lcmp
      // 135: iflt 14f
      // 138: aload 18
      // 13a: ifnonnull 14f
      // 13d: ifnull 167
      // 140: goto 14d
      // 143: ldc2_w -847982375400916684
      // 146: lload 2
      // 147: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14c: athrow
      // 14d: aload 19
      // 14f: aload 18
      // 151: ifnonnull 189
      // 154: invokevirtual a/oy.getColorTexture ()Lcom/mojang/blaze3d/textures/GpuTexture;
      // 157: ifnonnull 180
      // 15a: goto 167
      // 15d: ldc2_w -847982375400916684
      // 160: lload 2
      // 161: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 166: athrow
      // 167: new java/lang/IllegalStateException
      // 16a: dup
      // 16b: aload 5
      // 16d: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 170: pop
      // 171: aconst_null
      // 172: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 175: athrow
      // 176: ldc2_w -847982375400916684
      // 179: lload 2
      // 17a: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17f: athrow
      // 180: getstatic a/V3.p Lnet/minecraft/client/Minecraft;
      // 183: getfield net/minecraft/client/Minecraft.gameRenderer Lnet/minecraft/client/renderer/GameRenderer;
      // 186: invokevirtual net/minecraft/client/renderer/GameRenderer.mainRenderTarget ()Lcom/mojang/blaze3d/pipeline/RenderTarget;
      // 189: astore 20
      // 18b: aload 5
      // 18d: lconst_0
      // 18e: lload 2
      // 18f: lcmp
      // 190: ifge 1ba
      // 193: aload 18
      // 195: ifnonnull 1ba
      // 198: getstatic a/CuM.O La/CuM;
      // 19b: if_acmpeq 1c0
      // 19e: goto 1ab
      // 1a1: ldc2_w -847982375400916684
      // 1a4: lload 2
      // 1a5: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1aa: athrow
      // 1ab: aload 5
      // 1ad: goto 1ba
      // 1b0: ldc2_w -847982375400916684
      // 1b3: lload 2
      // 1b4: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b9: athrow
      // 1ba: getstatic a/CuM.F La/CuM;
      // 1bd: if_acmpne 1ee
      // 1c0: aload 0
      // 1c1: lload 8
      // 1c3: aload 20
      // 1c5: aload 19
      // 1c7: bipush 3
      // 1c8: anewarray 4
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
      // 1d5: dup_x2
      // 1d6: dup_x2
      // 1d7: pop
      // 1d8: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1db: bipush 0
      // 1dc: swap
      // 1dd: aastore
      // 1de: invokevirtual a/C0l.g ([Ljava/lang/Object;)V
      // 1e1: goto 1ee
      // 1e4: ldc2_w -847982375400916684
      // 1e7: lload 2
      // 1e8: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ed: athrow
      // 1ee: getstatic a/C0l.L Ljava/lang/ThreadLocal;
      // 1f1: new a/CFS
      // 1f4: dup
      // 1f5: aload 5
      // 1f7: aload 20
      // 1f9: bipush 0
      // 1fa: invokespecial a/CFS.<init> (La/CuM;Lcom/mojang/blaze3d/pipeline/RenderTarget;Z)V
      // 1fd: invokevirtual java/lang/ThreadLocal.set (Ljava/lang/Object;)V
      // 200: getstatic a/V3.p Lnet/minecraft/client/Minecraft;
      // 203: getfield net/minecraft/client/Minecraft.gameRenderer Lnet/minecraft/client/renderer/GameRenderer;
      // 206: checkcast net/minecraft/client/renderer/GameRenderer
      // 209: aload 19
      // 20b: putfield net/minecraft/client/renderer/GameRenderer.mainRenderTarget Lcom/mojang/blaze3d/pipeline/RenderTarget;
      // 20e: goto 234
      // 211: astore 21
      // 213: getstatic a/C0l.L Ljava/lang/ThreadLocal;
      // 216: invokevirtual java/lang/ThreadLocal.remove ()V
      // 219: aload 0
      // 21a: aload 21
      // 21c: lload 10
      // 21e: bipush 2
      // 21f: anewarray 4
      // 222: dup_x2
      // 223: dup_x2
      // 224: pop
      // 225: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 228: bipush 1
      // 229: swap
      // 22a: aastore
      // 22b: dup_x1
      // 22c: swap
      // 22d: bipush 0
      // 22e: swap
      // 22f: aastore
      // 230: invokevirtual a/C0l.f ([Ljava/lang/Object;)V
      // 233: return
      // 234: aload 4
      // 236: invokeinterface java/lang/Runnable.run ()V 1
      // 23b: getstatic a/V3.p Lnet/minecraft/client/Minecraft;
      // 23e: getfield net/minecraft/client/Minecraft.gameRenderer Lnet/minecraft/client/renderer/GameRenderer;
      // 241: checkcast net/minecraft/client/renderer/GameRenderer
      // 244: aload 20
      // 246: putfield net/minecraft/client/renderer/GameRenderer.mainRenderTarget Lcom/mojang/blaze3d/pipeline/RenderTarget;
      // 249: aload 19
      // 24b: lload 14
      // 24d: bipush 1
      // 24e: anewarray 4
      // 251: dup_x2
      // 252: dup_x2
      // 253: pop
      // 254: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 257: bipush 0
      // 258: swap
      // 259: aastore
      // 25a: invokevirtual a/oy.e ([Ljava/lang/Object;)V
      // 25d: getstatic a/C0l.L Ljava/lang/ThreadLocal;
      // 260: invokevirtual java/lang/ThreadLocal.remove ()V
      // 263: goto 271
      // 266: astore 22
      // 268: getstatic a/C0l.L Ljava/lang/ThreadLocal;
      // 26b: invokevirtual java/lang/ThreadLocal.remove ()V
      // 26e: aload 22
      // 270: athrow
      // 271: goto 2af
      // 274: astore 23
      // 276: getstatic a/V3.p Lnet/minecraft/client/Minecraft;
      // 279: getfield net/minecraft/client/Minecraft.gameRenderer Lnet/minecraft/client/renderer/GameRenderer;
      // 27c: checkcast net/minecraft/client/renderer/GameRenderer
      // 27f: aload 20
      // 281: putfield net/minecraft/client/renderer/GameRenderer.mainRenderTarget Lcom/mojang/blaze3d/pipeline/RenderTarget;
      // 284: aload 19
      // 286: lload 14
      // 288: bipush 1
      // 289: anewarray 4
      // 28c: dup_x2
      // 28d: dup_x2
      // 28e: pop
      // 28f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 292: bipush 0
      // 293: swap
      // 294: aastore
      // 295: invokevirtual a/oy.e ([Ljava/lang/Object;)V
      // 298: getstatic a/C0l.L Ljava/lang/ThreadLocal;
      // 29b: invokevirtual java/lang/ThreadLocal.remove ()V
      // 29e: goto 2ac
      // 2a1: astore 24
      // 2a3: getstatic a/C0l.L Ljava/lang/ThreadLocal;
      // 2a6: invokevirtual java/lang/ThreadLocal.remove ()V
      // 2a9: aload 24
      // 2ab: athrow
      // 2ac: aload 23
      // 2ae: athrow
      // 2af: return
      // try (213 -> 239): 240 java/lang/RuntimeException
      // try (200 -> 208): 209 java/lang/RuntimeException
      // try (193 -> 202): 203 java/lang/RuntimeException
      // try (170 -> 185): 185 java/lang/RuntimeException
      // try (168 -> 172): 173 java/lang/RuntimeException
      // try (154 -> 162): 163 java/lang/RuntimeException
      // try (115 -> 119): 119 java/lang/RuntimeException
      // try (101 -> 109): 109 java/lang/RuntimeException
      // try (89 -> 103): 104 java/lang/RuntimeException
      // try (72 -> 96): 97 java/lang/RuntimeException
      // try (70 -> 84): 85 java/lang/RuntimeException
      // try (55 -> 65): 65 java/lang/RuntimeException
      // try (52 -> 57): 58 java/lang/RuntimeException
      // try (123 -> 257): 258 java/lang/RuntimeException
      // try (282 -> 299): 302 null
      // try (302 -> 303): 302 null
      // try (280 -> 282): 308 null
      // try (309 -> 326): 329 null
      // try (329 -> 330): 329 null
      // try (308 -> 309): 308 null
   }

   private void A(Object[] param1) {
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
      // 00b: pop
      // 00c: getstatic a/C0l.a J
      // 00f: lload 2
      // 010: lxor
      // 011: lstore 2
      // 012: lload 2
      // 013: dup2
      // 014: ldc2_w 34340249922300
      // 017: lxor
      // 018: lstore 4
      // 01a: dup2
      // 01b: ldc2_w 70521734937338
      // 01e: lxor
      // 01f: lstore 6
      // 021: dup2
      // 022: ldc2_w 101517242298173
      // 025: lxor
      // 026: lstore 8
      // 028: dup2
      // 029: ldc2_w 8538076712561
      // 02c: lxor
      // 02d: lstore 10
      // 02f: pop2
      // 030: ldc2_w -5516430179788573814
      // 033: lload 2
      // 034: invokedynamic Y (JJ)Ljava/lang/String; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 039: astore 12
      // 03b: aload 0
      // 03c: aload 12
      // 03e: ifnonnull 06d
      // 041: getfield a/C0l.c La/CEd;
      // 044: ifnonnull 06c
      // 047: goto 054
      // 04a: ldc2_w -5516527483446362498
      // 04d: lload 2
      // 04e: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 053: athrow
      // 054: aload 0
      // 055: new a/CEd
      // 058: dup
      // 059: invokespecial a/CEd.<init> ()V
      // 05c: putfield a/C0l.c La/CEd;
      // 05f: goto 06c
      // 062: ldc2_w -5516527483446362498
      // 065: lload 2
      // 066: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06b: athrow
      // 06c: aload 0
      // 06d: getfield a/C0l.c La/CEd;
      // 070: lload 8
      // 072: bipush 1
      // 073: anewarray 4
      // 076: dup_x2
      // 077: dup_x2
      // 078: pop
      // 079: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 07c: bipush 0
      // 07d: swap
      // 07e: aastore
      // 07f: invokevirtual a/CEd.l ([Ljava/lang/Object;)Z
      // 082: ifeq 090
      // 085: return
      // 086: ldc2_w -5516527483446362498
      // 089: lload 2
      // 08a: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08f: athrow
      // 090: invokestatic java/lang/System.nanoTime ()J
      // 093: lstore 13
      // 095: lconst_1
      // 096: lload 2
      // 097: lcmp
      // 098: ifge 0a0
      // 09b: aload 12
      // 09d: ifnonnull 11d
      // 0a0: aload 0
      // 0a1: lconst_0
      // 0a2: lload 2
      // 0a3: lcmp
      // 0a4: ifge 108
      // 0a7: getfield a/C0l.t J
      // 0aa: lload 13
      // 0ac: lload 10
      // 0ae: bipush 3
      // 0af: anewarray 4
      // 0b2: dup_x2
      // 0b3: dup_x2
      // 0b4: pop
      // 0b5: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0b8: bipush 2
      // 0b9: swap
      // 0ba: aastore
      // 0bb: dup_x2
      // 0bc: dup_x2
      // 0bd: pop
      // 0be: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0c1: bipush 1
      // 0c2: swap
      // 0c3: aastore
      // 0c4: dup_x2
      // 0c5: dup_x2
      // 0c6: pop
      // 0c7: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0ca: bipush 0
      // 0cb: swap
      // 0cc: aastore
      // 0cd: invokestatic a/C0l.V ([Ljava/lang/Object;)Z
      // 0d0: ifeq 0eb
      // 0d3: goto 0e0
      // 0d6: ldc2_w -5516527483446362498
      // 0d9: lload 2
      // 0da: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0df: athrow
      // 0e0: return
      // 0e1: ldc2_w -5516527483446362498
      // 0e4: lload 2
      // 0e5: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ea: athrow
      // 0eb: aload 0
      // 0ec: lload 13
      // 0ee: putfield a/C0l.t J
      // 0f1: aload 0
      // 0f2: getfield a/C0l.c La/CEd;
      // 0f5: lload 4
      // 0f7: bipush 1
      // 0f8: anewarray 4
      // 0fb: dup_x2
      // 0fc: dup_x2
      // 0fd: pop
      // 0fe: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 101: bipush 0
      // 102: swap
      // 103: aastore
      // 104: invokevirtual a/CEd.x ([Ljava/lang/Object;)V
      // 107: aload 0
      // 108: getfield a/C0l.c La/CEd;
      // 10b: lload 6
      // 10d: bipush 1
      // 10e: anewarray 4
      // 111: dup_x2
      // 112: dup_x2
      // 113: pop
      // 114: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 117: bipush 0
      // 118: swap
      // 119: aastore
      // 11a: invokevirtual a/CEd.F ([Ljava/lang/Object;)V
      // 11d: return
      // try (34 -> 39): 40 java/lang/RuntimeException
      // try (37 -> 49): 50 java/lang/RuntimeException
      // try (55 -> 69): 69 java/lang/RuntimeException
      // try (79 -> 114): 115 java/lang/RuntimeException
      // try (81 -> 120): 120 java/lang/RuntimeException
   }

   static boolean V(Object[] param0) {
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
      // 0c: bipush 2
      // 0d: aaload
      // 0e: checkcast java/lang/Long
      // 11: invokevirtual java/lang/Long.longValue ()J
      // 14: lstore 5
      // 16: dup
      // 17: bipush 1
      // 18: aaload
      // 19: checkcast java/lang/Long
      // 1c: invokevirtual java/lang/Long.longValue ()J
      // 1f: lstore 3
      // 20: pop
      // 21: getstatic a/C0l.a J
      // 24: lload 5
      // 26: lxor
      // 27: lstore 5
      // 29: ldc2_w -6357137515048589507
      // 2c: lload 5
      // 2e: invokedynamic Y (JJ)Ljava/lang/String; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33: astore 7
      // 35: lload 1
      // 36: lconst_0
      // 37: aload 7
      // 39: ifnonnull 6d
      // 3c: lcmp
      // 3d: ifeq 88
      // 40: goto 4e
      // 43: ldc2_w -6357392048937309495
      // 46: lload 5
      // 48: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d: athrow
      // 4e: lload 3
      // 4f: lload 1
      // 50: lsub
      // 51: sipush 15802
      // 54: ldc2_w 3359949193004138075
      // 57: lload 5
      // 59: lxor
      // 5a: invokedynamic i (IJ)J bsm=a/C0l.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f: goto 6d
      // 62: ldc2_w -6357392048937309495
      // 65: lload 5
      // 67: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6c: athrow
      // 6d: lcmp
      // 6e: aload 7
      // 70: ifnonnull 85
      // 73: ifge 88
      // 76: goto 84
      // 79: ldc2_w -6357392048937309495
      // 7c: lload 5
      // 7e: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 83: athrow
      // 84: bipush 1
      // 85: goto 89
      // 88: bipush 0
      // 89: ireturn
      // try (28 -> 34): 35 java/lang/RuntimeException
      // try (32 -> 47): 48 java/lang/RuntimeException
      // try (52 -> 56): 57 java/lang/RuntimeException
   }

   private void u(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      long var4 = var2 ^ 19202972048848L;
      this.u.J(new Object[]{var4});
      this.n.J(new Object[]{var4});
      this.o.J(new Object[]{var4});
      this.C.J(new Object[]{var4});
   }

   private void J(Object[] param1) {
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
      // 0c: getstatic a/C0l.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: lload 2
      // 13: dup2
      // 14: ldc2_w 7679162344695
      // 17: lxor
      // 18: lstore 4
      // 1a: dup2
      // 1b: ldc2_w 12926141904855
      // 1e: lxor
      // 1f: lstore 6
      // 21: pop2
      // 22: ldc2_w 2264933316854914965
      // 25: lload 2
      // 26: invokedynamic Y (JJ)Ljava/lang/String; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b: astore 8
      // 2d: aload 0
      // 2e: aload 8
      // 30: ifnonnull 81
      // 33: getfield a/C0l.I La/oy;
      // 36: ifnonnull 73
      // 39: goto 46
      // 3c: ldc2_w 2264818409938047585
      // 3f: lload 2
      // 40: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45: athrow
      // 46: aload 0
      // 47: new a/oy
      // 4a: dup
      // 4b: lload 6
      // 4d: sipush 30719
      // 50: ldc2_w 3782134251660144229
      // 53: lload 2
      // 54: lxor
      // 55: invokedynamic g (IJ)Ljava/lang/String; bsm=a/C0l.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a: bipush 0
      // 5b: invokespecial a/oy.<init> (JLjava/lang/String;Z)V
      // 5e: putfield a/C0l.I La/oy;
      // 61: aload 8
      // 63: ifnull 96
      // 66: goto 73
      // 69: ldc2_w 2264818409938047585
      // 6c: lload 2
      // 6d: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 72: athrow
      // 73: aload 0
      // 74: goto 81
      // 77: ldc2_w 2264818409938047585
      // 7a: lload 2
      // 7b: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 80: athrow
      // 81: getfield a/C0l.I La/oy;
      // 84: lload 4
      // 86: bipush 1
      // 87: anewarray 4
      // 8a: dup_x2
      // 8b: dup_x2
      // 8c: pop
      // 8d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 90: bipush 0
      // 91: swap
      // 92: aastore
      // 93: invokevirtual a/oy.n ([Ljava/lang/Object;)V
      // 96: return
      // try (26 -> 31): 32 java/lang/RuntimeException
      // try (29 -> 50): 51 java/lang/RuntimeException
      // try (36 -> 56): 57 java/lang/RuntimeException
   }

   private void b(long param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/C0l.a J
      // 003: lload 1
      // 004: lxor
      // 005: lstore 1
      // 006: lload 1
      // 007: dup2
      // 008: ldc2_w 134225411717471
      // 00b: lxor
      // 00c: lstore 3
      // 00d: pop2
      // 00e: ldc2_w -2965472297128471005
      // 011: lload 1
      // 012: invokedynamic Y (JJ)Ljava/lang/String; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 017: astore 5
      // 019: aload 0
      // 01a: aload 5
      // 01c: ifnonnull 040
      // 01f: getfield a/C0l.N Z
      // 022: ifeq 046
      // 025: goto 032
      // 028: ldc2_w -2965499229961741353
      // 02b: lload 1
      // 02c: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 031: athrow
      // 032: aload 0
      // 033: goto 040
      // 036: ldc2_w -2965499229961741353
      // 039: lload 1
      // 03a: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03f: athrow
      // 040: getfield a/C0l.X La/oy;
      // 043: goto 04f
      // 046: getstatic a/V3.p Lnet/minecraft/client/Minecraft;
      // 049: getfield net/minecraft/client/Minecraft.gameRenderer Lnet/minecraft/client/renderer/GameRenderer;
      // 04c: invokevirtual net/minecraft/client/renderer/GameRenderer.mainRenderTarget ()Lcom/mojang/blaze3d/pipeline/RenderTarget;
      // 04f: astore 6
      // 051: aload 6
      // 053: invokevirtual com/mojang/blaze3d/pipeline/RenderTarget.getColorTexture ()Lcom/mojang/blaze3d/textures/GpuTexture;
      // 056: aload 5
      // 058: ifnonnull 097
      // 05b: ifnull 09a
      // 05e: goto 06b
      // 061: ldc2_w -2965499229961741353
      // 064: lload 1
      // 065: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06a: athrow
      // 06b: aload 0
      // 06c: lconst_0
      // 06d: lload 1
      // 06e: lcmp
      // 06f: ifgt 0cc
      // 072: aload 5
      // 074: ifnonnull 0cc
      // 077: goto 084
      // 07a: ldc2_w -2965499229961741353
      // 07d: lload 1
      // 07e: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 083: athrow
      // 084: getfield a/C0l.I La/oy;
      // 087: invokevirtual a/oy.getColorTexture ()Lcom/mojang/blaze3d/textures/GpuTexture;
      // 08a: goto 097
      // 08d: ldc2_w -2965499229961741353
      // 090: lload 1
      // 091: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 096: athrow
      // 097: ifnonnull 09b
      // 09a: return
      // 09b: aload 0
      // 09c: lload 1
      // 09d: lconst_0
      // 09e: lcmp
      // 09f: iflt 0bf
      // 0a2: aload 5
      // 0a4: ifnonnull 12c
      // 0a7: aload 6
      // 0a9: aload 0
      // 0aa: getfield a/C0l.I La/oy;
      // 0ad: bipush 2
      // 0ae: anewarray 4
      // 0b1: dup_x1
      // 0b2: swap
      // 0b3: bipush 1
      // 0b4: swap
      // 0b5: aastore
      // 0b6: dup_x1
      // 0b7: swap
      // 0b8: bipush 0
      // 0b9: swap
      // 0ba: aastore
      // 0bb: invokevirtual a/C0l.p ([Ljava/lang/Object;)V
      // 0be: aload 0
      // 0bf: goto 0cc
      // 0c2: ldc2_w -2965499229961741353
      // 0c5: lload 1
      // 0c6: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cb: athrow
      // 0cc: getfield a/C0l.N Z
      // 0cf: ifne 105
      // 0d2: aload 0
      // 0d3: aload 0
      // 0d4: getfield a/C0l.I La/oy;
      // 0d7: aload 0
      // 0d8: getfield a/C0l.u La/CEk;
      // 0db: lload 3
      // 0dc: dup2_x1
      // 0dd: pop2
      // 0de: bipush 3
      // 0df: anewarray 4
      // 0e2: dup_x1
      // 0e3: swap
      // 0e4: bipush 2
      // 0e5: swap
      // 0e6: aastore
      // 0e7: dup_x2
      // 0e8: dup_x2
      // 0e9: pop
      // 0ea: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0ed: bipush 1
      // 0ee: swap
      // 0ef: aastore
      // 0f0: dup_x1
      // 0f1: swap
      // 0f2: bipush 0
      // 0f3: swap
      // 0f4: aastore
      // 0f5: invokevirtual a/C0l.c ([Ljava/lang/Object;)V
      // 0f8: goto 105
      // 0fb: ldc2_w -2965499229961741353
      // 0fe: lload 1
      // 0ff: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 104: athrow
      // 105: aload 0
      // 106: aload 0
      // 107: getfield a/C0l.I La/oy;
      // 10a: aload 0
      // 10b: getfield a/C0l.n La/CEk;
      // 10e: lload 3
      // 10f: dup2_x1
      // 110: pop2
      // 111: bipush 3
      // 112: anewarray 4
      // 115: dup_x1
      // 116: swap
      // 117: bipush 2
      // 118: swap
      // 119: aastore
      // 11a: dup_x2
      // 11b: dup_x2
      // 11c: pop
      // 11d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 120: bipush 1
      // 121: swap
      // 122: aastore
      // 123: dup_x1
      // 124: swap
      // 125: bipush 0
      // 126: swap
      // 127: aastore
      // 128: invokevirtual a/C0l.c ([Ljava/lang/Object;)V
      // 12b: aload 0
      // 12c: aload 0
      // 12d: getfield a/C0l.I La/oy;
      // 130: aload 0
      // 131: getfield a/C0l.o La/CEk;
      // 134: lload 3
      // 135: dup2_x1
      // 136: pop2
      // 137: bipush 3
      // 138: anewarray 4
      // 13b: dup_x1
      // 13c: swap
      // 13d: bipush 2
      // 13e: swap
      // 13f: aastore
      // 140: dup_x2
      // 141: dup_x2
      // 142: pop
      // 143: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 146: bipush 1
      // 147: swap
      // 148: aastore
      // 149: dup_x1
      // 14a: swap
      // 14b: bipush 0
      // 14c: swap
      // 14d: aastore
      // 14e: invokevirtual a/C0l.c ([Ljava/lang/Object;)V
      // 151: return
      // try (14 -> 19): 20 java/lang/RuntimeException
      // try (17 -> 25): 26 java/lang/RuntimeException
      // try (36 -> 41): 42 java/lang/RuntimeException
      // try (40 -> 53): 54 java/lang/RuntimeException
      // try (46 -> 60): 61 java/lang/RuntimeException
      // try (67 -> 91): 92 java/lang/RuntimeException
      // try (96 -> 126): 127 java/lang/RuntimeException
   }

   private void c(Object[] var1) {
      RenderTarget var5 = (RenderTarget)var1[0];
      long var2 = (Long)var1[1];
      CEk var4 = (CEk)var1[2];
      var2 = a ^ var2;
      long var6 = var2 ^ 131717647384814L;
      this.b(new Object[]{var5, var6, QD.J(n_.h), var4.L(new Object[0])});
      this.b(new Object[]{var5, var6, QD.J(n_.R), var4.Q(new Object[0])});
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   private void b(Object[] var1) {
      long var2 = (Long)var1[1];
      oy var5 = (oy)var1[3];
      RenderTarget var4 = (RenderTarget)var1[0];
      RenderPipeline var6 = (RenderPipeline)var1[2];
      var2 = a ^ var2;
      long var7 = var2 ^ 85732779231834L;
      String var9 = d<"Y">(-5806956929283772526L, var2);

      label31: {
         label30: {
            oy var10000;
            label29: {
               try {
                  var10000 = var5;
                  if (var9 != null) {
                     break label29;
                  }

                  if (var5 == null) {
                     break label30;
                  }
               } catch (RuntimeException var12) {
                  throw d<"Y">(var12, -5807000354993806746L, var2);
               }

               var10000 = var5;
            }

            try {
               if (var10000.K(new Object[0])) {
                  break label31;
               }
            } catch (RuntimeException var11) {
               throw d<"Y">(var11, -5807000354993806746L, var2);
            }
         }

         try {
            return;
         } catch (RuntimeException var10) {
            throw d<"Y">(var10, -5807000354993806746L, var2);
         }
      }

      this.o(new Object[]{var7, var4, var6, var5});
   }

   private void o(Object[] param1) {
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
      // 0a: lstore 4
      // 0c: dup
      // 0d: bipush 1
      // 0e: aaload
      // 0f: checkcast com/mojang/blaze3d/pipeline/RenderTarget
      // 12: astore 2
      // 13: dup
      // 14: bipush 2
      // 15: aaload
      // 16: checkcast com/mojang/blaze3d/pipeline/RenderPipeline
      // 19: astore 6
      // 1b: dup
      // 1c: bipush 3
      // 1d: aaload
      // 1e: checkcast com/mojang/blaze3d/pipeline/RenderTarget
      // 21: astore 3
      // 22: pop
      // 23: getstatic a/C0l.a J
      // 26: lload 4
      // 28: lxor
      // 29: lstore 4
      // 2b: lload 4
      // 2d: dup2
      // 2e: ldc2_w 80106929186975
      // 31: lxor
      // 32: lstore 7
      // 34: pop2
      // 35: ldc2_w 4608760959481986830
      // 38: lload 4
      // 3a: invokedynamic Y (JJ)Ljava/lang/String; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f: astore 9
      // 41: aload 6
      // 43: ifnull 7b
      // 46: aload 3
      // 47: lload 4
      // 49: ldc2_w -5091589215765323666
      // 4c: lcmp
      // 4d: iflt 75
      // 50: aload 9
      // 52: ifnonnull 75
      // 55: goto 63
      // 58: ldc2_w 4608716432918082298
      // 5b: lload 4
      // 5d: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 62: athrow
      // 63: ifnull 7b
      // 66: goto 74
      // 69: ldc2_w 4608716432918082298
      // 6c: lload 4
      // 6e: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 73: athrow
      // 74: aload 3
      // 75: invokevirtual com/mojang/blaze3d/pipeline/RenderTarget.getColorTextureView ()Lcom/mojang/blaze3d/textures/GpuTextureView;
      // 78: ifnonnull 87
      // 7b: return
      // 7c: ldc2_w 4608716432918082298
      // 7f: lload 4
      // 81: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 86: athrow
      // 87: aload 6
      // 89: aload 2
      // 8a: aload 3
      // 8b: lload 7
      // 8d: invokedynamic accept (Lcom/mojang/blaze3d/pipeline/RenderTarget;J)Ljava/util/function/Consumer; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)V, a/C0l.lambda$drawTexture$0 (Lcom/mojang/blaze3d/pipeline/RenderTarget;JLcom/mojang/blaze3d/systems/RenderPass;)V, (Lcom/mojang/blaze3d/systems/RenderPass;)V ]
      // 92: invokestatic a/VI.F (Lcom/mojang/blaze3d/pipeline/RenderPipeline;Lcom/mojang/blaze3d/pipeline/RenderTarget;Ljava/util/function/Consumer;)V
      // 95: return
      // try (37 -> 46): 47 java/lang/RuntimeException
      // try (39 -> 52): 53 java/lang/RuntimeException
      // try (58 -> 61): 61 java/lang/RuntimeException
   }

   private void p(Object[] var1) {
      RenderTarget var2 = (RenderTarget)var1[0];
      ve.U(var2.getColorTexture(), ((RenderTarget)var1[1]).getColorTexture(), 0, 0, 0, 0, 0, var2.width, var2.height);
   }

   private void g(Object[] param1) {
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
      // 0a: lstore 4
      // 0c: dup
      // 0d: bipush 2
      // 0e: aaload
      // 0f: checkcast a/oy
      // 12: astore 2
      // 13: dup
      // 14: bipush 1
      // 15: aaload
      // 16: checkcast com/mojang/blaze3d/pipeline/RenderTarget
      // 19: astore 3
      // 1a: pop
      // 1b: getstatic a/C0l.a J
      // 1e: lload 4
      // 20: lxor
      // 21: lstore 4
      // 23: ldc2_w 6452789422265063799
      // 26: lload 4
      // 28: invokedynamic Y (JJ)Ljava/lang/String; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d: astore 6
      // 2f: aload 3
      // 30: ifnull a1
      // 33: aload 2
      // 34: lconst_1
      // 35: lload 4
      // 37: lcmp
      // 38: ifgt 60
      // 3b: aload 6
      // 3d: ifnonnull 60
      // 40: goto 4e
      // 43: ldc2_w 6452533789201208451
      // 46: lload 4
      // 48: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d: athrow
      // 4e: ifnull a1
      // 51: goto 5f
      // 54: ldc2_w 6452533789201208451
      // 57: lload 4
      // 59: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e: athrow
      // 5f: aload 3
      // 60: invokevirtual com/mojang/blaze3d/pipeline/RenderTarget.getDepthTexture ()Lcom/mojang/blaze3d/textures/GpuTexture;
      // 63: aload 6
      // 65: ifnonnull 9e
      // 68: ifnull a1
      // 6b: goto 79
      // 6e: ldc2_w 6452533789201208451
      // 71: lload 4
      // 73: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 78: athrow
      // 79: aload 2
      // 7a: aload 6
      // 7c: ifnonnull a3
      // 7f: goto 8d
      // 82: ldc2_w 6452533789201208451
      // 85: lload 4
      // 87: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8c: athrow
      // 8d: invokevirtual a/oy.getDepthTexture ()Lcom/mojang/blaze3d/textures/GpuTexture;
      // 90: goto 9e
      // 93: ldc2_w 6452533789201208451
      // 96: lload 4
      // 98: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9d: athrow
      // 9e: ifnonnull a2
      // a1: return
      // a2: aload 3
      // a3: invokevirtual com/mojang/blaze3d/pipeline/RenderTarget.getDepthTexture ()Lcom/mojang/blaze3d/textures/GpuTexture;
      // a6: aload 2
      // a7: invokevirtual a/oy.getDepthTexture ()Lcom/mojang/blaze3d/textures/GpuTexture;
      // aa: bipush 0
      // ab: bipush 0
      // ac: bipush 0
      // ad: bipush 0
      // ae: bipush 0
      // af: aload 3
      // b0: getfield com/mojang/blaze3d/pipeline/RenderTarget.width I
      // b3: aload 2
      // b4: getfield a/oy.width I
      // b7: invokestatic java/lang/Math.min (II)I
      // ba: aload 3
      // bb: getfield com/mojang/blaze3d/pipeline/RenderTarget.height I
      // be: aload 2
      // bf: getfield a/oy.height I
      // c2: invokestatic java/lang/Math.min (II)I
      // c5: invokestatic a/ve.U (Lcom/mojang/blaze3d/textures/GpuTexture;Lcom/mojang/blaze3d/textures/GpuTexture;IIIIIII)V
      // c8: return
      // try (26 -> 35): 36 java/lang/RuntimeException
      // try (28 -> 41): 42 java/lang/RuntimeException
      // try (47 -> 51): 52 java/lang/RuntimeException
      // try (50 -> 59): 60 java/lang/RuntimeException
      // try (56 -> 65): 66 java/lang/RuntimeException
   }

   private oy N(Object[] var1) {
      long var2 = (Long)var1[1];
      CuM var4 = (CuM)var1[0];
      var2 = a ^ var2;
      long var5 = var2 ^ 37749987173787L;
      return this.f(new Object[]{var5, var4}).L(new Object[0]);
   }

   private oy c(Object[] var1) {
      long var3 = (Long)var1[0];
      CuM var2 = (CuM)var1[1];
      var3 = a ^ var3;
      long var5 = var3 ^ 133955017335592L;
      return this.f(new Object[]{var5, var2}).Q(new Object[0]);
   }

   private @Nullable RenderTarget P(Object[] param1) {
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
      // 04: checkcast a/oy
      // 07: astore 4
      // 09: dup
      // 0a: bipush 1
      // 0b: aaload
      // 0c: checkcast java/lang/Long
      // 0f: invokevirtual java/lang/Long.longValue ()J
      // 12: lstore 2
      // 13: pop
      // 14: getstatic a/C0l.a J
      // 17: lload 2
      // 18: lxor
      // 19: lstore 2
      // 1a: ldc2_w 758529904912534141
      // 1d: lload 2
      // 1e: invokedynamic Y (JJ)Ljava/lang/String; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23: astore 5
      // 25: aload 0
      // 26: getfield a/C0l.j Z
      // 29: ifeq a1
      // 2c: aload 4
      // 2e: lload 2
      // 2f: lconst_0
      // 30: lcmp
      // 31: iflt 58
      // 34: aload 5
      // 36: ifnonnull 58
      // 39: goto 46
      // 3c: ldc2_w 758362221504382857
      // 3f: lload 2
      // 40: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45: athrow
      // 46: ifnull a1
      // 49: goto 56
      // 4c: ldc2_w 758362221504382857
      // 4f: lload 2
      // 50: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55: athrow
      // 56: aload 4
      // 58: aload 5
      // 5a: lconst_1
      // 5b: lload 2
      // 5c: lcmp
      // 5d: ifge 8b
      // 60: ifnonnull 89
      // 63: bipush 0
      // 64: anewarray 4
      // 67: invokevirtual a/oy.K ([Ljava/lang/Object;)Z
      // 6a: ifeq a1
      // 6d: goto 7a
      // 70: ldc2_w 758362221504382857
      // 73: lload 2
      // 74: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 79: athrow
      // 7a: aload 4
      // 7c: goto 89
      // 7f: ldc2_w 758362221504382857
      // 82: lload 2
      // 83: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 88: athrow
      // 89: aload 5
      // 8b: ifnonnull af
      // 8e: invokevirtual a/oy.getColorTexture ()Lcom/mojang/blaze3d/textures/GpuTexture;
      // 91: ifnonnull ad
      // 94: goto a1
      // 97: ldc2_w 758362221504382857
      // 9a: lload 2
      // 9b: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a0: athrow
      // a1: aconst_null
      // a2: areturn
      // a3: ldc2_w 758362221504382857
      // a6: lload 2
      // a7: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ac: athrow
      // ad: aload 4
      // af: areturn
      // try (21 -> 31): 32 java/lang/RuntimeException
      // try (24 -> 37): 38 java/lang/RuntimeException
      // try (43 -> 53): 54 java/lang/RuntimeException
      // try (49 -> 59): 60 java/lang/RuntimeException
      // try (64 -> 68): 69 java/lang/RuntimeException
      // try (66 -> 75): 75 java/lang/RuntimeException
   }

   private RenderTarget r(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 2
      // 003: aaload
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 2
      // 00b: dup
      // 00c: bipush 1
      // 00d: aaload
      // 00e: checkcast com/mojang/blaze3d/pipeline/RenderTarget
      // 011: astore 5
      // 013: pop
      // 014: getstatic a/C0l.a J
      // 017: lload 2
      // 018: lxor
      // 019: lstore 2
      // 01a: lload 2
      // 01b: dup2
      // 01c: ldc2_w 15206149991788
      // 01f: lxor
      // 020: lstore 6
      // 022: dup2
      // 023: ldc2_w 131736423987856
      // 026: lxor
      // 027: lstore 8
      // 029: dup2
      // 02a: ldc2_w 43799907037040
      // 02d: lxor
      // 02e: lstore 10
      // 030: dup2
      // 031: ldc2_w 48729783237667
      // 034: lxor
      // 035: lstore 12
      // 037: pop2
      // 038: ldc2_w -1286136980129681699
      // 03b: lload 2
      // 03c: invokedynamic Y (JJ)Ljava/lang/String; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 041: getstatic a/C0l.L Ljava/lang/ThreadLocal;
      // 044: invokevirtual java/lang/ThreadLocal.get ()Ljava/lang/Object;
      // 047: checkcast a/CFS
      // 04a: astore 15
      // 04c: astore 14
      // 04e: aload 15
      // 050: ifnull 06c
      // 053: aload 1
      // 054: bipush 0
      // 055: aaload
      // 056: checkcast com/mojang/blaze3d/pipeline/RenderPipeline
      // 059: invokestatic a/H3.F (Lcom/mojang/blaze3d/pipeline/RenderPipeline;)Z
      // 05c: ifne 079
      // 05f: goto 06c
      // 062: ldc2_w -1286250780824001751
      // 065: lload 2
      // 066: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06b: athrow
      // 06c: aload 5
      // 06e: areturn
      // 06f: ldc2_w -1286250780824001751
      // 072: lload 2
      // 073: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 078: athrow
      // 079: aload 0
      // 07a: aload 15
      // 07c: invokevirtual a/CFS.pz ()La/CuM;
      // 07f: lload 12
      // 081: bipush 2
      // 082: anewarray 4
      // 085: dup_x2
      // 086: dup_x2
      // 087: pop
      // 088: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 08b: bipush 1
      // 08c: swap
      // 08d: aastore
      // 08e: dup_x1
      // 08f: swap
      // 090: bipush 0
      // 091: swap
      // 092: aastore
      // 093: invokevirtual a/C0l.N ([Ljava/lang/Object;)La/oy;
      // 096: astore 16
      // 098: aload 5
      // 09a: aload 14
      // 09c: ifnonnull 0c0
      // 09f: aload 16
      // 0a1: if_acmpeq 0c1
      // 0a4: goto 0b1
      // 0a7: ldc2_w -1286250780824001751
      // 0aa: lload 2
      // 0ab: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b0: athrow
      // 0b1: aload 5
      // 0b3: goto 0c0
      // 0b6: ldc2_w -1286250780824001751
      // 0b9: lload 2
      // 0ba: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bf: athrow
      // 0c0: areturn
      // 0c1: aload 0
      // 0c2: aload 15
      // 0c4: invokevirtual a/CFS.pz ()La/CuM;
      // 0c7: lload 8
      // 0c9: dup2_x1
      // 0ca: pop2
      // 0cb: bipush 2
      // 0cc: anewarray 4
      // 0cf: dup_x1
      // 0d0: swap
      // 0d1: bipush 1
      // 0d2: swap
      // 0d3: aastore
      // 0d4: dup_x2
      // 0d5: dup_x2
      // 0d6: pop
      // 0d7: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0da: bipush 0
      // 0db: swap
      // 0dc: aastore
      // 0dd: invokevirtual a/C0l.c ([Ljava/lang/Object;)La/oy;
      // 0e0: astore 17
      // 0e2: aload 17
      // 0e4: aload 14
      // 0e6: ifnonnull 12f
      // 0e9: ifnull 120
      // 0ec: goto 0f9
      // 0ef: ldc2_w -1286250780824001751
      // 0f2: lload 2
      // 0f3: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f8: athrow
      // 0f9: aload 17
      // 0fb: aload 14
      // 0fd: ifnonnull 12f
      // 100: goto 10d
      // 103: ldc2_w -1286250780824001751
      // 106: lload 2
      // 107: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10c: athrow
      // 10d: invokevirtual a/oy.getColorTexture ()Lcom/mojang/blaze3d/textures/GpuTexture;
      // 110: ifnonnull 130
      // 113: goto 120
      // 116: ldc2_w -1286250780824001751
      // 119: lload 2
      // 11a: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11f: athrow
      // 120: aload 5
      // 122: goto 12f
      // 125: ldc2_w -1286250780824001751
      // 128: lload 2
      // 129: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12e: athrow
      // 12f: areturn
      // 130: aload 15
      // 132: invokevirtual a/CFS.vB ()Z
      // 135: ifne 171
      // 138: aload 0
      // 139: lload 6
      // 13b: aload 16
      // 13d: aload 17
      // 13f: bipush 3
      // 140: anewarray 4
      // 143: dup_x1
      // 144: swap
      // 145: bipush 2
      // 146: swap
      // 147: aastore
      // 148: dup_x1
      // 149: swap
      // 14a: bipush 1
      // 14b: swap
      // 14c: aastore
      // 14d: dup_x2
      // 14e: dup_x2
      // 14f: pop
      // 150: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 153: bipush 0
      // 154: swap
      // 155: aastore
      // 156: invokevirtual a/C0l.g ([Ljava/lang/Object;)V
      // 159: getstatic a/C0l.L Ljava/lang/ThreadLocal;
      // 15c: aload 15
      // 15e: invokevirtual a/CFS.w ()La/CFS;
      // 161: invokevirtual java/lang/ThreadLocal.set (Ljava/lang/Object;)V
      // 164: goto 171
      // 167: ldc2_w -1286250780824001751
      // 16a: lload 2
      // 16b: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 170: athrow
      // 171: aload 17
      // 173: lload 10
      // 175: bipush 1
      // 176: anewarray 4
      // 179: dup_x2
      // 17a: dup_x2
      // 17b: pop
      // 17c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 17f: bipush 0
      // 180: swap
      // 181: aastore
      // 182: invokevirtual a/oy.e ([Ljava/lang/Object;)V
      // 185: aload 17
      // 187: areturn
      // try (43 -> 51): 52 java/lang/RuntimeException
      // try (45 -> 58): 58 java/lang/RuntimeException
      // try (82 -> 87): 88 java/lang/RuntimeException
      // try (85 -> 93): 94 java/lang/RuntimeException
      // try (121 -> 125): 126 java/lang/RuntimeException
      // try (124 -> 133): 134 java/lang/RuntimeException
      // try (130 -> 140): 141 java/lang/RuntimeException
      // try (138 -> 146): 147 java/lang/RuntimeException
      // try (152 -> 183): 184 java/lang/RuntimeException
   }

   private boolean z(Object[] param1) {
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
      // 0c: getstatic a/C0l.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: lload 2
      // 13: dup2
      // 14: ldc2_w 6034350267606
      // 17: lxor
      // 18: lstore 4
      // 1a: pop2
      // 1b: ldc2_w 43605335034986593
      // 1e: lload 2
      // 1f: invokedynamic Y (JJ)Ljava/lang/String; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24: astore 6
      // 26: aload 0
      // 27: aload 6
      // 29: ifnonnull 4d
      // 2c: getfield a/C0l.j Z
      // 2f: ifeq a1
      // 32: goto 3f
      // 35: ldc2_w 43349705729002901
      // 38: lload 2
      // 39: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e: athrow
      // 3f: aload 0
      // 40: goto 4d
      // 43: ldc2_w 43349705729002901
      // 46: lload 2
      // 47: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c: athrow
      // 4d: aload 6
      // 4f: ifnonnull 73
      // 52: getfield a/C0l.c La/CEd;
      // 55: ifnull a1
      // 58: goto 65
      // 5b: ldc2_w 43349705729002901
      // 5e: lload 2
      // 5f: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 64: athrow
      // 65: aload 0
      // 66: goto 73
      // 69: ldc2_w 43349705729002901
      // 6c: lload 2
      // 6d: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 72: athrow
      // 73: getfield a/C0l.c La/CEd;
      // 76: lload 4
      // 78: bipush 1
      // 79: anewarray 4
      // 7c: dup_x2
      // 7d: dup_x2
      // 7e: pop
      // 7f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 82: bipush 0
      // 83: swap
      // 84: aastore
      // 85: invokevirtual a/CEd.l ([Ljava/lang/Object;)Z
      // 88: aload 6
      // 8a: ifnonnull 9e
      // 8d: ifeq a1
      // 90: goto 9d
      // 93: ldc2_w 43349705729002901
      // 96: lload 2
      // 97: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9c: athrow
      // 9d: bipush 1
      // 9e: goto a2
      // a1: bipush 0
      // a2: ireturn
      // try (22 -> 27): 28 java/lang/RuntimeException
      // try (25 -> 33): 34 java/lang/RuntimeException
      // try (38 -> 42): 43 java/lang/RuntimeException
      // try (40 -> 48): 49 java/lang/RuntimeException
      // try (53 -> 68): 69 java/lang/RuntimeException
   }

   private boolean p(Object[] param1) {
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
      // 0c: getstatic a/C0l.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: lload 2
      // 13: dup2
      // 14: ldc2_w 43098286329111
      // 17: lxor
      // 18: lstore 4
      // 1a: dup2
      // 1b: ldc2_w 8849953861836
      // 1e: lxor
      // 1f: lstore 6
      // 21: pop2
      // 22: ldc2_w -6156209604314060181
      // 25: lload 2
      // 26: invokedynamic Y (JJ)Ljava/lang/String; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b: astore 8
      // 2d: aload 0
      // 2e: aload 8
      // 30: ifnonnull 63
      // 33: lload 6
      // 35: bipush 1
      // 36: anewarray 4
      // 39: dup_x2
      // 3a: dup_x2
      // 3b: pop
      // 3c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3f: bipush 0
      // 40: swap
      // 41: aastore
      // 42: invokevirtual a/C0l.z ([Ljava/lang/Object;)Z
      // 45: ifeq 8e
      // 48: goto 55
      // 4b: ldc2_w -6156324506869045345
      // 4e: lload 2
      // 4f: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54: athrow
      // 55: aload 0
      // 56: goto 63
      // 59: ldc2_w -6156324506869045345
      // 5c: lload 2
      // 5d: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 62: athrow
      // 63: lload 4
      // 65: bipush 1
      // 66: anewarray 4
      // 69: dup_x2
      // 6a: dup_x2
      // 6b: pop
      // 6c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 6f: bipush 0
      // 70: swap
      // 71: aastore
      // 72: invokevirtual a/C0l.Z ([Ljava/lang/Object;)Z
      // 75: aload 8
      // 77: ifnonnull 8b
      // 7a: ifne 8e
      // 7d: goto 8a
      // 80: ldc2_w -6156324506869045345
      // 83: lload 2
      // 84: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 89: athrow
      // 8a: bipush 1
      // 8b: goto 8f
      // 8e: bipush 0
      // 8f: ireturn
      // try (26 -> 41): 42 java/lang/RuntimeException
      // try (29 -> 47): 48 java/lang/RuntimeException
      // try (52 -> 66): 67 java/lang/RuntimeException
   }

   private boolean Z(Object[] param1) {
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
      // 0c: getstatic a/C0l.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: ldc2_w 4414026727895186874
      // 15: lload 2
      // 16: invokedynamic Y (JJ)Ljava/lang/String; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: astore 4
      // 1d: aload 0
      // 1e: getfield a/C0l.j Z
      // 21: ifeq b5
      // 24: getstatic a/V3.p Lnet/minecraft/client/Minecraft;
      // 27: lload 2
      // 28: lconst_1
      // 29: lcmp
      // 2a: iflt 65
      // 2d: aload 4
      // 2f: ifnonnull 65
      // 32: goto 3f
      // 35: ldc2_w 4413859060056551502
      // 38: lload 2
      // 39: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e: athrow
      // 3f: getfield net/minecraft/client/Minecraft.gui Lnet/minecraft/client/gui/Gui;
      // 42: invokevirtual net/minecraft/client/gui/Gui.screen ()Lnet/minecraft/client/gui/screens/Screen;
      // 45: ifnull b5
      // 48: goto 55
      // 4b: ldc2_w 4413859060056551502
      // 4e: lload 2
      // 4f: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54: athrow
      // 55: getstatic a/V3.p Lnet/minecraft/client/Minecraft;
      // 58: goto 65
      // 5b: ldc2_w 4413859060056551502
      // 5e: lload 2
      // 5f: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 64: athrow
      // 65: aload 4
      // 67: ifnonnull 93
      // 6a: getfield net/minecraft/client/Minecraft.gui Lnet/minecraft/client/gui/Gui;
      // 6d: invokevirtual net/minecraft/client/gui/Gui.screen ()Lnet/minecraft/client/gui/screens/Screen;
      // 70: instanceof a/Q8
      // 73: ifne b5
      // 76: goto 83
      // 79: ldc2_w 4413859060056551502
      // 7c: lload 2
      // 7d: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 82: athrow
      // 83: getstatic a/V3.p Lnet/minecraft/client/Minecraft;
      // 86: goto 93
      // 89: ldc2_w 4413859060056551502
      // 8c: lload 2
      // 8d: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 92: athrow
      // 93: getfield net/minecraft/client/Minecraft.gui Lnet/minecraft/client/gui/Gui;
      // 96: invokevirtual net/minecraft/client/gui/Gui.screen ()Lnet/minecraft/client/gui/screens/Screen;
      // 99: instanceof net/minecraft/client/gui/screens/ChatScreen
      // 9c: aload 4
      // 9e: ifnonnull b2
      // a1: ifne b5
      // a4: goto b1
      // a7: ldc2_w 4413859060056551502
      // aa: lload 2
      // ab: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b0: athrow
      // b1: bipush 1
      // b2: goto b6
      // b5: bipush 0
      // b6: ireturn
      // try (16 -> 26): 27 java/lang/RuntimeException
      // try (19 -> 34): 35 java/lang/RuntimeException
      // try (31 -> 40): 41 java/lang/RuntimeException
      // try (45 -> 51): 52 java/lang/RuntimeException
      // try (47 -> 57): 58 java/lang/RuntimeException
      // try (62 -> 68): 69 java/lang/RuntimeException
   }

   private synchronized void f(Object[] var1) {
      long var3 = (Long)var1[1];
      var3 = a ^ var3;
      long var5 = var3 ^ 46255322386963L;
      this.j = (boolean)b<"d">(16714, 396630958414916532L ^ var3);
      this.R = (boolean)b<"d">(31289, 7059808804168978630L ^ var3);
      this.B(var5);
      H9.y((Throwable)var1[0]);
   }

   private void I(Object[] param1) {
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
      // 0a: bipush 1
      // 0b: aaload
      // 0c: checkcast java/lang/Long
      // 0f: invokevirtual java/lang/Long.longValue ()J
      // 12: lstore 2
      // 13: pop
      // 14: getstatic a/C0l.a J
      // 17: lload 2
      // 18: lxor
      // 19: lstore 2
      // 1a: ldc2_w 3013443509783996714
      // 1d: lload 2
      // 1e: invokedynamic Y (JJ)Ljava/lang/String; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23: astore 5
      // 25: invokestatic com/mojang/blaze3d/systems/RenderSystem.isOnRenderThread ()Z
      // 28: ifne 3e
      // 2b: invokestatic com/mojang/blaze3d/systems/RenderSystem.tryGetDevice ()Lcom/mojang/blaze3d/systems/GpuDevice;
      // 2e: ifnonnull 57
      // 31: goto 3e
      // 34: ldc2_w 3013205457564820702
      // 37: lload 2
      // 38: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d: athrow
      // 3e: aload 4
      // 40: invokeinterface java/lang/Runnable.run ()V 1
      // 45: aload 5
      // 47: ifnull 69
      // 4a: goto 57
      // 4d: ldc2_w 3013205457564820702
      // 50: lload 2
      // 51: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 56: athrow
      // 57: aload 4
      // 59: invokestatic com/mojang/blaze3d/systems/RenderSystem.queueFencedTask (Ljava/lang/Runnable;)V
      // 5c: goto 69
      // 5f: ldc2_w 3013205457564820702
      // 62: lload 2
      // 63: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 68: athrow
      // 69: return
      // try (21 -> 25): 26 java/lang/RuntimeException
      // try (23 -> 34): 35 java/lang/RuntimeException
      // try (30 -> 41): 42 java/lang/RuntimeException
   }

   private synchronized void m(int param1, long param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: iload 1
      // 01: i2l
      // 02: bipush 32
      // 04: lshl
      // 05: lload 2
      // 06: bipush 32
      // 08: lshl
      // 09: bipush 32
      // 0b: lushr
      // 0c: lor
      // 0d: getstatic a/C0l.a J
      // 10: lxor
      // 11: lstore 4
      // 13: ldc2_w -3479604764946313394
      // 16: lload 4
      // 18: invokedynamic Y (JJ)Ljava/lang/String; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d: astore 6
      // 1f: aload 0
      // 20: aload 6
      // 22: ifnonnull 4f
      // 25: getfield a/C0l.P La/SY;
      // 28: ifnull 53
      // 2b: goto 39
      // 2e: ldc2_w -3479842808039963974
      // 31: lload 4
      // 33: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38: athrow
      // 39: aload 0
      // 3a: getfield a/C0l.P La/SY;
      // 3d: invokevirtual a/SY.b ()V
      // 40: aload 0
      // 41: goto 4f
      // 44: ldc2_w -3479842808039963974
      // 47: lload 4
      // 49: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e: athrow
      // 4f: aconst_null
      // 50: putfield a/C0l.P La/SY;
      // 53: return
      // try (17 -> 22): 23 java/lang/RuntimeException
      // try (20 -> 31): 32 java/lang/RuntimeException
   }

   private synchronized void B(long param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/C0l.a J
      // 003: lload 1
      // 004: lxor
      // 005: lstore 1
      // 006: lload 1
      // 007: dup2
      // 008: ldc2_w 105724597471206
      // 00b: lxor
      // 00c: lstore 3
      // 00d: dup2
      // 00e: ldc2_w 14376515427831
      // 011: lxor
      // 012: lstore 5
      // 014: pop2
      // 015: ldc2_w -2419615086398972272
      // 018: lload 1
      // 019: invokedynamic Y (JJ)Ljava/lang/String; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01e: astore 7
      // 020: aload 0
      // 021: aload 7
      // 023: ifnonnull 0d1
      // 026: getfield a/C0l.c La/CEd;
      // 029: ifnull 060
      // 02c: goto 039
      // 02f: ldc2_w -2419800346490989724
      // 032: lload 1
      // 033: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 038: athrow
      // 039: aload 0
      // 03a: getfield a/C0l.c La/CEd;
      // 03d: lload 3
      // 03e: bipush 1
      // 03f: anewarray 4
      // 042: dup_x2
      // 043: dup_x2
      // 044: pop
      // 045: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 048: bipush 0
      // 049: swap
      // 04a: aastore
      // 04b: invokevirtual a/CEd.x ([Ljava/lang/Object;)V
      // 04e: aload 0
      // 04f: aconst_null
      // 050: putfield a/C0l.c La/CEd;
      // 053: goto 060
      // 056: ldc2_w -2419800346490989724
      // 059: lload 1
      // 05a: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05f: athrow
      // 060: aload 0
      // 061: getfield a/C0l.u La/CEk;
      // 064: lload 5
      // 066: bipush 1
      // 067: anewarray 4
      // 06a: dup_x2
      // 06b: dup_x2
      // 06c: pop
      // 06d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 070: bipush 0
      // 071: swap
      // 072: aastore
      // 073: invokevirtual a/CEk.w ([Ljava/lang/Object;)V
      // 076: aload 0
      // 077: getfield a/C0l.n La/CEk;
      // 07a: lload 5
      // 07c: bipush 1
      // 07d: anewarray 4
      // 080: dup_x2
      // 081: dup_x2
      // 082: pop
      // 083: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 086: bipush 0
      // 087: swap
      // 088: aastore
      // 089: invokevirtual a/CEk.w ([Ljava/lang/Object;)V
      // 08c: aload 0
      // 08d: lload 1
      // 08e: lconst_1
      // 08f: lcmp
      // 090: ifle 0f7
      // 093: aload 7
      // 095: ifnonnull 0f7
      // 098: getfield a/C0l.o La/CEk;
      // 09b: lload 5
      // 09d: bipush 1
      // 09e: anewarray 4
      // 0a1: dup_x2
      // 0a2: dup_x2
      // 0a3: pop
      // 0a4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0a7: bipush 0
      // 0a8: swap
      // 0a9: aastore
      // 0aa: invokevirtual a/CEk.w ([Ljava/lang/Object;)V
      // 0ad: aload 0
      // 0ae: getfield a/C0l.C La/CEk;
      // 0b1: lload 5
      // 0b3: bipush 1
      // 0b4: anewarray 4
      // 0b7: dup_x2
      // 0b8: dup_x2
      // 0b9: pop
      // 0ba: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0bd: bipush 0
      // 0be: swap
      // 0bf: aastore
      // 0c0: invokevirtual a/CEk.w ([Ljava/lang/Object;)V
      // 0c3: aload 0
      // 0c4: goto 0d1
      // 0c7: ldc2_w -2419800346490989724
      // 0ca: lload 1
      // 0cb: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d0: athrow
      // 0d1: getfield a/C0l.I La/oy;
      // 0d4: lconst_1
      // 0d5: lload 1
      // 0d6: lcmp
      // 0d7: ifge 0e1
      // 0da: ifnull 0f6
      // 0dd: aload 0
      // 0de: getfield a/C0l.I La/oy;
      // 0e1: invokevirtual a/oy.destroyBuffers ()V
      // 0e4: aload 0
      // 0e5: aconst_null
      // 0e6: putfield a/C0l.I La/oy;
      // 0e9: goto 0f6
      // 0ec: ldc2_w -2419800346490989724
      // 0ef: lload 1
      // 0f0: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f5: athrow
      // 0f6: aload 0
      // 0f7: aload 7
      // 0f9: ifnonnull 129
      // 0fc: getfield a/C0l.X La/oy;
      // 0ff: ifnull 128
      // 102: goto 10f
      // 105: ldc2_w -2419800346490989724
      // 108: lload 1
      // 109: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10e: athrow
      // 10f: aload 0
      // 110: getfield a/C0l.X La/oy;
      // 113: invokevirtual a/oy.destroyBuffers ()V
      // 116: aload 0
      // 117: aconst_null
      // 118: putfield a/C0l.X La/oy;
      // 11b: goto 128
      // 11e: ldc2_w -2419800346490989724
      // 121: lload 1
      // 122: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/C0l.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 127: athrow
      // 128: aload 0
      // 129: sipush 16714
      // 12c: ldc2_w 396715842961384289
      // 12f: lload 1
      // 130: lxor
      // 131: invokedynamic d (IJ)I bsm=a/C0l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 136: putfield a/C0l.N Z
      // 139: return
      // try (18 -> 23): 24 java/lang/RuntimeException
      // try (21 -> 44): 45 java/lang/RuntimeException
      // try (49 -> 108): 109 java/lang/RuntimeException
      // try (113 -> 125): 126 java/lang/RuntimeException
      // try (131 -> 135): 136 java/lang/RuntimeException
      // try (133 -> 146): 147 java/lang/RuntimeException
   }

   private CEk f(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;

      try {
         switch (Id.p[((CuM)var1[1]).ordinal()]) {
            case 1:
               return this.u;
            case 2:
               return this.n;
            case 3:
               return this.o;
            case 4:
               return this.C;
            default:
               throw new MatchException(null, null);
         }
      } catch (RuntimeException var4) {
         throw d<"Y">(var4, -603940028777579887L, var2);
      }
   }

   static {
      a();
      long var22 = a ^ 80311530947212L;
      Cipher var24;
      Cipher var10000 = var24 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var22 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var25 = 1; var25 < 8; var25++) {
         var10003[var25] = (byte)(var22 << var25 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var31 = new String[8];
      int var29 = 0;
      String var28 = "Ýhm\u0006Dæ\r\u0091,pF\u0096m\u000f\u0005ù\u0017Ú¼\u0080LfÄ2\u0010ÏÁ$T²®¢üî\u001aD\r\u0097\u0019\u0017í\u0010\u0094\u0093¼/¥Xtó\u0088¶[\u0095Ò7úo óó\"»\r!\u001aLe\u008f½É¥ \u0080\u0015Ü\fÆ½\u0014\u008b÷Ï0\u0089Þ%¿E\u009c[\u0010_\u000ek\u0019Ý$\u001eCsâNoaè°Z 13ç\u0004¡¥6_\u001a«\u0094>v\u0004ä^ØËò\u007f¿àGéaËØ\u001eyM\u007fo";
      int var30 = "Ýhm\u0006Dæ\r\u0091,pF\u0096m\u000f\u0005ù\u0017Ú¼\u0080LfÄ2\u0010ÏÁ$T²®¢üî\u001aD\r\u0097\u0019\u0017í\u0010\u0094\u0093¼/¥Xtó\u0088¶[\u0095Ò7úo óó\"»\r!\u001aLe\u008f½É¥ \u0080\u0015Ü\fÆ½\u0014\u008b÷Ï0\u0089Þ%¿E\u009c[\u0010_\u000ek\u0019Ý$\u001eCsâNoaè°Z 13ç\u0004¡¥6_\u001a«\u0094>v\u0004ä^ØËò\u007f¿àGéaËØ\u001eyM\u007fo"
         .length();
      char var27 = 24;
      int var34 = -1;

      label64:
      while (true) {
         String var35 = var28.substring(++var34, var34 + var27);
         int var10001 = -1;

         while (true) {
            byte[] var32 = var24.doFinal(var35.getBytes("ISO-8859-1"));
            String var47 = a(var32).intern();
            switch (var10001) {
               case 0:
                  var31[var29++] = var47;
                  if ((var34 += var27) >= var30) {
                     b = var31;
                     d = new ConcurrentHashMap();
                     h = new HashMap(13);
                     Cipher var11;
                     var10000 = var11 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var22 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var12 = 1; var12 < 8; var12++) {
                        var10003[var12] = (byte)(var22 << var12 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var17 = new long[2];
                     int var14 = 0;
                     String var15 = "ØÊÑÿIÁÛ\u0083³abé:ê{i";
                     int var16 = "ØÊÑÿIÁÛ\u0083³abé:ê{i".length();
                     byte var13 = 0;

                     do {
                        var10001 = var13;
                        var13 += 8;
                        byte[] var18 = var15.substring(var10001, var13).getBytes("ISO-8859-1");
                        var10001 = var14++;
                        long var19 = (var18[0] & 255L) << 56
                           | (var18[1] & 255L) << 48
                           | (var18[2] & 255L) << 40
                           | (var18[3] & 255L) << 32
                           | (var18[4] & 255L) << 24
                           | (var18[5] & 255L) << 16
                           | (var18[6] & 255L) << 8
                           | var18[7] & 255L;
                        byte[] var21 = var11.doFinal(
                           new byte[]{
                              (byte)(var19 >>> 56),
                              (byte)(var19 >>> 48),
                              (byte)(var19 >>> 40),
                              (byte)(var19 >>> 32),
                              (byte)(var19 >>> 24),
                              (byte)(var19 >>> 16),
                              (byte)(var19 >>> 8),
                              (byte)var19
                           }
                        );
                        long var10004 = (var21[0] & 255L) << 56
                           | (var21[1] & 255L) << 48
                           | (var21[2] & 255L) << 40
                           | (var21[3] & 255L) << 32
                           | (var21[4] & 255L) << 24
                           | (var21[5] & 255L) << 16
                           | (var21[6] & 255L) << 8
                           | var21[7] & 255L;
                        byte var53 = -1;
                        var17[var10001] = var10004;
                     } while (var13 < var16);

                     f = var17;
                     g = new ConcurrentHashMap();
                     m = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var22 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var22 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[3];
                     int var3 = 0;
                     String var4 = "\u000f\u0002%\u000f0úÃz\u001e\n\rm\u008bíæ,l\u0093¸d1®äo";
                     int var5 = "\u000f\u0002%\u000f0úÃz\u001e\n\rm\u008bíæ,l\u0093¸d1®äo".length();
                     byte var2 = 0;

                     do {
                        int var44 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var44, var2).getBytes("ISO-8859-1");
                        var44 = var3++;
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
                        long var56 = (var10[0] & 255L) << 56
                           | (var10[1] & 255L) << 48
                           | (var10[2] & 255L) << 40
                           | (var10[3] & 255L) << 32
                           | (var10[4] & 255L) << 24
                           | (var10[5] & 255L) << 16
                           | (var10[6] & 255L) << 8
                           | var10[7] & 255L;
                        byte var55 = -1;
                        var6[var44] = var56;
                     } while (var2 < var5);

                     i = var6;
                     k = new ConcurrentHashMap();
                     V = c<"i">(23164, var22 ^ 6016467373200827921L);
                     l = new C0l();
                     L = new ThreadLocal<>();
                     F = new ThreadLocal<>();
                     return;
                  }

                  var27 = var28.charAt(var34);
                  break;
               default:
                  var31[var29++] = var47;
                  if ((var34 += var27) < var30) {
                     var27 = var28.charAt(var34);
                     continue label64;
                  }

                  var28 = "½e \u0091þ÷\u0086h)ÿy\"Ä©Æ\u0098iáW\u001c\u0080=g\u0080\u0010dá\u0016.\u0003\ryt0ß:ã\r¬pö";
                  var30 = "½e \u0091þ÷\u0086h)ÿy\"Ä©Æ\u0098iáW\u001c\u0080=g\u0080\u0010dá\u0016.\u0003\ryt0ß:ã\r¬pö".length();
                  var27 = 24;
                  var34 = -1;
            }

            var35 = var28.substring(++var34, var34 + var27);
            var10001 = 0;
         }
      }
   }

   private static RuntimeException a(RuntimeException var0) {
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 1780;
      UUID var10 = new UUID(var5, var1);
      Object var10000 = d.get(var10);
      if (var10000 != null) {
         return (String)var10000;
      }

      Object[] var4;
      try {
         Long var3 = Thread.currentThread().threadId();
         var4 = (Object[])e.get(var3);
         if (var4 == null) {
            var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            e.put(var3, var4);
         }
      } catch (Exception var11) {
         throw new RuntimeException("a/C0l", var11);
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
      var10000 = d.putIfAbsent(var10, var13);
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
         throw new RuntimeException("a/C0l" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 15424;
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
         throw new RuntimeException("a/C0l", var15);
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
         throw new RuntimeException("a/C0l" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static long c(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 9254;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = k.get(var14);
      if (var10000 != null) {
         return (Long)var10000;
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
      long var5 = i[var3];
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
      Object[] var9 = (Object[])m.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            m.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/C0l", var15);
      }

      long var16 = (var10[0] & 255L) << 56
         | (var10[1] & 255L) << 48
         | (var10[2] & 255L) << 40
         | (var10[3] & 255L) << 32
         | (var10[4] & 255L) << 24
         | (var10[5] & 255L) << 16
         | (var10[6] & 255L) << 8
         | var10[7] & 255L;
      Long var17 = var16;
      var10000 = k.putIfAbsent(var14, var17);
      if (var10000 == null) {
         var10000 = var17;
      }

      return (Long)var10000;
   }

   private static long a(int var0, long var1, long var3, int var5, long var6) {
      if (var0 == var5 && var1 == var6) {
         return var3;
      } else {
         throw new IllegalArgumentException();
      }
   }

   private static long c(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      long var7 = c(var4, var5);
      var1.setTarget(MethodHandles.insertArguments("a", 0, var4, var5, var7));
      return var7;
   }

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/C0l" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (q[var4] != null) {
         return var4;
      }

      Object var5 = p[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 48;
         case 1 -> 35;
         case 2 -> 5;
         case 3 -> 30;
         case 4 -> 27;
         case 5 -> 52;
         case 6 -> 45;
         case 7 -> 26;
         case 8 -> 22;
         case 9 -> 60;
         case 10 -> 3;
         case 11 -> 21;
         case 12 -> 50;
         case 13 -> 37;
         case 14 -> 36;
         case 15 -> 9;
         case 16 -> 49;
         case 17 -> 57;
         case 18 -> 43;
         case 19 -> 10;
         case 20 -> 56;
         case 21 -> 2;
         case 22 -> 53;
         case 23 -> 0;
         case 24 -> 7;
         case 25 -> 6;
         case 26 -> 62;
         case 27 -> 46;
         case 28 -> 41;
         case 29 -> 55;
         case 30 -> 51;
         case 31 -> 23;
         case 32 -> 19;
         case 33 -> 44;
         case 34 -> 34;
         case 35 -> 38;
         case 36 -> 15;
         case 37 -> 61;
         case 38 -> 25;
         case 39 -> 8;
         case 40 -> 17;
         case 41 -> 32;
         case 42 -> 16;
         case 43 -> 40;
         case 44 -> 39;
         case 45 -> 42;
         case 46 -> 28;
         case 47 -> 63;
         case 48 -> 54;
         case 49 -> 1;
         case 50 -> 58;
         case 51 -> 14;
         case 52 -> 4;
         case 53 -> 29;
         case 54 -> 20;
         case 55 -> 12;
         case 56 -> 11;
         case 57 -> 33;
         case 58 -> 24;
         case 59 -> 59;
         case 60 -> 31;
         case 61 -> 47;
         case 62 -> 18;
         default -> 13;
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

      q[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      p[0] = "p5]|_";
      p[1] = "6Xk\u0011]\u001f=Wz^!\u00062Mt\u001d\u00166$Zx\u0000\u0007\u001a3W";
      p[2] = "\u00030l7";
      p[3] = "w\u0019)\t$w|\u00168FYoo\u00111\u000f";
      p[4] = "W9\u0005\u001c3F\\6\u0014SRHW=\u0010\t";
      p[5] = "\u0013}[\u0001[\u0006Tb\u0013s\rh\u00149\u001aI\u000f\u0015L<I\u0003dQ\u00137\u0010\u0018\u0019\t\u0016dZs";
      p[6] = "&\u001d;g/|$\u0015;<]\u0000\u001fF;f,7n\u0007#5$F";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = p[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(q[var4], false, C0l.class.getClassLoader());
            p[var4] = var5;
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
      Object var5 = p[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = q[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            p[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  p[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(289204622336077L, 0L);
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
      Object var5 = p[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = q[var4];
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
            p[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(289204622336077L, 0L);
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
                  p[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(289204622336077L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'H' && var8 != 'L' && var8 != 'd' && var8 != 192) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)p[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'b') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'Y') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)p[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'H') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'L') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'd') {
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

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/C0l" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
