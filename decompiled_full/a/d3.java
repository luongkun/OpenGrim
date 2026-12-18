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
import org.jspecify.annotations.Nullable;

public class d3 {
   private final MV q;
   private final Ot I;
   private final double[] v;
   private final int[] X;
   private final double[] p;
   private static long a;
   private static long[] b;
   private static ConcurrentMap c;
   private static Map d;
   private static Object[] e;
   private static String[] f;

   public d3() {
      this(Ek.p);
   }

   public d3(Ek param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/d3.a J
      // 03: ldc2_w 51094449210542
      // 06: lxor
      // 07: lstore 2
      // 08: aload 0
      // 09: invokespecial java/lang/Object.<init> ()V
      // 0c: ldc2_w -6868475520385396160
      // 0f: lload 2
      // 10: invokedynamic g (JJ)[I bsm=a/d3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15: aload 0
      // 16: new a/Ot
      // 19: dup
      // 1a: invokespecial a/Ot.<init> ()V
      // 1d: putfield a/d3.I La/Ot;
      // 20: aload 0
      // 21: sipush 24734
      // 24: ldc2_w 1405452778913058544
      // 27: lload 2
      // 28: lxor
      // 29: invokedynamic c (IJ)I bsm=a/d3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e: newarray 7
      // 30: putfield a/d3.v [D
      // 33: aload 0
      // 34: sipush 17912
      // 37: ldc2_w 6184694998251006865
      // 3a: lload 2
      // 3b: lxor
      // 3c: invokedynamic c (IJ)I bsm=a/d3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41: newarray 10
      // 43: putfield a/d3.X [I
      // 46: aload 0
      // 47: bipush 3
      // 48: newarray 7
      // 4a: putfield a/d3.p [D
      // 4d: astore 4
      // 4f: aload 0
      // 50: new a/MV
      // 53: dup
      // 54: aload 1
      // 55: invokespecial a/MV.<init> (La/Ek;)V
      // 58: putfield a/d3.q La/MV;
      // 5b: aload 4
      // 5d: ifnonnull 91
      // 60: ldc2_w -6869043394814616654
      // 63: lload 2
      // 64: invokedynamic g (JJ)Z bsm=a/d3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 69: ifeq 87
      // 6c: goto 79
      // 6f: ldc2_w -6869315683289797663
      // 72: lload 2
      // 73: invokedynamic g (Ljava/lang/Object;JJ)La/Pl; bsm=a/d3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 78: athrow
      // 79: bipush 0
      // 7a: goto 88
      // 7d: ldc2_w -6869315683289797663
      // 80: lload 2
      // 81: invokedynamic g (Ljava/lang/Object;JJ)La/Pl; bsm=a/d3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 86: athrow
      // 87: bipush 1
      // 88: ldc2_w -6872018503297420783
      // 8b: lload 2
      // 8c: invokedynamic g (ZJJ)V bsm=a/d3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 91: return
      // try (35 -> 47): 48 a/Pl
      // try (43 -> 54): 54 a/Pl
   }

   public native @Nullable mz U(CEz var1);

   private static native boolean B(Object[] var0);

   static {
      Loader.initClass(d3.class);
      _1cf16c9385b0f8287d79aa0daad6ad6e();
   }

   private static native Pl a(Pl var0);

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

   private static native void _1cf16c9385b0f8287d79aa0daad6ad6e();
}
