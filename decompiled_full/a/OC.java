package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.concurrent.ConcurrentMap;
import java.util.function.LongSupplier;
import java.util.function.Supplier;
import native.Loader;
import org.jspecify.annotations.Nullable;

public class OC implements Cm {
   static int J;
   static long m;
   static long F;
   static long R;
   private static int A;
   private static int x;
   private static int v;
   private static int p;
   private static int K;
   private static int u;
   private static int h;
   private static int b;
   private static int X;
   private static int L;
   private static double Q;
   private static int k;
   private final Object O;
   private final Supplier<? extends oE> z;
   private final ST M;
   private final bd g;
   private final NL V;
   private final LongSupplier N;
   private final List<wX> a;
   private final WK<wX> q;
   private final W9<wX> Z;
   private final List<wX> y;
   private final List<wX> d;
   private final Map<wX, Set<wX>> w;
   private @Nullable Tr P;
   private final Map<wX, Set<wX>> I;
   private final Map<wX, List<wX>> E;
   private final Set<wX> f;
   private int n;
   private long G;
   private long H;
   private @Nullable Tr Y;
   private @Nullable tt T;
   private @Nullable tt e;
   private @Nullable jB W;
   private @Nullable tt U;
   private int C;
   private boolean l;
   private boolean s;
   private boolean o;
   private boolean B;
   private boolean D;
   private @Nullable wX j;
   private final Da S;
   private final D3 r;
   private boolean c;
   private @Nullable wX t;
   private static long i;
   private static long[] ab;
   private static ConcurrentMap bb;
   private static Map cb;
   private static long[] db;
   private static ConcurrentMap eb;
   private static Map fb;
   private static Object[] gb;
   private static String[] hb;

   public OC(Object var1, Supplier<? extends oE> var2, ST var3, bd var4, NL var5, LongSupplier var6) {
      long var7 = i ^ 42191494639506L;
      super();
      this.a = new ArrayList<>();
      c<"N">(-8408707978015401524L, var7);
      this.q = new WK<>();
      this.Z = new W9<>();
      this.y = new ArrayList<>(a<"t">(3189, 6882946517174783299L ^ var7));
      this.d = new ArrayList<>(4);
      this.w = new HashMap<>();
      this.I = new HashMap<>();
      this.E = new HashMap<>();
      this.f = new HashSet<>();
      this.n = a<"t">(7089, 1767613625519053495L ^ var7);
      this.G = b<"f">(16198, 9190677696821135385L ^ var7);
      this.H = b<"f">(16198, 9190677696821135385L ^ var7);
      this.S = new Da();
      this.r = new D3();
      this.O = Objects.requireNonNull(var1, (String)null);
      this.z = Objects.requireNonNull(var2, null);
      this.M = Objects.requireNonNull(var3, null);
      this.g = Objects.requireNonNull(var4, null);
      this.V = Objects.requireNonNull(var5, null);
      this.N = Objects.requireNonNull(var6, null);

      try {
         if (c<"N">(-8410664575010728807L, var7)) {
            c<"N">(new String[5], -8395916462524234346L, var7);
         }
      } catch (Pl var10) {
         throw c<"N">(var10, -8410836783258980968L, var7);
      }
   }

   @Override
   public native boolean b();

   @Override
   public native void g();

   @Override
   public native boolean F(wX var1);

   @Override
   public native boolean a(bf var1, tt var2);

   @Override
   public native boolean a(bf var1, tt var2, List<wX> var3);

   @Override
   public native boolean Y(bf var1, tt var2, wX var3, Set<wX> var4);

   @Override
   public native boolean Q(bf var1);

   @Override
   public native void N();

   @Override
   public boolean O(wX var1) {
      long var2 = i ^ 97090170595558L;
      long var4 = var2 ^ 64336701639538L;
      long var6 = var2 ^ 26334267908588L;
      return c<"I">(this.R(var4, var1), new Object[]{var6}, 5480310202040199165L, var2);
   }

   @Override
   public native void U(wX var1);

   @Override
   public native void p(bf var1, tt var2, Collection<wX> var3);

   @Override
   public native void K();

   private native boolean T(Object[] var1);

   private native boolean h(Object[] var1);

   private native void q(Object[] var1);

   private native @Nullable D_ u(Object[] var1);

   private native @Nullable D_ t(Object[] var1);

   private native @Nullable D_ U(Object[] var1);

   private native @Nullable List T(Object[] var1);

   private native void F(Object[] var1);

   private static native boolean R(Object[] var0);

   private native boolean K(Object[] var1);

   private native boolean Z(Object[] var1);

   private native void E(Object[] var1);

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   private void i(Object[] var1) {
      long var2 = (Long)var1[1];
      List var4 = (List)var1[0];
      var2 = i ^ var2;
      mz var6 = c<"I">(this.M, 2245379231148986101L, var2);
      String[] var10000 = c<"N">(2241727478917598622L, var2);
      int var7 = c<"I">(c<"I">(this.M, 2242400529674807287L, var2), 2240424546907803785L, var2);
      String[] var5 = var10000;
      int var8 = (int)Math.floor(c<"ú">(var6, 2238530527870337564L, var2) - 0.3);

      while (var8 <= (int)Math.floor(c<"ú">(var6, 2238530527870337564L, var2) + 0.3)) {
         int var9 = (int)Math.floor(c<"ú">(var6, 2235990402123893250L, var2) - 0.3);

         label44: {
            label43:
            while (true) {
               if (var9 <= (int)Math.floor(c<"ú">(var6, 2235990402123893250L, var2) + 0.3)) {
                  try {
                     var4.add(new wX(var8, var7, var9));
                  } catch (Pl var10) {
                     throw c<"N">(var10, 2239634150920600010L, var2);
                  }

                  do {
                     try {
                        var10000 = var5;
                        if (0L > var2) {
                           break label44;
                        }

                        if (var5 != null) {
                           break label43;
                        }

                        var9++;
                        if (var5 == null) {
                           continue label43;
                        }
                     } catch (Pl var11) {
                        throw c<"N">(var11, 2239634150920600010L, var2);
                     }
                  } while (var2 <= 1L);
               }

               var8++;
               break;
            }

            var10000 = var5;
         }

         if (var10000 != null) {
            break;
         }
      }
   }

   private native boolean n(Object[] var1);

   private native tU R(long var1, wX var3);

   private native void W(Object[] var1);

   private native void Y(Object[] var1);

   private List w(Object[] param1) {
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
      // 0a: lstore 3
      // 0b: pop
      // 0c: getstatic a/OC.i J
      // 0f: lload 3
      // 10: lxor
      // 11: lstore 3
      // 12: new java/util/ArrayList
      // 15: dup
      // 16: invokespecial java/util/ArrayList.<init> ()V
      // 19: astore 6
      // 1b: ldc2_w -1647146476381570138
      // 1e: lload 3
      // 1f: invokedynamic N (JJ)[Ljava/lang/String; bsm=a/OC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24: ldc2_w -1646641213355373902
      // 27: lload 3
      // 28: invokedynamic ù (JJ)La/Ca; bsm=a/OC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d: ldc2_w -1647798354335973627
      // 30: lload 3
      // 31: invokedynamic I (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=a/OC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36: astore 7
      // 38: astore 5
      // 3a: aload 7
      // 3c: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 41: ifeq f3
      // 44: aload 7
      // 46: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 4b: checkcast a/iq
      // 4e: astore 8
      // 50: aload 1
      // 51: bipush 1
      // 52: aaload
      // 53: checkcast a/wX
      // 56: aload 8
      // 58: ldc2_w -1646165410099862678
      // 5b: lload 3
      // 5c: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)La/wX; bsm=a/OC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 61: astore 9
      // 63: bipush 2
      // 64: anewarray 313
      // 67: dup
      // 68: bipush 0
      // 69: aload 9
      // 6b: aastore
      // 6c: dup
      // 6d: bipush 1
      // 6e: aload 9
      // 70: ldc2_w -1651622917416359339
      // 73: lload 3
      // 74: invokedynamic I (Ljava/lang/Object;JJ)La/wX; bsm=a/OC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 79: aastore
      // 7a: astore 10
      // 7c: aload 10
      // 7e: arraylength
      // 7f: istore 11
      // 81: bipush 0
      // 82: istore 12
      // 84: iload 12
      // 86: iload 11
      // 88: if_icmpge e8
      // 8b: aload 10
      // 8d: aload 5
      // 8f: ifnonnull 7e
      // 92: iload 12
      // 94: aaload
      // 95: astore 13
      // 97: ldc2_w -3254261887312553082
      // 9a: lload 3
      // 9b: lcmp
      // 9c: ifgt e8
      // 9f: aload 5
      // a1: lload 3
      // a2: lconst_1
      // a3: lcmp
      // a4: ifle e5
      // a7: ifnonnull e3
      // aa: aload 0
      // ab: getfield a/OC.V La/NL;
      // ae: aload 13
      // b0: ldc2_w -1652131596616814779
      // b3: lload 3
      // b4: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/OC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b9: ifeq e0
      // bc: goto c9
      // bf: ldc2_w -1644701004277198862
      // c2: lload 3
      // c3: invokedynamic N (Ljava/lang/Object;JJ)La/Pl; bsm=a/OC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c8: athrow
      // c9: aload 6
      // cb: aload 13
      // cd: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // d2: pop
      // d3: goto e0
      // d6: ldc2_w -1644701004277198862
      // d9: lload 3
      // da: invokedynamic N (Ljava/lang/Object;JJ)La/Pl; bsm=a/OC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // df: athrow
      // e0: iinc 12 1
      // e3: aload 5
      // e5: ifnull 84
      // e8: lconst_0
      // e9: lload 3
      // ea: lcmp
      // eb: ifge 81
      // ee: aload 5
      // f0: ifnull 3a
      // f3: aload 6
      // f5: ldc2_w 174498525702131871
      // f8: lload 3
      // f9: lcmp
      // fa: iflt 4b
      // fd: areturn
      // try (75 -> 88): 89 a/Pl
      // try (81 -> 97): 98 a/Pl
   }

   private native void Z(Object[] var1);

   private static @Nullable C0U J(Object[] param0) {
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
      // 004: checkcast a/bf
      // 007: astore 1
      // 008: dup
      // 009: bipush 2
      // 00a: aaload
      // 00b: checkcast a/wX
      // 00e: astore 4
      // 010: dup
      // 011: bipush 0
      // 012: aaload
      // 013: checkcast java/lang/Long
      // 016: invokevirtual java/lang/Long.longValue ()J
      // 019: lstore 2
      // 01a: pop
      // 01b: getstatic a/OC.i J
      // 01e: lload 2
      // 01f: lxor
      // 020: lstore 2
      // 021: lload 2
      // 022: dup2
      // 023: ldc2_w 64846846128779
      // 026: lxor
      // 027: lstore 5
      // 029: pop2
      // 02a: new java/util/ArrayList
      // 02d: dup
      // 02e: sipush 3189
      // 031: ldc2_w 6883021927415431791
      // 034: lload 2
      // 035: lxor
      // 036: invokedynamic t (IJ)I bsm=a/OC.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03b: invokespecial java/util/ArrayList.<init> (I)V
      // 03e: astore 8
      // 040: new a/wg
      // 043: dup
      // 044: invokespecial a/wg.<init> ()V
      // 047: astore 9
      // 049: ldc2_w -4295870822389426464
      // 04c: lload 2
      // 04d: invokedynamic N (JJ)[Ljava/lang/String; bsm=a/OC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 052: bipush 0
      // 053: istore 10
      // 055: astore 7
      // 057: iload 10
      // 059: sipush 16624
      // 05c: ldc2_w 3362924406896201449
      // 05f: lload 2
      // 060: lxor
      // 061: invokedynamic t (IJ)I bsm=a/OC.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 066: if_icmpgt 22d
      // 069: aload 8
      // 06b: aload 7
      // 06d: lconst_0
      // 06e: lload 2
      // 06f: lcmp
      // 070: ifge 078
      // 073: ifnonnull 237
      // 076: aload 7
      // 078: ifnonnull 237
      // 07b: goto 088
      // 07e: ldc2_w -4293355307147828556
      // 081: lload 2
      // 082: invokedynamic N (Ljava/lang/Object;JJ)La/Pl; bsm=a/OC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 087: athrow
      // 088: invokeinterface java/util/List.size ()I 1
      // 08d: sipush 3189
      // 090: ldc2_w 6883021927415431791
      // 093: lload 2
      // 094: lxor
      // 095: invokedynamic t (IJ)I bsm=a/OC.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09a: if_icmpge 22d
      // 09d: goto 0aa
      // 0a0: ldc2_w -4293355307147828556
      // 0a3: lload 2
      // 0a4: invokedynamic N (Ljava/lang/Object;JJ)La/Pl; bsm=a/OC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a9: athrow
      // 0aa: aload 4
      // 0ac: goto 0b9
      // 0af: ldc2_w -4293355307147828556
      // 0b2: lload 2
      // 0b3: invokedynamic N (Ljava/lang/Object;JJ)La/Pl; bsm=a/OC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b8: athrow
      // 0b9: ldc2_w -4292387313050688677
      // 0bc: lload 2
      // 0bd: invokedynamic I (Ljava/lang/Object;JJ)I bsm=a/OC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c2: iload 10
      // 0c4: isub
      // 0c5: istore 11
      // 0c7: iload 11
      // 0c9: aload 4
      // 0cb: ldc2_w -4292387313050688677
      // 0ce: lload 2
      // 0cf: invokedynamic I (Ljava/lang/Object;JJ)I bsm=a/OC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d4: iload 10
      // 0d6: iadd
      // 0d7: if_icmpgt 21f
      // 0da: aload 4
      // 0dc: aload 7
      // 0de: ifnonnull 0b9
      // 0e1: ldc2_w -4289227293652042944
      // 0e4: lconst_1
      // 0e5: lload 2
      // 0e6: lcmp
      // 0e7: ifgt 0bc
      // 0ea: lload 2
      // 0eb: invokedynamic I (Ljava/lang/Object;JJ)I bsm=a/OC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f0: iload 10
      // 0f2: isub
      // 0f3: istore 12
      // 0f5: iload 12
      // 0f7: aload 4
      // 0f9: ldc2_w -4289227293652042944
      // 0fc: lload 2
      // 0fd: invokedynamic I (Ljava/lang/Object;JJ)I bsm=a/OC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 102: iload 10
      // 104: iadd
      // 105: if_icmpgt 211
      // 108: iload 12
      // 10a: aload 4
      // 10c: ldc2_w -4289227293652042944
      // 10f: lload 2
      // 110: invokedynamic I (Ljava/lang/Object;JJ)I bsm=a/OC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 115: isub
      // 116: aload 7
      // 118: ifnonnull 0c9
      // 11b: lload 2
      // 11c: lconst_1
      // 11d: lcmp
      // 11e: iflt 0c5
      // 121: aload 7
      // 123: ifnonnull 1bb
      // 126: invokestatic java/lang/Math.abs (I)I
      // 129: lconst_1
      // 12a: lload 2
      // 12b: lcmp
      // 12c: ifge 1ae
      // 12f: iload 11
      // 131: aload 4
      // 133: ldc2_w -4292387313050688677
      // 136: lload 2
      // 137: invokedynamic I (Ljava/lang/Object;JJ)I bsm=a/OC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13c: isub
      // 13d: invokestatic java/lang/Math.abs (I)I
      // 140: invokestatic java/lang/Math.max (II)I
      // 143: iload 10
      // 145: if_icmpeq 167
      // 148: goto 155
      // 14b: ldc2_w -4293355307147828556
      // 14e: lload 2
      // 14f: invokedynamic N (Ljava/lang/Object;JJ)La/Pl; bsm=a/OC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 154: athrow
      // 155: aload 7
      // 157: ifnull 209
      // 15a: goto 167
      // 15d: ldc2_w -4293355307147828556
      // 160: lload 2
      // 161: invokedynamic N (Ljava/lang/Object;JJ)La/Pl; bsm=a/OC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 166: athrow
      // 167: aload 1
      // 168: lload 5
      // 16a: iload 12
      // 16c: aload 4
      // 16e: ldc2_w -4293723482629370889
      // 171: lload 2
      // 172: invokedynamic I (Ljava/lang/Object;JJ)I bsm=a/OC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 177: iload 11
      // 179: aload 9
      // 17b: bipush 6
      // 17d: anewarray 4
      // 180: dup_x1
      // 181: swap
      // 182: bipush 5
      // 183: swap
      // 184: aastore
      // 185: dup_x1
      // 186: swap
      // 187: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 18a: bipush 4
      // 18b: swap
      // 18c: aastore
      // 18d: dup_x1
      // 18e: swap
      // 18f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 192: bipush 3
      // 193: swap
      // 194: aastore
      // 195: dup_x1
      // 196: swap
      // 197: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 19a: bipush 2
      // 19b: swap
      // 19c: aastore
      // 19d: dup_x2
      // 19e: dup_x2
      // 19f: pop
      // 1a0: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1a3: bipush 1
      // 1a4: swap
      // 1a5: aastore
      // 1a6: dup_x1
      // 1a7: swap
      // 1a8: bipush 0
      // 1a9: swap
      // 1aa: aastore
      // 1ab: invokestatic a/OC.a ([Ljava/lang/Object;)I
      // 1ae: goto 1bb
      // 1b1: ldc2_w -4293355307147828556
      // 1b4: lload 2
      // 1b5: invokedynamic N (Ljava/lang/Object;JJ)La/Pl; bsm=a/OC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ba: athrow
      // 1bb: istore 13
      // 1bd: aload 7
      // 1bf: lload 2
      // 1c0: lconst_0
      // 1c1: lcmp
      // 1c2: iflt 20e
      // 1c5: ifnonnull 20c
      // 1c8: iload 13
      // 1ca: sipush 26554
      // 1cd: ldc2_w 1639638225934363011
      // 1d0: lload 2
      // 1d1: lxor
      // 1d2: invokedynamic t (IJ)I bsm=a/OC.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d7: if_icmpeq 209
      // 1da: goto 1e7
      // 1dd: ldc2_w -4293355307147828556
      // 1e0: lload 2
      // 1e1: invokedynamic N (Ljava/lang/Object;JJ)La/Pl; bsm=a/OC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e6: athrow
      // 1e7: aload 8
      // 1e9: new a/Ti
      // 1ec: dup
      // 1ed: iload 12
      // 1ef: iload 13
      // 1f1: iload 11
      // 1f3: invokespecial a/Ti.<init> (III)V
      // 1f6: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 1fb: pop
      // 1fc: goto 209
      // 1ff: ldc2_w -4293355307147828556
      // 202: lload 2
      // 203: invokedynamic N (Ljava/lang/Object;JJ)La/Pl; bsm=a/OC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 208: athrow
      // 209: iinc 12 1
      // 20c: aload 7
      // 20e: ifnull 0f5
      // 211: iinc 11 1
      // 214: lload 2
      // 215: lconst_1
      // 216: lcmp
      // 217: iflt 228
      // 21a: aload 7
      // 21c: ifnull 0c7
      // 21f: lconst_0
      // 220: lload 2
      // 221: lcmp
      // 222: ifge 0da
      // 225: iinc 10 1
      // 228: aload 7
      // 22a: ifnull 057
      // 22d: lload 2
      // 22e: ldc2_w 1763419043720465030
      // 231: lcmp
      // 232: ifge 24d
      // 235: aload 8
      // 237: invokeinterface java/util/List.isEmpty ()Z 1
      // 23c: ifeq 24d
      // 23f: aconst_null
      // 240: goto 256
      // 243: ldc2_w -4293355307147828556
      // 246: lload 2
      // 247: invokedynamic N (Ljava/lang/Object;JJ)La/Pl; bsm=a/OC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24c: athrow
      // 24d: new a/CPz
      // 250: dup
      // 251: aload 8
      // 253: invokespecial a/CPz.<init> (Ljava/util/List;)V
      // 256: areturn
      // try (54 -> 63): 64 a/Pl
      // try (61 -> 75): 76 a/Pl
      // try (68 -> 81): 82 a/Pl
      // try (129 -> 150): 151 a/Pl
      // try (135 -> 157): 158 a/Pl
      // try (155 -> 209): 210 a/Pl
      // try (215 -> 228): 229 a/Pl
      // try (221 -> 242): 243 a/Pl
      // try (269 -> 273): 273 a/Pl
   }

   private static native int a(Object[] var0);

   private native jn r(Object[] var1);

   private native jn g(Object[] var1);

   private native tL Q(Object[] var1);

   private @Nullable Tr D(Object[] param1) {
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
      // 00a: lstore 3
      // 00b: dup
      // 00c: bipush 2
      // 00d: aaload
      // 00e: checkcast a/wX
      // 011: astore 2
      // 012: dup
      // 013: bipush 1
      // 014: aaload
      // 015: checkcast a/bf
      // 018: astore 5
      // 01a: pop
      // 01b: getstatic a/OC.i J
      // 01e: lload 3
      // 01f: lxor
      // 020: lstore 3
      // 021: lload 3
      // 022: dup2
      // 023: ldc2_w 52966330475825
      // 026: lxor
      // 027: lstore 6
      // 029: pop2
      // 02a: ldc2_w -6485052248127490942
      // 02d: lload 3
      // 02e: invokedynamic N (JJ)[Ljava/lang/String; bsm=a/OC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 033: new java/util/ArrayList
      // 036: dup
      // 037: invokespecial java/util/ArrayList.<init> ()V
      // 03a: astore 9
      // 03c: new a/wg
      // 03f: dup
      // 040: invokespecial a/wg.<init> ()V
      // 043: astore 10
      // 045: astore 8
      // 047: aload 2
      // 048: ldc2_w -6481851580522960491
      // 04b: lload 3
      // 04c: invokedynamic I (Ljava/lang/Object;JJ)I bsm=a/OC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 051: sipush 7057
      // 054: ldc2_w 7350181701985351636
      // 057: lload 3
      // 058: lxor
      // 059: invokedynamic t (IJ)I bsm=a/OC.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05e: isub
      // 05f: istore 11
      // 061: iload 11
      // 063: aload 2
      // 064: ldc2_w -6481851580522960491
      // 067: lload 3
      // 068: invokedynamic I (Ljava/lang/Object;JJ)I bsm=a/OC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06d: if_icmpgt 195
      // 070: aload 2
      // 071: ldc2_w -6481780394508680903
      // 074: lload 3
      // 075: invokedynamic I (Ljava/lang/Object;JJ)I bsm=a/OC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07a: lload 3
      // 07b: lconst_0
      // 07c: lcmp
      // 07d: ifle 1b4
      // 080: aload 8
      // 082: ifnonnull 1b4
      // 085: sipush 16747
      // 088: ldc2_w 1254424963459083552
      // 08b: lload 3
      // 08c: lxor
      // 08d: invokedynamic t (IJ)I bsm=a/OC.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 092: isub
      // 093: istore 12
      // 095: iload 12
      // 097: aload 2
      // 098: ldc2_w -6481780394508680903
      // 09b: lload 3
      // 09c: invokedynamic I (Ljava/lang/Object;JJ)I bsm=a/OC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a1: sipush 16747
      // 0a4: ldc2_w 1254424963459083552
      // 0a7: lload 3
      // 0a8: lxor
      // 0a9: invokedynamic t (IJ)I bsm=a/OC.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ae: iadd
      // 0af: if_icmpgt 187
      // 0b2: aload 8
      // 0b4: lload 3
      // 0b5: lconst_0
      // 0b6: lcmp
      // 0b7: iflt 192
      // 0ba: ifnonnull 190
      // 0bd: aload 2
      // 0be: ldc2_w -6477322050318509790
      // 0c1: lload 3
      // 0c2: invokedynamic I (Ljava/lang/Object;JJ)I bsm=a/OC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c7: sipush 16747
      // 0ca: ldc2_w 1254424963459083552
      // 0cd: lload 3
      // 0ce: lxor
      // 0cf: invokedynamic t (IJ)I bsm=a/OC.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d4: isub
      // 0d5: istore 13
      // 0d7: iload 13
      // 0d9: aload 2
      // 0da: ldc2_w -6477322050318509790
      // 0dd: lload 3
      // 0de: invokedynamic I (Ljava/lang/Object;JJ)I bsm=a/OC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e3: sipush 16747
      // 0e6: ldc2_w 1254424963459083552
      // 0e9: lload 3
      // 0ea: lxor
      // 0eb: invokedynamic t (IJ)I bsm=a/OC.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f0: iadd
      // 0f1: if_icmpgt 179
      // 0f4: aload 8
      // 0f6: lload 3
      // 0f7: lconst_1
      // 0f8: lcmp
      // 0f9: ifle 184
      // 0fc: ifnonnull 182
      // 0ff: aload 0
      // 100: aload 5
      // 102: aload 10
      // 104: iload 13
      // 106: iload 11
      // 108: iload 12
      // 10a: ldc2_w -6469620800711470478
      // 10d: lload 3
      // 10e: invokedynamic I (Ljava/lang/Object;IIIJJ)La/wg; bsm=a/OC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 113: lload 6
      // 115: bipush 3
      // 116: anewarray 4
      // 119: dup_x2
      // 11a: dup_x2
      // 11b: pop
      // 11c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 11f: bipush 2
      // 120: swap
      // 121: aastore
      // 122: dup_x1
      // 123: swap
      // 124: bipush 1
      // 125: swap
      // 126: aastore
      // 127: dup_x1
      // 128: swap
      // 129: bipush 0
      // 12a: swap
      // 12b: aastore
      // 12c: invokevirtual a/OC.H ([Ljava/lang/Object;)Z
      // 12f: aload 8
      // 131: ifnonnull 170
      // 134: goto 141
      // 137: ldc2_w -6482782740827995946
      // 13a: lload 3
      // 13b: invokedynamic N (Ljava/lang/Object;JJ)La/Pl; bsm=a/OC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 140: athrow
      // 141: ifeq 171
      // 144: goto 151
      // 147: ldc2_w -6482782740827995946
      // 14a: lload 3
      // 14b: invokedynamic N (Ljava/lang/Object;JJ)La/Pl; bsm=a/OC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 150: athrow
      // 151: aload 9
      // 153: aload 10
      // 155: ldc2_w -6470209324361033370
      // 158: lload 3
      // 159: invokedynamic I (Ljava/lang/Object;JJ)La/wX; bsm=a/OC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15e: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 163: goto 170
      // 166: ldc2_w -6482782740827995946
      // 169: lload 3
      // 16a: invokedynamic N (Ljava/lang/Object;JJ)La/Pl; bsm=a/OC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16f: athrow
      // 170: pop
      // 171: iinc 13 1
      // 174: aload 8
      // 176: ifnull 0d7
      // 179: lconst_1
      // 17a: lload 3
      // 17b: lcmp
      // 17c: ifgt 0f4
      // 17f: iinc 12 1
      // 182: aload 8
      // 184: ifnull 095
      // 187: lconst_0
      // 188: lload 3
      // 189: lcmp
      // 18a: ifge 190
      // 18d: iinc 11 1
      // 190: aload 8
      // 192: ifnull 061
      // 195: lconst_1
      // 196: lload 3
      // 197: lcmp
      // 198: ifgt 1d8
      // 19b: aload 9
      // 19d: aload 8
      // 19f: ifnonnull 1ec
      // 1a2: invokeinterface java/util/List.isEmpty ()Z 1
      // 1a7: goto 1b4
      // 1aa: ldc2_w -6482782740827995946
      // 1ad: lload 3
      // 1ae: invokedynamic N (Ljava/lang/Object;JJ)La/Pl; bsm=a/OC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b3: athrow
      // 1b4: ifeq 1c3
      // 1b7: aconst_null
      // 1b8: areturn
      // 1b9: ldc2_w -6482782740827995946
      // 1bc: lload 3
      // 1bd: invokedynamic N (Ljava/lang/Object;JJ)La/Pl; bsm=a/OC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c2: athrow
      // 1c3: aload 9
      // 1c5: aload 2
      // 1c6: dup
      // 1c7: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 1ca: pop
      // 1cb: invokedynamic applyAsDouble (La/wX;)Ljava/util/function/ToDoubleFunction; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)D, a/wq.G (La/wq;)D, (La/wX;)D ]
      // 1d0: invokestatic java/util/Comparator.comparingDouble (Ljava/util/function/ToDoubleFunction;)Ljava/util/Comparator;
      // 1d3: invokeinterface java/util/List.sort (Ljava/util/Comparator;)V 2
      // 1d8: new java/util/ArrayList
      // 1db: dup
      // 1dc: sipush 982
      // 1df: ldc2_w 514416414058819497
      // 1e2: lload 3
      // 1e3: lxor
      // 1e4: invokedynamic t (IJ)I bsm=a/OC.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e9: invokespecial java/util/ArrayList.<init> (I)V
      // 1ec: astore 11
      // 1ee: aload 9
      // 1f0: bipush 0
      // 1f1: sipush 982
      // 1f4: ldc2_w 514416414058819497
      // 1f7: lload 3
      // 1f8: lxor
      // 1f9: invokedynamic t (IJ)I bsm=a/OC.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fe: aload 9
      // 200: invokeinterface java/util/List.size ()I 1
      // 205: invokestatic java/lang/Math.min (II)I
      // 208: invokeinterface java/util/List.subList (II)Ljava/util/List; 3
      // 20d: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 212: astore 12
      // 214: aload 12
      // 216: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 21b: ifeq 2c1
      // 21e: aload 12
      // 220: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 225: checkcast a/wX
      // 228: astore 13
      // 22a: aload 8
      // 22c: aload 13
      // 22e: ldc2_w -6481967886652011896
      // 231: lload 3
      // 232: invokedynamic I (Ljava/lang/Object;JJ)La/wX; bsm=a/OC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 237: astore 14
      // 239: new a/CNj
      // 23c: dup
      // 23d: aload 14
      // 23f: ldc2_w -6477322050318509790
      // 242: lload 3
      // 243: invokedynamic I (Ljava/lang/Object;JJ)I bsm=a/OC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 248: i2d
      // 249: ldc2_w 0.5
      // 24c: dadd
      // 24d: aload 14
      // 24f: ldc2_w -6481851580522960491
      // 252: lload 3
      // 253: invokedynamic I (Ljava/lang/Object;JJ)I bsm=a/OC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 258: i2d
      // 259: dconst_1
      // 25a: dadd
      // 25b: aload 14
      // 25d: ldc2_w -6481780394508680903
      // 260: lload 3
      // 261: invokedynamic I (Ljava/lang/Object;JJ)I bsm=a/OC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 266: i2d
      // 267: ldc2_w 0.5
      // 26a: dadd
      // 26b: ldc2_w -6483862525823504053
      // 26e: lload 3
      // 26f: invokedynamic ù (JJ)La/iq; bsm=a/OC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 274: bipush 0
      // 275: invokespecial a/CNj.<init> (DDDLa/iq;Z)V
      // 278: astore 15
      // 27a: aload 11
      // 27c: new a/D_
      // 27f: dup
      // 280: aload 14
      // 282: ldc2_w -6477322050318509790
      // 285: lload 3
      // 286: invokedynamic I (Ljava/lang/Object;JJ)I bsm=a/OC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28b: aload 14
      // 28d: ldc2_w -6481851580522960491
      // 290: lload 3
      // 291: invokedynamic I (Ljava/lang/Object;JJ)I bsm=a/OC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 296: aload 14
      // 298: ldc2_w -6481780394508680903
      // 29b: lload 3
      // 29c: invokedynamic I (Ljava/lang/Object;JJ)I bsm=a/OC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a1: aload 15
      // 2a3: invokestatic java/util/List.of (Ljava/lang/Object;)Ljava/util/List;
      // 2a6: bipush 0
      // 2a7: aload 13
      // 2a9: invokestatic java/util/Set.of (Ljava/lang/Object;)Ljava/util/Set;
      // 2ac: ldc2_w -6482620119370254786
      // 2af: lload 3
      // 2b0: invokedynamic N (Ljava/lang/Object;JJ)La/SO; bsm=a/OC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b5: invokespecial a/D_.<init> (IIILjava/util/List;ILa/SO;)V
      // 2b8: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 2bd: pop
      // 2be: ifnull 214
      // 2c1: new a/Tr
      // 2c4: dup
      // 2c5: aload 11
      // 2c7: aload 0
      // 2c8: getfield a/OC.M La/ST;
      // 2cb: invokeinterface a/ST.a ()D 1
      // 2d0: ldc2_w 5.0
      // 2d3: invokestatic java/lang/Math.min (DD)D
      // 2d6: invokespecial a/Tr.<init> (Ljava/util/List;D)V
      // 2d9: ldc2_w -1408496790735666049
      // 2dc: lload 3
      // 2dd: lcmp
      // 2de: ifge 225
      // 2e1: areturn
      // try (115 -> 153): 154 a/Pl
      // try (121 -> 159): 160 a/Pl
      // try (158 -> 170): 171 a/Pl
      // try (197 -> 201): 202 a/Pl
      // try (206 -> 209): 209 a/Pl
   }

   private native boolean H(Object[] var1);

   private static native boolean E(Object[] var0);

   // $VF: Irreducible bytecode was duplicated to produce valid code
   private Tr d(Object[] var1) {
      long var3 = (Long)var1[0];
      Tr var2 = (Tr)var1[1];
      var3 = i ^ var3;
      long var5 = var3 ^ 137189309017310L;
      long var7 = var3 ^ 14038287885005L;
      String[] var10000 = c<"N">(-5717794791232363996L, var3);
      this.E(new Object[]{var5});
      String[] var9 = var10000;
      ArrayList var10 = new ArrayList(c<"I">(var2, -5718748137484669259L, var3).size());
      Iterator var11 = c<"I">(var2, -5718748137484669259L, var3).iterator();

      label20:
      while (true) {
         Object var14;
         if (var11.hasNext()) {
            var14 = var11.next();
         } else {
            var14 = new Tr(var10, c<"I">(var2, -5718407453070463634L, var3));
            if (var3 >= 0L) {
               return (Tr)var14;
            }
         }

         do {
            D_ var12 = (D_)var14;
            var10.add(c<"I">(this, new Object[]{var12, var7}, -5716236769744074192L, var3));
            if (var9 == null) {
               continue label20;
            }

            var14 = new Tr(var10, c<"I">(var2, -5718407453070463634L, var3));
         } while (var3 < 0L);

         return (Tr)var14;
      }
   }

   private D_ O(Object[] param1) {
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
      // 004: checkcast a/D_
      // 007: astore 2
      // 008: dup
      // 009: bipush 1
      // 00a: aaload
      // 00b: checkcast java/lang/Long
      // 00e: invokevirtual java/lang/Long.longValue ()J
      // 011: lstore 3
      // 012: pop
      // 013: getstatic a/OC.i J
      // 016: lload 3
      // 017: lxor
      // 018: lstore 3
      // 019: ldc2_w 8548741315820381217
      // 01c: lload 3
      // 01d: invokedynamic N (JJ)[Ljava/lang/String; bsm=a/OC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 022: new java/util/HashSet
      // 025: dup
      // 026: invokespecial java/util/HashSet.<init> ()V
      // 029: astore 6
      // 02b: astore 5
      // 02d: aload 2
      // 02e: ldc2_w 8549154227156448807
      // 031: lload 3
      // 032: invokedynamic I (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/OC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 037: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 03c: astore 7
      // 03e: aload 7
      // 040: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 045: ifeq 186
      // 048: aload 7
      // 04a: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 04f: checkcast a/CNj
      // 052: aload 5
      // 054: ifnonnull 1a8
      // 057: astore 8
      // 059: aload 8
      // 05b: ldc2_w 8549216861312464325
      // 05e: lload 3
      // 05f: invokedynamic I (Ljava/lang/Object;JJ)La/iq; bsm=a/OC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 064: astore 9
      // 066: aload 9
      // 068: ldc2_w 8549613651953030680
      // 06b: lload 3
      // 06c: invokedynamic I (Ljava/lang/Object;JJ)La/CU; bsm=a/OC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 071: ldc2_w 8548965276993830904
      // 074: lload 3
      // 075: invokedynamic I (Ljava/lang/Object;JJ)Z bsm=a/OC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07a: ifeq 08f
      // 07d: aload 5
      // 07f: ifnull 03e
      // 082: goto 08f
      // 085: ldc2_w 8551151285456654453
      // 088: lload 3
      // 089: invokedynamic N (Ljava/lang/Object;JJ)La/Pl; bsm=a/OC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08e: athrow
      // 08f: aload 8
      // 091: ldc2_w 8550976652820848845
      // 094: lload 3
      // 095: invokedynamic I (Ljava/lang/Object;JJ)D bsm=a/OC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09a: aload 9
      // 09c: ldc2_w 8551060966593681661
      // 09f: lload 3
      // 0a0: invokedynamic I (Ljava/lang/Object;JJ)I bsm=a/OC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a5: i2d
      // 0a6: ldc2_w 0.5
      // 0a9: dmul
      // 0aa: dadd
      // 0ab: aload 8
      // 0ad: ldc2_w 8547841691636194215
      // 0b0: lload 3
      // 0b1: invokedynamic I (Ljava/lang/Object;JJ)D bsm=a/OC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b6: aload 8
      // 0b8: ldc2_w 8549257168515689853
      // 0bb: lload 3
      // 0bc: invokedynamic I (Ljava/lang/Object;JJ)D bsm=a/OC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c1: aload 9
      // 0c3: ldc2_w 8550503204848725190
      // 0c6: lload 3
      // 0c7: invokedynamic I (Ljava/lang/Object;JJ)I bsm=a/OC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cc: i2d
      // 0cd: ldc2_w 0.5
      // 0d0: dmul
      // 0d1: dadd
      // 0d2: ldc2_w 8551271477335273166
      // 0d5: lload 3
      // 0d6: invokedynamic N (DDDJJ)La/wX; bsm=a/OC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0db: astore 10
      // 0dd: aload 10
      // 0df: aload 9
      // 0e1: aload 8
      // 0e3: ldc2_w 8550557142075420579
      // 0e6: lload 3
      // 0e7: invokedynamic I (Ljava/lang/Object;JJ)Z bsm=a/OC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ec: aload 5
      // 0ee: ifnonnull 102
      // 0f1: ifeq 105
      // 0f4: goto 101
      // 0f7: ldc2_w 8551151285456654453
      // 0fa: lload 3
      // 0fb: invokedynamic N (Ljava/lang/Object;JJ)La/Pl; bsm=a/OC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 100: athrow
      // 101: bipush 2
      // 102: goto 106
      // 105: bipush 1
      // 106: ldc2_w 8545574787806152982
      // 109: lload 3
      // 10a: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;IJJ)La/wX; bsm=a/OC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10f: astore 11
      // 111: aload 2
      // 112: ldc2_w 8548426929296912263
      // 115: lload 3
      // 116: invokedynamic I (Ljava/lang/Object;JJ)I bsm=a/OC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11b: lconst_1
      // 11c: lload 3
      // 11d: lcmp
      // 11e: ifge 147
      // 121: aload 5
      // 123: ifnonnull 180
      // 126: aload 2
      // 127: aload 11
      // 129: ldc2_w 8554763765438679425
      // 12c: lload 3
      // 12d: invokedynamic I (Ljava/lang/Object;JJ)I bsm=a/OC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 132: aload 11
      // 134: ldc2_w 8552153906670915994
      // 137: lload 3
      // 138: invokedynamic I (Ljava/lang/Object;JJ)I bsm=a/OC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13d: ldc2_w 8552057815107898146
      // 140: lload 3
      // 141: invokedynamic I (Ljava/lang/Object;IIJJ)I bsm=a/OC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 146: iand
      // 147: ifne 181
      // 14a: goto 157
      // 14d: ldc2_w 8551151285456654453
      // 150: lload 3
      // 151: invokedynamic N (Ljava/lang/Object;JJ)La/Pl; bsm=a/OC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 156: athrow
      // 157: aload 6
      // 159: aload 11
      // 15b: invokeinterface java/util/Set.add (Ljava/lang/Object;)Z 2
      // 160: pop
      // 161: aload 6
      // 163: aload 11
      // 165: ldc2_w 8550120403009329707
      // 168: lload 3
      // 169: invokedynamic I (Ljava/lang/Object;JJ)La/wX; bsm=a/OC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16e: invokeinterface java/util/Set.add (Ljava/lang/Object;)Z 2
      // 173: goto 180
      // 176: ldc2_w 8551151285456654453
      // 179: lload 3
      // 17a: invokedynamic N (Ljava/lang/Object;JJ)La/Pl; bsm=a/OC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17f: athrow
      // 180: pop
      // 181: aload 5
      // 183: ifnull 03e
      // 186: aload 0
      // 187: lconst_0
      // 188: lload 3
      // 189: lcmp
      // 18a: ifge 04f
      // 18d: getfield a/OC.y Ljava/util/List;
      // 190: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 195: astore 7
      // 197: aload 7
      // 199: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 19e: ifeq 218
      // 1a1: aload 7
      // 1a3: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 1a8: checkcast a/wX
      // 1ab: astore 8
      // 1ad: aload 6
      // 1af: lconst_0
      // 1b0: lload 3
      // 1b1: lcmp
      // 1b2: ifge 243
      // 1b5: aload 5
      // 1b7: ifnonnull 243
      // 1ba: aload 5
      // 1bc: ifnonnull 20b
      // 1bf: goto 1cc
      // 1c2: ldc2_w 8551151285456654453
      // 1c5: lload 3
      // 1c6: invokedynamic N (Ljava/lang/Object;JJ)La/Pl; bsm=a/OC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cb: athrow
      // 1cc: aload 8
      // 1ce: invokeinterface java/util/Set.remove (Ljava/lang/Object;)Z 2
      // 1d3: ifeq 213
      // 1d6: goto 1e3
      // 1d9: ldc2_w 8551151285456654453
      // 1dc: lload 3
      // 1dd: invokedynamic N (Ljava/lang/Object;JJ)La/Pl; bsm=a/OC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e2: athrow
      // 1e3: aload 0
      // 1e4: getfield a/OC.w Ljava/util/Map;
      // 1e7: aload 2
      // 1e8: ldc2_w 8550874070968650114
      // 1eb: lload 3
      // 1ec: invokedynamic I (Ljava/lang/Object;JJ)La/wX; bsm=a/OC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f1: invokedynamic apply ()Ljava/util/function/Function; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, a/OC.lambda$straightOut$0 (La/wX;)Ljava/util/Set;, (La/wX;)Ljava/util/Set; ]
      // 1f6: invokeinterface java/util/Map.computeIfAbsent (Ljava/lang/Object;Ljava/util/function/Function;)Ljava/lang/Object; 3
      // 1fb: checkcast java/util/Set
      // 1fe: goto 20b
      // 201: ldc2_w 8551151285456654453
      // 204: lload 3
      // 205: invokedynamic N (Ljava/lang/Object;JJ)La/Pl; bsm=a/OC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20a: athrow
      // 20b: aload 8
      // 20d: invokeinterface java/util/Set.add (Ljava/lang/Object;)Z 2
      // 212: pop
      // 213: aload 5
      // 215: ifnull 197
      // 218: ldc2_w 7338123690729603120
      // 21b: lload 3
      // 21c: lcmp
      // 21d: ifle 259
      // 220: aload 6
      // 222: aload 0
      // 223: getfield a/OC.w Ljava/util/Map;
      // 226: aload 2
      // 227: ldc2_w 8550874070968650114
      // 22a: lload 3
      // 22b: invokedynamic I (Ljava/lang/Object;JJ)La/wX; bsm=a/OC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 230: invokestatic java/util/Set.of ()Ljava/util/Set;
      // 233: invokeinterface java/util/Map.getOrDefault (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 238: checkcast java/util/Collection
      // 23b: invokeinterface java/util/Set.removeAll (Ljava/util/Collection;)Z 2
      // 240: pop
      // 241: aload 6
      // 243: invokeinterface java/util/Set.isEmpty ()Z 1
      // 248: ifeq 259
      // 24b: aload 2
      // 24c: goto 265
      // 24f: ldc2_w 8551151285456654453
      // 252: lload 3
      // 253: invokedynamic N (Ljava/lang/Object;JJ)La/Pl; bsm=a/OC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 258: athrow
      // 259: aload 2
      // 25a: aload 6
      // 25c: ldc2_w 8549673939723605933
      // 25f: lload 3
      // 260: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)La/D_; bsm=a/OC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 265: areturn
      // try (45 -> 55): 56 a/Pl
      // try (92 -> 101): 102 a/Pl
      // try (113 -> 137): 138 a/Pl
      // try (123 -> 152): 153 a/Pl
      // try (175 -> 184): 185 a/Pl
      // try (182 -> 192): 193 a/Pl
      // try (189 -> 206): 207 a/Pl
      // try (233 -> 237): 237 a/Pl
   }

   private native jn M(Object[] var1);

   private native jn G(Object[] var1);

   private native jn m(Object[] var1);

   private native jn k(Object[] var1);

   private static native boolean Y(Object[] var0);

   static {
      Loader.initClass(OC.class);
      _2a2cbb9a0f1159a64fecc75f83045597();
   }

   private static native Pl a(Pl var0);

   private static native int a(int var0, long var1);

   private static native int a(int var0, long var1, int var3, int var4, long var5);

   private static native int a(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite a(Lookup var0, String var1, MethodType var2);

   private static native long b(int var0, long var1);

   private static native long a(int var0, long var1, long var3, int var5, long var6);

   private static native long b(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite b(Lookup var0, String var1, MethodType var2);

   private static native int a(long var0, long var2);

   private static native void a();

   private static native Class b(long var0, long var2);

   private static native Field a(Class var0, String var1, Class var2);

   private static native Field b(Class var0, String var1, Class var2);

   private static native Field c(long var0, long var2);

   private static native Method a(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method b(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static Method d(long var0, long var2) {
      int var4 = a(var0, var2);
      Object var5 = gb[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = hb[var4];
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
            gb[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(539735436498056L, 0L);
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
                  gb[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(539735436498056L, 0L);
         }
      }
   }

   private static native MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6);

   private static native Object a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4);

   private static native CallSite c(Lookup var0, String var1, MethodType var2);

   private static native void _2a2cbb9a0f1159a64fecc75f83045597();
}
