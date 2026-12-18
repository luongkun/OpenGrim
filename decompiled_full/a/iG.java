package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;
import java.util.function.Consumer;
import java.util.function.Supplier;
import native.Loader;
import org.jspecify.annotations.Nullable;

public class iG {
   private final Uj n;
   public final LM<gZ> S;
   final LM<gZ> Z;
   private final LM<gZ> G;
   private final LM<mB> v;
   final Lu A;
   final Lu F;
   public final rv c;
   public final SW O;
   public final HO R;
   private int W;
   final ta d;
   final Lu a;
   final LA f;
   public final HO C;
   public final HO Y;
   final CPY P;
   private @Nullable Qc X;
   private final List<gZ> T;
   private final Map<gZ, List<gZ>> e;
   private final Map<gZ, List<gZ>> I;
   private final List<gZ> i;
   private List<CharSequence> t;
   private Supplier<List<k7>> z;
   private @Nullable Consumer<AY> w;
   private int b;
   private int x;
   private int E;
   private @Nullable gZ J;
   private static AY[] N;
   private static long g;
   private static String[] h;
   private static ConcurrentMap j;
   private static Map k;
   private static long[] l;
   private static ConcurrentMap m;
   private static Map o;
   private static long p;
   private static Object[] q;
   private static String[] r;

   public iG(Uj param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/iG.g J
      // 003: ldc2_w 119941350781605
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w 96776258827700
      // 00d: lxor
      // 00e: lstore 4
      // 010: dup2
      // 011: ldc2_w 3268122700090
      // 014: lxor
      // 015: lstore 6
      // 017: dup2
      // 018: ldc2_w 38416102871783
      // 01b: lxor
      // 01c: lstore 8
      // 01e: dup2
      // 01f: ldc2_w 107499771159855
      // 022: lxor
      // 023: lstore 10
      // 025: dup2
      // 026: ldc2_w 94130756661257
      // 029: lxor
      // 02a: lstore 12
      // 02c: pop2
      // 02d: aload 0
      // 02e: invokespecial java/lang/Object.<init> ()V
      // 031: aload 0
      // 032: new java/util/ArrayList
      // 035: dup
      // 036: invokespecial java/util/ArrayList.<init> ()V
      // 039: putfield a/iG.T Ljava/util/List;
      // 03c: aload 0
      // 03d: new java/util/IdentityHashMap
      // 040: dup
      // 041: invokespecial java/util/IdentityHashMap.<init> ()V
      // 044: putfield a/iG.e Ljava/util/Map;
      // 047: aload 0
      // 048: new java/util/IdentityHashMap
      // 04b: dup
      // 04c: invokespecial java/util/IdentityHashMap.<init> ()V
      // 04f: putfield a/iG.I Ljava/util/Map;
      // 052: aload 0
      // 053: new java/util/ArrayList
      // 056: dup
      // 057: invokespecial java/util/ArrayList.<init> ()V
      // 05a: putfield a/iG.i Ljava/util/List;
      // 05d: aload 0
      // 05e: invokestatic java/util/List.of ()Ljava/util/List;
      // 061: putfield a/iG.t Ljava/util/List;
      // 064: aload 0
      // 065: aload 0
      // 066: lload 4
      // 068: invokedynamic get (La/iG;J)Ljava/util/function/Supplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, a/iG.M (J)Ljava/util/List;, ()Ljava/util/List; ]
      // 06d: putfield a/iG.z Ljava/util/function/Supplier;
      // 070: aload 0
      // 071: aload 1
      // 072: putfield a/iG.n La/Uj;
      // 075: aload 0
      // 076: aload 1
      // 077: sipush 20917
      // 07a: ldc2_w 7355793815633548821
      // 07d: lload 2
      // 07e: lxor
      // 07f: invokedynamic y (IJ)I bsm=a/iG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 084: ldc2_w -3496915334215262290
      // 087: lload 2
      // 088: invokedynamic Ð (Ljava/lang/Object;IJJ)La/LM; bsm=a/iG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08d: putfield a/iG.S La/LM;
      // 090: aload 0
      // 091: aload 1
      // 092: sipush 19855
      // 095: ldc2_w 2309127631501642286
      // 098: lload 2
      // 099: lxor
      // 09a: invokedynamic y (IJ)I bsm=a/iG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09f: ldc2_w -3496915334215262290
      // 0a2: lload 2
      // 0a3: invokedynamic Ð (Ljava/lang/Object;IJJ)La/LM; bsm=a/iG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a8: putfield a/iG.Z La/LM;
      // 0ab: aload 0
      // 0ac: aload 1
      // 0ad: bipush 1
      // 0ae: ldc2_w -3496915334215262290
      // 0b1: lload 2
      // 0b2: invokedynamic Ð (Ljava/lang/Object;IJJ)La/LM; bsm=a/iG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b7: putfield a/iG.G La/LM;
      // 0ba: aload 0
      // 0bb: aload 1
      // 0bc: bipush 1
      // 0bd: ldc2_w -3496915334215262290
      // 0c0: lload 2
      // 0c1: invokedynamic Ð (Ljava/lang/Object;IJJ)La/LM; bsm=a/iG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c6: putfield a/iG.v La/LM;
      // 0c9: ldc2_w -3502101572309357506
      // 0cc: lload 2
      // 0cd: invokedynamic þ (JJ)[La/AY; bsm=a/iG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d2: aload 0
      // 0d3: aload 1
      // 0d4: bipush 0
      // 0d5: ldc2_w -3501964345194081783
      // 0d8: lload 2
      // 0d9: invokedynamic Ð (Ljava/lang/Object;IJJ)La/Lu; bsm=a/iG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0de: putfield a/iG.A La/Lu;
      // 0e1: aload 0
      // 0e2: aload 1
      // 0e3: bipush 0
      // 0e4: ldc2_w -3501964345194081783
      // 0e7: lload 2
      // 0e8: invokedynamic Ð (Ljava/lang/Object;IJJ)La/Lu; bsm=a/iG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ed: putfield a/iG.F La/Lu;
      // 0f0: aload 0
      // 0f1: new a/rv
      // 0f4: dup
      // 0f5: aload 1
      // 0f6: ldc2_w -3495949177324495309
      // 0f9: lload 2
      // 0fa: invokedynamic þ (JJ)La/Oz; bsm=a/iG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ff: aload 0
      // 100: invokedynamic run (La/iG;)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, a/iG.Y ()V, ()V ]
      // 105: invokespecial a/rv.<init> (La/Uj;La/Oz;Ljava/lang/Runnable;)V
      // 108: putfield a/iG.c La/rv;
      // 10b: aload 0
      // 10c: new a/SW
      // 10f: dup
      // 110: aload 1
      // 111: ldc2_w -3495949177324495309
      // 114: lload 2
      // 115: invokedynamic þ (JJ)La/Oz; bsm=a/iG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11a: aload 0
      // 11b: lload 8
      // 11d: invokedynamic accept (La/iG;J)Ljava/util/function/Consumer; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)V, a/iG.z (JLa/od;)V, (La/od;)V ]
      // 122: invokespecial a/SW.<init> (La/Uj;La/Oz;Ljava/util/function/Consumer;)V
      // 125: putfield a/iG.O La/SW;
      // 128: aload 0
      // 129: aload 1
      // 12a: bipush 0
      // 12b: ldc2_w -3503742291994044472
      // 12e: lload 2
      // 12f: invokedynamic Ð (Ljava/lang/Object;ZJJ)La/HO; bsm=a/iG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 134: putfield a/iG.R La/HO;
      // 137: aload 0
      // 138: new a/ta
      // 13b: dup
      // 13c: aload 1
      // 13d: aload 0
      // 13e: invokedynamic get (La/iG;)Ljava/util/function/Supplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, a/iG.lambda$new$0 ()Ljava/util/List;, ()Ljava/util/List; ]
      // 143: invokespecial a/ta.<init> (La/Uj;Ljava/util/function/Supplier;)V
      // 146: putfield a/iG.d La/ta;
      // 149: aload 0
      // 14a: aload 1
      // 14b: bipush 0
      // 14c: ldc2_w -3501964345194081783
      // 14f: lload 2
      // 150: invokedynamic Ð (Ljava/lang/Object;IJJ)La/Lu; bsm=a/iG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 155: putfield a/iG.a La/Lu;
      // 158: aload 0
      // 159: aload 1
      // 15a: sipush 29383
      // 15d: ldc2_w 6996081296759879011
      // 160: lload 2
      // 161: lxor
      // 162: invokedynamic y (IJ)I bsm=a/iG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 167: ldc2_w -3502358583493714364
      // 16a: lload 2
      // 16b: invokedynamic Ð (Ljava/lang/Object;IJJ)La/LA; bsm=a/iG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 170: putfield a/iG.f La/LA;
      // 173: aload 0
      // 174: aload 1
      // 175: bipush 0
      // 176: ldc2_w -3503742291994044472
      // 179: lload 2
      // 17a: invokedynamic Ð (Ljava/lang/Object;ZJJ)La/HO; bsm=a/iG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17f: putfield a/iG.C La/HO;
      // 182: aload 0
      // 183: aload 1
      // 184: bipush 0
      // 185: ldc2_w -3503742291994044472
      // 188: lload 2
      // 189: invokedynamic Ð (Ljava/lang/Object;ZJJ)La/HO; bsm=a/iG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18e: putfield a/iG.Y La/HO;
      // 191: aload 0
      // 192: new a/CPY
      // 195: dup
      // 196: aload 1
      // 197: aload 0
      // 198: getfield a/iG.a La/Lu;
      // 19b: aload 0
      // 19c: invokedynamic run (La/iG;)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, a/iG.Y ()V, ()V ]
      // 1a1: lload 6
      // 1a3: dup2_x1
      // 1a4: pop2
      // 1a5: aload 0
      // 1a6: lload 10
      // 1a8: invokedynamic accept (La/iG;J)Ljava/util/function/IntConsumer; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (I)V, a/iG.J (JI)V, (I)V ]
      // 1ad: aload 0
      // 1ae: lload 12
      // 1b0: invokedynamic accept (La/iG;J)Ljava/util/function/BiConsumer; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;Ljava/lang/Object;)V, a/iG.y (JLjava/lang/CharSequence;Ljava/util/List;)V, (Ljava/lang/CharSequence;Ljava/util/List;)V ]
      // 1b5: invokespecial a/CPY.<init> (La/Uj;La/Lu;JLjava/lang/Runnable;Ljava/util/function/IntConsumer;Ljava/util/function/BiConsumer;)V
      // 1b8: putfield a/iG.P La/CPY;
      // 1bb: astore 14
      // 1bd: aload 14
      // 1bf: ifnonnull 1f3
      // 1c2: ldc2_w -3502186678020294250
      // 1c5: lload 2
      // 1c6: invokedynamic þ (JJ)Z bsm=a/iG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cb: ifeq 1e9
      // 1ce: goto 1db
      // 1d1: ldc2_w -3502253922303400697
      // 1d4: lload 2
      // 1d5: invokedynamic þ (Ljava/lang/Object;JJ)Ljava/lang/NumberFormatException; bsm=a/iG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1da: athrow
      // 1db: bipush 0
      // 1dc: goto 1ea
      // 1df: ldc2_w -3502253922303400697
      // 1e2: lload 2
      // 1e3: invokedynamic þ (Ljava/lang/Object;JJ)Ljava/lang/NumberFormatException; bsm=a/iG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e8: athrow
      // 1e9: bipush 1
      // 1ea: ldc2_w -3494877472079854039
      // 1ed: lload 2
      // 1ee: invokedynamic þ (ZJJ)V bsm=a/iG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f3: return
      // try (202 -> 208): 209 java/lang/NumberFormatException
      // try (204 -> 215): 215 java/lang/NumberFormatException
   }

   public native void l(List<? extends CharSequence> var1, List<AY> var2);

   public native void X(AY var1);

   native void H(Object[] var1);

   public native void k(int var1);

   public native void p(int var1);

   public native void s(int var1, KU var2);

   public native void Z(int var1, float var2);

   native void a(Object[] var1);

   private static native @Nullable Double D(Object[] var0);

   native void l(Object[] var1);

   native void R(Object[] var1);

   native void P(Object[] var1);

   native void X(Object[] var1);

   native void D(Object[] var1);

   native void h(Object[] var1);

   native void A(Object[] var1);

   public native void D(Consumer<AY> var1);

   public native void U();

   native void t(Object[] var1);

   native void i(Object[] var1);

   private native void y(long var1, CharSequence var3, List var4);

   private native void W(Object[] var1);

   public native void l(int var1);

   public native void a();

   public native void v(int var1);

   public native void f();

   public native void y();

   public native void P();

   private native void z(long var1, od var3);

   native void n(Object[] var1);

   public native void r(xC var1, CharSequence var2);

   private native void J(long var1, int var3);

   public native void M(Supplier<? extends Collection<xC>> var1);

   private native List M(long var1);

   private native List U(Object[] var1);

   public native void Y();

   private native List e(Object[] var1);

   private native @Nullable gZ k(Object[] var1);

   native @Nullable gZ P(Object[] var1);

   private native @Nullable AY I(Object[] var1);

   private native void u(Object[] var1);

   native iG o(Object[] var1);

   native Qc B(Object[] var1);

   private static native @Nullable String P(Object[] var0);

   private native void C(Object[] var1);

   private static native void g(Object[] var0);

   public static void j(AY[] var0) {
      N = var0;
   }

   public static native AY[] b();

   static {
      Loader.initClass(iG.class);
      _5064b69e69e0a01502395d51c9a7c325();
   }

   private static native NumberFormatException a(NumberFormatException var0);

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

   private static native void c();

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

   private static native void _5064b69e69e0a01502395d51c9a7c325();
}
