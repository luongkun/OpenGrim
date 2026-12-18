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

public class yM extends yN {
   public static String I;
   private static o<yM> y;
   private final C0a M;
   private static long a;
   private static String[] e;
   private static ConcurrentMap f;
   private static Map h;
   private static Object[] j;
   private static String[] k;

   public yM(yg<C0a> var1) {
      long var2 = a ^ 92129206666316L;
      super(var1.EU(), var1.sL(), var1.v(), 1184.0F, 516.0F);
      this.M = (C0a)c<"å">(var1, -3350936972794799503L, var2);
      c<"å">(this, this.M.o, c<"å">(var1, -3350802506803797422L, var2), -3352636057099201962L, var2);
   }

   public static native void N();

   @Override
   public void k(_F param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/yM.a J
      // 03: ldc2_w 75187133674359
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 2757031742367606329
      // 0b: lload 2
      // 0c: invokedynamic û (JJ)Ljava/lang/String; bsm=a/yM.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 0
      // 12: getfield a/yM.M La/C0a;
      // 15: ldc2_w 2756315589907563594
      // 18: lload 2
      // 19: invokedynamic å (Ljava/lang/Object;JJ)V bsm=a/yM.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e: astore 4
      // 20: aload 0
      // 21: aload 1
      // 22: invokespecial a/yN.k (La/_F;)V
      // 25: ldc2_w 2760674034333959696
      // 28: lload 2
      // 29: invokedynamic Ê (JJ)La/mx; bsm=a/yM.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e: aload 4
      // 30: ifnull 62
      // 33: ldc2_w 2756366127350841806
      // 36: lload 2
      // 37: invokedynamic å (Ljava/lang/Object;JJ)La/z1; bsm=a/yM.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c: ifnull cb
      // 3f: goto 4c
      // 42: ldc2_w 2757418771123371001
      // 45: lload 2
      // 46: invokedynamic û (Ljava/lang/Object;JJ)La/Pl; bsm=a/yM.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b: athrow
      // 4c: ldc2_w 2760674034333959696
      // 4f: lload 2
      // 50: invokedynamic Ê (JJ)La/mx; bsm=a/yM.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55: goto 62
      // 58: ldc2_w 2757418771123371001
      // 5b: lload 2
      // 5c: invokedynamic û (Ljava/lang/Object;JJ)La/Pl; bsm=a/yM.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 61: athrow
      // 62: aload 4
      // 64: ifnull b0
      // 67: ldc2_w 2756366127350841806
      // 6a: lload 2
      // 6b: invokedynamic å (Ljava/lang/Object;JJ)La/z1; bsm=a/yM.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 70: ldc2_w 2756433130785820472
      // 73: lload 2
      // 74: invokedynamic å (Ljava/lang/Object;JJ)I bsm=a/yM.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 79: bipush 1
      // 7a: ldc2_w 2760576401484909327
      // 7d: lload 2
      // 7e: invokedynamic û (JJ)F bsm=a/yM.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 83: invokestatic java/lang/Math.round (F)I
      // 86: invokestatic java/lang/Math.max (II)I
      // 89: irem
      // 8a: ifne cb
      // 8d: goto 9a
      // 90: ldc2_w 2757418771123371001
      // 93: lload 2
      // 94: invokedynamic û (Ljava/lang/Object;JJ)La/Pl; bsm=a/yM.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 99: athrow
      // 9a: ldc2_w 2760674034333959696
      // 9d: lload 2
      // 9e: invokedynamic Ê (JJ)La/mx; bsm=a/yM.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a3: goto b0
      // a6: ldc2_w 2757418771123371001
      // a9: lload 2
      // aa: invokedynamic û (Ljava/lang/Object;JJ)La/Pl; bsm=a/yM.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // af: athrow
      // b0: ldc2_w 2756366127350841806
      // b3: lload 2
      // b4: invokedynamic å (Ljava/lang/Object;JJ)La/z1; bsm=a/yM.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b9: ldc2_w 2757322540558011677
      // bc: lload 2
      // bd: invokedynamic Ê (JJ)La/M3; bsm=a/yM.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c2: ldc2_w 2757143113670407956
      // c5: lload 2
      // c6: invokedynamic å (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/yM.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cb: return
      // try (13 -> 25): 26 a/Pl
      // try (21 -> 33): 34 a/Pl
      // try (38 -> 54): 55 a/Pl
      // try (40 -> 62): 63 a/Pl
   }

   @Override
   public void U() {
      long var1 = a ^ 57100419374129L;
      c<"å">(this, 5261862726514334398L, var1);
      super.U();
   }

   @Override
   public native void Q();

   public static native yM f(gF var0, Fv var1);

   static {
      Loader.initClass(yM.class);
      _819029bccd55e4f6951a78f3ae1f2306();
   }

   private static native Pl a(Pl var0);

   private static native String b(byte[] var0);

   private static native String a(int var0, long var1);

   private static native String a(int var0, long var1, String var3, int var4, long var5);

   private static native Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite a(Lookup var0, String var1, MethodType var2);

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

   private static native CallSite c(Lookup var0, String var1, MethodType var2);

   private static native void _819029bccd55e4f6951a78f3ae1f2306();
}
