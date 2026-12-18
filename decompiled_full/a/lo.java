package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import native.Loader;

public enum lo {
   a,
   K,
   N;

   private static long b;
   private static Object[] c;
   private static String[] d;

   public static native lo m(Priority var0);

   public boolean r(lo param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/lo.b J
      // 03: ldc2_w 106221966694291
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -2072125579068897729
      // 0b: lload 2
      // 0c: invokedynamic ã (JJ)Ljava/lang/String; bsm=a/lo.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 4
      // 13: aload 1
      // 14: aload 4
      // 16: ifnull 2a
      // 19: ifnull 46
      // 1c: goto 29
      // 1f: ldc2_w -2072071461147010857
      // 22: lload 2
      // 23: invokedynamic ã (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/lo.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28: athrow
      // 29: aload 0
      // 2a: invokevirtual a/lo.ordinal ()I
      // 2d: aload 4
      // 2f: ifnull 54
      // 32: aload 1
      // 33: invokevirtual a/lo.ordinal ()I
      // 36: if_icmpge 57
      // 39: goto 46
      // 3c: ldc2_w -2072071461147010857
      // 3f: lload 2
      // 40: invokedynamic ã (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/lo.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45: athrow
      // 46: bipush 1
      // 47: goto 54
      // 4a: ldc2_w -2072071461147010857
      // 4d: lload 2
      // 4e: invokedynamic ã (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/lo.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 53: athrow
      // 54: goto 58
      // 57: bipush 0
      // 58: ireturn
      // try (8 -> 12): 13 java/lang/MatchException
      // try (18 -> 24): 25 java/lang/MatchException
      // try (21 -> 30): 31 java/lang/MatchException
   }

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      Loader.initClass(lo.class);
      _9fcb90ac42789b49c033a09602b69ab0();
   }

   private static native MatchException a(MatchException var0);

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

   private static native void _9fcb90ac42789b49c033a09602b69ab0();
}
