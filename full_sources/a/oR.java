package a;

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
import java.util.Objects;
import java.util.UUID;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.jspecify.annotations.Nullable;

public class oR {
   private static boolean k;
   private static W1 Z;
   private static @Nullable G0 U;
   private static long p;
   private static long T;
   private static long Q;
   private static long P;
   private static long C;
   private static long c;
   private static long l;
   private static long j;
   private static long m;
   private static long A;
   private static long R;
   private static long e;
   private static long I;
   private static long r;
   private static long g;
   private static long b;
   private static long d;
   private static long W;
   private static long z;
   private static float J;
   private static long O;
   private static long H;
   private static long s;
   private static long h;
   private static long v;
   private static long N;
   private static long y;
   private static long x;
   private static long V;
   private static long S;
   private static long o;
   private static long u;
   private static jr n;
   private static final W_ w;
   private static @Nullable r8 D;
   private static final long a = odd.sO(MethodHandles.lookup().lookupClass());
   private static final long f;
   private static final long[] i;
   private static final ConcurrentMap q;
   private static final Map t;
   private static final Object[] B = new Object[12];
   private static final String[] E = new String[12];

   public static jr E() {
      return n;
   }

   public static boolean e() {
      return k;
   }

   public static void v(W1 param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/oR.a J
      // 03: ldc2_w 64974382560530
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -3166834231910535412
      // 0b: lload 1
      // 0c: invokedynamic m (JJ)[La/AY; bsm=a/oR.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: aload 0
      // 13: aload 3
      // 14: ifnonnull 42
      // 17: aconst_null
      // 18: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 1b: checkcast a/W1
      // 1e: putstatic a/oR.Z La/W1;
      // 21: getstatic a/oR.k Z
      // 24: ifeq 47
      // 27: goto 34
      // 2a: ldc2_w -3166701540572561331
      // 2d: lload 1
      // 2e: invokedynamic m (Ljava/lang/Object;JJ)La/Pl; bsm=a/oR.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33: athrow
      // 34: aload 0
      // 35: goto 42
      // 38: ldc2_w -3166701540572561331
      // 3b: lload 1
      // 3c: invokedynamic m (Ljava/lang/Object;JJ)La/Pl; bsm=a/oR.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41: athrow
      // 42: invokeinterface a/W1.W ()V 1
      // 47: return
      // try (8 -> 17): 18 a/Pl
      // try (11 -> 23): 24 a/Pl
   }

   public static void v() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/oR.a J
      // 03: ldc2_w 63423854793957
      // 06: lxor
      // 07: lstore 0
      // 08: lload 0
      // 09: dup2
      // 0a: ldc2_w 110040401143326
      // 0d: lxor
      // 0e: lstore 2
      // 0f: pop2
      // 10: ldc2_w -722221099906707717
      // 13: lload 0
      // 14: invokedynamic m (JJ)[La/AY; bsm=a/oR.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19: astore 4
      // 1b: getstatic a/oR.k Z
      // 1e: aload 4
      // 20: ifnonnull 34
      // 23: ifne 37
      // 26: goto 33
      // 29: ldc2_w -722089911807270470
      // 2c: lload 0
      // 2d: invokedynamic m (Ljava/lang/Object;JJ)La/Pl; bsm=a/oR.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32: athrow
      // 33: bipush 1
      // 34: goto 38
      // 37: bipush 0
      // 38: putstatic a/oR.k Z
      // 3b: aload 4
      // 3d: ifnonnull 8e
      // 40: getstatic a/oR.k Z
      // 43: ifeq 71
      // 46: goto 53
      // 49: ldc2_w -722089911807270470
      // 4c: lload 0
      // 4d: invokedynamic m (Ljava/lang/Object;JJ)La/Pl; bsm=a/oR.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 52: athrow
      // 53: bipush 0
      // 54: anewarray 4
      // 57: invokestatic a/oR.U ([Ljava/lang/Object;)La/W1;
      // 5a: invokeinterface a/W1.W ()V 1
      // 5f: aload 4
      // 61: ifnull a2
      // 64: goto 71
      // 67: ldc2_w -722089911807270470
      // 6a: lload 0
      // 6b: invokedynamic m (Ljava/lang/Object;JJ)La/Pl; bsm=a/oR.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 70: athrow
      // 71: bipush 0
      // 72: anewarray 4
      // 75: invokestatic a/oR.U ([Ljava/lang/Object;)La/W1;
      // 78: invokeinterface a/W1.h ()V 1
      // 7d: aconst_null
      // 7e: putstatic a/oR.D La/r8;
      // 81: goto 8e
      // 84: ldc2_w -722089911807270470
      // 87: lload 0
      // 88: invokedynamic m (Ljava/lang/Object;JJ)La/Pl; bsm=a/oR.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8d: athrow
      // 8e: getstatic a/oR.w La/W_;
      // 91: lload 2
      // 92: bipush 1
      // 93: anewarray 4
      // 96: dup_x2
      // 97: dup_x2
      // 98: pop
      // 99: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 9c: bipush 0
      // 9d: swap
      // 9e: aastore
      // 9f: invokevirtual a/W_.V ([Ljava/lang/Object;)V
      // a2: return
      // try (14 -> 18): 19 a/Pl
      // try (26 -> 31): 32 a/Pl
      // try (29 -> 42): 43 a/Pl
      // try (36 -> 53): 54 a/Pl
   }

   public static void P() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/oR.a J
      // 03: ldc2_w 124915090313736
      // 06: lxor
      // 07: lstore 0
      // 08: lload 0
      // 09: dup2
      // 0a: ldc2_w 50537426216535
      // 0d: lxor
      // 0e: lstore 2
      // 0f: pop2
      // 10: ldc2_w -930152136027355114
      // 13: lload 0
      // 14: invokedynamic m (JJ)[La/AY; bsm=a/oR.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19: astore 4
      // 1b: getstatic a/oR.k Z
      // 1e: ifne 2c
      // 21: return
      // 22: ldc2_w -930038136655468713
      // 25: lload 0
      // 26: invokedynamic m (Ljava/lang/Object;JJ)La/Pl; bsm=a/oR.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b: athrow
      // 2c: bipush 0
      // 2d: anewarray 4
      // 30: invokestatic a/oR.U ([Ljava/lang/Object;)La/W1;
      // 33: astore 5
      // 35: aload 5
      // 37: getstatic a/oR.w La/W_;
      // 3a: invokeinterface a/W1.F (La/QH;)V 2
      // 3f: getstatic a/oR.w La/W_;
      // 42: lload 2
      // 43: bipush 1
      // 44: anewarray 4
      // 47: dup_x2
      // 48: dup_x2
      // 49: pop
      // 4a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 4d: bipush 0
      // 4e: swap
      // 4f: aastore
      // 50: invokevirtual a/W_.L ([Ljava/lang/Object;)V
      // 53: aload 5
      // 55: invokeinterface a/W1.P ()V 1
      // 5a: aload 5
      // 5c: getstatic a/oR.w La/W_;
      // 5f: bipush 0
      // 60: anewarray 4
      // 63: invokevirtual a/W_.Y ([Ljava/lang/Object;)La/Qe;
      // 66: invokeinterface a/W1.R (La/Qe;)La/r8; 2
      // 6b: putstatic a/oR.D La/r8;
      // 6e: getstatic a/oR.U La/G0;
      // 71: astore 6
      // 73: aload 6
      // 75: ifnull d3
      // 78: getstatic a/oR.p J
      // 7b: aload 4
      // 7d: ifnonnull bf
      // 80: goto 8d
      // 83: ldc2_w -930038136655468713
      // 86: lload 0
      // 87: invokedynamic m (Ljava/lang/Object;JJ)La/Pl; bsm=a/oR.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8c: athrow
      // 8d: getstatic a/oR.w La/W_;
      // 90: bipush 0
      // 91: anewarray 4
      // 94: invokevirtual a/W_.W ([Ljava/lang/Object;)J
      // 97: lcmp
      // 98: ifeq d3
      // 9b: goto a8
      // 9e: ldc2_w -930038136655468713
      // a1: lload 0
      // a2: invokedynamic m (Ljava/lang/Object;JJ)La/Pl; bsm=a/oR.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a7: athrow
      // a8: getstatic a/oR.w La/W_;
      // ab: bipush 0
      // ac: anewarray 4
      // af: invokevirtual a/W_.W ([Ljava/lang/Object;)J
      // b2: goto bf
      // b5: ldc2_w -930038136655468713
      // b8: lload 0
      // b9: invokedynamic m (Ljava/lang/Object;JJ)La/Pl; bsm=a/oR.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // be: athrow
      // bf: putstatic a/oR.p J
      // c2: aload 6
      // c4: getstatic a/oR.w La/W_;
      // c7: bipush 0
      // c8: anewarray 4
      // cb: invokevirtual a/W_.j ([Ljava/lang/Object;)La/op;
      // ce: invokeinterface a/G0.U (La/op;)V 2
      // d3: return
      // try (14 -> 17): 17 a/Pl
      // try (51 -> 56): 57 a/Pl
      // try (53 -> 67): 68 a/Pl
      // try (61 -> 76): 77 a/Pl
   }

   public static void m(G0 var0) {
      U = Objects.requireNonNull(var0, null);
   }

   public static void Y() {
      try {
         if (D != null) {
            U(new Object[0]).G(D);
            D = null;
         }
      } catch (Pl var0) {
         throw a(var0);
      }
   }

   public static void p() {
      try {
         if (k) {
            S = System.nanoTime();
         }
      } catch (Pl var0) {
         throw a(var0);
      }
   }

   public static void K() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/oR.a J
      // 03: ldc2_w 107328327512419
      // 06: lxor
      // 07: lstore 0
      // 08: ldc2_w -3423721368237839491
      // 0b: lload 0
      // 0c: invokedynamic m (JJ)[La/AY; bsm=a/oR.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 2
      // 12: getstatic a/oR.S J
      // 15: aload 2
      // 16: ifnonnull 51
      // 19: lconst_0
      // 1a: lcmp
      // 1b: ifne 36
      // 1e: goto 2b
      // 21: ldc2_w -3423642541829553092
      // 24: lload 0
      // 25: invokedynamic m (Ljava/lang/Object;JJ)La/Pl; bsm=a/oR.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a: athrow
      // 2b: return
      // 2c: ldc2_w -3423642541829553092
      // 2f: lload 0
      // 30: invokedynamic m (Ljava/lang/Object;JJ)La/Pl; bsm=a/oR.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: athrow
      // 36: getstatic a/oR.w La/W_;
      // 39: invokestatic java/lang/System.nanoTime ()J
      // 3c: getstatic a/oR.S J
      // 3f: lsub
      // 40: bipush 1
      // 41: anewarray 4
      // 44: dup_x2
      // 45: dup_x2
      // 46: pop
      // 47: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 4a: bipush 0
      // 4b: swap
      // 4c: aastore
      // 4d: invokevirtual a/W_.t ([Ljava/lang/Object;)V
      // 50: lconst_0
      // 51: putstatic a/oR.S J
      // 54: return
      // try (8 -> 14): 15 a/Pl
      // try (11 -> 20): 20 a/Pl
   }

   public static long X(Object var0) {
      long var1 = a ^ 118714694915840L;
      long var3 = var1 ^ 78157054288874L;
      long var5 = var1 ^ 5310784812282L;

      Qe var10000;
      label31: {
         try {
            if (k) {
               var10000 = w.v(new Object[]{var0, var5});
               break label31;
            }
         } catch (Pl var9) {
            throw b<"m">(var9, 8511747608823734879L, var1);
         }

         var10000 = null;
      }

      Qe var7 = var10000;

      try {
         if (var7 == null) {
            return a<"x">(1899, 7866534062453601123L ^ var1);
         }
      } catch (Pl var8) {
         throw b<"m">(var8, 8511747608823734879L, var1);
      }

      return w.R(new Object[]{var7, var3});
   }

   public static void D(long var0) {
      long var2 = a ^ 5496131863510L;
      long var4 = var2 ^ 82557495034621L;
      W_ var10000 = w;
      Object[] var10004 = new Object[]{null, var4};
      var10004[0] = var0;
      var10000.S(var10004);
   }

   public static void s(String param0, Runnable param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/oR.a J
      // 03: ldc2_w 122371971487361
      // 06: lxor
      // 07: lstore 2
      // 08: lload 2
      // 09: dup2
      // 0a: ldc2_w 119763948167332
      // 0d: lxor
      // 0e: lstore 4
      // 10: dup2
      // 11: ldc2_w 109588136855710
      // 14: lxor
      // 15: lstore 6
      // 17: pop2
      // 18: ldc2_w 4007765343449975967
      // 1b: lload 2
      // 1c: invokedynamic m (JJ)[La/AY; bsm=a/oR.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21: astore 8
      // 23: getstatic a/oR.k Z
      // 26: ifeq 51
      // 29: getstatic a/oR.w La/W_;
      // 2c: aload 0
      // 2d: lload 4
      // 2f: bipush 2
      // 30: anewarray 4
      // 33: dup_x2
      // 34: dup_x2
      // 35: pop
      // 36: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 39: bipush 1
      // 3a: swap
      // 3b: aastore
      // 3c: dup_x1
      // 3d: swap
      // 3e: bipush 0
      // 3f: swap
      // 40: aastore
      // 41: invokevirtual a/W_.R ([Ljava/lang/Object;)La/Qe;
      // 44: goto 52
      // 47: ldc2_w 4007862725188543454
      // 4a: lload 2
      // 4b: invokedynamic m (Ljava/lang/Object;JJ)La/Pl; bsm=a/oR.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50: athrow
      // 51: aconst_null
      // 52: astore 9
      // 54: aload 8
      // 56: ifnonnull 9b
      // 59: aload 9
      // 5b: ifnonnull 7c
      // 5e: goto 6b
      // 61: ldc2_w 4007862725188543454
      // 64: lload 2
      // 65: invokedynamic m (Ljava/lang/Object;JJ)La/Pl; bsm=a/oR.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6a: athrow
      // 6b: aload 1
      // 6c: invokeinterface java/lang/Runnable.run ()V 1
      // 71: return
      // 72: ldc2_w 4007862725188543454
      // 75: lload 2
      // 76: invokedynamic m (Ljava/lang/Object;JJ)La/Pl; bsm=a/oR.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7b: athrow
      // 7c: aload 9
      // 7e: lload 6
      // 80: aload 1
      // 81: bipush 3
      // 82: anewarray 4
      // 85: dup_x1
      // 86: swap
      // 87: bipush 2
      // 88: swap
      // 89: aastore
      // 8a: dup_x2
      // 8b: dup_x2
      // 8c: pop
      // 8d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 90: bipush 1
      // 91: swap
      // 92: aastore
      // 93: dup_x1
      // 94: swap
      // 95: bipush 0
      // 96: swap
      // 97: aastore
      // 98: invokestatic a/oR.h ([Ljava/lang/Object;)V
      // 9b: return
      // try (18 -> 39): 39 a/Pl
      // try (45 -> 49): 50 a/Pl
      // try (47 -> 57): 57 a/Pl
   }

   public static Runnable w(Runnable var0) {
      long var1 = a ^ 55123692901012L;
      long var3 = var1 ^ 43835522728554L;

      Qe var10000;
      label31: {
         try {
            if (k) {
               var10000 = w.d(new Object[]{var3});
               break label31;
            }
         } catch (Pl var7) {
            throw b<"m">(var7, 8325911615591557067L, var1);
         }

         var10000 = null;
      }

      Qe var5 = var10000;

      try {
         if (var5 == null) {
            return var0;
         }
      } catch (Pl var6) {
         throw b<"m">(var6, 8325911615591557067L, var1);
      }

      return new OZ(var5, var0);
   }

   public static void d() {
      T++;
   }

   public static void M() {
      Q++;
   }

   public static void R() {
      P++;
   }

   public static void S() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/oR.a J
      // 03: ldc2_w 47560945574964
      // 06: lxor
      // 07: lstore 0
      // 08: lload 0
      // 09: dup2
      // 0a: ldc2_w 105009268614874
      // 0d: lxor
      // 0e: lstore 2
      // 0f: pop2
      // 10: ldc2_w 372450024045755946
      // 13: lload 0
      // 14: invokedynamic m (JJ)[La/AY; bsm=a/oR.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19: astore 4
      // 1b: aload 4
      // 1d: getstatic a/oR.C J
      // 20: lconst_1
      // 21: ladd
      // 22: putstatic a/oR.C J
      // 25: ifnonnull 5a
      // 28: getstatic a/oR.k Z
      // 2b: ifne 46
      // 2e: goto 3b
      // 31: ldc2_w 372547403234169195
      // 34: lload 0
      // 35: invokedynamic m (Ljava/lang/Object;JJ)La/Pl; bsm=a/oR.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a: athrow
      // 3b: return
      // 3c: ldc2_w 372547403234169195
      // 3f: lload 0
      // 40: invokedynamic m (Ljava/lang/Object;JJ)La/Pl; bsm=a/oR.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45: athrow
      // 46: getstatic a/oR.w La/W_;
      // 49: lload 2
      // 4a: bipush 1
      // 4b: anewarray 4
      // 4e: dup_x2
      // 4f: dup_x2
      // 50: pop
      // 51: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 54: bipush 0
      // 55: swap
      // 56: aastore
      // 57: invokevirtual a/W_.A ([Ljava/lang/Object;)V
      // 5a: return
      // try (14 -> 22): 23 a/Pl
      // try (20 -> 28): 28 a/Pl
   }

   public static void q() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/oR.a J
      // 03: ldc2_w 57729284109466
      // 06: lxor
      // 07: lstore 0
      // 08: lload 0
      // 09: dup2
      // 0a: ldc2_w 14555013266193
      // 0d: lxor
      // 0e: lstore 2
      // 0f: pop2
      // 10: ldc2_w -3060993563766952316
      // 13: lload 0
      // 14: invokedynamic m (JJ)[La/AY; bsm=a/oR.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19: astore 4
      // 1b: aload 4
      // 1d: getstatic a/oR.c J
      // 20: lconst_1
      // 21: ladd
      // 22: putstatic a/oR.c J
      // 25: ifnonnull 5a
      // 28: getstatic a/oR.k Z
      // 2b: ifne 46
      // 2e: goto 3b
      // 31: ldc2_w -3060879691902058043
      // 34: lload 0
      // 35: invokedynamic m (Ljava/lang/Object;JJ)La/Pl; bsm=a/oR.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a: athrow
      // 3b: return
      // 3c: ldc2_w -3060879691902058043
      // 3f: lload 0
      // 40: invokedynamic m (Ljava/lang/Object;JJ)La/Pl; bsm=a/oR.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45: athrow
      // 46: getstatic a/oR.w La/W_;
      // 49: lload 2
      // 4a: bipush 1
      // 4b: anewarray 4
      // 4e: dup_x2
      // 4f: dup_x2
      // 50: pop
      // 51: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 54: bipush 0
      // 55: swap
      // 56: aastore
      // 57: invokevirtual a/W_.K ([Ljava/lang/Object;)V
      // 5a: return
      // try (14 -> 22): 23 a/Pl
      // try (20 -> 28): 28 a/Pl
   }

   public static void f() {
      l++;
   }

   public static void W() {
      v++;
   }

   public static void V() {
      N++;
   }

   public static void T() {
      y++;
   }

   public static void l() {
      x++;
   }

   public static void o() {
      V++;
   }

   public static void D(int var0, int var1) {
      A += var0;
      R += var1;
   }

   public static void w(int var0) {
      m += var0;
   }

   public static void j(int param0, int param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/oR.a J
      // 03: ldc2_w 36465273876273
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 1021823680799520047
      // 0b: lload 2
      // 0c: invokedynamic m (JJ)[La/AY; bsm=a/oR.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 4
      // 13: getstatic a/oR.j J
      // 16: aload 4
      // 18: ifnonnull 44
      // 1b: iload 0
      // 1c: i2l
      // 1d: ladd
      // 1e: putstatic a/oR.j J
      // 21: iload 1
      // 22: ifle 47
      // 25: goto 32
      // 28: ldc2_w 1021903184470366830
      // 2b: lload 2
      // 2c: invokedynamic m (Ljava/lang/Object;JJ)La/Pl; bsm=a/oR.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31: athrow
      // 32: getstatic a/oR.e J
      // 35: lconst_1
      // 36: ladd
      // 37: goto 44
      // 3a: ldc2_w 1021903184470366830
      // 3d: lload 2
      // 3e: invokedynamic m (Ljava/lang/Object;JJ)La/Pl; bsm=a/oR.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43: athrow
      // 44: putstatic a/oR.e J
      // 47: return
      // try (8 -> 17): 18 a/Pl
      // try (11 -> 25): 26 a/Pl
   }

   public static void Q() {
      I++;
   }

   public static void B() {
      r++;
   }

   public static void N() {
      g++;
   }

   public static void g() {
      b++;
   }

   public static void M(float var0) {
      d++;
      J = var0;
   }

   public static void k(boolean param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/oR.a J
      // 03: ldc2_w 13942487741326
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 5949557186959403408
      // 0b: lload 1
      // 0c: invokedynamic m (JJ)[La/AY; bsm=a/oR.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: getstatic a/oR.W J
      // 15: aload 3
      // 16: ifnonnull 41
      // 19: lconst_1
      // 1a: ladd
      // 1b: putstatic a/oR.W J
      // 1e: iload 0
      // 1f: ifeq 44
      // 22: goto 2f
      // 25: ldc2_w 5949723552181061329
      // 28: lload 1
      // 29: invokedynamic m (Ljava/lang/Object;JJ)La/Pl; bsm=a/oR.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e: athrow
      // 2f: getstatic a/oR.z J
      // 32: lconst_1
      // 33: ladd
      // 34: goto 41
      // 37: ldc2_w 5949723552181061329
      // 3a: lload 1
      // 3b: invokedynamic m (Ljava/lang/Object;JJ)La/Pl; bsm=a/oR.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40: athrow
      // 41: putstatic a/oR.z J
      // 44: return
      // try (8 -> 16): 17 a/Pl
      // try (11 -> 24): 25 a/Pl
   }

   public static void I(long param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/oR.a J
      // 03: ldc2_w 92033155844970
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -1552249115476307596
      // 0b: lload 2
      // 0c: invokedynamic m (JJ)[La/AY; bsm=a/oR.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 4
      // 13: getstatic a/oR.k Z
      // 16: aload 4
      // 18: ifnonnull 4d
      // 1b: ifeq 50
      // 1e: goto 2b
      // 21: ldc2_w -1552065021032284619
      // 24: lload 2
      // 25: invokedynamic m (Ljava/lang/Object;JJ)La/Pl; bsm=a/oR.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a: athrow
      // 2b: lload 0
      // 2c: aload 4
      // 2e: ifnonnull 5e
      // 31: goto 3e
      // 34: ldc2_w -1552065021032284619
      // 37: lload 2
      // 38: invokedynamic m (Ljava/lang/Object;JJ)La/Pl; bsm=a/oR.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d: athrow
      // 3e: lconst_0
      // 3f: lcmp
      // 40: goto 4d
      // 43: ldc2_w -1552065021032284619
      // 46: lload 2
      // 47: invokedynamic m (Ljava/lang/Object;JJ)La/Pl; bsm=a/oR.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c: athrow
      // 4d: ifge 51
      // 50: return
      // 51: getstatic a/oR.O J
      // 54: lconst_1
      // 55: ladd
      // 56: putstatic a/oR.O J
      // 59: getstatic a/oR.H J
      // 5c: lload 0
      // 5d: ladd
      // 5e: putstatic a/oR.H J
      // 61: return
      // try (8 -> 12): 13 a/Pl
      // try (11 -> 20): 21 a/Pl
      // try (17 -> 27): 28 a/Pl
   }

   public static void N(long param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/oR.a J
      // 03: ldc2_w 8822632279898
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -3583433647521401532
      // 0b: lload 2
      // 0c: invokedynamic m (JJ)[La/AY; bsm=a/oR.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 4
      // 13: getstatic a/oR.k Z
      // 16: aload 4
      // 18: ifnonnull 4d
      // 1b: ifeq 50
      // 1e: goto 2b
      // 21: ldc2_w -3583265908445111803
      // 24: lload 2
      // 25: invokedynamic m (Ljava/lang/Object;JJ)La/Pl; bsm=a/oR.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a: athrow
      // 2b: lload 0
      // 2c: aload 4
      // 2e: ifnonnull 6c
      // 31: goto 3e
      // 34: ldc2_w -3583265908445111803
      // 37: lload 2
      // 38: invokedynamic m (Ljava/lang/Object;JJ)La/Pl; bsm=a/oR.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d: athrow
      // 3e: lconst_0
      // 3f: lcmp
      // 40: goto 4d
      // 43: ldc2_w -3583265908445111803
      // 46: lload 2
      // 47: invokedynamic m (Ljava/lang/Object;JJ)La/Pl; bsm=a/oR.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c: athrow
      // 4d: ifge 51
      // 50: return
      // 51: getstatic a/oR.s J
      // 54: lconst_1
      // 55: ladd
      // 56: putstatic a/oR.s J
      // 59: getstatic a/oR.h J
      // 5c: lload 0
      // 5d: sipush 9908
      // 60: ldc2_w 2289875463389227751
      // 63: lload 2
      // 64: lxor
      // 65: invokedynamic x (IJ)J bsm=a/oR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6a: lmul
      // 6b: ladd
      // 6c: putstatic a/oR.h J
      // 6f: return
      // try (8 -> 12): 13 a/Pl
      // try (11 -> 20): 21 a/Pl
      // try (17 -> 27): 28 a/Pl
   }

   public static void D(j_ param0, mU param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/oR.a J
      // 003: ldc2_w 4791199920354
      // 006: lxor
      // 007: lstore 2
      // 008: bipush 0
      // 009: anewarray 4
      // 00c: invokestatic a/oR.U ([Ljava/lang/Object;)La/W1;
      // 00f: astore 5
      // 011: aload 5
      // 013: getstatic a/oR.D La/r8;
      // 016: invokeinterface a/W1.G (La/r8;)V 2
      // 01b: aconst_null
      // 01c: putstatic a/oR.D La/r8;
      // 01f: aload 5
      // 021: invokeinterface a/W1.Y ()V 1
      // 026: aload 5
      // 028: getstatic a/oR.w La/W_;
      // 02b: invokeinterface a/W1.F (La/QH;)V 2
      // 030: aload 1
      // 031: invokevirtual a/mU.BC ()J
      // 034: getstatic a/oR.o J
      // 037: lsub
      // 038: lstore 6
      // 03a: aload 1
      // 03b: invokevirtual a/mU.BG ()J
      // 03e: getstatic a/oR.u J
      // 041: lsub
      // 042: lstore 8
      // 044: aload 1
      // 045: invokevirtual a/mU.BC ()J
      // 048: putstatic a/oR.o J
      // 04b: aload 1
      // 04c: invokevirtual a/mU.BG ()J
      // 04f: putstatic a/oR.u J
      // 052: new a/jr
      // 055: dup
      // 056: getstatic a/oR.T J
      // 059: getstatic a/oR.Q J
      // 05c: getstatic a/oR.P J
      // 05f: getstatic a/oR.C J
      // 062: getstatic a/oR.c J
      // 065: getstatic a/oR.l J
      // 068: getstatic a/oR.j J
      // 06b: getstatic a/oR.m J
      // 06e: getstatic a/oR.A J
      // 071: getstatic a/oR.R J
      // 074: getstatic a/oR.e J
      // 077: getstatic a/oR.I J
      // 07a: getstatic a/oR.r J
      // 07d: getstatic a/oR.g J
      // 080: getstatic a/oR.b J
      // 083: getstatic a/oR.d J
      // 086: getstatic a/oR.W J
      // 089: getstatic a/oR.z J
      // 08c: getstatic a/oR.J F
      // 08f: getstatic a/oR.O J
      // 092: getstatic a/oR.H J
      // 095: getstatic a/oR.s J
      // 098: getstatic a/oR.h J
      // 09b: getstatic a/oR.v J
      // 09e: getstatic a/oR.N J
      // 0a1: getstatic a/oR.y J
      // 0a4: getstatic a/oR.x J
      // 0a7: getstatic a/oR.V J
      // 0aa: aload 0
      // 0ab: invokevirtual a/j_.tA ()J
      // 0ae: aload 0
      // 0af: invokevirtual a/j_.ST ()I
      // 0b2: aload 0
      // 0b3: invokevirtual a/j_.SG ()I
      // 0b6: aload 0
      // 0b7: invokevirtual a/j_.Sn ()I
      // 0ba: aload 0
      // 0bb: invokevirtual a/j_.tZ ()J
      // 0be: lload 6
      // 0c0: lload 8
      // 0c2: aload 1
      // 0c3: invokevirtual a/mU._B ()I
      // 0c6: invokespecial a/jr.<init> (JJJJJJJJJJJJJJJJJJFJJJJJJJJJJIIIJJJI)V
      // 0c9: putstatic a/oR.n La/jr;
      // 0cc: sipush 12714
      // 0cf: ldc2_w 4379611223858782787
      // 0d2: lload 2
      // 0d3: lxor
      // 0d4: invokedynamic x (IJ)J bsm=a/oR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d9: putstatic a/oR.T J
      // 0dc: sipush 12714
      // 0df: ldc2_w 4379611223858782787
      // 0e2: lload 2
      // 0e3: lxor
      // 0e4: invokedynamic x (IJ)J bsm=a/oR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e9: putstatic a/oR.Q J
      // 0ec: sipush 12714
      // 0ef: ldc2_w 4379611223858782787
      // 0f2: lload 2
      // 0f3: lxor
      // 0f4: invokedynamic x (IJ)J bsm=a/oR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f9: putstatic a/oR.P J
      // 0fc: sipush 12714
      // 0ff: ldc2_w 4379611223858782787
      // 102: lload 2
      // 103: lxor
      // 104: invokedynamic x (IJ)J bsm=a/oR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 109: putstatic a/oR.C J
      // 10c: sipush 12714
      // 10f: ldc2_w 4379611223858782787
      // 112: lload 2
      // 113: lxor
      // 114: invokedynamic x (IJ)J bsm=a/oR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 119: putstatic a/oR.c J
      // 11c: sipush 12714
      // 11f: ldc2_w 4379611223858782787
      // 122: lload 2
      // 123: lxor
      // 124: invokedynamic x (IJ)J bsm=a/oR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 129: putstatic a/oR.l J
      // 12c: sipush 12714
      // 12f: ldc2_w 4379611223858782787
      // 132: lload 2
      // 133: lxor
      // 134: invokedynamic x (IJ)J bsm=a/oR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 139: putstatic a/oR.j J
      // 13c: sipush 12714
      // 13f: ldc2_w 4379611223858782787
      // 142: lload 2
      // 143: lxor
      // 144: invokedynamic x (IJ)J bsm=a/oR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 149: putstatic a/oR.m J
      // 14c: sipush 12714
      // 14f: ldc2_w 4379611223858782787
      // 152: lload 2
      // 153: lxor
      // 154: invokedynamic x (IJ)J bsm=a/oR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 159: putstatic a/oR.A J
      // 15c: sipush 12714
      // 15f: ldc2_w 4379611223858782787
      // 162: lload 2
      // 163: lxor
      // 164: invokedynamic x (IJ)J bsm=a/oR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 169: putstatic a/oR.R J
      // 16c: sipush 12714
      // 16f: ldc2_w 4379611223858782787
      // 172: lload 2
      // 173: lxor
      // 174: invokedynamic x (IJ)J bsm=a/oR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 179: putstatic a/oR.e J
      // 17c: sipush 12714
      // 17f: ldc2_w 4379611223858782787
      // 182: lload 2
      // 183: lxor
      // 184: invokedynamic x (IJ)J bsm=a/oR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 189: putstatic a/oR.I J
      // 18c: sipush 12714
      // 18f: ldc2_w 4379611223858782787
      // 192: lload 2
      // 193: lxor
      // 194: invokedynamic x (IJ)J bsm=a/oR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 199: putstatic a/oR.r J
      // 19c: sipush 12714
      // 19f: ldc2_w 4379611223858782787
      // 1a2: lload 2
      // 1a3: lxor
      // 1a4: invokedynamic x (IJ)J bsm=a/oR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a9: putstatic a/oR.g J
      // 1ac: sipush 12714
      // 1af: ldc2_w 4379611223858782787
      // 1b2: lload 2
      // 1b3: lxor
      // 1b4: invokedynamic x (IJ)J bsm=a/oR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b9: putstatic a/oR.b J
      // 1bc: sipush 12714
      // 1bf: ldc2_w 4379611223858782787
      // 1c2: lload 2
      // 1c3: lxor
      // 1c4: invokedynamic x (IJ)J bsm=a/oR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c9: putstatic a/oR.d J
      // 1cc: sipush 12714
      // 1cf: ldc2_w 4379611223858782787
      // 1d2: lload 2
      // 1d3: lxor
      // 1d4: invokedynamic x (IJ)J bsm=a/oR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d9: putstatic a/oR.W J
      // 1dc: sipush 12714
      // 1df: ldc2_w 4379611223858782787
      // 1e2: lload 2
      // 1e3: lxor
      // 1e4: invokedynamic x (IJ)J bsm=a/oR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e9: putstatic a/oR.z J
      // 1ec: fconst_0
      // 1ed: putstatic a/oR.J F
      // 1f0: sipush 12714
      // 1f3: ldc2_w 4379611223858782787
      // 1f6: lload 2
      // 1f7: lxor
      // 1f8: invokedynamic x (IJ)J bsm=a/oR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fd: putstatic a/oR.O J
      // 200: sipush 12714
      // 203: ldc2_w 4379611223858782787
      // 206: lload 2
      // 207: lxor
      // 208: invokedynamic x (IJ)J bsm=a/oR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20d: putstatic a/oR.H J
      // 210: sipush 12714
      // 213: ldc2_w 4379611223858782787
      // 216: lload 2
      // 217: lxor
      // 218: invokedynamic x (IJ)J bsm=a/oR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21d: putstatic a/oR.s J
      // 220: sipush 12714
      // 223: ldc2_w 4379611223858782787
      // 226: lload 2
      // 227: lxor
      // 228: invokedynamic x (IJ)J bsm=a/oR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22d: putstatic a/oR.h J
      // 230: ldc2_w -3315464849851028740
      // 233: lload 2
      // 234: invokedynamic m (JJ)[La/AY; bsm=a/oR.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 239: sipush 12714
      // 23c: ldc2_w 4379611223858782787
      // 23f: lload 2
      // 240: lxor
      // 241: invokedynamic x (IJ)J bsm=a/oR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 246: putstatic a/oR.v J
      // 249: sipush 12714
      // 24c: ldc2_w 4379611223858782787
      // 24f: lload 2
      // 250: lxor
      // 251: invokedynamic x (IJ)J bsm=a/oR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 256: putstatic a/oR.N J
      // 259: sipush 12714
      // 25c: ldc2_w 4379611223858782787
      // 25f: lload 2
      // 260: lxor
      // 261: invokedynamic x (IJ)J bsm=a/oR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 266: putstatic a/oR.y J
      // 269: sipush 12714
      // 26c: ldc2_w 4379611223858782787
      // 26f: lload 2
      // 270: lxor
      // 271: invokedynamic x (IJ)J bsm=a/oR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 276: putstatic a/oR.x J
      // 279: sipush 12714
      // 27c: ldc2_w 4379611223858782787
      // 27f: lload 2
      // 280: lxor
      // 281: invokedynamic x (IJ)J bsm=a/oR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 286: putstatic a/oR.V J
      // 289: astore 4
      // 28b: getstatic a/oR.U La/G0;
      // 28e: astore 10
      // 290: getstatic a/oR.k Z
      // 293: ifeq 2c4
      // 296: aload 10
      // 298: aload 4
      // 29a: ifnonnull 2bc
      // 29d: goto 2aa
      // 2a0: ldc2_w -3315314558141954627
      // 2a3: lload 2
      // 2a4: invokedynamic m (Ljava/lang/Object;JJ)La/Pl; bsm=a/oR.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a9: athrow
      // 2aa: ifnull 2c4
      // 2ad: goto 2ba
      // 2b0: ldc2_w -3315314558141954627
      // 2b3: lload 2
      // 2b4: invokedynamic m (Ljava/lang/Object;JJ)La/Pl; bsm=a/oR.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b9: athrow
      // 2ba: aload 10
      // 2bc: getstatic a/oR.n La/jr;
      // 2bf: invokeinterface a/G0.S (La/jr;)V 2
      // 2c4: aload 4
      // 2c6: ifnull 2fa
      // 2c9: ldc2_w -3315391445779735955
      // 2cc: lload 2
      // 2cd: invokedynamic m (JJ)Z bsm=a/oR.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d2: ifeq 2f0
      // 2d5: goto 2e2
      // 2d8: ldc2_w -3315314558141954627
      // 2db: lload 2
      // 2dc: invokedynamic m (Ljava/lang/Object;JJ)La/Pl; bsm=a/oR.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e1: athrow
      // 2e2: bipush 0
      // 2e3: goto 2f1
      // 2e6: ldc2_w -3315314558141954627
      // 2e9: lload 2
      // 2ea: invokedynamic m (Ljava/lang/Object;JJ)La/Pl; bsm=a/oR.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ef: athrow
      // 2f0: bipush 1
      // 2f1: ldc2_w -3315258084878410254
      // 2f4: lload 2
      // 2f5: invokedynamic m (ZJJ)V bsm=a/oR.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2fa: return
      // try (250 -> 255): 256 a/Pl
      // try (252 -> 261): 262 a/Pl
      // try (269 -> 275): 276 a/Pl
      // try (271 -> 282): 282 a/Pl
   }

   public static void A() {
      long var0 = a ^ 23963579107959L;
      long var2 = var0 ^ 79648957298828L;
      k = (boolean)((int)f);
      D = null;
      w.V(new Object[]{var2});
      U(new Object[0]).o();
   }

   private static W1 U(Object[] var0) {
      return Z;
   }

   private static void h(Object[] var0) {
      long var2 = (Long)var0[1];
      Qe var1 = (Qe)var0[0];
      var2 = a ^ var2;
      long var5 = var2 ^ 112529476176872L;
      long var7 = var2 ^ 5906652708393L;
      long var9 = w.R(new Object[]{var1, var5});
      W1 var11 = U(new Object[0]);

      r8 var10000;
      label41: {
         try {
            if (var9 == a<"x">(1899, 7866568366021925729L ^ var2)) {
               var10000 = null;
               break label41;
            }
         } catch (Pl var17) {
            throw b<"m">(var17, 2170150180965927517L, var2);
         }

         var10000 = var11.R(var1);
      }

      r8 var12 = var10000;

      try {
         ((Runnable)var0[2]).run();
      } finally {
         var11.G(var12);
         W_ var19 = w;
         Object[] var10004 = new Object[]{null, var7};
         var10004[0] = var9;
         var19.S(var10004);
      }
   }

   static {
      long var16 = a ^ 109600013163245L;
      long var10001 = var16 ^ 50690847545255L;
      int var18 = (int)((var16 ^ 50690847545255L) >>> 56);
      int var19 = (int)((var16 ^ 50690847545255L) << 8 >>> 32);
      int var20 = (int)(var10001 << 40 >>> 40);
      a();
      Cipher var11;
      Cipher var10000 = var11 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var16 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)(var16 << var12 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var13 = -4901931789314695567L;
      byte[] var15 = var11.doFinal(
         new byte[]{
            (byte)(var13 >>> 56),
            (byte)(var13 >>> 48),
            (byte)(var13 >>> 40),
            (byte)(var13 >>> 32),
            (byte)(var13 >>> 24),
            (byte)(var13 >>> 16),
            (byte)(var13 >>> 8),
            (byte)var13
         }
      );
      long var25 = (var15[0] & 255L) << 56
         | (var15[1] & 255L) << 48
         | (var15[2] & 255L) << 40
         | (var15[3] & 255L) << 32
         | (var15[4] & 255L) << 24
         | (var15[5] & 255L) << 16
         | (var15[6] & 255L) << 8
         | var15[7] & 255L;
      byte var22 = -1;
      f = var25;
      t = new HashMap(13);
      Cipher var0;
      var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)(var16 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var16 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var6 = new long[3];
      int var3 = 0;
      String var4 = "0áë]\u001cö[`(W\u000f\u0002×Ð\"9ù\u001fÑ\u0087\u0007/sÙ";
      int var5 = "0áë]\u001cö[`(W\u000f\u0002×Ð\"9ù\u001fÑ\u0087\u0007/sÙ".length();
      byte var2 = 0;

      do {
         byte var23 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var23, var2).getBytes("ISO-8859-1");
         int var24 = var3++;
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
         byte var28 = -1;
         var6[var24] = var10004;
      } while (var2 < var5);

      i = var6;
      q = new ConcurrentHashMap();
      Z = W1.e;
      n = jr.U;
      w = new W_((byte)var18, var19, var20, System::nanoTime);
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static long a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 16916;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = q.get(var14);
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
      Object[] var9 = (Object[])t.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            t.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/oR", var15);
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
      var10000 = q.putIfAbsent(var14, var17);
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

   private static long a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      long var7 = a(var4, var5);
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
         throw new RuntimeException("a/oR" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (E[var4] != null) {
         return var4;
      }

      Object var5 = B[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 48;
         case 1 -> 10;
         case 2 -> 18;
         case 3 -> 30;
         case 4 -> 24;
         case 5 -> 34;
         case 6 -> 7;
         case 7 -> 57;
         case 8 -> 33;
         case 9 -> 62;
         case 10 -> 42;
         case 11 -> 2;
         case 12 -> 51;
         case 13 -> 20;
         case 14 -> 9;
         case 15 -> 11;
         case 16 -> 37;
         case 17 -> 35;
         case 18 -> 21;
         case 19 -> 54;
         case 20 -> 55;
         case 21 -> 26;
         case 22 -> 61;
         case 23 -> 25;
         case 24 -> 56;
         case 25 -> 36;
         case 26 -> 44;
         case 27 -> 17;
         case 28 -> 4;
         case 29 -> 50;
         case 30 -> 6;
         case 31 -> 53;
         case 32 -> 23;
         case 33 -> 45;
         case 34 -> 58;
         case 35 -> 43;
         case 36 -> 27;
         case 37 -> 22;
         case 38 -> 29;
         case 39 -> 59;
         case 40 -> 16;
         case 41 -> 60;
         case 42 -> 15;
         case 43 -> 40;
         case 44 -> 0;
         case 45 -> 32;
         case 46 -> 31;
         case 47 -> 12;
         case 48 -> 19;
         case 49 -> 5;
         case 50 -> 63;
         case 51 -> 39;
         case 52 -> 28;
         case 53 -> 41;
         case 54 -> 3;
         case 55 -> 38;
         case 56 -> 13;
         case 57 -> 14;
         case 58 -> 49;
         case 59 -> 47;
         case 60 -> 8;
         case 61 -> 52;
         case 62 -> 1;
         default -> 46;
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

      E[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      B[0] = "JN/,";
      B[1] = "l{Ho\u0015w\f";
      B[2] = ";e\u000eW";
      B[3] = "\"R|-";
      B[4] = "\u001d;3X";
      B[5] = boolean.class;
      E[5] = "java/lang/Boolean";
      B[6] = void.class;
      E[6] = "java/lang/Void";
      B[7] = "D}u>20OrdqS>Dy`+";
      B[8] = "\u0014Giq0`\u0011\u0014fpV\u0018/\u0010ol)7NH0\u007fjQ";
      B[9] = "'\u001a=vT+.Id\u001bcNz\u001fcrR#}Ih!1";
      B[10] = "F\nOHlNCY@I\n\u0007}]IUu\u0019\u001c\u0005\u0016F6\u007fA\u000bP\u000eo\u0016\u0002WK\r\n";
      B[11] = " \u0014\nbuVb\u0006Rr\u0013T\u0019@\roz]!\u0006\u0002pm=#\u001f\u0007is\u0005e\u0010\u0018~\u0013";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = B[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(E[var4], false, oR.class.getClassLoader());
            B[var4] = var5;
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
      Object var5 = B[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = E[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            B[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  B[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(534236523877738L, 0L);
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
      Object var5 = B[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = E[var4];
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
            B[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(534236523877738L, 0L);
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
                  B[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(534236523877738L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 239 && var8 != 'z' && var8 != 163 && var8 != 'O') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)B[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'Q') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'm') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)B[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 239) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'z') {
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
         throw new RuntimeException("a/oR" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
