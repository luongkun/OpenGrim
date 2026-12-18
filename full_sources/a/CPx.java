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

public class CPx {
   private final Kk Y;
   private final Fw c;
   private final boolean I;
   private final boolean z;
   private static int p;
   private static final long a = odd.cs(MethodHandles.lookup().lookupClass());
   private static final long[] b;
   private static final ConcurrentMap d;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[13];
   private static final String[] g = new String[13];

   private CPx(Kk var1, Fw var2, boolean var3, boolean var4) {
      this.Y = var1;
      this.c = var2;
      this.I = var3;
      this.z = var4;
   }

   private CPx(jM var1) {
      this(var1.N, var1.r, var1.y, var1.F);
   }

   public static jM e() {
      return new jM();
   }

   public CPx J(Kk var1) {
      return new CPx(var1, this.c, this.I, this.z);
   }

   public CPx c(Fw var1) {
      return new CPx(this.Y, var1, this.I, this.z);
   }

   public CPx y(boolean var1) {
      return new CPx(this.Y, this.c, var1, this.z);
   }

   public CPx k(boolean var1) {
      return new CPx(this.Y, this.c, this.I, var1);
   }

   @Generated
   public Kk d() {
      return this.Y;
   }

   @Generated
   public Fw n() {
      return this.c;
   }

   @Generated
   public boolean a() {
      return this.I;
   }

   @Generated
   public boolean k() {
      return this.z;
   }

   @Generated
   @Override
   public boolean equals(Object param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/CPx.a J
      // 003: ldc2_w 64631056543023
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 7980840463138016819
      // 00b: lload 2
      // 00c: invokedynamic R (JJ)I bsm=a/CPx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: istore 4
      // 013: aload 1
      // 014: iload 4
      // 016: ifne 037
      // 019: aload 0
      // 01a: if_acmpne 036
      // 01d: goto 02a
      // 020: ldc2_w 7981354425006438086
      // 023: lload 2
      // 024: invokedynamic R (Ljava/lang/Object;JJ)La/Pl; bsm=a/CPx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 029: athrow
      // 02a: bipush 1
      // 02b: ireturn
      // 02c: ldc2_w 7981354425006438086
      // 02f: lload 2
      // 030: invokedynamic R (Ljava/lang/Object;JJ)La/Pl; bsm=a/CPx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 035: athrow
      // 036: aload 1
      // 037: iload 4
      // 039: ifne 05c
      // 03c: instanceof a/CPx
      // 03f: ifne 05b
      // 042: goto 04f
      // 045: ldc2_w 7981354425006438086
      // 048: lload 2
      // 049: invokedynamic R (Ljava/lang/Object;JJ)La/Pl; bsm=a/CPx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04e: athrow
      // 04f: bipush 0
      // 050: ireturn
      // 051: ldc2_w 7981354425006438086
      // 054: lload 2
      // 055: invokedynamic R (Ljava/lang/Object;JJ)La/Pl; bsm=a/CPx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05a: athrow
      // 05b: aload 1
      // 05c: checkcast a/CPx
      // 05f: astore 5
      // 061: aload 5
      // 063: iload 4
      // 065: ifne 089
      // 068: aload 0
      // 069: invokevirtual a/CPx.u (Ljava/lang/Object;)Z
      // 06c: ifne 088
      // 06f: goto 07c
      // 072: ldc2_w 7981354425006438086
      // 075: lload 2
      // 076: invokedynamic R (Ljava/lang/Object;JJ)La/Pl; bsm=a/CPx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07b: athrow
      // 07c: bipush 0
      // 07d: ireturn
      // 07e: ldc2_w 7981354425006438086
      // 081: lload 2
      // 082: invokedynamic R (Ljava/lang/Object;JJ)La/Pl; bsm=a/CPx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 087: athrow
      // 088: aload 0
      // 089: iload 4
      // 08b: ifne 0b3
      // 08e: invokevirtual a/CPx.a ()Z
      // 091: aload 5
      // 093: invokevirtual a/CPx.a ()Z
      // 096: if_icmpeq 0b2
      // 099: goto 0a6
      // 09c: ldc2_w 7981354425006438086
      // 09f: lload 2
      // 0a0: invokedynamic R (Ljava/lang/Object;JJ)La/Pl; bsm=a/CPx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a5: athrow
      // 0a6: bipush 0
      // 0a7: ireturn
      // 0a8: ldc2_w 7981354425006438086
      // 0ab: lload 2
      // 0ac: invokedynamic R (Ljava/lang/Object;JJ)La/Pl; bsm=a/CPx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b1: athrow
      // 0b2: aload 0
      // 0b3: iload 4
      // 0b5: ifne 0dd
      // 0b8: invokevirtual a/CPx.k ()Z
      // 0bb: aload 5
      // 0bd: invokevirtual a/CPx.k ()Z
      // 0c0: if_icmpeq 0dc
      // 0c3: goto 0d0
      // 0c6: ldc2_w 7981354425006438086
      // 0c9: lload 2
      // 0ca: invokedynamic R (Ljava/lang/Object;JJ)La/Pl; bsm=a/CPx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cf: athrow
      // 0d0: bipush 0
      // 0d1: ireturn
      // 0d2: ldc2_w 7981354425006438086
      // 0d5: lload 2
      // 0d6: invokedynamic R (Ljava/lang/Object;JJ)La/Pl; bsm=a/CPx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0db: athrow
      // 0dc: aload 0
      // 0dd: invokevirtual a/CPx.d ()La/Kk;
      // 0e0: astore 6
      // 0e2: aload 5
      // 0e4: invokevirtual a/CPx.d ()La/Kk;
      // 0e7: astore 7
      // 0e9: aload 6
      // 0eb: iload 4
      // 0ed: ifne 121
      // 0f0: ifnonnull 11f
      // 0f3: goto 100
      // 0f6: ldc2_w 7981354425006438086
      // 0f9: lload 2
      // 0fa: invokedynamic R (Ljava/lang/Object;JJ)La/Pl; bsm=a/CPx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ff: athrow
      // 100: aload 7
      // 102: ifnull 13d
      // 105: goto 112
      // 108: ldc2_w 7981354425006438086
      // 10b: lload 2
      // 10c: invokedynamic R (Ljava/lang/Object;JJ)La/Pl; bsm=a/CPx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 111: athrow
      // 112: goto 13b
      // 115: ldc2_w 7981354425006438086
      // 118: lload 2
      // 119: invokedynamic R (Ljava/lang/Object;JJ)La/Pl; bsm=a/CPx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11e: athrow
      // 11f: aload 6
      // 121: aload 7
      // 123: invokevirtual java/lang/Object.equals (Ljava/lang/Object;)Z
      // 126: iload 4
      // 128: ifne 13c
      // 12b: ifne 13d
      // 12e: goto 13b
      // 131: ldc2_w 7981354425006438086
      // 134: lload 2
      // 135: invokedynamic R (Ljava/lang/Object;JJ)La/Pl; bsm=a/CPx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13a: athrow
      // 13b: bipush 0
      // 13c: ireturn
      // 13d: aload 0
      // 13e: invokevirtual a/CPx.n ()La/Fw;
      // 141: astore 8
      // 143: aload 5
      // 145: invokevirtual a/CPx.n ()La/Fw;
      // 148: astore 9
      // 14a: aload 8
      // 14c: iload 4
      // 14e: ifne 182
      // 151: ifnonnull 180
      // 154: goto 161
      // 157: ldc2_w 7981354425006438086
      // 15a: lload 2
      // 15b: invokedynamic R (Ljava/lang/Object;JJ)La/Pl; bsm=a/CPx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 160: athrow
      // 161: aload 9
      // 163: ifnull 1a8
      // 166: goto 173
      // 169: ldc2_w 7981354425006438086
      // 16c: lload 2
      // 16d: invokedynamic R (Ljava/lang/Object;JJ)La/Pl; bsm=a/CPx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 172: athrow
      // 173: goto 19c
      // 176: ldc2_w 7981354425006438086
      // 179: lload 2
      // 17a: invokedynamic R (Ljava/lang/Object;JJ)La/Pl; bsm=a/CPx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17f: athrow
      // 180: aload 8
      // 182: aload 9
      // 184: invokevirtual java/lang/Object.equals (Ljava/lang/Object;)Z
      // 187: iload 4
      // 189: ifne 1a9
      // 18c: ifne 1a8
      // 18f: goto 19c
      // 192: ldc2_w 7981354425006438086
      // 195: lload 2
      // 196: invokedynamic R (Ljava/lang/Object;JJ)La/Pl; bsm=a/CPx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19b: athrow
      // 19c: bipush 0
      // 19d: ireturn
      // 19e: ldc2_w 7981354425006438086
      // 1a1: lload 2
      // 1a2: invokedynamic R (Ljava/lang/Object;JJ)La/Pl; bsm=a/CPx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a7: athrow
      // 1a8: bipush 1
      // 1a9: ireturn
      // try (8 -> 13): 14 a/Pl
      // try (11 -> 20): 20 a/Pl
      // try (25 -> 29): 30 a/Pl
      // try (27 -> 36): 36 a/Pl
      // try (43 -> 49): 50 a/Pl
      // try (46 -> 56): 56 a/Pl
      // try (61 -> 67): 68 a/Pl
      // try (63 -> 74): 74 a/Pl
      // try (79 -> 85): 86 a/Pl
      // try (81 -> 92): 92 a/Pl
      // try (102 -> 106): 107 a/Pl
      // try (105 -> 113): 114 a/Pl
      // try (111 -> 119): 119 a/Pl
      // try (124 -> 129): 130 a/Pl
      // try (142 -> 146): 147 a/Pl
      // try (145 -> 153): 154 a/Pl
      // try (151 -> 159): 159 a/Pl
      // try (164 -> 169): 170 a/Pl
      // try (168 -> 176): 176 a/Pl
   }

   @Generated
   protected boolean u(Object var1) {
      return var1 instanceof CPx;
   }

   @Generated
   @Override
   public int hashCode() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/CPx.a J
      // 003: ldc2_w 58138728112722
      // 006: lxor
      // 007: lstore 1
      // 008: ldc2_w 7043388131826767728
      // 00b: lload 1
      // 00c: invokedynamic R (JJ)I bsm=a/CPx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: sipush 5891
      // 014: ldc2_w 7001878404877302999
      // 017: lload 1
      // 018: lxor
      // 019: invokedynamic q (IJ)I bsm=a/CPx.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01e: istore 4
      // 020: istore 3
      // 021: bipush 1
      // 022: istore 5
      // 024: iload 5
      // 026: sipush 5891
      // 029: ldc2_w 7001878404877302999
      // 02c: lload 1
      // 02d: lxor
      // 02e: invokedynamic q (IJ)I bsm=a/CPx.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 033: iload 3
      // 034: ifeq 066
      // 037: imul
      // 038: aload 0
      // 039: invokevirtual a/CPx.a ()Z
      // 03c: ifeq 069
      // 03f: goto 04c
      // 042: ldc2_w 7043200700248373691
      // 045: lload 1
      // 046: invokedynamic R (Ljava/lang/Object;JJ)La/Pl; bsm=a/CPx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04b: athrow
      // 04c: sipush 16070
      // 04f: ldc2_w 5142192931177174289
      // 052: lload 1
      // 053: lxor
      // 054: invokedynamic q (IJ)I bsm=a/CPx.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 059: goto 066
      // 05c: ldc2_w 7043200700248373691
      // 05f: lload 1
      // 060: invokedynamic R (Ljava/lang/Object;JJ)La/Pl; bsm=a/CPx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 065: athrow
      // 066: goto 076
      // 069: sipush 31632
      // 06c: ldc2_w 1871091132251951173
      // 06f: lload 1
      // 070: lxor
      // 071: invokedynamic q (IJ)I bsm=a/CPx.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 076: iadd
      // 077: istore 5
      // 079: iload 5
      // 07b: sipush 5891
      // 07e: ldc2_w 7001878404877302999
      // 081: lload 1
      // 082: lxor
      // 083: invokedynamic q (IJ)I bsm=a/CPx.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 088: iload 3
      // 089: ifeq 0bb
      // 08c: imul
      // 08d: aload 0
      // 08e: invokevirtual a/CPx.k ()Z
      // 091: ifeq 0be
      // 094: goto 0a1
      // 097: ldc2_w 7043200700248373691
      // 09a: lload 1
      // 09b: invokedynamic R (Ljava/lang/Object;JJ)La/Pl; bsm=a/CPx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a0: athrow
      // 0a1: sipush 16070
      // 0a4: ldc2_w 5142192931177174289
      // 0a7: lload 1
      // 0a8: lxor
      // 0a9: invokedynamic q (IJ)I bsm=a/CPx.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ae: goto 0bb
      // 0b1: ldc2_w 7043200700248373691
      // 0b4: lload 1
      // 0b5: invokedynamic R (Ljava/lang/Object;JJ)La/Pl; bsm=a/CPx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ba: athrow
      // 0bb: goto 0cb
      // 0be: sipush 31632
      // 0c1: ldc2_w 1871091132251951173
      // 0c4: lload 1
      // 0c5: lxor
      // 0c6: invokedynamic q (IJ)I bsm=a/CPx.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cb: iadd
      // 0cc: istore 5
      // 0ce: aload 0
      // 0cf: invokevirtual a/CPx.d ()La/Kk;
      // 0d2: astore 6
      // 0d4: iload 5
      // 0d6: sipush 5891
      // 0d9: ldc2_w 7001878404877302999
      // 0dc: lload 1
      // 0dd: lxor
      // 0de: invokedynamic q (IJ)I bsm=a/CPx.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e3: imul
      // 0e4: aload 6
      // 0e6: iload 3
      // 0e7: ifeq 116
      // 0ea: ifnonnull 114
      // 0ed: goto 0fa
      // 0f0: ldc2_w 7043200700248373691
      // 0f3: lload 1
      // 0f4: invokedynamic R (Ljava/lang/Object;JJ)La/Pl; bsm=a/CPx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f9: athrow
      // 0fa: sipush 14024
      // 0fd: ldc2_w 1251605924128169246
      // 100: lload 1
      // 101: lxor
      // 102: invokedynamic q (IJ)I bsm=a/CPx.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 107: goto 119
      // 10a: ldc2_w 7043200700248373691
      // 10d: lload 1
      // 10e: invokedynamic R (Ljava/lang/Object;JJ)La/Pl; bsm=a/CPx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 113: athrow
      // 114: aload 6
      // 116: invokevirtual java/lang/Object.hashCode ()I
      // 119: iadd
      // 11a: istore 5
      // 11c: aload 0
      // 11d: invokevirtual a/CPx.n ()La/Fw;
      // 120: astore 7
      // 122: iload 5
      // 124: sipush 5891
      // 127: ldc2_w 7001878404877302999
      // 12a: lload 1
      // 12b: lxor
      // 12c: invokedynamic q (IJ)I bsm=a/CPx.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 131: imul
      // 132: aload 7
      // 134: iload 3
      // 135: ifeq 164
      // 138: ifnonnull 162
      // 13b: goto 148
      // 13e: ldc2_w 7043200700248373691
      // 141: lload 1
      // 142: invokedynamic R (Ljava/lang/Object;JJ)La/Pl; bsm=a/CPx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 147: athrow
      // 148: sipush 14024
      // 14b: ldc2_w 1251605924128169246
      // 14e: lload 1
      // 14f: lxor
      // 150: invokedynamic q (IJ)I bsm=a/CPx.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 155: goto 167
      // 158: ldc2_w 7043200700248373691
      // 15b: lload 1
      // 15c: invokedynamic R (Ljava/lang/Object;JJ)La/Pl; bsm=a/CPx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 161: athrow
      // 162: aload 7
      // 164: invokevirtual java/lang/Object.hashCode ()I
      // 167: iadd
      // 168: istore 5
      // 16a: iload 5
      // 16c: iload 3
      // 16d: ifne 1a1
      // 170: ldc2_w 7043447148970459770
      // 173: lload 1
      // 174: invokedynamic R (JJ)Z bsm=a/CPx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 179: ifeq 197
      // 17c: goto 189
      // 17f: ldc2_w 7043200700248373691
      // 182: lload 1
      // 183: invokedynamic R (Ljava/lang/Object;JJ)La/Pl; bsm=a/CPx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 188: athrow
      // 189: bipush 0
      // 18a: goto 198
      // 18d: ldc2_w 7043200700248373691
      // 190: lload 1
      // 191: invokedynamic R (Ljava/lang/Object;JJ)La/Pl; bsm=a/CPx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 196: athrow
      // 197: bipush 1
      // 198: ldc2_w 7043533394282743683
      // 19b: lload 1
      // 19c: invokedynamic R (ZJJ)V bsm=a/CPx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a1: ireturn
      // try (16 -> 28): 29 a/Pl
      // try (24 -> 38): 39 a/Pl
      // try (51 -> 63): 64 a/Pl
      // try (59 -> 73): 74 a/Pl
      // try (89 -> 100): 101 a/Pl
      // try (99 -> 111): 111 a/Pl
      // try (122 -> 133): 134 a/Pl
      // try (132 -> 144): 144 a/Pl
      // try (152 -> 159): 160 a/Pl
      // try (155 -> 166): 166 a/Pl
   }

   public static void x(int var0) {
      p = var0;
   }

   public static int I() {
      return p;
   }

   public static int W() {
      int var0 = I();
      return var0 == 0 ? 11 : 0;
   }

   static {
      long var11 = a ^ 106315995751405L;
      b();
      b<"R">(0, -2305633325431870435L, var11);
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var6 = new long[4];
      int var3 = 0;
      String var4 = "\u0012\u001d\u0099èqÚX\u0090/\u00997\u0096\u0081½\u0006 ";
      int var5 = "\u0012\u001d\u0099èqÚX\u0090/\u00997\u0096\u0081½\u0006 ".length();
      byte var2 = 0;

      label23:
      while (true) {
         int var10001 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
         long[] var14 = var6;
         var10001 = var3++;
         long var17 = (var7[0] & 255L) << 56
            | (var7[1] & 255L) << 48
            | (var7[2] & 255L) << 40
            | (var7[3] & 255L) << 32
            | (var7[4] & 255L) << 24
            | (var7[5] & 255L) << 16
            | (var7[6] & 255L) << 8
            | var7[7] & 255L;
         byte var19 = -1;

         while (true) {
            long var8 = var17;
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
            long var21 = (var10[0] & 255L) << 56
               | (var10[1] & 255L) << 48
               | (var10[2] & 255L) << 40
               | (var10[3] & 255L) << 32
               | (var10[4] & 255L) << 24
               | (var10[5] & 255L) << 16
               | (var10[6] & 255L) << 8
               | var10[7] & 255L;
            switch (var19) {
               case 0:
                  var14[var10001] = var21;
                  if (var2 >= var5) {
                     b = var6;
                     d = new ConcurrentHashMap();
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var21;
                  if (var2 < var5) {
                     continue label23;
                  }

                  var4 = "mñÛ´0\u0090\u0093Y\u008bÉ\u008c\u001d©'\u000f*";
                  var5 = "mñÛ´0\u0090\u0093Y\u008bÉ\u008c\u001d©'\u000f*".length();
                  var2 = 0;
            }

            byte var16 = var2;
            var2 += 8;
            var7 = var4.substring(var16, var2).getBytes("ISO-8859-1");
            var14 = var6;
            var10001 = var3++;
            var17 = (var7[0] & 255L) << 56
               | (var7[1] & 255L) << 48
               | (var7[2] & 255L) << 40
               | (var7[3] & 255L) << 32
               | (var7[4] & 255L) << 24
               | (var7[5] & 255L) << 16
               | (var7[6] & 255L) << 8
               | var7[7] & 255L;
            var19 = 0;
         }
      }
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 19049;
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
         throw new RuntimeException("a/CPx", var15);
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
         throw new RuntimeException("a/CPx" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 50;
         case 1 -> 27;
         case 2 -> 61;
         case 3 -> 0;
         case 4 -> 56;
         case 5 -> 2;
         case 6 -> 59;
         case 7 -> 26;
         case 8 -> 39;
         case 9 -> 13;
         case 10 -> 1;
         case 11 -> 22;
         case 12 -> 5;
         case 13 -> 60;
         case 14 -> 8;
         case 15 -> 18;
         case 16 -> 15;
         case 17 -> 28;
         case 18 -> 41;
         case 19 -> 19;
         case 20 -> 53;
         case 21 -> 9;
         case 22 -> 40;
         case 23 -> 36;
         case 24 -> 51;
         case 25 -> 48;
         case 26 -> 33;
         case 27 -> 57;
         case 28 -> 7;
         case 29 -> 25;
         case 30 -> 11;
         case 31 -> 32;
         case 32 -> 17;
         case 33 -> 21;
         case 34 -> 63;
         case 35 -> 54;
         case 36 -> 44;
         case 37 -> 37;
         case 38 -> 23;
         case 39 -> 38;
         case 40 -> 62;
         case 41 -> 30;
         case 42 -> 3;
         case 43 -> 47;
         case 44 -> 49;
         case 45 -> 4;
         case 46 -> 46;
         case 47 -> 52;
         case 48 -> 42;
         case 49 -> 45;
         case 50 -> 16;
         case 51 -> 35;
         case 52 -> 43;
         case 53 -> 12;
         case 54 -> 14;
         case 55 -> 24;
         case 56 -> 29;
         case 57 -> 58;
         case 58 -> 31;
         case 59 -> 6;
         case 60 -> 20;
         case 61 -> 55;
         case 62 -> 10;
         default -> 34;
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

   private static void b() {
      f[0] = "0\u000bnd\u0001";
      f[1] = int.class;
      g[1] = "java/lang/Integer";
      f[2] = "6\u0003t\u0006";
      f[3] = "\u001eB\n\"";
      f[4] = boolean.class;
      g[4] = "java/lang/Boolean";
      f[5] = void.class;
      g[5] = "java/lang/Void";
      f[6] = "b>$sv&i15<\u0017(b:1f";
      f[7] = "}\u0011^b}8q\nO[_@#\u0019Z+}<wE\f5\u001e";
      f[8] = "+\r\u0019|\u0013XaNG{(a\u0011O@-RFz\u0018\u0016~Z(";
      f[9] = "6#\u0011\u0016\"Y:8\u0000/\u001e!h+\u0015_\"]<wCAA";
      f[10] = "\u0014\u001af \u0007\u0003\u0018\u0001w\u0019\u0014{J\u0012bi\u0007\u0007\u001eN4wd@\u0012Ap']D\u0014\u0002q\u0019";
      f[11] = "upk+\u0012k?35,)cO22zSu$ed)[\u001bth1;\u0017\"pnr:)";
      f[12] = "u(\n\u001e\u0015$y3\u001b'\u001f\\+\"X]I?k)ZJve|q\u001f\u0018\u0015%ws\b'";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, CPx.class.getClassLoader());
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
            var12 = b(463134343838568L, 0L);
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
            var23 = b(463134343838568L, 0L);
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
            var23 = b(463134343838568L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'X' && var8 != 'F' && var8 != 'f' && var8 != 'I') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 217) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'R') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'X') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'F') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'f') {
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
         throw new RuntimeException("a/CPx" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
