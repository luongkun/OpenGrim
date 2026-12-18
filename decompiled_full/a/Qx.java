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
import java.util.function.Consumer;
import java.util.function.LongSupplier;
import java.util.function.Supplier;
import native.Loader;
import org.jspecify.annotations.Nullable;

public class Qx {
   private static int W;
   private static String v;
   private final Supplier<List<String>> B;
   private final Supplier<@Nullable String> O;
   private final Consumer<String> m;
   private final LongSupplier r;
   final LM<sd> t;
   final LA h;
   final HO e;
   final LA y;
   private List<String> A;
   private long o;
   private @Nullable String c;
   private static String[] J;
   private static long a;
   private static String[] b;
   private static ConcurrentMap d;
   private static Map f;
   private static long[] g;
   private static ConcurrentMap i;
   private static Map j;
   private static long[] k;
   private static ConcurrentMap l;
   private static Map n;
   private static Object[] p;
   private static String[] q;

   public Qx(Uj param1, Supplier<List<String>> param2, Supplier<@Nullable String> param3, Consumer<String> param4, LongSupplier param5) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/Qx.a J
      // 003: ldc2_w 54332861261089
      // 006: lxor
      // 007: lstore 6
      // 009: aload 0
      // 00a: invokespecial java/lang/Object.<init> ()V
      // 00d: aload 0
      // 00e: invokestatic java/util/List.of ()Ljava/util/List;
      // 011: putfield a/Qx.A Ljava/util/List;
      // 014: ldc2_w 5813281504427055992
      // 017: lload 6
      // 019: invokedynamic õ (JJ)[Ljava/lang/String; bsm=a/Qx.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01e: aload 0
      // 01f: sipush 5121
      // 022: ldc2_w 2204441525742761002
      // 025: lload 6
      // 027: lxor
      // 028: invokedynamic g (IJ)J bsm=a/Qx.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02d: putfield a/Qx.o J
      // 030: astore 8
      // 032: aload 0
      // 033: aload 2
      // 034: putfield a/Qx.B Ljava/util/function/Supplier;
      // 037: aload 0
      // 038: aload 3
      // 039: putfield a/Qx.O Ljava/util/function/Supplier;
      // 03c: aload 0
      // 03d: aload 4
      // 03f: putfield a/Qx.m Ljava/util/function/Consumer;
      // 042: aload 0
      // 043: aload 5
      // 045: putfield a/Qx.r Ljava/util/function/LongSupplier;
      // 048: aload 0
      // 049: aload 1
      // 04a: sipush 26272
      // 04d: ldc2_w 7639581172809528756
      // 050: lload 6
      // 052: lxor
      // 053: invokedynamic c (IJ)I bsm=a/Qx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 058: ldc2_w 5814102758653506788
      // 05b: lload 6
      // 05d: invokedynamic í (Ljava/lang/Object;IJJ)La/LM; bsm=a/Qx.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 062: putfield a/Qx.t La/LM;
      // 065: aload 0
      // 066: aload 1
      // 067: sipush 17451
      // 06a: ldc2_w 6280072530362488628
      // 06d: lload 6
      // 06f: lxor
      // 070: invokedynamic c (IJ)I bsm=a/Qx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 075: ldc2_w 5814060193792667687
      // 078: lload 6
      // 07a: invokedynamic í (Ljava/lang/Object;IJJ)La/LA; bsm=a/Qx.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07f: putfield a/Qx.h La/LA;
      // 082: aload 0
      // 083: aload 1
      // 084: bipush 1
      // 085: ldc2_w 5813223523824522532
      // 088: lload 6
      // 08a: invokedynamic í (Ljava/lang/Object;ZJJ)La/HO; bsm=a/Qx.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08f: putfield a/Qx.e La/HO;
      // 092: aload 0
      // 093: aload 1
      // 094: sipush 22668
      // 097: ldc2_w 4253753571807087038
      // 09a: lload 6
      // 09c: lxor
      // 09d: invokedynamic a (IJ)Ljava/lang/String; bsm=a/Qx.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a2: invokevirtual java/lang/String.length ()I
      // 0a5: ldc2_w 5814060193792667687
      // 0a8: lload 6
      // 0aa: invokedynamic í (Ljava/lang/Object;IJJ)La/LA; bsm=a/Qx.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0af: putfield a/Qx.y La/LA;
      // 0b2: aload 0
      // 0b3: getfield a/Qx.y La/LA;
      // 0b6: sipush 22668
      // 0b9: ldc2_w 4253753571807087038
      // 0bc: lload 6
      // 0be: lxor
      // 0bf: invokedynamic a (IJ)Ljava/lang/String; bsm=a/Qx.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c4: ldc2_w 5810007076129717586
      // 0c7: lload 6
      // 0c9: invokedynamic í (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/Qx.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ce: aload 0
      // 0cf: ldc2_w 5813686103489909534
      // 0d2: lload 6
      // 0d4: invokedynamic í (Ljava/lang/Object;JJ)V bsm=a/Qx.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d9: aload 8
      // 0db: ifnull 113
      // 0de: ldc2_w 5813745264964932827
      // 0e1: lload 6
      // 0e3: invokedynamic õ (JJ)Z bsm=a/Qx.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e8: ifeq 108
      // 0eb: goto 0f9
      // 0ee: ldc2_w 5813851994110544689
      // 0f1: lload 6
      // 0f3: invokedynamic õ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qx.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f8: athrow
      // 0f9: bipush 0
      // 0fa: goto 109
      // 0fd: ldc2_w 5813851994110544689
      // 100: lload 6
      // 102: invokedynamic õ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qx.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 107: athrow
      // 108: bipush 1
      // 109: ldc2_w 5813903838812957632
      // 10c: lload 6
      // 10e: invokedynamic õ (ZJJ)V bsm=a/Qx.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 113: return
      // try (20 -> 93): 94 a/Pl
      // try (89 -> 100): 100 a/Pl
   }

   public void w() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/Qx.a J
      // 003: ldc2_w 100900305588435
      // 006: lxor
      // 007: lstore 1
      // 008: lload 1
      // 009: dup2
      // 00a: ldc2_w 98196194380497
      // 00d: lxor
      // 00e: lstore 3
      // 00f: pop2
      // 010: ldc2_w 2692737050331016842
      // 013: lload 1
      // 014: invokedynamic õ (JJ)[Ljava/lang/String; bsm=a/Qx.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 019: aload 0
      // 01a: getfield a/Qx.r Ljava/util/function/LongSupplier;
      // 01d: invokeinterface java/util/function/LongSupplier.getAsLong ()J 1
      // 022: lstore 6
      // 024: aload 0
      // 025: getfield a/Qx.O Ljava/util/function/Supplier;
      // 028: invokeinterface java/util/function/Supplier.get ()Ljava/lang/Object; 1
      // 02d: checkcast java/lang/String
      // 030: astore 8
      // 032: astore 5
      // 034: aload 0
      // 035: getfield a/Qx.o J
      // 038: lload 6
      // 03a: sipush 21364
      // 03d: ldc2_w 1068713775759836844
      // 040: lload 1
      // 041: lxor
      // 042: invokedynamic g (IJ)J bsm=a/Qx.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 047: ldc2_w 2689646954663145941
      // 04a: lload 1
      // 04b: invokedynamic õ (JJJJJ)Z bsm=a/Qx.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 050: aload 5
      // 052: ifnonnull 066
      // 055: ifne 069
      // 058: goto 065
      // 05b: ldc2_w 2692195156238384835
      // 05e: lload 1
      // 05f: invokedynamic õ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qx.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 064: athrow
      // 065: bipush 1
      // 066: goto 06a
      // 069: bipush 0
      // 06a: istore 9
      // 06c: iload 9
      // 06e: dup
      // 06f: istore 13
      // 071: aload 5
      // 073: ifnonnull 0ba
      // 076: ifeq 09d
      // 079: goto 086
      // 07c: ldc2_w 2692195156238384835
      // 07f: lload 1
      // 080: invokedynamic õ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qx.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 085: athrow
      // 086: iload 13
      // 088: sipush 5893
      // 08b: ldc2_w 4831323084198474210
      // 08e: lload 1
      // 08f: lxor
      // 090: invokedynamic c (IJ)I bsm=a/Qx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 095: ixor
      // 096: istore 14
      // 098: aload 5
      // 09a: ifnull 2b3
      // 09d: iload 13
      // 09f: sipush 18017
      // 0a2: ldc2_w 3792500738118688896
      // 0a5: lload 1
      // 0a6: lxor
      // 0a7: invokedynamic c (IJ)I bsm=a/Qx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ac: ixor
      // 0ad: goto 0ba
      // 0b0: ldc2_w 2692195156238384835
      // 0b3: lload 1
      // 0b4: invokedynamic õ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qx.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b9: athrow
      // 0ba: istore 14
      // 0bc: aload 5
      // 0be: ifnull 2b3
      // 0c1: aload 0
      // 0c2: lload 6
      // 0c4: putfield a/Qx.o J
      // 0c7: aload 0
      // 0c8: getfield a/Qx.B Ljava/util/function/Supplier;
      // 0cb: invokeinterface java/util/function/Supplier.get ()Ljava/lang/Object; 1
      // 0d0: checkcast java/util/List
      // 0d3: astore 10
      // 0d5: aload 10
      // 0d7: aload 0
      // 0d8: getfield a/Qx.A Ljava/util/List;
      // 0db: invokeinterface java/util/List.equals (Ljava/lang/Object;)Z 2
      // 0e0: aload 5
      // 0e2: ifnonnull 166
      // 0e5: ifne 15c
      // 0e8: goto 0f5
      // 0eb: ldc2_w 2692195156238384835
      // 0ee: lload 1
      // 0ef: invokedynamic õ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qx.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f4: athrow
      // 0f5: aload 0
      // 0f6: aload 10
      // 0f8: bipush 0
      // 0f9: aload 10
      // 0fb: invokeinterface java/util/List.size ()I 1
      // 100: sipush 26272
      // 103: ldc2_w 7639604939213799494
      // 106: lload 1
      // 107: lxor
      // 108: invokedynamic c (IJ)I bsm=a/Qx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10d: invokestatic java/lang/Math.min (II)I
      // 110: invokeinterface java/util/List.subList (II)Ljava/util/List; 3
      // 115: invokestatic java/util/List.copyOf (Ljava/util/Collection;)Ljava/util/List;
      // 118: putfield a/Qx.A Ljava/util/List;
      // 11b: aload 0
      // 11c: aconst_null
      // 11d: putfield a/Qx.c Ljava/lang/String;
      // 120: aload 0
      // 121: getfield a/Qx.h La/LA;
      // 124: aload 0
      // 125: getfield a/Qx.A Ljava/util/List;
      // 128: invokeinterface java/util/List.size ()I 1
      // 12d: invokestatic java/lang/Integer.toString (I)Ljava/lang/String;
      // 130: ldc2_w 2689528629239335072
      // 133: lload 1
      // 134: invokedynamic í (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/Qx.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 139: aload 0
      // 13a: getfield a/Qx.e La/HO;
      // 13d: aload 0
      // 13e: getfield a/Qx.A Ljava/util/List;
      // 141: invokeinterface java/util/List.isEmpty ()Z 1
      // 146: ldc2_w 2692658497106907387
      // 149: lload 1
      // 14a: invokedynamic í (Ljava/lang/Object;ZJJ)V bsm=a/Qx.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14f: goto 15c
      // 152: ldc2_w 2692195156238384835
      // 155: lload 1
      // 156: invokedynamic õ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qx.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15b: athrow
      // 15c: iload 9
      // 15e: aload 5
      // 160: ifnonnull 19d
      // 163: dup
      // 164: istore 13
      // 166: ifne 180
      // 169: iload 13
      // 16b: sipush 29784
      // 16e: ldc2_w 572891174399644349
      // 171: lload 1
      // 172: lxor
      // 173: invokedynamic c (IJ)I bsm=a/Qx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 178: ixor
      // 179: istore 14
      // 17b: aload 5
      // 17d: ifnull 2b3
      // 180: iload 13
      // 182: sipush 1058
      // 185: ldc2_w 7893861221927248578
      // 188: lload 1
      // 189: lxor
      // 18a: invokedynamic c (IJ)I bsm=a/Qx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18f: ixor
      // 190: goto 19d
      // 193: ldc2_w 2692195156238384835
      // 196: lload 1
      // 197: invokedynamic õ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qx.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19c: athrow
      // 19d: istore 14
      // 19f: aload 5
      // 1a1: ifnull 2b3
      // 1a4: aload 0
      // 1a5: getfield a/Qx.c Ljava/lang/String;
      // 1a8: aload 8
      // 1aa: invokestatic java/util/Objects.equals (Ljava/lang/Object;Ljava/lang/Object;)Z
      // 1ad: dup
      // 1ae: aload 5
      // 1b0: ifnonnull 1f8
      // 1b3: goto 1c0
      // 1b6: ldc2_w 2692195156238384835
      // 1b9: lload 1
      // 1ba: invokedynamic õ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qx.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bf: athrow
      // 1c0: istore 13
      // 1c2: ifne 1dc
      // 1c5: iload 13
      // 1c7: sipush 27997
      // 1ca: ldc2_w 655592288521587647
      // 1cd: lload 1
      // 1ce: lxor
      // 1cf: invokedynamic c (IJ)I bsm=a/Qx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d4: ixor
      // 1d5: istore 14
      // 1d7: aload 5
      // 1d9: ifnull 2b3
      // 1dc: iload 13
      // 1de: sipush 3988
      // 1e1: ldc2_w 1375178836484450672
      // 1e4: lload 1
      // 1e5: lxor
      // 1e6: invokedynamic c (IJ)I bsm=a/Qx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1eb: goto 1f8
      // 1ee: ldc2_w 2692195156238384835
      // 1f1: lload 1
      // 1f2: invokedynamic õ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qx.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f7: athrow
      // 1f8: ixor
      // 1f9: istore 14
      // 1fb: aload 5
      // 1fd: ifnull 2b3
      // 200: aload 0
      // 201: aload 8
      // 203: putfield a/Qx.c Ljava/lang/String;
      // 206: new java/util/ArrayList
      // 209: dup
      // 20a: aload 0
      // 20b: getfield a/Qx.A Ljava/util/List;
      // 20e: invokeinterface java/util/List.size ()I 1
      // 213: invokespecial java/util/ArrayList.<init> (I)V
      // 216: astore 10
      // 218: aload 0
      // 219: getfield a/Qx.A Ljava/util/List;
      // 21c: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 221: astore 11
      // 223: aload 11
      // 225: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 22a: ifeq 278
      // 22d: aload 11
      // 22f: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 234: checkcast java/lang/String
      // 237: astore 12
      // 239: aload 5
      // 23b: aload 10
      // 23d: aload 0
      // 23e: lload 3
      // 23f: aload 12
      // 241: aload 8
      // 243: bipush 3
      // 244: anewarray 4
      // 247: dup_x1
      // 248: swap
      // 249: bipush 2
      // 24a: swap
      // 24b: aastore
      // 24c: dup_x1
      // 24d: swap
      // 24e: bipush 1
      // 24f: swap
      // 250: aastore
      // 251: dup_x2
      // 252: dup_x2
      // 253: pop
      // 254: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 257: bipush 0
      // 258: swap
      // 259: aastore
      // 25a: invokevirtual a/Qx.F ([Ljava/lang/Object;)La/sd;
      // 25d: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 262: pop
      // 263: ifnonnull 28c
      // 266: aload 5
      // 268: ifnull 223
      // 26b: goto 278
      // 26e: ldc2_w 2692195156238384835
      // 271: lload 1
      // 272: invokedynamic õ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qx.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 277: athrow
      // 278: aload 0
      // 279: getfield a/Qx.t La/LM;
      // 27c: aload 10
      // 27e: invokedynamic apply ()Ljava/util/function/Function; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, a/sd.By ()Ljava/lang/String;, (La/sd;)Ljava/lang/Object; ]
      // 283: ldc2_w 2692327628192105189
      // 286: lload 1
      // 287: invokedynamic í (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/Qx.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28c: ldc2_w 2692299540305961257
      // 28f: lload 1
      // 290: invokedynamic õ (JJ)Z bsm=a/Qx.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 295: ifne 2b2
      // 298: bipush 1
      // 299: anewarray 147
      // 29c: ldc2_w 2689591333051622684
      // 29f: lload 1
      // 2a0: invokedynamic õ (Ljava/lang/Object;JJ)V bsm=a/Qx.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a5: goto 2b2
      // 2a8: ldc2_w 2692195156238384835
      // 2ab: lload 1
      // 2ac: invokedynamic õ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qx.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b1: athrow
      // 2b2: return
      // 2b3: iload 14
      // 2b5: iload 13
      // 2b7: ixor
      // 2b8: sipush 29784
      // 2bb: ldc2_w 572891174399644349
      // 2be: lload 1
      // 2bf: lxor
      // 2c0: invokedynamic c (IJ)I bsm=a/Qx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c5: ixor
      // 2c6: tableswitch 38 0 5 -290 -58 -517 -362 -198 -198
      // 2ec: aconst_null
      // 2ed: athrow
      // try (23 -> 37): 38 a/Pl
      // try (49 -> 52): 53 a/Pl
      // try (65 -> 74): 75 a/Pl
      // try (90 -> 97): 98 a/Pl
      // try (96 -> 136): 137 a/Pl
      // try (155 -> 164): 165 a/Pl
      // try (170 -> 179): 180 a/Pl
      // try (194 -> 202): 203 a/Pl
      // try (232 -> 263): 264 a/Pl
      // try (275 -> 284): 285 a/Pl
   }

   native void W(Object[] var1);

   native void Z(Object[] var1);

   private native sd F(Object[] var1);

   static native String t(Object[] var0);

   public static void H(String[] var0) {
      J = var0;
   }

   public static String[] v() {
      return J;
   }

   static {
      Loader.initClass(Qx.class);
      _1358d3bf11a6c8de2e44880b04f3d1d7();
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

   private static native long c(int var0, long var1);

   private static native long a(int var0, long var1, long var3, int var5, long var6);

   private static native long c(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite c(Lookup var0, String var1, MethodType var2);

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

   private static native CallSite d(Lookup var0, String var1, MethodType var2);

   private static native void _1358d3bf11a6c8de2e44880b04f3d1d7();
}
