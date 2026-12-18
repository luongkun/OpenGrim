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
import java.util.List;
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

public class nm implements TO {
   private static final int W;
   private static final int k;
   private static final od v;
   private static final od O;
   private static final od z;
   private final Wf y;
   private final wA A;
   private final t_[] J;
   private pD T;
   private pD q;
   private pD e;
   private pD V;
   private pD F;
   private iZ m;
   private long B;
   private static final long a = odd.GM(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final long[] f;
   private static final ConcurrentMap g;
   private static final Map h;
   private static final Object[] i = new Object[7];
   private static final String[] j = new String[7];

   public nm(Wf var1) {
      long var2 = a ^ 139898525965845L;
      long var4 = var2 ^ 2497237467014L;
      super();
      this.J = new t_[tG.values().length];
      this.y = Objects.requireNonNull(var1, null);
      this.A = new wA(var1);
      tG var10001 = tG.G;
      int var10002 = b<"k">(13098, 2969544999608638832L ^ var2);
      Object[] var10006 = new Object[]{null, null, null, 11.0F};
      var10006[2] = var4;
      var10006[1] = var10002;
      var10006[0] = var10001;
      this.e(var10006);
      var10001 = tG.i;
      var10002 = b<"k">(13098, 2969544999608638832L ^ var2);
      var10006 = new Object[]{null, null, null, 12.0F};
      var10006[2] = var4;
      var10006[1] = var10002;
      var10006[0] = var10001;
      this.e(var10006);
      var10001 = tG.Z;
      var10002 = b<"k">(23008, 6436585981332731839L ^ var2);
      var10006 = new Object[]{null, null, null, 14.0F};
      var10006[2] = var4;
      var10006[1] = var10002;
      var10006[0] = var10001;
      this.e(var10006);
      var10001 = tG.A;
      var10002 = b<"k">(13098, 2969544999608638832L ^ var2);
      var10006 = new Object[]{null, null, null, 14.0F};
      var10006[2] = var4;
      var10006[1] = var10002;
      var10006[0] = var10001;
      this.e(var10006);
      var10001 = tG.N;
      var10002 = b<"k">(13098, 2969544999608638832L ^ var2);
      var10006 = new Object[]{null, null, null, 16.0F};
      var10006[2] = var4;
      var10006[1] = var10002;
      var10006[0] = var10001;
      this.e(var10006);
      var10001 = tG.k;
      var10002 = b<"k">(13098, 2969544999608638832L ^ var2);
      var10006 = new Object[]{null, null, null, 18.0F};
      var10006[2] = var4;
      var10006[1] = var10002;
      var10006[0] = var10001;
      this.e(var10006);
      var10001 = tG.v;
      var10002 = b<"k">(13098, 2969544999608638832L ^ var2);
      var10006 = new Object[]{null, null, null, 22.0F};
      var10006[2] = var4;
      var10006[1] = var10002;
      var10006[0] = var10001;
      this.e(var10006);
      this.J[tG.R.ordinal()] = new t_(List.of(new CFp(a<"c">(17584, 8478935573539120198L ^ var2), b<"k">(8248, 8879190077858270816L ^ var2))), 18.0F);
      this.J[tG.h.ordinal()] = new t_(List.of(new CFp(a<"c">(9661, 4088289857941210441L ^ var2), b<"k">(23008, 6436585981332731839L ^ var2))), 16.0F);
      this.Q(new Object[0]);
   }

   public Wf o() {
      return this.y;
   }

   @Override
   public pD f(c1 var1) {
      try {
         switch (wG.i[var1.ordinal()]) {
            case 1:
               return this.A.S();
            case 2:
               return this.A.i();
            case 3:
               return this.A.t();
            case 4:
               return this.A.U();
            case 5:
               return this.A.q();
            case 6:
               return this.A.h();
            case 7:
               return this.A.C();
            case 8:
               return this.A.T();
            case 9:
               return this.A.V();
            case 10:
               return this.A.Z();
            case 11:
               return this.A.K();
            case 12:
               return this.A.P();
            case 13:
               return this.A.z();
            case 14:
               return this.A.L();
            case 15:
               return this.A.F();
            case 16:
               return this.A.v();
            case 17:
               return this.A.H();
            case 18:
               return this.A.N();
            case 19:
               return od.Y;
            case 20:
               return od.B;
            case 21:
               return Kf.G;
            case 22:
               return Kf.I;
            case 23:
               return od.T;
            case 24:
               return v;
            case 25:
               return O;
            case 26:
               return Kf.H;
            case 27:
               return z;
            default:
               throw new MatchException(null, null);
         }
      } catch (MatchException var2) {
         throw a(var2);
      }
   }

   @Override
   public t_ t(tG var1) {
      return this.J[var1.ordinal()];
   }

   @Override
   public int k(CharSequence param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/nm.a J
      // 03: ldc2_w 23109074600336
      // 06: lxor
      // 07: lstore 2
      // 08: lload 2
      // 09: dup2
      // 0a: ldc2_w 14974995207168
      // 0d: lxor
      // 0e: lstore 4
      // 10: pop2
      // 11: ldc2_w -7123063057533186552
      // 14: lload 2
      // 15: invokedynamic ¥ (JJ)[Ljava/lang/String; bsm=a/nm.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a: invokestatic a/De.values ()[La/De;
      // 1d: astore 7
      // 1f: astore 6
      // 21: aload 7
      // 23: arraylength
      // 24: istore 8
      // 26: bipush 0
      // 27: istore 9
      // 29: iload 9
      // 2b: iload 8
      // 2d: if_icmpge 9a
      // 30: aload 7
      // 32: iload 9
      // 34: aaload
      // 35: astore 10
      // 37: aload 6
      // 39: ifnull 95
      // 3c: aload 10
      // 3e: invokevirtual a/De.name ()Ljava/lang/String;
      // 41: lload 4
      // 43: dup2_x1
      // 44: pop2
      // 45: aload 1
      // 46: bipush 3
      // 47: anewarray 4
      // 4a: dup_x1
      // 4b: swap
      // 4c: bipush 2
      // 4d: swap
      // 4e: aastore
      // 4f: dup_x1
      // 50: swap
      // 51: bipush 1
      // 52: swap
      // 53: aastore
      // 54: dup_x2
      // 55: dup_x2
      // 56: pop
      // 57: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 5a: bipush 0
      // 5b: swap
      // 5c: aastore
      // 5d: invokestatic a/nm.E ([Ljava/lang/Object;)Z
      // 60: aload 6
      // 62: ifnull 9b
      // 65: goto 72
      // 68: ldc2_w -7123240496076913760
      // 6b: lload 2
      // 6c: invokedynamic ¥ (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/nm.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 71: athrow
      // 72: ifeq 92
      // 75: goto 82
      // 78: ldc2_w -7123240496076913760
      // 7b: lload 2
      // 7c: invokedynamic ¥ (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/nm.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 81: athrow
      // 82: aload 10
      // 84: invokevirtual a/De.G ()I
      // 87: ireturn
      // 88: ldc2_w -7123240496076913760
      // 8b: lload 2
      // 8c: invokedynamic ¥ (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/nm.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 91: athrow
      // 92: iinc 9 1
      // 95: aload 6
      // 97: ifnonnull 29
      // 9a: bipush -1
      // 9b: ireturn
      // try (28 -> 58): 59 java/lang/MatchException
      // try (30 -> 64): 65 java/lang/MatchException
      // try (63 -> 72): 72 java/lang/MatchException
   }

   @Override
   public long S() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/nm.a J
      // 003: ldc2_w 29315213818762
      // 006: lxor
      // 007: lstore 1
      // 008: ldc2_w -6395177104445541358
      // 00b: lload 1
      // 00c: invokedynamic ¥ (JJ)[Ljava/lang/String; bsm=a/nm.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: astore 3
      // 012: aload 0
      // 013: aload 3
      // 014: ifnull 123
      // 017: getfield a/nm.y La/Wf;
      // 01a: invokevirtual a/Wf.P ()La/pD;
      // 01d: aload 0
      // 01e: getfield a/nm.T La/pD;
      // 021: if_acmpne 10d
      // 024: goto 031
      // 027: ldc2_w -6395352059375142470
      // 02a: lload 1
      // 02b: invokedynamic ¥ (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/nm.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 030: athrow
      // 031: aload 0
      // 032: aload 3
      // 033: ifnull 123
      // 036: goto 043
      // 039: ldc2_w -6395352059375142470
      // 03c: lload 1
      // 03d: invokedynamic ¥ (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/nm.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 042: athrow
      // 043: getfield a/nm.y La/Wf;
      // 046: invokevirtual a/Wf.c ()La/pD;
      // 049: aload 0
      // 04a: getfield a/nm.q La/pD;
      // 04d: if_acmpne 10d
      // 050: goto 05d
      // 053: ldc2_w -6395352059375142470
      // 056: lload 1
      // 057: invokedynamic ¥ (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/nm.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05c: athrow
      // 05d: aload 0
      // 05e: aload 3
      // 05f: ifnull 123
      // 062: goto 06f
      // 065: ldc2_w -6395352059375142470
      // 068: lload 1
      // 069: invokedynamic ¥ (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/nm.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06e: athrow
      // 06f: getfield a/nm.y La/Wf;
      // 072: invokevirtual a/Wf.u ()La/pD;
      // 075: aload 0
      // 076: getfield a/nm.e La/pD;
      // 079: if_acmpne 10d
      // 07c: goto 089
      // 07f: ldc2_w -6395352059375142470
      // 082: lload 1
      // 083: invokedynamic ¥ (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/nm.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 088: athrow
      // 089: aload 0
      // 08a: aload 3
      // 08b: ifnull 123
      // 08e: goto 09b
      // 091: ldc2_w -6395352059375142470
      // 094: lload 1
      // 095: invokedynamic ¥ (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/nm.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09a: athrow
      // 09b: getfield a/nm.y La/Wf;
      // 09e: invokevirtual a/Wf.n ()La/pD;
      // 0a1: aload 0
      // 0a2: getfield a/nm.V La/pD;
      // 0a5: if_acmpne 10d
      // 0a8: goto 0b5
      // 0ab: ldc2_w -6395352059375142470
      // 0ae: lload 1
      // 0af: invokedynamic ¥ (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/nm.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b4: athrow
      // 0b5: aload 0
      // 0b6: aload 3
      // 0b7: ifnull 123
      // 0ba: goto 0c7
      // 0bd: ldc2_w -6395352059375142470
      // 0c0: lload 1
      // 0c1: invokedynamic ¥ (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/nm.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c6: athrow
      // 0c7: getfield a/nm.y La/Wf;
      // 0ca: invokevirtual a/Wf.e ()La/pD;
      // 0cd: aload 0
      // 0ce: getfield a/nm.F La/pD;
      // 0d1: if_acmpne 10d
      // 0d4: goto 0e1
      // 0d7: ldc2_w -6395352059375142470
      // 0da: lload 1
      // 0db: invokedynamic ¥ (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/nm.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e0: athrow
      // 0e1: aload 0
      // 0e2: aload 3
      // 0e3: ifnull 12d
      // 0e6: goto 0f3
      // 0e9: ldc2_w -6395352059375142470
      // 0ec: lload 1
      // 0ed: invokedynamic ¥ (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/nm.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f2: athrow
      // 0f3: getfield a/nm.y La/Wf;
      // 0f6: invokevirtual a/Wf.G ()La/iZ;
      // 0f9: aload 0
      // 0fa: getfield a/nm.m La/iZ;
      // 0fd: if_acmpeq 12c
      // 100: goto 10d
      // 103: ldc2_w -6395352059375142470
      // 106: lload 1
      // 107: invokedynamic ¥ (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/nm.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10c: athrow
      // 10d: aload 0
      // 10e: bipush 0
      // 10f: anewarray 4
      // 112: invokevirtual a/nm.Q ([Ljava/lang/Object;)V
      // 115: aload 0
      // 116: goto 123
      // 119: ldc2_w -6395352059375142470
      // 11c: lload 1
      // 11d: invokedynamic ¥ (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/nm.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 122: athrow
      // 123: dup
      // 124: getfield a/nm.B J
      // 127: lconst_1
      // 128: ladd
      // 129: putfield a/nm.B J
      // 12c: aload 0
      // 12d: getfield a/nm.B J
      // 130: lreturn
      // try (8 -> 16): 17 java/lang/MatchException
      // try (11 -> 24): 25 java/lang/MatchException
      // try (21 -> 34): 35 java/lang/MatchException
      // try (29 -> 42): 43 java/lang/MatchException
      // try (39 -> 52): 53 java/lang/MatchException
      // try (47 -> 60): 61 java/lang/MatchException
      // try (57 -> 70): 71 java/lang/MatchException
      // try (65 -> 78): 79 java/lang/MatchException
      // try (75 -> 88): 89 java/lang/MatchException
      // try (83 -> 96): 97 java/lang/MatchException
      // try (93 -> 106): 107 java/lang/MatchException
      // try (101 -> 116): 117 java/lang/MatchException
   }

   private void e(Object[] var1) {
      long var5 = (Long)var1[2];
      var5 = a ^ var5;
      this.J[((tG)var1[0]).ordinal()] = new t_(List.of(new CFp(a<"c">(14696, 3409741459070679725L ^ var5), (Integer)var1[1])), (Float)var1[3]);
   }

   private void Q(Object[] var1) {
      this.T = this.y.P();
      this.q = this.y.c();
      this.e = this.y.u();
      this.V = this.y.n();
      this.F = this.y.e();
      this.m = this.y.G();
   }

   @Override
   public CD e() {
      try {
         switch (wG.E[this.y.G().ordinal()]) {
            case 1:
               return CD.k;
            case 2:
               return CD.q;
            case 3:
               return CD.T;
            default:
               throw new MatchException(null, null);
         }
      } catch (MatchException var1) {
         throw a(var1);
      }
   }

   private static boolean E(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 0
      // 001: dup
      // 002: bipush 2
      // 003: aaload
      // 004: checkcast java/lang/CharSequence
      // 007: astore 1
      // 008: dup
      // 009: bipush 1
      // 00a: aaload
      // 00b: checkcast java/lang/String
      // 00e: astore 4
      // 010: dup
      // 011: bipush 0
      // 012: aaload
      // 013: checkcast java/lang/Long
      // 016: invokevirtual java/lang/Long.longValue ()J
      // 019: lstore 2
      // 01a: pop
      // 01b: getstatic a/nm.a J
      // 01e: lload 2
      // 01f: lxor
      // 020: lstore 2
      // 021: ldc2_w -3057461161403709764
      // 024: lload 2
      // 025: invokedynamic ¥ (JJ)[Ljava/lang/String; bsm=a/nm.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02a: astore 5
      // 02c: aload 4
      // 02e: invokevirtual java/lang/String.length ()I
      // 031: aload 5
      // 033: ifnull 059
      // 036: aload 1
      // 037: invokeinterface java/lang/CharSequence.length ()I 1
      // 03c: if_icmpeq 058
      // 03f: goto 04c
      // 042: ldc2_w -3057567958494295276
      // 045: lload 2
      // 046: invokedynamic ¥ (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/nm.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04b: athrow
      // 04c: bipush 0
      // 04d: ireturn
      // 04e: ldc2_w -3057567958494295276
      // 051: lload 2
      // 052: invokedynamic ¥ (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/nm.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 057: athrow
      // 058: bipush 0
      // 059: istore 6
      // 05b: iload 6
      // 05d: aload 4
      // 05f: invokevirtual java/lang/String.length ()I
      // 062: if_icmpge 0ff
      // 065: aload 4
      // 067: iload 6
      // 069: aload 5
      // 06b: ifnull 0be
      // 06e: invokevirtual java/lang/String.charAt (I)C
      // 071: aload 5
      // 073: ifnull 106
      // 076: goto 083
      // 079: ldc2_w -3057567958494295276
      // 07c: lload 2
      // 07d: invokedynamic ¥ (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/nm.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 082: athrow
      // 083: sipush 6623
      // 086: ldc2_w 4958279303497031858
      // 089: lload 2
      // 08a: lxor
      // 08b: invokedynamic k (IJ)I bsm=a/nm.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 090: if_icmpne 0ba
      // 093: goto 0a0
      // 096: ldc2_w -3057567958494295276
      // 099: lload 2
      // 09a: invokedynamic ¥ (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/nm.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09f: athrow
      // 0a0: sipush 11890
      // 0a3: ldc2_w 1334994376020104990
      // 0a6: lload 2
      // 0a7: lxor
      // 0a8: invokedynamic k (IJ)I bsm=a/nm.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ad: goto 0c4
      // 0b0: ldc2_w -3057567958494295276
      // 0b3: lload 2
      // 0b4: invokedynamic ¥ (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/nm.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b9: athrow
      // 0ba: aload 4
      // 0bc: iload 6
      // 0be: invokevirtual java/lang/String.charAt (I)C
      // 0c1: invokestatic java/lang/Character.toLowerCase (C)C
      // 0c4: istore 7
      // 0c6: aload 5
      // 0c8: lconst_1
      // 0c9: lload 2
      // 0ca: lcmp
      // 0cb: ifge 0fc
      // 0ce: ifnull 0fa
      // 0d1: iload 7
      // 0d3: aload 1
      // 0d4: iload 6
      // 0d6: invokeinterface java/lang/CharSequence.charAt (I)C 2
      // 0db: if_icmpeq 0f7
      // 0de: goto 0eb
      // 0e1: ldc2_w -3057567958494295276
      // 0e4: lload 2
      // 0e5: invokedynamic ¥ (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/nm.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ea: athrow
      // 0eb: bipush 0
      // 0ec: ireturn
      // 0ed: ldc2_w -3057567958494295276
      // 0f0: lload 2
      // 0f1: invokedynamic ¥ (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/nm.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f6: athrow
      // 0f7: iinc 6 1
      // 0fa: aload 5
      // 0fc: ifnonnull 05b
      // 0ff: lload 2
      // 100: lconst_0
      // 101: lcmp
      // 102: iflt 065
      // 105: bipush 1
      // 106: ireturn
      // try (26 -> 33): 34 java/lang/MatchException
      // try (30 -> 40): 40 java/lang/MatchException
      // try (50 -> 57): 58 java/lang/MatchException
      // try (54 -> 68): 69 java/lang/MatchException
      // try (62 -> 79): 79 java/lang/MatchException
      // try (88 -> 99): 100 java/lang/MatchException
      // try (94 -> 106): 106 java/lang/MatchException
   }

   static {
      a();
      long var11 = a ^ 70647100529781L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[3];
      int var18 = 0;
      String var17 = "\u0097\u000b\u00172Mâà\u0090¹OÐþî¯¤P\u0010& Ýä\u0005Íp\u0093\u001bu\u0087Kmº-N\u0010\u009aø;\u0004ôv\u0083æ9\u000e\u0010\"b)ªy";
      int var19 = "\u0097\u000b\u00172Mâà\u0090¹OÐþî¯¤P\u0010& Ýä\u0005Íp\u0093\u001bu\u0087Kmº-N\u0010\u009aø;\u0004ôv\u0083æ9\u000e\u0010\"b)ªy".length();
      char var16 = 16;
      int var15 = -1;

      while (true) {
         byte[] var21 = var13.doFinal(var17.substring(++var15, var15 + var16).getBytes("ISO-8859-1"));
         String var30 = a(var21).intern();
         int var10001 = -1;
         var20[var18++] = var30;
         if ((var15 += var16) >= var19) {
            b = var20;
            c = new ConcurrentHashMap();
            h = new HashMap(13);
            Cipher var0;
            var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
            var10002 = SecretKeyFactory.getInstance("DES");
            var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

            for (int var1 = 1; var1 < 8; var1++) {
               var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
            }

            var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
            long[] var6 = new long[7];
            int var3 = 0;
            String var4 = ";ßkËÊ÷1Â\u009d\u000eÖe)Z7ú\u0004ñ\u008bÚ\u001c\u0019\u0006\u0015q(kÂ\u000bÜO°EÂÚ\t¹îÈò";
            int var5 = ";ßkËÊ÷1Â\u009d\u000eÖe)Z7ú\u0004ñ\u008bÚ\u001c\u0019\u0006\u0015q(kÂ\u000bÜO°EÂÚ\t¹îÈò".length();
            byte var2 = 0;

            label32:
            while (true) {
               var10001 = var2;
               var2 += 8;
               byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
               long[] var25 = var6;
               var10001 = var3++;
               long var33 = (var7[0] & 255L) << 56
                  | (var7[1] & 255L) << 48
                  | (var7[2] & 255L) << 40
                  | (var7[3] & 255L) << 32
                  | (var7[4] & 255L) << 24
                  | (var7[5] & 255L) << 16
                  | (var7[6] & 255L) << 8
                  | var7[7] & 255L;
               byte var36 = -1;

               while (true) {
                  long var8 = var33;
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
                  long var38 = (var10[0] & 255L) << 56
                     | (var10[1] & 255L) << 48
                     | (var10[2] & 255L) << 40
                     | (var10[3] & 255L) << 32
                     | (var10[4] & 255L) << 24
                     | (var10[5] & 255L) << 16
                     | (var10[6] & 255L) << 8
                     | var10[7] & 255L;
                  switch (var36) {
                     case 0:
                        var25[var10001] = var38;
                        if (var2 >= var5) {
                           f = var6;
                           g = new ConcurrentHashMap();
                           k = b<"k">(28224, var11 ^ 6634532314431914617L);
                           W = b<"k">(2552, var11 ^ 2003535822275503558L);
                           v = od.g(80.0F, 80.0F, 80.0F);
                           O = od.g(255.0F, 220.0F, 81.0F);
                           z = Kf.G.R(0.85F);
                           return;
                        }
                        break;
                     default:
                        var25[var10001] = var38;
                        if (var2 < var5) {
                           continue label32;
                        }

                        var4 = "+±Êâ/2s\u0092\u0092\u0015\u0010â\u0085½åâ";
                        var5 = "+±Êâ/2s\u0092\u0092\u0015\u0010â\u0085½åâ".length();
                        var2 = 0;
                  }

                  byte var29 = var2;
                  var2 += 8;
                  var7 = var4.substring(var29, var2).getBytes("ISO-8859-1");
                  var25 = var6;
                  var10001 = var3++;
                  var33 = (var7[0] & 255L) << 56
                     | (var7[1] & 255L) << 48
                     | (var7[2] & 255L) << 40
                     | (var7[3] & 255L) << 32
                     | (var7[4] & 255L) << 24
                     | (var7[5] & 255L) << 16
                     | (var7[6] & 255L) << 8
                     | var7[7] & 255L;
                  var36 = 0;
               }
            }
         }

         var16 = var17.charAt(var15);
      }
   }

   private static MatchException a(MatchException var0) {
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 8791;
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
         throw new RuntimeException("a/nm", var11);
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
         throw new RuntimeException("a/nm" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 27901;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = g.get(var14);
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
      long var5 = f[var3];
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
         throw new RuntimeException("a/nm", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = g.putIfAbsent(var14, var17);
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
         throw new RuntimeException("a/nm" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 28;
         case 1 -> 8;
         case 2 -> 29;
         case 3 -> 7;
         case 4 -> 22;
         case 5 -> 15;
         case 6 -> 21;
         case 7 -> 25;
         case 8 -> 11;
         case 9 -> 35;
         case 10 -> 30;
         case 11 -> 38;
         case 12 -> 24;
         case 13 -> 42;
         case 14 -> 19;
         case 15 -> 46;
         case 16 -> 18;
         case 17 -> 2;
         case 18 -> 1;
         case 19 -> 62;
         case 20 -> 36;
         case 21 -> 37;
         case 22 -> 54;
         case 23 -> 63;
         case 24 -> 3;
         case 25 -> 33;
         case 26 -> 23;
         case 27 -> 50;
         case 28 -> 51;
         case 29 -> 12;
         case 30 -> 53;
         case 31 -> 13;
         case 32 -> 26;
         case 33 -> 58;
         case 34 -> 47;
         case 35 -> 14;
         case 36 -> 27;
         case 37 -> 9;
         case 38 -> 40;
         case 39 -> 56;
         case 40 -> 59;
         case 41 -> 44;
         case 42 -> 52;
         case 43 -> 39;
         case 44 -> 4;
         case 45 -> 41;
         case 46 -> 0;
         case 47 -> 48;
         case 48 -> 16;
         case 49 -> 20;
         case 50 -> 43;
         case 51 -> 49;
         case 52 -> 5;
         case 53 -> 10;
         case 54 -> 34;
         case 55 -> 55;
         case 56 -> 17;
         case 57 -> 32;
         case 58 -> 45;
         case 59 -> 61;
         case 60 -> 31;
         case 61 -> 57;
         case 62 -> 60;
         default -> 6;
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
      i[0] = "\u00112o\f";
      i[1] = "\u001f)n&i\\\u0014&\u007fi\nQ\u0001+p\u0002?S\u00108l.(^";
      i[2] = "\tg\\\\";
      i[3] = "\u0018B}\u0017\u00197mbv\u0018\bx\u0010ze\u001f\u00011x";
      i[4] = "9\u001fT\u001a\u0000\n2\u0010EUa\u00049\u001bA\u000f";
      i[5] = "rOKOL<o\u0016\u00116\u001eN(@\u0010D\u0014~cB\nRwwz@\tUG<xZ\u001f6";
      i[6] = "e3M}\u0013kd+\u0010uwH\\j\u0017m\u0018c8m\u0011q\u0015\r";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = i[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(j[var4], false, nm.class.getClassLoader());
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
            var12 = b(294126740710787L, 0L);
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
            var23 = b(294126740710787L, 0L);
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
            var23 = b(294126740710787L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'b' && var8 != 229 && var8 != 'x' && var8 != 232) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)i[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 204) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 165) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)i[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'b') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 229) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'x') {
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

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/nm" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
