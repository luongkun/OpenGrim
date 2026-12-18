package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Predicate;
import java.util.function.ToLongFunction;
import lombok.Generated;
import native.Loader;

public class nI {
   final CFQ Z;
   final Object V;
   final Ne W;
   final Priority s;
   final Predicate<Yk> C;
   final K3 J;
   final long F;
   final Queue<pC> b;
   final AtomicInteger G;
   volatile boolean Q;
   private static long a;
   private static Object[] c;
   private static String[] d;

   nI(CFQ param1, Object param2, char param3, Ne param4, Priority param5, int param6, Predicate param7, K3 param8, long param9, int param11) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: iload 3
      // 01: i2l
      // 02: bipush 48
      // 04: lshl
      // 05: iload 6
      // 07: i2l
      // 08: bipush 32
      // 0a: lshl
      // 0b: bipush 16
      // 0d: lushr
      // 0e: lor
      // 0f: iload 11
      // 11: i2l
      // 12: bipush 48
      // 14: lshl
      // 15: bipush 48
      // 17: lushr
      // 18: lor
      // 19: getstatic a/nI.a J
      // 1c: lxor
      // 1d: lstore 12
      // 1f: aload 0
      // 20: invokespecial java/lang/Object.<init> ()V
      // 23: ldc2_w -8848778421870286819
      // 26: lload 12
      // 28: invokedynamic é (JJ)[I bsm=a/nI.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d: aload 0
      // 2e: new java/util/concurrent/ConcurrentLinkedQueue
      // 31: dup
      // 32: invokespecial java/util/concurrent/ConcurrentLinkedQueue.<init> ()V
      // 35: putfield a/nI.b Ljava/util/Queue;
      // 38: aload 0
      // 39: new java/util/concurrent/atomic/AtomicInteger
      // 3c: dup
      // 3d: invokespecial java/util/concurrent/atomic/AtomicInteger.<init> ()V
      // 40: putfield a/nI.G Ljava/util/concurrent/atomic/AtomicInteger;
      // 43: aload 0
      // 44: aload 1
      // 45: putfield a/nI.Z La/CFQ;
      // 48: aload 0
      // 49: aload 2
      // 4a: putfield a/nI.V Ljava/lang/Object;
      // 4d: aload 0
      // 4e: aload 4
      // 50: putfield a/nI.W La/Ne;
      // 53: aload 0
      // 54: aload 5
      // 56: putfield a/nI.s La/Priority;
      // 59: aload 0
      // 5a: aload 7
      // 5c: putfield a/nI.C Ljava/util/function/Predicate;
      // 5f: aload 0
      // 60: aload 8
      // 62: putfield a/nI.J La/K3;
      // 65: aload 0
      // 66: lload 9
      // 68: putfield a/nI.F J
      // 6b: astore 14
      // 6d: aload 14
      // 6f: ifnull a7
      // 72: ldc2_w -8848933278385609296
      // 75: lload 12
      // 77: invokedynamic é (JJ)Z bsm=a/nI.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7c: ifeq 9c
      // 7f: goto 8d
      // 82: ldc2_w -8849009155857552956
      // 85: lload 12
      // 87: invokedynamic é (Ljava/lang/Object;JJ)La/Pl; bsm=a/nI.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8c: athrow
      // 8d: bipush 0
      // 8e: goto 9d
      // 91: ldc2_w -8849009155857552956
      // 94: lload 12
      // 96: invokedynamic é (Ljava/lang/Object;JJ)La/Pl; bsm=a/nI.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9b: athrow
      // 9c: bipush 1
      // 9d: ldc2_w -8848814867182922726
      // a0: lload 12
      // a2: invokedynamic é (ZJJ)V bsm=a/nI.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a7: return
      // try (58 -> 64): 65 a/Pl
      // try (60 -> 71): 71 a/Pl
   }

   public native boolean h(Yk var1);

   public native int w();

   public native boolean i();

   public native void D();

   public native void L(ToLongFunction<mZ> var1);

   public native void j();

   public native void E();

   public native void A(K3 var1);

   @Generated
   public native boolean h();

   static {
      Loader.initClass(nI.class);
      _687809cf1b598f56b6d2caade9270a73();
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

   private static native void _687809cf1b598f56b6d2caade9270a73();
}
