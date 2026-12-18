package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Objects;
import java.util.AbstractMap.SimpleImmutableEntry;

class l1 extends Vb {
   final I1 this$0;
   private static final long a = odd.pX(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[42];
   private static final String[] c = new String[42];

   private l1(I1 var1) {
      Objects.requireNonNull(var1);
      this.this$0 = var1;
      super();
   }

   @Override
   protected boolean Z() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/l1.a J
      // 003: ldc2_w 140264901953345
      // 006: lxor
      // 007: lstore 1
      // 008: lload 1
      // 009: dup2
      // 00a: ldc2_w 31697283114042
      // 00d: lxor
      // 00e: lstore 3
      // 00f: dup2
      // 010: ldc2_w 24473172422505
      // 013: lxor
      // 014: lstore 5
      // 016: dup2
      // 017: ldc2_w 19292981127750
      // 01a: lxor
      // 01b: lstore 7
      // 01d: pop2
      // 01e: ldc2_w 4969808163787274902
      // 021: lload 1
      // 022: invokedynamic t (JJ)Ljava/lang/String; bsm=a/l1.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 027: astore 9
      // 029: aload 9
      // 02b: aload 0
      // 02c: getfield a/l1.this$0 La/I1;
      // 02f: ldc2_w 4969367122703836934
      // 032: lload 1
      // 033: invokedynamic e (Ljava/lang/Object;JJ)La/f; bsm=a/l1.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 038: astore 10
      // 03a: ifnonnull 0b4
      // 03d: aload 0
      // 03e: getfield a/l1.this$0 La/I1;
      // 041: ldc2_w 4970217002473338050
      // 044: lload 1
      // 045: invokedynamic e (Ljava/lang/Object;JJ)La/cJ; bsm=a/l1.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04a: ifnull 08c
      // 04d: goto 05a
      // 050: ldc2_w 4969572648551793252
      // 053: lload 1
      // 054: invokedynamic t (Ljava/lang/Object;JJ)La/Pl; bsm=a/l1.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 059: athrow
      // 05a: aload 10
      // 05c: aload 9
      // 05e: ifnonnull 080
      // 061: goto 06e
      // 064: ldc2_w 4969572648551793252
      // 067: lload 1
      // 068: invokedynamic t (Ljava/lang/Object;JJ)La/Pl; bsm=a/l1.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06d: athrow
      // 06e: ifnull 08c
      // 071: goto 07e
      // 074: ldc2_w 4969572648551793252
      // 077: lload 1
      // 078: invokedynamic t (Ljava/lang/Object;JJ)La/Pl; bsm=a/l1.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07d: athrow
      // 07e: aload 10
      // 080: ldc2_w 4969951998187786307
      // 083: lload 1
      // 084: invokedynamic e (Ljava/lang/Object;JJ)Z bsm=a/l1.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 089: ifeq 137
      // 08c: aload 0
      // 08d: getfield a/l1.this$0 La/I1;
      // 090: lload 3
      // 091: bipush 1
      // 092: anewarray 74
      // 095: dup_x2
      // 096: dup_x2
      // 097: pop
      // 098: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 09b: bipush 0
      // 09c: swap
      // 09d: aastore
      // 09e: ldc2_w 4969183213276028438
      // 0a1: lload 1
      // 0a2: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/l1.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a7: goto 0b4
      // 0aa: ldc2_w 4969572648551793252
      // 0ad: lload 1
      // 0ae: invokedynamic t (Ljava/lang/Object;JJ)La/Pl; bsm=a/l1.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b3: athrow
      // 0b4: aload 0
      // 0b5: getfield a/l1.this$0 La/I1;
      // 0b8: aload 0
      // 0b9: aload 9
      // 0bb: ifnonnull 0f7
      // 0be: getfield a/l1.this$0 La/I1;
      // 0c1: lload 5
      // 0c3: bipush 1
      // 0c4: anewarray 74
      // 0c7: dup_x2
      // 0c8: dup_x2
      // 0c9: pop
      // 0ca: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0cd: bipush 0
      // 0ce: swap
      // 0cf: aastore
      // 0d0: ldc2_w 4969430627420438572
      // 0d3: lload 1
      // 0d4: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/l1.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d9: ifeq 114
      // 0dc: goto 0e9
      // 0df: ldc2_w 4969572648551793252
      // 0e2: lload 1
      // 0e3: invokedynamic t (Ljava/lang/Object;JJ)La/Pl; bsm=a/l1.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e8: athrow
      // 0e9: aload 0
      // 0ea: goto 0f7
      // 0ed: ldc2_w 4969572648551793252
      // 0f0: lload 1
      // 0f1: invokedynamic t (Ljava/lang/Object;JJ)La/Pl; bsm=a/l1.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f6: athrow
      // 0f7: getfield a/l1.this$0 La/I1;
      // 0fa: ldc2_w 4970217002473338050
      // 0fd: lload 1
      // 0fe: invokedynamic e (Ljava/lang/Object;JJ)La/cJ; bsm=a/l1.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 103: ifnull 114
      // 106: fconst_1
      // 107: goto 115
      // 10a: ldc2_w 4969572648551793252
      // 10d: lload 1
      // 10e: invokedynamic t (Ljava/lang/Object;JJ)La/Pl; bsm=a/l1.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 113: athrow
      // 114: fconst_0
      // 115: lload 7
      // 117: bipush 2
      // 118: anewarray 74
      // 11b: dup_x2
      // 11c: dup_x2
      // 11d: pop
      // 11e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 121: bipush 1
      // 122: swap
      // 123: aastore
      // 124: dup_x1
      // 125: swap
      // 126: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 129: bipush 0
      // 12a: swap
      // 12b: aastore
      // 12c: ldc2_w 4969738201599391529
      // 12f: lload 1
      // 130: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/l1.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 135: bipush 0
      // 136: ireturn
      // 137: aload 0
      // 138: getfield a/l1.this$0 La/I1;
      // 13b: ldc2_w 4970194937190278585
      // 13e: lload 1
      // 13f: invokedynamic Î (Ljava/lang/Object;JJ)La/Le; bsm=a/l1.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 144: astore 11
      // 146: aload 9
      // 148: ifnonnull 1f8
      // 14b: aload 11
      // 14d: ifnull 18e
      // 150: goto 15d
      // 153: ldc2_w 4969572648551793252
      // 156: lload 1
      // 157: invokedynamic t (Ljava/lang/Object;JJ)La/Pl; bsm=a/l1.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15c: athrow
      // 15d: aload 0
      // 15e: aload 9
      // 160: ifnonnull 208
      // 163: goto 170
      // 166: ldc2_w 4969572648551793252
      // 169: lload 1
      // 16a: invokedynamic t (Ljava/lang/Object;JJ)La/Pl; bsm=a/l1.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16f: athrow
      // 170: getfield a/l1.this$0 La/I1;
      // 173: ldc2_w 4969455705742143883
      // 176: lload 1
      // 177: invokedynamic Î (Ljava/lang/Object;JJ)La/f; bsm=a/l1.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17c: aload 10
      // 17e: if_acmpeq 207
      // 181: goto 18e
      // 184: ldc2_w 4969572648551793252
      // 187: lload 1
      // 188: invokedynamic t (Ljava/lang/Object;JJ)La/Pl; bsm=a/l1.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18d: athrow
      // 18e: aload 0
      // 18f: getfield a/l1.this$0 La/I1;
      // 192: lload 3
      // 193: bipush 1
      // 194: anewarray 74
      // 197: dup_x2
      // 198: dup_x2
      // 199: pop
      // 19a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 19d: bipush 0
      // 19e: swap
      // 19f: aastore
      // 1a0: ldc2_w 4969183213276028438
      // 1a3: lload 1
      // 1a4: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/l1.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a9: aload 0
      // 1aa: getfield a/l1.this$0 La/I1;
      // 1ad: aload 10
      // 1af: ldc2_w 4969455705742143883
      // 1b2: lload 1
      // 1b3: invokedynamic Ù (Ljava/lang/Object;La/f;JJ)V bsm=a/l1.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b8: aload 10
      // 1ba: ldc2_w 4968812831758338849
      // 1bd: lload 1
      // 1be: invokedynamic e (Ljava/lang/Object;JJ)La/A1; bsm=a/l1.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c3: aload 0
      // 1c4: getfield a/l1.this$0 La/I1;
      // 1c7: ldc2_w 4968666835000812634
      // 1ca: lload 1
      // 1cb: invokedynamic e (Ljava/lang/Object;JJ)La/Pk; bsm=a/l1.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d0: ldc2_w 4970653687451840816
      // 1d3: lload 1
      // 1d4: invokedynamic e (Ljava/lang/Object;JJ)F bsm=a/l1.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d9: ldc2_w 4968800445294793297
      // 1dc: lload 1
      // 1dd: invokedynamic H (JJ)La/MH; bsm=a/l1.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e2: aload 10
      // 1e4: ldc2_w 4970013616743089373
      // 1e7: lload 1
      // 1e8: invokedynamic e (Ljava/lang/Object;JJ)La/vZ; bsm=a/l1.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ed: ldc2_w 4969252857478393676
      // 1f0: lload 1
      // 1f1: invokedynamic t (Ljava/lang/Object;FLjava/lang/Object;Ljava/lang/Object;JJ)La/Le; bsm=a/l1.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f6: astore 11
      // 1f8: aload 0
      // 1f9: getfield a/l1.this$0 La/I1;
      // 1fc: aload 11
      // 1fe: ldc2_w 4970194937190278585
      // 201: lload 1
      // 202: invokedynamic Ù (Ljava/lang/Object;La/Le;JJ)V bsm=a/l1.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 207: aload 0
      // 208: getfield a/l1.this$0 La/I1;
      // 20b: lload 5
      // 20d: bipush 1
      // 20e: anewarray 74
      // 211: dup_x2
      // 212: dup_x2
      // 213: pop
      // 214: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 217: bipush 0
      // 218: swap
      // 219: aastore
      // 21a: ldc2_w 4969430627420438572
      // 21d: lload 1
      // 21e: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/l1.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 223: ifeq 234
      // 226: fconst_1
      // 227: goto 235
      // 22a: ldc2_w 4969572648551793252
      // 22d: lload 1
      // 22e: invokedynamic t (Ljava/lang/Object;JJ)La/Pl; bsm=a/l1.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 233: athrow
      // 234: fconst_0
      // 235: fstore 12
      // 237: aload 11
      // 239: aload 9
      // 23b: ifnonnull 2e3
      // 23e: ldc2_w 4968639663702031995
      // 241: lload 1
      // 242: invokedynamic e (Ljava/lang/Object;JJ)F bsm=a/l1.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 247: fload 12
      // 249: fcmpl
      // 24a: ifeq 2b2
      // 24d: goto 25a
      // 250: ldc2_w 4969572648551793252
      // 253: lload 1
      // 254: invokedynamic t (Ljava/lang/Object;JJ)La/Pl; bsm=a/l1.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 259: athrow
      // 25a: aload 11
      // 25c: fload 12
      // 25e: aload 0
      // 25f: getfield a/l1.this$0 La/I1;
      // 262: lload 5
      // 264: bipush 1
      // 265: anewarray 74
      // 268: dup_x2
      // 269: dup_x2
      // 26a: pop
      // 26b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 26e: bipush 0
      // 26f: swap
      // 270: aastore
      // 271: ldc2_w 4969430627420438572
      // 274: lload 1
      // 275: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/l1.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27a: ifeq 2a0
      // 27d: goto 28a
      // 280: ldc2_w 4969572648551793252
      // 283: lload 1
      // 284: invokedynamic t (Ljava/lang/Object;JJ)La/Pl; bsm=a/l1.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 289: athrow
      // 28a: ldc2_w 4969697009683113693
      // 28d: lload 1
      // 28e: invokedynamic H (JJ)La/t; bsm=a/l1.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 293: goto 2a9
      // 296: ldc2_w 4969572648551793252
      // 299: lload 1
      // 29a: invokedynamic t (Ljava/lang/Object;JJ)La/Pl; bsm=a/l1.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29f: athrow
      // 2a0: ldc2_w 4970075716045826034
      // 2a3: lload 1
      // 2a4: invokedynamic H (JJ)La/t; bsm=a/l1.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a9: ldc2_w 4969885752628249870
      // 2ac: lload 1
      // 2ad: invokedynamic e (Ljava/lang/Object;FLjava/lang/Object;JJ)V bsm=a/l1.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b2: aload 0
      // 2b3: getfield a/l1.this$0 La/I1;
      // 2b6: aload 11
      // 2b8: ldc2_w 4970574508494407184
      // 2bb: lload 1
      // 2bc: invokedynamic e (Ljava/lang/Object;JJ)F bsm=a/l1.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c1: lload 7
      // 2c3: bipush 2
      // 2c4: anewarray 74
      // 2c7: dup_x2
      // 2c8: dup_x2
      // 2c9: pop
      // 2ca: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2cd: bipush 1
      // 2ce: swap
      // 2cf: aastore
      // 2d0: dup_x1
      // 2d1: swap
      // 2d2: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 2d5: bipush 0
      // 2d6: swap
      // 2d7: aastore
      // 2d8: ldc2_w 4969738201599391529
      // 2db: lload 1
      // 2dc: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/l1.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e1: aload 11
      // 2e3: ldc2_w 4969637332795603526
      // 2e6: lload 1
      // 2e7: invokedynamic e (Ljava/lang/Object;JJ)Z bsm=a/l1.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ec: ireturn
      // try (29 -> 36): 37 a/Pl
      // try (30 -> 44): 45 a/Pl
      // try (41 -> 50): 51 a/Pl
      // try (56 -> 75): 76 a/Pl
      // try (80 -> 100): 101 a/Pl
      // try (85 -> 106): 107 a/Pl
      // try (111 -> 118): 118 a/Pl
      // try (150 -> 154): 155 a/Pl
      // try (152 -> 162): 163 a/Pl
      // try (159 -> 173): 174 a/Pl
      // try (229 -> 246): 246 a/Pl
      // try (252 -> 261): 262 a/Pl
      // try (255 -> 284): 285 a/Pl
      // try (266 -> 293): 293 a/Pl
   }

   static {
      b();
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (c[var4] != null) {
         return var4;
      }

      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 7;
         case 1 -> 26;
         case 2 -> 23;
         case 3 -> 61;
         case 4 -> 24;
         case 5 -> 46;
         case 6 -> 19;
         case 7 -> 37;
         case 8 -> 33;
         case 9 -> 13;
         case 10 -> 59;
         case 11 -> 39;
         case 12 -> 57;
         case 13 -> 38;
         case 14 -> 35;
         case 15 -> 14;
         case 16 -> 58;
         case 17 -> 40;
         case 18 -> 52;
         case 19 -> 28;
         case 20 -> 34;
         case 21 -> 36;
         case 22 -> 29;
         case 23 -> 47;
         case 24 -> 11;
         case 25 -> 53;
         case 26 -> 5;
         case 27 -> 1;
         case 28 -> 20;
         case 29 -> 62;
         case 30 -> 15;
         case 31 -> 9;
         case 32 -> 41;
         case 33 -> 10;
         case 34 -> 44;
         case 35 -> 2;
         case 36 -> 31;
         case 37 -> 27;
         case 38 -> 48;
         case 39 -> 55;
         case 40 -> 3;
         case 41 -> 50;
         case 42 -> 54;
         case 43 -> 51;
         case 44 -> 63;
         case 45 -> 6;
         case 46 -> 32;
         case 47 -> 25;
         case 48 -> 43;
         case 49 -> 17;
         case 50 -> 30;
         case 51 -> 21;
         case 52 -> 4;
         case 53 -> 60;
         case 54 -> 22;
         case 55 -> 42;
         case 56 -> 8;
         case 57 -> 18;
         case 58 -> 49;
         case 59 -> 45;
         case 60 -> 16;
         case 61 -> 56;
         case 62 -> 0;
         default -> 12;
      };
      int[] var7 = new int[6];

      for (int var8 = 0; var8 < 6; var8++) {
         int var9 = 7 * (5 - var8);
         int var10 = (int)(var0 >>> var9 & 127L);
         var10 -= var6;
         if (var10 < 0) {
            var10 += 128;
         }

         var7[var8] = var10;
      }

      char[] var13 = ((String)var5).toCharArray();

      for (int var14 = 0; var14 < var13.length; var14++) {
         int var16 = var7[var14 % var7.length];
         if (var16 == 0) {
            break;
         }

         var13[var14] = (char)(var13[var14] ^ var16);
      }

      c[var4] = new String(var13);
      return var4;
   }

   private static void b() {
      b[0] = "T]\\,";
      b[1] = "\u0018+\n@";
      b[2] = "O\u0017.#";
      b[3] = float.class;
      c[3] = "java/lang/Float";
      b[4] = "\u0010\u0018\u001d";
      b[5] = "\u001aX\u007f-";
      b[6] = "5\n6@";
      b[7] = "\r%\u0001\u0005";
      b[8] = "\u001f\u0005\u00060";
      b[9] = "!Av";
      b[10] = boolean.class;
      c[10] = "java/lang/Boolean";
      b[11] = "\u0018\b6\t";
      b[12] = "\u0019$#-u=l\u0004(\"dr\r\n#)`(y";
      b[13] = void.class;
      c[13] = "java/lang/Void";
      b[14] = ";\"|<b\u0004N\u0002w3sK/\f|8w\u0011[";
      b[15] = "\u001f):4";
      b[16] = "b\"2\u0005<";
      b[17] = "5YV\u0019\u00045>VGVy--QN\u001f";
      b[18] = ":Vov\u000f\u0011Ovdy\u001e^.xor\u001a\u0004Z";
      b[19] = "ashU=Wj|y\u001a\\Yaw}@";
      b[20] = "x}n)d?`iq\u0017u\u0000%*hx*e +zp\u0016";
      b[21] = "\u001c2Gi~!\u001d,\u0014lN\f%j\u0015t4bX3Dv4S";
      b[22] = "!dS1aU's\u0001)\u000eG\u001b/\f23\\~,\u00077i?";
      b[23] = "hr\u0003Kn\u001c2>\u001d\u001b\n1T~_M`\u00195$\u0013S0";
      b[24] = "%'C/:(&bH.X9\u0018'J239j&^5cP%hE$1\"$|BtX";
      b[25] = "$'NtV\u000b<3QJ_\b@qZrX[*wM @";
      b[26] = "\u001euJv_:\u0006aUHV_z'Q3\u0015:K$U3\u001d";
      b[27] = "{\u00027\fgcz\u001cd\tWRB_3\u000e-{zYz\t:\u0011";
      b[28] = "^?:A\bl_!iD8Bgf`]\u0005}\u0002ekX_\u001e]2yX\tc\u0004c{X8\"W1mFYx\u001b/=\"\u0007{\u001b$zI\bq\u0005g\u0007\u001bZ#\u0004mu\u001aDp\u0001]";
      b[29] = "f\u0012J\u001fNQ~\u0006U!Rni\u001e\u0012\u001aW^bD^E<_c\u0002\u0016Q\u0002\u001ceB\\!";
      b[30] = "\nk\u000e[}l\u0012\u007f\u0011eLS\u0005gV^dc\u000e=\u001a\u0001\u000flWf\u0010\u000f7j\u001ea\u0007e";
      b[31] = "\u0013F\u007f9LQ\u000bR`\u0007GnMZ#{Q\u0004KMqc>";
      b[32] = "3P|\tYW+Dc7PXW\u0002gL\u0013Wf\u0001cL\u001b";
      b[33] = "M\u0011$\u001f\u000bzK\u0006v\u0007dTw^y\u001f\u001dm\u001cQs\u0001^\u0010";
      b[34] = ">Pz9:$&De\u0007\u000f\u001b3N%=t}\"\u0006\u007fcH";
      b[35] = "<t+T|;$`4juCX!-Wm4* 3\u0004h";
      b[36] = ",c\u0015{/u!q@>^9Fi\u0003zgs+fB;2I";
      b[37] = "N\ntQS-V\u001ekol\u0012A\u0006,TJ\"J\\`\u000b!#K\u001a(\u001f\u001f`MZbo";
      b[38] = "n4ET\u0014\u001eh#\u0017L{9T{DI\u0001\u001el}\rN\u0016t";
      b[39] = "L?C5n(M!\u00100^!ug\u0011($k\b>@*$ZK\"\u0005nakH&\u0005f^k\u0014!F&`(\u0012a\fV";
      b[40] = "\u001f+\u00029qv\u001a*\u00101Mn&*\u000f(7\"[s^*7\u0013";
      b[41] = "\u007f+a~D\"~52{t\u001cFs3c\u000ea;*ba\u000eP";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, l1.class.getClassLoader());
            b[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field c(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field d(Class var0, String var1, Class var2) {
      Field var3 = c(var0, var1, var2);
      if (var3 != null) {
         return var3;
      }

      Class[] var4 = var0.getInterfaces();
      if (var4 != null) {
         for (int var5 = 0; var5 < var4.length; var5++) {
            var3 = d(var4[var5], var1, var2);
            if (var3 != null) {
               return var3;
            }
         }
      }

      return null;
   }

   private static Field g(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = c[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = c(var12, var10, var11);
         if (var13 != null) {
            b[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
               if (var13 != null) {
                  b[var4] = new SimpleImmutableEntry<>(var13, var8);
                  return var13;
               }
            }
         }

         if (var12.getName().equals("java.lang.Object")) {
            StringBuffer var19 = new StringBuffer();
            var19.append("NoSuchFieldException in ").append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
            throw new RuntimeException(var19.toString());
         }

         var12 = var12.getSuperclass();
         if (var12 == null) {
            var12 = f(1364539137496273L, 0L);
         }
      }
   }

   private static Method c(Class var0, String var1, Class var2, int var3, Class[] var4) {
      label33:
      for (Method var8 : var0.getDeclaredMethods()) {
         if (var8.getName().equals(var1) && var8.getReturnType() == var2) {
            Class[] var9 = var8.getParameterTypes();
            if (var9.length == var3) {
               for (int var10 = 0; var10 < var3; var10++) {
                  if (var9[var10] != var4[var10]) {
                     continue label33;
                  }
               }

               return var8;
            }
         }
      }

      return null;
   }

   private static Method d(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = c(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      }

      Class[] var6 = var0.getInterfaces();
      if (var6 != null) {
         for (int var7 = 0; var7 < var6.length; var7++) {
            var5 = d(var6[var7], var1, var2, var3, var4);
            if (var5 != null) {
               return var5;
            }
         }
      }

      return null;
   }

   private static Method h(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = c[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
         var15 = f(Long.parseLong(var6.substring(var12, var17), 36), 0L);
         if (var16 < var13) {
            var14[var16] = var15;
         }

         var12 = var17 + 1;
      }

      Class var23 = var8;

      while (true) {
         Method var26 = c(var23, var10, var15, var13, var14);
         if (var26 != null) {
            b[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(1364539137496273L, 0L);
            break;
         }
      }

      var23 = var8;

      while (true) {
         Class[] var27;
         if ((var27 = var23.getInterfaces()) != null) {
            for (int var18 = 0; var18 < var27.length; var18++) {
               Method var19 = d(var27[var18], var10, var15, var13, var14);
               if (var19 != null) {
                  b[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = f(1364539137496273L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 206 && var8 != 217 && var8 != 'H' && var8 != 'v') {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'e') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 't') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 206) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 217) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'H') {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments(var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append(" : ")
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : " null "))
            .append(" : ")
            .append(var15.toString());
         throw new RuntimeException(var13.toString());
      }
   }

   private static Object b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = b(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/l1" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
