package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentMap;
import lombok.Generated;
import native.Loader;

public class OM {
   private h u;
   private final Mf v;
   private final th<u> I;
   private final MO i;
   private final C0A Z;
   private static boolean Y;
   private static long a;
   private static String[] b;
   private static ConcurrentMap c;
   private static Map d;
   private static long[] e;
   private static ConcurrentMap f;
   private static Map g;
   private static Object[] h;
   private static String[] j;

   public OM(th<u> param1, MO param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/OM.a J
      // 03: ldc2_w 18606782103880
      // 06: lxor
      // 07: lstore 3
      // 08: lload 3
      // 09: dup2
      // 0a: ldc2_w 137697683357653
      // 0d: lxor
      // 0e: lstore 5
      // 10: dup2
      // 11: ldc2_w 47208880969394
      // 14: lxor
      // 15: lstore 7
      // 17: pop2
      // 18: aload 0
      // 19: invokespecial java/lang/Object.<init> ()V
      // 1c: ldc2_w 9168855091359188490
      // 1f: lload 3
      // 20: invokedynamic Ø (JJ)Z bsm=a/OM.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25: aload 0
      // 26: getstatic a/h.w La/h;
      // 29: putfield a/OM.u La/h;
      // 2c: aload 0
      // 2d: new a/C0A
      // 30: dup
      // 31: lload 7
      // 33: invokespecial a/C0A.<init> (J)V
      // 36: putfield a/OM.Z La/C0A;
      // 39: aload 0
      // 3a: aload 1
      // 3b: putfield a/OM.I La/th;
      // 3e: aload 0
      // 3f: aload 2
      // 40: putfield a/OM.i La/MO;
      // 43: aload 0
      // 44: new a/Mf
      // 47: dup
      // 48: invokespecial a/Mf.<init> ()V
      // 4b: putfield a/OM.v La/Mf;
      // 4e: aload 1
      // 4f: aload 0
      // 50: getfield a/OM.v La/Mf;
      // 53: dup
      // 54: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 57: pop
      // 58: invokedynamic accept (La/Mf;)Ljava/util/function/Consumer; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)V, a/Mf.S (La/Dy;)V, (La/Dy;)V ]
      // 5d: invokeinterface a/th.B (Ljava/util/function/Consumer;)V 2
      // 62: aload 2
      // 63: aload 0
      // 64: lload 5
      // 66: invokedynamic run (La/OM;J)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, a/OM.j (J)V, ()V ]
      // 6b: invokevirtual a/MO.B (Ljava/lang/Runnable;)V
      // 6e: istore 9
      // 70: ldc2_w 9169325194047285956
      // 73: lload 3
      // 74: invokedynamic Ø (JJ)Z bsm=a/OM.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 79: ifeq a6
      // 7c: iload 9
      // 7e: ifeq 9c
      // 81: goto 8e
      // 84: ldc2_w 9169243882334230952
      // 87: lload 3
      // 88: invokedynamic Ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/OM.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8d: athrow
      // 8e: bipush 0
      // 8f: goto 9d
      // 92: ldc2_w 9169243882334230952
      // 95: lload 3
      // 96: invokedynamic Ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/OM.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9b: athrow
      // 9c: bipush 1
      // 9d: ldc2_w 9168715787298758061
      // a0: lload 3
      // a1: invokedynamic Ø (ZJJ)V bsm=a/OM.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a6: return
      // try (53 -> 59): 60 a/Pl
      // try (57 -> 66): 66 a/Pl
   }

   public native CompletableFuture<Void> N();

   private native void j(long var1);

   public native void V(h var1);

   public native boolean z(h var1);

   public native h o(h var1);

   public native CompletableFuture<u> Q(int[] var1);

   public native CompletableFuture<Boolean> e(h var1);

   public native CompletableFuture<Boolean> X(String var1);

   public native CompletableFuture<Boolean> T(int[] var1);

   public native CompletableFuture<Boolean> E(h var1);

   public native tu b(float var1);

   private native String q(Object[] var1);

   private native boolean q(Object[] var1);

   private native h p(Object[] var1);

   private native tu M(Object[] var1);

   @Generated
   public native void k(h var1);

   @Generated
   public native Mf n();

   @Generated
   public native th<u> V();

   @Generated
   public native MO U();

   @Generated
   public native h X();

   public static void K(boolean var0) {
      Y = var0;
   }

   public static boolean t() {
      return Y;
   }

   public static boolean I() {
      boolean var0 = t();
      return !var0;
   }

   static {
      Loader.initClass(OM.class);
      _49151cec0236ac8972f63320d0b7ef77();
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

   private static native void _49151cec0236ac8972f63320d0b7ef77();
}
