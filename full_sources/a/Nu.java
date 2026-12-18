package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;
import native.Loader;

public class Nu<T extends K8> implements th<T> {
   public static mb g;
   public static mb K;
   public static mb D;
   protected final p_ i;
   protected final Function<String, T> Y;
   private final mb z;
   private static long a;
   private static Object[] f;
   private static String[] h;

   public Nu(p_ param1, mb param2, Supplier<T> param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Nu.a J
      // 03: ldc2_w 10443780529360
      // 06: lxor
      // 07: lstore 4
      // 09: aload 0
      // 0a: invokespecial java/lang/Object.<init> ()V
      // 0d: aload 0
      // 0e: aload 1
      // 0f: aconst_null
      // 10: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 13: checkcast a/p_
      // 16: putfield a/Nu.i La/p_;
      // 19: aload 0
      // 1a: aload 2
      // 1b: aconst_null
      // 1c: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 1f: checkcast a/mb
      // 22: putfield a/Nu.z La/mb;
      // 25: ldc2_w 8485723402561649283
      // 28: lload 4
      // 2a: invokedynamic v (JJ)[Ljava/lang/String; bsm=a/Nu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f: aload 3
      // 30: aconst_null
      // 31: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 34: pop
      // 35: astore 6
      // 37: aload 0
      // 38: aload 3
      // 39: invokedynamic apply (Ljava/util/function/Supplier;)Ljava/util/function/Function; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, a/Nu.lambda$new$0 (Ljava/util/function/Supplier;Ljava/lang/String;)La/K8;, (Ljava/lang/String;)La/K8; ]
      // 3e: putfield a/Nu.Y Ljava/util/function/Function;
      // 41: aload 6
      // 43: ifnull 7b
      // 46: ldc2_w 8485807333727626796
      // 49: lload 4
      // 4b: invokedynamic v (JJ)Z bsm=a/Nu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50: ifeq 70
      // 53: goto 61
      // 56: ldc2_w 8485656507832167879
      // 59: lload 4
      // 5b: invokedynamic v (Ljava/lang/Object;JJ)La/Pl; bsm=a/Nu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 60: athrow
      // 61: bipush 0
      // 62: goto 71
      // 65: ldc2_w 8485656507832167879
      // 68: lload 4
      // 6a: invokedynamic v (Ljava/lang/Object;JJ)La/Pl; bsm=a/Nu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6f: athrow
      // 70: bipush 1
      // 71: ldc2_w 8485499224692349698
      // 74: lload 4
      // 76: invokedynamic v (ZJJ)V bsm=a/Nu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7b: return
      // try (26 -> 36): 37 a/Pl
      // try (32 -> 43): 43 a/Pl
   }

   @Override
   public native CompletableFuture<Void> I();

   @Override
   public native CompletableFuture<L6<T>> p(C0E var1);

   @Override
   public native CompletableFuture<Boolean> t(int[] var1);

   @Override
   public native CompletableFuture<L6<T>> T(int[] var1);

   @Override
   public native CompletableFuture<Boolean> C(int[] var1);

   @Override
   public native void B(Consumer<Dy<T>> var1);

   protected native CompletableFuture<L6<T>> o(int var1, yH var2);

   static {
      Loader.initClass(Nu.class);
      _8713391ccc2860adaa5b59c92ab75686();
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

   private static native CallSite b(Lookup var0, String var1, MethodType var2);

   private static native void _8713391ccc2860adaa5b59c92ab75686();
}
