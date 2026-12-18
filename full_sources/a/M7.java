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

public class M7 {
   private final oN k;
   private final List<UI<?>> T;
   private @Nullable gp w;
   private boolean Y;
   private static long a;
   private static String b;
   private static long[] c;
   private static ConcurrentMap d;
   private static Map e;
   private static Object[] f;
   private static String[] g;

   public M7(oN var1) {
      this.k = var1;
      this.T = m();
   }

   public static native List<UI<?>> m();

   public native @Nullable gp U();

   public native List<UI<?>> T();

   public <T extends UI<?>> @Nullable T l(Class<T> param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/M7.a J
      // 03: ldc2_w 47919265313979
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -6971375985017914519
      // 0b: lload 2
      // 0c: invokedynamic ã (JJ)[Ljava/lang/String; bsm=a/M7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 0
      // 12: getfield a/M7.T Ljava/util/List;
      // 15: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 1a: astore 5
      // 1c: astore 4
      // 1e: aload 5
      // 20: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 25: ifeq 6b
      // 28: aload 5
      // 2a: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 2f: checkcast a/UI
      // 32: astore 6
      // 34: aload 1
      // 35: aload 4
      // 37: ifnull 62
      // 3a: aload 6
      // 3c: invokevirtual java/lang/Class.isInstance (Ljava/lang/Object;)Z
      // 3f: ifeq 66
      // 42: goto 4f
      // 45: ldc2_w -6969882704413376279
      // 48: lload 2
      // 49: invokedynamic ã (Ljava/lang/Object;JJ)La/Pl; bsm=a/M7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e: athrow
      // 4f: aload 1
      // 50: aload 6
      // 52: invokevirtual java/lang/Class.cast (Ljava/lang/Object;)Ljava/lang/Object;
      // 55: goto 62
      // 58: ldc2_w -6969882704413376279
      // 5b: lload 2
      // 5c: invokedynamic ã (Ljava/lang/Object;JJ)La/Pl; bsm=a/M7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 61: athrow
      // 62: checkcast a/UI
      // 65: areturn
      // 66: aload 4
      // 68: ifnonnull 1e
      // 6b: aconst_null
      // 6c: areturn
      // try (19 -> 25): 26 a/Pl
      // try (22 -> 33): 34 a/Pl
   }

   public native void a();

   private void L(long param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/M7.a J
      // 03: lload 1
      // 04: lxor
      // 05: lstore 1
      // 06: lload 1
      // 07: dup2
      // 08: ldc2_w 42565020585484
      // 0b: lxor
      // 0c: lstore 3
      // 0d: pop2
      // 0e: ldc2_w 7368368565091074664
      // 11: lload 1
      // 12: invokedynamic ã (JJ)[Ljava/lang/String; bsm=a/M7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17: getstatic a/an.L La/mx;
      // 1a: invokeinterface a/mx.B ()La/z1; 1
      // 1f: astore 6
      // 21: astore 5
      // 23: invokestatic a/ia.N ()La/ia;
      // 26: invokeinterface a/ia.g ()La/eq; 1
      // 2b: invokeinterface a/eq.P ()La/CT; 1
      // 30: getstatic a/CT.n La/CT;
      // 33: if_acmpne 44
      // 36: bipush 1
      // 37: goto 45
      // 3a: ldc2_w 7369866781150984680
      // 3d: lload 1
      // 3e: invokedynamic ã (Ljava/lang/Object;JJ)La/Pl; bsm=a/M7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43: athrow
      // 44: bipush 0
      // 45: istore 7
      // 47: aload 0
      // 48: getfield a/M7.w La/gp;
      // 4b: astore 8
      // 4d: iload 7
      // 4f: ifne 7b
      // 52: aload 8
      // 54: aload 5
      // 56: ifnull 78
      // 59: goto 66
      // 5c: ldc2_w 7369866781150984680
      // 5f: lload 1
      // 60: invokedynamic ã (Ljava/lang/Object;JJ)La/Pl; bsm=a/M7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 65: athrow
      // 66: ifnull 7b
      // 69: goto 76
      // 6c: ldc2_w 7369866781150984680
      // 6f: lload 1
      // 70: invokedynamic ã (Ljava/lang/Object;JJ)La/Pl; bsm=a/M7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 75: athrow
      // 76: aload 8
      // 78: invokevirtual a/gp.p ()V
      // 7b: aload 0
      // 7c: getfield a/M7.T Ljava/util/List;
      // 7f: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 84: astore 9
      // 86: aload 9
      // 88: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 8d: ifeq c5
      // 90: aload 9
      // 92: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 97: checkcast a/UI
      // 9a: astore 10
      // 9c: aload 5
      // 9e: aload 10
      // a0: aload 6
      // a2: iload 7
      // a4: lload 3
      // a5: bipush 3
      // a6: anewarray 4
      // a9: dup_x2
      // aa: dup_x2
      // ab: pop
      // ac: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // af: bipush 2
      // b0: swap
      // b1: aastore
      // b2: dup_x1
      // b3: swap
      // b4: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // b7: bipush 1
      // b8: swap
      // b9: aastore
      // ba: dup_x1
      // bb: swap
      // bc: bipush 0
      // bd: swap
      // be: aastore
      // bf: invokevirtual a/UI.p ([Ljava/lang/Object;)V
      // c2: ifnonnull 86
      // c5: return
      // try (17 -> 24): 24 a/Pl
      // try (33 -> 38): 39 a/Pl
      // try (35 -> 44): 45 a/Pl
   }

   @EventHandler
   public void s(Y5 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/M7.a J
      // 003: ldc2_w 34393844640330
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w 59094550907918
      // 00d: lxor
      // 00e: lstore 4
      // 010: pop2
      // 011: ldc2_w -9101345313083595368
      // 014: lload 2
      // 015: invokedynamic ã (JJ)[Ljava/lang/String; bsm=a/M7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01a: astore 6
      // 01c: aload 0
      // 01d: getfield a/M7.Y Z
      // 020: ifne 114
      // 023: getstatic a/an.L La/mx;
      // 026: invokeinterface a/mx.B ()La/z1; 1
      // 02b: ifnonnull 046
      // 02e: goto 03b
      // 031: ldc2_w -9099747032341389800
      // 034: lload 2
      // 035: invokedynamic ã (Ljava/lang/Object;JJ)La/Pl; bsm=a/M7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03a: athrow
      // 03b: return
      // 03c: ldc2_w -9099747032341389800
      // 03f: lload 2
      // 040: invokedynamic ã (Ljava/lang/Object;JJ)La/Pl; bsm=a/M7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 045: athrow
      // 046: aload 0
      // 047: getfield a/M7.T Ljava/util/List;
      // 04a: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 04f: astore 7
      // 051: aload 7
      // 053: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 058: ifeq 090
      // 05b: aload 7
      // 05d: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 062: checkcast a/UI
      // 065: astore 8
      // 067: aload 6
      // 069: ifnull 114
      // 06c: aload 8
      // 06e: aload 0
      // 06f: getfield a/M7.k La/oN;
      // 072: bipush 1
      // 073: anewarray 4
      // 076: dup_x1
      // 077: swap
      // 078: bipush 0
      // 079: swap
      // 07a: aastore
      // 07b: invokevirtual a/UI.t ([Ljava/lang/Object;)V
      // 07e: aload 6
      // 080: ifnonnull 051
      // 083: goto 090
      // 086: ldc2_w -9099747032341389800
      // 089: lload 2
      // 08a: invokedynamic ã (Ljava/lang/Object;JJ)La/Pl; bsm=a/M7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08f: athrow
      // 090: new a/gp
      // 093: dup
      // 094: aload 0
      // 095: getfield a/M7.k La/oN;
      // 098: invokevirtual a/oN.q ()La/Pe;
      // 09b: invokevirtual a/Pe.e ()La/Uj;
      // 09e: invokevirtual a/Uj.M ()La/Uj;
      // 0a1: aload 0
      // 0a2: getfield a/M7.T Ljava/util/List;
      // 0a5: aload 0
      // 0a6: getfield a/M7.k La/oN;
      // 0a9: invokevirtual a/oN.J ()La/qk;
      // 0ac: invokedynamic accept ()Ljava/util/function/Consumer; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)V, a/sm.o (La/N9;)V, (La/N9;)V ]
      // 0b1: invokespecial a/gp.<init> (La/Uj;Ljava/util/List;La/qk;Ljava/util/function/Consumer;)V
      // 0b4: astore 7
      // 0b6: invokestatic a/_P.U ()La/Fv;
      // 0b9: aload 0
      // 0ba: getfield a/M7.k La/oN;
      // 0bd: invokevirtual a/oN.q ()La/Pe;
      // 0c0: getstatic a/M7.b Ljava/lang/String;
      // 0c3: aload 0
      // 0c4: getfield a/M7.k La/oN;
      // 0c7: invokevirtual a/oN.J ()La/qk;
      // 0ca: aload 7
      // 0cc: invokevirtual a/Fv.t (La/Pe;Ljava/lang/String;La/OB;Ljava/lang/Object;)La/O;
      // 0cf: pop
      // 0d0: aload 0
      // 0d1: getfield a/M7.k La/oN;
      // 0d4: invokevirtual a/oN.J ()La/qk;
      // 0d7: aload 7
      // 0d9: invokevirtual a/qk.P (La/e3;)V
      // 0dc: aload 0
      // 0dd: getfield a/M7.k La/oN;
      // 0e0: aload 7
      // 0e2: dup
      // 0e3: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 0e6: pop
      // 0e7: invokedynamic getAsBoolean (La/gp;)Ljava/util/function/BooleanSupplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Z, a/gp.d ()Z, ()Z ]
      // 0ec: invokevirtual a/oN.u (Ljava/util/function/BooleanSupplier;)V
      // 0ef: aload 0
      // 0f0: aload 7
      // 0f2: putfield a/M7.w La/gp;
      // 0f5: aload 0
      // 0f6: sipush 14932
      // 0f9: ldc2_w 2513357295391934741
      // 0fc: lload 2
      // 0fd: lxor
      // 0fe: invokedynamic l (IJ)I bsm=a/M7.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 103: putfield a/M7.Y Z
      // 106: invokestatic a/_P.M ()La/gF;
      // 109: aload 0
      // 10a: lload 4
      // 10c: invokedynamic run (La/M7;J)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, a/M7.L (J)V, ()V ]
      // 111: invokevirtual a/gF.Z (Ljava/lang/Runnable;)V
      // 114: return
      // try (14 -> 20): 21 a/Pl
      // try (17 -> 26): 26 a/Pl
      // try (41 -> 56): 57 a/Pl
   }

   static {
      Loader.initClass(M7.class);
      _839f781114de7fe34ea3b114e8874715();
   }

   private static native Pl a(Pl var0);

   private static native String a(byte[] var0);

   private static native int a(int var0, long var1);

   private static native int a(int var0, long var1, int var3, int var4, long var5);

   private static native int a(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite a(Lookup var0, String var1, MethodType var2);

   private static native int a(long var0, long var2);

   private static native void b();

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

   private static native void _839f781114de7fe34ea3b114e8874715();
}
