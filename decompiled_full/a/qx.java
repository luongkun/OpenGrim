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
import org.jspecify.annotations.Nullable;

public class qx extends qB {
   private final tA NZ;
   private final tA Na;
   private B6 NW;
   private mj NE;
   private boolean NP;
   private final nZ Nw;
   private int[] Nc;
   private float[] N5;
   private float[] Nv;
   private float[] Ng;
   private static final long eb = odd.PW(MethodHandles.lookup().lookupClass());
   private static final String[] kb;
   private static final ConcurrentMap lb;
   private static final Map mb = new HashMap(13);
   private static final Object[] Ab = new Object[119];
   private static final String[] Bb = new String[119];

   public qx(tA var1) {
      long var2 = eb ^ 33601803261773L;
      super();
      this.NW = h<"â">(2643474476136414408L, var2);
      this.NE = h<"â">(2645711908026778740L, var2);
      this.Nw = new nZ();
      this.Nc = new int[1];
      this.N5 = new float[1];
      this.Nv = new float[1];
      this.Ng = new float[1];
      this.NZ = Objects.requireNonNull(var1, null);
      this.Na = h<"P">(var1, 2640819732854441084L, var2);
   }

   public tA k() {
      return this.NZ;
   }

   public B6 u() {
      return this.NW;
   }

   public void O(B6 var1) {
      long var2 = eb ^ 129213828303357L;

      try {
         if (Objects.requireNonNull(var1, null) != this.NW) {
            this.NW = var1;
            h<"P">(this, 4186029779125966378L, var2);
         }
      } catch (IllegalArgumentException var4) {
         throw h<"V">(var4, 4181133485692750140L, var2);
      }
   }

   public mj l() {
      return this.NE;
   }

   public void n(mj param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/qx.eb J
      // 03: ldc2_w 6862054321633
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 6773546812285447001
      // 0b: lload 2
      // 0c: invokedynamic V (JJ)[Ljava/lang/String; bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 1
      // 12: aconst_null
      // 13: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 16: pop
      // 17: astore 4
      // 19: aload 1
      // 1a: aload 4
      // 1c: ifnull 69
      // 1f: ldc2_w 6774327663460281186
      // 22: lload 2
      // 23: invokedynamic â (JJ)La/mj; bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28: if_acmpne 68
      // 2b: goto 38
      // 2e: ldc2_w 6780782190686661920
      // 31: lload 2
      // 32: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: athrow
      // 38: aload 0
      // 39: getfield a/qx.NZ La/tA;
      // 3c: ldc2_w 6775422374980128756
      // 3f: lload 2
      // 40: invokedynamic â (JJ)La/tA; bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45: if_acmpne 68
      // 48: goto 55
      // 4b: ldc2_w 6780782190686661920
      // 4e: lload 2
      // 4f: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54: athrow
      // 55: new java/lang/IllegalArgumentException
      // 58: dup
      // 59: aconst_null
      // 5a: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 5d: athrow
      // 5e: ldc2_w 6780782190686661920
      // 61: lload 2
      // 62: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 67: athrow
      // 68: aload 1
      // 69: aload 0
      // 6a: getfield a/qx.NE La/mj;
      // 6d: if_acmpeq 8c
      // 70: aload 0
      // 71: aload 1
      // 72: putfield a/qx.NE La/mj;
      // 75: aload 0
      // 76: ldc2_w 6776703984600871478
      // 79: lload 2
      // 7a: invokedynamic P (Ljava/lang/Object;JJ)V bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7f: goto 8c
      // 82: ldc2_w 6780782190686661920
      // 85: lload 2
      // 86: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8b: athrow
      // 8c: return
      // try (12 -> 19): 20 java/lang/IllegalArgumentException
      // try (15 -> 30): 31 java/lang/IllegalArgumentException
      // try (24 -> 40): 40 java/lang/IllegalArgumentException
      // try (45 -> 55): 56 java/lang/IllegalArgumentException
   }

   public boolean W() {
      return this.NP;
   }

   public void N(boolean var1) {
      long var2 = eb ^ 26763697483845L;

      try {
         if (var1 != this.NP) {
            this.NP = var1;
            h<"P">(this, 4877308461118582674L, var2);
         }
      } catch (IllegalArgumentException var4) {
         throw h<"V">(var4, 4881395203716247684L, var2);
      }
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
      // 000: getstatic a/qx.eb J
      // 003: ldc2_w 2270295032885
      // 006: lxor
      // 007: lstore 5
      // 009: ldc2_w 4022977656678941325
      // 00c: lload 5
      // 00e: invokedynamic V (JJ)[Ljava/lang/String; bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 013: aload 0
      // 014: aload 1
      // 015: lload 2
      // 016: aload 4
      // 018: invokespecial a/qB.l (La/MQ;JLa/Po;)V
      // 01b: astore 7
      // 01d: lload 2
      // 01e: ldc2_w 4023626479436467016
      // 021: lload 5
      // 023: invokedynamic â (JJ)La/Ko; bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 028: ldc2_w 4020778239278539191
      // 02b: lload 5
      // 02d: invokedynamic P (Ljava/lang/Object;JJ)J bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 032: land
      // 033: aload 7
      // 035: ifnull 0bd
      // 038: lconst_0
      // 039: lcmp
      // 03a: ifeq 094
      // 03d: goto 04b
      // 040: ldc2_w 4021196961351861492
      // 043: lload 5
      // 045: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04a: athrow
      // 04b: aload 1
      // 04c: ldc2_w 4023626479436467016
      // 04f: lload 5
      // 051: invokedynamic â (JJ)La/Ko; bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 056: ldc2_w 4023456524973091891
      // 059: lload 5
      // 05b: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)La/mj; bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 060: astore 8
      // 062: aload 0
      // 063: aload 8
      // 065: aload 7
      // 067: ifnull 085
      // 06a: ifnonnull 088
      // 06d: goto 07b
      // 070: ldc2_w 4021196961351861492
      // 073: lload 5
      // 075: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07a: athrow
      // 07b: ldc2_w 4021547794196600588
      // 07e: lload 5
      // 080: invokedynamic â (JJ)La/mj; bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 085: goto 08a
      // 088: aload 8
      // 08a: ldc2_w 4019732969711580478
      // 08d: lload 5
      // 08f: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 094: lload 2
      // 095: ldc2_w 4025861238624798815
      // 098: lload 5
      // 09a: invokedynamic â (JJ)La/Ko; bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09f: ldc2_w 4020778239278539191
      // 0a2: lload 5
      // 0a4: invokedynamic P (Ljava/lang/Object;JJ)J bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a9: aload 7
      // 0ab: ifnull 122
      // 0ae: land
      // 0af: goto 0bd
      // 0b2: ldc2_w 4021196961351861492
      // 0b5: lload 5
      // 0b7: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bc: athrow
      // 0bd: lconst_0
      // 0be: lcmp
      // 0bf: ifeq 10b
      // 0c2: aload 1
      // 0c3: ldc2_w 4025861238624798815
      // 0c6: lload 5
      // 0c8: invokedynamic â (JJ)La/Ko; bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cd: ldc2_w 4021261964453081909
      // 0d0: lload 5
      // 0d2: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)La/B6; bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d7: astore 8
      // 0d9: aload 0
      // 0da: aload 8
      // 0dc: aload 7
      // 0de: ifnull 0fc
      // 0e1: ifnonnull 0ff
      // 0e4: goto 0f2
      // 0e7: ldc2_w 4021196961351861492
      // 0ea: lload 5
      // 0ec: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f1: athrow
      // 0f2: ldc2_w 4023859171463081904
      // 0f5: lload 5
      // 0f7: invokedynamic â (JJ)La/B6; bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fc: goto 101
      // 0ff: aload 8
      // 101: ldc2_w 4021923011370654609
      // 104: lload 5
      // 106: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10b: lload 2
      // 10c: ldc2_w 4024917702197285809
      // 10f: lload 5
      // 111: invokedynamic â (JJ)La/Ko; bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 116: ldc2_w 4020778239278539191
      // 119: lload 5
      // 11b: invokedynamic P (Ljava/lang/Object;JJ)J bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 120: land
      // 121: lconst_0
      // 122: lcmp
      // 123: ifeq 170
      // 126: aload 0
      // 127: aload 1
      // 128: ldc2_w 4024917702197285809
      // 12b: lload 5
      // 12d: invokedynamic â (JJ)La/Ko; bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 132: bipush 0
      // 133: ldc2_w 4021103657739137670
      // 136: lload 5
      // 138: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;IJJ)I bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13d: aload 7
      // 13f: ifnull 162
      // 142: goto 150
      // 145: ldc2_w 4021196961351861492
      // 148: lload 5
      // 14a: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14f: athrow
      // 150: ifeq 165
      // 153: goto 161
      // 156: ldc2_w 4021196961351861492
      // 159: lload 5
      // 15b: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 160: athrow
      // 161: bipush 1
      // 162: goto 166
      // 165: bipush 0
      // 166: ldc2_w 4021679595304491163
      // 169: lload 5
      // 16b: invokedynamic P (Ljava/lang/Object;ZJJ)V bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 170: return
      // try (13 -> 26): 27 java/lang/IllegalArgumentException
      // try (39 -> 44): 45 java/lang/IllegalArgumentException
      // try (57 -> 67): 68 java/lang/IllegalArgumentException
      // try (83 -> 88): 89 java/lang/IllegalArgumentException
      // try (110 -> 123): 124 java/lang/IllegalArgumentException
      // try (112 -> 129): 130 java/lang/IllegalArgumentException
   }

   @Override
   protected boolean k() {
      return true;
   }

   @Override
   protected void I(float param1, float param2, float param3, float param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/qx.eb J
      // 003: ldc2_w 79187478557155
      // 006: lxor
      // 007: lstore 5
      // 009: lload 5
      // 00b: dup2
      // 00c: ldc2_w 44878179500305
      // 00f: lxor
      // 010: lstore 7
      // 012: dup2
      // 013: ldc2_w 114357109940564
      // 016: lxor
      // 017: dup2
      // 018: bipush 32
      // 01a: lushr
      // 01b: l2i
      // 01c: istore 9
      // 01e: dup2
      // 01f: bipush 32
      // 021: lshl
      // 022: bipush 48
      // 024: lushr
      // 025: l2i
      // 026: istore 10
      // 028: dup2
      // 029: bipush 48
      // 02b: lshl
      // 02c: bipush 48
      // 02e: lushr
      // 02f: l2i
      // 030: istore 11
      // 032: pop2
      // 033: dup2
      // 034: ldc2_w 66749588940125
      // 037: lxor
      // 038: lstore 12
      // 03a: dup2
      // 03b: ldc2_w 78695157432841
      // 03e: lxor
      // 03f: lstore 14
      // 041: dup2
      // 042: ldc2_w 128562122393364
      // 045: lxor
      // 046: lstore 16
      // 048: dup2
      // 049: ldc2_w 117666626129090
      // 04c: lxor
      // 04d: lstore 18
      // 04f: pop2
      // 050: ldc2_w -9078633662311286949
      // 053: lload 5
      // 055: invokedynamic V (JJ)[Ljava/lang/String; bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05a: aload 0
      // 05b: getfield a/qx.NZ La/tA;
      // 05e: fload 1
      // 05f: fload 3
      // 060: ldc2_w -9078082623533356336
      // 063: lload 5
      // 065: invokedynamic P (Ljava/lang/Object;FFJJ)F bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06a: fstore 21
      // 06c: astore 20
      // 06e: aload 0
      // 06f: getfield a/qx.NZ La/tA;
      // 072: fload 2
      // 073: fload 4
      // 075: ldc2_w -9078082623533356336
      // 078: lload 5
      // 07a: invokedynamic P (Ljava/lang/Object;FFJJ)F bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07f: fstore 22
      // 081: aload 0
      // 082: getfield a/qx.Na La/tA;
      // 085: fload 1
      // 086: fload 3
      // 087: ldc2_w -9078082623533356336
      // 08a: lload 5
      // 08c: invokedynamic P (Ljava/lang/Object;FFJJ)F bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 091: fstore 23
      // 093: aload 0
      // 094: getfield a/qx.Na La/tA;
      // 097: fload 2
      // 098: fload 4
      // 09a: ldc2_w -9078082623533356336
      // 09d: lload 5
      // 09f: invokedynamic P (Ljava/lang/Object;FFJJ)F bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a4: fstore 24
      // 0a6: aload 0
      // 0a7: aload 20
      // 0a9: ifnull 12c
      // 0ac: aload 0
      // 0ad: ldc2_w -9077631060511194908
      // 0b0: lload 5
      // 0b2: invokedynamic P (Ljava/lang/Object;JJ)I bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b7: lload 7
      // 0b9: dup2_x1
      // 0ba: pop2
      // 0bb: bipush 2
      // 0bc: anewarray 248
      // 0bf: dup_x1
      // 0c0: swap
      // 0c1: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0c4: bipush 1
      // 0c5: swap
      // 0c6: aastore
      // 0c7: dup_x2
      // 0c8: dup_x2
      // 0c9: pop
      // 0ca: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0cd: bipush 0
      // 0ce: swap
      // 0cf: aastore
      // 0d0: ldc2_w -9076700188390038145
      // 0d3: lload 5
      // 0d5: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0da: aload 0
      // 0db: getfield a/qx.NP Z
      // 0de: ifeq 12b
      // 0e1: goto 0ef
      // 0e4: ldc2_w -9072392318096199390
      // 0e7: lload 5
      // 0e9: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ee: athrow
      // 0ef: aload 0
      // 0f0: lload 18
      // 0f2: fload 22
      // 0f4: fload 24
      // 0f6: bipush 3
      // 0f7: anewarray 248
      // 0fa: dup_x1
      // 0fb: swap
      // 0fc: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0ff: bipush 2
      // 100: swap
      // 101: aastore
      // 102: dup_x1
      // 103: swap
      // 104: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 107: bipush 1
      // 108: swap
      // 109: aastore
      // 10a: dup_x2
      // 10b: dup_x2
      // 10c: pop
      // 10d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 110: bipush 0
      // 111: swap
      // 112: aastore
      // 113: ldc2_w -9077920385795427678
      // 116: lload 5
      // 118: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11d: goto 15a
      // 120: ldc2_w -9072392318096199390
      // 123: lload 5
      // 125: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12a: athrow
      // 12b: aload 0
      // 12c: iload 9
      // 12e: iload 10
      // 130: i2s
      // 131: iload 11
      // 133: i2s
      // 134: bipush 3
      // 135: anewarray 248
      // 138: dup_x1
      // 139: swap
      // 13a: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 13d: bipush 2
      // 13e: swap
      // 13f: aastore
      // 140: dup_x1
      // 141: swap
      // 142: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 145: bipush 1
      // 146: swap
      // 147: aastore
      // 148: dup_x1
      // 149: swap
      // 14a: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 14d: bipush 0
      // 14e: swap
      // 14f: aastore
      // 150: ldc2_w -9075776710766543141
      // 153: lload 5
      // 155: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15a: istore 25
      // 15c: bipush 0
      // 15d: istore 26
      // 15f: fconst_0
      // 160: fstore 27
      // 162: aload 0
      // 163: ldc2_w -9076594229496322064
      // 166: lload 5
      // 168: invokedynamic P (Ljava/lang/Object;JJ)F bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16d: iload 25
      // 16f: bipush 1
      // 170: isub
      // 171: i2f
      // 172: fmul
      // 173: fstore 28
      // 175: bipush 0
      // 176: istore 29
      // 178: bipush 0
      // 179: istore 30
      // 17b: iload 29
      // 17d: iload 25
      // 17f: if_icmpge 220
      // 182: iload 26
      // 184: aload 0
      // 185: lload 12
      // 187: iload 29
      // 189: iload 30
      // 18b: fload 22
      // 18d: fload 24
      // 18f: bipush 5
      // 190: anewarray 248
      // 193: dup_x1
      // 194: swap
      // 195: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 198: bipush 4
      // 199: swap
      // 19a: aastore
      // 19b: dup_x1
      // 19c: swap
      // 19d: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 1a0: bipush 3
      // 1a1: swap
      // 1a2: aastore
      // 1a3: dup_x1
      // 1a4: swap
      // 1a5: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1a8: bipush 2
      // 1a9: swap
      // 1aa: aastore
      // 1ab: dup_x1
      // 1ac: swap
      // 1ad: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1b0: bipush 1
      // 1b1: swap
      // 1b2: aastore
      // 1b3: dup_x2
      // 1b4: dup_x2
      // 1b5: pop
      // 1b6: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1b9: bipush 0
      // 1ba: swap
      // 1bb: aastore
      // 1bc: ldc2_w -9075817823961221789
      // 1bf: lload 5
      // 1c1: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c6: ior
      // 1c7: aload 20
      // 1c9: ifnull 222
      // 1cc: istore 26
      // 1ce: aload 20
      // 1d0: fload 27
      // 1d2: aload 0
      // 1d3: getfield a/qx.N5 [F
      // 1d6: iload 29
      // 1d8: faload
      // 1d9: invokestatic java/lang/Math.max (FF)F
      // 1dc: fstore 27
      // 1de: fload 28
      // 1e0: aload 0
      // 1e1: getfield a/qx.Nv [F
      // 1e4: iload 29
      // 1e6: faload
      // 1e7: fadd
      // 1e8: fstore 28
      // 1ea: aload 0
      // 1eb: getfield a/qx.Nc [I
      // 1ee: iload 29
      // 1f0: iinc 29 1
      // 1f3: iaload
      // 1f4: istore 30
      // 1f6: ifnonnull 17b
      // 1f9: ldc2_w -9078569473672926691
      // 1fc: lload 5
      // 1fe: invokedynamic V (JJ)Z bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 203: ifeq 215
      // 206: bipush 0
      // 207: goto 216
      // 20a: ldc2_w -9072392318096199390
      // 20d: lload 5
      // 20f: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 214: athrow
      // 215: bipush 1
      // 216: ldc2_w -9070315214245664850
      // 219: lload 5
      // 21b: invokedynamic V (ZJJ)V bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 220: iload 26
      // 222: ifeq 235
      // 225: fload 22
      // 227: goto 23e
      // 22a: ldc2_w -9072392318096199390
      // 22d: lload 5
      // 22f: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 234: athrow
      // 235: fload 27
      // 237: fload 21
      // 239: fload 22
      // 23b: invokestatic java/lang/Math.clamp (FFF)F
      // 23e: fstore 29
      // 240: fload 28
      // 242: fload 23
      // 244: fload 24
      // 246: invokestatic java/lang/Math.clamp (FFF)F
      // 249: fstore 30
      // 24b: iload 25
      // 24d: bipush 1
      // 24e: if_icmpne 267
      // 251: aload 0
      // 252: getfield a/qx.Nv [F
      // 255: bipush 0
      // 256: fload 30
      // 258: fastore
      // 259: goto 267
      // 25c: ldc2_w -9072392318096199390
      // 25f: lload 5
      // 261: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 266: athrow
      // 267: fconst_0
      // 268: fstore 31
      // 26a: bipush 0
      // 26b: istore 32
      // 26d: bipush 0
      // 26e: istore 33
      // 270: iload 32
      // 272: iload 25
      // 274: if_icmpge 315
      // 277: aload 0
      // 278: iload 32
      // 27a: lload 14
      // 27c: iload 33
      // 27e: bipush 3
      // 27f: anewarray 248
      // 282: dup_x1
      // 283: swap
      // 284: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 287: bipush 2
      // 288: swap
      // 289: aastore
      // 28a: dup_x2
      // 28b: dup_x2
      // 28c: pop
      // 28d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 290: bipush 1
      // 291: swap
      // 292: aastore
      // 293: dup_x1
      // 294: swap
      // 295: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 298: bipush 0
      // 299: swap
      // 29a: aastore
      // 29b: ldc2_w -9077894890626184075
      // 29e: lload 5
      // 2a0: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a5: aload 20
      // 2a7: aload 0
      // 2a8: iload 32
      // 2aa: iload 33
      // 2ac: fload 29
      // 2ae: lload 16
      // 2b0: fload 31
      // 2b2: bipush 5
      // 2b3: anewarray 248
      // 2b6: dup_x1
      // 2b7: swap
      // 2b8: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 2bb: bipush 4
      // 2bc: swap
      // 2bd: aastore
      // 2be: dup_x2
      // 2bf: dup_x2
      // 2c0: pop
      // 2c1: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2c4: bipush 3
      // 2c5: swap
      // 2c6: aastore
      // 2c7: dup_x1
      // 2c8: swap
      // 2c9: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 2cc: bipush 2
      // 2cd: swap
      // 2ce: aastore
      // 2cf: dup_x1
      // 2d0: swap
      // 2d1: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 2d4: bipush 1
      // 2d5: swap
      // 2d6: aastore
      // 2d7: dup_x1
      // 2d8: swap
      // 2d9: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 2dc: bipush 0
      // 2dd: swap
      // 2de: aastore
      // 2df: ldc2_w -9075518750036413520
      // 2e2: lload 5
      // 2e4: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e9: ifnull 375
      // 2ec: fload 31
      // 2ee: aload 0
      // 2ef: getfield a/qx.Nv [F
      // 2f2: iload 32
      // 2f4: faload
      // 2f5: aload 0
      // 2f6: ldc2_w -9076594229496322064
      // 2f9: lload 5
      // 2fb: invokedynamic P (Ljava/lang/Object;JJ)F bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 300: fadd
      // 301: fadd
      // 302: fstore 31
      // 304: aload 20
      // 306: aload 0
      // 307: getfield a/qx.Nc [I
      // 30a: iload 32
      // 30c: iinc 32 1
      // 30f: iaload
      // 310: istore 33
      // 312: ifnonnull 270
      // 315: aload 0
      // 316: fload 27
      // 318: fload 29
      // 31a: ldc2_w -9072273392267268433
      // 31d: lload 5
      // 31f: invokedynamic P (Ljava/lang/Object;FFJJ)V bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 324: aload 0
      // 325: fload 28
      // 327: aload 20
      // 329: ifnull 396
      // 32c: fload 30
      // 32e: ldc2_w -9072273392267268433
      // 331: lload 5
      // 333: invokedynamic P (Ljava/lang/Object;FFJJ)V bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 338: aload 0
      // 339: aload 0
      // 33a: getfield a/qx.NZ La/tA;
      // 33d: fload 29
      // 33f: fload 30
      // 341: ldc2_w -9078082623533356336
      // 344: lload 5
      // 346: invokedynamic P (Ljava/lang/Object;FFJJ)F bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34b: aload 0
      // 34c: getfield a/qx.NZ La/tA;
      // 34f: fload 30
      // 351: fload 29
      // 353: ldc2_w -9078082623533356336
      // 356: lload 5
      // 358: invokedynamic P (Ljava/lang/Object;FFJJ)F bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35d: ldc2_w -9075073445554398587
      // 360: lload 5
      // 362: invokedynamic P (Ljava/lang/Object;FFJJ)V bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 367: goto 375
      // 36a: ldc2_w -9072392318096199390
      // 36d: lload 5
      // 36f: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 374: athrow
      // 375: aload 0
      // 376: getfield a/qx.Ng [F
      // 379: bipush 0
      // 37a: faload
      // 37b: invokestatic java/lang/Float.isNaN (F)Z
      // 37e: ifne 3a0
      // 381: aload 0
      // 382: aload 0
      // 383: getfield a/qx.Ng [F
      // 386: bipush 0
      // 387: faload
      // 388: goto 396
      // 38b: ldc2_w -9072392318096199390
      // 38e: lload 5
      // 390: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 395: athrow
      // 396: ldc2_w -9074992259394570786
      // 399: lload 5
      // 39b: invokedynamic P (Ljava/lang/Object;FJJ)V bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a0: return
      // try (85 -> 116): 117 java/lang/IllegalArgumentException
      // try (88 -> 150): 150 java/lang/IllegalArgumentException
      // try (274 -> 280): 280 java/lang/IllegalArgumentException
      // try (289 -> 292): 292 java/lang/IllegalArgumentException
      // try (306 -> 314): 315 java/lang/IllegalArgumentException
      // try (420 -> 452): 453 java/lang/IllegalArgumentException
      // try (457 -> 468): 469 java/lang/IllegalArgumentException
   }

   private int U(Object[] var1) {
      int var2 = (Integer)var1[0];
      int var3 = (Integer)var1[1];
      int var4 = (Integer)var1[2];
      long var5 = ((long)var2 << 32 | (long)var3 << 48 >>> 32 | (long)var4 << 48 >>> 48) ^ eb;
      this.Nc[0] = h<"P">(this, -3411846021491862969L, var5);
      return 1;
   }

   private int V(Object[] param1) {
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
      // 004: checkcast java/lang/Float
      // 007: invokevirtual java/lang/Float.floatValue ()F
      // 00a: fstore 2
      // 00b: dup
      // 00c: bipush 0
      // 00d: aaload
      // 00e: checkcast java/lang/Long
      // 011: invokevirtual java/lang/Long.longValue ()J
      // 014: lstore 3
      // 015: dup
      // 016: bipush 1
      // 017: aaload
      // 018: checkcast java/lang/Float
      // 01b: invokevirtual java/lang/Float.floatValue ()F
      // 01e: fstore 5
      // 020: pop
      // 021: getstatic a/qx.eb J
      // 024: lload 3
      // 025: lxor
      // 026: lstore 3
      // 027: lload 3
      // 028: dup2
      // 029: ldc2_w 119035437819812
      // 02c: lxor
      // 02d: lstore 6
      // 02f: dup2
      // 030: ldc2_w 14350813760101
      // 033: lxor
      // 034: lstore 8
      // 036: pop2
      // 037: ldc2_w 9022754555952744558
      // 03a: lload 3
      // 03b: invokedynamic V (JJ)[Ljava/lang/String; bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 040: astore 10
      // 042: fload 5
      // 044: ldc_w Infinity
      // 047: fcmpl
      // 048: aload 10
      // 04a: ifnull 099
      // 04d: ifne 098
      // 050: goto 05d
      // 053: ldc2_w 9019890914171375127
      // 056: lload 3
      // 057: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05c: athrow
      // 05d: new java/lang/IllegalStateException
      // 060: dup
      // 061: aload 0
      // 062: lload 8
      // 064: bipush 1
      // 065: anewarray 248
      // 068: dup_x2
      // 069: dup_x2
      // 06a: pop
      // 06b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 06e: bipush 0
      // 06f: swap
      // 070: aastore
      // 071: ldc2_w 9023417556656772548
      // 074: lload 3
      // 075: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07a: aload 0
      // 07b: getfield a/qx.NZ La/tA;
      // 07e: ldc2_w 9023147616640866408
      // 081: lload 3
      // 082: invokedynamic P (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 087: pop
      // 088: pop
      // 089: aconst_null
      // 08a: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 08d: athrow
      // 08e: ldc2_w 9019890914171375127
      // 091: lload 3
      // 092: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 097: athrow
      // 098: bipush 0
      // 099: istore 11
      // 09b: bipush 0
      // 09c: istore 12
      // 09e: fconst_0
      // 09f: fstore 13
      // 0a1: bipush 0
      // 0a2: istore 14
      // 0a4: iload 14
      // 0a6: aload 0
      // 0a7: ldc2_w 9020906984169045969
      // 0aa: lload 3
      // 0ab: invokedynamic P (Ljava/lang/Object;JJ)I bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b0: if_icmpge 196
      // 0b3: aload 10
      // 0b5: ifnull 1b0
      // 0b8: aload 0
      // 0b9: aload 0
      // 0ba: iload 14
      // 0bc: ldc2_w 9020288921027097303
      // 0bf: lload 3
      // 0c0: invokedynamic P (Ljava/lang/Object;IJJ)La/OB; bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c5: fload 5
      // 0c7: fload 2
      // 0c8: lload 6
      // 0ca: bipush 4
      // 0cb: anewarray 248
      // 0ce: dup_x2
      // 0cf: dup_x2
      // 0d0: pop
      // 0d1: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0d4: bipush 3
      // 0d5: swap
      // 0d6: aastore
      // 0d7: dup_x1
      // 0d8: swap
      // 0d9: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0dc: bipush 2
      // 0dd: swap
      // 0de: aastore
      // 0df: dup_x1
      // 0e0: swap
      // 0e1: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0e4: bipush 1
      // 0e5: swap
      // 0e6: aastore
      // 0e7: dup_x1
      // 0e8: swap
      // 0e9: bipush 0
      // 0ea: swap
      // 0eb: aastore
      // 0ec: ldc2_w 9021596575091512092
      // 0ef: lload 3
      // 0f0: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)F bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f5: fstore 15
      // 0f7: iload 12
      // 0f9: ifne 10b
      // 0fc: fload 15
      // 0fe: goto 11b
      // 101: ldc2_w 9019890914171375127
      // 104: lload 3
      // 105: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10a: athrow
      // 10b: fload 13
      // 10d: aload 0
      // 10e: ldc2_w 9024087880038029509
      // 111: lload 3
      // 112: invokedynamic P (Ljava/lang/Object;JJ)F bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 117: fadd
      // 118: fload 15
      // 11a: fadd
      // 11b: fstore 16
      // 11d: lconst_0
      // 11e: lload 3
      // 11f: lcmp
      // 120: ifgt 128
      // 123: aload 10
      // 125: ifnull 18b
      // 128: iload 12
      // 12a: ifle 187
      // 12d: goto 13a
      // 130: ldc2_w 9019890914171375127
      // 133: lload 3
      // 134: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 139: athrow
      // 13a: fload 16
      // 13c: aload 10
      // 13e: ifnull 189
      // 141: goto 14e
      // 144: ldc2_w 9019890914171375127
      // 147: lload 3
      // 148: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14d: athrow
      // 14e: fload 5
      // 150: ldc2_w 9021789827798307316
      // 153: lload 3
      // 154: invokedynamic V (FFJJ)Z bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 159: ifeq 187
      // 15c: goto 169
      // 15f: ldc2_w 9019890914171375127
      // 162: lload 3
      // 163: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 168: athrow
      // 169: aload 0
      // 16a: getfield a/qx.Nc [I
      // 16d: iload 11
      // 16f: iinc 11 1
      // 172: iload 14
      // 174: iastore
      // 175: lload 3
      // 176: lconst_1
      // 177: lcmp
      // 178: ifle 191
      // 17b: aload 10
      // 17d: fload 15
      // 17f: fstore 13
      // 181: bipush 1
      // 182: istore 12
      // 184: ifnonnull 18e
      // 187: fload 16
      // 189: fstore 13
      // 18b: iinc 12 1
      // 18e: iinc 14 1
      // 191: aload 10
      // 193: ifnonnull 0a4
      // 196: lconst_1
      // 197: lload 3
      // 198: lcmp
      // 199: ifgt 1b0
      // 19c: aload 0
      // 19d: getfield a/qx.Nc [I
      // 1a0: iload 11
      // 1a2: iinc 11 1
      // 1a5: aload 0
      // 1a6: ldc2_w 9020906984169045969
      // 1a9: lload 3
      // 1aa: invokedynamic P (Ljava/lang/Object;JJ)I bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1af: iastore
      // 1b0: iload 11
      // 1b2: ireturn
      // try (38 -> 44): 45 java/lang/IllegalArgumentException
      // try (43 -> 75): 75 java/lang/IllegalArgumentException
      // try (134 -> 138): 138 java/lang/IllegalArgumentException
      // try (155 -> 159): 160 java/lang/IllegalArgumentException
      // try (157 -> 167): 168 java/lang/IllegalArgumentException
      // try (164 -> 177): 178 java/lang/IllegalArgumentException
   }

   private boolean J(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 3
      // 003: aaload
      // 004: checkcast java/lang/Float
      // 007: invokevirtual java/lang/Float.floatValue ()F
      // 00a: fstore 4
      // 00c: dup
      // 00d: bipush 0
      // 00e: aaload
      // 00f: checkcast java/lang/Long
      // 012: invokevirtual java/lang/Long.longValue ()J
      // 015: lstore 6
      // 017: dup
      // 018: bipush 2
      // 019: aaload
      // 01a: checkcast java/lang/Integer
      // 01d: invokevirtual java/lang/Integer.intValue ()I
      // 020: istore 5
      // 022: dup
      // 023: bipush 4
      // 024: aaload
      // 025: checkcast java/lang/Float
      // 028: invokevirtual java/lang/Float.floatValue ()F
      // 02b: fstore 2
      // 02c: dup
      // 02d: bipush 1
      // 02e: aaload
      // 02f: checkcast java/lang/Integer
      // 032: invokevirtual java/lang/Integer.intValue ()I
      // 035: istore 3
      // 036: pop
      // 037: getstatic a/qx.eb J
      // 03a: lload 6
      // 03c: lxor
      // 03d: lstore 6
      // 03f: lload 6
      // 041: dup2
      // 042: ldc2_w 10841636778605
      // 045: lxor
      // 046: lstore 8
      // 048: dup2
      // 049: ldc2_w 74493527066541
      // 04c: lxor
      // 04d: lstore 10
      // 04f: dup2
      // 050: ldc2_w 12667288720442
      // 053: lxor
      // 054: lstore 12
      // 056: dup2
      // 057: ldc2_w 62539637767998
      // 05a: lxor
      // 05b: lstore 14
      // 05d: dup2
      // 05e: ldc2_w 60934108992051
      // 061: lxor
      // 062: lstore 16
      // 064: dup2
      // 065: ldc2_w 13419971862318
      // 068: lxor
      // 069: lstore 18
      // 06b: pop2
      // 06c: ldc2_w 1488462525935886833
      // 06f: lload 6
      // 071: invokedynamic V (JJ)[Ljava/lang/String; bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 076: aload 0
      // 077: getfield a/qx.Nc [I
      // 07a: iload 3
      // 07b: iaload
      // 07c: istore 21
      // 07e: astore 20
      // 080: aload 0
      // 081: ldc2_w 1487128699339370842
      // 084: lload 6
      // 086: invokedynamic P (Ljava/lang/Object;JJ)F bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08b: bipush 0
      // 08c: iload 21
      // 08e: iload 5
      // 090: isub
      // 091: bipush 1
      // 092: isub
      // 093: invokestatic java/lang/Math.max (II)I
      // 096: i2f
      // 097: fmul
      // 098: aload 0
      // 099: aload 20
      // 09b: ifnull 104
      // 09e: iload 5
      // 0a0: iload 21
      // 0a2: lload 8
      // 0a4: fload 4
      // 0a6: fload 2
      // 0a7: bipush 5
      // 0a8: anewarray 248
      // 0ab: dup_x1
      // 0ac: swap
      // 0ad: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0b0: bipush 4
      // 0b1: swap
      // 0b2: aastore
      // 0b3: dup_x1
      // 0b4: swap
      // 0b5: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0b8: bipush 3
      // 0b9: swap
      // 0ba: aastore
      // 0bb: dup_x2
      // 0bc: dup_x2
      // 0bd: pop
      // 0be: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0c1: bipush 2
      // 0c2: swap
      // 0c3: aastore
      // 0c4: dup_x1
      // 0c5: swap
      // 0c6: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0c9: bipush 1
      // 0ca: swap
      // 0cb: aastore
      // 0cc: dup_x1
      // 0cd: swap
      // 0ce: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0d1: bipush 0
      // 0d2: swap
      // 0d3: aastore
      // 0d4: ldc2_w 1487427997661019836
      // 0d7: lload 6
      // 0d9: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)F bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0de: fadd
      // 0df: aload 0
      // 0e0: getfield a/qx.NP Z
      // 0e3: ifeq 103
      // 0e6: goto 0f4
      // 0e9: ldc2_w 1491326229994743688
      // 0ec: lload 6
      // 0ee: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f3: athrow
      // 0f4: fconst_0
      // 0f5: goto 11d
      // 0f8: ldc2_w 1491326229994743688
      // 0fb: lload 6
      // 0fd: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 102: athrow
      // 103: aload 0
      // 104: lload 12
      // 106: bipush 1
      // 107: anewarray 248
      // 10a: dup_x2
      // 10b: dup_x2
      // 10c: pop
      // 10d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 110: bipush 0
      // 111: swap
      // 112: aastore
      // 113: ldc2_w 1488865108068426681
      // 116: lload 6
      // 118: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)F bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11d: fadd
      // 11e: fstore 22
      // 120: aload 20
      // 122: fload 22
      // 124: aload 0
      // 125: lload 16
      // 127: iload 5
      // 129: iload 21
      // 12b: fload 4
      // 12d: fload 22
      // 12f: fsub
      // 130: fload 2
      // 131: bipush 5
      // 132: anewarray 248
      // 135: dup_x1
      // 136: swap
      // 137: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 13a: bipush 4
      // 13b: swap
      // 13c: aastore
      // 13d: dup_x1
      // 13e: swap
      // 13f: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 142: bipush 3
      // 143: swap
      // 144: aastore
      // 145: dup_x1
      // 146: swap
      // 147: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 14a: bipush 2
      // 14b: swap
      // 14c: aastore
      // 14d: dup_x1
      // 14e: swap
      // 14f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 152: bipush 1
      // 153: swap
      // 154: aastore
      // 155: dup_x2
      // 156: dup_x2
      // 157: pop
      // 158: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 15b: bipush 0
      // 15c: swap
      // 15d: aastore
      // 15e: ldc2_w 1488303308850654039
      // 161: lload 6
      // 163: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)F bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 168: fadd
      // 169: fstore 22
      // 16b: aload 0
      // 16c: lload 14
      // 16e: iload 5
      // 170: iload 21
      // 172: bipush 3
      // 173: anewarray 248
      // 176: dup_x1
      // 177: swap
      // 178: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 17b: bipush 2
      // 17c: swap
      // 17d: aastore
      // 17e: dup_x1
      // 17f: swap
      // 180: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 183: bipush 1
      // 184: swap
      // 185: aastore
      // 186: dup_x2
      // 187: dup_x2
      // 188: pop
      // 189: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 18c: bipush 0
      // 18d: swap
      // 18e: aastore
      // 18f: ldc2_w 1490016818724030752
      // 192: lload 6
      // 194: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 199: istore 23
      // 19b: ifnull 244
      // 19e: iload 23
      // 1a0: ifeq 205
      // 1a3: goto 1b1
      // 1a6: ldc2_w 1491326229994743688
      // 1a9: lload 6
      // 1ab: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b0: athrow
      // 1b1: fload 22
      // 1b3: aload 0
      // 1b4: lload 18
      // 1b6: iload 5
      // 1b8: iload 21
      // 1ba: fload 4
      // 1bc: fload 22
      // 1be: fsub
      // 1bf: fload 4
      // 1c1: fload 2
      // 1c2: bipush 6
      // 1c4: anewarray 248
      // 1c7: dup_x1
      // 1c8: swap
      // 1c9: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 1cc: bipush 5
      // 1cd: swap
      // 1ce: aastore
      // 1cf: dup_x1
      // 1d0: swap
      // 1d1: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 1d4: bipush 4
      // 1d5: swap
      // 1d6: aastore
      // 1d7: dup_x1
      // 1d8: swap
      // 1d9: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 1dc: bipush 3
      // 1dd: swap
      // 1de: aastore
      // 1df: dup_x1
      // 1e0: swap
      // 1e1: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1e4: bipush 2
      // 1e5: swap
      // 1e6: aastore
      // 1e7: dup_x1
      // 1e8: swap
      // 1e9: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1ec: bipush 1
      // 1ed: swap
      // 1ee: aastore
      // 1ef: dup_x2
      // 1f0: dup_x2
      // 1f1: pop
      // 1f2: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1f5: bipush 0
      // 1f6: swap
      // 1f7: aastore
      // 1f8: ldc2_w 1491769479792612576
      // 1fb: lload 6
      // 1fd: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)F bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 202: fadd
      // 203: fstore 22
      // 205: aload 0
      // 206: getfield a/qx.N5 [F
      // 209: iload 3
      // 20a: fload 22
      // 20c: fastore
      // 20d: aload 0
      // 20e: lload 10
      // 210: iload 3
      // 211: iload 5
      // 213: iload 21
      // 215: bipush 4
      // 216: anewarray 248
      // 219: dup_x1
      // 21a: swap
      // 21b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 21e: bipush 3
      // 21f: swap
      // 220: aastore
      // 221: dup_x1
      // 222: swap
      // 223: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 226: bipush 2
      // 227: swap
      // 228: aastore
      // 229: dup_x1
      // 22a: swap
      // 22b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 22e: bipush 1
      // 22f: swap
      // 230: aastore
      // 231: dup_x2
      // 232: dup_x2
      // 233: pop
      // 234: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 237: bipush 0
      // 238: swap
      // 239: aastore
      // 23a: ldc2_w 1487341841114411545
      // 23d: lload 6
      // 23f: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 244: iload 23
      // 246: ireturn
      // try (71 -> 132): 133 java/lang/IllegalArgumentException
      // try (87 -> 139): 139 java/lang/IllegalArgumentException
      // try (236 -> 239): 240 java/lang/IllegalArgumentException
   }

   private float D(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 1
      // 01: dup
      // 02: bipush 3
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 5
      // 0c: dup
      // 0d: bipush 0
      // 0e: aaload
      // 0f: checkcast a/OB
      // 12: astore 4
      // 14: pop
      // 15: getstatic a/qx.eb J
      // 18: lload 5
      // 1a: lxor
      // 1b: lstore 5
      // 1d: ldc2_w -1629122672442516419
      // 20: lload 5
      // 22: invokedynamic V (JJ)[Ljava/lang/String; bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27: astore 7
      // 29: aload 7
      // 2b: aload 0
      // 2c: getfield a/qx.NZ La/tA;
      // 2f: aload 4
      // 31: ldc2_w -1622132892355289086
      // 34: lload 5
      // 36: invokedynamic V (Ljava/lang/Object;Ljava/lang/Object;JJ)La/CNC; bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b: astore 8
      // 3d: ifnull 99
      // 40: aload 8
      // 42: ldc2_w -1629784112486486229
      // 45: lload 5
      // 47: invokedynamic P (Ljava/lang/Object;JJ)Z bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c: ifeq 75
      // 4f: goto 5d
      // 52: ldc2_w -1621748837172651452
      // 55: lload 5
      // 57: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c: athrow
      // 5d: aload 8
      // 5f: ldc2_w -1622010715168096809
      // 62: lload 5
      // 64: invokedynamic P (Ljava/lang/Object;JJ)F bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 69: freturn
      // 6a: ldc2_w -1621748837172651452
      // 6d: lload 5
      // 6f: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 74: athrow
      // 75: aload 0
      // 76: getfield a/qx.NZ La/tA;
      // 79: aload 4
      // 7b: fconst_0
      // 7c: aload 1
      // 7d: bipush 1
      // 7e: aaload
      // 7f: checkcast java/lang/Float
      // 82: invokevirtual java/lang/Float.floatValue ()F
      // 85: fconst_0
      // 86: aload 1
      // 87: bipush 2
      // 88: aaload
      // 89: checkcast java/lang/Float
      // 8c: invokevirtual java/lang/Float.floatValue ()F
      // 8f: ldc2_w -1627667354990159571
      // 92: lload 5
      // 94: invokedynamic V (Ljava/lang/Object;Ljava/lang/Object;FFFFJJ)V bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 99: aload 0
      // 9a: getfield a/qx.NZ La/tA;
      // 9d: aload 4
      // 9f: ldc2_w -1628903851062641251
      // a2: lload 5
      // a4: invokedynamic V (Ljava/lang/Object;Ljava/lang/Object;JJ)F bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a9: aload 4
      // ab: ldc2_w -1628311743657013434
      // ae: lload 5
      // b0: invokedynamic P (Ljava/lang/Object;JJ)F bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b5: fmul
      // b6: freturn
      // try (29 -> 35): 36 java/lang/IllegalArgumentException
      // try (30 -> 45): 45 java/lang/IllegalArgumentException
   }

   private float K(Object[] param1) {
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
      // 00c: getstatic a/qx.eb J
      // 00f: lload 2
      // 010: lxor
      // 011: lstore 2
      // 012: ldc2_w -5520003599771433412
      // 015: lload 2
      // 016: invokedynamic V (JJ)[Ljava/lang/String; bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01b: fconst_0
      // 01c: fstore 5
      // 01e: astore 4
      // 020: bipush 0
      // 021: istore 6
      // 023: iload 6
      // 025: aload 0
      // 026: ldc2_w -5520841421750635735
      // 029: lload 2
      // 02a: invokedynamic P (Ljava/lang/Object;JJ)I bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02f: if_icmpge 0ad
      // 032: aload 0
      // 033: iload 6
      // 035: ldc2_w -5520474882145356196
      // 038: lload 2
      // 039: invokedynamic P (Ljava/lang/Object;IJJ)La/OB; bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03e: astore 7
      // 040: aload 4
      // 042: lload 2
      // 043: lconst_0
      // 044: lcmp
      // 045: ifle 0aa
      // 048: ifnull 0a8
      // 04b: aload 4
      // 04d: ifnull 119
      // 050: goto 05d
      // 053: ldc2_w -5512594574229143483
      // 056: lload 2
      // 057: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05c: athrow
      // 05d: aload 7
      // 05f: ldc2_w -5519685330048756409
      // 062: lload 2
      // 063: invokedynamic P (Ljava/lang/Object;JJ)F bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 068: fconst_0
      // 069: fcmpl
      // 06a: ifeq 0a5
      // 06d: goto 07a
      // 070: ldc2_w -5512594574229143483
      // 073: lload 2
      // 074: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 079: athrow
      // 07a: fload 5
      // 07c: aload 0
      // 07d: getfield a/qx.NZ La/tA;
      // 080: aload 7
      // 082: ldc2_w -5519784884125735012
      // 085: lload 2
      // 086: invokedynamic V (Ljava/lang/Object;Ljava/lang/Object;JJ)F bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08b: aload 0
      // 08c: ldc2_w -5517399293008947561
      // 08f: lload 2
      // 090: invokedynamic P (Ljava/lang/Object;JJ)F bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 095: fadd
      // 096: aload 7
      // 098: ldc2_w -5519685330048756409
      // 09b: lload 2
      // 09c: invokedynamic P (Ljava/lang/Object;JJ)F bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a1: fmul
      // 0a2: fadd
      // 0a3: fstore 5
      // 0a5: iinc 6 1
      // 0a8: aload 4
      // 0aa: ifnonnull 023
      // 0ad: lload 2
      // 0ae: lconst_0
      // 0af: lcmp
      // 0b0: iflt 119
      // 0b3: aload 0
      // 0b4: aload 4
      // 0b6: ifnull 0e0
      // 0b9: ldc2_w -5520584569463852669
      // 0bc: lload 2
      // 0bd: invokedynamic P (Ljava/lang/Object;JJ)I bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c2: ifne 119
      // 0c5: goto 0d2
      // 0c8: ldc2_w -5512594574229143483
      // 0cb: lload 2
      // 0cc: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d1: athrow
      // 0d2: aload 0
      // 0d3: goto 0e0
      // 0d6: ldc2_w -5512594574229143483
      // 0d9: lload 2
      // 0da: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0df: athrow
      // 0e0: aconst_null
      // 0e1: ldc2_w -5521379650928736992
      // 0e4: lload 2
      // 0e5: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ea: astore 6
      // 0ec: aload 6
      // 0ee: invokeinterface java/util/List.isEmpty ()Z 1
      // 0f3: ifne 119
      // 0f6: fload 5
      // 0f8: aload 0
      // 0f9: ldc2_w -5517399293008947561
      // 0fc: lload 2
      // 0fd: invokedynamic P (Ljava/lang/Object;JJ)F bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 102: aload 6
      // 104: invokeinterface java/util/List.getLast ()Ljava/lang/Object; 1
      // 109: checkcast a/OB
      // 10c: ldc2_w -5519685330048756409
      // 10f: lload 2
      // 110: invokedynamic P (Ljava/lang/Object;JJ)F bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 115: fmul
      // 116: fsub
      // 117: fstore 5
      // 119: fload 5
      // 11b: freturn
      // try (32 -> 40): 41 java/lang/IllegalArgumentException
      // try (38 -> 52): 53 java/lang/IllegalArgumentException
      // try (79 -> 90): 91 java/lang/IllegalArgumentException
      // try (86 -> 96): 97 java/lang/IllegalArgumentException
   }

   private float R(Object[] param1) {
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
      // 004: checkcast java/lang/Integer
      // 007: invokevirtual java/lang/Integer.intValue ()I
      // 00a: istore 2
      // 00b: dup
      // 00c: bipush 2
      // 00d: aaload
      // 00e: checkcast java/lang/Long
      // 011: invokevirtual java/lang/Long.longValue ()J
      // 014: lstore 6
      // 016: dup
      // 017: bipush 4
      // 018: aaload
      // 019: checkcast java/lang/Float
      // 01c: invokevirtual java/lang/Float.floatValue ()F
      // 01f: fstore 5
      // 021: dup
      // 022: bipush 1
      // 023: aaload
      // 024: checkcast java/lang/Integer
      // 027: invokevirtual java/lang/Integer.intValue ()I
      // 02a: istore 3
      // 02b: dup
      // 02c: bipush 3
      // 02d: aaload
      // 02e: checkcast java/lang/Float
      // 031: invokevirtual java/lang/Float.floatValue ()F
      // 034: fstore 4
      // 036: pop
      // 037: getstatic a/qx.eb J
      // 03a: lload 6
      // 03c: lxor
      // 03d: lstore 6
      // 03f: lload 6
      // 041: dup2
      // 042: ldc2_w 49014729625505
      // 045: lxor
      // 046: lstore 8
      // 048: pop2
      // 049: ldc2_w -7696084819131162517
      // 04c: lload 6
      // 04e: invokedynamic V (JJ)[Ljava/lang/String; bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 053: fconst_0
      // 054: fstore 11
      // 056: iload 2
      // 057: istore 12
      // 059: astore 10
      // 05b: iload 12
      // 05d: iload 3
      // 05e: if_icmpge 1b1
      // 061: aload 0
      // 062: iload 12
      // 064: ldc2_w -7697847841434707246
      // 067: lload 6
      // 069: invokedynamic P (Ljava/lang/Object;IJJ)La/OB; bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06e: astore 13
      // 070: aload 10
      // 072: aload 0
      // 073: getfield a/qx.NZ La/tA;
      // 076: aload 13
      // 078: ldc2_w -7698001323718747052
      // 07b: lload 6
      // 07d: invokedynamic V (Ljava/lang/Object;Ljava/lang/Object;JJ)La/CNC; bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 082: astore 14
      // 084: ifnull 160
      // 087: aload 14
      // 089: ldc2_w -7694428746265881731
      // 08c: lload 6
      // 08e: invokedynamic P (Ljava/lang/Object;JJ)Z bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 093: ifeq 10f
      // 096: goto 0a4
      // 099: ldc2_w -7698808833148869102
      // 09c: lload 6
      // 09e: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a3: athrow
      // 0a4: aload 0
      // 0a5: getfield a/qx.Nw La/nZ;
      // 0a8: iload 12
      // 0aa: aload 14
      // 0ac: ldc2_w -7698147294402511479
      // 0af: lload 6
      // 0b1: invokedynamic P (Ljava/lang/Object;JJ)F bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b6: aload 14
      // 0b8: ldc2_w -7697980010612047487
      // 0bb: lload 6
      // 0bd: invokedynamic P (Ljava/lang/Object;JJ)F bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c2: aload 14
      // 0c4: ldc2_w -7696183810785219842
      // 0c7: lload 6
      // 0c9: invokedynamic P (Ljava/lang/Object;JJ)F bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ce: bipush 4
      // 0cf: anewarray 248
      // 0d2: dup_x1
      // 0d3: swap
      // 0d4: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0d7: bipush 3
      // 0d8: swap
      // 0d9: aastore
      // 0da: dup_x1
      // 0db: swap
      // 0dc: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0df: bipush 2
      // 0e0: swap
      // 0e1: aastore
      // 0e2: dup_x1
      // 0e3: swap
      // 0e4: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0e7: bipush 1
      // 0e8: swap
      // 0e9: aastore
      // 0ea: dup_x1
      // 0eb: swap
      // 0ec: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0ef: bipush 0
      // 0f0: swap
      // 0f1: aastore
      // 0f2: ldc2_w -7698249225961532423
      // 0f5: lload 6
      // 0f7: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fc: aload 10
      // 0fe: ifnonnull 1a9
      // 101: goto 10f
      // 104: ldc2_w -7698808833148869102
      // 107: lload 6
      // 109: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10e: athrow
      // 10f: aload 0
      // 110: getfield a/qx.Nw La/nZ;
      // 113: iload 12
      // 115: fconst_0
      // 116: fconst_0
      // 117: fconst_0
      // 118: bipush 4
      // 119: anewarray 248
      // 11c: dup_x1
      // 11d: swap
      // 11e: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 121: bipush 3
      // 122: swap
      // 123: aastore
      // 124: dup_x1
      // 125: swap
      // 126: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 129: bipush 2
      // 12a: swap
      // 12b: aastore
      // 12c: dup_x1
      // 12d: swap
      // 12e: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 131: bipush 1
      // 132: swap
      // 133: aastore
      // 134: dup_x1
      // 135: swap
      // 136: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 139: bipush 0
      // 13a: swap
      // 13b: aastore
      // 13c: ldc2_w -7698249225961532423
      // 13f: lload 6
      // 141: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 146: aload 10
      // 148: lload 6
      // 14a: lconst_1
      // 14b: lcmp
      // 14c: ifle 1ae
      // 14f: ifnull 1ac
      // 152: goto 160
      // 155: ldc2_w -7698808833148869102
      // 158: lload 6
      // 15a: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15f: athrow
      // 160: aload 14
      // 162: ldc2_w -7693089018118272800
      // 165: lload 6
      // 167: invokedynamic P (Ljava/lang/Object;JJ)Z bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16c: ifne 1a9
      // 16f: fload 11
      // 171: aload 0
      // 172: aload 13
      // 174: fload 4
      // 176: fload 5
      // 178: lload 8
      // 17a: bipush 4
      // 17b: anewarray 248
      // 17e: dup_x2
      // 17f: dup_x2
      // 180: pop
      // 181: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 184: bipush 3
      // 185: swap
      // 186: aastore
      // 187: dup_x1
      // 188: swap
      // 189: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 18c: bipush 2
      // 18d: swap
      // 18e: aastore
      // 18f: dup_x1
      // 190: swap
      // 191: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 194: bipush 1
      // 195: swap
      // 196: aastore
      // 197: dup_x1
      // 198: swap
      // 199: bipush 0
      // 19a: swap
      // 19b: aastore
      // 19c: ldc2_w -7694850082842789095
      // 19f: lload 6
      // 1a1: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)F bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a6: fadd
      // 1a7: fstore 11
      // 1a9: iinc 12 1
      // 1ac: aload 10
      // 1ae: ifnonnull 05b
      // 1b1: fload 11
      // 1b3: freturn
      // try (67 -> 73): 74 java/lang/IllegalArgumentException
      // try (68 -> 124): 125 java/lang/IllegalArgumentException
      // try (78 -> 170): 171 java/lang/IllegalArgumentException
   }

   private float I(Object[] var1) {
      long var3 = (Long)var1[0];
      float var6 = (Float)var1[3];
      int var5 = (Integer)var1[1];
      float var7 = (Float)var1[4];
      int var2 = (Integer)var1[2];
      var3 = eb ^ var3;
      long var8 = var3 ^ 19942364622847L;
      String[] var10000 = h<"V">(-762167068435267531L, var3);
      float var11 = 0.0F;
      String[] var10 = var10000;
      int var12 = var5;

      while (var12 < var2) {
         OB var13 = h<"P">(this, var12, -759421019323254132L, var3);

         label34: {
            label33: {
               label32: {
                  try {
                     var10000 = var10;
                     if (var3 <= 0L) {
                        break label34;
                     }

                     if (var10 == null) {
                        break label33;
                     }

                     if (!h<"P">(h<"V">(this.NZ, var13, -759689812889125878L, var3), -764882981220685634L, var3)) {
                        break label32;
                     }
                  } catch (IllegalArgumentException var14) {
                     throw h<"V">(var14, -759304454745438644L, var3);
                  }

                  float var10003 = Math.max(0.0F, var6 - var11);
                  Object[] var10007 = new Object[]{null, null, null, var8};
                  var10007[2] = var7;
                  var10007[1] = var10003;
                  var10007[0] = var13;
                  var11 += h<"P">(this, var10007, -763263201771627705L, var3);
               }

               var12++;
            }

            var10000 = var10;
         }

         if (var10000 == null) {
            break;
         }
      }

      return var11;
   }

   private boolean z(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 1
      // 01: dup
      // 02: bipush 1
      // 03: aaload
      // 04: checkcast java/lang/Integer
      // 07: invokevirtual java/lang/Integer.intValue ()I
      // 0a: istore 2
      // 0b: dup
      // 0c: bipush 0
      // 0d: aaload
      // 0e: checkcast java/lang/Long
      // 11: invokevirtual java/lang/Long.longValue ()J
      // 14: lstore 3
      // 15: dup
      // 16: bipush 2
      // 17: aaload
      // 18: checkcast java/lang/Integer
      // 1b: invokevirtual java/lang/Integer.intValue ()I
      // 1e: istore 5
      // 20: pop
      // 21: getstatic a/qx.eb J
      // 24: lload 3
      // 25: lxor
      // 26: lstore 3
      // 27: ldc2_w -7466631059100848840
      // 2a: lload 3
      // 2b: invokedynamic V (JJ)[Ljava/lang/String; bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30: iload 2
      // 31: istore 7
      // 33: astore 6
      // 35: iload 7
      // 37: iload 5
      // 39: if_icmpge 95
      // 3c: aload 0
      // 3d: getfield a/qx.NZ La/tA;
      // 40: aload 0
      // 41: iload 7
      // 43: ldc2_w -7459947726561945727
      // 46: lload 3
      // 47: invokedynamic P (Ljava/lang/Object;IJJ)La/OB; bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c: ldc2_w -7460206556843486969
      // 4f: lload 3
      // 50: invokedynamic V (Ljava/lang/Object;Ljava/lang/Object;JJ)La/CNC; bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55: ldc2_w -7465608159004418514
      // 58: lload 3
      // 59: invokedynamic P (Ljava/lang/Object;JJ)Z bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e: aload 6
      // 60: lload 3
      // 61: lconst_0
      // 62: lcmp
      // 63: ifle 6b
      // 66: ifnull 9c
      // 69: aload 6
      // 6b: ifnull 8c
      // 6e: goto 7b
      // 71: ldc2_w -7459255016213599423
      // 74: lload 3
      // 75: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7a: athrow
      // 7b: ifeq 8d
      // 7e: goto 8b
      // 81: ldc2_w -7459255016213599423
      // 84: lload 3
      // 85: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8a: athrow
      // 8b: bipush 1
      // 8c: ireturn
      // 8d: iinc 7 1
      // 90: aload 6
      // 92: ifnonnull 35
      // 95: lload 3
      // 96: lconst_1
      // 97: lcmp
      // 98: ifle 3c
      // 9b: bipush 0
      // 9c: ireturn
      // try (33 -> 54): 55 java/lang/IllegalArgumentException
      // try (52 -> 60): 61 java/lang/IllegalArgumentException
   }

   private float k(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 3
      // 003: aaload
      // 004: checkcast java/lang/Float
      // 007: invokevirtual java/lang/Float.floatValue ()F
      // 00a: fstore 8
      // 00c: dup
      // 00d: bipush 1
      // 00e: aaload
      // 00f: checkcast java/lang/Integer
      // 012: invokevirtual java/lang/Integer.intValue ()I
      // 015: istore 2
      // 016: dup
      // 017: bipush 2
      // 018: aaload
      // 019: checkcast java/lang/Integer
      // 01c: invokevirtual java/lang/Integer.intValue ()I
      // 01f: istore 6
      // 021: dup
      // 022: bipush 4
      // 023: aaload
      // 024: checkcast java/lang/Float
      // 027: invokevirtual java/lang/Float.floatValue ()F
      // 02a: fstore 3
      // 02b: dup
      // 02c: bipush 0
      // 02d: aaload
      // 02e: checkcast java/lang/Long
      // 031: invokevirtual java/lang/Long.longValue ()J
      // 034: lstore 4
      // 036: pop
      // 037: getstatic a/qx.eb J
      // 03a: lload 4
      // 03c: lxor
      // 03d: lstore 4
      // 03f: lload 4
      // 041: dup2
      // 042: ldc2_w 112985580194523
      // 045: lxor
      // 046: lstore 9
      // 048: dup2
      // 049: ldc2_w 79382288240419
      // 04c: lxor
      // 04d: lstore 11
      // 04f: pop2
      // 050: ldc2_w -544647168709472984
      // 053: lload 4
      // 055: invokedynamic V (JJ)[Ljava/lang/String; bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05a: astore 13
      // 05c: fload 3
      // 05d: aload 13
      // 05f: ifnull 0f0
      // 062: ldc_w Infinity
      // 065: fcmpl
      // 066: ifne 0b5
      // 069: goto 077
      // 06c: ldc2_w -546250842109719727
      // 06f: lload 4
      // 071: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 076: athrow
      // 077: new java/lang/IllegalStateException
      // 07a: dup
      // 07b: aload 0
      // 07c: lload 11
      // 07e: bipush 1
      // 07f: anewarray 248
      // 082: dup_x2
      // 083: dup_x2
      // 084: pop
      // 085: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 088: bipush 0
      // 089: swap
      // 08a: aastore
      // 08b: ldc2_w -540472318268059518
      // 08e: lload 4
      // 090: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 095: aload 0
      // 096: getfield a/qx.NZ La/tA;
      // 099: ldc2_w -540733441789584082
      // 09c: lload 4
      // 09e: invokedynamic P (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a3: pop
      // 0a4: pop
      // 0a5: aconst_null
      // 0a6: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 0a9: athrow
      // 0aa: ldc2_w -546250842109719727
      // 0ad: lload 4
      // 0af: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b4: athrow
      // 0b5: aload 0
      // 0b6: getfield a/qx.Nw La/nZ;
      // 0b9: fload 8
      // 0bb: iload 2
      // 0bc: lload 9
      // 0be: iload 6
      // 0c0: bipush 4
      // 0c1: anewarray 248
      // 0c4: dup_x1
      // 0c5: swap
      // 0c6: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0c9: bipush 3
      // 0ca: swap
      // 0cb: aastore
      // 0cc: dup_x2
      // 0cd: dup_x2
      // 0ce: pop
      // 0cf: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0d2: bipush 2
      // 0d3: swap
      // 0d4: aastore
      // 0d5: dup_x1
      // 0d6: swap
      // 0d7: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0da: bipush 1
      // 0db: swap
      // 0dc: aastore
      // 0dd: dup_x1
      // 0de: swap
      // 0df: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0e2: bipush 0
      // 0e3: swap
      // 0e4: aastore
      // 0e5: ldc2_w -546046591570568114
      // 0e8: lload 4
      // 0ea: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ef: fconst_0
      // 0f0: fstore 14
      // 0f2: iload 2
      // 0f3: istore 15
      // 0f5: iload 15
      // 0f7: iload 6
      // 0f9: if_icmpge 18d
      // 0fc: aload 0
      // 0fd: iload 15
      // 0ff: ldc2_w -546969906922801263
      // 102: lload 4
      // 104: invokedynamic P (Ljava/lang/Object;IJJ)La/OB; bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 109: astore 16
      // 10b: aload 13
      // 10d: lload 4
      // 10f: lconst_0
      // 110: lcmp
      // 111: iflt 18a
      // 114: ifnull 188
      // 117: aload 0
      // 118: getfield a/qx.NZ La/tA;
      // 11b: aload 16
      // 11d: ldc2_w -547132945474866921
      // 120: lload 4
      // 122: invokedynamic V (Ljava/lang/Object;Ljava/lang/Object;JJ)La/CNC; bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 127: ldc2_w -543563112573567426
      // 12a: lload 4
      // 12c: invokedynamic P (Ljava/lang/Object;JJ)Z bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 131: ifeq 185
      // 134: goto 142
      // 137: ldc2_w -546250842109719727
      // 13a: lload 4
      // 13c: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 141: athrow
      // 142: aload 0
      // 143: getfield a/qx.Nw La/nZ;
      // 146: iload 15
      // 148: bipush 1
      // 149: anewarray 248
      // 14c: dup_x1
      // 14d: swap
      // 14e: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 151: bipush 0
      // 152: swap
      // 153: aastore
      // 154: ldc2_w -545893030930714645
      // 157: lload 4
      // 159: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)F bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15e: fstore 17
      // 160: aload 0
      // 161: getfield a/qx.NZ La/tA;
      // 164: aload 16
      // 166: fload 17
      // 168: fload 17
      // 16a: fconst_0
      // 16b: aload 1
      // 16c: bipush 5
      // 16d: aaload
      // 16e: checkcast java/lang/Float
      // 171: invokevirtual java/lang/Float.floatValue ()F
      // 174: ldc2_w -541440290562586568
      // 177: lload 4
      // 179: invokedynamic V (Ljava/lang/Object;Ljava/lang/Object;FFFFJJ)V bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17e: fload 14
      // 180: fload 17
      // 182: fadd
      // 183: fstore 14
      // 185: iinc 15 1
      // 188: aload 13
      // 18a: ifnonnull 0f5
      // 18d: fload 14
      // 18f: freturn
      // try (50 -> 56): 57 java/lang/IllegalArgumentException
      // try (53 -> 87): 87 java/lang/IllegalArgumentException
      // try (140 -> 156): 157 java/lang/IllegalArgumentException
   }

   private void a(Object[] param1) {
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
      // 004: checkcast java/lang/Integer
      // 007: invokevirtual java/lang/Integer.intValue ()I
      // 00a: istore 6
      // 00c: dup
      // 00d: bipush 0
      // 00e: aaload
      // 00f: checkcast java/lang/Long
      // 012: invokevirtual java/lang/Long.longValue ()J
      // 015: lstore 4
      // 017: dup
      // 018: bipush 1
      // 019: aaload
      // 01a: checkcast java/lang/Integer
      // 01d: invokevirtual java/lang/Integer.intValue ()I
      // 020: istore 3
      // 021: dup
      // 022: bipush 3
      // 023: aaload
      // 024: checkcast java/lang/Integer
      // 027: invokevirtual java/lang/Integer.intValue ()I
      // 02a: istore 2
      // 02b: pop
      // 02c: getstatic a/qx.eb J
      // 02f: lload 4
      // 031: lxor
      // 032: lstore 4
      // 034: lload 4
      // 036: dup2
      // 037: ldc2_w 82204474568846
      // 03a: lxor
      // 03b: lstore 7
      // 03d: dup2
      // 03e: ldc2_w 48947418856578
      // 041: lxor
      // 042: lstore 9
      // 044: dup2
      // 045: ldc2_w 101688551376060
      // 048: lxor
      // 049: dup2
      // 04a: bipush 48
      // 04c: lushr
      // 04d: l2i
      // 04e: istore 11
      // 050: dup2
      // 051: bipush 16
      // 053: lshl
      // 054: bipush 32
      // 056: lushr
      // 057: l2i
      // 058: istore 12
      // 05a: dup2
      // 05b: bipush 48
      // 05d: lshl
      // 05e: bipush 48
      // 060: lushr
      // 061: l2i
      // 062: istore 13
      // 064: pop2
      // 065: pop2
      // 066: fconst_0
      // 067: fstore 15
      // 069: fconst_0
      // 06a: fstore 16
      // 06c: fconst_0
      // 06d: fstore 17
      // 06f: ldc2_w 2374041033193919915
      // 072: lload 4
      // 074: invokedynamic V (JJ)[Ljava/lang/String; bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 079: bipush 0
      // 07a: istore 18
      // 07c: astore 14
      // 07e: iload 6
      // 080: istore 19
      // 082: iload 19
      // 084: iload 2
      // 085: if_icmpge 16f
      // 088: aload 0
      // 089: ldc2_w -3262360613150089332
      // 08c: lload 4
      // 08e: lcmp
      // 08f: ifgt 177
      // 092: aload 14
      // 094: ifnull 177
      // 097: iload 19
      // 099: ldc2_w 2372141569510108946
      // 09c: lload 4
      // 09e: invokedynamic P (Ljava/lang/Object;IJJ)La/OB; bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a3: astore 20
      // 0a5: aload 0
      // 0a6: getfield a/qx.Na La/tA;
      // 0a9: aload 20
      // 0ab: ldc2_w 2374101385443275787
      // 0ae: lload 4
      // 0b0: invokedynamic V (Ljava/lang/Object;Ljava/lang/Object;JJ)F bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b5: fstore 21
      // 0b7: aload 0
      // 0b8: aload 14
      // 0ba: lconst_0
      // 0bb: lload 4
      // 0bd: lcmp
      // 0be: ifgt 12e
      // 0c1: ifnull 104
      // 0c4: aload 20
      // 0c6: lload 7
      // 0c8: bipush 2
      // 0c9: anewarray 248
      // 0cc: dup_x2
      // 0cd: dup_x2
      // 0ce: pop
      // 0cf: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0d2: bipush 1
      // 0d3: swap
      // 0d4: aastore
      // 0d5: dup_x1
      // 0d6: swap
      // 0d7: bipush 0
      // 0d8: swap
      // 0d9: aastore
      // 0da: ldc2_w 2371810391337698019
      // 0dd: lload 4
      // 0df: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e4: ifeq 15e
      // 0e7: goto 0f5
      // 0ea: ldc2_w 2371176214033667026
      // 0ed: lload 4
      // 0ef: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f4: athrow
      // 0f5: aload 0
      // 0f6: goto 104
      // 0f9: ldc2_w 2371176214033667026
      // 0fc: lload 4
      // 0fe: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 103: athrow
      // 104: iload 11
      // 106: i2s
      // 107: iload 12
      // 109: iload 13
      // 10b: aload 20
      // 10d: bipush 4
      // 10e: anewarray 248
      // 111: dup_x1
      // 112: swap
      // 113: bipush 3
      // 114: swap
      // 115: aastore
      // 116: dup_x1
      // 117: swap
      // 118: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 11b: bipush 2
      // 11c: swap
      // 11d: aastore
      // 11e: dup_x1
      // 11f: swap
      // 120: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 123: bipush 1
      // 124: swap
      // 125: aastore
      // 126: dup_x1
      // 127: swap
      // 128: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 12b: bipush 0
      // 12c: swap
      // 12d: aastore
      // 12e: ldc2_w 2377805399371050977
      // 131: lload 4
      // 133: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)F bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 138: fstore 22
      // 13a: aload 14
      // 13c: fload 16
      // 13e: fload 22
      // 140: invokestatic java/lang/Math.max (FF)F
      // 143: fstore 16
      // 145: lconst_1
      // 146: lload 4
      // 148: lcmp
      // 149: ifge 16c
      // 14c: fload 17
      // 14e: fload 21
      // 150: fload 22
      // 152: fsub
      // 153: invokestatic java/lang/Math.max (FF)F
      // 156: fstore 17
      // 158: bipush 1
      // 159: istore 18
      // 15b: ifnonnull 167
      // 15e: fload 15
      // 160: fload 21
      // 162: invokestatic java/lang/Math.max (FF)F
      // 165: fstore 15
      // 167: iinc 19 1
      // 16a: aload 14
      // 16c: ifnonnull 082
      // 16f: lconst_1
      // 170: lload 4
      // 172: lcmp
      // 173: ifgt 1fc
      // 176: aload 0
      // 177: aload 14
      // 179: ifnull 1dc
      // 17c: getfield a/qx.NP Z
      // 17f: ifne 1b1
      // 182: goto 190
      // 185: ldc2_w 2371176214033667026
      // 188: lload 4
      // 18a: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18f: athrow
      // 190: fload 15
      // 192: aload 0
      // 193: lload 9
      // 195: bipush 1
      // 196: anewarray 248
      // 199: dup_x2
      // 19a: dup_x2
      // 19b: pop
      // 19c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 19f: bipush 0
      // 1a0: swap
      // 1a1: aastore
      // 1a2: ldc2_w 2375156517767943366
      // 1a5: lload 4
      // 1a7: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)F bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ac: invokestatic java/lang/Math.max (FF)F
      // 1af: fstore 15
      // 1b1: aload 0
      // 1b2: lconst_0
      // 1b3: lload 4
      // 1b5: lcmp
      // 1b6: ifgt 1ce
      // 1b9: getfield a/qx.Nv [F
      // 1bc: iload 3
      // 1bd: fload 15
      // 1bf: aload 14
      // 1c1: ifnull 1f5
      // 1c4: fload 16
      // 1c6: fload 17
      // 1c8: fadd
      // 1c9: invokestatic java/lang/Math.max (FF)F
      // 1cc: fastore
      // 1cd: aload 0
      // 1ce: goto 1dc
      // 1d1: ldc2_w 2371176214033667026
      // 1d4: lload 4
      // 1d6: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1db: athrow
      // 1dc: getfield a/qx.Ng [F
      // 1df: iload 3
      // 1e0: iload 18
      // 1e2: ifeq 1f8
      // 1e5: fload 16
      // 1e7: goto 1f5
      // 1ea: ldc2_w 2371176214033667026
      // 1ed: lload 4
      // 1ef: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f4: athrow
      // 1f5: goto 1fb
      // 1f8: ldc_w NaN
      // 1fb: fastore
      // 1fc: return
      // try (99 -> 126): 127 java/lang/IllegalArgumentException
      // try (106 -> 132): 133 java/lang/IllegalArgumentException
      // try (201 -> 205): 206 java/lang/IllegalArgumentException
      // try (227 -> 243): 244 java/lang/IllegalArgumentException
      // try (248 -> 253): 254 java/lang/IllegalArgumentException
   }

   private float n(Object[] param1) {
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
      // 0c: getstatic a/qx.eb J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: ldc2_w 8036527866434345694
      // 15: lload 2
      // 16: invokedynamic V (JJ)[Ljava/lang/String; bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: fconst_0
      // 1c: fstore 5
      // 1e: astore 4
      // 20: bipush 0
      // 21: istore 6
      // 23: iload 6
      // 25: aload 0
      // 26: ldc2_w 8034559729402228683
      // 29: lload 2
      // 2a: invokedynamic P (Ljava/lang/Object;JJ)I bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f: if_icmpge 98
      // 32: aload 0
      // 33: iload 6
      // 35: ldc2_w 8034755080201022142
      // 38: lload 2
      // 39: invokedynamic P (Ljava/lang/Object;IJJ)La/OB; bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e: astore 7
      // 40: aload 4
      // 42: lconst_0
      // 43: lload 2
      // 44: lcmp
      // 45: ifgt 95
      // 48: ifnull 93
      // 4b: aload 7
      // 4d: ldc2_w 8035645581066340773
      // 50: lload 2
      // 51: invokedynamic P (Ljava/lang/Object;JJ)F bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 56: aload 4
      // 58: ifnull 9a
      // 5b: goto 68
      // 5e: ldc2_w 8042635130351934631
      // 61: lload 2
      // 62: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 67: athrow
      // 68: fconst_0
      // 69: fcmpl
      // 6a: ifeq 90
      // 6d: goto 7a
      // 70: ldc2_w 8042635130351934631
      // 73: lload 2
      // 74: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 79: athrow
      // 7a: fload 5
      // 7c: aload 0
      // 7d: getfield a/qx.Na La/tA;
      // 80: aload 7
      // 82: ldc2_w 8036588458719492990
      // 85: lload 2
      // 86: invokedynamic V (Ljava/lang/Object;Ljava/lang/Object;JJ)F bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8b: invokestatic java/lang/Math.max (FF)F
      // 8e: fstore 5
      // 90: iinc 6 1
      // 93: aload 4
      // 95: ifnonnull 23
      // 98: fload 5
      // 9a: freturn
      // try (32 -> 44): 45 java/lang/IllegalArgumentException
      // try (38 -> 52): 53 java/lang/IllegalArgumentException
   }

   private void Z(Object[] param1) {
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
      // 004: checkcast java/lang/Integer
      // 007: invokevirtual java/lang/Integer.intValue ()I
      // 00a: istore 4
      // 00c: dup
      // 00d: bipush 1
      // 00e: aaload
      // 00f: checkcast java/lang/Long
      // 012: invokevirtual java/lang/Long.longValue ()J
      // 015: lstore 2
      // 016: dup
      // 017: bipush 0
      // 018: aaload
      // 019: checkcast java/lang/Integer
      // 01c: invokevirtual java/lang/Integer.intValue ()I
      // 01f: istore 5
      // 021: pop
      // 022: getstatic a/qx.eb J
      // 025: lload 2
      // 026: lxor
      // 027: lstore 2
      // 028: ldc2_w 3745991998105814693
      // 02b: lload 2
      // 02c: invokedynamic V (JJ)[Ljava/lang/String; bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 031: iload 4
      // 033: istore 7
      // 035: astore 6
      // 037: iload 7
      // 039: aload 0
      // 03a: getfield a/qx.Nc [I
      // 03d: iload 5
      // 03f: iaload
      // 040: if_icmpge 139
      // 043: aload 0
      // 044: iload 7
      // 046: ldc2_w 3739584652648807452
      // 049: lload 2
      // 04a: invokedynamic P (Ljava/lang/Object;IJJ)La/OB; bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04f: astore 8
      // 051: aload 0
      // 052: getfield a/qx.NZ La/tA;
      // 055: aload 8
      // 057: ldc2_w 3746233222747698433
      // 05a: lload 2
      // 05b: invokedynamic V (Ljava/lang/Object;Ljava/lang/Object;JJ)F bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 060: fstore 9
      // 062: aload 0
      // 063: getfield a/qx.NZ La/tA;
      // 066: aload 8
      // 068: ldc2_w 3743044460085053841
      // 06b: lload 2
      // 06c: invokedynamic V (Ljava/lang/Object;Ljava/lang/Object;JJ)F bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 071: fstore 10
      // 073: aload 0
      // 074: aload 6
      // 076: ifnull 118
      // 079: getfield a/qx.NE La/mj;
      // 07c: ldc2_w 3746297532499018364
      // 07f: lload 2
      // 080: invokedynamic â (JJ)La/mj; bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 085: if_acmpne 10a
      // 088: goto 095
      // 08b: ldc2_w 3739740767424413916
      // 08e: lload 2
      // 08f: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 094: athrow
      // 095: aload 0
      // 096: getfield a/qx.Na La/tA;
      // 099: aload 6
      // 09b: ifnull 11b
      // 09e: goto 0ab
      // 0a1: ldc2_w 3739740767424413916
      // 0a4: lload 2
      // 0a5: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0aa: athrow
      // 0ab: aload 8
      // 0ad: ldc2_w 3739492737647737498
      // 0b0: lload 2
      // 0b1: invokedynamic V (Ljava/lang/Object;Ljava/lang/Object;JJ)La/CNC; bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b6: ldc2_w 3745839037712494363
      // 0b9: lload 2
      // 0ba: invokedynamic P (Ljava/lang/Object;JJ)La/a8; bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bf: ldc2_w 3739961956272706375
      // 0c2: lload 2
      // 0c3: invokedynamic â (JJ)La/a8; bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c8: if_acmpne 10a
      // 0cb: goto 0d8
      // 0ce: ldc2_w 3739740767424413916
      // 0d1: lload 2
      // 0d2: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d7: athrow
      // 0d8: aload 0
      // 0d9: getfield a/qx.Na La/tA;
      // 0dc: aload 8
      // 0de: aload 0
      // 0df: getfield a/qx.Nv [F
      // 0e2: iload 5
      // 0e4: faload
      // 0e5: fload 9
      // 0e7: fload 10
      // 0e9: ldc2_w 3744284276788999783
      // 0ec: lload 2
      // 0ed: invokedynamic V (Ljava/lang/Object;Ljava/lang/Object;FFFJJ)V bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f2: lload 2
      // 0f3: lconst_1
      // 0f4: lcmp
      // 0f5: ifle 134
      // 0f8: aload 6
      // 0fa: ifnonnull 131
      // 0fd: goto 10a
      // 100: ldc2_w 3739740767424413916
      // 103: lload 2
      // 104: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 109: athrow
      // 10a: aload 0
      // 10b: goto 118
      // 10e: ldc2_w 3739740767424413916
      // 111: lload 2
      // 112: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 117: athrow
      // 118: getfield a/qx.Na La/tA;
      // 11b: aload 8
      // 11d: aload 0
      // 11e: getfield a/qx.Nv [F
      // 121: iload 5
      // 123: faload
      // 124: fload 9
      // 126: fload 10
      // 128: ldc2_w 3746214271083462954
      // 12b: lload 2
      // 12c: invokedynamic V (Ljava/lang/Object;Ljava/lang/Object;FFFJJ)V bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 131: iinc 7 1
      // 134: aload 6
      // 136: ifnonnull 037
      // 139: return
      // try (56 -> 64): 65 java/lang/IllegalArgumentException
      // try (59 -> 73): 74 java/lang/IllegalArgumentException
      // try (69 -> 89): 90 java/lang/IllegalArgumentException
      // try (78 -> 112): 113 java/lang/IllegalArgumentException
      // try (94 -> 118): 119 java/lang/IllegalArgumentException
   }

   private void U(Object[] param1) {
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
      // 004: checkcast java/lang/Integer
      // 007: invokevirtual java/lang/Integer.intValue ()I
      // 00a: istore 5
      // 00c: dup
      // 00d: bipush 3
      // 00e: aaload
      // 00f: checkcast java/lang/Long
      // 012: invokevirtual java/lang/Long.longValue ()J
      // 015: lstore 6
      // 017: dup
      // 018: bipush 4
      // 019: aaload
      // 01a: checkcast java/lang/Float
      // 01d: invokevirtual java/lang/Float.floatValue ()F
      // 020: fstore 2
      // 021: dup
      // 022: bipush 0
      // 023: aaload
      // 024: checkcast java/lang/Integer
      // 027: invokevirtual java/lang/Integer.intValue ()I
      // 02a: istore 4
      // 02c: dup
      // 02d: bipush 2
      // 02e: aaload
      // 02f: checkcast java/lang/Float
      // 032: invokevirtual java/lang/Float.floatValue ()F
      // 035: fstore 3
      // 036: pop
      // 037: getstatic a/qx.eb J
      // 03a: lload 6
      // 03c: lxor
      // 03d: lstore 6
      // 03f: lload 6
      // 041: dup2
      // 042: ldc2_w 105424081774237
      // 045: lxor
      // 046: lstore 8
      // 048: dup2
      // 049: ldc2_w 80670114910895
      // 04c: lxor
      // 04d: dup2
      // 04e: bipush 48
      // 050: lushr
      // 051: l2i
      // 052: istore 10
      // 054: dup2
      // 055: bipush 16
      // 057: lshl
      // 058: bipush 32
      // 05a: lushr
      // 05b: l2i
      // 05c: istore 11
      // 05e: dup2
      // 05f: bipush 48
      // 061: lshl
      // 062: bipush 48
      // 064: lushr
      // 065: l2i
      // 066: istore 12
      // 068: pop2
      // 069: dup2
      // 06a: ldc2_w 11968576010169
      // 06d: lxor
      // 06e: lstore 13
      // 070: pop2
      // 071: ldc2_w -5268828248430017608
      // 074: lload 6
      // 076: invokedynamic V (JJ)[Ljava/lang/String; bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07b: aload 0
      // 07c: getfield a/qx.Nc [I
      // 07f: iload 4
      // 081: iaload
      // 082: istore 16
      // 084: aload 0
      // 085: getfield a/qx.Nv [F
      // 088: iload 4
      // 08a: faload
      // 08b: fstore 17
      // 08d: aload 0
      // 08e: getfield a/qx.Ng [F
      // 091: iload 4
      // 093: faload
      // 094: fstore 18
      // 096: fload 3
      // 097: aload 0
      // 098: getfield a/qx.N5 [F
      // 09b: iload 4
      // 09d: faload
      // 09e: fsub
      // 09f: fstore 19
      // 0a1: aload 0
      // 0a2: getfield a/qx.NW La/B6;
      // 0a5: aload 0
      // 0a6: ldc2_w -5266361680731581677
      // 0a9: lload 6
      // 0ab: invokedynamic P (Ljava/lang/Object;JJ)F bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b0: fload 19
      // 0b2: iload 16
      // 0b4: iload 5
      // 0b6: isub
      // 0b7: ldc2_w -5268672904047704122
      // 0ba: lload 6
      // 0bc: invokedynamic P (Ljava/lang/Object;FFIJJ)F bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c1: fstore 20
      // 0c3: aload 0
      // 0c4: getfield a/qx.NW La/B6;
      // 0c7: fload 19
      // 0c9: ldc2_w -5268216420640875486
      // 0cc: lload 6
      // 0ce: invokedynamic P (Ljava/lang/Object;FJJ)F bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d3: fstore 21
      // 0d5: astore 15
      // 0d7: iload 5
      // 0d9: istore 22
      // 0db: iload 22
      // 0dd: iload 16
      // 0df: if_icmpge 241
      // 0e2: aload 15
      // 0e4: ifnull 2b5
      // 0e7: aload 0
      // 0e8: iload 22
      // 0ea: ldc2_w -5262281263919204095
      // 0ed: lload 6
      // 0ef: invokedynamic P (Ljava/lang/Object;IJJ)La/OB; bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f4: astore 23
      // 0f6: aload 0
      // 0f7: lload 6
      // 0f9: lconst_1
      // 0fa: lcmp
      // 0fb: iflt 158
      // 0fe: aload 15
      // 100: ifnull 158
      // 103: getfield a/qx.NP Z
      // 106: ifne 157
      // 109: goto 117
      // 10c: ldc2_w -5261601747727186495
      // 10f: lload 6
      // 111: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 116: athrow
      // 117: aload 0
      // 118: lload 13
      // 11a: aload 23
      // 11c: fload 21
      // 11e: fload 2
      // 11f: fload 17
      // 121: bipush 5
      // 122: anewarray 248
      // 125: dup_x1
      // 126: swap
      // 127: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 12a: bipush 4
      // 12b: swap
      // 12c: aastore
      // 12d: dup_x1
      // 12e: swap
      // 12f: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 132: bipush 3
      // 133: swap
      // 134: aastore
      // 135: dup_x1
      // 136: swap
      // 137: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 13a: bipush 2
      // 13b: swap
      // 13c: aastore
      // 13d: dup_x1
      // 13e: swap
      // 13f: bipush 1
      // 140: swap
      // 141: aastore
      // 142: dup_x2
      // 143: dup_x2
      // 144: pop
      // 145: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 148: bipush 0
      // 149: swap
      // 14a: aastore
      // 14b: ldc2_w -5268236082525662924
      // 14e: lload 6
      // 150: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)F bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 155: fstore 21
      // 157: aload 0
      // 158: aload 15
      // 15a: lload 6
      // 15c: lconst_0
      // 15d: lcmp
      // 15e: iflt 17a
      // 161: ifnull 1dc
      // 164: aload 23
      // 166: lload 8
      // 168: bipush 2
      // 169: anewarray 248
      // 16c: dup_x2
      // 16d: dup_x2
      // 16e: pop
      // 16f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 172: bipush 1
      // 173: swap
      // 174: aastore
      // 175: dup_x1
      // 176: swap
      // 177: bipush 0
      // 178: swap
      // 179: aastore
      // 17a: ldc2_w -5262093470596393744
      // 17d: lload 6
      // 17f: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 184: ifeq 1db
      // 187: goto 195
      // 18a: ldc2_w -5261601747727186495
      // 18d: lload 6
      // 18f: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 194: athrow
      // 195: fload 18
      // 197: aload 0
      // 198: iload 10
      // 19a: i2s
      // 19b: iload 11
      // 19d: iload 12
      // 19f: aload 23
      // 1a1: bipush 4
      // 1a2: anewarray 248
      // 1a5: dup_x1
      // 1a6: swap
      // 1a7: bipush 3
      // 1a8: swap
      // 1a9: aastore
      // 1aa: dup_x1
      // 1ab: swap
      // 1ac: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1af: bipush 2
      // 1b0: swap
      // 1b1: aastore
      // 1b2: dup_x1
      // 1b3: swap
      // 1b4: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1b7: bipush 1
      // 1b8: swap
      // 1b9: aastore
      // 1ba: dup_x1
      // 1bb: swap
      // 1bc: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1bf: bipush 0
      // 1c0: swap
      // 1c1: aastore
      // 1c2: ldc2_w -5265626830455113230
      // 1c5: lload 6
      // 1c7: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)F bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cc: fsub
      // 1cd: goto 1fb
      // 1d0: ldc2_w -5261601747727186495
      // 1d3: lload 6
      // 1d5: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1da: athrow
      // 1db: aload 0
      // 1dc: getfield a/qx.NE La/mj;
      // 1df: fload 17
      // 1e1: aload 0
      // 1e2: getfield a/qx.Na La/tA;
      // 1e5: aload 23
      // 1e7: ldc2_w -5268765695408381416
      // 1ea: lload 6
      // 1ec: invokedynamic V (Ljava/lang/Object;Ljava/lang/Object;JJ)F bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f1: ldc2_w -5268078770937939129
      // 1f4: lload 6
      // 1f6: invokedynamic P (Ljava/lang/Object;FFJJ)F bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fb: fstore 24
      // 1fd: aload 15
      // 1ff: aload 0
      // 200: aload 0
      // 201: getfield a/qx.NZ La/tA;
      // 204: aload 23
      // 206: fload 21
      // 208: fload 2
      // 209: fload 24
      // 20b: fadd
      // 20c: ldc2_w -5265293461313157903
      // 20f: lload 6
      // 211: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;FFJJ)V bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 216: fload 21
      // 218: aload 0
      // 219: getfield a/qx.NZ La/tA;
      // 21c: aload 23
      // 21e: ldc2_w -5268765695408381416
      // 221: lload 6
      // 223: invokedynamic V (Ljava/lang/Object;Ljava/lang/Object;JJ)F bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 228: fload 20
      // 22a: fadd
      // 22b: aload 23
      // 22d: ldc2_w -5268510038293196605
      // 230: lload 6
      // 232: invokedynamic P (Ljava/lang/Object;JJ)F bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 237: fmul
      // 238: fadd
      // 239: fstore 21
      // 23b: iinc 22 1
      // 23e: ifnonnull 0db
      // 241: lconst_0
      // 242: lload 6
      // 244: lcmp
      // 245: ifge 2b5
      // 248: aload 0
      // 249: aload 15
      // 24b: lload 6
      // 24d: lconst_0
      // 24e: lcmp
      // 24f: ifle 2aa
      // 252: ifnull 278
      // 255: getfield a/qx.NP Z
      // 258: ifne 2b5
      // 25b: goto 269
      // 25e: ldc2_w -5261601747727186495
      // 261: lload 6
      // 263: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 268: athrow
      // 269: aload 0
      // 26a: goto 278
      // 26d: ldc2_w -5261601747727186495
      // 270: lload 6
      // 272: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 277: athrow
      // 278: lload 13
      // 27a: aconst_null
      // 27b: fload 21
      // 27d: fload 2
      // 27e: fload 17
      // 280: bipush 5
      // 281: anewarray 248
      // 284: dup_x1
      // 285: swap
      // 286: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 289: bipush 4
      // 28a: swap
      // 28b: aastore
      // 28c: dup_x1
      // 28d: swap
      // 28e: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 291: bipush 3
      // 292: swap
      // 293: aastore
      // 294: dup_x1
      // 295: swap
      // 296: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 299: bipush 2
      // 29a: swap
      // 29b: aastore
      // 29c: dup_x1
      // 29d: swap
      // 29e: bipush 1
      // 29f: swap
      // 2a0: aastore
      // 2a1: dup_x2
      // 2a2: dup_x2
      // 2a3: pop
      // 2a4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2a7: bipush 0
      // 2a8: swap
      // 2a9: aastore
      // 2aa: ldc2_w -5268236082525662924
      // 2ad: lload 6
      // 2af: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)F bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b4: pop
      // 2b5: return
      // try (129 -> 138): 139 java/lang/IllegalArgumentException
      // try (186 -> 212): 213 java/lang/IllegalArgumentException
      // try (192 -> 254): 254 java/lang/IllegalArgumentException
      // try (301 -> 314): 315 java/lang/IllegalArgumentException
      // try (312 -> 320): 321 java/lang/IllegalArgumentException
   }

   private float Z(Object @Nullable [] var1) {
      long var2 = (Long)var1[0];
      float var6 = (Float)var1[2];
      float var7 = (Float)var1[3];
      var2 = eb ^ var2;
      String[] var10000 = h<"V">(3652217844454885366L, var2);
      List var9 = h<"P">(this, (OB)var1[1], 3650826421632107754L, var2);
      String[] var8 = var10000;
      float var10 = var6;
      int var11 = 0;

      while (true) {
         if (var11 < var9.size()) {
            OB var12 = (OB)var9.get(var11);
            if (var2 >= 0L) {
               h<"P">(
                  this,
                  this.NZ,
                  var12,
                  var10,
                  var7 + h<"P">(this.NE, (Float)var1[4], h<"V">(this.Na, var12, 3652280600430241366L, var2), 3650750359702159113L, var2),
                  3649040663936532671L,
                  var2
               );
               var14 = var10;
               if (var8 == null) {
                  break;
               }

               var10 += (h<"V">(this.NZ, var12, 3652280600430241366L, var2) + h<"P">(this, 3649054434821494621L, var2))
                  * h<"P">(var12, 3651410291049026701L, var2);
            }

            var11++;
            if (var8 != null) {
               continue;
            }
         }

         var14 = var10;
         break;
      }

      return var14;
   }

   private boolean W(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 1
      // 01: dup
      // 02: bipush 1
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 3
      // 0b: pop
      // 0c: getstatic a/qx.eb J
      // 0f: lload 3
      // 10: lxor
      // 11: lstore 3
      // 12: ldc2_w 7172859559962924754
      // 15: lload 3
      // 16: invokedynamic V (JJ)[Ljava/lang/String; bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: astore 5
      // 1d: aload 0
      // 1e: aload 5
      // 20: ifnull 4d
      // 23: getfield a/qx.NE La/mj;
      // 26: ldc2_w 7172081543093737193
      // 29: lload 3
      // 2a: invokedynamic â (JJ)La/mj; bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f: if_acmpne 81
      // 32: goto 3f
      // 35: ldc2_w 7174595180680859819
      // 38: lload 3
      // 39: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e: athrow
      // 3f: aload 0
      // 40: goto 4d
      // 43: ldc2_w 7174595180680859819
      // 46: lload 3
      // 47: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c: athrow
      // 4d: getfield a/qx.Na La/tA;
      // 50: aload 1
      // 51: bipush 0
      // 52: aaload
      // 53: checkcast a/OB
      // 56: ldc2_w 7174844371709340397
      // 59: lload 3
      // 5a: invokedynamic V (Ljava/lang/Object;Ljava/lang/Object;JJ)La/CNC; bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f: ldc2_w 7173948022671762884
      // 62: lload 3
      // 63: invokedynamic P (Ljava/lang/Object;JJ)Z bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 68: aload 5
      // 6a: ifnull 7e
      // 6d: ifne 81
      // 70: goto 7d
      // 73: ldc2_w 7174595180680859819
      // 76: lload 3
      // 77: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7c: athrow
      // 7d: bipush 1
      // 7e: goto 82
      // 81: bipush 0
      // 82: ireturn
      // try (16 -> 24): 25 java/lang/IllegalArgumentException
      // try (19 -> 30): 31 java/lang/IllegalArgumentException
      // try (35 -> 49): 50 java/lang/IllegalArgumentException
   }

   private float X(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 1
      // 01: dup
      // 02: bipush 1
      // 03: aaload
      // 04: checkcast java/lang/Integer
      // 07: invokevirtual java/lang/Integer.intValue ()I
      // 0a: istore 2
      // 0b: dup
      // 0c: bipush 0
      // 0d: aaload
      // 0e: checkcast java/lang/Integer
      // 11: invokevirtual java/lang/Integer.intValue ()I
      // 14: istore 5
      // 16: dup
      // 17: bipush 3
      // 18: aaload
      // 19: checkcast a/OB
      // 1c: astore 3
      // 1d: dup
      // 1e: bipush 2
      // 1f: aaload
      // 20: checkcast java/lang/Integer
      // 23: invokevirtual java/lang/Integer.intValue ()I
      // 26: istore 4
      // 28: pop
      // 29: iload 5
      // 2b: i2l
      // 2c: bipush 48
      // 2e: lshl
      // 2f: iload 2
      // 30: i2l
      // 31: bipush 32
      // 33: lshl
      // 34: bipush 16
      // 36: lushr
      // 37: lor
      // 38: iload 4
      // 3a: i2l
      // 3b: bipush 48
      // 3d: lshl
      // 3e: bipush 48
      // 40: lushr
      // 41: lor
      // 42: getstatic a/qx.eb J
      // 45: lxor
      // 46: lstore 6
      // 48: ldc2_w -7513961877662063904
      // 4b: lload 6
      // 4d: invokedynamic V (JJ)[Ljava/lang/String; bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 52: aload 0
      // 53: aload 3
      // 54: ldc2_w -7520016984676030086
      // 57: lload 6
      // 59: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)F bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e: fstore 9
      // 60: astore 8
      // 62: fload 9
      // 64: aload 8
      // 66: ifnull 9a
      // 69: invokestatic java/lang/Float.isNaN (F)Z
      // 6c: ifeq 9d
      // 6f: goto 7d
      // 72: ldc2_w -7520062557914356583
      // 75: lload 6
      // 77: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7c: athrow
      // 7d: aload 0
      // 7e: getfield a/qx.Na La/tA;
      // 81: aload 3
      // 82: ldc2_w -7513760751903685824
      // 85: lload 6
      // 87: invokedynamic V (Ljava/lang/Object;Ljava/lang/Object;JJ)F bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8c: goto 9a
      // 8f: ldc2_w -7520062557914356583
      // 92: lload 6
      // 94: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 99: athrow
      // 9a: goto 9f
      // 9d: fload 9
      // 9f: freturn
      // try (56 -> 61): 62 java/lang/IllegalArgumentException
      // try (59 -> 72): 73 java/lang/IllegalArgumentException
   }

   private void x(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 1
      // 01: dup
      // 02: bipush 1
      // 03: aaload
      // 04: checkcast java/lang/Integer
      // 07: invokevirtual java/lang/Integer.intValue ()I
      // 0a: istore 2
      // 0b: dup
      // 0c: bipush 0
      // 0d: aaload
      // 0e: checkcast java/lang/Long
      // 11: invokevirtual java/lang/Long.longValue ()J
      // 14: lstore 3
      // 15: pop
      // 16: getstatic a/qx.eb J
      // 19: lload 3
      // 1a: lxor
      // 1b: lstore 3
      // 1c: lload 3
      // 1d: dup2
      // 1e: ldc2_w 4974633859881
      // 21: lxor
      // 22: lstore 5
      // 24: pop2
      // 25: ldc2_w 3522941511502693821
      // 28: lload 3
      // 29: invokedynamic V (JJ)[Ljava/lang/String; bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e: astore 7
      // 30: aload 7
      // 32: aload 0
      // 33: getfield a/qx.Nw La/nZ;
      // 36: lload 5
      // 38: iload 2
      // 39: bipush 2
      // 3a: anewarray 248
      // 3d: dup_x1
      // 3e: swap
      // 3f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 42: bipush 1
      // 43: swap
      // 44: aastore
      // 45: dup_x2
      // 46: dup_x2
      // 47: pop
      // 48: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 4b: bipush 0
      // 4c: swap
      // 4d: aastore
      // 4e: ldc2_w 3528961123075709926
      // 51: lload 3
      // 52: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57: ifnull 92
      // 5a: aload 0
      // 5b: getfield a/qx.Nc [I
      // 5e: arraylength
      // 5f: iload 2
      // 60: if_icmpge 99
      // 63: goto 70
      // 66: ldc2_w 3530352798349919172
      // 69: lload 3
      // 6a: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6f: athrow
      // 70: aload 0
      // 71: iload 2
      // 72: newarray 10
      // 74: putfield a/qx.Nc [I
      // 77: aload 0
      // 78: iload 2
      // 79: newarray 6
      // 7b: putfield a/qx.N5 [F
      // 7e: aload 0
      // 7f: iload 2
      // 80: newarray 6
      // 82: putfield a/qx.Nv [F
      // 85: goto 92
      // 88: ldc2_w 3530352798349919172
      // 8b: lload 3
      // 8c: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 91: athrow
      // 92: aload 0
      // 93: iload 2
      // 94: newarray 6
      // 96: putfield a/qx.Ng [F
      // 99: return
      // try (28 -> 57): 58 java/lang/IllegalArgumentException
      // try (52 -> 74): 75 java/lang/IllegalArgumentException
   }

   private String C(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = eb ^ var2;
      return (String)h<"P">(this.NZ, b<"m">(413, 7678871610049918840L ^ var2), b<"m">(6793, 4351383831822888045L ^ var2), 4949418805416963932L, var2);
   }

   static {
      f();
      long var0 = eb ^ 47483064907137L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[2];
      int var7 = 0;
      String var6 = "4Mnå\\\u009eMFl¨!A\u008cè\u0093É\u0010!\u00838Bþf\u008bÁ\tÁ\u007fÂ\u0096\u0080æV";
      int var8 = "4Mnå\\\u009eMFl¨!A\u008cè\u0093É\u0010!\u00838Bþf\u008bÁ\tÁ\u007fÂ\u0096\u0080æV".length();
      char var5 = 16;
      int var4 = -1;

      while (true) {
         byte[] var10 = var2.doFinal(var6.substring(++var4, var4 + var5).getBytes("ISO-8859-1"));
         String var13 = c(var10).intern();
         byte var10001 = -1;
         var9[var7++] = var13;
         if ((var4 += var5) >= var8) {
            kb = var9;
            lb = new ConcurrentHashMap();
            return;
         }

         var5 = var6.charAt(var4);
      }
   }

   private static IllegalArgumentException a(IllegalArgumentException var0) {
      return var0;
   }

   private static String c(byte[] var0) {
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

   private static String b(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 12886;
      UUID var10 = new UUID(var5, var1);
      Object var10000 = lb.get(var10);
      if (var10000 != null) {
         return (String)var10000;
      }

      Object[] var4;
      try {
         Long var3 = Thread.currentThread().threadId();
         var4 = (Object[])mb.get(var3);
         if (var4 == null) {
            var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            mb.put(var3, var4);
         }
      } catch (Exception var11) {
         throw new RuntimeException("a/qx", var11);
      }

      byte[] var6 = new byte[8];
      var6[0] = (byte)(var1 >>> 56);

      for (int var7 = 1; var7 < 8; var7++) {
         var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
      }

      DESKeySpec var12 = new DESKeySpec(var6);
      SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var12);
      ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
      byte[] var9 = kb[var5].getBytes("ISO-8859-1");
      String var13 = c(((Cipher)var4[0]).doFinal(var9));
      var10000 = lb.putIfAbsent(var10, var13);
      if (var10000 == null) {
         var10000 = var13;
      }

      return (String)var10000;
   }

   private static String b(int var0, long var1, String var3, int var4, long var5) {
      if (var0 == var4 && var1 == var5) {
         return var3;
      } else {
         throw new IllegalArgumentException();
      }
   }

   private static Object b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = b(var4, var5);
      var1.setTarget(MethodHandles.insertArguments("b", 0, var4, var5, var7));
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
         throw new RuntimeException("a/qx" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int i(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (Bb[var4] != null) {
         return var4;
      }

      Object var5 = Ab[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 44;
         case 1 -> 21;
         case 2 -> 29;
         case 3 -> 50;
         case 4 -> 63;
         case 5 -> 0;
         case 6 -> 22;
         case 7 -> 37;
         case 8 -> 9;
         case 9 -> 62;
         case 10 -> 18;
         case 11 -> 51;
         case 12 -> 53;
         case 13 -> 34;
         case 14 -> 26;
         case 15 -> 55;
         case 16 -> 19;
         case 17 -> 10;
         case 18 -> 11;
         case 19 -> 17;
         case 20 -> 3;
         case 21 -> 61;
         case 22 -> 46;
         case 23 -> 60;
         case 24 -> 49;
         case 25 -> 2;
         case 26 -> 23;
         case 27 -> 41;
         case 28 -> 32;
         case 29 -> 12;
         case 30 -> 33;
         case 31 -> 52;
         case 32 -> 39;
         case 33 -> 6;
         case 34 -> 8;
         case 35 -> 48;
         case 36 -> 16;
         case 37 -> 54;
         case 38 -> 56;
         case 39 -> 59;
         case 40 -> 38;
         case 41 -> 45;
         case 42 -> 14;
         case 43 -> 27;
         case 44 -> 57;
         case 45 -> 4;
         case 46 -> 40;
         case 47 -> 35;
         case 48 -> 5;
         case 49 -> 47;
         case 50 -> 7;
         case 51 -> 36;
         case 52 -> 30;
         case 53 -> 58;
         case 54 -> 42;
         case 55 -> 1;
         case 56 -> 31;
         case 57 -> 15;
         case 58 -> 13;
         case 59 -> 43;
         case 60 -> 20;
         case 61 -> 28;
         case 62 -> 24;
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

      Bb[var4] = new String(var13);
      return var4;
   }

   private static void f() {
      Ab[0] = "\u001d^Y`";
      Ab[1] = "7\u0012g.A2B2l!P}#<g*T'W";
      Ab[2] = float.class;
      Bb[2] = "java/lang/Float";
      Ab[3] = "\u001e\\{<";
      Ab[4] = "o\"dCM:d-u\f*:i&uC\u000f\u0017w$gO\u00068q\u0006jA\u0006&q*}L";
      Ab[5] = "\u00027f\u0016";
      Ab[6] = "\u001b{~B";
      Ab[7] = void.class;
      Bb[7] = "java/lang/Void";
      Ab[8] = "z\u0017\u0014\t";
      Ab[9] = "{\u001dVD\u001c7\u000e=]K\rxs%NL\u00041\u001b";
      Ab[10] = "NhFsf\u0005;HM|wJZFFws\u0010.";
      Ab[11] = int.class;
      Bb[11] = "java/lang/Integer";
      Ab[12] = "xC\u0012\u0007|G\rc\u0019\bm\blm\u0012\u0003iR\u0018";
      Ab[13] = boolean.class;
      Bb[13] = "java/lang/Boolean";
      Ab[14] = "I8NE";
      Ab[15] = "3S& \u001e";
      Ab[16] = "\u0007XO2J\u0001\fW^}+\u000f\u0007\\Z'";
      Ab[17] = "\u001b\u001e\u0006n\u00005n>\ra\u0011z\u000f0\u0006j\u0015 {";
      Ab[18] = "W0\u007fxAw\"\u0010twP8C\u001e\u007f|Tb7";
      Ab[19] = "1K[tD3DkP{U|%e[pQ&Q";
      Ab[20] = "uE{\u0017h.\u0000ep\u0018yaak{\u0013};\u0015";
      Ab[21] = "zK\u0001 ";
      Ab[22] = "M(Q\u001cSy8\bZ\u0013B6Y\u0006Q\u0018Fl-";
      Ab[23] = "=\u0012eOB\u000bH2n@SD)<eKW\u001e]";
      Ab[24] = "\t!C\u0004R(|\u0001H\u000bCg\u001d\u000fC\u0000G=i";
      Ab[25] = " D7xh\u0004Ud<wyK4j7|}\u0011@";
      Ab[26] = "\u00161\nw";
      Ab[27] = "7{/^,wB[$Q=8#U/Z9bW";
      Ab[28] = "LENk <RMT$B UP";
      Ab[29] = "R\b0\u0006\u000e\u0004'(;\t\u001fKF&0\u0002\u001b\u00112";
      Ab[30] = "g\u001ax\u0001tRl\u0015iN\tJ\u007f\u0012`\u0007";
      Ab[31] = "o}[\u0011U\"\u001a]P\u001eDm{S[\u0015@7\u000f";
      Ab[32] = "v. \u0013\u0012\u000e\u0003\u000e+\u001c\u0003Ab\u0000 \u0017\u0007\u001b\u0016";
      Ab[33] = "\u0018b51^@mB>>O\u000f\fL55KUx";
      Ab[34] = "1;w$4YD\u001b|+%\u0016%\u0015w !LQ";
      Ab[35] = "4f|\u0006<\u0007AFw\t-H H|\u0002)\u0012T";
      Ab[36] = "4zm`D{AZfoU4 TmdQnT";
      Ab[37] = "]\u001ezj";
      Ab[38] = "dQ+q";
      Ab[39] = long.class;
      Bb[39] = "java/lang/Long";
      Ab[40] = "\u001bTGh<_ntLg-\u0010\u000fzGl)J{";
      Ab[41] = "nK\u0016%a\u0017\u001bk\u001d*pXze\u0016!t\u0002\u000e";
      Ab[42] = "P\u000f<t\u000b:%/7{\u001auD!<p\u001e/0";
      Ab[43] = "IW5%\u001bZKO5E\u0016g\u001bO8>\u001e\u0003\u0010S8\"pZ\u0016\u000ew.\u0002[K^)E";
      Ab[44] = "~\u000212P\u000e{Um'\"\u001a@G-1\u001f\r;\u000b=7S`}\u0007kkI\u0012|Z;5\"";
      Ab[45] = "V?\u0005UKtShY@9ehz\u0019V\u0004w\u00136\tPH\u001aU:_\fRhTg\u000fR9";
      Ab[46] = "*<t-Y\u001c99p'3ZD1w3\t\u0013&k/+P\"y<+sXPxa{-3";
      Ab[47] = "\u007fG\u0003fl\u0015z\u0010_s\u001e?A\u0002\u001fe#\u0016:N\u000fco{{F\u0000h%\u0015%\u001b\u001dg\u001e";
      Ab[48] = "vRB\n'!tJBj%\u001c/LR\u0010t~dR\u0002\u000bL&n[DR.mp\u000b_j";
      Ab[49] = "\u000b\u000eI\u0005\u000f\"\u0012\u0014I\b`\u0004r\bB\u000b\u001b;\u0012\u0001\u0002\u000eX^H@\u0017T\r.\f\u0018B\u0001`";
      Ab[50] = "iO6\u001fB6kW6\u007fi\u000b0\u0012/\u0016\u0012enO2\u0019)12O#DGooR,\u007f\u001476\u0014!\r\u0015jfJJ";
      Ab[51] = "%\u001a\u0002S=\u0003'\u0002\u00023\u001a>}\u001d\u001aLm[6CBXV\u0004~\u001a\u0017\b8Z#\u0007\u00183";
      Ab[52] = "'\u001c\u0006Qy\u0001;D\u0016P\u00071F\u001d\u0019I`\r4\u0001AYa";
      Ab[53] = "5Z]\u0013S.>F]\u000f=&\u0004\u0016Q\u0019F$`\u001dM\u0019Z";
      Ab[54] = "\u00190|59\r\u001b(|U10\u0006/dh?KJ?b$R\nB0in<T\u001f-fU";
      Ab[55] = "h`\u0019q&ujx\u0019\u0011\u000bH:e\u001b+|*`=\u0003rMu79[z?tji\u0005\u0011";
      Ab[56] = "R4&\u0006\"NWcz\u0013PIlq:\u0005mM\u0017=*\u0003! Q1|_;RPl,\u0001P";
      Ab[57] = "q:\u0000:[Ns\"\u0000Zosn%\u0018g]\b\"5\u001e+0Br!FkR\u0018*9\u001fZ";
      Ab[58] = "=2Rc\u001eT4rW {PDs\u000e}\u001c\u000f|bC(G4";
      Ab[59] = "=PS\u0005Gq&\u0017T\f%\\:-\u0016]@hoCH\u0000]gT";
      Ab[60] = "'\".\u0011\u0001\u001f<e)\u0018c2\u0007_kI\u0006\u0006u15\u0014\u001b\tN";
      Ab[61] = "@\u001cm06\u0006B\u0004mP0;\u001fIma;ZXC}k]\u0000A\u001dnk8K\u001fEzP4F\\\u0019s /\u0001[\u0010\u0011";
      Ab[62] = "2\u0013<\u000b\u001ae0\u000b<k2Xn\u0010}\u0017\t`(\u001a=\u0014qc3\u0012?P\u0014(mJ+k";
      Ab[63] = "bnw dI{tw-\u000bU\u001bh|.pP{a<+35$wz3s\rb}:0\u000b\n},;73Lwl8O";
      Ab[64] = "\u0012\u0001rI\u000b8\u0010\u0019r)\u0002\u0005N\u00023U\u0018=\b\bsV`>\u0013\u0000q\u0012\u0005uMXe)";
      Ab[65] = "A-Btsy\u0006'R~\u0015f}'\u0006 |#\u0013y[=s\u0018G%[,.v\u0019xF#\u0015\"ExW~{|\u0018eXE";
      Ab[66] = "1/\r5\u0016\u000f37\rU/2.0\u0015h\u0010Ib \u0013$}\u000fnvO>\u000f\u000e3&\u0011U";
      Ab[67] = "q63x7\u001cs.3\u0018\u0002!n)+%1Z\"9-i\\\u001etn3`dX~.0\u0018";
      Ab[68] = "\u001adpTg!]n`^\u0001?&h<\u00190&G/6\t:";
      Ab[69] = "'?*\t\u001dm%'*i1P{<k\u0015\u000eh=6+\u0016v";
      Ab[70] = "\u0018xZx\u0016U\u001a`Z\u0018\rhD{\u001bd\u0005P\u0002q[g}";
      Ab[71] = "<:\u0016nF\u001c'}\u0011g$\u0000>G\bn[\u000b+5\u00146K\nU";
      Ab[72] = "\u007f\u001f-\u0019$\u001d}\u0007-y\u0003 `\u00005D\"[,\u00103\bO\u001a$\u001f8B!Dy\u00027y";
      Ab[73] = "q5c-2>s-cM?\u0003n*{p4x\":}<Y9*5vv7gw(yM";
      Ab[74] = "\u0011\u0019UDQ\u0018\u0013\u0001U$}%HMG\u001aWU\f\u0015\u0012O:\u0018N@\u0017OH\u0019\u0013\u0010I$";
      Ab[75] = "nS~G^\flK~'S17\u000egN\u000e_iSzA5\u000b5Sk\u001c[UhNd'\u0004Qs\f3E^\tkU\u0002";
      Ab[76] = "\u0002[YAgz\tGY]\tq3\u001c\u0010_`%]BMBo\u001e\t\u001eMS2pWCP\\\t$\u000bCA\u0001gzV^N:";
      Ab[77] = " 1P$[*\")PDj\u0017x6H;\u000br3h\u0010/0u&3H{M+{)LD";
      Ab[78] = "[5\u0017\u0012l+@r\u0010\u001b\u000e*2y\b\f4jP#P\u0014m[";
      Ab[79] = "D.T\u0012sFF6Trj{[1LOu\u0000\u0017!J\u0003\u0018JG5\u0012Cz\u0010\u001f-Kr";
      Ab[80] = "\u0017OXXcJ\u000eUXU\fxnISVwS\u000e@\u0013S46_M\u0019LbRTQ\u0019P\f";
      Ab[81] = "\u001b`1A'\r\u0019x1!\u001e0\u0004\u007f)\u001c!KHo/PL\n@`$\u001a\"T\u001d}+!";
      Ab[82] = "\t\u000f-`4)MWx5Y\u00003\u0004{;0b]Z&&?Y\t\u0006&7b7W[;8Y";
      Ab[83] = "`\u0010|\u001fR8iPy\\7\n\u0019R&\u0005L=y[f\u0000\u000f";
      Ab[84] = "\f+?\u0003JZ\u00077?\u001f$|=g3\t_PYl/\tC";
      Ab[85] = "z\u0010WG\nL1N\u000fS1LAH\u000b]X\u0012/\u0016V@W)";
      Ab[86] = "-@\u0017Wl3i\u0018B\u0002\u0001\r\u0017KH\u0007?.g\u000f\u0010Rj";
      Ab[87] = "#\u0001rB\u0012+8FuKp\u0006\u0016|7\u001a\u00152q\u0012iG\b=J";
      Ab[88] = "R\u0005R,p}A\u0000V&\u001a\n<\bQ2 r^R\t*yC";
      Ab[89] = "k|@jCxn+\u001c\u007f1mU{Yr_o$/^fX\u0016";
      Ab[90] = "tFPYxTv^P9oi+\u0013P\bu\bl\u0019@\u0002\u0013RuGS\u0002v\u0019+\u001fG9)QrJ\u0017Ww\foE,";
      Ab[91] = "Tl}iM\u000f\u00104(< \u001bng+2ID\u00009v/F\u007fTev>\u001b\u0011\n8k1 @\b`o/\u0018\u0006\u0002 lW\u001aG\u000b4(9D\u001a\u0016;\u0013";
      Ab[92] = "z1\u0012} +x)\u0012\u001d!\u0016%d\u0012,-wbn\u0002&K-{0\u0011&.f%h\u0005\u001dq.|=Us/sa2n'sspo\u0000y.n\u007fTT%.\u007f\":\nx3p\u0019iR!u}kh\u000fq+\u0016";
      Ab[93] = "{AX``TyYX\u0000Pi$\u0014X1m\bc\u001eH;\u000bRz@[;n\u0019$\u0018O\u00001Q}M\u001fno\f`B$";
      Ab[94] = "{/\u0016`=bp3\u0016|SKJc\u001aj(h.h\u0006j4";
      Ab[95] = "DV\u001fe1^FN\u001f\u0005\u0019c[I\u000787\u0018\u0017Y\u0001tZY\u001fV\n>4\u0007BK\u0005\u0005";
      Ab[96] = ">Rg%?\u0007<JgE\t:!M\u007fx9Am]y4T\u0005;\ng=lC1JdE";
      Ab[97] = "\u0015\t=\b^s\u0017\u0011=hwN\n\u0016%UX5F\u0006#\u00195\u007f\u0016\u0012{YW%N\n\"h";
      Ab[98] = "`H4WMwbP47mJ\u007fW,\nK13G*F&)}J,[]siK17";
      Ab[99] = "\rn\u000e\u001b^E\u0016)\t\u0012<Kd\"\u0011\u0005\u0006\u0004\u0006xI\u001d_5";
      Ab[100] = "\u001b\"W\u0005GP\u0019:Weqm\u0004=OXA\u0016H-I\u0014,PD{\u0015\u000e^Q\u0019+Ke";
      Ab[101] = "zV\"\u0011yWs\u0016'R\u001c|\u0003\u0014x\u000bgRc\u001d8\u000e$";
      Ab[102] = "B'\u0015J,(\u0005-\u0005@J&~t\u0017\u001c.%\u0005.\u0003\u001d3I";
      Ab[103] = "&\u0015`'\u0000x$\r`G*E9\nxz\u0006>u\u001a~6k\u007f}\u0015u|\u0005! \bzG";
      Ab[104] = "@\fy)vvB\u0014yIGK_\u0013atp0\u0013\u0003g8\u001dq\u001b\flrs/F\u0011cI";
      Ab[105] = "\u0016T$#GK\u0014L$CEv\tK<~A\rE[:2,KI\rf(^J\u0014]8C";
      Ab[106] = "-\u0002joJ</\u001aj\u000f`\u0001t_sf\u001ao*\u0002ni!;v\u0002\u007f4Oe+\u001fp\u000f\u001c=rY}}\u001d`\"\u0007\u0016";
      Ab[107] = "SJ\u0002XIyQR\u00028|D\f\u001f\u0002\tD%K\u0015\u0012\u0003\"\u007fRK\u0001\u0003G4\f\u0013\u00158\u0018|UFEVF!HI~\u0002\u001a!Y\u0014\u0010\\G<V/C\u0004\u001ez[]BYN$0";
      Ab[108] = "\u0003\u0019S\nM\u0018\u0001\u0001Sj[%\\LS[@D\u001bFCQ&\u001e\u0002\u0018PQCU\\@Dj\u001c\u001d\u0005\u0015\u0014\u0004B@\u0018\u001a/P\u001e@\tGA\u000eC]\u0006|\u0015RCL[\u0012K\u000f^C`F\u0017\u000fO\u001e\u000e\u0018J\u0012@%]@\u0013TMW\\\u001dC\n&";
      Ab[109] = "\u000f\fq),\u001f\r\u0014qI)\"VQh |L\b\fu/G\u001fPU3\"5\u001e\r\u0005mI";
      Ab[110] = "\u0006~\u000br\u0014k\u0004f\u000b\u0012/V\u0019a\u0013/\u0012-Uq\u0015c\u007fl]~\u001e)\u00112\u0000c\u0011\u0012";
      Ab[111] = "\u0012V94?V\u0010N9T\u001ekM\u00039e2\n\n\t)oTP\u0013W:o1\u001bM\u000f.TnS\u0014Z~:0\u000e\tUE";
      Ab[112] = "\fG_FlnKMOL\nq0K\u0013\u000b;iQ\f\u0019\u001b1\u000f";
      Ab[113] = "Jw|?k?Ho|_O\u0002\u0015\"|nfcR(ld\u00009Kv\u007fder\u0015.k_::L{;1dgQt\u0000e8g@)n;ezO\u0012:gek\u0012|d:xd)/<c>i[.a3`\u0002";
      Ab[114] = "?\u001eW9?\u00186^RzZ\u001bF\\\r#!\u001d&UM&b";
      Ab[115] = "\u001cm\u0002\u0007B-[g\u0012\r$\t 7\u0018U\u001dt\u0011-D\\VLJ;\u001d\u000f\u001c}Pg\u0014D$&F>G\u000e\u0015<\u001a7\f6";
      Ab[116] = "1Q\u0006|!n3I\u0006\u001c\u0018Sh\f\u001fuq=6Q\u0002zJ";
      Ab[117] = "\u0007F\u000eDXm\u0005^\u000e$CP\u0018Y\u0016\u0019^+TI\u0010U3mX\u001fLOAl\u0005O\u0012$";
      Ab[118] = "few$)'d}wD\"\u001a8<7z)h9ag$B";
   }

   private static Class j(long var0, long var2) {
      Class var5 = null;
      int var4 = i(var0, var2);
      Object var6 = Ab[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(Bb[var4], false, qx.class.getClassLoader());
            Ab[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field e(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field f(Class var0, String var1, Class var2) {
      Field var3 = e(var0, var1, var2);
      if (var3 != null) {
         return var3;
      }

      Class[] var4 = var0.getInterfaces();
      if (var4 != null) {
         for (int var5 = 0; var5 < var4.length; var5++) {
            var3 = f(var4[var5], var1, var2);
            if (var3 != null) {
               return var3;
            }
         }
      }

      return null;
   }

   private static Field k(long var0, long var2) {
      int var4 = i(var0, var2);
      Object var5 = Ab[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = Bb[var4];
      int var7 = var6.indexOf(8);
      Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = j(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = e(var12, var10, var11);
         if (var13 != null) {
            Ab[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = f(var14[var15], var10, var11);
               if (var13 != null) {
                  Ab[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = j(1183614527947535L, 0L);
         }
      }
   }

   private static Method e(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method f(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = e(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      }

      Class[] var6 = var0.getInterfaces();
      if (var6 != null) {
         for (int var7 = 0; var7 < var6.length; var7++) {
            var5 = f(var6[var7], var1, var2, var3, var4);
            if (var5 != null) {
               return var5;
            }
         }
      }

      return null;
   }

   private static Method l(long var0, long var2) {
      int var4 = i(var0, var2);
      Object var5 = Ab[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = Bb[var4];
      int var7 = var6.indexOf(8);
      Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
         var15 = j(Long.parseLong(var6.substring(var12, var17), 36), 0L);
         if (var16 < var13) {
            var14[var16] = var15;
         }

         var12 = var17 + 1;
      }

      Class var23 = var8;

      while (true) {
         Method var26 = e(var23, var10, var15, var13, var14);
         if (var26 != null) {
            Ab[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = j(1183614527947535L, 0L);
            break;
         }
      }

      var23 = var8;

      while (true) {
         Class[] var27;
         if ((var27 = var23.getInterfaces()) != null) {
            for (int var18 = 0; var18 < var27.length; var18++) {
               Method var19 = f(var27[var18], var10, var15, var13, var14);
               if (var19 != null) {
                  Ab[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = j(1183614527947535L, 0L);
         }
      }
   }

   private static MethodHandle c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'r' && var8 != 'U' && var8 != 226 && var8 != 'X') {
            var11 = l(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)Ab[i(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'P') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'V') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)Ab[i(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'r') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'U') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 226) {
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

   private static Object c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = c(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite h(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/qx" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
