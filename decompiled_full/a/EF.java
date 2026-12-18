package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.UUID;
import native.Loader;

public class EF extends E0 {
   private final mz Q;
   private final SI S;
   private final String A;
   private final aZ n;
   private boolean t;
   private long m;
   private UUID g;
   private UUID E;
   private boolean N;
   private static boolean J;
   private static long c;
   private static long e;
   private static Object[] i;
   private static String[] j;

   public EF(mz var1, String var2) {
      long var3 = c ^ 122935563187607L;
      super();
      this.n = b<"B">(-5126891624134054515L, var3);
      this.Q = var1;
      this.S = null;
      this.A = var2;
   }

   public EF(SI param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/EF.c J
      // 03: ldc2_w 75353160112133
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 1534356337390345932
      // 0b: lload 2
      // 0c: invokedynamic B (JJ)Z bsm=a/EF.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 0
      // 12: invokespecial a/E0.<init> ()V
      // 15: aload 0
      // 16: ldc2_w 1534518545291264031
      // 19: lload 2
      // 1a: invokedynamic B (JJ)La/aZ; bsm=a/EF.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f: putfield a/EF.n La/aZ;
      // 22: aload 0
      // 23: aconst_null
      // 24: putfield a/EF.Q La/mz;
      // 27: istore 4
      // 29: aload 0
      // 2a: aload 1
      // 2b: iload 4
      // 2d: ifne 55
      // 30: putfield a/EF.S La/SI;
      // 33: aload 0
      // 34: aload 1
      // 35: ifnonnull 54
      // 38: goto 45
      // 3b: ldc2_w 1534289685525885047
      // 3e: lload 2
      // 3f: invokedynamic B (Ljava/lang/Object;JJ)La/Pl; bsm=a/EF.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44: athrow
      // 45: ldc ""
      // 47: goto 70
      // 4a: ldc2_w 1534289685525885047
      // 4d: lload 2
      // 4e: invokedynamic B (Ljava/lang/Object;JJ)La/Pl; bsm=a/EF.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 53: athrow
      // 54: aload 1
      // 55: ldc2_w 1533159714948449146
      // 58: lload 2
      // 59: invokedynamic d (Ljava/lang/Object;JJ)La/il; bsm=a/EF.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e: ldc2_w 1533828934314041420
      // 61: lload 2
      // 62: invokedynamic d (Ljava/lang/Object;JJ)La/D7; bsm=a/EF.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 67: ldc2_w 1532523543393202401
      // 6a: lload 2
      // 6b: invokedynamic d (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=a/EF.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 70: putfield a/EF.A Ljava/lang/String;
      // 73: ldc2_w 1534191420442337193
      // 76: lload 2
      // 77: invokedynamic B (JJ)Z bsm=a/EF.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7c: ifne a9
      // 7f: iload 4
      // 81: ifeq 9f
      // 84: goto 91
      // 87: ldc2_w 1534289685525885047
      // 8a: lload 2
      // 8b: invokedynamic B (Ljava/lang/Object;JJ)La/Pl; bsm=a/EF.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 90: athrow
      // 91: bipush 0
      // 92: goto a0
      // 95: ldc2_w 1534289685525885047
      // 98: lload 2
      // 99: invokedynamic B (Ljava/lang/Object;JJ)La/Pl; bsm=a/EF.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9e: athrow
      // 9f: bipush 1
      // a0: ldc2_w 1534034901499837122
      // a3: lload 2
      // a4: invokedynamic B (ZJJ)V bsm=a/EF.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a9: return
      // try (18 -> 26): 27 a/Pl
      // try (22 -> 33): 33 a/Pl
      // try (47 -> 54): 55 a/Pl
      // try (52 -> 61): 61 a/Pl
   }

   public native EF K(long var1);

   public native EF P(UUID var1, UUID var2, boolean var3, long var4);

   public native boolean P();

   public native UUID H();

   public native UUID r();

   public native boolean A();

   public native Integer O();

   public native long P();

   @Override
   public native boolean q();

   @Override
   public native String J();

   @Override
   public native mz O();

   @Override
   public native String i();

   public native boolean t();

   private native String e(Object[] var1);

   public static void V(boolean var0) {
      J = var0;
   }

   public static boolean s() {
      return J;
   }

   public static boolean D() {
      boolean var0 = s();
      return !var0;
   }

   static {
      Loader.initClass(EF.class);
      _a97369219e54a062b7518286a1e2ac58();
   }

   private static native Pl b(Pl var0);

   private static native int e(long var0, long var2);

   private static native void c();

   private static native Class f(long var0, long var2);

   private static native Field c(Class var0, String var1, Class var2);

   private static native Field d(Class var0, String var1, Class var2);

   private static native Field g(long var0, long var2);

   private static native Method c(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method d(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method h(long var0, long var2);

   private static native MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6);

   private static native Object b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4);

   private static native CallSite b(Lookup var0, String var1, MethodType var2);

   private static native void _a97369219e54a062b7518286a1e2ac58();
}
