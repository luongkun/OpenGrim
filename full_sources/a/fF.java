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
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.function.Supplier;
import native.Loader;

public class fF {
   private final Object s;
   private Priority K;
   private lo C;
   private int S;
   private int F;
   private mh U;
   private CJZ H;
   private long O;
   private long Z;
   private long N;
   private boolean V;
   private boolean q;
   private BooleanSupplier t;
   private BooleanSupplier e;
   private Supplier<o9> c;
   private Predicate<CP3> G;
   private Consumer<IR> D;
   private static long a;
   private static long[] b;
   private static ConcurrentMap d;
   private static Map f;
   private static Object[] g;
   private static String[] h;

   fF(long param1, Object param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/fF.a J
      // 03: lload 1
      // 04: lxor
      // 05: lstore 1
      // 06: aload 0
      // 07: invokespecial java/lang/Object.<init> ()V
      // 0a: aload 0
      // 0b: ldc2_w -5757593251907997756
      // 0e: lload 1
      // 0f: invokedynamic Ï (JJ)La/Priority; bsm=a/fF.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14: putfield a/fF.K La/Priority;
      // 17: ldc2_w -5757774611161397266
      // 1a: lload 1
      // 1b: invokedynamic o (JJ)[I bsm=a/fF.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20: aload 0
      // 21: sipush 30037
      // 24: ldc2_w 4387078585238978276
      // 27: lload 1
      // 28: lxor
      // 29: invokedynamic k (IJ)I bsm=a/fF.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e: putfield a/fF.S I
      // 31: aload 0
      // 32: sipush 2534
      // 35: ldc2_w 2487906525306913366
      // 38: lload 1
      // 39: lxor
      // 3a: invokedynamic k (IJ)I bsm=a/fF.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f: putfield a/fF.F I
      // 42: astore 4
      // 44: aload 0
      // 45: getstatic a/mh.s La/mh;
      // 48: putfield a/fF.U La/mh;
      // 4b: aload 0
      // 4c: getstatic a/CJZ.w La/CJZ;
      // 4f: putfield a/fF.H La/CJZ;
      // 52: aload 0
      // 53: invokedynamic getAsBoolean ()Ljava/util/function/BooleanSupplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Z, a/fF.lambda$new$0 ()Z, ()Z ]
      // 58: putfield a/fF.e Ljava/util/function/BooleanSupplier;
      // 5b: aload 0
      // 5c: invokedynamic get ()Ljava/util/function/Supplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, a/o9.S ()La/o9;, ()La/o9; ]
      // 61: putfield a/fF.c Ljava/util/function/Supplier;
      // 64: aload 0
      // 65: invokedynamic test ()Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, a/fF.lambda$new$1 (La/CP3;)Z, (La/CP3;)Z ]
      // 6a: aload 4
      // 6c: ifnonnull a3
      // 6f: putfield a/fF.G Ljava/util/function/Predicate;
      // 72: aload 0
      // 73: invokedynamic accept ()Ljava/util/function/Consumer; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)V, a/fF.lambda$new$2 (La/IR;)V, (La/IR;)V ]
      // 78: putfield a/fF.D Ljava/util/function/Consumer;
      // 7b: aload 0
      // 7c: aload 3
      // 7d: putfield a/fF.s Ljava/lang/Object;
      // 80: aload 0
      // 81: aload 3
      // 82: instanceof a/xC
      // 85: ifeq b7
      // 88: goto 95
      // 8b: ldc2_w -5757524537940763054
      // 8e: lload 1
      // 8f: invokedynamic o (Ljava/lang/Object;JJ)La/Pl; bsm=a/fF.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 94: athrow
      // 95: aload 3
      // 96: goto a3
      // 99: ldc2_w -5757524537940763054
      // 9c: lload 1
      // 9d: invokedynamic o (Ljava/lang/Object;JJ)La/Pl; bsm=a/fF.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a2: athrow
      // a3: checkcast a/xC
      // a6: astore 5
      // a8: aload 5
      // aa: dup
      // ab: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // ae: pop
      // af: invokedynamic getAsBoolean (La/xC;)Ljava/util/function/BooleanSupplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Z, a/xC.L ()Z, ()Z ]
      // b4: goto bc
      // b7: invokedynamic getAsBoolean ()Ljava/util/function/BooleanSupplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Z, a/fF.lambda$new$3 ()Z, ()Z ]
      // bc: putfield a/fF.t Ljava/util/function/BooleanSupplier;
      // bf: aload 4
      // c1: ifnull f5
      // c4: ldc2_w -5757446557926707065
      // c7: lload 1
      // c8: invokedynamic o (JJ)Z bsm=a/fF.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cd: ifeq eb
      // d0: goto dd
      // d3: ldc2_w -5757524537940763054
      // d6: lload 1
      // d7: invokedynamic o (Ljava/lang/Object;JJ)La/Pl; bsm=a/fF.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // dc: athrow
      // dd: bipush 0
      // de: goto ec
      // e1: ldc2_w -5757524537940763054
      // e4: lload 1
      // e5: invokedynamic o (Ljava/lang/Object;JJ)La/Pl; bsm=a/fF.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ea: athrow
      // eb: bipush 1
      // ec: ldc2_w -5757660594438250444
      // ef: lload 1
      // f0: invokedynamic o (ZJJ)V bsm=a/fF.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // f5: return
      // try (29 -> 56): 57 a/Pl
      // try (45 -> 62): 63 a/Pl
      // try (76 -> 83): 84 a/Pl
      // try (79 -> 90): 90 a/Pl
   }

   public native fF I(Priority var1);

   public native fF X(lo var1);

   public native fF y(int var1);

   public native fF C(int var1);

   public native fF S(mh var1);

   public native fF L(CJZ var1, long var2);

   public native fF u(long var1);

   public native fF w(long var1);

   public native fF f(boolean var1);

   public native fF l(boolean var1);

   public native fF n(BooleanSupplier var1);

   public native fF b(BooleanSupplier var1);

   public native fF M(CPu var1);

   public native fF e(Supplier<CPu> var1);

   public native fF u(o9 var1);

   public native fF P(Supplier<o9> var1);

   public native fF l(Predicate<CP3> var1);

   public native fF H(Consumer<IR> var1);

   public native CP0 A();

   static {
      Loader.initClass(fF.class);
      _165533ec1d4fb366a0fbabbc12a3be9a();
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

   private static native void _165533ec1d4fb366a0fbabbc12a3be9a();
}
