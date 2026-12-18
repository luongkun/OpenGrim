package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Objects;
import java.util.function.Predicate;
import java.util.function.Supplier;
import native.Loader;
import org.jspecify.annotations.Nullable;

public class t4 {
   private final Supplier<? extends CEs> W;
   private final Supplier<C0i> p;
   private static long a;
   private static long b;
   private static Object[] c;
   private static String[] d;

   public t4(Supplier<? extends CEs> var1, Supplier<C0i> var2) {
      this.W = Objects.requireNonNull(var1, null);
      this.p = Objects.requireNonNull(var2, null);
   }

   public boolean J(CNH param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/t4.a J
      // 03: ldc2_w 83789351983363
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 5735121859172978142
      // 0b: lload 2
      // 0c: invokedynamic ñ (JJ)[Ljava/lang/String; bsm=a/t4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 4
      // 13: aload 1
      // 14: aload 4
      // 16: ifnonnull 48
      // 19: ldc2_w 5736107604161203392
      // 1c: lload 2
      // 1d: invokedynamic K (JJ)La/CNH; bsm=a/t4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22: if_acmpeq 6f
      // 25: goto 32
      // 28: ldc2_w 5736171383563447999
      // 2b: lload 2
      // 2c: invokedynamic ñ (Ljava/lang/Object;JJ)La/Pl; bsm=a/t4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31: athrow
      // 32: aload 0
      // 33: getfield a/t4.W Ljava/util/function/Supplier;
      // 36: invokeinterface java/util/function/Supplier.get ()Ljava/lang/Object; 1
      // 3b: goto 48
      // 3e: ldc2_w 5736171383563447999
      // 41: lload 2
      // 42: invokedynamic ñ (Ljava/lang/Object;JJ)La/Pl; bsm=a/t4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47: athrow
      // 48: checkcast a/CEs
      // 4b: ldc2_w 5733574254001631201
      // 4e: lload 2
      // 4f: invokedynamic ñ (Ljava/lang/Object;JJ)La/Nt; bsm=a/t4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54: aload 1
      // 55: ldc2_w 5734697432363937262
      // 58: lload 2
      // 59: invokedynamic Ä (Ljava/lang/Object;Ljava/lang/Object;JJ)La/C0c; bsm=a/t4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e: ifnull 6f
      // 61: bipush 1
      // 62: goto 70
      // 65: ldc2_w 5736171383563447999
      // 68: lload 2
      // 69: invokedynamic ñ (Ljava/lang/Object;JJ)La/Pl; bsm=a/t4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6e: athrow
      // 6f: bipush 0
      // 70: ireturn
      // try (8 -> 15): 16 a/Pl
      // try (11 -> 23): 24 a/Pl
      // try (28 -> 39): 39 a/Pl
   }

   public native boolean V(CNH var1);

   public native int w(CNH var1);

   public native Ow h();

   public int J() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/t4.a J
      // 003: ldc2_w 107143874796292
      // 006: lxor
      // 007: lstore 1
      // 008: bipush 0
      // 009: istore 4
      // 00b: ldc2_w 977302796871274457
      // 00e: lload 1
      // 00f: invokedynamic ñ (JJ)[Ljava/lang/String; bsm=a/t4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 014: aload 0
      // 015: getfield a/t4.W Ljava/util/function/Supplier;
      // 018: invokeinterface java/util/function/Supplier.get ()Ljava/lang/Object; 1
      // 01d: checkcast a/CEs
      // 020: ldc2_w 977965639393416367
      // 023: lload 1
      // 024: invokedynamic Ä (Ljava/lang/Object;JJ)La/CJT; bsm=a/t4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 029: astore 5
      // 02b: bipush 0
      // 02c: istore 6
      // 02e: astore 3
      // 02f: iload 6
      // 031: getstatic a/t4.b J
      // 034: l2i
      // 035: if_icmpge 14c
      // 038: aload 5
      // 03a: iload 6
      // 03c: ldc2_w 979439594486565834
      // 03f: lload 1
      // 040: invokedynamic Ä (Ljava/lang/Object;IJJ)La/Pg; bsm=a/t4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 045: astore 7
      // 047: aload 0
      // 048: aload 7
      // 04a: invokevirtual a/t4.G (La/Pg;)Z
      // 04d: aload 3
      // 04e: ifnonnull 14e
      // 051: aload 3
      // 052: ifnonnull 091
      // 055: goto 062
      // 058: ldc2_w 981173654477352120
      // 05b: lload 1
      // 05c: invokedynamic ñ (Ljava/lang/Object;JJ)La/Pl; bsm=a/t4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 061: athrow
      // 062: ifne 083
      // 065: goto 072
      // 068: ldc2_w 981173654477352120
      // 06b: lload 1
      // 06c: invokedynamic ñ (Ljava/lang/Object;JJ)La/Pl; bsm=a/t4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 071: athrow
      // 072: aload 3
      // 073: ifnull 145
      // 076: goto 083
      // 079: ldc2_w 981173654477352120
      // 07c: lload 1
      // 07d: invokedynamic ñ (Ljava/lang/Object;JJ)La/Pl; bsm=a/t4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 082: athrow
      // 083: bipush 0
      // 084: goto 091
      // 087: ldc2_w 981173654477352120
      // 08a: lload 1
      // 08b: invokedynamic ñ (Ljava/lang/Object;JJ)La/Pl; bsm=a/t4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 090: athrow
      // 091: istore 8
      // 093: bipush 0
      // 094: istore 9
      // 096: iload 9
      // 098: iload 6
      // 09a: if_icmpge 0fe
      // 09d: aload 5
      // 09f: iload 9
      // 0a1: ldc2_w 979439594486565834
      // 0a4: lload 1
      // 0a5: invokedynamic Ä (Ljava/lang/Object;IJJ)La/Pg; bsm=a/t4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0aa: astore 10
      // 0ac: aload 3
      // 0ad: ifnonnull 0fa
      // 0b0: aload 3
      // 0b1: ifnonnull 12b
      // 0b4: goto 0c1
      // 0b7: ldc2_w 981173654477352120
      // 0ba: lload 1
      // 0bb: invokedynamic ñ (Ljava/lang/Object;JJ)La/Pl; bsm=a/t4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c0: athrow
      // 0c1: aload 10
      // 0c3: aload 7
      // 0c5: ldc2_w 978398481503977419
      // 0c8: lload 1
      // 0c9: invokedynamic Ä (Ljava/lang/Object;JJ)La/CNH; bsm=a/t4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ce: ldc2_w 979226656610641210
      // 0d1: lload 1
      // 0d2: invokedynamic Ä (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/t4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d7: ifeq 0f7
      // 0da: goto 0e7
      // 0dd: ldc2_w 981173654477352120
      // 0e0: lload 1
      // 0e1: invokedynamic ñ (Ljava/lang/Object;JJ)La/Pl; bsm=a/t4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e6: athrow
      // 0e7: iload 8
      // 0e9: aload 10
      // 0eb: ldc2_w 978164095075187081
      // 0ee: lload 1
      // 0ef: invokedynamic Ä (Ljava/lang/Object;JJ)I bsm=a/t4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f4: iadd
      // 0f5: istore 8
      // 0f7: iinc 9 1
      // 0fa: aload 3
      // 0fb: ifnull 096
      // 0fe: aload 0
      // 0ff: getfield a/t4.p Ljava/util/function/Supplier;
      // 102: invokeinterface java/util/function/Supplier.get ()Ljava/lang/Object; 1
      // 107: checkcast a/C0i
      // 10a: ldc2_w 977753872807951381
      // 10d: lload 1
      // 10e: invokedynamic Ä (Ljava/lang/Object;JJ)La/C00; bsm=a/t4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 113: aload 5
      // 115: aload 7
      // 117: ldc2_w 978398481503977419
      // 11a: lload 1
      // 11b: invokedynamic Ä (Ljava/lang/Object;JJ)La/CNH; bsm=a/t4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 120: ldc2_w 977526201091875466
      // 123: lload 1
      // 124: invokedynamic Ä (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/t4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 129: istore 9
      // 12b: iload 4
      // 12d: iload 9
      // 12f: iload 8
      // 131: isub
      // 132: i2l
      // 133: bipush 0
      // 134: aload 7
      // 136: ldc2_w 978164095075187081
      // 139: lload 1
      // 13a: invokedynamic Ä (Ljava/lang/Object;JJ)I bsm=a/t4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13f: invokestatic java/lang/Math.clamp (JII)I
      // 142: iadd
      // 143: istore 4
      // 145: iinc 6 1
      // 148: aload 3
      // 149: ifnull 02f
      // 14c: iload 4
      // 14e: ireturn
      // try (30 -> 37): 38 a/Pl
      // try (35 -> 43): 44 a/Pl
      // try (42 -> 50): 51 a/Pl
      // try (48 -> 56): 57 a/Pl
      // try (73 -> 77): 78 a/Pl
      // try (75 -> 91): 92 a/Pl
   }

   public native boolean G(Pg var1);

   private native boolean C(Object[] var1);

   private native boolean B(Object[] var1);

   private native boolean M(Object[] var1);

   public native @Nullable C01 E(Predicate<CNH> var1);

   private native boolean v(Object[] var1);

   private native int j(Object[] var1);

   static {
      Loader.initClass(t4.class);
      _9a9f8d7b4448dbc5597e36ae96b8d99f();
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

   private static native void _9a9f8d7b4448dbc5597e36ae96b8d99f();
}
