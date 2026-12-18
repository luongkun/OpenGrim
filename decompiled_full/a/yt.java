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

public class yt {
   private static tS P;
   public static CP[] j;
   private static long a;
   private static long[] b;
   private static ConcurrentMap c;
   private static Map d;
   private static Object[] e;
   private static String[] f;

   public static native boolean G();

   public static native boolean x(SI var0);

   public static native double j();

   public static void Q(tS param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/yt.a J
      // 03: ldc2_w 35796565894293
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -2329468731973703144
      // 0b: lload 1
      // 0c: invokedynamic Å (JJ)[Ljava/lang/String; bsm=a/yt.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: aload 0
      // 13: aload 3
      // 14: ifnonnull 3f
      // 17: ifnonnull 42
      // 1a: goto 27
      // 1d: ldc2_w -2327331750254583093
      // 20: lload 1
      // 21: invokedynamic Å (Ljava/lang/Object;JJ)La/Pl; bsm=a/yt.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26: athrow
      // 27: new a/tS
      // 2a: dup
      // 2b: bipush 0
      // 2c: bipush 0
      // 2d: bipush 0
      // 2e: bipush 0
      // 2f: invokespecial a/tS.<init> (ZZZZ)V
      // 32: goto 3f
      // 35: ldc2_w -2327331750254583093
      // 38: lload 1
      // 39: invokedynamic Å (Ljava/lang/Object;JJ)La/Pl; bsm=a/yt.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e: athrow
      // 3f: goto 43
      // 42: aload 0
      // 43: putstatic a/yt.P La/tS;
      // 46: return
      // try (8 -> 12): 13 a/Pl
      // try (11 -> 24): 25 a/Pl
   }

   public static tS D() {
      return P;
   }

   public static native boolean F(tS var0);

   public static float i(boolean param0, boolean param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/yt.a J
      // 03: ldc2_w 16813050174226
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -2293670024509270625
      // 0b: lload 2
      // 0c: invokedynamic Å (JJ)[Ljava/lang/String; bsm=a/yt.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 4
      // 13: iload 0
      // 14: aload 4
      // 16: ifnonnull 39
      // 19: iload 1
      // 1a: if_icmpne 38
      // 1d: goto 2a
      // 20: ldc2_w -2291056920558281396
      // 23: lload 2
      // 24: invokedynamic Å (Ljava/lang/Object;JJ)La/Pl; bsm=a/yt.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: athrow
      // 2a: fconst_0
      // 2b: goto 4c
      // 2e: ldc2_w -2291056920558281396
      // 31: lload 2
      // 32: invokedynamic Å (Ljava/lang/Object;JJ)La/Pl; bsm=a/yt.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: athrow
      // 38: iload 0
      // 39: ifeq 4a
      // 3c: fconst_1
      // 3d: goto 4c
      // 40: ldc2_w -2291056920558281396
      // 43: lload 2
      // 44: invokedynamic Å (Ljava/lang/Object;JJ)La/Pl; bsm=a/yt.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49: athrow
      // 4a: ldc -1.0
      // 4c: freturn
      // try (8 -> 13): 14 a/Pl
      // try (11 -> 20): 20 a/Pl
      // try (25 -> 28): 28 a/Pl
   }

   public static native mz u(mz var0);

   public static native mz E(mz var0, double var1);

   public static native mz T(mz var0, double var1, double var3);

   public static native mz C(mz var0, double var1, double var3, tS var5);

   public static native boolean s(CEs var0);

   public static native void A(double var0);

   public static native eX f(double var0);

   public static native double w(boolean var0);

   public static native float s();

   public static native float w(tS var0);

   public static native float R();

   static {
      Loader.initClass(yt.class);
      _89bbab41d807971588273c702a7c950a();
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

   private static native void _89bbab41d807971588273c702a7c950a();
}
