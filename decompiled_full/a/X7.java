package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.BitSet;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;
import native.Loader;

class X7 {
   private final dw q;
   private final wH O;
   private final int S;
   private final int p;
   private final int Y;
   private final int s;
   private final BitSet k;
   private static long a;
   private static long[] b;
   private static ConcurrentMap c;
   private static Map d;
   private static Object[] e;
   private static String[] f;

   private X7(dw var1, M var2, wH var3) {
      long var4 = a ^ 26786582115739L;
      super();
      this.q = var1;
      this.O = var3;
      this.S = b<"Ì">(var2, -1837257935781695380L, var4);
      this.p = b<"Ì">(var2, -1837462127109727758L, var4);
      this.Y = b<"Ì">(var1, -1835237158729009203L, var4);
      this.s = b<"Ì">(var1, -1836834234227313278L, var4);
      this.k = new BitSet(this.s - this.Y + 1 << a<"n">(32720, 1903422605095933643L ^ var4));
   }

   private native void q(int var1, int var2, int var3, i9 var4);

   private boolean h(int param1, int param2, int param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/X7.a J
      // 003: ldc2_w 109675731592148
      // 006: lxor
      // 007: lstore 4
      // 009: ldc2_w 8128695942085840439
      // 00c: lload 4
      // 00e: invokedynamic À (JJ)Ljava/lang/String; bsm=a/X7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 013: iload 1
      // 014: aload 0
      // 015: getfield a/X7.S I
      // 018: isub
      // 019: istore 7
      // 01b: astore 6
      // 01d: iload 3
      // 01e: aload 0
      // 01f: getfield a/X7.p I
      // 022: isub
      // 023: istore 8
      // 025: iload 7
      // 027: aload 6
      // 029: ifnonnull 12c
      // 02c: iflt 11d
      // 02f: goto 03d
      // 032: ldc2_w 8128729103963766425
      // 035: lload 4
      // 037: invokedynamic À (Ljava/lang/Object;JJ)La/Pl; bsm=a/X7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03c: athrow
      // 03d: iload 7
      // 03f: aload 6
      // 041: ifnonnull 12c
      // 044: goto 052
      // 047: ldc2_w 8128729103963766425
      // 04a: lload 4
      // 04c: invokedynamic À (Ljava/lang/Object;JJ)La/Pl; bsm=a/X7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 051: athrow
      // 052: sipush 7313
      // 055: ldc2_w 801039597064643524
      // 058: lload 4
      // 05a: lxor
      // 05b: invokedynamic n (IJ)I bsm=a/X7.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 060: if_icmpgt 11d
      // 063: goto 071
      // 066: ldc2_w 8128729103963766425
      // 069: lload 4
      // 06b: invokedynamic À (Ljava/lang/Object;JJ)La/Pl; bsm=a/X7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 070: athrow
      // 071: iload 8
      // 073: aload 6
      // 075: ifnonnull 12c
      // 078: goto 086
      // 07b: ldc2_w 8128729103963766425
      // 07e: lload 4
      // 080: invokedynamic À (Ljava/lang/Object;JJ)La/Pl; bsm=a/X7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 085: athrow
      // 086: iflt 11d
      // 089: goto 097
      // 08c: ldc2_w 8128729103963766425
      // 08f: lload 4
      // 091: invokedynamic À (Ljava/lang/Object;JJ)La/Pl; bsm=a/X7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 096: athrow
      // 097: iload 8
      // 099: aload 6
      // 09b: ifnonnull 12c
      // 09e: goto 0ac
      // 0a1: ldc2_w 8128729103963766425
      // 0a4: lload 4
      // 0a6: invokedynamic À (Ljava/lang/Object;JJ)La/Pl; bsm=a/X7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ab: athrow
      // 0ac: sipush 7313
      // 0af: ldc2_w 801039597064643524
      // 0b2: lload 4
      // 0b4: lxor
      // 0b5: invokedynamic n (IJ)I bsm=a/X7.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ba: if_icmpgt 11d
      // 0bd: goto 0cb
      // 0c0: ldc2_w 8128729103963766425
      // 0c3: lload 4
      // 0c5: invokedynamic À (Ljava/lang/Object;JJ)La/Pl; bsm=a/X7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ca: athrow
      // 0cb: iload 2
      // 0cc: aload 6
      // 0ce: ifnonnull 12c
      // 0d1: goto 0df
      // 0d4: ldc2_w 8128729103963766425
      // 0d7: lload 4
      // 0d9: invokedynamic À (Ljava/lang/Object;JJ)La/Pl; bsm=a/X7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0de: athrow
      // 0df: aload 0
      // 0e0: getfield a/X7.Y I
      // 0e3: if_icmplt 11d
      // 0e6: goto 0f4
      // 0e9: ldc2_w 8128729103963766425
      // 0ec: lload 4
      // 0ee: invokedynamic À (Ljava/lang/Object;JJ)La/Pl; bsm=a/X7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f3: athrow
      // 0f4: iload 2
      // 0f5: aload 6
      // 0f7: ifnonnull 13d
      // 0fa: goto 108
      // 0fd: ldc2_w 8128729103963766425
      // 100: lload 4
      // 102: invokedynamic À (Ljava/lang/Object;JJ)La/Pl; bsm=a/X7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 107: athrow
      // 108: aload 0
      // 109: getfield a/X7.s I
      // 10c: if_icmple 12d
      // 10f: goto 11d
      // 112: ldc2_w 8128729103963766425
      // 115: lload 4
      // 117: invokedynamic À (Ljava/lang/Object;JJ)La/Pl; bsm=a/X7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11c: athrow
      // 11d: bipush 0
      // 11e: goto 12c
      // 121: ldc2_w 8128729103963766425
      // 124: lload 4
      // 126: invokedynamic À (Ljava/lang/Object;JJ)La/Pl; bsm=a/X7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12b: athrow
      // 12c: ireturn
      // 12d: aload 0
      // 12e: getfield a/X7.k Ljava/util/BitSet;
      // 131: aload 0
      // 132: iload 7
      // 134: iload 2
      // 135: iload 8
      // 137: invokevirtual a/X7.O (III)I
      // 13a: invokevirtual java/util/BitSet.get (I)Z
      // 13d: ireturn
      // try (18 -> 22): 23 a/Pl
      // try (21 -> 30): 31 a/Pl
      // try (27 -> 41): 42 a/Pl
      // try (35 -> 49): 50 a/Pl
      // try (46 -> 55): 56 a/Pl
      // try (54 -> 63): 64 a/Pl
      // try (60 -> 74): 75 a/Pl
      // try (68 -> 82): 83 a/Pl
      // try (79 -> 90): 91 a/Pl
      // try (87 -> 98): 99 a/Pl
      // try (95 -> 106): 107 a/Pl
      // try (103 -> 112): 113 a/Pl
   }

   private boolean e(int param1, int param2, int param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/X7.a J
      // 003: ldc2_w 9627953115512
      // 006: lxor
      // 007: lstore 4
      // 009: ldc2_w 7089376760266202267
      // 00c: lload 4
      // 00e: invokedynamic À (JJ)Ljava/lang/String; bsm=a/X7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 013: astore 6
      // 015: aload 0
      // 016: getfield a/X7.q La/dw;
      // 019: iload 1
      // 01a: iload 3
      // 01b: ldc2_w 7089444897224703017
      // 01e: lload 4
      // 020: invokedynamic Ì (Ljava/lang/Object;IIJJ)Z bsm=a/X7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 025: aload 6
      // 027: ifnonnull 073
      // 02a: ifeq 064
      // 02d: goto 03b
      // 030: ldc2_w 7089623982778854453
      // 033: lload 4
      // 035: invokedynamic À (Ljava/lang/Object;JJ)La/Pl; bsm=a/X7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03a: athrow
      // 03b: iload 2
      // 03c: aload 6
      // 03e: ifnonnull 075
      // 041: goto 04f
      // 044: ldc2_w 7089623982778854453
      // 047: lload 4
      // 049: invokedynamic À (Ljava/lang/Object;JJ)La/Pl; bsm=a/X7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04e: athrow
      // 04f: aload 0
      // 050: getfield a/X7.Y I
      // 053: if_icmpge 074
      // 056: goto 064
      // 059: ldc2_w 7089623982778854453
      // 05c: lload 4
      // 05e: invokedynamic À (Ljava/lang/Object;JJ)La/Pl; bsm=a/X7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 063: athrow
      // 064: bipush 1
      // 065: goto 073
      // 068: ldc2_w 7089623982778854453
      // 06b: lload 4
      // 06d: invokedynamic À (Ljava/lang/Object;JJ)La/Pl; bsm=a/X7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 072: athrow
      // 073: ireturn
      // 074: iload 2
      // 075: aload 6
      // 077: ifnonnull 09e
      // 07a: aload 0
      // 07b: getfield a/X7.s I
      // 07e: if_icmple 09f
      // 081: goto 08f
      // 084: ldc2_w 7089623982778854453
      // 087: lload 4
      // 089: invokedynamic À (Ljava/lang/Object;JJ)La/Pl; bsm=a/X7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08e: athrow
      // 08f: bipush 0
      // 090: goto 09e
      // 093: ldc2_w 7089623982778854453
      // 096: lload 4
      // 098: invokedynamic À (Ljava/lang/Object;JJ)La/Pl; bsm=a/X7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09d: athrow
      // 09e: ireturn
      // 09f: aload 0
      // 0a0: getfield a/X7.q La/dw;
      // 0a3: iload 1
      // 0a4: iload 2
      // 0a5: iload 3
      // 0a6: ldc2_w 7089754977771890209
      // 0a9: lload 4
      // 0ab: invokedynamic Ì (Ljava/lang/Object;IIIJJ)La/i9; bsm=a/X7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b0: astore 7
      // 0b2: aload 0
      // 0b3: getfield a/X7.O La/wH;
      // 0b6: aload 7
      // 0b8: ldc2_w 7089834332312999782
      // 0bb: lload 4
      // 0bd: invokedynamic Ç (JJ)La/dT; bsm=a/X7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c2: ldc2_w 7089999309014329586
      // 0c5: lload 4
      // 0c7: invokedynamic Ì (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/X7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cc: aload 6
      // 0ce: ifnonnull 106
      // 0d1: ifeq 120
      // 0d4: goto 0e2
      // 0d7: ldc2_w 7089623982778854453
      // 0da: lload 4
      // 0dc: invokedynamic À (Ljava/lang/Object;JJ)La/Pl; bsm=a/X7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e1: athrow
      // 0e2: aload 7
      // 0e4: ldc2_w 7089248443380023373
      // 0e7: lload 4
      // 0e9: invokedynamic Ç (JJ)La/CPl; bsm=a/X7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ee: ldc2_w 7089312977672653489
      // 0f1: lload 4
      // 0f3: invokedynamic Ì (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/X7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f8: goto 106
      // 0fb: ldc2_w 7089623982778854453
      // 0fe: lload 4
      // 100: invokedynamic À (Ljava/lang/Object;JJ)La/Pl; bsm=a/X7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 105: athrow
      // 106: aload 6
      // 108: ifnonnull 11d
      // 10b: ifne 120
      // 10e: goto 11c
      // 111: ldc2_w 7089623982778854453
      // 114: lload 4
      // 116: invokedynamic À (Ljava/lang/Object;JJ)La/Pl; bsm=a/X7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11b: athrow
      // 11c: bipush 1
      // 11d: goto 121
      // 120: bipush 0
      // 121: ireturn
      // try (8 -> 18): 19 a/Pl
      // try (17 -> 26): 27 a/Pl
      // try (23 -> 34): 35 a/Pl
      // try (31 -> 40): 41 a/Pl
      // try (47 -> 52): 53 a/Pl
      // try (49 -> 58): 59 a/Pl
      // try (73 -> 85): 86 a/Pl
      // try (84 -> 97): 98 a/Pl
      // try (102 -> 105): 106 a/Pl
   }

   private native int O(int var1, int var2, int var3);

   static {
      Loader.initClass(X7.class);
      _978d6af264500b7d6ed613fa529e3c04();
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

   private static native void _978d6af264500b7d6ed613fa529e3c04();
}
