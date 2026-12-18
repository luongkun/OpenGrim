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

public class qk extends OB {
   public static final float UN = 10.0F;
   public static final float UO = 10.0F;
   public static final float UJ = 50.0F;
   public static final float UQ = 2.0F;
   private static final vQ Un;
   private int[] U4;
   private float[] UL;
   private float[] Uo;
   private float[] Ux;
   private float[] UA;
   private float[] Ua;
   private float[] UE;
   private float U6;
   private float UW;
   private int Ud;
   private int[] UM;
   private float[] UY;
   private float[] Uu;
   private int UK;
   private float[] Ul;
   private boolean[] UV;
   private int UX;
   private e3 Uw;
   private boolean U2;
   private boolean Ub;
   private @Nullable qs Uy;
   private boolean Uz;
   private boolean Uj;
   private int US;
   private float UH;
   private float Uv;
   private float UP;
   private float UR;
   private float Ur;
   private float UG;
   private float[] UB;
   private boolean[] Ui;
   private int UD;
   private final VO UT;
   private @Nullable Le U9;
   private @Nullable f UU;
   private float Ut;
   private boolean U3;
   private boolean Uc;
   private @Nullable Is U7;
   private @Nullable Po Um;
   private static final long ab = odd.PS(MethodHandles.lookup().lookupClass());
   private static final long[] bb;
   private static final ConcurrentMap db;
   private static final Map eb = new HashMap(13);
   private static final Object[] gb = new Object[165];
   private static final String[] ib = new String[165];

   public qk() {
      long var1 = ab ^ 67851729353676L;
      super();
      this.U4 = new int[b<"u">(31499, 6696463731723376935L ^ var1)];
      this.UL = new float[b<"u">(31499, 6696463731723376935L ^ var1)];
      this.Uo = new float[b<"u">(31499, 6696463731723376935L ^ var1)];
      this.Ux = new float[b<"u">(31499, 6696463731723376935L ^ var1)];
      this.UA = new float[b<"u">(31499, 6696463731723376935L ^ var1)];
      this.Ua = new float[b<"u">(31499, 6696463731723376935L ^ var1)];
      this.UE = new float[b<"u">(31499, 6696463731723376935L ^ var1)];
      this.U6 = Float.NaN;
      this.UW = Float.NaN;
      this.UM = new int[4];
      this.UY = new float[4];
      this.Uu = new float[4];
      this.Ul = new float[b<"u">(23189, 6139719828744124595L ^ var1)];
      this.UV = new boolean[b<"u">(23189, 6139719828744124595L ^ var1)];
      this.Uw = d<"L">(7760859420502571987L, var1);
      this.Ub = (boolean)b<"u">(4968, 7092074711219499339L ^ var1);
      this.US = b<"u">(15504, 5674804086636011195L ^ var1);
      this.UB = new float[b<"u">(23189, 6139719828744124595L ^ var1)];
      this.Ui = new boolean[b<"u">(23189, 6139719828744124595L ^ var1)];
      this.UT = new VO(this);
      d<"c">(this, d<"r">("", 7760300896807624039L, var1), 7762022050326120509L, var1);
   }

   public void z(boolean param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/qk.ab J
      // 03: ldc2_w 11526358404631
      // 06: lxor
      // 07: lstore 2
      // 08: lload 2
      // 09: dup2
      // 0a: ldc2_w 115813900126919
      // 0d: lxor
      // 0e: lstore 4
      // 10: pop2
      // 11: ldc2_w 6801011635536921724
      // 14: lload 2
      // 15: invokedynamic r (JJ)[La/AY; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a: astore 6
      // 1c: iload 1
      // 1d: ifne 6c
      // 20: aload 0
      // 21: aload 6
      // 23: ifnull 6d
      // 26: goto 33
      // 29: ldc2_w 6796612404872941136
      // 2c: lload 2
      // 2d: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32: athrow
      // 33: getfield a/qk.Uy La/qs;
      // 36: ifnull 6c
      // 39: goto 46
      // 3c: ldc2_w 6796612404872941136
      // 3f: lload 2
      // 40: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45: athrow
      // 46: aload 0
      // 47: lload 4
      // 49: bipush 1
      // 4a: anewarray 206
      // 4d: dup_x2
      // 4e: dup_x2
      // 4f: pop
      // 50: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 53: bipush 0
      // 54: swap
      // 55: aastore
      // 56: ldc2_w 6803291637152283274
      // 59: lload 2
      // 5a: invokedynamic c (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f: goto 6c
      // 62: ldc2_w 6796612404872941136
      // 65: lload 2
      // 66: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6b: athrow
      // 6c: aload 0
      // 6d: iload 1
      // 6e: putfield a/qk.U2 Z
      // 71: return
      // try (14 -> 19): 20 java/lang/IllegalArgumentException
      // try (16 -> 26): 27 java/lang/IllegalArgumentException
      // try (24 -> 45): 46 java/lang/IllegalArgumentException
   }

   public boolean E() {
      return this.U2;
   }

   public boolean I() {
      try {
         if (this.Uy != null) {
            return true;
         }
      } catch (IllegalArgumentException var1) {
         throw a(var1);
      }

      return false;
   }

   public int N() {
      return this.US;
   }

   public void r(int param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/qk.ab J
      // 03: ldc2_w 108124820223814
      // 06: lxor
      // 07: lstore 2
      // 08: lload 2
      // 09: dup2
      // 0a: ldc2_w 67673490050847
      // 0d: lxor
      // 0e: lstore 4
      // 10: pop2
      // 11: ldc2_w -1786974530271068883
      // 14: lload 2
      // 15: invokedynamic r (JJ)[La/AY; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a: aload 0
      // 1b: iload 1
      // 1c: putfield a/qk.US I
      // 1f: astore 6
      // 21: bipush 0
      // 22: istore 7
      // 24: iload 7
      // 26: aload 0
      // 27: ldc2_w -1784160141273018319
      // 2a: lload 2
      // 2b: invokedynamic c (Ljava/lang/Object;JJ)I bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30: if_icmpge ca
      // 33: aload 0
      // 34: iload 7
      // 36: ldc2_w -1798629288735176108
      // 39: lload 2
      // 3a: invokedynamic c (Ljava/lang/Object;IJJ)La/OB; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f: astore 9
      // 41: aload 6
      // 43: ifnull c5
      // 46: aload 9
      // 48: instanceof a/qs
      // 4b: ifeq c2
      // 4e: goto 5b
      // 51: ldc2_w -1800592309725120767
      // 54: lload 2
      // 55: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a: athrow
      // 5b: aload 9
      // 5d: checkcast a/qs
      // 60: astore 8
      // 62: aload 8
      // 64: aload 8
      // 66: ldc2_w -1799041271791665820
      // 69: lload 2
      // 6a: invokedynamic V (Ljava/lang/Object;JJ)La/Mo; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6f: ldc2_w -1787432996170024742
      // 72: lload 2
      // 73: invokedynamic c (Ljava/lang/Object;JJ)I bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 78: aload 6
      // 7a: ifnull 9c
      // 7d: iload 1
      // 7e: if_icmpne 9f
      // 81: goto 8e
      // 84: ldc2_w -1800592309725120767
      // 87: lload 2
      // 88: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8d: athrow
      // 8e: bipush 1
      // 8f: goto 9c
      // 92: ldc2_w -1800592309725120767
      // 95: lload 2
      // 96: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9b: athrow
      // 9c: goto a0
      // 9f: bipush 0
      // a0: lload 4
      // a2: dup2_x1
      // a3: pop2
      // a4: bipush 2
      // a5: anewarray 206
      // a8: dup_x1
      // a9: swap
      // aa: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // ad: bipush 1
      // ae: swap
      // af: aastore
      // b0: dup_x2
      // b1: dup_x2
      // b2: pop
      // b3: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // b6: bipush 0
      // b7: swap
      // b8: aastore
      // b9: ldc2_w -1787644465187612029
      // bc: lload 2
      // bd: invokedynamic c (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c2: iinc 7 1
      // c5: aload 6
      // c7: ifnonnull 24
      // ca: return
      // try (31 -> 36): 37 java/lang/IllegalArgumentException
      // try (44 -> 56): 57 java/lang/IllegalArgumentException
      // try (54 -> 62): 63 java/lang/IllegalArgumentException
   }

   public boolean l() {
      return this.Uz;
   }

   public boolean g() {
      return this.Uj;
   }

   public void S(boolean var1) {
      this.Ub = var1;
   }

   public void P(e3 var1) {
      this.Uw = Objects.requireNonNull(var1, null);
   }

   public void i(int param1, float param2, float param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/qk.ab J
      // 003: ldc2_w 12654526850372
      // 006: lxor
      // 007: lstore 4
      // 009: lload 4
      // 00b: dup2
      // 00c: ldc2_w 35011112816781
      // 00f: lxor
      // 010: lstore 6
      // 012: pop2
      // 013: ldc2_w 3832860105759944495
      // 016: lload 4
      // 018: invokedynamic r (JJ)[La/AY; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01d: astore 8
      // 01f: fload 2
      // 020: aload 8
      // 022: ifnull 048
      // 025: invokestatic java/lang/Float.isNaN (F)Z
      // 028: ifne 061
      // 02b: goto 039
      // 02e: ldc2_w 3819451611170432259
      // 031: lload 4
      // 033: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 038: athrow
      // 039: fload 3
      // 03a: goto 048
      // 03d: ldc2_w 3819451611170432259
      // 040: lload 4
      // 042: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 047: athrow
      // 048: invokestatic java/lang/Float.isNaN (F)Z
      // 04b: aload 8
      // 04d: ifnull 09c
      // 050: ifeq 079
      // 053: goto 061
      // 056: ldc2_w 3819451611170432259
      // 059: lload 4
      // 05b: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 060: athrow
      // 061: new java/lang/IllegalArgumentException
      // 064: dup
      // 065: fload 2
      // 066: fload 3
      // 067: pop
      // 068: pop
      // 069: aconst_null
      // 06a: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 06d: athrow
      // 06e: ldc2_w 3819451611170432259
      // 071: lload 4
      // 073: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 078: athrow
      // 079: aload 0
      // 07a: lload 6
      // 07c: iload 1
      // 07d: bipush 2
      // 07e: anewarray 206
      // 081: dup_x1
      // 082: swap
      // 083: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 086: bipush 1
      // 087: swap
      // 088: aastore
      // 089: dup_x2
      // 08a: dup_x2
      // 08b: pop
      // 08c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 08f: bipush 0
      // 090: swap
      // 091: aastore
      // 092: ldc2_w 3823070253731289209
      // 095: lload 4
      // 097: invokedynamic c (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09c: istore 9
      // 09e: aload 8
      // 0a0: ifnull 1ac
      // 0a3: iload 9
      // 0a5: ifge 17d
      // 0a8: goto 0b6
      // 0ab: ldc2_w 3819451611170432259
      // 0ae: lload 4
      // 0b0: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b5: athrow
      // 0b6: aload 0
      // 0b7: aload 8
      // 0b9: ifnull 176
      // 0bc: goto 0ca
      // 0bf: ldc2_w 3819451611170432259
      // 0c2: lload 4
      // 0c4: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c9: athrow
      // 0ca: getfield a/qk.Ud I
      // 0cd: aload 0
      // 0ce: getfield a/qk.U4 [I
      // 0d1: arraylength
      // 0d2: if_icmpne 168
      // 0d5: goto 0e3
      // 0d8: ldc2_w 3819451611170432259
      // 0db: lload 4
      // 0dd: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e2: athrow
      // 0e3: aload 0
      // 0e4: aload 0
      // 0e5: getfield a/qk.U4 [I
      // 0e8: bipush 2
      // 0e9: aload 0
      // 0ea: getfield a/qk.Ud I
      // 0ed: imul
      // 0ee: invokestatic java/util/Arrays.copyOf ([II)[I
      // 0f1: putfield a/qk.U4 [I
      // 0f4: aload 0
      // 0f5: aload 0
      // 0f6: getfield a/qk.UL [F
      // 0f9: bipush 2
      // 0fa: aload 0
      // 0fb: getfield a/qk.Ud I
      // 0fe: imul
      // 0ff: invokestatic java/util/Arrays.copyOf ([FI)[F
      // 102: putfield a/qk.UL [F
      // 105: aload 0
      // 106: aload 0
      // 107: getfield a/qk.Uo [F
      // 10a: bipush 2
      // 10b: aload 0
      // 10c: getfield a/qk.Ud I
      // 10f: imul
      // 110: invokestatic java/util/Arrays.copyOf ([FI)[F
      // 113: putfield a/qk.Uo [F
      // 116: aload 0
      // 117: aload 0
      // 118: getfield a/qk.Ux [F
      // 11b: bipush 2
      // 11c: aload 0
      // 11d: getfield a/qk.Ud I
      // 120: imul
      // 121: invokestatic java/util/Arrays.copyOf ([FI)[F
      // 124: putfield a/qk.Ux [F
      // 127: aload 0
      // 128: aload 0
      // 129: getfield a/qk.UA [F
      // 12c: bipush 2
      // 12d: aload 0
      // 12e: getfield a/qk.Ud I
      // 131: imul
      // 132: invokestatic java/util/Arrays.copyOf ([FI)[F
      // 135: putfield a/qk.UA [F
      // 138: aload 0
      // 139: aload 0
      // 13a: getfield a/qk.Ua [F
      // 13d: bipush 2
      // 13e: aload 0
      // 13f: getfield a/qk.Ud I
      // 142: imul
      // 143: invokestatic java/util/Arrays.copyOf ([FI)[F
      // 146: putfield a/qk.Ua [F
      // 149: aload 0
      // 14a: aload 0
      // 14b: getfield a/qk.UE [F
      // 14e: bipush 2
      // 14f: aload 0
      // 150: getfield a/qk.Ud I
      // 153: imul
      // 154: invokestatic java/util/Arrays.copyOf ([FI)[F
      // 157: putfield a/qk.UE [F
      // 15a: goto 168
      // 15d: ldc2_w 3819451611170432259
      // 160: lload 4
      // 162: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 167: athrow
      // 168: aload 0
      // 169: dup
      // 16a: getfield a/qk.Ud I
      // 16d: dup_x1
      // 16e: bipush 1
      // 16f: iadd
      // 170: putfield a/qk.Ud I
      // 173: istore 9
      // 175: aload 0
      // 176: getfield a/qk.U4 [I
      // 179: iload 9
      // 17b: iload 1
      // 17c: iastore
      // 17d: aload 0
      // 17e: getfield a/qk.UL [F
      // 181: iload 9
      // 183: fload 2
      // 184: fconst_0
      // 185: fconst_1
      // 186: invokestatic java/lang/Math.clamp (FFF)F
      // 189: fastore
      // 18a: aload 0
      // 18b: getfield a/qk.Uo [F
      // 18e: iload 9
      // 190: fload 3
      // 191: fconst_0
      // 192: fconst_1
      // 193: invokestatic java/lang/Math.clamp (FFF)F
      // 196: fastore
      // 197: aload 0
      // 198: getfield a/qk.Ua [F
      // 19b: iload 9
      // 19d: ldc_w -1.0
      // 1a0: fastore
      // 1a1: aload 0
      // 1a2: ldc2_w 3836074216931703688
      // 1a5: lload 4
      // 1a7: invokedynamic c (Ljava/lang/Object;JJ)V bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ac: return
      // try (14 -> 19): 20 java/lang/IllegalArgumentException
      // try (17 -> 25): 26 java/lang/IllegalArgumentException
      // try (30 -> 34): 35 java/lang/IllegalArgumentException
      // try (33 -> 48): 48 java/lang/IllegalArgumentException
      // try (74 -> 78): 79 java/lang/IllegalArgumentException
      // try (76 -> 86): 87 java/lang/IllegalArgumentException
      // try (83 -> 96): 97 java/lang/IllegalArgumentException
      // try (91 -> 164): 165 java/lang/IllegalArgumentException
   }

   public void K(int param1, float param2, float param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/qk.ab J
      // 003: ldc2_w 98395798734077
      // 006: lxor
      // 007: lstore 4
      // 009: lload 4
      // 00b: dup2
      // 00c: ldc2_w 84836253643060
      // 00f: lxor
      // 010: lstore 6
      // 012: pop2
      // 013: ldc2_w 6091222995385454230
      // 016: lload 4
      // 018: invokedynamic r (JJ)[La/AY; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01d: fconst_0
      // 01e: fstore 9
      // 020: astore 8
      // 022: fconst_0
      // 023: fstore 10
      // 025: bipush 0
      // 026: istore 11
      // 028: iload 11
      // 02a: aload 0
      // 02b: ldc2_w 6090653293718233994
      // 02e: lload 4
      // 030: invokedynamic c (Ljava/lang/Object;JJ)I bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 035: if_icmpge 0c9
      // 038: aload 0
      // 039: aload 8
      // 03b: ifnull 0ca
      // 03e: iload 11
      // 040: ldc2_w 6103159360755743215
      // 043: lload 4
      // 045: invokedynamic c (Ljava/lang/Object;IJJ)La/OB; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04a: astore 13
      // 04c: aload 8
      // 04e: ifnull 0c4
      // 051: aload 13
      // 053: instanceof a/qs
      // 056: ifeq 0c1
      // 059: goto 067
      // 05c: ldc2_w 6104693061653693626
      // 05f: lload 4
      // 061: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 066: athrow
      // 067: aload 13
      // 069: checkcast a/qs
      // 06c: astore 12
      // 06e: aload 8
      // 070: ifnull 0c4
      // 073: aload 12
      // 075: ldc2_w 6103431196353924831
      // 078: lload 4
      // 07a: invokedynamic V (Ljava/lang/Object;JJ)La/Mo; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07f: ldc2_w 6091954134659402593
      // 082: lload 4
      // 084: invokedynamic c (Ljava/lang/Object;JJ)I bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 089: iload 1
      // 08a: if_icmpne 0c1
      // 08d: goto 09b
      // 090: ldc2_w 6104693061653693626
      // 093: lload 4
      // 095: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09a: athrow
      // 09b: fload 9
      // 09d: aload 12
      // 09f: ldc2_w 6102526614104397121
      // 0a2: lload 4
      // 0a4: invokedynamic c (Ljava/lang/Object;JJ)F bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a9: invokestatic java/lang/Math.max (FF)F
      // 0ac: fstore 9
      // 0ae: fload 10
      // 0b0: aload 12
      // 0b2: ldc2_w 6091560438584023835
      // 0b5: lload 4
      // 0b7: invokedynamic c (Ljava/lang/Object;JJ)F bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bc: invokestatic java/lang/Math.max (FF)F
      // 0bf: fstore 10
      // 0c1: iinc 11 1
      // 0c4: aload 8
      // 0c6: ifnonnull 028
      // 0c9: aload 0
      // 0ca: ldc2_w 6102870775296014094
      // 0cd: lload 4
      // 0cf: invokedynamic c (Ljava/lang/Object;JJ)F bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d4: fload 9
      // 0d6: fsub
      // 0d7: fstore 11
      // 0d9: aload 0
      // 0da: ldc2_w 6090562629225390360
      // 0dd: lload 4
      // 0df: invokedynamic c (Ljava/lang/Object;JJ)F bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e4: fload 10
      // 0e6: fsub
      // 0e7: fstore 12
      // 0e9: aload 0
      // 0ea: iload 1
      // 0eb: fload 11
      // 0ed: aload 8
      // 0ef: ifnull 117
      // 0f2: fconst_0
      // 0f3: fcmpl
      // 0f4: ifle 11a
      // 0f7: goto 105
      // 0fa: ldc2_w 6104693061653693626
      // 0fd: lload 4
      // 0ff: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 104: athrow
      // 105: fload 2
      // 106: fload 11
      // 108: fdiv
      // 109: goto 117
      // 10c: ldc2_w 6104693061653693626
      // 10f: lload 4
      // 111: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 116: athrow
      // 117: goto 11b
      // 11a: fconst_0
      // 11b: fload 12
      // 11d: aload 8
      // 11f: ifnull 147
      // 122: fconst_0
      // 123: fcmpl
      // 124: ifle 14a
      // 127: goto 135
      // 12a: ldc2_w 6104693061653693626
      // 12d: lload 4
      // 12f: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 134: athrow
      // 135: fload 3
      // 136: fload 12
      // 138: fdiv
      // 139: goto 147
      // 13c: ldc2_w 6104693061653693626
      // 13f: lload 4
      // 141: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 146: athrow
      // 147: goto 14b
      // 14a: fconst_0
      // 14b: ldc2_w 6090511998594945255
      // 14e: lload 4
      // 150: invokedynamic c (Ljava/lang/Object;IFFJJ)V bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 155: aload 0
      // 156: aload 0
      // 157: lload 6
      // 159: iload 1
      // 15a: bipush 2
      // 15b: anewarray 206
      // 15e: dup_x1
      // 15f: swap
      // 160: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 163: bipush 1
      // 164: swap
      // 165: aastore
      // 166: dup_x2
      // 167: dup_x2
      // 168: pop
      // 169: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 16c: bipush 0
      // 16d: swap
      // 16e: aastore
      // 16f: ldc2_w 6104370756042783168
      // 172: lload 4
      // 174: invokedynamic c (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 179: fload 2
      // 17a: fconst_0
      // 17b: fconst_0
      // 17c: fload 11
      // 17e: invokestatic java/lang/Math.max (FF)F
      // 181: invokestatic java/lang/Math.clamp (FFF)F
      // 184: fload 3
      // 185: fconst_0
      // 186: fconst_0
      // 187: fload 12
      // 189: invokestatic java/lang/Math.max (FF)F
      // 18c: invokestatic java/lang/Math.clamp (FFF)F
      // 18f: fload 9
      // 191: fload 10
      // 193: bipush 5
      // 194: anewarray 206
      // 197: dup_x1
      // 198: swap
      // 199: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 19c: bipush 4
      // 19d: swap
      // 19e: aastore
      // 19f: dup_x1
      // 1a0: swap
      // 1a1: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 1a4: bipush 3
      // 1a5: swap
      // 1a6: aastore
      // 1a7: dup_x1
      // 1a8: swap
      // 1a9: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 1ac: bipush 2
      // 1ad: swap
      // 1ae: aastore
      // 1af: dup_x1
      // 1b0: swap
      // 1b1: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 1b4: bipush 1
      // 1b5: swap
      // 1b6: aastore
      // 1b7: dup_x1
      // 1b8: swap
      // 1b9: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1bc: bipush 0
      // 1bd: swap
      // 1be: aastore
      // 1bf: ldc2_w 6091309236773214626
      // 1c2: lload 4
      // 1c4: invokedynamic c (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c9: ldc2_w 6103490413137711022
      // 1cc: lload 4
      // 1ce: invokedynamic r (JJ)Z bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d3: ifeq 1f2
      // 1d6: bipush 2
      // 1d7: anewarray 380
      // 1da: ldc2_w 6092718812421547822
      // 1dd: lload 4
      // 1df: invokedynamic r (Ljava/lang/Object;JJ)V bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e4: goto 1f2
      // 1e7: ldc2_w 6104693061653693626
      // 1ea: lload 4
      // 1ec: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f1: athrow
      // 1f2: return
      // try (34 -> 39): 40 java/lang/IllegalArgumentException
      // try (47 -> 58): 59 java/lang/IllegalArgumentException
      // try (94 -> 102): 103 java/lang/IllegalArgumentException
      // try (99 -> 110): 111 java/lang/IllegalArgumentException
      // try (117 -> 123): 124 java/lang/IllegalArgumentException
      // try (120 -> 131): 132 java/lang/IllegalArgumentException
      // try (138 -> 221): 222 java/lang/IllegalArgumentException
   }

   public void Z(int param1, float param2, float param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/qk.ab J
      // 003: ldc2_w 80043938712166
      // 006: lxor
      // 007: lstore 4
      // 009: ldc2_w 6490618055311032333
      // 00c: lload 4
      // 00e: invokedynamic r (JJ)[La/AY; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 013: astore 6
      // 015: fload 2
      // 016: invokestatic java/lang/Float.isFinite (F)Z
      // 019: dup
      // 01a: istore 8
      // 01c: aload 6
      // 01e: ifnull 069
      // 021: ifeq 04a
      // 024: goto 032
      // 027: ldc2_w 6495079411568609825
      // 02a: lload 4
      // 02c: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 031: athrow
      // 032: iload 8
      // 034: sipush 11402
      // 037: ldc2_w 997329474431024900
      // 03a: lload 4
      // 03c: lxor
      // 03d: invokedynamic u (IJ)I bsm=a/qk.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 042: ixor
      // 043: istore 9
      // 045: aload 6
      // 047: ifnonnull 1e2
      // 04a: iload 8
      // 04c: sipush 22125
      // 04f: ldc2_w 4823443668603831782
      // 052: lload 4
      // 054: lxor
      // 055: invokedynamic u (IJ)I bsm=a/qk.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05a: ixor
      // 05b: goto 069
      // 05e: ldc2_w 6495079411568609825
      // 061: lload 4
      // 063: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 068: athrow
      // 069: istore 9
      // 06b: aload 6
      // 06d: ifnonnull 1e2
      // 070: fload 3
      // 071: invokestatic java/lang/Float.isFinite (F)Z
      // 074: dup
      // 075: aload 6
      // 077: ifnull 0c3
      // 07a: goto 088
      // 07d: ldc2_w 6495079411568609825
      // 080: lload 4
      // 082: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 087: athrow
      // 088: istore 8
      // 08a: ifne 0a5
      // 08d: iload 8
      // 08f: sipush 15491
      // 092: ldc2_w 2377504860496686848
      // 095: lload 4
      // 097: lxor
      // 098: invokedynamic u (IJ)I bsm=a/qk.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09d: ixor
      // 09e: istore 9
      // 0a0: aload 6
      // 0a2: ifnonnull 1e2
      // 0a5: iload 8
      // 0a7: sipush 2198
      // 0aa: ldc2_w 4026984726781287196
      // 0ad: lload 4
      // 0af: lxor
      // 0b0: invokedynamic u (IJ)I bsm=a/qk.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b5: goto 0c3
      // 0b8: ldc2_w 6495079411568609825
      // 0bb: lload 4
      // 0bd: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c2: athrow
      // 0c3: ixor
      // 0c4: istore 9
      // 0c6: aload 6
      // 0c8: ifnonnull 1e2
      // 0cb: new java/lang/IllegalArgumentException
      // 0ce: dup
      // 0cf: fload 2
      // 0d0: fload 3
      // 0d1: pop
      // 0d2: pop
      // 0d3: aconst_null
      // 0d4: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 0d7: athrow
      // 0d8: bipush 0
      // 0d9: istore 7
      // 0db: iload 7
      // 0dd: aload 0
      // 0de: getfield a/qk.UK I
      // 0e1: if_icmpge 12b
      // 0e4: aload 0
      // 0e5: aload 6
      // 0e7: ifnull 1d7
      // 0ea: getfield a/qk.UM [I
      // 0ed: iload 7
      // 0ef: iaload
      // 0f0: aload 6
      // 0f2: ifnull 12d
      // 0f5: goto 103
      // 0f8: ldc2_w 6495079411568609825
      // 0fb: lload 4
      // 0fd: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 102: athrow
      // 103: iload 1
      // 104: if_icmpeq 12b
      // 107: goto 115
      // 10a: ldc2_w 6495079411568609825
      // 10d: lload 4
      // 10f: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 114: athrow
      // 115: iinc 7 1
      // 118: aload 6
      // 11a: ifnonnull 0db
      // 11d: goto 12b
      // 120: ldc2_w 6495079411568609825
      // 123: lload 4
      // 125: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12a: athrow
      // 12b: iload 7
      // 12d: aload 6
      // 12f: ifnull 16c
      // 132: aload 0
      // 133: getfield a/qk.UK I
      // 136: if_icmpne 1c6
      // 139: goto 147
      // 13c: ldc2_w 6495079411568609825
      // 13f: lload 4
      // 141: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 146: athrow
      // 147: aload 0
      // 148: aload 6
      // 14a: ifnull 1b6
      // 14d: goto 15b
      // 150: ldc2_w 6495079411568609825
      // 153: lload 4
      // 155: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15a: athrow
      // 15b: getfield a/qk.UK I
      // 15e: goto 16c
      // 161: ldc2_w 6495079411568609825
      // 164: lload 4
      // 166: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16b: athrow
      // 16c: aload 0
      // 16d: getfield a/qk.UM [I
      // 170: arraylength
      // 171: if_icmpne 1b5
      // 174: aload 0
      // 175: aload 0
      // 176: getfield a/qk.UM [I
      // 179: bipush 2
      // 17a: aload 0
      // 17b: getfield a/qk.UK I
      // 17e: imul
      // 17f: invokestatic java/util/Arrays.copyOf ([II)[I
      // 182: putfield a/qk.UM [I
      // 185: aload 0
      // 186: aload 0
      // 187: getfield a/qk.UY [F
      // 18a: bipush 2
      // 18b: aload 0
      // 18c: getfield a/qk.UK I
      // 18f: imul
      // 190: invokestatic java/util/Arrays.copyOf ([FI)[F
      // 193: putfield a/qk.UY [F
      // 196: aload 0
      // 197: aload 0
      // 198: getfield a/qk.Uu [F
      // 19b: bipush 2
      // 19c: aload 0
      // 19d: getfield a/qk.UK I
      // 1a0: imul
      // 1a1: invokestatic java/util/Arrays.copyOf ([FI)[F
      // 1a4: putfield a/qk.Uu [F
      // 1a7: goto 1b5
      // 1aa: ldc2_w 6495079411568609825
      // 1ad: lload 4
      // 1af: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b4: athrow
      // 1b5: aload 0
      // 1b6: getfield a/qk.UM [I
      // 1b9: aload 0
      // 1ba: dup
      // 1bb: getfield a/qk.UK I
      // 1be: dup_x1
      // 1bf: bipush 1
      // 1c0: iadd
      // 1c1: putfield a/qk.UK I
      // 1c4: iload 1
      // 1c5: iastore
      // 1c6: aload 0
      // 1c7: getfield a/qk.UY [F
      // 1ca: iload 7
      // 1cc: fload 2
      // 1cd: fastore
      // 1ce: aload 0
      // 1cf: getfield a/qk.Uu [F
      // 1d2: iload 7
      // 1d4: fload 3
      // 1d5: fastore
      // 1d6: aload 0
      // 1d7: ldc2_w 6493691913787724970
      // 1da: lload 4
      // 1dc: invokedynamic c (Ljava/lang/Object;JJ)V bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e1: return
      // 1e2: iload 9
      // 1e4: iload 8
      // 1e6: ixor
      // 1e7: sipush 2198
      // 1ea: ldc2_w 4026984726781287196
      // 1ed: lload 4
      // 1ef: lxor
      // 1f0: invokedynamic u (IJ)I bsm=a/qk.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f5: ixor
      // 1f6: tableswitch 30 0 3 -286 -299 -299 -390
      // 214: aconst_null
      // 215: athrow
      // try (12 -> 15): 16 java/lang/IllegalArgumentException
      // try (28 -> 37): 38 java/lang/IllegalArgumentException
      // try (43 -> 50): 51 java/lang/IllegalArgumentException
      // try (65 -> 73): 74 java/lang/IllegalArgumentException
      // try (97 -> 105): 106 java/lang/IllegalArgumentException
      // try (100 -> 112): 113 java/lang/IllegalArgumentException
      // try (110 -> 120): 121 java/lang/IllegalArgumentException
      // try (126 -> 131): 132 java/lang/IllegalArgumentException
      // try (128 -> 139): 140 java/lang/IllegalArgumentException
      // try (136 -> 145): 146 java/lang/IllegalArgumentException
      // try (150 -> 181): 182 java/lang/IllegalArgumentException
   }

   public void u(int param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/qk.ab J
      // 003: ldc2_w 114455209087708
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w 136671672018709
      // 00d: lxor
      // 00e: lstore 4
      // 010: pop2
      // 011: ldc2_w 4803491902853814455
      // 014: lload 2
      // 015: invokedynamic r (JJ)[La/AY; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01a: astore 6
      // 01c: aload 6
      // 01e: aload 0
      // 01f: lload 4
      // 021: iload 1
      // 022: bipush 2
      // 023: anewarray 206
      // 026: dup_x1
      // 027: swap
      // 028: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 02b: bipush 1
      // 02c: swap
      // 02d: aastore
      // 02e: dup_x2
      // 02f: dup_x2
      // 030: pop
      // 031: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 034: bipush 0
      // 035: swap
      // 036: aastore
      // 037: ldc2_w 4798063929970618337
      // 03a: lload 2
      // 03b: invokedynamic c (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 040: istore 7
      // 042: ifnull 11e
      // 045: iload 7
      // 047: ifge 062
      // 04a: goto 057
      // 04d: ldc2_w 4798876343949071003
      // 050: lload 2
      // 051: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 056: athrow
      // 057: return
      // 058: ldc2_w 4798876343949071003
      // 05b: lload 2
      // 05c: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 061: athrow
      // 062: aload 0
      // 063: dup
      // 064: getfield a/qk.Ud I
      // 067: bipush 1
      // 068: isub
      // 069: putfield a/qk.Ud I
      // 06c: aload 0
      // 06d: getfield a/qk.U4 [I
      // 070: iload 7
      // 072: bipush 1
      // 073: iadd
      // 074: aload 0
      // 075: getfield a/qk.U4 [I
      // 078: iload 7
      // 07a: aload 0
      // 07b: getfield a/qk.Ud I
      // 07e: iload 7
      // 080: isub
      // 081: invokestatic java/lang/System.arraycopy (Ljava/lang/Object;ILjava/lang/Object;II)V
      // 084: aload 0
      // 085: getfield a/qk.UL [F
      // 088: iload 7
      // 08a: bipush 1
      // 08b: iadd
      // 08c: aload 0
      // 08d: getfield a/qk.UL [F
      // 090: iload 7
      // 092: aload 0
      // 093: getfield a/qk.Ud I
      // 096: iload 7
      // 098: isub
      // 099: invokestatic java/lang/System.arraycopy (Ljava/lang/Object;ILjava/lang/Object;II)V
      // 09c: aload 0
      // 09d: getfield a/qk.Uo [F
      // 0a0: iload 7
      // 0a2: bipush 1
      // 0a3: iadd
      // 0a4: aload 0
      // 0a5: getfield a/qk.Uo [F
      // 0a8: iload 7
      // 0aa: aload 0
      // 0ab: getfield a/qk.Ud I
      // 0ae: iload 7
      // 0b0: isub
      // 0b1: invokestatic java/lang/System.arraycopy (Ljava/lang/Object;ILjava/lang/Object;II)V
      // 0b4: aload 0
      // 0b5: getfield a/qk.Ux [F
      // 0b8: iload 7
      // 0ba: bipush 1
      // 0bb: iadd
      // 0bc: aload 0
      // 0bd: getfield a/qk.Ux [F
      // 0c0: iload 7
      // 0c2: aload 0
      // 0c3: getfield a/qk.Ud I
      // 0c6: iload 7
      // 0c8: isub
      // 0c9: invokestatic java/lang/System.arraycopy (Ljava/lang/Object;ILjava/lang/Object;II)V
      // 0cc: aload 0
      // 0cd: getfield a/qk.UA [F
      // 0d0: iload 7
      // 0d2: bipush 1
      // 0d3: iadd
      // 0d4: aload 0
      // 0d5: getfield a/qk.UA [F
      // 0d8: iload 7
      // 0da: aload 0
      // 0db: getfield a/qk.Ud I
      // 0de: iload 7
      // 0e0: isub
      // 0e1: invokestatic java/lang/System.arraycopy (Ljava/lang/Object;ILjava/lang/Object;II)V
      // 0e4: aload 0
      // 0e5: getfield a/qk.Ua [F
      // 0e8: iload 7
      // 0ea: bipush 1
      // 0eb: iadd
      // 0ec: aload 0
      // 0ed: getfield a/qk.Ua [F
      // 0f0: iload 7
      // 0f2: aload 0
      // 0f3: getfield a/qk.Ud I
      // 0f6: iload 7
      // 0f8: isub
      // 0f9: invokestatic java/lang/System.arraycopy (Ljava/lang/Object;ILjava/lang/Object;II)V
      // 0fc: aload 0
      // 0fd: getfield a/qk.UE [F
      // 100: iload 7
      // 102: bipush 1
      // 103: iadd
      // 104: aload 0
      // 105: getfield a/qk.UE [F
      // 108: iload 7
      // 10a: aload 0
      // 10b: getfield a/qk.Ud I
      // 10e: iload 7
      // 110: isub
      // 111: invokestatic java/lang/System.arraycopy (Ljava/lang/Object;ILjava/lang/Object;II)V
      // 114: aload 0
      // 115: ldc2_w 4801992480171543568
      // 118: lload 2
      // 119: invokedynamic c (Ljava/lang/Object;JJ)V bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11e: return
      // try (37 -> 40): 41 java/lang/IllegalArgumentException
      // try (38 -> 46): 46 java/lang/IllegalArgumentException
   }

   public int j() {
      return this.Ud;
   }

   public int g(int var1) {
      return this.U4[Objects.checkIndex(var1, this.Ud)];
   }

   public float k(int var1) {
      return this.UL[Objects.checkIndex(var1, this.Ud)];
   }

   public float r(int var1) {
      return this.Uo[Objects.checkIndex(var1, this.Ud)];
   }

   public int d() {
      return this.UX;
   }

   public float Z(int var1) {
      return this.Ul[Objects.checkIndex(var1, this.UX)];
   }

   public boolean x(int var1) {
      return this.UV[Objects.checkIndex(var1, this.UX)];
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
      // 000: getstatic a/qk.ab J
      // 003: ldc2_w 73133383516165
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w 117900917749732
      // 00d: lxor
      // 00e: lstore 4
      // 010: dup2
      // 011: ldc2_w 118911201462234
      // 014: lxor
      // 015: lstore 6
      // 017: dup2
      // 018: ldc2_w 37027035186389
      // 01b: lxor
      // 01c: lstore 8
      // 01e: dup2
      // 01f: ldc2_w 20298489200043
      // 022: lxor
      // 023: lstore 10
      // 025: pop2
      // 026: ldc2_w 5796208537744771694
      // 029: lload 2
      // 02a: invokedynamic r (JJ)[La/AY; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02f: astore 12
      // 031: aload 0
      // 032: aload 12
      // 034: ifnull 061
      // 037: getfield a/qk.U2 Z
      // 03a: ifeq 065
      // 03d: goto 04a
      // 040: ldc2_w 5782659308786286658
      // 043: lload 2
      // 044: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 049: athrow
      // 04a: aload 1
      // 04b: ldc2_w 5797361408582023376
      // 04e: lload 2
      // 04f: invokedynamic c (Ljava/lang/Object;JJ)La/OB; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 054: goto 061
      // 057: ldc2_w 5782659308786286658
      // 05a: lload 2
      // 05b: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 060: athrow
      // 061: aload 0
      // 062: if_acmpeq 070
      // 065: return
      // 066: ldc2_w 5782659308786286658
      // 069: lload 2
      // 06a: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06f: athrow
      // 070: ldc2_w 5797955542095691077
      // 073: lload 2
      // 074: invokedynamic L (JJ)[I bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 079: aload 1
      // 07a: ldc2_w 5798788536369287860
      // 07d: lload 2
      // 07e: invokedynamic c (Ljava/lang/Object;JJ)La/n8; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 083: invokevirtual a/n8.ordinal ()I
      // 086: iaload
      // 087: tableswitch 525 1 4 29 327 446 446
      // 0a4: aload 1
      // 0a5: aload 12
      // 0a7: ifnull 10a
      // 0aa: goto 0b7
      // 0ad: ldc2_w 5782659308786286658
      // 0b0: lload 2
      // 0b1: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b6: athrow
      // 0b7: ldc2_w 5798010969692640009
      // 0ba: lload 2
      // 0bb: invokedynamic c (Ljava/lang/Object;JJ)La/tI; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c0: ldc2_w 5798890625570818240
      // 0c3: lload 2
      // 0c4: invokedynamic L (JJ)La/tI; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c9: if_acmpne 0fc
      // 0cc: goto 0d9
      // 0cf: ldc2_w 5782659308786286658
      // 0d2: lload 2
      // 0d3: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d8: athrow
      // 0d9: aload 0
      // 0da: sipush 8376
      // 0dd: ldc2_w 6678702965380938068
      // 0e0: lload 2
      // 0e1: lxor
      // 0e2: invokedynamic u (IJ)I bsm=a/qk.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e7: putfield a/qk.Uz Z
      // 0ea: aload 12
      // 0ec: ifnonnull 294
      // 0ef: goto 0fc
      // 0f2: ldc2_w 5782659308786286658
      // 0f5: lload 2
      // 0f6: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fb: athrow
      // 0fc: aload 1
      // 0fd: goto 10a
      // 100: ldc2_w 5782659308786286658
      // 103: lload 2
      // 104: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 109: athrow
      // 10a: ldc2_w 5798306184761777846
      // 10d: lload 2
      // 10e: invokedynamic c (Ljava/lang/Object;JJ)Z bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 113: aload 12
      // 115: ifnull 166
      // 118: ifne 169
      // 11b: goto 128
      // 11e: ldc2_w 5782659308786286658
      // 121: lload 2
      // 122: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 127: athrow
      // 128: aload 0
      // 129: aload 12
      // 12b: ifnull 1ab
      // 12e: goto 13b
      // 131: ldc2_w 5782659308786286658
      // 134: lload 2
      // 135: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13a: athrow
      // 13b: aload 1
      // 13c: lload 6
      // 13e: bipush 2
      // 13f: anewarray 206
      // 142: dup_x2
      // 143: dup_x2
      // 144: pop
      // 145: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 148: bipush 1
      // 149: swap
      // 14a: aastore
      // 14b: dup_x1
      // 14c: swap
      // 14d: bipush 0
      // 14e: swap
      // 14f: aastore
      // 150: ldc2_w 5800401673138521627
      // 153: lload 2
      // 154: invokedynamic c (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 159: goto 166
      // 15c: ldc2_w 5782659308786286658
      // 15f: lload 2
      // 160: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 165: athrow
      // 166: ifeq 18c
      // 169: aload 0
      // 16a: sipush 4968
      // 16d: ldc2_w 7092152818469292674
      // 170: lload 2
      // 171: lxor
      // 172: invokedynamic u (IJ)I bsm=a/qk.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 177: putfield a/qk.Uz Z
      // 17a: aload 12
      // 17c: ifnonnull 294
      // 17f: goto 18c
      // 182: ldc2_w 5782659308786286658
      // 185: lload 2
      // 186: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18b: athrow
      // 18c: aload 0
      // 18d: sipush 8376
      // 190: ldc2_w 6678702965380938068
      // 193: lload 2
      // 194: lxor
      // 195: invokedynamic u (IJ)I bsm=a/qk.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19a: putfield a/qk.Uz Z
      // 19d: aload 0
      // 19e: goto 1ab
      // 1a1: ldc2_w 5782659308786286658
      // 1a4: lload 2
      // 1a5: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1aa: athrow
      // 1ab: aload 1
      // 1ac: lload 4
      // 1ae: bipush 2
      // 1af: anewarray 206
      // 1b2: dup_x2
      // 1b3: dup_x2
      // 1b4: pop
      // 1b5: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1b8: bipush 1
      // 1b9: swap
      // 1ba: aastore
      // 1bb: dup_x1
      // 1bc: swap
      // 1bd: bipush 0
      // 1be: swap
      // 1bf: aastore
      // 1c0: ldc2_w 5797223031694830208
      // 1c3: lload 2
      // 1c4: invokedynamic c (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c9: aload 12
      // 1cb: ifnonnull 294
      // 1ce: aload 0
      // 1cf: aload 12
      // 1d1: ifnull 202
      // 1d4: goto 1e1
      // 1d7: ldc2_w 5782659308786286658
      // 1da: lload 2
      // 1db: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e0: athrow
      // 1e1: getfield a/qk.Uy La/qs;
      // 1e4: ifnull 294
      // 1e7: goto 1f4
      // 1ea: ldc2_w 5782659308786286658
      // 1ed: lload 2
      // 1ee: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f3: athrow
      // 1f4: aload 0
      // 1f5: goto 202
      // 1f8: ldc2_w 5782659308786286658
      // 1fb: lload 2
      // 1fc: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 201: athrow
      // 202: aload 1
      // 203: ldc2_w 5785721928186591914
      // 206: lload 2
      // 207: invokedynamic c (Ljava/lang/Object;JJ)F bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20c: lload 10
      // 20e: dup2_x1
      // 20f: pop2
      // 210: aload 1
      // 211: ldc2_w 5782949716226423972
      // 214: lload 2
      // 215: invokedynamic c (Ljava/lang/Object;JJ)F bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21a: bipush 3
      // 21b: anewarray 206
      // 21e: dup_x1
      // 21f: swap
      // 220: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 223: bipush 2
      // 224: swap
      // 225: aastore
      // 226: dup_x1
      // 227: swap
      // 228: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 22b: bipush 1
      // 22c: swap
      // 22d: aastore
      // 22e: dup_x2
      // 22f: dup_x2
      // 230: pop
      // 231: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 234: bipush 0
      // 235: swap
      // 236: aastore
      // 237: ldc2_w 5799256259737066779
      // 23a: lload 2
      // 23b: invokedynamic c (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 240: aload 12
      // 242: ifnonnull 294
      // 245: aload 0
      // 246: aload 12
      // 248: ifnull 279
      // 24b: goto 258
      // 24e: ldc2_w 5782659308786286658
      // 251: lload 2
      // 252: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 257: athrow
      // 258: getfield a/qk.Uy La/qs;
      // 25b: ifnull 294
      // 25e: goto 26b
      // 261: ldc2_w 5782659308786286658
      // 264: lload 2
      // 265: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26a: athrow
      // 26b: aload 0
      // 26c: goto 279
      // 26f: ldc2_w 5782659308786286658
      // 272: lload 2
      // 273: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 278: athrow
      // 279: lload 8
      // 27b: bipush 1
      // 27c: anewarray 206
      // 27f: dup_x2
      // 280: dup_x2
      // 281: pop
      // 282: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 285: bipush 0
      // 286: swap
      // 287: aastore
      // 288: ldc2_w 5798504688441619608
      // 28b: lload 2
      // 28c: invokedynamic c (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 291: goto 294
      // 294: return
      // try (26 -> 31): 32 java/lang/IllegalArgumentException
      // try (29 -> 40): 41 java/lang/IllegalArgumentException
      // try (45 -> 48): 48 java/lang/IllegalArgumentException
      // try (52 -> 65): 66 java/lang/IllegalArgumentException
      // try (62 -> 77): 78 java/lang/IllegalArgumentException
      // try (70 -> 91): 92 java/lang/IllegalArgumentException
      // try (82 -> 97): 98 java/lang/IllegalArgumentException
      // try (102 -> 108): 109 java/lang/IllegalArgumentException
      // try (107 -> 116): 117 java/lang/IllegalArgumentException
      // try (113 -> 140): 141 java/lang/IllegalArgumentException
      // try (145 -> 155): 156 java/lang/IllegalArgumentException
      // try (146 -> 168): 169 java/lang/IllegalArgumentException
      // try (173 -> 197): 198 java/lang/IllegalArgumentException
      // try (194 -> 204): 205 java/lang/IllegalArgumentException
      // try (202 -> 210): 211 java/lang/IllegalArgumentException
      // try (215 -> 255): 256 java/lang/IllegalArgumentException
      // try (252 -> 262): 263 java/lang/IllegalArgumentException
      // try (260 -> 268): 269 java/lang/IllegalArgumentException
   }

   @Override
   protected void f(CFR param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/qk.ab J
      // 03: ldc2_w 72607562826470
      // 06: lxor
      // 07: lstore 2
      // 08: lload 2
      // 09: dup2
      // 0a: ldc2_w 9594953390586
      // 0d: lxor
      // 0e: lstore 4
      // 10: pop2
      // 11: ldc2_w 5950174842437765261
      // 14: lload 2
      // 15: invokedynamic r (JJ)[La/AY; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a: astore 6
      // 1c: aload 1
      // 1d: ldc2_w 5956902789584010375
      // 20: lload 2
      // 21: invokedynamic c (Ljava/lang/Object;JJ)La/OB; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26: aload 0
      // 27: if_acmpne d5
      // 2a: aload 0
      // 2b: aload 1
      // 2c: aload 6
      // 2e: ifnull 6e
      // 31: goto 3e
      // 34: ldc2_w 5954641108816691873
      // 37: lload 2
      // 38: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d: athrow
      // 3e: ldc2_w 5957085876485293660
      // 41: lload 2
      // 42: invokedynamic c (Ljava/lang/Object;JJ)La/tI; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47: ldc2_w 5952295008950864419
      // 4a: lload 2
      // 4b: invokedynamic L (JJ)La/tI; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50: if_acmpeq d1
      // 53: goto 60
      // 56: ldc2_w 5954641108816691873
      // 59: lload 2
      // 5a: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f: athrow
      // 60: aload 1
      // 61: goto 6e
      // 64: ldc2_w 5954641108816691873
      // 67: lload 2
      // 68: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6d: athrow
      // 6e: ldc2_w 5956713397408345681
      // 71: lload 2
      // 72: invokedynamic c (Ljava/lang/Object;JJ)Z bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 77: aload 6
      // 79: ifnull ce
      // 7c: ifne cd
      // 7f: goto 8c
      // 82: ldc2_w 5954641108816691873
      // 85: lload 2
      // 86: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8b: athrow
      // 8c: aload 0
      // 8d: lload 4
      // 8f: aload 1
      // 90: bipush 2
      // 91: anewarray 206
      // 94: dup_x1
      // 95: swap
      // 96: bipush 1
      // 97: swap
      // 98: aastore
      // 99: dup_x2
      // 9a: dup_x2
      // 9b: pop
      // 9c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 9f: bipush 0
      // a0: swap
      // a1: aastore
      // a2: ldc2_w 5956576490801695665
      // a5: lload 2
      // a6: invokedynamic c (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ab: aload 6
      // ad: ifnull ce
      // b0: goto bd
      // b3: ldc2_w 5954641108816691873
      // b6: lload 2
      // b7: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bc: athrow
      // bd: ifeq d1
      // c0: goto cd
      // c3: ldc2_w 5954641108816691873
      // c6: lload 2
      // c7: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cc: athrow
      // cd: bipush 1
      // ce: goto d2
      // d1: bipush 0
      // d2: putfield a/qk.Uj Z
      // d5: return
      // try (14 -> 24): 25 java/lang/IllegalArgumentException
      // try (20 -> 36): 37 java/lang/IllegalArgumentException
      // try (29 -> 42): 43 java/lang/IllegalArgumentException
      // try (47 -> 53): 54 java/lang/IllegalArgumentException
      // try (52 -> 80): 81 java/lang/IllegalArgumentException
      // try (58 -> 86): 87 java/lang/IllegalArgumentException
   }

   private boolean I(Object[] param1) {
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
      // 04: checkcast a/CFR
      // 07: astore 4
      // 09: dup
      // 0a: bipush 0
      // 0b: aaload
      // 0c: checkcast java/lang/Long
      // 0f: invokevirtual java/lang/Long.longValue ()J
      // 12: lstore 2
      // 13: pop
      // 14: getstatic a/qk.ab J
      // 17: lload 2
      // 18: lxor
      // 19: lstore 2
      // 1a: ldc2_w 6558650288059515163
      // 1d: lload 2
      // 1e: invokedynamic r (JJ)[La/AY; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23: aload 4
      // 25: ldc2_w 6559428489852136503
      // 28: lload 2
      // 29: invokedynamic c (Ljava/lang/Object;JJ)La/OB; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e: astore 6
      // 30: astore 5
      // 32: aload 6
      // 34: ifnull f7
      // 37: aload 6
      // 39: lload 2
      // 3a: lconst_1
      // 3b: lcmp
      // 3c: ifle 64
      // 3f: aload 5
      // 41: ifnull 64
      // 44: aload 0
      // 45: if_acmpeq f7
      // 48: goto 55
      // 4b: ldc2_w 6572272774797069111
      // 4e: lload 2
      // 4f: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54: athrow
      // 55: aload 6
      // 57: goto 64
      // 5a: ldc2_w 6572272774797069111
      // 5d: lload 2
      // 5e: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 63: athrow
      // 64: aload 5
      // 66: ifnull f0
      // 69: instanceof a/Il
      // 6c: ifeq e5
      // 6f: goto 7c
      // 72: ldc2_w 6572272774797069111
      // 75: lload 2
      // 76: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7b: athrow
      // 7c: aload 6
      // 7e: checkcast a/Il
      // 81: astore 7
      // 83: aload 5
      // 85: lload 2
      // 86: lconst_0
      // 87: lcmp
      // 88: iflt f4
      // 8b: ifnull f2
      // 8e: aload 7
      // 90: lconst_0
      // 91: lload 2
      // 92: lcmp
      // 93: ifge e7
      // 96: aload 7
      // 98: ldc2_w 6574038501880536264
      // 9b: lload 2
      // 9c: invokedynamic c (Ljava/lang/Object;JJ)La/tA; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a1: aload 4
      // a3: ldc2_w 6560972933183056935
      // a6: lload 2
      // a7: invokedynamic c (Ljava/lang/Object;JJ)F bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ac: aload 4
      // ae: ldc2_w 6571918858207869012
      // b1: lload 2
      // b2: invokedynamic c (Ljava/lang/Object;JJ)F bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b7: ldc2_w 6557673029419860372
      // ba: lload 2
      // bb: invokedynamic c (Ljava/lang/Object;FFJJ)F bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c0: ldc2_w 6559929095942332660
      // c3: lload 2
      // c4: invokedynamic c (Ljava/lang/Object;FJJ)Z bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c9: ifeq e5
      // cc: goto d9
      // cf: ldc2_w 6572272774797069111
      // d2: lload 2
      // d3: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d8: athrow
      // d9: bipush 1
      // da: ireturn
      // db: ldc2_w 6572272774797069111
      // de: lload 2
      // df: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e4: athrow
      // e5: aload 6
      // e7: ldc2_w 6572124040143347358
      // ea: lload 2
      // eb: invokedynamic c (Ljava/lang/Object;JJ)La/OB; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // f0: astore 6
      // f2: aload 5
      // f4: ifnonnull 32
      // f7: lconst_0
      // f8: lload 2
      // f9: lcmp
      // fa: ifge f2
      // fd: bipush 0
      // fe: ireturn
      // try (28 -> 37): 38 java/lang/IllegalArgumentException
      // try (35 -> 43): 44 java/lang/IllegalArgumentException
      // try (48 -> 52): 53 java/lang/IllegalArgumentException
      // try (60 -> 90): 91 java/lang/IllegalArgumentException
      // try (66 -> 97): 97 java/lang/IllegalArgumentException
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
      // 000: getstatic a/qk.ab J
      // 003: ldc2_w 30548073992824
      // 006: lxor
      // 007: lstore 5
      // 009: lload 5
      // 00b: dup2
      // 00c: ldc2_w 23918601577036
      // 00f: lxor
      // 010: lstore 7
      // 012: dup2
      // 013: ldc2_w 17168921782193
      // 016: lxor
      // 017: lstore 9
      // 019: dup2
      // 01a: ldc2_w 136704080882400
      // 01d: lxor
      // 01e: lstore 11
      // 020: dup2
      // 021: ldc2_w 136083493843078
      // 024: lxor
      // 025: lstore 13
      // 027: pop2
      // 028: ldc2_w -9075564964984596461
      // 02b: lload 5
      // 02d: invokedynamic r (JJ)[La/AY; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 032: astore 15
      // 034: fload 2
      // 035: aload 15
      // 037: ifnull 05d
      // 03a: invokestatic java/lang/Float.isFinite (F)Z
      // 03d: ifeq 060
      // 040: goto 04e
      // 043: ldc2_w -9061951309605645761
      // 046: lload 5
      // 048: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04d: athrow
      // 04e: fload 2
      // 04f: goto 05d
      // 052: ldc2_w -9061951309605645761
      // 055: lload 5
      // 057: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05c: athrow
      // 05d: goto 061
      // 060: fload 1
      // 061: fstore 16
      // 063: fload 4
      // 065: aload 15
      // 067: ifnull 08e
      // 06a: invokestatic java/lang/Float.isFinite (F)Z
      // 06d: ifeq 091
      // 070: goto 07e
      // 073: ldc2_w -9061951309605645761
      // 076: lload 5
      // 078: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07d: athrow
      // 07e: fload 4
      // 080: goto 08e
      // 083: ldc2_w -9061951309605645761
      // 086: lload 5
      // 088: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08d: athrow
      // 08e: goto 092
      // 091: fload 3
      // 092: fstore 17
      // 094: bipush 0
      // 095: istore 18
      // 097: iload 18
      // 099: aload 0
      // 09a: ldc2_w -9078383477117962993
      // 09d: lload 5
      // 09f: invokedynamic c (Ljava/lang/Object;JJ)I bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a4: if_icmpge 40f
      // 0a7: aload 0
      // 0a8: iload 18
      // 0aa: ldc2_w -9063628737307021462
      // 0ad: lload 5
      // 0af: invokedynamic c (Ljava/lang/Object;IJJ)La/OB; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b4: astore 19
      // 0b6: aload 15
      // 0b8: ifnull 42a
      // 0bb: aload 19
      // 0bd: aload 15
      // 0bf: ifnull 106
      // 0c2: goto 0d0
      // 0c5: ldc2_w -9061951309605645761
      // 0c8: lload 5
      // 0ca: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cf: athrow
      // 0d0: fconst_0
      // 0d1: fload 16
      // 0d3: fconst_0
      // 0d4: fload 17
      // 0d6: ldc2_w -9063540261589647846
      // 0d9: lload 5
      // 0db: invokedynamic c (Ljava/lang/Object;FFFFJJ)V bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e0: aload 19
      // 0e2: instanceof a/qs
      // 0e5: ifeq 3ea
      // 0e8: goto 0f6
      // 0eb: ldc2_w -9061951309605645761
      // 0ee: lload 5
      // 0f0: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f5: athrow
      // 0f6: aload 19
      // 0f8: goto 106
      // 0fb: ldc2_w -9061951309605645761
      // 0fe: lload 5
      // 100: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 105: athrow
      // 106: checkcast a/qs
      // 109: astore 20
      // 10b: aload 20
      // 10d: lload 13
      // 10f: bipush 1
      // 110: anewarray 206
      // 113: dup_x2
      // 114: dup_x2
      // 115: pop
      // 116: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 119: bipush 0
      // 11a: swap
      // 11b: aastore
      // 11c: ldc2_w -9078850014808471917
      // 11f: lload 5
      // 121: invokedynamic c (Ljava/lang/Object;Ljava/lang/Object;JJ)F bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 126: fstore 21
      // 128: aload 20
      // 12a: ldc2_w -9075036155619158043
      // 12d: lload 5
      // 12f: invokedynamic c (Ljava/lang/Object;JJ)La/Pk; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 134: fconst_0
      // 135: ldc2_w -9065308918102628576
      // 138: lload 5
      // 13a: invokedynamic c (Ljava/lang/Object;FJJ)V bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13f: aload 20
      // 141: ldc2_w -9075036155619158043
      // 144: lload 5
      // 146: invokedynamic c (Ljava/lang/Object;JJ)La/Pk; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14b: fconst_0
      // 14c: ldc2_w -9076998870318645162
      // 14f: lload 5
      // 151: invokedynamic c (Ljava/lang/Object;FJJ)V bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 156: aload 20
      // 158: ldc2_w -9075036155619158043
      // 15b: lload 5
      // 15d: invokedynamic c (Ljava/lang/Object;JJ)La/Pk; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 162: fload 21
      // 164: ldc2_w -9078714382335834752
      // 167: lload 5
      // 169: invokedynamic c (Ljava/lang/Object;FJJ)V bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16e: aload 20
      // 170: ldc2_w -9075036155619158043
      // 173: lload 5
      // 175: invokedynamic c (Ljava/lang/Object;JJ)La/Pk; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17a: fload 21
      // 17c: ldc2_w -9078192986234843385
      // 17f: lload 5
      // 181: invokedynamic c (Ljava/lang/Object;FJJ)V bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 186: fconst_0
      // 187: fload 16
      // 189: aload 20
      // 18b: ldc2_w -9064121888892550204
      // 18e: lload 5
      // 190: invokedynamic c (Ljava/lang/Object;JJ)F bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 195: fsub
      // 196: invokestatic java/lang/Math.max (FF)F
      // 199: fstore 22
      // 19b: fconst_0
      // 19c: fload 17
      // 19e: aload 20
      // 1a0: ldc2_w -9075646856622027362
      // 1a3: lload 5
      // 1a5: invokedynamic c (Ljava/lang/Object;JJ)F bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1aa: fsub
      // 1ab: invokestatic java/lang/Math.max (FF)F
      // 1ae: fstore 23
      // 1b0: aload 20
      // 1b2: aload 15
      // 1b4: ifnull 255
      // 1b7: ldc2_w -9063655330396743511
      // 1ba: lload 5
      // 1bc: invokedynamic c (Ljava/lang/Object;JJ)Z bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c1: ifeq 245
      // 1c4: goto 1d2
      // 1c7: ldc2_w -9061951309605645761
      // 1ca: lload 5
      // 1cc: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d1: athrow
      // 1d2: aload 0
      // 1d3: aload 20
      // 1d5: aload 20
      // 1d7: ldc2_w -9064791485341640981
      // 1da: lload 5
      // 1dc: invokedynamic V (Ljava/lang/Object;JJ)La/Mk; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e1: ldc2_w -9075400049832660561
      // 1e4: lload 5
      // 1e6: invokedynamic c (Ljava/lang/Object;JJ)F bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1eb: fconst_0
      // 1ec: fconst_1
      // 1ed: invokestatic java/lang/Math.clamp (FFF)F
      // 1f0: fload 22
      // 1f2: fmul
      // 1f3: aload 20
      // 1f5: ldc2_w -9065599766611070988
      // 1f8: lload 5
      // 1fa: invokedynamic V (Ljava/lang/Object;JJ)La/Mk; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ff: ldc2_w -9075400049832660561
      // 202: lload 5
      // 204: invokedynamic c (Ljava/lang/Object;JJ)F bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 209: fconst_0
      // 20a: fconst_1
      // 20b: invokestatic java/lang/Math.clamp (FFF)F
      // 20e: fload 23
      // 210: fmul
      // 211: aload 20
      // 213: ldc2_w -9075736553452591185
      // 216: lload 5
      // 218: invokedynamic V (Ljava/lang/Object;JJ)La/Mk; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21d: ldc2_w -9075400049832660561
      // 220: lload 5
      // 222: invokedynamic c (Ljava/lang/Object;JJ)F bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 227: fadd
      // 228: ldc2_w -9065527571659813799
      // 22b: lload 5
      // 22d: invokedynamic c (Ljava/lang/Object;Ljava/lang/Object;FFJJ)V bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 232: aload 15
      // 234: ifnonnull 3e5
      // 237: goto 245
      // 23a: ldc2_w -9061951309605645761
      // 23d: lload 5
      // 23f: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 244: athrow
      // 245: aload 20
      // 247: goto 255
      // 24a: ldc2_w -9061951309605645761
      // 24d: lload 5
      // 24f: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 254: athrow
      // 255: aload 0
      // 256: getfield a/qk.Uy La/qs;
      // 259: if_acmpne 290
      // 25c: aload 0
      // 25d: aload 20
      // 25f: aload 0
      // 260: getfield a/qk.UP F
      // 263: fconst_0
      // 264: fload 22
      // 266: invokestatic java/lang/Math.clamp (FFF)F
      // 269: aload 0
      // 26a: getfield a/qk.UR F
      // 26d: fconst_0
      // 26e: fload 23
      // 270: invokestatic java/lang/Math.clamp (FFF)F
      // 273: ldc2_w -9065527571659813799
      // 276: lload 5
      // 278: invokedynamic c (Ljava/lang/Object;Ljava/lang/Object;FFJJ)V bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27d: aload 15
      // 27f: ifnonnull 3e5
      // 282: goto 290
      // 285: ldc2_w -9061951309605645761
      // 288: lload 5
      // 28a: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28f: athrow
      // 290: aload 0
      // 291: aload 20
      // 293: ldc2_w -9063779156871980966
      // 296: lload 5
      // 298: invokedynamic V (Ljava/lang/Object;JJ)La/Mo; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29d: ldc2_w -9074829427881255452
      // 2a0: lload 5
      // 2a2: invokedynamic c (Ljava/lang/Object;JJ)I bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a7: lload 9
      // 2a9: dup2_x1
      // 2aa: pop2
      // 2ab: bipush 2
      // 2ac: anewarray 206
      // 2af: dup_x1
      // 2b0: swap
      // 2b1: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 2b4: bipush 1
      // 2b5: swap
      // 2b6: aastore
      // 2b7: dup_x2
      // 2b8: dup_x2
      // 2b9: pop
      // 2ba: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2bd: bipush 0
      // 2be: swap
      // 2bf: aastore
      // 2c0: ldc2_w -9065088090123620539
      // 2c3: lload 5
      // 2c5: invokedynamic c (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ca: istore 24
      // 2cc: iload 24
      // 2ce: aload 15
      // 2d0: ifnull 394
      // 2d3: iflt 34c
      // 2d6: goto 2e4
      // 2d9: ldc2_w -9061951309605645761
      // 2dc: lload 5
      // 2de: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e3: athrow
      // 2e4: aload 0
      // 2e5: aload 20
      // 2e7: iload 24
      // 2e9: fload 16
      // 2eb: fload 17
      // 2ed: fload 22
      // 2ef: lload 11
      // 2f1: fload 23
      // 2f3: bipush 7
      // 2f5: anewarray 206
      // 2f8: dup_x1
      // 2f9: swap
      // 2fa: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 2fd: bipush 6
      // 2ff: swap
      // 300: aastore
      // 301: dup_x2
      // 302: dup_x2
      // 303: pop
      // 304: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 307: bipush 5
      // 308: swap
      // 309: aastore
      // 30a: dup_x1
      // 30b: swap
      // 30c: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 30f: bipush 4
      // 310: swap
      // 311: aastore
      // 312: dup_x1
      // 313: swap
      // 314: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 317: bipush 3
      // 318: swap
      // 319: aastore
      // 31a: dup_x1
      // 31b: swap
      // 31c: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 31f: bipush 2
      // 320: swap
      // 321: aastore
      // 322: dup_x1
      // 323: swap
      // 324: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 327: bipush 1
      // 328: swap
      // 329: aastore
      // 32a: dup_x1
      // 32b: swap
      // 32c: bipush 0
      // 32d: swap
      // 32e: aastore
      // 32f: ldc2_w -9077699254470584681
      // 332: lload 5
      // 334: invokedynamic c (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 339: aload 15
      // 33b: ifnonnull 3e5
      // 33e: goto 34c
      // 341: ldc2_w -9061951309605645761
      // 344: lload 5
      // 346: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34b: athrow
      // 34c: aload 0
      // 34d: aload 20
      // 34f: ldc2_w -9063779156871980966
      // 352: lload 5
      // 354: invokedynamic V (Ljava/lang/Object;JJ)La/Mo; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 359: ldc2_w -9074829427881255452
      // 35c: lload 5
      // 35e: invokedynamic c (Ljava/lang/Object;JJ)I bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 363: lload 7
      // 365: dup2_x1
      // 366: pop2
      // 367: bipush 2
      // 368: anewarray 206
      // 36b: dup_x1
      // 36c: swap
      // 36d: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 370: bipush 1
      // 371: swap
      // 372: aastore
      // 373: dup_x2
      // 374: dup_x2
      // 375: pop
      // 376: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 379: bipush 0
      // 37a: swap
      // 37b: aastore
      // 37c: ldc2_w -9078267271478371054
      // 37f: lload 5
      // 381: invokedynamic c (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 386: goto 394
      // 389: ldc2_w -9061951309605645761
      // 38c: lload 5
      // 38e: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 393: athrow
      // 394: istore 25
      // 396: aload 0
      // 397: aload 20
      // 399: iload 25
      // 39b: ifge 3ad
      // 39e: fconst_0
      // 39f: goto 3ba
      // 3a2: ldc2_w -9061951309605645761
      // 3a5: lload 5
      // 3a7: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ac: athrow
      // 3ad: aload 0
      // 3ae: getfield a/qk.UY [F
      // 3b1: iload 25
      // 3b3: faload
      // 3b4: fconst_0
      // 3b5: fload 22
      // 3b7: invokestatic java/lang/Math.clamp (FFF)F
      // 3ba: iload 25
      // 3bc: ifge 3ce
      // 3bf: fconst_0
      // 3c0: goto 3db
      // 3c3: ldc2_w -9061951309605645761
      // 3c6: lload 5
      // 3c8: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3cd: athrow
      // 3ce: aload 0
      // 3cf: getfield a/qk.Uu [F
      // 3d2: iload 25
      // 3d4: faload
      // 3d5: fconst_0
      // 3d6: fload 23
      // 3d8: invokestatic java/lang/Math.clamp (FFF)F
      // 3db: ldc2_w -9065527571659813799
      // 3de: lload 5
      // 3e0: invokedynamic c (Ljava/lang/Object;Ljava/lang/Object;FFJJ)V bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e5: aload 15
      // 3e7: ifnonnull 407
      // 3ea: aload 0
      // 3eb: aload 19
      // 3ed: fconst_0
      // 3ee: fconst_0
      // 3ef: ldc2_w -9065527571659813799
      // 3f2: lload 5
      // 3f4: invokedynamic c (Ljava/lang/Object;Ljava/lang/Object;FFJJ)V bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f9: goto 407
      // 3fc: ldc2_w -9061951309605645761
      // 3ff: lload 5
      // 401: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 406: athrow
      // 407: iinc 18 1
      // 40a: aload 15
      // 40c: ifnonnull 097
      // 40f: aload 0
      // 410: fload 16
      // 412: putfield a/qk.U6 F
      // 415: aload 0
      // 416: fload 17
      // 418: putfield a/qk.UW F
      // 41b: aload 0
      // 41c: fload 16
      // 41e: fload 17
      // 420: ldc2_w -9076461308665471357
      // 423: lload 5
      // 425: invokedynamic c (Ljava/lang/Object;FFJJ)V bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42a: return
      // try (26 -> 31): 32 java/lang/IllegalArgumentException
      // try (29 -> 37): 38 java/lang/IllegalArgumentException
      // try (45 -> 50): 51 java/lang/IllegalArgumentException
      // try (48 -> 56): 57 java/lang/IllegalArgumentException
      // try (78 -> 83): 84 java/lang/IllegalArgumentException
      // try (80 -> 98): 99 java/lang/IllegalArgumentException
      // try (88 -> 104): 105 java/lang/IllegalArgumentException
      // try (176 -> 183): 184 java/lang/IllegalArgumentException
      // try (179 -> 227): 228 java/lang/IllegalArgumentException
      // try (188 -> 233): 234 java/lang/IllegalArgumentException
      // try (238 -> 258): 259 java/lang/IllegalArgumentException
      // try (293 -> 297): 298 java/lang/IllegalArgumentException
      // try (296 -> 359): 360 java/lang/IllegalArgumentException
      // try (302 -> 393): 394 java/lang/IllegalArgumentException
      // try (399 -> 405): 405 java/lang/IllegalArgumentException
      // try (416 -> 420): 420 java/lang/IllegalArgumentException
      // try (434 -> 443): 444 java/lang/IllegalArgumentException
   }

   private void m(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 5
      // 003: aaload
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 3
      // 00b: dup
      // 00c: bipush 3
      // 00d: aaload
      // 00e: checkcast java/lang/Float
      // 011: invokevirtual java/lang/Float.floatValue ()F
      // 014: fstore 7
      // 016: dup
      // 017: bipush 6
      // 019: aaload
      // 01a: checkcast java/lang/Float
      // 01d: invokevirtual java/lang/Float.floatValue ()F
      // 020: fstore 9
      // 022: dup
      // 023: bipush 1
      // 024: aaload
      // 025: checkcast java/lang/Integer
      // 028: invokevirtual java/lang/Integer.intValue ()I
      // 02b: istore 6
      // 02d: dup
      // 02e: bipush 0
      // 02f: aaload
      // 030: checkcast a/qs
      // 033: astore 8
      // 035: dup
      // 036: bipush 4
      // 037: aaload
      // 038: checkcast java/lang/Float
      // 03b: invokevirtual java/lang/Float.floatValue ()F
      // 03e: fstore 5
      // 040: dup
      // 041: bipush 2
      // 042: aaload
      // 043: checkcast java/lang/Float
      // 046: invokevirtual java/lang/Float.floatValue ()F
      // 049: fstore 2
      // 04a: pop
      // 04b: getstatic a/qk.ab J
      // 04e: lload 3
      // 04f: lxor
      // 050: lstore 3
      // 051: ldc2_w 8683270608509608607
      // 054: lload 3
      // 055: invokedynamic r (JJ)[La/AY; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05a: aload 8
      // 05c: ldc2_w 8699252475026569544
      // 05f: lload 3
      // 060: invokedynamic c (Ljava/lang/Object;JJ)F bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 065: fstore 11
      // 067: astore 10
      // 069: aload 8
      // 06b: ldc2_w 8683189016515163922
      // 06e: lload 3
      // 06f: invokedynamic c (Ljava/lang/Object;JJ)F bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 074: fstore 12
      // 076: aload 0
      // 077: getfield a/qk.Ua [F
      // 07a: aload 10
      // 07c: ifnull 1d4
      // 07f: iload 6
      // 081: faload
      // 082: fconst_0
      // 083: fcmpl
      // 084: iflt 1d0
      // 087: goto 094
      // 08a: ldc2_w 8696814168948549811
      // 08d: lload 3
      // 08e: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 093: athrow
      // 094: fload 2
      // 095: aload 10
      // 097: ifnull 1da
      // 09a: goto 0a7
      // 09d: ldc2_w 8696814168948549811
      // 0a0: lload 3
      // 0a1: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a6: athrow
      // 0a7: aload 0
      // 0a8: getfield a/qk.U6 F
      // 0ab: fcmpl
      // 0ac: ifne 1d0
      // 0af: goto 0bc
      // 0b2: ldc2_w 8696814168948549811
      // 0b5: lload 3
      // 0b6: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bb: athrow
      // 0bc: fload 7
      // 0be: aload 10
      // 0c0: ifnull 1da
      // 0c3: goto 0d0
      // 0c6: ldc2_w 8696814168948549811
      // 0c9: lload 3
      // 0ca: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cf: athrow
      // 0d0: aload 0
      // 0d1: getfield a/qk.UW F
      // 0d4: fcmpl
      // 0d5: ifne 1d0
      // 0d8: goto 0e5
      // 0db: ldc2_w 8696814168948549811
      // 0de: lload 3
      // 0df: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e4: athrow
      // 0e5: fload 11
      // 0e7: aload 0
      // 0e8: getfield a/qk.Ua [F
      // 0eb: lconst_1
      // 0ec: lload 3
      // 0ed: lcmp
      // 0ee: ifgt 13c
      // 0f1: aload 10
      // 0f3: ifnull 13c
      // 0f6: goto 103
      // 0f9: ldc2_w 8696814168948549811
      // 0fc: lload 3
      // 0fd: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 102: athrow
      // 103: iload 6
      // 105: faload
      // 106: fcmpl
      // 107: ifne 143
      // 10a: goto 117
      // 10d: ldc2_w 8696814168948549811
      // 110: lload 3
      // 111: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 116: athrow
      // 117: fload 12
      // 119: aload 10
      // 11b: ifnull 1da
      // 11e: goto 12b
      // 121: ldc2_w 8696814168948549811
      // 124: lload 3
      // 125: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12a: athrow
      // 12b: aload 0
      // 12c: getfield a/qk.UE [F
      // 12f: goto 13c
      // 132: ldc2_w 8696814168948549811
      // 135: lload 3
      // 136: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13b: athrow
      // 13c: iload 6
      // 13e: faload
      // 13f: fcmpl
      // 140: ifeq 1d0
      // 143: aload 0
      // 144: getfield a/qk.UL [F
      // 147: iload 6
      // 149: fload 5
      // 14b: aload 10
      // 14d: ifnull 18b
      // 150: goto 15d
      // 153: ldc2_w 8696814168948549811
      // 156: lload 3
      // 157: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15c: athrow
      // 15d: fconst_0
      // 15e: fcmpl
      // 15f: ifle 18e
      // 162: goto 16f
      // 165: ldc2_w 8696814168948549811
      // 168: lload 3
      // 169: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16e: athrow
      // 16f: aload 0
      // 170: getfield a/qk.Ux [F
      // 173: iload 6
      // 175: faload
      // 176: fload 5
      // 178: fdiv
      // 179: fconst_0
      // 17a: fconst_1
      // 17b: invokestatic java/lang/Math.clamp (FFF)F
      // 17e: goto 18b
      // 181: ldc2_w 8696814168948549811
      // 184: lload 3
      // 185: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18a: athrow
      // 18b: goto 18f
      // 18e: fconst_0
      // 18f: fastore
      // 190: aload 0
      // 191: getfield a/qk.Uo [F
      // 194: iload 6
      // 196: fload 9
      // 198: aload 10
      // 19a: ifnull 1cb
      // 19d: fconst_0
      // 19e: fcmpl
      // 19f: ifle 1ce
      // 1a2: goto 1af
      // 1a5: ldc2_w 8696814168948549811
      // 1a8: lload 3
      // 1a9: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ae: athrow
      // 1af: aload 0
      // 1b0: getfield a/qk.UA [F
      // 1b3: iload 6
      // 1b5: faload
      // 1b6: fload 9
      // 1b8: fdiv
      // 1b9: fconst_0
      // 1ba: fconst_1
      // 1bb: invokestatic java/lang/Math.clamp (FFF)F
      // 1be: goto 1cb
      // 1c1: ldc2_w 8696814168948549811
      // 1c4: lload 3
      // 1c5: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ca: athrow
      // 1cb: goto 1cf
      // 1ce: fconst_0
      // 1cf: fastore
      // 1d0: aload 0
      // 1d1: getfield a/qk.UL [F
      // 1d4: iload 6
      // 1d6: faload
      // 1d7: fload 5
      // 1d9: fmul
      // 1da: fstore 13
      // 1dc: aload 0
      // 1dd: getfield a/qk.Uo [F
      // 1e0: iload 6
      // 1e2: faload
      // 1e3: fload 9
      // 1e5: fmul
      // 1e6: fstore 14
      // 1e8: aload 0
      // 1e9: aload 10
      // 1eb: lconst_0
      // 1ec: lload 3
      // 1ed: lcmp
      // 1ee: ifge 281
      // 1f1: ifnull 24b
      // 1f4: aload 8
      // 1f6: fload 13
      // 1f8: fload 14
      // 1fa: ldc2_w 8700100808343549653
      // 1fd: lload 3
      // 1fe: invokedynamic c (Ljava/lang/Object;Ljava/lang/Object;FFJJ)V bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 203: aload 0
      // 204: lconst_1
      // 205: lload 3
      // 206: lcmp
      // 207: ifge 23e
      // 20a: getfield a/qk.Ua [F
      // 20d: iload 6
      // 20f: faload
      // 210: fconst_0
      // 211: fcmpl
      // 212: ifge 23d
      // 215: goto 222
      // 218: ldc2_w 8696814168948549811
      // 21b: lload 3
      // 21c: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 221: athrow
      // 222: aload 8
      // 224: ldc2_w 8684785521547530080
      // 227: lload 3
      // 228: invokedynamic c (Ljava/lang/Object;JJ)Z bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22d: ifne 28a
      // 230: goto 23d
      // 233: ldc2_w 8696814168948549811
      // 236: lload 3
      // 237: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23c: athrow
      // 23d: aload 0
      // 23e: goto 24b
      // 241: ldc2_w 8696814168948549811
      // 244: lload 3
      // 245: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24a: athrow
      // 24b: iload 6
      // 24d: fload 13
      // 24f: fload 14
      // 251: fload 11
      // 253: fload 12
      // 255: bipush 5
      // 256: anewarray 206
      // 259: dup_x1
      // 25a: swap
      // 25b: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 25e: bipush 4
      // 25f: swap
      // 260: aastore
      // 261: dup_x1
      // 262: swap
      // 263: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 266: bipush 3
      // 267: swap
      // 268: aastore
      // 269: dup_x1
      // 26a: swap
      // 26b: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 26e: bipush 2
      // 26f: swap
      // 270: aastore
      // 271: dup_x1
      // 272: swap
      // 273: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 276: bipush 1
      // 277: swap
      // 278: aastore
      // 279: dup_x1
      // 27a: swap
      // 27b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 27e: bipush 0
      // 27f: swap
      // 280: aastore
      // 281: ldc2_w 8683466662303135147
      // 284: lload 3
      // 285: invokedynamic c (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28a: return
      // try (61 -> 70): 71 java/lang/IllegalArgumentException
      // try (65 -> 78): 79 java/lang/IllegalArgumentException
      // try (75 -> 87): 88 java/lang/IllegalArgumentException
      // try (83 -> 95): 96 java/lang/IllegalArgumentException
      // try (92 -> 104): 105 java/lang/IllegalArgumentException
      // try (100 -> 118): 119 java/lang/IllegalArgumentException
      // try (109 -> 127): 128 java/lang/IllegalArgumentException
      // try (123 -> 135): 136 java/lang/IllegalArgumentException
      // try (132 -> 142): 143 java/lang/IllegalArgumentException
      // try (147 -> 157): 158 java/lang/IllegalArgumentException
      // try (151 -> 165): 166 java/lang/IllegalArgumentException
      // try (162 -> 179): 180 java/lang/IllegalArgumentException
      // try (186 -> 196): 197 java/lang/IllegalArgumentException
      // try (193 -> 210): 211 java/lang/IllegalArgumentException
      // try (232 -> 256): 257 java/lang/IllegalArgumentException
      // try (239 -> 266): 267 java/lang/IllegalArgumentException
      // try (261 -> 272): 273 java/lang/IllegalArgumentException
   }

   private void Q(Object[] var1) {
      float var3 = (Float)var1[1];
      float var5 = (Float)var1[2];
      float var4 = (Float)var1[4];
      int var6 = (Integer)var1[0];
      float var2 = (Float)var1[3];
      this.Ux[var6] = var3;
      this.UA[var6] = var5;
      this.Ua[var6] = var2;
      this.UE[var6] = var4;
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
      // 002: bipush 0
      // 003: aaload
      // 004: checkcast a/CFK
      // 007: astore 2
      // 008: dup
      // 009: bipush 1
      // 00a: aaload
      // 00b: checkcast java/lang/Long
      // 00e: invokevirtual java/lang/Long.longValue ()J
      // 011: lstore 3
      // 012: pop
      // 013: getstatic a/qk.ab J
      // 016: lload 3
      // 017: lxor
      // 018: lstore 3
      // 019: lload 3
      // 01a: dup2
      // 01b: ldc2_w 110635823410092
      // 01e: lxor
      // 01f: lstore 5
      // 021: dup2
      // 022: ldc2_w 71979988384606
      // 025: lxor
      // 026: lstore 7
      // 028: dup2
      // 029: ldc2_w 82970059967411
      // 02c: lxor
      // 02d: lstore 9
      // 02f: pop2
      // 030: ldc2_w -5190290019827061274
      // 033: lload 3
      // 034: invokedynamic r (JJ)[La/AY; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 039: astore 11
      // 03b: aload 2
      // 03c: aload 11
      // 03e: ifnull 08e
      // 041: ldc2_w -5188666183430018909
      // 044: lload 3
      // 045: invokedynamic c (Ljava/lang/Object;JJ)La/fS; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04a: ldc2_w -5203365817449761643
      // 04d: lload 3
      // 04e: invokedynamic L (JJ)La/fS; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 053: if_acmpne 08d
      // 056: goto 063
      // 059: ldc2_w -5203904638184658998
      // 05c: lload 3
      // 05d: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 062: athrow
      // 063: aload 0
      // 064: aload 2
      // 065: lload 7
      // 067: bipush 2
      // 068: anewarray 206
      // 06b: dup_x2
      // 06c: dup_x2
      // 06d: pop
      // 06e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 071: bipush 1
      // 072: swap
      // 073: aastore
      // 074: dup_x1
      // 075: swap
      // 076: bipush 0
      // 077: swap
      // 078: aastore
      // 079: ldc2_w -5190609069121312177
      // 07c: lload 3
      // 07d: invokedynamic c (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 082: return
      // 083: ldc2_w -5203904638184658998
      // 086: lload 3
      // 087: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08c: athrow
      // 08d: aload 2
      // 08e: ldc2_w -5188666183430018909
      // 091: lload 3
      // 092: invokedynamic c (Ljava/lang/Object;JJ)La/fS; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 097: ldc2_w -5192048554420678607
      // 09a: lload 3
      // 09b: invokedynamic L (JJ)La/fS; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a0: if_acmpeq 0ae
      // 0a3: return
      // 0a4: ldc2_w -5203904638184658998
      // 0a7: lload 3
      // 0a8: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ad: athrow
      // 0ae: aload 0
      // 0af: aload 2
      // 0b0: ldc2_w -5189206197170987335
      // 0b3: lload 3
      // 0b4: invokedynamic c (Ljava/lang/Object;JJ)La/OB; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b9: lload 5
      // 0bb: dup2_x1
      // 0bc: pop2
      // 0bd: bipush 2
      // 0be: anewarray 206
      // 0c1: dup_x1
      // 0c2: swap
      // 0c3: bipush 1
      // 0c4: swap
      // 0c5: aastore
      // 0c6: dup_x2
      // 0c7: dup_x2
      // 0c8: pop
      // 0c9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0cc: bipush 0
      // 0cd: swap
      // 0ce: aastore
      // 0cf: ldc2_w -5191912626624568476
      // 0d2: lload 3
      // 0d3: invokedynamic c (Ljava/lang/Object;Ljava/lang/Object;JJ)La/qs; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d8: astore 12
      // 0da: aload 12
      // 0dc: lload 3
      // 0dd: lconst_0
      // 0de: lcmp
      // 0df: ifle 0f9
      // 0e2: aload 11
      // 0e4: ifnull 0f9
      // 0e7: ifnull 154
      // 0ea: goto 0f7
      // 0ed: ldc2_w -5203904638184658998
      // 0f0: lload 3
      // 0f1: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f6: athrow
      // 0f7: aload 12
      // 0f9: aload 11
      // 0fb: lload 3
      // 0fc: ldc2_w 1630217830530424832
      // 0ff: lcmp
      // 100: ifge 130
      // 103: ifnull 12e
      // 106: ldc2_w -5192211641580708814
      // 109: lload 3
      // 10a: invokedynamic c (Ljava/lang/Object;JJ)Z bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10f: ifeq 154
      // 112: goto 11f
      // 115: ldc2_w -5203904638184658998
      // 118: lload 3
      // 119: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11e: athrow
      // 11f: aload 12
      // 121: goto 12e
      // 124: ldc2_w -5203904638184658998
      // 127: lload 3
      // 128: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12d: athrow
      // 12e: aload 11
      // 130: lload 3
      // 131: ldc2_w -5818696956314364644
      // 134: lcmp
      // 135: ifle 17f
      // 138: ifnull 167
      // 13b: ldc2_w -5205577904866497188
      // 13e: lload 3
      // 13f: invokedynamic c (Ljava/lang/Object;JJ)Z bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 144: ifeq 15f
      // 147: goto 154
      // 14a: ldc2_w -5203904638184658998
      // 14d: lload 3
      // 14e: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 153: athrow
      // 154: return
      // 155: ldc2_w -5203904638184658998
      // 158: lload 3
      // 159: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15e: athrow
      // 15f: aload 0
      // 160: aload 12
      // 162: putfield a/qk.Uy La/qs;
      // 165: aload 12
      // 167: bipush 1
      // 168: lload 9
      // 16a: bipush 2
      // 16b: anewarray 206
      // 16e: dup_x2
      // 16f: dup_x2
      // 170: pop
      // 171: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 174: bipush 1
      // 175: swap
      // 176: aastore
      // 177: dup_x1
      // 178: swap
      // 179: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 17c: bipush 0
      // 17d: swap
      // 17e: aastore
      // 17f: ldc2_w -5190449097582942736
      // 182: lload 3
      // 183: invokedynamic c (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 188: aload 0
      // 189: aload 2
      // 18a: ldc2_w -5205275796157948638
      // 18d: lload 3
      // 18e: invokedynamic c (Ljava/lang/Object;JJ)F bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 193: aload 12
      // 195: ldc2_w -5188491170982259543
      // 198: lload 3
      // 199: invokedynamic c (Ljava/lang/Object;JJ)F bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19e: fsub
      // 19f: putfield a/qk.UH F
      // 1a2: aload 0
      // 1a3: aload 2
      // 1a4: ldc2_w -5203614228615668948
      // 1a7: lload 3
      // 1a8: invokedynamic c (Ljava/lang/Object;JJ)F bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ad: aload 12
      // 1af: ldc2_w -5190497103669464958
      // 1b2: lload 3
      // 1b3: invokedynamic c (Ljava/lang/Object;JJ)F bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b8: fsub
      // 1b9: putfield a/qk.Uv F
      // 1bc: aload 0
      // 1bd: aload 12
      // 1bf: ldc2_w -5188491170982259543
      // 1c2: lload 3
      // 1c3: invokedynamic c (Ljava/lang/Object;JJ)F bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c8: putfield a/qk.UP F
      // 1cb: aload 0
      // 1cc: aload 12
      // 1ce: ldc2_w -5190497103669464958
      // 1d1: lload 3
      // 1d2: invokedynamic c (Ljava/lang/Object;JJ)F bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d7: putfield a/qk.UR F
      // 1da: aload 2
      // 1db: ldc2_w -5204079040440390224
      // 1de: lload 3
      // 1df: invokedynamic c (Ljava/lang/Object;JJ)V bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e4: aload 2
      // 1e5: ldc2_w -5204334391797619258
      // 1e8: lload 3
      // 1e9: invokedynamic c (Ljava/lang/Object;JJ)V bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ee: aload 2
      // 1ef: ldc2_w -5188714798810255991
      // 1f2: lload 3
      // 1f3: invokedynamic c (Ljava/lang/Object;JJ)V bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f8: return
      // try (35 -> 45): 46 java/lang/IllegalArgumentException
      // try (38 -> 71): 71 java/lang/IllegalArgumentException
      // try (76 -> 84): 84 java/lang/IllegalArgumentException
      // try (114 -> 122): 123 java/lang/IllegalArgumentException
      // try (128 -> 138): 139 java/lang/IllegalArgumentException
      // try (134 -> 144): 145 java/lang/IllegalArgumentException
      // try (149 -> 159): 160 java/lang/IllegalArgumentException
      // try (155 -> 165): 165 java/lang/IllegalArgumentException
   }

   private void R(Object[] param1) {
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
      // 00e: checkcast a/CFK
      // 011: astore 2
      // 012: pop
      // 013: getstatic a/qk.ab J
      // 016: lload 3
      // 017: lxor
      // 018: lstore 3
      // 019: lload 3
      // 01a: dup2
      // 01b: ldc2_w 115035492548766
      // 01e: lxor
      // 01f: lstore 5
      // 021: pop2
      // 022: ldc2_w 2074592320542230228
      // 025: lload 3
      // 026: invokedynamic r (JJ)[La/AY; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02b: aload 0
      // 02c: aload 2
      // 02d: ldc2_w 2075649760253031819
      // 030: lload 3
      // 031: invokedynamic c (Ljava/lang/Object;JJ)La/OB; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 036: lload 5
      // 038: dup2_x1
      // 039: pop2
      // 03a: bipush 2
      // 03b: anewarray 206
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
      // 04c: ldc2_w 2071817430903212118
      // 04f: lload 3
      // 050: invokedynamic c (Ljava/lang/Object;Ljava/lang/Object;JJ)La/qs; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 055: astore 8
      // 057: astore 7
      // 059: aload 8
      // 05b: aload 7
      // 05d: ifnull 103
      // 060: ifnull 0ec
      // 063: goto 070
      // 066: ldc2_w 2087990504894582008
      // 069: lload 3
      // 06a: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06f: athrow
      // 070: aload 8
      // 072: lload 3
      // 073: ldc2_w -2009567656952857905
      // 076: lcmp
      // 077: ifle 103
      // 07a: aload 7
      // 07c: ifnull 103
      // 07f: goto 08c
      // 082: ldc2_w 2087990504894582008
      // 085: lload 3
      // 086: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08b: athrow
      // 08c: ldc2_w 2072644311583864576
      // 08f: lload 3
      // 090: invokedynamic c (Ljava/lang/Object;JJ)Z bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 095: ifeq 0ec
      // 098: goto 0a5
      // 09b: ldc2_w 2087990504894582008
      // 09e: lload 3
      // 09f: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a4: athrow
      // 0a5: aload 0
      // 0a6: getfield a/qk.Uw La/e3;
      // 0a9: aload 8
      // 0ab: ldc2_w 2085606320886433437
      // 0ae: lload 3
      // 0af: invokedynamic V (Ljava/lang/Object;JJ)La/Mo; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b4: ldc2_w 2074129393140155171
      // 0b7: lload 3
      // 0b8: invokedynamic c (Ljava/lang/Object;JJ)I bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bd: ldc2_w 2085521440216621631
      // 0c0: lload 3
      // 0c1: invokedynamic c (Ljava/lang/Object;IJJ)V bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c6: aload 7
      // 0c8: aload 2
      // 0c9: ldc2_w 2086417259232906996
      // 0cc: lload 3
      // 0cd: invokedynamic c (Ljava/lang/Object;JJ)V bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d2: aload 2
      // 0d3: ldc2_w 2076149949380527803
      // 0d6: lload 3
      // 0d7: invokedynamic c (Ljava/lang/Object;JJ)V bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dc: ifnonnull 135
      // 0df: goto 0ec
      // 0e2: ldc2_w 2087990504894582008
      // 0e5: lload 3
      // 0e6: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0eb: athrow
      // 0ec: aload 2
      // 0ed: ldc2_w 2075649760253031819
      // 0f0: lload 3
      // 0f1: invokedynamic c (Ljava/lang/Object;JJ)La/OB; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f6: goto 103
      // 0f9: ldc2_w 2087990504894582008
      // 0fc: lload 3
      // 0fd: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 102: athrow
      // 103: aload 0
      // 104: if_acmpne 135
      // 107: aload 0
      // 108: getfield a/qk.Uw La/e3;
      // 10b: aload 2
      // 10c: ldc2_w 2085493445984433680
      // 10f: lload 3
      // 110: invokedynamic c (Ljava/lang/Object;JJ)F bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 115: aload 2
      // 116: ldc2_w 2088263322287632414
      // 119: lload 3
      // 11a: invokedynamic c (Ljava/lang/Object;JJ)F bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11f: ldc2_w 2072153633265416997
      // 122: lload 3
      // 123: invokedynamic c (Ljava/lang/Object;FFJJ)V bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 128: goto 135
      // 12b: ldc2_w 2087990504894582008
      // 12e: lload 3
      // 12f: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 134: athrow
      // 135: return
      // try (53 -> 57): 58 java/lang/IllegalArgumentException
      // try (56 -> 69): 70 java/lang/IllegalArgumentException
      // try (62 -> 78): 79 java/lang/IllegalArgumentException
      // try (74 -> 105): 106 java/lang/IllegalArgumentException
      // try (83 -> 114): 115 java/lang/IllegalArgumentException
      // try (119 -> 134): 135 java/lang/IllegalArgumentException
   }

   private void D(Object[] var1) {
      long var3 = (Long)var1[0];
      float var5 = (Float)var1[2];
      float var2 = (Float)var1[1];
      var3 = ab ^ var3;
      long var6 = var3 ^ 54150349911583L;
      long var8 = var3 ^ 22345053776992L;
      AY[] var10000 = d<"r">(9058739914570278825L, var3);
      qs var11 = Objects.requireNonNull(this.Uy);
      AY[] var10 = var10000;
      float var12 = Math.max(0.0F, d<"c">(this, 9047314236813385265L, var3) - d<"c">(var11, 9047664997206228094L, var3));
      var10000 = var10;
      float var13 = Math.max(0.0F, d<"c">(this, 9059345305400936487L, var3) - d<"c">(var11, 9058661958263681572L, var3));
      float var14 = Math.clamp(var2 - this.UH, 0.0F, var12);
      float var15 = Math.clamp(var5 - this.Uv, 0.0F, var13);

      label26: {
         label25: {
            try {
               if (var10000 == null) {
                  return;
               }

               var19 = this;
               if (0L > var3) {
                  break label26;
               }

               this.UX = b<"u">(8376, 6678798629188195475L ^ var3);
               if (!this.Ub) {
                  break label25;
               }
            } catch (IllegalArgumentException var16) {
               throw d<"r">(var16, 9045335821951970693L, var3);
            }

            float var10003 = d<"c">(var11, 9047664997206228094L, var3);
            Object[] var10007 = new Object[]{null, null, null, var11, var8};
            var10007[2] = var10003;
            var10007[1] = var14;
            var10007[0] = true;
            var14 = Math.clamp(d<"c">(this, var10007, 9045671012253952221L, var3), 0.0F, var12);
            var10003 = d<"c">(var11, 9058661958263681572L, var3);
            var10007 = new Object[]{null, null, null, var11, var8};
            var10007[2] = var10003;
            var10007[1] = var15;
            var10007[0] = false;
            var15 = Math.clamp(d<"c">(this, var10007, 9045671012253952221L, var3), 0.0F, var13);
         }

         this.UP = var14;
         this.UR = var15;
         d<"c">(this, 9059675841574007566L, var3);
         var19 = this;
      }

      d<"c">(var19, new Object[]{var6}, 9047456452225929378L, var3);
   }

   private void P(Object[] param1) {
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
      // 00c: getstatic a/qk.ab J
      // 00f: lload 2
      // 010: lxor
      // 011: lstore 2
      // 012: lload 2
      // 013: dup2
      // 014: ldc2_w 2070407428226
      // 017: lxor
      // 018: lstore 4
      // 01a: dup2
      // 01b: ldc2_w 63826544386421
      // 01e: lxor
      // 01f: lstore 6
      // 021: dup2
      // 022: ldc2_w 3181616926561
      // 025: lxor
      // 026: lstore 8
      // 028: pop2
      // 029: ldc2_w 344851024972242647
      // 02c: lload 2
      // 02d: invokedynamic r (JJ)[La/AY; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 032: aload 0
      // 033: getfield a/qk.Uy La/qs;
      // 036: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 039: checkcast a/qs
      // 03c: astore 11
      // 03e: astore 10
      // 040: aload 0
      // 041: aconst_null
      // 042: putfield a/qk.Uy La/qs;
      // 045: aload 11
      // 047: bipush 0
      // 048: lload 4
      // 04a: bipush 2
      // 04b: anewarray 206
      // 04e: dup_x2
      // 04f: dup_x2
      // 050: pop
      // 051: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 054: bipush 1
      // 055: swap
      // 056: aastore
      // 057: dup_x1
      // 058: swap
      // 059: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 05c: bipush 0
      // 05d: swap
      // 05e: aastore
      // 05f: ldc2_w 344130218208253633
      // 062: lload 2
      // 063: invokedynamic c (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 068: aload 0
      // 069: sipush 8376
      // 06c: ldc2_w 6678812051048738285
      // 06f: lload 2
      // 070: lxor
      // 071: invokedynamic u (IJ)I bsm=a/qk.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 076: putfield a/qk.UX I
      // 079: aload 0
      // 07a: sipush 4968
      // 07d: ldc2_w 7092060775180574267
      // 080: lload 2
      // 081: lxor
      // 082: invokedynamic u (IJ)I bsm=a/qk.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 087: putfield a/qk.U3 Z
      // 08a: aload 0
      // 08b: lload 8
      // 08d: bipush 1
      // 08e: anewarray 206
      // 091: dup_x2
      // 092: dup_x2
      // 093: pop
      // 094: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 097: bipush 0
      // 098: swap
      // 099: aastore
      // 09a: ldc2_w 356125692297308636
      // 09d: lload 2
      // 09e: invokedynamic c (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a3: fconst_0
      // 0a4: aload 0
      // 0a5: ldc2_w 355986156781037391
      // 0a8: lload 2
      // 0a9: invokedynamic c (Ljava/lang/Object;JJ)F bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ae: aload 11
      // 0b0: ldc2_w 356330534815466752
      // 0b3: lload 2
      // 0b4: invokedynamic c (Ljava/lang/Object;JJ)F bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b9: fsub
      // 0ba: invokestatic java/lang/Math.max (FF)F
      // 0bd: fstore 12
      // 0bf: fconst_0
      // 0c0: aload 0
      // 0c1: ldc2_w 344368508844241241
      // 0c4: lload 2
      // 0c5: invokedynamic c (Ljava/lang/Object;JJ)F bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ca: aload 11
      // 0cc: ldc2_w 344779176040844122
      // 0cf: lload 2
      // 0d0: invokedynamic c (Ljava/lang/Object;JJ)F bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d5: fsub
      // 0d6: invokestatic java/lang/Math.max (FF)F
      // 0d9: fstore 13
      // 0db: fload 12
      // 0dd: aload 10
      // 0df: ifnull 10f
      // 0e2: fconst_0
      // 0e3: lload 2
      // 0e4: lconst_1
      // 0e5: lcmp
      // 0e6: iflt 10e
      // 0e9: fcmpl
      // 0ea: ifne 108
      // 0ed: goto 0fa
      // 0f0: ldc2_w 358404345289200891
      // 0f3: lload 2
      // 0f4: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f9: athrow
      // 0fa: fconst_0
      // 0fb: goto 114
      // 0fe: ldc2_w 358404345289200891
      // 101: lload 2
      // 102: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 107: athrow
      // 108: aload 0
      // 109: getfield a/qk.UP F
      // 10c: fload 12
      // 10e: fdiv
      // 10f: fconst_0
      // 110: fconst_1
      // 111: invokestatic java/lang/Math.clamp (FFF)F
      // 114: fstore 14
      // 116: fload 13
      // 118: aload 10
      // 11a: ifnull 14c
      // 11d: fconst_0
      // 11e: ldc2_w 6624183769200831884
      // 121: lload 2
      // 122: lcmp
      // 123: ifle 14b
      // 126: fcmpl
      // 127: ifne 145
      // 12a: goto 137
      // 12d: ldc2_w 358404345289200891
      // 130: lload 2
      // 131: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 136: athrow
      // 137: fconst_0
      // 138: goto 151
      // 13b: ldc2_w 358404345289200891
      // 13e: lload 2
      // 13f: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 144: athrow
      // 145: aload 0
      // 146: getfield a/qk.UR F
      // 149: fload 13
      // 14b: fdiv
      // 14c: fconst_0
      // 14d: fconst_1
      // 14e: invokestatic java/lang/Math.clamp (FFF)F
      // 151: fstore 15
      // 153: aload 11
      // 155: ldc2_w 356568808992071326
      // 158: lload 2
      // 159: invokedynamic V (Ljava/lang/Object;JJ)La/Mo; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15e: ldc2_w 345527193890904864
      // 161: lload 2
      // 162: invokedynamic c (Ljava/lang/Object;JJ)I bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 167: istore 16
      // 169: aload 0
      // 16a: iload 16
      // 16c: fload 14
      // 16e: fload 15
      // 170: ldc2_w 343592162824536230
      // 173: lload 2
      // 174: invokedynamic c (Ljava/lang/Object;IFFJJ)V bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 179: aload 0
      // 17a: aload 0
      // 17b: lload 6
      // 17d: iload 16
      // 17f: bipush 2
      // 180: anewarray 206
      // 183: dup_x1
      // 184: swap
      // 185: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 188: bipush 1
      // 189: swap
      // 18a: aastore
      // 18b: dup_x2
      // 18c: dup_x2
      // 18d: pop
      // 18e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 191: bipush 0
      // 192: swap
      // 193: aastore
      // 194: ldc2_w 357583139498109313
      // 197: lload 2
      // 198: invokedynamic c (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19d: fload 14
      // 19f: fload 12
      // 1a1: fmul
      // 1a2: fload 15
      // 1a4: fload 13
      // 1a6: fmul
      // 1a7: aload 11
      // 1a9: ldc2_w 356330534815466752
      // 1ac: lload 2
      // 1ad: invokedynamic c (Ljava/lang/Object;JJ)F bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b2: aload 11
      // 1b4: ldc2_w 344779176040844122
      // 1b7: lload 2
      // 1b8: invokedynamic c (Ljava/lang/Object;JJ)F bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bd: bipush 5
      // 1be: anewarray 206
      // 1c1: dup_x1
      // 1c2: swap
      // 1c3: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 1c6: bipush 4
      // 1c7: swap
      // 1c8: aastore
      // 1c9: dup_x1
      // 1ca: swap
      // 1cb: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 1ce: bipush 3
      // 1cf: swap
      // 1d0: aastore
      // 1d1: dup_x1
      // 1d2: swap
      // 1d3: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 1d6: bipush 2
      // 1d7: swap
      // 1d8: aastore
      // 1d9: dup_x1
      // 1da: swap
      // 1db: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 1de: bipush 1
      // 1df: swap
      // 1e0: aastore
      // 1e1: dup_x1
      // 1e2: swap
      // 1e3: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1e6: bipush 0
      // 1e7: swap
      // 1e8: aastore
      // 1e9: ldc2_w 345046947870935523
      // 1ec: lload 2
      // 1ed: invokedynamic c (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f2: aload 0
      // 1f3: getfield a/qk.Uw La/e3;
      // 1f6: iload 16
      // 1f8: fload 14
      // 1fa: fload 15
      // 1fc: ldc2_w 343300556391241911
      // 1ff: lload 2
      // 200: invokedynamic c (Ljava/lang/Object;IFFJJ)V bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 205: return
      // try (111 -> 121): 122 java/lang/IllegalArgumentException
      // try (114 -> 128): 128 java/lang/IllegalArgumentException
      // try (140 -> 150): 151 java/lang/IllegalArgumentException
      // try (143 -> 157): 157 java/lang/IllegalArgumentException
   }

   private float N(Object[] param1) {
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
      // 004: checkcast a/qs
      // 007: astore 7
      // 009: dup
      // 00a: bipush 4
      // 00b: aaload
      // 00c: checkcast java/lang/Long
      // 00f: invokevirtual java/lang/Long.longValue ()J
      // 012: lstore 5
      // 014: dup
      // 015: bipush 2
      // 016: aaload
      // 017: checkcast java/lang/Float
      // 01a: invokevirtual java/lang/Float.floatValue ()F
      // 01d: fstore 3
      // 01e: dup
      // 01f: bipush 0
      // 020: aaload
      // 021: checkcast java/lang/Boolean
      // 024: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 027: istore 4
      // 029: dup
      // 02a: bipush 1
      // 02b: aaload
      // 02c: checkcast java/lang/Float
      // 02f: invokevirtual java/lang/Float.floatValue ()F
      // 032: fstore 2
      // 033: pop
      // 034: getstatic a/qk.ab J
      // 037: lload 5
      // 039: lxor
      // 03a: lstore 5
      // 03c: lload 5
      // 03e: dup2
      // 03f: ldc2_w 71299657372714
      // 042: lxor
      // 043: lstore 8
      // 045: pop2
      // 046: ldc2_w -9098605160638194779
      // 049: lload 5
      // 04b: invokedynamic r (JJ)[La/AY; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 050: astore 10
      // 052: iload 4
      // 054: ifeq 070
      // 057: aload 0
      // 058: ldc2_w -9114479188368530883
      // 05b: lload 5
      // 05d: invokedynamic c (Ljava/lang/Object;JJ)F bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 062: goto 07b
      // 065: ldc2_w -9112149682312523383
      // 068: lload 5
      // 06a: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06f: athrow
      // 070: aload 0
      // 071: ldc2_w -9100337048329096149
      // 074: lload 5
      // 076: invokedynamic c (Ljava/lang/Object;JJ)F bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07b: fstore 11
      // 07d: aload 0
      // 07e: fload 2
      // 07f: putfield a/qk.Ur F
      // 082: aload 0
      // 083: ldc_w Infinity
      // 086: putfield a/qk.UG F
      // 089: aload 0
      // 08a: iload 4
      // 08c: ldc 10.0
      // 08e: fload 2
      // 08f: fload 3
      // 090: lload 8
      // 092: bipush 5
      // 093: anewarray 206
      // 096: dup_x2
      // 097: dup_x2
      // 098: pop
      // 099: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 09c: bipush 4
      // 09d: swap
      // 09e: aastore
      // 09f: dup_x1
      // 0a0: swap
      // 0a1: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0a4: bipush 3
      // 0a5: swap
      // 0a6: aastore
      // 0a7: dup_x1
      // 0a8: swap
      // 0a9: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0ac: bipush 2
      // 0ad: swap
      // 0ae: aastore
      // 0af: dup_x1
      // 0b0: swap
      // 0b1: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0b4: bipush 1
      // 0b5: swap
      // 0b6: aastore
      // 0b7: dup_x1
      // 0b8: swap
      // 0b9: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 0bc: bipush 0
      // 0bd: swap
      // 0be: aastore
      // 0bf: ldc2_w -9099445139000050156
      // 0c2: lload 5
      // 0c4: invokedynamic c (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c9: aload 0
      // 0ca: iload 4
      // 0cc: fload 11
      // 0ce: ldc 10.0
      // 0d0: fsub
      // 0d1: fload 2
      // 0d2: fload 3
      // 0d3: lload 8
      // 0d5: bipush 5
      // 0d6: anewarray 206
      // 0d9: dup_x2
      // 0da: dup_x2
      // 0db: pop
      // 0dc: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0df: bipush 4
      // 0e0: swap
      // 0e1: aastore
      // 0e2: dup_x1
      // 0e3: swap
      // 0e4: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0e7: bipush 3
      // 0e8: swap
      // 0e9: aastore
      // 0ea: dup_x1
      // 0eb: swap
      // 0ec: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0ef: bipush 2
      // 0f0: swap
      // 0f1: aastore
      // 0f2: dup_x1
      // 0f3: swap
      // 0f4: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0f7: bipush 1
      // 0f8: swap
      // 0f9: aastore
      // 0fa: dup_x1
      // 0fb: swap
      // 0fc: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 0ff: bipush 0
      // 100: swap
      // 101: aastore
      // 102: ldc2_w -9099445139000050156
      // 105: lload 5
      // 107: invokedynamic c (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10c: aload 0
      // 10d: iload 4
      // 10f: fload 11
      // 111: ldc_w 0.5
      // 114: fmul
      // 115: fload 2
      // 116: fload 3
      // 117: lload 8
      // 119: bipush 5
      // 11a: anewarray 206
      // 11d: dup_x2
      // 11e: dup_x2
      // 11f: pop
      // 120: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 123: bipush 4
      // 124: swap
      // 125: aastore
      // 126: dup_x1
      // 127: swap
      // 128: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 12b: bipush 3
      // 12c: swap
      // 12d: aastore
      // 12e: dup_x1
      // 12f: swap
      // 130: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 133: bipush 2
      // 134: swap
      // 135: aastore
      // 136: dup_x1
      // 137: swap
      // 138: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 13b: bipush 1
      // 13c: swap
      // 13d: aastore
      // 13e: dup_x1
      // 13f: swap
      // 140: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 143: bipush 0
      // 144: swap
      // 145: aastore
      // 146: ldc2_w -9099445139000050156
      // 149: lload 5
      // 14b: invokedynamic c (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 150: aload 0
      // 151: iload 4
      // 153: fload 11
      // 155: ldc_w 0.25
      // 158: fmul
      // 159: fload 2
      // 15a: fload 3
      // 15b: lload 8
      // 15d: bipush 5
      // 15e: anewarray 206
      // 161: dup_x2
      // 162: dup_x2
      // 163: pop
      // 164: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 167: bipush 4
      // 168: swap
      // 169: aastore
      // 16a: dup_x1
      // 16b: swap
      // 16c: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 16f: bipush 3
      // 170: swap
      // 171: aastore
      // 172: dup_x1
      // 173: swap
      // 174: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 177: bipush 2
      // 178: swap
      // 179: aastore
      // 17a: dup_x1
      // 17b: swap
      // 17c: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 17f: bipush 1
      // 180: swap
      // 181: aastore
      // 182: dup_x1
      // 183: swap
      // 184: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 187: bipush 0
      // 188: swap
      // 189: aastore
      // 18a: ldc2_w -9099445139000050156
      // 18d: lload 5
      // 18f: invokedynamic c (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 194: aload 0
      // 195: iload 4
      // 197: fload 11
      // 199: ldc_w 0.75
      // 19c: fmul
      // 19d: fload 2
      // 19e: fload 3
      // 19f: lload 8
      // 1a1: bipush 5
      // 1a2: anewarray 206
      // 1a5: dup_x2
      // 1a6: dup_x2
      // 1a7: pop
      // 1a8: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1ab: bipush 4
      // 1ac: swap
      // 1ad: aastore
      // 1ae: dup_x1
      // 1af: swap
      // 1b0: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 1b3: bipush 3
      // 1b4: swap
      // 1b5: aastore
      // 1b6: dup_x1
      // 1b7: swap
      // 1b8: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 1bb: bipush 2
      // 1bc: swap
      // 1bd: aastore
      // 1be: dup_x1
      // 1bf: swap
      // 1c0: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 1c3: bipush 1
      // 1c4: swap
      // 1c5: aastore
      // 1c6: dup_x1
      // 1c7: swap
      // 1c8: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 1cb: bipush 0
      // 1cc: swap
      // 1cd: aastore
      // 1ce: ldc2_w -9099445139000050156
      // 1d1: lload 5
      // 1d3: invokedynamic c (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d8: bipush 0
      // 1d9: istore 12
      // 1db: iload 12
      // 1dd: aload 0
      // 1de: ldc2_w -9100291347610814791
      // 1e1: lload 5
      // 1e3: invokedynamic c (Ljava/lang/Object;JJ)I bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e8: if_icmpge 3a5
      // 1eb: aload 10
      // 1ed: ifnull 3de
      // 1f0: aload 0
      // 1f1: iload 12
      // 1f3: ldc2_w -9114763648520557348
      // 1f6: lload 5
      // 1f8: invokedynamic c (Ljava/lang/Object;IJJ)La/OB; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fd: astore 14
      // 1ff: aload 10
      // 201: ifnull 3a0
      // 204: aload 14
      // 206: instanceof a/qs
      // 209: ifeq 39d
      // 20c: goto 21a
      // 20f: ldc2_w -9112149682312523383
      // 212: lload 5
      // 214: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 219: athrow
      // 21a: aload 14
      // 21c: checkcast a/qs
      // 21f: astore 13
      // 221: aload 10
      // 223: lload 5
      // 225: lconst_1
      // 226: lcmp
      // 227: ifle 3a2
      // 22a: ifnull 3a0
      // 22d: aload 13
      // 22f: aload 7
      // 231: if_acmpeq 39d
      // 234: goto 242
      // 237: ldc2_w -9112149682312523383
      // 23a: lload 5
      // 23c: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 241: athrow
      // 242: aload 13
      // 244: ldc2_w -9101019016582714767
      // 247: lload 5
      // 249: invokedynamic c (Ljava/lang/Object;JJ)Z bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24e: lload 5
      // 250: lconst_0
      // 251: lcmp
      // 252: iflt 27b
      // 255: aload 10
      // 257: ifnull 27b
      // 25a: goto 268
      // 25d: ldc2_w -9112149682312523383
      // 260: lload 5
      // 262: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 267: athrow
      // 268: ifeq 39d
      // 26b: goto 279
      // 26e: ldc2_w -9112149682312523383
      // 271: lload 5
      // 273: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 278: athrow
      // 279: iload 4
      // 27b: ifeq 298
      // 27e: aload 13
      // 280: ldc2_w -9097862041930685718
      // 283: lload 5
      // 285: invokedynamic c (Ljava/lang/Object;JJ)F bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28a: goto 2a4
      // 28d: ldc2_w -9112149682312523383
      // 290: lload 5
      // 292: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 297: athrow
      // 298: aload 13
      // 29a: ldc2_w -9100501562815789375
      // 29d: lload 5
      // 29f: invokedynamic c (Ljava/lang/Object;JJ)F bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a4: fstore 14
      // 2a6: iload 4
      // 2a8: ifeq 2c5
      // 2ab: aload 13
      // 2ad: ldc2_w -9114271596415778702
      // 2b0: lload 5
      // 2b2: invokedynamic c (Ljava/lang/Object;JJ)F bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b7: goto 2d1
      // 2ba: ldc2_w -9112149682312523383
      // 2bd: lload 5
      // 2bf: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c4: athrow
      // 2c5: aload 13
      // 2c7: ldc2_w -9098805978779595224
      // 2ca: lload 5
      // 2cc: invokedynamic c (Ljava/lang/Object;JJ)F bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d1: fstore 15
      // 2d3: aload 0
      // 2d4: iload 4
      // 2d6: fload 14
      // 2d8: fload 2
      // 2d9: fload 3
      // 2da: lload 8
      // 2dc: bipush 5
      // 2dd: anewarray 206
      // 2e0: dup_x2
      // 2e1: dup_x2
      // 2e2: pop
      // 2e3: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2e6: bipush 4
      // 2e7: swap
      // 2e8: aastore
      // 2e9: dup_x1
      // 2ea: swap
      // 2eb: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 2ee: bipush 3
      // 2ef: swap
      // 2f0: aastore
      // 2f1: dup_x1
      // 2f2: swap
      // 2f3: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 2f6: bipush 2
      // 2f7: swap
      // 2f8: aastore
      // 2f9: dup_x1
      // 2fa: swap
      // 2fb: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 2fe: bipush 1
      // 2ff: swap
      // 300: aastore
      // 301: dup_x1
      // 302: swap
      // 303: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 306: bipush 0
      // 307: swap
      // 308: aastore
      // 309: ldc2_w -9099445139000050156
      // 30c: lload 5
      // 30e: invokedynamic c (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 313: aload 0
      // 314: iload 4
      // 316: fload 14
      // 318: fload 15
      // 31a: ldc_w 0.5
      // 31d: fmul
      // 31e: fadd
      // 31f: fload 2
      // 320: fload 3
      // 321: lload 8
      // 323: bipush 5
      // 324: anewarray 206
      // 327: dup_x2
      // 328: dup_x2
      // 329: pop
      // 32a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 32d: bipush 4
      // 32e: swap
      // 32f: aastore
      // 330: dup_x1
      // 331: swap
      // 332: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 335: bipush 3
      // 336: swap
      // 337: aastore
      // 338: dup_x1
      // 339: swap
      // 33a: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 33d: bipush 2
      // 33e: swap
      // 33f: aastore
      // 340: dup_x1
      // 341: swap
      // 342: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 345: bipush 1
      // 346: swap
      // 347: aastore
      // 348: dup_x1
      // 349: swap
      // 34a: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 34d: bipush 0
      // 34e: swap
      // 34f: aastore
      // 350: ldc2_w -9099445139000050156
      // 353: lload 5
      // 355: invokedynamic c (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35a: aload 0
      // 35b: iload 4
      // 35d: fload 14
      // 35f: fload 15
      // 361: fadd
      // 362: fload 2
      // 363: fload 3
      // 364: lload 8
      // 366: bipush 5
      // 367: anewarray 206
      // 36a: dup_x2
      // 36b: dup_x2
      // 36c: pop
      // 36d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 370: bipush 4
      // 371: swap
      // 372: aastore
      // 373: dup_x1
      // 374: swap
      // 375: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 378: bipush 3
      // 379: swap
      // 37a: aastore
      // 37b: dup_x1
      // 37c: swap
      // 37d: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 380: bipush 2
      // 381: swap
      // 382: aastore
      // 383: dup_x1
      // 384: swap
      // 385: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 388: bipush 1
      // 389: swap
      // 38a: aastore
      // 38b: dup_x1
      // 38c: swap
      // 38d: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 390: bipush 0
      // 391: swap
      // 392: aastore
      // 393: ldc2_w -9099445139000050156
      // 396: lload 5
      // 398: invokedynamic c (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39d: iinc 12 1
      // 3a0: aload 10
      // 3a2: ifnonnull 1db
      // 3a5: lload 5
      // 3a7: lconst_1
      // 3a8: lcmp
      // 3a9: ifle 3de
      // 3ac: aload 0
      // 3ad: aload 10
      // 3af: ifnull 3d8
      // 3b2: getfield a/qk.UG F
      // 3b5: ldc 10.0
      // 3b7: fcmpg
      // 3b8: ifgt 3de
      // 3bb: goto 3c9
      // 3be: ldc2_w -9112149682312523383
      // 3c1: lload 5
      // 3c3: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c8: athrow
      // 3c9: aload 0
      // 3ca: goto 3d8
      // 3cd: ldc2_w -9112149682312523383
      // 3d0: lload 5
      // 3d2: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d7: athrow
      // 3d8: getfield a/qk.Ur F
      // 3db: goto 3df
      // 3de: fload 2
      // 3df: freturn
      // try (45 -> 52): 52 java/lang/IllegalArgumentException
      // try (301 -> 306): 307 java/lang/IllegalArgumentException
      // try (314 -> 323): 324 java/lang/IllegalArgumentException
      // try (320 -> 338): 339 java/lang/IllegalArgumentException
      // try (328 -> 344): 345 java/lang/IllegalArgumentException
      // try (350 -> 356): 356 java/lang/IllegalArgumentException
      // try (365 -> 372): 372 java/lang/IllegalArgumentException
      // try (520 -> 527): 528 java/lang/IllegalArgumentException
      // try (523 -> 533): 534 java/lang/IllegalArgumentException
   }

   private void G(Object[] var1) {
      float var5 = (Float)var1[1];
      long var2 = (Long)var1[4];
      float var4 = (Float)var1[3];
      float var6 = (Float)var1[2];
      boolean var7 = (Boolean)var1[0];
      var2 = ab ^ var2;
      long var8 = var2 ^ 304715748153L;
      AY[] var10000 = d<"r">(5043274565185380323L, var2);
      float var11 = Float.POSITIVE_INFINITY;
      int var12 = 0;
      AY[] var10 = var10000;

      while (true) {
         if (var12 < 3) {
            float var13 = var4 * 0.5F * var12;
            if (var10 == null) {
               break;
            }

            float var14 = Math.abs(var6 + var13 - var5);
            var10000 = var10;
            if (var2 > 1L) {
               if (var10 != null) {
                  var11 = Math.min(var11, var14);
                  if (var2 <= 1431903164820637428L) {
                     try {
                        if (var14 < this.UG) {
                           this.UG = var14;
                           this.Ur = var5 - var13;
                        }
                     } catch (IllegalArgumentException var16) {
                        throw d<"r">(var16, 5029722037425149391L, var2);
                     }
                  }

                  var12++;
               }

               var10000 = var10;
            }

            if (var10000 != null) {
               continue;
            }
         }

         if (var2 >= 0L) {
            try {
               if (var11 <= 50.0F) {
                  Object[] var10005 = new Object[]{null, null, var8};
                  var10005[1] = var5;
                  var10005[0] = var7;
                  d<"c">(this, var10005, 5043506794696809178L, var2);
               }
            } catch (IllegalArgumentException var15) {
               throw d<"r">(var15, 5029722037425149391L, var2);
            }
         }
         break;
      }
   }

   private void W(Object[] param1) {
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
      // 00f: checkcast java/lang/Boolean
      // 012: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 015: istore 2
      // 016: dup
      // 017: bipush 1
      // 018: aaload
      // 019: checkcast java/lang/Float
      // 01c: invokevirtual java/lang/Float.floatValue ()F
      // 01f: fstore 3
      // 020: pop
      // 021: getstatic a/qk.ab J
      // 024: lload 4
      // 026: lxor
      // 027: lstore 4
      // 029: ldc2_w -4132050122669908810
      // 02c: lload 4
      // 02e: invokedynamic r (JJ)[La/AY; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 033: bipush 0
      // 034: istore 7
      // 036: astore 6
      // 038: iload 7
      // 03a: aload 0
      // 03b: getfield a/qk.UX I
      // 03e: if_icmpge 0a7
      // 041: aload 0
      // 042: lload 4
      // 044: lconst_0
      // 045: lcmp
      // 046: iflt 0af
      // 049: aload 6
      // 04b: ifnull 0af
      // 04e: aload 6
      // 050: ifnull 088
      // 053: goto 061
      // 056: ldc2_w -4136445507022383462
      // 059: lload 4
      // 05b: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 060: athrow
      // 061: getfield a/qk.UV [Z
      // 064: iload 7
      // 066: baload
      // 067: iload 2
      // 068: if_icmpne 09f
      // 06b: goto 079
      // 06e: ldc2_w -4136445507022383462
      // 071: lload 4
      // 073: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 078: athrow
      // 079: aload 0
      // 07a: goto 088
      // 07d: ldc2_w -4136445507022383462
      // 080: lload 4
      // 082: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 087: athrow
      // 088: getfield a/qk.Ul [F
      // 08b: iload 7
      // 08d: faload
      // 08e: fload 3
      // 08f: fcmpl
      // 090: ifne 09f
      // 093: return
      // 094: ldc2_w -4136445507022383462
      // 097: lload 4
      // 099: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09e: athrow
      // 09f: iinc 7 1
      // 0a2: aload 6
      // 0a4: ifnonnull 038
      // 0a7: lload 4
      // 0a9: lconst_0
      // 0aa: lcmp
      // 0ab: ifle 041
      // 0ae: aload 0
      // 0af: aload 6
      // 0b1: ifnull 112
      // 0b4: getfield a/qk.UX I
      // 0b7: aload 0
      // 0b8: getfield a/qk.Ul [F
      // 0bb: arraylength
      // 0bc: if_icmpne 0fd
      // 0bf: goto 0cd
      // 0c2: ldc2_w -4136445507022383462
      // 0c5: lload 4
      // 0c7: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cc: athrow
      // 0cd: aload 0
      // 0ce: aload 0
      // 0cf: getfield a/qk.Ul [F
      // 0d2: bipush 2
      // 0d3: aload 0
      // 0d4: getfield a/qk.UX I
      // 0d7: imul
      // 0d8: invokestatic java/util/Arrays.copyOf ([FI)[F
      // 0db: putfield a/qk.Ul [F
      // 0de: aload 0
      // 0df: aload 0
      // 0e0: getfield a/qk.UV [Z
      // 0e3: bipush 2
      // 0e4: aload 0
      // 0e5: getfield a/qk.UX I
      // 0e8: imul
      // 0e9: invokestatic java/util/Arrays.copyOf ([ZI)[Z
      // 0ec: putfield a/qk.UV [Z
      // 0ef: goto 0fd
      // 0f2: ldc2_w -4136445507022383462
      // 0f5: lload 4
      // 0f7: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fc: athrow
      // 0fd: aload 0
      // 0fe: getfield a/qk.Ul [F
      // 101: aload 0
      // 102: getfield a/qk.UX I
      // 105: fload 3
      // 106: fastore
      // 107: aload 0
      // 108: getfield a/qk.UV [Z
      // 10b: aload 0
      // 10c: getfield a/qk.UX I
      // 10f: iload 2
      // 110: bastore
      // 111: aload 0
      // 112: dup
      // 113: getfield a/qk.UX I
      // 116: bipush 1
      // 117: iadd
      // 118: putfield a/qk.UX I
      // 11b: return
      // try (34 -> 43): 44 java/lang/IllegalArgumentException
      // try (41 -> 53): 54 java/lang/IllegalArgumentException
      // try (48 -> 59): 60 java/lang/IllegalArgumentException
      // try (64 -> 71): 71 java/lang/IllegalArgumentException
      // try (83 -> 90): 91 java/lang/IllegalArgumentException
      // try (85 -> 113): 114 java/lang/IllegalArgumentException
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
      // 00c: getstatic a/qk.ab J
      // 00f: lload 2
      // 010: lxor
      // 011: lstore 2
      // 012: ldc2_w 6612524215813734874
      // 015: lload 2
      // 016: invokedynamic r (JJ)[La/AY; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01b: astore 4
      // 01d: aload 0
      // 01e: getfield a/qk.UX I
      // 021: aload 4
      // 023: ifnull 037
      // 026: ifle 03a
      // 029: goto 036
      // 02c: ldc2_w 6625922365437119478
      // 02f: lload 2
      // 030: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 035: athrow
      // 036: bipush 1
      // 037: goto 03b
      // 03a: bipush 0
      // 03b: istore 5
      // 03d: iload 5
      // 03f: lload 2
      // 040: ldc2_w 7459513433338142275
      // 043: lcmp
      // 044: ifgt 080
      // 047: aload 4
      // 049: ifnull 080
      // 04c: ifeq 0de
      // 04f: goto 05c
      // 052: ldc2_w 6625922365437119478
      // 055: lload 2
      // 056: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05b: athrow
      // 05c: aload 0
      // 05d: aload 4
      // 05f: ifnull 0d7
      // 062: goto 06f
      // 065: ldc2_w 6625922365437119478
      // 068: lload 2
      // 069: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06e: athrow
      // 06f: getfield a/qk.UB [F
      // 072: arraylength
      // 073: goto 080
      // 076: ldc2_w 6625922365437119478
      // 079: lload 2
      // 07a: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07f: athrow
      // 080: aload 0
      // 081: getfield a/qk.UX I
      // 084: if_icmpge 0b4
      // 087: aload 0
      // 088: aload 0
      // 089: getfield a/qk.UB [F
      // 08c: aload 0
      // 08d: getfield a/qk.Ul [F
      // 090: arraylength
      // 091: invokestatic java/util/Arrays.copyOf ([FI)[F
      // 094: putfield a/qk.UB [F
      // 097: aload 0
      // 098: aload 0
      // 099: getfield a/qk.Ui [Z
      // 09c: aload 0
      // 09d: getfield a/qk.Ul [F
      // 0a0: arraylength
      // 0a1: invokestatic java/util/Arrays.copyOf ([ZI)[Z
      // 0a4: putfield a/qk.Ui [Z
      // 0a7: goto 0b4
      // 0aa: ldc2_w 6625922365437119478
      // 0ad: lload 2
      // 0ae: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b3: athrow
      // 0b4: aload 0
      // 0b5: getfield a/qk.Ul [F
      // 0b8: bipush 0
      // 0b9: aload 0
      // 0ba: getfield a/qk.UB [F
      // 0bd: bipush 0
      // 0be: aload 0
      // 0bf: getfield a/qk.UX I
      // 0c2: invokestatic java/lang/System.arraycopy (Ljava/lang/Object;ILjava/lang/Object;II)V
      // 0c5: aload 0
      // 0c6: getfield a/qk.UV [Z
      // 0c9: bipush 0
      // 0ca: aload 0
      // 0cb: getfield a/qk.Ui [Z
      // 0ce: bipush 0
      // 0cf: aload 0
      // 0d0: getfield a/qk.UX I
      // 0d3: invokestatic java/lang/System.arraycopy (Ljava/lang/Object;ILjava/lang/Object;II)V
      // 0d6: aload 0
      // 0d7: aload 0
      // 0d8: getfield a/qk.UX I
      // 0db: putfield a/qk.UD I
      // 0de: aload 0
      // 0df: ldc2_w 6615321133620046136
      // 0e2: lload 2
      // 0e3: invokedynamic c (Ljava/lang/Object;JJ)La/f; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e8: astore 6
      // 0ea: aload 6
      // 0ec: lload 2
      // 0ed: lconst_0
      // 0ee: lcmp
      // 0ef: ifle 109
      // 0f2: aload 4
      // 0f4: ifnull 109
      // 0f7: ifnull 115
      // 0fa: goto 107
      // 0fd: ldc2_w 6625922365437119478
      // 100: lload 2
      // 101: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 106: athrow
      // 107: aload 6
      // 109: ldc2_w 6612439276914195208
      // 10c: lload 2
      // 10d: invokedynamic c (Ljava/lang/Object;JJ)Z bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 112: ifeq 16b
      // 115: aload 0
      // 116: iload 5
      // 118: ifeq 136
      // 11b: goto 128
      // 11e: ldc2_w 6625922365437119478
      // 121: lload 2
      // 122: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 127: athrow
      // 128: fconst_1
      // 129: goto 137
      // 12c: ldc2_w 6625922365437119478
      // 12f: lload 2
      // 130: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 135: athrow
      // 136: fconst_0
      // 137: putfield a/qk.Ut F
      // 13a: aload 0
      // 13b: iload 5
      // 13d: aload 4
      // 13f: ifnull 163
      // 142: ifeq 166
      // 145: goto 152
      // 148: ldc2_w 6625922365437119478
      // 14b: lload 2
      // 14c: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 151: athrow
      // 152: aload 0
      // 153: getfield a/qk.UD I
      // 156: goto 163
      // 159: ldc2_w 6625922365437119478
      // 15c: lload 2
      // 15d: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 162: athrow
      // 163: goto 167
      // 166: bipush 0
      // 167: putfield a/qk.UD I
      // 16a: return
      // 16b: aload 0
      // 16c: getfield a/qk.U9 La/Le;
      // 16f: astore 7
      // 171: aload 7
      // 173: lload 2
      // 174: ldc2_w 991618304444504928
      // 177: lcmp
      // 178: ifgt 1cd
      // 17b: aload 4
      // 17d: ifnull 1cd
      // 180: ifnull 1be
      // 183: goto 190
      // 186: ldc2_w 6625922365437119478
      // 189: lload 2
      // 18a: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18f: athrow
      // 190: aload 0
      // 191: lconst_1
      // 192: lload 2
      // 193: lcmp
      // 194: ifgt 235
      // 197: aload 4
      // 199: ifnull 235
      // 19c: goto 1a9
      // 19f: ldc2_w 6625922365437119478
      // 1a2: lload 2
      // 1a3: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a8: athrow
      // 1a9: getfield a/qk.UU La/f;
      // 1ac: aload 6
      // 1ae: if_acmpeq 234
      // 1b1: goto 1be
      // 1b4: ldc2_w 6625922365437119478
      // 1b7: lload 2
      // 1b8: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bd: athrow
      // 1be: aload 7
      // 1c0: goto 1cd
      // 1c3: ldc2_w 6625922365437119478
      // 1c6: lload 2
      // 1c7: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cc: athrow
      // 1cd: aload 4
      // 1cf: ifnull 226
      // 1d2: ifnull 1fa
      // 1d5: goto 1e2
      // 1d8: ldc2_w 6625922365437119478
      // 1db: lload 2
      // 1dc: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e1: athrow
      // 1e2: aload 7
      // 1e4: ldc2_w 6627466180474890382
      // 1e7: lload 2
      // 1e8: invokedynamic c (Ljava/lang/Object;JJ)V bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ed: goto 1fa
      // 1f0: ldc2_w 6625922365437119478
      // 1f3: lload 2
      // 1f4: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f9: athrow
      // 1fa: aload 6
      // 1fc: ldc2_w 6612264950043675512
      // 1ff: lload 2
      // 200: invokedynamic c (Ljava/lang/Object;JJ)La/A1; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 205: aload 0
      // 206: getfield a/qk.Ut F
      // 209: ldc2_w 6613622566855675492
      // 20c: lload 2
      // 20d: invokedynamic L (JJ)La/MH; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 212: aload 6
      // 214: ldc2_w 6628810795009677101
      // 217: lload 2
      // 218: invokedynamic c (Ljava/lang/Object;JJ)La/vZ; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21d: ldc2_w 6612714175121157784
      // 220: lload 2
      // 221: invokedynamic r (Ljava/lang/Object;FLjava/lang/Object;Ljava/lang/Object;JJ)La/Le; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 226: astore 7
      // 228: aload 0
      // 229: aload 7
      // 22b: putfield a/qk.U9 La/Le;
      // 22e: aload 0
      // 22f: aload 6
      // 231: putfield a/qk.UU La/f;
      // 234: aload 0
      // 235: aload 4
      // 237: ifnull 295
      // 23a: getfield a/qk.U3 Z
      // 23d: ifeq 287
      // 240: goto 24d
      // 243: ldc2_w 6625922365437119478
      // 246: lload 2
      // 247: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24c: athrow
      // 24d: aload 0
      // 24e: sipush 8376
      // 251: ldc2_w 6678741215279772384
      // 254: lload 2
      // 255: lxor
      // 256: invokedynamic u (IJ)I bsm=a/qk.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25b: putfield a/qk.U3 Z
      // 25e: lload 2
      // 25f: lconst_0
      // 260: lcmp
      // 261: iflt 2d6
      // 264: aload 4
      // 266: aload 0
      // 267: sipush 4968
      // 26a: ldc2_w 7092114020958191926
      // 26d: lload 2
      // 26e: lxor
      // 26f: invokedynamic u (IJ)I bsm=a/qk.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 274: putfield a/qk.Uc Z
      // 277: ifnonnull 2c7
      // 27a: goto 287
      // 27d: ldc2_w 6625922365437119478
      // 280: lload 2
      // 281: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 286: athrow
      // 287: aload 0
      // 288: goto 295
      // 28b: ldc2_w 6625922365437119478
      // 28e: lload 2
      // 28f: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 294: athrow
      // 295: sipush 8376
      // 298: ldc2_w 6678741215279772384
      // 29b: lload 2
      // 29c: lxor
      // 29d: invokedynamic u (IJ)I bsm=a/qk.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a2: putfield a/qk.Uc Z
      // 2a5: aload 7
      // 2a7: iload 5
      // 2a9: ifeq 2ba
      // 2ac: fconst_1
      // 2ad: goto 2bb
      // 2b0: ldc2_w 6625922365437119478
      // 2b3: lload 2
      // 2b4: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b9: athrow
      // 2ba: fconst_0
      // 2bb: getstatic a/qk.Un La/vQ;
      // 2be: ldc2_w 6627393462675247645
      // 2c1: lload 2
      // 2c2: invokedynamic c (Ljava/lang/Object;FLjava/lang/Object;JJ)V bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c7: aload 6
      // 2c9: aload 0
      // 2ca: getfield a/qk.UT La/VO;
      // 2cd: ldc2_w 6613961172521116116
      // 2d0: lload 2
      // 2d1: invokedynamic c (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d6: return
      // try (16 -> 21): 22 java/lang/IllegalArgumentException
      // try (30 -> 38): 39 java/lang/IllegalArgumentException
      // try (37 -> 46): 47 java/lang/IllegalArgumentException
      // try (43 -> 53): 54 java/lang/IllegalArgumentException
      // try (58 -> 77): 78 java/lang/IllegalArgumentException
      // try (109 -> 117): 118 java/lang/IllegalArgumentException
      // try (123 -> 130): 131 java/lang/IllegalArgumentException
      // try (127 -> 137): 137 java/lang/IllegalArgumentException
      // try (142 -> 148): 149 java/lang/IllegalArgumentException
      // try (147 -> 155): 156 java/lang/IllegalArgumentException
      // try (167 -> 175): 176 java/lang/IllegalArgumentException
      // try (174 -> 187): 188 java/lang/IllegalArgumentException
      // try (180 -> 195): 196 java/lang/IllegalArgumentException
      // try (192 -> 201): 202 java/lang/IllegalArgumentException
      // try (206 -> 209): 210 java/lang/IllegalArgumentException
      // try (208 -> 218): 219 java/lang/IllegalArgumentException
      // try (247 -> 251): 252 java/lang/IllegalArgumentException
      // try (249 -> 276): 277 java/lang/IllegalArgumentException
      // try (256 -> 282): 283 java/lang/IllegalArgumentException
      // try (287 -> 298): 298 java/lang/IllegalArgumentException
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
      // 00: getstatic a/qk.ab J
      // 03: ldc2_w 90011152148398
      // 06: lxor
      // 07: lstore 5
      // 09: ldc2_w 4024907081583324613
      // 0c: lload 5
      // 0e: invokedynamic r (JJ)[La/AY; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: astore 7
      // 15: aload 0
      // 16: aload 7
      // 18: ifnull 8c
      // 1b: getfield a/qk.U7 La/Is;
      // 1e: ifnull 59
      // 21: goto 2f
      // 24: ldc2_w 4029368571656628201
      // 27: lload 5
      // 29: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e: athrow
      // 2f: aload 0
      // 30: aload 7
      // 32: ifnull 8c
      // 35: goto 43
      // 38: ldc2_w 4029368571656628201
      // 3b: lload 5
      // 3d: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42: athrow
      // 43: getfield a/qk.Um La/Po;
      // 46: aload 4
      // 48: if_acmpeq 91
      // 4b: goto 59
      // 4e: ldc2_w 4029368571656628201
      // 51: lload 5
      // 53: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58: athrow
      // 59: aload 0
      // 5a: aload 4
      // 5c: ldc2_w 4021861008142191438
      // 5f: lload 5
      // 61: invokedynamic L (JJ)La/od; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 66: ldc2_w 4028202876200880256
      // 69: lload 5
      // 6b: invokedynamic r (Ljava/lang/Object;JJ)La/Wi; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 70: ldc2_w 4027500136500779162
      // 73: lload 5
      // 75: invokedynamic c (Ljava/lang/Object;Ljava/lang/Object;JJ)La/Is; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7a: putfield a/qk.U7 La/Is;
      // 7d: aload 0
      // 7e: goto 8c
      // 81: ldc2_w 4029368571656628201
      // 84: lload 5
      // 86: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8b: athrow
      // 8c: aload 4
      // 8e: putfield a/qk.Um La/Po;
      // 91: return
      // try (8 -> 13): 14 java/lang/IllegalArgumentException
      // try (11 -> 21): 22 java/lang/IllegalArgumentException
      // try (18 -> 29): 30 java/lang/IllegalArgumentException
      // try (26 -> 47): 48 java/lang/IllegalArgumentException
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
      // 000: getstatic a/qk.ab J
      // 003: ldc2_w 69483891487129
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -6778980362737484814
      // 00b: lload 2
      // 00c: invokedynamic r (JJ)[La/AY; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: aload 0
      // 012: getfield a/qk.U7 La/Is;
      // 015: astore 5
      // 017: astore 4
      // 019: aload 5
      // 01b: ifnull 0ce
      // 01e: aload 0
      // 01f: getfield a/qk.Ut F
      // 022: fconst_0
      // 023: fcmpg
      // 024: dup
      // 025: istore 8
      // 027: aload 4
      // 029: ifnull 070
      // 02c: ifle 053
      // 02f: goto 03c
      // 032: ldc2_w -6783441717688012322
      // 035: lload 2
      // 036: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03b: athrow
      // 03c: iload 8
      // 03e: sipush 30548
      // 041: ldc2_w 3710601344362733355
      // 044: lload 2
      // 045: lxor
      // 046: invokedynamic u (IJ)I bsm=a/qk.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04b: ixor
      // 04c: istore 9
      // 04e: aload 4
      // 050: ifnonnull 18c
      // 053: iload 8
      // 055: sipush 25330
      // 058: ldc2_w 1076940710562122383
      // 05b: lload 2
      // 05c: lxor
      // 05d: invokedynamic u (IJ)I bsm=a/qk.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 062: ixor
      // 063: goto 070
      // 066: ldc2_w -6783441717688012322
      // 069: lload 2
      // 06a: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06f: athrow
      // 070: istore 9
      // 072: aload 4
      // 074: ifnonnull 18c
      // 077: aload 0
      // 078: getfield a/qk.UD I
      // 07b: dup
      // 07c: aload 4
      // 07e: ifnull 0c6
      // 081: goto 08e
      // 084: ldc2_w -6783441717688012322
      // 087: lload 2
      // 088: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08d: athrow
      // 08e: istore 8
      // 090: ifne 0aa
      // 093: iload 8
      // 095: sipush 24696
      // 098: ldc2_w 5754213194576906250
      // 09b: lload 2
      // 09c: lxor
      // 09d: invokedynamic u (IJ)I bsm=a/qk.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a2: ixor
      // 0a3: istore 9
      // 0a5: aload 4
      // 0a7: ifnonnull 18c
      // 0aa: iload 8
      // 0ac: sipush 19114
      // 0af: ldc2_w 7534255350073221853
      // 0b2: lload 2
      // 0b3: lxor
      // 0b4: invokedynamic u (IJ)I bsm=a/qk.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b9: goto 0c6
      // 0bc: ldc2_w -6783441717688012322
      // 0bf: lload 2
      // 0c0: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c5: athrow
      // 0c6: ixor
      // 0c7: istore 9
      // 0c9: aload 4
      // 0cb: ifnonnull 18c
      // 0ce: return
      // 0cf: aload 1
      // 0d0: aload 0
      // 0d1: getfield a/qk.Ut F
      // 0d4: fconst_1
      // 0d5: invokestatic java/lang/Math.min (FF)F
      // 0d8: ldc2_w -6778416371061925761
      // 0db: lload 2
      // 0dc: invokedynamic c (Ljava/lang/Object;FJJ)V bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e1: bipush 0
      // 0e2: istore 6
      // 0e4: iload 6
      // 0e6: aload 0
      // 0e7: getfield a/qk.UD I
      // 0ea: if_icmpge 181
      // 0ed: aload 0
      // 0ee: getfield a/qk.UB [F
      // 0f1: iload 6
      // 0f3: faload
      // 0f4: fconst_1
      // 0f5: fsub
      // 0f6: fstore 7
      // 0f8: aload 4
      // 0fa: ifnull 18b
      // 0fd: aload 4
      // 0ff: ifnull 14d
      // 102: goto 10f
      // 105: ldc2_w -6783441717688012322
      // 108: lload 2
      // 109: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10e: athrow
      // 10f: aload 0
      // 110: getfield a/qk.Ui [Z
      // 113: iload 6
      // 115: baload
      // 116: ifeq 152
      // 119: goto 126
      // 11c: ldc2_w -6783441717688012322
      // 11f: lload 2
      // 120: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 125: athrow
      // 126: aload 1
      // 127: fload 7
      // 129: fconst_0
      // 12a: fconst_2
      // 12b: aload 0
      // 12c: ldc2_w -6781752272260606852
      // 12f: lload 2
      // 130: invokedynamic c (Ljava/lang/Object;JJ)F bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 135: aload 5
      // 137: ldc2_w -6786914263048669397
      // 13a: lload 2
      // 13b: invokedynamic c (Ljava/lang/Object;FFFFLjava/lang/Object;JJ)V bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 140: goto 14d
      // 143: ldc2_w -6783441717688012322
      // 146: lload 2
      // 147: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14c: athrow
      // 14d: aload 4
      // 14f: ifnonnull 179
      // 152: aload 1
      // 153: fconst_0
      // 154: fload 7
      // 156: aload 0
      // 157: ldc2_w -6785333719014358422
      // 15a: lload 2
      // 15b: invokedynamic c (Ljava/lang/Object;JJ)F bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 160: fconst_2
      // 161: aload 5
      // 163: ldc2_w -6786914263048669397
      // 166: lload 2
      // 167: invokedynamic c (Ljava/lang/Object;FFFFLjava/lang/Object;JJ)V bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16c: goto 179
      // 16f: ldc2_w -6783441717688012322
      // 172: lload 2
      // 173: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 178: athrow
      // 179: iinc 6 1
      // 17c: aload 4
      // 17e: ifnonnull 0e4
      // 181: aload 1
      // 182: ldc2_w -6779197753271694104
      // 185: lload 2
      // 186: invokedynamic c (Ljava/lang/Object;JJ)V bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18b: return
      // 18c: iload 9
      // 18e: iload 8
      // 190: ixor
      // 191: sipush 19114
      // 194: ldc2_w 7534255350073221853
      // 197: lload 2
      // 198: lxor
      // 199: invokedynamic u (IJ)I bsm=a/qk.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19e: ixor
      // 19f: tableswitch 29 0 3 -208 -209 -296 -209
      // 1bc: aconst_null
      // 1bd: athrow
      // try (19 -> 22): 23 java/lang/IllegalArgumentException
      // try (35 -> 44): 45 java/lang/IllegalArgumentException
      // try (50 -> 57): 58 java/lang/IllegalArgumentException
      // try (72 -> 80): 81 java/lang/IllegalArgumentException
      // try (111 -> 115): 116 java/lang/IllegalArgumentException
      // try (113 -> 125): 126 java/lang/IllegalArgumentException
      // try (120 -> 142): 143 java/lang/IllegalArgumentException
      // try (147 -> 161): 162 java/lang/IllegalArgumentException
   }

   private boolean Y(Object[] param1) {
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
      // 004: checkcast a/CFK
      // 007: astore 4
      // 009: dup
      // 00a: bipush 1
      // 00b: aaload
      // 00c: checkcast java/lang/Long
      // 00f: invokevirtual java/lang/Long.longValue ()J
      // 012: lstore 2
      // 013: pop
      // 014: getstatic a/qk.ab J
      // 017: lload 2
      // 018: lxor
      // 019: lstore 2
      // 01a: ldc2_w -4051439054501339688
      // 01d: lload 2
      // 01e: invokedynamic r (JJ)[La/AY; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 023: astore 5
      // 025: aload 4
      // 027: aload 5
      // 029: ifnull 05c
      // 02c: ldc2_w -4053203912936908643
      // 02f: lload 2
      // 030: invokedynamic c (Ljava/lang/Object;JJ)La/fS; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 035: ldc2_w -4049822082239651825
      // 038: lload 2
      // 039: invokedynamic L (JJ)La/fS; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03e: if_acmpeq 05a
      // 041: goto 04e
      // 044: ldc2_w -4038036368218089484
      // 047: lload 2
      // 048: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04d: athrow
      // 04e: bipush 0
      // 04f: ireturn
      // 050: ldc2_w -4038036368218089484
      // 053: lload 2
      // 054: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 059: athrow
      // 05a: aload 4
      // 05c: ldc2_w -4052611388917387641
      // 05f: lload 2
      // 060: invokedynamic c (Ljava/lang/Object;JJ)La/OB; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 065: astore 6
      // 067: aload 6
      // 069: ifnull 11d
      // 06c: aload 6
      // 06e: lconst_0
      // 06f: lload 2
      // 070: lcmp
      // 071: ifgt 099
      // 074: aload 5
      // 076: ifnull 099
      // 079: aload 0
      // 07a: if_acmpeq 11d
      // 07d: goto 08a
      // 080: ldc2_w -4038036368218089484
      // 083: lload 2
      // 084: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 089: athrow
      // 08a: aload 6
      // 08c: goto 099
      // 08f: ldc2_w -4038036368218089484
      // 092: lload 2
      // 093: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 098: athrow
      // 099: ldc2_w -4036737216216882179
      // 09c: lload 2
      // 09d: invokedynamic V (Ljava/lang/Object;JJ)La/fL; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a2: ldc2_w -4049118504659427293
      // 0a5: lload 2
      // 0a6: invokedynamic c (Ljava/lang/Object;JJ)Z bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ab: aload 5
      // 0ad: ifnull 10a
      // 0b0: ifne 0fc
      // 0b3: goto 0c0
      // 0b6: ldc2_w -4038036368218089484
      // 0b9: lload 2
      // 0ba: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bf: athrow
      // 0c0: aload 6
      // 0c2: aload 5
      // 0c4: ifnull 116
      // 0c7: goto 0d4
      // 0ca: ldc2_w -4038036368218089484
      // 0cd: lload 2
      // 0ce: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d3: athrow
      // 0d4: ldc2_w -4052383624113469956
      // 0d7: lload 2
      // 0d8: lconst_1
      // 0d9: lcmp
      // 0da: ifle 110
      // 0dd: lload 2
      // 0de: invokedynamic V (Ljava/lang/Object;JJ)La/fL; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e3: ldc2_w -4049118504659427293
      // 0e6: lload 2
      // 0e7: invokedynamic c (Ljava/lang/Object;JJ)Z bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ec: ifeq 10b
      // 0ef: goto 0fc
      // 0f2: ldc2_w -4038036368218089484
      // 0f5: lload 2
      // 0f6: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fb: athrow
      // 0fc: bipush 1
      // 0fd: goto 10a
      // 100: ldc2_w -4038036368218089484
      // 103: lload 2
      // 104: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 109: athrow
      // 10a: ireturn
      // 10b: aload 6
      // 10d: ldc2_w -4037551921479024035
      // 110: lload 2
      // 111: invokedynamic c (Ljava/lang/Object;JJ)La/OB; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 116: astore 6
      // 118: aload 5
      // 11a: ifnonnull 067
      // 11d: ldc2_w -4807621134891045963
      // 120: lload 2
      // 121: lcmp
      // 122: ifgt 0fc
      // 125: bipush 0
      // 126: ireturn
      // try (21 -> 31): 32 java/lang/IllegalArgumentException
      // try (24 -> 38): 38 java/lang/IllegalArgumentException
      // try (49 -> 58): 59 java/lang/IllegalArgumentException
      // try (56 -> 64): 65 java/lang/IllegalArgumentException
      // try (69 -> 78): 79 java/lang/IllegalArgumentException
      // try (77 -> 86): 87 java/lang/IllegalArgumentException
      // try (83 -> 102): 103 java/lang/IllegalArgumentException
      // try (91 -> 108): 109 java/lang/IllegalArgumentException
   }

   private @Nullable qs l(Object @Nullable [] param1) {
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
      // 04: checkcast a/OB
      // 07: astore 2
      // 08: dup
      // 09: bipush 0
      // 0a: aaload
      // 0b: checkcast java/lang/Long
      // 0e: invokevirtual java/lang/Long.longValue ()J
      // 11: lstore 3
      // 12: pop
      // 13: getstatic a/qk.ab J
      // 16: lload 3
      // 17: lxor
      // 18: lstore 3
      // 19: ldc2_w 5492222556892763686
      // 1c: lload 3
      // 1d: invokedynamic r (JJ)[La/AY; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22: aload 2
      // 23: astore 6
      // 25: astore 5
      // 27: aload 6
      // 29: ifnull ad
      // 2c: aload 6
      // 2e: lload 3
      // 2f: lconst_1
      // 30: lcmp
      // 31: iflt 48
      // 34: aload 5
      // 36: ifnull a6
      // 39: ldc2_w 5479074383722613155
      // 3c: lload 3
      // 3d: lconst_0
      // 3e: lcmp
      // 3f: ifle a0
      // 42: lload 3
      // 43: invokedynamic c (Ljava/lang/Object;JJ)La/OB; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48: aload 0
      // 49: if_acmpne 9b
      // 4c: goto 59
      // 4f: ldc2_w 5478679135535897610
      // 52: lload 3
      // 53: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58: athrow
      // 59: aload 6
      // 5b: aload 5
      // 5d: ifnull 8f
      // 60: goto 6d
      // 63: ldc2_w 5478679135535897610
      // 66: lload 3
      // 67: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6c: athrow
      // 6d: instanceof a/qs
      // 70: ifeq 99
      // 73: goto 80
      // 76: ldc2_w 5478679135535897610
      // 79: lload 3
      // 7a: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7f: athrow
      // 80: aload 6
      // 82: goto 8f
      // 85: ldc2_w 5478679135535897610
      // 88: lload 3
      // 89: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8e: athrow
      // 8f: checkcast a/qs
      // 92: astore 7
      // 94: aload 7
      // 96: goto 9a
      // 99: aconst_null
      // 9a: areturn
      // 9b: aload 6
      // 9d: ldc2_w 5479074383722613155
      // a0: lload 3
      // a1: invokedynamic c (Ljava/lang/Object;JJ)La/OB; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a6: astore 6
      // a8: aload 5
      // aa: ifnonnull 27
      // ad: lload 3
      // ae: ldc2_w -48469539325460377
      // b1: lcmp
      // b2: iflt 2c
      // b5: aconst_null
      // b6: areturn
      // try (25 -> 41): 42 java/lang/IllegalArgumentException
      // try (32 -> 49): 50 java/lang/IllegalArgumentException
      // try (46 -> 56): 57 java/lang/IllegalArgumentException
      // try (54 -> 62): 63 java/lang/IllegalArgumentException
   }

   private int K(Object[] param1) {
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
      // 0a: istore 4
      // 0c: dup
      // 0d: bipush 0
      // 0e: aaload
      // 0f: checkcast java/lang/Long
      // 12: invokevirtual java/lang/Long.longValue ()J
      // 15: lstore 2
      // 16: pop
      // 17: getstatic a/qk.ab J
      // 1a: lload 2
      // 1b: lxor
      // 1c: lstore 2
      // 1d: ldc2_w 8083192810370509363
      // 20: lload 2
      // 21: invokedynamic r (JJ)[La/AY; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26: bipush 0
      // 27: istore 6
      // 29: astore 5
      // 2b: iload 6
      // 2d: aload 0
      // 2e: getfield a/qk.UK I
      // 31: if_icmpge 82
      // 34: aload 0
      // 35: getfield a/qk.UM [I
      // 38: iload 6
      // 3a: iaload
      // 3b: aload 5
      // 3d: lload 2
      // 3e: lconst_1
      // 3f: lcmp
      // 40: iflt 48
      // 43: ifnull 89
      // 46: aload 5
      // 48: ifnull 79
      // 4b: goto 58
      // 4e: ldc2_w 8078652874699907103
      // 51: lload 2
      // 52: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57: athrow
      // 58: iload 4
      // 5a: if_icmpne 7a
      // 5d: goto 6a
      // 60: ldc2_w 8078652874699907103
      // 63: lload 2
      // 64: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 69: athrow
      // 6a: iload 6
      // 6c: goto 79
      // 6f: ldc2_w 8078652874699907103
      // 72: lload 2
      // 73: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 78: athrow
      // 79: ireturn
      // 7a: iinc 6 1
      // 7d: aload 5
      // 7f: ifnonnull 2b
      // 82: lconst_1
      // 83: lload 2
      // 84: lcmp
      // 85: ifgt 34
      // 88: bipush -1
      // 89: ireturn
      // try (28 -> 40): 41 java/lang/IllegalArgumentException
      // try (38 -> 47): 48 java/lang/IllegalArgumentException
      // try (45 -> 53): 54 java/lang/IllegalArgumentException
   }

   private int r(Object[] param1) {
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
      // 0a: lstore 3
      // 0b: dup
      // 0c: bipush 1
      // 0d: aaload
      // 0e: checkcast java/lang/Integer
      // 11: invokevirtual java/lang/Integer.intValue ()I
      // 14: istore 2
      // 15: pop
      // 16: getstatic a/qk.ab J
      // 19: lload 3
      // 1a: lxor
      // 1b: lstore 3
      // 1c: ldc2_w -5345667937508528178
      // 1f: lload 3
      // 20: invokedynamic r (JJ)[La/AY; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25: bipush 0
      // 26: istore 6
      // 28: astore 5
      // 2a: iload 6
      // 2c: aload 0
      // 2d: getfield a/qk.Ud I
      // 30: if_icmpge 80
      // 33: aload 0
      // 34: getfield a/qk.U4 [I
      // 37: iload 6
      // 39: iaload
      // 3a: aload 5
      // 3c: lconst_1
      // 3d: lload 3
      // 3e: lcmp
      // 3f: ifge 47
      // 42: ifnull 87
      // 45: aload 5
      // 47: ifnull 77
      // 4a: goto 57
      // 4d: ldc2_w -5341205793795021342
      // 50: lload 3
      // 51: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 56: athrow
      // 57: iload 2
      // 58: if_icmpne 78
      // 5b: goto 68
      // 5e: ldc2_w -5341205793795021342
      // 61: lload 3
      // 62: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 67: athrow
      // 68: iload 6
      // 6a: goto 77
      // 6d: ldc2_w -5341205793795021342
      // 70: lload 3
      // 71: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/qk.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 76: athrow
      // 77: ireturn
      // 78: iinc 6 1
      // 7b: aload 5
      // 7d: ifnonnull 2a
      // 80: lload 3
      // 81: lconst_0
      // 82: lcmp
      // 83: iflt 33
      // 86: bipush -1
      // 87: ireturn
      // try (28 -> 40): 41 java/lang/IllegalArgumentException
      // try (38 -> 47): 48 java/lang/IllegalArgumentException
      // try (45 -> 53): 54 java/lang/IllegalArgumentException
   }

   static {
      long var18 = ab ^ 108077371182534L;
      c();
      Cipher var7;
      Cipher var10000 = var7 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var18 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var8 = 1; var8 < 8; var8++) {
         var10003[var8] = (byte)(var18 << var8 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var13 = new long[13];
      int var10 = 0;
      String var11 = "\u001d-r\u0006üÛ¢\u00871Bå¦ÔØo°÷¦e{S\u0094¡AÒ¨\u0015)ª\bL=\u001dy\u001a¤\u0003M(®ÓÀÏáÑ\u0083a\u0002\u009bo@Ã2\u0013\u001a¼ö7?!\u00adØÚ=wØg}ó\u0093\r0n¡\u009cå/o\u001b¿§\u009fÞ!Â¡\u008e£";
      int var12 = "\u001d-r\u0006üÛ¢\u00871Bå¦ÔØo°÷¦e{S\u0094¡AÒ¨\u0015)ª\bL=\u001dy\u001a¤\u0003M(®ÓÀÏáÑ\u0083a\u0002\u009bo@Ã2\u0013\u001a¼ö7?!\u00adØÚ=wØg}ó\u0093\r0n¡\u009cå/o\u001b¿§\u009fÞ!Â¡\u008e£"
         .length();
      byte var9 = 0;

      label33:
      while (true) {
         int var10001 = var9;
         var9 += 8;
         byte[] var14 = var11.substring(var10001, var9).getBytes("ISO-8859-1");
         long[] var21 = var13;
         var10001 = var10++;
         long var26 = (var14[0] & 255L) << 56
            | (var14[1] & 255L) << 48
            | (var14[2] & 255L) << 40
            | (var14[3] & 255L) << 32
            | (var14[4] & 255L) << 24
            | (var14[5] & 255L) << 16
            | (var14[6] & 255L) << 8
            | var14[7] & 255L;
         byte var30 = -1;

         while (true) {
            long var15 = var26;
            byte[] var17 = var7.doFinal(
               new byte[]{
                  (byte)(var15 >>> 56),
                  (byte)(var15 >>> 48),
                  (byte)(var15 >>> 40),
                  (byte)(var15 >>> 32),
                  (byte)(var15 >>> 24),
                  (byte)(var15 >>> 16),
                  (byte)(var15 >>> 8),
                  (byte)var15
               }
            );
            long var33 = (var17[0] & 255L) << 56
               | (var17[1] & 255L) << 48
               | (var17[2] & 255L) << 40
               | (var17[3] & 255L) << 32
               | (var17[4] & 255L) << 24
               | (var17[5] & 255L) << 16
               | (var17[6] & 255L) << 8
               | var17[7] & 255L;
            switch (var30) {
               case 0:
                  var21[var10001] = var33;
                  if (var9 >= var12) {
                     bb = var13;
                     db = new ConcurrentHashMap();
                     Cipher var2;
                     var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var18 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var3 = 1; var3 < 8; var3++) {
                        var10003[var3] = (byte)(var18 << var3 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var4 = -1525024159165469978L;
                     byte[] var6 = var2.doFinal(
                        new byte[]{
                           (byte)(var4 >>> 56),
                           (byte)(var4 >>> 48),
                           (byte)(var4 >>> 40),
                           (byte)(var4 >>> 32),
                           (byte)(var4 >>> 24),
                           (byte)(var4 >>> 16),
                           (byte)(var4 >>> 8),
                           (byte)var4
                        }
                     );
                     long var29 = (var6[0] & 255L) << 56
                        | (var6[1] & 255L) << 48
                        | (var6[2] & 255L) << 40
                        | (var6[3] & 255L) << 32
                        | (var6[4] & 255L) << 24
                        | (var6[5] & 255L) << 16
                        | (var6[6] & 255L) << 8
                        | var6[7] & 255L;
                     byte var25 = -1;
                     long var0 = var29;
                     Un = d<"r">(var0, d<"L">(-7094661450996165345L, var18), -7093816107388319754L, var18);
                     return;
                  }
                  break;
               default:
                  var21[var10001] = var33;
                  if (var9 < var12) {
                     continue label33;
                  }

                  var11 = "\u0003Í¡\"»ê\b\u0099³{<#ã<\u000e\u0084";
                  var12 = "\u0003Í¡\"»ê\b\u0099³{<#ã<\u000e\u0084".length();
                  var9 = 0;
            }

            byte var24 = var9;
            var9 += 8;
            var14 = var11.substring(var24, var9).getBytes("ISO-8859-1");
            var21 = var13;
            var10001 = var10++;
            var26 = (var14[0] & 255L) << 56
               | (var14[1] & 255L) << 48
               | (var14[2] & 255L) << 40
               | (var14[3] & 255L) << 32
               | (var14[4] & 255L) << 24
               | (var14[5] & 255L) << 16
               | (var14[6] & 255L) << 8
               | var14[7] & 255L;
            var30 = 0;
         }
      }
   }

   private static IllegalArgumentException a(IllegalArgumentException var0) {
      return var0;
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 2432;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = db.get(var14);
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
      long var5 = bb[var3];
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
      Object[] var9 = (Object[])eb.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            eb.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/qk", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = db.putIfAbsent(var14, var17);
      if (var10000 == null) {
         var10000 = var17;
      }

      return (Integer)var10000;
   }

   private static int b(int var0, long var1, int var3, int var4, long var5) {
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
         throw new RuntimeException("a/qk" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (ib[var4] != null) {
         return var4;
      }

      Object var5 = gb[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 28;
         case 1 -> 2;
         case 2 -> 29;
         case 3 -> 40;
         case 4 -> 56;
         case 5 -> 31;
         case 6 -> 3;
         case 7 -> 51;
         case 8 -> 41;
         case 9 -> 45;
         case 10 -> 46;
         case 11 -> 14;
         case 12 -> 59;
         case 13 -> 22;
         case 14 -> 30;
         case 15 -> 5;
         case 16 -> 11;
         case 17 -> 44;
         case 18 -> 61;
         case 19 -> 50;
         case 20 -> 12;
         case 21 -> 35;
         case 22 -> 10;
         case 23 -> 4;
         case 24 -> 53;
         case 25 -> 8;
         case 26 -> 13;
         case 27 -> 21;
         case 28 -> 25;
         case 29 -> 63;
         case 30 -> 39;
         case 31 -> 58;
         case 32 -> 34;
         case 33 -> 27;
         case 34 -> 54;
         case 35 -> 47;
         case 36 -> 16;
         case 37 -> 33;
         case 38 -> 62;
         case 39 -> 60;
         case 40 -> 7;
         case 41 -> 38;
         case 42 -> 6;
         case 43 -> 19;
         case 44 -> 37;
         case 45 -> 26;
         case 46 -> 55;
         case 47 -> 52;
         case 48 -> 18;
         case 49 -> 23;
         case 50 -> 17;
         case 51 -> 0;
         case 52 -> 42;
         case 53 -> 20;
         case 54 -> 1;
         case 55 -> 49;
         case 56 -> 32;
         case 57 -> 36;
         case 58 -> 15;
         case 59 -> 57;
         case 60 -> 43;
         case 61 -> 48;
         case 62 -> 24;
         default -> 9;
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

      ib[var4] = new String(var13);
      return var4;
   }

   private static void c() {
      gb[0] = "h)6~";
      gb[1] = "\u0016+)\b\u0007\u001ec\u000b\"\u0007\u0016Q\u0002\u0005)\f\u0012\u000bv";
      gb[2] = void.class;
      ib[2] = "java/lang/Void";
      gb[3] = "\u0016l9\u000f";
      gb[4] = "\r1>A_\\m";
      gb[5] = "\u000e!cK6L\u0005.r\u0004QL\b%rKta\u0016'`G}N\u0010\u0005mI}P\u0010)zD";
      gb[6] = int.class;
      ib[6] = "java/lang/Integer";
      gb[7] = "LUYp";
      gb[8] = "uqq^";
      gb[9] = "1\fa\u0002\\\u000fD,j\rM@%\"a\u0006I\u001aQ";
      gb[10] = " A\f\u001f";
      gb[11] = "4:#\u001a";
      gb[12] = "pJ*\u0000";
      gb[13] = "#Ezm";
      gb[14] = "L1/#";
      gb[15] = "T\u001768";
      gb[16] = "t\u0013q\u0001";
      gb[17] = "j:\f";
      gb[18] = "}ic8";
      gb[19] = "h\u007f!2";
      gb[20] = "\u0010\u000fA\u0000";
      gb[21] = float.class;
      ib[21] = "java/lang/Float";
      gb[22] = "k3sd";
      gb[23] = boolean.class;
      ib[23] = "java/lang/Boolean";
      gb[24] = "\n\u007fA\u0002";
      gb[25] = "{}&";
      gb[26] = "I}G\u0013@V<]L\u001cQ\u0019]SG\u0017UC)";
      gb[27] = "6l-\u001e";
      gb[28] = "lxGfI\u0005\f";
      gb[29] = "53On\u0002C@\u0013Da\u0013\f!\u001dOj\u0017VU";
      gb[30] = "'\u00176J";
      gb[31] = ".)u@t,[\t~Oec:\u0007uDa9N";
      gb[32] = "}\u0010\u0012Q.";
      gb[33] = "VfSf";
      gb[34] = "r\u000b\u0015\u0004n";
      gb[35] = "\u0019\u0005XR(ol%S]9 \r+XV=zy";
      gb[36] = "!E$H";
      gb[37] = "v\u0006KiAU}\tZ&<Mn\u000eSo";
      gb[38] = "P3G\u0010\tf%\u0013L\u001f\u0018)D\u001dG\u0014\u001cs0";
      gb[39] = "rB~O";
      gb[40] = "m\u0001\tA\bU\u0018!\u0002N\u0019\u001ay/\tE\u001d@\r";
      gb[41] = "Z\b@|";
      gb[42] = "Iy";
      gb[43] = "8\u007f\tU\u0016uM_\u0002Z\u0007:,Q\tQ\u0003`X";
      gb[44] = "\u0010xODlmeXDK}\"\u0004VO@yxp";
      gb[45] = "L&P\u001fq&9\u0006[\u0010`iX\bP\u001bd3,";
      gb[46] = "6z\u000b*";
      gb[47] = long.class;
      ib[47] = "java/lang/Long";
      gb[48] = "\u0016\u0010Wh";
      gb[49] = "\u0010-U\u000f";
      gb[50] = "xk}%";
      gb[51] = "B\u0018?i";
      gb[52] = "\u007fA:X";
      gb[53] = "Nu\u001eu";
      gb[54] = "\u0015\u000fr g\b`/y/vG\u0001!r$r\u001du";
      gb[55] = "\u0000csp4iuCx\u007f%&\u0014Mst!|`";
      gb[56] = "yao'zC\fAd(k\fmOo#oV\u0019";
      gb[57] = ";xH\t\t.NXC\u0006\u0018a/VH\r\u001c;[";
      gb[58] = "\u0002B<^\u001e~wb7Q\u000f1\u0016l<Z\u000bkb";
      gb[59] = "[\u0002l\u0000";
      gb[60] = "'_v\u0000l{R\u007f}\u000f}43qv\u0004ynG";
      gb[61] = "2iw\u001e";
      gb[62] = "`?@\u0002C\u0018\u0015\u001fK\rRWt\u0011@\u0006V\r\u0000";
      gb[63] = "Y\u0006\fn";
      gb[64] = "\f$\u0011\t`Q\u0007+\u0000F\u0001_\f \u0004\u001c";
      gb[65] = "54+8%[:x)8X}S3z'fD,#8d3 ";
      gb[66] = "\u0004\u001eI\u001dK\u001aUO\u0015\u00069x9A\u0014\u0012\u0003N\u0003G\u0011\u001aR%";
      gb[67] = "\t\u0018\u000egf'\u000e\u0016Hm\u0017Rm\u0010\u0018&,nU\u0017\u0016`&";
      gb[68] = "\u0015*D\t3&\bn\f\tYop;U\u0015ev\u0000.R\u0017<\u0016";
      gb[69] = "IW\u0004W&R\u001bC\u001d1D4\u0013\u000e\u0007J~V[\u000f\u0010P{4\u0013UP\u000e&EZRS\u000e\u001c";
      gb[70] = "*V(.r.+S\"m}Nan&1{txT 4s%\u0013";
      gb[71] = "x7RFJ<*#K \u0015Z\"nQ[\u00128joFA\u0017Z\"5\u0006\u001fJ+k2\u0005\u001fp";
      gb[72] = ".t7BI=|`.$?[t-4_\u00119<,#E\u0014[tvc\u001bI*=q`\u001bs";
      gb[73] = "\r;j-\u0017A\u0010-;einu.<:WC\u00194o;\b3\r;j-\u0017A\u0010-;ei";
      gb[74] = "G\u0010cFZ:\u0017\u0013:\u00113\u001aw\u00182\u0012\u000e/\u000bH1KY";
      gb[75] = "a\u001b1\u0016^gg\u0011)@'\u001b\u0007\u0019/\u0002\u001b>w\f(\u0000B^j\u00175GG.\u007f\u00107\u001e'gcIsAV.dJs{";
      gb[76] = "\u000e[B\u001fQFF\u0002\u001e\u001b\u0002;r%!/wls/2(:\u0002\u000e\\\u0017\u001fGJW\u0000\u0013L";
      gb[77] = "+\u000e\u0002\u0012\fPy\u001a\u001btO6#U\u0002\u000fGV:\u0016W\u00176";
      gb[78] = "%\tVk=\u0005w\u001dO\rcc\u007fPUve\u00017QBl`c{_\u0007hu\\*\u000e[s\u0007";
      gb[79] = "c;e=Pae1}k)\u0016\u0005h)1J w3bnQXh7alI(}0c5)5f-$0Y a/}P\u0010<8k\"!Y;;k\u0018";
      gb[80] = "\u001df\u001cS*uOr\u00055p\u0013GdH\n*b\u000ecK\n\u0010";
      gb[81] = "\u001dW>wzo\u001b]&!\u00036{^,gn/BX&\u007f8";
      gb[82] = "SKh\u0014\u0018\u001eJ\b=\fi08\u0019s\u0003\t@G\u000e`\b\u0014~\u0001\u0012<PS\u000fH\u0015?Pi";
      gb[83] = "f\u00037\u001d:\u00184\u0017.{a~9T?\u0018x\fb\u001f`\u0003\u0000\u0013f\u001cb\u001bp\u0006a\u001e;{m\u001d|Y>\u000bx\u001a~\u0000^BdC:_/\u000bc@:e";
      gb[84] = "_!\u0010b&m\u000epLyT\u0018b(\u0017m/0\u0000`\u0016z55b|K~h2\u0012iL|1R";
      gb[85] = "i\n*\u0016Dha\u000esI~@\u0005\u001do\u0010F6a\u0015kI\u0019";
      gb[86] = "tP\u001c:<*(\u001d_\u007f+U0mN&)i-\u001d[!+0MTGxoo<\u001d@{oU";
      gb[87] = "M\u0012O@U!AKT@h\u0004?\u001cHXT9O\tOZ\rYP\u0014A\u001b\u0003cV\u0011IJh";
      gb[88] = "\u0014hq\u000bM+F|hm&MN1r\u0016\u0015/\u00060e\f\u0010M\u0018krW\u001cw\u001enz\u0006w";
      gb[89] = "rXRX\u001cO LK>|)(\u0001QEDK`\u0000F_A)(Z\u0006\u0001\u001cXa]\u0005\u0001&";
      gb[90] = "y<\u0019)%\u0003(mE2WUDaB5k\\4tE72<";
      gb[91] = "k(N&vN:y\u0012=\u0004\nV!I)\u007f\u00134iH>e\u0016V!\u0012~;K'h\u0015};q";
      gb[92] = "|\u0014b=\u0001?.\u0000{[@Yr\u0011rg[)g\u0016p>;";
      gb[93] = "\u0000vP(\u000e\u0007RbINDa_!X-L\u0013\u0004j\u000764";
      gb[94] = "$\tP\u000fntxD\u0013Jy\u000bR4\u0002\u0013{7}D\u0017\u0014yn\u001d\r\u000bM=1lD\fN=\u000b";
      gb[95] = "FJ{:&2\u0014^b\\_T\u001c\u0013x'~6T\u0012o={T\u0019\u001ds?d&BV,$\u001c";
      gb[96] = "\rP7|9PQOn.DsaEqd:V\u001dVmh=/\fMw*$_\u0019JusDC\u001a\u00106, K\u001eIi\u0016*\u001e\bPe+~W\rB\u000ez:\u0016\u000bSq&%OY.";
      gb[97] = "\u0018{BM'\u0005Jo[+Cc\u0003qA[c\u0011\u001eg\u0010\u0013\u001dZ\u001f \u0014\u0011l\u0013\u0018#\u0014+";
      gb[98] = "\u0011\u0019S\u001d~X@H\u000f\u0006\f;,D\b\u00010\u0007\\Q\u000f\u0003ig";
      gb[99] = "x^8wM\u0010)\u000fdl?h4n9,TH+\n~)R\u0016~";
      gb[100] = "!O\u001fbRW8\fJz#zJ\u001d\u0013s\u0019\\p\u001b\u0016{H7";
      gb[101] = "\u0011+^J\u001ezT7BO\u007f\u000e+'A\u001a\u001bxY9G\u001a\u0003B";
      gb[102] = "\u001c#/cQ\u0012N76\u00052tFz,~\t\u0016\u000e{;d\ftF!{:Q\u0005\u000f&x:k";
      gb[103] = "M-A`%{\n(G>p\u001f*\u0013Gd2#\u0014cRc0zt";
      gb[104] = "G\u0011oB#\u007f\u0015\u0005v$F\u0019\u001dHl_{{UI{E~\u0019\u001d\u0013;\u001b#hT\u00148\u001b\u0019";
      gb[105] = "De=Z\u007fj\u0016q$<\n\f\u001e<>G'nV=)]\"\f\u001egi\u0003\u007f}W`j\u0003E";
      gb[106] = "Nm\u0006\u0004_\\\u001f<Z\u001f-\u0000sd\u0003^R\u000f\f8N\u001d\u0017\u0018s";
      gb[107] = "\u000bZI\u0001yQYNPg\u00117Q\u0003J\u001c!U\u0019\u0002]\u0006$7QX\u001dXyF\u0018_\u001eXC";
      gb[108] = "\u0005vw^\u0017,T'+EeM8\u007fpQ\u001eqZ7qF\u0004t8\u007f+\u0006Z)I6,\u0005Z\u0013";
      gb[109] = "c\u00029\bT*cE(P\u0000E:=+UGy:M>RE Z\u0004\"\u000b\u0001\u007f+M%\b\u0001E";
      gb[110] = "$Ds1]D9\u0000;17\u0010A\u00070*UO!\b:>Mt";
      gb[111] = "}=5*vAxs01\u000ep@\u007fn7mG2$%hv?";
      gb[112] = "n\b6{d\u001ea\u0002\"c_>.9q!>\u00042Yp$4G=";
      gb[113] = "i8\u0004Q\u001cA5uG\u0014\u000b>\u0017\u0005VM\t\u00020uCJ\u000b[P<_\u0013O\u0004!uX\u0010O>";
      gb[114] = "\u00052|9Y8@.`<8Q?>ci\\:M eiD\u0000\u00068%l\u0002qO?&l8";
      gb[115] = "_\u0011Ht\u007fMP]Jt\u0002H9UB-=\fH\u001cE.=6";
      gb[116] = "tP%_FJ{\u001c'_;U\u0012\u0012zEY\nr\u001dpQA1";
      gb[117] = "+\u000e\u007fR0^$B}RM^ML H/\u001e-C*\\7%";
      gb[118] = ";!\fh0\u000ei5\u0015\u000eKh5$\u001c2j\u0018 #\u001ek\n\u0005;>Ynz\u0010<<\u0000\u000e3\fex_\u007fz\u000bfxe";
      gb[119] = "A\trI\u0016\u001b\f\u001b;E+\u00000\u0018aZ\u0017\u001e@\rfXN~]\u0016{\u001fK\u000eH\u0011yF+\u0013S\f>C[\u0006T\u000eg#";
      gb[120] = ",6Q9\\f,q@a\b\tm\t\u0017c\u000b6/x^d\b6\u0015";
      gb[121] = "%\u0002\n3\u0007j<A_+vrNT\u001c:\bs2G\u00006\u000f\n";
      gb[122] = "\"M gv6-\u0001\"g\u000b\u0004D_+i1&~Y.a`M";
      gb[123] = "\u001ab|\u000e\u001a^K3 \u0015h\u0013'=!\u0001R\n\u001d;$\t\u0003a";
      gb[124] = "r\u0005\"Wci}I W\u001eI\u0014Au\ruyi\t,Qq*\u0014";
      gb[125] = "uxzMn\fc{{D\u0013'\u000e}yNc]nml\u0013a";
      gb[126] = "\u0001 .\u0002\n*\u000el,\u0002w\u0017g9,\u001cL _>\"ZFQ";
      gb[127] = "\u00034idw8Re5\u007f\u0005e>i2x9gN|5z`\u0007";
      gb[128] = "dO\u001ce8}6[\u0005\u0003C\u001b>\u0016\u001fx`yv\u0017\bbe\u001bhL\u001f9i!nI\u0017h\u0002";
      gb[129] = "\u0003\u0005cW\u0002z\u001eA+Wh\u0003f\u0016tXR!\\\u0010qP\u0003J";
      gb[130] = "\u0005i\u0017V-\u0000\u00192ML]\u0001tz\u0005F0\u0000JzLE'";
      gb[131] = "j\u0019z1\u0001e8\rcWc\u0003d\u001cjk[sq\u001bh2;";
      gb[132] = "\u001f-ZuMX\u0002i\u0012u'\u0013zn\u0019nES\u001aa\u0013z]h";
      gb[133] = "n\b2(\u0005\u0007<\u001c+N^a4Q15]\u0003|P&/Xa4\nfq\u0005\u0010}\req?";
      gb[134] = "W\u007fBU\tw\u0006.\u001eN{\u0015j\"\u0019IG(\u001a7\u001eK\u001eH";
      gb[135] = "\u0010eP\u0005\u001a\u001d\r!\u0018\u0005pku}N\u001aK\\Mz@\\A-";
      gb[136] = "\u0006V6*Xh\t\u001a4*%y`F;7\u0019s\u0010S<5@\u0013";
      gb[137] = "7ESs\u0004U1OK%} Q\u0016\u001f\u007f\u001e\u0014#MT \u0005lhN\u0013!G\u001d!I\u0010!}";
      gb[138] = "pAiDT\u007f!\u00105_&\u0007\u001fql_L<5\u000fi\u0011I'";
      gb[139] = "\u000e`-az~\u0006tvq\u001ewoqwz$|Uwrru\u0017";
      gb[140] = "oSH\u0014m(>\u0002\u0014\u000f\u001fqR\f\u0015\u001b%|h\n\u0010\u0013t\u0017";
      gb[141] = "r'\"9u\u000bkdw!\u0004/\u0019tz+z\u0000$ 3.hk";
      gb[142] = "Ff,#e\u0004Il8;^\u001ey:18b\u0004\t/6:;d\u00144+}>\u0014\u00013)$^\t\u001a.n!.\u001c\u001d,7A3\u0007\u0000k21&\u0000\u00022Rx:YFm#1=ZFW";
      gb[143] = "S4\u000e}\u0002:\u0001 \u0017\u001b{\\\fc\u0006x@.W(Yc8c\u0001,\u0005 Xl\u000b8\u001d\u001b";
      gb[144] = "5\u0010r\u001c\u0001Vi\u000f+N|RY\u0003(\u000f@I)\u0016/\r\u0019)9\rvO\u001fJ4R5\u001a|\u0010=StL\rY:Ptv";
      gb[145] = "K<S4/0\u0017#\nfR\u0015'{\u000ecmuV2\t`mO";
      gb[146] = "\u001aH\u0003\\>SH\\\u001a:E5F\u001f\u0014X?UI\u0015\u0000@\u0004X\u001aWVZtM\u001dU\u000f:iV\u0000\u0012\nJ|Q\u0002Kj\u0003`\bF\u0014\u001bJg\u000bF.";
      gb[147] = "y!+`K\u0001(pw{9y/\u0011*;RY*um>T\u0007\u007f";
      gb[148] = "@]a\u00156g\nF9\u0018Nyp\u000bc\u0011sk\f[`H$\u0002A]7\u0017pz\fC7\u001eN";
      gb[149] = "\u000fBA_dP\u000f\u0005P\u00070?t}S\u0002w\u0003V\rF\u0005uZ6\u0010]\u00182_F\u0005Z\u001ak?[\u001eG]nON\u0019E\u0004\u000eRU\u0004\u0002\u0001~GR\u0006[adRI\u0016GQhDLE>Xj\u0002\tGO\u0011m\u0001\t}";
      gb[150] = ".\r\n:*\u001b!\u0007\u001e\"\u0011\u0002\u0011\u0005L9k\u0018q\u0004I3(\u0017";
      gb[151] = "U\\C_-D\t\u0011\u0000\u001a:;=a\u0011C8\u0007\f\u0011\u0004D:^lX\u0018\u001d~\u0001\u001d\u0011\u001f\u001e~;";
      gb[152] = "\u0015)\u000e~\f[G=\u0017\u0018L=Op\rcT_\u0007q\u001ayQ=J~\u0006{NO\u00115Y`6";
      gb[153] = ">E7rwl1\t5r\nkX\u0001=+5-)H:(5\u0017";
      gb[154] = "%\u0018\u001c#7\u007f.\u001dOtF9LMH4)+1OR*z@&IR\"?p*_WqF";
      gb[155] = "w|>#\u0013\u0004%h'Eob-%=>K\u0000e$*$Nbyy.yI\u0012l~, )";
      gb[156] = "\"+k[\u0014ssz7@f\u000bP\u001bj\u0000\r+q\u007f-\u0005\u000bu$";
      gb[157] = "\u0018\u0010\u007f\u0016tw\u0017\\}\u0016\tg~TuO66\u000f\u001drL6\f";
      gb[158] = "\u0016\u000bM\"\u001dB\u0019\f_ pqi\u001b\u0010<@SQ\b\u0011-\u0010(\u0019\u0012A,\u0001\u0016\u0019[B;pW\t\u0006C,\u001aX\u000e\u0014AA";
      gb[159] = "5836^@9a(6c@G*+'\t\u0005\"g9n\u00058";
      gb[160] = "ci2,YSl%0,$b\u0005y?1\u0018Hul83A(";
      gb[161] = "\bv\u0011\u0007S\u000b\u00152Y\u00079Amg\u0000\u001b\u0005[\u001dr\u0007\u0019\\;";
      gb[162] = "?r2(Y\t0x&0b0\u0000|}4\u0000R`sw \u0018i";
      gb[163] = "T$b\\\f(\u001c}>X_U(Z\u0001l*\u00027\\\u0013w;UT$b\\\f(\u001c}>X_";
      gb[164] = "[Q\u0018- s\tE\u0001Ks\u0015\u0004\u000e\u001f{\u007fm\u0000W\u0000t\u001a)\u0001YA.b-XFNK";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = gb[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(ib[var4], false, qk.class.getClassLoader());
            gb[var4] = var5;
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
      Object var5 = gb[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = ib[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = c(var12, var10, var11);
         if (var13 != null) {
            gb[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
               if (var13 != null) {
                  gb[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = f(4555986396098123L, 0L);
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
      Object var5 = gb[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = ib[var4];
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
            gb[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(4555986396098123L, 0L);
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
                  gb[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = f(4555986396098123L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'V' && var8 != 243 && var8 != 'L' && var8 != 195) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)gb[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'c') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'r') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)gb[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'V') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 243) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'L') {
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

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/qk" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
