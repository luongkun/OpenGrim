package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayDeque;
import java.util.function.BooleanSupplier;
import lombok.Generated;
import native.Loader;
import org.jspecify.annotations.Nullable;

public class L1 {
   private final CEp o;
   private final Ga t;
   private final Wd B;
   private final ArrayDeque<Object> r;
   private final ArrayDeque<Object> g;
   private @Nullable Object J;
   private static int[] M;
   private static long a;
   private static long b;
   private static Object[] c;
   private static String[] d;

   public L1() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/L1.a J
      // 03: ldc2_w 46151636615977
      // 06: lxor
      // 07: lstore 1
      // 08: aload 0
      // 09: invokespecial java/lang/Object.<init> ()V
      // 0c: aload 0
      // 0d: new a/CEp
      // 10: dup
      // 11: invokespecial a/CEp.<init> ()V
      // 14: putfield a/L1.o La/CEp;
      // 17: aload 0
      // 18: new a/Ga
      // 1b: dup
      // 1c: invokespecial a/Ga.<init> ()V
      // 1f: putfield a/L1.t La/Ga;
      // 22: aload 0
      // 23: new a/Wd
      // 26: dup
      // 27: invokespecial a/Wd.<init> ()V
      // 2a: putfield a/L1.B La/Wd;
      // 2d: ldc2_w -2781536586821320845
      // 30: lload 1
      // 31: invokedynamic í (JJ)[I bsm=a/L1.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36: aload 0
      // 37: new java/util/ArrayDeque
      // 3a: dup
      // 3b: invokespecial java/util/ArrayDeque.<init> ()V
      // 3e: putfield a/L1.r Ljava/util/ArrayDeque;
      // 41: aload 0
      // 42: new java/util/ArrayDeque
      // 45: dup
      // 46: invokespecial java/util/ArrayDeque.<init> ()V
      // 49: putfield a/L1.g Ljava/util/ArrayDeque;
      // 4c: astore 3
      // 4d: aload 0
      // 4e: ldc2_w -2781216913757733449
      // 51: lload 1
      // 52: invokedynamic í (Ljava/lang/Object;JJ)V bsm=a/L1.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57: aload 3
      // 58: ifnonnull 8c
      // 5b: ldc2_w -2781613259616836584
      // 5e: lload 1
      // 5f: invokedynamic í (JJ)Z bsm=a/L1.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 64: ifeq 82
      // 67: goto 74
      // 6a: ldc2_w -2781169123305867024
      // 6d: lload 1
      // 6e: invokedynamic í (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/L1.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 73: athrow
      // 74: bipush 0
      // 75: goto 83
      // 78: ldc2_w -2781169123305867024
      // 7b: lload 1
      // 7c: invokedynamic í (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/L1.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 81: athrow
      // 82: bipush 1
      // 83: ldc2_w -2781693470790706053
      // 86: lload 1
      // 87: invokedynamic í (ZJJ)V bsm=a/L1.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8c: return
      // try (35 -> 45): 46 java/lang/IllegalArgumentException
      // try (41 -> 52): 52 java/lang/IllegalArgumentException
   }

   @EventHandler(priority = Priority.LOWEST)
   public native void h(YF var1);

   @EventHandler(priority = Priority.LOWEST)
   public native void k(Yy var1);

   @EventHandler
   public native void r(Yw var1);

   public native @Nullable Object b();

   public native boolean q(CJA var1);

   public native boolean P(SI var1, boolean var2);

   public native boolean U();

   public native boolean W(Lf var1);

   public native boolean j(eK var1);

   public native boolean e(Object var1, BooleanSupplier var2);

   public native boolean t(Object var1, CP var2);

   private native boolean A(Object[] var1);

   private native @Nullable zD D(Object[] var1);

   private native ArrayDeque r(Object[] var1);

   private native boolean g(Object[] var1);

   private static native @Nullable Object R(Object[] var0);

   @Generated
   public native CEp f();

   @Generated
   public native Ga T();

   @Generated
   public native Wd k();

   public static void u(int[] var0) {
      M = var0;
   }

   public static int[] s() {
      return M;
   }

   static {
      Loader.initClass(L1.class);
      _19fb54f0d92beee4e50ad1551d69f014();
   }

   private static native IllegalArgumentException a(IllegalArgumentException var0);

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

   private static native void _19fb54f0d92beee4e50ad1551d69f014();
}
