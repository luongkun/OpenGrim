package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;
import lombok.Generated;
import native.Loader;

public class dc {
   private static Object D;
   private final List<le> B;
   private String d;
   private static long a;
   private static String b;
   private static long[] c;
   private static ConcurrentMap e;
   private static Map f;
   private static Object[] g;
   private static String[] h;

   public dc() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/dc.a J
      // 03: ldc2_w 97609042167702
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 2646335110415921947
      // 0b: lload 1
      // 0c: invokedynamic e (JJ)Z bsm=a/dc.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 0
      // 12: invokespecial java/lang/Object.<init> ()V
      // 15: aload 0
      // 16: new java/util/ArrayList
      // 19: dup
      // 1a: invokespecial java/util/ArrayList.<init> ()V
      // 1d: putfield a/dc.B Ljava/util/List;
      // 20: istore 3
      // 21: aload 0
      // 22: ldc "."
      // 24: putfield a/dc.d Ljava/lang/String;
      // 27: ldc2_w 2647598918220780474
      // 2a: lload 1
      // 2b: invokedynamic e (JJ)Z bsm=a/dc.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30: ifeq 5c
      // 33: iload 3
      // 34: ifeq 52
      // 37: goto 44
      // 3a: ldc2_w 2646250120661794930
      // 3d: lload 1
      // 3e: invokedynamic e (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/dc.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43: athrow
      // 44: bipush 0
      // 45: goto 53
      // 48: ldc2_w 2646250120661794930
      // 4b: lload 1
      // 4c: invokedynamic e (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/dc.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51: athrow
      // 52: bipush 1
      // 53: ldc2_w 2646036222899152251
      // 56: lload 1
      // 57: invokedynamic e (ZJJ)V bsm=a/dc.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c: return
      // try (15 -> 24): 25 java/lang/MatchException
      // try (22 -> 31): 31 java/lang/MatchException
   }

   public native void n();

   public native void Q();

   @EventHandler
   public native void h(Y2 var1);

   public native void p(le var1);

   public native List<le> a();

   public native boolean V(String var1);

   public native Kh y(String var1, int var2);

   private native Hb Z(Object[] var1);

   private native List Q(Object[] var1);

   private native Object o(Object[] var1);

   private native void P(Object[] var1);

   private native C0Q S(Object[] var1);

   private native le K(Object[] var1);

   private static native String f(Object[] var0);

   @Generated
   public native String I();

   @Generated
   public native void v(String var1);

   static {
      Loader.initClass(dc.class);
      _e247677cf8940ece31aa607673ffc719();
   }

   private static native Throwable a(Throwable var0);

   private static native String a(byte[] var0);

   private static native int a(int var0, long var1);

   private static native int a(int var0, long var1, int var3, int var4, long var5);

   private static native int a(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite a(Lookup var0, String var1, MethodType var2);

   private static native int a(long var0, long var2);

   private static native void b();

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

   private static native void _e247677cf8940ece31aa607673ffc719();
}
