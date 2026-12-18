package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import native.Loader;

public class cr {
   private final iN X;
   private static AY[] O;
   private static long a;
   private static Object[] b;
   private static String[] c;

   public cr(CEx param1, iN param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/cr.a J
      // 03: ldc2_w 113597315402057
      // 06: lxor
      // 07: lstore 3
      // 08: lload 3
      // 09: dup2
      // 0a: ldc2_w 63564711292501
      // 0d: lxor
      // 0e: lstore 5
      // 10: pop2
      // 11: ldc2_w -2298420346645484321
      // 14: lload 3
      // 15: invokedynamic J (JJ)[La/AY; bsm=a/cr.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a: aload 0
      // 1b: invokespecial java/lang/Object.<init> ()V
      // 1e: aload 0
      // 1f: aload 2
      // 20: putfield a/cr.X La/iN;
      // 23: aload 1
      // 24: aload 0
      // 25: lload 5
      // 27: invokedynamic accept (La/cr;J)Ljava/util/function/Consumer; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)V, a/cr.I (JLa/CEe;)V, (La/CEe;)V ]
      // 2c: invokeinterface a/CEx.z (Ljava/util/function/Consumer;)V 2
      // 31: astore 7
      // 33: aload 7
      // 35: ifnonnull 69
      // 38: ldc2_w -2297457192591719030
      // 3b: lload 3
      // 3c: invokedynamic J (JJ)Z bsm=a/cr.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41: ifeq 5f
      // 44: goto 51
      // 47: ldc2_w -2297654622822644095
      // 4a: lload 3
      // 4b: invokedynamic J (Ljava/lang/Object;JJ)La/Pl; bsm=a/cr.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50: athrow
      // 51: bipush 0
      // 52: goto 60
      // 55: ldc2_w -2297654622822644095
      // 58: lload 3
      // 59: invokedynamic J (Ljava/lang/Object;JJ)La/Pl; bsm=a/cr.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e: athrow
      // 5f: bipush 1
      // 60: ldc2_w -2298317231472784560
      // 63: lload 3
      // 64: invokedynamic J (ZJJ)V bsm=a/cr.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 69: return
      // try (24 -> 30): 31 a/Pl
      // try (26 -> 37): 37 a/Pl
   }

   private native void I(long var1, CEe var3);

   private native void K(Object[] var1);

   private native void a(Object[] var1);

   public static void P(AY[] var0) {
      O = var0;
   }

   public static AY[] J() {
      return O;
   }

   static {
      Loader.initClass(cr.class);
      _d6cd40389300ec2024c99ea1466e114f();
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

   private static native void _d6cd40389300ec2024c99ea1466e114f();
}
