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
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentMap;
import lombok.Generated;
import native.Loader;

public class Du {
   private final mO d;
   private final mM r;
   private final DO v;
   private static String D;
   private static long a;
   private static String b;
   private static long[] c;
   private static ConcurrentMap e;
   private static Map f;
   private static Object[] g;
   private static String[] h;

   public Du(mM param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Du.a J
      // 03: ldc2_w 32825899285040
      // 06: lxor
      // 07: lstore 2
      // 08: lload 2
      // 09: dup2
      // 0a: ldc2_w 25235103191280
      // 0d: lxor
      // 0e: dup2
      // 0f: bipush 48
      // 11: lushr
      // 12: l2i
      // 13: istore 4
      // 15: dup2
      // 16: bipush 16
      // 18: lshl
      // 19: bipush 32
      // 1b: lushr
      // 1c: l2i
      // 1d: istore 5
      // 1f: dup2
      // 20: bipush 48
      // 22: lshl
      // 23: bipush 48
      // 25: lushr
      // 26: l2i
      // 27: istore 6
      // 29: pop2
      // 2a: pop2
      // 2b: aload 0
      // 2c: invokespecial java/lang/Object.<init> ()V
      // 2f: aload 0
      // 30: aload 1
      // 31: putfield a/Du.r La/mM;
      // 34: ldc2_w 2706366748728565794
      // 37: lload 2
      // 38: invokedynamic ø (JJ)Ljava/lang/String; bsm=a/Du.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d: aload 0
      // 3e: new a/mO
      // 41: dup
      // 42: invokespecial a/mO.<init> ()V
      // 45: putfield a/Du.d La/mO;
      // 48: aload 0
      // 49: new a/DO
      // 4c: dup
      // 4d: invokespecial a/DO.<init> ()V
      // 50: putfield a/Du.v La/DO;
      // 53: astore 7
      // 55: aload 1
      // 56: aload 0
      // 57: iload 4
      // 59: i2c
      // 5a: iload 5
      // 5c: iload 6
      // 5e: invokedynamic accept (La/Du;CII)Ljava/util/function/Consumer; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)V, a/Du.lambda$new$0 (CIILa/Dy;)V, (La/Dy;)V ]
      // 63: invokeinterface a/mM.B (Ljava/util/function/Consumer;)V 2
      // 68: aload 1
      // 69: aload 0
      // 6a: getfield a/Du.v La/DO;
      // 6d: dup
      // 6e: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 71: pop
      // 72: invokedynamic accept (La/DO;)Ljava/util/function/Consumer; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)V, a/DO.Q (La/dg;)V, (La/dg;)V ]
      // 77: invokeinterface a/mM.I (Ljava/util/function/Consumer;)V 2
      // 7c: aload 7
      // 7e: ifnull b2
      // 81: ldc2_w 2706497557211814842
      // 84: lload 2
      // 85: invokedynamic ø (JJ)Z bsm=a/Du.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8a: ifeq a8
      // 8d: goto 9a
      // 90: ldc2_w 2706138200298930889
      // 93: lload 2
      // 94: invokedynamic ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/Du.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 99: athrow
      // 9a: bipush 0
      // 9b: goto a9
      // 9e: ldc2_w 2706138200298930889
      // a1: lload 2
      // a2: invokedynamic ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/Du.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a7: athrow
      // a8: bipush 1
      // a9: ldc2_w 2706001922182264762
      // ac: lload 2
      // ad: invokedynamic ø (ZJJ)V bsm=a/Du.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b2: return
      // try (48 -> 70): 71 a/Pl
      // try (66 -> 77): 77 a/Pl
   }

   public native CompletableFuture<Void> r();

   private native CompletableFuture X(Object[] var1);

   private native CompletableFuture Y(Object[] var1);

   public native void K();

   private native void D(Object[] var1);

   public native CompletableFuture<DE> I(zH var1);

   public native CompletableFuture<Boolean> U(int[] var1);

   public native CompletableFuture<Boolean> t(String var1);

   public native CompletableFuture<Boolean> x(int[] var1);

   public native CompletableFuture<DE> A(int[] var1, zH var2);

   public native CompletableFuture<DE> F(DE var1, List<CF0> var2);

   public native CompletableFuture<DE> l(DE var1, List<CF0> var2);

   private static native zH O(Object[] var0);

   public native CompletableFuture<Boolean> M(DE var1);

   @Generated
   public native mO r();

   @Generated
   public native mM r();

   @Generated
   public native DO q();

   public static void J(String var0) {
      D = var0;
   }

   public static String j() {
      return D;
   }

   static {
      Loader.initClass(Du.class);
      _89904f2c1e372733ad50544a2e54973f();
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

   private static native void _89904f2c1e372733ad50544a2e54973f();
}
