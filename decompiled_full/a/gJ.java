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

public class gJ {
   private final int[] r;
   private final String x;
   private final int u;
   private volatile int[] c;
   private volatile boolean G;
   private volatile yR H;
   private volatile boolean J;
   private static long a;
   private static long[] b;
   private static ConcurrentMap d;
   private static Map e;
   private static Object[] f;
   private static String[] g;

   public gJ(int[] param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/gJ.a J
      // 03: ldc2_w 36038550745729
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w -1927217256724071586
      // 0b: lload 3
      // 0c: invokedynamic O (JJ)[Ljava/lang/String; bsm=a/gJ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 0
      // 12: invokespecial java/lang/Object.<init> ()V
      // 15: astore 5
      // 17: aload 0
      // 18: aload 1
      // 19: invokevirtual [I.clone ()Ljava/lang/Object;
      // 1c: checkcast [I
      // 1f: putfield a/gJ.r [I
      // 22: aload 0
      // 23: aload 0
      // 24: getfield a/gJ.r [I
      // 27: ldc2_w -1925667546271409928
      // 2a: lload 3
      // 2b: invokedynamic O (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=a/gJ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30: putfield a/gJ.x Ljava/lang/String;
      // 33: aload 0
      // 34: iload 2
      // 35: putfield a/gJ.u I
      // 38: aload 5
      // 3a: ifnonnull 6e
      // 3d: ldc2_w -1927024095673435840
      // 40: lload 3
      // 41: invokedynamic O (JJ)Z bsm=a/gJ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46: ifeq 64
      // 49: goto 56
      // 4c: ldc2_w -1925801661118908444
      // 4f: lload 3
      // 50: invokedynamic O (Ljava/lang/Object;JJ)La/Pl; bsm=a/gJ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55: athrow
      // 56: bipush 0
      // 57: goto 65
      // 5a: ldc2_w -1925801661118908444
      // 5d: lload 3
      // 5e: invokedynamic O (Ljava/lang/Object;JJ)La/Pl; bsm=a/gJ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 63: athrow
      // 64: bipush 1
      // 65: ldc2_w -1927135409201324861
      // 68: lload 3
      // 69: invokedynamic O (ZJJ)V bsm=a/gJ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6e: return
      // try (10 -> 31): 32 a/Pl
      // try (27 -> 38): 38 a/Pl
   }

   public native void S();

   public native int[] I();

   public native boolean M();

   public native yR p();

   private native void z(Object[] var1);

   private native void l(Object[] var1);

   private native void d(Object[] var1);

   static {
      Loader.initClass(gJ.class);
      _22871faf68730e3aa5318f6121ce809a();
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

   private static native void _22871faf68730e3aa5318f6121ce809a();
}
