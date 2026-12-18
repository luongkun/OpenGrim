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

public class vG {
   private final nQ b;
   private @Nullable I_ Z;
   private @Nullable OB g;
   private boolean t;
   private boolean U;
   private long A;
   private int p;
   private long q;
   private boolean a;
   private int T;
   private int o;
   private int z;
   private int f;
   private static final long c = odd.oN(MethodHandles.lookup().lookupClass());
   private static final long[] d;
   private static final ConcurrentMap e;
   private static final Map h = new HashMap(13);
   private static final long i;
   private static final Object[] j = new Object[8];
   private static final String[] k = new String[8];

   vG(nQ var1, long var2) {
      var2 = c ^ var2;
      super();
      this.p = a<"m">(8037, 1402701544431461865L ^ var2);
      this.q = i;
      this.b = Objects.requireNonNull(var1, null);
   }

   void s(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 1
      // 01: dup
      // 02: bipush 0
      // 03: aaload
      // 04: checkcast java/lang/Boolean
      // 07: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 0a: istore 4
      // 0c: dup
      // 0d: bipush 1
      // 0e: aaload
      // 0f: checkcast java/lang/Long
      // 12: invokevirtual java/lang/Long.longValue ()J
      // 15: lstore 2
      // 16: pop
      // 17: getstatic a/vG.c J
      // 1a: lload 2
      // 1b: lxor
      // 1c: lstore 2
      // 1d: lload 2
      // 1e: dup2
      // 1f: ldc2_w 113434724040911
      // 22: lxor
      // 23: lstore 5
      // 25: pop2
      // 26: ldc2_w 4337203685377980983
      // 29: lload 2
      // 2a: invokedynamic Ø (JJ)Z bsm=a/vG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f: istore 7
      // 31: aload 0
      // 32: iload 7
      // 34: ifeq 5c
      // 37: iload 4
      // 39: putfield a/vG.t Z
      // 3c: iload 4
      // 3e: ifne 7a
      // 41: goto 4e
      // 44: ldc2_w 4337022418316770765
      // 47: lload 2
      // 48: invokedynamic Ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/vG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d: athrow
      // 4e: aload 0
      // 4f: goto 5c
      // 52: ldc2_w 4337022418316770765
      // 55: lload 2
      // 56: invokedynamic Ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/vG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b: athrow
      // 5c: aconst_null
      // 5d: lload 5
      // 5f: aconst_null
      // 60: bipush 3
      // 61: anewarray 4
      // 64: dup_x1
      // 65: swap
      // 66: bipush 2
      // 67: swap
      // 68: aastore
      // 69: dup_x2
      // 6a: dup_x2
      // 6b: pop
      // 6c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 6f: bipush 1
      // 70: swap
      // 71: aastore
      // 72: dup_x1
      // 73: swap
      // 74: bipush 0
      // 75: swap
      // 76: aastore
      // 77: invokevirtual a/vG.S ([Ljava/lang/Object;)V
      // 7a: return
      // try (28 -> 35): 36 a/Pl
      // try (31 -> 41): 42 a/Pl
   }

   void b(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 1
      // 003: aaload
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 4
      // 00c: dup
      // 00d: bipush 0
      // 00e: aaload
      // 00f: checkcast a/BV
      // 012: astore 2
      // 013: dup
      // 014: bipush 2
      // 015: aaload
      // 016: checkcast a/ZZ
      // 019: astore 3
      // 01a: pop
      // 01b: getstatic a/vG.c J
      // 01e: lload 4
      // 020: lxor
      // 021: lstore 4
      // 023: lload 4
      // 025: dup2
      // 026: ldc2_w 72094910599826
      // 029: lxor
      // 02a: lstore 6
      // 02c: dup2
      // 02d: ldc2_w 130199153668445
      // 030: lxor
      // 031: lstore 8
      // 033: pop2
      // 034: ldc2_w 5594251961535515557
      // 037: lload 4
      // 039: invokedynamic Ø (JJ)Z bsm=a/vG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03e: aload 2
      // 03f: invokevirtual a/BV.m ()La/Fg;
      // 042: invokevirtual a/Fg.g ()La/CJ2;
      // 045: astore 11
      // 047: istore 10
      // 049: aload 11
      // 04b: iload 10
      // 04d: ifeq 063
      // 050: ifnull 081
      // 053: goto 061
      // 056: ldc2_w 5594072893698755679
      // 059: lload 4
      // 05b: invokedynamic Ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/vG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 060: athrow
      // 061: aload 11
      // 063: iload 10
      // 065: ifeq 092
      // 068: aload 11
      // 06a: invokevirtual a/CJ2.Q ()La/OB;
      // 06d: invokevirtual a/OB.a ()La/CJ2;
      // 070: if_acmpeq 090
      // 073: goto 081
      // 076: ldc2_w 5594072893698755679
      // 079: lload 4
      // 07b: invokedynamic Ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/vG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 080: athrow
      // 081: aconst_null
      // 082: goto 095
      // 085: ldc2_w 5594072893698755679
      // 088: lload 4
      // 08a: invokedynamic Ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/vG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08f: athrow
      // 090: aload 11
      // 092: invokevirtual a/CJ2.Q ()La/OB;
      // 095: astore 12
      // 097: aload 0
      // 098: aload 12
      // 09a: iload 10
      // 09c: ifeq 0c3
      // 09f: instanceof a/I_
      // 0a2: ifeq 0cd
      // 0a5: goto 0b3
      // 0a8: ldc2_w 5594072893698755679
      // 0ab: lload 4
      // 0ad: invokedynamic Ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/vG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b2: athrow
      // 0b3: aload 12
      // 0b5: goto 0c3
      // 0b8: ldc2_w 5594072893698755679
      // 0bb: lload 4
      // 0bd: invokedynamic Ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/vG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c2: athrow
      // 0c3: checkcast a/I_
      // 0c6: astore 13
      // 0c8: aload 13
      // 0ca: goto 0ce
      // 0cd: aconst_null
      // 0ce: lload 8
      // 0d0: aload 12
      // 0d2: bipush 3
      // 0d3: anewarray 4
      // 0d6: dup_x1
      // 0d7: swap
      // 0d8: bipush 2
      // 0d9: swap
      // 0da: aastore
      // 0db: dup_x2
      // 0dc: dup_x2
      // 0dd: pop
      // 0de: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0e1: bipush 1
      // 0e2: swap
      // 0e3: aastore
      // 0e4: dup_x1
      // 0e5: swap
      // 0e6: bipush 0
      // 0e7: swap
      // 0e8: aastore
      // 0e9: invokevirtual a/vG.S ([Ljava/lang/Object;)V
      // 0ec: aload 0
      // 0ed: getfield a/vG.Z La/I_;
      // 0f0: astore 13
      // 0f2: aload 0
      // 0f3: getfield a/vG.U Z
      // 0f6: ifeq 152
      // 0f9: aload 13
      // 0fb: ifnull 152
      // 0fe: goto 10c
      // 101: ldc2_w 5594072893698755679
      // 104: lload 4
      // 106: invokedynamic Ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/vG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10b: athrow
      // 10c: aload 0
      // 10d: lload 6
      // 10f: aload 13
      // 111: aload 0
      // 112: getfield a/vG.g La/OB;
      // 115: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 118: checkcast a/OB
      // 11b: aload 2
      // 11c: invokevirtual a/BV.Q ()La/B8;
      // 11f: aload 3
      // 120: bipush 5
      // 121: anewarray 4
      // 124: dup_x1
      // 125: swap
      // 126: bipush 4
      // 127: swap
      // 128: aastore
      // 129: dup_x1
      // 12a: swap
      // 12b: bipush 3
      // 12c: swap
      // 12d: aastore
      // 12e: dup_x1
      // 12f: swap
      // 130: bipush 2
      // 131: swap
      // 132: aastore
      // 133: dup_x1
      // 134: swap
      // 135: bipush 1
      // 136: swap
      // 137: aastore
      // 138: dup_x2
      // 139: dup_x2
      // 13a: pop
      // 13b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 13e: bipush 0
      // 13f: swap
      // 140: aastore
      // 141: invokevirtual a/vG.l ([Ljava/lang/Object;)V
      // 144: goto 152
      // 147: ldc2_w 5594072893698755679
      // 14a: lload 4
      // 14c: invokedynamic Ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/vG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 151: athrow
      // 152: return
      // try (40 -> 44): 45 a/Pl
      // try (50 -> 56): 57 a/Pl
      // try (52 -> 63): 63 a/Pl
      // try (70 -> 76): 77 a/Pl
      // try (74 -> 82): 83 a/Pl
      // try (117 -> 122): 123 a/Pl
      // try (120 -> 167): 168 a/Pl
   }

   private void S(Object @Nullable [] param1) {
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
      // 004: checkcast a/I_
      // 007: astore 5
      // 009: dup
      // 00a: bipush 2
      // 00b: aaload
      // 00c: checkcast a/OB
      // 00f: astore 4
      // 011: dup
      // 012: bipush 1
      // 013: aaload
      // 014: checkcast java/lang/Long
      // 017: invokevirtual java/lang/Long.longValue ()J
      // 01a: lstore 2
      // 01b: pop
      // 01c: getstatic a/vG.c J
      // 01f: lload 2
      // 020: lxor
      // 021: lstore 2
      // 022: ldc2_w 205701868523438323
      // 025: lload 2
      // 026: invokedynamic Ø (JJ)Z bsm=a/vG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02b: istore 6
      // 02d: aload 0
      // 02e: getfield a/vG.t Z
      // 031: ifeq 043
      // 034: aload 5
      // 036: goto 044
      // 039: ldc2_w 205563484509897511
      // 03c: lload 2
      // 03d: invokedynamic Ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/vG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 042: athrow
      // 043: aconst_null
      // 044: astore 7
      // 046: aload 7
      // 048: ifnull 059
      // 04b: bipush 1
      // 04c: goto 05a
      // 04f: ldc2_w 205563484509897511
      // 052: lload 2
      // 053: invokedynamic Ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/vG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 058: athrow
      // 059: bipush 0
      // 05a: istore 8
      // 05c: lconst_1
      // 05d: lload 2
      // 05e: lcmp
      // 05f: ifge 0b9
      // 062: iload 6
      // 064: ifne 0b9
      // 067: iload 8
      // 069: aload 0
      // 06a: getfield a/vG.U Z
      // 06d: if_icmpeq 102
      // 070: goto 07d
      // 073: ldc2_w 205563484509897511
      // 076: lload 2
      // 077: invokedynamic Ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/vG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07c: athrow
      // 07d: aload 0
      // 07e: lload 2
      // 07f: lconst_1
      // 080: lcmp
      // 081: ifle 0ef
      // 084: iload 8
      // 086: putfield a/vG.U Z
      // 089: aload 0
      // 08a: iload 6
      // 08c: ifne 0ef
      // 08f: goto 09c
      // 092: ldc2_w 205563484509897511
      // 095: lload 2
      // 096: invokedynamic Ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/vG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09b: athrow
      // 09c: sipush 29055
      // 09f: ldc2_w 7300109191062958967
      // 0a2: lload 2
      // 0a3: lxor
      // 0a4: invokedynamic m (IJ)I bsm=a/vG.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a9: putfield a/vG.a Z
      // 0ac: goto 0b9
      // 0af: ldc2_w 205563484509897511
      // 0b2: lload 2
      // 0b3: invokedynamic Ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/vG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b8: athrow
      // 0b9: iload 8
      // 0bb: ldc2_w 729562319660895000
      // 0be: lload 2
      // 0bf: lcmp
      // 0c0: ifle 0d1
      // 0c3: ifeq 0e1
      // 0c6: aload 0
      // 0c7: getfield a/vG.b La/nQ;
      // 0ca: invokeinterface a/nQ.P ()V 1
      // 0cf: iload 6
      // 0d1: ifeq 19e
      // 0d4: goto 0e1
      // 0d7: ldc2_w 205563484509897511
      // 0da: lload 2
      // 0db: invokedynamic Ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/vG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e0: athrow
      // 0e1: aload 0
      // 0e2: goto 0ef
      // 0e5: ldc2_w 205563484509897511
      // 0e8: lload 2
      // 0e9: invokedynamic Ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/vG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ee: athrow
      // 0ef: getfield a/vG.b La/nQ;
      // 0f2: invokeinterface a/nQ.m ()V 1
      // 0f7: lconst_1
      // 0f8: lload 2
      // 0f9: lcmp
      // 0fa: ifgt 102
      // 0fd: iload 6
      // 0ff: ifeq 19e
      // 102: aload 7
      // 104: lload 2
      // 105: lconst_0
      // 106: lcmp
      // 107: ifle 13f
      // 10a: iload 6
      // 10c: ifne 13f
      // 10f: goto 11c
      // 112: ldc2_w 205563484509897511
      // 115: lload 2
      // 116: invokedynamic Ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/vG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11b: athrow
      // 11c: aload 0
      // 11d: getfield a/vG.Z La/I_;
      // 120: if_acmpne 188
      // 123: goto 130
      // 126: ldc2_w 205563484509897511
      // 129: lload 2
      // 12a: invokedynamic Ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/vG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12f: athrow
      // 130: aload 7
      // 132: goto 13f
      // 135: ldc2_w 205563484509897511
      // 138: lload 2
      // 139: invokedynamic Ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/vG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13e: athrow
      // 13f: iload 6
      // 141: ifne 1a0
      // 144: ifnull 19e
      // 147: goto 154
      // 14a: ldc2_w 205563484509897511
      // 14d: lload 2
      // 14e: invokedynamic Ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/vG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 153: athrow
      // 154: aload 7
      // 156: lload 2
      // 157: lconst_1
      // 158: lcmp
      // 159: iflt 1a0
      // 15c: iload 6
      // 15e: ifne 1a0
      // 161: goto 16e
      // 164: ldc2_w 205563484509897511
      // 167: lload 2
      // 168: invokedynamic Ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/vG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16d: athrow
      // 16e: invokeinterface a/I_.D ()J 1
      // 173: aload 0
      // 174: getfield a/vG.A J
      // 177: lcmp
      // 178: ifeq 19e
      // 17b: goto 188
      // 17e: ldc2_w 205563484509897511
      // 181: lload 2
      // 182: invokedynamic Ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/vG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 187: athrow
      // 188: aload 0
      // 189: getfield a/vG.b La/nQ;
      // 18c: invokeinterface a/nQ.s ()V 1
      // 191: goto 19e
      // 194: ldc2_w 205563484509897511
      // 197: lload 2
      // 198: invokedynamic Ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/vG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19d: athrow
      // 19e: aload 7
      // 1a0: aload 0
      // 1a1: getfield a/vG.Z La/I_;
      // 1a4: if_acmpeq 1c5
      // 1a7: aload 0
      // 1a8: sipush 8037
      // 1ab: ldc2_w 1402609364326276460
      // 1ae: lload 2
      // 1af: lxor
      // 1b0: invokedynamic m (IJ)I bsm=a/vG.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b5: putfield a/vG.p I
      // 1b8: goto 1c5
      // 1bb: ldc2_w 205563484509897511
      // 1be: lload 2
      // 1bf: invokedynamic Ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/vG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c4: athrow
      // 1c5: aload 0
      // 1c6: aload 7
      // 1c8: putfield a/vG.Z La/I_;
      // 1cb: aload 0
      // 1cc: aload 7
      // 1ce: ifnonnull 1df
      // 1d1: aconst_null
      // 1d2: goto 1e1
      // 1d5: ldc2_w 205563484509897511
      // 1d8: lload 2
      // 1d9: invokedynamic Ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/vG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1de: athrow
      // 1df: aload 4
      // 1e1: putfield a/vG.g La/OB;
      // 1e4: aload 0
      // 1e5: aload 7
      // 1e7: iload 6
      // 1e9: ifne 20c
      // 1ec: ifnonnull 20a
      // 1ef: goto 1fc
      // 1f2: ldc2_w 205563484509897511
      // 1f5: lload 2
      // 1f6: invokedynamic Ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/vG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fb: athrow
      // 1fc: lconst_0
      // 1fd: goto 211
      // 200: ldc2_w 205563484509897511
      // 203: lload 2
      // 204: invokedynamic Ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/vG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 209: athrow
      // 20a: aload 7
      // 20c: invokeinterface a/I_.D ()J 1
      // 211: putfield a/vG.A J
      // 214: return
      // try (26 -> 31): 31 a/Pl
      // try (37 -> 41): 41 a/Pl
      // try (51 -> 57): 58 a/Pl
      // try (53 -> 72): 73 a/Pl
      // try (62 -> 83): 84 a/Pl
      // try (88 -> 99): 100 a/Pl
      // try (94 -> 105): 106 a/Pl
      // try (110 -> 125): 126 a/Pl
      // try (118 -> 133): 134 a/Pl
      // try (130 -> 139): 140 a/Pl
      // try (144 -> 147): 148 a/Pl
      // try (146 -> 159): 160 a/Pl
      // try (152 -> 169): 170 a/Pl
      // try (164 -> 177): 178 a/Pl
      // try (183 -> 193): 194 a/Pl
      // try (198 -> 206): 206 a/Pl
      // try (211 -> 217): 218 a/Pl
      // try (216 -> 224): 224 a/Pl
   }

   private void l(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 1
      // 003: aaload
      // 004: checkcast a/I_
      // 007: astore 6
      // 009: dup
      // 00a: bipush 0
      // 00b: aaload
      // 00c: checkcast java/lang/Long
      // 00f: invokevirtual java/lang/Long.longValue ()J
      // 012: lstore 3
      // 013: dup
      // 014: bipush 4
      // 015: aaload
      // 016: checkcast a/ZZ
      // 019: astore 5
      // 01b: dup
      // 01c: bipush 3
      // 01d: aaload
      // 01e: checkcast a/B8
      // 021: astore 2
      // 022: pop
      // 023: getstatic a/vG.c J
      // 026: lload 3
      // 027: lxor
      // 028: lstore 3
      // 029: lload 3
      // 02a: dup2
      // 02b: ldc2_w 140489876641141
      // 02e: lxor
      // 02f: lstore 8
      // 031: pop2
      // 032: ldc2_w -6839284233383582916
      // 035: lload 3
      // 036: invokedynamic Ø (JJ)Z bsm=a/vG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03b: istore 10
      // 03d: aload 0
      // 03e: iload 10
      // 040: ifne 09d
      // 043: getfield a/vG.p I
      // 046: iflt 081
      // 049: goto 056
      // 04c: ldc2_w -6839427290061496088
      // 04f: lload 3
      // 050: invokedynamic Ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/vG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 055: athrow
      // 056: aload 0
      // 057: iload 10
      // 059: ifne 0a5
      // 05c: goto 069
      // 05f: ldc2_w -6839427290061496088
      // 062: lload 3
      // 063: invokedynamic Ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/vG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 068: athrow
      // 069: getfield a/vG.q J
      // 06c: aload 2
      // 06d: invokevirtual a/B8.W ()J
      // 070: lcmp
      // 071: ifeq 0a4
      // 074: goto 081
      // 077: ldc2_w -6839427290061496088
      // 07a: lload 3
      // 07b: invokedynamic Ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/vG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 080: athrow
      // 081: aload 0
      // 082: aload 2
      // 083: aload 1
      // 084: bipush 2
      // 085: aaload
      // 086: checkcast a/OB
      // 089: invokevirtual a/B8.c (La/OB;)I
      // 08c: putfield a/vG.p I
      // 08f: aload 0
      // 090: goto 09d
      // 093: ldc2_w -6839427290061496088
      // 096: lload 3
      // 097: invokedynamic Ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/vG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09c: athrow
      // 09d: aload 2
      // 09e: invokevirtual a/B8.W ()J
      // 0a1: putfield a/vG.q J
      // 0a4: aload 0
      // 0a5: getfield a/vG.p I
      // 0a8: istore 11
      // 0aa: iload 11
      // 0ac: ifge 0ba
      // 0af: return
      // 0b0: ldc2_w -6839427290061496088
      // 0b3: lload 3
      // 0b4: invokedynamic Ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/vG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b9: athrow
      // 0ba: aload 6
      // 0bc: invokeinterface a/I_.b ()F 1
      // 0c1: fstore 12
      // 0c3: aload 6
      // 0c5: invokeinterface a/I_.r ()F 1
      // 0ca: fstore 13
      // 0cc: fload 12
      // 0ce: aload 6
      // 0d0: invokeinterface a/I_.Y ()F 1
      // 0d5: fadd
      // 0d6: fstore 14
      // 0d8: fload 13
      // 0da: aload 6
      // 0dc: invokeinterface a/I_.H ()F 1
      // 0e1: fadd
      // 0e2: fstore 15
      // 0e4: aload 5
      // 0e6: aload 2
      // 0e7: iload 11
      // 0e9: fload 12
      // 0eb: fload 13
      // 0ed: invokevirtual a/B8.J (IFF)F
      // 0f0: invokevirtual a/ZZ.x (F)D
      // 0f3: dstore 16
      // 0f5: aload 5
      // 0f7: aload 2
      // 0f8: iload 11
      // 0fa: fload 12
      // 0fc: fload 13
      // 0fe: invokevirtual a/B8.C (IFF)F
      // 101: invokevirtual a/ZZ.a (F)D
      // 104: dstore 18
      // 106: aload 5
      // 108: aload 2
      // 109: iload 11
      // 10b: fload 14
      // 10d: fload 15
      // 10f: invokevirtual a/B8.J (IFF)F
      // 112: invokevirtual a/ZZ.x (F)D
      // 115: dstore 20
      // 117: aload 5
      // 119: aload 2
      // 11a: iload 11
      // 11c: fload 14
      // 11e: fload 15
      // 120: invokevirtual a/B8.C (IFF)F
      // 123: invokevirtual a/ZZ.a (F)D
      // 126: dstore 22
      // 128: dload 16
      // 12a: dload 20
      // 12c: invokestatic java/lang/Math.min (DD)D
      // 12f: invokestatic java/lang/Math.floor (D)D
      // 132: d2i
      // 133: istore 24
      // 135: dload 18
      // 137: dload 22
      // 139: invokestatic java/lang/Math.min (DD)D
      // 13c: invokestatic java/lang/Math.floor (D)D
      // 13f: d2i
      // 140: istore 25
      // 142: aload 0
      // 143: iload 24
      // 145: iload 25
      // 147: dload 16
      // 149: dload 20
      // 14b: invokestatic java/lang/Math.max (DD)D
      // 14e: invokestatic java/lang/Math.ceil (D)D
      // 151: d2i
      // 152: iload 24
      // 154: isub
      // 155: lload 8
      // 157: dup2_x1
      // 158: pop2
      // 159: dload 18
      // 15b: dload 22
      // 15d: invokestatic java/lang/Math.max (DD)D
      // 160: invokestatic java/lang/Math.ceil (D)D
      // 163: d2i
      // 164: iload 25
      // 166: isub
      // 167: bipush 5
      // 168: anewarray 4
      // 16b: dup_x1
      // 16c: swap
      // 16d: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 170: bipush 4
      // 171: swap
      // 172: aastore
      // 173: dup_x1
      // 174: swap
      // 175: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 178: bipush 3
      // 179: swap
      // 17a: aastore
      // 17b: dup_x2
      // 17c: dup_x2
      // 17d: pop
      // 17e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 181: bipush 2
      // 182: swap
      // 183: aastore
      // 184: dup_x1
      // 185: swap
      // 186: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 189: bipush 1
      // 18a: swap
      // 18b: aastore
      // 18c: dup_x1
      // 18d: swap
      // 18e: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 191: bipush 0
      // 192: swap
      // 193: aastore
      // 194: invokevirtual a/vG.Z ([Ljava/lang/Object;)V
      // 197: return
      // try (37 -> 42): 43 a/Pl
      // try (40 -> 50): 51 a/Pl
      // try (47 -> 60): 61 a/Pl
      // try (55 -> 74): 75 a/Pl
      // try (85 -> 88): 88 a/Pl
   }

   private void Z(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 3
      // 003: aaload
      // 004: checkcast java/lang/Integer
      // 007: invokevirtual java/lang/Integer.intValue ()I
      // 00a: istore 2
      // 00b: dup
      // 00c: bipush 4
      // 00d: aaload
      // 00e: checkcast java/lang/Integer
      // 011: invokevirtual java/lang/Integer.intValue ()I
      // 014: istore 4
      // 016: dup
      // 017: bipush 0
      // 018: aaload
      // 019: checkcast java/lang/Integer
      // 01c: invokevirtual java/lang/Integer.intValue ()I
      // 01f: istore 5
      // 021: dup
      // 022: bipush 1
      // 023: aaload
      // 024: checkcast java/lang/Integer
      // 027: invokevirtual java/lang/Integer.intValue ()I
      // 02a: istore 3
      // 02b: dup
      // 02c: bipush 2
      // 02d: aaload
      // 02e: checkcast java/lang/Long
      // 031: invokevirtual java/lang/Long.longValue ()J
      // 034: lstore 6
      // 036: pop
      // 037: getstatic a/vG.c J
      // 03a: lload 6
      // 03c: lxor
      // 03d: lstore 6
      // 03f: ldc2_w 740173480373143660
      // 042: lload 6
      // 044: invokedynamic Ø (JJ)Z bsm=a/vG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 049: istore 8
      // 04b: aload 0
      // 04c: iload 8
      // 04e: ifne 14b
      // 051: getfield a/vG.a Z
      // 054: ifeq 119
      // 057: goto 065
      // 05a: ldc2_w 740030698084502456
      // 05d: lload 6
      // 05f: invokedynamic Ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/vG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 064: athrow
      // 065: iload 5
      // 067: aload 0
      // 068: lload 6
      // 06a: lconst_0
      // 06b: lcmp
      // 06c: ifle 0c0
      // 06f: iload 8
      // 071: ifne 0c0
      // 074: goto 082
      // 077: ldc2_w 740030698084502456
      // 07a: lload 6
      // 07c: invokedynamic Ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/vG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 081: athrow
      // 082: getfield a/vG.T I
      // 085: if_icmpne 119
      // 088: goto 096
      // 08b: ldc2_w 740030698084502456
      // 08e: lload 6
      // 090: invokedynamic Ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/vG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 095: athrow
      // 096: iload 3
      // 097: lload 6
      // 099: lconst_0
      // 09a: lcmp
      // 09b: iflt 0d5
      // 09e: iload 8
      // 0a0: ifne 0d5
      // 0a3: goto 0b1
      // 0a6: ldc2_w 740030698084502456
      // 0a9: lload 6
      // 0ab: invokedynamic Ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/vG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b0: athrow
      // 0b1: aload 0
      // 0b2: goto 0c0
      // 0b5: ldc2_w 740030698084502456
      // 0b8: lload 6
      // 0ba: invokedynamic Ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/vG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bf: athrow
      // 0c0: getfield a/vG.o I
      // 0c3: if_icmpne 119
      // 0c6: iload 2
      // 0c7: goto 0d5
      // 0ca: ldc2_w 740030698084502456
      // 0cd: lload 6
      // 0cf: invokedynamic Ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/vG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d4: athrow
      // 0d5: iload 8
      // 0d7: lconst_1
      // 0d8: lload 6
      // 0da: lcmp
      // 0db: ifge 10a
      // 0de: ifne 106
      // 0e1: aload 0
      // 0e2: getfield a/vG.z I
      // 0e5: if_icmpne 119
      // 0e8: goto 0f6
      // 0eb: ldc2_w 740030698084502456
      // 0ee: lload 6
      // 0f0: invokedynamic Ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/vG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f5: athrow
      // 0f6: iload 4
      // 0f8: goto 106
      // 0fb: ldc2_w 740030698084502456
      // 0fe: lload 6
      // 100: invokedynamic Ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/vG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 105: athrow
      // 106: aload 0
      // 107: getfield a/vG.f I
      // 10a: if_icmpne 119
      // 10d: return
      // 10e: ldc2_w 740030698084502456
      // 111: lload 6
      // 113: invokedynamic Ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/vG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 118: athrow
      // 119: aload 0
      // 11a: getfield a/vG.b La/nQ;
      // 11d: iload 5
      // 11f: iload 3
      // 120: iload 2
      // 121: iload 4
      // 123: invokeinterface a/nQ.O (IIII)V 5
      // 128: aload 0
      // 129: sipush 29654
      // 12c: ldc2_w 1950681580657293635
      // 12f: lload 6
      // 131: lxor
      // 132: invokedynamic m (IJ)I bsm=a/vG.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 137: putfield a/vG.a Z
      // 13a: aload 0
      // 13b: iload 5
      // 13d: putfield a/vG.T I
      // 140: aload 0
      // 141: iload 3
      // 142: putfield a/vG.o I
      // 145: aload 0
      // 146: iload 2
      // 147: putfield a/vG.z I
      // 14a: aload 0
      // 14b: iload 4
      // 14d: putfield a/vG.f I
      // 150: return
      // try (40 -> 45): 46 a/Pl
      // try (43 -> 58): 59 a/Pl
      // try (50 -> 65): 66 a/Pl
      // try (63 -> 77): 78 a/Pl
      // try (70 -> 83): 84 a/Pl
      // try (88 -> 91): 92 a/Pl
      // try (96 -> 105): 106 a/Pl
      // try (102 -> 111): 112 a/Pl
      // try (116 -> 120): 120 a/Pl
   }

   static {
      a();
      long var5 = c ^ 113347976708110L;
      Cipher var7;
      Cipher var10000 = var7 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var8 = 1; var8 < 8; var8++) {
         var10003[var8] = (byte)(var5 << var8 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var13 = new long[3];
      int var10 = 0;
      String var11 = "ï¥æ[þÌÈðûyÌuÝ*\u0088~¨¼\u0011ëµ¿\u008eø";
      int var12 = "ï¥æ[þÌÈðûyÌuÝ*\u0088~¨¼\u0011ëµ¿\u008eø".length();
      byte var9 = 0;

      do {
         int var10001 = var9;
         var9 += 8;
         byte[] var14 = var11.substring(var10001, var9).getBytes("ISO-8859-1");
         var10001 = var10++;
         long var15 = (var14[0] & 255L) << 56
            | (var14[1] & 255L) << 48
            | (var14[2] & 255L) << 40
            | (var14[3] & 255L) << 32
            | (var14[4] & 255L) << 24
            | (var14[5] & 255L) << 16
            | (var14[6] & 255L) << 8
            | var14[7] & 255L;
         byte[] var17 = var7.doFinal(
            new byte[]{
               (byte)(var15 >>> 56),
               (byte)(var15 >>> 48),
               (byte)(var15 >>> 40),
               (byte)(var15 >>> 32),
               (byte)(var15 >>> 24),
               (byte)(var15 >>> 16),
               (byte)(var15 >>> 8),
               (byte)var15
            }
         );
         long var10004 = (var17[0] & 255L) << 56
            | (var17[1] & 255L) << 48
            | (var17[2] & 255L) << 40
            | (var17[3] & 255L) << 32
            | (var17[4] & 255L) << 24
            | (var17[5] & 255L) << 16
            | (var17[6] & 255L) << 8
            | var17[7] & 255L;
         byte var23 = -1;
         var13[var10001] = var10004;
      } while (var9 < var12);

      d = var13;
      e = new ConcurrentHashMap();
      Cipher var0;
      var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var5 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var2 = 3717993050778811784L;
      byte[] var4 = var0.doFinal(
         new byte[]{
            (byte)(var2 >>> 56),
            (byte)(var2 >>> 48),
            (byte)(var2 >>> 40),
            (byte)(var2 >>> 32),
            (byte)(var2 >>> 24),
            (byte)(var2 >>> 16),
            (byte)(var2 >>> 8),
            (byte)var2
         }
      );
      long var22 = (var4[0] & 255L) << 56
         | (var4[1] & 255L) << 48
         | (var4[2] & 255L) << 40
         | (var4[3] & 255L) << 32
         | (var4[4] & 255L) << 24
         | (var4[5] & 255L) << 16
         | (var4[6] & 255L) << 8
         | var4[7] & 255L;
      byte var20 = -1;
      i = var22;
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 16595;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = e.get(var14);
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
      long var5 = d[var3];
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
      Object[] var9 = (Object[])h.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            h.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/vG", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = e.putIfAbsent(var14, var17);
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

   private static int a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = a(var4, var5);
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
         throw new RuntimeException("a/vG" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (k[var4] != null) {
         return var4;
      }

      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 32;
         case 1 -> 17;
         case 2 -> 63;
         case 3 -> 34;
         case 4 -> 53;
         case 5 -> 50;
         case 6 -> 31;
         case 7 -> 2;
         case 8 -> 18;
         case 9 -> 14;
         case 10 -> 47;
         case 11 -> 26;
         case 12 -> 22;
         case 13 -> 43;
         case 14 -> 45;
         case 15 -> 29;
         case 16 -> 51;
         case 17 -> 49;
         case 18 -> 37;
         case 19 -> 0;
         case 20 -> 41;
         case 21 -> 21;
         case 22 -> 54;
         case 23 -> 33;
         case 24 -> 19;
         case 25 -> 4;
         case 26 -> 12;
         case 27 -> 16;
         case 28 -> 5;
         case 29 -> 28;
         case 30 -> 24;
         case 31 -> 52;
         case 32 -> 23;
         case 33 -> 60;
         case 34 -> 15;
         case 35 -> 44;
         case 36 -> 3;
         case 37 -> 62;
         case 38 -> 9;
         case 39 -> 27;
         case 40 -> 48;
         case 41 -> 59;
         case 42 -> 30;
         case 43 -> 39;
         case 44 -> 13;
         case 45 -> 20;
         case 46 -> 38;
         case 47 -> 55;
         case 48 -> 11;
         case 49 -> 1;
         case 50 -> 7;
         case 51 -> 10;
         case 52 -> 6;
         case 53 -> 36;
         case 54 -> 25;
         case 55 -> 57;
         case 56 -> 42;
         case 57 -> 40;
         case 58 -> 46;
         case 59 -> 8;
         case 60 -> 61;
         case 61 -> 35;
         case 62 -> 56;
         default -> 58;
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

      k[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      j[0] = "\\{\\";
      j[1] = boolean.class;
      k[1] = "java/lang/Boolean";
      j[2] = "\"glq";
      j[3] = "2mp\r";
      j[4] = "\u0014y2\u001b*\u0010\u001fv#TK\u001e\u0014}'\u000e";
      j[5] = "'?+.C\u0016ex/%\u007f\u0011\u001ex k\u0010\u0000!,7r\u001bx$.3{\u0007Gp9*p\u007f";
      j[6] = "n\u0007\u0004<\u000f<>\u001bTX.Rj\u0011\u0001$\r.hEW)h";
      j[7] = "\r\u001c\u0007w9\u001c]\u0000W\u0013!r\t\n\u0002o;\u000e\u000b^Tb^";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = j[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(k[var4], false, vG.class.getClassLoader());
            j[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field a(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field b(Class var0, String var1, Class var2) {
      Field var3 = a(var0, var1, var2);
      if (var3 != null) {
         return var3;
      }

      Class[] var4 = var0.getInterfaces();
      if (var4 != null) {
         for (int var5 = 0; var5 < var4.length; var5++) {
            var3 = b(var4[var5], var1, var2);
            if (var3 != null) {
               return var3;
            }
         }
      }

      return null;
   }

   private static Field c(long var0, long var2) {
      int var4 = a(var0, var2);
      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = k[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            j[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  j[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(305134589123374L, 0L);
         }
      }
   }

   private static Method a(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method b(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = a(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      }

      Class[] var6 = var0.getInterfaces();
      if (var6 != null) {
         for (int var7 = 0; var7 < var6.length; var7++) {
            var5 = b(var6[var7], var1, var2, var3, var4);
            if (var5 != null) {
               return var5;
            }
         }
      }

      return null;
   }

   private static Method d(long var0, long var2) {
      int var4 = a(var0, var2);
      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = k[var4];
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
            j[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(305134589123374L, 0L);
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
                  j[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(305134589123374L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'R' && var8 != 244 && var8 != 202 && var8 != 181) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)j[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 250) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 216) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)j[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'R') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 244) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 202) {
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

   private static Object a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = a(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/vG" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
