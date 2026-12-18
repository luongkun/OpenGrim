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
import lombok.Generated;

public class UP extends xC {
   private final Aj E;
   private static final long a = odd.aC(MethodHandles.lookup().lookupClass());
   private static final long[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final Object[] f = new Object[7];
   private static final String[] g = new String[7];

   public UP() {
      long var1 = a ^ 54082890788094L;
      super(eu.B(a<"w">(26369, 8604464542731684969L ^ var1), false, zO.Z).Y(true));
      int[] var10004 = new int[a<"w">(10784, 1619333472202850628L ^ var1)];
      var10004[0] = a<"w">(5618, 2762934743932583556L ^ var1);
      var10004[1] = a<"w">(29353, 54720555313027547L ^ var1);
      var10004[2] = a<"w">(13663, 6131242014410710577L ^ var1);
      var10004[3] = a<"w">(15876, 2361047871505405294L ^ var1);
      var10004[4] = a<"w">(4062, 703442302511391929L ^ var1);
      var10004[5] = a<"w">(19044, 4184917464266760471L ^ var1);
      var10004[a<"w">(22232, 5233770804883750316L ^ var1)] = a<"w">(17766, 9153688396409662985L ^ var1);
      var10004[a<"w">(7577, 3053225601076901625L ^ var1)] = a<"w">(13663, 6131242014410710577L ^ var1);
      var10004[a<"w">(7195, 2643850085493847922L ^ var1)] = a<"w">(21052, 2982457147032107357L ^ var1);
      var10004[a<"w">(26357, 496235726579649924L ^ var1)] = a<"w">(4057, 3549395034074195118L ^ var1);
      var10004[a<"w">(22575, 5751245689069007689L ^ var1)] = a<"w">(15876, 2361047871505405294L ^ var1);
      var10004[a<"w">(27090, 483572705071415991L ^ var1)] = a<"w">(13663, 6131242014410710577L ^ var1);
      var10004[a<"w">(20853, 1519312649755130373L ^ var1)] = a<"w">(3196, 6047282462699333392L ^ var1);
      var10004[a<"w">(13691, 4019246626195021328L ^ var1)] = a<"w">(17766, 9153688396409662985L ^ var1);
      this.E = new Aj(this, N9.N(var10004)).g(yM::N);
   }

   @EventHandler
   public void W(YE param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/UP.a J
      // 03: ldc2_w 39209206925623
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 1930955723943396285
      // 0b: lload 2
      // 0c: invokedynamic Ï (JJ)[Ljava/lang/String; bsm=a/UP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 4
      // 13: aload 0
      // 14: invokevirtual a/UP.k ()Z
      // 17: ifne 25
      // 1a: return
      // 1b: ldc2_w 1931171230468392334
      // 1e: lload 2
      // 1f: invokedynamic Ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/UP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24: athrow
      // 25: invokestatic a/_P.q ()La/OM;
      // 28: invokevirtual a/OM.X ()La/h;
      // 2b: astore 5
      // 2d: aload 5
      // 2f: aload 4
      // 31: ifnonnull 66
      // 34: invokevirtual a/h.r ()Z
      // 37: ifeq 64
      // 3a: goto 47
      // 3d: ldc2_w 1931171230468392334
      // 40: lload 2
      // 41: invokedynamic Ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/UP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46: athrow
      // 47: invokestatic a/ia.N ()La/ia;
      // 4a: invokeinterface a/ia.i ()La/Ky; 1
      // 4f: getstatic a/M3.i La/M3;
      // 52: invokeinterface a/Ky.U (La/M3;)V 2
      // 57: goto 64
      // 5a: ldc2_w 1931171230468392334
      // 5d: lload 2
      // 5e: invokedynamic Ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/UP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 63: athrow
      // 64: aload 5
      // 66: invokevirtual a/h.c ()Z
      // 69: ifeq 89
      // 6c: invokestatic a/ia.N ()La/ia;
      // 6f: invokeinterface a/ia.i ()La/Ky; 1
      // 74: getstatic a/M3.x La/M3;
      // 77: invokeinterface a/Ky.U (La/M3;)V 2
      // 7c: goto 89
      // 7f: ldc2_w 1931171230468392334
      // 82: lload 2
      // 83: invokedynamic Ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/UP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 88: athrow
      // 89: return
      // try (8 -> 12): 12 a/Pl
      // try (19 -> 24): 25 a/Pl
      // try (22 -> 33): 34 a/Pl
      // try (39 -> 45): 46 a/Pl
   }

   @EventHandler
   public void u(Yp param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/UP.a J
      // 003: ldc2_w 104841272929690
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 9106664320542582544
      // 00b: lload 2
      // 00c: invokedynamic Ï (JJ)[Ljava/lang/String; bsm=a/UP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: astore 4
      // 013: aload 0
      // 014: aload 1
      // 015: invokevirtual a/Yp.L ()La/Pg;
      // 018: invokevirtual a/UP.C (La/Pg;)Z
      // 01b: dup
      // 01c: istore 13
      // 01e: aload 4
      // 020: ifnonnull 067
      // 023: ifeq 04a
      // 026: goto 033
      // 029: ldc2_w 9106730293217763619
      // 02c: lload 2
      // 02d: invokedynamic Ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/UP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 032: athrow
      // 033: iload 13
      // 035: sipush 5306
      // 038: ldc2_w 512639160864800444
      // 03b: lload 2
      // 03c: lxor
      // 03d: invokedynamic w (IJ)I bsm=a/UP.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 042: ixor
      // 043: istore 14
      // 045: aload 4
      // 047: ifnull 23a
      // 04a: iload 13
      // 04c: sipush 538
      // 04f: ldc2_w 7701778971890935837
      // 052: lload 2
      // 053: lxor
      // 054: invokedynamic w (IJ)I bsm=a/UP.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 059: ixor
      // 05a: goto 067
      // 05d: ldc2_w 9106730293217763619
      // 060: lload 2
      // 061: invokedynamic Ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/UP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 066: athrow
      // 067: istore 14
      // 069: aload 4
      // 06b: ifnull 23a
      // 06e: getstatic a/an.L La/mx;
      // 071: aload 4
      // 073: ifnonnull 0a8
      // 076: goto 083
      // 079: ldc2_w 9106730293217763619
      // 07c: lload 2
      // 07d: invokedynamic Ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/UP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 082: athrow
      // 083: invokeinterface a/mx.B ()La/z1; 1
      // 088: ifnull 17c
      // 08b: goto 098
      // 08e: ldc2_w 9106730293217763619
      // 091: lload 2
      // 092: invokedynamic Ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/UP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 097: athrow
      // 098: getstatic a/an.L La/mx;
      // 09b: goto 0a8
      // 09e: ldc2_w 9106730293217763619
      // 0a1: lload 2
      // 0a2: invokedynamic Ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/UP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a7: athrow
      // 0a8: invokeinterface a/mx.B ()La/z1; 1
      // 0ad: invokeinterface a/z1.w ()Z 1
      // 0b2: dup
      // 0b3: aload 4
      // 0b5: ifnonnull 0f0
      // 0b8: istore 13
      // 0ba: ifeq 0d4
      // 0bd: iload 13
      // 0bf: sipush 25510
      // 0c2: ldc2_w 2038485509166565815
      // 0c5: lload 2
      // 0c6: lxor
      // 0c7: invokedynamic w (IJ)I bsm=a/UP.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cc: ixor
      // 0cd: istore 14
      // 0cf: aload 4
      // 0d1: ifnull 23a
      // 0d4: iload 13
      // 0d6: sipush 2960
      // 0d9: ldc2_w 6921350428849627545
      // 0dc: lload 2
      // 0dd: lxor
      // 0de: invokedynamic w (IJ)I bsm=a/UP.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e3: goto 0f0
      // 0e6: ldc2_w 9106730293217763619
      // 0e9: lload 2
      // 0ea: invokedynamic Ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/UP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ef: athrow
      // 0f0: ixor
      // 0f1: istore 14
      // 0f3: aload 4
      // 0f5: ifnull 23a
      // 0f8: getstatic a/an.L La/mx;
      // 0fb: aload 4
      // 0fd: ifnonnull 147
      // 100: goto 10d
      // 103: ldc2_w 9106730293217763619
      // 106: lload 2
      // 107: invokedynamic Ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/UP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10c: athrow
      // 10d: invokeinterface a/mx.B ()La/z1; 1
      // 112: invokeinterface a/z1.Z ()La/M3; 1
      // 117: getstatic a/M3.i La/M3;
      // 11a: if_acmpne 144
      // 11d: goto 12a
      // 120: ldc2_w 9106730293217763619
      // 123: lload 2
      // 124: invokedynamic Ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/UP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 129: athrow
      // 12a: getstatic a/an.L La/mx;
      // 12d: invokeinterface a/mx.B ()La/z1; 1
      // 132: invokeinterface a/z1.U ()La/pl; 1
      // 137: goto 154
      // 13a: ldc2_w 9106730293217763619
      // 13d: lload 2
      // 13e: invokedynamic Ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/UP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 143: athrow
      // 144: getstatic a/an.L La/mx;
      // 147: invokeinterface a/mx.B ()La/z1; 1
      // 14c: invokeinterface a/z1.U ()La/pl; 1
      // 151: invokevirtual a/pl.d ()La/pl;
      // 154: astore 5
      // 156: aload 1
      // 157: aload 4
      // 159: ifnonnull 17d
      // 15c: invokevirtual a/Yp.w ()La/pl;
      // 15f: aload 5
      // 161: if_acmpne 17c
      // 164: goto 171
      // 167: ldc2_w 9106730293217763619
      // 16a: lload 2
      // 16b: invokedynamic Ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/UP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 170: athrow
      // 171: return
      // 172: ldc2_w 9106730293217763619
      // 175: lload 2
      // 176: invokedynamic Ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/UP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17b: athrow
      // 17c: aload 1
      // 17d: invokevirtual a/Yp.f ()La/CNB;
      // 180: astore 5
      // 182: aload 1
      // 183: invokevirtual a/Yp.d ()F
      // 186: fstore 6
      // 188: invokestatic a/_P.q ()La/OM;
      // 18b: fload 6
      // 18d: invokevirtual a/OM.b (F)La/tu;
      // 190: astore 7
      // 192: aload 1
      // 193: invokevirtual a/Yp.w ()La/pl;
      // 196: getstatic a/pl.n La/pl;
      // 199: if_acmpne 1aa
      // 19c: bipush 1
      // 19d: goto 1ab
      // 1a0: ldc2_w 9106730293217763619
      // 1a3: lload 2
      // 1a4: invokedynamic Ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/UP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a9: athrow
      // 1aa: bipush -1
      // 1ab: istore 8
      // 1ad: aload 7
      // 1af: invokevirtual a/tu.t ()F
      // 1b2: iload 8
      // 1b4: i2f
      // 1b5: fmul
      // 1b6: fstore 9
      // 1b8: aload 7
      // 1ba: invokevirtual a/tu.R ()F
      // 1bd: iload 8
      // 1bf: i2f
      // 1c0: fmul
      // 1c1: fstore 10
      // 1c3: aload 7
      // 1c5: invokevirtual a/tu.Q ()F
      // 1c8: iload 8
      // 1ca: i2f
      // 1cb: fmul
      // 1cc: fstore 11
      // 1ce: aload 7
      // 1d0: invokevirtual a/tu.c ()F
      // 1d3: iload 8
      // 1d5: i2f
      // 1d6: fmul
      // 1d7: fstore 12
      // 1d9: aload 5
      // 1db: fload 9
      // 1dd: aload 7
      // 1df: invokevirtual a/tu.T ()F
      // 1e2: aload 7
      // 1e4: invokevirtual a/tu.a ()F
      // 1e7: invokeinterface a/CNB.i (FFF)V 4
      // 1ec: aload 5
      // 1ee: fload 10
      // 1f0: aload 7
      // 1f2: invokevirtual a/tu.v ()F
      // 1f5: aload 7
      // 1f7: invokevirtual a/tu.V ()F
      // 1fa: invokeinterface a/CNB.i (FFF)V 4
      // 1ff: aload 5
      // 201: aload 7
      // 203: invokevirtual a/tu.u ()F
      // 206: f2d
      // 207: invokestatic java/lang/Math.toRadians (D)D
      // 20a: d2f
      // 20b: fload 11
      // 20d: f2d
      // 20e: invokestatic java/lang/Math.toRadians (D)D
      // 211: d2f
      // 212: fload 12
      // 214: f2d
      // 215: invokestatic java/lang/Math.toRadians (D)D
      // 218: d2f
      // 219: invokeinterface a/CNB.q (FFF)V 4
      // 21e: aload 5
      // 220: fload 9
      // 222: fneg
      // 223: aload 7
      // 225: invokevirtual a/tu.T ()F
      // 228: fneg
      // 229: aload 7
      // 22b: invokevirtual a/tu.a ()F
      // 22e: fneg
      // 22f: invokeinterface a/CNB.i (FFF)V 4
      // 234: aload 1
      // 235: bipush 1
      // 236: invokevirtual a/Yp.e (Z)V
      // 239: return
      // 23a: iload 14
      // 23c: iload 13
      // 23e: ixor
      // 23f: sipush 25510
      // 242: ldc2_w 2038485509166565815
      // 245: lload 2
      // 246: lxor
      // 247: invokedynamic w (IJ)I bsm=a/UP.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24c: ixor
      // 24d: tableswitch 31 0 3 -341 -20 -479 -209
      // 26c: aconst_null
      // 26d: athrow
      // try (14 -> 17): 18 a/Pl
      // try (30 -> 39): 40 a/Pl
      // try (45 -> 50): 51 a/Pl
      // try (47 -> 57): 58 a/Pl
      // try (55 -> 63): 64 a/Pl
      // try (83 -> 91): 92 a/Pl
      // try (98 -> 103): 104 a/Pl
      // try (100 -> 112): 113 a/Pl
      // try (108 -> 121): 121 a/Pl
      // try (130 -> 136): 137 a/Pl
      // try (133 -> 142): 142 a/Pl
      // try (156 -> 162): 162 a/Pl
   }

   public boolean C(Pg param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/UP.a J
      // 003: ldc2_w 102433550028843
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 274821284832107169
      // 00b: lload 2
      // 00c: invokedynamic Ï (JJ)[Ljava/lang/String; bsm=a/UP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: aload 1
      // 012: invokeinterface a/Pg.Q ()La/CNH; 1
      // 017: astore 5
      // 019: astore 4
      // 01b: aload 1
      // 01c: invokeinterface a/Pg.z ()La/mX; 1
      // 021: astore 6
      // 023: aload 5
      // 025: aload 4
      // 027: ifnonnull 04c
      // 02a: getstatic a/LC.w La/CNH;
      // 02d: if_acmpeq 111
      // 030: goto 03d
      // 033: ldc2_w 274887253480758418
      // 036: lload 2
      // 037: invokedynamic Ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/UP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03c: athrow
      // 03d: aload 5
      // 03f: goto 04c
      // 042: ldc2_w 274887253480758418
      // 045: lload 2
      // 046: invokedynamic Ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/UP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04b: athrow
      // 04c: aload 4
      // 04e: ifnonnull 073
      // 051: getstatic a/LC.M0 La/CNH;
      // 054: if_acmpeq 111
      // 057: goto 064
      // 05a: ldc2_w 274887253480758418
      // 05d: lload 2
      // 05e: invokedynamic Ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/UP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 063: athrow
      // 064: aload 5
      // 066: goto 073
      // 069: ldc2_w 274887253480758418
      // 06c: lload 2
      // 06d: invokedynamic Ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/UP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 072: athrow
      // 073: aload 4
      // 075: ifnonnull 09a
      // 078: getstatic a/LC.a La/CNH;
      // 07b: if_acmpeq 111
      // 07e: goto 08b
      // 081: ldc2_w 274887253480758418
      // 084: lload 2
      // 085: invokedynamic Ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/UP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08a: athrow
      // 08b: aload 5
      // 08d: goto 09a
      // 090: ldc2_w 274887253480758418
      // 093: lload 2
      // 094: invokedynamic Ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/UP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 099: athrow
      // 09a: aload 4
      // 09c: ifnonnull 0c1
      // 09f: getstatic a/LC.MG La/CNH;
      // 0a2: if_acmpeq 111
      // 0a5: goto 0b2
      // 0a8: ldc2_w 274887253480758418
      // 0ab: lload 2
      // 0ac: invokedynamic Ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/UP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b1: athrow
      // 0b2: aload 5
      // 0b4: goto 0c1
      // 0b7: ldc2_w 274887253480758418
      // 0ba: lload 2
      // 0bb: invokedynamic Ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/UP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c0: athrow
      // 0c1: getstatic a/LC.M La/CNH;
      // 0c4: if_acmpeq 111
      // 0c7: aload 6
      // 0c9: aload 4
      // 0cb: ifnonnull 0fd
      // 0ce: goto 0db
      // 0d1: ldc2_w 274887253480758418
      // 0d4: lload 2
      // 0d5: invokedynamic Ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/UP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0da: athrow
      // 0db: getstatic a/mX.r La/mX;
      // 0de: if_acmpeq 111
      // 0e1: goto 0ee
      // 0e4: ldc2_w 274887253480758418
      // 0e7: lload 2
      // 0e8: invokedynamic Ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/UP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ed: athrow
      // 0ee: aload 6
      // 0f0: goto 0fd
      // 0f3: ldc2_w 274887253480758418
      // 0f6: lload 2
      // 0f7: invokedynamic Ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/UP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fc: athrow
      // 0fd: getstatic a/mX.s La/mX;
      // 100: if_acmpeq 111
      // 103: bipush 1
      // 104: goto 112
      // 107: ldc2_w 274887253480758418
      // 10a: lload 2
      // 10b: invokedynamic Ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/UP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 110: athrow
      // 111: bipush 0
      // 112: ireturn
      // try (14 -> 19): 20 a/Pl
      // try (17 -> 25): 26 a/Pl
      // try (30 -> 34): 35 a/Pl
      // try (32 -> 40): 41 a/Pl
      // try (45 -> 49): 50 a/Pl
      // try (47 -> 55): 56 a/Pl
      // try (60 -> 64): 65 a/Pl
      // try (62 -> 70): 71 a/Pl
      // try (75 -> 80): 81 a/Pl
      // try (77 -> 87): 88 a/Pl
      // try (85 -> 93): 94 a/Pl
      // try (98 -> 102): 102 a/Pl
   }

   public boolean O() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/UP.a J
      // 03: ldc2_w 97813329281047
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -3176065381357745507
      // 0b: lload 1
      // 0c: invokedynamic Ï (JJ)[Ljava/lang/String; bsm=a/UP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: aload 0
      // 13: invokevirtual a/UP.L ()Z
      // 16: aload 3
      // 17: ifnonnull 2b
      // 1a: ifne 2c
      // 1d: goto 2a
      // 20: ldc2_w -3175990616813007698
      // 23: lload 1
      // 24: invokedynamic Ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/UP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: athrow
      // 2a: bipush 0
      // 2b: ireturn
      // 2c: invokestatic a/_P.q ()La/OM;
      // 2f: astore 4
      // 31: aload 4
      // 33: aload 3
      // 34: ifnonnull 57
      // 37: ifnonnull 55
      // 3a: goto 47
      // 3d: ldc2_w -3175990616813007698
      // 40: lload 1
      // 41: invokedynamic Ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/UP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46: athrow
      // 47: aconst_null
      // 48: goto 5a
      // 4b: ldc2_w -3175990616813007698
      // 4e: lload 1
      // 4f: invokedynamic Ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/UP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54: athrow
      // 55: aload 4
      // 57: invokevirtual a/OM.X ()La/h;
      // 5a: astore 5
      // 5c: aload 5
      // 5e: aload 3
      // 5f: ifnonnull 74
      // 62: ifnull 8f
      // 65: goto 72
      // 68: ldc2_w -3175990616813007698
      // 6b: lload 1
      // 6c: invokedynamic Ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/UP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 71: athrow
      // 72: aload 5
      // 74: invokevirtual a/h.g ()Z
      // 77: aload 3
      // 78: ifnonnull 8c
      // 7b: ifeq 8f
      // 7e: goto 8b
      // 81: ldc2_w -3175990616813007698
      // 84: lload 1
      // 85: invokedynamic Ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/UP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8a: athrow
      // 8b: bipush 1
      // 8c: goto 90
      // 8f: bipush 0
      // 90: ireturn
      // try (8 -> 13): 14 a/Pl
      // try (22 -> 26): 27 a/Pl
      // try (25 -> 33): 33 a/Pl
      // try (40 -> 44): 45 a/Pl
      // try (50 -> 54): 55 a/Pl
   }

   @Generated
   public Aj t() {
      return this.E;
   }

   static {
      a();
      long var0 = a ^ 69856174185454L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[24];
      int var5 = 0;
      String var6 = "u\u000exÙÒ]\u008eøãz\u0089«\u00998\u0091\u008f\u008a¯Ö\u009bô`Z¢Ê\r\u008d\u0002p³õSÂÐ\u0004ª\u0088Uµ¤\u0014`J\u0097\u0098»Ñþ'À%\u0014ª²C\u0081{½\u001c`\u008f>_\u000f8s¿\u008cGW\u0092p·\u0082\u000fyI\u0094Ó\u0016®Å×,9Õ\u008d\u001e]~\u00920\u00858DH^³Ùè\u008b®\u0093\u0010\u0081ñl ²õ\u0018íZT\u0092pÉØÞ`Hé/úå¾\u0082Z'\u009a\u0004¨\u000bÓ \u0093a&«Ò\"S,>sS\r\b\u0088ï\u0011ª\u001dkÛÔ\u001a\u0093×ÁX´y\u0099{ÕpÙ\\ïÊ\u001fÂµ6ý";
      int var7 = "u\u000exÙÒ]\u008eøãz\u0089«\u00998\u0091\u008f\u008a¯Ö\u009bô`Z¢Ê\r\u008d\u0002p³õSÂÐ\u0004ª\u0088Uµ¤\u0014`J\u0097\u0098»Ñþ'À%\u0014ª²C\u0081{½\u001c`\u008f>_\u000f8s¿\u008cGW\u0092p·\u0082\u000fyI\u0094Ó\u0016®Å×,9Õ\u008d\u001e]~\u00920\u00858DH^³Ùè\u008b®\u0093\u0010\u0081ñl ²õ\u0018íZT\u0092pÉØÞ`Hé/úå¾\u0082Z'\u009a\u0004¨\u000bÓ \u0093a&«Ò\"S,>sS\r\b\u0088ï\u0011ª\u001dkÛÔ\u001a\u0093×ÁX´y\u0099{ÕpÙ\\ïÊ\u001fÂµ6ý"
         .length();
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
                     b = var8;
                     c = new ConcurrentHashMap();
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var21;
                  if (var4 < var7) {
                     continue label23;
                  }

                  var6 = "û\u0093>E½^ÿDß÷dE\bî/_";
                  var7 = "û\u0093>E½^ÿDß÷dE\bî/_".length();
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 5223;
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
      Object[] var9 = (Object[])d.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            d.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/UP", var15);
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
         throw new RuntimeException("a/UP" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (g[var4] != null) {
         return var4;
      }

      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 61;
         case 1 -> 18;
         case 2 -> 17;
         case 3 -> 9;
         case 4 -> 34;
         case 5 -> 32;
         case 6 -> 57;
         case 7 -> 23;
         case 8 -> 35;
         case 9 -> 0;
         case 10 -> 19;
         case 11 -> 11;
         case 12 -> 15;
         case 13 -> 20;
         case 14 -> 42;
         case 15 -> 2;
         case 16 -> 30;
         case 17 -> 3;
         case 18 -> 6;
         case 19 -> 52;
         case 20 -> 29;
         case 21 -> 10;
         case 22 -> 16;
         case 23 -> 39;
         case 24 -> 33;
         case 25 -> 60;
         case 26 -> 4;
         case 27 -> 1;
         case 28 -> 7;
         case 29 -> 51;
         case 30 -> 24;
         case 31 -> 12;
         case 32 -> 41;
         case 33 -> 13;
         case 34 -> 47;
         case 35 -> 36;
         case 36 -> 59;
         case 37 -> 5;
         case 38 -> 21;
         case 39 -> 38;
         case 40 -> 28;
         case 41 -> 53;
         case 42 -> 62;
         case 43 -> 55;
         case 44 -> 26;
         case 45 -> 44;
         case 46 -> 46;
         case 47 -> 31;
         case 48 -> 50;
         case 49 -> 45;
         case 50 -> 27;
         case 51 -> 49;
         case 52 -> 37;
         case 53 -> 58;
         case 54 -> 14;
         case 55 -> 63;
         case 56 -> 22;
         case 57 -> 48;
         case 58 -> 40;
         case 59 -> 8;
         case 60 -> 25;
         case 61 -> 43;
         case 62 -> 56;
         default -> 54;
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

      g[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      f[0] = "n\u0005$Q";
      f[1] = "c-|OP&\u0016\rw@Aik\u0015dGH \u0003";
      f[2] = "\u0004*pA";
      f[3] = "+5'\r";
      f[4] = "&@\u0006eX\u000e-O\u0017*9\u0000&D\u0013p";
      f[5] = "IyeU%(Rqm?\u007fZ\u0015r<\\'>U\"#R\u001c";
      f[6] = "\u0004G|=\\W\fJd:9W=\u001eqkU]OE&jU>\u0007H,6ZL\\\u001f-69";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, UP.class.getClassLoader());
            f[var4] = var5;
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
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = g[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            f[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  f[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(289116533392500L, 0L);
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
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = g[var4];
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
            f[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(289116533392500L, 0L);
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
                  f[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(289116533392500L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 252 && var8 != 202 && var8 != 'w' && var8 != 'o') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'V') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 207) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 252) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 202) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'w') {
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
         throw new RuntimeException("a/UP" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
