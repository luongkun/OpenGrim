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
import java.util.UUID;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicIntegerArray;
import java.util.function.Supplier;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public non-sealed class BP<T> extends BF<T> {
   private static final int L;
   private static final int i;
   private static final int G;
   private static final int X;
   private final int R;
   private final Object[] U;
   private final long[] u;
   private final long[] w;
   private final AtomicIntegerArray B;
   private final zI<T> N;
   private final j<T> o;
   private long t;
   private volatile long h;
   private boolean I;
   private static final long a = odd.VS(MethodHandles.lookup().lookupClass());
   private static final long[] c;
   private static final ConcurrentMap d;
   private static final Map e = new HashMap(13);
   private static final long[] f;
   private static final ConcurrentMap g;
   private static final Map j;
   private static final Object[] n = new Object[40];
   private static final String[] p = new String[40];

   // $VF: Irreducible bytecode was duplicated to produce valid code
   BP(CJj var1, long var2, int var4, Supplier var5, zI var6, j var7) {
      var2 = a ^ var2;
      long var8 = var2 ^ 41824417307569L;
      super(var1, var8);
      String var10000 = d<"y">(1509345478681086860L, var2);
      this.R = var4;
      this.U = new Object[var4];
      String var10 = var10000;
      this.u = new long[var4];
      this.w = new long[var4];
      this.B = new AtomicIntegerArray(var4);
      this.N = var6;
      this.o = var7;
      int var11 = 0;

      label29:
      while (true) {
         if (var11 < var4) {
            this.U[var11] = d<"y">(new Object[]{var5.get()}, 1508970023793945261L, var2);
            var11++;
            if (var10 != null) {
               continue;
            }
         }

         while (-1921441137719126576L >= var2) {
            var11++;
            if (var10 != null) {
               continue label29;
            }
         }

         try {
            if (!d<"y">(1509480222483341182L, var2)) {
               d<"y">("OmRtgb", 1512307254025228512L, var2);
            }

            return;
         } catch (RuntimeException var12) {
            throw d<"y">(var12, 1512436904680805795L, var2);
         }
      }
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public long u() {
      long var1 = a ^ 24615731140836L;
      long var3 = var1 ^ 41523919680928L;
      long var5 = var1 ^ 7640373319124L;
      String var10000 = d<"y">(-7168541522020514822L, var1);
      Object var8;
      synchronized (var8 = d<"A">(this, -7168502532091443053L, var1)){} // $VF: monitorenter 
      String var7 = var10000;

      try {
         label77: {
            label72: {
               try {
                  var19 = this;
                  if (var7 == null) {
                     break label72;
                  }

                  if (this.I) {
                     break label77;
                  }
               } catch (RuntimeException var17) {
                  throw d<"y">(var17, -7166566650080895531L, var1);
               }

               var19 = this;
            }

            label63: {
               label62: {
                  try {
                     if (var7 == null) {
                        break label62;
                     }

                     if (var19.t - this.h >= this.R) {
                        break label63;
                     }
                  } catch (RuntimeException var16) {
                     throw d<"y">(var16, -7166566650080895531L, var1);
                  }

                  var19 = this;
               }

               long var9 = var19.t++;
               int var11 = d<"F">(this, new Object[]{var9}, -7168280638757104508L, var1);
               this.u[var11] = var9;
               this.w[var11] = d<"F">(d<"A">(this, -7168234436945461851L, var1), new Object[]{var3}, -7166858955679970660L, var1);
               this.B.set(var11, 1);
               d<"F">(d<"A">(this, -7168234436945461851L, var1), new Object[]{var5}, -7166636118583733354L, var1);
               // $VF: monitorexit
               return var9;
            }

            long var21 = b<"g">(20261, 7165551712780235251L ^ var1);
            // $VF: monitorexit
            return var21;
         }

         long var20 = b<"g">(13564, 3901088209294707243L ^ var1);
         // $VF: monitorexit
         return var20;
      } finally {
         // $VF: monitorexit
      }
   }

   @Override
   public T n(long var1) {
      long var3 = a ^ 61713776522503L;
      long var5 = var3 ^ 99431607413981L;
      Object[] var10000 = this.U;
      Object[] var10005 = new Object[]{null, var5};
      var10005[0] = var1;
      return (T)var10000[d<"F">(this, var10005, -5663574103504761607L, var3)];
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public boolean p(long var1) {
      long var3 = a ^ 128627428993936L;
      long var5 = var3 ^ 24953930854986L;
      String var10000 = d<"y">(3454361968290033806L, var3);
      Object var8;
      synchronized (var8 = d<"A">(this, 3454329574763805671L, var3)){} // $VF: monitorenter 
      String var7 = var10000;

      try {
         Object[] var10004 = new Object[]{null, var5};
         var10004[0] = var1;
         int var9 = d<"F">(this, var10004, 3454750749491450478L, var3);

         label46: {
            label45: {
               try {
                  var15 = this;
                  if (var7 == null) {
                     break label45;
                  }

                  if (this.I) {
                     break label46;
                  }
               } catch (RuntimeException var13) {
                  throw d<"y">(var13, 3458587514747219617L, var3);
               }

               var15 = this;
            }

            var15.B.set(var9, 2);
            // $VF: monitorexit
            return true;
         }

         this.B.set(var9, 3);
         // $VF: monitorexit
         return false;
      } finally {
         // $VF: monitorexit
      }
   }

   @Override
   public void l(long var1) {
      long var3 = a ^ 44979883838239L;
      long var5 = var3 ^ 82080380097221L;
      synchronized (d<"A">(this, 1116719425272486760L, var3)) {
         AtomicIntegerArray var10000 = this.B;
         Object[] var10005 = new Object[]{null, var5};
         var10005[0] = var1;
         var10000.set(d<"F">(this, var10005, 1116577785339114209L, var3), 3);
      }
   }

   @Override
   long f(Object[] param1) {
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
      // 0c: ldc2_w -1378298290684808287
      // 0f: lload 2
      // 10: invokedynamic y (JJ)Ljava/lang/String; bsm=a/BP.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15: aload 0
      // 16: aload 0
      // 17: getfield a/BP.h J
      // 1a: bipush 1
      // 1b: anewarray 70
      // 1e: dup_x2
      // 1f: dup_x2
      // 20: pop
      // 21: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 24: bipush 0
      // 25: swap
      // 26: aastore
      // 27: ldc2_w -1378573406379514657
      // 2a: lload 2
      // 2b: invokedynamic F (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/BP.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30: istore 5
      // 32: astore 4
      // 34: aload 0
      // 35: aload 4
      // 37: ifnull 6d
      // 3a: getfield a/BP.B Ljava/util/concurrent/atomic/AtomicIntegerArray;
      // 3d: iload 5
      // 3f: invokevirtual java/util/concurrent/atomic/AtomicIntegerArray.get (I)I
      // 42: ifne 6c
      // 45: goto 52
      // 48: ldc2_w -1382523805063959154
      // 4b: lload 2
      // 4c: invokedynamic y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/BP.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51: athrow
      // 52: sipush 31151
      // 55: ldc2_w 2730299681923135264
      // 58: lload 2
      // 59: lxor
      // 5a: invokedynamic g (IJ)J bsm=a/BP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f: goto 73
      // 62: ldc2_w -1382523805063959154
      // 65: lload 2
      // 66: invokedynamic y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/BP.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6b: athrow
      // 6c: aload 0
      // 6d: getfield a/BP.w [J
      // 70: iload 5
      // 72: laload
      // 73: lreturn
      // try (28 -> 35): 36 java/lang/RuntimeException
      // try (31 -> 46): 46 java/lang/RuntimeException
   }

   @Override
   C0Z p(Object[] param1) {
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
      // 00c: ldc2_w -418514426747214513
      // 00f: lload 2
      // 010: invokedynamic y (JJ)Ljava/lang/String; bsm=a/BP.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 015: aload 0
      // 016: getfield a/BP.h J
      // 019: lstore 5
      // 01b: astore 4
      // 01d: aload 0
      // 01e: lload 5
      // 020: bipush 1
      // 021: anewarray 70
      // 024: dup_x2
      // 025: dup_x2
      // 026: pop
      // 027: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 02a: bipush 0
      // 02b: swap
      // 02c: aastore
      // 02d: ldc2_w -418768163176582607
      // 030: lload 2
      // 031: invokedynamic F (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/BP.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 036: istore 7
      // 038: aload 0
      // 039: getfield a/BP.B Ljava/util/concurrent/atomic/AtomicIntegerArray;
      // 03c: iload 7
      // 03e: invokevirtual java/util/concurrent/atomic/AtomicIntegerArray.get (I)I
      // 041: istore 8
      // 043: iload 8
      // 045: lload 2
      // 046: ldc2_w -3601169383339607348
      // 049: lcmp
      // 04a: iflt 072
      // 04d: aload 4
      // 04f: ifnull 072
      // 052: bipush 1
      // 053: if_icmpeq 087
      // 056: goto 063
      // 059: ldc2_w -414850453423309984
      // 05c: lload 2
      // 05d: invokedynamic y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/BP.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 062: athrow
      // 063: iload 8
      // 065: goto 072
      // 068: ldc2_w -414850453423309984
      // 06b: lload 2
      // 06c: invokedynamic y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/BP.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 071: athrow
      // 072: aload 4
      // 074: ifnull 09d
      // 077: ifne 09b
      // 07a: goto 087
      // 07d: ldc2_w -414850453423309984
      // 080: lload 2
      // 081: invokedynamic y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/BP.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 086: athrow
      // 087: ldc2_w -414705993801639766
      // 08a: lload 2
      // 08b: invokedynamic Ø (JJ)La/C0Z; bsm=a/BP.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 090: areturn
      // 091: ldc2_w -414850453423309984
      // 094: lload 2
      // 095: invokedynamic y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/BP.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09a: athrow
      // 09b: iload 8
      // 09d: bipush 3
      // 09e: if_icmpne 0d8
      // 0a1: aload 0
      // 0a2: iload 7
      // 0a4: lload 5
      // 0a6: bipush 2
      // 0a7: anewarray 70
      // 0aa: dup_x2
      // 0ab: dup_x2
      // 0ac: pop
      // 0ad: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0b0: bipush 1
      // 0b1: swap
      // 0b2: aastore
      // 0b3: dup_x1
      // 0b4: swap
      // 0b5: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0b8: bipush 0
      // 0b9: swap
      // 0ba: aastore
      // 0bb: ldc2_w -414474915229679210
      // 0be: lload 2
      // 0bf: invokedynamic F (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/BP.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c4: ldc2_w -414756388410605772
      // 0c7: lload 2
      // 0c8: invokedynamic Ø (JJ)La/C0Z; bsm=a/BP.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cd: areturn
      // 0ce: ldc2_w -414850453423309984
      // 0d1: lload 2
      // 0d2: invokedynamic y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/BP.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d7: athrow
      // 0d8: aload 0
      // 0d9: getfield a/BP.N La/zI;
      // 0dc: aload 0
      // 0dd: getfield a/BP.U [Ljava/lang/Object;
      // 0e0: iload 7
      // 0e2: aaload
      // 0e3: aload 0
      // 0e4: getfield a/BP.w [J
      // 0e7: iload 7
      // 0e9: laload
      // 0ea: ldc2_w -418659723796721140
      // 0ed: lload 2
      // 0ee: invokedynamic F (Ljava/lang/Object;Ljava/lang/Object;JJJ)V bsm=a/BP.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f3: aload 0
      // 0f4: iload 7
      // 0f6: lload 5
      // 0f8: bipush 2
      // 0f9: anewarray 70
      // 0fc: dup_x2
      // 0fd: dup_x2
      // 0fe: pop
      // 0ff: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 102: bipush 1
      // 103: swap
      // 104: aastore
      // 105: dup_x1
      // 106: swap
      // 107: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 10a: bipush 0
      // 10b: swap
      // 10c: aastore
      // 10d: ldc2_w -414474915229679210
      // 110: lload 2
      // 111: invokedynamic F (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/BP.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 116: goto 141
      // 119: astore 9
      // 11b: aload 0
      // 11c: iload 7
      // 11e: lload 5
      // 120: bipush 2
      // 121: anewarray 70
      // 124: dup_x2
      // 125: dup_x2
      // 126: pop
      // 127: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 12a: bipush 1
      // 12b: swap
      // 12c: aastore
      // 12d: dup_x1
      // 12e: swap
      // 12f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 132: bipush 0
      // 133: swap
      // 134: aastore
      // 135: ldc2_w -414474915229679210
      // 138: lload 2
      // 139: invokedynamic F (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/BP.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13e: aload 9
      // 140: athrow
      // 141: ldc2_w -417741116561709016
      // 144: lload 2
      // 145: invokedynamic Ø (JJ)La/C0Z; bsm=a/BP.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14a: areturn
      // try (72 -> 99): 99 java/lang/RuntimeException
      // try (57 -> 67): 67 java/lang/RuntimeException
      // try (55 -> 58): 59 java/lang/RuntimeException
      // try (42 -> 50): 51 java/lang/RuntimeException
      // try (35 -> 44): 45 java/lang/RuntimeException
      // try (103 -> 116): 138 null
      // try (138 -> 139): 138 null
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   void P(Object[] var1) {
      long var2 = (Long)var1[0];
      String var10000 = d<"y">(5547988650464023424L, var2);
      Object var7;
      synchronized (var7 = d<"A">(this, 5547889186887522537L, var2)){} // $VF: monitorenter 
      String var4 = var10000;
      boolean var19 = false /* VF: Semaphore variable */;

      long var5;
      try {
         var19 = true;
         this.I = (boolean)a<"c">(16720, 6259214392320650936L ^ var2);
         var5 = this.t;
         // $VF: monitorexit
         var19 = false;
      } finally {
         if (var19) {
            // $VF: monitorexit
         }
      }

      var7 = null;
      long var8 = this.h;

      label140: {
         long var10001;
         while (true) {
            if (var8 < var5) {
               var29 = this;
               var10001 = var8;
               if (var2 < 1L || var4 == null) {
                  break;
               }

               int var10 = d<"F">(this, new Object[]{var8}, 5548282475102881022L, var2);
               int var11 = this.B.get(var10);

               label134: {
                  label133: {
                     try {
                        var30 = var11;
                        if (1L >= var2 || var4 == null) {
                           break label134;
                        }

                        if (var11 != 2) {
                           break label133;
                        }
                     } catch (RuntimeException var25) {
                        throw d<"y">(var25, 5544334272097062319L, var2);
                     }

                     try {
                        d<"F">(this.o, this.U[var10], 5544362520925617762L, var2);
                     } catch (RuntimeException var22) {
                        var7 = (RuntimeException)d<"y">(var7, var22, 5548017608071235168L, var2);
                     }
                  }

                  var30 = var11;
               }

               try {
                  if (var30 != 1) {
                     this.B.set(var10, 0);
                  }
               } catch (RuntimeException var21) {
                  throw d<"y">(var21, 5544334272097062319L, var2);
               }

               var8++;
               if (var4 != null) {
                  continue;
               }
            }

            if (1L > var2) {
               break label140;
            }

            var29 = this;
            var10001 = var5;
            break;
         }

         try {
            var29.h = var10001;
         } catch (RuntimeException var20) {
            throw d<"y">(var20, 5544334272097062319L, var2);
         }
      }

      try {
         if (var4 == null) {
            throw var7;
         }

         if (var7 == null) {
            return;
         }
      } catch (RuntimeException var24) {
         throw d<"y">(var24, 5544334272097062319L, var2);
      }

      throw var7;
   }

   private int K(Object[] param1) {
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
      // 0d: bipush 0
      // 0e: aaload
      // 0f: checkcast java/lang/Long
      // 12: invokevirtual java/lang/Long.longValue ()J
      // 15: lstore 2
      // 16: pop
      // 17: getstatic a/BP.a J
      // 1a: lload 4
      // 1c: lxor
      // 1d: lstore 4
      // 1f: ldc2_w -7359691796339734877
      // 22: lload 4
      // 24: invokedynamic y (JJ)Ljava/lang/String; bsm=a/BP.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: astore 6
      // 2b: lload 2
      // 2c: lconst_0
      // 2d: lcmp
      // 2e: aload 6
      // 30: ifnull 73
      // 33: ifge 5a
      // 36: goto 44
      // 39: ldc2_w -7362792063663843188
      // 3c: lload 4
      // 3e: invokedynamic y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/BP.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43: athrow
      // 44: new java/lang/IllegalArgumentException
      // 47: dup
      // 48: lload 2
      // 49: pop2
      // 4a: aconst_null
      // 4b: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 4e: athrow
      // 4f: ldc2_w -7362792063663843188
      // 52: lload 4
      // 54: invokedynamic y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/BP.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 59: athrow
      // 5a: aload 0
      // 5b: lload 2
      // 5c: bipush 1
      // 5d: anewarray 70
      // 60: dup_x2
      // 61: dup_x2
      // 62: pop
      // 63: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 66: bipush 0
      // 67: swap
      // 68: aastore
      // 69: ldc2_w -7360007114093850147
      // 6c: lload 4
      // 6e: invokedynamic F (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/BP.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 73: istore 7
      // 75: aload 0
      // 76: lload 4
      // 78: lconst_0
      // 79: lcmp
      // 7a: iflt aa
      // 7d: aload 6
      // 7f: ifnull aa
      // 82: getfield a/BP.u [J
      // 85: iload 7
      // 87: laload
      // 88: lload 2
      // 89: lcmp
      // 8a: ifne c9
      // 8d: goto 9b
      // 90: ldc2_w -7362792063663843188
      // 93: lload 4
      // 95: invokedynamic y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/BP.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9a: athrow
      // 9b: aload 0
      // 9c: goto aa
      // 9f: ldc2_w -7362792063663843188
      // a2: lload 4
      // a4: invokedynamic y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/BP.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a9: athrow
      // aa: getfield a/BP.B Ljava/util/concurrent/atomic/AtomicIntegerArray;
      // ad: iload 7
      // af: invokevirtual java/util/concurrent/atomic/AtomicIntegerArray.get (I)I
      // b2: aload 6
      // b4: ifnull e1
      // b7: bipush 1
      // b8: if_icmpeq df
      // bb: goto c9
      // be: ldc2_w -7362792063663843188
      // c1: lload 4
      // c3: invokedynamic y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/BP.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c8: athrow
      // c9: new java/lang/IllegalArgumentException
      // cc: dup
      // cd: lload 2
      // ce: pop2
      // cf: aconst_null
      // d0: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // d3: athrow
      // d4: ldc2_w -7362792063663843188
      // d7: lload 4
      // d9: invokedynamic y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/BP.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // de: athrow
      // df: iload 7
      // e1: ireturn
      // try (22 -> 28): 29 java/lang/RuntimeException
      // try (27 -> 40): 40 java/lang/RuntimeException
      // try (59 -> 72): 73 java/lang/RuntimeException
      // try (66 -> 78): 79 java/lang/RuntimeException
      // try (83 -> 90): 91 java/lang/RuntimeException
      // try (88 -> 102): 102 java/lang/RuntimeException
   }

   private void o(Object[] var1) {
      long var2 = (Long)var1[1];
      this.B.set((Integer)var1[0], 0);
      this.h = var2 + 1L;
   }

   private int V(Object[] var1) {
      long var2 = (Long)var1[0];
      return (int)(var2 % this.R);
   }

   static {
      b();
      long var11 = a ^ 89381201819462L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var19 = new long[5];
      int var16 = 0;
      String var17 = "J\u0099\u0006ú@4°AaFñõ- \u00864\u008a\u009f\u0015«gYÇú";
      int var18 = "J\u0099\u0006ú@4°AaFñõ- \u00864\u008a\u009f\u0015«gYÇú".length();
      byte var15 = 0;

      label41:
      while (true) {
         int var10001 = var15;
         var15 += 8;
         byte[] var20 = var17.substring(var10001, var15).getBytes("ISO-8859-1");
         long[] var25 = var19;
         var10001 = var16++;
         long var31 = (var20[0] & 255L) << 56
            | (var20[1] & 255L) << 48
            | (var20[2] & 255L) << 40
            | (var20[3] & 255L) << 32
            | (var20[4] & 255L) << 24
            | (var20[5] & 255L) << 16
            | (var20[6] & 255L) << 8
            | var20[7] & 255L;
         byte var34 = -1;

         while (true) {
            long var21 = var31;
            byte[] var23 = var13.doFinal(
               new byte[]{
                  (byte)(var21 >>> 56),
                  (byte)(var21 >>> 48),
                  (byte)(var21 >>> 40),
                  (byte)(var21 >>> 32),
                  (byte)(var21 >>> 24),
                  (byte)(var21 >>> 16),
                  (byte)(var21 >>> 8),
                  (byte)var21
               }
            );
            long var38 = (var23[0] & 255L) << 56
               | (var23[1] & 255L) << 48
               | (var23[2] & 255L) << 40
               | (var23[3] & 255L) << 32
               | (var23[4] & 255L) << 24
               | (var23[5] & 255L) << 16
               | (var23[6] & 255L) << 8
               | var23[7] & 255L;
            switch (var34) {
               case 0:
                  var25[var10001] = var38;
                  if (var15 >= var18) {
                     c = var19;
                     d = new ConcurrentHashMap();
                     L = a<"c">(29260, var11 ^ 1374785713058783870L);
                     i = a<"c">(566, var11 ^ 3817839003637862919L);
                     G = a<"c">(20764, var11 ^ 6011984079310684457L);
                     X = a<"c">(30880, var11 ^ 1547953452354087059L);
                     j = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[3];
                     int var3 = 0;
                     String var4 = "Þ\u001e\u0091?\u0095\u0097\u0017]Q\u001e@ZP\u0013oÒ\u0003¡\u0096L\nà\u008c$";
                     int var5 = "Þ\u001e\u0091?\u0095\u0097\u0017]Q\u001e@ZP\u0013oÒ\u0003¡\u0096L\nà\u008c$".length();
                     byte var2 = 0;

                     do {
                        int var29 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var29, var2).getBytes("ISO-8859-1");
                        var29 = var3++;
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
                        var38 = (var10[0] & 255L) << 56
                           | (var10[1] & 255L) << 48
                           | (var10[2] & 255L) << 40
                           | (var10[3] & 255L) << 32
                           | (var10[4] & 255L) << 24
                           | (var10[5] & 255L) << 16
                           | (var10[6] & 255L) << 8
                           | var10[7] & 255L;
                        byte var37 = -1;
                        var6[var29] = var38;
                     } while (var2 < var5);

                     f = var6;
                     g = new ConcurrentHashMap();
                     return;
                  }
                  break;
               default:
                  var25[var10001] = var38;
                  if (var15 < var18) {
                     continue label41;
                  }

                  var17 = "+j]8@ÓÐ©\bV\u000eè¡ó1\u0000";
                  var18 = "+j]8@ÓÐ©\bV\u000eè¡ó1\u0000".length();
                  var15 = 0;
            }

            byte var28 = var15;
            var15 += 8;
            var20 = var17.substring(var28, var15).getBytes("ISO-8859-1");
            var25 = var19;
            var10001 = var16++;
            var31 = (var20[0] & 255L) << 56
               | (var20[1] & 255L) << 48
               | (var20[2] & 255L) << 40
               | (var20[3] & 255L) << 32
               | (var20[4] & 255L) << 24
               | (var20[5] & 255L) << 16
               | (var20[6] & 255L) << 8
               | var20[7] & 255L;
            var34 = 0;
         }
      }
   }

   private static RuntimeException a(RuntimeException var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 25360;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = d.get(var14);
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
      long var5 = c[var3];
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
      Object[] var9 = (Object[])e.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            e.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/BP", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = d.putIfAbsent(var14, var17);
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

   private static int a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = a(var4, var5);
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
         throw new RuntimeException("a/BP" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static long b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 25173;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = g.get(var14);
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
         throw new RuntimeException("a/BP", var15);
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
      var10000 = g.putIfAbsent(var14, var17);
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

   private static long b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      long var7 = b(var4, var5);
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
         throw new RuntimeException("a/BP" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (p[var4] != null) {
         return var4;
      }

      Object var5 = n[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 34;
         case 1 -> 31;
         case 2 -> 44;
         case 3 -> 10;
         case 4 -> 6;
         case 5 -> 28;
         case 6 -> 48;
         case 7 -> 58;
         case 8 -> 3;
         case 9 -> 11;
         case 10 -> 37;
         case 11 -> 47;
         case 12 -> 29;
         case 13 -> 43;
         case 14 -> 36;
         case 15 -> 20;
         case 16 -> 52;
         case 17 -> 8;
         case 18 -> 21;
         case 19 -> 60;
         case 20 -> 59;
         case 21 -> 23;
         case 22 -> 38;
         case 23 -> 17;
         case 24 -> 62;
         case 25 -> 2;
         case 26 -> 4;
         case 27 -> 33;
         case 28 -> 39;
         case 29 -> 50;
         case 30 -> 27;
         case 31 -> 15;
         case 32 -> 12;
         case 33 -> 55;
         case 34 -> 7;
         case 35 -> 19;
         case 36 -> 46;
         case 37 -> 54;
         case 38 -> 53;
         case 39 -> 32;
         case 40 -> 30;
         case 41 -> 5;
         case 42 -> 56;
         case 43 -> 22;
         case 44 -> 9;
         case 45 -> 14;
         case 46 -> 13;
         case 47 -> 26;
         case 48 -> 1;
         case 49 -> 35;
         case 50 -> 18;
         case 51 -> 24;
         case 52 -> 40;
         case 53 -> 61;
         case 54 -> 25;
         case 55 -> 42;
         case 56 -> 49;
         case 57 -> 45;
         case 58 -> 16;
         case 59 -> 57;
         case 60 -> 63;
         case 61 -> 51;
         case 62 -> 0;
         default -> 41;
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

      p[var4] = new String(var13);
      return var4;
   }

   private static void b() {
      n[0] = "\t\u0001Ew";
      n[1] = "h7\u001emro\u001d\u0017\u0015bc |\u0019\u001eigz\b";
      n[2] = int.class;
      p[2] = "java/lang/Integer";
      n[3] = "\u001fLp3*\u0005\u0014Ca|K\u000b\u001fHe&";
      n[4] = "^\u0002O\u0007";
      n[5] = ";v{ANK0yj\u000e3S#~cG";
      n[6] = "9%\u0001F+u2*\u0010\tWl=0\u001eJ`\\+'\u0012Wqp<*";
      n[7] = "q\\!\u001e.X\u0004|*\u0011?\u0017er!\u001a;M\u0011";
      n[8] = "\\gzi";
      n[9] = "S[RE\u001c\rXTC\nf\tKUSEP\r\\";
      n[10] = "tp]";
      n[11] = void.class;
      p[11] = "java/lang/Void";
      n[12] = "6w/\u0014!";
      n[13] = "d%PV";
      n[14] = long.class;
      p[14] = "java/lang/Long";
      n[15] = "P\u0012]\n%\u0012%2V\u00054]D<]\u000e0\u00070";
      n[16] = "m\u0011T,g";
      n[17] = "$w\t5HQQW\u0002:Y\u001e0Y\t1]DD";
      n[18] = "0\u000b\u000b(|uE+\u0000'm:$%\u000b,i`P";
      n[19] = "++\u0015F\u0001\u0012^\u000b\u001eI\u0010]?\u0005\u0015B\u0014\u0007K";
      n[20] = "\t,\u0007b";
      n[21] = boolean.class;
      p[21] = "java/lang/Boolean";
      n[22] = "<ivCz5lsnJ\u0002e\f:oYbt5juAk";
      n[23] = "\u001dj4c\u0010!\u001d3#1b2we+n\u0012r\u001bk?<ZNMi/o\u00066\u00121+\"b";
      n[24] = "\u001e!#$\\:L7e@n\u0002\u00189k|\\m\u0018`|.";
      n[25] = "\u007f6@\u0012(y- \u0006v\u0004A\u007f K\u0006f-q4\u0019NZxq5\u001e\f5:+-\u0019v";
      n[26] = "\\\fZ~<T\u000e\u001a\u001c\u001a\rl\\\u001aQjr\u0000R\u000e\u0003\"NUR\u000f\u0004`!\u0017\b\u0017\u0003\u001a";
      n[27] = "\u0015g)h(WCq|kGS$0%|wU\\o}x:1\u0015wzhvT\u0014;+)G\u000e\\o*-<[\u001ftx\u0015";
      n[28] = "\u0007\u0019od\u0002PU\u000f)\u0000\u000bhQ\u0002<0\u0014\u0010\u000eZ8}";
      n[29] = "\"\u001e!-HSxB~{''\u0019\u0019m!K\u0013tBg}\u001fb";
      n[30] = "z\u0010OO^\b8QBLo\u0019D\u0011@Z\u0002\u0005=W^X\u0004czPEM\t\u001a<NGKo];URF\u0016\u001b%WT ";
      n[31] = "z\u0004y?\u007for\u000153\u001fJ\u0016\u00171>'dxIl\"m\u0003";
      n[32] = "X\u0015vxwN\b\u000fnq\u000f2hFobo\u000fQ\u0016uzf";
      n[33] = "F!\u0015 \u001d\u000b\u00147SD\u00063\u0016eD>_\n\u0012j^to\u000f\u00151UtV\u000b\u001a+\u001fD";
      n[34] = "tYD\u001f \u0001 PI\u0018M1K\nF\u0016}\u00173U\u001e\u00120stHC\u0010u\b!\u000bXBM";
      n[35] = "Mch\u0007bX\u001dyp\u000e\u001a\u0011}0q\u001dz\u0019D`k\u0005s";
      n[36] = "\u0004f\u001e\u0019\u000e-VpX}\u001b\u0015\u0004p\u0015\r@y\ndGE|*\u0010xKE\u0007\u007fSc\u0019}";
      n[37] = "&|\u0006i\u0000\n&%\u0011;r\u0000Ls\u0019d\u0002Y }\r6Je}bK(C\u0000|.\u001air";
      n[38] = "T\u0002K!koT[\\s\u0019f>\rT,i<R\u0003@~!\u0000\u0001\u0019\\r!{TZG \u0019";
      n[39] = "\u000fMk~.oU\u00114(A>4J'r-/Y\u0011-.y^\u000b\t0,y%^J+~A";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = n[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(p[var4], false, BP.class.getClassLoader());
            n[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field c(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field d(Class var0, String var1, Class var2) {
      Field var3 = c(var0, var1, var2);
      if (var3 != null) {
         return var3;
      }

      Class[] var4 = var0.getInterfaces();
      if (var4 != null) {
         for (int var5 = 0; var5 < var4.length; var5++) {
            var3 = d(var4[var5], var1, var2);
            if (var3 != null) {
               return var3;
            }
         }
      }

      return null;
   }

   private static Field g(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = n[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = p[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = c(var12, var10, var11);
         if (var13 != null) {
            n[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
               if (var13 != null) {
                  n[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = f(251881150470294L, 0L);
         }
      }
   }

   private static Method c(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method d(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = c(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      }

      Class[] var6 = var0.getInterfaces();
      if (var6 != null) {
         for (int var7 = 0; var7 < var6.length; var7++) {
            var5 = d(var6[var7], var1, var2, var3, var4);
            if (var5 != null) {
               return var5;
            }
         }
      }

      return null;
   }

   private static Method h(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = n[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = p[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
         var15 = f(Long.parseLong(var6.substring(var12, var17), 36), 0L);
         if (var16 < var13) {
            var14[var16] = var15;
         }

         var12 = var17 + 1;
      }

      Class var23 = var8;

      while (true) {
         Method var26 = c(var23, var10, var15, var13, var14);
         if (var26 != null) {
            n[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(251881150470294L, 0L);
            break;
         }
      }

      var23 = var8;

      while (true) {
         Class[] var27;
         if ((var27 = var23.getInterfaces()) != null) {
            for (int var18 = 0; var18 < var27.length; var18++) {
               Method var19 = d(var27[var18], var10, var15, var13, var14);
               if (var19 != null) {
                  n[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = f(251881150470294L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'A' && var8 != 246 && var8 != 216 && var8 != 'j') {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)n[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'F') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'y') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)n[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'A') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 246) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 216) {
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

   private static Object b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = b(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/BP" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
