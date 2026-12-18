package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Set;
import java.util.UUID;
import native.Loader;
import org.jspecify.annotations.Nullable;

public class iN implements AutoCloseable {
   private final CEx c;
   private final Set<UUID> z;
   private static int[] R;
   private static long a;
   private static Object[] b;
   private static String[] d;

   public iN(CEx param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/iN.a J
      // 03: ldc2_w 3327454503341
      // 06: lxor
      // 07: lstore 2
      // 08: lload 2
      // 09: dup2
      // 0a: ldc2_w 75704489545679
      // 0d: lxor
      // 0e: dup2
      // 0f: bipush 32
      // 11: lushr
      // 12: l2i
      // 13: istore 4
      // 15: dup2
      // 16: bipush 32
      // 18: lshl
      // 19: bipush 48
      // 1b: lushr
      // 1c: l2i
      // 1d: istore 5
      // 1f: dup2
      // 20: bipush 48
      // 22: lshl
      // 23: bipush 48
      // 25: lushr
      // 26: l2i
      // 27: istore 6
      // 29: pop2
      // 2a: pop2
      // 2b: ldc2_w -3417670398085928877
      // 2e: lload 2
      // 2f: invokedynamic S (JJ)[I bsm=a/iN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34: aload 0
      // 35: invokespecial java/lang/Object.<init> ()V
      // 38: aload 0
      // 39: invokestatic java/util/concurrent/ConcurrentHashMap.newKeySet ()Ljava/util/concurrent/ConcurrentHashMap$KeySetView;
      // 3c: putfield a/iN.z Ljava/util/Set;
      // 3f: astore 7
      // 41: aload 0
      // 42: aload 1
      // 43: putfield a/iN.c La/CEx;
      // 46: aload 1
      // 47: aload 0
      // 48: iload 4
      // 4a: iload 5
      // 4c: iload 6
      // 4e: invokedynamic accept (La/iN;III)Ljava/util/function/Consumer; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)V, a/iN.F (IIILa/E_;)V, (La/E_;)V ]
      // 53: invokeinterface a/CEx.O (Ljava/util/function/Consumer;)V 2
      // 58: aload 7
      // 5a: ifnonnull 8e
      // 5d: ldc2_w -3413771962839700552
      // 60: lload 2
      // 61: invokedynamic S (JJ)Z bsm=a/iN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 66: ifeq 84
      // 69: goto 76
      // 6c: ldc2_w -3414203791138811566
      // 6f: lload 2
      // 70: invokedynamic S (Ljava/lang/Object;JJ)La/Pl; bsm=a/iN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 75: athrow
      // 76: bipush 0
      // 77: goto 85
      // 7a: ldc2_w -3414203791138811566
      // 7d: lload 2
      // 7e: invokedynamic S (Ljava/lang/Object;JJ)La/Pl; bsm=a/iN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 83: athrow
      // 84: bipush 1
      // 85: ldc2_w -3418162772028874824
      // 88: lload 2
      // 89: invokedynamic S (ZJJ)V bsm=a/iN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8e: return
      // try (38 -> 54): 55 a/Pl
      // try (50 -> 61): 61 a/Pl
   }

   public native void A(WN var1);

   public native void d(WN var1);

   private native void F(int var1, int var2, int var3, E_ var4);

   public native void q(UUID var1);

   public native void y();

   private native @Nullable zr M(Object[] var1);

   @Override
   public native void close();

   public static void e(int[] var0) {
      R = var0;
   }

   public static int[] s() {
      return R;
   }

   static {
      Loader.initClass(iN.class);
      _c224770f3abf348738eef9956ea12f35();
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

   private static native void _c224770f3abf348738eef9956ea12f35();
}
