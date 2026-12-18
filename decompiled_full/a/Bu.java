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
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicIntegerArray;
import java.util.function.Supplier;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public non-sealed class Bu<T> extends BF<T> {
   private static final int T;
   private static final long K;
   private static final int o;
   private static final int N;
   public static final int W;
   private static final int J;
   private static final int D;
   private final int L;
   private final Object[] f;
   private final long[] P;
   private final long[] V;
   private final AtomicIntegerArray M;
   private final AtomicInteger q;
   private final zI<T> R;
   private int y;
   private boolean g;
   private static final long a = odd.YS(MethodHandles.lookup().lookupClass());
   private static final long[] c;
   private static final ConcurrentMap d;
   private static final Map e = new HashMap(13);
   private static final long[] h;
   private static final ConcurrentMap i;
   private static final Map j;
   private static final Object[] n = new Object[29];
   private static final String[] p = new String[29];

   Bu(CJj var1, int var2, long var3, Supplier var5, zI var6) {
      var3 = a ^ var3;
      long var7 = var3 ^ 135967306384630L;
      String var10000 = d<"û">(-3768218518747953683L, var3);
      super(var1, var7);
      String var9 = var10000;
      this.q = new AtomicInteger(-1);
      this.y = a<"u">(25056, 5492869448189583860L ^ var3);
      this.L = var2 + 2;
      this.f = new Object[this.L];
      this.P = new long[this.L];
      this.V = new long[this.L];
      this.M = new AtomicIntegerArray(this.L);
      this.R = var6;
      int var10 = 0;

      label38:
      while (var10 < this.L) {
         this.f[var10] = d<"û">(new Object[]{var5.get()}, -3767591921748698369L, var3);

         while (true) {
            var10++;
            if (var9 != null) {
               continue label38;
            }

            try {
               if (var3 < 1L) {
                  continue;
               }

               var13 = d<"û">(-3768029079453034986L, var3);
               if (0L >= var3) {
                  break;
               }

               if (var13) {
                  var13 = false;
                  break;
               }
            } catch (IllegalArgumentException var11) {
               throw d<"û">(var11, -3767390978502294944L, var3);
            }

            var13 = true;
            break;
         }

         d<"û">(var13, -3767471996154495858L, var3);
         break;
      }
   }

   @Override
   public long u() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Bu.a J
      // 03: ldc2_w 73566576682258
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -7168120528476532004
      // 0b: lload 1
      // 0c: invokedynamic û (JJ)Ljava/lang/String; bsm=a/Bu.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 0
      // 12: ldc2_w -7167603947389676364
      // 15: lload 1
      // 16: invokedynamic µ (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=a/Bu.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: dup
      // 1c: astore 4
      // 1e: monitorenter
      // 1f: astore 3
      // 20: aload 0
      // 21: getfield a/Bu.g Z
      // 24: aload 3
      // 25: ifnull 4a
      // 28: ifeq 49
      // 2b: goto 38
      // 2e: ldc2_w -7167856219202366127
      // 31: lload 1
      // 32: invokedynamic û (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Bu.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: athrow
      // 38: sipush 28159
      // 3b: ldc2_w 1142577938450160588
      // 3e: lload 1
      // 3f: lxor
      // 40: invokedynamic s (IJ)J bsm=a/Bu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45: aload 4
      // 47: monitorexit
      // 48: lreturn
      // 49: bipush 0
      // 4a: istore 5
      // 4c: iload 5
      // 4e: aload 0
      // 4f: getfield a/Bu.L I
      // 52: if_icmpge b2
      // 55: aload 0
      // 56: getfield a/Bu.M Ljava/util/concurrent/atomic/AtomicIntegerArray;
      // 59: aload 3
      // 5a: ifnull 83
      // 5d: iload 5
      // 5f: invokevirtual java/util/concurrent/atomic/AtomicIntegerArray.get (I)I
      // 62: ifne ab
      // 65: goto 72
      // 68: ldc2_w -7167856219202366127
      // 6b: lload 1
      // 6c: invokedynamic û (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Bu.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 71: athrow
      // 72: aload 0
      // 73: getfield a/Bu.M Ljava/util/concurrent/atomic/AtomicIntegerArray;
      // 76: goto 83
      // 79: ldc2_w -7167856219202366127
      // 7c: lload 1
      // 7d: invokedynamic û (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Bu.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 82: athrow
      // 83: iload 5
      // 85: bipush 1
      // 86: invokevirtual java/util/concurrent/atomic/AtomicIntegerArray.set (II)V
      // 89: aload 0
      // 8a: getfield a/Bu.V [J
      // 8d: iload 5
      // 8f: dup2
      // 90: laload
      // 91: lconst_1
      // 92: ladd
      // 93: dup2_x2
      // 94: lastore
      // 95: sipush 6745
      // 98: ldc2_w 2390507438791396729
      // 9b: lload 1
      // 9c: lxor
      // 9d: invokedynamic u (IJ)I bsm=a/Bu.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a2: lshl
      // a3: iload 5
      // a5: i2l
      // a6: lor
      // a7: aload 4
      // a9: monitorexit
      // aa: lreturn
      // ab: iinc 5 1
      // ae: aload 3
      // af: ifnonnull 4c
      // b2: sipush 6638
      // b5: ldc2_w 3191275301834485726
      // b8: lload 1
      // b9: lxor
      // ba: invokedynamic s (IJ)J bsm=a/Bu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bf: aload 4
      // c1: monitorexit
      // c2: lreturn
      // c3: astore 6
      // c5: aload 4
      // c7: monitorexit
      // c8: aload 6
      // ca: athrow
      // try (15 -> 20): 21 java/lang/IllegalArgumentException
      // try (15 -> 32): 93 null
      // try (43 -> 53): 54 java/lang/IllegalArgumentException
      // try (39 -> 46): 47 java/lang/IllegalArgumentException
      // try (33 -> 81): 93 null
      // try (82 -> 92): 93 null
      // try (93 -> 96): 93 null
   }

   @Override
   public T n(long var1) {
      long var3 = a ^ 119482198034673L;
      long var5 = var3 ^ 409834036484L;
      Object[] var10000 = this.f;
      Object[] var10005 = new Object[]{null, var5};
      var10005[0] = var1;
      return (T)var10000[d<"b">(this, var10005, -5663902099437467051L, var3)];
   }

   @Override
   public boolean p(long param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/Bu.a J
      // 003: ldc2_w 35698400040550
      // 006: lxor
      // 007: lstore 3
      // 008: lload 3
      // 009: dup2
      // 00a: ldc2_w 78456866260692
      // 00d: lxor
      // 00e: lstore 5
      // 010: dup2
      // 011: ldc2_w 110422709724832
      // 014: lxor
      // 015: lstore 7
      // 017: dup2
      // 018: ldc2_w 84129275151251
      // 01b: lxor
      // 01c: lstore 9
      // 01e: pop2
      // 01f: ldc2_w 3454782927524012456
      // 022: lload 3
      // 023: invokedynamic û (JJ)Ljava/lang/String; bsm=a/Bu.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 028: aload 0
      // 029: ldc2_w 3455365581307979712
      // 02c: lload 3
      // 02d: invokedynamic µ (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=a/Bu.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 032: dup
      // 033: astore 12
      // 035: monitorenter
      // 036: astore 11
      // 038: aload 0
      // 039: lload 1
      // 03a: lload 9
      // 03c: bipush 2
      // 03d: anewarray 89
      // 040: dup_x2
      // 041: dup_x2
      // 042: pop
      // 043: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 046: bipush 1
      // 047: swap
      // 048: aastore
      // 049: dup_x2
      // 04a: dup_x2
      // 04b: pop
      // 04c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 04f: bipush 0
      // 050: swap
      // 051: aastore
      // 052: ldc2_w 3454977590354007234
      // 055: lload 3
      // 056: invokedynamic b (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/Bu.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05b: istore 13
      // 05d: aload 11
      // 05f: ifnull 0b8
      // 062: aload 0
      // 063: getfield a/Bu.g Z
      // 066: ifeq 085
      // 069: goto 076
      // 06c: ldc2_w 3455046111499249189
      // 06f: lload 3
      // 070: invokedynamic û (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Bu.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 075: athrow
      // 076: aload 0
      // 077: getfield a/Bu.M Ljava/util/concurrent/atomic/AtomicIntegerArray;
      // 07a: iload 13
      // 07c: bipush 0
      // 07d: invokevirtual java/util/concurrent/atomic/AtomicIntegerArray.set (II)V
      // 080: bipush 0
      // 081: aload 12
      // 083: monitorexit
      // 084: ireturn
      // 085: aload 0
      // 086: getfield a/Bu.P [J
      // 089: iload 13
      // 08b: aload 0
      // 08c: ldc2_w 3454728880135696249
      // 08f: lload 3
      // 090: invokedynamic µ (Ljava/lang/Object;JJ)La/CJj; bsm=a/Bu.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 095: lload 5
      // 097: bipush 1
      // 098: anewarray 89
      // 09b: dup_x2
      // 09c: dup_x2
      // 09d: pop
      // 09e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0a1: bipush 0
      // 0a2: swap
      // 0a3: aastore
      // 0a4: ldc2_w 3454542624396511972
      // 0a7: lload 3
      // 0a8: invokedynamic b (Ljava/lang/Object;Ljava/lang/Object;JJ)J bsm=a/Bu.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ad: lastore
      // 0ae: aload 0
      // 0af: getfield a/Bu.M Ljava/util/concurrent/atomic/AtomicIntegerArray;
      // 0b2: iload 13
      // 0b4: bipush 2
      // 0b5: invokevirtual java/util/concurrent/atomic/AtomicIntegerArray.set (II)V
      // 0b8: aload 0
      // 0b9: getfield a/Bu.q Ljava/util/concurrent/atomic/AtomicInteger;
      // 0bc: iload 13
      // 0be: invokevirtual java/util/concurrent/atomic/AtomicInteger.getAndSet (I)I
      // 0c1: istore 14
      // 0c3: aload 11
      // 0c5: ifnull 114
      // 0c8: iload 14
      // 0ca: bipush -1
      // 0cb: if_icmpeq 0f2
      // 0ce: goto 0db
      // 0d1: ldc2_w 3455046111499249189
      // 0d4: lload 3
      // 0d5: invokedynamic û (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Bu.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0da: athrow
      // 0db: aload 0
      // 0dc: getfield a/Bu.M Ljava/util/concurrent/atomic/AtomicIntegerArray;
      // 0df: iload 14
      // 0e1: bipush 0
      // 0e2: invokevirtual java/util/concurrent/atomic/AtomicIntegerArray.set (II)V
      // 0e5: goto 0f2
      // 0e8: ldc2_w 3455046111499249189
      // 0eb: lload 3
      // 0ec: invokedynamic û (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Bu.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f1: athrow
      // 0f2: aload 0
      // 0f3: ldc2_w 3454728880135696249
      // 0f6: lload 3
      // 0f7: invokedynamic µ (Ljava/lang/Object;JJ)La/CJj; bsm=a/Bu.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fc: lload 7
      // 0fe: bipush 1
      // 0ff: anewarray 89
      // 102: dup_x2
      // 103: dup_x2
      // 104: pop
      // 105: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 108: bipush 0
      // 109: swap
      // 10a: aastore
      // 10b: ldc2_w 3454625188070109927
      // 10e: lload 3
      // 10f: invokedynamic b (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/Bu.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 114: bipush 1
      // 115: aload 12
      // 117: monitorexit
      // 118: ireturn
      // 119: astore 15
      // 11b: aload 12
      // 11d: monitorexit
      // 11e: aload 15
      // 120: athrow
      // try (52 -> 57): 58 java/lang/IllegalArgumentException
      // try (29 -> 70): 143 null
      // try (104 -> 117): 118 java/lang/IllegalArgumentException
      // try (102 -> 107): 108 java/lang/IllegalArgumentException
      // try (71 -> 142): 143 null
      // try (143 -> 146): 143 null
   }

   @Override
   public void l(long var1) {
      long var3 = a ^ 136766652495593L;
      long var5 = var3 ^ 18240831398684L;
      synchronized (d<"µ">(this, 1115961028303128399L, var3)) {
         AtomicIntegerArray var10000 = this.M;
         Object[] var10005 = new Object[]{null, var5};
         var10005[0] = var1;
         var10000.set(d<"b">(this, var10005, 1116285523534902349L, var3), 0);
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
      // 0c: ldc2_w -1378439941820194169
      // 0f: lload 2
      // 10: invokedynamic û (JJ)Ljava/lang/String; bsm=a/Bu.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15: astore 4
      // 17: aload 0
      // 18: aload 4
      // 1a: ifnull 82
      // 1d: getfield a/Bu.y I
      // 20: bipush -1
      // 21: if_icmpne 81
      // 24: goto 31
      // 27: ldc2_w -1378703157907020534
      // 2a: lload 2
      // 2b: invokedynamic û (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Bu.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30: athrow
      // 31: aload 0
      // 32: getfield a/Bu.q Ljava/util/concurrent/atomic/AtomicInteger;
      // 35: bipush -1
      // 36: invokevirtual java/util/concurrent/atomic/AtomicInteger.getAndSet (I)I
      // 39: istore 5
      // 3b: lload 2
      // 3c: lconst_1
      // 3d: lcmp
      // 3e: iflt 46
      // 41: aload 4
      // 43: ifnull 7b
      // 46: iload 5
      // 48: bipush -1
      // 49: if_icmpne 71
      // 4c: goto 59
      // 4f: ldc2_w -1378703157907020534
      // 52: lload 2
      // 53: invokedynamic û (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Bu.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58: athrow
      // 59: sipush 20335
      // 5c: ldc2_w 1610386265762777346
      // 5f: lload 2
      // 60: lxor
      // 61: invokedynamic s (IJ)J bsm=a/Bu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 66: lreturn
      // 67: ldc2_w -1378703157907020534
      // 6a: lload 2
      // 6b: invokedynamic û (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Bu.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 70: athrow
      // 71: aload 0
      // 72: getfield a/Bu.M Ljava/util/concurrent/atomic/AtomicIntegerArray;
      // 75: iload 5
      // 77: bipush 3
      // 78: invokevirtual java/util/concurrent/atomic/AtomicIntegerArray.set (II)V
      // 7b: aload 0
      // 7c: iload 5
      // 7e: putfield a/Bu.y I
      // 81: aload 0
      // 82: getfield a/Bu.P [J
      // 85: aload 0
      // 86: getfield a/Bu.y I
      // 89: laload
      // 8a: lreturn
      // try (12 -> 18): 19 java/lang/IllegalArgumentException
      // try (32 -> 37): 38 java/lang/IllegalArgumentException
      // try (34 -> 48): 48 java/lang/IllegalArgumentException
   }

   @Override
   C0Z p(Object[] var1) {
      long var2 = (Long)var1[0];
      int var4 = this.y;
      this.y = a<"u">(25056, 5492892797560328304L ^ var2);

      try {
         d<"b">(this.R, this.f[var4], this.P[var4], -417982170036536526L, var2);
      } finally {
         this.M.set(var4, 0);
      }

      return d<"B">(-418232932569777381L, var2);
   }

   @Override
   void P(Object[] var1) {
      long var2 = (Long)var1[0];
      synchronized (d<"µ">(this, 5547833378385708238L, var2)) {
         this.g = (boolean)a<"u">(2631, 319864521166834975L ^ var2);
      }

      this.q.set(-1);
      this.y = a<"u">(25056, 5492955537294698175L ^ var2);
   }

   private int x(Object[] param1) {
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
      // 0b: dup
      // 0c: bipush 1
      // 0d: aaload
      // 0e: checkcast java/lang/Long
      // 11: invokevirtual java/lang/Long.longValue ()J
      // 14: lstore 4
      // 16: pop
      // 17: getstatic a/Bu.a J
      // 1a: lload 4
      // 1c: lxor
      // 1d: lstore 4
      // 1f: ldc2_w -7641604871713547350
      // 22: lload 4
      // 24: invokedynamic û (JJ)Ljava/lang/String; bsm=a/Bu.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: lload 2
      // 2a: sipush 32409
      // 2d: ldc2_w 589496757729821149
      // 30: lload 4
      // 32: lxor
      // 33: invokedynamic s (IJ)J bsm=a/Bu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38: land
      // 39: l2i
      // 3a: istore 7
      // 3c: astore 6
      // 3e: lload 2
      // 3f: lconst_0
      // 40: lcmp
      // 41: aload 6
      // 43: ifnull 59
      // 46: iflt d6
      // 49: goto 57
      // 4c: ldc2_w -7642467562156434393
      // 4f: lload 4
      // 51: invokedynamic û (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Bu.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 56: athrow
      // 57: iload 7
      // 59: aload 6
      // 5b: ifnull b3
      // 5e: aload 0
      // 5f: getfield a/Bu.L I
      // 62: if_icmpge d6
      // 65: goto 73
      // 68: ldc2_w -7642467562156434393
      // 6b: lload 4
      // 6d: invokedynamic û (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Bu.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 72: athrow
      // 73: aload 0
      // 74: lload 4
      // 76: lconst_0
      // 77: lcmp
      // 78: ifle b7
      // 7b: aload 6
      // 7d: ifnull b7
      // 80: goto 8e
      // 83: ldc2_w -7642467562156434393
      // 86: lload 4
      // 88: invokedynamic û (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Bu.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8d: athrow
      // 8e: getfield a/Bu.V [J
      // 91: iload 7
      // 93: laload
      // 94: lload 2
      // 95: sipush 6745
      // 98: ldc2_w 2390533275022066703
      // 9b: lload 4
      // 9d: lxor
      // 9e: invokedynamic u (IJ)I bsm=a/Bu.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a3: lushr
      // a4: lcmp
      // a5: goto b3
      // a8: ldc2_w -7642467562156434393
      // ab: lload 4
      // ad: invokedynamic û (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Bu.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b2: athrow
      // b3: ifne d6
      // b6: aload 0
      // b7: getfield a/Bu.M Ljava/util/concurrent/atomic/AtomicIntegerArray;
      // ba: iload 7
      // bc: invokevirtual java/util/concurrent/atomic/AtomicIntegerArray.get (I)I
      // bf: aload 6
      // c1: ifnull ee
      // c4: bipush 1
      // c5: if_icmpeq ec
      // c8: goto d6
      // cb: ldc2_w -7642467562156434393
      // ce: lload 4
      // d0: invokedynamic û (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Bu.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d5: athrow
      // d6: new java/lang/IllegalArgumentException
      // d9: dup
      // da: lload 2
      // db: pop2
      // dc: aconst_null
      // dd: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // e0: athrow
      // e1: ldc2_w -7642467562156434393
      // e4: lload 4
      // e6: invokedynamic û (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Bu.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // eb: athrow
      // ec: iload 7
      // ee: ireturn
      // try (31 -> 37): 38 java/lang/IllegalArgumentException
      // try (43 -> 48): 49 java/lang/IllegalArgumentException
      // try (45 -> 60): 61 java/lang/IllegalArgumentException
      // try (53 -> 76): 77 java/lang/IllegalArgumentException
      // try (83 -> 90): 91 java/lang/IllegalArgumentException
      // try (88 -> 102): 102 java/lang/IllegalArgumentException
   }

   static {
      b();
      long var11 = a ^ 21848096660465L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var19 = new long[9];
      int var16 = 0;
      String var17 = "^ \n®@v( j\u00965µ\"\u0093\u0091]º¹\u001a\u0003Ä\u0086[í1-íR±\u0019åÞ Q0·ða/\u0001%\u007f\u0015t¥\u0081~\u0012#\u001fì`HÏ\u008e+";
      int var18 = "^ \n®@v( j\u00965µ\"\u0093\u0091]º¹\u001a\u0003Ä\u0086[í1-íR±\u0019åÞ Q0·ða/\u0001%\u007f\u0015t¥\u0081~\u0012#\u001fì`HÏ\u008e+".length();
      byte var15 = 0;

      label50:
      while (true) {
         int var10001 = var15;
         var15 += 8;
         byte[] var20 = var17.substring(var10001, var15).getBytes("ISO-8859-1");
         long[] var26 = var19;
         var10001 = var16++;
         long var34 = (var20[0] & 255L) << 56
            | (var20[1] & 255L) << 48
            | (var20[2] & 255L) << 40
            | (var20[3] & 255L) << 32
            | (var20[4] & 255L) << 24
            | (var20[5] & 255L) << 16
            | (var20[6] & 255L) << 8
            | var20[7] & 255L;
         byte var39 = -1;

         while (true) {
            long var21 = var34;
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
            long var44 = (var23[0] & 255L) << 56
               | (var23[1] & 255L) << 48
               | (var23[2] & 255L) << 40
               | (var23[3] & 255L) << 32
               | (var23[4] & 255L) << 24
               | (var23[5] & 255L) << 16
               | (var23[6] & 255L) << 8
               | var23[7] & 255L;
            switch (var39) {
               case 0:
                  var26[var10001] = var44;
                  if (var15 >= var18) {
                     c = var19;
                     d = new ConcurrentHashMap();
                     o = a<"u">(29776, var11 ^ 1725720917053218197L);
                     W = a<"u">(18030, var11 ^ 304691509113008041L);
                     T = a<"u">(23007, var11 ^ 7539443991528517649L);
                     N = a<"u">(4595, var11 ^ 5875437173971548215L);
                     D = a<"u">(6368, var11 ^ 647670999829868832L);
                     J = a<"u">(3082, var11 ^ 8549682171177756104L);
                     j = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[5];
                     int var3 = 0;
                     String var4 = "Îniæ¥}z¤\u0088Ø\u008eÊ\u0016Ý\u008e¿[\u009aÃ\u0096tÆvb";
                     int var5 = "Îniæ¥}z¤\u0088Ø\u008eÊ\u0016Ý\u008e¿[\u009aÃ\u0096tÆvb".length();
                     byte var2 = 0;

                     label34:
                     while (true) {
                        int var31 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var31, var2).getBytes("ISO-8859-1");
                        long[] var28 = var6;
                        var31 = var3++;
                        long var37 = (var7[0] & 255L) << 56
                           | (var7[1] & 255L) << 48
                           | (var7[2] & 255L) << 40
                           | (var7[3] & 255L) << 32
                           | (var7[4] & 255L) << 24
                           | (var7[5] & 255L) << 16
                           | (var7[6] & 255L) << 8
                           | var7[7] & 255L;
                        byte var42 = -1;

                        while (true) {
                           long var8 = var37;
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
                           var44 = (var10[0] & 255L) << 56
                              | (var10[1] & 255L) << 48
                              | (var10[2] & 255L) << 40
                              | (var10[3] & 255L) << 32
                              | (var10[4] & 255L) << 24
                              | (var10[5] & 255L) << 16
                              | (var10[6] & 255L) << 8
                              | var10[7] & 255L;
                           switch (var42) {
                              case 0:
                                 var28[var31] = var44;
                                 if (var2 >= var5) {
                                    h = var6;
                                    i = new ConcurrentHashMap();
                                    K = b<"s">(18613, var11 ^ 6784561421848854631L);
                                    return;
                                 }
                                 break;
                              default:
                                 var28[var31] = var44;
                                 if (var2 < var5) {
                                    continue label34;
                                 }

                                 var4 = "\u0006ö\u000fDÂ}áÄÏ'0üà¹Uö";
                                 var5 = "\u0006ö\u000fDÂ}áÄÏ'0üà¹Uö".length();
                                 var2 = 0;
                           }

                           byte var33 = var2;
                           var2 += 8;
                           var7 = var4.substring(var33, var2).getBytes("ISO-8859-1");
                           var28 = var6;
                           var31 = var3++;
                           var37 = (var7[0] & 255L) << 56
                              | (var7[1] & 255L) << 48
                              | (var7[2] & 255L) << 40
                              | (var7[3] & 255L) << 32
                              | (var7[4] & 255L) << 24
                              | (var7[5] & 255L) << 16
                              | (var7[6] & 255L) << 8
                              | var7[7] & 255L;
                           var42 = 0;
                        }
                     }
                  }
                  break;
               default:
                  var26[var10001] = var44;
                  if (var15 < var18) {
                     continue label50;
                  }

                  var17 = "¨Ó\fþ&\u0006I\"±YO\u0099\\©Ó\u0019";
                  var18 = "¨Ó\fþ&\u0006I\"±YO\u0099\\©Ó\u0019".length();
                  var15 = 0;
            }

            byte var30 = var15;
            var15 += 8;
            var20 = var17.substring(var30, var15).getBytes("ISO-8859-1");
            var26 = var19;
            var10001 = var16++;
            var34 = (var20[0] & 255L) << 56
               | (var20[1] & 255L) << 48
               | (var20[2] & 255L) << 40
               | (var20[3] & 255L) << 32
               | (var20[4] & 255L) << 24
               | (var20[5] & 255L) << 16
               | (var20[6] & 255L) << 8
               | var20[7] & 255L;
            var39 = 0;
         }
      }
   }

   private static IllegalArgumentException a(IllegalArgumentException var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 2982;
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
         throw new RuntimeException("a/Bu", var15);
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
         throw new RuntimeException("a/Bu" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static long b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 27313;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = i.get(var14);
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
      long var5 = h[var3];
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
         throw new RuntimeException("a/Bu", var15);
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
      var10000 = i.putIfAbsent(var14, var17);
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
         throw new RuntimeException("a/Bu" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 9;
         case 1 -> 17;
         case 2 -> 6;
         case 3 -> 26;
         case 4 -> 59;
         case 5 -> 54;
         case 6 -> 44;
         case 7 -> 14;
         case 8 -> 47;
         case 9 -> 52;
         case 10 -> 19;
         case 11 -> 5;
         case 12 -> 37;
         case 13 -> 16;
         case 14 -> 43;
         case 15 -> 42;
         case 16 -> 24;
         case 17 -> 35;
         case 18 -> 2;
         case 19 -> 58;
         case 20 -> 39;
         case 21 -> 23;
         case 22 -> 15;
         case 23 -> 50;
         case 24 -> 33;
         case 25 -> 55;
         case 26 -> 13;
         case 27 -> 41;
         case 28 -> 30;
         case 29 -> 31;
         case 30 -> 22;
         case 31 -> 61;
         case 32 -> 60;
         case 33 -> 0;
         case 34 -> 7;
         case 35 -> 12;
         case 36 -> 11;
         case 37 -> 10;
         case 38 -> 21;
         case 39 -> 63;
         case 40 -> 57;
         case 41 -> 4;
         case 42 -> 46;
         case 43 -> 28;
         case 44 -> 45;
         case 45 -> 36;
         case 46 -> 20;
         case 47 -> 1;
         case 48 -> 34;
         case 49 -> 25;
         case 50 -> 8;
         case 51 -> 29;
         case 52 -> 18;
         case 53 -> 49;
         case 54 -> 62;
         case 55 -> 53;
         case 56 -> 38;
         case 57 -> 56;
         case 58 -> 27;
         case 59 -> 3;
         case 60 -> 48;
         case 61 -> 51;
         case 62 -> 40;
         default -> 32;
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
      n[0] = "gwq\u0015W";
      n[1] = "sz\u0004K\u0001G\u0006Z\u000fD\u0010\bgT\u0004O\u0014R\u0013";
      n[2] = "u\tU\u0005\u001dP~\u0006DJ|^u\r@\u0010";
      n[3] = "\u0014]^M";
      n[4] = boolean.class;
      p[4] = "java/lang/Boolean";
      n[5] = void.class;
      p[5] = "java/lang/Void";
      n[6] = "=H\u0012.";
      n[7] = "wG\u00110%\n|H\u0000\u007fB\nqC\u00000g'oA\u0012<n\bic\u001f2n\u0016iO\b?";
      n[8] = "pTaM";
      n[9] = "\r\u001c#ED@\u0006\u00132\n9X\u0015\u0014;C";
      n[10] = "TKg\u0007\u000e";
      n[11] = "\u0001\u001de\u0018";
      n[12] = long.class;
      p[12] = "java/lang/Long";
      n[13] = "my`}\u0011e\u0018Ykr\u0000*yW`y\u0004p\r";
      n[14] = int.class;
      p[14] = "java/lang/Integer";
      n[15] = "j\u0002kY(x\u001f\"`V97~,k]=m\n";
      n[16] = "Agqq\u0010i4Gz~\u0001&UIqu\u0005|!";
      n[17] = "U_KUwD\nS\u0013\u0005M\u0011k\u0013_]#BWLS\u0005s";
      n[18] = ",TgXGFnH~=\n!\u007fJa[\u001cPiLgAv\u0018vO4A\bZk\u0013j=";
      n[19] = "w\u000bv\n8\u0016pEy\u001e\u0000\\K\u0002~\n0[5@cVn";
      n[20] = "AQG\u0004\ny\u0011\u001cES2x{T[\u0003B0\u0010\u0014^\u000f@\u0000@\u000fH\u0018M0\u001f\u0016\u0018\u00052";
      n[21] = " 0B:\u001c\u0014~)\u0016z{\u001f\u001fv\u001a-K\u0001a4\u0007q\u0015}/!Iv\u0001\u001ett\u0007u{F~ \b4K\u0019gp\u0015K";
      n[22] = "?\u0018\u001a3j 8V\u0015'Ra\u0003B\u001204{rT\u00146.\u00112P\u0001i*neDH<R";
      n[23] = "\"&Xb v%hWv\u0018.\u001e*B:v+#-Xm&G\"g\rjtz%}Z:\u0018";
      n[24] = "\u0016kQW/0TwH2{WEuWTt&SsQN\u001egA&\u000fH}<\u0014h\f2";
      n[25] = ":Cbn(\bx_{\u000b\u007foi]dms\u001e\u007f[bw\u0019TbQpt)\u000b{\u0001m\u000b";
      n[26] = "V^K\u007fE;Q\u0010Dk}JjW]z\u0018;\r\u0015Ac";
      n[27] = "Sb]\u0018\u0005L\u00149K\rtrmcY\u0015E[S4I\u0018\u00127";
      n[28] = "Q=[\u0005<\u0004\u0001pYR\u0004\u001dk8G\u0002tM\u0000xB\u000ev}";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = n[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(p[var4], false, Bu.class.getClassLoader());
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
            var12 = f(159803751784263L, 0L);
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
            var23 = f(159803751784263L, 0L);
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
            var23 = f(159803751784263L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 181 && var8 != 162 && var8 != 'B' && var8 != 232) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)n[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'b') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 251) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)n[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 181) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 162) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'B') {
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
         throw new RuntimeException("a/Bu" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
