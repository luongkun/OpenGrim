package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;
import java.util.function.LongPredicate;
import native.Loader;

public class cl {
   private static double N;
   private static long r;
   private static long l;
   private static long C;
   private final jC R;
   private final jC u;
   private final jB G;
   private boolean D;
   private int B;
   private int F;
   private int a;
   private long T;
   private static AY[] O;
   private static long b;
   private static long[] c;
   private static ConcurrentMap d;
   private static Map e;
   private static long[] f;
   private static ConcurrentMap g;
   private static Map h;
   private static Object[] i;
   private static String[] j;

   public cl() {
      long var1 = b ^ 43890850173720L;
      super();
      this.R = new jC(b<"p">(12381, 5778829686403915549L ^ var1));
      this.u = new jC(b<"p">(12381, 5778829686403915549L ^ var1));
      this.G = new jB();
   }

   public void f(M param1, int param2, LongPredicate param3, long param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/cl.b J
      // 003: ldc2_w 47328154358430
      // 006: lxor
      // 007: lstore 6
      // 009: ldc2_w 1322079063585646972
      // 00c: lload 6
      // 00e: invokedynamic V (JJ)[La/AY; bsm=a/cl.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 013: astore 8
      // 015: aload 0
      // 016: getfield a/cl.D Z
      // 019: dup
      // 01a: istore 14
      // 01c: aload 8
      // 01e: ifnonnull 069
      // 021: ifeq 04a
      // 024: goto 032
      // 027: ldc2_w 1322881572507020860
      // 02a: lload 6
      // 02c: invokedynamic V (Ljava/lang/Object;JJ)La/Pl; bsm=a/cl.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 031: athrow
      // 032: iload 14
      // 034: sipush 1484
      // 037: ldc2_w 4993044180217183517
      // 03a: lload 6
      // 03c: lxor
      // 03d: invokedynamic a (IJ)I bsm=a/cl.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 042: ixor
      // 043: istore 15
      // 045: aload 8
      // 047: ifnull 295
      // 04a: iload 14
      // 04c: sipush 12337
      // 04f: ldc2_w 1315377865539389671
      // 052: lload 6
      // 054: lxor
      // 055: invokedynamic a (IJ)I bsm=a/cl.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05a: ixor
      // 05b: goto 069
      // 05e: ldc2_w 1322881572507020860
      // 061: lload 6
      // 063: invokedynamic V (Ljava/lang/Object;JJ)La/Pl; bsm=a/cl.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 068: athrow
      // 069: istore 15
      // 06b: aload 8
      // 06d: ifnull 295
      // 070: aload 1
      // 071: ldc2_w 1322150590612683895
      // 074: lload 6
      // 076: invokedynamic g (Ljava/lang/Object;JJ)I bsm=a/cl.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07b: aload 0
      // 07c: getfield a/cl.B I
      // 07f: aload 8
      // 081: ifnonnull 0cf
      // 084: goto 092
      // 087: ldc2_w 1322881572507020860
      // 08a: lload 6
      // 08c: invokedynamic V (Ljava/lang/Object;JJ)La/Pl; bsm=a/cl.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 091: athrow
      // 092: swap
      // 093: dup_x1
      // 094: istore 14
      // 096: if_icmpne 0b1
      // 099: iload 14
      // 09b: sipush 15539
      // 09e: ldc2_w 2746571345045062759
      // 0a1: lload 6
      // 0a3: lxor
      // 0a4: invokedynamic a (IJ)I bsm=a/cl.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a9: ixor
      // 0aa: istore 15
      // 0ac: aload 8
      // 0ae: ifnull 295
      // 0b1: iload 14
      // 0b3: sipush 19269
      // 0b6: ldc2_w 8999306837064446871
      // 0b9: lload 6
      // 0bb: lxor
      // 0bc: invokedynamic a (IJ)I bsm=a/cl.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c1: goto 0cf
      // 0c4: ldc2_w 1322881572507020860
      // 0c7: lload 6
      // 0c9: invokedynamic V (Ljava/lang/Object;JJ)La/Pl; bsm=a/cl.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ce: athrow
      // 0cf: ixor
      // 0d0: istore 15
      // 0d2: aload 8
      // 0d4: ifnull 295
      // 0d7: aload 1
      // 0d8: ldc2_w 1321317536888874302
      // 0db: lload 6
      // 0dd: invokedynamic g (Ljava/lang/Object;JJ)I bsm=a/cl.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e2: aload 0
      // 0e3: getfield a/cl.F I
      // 0e6: swap
      // 0e7: aload 8
      // 0e9: ifnonnull 136
      // 0ec: goto 0fa
      // 0ef: ldc2_w 1322881572507020860
      // 0f2: lload 6
      // 0f4: invokedynamic V (Ljava/lang/Object;JJ)La/Pl; bsm=a/cl.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f9: athrow
      // 0fa: dup_x1
      // 0fb: istore 14
      // 0fd: if_icmpne 118
      // 100: iload 14
      // 102: sipush 7734
      // 105: ldc2_w 2819435645521405669
      // 108: lload 6
      // 10a: lxor
      // 10b: invokedynamic a (IJ)I bsm=a/cl.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 110: ixor
      // 111: istore 15
      // 113: aload 8
      // 115: ifnull 295
      // 118: iload 14
      // 11a: sipush 3384
      // 11d: ldc2_w 2482856197733856751
      // 120: lload 6
      // 122: lxor
      // 123: invokedynamic a (IJ)I bsm=a/cl.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 128: goto 136
      // 12b: ldc2_w 1322881572507020860
      // 12e: lload 6
      // 130: invokedynamic V (Ljava/lang/Object;JJ)La/Pl; bsm=a/cl.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 135: athrow
      // 136: ixor
      // 137: istore 15
      // 139: aload 8
      // 13b: ifnull 295
      // 13e: iload 2
      // 13f: aload 8
      // 141: ifnonnull 176
      // 144: goto 152
      // 147: ldc2_w 1322881572507020860
      // 14a: lload 6
      // 14c: invokedynamic V (Ljava/lang/Object;JJ)La/Pl; bsm=a/cl.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 151: athrow
      // 152: aload 0
      // 153: getfield a/cl.a I
      // 156: if_icmpne 179
      // 159: goto 167
      // 15c: ldc2_w 1322881572507020860
      // 15f: lload 6
      // 161: invokedynamic V (Ljava/lang/Object;JJ)La/Pl; bsm=a/cl.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 166: athrow
      // 167: bipush 1
      // 168: goto 176
      // 16b: ldc2_w 1322881572507020860
      // 16e: lload 6
      // 170: invokedynamic V (Ljava/lang/Object;JJ)La/Pl; bsm=a/cl.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 175: athrow
      // 176: goto 17a
      // 179: bipush 0
      // 17a: istore 9
      // 17c: aload 8
      // 17e: ifnonnull 20a
      // 181: iload 9
      // 183: ifeq 1cf
      // 186: goto 194
      // 189: ldc2_w 1322881572507020860
      // 18c: lload 6
      // 18e: invokedynamic V (Ljava/lang/Object;JJ)La/Pl; bsm=a/cl.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 193: athrow
      // 194: lload 4
      // 196: aload 0
      // 197: getfield a/cl.T J
      // 19a: lsub
      // 19b: sipush 8589
      // 19e: ldc2_w 114263559353618254
      // 1a1: lload 6
      // 1a3: lxor
      // 1a4: invokedynamic p (IJ)J bsm=a/cl.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a9: lcmp
      // 1aa: aload 8
      // 1ac: ifnonnull 210
      // 1af: goto 1bd
      // 1b2: ldc2_w 1322881572507020860
      // 1b5: lload 6
      // 1b7: invokedynamic V (Ljava/lang/Object;JJ)La/Pl; bsm=a/cl.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bc: athrow
      // 1bd: ifge 1cf
      // 1c0: goto 1ce
      // 1c3: ldc2_w 1322881572507020860
      // 1c6: lload 6
      // 1c8: invokedynamic V (Ljava/lang/Object;JJ)La/Pl; bsm=a/cl.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cd: athrow
      // 1ce: return
      // 1cf: aload 0
      // 1d0: sipush 20697
      // 1d3: ldc2_w 7218132419752421388
      // 1d6: lload 6
      // 1d8: lxor
      // 1d9: invokedynamic a (IJ)I bsm=a/cl.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1de: putfield a/cl.D Z
      // 1e1: aload 0
      // 1e2: aload 1
      // 1e3: ldc2_w 1322150590612683895
      // 1e6: lload 6
      // 1e8: invokedynamic g (Ljava/lang/Object;JJ)I bsm=a/cl.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ed: putfield a/cl.B I
      // 1f0: aload 0
      // 1f1: aload 1
      // 1f2: ldc2_w 1321317536888874302
      // 1f5: lload 6
      // 1f7: invokedynamic g (Ljava/lang/Object;JJ)I bsm=a/cl.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fc: putfield a/cl.F I
      // 1ff: aload 0
      // 200: iload 2
      // 201: putfield a/cl.a I
      // 204: aload 0
      // 205: lload 4
      // 207: putfield a/cl.T J
      // 20a: aload 0
      // 20b: getfield a/cl.B I
      // 20e: iload 2
      // 20f: isub
      // 210: istore 10
      // 212: iload 10
      // 214: aload 0
      // 215: getfield a/cl.B I
      // 218: iload 2
      // 219: iadd
      // 21a: if_icmpgt 294
      // 21d: aload 0
      // 21e: getfield a/cl.F I
      // 221: iload 2
      // 222: isub
      // 223: istore 11
      // 225: iload 11
      // 227: aload 0
      // 228: getfield a/cl.F I
      // 22b: iload 2
      // 22c: iadd
      // 22d: if_icmpgt 28c
      // 230: iload 10
      // 232: iload 11
      // 234: aload 8
      // 236: ifnonnull 21a
      // 239: ldc2_w 1321620564556415846
      // 23c: lload 6
      // 23e: invokedynamic V (IIJJ)J bsm=a/cl.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 243: lstore 12
      // 245: aload 8
      // 247: ifnonnull 287
      // 24a: aload 3
      // 24b: lload 12
      // 24d: invokeinterface java/util/function/LongPredicate.test (J)Z 3
      // 252: ifeq 284
      // 255: goto 263
      // 258: ldc2_w 1322881572507020860
      // 25b: lload 6
      // 25d: invokedynamic V (Ljava/lang/Object;JJ)La/Pl; bsm=a/cl.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 262: athrow
      // 263: aload 0
      // 264: getfield a/cl.R La/jC;
      // 267: lload 12
      // 269: lload 4
      // 26b: ldc2_w 1322016911261493264
      // 26e: lload 6
      // 270: invokedynamic g (Ljava/lang/Object;JJJJ)J bsm=a/cl.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 275: pop2
      // 276: goto 284
      // 279: ldc2_w 1322881572507020860
      // 27c: lload 6
      // 27e: invokedynamic V (Ljava/lang/Object;JJ)La/Pl; bsm=a/cl.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 283: athrow
      // 284: iinc 11 1
      // 287: aload 8
      // 289: ifnull 225
      // 28c: iinc 10 1
      // 28f: aload 8
      // 291: ifnull 212
      // 294: return
      // 295: iload 15
      // 297: iload 14
      // 299: ixor
      // 29a: sipush 3384
      // 29d: ldc2_w 2482856197733856751
      // 2a0: lload 6
      // 2a2: lxor
      // 2a3: invokedynamic a (IJ)I bsm=a/cl.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a8: ixor
      // 2a9: tableswitch 39 0 5 -304 -363 -466 -569 -304 -304
      // 2d0: aconst_null
      // 2d1: athrow
      // try (12 -> 15): 16 a/Pl
      // try (28 -> 37): 38 a/Pl
      // try (43 -> 53): 54 a/Pl
      // try (70 -> 78): 79 a/Pl
      // try (85 -> 96): 97 a/Pl
      // try (112 -> 120): 121 a/Pl
      // try (127 -> 132): 133 a/Pl
      // try (129 -> 140): 141 a/Pl
      // try (137 -> 146): 147 a/Pl
      // try (154 -> 158): 159 a/Pl
      // try (156 -> 175): 176 a/Pl
      // try (163 -> 181): 182 a/Pl
      // try (242 -> 248): 249 a/Pl
      // try (244 -> 261): 262 a/Pl
   }

   public native void s(int var1, int var2, long var3);

   public native boolean T(M var1);

   public native boolean B(int var1, int var2);

   public native boolean z(M1 var1, mz var2, long var3);

   public boolean G(int param1, int param2, long param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/cl.b J
      // 03: ldc2_w 7350730504611
      // 06: lxor
      // 07: lstore 5
      // 09: ldc2_w 4135951815692436033
      // 0c: lload 5
      // 0e: invokedynamic V (JJ)[La/AY; bsm=a/cl.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: bipush -1
      // 14: istore 8
      // 16: astore 7
      // 18: iload 8
      // 1a: bipush 1
      // 1b: if_icmpgt a0
      // 1e: bipush -1
      // 1f: aload 7
      // 21: ifnonnull a1
      // 24: istore 9
      // 26: iload 9
      // 28: bipush 1
      // 29: if_icmpgt 98
      // 2c: aload 7
      // 2e: ifnonnull 9b
      // 31: aload 0
      // 32: getfield a/cl.u La/jC;
      // 35: iload 1
      // 36: iload 8
      // 38: iadd
      // 39: iload 2
      // 3a: iload 9
      // 3c: iadd
      // 3d: ldc2_w 4137254734283581531
      // 40: lload 5
      // 42: invokedynamic V (IIJJ)J bsm=a/cl.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47: ldc2_w 4135807599050489525
      // 4a: lload 5
      // 4c: invokedynamic g (Ljava/lang/Object;JJJ)J bsm=a/cl.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51: lload 3
      // 52: sipush 32429
      // 55: ldc2_w 1878290715554659154
      // 58: lload 5
      // 5a: lxor
      // 5b: invokedynamic p (IJ)J bsm=a/cl.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 60: ldc2_w 4136889728931380012
      // 63: lload 5
      // 65: invokedynamic V (JJJJJ)Z bsm=a/cl.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6a: aload 7
      // 6c: ifnonnull 8f
      // 6f: goto 7d
      // 72: ldc2_w 4136270848728941825
      // 75: lload 5
      // 77: invokedynamic V (Ljava/lang/Object;JJ)La/Pl; bsm=a/cl.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7c: athrow
      // 7d: ifeq 90
      // 80: goto 8e
      // 83: ldc2_w 4136270848728941825
      // 86: lload 5
      // 88: invokedynamic V (Ljava/lang/Object;JJ)La/Pl; bsm=a/cl.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8d: athrow
      // 8e: bipush 1
      // 8f: ireturn
      // 90: iinc 9 1
      // 93: aload 7
      // 95: ifnull 26
      // 98: iinc 8 1
      // 9b: aload 7
      // 9d: ifnull 18
      // a0: bipush 0
      // a1: ireturn
      // try (20 -> 47): 48 a/Pl
      // try (22 -> 53): 54 a/Pl
   }

   public native void h(long var1);

   public native void l();

   public static void H(AY[] var0) {
      O = var0;
   }

   public static native AY[] d();

   static {
      Loader.initClass(cl.class);
      _a7d1159a0c66438719cb631c058e9edb();
   }

   private static native Pl a(Pl var0);

   private static native int a(int var0, long var1);

   private static native int a(int var0, long var1, int var3, int var4, long var5);

   private static native int a(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite a(Lookup var0, String var1, MethodType var2);

   private static native long b(int var0, long var1);

   private static native long a(int var0, long var1, long var3, int var5, long var6);

   private static native long b(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite b(Lookup var0, String var1, MethodType var2);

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

   private static native CallSite c(Lookup var0, String var1, MethodType var2);

   private static native void _a7d1159a0c66438719cb631c058e9edb();
}
