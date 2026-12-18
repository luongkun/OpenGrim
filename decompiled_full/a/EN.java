package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentMap;
import java.util.function.Supplier;
import native.Loader;
import org.jspecify.annotations.Nullable;

public class EN implements bd {
   private static double y;
   private static double w;
   private static int A;
   private static int X;
   private static int i;
   private static double F;
   private static double P;
   private final ov x;
   private final Supplier<CEs> Z;
   private final fN k = new fN();
   private final List<mz> G = new ArrayList<>();
   private final List<wX> I = new ArrayList<>();
   private final W9<wX> c = new W9<>();
   private static long a;
   private static long[] b;
   private static ConcurrentMap d;
   private static Map e;
   private static Object[] f;
   private static String[] g;

   public EN(ov var1, Supplier<CEs> var2) {
      this.x = Objects.requireNonNull(var1, null);
      this.Z = Objects.requireNonNull(var2, null);
   }

   @Override
   public native int I(wX var1, i9 var2);

   @Override
   public native void v();

   @Override
   public native @Nullable List<wX> N(wX var1, i9 var2);

   @Override
   public native List<wX> r(wX var1);

   @Override
   public native List<wX> l(wX var1, i9 var2);

   @Override
   public native List<wX> N(wX var1);

   private native List T(Object[] var1);

   private native int h(Object[] var1);

   private native void F(Object[] var1);

   private native boolean i(Object[] var1);

   private static native boolean w(Object[] var0);

   private static native boolean D(Object[] var0);

   private static native boolean a(Object[] var0);

   private static native mz E(Object[] var0);

   private static boolean s(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 0
      // 001: dup
      // 002: bipush 3
      // 003: aaload
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 4
      // 00c: dup
      // 00d: bipush 1
      // 00e: aaload
      // 00f: checkcast a/mz
      // 012: astore 3
      // 013: dup
      // 014: bipush 4
      // 015: aaload
      // 016: checkcast a/iq
      // 019: astore 1
      // 01a: dup
      // 01b: bipush 0
      // 01c: aaload
      // 01d: checkcast a/CEs
      // 020: astore 2
      // 021: dup
      // 022: bipush 2
      // 023: aaload
      // 024: checkcast a/wX
      // 027: astore 6
      // 029: pop
      // 02a: getstatic a/EN.a J
      // 02d: lload 4
      // 02f: lxor
      // 030: lstore 4
      // 032: ldc2_w 6240981988633397426
      // 035: lload 4
      // 037: invokedynamic Í (JJ)[Ljava/lang/String; bsm=a/EN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03c: new a/W5
      // 03f: dup
      // 040: aload 6
      // 042: invokespecial a/W5.<init> (La/wX;)V
      // 045: astore 8
      // 047: ldc2_w 6241775439560107335
      // 04a: lload 4
      // 04c: invokedynamic Í (JJ)[La/iq; bsm=a/EN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 051: astore 9
      // 053: aload 9
      // 055: arraylength
      // 056: istore 10
      // 058: astore 7
      // 05a: bipush 0
      // 05b: istore 11
      // 05d: iload 11
      // 05f: iload 10
      // 061: if_icmpge 193
      // 064: aload 9
      // 066: iload 11
      // 068: aaload
      // 069: astore 12
      // 06b: aload 1
      // 06c: lload 4
      // 06e: ldc2_w 4029234784062189913
      // 071: lcmp
      // 072: ifge 08d
      // 075: aload 7
      // 077: ifnonnull 08d
      // 07a: ifnull 091
      // 07d: goto 08b
      // 080: ldc2_w 6240305100385974403
      // 083: lload 4
      // 085: invokedynamic Í (Ljava/lang/Object;JJ)La/Pl; bsm=a/EN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08a: athrow
      // 08b: aload 12
      // 08d: aload 1
      // 08e: if_acmpne 182
      // 091: aload 3
      // 092: goto 0a0
      // 095: ldc2_w 6240305100385974403
      // 098: lload 4
      // 09a: invokedynamic Í (Ljava/lang/Object;JJ)La/Pl; bsm=a/EN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09f: athrow
      // 0a0: aload 8
      // 0a2: aload 12
      // 0a4: ldc2_w 6233331739795826295
      // 0a7: lload 4
      // 0a9: invokedynamic Í (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/EN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ae: ifne 0bf
      // 0b1: aload 7
      // 0b3: ldc2_w -4089869948486325866
      // 0b6: lload 4
      // 0b8: lcmp
      // 0b9: ifge 190
      // 0bc: ifnull 182
      // 0bf: aload 8
      // 0c1: aload 12
      // 0c3: bipush 3
      // 0c4: ldc2_w 0.15
      // 0c7: ldc2_w 0.85
      // 0ca: ldc2_w 6239340129081566284
      // 0cd: lload 4
      // 0cf: invokedynamic Í (Ljava/lang/Object;Ljava/lang/Object;IDDJJ)Ljava/util/List; bsm=a/EN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d4: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 0d9: astore 13
      // 0db: aload 13
      // 0dd: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 0e2: ifeq 182
      // 0e5: aload 13
      // 0e7: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 0ec: checkcast a/mz
      // 0ef: astore 14
      // 0f1: aload 3
      // 0f2: aload 7
      // 0f4: ifnonnull 0a0
      // 0f7: lload 4
      // 0f9: lconst_0
      // 0fa: lcmp
      // 0fb: iflt 092
      // 0fe: aload 2
      // 0ff: ldc2_w 6241461302531885627
      // 102: lload 4
      // 104: invokedynamic Ó (Ljava/lang/Object;JJ)D bsm=a/EN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 109: aload 14
      // 10b: ldc2_w 6241352017072193397
      // 10e: lload 4
      // 110: invokedynamic Í (Ljava/lang/Object;DLjava/lang/Object;JJ)Z bsm=a/EN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 115: lload 4
      // 117: lconst_1
      // 118: lcmp
      // 119: iflt 165
      // 11c: aload 7
      // 11e: ifnonnull 165
      // 121: ifeq 17d
      // 124: goto 132
      // 127: ldc2_w 6240305100385974403
      // 12a: lload 4
      // 12c: invokedynamic Í (Ljava/lang/Object;JJ)La/Pl; bsm=a/EN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 131: athrow
      // 132: aload 2
      // 133: ldc2_w 6240418211373609827
      // 136: lload 4
      // 138: invokedynamic Ó (Ljava/lang/Object;JJ)La/il; bsm=a/EN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13d: aload 2
      // 13e: aload 3
      // 13f: new a/lz
      // 142: dup
      // 143: aload 14
      // 145: aload 12
      // 147: aload 6
      // 149: bipush 0
      // 14a: invokespecial a/lz.<init> (La/mz;La/iq;La/wX;Z)V
      // 14d: ldc2_w 6241604344616171471
      // 150: lload 4
      // 152: invokedynamic Í (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/EN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 157: goto 165
      // 15a: ldc2_w 6240305100385974403
      // 15d: lload 4
      // 15f: invokedynamic Í (Ljava/lang/Object;JJ)La/Pl; bsm=a/EN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 164: athrow
      // 165: aload 7
      // 167: ifnonnull 17c
      // 16a: ifeq 17d
      // 16d: goto 17b
      // 170: ldc2_w 6240305100385974403
      // 173: lload 4
      // 175: invokedynamic Í (Ljava/lang/Object;JJ)La/Pl; bsm=a/EN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17a: athrow
      // 17b: bipush 1
      // 17c: ireturn
      // 17d: aload 7
      // 17f: ifnull 0db
      // 182: ldc2_w -7869720848668532268
      // 185: lload 4
      // 187: lcmp
      // 188: ifge 0bf
      // 18b: iinc 11 1
      // 18e: aload 7
      // 190: ifnull 05d
      // 193: bipush 0
      // 194: ireturn
      // try (57 -> 65): 66 a/Pl
      // try (71 -> 74): 75 a/Pl
      // try (111 -> 130): 131 a/Pl
      // try (129 -> 151): 152 a/Pl
      // try (156 -> 159): 160 a/Pl
   }

   static {
      Loader.initClass(EN.class);
      _fe8506bffff76fc5ab96ea0107e386e9();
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

   private static native void _fe8506bffff76fc5ab96ea0107e386e9();
}
