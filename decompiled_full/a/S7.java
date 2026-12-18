package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.jspecify.annotations.Nullable;

class S7 extends Ss {
   private String E;
   private @Nullable CNH s;
   final qc this$0;
   private static final long a = odd.eM(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final ConcurrentMap f;
   private static final Map g;
   private static final Object[] h = new Object[51];
   private static final String[] i = new String[51];

   private S7(qc var1) {
      Objects.requireNonNull(var1);
      this.this$0 = var1;
      super();
      this.E = "";
   }

   @Override
   protected boolean F(_F param1, ME param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/S7.a J
      // 003: ldc2_w 51265824416658
      // 006: lxor
      // 007: lstore 3
      // 008: lload 3
      // 009: dup2
      // 00a: ldc2_w 71549015516719
      // 00d: lxor
      // 00e: lstore 5
      // 010: pop2
      // 011: ldc2_w 8355932292682761585
      // 014: lload 3
      // 015: invokedynamic ú (JJ)[I bsm=a/S7.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01a: astore 7
      // 01c: aload 0
      // 01d: aload 7
      // 01f: ifnull 063
      // 022: lload 5
      // 024: aload 1
      // 025: aload 2
      // 026: bipush 3
      // 027: anewarray 72
      // 02a: dup_x1
      // 02b: swap
      // 02c: bipush 2
      // 02d: swap
      // 02e: aastore
      // 02f: dup_x1
      // 030: swap
      // 031: bipush 1
      // 032: swap
      // 033: aastore
      // 034: dup_x2
      // 035: dup_x2
      // 036: pop
      // 037: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 03a: bipush 0
      // 03b: swap
      // 03c: aastore
      // 03d: ldc2_w 8356934050704151630
      // 040: lload 3
      // 041: invokedynamic É (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/S7.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 046: ifne 062
      // 049: goto 056
      // 04c: ldc2_w 8356750270101251358
      // 04f: lload 3
      // 050: invokedynamic ú (Ljava/lang/Object;JJ)La/Pl; bsm=a/S7.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 055: athrow
      // 056: bipush 0
      // 057: ireturn
      // 058: ldc2_w 8356750270101251358
      // 05b: lload 3
      // 05c: invokedynamic ú (Ljava/lang/Object;JJ)La/Pl; bsm=a/S7.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 061: athrow
      // 062: aload 0
      // 063: getfield a/S7.this$0 La/qc;
      // 066: ldc2_w 8355071907997056019
      // 069: lload 3
      // 06a: invokedynamic î (Ljava/lang/Object;JJ)La/Mk; bsm=a/S7.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06f: ldc2_w 8355281384057188553
      // 072: lload 3
      // 073: invokedynamic É (Ljava/lang/Object;JJ)F bsm=a/S7.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 078: fconst_0
      // 079: fconst_1
      // 07a: invokestatic java/lang/Math.clamp (FFF)F
      // 07d: fstore 8
      // 07f: fload 8
      // 081: fconst_1
      // 082: fcmpg
      // 083: aload 7
      // 085: ifnull 11c
      // 088: ifge 11b
      // 08b: goto 098
      // 08e: ldc2_w 8356750270101251358
      // 091: lload 3
      // 092: invokedynamic ú (Ljava/lang/Object;JJ)La/Pl; bsm=a/S7.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 097: athrow
      // 098: aload 2
      // 099: ldc2_w 8356219929458603891
      // 09c: lload 3
      // 09d: invokedynamic É (Ljava/lang/Object;JJ)I bsm=a/S7.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a2: istore 9
      // 0a4: iload 9
      // 0a6: sipush 26719
      // 0a9: ldc2_w 606286864289559228
      // 0ac: lload 3
      // 0ad: lxor
      // 0ae: invokedynamic r (IJ)I bsm=a/S7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b3: iushr
      // 0b4: i2f
      // 0b5: fload 8
      // 0b7: fmul
      // 0b8: invokestatic java/lang/Math.round (F)I
      // 0bb: istore 10
      // 0bd: aload 2
      // 0be: aload 2
      // 0bf: ldc2_w 8356666599943125508
      // 0c2: lload 3
      // 0c3: invokedynamic É (Ljava/lang/Object;JJ)La/yZ; bsm=a/S7.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c8: aload 2
      // 0c9: ldc2_w 8356608923460017178
      // 0cc: lload 3
      // 0cd: invokedynamic É (Ljava/lang/Object;JJ)F bsm=a/S7.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d2: aload 2
      // 0d3: ldc2_w 8356890797313011191
      // 0d6: lload 3
      // 0d7: invokedynamic É (Ljava/lang/Object;JJ)F bsm=a/S7.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dc: aload 2
      // 0dd: ldc2_w 8356345464036989776
      // 0e0: lload 3
      // 0e1: invokedynamic É (Ljava/lang/Object;JJ)F bsm=a/S7.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e6: aload 2
      // 0e7: ldc2_w 8355805572129031711
      // 0ea: lload 3
      // 0eb: invokedynamic É (Ljava/lang/Object;JJ)F bsm=a/S7.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f0: iload 10
      // 0f2: sipush 26719
      // 0f5: ldc2_w 606286864289559228
      // 0f8: lload 3
      // 0f9: lxor
      // 0fa: invokedynamic r (IJ)I bsm=a/S7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ff: ishl
      // 100: iload 9
      // 102: sipush 22979
      // 105: ldc2_w 6524880852599751457
      // 108: lload 3
      // 109: lxor
      // 10a: invokedynamic r (IJ)I bsm=a/S7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10f: iand
      // 110: ior
      // 111: ldc2_w 8356125865091866486
      // 114: lload 3
      // 115: invokedynamic É (Ljava/lang/Object;Ljava/lang/Object;FFFFIJJ)La/ME; bsm=a/S7.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11a: pop
      // 11b: bipush 1
      // 11c: ireturn
      // try (14 -> 43): 44 a/Pl
      // try (17 -> 50): 50 a/Pl
      // try (66 -> 72): 73 a/Pl
   }

   private boolean L(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 0
      // 003: aaload
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 3
      // 00b: dup
      // 00c: bipush 2
      // 00d: aaload
      // 00e: checkcast a/ME
      // 011: astore 2
      // 012: dup
      // 013: bipush 1
      // 014: aaload
      // 015: checkcast a/_F
      // 018: astore 5
      // 01a: pop
      // 01b: getstatic a/S7.a J
      // 01e: lload 3
      // 01f: lxor
      // 020: lstore 3
      // 021: ldc2_w -8812398623817223373
      // 024: lload 3
      // 025: invokedynamic ú (JJ)[I bsm=a/S7.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02a: aload 0
      // 02b: getfield a/S7.this$0 La/qc;
      // 02e: ldc2_w -8811446921056119068
      // 031: lload 3
      // 032: invokedynamic î (Ljava/lang/Object;JJ)La/MW; bsm=a/S7.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 037: ldc2_w -8813175919794228698
      // 03a: lload 3
      // 03b: invokedynamic É (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=a/S7.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 040: checkcast a/mt
      // 043: astore 7
      // 045: astore 6
      // 047: aload 7
      // 049: ifnull 080
      // 04c: ldc2_w -8812306367575421509
      // 04f: lload 3
      // 050: invokedynamic ú (JJ)La/ia; bsm=a/S7.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 055: ldc2_w -8810666259091014076
      // 058: lload 3
      // 059: invokedynamic É (Ljava/lang/Object;JJ)La/Lb; bsm=a/S7.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05e: aload 5
      // 060: aload 7
      // 062: ldc2_w -8811389855579548207
      // 065: lload 3
      // 066: invokedynamic É (Ljava/lang/Object;JJ)La/Pg; bsm=a/S7.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06b: aload 2
      // 06c: ldc2_w -8811804411860356035
      // 06f: lload 3
      // 070: invokedynamic É (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/S7.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 075: ireturn
      // 076: ldc2_w -8810437137110330532
      // 079: lload 3
      // 07a: invokedynamic ú (Ljava/lang/Object;JJ)La/Pl; bsm=a/S7.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07f: athrow
      // 080: aload 0
      // 081: getfield a/S7.this$0 La/qc;
      // 084: ldc2_w -8811603164715850099
      // 087: lload 3
      // 088: invokedynamic î (Ljava/lang/Object;JJ)La/MY; bsm=a/S7.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08d: ldc2_w -8811568261970998071
      // 090: lload 3
      // 091: invokedynamic É (Ljava/lang/Object;JJ)Ljava/lang/CharSequence; bsm=a/S7.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 096: astore 8
      // 098: aload 0
      // 099: lconst_0
      // 09a: lload 3
      // 09b: lcmp
      // 09c: ifgt 10b
      // 09f: aload 6
      // 0a1: ifnull 10b
      // 0a4: getfield a/S7.E Ljava/lang/String;
      // 0a7: aload 8
      // 0a9: invokevirtual java/lang/String.contentEquals (Ljava/lang/CharSequence;)Z
      // 0ac: ifne 10a
      // 0af: goto 0bc
      // 0b2: ldc2_w -8810437137110330532
      // 0b5: lload 3
      // 0b6: invokedynamic ú (Ljava/lang/Object;JJ)La/Pl; bsm=a/S7.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bb: athrow
      // 0bc: aload 0
      // 0bd: aload 8
      // 0bf: invokeinterface java/lang/CharSequence.toString ()Ljava/lang/String; 1
      // 0c4: putfield a/S7.E Ljava/lang/String;
      // 0c7: aload 0
      // 0c8: getfield a/S7.E Ljava/lang/String;
      // 0cb: ldc2_w -8811683552309536206
      // 0ce: lload 3
      // 0cf: invokedynamic ú (Ljava/lang/Object;JJ)La/D7; bsm=a/S7.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d4: astore 9
      // 0d6: aload 0
      // 0d7: aload 9
      // 0d9: aload 6
      // 0db: ifnull 0fe
      // 0de: ifnonnull 0fc
      // 0e1: goto 0ee
      // 0e4: ldc2_w -8810437137110330532
      // 0e7: lload 3
      // 0e8: invokedynamic ú (Ljava/lang/Object;JJ)La/Pl; bsm=a/S7.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ed: athrow
      // 0ee: aconst_null
      // 0ef: goto 107
      // 0f2: ldc2_w -8810437137110330532
      // 0f5: lload 3
      // 0f6: invokedynamic ú (Ljava/lang/Object;JJ)La/Pl; bsm=a/S7.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fb: athrow
      // 0fc: aload 9
      // 0fe: ldc2_w -8812092112281551287
      // 101: lload 3
      // 102: invokedynamic ú (Ljava/lang/Object;JJ)La/CNH; bsm=a/S7.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 107: putfield a/S7.s La/CNH;
      // 10a: aload 0
      // 10b: getfield a/S7.s La/CNH;
      // 10e: ifnull 159
      // 111: ldc2_w -8812306367575421509
      // 114: lload 3
      // 115: invokedynamic ú (JJ)La/ia; bsm=a/S7.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11a: ldc2_w -8810666259091014076
      // 11d: lload 3
      // 11e: invokedynamic É (Ljava/lang/Object;JJ)La/Lb; bsm=a/S7.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 123: aload 5
      // 125: aload 0
      // 126: getfield a/S7.s La/CNH;
      // 129: aload 2
      // 12a: ldc2_w -8811745632196305679
      // 12d: lload 3
      // 12e: invokedynamic É (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/S7.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 133: aload 6
      // 135: ifnull 156
      // 138: goto 145
      // 13b: ldc2_w -8810437137110330532
      // 13e: lload 3
      // 13f: invokedynamic ú (Ljava/lang/Object;JJ)La/Pl; bsm=a/S7.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 144: athrow
      // 145: ifeq 159
      // 148: goto 155
      // 14b: ldc2_w -8810437137110330532
      // 14e: lload 3
      // 14f: invokedynamic ú (Ljava/lang/Object;JJ)La/Pl; bsm=a/S7.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 154: athrow
      // 155: bipush 1
      // 156: goto 15a
      // 159: bipush 0
      // 15a: ireturn
      // try (36 -> 54): 54 a/Pl
      // try (67 -> 78): 79 a/Pl
      // try (93 -> 98): 99 a/Pl
      // try (97 -> 105): 105 a/Pl
      // try (115 -> 132): 133 a/Pl
      // try (117 -> 138): 139 a/Pl
   }

   @Override
   protected void q(_F param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/S7.a J
      // 03: ldc2_w 135254618220556
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -5158757352619667729
      // 0b: lload 2
      // 0c: invokedynamic ú (JJ)[I bsm=a/S7.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 4
      // 13: aload 4
      // 15: aload 0
      // 16: getfield a/S7.this$0 La/qc;
      // 19: ldc2_w -5158020063215899848
      // 1c: lload 2
      // 1d: invokedynamic î (Ljava/lang/Object;JJ)La/MW; bsm=a/S7.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22: ldc2_w -5157408202518474758
      // 25: lload 2
      // 26: invokedynamic É (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=a/S7.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b: checkcast a/mt
      // 2e: astore 5
      // 30: ifnull 79
      // 33: aload 5
      // 35: ifnull 7e
      // 38: goto 45
      // 3b: ldc2_w -5159029799818023296
      // 3e: lload 2
      // 3f: invokedynamic ú (Ljava/lang/Object;JJ)La/Pl; bsm=a/S7.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44: athrow
      // 45: ldc2_w -5158840743375064985
      // 48: lload 2
      // 49: invokedynamic ú (JJ)La/ia; bsm=a/S7.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e: ldc2_w -5159363658520984680
      // 51: lload 2
      // 52: invokedynamic É (Ljava/lang/Object;JJ)La/Lb; bsm=a/S7.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57: aload 1
      // 58: aload 5
      // 5a: ldc2_w -5157786793233127411
      // 5d: lload 2
      // 5e: invokedynamic É (Ljava/lang/Object;JJ)La/Pg; bsm=a/S7.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 63: ldc2_w -5159379605753499105
      // 66: lload 2
      // 67: invokedynamic É (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/S7.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6c: goto 79
      // 6f: ldc2_w -5159029799818023296
      // 72: lload 2
      // 73: invokedynamic ú (Ljava/lang/Object;JJ)La/Pl; bsm=a/S7.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 78: athrow
      // 79: aload 4
      // 7b: ifnonnull bf
      // 7e: aload 0
      // 7f: getfield a/S7.s La/CNH;
      // 82: ifnull bf
      // 85: goto 92
      // 88: ldc2_w -5159029799818023296
      // 8b: lload 2
      // 8c: invokedynamic ú (Ljava/lang/Object;JJ)La/Pl; bsm=a/S7.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 91: athrow
      // 92: ldc2_w -5158840743375064985
      // 95: lload 2
      // 96: invokedynamic ú (JJ)La/ia; bsm=a/S7.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9b: ldc2_w -5159363658520984680
      // 9e: lload 2
      // 9f: invokedynamic É (Ljava/lang/Object;JJ)La/Lb; bsm=a/S7.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a4: aload 1
      // a5: aload 0
      // a6: getfield a/S7.s La/CNH;
      // a9: ldc2_w -5158592272798844827
      // ac: lload 2
      // ad: invokedynamic É (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/S7.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b2: goto bf
      // b5: ldc2_w -5159029799818023296
      // b8: lload 2
      // b9: invokedynamic ú (Ljava/lang/Object;JJ)La/Pl; bsm=a/S7.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // be: athrow
      // bf: return
      // try (19 -> 22): 23 a/Pl
      // try (20 -> 41): 42 a/Pl
      // try (46 -> 51): 52 a/Pl
      // try (48 -> 68): 69 a/Pl
   }

   @Override
   public String toString() {
      long var1 = a ^ 114239307423705L;
      int[] var10000 = d<"ú">(1134191736890079546L, var1);
      mt var4 = (mt)d<"É">(d<"î">(this.this$0, 1134367184441711853L, var1), 1132699791895885871L, var1);
      int[] var3 = var10000;

      label36: {
         try {
            if (var3 == null) {
               return a<"w">(12124, 2206944977427982660L ^ var1) + d<"É">(d<"É">(var4, 1134556190492909528L, var1), 1133950984796549018L, var1);
            }

            if (var4 == null) {
               break label36;
            }
         } catch (Pl var5) {
            throw d<"ú">(var5, 1131086707288873301L, var1);
         }

         return a<"w">(12124, 2206944977427982660L ^ var1) + d<"É">(d<"É">(var4, 1134556190492909528L, var1), 1133950984796549018L, var1);
      }

      String var7 = this.E;
      return a<"w">(17395, 5091720449391625706L ^ var1) + var7;
   }

   static {
      b();
      long var11 = a ^ 113892248495335L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[2];
      int var18 = 0;
      String var17 = "ÓÎ\u009e\u008e?Kµç\u0001ÕNzn=£j\u0010(ÛêP;òR\u008cmÞ38Á©W\u0089";
      int var19 = "ÓÎ\u009e\u008e?Kµç\u0001ÕNzn=£j\u0010(ÛêP;òR\u008cmÞ38Á©W\u0089".length();
      char var16 = 16;
      int var15 = -1;

      while (true) {
         byte[] var21 = var13.doFinal(var17.substring(++var15, var15 + var16).getBytes("ISO-8859-1"));
         String var27 = a(var21).intern();
         int var10001 = -1;
         var20[var18++] = var27;
         if ((var15 += var16) >= var19) {
            b = var20;
            c = new ConcurrentHashMap();
            g = new HashMap(13);
            Cipher var0;
            var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
            var10002 = SecretKeyFactory.getInstance("DES");
            var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

            for (int var1 = 1; var1 < 8; var1++) {
               var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
            }

            var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
            long[] var6 = new long[2];
            int var3 = 0;
            String var4 = "¼|öPÊRNJ«\u00813R·Þ\u0098\f";
            int var5 = "¼|öPÊRNJ«\u00813R·Þ\u0098\f".length();
            byte var2 = 0;

            do {
               var10001 = var2;
               var2 += 8;
               byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
               var10001 = var3++;
               long var8 = (var7[0] & 255L) << 56
                  | (var7[1] & 255L) << 48
                  | (var7[2] & 255L) << 40
                  | (var7[3] & 255L) << 32
                  | (var7[4] & 255L) << 24
                  | (var7[5] & 255L) << 16
                  | (var7[6] & 255L) << 8
                  | var7[7] & 255L;
               byte[] var10 = var0.doFinal(
                  new byte[]{
                     (byte)(var8 >>> 56),
                     (byte)(var8 >>> 48),
                     (byte)(var8 >>> 40),
                     (byte)(var8 >>> 32),
                     (byte)(var8 >>> 24),
                     (byte)(var8 >>> 16),
                     (byte)(var8 >>> 8),
                     (byte)var8
                  }
               );
               long var10004 = (var10[0] & 255L) << 56
                  | (var10[1] & 255L) << 48
                  | (var10[2] & 255L) << 40
                  | (var10[3] & 255L) << 32
                  | (var10[4] & 255L) << 24
                  | (var10[5] & 255L) << 16
                  | (var10[6] & 255L) << 8
                  | var10[7] & 255L;
               byte var31 = -1;
               var6[var10001] = var10004;
            } while (var2 < var5);

            e = var6;
            f = new ConcurrentHashMap();
            return;
         }

         var16 = var17.charAt(var15);
      }
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static String a(byte[] var0) {
      int var1 = 0;
      int var2;
      char[] var3 = new char[var2 = var0.length];

      for (int var4 = 0; var4 < var2; var4++) {
         int var5;
         if ((var5 = 255 & var0[var4]) < 192) {
            var3[var1++] = (char)var5;
         } else if (var5 < 224) {
            char var6 = (char)((char)(var5 & 31) << 6);
            byte var8 = var0[++var4];
            var6 = (char)(var6 | (char)(var8 & 63));
            var3[var1++] = var6;
         } else if (var4 < var2 - 2) {
            char var12 = (char)((char)(var5 & 15) << '\f');
            byte var9 = var0[++var4];
            var12 = (char)(var12 | (char)(var9 & 63) << 6);
            var9 = var0[++var4];
            var12 = (char)(var12 | (char)(var9 & 63));
            var3[var1++] = var12;
         }
      }

      return new String(var3, 0, var1);
   }

   private static String a(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 18860;
      UUID var10 = new UUID(var5, var1);
      Object var10000 = c.get(var10);
      if (var10000 != null) {
         return (String)var10000;
      }

      Object[] var4;
      try {
         Long var3 = Thread.currentThread().threadId();
         var4 = (Object[])d.get(var3);
         if (var4 == null) {
            var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            d.put(var3, var4);
         }
      } catch (Exception var11) {
         throw new RuntimeException("a/S7", var11);
      }

      byte[] var6 = new byte[8];
      var6[0] = (byte)(var1 >>> 56);

      for (int var7 = 1; var7 < 8; var7++) {
         var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
      }

      DESKeySpec var12 = new DESKeySpec(var6);
      SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var12);
      ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
      byte[] var9 = b[var5].getBytes("ISO-8859-1");
      String var13 = a(((Cipher)var4[0]).doFinal(var9));
      var10000 = c.putIfAbsent(var10, var13);
      if (var10000 == null) {
         var10000 = var13;
      }

      return (String)var10000;
   }

   private static String a(int var0, long var1, String var3, int var4, long var5) {
      if (var0 == var4 && var1 == var5) {
         return var3;
      } else {
         throw new IllegalArgumentException();
      }
   }

   private static Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = a(var4, var5);
      var1.setTarget(MethodHandles.insertArguments("a", 0, var4, var5, var7));
      return var7;
   }

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/S7" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 26909;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = f.get(var14);
      if (var10000 != null) {
         return (Integer)var10000;
      }

      byte[] var4 = new byte[]{
         (byte)(var1 >>> 56),
         (byte)(var1 >>> 48),
         (byte)(var1 >>> 40),
         (byte)(var1 >>> 32),
         (byte)(var1 >>> 24),
         (byte)(var1 >>> 16),
         (byte)(var1 >>> 8),
         (byte)var1
      };
      long var5 = e[var3];
      byte[] var7 = new byte[]{
         (byte)(var5 >>> 56),
         (byte)(var5 >>> 48),
         (byte)(var5 >>> 40),
         (byte)(var5 >>> 32),
         (byte)(var5 >>> 24),
         (byte)(var5 >>> 16),
         (byte)(var5 >>> 8),
         (byte)var5
      };
      Long var8 = Thread.currentThread().threadId();
      Object[] var9 = (Object[])g.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            g.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/S7", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = f.putIfAbsent(var14, var17);
      if (var10000 == null) {
         var10000 = var17;
      }

      return (Integer)var10000;
   }

   private static int a(int var0, long var1, int var3, int var4, long var5) {
      if (var0 == var4 && var1 == var5) {
         return var3;
      } else {
         throw new IllegalArgumentException();
      }
   }

   private static int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = b(var4, var5);
      var1.setTarget(MethodHandles.insertArguments("a", 0, var4, var5, var7));
      return var7;
   }

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/S7" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (i[var4] != null) {
         return var4;
      }

      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 1;
         case 1 -> 14;
         case 2 -> 12;
         case 3 -> 5;
         case 4 -> 52;
         case 5 -> 20;
         case 6 -> 18;
         case 7 -> 15;
         case 8 -> 47;
         case 9 -> 55;
         case 10 -> 23;
         case 11 -> 50;
         case 12 -> 59;
         case 13 -> 28;
         case 14 -> 13;
         case 15 -> 32;
         case 16 -> 63;
         case 17 -> 53;
         case 18 -> 27;
         case 19 -> 10;
         case 20 -> 44;
         case 21 -> 51;
         case 22 -> 7;
         case 23 -> 31;
         case 24 -> 24;
         case 25 -> 19;
         case 26 -> 17;
         case 27 -> 61;
         case 28 -> 54;
         case 29 -> 36;
         case 30 -> 33;
         case 31 -> 41;
         case 32 -> 6;
         case 33 -> 49;
         case 34 -> 57;
         case 35 -> 29;
         case 36 -> 42;
         case 37 -> 4;
         case 38 -> 26;
         case 39 -> 9;
         case 40 -> 21;
         case 41 -> 58;
         case 42 -> 35;
         case 43 -> 11;
         case 44 -> 30;
         case 45 -> 48;
         case 46 -> 37;
         case 47 -> 34;
         case 48 -> 45;
         case 49 -> 46;
         case 50 -> 38;
         case 51 -> 43;
         case 52 -> 16;
         case 53 -> 0;
         case 54 -> 25;
         case 55 -> 60;
         case 56 -> 56;
         case 57 -> 22;
         case 58 -> 39;
         case 59 -> 2;
         case 60 -> 62;
         case 61 -> 8;
         case 62 -> 40;
         default -> 3;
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

      i[var4] = new String(var13);
      return var4;
   }

   private static void b() {
      h[0] = "|g&\u007f";
      h[1] = "\u00116l\u001c";
      h[2] = "3\u001d";
      h[3] = "3g'`";
      h[4] = "!zO\u0005";
      h[5] = "&<)L";
      h[6] = "}J4\u0000";
      h[7] = "9E}V";
      h[8] = "(]G\u001f";
      h[9] = "vAk\u0006'A}NzIJE}RN\u0002xXyN~\u0002";
      h[10] = "1G./\u0006";
      h[11] = "Q3jb";
      h[12] = "\u00114+y";
      h[13] = "QW%T";
      h[14] = "\u000f~`I";
      h[15] = "^~Q!";
      h[16] = boolean.class;
      i[16] = "java/lang/Boolean";
      h[17] = "x98!7\u0010s6)nJ\b`1 '";
      h[18] = "L9\u007f\u0013&!G6n\\G/L=j\u0006";
      h[19] = void.class;
      i[19] = "java/lang/Void";
      h[20] = "\u001d\u007f*U";
      h[21] = float.class;
      i[21] = "java/lang/Float";
      h[22] = int.class;
      i[22] = "java/lang/Integer";
      h[23] = "(d#_|\u007f]D(Pm0<J#[ijH";
      h[24] = "3\t5\u0002";
      h[25] = "\u0010\u000eFfq+MO\u001cd\u0012/*OH>-$I\u0012\u001ajxF\u0011KF0p%L\u0019\u0012e\u0012";
      h[26] = "*h\\F}\u001dw)\u0006D\u001e4\u0010}\r\u0017xOsyP\u0017upz.\tW/\u001d`-\r^\u001e";
      h[27] = "s+ZN5iv.\rS\f#\u001a&[\bc>$&VZ}X";
      h[28] = "\f\u001a5U>v^CvWU$1\u00161Llt\tH \neO\u0000Is\u000b93Z\u001a&TU#\\\u001c>Z- ^L#6";
      h[29] = "5FT\r+p>D\u00033\u000fN8\u0016@P'wjO\u0003RL";
      h[30] = "$\u001fM$>N!\u001a\u001a9\u00079M\u0011\u001e%j\u000f \u0017\u0016`{\u007f";
      h[31] = "n\u0019C2\u0016\u0014k\u001c\u0014//c\u0007\u0014Bt@C9\u0014O&^%";
      h[32] = "lmTf92ih\u0003{\u0000E\u0005`\u0018\"};dd\u0012&q\u0003";
      h[33] = "\u0001H\u0001\u001cvQ\u0007\u0019Q\u0004JT>L\u0017X#\u000e\u0002\u0001\tZ*7\u0001H\u0001\u001cvQ\u0007\u0019Q\u0004J";
      h[34] = "\u0010,p\rrpJ\u007f%R\u001eU!}w^a0G{&\u000ey\f";
      h[35] = "lnvr\"Hik!o\u001b;\u0005cw4t\u001f;czfjy";
      h[36] = "\u0013\u0004\u00138kL\u0018\u0006D\u0006Jr\u0013\u0004\u00138kL\u0018\u0006D\u0006";
      h[37] = "8sL+(\u0001qp\u0007#L\u001f\u0001r\t*!\nh:Ds/m";
      h[38] = "DA9G\u007fGADnZF/-OjF+\u0006@Ib\u0003:vC\u001f>U HC\u0012lKF\u0018\u0010\u0019j\\x\u0018\u001dKt:(K\u0016Mc\u0004(FDS\u0005T{MBD;Tv\u001f\\\"kJ\u007f\u000b\u0015Co@{\u0007-Kf\u0006;O\u001cNcQ&v";
      h[39] = "e>-\u0011:l7gn\u0013Q\u000eX2)\bhn`l8NaUg89\rm3aii\u0015Q958&\u001e):7h;r";
      h[40] = "B\fl5.?\u001aWw:\u001f\u000e0n+=b>\b\u0001'i '";
      h[41] = "y^\"lr\bz@{i\t&D\u0010%hn\u0011tP749k";
      h[42] = "\u0010wHi\u0003\u001e\u0015r\u001ft:fyzI/UIGzD}K/";
      h[43] = "g<W\u0014\r'9{NCr65A\u0005KNs;=_\u0018\u001b,W";
      h[44] = "^\"\u000fREq\f{LP.\u0005c.\u000bK\u0017s[p\u001a\r\u001eH\\$\u001bN\u0012.ZuKV.!\u0000#\b\b\u001f$\u0005t\u00151Dt\u0007gD\\^w\u0003nu";
      h[45] = "Pl\u0010iGp\u00025Sk,\u0014m`\u0014p\u0015rU>\u00056\u001cI\\?V7@5\u0006l\u0003h, \u000em\u00173\u001d%\u000b:\n\nFu\t)[g\\v\r j";
      h[46] = "?=\u0000&4\u0002gf\u001b)\u00053V_F2aG\u007f<E,8B";
      h[47] = "\fw-A0eAi/H\t<3d}Z6?W5mO1Y\fw-A0eAi/H\t";
      h[48] = "Uln\u00109\u000bY8,\tH\rikc\fu\\\u0015do\u000f'd";
      h[49] = "v\u001a>\u001f[Z.A%\u0010jk\u0010x%@\u000b\\'E'\u0017PG";
      h[50] = "Ojyg\u0019\u001eM=\"|s}/?%'\u001cE\u0011?(u\u0002#";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = h[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(i[var4], false, S7.class.getClassLoader());
            h[var4] = var5;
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
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = i[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = c(var12, var10, var11);
         if (var13 != null) {
            h[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
               if (var13 != null) {
                  h[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = f(1313159231395312L, 0L);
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
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = i[var4];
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
            h[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(1313159231395312L, 0L);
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
                  h[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = f(1313159231395312L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 238 && var8 != 'c' && var8 != 'u' && var8 != 255) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)h[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 201) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 250) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)h[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 238) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'c') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'u') {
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

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/S7" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
