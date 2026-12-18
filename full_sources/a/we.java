package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import native.Loader;
import org.jspecify.annotations.Nullable;

public class we {
   private static int r;
   private static int l;
   final HO R;
   final LA M;
   final LA h;
   final LM<z2> Z;
   private final Lu n;
   final HO V;
   final HO H;
   final HO J;
   private final BiConsumer<xC, @Nullable AY> t;
   private final fx N;
   private final Consumer<HS> C;
   private final StringBuilder c;
   private final List<pA> k;
   private final List<z2> s;
   private final List<HS> b;
   private int P;
   private static String[] D;
   private static long a;
   private static String[] d;
   private static ConcurrentMap e;
   private static Map f;
   private static long[] g;
   private static ConcurrentMap i;
   private static Map j;
   private static Object[] m;
   private static String[] o;

   public we(Uj param1, BiConsumer<xC, @Nullable AY> param2, fx param3, Consumer<HS> param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/we.a J
      // 003: ldc2_w 50680569562899
      // 006: lxor
      // 007: lstore 5
      // 009: aload 0
      // 00a: invokespecial java/lang/Object.<init> ()V
      // 00d: aload 0
      // 00e: new java/lang/StringBuilder
      // 011: dup
      // 012: sipush 394
      // 015: ldc2_w 5973401413070076647
      // 018: lload 5
      // 01a: lxor
      // 01b: invokedynamic h (IJ)I bsm=a/we.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 020: invokespecial java/lang/StringBuilder.<init> (I)V
      // 023: putfield a/we.c Ljava/lang/StringBuilder;
      // 026: ldc2_w 1980353380448276635
      // 029: lload 5
      // 02b: invokedynamic Ð (JJ)[Ljava/lang/String; bsm=a/we.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 030: aload 0
      // 031: new java/util/ArrayList
      // 034: dup
      // 035: invokespecial java/util/ArrayList.<init> ()V
      // 038: putfield a/we.k Ljava/util/List;
      // 03b: astore 7
      // 03d: aload 0
      // 03e: new java/util/ArrayList
      // 041: dup
      // 042: invokespecial java/util/ArrayList.<init> ()V
      // 045: putfield a/we.s Ljava/util/List;
      // 048: aload 0
      // 049: new java/util/ArrayList
      // 04c: dup
      // 04d: invokespecial java/util/ArrayList.<init> ()V
      // 050: putfield a/we.b Ljava/util/List;
      // 053: aload 0
      // 054: aload 2
      // 055: putfield a/we.t Ljava/util/function/BiConsumer;
      // 058: aload 0
      // 059: aload 3
      // 05a: putfield a/we.N La/fx;
      // 05d: aload 0
      // 05e: aload 4
      // 060: putfield a/we.C Ljava/util/function/Consumer;
      // 063: aload 0
      // 064: aload 1
      // 065: bipush 0
      // 066: ldc2_w 1979662237271418748
      // 069: lload 5
      // 06b: invokedynamic S (Ljava/lang/Object;ZJJ)La/HO; bsm=a/we.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 070: putfield a/we.R La/HO;
      // 073: aload 0
      // 074: aload 1
      // 075: sipush 394
      // 078: ldc2_w 5973401413070076647
      // 07b: lload 5
      // 07d: lxor
      // 07e: invokedynamic h (IJ)I bsm=a/we.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 083: ldc2_w 1980554630004906713
      // 086: lload 5
      // 088: invokedynamic S (Ljava/lang/Object;IJJ)La/LA; bsm=a/we.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08d: putfield a/we.M La/LA;
      // 090: aload 0
      // 091: aload 1
      // 092: sipush 27436
      // 095: ldc2_w 7952610017597902919
      // 098: lload 5
      // 09a: lxor
      // 09b: invokedynamic h (IJ)I bsm=a/we.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a0: ldc2_w 1980554630004906713
      // 0a3: lload 5
      // 0a5: invokedynamic S (Ljava/lang/Object;IJJ)La/LA; bsm=a/we.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0aa: putfield a/we.h La/LA;
      // 0ad: aload 0
      // 0ae: aload 1
      // 0af: sipush 21173
      // 0b2: ldc2_w 1347821147446274522
      // 0b5: lload 5
      // 0b7: lxor
      // 0b8: invokedynamic h (IJ)I bsm=a/we.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bd: ldc2_w 1980837680571663068
      // 0c0: lload 5
      // 0c2: invokedynamic S (Ljava/lang/Object;IJJ)La/LM; bsm=a/we.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c7: putfield a/we.Z La/LM;
      // 0ca: aload 0
      // 0cb: aload 1
      // 0cc: bipush -1
      // 0cd: ldc2_w 1980283416171289365
      // 0d0: lload 5
      // 0d2: invokedynamic S (Ljava/lang/Object;IJJ)La/Lu; bsm=a/we.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d7: putfield a/we.n La/Lu;
      // 0da: aload 0
      // 0db: aload 1
      // 0dc: bipush 0
      // 0dd: ldc2_w 1979662237271418748
      // 0e0: lload 5
      // 0e2: invokedynamic S (Ljava/lang/Object;ZJJ)La/HO; bsm=a/we.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e7: putfield a/we.V La/HO;
      // 0ea: aload 0
      // 0eb: aload 1
      // 0ec: bipush 1
      // 0ed: ldc2_w 1979662237271418748
      // 0f0: lload 5
      // 0f2: invokedynamic S (Ljava/lang/Object;ZJJ)La/HO; bsm=a/we.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f7: putfield a/we.H La/HO;
      // 0fa: aload 0
      // 0fb: aload 1
      // 0fc: bipush 0
      // 0fd: ldc2_w 1979662237271418748
      // 100: lload 5
      // 102: invokedynamic S (Ljava/lang/Object;ZJJ)La/HO; bsm=a/we.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 107: putfield a/we.J La/HO;
      // 10a: aload 7
      // 10c: ifnull 144
      // 10f: ldc2_w 1980730563849862359
      // 112: lload 5
      // 114: invokedynamic Ð (JJ)Z bsm=a/we.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 119: ifeq 139
      // 11c: goto 12a
      // 11f: ldc2_w 1974605752221594409
      // 122: lload 5
      // 124: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/we.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 129: athrow
      // 12a: bipush 0
      // 12b: goto 13a
      // 12e: ldc2_w 1974605752221594409
      // 131: lload 5
      // 133: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/we.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 138: athrow
      // 139: bipush 1
      // 13a: ldc2_w 1981273374893985245
      // 13d: lload 5
      // 13f: invokedynamic Ð (ZJJ)V bsm=a/we.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 144: return
      // try (25 -> 118): 119 a/Pl
      // try (114 -> 125): 125 a/Pl
   }

   public native void y();

   public native void S();

   native void l(Object[] var1);

   private native void L(Object[] var1);

   private native void H(Object[] var1);

   private native void O(Object[] var1);

   void F(Object[] param1) {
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
      // 00a: lstore 2
      // 00b: dup
      // 00c: bipush 0
      // 00d: aaload
      // 00e: checkcast java/lang/Integer
      // 011: invokevirtual java/lang/Integer.intValue ()I
      // 014: istore 4
      // 016: pop
      // 017: getstatic a/we.a J
      // 01a: lload 2
      // 01b: lxor
      // 01c: lstore 2
      // 01d: lload 2
      // 01e: dup2
      // 01f: ldc2_w 94094610486798
      // 022: lxor
      // 023: lstore 5
      // 025: pop2
      // 026: ldc2_w -4019292595347864616
      // 029: lload 2
      // 02a: invokedynamic Ð (JJ)[Ljava/lang/String; bsm=a/we.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02f: aload 0
      // 030: getfield a/we.k Ljava/util/List;
      // 033: invokeinterface java/util/List.size ()I 1
      // 038: istore 8
      // 03a: astore 7
      // 03c: iload 8
      // 03e: aload 7
      // 040: ifnonnull 061
      // 043: ifne 054
      // 046: goto 053
      // 049: ldc2_w -4025075410043690902
      // 04c: lload 2
      // 04d: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/we.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 052: athrow
      // 053: return
      // 054: aload 0
      // 055: getfield a/we.n La/Lu;
      // 058: ldc2_w -4017890873489358404
      // 05b: lload 2
      // 05c: invokedynamic S (Ljava/lang/Object;JJ)I bsm=a/we.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 061: istore 9
      // 063: iload 4
      // 065: lconst_1
      // 066: lload 2
      // 067: lcmp
      // 068: ifgt 0c2
      // 06b: aload 7
      // 06d: ifnonnull 0c2
      // 070: ifle 0c0
      // 073: goto 080
      // 076: ldc2_w -4025075410043690902
      // 079: lload 2
      // 07a: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/we.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07f: athrow
      // 080: iload 9
      // 082: aload 7
      // 084: ifnonnull 0bd
      // 087: goto 094
      // 08a: ldc2_w -4025075410043690902
      // 08d: lload 2
      // 08e: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/we.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 093: athrow
      // 094: ifge 0b2
      // 097: goto 0a4
      // 09a: ldc2_w -4025075410043690902
      // 09d: lload 2
      // 09e: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/we.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a3: athrow
      // 0a4: bipush 0
      // 0a5: goto 0f0
      // 0a8: ldc2_w -4025075410043690902
      // 0ab: lload 2
      // 0ac: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/we.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b1: athrow
      // 0b2: iload 8
      // 0b4: bipush 1
      // 0b5: isub
      // 0b6: iload 9
      // 0b8: bipush 1
      // 0b9: iadd
      // 0ba: invokestatic java/lang/Math.min (II)I
      // 0bd: goto 0f0
      // 0c0: iload 9
      // 0c2: aload 7
      // 0c4: ifnonnull 0e9
      // 0c7: ifge 0e8
      // 0ca: goto 0d7
      // 0cd: ldc2_w -4025075410043690902
      // 0d0: lload 2
      // 0d1: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/we.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d6: athrow
      // 0d7: iload 8
      // 0d9: bipush 1
      // 0da: isub
      // 0db: goto 0f0
      // 0de: ldc2_w -4025075410043690902
      // 0e1: lload 2
      // 0e2: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/we.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e7: athrow
      // 0e8: bipush 0
      // 0e9: iload 9
      // 0eb: bipush 1
      // 0ec: isub
      // 0ed: invokestatic java/lang/Math.max (II)I
      // 0f0: istore 10
      // 0f2: aload 0
      // 0f3: lload 5
      // 0f5: iload 10
      // 0f7: bipush 2
      // 0f8: anewarray 4
      // 0fb: dup_x1
      // 0fc: swap
      // 0fd: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 100: bipush 1
      // 101: swap
      // 102: aastore
      // 103: dup_x2
      // 104: dup_x2
      // 105: pop
      // 106: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 109: bipush 0
      // 10a: swap
      // 10b: aastore
      // 10c: invokevirtual a/we.V ([Ljava/lang/Object;)V
      // 10f: return
      // try (32 -> 36): 37 a/Pl
      // try (48 -> 56): 57 a/Pl
      // try (55 -> 64): 65 a/Pl
      // try (61 -> 70): 71 a/Pl
      // try (69 -> 77): 77 a/Pl
      // try (90 -> 93): 94 a/Pl
      // try (92 -> 102): 102 a/Pl
   }

   native void q(Object[] var1);

   native void A(Object[] var1);

   private native void V(Object[] var1);

   private static native void g(Object[] var0);

   private static native CharSequence s(Object[] var0);

   public static void w(String[] var0) {
      D = var0;
   }

   public static String[] h() {
      return D;
   }

   static {
      Loader.initClass(we.class);
      _90683d9f4f875fc2233712cb151f825e();
   }

   private static native Pl a(Pl var0);

   private static native String a(byte[] var0);

   private static native String a(int var0, long var1);

   private static native String a(int var0, long var1, String var3, int var4, long var5);

   private static native Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite a(Lookup var0, String var1, MethodType var2);

   private static native int b(int var0, long var1);

   private static native int a(int var0, long var1, int var3, int var4, long var5);

   private static native int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite b(Lookup var0, String var1, MethodType var2);

   private static native int a(long var0, long var2);

   private static native void a();

   private static native Class b(long var0, long var2);

   private static native Field a(Class var0, String var1, Class var2);

   private static native Field b(Class var0, String var1, Class var2);

   private static native Field c(long var0, long var2);

   private static native Method a(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method b(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method d(long var0, long var2);

   private static native MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6);

   private static native Object a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4);

   private static native CallSite c(Lookup var0, String var1, MethodType var2);

   private static native void _90683d9f4f875fc2233712cb151f825e();
}
