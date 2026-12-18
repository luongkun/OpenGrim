package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;
import java.util.function.BooleanSupplier;
import native.Loader;

public class CPV {
   private static Object D;
   private final Object U;
   private Object n;
   private final List<C_> V;
   private Priority g;
   private BooleanSupplier A;
   private Runnable W;
   private tY E;
   private static long a;
   private static Object[] b;
   private static String[] c;

   CPV(long param1, Object param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/CPV.a J
      // 03: lload 1
      // 04: lxor
      // 05: lstore 1
      // 06: ldc2_w 2721252855564113771
      // 09: lload 1
      // 0a: invokedynamic r (JJ)[I bsm=a/CPV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f: aload 0
      // 10: invokespecial java/lang/Object.<init> ()V
      // 13: astore 4
      // 15: aload 0
      // 16: getstatic a/CPV.D Ljava/lang/Object;
      // 19: putfield a/CPV.n Ljava/lang/Object;
      // 1c: aload 0
      // 1d: new java/util/ArrayList
      // 20: dup
      // 21: invokespecial java/util/ArrayList.<init> ()V
      // 24: putfield a/CPV.V Ljava/util/List;
      // 27: aload 0
      // 28: ldc2_w 2720201165370813575
      // 2b: lload 1
      // 2c: invokedynamic Å (JJ)La/Priority; bsm=a/CPV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31: aload 4
      // 33: ifnonnull 6a
      // 36: putfield a/CPV.g La/Priority;
      // 39: aload 0
      // 3a: invokedynamic run ()Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, a/CPV.lambda$new$0 ()V, ()V ]
      // 3f: putfield a/CPV.W Ljava/lang/Runnable;
      // 42: aload 0
      // 43: aload 3
      // 44: putfield a/CPV.U Ljava/lang/Object;
      // 47: aload 0
      // 48: aload 3
      // 49: instanceof a/xC
      // 4c: ifeq 7e
      // 4f: goto 5c
      // 52: ldc2_w 2721179605872132351
      // 55: lload 1
      // 56: invokedynamic r (Ljava/lang/Object;JJ)La/Pl; bsm=a/CPV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b: athrow
      // 5c: aload 3
      // 5d: goto 6a
      // 60: ldc2_w 2721179605872132351
      // 63: lload 1
      // 64: invokedynamic r (Ljava/lang/Object;JJ)La/Pl; bsm=a/CPV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 69: athrow
      // 6a: checkcast a/xC
      // 6d: astore 5
      // 6f: aload 5
      // 71: dup
      // 72: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 75: pop
      // 76: invokedynamic getAsBoolean (La/xC;)Ljava/util/function/BooleanSupplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Z, a/xC.L ()Z, ()Z ]
      // 7b: goto 83
      // 7e: invokedynamic getAsBoolean ()Ljava/util/function/BooleanSupplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Z, a/CPV.lambda$new$1 ()Z, ()Z ]
      // 83: putfield a/CPV.A Ljava/util/function/BooleanSupplier;
      // 86: return
      // try (10 -> 35): 36 a/Pl
      // try (24 -> 41): 42 a/Pl
   }

   public native CPV c(Priority var1);

   public native CPV q(Object var1);

   public native CPV V(BooleanSupplier var1);

   public native CPV f(C_ var1);

   public native CPV c(Runnable var1);

   public native CPV F(BooleanSupplier var1);

   public native CPV l(BooleanSupplier var1);

   public native CPV A(BooleanSupplier var1);

   public native CPV v(long var1);

   public native CPV Z(int var1);

   public native CPV W(BooleanSupplier var1, long var2);

   public native CPV o(BooleanSupplier var1, int var2, long var3, Runnable var5);

   public native CPV X(Runnable var1);

   public native CPV A(tY var1);

   public native Wc n();

   static {
      Loader.initClass(CPV.class);
      _d7995eec81c0e6cc2a841c5b276fd6b8();
   }

   private static native Pl a(Pl var0);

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

   private static native CallSite a(Lookup var0, String var1, MethodType var2);

   private static native void _d7995eec81c0e6cc2a841c5b276fd6b8();
}
