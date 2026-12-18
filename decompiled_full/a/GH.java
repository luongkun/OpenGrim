package a;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;
import java.lang.foreign.ValueLayout;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.function.Predicate;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.jspecify.annotations.Nullable;

public class GH implements AutoCloseable {
   private static final int f;
   private static final int O;
   private static final ThreadLocal<F4> F;
   private final F4 L;
   private final int W;
   private final MemorySegment r;
   private int Y;
   private MemorySegment w;
   private int u;
   private MemorySegment n;
   private int T;
   private @Nullable bf H;
   private @Nullable il P;
   private @Nullable SI z;
   private E3 i;
   private gA I;
   private boolean M;
   private double G;
   private Predicate<SI> J;
   private @Nullable la h;
   private @Nullable Throwable p;
   private static final long a = odd.kp(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final ConcurrentMap g;
   private static final Map j;
   private static final long[] k;
   private static final ConcurrentMap l;
   private static final Map o;
   private static final Object[] q = new Object[8];
   private static final String[] s = new String[8];

   private GH(F4 var1, long var2, int var4) {
      var2 = a ^ var2;
      super();
      this.r = Arena.ofAuto().allocate(ValueLayout.JAVA_DOUBLE, c<"y">(7955, 5068367397665632356L ^ var2));
      this.w = MemorySegment.NULL;
      this.n = MemorySegment.NULL;
      this.i = E3.Z;
      this.I = gA.a;
      this.J = SI::m;
      this.L = var1;
      this.W = var4;
   }

   public static GH E() {
      long var0 = a ^ 83301910273121L;
      long var2 = var0 ^ 90454177889997L;
      return t(new Object[]{var2});
   }

   public static GH K(_0 var0) {
      long var1 = a ^ 6885076037139L;
      long var3 = var1 ^ 34929683696831L;
      GH var5 = t(new Object[]{var3});
      var5.P = var0.S();
      var5.H = var0.S();
      var5.z = var0.K();
      var5.i = var0.u();
      var5.I = var0.t();
      var5.M = var0.E();
      var5.G = var0.M();
      var5.J = var0.k();
      return var5;
   }

   public static GH s(il var0, @Nullable SI var1, @Nullable Predicate<SI> var2) {
      long var3 = a ^ 115707024594499L;
      long var5 = var3 ^ 123951044375791L;
      GH var8 = t(new Object[]{var5});
      var8.P = var0;
      boolean var10000 = d<"õ">(-7235363739799426216L, var3);
      var8.H = var0;
      var8.z = var1;
      var8.M = (boolean)b<"o">(25967, 493021627625647569L ^ var3);
      var8.G = 1.0;
      boolean var7 = var10000;

      Predicate var10001;
      label22: {
         label21: {
            try {
               var10 = var8;
               var10001 = var2;
               if (!var7) {
                  break label22;
               }

               if (var2 == null) {
                  break label21;
               }
            } catch (RuntimeException var9) {
               throw d<"õ">(var9, -7235410536279084085L, var3);
            }

            var10001 = var2;
            break label22;
         }

         var10001 = SI::m;
      }

      var10.J = var10001;
      return var8;
   }

   public static GH f(bf var0) {
      long var1 = a ^ 96627593812554L;
      long var3 = var1 ^ 86201613088998L;
      GH var5 = t(new Object[]{var3});
      var5.H = var0;
      return var5;
   }

   private static GH t(Object[] param0) {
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
      // 0c: getstatic a/GH.a J
      // 0f: lload 1
      // 10: lxor
      // 11: lstore 1
      // 12: lload 1
      // 13: dup2
      // 14: ldc2_w 74736804817045
      // 17: lxor
      // 18: lstore 3
      // 19: pop2
      // 1a: ldc2_w 7110496029242462819
      // 1d: lload 1
      // 1e: invokedynamic õ (JJ)Z bsm=a/GH.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23: getstatic a/GH.F Ljava/lang/ThreadLocal;
      // 26: invokevirtual java/lang/ThreadLocal.get ()Ljava/lang/Object;
      // 29: checkcast a/F4
      // 2c: astore 6
      // 2e: istore 5
      // 30: aload 6
      // 32: iload 5
      // 34: ifeq 76
      // 37: getfield a/F4.D I
      // 3a: aload 6
      // 3c: getfield a/F4.R [La/GH;
      // 3f: arraylength
      // 40: if_icmpne 74
      // 43: goto 50
      // 46: ldc2_w 7110608801256344304
      // 49: lload 1
      // 4a: invokedynamic õ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/GH.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f: athrow
      // 50: aload 6
      // 52: aload 6
      // 54: getfield a/F4.R [La/GH;
      // 57: aload 6
      // 59: getfield a/F4.D I
      // 5c: bipush 2
      // 5d: imul
      // 5e: invokestatic java/util/Arrays.copyOf ([Ljava/lang/Object;I)[Ljava/lang/Object;
      // 61: checkcast [La/GH;
      // 64: putfield a/F4.R [La/GH;
      // 67: goto 74
      // 6a: ldc2_w 7110608801256344304
      // 6d: lload 1
      // 6e: invokedynamic õ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/GH.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 73: athrow
      // 74: aload 6
      // 76: getfield a/F4.R [La/GH;
      // 79: aload 6
      // 7b: getfield a/F4.D I
      // 7e: aaload
      // 7f: astore 7
      // 81: iload 5
      // 83: ifeq db
      // 86: aload 7
      // 88: lload 1
      // 89: lconst_1
      // 8a: lcmp
      // 8b: iflt cb
      // 8e: ifnonnull be
      // 91: goto 9e
      // 94: ldc2_w 7110608801256344304
      // 97: lload 1
      // 98: invokedynamic õ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/GH.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9d: athrow
      // 9e: new a/GH
      // a1: dup
      // a2: aload 6
      // a4: aload 6
      // a6: getfield a/F4.D I
      // a9: lload 3
      // aa: dup2_x1
      // ab: pop2
      // ac: invokespecial a/GH.<init> (La/F4;JI)V
      // af: astore 7
      // b1: aload 6
      // b3: getfield a/F4.R [La/GH;
      // b6: aload 6
      // b8: getfield a/F4.D I
      // bb: aload 7
      // bd: aastore
      // be: aload 6
      // c0: dup
      // c1: getfield a/F4.D I
      // c4: bipush 1
      // c5: iadd
      // c6: putfield a/F4.D I
      // c9: aload 7
      // cb: sipush 7632
      // ce: ldc2_w 7463776754462534738
      // d1: lload 1
      // d2: lxor
      // d3: invokedynamic o (IJ)I bsm=a/GH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d8: putfield a/GH.Y I
      // db: aload 7
      // dd: areturn
      // try (26 -> 34): 35 java/lang/RuntimeException
      // try (29 -> 49): 50 java/lang/RuntimeException
      // try (60 -> 68): 69 java/lang/RuntimeException
   }

   public int u() {
      return this.W;
   }

   public MemorySegment K() {
      return this.r;
   }

   public GH r(double var1) {
      this.r.setAtIndex(ValueLayout.JAVA_DOUBLE, this.Y++, var1);
      return this;
   }

   public GH N(boolean var1) {
      GH var10000;
      try {
         var10000 = this;
         if (var1) {
            return this.r(1.0);
         }
      } catch (RuntimeException var2) {
         throw a(var2);
      }

      return var10000.r(0.0);
   }

   public GH f(mz var1) {
      return this.r(var1.l).r(var1.W).r(var1.T);
   }

   public GH w(TU var1) {
      return this.r(var1.b()).r(var1.i());
   }

   public GH F(Ov var1) {
      return this.r(var1.XZ()).r(var1.XD()).r(var1.Xw());
   }

   public GH m(eT param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/GH.a J
      // 03: ldc2_w 63158107531917
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -6388257563736196555
      // 0b: lload 2
      // 0c: invokedynamic õ (JJ)Z bsm=a/GH.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 4
      // 13: aload 0
      // 14: aload 1
      // 15: invokevirtual a/eT.W5 ()D
      // 18: invokevirtual a/GH.r (D)La/GH;
      // 1b: aload 1
      // 1c: invokevirtual a/eT.Wy ()D
      // 1f: invokevirtual a/GH.r (D)La/GH;
      // 22: aload 1
      // 23: invokevirtual a/eT.WT ()D
      // 26: invokevirtual a/GH.r (D)La/GH;
      // 29: aload 1
      // 2a: invokevirtual a/eT.Wo ()D
      // 2d: invokevirtual a/GH.r (D)La/GH;
      // 30: aload 1
      // 31: invokevirtual a/eT.qw ()Z
      // 34: iload 4
      // 36: ifne 7e
      // 39: invokevirtual a/GH.N (Z)La/GH;
      // 3c: aload 1
      // 3d: invokevirtual a/eT.G_ ()La/Ls;
      // 40: invokevirtual a/Ls.ordinal ()I
      // 43: i2d
      // 44: invokevirtual a/GH.r (D)La/GH;
      // 47: aload 1
      // 48: invokevirtual a/eT.W6 ()D
      // 4b: invokevirtual a/GH.r (D)La/GH;
      // 4e: aload 1
      // 4f: invokevirtual a/eT.W2 ()D
      // 52: invokevirtual a/GH.r (D)La/GH;
      // 55: aload 1
      // 56: invokevirtual a/eT.Dy ()La/Ov;
      // 59: invokevirtual a/GH.F (La/Ov;)La/GH;
      // 5c: aload 1
      // 5d: getstatic a/pN.d La/eT;
      // 60: if_acmpne 81
      // 63: goto 70
      // 66: ldc2_w -6388083123090993403
      // 69: lload 2
      // 6a: invokedynamic õ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/GH.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6f: athrow
      // 70: bipush 1
      // 71: goto 7e
      // 74: ldc2_w -6388083123090993403
      // 77: lload 2
      // 78: invokedynamic õ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/GH.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7d: athrow
      // 7e: goto 82
      // 81: bipush 0
      // 82: invokevirtual a/GH.N (Z)La/GH;
      // 85: areturn
      // try (8 -> 43): 44 java/lang/RuntimeException
      // try (25 -> 49): 50 java/lang/RuntimeException
   }

   public double Q(int var1) {
      return this.r.getAtIndex(ValueLayout.JAVA_DOUBLE, var1);
   }

   public mz R(int var1) {
      return new mz(this.Q(var1), this.Q(var1 + 1), this.Q(var1 + 2));
   }

   public MemorySegment I(int var1) {
      long var2 = a ^ 19146339791107L;

      try {
         if (var1 > this.u) {
            this.u = Math.max(var1, Math.max(b<"o">(4713, 3595949039454010778L ^ var2), this.u * 2));
            this.w = Arena.ofAuto().allocate(ValueLayout.JAVA_DOUBLE, this.u * c<"y">(6327, 8258780322257423609L ^ var2));
         }
      } catch (RuntimeException var4) {
         throw d<"õ">(var4, -227765868398504821L, var2);
      }

      return this.w;
   }

   public List<mz> w(int var1) {
      long var2 = a ^ 19518510456133L;
      boolean var10000 = d<"õ">(1193643016204312670L, var2);
      mz[] var5 = new mz[var1];
      int var6 = 0;
      boolean var4 = var10000;

      while (true) {
         if (var6 < var1) {
            try {
               var8 = var5;
               if (!var4) {
                  break;
               }

               var5[var6] = new mz(
                  this.w.getAtIndex(ValueLayout.JAVA_DOUBLE, var6 * c<"y">(6327, 8258779674369990847L ^ var2)),
                  this.w.getAtIndex(ValueLayout.JAVA_DOUBLE, var6 * c<"y">(6327, 8258779674369990847L ^ var2) + 1L),
                  this.w.getAtIndex(ValueLayout.JAVA_DOUBLE, var6 * c<"y">(6327, 8258779674369990847L ^ var2) + c<"y">(21348, 1080507631632280429L ^ var2))
               );
               var6++;
               if (var4) {
                  continue;
               }
            } catch (RuntimeException var7) {
               throw d<"õ">(var7, 1193683214272559309L, var2);
            }
         }

         var8 = var5;
         break;
      }

      return List.of(var8);
   }

   public MemorySegment m(List<mz> param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/GH.a J
      // 03: ldc2_w 80451372304464
      // 06: lxor
      // 07: lstore 2
      // 08: lload 2
      // 09: dup2
      // 0a: ldc2_w 93641345162870
      // 0d: lxor
      // 0e: lstore 4
      // 10: pop2
      // 11: ldc2_w 397991412738422091
      // 14: lload 2
      // 15: invokedynamic õ (JJ)Z bsm=a/GH.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a: istore 6
      // 1c: aload 1
      // 1d: iload 6
      // 1f: ifeq 8e
      // 22: invokeinterface java/util/List.size ()I 1
      // 27: aload 0
      // 28: getfield a/GH.T I
      // 2b: if_icmple 8d
      // 2e: goto 3b
      // 31: ldc2_w 397874105499119064
      // 34: lload 2
      // 35: invokedynamic õ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/GH.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a: athrow
      // 3b: aload 0
      // 3c: aload 1
      // 3d: invokeinterface java/util/List.size ()I 1
      // 42: sipush 4713
      // 45: ldc2_w 3595905341645112521
      // 48: lload 2
      // 49: lxor
      // 4a: invokedynamic o (IJ)I bsm=a/GH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f: aload 0
      // 50: getfield a/GH.T I
      // 53: bipush 2
      // 54: imul
      // 55: invokestatic java/lang/Math.max (II)I
      // 58: invokestatic java/lang/Math.max (II)I
      // 5b: putfield a/GH.T I
      // 5e: aload 0
      // 5f: invokestatic java/lang/foreign/Arena.ofAuto ()Ljava/lang/foreign/Arena;
      // 62: getstatic java/lang/foreign/ValueLayout.JAVA_DOUBLE Ljava/lang/foreign/ValueLayout$OfDouble;
      // 65: aload 0
      // 66: getfield a/GH.T I
      // 69: i2l
      // 6a: sipush 6327
      // 6d: ldc2_w 8258841612270712234
      // 70: lload 2
      // 71: lxor
      // 72: invokedynamic y (IJ)J bsm=a/GH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 77: lmul
      // 78: invokeinterface java/lang/foreign/Arena.allocate (Ljava/lang/foreign/MemoryLayout;J)Ljava/lang/foreign/MemorySegment; 4
      // 7d: putfield a/GH.n Ljava/lang/foreign/MemorySegment;
      // 80: goto 8d
      // 83: ldc2_w 397874105499119064
      // 86: lload 2
      // 87: invokedynamic õ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/GH.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8c: athrow
      // 8d: aload 1
      // 8e: aload 0
      // 8f: getfield a/GH.n Ljava/lang/foreign/MemorySegment;
      // 92: lload 4
      // 94: bipush 3
      // 95: anewarray 4
      // 98: dup_x2
      // 99: dup_x2
      // 9a: pop
      // 9b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 9e: bipush 2
      // 9f: swap
      // a0: aastore
      // a1: dup_x1
      // a2: swap
      // a3: bipush 1
      // a4: swap
      // a5: aastore
      // a6: dup_x1
      // a7: swap
      // a8: bipush 0
      // a9: swap
      // aa: aastore
      // ab: invokestatic a/GH.z ([Ljava/lang/Object;)V
      // ae: aload 0
      // af: getfield a/GH.n Ljava/lang/foreign/MemorySegment;
      // b2: areturn
      // try (14 -> 21): 22 java/lang/RuntimeException
      // try (17 -> 55): 56 java/lang/RuntimeException
   }

   public static MemorySegment y(List<mz> var0) {
      long var1 = a ^ 129034936927998L;
      long var3 = var1 ^ 115836643627224L;

      MemorySegment var10000;
      label17: {
         try {
            if (var0.isEmpty()) {
               var10000 = MemorySegment.NULL;
               break label17;
            }
         } catch (RuntimeException var6) {
            throw d<"õ">(var6, -8418437076932205706L, var1);
         }

         var10000 = Arena.ofAuto().allocate(ValueLayout.JAVA_DOUBLE, var0.size() * c<"y">(6327, 8258881264447109892L ^ var1));
      }

      MemorySegment var5 = var10000;
      z(new Object[]{var0, var5, var3});
      return var5;
   }

   private static void z(Object[] var0) {
      List var2 = (List)var0[0];
      MemorySegment var1 = (MemorySegment)var0[1];
      long var3 = (Long)var0[2];
      var3 = a ^ var3;
      boolean var10000 = d<"õ">(-7626973574404151575L, var3);
      int var6 = 0;
      boolean var5 = var10000;

      while (var6 < var2.size()) {
         mz var7 = (mz)var2.get(var6);
         var1.setAtIndex(ValueLayout.JAVA_DOUBLE, var6 * c<"y">(6327, 8258814832051529224L ^ var3), var7.l);
         var1.setAtIndex(ValueLayout.JAVA_DOUBLE, var6 * c<"y">(6327, 8258814832051529224L ^ var3) + 1L, var7.W);
         var1.setAtIndex(ValueLayout.JAVA_DOUBLE, var6 * c<"y">(6327, 8258814832051529224L ^ var3) + c<"y">(21348, 1080472454694497754L ^ var3), var7.T);
         var6++;
         if (!var5) {
            break;
         }
      }
   }

   public @Nullable la V() {
      return this.h;
   }

   public int I(int param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/GH.a J
      // 003: ldc2_w 93115787383935
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -2762337875147930425
      // 00b: lload 2
      // 00c: invokedynamic õ (JJ)Z bsm=a/GH.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: istore 4
      // 013: iload 1
      // 014: iload 4
      // 016: ifne 0c4
      // 019: bipush -1
      // 01a: if_icmpne 0c3
      // 01d: goto 02a
      // 020: ldc2_w -2762230496078319113
      // 023: lload 2
      // 024: invokedynamic õ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/GH.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 029: athrow
      // 02a: aload 0
      // 02b: iload 4
      // 02d: ifne 05e
      // 030: goto 03d
      // 033: ldc2_w -2762230496078319113
      // 036: lload 2
      // 037: invokedynamic õ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/GH.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03c: athrow
      // 03d: getfield a/GH.p Ljava/lang/Throwable;
      // 040: ifnull 0c3
      // 043: goto 050
      // 046: ldc2_w -2762230496078319113
      // 049: lload 2
      // 04a: invokedynamic õ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/GH.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04f: athrow
      // 050: aload 0
      // 051: goto 05e
      // 054: ldc2_w -2762230496078319113
      // 057: lload 2
      // 058: invokedynamic õ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/GH.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05d: athrow
      // 05e: getfield a/GH.p Ljava/lang/Throwable;
      // 061: astore 5
      // 063: aload 5
      // 065: iload 4
      // 067: ifne 089
      // 06a: instanceof java/lang/RuntimeException
      // 06d: ifeq 087
      // 070: goto 07d
      // 073: ldc2_w -2762230496078319113
      // 076: lload 2
      // 077: invokedynamic õ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/GH.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07c: athrow
      // 07d: aload 5
      // 07f: checkcast java/lang/RuntimeException
      // 082: astore 6
      // 084: aload 6
      // 086: athrow
      // 087: aload 5
      // 089: iload 4
      // 08b: ifne 0b0
      // 08e: instanceof java/lang/Error
      // 091: ifeq 0b8
      // 094: goto 0a1
      // 097: ldc2_w -2762230496078319113
      // 09a: lload 2
      // 09b: invokedynamic õ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/GH.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a0: athrow
      // 0a1: aload 5
      // 0a3: goto 0b0
      // 0a6: ldc2_w -2762230496078319113
      // 0a9: lload 2
      // 0aa: invokedynamic õ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/GH.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0af: athrow
      // 0b0: checkcast java/lang/Error
      // 0b3: astore 6
      // 0b5: aload 6
      // 0b7: athrow
      // 0b8: new java/lang/IllegalStateException
      // 0bb: dup
      // 0bc: aconst_null
      // 0bd: aload 5
      // 0bf: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 0c2: athrow
      // 0c3: iload 1
      // 0c4: iload 4
      // 0c6: ifne 0e8
      // 0c9: bipush -1
      // 0ca: if_icmpeq 10a
      // 0cd: goto 0da
      // 0d0: ldc2_w -2762230496078319113
      // 0d3: lload 2
      // 0d4: invokedynamic õ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/GH.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d9: athrow
      // 0da: iload 1
      // 0db: goto 0e8
      // 0de: ldc2_w -2762230496078319113
      // 0e1: lload 2
      // 0e2: invokedynamic õ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/GH.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e7: athrow
      // 0e8: iload 4
      // 0ea: ifne 138
      // 0ed: sipush 26767
      // 0f0: ldc2_w 5310465401413165577
      // 0f3: lload 2
      // 0f4: lxor
      // 0f5: invokedynamic o (IJ)I bsm=a/GH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fa: if_icmpne 137
      // 0fd: goto 10a
      // 100: ldc2_w -2762230496078319113
      // 103: lload 2
      // 104: invokedynamic õ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/GH.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 109: athrow
      // 10a: new java/lang/IllegalStateException
      // 10d: dup
      // 10e: iload 1
      // 10f: bipush -1
      // 110: if_icmpne 12e
      // 113: goto 120
      // 116: ldc2_w -2762230496078319113
      // 119: lload 2
      // 11a: invokedynamic õ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/GH.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11f: athrow
      // 120: aconst_null
      // 121: goto 12f
      // 124: ldc2_w -2762230496078319113
      // 127: lload 2
      // 128: invokedynamic õ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/GH.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12d: athrow
      // 12e: aconst_null
      // 12f: iload 1
      // 130: pop
      // 131: pop
      // 132: aconst_null
      // 133: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 136: athrow
      // 137: iload 1
      // 138: ireturn
      // try (8 -> 13): 14 java/lang/RuntimeException
      // try (11 -> 21): 22 java/lang/RuntimeException
      // try (18 -> 28): 29 java/lang/RuntimeException
      // try (26 -> 34): 35 java/lang/RuntimeException
      // try (41 -> 46): 47 java/lang/RuntimeException
      // try (57 -> 61): 62 java/lang/RuntimeException
      // try (59 -> 67): 68 java/lang/RuntimeException
      // try (83 -> 87): 88 java/lang/RuntimeException
      // try (85 -> 93): 94 java/lang/RuntimeException
      // try (98 -> 106): 107 java/lang/RuntimeException
      // try (100 -> 116): 117 java/lang/RuntimeException
      // try (111 -> 123): 123 java/lang/RuntimeException
   }

   @Override
   public void close() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/GH.a J
      // 03: ldc2_w 28363150700814
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 8996964951371254805
      // 0b: lload 1
      // 0c: invokedynamic õ (JJ)Z bsm=a/GH.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 3
      // 12: getstatic a/GH.m Z
      // 15: iload 3
      // 16: ifeq 4e
      // 19: ifne 96
      // 1c: goto 29
      // 1f: ldc2_w 8997022743516648582
      // 22: lload 1
      // 23: invokedynamic õ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/GH.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28: athrow
      // 29: aload 0
      // 2a: iload 3
      // 2b: ifeq d8
      // 2e: goto 3b
      // 31: ldc2_w 8997022743516648582
      // 34: lload 1
      // 35: invokedynamic õ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/GH.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a: athrow
      // 3b: getfield a/GH.L La/F4;
      // 3e: getfield a/F4.D I
      // 41: goto 4e
      // 44: ldc2_w 8997022743516648582
      // 47: lload 1
      // 48: invokedynamic õ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/GH.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d: athrow
      // 4e: aload 0
      // 4f: getfield a/GH.W I
      // 52: bipush 1
      // 53: iadd
      // 54: if_icmpeq 96
      // 57: new java/lang/AssertionError
      // 5a: dup
      // 5b: aload 0
      // 5c: getfield a/GH.W I
      // 5f: aload 0
      // 60: getfield a/GH.L La/F4;
      // 63: getfield a/F4.D I
      // 66: sipush 29217
      // 69: ldc2_w 2352124052949874834
      // 6c: lload 1
      // 6d: lxor
      // 6e: invokedynamic z (IJ)Ljava/lang/String; bsm=a/GH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 73: dup_x2
      // 74: pop
      // 75: sipush 2150
      // 78: ldc2_w 2088831044904764116
      // 7b: lload 1
      // 7c: lxor
      // 7d: invokedynamic z (IJ)Ljava/lang/String; bsm=a/GH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 82: swap
      // 83: invokedynamic makeConcatWithConstants (Ljava/lang/String;ILjava/lang/String;I)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001\u0001\u0001" ]
      // 88: invokespecial java/lang/AssertionError.<init> (Ljava/lang/Object;)V
      // 8b: athrow
      // 8c: ldc2_w 8997022743516648582
      // 8f: lload 1
      // 90: invokedynamic õ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/GH.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 95: athrow
      // 96: aload 0
      // 97: aconst_null
      // 98: putfield a/GH.H La/bf;
      // 9b: aload 0
      // 9c: aconst_null
      // 9d: putfield a/GH.P La/il;
      // a0: aload 0
      // a1: aconst_null
      // a2: putfield a/GH.z La/SI;
      // a5: aload 0
      // a6: getstatic a/E3.Z La/E3;
      // a9: putfield a/GH.i La/E3;
      // ac: aload 0
      // ad: getstatic a/gA.a La/gA;
      // b0: putfield a/GH.I La/gA;
      // b3: aload 0
      // b4: sipush 7632
      // b7: ldc2_w 7463736624967561764
      // ba: lload 1
      // bb: lxor
      // bc: invokedynamic o (IJ)I bsm=a/GH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c1: putfield a/GH.M Z
      // c4: aload 0
      // c5: invokedynamic test ()Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, a/SI.m ()Z, (La/SI;)Z ]
      // ca: putfield a/GH.J Ljava/util/function/Predicate;
      // cd: aload 0
      // ce: aconst_null
      // cf: putfield a/GH.h La/la;
      // d2: aload 0
      // d3: aconst_null
      // d4: putfield a/GH.p Ljava/lang/Throwable;
      // d7: aload 0
      // d8: getfield a/GH.L La/F4;
      // db: dup
      // dc: getfield a/F4.D I
      // df: bipush 1
      // e0: isub
      // e1: putfield a/F4.D I
      // e4: return
      // try (8 -> 12): 13 java/lang/RuntimeException
      // try (11 -> 20): 21 java/lang/RuntimeException
      // try (17 -> 27): 28 java/lang/RuntimeException
      // try (32 -> 60): 60 java/lang/RuntimeException
   }

   private static int A(long param0, int param2, int param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/GH.a J
      // 03: lload 0
      // 04: lxor
      // 05: lstore 0
      // 06: lload 0
      // 07: dup2
      // 08: ldc2_w 82249409259313
      // 0b: lxor
      // 0c: lstore 4
      // 0e: pop2
      // 0f: ldc2_w -5432965618628482569
      // 12: lload 0
      // 13: invokedynamic õ (JJ)Z bsm=a/GH.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18: getstatic a/GH.F Ljava/lang/ThreadLocal;
      // 1b: invokevirtual java/lang/ThreadLocal.get ()Ljava/lang/Object;
      // 1e: checkcast a/F4
      // 21: astore 7
      // 23: istore 6
      // 25: iload 2
      // 26: iload 6
      // 28: ifne 71
      // 2b: iflt 63
      // 2e: goto 3b
      // 31: ldc2_w -5432859407739364153
      // 34: lload 0
      // 35: invokedynamic õ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/GH.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a: athrow
      // 3b: iload 2
      // 3c: iload 6
      // 3e: ifne 94
      // 41: goto 4e
      // 44: ldc2_w -5432859407739364153
      // 47: lload 0
      // 48: invokedynamic õ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/GH.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d: athrow
      // 4e: aload 7
      // 50: getfield a/F4.D I
      // 53: if_icmplt 72
      // 56: goto 63
      // 59: ldc2_w -5432859407739364153
      // 5c: lload 0
      // 5d: invokedynamic õ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/GH.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 62: athrow
      // 63: bipush -1
      // 64: goto 71
      // 67: ldc2_w -5432859407739364153
      // 6a: lload 0
      // 6b: invokedynamic õ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/GH.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 70: athrow
      // 71: ireturn
      // 72: aload 7
      // 74: getfield a/F4.R [La/GH;
      // 77: iload 2
      // 78: aaload
      // 79: iload 3
      // 7a: lload 4
      // 7c: bipush 2
      // 7d: anewarray 4
      // 80: dup_x2
      // 81: dup_x2
      // 82: pop
      // 83: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 86: bipush 1
      // 87: swap
      // 88: aastore
      // 89: dup_x1
      // 8a: swap
      // 8b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 8e: bipush 0
      // 8f: swap
      // 90: aastore
      // 91: invokevirtual a/GH.J ([Ljava/lang/Object;)I
      // 94: ireturn
      // try (18 -> 22): 23 java/lang/RuntimeException
      // try (21 -> 30): 31 java/lang/RuntimeException
      // try (27 -> 38): 39 java/lang/RuntimeException
      // try (35 -> 44): 45 java/lang/RuntimeException
   }

   private int J(Object[] param1) {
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
      // 004: checkcast java/lang/Integer
      // 007: invokevirtual java/lang/Integer.intValue ()I
      // 00a: istore 4
      // 00c: dup
      // 00d: bipush 1
      // 00e: aaload
      // 00f: checkcast java/lang/Long
      // 012: invokevirtual java/lang/Long.longValue ()J
      // 015: lstore 2
      // 016: pop
      // 017: getstatic a/GH.a J
      // 01a: lload 2
      // 01b: lxor
      // 01c: lstore 2
      // 01d: lload 2
      // 01e: dup2
      // 01f: ldc2_w 76289524581355
      // 022: lxor
      // 023: lstore 5
      // 025: dup2
      // 026: ldc2_w 22968099937632
      // 029: lxor
      // 02a: lstore 7
      // 02c: pop2
      // 02d: ldc2_w 2197623946935922353
      // 030: lload 2
      // 031: invokedynamic õ (JJ)Z bsm=a/GH.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 036: istore 9
      // 038: iload 4
      // 03a: iload 9
      // 03c: ifeq 082
      // 03f: tableswitch 202 0 2 35 70 122
      // 058: ldc2_w 2197752386732553762
      // 05b: lload 2
      // 05c: invokedynamic õ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/GH.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 061: athrow
      // 062: aload 0
      // 063: lload 5
      // 065: bipush 1
      // 066: anewarray 4
      // 069: dup_x2
      // 06a: dup_x2
      // 06b: pop
      // 06c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 06f: bipush 0
      // 070: swap
      // 071: aastore
      // 072: invokevirtual a/GH.c ([Ljava/lang/Object;)I
      // 075: goto 082
      // 078: ldc2_w 2197752386732553762
      // 07b: lload 2
      // 07c: invokedynamic õ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/GH.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 081: athrow
      // 082: goto 10a
      // 085: aload 0
      // 086: bipush 0
      // 087: aload 0
      // 088: getfield a/GH.P La/il;
      // 08b: aload 0
      // 08c: bipush 0
      // 08d: bipush 1
      // 08e: anewarray 4
      // 091: dup_x1
      // 092: swap
      // 093: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 096: bipush 0
      // 097: swap
      // 098: aastore
      // 099: invokevirtual a/GH.R ([Ljava/lang/Object;)La/W5;
      // 09c: invokeinterface a/il.h (La/W5;)La/CuP; 2
      // 0a1: bipush 2
      // 0a2: anewarray 4
      // 0a5: dup_x1
      // 0a6: swap
      // 0a7: bipush 1
      // 0a8: swap
      // 0a9: aastore
      // 0aa: dup_x1
      // 0ab: swap
      // 0ac: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0af: bipush 0
      // 0b0: swap
      // 0b1: aastore
      // 0b2: invokevirtual a/GH.S ([Ljava/lang/Object;)V
      // 0b5: bipush 0
      // 0b6: goto 10a
      // 0b9: aload 0
      // 0ba: aload 0
      // 0bb: bipush 0
      // 0bc: bipush 1
      // 0bd: anewarray 4
      // 0c0: dup_x1
      // 0c1: swap
      // 0c2: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0c5: bipush 0
      // 0c6: swap
      // 0c7: aastore
      // 0c8: invokevirtual a/GH.R ([Ljava/lang/Object;)La/W5;
      // 0cb: lload 7
      // 0cd: bipush 2
      // 0ce: anewarray 4
      // 0d1: dup_x2
      // 0d2: dup_x2
      // 0d3: pop
      // 0d4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0d7: bipush 1
      // 0d8: swap
      // 0d9: aastore
      // 0da: dup_x1
      // 0db: swap
      // 0dc: bipush 0
      // 0dd: swap
      // 0de: aastore
      // 0df: invokevirtual a/GH.T ([Ljava/lang/Object;)Z
      // 0e2: iload 9
      // 0e4: ifeq 106
      // 0e7: ifeq 105
      // 0ea: goto 0f7
      // 0ed: ldc2_w 2197752386732553762
      // 0f0: lload 2
      // 0f1: invokedynamic õ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/GH.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f6: athrow
      // 0f7: bipush 1
      // 0f8: goto 10a
      // 0fb: ldc2_w 2197752386732553762
      // 0fe: lload 2
      // 0ff: invokedynamic õ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/GH.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 104: athrow
      // 105: bipush 0
      // 106: goto 10a
      // 109: bipush -1
      // 10a: ireturn
      // 10b: astore 10
      // 10d: aload 0
      // 10e: aload 10
      // 110: putfield a/GH.p Ljava/lang/Throwable;
      // 113: bipush -1
      // 114: ireturn
      // try (120 -> 128): 128 java/lang/Throwable
      // try (90 -> 121): 122 java/lang/Throwable
      // try (35 -> 52): 53 java/lang/Throwable
      // try (32 -> 36): 36 java/lang/Throwable
      // try (32 -> 135): 136 java/lang/Throwable
   }

   private int c(Object[] param1) {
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
      // 00c: getstatic a/GH.a J
      // 00f: lload 2
      // 010: lxor
      // 011: lstore 2
      // 012: lload 2
      // 013: dup2
      // 014: ldc2_w 102201259809364
      // 017: lxor
      // 018: lstore 4
      // 01a: pop2
      // 01b: ldc2_w -8052377710566306515
      // 01e: lload 2
      // 01f: invokedynamic õ (JJ)Z bsm=a/GH.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 024: aload 0
      // 025: bipush 0
      // 026: invokevirtual a/GH.R (I)La/mz;
      // 029: astore 7
      // 02b: istore 6
      // 02d: aload 0
      // 02e: bipush 3
      // 02f: invokevirtual a/GH.R (I)La/mz;
      // 032: astore 8
      // 034: aload 0
      // 035: sipush 2020
      // 038: ldc2_w 4598504580693345422
      // 03b: lload 2
      // 03c: lxor
      // 03d: invokedynamic o (IJ)I bsm=a/GH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 042: invokevirtual a/GH.Q (I)D
      // 045: d2f
      // 046: fstore 9
      // 048: aload 0
      // 049: sipush 13199
      // 04c: ldc2_w 8003437842134397156
      // 04f: lload 2
      // 050: lxor
      // 051: invokedynamic o (IJ)I bsm=a/GH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 056: invokevirtual a/GH.Q (I)D
      // 059: dconst_0
      // 05a: dcmpl
      // 05b: iload 6
      // 05d: ifne 071
      // 060: ifeq 074
      // 063: goto 070
      // 066: ldc2_w -8052272806536185827
      // 069: lload 2
      // 06a: invokedynamic õ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/GH.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06f: athrow
      // 070: bipush 1
      // 071: goto 075
      // 074: bipush 0
      // 075: istore 10
      // 077: iload 10
      // 079: ifeq 0a6
      // 07c: aload 0
      // 07d: sipush 11489
      // 080: ldc2_w 2887937908956426124
      // 083: lload 2
      // 084: lxor
      // 085: invokedynamic o (IJ)I bsm=a/GH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08a: bipush 1
      // 08b: anewarray 4
      // 08e: dup_x1
      // 08f: swap
      // 090: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 093: bipush 0
      // 094: swap
      // 095: aastore
      // 096: invokevirtual a/GH.R ([Ljava/lang/Object;)La/W5;
      // 099: goto 0a7
      // 09c: ldc2_w -8052272806536185827
      // 09f: lload 2
      // 0a0: invokedynamic õ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/GH.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a5: athrow
      // 0a6: aconst_null
      // 0a7: astore 11
      // 0a9: iload 6
      // 0ab: aload 0
      // 0ac: lload 4
      // 0ae: aload 7
      // 0b0: aload 8
      // 0b2: fload 9
      // 0b4: bipush 4
      // 0b5: anewarray 4
      // 0b8: dup_x1
      // 0b9: swap
      // 0ba: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0bd: bipush 3
      // 0be: swap
      // 0bf: aastore
      // 0c0: dup_x1
      // 0c1: swap
      // 0c2: bipush 2
      // 0c3: swap
      // 0c4: aastore
      // 0c5: dup_x1
      // 0c6: swap
      // 0c7: bipush 1
      // 0c8: swap
      // 0c9: aastore
      // 0ca: dup_x2
      // 0cb: dup_x2
      // 0cc: pop
      // 0cd: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0d0: bipush 0
      // 0d1: swap
      // 0d2: aastore
      // 0d3: invokevirtual a/GH.F ([Ljava/lang/Object;)La/la;
      // 0d6: astore 12
      // 0d8: ifne 106
      // 0db: aload 12
      // 0dd: invokevirtual a/la.z ()La/IC;
      // 0e0: getstatic a/IC.d La/IC;
      // 0e3: if_acmpeq 16a
      // 0e6: goto 0f3
      // 0e9: ldc2_w -8052272806536185827
      // 0ec: lload 2
      // 0ed: invokedynamic õ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/GH.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f2: athrow
      // 0f3: aload 0
      // 0f4: aload 12
      // 0f6: putfield a/GH.h La/la;
      // 0f9: goto 106
      // 0fc: ldc2_w -8052272806536185827
      // 0ff: lload 2
      // 100: invokedynamic õ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/GH.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 105: athrow
      // 106: aload 12
      // 108: invokevirtual a/la.D ()La/mz;
      // 10b: astore 13
      // 10d: aload 0
      // 10e: getfield a/GH.r Ljava/lang/foreign/MemorySegment;
      // 111: getstatic java/lang/foreign/ValueLayout.JAVA_DOUBLE Ljava/lang/foreign/ValueLayout$OfDouble;
      // 114: lconst_0
      // 115: aload 13
      // 117: getfield a/mz.l D
      // 11a: invokeinterface java/lang/foreign/MemorySegment.setAtIndex (Ljava/lang/foreign/ValueLayout$OfDouble;JD)V 6
      // 11f: aload 0
      // 120: getfield a/GH.r Ljava/lang/foreign/MemorySegment;
      // 123: getstatic java/lang/foreign/ValueLayout.JAVA_DOUBLE Ljava/lang/foreign/ValueLayout$OfDouble;
      // 126: lconst_1
      // 127: aload 13
      // 129: getfield a/mz.W D
      // 12c: invokeinterface java/lang/foreign/MemorySegment.setAtIndex (Ljava/lang/foreign/ValueLayout$OfDouble;JD)V 6
      // 131: aload 0
      // 132: getfield a/GH.r Ljava/lang/foreign/MemorySegment;
      // 135: getstatic java/lang/foreign/ValueLayout.JAVA_DOUBLE Ljava/lang/foreign/ValueLayout$OfDouble;
      // 138: sipush 21348
      // 13b: ldc2_w 1080582383286807485
      // 13e: lload 2
      // 13f: lxor
      // 140: invokedynamic y (IJ)J bsm=a/GH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 145: aload 13
      // 147: getfield a/mz.T D
      // 14a: invokeinterface java/lang/foreign/MemorySegment.setAtIndex (Ljava/lang/foreign/ValueLayout$OfDouble;JD)V 6
      // 14f: aload 12
      // 151: invokevirtual a/la.z ()La/IC;
      // 154: getstatic a/IC.H La/IC;
      // 157: if_acmpne 168
      // 15a: bipush 2
      // 15b: goto 169
      // 15e: ldc2_w -8052272806536185827
      // 161: lload 2
      // 162: invokedynamic õ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/GH.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 167: athrow
      // 168: bipush 1
      // 169: ireturn
      // 16a: aload 11
      // 16c: ifnull 19d
      // 16f: aload 0
      // 170: bipush 3
      // 171: aload 0
      // 172: getfield a/GH.P La/il;
      // 175: aload 11
      // 177: invokeinterface a/il.h (La/W5;)La/CuP; 2
      // 17c: bipush 2
      // 17d: anewarray 4
      // 180: dup_x1
      // 181: swap
      // 182: bipush 1
      // 183: swap
      // 184: aastore
      // 185: dup_x1
      // 186: swap
      // 187: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 18a: bipush 0
      // 18b: swap
      // 18c: aastore
      // 18d: invokevirtual a/GH.S ([Ljava/lang/Object;)V
      // 190: goto 19d
      // 193: ldc2_w -8052272806536185827
      // 196: lload 2
      // 197: invokedynamic õ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/GH.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19c: athrow
      // 19d: bipush 0
      // 19e: ireturn
      // try (39 -> 51): 52 java/lang/RuntimeException
      // try (60 -> 78): 78 java/lang/RuntimeException
      // try (117 -> 122): 123 java/lang/RuntimeException
      // try (118 -> 130): 131 java/lang/RuntimeException
      // try (138 -> 169): 169 java/lang/RuntimeException
      // try (175 -> 197): 198 java/lang/RuntimeException
   }

   private la F(Object[] param1) {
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
      // 004: checkcast a/mz
      // 007: astore 3
      // 008: dup
      // 009: bipush 2
      // 00a: aaload
      // 00b: checkcast a/mz
      // 00e: astore 2
      // 00f: dup
      // 010: bipush 0
      // 011: aaload
      // 012: checkcast java/lang/Long
      // 015: invokevirtual java/lang/Long.longValue ()J
      // 018: lstore 5
      // 01a: pop
      // 01b: getstatic a/GH.a J
      // 01e: lload 5
      // 020: lxor
      // 021: lstore 5
      // 023: ldc2_w 558521253511338669
      // 026: lload 5
      // 028: invokedynamic õ (JJ)Z bsm=a/GH.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02d: aload 0
      // 02e: getfield a/GH.P La/il;
      // 031: aload 3
      // 032: aload 2
      // 033: aload 0
      // 034: getfield a/GH.i La/E3;
      // 037: aload 0
      // 038: getfield a/GH.I La/gA;
      // 03b: aload 0
      // 03c: getfield a/GH.z La/SI;
      // 03f: invokestatic a/y_.Q (La/mz;La/mz;La/E3;La/gA;La/SI;)La/y_;
      // 042: invokeinterface a/il.m (La/y_;)La/lz; 2
      // 047: astore 8
      // 049: istore 7
      // 04b: aload 0
      // 04c: iload 7
      // 04e: ifne 074
      // 051: getfield a/GH.M Z
      // 054: ifeq 07a
      // 057: goto 065
      // 05a: ldc2_w 558698931505065885
      // 05d: lload 5
      // 05f: invokedynamic õ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/GH.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 064: athrow
      // 065: aload 0
      // 066: goto 074
      // 069: ldc2_w 558698931505065885
      // 06c: lload 5
      // 06e: invokedynamic õ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/GH.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 073: athrow
      // 074: getfield a/GH.z La/SI;
      // 077: ifnonnull 088
      // 07a: aload 8
      // 07c: areturn
      // 07d: ldc2_w 558698931505065885
      // 080: lload 5
      // 082: invokedynamic õ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/GH.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 087: athrow
      // 088: new a/W5
      // 08b: dup
      // 08c: aload 3
      // 08d: aload 2
      // 08e: invokespecial a/W5.<init> (La/mz;La/mz;)V
      // 091: aload 0
      // 092: getfield a/GH.G D
      // 095: invokevirtual a/W5.Y (D)La/W5;
      // 098: astore 9
      // 09a: aload 0
      // 09b: getfield a/GH.P La/il;
      // 09e: aload 0
      // 09f: getfield a/GH.z La/SI;
      // 0a2: aload 3
      // 0a3: aload 2
      // 0a4: aload 9
      // 0a6: aload 0
      // 0a7: getfield a/GH.J Ljava/util/function/Predicate;
      // 0aa: aload 1
      // 0ab: bipush 3
      // 0ac: aaload
      // 0ad: checkcast java/lang/Float
      // 0b0: invokevirtual java/lang/Float.floatValue ()F
      // 0b3: invokeinterface a/il.D (La/SI;La/mz;La/mz;La/W5;Ljava/util/function/Predicate;F)La/lh; 7
      // 0b8: astore 10
      // 0ba: aload 10
      // 0bc: ifnull 0fc
      // 0bf: aload 8
      // 0c1: invokevirtual a/la.z ()La/IC;
      // 0c4: getstatic a/IC.d La/IC;
      // 0c7: if_acmpeq 10a
      // 0ca: goto 0d8
      // 0cd: ldc2_w 558698931505065885
      // 0d0: lload 5
      // 0d2: invokedynamic õ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/GH.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d7: athrow
      // 0d8: aload 3
      // 0d9: aload 8
      // 0db: invokevirtual a/la.D ()La/mz;
      // 0de: invokevirtual a/mz.Q (La/mz;)D
      // 0e1: aload 3
      // 0e2: aload 10
      // 0e4: invokevirtual a/lh.D ()La/mz;
      // 0e7: invokevirtual a/mz.Q (La/mz;)D
      // 0ea: dcmpg
      // 0eb: ifge 10a
      // 0ee: goto 0fc
      // 0f1: ldc2_w 558698931505065885
      // 0f4: lload 5
      // 0f6: invokedynamic õ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/GH.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fb: athrow
      // 0fc: aload 8
      // 0fe: areturn
      // 0ff: ldc2_w 558698931505065885
      // 102: lload 5
      // 104: invokedynamic õ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/GH.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 109: athrow
      // 10a: aload 10
      // 10c: areturn
      // try (39 -> 44): 45 java/lang/RuntimeException
      // try (42 -> 50): 51 java/lang/RuntimeException
      // try (55 -> 59): 59 java/lang/RuntimeException
      // try (88 -> 94): 95 java/lang/RuntimeException
      // try (90 -> 109): 110 java/lang/RuntimeException
      // try (99 -> 116): 116 java/lang/RuntimeException
   }

   private boolean T(Object[] param1) {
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
      // 00e: checkcast a/W5
      // 011: astore 2
      // 012: pop
      // 013: getstatic a/GH.a J
      // 016: lload 3
      // 017: lxor
      // 018: lstore 3
      // 019: ldc2_w -3545530848602735099
      // 01c: lload 3
      // 01d: invokedynamic õ (JJ)Z bsm=a/GH.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 022: aload 2
      // 023: getfield a/W5.Z D
      // 026: invokestatic java/lang/Math.floor (D)D
      // 029: d2i
      // 02a: istore 6
      // 02c: istore 5
      // 02e: iload 6
      // 030: aload 2
      // 031: getfield a/W5.U D
      // 034: invokestatic java/lang/Math.floor (D)D
      // 037: d2i
      // 038: if_icmpgt 101
      // 03b: aload 2
      // 03c: getfield a/W5.p D
      // 03f: invokestatic java/lang/Math.floor (D)D
      // 042: d2i
      // 043: iload 5
      // 045: ifeq 102
      // 048: istore 7
      // 04a: iload 7
      // 04c: aload 2
      // 04d: getfield a/W5.I D
      // 050: invokestatic java/lang/Math.floor (D)D
      // 053: d2i
      // 054: if_icmpgt 0f3
      // 057: aload 2
      // 058: getfield a/W5.c D
      // 05b: iload 5
      // 05d: ifeq 042
      // 060: invokestatic java/lang/Math.floor (D)D
      // 063: lload 3
      // 064: lconst_1
      // 065: lcmp
      // 066: ifle 03f
      // 069: d2i
      // 06a: istore 8
      // 06c: iload 8
      // 06e: aload 2
      // 06f: getfield a/W5.D D
      // 072: invokestatic java/lang/Math.floor (D)D
      // 075: d2i
      // 076: if_icmpgt 0e5
      // 079: new a/wX
      // 07c: dup
      // 07d: iload 6
      // 07f: iload 7
      // 081: iload 8
      // 083: invokespecial a/wX.<init> (III)V
      // 086: astore 9
      // 088: iload 5
      // 08a: lload 3
      // 08b: lconst_1
      // 08c: lcmp
      // 08d: ifle 0e2
      // 090: ifeq 0e0
      // 093: iload 5
      // 095: lconst_1
      // 096: lload 3
      // 097: lcmp
      // 098: ifge 0f0
      // 09b: ifeq 0ee
      // 09e: goto 0ab
      // 0a1: ldc2_w -3545523631852607850
      // 0a4: lload 3
      // 0a5: invokedynamic õ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/GH.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0aa: athrow
      // 0ab: aload 0
      // 0ac: getfield a/GH.H La/bf;
      // 0af: aload 9
      // 0b1: invokeinterface a/bf.R (La/wX;)La/i9; 2
      // 0b6: aload 0
      // 0b7: getfield a/GH.H La/bf;
      // 0ba: aload 9
      // 0bc: invokeinterface a/i9.R (La/bf;La/wX;)Z 3
      // 0c1: ifne 0dd
      // 0c4: goto 0d1
      // 0c7: ldc2_w -3545523631852607850
      // 0ca: lload 3
      // 0cb: invokedynamic õ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/GH.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d0: athrow
      // 0d1: bipush 0
      // 0d2: ireturn
      // 0d3: ldc2_w -3545523631852607850
      // 0d6: lload 3
      // 0d7: invokedynamic õ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/GH.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dc: athrow
      // 0dd: iinc 8 1
      // 0e0: iload 5
      // 0e2: ifne 06c
      // 0e5: lload 3
      // 0e6: lconst_0
      // 0e7: lcmp
      // 0e8: ifle 0ee
      // 0eb: iinc 7 1
      // 0ee: iload 5
      // 0f0: ifne 04a
      // 0f3: iinc 6 1
      // 0f6: lload 3
      // 0f7: lconst_1
      // 0f8: lcmp
      // 0f9: ifle 04a
      // 0fc: iload 5
      // 0fe: ifne 02e
      // 101: bipush 1
      // 102: ireturn
      // try (69 -> 81): 82 java/lang/RuntimeException
      // try (75 -> 95): 96 java/lang/RuntimeException
      // try (86 -> 102): 102 java/lang/RuntimeException
   }

   private W5 R(Object[] var1) {
      int var2 = (Integer)var1[0];
      return new W5(this.Q(var2), this.Q(var2 + 1), this.Q(var2 + 2), this.Q(var2 + 3), this.Q(var2 + 4), this.Q(var2 + 5));
   }

   private void S(Object[] var1) {
      CuP var3 = (CuP)var1[1];
      int var2 = (Integer)var1[0];
      this.r.setAtIndex(ValueLayout.JAVA_DOUBLE, var2, var3.hH());
      this.r.setAtIndex(ValueLayout.JAVA_DOUBLE, var2 + 1, var3.hq());
      this.r.setAtIndex(ValueLayout.JAVA_DOUBLE, var2 + 2, var3.hy());
      this.r.setAtIndex(ValueLayout.JAVA_DOUBLE, var2 + 3, var3.hS());
      this.r.setAtIndex(ValueLayout.JAVA_DOUBLE, var2 + 4, var3.dT());
   }

   static {
      long var31 = a ^ 81902854369397L;
      long var33 = var31 ^ 68006575326446L;
      a();
      Cipher var22;
      Cipher var10000 = var22 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var31 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var23 = 1; var23 < 8; var23++) {
         var10003[var23] = (byte)(var31 << var23 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var29 = new String[2];
      int var27 = 0;
      String var26 = "\u0005©`'ñ\u0002d\f©\u009bI»\u0005=î,\u0084×_¥ç\b\u009f\f\u0007ßW\u008c\u009fîg\u008fD7Âu¥¹Û8\u0010®xtg\n\u0015_Ã@TYZ\u001fû|*";
      int var28 = "\u0005©`'ñ\u0002d\f©\u009bI»\u0005=î,\u0084×_¥ç\b\u009f\f\u0007ßW\u008c\u009fîg\u008fD7Âu¥¹Û8\u0010®xtg\n\u0015_Ã@TYZ\u001fû|*".length();
      char var25 = '(';
      int var24 = -1;

      while (true) {
         byte[] var30 = var22.doFinal(var26.substring(++var24, var24 + var25).getBytes("ISO-8859-1"));
         String var48 = a(var30).intern();
         int var10001 = -1;
         var29[var27++] = var48;
         if ((var24 += var25) >= var28) {
            b = var29;
            c = new ConcurrentHashMap();
            j = new HashMap(13);
            Cipher var11;
            var10000 = var11 = Cipher.getInstance("DES/CBC/NoPadding");
            var10002 = SecretKeyFactory.getInstance("DES");
            var10003 = new byte[]{(byte)(var31 >>> 56), 0, 0, 0, 0, 0, 0, 0};

            for (int var12 = 1; var12 < 8; var12++) {
               var10003[var12] = (byte)(var31 << var12 * 8 >>> 56);
            }

            var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
            long[] var17 = new long[9];
            int var14 = 0;
            String var15 = "'è7\u0098Ò·\u0014ëvÃÎÄ`ß\u009aÃÜ\u001f\u0080|Þ|Õ&ì³2ÎD\f7T\u0018ÉÅÛí\u0081\u0091éMõ\"½u\u0002\u0099\u0016'\u0096eEº\u001a\u008b\u009f";
            int var16 = "'è7\u0098Ò·\u0014ëvÃÎÄ`ß\u009aÃÜ\u001f\u0080|Þ|Õ&ì³2ÎD\f7T\u0018ÉÅÛí\u0081\u0091éMõ\"½u\u0002\u0099\u0016'\u0096eEº\u001a\u008b\u009f"
               .length();
            byte var13 = 0;

            label66:
            while (true) {
               var10001 = var13;
               var13 += 8;
               byte[] var18 = var15.substring(var10001, var13).getBytes("ISO-8859-1");
               long[] var39 = var17;
               var10001 = var14++;
               long var51 = (var18[0] & 255L) << 56
                  | (var18[1] & 255L) << 48
                  | (var18[2] & 255L) << 40
                  | (var18[3] & 255L) << 32
                  | (var18[4] & 255L) << 24
                  | (var18[5] & 255L) << 16
                  | (var18[6] & 255L) << 8
                  | var18[7] & 255L;
               byte var55 = -1;

               while (true) {
                  long var19 = var51;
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
                  long var59 = (var21[0] & 255L) << 56
                     | (var21[1] & 255L) << 48
                     | (var21[2] & 255L) << 40
                     | (var21[3] & 255L) << 32
                     | (var21[4] & 255L) << 24
                     | (var21[5] & 255L) << 16
                     | (var21[6] & 255L) << 8
                     | var21[7] & 255L;
                  switch (var55) {
                     case 0:
                        var39[var10001] = var59;
                        if (var13 >= var16) {
                           e = var17;
                           g = new ConcurrentHashMap();
                           O = b<"o">(16528, var31 ^ 6409860457134173726L);
                           f = b<"o">(25906, var31 ^ 5783983610823019451L);
                           o = new HashMap(13);
                           Cipher var0;
                           var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                           var10002 = SecretKeyFactory.getInstance("DES");
                           var10003 = new byte[]{(byte)(var31 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                           for (int var1 = 1; var1 < 8; var1++) {
                              var10003[var1] = (byte)(var31 << var1 * 8 >>> 56);
                           }

                           var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                           long[] var6 = new long[3];
                           int var3 = 0;
                           String var4 = "§\u00029Â;\u0083\u0088\u0004:%SÆ:e¬þ¯p\u008e\u008fPÉ\u009fà";
                           int var5 = "§\u00029Â;\u0083\u0088\u0004:%SÆ:e¬þ¯p\u008e\u008fPÉ\u009fà".length();
                           byte var2 = 0;

                           do {
                              int var46 = var2;
                              var2 += 8;
                              byte[] var7 = var4.substring(var46, var2).getBytes("ISO-8859-1");
                              var46 = var3++;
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
                              var59 = (var10[0] & 255L) << 56
                                 | (var10[1] & 255L) << 48
                                 | (var10[2] & 255L) << 40
                                 | (var10[3] & 255L) << 32
                                 | (var10[4] & 255L) << 24
                                 | (var10[5] & 255L) << 16
                                 | (var10[6] & 255L) << 8
                                 | var10[7] & 255L;
                              byte var58 = -1;
                              var6[var46] = var59;
                           } while (var2 < var5);

                           k = var6;
                           l = new ConcurrentHashMap();

                           label44: {
                              try {
                                 if (!GH.class.desiredAssertionStatus()) {
                                    var41 = true;
                                    break label44;
                                 }
                              } catch (RuntimeException var35) {
                                 throw d<"õ">(var35, -4782669753537505795L, var31);
                              }

                              var41 = false;
                           }

                           m = var41;
                           F = ThreadLocal.withInitial(F4::new);
                           vI.c(GH::A);
                           return;
                        }
                        break;
                     default:
                        var39[var10001] = var59;
                        if (var13 < var16) {
                           continue label66;
                        }

                        var15 = "ÊôG,%\u008f¬cþæÒ/é\u001a\u00172";
                        var16 = "ÊôG,%\u008f¬cþæÒ/é\u001a\u00172".length();
                        var13 = 0;
                  }

                  byte var45 = var13;
                  var13 += 8;
                  var18 = var15.substring(var45, var13).getBytes("ISO-8859-1");
                  var39 = var17;
                  var10001 = var14++;
                  var51 = (var18[0] & 255L) << 56
                     | (var18[1] & 255L) << 48
                     | (var18[2] & 255L) << 40
                     | (var18[3] & 255L) << 32
                     | (var18[4] & 255L) << 24
                     | (var18[5] & 255L) << 16
                     | (var18[6] & 255L) << 8
                     | var18[7] & 255L;
                  var55 = 0;
               }
            }
         }

         var25 = var26.charAt(var24);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 13928;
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
         throw new RuntimeException("a/GH", var11);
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
         throw new RuntimeException("a/GH" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 21292;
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
      Object[] var9 = (Object[])j.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            j.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/GH", var15);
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
         throw new RuntimeException("a/GH" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static long c(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 10392;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = l.get(var14);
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
      long var5 = k[var3];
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
      Object[] var9 = (Object[])o.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            o.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/GH", var15);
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
      var10000 = l.putIfAbsent(var14, var17);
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
         throw new RuntimeException("a/GH" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (s[var4] != null) {
         return var4;
      }

      Object var5 = q[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 45;
         case 1 -> 46;
         case 2 -> 54;
         case 3 -> 7;
         case 4 -> 59;
         case 5 -> 37;
         case 6 -> 14;
         case 7 -> 17;
         case 8 -> 38;
         case 9 -> 58;
         case 10 -> 22;
         case 11 -> 16;
         case 12 -> 15;
         case 13 -> 32;
         case 14 -> 31;
         case 15 -> 10;
         case 16 -> 9;
         case 17 -> 6;
         case 18 -> 3;
         case 19 -> 8;
         case 20 -> 34;
         case 21 -> 23;
         case 22 -> 48;
         case 23 -> 57;
         case 24 -> 44;
         case 25 -> 20;
         case 26 -> 43;
         case 27 -> 41;
         case 28 -> 24;
         case 29 -> 42;
         case 30 -> 13;
         case 31 -> 12;
         case 32 -> 27;
         case 33 -> 11;
         case 34 -> 18;
         case 35 -> 47;
         case 36 -> 52;
         case 37 -> 1;
         case 38 -> 35;
         case 39 -> 39;
         case 40 -> 2;
         case 41 -> 5;
         case 42 -> 25;
         case 43 -> 19;
         case 44 -> 60;
         case 45 -> 56;
         case 46 -> 30;
         case 47 -> 21;
         case 48 -> 36;
         case 49 -> 62;
         case 50 -> 28;
         case 51 -> 4;
         case 52 -> 49;
         case 53 -> 63;
         case 54 -> 61;
         case 55 -> 53;
         case 56 -> 50;
         case 57 -> 0;
         case 58 -> 29;
         case 59 -> 26;
         case 60 -> 40;
         case 61 -> 33;
         case 62 -> 55;
         default -> 51;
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

      s[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      q[0] = "\u0014Xd;";
      q[1] = "u\u0004\n\u0012B4~\u000b\u001b]80m\n\u000b\u0012\u000e4z";
      q[2] = "\u000bOc\u001b";
      q[3] = boolean.class;
      s[3] = "java/lang/Boolean";
      q[4] = "|g}\u0001cWwhlN\u0002Y|ch\u0014";
      q[5] = ",|\b'W\u0005heT{:\u0013\u0015<\u0004-Z]$<\u0013.Yl";
      q[6] = "Lz\u007f#\u0005/\bc#\u007fh\u0018u:s)\bwD:d*\u000bF";
      q[7] = "\u0010[\nn\\s\u0006\u00100d>1\u001e\u0002_2Y:\u0007\u00100v^*\u0011]W}G8~";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = q[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(s[var4], false, GH.class.getClassLoader());
            q[var4] = var5;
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
      Object var5 = q[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = s[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            q[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  q[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(283790887058792L, 0L);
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
      Object var5 = q[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = s[var4];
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
            q[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(283790887058792L, 0L);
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
                  q[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(283790887058792L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 186 && var8 != 208 && var8 != 192 && var8 != 241) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)q[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'p') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 245) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)q[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 186) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 208) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 192) {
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
         throw new RuntimeException("a/GH" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
