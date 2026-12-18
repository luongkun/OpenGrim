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

public class qm extends qx {
   public final M8 k2;
   public final fh kQ;
   public final fL kA;
   private boolean kN;
   private static final long ab = odd.pV(MethodHandles.lookup().lookupClass());
   private static final Object[] db = new Object[61];
   private static final String[] gb = new String[61];

   public qm() {
      long var1 = ab ^ 46768378029348L;
      int var3 = (int)((var1 ^ 130671470577034L) >>> 32);
      long var4 = (var1 ^ 130671470577034L) << 32 >>> 32;
      super(e<"ô">(6909209929518722574L, var1));
      this.k2 = new M8(this, false, e<"ô">(6909226071877637270L, var1));
      this.kQ = new fh();
      this.kA = new fL();
      e<"Z">(e<"Z">(this, 6909689338427525945L, var1), e<"ô">(6909128091726330670L, var1), 6910559673767624337L, var1);
      e<"Z">(e<"Z">(this, 6909689338427525945L, var1), true, 6910482419809987975L, var1);
      e<"Z">(e<"Z">(this, 6909689338427525945L, var1), e<"$">(new zS[]{e<"ô">(6910663394900377603L, var1)}, 6911746640419493347L, var1), (tN)var4x -> {
         long var5 = ((long)var3 << 32 | var4 << 32 >>> 32) ^ ab;
         return e<"Z">(this, 2352751666654945148L, var5);
      }, 6911623949081898528L, var1);
   }

   @Override
   protected void t(CFe param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/qm.ab J
      // 03: ldc2_w 30477469639458
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 1864533658495282892
      // 0b: lload 2
      // 0c: invokedynamic $ (JJ)I bsm=a/qm.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 4
      // 13: aload 0
      // 14: getfield a/qm.k2 La/M8;
      // 17: ldc2_w 1864662000684274822
      // 1a: lload 2
      // 1b: invokedynamic Z (Ljava/lang/Object;JJ)Z bsm=a/qm.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20: ifeq c5
      // 23: aload 1
      // 24: iload 4
      // 26: ifeq 66
      // 29: goto 36
      // 2c: ldc2_w 1868339649284320763
      // 2f: lload 2
      // 30: invokedynamic $ (Ljava/lang/Object;JJ)La/Pl; bsm=a/qm.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: athrow
      // 36: ldc2_w 1865490959213965613
      // 39: lload 2
      // 3a: invokedynamic Z (Ljava/lang/Object;JJ)La/CEa; bsm=a/qm.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f: ldc2_w 1866008286528303659
      // 42: lload 2
      // 43: invokedynamic ô (JJ)La/CEa; bsm=a/qm.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48: if_acmpne c5
      // 4b: goto 58
      // 4e: ldc2_w 1868339649284320763
      // 51: lload 2
      // 52: invokedynamic $ (Ljava/lang/Object;JJ)La/Pl; bsm=a/qm.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57: athrow
      // 58: aload 1
      // 59: goto 66
      // 5c: ldc2_w 1868339649284320763
      // 5f: lload 2
      // 60: invokedynamic $ (Ljava/lang/Object;JJ)La/Pl; bsm=a/qm.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 65: athrow
      // 66: iload 4
      // 68: ifeq 9c
      // 6b: ldc2_w 1865840650313155555
      // 6e: lload 2
      // 6f: invokedynamic Z (Ljava/lang/Object;JJ)Z bsm=a/qm.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 74: ifne c5
      // 77: goto 84
      // 7a: ldc2_w 1868339649284320763
      // 7d: lload 2
      // 7e: invokedynamic $ (Ljava/lang/Object;JJ)La/Pl; bsm=a/qm.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 83: athrow
      // 84: aload 1
      // 85: ldc2_w 1866455180990885466
      // 88: lload 2
      // 89: invokedynamic Z (Ljava/lang/Object;JJ)V bsm=a/qm.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8e: aload 1
      // 8f: goto 9c
      // 92: ldc2_w 1868339649284320763
      // 95: lload 2
      // 96: invokedynamic $ (Ljava/lang/Object;JJ)La/Pl; bsm=a/qm.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9b: athrow
      // 9c: ldc2_w 1865469295692881225
      // 9f: lload 2
      // a0: invokedynamic Z (Ljava/lang/Object;JJ)V bsm=a/qm.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a5: aload 0
      // a6: getfield a/qm.kQ La/fh;
      // a9: aload 1
      // aa: ldc2_w 1865398402083620508
      // ad: lload 2
      // ae: invokedynamic Z (Ljava/lang/Object;JJ)La/fS; bsm=a/qm.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b3: ldc2_w 1866594579034582086
      // b6: lload 2
      // b7: invokedynamic Z (Ljava/lang/Object;JJ)I bsm=a/qm.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bc: ldc2_w 1866205751893074986
      // bf: lload 2
      // c0: invokedynamic Z (Ljava/lang/Object;IJJ)V bsm=a/qm.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c5: return
      // try (8 -> 17): 18 a/Pl
      // try (14 -> 29): 30 a/Pl
      // try (22 -> 35): 36 a/Pl
      // try (40 -> 46): 47 a/Pl
      // try (42 -> 56): 57 a/Pl
   }

   @Override
   protected void M(CFK param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/qm.ab J
      // 003: ldc2_w 73435028007585
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 5792612127820523343
      // 00b: lload 2
      // 00c: invokedynamic $ (JJ)I bsm=a/qm.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: istore 4
      // 013: aload 1
      // 014: ldc2_w 5793256929315539556
      // 017: lload 2
      // 018: invokedynamic Z (Ljava/lang/Object;JJ)La/tI; bsm=a/qm.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01d: ldc2_w 5792099702562873114
      // 020: lload 2
      // 021: invokedynamic ô (JJ)La/tI; bsm=a/qm.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 026: if_acmpne 034
      // 029: return
      // 02a: ldc2_w 5795838544716817528
      // 02d: lload 2
      // 02e: invokedynamic $ (Ljava/lang/Object;JJ)La/Pl; bsm=a/qm.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 033: athrow
      // 034: ldc2_w 5792910859997555576
      // 037: lload 2
      // 038: invokedynamic ô (JJ)[I bsm=a/qm.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03d: aload 1
      // 03e: ldc2_w 5795729769528912826
      // 041: lload 2
      // 042: invokedynamic Z (Ljava/lang/Object;JJ)La/n8; bsm=a/qm.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 047: invokevirtual a/n8.ordinal ()I
      // 04a: iaload
      // 04b: iload 4
      // 04d: ifeq 0ae
      // 050: tableswitch 220 1 4 42 167 167 167
      // 070: ldc2_w 5795838544716817528
      // 073: lload 2
      // 074: invokedynamic $ (Ljava/lang/Object;JJ)La/Pl; bsm=a/qm.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 079: athrow
      // 07a: aload 0
      // 07b: aload 0
      // 07c: getfield a/qm.k2 La/M8;
      // 07f: ldc2_w 5792690442297859333
      // 082: lload 2
      // 083: invokedynamic Z (Ljava/lang/Object;JJ)Z bsm=a/qm.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 088: putfield a/qm.kN Z
      // 08b: iload 4
      // 08d: ifeq 0f2
      // 090: goto 09d
      // 093: ldc2_w 5795838544716817528
      // 096: lload 2
      // 097: invokedynamic $ (Ljava/lang/Object;JJ)La/Pl; bsm=a/qm.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09c: athrow
      // 09d: aload 0
      // 09e: getfield a/qm.kN Z
      // 0a1: goto 0ae
      // 0a4: ldc2_w 5795838544716817528
      // 0a7: lload 2
      // 0a8: invokedynamic $ (Ljava/lang/Object;JJ)La/Pl; bsm=a/qm.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ad: athrow
      // 0ae: ifeq 12c
      // 0b1: aload 1
      // 0b2: ldc2_w 5792830319413217504
      // 0b5: lload 2
      // 0b6: invokedynamic Z (Ljava/lang/Object;JJ)V bsm=a/qm.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bb: aload 1
      // 0bc: ldc2_w 5792498322858383105
      // 0bf: lload 2
      // 0c0: invokedynamic Z (Ljava/lang/Object;JJ)V bsm=a/qm.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c5: aload 0
      // 0c6: getfield a/qm.kQ La/fh;
      // 0c9: aload 1
      // 0ca: ldc2_w 5793054472970748478
      // 0cd: lload 2
      // 0ce: invokedynamic Z (Ljava/lang/Object;JJ)La/fS; bsm=a/qm.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d3: ldc2_w 5792790826723894725
      // 0d6: lload 2
      // 0d7: invokedynamic Z (Ljava/lang/Object;JJ)I bsm=a/qm.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dc: ldc2_w 5793108305880739241
      // 0df: lload 2
      // 0e0: invokedynamic Z (Ljava/lang/Object;IJJ)V bsm=a/qm.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e5: goto 0f2
      // 0e8: ldc2_w 5795838544716817528
      // 0eb: lload 2
      // 0ec: invokedynamic $ (Ljava/lang/Object;JJ)La/Pl; bsm=a/qm.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f1: athrow
      // 0f2: iload 4
      // 0f4: ifne 12c
      // 0f7: aload 0
      // 0f8: getfield a/qm.kN Z
      // 0fb: ifeq 12c
      // 0fe: goto 10b
      // 101: ldc2_w 5795838544716817528
      // 104: lload 2
      // 105: invokedynamic $ (Ljava/lang/Object;JJ)La/Pl; bsm=a/qm.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10a: athrow
      // 10b: aload 1
      // 10c: ldc2_w 5792830319413217504
      // 10f: lload 2
      // 110: invokedynamic Z (Ljava/lang/Object;JJ)V bsm=a/qm.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 115: aload 1
      // 116: ldc2_w 5792498322858383105
      // 119: lload 2
      // 11a: invokedynamic Z (Ljava/lang/Object;JJ)V bsm=a/qm.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11f: goto 12c
      // 122: ldc2_w 5795838544716817528
      // 125: lload 2
      // 126: invokedynamic $ (Ljava/lang/Object;JJ)La/Pl; bsm=a/qm.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12b: athrow
      // 12c: return
      // try (8 -> 17): 17 a/Pl
      // try (21 -> 33): 33 a/Pl
      // try (32 -> 46): 47 a/Pl
      // try (37 -> 53): 54 a/Pl
      // try (58 -> 79): 80 a/Pl
      // try (84 -> 89): 90 a/Pl
      // try (86 -> 103): 103 a/Pl
   }

   @Override
   protected void Z(CFn param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/qm.ab J
      // 03: ldc2_w 43116928842742
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 4698746027708807007
      // 0b: lload 2
      // 0c: invokedynamic $ (JJ)I bsm=a/qm.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 4
      // 13: aload 1
      // 14: iload 4
      // 16: ifne 49
      // 19: ldc2_w 4699061345335619915
      // 1c: lload 2
      // 1d: invokedynamic Z (Ljava/lang/Object;JJ)La/s3; bsm=a/qm.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22: ldc2_w 4699442646528335811
      // 25: lload 2
      // 26: invokedynamic ô (JJ)La/s3; bsm=a/qm.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b: if_acmpne 9f
      // 2e: goto 3b
      // 31: ldc2_w 4699947725152908591
      // 34: lload 2
      // 35: invokedynamic $ (Ljava/lang/Object;JJ)La/Pl; bsm=a/qm.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a: athrow
      // 3b: aload 1
      // 3c: goto 49
      // 3f: ldc2_w 4699947725152908591
      // 42: lload 2
      // 43: invokedynamic $ (Ljava/lang/Object;JJ)La/Pl; bsm=a/qm.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48: athrow
      // 49: ldc2_w 4698251614796891007
      // 4c: lload 2
      // 4d: invokedynamic Z (Ljava/lang/Object;JJ)La/OB; bsm=a/qm.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 52: aload 0
      // 53: if_acmpne 9f
      // 56: aload 0
      // 57: iload 4
      // 59: ifne 93
      // 5c: goto 69
      // 5f: ldc2_w 4699947725152908591
      // 62: lload 2
      // 63: invokedynamic $ (Ljava/lang/Object;JJ)La/Pl; bsm=a/qm.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 68: athrow
      // 69: getfield a/qm.k2 La/M8;
      // 6c: ldc2_w 4698557037197315154
      // 6f: lload 2
      // 70: invokedynamic Z (Ljava/lang/Object;JJ)Z bsm=a/qm.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 75: ifeq 9f
      // 78: goto 85
      // 7b: ldc2_w 4699947725152908591
      // 7e: lload 2
      // 7f: invokedynamic $ (Ljava/lang/Object;JJ)La/Pl; bsm=a/qm.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 84: athrow
      // 85: aload 0
      // 86: goto 93
      // 89: ldc2_w 4699947725152908591
      // 8c: lload 2
      // 8d: invokedynamic $ (Ljava/lang/Object;JJ)La/Pl; bsm=a/qm.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 92: athrow
      // 93: getfield a/qm.kA La/fL;
      // 96: ldc2_w 4698926423199939198
      // 99: lload 2
      // 9a: invokedynamic Z (Ljava/lang/Object;JJ)V bsm=a/qm.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9f: return
      // try (8 -> 18): 19 a/Pl
      // try (11 -> 24): 25 a/Pl
      // try (29 -> 37): 38 a/Pl
      // try (34 -> 47): 48 a/Pl
      // try (42 -> 53): 54 a/Pl
   }

   static {
      n();
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int m(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (gb[var4] != null) {
         return var4;
      }

      Object var5 = db[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 31;
         case 1 -> 56;
         case 2 -> 41;
         case 3 -> 4;
         case 4 -> 36;
         case 5 -> 16;
         case 6 -> 39;
         case 7 -> 55;
         case 8 -> 23;
         case 9 -> 20;
         case 10 -> 53;
         case 11 -> 51;
         case 12 -> 61;
         case 13 -> 45;
         case 14 -> 33;
         case 15 -> 10;
         case 16 -> 38;
         case 17 -> 30;
         case 18 -> 8;
         case 19 -> 15;
         case 20 -> 49;
         case 21 -> 17;
         case 22 -> 26;
         case 23 -> 12;
         case 24 -> 9;
         case 25 -> 2;
         case 26 -> 3;
         case 27 -> 21;
         case 28 -> 32;
         case 29 -> 54;
         case 30 -> 11;
         case 31 -> 28;
         case 32 -> 52;
         case 33 -> 42;
         case 34 -> 24;
         case 35 -> 35;
         case 36 -> 29;
         case 37 -> 60;
         case 38 -> 7;
         case 39 -> 27;
         case 40 -> 44;
         case 41 -> 57;
         case 42 -> 0;
         case 43 -> 43;
         case 44 -> 48;
         case 45 -> 47;
         case 46 -> 40;
         case 47 -> 59;
         case 48 -> 50;
         case 49 -> 1;
         case 50 -> 34;
         case 51 -> 58;
         case 52 -> 13;
         case 53 -> 19;
         case 54 -> 14;
         case 55 -> 25;
         case 56 -> 62;
         case 57 -> 37;
         case 58 -> 22;
         case 59 -> 46;
         case 60 -> 18;
         case 61 -> 63;
         case 62 -> 5;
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

      gb[var4] = new String(var13);
      return var4;
   }

   private static void n() {
      db[0] = "\u0011&dlF";
      db[1] = "kSA\u0014";
      db[2] = "L\u0006[O";
      db[3] = "j4%(";
      db[4] = "F0Xw";
      db[5] = "P^\tS";
      db[6] = int.class;
      gb[6] = "java/lang/Integer";
      db[7] = void.class;
      gb[7] = "java/lang/Void";
      db[8] = "\u007f2I\u0012";
      db[9] = "\u0005\u001a\u001df";
      db[10] = "\u0003`";
      db[11] = "l\u0000\u000fP";
      db[12] = "\nX=^";
      db[13] = boolean.class;
      gb[13] = "java/lang/Boolean";
      db[14] = "@T$\u0014B";
      db[15] = ",\u0018=H\u0006";
      db[16] = "\u001d+Jj";
      db[17] = "O\u0016tW\f";
      db[18] = "\u00036.%";
      db[19] = "}-VR";
      db[20] = "\u0019_; ";
      db[21] = "\b\u0018\u001bn0\u007fh";
      db[22] = "W\u0002\u0004_\u0011";
      db[23] = "=/s.";
      db[24] = "\u00102M5";
      db[25] = "W>\u001d`";
      db[26] = "\u0005H\u001d*";
      db[27] = "~Aet47uNt;U9~Epa";
      db[28] = "!=\u00160\u001f\u0013*j^&x3L=C#\u0017S oV'\u0005cp`X8\u0005\n7n]6x";
      db[29] = "2\u001fO#=$7\u001d@rR$\\C\u000e7365\u0004\u00002=K3\u0016\u0007-k/ \u0010X3RvbCB9)uaA\u000fI";
      db[30] = "\u0005]\u0006|9QY\bO\u0001\t0\u0002ZP~6LV\u001a\b9T";
      db[31] = "Z\u0018M1\u0011t\u001a\u0019W)kmcZN*Z5\u0004[\u001a0\u000e\u0004Y\u0004UdZcXPO0k";
      db[32] = "l8@\u001e58i'BBI0\u0006/\u001aI%#;'B\t7^";
      db[33] = "\u0016WptqWVVjl\u000bN/AwaaH@Dun0'";
      db[34] = "}\u00176%\u0000W8\u00138$m\u007f@P3\"\u0015_%\u00157,\u0014";
      db[35] = "[%''\b5\u001b$=?r\u001bbl,*K~\u00071%)\u0002E";
      db[36] = "\n&V\u00045\u0011Zw\u0013B^\u0006c+\u0017A\"\b\u0018(\u0014Cox";
      db[37] = "8\u0019\u0011\u001cJ\u0000hHTZ!\u001bQ\u0013\u001f\u0015A\u000fhS\u0000\u0018Oi";
      db[38] = "?n\u0005\\gg76EN\u001a\u0018TeT\u0001v'im\fAd";
      db[39] = "g:%\u0005 X7k`CKW\u000ec;\u00190\u000f2j`\u000201";
      db[40] = ">\u0015?+\u0002(b@vV\u0011I=\u00102*\u001f2>\u00130go";
      db[41] = "(0}7z?~/|6FA\u0017uw5's~2y0)\u000e";
      db[42] = "\u0013\u001baN )\u0016\u0019n\u001fO8}J|Mv}\u0018\u0017uN?F@E,X?=CF.\u0015O";
      db[43] = "\f4/L\u000b)A%?Ep\u001f<f<IIyY;5J\u0000B";
      db[44] = "\t(\u0016\u0018lt_7\u0017\u0019P\u000f6m\u001c\u001a18_*\u0012\u001f?E";
      db[45] = "'O\u001cfO\u0004\"M\u00137 *IOP|\u0011Z5M\bb]kt\u0011QpP\u0010w\u0012S= ";
      db[46] = "/4\u001eV\u0019U$ F\u0002gSEqIQ\u001bA>rJSV1";
      db[47] = "\u001eGw\nV\u0011\u0015\u0010?\u001c1'sG*SX\u0006\u0003L}\u001bN";
      db[48] = "\b\u0011\u0012\u000e\bITD[s>(\f[S\u0013\u0003\u0011LD^\u001de";
      db[49] = "{ZMb\u0004\u00011M\u000e<dw@\u001f\u000f}\u0005D)X\u0001x\u000b9}\u001d\u0003\u007f\u0014B~\u001e\u00012d";
      db[50] = "i\u001bF$'d9J\u0003bLf\u0000\u0016\u0007a0}{\u0015\u0004c}\r";
      db[51] = "FD4jVe\u001a\u0011}\u0017}\u0004E\u0005zoVa\u0000\u0001tn;";
      db[52] = "\u000blj'VHKsg)0*1!*9Q\fXf$<_q";
      db[53] = "_EY/Lh\u0003\u0010\u0010RJ\t\\@T.Qr_CVc!";
      db[54] = "#%\\\nqif|\\JJ+\u001dz\u0019\u0015$+y*[\u0014w";
      db[55] = "\u00038\u0018>2m\u0006'\u001abNoi(B8(:\u00138L;-\u000b";
      db[56] = "T\u001eu<7(D\b6;[\u001b4\u0004q!86F\u0014gb?";
      db[57] = "\u001cUI2\u001ah\u001e\rW~+t|\b\u0004s\u001a%\u0000\n\\mV";
      db[58] = "/&\u0018\u000bNc\u007fw]M%CF'\u000b\u001b\u001c1#z\u0002\u0018U\n";
      db[59] = "(U\u000bt\u0003e1XBmy\u001dI_\u0012}\u0002'qF\u001f4\u001b";
      db[60] = "f\u0014\u001c\u007f,0oO\u0007\u007f\u0012Q\u000f\u001c\u0018ai23\u0015Czi";
   }

   private static Class n(long var0, long var2) {
      Class var5 = null;
      int var4 = m(var0, var2);
      Object var6 = db[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(gb[var4], false, qm.class.getClassLoader());
            db[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field g(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field h(Class var0, String var1, Class var2) {
      Field var3 = g(var0, var1, var2);
      if (var3 != null) {
         return var3;
      }

      Class[] var4 = var0.getInterfaces();
      if (var4 != null) {
         for (int var5 = 0; var5 < var4.length; var5++) {
            var3 = h(var4[var5], var1, var2);
            if (var3 != null) {
               return var3;
            }
         }
      }

      return null;
   }

   private static Field o(long var0, long var2) {
      int var4 = m(var0, var2);
      Object var5 = db[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = gb[var4];
      int var7 = var6.indexOf(8);
      Class var8 = n(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = n(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = g(var12, var10, var11);
         if (var13 != null) {
            db[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = h(var14[var15], var10, var11);
               if (var13 != null) {
                  db[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = n(1902383432066573L, 0L);
         }
      }
   }

   private static Method g(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method h(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = g(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      }

      Class[] var6 = var0.getInterfaces();
      if (var6 != null) {
         for (int var7 = 0; var7 < var6.length; var7++) {
            var5 = h(var6[var7], var1, var2, var3, var4);
            if (var5 != null) {
               return var5;
            }
         }
      }

      return null;
   }

   private static Method p(long var0, long var2) {
      int var4 = m(var0, var2);
      Object var5 = db[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = gb[var4];
      int var7 = var6.indexOf(8);
      Class var8 = n(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
         var15 = n(Long.parseLong(var6.substring(var12, var17), 36), 0L);
         if (var16 < var13) {
            var14[var16] = var15;
         }

         var12 = var17 + 1;
      }

      Class var23 = var8;

      while (true) {
         Method var26 = g(var23, var10, var15, var13, var14);
         if (var26 != null) {
            db[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = n(1902383432066573L, 0L);
            break;
         }
      }

      var23 = var8;

      while (true) {
         Class[] var27;
         if ((var27 = var23.getInterfaces()) != null) {
            for (int var18 = 0; var18 < var27.length; var18++) {
               Method var19 = h(var27[var18], var10, var15, var13, var14);
               if (var19 != null) {
                  db[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = n(1902383432066573L, 0L);
         }
      }
   }

   private static MethodHandle d(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 228 && var8 != 243 && var8 != 244 && var8 != 'q') {
            var11 = p(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)db[m(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'Z') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == '$') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = o(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)db[m(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 228) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 243) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 244) {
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

   private static Object d(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = d(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite e(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("d".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/qm" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
