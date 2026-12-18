package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import native.Loader;
import org.jspecify.annotations.Nullable;

public class CEn {
   private final int u;
   private final String i;
   private final mt f;
   private final boolean H;
   private final boolean A;
   private final Object C;
   private boolean w;
   private static long a;
   private static Object[] b;
   private static String[] c;

   CEn(long param1, int param3, Object param4, @Nullable String param5, mt param6, boolean param7) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/CEn.a J
      // 03: lload 1
      // 04: lxor
      // 05: lstore 1
      // 06: ldc2_w 978293377812573568
      // 09: lload 1
      // 0a: invokedynamic Z (JJ)[La/AY; bsm=a/CEn.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f: aload 0
      // 10: invokespecial java/lang/Object.<init> ()V
      // 13: astore 8
      // 15: aload 0
      // 16: iload 3
      // 17: putfield a/CEn.u I
      // 1a: aload 0
      // 1b: aload 4
      // 1d: putfield a/CEn.C Ljava/lang/Object;
      // 20: aload 0
      // 21: aload 5
      // 23: putfield a/CEn.i Ljava/lang/String;
      // 26: aload 0
      // 27: aload 6
      // 29: aload 8
      // 2b: ifnull 5b
      // 2e: ifnonnull 5e
      // 31: goto 3e
      // 34: ldc2_w 978388357567120875
      // 37: lload 1
      // 38: invokedynamic Z (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEn.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d: athrow
      // 3e: new a/mt
      // 41: dup
      // 42: ldc2_w 977289889293600874
      // 45: lload 1
      // 46: invokedynamic Î (JJ)La/Pg; bsm=a/CEn.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b: invokespecial a/mt.<init> (La/Pg;)V
      // 4e: goto 5b
      // 51: ldc2_w 978388357567120875
      // 54: lload 1
      // 55: invokedynamic Z (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEn.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a: athrow
      // 5b: goto 60
      // 5e: aload 6
      // 60: putfield a/CEn.f La/mt;
      // 63: aload 0
      // 64: aload 6
      // 66: ifnull 77
      // 69: bipush 1
      // 6a: goto 78
      // 6d: ldc2_w 978388357567120875
      // 70: lload 1
      // 71: invokedynamic Z (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEn.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 76: athrow
      // 77: bipush 0
      // 78: putfield a/CEn.H Z
      // 7b: aload 0
      // 7c: iload 7
      // 7e: putfield a/CEn.A Z
      // 81: return
      // try (10 -> 24): 25 a/Pl
      // try (23 -> 35): 36 a/Pl
      // try (42 -> 48): 48 a/Pl
   }

   native int A();

   native String f(Object[] var1);

   native boolean b(Object[] var1);

   native mt V(Object[] var1);

   native boolean t(Object[] var1);

   native boolean h(Object[] var1);

   native Object S(Object[] var1);

   native boolean D(Object[] var1);

   static {
      Loader.initClass(CEn.class);
      _02ae97ee0731b89247d7eddaa78417a6();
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

   private static native void _02ae97ee0731b89247d7eddaa78417a6();
}
