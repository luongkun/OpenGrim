package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;
import native.Loader;
import org.jspecify.annotations.Nullable;

public enum xl {
   Y,
   S,
   V,
   G,
   w;

   private final List<CNM> A;
   private static long a;
   private static Object[] b;
   private static String[] c;

   xl(CNM... var3) {
      this.A = List.of(var3);
   }

   public static @Nullable xl I(i9 param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/xl.a J
      // 03: ldc2_w 26661136579276
      // 06: lxor
      // 07: lstore 1
      // 08: invokestatic a/xl.values ()[La/xl;
      // 0b: astore 4
      // 0d: ldc2_w 5026357704163894474
      // 10: lload 1
      // 11: invokedynamic M (JJ)[La/AY; bsm=a/xl.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16: aload 4
      // 18: arraylength
      // 19: istore 5
      // 1b: bipush 0
      // 1c: istore 6
      // 1e: astore 3
      // 1f: iload 6
      // 21: iload 5
      // 23: if_icmpge 87
      // 26: aload 4
      // 28: iload 6
      // 2a: aaload
      // 2b: astore 7
      // 2d: bipush 0
      // 2e: istore 8
      // 30: iload 8
      // 32: aload 7
      // 34: getfield a/xl.A Ljava/util/List;
      // 37: invokeinterface java/util/List.size ()I 1
      // 3c: if_icmpge 80
      // 3f: aload 3
      // 40: ifnull 83
      // 43: aload 0
      // 44: aload 7
      // 46: getfield a/xl.A Ljava/util/List;
      // 49: iload 8
      // 4b: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 50: checkcast a/CNM
      // 53: ldc2_w 5027593049559908453
      // 56: lload 1
      // 57: invokedynamic Ò (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/xl.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c: ifeq 79
      // 5f: goto 6c
      // 62: ldc2_w 5027122839117765190
      // 65: lload 1
      // 66: invokedynamic M (Ljava/lang/Object;JJ)La/Pl; bsm=a/xl.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6b: athrow
      // 6c: aload 7
      // 6e: areturn
      // 6f: ldc2_w 5027122839117765190
      // 72: lload 1
      // 73: invokedynamic M (Ljava/lang/Object;JJ)La/Pl; bsm=a/xl.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 78: athrow
      // 79: iinc 8 1
      // 7c: aload 3
      // 7d: ifnonnull 30
      // 80: iinc 6 1
      // 83: aload 3
      // 84: ifnonnull 1f
      // 87: aconst_null
      // 88: areturn
      // try (29 -> 41): 42 a/Pl
      // try (31 -> 48): 48 a/Pl
   }

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      Loader.initClass(xl.class);
      _3a8e22d32d9502808aef2223c46d7224();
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

   private static native void _3a8e22d32d9502808aef2223c46d7224();
}
