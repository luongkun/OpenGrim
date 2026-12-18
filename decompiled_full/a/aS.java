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
import lombok.Generated;
import native.Loader;

public class aS {
   private int[] D;
   private fS o;
   private AQ Y;
   private List<LX> W;
   private static long a;
   private static long[] b;
   private static ConcurrentMap c;
   private static Map d;
   private static Object[] e;
   private static String[] f;

   public aS(int[] param1, fS param2, boolean param3, List<LX> param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/aS.a J
      // 003: ldc2_w 88269955611762
      // 006: lxor
      // 007: lstore 5
      // 009: aload 0
      // 00a: invokespecial java/lang/Object.<init> ()V
      // 00d: aload 0
      // 00e: aload 1
      // 00f: aload 1
      // 010: arraylength
      // 011: invokestatic java/util/Arrays.copyOf ([II)[I
      // 014: putfield a/aS.D [I
      // 017: aload 0
      // 018: aload 2
      // 019: putfield a/aS.o La/fS;
      // 01c: ldc2_w -8560858782604906935
      // 01f: lload 5
      // 021: invokedynamic v (JJ)I bsm=a/aS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 026: aload 0
      // 027: new a/AQ
      // 02a: dup
      // 02b: sipush 4033
      // 02e: ldc2_w 7018629447261766128
      // 031: lload 5
      // 033: lxor
      // 034: invokedynamic r (IJ)I bsm=a/aS.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 039: newarray 10
      // 03b: dup
      // 03c: bipush 0
      // 03d: sipush 30918
      // 040: ldc2_w 3706619988380694262
      // 043: lload 5
      // 045: lxor
      // 046: invokedynamic r (IJ)I bsm=a/aS.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04b: iastore
      // 04c: dup
      // 04d: bipush 1
      // 04e: sipush 7202
      // 051: ldc2_w 8818233982235922961
      // 054: lload 5
      // 056: lxor
      // 057: invokedynamic r (IJ)I bsm=a/aS.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05c: iastore
      // 05d: dup
      // 05e: bipush 2
      // 05f: sipush 5509
      // 062: ldc2_w 7559824588842982320
      // 065: lload 5
      // 067: lxor
      // 068: invokedynamic r (IJ)I bsm=a/aS.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06d: iastore
      // 06e: dup
      // 06f: bipush 3
      // 070: sipush 15942
      // 073: ldc2_w 1559887739602104436
      // 076: lload 5
      // 078: lxor
      // 079: invokedynamic r (IJ)I bsm=a/aS.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07e: iastore
      // 07f: dup
      // 080: bipush 4
      // 081: sipush 31358
      // 084: ldc2_w 933736539667969097
      // 087: lload 5
      // 089: lxor
      // 08a: invokedynamic r (IJ)I bsm=a/aS.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08f: iastore
      // 090: dup
      // 091: bipush 5
      // 092: sipush 32397
      // 095: ldc2_w 4179443521810804921
      // 098: lload 5
      // 09a: lxor
      // 09b: invokedynamic r (IJ)I bsm=a/aS.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a0: iastore
      // 0a1: ldc2_w -8559572237197575208
      // 0a4: lload 5
      // 0a6: invokedynamic v (Ljava/lang/Object;JJ)La/N9; bsm=a/aS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ab: invokespecial a/AQ.<init> (La/N9;)V
      // 0ae: iload 3
      // 0af: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 0b2: ldc2_w -8560964183248436743
      // 0b5: lload 5
      // 0b7: invokedynamic Ë (Ljava/lang/Object;Ljava/lang/Object;JJ)La/A7; bsm=a/aS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bc: checkcast a/AQ
      // 0bf: putfield a/aS.Y La/AQ;
      // 0c2: aload 0
      // 0c3: new java/util/ArrayList
      // 0c6: dup
      // 0c7: aload 4
      // 0c9: invokespecial java/util/ArrayList.<init> (Ljava/util/Collection;)V
      // 0cc: putfield a/aS.W Ljava/util/List;
      // 0cf: istore 7
      // 0d1: iload 7
      // 0d3: ifeq 10b
      // 0d6: ldc2_w -8561012182209024230
      // 0d9: lload 5
      // 0db: invokedynamic v (JJ)Z bsm=a/aS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e0: ifeq 100
      // 0e3: goto 0f1
      // 0e6: ldc2_w -8559643220807596958
      // 0e9: lload 5
      // 0eb: invokedynamic v (Ljava/lang/Object;JJ)La/Pl; bsm=a/aS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f0: athrow
      // 0f1: bipush 0
      // 0f2: goto 101
      // 0f5: ldc2_w -8559643220807596958
      // 0f8: lload 5
      // 0fa: invokedynamic v (Ljava/lang/Object;JJ)La/Pl; bsm=a/aS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ff: athrow
      // 100: bipush 1
      // 101: ldc2_w -8560791808863909977
      // 104: lload 5
      // 106: invokedynamic v (ZJJ)V bsm=a/aS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10b: return
      // try (93 -> 99): 100 a/Pl
      // try (95 -> 106): 106 a/Pl
   }

   public native List<LX> K();

   public native void B(LX var1);

   public native boolean H(LX var1);

   public native void D(int var1, int var2);

   @Generated
   public native int[] r();

   @Generated
   public native fS E();

   @Generated
   public native AQ u();

   @Generated
   public native aS u(int[] var1);

   @Generated
   public native aS G(fS var1);

   @Generated
   public native aS V(AQ var1);

   @Generated
   public native aS t(List<LX> var1);

   static {
      Loader.initClass(aS.class);
      _c2254821254243729f454ad804cce3d2();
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

   private static native void _c2254821254243729f454ad804cce3d2();
}
