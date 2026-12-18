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
import native.Loader;

public class Jo {
   private static int h;
   private static double T;
   private final W9<i9> U = new W9<>();
   private long r;
   private static long a;
   private static long[] b;
   private static ConcurrentMap c;
   private static Map d;
   private static Object[] e;
   private static String[] f;

   public native void M(CEY var1);

   public native boolean n();

   public boolean q(i9 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Jo.a J
      // 03: ldc2_w 81039292249353
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 1785348408332439624
      // 0b: lload 2
      // 0c: invokedynamic c (JJ)[La/AY; bsm=a/Jo.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 4
      // 13: aload 0
      // 14: getfield a/Jo.U La/W9;
      // 17: aload 1
      // 18: ldc2_w 1785292464147838799
      // 1b: lload 2
      // 1c: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/Jo.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21: aload 4
      // 23: ifnonnull 4f
      // 26: i2d
      // 27: aload 0
      // 28: getfield a/Jo.r J
      // 2b: l2d
      // 2c: ldc2_w 0.1
      // 2f: dmul
      // 30: dcmpl
      // 31: iflt 52
      // 34: goto 41
      // 37: ldc2_w 1785141730351155321
      // 3a: lload 2
      // 3b: invokedynamic c (Ljava/lang/Object;JJ)La/Pl; bsm=a/Jo.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40: athrow
      // 41: bipush 1
      // 42: goto 4f
      // 45: ldc2_w 1785141730351155321
      // 48: lload 2
      // 49: invokedynamic c (Ljava/lang/Object;JJ)La/Pl; bsm=a/Jo.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e: athrow
      // 4f: goto 53
      // 52: bipush 0
      // 53: ireturn
      // try (8 -> 24): 25 a/Pl
      // try (16 -> 30): 31 a/Pl
   }

   public native void X();

   static {
      Loader.initClass(Jo.class);
      _f430d641cad9ffe0cf5e06e4a14e8573();
   }

   private static native Pl a(Pl var0);

   private static native long a(int var0, long var1);

   private static native long a(int var0, long var1, long var3, int var5, long var6);

   private static native long a(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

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

   private static native void _f430d641cad9ffe0cf5e06e4a14e8573();
}
