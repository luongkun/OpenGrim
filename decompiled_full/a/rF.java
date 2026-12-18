package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayDeque;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ExecutorService;
import java.util.function.LongConsumer;
import native.Loader;

public class rF {
   private static int S;
   private static long v;
   private static int F;
   private final ExecutorService r;
   private final List<IU<?>> e;
   private final Queue<Runnable> X;
   private final ArrayDeque<IV> B;
   private final PN E;
   private final LongConsumer s;
   private static boolean O;
   private static long a;
   private static long[] b;
   private static ConcurrentMap c;
   private static Map d;
   private static long[] f;
   private static ConcurrentMap g;
   private static Map h;
   private static Object[] i;
   private static String[] j;

   public rF() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/rF.a J
      // 03: ldc2_w 109850961602218
      // 06: lxor
      // 07: lstore 1
      // 08: aload 0
      // 09: invokespecial java/lang/Object.<init> ()V
      // 0c: aload 0
      // 0d: invokedynamic newThread ()Ljava/util/concurrent/ThreadFactory; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Runnable;)Ljava/lang/Thread;, a/rF.lambda$new$0 (Ljava/lang/Runnable;)Ljava/lang/Thread;, (Ljava/lang/Runnable;)Ljava/lang/Thread; ]
      // 12: invokestatic java/util/concurrent/Executors.newSingleThreadExecutor (Ljava/util/concurrent/ThreadFactory;)Ljava/util/concurrent/ExecutorService;
      // 15: putfield a/rF.r Ljava/util/concurrent/ExecutorService;
      // 18: aload 0
      // 19: new java/util/concurrent/CopyOnWriteArrayList
      // 1c: dup
      // 1d: invokespecial java/util/concurrent/CopyOnWriteArrayList.<init> ()V
      // 20: putfield a/rF.e Ljava/util/List;
      // 23: aload 0
      // 24: new java/util/concurrent/ConcurrentLinkedQueue
      // 27: dup
      // 28: invokespecial java/util/concurrent/ConcurrentLinkedQueue.<init> ()V
      // 2b: putfield a/rF.X Ljava/util/Queue;
      // 2e: ldc2_w -3527701941774455971
      // 31: lload 1
      // 32: invokedynamic Ó (JJ)Z bsm=a/rF.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: aload 0
      // 38: new java/util/ArrayDeque
      // 3b: dup
      // 3c: invokespecial java/util/ArrayDeque.<init> ()V
      // 3f: putfield a/rF.B Ljava/util/ArrayDeque;
      // 42: aload 0
      // 43: new a/PN
      // 46: dup
      // 47: sipush 16852
      // 4a: ldc2_w 8502813640962726345
      // 4d: lload 1
      // 4e: lxor
      // 4f: invokedynamic v (IJ)J bsm=a/rF.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54: invokespecial a/PN.<init> (J)V
      // 57: putfield a/rF.E La/PN;
      // 5a: istore 3
      // 5b: aload 0
      // 5c: aload 0
      // 5d: invokedynamic accept (La/rF;)Ljava/util/function/LongConsumer; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (J)V, a/rF.p (J)V, (J)V ]
      // 62: putfield a/rF.s Ljava/util/function/LongConsumer;
      // 65: aload 0
      // 66: ldc2_w -3527457698771987763
      // 69: lload 1
      // 6a: invokedynamic Ó (Ljava/lang/Object;JJ)V bsm=a/rF.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6f: iload 3
      // 70: ifeq a4
      // 73: ldc2_w -3526418754582665579
      // 76: lload 1
      // 77: invokedynamic Ó (JJ)Z bsm=a/rF.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7c: ifeq 9a
      // 7f: goto 8c
      // 82: ldc2_w -3527194987276241385
      // 85: lload 1
      // 86: invokedynamic Ó (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/rF.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8b: athrow
      // 8c: bipush 0
      // 8d: goto 9b
      // 90: ldc2_w -3527194987276241385
      // 93: lload 1
      // 94: invokedynamic Ó (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/rF.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 99: athrow
      // 9a: bipush 1
      // 9b: ldc2_w -3527108539532289758
      // 9e: lload 1
      // 9f: invokedynamic Ó (ZJJ)V bsm=a/rF.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a4: return
      // try (39 -> 53): 54 java/lang/RuntimeException
      // try (49 -> 60): 60 java/lang/RuntimeException
   }

   public native void S(tb<?> var1);

   public native void t(tb<?> var1);

   @EventHandler
   public native void Z(YD var1);

   @EventHandler
   public native void Y(Yt var1);

   @EventHandler(priority = Priority.HIGH)
   public native void t(Y5 var1);

   @EventHandler
   public native void a(Yr var1);

   @EventHandler
   public native void G(Ya var1);

   private native void E();

   private native void p(long var1);

   private native boolean x();

   private native void J(y8 var1, List<IU<?>> var2);

   private native void d(IU<?> var1, y8 var2);

   private native void k();

   public static void r(boolean var0) {
      O = var0;
   }

   public static boolean O() {
      return O;
   }

   public static boolean P() {
      boolean var0 = O();
      return !var0;
   }

   static {
      Loader.initClass(rF.class);
      _da83495a7dbde69854741568f99b379a();
   }

   private static native RuntimeException a(RuntimeException var0);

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

   private static native void _da83495a7dbde69854741568f99b379a();
}
