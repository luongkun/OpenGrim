package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;
import native.Loader;

public class Oq {
   private static int s;
   private final long[] t;
   private final int D;
   private final long c;
   private static int P;
   private static long a;
   private static long[] b;
   private static ConcurrentMap d;
   private static Map e;
   private static long[] f;
   private static ConcurrentMap g;
   private static Map h;
   private static Object[] i;
   private static String[] j;

   public Oq(long[] param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Oq.a J
      // 03: ldc2_w 130020075605533
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w -841760163180500102
      // 0b: lload 3
      // 0c: invokedynamic á (JJ)I bsm=a/Oq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 0
      // 12: invokespecial java/lang/Object.<init> ()V
      // 15: istore 5
      // 17: iload 2
      // 18: iload 5
      // 1a: ifeq 3c
      // 1d: bipush 1
      // 1e: if_icmplt 4c
      // 21: goto 2e
      // 24: ldc2_w -842065675025292657
      // 27: lload 3
      // 28: invokedynamic á (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Oq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d: athrow
      // 2e: iload 2
      // 2f: goto 3c
      // 32: ldc2_w -842065675025292657
      // 35: lload 3
      // 36: invokedynamic á (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Oq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b: athrow
      // 3c: sipush 29016
      // 3f: ldc2_w 1845720963751581041
      // 42: lload 3
      // 43: lxor
      // 44: invokedynamic t (IJ)I bsm=a/Oq.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49: if_icmple 61
      // 4c: new java/lang/IllegalArgumentException
      // 4f: dup
      // 50: iload 2
      // 51: pop
      // 52: aconst_null
      // 53: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 56: athrow
      // 57: ldc2_w -842065675025292657
      // 5a: lload 3
      // 5b: invokedynamic á (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Oq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 60: athrow
      // 61: aload 0
      // 62: aload 1
      // 63: putfield a/Oq.t [J
      // 66: aload 0
      // 67: iload 2
      // 68: putfield a/Oq.D I
      // 6b: aload 0
      // 6c: lconst_1
      // 6d: iload 2
      // 6e: lshl
      // 6f: lconst_1
      // 70: lsub
      // 71: putfield a/Oq.c J
      // 74: ldc2_w -841710896411084426
      // 77: lload 3
      // 78: invokedynamic á (JJ)Z bsm=a/Oq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7d: ifeq 9b
      // 80: iinc 5 1
      // 83: iload 5
      // 85: ldc2_w -841655996398131772
      // 88: lload 3
      // 89: invokedynamic á (IJJ)V bsm=a/Oq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8e: goto 9b
      // 91: ldc2_w -842065675025292657
      // 94: lload 3
      // 95: invokedynamic á (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Oq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9a: athrow
      // 9b: return
      // try (10 -> 15): 16 java/lang/IllegalArgumentException
      // try (13 -> 21): 22 java/lang/IllegalArgumentException
      // try (26 -> 39): 39 java/lang/IllegalArgumentException
      // try (43 -> 65): 66 java/lang/IllegalArgumentException
   }

   public static native int e(int var0);

   public long P() {
      long var1 = a ^ 30813550603240L;
      return this.t.length * b<"k">(9835, 786054278838658495L ^ var1) / this.D;
   }

   public int P(long param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Oq.a J
      // 03: ldc2_w 50208256479607
      // 06: lxor
      // 07: lstore 3
      // 08: lload 1
      // 09: aload 0
      // 0a: getfield a/Oq.D I
      // 0d: i2l
      // 0e: lmul
      // 0f: lstore 6
      // 11: ldc2_w -6108183432401941399
      // 14: lload 3
      // 15: invokedynamic á (JJ)I bsm=a/Oq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a: lload 6
      // 1c: sipush 25680
      // 1f: ldc2_w 9006454583420313362
      // 22: lload 3
      // 23: lxor
      // 24: invokedynamic t (IJ)I bsm=a/Oq.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: lshr
      // 2a: l2i
      // 2b: istore 8
      // 2d: lload 6
      // 2f: aload 0
      // 30: getfield a/Oq.D I
      // 33: i2l
      // 34: ladd
      // 35: lconst_1
      // 36: lsub
      // 37: sipush 25680
      // 3a: ldc2_w 9006454583420313362
      // 3d: lload 3
      // 3e: lxor
      // 3f: invokedynamic t (IJ)I bsm=a/Oq.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44: lshr
      // 45: l2i
      // 46: istore 9
      // 48: lload 6
      // 4a: sipush 30321
      // 4d: ldc2_w 3145844561120415547
      // 50: lload 3
      // 51: lxor
      // 52: invokedynamic k (IJ)J bsm=a/Oq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57: land
      // 58: l2i
      // 59: istore 10
      // 5b: istore 5
      // 5d: iload 8
      // 5f: iload 5
      // 61: ifne ba
      // 64: iload 9
      // 66: if_icmpne 91
      // 69: goto 76
      // 6c: ldc2_w -6108505827965911579
      // 6f: lload 3
      // 70: invokedynamic á (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Oq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 75: athrow
      // 76: aload 0
      // 77: getfield a/Oq.t [J
      // 7a: iload 8
      // 7c: laload
      // 7d: iload 10
      // 7f: lushr
      // 80: aload 0
      // 81: getfield a/Oq.c J
      // 84: land
      // 85: l2i
      // 86: ireturn
      // 87: ldc2_w -6108505827965911579
      // 8a: lload 3
      // 8b: invokedynamic á (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Oq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 90: athrow
      // 91: aload 0
      // 92: getfield a/Oq.t [J
      // 95: iload 8
      // 97: laload
      // 98: iload 10
      // 9a: lushr
      // 9b: aload 0
      // 9c: getfield a/Oq.t [J
      // 9f: iload 9
      // a1: laload
      // a2: sipush 6340
      // a5: ldc2_w 3748643629990290308
      // a8: lload 3
      // a9: lxor
      // aa: invokedynamic t (IJ)I bsm=a/Oq.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // af: iload 10
      // b1: isub
      // b2: lshl
      // b3: lor
      // b4: aload 0
      // b5: getfield a/Oq.c J
      // b8: land
      // b9: l2i
      // ba: iload 5
      // bc: ifeq f0
      // bf: ldc2_w -6108007490237618660
      // c2: lload 3
      // c3: invokedynamic á (JJ)Z bsm=a/Oq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c8: ifeq e6
      // cb: goto d8
      // ce: ldc2_w -6108505827965911579
      // d1: lload 3
      // d2: invokedynamic á (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Oq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d7: athrow
      // d8: bipush 0
      // d9: goto e7
      // dc: ldc2_w -6108505827965911579
      // df: lload 3
      // e0: invokedynamic á (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Oq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e5: athrow
      // e6: bipush 1
      // e7: ldc2_w -6108903627891305637
      // ea: lload 3
      // eb: invokedynamic á (ZJJ)V bsm=a/Oq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // f0: ireturn
      // try (47 -> 52): 53 java/lang/IllegalArgumentException
      // try (50 -> 68): 68 java/lang/IllegalArgumentException
      // try (95 -> 101): 102 java/lang/IllegalArgumentException
      // try (97 -> 108): 108 java/lang/IllegalArgumentException
   }

   public static void v(int var0) {
      P = var0;
   }

   public static int H() {
      return P;
   }

   public static int m() {
      int var0 = H();
      return var0 == 0 ? 125 : 0;
   }

   static {
      Loader.initClass(Oq.class);
      _2180eebb1fb48264565ab3462591b1f6();
   }

   private static native IllegalArgumentException a(IllegalArgumentException var0);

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

   private static native Method d(long var0, long var2);

   private static native MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6);

   private static native Object a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4);

   private static native CallSite c(Lookup var0, String var1, MethodType var2);

   private static native void _2180eebb1fb48264565ab3462591b1f6();
}
