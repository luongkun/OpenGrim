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
import java.util.regex.Pattern;
import native.Loader;

public class zi extends zx {
   private static Pattern s;
   private final aZ m;
   private final aZ b;
   private final aZ o;
   private final aZ C;
   private final List<Hg> f;
   private Hg i;
   private int U;
   private boolean S;
   private static long e;
   private static String[] g;
   private static ConcurrentMap h;
   private static Map j;
   private static long[] n;
   private static ConcurrentMap p;
   private static Map q;
   private static long[] r;
   private static ConcurrentMap t;
   private static Map u;
   private static Object[] v;
   private static String[] A;

   public zi() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/zi.e J
      // 03: ldc2_w 88291185715802
      // 06: lxor
      // 07: lstore 1
      // 08: lload 1
      // 09: dup2
      // 0a: ldc2_w 62176919649614
      // 0d: lxor
      // 0e: lstore 3
      // 0f: pop2
      // 10: aload 0
      // 11: lload 3
      // 12: invokedynamic x (J)La/aG; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (La/DE;)J, a/zi.lambda$new$0 (JLa/DE;)J, (La/DE;)J ]
      // 17: invokespecial a/zx.<init> (La/aG;)V
      // 1a: aload 0
      // 1b: ldc2_w 2358619309463259382
      // 1e: lload 1
      // 1f: invokedynamic i (JJ)La/aZ; bsm=a/zi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24: putfield a/zi.m La/aZ;
      // 27: aload 0
      // 28: ldc2_w 2358619309463259382
      // 2b: lload 1
      // 2c: invokedynamic i (JJ)La/aZ; bsm=a/zi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31: putfield a/zi.b La/aZ;
      // 34: aload 0
      // 35: ldc2_w 2358619309463259382
      // 38: lload 1
      // 39: invokedynamic i (JJ)La/aZ; bsm=a/zi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e: putfield a/zi.o La/aZ;
      // 41: aload 0
      // 42: ldc2_w 2358619309463259382
      // 45: lload 1
      // 46: invokedynamic i (JJ)La/aZ; bsm=a/zi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b: putfield a/zi.C La/aZ;
      // 4e: ldc2_w 2359395973125515356
      // 51: lload 1
      // 52: invokedynamic i (JJ)[La/AY; bsm=a/zi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57: aload 0
      // 58: new java/util/ArrayList
      // 5b: dup
      // 5c: invokespecial java/util/ArrayList.<init> ()V
      // 5f: putfield a/zi.f Ljava/util/List;
      // 62: astore 5
      // 64: aload 0
      // 65: sipush 23587
      // 68: ldc2_w 4203832258611970889
      // 6b: lload 1
      // 6c: lxor
      // 6d: invokedynamic k (IJ)I bsm=a/zi.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 72: putfield a/zi.U I
      // 75: aload 5
      // 77: ifnonnull ab
      // 7a: ldc2_w 2358736069239669262
      // 7d: lload 1
      // 7e: invokedynamic i (JJ)Z bsm=a/zi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 83: ifeq a1
      // 86: goto 93
      // 89: ldc2_w 2358636230111845156
      // 8c: lload 1
      // 8d: invokedynamic i (Ljava/lang/Object;JJ)La/Pl; bsm=a/zi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 92: athrow
      // 93: bipush 0
      // 94: goto a2
      // 97: ldc2_w 2358636230111845156
      // 9a: lload 1
      // 9b: invokedynamic i (Ljava/lang/Object;JJ)La/Pl; bsm=a/zi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a0: athrow
      // a1: bipush 1
      // a2: ldc2_w 2358301951734504944
      // a5: lload 1
      // a6: invokedynamic i (ZJJ)V bsm=a/zi.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ab: return
      // try (43 -> 56): 57 a/Pl
      // try (52 -> 63): 63 a/Pl
   }

   @Override
   public native Se u(Tc var1);

   @Override
   public native Se Q(Tc var1, Ym var2);

   private native Se z(Object[] var1);

   @Override
   public native void W(Tc var1);

   @Override
   public native void k(Tc var1);

   @Override
   public native void F();

   private native void f(Object[] var1);

   private native int m(Object[] var1);

   private native void P(Object[] var1);

   private native String Z(Object[] var1);

   private native int R(Object[] var1);

   private native void t(Object[] var1);

   private native void a(Object[] var1);

   private native void x(Object[] var1);

   private native void s(Object[] var1);

   private native int n(Object[] var1);

   private native boolean V(Object[] var1);

   private native boolean Z(Object[] var1);

   private native boolean W(Object[] var1);

   static {
      Loader.initClass(zi.class);
      _7ddd5f514a903636fd55abe3cc8727cd();
   }

   private static native Pl a(Pl var0);

   private static native String a(byte[] var0);

   private static native String a(int var0, long var1);

   private static native String a(int var0, long var1, String var3, int var4, long var5);

   private static native Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite a(Lookup var0, String var1, MethodType var2);

   private static native int b(int var0, long var1);

   private static native int a(int var0, long var1, int var3, int var4, long var5);

   private static native int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite b(Lookup var0, String var1, MethodType var2);

   private static native long c(int var0, long var1);

   private static native long a(int var0, long var1, long var3, int var5, long var6);

   private static native long c(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite c(Lookup var0, String var1, MethodType var2);

   private static native int i(long var0, long var2);

   private static native void c();

   private static native Class j(long var0, long var2);

   private static native Field e(Class var0, String var1, Class var2);

   private static native Field f(Class var0, String var1, Class var2);

   private static native Field k(long var0, long var2);

   private static native Method e(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method f(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method l(long var0, long var2);

   private static native MethodHandle c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6);

   private static native Object c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4);

   private static native CallSite f(Lookup var0, String var1, MethodType var2);

   private static native void _7ddd5f514a903636fd55abe3cc8727cd();
}
