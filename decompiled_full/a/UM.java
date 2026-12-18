package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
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
import org.jspecify.annotations.Nullable;

public class UM extends xC implements F5 {
   private final AG r;
   private final AG g;
   private final AG V;
   private final AQ A;
   private final Wo[] q;
   private final List<mz> s;
   private final List<W5> O;
   private static final long a = odd.cC(MethodHandles.lookup().lookupClass());
   private static final long[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final Object[] f = new Object[7];
   private static final String[] h = new String[7];

   public UM() {
      long var1 = a ^ 37694144588524L;
      long var3 = var1 ^ 1106098499789L;
      super(eu.B(a<"h">(8796, 3442388415773223508L ^ var1), false, zO.Z));
      int[] var10004 = new int[a<"h">(23657, 8038088219497387128L ^ var1)];
      var10004[0] = a<"h">(27266, 5997934018804376207L ^ var1);
      var10004[1] = a<"h">(25452, 9008742621686786940L ^ var1);
      var10004[2] = a<"h">(691, 7342354434319583922L ^ var1);
      var10004[3] = a<"h">(26458, 6831467848330669889L ^ var1);
      var10004[4] = a<"h">(32507, 8868711881311909609L ^ var1);
      var10004[5] = a<"h">(10107, 5363976082057080701L ^ var1);
      var10004[a<"h">(21706, 7690697922344574164L ^ var1)] = a<"h">(6879, 3302784682256896714L ^ var1);
      var10004[a<"h">(17822, 3766116688734211477L ^ var1)] = a<"h">(27779, 3123278630875653276L ^ var1);
      var10004[a<"h">(32307, 2963281779811677748L ^ var1)] = a<"h">(6879, 3302784682256896714L ^ var1);
      var10004[a<"h">(23212, 2553532226254426808L ^ var1)] = a<"h">(32711, 5642251609078167514L ^ var1);
      this.r = new AG(this, N9.N(var10004)).Y(_P.y().e().z());
      var10004 = new int[a<"h">(22475, 6121058366414741442L ^ var1)];
      var10004[0] = a<"h">(16391, 2092224164888627238L ^ var1);
      var10004[1] = a<"h">(6879, 3302784682256896714L ^ var1);
      var10004[2] = a<"h">(5907, 505695546024533770L ^ var1);
      var10004[3] = a<"h">(32507, 8868711881311909609L ^ var1);
      var10004[4] = a<"h">(21789, 2945555255365033235L ^ var1);
      var10004[5] = a<"h">(31901, 6394353848727106719L ^ var1);
      var10004[a<"h">(21706, 7690697922344574164L ^ var1)] = a<"h">(20538, 958237055406856230L ^ var1);
      var10004[a<"h">(17822, 3766116688734211477L ^ var1)] = a<"h">(27779, 3123278630875653276L ^ var1);
      var10004[a<"h">(32307, 2963281779811677748L ^ var1)] = a<"h">(25452, 9008742621686786940L ^ var1);
      var10004[a<"h">(23212, 2553532226254426808L ^ var1)] = a<"h">(691, 7342354434319583922L ^ var1);
      var10004[a<"h">(23657, 8038088219497387128L ^ var1)] = a<"h">(26458, 6831467848330669889L ^ var1);
      var10004[a<"h">(9888, 6696507643788897976L ^ var1)] = a<"h">(32507, 8868711881311909609L ^ var1);
      var10004[a<"h">(10287, 1835188694520668204L ^ var1)] = a<"h">(10107, 5363976082057080701L ^ var1);
      var10004[a<"h">(396, 4722898742789147014L ^ var1)] = a<"h">(6879, 3302784682256896714L ^ var1);
      var10004[a<"h">(23123, 1787167992495821385L ^ var1)] = a<"h">(27779, 3123278630875653276L ^ var1);
      var10004[a<"h">(24332, 2520704527460128524L ^ var1)] = a<"h">(6879, 3302784682256896714L ^ var1);
      var10004[a<"h">(14209, 9176365409894449037L ^ var1)] = a<"h">(32711, 5642251609078167514L ^ var1);
      this.g = new AG(this, N9.N(var10004)).Y(_P.y().e().z());
      var10004 = new int[a<"h">(23123, 1787167992495821385L ^ var1)];
      var10004[0] = a<"h">(16391, 2092224164888627238L ^ var1);
      var10004[1] = a<"h">(6879, 3302784682256896714L ^ var1);
      var10004[2] = a<"h">(5907, 505695546024533770L ^ var1);
      var10004[3] = a<"h">(32507, 8868711881311909609L ^ var1);
      var10004[4] = a<"h">(23647, 5218543414721467483L ^ var1);
      var10004[5] = a<"h">(25452, 9008742621686786940L ^ var1);
      var10004[a<"h">(21706, 7690697922344574164L ^ var1)] = a<"h">(27779, 3123278630875653276L ^ var1);
      var10004[a<"h">(17822, 3766116688734211477L ^ var1)] = a<"h">(27779, 3123278630875653276L ^ var1);
      var10004[a<"h">(32307, 2963281779811677748L ^ var1)] = a<"h">(32507, 8868711881311909609L ^ var1);
      var10004[a<"h">(23212, 2553532226254426808L ^ var1)] = a<"h">(10107, 5363976082057080701L ^ var1);
      var10004[a<"h">(23657, 8038088219497387128L ^ var1)] = a<"h">(6879, 3302784682256896714L ^ var1);
      var10004[a<"h">(9888, 6696507643788897976L ^ var1)] = a<"h">(27779, 3123278630875653276L ^ var1);
      var10004[a<"h">(10287, 1835188694520668204L ^ var1)] = a<"h">(6879, 3302784682256896714L ^ var1);
      var10004[a<"h">(396, 4722898742789147014L ^ var1)] = a<"h">(32711, 5642251609078167514L ^ var1);
      this.V = new AG(this, N9.N(var10004)).Y(_P.y().e().z().c(0.5));
      var10004 = new int[a<"h">(23657, 8038088219497387128L ^ var1)];
      var10004[0] = a<"h">(23647, 5218543414721467483L ^ var1);
      var10004[1] = a<"h">(25452, 9008742621686786940L ^ var1);
      var10004[2] = a<"h">(27779, 3123278630875653276L ^ var1);
      var10004[3] = a<"h">(27779, 3123278630875653276L ^ var1);
      var10004[4] = a<"h">(26458, 6831467848330669889L ^ var1);
      var10004[5] = a<"h">(28970, 914225368603719993L ^ var1);
      var10004[a<"h">(21706, 7690697922344574164L ^ var1)] = a<"h">(32507, 8868711881311909609L ^ var1);
      var10004[a<"h">(17822, 3766116688734211477L ^ var1)] = a<"h">(16391, 2092224164888627238L ^ var1);
      var10004[a<"h">(32307, 2963281779811677748L ^ var1)] = a<"h">(6879, 3302784682256896714L ^ var1);
      var10004[a<"h">(23212, 2553532226254426808L ^ var1)] = a<"h">(5907, 505695546024533770L ^ var1);
      this.A = new AQ(this, N9.N(var10004)).A(true);
      this.q = new Wo[]{new Wo(var3, this), new Wo(var3, this), new Wo(var3, this)};
      this.s = new ArrayList<>();
      this.O = new ArrayList<>(2);
   }

   @Override
   public @Nullable oD f(cC var1) {
      try {
         if (var1 == cC.A) {
            return oD.R;
         }
      } catch (Pl var2) {
         throw a(var2);
      }

      return null;
   }

   @Override
   public void x(cC param1, J param2, Dw param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/UM.a J
      // 003: ldc2_w 78919191422645
      // 006: lxor
      // 007: lstore 4
      // 009: lload 4
      // 00b: dup2
      // 00c: ldc2_w 108575197871163
      // 00f: lxor
      // 010: lstore 6
      // 012: dup2
      // 013: ldc2_w 57823476998513
      // 016: lxor
      // 017: lstore 8
      // 019: dup2
      // 01a: ldc2_w 121767748132743
      // 01d: lxor
      // 01e: lstore 10
      // 020: pop2
      // 021: ldc2_w -5051531200920466035
      // 024: lload 4
      // 026: invokedynamic ª (JJ)[Ljava/lang/String; bsm=a/UM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02b: astore 12
      // 02d: aload 0
      // 02e: invokevirtual a/UM.k ()Z
      // 031: aload 12
      // 033: ifnonnull 058
      // 036: ifne 048
      // 039: goto 047
      // 03c: ldc2_w -5051456657169201029
      // 03f: lload 4
      // 041: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/UM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 046: athrow
      // 047: return
      // 048: invokestatic a/ia.N ()La/ia;
      // 04b: invokeinterface a/ia.L ()La/QK; 1
      // 050: invokeinterface a/QK.e ()La/BG; 1
      // 055: invokevirtual a/BG.e ()Z
      // 058: ifne 05c
      // 05b: return
      // 05c: aload 0
      // 05d: lload 10
      // 05f: bipush 1
      // 060: anewarray 263
      // 063: dup_x2
      // 064: dup_x2
      // 065: pop
      // 066: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 069: bipush 0
      // 06a: swap
      // 06b: aastore
      // 06c: invokevirtual a/UM.c ([Ljava/lang/Object;)La/Pg;
      // 06f: astore 13
      // 071: aload 13
      // 073: ifnonnull 082
      // 076: return
      // 077: ldc2_w -5051456657169201029
      // 07a: lload 4
      // 07c: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/UM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 081: athrow
      // 082: aload 2
      // 083: invokevirtual a/J.q ()F
      // 086: fstore 14
      // 088: invokestatic a/ia.N ()La/ia;
      // 08b: invokeinterface a/ia.L ()La/QK; 1
      // 090: invokeinterface a/QK.C ()Z 1
      // 095: istore 15
      // 097: invokestatic a/ia.N ()La/ia;
      // 09a: invokeinterface a/ia.L ()La/QK; 1
      // 09f: bipush 0
      // 0a0: invokeinterface a/QK.u (Z)V 2
      // 0a5: invokestatic a/_P.n ()La/ER;
      // 0a8: invokevirtual a/ER.y ()La/TU;
      // 0ab: astore 16
      // 0ad: aload 0
      // 0ae: aload 12
      // 0b0: ifnonnull 1bf
      // 0b3: aload 13
      // 0b5: lload 6
      // 0b7: bipush 2
      // 0b8: anewarray 263
      // 0bb: dup_x2
      // 0bc: dup_x2
      // 0bd: pop
      // 0be: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0c1: bipush 1
      // 0c2: swap
      // 0c3: aastore
      // 0c4: dup_x1
      // 0c5: swap
      // 0c6: bipush 0
      // 0c7: swap
      // 0c8: aastore
      // 0c9: invokevirtual a/UM.Z ([Ljava/lang/Object;)Z
      // 0cc: ifeq 1b0
      // 0cf: goto 0dd
      // 0d2: ldc2_w -5051456657169201029
      // 0d5: lload 4
      // 0d7: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/UM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dc: athrow
      // 0dd: aload 0
      // 0de: aload 0
      // 0df: getfield a/UM.q [La/Wo;
      // 0e2: bipush 0
      // 0e3: aaload
      // 0e4: aload 13
      // 0e6: aload 16
      // 0e8: invokevirtual a/TU.b ()F
      // 0eb: ldc_w 10.0
      // 0ee: fsub
      // 0ef: aload 16
      // 0f1: invokevirtual a/TU.i ()F
      // 0f4: invokestatic a/TU.L (FF)La/TU;
      // 0f7: fload 14
      // 0f9: lload 8
      // 0fb: bipush 5
      // 0fc: anewarray 263
      // 0ff: dup_x2
      // 100: dup_x2
      // 101: pop
      // 102: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 105: bipush 4
      // 106: swap
      // 107: aastore
      // 108: dup_x1
      // 109: swap
      // 10a: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 10d: bipush 3
      // 10e: swap
      // 10f: aastore
      // 110: dup_x1
      // 111: swap
      // 112: bipush 2
      // 113: swap
      // 114: aastore
      // 115: dup_x1
      // 116: swap
      // 117: bipush 1
      // 118: swap
      // 119: aastore
      // 11a: dup_x1
      // 11b: swap
      // 11c: bipush 0
      // 11d: swap
      // 11e: aastore
      // 11f: invokevirtual a/UM.T ([Ljava/lang/Object;)V
      // 122: aload 12
      // 124: aload 0
      // 125: aload 0
      // 126: getfield a/UM.q [La/Wo;
      // 129: bipush 1
      // 12a: aaload
      // 12b: aload 13
      // 12d: aload 16
      // 12f: fload 14
      // 131: lload 8
      // 133: bipush 5
      // 134: anewarray 263
      // 137: dup_x2
      // 138: dup_x2
      // 139: pop
      // 13a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 13d: bipush 4
      // 13e: swap
      // 13f: aastore
      // 140: dup_x1
      // 141: swap
      // 142: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 145: bipush 3
      // 146: swap
      // 147: aastore
      // 148: dup_x1
      // 149: swap
      // 14a: bipush 2
      // 14b: swap
      // 14c: aastore
      // 14d: dup_x1
      // 14e: swap
      // 14f: bipush 1
      // 150: swap
      // 151: aastore
      // 152: dup_x1
      // 153: swap
      // 154: bipush 0
      // 155: swap
      // 156: aastore
      // 157: invokevirtual a/UM.T ([Ljava/lang/Object;)V
      // 15a: aload 0
      // 15b: aload 0
      // 15c: getfield a/UM.q [La/Wo;
      // 15f: bipush 2
      // 160: aaload
      // 161: aload 13
      // 163: aload 16
      // 165: invokevirtual a/TU.b ()F
      // 168: ldc_w 10.0
      // 16b: fadd
      // 16c: aload 16
      // 16e: invokevirtual a/TU.i ()F
      // 171: invokestatic a/TU.L (FF)La/TU;
      // 174: fload 14
      // 176: lload 8
      // 178: bipush 5
      // 179: anewarray 263
      // 17c: dup_x2
      // 17d: dup_x2
      // 17e: pop
      // 17f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 182: bipush 4
      // 183: swap
      // 184: aastore
      // 185: dup_x1
      // 186: swap
      // 187: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 18a: bipush 3
      // 18b: swap
      // 18c: aastore
      // 18d: dup_x1
      // 18e: swap
      // 18f: bipush 2
      // 190: swap
      // 191: aastore
      // 192: dup_x1
      // 193: swap
      // 194: bipush 1
      // 195: swap
      // 196: aastore
      // 197: dup_x1
      // 198: swap
      // 199: bipush 0
      // 19a: swap
      // 19b: aastore
      // 19c: invokevirtual a/UM.T ([Ljava/lang/Object;)V
      // 19f: ifnull 1f4
      // 1a2: goto 1b0
      // 1a5: ldc2_w -5051456657169201029
      // 1a8: lload 4
      // 1aa: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/UM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1af: athrow
      // 1b0: aload 0
      // 1b1: goto 1bf
      // 1b4: ldc2_w -5051456657169201029
      // 1b7: lload 4
      // 1b9: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/UM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1be: athrow
      // 1bf: aload 0
      // 1c0: getfield a/UM.q [La/Wo;
      // 1c3: bipush 1
      // 1c4: aaload
      // 1c5: aload 13
      // 1c7: aload 16
      // 1c9: fload 14
      // 1cb: lload 8
      // 1cd: bipush 5
      // 1ce: anewarray 263
      // 1d1: dup_x2
      // 1d2: dup_x2
      // 1d3: pop
      // 1d4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1d7: bipush 4
      // 1d8: swap
      // 1d9: aastore
      // 1da: dup_x1
      // 1db: swap
      // 1dc: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 1df: bipush 3
      // 1e0: swap
      // 1e1: aastore
      // 1e2: dup_x1
      // 1e3: swap
      // 1e4: bipush 2
      // 1e5: swap
      // 1e6: aastore
      // 1e7: dup_x1
      // 1e8: swap
      // 1e9: bipush 1
      // 1ea: swap
      // 1eb: aastore
      // 1ec: dup_x1
      // 1ed: swap
      // 1ee: bipush 0
      // 1ef: swap
      // 1f0: aastore
      // 1f1: invokevirtual a/UM.T ([Ljava/lang/Object;)V
      // 1f4: invokestatic a/ia.N ()La/ia;
      // 1f7: invokeinterface a/ia.L ()La/QK; 1
      // 1fc: iload 15
      // 1fe: invokeinterface a/QK.u (Z)V 2
      // 203: return
      // try (22 -> 27): 28 a/Pl
      // try (52 -> 55): 55 a/Pl
      // try (73 -> 94): 95 a/Pl
      // try (76 -> 233): 234 a/Pl
      // try (99 -> 239): 240 a/Pl
   }

   private Pg c(Object[] param1) {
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
      // 0c: getstatic a/UM.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: ldc2_w -5101630936598622885
      // 15: lload 2
      // 16: invokedynamic ª (JJ)[Ljava/lang/String; bsm=a/UM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: getstatic a/an.L La/mx;
      // 1e: invokeinterface a/mx.B ()La/z1; 1
      // 23: invokeinterface a/z1.s ()La/Pg; 1
      // 28: astore 5
      // 2a: astore 4
      // 2c: aload 5
      // 2e: aload 4
      // 30: ifnonnull 65
      // 33: invokeinterface a/Pg.Q ()La/CNH; 1
      // 38: invokestatic a/pN.C (La/CNH;)Z
      // 3b: ifeq 58
      // 3e: goto 4b
      // 41: ldc2_w -5101566288990975827
      // 44: lload 2
      // 45: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/UM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a: athrow
      // 4b: aload 5
      // 4d: areturn
      // 4e: ldc2_w -5101566288990975827
      // 51: lload 2
      // 52: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/UM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57: athrow
      // 58: getstatic a/an.L La/mx;
      // 5b: invokeinterface a/mx.B ()La/z1; 1
      // 60: invokeinterface a/z1.E ()La/Pg; 1
      // 65: astore 6
      // 67: aload 6
      // 69: aload 4
      // 6b: ifnonnull 95
      // 6e: invokeinterface a/Pg.Q ()La/CNH; 1
      // 73: invokestatic a/pN.C (La/CNH;)Z
      // 76: ifeq 98
      // 79: goto 86
      // 7c: ldc2_w -5101566288990975827
      // 7f: lload 2
      // 80: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/UM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 85: athrow
      // 86: aload 6
      // 88: goto 95
      // 8b: ldc2_w -5101566288990975827
      // 8e: lload 2
      // 8f: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/UM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 94: athrow
      // 95: goto 99
      // 98: aconst_null
      // 99: areturn
      // try (20 -> 26): 27 a/Pl
      // try (23 -> 33): 33 a/Pl
      // try (41 -> 47): 48 a/Pl
      // try (44 -> 53): 54 a/Pl
   }

   private boolean Z(Object[] param1) {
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
      // 04: checkcast a/Pg
      // 07: astore 2
      // 08: dup
      // 09: bipush 1
      // 0a: aaload
      // 0b: checkcast java/lang/Long
      // 0e: invokevirtual java/lang/Long.longValue ()J
      // 11: lstore 3
      // 12: pop
      // 13: getstatic a/UM.a J
      // 16: lload 3
      // 17: lxor
      // 18: lstore 3
      // 19: ldc2_w 6525524208848711399
      // 1c: lload 3
      // 1d: invokedynamic ª (JJ)[Ljava/lang/String; bsm=a/UM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22: astore 5
      // 24: aload 2
      // 25: aload 5
      // 27: ifnonnull 50
      // 2a: getstatic a/E5.J La/E5;
      // 2d: invokeinterface a/Pg.k (La/E5;)Z 2
      // 32: ifeq 71
      // 35: goto 42
      // 38: ldc2_w 6525597652557703953
      // 3b: lload 3
      // 3c: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/UM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41: athrow
      // 42: aload 2
      // 43: goto 50
      // 46: ldc2_w 6525597652557703953
      // 49: lload 3
      // 4a: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/UM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f: athrow
      // 50: getstatic a/VA.N La/CNg;
      // 53: invokeinterface a/Pg.o (La/CNg;)I 2
      // 58: aload 5
      // 5a: ifnonnull 6e
      // 5d: ifeq 71
      // 60: goto 6d
      // 63: ldc2_w 6525597652557703953
      // 66: lload 3
      // 67: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/UM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6c: athrow
      // 6d: bipush 1
      // 6e: goto 72
      // 71: bipush 0
      // 72: ireturn
      // try (21 -> 27): 28 a/Pl
      // try (24 -> 33): 34 a/Pl
      // try (38 -> 43): 44 a/Pl
   }

   private void T(Object[] param1) {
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
      // 004: checkcast a/Wo
      // 007: astore 5
      // 009: dup
      // 00a: bipush 2
      // 00b: aaload
      // 00c: checkcast a/TU
      // 00f: astore 6
      // 011: dup
      // 012: bipush 4
      // 013: aaload
      // 014: checkcast java/lang/Long
      // 017: invokevirtual java/lang/Long.longValue ()J
      // 01a: lstore 3
      // 01b: dup
      // 01c: bipush 3
      // 01d: aaload
      // 01e: checkcast java/lang/Float
      // 021: invokevirtual java/lang/Float.floatValue ()F
      // 024: fstore 2
      // 025: dup
      // 026: bipush 1
      // 027: aaload
      // 028: checkcast a/Pg
      // 02b: astore 7
      // 02d: pop
      // 02e: getstatic a/UM.a J
      // 031: lload 3
      // 032: lxor
      // 033: lstore 3
      // 034: lload 3
      // 035: dup2
      // 036: ldc2_w 30132443740480
      // 039: lxor
      // 03a: lstore 8
      // 03c: dup2
      // 03d: ldc2_w 7842253776755
      // 040: lxor
      // 041: lstore 10
      // 043: pop2
      // 044: ldc2_w -8663509954324040787
      // 047: lload 3
      // 048: invokedynamic ª (JJ)[Ljava/lang/String; bsm=a/UM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04d: astore 12
      // 04f: aload 5
      // 051: aload 7
      // 053: lload 8
      // 055: aload 6
      // 057: bipush 3
      // 058: anewarray 263
      // 05b: dup_x1
      // 05c: swap
      // 05d: bipush 2
      // 05e: swap
      // 05f: aastore
      // 060: dup_x2
      // 061: dup_x2
      // 062: pop
      // 063: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 066: bipush 1
      // 067: swap
      // 068: aastore
      // 069: dup_x1
      // 06a: swap
      // 06b: bipush 0
      // 06c: swap
      // 06d: aastore
      // 06e: invokevirtual a/Wo.B ([Ljava/lang/Object;)Z
      // 071: dup
      // 072: istore 15
      // 074: aload 12
      // 076: ifnonnull 0c3
      // 079: ifne 0a6
      // 07c: goto 089
      // 07f: ldc2_w -8663304637412739493
      // 082: lload 3
      // 083: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/UM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 088: athrow
      // 089: iload 15
      // 08b: sipush 10072
      // 08e: ldc2_w 8752141756225772836
      // 091: lload 3
      // 092: lxor
      // 093: invokedynamic h (IJ)I bsm=a/UM.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 098: lconst_0
      // 099: lload 3
      // 09a: lcmp
      // 09b: ifge 0b5
      // 09e: ixor
      // 09f: istore 16
      // 0a1: aload 12
      // 0a3: ifnull 28c
      // 0a6: iload 15
      // 0a8: sipush 5988
      // 0ab: ldc2_w 6500132298032377106
      // 0ae: lload 3
      // 0af: lxor
      // 0b0: invokedynamic h (IJ)I bsm=a/UM.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b5: ixor
      // 0b6: goto 0c3
      // 0b9: ldc2_w -8663304637412739493
      // 0bc: lload 3
      // 0bd: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/UM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c2: athrow
      // 0c3: istore 16
      // 0c5: lconst_1
      // 0c6: lload 3
      // 0c7: lcmp
      // 0c8: ifgt 0f2
      // 0cb: aload 12
      // 0cd: ifnull 28c
      // 0d0: aload 5
      // 0d2: lload 10
      // 0d4: aload 7
      // 0d6: aload 6
      // 0d8: bipush 3
      // 0d9: anewarray 263
      // 0dc: dup_x1
      // 0dd: swap
      // 0de: bipush 2
      // 0df: swap
      // 0e0: aastore
      // 0e1: dup_x1
      // 0e2: swap
      // 0e3: bipush 1
      // 0e4: swap
      // 0e5: aastore
      // 0e6: dup_x2
      // 0e7: dup_x2
      // 0e8: pop
      // 0e9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0ec: bipush 0
      // 0ed: swap
      // 0ee: aastore
      // 0ef: invokevirtual a/Wo.z ([Ljava/lang/Object;)V
      // 0f2: goto 0ff
      // 0f5: ldc2_w -8663304637412739493
      // 0f8: lload 3
      // 0f9: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/UM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fe: athrow
      // 0ff: aload 5
      // 101: getfield a/Wo.a Ljava/util/List;
      // 104: invokeinterface java/util/List.isEmpty ()Z 1
      // 109: dup
      // 10a: aload 12
      // 10c: ifnonnull 15b
      // 10f: istore 15
      // 111: lload 3
      // 112: lconst_0
      // 113: lcmp
      // 114: ifle 15c
      // 117: ldc2_w 3068282934595126362
      // 11a: lload 3
      // 11b: lcmp
      // 11c: iflt 141
      // 11f: ifeq 13f
      // 122: iload 15
      // 124: sipush 10126
      // 127: ldc2_w 3662347582281145824
      // 12a: lload 3
      // 12b: lconst_1
      // 12c: lload 3
      // 12d: lcmp
      // 12e: ifgt 298
      // 131: lxor
      // 132: invokedynamic h (IJ)I bsm=a/UM.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 137: ixor
      // 138: istore 16
      // 13a: aload 12
      // 13c: ifnull 28c
      // 13f: iload 15
      // 141: sipush 5249
      // 144: ldc2_w 2212567747124260590
      // 147: lload 3
      // 148: lxor
      // 149: invokedynamic h (IJ)I bsm=a/UM.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14e: goto 15b
      // 151: ldc2_w -8663304637412739493
      // 154: lload 3
      // 155: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/UM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15a: athrow
      // 15b: ixor
      // 15c: lconst_1
      // 15d: lload 3
      // 15e: lcmp
      // 15f: ifge 29f
      // 162: istore 16
      // 164: aload 12
      // 166: ifnull 28c
      // 169: return
      // 16a: ldc2_w -8663304637412739493
      // 16d: lload 3
      // 16e: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/UM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 173: athrow
      // 174: getstatic a/an.L La/mx;
      // 177: invokeinterface a/mx.B ()La/z1; 1
      // 17c: fload 2
      // 17d: invokeinterface a/z1.h (F)La/mz; 2
      // 182: getstatic a/an.L La/mx;
      // 185: invokeinterface a/mx.B ()La/z1; 1
      // 18a: invokeinterface a/z1.f ()La/mz; 1
      // 18f: invokevirtual a/mz.b (La/mz;)La/mz;
      // 192: astore 13
      // 194: aload 0
      // 195: getfield a/UM.s Ljava/util/List;
      // 198: invokeinterface java/util/List.clear ()V 1
      // 19d: bipush 0
      // 19e: istore 14
      // 1a0: iload 14
      // 1a2: aload 5
      // 1a4: getfield a/Wo.a Ljava/util/List;
      // 1a7: invokeinterface java/util/List.size ()I 1
      // 1ac: if_icmpge 1f3
      // 1af: aload 0
      // 1b0: getfield a/UM.s Ljava/util/List;
      // 1b3: aload 5
      // 1b5: getfield a/Wo.a Ljava/util/List;
      // 1b8: iload 14
      // 1ba: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 1bf: checkcast a/mz
      // 1c2: aload 13
      // 1c4: invokevirtual a/mz.u (La/mz;)La/mz;
      // 1c7: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 1cc: pop
      // 1cd: lload 3
      // 1ce: lconst_1
      // 1cf: lcmp
      // 1d0: ifle 214
      // 1d3: aload 12
      // 1d5: ifnonnull 214
      // 1d8: iinc 14 1
      // 1db: aload 12
      // 1dd: ifnull 1a0
      // 1e0: lconst_0
      // 1e1: lload 3
      // 1e2: lcmp
      // 1e3: ifgt 1cd
      // 1e6: goto 1f3
      // 1e9: ldc2_w -8663304637412739493
      // 1ec: lload 3
      // 1ed: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/UM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f2: athrow
      // 1f3: aload 0
      // 1f4: lconst_0
      // 1f5: lload 3
      // 1f6: lcmp
      // 1f7: ifge 272
      // 1fa: getfield a/UM.O Ljava/util/List;
      // 1fd: aload 12
      // 1ff: ifnonnull 252
      // 202: invokeinterface java/util/List.clear ()V 1
      // 207: goto 214
      // 20a: ldc2_w -8663304637412739493
      // 20d: lload 3
      // 20e: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/UM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 213: athrow
      // 214: aload 5
      // 216: getfield a/Wo.F La/SI;
      // 219: ifnull 24e
      // 21c: aload 0
      // 21d: getfield a/UM.O Ljava/util/List;
      // 220: aload 0
      // 221: aload 5
      // 223: getfield a/Wo.F La/SI;
      // 226: fload 2
      // 227: bipush 2
      // 228: anewarray 263
      // 22b: dup_x1
      // 22c: swap
      // 22d: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 230: bipush 1
      // 231: swap
      // 232: aastore
      // 233: dup_x1
      // 234: swap
      // 235: bipush 0
      // 236: swap
      // 237: aastore
      // 238: invokevirtual a/UM.r ([Ljava/lang/Object;)La/W5;
      // 23b: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 240: pop
      // 241: goto 24e
      // 244: ldc2_w -8663304637412739493
      // 247: lload 3
      // 248: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/UM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24d: athrow
      // 24e: aload 0
      // 24f: getfield a/UM.O Ljava/util/List;
      // 252: aload 0
      // 253: aload 0
      // 254: getfield a/UM.s Ljava/util/List;
      // 257: invokeinterface java/util/List.getLast ()Ljava/lang/Object; 1
      // 25c: checkcast a/mz
      // 25f: bipush 1
      // 260: anewarray 263
      // 263: dup_x1
      // 264: swap
      // 265: bipush 0
      // 266: swap
      // 267: aastore
      // 268: invokevirtual a/UM.h ([Ljava/lang/Object;)La/W5;
      // 26b: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 270: pop
      // 271: aload 0
      // 272: aload 0
      // 273: getfield a/UM.s Ljava/util/List;
      // 276: aload 0
      // 277: getfield a/UM.O Ljava/util/List;
      // 27a: bipush 2
      // 27b: anewarray 263
      // 27e: dup_x1
      // 27f: swap
      // 280: bipush 1
      // 281: swap
      // 282: aastore
      // 283: dup_x1
      // 284: swap
      // 285: bipush 0
      // 286: swap
      // 287: aastore
      // 288: invokevirtual a/UM.w ([Ljava/lang/Object;)V
      // 28b: return
      // 28c: iload 16
      // 28e: iload 15
      // 290: ixor
      // 291: sipush 10072
      // 294: ldc2_w 8752141756225772836
      // 297: lload 3
      // 298: lxor
      // 299: invokedynamic h (IJ)I bsm=a/UM.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29e: ixor
      // 29f: tableswitch 29 0 3 -463 -310 -416 -299
      // 2bc: aconst_null
      // 2bd: athrow
      // try (73 -> 76): 77 a/Pl
      // try (93 -> 102): 103 a/Pl
      // try (112 -> 138): 139 a/Pl
      // try (171 -> 179): 180 a/Pl
      // try (190 -> 193): 193 a/Pl
      // try (216 -> 236): 241 a/Pl
      // try (245 -> 254): 255 a/Pl
      // try (259 -> 284): 285 a/Pl
   }

   private List E(Object[] param1) {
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
      // 0a: lstore 2
      // 0b: dup
      // 0c: bipush 0
      // 0d: aaload
      // 0e: checkcast java/util/List
      // 11: astore 4
      // 13: pop
      // 14: getstatic a/UM.a J
      // 17: lload 2
      // 18: lxor
      // 19: lstore 2
      // 1a: ldc2_w 6763613934696573365
      // 1d: lload 2
      // 1e: invokedynamic ª (JJ)[Ljava/lang/String; bsm=a/UM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23: astore 5
      // 25: aload 4
      // 27: aload 5
      // 29: ifnonnull 51
      // 2c: invokeinterface java/util/List.size ()I 1
      // 31: bipush 3
      // 32: if_icmpge 52
      // 35: goto 42
      // 38: ldc2_w 6763820350515457091
      // 3b: lload 2
      // 3c: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/UM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41: athrow
      // 42: aload 4
      // 44: goto 51
      // 47: ldc2_w 6763820350515457091
      // 4a: lload 2
      // 4b: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/UM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50: athrow
      // 51: areturn
      // 52: new java/util/ArrayList
      // 55: dup
      // 56: aload 4
      // 58: invokeinterface java/util/List.size ()I 1
      // 5d: bipush 2
      // 5e: imul
      // 5f: invokespecial java/util/ArrayList.<init> (I)V
      // 62: astore 6
      // 64: aload 6
      // 66: aload 4
      // 68: invokeinterface java/util/List.getFirst ()Ljava/lang/Object; 1
      // 6d: checkcast a/mz
      // 70: invokevirtual java/util/ArrayList.add (Ljava/lang/Object;)Z
      // 73: pop
      // 74: bipush 1
      // 75: istore 7
      // 77: iload 7
      // 79: aload 4
      // 7b: invokeinterface java/util/List.size ()I 1
      // 80: if_icmpge df
      // 83: aload 4
      // 85: iload 7
      // 87: bipush 1
      // 88: isub
      // 89: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 8e: checkcast a/mz
      // 91: astore 8
      // 93: aload 5
      // 95: lload 2
      // 96: lconst_0
      // 97: lcmp
      // 98: ifle a7
      // 9b: ifnonnull f5
      // 9e: aload 4
      // a0: iload 7
      // a2: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // a7: checkcast a/mz
      // aa: aload 8
      // ac: invokevirtual a/mz.b (La/mz;)La/mz;
      // af: astore 9
      // b1: aload 5
      // b3: aload 6
      // b5: aload 8
      // b7: aload 9
      // b9: ldc2_w 0.25
      // bc: invokevirtual a/mz.W (D)La/mz;
      // bf: invokevirtual a/mz.u (La/mz;)La/mz;
      // c2: invokevirtual java/util/ArrayList.add (Ljava/lang/Object;)Z
      // c5: pop
      // c6: aload 6
      // c8: aload 8
      // ca: aload 9
      // cc: ldc2_w 0.75
      // cf: invokevirtual a/mz.W (D)La/mz;
      // d2: invokevirtual a/mz.u (La/mz;)La/mz;
      // d5: invokevirtual java/util/ArrayList.add (Ljava/lang/Object;)Z
      // d8: pop
      // d9: iinc 7 1
      // dc: ifnull 77
      // df: aload 6
      // e1: lload 2
      // e2: lconst_1
      // e3: lcmp
      // e4: iflt 8e
      // e7: aload 4
      // e9: invokeinterface java/util/List.getLast ()Ljava/lang/Object; 1
      // ee: checkcast a/mz
      // f1: invokevirtual java/util/ArrayList.add (Ljava/lang/Object;)Z
      // f4: pop
      // f5: aload 6
      // f7: areturn
      // try (21 -> 27): 28 a/Pl
      // try (24 -> 33): 34 a/Pl
   }

   private boolean M(Object[] param1) {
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
      // 04: checkcast java/lang/Boolean
      // 07: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 0a: istore 2
      // 0b: dup
      // 0c: bipush 1
      // 0d: aaload
      // 0e: checkcast java/lang/Long
      // 11: invokevirtual java/lang/Long.longValue ()J
      // 14: lstore 3
      // 15: dup
      // 16: bipush 0
      // 17: aaload
      // 18: checkcast a/SI
      // 1b: astore 5
      // 1d: pop
      // 1e: getstatic a/UM.a J
      // 21: lload 3
      // 22: lxor
      // 23: lstore 3
      // 24: ldc2_w -3425527664798915554
      // 27: lload 3
      // 28: invokedynamic ª (JJ)[Ljava/lang/String; bsm=a/UM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d: astore 6
      // 2f: aload 5
      // 31: invokeinterface a/SI.m ()Z 1
      // 36: aload 6
      // 38: ifnonnull 83
      // 3b: ifeq 82
      // 3e: goto 4b
      // 41: ldc2_w -3425320183825980952
      // 44: lload 3
      // 45: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/UM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a: athrow
      // 4b: getstatic a/an.L La/mx;
      // 4e: invokeinterface a/mx.B ()La/z1; 1
      // 53: aload 5
      // 55: invokeinterface a/z1.T (La/SI;)Z 2
      // 5a: lconst_0
      // 5b: lload 3
      // 5c: lcmp
      // 5d: ifge 85
      // 60: aload 6
      // 62: ifnonnull 85
      // 65: goto 72
      // 68: ldc2_w -3425320183825980952
      // 6b: lload 3
      // 6c: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/UM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 71: athrow
      // 72: ifeq 84
      // 75: goto 82
      // 78: ldc2_w -3425320183825980952
      // 7b: lload 3
      // 7c: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/UM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 81: athrow
      // 82: bipush 0
      // 83: ireturn
      // 84: iload 2
      // 85: aload 6
      // 87: ifnonnull ed
      // 8a: ifeq ec
      // 8d: goto 9a
      // 90: ldc2_w -3425320183825980952
      // 93: lload 3
      // 94: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/UM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 99: athrow
      // 9a: aload 5
      // 9c: instanceof a/CEs
      // 9f: aload 6
      // a1: ifnonnull ed
      // a4: goto b1
      // a7: ldc2_w -3425320183825980952
      // aa: lload 3
      // ab: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/UM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b0: athrow
      // b1: ifeq ec
      // b4: goto c1
      // b7: ldc2_w -3425320183825980952
      // ba: lload 3
      // bb: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/UM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c0: athrow
      // c1: aload 5
      // c3: checkcast a/CEs
      // c6: astore 7
      // c8: getstatic a/an.L La/mx;
      // cb: invokeinterface a/mx.B ()La/z1; 1
      // d0: aload 7
      // d2: invokeinterface a/z1.O (La/CEs;)Z 2
      // d7: aload 6
      // d9: ifnonnull ed
      // dc: ifeq f0
      // df: goto ec
      // e2: ldc2_w -3425320183825980952
      // e5: lload 3
      // e6: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/UM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // eb: athrow
      // ec: bipush 1
      // ed: goto f1
      // f0: bipush 0
      // f1: ireturn
      // try (27 -> 32): 33 a/Pl
      // try (31 -> 47): 48 a/Pl
      // try (37 -> 53): 54 a/Pl
      // try (61 -> 64): 65 a/Pl
      // try (63 -> 73): 74 a/Pl
      // try (69 -> 79): 80 a/Pl
      // try (87 -> 94): 95 a/Pl
   }

   private W5 r(Object[] var1) {
      SI var3 = (SI)var1[0];
      return var3.r().o(var3.h((Float)var1[1]).b(var3.f()));
   }

   private W5 h(Object[] var1) {
      return W5.u((mz)var1[0], 0.6, 0.6, 0.6);
   }

   private void w(Object[] var1) {
      BW.v((List<mz>)var1[0], this.r.C());
      BW.T((List<W5>)var1[1], this.g.C(), this.V.C(), this.A.f());
   }

   @Generated
   public AG e() {
      return this.r;
   }

   @Generated
   public AG r() {
      return this.g;
   }

   @Generated
   public AG w() {
      return this.V;
   }

   @Generated
   public AQ s() {
      return this.A;
   }

   static {
      a();
      long var0 = a ^ 140370802001856L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[33];
      int var5 = 0;
      String var6 = "\u0093÷\u001b?q§1íÏ^ä\u009e´(µ\u009cñ&j\u0091º, \u001c¾\u0013c÷Î^\u000f\u0015¾ø½áã\u008d\\\u0081\u009dÿÍH\u008c\u0018Áoaß±V\u0093VîÄõ\u0095Þ\n\u0080Elÿl\u0016}IÈ\u0013\b\u009cqzé1òLoÌû\t\u0017\u0082¦ø¦bj£\u0016XYö\u008fÔ{¾-À\u000f@ÎmX£1Acwäeë\u0080d\n¾6¶¤cìÚÐ28ëHÔq(\u008fëý*Xu?[b$¨\u007f.Ù^J\"¬X7b \u009a MVKmv\u009a¯\u0093]=\u00ad\u0006Y»'Ùßä¸m\u0099×\u001eµ+f\u007f>.}á\u0001\u0019øL®¾åÍu\u008dò\u0017æ\u001e`}Â\u0088«Lo\u0098j¥\u0087ËÅTp\u001f\fçÖâ\u009d¬«L\u001aË9±sè#\u0094}àe\u008cÃJ#\u001dÕ¦Í\u001cöK\u001c|";
      int var7 = "\u0093÷\u001b?q§1íÏ^ä\u009e´(µ\u009cñ&j\u0091º, \u001c¾\u0013c÷Î^\u000f\u0015¾ø½áã\u008d\\\u0081\u009dÿÍH\u008c\u0018Áoaß±V\u0093VîÄõ\u0095Þ\n\u0080Elÿl\u0016}IÈ\u0013\b\u009cqzé1òLoÌû\t\u0017\u0082¦ø¦bj£\u0016XYö\u008fÔ{¾-À\u000f@ÎmX£1Acwäeë\u0080d\n¾6¶¤cìÚÐ28ëHÔq(\u008fëý*Xu?[b$¨\u007f.Ù^J\"¬X7b \u009a MVKmv\u009a¯\u0093]=\u00ad\u0006Y»'Ùßä¸m\u0099×\u001eµ+f\u007f>.}á\u0001\u0019øL®¾åÍu\u008dò\u0017æ\u001e`}Â\u0088«Lo\u0098j¥\u0087ËÅTp\u001f\fçÖâ\u009d¬«L\u001aË9±sè#\u0094}àe\u008cÃJ#\u001dÕ¦Í\u001cöK\u001c|"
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

                  var6 = "ib\u0017/g\u0085$e¼/\u0087µ\u0093¬\u0089x";
                  var7 = "ib\u0017/g\u0085$e¼/\u0087µ\u0093¬\u0089x".length();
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 32188;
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
         throw new RuntimeException("a/UM", var15);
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
         throw new RuntimeException("a/UM" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (h[var4] != null) {
         return var4;
      }

      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 42;
         case 1 -> 29;
         case 2 -> 4;
         case 3 -> 52;
         case 4 -> 26;
         case 5 -> 6;
         case 6 -> 17;
         case 7 -> 23;
         case 8 -> 10;
         case 9 -> 58;
         case 10 -> 44;
         case 11 -> 39;
         case 12 -> 16;
         case 13 -> 36;
         case 14 -> 59;
         case 15 -> 61;
         case 16 -> 35;
         case 17 -> 14;
         case 18 -> 34;
         case 19 -> 37;
         case 20 -> 49;
         case 21 -> 21;
         case 22 -> 25;
         case 23 -> 47;
         case 24 -> 54;
         case 25 -> 27;
         case 26 -> 20;
         case 27 -> 12;
         case 28 -> 46;
         case 29 -> 15;
         case 30 -> 62;
         case 31 -> 18;
         case 32 -> 33;
         case 33 -> 30;
         case 34 -> 11;
         case 35 -> 5;
         case 36 -> 1;
         case 37 -> 45;
         case 38 -> 55;
         case 39 -> 43;
         case 40 -> 22;
         case 41 -> 40;
         case 42 -> 57;
         case 43 -> 2;
         case 44 -> 7;
         case 45 -> 53;
         case 46 -> 48;
         case 47 -> 19;
         case 48 -> 63;
         case 49 -> 8;
         case 50 -> 38;
         case 51 -> 3;
         case 52 -> 9;
         case 53 -> 60;
         case 54 -> 32;
         case 55 -> 56;
         case 56 -> 31;
         case 57 -> 28;
         case 58 -> 51;
         case 59 -> 41;
         case 60 -> 24;
         case 61 -> 13;
         case 62 -> 50;
         default -> 0;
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

      h[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      f[0] = "4kZQ";
      f[1] = "'P\\Cg\u001aRpWLvU/hDK\u007f\u001cG";
      f[2] = "8\u000f\u000fe";
      f[3] = "\u007f\u00155Z";
      f[4] = "\u0013T@\u001a\u0000G\u0018[QUaI\u0013PU\u000f";
      f[5] = "8\u0007G4,5hKC\f2R|\u000fGh0/i\u0015S\f";
      f[6] = "(2\u0000(4ap7\r(Ty\u0011wE$o.iqO3e\u0010+5[yjh-?LsT";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(h[var4], false, UM.class.getClassLoader());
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

      String var6 = h[var4];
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
            var12 = b(344864636908774L, 0L);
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

      String var6 = h[var4];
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
            var23 = b(344864636908774L, 0L);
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
            var23 = b(344864636908774L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'e' && var8 != 209 && var8 != 213 && var8 != 193) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'i') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 170) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'e') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 209) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 213) {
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
         throw new RuntimeException("a/UM" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
