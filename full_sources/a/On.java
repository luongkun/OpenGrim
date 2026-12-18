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

public class On {
   private CFG T;
   private zD r;
   private boolean d;
   private boolean l;
   private int v;
   private volatile int W;
   private int y;
   private Integer F;
   private int u;
   private final aZ g;
   private final aZ f;
   private static long a;
   private static long[] b;
   private static ConcurrentMap c;
   private static Map e;
   private static long h;
   private static Object[] i;
   private static String[] j;

   public On() {
      long var1 = a ^ 102361916711624L;
      super();
      this.g = b<"N">(6167110614764963474L, var1);
      this.f = b<"N">(6167007498946571898L, var1);
      b<"N">(this, 6167173632636753472L, var1);
   }

   @EventHandler(priority = Priority.HIGH)
   public native void v(Y5 var1);

   @EventHandler
   public native void F(Yl var1);

   @EventHandler
   public native void j(Yr var1);

   @EventHandler
   public native void s(Ya var1);

   private native void p(Object[] var1);

   public native void X(mZ var1);

   public native void G(mZ var1);

   public native boolean j(CFG var1);

   private native void I(Object[] var1);

   public native int p();

   public native int h();

   public int y() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/On.a J
      // 03: ldc2_w 18113728974055
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -308319785858568274
      // 0b: lload 1
      // 0c: invokedynamic N (JJ)Z bsm=a/On.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 3
      // 12: aload 0
      // 13: iload 3
      // 14: ifne 38
      // 17: getfield a/On.l Z
      // 1a: ifeq 3e
      // 1d: goto 2a
      // 20: ldc2_w -307880517407317166
      // 23: lload 1
      // 24: invokedynamic N (Ljava/lang/Object;JJ)La/Pl; bsm=a/On.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: athrow
      // 2a: aload 0
      // 2b: goto 38
      // 2e: ldc2_w -307880517407317166
      // 31: lload 1
      // 32: invokedynamic N (Ljava/lang/Object;JJ)La/Pl; bsm=a/On.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: athrow
      // 38: getfield a/On.y I
      // 3b: goto 62
      // 3e: ldc2_w -308619983819687234
      // 41: lload 1
      // 42: invokedynamic B (JJ)La/mx; bsm=a/On.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47: ldc2_w -309346018502211167
      // 4a: lload 1
      // 4b: invokedynamic Ñ (Ljava/lang/Object;JJ)La/z1; bsm=a/On.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50: ldc2_w -309206480958682260
      // 53: lload 1
      // 54: invokedynamic Ñ (Ljava/lang/Object;JJ)La/CJT; bsm=a/On.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 59: ldc2_w -308355908238663015
      // 5c: lload 1
      // 5d: invokedynamic Ñ (Ljava/lang/Object;JJ)I bsm=a/On.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 62: ireturn
      // try (8 -> 13): 14 a/Pl
      // try (11 -> 19): 20 a/Pl
   }

   public native boolean v(Object var1);

   public native boolean H(Object var1);

   public native boolean T();

   public native boolean g();

   public native void W();

   public native boolean Y(Object var1);

   public native boolean E(Object var1, long var2);

   public native boolean e(Object var1);

   private native void z(Object[] var1);

   private native void Y(Object[] var1);

   private native void v(Object[] var1);

   private native void f(Object[] var1);

   static {
      Loader.initClass(On.class);
      _a5774e510e683c0fbdc6da4b09c9a1cc();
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

   private static native void _a5774e510e683c0fbdc6da4b09c9a1cc();
}
