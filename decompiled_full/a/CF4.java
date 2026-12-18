package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import native.Loader;

public class CF4 {
   private final CEx B;
   private static int[] X;
   private static long a;
   private static Object[] b;
   private static String[] c;

   public CF4(CEx param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/CF4.a J
      // 03: ldc2_w 42426013728702
      // 06: lxor
      // 07: lstore 2
      // 08: lload 2
      // 09: dup2
      // 0a: ldc2_w 74171437355746
      // 0d: lxor
      // 0e: lstore 4
      // 10: dup2
      // 11: ldc2_w 125660411677869
      // 14: lxor
      // 15: lstore 6
      // 17: pop2
      // 18: ldc2_w -4762541002104045762
      // 1b: lload 2
      // 1c: invokedynamic b (JJ)[I bsm=a/CF4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21: aload 0
      // 22: invokespecial java/lang/Object.<init> ()V
      // 25: astore 8
      // 27: aload 0
      // 28: aload 1
      // 29: putfield a/CF4.B La/CEx;
      // 2c: aload 1
      // 2d: aload 0
      // 2e: lload 4
      // 30: invokedynamic accept (La/CF4;J)Ljava/util/function/Consumer; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)V, a/CF4.Z (JLa/zz;)V, (La/zz;)V ]
      // 35: invokeinterface a/CEx.d (Ljava/util/function/Consumer;)V 2
      // 3a: aload 1
      // 3b: aload 0
      // 3c: lload 6
      // 3e: invokedynamic accept (La/CF4;J)Ljava/util/function/Consumer; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)V, a/CF4.L (JLa/CS;)V, (La/CS;)V ]
      // 43: invokeinterface a/CEx.h (Ljava/util/function/Consumer;)V 2
      // 48: aload 8
      // 4a: ifnonnull 7e
      // 4d: ldc2_w -4762624849979905601
      // 50: lload 2
      // 51: invokedynamic b (JJ)Z bsm=a/CF4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 56: ifeq 74
      // 59: goto 66
      // 5c: ldc2_w -4762311637992546612
      // 5f: lload 2
      // 60: invokedynamic b (Ljava/lang/Object;JJ)La/Pl; bsm=a/CF4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 65: athrow
      // 66: bipush 0
      // 67: goto 75
      // 6a: ldc2_w -4762311637992546612
      // 6d: lload 2
      // 6e: invokedynamic b (Ljava/lang/Object;JJ)La/Pl; bsm=a/CF4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 73: athrow
      // 74: bipush 1
      // 75: ldc2_w -4763034271553286370
      // 78: lload 2
      // 79: invokedynamic b (ZJJ)V bsm=a/CF4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7e: return
      // try (20 -> 39): 40 a/Pl
      // try (35 -> 46): 46 a/Pl
   }

   public native void h(EF var1);

   public native void O(EF var1);

   private native boolean d(Object[] var1);

   private native wk K(Object[] var1);

   private native void Z(long var1, zz var3);

   private native void L(long var1, CS var3);

   public static void A(int[] var0) {
      X = var0;
   }

   public static int[] j() {
      return X;
   }

   static {
      Loader.initClass(CF4.class);
      _f6fce076db785ef82202f2e3503b0f76();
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

   private static native void _f6fce076db785ef82202f2e3503b0f76();
}
