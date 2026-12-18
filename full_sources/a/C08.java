package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import native.Loader;

public class C08 extends C0c {
   private final zr c;
   private static long a;
   private static long b;
   private static Object[] e;
   private static String[] h;

   public C08() {
      this(null);
   }

   public C08(zr var1) {
      this.c = var1;
   }

   @Override
   public Pg m() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/C08.a J
      // 03: ldc2_w 129813862191839
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 1816866350732544404
      // 0b: lload 1
      // 0c: invokedynamic Ð (JJ)I bsm=a/C08.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 3
      // 12: aload 0
      // 13: iload 3
      // 14: ifeq 38
      // 17: getfield a/C08.c La/zr;
      // 1a: ifnull 3e
      // 1d: goto 2a
      // 20: ldc2_w 1817054894187713608
      // 23: lload 1
      // 24: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/C08.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: athrow
      // 2a: aload 0
      // 2b: goto 38
      // 2e: ldc2_w 1817054894187713608
      // 31: lload 1
      // 32: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/C08.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: athrow
      // 38: getfield a/C08.c La/zr;
      // 3b: goto 50
      // 3e: ldc2_w 1816832176535082849
      // 41: lload 1
      // 42: invokedynamic i (JJ)La/mx; bsm=a/C08.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47: ldc2_w 1816937275467440142
      // 4a: lload 1
      // 4b: invokedynamic ß (Ljava/lang/Object;JJ)La/z1; bsm=a/C08.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50: astore 4
      // 52: aload 4
      // 54: iload 3
      // 55: ifeq 7e
      // 58: ifnonnull 7c
      // 5b: goto 68
      // 5e: ldc2_w 1817054894187713608
      // 61: lload 1
      // 62: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/C08.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 67: athrow
      // 68: ldc2_w 1817072345451494296
      // 6b: lload 1
      // 6c: invokedynamic i (JJ)La/Pg; bsm=a/C08.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 71: areturn
      // 72: ldc2_w 1817054894187713608
      // 75: lload 1
      // 76: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/C08.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7b: athrow
      // 7c: aload 4
      // 7e: ldc2_w 1817196077522750878
      // 81: lload 1
      // 82: invokedynamic ß (Ljava/lang/Object;JJ)La/Pg; bsm=a/C08.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 87: areturn
      // try (8 -> 13): 14 a/Pl
      // try (11 -> 19): 20 a/Pl
      // try (33 -> 37): 38 a/Pl
      // try (36 -> 46): 46 a/Pl
   }

   @Override
   public native int Q();

   static {
      Loader.initClass(C08.class);
      _bf00ddad32c503a077e96414b0cbe7cc();
   }

   private static native Pl a(Pl var0);

   private static native int e(long var0, long var2);

   private static native void d();

   private static native Class f(long var0, long var2);

   private static native Field c(Class var0, String var1, Class var2);

   private static native Field d(Class var0, String var1, Class var2);

   private static native Field g(long var0, long var2);

   private static native Method c(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method d(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method h(long var0, long var2);

   private static native MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6);

   private static native Object b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4);

   private static native CallSite a(Lookup var0, String var1, MethodType var2);

   private static native void _bf00ddad32c503a077e96414b0cbe7cc();
}
