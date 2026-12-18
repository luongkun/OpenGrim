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
import org.jspecify.annotations.Nullable;

public class oA {
   private final cM z;
   private final tg P;
   private final T8 B;
   private final MO n;
   private static String[] w;
   private static long a;
   private static String[] b;
   private static ConcurrentMap c;
   private static Map d;
   private static long[] e;
   private static ConcurrentMap f;
   private static Map g;
   private static long h;
   private static Object[] i;
   private static String[] j;

   public oA(T8 param1, MO param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/oA.a J
      // 03: ldc2_w 110402433336867
      // 06: lxor
      // 07: lstore 3
      // 08: lload 3
      // 09: dup2
      // 0a: ldc2_w 64811166634647
      // 0d: lxor
      // 0e: lstore 5
      // 10: pop2
      // 11: ldc2_w 2241146465816486166
      // 14: lload 3
      // 15: invokedynamic Z (JJ)[Ljava/lang/String; bsm=a/oA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a: aload 0
      // 1b: invokespecial java/lang/Object.<init> ()V
      // 1e: aload 0
      // 1f: aload 1
      // 20: putfield a/oA.B La/T8;
      // 23: astore 7
      // 25: aload 0
      // 26: aload 2
      // 27: putfield a/oA.n La/MO;
      // 2a: aload 0
      // 2b: new a/tg
      // 2e: dup
      // 2f: invokespecial a/tg.<init> ()V
      // 32: putfield a/oA.P La/tg;
      // 35: aload 0
      // 36: new a/cM
      // 39: dup
      // 3a: invokestatic a/C0w.r ()Ljava/lang/String;
      // 3d: invokespecial a/cM.<init> (Ljava/lang/String;)V
      // 40: putfield a/oA.z La/cM;
      // 43: aload 1
      // 44: aload 0
      // 45: lload 5
      // 47: invokedynamic accept (La/oA;J)Ljava/util/function/Consumer; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)V, a/oA.lambda$new$0 (JLa/Dy;)V, (La/Dy;)V ]
      // 4c: invokeinterface a/T8.C (Ljava/util/function/Consumer;)V 2
      // 51: aload 7
      // 53: ifnonnull 87
      // 56: ldc2_w 2239831630055125175
      // 59: lload 3
      // 5a: invokedynamic Z (JJ)Z bsm=a/oA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f: ifeq 7d
      // 62: goto 6f
      // 65: ldc2_w 2240246169315055785
      // 68: lload 3
      // 69: invokedynamic Z (Ljava/lang/Object;JJ)La/Pl; bsm=a/oA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6e: athrow
      // 6f: bipush 0
      // 70: goto 7e
      // 73: ldc2_w 2240246169315055785
      // 76: lload 3
      // 77: invokedynamic Z (Ljava/lang/Object;JJ)La/Pl; bsm=a/oA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7c: athrow
      // 7d: bipush 1
      // 7e: ldc2_w 2241497940620144477
      // 81: lload 3
      // 82: invokedynamic Z (ZJJ)V bsm=a/oA.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 87: return
      // try (19 -> 44): 45 a/Pl
      // try (40 -> 51): 51 a/Pl
   }

   public native void Y();

   public native boolean j(AY var1);

   public native boolean l(xr var1, AY var2);

   public native CompletableFuture<Void> h();

   public native CompletableFuture<@Nullable bj> h(w3 var1);

   public native void I(int[] var1, int[] var2, gu var3);

   public native CompletableFuture<Boolean> N(int[] var1);

   public native CompletableFuture<HS> L(String var1);

   public native CompletableFuture<HS> w(int[] var1);

   public native CompletableFuture<HB> v(int[] var1, int[] var2, int[] var3, gu var4, boolean var5);

   public native CompletableFuture<HB> O(int[] var1);

   public native CompletableFuture<HB> b(int[] var1);

   public native CompletableFuture<HB> z(int[] var1);

   public native CompletableFuture<HB> e(int[] var1);

   public native CompletableFuture<Boolean> e(HB var1);

   public native CompletableFuture<Boolean> q();

   private native CompletableFuture U(Object[] var1);

   private static native void q(Object[] var0);

   private native void w(Object[] var1);

   public native void m();

   @Generated
   public native cM u();

   @Generated
   public native tg l();

   @Generated
   public native T8 u();

   @Generated
   public native MO z();

   public static void F(String[] var0) {
      w = var0;
   }

   public static String[] f() {
      return w;
   }

   static {
      Loader.initClass(oA.class);
      _e26a0d3661a772d5e45fa2c103b558e9();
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

   private static native void _e26a0d3661a772d5e45fa2c103b558e9();
}
