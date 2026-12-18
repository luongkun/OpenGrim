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

public class CP8 {
   private static long a;
   private static String[] b;
   private static ConcurrentMap c;
   private static Map d;
   private static long e;
   private static Object[] f;
   private static String[] g;

   public static String N(rE param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/CP8.a J
      // 03: ldc2_w 139846437759861
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -2889334026630665245
      // 0b: lload 1
      // 0c: invokedynamic à (JJ)[La/AY; bsm=a/CP8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: aload 0
      // 13: aload 3
      // 14: ifnonnull 49
      // 17: ldc2_w -2889133366401069157
      // 1a: lload 1
      // 1b: invokedynamic A (Ljava/lang/Object;JJ)Z bsm=a/CP8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20: ifeq 48
      // 23: goto 30
      // 26: ldc2_w -2889617531048268513
      // 29: lload 1
      // 2a: invokedynamic à (Ljava/lang/Object;JJ)La/Pl; bsm=a/CP8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f: athrow
      // 30: sipush 5881
      // 33: ldc2_w 5831115827005355174
      // 36: lload 1
      // 37: lxor
      // 38: invokedynamic s (IJ)Ljava/lang/String; bsm=a/CP8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d: areturn
      // 3e: ldc2_w -2889617531048268513
      // 41: lload 1
      // 42: invokedynamic à (Ljava/lang/Object;JJ)La/Pl; bsm=a/CP8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47: athrow
      // 48: aload 0
      // 49: ldc2_w -2890081280582205540
      // 4c: lload 1
      // 4d: invokedynamic A (Ljava/lang/Object;JJ)I bsm=a/CP8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 52: i2f
      // 53: ldc2_w -2889346993660139385
      // 56: lload 1
      // 57: invokedynamic à (JJ)F bsm=a/CP8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c: fdiv
      // 5d: f2i
      // 5e: istore 4
      // 60: sipush 20847
      // 63: iload 4
      // 65: getstatic a/CP8.e J
      // 68: l2i
      // 69: idiv
      // 6a: istore 5
      // 6c: ldc2_w 7786503237735854897
      // 6f: lload 1
      // 70: lxor
      // 71: invokedynamic s (IJ)Ljava/lang/String; bsm=a/CP8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 76: bipush 1
      // 77: anewarray 4
      // 7a: dup
      // 7b: bipush 0
      // 7c: iload 4
      // 7e: getstatic a/CP8.e J
      // 81: l2i
      // 82: irem
      // 83: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 86: aastore
      // 87: invokestatic java/lang/String.format (Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;
      // 8a: astore 6
      // 8c: iload 5
      // 8e: aload 6
      // 90: invokedynamic makeConcatWithConstants (ILjava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001:\u0001" ]
      // 95: areturn
      // try (8 -> 15): 16 a/Pl
      // try (11 -> 26): 26 a/Pl
   }

   public static native boolean h(Pg var0, CN2 var1);

   public static native boolean r(Pg var0);

   static {
      Loader.initClass(CP8.class);
      _fe2d35f771ef063db62d9239bf1ad944();
   }

   private static native Pl a(Pl var0);

   private static native String a(byte[] var0);

   private static native String a(int var0, long var1);

   private static native String a(int var0, long var1, String var3, int var4, long var5);

   private static native Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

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

   private static native void _fe2d35f771ef063db62d9239bf1ad944();
}
