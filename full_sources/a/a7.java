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

public class a7 {
   private String x;
   private String z;
   private String N;
   private pG[] i;
   private eG f;
   private EZ X;
   private static String[] c;
   private static long a;
   private static String b;
   private static Object[] d;
   private static String[] e;

   public a7() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/a7.a J
      // 03: ldc2_w 46812137758577
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 5268658304729856813
      // 0b: lload 1
      // 0c: invokedynamic B (JJ)[Ljava/lang/String; bsm=a/a7.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 0
      // 12: invokespecial java/lang/Object.<init> ()V
      // 15: astore 3
      // 16: aload 0
      // 17: ldc ""
      // 19: putfield a/a7.x Ljava/lang/String;
      // 1c: aload 0
      // 1d: ldc ""
      // 1f: putfield a/a7.z Ljava/lang/String;
      // 22: aload 0
      // 23: ldc ""
      // 25: putfield a/a7.N Ljava/lang/String;
      // 28: aload 0
      // 29: aconst_null
      // 2a: putfield a/a7.i [La/pG;
      // 2d: aload 3
      // 2e: ifnull 62
      // 31: ldc2_w 5269014296811987470
      // 34: lload 1
      // 35: invokedynamic B (JJ)Z bsm=a/a7.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a: ifeq 58
      // 3d: goto 4a
      // 40: ldc2_w 5269078047146521142
      // 43: lload 1
      // 44: invokedynamic B (Ljava/lang/Object;JJ)La/Pl; bsm=a/a7.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49: athrow
      // 4a: bipush 0
      // 4b: goto 59
      // 4e: ldc2_w 5269078047146521142
      // 51: lload 1
      // 52: invokedynamic B (Ljava/lang/Object;JJ)La/Pl; bsm=a/a7.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57: athrow
      // 58: bipush 1
      // 59: ldc2_w 5269150361895754284
      // 5c: lload 1
      // 5d: invokedynamic B (ZJJ)V bsm=a/a7.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 62: return
      // try (10 -> 28): 29 a/Pl
      // try (24 -> 35): 35 a/Pl
   }

   public native a7 t(String var1);

   public native a7 G(EZ var1);

   public native a7 z(eG var1);

   public native a7 H(pG... var1);

   public native a7 I();

   @Generated
   public native String W();

   @Generated
   public native String B();

   @Generated
   public native String Q();

   @Generated
   public native pG[] B();

   @Generated
   public native eG H();

   @Generated
   public native EZ W();

   public static void u(String[] var0) {
      c = var0;
   }

   public static String[] R() {
      return c;
   }

   static {
      Loader.initClass(a7.class);
      _1fa9a3ed446d8bff56a6a5a00fb770ab();
   }

   private static native Pl a(Pl var0);

   private static native String a(byte[] var0);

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

   private static native void _1fa9a3ed446d8bff56a6a5a00fb770ab();
}
