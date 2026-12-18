package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public class Hx {
   private static final jI N;
   private static final jI u;
   private final Set<rq> G = Collections.newSetFromMap(new IdentityHashMap<>());
   private static final long a = odd.Vp(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[7];
   private static final String[] f = new String[7];

   public void i(rq var1) {
      try {
         if (var1 != null) {
            this.G.add(var1);
         }
      } catch (Pl var2) {
         throw a(var2);
      }
   }

   public boolean L(rq param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Hx.a J
      // 03: ldc2_w 88234327432657
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -7286957279267701627
      // 0b: lload 2
      // 0c: invokedynamic Ù (JJ)[La/AY; bsm=a/Hx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 4
      // 13: aload 1
      // 14: ifnull 47
      // 17: aload 0
      // 18: getfield a/Hx.G Ljava/util/Set;
      // 1b: aload 1
      // 1c: invokeinterface java/util/Set.contains (Ljava/lang/Object;)Z 2
      // 21: aload 4
      // 23: ifnonnull 44
      // 26: goto 33
      // 29: ldc2_w -7286981633575410289
      // 2c: lload 2
      // 2d: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32: athrow
      // 33: ifeq 47
      // 36: goto 43
      // 39: ldc2_w -7286981633575410289
      // 3c: lload 2
      // 3d: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42: athrow
      // 43: bipush 1
      // 44: goto 48
      // 47: bipush 0
      // 48: ireturn
      // try (8 -> 16): 17 a/Pl
      // try (10 -> 22): 23 a/Pl
   }

   public void Q() {
      this.G.clear();
   }

   public void B(rq var1, rq var2, KO var3, double var4) {
      this.S(Ts.q(var1), var2, null, var3, var4);
   }

   public void E(rq var1, rq var2, rq var3, KO var4, double var5) {
      this.S(Ts.q(var1), var2, var3, var4, var5);
   }

   public void S(Ts param1, rq param2, rq param3, KO param4, double param5) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/Hx.a J
      // 003: ldc2_w 33525689746614
      // 006: lxor
      // 007: lstore 7
      // 009: lload 7
      // 00b: dup2
      // 00c: ldc2_w 117142384568368
      // 00f: lxor
      // 010: lstore 9
      // 012: dup2
      // 013: ldc2_w 100894833289703
      // 016: lxor
      // 017: lstore 11
      // 019: dup2
      // 01a: ldc2_w 52296179265671
      // 01d: lxor
      // 01e: lstore 13
      // 020: dup2
      // 021: ldc2_w 130794856084686
      // 024: lxor
      // 025: lstore 15
      // 027: dup2
      // 028: ldc2_w 132466287526291
      // 02b: lxor
      // 02c: lstore 17
      // 02e: pop2
      // 02f: ldc2_w -4343501165000432158
      // 032: lload 7
      // 034: invokedynamic Ù (JJ)[La/AY; bsm=a/Hx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 039: astore 19
      // 03b: aload 1
      // 03c: invokevirtual a/Ts.km ()La/rq;
      // 03f: aload 19
      // 041: ifnonnull 07d
      // 044: lload 9
      // 046: dup2_x1
      // 047: pop2
      // 048: bipush 2
      // 049: anewarray 4
      // 04c: dup_x1
      // 04d: swap
      // 04e: bipush 1
      // 04f: swap
      // 050: aastore
      // 051: dup_x2
      // 052: dup_x2
      // 053: pop
      // 054: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 057: bipush 0
      // 058: swap
      // 059: aastore
      // 05a: invokestatic a/Hx.N ([Ljava/lang/Object;)Z
      // 05d: ifeq 0ac
      // 060: goto 06e
      // 063: ldc2_w -4343653062660096792
      // 066: lload 7
      // 068: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06d: athrow
      // 06e: aload 2
      // 06f: goto 07d
      // 072: ldc2_w -4343653062660096792
      // 075: lload 7
      // 077: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07c: athrow
      // 07d: lload 9
      // 07f: dup2_x1
      // 080: pop2
      // 081: bipush 2
      // 082: anewarray 4
      // 085: dup_x1
      // 086: swap
      // 087: bipush 1
      // 088: swap
      // 089: aastore
      // 08a: dup_x2
      // 08b: dup_x2
      // 08c: pop
      // 08d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 090: bipush 0
      // 091: swap
      // 092: aastore
      // 093: invokestatic a/Hx.N ([Ljava/lang/Object;)Z
      // 096: aload 19
      // 098: ifnonnull 0b1
      // 09b: ifne 0ad
      // 09e: goto 0ac
      // 0a1: ldc2_w -4343653062660096792
      // 0a4: lload 7
      // 0a6: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ab: athrow
      // 0ac: return
      // 0ad: aload 1
      // 0ae: invokevirtual a/Ts.gB ()Z
      // 0b1: aload 19
      // 0b3: ifnonnull 0da
      // 0b6: ifne 1a6
      // 0b9: goto 0c7
      // 0bc: ldc2_w -4343653062660096792
      // 0bf: lload 7
      // 0c1: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c6: athrow
      // 0c7: aload 4
      // 0c9: invokevirtual a/KO.W ()Z
      // 0cc: goto 0da
      // 0cf: ldc2_w -4343653062660096792
      // 0d2: lload 7
      // 0d4: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d9: athrow
      // 0da: aload 19
      // 0dc: ifnonnull 117
      // 0df: ifne 1a6
      // 0e2: goto 0f0
      // 0e5: ldc2_w -4343653062660096792
      // 0e8: lload 7
      // 0ea: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ef: athrow
      // 0f0: dload 5
      // 0f2: ldc2_w 0.999999
      // 0f5: aload 19
      // 0f7: ifnonnull 167
      // 0fa: goto 108
      // 0fd: ldc2_w -4343653062660096792
      // 100: lload 7
      // 102: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 107: athrow
      // 108: dcmpl
      // 109: goto 117
      // 10c: ldc2_w -4343653062660096792
      // 10f: lload 7
      // 111: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 116: athrow
      // 117: iflt 156
      // 11a: aload 1
      // 11b: invokevirtual a/Ts.km ()La/rq;
      // 11e: lload 13
      // 120: aload 2
      // 121: getstatic a/n_.h La/n_;
      // 124: bipush 4
      // 125: anewarray 4
      // 128: dup_x1
      // 129: swap
      // 12a: bipush 3
      // 12b: swap
      // 12c: aastore
      // 12d: dup_x1
      // 12e: swap
      // 12f: bipush 2
      // 130: swap
      // 131: aastore
      // 132: dup_x2
      // 133: dup_x2
      // 134: pop
      // 135: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 138: bipush 1
      // 139: swap
      // 13a: aastore
      // 13b: dup_x1
      // 13c: swap
      // 13d: bipush 0
      // 13e: swap
      // 13f: aastore
      // 140: invokestatic a/Hx.m ([Ljava/lang/Object;)V
      // 143: aload 19
      // 145: ifnull 1a5
      // 148: goto 156
      // 14b: ldc2_w -4343653062660096792
      // 14e: lload 7
      // 150: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 155: athrow
      // 156: dload 5
      // 158: dconst_0
      // 159: goto 167
      // 15c: ldc2_w -4343653062660096792
      // 15f: lload 7
      // 161: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 166: athrow
      // 167: dcmpl
      // 168: ifle 1a5
      // 16b: aload 1
      // 16c: invokevirtual a/Ts.km ()La/rq;
      // 16f: aload 2
      // 170: lload 15
      // 172: dload 5
      // 174: bipush 4
      // 175: anewarray 4
      // 178: dup_x2
      // 179: dup_x2
      // 17a: pop
      // 17b: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 17e: bipush 3
      // 17f: swap
      // 180: aastore
      // 181: dup_x2
      // 182: dup_x2
      // 183: pop
      // 184: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 187: bipush 2
      // 188: swap
      // 189: aastore
      // 18a: dup_x1
      // 18b: swap
      // 18c: bipush 1
      // 18d: swap
      // 18e: aastore
      // 18f: dup_x1
      // 190: swap
      // 191: bipush 0
      // 192: swap
      // 193: aastore
      // 194: invokestatic a/Hx.W ([Ljava/lang/Object;)V
      // 197: goto 1a5
      // 19a: ldc2_w -4343653062660096792
      // 19d: lload 7
      // 19f: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a4: athrow
      // 1a5: return
      // 1a6: aload 0
      // 1a7: aload 2
      // 1a8: lload 17
      // 1aa: getstatic a/Hx.N La/jI;
      // 1ad: bipush 3
      // 1ae: anewarray 4
      // 1b1: dup_x1
      // 1b2: swap
      // 1b3: bipush 2
      // 1b4: swap
      // 1b5: aastore
      // 1b6: dup_x2
      // 1b7: dup_x2
      // 1b8: pop
      // 1b9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1bc: bipush 1
      // 1bd: swap
      // 1be: aastore
      // 1bf: dup_x1
      // 1c0: swap
      // 1c1: bipush 0
      // 1c2: swap
      // 1c3: aastore
      // 1c4: invokevirtual a/Hx.a ([Ljava/lang/Object;)V
      // 1c7: aload 0
      // 1c8: aload 1
      // 1c9: getstatic a/Hx.N La/jI;
      // 1cc: aload 0
      // 1cd: aload 2
      // 1ce: invokevirtual a/Hx.L (La/rq;)Z
      // 1d1: lload 11
      // 1d3: aload 3
      // 1d4: aload 2
      // 1d5: aload 4
      // 1d7: dload 5
      // 1d9: bipush 8
      // 1db: anewarray 4
      // 1de: dup_x2
      // 1df: dup_x2
      // 1e0: pop
      // 1e1: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1e4: bipush 7
      // 1e6: swap
      // 1e7: aastore
      // 1e8: dup_x1
      // 1e9: swap
      // 1ea: bipush 6
      // 1ec: swap
      // 1ed: aastore
      // 1ee: dup_x1
      // 1ef: swap
      // 1f0: bipush 5
      // 1f1: swap
      // 1f2: aastore
      // 1f3: dup_x1
      // 1f4: swap
      // 1f5: bipush 4
      // 1f6: swap
      // 1f7: aastore
      // 1f8: dup_x2
      // 1f9: dup_x2
      // 1fa: pop
      // 1fb: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1fe: bipush 3
      // 1ff: swap
      // 200: aastore
      // 201: dup_x1
      // 202: swap
      // 203: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 206: bipush 2
      // 207: swap
      // 208: aastore
      // 209: dup_x1
      // 20a: swap
      // 20b: bipush 1
      // 20c: swap
      // 20d: aastore
      // 20e: dup_x1
      // 20f: swap
      // 210: bipush 0
      // 211: swap
      // 212: aastore
      // 213: invokevirtual a/Hx.v ([Ljava/lang/Object;)V
      // 216: return
      // try (30 -> 53): 54 a/Pl
      // try (34 -> 59): 60 a/Pl
      // try (64 -> 85): 86 a/Pl
      // try (93 -> 96): 97 a/Pl
      // try (95 -> 103): 104 a/Pl
      // try (108 -> 111): 112 a/Pl
      // try (110 -> 120): 121 a/Pl
      // try (116 -> 126): 127 a/Pl
      // try (131 -> 164): 165 a/Pl
      // try (132 -> 171): 172 a/Pl
      // try (176 -> 210): 211 a/Pl
   }

   public void j(Ts param1, rq param2, rq param3, KO param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/Hx.a J
      // 003: ldc2_w 10731333944355
      // 006: lxor
      // 007: lstore 5
      // 009: lload 5
      // 00b: dup2
      // 00c: ldc2_w 137666816731301
      // 00f: lxor
      // 010: lstore 7
      // 012: dup2
      // 013: ldc2_w 84096319465842
      // 016: lxor
      // 017: lstore 9
      // 019: dup2
      // 01a: ldc2_w 122893737279750
      // 01d: lxor
      // 01e: lstore 11
      // 020: pop2
      // 021: ldc2_w -4382601622662257289
      // 024: lload 5
      // 026: invokedynamic Ù (JJ)[La/AY; bsm=a/Hx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02b: astore 13
      // 02d: aload 1
      // 02e: invokevirtual a/Ts.km ()La/rq;
      // 031: aload 13
      // 033: ifnonnull 06f
      // 036: lload 7
      // 038: dup2_x1
      // 039: pop2
      // 03a: bipush 2
      // 03b: anewarray 4
      // 03e: dup_x1
      // 03f: swap
      // 040: bipush 1
      // 041: swap
      // 042: aastore
      // 043: dup_x2
      // 044: dup_x2
      // 045: pop
      // 046: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 049: bipush 0
      // 04a: swap
      // 04b: aastore
      // 04c: invokestatic a/Hx.N ([Ljava/lang/Object;)Z
      // 04f: ifeq 09e
      // 052: goto 060
      // 055: ldc2_w -4382801564296381315
      // 058: lload 5
      // 05a: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05f: athrow
      // 060: aload 2
      // 061: goto 06f
      // 064: ldc2_w -4382801564296381315
      // 067: lload 5
      // 069: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06e: athrow
      // 06f: lload 7
      // 071: dup2_x1
      // 072: pop2
      // 073: bipush 2
      // 074: anewarray 4
      // 077: dup_x1
      // 078: swap
      // 079: bipush 1
      // 07a: swap
      // 07b: aastore
      // 07c: dup_x2
      // 07d: dup_x2
      // 07e: pop
      // 07f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 082: bipush 0
      // 083: swap
      // 084: aastore
      // 085: invokestatic a/Hx.N ([Ljava/lang/Object;)Z
      // 088: aload 13
      // 08a: ifnonnull 0a3
      // 08d: ifne 09f
      // 090: goto 09e
      // 093: ldc2_w -4382801564296381315
      // 096: lload 5
      // 098: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09d: athrow
      // 09e: return
      // 09f: aload 1
      // 0a0: invokevirtual a/Ts.gB ()Z
      // 0a3: aload 13
      // 0a5: ifnonnull 0cc
      // 0a8: ifne 120
      // 0ab: goto 0b9
      // 0ae: ldc2_w -4382801564296381315
      // 0b1: lload 5
      // 0b3: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b8: athrow
      // 0b9: aload 4
      // 0bb: invokevirtual a/KO.W ()Z
      // 0be: goto 0cc
      // 0c1: ldc2_w -4382801564296381315
      // 0c4: lload 5
      // 0c6: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cb: athrow
      // 0cc: aload 13
      // 0ce: ifnonnull 11d
      // 0d1: ifeq 190
      // 0d4: goto 0e2
      // 0d7: ldc2_w -4382801564296381315
      // 0da: lload 5
      // 0dc: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e1: athrow
      // 0e2: aload 3
      // 0e3: aload 13
      // 0e5: ifnonnull 1a2
      // 0e8: goto 0f6
      // 0eb: ldc2_w -4382801564296381315
      // 0ee: lload 5
      // 0f0: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f5: athrow
      // 0f6: lload 7
      // 0f8: dup2_x1
      // 0f9: pop2
      // 0fa: bipush 2
      // 0fb: anewarray 4
      // 0fe: dup_x1
      // 0ff: swap
      // 100: bipush 1
      // 101: swap
      // 102: aastore
      // 103: dup_x2
      // 104: dup_x2
      // 105: pop
      // 106: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 109: bipush 0
      // 10a: swap
      // 10b: aastore
      // 10c: invokestatic a/Hx.N ([Ljava/lang/Object;)Z
      // 10f: goto 11d
      // 112: ldc2_w -4382801564296381315
      // 115: lload 5
      // 117: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11c: athrow
      // 11d: ifeq 190
      // 120: getstatic a/Hx.u La/jI;
      // 123: aload 2
      // 124: invokeinterface a/jI.f (La/rq;)V 2
      // 129: aload 13
      // 12b: getstatic a/Hx.N La/jI;
      // 12e: aload 2
      // 12f: invokeinterface a/jI.f (La/rq;)V 2
      // 134: getstatic a/Hx.N La/jI;
      // 137: invokeinterface a/jI.r ()V 1
      // 13c: aload 0
      // 13d: aload 1
      // 13e: getstatic a/Hx.N La/jI;
      // 141: bipush 0
      // 142: lload 9
      // 144: aload 3
      // 145: getstatic a/Hx.u La/jI;
      // 148: aload 4
      // 14a: dconst_1
      // 14b: bipush 8
      // 14d: anewarray 4
      // 150: dup_x2
      // 151: dup_x2
      // 152: pop
      // 153: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 156: bipush 7
      // 158: swap
      // 159: aastore
      // 15a: dup_x1
      // 15b: swap
      // 15c: bipush 6
      // 15e: swap
      // 15f: aastore
      // 160: dup_x1
      // 161: swap
      // 162: bipush 5
      // 163: swap
      // 164: aastore
      // 165: dup_x1
      // 166: swap
      // 167: bipush 4
      // 168: swap
      // 169: aastore
      // 16a: dup_x2
      // 16b: dup_x2
      // 16c: pop
      // 16d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 170: bipush 3
      // 171: swap
      // 172: aastore
      // 173: dup_x1
      // 174: swap
      // 175: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 178: bipush 2
      // 179: swap
      // 17a: aastore
      // 17b: dup_x1
      // 17c: swap
      // 17d: bipush 1
      // 17e: swap
      // 17f: aastore
      // 180: dup_x1
      // 181: swap
      // 182: bipush 0
      // 183: swap
      // 184: aastore
      // 185: invokevirtual a/Hx.v ([Ljava/lang/Object;)V
      // 188: getstatic a/Hx.u La/jI;
      // 18b: astore 14
      // 18d: ifnull 1a4
      // 190: aload 1
      // 191: invokevirtual a/Ts.km ()La/rq;
      // 194: goto 1a2
      // 197: ldc2_w -4382801564296381315
      // 19a: lload 5
      // 19c: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a1: athrow
      // 1a2: astore 14
      // 1a4: aload 0
      // 1a5: aload 2
      // 1a6: lload 11
      // 1a8: getstatic a/Hx.N La/jI;
      // 1ab: bipush 3
      // 1ac: anewarray 4
      // 1af: dup_x1
      // 1b0: swap
      // 1b1: bipush 2
      // 1b2: swap
      // 1b3: aastore
      // 1b4: dup_x2
      // 1b5: dup_x2
      // 1b6: pop
      // 1b7: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1ba: bipush 1
      // 1bb: swap
      // 1bc: aastore
      // 1bd: dup_x1
      // 1be: swap
      // 1bf: bipush 0
      // 1c0: swap
      // 1c1: aastore
      // 1c2: invokevirtual a/Hx.a ([Ljava/lang/Object;)V
      // 1c5: aload 0
      // 1c6: getstatic a/Hx.N La/jI;
      // 1c9: invokestatic a/Ts.q (La/rq;)La/Ts;
      // 1cc: aload 14
      // 1ce: bipush 0
      // 1cf: lload 9
      // 1d1: aconst_null
      // 1d2: aload 2
      // 1d3: getstatic a/KO.O La/KO;
      // 1d6: dconst_1
      // 1d7: bipush 8
      // 1d9: anewarray 4
      // 1dc: dup_x2
      // 1dd: dup_x2
      // 1de: pop
      // 1df: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1e2: bipush 7
      // 1e4: swap
      // 1e5: aastore
      // 1e6: dup_x1
      // 1e7: swap
      // 1e8: bipush 6
      // 1ea: swap
      // 1eb: aastore
      // 1ec: dup_x1
      // 1ed: swap
      // 1ee: bipush 5
      // 1ef: swap
      // 1f0: aastore
      // 1f1: dup_x1
      // 1f2: swap
      // 1f3: bipush 4
      // 1f4: swap
      // 1f5: aastore
      // 1f6: dup_x2
      // 1f7: dup_x2
      // 1f8: pop
      // 1f9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1fc: bipush 3
      // 1fd: swap
      // 1fe: aastore
      // 1ff: dup_x1
      // 200: swap
      // 201: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 204: bipush 2
      // 205: swap
      // 206: aastore
      // 207: dup_x1
      // 208: swap
      // 209: bipush 1
      // 20a: swap
      // 20b: aastore
      // 20c: dup_x1
      // 20d: swap
      // 20e: bipush 0
      // 20f: swap
      // 210: aastore
      // 211: invokevirtual a/Hx.v ([Ljava/lang/Object;)V
      // 214: return
      // try (22 -> 45): 46 a/Pl
      // try (26 -> 51): 52 a/Pl
      // try (56 -> 77): 78 a/Pl
      // try (85 -> 88): 89 a/Pl
      // try (87 -> 95): 96 a/Pl
      // try (100 -> 103): 104 a/Pl
      // try (102 -> 111): 112 a/Pl
      // try (108 -> 134): 135 a/Pl
      // try (208 -> 211): 212 a/Pl
   }

   private void v(Object[] param1) {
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
      // 004: checkcast a/rq
      // 007: astore 4
      // 009: dup
      // 00a: bipush 4
      // 00b: aaload
      // 00c: checkcast a/rq
      // 00f: astore 3
      // 010: dup
      // 011: bipush 0
      // 012: aaload
      // 013: checkcast a/Ts
      // 016: astore 2
      // 017: dup
      // 018: bipush 2
      // 019: aaload
      // 01a: checkcast java/lang/Boolean
      // 01d: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 020: istore 11
      // 022: dup
      // 023: bipush 7
      // 025: aaload
      // 026: checkcast java/lang/Double
      // 029: invokevirtual java/lang/Double.doubleValue ()D
      // 02c: dstore 6
      // 02e: dup
      // 02f: bipush 3
      // 030: aaload
      // 031: checkcast java/lang/Long
      // 034: invokevirtual java/lang/Long.longValue ()J
      // 037: lstore 8
      // 039: dup
      // 03a: bipush 5
      // 03b: aaload
      // 03c: checkcast a/rq
      // 03f: astore 5
      // 041: dup
      // 042: bipush 6
      // 044: aaload
      // 045: checkcast a/KO
      // 048: astore 10
      // 04a: pop
      // 04b: getstatic a/Hx.a J
      // 04e: lload 8
      // 050: lxor
      // 051: lstore 8
      // 053: lload 8
      // 055: dup2
      // 056: ldc2_w 126416629008088
      // 059: lxor
      // 05a: lstore 12
      // 05c: dup2
      // 05d: ldc2_w 55514866196414
      // 060: lxor
      // 061: dup2
      // 062: bipush 32
      // 064: lushr
      // 065: l2i
      // 066: istore 14
      // 068: dup2
      // 069: bipush 32
      // 06b: lshl
      // 06c: bipush 40
      // 06e: lushr
      // 06f: l2i
      // 070: istore 15
      // 072: dup2
      // 073: bipush 56
      // 075: lshl
      // 076: bipush 56
      // 078: lushr
      // 079: l2i
      // 07a: istore 16
      // 07c: pop2
      // 07d: pop2
      // 07e: ldc2_w -5958032749752546550
      // 081: lload 8
      // 083: invokedynamic Ù (JJ)[La/AY; bsm=a/Hx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 088: astore 17
      // 08a: aload 3
      // 08b: aload 17
      // 08d: ifnonnull 0c9
      // 090: lload 12
      // 092: dup2_x1
      // 093: pop2
      // 094: bipush 2
      // 095: anewarray 4
      // 098: dup_x1
      // 099: swap
      // 09a: bipush 1
      // 09b: swap
      // 09c: aastore
      // 09d: dup_x2
      // 09e: dup_x2
      // 09f: pop
      // 0a0: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0a3: bipush 0
      // 0a4: swap
      // 0a5: aastore
      // 0a6: invokestatic a/Hx.N ([Ljava/lang/Object;)Z
      // 0a9: ifeq 0cc
      // 0ac: goto 0ba
      // 0af: ldc2_w -5958219433021861376
      // 0b2: lload 8
      // 0b4: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b9: athrow
      // 0ba: aload 3
      // 0bb: goto 0c9
      // 0be: ldc2_w -5958219433021861376
      // 0c1: lload 8
      // 0c3: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c8: athrow
      // 0c9: goto 0cd
      // 0cc: aconst_null
      // 0cd: astore 18
      // 0cf: aload 18
      // 0d1: ifnull 102
      // 0d4: aload 0
      // 0d5: aload 18
      // 0d7: invokevirtual a/Hx.L (La/rq;)Z
      // 0da: aload 17
      // 0dc: ifnonnull 0ff
      // 0df: goto 0ed
      // 0e2: ldc2_w -5958219433021861376
      // 0e5: lload 8
      // 0e7: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ec: athrow
      // 0ed: ifeq 102
      // 0f0: goto 0fe
      // 0f3: ldc2_w -5958219433021861376
      // 0f6: lload 8
      // 0f8: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fd: athrow
      // 0fe: bipush 1
      // 0ff: goto 103
      // 102: bipush 0
      // 103: istore 19
      // 105: invokestatic a/ia.N ()La/ia;
      // 108: invokeinterface a/ia.K ()La/pX; 1
      // 10d: getstatic a/n_.y La/n_;
      // 110: aload 5
      // 112: iload 14
      // 114: iload 15
      // 116: iload 16
      // 118: i2b
      // 119: aload 2
      // 11a: aload 4
      // 11c: aload 18
      // 11e: aload 10
      // 120: iload 11
      // 122: iload 19
      // 124: dload 6
      // 126: invokedynamic accept (IIBLa/Ts;La/rq;La/rq;La/KO;ZZD)Ljava/util/function/Consumer; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)V, a/Hx.lambda$draw$0 (IIBLa/Ts;La/rq;La/rq;La/KO;ZZDLa/So;)V, (La/So;)V ]
      // 12b: invokeinterface a/pX.h (La/n_;La/rq;Ljava/util/function/Consumer;)V 4
      // 130: return
      // try (82 -> 104): 105 a/Pl
      // try (85 -> 110): 111 a/Pl
      // try (118 -> 125): 126 a/Pl
      // try (120 -> 131): 132 a/Pl
   }

   private void a(Object[] var1) {
      rq var2 = (rq)var1[0];
      jI var3 = (jI)var1[2];
      long var4 = (Long)var1[1];
      var4 = a ^ var4;
      long var6 = var4 ^ 22379027609115L;
      var3.f(var2);
      n_ var10003 = n_.i;
      m(new Object[]{var2, var6, var3, var10003});
   }

   private static void W(Object[] var0) {
      rq var1 = (rq)var0[1];
      long var3 = (Long)var0[2];
      rq var2 = (rq)var0[0];
      double var5 = (Double)var0[3];
      var3 = a ^ var3;
      long var7 = var3 ^ 129442625016548L;
      fk.e(var1);
      ia.N().K().e(n_.gk, var1, var5x -> {
         var7 = a ^ var7;
         int var6 = (int)((var7 ^ 8793800027683L) >>> 56);
         long var7x = (var7 ^ 8793800027683L) << 8 >>> 8;
         var5x.W(a<"s">(15243, 5127856995486064914L ^ var7), var2.T(), CB.Y);
         var5x.H(var5xx -> {
            long var6x = ((long)var0xx << 56 | var7x << 8 >>> 8) ^ a;
            var5xx.O(a<"s">(10317, 1531451472980122620L ^ var6x), (float)Math.clamp(var5, 0.0, 1.0));
         });
      });
   }

   private static void m(Object[] var0) {
      rq var5 = (rq)var0[2];
      rq var4 = (rq)var0[0];
      long var2 = (Long)var0[1];
      n_ var1 = (n_)var0[3];
      var2 = a ^ var2;
      long var6 = var2 ^ 100374236734308L;
      fk.e(var5);
      ia.N().K().e(var1, var5, var3 -> {
         var6 = a ^ var6;
         var3.W(a<"s">(15243, 5127833412546778331L ^ var6), var4.T(), CB.Y);
      });
   }

   private static boolean N(Object[] var0) {
      long var1 = (Long)var0[0];
      rq var3 = (rq)var0[1];
      var1 = a ^ var1;
      AY[] var4 = b<"Ù">(7820467281314564829L, var1);

      rq var10000;
      label27: {
         try {
            var10000 = var3;
            if (var4 != null) {
               break label27;
            }

            if (var3 == null) {
               return false;
            }
         } catch (Pl var6) {
            throw b<"Ù">(var6, 7820245354282865623L, var1);
         }

         var10000 = var3;
      }

      try {
         if (var10000.T() != null) {
            return true;
         }
      } catch (Pl var5) {
         throw b<"Ù">(var5, 7820245354282865623L, var1);
      }

      return false;
   }

   public static void R() {
      N.Q();
      u.Q();
   }

   static {
      a();
      long var0 = a ^ 25468574219722L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[11];
      int var7 = 0;
      String var6 = "ap\u0098µ=&×SlJÞ{Yçnf¾MðÒõAôÏe\b\u001a¬\u0085 \u008f\u0088æü\boî¾Ú¡\u0018¸zÌ+hPÔ5ú\u0013\u009f\u0098\u0085r÷¹nðp\u009b|ï\u0002p &Õ.\u00106\u0085:\u009a7,6\u0081%ª\u0095\u001b\u0011^ó\u0002\u0082gË\u0007.\u0090\u0004¼3GN\u009b 'N\u008do\u0013\u0087õÔ`\u0010\u001fz¬ë\u0004\u008d\u000f\u0081=/\u0082%\u001d\bF`1\u009bÔTÞ. 9ñ\u0096ÐÜ\u0095ëw'×ySÃÔVðx;¿K\u0004_. ¡ìÛÑ\u001f\u008fà  3a\u0093\u008b\u0001\f5Ú\u0098\u001eÀ\u0096ÏE\u008bêO¸Ø¨\u008fÄ^\bj\u0019àl(\u0081\u0015ÿ(1\u0080sMr¶FA\u001bØ\u0014\u0096\u0080Be\u0092\u001d«G\u009c\u008c\u0013îN\u009bý½5\u007f o\u0099Ð¨ÑÍ\u0004©ö\\ @\\\u0011V\u0005\u009b?\u0087Ã\u001aû\u0014(±=\u0092e\u0098ùúÙs\u0080¡(P\u008bÂ9|jd /GJ\u0084Í\u0004k6Ô³\u009b\u0006ù\u00ad@ûÀ!o\u0003ù\u001f}Ms\u0000ú±Xâ\u0082y";
      int var8 = "ap\u0098µ=&×SlJÞ{Yçnf¾MðÒõAôÏe\b\u001a¬\u0085 \u008f\u0088æü\boî¾Ú¡\u0018¸zÌ+hPÔ5ú\u0013\u009f\u0098\u0085r÷¹nðp\u009b|ï\u0002p &Õ.\u00106\u0085:\u009a7,6\u0081%ª\u0095\u001b\u0011^ó\u0002\u0082gË\u0007.\u0090\u0004¼3GN\u009b 'N\u008do\u0013\u0087õÔ`\u0010\u001fz¬ë\u0004\u008d\u000f\u0081=/\u0082%\u001d\bF`1\u009bÔTÞ. 9ñ\u0096ÐÜ\u0095ëw'×ySÃÔVðx;¿K\u0004_. ¡ìÛÑ\u001f\u008fà  3a\u0093\u008b\u0001\f5Ú\u0098\u001eÀ\u0096ÏE\u008bêO¸Ø¨\u008fÄ^\bj\u0019àl(\u0081\u0015ÿ(1\u0080sMr¶FA\u001bØ\u0014\u0096\u0080Be\u0092\u001d«G\u009c\u008c\u0013îN\u009bý½5\u007f o\u0099Ð¨ÑÍ\u0004©ö\\ @\\\u0011V\u0005\u009b?\u0087Ã\u001aû\u0014(±=\u0092e\u0098ùúÙs\u0080¡(P\u008bÂ9|jd /GJ\u0084Í\u0004k6Ô³\u009b\u0006ù\u00ad@ûÀ!o\u0003ù\u001f}Ms\u0000ú±Xâ\u0082y"
         .length();
      char var5 = '(';
      int var12 = -1;

      label27:
      while (true) {
         String var13 = var6.substring(++var12, var12 + var5);
         byte var10001 = -1;

         while (true) {
            byte[] var10 = var2.doFinal(var13.getBytes("ISO-8859-1"));
            String var19 = a(var10).intern();
            switch (var10001) {
               case 0:
                  var9[var7++] = var19;
                  if ((var12 += var5) >= var8) {
                     b = var9;
                     c = new ConcurrentHashMap();
                     N = ia.N().K().A(ef.U, false);
                     u = ia.N().K().A(ef.U, false);
                     return;
                  }

                  var5 = var6.charAt(var12);
                  break;
               default:
                  var9[var7++] = var19;
                  if ((var12 += var5) < var8) {
                     var5 = var6.charAt(var12);
                     continue label27;
                  }

                  var6 = "\u0083qëó¦Ú\u008exN[\u0014a\u007f|jI\u008fgZ\u001eËÚQÂý\u0006X\u009fÎyeg(ôö®¨³£8ÒLè»\u009b¾qDÞYHtØ0úÒ\u001fÙ Ê\u0097M!½\u0016\u0085\u0089!ðÕc\u008bÑ";
                  var8 = "\u0083qëó¦Ú\u008exN[\u0014a\u007f|jI\u008fgZ\u001eËÚQÂý\u0006X\u009fÎyeg(ôö®¨³£8ÒLè»\u009b¾qDÞYHtØ0úÒ\u001fÙ Ê\u0097M!½\u0016\u0085\u0089!ðÕc\u008bÑ"
                     .length();
                  var5 = ' ';
                  var12 = -1;
            }

            var13 = var6.substring(++var12, var12 + var5);
            var10001 = 0;
         }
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 16139;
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
         throw new RuntimeException("a/Hx", var11);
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
         throw new RuntimeException("a/Hx" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (f[var4] != null) {
         return var4;
      }

      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 49;
         case 1 -> 43;
         case 2 -> 44;
         case 3 -> 40;
         case 4 -> 59;
         case 5 -> 14;
         case 6 -> 5;
         case 7 -> 12;
         case 8 -> 20;
         case 9 -> 45;
         case 10 -> 58;
         case 11 -> 17;
         case 12 -> 47;
         case 13 -> 55;
         case 14 -> 10;
         case 15 -> 8;
         case 16 -> 50;
         case 17 -> 9;
         case 18 -> 57;
         case 19 -> 38;
         case 20 -> 33;
         case 21 -> 2;
         case 22 -> 36;
         case 23 -> 62;
         case 24 -> 56;
         case 25 -> 35;
         case 26 -> 6;
         case 27 -> 61;
         case 28 -> 48;
         case 29 -> 46;
         case 30 -> 0;
         case 31 -> 54;
         case 32 -> 37;
         case 33 -> 13;
         case 34 -> 26;
         case 35 -> 11;
         case 36 -> 16;
         case 37 -> 52;
         case 38 -> 53;
         case 39 -> 42;
         case 40 -> 1;
         case 41 -> 18;
         case 42 -> 34;
         case 43 -> 31;
         case 44 -> 28;
         case 45 -> 60;
         case 46 -> 41;
         case 47 -> 32;
         case 48 -> 24;
         case 49 -> 29;
         case 50 -> 7;
         case 51 -> 51;
         case 52 -> 27;
         case 53 -> 23;
         case 54 -> 22;
         case 55 -> 3;
         case 56 -> 19;
         case 57 -> 15;
         case 58 -> 30;
         case 59 -> 63;
         case 60 -> 4;
         case 61 -> 39;
         case 62 -> 21;
         default -> 25;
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

      f[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      e[0] = "\\STq";
      e[1] = "&\u0007[\u000eG3F";
      e[2] = "\u0016}~\u0013";
      e[3] = "@beU";
      e[4] = "cv<h\u0002\u0010hy-'c\u001ecr)}";
      e[5] = "\u00012\u0015{\"aQc\u001a+Nx8fJ(<|F>I!)\u0011\u0002b\u001a4#oZa\u0013!N";
      e[6] = "\u001d\u0003  r\u0013\f\u0018>J[/JW\"1{N\u001c\u0003\"u\u0010";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4], false, Hx.class.getClassLoader());
            e[var4] = var5;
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = f[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            e[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  e[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(330757770223245L, 0L);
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = f[var4];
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
            e[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(330757770223245L, 0L);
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
                  e[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(330757770223245L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'y' && var8 != 240 && var8 != 242 && var8 != 'k') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'f') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 217) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'y') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 240) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 242) {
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
         throw new RuntimeException("a/Hx" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
