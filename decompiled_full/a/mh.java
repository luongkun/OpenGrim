package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import native.Loader;

public enum mh {
   s,
   x,
   P,
   V;

   private static long a;
   private static Object[] b;
   private static String[] c;

   boolean A(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 1
      // 01: dup
      // 02: bipush 0
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 2
      // 0b: pop
      // 0c: getstatic a/mh.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: ldc2_w 4964103177693922669
      // 15: lload 2
      // 16: invokedynamic Ñ (JJ)[I bsm=a/mh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: astore 4
      // 1d: aload 0
      // 1e: aload 4
      // 20: ifnonnull 44
      // 23: getstatic a/mh.P La/mh;
      // 26: if_acmpeq 4a
      // 29: goto 36
      // 2c: ldc2_w 4964372038913519503
      // 2f: lload 2
      // 30: invokedynamic Ñ (Ljava/lang/Object;JJ)La/Pl; bsm=a/mh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: athrow
      // 36: aload 0
      // 37: goto 44
      // 3a: ldc2_w 4964372038913519503
      // 3d: lload 2
      // 3e: invokedynamic Ñ (Ljava/lang/Object;JJ)La/Pl; bsm=a/mh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43: athrow
      // 44: getstatic a/mh.V La/mh;
      // 47: if_acmpne 58
      // 4a: bipush 1
      // 4b: goto 59
      // 4e: ldc2_w 4964372038913519503
      // 51: lload 2
      // 52: invokedynamic Ñ (Ljava/lang/Object;JJ)La/Pl; bsm=a/mh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57: athrow
      // 58: bipush 0
      // 59: ireturn
      // try (16 -> 21): 22 a/Pl
      // try (19 -> 27): 28 a/Pl
      // try (32 -> 36): 36 a/Pl
   }

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      Loader.initClass(mh.class);
      _0c974a63e21a820acdd44a557610756c();
   }

   private static native Pl a(Pl var0);

   private static native String a(byte[] var0);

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

   private static native void _0c974a63e21a820acdd44a557610756c();
}
