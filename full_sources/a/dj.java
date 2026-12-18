package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.function.BooleanSupplier;
import native.Loader;

public class dj implements C_ {
   private final BooleanSupplier i;
   private final Runnable j;
   private final int u;
   private final long y;
   private int s;
   private long V;
   private static long a;
   private static long b;
   private static Object[] c;
   private static String[] d;

   public dj(BooleanSupplier param1, Runnable param2, int param3, long param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/dj.a J
      // 03: ldc2_w 98163136369952
      // 06: lxor
      // 07: lstore 6
      // 09: aload 0
      // 0a: invokespecial java/lang/Object.<init> ()V
      // 0d: ldc2_w -3237184910814745986
      // 10: lload 6
      // 12: invokedynamic c (JJ)[I bsm=a/dj.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17: aload 0
      // 18: getstatic a/dj.b J
      // 1b: putfield a/dj.V J
      // 1e: astore 8
      // 20: aload 0
      // 21: aload 1
      // 22: putfield a/dj.i Ljava/util/function/BooleanSupplier;
      // 25: aload 0
      // 26: aload 2
      // 27: putfield a/dj.j Ljava/lang/Runnable;
      // 2a: aload 0
      // 2b: bipush 0
      // 2c: iload 3
      // 2d: invokestatic java/lang/Math.max (II)I
      // 30: putfield a/dj.u I
      // 33: aload 0
      // 34: lconst_0
      // 35: lload 4
      // 37: invokestatic java/lang/Math.max (JJ)J
      // 3a: putfield a/dj.y J
      // 3d: aload 8
      // 3f: ifnonnull 77
      // 42: ldc2_w -3237116079706795041
      // 45: lload 6
      // 47: invokedynamic c (JJ)Z bsm=a/dj.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c: ifeq 6c
      // 4f: goto 5d
      // 52: ldc2_w -3237057022337295971
      // 55: lload 6
      // 57: invokedynamic c (Ljava/lang/Object;JJ)La/Pl; bsm=a/dj.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c: athrow
      // 5d: bipush 0
      // 5e: goto 6d
      // 61: ldc2_w -3237057022337295971
      // 64: lload 6
      // 66: invokedynamic c (Ljava/lang/Object;JJ)La/Pl; bsm=a/dj.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6b: athrow
      // 6c: bipush 1
      // 6d: ldc2_w -3236985568796984118
      // 70: lload 6
      // 72: invokedynamic c (ZJJ)V bsm=a/dj.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 77: return
      // try (13 -> 35): 36 a/Pl
      // try (31 -> 42): 42 a/Pl
   }

   @Override
   public native cL w(mN var1);

   @Override
   public native C_ Y();

   static {
      Loader.initClass(dj.class);
      _e7632efeff8391769b096d94a0d05b1c();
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

   private static native void _e7632efeff8391769b096d94a0d05b1c();
}
