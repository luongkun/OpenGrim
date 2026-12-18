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
import java.util.Set;
import java.util.concurrent.ConcurrentMap;
import java.util.function.Predicate;
import native.Loader;
import org.jspecify.annotations.Nullable;

public class pH {
   static int C;
   private static double G;
   private static int w;
   private static int s;
   private final Rx Y;
   private final ST a;
   private final ov Z;
   private final NL K;
   private final S N;
   private final Tn y;
   private final a6 H;
   private final Da l;
   private final GO q;
   private final nv n;
   private final fO h;
   private final j2 f;
   private final iP S;
   private final Predicate<CNH> r;
   private final Predicate<CNH> E;
   private final List<wX> L;
   private int J;
   private final List<wX> M;
   private final Nr O;
   private final Set<wX> v;
   private Cm x;
   private final Set<wX> c;
   private @Nullable wX z;
   private boolean U;
   private static long b;
   private static long[] d;
   private static ConcurrentMap e;
   private static Map g;
   private static Object[] i;
   private static String[] j;

   public pH(Rx param1, ST param2, ov param3, NL param4, Cm param5) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/pH.b J
      // 003: ldc2_w 60432493701487
      // 006: lxor
      // 007: lstore 6
      // 009: lload 6
      // 00b: dup2
      // 00c: ldc2_w 14991916139737
      // 00f: lxor
      // 010: dup2
      // 011: bipush 32
      // 013: lushr
      // 014: l2i
      // 015: istore 8
      // 017: dup2
      // 018: bipush 32
      // 01a: lshl
      // 01b: bipush 48
      // 01d: lushr
      // 01e: l2i
      // 01f: istore 9
      // 021: dup2
      // 022: bipush 48
      // 024: lshl
      // 025: bipush 48
      // 027: lushr
      // 028: l2i
      // 029: istore 10
      // 02b: pop2
      // 02c: pop2
      // 02d: aload 0
      // 02e: invokespecial java/lang/Object.<init> ()V
      // 031: aload 0
      // 032: new a/Tn
      // 035: dup
      // 036: invokespecial a/Tn.<init> ()V
      // 039: putfield a/pH.y La/Tn;
      // 03c: aload 0
      // 03d: new a/a6
      // 040: dup
      // 041: invokespecial a/a6.<init> ()V
      // 044: putfield a/pH.H La/a6;
      // 047: aload 0
      // 048: new a/Da
      // 04b: dup
      // 04c: invokespecial a/Da.<init> ()V
      // 04f: putfield a/pH.l La/Da;
      // 052: aload 0
      // 053: new a/GO
      // 056: dup
      // 057: invokespecial a/GO.<init> ()V
      // 05a: putfield a/pH.q La/GO;
      // 05d: aload 0
      // 05e: new a/iP
      // 061: dup
      // 062: invokespecial a/iP.<init> ()V
      // 065: putfield a/pH.S La/iP;
      // 068: aload 0
      // 069: aload 0
      // 06a: iload 8
      // 06c: iload 9
      // 06e: i2s
      // 06f: iload 10
      // 071: i2c
      // 072: invokedynamic test (La/pH;ISC)Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, a/pH.x (ISCLa/CNH;)Z, (La/CNH;)Z ]
      // 077: putfield a/pH.r Ljava/util/function/Predicate;
      // 07a: aload 0
      // 07b: new java/util/ArrayList
      // 07e: dup
      // 07f: invokespecial java/util/ArrayList.<init> ()V
      // 082: putfield a/pH.L Ljava/util/List;
      // 085: aload 0
      // 086: new java/util/ArrayList
      // 089: dup
      // 08a: invokespecial java/util/ArrayList.<init> ()V
      // 08d: putfield a/pH.M Ljava/util/List;
      // 090: ldc2_w 6870364291839863582
      // 093: lload 6
      // 095: invokedynamic ü (JJ)[Ljava/lang/String; bsm=a/pH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09a: aload 0
      // 09b: new a/Nr
      // 09e: dup
      // 09f: invokespecial a/Nr.<init> ()V
      // 0a2: putfield a/pH.O La/Nr;
      // 0a5: aload 0
      // 0a6: new java/util/HashSet
      // 0a9: dup
      // 0aa: invokespecial java/util/HashSet.<init> ()V
      // 0ad: putfield a/pH.v Ljava/util/Set;
      // 0b0: aload 0
      // 0b1: new java/util/HashSet
      // 0b4: dup
      // 0b5: invokespecial java/util/HashSet.<init> ()V
      // 0b8: putfield a/pH.c Ljava/util/Set;
      // 0bb: aload 0
      // 0bc: aload 1
      // 0bd: aconst_null
      // 0be: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 0c1: checkcast a/Rx
      // 0c4: putfield a/pH.Y La/Rx;
      // 0c7: astore 11
      // 0c9: aload 0
      // 0ca: aload 2
      // 0cb: aconst_null
      // 0cc: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 0cf: checkcast a/ST
      // 0d2: putfield a/pH.a La/ST;
      // 0d5: aload 0
      // 0d6: aload 2
      // 0d7: dup
      // 0d8: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 0db: pop
      // 0dc: invokedynamic test (La/ST;)Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, a/ST.F (La/CNH;)Z, (La/CNH;)Z ]
      // 0e1: putfield a/pH.E Ljava/util/function/Predicate;
      // 0e4: aload 0
      // 0e5: aload 3
      // 0e6: aconst_null
      // 0e7: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 0ea: checkcast a/ov
      // 0ed: putfield a/pH.Z La/ov;
      // 0f0: aload 0
      // 0f1: aload 4
      // 0f3: aconst_null
      // 0f4: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 0f7: checkcast a/NL
      // 0fa: putfield a/pH.K La/NL;
      // 0fd: aload 0
      // 0fe: aload 5
      // 100: aconst_null
      // 101: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 104: checkcast a/Cm
      // 107: putfield a/pH.x La/Cm;
      // 10a: aload 0
      // 10b: new a/j2
      // 10e: dup
      // 10f: aload 4
      // 111: invokespecial a/j2.<init> (La/NL;)V
      // 114: putfield a/pH.f La/j2;
      // 117: aload 0
      // 118: new a/S
      // 11b: dup
      // 11c: aload 1
      // 11d: aload 2
      // 11e: aload 3
      // 11f: aload 4
      // 121: aload 0
      // 122: getfield a/pH.y La/Tn;
      // 125: aload 0
      // 126: getfield a/pH.l La/Da;
      // 129: aload 0
      // 12a: getfield a/pH.f La/j2;
      // 12d: invokespecial a/S.<init> (La/Rx;La/ST;La/ov;La/NL;La/Tn;La/Da;La/j2;)V
      // 130: putfield a/pH.N La/S;
      // 133: aload 0
      // 134: new a/nv
      // 137: dup
      // 138: aload 1
      // 139: aload 2
      // 13a: aload 4
      // 13c: aload 0
      // 13d: getfield a/pH.y La/Tn;
      // 140: aload 0
      // 141: getfield a/pH.l La/Da;
      // 144: aload 0
      // 145: getfield a/pH.f La/j2;
      // 148: invokespecial a/nv.<init> (La/Rx;La/ST;La/NL;La/Tn;La/Da;La/j2;)V
      // 14b: putfield a/pH.n La/nv;
      // 14e: aload 0
      // 14f: new a/fO
      // 152: dup
      // 153: aload 1
      // 154: aload 2
      // 155: aload 3
      // 156: aload 0
      // 157: getfield a/pH.y La/Tn;
      // 15a: invokespecial a/fO.<init> (La/Rx;La/ST;La/ov;La/Tn;)V
      // 15d: putfield a/pH.h La/fO;
      // 160: aload 11
      // 162: ifnull 19a
      // 165: ldc2_w 6868561686047030463
      // 168: lload 6
      // 16a: invokedynamic ü (JJ)Z bsm=a/pH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16f: ifeq 18f
      // 172: goto 180
      // 175: ldc2_w 6872048056267564203
      // 178: lload 6
      // 17a: invokedynamic ü (Ljava/lang/Object;JJ)La/Pl; bsm=a/pH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17f: athrow
      // 180: bipush 0
      // 181: goto 190
      // 184: ldc2_w 6872048056267564203
      // 187: lload 6
      // 189: invokedynamic ü (Ljava/lang/Object;JJ)La/Pl; bsm=a/pH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18e: athrow
      // 18f: bipush 1
      // 190: ldc2_w 6864919915472835928
      // 193: lload 6
      // 195: invokedynamic ü (ZJJ)V bsm=a/pH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19a: return
      // try (100 -> 182): 183 a/Pl
      // try (178 -> 189): 189 a/Pl
   }

   public native void u(Cm var1);

   public native tM V(tt var1, il var2, CEs var3, C0i var4);

   private native boolean T(Object[] var1);

   public native void y(wX var1, i9 var2, @Nullable i9 var3);

   public native void M();

   public native boolean J(bf var1);

   private native fU I(Object[] var1);

   private native boolean B(Object[] var1);

   private native boolean y(Object[] var1);

   private native boolean c(Object[] var1);

   private native boolean O(Object[] var1);

   private static native int k(Object[] var0);

   private native int i(Object[] var1);

   private native boolean x(int var1, short var2, char var3, CNH var4);

   private native void h(Object[] var1);

   private native void m(Object[] var1);

   private native tM i(Object[] var1);

   private native boolean a(Object[] var1);

   static {
      Loader.initClass(pH.class);
      _d821f5126db423494bc0be72b5da4ad9();
   }

   private static native Pl a(Pl var0);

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

   private static native void _d821f5126db423494bc0be72b5da4ad9();
}
