package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.runtime.SwitchBootstraps;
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

public class qd extends qp {
   private static final vQ gm;
   private static final vQ gJ;
   private static final float gP = 0.5F;
   private static final IO gj;
   private static final IO gI;
   public final M8 gN;
   public final M8 gA;
   private final G4 gh;
   private final V6 gK;
   private @Nullable Le gc;
   private @Nullable Le gz;
   private @Nullable f gv;
   private @Nullable Po gb;
   private @Nullable Is gO;
   private float gQ;
   private boolean gt;
   private float gG;
   private float g_;
   private float gy;
   private float gL;
   private boolean g2;
   private long gV;
   private static final long ab = odd.kI(MethodHandles.lookup().lookupClass());
   private static final long[] tb;
   private static final ConcurrentMap ub;
   private static final Map vb = new HashMap(13);
   private static final Object[] Eb = new Object[88];
   private static final String[] Fb = new String[88];

   public qd() {
      long var1 = ab ^ 15243177639150L;
      super();
      this.gN = new M8(this, false, j<"b">(-931739915382396153L, var1));
      this.gA = new M8(this, true, j<"b">(-931739915382396153L, var1));
      this.gh = j<"å">(8.0, -934466967379625891L, var1);
      this.gK = new V6(this);
      this.gQ = Float.NaN;
      this.gy = Float.NaN;
      this.gL = Float.NaN;
      this.gV = e<"v">(4548, 7471714558379045469L ^ var1);
   }

   @Override
   protected void v(boolean var1) {
      long var2 = ab ^ 102180988915523L;
      long var4 = var2 ^ 71509559575677L;
      this.gt = var1;
      j<"R">(this, new Object[]{var4}, -4565013229593661914L, var2);
   }

   @Override
   protected void l(MQ param1, long param2, Po param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/qd.ab J
      // 03: ldc2_w 108181661153329
      // 06: lxor
      // 07: lstore 5
      // 09: ldc2_w 4022557713412185285
      // 0c: lload 5
      // 0e: invokedynamic å (JJ)I bsm=a/qd.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: istore 7
      // 15: iload 7
      // 17: aload 0
      // 18: aload 1
      // 19: lload 2
      // 1a: aload 4
      // 1c: invokespecial a/qp.l (La/MQ;JLa/Po;)V
      // 1f: ifeq 4d
      // 22: aload 0
      // 23: getfield a/qd.gb La/Po;
      // 26: aload 4
      // 28: if_acmpeq 52
      // 2b: goto 39
      // 2e: ldc2_w 4021579481303646921
      // 31: lload 5
      // 33: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/qd.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38: athrow
      // 39: aload 0
      // 3a: aload 4
      // 3c: putfield a/qd.gb La/Po;
      // 3f: goto 4d
      // 42: ldc2_w 4021579481303646921
      // 45: lload 5
      // 47: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/qd.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c: athrow
      // 4d: aload 0
      // 4e: aconst_null
      // 4f: putfield a/qd.gO La/Is;
      // 52: return
      // try (8 -> 19): 20 a/Pl
      // try (15 -> 27): 28 a/Pl
   }

   @Override
   protected void I(float var1, float var2, float var3, float var4) {
      long var5 = ab ^ 44469501906407L;
      long var7 = var5 ^ 58920990459609L;
      super.I(var1, var2, var3, var4);
      j<"R">(j<"R">(this, -9077272124752606261L, var5), j<"R">(this.gA, -9071598951783773823L, var5), -9077606199397328168L, var5);
      j<"R">(this, new Object[]{var7}, -9078794811392316286L, var5);
   }

   @Override
   public void A(KN param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/qd.ab J
      // 003: ldc2_w 13780963520006
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -6780855329222276366
      // 00b: lload 2
      // 00c: invokedynamic å (JJ)I bsm=a/qd.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: aload 0
      // 012: getfield a/qd.gb La/Po;
      // 015: astore 5
      // 017: istore 4
      // 019: ldc 0.1
      // 01b: aload 0
      // 01c: getfield a/qd.gG F
      // 01f: iload 4
      // 021: ifeq 057
      // 024: aload 0
      // 025: getfield a/qd.g_ F
      // 028: invokestatic java/lang/Math.max (FF)F
      // 02b: fmul
      // 02c: aload 0
      // 02d: getfield a/qd.gA La/M8;
      // 030: ldc2_w -6775084923634226592
      // 033: lload 2
      // 034: invokedynamic R (Ljava/lang/Object;JJ)Z bsm=a/qd.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 039: ifeq 05a
      // 03c: goto 049
      // 03f: ldc2_w -6775406328529677058
      // 042: lload 2
      // 043: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/qd.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 048: athrow
      // 049: fconst_1
      // 04a: goto 057
      // 04d: ldc2_w -6775406328529677058
      // 050: lload 2
      // 051: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/qd.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 056: athrow
      // 057: goto 05c
      // 05a: ldc 0.5
      // 05c: fmul
      // 05d: fstore 6
      // 05f: aload 5
      // 061: ifnull 078
      // 064: fload 6
      // 066: fconst_0
      // 067: fcmpg
      // 068: ifgt 083
      // 06b: goto 078
      // 06e: ldc2_w -6775406328529677058
      // 071: lload 2
      // 072: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/qd.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 077: athrow
      // 078: return
      // 079: ldc2_w -6775406328529677058
      // 07c: lload 2
      // 07d: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/qd.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 082: athrow
      // 083: aload 0
      // 084: iload 4
      // 086: ifeq 104
      // 089: getfield a/qd.gO La/Is;
      // 08c: ifnull 0c5
      // 08f: goto 09c
      // 092: ldc2_w -6775406328529677058
      // 095: lload 2
      // 096: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/qd.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09b: athrow
      // 09c: aload 0
      // 09d: iload 4
      // 09f: ifeq 104
      // 0a2: goto 0af
      // 0a5: ldc2_w -6775406328529677058
      // 0a8: lload 2
      // 0a9: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/qd.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ae: athrow
      // 0af: getfield a/qd.gQ F
      // 0b2: fload 6
      // 0b4: fcmpl
      // 0b5: ifeq 109
      // 0b8: goto 0c5
      // 0bb: ldc2_w -6775406328529677058
      // 0be: lload 2
      // 0bf: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/qd.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c4: athrow
      // 0c5: aload 0
      // 0c6: aload 5
      // 0c8: ldc2_w -6774874173217386012
      // 0cb: lload 2
      // 0cc: invokedynamic b (JJ)La/od; bsm=a/qd.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d1: fload 6
      // 0d3: fconst_1
      // 0d4: invokestatic java/lang/Math.min (FF)F
      // 0d7: f2d
      // 0d8: ldc2_w -6782343579117413084
      // 0db: lload 2
      // 0dc: invokedynamic R (Ljava/lang/Object;DJJ)La/od; bsm=a/qd.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e1: ldc2_w -6774950064757610574
      // 0e4: lload 2
      // 0e5: invokedynamic å (Ljava/lang/Object;JJ)La/Wi; bsm=a/qd.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ea: ldc2_w -6780303593086880281
      // 0ed: lload 2
      // 0ee: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;JJ)La/Is; bsm=a/qd.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f3: putfield a/qd.gO La/Is;
      // 0f6: aload 0
      // 0f7: goto 104
      // 0fa: ldc2_w -6775406328529677058
      // 0fd: lload 2
      // 0fe: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/qd.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 103: athrow
      // 104: fload 6
      // 106: putfield a/qd.gQ F
      // 109: aload 1
      // 10a: ldc2_w -6780616751747981100
      // 10d: lload 2
      // 10e: invokedynamic R (Ljava/lang/Object;JJ)V bsm=a/qd.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 113: aload 1
      // 114: ldc 5.0
      // 116: ldc2_w -6773512030493080940
      // 119: lload 2
      // 11a: invokedynamic R (Ljava/lang/Object;FJJ)V bsm=a/qd.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11f: aload 1
      // 120: fconst_0
      // 121: fconst_0
      // 122: aload 0
      // 123: ldc2_w -6782006482185025227
      // 126: lload 2
      // 127: invokedynamic R (Ljava/lang/Object;JJ)F bsm=a/qd.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12c: aload 0
      // 12d: ldc2_w -6774989567422997583
      // 130: lload 2
      // 131: invokedynamic R (Ljava/lang/Object;JJ)F bsm=a/qd.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 136: aload 0
      // 137: getfield a/qd.gh La/G4;
      // 13a: aload 0
      // 13b: getfield a/qd.gO La/Is;
      // 13e: ldc2_w -6780312736226759112
      // 141: lload 2
      // 142: invokedynamic R (Ljava/lang/Object;FFFFLjava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/qd.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 147: aload 1
      // 148: ldc2_w -6780899110674935846
      // 14b: lload 2
      // 14c: invokedynamic R (Ljava/lang/Object;JJ)V bsm=a/qd.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 151: return
      // try (11 -> 26): 27 a/Pl
      // try (16 -> 32): 33 a/Pl
      // try (41 -> 47): 48 a/Pl
      // try (43 -> 53): 53 a/Pl
      // try (57 -> 62): 63 a/Pl
      // try (60 -> 70): 71 a/Pl
      // try (67 -> 79): 80 a/Pl
      // try (75 -> 104): 105 a/Pl
   }

   private void I(Object[] param1) {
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
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 2
      // 00b: pop
      // 00c: getstatic a/qd.ab J
      // 00f: lload 2
      // 010: lxor
      // 011: lstore 2
      // 012: lload 2
      // 013: dup2
      // 014: ldc2_w 116093546364656
      // 017: lxor
      // 018: lstore 4
      // 01a: dup2
      // 01b: ldc2_w 101868567856048
      // 01e: lxor
      // 01f: lstore 6
      // 021: pop2
      // 022: ldc2_w -8417509590541115335
      // 025: lload 2
      // 026: invokedynamic å (JJ)I bsm=a/qd.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02b: istore 8
      // 02d: iload 8
      // 02f: aload 0
      // 030: ldc2_w -8417869907290075745
      // 033: lload 2
      // 034: invokedynamic R (Ljava/lang/Object;JJ)La/f; bsm=a/qd.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 039: astore 9
      // 03b: ifeq 091
      // 03e: aload 9
      // 040: ifnull 06b
      // 043: goto 050
      // 046: ldc2_w -8416237633110262219
      // 049: lload 2
      // 04a: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/qd.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04f: athrow
      // 050: aload 9
      // 052: ldc2_w -8418765737069139174
      // 055: lload 2
      // 056: invokedynamic R (Ljava/lang/Object;JJ)Z bsm=a/qd.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05b: ifeq 11d
      // 05e: goto 06b
      // 061: ldc2_w -8416237633110262219
      // 064: lload 2
      // 065: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/qd.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06a: athrow
      // 06b: aload 0
      // 06c: lload 6
      // 06e: bipush 1
      // 06f: anewarray 129
      // 072: dup_x2
      // 073: dup_x2
      // 074: pop
      // 075: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 078: bipush 0
      // 079: swap
      // 07a: aastore
      // 07b: ldc2_w -8415747359640894390
      // 07e: lload 2
      // 07f: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/qd.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 084: goto 091
      // 087: ldc2_w -8416237633110262219
      // 08a: lload 2
      // 08b: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/qd.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 090: athrow
      // 091: aload 0
      // 092: aload 0
      // 093: lconst_0
      // 094: lload 2
      // 095: lcmp
      // 096: ifge 0bf
      // 099: iload 8
      // 09b: ifeq 0bf
      // 09e: getfield a/qd.gt Z
      // 0a1: ifeq 0dc
      // 0a4: goto 0b1
      // 0a7: ldc2_w -8416237633110262219
      // 0aa: lload 2
      // 0ab: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/qd.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b0: athrow
      // 0b1: aload 0
      // 0b2: goto 0bf
      // 0b5: ldc2_w -8416237633110262219
      // 0b8: lload 2
      // 0b9: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/qd.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0be: athrow
      // 0bf: getfield a/qd.gA La/M8;
      // 0c2: ldc2_w -8416806000755785557
      // 0c5: lload 2
      // 0c6: invokedynamic R (Ljava/lang/Object;JJ)Z bsm=a/qd.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cb: ifeq 0dc
      // 0ce: fconst_1
      // 0cf: goto 0dd
      // 0d2: ldc2_w -8416237633110262219
      // 0d5: lload 2
      // 0d6: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/qd.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0db: athrow
      // 0dc: fconst_0
      // 0dd: putfield a/qd.gG F
      // 0e0: aload 0
      // 0e1: aload 0
      // 0e2: getfield a/qd.gN La/M8;
      // 0e5: ldc2_w -8416806000755785557
      // 0e8: lload 2
      // 0e9: invokedynamic R (Ljava/lang/Object;JJ)Z bsm=a/qd.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ee: ifeq 0ff
      // 0f1: fconst_1
      // 0f2: goto 100
      // 0f5: ldc2_w -8416237633110262219
      // 0f8: lload 2
      // 0f9: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/qd.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fe: athrow
      // 0ff: fconst_0
      // 100: putfield a/qd.g_ F
      // 103: aload 0
      // 104: lload 4
      // 106: bipush 1
      // 107: anewarray 129
      // 10a: dup_x2
      // 10b: dup_x2
      // 10c: pop
      // 10d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 110: bipush 0
      // 111: swap
      // 112: aastore
      // 113: ldc2_w -8418819962064265257
      // 116: lload 2
      // 117: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/qd.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11c: return
      // 11d: aload 0
      // 11e: iload 8
      // 120: ifeq 211
      // 123: getfield a/qd.gc La/Le;
      // 126: ifnull 18a
      // 129: goto 136
      // 12c: ldc2_w -8416237633110262219
      // 12f: lload 2
      // 130: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/qd.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 135: athrow
      // 136: aload 0
      // 137: iload 8
      // 139: ifeq 211
      // 13c: goto 149
      // 13f: ldc2_w -8416237633110262219
      // 142: lload 2
      // 143: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/qd.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 148: athrow
      // 149: getfield a/qd.gz La/Le;
      // 14c: ifnull 18a
      // 14f: goto 15c
      // 152: ldc2_w -8416237633110262219
      // 155: lload 2
      // 156: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/qd.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15b: athrow
      // 15c: aload 0
      // 15d: lconst_0
      // 15e: lload 2
      // 15f: lcmp
      // 160: ifge 217
      // 163: iload 8
      // 165: ifeq 217
      // 168: goto 175
      // 16b: ldc2_w -8416237633110262219
      // 16e: lload 2
      // 16f: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/qd.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 174: athrow
      // 175: getfield a/qd.gv La/f;
      // 178: aload 9
      // 17a: if_acmpeq 216
      // 17d: goto 18a
      // 180: ldc2_w -8416237633110262219
      // 183: lload 2
      // 184: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/qd.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 189: athrow
      // 18a: aload 0
      // 18b: lload 6
      // 18d: bipush 1
      // 18e: anewarray 129
      // 191: dup_x2
      // 192: dup_x2
      // 193: pop
      // 194: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 197: bipush 0
      // 198: swap
      // 199: aastore
      // 19a: ldc2_w -8415747359640894390
      // 19d: lload 2
      // 19e: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/qd.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a3: aload 0
      // 1a4: aload 9
      // 1a6: ldc2_w -8417606121242759250
      // 1a9: lload 2
      // 1aa: invokedynamic R (Ljava/lang/Object;JJ)La/A1; bsm=a/qd.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1af: aload 0
      // 1b0: getfield a/qd.gG F
      // 1b3: ldc2_w -8415793329433565135
      // 1b6: lload 2
      // 1b7: invokedynamic b (JJ)La/MH; bsm=a/qd.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bc: aload 9
      // 1be: ldc2_w -8416420230592464451
      // 1c1: lload 2
      // 1c2: invokedynamic R (Ljava/lang/Object;JJ)La/vZ; bsm=a/qd.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c7: ldc2_w -8417424559407772849
      // 1ca: lload 2
      // 1cb: invokedynamic å (Ljava/lang/Object;FLjava/lang/Object;Ljava/lang/Object;JJ)La/Le; bsm=a/qd.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d0: putfield a/qd.gc La/Le;
      // 1d3: aload 0
      // 1d4: aload 9
      // 1d6: ldc2_w -8417606121242759250
      // 1d9: lload 2
      // 1da: invokedynamic R (Ljava/lang/Object;JJ)La/A1; bsm=a/qd.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1df: aload 0
      // 1e0: getfield a/qd.g_ F
      // 1e3: ldc2_w -8415793329433565135
      // 1e6: lload 2
      // 1e7: invokedynamic b (JJ)La/MH; bsm=a/qd.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ec: aload 9
      // 1ee: ldc2_w -8416420230592464451
      // 1f1: lload 2
      // 1f2: invokedynamic R (Ljava/lang/Object;JJ)La/vZ; bsm=a/qd.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f7: ldc2_w -8417424559407772849
      // 1fa: lload 2
      // 1fb: invokedynamic å (Ljava/lang/Object;FLjava/lang/Object;Ljava/lang/Object;JJ)La/Le; bsm=a/qd.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 200: putfield a/qd.gz La/Le;
      // 203: aload 0
      // 204: goto 211
      // 207: ldc2_w -8416237633110262219
      // 20a: lload 2
      // 20b: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/qd.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 210: athrow
      // 211: aload 9
      // 213: putfield a/qd.gv La/f;
      // 216: aload 0
      // 217: getfield a/qd.gc La/Le;
      // 21a: aload 0
      // 21b: lload 2
      // 21c: lconst_0
      // 21d: lcmp
      // 21e: iflt 247
      // 221: iload 8
      // 223: ifeq 247
      // 226: getfield a/qd.gt Z
      // 229: ifeq 264
      // 22c: goto 239
      // 22f: ldc2_w -8416237633110262219
      // 232: lload 2
      // 233: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/qd.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 238: athrow
      // 239: aload 0
      // 23a: goto 247
      // 23d: ldc2_w -8416237633110262219
      // 240: lload 2
      // 241: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/qd.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 246: athrow
      // 247: getfield a/qd.gA La/M8;
      // 24a: ldc2_w -8416806000755785557
      // 24d: lload 2
      // 24e: invokedynamic R (Ljava/lang/Object;JJ)Z bsm=a/qd.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 253: ifeq 264
      // 256: fconst_1
      // 257: goto 265
      // 25a: ldc2_w -8416237633110262219
      // 25d: lload 2
      // 25e: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/qd.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 263: athrow
      // 264: fconst_0
      // 265: getstatic a/qd.gm La/vQ;
      // 268: ldc2_w -8417210236195298596
      // 26b: lload 2
      // 26c: invokedynamic R (Ljava/lang/Object;FLjava/lang/Object;JJ)V bsm=a/qd.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 271: aload 0
      // 272: getfield a/qd.gz La/Le;
      // 275: aload 0
      // 276: getfield a/qd.gN La/M8;
      // 279: ldc2_w -8416806000755785557
      // 27c: lload 2
      // 27d: invokedynamic R (Ljava/lang/Object;JJ)Z bsm=a/qd.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 282: ifeq 293
      // 285: fconst_1
      // 286: goto 294
      // 289: ldc2_w -8416237633110262219
      // 28c: lload 2
      // 28d: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/qd.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 292: athrow
      // 293: fconst_0
      // 294: getstatic a/qd.gJ La/vQ;
      // 297: ldc2_w -8417210236195298596
      // 29a: lload 2
      // 29b: invokedynamic R (Ljava/lang/Object;FLjava/lang/Object;JJ)V bsm=a/qd.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a0: aload 9
      // 2a2: aload 0
      // 2a3: getfield a/qd.gK La/V6;
      // 2a6: ldc2_w -8418672380201970006
      // 2a9: lload 2
      // 2aa: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/qd.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2af: aload 0
      // 2b0: lload 4
      // 2b2: bipush 1
      // 2b3: anewarray 129
      // 2b6: dup_x2
      // 2b7: dup_x2
      // 2b8: pop
      // 2b9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2bc: bipush 0
      // 2bd: swap
      // 2be: aastore
      // 2bf: ldc2_w -8418819962064265257
      // 2c2: lload 2
      // 2c3: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/qd.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c8: return
      // try (32 -> 35): 36 a/Pl
      // try (33 -> 45): 46 a/Pl
      // try (40 -> 64): 65 a/Pl
      // try (69 -> 79): 80 a/Pl
      // try (77 -> 85): 86 a/Pl
      // try (90 -> 97): 97 a/Pl
      // try (102 -> 112): 112 a/Pl
      // try (133 -> 138): 139 a/Pl
      // try (136 -> 146): 147 a/Pl
      // try (143 -> 153): 154 a/Pl
      // try (151 -> 165): 166 a/Pl
      // try (158 -> 173): 174 a/Pl
      // try (170 -> 229): 230 a/Pl
      // try (237 -> 247): 248 a/Pl
      // try (245 -> 253): 254 a/Pl
      // try (258 -> 265): 265 a/Pl
      // try (270 -> 284): 284 a/Pl
   }

   private void i(Object[] param1) {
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
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 2
      // 00b: pop
      // 00c: getstatic a/qd.ab J
      // 00f: lload 2
      // 010: lxor
      // 011: lstore 2
      // 012: lload 2
      // 013: dup2
      // 014: ldc2_w 57115300633784
      // 017: lxor
      // 018: lstore 4
      // 01a: pop2
      // 01b: ldc2_w 4192262984027197754
      // 01e: lload 2
      // 01f: invokedynamic å (JJ)I bsm=a/qd.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 024: aload 0
      // 025: getfield a/qd.gb La/Po;
      // 028: astore 7
      // 02a: istore 6
      // 02c: aload 0
      // 02d: getfield a/qd.gA La/M8;
      // 030: ldc2_w 4193529452715372968
      // 033: lload 2
      // 034: invokedynamic R (Ljava/lang/Object;JJ)Z bsm=a/qd.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 039: istore 8
      // 03b: aload 7
      // 03d: ifnull 0f6
      // 040: aload 0
      // 041: iload 6
      // 043: ifeq 10e
      // 046: goto 053
      // 049: ldc2_w 4193013079943909174
      // 04c: lload 2
      // 04d: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/qd.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 052: athrow
      // 053: getfield a/qd.gG F
      // 056: aload 0
      // 057: getfield a/qd.gy F
      // 05a: fcmpl
      // 05b: ifne 0f7
      // 05e: goto 06b
      // 061: ldc2_w 4193013079943909174
      // 064: lload 2
      // 065: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/qd.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06a: athrow
      // 06b: aload 0
      // 06c: iload 6
      // 06e: ifeq 10e
      // 071: goto 07e
      // 074: ldc2_w 4193013079943909174
      // 077: lload 2
      // 078: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/qd.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07d: athrow
      // 07e: getfield a/qd.g_ F
      // 081: aload 0
      // 082: getfield a/qd.gL F
      // 085: fcmpl
      // 086: ifne 0f7
      // 089: goto 096
      // 08c: ldc2_w 4193013079943909174
      // 08f: lload 2
      // 090: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/qd.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 095: athrow
      // 096: iload 8
      // 098: iload 6
      // 09a: ifeq 0f3
      // 09d: goto 0aa
      // 0a0: ldc2_w 4193013079943909174
      // 0a3: lload 2
      // 0a4: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/qd.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a9: athrow
      // 0aa: aload 0
      // 0ab: getfield a/qd.g2 Z
      // 0ae: if_icmpne 0f7
      // 0b1: goto 0be
      // 0b4: ldc2_w 4193013079943909174
      // 0b7: lload 2
      // 0b8: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/qd.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bd: athrow
      // 0be: aload 7
      // 0c0: lload 2
      // 0c1: lconst_1
      // 0c2: lcmp
      // 0c3: iflt 11e
      // 0c6: iload 6
      // 0c8: ifeq 11e
      // 0cb: goto 0d8
      // 0ce: ldc2_w 4193013079943909174
      // 0d1: lload 2
      // 0d2: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/qd.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d7: athrow
      // 0d8: ldc2_w 4192674849181539467
      // 0db: lload 2
      // 0dc: invokedynamic R (Ljava/lang/Object;JJ)J bsm=a/qd.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e1: aload 0
      // 0e2: getfield a/qd.gV J
      // 0e5: lcmp
      // 0e6: goto 0f3
      // 0e9: ldc2_w 4193013079943909174
      // 0ec: lload 2
      // 0ed: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/qd.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f2: athrow
      // 0f3: ifne 0f7
      // 0f6: return
      // 0f7: aload 0
      // 0f8: aload 0
      // 0f9: getfield a/qd.gG F
      // 0fc: putfield a/qd.gy F
      // 0ff: aload 0
      // 100: aload 0
      // 101: getfield a/qd.g_ F
      // 104: putfield a/qd.gL F
      // 107: aload 0
      // 108: iload 8
      // 10a: putfield a/qd.g2 Z
      // 10d: aload 0
      // 10e: aload 7
      // 110: ldc2_w 4192674849181539467
      // 113: lload 2
      // 114: invokedynamic R (Ljava/lang/Object;JJ)J bsm=a/qd.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 119: putfield a/qd.gV J
      // 11c: aload 7
      // 11e: getstatic a/qd.gj La/IO;
      // 121: ldc2_w 4193187545340526196
      // 124: lload 2
      // 125: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;JJ)La/pD; bsm=a/qd.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12a: ldc 0.5
      // 12c: lconst_1
      // 12d: lload 2
      // 12e: lcmp
      // 12f: ifge 146
      // 132: ldc 0.5
      // 134: iload 6
      // 136: ifeq 166
      // 139: aload 0
      // 13a: getfield a/qd.gG F
      // 13d: aload 0
      // 13e: getfield a/qd.g_ F
      // 141: invokestatic java/lang/Math.max (FF)F
      // 144: fmul
      // 145: fadd
      // 146: iload 8
      // 148: ifeq 169
      // 14b: goto 158
      // 14e: ldc2_w 4193013079943909174
      // 151: lload 2
      // 152: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/qd.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 157: athrow
      // 158: fconst_1
      // 159: goto 166
      // 15c: ldc2_w 4193013079943909174
      // 15f: lload 2
      // 160: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/qd.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 165: athrow
      // 166: goto 16b
      // 169: ldc 0.5
      // 16b: fmul
      // 16c: f2d
      // 16d: ldc2_w 4193085153452394635
      // 170: lload 2
      // 171: invokedynamic R (Ljava/lang/Object;DJJ)La/pD; bsm=a/qd.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 176: astore 9
      // 178: aload 9
      // 17a: ldc2_w 4191979390663037064
      // 17d: lload 2
      // 17e: invokedynamic å (Ljava/lang/Object;JJ)La/CJl; bsm=a/qd.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 183: astore 10
      // 185: aload 9
      // 187: aload 7
      // 189: getstatic a/qd.gI La/IO;
      // 18c: ldc2_w 4193187545340526196
      // 18f: lload 2
      // 190: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;JJ)La/pD; bsm=a/qd.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 195: fconst_1
      // 196: ldc 0.5
      // 198: aload 0
      // 199: getfield a/qd.gG F
      // 19c: fmul
      // 19d: aload 0
      // 19e: getfield a/qd.g_ F
      // 1a1: fadd
      // 1a2: invokestatic java/lang/Math.min (FF)F
      // 1a5: f2d
      // 1a6: ldc2_w 4193843546733201203
      // 1a9: lload 2
      // 1aa: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;DJJ)La/pD; bsm=a/qd.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1af: ldc2_w 4191979390663037064
      // 1b2: lload 2
      // 1b3: invokedynamic å (Ljava/lang/Object;JJ)La/CJl; bsm=a/qd.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b8: astore 11
      // 1ba: aload 0
      // 1bb: aload 10
      // 1bd: aload 11
      // 1bf: lload 4
      // 1c1: bipush 4
      // 1c2: anewarray 129
      // 1c5: dup_x2
      // 1c6: dup_x2
      // 1c7: pop
      // 1c8: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1cb: bipush 3
      // 1cc: swap
      // 1cd: aastore
      // 1ce: dup_x1
      // 1cf: swap
      // 1d0: bipush 2
      // 1d1: swap
      // 1d2: aastore
      // 1d3: dup_x1
      // 1d4: swap
      // 1d5: bipush 1
      // 1d6: swap
      // 1d7: aastore
      // 1d8: dup_x1
      // 1d9: swap
      // 1da: bipush 0
      // 1db: swap
      // 1dc: aastore
      // 1dd: ldc2_w 4193943413804888130
      // 1e0: lload 2
      // 1e1: invokedynamic å (Ljava/lang/Object;JJ)V bsm=a/qd.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e6: return
      // try (31 -> 36): 37 a/Pl
      // try (33 -> 46): 47 a/Pl
      // try (41 -> 54): 55 a/Pl
      // try (51 -> 64): 65 a/Pl
      // try (59 -> 72): 73 a/Pl
      // try (69 -> 80): 81 a/Pl
      // try (77 -> 92): 93 a/Pl
      // try (85 -> 103): 104 a/Pl
      // try (128 -> 149): 150 a/Pl
      // try (140 -> 155): 156 a/Pl
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   private static void D(Object[] var0) {
      CJl var1 = (CJl)var0[2];
      CJl var4 = (CJl)var0[1];
      long var2 = (Long)var0[3];
      OB var5 = (OB)var0[0];
      var2 = ab ^ var2;
      long var6 = var2 ^ 139426973405171L;
      int var10000 = j<"å">(7594940082872222321L, var2);
      int var9 = 0;
      int var8 = var10000;

      while (var9 < j<"R">(var5, 7600771359892424309L, var2)) {
         OB var10 = j<"R">(var5, var9, 7595134697859735475L, var2);
         OB var11 = var10;
         byte var12 = 0;

         label58: {
            label57: {
               label56: {
                  label66: {
                     label67: {
                        try {
                           var19 = var11;
                           int var10001 = var8;
                           if (var2 < 9069168545120395064L) {
                              if (var8 == 0) {
                                 break label56;
                              }

                              var10001 = var12;
                           }

                           switch (SwitchBootstraps.typeSwitch<"typeSwitch",q3,q9>(var11, var10001)) {
                              case 0:
                                 break;
                              case 1:
                                 break label67;
                              default:
                                 break label66;
                           }
                        } catch (Pl var17) {
                           throw j<"å">(var17, 7600912967937547389L, var2);
                        }

                        q3 var13 = (q3)var11;
                        if (1L > var2) {
                           break label58;
                        }

                        j<"R">(j<"i">(var13, 7594777770924672244L, var2), var4, 7601453066481723594L, var2);
                        if (var8 != 0) {
                           break label57;
                        }
                     }

                     q9 var14 = (q9)var11;
                     if (var2 <= 1L) {
                        break label58;
                     }

                     try {
                        j<"R">(j<"i">(var14, 7601415363920398892L, var2), var1, 7601453066481723594L, var2);
                        if (var8 != 0) {
                           break label57;
                        }
                     } catch (Pl var16) {
                        throw j<"å">(var16, 7600912967937547389L, var2);
                     }
                  }

                  try {
                     var19 = var10;
                  } catch (Pl var15) {
                     throw j<"å">(var15, 7600912967937547389L, var2);
                  }
               }

               j<"å">(new Object[]{var19, var4, var1, var6}, 7600013953558749961L, var2);
            }

            var9++;
         }

         if (var8 == 0) {
            break;
         }
      }
   }

   private void J(Object[] param1) {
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
      // 0c: getstatic a/qd.ab J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: ldc2_w 5147699104158556424
      // 15: lload 2
      // 16: invokedynamic å (JJ)I bsm=a/qd.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: istore 4
      // 1d: aload 0
      // 1e: iload 4
      // 20: ifne 51
      // 23: getfield a/qd.gc La/Le;
      // 26: ifnull 50
      // 29: goto 36
      // 2c: ldc2_w 5147797023973831286
      // 2f: lload 2
      // 30: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/qd.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: athrow
      // 36: aload 0
      // 37: getfield a/qd.gc La/Le;
      // 3a: ldc2_w 5148550195506601179
      // 3d: lload 2
      // 3e: invokedynamic R (Ljava/lang/Object;JJ)V bsm=a/qd.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43: goto 50
      // 46: ldc2_w 5147797023973831286
      // 49: lload 2
      // 4a: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/qd.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f: athrow
      // 50: aload 0
      // 51: iload 4
      // 53: ifne 8e
      // 56: getfield a/qd.gz La/Le;
      // 59: ifnull 83
      // 5c: goto 69
      // 5f: ldc2_w 5147797023973831286
      // 62: lload 2
      // 63: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/qd.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 68: athrow
      // 69: aload 0
      // 6a: getfield a/qd.gz La/Le;
      // 6d: ldc2_w 5148550195506601179
      // 70: lload 2
      // 71: invokedynamic R (Ljava/lang/Object;JJ)V bsm=a/qd.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 76: goto 83
      // 79: ldc2_w 5147797023973831286
      // 7c: lload 2
      // 7d: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/qd.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 82: athrow
      // 83: aload 0
      // 84: aconst_null
      // 85: putfield a/qd.gc La/Le;
      // 88: aload 0
      // 89: aconst_null
      // 8a: putfield a/qd.gz La/Le;
      // 8d: aload 0
      // 8e: aconst_null
      // 8f: putfield a/qd.gv La/f;
      // 92: return
      // try (16 -> 21): 22 a/Pl
      // try (19 -> 31): 32 a/Pl
      // try (37 -> 41): 42 a/Pl
      // try (39 -> 51): 52 a/Pl
   }

   static {
      long var11 = ab ^ 8155084524949L;
      p();
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var6 = new long[3];
      int var3 = 0;
      String var4 = "Ò\u008eu/\u0018Nv\u000f(¦X»cÅãÓY^\u0011\u001c\u007fÙlß";
      int var5 = "Ò\u008eu/\u0018Nv\u000f(¦X»cÅãÓY^\u0011\u001c\u007fÙlß".length();
      byte var2 = 0;

      do {
         int var10001 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
         var10001 = var3++;
         long var8 = (var7[0] & 255L) << 56
            | (var7[1] & 255L) << 48
            | (var7[2] & 255L) << 40
            | (var7[3] & 255L) << 32
            | (var7[4] & 255L) << 24
            | (var7[5] & 255L) << 16
            | (var7[6] & 255L) << 8
            | var7[7] & 255L;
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
         long var10004 = (var10[0] & 255L) << 56
            | (var10[1] & 255L) << 48
            | (var10[2] & 255L) << 40
            | (var10[3] & 255L) << 32
            | (var10[4] & 255L) << 24
            | (var10[5] & 255L) << 16
            | (var10[6] & 255L) << 8
            | var10[7] & 255L;
         byte var14 = -1;
         var6[var10001] = var10004;
      } while (var2 < var5);

      tb = var6;
      ub = new ConcurrentHashMap();
      gm = j<"R">(
         j<"å">(e<"v">(21895, 6625547462848005991L ^ var11), j<"b">(4786475779538764785L, var11), 4788943823335906015L, var11), 4788410194255267619L, var11
      );
      gJ = j<"R">(
         j<"å">(e<"v">(8439, 9097987933888459284L ^ var11), j<"b">(4786475779538764785L, var11), 4788943823335906015L, var11), 4788410194255267619L, var11
      );
      gj = new IO(j<"b">(4788733773589681581L, var11), 1.0F);
      gI = new IO(j<"b">(4785704166904080077L, var11), 1.0F);
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static long e(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 20612;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = ub.get(var14);
      if (var10000 != null) {
         return (Long)var10000;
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
      long var5 = tb[var3];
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
      Object[] var9 = (Object[])vb.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            vb.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/qd", var15);
      }

      long var16 = (var10[0] & 255L) << 56
         | (var10[1] & 255L) << 48
         | (var10[2] & 255L) << 40
         | (var10[3] & 255L) << 32
         | (var10[4] & 255L) << 24
         | (var10[5] & 255L) << 16
         | (var10[6] & 255L) << 8
         | var10[7] & 255L;
      Long var17 = var16;
      var10000 = ub.putIfAbsent(var14, var17);
      if (var10000 == null) {
         var10000 = var17;
      }

      return (Long)var10000;
   }

   private static long a(int var0, long var1, long var3, int var5, long var6) {
      if (var0 == var5 && var1 == var6) {
         return var3;
      } else {
         throw new IllegalArgumentException();
      }
   }

   private static long e(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      long var7 = e(var4, var5);
      var1.setTarget(MethodHandles.insertArguments("a", 0, var4, var5, var7));
      return var7;
   }

   private static CallSite e(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("e".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/qd" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int q(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (Fb[var4] != null) {
         return var4;
      }

      Object var5 = Eb[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 50;
         case 1 -> 1;
         case 2 -> 4;
         case 3 -> 47;
         case 4 -> 25;
         case 5 -> 21;
         case 6 -> 30;
         case 7 -> 27;
         case 8 -> 45;
         case 9 -> 51;
         case 10 -> 0;
         case 11 -> 41;
         case 12 -> 61;
         case 13 -> 17;
         case 14 -> 20;
         case 15 -> 38;
         case 16 -> 31;
         case 17 -> 36;
         case 18 -> 5;
         case 19 -> 9;
         case 20 -> 60;
         case 21 -> 26;
         case 22 -> 43;
         case 23 -> 12;
         case 24 -> 57;
         case 25 -> 8;
         case 26 -> 37;
         case 27 -> 14;
         case 28 -> 2;
         case 29 -> 22;
         case 30 -> 40;
         case 31 -> 13;
         case 32 -> 42;
         case 33 -> 39;
         case 34 -> 10;
         case 35 -> 35;
         case 36 -> 19;
         case 37 -> 34;
         case 38 -> 44;
         case 39 -> 16;
         case 40 -> 15;
         case 41 -> 62;
         case 42 -> 3;
         case 43 -> 29;
         case 44 -> 49;
         case 45 -> 48;
         case 46 -> 33;
         case 47 -> 53;
         case 48 -> 6;
         case 49 -> 28;
         case 50 -> 58;
         case 51 -> 52;
         case 52 -> 32;
         case 53 -> 56;
         case 54 -> 23;
         case 55 -> 7;
         case 56 -> 59;
         case 57 -> 11;
         case 58 -> 63;
         case 59 -> 18;
         case 60 -> 55;
         case 61 -> 46;
         case 62 -> 24;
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

      Fb[var4] = new String(var13);
      return var4;
   }

   private static void p() {
      Eb[0] = "\u001eIkds";
      Eb[1] = boolean.class;
      Fb[1] = "java/lang/Boolean";
      Eb[2] = void.class;
      Fb[2] = "java/lang/Void";
      Eb[3] = "/hd$";
      Eb[4] = "$50,FgQ\u0015;#W(0\u001b0(SrD";
      Eb[5] = "\u0010#bj";
      Eb[6] = "BA\u000fj";
      Eb[7] = int.class;
      Fb[7] = "java/lang/Integer";
      Eb[8] = "_NTO";
      Eb[9] = "\u000b !\u001c";
      Eb[10] = "X\u0017fg";
      Eb[11] = "\u0004_Rd\u0019";
      Eb[12] = long.class;
      Fb[12] = "java/lang/Long";
      Eb[13] = "}W[i";
      Eb[14] = double.class;
      Fb[14] = "java/lang/Double";
      Eb[15] = "\"tW\u0013!-WT\\\u001c0b6ZW\u001748B";
      Eb[16] = "~Z@\u0001";
      Eb[17] = "9lVP";
      Eb[18] = "\bl#\u0012";
      Eb[19] = "\u001e\u0016$H";
      Eb[20] = "Y\u007f'?";
      Eb[21] = "<\u001dt+";
      Eb[22] = float.class;
      Fb[22] = "java/lang/Float";
      Eb[23] = "ft \u0007";
      Eb[24] = "\r\f|\u0011";
      Eb[25] = "zD\f^";
      Eb[26] = ":d`_";
      Eb[27] = "d\u001fG[";
      Eb[28] = "`\u0011?m";
      Eb[29] = "\u0012E\u0012\u0004";
      Eb[30] = "\u0014S\t=";
      Eb[31] = "S\u0004'wBcX\u000b68#mS\u00002b";
      Eb[32] = "P\u0017rK";
      Eb[33] = "+\\k1";
      Eb[34] = "n\u00023";
      Eb[35] = " 0\nv";
      Eb[36] = "\t\rYy";
      Eb[37] = "4:\u001e;;JA\u001a\u00154*\u0005 \u0014\u001e?._T";
      Eb[38] = "NZe\u001d";
      Eb[39] = "=\u0005I\u007f7jH%Bp&%)+I{\"\u007f]";
      Eb[40] = ";E_V";
      Eb[41] = "y\u001b\u000e";
      Eb[42] = "7;[L)\u001e=9MVQ>]=LT.\u001e4fSL#";
      Eb[43] = "\u00008oKjY\u0007~/P\u0006BnkmVkN\u0005fgU;!WeqQeH\u0015>xI\u0006";
      Eb[44] = "\\7zH\"bM`t\u0013MJ$\u007f:S&i@nm]}";
      Eb[45] = "Y!4`g\u0019\ta+c\u001a\"cd1at\u0000X}/\u007fv`Z~0|y\t\u0018%9d\u001a";
      Eb[46] = "]\u00168U\u0013vF\u0002n\nhM>\u00186O\u0016sT@7O\u0014\u0011\u0007\u001c4J\u000bxEG=Rh";
      Eb[47] = "\u0019x.;8|F}%;\u0003qL\u0005+<iw\u0007b0(?(";
      Eb[48] = "mDC,\u0018ThQX>|tP\u0003W`B\u0003.AB/\u0007=oQD?\u0011T<YSk|";
      Eb[49] = "fDR1HekCQ&-w\n\u0011\b<Cj`\u001c\u000f?T";
      Eb[50] = "\u0006j\f?kN\b5Ci\u0007\u001cd5N&a\u001d[;\u0011i7";
      Eb[51] = "\u0004^}7+\u001a\u000f\u0015}$W1b\\~=l\u000f\u0013\\}=,u";
      Eb[52] = "VN>V'\u0015PK$YH\u001d2\u00197H/SW\u001b$I&m";
      Eb[53] = "zqkKsC=j=UB\u0007F7hU%E#5{T,{";
      Eb[54] = "4DTQK.d\u0004KR6>\u000eJSB\u0007%6\u001f\nS\bW?\u001eF\u0003DojGW\f6";
      Eb[55] = "\u000e&t<;N].chVL1#6!iML%inl'\u000e&t<;N].chV";
      Eb[56] = "IvPLWpO'S\u00112:/'\u0016\r_.D*\u001c\u000e\u000fAT&\u001e\u0017T0\u0017r\u001dM2xO/\u0013\u0016[:\u0014&\u000bu";
      Eb[57] = "jO\u0005\u0013D!l\u001e\u0006N!J\fIYL^se\u000b\u0002EF\u0010";
      Eb[58] = "B\u007f\u0005?2\n\u0011w\u0012k_\u0013},\u0013*0\u000e\u0014\u007f\u001b=dc\u0014+\ro5\u001e\u0012tBj_\\\u0011i\u0010=6\u000f\u0019~DP";
      Eb[59] = "\f\n\u0018\u001b 1\\J\u0007\u0018]\u00046O\u001d\u001a3(\rV\u0003\u00041H\u000fU\u001c\u0007>!M\u000e\u0015\u001f]";
      Eb[60] = "M\u0019UY*^\u001dYJZW\\wHMB:H\u001cEGAj'";
      Eb[61] = "'\\C_o8!]\u0001EV\t\u001c\u0019A\\8)dQOP,T";
      Eb[62] = "\u0018o\u0004p^4\u000fg_z#\bulRx\u0013)\u0015{Z#\u0019";
      Eb[63] = "\u001ef+z\u001fKJ=:o|\\qa4%LZ\u0011v<~F'\u001179%LC\u001febq|";
      Eb[64] = "I43\u0000ZaNrs\u001b6a'0+\u0003IzNrp\nQ\u0019";
      Eb[65] = "qm&U'_pn&\u0004I*mW,_#\u0000i07Ku_";
      Eb[66] = "Kdi\f\\\b@/i\u001f \u001f-xw\u0010P\\Gvq\u0003Yg";
      Eb[67] = "9I4r\"|~Rbl\u0013\u0014\u0005\u000f7ltz`\r$m}D";
      Eb[68] = "c5f\u00193\\e0|\u0016\\g\u0007bo\u0007;\u001ab`|\u00062$c5f\u00193\\e0|\u0016\\";
      Eb[69] = "\bY\u001d4)\f\u000e\b\u001eiLan\u0001_}<\u0006\u0004\u000fYn5=\u0000\u001cY`#V\r\u0016Z0LE^\u0016Jb(T\t\u0018\u0011\r5^\b][|5]\b\u001d!ks\u0001W\u0003\u0010m\"\u0002\nf";
      Eb[70] = "MSq\u0010Sw\u0001Ph/WJDUkAR2\f[gU/s\u001d\frLF1F\u0005j/";
      Eb[71] = "\u0013W \u0002p[\u0017A4\u0005Ka,\u0019)\u0012$FEJ!\u0005p+\u0013W \u0002p[\u0017A4\u0005K";
      Eb[72] = "^4Lt\u0014nYr\foxL0gNi\u0015y[jDjE\u0016^sL|\u0017}SyO,xxJqY~\u0013u@r\t\u0011\u0016lHd[z\u001bfK44q\u001ddV4Y|\u0002g_\tUz\u0002|B9\bt\u001et00Tw\u0007uYr\u000f~\u001f\u0016";
      Eb[73] = "9\u001c@r_}<\t[`;N\u0004U\\b\u0001(f\u000bQmC\u0014";
      Eb[74] = "@7o\u001aeFM0l\r\u0000J,b5\u0017nIFo2\u0014y";
      Eb[75] = "v$3E\u0016\u0005s1(Wr\u0015Kb\"C\u001d\u0001\"1*TIl*64S\u0000\\w8([r";
      Eb[76] = "_!/o\u0000sXgotlQ1%7l\u0013hXgle\u000b\u000b";
      Eb[77] = "{y\nA\u001dE+9\u0015B`UAvQ^_@|:RG`";
      Eb[78] = "\f\n>W\u007fo\\J!T\u0002o6S'TnjYXlT}\u0016";
      Eb[79] = "][_'wp\u000fXYw\u001dL1\t\u0002z')SW\u000fue\u0015ZV\u0005if|\u0001I\u001dd\u001dyS\u0005R|x+P\u0003\u0002\u0016";
      Eb[80] = "W[{\u00158M\u0007\u001bd\u0016Elm\nc\u000e([\u0006\u0007i\rx4";
      Eb[81] = "pj\u000f6Q\u0015 *\u00105,\rJ/\n7B\fq6\u0014)@ls5\u000b*O\u00051n\u00022,";
      Eb[82] = "\u0019O[bje\u0012\u0004[q\u0016G\u007f\r\u0004hxw\u0007E\ndl\n";
      Eb[83] = "\u0016M`aAi\u001d\u0006`r=HpMjgF:O\u00060h\\\u0006IVfr^o\u000b\roj=";
      Eb[84] = "\u0010QAm\u001d(\u0007Y\u001ag`+}VA/_\"\u0000P\u001e`ZH\u0010QAm\u001d(\u0007Y\u001ag`";
      Eb[85] = "\bBa\u0010D~\u0005]b\u0019yphN+\u0004Fy\u0015HtKC\u0013\bBa\u0010D~\u0005]b\u0019y";
      Eb[86] = "\u0017\u0003\"F\u0019[E\u0000$\u0016sq{\r|KBT\u001e_\u007fM\u0012>";
      Eb[87] = "+w\u001c\u0000S.{7\u0003\u0003.\u0016\u00112\u0019\u0001@7*+\u0007\u001fBW((\u0018\u001cM>js\u0011\u0004.";
   }

   private static Class r(long var0, long var2) {
      Class var5 = null;
      int var4 = q(var0, var2);
      Object var6 = Eb[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(Fb[var4], false, qd.class.getClassLoader());
            Eb[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field i(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field j(Class var0, String var1, Class var2) {
      Field var3 = i(var0, var1, var2);
      if (var3 != null) {
         return var3;
      }

      Class[] var4 = var0.getInterfaces();
      if (var4 != null) {
         for (int var5 = 0; var5 < var4.length; var5++) {
            var3 = j(var4[var5], var1, var2);
            if (var3 != null) {
               return var3;
            }
         }
      }

      return null;
   }

   private static Field s(long var0, long var2) {
      int var4 = q(var0, var2);
      Object var5 = Eb[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = Fb[var4];
      int var7 = var6.indexOf(8);
      Class var8 = r(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = r(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = i(var12, var10, var11);
         if (var13 != null) {
            Eb[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = j(var14[var15], var10, var11);
               if (var13 != null) {
                  Eb[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = r(2194186878325577L, 0L);
         }
      }
   }

   private static Method i(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method j(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = i(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      }

      Class[] var6 = var0.getInterfaces();
      if (var6 != null) {
         for (int var7 = 0; var7 < var6.length; var7++) {
            var5 = j(var6[var7], var1, var2, var3, var4);
            if (var5 != null) {
               return var5;
            }
         }
      }

      return null;
   }

   private static Method t(long var0, long var2) {
      int var4 = q(var0, var2);
      Object var5 = Eb[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = Fb[var4];
      int var7 = var6.indexOf(8);
      Class var8 = r(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
         var15 = r(Long.parseLong(var6.substring(var12, var17), 36), 0L);
         if (var16 < var13) {
            var14[var16] = var15;
         }

         var12 = var17 + 1;
      }

      Class var23 = var8;

      while (true) {
         Method var26 = i(var23, var10, var15, var13, var14);
         if (var26 != null) {
            Eb[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = r(2194186878325577L, 0L);
            break;
         }
      }

      var23 = var8;

      while (true) {
         Class[] var27;
         if ((var27 = var23.getInterfaces()) != null) {
            for (int var18 = 0; var18 < var27.length; var18++) {
               Method var19 = j(var27[var18], var10, var15, var13, var14);
               if (var19 != null) {
                  Eb[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = r(2194186878325577L, 0L);
         }
      }
   }

   private static MethodHandle e(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'i' && var8 != 'B' && var8 != 'b' && var8 != 193) {
            var11 = t(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)Eb[q(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'R') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 229) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = s(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)Eb[q(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'i') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'B') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'b') {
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

   private static Object e(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = e(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite j(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("e".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/qd" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
