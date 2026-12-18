package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayDeque;
import java.util.function.LongConsumer;
import native.Loader;

public class PN {
   private final long S;
   private final jB T;
   private final ArrayDeque<Nj> q;
   private static long a;
   private static Object[] b;
   private static String[] c;

   public PN(long param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/PN.a J
      // 03: ldc2_w 18092200327204
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w -3301608370335715547
      // 0b: lload 3
      // 0c: invokedynamic Þ (JJ)Z bsm=a/PN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 0
      // 12: invokespecial java/lang/Object.<init> ()V
      // 15: istore 5
      // 17: aload 0
      // 18: new a/jB
      // 1b: dup
      // 1c: invokespecial a/jB.<init> ()V
      // 1f: putfield a/PN.T La/jB;
      // 22: iload 5
      // 24: ifne 5f
      // 27: aload 0
      // 28: new java/util/ArrayDeque
      // 2b: dup
      // 2c: invokespecial java/util/ArrayDeque.<init> ()V
      // 2f: putfield a/PN.q Ljava/util/ArrayDeque;
      // 32: lload 1
      // 33: lconst_0
      // 34: lcmp
      // 35: ifge 5a
      // 38: goto 45
      // 3b: ldc2_w -3303001041681212498
      // 3e: lload 3
      // 3f: invokedynamic Þ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/PN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44: athrow
      // 45: new java/lang/IllegalArgumentException
      // 48: dup
      // 49: lload 1
      // 4a: pop2
      // 4b: aconst_null
      // 4c: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 4f: athrow
      // 50: ldc2_w -3303001041681212498
      // 53: lload 3
      // 54: invokedynamic Þ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/PN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 59: athrow
      // 5a: aload 0
      // 5b: lload 1
      // 5c: putfield a/PN.S J
      // 5f: return
      // try (10 -> 26): 27 java/lang/IllegalArgumentException
      // try (17 -> 38): 38 java/lang/IllegalArgumentException
   }

   public native void z(int var1, int var2, long var3);

   public native void l(long var1, int var3, LongConsumer var4);

   public native void a();

   static {
      Loader.initClass(PN.class);
      _5df416934f879311663e3f4f7a1c83d4();
   }

   private static native IllegalArgumentException a(IllegalArgumentException var0);

   private static native int a(long var0, long var2);

   private static native void b();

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

   private static native void _5df416934f879311663e3f4f7a1c83d4();
}
