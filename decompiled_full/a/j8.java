package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Arrays;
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

public non-sealed class j8 implements aA {
   private static final int A;
   private static final int z;
   private static final int e;
   private static final int K;
   private final iO a;
   private final double[] H;
   private final double[] L;
   private final double[] S;
   private final double[] F;
   private final double[] j;
   private final double[] J;
   private final double[] R;
   private final double[] w;
   private final double[] f;
   private final double[] Z;
   private zy M;
   private long p;
   private static final long b = odd.XN(MethodHandles.lookup().lookupClass());
   private static final long[] c;
   private static final ConcurrentMap d;
   private static final Map g = new HashMap(13);
   private static final Object[] i = new Object[44];
   private static final String[] k = new String[44];

   public j8(iO var1) {
      long var2 = b ^ 108076365518141L;
      super();
      this.H = new double[2];
      this.L = new double[2];
      this.S = new double[4];
      this.F = new double[a<"u">(31778, 6725120761288791164L ^ var2)];
      this.j = new double[a<"u">(31778, 6725120761288791164L ^ var2)];
      this.a = var1;
      this.J = new double[b<"ñ">(var1, 1655282372301804716L, var2)];
      this.R = new double[b<"ñ">(var1, 1655282372301804716L, var2)];
      this.w = new double[b<"ñ">(var1, 1655282372301804716L, var2)];
      this.f = new double[b<"ñ">(var1, 1655282372301804716L, var2)];
      this.Z = new double[b<"ñ">(var1, 1655282372301804716L, var2)];
   }

   public boolean L(zy param1, CFO param2, double param3, double param5, double param7, double param9) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/j8.b J
      // 03: ldc2_w 62611492064806
      // 06: lxor
      // 07: lstore 11
      // 09: lload 11
      // 0b: dup2
      // 0c: ldc2_w 113087637908874
      // 0f: lxor
      // 10: lstore 13
      // 12: pop2
      // 13: aload 2
      // 14: aload 0
      // 15: getfield a/j8.F [D
      // 18: ldc2_w 5612259572910506719
      // 1b: lload 11
      // 1d: invokedynamic ñ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/j8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22: ldc2_w 5612145979579230480
      // 25: lload 11
      // 27: invokedynamic Q (JJ)[Ljava/lang/String; bsm=a/j8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c: aload 0
      // 2d: aload 1
      // 2e: dload 3
      // 2f: lload 13
      // 31: dload 5
      // 33: dload 7
      // 35: dload 9
      // 37: bipush 6
      // 39: anewarray 4
      // 3c: dup_x2
      // 3d: dup_x2
      // 3e: pop
      // 3f: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 42: bipush 5
      // 43: swap
      // 44: aastore
      // 45: dup_x2
      // 46: dup_x2
      // 47: pop
      // 48: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 4b: bipush 4
      // 4c: swap
      // 4d: aastore
      // 4e: dup_x2
      // 4f: dup_x2
      // 50: pop
      // 51: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 54: bipush 3
      // 55: swap
      // 56: aastore
      // 57: dup_x2
      // 58: dup_x2
      // 59: pop
      // 5a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 5d: bipush 2
      // 5e: swap
      // 5f: aastore
      // 60: dup_x2
      // 61: dup_x2
      // 62: pop
      // 63: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 66: bipush 1
      // 67: swap
      // 68: aastore
      // 69: dup_x1
      // 6a: swap
      // 6b: bipush 0
      // 6c: swap
      // 6d: aastore
      // 6e: ldc2_w 5615021245579749810
      // 71: lload 11
      // 73: invokedynamic ñ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/j8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 78: astore 15
      // 7a: aload 0
      // 7b: getfield a/j8.S [D
      // 7e: bipush 0
      // 7f: daload
      // 80: invokestatic java/lang/Double.isInfinite (D)Z
      // 83: aload 15
      // 85: ifnull d8
      // 88: ifne d7
      // 8b: goto 99
      // 8e: ldc2_w 5615677115633957589
      // 91: lload 11
      // 93: invokedynamic Q (Ljava/lang/Object;JJ)La/Pl; bsm=a/j8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 98: athrow
      // 99: aload 0
      // 9a: getfield a/j8.F [D
      // 9d: aload 0
      // 9e: getfield a/j8.S [D
      // a1: bipush 2
      // a2: daload
      // a3: aload 0
      // a4: getfield a/j8.S [D
      // a7: bipush 3
      // a8: daload
      // a9: ldc2_w 5615430713664587025
      // ac: lload 11
      // ae: invokedynamic Q (Ljava/lang/Object;DDJJ)Z bsm=a/j8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b3: aload 15
      // b5: ifnull d8
      // b8: goto c6
      // bb: ldc2_w 5615677115633957589
      // be: lload 11
      // c0: invokedynamic Q (Ljava/lang/Object;JJ)La/Pl; bsm=a/j8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c5: athrow
      // c6: ifeq db
      // c9: goto d7
      // cc: ldc2_w 5615677115633957589
      // cf: lload 11
      // d1: invokedynamic Q (Ljava/lang/Object;JJ)La/Pl; bsm=a/j8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d6: athrow
      // d7: bipush 1
      // d8: goto dc
      // db: bipush 0
      // dc: ireturn
      // try (72 -> 80): 81 a/Pl
      // try (79 -> 100): 101 a/Pl
      // try (85 -> 106): 107 a/Pl
   }

   public void E() {
      Arrays.fill(this.J, Double.POSITIVE_INFINITY);
   }

   public void G(zy param1, double[] param2, double[] param3, CFO param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/j8.b J
      // 003: ldc2_w 58342812958957
      // 006: lxor
      // 007: lstore 5
      // 009: lload 5
      // 00b: dup2
      // 00c: ldc2_w 117804064203585
      // 00f: lxor
      // 010: lstore 7
      // 012: pop2
      // 013: ldc2_w 4839492692632070107
      // 016: lload 5
      // 018: invokedynamic Q (JJ)[Ljava/lang/String; bsm=a/j8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01d: aload 4
      // 01f: aload 0
      // 020: getfield a/j8.j [D
      // 023: ldc2_w 4839625389976833044
      // 026: lload 5
      // 028: invokedynamic ñ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/j8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02d: astore 9
      // 02f: bipush 0
      // 030: istore 10
      // 032: iload 10
      // 034: aload 0
      // 035: getfield a/j8.a La/iO;
      // 038: ldc2_w 4839374847761416572
      // 03b: lload 5
      // 03d: invokedynamic ñ (Ljava/lang/Object;JJ)I bsm=a/j8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 042: if_icmpge 183
      // 045: aload 0
      // 046: aload 1
      // 047: aload 0
      // 048: getfield a/j8.a La/iO;
      // 04b: iload 10
      // 04d: ldc2_w 4838396851804641732
      // 050: lload 5
      // 052: invokedynamic ñ (Ljava/lang/Object;IJJ)D bsm=a/j8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 057: aload 0
      // 058: getfield a/j8.a La/iO;
      // 05b: iload 10
      // 05d: ldc2_w 4838873506347487297
      // 060: lload 5
      // 062: invokedynamic ñ (Ljava/lang/Object;IJJ)D bsm=a/j8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 067: lload 7
      // 069: dup2_x2
      // 06a: pop2
      // 06b: aload 2
      // 06c: iload 10
      // 06e: daload
      // 06f: aload 3
      // 070: iload 10
      // 072: daload
      // 073: bipush 6
      // 075: anewarray 4
      // 078: dup_x2
      // 079: dup_x2
      // 07a: pop
      // 07b: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 07e: bipush 5
      // 07f: swap
      // 080: aastore
      // 081: dup_x2
      // 082: dup_x2
      // 083: pop
      // 084: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 087: bipush 4
      // 088: swap
      // 089: aastore
      // 08a: dup_x2
      // 08b: dup_x2
      // 08c: pop
      // 08d: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 090: bipush 3
      // 091: swap
      // 092: aastore
      // 093: dup_x2
      // 094: dup_x2
      // 095: pop
      // 096: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 099: bipush 2
      // 09a: swap
      // 09b: aastore
      // 09c: dup_x2
      // 09d: dup_x2
      // 09e: pop
      // 09f: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0a2: bipush 1
      // 0a3: swap
      // 0a4: aastore
      // 0a5: dup_x1
      // 0a6: swap
      // 0a7: bipush 0
      // 0a8: swap
      // 0a9: aastore
      // 0aa: ldc2_w 4839009964189509497
      // 0ad: lload 5
      // 0af: invokedynamic ñ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/j8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b4: aload 0
      // 0b5: getfield a/j8.J [D
      // 0b8: iload 10
      // 0ba: aload 0
      // 0bb: getfield a/j8.S [D
      // 0be: bipush 0
      // 0bf: daload
      // 0c0: dastore
      // 0c1: aload 0
      // 0c2: aload 9
      // 0c4: ifnull 102
      // 0c7: getfield a/j8.S [D
      // 0ca: bipush 0
      // 0cb: daload
      // 0cc: invokestatic java/lang/Double.isInfinite (D)Z
      // 0cf: ifeq 0f3
      // 0d2: goto 0e0
      // 0d5: ldc2_w 4838530021586695198
      // 0d8: lload 5
      // 0da: invokedynamic Q (Ljava/lang/Object;JJ)La/Pl; bsm=a/j8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0df: athrow
      // 0e0: aload 9
      // 0e2: ifnonnull 17b
      // 0e5: goto 0f3
      // 0e8: ldc2_w 4838530021586695198
      // 0eb: lload 5
      // 0ed: invokedynamic Q (Ljava/lang/Object;JJ)La/Pl; bsm=a/j8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f2: athrow
      // 0f3: aload 0
      // 0f4: goto 102
      // 0f7: ldc2_w 4838530021586695198
      // 0fa: lload 5
      // 0fc: invokedynamic Q (Ljava/lang/Object;JJ)La/Pl; bsm=a/j8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 101: athrow
      // 102: getfield a/j8.S [D
      // 105: bipush 2
      // 106: daload
      // 107: dstore 11
      // 109: aload 0
      // 10a: getfield a/j8.a La/iO;
      // 10d: iload 10
      // 10f: aload 0
      // 110: getfield a/j8.S [D
      // 113: bipush 3
      // 114: daload
      // 115: ldc2_w 4838606817988961996
      // 118: lload 5
      // 11a: invokedynamic ñ (Ljava/lang/Object;IDJJ)D bsm=a/j8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11f: dstore 13
      // 121: aload 0
      // 122: getfield a/j8.R [D
      // 125: iload 10
      // 127: dload 11
      // 129: dastore
      // 12a: aload 0
      // 12b: getfield a/j8.w [D
      // 12e: iload 10
      // 130: dload 13
      // 132: dastore
      // 133: aload 0
      // 134: getfield a/j8.f [D
      // 137: iload 10
      // 139: aload 0
      // 13a: getfield a/j8.j [D
      // 13d: dload 11
      // 13f: dload 13
      // 141: ldc2_w 4838956468149936310
      // 144: lload 5
      // 146: invokedynamic Q (Ljava/lang/Object;DDJJ)D bsm=a/j8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14b: dastore
      // 14c: aload 0
      // 14d: getfield a/j8.Z [D
      // 150: iload 10
      // 152: aload 0
      // 153: getfield a/j8.j [D
      // 156: dload 11
      // 158: dload 13
      // 15a: ldc2_w 4839550493603531879
      // 15d: lload 5
      // 15f: invokedynamic Q (Ljava/lang/Object;DDJJ)D bsm=a/j8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 164: dastore
      // 165: aload 0
      // 166: getfield a/j8.a La/iO;
      // 169: iload 10
      // 16b: aload 0
      // 16c: getfield a/j8.S [D
      // 16f: bipush 1
      // 170: daload
      // 171: ldc2_w 4839272439004751290
      // 174: lload 5
      // 176: invokedynamic ñ (Ljava/lang/Object;IDJJ)V bsm=a/j8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17b: iinc 10 1
      // 17e: aload 9
      // 180: ifnonnull 032
      // 183: return
      // try (29 -> 113): 114 a/Pl
      // try (108 -> 120): 121 a/Pl
      // try (118 -> 126): 127 a/Pl
   }

   public void y(zy var1, long var2) {
      long var4 = b ^ 103594260435870L;
      this.M = var1;
      b<"ñ">(this.a, 1177118284750754834L, var4);
      this.p = var2;
   }

   @Override
   public boolean l(long param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/j8.b J
      // 003: ldc2_w 114198537895821
      // 006: lxor
      // 007: lstore 3
      // 008: lload 1
      // 009: aload 0
      // 00a: getfield a/j8.p J
      // 00d: lsub
      // 00e: l2d
      // 00f: ldc2_w 1.0E9
      // 012: ddiv
      // 013: dstore 6
      // 015: aload 0
      // 016: getfield a/j8.M La/zy;
      // 019: dload 6
      // 01b: aload 0
      // 01c: getfield a/j8.H [D
      // 01f: ldc2_w -267549042064232269
      // 022: lload 3
      // 023: invokedynamic ñ (Ljava/lang/Object;DLjava/lang/Object;JJ)V bsm=a/j8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 028: ldc2_w -267675944712251205
      // 02b: lload 3
      // 02c: invokedynamic Q (JJ)[Ljava/lang/String; bsm=a/j8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 031: aload 0
      // 032: getfield a/j8.H [D
      // 035: bipush 0
      // 036: daload
      // 037: dstore 8
      // 039: astore 5
      // 03b: aload 0
      // 03c: getfield a/j8.H [D
      // 03f: bipush 1
      // 040: daload
      // 041: dstore 10
      // 043: bipush 1
      // 044: istore 12
      // 046: bipush 0
      // 047: istore 13
      // 049: iload 13
      // 04b: aload 0
      // 04c: getfield a/j8.a La/iO;
      // 04f: ldc2_w -267758450066637284
      // 052: lload 3
      // 053: invokedynamic ñ (Ljava/lang/Object;JJ)I bsm=a/j8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 058: if_icmpge 1e5
      // 05b: aload 0
      // 05c: getfield a/j8.J [D
      // 05f: iload 13
      // 061: daload
      // 062: dstore 14
      // 064: aload 5
      // 066: ifnull 164
      // 069: dload 6
      // 06b: dload 14
      // 06d: dcmpg
      // 06e: aload 5
      // 070: ifnull 1e7
      // 073: goto 080
      // 076: ldc2_w -268602202362197122
      // 079: lload 3
      // 07a: invokedynamic Q (Ljava/lang/Object;JJ)La/Pl; bsm=a/j8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07f: athrow
      // 080: ifge 14e
      // 083: goto 090
      // 086: ldc2_w -268602202362197122
      // 089: lload 3
      // 08a: invokedynamic Q (Ljava/lang/Object;JJ)La/Pl; bsm=a/j8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08f: athrow
      // 090: aload 0
      // 091: getfield a/j8.a La/iO;
      // 094: iload 13
      // 096: ldc2_w -268119199857463519
      // 099: lload 3
      // 09a: invokedynamic ñ (Ljava/lang/Object;IJJ)D bsm=a/j8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09f: dload 8
      // 0a1: dmul
      // 0a2: dstore 16
      // 0a4: aload 0
      // 0a5: getfield a/j8.a La/iO;
      // 0a8: iload 13
      // 0aa: aload 0
      // 0ab: getfield a/j8.a La/iO;
      // 0ae: iload 13
      // 0b0: ldc2_w -268770539286059356
      // 0b3: lload 3
      // 0b4: invokedynamic ñ (Ljava/lang/Object;IJJ)D bsm=a/j8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b9: aload 0
      // 0ba: getfield a/j8.a La/iO;
      // 0bd: iload 13
      // 0bf: ldc2_w -268119199857463519
      // 0c2: lload 3
      // 0c3: invokedynamic ñ (Ljava/lang/Object;IJJ)D bsm=a/j8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c8: dload 10
      // 0ca: dmul
      // 0cb: dadd
      // 0cc: dload 16
      // 0ce: ldc2_w -268477718223217024
      // 0d1: lload 3
      // 0d2: invokedynamic ñ (Ljava/lang/Object;IDDJJ)V bsm=a/j8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d7: iload 12
      // 0d9: dload 16
      // 0db: invokestatic java/lang/Math.abs (D)D
      // 0de: aload 0
      // 0df: getfield a/j8.a La/iO;
      // 0e2: iload 13
      // 0e4: aload 0
      // 0e5: getfield a/j8.M La/zy;
      // 0e8: ldc2_w -267324400246064605
      // 0eb: lload 3
      // 0ec: invokedynamic ñ (Ljava/lang/Object;JJ)D bsm=a/j8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f1: ldc2_w -268570553692105789
      // 0f4: lload 3
      // 0f5: invokedynamic ñ (Ljava/lang/Object;IDJJ)D bsm=a/j8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fa: dcmpg
      // 0fb: aload 5
      // 0fd: ifnull 111
      // 100: ifgt 114
      // 103: goto 110
      // 106: ldc2_w -268602202362197122
      // 109: lload 3
      // 10a: invokedynamic Q (Ljava/lang/Object;JJ)La/Pl; bsm=a/j8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10f: athrow
      // 110: bipush 1
      // 111: goto 115
      // 114: bipush 0
      // 115: iand
      // 116: istore 12
      // 118: aload 5
      // 11a: ifnonnull 1dd
      // 11d: ldc2_w -267859563757883627
      // 120: lload 3
      // 121: invokedynamic Q (JJ)Z bsm=a/j8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 126: ifeq 144
      // 129: goto 136
      // 12c: ldc2_w -268602202362197122
      // 12f: lload 3
      // 130: invokedynamic Q (Ljava/lang/Object;JJ)La/Pl; bsm=a/j8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 135: athrow
      // 136: bipush 0
      // 137: goto 145
      // 13a: ldc2_w -268602202362197122
      // 13d: lload 3
      // 13e: invokedynamic Q (Ljava/lang/Object;JJ)La/Pl; bsm=a/j8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 143: athrow
      // 144: bipush 1
      // 145: ldc2_w -267241699126364694
      // 148: lload 3
      // 149: invokedynamic Q (ZJJ)V bsm=a/j8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14e: aload 0
      // 14f: getfield a/j8.j [D
      // 152: dload 6
      // 154: dload 14
      // 156: dsub
      // 157: aload 0
      // 158: getfield a/j8.L [D
      // 15b: ldc2_w -268078841472689398
      // 15e: lload 3
      // 15f: invokedynamic Q (Ljava/lang/Object;DLjava/lang/Object;JJ)V bsm=a/j8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 164: aload 0
      // 165: getfield a/j8.L [D
      // 168: bipush 0
      // 169: daload
      // 16a: dstore 16
      // 16c: aload 0
      // 16d: getfield a/j8.L [D
      // 170: bipush 1
      // 171: daload
      // 172: dstore 18
      // 174: aload 0
      // 175: getfield a/j8.R [D
      // 178: iload 13
      // 17a: daload
      // 17b: dload 16
      // 17d: dmul
      // 17e: aload 0
      // 17f: getfield a/j8.f [D
      // 182: iload 13
      // 184: daload
      // 185: dload 18
      // 187: dmul
      // 188: dadd
      // 189: dstore 20
      // 18b: aload 0
      // 18c: getfield a/j8.w [D
      // 18f: iload 13
      // 191: daload
      // 192: dload 16
      // 194: dmul
      // 195: aload 0
      // 196: getfield a/j8.Z [D
      // 199: iload 13
      // 19b: daload
      // 19c: dload 18
      // 19e: dmul
      // 19f: dsub
      // 1a0: dstore 22
      // 1a2: aload 0
      // 1a3: getfield a/j8.a La/iO;
      // 1a6: iload 13
      // 1a8: aload 0
      // 1a9: getfield a/j8.a La/iO;
      // 1ac: iload 13
      // 1ae: ldc2_w -268376395298251209
      // 1b1: lload 3
      // 1b2: invokedynamic ñ (Ljava/lang/Object;IJJ)D bsm=a/j8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b7: dload 20
      // 1b9: dadd
      // 1ba: dload 22
      // 1bc: ldc2_w -268477718223217024
      // 1bf: lload 3
      // 1c0: invokedynamic ñ (Ljava/lang/Object;IDDJJ)V bsm=a/j8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c5: iload 12
      // 1c7: aload 0
      // 1c8: getfield a/j8.a La/iO;
      // 1cb: iload 13
      // 1cd: dload 20
      // 1cf: dload 22
      // 1d1: ldc2_w -267900563740429856
      // 1d4: lload 3
      // 1d5: invokedynamic ñ (Ljava/lang/Object;IDDJJ)Z bsm=a/j8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1da: iand
      // 1db: istore 12
      // 1dd: iinc 13 1
      // 1e0: aload 5
      // 1e2: ifnonnull 049
      // 1e5: iload 12
      // 1e7: ireturn
      // try (50 -> 57): 58 a/Pl
      // try (52 -> 63): 64 a/Pl
      // try (77 -> 117): 118 a/Pl
      // try (127 -> 133): 134 a/Pl
      // try (129 -> 140): 140 a/Pl
   }

   private void n(Object[] param1) {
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
      // 00a: lstore 4
      // 00c: dup
      // 00d: bipush 0
      // 00e: aaload
      // 00f: checkcast a/zy
      // 012: astore 12
      // 014: dup
      // 015: bipush 1
      // 016: aaload
      // 017: checkcast java/lang/Double
      // 01a: invokevirtual java/lang/Double.doubleValue ()D
      // 01d: dstore 2
      // 01e: dup
      // 01f: bipush 3
      // 020: aaload
      // 021: checkcast java/lang/Double
      // 024: invokevirtual java/lang/Double.doubleValue ()D
      // 027: dstore 6
      // 029: dup
      // 02a: bipush 4
      // 02b: aaload
      // 02c: checkcast java/lang/Double
      // 02f: invokevirtual java/lang/Double.doubleValue ()D
      // 032: dstore 8
      // 034: dup
      // 035: bipush 5
      // 036: aaload
      // 037: checkcast java/lang/Double
      // 03a: invokevirtual java/lang/Double.doubleValue ()D
      // 03d: dstore 10
      // 03f: pop
      // 040: getstatic a/j8.b J
      // 043: lload 4
      // 045: lxor
      // 046: lstore 4
      // 048: ldc2_w 2569959246449837912
      // 04b: lload 4
      // 04d: invokedynamic Q (JJ)[Ljava/lang/String; bsm=a/j8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 052: astore 13
      // 054: dload 2
      // 055: dload 8
      // 057: aload 13
      // 059: ifnull 0c1
      // 05c: dcmpg
      // 05d: iflt 09d
      // 060: goto 06e
      // 063: ldc2_w 2568997701271000221
      // 066: lload 4
      // 068: invokedynamic Q (Ljava/lang/Object;JJ)La/Pl; bsm=a/j8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06d: athrow
      // 06e: dload 2
      // 06f: lconst_0
      // 070: lload 4
      // 072: lcmp
      // 073: ifgt 100
      // 076: aload 13
      // 078: ifnull 100
      // 07b: goto 089
      // 07e: ldc2_w 2568997701271000221
      // 081: lload 4
      // 083: invokedynamic Q (Ljava/lang/Object;JJ)La/Pl; bsm=a/j8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 088: athrow
      // 089: dload 10
      // 08b: dcmpl
      // 08c: ifle 0fe
      // 08f: goto 09d
      // 092: ldc2_w 2568997701271000221
      // 095: lload 4
      // 097: invokedynamic Q (Ljava/lang/Object;JJ)La/Pl; bsm=a/j8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09c: athrow
      // 09d: dload 2
      // 09e: aload 13
      // 0a0: ifnull 0d5
      // 0a3: goto 0b1
      // 0a6: ldc2_w 2568997701271000221
      // 0a9: lload 4
      // 0ab: invokedynamic Q (Ljava/lang/Object;JJ)La/Pl; bsm=a/j8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b0: athrow
      // 0b1: dload 8
      // 0b3: goto 0c1
      // 0b6: ldc2_w 2568997701271000221
      // 0b9: lload 4
      // 0bb: invokedynamic Q (Ljava/lang/Object;JJ)La/Pl; bsm=a/j8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c0: athrow
      // 0c1: dcmpg
      // 0c2: ifge 0d8
      // 0c5: dload 8
      // 0c7: goto 0d5
      // 0ca: ldc2_w 2568997701271000221
      // 0cd: lload 4
      // 0cf: invokedynamic Q (Ljava/lang/Object;JJ)La/Pl; bsm=a/j8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d4: athrow
      // 0d5: goto 0da
      // 0d8: dload 10
      // 0da: dstore 14
      // 0dc: aload 0
      // 0dd: getfield a/j8.S [D
      // 0e0: bipush 0
      // 0e1: dconst_0
      // 0e2: dastore
      // 0e3: aload 0
      // 0e4: getfield a/j8.S [D
      // 0e7: bipush 1
      // 0e8: dload 14
      // 0ea: dastore
      // 0eb: aload 0
      // 0ec: getfield a/j8.S [D
      // 0ef: bipush 2
      // 0f0: dload 2
      // 0f1: dload 14
      // 0f3: dsub
      // 0f4: dastore
      // 0f5: aload 0
      // 0f6: getfield a/j8.S [D
      // 0f9: bipush 3
      // 0fa: dload 6
      // 0fc: dastore
      // 0fd: return
      // 0fe: dload 6
      // 100: aload 13
      // 102: ifnull 128
      // 105: dconst_0
      // 106: dcmpg
      // 107: ifge 12b
      // 10a: goto 118
      // 10d: ldc2_w 2568997701271000221
      // 110: lload 4
      // 112: invokedynamic Q (Ljava/lang/Object;JJ)La/Pl; bsm=a/j8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 117: athrow
      // 118: dload 8
      // 11a: goto 128
      // 11d: ldc2_w 2568997701271000221
      // 120: lload 4
      // 122: invokedynamic Q (Ljava/lang/Object;JJ)La/Pl; bsm=a/j8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 127: athrow
      // 128: goto 12d
      // 12b: dload 10
      // 12d: dstore 14
      // 12f: aload 0
      // 130: getfield a/j8.S [D
      // 133: bipush 0
      // 134: dload 6
      // 136: lload 4
      // 138: lconst_0
      // 139: lcmp
      // 13a: iflt 167
      // 13d: aload 13
      // 13f: ifnull 167
      // 142: dconst_0
      // 143: dcmpl
      // 144: ifne 166
      // 147: goto 155
      // 14a: ldc2_w 2568997701271000221
      // 14d: lload 4
      // 14f: invokedynamic Q (Ljava/lang/Object;JJ)La/Pl; bsm=a/j8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 154: athrow
      // 155: ldc2_w Infinity
      // 158: goto 1a3
      // 15b: ldc2_w 2568997701271000221
      // 15e: lload 4
      // 160: invokedynamic Q (Ljava/lang/Object;JJ)La/Pl; bsm=a/j8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 165: athrow
      // 166: dload 2
      // 167: aload 13
      // 169: ifnull 18f
      // 16c: dload 14
      // 16e: dcmpl
      // 16f: ifne 192
      // 172: goto 180
      // 175: ldc2_w 2568997701271000221
      // 178: lload 4
      // 17a: invokedynamic Q (Ljava/lang/Object;JJ)La/Pl; bsm=a/j8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17f: athrow
      // 180: dconst_0
      // 181: goto 18f
      // 184: ldc2_w 2568997701271000221
      // 187: lload 4
      // 189: invokedynamic Q (Ljava/lang/Object;JJ)La/Pl; bsm=a/j8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18e: athrow
      // 18f: goto 1a3
      // 192: aload 12
      // 194: dload 2
      // 195: dload 6
      // 197: dload 14
      // 199: ldc2_w 2569752694241915978
      // 19c: lload 4
      // 19e: invokedynamic ñ (Ljava/lang/Object;DDDJJ)D bsm=a/j8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a3: dastore
      // 1a4: aload 0
      // 1a5: getfield a/j8.S [D
      // 1a8: bipush 1
      // 1a9: dload 14
      // 1ab: dastore
      // 1ac: aload 0
      // 1ad: getfield a/j8.S [D
      // 1b0: bipush 2
      // 1b1: dconst_0
      // 1b2: dastore
      // 1b3: aload 0
      // 1b4: getfield a/j8.S [D
      // 1b7: bipush 3
      // 1b8: dload 6
      // 1ba: aload 12
      // 1bc: ldc2_w 2569611089101989312
      // 1bf: lload 4
      // 1c1: invokedynamic ñ (Ljava/lang/Object;JJ)D bsm=a/j8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c6: dload 14
      // 1c8: dload 2
      // 1c9: dsub
      // 1ca: dmul
      // 1cb: dsub
      // 1cc: dastore
      // 1cd: return
      // try (45 -> 51): 52 a/Pl
      // try (49 -> 63): 64 a/Pl
      // try (56 -> 71): 72 a/Pl
      // try (68 -> 79): 80 a/Pl
      // try (76 -> 85): 86 a/Pl
      // try (90 -> 93): 94 a/Pl
      // try (125 -> 130): 131 a/Pl
      // try (127 -> 136): 137 a/Pl
      // try (144 -> 157): 158 a/Pl
      // try (154 -> 164): 164 a/Pl
      // try (169 -> 174): 175 a/Pl
      // try (171 -> 180): 181 a/Pl
   }

   static {
      a();
      long var0 = b ^ 82777771987947L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[5];
      int var5 = 0;
      String var6 = "\u0087Í§\u0084\u0002\u0086÷þI\u0088L7þáü÷KM\u008fºÆ¹óù";
      int var7 = "\u0087Í§\u0084\u0002\u0086÷þI\u0088L7þáü÷KM\u008fºÆ¹óù".length();
      byte var4 = 0;

      label23:
      while (true) {
         int var10001 = var4;
         var4 += 8;
         byte[] var9 = var6.substring(var10001, var4).getBytes("ISO-8859-1");
         long[] var14 = var8;
         var10001 = var5++;
         long var17 = (var9[0] & 255L) << 56
            | (var9[1] & 255L) << 48
            | (var9[2] & 255L) << 40
            | (var9[3] & 255L) << 32
            | (var9[4] & 255L) << 24
            | (var9[5] & 255L) << 16
            | (var9[6] & 255L) << 8
            | var9[7] & 255L;
         byte var19 = -1;

         while (true) {
            long var10 = var17;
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
            long var21 = (var12[0] & 255L) << 56
               | (var12[1] & 255L) << 48
               | (var12[2] & 255L) << 40
               | (var12[3] & 255L) << 32
               | (var12[4] & 255L) << 24
               | (var12[5] & 255L) << 16
               | (var12[6] & 255L) << 8
               | var12[7] & 255L;
            switch (var19) {
               case 0:
                  var14[var10001] = var21;
                  if (var4 >= var7) {
                     c = var8;
                     d = new ConcurrentHashMap();
                     z = a<"u">(4777, var0 ^ 4963197902684339232L);
                     A = a<"u">(11787, var0 ^ 2934094900598571143L);
                     e = a<"u">(24407, var0 ^ 4696979643717710300L);
                     K = a<"u">(5432, var0 ^ 6532654907749284786L);
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var21;
                  if (var4 < var7) {
                     continue label23;
                  }

                  var6 = "ì\u008e\u0006?ë9ýó_\u008aZ1£\nG{";
                  var7 = "ì\u008e\u0006?ë9ýó_\u008aZ1£\nG{".length();
                  var4 = 0;
            }

            byte var16 = var4;
            var4 += 8;
            var9 = var6.substring(var16, var4).getBytes("ISO-8859-1");
            var14 = var8;
            var10001 = var5++;
            var17 = (var9[0] & 255L) << 56
               | (var9[1] & 255L) << 48
               | (var9[2] & 255L) << 40
               | (var9[3] & 255L) << 32
               | (var9[4] & 255L) << 24
               | (var9[5] & 255L) << 16
               | (var9[6] & 255L) << 8
               | var9[7] & 255L;
            var19 = 0;
         }
      }
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 32417;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = d.get(var14);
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
      long var5 = c[var3];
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
         throw new RuntimeException("a/j8", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = d.putIfAbsent(var14, var17);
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
         throw new RuntimeException("a/j8" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (k[var4] != null) {
         return var4;
      }

      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 19;
         case 1 -> 38;
         case 2 -> 57;
         case 3 -> 31;
         case 4 -> 48;
         case 5 -> 12;
         case 6 -> 61;
         case 7 -> 15;
         case 8 -> 11;
         case 9 -> 18;
         case 10 -> 13;
         case 11 -> 3;
         case 12 -> 10;
         case 13 -> 35;
         case 14 -> 23;
         case 15 -> 30;
         case 16 -> 46;
         case 17 -> 32;
         case 18 -> 27;
         case 19 -> 21;
         case 20 -> 28;
         case 21 -> 4;
         case 22 -> 5;
         case 23 -> 14;
         case 24 -> 42;
         case 25 -> 37;
         case 26 -> 47;
         case 27 -> 62;
         case 28 -> 41;
         case 29 -> 50;
         case 30 -> 43;
         case 31 -> 49;
         case 32 -> 40;
         case 33 -> 60;
         case 34 -> 2;
         case 35 -> 36;
         case 36 -> 52;
         case 37 -> 8;
         case 38 -> 33;
         case 39 -> 6;
         case 40 -> 25;
         case 41 -> 26;
         case 42 -> 22;
         case 43 -> 54;
         case 44 -> 63;
         case 45 -> 59;
         case 46 -> 51;
         case 47 -> 29;
         case 48 -> 0;
         case 49 -> 58;
         case 50 -> 16;
         case 51 -> 20;
         case 52 -> 39;
         case 53 -> 34;
         case 54 -> 9;
         case 55 -> 24;
         case 56 -> 55;
         case 57 -> 53;
         case 58 -> 7;
         case 59 -> 45;
         case 60 -> 56;
         case 61 -> 1;
         case 62 -> 44;
         default -> 17;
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
      i[0] = "nc)!";
      i[1] = double.class;
      k[1] = "java/lang/Double";
      i[2] = "\u0002F\u0017\u0013";
      i[3] = boolean.class;
      k[3] = "java/lang/Boolean";
      i[4] = void.class;
      k[4] = "java/lang/Void";
      i[5] = "`z9\u001d";
      i[6] = "ws_\u0000Zx\u0002ST\u000fK7\u007fKG\bB~\u0017";
      i[7] = "^\u0018";
      i[8] = "'?L4";
      i[9] = int.class;
      k[9] = "java/lang/Integer";
      i[10] = "J8\u001c\u0018\u000b";
      i[11] = "Q=";
      i[12] = "pn";
      i[13] = "\"O\b\u0015";
      i[14] = "uk\"9";
      i[15] = "S#";
      i[16] = "L`\\C~P9@WLo\u001fXN\\GkE,";
      i[17] = "\u0016E";
      i[18] = "\u0013`";
      i[19] = "\u0015\u0004";
      i[20] = "}}F>oSvrWq\u000e]}yS+";
      i[21] = "\u007fYLS\u0017(d\u001b\\5\u001fYg_\fQ\u001abmXE5";
      i[22] = "\u0012l\t*;p\u0013i\u0002<\u0005o+7]owjB2K98\u0017\u0010cT/ak\u0012kRo\u0005";
      i[23] = "{\u001aN1\u0013U`X^W\r$c\u001c\u000e3\u001e\u001fi\u001bGW\u0007\u001a FTl\r\u001di\"MiD@z\u0019Gn\r$c\u001c\u000e3\u001e\u001fi\u001bGW";
      i[24] = "%\u00192W%W~\u0006bQ\u0018_\u001e\\lWhV/\roJj3";
      i[25] = "mzYP\u00013v8I6\nBu|\u0019R\fy\u007f{P6\u0003%w3_Q\u000brj9 \r\u0001/w&\\\u000f\t)7B";
      i[26] = "\u0006YV-\u0013}^UItbU9\tLn\u0013p^\u0001\u001bs\u0019\u000f\u0002\u000bFn\u0006s\u0000\u0003@.b";
      i[27] = "\t\u0018f`\u0005\\Q\u0014y9tS6H|#\u0005QQ@+>\u000f.L\u001a\"?\u0017\u0015F\u001dk[\u000e\u0010\u000f@x`\u0004\u0017F$aeMJU\u001fkb\u0004.";
      i[28] = "8G\u007f;\u00178<\u001dslpx\u0005\u001co-@4{\u001fql\f\u0004\u007f\u001c(1\u0013?u\u001baU\n:<Frn\u0000=u\"+1HvxK.'\u001e9\u0005";
      i[29] = "by<:<Qc|7,\u0002V[\"h\u007fpK2'~)?6";
      i[30] = "\u0018j<~&,\u001c00)A|%1,hq [22)=\u0010";
      i[31] = "+0u\u000fIZ/jyX.\b\u0016ke\u0019\u001eVhh{XRflk\"\u0005M]flka\u0015\b{-\u007f\u001d\u0017\u0000}m\u001b";
      i[32] = "X;9{Du\u00007&\"5cgk#8Dx\u0000ct%N\u0007\u001d9}$V<\u0017>4@O9^c'{E>\u0017\u0007>~\fc\u0004<4yE\u0007";
      i[33] = "\u000fJmJ\u001a\t\u000b\u0010a\u001d}G2\u0011}\\M\u0005L\u0012c\u001d\u00015H\u0011:@\u001e\u000eB\u0016s$";
      i[34] = "k@\u0001HT^3L\u001e\u0011%mT\u0010\u001b\u000bTS3\u0018L\u0016^,.BE\u0017F\u0017$E\fsIK,\r\u0003\u0014A\u001c1\u0007|HKA,\u0018\u0000JCGl|";
      i[35] = "Umr|po\u001cl<y@8dc8}~d\u0007r|%/^_gn`$\"]oh @";
      i[36] = "?\u0003TLUp;YX\u001b2\f\u0002XDZ\u0002||[Z\u001bNLxX\u0003FQwr_J\"Hr;\u0002Y\u0019Burf\u0001L_4f\u001a\u0003DYt\u0002";
      i[37] = "%!4\u007fM\u000e!{8(*\\\u0018z$i\u001a\u0002fy:(V2bzcuI\th}*\u0011P\f! 9*Z\u000bhD";
      i[38] = "X\"OJg\b\\xC\u001d\u0000pey_\\0\u0004\u001bzA\u001d|4\u001fy\u0018@c\u000f\u0015~Q$";
      i[39] = "YZ\tdgz]\u0000\u00053\u0000?d\u0004\tgx\"\u0018\u0006\u0001a8F";
      i[40] = "`t\u0011\b]\\d.\u001d_:\u000f]/\u0001\u001e\nP#,\u001f_F`'/F\u0002Y[-(\u000ff";
      i[41] = "j-45t\u000b2!+l\u0005\u0003U}.vt\u00062uyk~y//pjfB%(9\u000e\u007fGlu*5u@%\u0011sj=\u000b(xv|kDU";
      i[42] = "x-Bo\u000bO1,\fj;\u0017I \u000bd\u0007@#5\\pB~ q\\7\u0005\u00145&Hr;";
      i[43] = "L+tNR^Hqx\u00195>qpdX\u0005R\u000fsz\u0019Ib\u000bp#DVY\u0001wj O\\H*y\u001bE[\u0001N";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = i[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(k[var4], false, j8.class.getClassLoader());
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
            var12 = b(1448378539731409L, 0L);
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
            i[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(1448378539731409L, 0L);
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
            var23 = b(1448378539731409L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'z' && var8 != 239 && var8 != 245 && var8 != 'a') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)i[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 241) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'Q') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)i[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'z') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 239) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 245) {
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
         throw new RuntimeException("a/j8" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
