package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;
import native.Loader;

public class Tn {
   private static int v;
   private static int c;
   private static int V;
   private final Map<wX, cZ> Q = new HashMap<>();
   private int R;
   private static long a;
   private static long[] b;
   private static ConcurrentMap d;
   private static Map e;
   private static Object[] f;
   private static String[] g;

   native boolean Z(Object[] var1);

   native void o(Object[] var1);

   boolean t(Object[] param1) {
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
      // 0c: getstatic a/Tn.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: ldc2_w 6797073884240694550
      // 15: lload 2
      // 16: invokedynamic I (JJ)[Ljava/lang/String; bsm=a/Tn.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: aload 0
      // 1c: getfield a/Tn.Q Ljava/util/Map;
      // 1f: aload 1
      // 20: bipush 1
      // 21: aaload
      // 22: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 27: checkcast a/cZ
      // 2a: astore 6
      // 2c: astore 5
      // 2e: aload 6
      // 30: ifnull 64
      // 33: aload 0
      // 34: getfield a/Tn.R I
      // 37: aload 5
      // 39: ifnonnull 72
      // 3c: goto 49
      // 3f: ldc2_w 6797167373249002321
      // 42: lload 2
      // 43: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/Tn.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48: athrow
      // 49: aload 6
      // 4b: ldc2_w 6796939798106918167
      // 4e: lload 2
      // 4f: invokedynamic Ú (Ljava/lang/Object;JJ)I bsm=a/Tn.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54: if_icmplt 75
      // 57: goto 64
      // 5a: ldc2_w 6797167373249002321
      // 5d: lload 2
      // 5e: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/Tn.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 63: athrow
      // 64: bipush 1
      // 65: goto 72
      // 68: ldc2_w 6797167373249002321
      // 6b: lload 2
      // 6c: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/Tn.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 71: athrow
      // 72: goto 76
      // 75: bipush 0
      // 76: ireturn
      // try (24 -> 30): 31 a/Pl
      // try (26 -> 40): 41 a/Pl
      // try (35 -> 46): 47 a/Pl
   }

   native boolean u(Object[] var1);

   native void W(Object[] var1);

   static {
      Loader.initClass(Tn.class);
      _f6e1ea5583156aa63e6896a9732840fc();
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

   private static native void _f6e1ea5583156aa63e6896a9732840fc();
}
