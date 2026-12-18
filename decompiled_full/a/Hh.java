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

public class Hh {
   private final tO x;
   private final CPg e;
   private final iF p;
   private @Nullable OB E;
   private @Nullable y3 a;
   private float i;
   private float F;
   private float w;
   private float Q;
   private float q;
   private float D;
   private boolean d;
   private @Nullable OB O;
   private int R;
   private long j;
   private static final long b = odd.PV(MethodHandles.lookup().lookupClass());
   private static final String c;
   private static final long[] f;
   private static final ConcurrentMap g;
   private static final Map h;
   private static final long k;
   private static final Object[] l = new Object[73];
   private static final String[] m = new String[73];

   public Hh(tO var1) {
      long var2 = b ^ 97843305629804L;
      super();
      this.p = new iF();
      this.R = a<"h">(8140, 5596502283442860723L ^ var2);
      this.j = k;
      this.x = var1;
      this.e = new CPg(var1);
   }

   public boolean z() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Hh.b J
      // 03: ldc2_w 64642115872889
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 7004158693402544588
      // 0b: lload 1
      // 0c: invokedynamic Ð (JJ)[La/AY; bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: aload 0
      // 13: aload 3
      // 14: ifnonnull 38
      // 17: getfield a/Hh.E La/OB;
      // 1a: ifnull 53
      // 1d: goto 2a
      // 20: ldc2_w 7003926661502115057
      // 23: lload 1
      // 24: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: athrow
      // 2a: aload 0
      // 2b: goto 38
      // 2e: ldc2_w 7003926661502115057
      // 31: lload 1
      // 32: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: athrow
      // 38: getfield a/Hh.d Z
      // 3b: aload 3
      // 3c: ifnonnull 50
      // 3f: ifne 53
      // 42: goto 4f
      // 45: ldc2_w 7003926661502115057
      // 48: lload 1
      // 49: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e: athrow
      // 4f: bipush 1
      // 50: goto 54
      // 53: bipush 0
      // 54: ireturn
      // try (8 -> 13): 14 a/Pl
      // try (11 -> 19): 20 a/Pl
      // try (24 -> 28): 29 a/Pl
   }

   public boolean g() {
      return this.d;
   }

   public @Nullable OB H() {
      return this.E;
   }

   public void u(CPg param1, float param2, float param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/Hh.b J
      // 003: ldc2_w 138137952356150
      // 006: lxor
      // 007: lstore 4
      // 009: aload 0
      // 00a: ldc2_w 5648136672925571386
      // 00d: lload 4
      // 00f: invokedynamic Ï (Ljava/lang/Object;JJ)V bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 014: ldc2_w 5655538515458860675
      // 017: lload 4
      // 019: invokedynamic Ð (JJ)[La/AY; bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01e: bipush 0
      // 01f: istore 7
      // 021: astore 6
      // 023: iload 7
      // 025: aload 1
      // 026: ldc2_w 5648856600603077452
      // 029: lload 4
      // 02b: invokedynamic Ï (Ljava/lang/Object;JJ)I bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 030: if_icmpge 17a
      // 033: aload 1
      // 034: iload 7
      // 036: ldc2_w 5649658428654807767
      // 039: lload 4
      // 03b: invokedynamic Ï (Ljava/lang/Object;IJJ)I bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 040: istore 8
      // 042: aload 6
      // 044: aload 1
      // 045: iload 7
      // 047: ldc2_w 5648381964050833195
      // 04a: lload 4
      // 04c: invokedynamic Ï (Ljava/lang/Object;IJJ)La/OB; bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 051: astore 9
      // 053: aload 0
      // 054: getfield a/Hh.x La/tO;
      // 057: iload 8
      // 059: fload 2
      // 05a: fload 3
      // 05b: ldc2_w 5649287993331586115
      // 05e: lload 4
      // 060: invokedynamic Ï (Ljava/lang/Object;IFFJJ)F bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 065: fstore 10
      // 067: aload 0
      // 068: getfield a/Hh.x La/tO;
      // 06b: iload 8
      // 06d: fload 2
      // 06e: fload 3
      // 06f: ldc2_w 5655784232804967213
      // 072: lload 4
      // 074: invokedynamic Ï (Ljava/lang/Object;IFFJJ)F bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 079: fstore 11
      // 07b: aload 9
      // 07d: fload 10
      // 07f: fload 11
      // 081: ldc2_w 5648688045912744763
      // 084: lload 4
      // 086: invokedynamic Ï (Ljava/lang/Object;FFJJ)La/y3; bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08b: astore 12
      // 08d: ifnonnull 175
      // 090: aload 12
      // 092: ifnull 172
      // 095: goto 0a3
      // 098: ldc2_w 5655876099401757630
      // 09b: lload 4
      // 09d: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a2: athrow
      // 0a3: aload 0
      // 0a4: aload 9
      // 0a6: putfield a/Hh.E La/OB;
      // 0a9: aload 0
      // 0aa: aload 12
      // 0ac: putfield a/Hh.a La/y3;
      // 0af: aload 0
      // 0b0: fload 2
      // 0b1: putfield a/Hh.i F
      // 0b4: aload 0
      // 0b5: fload 3
      // 0b6: aload 6
      // 0b8: ifnonnull 11a
      // 0bb: goto 0c9
      // 0be: ldc2_w 5655876099401757630
      // 0c1: lload 4
      // 0c3: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c8: athrow
      // 0c9: putfield a/Hh.F F
      // 0cc: aload 0
      // 0cd: fload 10
      // 0cf: putfield a/Hh.w F
      // 0d2: aload 0
      // 0d3: fload 11
      // 0d5: putfield a/Hh.Q F
      // 0d8: aload 0
      // 0d9: aload 9
      // 0db: ldc2_w 5650791958437950380
      // 0de: lload 4
      // 0e0: invokedynamic Ï (Ljava/lang/Object;JJ)F bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e5: fconst_0
      // 0e6: fcmpl
      // 0e7: ifle 11d
      // 0ea: goto 0f8
      // 0ed: ldc2_w 5655876099401757630
      // 0f0: lload 4
      // 0f2: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f7: athrow
      // 0f8: fload 10
      // 0fa: aload 9
      // 0fc: ldc2_w 5650791958437950380
      // 0ff: lload 4
      // 101: invokedynamic Ï (Ljava/lang/Object;JJ)F bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 106: fdiv
      // 107: fconst_0
      // 108: fconst_1
      // 109: invokestatic java/lang/Math.clamp (FFF)F
      // 10c: goto 11a
      // 10f: ldc2_w 5655876099401757630
      // 112: lload 4
      // 114: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 119: athrow
      // 11a: goto 11f
      // 11d: ldc NaN
      // 11f: putfield a/Hh.q F
      // 122: aload 0
      // 123: aload 9
      // 125: ldc2_w 5648329451544331679
      // 128: lload 4
      // 12a: invokedynamic Ï (Ljava/lang/Object;JJ)F bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12f: aload 6
      // 131: ifnonnull 169
      // 134: fconst_0
      // 135: fcmpl
      // 136: ifle 16c
      // 139: goto 147
      // 13c: ldc2_w 5655876099401757630
      // 13f: lload 4
      // 141: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 146: athrow
      // 147: fload 11
      // 149: aload 9
      // 14b: ldc2_w 5648329451544331679
      // 14e: lload 4
      // 150: invokedynamic Ï (Ljava/lang/Object;JJ)F bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 155: fdiv
      // 156: fconst_0
      // 157: fconst_1
      // 158: invokestatic java/lang/Math.clamp (FFF)F
      // 15b: goto 169
      // 15e: ldc2_w 5655876099401757630
      // 161: lload 4
      // 163: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 168: athrow
      // 169: goto 16e
      // 16c: ldc NaN
      // 16e: putfield a/Hh.D F
      // 171: return
      // 172: iinc 7 1
      // 175: aload 6
      // 177: ifnull 023
      // 17a: return
      // try (58 -> 61): 62 a/Pl
      // try (59 -> 79): 80 a/Pl
      // try (66 -> 99): 100 a/Pl
      // try (84 -> 113): 114 a/Pl
      // try (120 -> 131): 132 a/Pl
      // try (128 -> 145): 146 a/Pl
   }

   public float k() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Hh.b J
      // 03: ldc2_w 548053670067
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -7928024684087936762
      // 0b: lload 1
      // 0c: invokedynamic Ð (JJ)[La/AY; bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 0
      // 12: getfield a/Hh.E La/OB;
      // 15: astore 4
      // 17: astore 3
      // 18: aload 4
      // 1a: ifnull 45
      // 1d: aload 0
      // 1e: aload 3
      // 1f: ifnonnull 57
      // 22: goto 2f
      // 25: ldc2_w -7928366668224828357
      // 28: lload 1
      // 29: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e: athrow
      // 2f: getfield a/Hh.q F
      // 32: invokestatic java/lang/Float.isNaN (F)Z
      // 35: ifeq 56
      // 38: goto 45
      // 3b: ldc2_w -7928366668224828357
      // 3e: lload 1
      // 3f: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44: athrow
      // 45: aload 0
      // 46: getfield a/Hh.w F
      // 49: goto 66
      // 4c: ldc2_w -7928366668224828357
      // 4f: lload 1
      // 50: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55: athrow
      // 56: aload 0
      // 57: getfield a/Hh.q F
      // 5a: aload 4
      // 5c: ldc2_w -7931163823928759255
      // 5f: lload 1
      // 60: invokedynamic Ï (Ljava/lang/Object;JJ)F bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 65: fmul
      // 66: freturn
      // try (11 -> 16): 17 a/Pl
      // try (13 -> 24): 25 a/Pl
      // try (21 -> 32): 32 a/Pl
   }

   public float N() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Hh.b J
      // 03: ldc2_w 36763314058661
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -4832399105552165872
      // 0b: lload 1
      // 0c: invokedynamic Ð (JJ)[La/AY; bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 0
      // 12: getfield a/Hh.E La/OB;
      // 15: astore 4
      // 17: astore 3
      // 18: aload 4
      // 1a: ifnull 45
      // 1d: aload 0
      // 1e: aload 3
      // 1f: ifnonnull 57
      // 22: goto 2f
      // 25: ldc2_w -4832668520848015059
      // 28: lload 1
      // 29: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e: athrow
      // 2f: getfield a/Hh.D F
      // 32: invokestatic java/lang/Float.isNaN (F)Z
      // 35: ifeq 56
      // 38: goto 45
      // 3b: ldc2_w -4832668520848015059
      // 3e: lload 1
      // 3f: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44: athrow
      // 45: aload 0
      // 46: getfield a/Hh.Q F
      // 49: goto 66
      // 4c: ldc2_w -4832668520848015059
      // 4f: lload 1
      // 50: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55: athrow
      // 56: aload 0
      // 57: getfield a/Hh.D F
      // 5a: aload 4
      // 5c: ldc2_w -4831876996478814452
      // 5f: lload 1
      // 60: invokedynamic Ï (Ljava/lang/Object;JJ)F bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 65: fmul
      // 66: freturn
      // try (11 -> 16): 17 a/Pl
      // try (13 -> 24): 25 a/Pl
      // try (21 -> 32): 32 a/Pl
   }

   public boolean m() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Hh.b J
      // 03: ldc2_w 68857717836459
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 279717211200580382
      // 0b: lload 1
      // 0c: invokedynamic Ð (JJ)[La/AY; bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: aload 0
      // 13: aload 3
      // 14: ifnonnull 38
      // 17: getfield a/Hh.a La/y3;
      // 1a: ifnull 5e
      // 1d: goto 2a
      // 20: ldc2_w 279494044213444131
      // 23: lload 1
      // 24: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: athrow
      // 2a: aload 0
      // 2b: goto 38
      // 2e: ldc2_w 279494044213444131
      // 31: lload 1
      // 32: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: athrow
      // 38: getfield a/Hh.a La/y3;
      // 3b: ldc2_w 287387097782540704
      // 3e: lload 1
      // 3f: invokedynamic Ï (Ljava/lang/Object;JJ)F bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44: fconst_0
      // 45: fcmpl
      // 46: aload 3
      // 47: ifnonnull 5b
      // 4a: ifne 5e
      // 4d: goto 5a
      // 50: ldc2_w 279494044213444131
      // 53: lload 1
      // 54: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 59: athrow
      // 5a: bipush 1
      // 5b: goto 5f
      // 5e: bipush 0
      // 5f: ireturn
      // try (8 -> 13): 14 a/Pl
      // try (11 -> 19): 20 a/Pl
      // try (24 -> 33): 34 a/Pl
   }

   public boolean C(float var1, float var2) {
      long var3 = b ^ 107083115806309L;
      long var5 = var3 ^ 102137619130203L;
      float var8 = var1 - this.i;
      AY[] var10000 = b<"Ð">(-635114654146256944L, var3);
      float var9 = var2 - this.F;
      AY[] var7 = var10000;
      float var10 = b<"Ï">(b<"Ï">(this, new Object[]{var5}, -633155598814373363L, var3), -634058879906337426L, var3);

      try {
         float var13;
         int var12 = (var13 = var8 * var8 + var9 * var9 - var10 * var10) == 0.0F ? 0 : (var13 < 0.0F ? -1 : 1);
         if (var7 != null) {
            return (boolean)var12;
         }

         if (var12 >= 0) {
            return true;
         }
      } catch (Pl var11) {
         throw b<"Ð">(var11, -635384000756184339L, var3);
      }

      return false;
   }

   public void M() {
      long var1 = b ^ 97683913383318L;
      long var3 = var1 ^ 47284325850979L;
      this.d = (boolean)a<"h">(32425, 4280250948536174121L ^ var1);
      this.j = k;
      b<"Ï">(
         b<"Ï">(b<"Ï">(this, new Object[]{var3}, -3108342947992669463L, var1), -3115455852564488271L, var1),
         b<"ë">(-3114294859219735322L, var1),
         true,
         -3116284259966192705L,
         var1
      );
   }

   public @Nullable OB r() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/Hh.b J
      // 003: ldc2_w 139151763490652
      // 006: lxor
      // 007: lstore 1
      // 008: ldc2_w 1015141138674050793
      // 00b: lload 1
      // 00c: invokedynamic Ð (JJ)[La/AY; bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: aload 0
      // 012: getfield a/Hh.a La/y3;
      // 015: astore 4
      // 017: astore 3
      // 018: aload 0
      // 019: getfield a/Hh.d Z
      // 01c: ifeq 031
      // 01f: aload 4
      // 021: ifnonnull 03d
      // 024: goto 031
      // 027: ldc2_w 1015480853860250580
      // 02a: lload 1
      // 02b: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 030: athrow
      // 031: aconst_null
      // 032: areturn
      // 033: ldc2_w 1015480853860250580
      // 036: lload 1
      // 037: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03c: athrow
      // 03d: bipush 0
      // 03e: istore 5
      // 040: iload 5
      // 042: aload 0
      // 043: getfield a/Hh.x La/tO;
      // 046: ldc2_w 1011657808520075674
      // 049: lload 1
      // 04a: invokedynamic Ï (Ljava/lang/Object;JJ)I bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04f: if_icmpge 1a0
      // 052: aload 0
      // 053: getfield a/Hh.x La/tO;
      // 056: iload 5
      // 058: ldc2_w 1011591610098203663
      // 05b: lload 1
      // 05c: invokedynamic Ï (Ljava/lang/Object;IJJ)La/OB; bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 061: astore 6
      // 063: aload 3
      // 064: ifnonnull 19c
      // 067: aload 6
      // 069: aload 0
      // 06a: getfield a/Hh.E La/OB;
      // 06d: if_acmpeq 199
      // 070: goto 07d
      // 073: ldc2_w 1015480853860250580
      // 076: lload 1
      // 077: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07c: athrow
      // 07d: aload 0
      // 07e: getfield a/Hh.x La/tO;
      // 081: iload 5
      // 083: ldc2_w 1012008149369195975
      // 086: lload 1
      // 087: invokedynamic Ï (Ljava/lang/Object;IJJ)Z bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08c: ifne 199
      // 08f: goto 09c
      // 092: ldc2_w 1015480853860250580
      // 095: lload 1
      // 096: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09b: athrow
      // 09c: aload 6
      // 09e: aload 3
      // 09f: ifnonnull 0e8
      // 0a2: goto 0af
      // 0a5: ldc2_w 1015480853860250580
      // 0a8: lload 1
      // 0a9: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ae: athrow
      // 0af: ldc2_w 1014564297063999958
      // 0b2: lload 1
      // 0b3: invokedynamic Ï (Ljava/lang/Object;JJ)La/cJ; bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b8: ifnonnull 0d9
      // 0bb: goto 0c8
      // 0be: ldc2_w 1015480853860250580
      // 0c1: lload 1
      // 0c2: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c7: athrow
      // 0c8: aload 3
      // 0c9: ifnull 199
      // 0cc: goto 0d9
      // 0cf: ldc2_w 1015480853860250580
      // 0d2: lload 1
      // 0d3: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d8: athrow
      // 0d9: aload 6
      // 0db: goto 0e8
      // 0de: ldc2_w 1015480853860250580
      // 0e1: lload 1
      // 0e2: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e7: athrow
      // 0e8: aload 6
      // 0ea: ldc2_w 1009270811383149510
      // 0ed: lload 1
      // 0ee: invokedynamic Ï (Ljava/lang/Object;JJ)F bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f3: fconst_2
      // 0f4: fdiv
      // 0f5: aload 6
      // 0f7: ldc2_w 1011311664124331509
      // 0fa: lload 1
      // 0fb: invokedynamic Ï (Ljava/lang/Object;JJ)F bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 100: fconst_2
      // 101: fdiv
      // 102: ldc2_w 1012792003020563281
      // 105: lload 1
      // 106: invokedynamic Ï (Ljava/lang/Object;FFJJ)La/y3; bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10b: astore 7
      // 10d: aload 3
      // 10e: ifnonnull 19c
      // 111: aload 7
      // 113: ifnull 199
      // 116: goto 123
      // 119: ldc2_w 1015480853860250580
      // 11c: lload 1
      // 11d: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 122: athrow
      // 123: aload 7
      // 125: aload 3
      // 126: ifnonnull 17b
      // 129: goto 136
      // 12c: ldc2_w 1015480853860250580
      // 12f: lload 1
      // 130: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 135: athrow
      // 136: ldc2_w 1012182738861845492
      // 139: lload 1
      // 13a: invokedynamic Ï (Ljava/lang/Object;JJ)La/_E; bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13f: aload 4
      // 141: ldc2_w 1012182738861845492
      // 144: lload 1
      // 145: invokedynamic Ï (Ljava/lang/Object;JJ)La/_E; bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14a: ldc2_w 1011937604861028572
      // 14d: lload 1
      // 14e: invokedynamic Ï (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 153: ifeq 199
      // 156: goto 163
      // 159: ldc2_w 1015480853860250580
      // 15c: lload 1
      // 15d: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 162: athrow
      // 163: aload 7
      // 165: ldc2_w 1013096628638121179
      // 168: lload 1
      // 169: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16e: goto 17b
      // 171: ldc2_w 1015480853860250580
      // 174: lload 1
      // 175: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17a: athrow
      // 17b: aload 4
      // 17d: ldc2_w 1013096628638121179
      // 180: lload 1
      // 181: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 186: invokevirtual java/lang/Object.equals (Ljava/lang/Object;)Z
      // 189: ifeq 199
      // 18c: aload 6
      // 18e: areturn
      // 18f: ldc2_w 1015480853860250580
      // 192: lload 1
      // 193: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 198: athrow
      // 199: iinc 5 1
      // 19c: aload 3
      // 19d: ifnull 040
      // 1a0: aconst_null
      // 1a1: areturn
      // try (11 -> 16): 17 a/Pl
      // try (14 -> 23): 23 a/Pl
      // try (43 -> 49): 50 a/Pl
      // try (45 -> 61): 62 a/Pl
      // try (54 -> 69): 70 a/Pl
      // try (66 -> 78): 79 a/Pl
      // try (74 -> 85): 86 a/Pl
      // try (83 -> 91): 92 a/Pl
      // try (112 -> 116): 117 a/Pl
      // try (114 -> 124): 125 a/Pl
      // try (121 -> 140): 141 a/Pl
      // try (129 -> 149): 150 a/Pl
      // try (154 -> 162): 162 a/Pl
   }

   public void f(OB param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/Hh.b J
      // 003: ldc2_w 111386136880404
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -1414523098958625631
      // 00b: lload 2
      // 00c: invokedynamic Ð (JJ)[La/AY; bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: aload 0
      // 012: getfield a/Hh.E La/OB;
      // 015: astore 5
      // 017: astore 4
      // 019: aload 5
      // 01b: aload 4
      // 01d: ifnonnull 05c
      // 020: ifnull 05b
      // 023: goto 030
      // 026: ldc2_w -1414220769315188324
      // 029: lload 2
      // 02a: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02f: athrow
      // 030: aload 5
      // 032: ldc2_w -1422696641310136525
      // 035: lload 2
      // 036: invokedynamic Ï (Ljava/lang/Object;JJ)La/C0; bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03b: ldc2_w -1421465353979177884
      // 03e: lload 2
      // 03f: invokedynamic ë (JJ)La/CD; bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 044: bipush 0
      // 045: ldc2_w -1422426784808776899
      // 048: lload 2
      // 049: invokedynamic Ï (Ljava/lang/Object;Ljava/lang/Object;ZJJ)V bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04e: goto 05b
      // 051: ldc2_w -1414220769315188324
      // 054: lload 2
      // 055: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05a: athrow
      // 05b: aload 1
      // 05c: aload 1
      // 05d: ldc2_w -1420395624740138610
      // 060: lload 2
      // 061: invokedynamic Ï (Ljava/lang/Object;JJ)F bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 066: fconst_2
      // 067: fdiv
      // 068: aload 1
      // 069: ldc2_w -1422858921925220419
      // 06c: lload 2
      // 06d: invokedynamic Ï (Ljava/lang/Object;JJ)F bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 072: fconst_2
      // 073: fdiv
      // 074: ldc2_w -1421392329073999591
      // 077: lload 2
      // 078: invokedynamic Ï (Ljava/lang/Object;FFJJ)La/y3; bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07d: astore 6
      // 07f: aload 0
      // 080: aload 1
      // 081: putfield a/Hh.E La/OB;
      // 084: aload 0
      // 085: aload 6
      // 087: aload 4
      // 089: ifnonnull 09e
      // 08c: ifnull 0a1
      // 08f: goto 09c
      // 092: ldc2_w -1414220769315188324
      // 095: lload 2
      // 096: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09b: athrow
      // 09c: aload 6
      // 09e: goto 0a5
      // 0a1: aload 0
      // 0a2: getfield a/Hh.a La/y3;
      // 0a5: putfield a/Hh.a La/y3;
      // 0a8: aload 0
      // 0a9: ldc_w 0.5
      // 0ac: putfield a/Hh.q F
      // 0af: aload 0
      // 0b0: ldc_w 0.5
      // 0b3: putfield a/Hh.D F
      // 0b6: aload 0
      // 0b7: aload 1
      // 0b8: ldc2_w -1420395624740138610
      // 0bb: lload 2
      // 0bc: invokedynamic Ï (Ljava/lang/Object;JJ)F bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c1: fconst_2
      // 0c2: fdiv
      // 0c3: putfield a/Hh.w F
      // 0c6: aload 0
      // 0c7: aload 1
      // 0c8: ldc2_w -1422858921925220419
      // 0cb: lload 2
      // 0cc: invokedynamic Ï (Ljava/lang/Object;JJ)F bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d1: fconst_2
      // 0d2: fdiv
      // 0d3: putfield a/Hh.Q F
      // 0d6: aload 0
      // 0d7: getstatic a/Hh.k J
      // 0da: putfield a/Hh.j J
      // 0dd: aload 1
      // 0de: ldc2_w -1422696641310136525
      // 0e1: lload 2
      // 0e2: invokedynamic Ï (Ljava/lang/Object;JJ)La/C0; bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e7: ldc2_w -1421465353979177884
      // 0ea: lload 2
      // 0eb: invokedynamic ë (JJ)La/CD; bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f0: bipush 1
      // 0f1: ldc2_w -1422426784808776899
      // 0f4: lload 2
      // 0f5: invokedynamic Ï (Ljava/lang/Object;Ljava/lang/Object;ZJJ)V bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fa: aload 4
      // 0fc: ifnull 130
      // 0ff: ldc2_w -1421833827626877293
      // 102: lload 2
      // 103: invokedynamic Ð (JJ)Z bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 108: ifeq 126
      // 10b: goto 118
      // 10e: ldc2_w -1414220769315188324
      // 111: lload 2
      // 112: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 117: athrow
      // 118: bipush 0
      // 119: goto 127
      // 11c: ldc2_w -1414220769315188324
      // 11f: lload 2
      // 120: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 125: athrow
      // 126: bipush 1
      // 127: ldc2_w -1421360330718628701
      // 12a: lload 2
      // 12b: invokedynamic Ð (ZJJ)V bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 130: return
      // try (11 -> 15): 16 a/Pl
      // try (14 -> 31): 32 a/Pl
      // try (53 -> 61): 62 a/Pl
      // try (70 -> 113): 114 a/Pl
      // try (109 -> 120): 120 a/Pl
   }

   public void u(float param1, float param2, long param3, boolean param5) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/Hh.b J
      // 003: ldc2_w 10149653701574
      // 006: lxor
      // 007: lstore 6
      // 009: lload 6
      // 00b: dup2
      // 00c: ldc2_w 17693571981748
      // 00f: lxor
      // 010: lstore 8
      // 012: dup2
      // 013: ldc2_w 135161899901235
      // 016: lxor
      // 017: lstore 10
      // 019: dup2
      // 01a: ldc2_w 57981405592312
      // 01d: lxor
      // 01e: lstore 12
      // 020: pop2
      // 021: ldc2_w 3066096790997779059
      // 024: lload 6
      // 026: invokedynamic Ð (JJ)[La/AY; bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02b: astore 14
      // 02d: iload 5
      // 02f: dup
      // 030: istore 21
      // 032: aload 14
      // 034: ifnonnull 07f
      // 037: ifne 060
      // 03a: goto 048
      // 03d: ldc2_w 3066319957045466958
      // 040: lload 6
      // 042: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 047: athrow
      // 048: iload 21
      // 04a: sipush 18351
      // 04d: ldc2_w 8451280651480514937
      // 050: lload 6
      // 052: lxor
      // 053: invokedynamic h (IJ)I bsm=a/Hh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 058: ixor
      // 059: istore 22
      // 05b: aload 14
      // 05d: ifnull 36e
      // 060: iload 21
      // 062: sipush 14935
      // 065: ldc2_w 1499832444381478019
      // 068: lload 6
      // 06a: lxor
      // 06b: invokedynamic h (IJ)I bsm=a/Hh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 070: ixor
      // 071: goto 07f
      // 074: ldc2_w 3066319957045466958
      // 077: lload 6
      // 079: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07e: athrow
      // 07f: istore 22
      // 081: aload 14
      // 083: ifnull 36e
      // 086: aload 0
      // 087: getfield a/Hh.j J
      // 08a: aload 0
      // 08b: getfield a/Hh.x La/tO;
      // 08e: ldc2_w 3068769214075748265
      // 091: lload 6
      // 093: invokedynamic Ï (Ljava/lang/Object;JJ)J bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 098: lcmp
      // 099: dup
      // 09a: aload 14
      // 09c: ifnonnull 0e8
      // 09f: goto 0ad
      // 0a2: ldc2_w 3066319957045466958
      // 0a5: lload 6
      // 0a7: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ac: athrow
      // 0ad: istore 21
      // 0af: ifne 0ca
      // 0b2: iload 21
      // 0b4: sipush 220
      // 0b7: ldc2_w 6786802828329387533
      // 0ba: lload 6
      // 0bc: lxor
      // 0bd: invokedynamic h (IJ)I bsm=a/Hh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c2: ixor
      // 0c3: istore 22
      // 0c5: aload 14
      // 0c7: ifnull 36e
      // 0ca: iload 21
      // 0cc: sipush 4227
      // 0cf: ldc2_w 1493642037764658772
      // 0d2: lload 6
      // 0d4: lxor
      // 0d5: invokedynamic h (IJ)I bsm=a/Hh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0da: goto 0e8
      // 0dd: ldc2_w 3066319957045466958
      // 0e0: lload 6
      // 0e2: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e7: athrow
      // 0e8: ixor
      // 0e9: istore 22
      // 0eb: aload 14
      // 0ed: ifnull 36e
      // 0f0: return
      // 0f1: ldc2_w 3066319957045466958
      // 0f4: lload 6
      // 0f6: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fb: athrow
      // 0fc: aload 0
      // 0fd: aload 0
      // 0fe: getfield a/Hh.x La/tO;
      // 101: ldc2_w 3068769214075748265
      // 104: lload 6
      // 106: invokedynamic Ï (Ljava/lang/Object;JJ)J bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10b: putfield a/Hh.j J
      // 10e: aload 14
      // 110: aconst_null
      // 111: astore 15
      // 113: bipush -1
      // 114: istore 16
      // 116: aload 0
      // 117: getfield a/Hh.x La/tO;
      // 11a: fload 1
      // 11b: fload 2
      // 11c: ldc2_w 3067746824567156572
      // 11f: lload 6
      // 121: invokedynamic Ï (Ljava/lang/Object;FFJJ)I bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 126: istore 17
      // 128: ifnonnull 15c
      // 12b: iload 17
      // 12d: iflt 342
      // 130: goto 13e
      // 133: ldc2_w 3066319957045466958
      // 136: lload 6
      // 138: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13d: athrow
      // 13e: aload 0
      // 13f: getfield a/Hh.e La/CPg;
      // 142: iload 17
      // 144: ldc2_w 3066242123821745745
      // 147: lload 6
      // 149: invokedynamic Ï (Ljava/lang/Object;IJJ)V bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14e: goto 15c
      // 151: ldc2_w 3066319957045466958
      // 154: lload 6
      // 156: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15b: athrow
      // 15c: bipush 0
      // 15d: istore 18
      // 15f: iload 18
      // 161: aload 0
      // 162: getfield a/Hh.e La/CPg;
      // 165: ldc2_w 3068272682778054588
      // 168: lload 6
      // 16a: invokedynamic Ï (Ljava/lang/Object;JJ)I bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16f: if_icmpge 342
      // 172: aload 15
      // 174: aload 14
      // 176: ifnonnull 1a8
      // 179: ifnonnull 342
      // 17c: goto 18a
      // 17f: ldc2_w 3066319957045466958
      // 182: lload 6
      // 184: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 189: athrow
      // 18a: aload 0
      // 18b: getfield a/Hh.e La/CPg;
      // 18e: iload 18
      // 190: ldc2_w 3067903393720531931
      // 193: lload 6
      // 195: invokedynamic Ï (Ljava/lang/Object;IJJ)La/OB; bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19a: goto 1a8
      // 19d: ldc2_w 3066319957045466958
      // 1a0: lload 6
      // 1a2: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a7: athrow
      // 1a8: astore 19
      // 1aa: aload 14
      // 1ac: aload 0
      // 1ad: getfield a/Hh.e La/CPg;
      // 1b0: iload 18
      // 1b2: ldc2_w 3069179995228638759
      // 1b5: lload 6
      // 1b7: invokedynamic Ï (Ljava/lang/Object;IJJ)I bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bc: istore 20
      // 1be: ifnonnull 33d
      // 1c1: aload 0
      // 1c2: getfield a/Hh.p La/iF;
      // 1c5: aload 0
      // 1c6: lload 12
      // 1c8: bipush 1
      // 1c9: anewarray 4
      // 1cc: dup_x2
      // 1cd: dup_x2
      // 1ce: pop
      // 1cf: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1d2: bipush 0
      // 1d3: swap
      // 1d4: aastore
      // 1d5: ldc2_w 3068635838730094510
      // 1d8: lload 6
      // 1da: invokedynamic Ï (Ljava/lang/Object;Ljava/lang/Object;JJ)La/y3; bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1df: fload 1
      // 1e0: fload 2
      // 1e1: aload 0
      // 1e2: getfield a/Hh.x La/tO;
      // 1e5: iload 20
      // 1e7: fload 1
      // 1e8: fload 2
      // 1e9: ldc2_w 3068703857002213555
      // 1ec: lload 6
      // 1ee: invokedynamic Ï (Ljava/lang/Object;IFFJJ)F bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f3: aload 0
      // 1f4: getfield a/Hh.x La/tO;
      // 1f7: iload 20
      // 1f9: fload 1
      // 1fa: fload 2
      // 1fb: ldc2_w 3066130366789847005
      // 1fe: lload 6
      // 200: invokedynamic Ï (Ljava/lang/Object;IFFJJ)F bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 205: lload 3
      // 206: bipush 6
      // 208: anewarray 4
      // 20b: dup_x2
      // 20c: dup_x2
      // 20d: pop
      // 20e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 211: bipush 5
      // 212: swap
      // 213: aastore
      // 214: dup_x1
      // 215: swap
      // 216: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 219: bipush 4
      // 21a: swap
      // 21b: aastore
      // 21c: dup_x1
      // 21d: swap
      // 21e: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 221: bipush 3
      // 222: swap
      // 223: aastore
      // 224: dup_x1
      // 225: swap
      // 226: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 229: bipush 2
      // 22a: swap
      // 22b: aastore
      // 22c: dup_x1
      // 22d: swap
      // 22e: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 231: bipush 1
      // 232: swap
      // 233: aastore
      // 234: dup_x1
      // 235: swap
      // 236: bipush 0
      // 237: swap
      // 238: aastore
      // 239: ldc2_w 3067122297787392872
      // 23c: lload 6
      // 23e: invokedynamic Ï (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 243: aload 0
      // 244: getfield a/Hh.p La/iF;
      // 247: aload 0
      // 248: ldc2_w 3065884326878608434
      // 24b: lload 6
      // 24d: invokedynamic Ï (Ljava/lang/Object;JJ)F bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 252: aload 0
      // 253: ldc2_w 3067537034581584730
      // 256: lload 6
      // 258: invokedynamic Ï (Ljava/lang/Object;JJ)F bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25d: aload 0
      // 25e: lload 10
      // 260: bipush 1
      // 261: anewarray 4
      // 264: dup_x2
      // 265: dup_x2
      // 266: pop
      // 267: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 26a: bipush 0
      // 26b: swap
      // 26c: aastore
      // 26d: ldc2_w 3066005088989056185
      // 270: lload 6
      // 272: invokedynamic Ï (Ljava/lang/Object;Ljava/lang/Object;JJ)La/OB; bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 277: ldc2_w 3070278199172110172
      // 27a: lload 6
      // 27c: invokedynamic Ï (Ljava/lang/Object;JJ)F bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 281: aload 0
      // 282: lload 10
      // 284: bipush 1
      // 285: anewarray 4
      // 288: dup_x2
      // 289: dup_x2
      // 28a: pop
      // 28b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 28e: bipush 0
      // 28f: swap
      // 290: aastore
      // 291: ldc2_w 3066005088989056185
      // 294: lload 6
      // 296: invokedynamic Ï (Ljava/lang/Object;Ljava/lang/Object;JJ)La/OB; bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29b: ldc2_w 3067673915912954223
      // 29e: lload 6
      // 2a0: invokedynamic Ï (Ljava/lang/Object;JJ)F bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a5: bipush 4
      // 2a6: anewarray 4
      // 2a9: dup_x1
      // 2aa: swap
      // 2ab: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 2ae: bipush 3
      // 2af: swap
      // 2b0: aastore
      // 2b1: dup_x1
      // 2b2: swap
      // 2b3: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 2b6: bipush 2
      // 2b7: swap
      // 2b8: aastore
      // 2b9: dup_x1
      // 2ba: swap
      // 2bb: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 2be: bipush 1
      // 2bf: swap
      // 2c0: aastore
      // 2c1: dup_x1
      // 2c2: swap
      // 2c3: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 2c6: bipush 0
      // 2c7: swap
      // 2c8: aastore
      // 2c9: ldc2_w 3068321988091192940
      // 2cc: lload 6
      // 2ce: invokedynamic Ï (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d3: aload 19
      // 2d5: ldc2_w 3066392174743850316
      // 2d8: lload 6
      // 2da: invokedynamic Ï (Ljava/lang/Object;JJ)La/cJ; bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2df: ifnull 33a
      // 2e2: goto 2f0
      // 2e5: ldc2_w 3066319957045466958
      // 2e8: lload 6
      // 2ea: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ef: athrow
      // 2f0: aload 19
      // 2f2: aload 14
      // 2f4: ifnonnull 334
      // 2f7: goto 305
      // 2fa: ldc2_w 3066319957045466958
      // 2fd: lload 6
      // 2ff: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 304: athrow
      // 305: aload 0
      // 306: getfield a/Hh.p La/iF;
      // 309: ldc2_w 3065946783495926979
      // 30c: lload 6
      // 30e: invokedynamic Ï (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 313: ifeq 33a
      // 316: goto 324
      // 319: ldc2_w 3066319957045466958
      // 31c: lload 6
      // 31e: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 323: athrow
      // 324: aload 19
      // 326: goto 334
      // 329: ldc2_w 3066319957045466958
      // 32c: lload 6
      // 32e: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 333: athrow
      // 334: astore 15
      // 336: iload 20
      // 338: istore 16
      // 33a: iinc 18 1
      // 33d: aload 14
      // 33f: ifnull 15f
      // 342: aload 0
      // 343: lload 8
      // 345: aload 15
      // 347: iload 16
      // 349: bipush 3
      // 34a: anewarray 4
      // 34d: dup_x1
      // 34e: swap
      // 34f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 352: bipush 2
      // 353: swap
      // 354: aastore
      // 355: dup_x1
      // 356: swap
      // 357: bipush 1
      // 358: swap
      // 359: aastore
      // 35a: dup_x2
      // 35b: dup_x2
      // 35c: pop
      // 35d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 360: bipush 0
      // 361: swap
      // 362: aastore
      // 363: ldc2_w 3070245997810149793
      // 366: lload 6
      // 368: invokedynamic Ï (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36d: return
      // 36e: iload 22
      // 370: iload 21
      // 372: ixor
      // 373: sipush 220
      // 376: ldc2_w 6786802828329387533
      // 379: lload 6
      // 37b: lxor
      // 37c: invokedynamic h (IJ)I bsm=a/Hh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 381: ixor
      // 382: tableswitch 30 0 3 -658 -764 -646 -646
      // 3a0: aconst_null
      // 3a1: athrow
      // try (25 -> 28): 29 a/Pl
      // try (41 -> 50): 51 a/Pl
      // try (56 -> 69): 70 a/Pl
      // try (84 -> 92): 93 a/Pl
      // try (99 -> 102): 102 a/Pl
      // try (126 -> 129): 130 a/Pl
      // try (127 -> 140): 141 a/Pl
      // try (154 -> 158): 159 a/Pl
      // try (157 -> 169): 170 a/Pl
      // try (183 -> 338): 339 a/Pl
      // try (184 -> 346): 347 a/Pl
      // try (343 -> 357): 358 a/Pl
      // try (351 -> 363): 364 a/Pl
   }

   public void P(float param1, float param2, long param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/Hh.b J
      // 003: ldc2_w 44710700577191
      // 006: lxor
      // 007: lstore 5
      // 009: lload 5
      // 00b: dup2
      // 00c: ldc2_w 100592276730706
      // 00f: lxor
      // 010: lstore 7
      // 012: dup2
      // 013: ldc2_w 56334965294274
      // 016: lxor
      // 017: lstore 9
      // 019: dup2
      // 01a: ldc2_w 41131884603024
      // 01d: lxor
      // 01e: lstore 11
      // 020: dup2
      // 021: ldc2_w 23274343458969
      // 024: lxor
      // 025: lstore 13
      // 027: pop2
      // 028: ldc2_w 4102171610600919058
      // 02b: lload 5
      // 02d: invokedynamic Ð (JJ)[La/AY; bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 032: aload 0
      // 033: fload 1
      // 034: fload 2
      // 035: lload 3
      // 036: bipush 1
      // 037: ldc2_w 4105606561638276255
      // 03a: lload 5
      // 03c: invokedynamic Ï (Ljava/lang/Object;FFJZJJ)V bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 041: aload 0
      // 042: getfield a/Hh.R I
      // 045: istore 16
      // 047: astore 15
      // 049: aload 0
      // 04a: lload 13
      // 04c: bipush 1
      // 04d: anewarray 4
      // 050: dup_x2
      // 051: dup_x2
      // 052: pop
      // 053: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 056: bipush 0
      // 057: swap
      // 058: aastore
      // 059: ldc2_w 4104148806879565263
      // 05c: lload 5
      // 05e: invokedynamic Ï (Ljava/lang/Object;Ljava/lang/Object;JJ)La/y3; bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 063: astore 17
      // 065: aload 15
      // 067: aload 0
      // 068: lload 7
      // 06a: bipush 1
      // 06b: anewarray 4
      // 06e: dup_x2
      // 06f: dup_x2
      // 070: pop
      // 071: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 074: bipush 0
      // 075: swap
      // 076: aastore
      // 077: ldc2_w 4102078817728175832
      // 07a: lload 5
      // 07c: invokedynamic Ï (Ljava/lang/Object;Ljava/lang/Object;JJ)La/OB; bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 081: astore 18
      // 083: aload 0
      // 084: ldc2_w 4101956946396278355
      // 087: lload 5
      // 089: invokedynamic Ï (Ljava/lang/Object;JJ)F bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08e: fstore 19
      // 090: aload 0
      // 091: ldc2_w 4103682230473931067
      // 094: lload 5
      // 096: invokedynamic Ï (Ljava/lang/Object;JJ)F bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09b: fstore 20
      // 09d: aload 0
      // 09e: lload 9
      // 0a0: bipush 1
      // 0a1: anewarray 4
      // 0a4: dup_x2
      // 0a5: dup_x2
      // 0a6: pop
      // 0a7: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0aa: bipush 0
      // 0ab: swap
      // 0ac: aastore
      // 0ad: ldc2_w 4104106306369691766
      // 0b0: lload 5
      // 0b2: invokedynamic Ï (Ljava/lang/Object;Ljava/lang/Object;JJ)La/OB; bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b7: astore 21
      // 0b9: ifnonnull 1d1
      // 0bc: aload 21
      // 0be: ifnonnull 0e6
      // 0c1: goto 0cf
      // 0c4: ldc2_w 4101899995308803375
      // 0c7: lload 5
      // 0c9: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ce: athrow
      // 0cf: aload 0
      // 0d0: ldc2_w 4103732991215120299
      // 0d3: lload 5
      // 0d5: invokedynamic Ï (Ljava/lang/Object;JJ)V bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0da: return
      // 0db: ldc2_w 4101899995308803375
      // 0de: lload 5
      // 0e0: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e5: athrow
      // 0e6: aload 0
      // 0e7: bipush 0
      // 0e8: lload 11
      // 0ea: bipush 2
      // 0eb: anewarray 4
      // 0ee: dup_x2
      // 0ef: dup_x2
      // 0f0: pop
      // 0f1: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0f4: bipush 1
      // 0f5: swap
      // 0f6: aastore
      // 0f7: dup_x1
      // 0f8: swap
      // 0f9: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 0fc: bipush 0
      // 0fd: swap
      // 0fe: aastore
      // 0ff: ldc2_w 4103920605626645813
      // 102: lload 5
      // 104: invokedynamic Ï (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 109: aload 0
      // 10a: getfield a/Hh.p La/iF;
      // 10d: aload 17
      // 10f: fload 1
      // 110: fload 2
      // 111: aload 0
      // 112: getfield a/Hh.x La/tO;
      // 115: iload 16
      // 117: fload 1
      // 118: fload 2
      // 119: ldc2_w 4104776485130265298
      // 11c: lload 5
      // 11e: invokedynamic Ï (Ljava/lang/Object;IFFJJ)F bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 123: aload 0
      // 124: getfield a/Hh.x La/tO;
      // 127: iload 16
      // 129: fload 1
      // 12a: fload 2
      // 12b: ldc2_w 4101711376783775164
      // 12e: lload 5
      // 130: invokedynamic Ï (Ljava/lang/Object;IFFJJ)F bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 135: lload 3
      // 136: bipush 6
      // 138: anewarray 4
      // 13b: dup_x2
      // 13c: dup_x2
      // 13d: pop
      // 13e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 141: bipush 5
      // 142: swap
      // 143: aastore
      // 144: dup_x1
      // 145: swap
      // 146: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 149: bipush 4
      // 14a: swap
      // 14b: aastore
      // 14c: dup_x1
      // 14d: swap
      // 14e: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 151: bipush 3
      // 152: swap
      // 153: aastore
      // 154: dup_x1
      // 155: swap
      // 156: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 159: bipush 2
      // 15a: swap
      // 15b: aastore
      // 15c: dup_x1
      // 15d: swap
      // 15e: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 161: bipush 1
      // 162: swap
      // 163: aastore
      // 164: dup_x1
      // 165: swap
      // 166: bipush 0
      // 167: swap
      // 168: aastore
      // 169: ldc2_w 4103266257776685321
      // 16c: lload 5
      // 16e: invokedynamic Ï (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 173: aload 0
      // 174: getfield a/Hh.p La/iF;
      // 177: fload 19
      // 179: fload 20
      // 17b: aload 18
      // 17d: ldc2_w 4105858238512858429
      // 180: lload 5
      // 182: invokedynamic Ï (Ljava/lang/Object;JJ)F bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 187: aload 18
      // 189: ldc2_w 4103818013396251406
      // 18c: lload 5
      // 18e: invokedynamic Ï (Ljava/lang/Object;JJ)F bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 193: bipush 4
      // 194: anewarray 4
      // 197: dup_x1
      // 198: swap
      // 199: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 19c: bipush 3
      // 19d: swap
      // 19e: aastore
      // 19f: dup_x1
      // 1a0: swap
      // 1a1: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 1a4: bipush 2
      // 1a5: swap
      // 1a6: aastore
      // 1a7: dup_x1
      // 1a8: swap
      // 1a9: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 1ac: bipush 1
      // 1ad: swap
      // 1ae: aastore
      // 1af: dup_x1
      // 1b0: swap
      // 1b1: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 1b4: bipush 0
      // 1b5: swap
      // 1b6: aastore
      // 1b7: ldc2_w 4104467037984535565
      // 1ba: lload 5
      // 1bc: invokedynamic Ï (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c1: aload 21
      // 1c3: aload 0
      // 1c4: getfield a/Hh.p La/iF;
      // 1c7: ldc2_w 4104951650371114987
      // 1ca: lload 5
      // 1cc: invokedynamic Ï (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d1: ldc2_w 4104550414687353808
      // 1d4: lload 5
      // 1d6: invokedynamic Ð (JJ)Z bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1db: ifne 1fa
      // 1de: bipush 3
      // 1df: anewarray 476
      // 1e2: ldc2_w 4103395220632772939
      // 1e5: lload 5
      // 1e7: invokedynamic Ð (Ljava/lang/Object;JJ)V bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ec: goto 1fa
      // 1ef: ldc2_w 4101899995308803375
      // 1f2: lload 5
      // 1f4: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f9: athrow
      // 1fa: return
      // try (93 -> 96): 97 a/Pl
      // try (94 -> 106): 106 a/Pl
      // try (241 -> 250): 251 a/Pl
   }

   public void z() {
      long var1 = b ^ 81538798570504L;
      long var3 = var1 ^ 79072448076607L;
      Object[] var10004 = new Object[]{null, var3};
      var10004[0] = true;
      b<"Ï">(this, var10004, 386021552941629594L, var1);
   }

   private void c(Object[] param1) {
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
      // 00a: lstore 3
      // 00b: dup
      // 00c: bipush 0
      // 00d: aaload
      // 00e: checkcast java/lang/Boolean
      // 011: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 014: istore 2
      // 015: pop
      // 016: getstatic a/Hh.b J
      // 019: lload 3
      // 01a: lxor
      // 01b: lstore 3
      // 01c: lload 3
      // 01d: dup2
      // 01e: ldc2_w 36031269333768
      // 021: lxor
      // 022: lstore 5
      // 024: pop2
      // 025: ldc2_w 1668518386341347288
      // 028: lload 3
      // 029: invokedynamic Ð (JJ)[La/AY; bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02e: aload 0
      // 02f: lload 5
      // 031: bipush 1
      // 032: anewarray 4
      // 035: dup_x2
      // 036: dup_x2
      // 037: pop
      // 038: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 03b: bipush 0
      // 03c: swap
      // 03d: aastore
      // 03e: ldc2_w 1674957570592280508
      // 041: lload 3
      // 042: invokedynamic Ï (Ljava/lang/Object;Ljava/lang/Object;JJ)La/OB; bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 047: astore 8
      // 049: astore 7
      // 04b: aload 0
      // 04c: getfield a/Hh.E La/OB;
      // 04f: astore 9
      // 051: aload 7
      // 053: aload 0
      // 054: getfield a/Hh.d Z
      // 057: istore 10
      // 059: ifnonnull 0de
      // 05c: iload 10
      // 05e: ifeq 0c3
      // 061: goto 06e
      // 064: ldc2_w 1668288622150085349
      // 067: lload 3
      // 068: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06d: athrow
      // 06e: aload 9
      // 070: lconst_0
      // 071: lload 3
      // 072: lcmp
      // 073: ifge 0e0
      // 076: aload 7
      // 078: ifnonnull 0e0
      // 07b: goto 088
      // 07e: ldc2_w 1668288622150085349
      // 081: lload 3
      // 082: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 087: athrow
      // 088: ifnull 0c3
      // 08b: goto 098
      // 08e: ldc2_w 1668288622150085349
      // 091: lload 3
      // 092: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 097: athrow
      // 098: aload 9
      // 09a: ldc2_w 1673314778727619658
      // 09d: lload 3
      // 09e: invokedynamic Ï (Ljava/lang/Object;JJ)La/C0; bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a3: ldc2_w 1674405399972949789
      // 0a6: lload 3
      // 0a7: invokedynamic ë (JJ)La/CD; bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ac: bipush 0
      // 0ad: ldc2_w 1674169720373325892
      // 0b0: lload 3
      // 0b1: invokedynamic Ï (Ljava/lang/Object;Ljava/lang/Object;ZJJ)V bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b6: goto 0c3
      // 0b9: ldc2_w 1668288622150085349
      // 0bc: lload 3
      // 0bd: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c2: athrow
      // 0c3: aload 0
      // 0c4: sipush 7953
      // 0c7: ldc2_w 4419425168992805992
      // 0ca: lload 3
      // 0cb: lxor
      // 0cc: invokedynamic h (IJ)I bsm=a/Hh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d1: putfield a/Hh.d Z
      // 0d4: aload 0
      // 0d5: aconst_null
      // 0d6: putfield a/Hh.E La/OB;
      // 0d9: aload 0
      // 0da: aconst_null
      // 0db: putfield a/Hh.a La/y3;
      // 0de: aload 8
      // 0e0: aload 7
      // 0e2: ifnonnull 0f7
      // 0e5: ifnull 100
      // 0e8: goto 0f5
      // 0eb: ldc2_w 1668288622150085349
      // 0ee: lload 3
      // 0ef: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f4: athrow
      // 0f5: aload 8
      // 0f7: ldc2_w 1668200481576394224
      // 0fa: lload 3
      // 0fb: invokedynamic Ï (Ljava/lang/Object;JJ)V bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 100: iload 2
      // 101: lload 3
      // 102: lconst_0
      // 103: lcmp
      // 104: ifle 11e
      // 107: aload 7
      // 109: ifnonnull 11e
      // 10c: ifeq 18c
      // 10f: goto 11c
      // 112: ldc2_w 1668288622150085349
      // 115: lload 3
      // 116: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11b: athrow
      // 11c: iload 10
      // 11e: ifeq 18c
      // 121: aload 9
      // 123: lconst_0
      // 124: lload 3
      // 125: lcmp
      // 126: ifge 14d
      // 129: aload 7
      // 12b: ifnonnull 14d
      // 12e: goto 13b
      // 131: ldc2_w 1668288622150085349
      // 134: lload 3
      // 135: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13a: athrow
      // 13b: ifnull 18c
      // 13e: goto 14b
      // 141: ldc2_w 1668288622150085349
      // 144: lload 3
      // 145: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14a: athrow
      // 14b: aload 9
      // 14d: aload 7
      // 14f: ifnonnull 17a
      // 152: ldc2_w 1667793143964315879
      // 155: lload 3
      // 156: invokedynamic Ï (Ljava/lang/Object;JJ)La/cJ; bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15b: ifnull 18c
      // 15e: goto 16b
      // 161: ldc2_w 1668288622150085349
      // 164: lload 3
      // 165: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16a: athrow
      // 16b: aload 9
      // 16d: goto 17a
      // 170: ldc2_w 1668288622150085349
      // 173: lload 3
      // 174: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 179: athrow
      // 17a: ldc2_w 1674269997289254060
      // 17d: lload 3
      // 17e: invokedynamic y (Ljava/lang/Object;JJ)La/fL; bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 183: ldc2_w 1673900930429355823
      // 186: lload 3
      // 187: invokedynamic Ï (Ljava/lang/Object;JJ)V bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18c: return
      // try (50 -> 53): 54 a/Pl
      // try (51 -> 65): 66 a/Pl
      // try (58 -> 71): 72 a/Pl
      // try (70 -> 87): 88 a/Pl
      // try (106 -> 109): 110 a/Pl
      // try (118 -> 126): 127 a/Pl
      // try (132 -> 140): 141 a/Pl
      // try (133 -> 146): 147 a/Pl
      // try (152 -> 158): 159 a/Pl
      // try (154 -> 164): 165 a/Pl
   }

   private void F(Object @Nullable [] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 1
      // 01: dup
      // 02: bipush 2
      // 03: aaload
      // 04: checkcast java/lang/Integer
      // 07: invokevirtual java/lang/Integer.intValue ()I
      // 0a: istore 5
      // 0c: dup
      // 0d: bipush 1
      // 0e: aaload
      // 0f: checkcast a/OB
      // 12: astore 2
      // 13: dup
      // 14: bipush 0
      // 15: aaload
      // 16: checkcast java/lang/Long
      // 19: invokevirtual java/lang/Long.longValue ()J
      // 1c: lstore 3
      // 1d: pop
      // 1e: getstatic a/Hh.b J
      // 21: lload 3
      // 22: lxor
      // 23: lstore 3
      // 24: lload 3
      // 25: dup2
      // 26: ldc2_w 57360708157005
      // 29: lxor
      // 2a: lstore 6
      // 2c: pop2
      // 2d: ldc2_w 4783614794839435933
      // 30: lload 3
      // 31: invokedynamic Ð (JJ)[La/AY; bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36: astore 8
      // 38: aload 2
      // 39: aload 8
      // 3b: ifnonnull 7c
      // 3e: aload 0
      // 3f: getfield a/Hh.O La/OB;
      // 42: if_acmpne 63
      // 45: goto 52
      // 48: ldc2_w 4783921524710358944
      // 4b: lload 3
      // 4c: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51: athrow
      // 52: aload 0
      // 53: iload 5
      // 55: putfield a/Hh.R I
      // 58: return
      // 59: ldc2_w 4783921524710358944
      // 5c: lload 3
      // 5d: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 62: athrow
      // 63: aload 0
      // 64: lload 6
      // 66: bipush 1
      // 67: anewarray 4
      // 6a: dup_x2
      // 6b: dup_x2
      // 6c: pop
      // 6d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 70: bipush 0
      // 71: swap
      // 72: aastore
      // 73: ldc2_w 4790618235317869305
      // 76: lload 3
      // 77: invokedynamic Ï (Ljava/lang/Object;Ljava/lang/Object;JJ)La/OB; bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7c: astore 9
      // 7e: aload 0
      // 7f: aload 2
      // 80: putfield a/Hh.O La/OB;
      // 83: aload 0
      // 84: iload 5
      // 86: putfield a/Hh.R I
      // 89: aload 2
      // 8a: ldc2_w 8719569528686889451
      // 8d: lload 3
      // 8e: lcmp
      // 8f: iflt d3
      // 92: aload 8
      // 94: ifnonnull d3
      // 97: ifnull d1
      // 9a: goto a7
      // 9d: ldc2_w 4783921524710358944
      // a0: lload 3
      // a1: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a6: athrow
      // a7: aload 2
      // a8: ldc2_w 4791225283079883023
      // ab: lload 3
      // ac: invokedynamic Ï (Ljava/lang/Object;JJ)La/C0; bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b1: ldc2_w 4788828036624693224
      // b4: lload 3
      // b5: invokedynamic ë (JJ)La/CD; bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ba: bipush 1
      // bb: ldc2_w 4791491989314036993
      // be: lload 3
      // bf: invokedynamic Ï (Ljava/lang/Object;Ljava/lang/Object;ZJJ)V bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c4: goto d1
      // c7: ldc2_w 4783921524710358944
      // ca: lload 3
      // cb: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d0: athrow
      // d1: aload 9
      // d3: aload 8
      // d5: ifnonnull ea
      // d8: ifnull f3
      // db: goto e8
      // de: ldc2_w 4783921524710358944
      // e1: lload 3
      // e2: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e7: athrow
      // e8: aload 9
      // ea: ldc2_w 4783869065378613429
      // ed: lload 3
      // ee: invokedynamic Ï (Ljava/lang/Object;JJ)V bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // f3: return
      // try (33 -> 39): 40 a/Pl
      // try (36 -> 48): 48 a/Pl
      // try (67 -> 81): 82 a/Pl
      // try (80 -> 97): 98 a/Pl
      // try (103 -> 106): 107 a/Pl
   }

   private @Nullable OB I(Object[] param1) {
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
      // 0c: getstatic a/Hh.b J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: ldc2_w -5371155028346937974
      // 15: lload 2
      // 16: invokedynamic Ð (JJ)[La/AY; bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: astore 4
      // 1d: aload 4
      // 1f: aload 0
      // 20: getfield a/Hh.O La/OB;
      // 23: astore 5
      // 25: ifnonnull 7b
      // 28: aload 5
      // 2a: ifnull 65
      // 2d: goto 3a
      // 30: ldc2_w -5371415576716359497
      // 33: lload 2
      // 34: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39: athrow
      // 3a: aload 5
      // 3c: ldc2_w -5374244917478539752
      // 3f: lload 2
      // 40: invokedynamic Ï (Ljava/lang/Object;JJ)La/C0; bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45: ldc2_w -5376639347009994497
      // 48: lload 2
      // 49: invokedynamic ë (JJ)La/CD; bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e: bipush 0
      // 4f: ldc2_w -5374538001204932074
      // 52: lload 2
      // 53: invokedynamic Ï (Ljava/lang/Object;Ljava/lang/Object;ZJJ)V bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58: goto 65
      // 5b: ldc2_w -5371415576716359497
      // 5e: lload 2
      // 5f: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 64: athrow
      // 65: aload 0
      // 66: aconst_null
      // 67: putfield a/Hh.O La/OB;
      // 6a: aload 0
      // 6b: sipush 8140
      // 6e: ldc2_w 5596479928168056544
      // 71: lload 2
      // 72: lxor
      // 73: invokedynamic h (IJ)I bsm=a/Hh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 78: putfield a/Hh.R I
      // 7b: aload 5
      // 7d: areturn
      // try (20 -> 23): 24 a/Pl
      // try (21 -> 39): 40 a/Pl
   }

   private OB y(Object[] param1) {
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
      // 0c: getstatic a/Hh.b J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: ldc2_w 208778248096606746
      // 15: lload 2
      // 16: invokedynamic Ð (JJ)[La/AY; bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: aload 0
      // 1c: getfield a/Hh.E La/OB;
      // 1f: astore 5
      // 21: astore 4
      // 23: getstatic a/Hh.J Z
      // 26: ifne 62
      // 29: aload 5
      // 2b: aload 4
      // 2d: ifnonnull 64
      // 30: goto 3d
      // 33: ldc2_w 208447327929761575
      // 36: lload 2
      // 37: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c: athrow
      // 3d: ifnonnull 62
      // 40: goto 4d
      // 43: ldc2_w 208447327929761575
      // 46: lload 2
      // 47: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c: athrow
      // 4d: new java/lang/AssertionError
      // 50: dup
      // 51: getstatic a/Hh.c Ljava/lang/String;
      // 54: invokespecial java/lang/AssertionError.<init> (Ljava/lang/Object;)V
      // 57: athrow
      // 58: ldc2_w 208447327929761575
      // 5b: lload 2
      // 5c: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 61: athrow
      // 62: aload 5
      // 64: areturn
      // try (19 -> 24): 25 a/Pl
      // try (21 -> 30): 31 a/Pl
      // try (29 -> 40): 40 a/Pl
   }

   private y3 S(Object[] param1) {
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
      // 0c: getstatic a/Hh.b J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: ldc2_w -7408715077178428975
      // 15: lload 2
      // 16: invokedynamic Ð (JJ)[La/AY; bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: aload 0
      // 1c: getfield a/Hh.a La/y3;
      // 1f: astore 5
      // 21: astore 4
      // 23: getstatic a/Hh.J Z
      // 26: ifne 62
      // 29: aload 5
      // 2b: aload 4
      // 2d: ifnonnull 64
      // 30: goto 3d
      // 33: ldc2_w -7408487445572655892
      // 36: lload 2
      // 37: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c: athrow
      // 3d: ifnonnull 62
      // 40: goto 4d
      // 43: ldc2_w -7408487445572655892
      // 46: lload 2
      // 47: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c: athrow
      // 4d: new java/lang/AssertionError
      // 50: dup
      // 51: getstatic a/Hh.c Ljava/lang/String;
      // 54: invokespecial java/lang/AssertionError.<init> (Ljava/lang/Object;)V
      // 57: athrow
      // 58: ldc2_w -7408487445572655892
      // 5b: lload 2
      // 5c: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 61: athrow
      // 62: aload 5
      // 64: areturn
      // try (19 -> 24): 25 a/Pl
      // try (21 -> 30): 31 a/Pl
      // try (29 -> 40): 40 a/Pl
   }

   static {
      a();
      long var16 = b ^ 36503135155056L;
      Cipher var18;
      Cipher var10000 = var18 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var16 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var19 = 1; var19 < 8; var19++) {
         var10003[var19] = (byte)(var16 << var19 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var20 = var18.doFinal("O\u008cõD(\u008fyW\u0097¢¸\u0083+»hjU\u0087íò\u0096p¡\u0005".getBytes("ISO-8859-1"));
      String var31 = a(var20).intern();
      int var10001 = -1;
      c = var31;
      h = new HashMap(13);
      Cipher var5;
      var10000 = var5 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)(var16 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var6 = 1; var6 < 8; var6++) {
         var10003[var6] = (byte)(var16 << var6 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var11 = new long[7];
      int var8 = 0;
      String var9 = "®n¢¿9\u0017·Ë\u008aØrÞg\b³f°\u0093¦x\u001ewø`)[OÈx,1§¸\u000bÜÌ5j®ð";
      int var10 = "®n¢¿9\u0017·Ë\u008aØrÞg\b³f°\u0093¦x\u001ewø`)[OÈx,1§¸\u000bÜÌ5j®ð".length();
      byte var7 = 0;

      label56:
      while (true) {
         var10001 = var7;
         var7 += 8;
         byte[] var12 = var9.substring(var10001, var7).getBytes("ISO-8859-1");
         long[] var24 = var11;
         var10001 = var8++;
         long var33 = (var12[0] & 255L) << 56
            | (var12[1] & 255L) << 48
            | (var12[2] & 255L) << 40
            | (var12[3] & 255L) << 32
            | (var12[4] & 255L) << 24
            | (var12[5] & 255L) << 16
            | (var12[6] & 255L) << 8
            | var12[7] & 255L;
         byte var38 = -1;

         while (true) {
            long var13 = var33;
            byte[] var15 = var5.doFinal(
               new byte[]{
                  (byte)(var13 >>> 56),
                  (byte)(var13 >>> 48),
                  (byte)(var13 >>> 40),
                  (byte)(var13 >>> 32),
                  (byte)(var13 >>> 24),
                  (byte)(var13 >>> 16),
                  (byte)(var13 >>> 8),
                  (byte)var13
               }
            );
            long var41 = (var15[0] & 255L) << 56
               | (var15[1] & 255L) << 48
               | (var15[2] & 255L) << 40
               | (var15[3] & 255L) << 32
               | (var15[4] & 255L) << 24
               | (var15[5] & 255L) << 16
               | (var15[6] & 255L) << 8
               | var15[7] & 255L;
            switch (var38) {
               case 0:
                  var24[var10001] = var41;
                  if (var7 >= var10) {
                     f = var11;
                     g = new ConcurrentHashMap();
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var16 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var16 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var2 = 6720362133873568527L;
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
                     long var36 = (var4[0] & 255L) << 56
                        | (var4[1] & 255L) << 48
                        | (var4[2] & 255L) << 40
                        | (var4[3] & 255L) << 32
                        | (var4[4] & 255L) << 24
                        | (var4[5] & 255L) << 16
                        | (var4[6] & 255L) << 8
                        | var4[7] & 255L;
                     byte var30 = -1;
                     k = var36;

                     label39: {
                        try {
                           if (!Hh.class.desiredAssertionStatus()) {
                              var26 = true;
                              break label39;
                           }
                        } catch (Pl var21) {
                           throw a(var21);
                        }

                        var26 = false;
                     }

                     J = var26;
                     return;
                  }
                  break;
               default:
                  var24[var10001] = var41;
                  if (var7 < var10) {
                     continue label56;
                  }

                  var9 = "hD\u001d\u001b\u0081\r\u0083c\u0088É\u0091\u0011\u0016+y¹";
                  var10 = "hD\u001d\u001b\u0081\r\u0083c\u0088É\u0091\u0011\u0016+y¹".length();
                  var7 = 0;
            }

            byte var29 = var7;
            var7 += 8;
            var12 = var9.substring(var29, var7).getBytes("ISO-8859-1");
            var24 = var11;
            var10001 = var8++;
            var33 = (var12[0] & 255L) << 56
               | (var12[1] & 255L) << 48
               | (var12[2] & 255L) << 40
               | (var12[3] & 255L) << 32
               | (var12[4] & 255L) << 24
               | (var12[5] & 255L) << 16
               | (var12[6] & 255L) << 8
               | var12[7] & 255L;
            var38 = 0;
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

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 11336;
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
         throw new RuntimeException("a/Hh", var15);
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
         throw new RuntimeException("a/Hh" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (m[var4] != null) {
         return var4;
      }

      Object var5 = l[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 12;
         case 1 -> 10;
         case 2 -> 47;
         case 3 -> 24;
         case 4 -> 29;
         case 5 -> 23;
         case 6 -> 54;
         case 7 -> 48;
         case 8 -> 17;
         case 9 -> 58;
         case 10 -> 39;
         case 11 -> 25;
         case 12 -> 34;
         case 13 -> 32;
         case 14 -> 26;
         case 15 -> 41;
         case 16 -> 45;
         case 17 -> 16;
         case 18 -> 19;
         case 19 -> 63;
         case 20 -> 9;
         case 21 -> 59;
         case 22 -> 50;
         case 23 -> 4;
         case 24 -> 52;
         case 25 -> 7;
         case 26 -> 40;
         case 27 -> 44;
         case 28 -> 11;
         case 29 -> 13;
         case 30 -> 56;
         case 31 -> 33;
         case 32 -> 46;
         case 33 -> 55;
         case 34 -> 3;
         case 35 -> 0;
         case 36 -> 53;
         case 37 -> 31;
         case 38 -> 5;
         case 39 -> 15;
         case 40 -> 30;
         case 41 -> 21;
         case 42 -> 27;
         case 43 -> 42;
         case 44 -> 61;
         case 45 -> 37;
         case 46 -> 57;
         case 47 -> 18;
         case 48 -> 20;
         case 49 -> 28;
         case 50 -> 8;
         case 51 -> 6;
         case 52 -> 60;
         case 53 -> 35;
         case 54 -> 2;
         case 55 -> 14;
         case 56 -> 62;
         case 57 -> 36;
         case 58 -> 51;
         case 59 -> 22;
         case 60 -> 43;
         case 61 -> 1;
         case 62 -> 49;
         default -> 38;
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

      m[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      l[0] = "xv\u0003[";
      l[1] = "%}et\u0014zP]n{\u000551Sep\u0001oE";
      l[2] = void.class;
      m[2] = "java/lang/Void";
      l[3] = ".=vQ";
      l[4] = float.class;
      m[4] = "java/lang/Float";
      l[5] = "A=t\u0004\u0017";
      l[6] = int.class;
      m[6] = "java/lang/Integer";
      l[7] = "7\u0013n'";
      l[8] = "\u001f\u0018\u0013\rA\u0014j8\u0018\u0002P[\u000b6\u0013\tT\u0001\u007f";
      l[9] = "\u0001;~\u00107}t\u001bu\u001f&2\u0015\u0015~\u0014\"ha";
      l[10] = "T\u001169";
      l[11] = "D\u001f $";
      l[12] = long.class;
      m[12] = "java/lang/Long";
      l[13] = boolean.class;
      m[13] = "java/lang/Boolean";
      l[14] = "\u0015\u001e,^0<`>'Q!s\u00010,Z%)u";
      l[15] = "Ips!Lc)";
      l[16] = "tS\u0006\u0014\"]\u0001s\r\u001b3\u0012`}\u0006\u00107H\u0014";
      l[17] = "AF/\\";
      l[18] = "\tgrC";
      l[19] = "\u0006\t N";
      l[20] = "\bi\u0002*";
      l[21] = "()=?z\u0012]\t60k]<\u0007=;o\u0007H";
      l[22] = "\nq\u0005\u0017Kb\u007fQ\u000e\u0018Z-\u001e_\u0005\u0013^wj";
      l[23] = "\u0010Y\u0016VP p";
      l[24] = "\u00073\u0014^";
      l[25] = "\u001c=:k";
      l[26] = "c7p\t \u001eh8aFA\u0010c3e\u001c";
      l[27] = "Y\u0015Ut";
      l[28] = "t\u0018\"\u0001\u0002(c\tjjDC!\u0006a\bDzg\u0012)\u000e9yiN9\u0017\u0000?}\u0006?j\t,~\u000fk\u000fF{f\n[[S #\u0016<\u0010F|\u007ftb\u0015];+\u000ejTG*\u001b";
      l[29] = "6\u0013=u\u00148#B<w$\u0019[Np7\u001bc0[!6\u0019";
      l[30] = "\u001f2jW0Y\b#\"<E2\u001e5lZp^\u0011fsM\u000b\u000b\u000f:k\fq\u0003N z<";
      l[31] = "\u0005\"`\u0016U\u0013\u000ex;\u0016mz?(pJ\u000f_\u0006nd\u0002\t\"";
      l[32] = "\u0001\u0019>!L\b\u000bN|u-\u0011nOm,\u0015\u000b\t\u0004xpIiW\u0001c7\u001d\u0013_@y&-";
      l[33] = "[I\u0010d\u0016\u001aP\u0013Kd.gaC\u00008LVX\u0005\u0014pJ+[\u000bH`S\u0012\u001d\u001f\u0000f.\u0014\u0002\u001cHx\u0017\u0013\u0005\u0018\r\u0002";
      l[34] = "q,pv(Z20{wBXJj$=>W*o#<9(";
      l[35] = "\\ucy\"X\u001dwnySDarbm5A\r}1r\":Xcmjc@P\"w{S";
      l[36] = "\u000e>w\u0000]H\u0019/?k\r#\u000f9q\r\u001dO\u0000jn\u001af\u001a\u001e6v[\u001c\u0012_,gk";
      l[37] = "\u0001@]t*a\u0006GY1P!o#Y'j6XME!0:>";
      l[38] = "\u0019yoR%\u0013\u000eh'9_x\u0018~i_e\u0014\u0017-vH\u001eBFwp\u0001/I\u001c,p9";
      l[39] = "\u0007{{Fu}\u0010j3-\u0015\u0016\u0006|}K5z\t/b\\N)\u000br8Ww.\fv}-";
      l[40] = "\bI\u0013k^\u0010\u000e\r\b5\"b7\t\u0001a^RW\f\u0006`Y-\rGU3_\u0014KS\u001d5\"\u0017E\u000f\r,\u001bQQG\u000bQ\u0018_\rW\u0012h^KEQo";
      l[41] = "{J(9c\u0017}\u000e3g\u001fuD\u0006;fd\u001a!Il~a*";
      l[42] = "\u0016\u0005lssB\u001d_7sK#,\bg\u007f \u0002NIer s\u0015Jjm{\t\u001d\u000bp|K";
      l[43] = "D^)}\u0013[N\tk)rZ+\bzpJXLCo,\u0016:";
      l[44] = "\u0017,v]~K\u001cv-]F\u0002-~}T~\u001eWzhR)";
      l[45] = "\u00061\u000bG\"\u001b\ffI\u0013C3igXJ{\u0018\u000e,M\u0016'z";
      l[46] = "!\u0006y\u0015jo4Wx\u0017ZhL[4We4'NeVg";
      l[47] = ";g\u000fTDbx{\u0004U.p\u0000![\u001fRo`$\\\u001eU\u0010<s\u0005SQp9t\u0004T.";
      l[48] = "Ogn&w\u0013H`jc\ro-\u00041n7H\r=wz\u007fNp";
      l[49] = "1]\u0011ysA7\u0019\n'\u000f\u0013\u000e\u001d\u0003ss\u0003n\u0018\u0004rt|";
      l[50] = "0\u0012Qh\u00075q\u0010\\hv<\r\u0015P|\u0010,a\u001a\u0003c\u0007W4\u0004_{F-<EEjv";
      l[51] = "p=\u0004ZG%-+\u000b\u0003#(\u001c7J\u001c\u001chw\"\u001b\u001d\u001eX-0\u0019YA?f%E\u0005#ac>\u0002QYi\"$\u0013a";
      l[52] = "l{_\r\u0014/j?DShCS;M\u0007\u0014m3>J\u0006\u0013\u0012bm@\u000f\nu)x\u001cSh";
      l[53] = ",e\u001fadf>}\u000f\u007f\u001az5|\u0017xa\u0017-hDr|y1n\u001e~\u001a&&bF~}m3>\u001a\u001c";
      l[54] = "\u0003\u0005\u001e&T|\u0004\u0002\u001ac.\u001dXf\u001bxO8B\u0017\t`_&<";
      l[55] = "oHPe\u0001\u0017k]V2e\u000f\r\u0018@9\u001d]w\u0010\u0001#\fm";
      l[56] = "^D^Fo|IU\u0016-\u0012\u0017\u000bZ\u001dO).MNUIT";
      l[57] = "nh\u0004\u0016>VyyL}w=8{\u0019\u00055G0:\u0003\u0014\u0005";
      l[58] = "\u0014\u000f\u007f$]p\u001fU$$e:.\u0005ox\u0007<\u0017C{0\u0001A";
      l[59] = "3}\u0019)\u0001\u001f59\u0002w}p\f;\u0017)\u001f_5}\u0003a\u0019\"6s_q\u0000\u001bpg\u0017w}\u001eb1\u0019l\u001d\u001be0\u001e\u0013";
      l[60] = "\u001dVXLcw\\TUL\u0012O P\u0003_y(G\u0003V\u001ep\u0015\u0019@V_\"o\u0011\u0001LN\u0012";
      l[61] = "vGsR|95[xS\u0016\u0017M\u0001'\u0019j4-\u0004 \u0018mKw\r+O.z|WpO\u0016";
      l[62] = "L\u0003zhNjJGa62\u001asChbN(\u0013FocIWIOd4\nfB\u0015?42";
      l[63] = "cw\u001cx2Ph-Gx\n\u0013Y+\u0019`1\u0005$v\u000foha";
      l[64] = "r,jeM\u001ce=\"\u000e\u0015w'2)l\u000bNa&ajv";
      l[65] = "\u00073/o\u0003o\fito;\u0007=>$cP/_\u007f&nP^\fi.1Y9G|rm;";
      l[66] = "m\u0016!\f\u000euz\u0007igD\u001el\u0011'\u0001NrcB8\u00165$2\u0018>_\u0004/hC>g";
      l[67] = "\u0011Hcv0\rPJnvA3,N8e*RK\u001dm$#o";
      l[68] = "\u000f\u0016kKG/\tRp\u0015;x0VyAGmPS~@@\u0012\n\u0018-\u0013F+L\fe\u0015;(BPu\f\u0002nV\u0018sq\u0001`\n\bjHGtB\u000e\u0017";
      l[69] = "(25#+Gk.>\"An\u0013tah=Jsqfi:5*7k qO\"vq1A";
      l[70] = "\u001f\u001frd[$\u0014E)dcz%\u0016of\u001b%_\u001e.|\n\u0015";
      l[71] = "@u\n\u0016fOWdB}4$D$\u0011\u0013aI\u0015f\u0002\u0014]O\u0012{\u001dA0\u001ePh\u001a}";
      l[72] = "]\u000ed5\u0016\u001eVT?5.hgUw?\u0012E\u0019C\u007f2Q/";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = l[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(m[var4], false, Hh.class.getClassLoader());
            l[var4] = var5;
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
      Object var5 = l[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = m[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            l[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  l[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(1856481116506615L, 0L);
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
      Object var5 = l[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = m[var4];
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
            l[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(1856481116506615L, 0L);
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
                  l[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(1856481116506615L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'y' && var8 != 254 && var8 != 235 && var8 != 'x') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)l[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 207) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 208) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)l[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'y') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 254) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 235) {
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
         throw new RuntimeException("a/Hh" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
