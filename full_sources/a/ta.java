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
import java.util.function.Supplier;
import native.Loader;
import org.jspecify.annotations.Nullable;

public class ta {
   static int a;
   public final Lu r;
   public final LA n;
   final L0 h;
   final L0 E;
   final L0 R;
   final Lu T;
   public final LM<Gs> W;
   public final LM<Ds> u;
   private final Map<v4, Gs> j;
   public final OP x;
   private @Nullable k7 G;
   private int y;
   private int q;
   private int p;
   private @Nullable Gs X;
   private static long b;
   private static String c;
   private static long[] d;
   private static ConcurrentMap e;
   private static Map f;
   private static long g;
   private static Object[] i;
   private static String[] k;

   public ta(Uj param1, Supplier<List<k7>> param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/ta.b J
      // 003: ldc2_w 126256075141163
      // 006: lxor
      // 007: lstore 3
      // 008: ldc2_w 3426709856877526778
      // 00b: lload 3
      // 00c: invokedynamic f (JJ)I bsm=a/ta.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: aload 0
      // 012: invokespecial java/lang/Object.<init> ()V
      // 015: istore 5
      // 017: aload 0
      // 018: new java/util/IdentityHashMap
      // 01b: dup
      // 01c: invokespecial java/util/IdentityHashMap.<init> ()V
      // 01f: putfield a/ta.j Ljava/util/Map;
      // 022: aload 0
      // 023: sipush 5660
      // 026: ldc2_w 7771287241665216942
      // 029: lload 3
      // 02a: lxor
      // 02b: invokedynamic y (IJ)I bsm=a/ta.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 030: putfield a/ta.y I
      // 033: aload 0
      // 034: aload 1
      // 035: bipush 0
      // 036: ldc2_w 3425050668164192737
      // 039: lload 3
      // 03a: invokedynamic Ó (Ljava/lang/Object;IJJ)La/Lu; bsm=a/ta.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03f: putfield a/ta.r La/Lu;
      // 042: aload 0
      // 043: aload 1
      // 044: sipush 19485
      // 047: ldc2_w 5809484637774732220
      // 04a: lload 3
      // 04b: lxor
      // 04c: invokedynamic y (IJ)I bsm=a/ta.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 051: ldc2_w 3425700440487520754
      // 054: lload 3
      // 055: invokedynamic Ó (Ljava/lang/Object;IJJ)La/LA; bsm=a/ta.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05a: putfield a/ta.n La/LA;
      // 05d: aload 0
      // 05e: aload 1
      // 05f: fconst_0
      // 060: ldc2_w 3425288552692856568
      // 063: lload 3
      // 064: invokedynamic Ó (Ljava/lang/Object;FJJ)La/L0; bsm=a/ta.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 069: putfield a/ta.h La/L0;
      // 06c: aload 0
      // 06d: aload 1
      // 06e: fconst_1
      // 06f: ldc2_w 3425288552692856568
      // 072: lload 3
      // 073: invokedynamic Ó (Ljava/lang/Object;FJJ)La/L0; bsm=a/ta.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 078: putfield a/ta.E La/L0;
      // 07b: aload 0
      // 07c: aload 1
      // 07d: fconst_0
      // 07e: ldc2_w 3425288552692856568
      // 081: lload 3
      // 082: invokedynamic Ó (Ljava/lang/Object;FJJ)La/L0; bsm=a/ta.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 087: putfield a/ta.R La/L0;
      // 08a: aload 0
      // 08b: aload 1
      // 08c: bipush 0
      // 08d: ldc2_w 3425050668164192737
      // 090: lload 3
      // 091: invokedynamic Ó (Ljava/lang/Object;IJJ)La/Lu; bsm=a/ta.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 096: putfield a/ta.T La/Lu;
      // 099: aload 0
      // 09a: aload 1
      // 09b: sipush 22195
      // 09e: ldc2_w 129003551658557721
      // 0a1: lload 3
      // 0a2: lxor
      // 0a3: invokedynamic y (IJ)I bsm=a/ta.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a8: ldc2_w 3425579904966862950
      // 0ab: lload 3
      // 0ac: invokedynamic Ó (Ljava/lang/Object;IJJ)La/LM; bsm=a/ta.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b1: putfield a/ta.W La/LM;
      // 0b4: aload 0
      // 0b5: aload 1
      // 0b6: sipush 22412
      // 0b9: ldc2_w 2034185627980873764
      // 0bc: lload 3
      // 0bd: lxor
      // 0be: invokedynamic y (IJ)I bsm=a/ta.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c3: ldc2_w 3425579904966862950
      // 0c6: lload 3
      // 0c7: invokedynamic Ó (Ljava/lang/Object;IJJ)La/LM; bsm=a/ta.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cc: putfield a/ta.u La/LM;
      // 0cf: aload 0
      // 0d0: new a/OP
      // 0d3: dup
      // 0d4: aload 1
      // 0d5: aload 0
      // 0d6: aload 2
      // 0d7: invokespecial a/OP.<init> (La/Uj;La/ta;Ljava/util/function/Supplier;)V
      // 0da: putfield a/ta.x La/OP;
      // 0dd: iload 5
      // 0df: ifeq 113
      // 0e2: ldc2_w 3425387945504950371
      // 0e5: lload 3
      // 0e6: invokedynamic f (JJ)Z bsm=a/ta.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0eb: ifeq 109
      // 0ee: goto 0fb
      // 0f1: ldc2_w 3424117548680782661
      // 0f4: lload 3
      // 0f5: invokedynamic f (Ljava/lang/Object;JJ)La/Pl; bsm=a/ta.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fa: athrow
      // 0fb: bipush 0
      // 0fc: goto 10a
      // 0ff: ldc2_w 3424117548680782661
      // 102: lload 3
      // 103: invokedynamic f (Ljava/lang/Object;JJ)La/Pl; bsm=a/ta.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 108: athrow
      // 109: bipush 1
      // 10a: ldc2_w 3425998718561324334
      // 10d: lload 3
      // 10e: invokedynamic f (ZJJ)V bsm=a/ta.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 113: return
      // try (10 -> 104): 105 a/Pl
      // try (100 -> 111): 111 a/Pl
   }

   public native void L(k7 var1, int var2, int var3);

   public native void W(k7 var1);

   public native void p();

   public native void u();

   public native void G();

   public native void h(int var1);

   public native void C(int var1, boolean var2);

   public native void Y(int var1);

   public native void j(int var1, int var2);

   native void G(Object[] var1);

   public native void K(int var1);

   native void f(Object[] var1);

   native void x(Object[] var1);

   native void R(Object[] var1);

   native void M(Object[] var1);

   public native void j(int var1);

   public native void H(int var1, float var2);

   public native void Q(int var1, float var2);

   public native void O(int var1, float var2);

   public native void n(int var1, int var2);

   public native void d();

   native void c(Object[] var1);

   native Gs o(Object[] var1);

   native void Q(Object[] var1);

   native void o(Object[] var1);

   native void T(Object[] var1);

   native void i(Object[] var1);

   private native void X(Object[] var1);

   private native void J(Object[] var1);

   private native @Nullable Gs D(Object[] var1);

   private native int s(Object[] var1);

   private static native cS o(Object @Nullable [] var0);

   static {
      Loader.initClass(ta.class);
      _60a15cca3cb96c44d42d66a72702bfb7();
   }

   private static native Pl a(Pl var0);

   private static native String a(byte[] var0);

   private static native int a(int var0, long var1);

   private static native int a(int var0, long var1, int var3, int var4, long var5);

   private static native int a(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite a(Lookup var0, String var1, MethodType var2);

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

   private static native CallSite b(Lookup var0, String var1, MethodType var2);

   private static native void _60a15cca3cb96c44d42d66a72702bfb7();
}
