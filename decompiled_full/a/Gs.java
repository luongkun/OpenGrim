package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;
import native.Loader;
import org.jspecify.annotations.Nullable;

public class Gs {
   private final int l;
   private final v4 P;
   private final k7 k;
   private final String D;
   private boolean h;
   private int H;
   private static int s;
   private static long a;
   private static String[] b;
   private static ConcurrentMap c;
   private static Map d;
   private static long[] e;
   private static ConcurrentMap f;
   private static Map g;
   private static Object[] i;
   private static String[] j;

   Gs(int var1, v4 var2, k7 var3) {
      this.l = var1;
      this.P = var2;
      this.k = var3;
      this.D = i(var3.Qi());
   }

   public static native @Nullable String i(@Nullable AY var0);

   public native int l();

   native v4 P(Object[] var1);

   native k7 n(Object[] var1);

   public native CharSequence s();

   public native String f();

   native int Y(Object[] var1);

   native boolean Z(Object[] var1);

   public native String d();

   public native String s();

   native float I(Object[] var1);

   native float x(Object[] var1);

   float H(Object[] param1) {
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
      // 0c: getstatic a/Gs.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: ldc2_w -8167652537693749976
      // 15: lload 2
      // 16: invokedynamic ú (JJ)I bsm=a/Gs.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: aload 0
      // 1c: getfield a/Gs.k La/k7;
      // 1f: invokevirtual a/k7.Qi ()La/AY;
      // 22: astore 5
      // 24: bipush 0
      // 25: istore 6
      // 27: istore 4
      // 29: aload 5
      // 2b: iload 4
      // 2d: ifne 69
      // 30: iload 6
      // 32: invokedynamic typeSwitch (La/AY;I)I bsm=java/lang/runtime/SwitchBootstraps.typeSwitch (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ a/bN, a/bJ ]
      // 37: tableswitch 92 -1 1 92 35 70
      // 50: ldc2_w -8166620810583876358
      // 53: lload 2
      // 54: invokedynamic ú (Ljava/lang/Object;JJ)La/Pl; bsm=a/Gs.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 59: athrow
      // 5a: aload 5
      // 5c: goto 69
      // 5f: ldc2_w -8166620810583876358
      // 62: lload 2
      // 63: invokedynamic ú (Ljava/lang/Object;JJ)La/Pl; bsm=a/Gs.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 68: athrow
      // 69: checkcast a/bN
      // 6c: astore 7
      // 6e: aload 7
      // 70: ldc2_w -8166337694754604201
      // 73: lload 2
      // 74: invokedynamic â (Ljava/lang/Object;JJ)D bsm=a/Gs.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 79: d2f
      // 7a: goto 94
      // 7d: aload 5
      // 7f: checkcast a/bJ
      // 82: astore 8
      // 84: aload 8
      // 86: ldc2_w -8168031278206709041
      // 89: lload 2
      // 8a: invokedynamic â (Ljava/lang/Object;JJ)D bsm=a/Gs.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8f: d2f
      // 90: goto 94
      // 93: fconst_0
      // 94: freturn
      // try (22 -> 28): 28 a/Pl
      // try (25 -> 33): 34 a/Pl
   }

   public native String i();

   public native String c();

   public native String n();

   native boolean h(Object[] var1);

   native boolean x(Object[] var1);

   native boolean V(Object[] var1);

   native boolean d(Object[] var1);

   native boolean c(Object[] var1);

   public native boolean O();

   public native float e();

   native float Q(Object[] var1);

   native float n(Object[] var1);

   native int m(Object[] var1);

   native List X(Object[] var1);

   native boolean A(Object[] var1);

   public native CharSequence v();

   public native void N(fS var1);

   native void Y(Object[] var1);

   native void v(Object[] var1);

   native void X(Object[] var1);

   native void o(Object[] var1);

   native void U(Object[] var1);

   public native void L(boolean var1);

   public native void i(float var1);

   native void i(Object[] var1);

   native void c(Object[] var1);

   native void P(Object[] var1);

   private @Nullable cS H(Object[] param1) {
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
      // 0c: getstatic a/Gs.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: ldc2_w -7656783601778940365
      // 15: lload 2
      // 16: invokedynamic ú (JJ)I bsm=a/Gs.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: aload 0
      // 1c: getfield a/Gs.P La/v4;
      // 1f: astore 6
      // 21: istore 4
      // 23: aload 6
      // 25: iload 4
      // 27: ifne 4c
      // 2a: instanceof a/vB
      // 2d: ifeq 59
      // 30: goto 3d
      // 33: ldc2_w -7660239171674847263
      // 36: lload 2
      // 37: invokedynamic ú (Ljava/lang/Object;JJ)La/Pl; bsm=a/Gs.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c: athrow
      // 3d: aload 6
      // 3f: goto 4c
      // 42: ldc2_w -7660239171674847263
      // 45: lload 2
      // 46: invokedynamic ú (Ljava/lang/Object;JJ)La/Pl; bsm=a/Gs.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b: athrow
      // 4c: checkcast a/vB
      // 4f: astore 5
      // 51: aload 5
      // 53: invokevirtual a/vB.b ()La/cS;
      // 56: goto 5a
      // 59: aconst_null
      // 5a: areturn
      // try (19 -> 24): 25 a/Pl
      // try (22 -> 30): 31 a/Pl
   }

   public static void q(int var0) {
      s = var0;
   }

   public static int C() {
      return s;
   }

   public static int J() {
      int var0 = C();
      return var0 == 0 ? 17 : 0;
   }

   static {
      Loader.initClass(Gs.class);
      _dfd8996b3475ab47ce331f24e49788a0();
   }

   private static native Pl a(Pl var0);

   private static native String a(byte[] var0);

   private static native String a(int var0, long var1);

   private static native String a(int var0, long var1, String var3, int var4, long var5);

   private static native Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite a(Lookup var0, String var1, MethodType var2);

   private static native int b(int var0, long var1);

   private static native int a(int var0, long var1, int var3, int var4, long var5);

   private static native int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite b(Lookup var0, String var1, MethodType var2);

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

   private static native CallSite c(Lookup var0, String var1, MethodType var2);

   private static native void _dfd8996b3475ab47ce331f24e49788a0();
}
