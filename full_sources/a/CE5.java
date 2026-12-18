package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentMap;
import native.Loader;
import org.jspecify.annotations.Nullable;

public class CE5 {
   private final Uj P;
   private final CN8<Void> y;
   final HO E;
   final LM<lY> I;
   private final CN8<aS> R;
   final LA j;
   final iG O;
   final LM<wr> v;
   private final CN8<LX> V;
   final LA d;
   final iG M;
   private final CN8<LX> h;
   private final Map<aS, LM<BQ>> L;
   private final Set<bq> X;
   private final Map<aS, String> Z;
   private @Nullable bq e;
   private boolean b;
   private static boolean r;
   private static long a;
   private static String c;
   private static long[] f;
   private static ConcurrentMap g;
   private static Map i;
   private static Object[] k;
   private static String[] l;

   public CE5(Uj param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/CE5.a J
      // 003: ldc2_w 781982193128
      // 006: lxor
      // 007: lstore 2
      // 008: aload 0
      // 009: invokespecial java/lang/Object.<init> ()V
      // 00c: ldc2_w -5822813583827582214
      // 00f: lload 2
      // 010: invokedynamic a (JJ)Z bsm=a/CE5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 015: aload 0
      // 016: new java/util/IdentityHashMap
      // 019: dup
      // 01a: invokespecial java/util/IdentityHashMap.<init> ()V
      // 01d: putfield a/CE5.L Ljava/util/Map;
      // 020: istore 4
      // 022: aload 0
      // 023: new java/util/IdentityHashMap
      // 026: dup
      // 027: invokespecial java/util/IdentityHashMap.<init> ()V
      // 02a: invokestatic java/util/Collections.newSetFromMap (Ljava/util/Map;)Ljava/util/Set;
      // 02d: putfield a/CE5.X Ljava/util/Set;
      // 030: aload 0
      // 031: new java/util/IdentityHashMap
      // 034: dup
      // 035: invokespecial java/util/IdentityHashMap.<init> ()V
      // 038: putfield a/CE5.Z Ljava/util/Map;
      // 03b: aload 0
      // 03c: aload 1
      // 03d: putfield a/CE5.P La/Uj;
      // 040: aload 0
      // 041: new a/CN8
      // 044: dup
      // 045: aload 1
      // 046: invokespecial a/CN8.<init> (La/Uj;)V
      // 049: putfield a/CE5.y La/CN8;
      // 04c: aload 0
      // 04d: aload 1
      // 04e: bipush 0
      // 04f: ldc2_w -5824113318125259136
      // 052: lload 2
      // 053: invokedynamic Ë (Ljava/lang/Object;ZJJ)La/HO; bsm=a/CE5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 058: putfield a/CE5.E La/HO;
      // 05b: aload 0
      // 05c: aload 1
      // 05d: ldc2_w -5822318614961191617
      // 060: lload 2
      // 061: invokedynamic g (JJ)I bsm=a/CE5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 066: ldc2_w -5821508638149178278
      // 069: lload 2
      // 06a: invokedynamic Ë (Ljava/lang/Object;IJJ)La/LM; bsm=a/CE5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06f: putfield a/CE5.I La/LM;
      // 072: aload 0
      // 073: new a/CN8
      // 076: dup
      // 077: aload 1
      // 078: invokespecial a/CN8.<init> (La/Uj;)V
      // 07b: putfield a/CE5.R La/CN8;
      // 07e: aload 0
      // 07f: aload 1
      // 080: sipush 5783
      // 083: ldc2_w 2388293968389834614
      // 086: lload 2
      // 087: lxor
      // 088: invokedynamic e (IJ)I bsm=a/CE5.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08d: ldc2_w -5823443423218542574
      // 090: lload 2
      // 091: invokedynamic Ë (Ljava/lang/Object;IJJ)La/LA; bsm=a/CE5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 096: putfield a/CE5.j La/LA;
      // 099: aload 0
      // 09a: new a/iG
      // 09d: dup
      // 09e: aload 1
      // 09f: invokespecial a/iG.<init> (La/Uj;)V
      // 0a2: putfield a/CE5.O La/iG;
      // 0a5: aload 0
      // 0a6: getfield a/CE5.O La/iG;
      // 0a9: getfield a/iG.C La/HO;
      // 0ac: bipush 1
      // 0ad: ldc2_w -5821127407040966151
      // 0b0: lload 2
      // 0b1: invokedynamic Ë (Ljava/lang/Object;ZJJ)V bsm=a/CE5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b6: aload 0
      // 0b7: aload 1
      // 0b8: ldc2_w -5824195750962093505
      // 0bb: lload 2
      // 0bc: invokedynamic g (JJ)I bsm=a/CE5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c1: ldc2_w -5821508638149178278
      // 0c4: lload 2
      // 0c5: invokedynamic Ë (Ljava/lang/Object;IJJ)La/LM; bsm=a/CE5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ca: putfield a/CE5.v La/LM;
      // 0cd: aload 0
      // 0ce: new a/CN8
      // 0d1: dup
      // 0d2: aload 1
      // 0d3: invokespecial a/CN8.<init> (La/Uj;)V
      // 0d6: putfield a/CE5.V La/CN8;
      // 0d9: aload 0
      // 0da: aload 1
      // 0db: sipush 16685
      // 0de: ldc2_w 3866901653750763718
      // 0e1: lload 2
      // 0e2: lxor
      // 0e3: invokedynamic e (IJ)I bsm=a/CE5.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e8: ldc2_w -5823443423218542574
      // 0eb: lload 2
      // 0ec: invokedynamic Ë (Ljava/lang/Object;IJJ)La/LA; bsm=a/CE5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f1: putfield a/CE5.d La/LA;
      // 0f4: aload 0
      // 0f5: new a/iG
      // 0f8: dup
      // 0f9: aload 1
      // 0fa: invokespecial a/iG.<init> (La/Uj;)V
      // 0fd: putfield a/CE5.M La/iG;
      // 100: aload 0
      // 101: getfield a/CE5.M La/iG;
      // 104: getfield a/iG.C La/HO;
      // 107: bipush 1
      // 108: ldc2_w -5821127407040966151
      // 10b: lload 2
      // 10c: invokedynamic Ë (Ljava/lang/Object;ZJJ)V bsm=a/CE5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 111: aload 0
      // 112: new a/CN8
      // 115: dup
      // 116: aload 1
      // 117: invokespecial a/CN8.<init> (La/Uj;)V
      // 11a: putfield a/CE5.h La/CN8;
      // 11d: iload 4
      // 11f: ifne 153
      // 122: ldc2_w -5823950363518837736
      // 125: lload 2
      // 126: invokedynamic a (JJ)Z bsm=a/CE5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12b: ifeq 149
      // 12e: goto 13b
      // 131: ldc2_w -5822792790171137309
      // 134: lload 2
      // 135: invokedynamic a (Ljava/lang/Object;JJ)La/Pl; bsm=a/CE5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13a: athrow
      // 13b: bipush 0
      // 13c: goto 14a
      // 13f: ldc2_w -5822792790171137309
      // 142: lload 2
      // 143: invokedynamic a (Ljava/lang/Object;JJ)La/Pl; bsm=a/CE5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 148: athrow
      // 149: bipush 1
      // 14a: ldc2_w -5821281400629853858
      // 14d: lload 2
      // 14e: invokedynamic a (ZJJ)V bsm=a/CE5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 153: return
      // try (15 -> 132): 133 a/Pl
      // try (128 -> 139): 139 a/Pl
   }

   public native void a(bq var1);

   public native void l();

   public void M() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/CE5.a J
      // 03: ldc2_w 97977787737503
      // 06: lxor
      // 07: lstore 1
      // 08: lload 1
      // 09: dup2
      // 0a: ldc2_w 78977077653932
      // 0d: lxor
      // 0e: lstore 3
      // 0f: dup2
      // 10: ldc2_w 57625525991258
      // 13: lxor
      // 14: lstore 5
      // 16: pop2
      // 17: ldc2_w 2251987811499697786
      // 1a: lload 1
      // 1b: invokedynamic a (JJ)Z bsm=a/CE5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20: istore 7
      // 22: aload 0
      // 23: iload 7
      // 25: ifne 6c
      // 28: getfield a/CE5.b Z
      // 2b: ifeq 7e
      // 2e: goto 3b
      // 31: ldc2_w 2253507788629768852
      // 34: lload 1
      // 35: invokedynamic a (Ljava/lang/Object;JJ)La/Pl; bsm=a/CE5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a: athrow
      // 3b: aload 0
      // 3c: sipush 24293
      // 3f: ldc2_w 8946548014696497001
      // 42: lload 1
      // 43: lxor
      // 44: invokedynamic e (IJ)I bsm=a/CE5.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49: putfield a/CE5.b Z
      // 4c: aload 0
      // 4d: lload 3
      // 4e: bipush 1
      // 4f: anewarray 4
      // 52: dup_x2
      // 53: dup_x2
      // 54: pop
      // 55: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 58: bipush 0
      // 59: swap
      // 5a: aastore
      // 5b: invokevirtual a/CE5.O ([Ljava/lang/Object;)V
      // 5e: aload 0
      // 5f: goto 6c
      // 62: ldc2_w 2253507788629768852
      // 65: lload 1
      // 66: invokedynamic a (Ljava/lang/Object;JJ)La/Pl; bsm=a/CE5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6b: athrow
      // 6c: lload 5
      // 6e: bipush 1
      // 6f: anewarray 4
      // 72: dup_x2
      // 73: dup_x2
      // 74: pop
      // 75: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 78: bipush 0
      // 79: swap
      // 7a: aastore
      // 7b: invokevirtual a/CE5.L ([Ljava/lang/Object;)V
      // 7e: return
      // try (18 -> 23): 24 a/Pl
      // try (21 -> 48): 49 a/Pl
   }

   native LM g(Object[] var1);

   native LM v(Object[] var1);

   native LM S(Object[] var1);

   native LM y(Object[] var1);

   native void I(Object[] var1);

   native void W(Object[] var1);

   native void Q(Object[] var1);

   native void r(Object[] var1);

   native void z(Object[] var1);

   native void N(Object[] var1);

   native void X(Object[] var1);

   native void o(Object[] var1);

   native void k(Object[] var1);

   native void R(Object[] var1);

   native void u(Object[] var1);

   native void G(Object[] var1);

   native void s(Object[] var1);

   native void t(Object[] var1);

   native void U(Object[] var1);

   native void Z(Object[] var1);

   native void E(Object[] var1);

   private native void m(Object[] var1);

   private native void T(Object[] var1);

   private native void C(Object @Nullable [] var1);

   private native void O(Object[] var1);

   private native void L(Object[] var1);

   private native lY O(Object[] var1);

   public static native void c(boolean var0);

   public static native boolean b();

   public static boolean q() {
      boolean var0 = b();
      return !var0;
   }

   static {
      Loader.initClass(CE5.class);
      _bf28ab60ab6a90c59afa2e89d1a65a90();
   }

   private static native Pl a(Pl var0);

   private static native String a(byte[] var0);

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

   private static native void _bf28ab60ab6a90c59afa2e89d1a65a90();
}
