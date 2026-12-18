package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import native.Loader;
import org.jspecify.annotations.Nullable;

public class fu {
   private static vQ k;
   private static vQ I;
   private final @Nullable WN b;
   private final String Z;
   private final @Nullable a_ Y;
   private final Le i;
   private @Nullable a_ O;
   private static long a;
   private static String c;
   private static Object[] d;
   private static String[] e;

   fu(@Nullable long param1, WN param3, ZE param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/fu.a J
      // 03: lload 1
      // 04: lxor
      // 05: lstore 1
      // 06: ldc2_w 1934159255733401084
      // 09: lload 1
      // 0a: invokedynamic U (JJ)[Ljava/lang/String; bsm=a/fu.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f: aload 0
      // 10: invokespecial java/lang/Object.<init> ()V
      // 13: astore 5
      // 15: aload 0
      // 16: aload 3
      // 17: aload 5
      // 19: ifnonnull 42
      // 1c: putfield a/fu.b La/WN;
      // 1f: aload 0
      // 20: aload 3
      // 21: ifnonnull 41
      // 24: goto 31
      // 27: ldc2_w 1933500570580083982
      // 2a: lload 1
      // 2b: invokedynamic U (Ljava/lang/Object;JJ)La/Pl; bsm=a/fu.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30: athrow
      // 31: getstatic a/fu.c Ljava/lang/String;
      // 34: goto 4b
      // 37: ldc2_w 1933500570580083982
      // 3a: lload 1
      // 3b: invokedynamic U (Ljava/lang/Object;JJ)La/Pl; bsm=a/fu.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40: athrow
      // 41: aload 3
      // 42: ldc2_w 1933768966648812914
      // 45: lload 1
      // 46: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=a/fu.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b: putfield a/fu.Z Ljava/lang/String;
      // 4e: aload 0
      // 4f: aload 3
      // 50: aload 5
      // 52: ifnonnull 74
      // 55: ifnonnull 73
      // 58: goto 65
      // 5b: ldc2_w 1933500570580083982
      // 5e: lload 1
      // 5f: invokedynamic U (Ljava/lang/Object;JJ)La/Pl; bsm=a/fu.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 64: athrow
      // 65: aconst_null
      // 66: goto 7d
      // 69: ldc2_w 1933500570580083982
      // 6c: lload 1
      // 6d: invokedynamic U (Ljava/lang/Object;JJ)La/Pl; bsm=a/fu.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 72: athrow
      // 73: aload 3
      // 74: ldc2_w 1933613317050740949
      // 77: lload 1
      // 78: invokedynamic n (Ljava/lang/Object;JJ)La/a_; bsm=a/fu.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7d: putfield a/fu.Y La/a_;
      // 80: aload 0
      // 81: aload 4
      // 83: fconst_0
      // 84: ldc2_w 1933257556358287361
      // 87: lload 1
      // 88: invokedynamic n (Ljava/lang/Object;FJJ)La/Le; bsm=a/fu.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8d: putfield a/fu.i La/Le;
      // 90: return
      // try (10 -> 18): 19 a/Pl
      // try (14 -> 25): 25 a/Pl
      // try (33 -> 39): 40 a/Pl
      // try (38 -> 46): 46 a/Pl
   }

   native @Nullable WN I(Object[] var1);

   native String l(Object[] var1);

   native float Y(Object[] var1);

   native @Nullable a_ f(Object[] var1);

   native void K(Object[] var1);

   static {
      Loader.initClass(fu.class);
      _40d4b3ca280eacb39074d672d93620b6();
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

   private static native void _40d4b3ca280eacb39074d672d93620b6();
}
