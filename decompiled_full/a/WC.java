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

public class WC {
   private final iC w = new iC();
   private boolean p;
   private float s;
   private float t;
   private float f;
   private float r;
   private boolean l;
   private float R;
   private float O;
   private float C;
   private float X;
   private float B;
   private float G;
   private float D;
   private float T;
   private int v;
   private float d;
   private float k;
   private boolean L;
   private float E;
   private float h;
   private float x;
   private float W;
   private G4 g = G4.H;
   private float U;
   private static final long a = odd.aN(MethodHandles.lookup().lookupClass());
   private static final long[] b;
   private static final ConcurrentMap c;
   private static final Map e = new HashMap(13);
   private static final Object[] i = new Object[7];
   private static final String[] j = new String[7];

   float W(Object[] var1) {
      return this.d;
   }

   float z(Object[] var1) {
      return this.k;
   }

   float w(Object[] var1) {
      return this.E;
   }

   float c(Object[] var1) {
      return this.h;
   }

   float v(Object[] var1) {
      return this.x;
   }

   float F(Object[] var1) {
      return this.W;
   }

   G4 V(Object[] var1) {
      return this.g;
   }

   float r(Object[] var1) {
      return this.U;
   }

   iC l(Object[] var1) {
      return this.w;
   }

   boolean E(Object[] var1) {
      return this.p;
   }

   float E(Object[] var1) {
      return this.s;
   }

   float Q(Object[] var1) {
      return this.t;
   }

   float B(Object[] var1) {
      return this.f;
   }

   float G(Object[] var1) {
      return this.r;
   }

   boolean v(Object[] var1) {
      return this.l;
   }

   lO n(Object[] var1) {
      return new lO(this.R, this.O, this.C, this.X, new G4(this.B, this.G, this.D, this.T));
   }

   boolean k(Object[] param1) {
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
      // 00a: lstore 2
      // 00b: dup
      // 00c: bipush 0
      // 00d: aaload
      // 00e: checkcast a/VX
      // 011: astore 4
      // 013: pop
      // 014: getstatic a/WC.a J
      // 017: lload 2
      // 018: lxor
      // 019: lstore 2
      // 01a: lload 2
      // 01b: dup2
      // 01c: ldc2_w 74408860052214
      // 01f: lxor
      // 020: lstore 5
      // 022: pop2
      // 023: ldc2_w -2261551142318450907
      // 026: lload 2
      // 027: invokedynamic I (JJ)[La/AY; bsm=a/WC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02c: astore 7
      // 02e: aload 4
      // 030: aload 7
      // 032: ifnonnull 057
      // 035: invokevirtual a/VX.Qv ()Z
      // 038: ifeq 163
      // 03b: goto 048
      // 03e: ldc2_w -2261509223075940903
      // 041: lload 2
      // 042: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/WC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 047: athrow
      // 048: aload 4
      // 04a: goto 057
      // 04d: ldc2_w -2261509223075940903
      // 050: lload 2
      // 051: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/WC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 056: athrow
      // 057: invokevirtual a/VX.rU ()F
      // 05a: aload 0
      // 05b: lload 2
      // 05c: ldc2_w 6520227841711431364
      // 05f: lcmp
      // 060: ifge 08f
      // 063: aload 7
      // 065: ifnonnull 08f
      // 068: getfield a/WC.s F
      // 06b: fcmpl
      // 06c: ifne 163
      // 06f: goto 07c
      // 072: ldc2_w -2261509223075940903
      // 075: lload 2
      // 076: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/WC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07b: athrow
      // 07c: aload 4
      // 07e: invokevirtual a/VX.rM ()F
      // 081: aload 0
      // 082: goto 08f
      // 085: ldc2_w -2261509223075940903
      // 088: lload 2
      // 089: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/WC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08e: athrow
      // 08f: getfield a/WC.t F
      // 092: ldc2_w 1573302900042084980
      // 095: lload 2
      // 096: lcmp
      // 097: ifle 0e3
      // 09a: aload 7
      // 09c: ifnonnull 0e3
      // 09f: fcmpl
      // 0a0: ifne 163
      // 0a3: goto 0b0
      // 0a6: ldc2_w -2261509223075940903
      // 0a9: lload 2
      // 0aa: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/WC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0af: athrow
      // 0b0: aload 4
      // 0b2: invokevirtual a/VX.rN ()F
      // 0b5: lconst_1
      // 0b6: lload 2
      // 0b7: lcmp
      // 0b8: ifgt 0f9
      // 0bb: aload 7
      // 0bd: ifnonnull 0f9
      // 0c0: goto 0cd
      // 0c3: ldc2_w -2261509223075940903
      // 0c6: lload 2
      // 0c7: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/WC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cc: athrow
      // 0cd: aload 0
      // 0ce: getfield a/WC.f F
      // 0d1: aload 0
      // 0d2: getfield a/WC.s F
      // 0d5: fsub
      // 0d6: goto 0e3
      // 0d9: ldc2_w -2261509223075940903
      // 0dc: lload 2
      // 0dd: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/WC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e2: athrow
      // 0e3: fcmpl
      // 0e4: ifne 163
      // 0e7: aload 4
      // 0e9: invokevirtual a/VX.rT ()F
      // 0ec: goto 0f9
      // 0ef: ldc2_w -2261509223075940903
      // 0f2: lload 2
      // 0f3: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/WC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f8: athrow
      // 0f9: aload 0
      // 0fa: getfield a/WC.r F
      // 0fd: aload 0
      // 0fe: getfield a/WC.t F
      // 101: fsub
      // 102: fcmpl
      // 103: lconst_0
      // 104: lload 2
      // 105: lcmp
      // 106: ifgt 14a
      // 109: aload 7
      // 10b: ifnonnull 14a
      // 10e: ifne 163
      // 111: goto 11e
      // 114: ldc2_w -2261509223075940903
      // 117: lload 2
      // 118: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/WC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11d: athrow
      // 11e: aload 0
      // 11f: aload 4
      // 121: invokevirtual a/VX.FZ ()La/lO;
      // 124: lload 5
      // 126: dup2_x1
      // 127: pop2
      // 128: bipush 2
      // 129: anewarray 4
      // 12c: dup_x1
      // 12d: swap
      // 12e: bipush 1
      // 12f: swap
      // 130: aastore
      // 131: dup_x2
      // 132: dup_x2
      // 133: pop
      // 134: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 137: bipush 0
      // 138: swap
      // 139: aastore
      // 13a: invokevirtual a/WC.U ([Ljava/lang/Object;)Z
      // 13d: goto 14a
      // 140: ldc2_w -2261509223075940903
      // 143: lload 2
      // 144: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/WC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 149: athrow
      // 14a: aload 7
      // 14c: ifnonnull 160
      // 14f: ifeq 163
      // 152: goto 15f
      // 155: ldc2_w -2261509223075940903
      // 158: lload 2
      // 159: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/WC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15e: athrow
      // 15f: bipush 1
      // 160: goto 164
      // 163: bipush 0
      // 164: ireturn
      // try (27 -> 32): 33 a/Pl
      // try (30 -> 38): 39 a/Pl
      // try (43 -> 54): 55 a/Pl
      // try (51 -> 62): 63 a/Pl
      // try (67 -> 76): 77 a/Pl
      // try (74 -> 89): 90 a/Pl
      // try (81 -> 99): 100 a/Pl
      // try (104 -> 108): 109 a/Pl
      // try (113 -> 126): 127 a/Pl
      // try (125 -> 152): 153 a/Pl
      // try (157 -> 160): 161 a/Pl
   }

   private boolean U(Object @Nullable [] param1) {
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
      // 004: checkcast a/lO
      // 007: astore 4
      // 009: dup
      // 00a: bipush 0
      // 00b: aaload
      // 00c: checkcast java/lang/Long
      // 00f: invokevirtual java/lang/Long.longValue ()J
      // 012: lstore 2
      // 013: pop
      // 014: getstatic a/WC.a J
      // 017: lload 2
      // 018: lxor
      // 019: lstore 2
      // 01a: ldc2_w 3992764224148799697
      // 01d: lload 2
      // 01e: invokedynamic I (JJ)[La/AY; bsm=a/WC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 023: astore 5
      // 025: aload 4
      // 027: aload 5
      // 029: ifnonnull 06a
      // 02c: ifnonnull 068
      // 02f: goto 03c
      // 032: ldc2_w 3993003505608827437
      // 035: lload 2
      // 036: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/WC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03b: athrow
      // 03c: aload 0
      // 03d: getfield a/WC.l Z
      // 040: aload 5
      // 042: ifnonnull 063
      // 045: goto 052
      // 048: ldc2_w 3993003505608827437
      // 04b: lload 2
      // 04c: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/WC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 051: athrow
      // 052: ifne 066
      // 055: goto 062
      // 058: ldc2_w 3993003505608827437
      // 05b: lload 2
      // 05c: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/WC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 061: athrow
      // 062: bipush 1
      // 063: goto 067
      // 066: bipush 0
      // 067: ireturn
      // 068: aload 4
      // 06a: invokevirtual a/lO.uI ()La/G4;
      // 06d: astore 6
      // 06f: aload 0
      // 070: getfield a/WC.l Z
      // 073: lload 2
      // 074: lconst_0
      // 075: lcmp
      // 076: iflt 0bd
      // 079: aload 5
      // 07b: ifnonnull 0bd
      // 07e: ifeq 224
      // 081: goto 08e
      // 084: ldc2_w 3993003505608827437
      // 087: lload 2
      // 088: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/WC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08d: athrow
      // 08e: aload 4
      // 090: invokevirtual a/lO.YB ()F
      // 093: lconst_1
      // 094: lload 2
      // 095: lcmp
      // 096: ifgt 0d2
      // 099: aload 5
      // 09b: ifnonnull 0d2
      // 09e: goto 0ab
      // 0a1: ldc2_w 3993003505608827437
      // 0a4: lload 2
      // 0a5: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/WC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0aa: athrow
      // 0ab: aload 0
      // 0ac: getfield a/WC.R F
      // 0af: fcmpl
      // 0b0: goto 0bd
      // 0b3: ldc2_w 3993003505608827437
      // 0b6: lload 2
      // 0b7: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/WC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bc: athrow
      // 0bd: ifne 224
      // 0c0: aload 4
      // 0c2: invokevirtual a/lO.YV ()F
      // 0c5: goto 0d2
      // 0c8: ldc2_w 3993003505608827437
      // 0cb: lload 2
      // 0cc: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/WC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d1: athrow
      // 0d2: aload 0
      // 0d3: ldc2_w -2300380451919557330
      // 0d6: lload 2
      // 0d7: lcmp
      // 0d8: ifge 11f
      // 0db: aload 5
      // 0dd: ifnonnull 11f
      // 0e0: getfield a/WC.O F
      // 0e3: fcmpl
      // 0e4: ifne 224
      // 0e7: goto 0f4
      // 0ea: ldc2_w 3993003505608827437
      // 0ed: lload 2
      // 0ee: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/WC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f3: athrow
      // 0f4: aload 4
      // 0f6: lconst_1
      // 0f7: lload 2
      // 0f8: lcmp
      // 0f9: ifgt 135
      // 0fc: aload 5
      // 0fe: ifnonnull 135
      // 101: goto 10e
      // 104: ldc2_w 3993003505608827437
      // 107: lload 2
      // 108: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/WC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10d: athrow
      // 10e: invokevirtual a/lO.Yu ()F
      // 111: aload 0
      // 112: goto 11f
      // 115: ldc2_w 3993003505608827437
      // 118: lload 2
      // 119: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/WC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11e: athrow
      // 11f: getfield a/WC.C F
      // 122: fcmpl
      // 123: ifne 224
      // 126: aload 4
      // 128: goto 135
      // 12b: ldc2_w 3993003505608827437
      // 12e: lload 2
      // 12f: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/WC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 134: athrow
      // 135: invokevirtual a/lO.Ym ()F
      // 138: aload 0
      // 139: getfield a/WC.X F
      // 13c: fcmpl
      // 13d: lload 2
      // 13e: lconst_1
      // 13f: lcmp
      // 140: ifle 18a
      // 143: aload 5
      // 145: ifnonnull 18a
      // 148: ifne 224
      // 14b: goto 158
      // 14e: ldc2_w 3993003505608827437
      // 151: lload 2
      // 152: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/WC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 157: athrow
      // 158: aload 6
      // 15a: invokevirtual a/G4.ga ()D
      // 15d: aload 0
      // 15e: getfield a/WC.B F
      // 161: f2d
      // 162: ldc2_w 3128687336373169578
      // 165: lload 2
      // 166: lcmp
      // 167: iflt 1bc
      // 16a: aload 5
      // 16c: ifnonnull 1bc
      // 16f: goto 17c
      // 172: ldc2_w 3993003505608827437
      // 175: lload 2
      // 176: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/WC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17b: athrow
      // 17c: dcmpl
      // 17d: goto 18a
      // 180: ldc2_w 3993003505608827437
      // 183: lload 2
      // 184: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/WC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 189: athrow
      // 18a: ifne 224
      // 18d: aload 6
      // 18f: invokevirtual a/G4.gJ ()D
      // 192: lload 2
      // 193: lconst_1
      // 194: lcmp
      // 195: iflt 1d2
      // 198: aload 5
      // 19a: ifnonnull 1d2
      // 19d: goto 1aa
      // 1a0: ldc2_w 3993003505608827437
      // 1a3: lload 2
      // 1a4: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/WC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a9: athrow
      // 1aa: aload 0
      // 1ab: getfield a/WC.G F
      // 1ae: f2d
      // 1af: goto 1bc
      // 1b2: ldc2_w 3993003505608827437
      // 1b5: lload 2
      // 1b6: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/WC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bb: athrow
      // 1bc: dcmpl
      // 1bd: ifne 224
      // 1c0: aload 6
      // 1c2: invokevirtual a/G4.gC ()D
      // 1c5: goto 1d2
      // 1c8: ldc2_w 3993003505608827437
      // 1cb: lload 2
      // 1cc: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/WC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d1: athrow
      // 1d2: aload 0
      // 1d3: getfield a/WC.D F
      // 1d6: f2d
      // 1d7: lconst_0
      // 1d8: lload 2
      // 1d9: lcmp
      // 1da: ifge 20a
      // 1dd: aload 5
      // 1df: ifnonnull 20a
      // 1e2: dcmpl
      // 1e3: ifne 224
      // 1e6: goto 1f3
      // 1e9: ldc2_w 3993003505608827437
      // 1ec: lload 2
      // 1ed: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/WC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f2: athrow
      // 1f3: aload 6
      // 1f5: invokevirtual a/G4.gl ()D
      // 1f8: aload 0
      // 1f9: getfield a/WC.T F
      // 1fc: f2d
      // 1fd: goto 20a
      // 200: ldc2_w 3993003505608827437
      // 203: lload 2
      // 204: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/WC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 209: athrow
      // 20a: dcmpl
      // 20b: aload 5
      // 20d: ifnonnull 221
      // 210: ifne 224
      // 213: goto 220
      // 216: ldc2_w 3993003505608827437
      // 219: lload 2
      // 21a: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/WC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21f: athrow
      // 220: bipush 1
      // 221: goto 225
      // 224: bipush 0
      // 225: ireturn
      // try (21 -> 25): 26 a/Pl
      // try (24 -> 34): 35 a/Pl
      // try (30 -> 40): 41 a/Pl
      // try (52 -> 61): 62 a/Pl
      // try (60 -> 74): 75 a/Pl
      // try (66 -> 82): 83 a/Pl
      // try (87 -> 90): 91 a/Pl
      // try (95 -> 105): 106 a/Pl
      // try (102 -> 117): 118 a/Pl
      // try (110 -> 124): 125 a/Pl
      // try (129 -> 133): 134 a/Pl
      // try (138 -> 149): 150 a/Pl
      // try (148 -> 165): 166 a/Pl
      // try (154 -> 171): 172 a/Pl
      // try (176 -> 185): 186 a/Pl
      // try (177 -> 193): 194 a/Pl
      // try (198 -> 202): 203 a/Pl
      // try (207 -> 218): 219 a/Pl
      // try (216 -> 228): 229 a/Pl
      // try (233 -> 237): 238 a/Pl
   }

   private boolean j(Object[] param1) {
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
      // 004: checkcast a/G4
      // 007: astore 2
      // 008: dup
      // 009: bipush 1
      // 00a: aaload
      // 00b: checkcast java/lang/Long
      // 00e: invokevirtual java/lang/Long.longValue ()J
      // 011: lstore 4
      // 013: dup
      // 014: bipush 0
      // 015: aaload
      // 016: checkcast a/Ra
      // 019: astore 3
      // 01a: pop
      // 01b: getstatic a/WC.a J
      // 01e: lload 4
      // 020: lxor
      // 021: lstore 4
      // 023: ldc2_w -1558692506352886298
      // 026: lload 4
      // 028: invokedynamic I (JJ)[La/AY; bsm=a/WC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02d: astore 6
      // 02f: aload 0
      // 030: getfield a/WC.w La/iC;
      // 033: invokevirtual a/iC.O ()F
      // 036: fconst_0
      // 037: fcmpl
      // 038: aload 6
      // 03a: ifnonnull 083
      // 03d: ifne 082
      // 040: goto 04e
      // 043: ldc2_w -1558611555120644326
      // 046: lload 4
      // 048: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/WC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04d: athrow
      // 04e: aload 0
      // 04f: getfield a/WC.w La/iC;
      // 052: invokevirtual a/iC.o ()F
      // 055: fconst_0
      // 056: fcmpl
      // 057: lload 4
      // 059: lconst_1
      // 05a: lcmp
      // 05b: ifle 09d
      // 05e: aload 6
      // 060: ifnonnull 09d
      // 063: goto 071
      // 066: ldc2_w -1558611555120644326
      // 069: lload 4
      // 06b: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/WC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 070: athrow
      // 071: ifeq 084
      // 074: goto 082
      // 077: ldc2_w -1558611555120644326
      // 07a: lload 4
      // 07c: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/WC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 081: athrow
      // 082: bipush 0
      // 083: ireturn
      // 084: aload 2
      // 085: invokevirtual a/G4.gf ()D
      // 088: aload 6
      // 08a: ifnonnull 0b8
      // 08d: dconst_0
      // 08e: dcmpg
      // 08f: goto 09d
      // 092: ldc2_w -1558611555120644326
      // 095: lload 4
      // 097: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/WC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09c: athrow
      // 09d: ifgt 0ad
      // 0a0: bipush 1
      // 0a1: ireturn
      // 0a2: ldc2_w -1558611555120644326
      // 0a5: lload 4
      // 0a7: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/WC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ac: athrow
      // 0ad: aload 0
      // 0ae: getfield a/WC.w La/iC;
      // 0b1: invokevirtual a/iC.S ()F
      // 0b4: invokestatic java/lang/Math.abs (F)F
      // 0b7: f2d
      // 0b8: dstore 7
      // 0ba: aload 0
      // 0bb: getfield a/WC.l Z
      // 0be: aload 6
      // 0c0: ifnonnull 115
      // 0c3: ifne 106
      // 0c6: goto 0d4
      // 0c9: ldc2_w -1558611555120644326
      // 0cc: lload 4
      // 0ce: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/WC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d3: athrow
      // 0d4: aload 0
      // 0d5: getfield a/WC.w La/iC;
      // 0d8: invokevirtual a/iC.J ()F
      // 0db: aload 6
      // 0dd: ifnonnull 11a
      // 0e0: goto 0ee
      // 0e3: ldc2_w -1558611555120644326
      // 0e6: lload 4
      // 0e8: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/WC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ed: athrow
      // 0ee: invokestatic java/lang/Math.abs (F)F
      // 0f1: f2d
      // 0f2: dload 7
      // 0f4: dcmpl
      // 0f5: ifeq 116
      // 0f8: goto 106
      // 0fb: ldc2_w -1558611555120644326
      // 0fe: lload 4
      // 100: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/WC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 105: athrow
      // 106: bipush 0
      // 107: goto 115
      // 10a: ldc2_w -1558611555120644326
      // 10d: lload 4
      // 10f: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/WC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 114: athrow
      // 115: ireturn
      // 116: aload 3
      // 117: invokevirtual a/Ra.c ()F
      // 11a: fstore 9
      // 11c: aload 3
      // 11d: invokevirtual a/Ra.n ()F
      // 120: fstore 10
      // 122: dload 7
      // 124: dload 7
      // 126: aload 2
      // 127: invokevirtual a/G4.ga ()D
      // 12a: dmul
      // 12b: dload 7
      // 12d: aload 2
      // 12e: invokevirtual a/G4.gJ ()D
      // 131: dmul
      // 132: dload 7
      // 134: aload 2
      // 135: invokevirtual a/G4.gC ()D
      // 138: dmul
      // 139: dload 7
      // 13b: aload 2
      // 13c: invokevirtual a/G4.gl ()D
      // 13f: dmul
      // 140: fload 9
      // 142: f2d
      // 143: fload 10
      // 145: f2d
      // 146: invokestatic a/G4.V (DDDDDD)D
      // 149: dmul
      // 14a: dstore 11
      // 14c: ldc_w 0.5
      // 14f: fload 9
      // 151: fload 10
      // 153: invokestatic java/lang/Math.min (FF)F
      // 156: fmul
      // 157: fstore 13
      // 159: aload 0
      // 15a: sipush 22676
      // 15d: ldc2_w 2220017861551334257
      // 160: lload 4
      // 162: lxor
      // 163: invokedynamic e (IJ)I bsm=a/WC.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 168: putfield a/WC.l Z
      // 16b: aload 0
      // 16c: aload 3
      // 16d: invokevirtual a/Ra.v ()F
      // 170: putfield a/WC.R F
      // 173: aload 0
      // 174: aload 3
      // 175: invokevirtual a/Ra.l ()F
      // 178: putfield a/WC.O F
      // 17b: aload 0
      // 17c: fload 9
      // 17e: putfield a/WC.C F
      // 181: aload 0
      // 182: fload 10
      // 184: putfield a/WC.X F
      // 187: aload 0
      // 188: aload 2
      // 189: invokevirtual a/G4.ga ()D
      // 18c: dload 11
      // 18e: dmul
      // 18f: d2f
      // 190: fload 13
      // 192: invokestatic java/lang/Math.min (FF)F
      // 195: putfield a/WC.B F
      // 198: aload 0
      // 199: aload 2
      // 19a: invokevirtual a/G4.gJ ()D
      // 19d: dload 11
      // 19f: dmul
      // 1a0: d2f
      // 1a1: fload 13
      // 1a3: invokestatic java/lang/Math.min (FF)F
      // 1a6: putfield a/WC.G F
      // 1a9: aload 0
      // 1aa: aload 2
      // 1ab: invokevirtual a/G4.gC ()D
      // 1ae: dload 11
      // 1b0: dmul
      // 1b1: d2f
      // 1b2: fload 13
      // 1b4: invokestatic java/lang/Math.min (FF)F
      // 1b7: putfield a/WC.D F
      // 1ba: aload 0
      // 1bb: aload 2
      // 1bc: invokevirtual a/G4.gl ()D
      // 1bf: dload 11
      // 1c1: dmul
      // 1c2: d2f
      // 1c3: fload 13
      // 1c5: invokestatic java/lang/Math.min (FF)F
      // 1c8: putfield a/WC.T F
      // 1cb: bipush 1
      // 1cc: ireturn
      // try (26 -> 34): 35 a/Pl
      // try (33 -> 50): 51 a/Pl
      // try (39 -> 56): 57 a/Pl
      // try (63 -> 69): 70 a/Pl
      // try (74 -> 77): 77 a/Pl
      // try (87 -> 92): 93 a/Pl
      // try (91 -> 102): 103 a/Pl
      // try (97 -> 112): 113 a/Pl
      // try (107 -> 118): 119 a/Pl
   }

   private void M(Object[] param1) {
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
      // 004: checkcast a/Gz
      // 007: astore 2
      // 008: dup
      // 009: bipush 0
      // 00a: aaload
      // 00b: checkcast java/lang/Long
      // 00e: invokevirtual java/lang/Long.longValue ()J
      // 011: lstore 4
      // 013: dup
      // 014: bipush 2
      // 015: aaload
      // 016: checkcast a/VX
      // 019: astore 3
      // 01a: pop
      // 01b: getstatic a/WC.a J
      // 01e: lload 4
      // 020: lxor
      // 021: lstore 4
      // 023: ldc2_w -6296841857484546267
      // 026: lload 4
      // 028: invokedynamic I (JJ)[La/AY; bsm=a/WC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02d: aload 0
      // 02e: getfield a/WC.w La/iC;
      // 031: aload 2
      // 032: invokevirtual a/Gz.p ()D
      // 035: d2f
      // 036: aload 2
      // 037: invokevirtual a/Gz.q ()D
      // 03a: d2f
      // 03b: aload 2
      // 03c: invokevirtual a/Gz.P ()D
      // 03f: d2f
      // 040: aload 2
      // 041: invokevirtual a/Gz.D ()D
      // 044: d2f
      // 045: aload 2
      // 046: invokevirtual a/Gz.A ()D
      // 049: d2f
      // 04a: aload 2
      // 04b: invokevirtual a/Gz.L ()D
      // 04e: d2f
      // 04f: invokevirtual a/iC.t (FFFFFF)La/iC;
      // 052: pop
      // 053: aload 0
      // 054: sipush 6564
      // 057: ldc2_w 1543564520533794947
      // 05a: lload 4
      // 05c: lxor
      // 05d: invokedynamic e (IJ)I bsm=a/WC.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 062: putfield a/WC.p Z
      // 065: astore 6
      // 067: aload 0
      // 068: aload 3
      // 069: aload 6
      // 06b: ifnonnull 091
      // 06e: invokevirtual a/VX.Qv ()Z
      // 071: ifeq 097
      // 074: goto 082
      // 077: ldc2_w -6296659201428963879
      // 07a: lload 4
      // 07c: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/WC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 081: athrow
      // 082: aload 3
      // 083: goto 091
      // 086: ldc2_w -6296659201428963879
      // 089: lload 4
      // 08b: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/WC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 090: athrow
      // 091: invokevirtual a/VX.rU ()F
      // 094: goto 09a
      // 097: ldc_w -Infinity
      // 09a: putfield a/WC.s F
      // 09d: aload 0
      // 09e: aload 3
      // 09f: aload 6
      // 0a1: ifnonnull 0c7
      // 0a4: invokevirtual a/VX.Qv ()Z
      // 0a7: ifeq 0cd
      // 0aa: goto 0b8
      // 0ad: ldc2_w -6296659201428963879
      // 0b0: lload 4
      // 0b2: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/WC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b7: athrow
      // 0b8: aload 3
      // 0b9: goto 0c7
      // 0bc: ldc2_w -6296659201428963879
      // 0bf: lload 4
      // 0c1: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/WC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c6: athrow
      // 0c7: invokevirtual a/VX.rM ()F
      // 0ca: goto 0d0
      // 0cd: ldc_w -Infinity
      // 0d0: putfield a/WC.t F
      // 0d3: aload 0
      // 0d4: aload 3
      // 0d5: aload 6
      // 0d7: ifnonnull 0fd
      // 0da: invokevirtual a/VX.Qv ()Z
      // 0dd: ifeq 108
      // 0e0: goto 0ee
      // 0e3: ldc2_w -6296659201428963879
      // 0e6: lload 4
      // 0e8: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/WC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ed: athrow
      // 0ee: aload 3
      // 0ef: goto 0fd
      // 0f2: ldc2_w -6296659201428963879
      // 0f5: lload 4
      // 0f7: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/WC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fc: athrow
      // 0fd: invokevirtual a/VX.rU ()F
      // 100: aload 3
      // 101: invokevirtual a/VX.rN ()F
      // 104: fadd
      // 105: goto 10b
      // 108: ldc_w Infinity
      // 10b: putfield a/WC.f F
      // 10e: aload 0
      // 10f: aload 3
      // 110: aload 6
      // 112: ifnonnull 138
      // 115: invokevirtual a/VX.Qv ()Z
      // 118: ifeq 143
      // 11b: goto 129
      // 11e: ldc2_w -6296659201428963879
      // 121: lload 4
      // 123: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/WC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 128: athrow
      // 129: aload 3
      // 12a: goto 138
      // 12d: ldc2_w -6296659201428963879
      // 130: lload 4
      // 132: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/WC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 137: athrow
      // 138: invokevirtual a/VX.rM ()F
      // 13b: aload 3
      // 13c: invokevirtual a/VX.rT ()F
      // 13f: fadd
      // 140: goto 146
      // 143: ldc_w Infinity
      // 146: putfield a/WC.r F
      // 149: aload 0
      // 14a: sipush 6564
      // 14d: ldc2_w 1543564520533794947
      // 150: lload 4
      // 152: lxor
      // 153: invokedynamic e (IJ)I bsm=a/WC.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 158: putfield a/WC.l Z
      // 15b: aload 0
      // 15c: sipush 6564
      // 15f: ldc2_w 1543564520533794947
      // 162: lload 4
      // 164: lxor
      // 165: invokedynamic e (IJ)I bsm=a/WC.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16a: putfield a/WC.v I
      // 16d: aload 0
      // 16e: fconst_0
      // 16f: putfield a/WC.d F
      // 172: aload 0
      // 173: ldc_w 1.5
      // 176: putfield a/WC.k F
      // 179: aload 0
      // 17a: sipush 6564
      // 17d: ldc2_w 1543564520533794947
      // 180: lload 4
      // 182: lxor
      // 183: invokedynamic e (IJ)I bsm=a/WC.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 188: putfield a/WC.L Z
      // 18b: return
      // try (55 -> 61): 62 a/Pl
      // try (59 -> 67): 68 a/Pl
      // try (75 -> 82): 83 a/Pl
      // try (80 -> 88): 89 a/Pl
      // try (96 -> 103): 104 a/Pl
      // try (101 -> 109): 110 a/Pl
      // try (120 -> 127): 128 a/Pl
      // try (125 -> 133): 134 a/Pl
   }

   private void G(Object[] var1) {
      long var2 = (Long)var1[1];
      WC var4 = (WC)var1[0];
      var2 = a ^ var2;
      this.w.U(var4.w);
      this.p = var4.p;
      this.s = var4.s;
      this.t = var4.t;
      this.f = var4.f;
      this.r = var4.r;
      this.l = var4.l;
      this.R = var4.R;
      this.O = var4.O;
      this.C = var4.C;
      this.X = var4.X;
      this.B = var4.B;
      this.G = var4.G;
      this.D = var4.D;
      this.T = var4.T;
      this.v = a<"e">(6564, 1543598076999984160L ^ var2);
      this.d = var4.d;
      this.k = var4.k;
      this.L = var4.L;
      this.E = var4.E;
      this.h = var4.h;
      this.x = var4.x;
      this.W = var4.W;
      this.g = var4.g;
      this.U = var4.U;
   }

   private void a(Object[] var1) {
      long var3 = (Long)var1[0];
      Ra var2 = (Ra)var1[1];
      var3 = a ^ var3;
      this.p = (boolean)a<"e">(22676, 2220044126352449706L ^ var3);
      this.s = Math.max(this.s, var2.v());
      this.t = Math.max(this.t, var2.l());
      this.f = Math.max(Math.min(this.f, var2.x()), this.s);
      this.r = Math.max(Math.min(this.r, var2.t()), this.t);
   }

   static {
      a();
      long var0 = a ^ 20786059957109L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[2];
      int var5 = 0;
      String var6 = "´ûX×Má¥(#\u009dAY7æ.ã";
      int var7 = "´ûX×Má¥(#\u009dAY7æ.ã".length();
      byte var4 = 0;

      do {
         int var10001 = var4;
         var4 += 8;
         byte[] var9 = var6.substring(var10001, var4).getBytes("ISO-8859-1");
         var10001 = var5++;
         long var10 = (var9[0] & 255L) << 56
            | (var9[1] & 255L) << 48
            | (var9[2] & 255L) << 40
            | (var9[3] & 255L) << 32
            | (var9[4] & 255L) << 24
            | (var9[5] & 255L) << 16
            | (var9[6] & 255L) << 8
            | var9[7] & 255L;
         byte[] var12 = var2.doFinal(
            new byte[]{
               (byte)(var10 >>> 56),
               (byte)(var10 >>> 48),
               (byte)(var10 >>> 40),
               (byte)(var10 >>> 32),
               (byte)(var10 >>> 24),
               (byte)(var10 >>> 16),
               (byte)(var10 >>> 8),
               (byte)var10
            }
         );
         long var10004 = (var12[0] & 255L) << 56
            | (var12[1] & 255L) << 48
            | (var12[2] & 255L) << 40
            | (var12[3] & 255L) << 32
            | (var12[4] & 255L) << 24
            | (var12[5] & 255L) << 16
            | (var12[6] & 255L) << 8
            | var12[7] & 255L;
         byte var14 = -1;
         var8[var10001] = var10004;
      } while (var4 < var7);

      b = var8;
      c = new ConcurrentHashMap();
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 4539;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = c.get(var14);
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
      long var5 = b[var3];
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
      Object[] var9 = (Object[])e.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            e.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/WC", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = c.putIfAbsent(var14, var17);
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
         throw new RuntimeException("a/WC" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (j[var4] != null) {
         return var4;
      }

      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 45;
         case 1 -> 9;
         case 2 -> 25;
         case 3 -> 7;
         case 4 -> 11;
         case 5 -> 34;
         case 6 -> 4;
         case 7 -> 26;
         case 8 -> 50;
         case 9 -> 46;
         case 10 -> 36;
         case 11 -> 29;
         case 12 -> 49;
         case 13 -> 40;
         case 14 -> 24;
         case 15 -> 16;
         case 16 -> 42;
         case 17 -> 15;
         case 18 -> 3;
         case 19 -> 31;
         case 20 -> 58;
         case 21 -> 27;
         case 22 -> 12;
         case 23 -> 18;
         case 24 -> 28;
         case 25 -> 20;
         case 26 -> 23;
         case 27 -> 56;
         case 28 -> 14;
         case 29 -> 1;
         case 30 -> 61;
         case 31 -> 62;
         case 32 -> 59;
         case 33 -> 41;
         case 34 -> 39;
         case 35 -> 38;
         case 36 -> 47;
         case 37 -> 53;
         case 38 -> 48;
         case 39 -> 35;
         case 40 -> 37;
         case 41 -> 55;
         case 42 -> 21;
         case 43 -> 2;
         case 44 -> 30;
         case 45 -> 54;
         case 46 -> 52;
         case 47 -> 43;
         case 48 -> 33;
         case 49 -> 22;
         case 50 -> 57;
         case 51 -> 8;
         case 52 -> 17;
         case 53 -> 63;
         case 54 -> 6;
         case 55 -> 13;
         case 56 -> 32;
         case 57 -> 19;
         case 58 -> 10;
         case 59 -> 44;
         case 60 -> 51;
         case 61 -> 60;
         case 62 -> 5;
         default -> 0;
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

      j[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      i[0] = "\u001dRK\u0002";
      i[1] = "J\u0016sZ'\u0010*";
      i[2] = "<\u000bdV";
      i[3] = "whQA";
      i[4] = "(%'@W:#*6\u000f64(!2U";
      i[5] = "p]vw\u0002\u0005+Q~J`w+Rh'WNr\u001c&:=";
      i[6] = "@\u00161fbp\u001bJ'`\u000b\u007fyJc\u007fs}C\u0002bbr\u0016CO\"y`,\u000bN?x\u000b";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = i[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(j[var4], false, WC.class.getClassLoader());
            i[var4] = var5;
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
      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = j[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            i[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  i[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(342320959607038L, 0L);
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
      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = j[var4];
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
            i[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(342320959607038L, 0L);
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
                  i[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(342320959607038L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'D' && var8 != 'j' && var8 != 195 && var8 != 'r') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)i[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 208) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'I') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)i[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'D') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'j') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 195) {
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
         throw new RuntimeException("a/WC" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
