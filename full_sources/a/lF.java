package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.AbstractMap.SimpleImmutableEntry;
import org.jspecify.annotations.Nullable;

public class lF extends Vb {
   private final OB K;
   private final t N;
   private @Nullable Le B;
   private @Nullable f L;
   private float H;
   private float G = Float.NaN;
   private static final long a = odd.hU(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[34];
   private static final String[] c = new String[34];

   public lF(OB var1, t var2) {
      this.K = var1;
      this.N = var2;
   }

   public float G() {
      return this.H;
   }

   public float u() {
      return this.G;
   }

   public void D(float param1, boolean param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/lF.a J
      // 003: ldc2_w 30219274112723
      // 006: lxor
      // 007: lstore 3
      // 008: lload 3
      // 009: dup2
      // 00a: ldc2_w 3374890584078
      // 00d: lxor
      // 00e: lstore 5
      // 010: pop2
      // 011: ldc2_w -753910800360762249
      // 014: lload 3
      // 015: invokedynamic õ (JJ)Ljava/lang/String; bsm=a/lF.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01a: astore 7
      // 01c: fload 1
      // 01d: aload 0
      // 01e: getfield a/lF.G F
      // 021: fcmpl
      // 022: aload 7
      // 024: ifnonnull 038
      // 027: ifne 03c
      // 02a: goto 037
      // 02d: ldc2_w -753844545654893077
      // 030: lload 3
      // 031: invokedynamic õ (Ljava/lang/Object;JJ)La/Pl; bsm=a/lF.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 036: athrow
      // 037: iload 2
      // 038: ifne 03c
      // 03b: return
      // 03c: aload 0
      // 03d: fload 1
      // 03e: putfield a/lF.G F
      // 041: aload 7
      // 043: aload 0
      // 044: getfield a/lF.K La/OB;
      // 047: ldc2_w -753246361178270609
      // 04a: lload 3
      // 04b: invokedynamic Ç (Ljava/lang/Object;JJ)La/f; bsm=a/lF.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 050: astore 8
      // 052: ifnonnull 0c3
      // 055: iload 2
      // 056: ifne 098
      // 059: goto 066
      // 05c: ldc2_w -753844545654893077
      // 05f: lload 3
      // 060: invokedynamic õ (Ljava/lang/Object;JJ)La/Pl; bsm=a/lF.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 065: athrow
      // 066: aload 8
      // 068: aload 7
      // 06a: ifnonnull 08c
      // 06d: goto 07a
      // 070: ldc2_w -753844545654893077
      // 073: lload 3
      // 074: invokedynamic õ (Ljava/lang/Object;JJ)La/Pl; bsm=a/lF.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 079: athrow
      // 07a: ifnull 098
      // 07d: goto 08a
      // 080: ldc2_w -753844545654893077
      // 083: lload 3
      // 084: invokedynamic õ (Ljava/lang/Object;JJ)La/Pl; bsm=a/lF.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 089: athrow
      // 08a: aload 8
      // 08c: ldc2_w -754247346187363004
      // 08f: lload 3
      // 090: invokedynamic Ç (Ljava/lang/Object;JJ)Z bsm=a/lF.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 095: ifeq 0c4
      // 098: aload 0
      // 099: lload 5
      // 09b: bipush 1
      // 09c: anewarray 76
      // 09f: dup_x2
      // 0a0: dup_x2
      // 0a1: pop
      // 0a2: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0a5: bipush 0
      // 0a6: swap
      // 0a7: aastore
      // 0a8: ldc2_w -753987860055181129
      // 0ab: lload 3
      // 0ac: invokedynamic Ç (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/lF.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b1: aload 0
      // 0b2: fload 1
      // 0b3: putfield a/lF.H F
      // 0b6: goto 0c3
      // 0b9: ldc2_w -753844545654893077
      // 0bc: lload 3
      // 0bd: invokedynamic õ (Ljava/lang/Object;JJ)La/Pl; bsm=a/lF.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c2: athrow
      // 0c3: return
      // 0c4: aload 0
      // 0c5: getfield a/lF.B La/Le;
      // 0c8: astore 9
      // 0ca: aload 7
      // 0cc: ifnonnull 156
      // 0cf: aload 9
      // 0d1: ifnull 109
      // 0d4: goto 0e1
      // 0d7: ldc2_w -753844545654893077
      // 0da: lload 3
      // 0db: invokedynamic õ (Ljava/lang/Object;JJ)La/Pl; bsm=a/lF.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e0: athrow
      // 0e1: aload 0
      // 0e2: getfield a/lF.L La/f;
      // 0e5: aload 7
      // 0e7: ifnonnull 16e
      // 0ea: goto 0f7
      // 0ed: ldc2_w -753844545654893077
      // 0f0: lload 3
      // 0f1: invokedynamic õ (Ljava/lang/Object;JJ)La/Pl; bsm=a/lF.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f6: athrow
      // 0f7: aload 8
      // 0f9: if_acmpeq 15c
      // 0fc: goto 109
      // 0ff: ldc2_w -753844545654893077
      // 102: lload 3
      // 103: invokedynamic õ (Ljava/lang/Object;JJ)La/Pl; bsm=a/lF.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 108: athrow
      // 109: aload 0
      // 10a: lload 5
      // 10c: bipush 1
      // 10d: anewarray 76
      // 110: dup_x2
      // 111: dup_x2
      // 112: pop
      // 113: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 116: bipush 0
      // 117: swap
      // 118: aastore
      // 119: ldc2_w -753987860055181129
      // 11c: lload 3
      // 11d: invokedynamic Ç (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/lF.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 122: aload 0
      // 123: aload 8
      // 125: putfield a/lF.L La/f;
      // 128: aload 8
      // 12a: ldc2_w -753319210102886760
      // 12d: lload 3
      // 12e: invokedynamic Ç (Ljava/lang/Object;JJ)La/A1; bsm=a/lF.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 133: aload 0
      // 134: getfield a/lF.H F
      // 137: ldc2_w -753711607934220389
      // 13a: lload 3
      // 13b: invokedynamic Ò (JJ)La/MH; bsm=a/lF.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 140: aload 8
      // 142: ldc2_w -754060518330151924
      // 145: lload 3
      // 146: invokedynamic Ç (Ljava/lang/Object;JJ)La/vZ; bsm=a/lF.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14b: ldc2_w -753511227144762243
      // 14e: lload 3
      // 14f: invokedynamic õ (Ljava/lang/Object;FLjava/lang/Object;Ljava/lang/Object;JJ)La/Le; bsm=a/lF.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 154: astore 9
      // 156: aload 0
      // 157: aload 9
      // 159: putfield a/lF.B La/Le;
      // 15c: aload 9
      // 15e: fload 1
      // 15f: aload 0
      // 160: getfield a/lF.N La/t;
      // 163: ldc2_w -754082242071475738
      // 166: lload 3
      // 167: invokedynamic Ç (Ljava/lang/Object;FLjava/lang/Object;JJ)V bsm=a/lF.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16c: aload 8
      // 16e: aload 0
      // 16f: ldc2_w -754309210562826689
      // 172: lload 3
      // 173: invokedynamic Ç (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/lF.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 178: return
      // try (14 -> 21): 22 a/Pl
      // try (39 -> 42): 43 a/Pl
      // try (40 -> 50): 51 a/Pl
      // try (47 -> 56): 57 a/Pl
      // try (62 -> 83): 84 a/Pl
      // try (92 -> 96): 97 a/Pl
      // try (94 -> 105): 106 a/Pl
      // try (101 -> 112): 113 a/Pl
   }

   public void P(cJ param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/lF.a J
      // 03: ldc2_w 19205899424406
      // 06: lxor
      // 07: lstore 2
      // 08: aload 1
      // 09: ldc2_w -6210561597510215116
      // 0c: lload 2
      // 0d: invokedynamic Ç (Ljava/lang/Object;JJ)La/f; bsm=a/lF.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12: astore 4
      // 14: aload 4
      // 16: ifnull 46
      // 19: aload 0
      // 1a: getfield a/lF.B La/Le;
      // 1d: ifnull 46
      // 20: goto 2d
      // 23: ldc2_w -6211373811580368466
      // 26: lload 2
      // 27: invokedynamic õ (Ljava/lang/Object;JJ)La/Pl; bsm=a/lF.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c: athrow
      // 2d: aload 4
      // 2f: aload 0
      // 30: ldc2_w -6211257970897866118
      // 33: lload 2
      // 34: invokedynamic Ç (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/lF.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39: goto 46
      // 3c: ldc2_w -6211373811580368466
      // 3f: lload 2
      // 40: invokedynamic õ (Ljava/lang/Object;JJ)La/Pl; bsm=a/lF.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45: athrow
      // 46: return
      // try (9 -> 14): 15 a/Pl
      // try (11 -> 24): 25 a/Pl
   }

   private void m(Object[] param1) {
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
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 2
      // 0b: pop
      // 0c: getstatic a/lF.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: ldc2_w -4117477933557176539
      // 15: lload 2
      // 16: invokedynamic õ (JJ)Ljava/lang/String; bsm=a/lF.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: astore 4
      // 1d: aload 4
      // 1f: aload 0
      // 20: getfield a/lF.B La/Le;
      // 23: astore 5
      // 25: ifnonnull 5c
      // 28: aload 5
      // 2a: ifnull 52
      // 2d: goto 3a
      // 30: ldc2_w -4117526063500368199
      // 33: lload 2
      // 34: invokedynamic õ (Ljava/lang/Object;JJ)La/Pl; bsm=a/lF.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39: athrow
      // 3a: aload 5
      // 3c: ldc2_w -4117730343702025790
      // 3f: lload 2
      // 40: invokedynamic Ç (Ljava/lang/Object;JJ)V bsm=a/lF.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45: goto 52
      // 48: ldc2_w -4117526063500368199
      // 4b: lload 2
      // 4c: invokedynamic õ (Ljava/lang/Object;JJ)La/Pl; bsm=a/lF.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51: athrow
      // 52: aload 0
      // 53: aconst_null
      // 54: putfield a/lF.B La/Le;
      // 57: aload 0
      // 58: aconst_null
      // 59: putfield a/lF.L La/f;
      // 5c: return
      // try (20 -> 23): 24 a/Pl
      // try (21 -> 32): 33 a/Pl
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
      // 00: getstatic a/lF.a J
      // 03: ldc2_w 51944124186541
      // 06: lxor
      // 07: lstore 1
      // 08: lload 1
      // 09: dup2
      // 0a: ldc2_w 60834205088112
      // 0d: lxor
      // 0e: lstore 3
      // 0f: pop2
      // 10: ldc2_w 4969623622762243337
      // 13: lload 1
      // 14: invokedynamic õ (JJ)Ljava/lang/String; bsm=a/lF.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19: astore 5
      // 1b: aload 0
      // 1c: aload 5
      // 1e: ifnonnull 62
      // 21: getfield a/lF.K La/OB;
      // 24: ldc2_w 4970044682353281023
      // 27: lload 1
      // 28: invokedynamic Ç (Ljava/lang/Object;JJ)La/cJ; bsm=a/lF.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d: ifnonnull 61
      // 30: goto 3d
      // 33: ldc2_w 4969715750351103125
      // 36: lload 1
      // 37: invokedynamic õ (Ljava/lang/Object;JJ)La/Pl; bsm=a/lF.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c: athrow
      // 3d: aload 0
      // 3e: lload 3
      // 3f: bipush 1
      // 40: anewarray 76
      // 43: dup_x2
      // 44: dup_x2
      // 45: pop
      // 46: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 49: bipush 0
      // 4a: swap
      // 4b: aastore
      // 4c: ldc2_w 4969572985573509577
      // 4f: lload 1
      // 50: invokedynamic Ç (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/lF.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55: bipush 0
      // 56: ireturn
      // 57: ldc2_w 4969715750351103125
      // 5a: lload 1
      // 5b: invokedynamic õ (Ljava/lang/Object;JJ)La/Pl; bsm=a/lF.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 60: athrow
      // 61: aload 0
      // 62: getfield a/lF.B La/Le;
      // 65: astore 6
      // 67: aload 5
      // 69: ifnonnull 99
      // 6c: aload 6
      // 6e: ifnonnull 8a
      // 71: goto 7e
      // 74: ldc2_w 4969715750351103125
      // 77: lload 1
      // 78: invokedynamic õ (Ljava/lang/Object;JJ)La/Pl; bsm=a/lF.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7d: athrow
      // 7e: bipush 0
      // 7f: ireturn
      // 80: ldc2_w 4969715750351103125
      // 83: lload 1
      // 84: invokedynamic õ (Ljava/lang/Object;JJ)La/Pl; bsm=a/lF.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 89: athrow
      // 8a: aload 0
      // 8b: aload 6
      // 8d: ldc2_w 4970088410635360374
      // 90: lload 1
      // 91: invokedynamic Ç (Ljava/lang/Object;JJ)F bsm=a/lF.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 96: putfield a/lF.H F
      // 99: aload 6
      // 9b: ldc2_w 4968658236306377966
      // 9e: lload 1
      // 9f: invokedynamic Ç (Ljava/lang/Object;JJ)Z bsm=a/lF.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a4: ireturn
      // try (14 -> 22): 23 a/Pl
      // try (17 -> 43): 43 a/Pl
      // try (50 -> 54): 55 a/Pl
      // try (52 -> 61): 61 a/Pl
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
         case 0 -> 48;
         case 1 -> 62;
         case 2 -> 61;
         case 3 -> 26;
         case 4 -> 15;
         case 5 -> 52;
         case 6 -> 18;
         case 7 -> 3;
         case 8 -> 46;
         case 9 -> 33;
         case 10 -> 50;
         case 11 -> 8;
         case 12 -> 23;
         case 13 -> 49;
         case 14 -> 34;
         case 15 -> 25;
         case 16 -> 27;
         case 17 -> 57;
         case 18 -> 16;
         case 19 -> 2;
         case 20 -> 20;
         case 21 -> 12;
         case 22 -> 47;
         case 23 -> 51;
         case 24 -> 14;
         case 25 -> 36;
         case 26 -> 59;
         case 27 -> 17;
         case 28 -> 60;
         case 29 -> 24;
         case 30 -> 63;
         case 31 -> 38;
         case 32 -> 45;
         case 33 -> 5;
         case 34 -> 21;
         case 35 -> 31;
         case 36 -> 56;
         case 37 -> 44;
         case 38 -> 55;
         case 39 -> 28;
         case 40 -> 41;
         case 41 -> 6;
         case 42 -> 40;
         case 43 -> 54;
         case 44 -> 37;
         case 45 -> 22;
         case 46 -> 30;
         case 47 -> 9;
         case 48 -> 4;
         case 49 -> 11;
         case 50 -> 58;
         case 51 -> 53;
         case 52 -> 1;
         case 53 -> 10;
         case 54 -> 35;
         case 55 -> 32;
         case 56 -> 43;
         case 57 -> 42;
         case 58 -> 19;
         case 59 -> 13;
         case 60 -> 7;
         case 61 -> 39;
         case 62 -> 0;
         default -> 29;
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
      b[0] = "o?>\b";
      b[1] = "m\u0004 ";
      b[2] = "\b\u0017!e";
      b[3] = "?\u000eSB";
      b[4] = "U\t\u000f\f";
      b[5] = void.class;
      c[5] = "java/lang/Void";
      b[6] = "(P(k";
      b[7] = boolean.class;
      c[7] = "java/lang/Boolean";
      b[8] = "o?}g\u0005^\u001a\u001fvh\u0014\u0011{\u0011}c\u0010K\u000f";
      b[9] = "y\u0006lI";
      b[10] = "\u0001\u0005TK'?\n\nE\u0004Z'\u0019\rLM";
      b[11] = float.class;
      c[11] = "java/lang/Float";
      b[12] = "rV5\"";
      b[13] = "k|T\u0012";
      b[14] = "3\r2[";
      b[15] = "\u000e&\nh";
      b[16] = "\u0011y+";
      b[17] = "\u001a\u001b,=k`\u0011\u0014=r\nn\u001a\u001f9(";
      b[18] = "vvOV/C=|M[\u0012FF#\u000fY\"B +I]y?";
      b[19] = "%.n%~\u0002-hj~\u0003\u001c\u001c!ao>\u0001|s:idd";
      b[20] = "/_o]\u001f` Am\u001e/\u0013\u001e\u0010rETo!\u001flG\u0017";
      b[21] = ")x!F\u0001fk',\u0015}O\u0015t;MF7/y;]\u0001\f";
      b[22] = "Q\\\u0013?:/\u0013\u0003\u001elF\u0019m\\\u0003.{ \r\u000eX(!ER\u0014\u000fo'tP\u000b\u00024Ft\u0013\u000e\u0018dy{\r\f[T/+\u000eTZ>v!\f\u0016chw5\u0006\u0011\t*(8Um";
      b[23] = "Bn\u0018CP0\u0001w\t!Q[E4\u001d\u0011I=Mr\u0019J4";
      b[24] = ":BDk\u0018d`R\u001fkbe\u0003\u0003\u0012\"\u001b>3F\u001b!^\u00008A\u000f!\u0013{~RO\"b";
      b[25] = "zH OO$r\u000e$\u00142\u0006C\u001f!\u001c\u000b{)F+\u001eIB";
      b[26] = "xMfGa[\"]=G\u001bVA\u000bk\u000e#\u0000/X2Fz?{\rn\u000f$Q(T&V\u001b";
      b[27] = "o][{[1`\u0003\u0002n+7QSW\u007fMml\u001c\u001duAP";
      b[28] = "\u0002E\u001cQ<-\n\u0003\u0018\nA\u0006;F\u0019\u0001zp\u0001K\u0019\u0011=K";
      b[29] = "6I\u0000\r\t\u001b>\u000f\u0004Vt3\u000fM\u001fP\u0013\u0012>\b\u000f^K}4\b\u0015\u0007\u0005\u0006r\u001bU\u0004t";
      b[30] = "j\u0001;\u000f.)(^6\\R8V\u000f2\bi\"g\r-\u00052C<^%X+<6S*\u0002Rx)Jq\u0015)>:\nrd";
      b[31] = "{\u0000\u007f4*}9_rgVMG\np%lf<Lceo\u0017";
      b[32] = "kX\u0006R|4)\u0007\u000b\u0001\u0000\u0012WV\u000fU;?fT\u0010X`^";
      b[33] = "P\u007f4xf/\u001bu6u[\u0014`-.r97\u000bn7c[";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, lF.class.getClassLoader());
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
            var12 = f(1222521317370008L, 0L);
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
            var23 = f(1222521317370008L, 0L);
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
            var23 = f(1222521317370008L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'T' && var8 != 223 && var8 != 210 && var8 != 228) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 199) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 245) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'T') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 223) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 210) {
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
         throw new RuntimeException("a/lF" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
