package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import native.Loader;

public class aD {
   private static float J;
   private static int S;
   private static long a;
   private static Object[] b;
   private static String[] c;

   public static void V() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/aD.a J
      // 03: ldc2_w 76766095648534
      // 06: lxor
      // 07: lstore 0
      // 08: ldc2_w 3708941782991830780
      // 0b: lload 0
      // 0c: invokedynamic T (JJ)I bsm=a/aD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 2
      // 12: getstatic a/aD.S I
      // 15: iload 2
      // 16: ifne 41
      // 19: ifle 3e
      // 1c: goto 29
      // 1f: ldc2_w 3709258928421527177
      // 22: lload 0
      // 23: invokedynamic T (Ljava/lang/Object;JJ)La/Pl; bsm=a/aD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28: athrow
      // 29: getstatic a/aD.S I
      // 2c: bipush 1
      // 2d: isub
      // 2e: putstatic a/aD.S I
      // 31: goto 3e
      // 34: ldc2_w 3709258928421527177
      // 37: lload 0
      // 38: invokedynamic T (Ljava/lang/Object;JJ)La/Pl; bsm=a/aD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d: athrow
      // 3e: getstatic a/aD.S I
      // 41: ifgt 55
      // 44: fconst_1
      // 45: putstatic a/aD.J F
      // 48: goto 55
      // 4b: ldc2_w 3709258928421527177
      // 4e: lload 0
      // 4f: invokedynamic T (Ljava/lang/Object;JJ)La/Pl; bsm=a/aD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54: athrow
      // 55: return
      // try (8 -> 12): 13 a/Pl
      // try (11 -> 21): 22 a/Pl
      // try (27 -> 30): 31 a/Pl
   }

   public static native void B(float var0, int var1);

   public static float g() {
      return J;
   }

   public static float T() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/aD.a J
      // 03: ldc2_w 124063344431531
      // 06: lxor
      // 07: lstore 0
      // 08: ldc2_w -8807356546635052991
      // 0b: lload 0
      // 0c: invokedynamic T (JJ)I bsm=a/aD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 2
      // 12: ldc2_w -8807913599652797928
      // 15: lload 0
      // 16: invokedynamic Á (JJ)La/mx; bsm=a/aD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: iload 2
      // 1c: ifne 50
      // 1f: ldc2_w -8808059239483973629
      // 22: lload 0
      // 23: invokedynamic é (Ljava/lang/Object;JJ)La/CE2; bsm=a/aD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28: ifnonnull 47
      // 2b: goto 38
      // 2e: ldc2_w -8807674921065027532
      // 31: lload 0
      // 32: invokedynamic T (Ljava/lang/Object;JJ)La/Pl; bsm=a/aD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: athrow
      // 38: ldc 20.0
      // 3a: goto 62
      // 3d: ldc2_w -8807674921065027532
      // 40: lload 0
      // 41: invokedynamic T (Ljava/lang/Object;JJ)La/Pl; bsm=a/aD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46: athrow
      // 47: ldc2_w -8807913599652797928
      // 4a: lload 0
      // 4b: invokedynamic Á (JJ)La/mx; bsm=a/aD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50: ldc2_w -8808059239483973629
      // 53: lload 0
      // 54: invokedynamic é (Ljava/lang/Object;JJ)La/CE2; bsm=a/aD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 59: ldc2_w -8807716376550842519
      // 5c: lload 0
      // 5d: invokedynamic é (Ljava/lang/Object;JJ)F bsm=a/aD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 62: fstore 3
      // 63: fload 3
      // 64: getstatic a/aD.J F
      // 67: fmul
      // 68: freturn
      // try (8 -> 17): 18 a/Pl
      // try (13 -> 24): 24 a/Pl
   }

   public static native boolean h(aZ var0, long var1);

   static {
      Loader.initClass(aD.class);
      _17a0b873fc863ec17c71803ac8d25f1f();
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

   private static native void _17a0b873fc863ec17c71803ac8d25f1f();
}
