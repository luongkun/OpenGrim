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
import native.Loader;
import org.jspecify.annotations.Nullable;

public class fO {
   private static int Q;
   private static int p;
   private static int b;
   private static int r;
   private final Rx O;
   private final ST R;
   private final ov D;
   private final Tn c;
   private cE N = cE.u;
   private final List<wX> t = new ArrayList<>(3);
   private int V;
   private int n;
   private static long a;
   private static long[] d;
   private static ConcurrentMap e;
   private static Map f;
   private static Object[] g;
   private static String[] h;

   fO(Rx var1, ST var2, ov var3, Tn var4) {
      this.O = Objects.requireNonNull(var1, null);
      this.R = Objects.requireNonNull(var2, null);
      this.D = Objects.requireNonNull(var3, null);
      this.c = Objects.requireNonNull(var4, null);
   }

   native boolean n(Object[] var1);

   native @Nullable tM p(Object[] var1);

   native @Nullable tM d(Object[] var1);

   native boolean F(Object[] var1);

   native void A(Object[] var1);

   private native void y(Object[] var1);

   private native @Nullable tM v(Object[] var1);

   private native @Nullable tM Y(Object[] var1);

   private native boolean f(Object[] var1);

   private @Nullable List m(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 2
      // 003: aaload
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 3
      // 00b: dup
      // 00c: bipush 0
      // 00d: aaload
      // 00e: checkcast a/bf
      // 011: astore 5
      // 013: dup
      // 014: bipush 1
      // 015: aaload
      // 016: checkcast a/tt
      // 019: astore 2
      // 01a: pop
      // 01b: getstatic a/fO.a J
      // 01e: lload 3
      // 01f: lxor
      // 020: lstore 3
      // 021: lload 3
      // 022: dup2
      // 023: ldc2_w 73133750350939
      // 026: lxor
      // 027: lstore 6
      // 029: pop2
      // 02a: aload 2
      // 02b: ldc2_w -7495440020696513439
      // 02e: lload 3
      // 02f: invokedynamic i (Ljava/lang/Object;JJ)La/W5; bsm=a/fO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 034: astore 9
      // 036: aload 9
      // 038: dconst_1
      // 039: ldc2_w -7501134432440203753
      // 03c: lload 3
      // 03d: invokedynamic i (Ljava/lang/Object;DJJ)La/W5; bsm=a/fO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 042: astore 10
      // 044: aload 9
      // 046: ldc2_w 6.0
      // 049: ldc2_w -7501134432440203753
      // 04c: lload 3
      // 04d: invokedynamic i (Ljava/lang/Object;DJJ)La/W5; bsm=a/fO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 052: astore 11
      // 054: aload 0
      // 055: getfield a/fO.R La/ST;
      // 058: ldc2_w -7502894055925901352
      // 05b: lload 3
      // 05c: invokedynamic i (Ljava/lang/Object;JJ)La/mz; bsm=a/fO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 061: astore 12
      // 063: aconst_null
      // 064: astore 13
      // 066: ldc2_w -7495746276945121518
      // 069: lload 3
      // 06a: invokedynamic X (JJ)[Ljava/lang/String; bsm=a/fO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06f: ldc2_w Infinity
      // 072: dstore 14
      // 074: astore 8
      // 076: aload 11
      // 078: ldc2_w -7494998427278220061
      // 07b: lload 3
      // 07c: invokedynamic ú (Ljava/lang/Object;JJ)D bsm=a/fO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 081: invokestatic java/lang/Math.floor (D)D
      // 084: d2i
      // 085: istore 16
      // 087: iload 16
      // 089: i2d
      // 08a: aload 11
      // 08c: ldc2_w -7495953537780889378
      // 08f: lload 3
      // 090: invokedynamic ú (Ljava/lang/Object;JJ)D bsm=a/fO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 095: dcmpg
      // 096: ifge 231
      // 099: aload 11
      // 09b: ldc2_w -7502678253786280101
      // 09e: lload 3
      // 09f: invokedynamic ú (Ljava/lang/Object;JJ)D bsm=a/fO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a4: invokestatic java/lang/Math.floor (D)D
      // 0a7: d2i
      // 0a8: istore 17
      // 0aa: iload 17
      // 0ac: i2d
      // 0ad: aload 11
      // 0af: ldc2_w -7502528533404802683
      // 0b2: lload 3
      // 0b3: invokedynamic ú (Ljava/lang/Object;JJ)D bsm=a/fO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b8: dcmpg
      // 0b9: ifge 221
      // 0bc: aload 11
      // 0be: ldc2_w -7494851429554994314
      // 0c1: lload 3
      // 0c2: invokedynamic ú (Ljava/lang/Object;JJ)D bsm=a/fO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c7: aload 8
      // 0c9: ifnonnull 08a
      // 0cc: invokestatic java/lang/Math.floor (D)D
      // 0cf: lconst_1
      // 0d0: lload 3
      // 0d1: lcmp
      // 0d2: ifge 0a7
      // 0d5: d2i
      // 0d6: istore 18
      // 0d8: iload 18
      // 0da: i2d
      // 0db: aload 11
      // 0dd: ldc2_w -7501664764463112241
      // 0e0: lload 3
      // 0e1: invokedynamic ú (Ljava/lang/Object;JJ)D bsm=a/fO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e6: dcmpg
      // 0e7: ifge 213
      // 0ea: aload 8
      // 0ec: lconst_0
      // 0ed: lload 3
      // 0ee: lcmp
      // 0ef: ifgt 21e
      // 0f2: ifnonnull 21c
      // 0f5: ldc2_w -7501397528312653814
      // 0f8: lload 3
      // 0f9: invokedynamic Â (JJ)La/iq; bsm=a/fO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fe: ldc2_w -7496004846617687535
      // 101: lload 3
      // 102: invokedynamic Â (JJ)La/iq; bsm=a/fO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 107: invokestatic java/util/List.of (Ljava/lang/Object;Ljava/lang/Object;)Ljava/util/List;
      // 10a: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 10f: astore 19
      // 111: aload 19
      // 113: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 118: ifeq 203
      // 11b: aload 19
      // 11d: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 122: checkcast a/iq
      // 125: astore 20
      // 127: aload 8
      // 129: lconst_0
      // 12a: lload 3
      // 12b: lcmp
      // 12c: ifgt 210
      // 12f: ifnonnull 20e
      // 132: new a/wX
      // 135: dup
      // 136: iload 18
      // 138: iload 16
      // 13a: iload 17
      // 13c: invokespecial a/wX.<init> (III)V
      // 13f: astore 21
      // 141: aload 21
      // 143: aload 21
      // 145: aload 20
      // 147: ldc2_w -7501224271648670040
      // 14a: lload 3
      // 14b: invokedynamic i (Ljava/lang/Object;Ljava/lang/Object;JJ)La/wX; bsm=a/fO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 150: aload 21
      // 152: aload 20
      // 154: bipush 2
      // 155: ldc2_w -7502454516062988040
      // 158: lload 3
      // 159: invokedynamic i (Ljava/lang/Object;Ljava/lang/Object;IJJ)La/wX; bsm=a/fO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15e: invokestatic java/util/List.of (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/util/List;
      // 161: astore 22
      // 163: lload 6
      // 165: aload 5
      // 167: aload 2
      // 168: aload 10
      // 16a: aload 11
      // 16c: aload 22
      // 16e: aload 20
      // 170: bipush 7
      // 172: anewarray 4
      // 175: dup_x1
      // 176: swap
      // 177: bipush 6
      // 179: swap
      // 17a: aastore
      // 17b: dup_x1
      // 17c: swap
      // 17d: bipush 5
      // 17e: swap
      // 17f: aastore
      // 180: dup_x1
      // 181: swap
      // 182: bipush 4
      // 183: swap
      // 184: aastore
      // 185: dup_x1
      // 186: swap
      // 187: bipush 3
      // 188: swap
      // 189: aastore
      // 18a: dup_x1
      // 18b: swap
      // 18c: bipush 2
      // 18d: swap
      // 18e: aastore
      // 18f: dup_x1
      // 190: swap
      // 191: bipush 1
      // 192: swap
      // 193: aastore
      // 194: dup_x2
      // 195: dup_x2
      // 196: pop
      // 197: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 19a: bipush 0
      // 19b: swap
      // 19c: aastore
      // 19d: ldc2_w -7501777948052636155
      // 1a0: lload 3
      // 1a1: invokedynamic X (Ljava/lang/Object;JJ)Z bsm=a/fO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a6: ifne 1bb
      // 1a9: aload 8
      // 1ab: ifnull 111
      // 1ae: goto 1bb
      // 1b1: ldc2_w -7500801187626220537
      // 1b4: lload 3
      // 1b5: invokedynamic X (Ljava/lang/Object;JJ)La/Pl; bsm=a/fO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ba: athrow
      // 1bb: aload 12
      // 1bd: aload 22
      // 1bf: bipush 1
      // 1c0: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 1c5: checkcast a/wq
      // 1c8: ldc2_w -7494951535109740433
      // 1cb: lload 3
      // 1cc: invokedynamic X (Ljava/lang/Object;JJ)La/mz; bsm=a/fO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d1: ldc2_w -7495374689736897572
      // 1d4: lload 3
      // 1d5: invokedynamic i (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=a/fO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1da: dstore 23
      // 1dc: aload 8
      // 1de: ifnonnull 1fa
      // 1e1: dload 23
      // 1e3: dload 14
      // 1e5: dcmpg
      // 1e6: ifge 1fe
      // 1e9: goto 1f6
      // 1ec: ldc2_w -7500801187626220537
      // 1ef: lload 3
      // 1f0: invokedynamic X (Ljava/lang/Object;JJ)La/Pl; bsm=a/fO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f5: athrow
      // 1f6: aload 22
      // 1f8: astore 13
      // 1fa: dload 23
      // 1fc: dstore 14
      // 1fe: aload 8
      // 200: ifnull 111
      // 203: lload 3
      // 204: ldc2_w 8104668648163741730
      // 207: lcmp
      // 208: ifge 20e
      // 20b: iinc 18 1
      // 20e: aload 8
      // 210: ifnull 0d8
      // 213: lload 3
      // 214: lconst_1
      // 215: lcmp
      // 216: ifle 21c
      // 219: iinc 17 1
      // 21c: aload 8
      // 21e: ifnull 0aa
      // 221: ldc2_w 960385607984945347
      // 224: lload 3
      // 225: lcmp
      // 226: ifle 237
      // 229: iinc 16 1
      // 22c: aload 8
      // 22e: ifnull 087
      // 231: lconst_1
      // 232: lload 3
      // 233: lcmp
      // 234: ifgt 099
      // 237: aload 13
      // 239: areturn
      // try (159 -> 211): 212 a/Pl
      // try (228 -> 234): 235 a/Pl
   }

   private static boolean m(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 0
      // 001: dup
      // 002: bipush 5
      // 003: aaload
      // 004: checkcast java/util/List
      // 007: astore 6
      // 009: dup
      // 00a: bipush 0
      // 00b: aaload
      // 00c: checkcast java/lang/Long
      // 00f: invokevirtual java/lang/Long.longValue ()J
      // 012: lstore 3
      // 013: dup
      // 014: bipush 1
      // 015: aaload
      // 016: checkcast a/bf
      // 019: astore 2
      // 01a: pop
      // 01b: getstatic a/fO.a J
      // 01e: lload 3
      // 01f: lxor
      // 020: lstore 3
      // 021: lload 3
      // 022: dup2
      // 023: ldc2_w 72646644973357
      // 026: lxor
      // 027: lstore 8
      // 029: dup2
      // 02a: ldc2_w 50560819261906
      // 02d: lxor
      // 02e: lstore 10
      // 030: dup2
      // 031: ldc2_w 66334413536487
      // 034: lxor
      // 035: lstore 12
      // 037: pop2
      // 038: ldc2_w -5667860192100972100
      // 03b: lload 3
      // 03c: invokedynamic X (JJ)[Ljava/lang/String; bsm=a/fO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 041: aload 6
      // 043: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 048: astore 15
      // 04a: astore 14
      // 04c: aload 15
      // 04e: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 053: ifeq 2d2
      // 056: aload 15
      // 058: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 05d: checkcast a/wX
      // 060: astore 16
      // 062: aload 16
      // 064: ldc2_w -5669222556821369151
      // 067: lload 3
      // 068: invokedynamic X (Ljava/lang/Object;JJ)La/mz; bsm=a/fO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06d: astore 17
      // 06f: aload 0
      // 070: bipush 4
      // 071: aaload
      // 072: checkcast a/W5
      // 075: aload 17
      // 077: ldc2_w -5673555072074372537
      // 07a: lload 3
      // 07b: invokedynamic i (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/fO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 080: aload 14
      // 082: ifnonnull 2d3
      // 085: aload 14
      // 087: ifnonnull 1d8
      // 08a: ifeq 1d7
      // 08d: goto 09a
      // 090: ldc2_w -5671799561531546967
      // 093: lload 3
      // 094: invokedynamic X (Ljava/lang/Object;JJ)La/Pl; bsm=a/fO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 099: athrow
      // 09a: aload 0
      // 09b: bipush 3
      // 09c: aaload
      // 09d: checkcast a/W5
      // 0a0: aload 17
      // 0a2: ldc2_w -5673555072074372537
      // 0a5: lload 3
      // 0a6: invokedynamic i (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/fO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ab: aload 14
      // 0ad: ifnonnull 1d8
      // 0b0: goto 0bd
      // 0b3: ldc2_w -5671799561531546967
      // 0b6: lload 3
      // 0b7: invokedynamic X (Ljava/lang/Object;JJ)La/Pl; bsm=a/fO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bc: athrow
      // 0bd: ifne 1d7
      // 0c0: goto 0cd
      // 0c3: ldc2_w -5671799561531546967
      // 0c6: lload 3
      // 0c7: invokedynamic X (Ljava/lang/Object;JJ)La/Pl; bsm=a/fO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cc: athrow
      // 0cd: aload 0
      // 0ce: bipush 2
      // 0cf: aaload
      // 0d0: checkcast a/tt
      // 0d3: aload 16
      // 0d5: ldc2_w -5671315300492726704
      // 0d8: lload 3
      // 0d9: invokedynamic i (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/fO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0de: aload 14
      // 0e0: ifnonnull 1d8
      // 0e3: goto 0f0
      // 0e6: ldc2_w -5671799561531546967
      // 0e9: lload 3
      // 0ea: invokedynamic X (Ljava/lang/Object;JJ)La/Pl; bsm=a/fO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ef: athrow
      // 0f0: ifne 1d7
      // 0f3: goto 100
      // 0f6: ldc2_w -5671799561531546967
      // 0f9: lload 3
      // 0fa: invokedynamic X (Ljava/lang/Object;JJ)La/Pl; bsm=a/fO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ff: athrow
      // 100: aload 2
      // 101: lload 12
      // 103: aload 16
      // 105: bipush 3
      // 106: anewarray 4
      // 109: dup_x1
      // 10a: swap
      // 10b: bipush 2
      // 10c: swap
      // 10d: aastore
      // 10e: dup_x2
      // 10f: dup_x2
      // 110: pop
      // 111: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 114: bipush 1
      // 115: swap
      // 116: aastore
      // 117: dup_x1
      // 118: swap
      // 119: bipush 0
      // 11a: swap
      // 11b: aastore
      // 11c: invokestatic a/fO.V ([Ljava/lang/Object;)Z
      // 11f: aload 14
      // 121: ifnonnull 1d8
      // 124: goto 131
      // 127: ldc2_w -5671799561531546967
      // 12a: lload 3
      // 12b: invokedynamic X (Ljava/lang/Object;JJ)La/Pl; bsm=a/fO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 130: athrow
      // 131: ifeq 1d7
      // 134: goto 141
      // 137: ldc2_w -5671799561531546967
      // 13a: lload 3
      // 13b: invokedynamic X (Ljava/lang/Object;JJ)La/Pl; bsm=a/fO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 140: athrow
      // 141: aload 2
      // 142: aload 16
      // 144: ldc2_w -5670905268350257139
      // 147: lload 3
      // 148: invokedynamic i (Ljava/lang/Object;JJ)La/wX; bsm=a/fO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14d: lload 12
      // 14f: dup2_x1
      // 150: pop2
      // 151: bipush 3
      // 152: anewarray 4
      // 155: dup_x1
      // 156: swap
      // 157: bipush 2
      // 158: swap
      // 159: aastore
      // 15a: dup_x2
      // 15b: dup_x2
      // 15c: pop
      // 15d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 160: bipush 1
      // 161: swap
      // 162: aastore
      // 163: dup_x1
      // 164: swap
      // 165: bipush 0
      // 166: swap
      // 167: aastore
      // 168: invokestatic a/fO.V ([Ljava/lang/Object;)Z
      // 16b: aload 14
      // 16d: ifnonnull 1d8
      // 170: goto 17d
      // 173: ldc2_w -5671799561531546967
      // 176: lload 3
      // 177: invokedynamic X (Ljava/lang/Object;JJ)La/Pl; bsm=a/fO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17c: athrow
      // 17d: ifeq 1d7
      // 180: goto 18d
      // 183: ldc2_w -5671799561531546967
      // 186: lload 3
      // 187: invokedynamic X (Ljava/lang/Object;JJ)La/Pl; bsm=a/fO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18c: athrow
      // 18d: lload 8
      // 18f: aload 2
      // 190: aload 16
      // 192: ldc2_w -5674400293302778198
      // 195: lload 3
      // 196: invokedynamic i (Ljava/lang/Object;JJ)La/wX; bsm=a/fO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19b: bipush 3
      // 19c: anewarray 4
      // 19f: dup_x1
      // 1a0: swap
      // 1a1: bipush 2
      // 1a2: swap
      // 1a3: aastore
      // 1a4: dup_x1
      // 1a5: swap
      // 1a6: bipush 1
      // 1a7: swap
      // 1a8: aastore
      // 1a9: dup_x2
      // 1aa: dup_x2
      // 1ab: pop
      // 1ac: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1af: bipush 0
      // 1b0: swap
      // 1b1: aastore
      // 1b2: invokestatic a/fO.A ([Ljava/lang/Object;)Z
      // 1b5: aload 14
      // 1b7: ifnonnull 1d8
      // 1ba: goto 1c7
      // 1bd: ldc2_w -5671799561531546967
      // 1c0: lload 3
      // 1c1: invokedynamic X (Ljava/lang/Object;JJ)La/Pl; bsm=a/fO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c6: athrow
      // 1c7: ifne 1d9
      // 1ca: goto 1d7
      // 1cd: ldc2_w -5671799561531546967
      // 1d0: lload 3
      // 1d1: invokedynamic X (Ljava/lang/Object;JJ)La/Pl; bsm=a/fO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d6: athrow
      // 1d7: bipush 0
      // 1d8: ireturn
      // 1d9: ldc2_w -5671881416219442897
      // 1dc: lload 3
      // 1dd: invokedynamic Â (JJ)La/Ca; bsm=a/fO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e2: ldc2_w -5668804913062226231
      // 1e5: lload 3
      // 1e6: invokedynamic i (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=a/fO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1eb: astore 18
      // 1ed: aload 18
      // 1ef: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 1f4: ifeq 289
      // 1f7: aload 18
      // 1f9: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 1fe: checkcast a/iq
      // 201: astore 19
      // 203: aload 16
      // 205: aload 14
      // 207: ifnonnull 064
      // 20a: aload 19
      // 20c: ldc2_w -5672220979677128698
      // 20f: lload 3
      // 210: invokedynamic i (Ljava/lang/Object;Ljava/lang/Object;JJ)La/wX; bsm=a/fO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 215: astore 20
      // 217: lconst_0
      // 218: lload 3
      // 219: lcmp
      // 21a: ifge 1d7
      // 21d: aload 6
      // 21f: aload 20
      // 221: invokeinterface java/util/List.contains (Ljava/lang/Object;)Z 2
      // 226: lconst_1
      // 227: lload 3
      // 228: lcmp
      // 229: ifgt 26d
      // 22c: aload 14
      // 22e: ifnonnull 26d
      // 231: ifne 284
      // 234: goto 241
      // 237: ldc2_w -5671799561531546967
      // 23a: lload 3
      // 23b: invokedynamic X (Ljava/lang/Object;JJ)La/Pl; bsm=a/fO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 240: athrow
      // 241: aload 2
      // 242: lload 12
      // 244: aload 20
      // 246: bipush 3
      // 247: anewarray 4
      // 24a: dup_x1
      // 24b: swap
      // 24c: bipush 2
      // 24d: swap
      // 24e: aastore
      // 24f: dup_x2
      // 250: dup_x2
      // 251: pop
      // 252: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 255: bipush 1
      // 256: swap
      // 257: aastore
      // 258: dup_x1
      // 259: swap
      // 25a: bipush 0
      // 25b: swap
      // 25c: aastore
      // 25d: invokestatic a/fO.V ([Ljava/lang/Object;)Z
      // 260: goto 26d
      // 263: ldc2_w -5671799561531546967
      // 266: lload 3
      // 267: invokedynamic X (Ljava/lang/Object;JJ)La/Pl; bsm=a/fO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26c: athrow
      // 26d: aload 14
      // 26f: ifnonnull 283
      // 272: ifne 284
      // 275: goto 282
      // 278: ldc2_w -5671799561531546967
      // 27b: lload 3
      // 27c: invokedynamic X (Ljava/lang/Object;JJ)La/Pl; bsm=a/fO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 281: athrow
      // 282: bipush 0
      // 283: ireturn
      // 284: aload 14
      // 286: ifnull 1ed
      // 289: aload 2
      // 28a: aload 16
      // 28c: lload 10
      // 28e: bipush 3
      // 28f: anewarray 4
      // 292: dup_x2
      // 293: dup_x2
      // 294: pop
      // 295: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 298: bipush 2
      // 299: swap
      // 29a: aastore
      // 29b: dup_x1
      // 29c: swap
      // 29d: bipush 1
      // 29e: swap
      // 29f: aastore
      // 2a0: ldc2_w 4943980154595898043
      // 2a3: lload 3
      // 2a4: lcmp
      // 2a5: ifle 117
      // 2a8: dup_x1
      // 2a9: swap
      // 2aa: bipush 0
      // 2ab: swap
      // 2ac: aastore
      // 2ad: ldc2_w -5670368935015932817
      // 2b0: lload 3
      // 2b1: invokedynamic X (Ljava/lang/Object;JJ)Z bsm=a/fO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b6: aload 14
      // 2b8: ifnonnull 2cc
      // 2bb: ifeq 2cd
      // 2be: goto 2cb
      // 2c1: ldc2_w -5671799561531546967
      // 2c4: lload 3
      // 2c5: invokedynamic X (Ljava/lang/Object;JJ)La/Pl; bsm=a/fO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ca: athrow
      // 2cb: bipush 0
      // 2cc: ireturn
      // 2cd: aload 14
      // 2cf: ifnull 04c
      // 2d2: bipush 1
      // 2d3: ireturn
      // try (65 -> 68): 69 a/Pl
      // try (67 -> 83): 84 a/Pl
      // try (73 -> 89): 90 a/Pl
      // try (88 -> 104): 105 a/Pl
      // try (94 -> 110): 111 a/Pl
      // try (109 -> 140): 141 a/Pl
      // try (115 -> 146): 147 a/Pl
      // try (145 -> 181): 182 a/Pl
      // try (151 -> 187): 188 a/Pl
      // try (186 -> 220): 221 a/Pl
      // try (192 -> 226): 227 a/Pl
      // try (256 -> 269): 270 a/Pl
      // try (268 -> 297): 298 a/Pl
      // try (302 -> 305): 306 a/Pl
      // try (314 -> 346): 347 a/Pl
   }

   private static native boolean V(Object[] var0);

   private static native boolean A(Object[] var0);

   private static boolean g(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 0
      // 01: dup
      // 02: bipush 2
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 1
      // 0b: pop
      // 0c: getstatic a/fO.a J
      // 0f: lload 1
      // 10: lxor
      // 11: lstore 1
      // 12: ldc2_w -7894619903609230693
      // 15: lload 1
      // 16: invokedynamic X (JJ)[Ljava/lang/String; bsm=a/fO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: bipush -1
      // 1c: istore 6
      // 1e: astore 5
      // 20: iload 6
      // 22: bipush 1
      // 23: if_icmpgt d5
      // 26: bipush -1
      // 27: aload 5
      // 29: ifnonnull d6
      // 2c: istore 7
      // 2e: iload 7
      // 30: bipush 1
      // 31: if_icmpgt c5
      // 34: aload 5
      // 36: ldc2_w 4088005554046551655
      // 39: lload 1
      // 3a: lcmp
      // 3b: iflt d2
      // 3e: ifnonnull d0
      // 41: bipush -1
      // 42: istore 8
      // 44: iload 8
      // 46: bipush 1
      // 47: if_icmpgt b7
      // 4a: aload 5
      // 4c: lload 1
      // 4d: lconst_1
      // 4e: lcmp
      // 4f: ifle c2
      // 52: ifnonnull c0
      // 55: aload 0
      // 56: bipush 0
      // 57: aaload
      // 58: checkcast a/bf
      // 5b: aload 0
      // 5c: bipush 1
      // 5d: aaload
      // 5e: checkcast a/wX
      // 61: iload 8
      // 63: iload 6
      // 65: iload 7
      // 67: ldc2_w -7893746122882182168
      // 6a: lload 1
      // 6b: invokedynamic i (Ljava/lang/Object;IIIJJ)La/wX; bsm=a/fO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 70: ldc2_w -7894235225166415104
      // 73: lload 1
      // 74: invokedynamic i (Ljava/lang/Object;Ljava/lang/Object;JJ)La/i9; bsm=a/fO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 79: ldc2_w -7895459270110468832
      // 7c: lload 1
      // 7d: invokedynamic Â (JJ)La/CNM; bsm=a/fO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 82: ldc2_w -7895786882786357093
      // 85: lload 1
      // 86: invokedynamic i (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/fO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8b: aload 5
      // 8d: ifnonnull ae
      // 90: goto 9d
      // 93: ldc2_w -7895194493536173682
      // 96: lload 1
      // 97: invokedynamic X (Ljava/lang/Object;JJ)La/Pl; bsm=a/fO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9c: athrow
      // 9d: ifeq af
      // a0: goto ad
      // a3: ldc2_w -7895194493536173682
      // a6: lload 1
      // a7: invokedynamic X (Ljava/lang/Object;JJ)La/Pl; bsm=a/fO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ac: athrow
      // ad: bipush 1
      // ae: ireturn
      // af: iinc 8 1
      // b2: aload 5
      // b4: ifnull 44
      // b7: lload 1
      // b8: lconst_0
      // b9: lcmp
      // ba: iflt 4a
      // bd: iinc 7 1
      // c0: aload 5
      // c2: ifnull 2e
      // c5: ldc2_w -800728488854912661
      // c8: lload 1
      // c9: lcmp
      // ca: ifgt d0
      // cd: iinc 6 1
      // d0: aload 5
      // d2: ifnull 20
      // d5: bipush 0
      // d6: ireturn
      // try (39 -> 70): 71 a/Pl
      // try (45 -> 76): 77 a/Pl
   }

   private static native List b(Object[] var0);

   private native @Nullable i9 S(Object[] var1);

   static {
      Loader.initClass(fO.class);
      _b24235702466e6886f10f6502d174c84();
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

   private static native void _b24235702466e6886f10f6502d174c84();
}
