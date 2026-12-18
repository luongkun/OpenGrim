package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.concurrent.ConcurrentMap;
import java.util.function.LongSupplier;
import native.Loader;
import org.jspecify.annotations.Nullable;

public class C06 {
   private static Comparator<nB> f;
   private final db Q;
   private final LongSupplier K;
   final Lu d;
   final Lu m;
   final LM<nB> T;
   final LM<nB> U;
   final LM<nB> V;
   final HO x;
   final HO e;
   final HO I;
   final HO N;
   final LA A;
   final Lu q;
   final Lu c;
   final HO p;
   final iG X;
   private final List<List<nB>> D;
   private final Set<bX> n;
   private boolean B;
   private long i;
   private @Nullable nB E;
   private long G;
   private boolean M;
   private int u;
   private int v;
   private int j;
   private static long a;
   private static long[] b;
   private static ConcurrentMap g;
   private static Map h;
   private static long[] k;
   private static ConcurrentMap l;
   private static Map o;
   private static Object[] r;
   private static String[] s;

   public C06(Uj var1, db var2, LongSupplier var3) {
      long var4 = a ^ 126087094192408L;
      long var6 = var4 ^ 84562867135273L;
      super();
      int[] var10000 = c<"ó">(211370619155176512L, var4);
      this.D = new ArrayList<>();
      this.n = Collections.newSetFromMap(new IdentityHashMap<>());
      int[] var8 = var10000;
      this.i = b<"v">(31360, 3299054560977155456L ^ var4);
      this.Q = var2;
      this.K = var3;
      int var9 = 0;
      nx[] var10 = nx.values();
      int var11 = var10.length;
      int var12 = 0;

      while (true) {
         if (var12 < var11) {
            nx var13 = var10[var12];
            if (var8 == null) {
               break;
            }

            List var14 = c<"ë">(var2, var13, 210247470474561190L, var4);
            ArrayList var15 = new ArrayList(var14.size());
            int var16 = 0;

            label46: {
               while (var16 < var14.size()) {
                  try {
                     var19 = var15.add(new nB(var16 + 1, (x5)var14.get(var16)));
                     if (var8 == null) {
                        break label46;
                     }

                     var16++;
                     if (var8 != null) {
                        continue;
                     }
                  } catch (Pl var18) {
                     throw c<"ó">(var18, 211788186661026794L, var4);
                  }

                  label36: {
                     try {
                        if (c<"ó">(210279008767857501L, var4)) {
                           var20 = false;
                           break label36;
                        }
                     } catch (Pl var17) {
                        throw c<"ó">(var17, 211788186661026794L, var4);
                     }

                     var20 = true;
                  }

                  c<"ó">(var20, 209743926979077214L, var4);
                  break;
               }

               this.D.add(var15);
               var19 = Math.max(var9, var15.size());
            }

            var9 = var19;
            var12++;
            if (var8 != null) {
               continue;
            }
         }

         this.d = c<"ë">(var1, 0, 210656933212079465L, var4);
         this.m = c<"ë">(var1, -1, 210656933212079465L, var4);
         this.T = c<"ë">(var1, 1, 209853186035105738L, var4);
         this.U = c<"ë">(var1, var9, 209853186035105738L, var4);
         this.V = c<"ë">(var1, var9, 209853186035105738L, var4);
         this.x = c<"ë">(var1, false, 210972459967797556L, var4);
         this.e = c<"ë">(var1, false, 210972459967797556L, var4);
         this.I = c<"ë">(var1, false, 210972459967797556L, var4);
         this.N = c<"ë">(var1, false, 210972459967797556L, var4);
         this.A = c<"ë">(var1, a<"z">(12035, 6124649964574561860L ^ var4), 210046410195739757L, var4);
         this.q = c<"ë">(var1, 0, 210656933212079465L, var4);
         this.c = c<"ë">(var1, 0, 210656933212079465L, var4);
         this.p = c<"ë">(var1, false, 210972459967797556L, var4);
         this.X = new iG(var1);
         this.X.c.f.P(false);
         this.Y(new Object[]{var6});
         break;
      }
   }

   public native void Z(bX var1, String var2);

   public native void K();

   public void d() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/C06.a J
      // 003: ldc2_w 95229860764162
      // 006: lxor
      // 007: lstore 1
      // 008: lload 1
      // 009: dup2
      // 00a: ldc2_w 115278228238387
      // 00d: lxor
      // 00e: lstore 3
      // 00f: pop2
      // 010: ldc2_w 1293892389282434906
      // 013: lload 1
      // 014: invokedynamic ó (JJ)[I bsm=a/C06.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 019: astore 5
      // 01b: aload 0
      // 01c: getfield a/C06.p La/HO;
      // 01f: ldc2_w 1294264589704847526
      // 022: lload 1
      // 023: invokedynamic ë (Ljava/lang/Object;JJ)Z bsm=a/C06.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 028: dup
      // 029: istore 9
      // 02b: aload 5
      // 02d: ifnull 074
      // 030: ifeq 057
      // 033: goto 040
      // 036: ldc2_w 1290923456618948848
      // 039: lload 1
      // 03a: invokedynamic ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/C06.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03f: athrow
      // 040: iload 9
      // 042: sipush 24533
      // 045: ldc2_w 2867350063509058949
      // 048: lload 1
      // 049: lxor
      // 04a: invokedynamic z (IJ)I bsm=a/C06.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04f: ixor
      // 050: istore 10
      // 052: aload 5
      // 054: ifnonnull 31e
      // 057: iload 9
      // 059: sipush 21528
      // 05c: ldc2_w 5219463045099830860
      // 05f: lload 1
      // 060: lxor
      // 061: invokedynamic z (IJ)I bsm=a/C06.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 066: ixor
      // 067: goto 074
      // 06a: ldc2_w 1290923456618948848
      // 06d: lload 1
      // 06e: invokedynamic ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/C06.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 073: athrow
      // 074: istore 10
      // 076: aload 5
      // 078: ifnonnull 31e
      // 07b: aload 0
      // 07c: getfield a/C06.c La/Lu;
      // 07f: aload 0
      // 080: getfield a/C06.c La/Lu;
      // 083: ldc2_w 1293461900877129796
      // 086: lload 1
      // 087: invokedynamic ë (Ljava/lang/Object;JJ)I bsm=a/C06.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08c: bipush 1
      // 08d: iadd
      // 08e: ldc2_w 1294378773589489410
      // 091: lload 1
      // 092: invokedynamic ë (Ljava/lang/Object;IJJ)V bsm=a/C06.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 097: aload 5
      // 099: ifnull 0dc
      // 09c: goto 0a9
      // 09f: ldc2_w 1290923456618948848
      // 0a2: lload 1
      // 0a3: invokedynamic ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/C06.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a8: athrow
      // 0a9: aload 0
      // 0aa: getfield a/C06.u I
      // 0ad: dup
      // 0ae: istore 9
      // 0b0: ifle 0ca
      // 0b3: iload 9
      // 0b5: sipush 3732
      // 0b8: ldc2_w 8441803582404289735
      // 0bb: lload 1
      // 0bc: lxor
      // 0bd: invokedynamic z (IJ)I bsm=a/C06.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c2: ixor
      // 0c3: istore 10
      // 0c5: aload 5
      // 0c7: ifnonnull 31e
      // 0ca: iload 9
      // 0cc: sipush 8922
      // 0cf: ldc2_w 4423902544652912783
      // 0d2: lload 1
      // 0d3: lxor
      // 0d4: invokedynamic z (IJ)I bsm=a/C06.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d9: ixor
      // 0da: istore 10
      // 0dc: aload 5
      // 0de: ifnonnull 31e
      // 0e1: aload 0
      // 0e2: aload 5
      // 0e4: ifnull 136
      // 0e7: goto 0f4
      // 0ea: ldc2_w 1290923456618948848
      // 0ed: lload 1
      // 0ee: invokedynamic ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/C06.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f3: athrow
      // 0f4: dup
      // 0f5: getfield a/C06.u I
      // 0f8: bipush 1
      // 0f9: isub
      // 0fa: dup_x1
      // 0fb: putfield a/C06.u I
      // 0fe: ifne 135
      // 101: goto 10e
      // 104: ldc2_w 1290923456618948848
      // 107: lload 1
      // 108: invokedynamic ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/C06.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10d: athrow
      // 10e: aload 0
      // 10f: getfield a/C06.m La/Lu;
      // 112: aload 0
      // 113: getfield a/C06.d La/Lu;
      // 116: ldc2_w 1293461900877129796
      // 119: lload 1
      // 11a: invokedynamic ë (Ljava/lang/Object;JJ)I bsm=a/C06.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11f: ldc2_w 1294378773589489410
      // 122: lload 1
      // 123: invokedynamic ë (Ljava/lang/Object;IJJ)V bsm=a/C06.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 128: goto 135
      // 12b: ldc2_w 1290923456618948848
      // 12e: lload 1
      // 12f: invokedynamic ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/C06.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 134: athrow
      // 135: aload 0
      // 136: aload 5
      // 138: ifnull 188
      // 13b: getfield a/C06.M Z
      // 13e: ifeq 187
      // 141: goto 14e
      // 144: ldc2_w 1290923456618948848
      // 147: lload 1
      // 148: invokedynamic ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/C06.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14d: athrow
      // 14e: aload 0
      // 14f: sipush 13541
      // 152: ldc2_w 2519643745479122617
      // 155: lload 1
      // 156: lxor
      // 157: invokedynamic z (IJ)I bsm=a/C06.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15c: putfield a/C06.M Z
      // 15f: aload 0
      // 160: aload 0
      // 161: getfield a/C06.K Ljava/util/function/LongSupplier;
      // 164: invokeinterface java/util/function/LongSupplier.getAsLong ()J 1
      // 169: sipush 25480
      // 16c: ldc2_w 8497761581178093459
      // 16f: lload 1
      // 170: lxor
      // 171: invokedynamic v (IJ)J bsm=a/C06.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 176: ladd
      // 177: putfield a/C06.i J
      // 17a: goto 187
      // 17d: ldc2_w 1290923456618948848
      // 180: lload 1
      // 181: invokedynamic ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/C06.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 186: athrow
      // 187: aload 0
      // 188: getfield a/C06.E La/nB;
      // 18b: astore 6
      // 18d: aload 6
      // 18f: ifnull 1f8
      // 192: aload 0
      // 193: getfield a/C06.K Ljava/util/function/LongSupplier;
      // 196: invokeinterface java/util/function/LongSupplier.getAsLong ()J 1
      // 19b: aload 0
      // 19c: getfield a/C06.G J
      // 19f: aload 5
      // 1a1: ifnull 20f
      // 1a4: goto 1b1
      // 1a7: ldc2_w 1290923456618948848
      // 1aa: lload 1
      // 1ab: invokedynamic ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/C06.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b0: athrow
      // 1b1: lcmp
      // 1b2: iflt 1f8
      // 1b5: goto 1c2
      // 1b8: ldc2_w 1290923456618948848
      // 1bb: lload 1
      // 1bc: invokedynamic ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/C06.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c1: athrow
      // 1c2: aload 6
      // 1c4: bipush 0
      // 1c5: bipush 1
      // 1c6: anewarray 4
      // 1c9: dup_x1
      // 1ca: swap
      // 1cb: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 1ce: bipush 0
      // 1cf: swap
      // 1d0: aastore
      // 1d1: invokevirtual a/nB.A ([Ljava/lang/Object;)V
      // 1d4: aload 0
      // 1d5: aconst_null
      // 1d6: putfield a/C06.E La/nB;
      // 1d9: aload 0
      // 1da: lload 3
      // 1db: bipush 1
      // 1dc: anewarray 4
      // 1df: dup_x2
      // 1e0: dup_x2
      // 1e1: pop
      // 1e2: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1e5: bipush 0
      // 1e6: swap
      // 1e7: aastore
      // 1e8: invokevirtual a/C06.Y ([Ljava/lang/Object;)V
      // 1eb: goto 1f8
      // 1ee: ldc2_w 1290923456618948848
      // 1f1: lload 1
      // 1f2: invokedynamic ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/C06.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f7: athrow
      // 1f8: aload 0
      // 1f9: aload 5
      // 1fb: ifnull 2a4
      // 1fe: getfield a/C06.i J
      // 201: lconst_0
      // 202: goto 20f
      // 205: ldc2_w 1290923456618948848
      // 208: lload 1
      // 209: invokedynamic ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/C06.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20e: athrow
      // 20f: lcmp
      // 210: iflt 2a3
      // 213: aload 0
      // 214: aload 5
      // 216: ifnull 2a4
      // 219: goto 226
      // 21c: ldc2_w 1290923456618948848
      // 21f: lload 1
      // 220: invokedynamic ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/C06.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 225: athrow
      // 226: getfield a/C06.K Ljava/util/function/LongSupplier;
      // 229: invokeinterface java/util/function/LongSupplier.getAsLong ()J 1
      // 22e: aload 0
      // 22f: getfield a/C06.i J
      // 232: lcmp
      // 233: iflt 2a3
      // 236: goto 243
      // 239: ldc2_w 1290923456618948848
      // 23c: lload 1
      // 23d: invokedynamic ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/C06.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 242: athrow
      // 243: aload 0
      // 244: getfield a/C06.D Ljava/util/List;
      // 247: aload 0
      // 248: getfield a/C06.d La/Lu;
      // 24b: ldc2_w 1293461900877129796
      // 24e: lload 1
      // 24f: invokedynamic ë (Ljava/lang/Object;JJ)I bsm=a/C06.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 254: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 259: checkcast java/util/List
      // 25c: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 261: goto 26e
      // 264: ldc2_w 1290923456618948848
      // 267: lload 1
      // 268: invokedynamic ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/C06.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26d: athrow
      // 26e: astore 7
      // 270: aload 7
      // 272: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 277: ifeq 2a3
      // 27a: aload 7
      // 27c: aload 5
      // 27e: ifnull 26e
      // 281: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 286: checkcast a/nB
      // 289: astore 8
      // 28b: aload 5
      // 28d: aload 8
      // 28f: bipush 0
      // 290: anewarray 4
      // 293: invokevirtual a/nB.S ([Ljava/lang/Object;)La/x5;
      // 296: bipush 1
      // 297: ldc2_w 1294759593551910484
      // 29a: lload 1
      // 29b: invokedynamic ë (Ljava/lang/Object;ZJJ)V bsm=a/C06.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a0: ifnonnull 270
      // 2a3: aload 0
      // 2a4: getfield a/C06.B Z
      // 2a7: dup
      // 2a8: aload 5
      // 2aa: ifnull 2e5
      // 2ad: istore 9
      // 2af: ifeq 2c9
      // 2b2: iload 9
      // 2b4: sipush 29819
      // 2b7: ldc2_w 2640076501029068333
      // 2ba: lload 1
      // 2bb: lxor
      // 2bc: invokedynamic z (IJ)I bsm=a/C06.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c1: ixor
      // 2c2: istore 10
      // 2c4: aload 5
      // 2c6: ifnonnull 31e
      // 2c9: iload 9
      // 2cb: sipush 6760
      // 2ce: ldc2_w 946996991726121008
      // 2d1: lload 1
      // 2d2: lxor
      // 2d3: invokedynamic z (IJ)I bsm=a/C06.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d8: goto 2e5
      // 2db: ldc2_w 1290923456618948848
      // 2de: lload 1
      // 2df: invokedynamic ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/C06.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e4: athrow
      // 2e5: ixor
      // 2e6: istore 10
      // 2e8: aload 5
      // 2ea: ifnonnull 31e
      // 2ed: aload 0
      // 2ee: sipush 13541
      // 2f1: ldc2_w 2519643745479122617
      // 2f4: lload 1
      // 2f5: lxor
      // 2f6: invokedynamic z (IJ)I bsm=a/C06.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2fb: putfield a/C06.B Z
      // 2fe: aload 0
      // 2ff: lload 3
      // 300: bipush 1
      // 301: anewarray 4
      // 304: dup_x2
      // 305: dup_x2
      // 306: pop
      // 307: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 30a: bipush 0
      // 30b: swap
      // 30c: aastore
      // 30d: invokevirtual a/C06.Y ([Ljava/lang/Object;)V
      // 310: goto 31d
      // 313: ldc2_w 1290923456618948848
      // 316: lload 1
      // 317: invokedynamic ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/C06.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31c: athrow
      // 31d: return
      // 31e: iload 10
      // 320: iload 9
      // 322: ixor
      // 323: sipush 21528
      // 326: ldc2_w 5219463045099830860
      // 329: lload 1
      // 32a: lxor
      // 32b: invokedynamic z (IJ)I bsm=a/C06.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 330: ixor
      // 331: tableswitch 39 0 5 -142 -508 -592 -20 -694 -68
      // 358: aconst_null
      // 359: athrow
      // try (21 -> 24): 25 a/Pl
      // try (37 -> 46): 47 a/Pl
      // try (52 -> 68): 69 a/Pl
      // try (96 -> 101): 102 a/Pl
      // try (98 -> 113): 114 a/Pl
      // try (106 -> 128): 129 a/Pl
      // try (134 -> 138): 139 a/Pl
      // try (136 -> 161): 162 a/Pl
      // try (169 -> 178): 179 a/Pl
      // try (171 -> 185): 186 a/Pl
      // try (183 -> 216): 217 a/Pl
      // try (221 -> 226): 227 a/Pl
      // try (231 -> 236): 237 a/Pl
      // try (233 -> 247): 248 a/Pl
      // try (241 -> 262): 263 a/Pl
      // try (302 -> 310): 311 a/Pl
      // try (317 -> 338): 339 a/Pl
   }

   native void q(Object[] var1);

   native void o(Object[] var1);

   native void g(Object[] var1);

   native void M(Object[] var1);

   native void y(Object[] var1);

   native void Q(Object[] var1);

   native void v(Object[] var1);

   native void b(Object[] var1);

   native void m(Object[] var1);

   native void i(Object[] var1);

   void z(Object[] param1) {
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
      // 00c: bipush 1
      // 00d: aaload
      // 00e: checkcast a/Sn
      // 011: astore 2
      // 012: pop
      // 013: getstatic a/C06.a J
      // 016: lload 3
      // 017: lxor
      // 018: lstore 3
      // 019: lload 3
      // 01a: dup2
      // 01b: ldc2_w 1999810161419
      // 01e: lxor
      // 01f: lstore 5
      // 021: dup2
      // 022: ldc2_w 43548736592404
      // 025: lxor
      // 026: lstore 7
      // 028: dup2
      // 029: ldc2_w 80358829036394
      // 02c: lxor
      // 02d: lstore 9
      // 02f: dup2
      // 030: ldc2_w 20366052860457
      // 033: lxor
      // 034: lstore 11
      // 036: pop2
      // 037: ldc2_w -8940016790935544512
      // 03a: lload 3
      // 03b: invokedynamic ó (JJ)[I bsm=a/C06.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 040: aload 0
      // 041: aload 2
      // 042: bipush 0
      // 043: anewarray 4
      // 046: invokevirtual a/Sn.h ([Ljava/lang/Object;)I
      // 049: lload 9
      // 04b: dup2_x1
      // 04c: pop2
      // 04d: bipush 2
      // 04e: anewarray 4
      // 051: dup_x1
      // 052: swap
      // 053: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 056: bipush 1
      // 057: swap
      // 058: aastore
      // 059: dup_x2
      // 05a: dup_x2
      // 05b: pop
      // 05c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 05f: bipush 0
      // 060: swap
      // 061: aastore
      // 062: invokevirtual a/C06.D ([Ljava/lang/Object;)La/nB;
      // 065: astore 14
      // 067: astore 13
      // 069: aload 14
      // 06b: aload 13
      // 06d: ifnull 083
      // 070: ifnonnull 081
      // 073: goto 080
      // 076: ldc2_w -8939589911800087830
      // 079: lload 3
      // 07a: invokedynamic ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/C06.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07f: athrow
      // 080: return
      // 081: aload 14
      // 083: bipush 0
      // 084: anewarray 4
      // 087: invokevirtual a/nB.S ([Ljava/lang/Object;)La/x5;
      // 08a: astore 15
      // 08c: aload 0
      // 08d: aload 14
      // 08f: bipush 0
      // 090: anewarray 4
      // 093: invokevirtual a/nB.e ([Ljava/lang/Object;)I
      // 096: putfield a/C06.v I
      // 099: aload 0
      // 09a: getfield a/C06.x La/HO;
      // 09d: bipush 1
      // 09e: ldc2_w -8942011952108542499
      // 0a1: lload 3
      // 0a2: invokedynamic ë (Ljava/lang/Object;ZJJ)V bsm=a/C06.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a7: aload 0
      // 0a8: getfield a/C06.e La/HO;
      // 0ab: aload 2
      // 0ac: bipush 0
      // 0ad: anewarray 4
      // 0b0: invokevirtual a/Sn.r ([Ljava/lang/Object;)Z
      // 0b3: ldc2_w -8942011952108542499
      // 0b6: lload 3
      // 0b7: invokedynamic ë (Ljava/lang/Object;ZJJ)V bsm=a/C06.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bc: aload 15
      // 0be: ldc2_w -8941316891958764712
      // 0c1: lload 3
      // 0c2: invokedynamic ë (Ljava/lang/Object;JJ)Z bsm=a/C06.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c7: lload 3
      // 0c8: lconst_0
      // 0c9: lcmp
      // 0ca: iflt 123
      // 0cd: aload 13
      // 0cf: ifnull 123
      // 0d2: ifne 109
      // 0d5: goto 0e2
      // 0d8: ldc2_w -8939589911800087830
      // 0db: lload 3
      // 0dc: invokedynamic ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/C06.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e1: athrow
      // 0e2: aload 15
      // 0e4: bipush 1
      // 0e5: ldc2_w -8940408327027691591
      // 0e8: lload 3
      // 0e9: invokedynamic ë (Ljava/lang/Object;ZJJ)La/x5; bsm=a/C06.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ee: pop
      // 0ef: aload 0
      // 0f0: aload 14
      // 0f2: bipush 0
      // 0f3: anewarray 4
      // 0f6: invokevirtual a/nB.e ([Ljava/lang/Object;)I
      // 0f9: putfield a/C06.j I
      // 0fc: goto 109
      // 0ff: ldc2_w -8939589911800087830
      // 102: lload 3
      // 103: invokedynamic ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/C06.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 108: athrow
      // 109: aload 14
      // 10b: lload 5
      // 10d: bipush 1
      // 10e: anewarray 4
      // 111: dup_x2
      // 112: dup_x2
      // 113: pop
      // 114: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 117: bipush 0
      // 118: swap
      // 119: aastore
      // 11a: ldc2_w -8940427993181586361
      // 11d: lload 3
      // 11e: invokedynamic ë (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/C06.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 123: aload 13
      // 125: ifnull 174
      // 128: ifne 1c6
      // 12b: goto 138
      // 12e: ldc2_w -8939589911800087830
      // 131: lload 3
      // 132: invokedynamic ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/C06.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 137: athrow
      // 138: aload 15
      // 13a: invokestatic a/mJ.values ()[La/mJ;
      // 13d: aload 2
      // 13e: bipush 0
      // 13f: anewarray 4
      // 142: invokevirtual a/Sn.G ([Ljava/lang/Object;)I
      // 145: aaload
      // 146: ldc2_w -8941014568717235923
      // 149: lload 3
      // 14a: invokedynamic ë (Ljava/lang/Object;Ljava/lang/Object;JJ)La/x5; bsm=a/C06.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14f: pop
      // 150: aload 13
      // 152: ifnull 1d9
      // 155: goto 162
      // 158: ldc2_w -8939589911800087830
      // 15b: lload 3
      // 15c: invokedynamic ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/C06.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 161: athrow
      // 162: aload 15
      // 164: instanceof a/C1
      // 167: goto 174
      // 16a: ldc2_w -8939589911800087830
      // 16d: lload 3
      // 16e: invokedynamic ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/C06.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 173: athrow
      // 174: ifeq 1c6
      // 177: aload 15
      // 179: invokestatic a/sV.values ()[La/sV;
      // 17c: aload 2
      // 17d: bipush 0
      // 17e: anewarray 4
      // 181: invokevirtual a/Sn.L ([Ljava/lang/Object;)I
      // 184: aaload
      // 185: ldc2_w -8940860052660935999
      // 188: lload 3
      // 189: invokedynamic ë (Ljava/lang/Object;Ljava/lang/Object;JJ)La/x5; bsm=a/C06.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18e: pop
      // 18f: aload 0
      // 190: aload 14
      // 192: aload 2
      // 193: bipush 0
      // 194: anewarray 4
      // 197: invokevirtual a/Sn.M ([Ljava/lang/Object;)I
      // 19a: lload 7
      // 19c: bipush 3
      // 19d: anewarray 4
      // 1a0: dup_x2
      // 1a1: dup_x2
      // 1a2: pop
      // 1a3: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1a6: bipush 2
      // 1a7: swap
      // 1a8: aastore
      // 1a9: dup_x1
      // 1aa: swap
      // 1ab: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1ae: bipush 1
      // 1af: swap
      // 1b0: aastore
      // 1b1: dup_x1
      // 1b2: swap
      // 1b3: bipush 0
      // 1b4: swap
      // 1b5: aastore
      // 1b6: invokevirtual a/C06.F ([Ljava/lang/Object;)V
      // 1b9: goto 1c6
      // 1bc: ldc2_w -8939589911800087830
      // 1bf: lload 3
      // 1c0: invokedynamic ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/C06.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c5: athrow
      // 1c6: aload 0
      // 1c7: lload 11
      // 1c9: bipush 1
      // 1ca: anewarray 4
      // 1cd: dup_x2
      // 1ce: dup_x2
      // 1cf: pop
      // 1d0: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1d3: bipush 0
      // 1d4: swap
      // 1d5: aastore
      // 1d6: invokevirtual a/C06.Y ([Ljava/lang/Object;)V
      // 1d9: return
      // try (64 -> 68): 69 a/Pl
      // try (79 -> 111): 112 a/Pl
      // try (110 -> 128): 129 a/Pl
      // try (147 -> 150): 151 a/Pl
      // try (149 -> 168): 169 a/Pl
      // try (155 -> 175): 176 a/Pl
      // try (180 -> 220): 221 a/Pl
   }

   native void a(Object[] var1);

   native void B(Object[] var1);

   native void f(Object[] var1);

   private native void W(Object[] var1);

   private native nx Z(Object[] var1);

   private native @Nullable nB D(Object[] var1);

   private native void F(Object[] var1);

   private native void Y(Object[] var1);

   private static native void l(Object[] var0);

   static {
      Loader.initClass(C06.class);
      _06b11faf85e5b48822d3953c8c12f396();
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
      Object var5 = r[var4];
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
            r[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(1826913644116673L, 0L);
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
                  r[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(1826913644116673L, 0L);
         }
      }
   }

   private static native MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6);

   private static native Object a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4);

   private static native CallSite c(Lookup var0, String var1, MethodType var2);

   private static native void _06b11faf85e5b48822d3953c8c12f396();
}
