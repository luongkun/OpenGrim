package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import native.Loader;

public class T7 extends Tf {
   private float s;
   private float Q;
   private float N;
   private float f;
   private float e;
   private static long a;
   private static String b;
   private static Object[] g;
   private static String[] h;

   native void e(Object[] var1);

   @Override
   public void F(_F param1, float param2, float param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/T7.a J
      // 003: ldc2_w 60345760164429
      // 006: lxor
      // 007: lstore 4
      // 009: ldc2_w 6017588332920527984
      // 00c: lload 4
      // 00e: invokedynamic W (JJ)[Ljava/lang/String; bsm=a/T7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 013: astore 6
      // 015: ldc2_w 6017933562575511510
      // 018: lload 4
      // 01a: invokedynamic W (JJ)Z bsm=a/T7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01f: aload 6
      // 021: ifnonnull 03f
      // 024: ifne 055
      // 027: goto 035
      // 02a: ldc2_w 6016921164669966610
      // 02d: lload 4
      // 02f: invokedynamic W (Ljava/lang/Object;JJ)La/Pl; bsm=a/T7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 034: athrow
      // 035: ldc2_w 6017668693995387134
      // 038: lload 4
      // 03a: invokedynamic W (JJ)Z bsm=a/T7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03f: aload 6
      // 041: ifnonnull 085
      // 044: ifeq 07f
      // 047: goto 055
      // 04a: ldc2_w 6016921164669966610
      // 04d: lload 4
      // 04f: invokedynamic W (Ljava/lang/Object;JJ)La/Pl; bsm=a/T7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 054: athrow
      // 055: aload 1
      // 056: fconst_0
      // 057: fconst_0
      // 058: fload 2
      // 059: fload 3
      // 05a: aload 0
      // 05b: getfield a/T7.s F
      // 05e: aload 0
      // 05f: getfield a/T7.Q F
      // 062: fconst_0
      // 063: ldc 360.0
      // 065: fconst_1
      // 066: fconst_0
      // 067: ldc2_w 6016961615339160678
      // 06a: lload 4
      // 06c: invokedynamic µ (Ljava/lang/Object;FFFFFFFFFFJJ)V bsm=a/T7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 071: goto 07f
      // 074: ldc2_w 6016921164669966610
      // 077: lload 4
      // 079: invokedynamic W (Ljava/lang/Object;JJ)La/Pl; bsm=a/T7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07e: athrow
      // 07f: aload 0
      // 080: getfield a/T7.e F
      // 083: fconst_0
      // 084: fcmpg
      // 085: ifgt 089
      // 088: return
      // 089: ldc2_w 6017225890280480877
      // 08c: lload 4
      // 08e: invokedynamic W (JJ)La/Wf; bsm=a/T7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 093: ldc2_w 6016814782034852551
      // 096: lload 4
      // 098: invokedynamic µ (Ljava/lang/Object;JJ)La/pD; bsm=a/T7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09d: aload 0
      // 09e: getfield a/T7.e F
      // 0a1: f2d
      // 0a2: ldc2_w 6017862305897840401
      // 0a5: lload 4
      // 0a7: invokedynamic µ (Ljava/lang/Object;DJJ)La/pD; bsm=a/T7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ac: astore 7
      // 0ae: aload 6
      // 0b0: aload 0
      // 0b1: getfield a/T7.N F
      // 0b4: aload 0
      // 0b5: getfield a/T7.f F
      // 0b8: fadd
      // 0b9: ldc 0.5
      // 0bb: fmul
      // 0bc: fstore 8
      // 0be: aload 0
      // 0bf: getfield a/T7.f F
      // 0c2: aload 0
      // 0c3: getfield a/T7.N F
      // 0c6: fsub
      // 0c7: ldc 0.5
      // 0c9: fmul
      // 0ca: aload 0
      // 0cb: getfield a/T7.e F
      // 0ce: fmul
      // 0cf: fstore 9
      // 0d1: aload 7
      // 0d3: astore 10
      // 0d5: ifnonnull 149
      // 0d8: aload 7
      // 0da: instanceof a/sz
      // 0dd: ifeq 126
      // 0e0: goto 0ee
      // 0e3: ldc2_w 6016921164669966610
      // 0e6: lload 4
      // 0e8: invokedynamic W (Ljava/lang/Object;JJ)La/Pl; bsm=a/T7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ed: athrow
      // 0ee: aload 7
      // 0f0: ldc2_w 6017792942269755891
      // 0f3: lload 4
      // 0f5: invokedynamic W (Ljava/lang/Object;JJ)La/od; bsm=a/T7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fa: astore 11
      // 0fc: fload 8
      // 0fe: f2d
      // 0ff: bipush 2
      // 100: anewarray 94
      // 103: dup
      // 104: bipush 0
      // 105: aload 11
      // 107: aastore
      // 108: dup
      // 109: bipush 1
      // 10a: aload 11
      // 10c: ldc2_w 0.009999999776482582
      // 10f: ldc2_w 6017061986407670648
      // 112: lload 4
      // 114: invokedynamic µ (Ljava/lang/Object;DJJ)La/od; bsm=a/T7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 119: aastore
      // 11a: ldc2_w 6017556275912268538
      // 11d: lload 4
      // 11f: invokedynamic W (DLjava/lang/Object;JJ)La/pD; bsm=a/T7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 124: astore 10
      // 126: aload 1
      // 127: fconst_0
      // 128: fconst_0
      // 129: fload 2
      // 12a: fload 3
      // 12b: aload 0
      // 12c: getfield a/T7.s F
      // 12f: aload 0
      // 130: getfield a/T7.Q F
      // 133: fload 8
      // 135: fload 9
      // 137: fsub
      // 138: fload 8
      // 13a: fload 9
      // 13c: fadd
      // 13d: aload 10
      // 13f: ldc2_w 6017090798887455759
      // 142: lload 4
      // 144: invokedynamic µ (Ljava/lang/Object;FFFFFFFFLjava/lang/Object;JJ)V bsm=a/T7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 149: return
      // try (8 -> 14): 15 a/Pl
      // try (22 -> 25): 26 a/Pl
      // try (24 -> 46): 47 a/Pl
      // try (92 -> 96): 97 a/Pl
   }

   @Override
   public native String toString();

   static {
      Loader.initClass(T7.class);
      _1f9978d06ee84435f40513aa38da473e();
   }

   private static native Pl a(Pl var0);

   private static native String a(byte[] var0);

   private static native int e(long var0, long var2);

   private static native void b();

   private static native Class f(long var0, long var2);

   private static native Field c(Class var0, String var1, Class var2);

   private static native Field d(Class var0, String var1, Class var2);

   private static native Field g(long var0, long var2);

   private static native Method c(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method d(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method h(long var0, long var2);

   private static native MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6);

   private static native Object b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4);

   private static native CallSite b(Lookup var0, String var1, MethodType var2);

   private static native void _1f9978d06ee84435f40513aa38da473e();
}
