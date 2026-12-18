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

public class mB {
   private final int A;
   private float m;
   private od g;
   private boolean v;
   private @Nullable String N;
   private @Nullable String D;
   private @Nullable String T;
   private static long a;
   private static Object[] b;
   private static String[] c;

   public mB(int var1, float var2, od var3) {
      this.A = var1;
      this.m = var2;
      this.g = var3;
   }

   public native int B();

   public native float Q();

   public native od k();

   public native boolean h();

   public String f() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/mB.a J
      // 03: ldc2_w 79195853316026
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -572203946049859146
      // 0b: lload 1
      // 0c: invokedynamic L (JJ)[Ljava/lang/String; bsm=a/mB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: aload 0
      // 13: aload 3
      // 14: ifnull 3c
      // 17: getfield a/mB.N Ljava/lang/String;
      // 1a: ifnull 3b
      // 1d: goto 2a
      // 20: ldc2_w -571998607467433657
      // 23: lload 1
      // 24: invokedynamic L (Ljava/lang/Object;JJ)La/Pl; bsm=a/mB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: athrow
      // 2a: aload 0
      // 2b: getfield a/mB.N Ljava/lang/String;
      // 2e: goto 4f
      // 31: ldc2_w -571998607467433657
      // 34: lload 1
      // 35: invokedynamic L (Ljava/lang/Object;JJ)La/Pl; bsm=a/mB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a: athrow
      // 3b: aload 0
      // 3c: getfield a/mB.m F
      // 3f: fconst_0
      // 40: fconst_1
      // 41: invokestatic java/lang/Math.clamp (FFF)F
      // 44: ldc 100.0
      // 46: fmul
      // 47: invokestatic java/lang/Math.round (F)I
      // 4a: invokedynamic makeConcatWithConstants (I)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001%" ]
      // 4f: areturn
      // try (8 -> 13): 14 a/Pl
      // try (11 -> 21): 21 a/Pl
   }

   native String L(Object[] var1);

   native String U(Object[] var1);

   native void c(Object @Nullable [] var1);

   public native void G(float var1);

   public native void s(od var1);

   public native void t(boolean var1);

   static {
      Loader.initClass(mB.class);
      _efc5aa088e4cffab2abdf8524d2e4188();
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

   private static native void _efc5aa088e4cffab2abdf8524d2e4188();
}
