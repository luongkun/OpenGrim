package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import lombok.Generated;
import native.Loader;

public abstract class zx extends zB {
   protected final aZ l;
   private final aG a;
   private static long d;
   private static Object[] y;
   private static String[] z;

   public zx(aG param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/zx.d J
      // 03: ldc2_w 6430210043226
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -6661900832917569774
      // 0b: lload 2
      // 0c: invokedynamic l (JJ)Z bsm=a/zx.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 0
      // 12: invokespecial a/zB.<init> ()V
      // 15: istore 4
      // 17: aload 0
      // 18: ldc2_w -6661475657611632678
      // 1b: lload 2
      // 1c: invokedynamic l (JJ)La/aZ; bsm=a/zx.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21: putfield a/zx.l La/aZ;
      // 24: aload 0
      // 25: aload 1
      // 26: putfield a/zx.a La/aG;
      // 29: iload 4
      // 2b: ifne 5f
      // 2e: ldc2_w -6661712607753142400
      // 31: lload 2
      // 32: invokedynamic l (JJ)Z bsm=a/zx.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: ifeq 55
      // 3a: goto 47
      // 3d: ldc2_w -6661599276489852104
      // 40: lload 2
      // 41: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/zx.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46: athrow
      // 47: bipush 0
      // 48: goto 56
      // 4b: ldc2_w -6661599276489852104
      // 4e: lload 2
      // 4f: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/zx.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54: athrow
      // 55: bipush 1
      // 56: ldc2_w -6661565114743770372
      // 59: lload 2
      // 5a: invokedynamic l (ZJJ)V bsm=a/zx.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f: return
      // try (10 -> 24): 25 a/Pl
      // try (20 -> 31): 31 a/Pl
   }

   public native boolean A(DE var1);

   @Override
   public native void F();

   @Generated
   public native aZ S();

   @Generated
   public native aG Y();

   static {
      Loader.initClass(zx.class);
      _b5ceabb85985a950259903be486cd04e();
   }

   private static native Pl b(Pl var0);

   private static native int e(long var0, long var2);

   private static native void b();

   private static native Class f(long var0, long var2);

   private static native Field c(Class var0, String var1, Class var2);

   private static native Field d(Class var0, String var1, Class var2);

   private static native Field g(long var0, long var2);

   private static native Method c(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method d(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method h(long var0, long var2);

   private static native MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6);

   private static native Object b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4);

   private static native CallSite e(Lookup var0, String var1, MethodType var2);

   private static native void _b5ceabb85985a950259903be486cd04e();
}
