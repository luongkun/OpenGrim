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
import java.util.Objects;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.concurrent.ConcurrentMap;
import java.util.function.Consumer;
import native.Loader;

public class CJS {
   public static int F;
   private static int S;
   private static int h;
   private final wH V;
   private static String g;
   private static long a;
   private static long[] b;
   private static ConcurrentMap c;
   private static Map d;
   private static Object[] e;
   private static String[] f;

   public CJS(wH var1) {
      this.V = Objects.requireNonNull(var1, null);
   }

   public List<vh> v(y8 var1) {
      long var2 = a ^ 3217266448708L;
      Objects.requireNonNull(var1, null);
      return b<"ú">(this, var1, var1.y(), (Consumer<C0G>)var2x -> {
         long var3 = a ^ 65392178984685L;
         b<"Þ">(var1.d(), this::d, var2x, 2865613101146482277L, var3);
      }, 5218929904881414878L, var2);
   }

   List<vh> M(dw param1, M param2, Consumer<C0G> param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/CJS.a J
      // 003: ldc2_w 24060150826460
      // 006: lxor
      // 007: lstore 4
      // 009: new a/X7
      // 00c: dup
      // 00d: aload 1
      // 00e: aload 2
      // 00f: aload 0
      // 010: getfield a/CJS.V La/wH;
      // 013: invokespecial a/X7.<init> (La/dw;La/M;La/wH;)V
      // 016: astore 7
      // 018: aload 3
      // 019: aload 7
      // 01b: dup
      // 01c: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 01f: pop
      // 020: invokedynamic T (La/X7;)La/C0G; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (IIILa/i9;)V, a/X7.q (IIILa/i9;)V, (IIILa/i9;)V ]
      // 025: invokeinterface java/util/function/Consumer.accept (Ljava/lang/Object;)V 2
      // 02a: ldc2_w 1511108358910671631
      // 02d: lload 4
      // 02f: invokedynamic Þ (JJ)Ljava/lang/String; bsm=a/CJS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 034: new java/util/ArrayList
      // 037: dup
      // 038: invokespecial java/util/ArrayList.<init> ()V
      // 03b: astore 8
      // 03d: aload 7
      // 03f: aload 8
      // 041: ldc2_w 1511005326201544038
      // 044: lload 4
      // 046: invokedynamic Þ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/CJS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04b: aload 7
      // 04d: aload 8
      // 04f: bipush 1
      // 050: ldc2_w 1510393932963624732
      // 053: lload 4
      // 055: invokedynamic Þ (Ljava/lang/Object;Ljava/lang/Object;ZJJ)V bsm=a/CJS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05a: aload 7
      // 05c: aload 8
      // 05e: bipush 0
      // 05f: ldc2_w 1510393932963624732
      // 062: lload 4
      // 064: invokedynamic Þ (Ljava/lang/Object;Ljava/lang/Object;ZJJ)V bsm=a/CJS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 069: astore 6
      // 06b: aload 7
      // 06d: aload 8
      // 06f: bipush 1
      // 070: ldc2_w 1510648225148703442
      // 073: lload 4
      // 075: invokedynamic Þ (Ljava/lang/Object;Ljava/lang/Object;ZJJ)V bsm=a/CJS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07a: aload 7
      // 07c: aload 8
      // 07e: bipush 0
      // 07f: ldc2_w 1510648225148703442
      // 082: lload 4
      // 084: invokedynamic Þ (Ljava/lang/Object;Ljava/lang/Object;ZJJ)V bsm=a/CJS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 089: aload 7
      // 08b: aload 8
      // 08d: bipush 1
      // 08e: ldc2_w 1510403602944780287
      // 091: lload 4
      // 093: invokedynamic Þ (Ljava/lang/Object;Ljava/lang/Object;ZJJ)V bsm=a/CJS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 098: aload 7
      // 09a: aload 8
      // 09c: bipush 0
      // 09d: ldc2_w 1510403602944780287
      // 0a0: lload 4
      // 0a2: invokedynamic Þ (Ljava/lang/Object;Ljava/lang/Object;ZJJ)V bsm=a/CJS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a7: aload 8
      // 0a9: aload 6
      // 0ab: ifnonnull 0f9
      // 0ae: invokeinterface java/util/List.size ()I 1
      // 0b3: sipush 16230
      // 0b6: ldc2_w 2993348122020073114
      // 0b9: lload 4
      // 0bb: lxor
      // 0bc: invokedynamic y (IJ)I bsm=a/CJS.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c1: if_icmple 0fc
      // 0c4: goto 0d2
      // 0c7: ldc2_w 1511169004677719718
      // 0ca: lload 4
      // 0cc: invokedynamic Þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CJS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d1: athrow
      // 0d2: aload 8
      // 0d4: bipush 0
      // 0d5: sipush 16230
      // 0d8: ldc2_w 2993348122020073114
      // 0db: lload 4
      // 0dd: lxor
      // 0de: invokedynamic y (IJ)I bsm=a/CJS.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e3: invokeinterface java/util/List.subList (II)Ljava/util/List; 3
      // 0e8: invokestatic java/util/List.copyOf (Ljava/util/Collection;)Ljava/util/List;
      // 0eb: goto 0f9
      // 0ee: ldc2_w 1511169004677719718
      // 0f1: lload 4
      // 0f3: invokedynamic Þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CJS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f8: athrow
      // 0f9: goto 0fe
      // 0fc: aload 8
      // 0fe: aload 6
      // 100: ifnull 138
      // 103: ldc2_w 1510564588456998244
      // 106: lload 4
      // 108: invokedynamic Þ (JJ)Z bsm=a/CJS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10d: ifeq 12d
      // 110: goto 11e
      // 113: ldc2_w 1511169004677719718
      // 116: lload 4
      // 118: invokedynamic Þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CJS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11d: athrow
      // 11e: bipush 0
      // 11f: goto 12e
      // 122: ldc2_w 1511169004677719718
      // 125: lload 4
      // 127: invokedynamic Þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CJS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12c: athrow
      // 12d: bipush 1
      // 12e: ldc2_w 1510172905005515942
      // 131: lload 4
      // 133: invokedynamic Þ (ZJJ)V bsm=a/CJS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 138: areturn
      // try (44 -> 78): 79 a/Pl
      // try (71 -> 92): 93 a/Pl
      // try (99 -> 105): 106 a/Pl
      // try (101 -> 112): 112 a/Pl
   }

   boolean d(i9 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/CJS.a J
      // 03: ldc2_w 65816726036594
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 3555212806289841825
      // 0b: lload 2
      // 0c: invokedynamic Þ (JJ)Ljava/lang/String; bsm=a/CJS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 4
      // 13: aload 0
      // 14: getfield a/CJS.V La/wH;
      // 17: aload 1
      // 18: aload 4
      // 1a: ifnonnull 8a
      // 1d: ldc2_w 3555706042134388645
      // 20: lload 2
      // 21: invokedynamic ì (JJ)La/dT; bsm=a/CJS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26: ldc2_w 3555910309881100609
      // 29: lload 2
      // 2a: invokedynamic ú (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/CJS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f: ifne 78
      // 32: goto 3f
      // 35: ldc2_w 3555290681788875528
      // 38: lload 2
      // 39: invokedynamic Þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CJS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e: athrow
      // 3f: aload 0
      // 40: getfield a/CJS.V La/wH;
      // 43: aload 1
      // 44: aload 4
      // 46: ifnonnull 8a
      // 49: goto 56
      // 4c: ldc2_w 3555290681788875528
      // 4f: lload 2
      // 50: invokedynamic Þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CJS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55: athrow
      // 56: ldc2_w 3555948174213711348
      // 59: lload 2
      // 5a: invokedynamic ì (JJ)La/dT; bsm=a/CJS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f: ldc2_w 3555910309881100609
      // 62: lload 2
      // 63: invokedynamic ú (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/CJS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 68: ifeq b5
      // 6b: goto 78
      // 6e: ldc2_w 3555290681788875528
      // 71: lload 2
      // 72: invokedynamic Þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CJS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 77: athrow
      // 78: aload 0
      // 79: getfield a/CJS.V La/wH;
      // 7c: aload 1
      // 7d: goto 8a
      // 80: ldc2_w 3555290681788875528
      // 83: lload 2
      // 84: invokedynamic Þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CJS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 89: athrow
      // 8a: ldc2_w 3556088741145937734
      // 8d: lload 2
      // 8e: invokedynamic ì (JJ)La/dT; bsm=a/CJS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 93: ldc2_w 3555910309881100609
      // 96: lload 2
      // 97: invokedynamic ú (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/CJS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9c: aload 4
      // 9e: ifnonnull b2
      // a1: ifne b5
      // a4: goto b1
      // a7: ldc2_w 3555290681788875528
      // aa: lload 2
      // ab: invokedynamic Þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CJS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b0: athrow
      // b1: bipush 1
      // b2: goto b6
      // b5: bipush 0
      // b6: ireturn
      // try (8 -> 20): 21 a/Pl
      // try (13 -> 30): 31 a/Pl
      // try (25 -> 42): 43 a/Pl
      // try (35 -> 50): 51 a/Pl
      // try (55 -> 64): 65 a/Pl
   }

   private static void P(X7 param0, List<vh> param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/CJS.a J
      // 003: ldc2_w 9065281330549
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -3724031776295771226
      // 00b: lload 2
      // 00c: invokedynamic Þ (JJ)Ljava/lang/String; bsm=a/CJS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: bipush 0
      // 012: istore 5
      // 014: astore 4
      // 016: iload 5
      // 018: sipush 17675
      // 01b: ldc2_w 6278773303485590612
      // 01e: lload 2
      // 01f: lxor
      // 020: invokedynamic y (IJ)I bsm=a/CJS.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 025: if_icmpgt 2b2
      // 028: bipush 0
      // 029: istore 6
      // 02b: iload 6
      // 02d: sipush 17675
      // 030: ldc2_w 6278773303485590612
      // 033: lload 2
      // 034: lxor
      // 035: invokedynamic y (IJ)I bsm=a/CJS.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03a: if_icmpgt 2aa
      // 03d: aload 4
      // 03f: ifnonnull 2ad
      // 042: aload 0
      // 043: getfield a/X7.S I
      // 046: iload 5
      // 048: iadd
      // 049: istore 7
      // 04b: sipush 23359
      // 04e: aload 0
      // 04f: getfield a/X7.p I
      // 052: iload 6
      // 054: iadd
      // 055: istore 8
      // 057: ldc2_w 4894436672794980968
      // 05a: lload 2
      // 05b: lxor
      // 05c: invokedynamic y (IJ)I bsm=a/CJS.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 061: istore 9
      // 063: aload 0
      // 064: getfield a/X7.Y I
      // 067: istore 10
      // 069: iload 10
      // 06b: aload 0
      // 06c: getfield a/X7.s I
      // 06f: bipush 1
      // 070: iadd
      // 071: if_icmpgt 2a2
      // 074: iload 10
      // 076: aload 4
      // 078: ifnonnull 02d
      // 07b: aload 4
      // 07d: ifnonnull 0c3
      // 080: aload 0
      // 081: getfield a/X7.s I
      // 084: if_icmpgt 19a
      // 087: goto 094
      // 08a: ldc2_w -3723951413944599025
      // 08d: lload 2
      // 08e: invokedynamic Þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CJS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 093: athrow
      // 094: aload 0
      // 095: iload 7
      // 097: aload 4
      // 099: ifnonnull 0d8
      // 09c: goto 0a9
      // 09f: ldc2_w -3723951413944599025
      // 0a2: lload 2
      // 0a3: invokedynamic Þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CJS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a8: athrow
      // 0a9: iload 10
      // 0ab: iload 8
      // 0ad: ldc2_w -3720342594614283171
      // 0b0: lload 2
      // 0b1: invokedynamic ú (Ljava/lang/Object;IIIJJ)Z bsm=a/CJS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b6: goto 0c3
      // 0b9: ldc2_w -3723951413944599025
      // 0bc: lload 2
      // 0bd: invokedynamic Þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CJS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c2: athrow
      // 0c3: ifeq 19a
      // 0c6: aload 0
      // 0c7: iload 7
      // 0c9: bipush 1
      // 0ca: isub
      // 0cb: goto 0d8
      // 0ce: ldc2_w -3723951413944599025
      // 0d1: lload 2
      // 0d2: invokedynamic Þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CJS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d7: athrow
      // 0d8: aload 4
      // 0da: ifnonnull 11e
      // 0dd: iload 10
      // 0df: iload 8
      // 0e1: ldc2_w -3724117533090179501
      // 0e4: lload 2
      // 0e5: invokedynamic ú (Ljava/lang/Object;IIIJJ)Z bsm=a/CJS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ea: ifeq 19a
      // 0ed: goto 0fa
      // 0f0: ldc2_w -3723951413944599025
      // 0f3: lload 2
      // 0f4: invokedynamic Þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CJS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f9: athrow
      // 0fa: aload 0
      // 0fb: aload 4
      // 0fd: ifnonnull 13c
      // 100: goto 10d
      // 103: ldc2_w -3723951413944599025
      // 106: lload 2
      // 107: invokedynamic Þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CJS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10c: athrow
      // 10d: iload 7
      // 10f: bipush 1
      // 110: iadd
      // 111: goto 11e
      // 114: ldc2_w -3723951413944599025
      // 117: lload 2
      // 118: invokedynamic Þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CJS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11d: athrow
      // 11e: iload 10
      // 120: iload 8
      // 122: ldc2_w -3724117533090179501
      // 125: lload 2
      // 126: invokedynamic ú (Ljava/lang/Object;IIIJJ)Z bsm=a/CJS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12b: ifeq 19a
      // 12e: aload 0
      // 12f: goto 13c
      // 132: ldc2_w -3723951413944599025
      // 135: lload 2
      // 136: invokedynamic Þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CJS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13b: athrow
      // 13c: iload 7
      // 13e: iload 10
      // 140: iload 8
      // 142: aload 4
      // 144: ifnonnull 178
      // 147: bipush 1
      // 148: isub
      // 149: ldc2_w -3724117533090179501
      // 14c: lload 2
      // 14d: invokedynamic ú (Ljava/lang/Object;IIIJJ)Z bsm=a/CJS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 152: ifeq 19a
      // 155: goto 162
      // 158: ldc2_w -3723951413944599025
      // 15b: lload 2
      // 15c: invokedynamic Þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CJS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 161: athrow
      // 162: aload 0
      // 163: iload 7
      // 165: iload 10
      // 167: iload 8
      // 169: bipush 1
      // 16a: iadd
      // 16b: goto 178
      // 16e: ldc2_w -3723951413944599025
      // 171: lload 2
      // 172: invokedynamic Þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CJS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 177: athrow
      // 178: ldc2_w -3724117533090179501
      // 17b: lload 2
      // 17c: invokedynamic ú (Ljava/lang/Object;IIIJJ)Z bsm=a/CJS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 181: aload 4
      // 183: ifnonnull 197
      // 186: ifeq 19a
      // 189: goto 196
      // 18c: ldc2_w -3723951413944599025
      // 18f: lload 2
      // 190: invokedynamic Þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CJS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 195: athrow
      // 196: bipush 1
      // 197: goto 19b
      // 19a: bipush 0
      // 19b: istore 11
      // 19d: iload 11
      // 19f: aload 4
      // 1a1: ifnonnull 20f
      // 1a4: ifeq 200
      // 1a7: goto 1b4
      // 1aa: ldc2_w -3723951413944599025
      // 1ad: lload 2
      // 1ae: invokedynamic Þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CJS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b3: athrow
      // 1b4: iload 9
      // 1b6: aload 4
      // 1b8: ifnonnull 1f4
      // 1bb: goto 1c8
      // 1be: ldc2_w -3723951413944599025
      // 1c1: lload 2
      // 1c2: invokedynamic Þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CJS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c7: athrow
      // 1c8: sipush 23359
      // 1cb: ldc2_w 4894436672794980968
      // 1ce: lload 2
      // 1cf: lxor
      // 1d0: invokedynamic y (IJ)I bsm=a/CJS.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d5: if_icmpne 1f7
      // 1d8: goto 1e5
      // 1db: ldc2_w -3723951413944599025
      // 1de: lload 2
      // 1df: invokedynamic Þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CJS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e4: athrow
      // 1e5: iload 10
      // 1e7: goto 1f4
      // 1ea: ldc2_w -3723951413944599025
      // 1ed: lload 2
      // 1ee: invokedynamic Þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CJS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f3: athrow
      // 1f4: goto 1f9
      // 1f7: iload 9
      // 1f9: istore 9
      // 1fb: aload 4
      // 1fd: ifnull 29a
      // 200: iload 9
      // 202: goto 20f
      // 205: ldc2_w -3723951413944599025
      // 208: lload 2
      // 209: invokedynamic Þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CJS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20e: athrow
      // 20f: aload 4
      // 211: ifnonnull 298
      // 214: sipush 23359
      // 217: ldc2_w 4894436672794980968
      // 21a: lload 2
      // 21b: lxor
      // 21c: invokedynamic y (IJ)I bsm=a/CJS.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 221: if_icmpeq 28b
      // 224: goto 231
      // 227: ldc2_w -3723951413944599025
      // 22a: lload 2
      // 22b: invokedynamic Þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CJS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 230: athrow
      // 231: iload 10
      // 233: aload 4
      // 235: ifnonnull 298
      // 238: goto 245
      // 23b: ldc2_w -3723951413944599025
      // 23e: lload 2
      // 23f: invokedynamic Þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CJS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 244: athrow
      // 245: iload 9
      // 247: isub
      // 248: bipush 3
      // 249: if_icmplt 28b
      // 24c: goto 259
      // 24f: ldc2_w -3723951413944599025
      // 252: lload 2
      // 253: invokedynamic Þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CJS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 258: athrow
      // 259: aload 1
      // 25a: new a/vh
      // 25d: dup
      // 25e: getstatic a/CEH.e La/CEH;
      // 261: iload 7
      // 263: iload 9
      // 265: iload 8
      // 267: iload 7
      // 269: iload 10
      // 26b: bipush 1
      // 26c: isub
      // 26d: iload 8
      // 26f: iload 10
      // 271: iload 9
      // 273: isub
      // 274: bipush 0
      // 275: invokespecial a/vh.<init> (La/CEH;IIIIIIIZ)V
      // 278: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 27d: pop
      // 27e: goto 28b
      // 281: ldc2_w -3723951413944599025
      // 284: lload 2
      // 285: invokedynamic Þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CJS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28a: athrow
      // 28b: sipush 23359
      // 28e: ldc2_w 4894436672794980968
      // 291: lload 2
      // 292: lxor
      // 293: invokedynamic y (IJ)I bsm=a/CJS.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 298: istore 9
      // 29a: iinc 10 1
      // 29d: aload 4
      // 29f: ifnull 069
      // 2a2: iinc 6 1
      // 2a5: aload 4
      // 2a7: ifnull 02b
      // 2aa: iinc 5 1
      // 2ad: aload 4
      // 2af: ifnull 016
      // 2b2: return
      // try (56 -> 61): 62 a/Pl
      // try (58 -> 70): 71 a/Pl
      // try (66 -> 80): 81 a/Pl
      // try (85 -> 90): 91 a/Pl
      // try (95 -> 103): 104 a/Pl
      // try (97 -> 111): 112 a/Pl
      // try (108 -> 119): 120 a/Pl
      // try (124 -> 131): 132 a/Pl
      // try (136 -> 147): 148 a/Pl
      // try (141 -> 158): 159 a/Pl
      // try (163 -> 169): 170 a/Pl
      // try (178 -> 182): 183 a/Pl
      // try (181 -> 190): 191 a/Pl
      // try (187 -> 201): 202 a/Pl
      // try (195 -> 207): 208 a/Pl
      // try (215 -> 218): 219 a/Pl
      // try (223 -> 231): 232 a/Pl
      // try (225 -> 239): 240 a/Pl
      // try (236 -> 248): 249 a/Pl
      // try (244 -> 272): 273 a/Pl
   }

   private static void h(X7 param0, List<vh> param1, boolean param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/CJS.a J
      // 003: ldc2_w 128028400290550
      // 006: lxor
      // 007: lstore 3
      // 008: ldc2_w 6616606554073478181
      // 00b: lload 3
      // 00c: invokedynamic Þ (JJ)Ljava/lang/String; bsm=a/CJS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: astore 5
      // 013: iload 2
      // 014: aload 5
      // 016: ifnonnull 02a
      // 019: ifeq 02d
      // 01c: goto 029
      // 01f: ldc2_w 6616528533013997964
      // 022: lload 3
      // 023: invokedynamic Þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CJS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 028: athrow
      // 029: bipush 1
      // 02a: goto 02e
      // 02d: bipush 0
      // 02e: istore 6
      // 030: iload 2
      // 031: aload 5
      // 033: ifnonnull 047
      // 036: ifeq 04a
      // 039: goto 046
      // 03c: ldc2_w 6616528533013997964
      // 03f: lload 3
      // 040: invokedynamic Þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CJS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 045: athrow
      // 046: bipush 0
      // 047: goto 04b
      // 04a: bipush 1
      // 04b: istore 7
      // 04d: bipush 0
      // 04e: istore 8
      // 050: iload 8
      // 052: sipush 27926
      // 055: ldc2_w 8487747834128651213
      // 058: lload 3
      // 059: lxor
      // 05a: invokedynamic y (IJ)I bsm=a/CJS.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05f: if_icmpgt 249
      // 062: bipush 0
      // 063: istore 9
      // 065: iload 9
      // 067: sipush 17675
      // 06a: ldc2_w 6278813118864522199
      // 06d: lload 3
      // 06e: lxor
      // 06f: invokedynamic y (IJ)I bsm=a/CJS.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 074: if_icmpgt 241
      // 077: aload 5
      // 079: ifnonnull 244
      // 07c: aload 0
      // 07d: getfield a/X7.S I
      // 080: iload 2
      // 081: aload 5
      // 083: ifnonnull 0a5
      // 086: goto 093
      // 089: ldc2_w 6616528533013997964
      // 08c: lload 3
      // 08d: invokedynamic Þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CJS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 092: athrow
      // 093: ifeq 0a8
      // 096: goto 0a3
      // 099: ldc2_w 6616528533013997964
      // 09c: lload 3
      // 09d: invokedynamic Þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CJS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a2: athrow
      // 0a3: iload 8
      // 0a5: goto 0aa
      // 0a8: iload 9
      // 0aa: iadd
      // 0ab: istore 10
      // 0ad: aload 0
      // 0ae: getfield a/X7.p I
      // 0b1: iload 2
      // 0b2: aload 5
      // 0b4: ifnonnull 0c9
      // 0b7: ifeq 0cc
      // 0ba: goto 0c7
      // 0bd: ldc2_w 6616528533013997964
      // 0c0: lload 3
      // 0c1: invokedynamic Þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CJS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c6: athrow
      // 0c7: iload 9
      // 0c9: goto 0ce
      // 0cc: iload 8
      // 0ce: iadd
      // 0cf: istore 11
      // 0d1: sipush 23359
      // 0d4: ldc2_w 4894555685273691627
      // 0d7: lload 3
      // 0d8: lxor
      // 0d9: invokedynamic y (IJ)I bsm=a/CJS.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0de: istore 12
      // 0e0: aload 0
      // 0e1: getfield a/X7.Y I
      // 0e4: istore 13
      // 0e6: iload 13
      // 0e8: aload 0
      // 0e9: getfield a/X7.s I
      // 0ec: bipush 1
      // 0ed: iadd
      // 0ee: if_icmpgt 239
      // 0f1: iload 13
      // 0f3: aload 5
      // 0f5: ifnonnull 19c
      // 0f8: aload 0
      // 0f9: aload 5
      // 0fb: ifnonnull 0e9
      // 0fe: goto 10b
      // 101: ldc2_w 6616528533013997964
      // 104: lload 3
      // 105: invokedynamic Þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CJS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10a: athrow
      // 10b: getfield a/X7.s I
      // 10e: if_icmpgt 18d
      // 111: aload 0
      // 112: iload 10
      // 114: iload 13
      // 116: iload 11
      // 118: iload 6
      // 11a: iload 7
      // 11c: invokestatic a/CJS.L (La/X7;IIIII)Z
      // 11f: aload 5
      // 121: ifnonnull 19c
      // 124: goto 131
      // 127: ldc2_w 6616528533013997964
      // 12a: lload 3
      // 12b: invokedynamic Þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CJS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 130: athrow
      // 131: ifeq 18d
      // 134: goto 141
      // 137: ldc2_w 6616528533013997964
      // 13a: lload 3
      // 13b: invokedynamic Þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CJS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 140: athrow
      // 141: iload 12
      // 143: aload 5
      // 145: ifnonnull 181
      // 148: goto 155
      // 14b: ldc2_w 6616528533013997964
      // 14e: lload 3
      // 14f: invokedynamic Þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CJS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 154: athrow
      // 155: sipush 23359
      // 158: ldc2_w 4894555685273691627
      // 15b: lload 3
      // 15c: lxor
      // 15d: invokedynamic y (IJ)I bsm=a/CJS.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 162: if_icmpne 184
      // 165: goto 172
      // 168: ldc2_w 6616528533013997964
      // 16b: lload 3
      // 16c: invokedynamic Þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CJS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 171: athrow
      // 172: iload 13
      // 174: goto 181
      // 177: ldc2_w 6616528533013997964
      // 17a: lload 3
      // 17b: invokedynamic Þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CJS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 180: athrow
      // 181: goto 186
      // 184: iload 12
      // 186: istore 12
      // 188: aload 5
      // 18a: ifnull 231
      // 18d: iload 12
      // 18f: goto 19c
      // 192: ldc2_w 6616528533013997964
      // 195: lload 3
      // 196: invokedynamic Þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CJS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19b: athrow
      // 19c: aload 5
      // 19e: ifnonnull 22f
      // 1a1: sipush 23359
      // 1a4: ldc2_w 4894555685273691627
      // 1a7: lload 3
      // 1a8: lxor
      // 1a9: invokedynamic y (IJ)I bsm=a/CJS.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ae: if_icmpeq 222
      // 1b1: goto 1be
      // 1b4: ldc2_w 6616528533013997964
      // 1b7: lload 3
      // 1b8: invokedynamic Þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CJS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bd: athrow
      // 1be: iload 13
      // 1c0: aload 5
      // 1c2: ifnonnull 22f
      // 1c5: goto 1d2
      // 1c8: ldc2_w 6616528533013997964
      // 1cb: lload 3
      // 1cc: invokedynamic Þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CJS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d1: athrow
      // 1d2: iload 12
      // 1d4: isub
      // 1d5: bipush 3
      // 1d6: if_icmplt 222
      // 1d9: goto 1e6
      // 1dc: ldc2_w 6616528533013997964
      // 1df: lload 3
      // 1e0: invokedynamic Þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CJS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e5: athrow
      // 1e6: aload 1
      // 1e7: new a/vh
      // 1ea: dup
      // 1eb: getstatic a/CEH.W La/CEH;
      // 1ee: iload 10
      // 1f0: iload 12
      // 1f2: iload 11
      // 1f4: iload 10
      // 1f6: iload 6
      // 1f8: bipush 2
      // 1f9: imul
      // 1fa: iadd
      // 1fb: iload 13
      // 1fd: bipush 1
      // 1fe: isub
      // 1ff: iload 11
      // 201: iload 7
      // 203: bipush 2
      // 204: imul
      // 205: iadd
      // 206: iload 13
      // 208: iload 12
      // 20a: isub
      // 20b: bipush 0
      // 20c: invokespecial a/vh.<init> (La/CEH;IIIIIIIZ)V
      // 20f: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 214: pop
      // 215: goto 222
      // 218: ldc2_w 6616528533013997964
      // 21b: lload 3
      // 21c: invokedynamic Þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CJS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 221: athrow
      // 222: sipush 23359
      // 225: ldc2_w 4894555685273691627
      // 228: lload 3
      // 229: lxor
      // 22a: invokedynamic y (IJ)I bsm=a/CJS.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22f: istore 12
      // 231: iinc 13 1
      // 234: aload 5
      // 236: ifnull 0e6
      // 239: iinc 9 1
      // 23c: aload 5
      // 23e: ifnull 065
      // 241: iinc 8 1
      // 244: aload 5
      // 246: ifnull 050
      // 249: return
      // try (8 -> 12): 13 a/Pl
      // try (21 -> 25): 26 a/Pl
      // try (52 -> 59): 60 a/Pl
      // try (54 -> 65): 66 a/Pl
      // try (75 -> 81): 82 a/Pl
      // try (106 -> 112): 113 a/Pl
      // try (117 -> 128): 129 a/Pl
      // try (119 -> 134): 135 a/Pl
      // try (133 -> 142): 143 a/Pl
      // try (139 -> 153): 154 a/Pl
      // try (147 -> 159): 160 a/Pl
      // try (167 -> 170): 171 a/Pl
      // try (175 -> 183): 184 a/Pl
      // try (177 -> 191): 192 a/Pl
      // try (188 -> 200): 201 a/Pl
      // try (196 -> 232): 233 a/Pl
   }

   private static native boolean L(X7 var0, int var1, int var2, int var3, int var4, int var5);

   private static void u(X7 param0, List<vh> param1, boolean param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/CJS.a J
      // 003: ldc2_w 8605631939824
      // 006: lxor
      // 007: lstore 3
      // 008: ldc2_w -3038633177256904157
      // 00b: lload 3
      // 00c: invokedynamic Þ (JJ)Ljava/lang/String; bsm=a/CJS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: astore 5
      // 013: iload 2
      // 014: aload 5
      // 016: ifnonnull 02a
      // 019: ifeq 02d
      // 01c: goto 029
      // 01f: ldc2_w -3038572924006455414
      // 022: lload 3
      // 023: invokedynamic Þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CJS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 028: athrow
      // 029: bipush 0
      // 02a: goto 02e
      // 02d: bipush 1
      // 02e: istore 6
      // 030: iload 2
      // 031: aload 5
      // 033: ifnonnull 047
      // 036: ifeq 04a
      // 039: goto 046
      // 03c: ldc2_w -3038572924006455414
      // 03f: lload 3
      // 040: invokedynamic Þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CJS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 045: athrow
      // 046: bipush 1
      // 047: goto 04b
      // 04a: bipush 0
      // 04b: istore 7
      // 04d: aload 0
      // 04e: getfield a/X7.Y I
      // 051: istore 8
      // 053: iload 8
      // 055: aload 0
      // 056: getfield a/X7.s I
      // 059: if_icmpge 1f0
      // 05c: bipush 0
      // 05d: istore 9
      // 05f: iload 9
      // 061: sipush 17675
      // 064: ldc2_w 6278757716857714129
      // 067: lload 3
      // 068: lxor
      // 069: invokedynamic y (IJ)I bsm=a/CJS.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06e: if_icmpgt 1e8
      // 071: bipush -1
      // 072: aload 5
      // 074: ifnonnull 055
      // 077: istore 10
      // 079: bipush 0
      // 07a: istore 11
      // 07c: iload 11
      // 07e: sipush 866
      // 081: ldc2_w 2571738710131422132
      // 084: lload 3
      // 085: lxor
      // 086: invokedynamic y (IJ)I bsm=a/CJS.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08b: if_icmpgt 1e0
      // 08e: aload 0
      // 08f: getfield a/X7.S I
      // 092: aload 5
      // 094: ifnonnull 061
      // 097: iload 2
      // 098: aload 5
      // 09a: ifnonnull 0af
      // 09d: ifeq 0b2
      // 0a0: goto 0ad
      // 0a3: ldc2_w -3038572924006455414
      // 0a6: lload 3
      // 0a7: invokedynamic Þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CJS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ac: athrow
      // 0ad: iload 11
      // 0af: goto 0b4
      // 0b2: iload 9
      // 0b4: iadd
      // 0b5: istore 12
      // 0b7: aload 0
      // 0b8: getfield a/X7.p I
      // 0bb: iload 2
      // 0bc: aload 5
      // 0be: ifnonnull 0d3
      // 0c1: ifeq 0d6
      // 0c4: goto 0d1
      // 0c7: ldc2_w -3038572924006455414
      // 0ca: lload 3
      // 0cb: invokedynamic Þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CJS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d0: athrow
      // 0d1: iload 9
      // 0d3: goto 0d8
      // 0d6: iload 11
      // 0d8: iadd
      // 0d9: istore 13
      // 0db: iload 11
      // 0dd: aload 5
      // 0df: ifnonnull 170
      // 0e2: sipush 17675
      // 0e5: ldc2_w 6278757716857714129
      // 0e8: lload 3
      // 0e9: lxor
      // 0ea: invokedynamic y (IJ)I bsm=a/CJS.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ef: if_icmpgt 161
      // 0f2: goto 0ff
      // 0f5: ldc2_w -3038572924006455414
      // 0f8: lload 3
      // 0f9: invokedynamic Þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CJS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fe: athrow
      // 0ff: aload 0
      // 100: iload 12
      // 102: iload 8
      // 104: iload 13
      // 106: iload 6
      // 108: iload 7
      // 10a: invokestatic a/CJS.q (La/X7;IIIII)Z
      // 10d: aload 5
      // 10f: ifnonnull 170
      // 112: goto 11f
      // 115: ldc2_w -3038572924006455414
      // 118: lload 3
      // 119: invokedynamic Þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CJS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11e: athrow
      // 11f: ifeq 161
      // 122: goto 12f
      // 125: ldc2_w -3038572924006455414
      // 128: lload 3
      // 129: invokedynamic Þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CJS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12e: athrow
      // 12f: iload 10
      // 131: aload 5
      // 133: ifnonnull 155
      // 136: goto 143
      // 139: ldc2_w -3038572924006455414
      // 13c: lload 3
      // 13d: invokedynamic Þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CJS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 142: athrow
      // 143: ifge 158
      // 146: goto 153
      // 149: ldc2_w -3038572924006455414
      // 14c: lload 3
      // 14d: invokedynamic Þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CJS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 152: athrow
      // 153: iload 11
      // 155: goto 15a
      // 158: iload 10
      // 15a: istore 10
      // 15c: aload 5
      // 15e: ifnull 1d8
      // 161: iload 10
      // 163: goto 170
      // 166: ldc2_w -3038572924006455414
      // 169: lload 3
      // 16a: invokedynamic Þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CJS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16f: athrow
      // 170: aload 5
      // 172: ifnonnull 1d6
      // 175: iflt 1d5
      // 178: goto 185
      // 17b: ldc2_w -3038572924006455414
      // 17e: lload 3
      // 17f: invokedynamic Þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CJS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 184: athrow
      // 185: iload 11
      // 187: aload 5
      // 189: ifnonnull 1d6
      // 18c: goto 199
      // 18f: ldc2_w -3038572924006455414
      // 192: lload 3
      // 193: invokedynamic Þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CJS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 198: athrow
      // 199: iload 10
      // 19b: isub
      // 19c: bipush 3
      // 19d: if_icmplt 1d5
      // 1a0: goto 1ad
      // 1a3: ldc2_w -3038572924006455414
      // 1a6: lload 3
      // 1a7: invokedynamic Þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CJS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ac: athrow
      // 1ad: aload 1
      // 1ae: getstatic a/CEH.F La/CEH;
      // 1b1: aload 0
      // 1b2: iload 2
      // 1b3: iload 9
      // 1b5: iload 9
      // 1b7: iload 8
      // 1b9: iload 10
      // 1bb: iload 11
      // 1bd: bipush 1
      // 1be: isub
      // 1bf: invokestatic a/CJS.d (La/CEH;La/X7;ZIIIII)La/vh;
      // 1c2: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 1c7: pop
      // 1c8: goto 1d5
      // 1cb: ldc2_w -3038572924006455414
      // 1ce: lload 3
      // 1cf: invokedynamic Þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CJS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d4: athrow
      // 1d5: bipush -1
      // 1d6: istore 10
      // 1d8: iinc 11 1
      // 1db: aload 5
      // 1dd: ifnull 07c
      // 1e0: iinc 9 1
      // 1e3: aload 5
      // 1e5: ifnull 05f
      // 1e8: iinc 8 1
      // 1eb: aload 5
      // 1ed: ifnull 053
      // 1f0: return
      // try (8 -> 12): 13 a/Pl
      // try (21 -> 25): 26 a/Pl
      // try (67 -> 71): 72 a/Pl
      // try (81 -> 87): 88 a/Pl
      // try (97 -> 106): 107 a/Pl
      // try (100 -> 120): 121 a/Pl
      // try (111 -> 126): 127 a/Pl
      // try (125 -> 134): 135 a/Pl
      // try (131 -> 140): 141 a/Pl
      // try (149 -> 152): 153 a/Pl
      // try (157 -> 160): 161 a/Pl
      // try (159 -> 168): 169 a/Pl
      // try (165 -> 177): 178 a/Pl
      // try (173 -> 196): 197 a/Pl
   }

   private static native boolean q(X7 var0, int var1, int var2, int var3, int var4, int var5);

   private static void k(X7 param0, List<vh> param1, boolean param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/CJS.a J
      // 003: ldc2_w 23086806410020
      // 006: lxor
      // 007: lstore 3
      // 008: ldc2_w 8214715346073230839
      // 00b: lload 3
      // 00c: invokedynamic Þ (JJ)Ljava/lang/String; bsm=a/CJS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: astore 5
      // 013: iload 2
      // 014: aload 5
      // 016: ifnonnull 02a
      // 019: ifeq 02d
      // 01c: goto 029
      // 01f: ldc2_w 8214778109262430302
      // 022: lload 3
      // 023: invokedynamic Þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CJS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 028: athrow
      // 029: bipush 0
      // 02a: goto 02e
      // 02d: bipush 1
      // 02e: istore 6
      // 030: iload 2
      // 031: aload 5
      // 033: ifnonnull 047
      // 036: ifeq 04a
      // 039: goto 046
      // 03c: ldc2_w 8214778109262430302
      // 03f: lload 3
      // 040: invokedynamic Þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CJS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 045: athrow
      // 046: bipush 1
      // 047: goto 04b
      // 04a: bipush 0
      // 04b: istore 7
      // 04d: aload 0
      // 04e: getfield a/X7.Y I
      // 051: istore 8
      // 053: iload 8
      // 055: aload 0
      // 056: getfield a/X7.s I
      // 059: if_icmpge 1ff
      // 05c: bipush 0
      // 05d: istore 9
      // 05f: iload 9
      // 061: sipush 26652
      // 064: ldc2_w 1083556935088537375
      // 067: lload 3
      // 068: lxor
      // 069: invokedynamic y (IJ)I bsm=a/CJS.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06e: if_icmpgt 1f7
      // 071: bipush -1
      // 072: aload 5
      // 074: ifnonnull 055
      // 077: istore 10
      // 079: bipush 0
      // 07a: istore 11
      // 07c: iload 11
      // 07e: sipush 866
      // 081: ldc2_w 2571755050724922464
      // 084: lload 3
      // 085: lxor
      // 086: invokedynamic y (IJ)I bsm=a/CJS.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08b: if_icmpgt 1ef
      // 08e: aload 5
      // 090: ifnonnull 1f2
      // 093: aload 0
      // 094: getfield a/X7.S I
      // 097: iload 2
      // 098: aload 5
      // 09a: ifnonnull 0bc
      // 09d: goto 0aa
      // 0a0: ldc2_w 8214778109262430302
      // 0a3: lload 3
      // 0a4: invokedynamic Þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CJS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a9: athrow
      // 0aa: ifeq 0bf
      // 0ad: goto 0ba
      // 0b0: ldc2_w 8214778109262430302
      // 0b3: lload 3
      // 0b4: invokedynamic Þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CJS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b9: athrow
      // 0ba: iload 11
      // 0bc: goto 0c1
      // 0bf: iload 9
      // 0c1: iadd
      // 0c2: istore 12
      // 0c4: aload 0
      // 0c5: getfield a/X7.p I
      // 0c8: iload 2
      // 0c9: aload 5
      // 0cb: ifnonnull 0e0
      // 0ce: ifeq 0e3
      // 0d1: goto 0de
      // 0d4: ldc2_w 8214778109262430302
      // 0d7: lload 3
      // 0d8: invokedynamic Þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CJS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dd: athrow
      // 0de: iload 9
      // 0e0: goto 0e5
      // 0e3: iload 11
      // 0e5: iadd
      // 0e6: istore 13
      // 0e8: iload 11
      // 0ea: aload 5
      // 0ec: ifnonnull 17d
      // 0ef: sipush 17675
      // 0f2: ldc2_w 6278778520995648005
      // 0f5: lload 3
      // 0f6: lxor
      // 0f7: invokedynamic y (IJ)I bsm=a/CJS.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fc: if_icmpgt 16e
      // 0ff: goto 10c
      // 102: ldc2_w 8214778109262430302
      // 105: lload 3
      // 106: invokedynamic Þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CJS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10b: athrow
      // 10c: aload 0
      // 10d: iload 12
      // 10f: iload 8
      // 111: iload 13
      // 113: iload 6
      // 115: iload 7
      // 117: invokestatic a/CJS.t (La/X7;IIIII)Z
      // 11a: aload 5
      // 11c: ifnonnull 17d
      // 11f: goto 12c
      // 122: ldc2_w 8214778109262430302
      // 125: lload 3
      // 126: invokedynamic Þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CJS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12b: athrow
      // 12c: ifeq 16e
      // 12f: goto 13c
      // 132: ldc2_w 8214778109262430302
      // 135: lload 3
      // 136: invokedynamic Þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CJS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13b: athrow
      // 13c: iload 10
      // 13e: aload 5
      // 140: ifnonnull 162
      // 143: goto 150
      // 146: ldc2_w 8214778109262430302
      // 149: lload 3
      // 14a: invokedynamic Þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CJS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14f: athrow
      // 150: ifge 165
      // 153: goto 160
      // 156: ldc2_w 8214778109262430302
      // 159: lload 3
      // 15a: invokedynamic Þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CJS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15f: athrow
      // 160: iload 11
      // 162: goto 167
      // 165: iload 10
      // 167: istore 10
      // 169: aload 5
      // 16b: ifnull 1e7
      // 16e: iload 10
      // 170: goto 17d
      // 173: ldc2_w 8214778109262430302
      // 176: lload 3
      // 177: invokedynamic Þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CJS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17c: athrow
      // 17d: aload 5
      // 17f: ifnonnull 1e5
      // 182: iflt 1e4
      // 185: goto 192
      // 188: ldc2_w 8214778109262430302
      // 18b: lload 3
      // 18c: invokedynamic Þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CJS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 191: athrow
      // 192: iload 11
      // 194: aload 5
      // 196: ifnonnull 1e5
      // 199: goto 1a6
      // 19c: ldc2_w 8214778109262430302
      // 19f: lload 3
      // 1a0: invokedynamic Þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CJS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a5: athrow
      // 1a6: iload 10
      // 1a8: isub
      // 1a9: bipush 3
      // 1aa: if_icmplt 1e4
      // 1ad: goto 1ba
      // 1b0: ldc2_w 8214778109262430302
      // 1b3: lload 3
      // 1b4: invokedynamic Þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CJS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b9: athrow
      // 1ba: aload 1
      // 1bb: getstatic a/CEH.j La/CEH;
      // 1be: aload 0
      // 1bf: iload 2
      // 1c0: iload 9
      // 1c2: iload 9
      // 1c4: bipush 1
      // 1c5: iadd
      // 1c6: iload 8
      // 1c8: iload 10
      // 1ca: iload 11
      // 1cc: bipush 1
      // 1cd: isub
      // 1ce: invokestatic a/CJS.d (La/CEH;La/X7;ZIIIII)La/vh;
      // 1d1: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 1d6: pop
      // 1d7: goto 1e4
      // 1da: ldc2_w 8214778109262430302
      // 1dd: lload 3
      // 1de: invokedynamic Þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CJS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e3: athrow
      // 1e4: bipush -1
      // 1e5: istore 10
      // 1e7: iinc 11 1
      // 1ea: aload 5
      // 1ec: ifnull 07c
      // 1ef: iinc 9 1
      // 1f2: aload 5
      // 1f4: ifnull 05f
      // 1f7: iinc 8 1
      // 1fa: aload 5
      // 1fc: ifnull 053
      // 1ff: return
      // try (8 -> 12): 13 a/Pl
      // try (21 -> 25): 26 a/Pl
      // try (63 -> 70): 71 a/Pl
      // try (65 -> 76): 77 a/Pl
      // try (86 -> 92): 93 a/Pl
      // try (102 -> 111): 112 a/Pl
      // try (105 -> 125): 126 a/Pl
      // try (116 -> 131): 132 a/Pl
      // try (130 -> 139): 140 a/Pl
      // try (136 -> 145): 146 a/Pl
      // try (154 -> 157): 158 a/Pl
      // try (162 -> 165): 166 a/Pl
      // try (164 -> 173): 174 a/Pl
      // try (170 -> 182): 183 a/Pl
      // try (178 -> 203): 204 a/Pl
   }

   private static native boolean t(X7 var0, int var1, int var2, int var3, int var4, int var5);

   private static vh d(CEH param0, X7 param1, boolean param2, int param3, int param4, int param5, int param6, int param7) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/CJS.a J
      // 003: ldc2_w 55777217617920
      // 006: lxor
      // 007: lstore 8
      // 009: ldc2_w 8152832886223806163
      // 00c: lload 8
      // 00e: invokedynamic Þ (JJ)Ljava/lang/String; bsm=a/CJS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 013: astore 10
      // 015: aload 1
      // 016: getfield a/X7.S I
      // 019: iload 2
      // 01a: aload 10
      // 01c: ifnonnull 032
      // 01f: ifeq 035
      // 022: goto 030
      // 025: ldc2_w 8152895690765566842
      // 028: lload 8
      // 02a: invokedynamic Þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CJS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02f: athrow
      // 030: iload 6
      // 032: goto 036
      // 035: iload 3
      // 036: iadd
      // 037: istore 11
      // 039: aload 1
      // 03a: getfield a/X7.S I
      // 03d: iload 2
      // 03e: aload 10
      // 040: ifnonnull 056
      // 043: ifeq 059
      // 046: goto 054
      // 049: ldc2_w 8152895690765566842
      // 04c: lload 8
      // 04e: invokedynamic Þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CJS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 053: athrow
      // 054: iload 7
      // 056: goto 05b
      // 059: iload 4
      // 05b: iadd
      // 05c: istore 12
      // 05e: aload 1
      // 05f: getfield a/X7.p I
      // 062: iload 2
      // 063: aload 10
      // 065: ifnonnull 07a
      // 068: ifeq 07d
      // 06b: goto 079
      // 06e: ldc2_w 8152895690765566842
      // 071: lload 8
      // 073: invokedynamic Þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CJS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 078: athrow
      // 079: iload 3
      // 07a: goto 07f
      // 07d: iload 6
      // 07f: iadd
      // 080: istore 13
      // 082: aload 1
      // 083: getfield a/X7.p I
      // 086: iload 2
      // 087: aload 10
      // 089: ifnonnull 09f
      // 08c: ifeq 0a2
      // 08f: goto 09d
      // 092: ldc2_w 8152895690765566842
      // 095: lload 8
      // 097: invokedynamic Þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CJS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09c: athrow
      // 09d: iload 4
      // 09f: goto 0a4
      // 0a2: iload 7
      // 0a4: iadd
      // 0a5: istore 14
      // 0a7: iload 6
      // 0a9: aload 10
      // 0ab: ifnonnull 102
      // 0ae: ifeq 0f3
      // 0b1: goto 0bf
      // 0b4: ldc2_w 8152895690765566842
      // 0b7: lload 8
      // 0b9: invokedynamic Þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CJS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0be: athrow
      // 0bf: iload 7
      // 0c1: aload 10
      // 0c3: ifnonnull 102
      // 0c6: goto 0d4
      // 0c9: ldc2_w 8152895690765566842
      // 0cc: lload 8
      // 0ce: invokedynamic Þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CJS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d3: athrow
      // 0d4: sipush 17675
      // 0d7: ldc2_w 6278745248610341153
      // 0da: lload 8
      // 0dc: lxor
      // 0dd: invokedynamic y (IJ)I bsm=a/CJS.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e2: if_icmpne 105
      // 0e5: goto 0f3
      // 0e8: ldc2_w 8152895690765566842
      // 0eb: lload 8
      // 0ed: invokedynamic Þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CJS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f2: athrow
      // 0f3: bipush 1
      // 0f4: goto 102
      // 0f7: ldc2_w 8152895690765566842
      // 0fa: lload 8
      // 0fc: invokedynamic Þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CJS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 101: athrow
      // 102: goto 106
      // 105: bipush 0
      // 106: istore 15
      // 108: new a/vh
      // 10b: dup
      // 10c: aload 0
      // 10d: iload 11
      // 10f: iload 5
      // 111: iload 13
      // 113: iload 12
      // 115: iload 5
      // 117: bipush 1
      // 118: iadd
      // 119: iload 14
      // 11b: iload 7
      // 11d: iload 6
      // 11f: isub
      // 120: bipush 1
      // 121: iadd
      // 122: iload 15
      // 124: invokespecial a/vh.<init> (La/CEH;IIIIIIIZ)V
      // 127: areturn
      // try (8 -> 14): 15 a/Pl
      // try (24 -> 30): 31 a/Pl
      // try (40 -> 46): 47 a/Pl
      // try (56 -> 62): 63 a/Pl
      // try (72 -> 76): 77 a/Pl
      // try (75 -> 84): 85 a/Pl
      // try (81 -> 95): 96 a/Pl
      // try (89 -> 101): 102 a/Pl
   }

   public static void s(String var0) {
      g = var0;
   }

   public static String p() {
      return g;
   }

   static {
      Loader.initClass(CJS.class);
      _8bbb88377ec44874c01004bc4cc2ce8c();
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

   private static Method d(long var0, long var2) {
      int var4 = a(var0, var2);
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = f[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      int var11 = -1;
      int var12 = var9;

      do {
         var11++;
         var12++;
      } while ((var12 = var6.indexOf(8, var12)) > -1);

      int var13;
      Class[] var14 = new Class[var13 = var11 - 1];
      Class var15 = null;
      var12 = var9 + 1;

      for (int var16 = 0; var16 < var11; var16++) {
         int var17 = var6.indexOf(8, var12);
         var15 = b(Long.parseLong(var6.substring(var12, var17), 36), 0L);
         if (var16 < var13) {
            var14[var16] = var15;
         }

         var12 = var17 + 1;
      }

      Class var23 = var8;

      while (true) {
         Method var26 = a(var23, var10, var15, var13, var14);
         if (var26 != null) {
            e[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(1353473662556318L, 0L);
            break;
         }
      }

      var23 = var8;

      while (true) {
         Class[] var27;
         if ((var27 = var23.getInterfaces()) != null) {
            for (int var18 = 0; var18 < var27.length; var18++) {
               Method var19 = b(var27[var18], var10, var15, var13, var14);
               if (var19 != null) {
                  e[var4] = new SimpleImmutableEntry<>(var19, var8);
                  return var19;
               }
            }
         }

         if (var23.getName().equals("java.lang.Object")) {
            StringBuffer var28 = new StringBuffer();
            var28.append("NoSuchMethodException in ").append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
            int var29 = 0;

            while (var29 < var13) {
               var28.append(var14[var29].getName());
               if (++var29 < var13) {
                  var28.append(", ");
               }
            }

            var28.append(')');
            throw new RuntimeException(var28.toString());
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(1353473662556318L, 0L);
         }
      }
   }

   private static native MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6);

   private static native Object a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4);

   private static native CallSite b(Lookup var0, String var1, MethodType var2);

   private static native void _8bbb88377ec44874c01004bc4cc2ce8c();
}
