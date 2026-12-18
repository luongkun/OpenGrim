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
import java.util.function.Consumer;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public class wR {
   private final CNw R;
   private final Pq<wP> y;
   private final Pq<cK> o;
   private final Pq<PH> i;
   private final CA Y;
   private static final long a = odd.oq(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final ConcurrentMap f;
   private static final Map g;
   private static final Object[] h = new Object[7];
   private static final String[] j = new String[7];

   public wR() {
      long var1 = a ^ 84451648946264L;
      long var10001 = var1 ^ 51455097055336L;
      int var3 = (int)((var1 ^ 51455097055336L) >>> 48);
      int var4 = (int)((var1 ^ 51455097055336L) << 16 >>> 48);
      int var5 = (int)(var10001 << 32 >>> 32);
      long var6 = var1 ^ 93891328706827L;
      long var8 = var1 ^ 31501279814748L;
      super();
      this.R = new CNw(od.L);
      this.y = new Pq<>((char)var3::new);
      this.o = new Pq<>(var8::new);
      this.i = new Pq<>(var6::new);
      this.Y = new CA();
   }

   public void z(l3 param1, iC param2, pD param3, boolean param4, double param5) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/wR.a J
      // 003: ldc2_w 134526826493191
      // 006: lxor
      // 007: lstore 7
      // 009: lload 7
      // 00b: dup2
      // 00c: ldc2_w 140710731442731
      // 00f: lxor
      // 010: lstore 9
      // 012: dup2
      // 013: ldc2_w 42368724180837
      // 016: lxor
      // 017: lstore 11
      // 019: dup2
      // 01a: ldc2_w 93169674059157
      // 01d: lxor
      // 01e: lstore 13
      // 020: pop2
      // 021: ldc2_w 8359234801028033018
      // 024: lload 7
      // 026: invokedynamic Ê (JJ)[Ljava/lang/String; bsm=a/wR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02b: astore 15
      // 02d: aload 3
      // 02e: invokeinterface a/pD.properties ()La/m; 1
      // 033: invokevirtual a/m.fJ ()Z
      // 036: aload 15
      // 038: ifnonnull 077
      // 03b: ifeq 095
      // 03e: goto 04c
      // 041: ldc2_w 8358964322752018642
      // 044: lload 7
      // 046: invokedynamic Ê (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/wR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04b: athrow
      // 04c: aload 1
      // 04d: bipush 0
      // 04e: anewarray 4
      // 051: invokevirtual a/l3.k ([Ljava/lang/Object;)D
      // 054: aload 15
      // 056: ifnonnull 090
      // 059: goto 067
      // 05c: ldc2_w 8358964322752018642
      // 05f: lload 7
      // 061: invokedynamic Ê (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/wR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 066: athrow
      // 067: dconst_0
      // 068: dcmpg
      // 069: goto 077
      // 06c: ldc2_w 8358964322752018642
      // 06f: lload 7
      // 071: invokedynamic Ê (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/wR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 076: athrow
      // 077: ifle 095
      // 07a: aload 1
      // 07b: bipush 0
      // 07c: anewarray 4
      // 07f: invokevirtual a/l3.X ([Ljava/lang/Object;)D
      // 082: goto 090
      // 085: ldc2_w 8358964322752018642
      // 088: lload 7
      // 08a: invokedynamic Ê (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/wR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08f: athrow
      // 090: dconst_0
      // 091: dcmpg
      // 092: ifgt 0a1
      // 095: return
      // 096: ldc2_w 8358964322752018642
      // 099: lload 7
      // 09b: invokedynamic Ê (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/wR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a0: athrow
      // 0a1: aload 0
      // 0a2: aload 3
      // 0a3: bipush 1
      // 0a4: anewarray 4
      // 0a7: dup_x1
      // 0a8: swap
      // 0a9: bipush 0
      // 0aa: swap
      // 0ab: aastore
      // 0ac: invokevirtual a/wR.S ([Ljava/lang/Object;)La/w8;
      // 0af: astore 16
      // 0b1: aload 16
      // 0b3: aload 15
      // 0b5: ifnonnull 0ec
      // 0b8: getstatic a/w8.K La/w8;
      // 0bb: if_acmpne 0ea
      // 0be: goto 0cc
      // 0c1: ldc2_w 8358964322752018642
      // 0c4: lload 7
      // 0c6: invokedynamic Ê (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/wR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cb: athrow
      // 0cc: new java/lang/IllegalArgumentException
      // 0cf: dup
      // 0d0: aload 3
      // 0d1: invokeinterface a/pD.getClass ()Ljava/lang/Class; 1
      // 0d6: invokevirtual java/lang/Class.getSimpleName ()Ljava/lang/String;
      // 0d9: pop
      // 0da: aconst_null
      // 0db: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 0de: athrow
      // 0df: ldc2_w 8358964322752018642
      // 0e2: lload 7
      // 0e4: invokedynamic Ê (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/wR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e9: athrow
      // 0ea: aload 16
      // 0ec: getstatic a/w8.r La/w8;
      // 0ef: if_acmpne 115
      // 0f2: aload 3
      // 0f3: invokestatic a/C0b.i (La/pD;)D
      // 0f6: dconst_0
      // 0f7: dcmpg
      // 0f8: ifgt 115
      // 0fb: goto 109
      // 0fe: ldc2_w 8358964322752018642
      // 101: lload 7
      // 103: invokedynamic Ê (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/wR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 108: athrow
      // 109: return
      // 10a: ldc2_w 8358964322752018642
      // 10d: lload 7
      // 10f: invokedynamic Ê (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/wR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 114: athrow
      // 115: aload 0
      // 116: aload 1
      // 117: aload 2
      // 118: aload 3
      // 119: invokestatic a/C0b.t (La/pD;)I
      // 11c: lload 9
      // 11e: bipush 4
      // 11f: anewarray 4
      // 122: dup_x2
      // 123: dup_x2
      // 124: pop
      // 125: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 128: bipush 3
      // 129: swap
      // 12a: aastore
      // 12b: dup_x1
      // 12c: swap
      // 12d: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 130: bipush 2
      // 131: swap
      // 132: aastore
      // 133: dup_x1
      // 134: swap
      // 135: bipush 1
      // 136: swap
      // 137: aastore
      // 138: dup_x1
      // 139: swap
      // 13a: bipush 0
      // 13b: swap
      // 13c: aastore
      // 13d: invokevirtual a/wR.h ([Ljava/lang/Object;)La/CA;
      // 140: pop
      // 141: aload 0
      // 142: lload 13
      // 144: aload 3
      // 145: bipush 2
      // 146: anewarray 4
      // 149: dup_x1
      // 14a: swap
      // 14b: bipush 1
      // 14c: swap
      // 14d: aastore
      // 14e: dup_x2
      // 14f: dup_x2
      // 150: pop
      // 151: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 154: bipush 0
      // 155: swap
      // 156: aastore
      // 157: invokestatic a/wR.E ([Ljava/lang/Object;)La/n_;
      // 15a: aload 0
      // 15b: bipush 0
      // 15c: anewarray 4
      // 15f: invokevirtual a/wR.v ([Ljava/lang/Object;)La/wP;
      // 162: aload 1
      // 163: aload 16
      // 165: aload 3
      // 166: iload 4
      // 168: dload 5
      // 16a: lload 11
      // 16c: bipush 6
      // 16e: anewarray 4
      // 171: dup_x2
      // 172: dup_x2
      // 173: pop
      // 174: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 177: bipush 5
      // 178: swap
      // 179: aastore
      // 17a: dup_x2
      // 17b: dup_x2
      // 17c: pop
      // 17d: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 180: bipush 4
      // 181: swap
      // 182: aastore
      // 183: dup_x1
      // 184: swap
      // 185: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 188: bipush 3
      // 189: swap
      // 18a: aastore
      // 18b: dup_x1
      // 18c: swap
      // 18d: bipush 2
      // 18e: swap
      // 18f: aastore
      // 190: dup_x1
      // 191: swap
      // 192: bipush 1
      // 193: swap
      // 194: aastore
      // 195: dup_x1
      // 196: swap
      // 197: bipush 0
      // 198: swap
      // 199: aastore
      // 19a: invokevirtual a/wP.j ([Ljava/lang/Object;)La/wP;
      // 19d: bipush 2
      // 19e: anewarray 4
      // 1a1: dup_x1
      // 1a2: swap
      // 1a3: bipush 1
      // 1a4: swap
      // 1a5: aastore
      // 1a6: dup_x1
      // 1a7: swap
      // 1a8: bipush 0
      // 1a9: swap
      // 1aa: aastore
      // 1ab: invokevirtual a/wR.C ([Ljava/lang/Object;)V
      // 1ae: return
      // try (22 -> 28): 29 java/lang/IllegalArgumentException
      // try (27 -> 39): 40 java/lang/IllegalArgumentException
      // try (33 -> 46): 47 java/lang/IllegalArgumentException
      // try (51 -> 56): 57 java/lang/IllegalArgumentException
      // try (61 -> 65): 65 java/lang/IllegalArgumentException
      // try (80 -> 85): 86 java/lang/IllegalArgumentException
      // try (83 -> 99): 99 java/lang/IllegalArgumentException
      // try (104 -> 111): 112 java/lang/IllegalArgumentException
      // try (106 -> 117): 117 java/lang/IllegalArgumentException
   }

   private static n_ E(Object[] var0) {
      long var2 = (Long)var0[0];
      var2 = a ^ var2;
      String[] var10000 = c<"Ê">(-3993668823202572952L, var2);
      fY var5 = fY.D(((pD)var0[1]).properties().Ci());
      String[] var4 = var10000;

      try {
         if (var4 != null) {
            return var5.G(new Object[0]);
         }

         if (var5 == null) {
            return n_.gM;
         }
      } catch (IllegalArgumentException var6) {
         throw c<"Ê">(var6, -3993754582384475072L, var2);
      }

      return var5.G(new Object[0]);
   }

   void j(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 7
      // 004: aaload
      // 005: checkcast a/pD
      // 008: astore 9
      // 00a: dup
      // 00b: bipush 2
      // 00c: aaload
      // 00d: checkcast a/yZ
      // 010: astore 8
      // 012: dup
      // 013: bipush 8
      // 015: aaload
      // 016: checkcast java/lang/Long
      // 019: invokevirtual java/lang/Long.longValue ()J
      // 01c: lstore 6
      // 01e: dup
      // 01f: bipush 0
      // 020: aaload
      // 021: checkcast a/l3
      // 024: astore 3
      // 025: dup
      // 026: bipush 3
      // 027: aaload
      // 028: checkcast java/lang/Float
      // 02b: invokevirtual java/lang/Float.floatValue ()F
      // 02e: fstore 10
      // 030: dup
      // 031: bipush 5
      // 032: aaload
      // 033: checkcast java/lang/Float
      // 036: invokevirtual java/lang/Float.floatValue ()F
      // 039: fstore 4
      // 03b: dup
      // 03c: bipush 4
      // 03d: aaload
      // 03e: checkcast java/lang/Float
      // 041: invokevirtual java/lang/Float.floatValue ()F
      // 044: fstore 2
      // 045: dup
      // 046: bipush 1
      // 047: aaload
      // 048: checkcast a/iC
      // 04b: astore 5
      // 04d: dup
      // 04e: bipush 6
      // 050: aaload
      // 051: checkcast java/lang/Float
      // 054: invokevirtual java/lang/Float.floatValue ()F
      // 057: fstore 11
      // 059: pop
      // 05a: getstatic a/wR.a J
      // 05d: lload 6
      // 05f: lxor
      // 060: lstore 6
      // 062: lload 6
      // 064: dup2
      // 065: ldc2_w 88381919964915
      // 068: lxor
      // 069: lstore 12
      // 06b: dup2
      // 06c: ldc2_w 25341037938821
      // 06f: lxor
      // 070: lstore 14
      // 072: dup2
      // 073: ldc2_w 66285034151739
      // 076: lxor
      // 077: lstore 16
      // 079: pop2
      // 07a: ldc2_w 1634700247322233684
      // 07d: lload 6
      // 07f: invokedynamic Ê (JJ)[Ljava/lang/String; bsm=a/wR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 084: astore 18
      // 086: aload 9
      // 088: invokeinterface a/pD.properties ()La/m; 1
      // 08d: invokevirtual a/m.fJ ()Z
      // 090: aload 18
      // 092: ifnonnull 0cb
      // 095: ifne 0a7
      // 098: goto 0a6
      // 09b: ldc2_w 1634640872110119548
      // 09e: lload 6
      // 0a0: invokedynamic Ê (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/wR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a5: athrow
      // 0a6: return
      // 0a7: aload 3
      // 0a8: bipush 0
      // 0a9: anewarray 4
      // 0ac: invokevirtual a/l3.k ([Ljava/lang/Object;)D
      // 0af: dconst_0
      // 0b0: lconst_1
      // 0b1: lload 6
      // 0b3: lcmp
      // 0b4: ifgt 0ff
      // 0b7: aload 18
      // 0b9: ifnonnull 0ff
      // 0bc: dcmpg
      // 0bd: goto 0cb
      // 0c0: ldc2_w 1634640872110119548
      // 0c3: lload 6
      // 0c5: invokedynamic Ê (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/wR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ca: athrow
      // 0cb: ifle 11b
      // 0ce: aload 3
      // 0cf: bipush 0
      // 0d0: anewarray 4
      // 0d3: invokevirtual a/l3.X ([Ljava/lang/Object;)D
      // 0d6: lload 6
      // 0d8: lconst_1
      // 0d9: lcmp
      // 0da: ifle 116
      // 0dd: aload 18
      // 0df: ifnonnull 116
      // 0e2: goto 0f0
      // 0e5: ldc2_w 1634640872110119548
      // 0e8: lload 6
      // 0ea: invokedynamic Ê (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/wR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ef: athrow
      // 0f0: dconst_0
      // 0f1: goto 0ff
      // 0f4: ldc2_w 1634640872110119548
      // 0f7: lload 6
      // 0f9: invokedynamic Ê (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/wR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fe: athrow
      // 0ff: dcmpg
      // 100: ifle 11b
      // 103: aload 9
      // 105: invokestatic a/C0b.i (La/pD;)D
      // 108: goto 116
      // 10b: ldc2_w 1634640872110119548
      // 10e: lload 6
      // 110: invokedynamic Ê (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/wR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 115: athrow
      // 116: dconst_0
      // 117: dcmpg
      // 118: ifgt 127
      // 11b: return
      // 11c: ldc2_w 1634640872110119548
      // 11f: lload 6
      // 121: invokedynamic Ê (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/wR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 126: athrow
      // 127: aload 0
      // 128: aload 3
      // 129: aload 5
      // 12b: aload 9
      // 12d: invokestatic a/C0b.t (La/pD;)I
      // 130: lload 14
      // 132: bipush 4
      // 133: anewarray 4
      // 136: dup_x2
      // 137: dup_x2
      // 138: pop
      // 139: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 13c: bipush 3
      // 13d: swap
      // 13e: aastore
      // 13f: dup_x1
      // 140: swap
      // 141: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 144: bipush 2
      // 145: swap
      // 146: aastore
      // 147: dup_x1
      // 148: swap
      // 149: bipush 1
      // 14a: swap
      // 14b: aastore
      // 14c: dup_x1
      // 14d: swap
      // 14e: bipush 0
      // 14f: swap
      // 150: aastore
      // 151: invokevirtual a/wR.h ([Ljava/lang/Object;)La/CA;
      // 154: fload 10
      // 156: fload 2
      // 157: fload 4
      // 159: fload 11
      // 15b: bipush 4
      // 15c: anewarray 4
      // 15f: dup_x1
      // 160: swap
      // 161: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 164: bipush 3
      // 165: swap
      // 166: aastore
      // 167: dup_x1
      // 168: swap
      // 169: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 16c: bipush 2
      // 16d: swap
      // 16e: aastore
      // 16f: dup_x1
      // 170: swap
      // 171: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 174: bipush 1
      // 175: swap
      // 176: aastore
      // 177: dup_x1
      // 178: swap
      // 179: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 17c: bipush 0
      // 17d: swap
      // 17e: aastore
      // 17f: invokevirtual a/CA.A ([Ljava/lang/Object;)La/CA;
      // 182: pop
      // 183: aload 0
      // 184: lload 16
      // 186: aload 9
      // 188: bipush 2
      // 189: anewarray 4
      // 18c: dup_x1
      // 18d: swap
      // 18e: bipush 1
      // 18f: swap
      // 190: aastore
      // 191: dup_x2
      // 192: dup_x2
      // 193: pop
      // 194: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 197: bipush 0
      // 198: swap
      // 199: aastore
      // 19a: invokestatic a/wR.E ([Ljava/lang/Object;)La/n_;
      // 19d: aload 0
      // 19e: bipush 0
      // 19f: anewarray 4
      // 1a2: invokevirtual a/wR.v ([Ljava/lang/Object;)La/wP;
      // 1a5: aload 3
      // 1a6: lload 12
      // 1a8: aload 8
      // 1aa: aload 9
      // 1ac: bipush 4
      // 1ad: anewarray 4
      // 1b0: dup_x1
      // 1b1: swap
      // 1b2: bipush 3
      // 1b3: swap
      // 1b4: aastore
      // 1b5: dup_x1
      // 1b6: swap
      // 1b7: bipush 2
      // 1b8: swap
      // 1b9: aastore
      // 1ba: dup_x2
      // 1bb: dup_x2
      // 1bc: pop
      // 1bd: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1c0: bipush 1
      // 1c1: swap
      // 1c2: aastore
      // 1c3: dup_x1
      // 1c4: swap
      // 1c5: bipush 0
      // 1c6: swap
      // 1c7: aastore
      // 1c8: invokevirtual a/wP.W ([Ljava/lang/Object;)La/wP;
      // 1cb: bipush 2
      // 1cc: anewarray 4
      // 1cf: dup_x1
      // 1d0: swap
      // 1d1: bipush 1
      // 1d2: swap
      // 1d3: aastore
      // 1d4: dup_x1
      // 1d5: swap
      // 1d6: bipush 0
      // 1d7: swap
      // 1d8: aastore
      // 1d9: invokevirtual a/wR.C ([Ljava/lang/Object;)V
      // 1dc: return
      // try (74 -> 80): 81 java/lang/IllegalArgumentException
      // try (86 -> 98): 99 java/lang/IllegalArgumentException
      // try (103 -> 114): 115 java/lang/IllegalArgumentException
      // try (104 -> 120): 121 java/lang/IllegalArgumentException
      // try (125 -> 129): 130 java/lang/IllegalArgumentException
      // try (134 -> 138): 138 java/lang/IllegalArgumentException
   }

   void c(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 4
      // 003: aaload
      // 004: checkcast java/lang/Double
      // 007: invokevirtual java/lang/Double.doubleValue ()D
      // 00a: dstore 5
      // 00c: dup
      // 00d: bipush 3
      // 00e: aaload
      // 00f: checkcast java/lang/Long
      // 012: invokevirtual java/lang/Long.longValue ()J
      // 015: lstore 3
      // 016: dup
      // 017: bipush 2
      // 018: aaload
      // 019: checkcast java/lang/Boolean
      // 01c: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 01f: istore 8
      // 021: dup
      // 022: bipush 1
      // 023: aaload
      // 024: checkcast a/iC
      // 027: astore 7
      // 029: dup
      // 02a: bipush 0
      // 02b: aaload
      // 02c: checkcast a/l3
      // 02f: astore 2
      // 030: pop
      // 031: getstatic a/wR.a J
      // 034: lload 3
      // 035: lxor
      // 036: lstore 3
      // 037: lload 3
      // 038: dup2
      // 039: ldc2_w 64821634631239
      // 03c: lxor
      // 03d: lstore 9
      // 03f: dup2
      // 040: ldc2_w 127062994304719
      // 043: lxor
      // 044: lstore 11
      // 046: pop2
      // 047: ldc2_w 2370577489678417182
      // 04a: lload 3
      // 04b: invokedynamic Ê (JJ)[Ljava/lang/String; bsm=a/wR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 050: astore 13
      // 052: aload 2
      // 053: bipush 0
      // 054: anewarray 4
      // 057: invokevirtual a/l3.k ([Ljava/lang/Object;)D
      // 05a: dconst_0
      // 05b: aload 13
      // 05d: ifnonnull 087
      // 060: dcmpg
      // 061: ifle 08b
      // 064: goto 071
      // 067: ldc2_w 2370315804391926838
      // 06a: lload 3
      // 06b: invokedynamic Ê (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/wR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 070: athrow
      // 071: aload 2
      // 072: bipush 0
      // 073: anewarray 4
      // 076: invokevirtual a/l3.X ([Ljava/lang/Object;)D
      // 079: dconst_0
      // 07a: goto 087
      // 07d: ldc2_w 2370315804391926838
      // 080: lload 3
      // 081: invokedynamic Ê (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/wR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 086: athrow
      // 087: dcmpg
      // 088: ifgt 096
      // 08b: return
      // 08c: ldc2_w 2370315804391926838
      // 08f: lload 3
      // 090: invokedynamic Ê (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/wR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 095: athrow
      // 096: aload 0
      // 097: aload 2
      // 098: aload 7
      // 09a: getstatic a/od.T La/od;
      // 09d: invokevirtual a/od.m ()I
      // 0a0: lload 11
      // 0a2: bipush 4
      // 0a3: anewarray 4
      // 0a6: dup_x2
      // 0a7: dup_x2
      // 0a8: pop
      // 0a9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0ac: bipush 3
      // 0ad: swap
      // 0ae: aastore
      // 0af: dup_x1
      // 0b0: swap
      // 0b1: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0b4: bipush 2
      // 0b5: swap
      // 0b6: aastore
      // 0b7: dup_x1
      // 0b8: swap
      // 0b9: bipush 1
      // 0ba: swap
      // 0bb: aastore
      // 0bc: dup_x1
      // 0bd: swap
      // 0be: bipush 0
      // 0bf: swap
      // 0c0: aastore
      // 0c1: invokevirtual a/wR.h ([Ljava/lang/Object;)La/CA;
      // 0c4: pop
      // 0c5: aload 0
      // 0c6: getstatic a/n_.c La/n_;
      // 0c9: aload 0
      // 0ca: bipush 0
      // 0cb: anewarray 4
      // 0ce: invokevirtual a/wR.v ([Ljava/lang/Object;)La/wP;
      // 0d1: lload 9
      // 0d3: aload 2
      // 0d4: iload 8
      // 0d6: dload 5
      // 0d8: bipush 4
      // 0d9: anewarray 4
      // 0dc: dup_x2
      // 0dd: dup_x2
      // 0de: pop
      // 0df: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0e2: bipush 3
      // 0e3: swap
      // 0e4: aastore
      // 0e5: dup_x1
      // 0e6: swap
      // 0e7: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 0ea: bipush 2
      // 0eb: swap
      // 0ec: aastore
      // 0ed: dup_x1
      // 0ee: swap
      // 0ef: bipush 1
      // 0f0: swap
      // 0f1: aastore
      // 0f2: dup_x2
      // 0f3: dup_x2
      // 0f4: pop
      // 0f5: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0f8: bipush 0
      // 0f9: swap
      // 0fa: aastore
      // 0fb: invokevirtual a/wP.z ([Ljava/lang/Object;)La/wP;
      // 0fe: bipush 2
      // 0ff: anewarray 4
      // 102: dup_x1
      // 103: swap
      // 104: bipush 1
      // 105: swap
      // 106: aastore
      // 107: dup_x1
      // 108: swap
      // 109: bipush 0
      // 10a: swap
      // 10b: aastore
      // 10c: invokevirtual a/wR.C ([Ljava/lang/Object;)V
      // 10f: return
      // try (48 -> 57): 58 java/lang/IllegalArgumentException
      // try (55 -> 67): 68 java/lang/IllegalArgumentException
      // try (72 -> 75): 75 java/lang/IllegalArgumentException
   }

   void I(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 4
      // 003: aaload
      // 004: checkcast a/Vz
      // 007: astore 8
      // 009: dup
      // 00a: bipush 2
      // 00b: aaload
      // 00c: checkcast java/lang/Integer
      // 00f: invokevirtual java/lang/Integer.intValue ()I
      // 012: istore 2
      // 013: dup
      // 014: bipush 5
      // 015: aaload
      // 016: checkcast java/lang/Double
      // 019: invokevirtual java/lang/Double.doubleValue ()D
      // 01c: dstore 5
      // 01e: dup
      // 01f: bipush 3
      // 020: aaload
      // 021: checkcast a/iC
      // 024: astore 9
      // 026: dup
      // 027: bipush 0
      // 028: aaload
      // 029: checkcast java/lang/Long
      // 02c: invokevirtual java/lang/Long.longValue ()J
      // 02f: lstore 3
      // 030: dup
      // 031: bipush 1
      // 032: aaload
      // 033: checkcast a/l3
      // 036: astore 7
      // 038: pop
      // 039: lload 3
      // 03a: bipush 8
      // 03c: lshl
      // 03d: iload 2
      // 03e: i2l
      // 03f: bipush 56
      // 041: lshl
      // 042: bipush 56
      // 044: lushr
      // 045: lor
      // 046: getstatic a/wR.a J
      // 049: lxor
      // 04a: lstore 10
      // 04c: lload 10
      // 04e: dup2
      // 04f: ldc2_w 93171251987638
      // 052: lxor
      // 053: lstore 12
      // 055: pop2
      // 056: ldc2_w 5976243641621073684
      // 059: lload 10
      // 05b: invokedynamic Ê (JJ)[Ljava/lang/String; bsm=a/wR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 060: aload 8
      // 062: invokevirtual a/Vz.jH ()La/pD;
      // 065: astore 16
      // 067: astore 14
      // 069: aload 16
      // 06b: aload 14
      // 06d: ifnonnull 094
      // 070: instanceof a/sz
      // 073: ifeq 09e
      // 076: goto 084
      // 079: ldc2_w 5976021537496833596
      // 07c: lload 10
      // 07e: invokedynamic Ê (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/wR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 083: athrow
      // 084: aload 16
      // 086: goto 094
      // 089: ldc2_w 5976021537496833596
      // 08c: lload 10
      // 08e: invokedynamic Ê (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/wR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 093: athrow
      // 094: checkcast a/sz
      // 097: astore 15
      // 099: aload 14
      // 09b: ifnull 0aa
      // 09e: return
      // 09f: ldc2_w 5976021537496833596
      // 0a2: lload 10
      // 0a4: invokedynamic Ê (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/wR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a9: athrow
      // 0aa: aload 15
      // 0ac: invokeinterface a/sz.j ()La/od; 1
      // 0b1: astore 16
      // 0b3: aload 16
      // 0b5: invokevirtual a/od.iW ()D
      // 0b8: aload 15
      // 0ba: invokeinterface a/sz.properties ()La/m; 1
      // 0bf: invokevirtual a/m.Hs ()D
      // 0c2: dmul
      // 0c3: dconst_0
      // 0c4: dconst_1
      // 0c5: invokestatic java/lang/Math.clamp (DDD)D
      // 0c8: dstore 17
      // 0ca: dload 17
      // 0cc: dconst_0
      // 0cd: dcmpg
      // 0ce: dup
      // 0cf: istore 33
      // 0d1: aload 14
      // 0d3: ifnonnull 126
      // 0d6: ifle 107
      // 0d9: goto 0e7
      // 0dc: ldc2_w 5976021537496833596
      // 0df: lload 10
      // 0e1: invokedynamic Ê (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/wR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e6: athrow
      // 0e7: iload 33
      // 0e9: sipush 24321
      // 0ec: ldc2_w 3286800786388876336
      // 0ef: lload 10
      // 0f1: lload 3
      // 0f2: ldc2_w -463308953342477754
      // 0f5: lcmp
      // 0f6: iflt 111
      // 0f9: lxor
      // 0fa: invokedynamic o (IJ)I bsm=a/wR.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ff: ixor
      // 100: istore 34
      // 102: aload 14
      // 104: ifnull 3b8
      // 107: iload 33
      // 109: sipush 23872
      // 10c: ldc2_w 5314708143115239031
      // 10f: lload 10
      // 111: lxor
      // 112: invokedynamic o (IJ)I bsm=a/wR.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 117: ixor
      // 118: goto 126
      // 11b: ldc2_w 5976021537496833596
      // 11e: lload 10
      // 120: invokedynamic Ê (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/wR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 125: athrow
      // 126: istore 34
      // 128: aload 14
      // 12a: ifnull 3b8
      // 12d: aload 7
      // 12f: bipush 0
      // 130: anewarray 4
      // 133: invokevirtual a/l3.k ([Ljava/lang/Object;)D
      // 136: dconst_0
      // 137: dcmpg
      // 138: aload 14
      // 13a: ifnonnull 194
      // 13d: iload 2
      // 13e: ifgt 3cc
      // 141: goto 14f
      // 144: ldc2_w 5976021537496833596
      // 147: lload 10
      // 149: invokedynamic Ê (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/wR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14e: athrow
      // 14f: dup
      // 150: iload 2
      // 151: ifgt 185
      // 154: istore 33
      // 156: ifle 175
      // 159: iload 33
      // 15b: sipush 21543
      // 15e: ldc2_w 7415836681604429588
      // 161: lload 10
      // 163: lxor
      // 164: iload 2
      // 165: ifge 3c6
      // 168: invokedynamic o (IJ)I bsm=a/wR.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16d: ixor
      // 16e: istore 34
      // 170: aload 14
      // 172: ifnull 3b8
      // 175: iload 33
      // 177: sipush 5900
      // 17a: ldc2_w 312961790017221690
      // 17d: lload 10
      // 17f: lxor
      // 180: invokedynamic o (IJ)I bsm=a/wR.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 185: ixor
      // 186: goto 194
      // 189: ldc2_w 5976021537496833596
      // 18c: lload 10
      // 18e: invokedynamic Ê (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/wR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 193: athrow
      // 194: istore 34
      // 196: aload 14
      // 198: ifnull 3b8
      // 19b: aload 7
      // 19d: bipush 0
      // 19e: anewarray 4
      // 1a1: invokevirtual a/l3.X ([Ljava/lang/Object;)D
      // 1a4: dconst_0
      // 1a5: dcmpg
      // 1a6: aload 14
      // 1a8: ifnonnull 20a
      // 1ab: iload 2
      // 1ac: ifge 3cc
      // 1af: goto 1bd
      // 1b2: ldc2_w 5976021537496833596
      // 1b5: lload 10
      // 1b7: invokedynamic Ê (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/wR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bc: athrow
      // 1bd: dup
      // 1be: lload 3
      // 1bf: ldc2_w 2690189762913626110
      // 1c2: lcmp
      // 1c3: ifgt 1fb
      // 1c6: istore 33
      // 1c8: ifgt 1eb
      // 1cb: iload 33
      // 1cd: sipush 15473
      // 1d0: ldc2_w 8676007939891240771
      // 1d3: lload 10
      // 1d5: ldc2_w -2605250378868441845
      // 1d8: lload 3
      // 1d9: lcmp
      // 1da: ifgt 3c5
      // 1dd: lxor
      // 1de: invokedynamic o (IJ)I bsm=a/wR.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e3: ixor
      // 1e4: istore 34
      // 1e6: aload 14
      // 1e8: ifnull 3b8
      // 1eb: iload 33
      // 1ed: sipush 21316
      // 1f0: ldc2_w 7121007787966656628
      // 1f3: lload 10
      // 1f5: lxor
      // 1f6: invokedynamic o (IJ)I bsm=a/wR.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fb: ixor
      // 1fc: goto 20a
      // 1ff: ldc2_w 5976021537496833596
      // 202: lload 10
      // 204: invokedynamic Ê (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/wR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 209: athrow
      // 20a: istore 34
      // 20c: aload 14
      // 20e: ifnull 3b8
      // 211: return
      // 212: aload 8
      // 214: invokevirtual a/Vz.Cz ()D
      // 217: ldc2_w 0.001
      // 21a: invokestatic java/lang/Math.max (DD)D
      // 21d: dstore 19
      // 21f: aload 8
      // 221: invokevirtual a/Vz.KU ()La/pL;
      // 224: invokevirtual a/pL.v5 ()D
      // 227: dstore 21
      // 229: aload 8
      // 22b: invokevirtual a/Vz.KU ()La/pL;
      // 22e: invokevirtual a/pL.vD ()D
      // 231: dstore 23
      // 233: aload 7
      // 235: bipush 0
      // 236: anewarray 4
      // 239: invokevirtual a/l3.k ([Ljava/lang/Object;)D
      // 23c: aload 7
      // 23e: bipush 0
      // 23f: anewarray 4
      // 242: invokevirtual a/l3.X ([Ljava/lang/Object;)D
      // 245: invokestatic java/lang/Math.min (DD)D
      // 248: dneg
      // 249: ldc2_w 0.5
      // 24c: dmul
      // 24d: dstore 25
      // 24f: dload 5
      // 251: dload 25
      // 253: invokestatic java/lang/Math.max (DD)D
      // 256: dstore 27
      // 258: aload 7
      // 25a: bipush 0
      // 25b: anewarray 4
      // 25e: invokevirtual a/l3.k ([Ljava/lang/Object;)D
      // 261: dload 27
      // 263: ldc2_w 2.0
      // 266: dmul
      // 267: dadd
      // 268: dconst_0
      // 269: invokestatic java/lang/Math.max (DD)D
      // 26c: dstore 29
      // 26e: aload 7
      // 270: bipush 0
      // 271: anewarray 4
      // 274: invokevirtual a/l3.X ([Ljava/lang/Object;)D
      // 277: dload 27
      // 279: ldc2_w 2.0
      // 27c: dmul
      // 27d: dadd
      // 27e: dconst_0
      // 27f: invokestatic java/lang/Math.max (DD)D
      // 282: dstore 31
      // 284: dload 29
      // 286: lconst_0
      // 287: lload 3
      // 288: lcmp
      // 289: ifge 2b4
      // 28c: aload 14
      // 28e: ifnonnull 2b4
      // 291: dconst_0
      // 292: dcmpg
      // 293: ifle 2b9
      // 296: goto 2a4
      // 299: ldc2_w 5976021537496833596
      // 29c: lload 10
      // 29e: invokedynamic Ê (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/wR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a3: athrow
      // 2a4: dload 31
      // 2a6: goto 2b4
      // 2a9: ldc2_w 5976021537496833596
      // 2ac: lload 10
      // 2ae: invokedynamic Ê (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/wR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b3: athrow
      // 2b4: dconst_0
      // 2b5: dcmpg
      // 2b6: ifgt 2c5
      // 2b9: return
      // 2ba: ldc2_w 5976021537496833596
      // 2bd: lload 10
      // 2bf: invokedynamic Ê (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/wR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c4: athrow
      // 2c5: aload 0
      // 2c6: getfield a/wR.Y La/CA;
      // 2c9: aload 9
      // 2cb: aload 7
      // 2cd: bipush 0
      // 2ce: anewarray 4
      // 2d1: invokevirtual a/l3.S ([Ljava/lang/Object;)D
      // 2d4: dload 27
      // 2d6: dsub
      // 2d7: dload 21
      // 2d9: dadd
      // 2da: dload 19
      // 2dc: dsub
      // 2dd: aload 7
      // 2df: bipush 0
      // 2e0: anewarray 4
      // 2e3: invokevirtual a/l3.U ([Ljava/lang/Object;)D
      // 2e6: dload 27
      // 2e8: dsub
      // 2e9: dload 23
      // 2eb: dadd
      // 2ec: dload 19
      // 2ee: dsub
      // 2ef: dload 29
      // 2f1: dload 19
      // 2f3: ldc2_w 2.0
      // 2f6: dmul
      // 2f7: dadd
      // 2f8: dload 31
      // 2fa: dload 19
      // 2fc: ldc2_w 2.0
      // 2ff: dmul
      // 300: dadd
      // 301: getstatic a/od.T La/od;
      // 304: invokevirtual a/od.m ()I
      // 307: bipush 6
      // 309: anewarray 4
      // 30c: dup_x1
      // 30d: swap
      // 30e: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 311: bipush 5
      // 312: swap
      // 313: aastore
      // 314: dup_x2
      // 315: dup_x2
      // 316: pop
      // 317: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 31a: bipush 4
      // 31b: swap
      // 31c: aastore
      // 31d: dup_x2
      // 31e: dup_x2
      // 31f: pop
      // 320: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 323: bipush 3
      // 324: swap
      // 325: aastore
      // 326: dup_x2
      // 327: dup_x2
      // 328: pop
      // 329: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 32c: bipush 2
      // 32d: swap
      // 32e: aastore
      // 32f: dup_x2
      // 330: dup_x2
      // 331: pop
      // 332: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 335: bipush 1
      // 336: swap
      // 337: aastore
      // 338: dup_x1
      // 339: swap
      // 33a: bipush 0
      // 33b: swap
      // 33c: aastore
      // 33d: invokevirtual a/CA.h ([Ljava/lang/Object;)La/CA;
      // 340: pop
      // 341: aload 0
      // 342: getstatic a/n_.f La/n_;
      // 345: aload 0
      // 346: getfield a/wR.o La/Pq;
      // 349: invokestatic a/ia.N ()La/ia;
      // 34c: invokeinterface a/ia.K ()La/pX; 1
      // 351: invokeinterface a/pX.M ()J 1
      // 356: invokevirtual a/Pq.K (J)Ljava/lang/Object;
      // 359: checkcast a/cK
      // 35c: aload 7
      // 35e: aload 16
      // 360: lload 12
      // 362: dload 17
      // 364: dload 19
      // 366: dload 27
      // 368: aload 8
      // 36a: bipush 7
      // 36c: anewarray 4
      // 36f: dup_x1
      // 370: swap
      // 371: bipush 6
      // 373: swap
      // 374: aastore
      // 375: dup_x2
      // 376: dup_x2
      // 377: pop
      // 378: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 37b: bipush 5
      // 37c: swap
      // 37d: aastore
      // 37e: dup_x2
      // 37f: dup_x2
      // 380: pop
      // 381: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 384: bipush 4
      // 385: swap
      // 386: aastore
      // 387: dup_x2
      // 388: dup_x2
      // 389: pop
      // 38a: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 38d: bipush 3
      // 38e: swap
      // 38f: aastore
      // 390: dup_x2
      // 391: dup_x2
      // 392: pop
      // 393: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 396: bipush 2
      // 397: swap
      // 398: aastore
      // 399: dup_x1
      // 39a: swap
      // 39b: bipush 1
      // 39c: swap
      // 39d: aastore
      // 39e: dup_x1
      // 39f: swap
      // 3a0: bipush 0
      // 3a1: swap
      // 3a2: aastore
      // 3a3: invokevirtual a/cK.K ([Ljava/lang/Object;)La/cK;
      // 3a6: bipush 2
      // 3a7: anewarray 4
      // 3aa: dup_x1
      // 3ab: swap
      // 3ac: bipush 1
      // 3ad: swap
      // 3ae: aastore
      // 3af: dup_x1
      // 3b0: swap
      // 3b1: bipush 0
      // 3b2: swap
      // 3b3: aastore
      // 3b4: invokevirtual a/wR.C ([Ljava/lang/Object;)V
      // 3b7: return
      // 3b8: iload 34
      // 3ba: iload 33
      // 3bc: ixor
      // 3bd: sipush 21543
      // 3c0: ldc2_w 7415836681604429588
      // 3c3: lload 10
      // 3c5: lxor
      // 3c6: invokedynamic o (IJ)I bsm=a/wR.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3cb: ixor
      // 3cc: tableswitch 40 0 5 -561 -443 -443 -442 -671 -443
      // 3f4: aconst_null
      // 3f5: athrow
      // try (61 -> 66): 67 java/lang/IllegalArgumentException
      // try (64 -> 72): 73 java/lang/IllegalArgumentException
      // try (79 -> 82): 82 java/lang/IllegalArgumentException
      // try (104 -> 107): 108 java/lang/IllegalArgumentException
      // try (124 -> 133): 134 java/lang/IllegalArgumentException
      // try (139 -> 149): 152 java/lang/IllegalArgumentException
      // try (171 -> 180): 181 java/lang/IllegalArgumentException
      // try (186 -> 196): 199 java/lang/IllegalArgumentException
      // try (222 -> 231): 232 java/lang/IllegalArgumentException
      // try (292 -> 302): 303 java/lang/IllegalArgumentException
      // try (299 -> 308): 309 java/lang/IllegalArgumentException
      // try (313 -> 317): 317 java/lang/IllegalArgumentException
   }

   void t(Object[] var1) {
      long var4 = (Long)var1[0];
      NU var2 = (NU)var1[1];
      pD var3 = (pD)var1[3];
      iC var6 = (iC)var1[2];
      var4 = a ^ var4;
      long var7 = var4 ^ 78929965493019L;

      try {
         if (!var3.properties().fJ()) {
            return;
         }
      } catch (IllegalArgumentException var10) {
         throw c<"Ê">(var10, 4307181888096335637L, var4);
      }

      try {
         if (this.S(new Object[]{var3}) == w8.K) {
            var3.getClass().getSimpleName();
            throw new IllegalArgumentException((String)null);
         }
      } catch (IllegalArgumentException var11) {
         throw c<"Ê">(var11, 4307181888096335637L, var4);
      }

      try {
         if (C0b.i(var3) > 0.0) {
            int var10003 = C0b.t(var3);
            Object[] var10014 = new Object[]{null, null, null, null, null, null, null, null, var3, null, null, false};
            var10014[7] = 1.0F;
            var10014[6] = var7;
            var10014[5] = 1.0F;
            var10014[4] = 0.0F;
            var10014[3] = 0.0F;
            var10014[2] = var10003;
            var10014[1] = var6;
            var10014[0] = var2;
            this.A(var10014);
         }
      } catch (IllegalArgumentException var9) {
         throw c<"Ê">(var9, 4307181888096335637L, var4);
      }
   }

   void D(Object[] param1) {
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
      // 004: checkcast a/iC
      // 007: astore 4
      // 009: dup
      // 00a: bipush 0
      // 00b: aaload
      // 00c: checkcast a/NU
      // 00f: astore 2
      // 010: dup
      // 011: bipush 4
      // 012: aaload
      // 013: checkcast java/lang/Long
      // 016: invokevirtual java/lang/Long.longValue ()J
      // 019: lstore 9
      // 01b: dup
      // 01c: bipush 3
      // 01d: aaload
      // 01e: checkcast java/lang/Float
      // 021: invokevirtual java/lang/Float.floatValue ()F
      // 024: fstore 7
      // 026: dup
      // 027: bipush 2
      // 028: aaload
      // 029: checkcast a/yZ
      // 02c: astore 11
      // 02e: dup
      // 02f: bipush 8
      // 031: aaload
      // 032: checkcast a/pD
      // 035: astore 6
      // 037: dup
      // 038: bipush 5
      // 039: aaload
      // 03a: checkcast java/lang/Float
      // 03d: invokevirtual java/lang/Float.floatValue ()F
      // 040: fstore 3
      // 041: dup
      // 042: bipush 6
      // 044: aaload
      // 045: checkcast java/lang/Float
      // 048: invokevirtual java/lang/Float.floatValue ()F
      // 04b: fstore 8
      // 04d: dup
      // 04e: bipush 7
      // 050: aaload
      // 051: checkcast java/lang/Float
      // 054: invokevirtual java/lang/Float.floatValue ()F
      // 057: fstore 5
      // 059: pop
      // 05a: getstatic a/wR.a J
      // 05d: lload 9
      // 05f: lxor
      // 060: lstore 9
      // 062: lload 9
      // 064: dup2
      // 065: ldc2_w 138334469970437
      // 068: lxor
      // 069: lstore 12
      // 06b: pop2
      // 06c: ldc2_w 5393310152043714339
      // 06f: lload 9
      // 071: invokedynamic Ê (JJ)[Ljava/lang/String; bsm=a/wR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 076: astore 14
      // 078: aload 6
      // 07a: aload 14
      // 07c: ifnonnull 0a8
      // 07f: invokeinterface a/pD.properties ()La/m; 1
      // 084: invokevirtual a/m.fJ ()Z
      // 087: ifeq 136
      // 08a: goto 098
      // 08d: ldc2_w 5393083654367151627
      // 090: lload 9
      // 092: invokedynamic Ê (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/wR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 097: athrow
      // 098: aload 6
      // 09a: goto 0a8
      // 09d: ldc2_w 5393083654367151627
      // 0a0: lload 9
      // 0a2: invokedynamic Ê (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/wR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a7: athrow
      // 0a8: invokestatic a/C0b.i (La/pD;)D
      // 0ab: dconst_0
      // 0ac: dcmpl
      // 0ad: ifle 136
      // 0b0: aload 0
      // 0b1: aload 2
      // 0b2: aload 4
      // 0b4: aload 6
      // 0b6: invokestatic a/C0b.t (La/pD;)I
      // 0b9: fload 7
      // 0bb: fload 3
      // 0bc: fload 8
      // 0be: lload 12
      // 0c0: fload 5
      // 0c2: aload 6
      // 0c4: aload 11
      // 0c6: aconst_null
      // 0c7: bipush 0
      // 0c8: bipush 12
      // 0ca: anewarray 4
      // 0cd: dup_x1
      // 0ce: swap
      // 0cf: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 0d2: bipush 11
      // 0d4: swap
      // 0d5: aastore
      // 0d6: dup_x1
      // 0d7: swap
      // 0d8: bipush 10
      // 0da: swap
      // 0db: aastore
      // 0dc: dup_x1
      // 0dd: swap
      // 0de: bipush 9
      // 0e0: swap
      // 0e1: aastore
      // 0e2: dup_x1
      // 0e3: swap
      // 0e4: bipush 8
      // 0e6: swap
      // 0e7: aastore
      // 0e8: dup_x1
      // 0e9: swap
      // 0ea: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0ed: bipush 7
      // 0ef: swap
      // 0f0: aastore
      // 0f1: dup_x2
      // 0f2: dup_x2
      // 0f3: pop
      // 0f4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0f7: bipush 6
      // 0f9: swap
      // 0fa: aastore
      // 0fb: dup_x1
      // 0fc: swap
      // 0fd: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 100: bipush 5
      // 101: swap
      // 102: aastore
      // 103: dup_x1
      // 104: swap
      // 105: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 108: bipush 4
      // 109: swap
      // 10a: aastore
      // 10b: dup_x1
      // 10c: swap
      // 10d: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 110: bipush 3
      // 111: swap
      // 112: aastore
      // 113: dup_x1
      // 114: swap
      // 115: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 118: bipush 2
      // 119: swap
      // 11a: aastore
      // 11b: dup_x1
      // 11c: swap
      // 11d: bipush 1
      // 11e: swap
      // 11f: aastore
      // 120: dup_x1
      // 121: swap
      // 122: bipush 0
      // 123: swap
      // 124: aastore
      // 125: invokevirtual a/wR.A ([Ljava/lang/Object;)V
      // 128: goto 136
      // 12b: ldc2_w 5393083654367151627
      // 12e: lload 9
      // 130: invokedynamic Ê (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/wR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 135: athrow
      // 136: return
      // try (66 -> 72): 73 java/lang/IllegalArgumentException
      // try (69 -> 78): 79 java/lang/IllegalArgumentException
      // try (83 -> 172): 173 java/lang/IllegalArgumentException
   }

   void i(Object[] param1) {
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
      // 004: checkcast a/iC
      // 007: astore 4
      // 009: dup
      // 00a: bipush 4
      // 00b: aaload
      // 00c: checkcast java/lang/Double
      // 00f: invokevirtual java/lang/Double.doubleValue ()D
      // 012: dstore 2
      // 013: dup
      // 014: bipush 0
      // 015: aaload
      // 016: checkcast java/lang/Long
      // 019: invokevirtual java/lang/Long.longValue ()J
      // 01c: lstore 7
      // 01e: dup
      // 01f: bipush 1
      // 020: aaload
      // 021: checkcast a/NU
      // 024: astore 6
      // 026: dup
      // 027: bipush 3
      // 028: aaload
      // 029: checkcast a/rq
      // 02c: astore 5
      // 02e: pop
      // 02f: getstatic a/wR.a J
      // 032: lload 7
      // 034: lxor
      // 035: lstore 7
      // 037: lload 7
      // 039: dup2
      // 03a: ldc2_w 8298887137940
      // 03d: lxor
      // 03e: lstore 9
      // 040: pop2
      // 041: ldc2_w 6505899768351016882
      // 044: lload 7
      // 046: invokedynamic Ê (JJ)[Ljava/lang/String; bsm=a/wR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04b: dload 2
      // 04c: dconst_0
      // 04d: dconst_1
      // 04e: invokestatic java/lang/Math.clamp (DDD)D
      // 051: d2f
      // 052: f2d
      // 053: dstore 12
      // 055: astore 11
      // 057: aload 5
      // 059: aload 11
      // 05b: ifnonnull 071
      // 05e: ifnull 08e
      // 061: goto 06f
      // 064: ldc2_w 6505853587209066138
      // 067: lload 7
      // 069: invokedynamic Ê (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/wR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06e: athrow
      // 06f: aload 5
      // 071: invokeinterface a/rq.T ()La/FR; 1
      // 076: ifnull 08e
      // 079: dload 12
      // 07b: dconst_0
      // 07c: dcmpg
      // 07d: ifgt 09a
      // 080: goto 08e
      // 083: ldc2_w 6505853587209066138
      // 086: lload 7
      // 088: invokedynamic Ê (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/wR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08d: athrow
      // 08e: return
      // 08f: ldc2_w 6505853587209066138
      // 092: lload 7
      // 094: invokedynamic Ê (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/wR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 099: athrow
      // 09a: aload 0
      // 09b: aload 6
      // 09d: aload 4
      // 09f: dconst_1
      // 0a0: dconst_1
      // 0a1: dconst_1
      // 0a2: dload 12
      // 0a4: invokestatic a/od.C (DDDD)I
      // 0a7: fconst_0
      // 0a8: fconst_0
      // 0a9: fconst_1
      // 0aa: lload 9
      // 0ac: fconst_1
      // 0ad: aconst_null
      // 0ae: aconst_null
      // 0af: aload 5
      // 0b1: bipush 0
      // 0b2: bipush 12
      // 0b4: anewarray 4
      // 0b7: dup_x1
      // 0b8: swap
      // 0b9: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 0bc: bipush 11
      // 0be: swap
      // 0bf: aastore
      // 0c0: dup_x1
      // 0c1: swap
      // 0c2: bipush 10
      // 0c4: swap
      // 0c5: aastore
      // 0c6: dup_x1
      // 0c7: swap
      // 0c8: bipush 9
      // 0ca: swap
      // 0cb: aastore
      // 0cc: dup_x1
      // 0cd: swap
      // 0ce: bipush 8
      // 0d0: swap
      // 0d1: aastore
      // 0d2: dup_x1
      // 0d3: swap
      // 0d4: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0d7: bipush 7
      // 0d9: swap
      // 0da: aastore
      // 0db: dup_x2
      // 0dc: dup_x2
      // 0dd: pop
      // 0de: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0e1: bipush 6
      // 0e3: swap
      // 0e4: aastore
      // 0e5: dup_x1
      // 0e6: swap
      // 0e7: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0ea: bipush 5
      // 0eb: swap
      // 0ec: aastore
      // 0ed: dup_x1
      // 0ee: swap
      // 0ef: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0f2: bipush 4
      // 0f3: swap
      // 0f4: aastore
      // 0f5: dup_x1
      // 0f6: swap
      // 0f7: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0fa: bipush 3
      // 0fb: swap
      // 0fc: aastore
      // 0fd: dup_x1
      // 0fe: swap
      // 0ff: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 102: bipush 2
      // 103: swap
      // 104: aastore
      // 105: dup_x1
      // 106: swap
      // 107: bipush 1
      // 108: swap
      // 109: aastore
      // 10a: dup_x1
      // 10b: swap
      // 10c: bipush 0
      // 10d: swap
      // 10e: aastore
      // 10f: invokevirtual a/wR.A ([Ljava/lang/Object;)V
      // 112: return
      // try (50 -> 54): 55 java/lang/IllegalArgumentException
      // try (60 -> 66): 67 java/lang/IllegalArgumentException
      // try (62 -> 72): 72 java/lang/IllegalArgumentException
   }

   void T(Object[] var1) {
      NU var2 = (NU)var1[0];
      iC var3 = (iC)var1[2];
      long var4 = (Long)var1[1];
      var4 = a ^ var4;
      long var6 = var4 ^ 70963889414137L;
      int var10003 = od.T.m();
      Object[] var10014 = new Object[]{null, null, null, null, null, null, null, null, null, null, null, true};
      var10014[7] = 1.0F;
      var10014[6] = var6;
      var10014[5] = 1.0F;
      var10014[4] = 0.0F;
      var10014[3] = 0.0F;
      var10014[2] = var10003;
      var10014[1] = var3;
      var10014[0] = var2;
      this.A(var10014);
   }

   private void A(Object[] param1) {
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
      // 004: checkcast java/lang/Float
      // 007: invokevirtual java/lang/Float.floatValue ()F
      // 00a: fstore 14
      // 00c: dup
      // 00d: bipush 11
      // 00f: aaload
      // 010: checkcast java/lang/Boolean
      // 013: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 016: istore 9
      // 018: dup
      // 019: bipush 1
      // 01a: aaload
      // 01b: checkcast a/iC
      // 01e: astore 3
      // 01f: dup
      // 020: bipush 6
      // 022: aaload
      // 023: checkcast java/lang/Long
      // 026: invokevirtual java/lang/Long.longValue ()J
      // 029: lstore 10
      // 02b: dup
      // 02c: bipush 10
      // 02e: aaload
      // 02f: checkcast a/rq
      // 032: astore 4
      // 034: dup
      // 035: bipush 0
      // 036: aaload
      // 037: checkcast a/NU
      // 03a: astore 7
      // 03c: dup
      // 03d: bipush 3
      // 03e: aaload
      // 03f: checkcast java/lang/Float
      // 042: invokevirtual java/lang/Float.floatValue ()F
      // 045: fstore 13
      // 047: dup
      // 048: bipush 4
      // 049: aaload
      // 04a: checkcast java/lang/Float
      // 04d: invokevirtual java/lang/Float.floatValue ()F
      // 050: fstore 12
      // 052: dup
      // 053: bipush 2
      // 054: aaload
      // 055: checkcast java/lang/Integer
      // 058: invokevirtual java/lang/Integer.intValue ()I
      // 05b: istore 2
      // 05c: dup
      // 05d: bipush 7
      // 05f: aaload
      // 060: checkcast java/lang/Float
      // 063: invokevirtual java/lang/Float.floatValue ()F
      // 066: fstore 6
      // 068: dup
      // 069: bipush 8
      // 06b: aaload
      // 06c: checkcast a/pD
      // 06f: astore 5
      // 071: dup
      // 072: bipush 9
      // 074: aaload
      // 075: checkcast a/yZ
      // 078: astore 8
      // 07a: pop
      // 07b: getstatic a/wR.a J
      // 07e: lload 10
      // 080: lxor
      // 081: lstore 10
      // 083: ldc2_w -3325170620850877407
      // 086: lload 10
      // 088: invokedynamic Ê (JJ)[Ljava/lang/String; bsm=a/wR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08d: aload 7
      // 08f: invokevirtual a/NU.rY ()D
      // 092: ldc2_w 2.0
      // 095: dmul
      // 096: dstore 16
      // 098: astore 15
      // 09a: aload 7
      // 09c: invokevirtual a/NU.rk ()D
      // 09f: ldc2_w 2.0
      // 0a2: dmul
      // 0a3: dstore 18
      // 0a5: dload 16
      // 0a7: aload 15
      // 0a9: ifnonnull 0cf
      // 0ac: dconst_0
      // 0ad: dcmpg
      // 0ae: ifle 0d4
      // 0b1: goto 0bf
      // 0b4: ldc2_w -3325229991904830199
      // 0b7: lload 10
      // 0b9: invokedynamic Ê (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/wR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0be: athrow
      // 0bf: dload 18
      // 0c1: goto 0cf
      // 0c4: ldc2_w -3325229991904830199
      // 0c7: lload 10
      // 0c9: invokedynamic Ê (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/wR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ce: athrow
      // 0cf: dconst_0
      // 0d0: dcmpg
      // 0d1: ifgt 0e0
      // 0d4: return
      // 0d5: ldc2_w -3325229991904830199
      // 0d8: lload 10
      // 0da: invokedynamic Ê (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/wR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0df: athrow
      // 0e0: aload 5
      // 0e2: ifnonnull 122
      // 0e5: aload 8
      // 0e7: ifnonnull 11c
      // 0ea: goto 0f8
      // 0ed: ldc2_w -3325229991904830199
      // 0f0: lload 10
      // 0f2: invokedynamic Ê (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/wR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f7: athrow
      // 0f8: aload 4
      // 0fa: ifnonnull 11c
      // 0fd: goto 10b
      // 100: ldc2_w -3325229991904830199
      // 103: lload 10
      // 105: invokedynamic Ê (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/wR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10a: athrow
      // 10b: getstatic a/w8.r La/w8;
      // 10e: goto 131
      // 111: ldc2_w -3325229991904830199
      // 114: lload 10
      // 116: invokedynamic Ê (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/wR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11b: athrow
      // 11c: getstatic a/w8.K La/w8;
      // 11f: goto 131
      // 122: aload 0
      // 123: aload 5
      // 125: bipush 1
      // 126: anewarray 4
      // 129: dup_x1
      // 12a: swap
      // 12b: bipush 0
      // 12c: swap
      // 12d: aastore
      // 12e: invokevirtual a/wR.S ([Ljava/lang/Object;)La/w8;
      // 131: astore 20
      // 133: aload 4
      // 135: ifnonnull 147
      // 138: aconst_null
      // 139: goto 157
      // 13c: ldc2_w -3325229991904830199
      // 13f: lload 10
      // 141: invokedynamic Ê (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/wR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 146: athrow
      // 147: invokestatic a/ia.N ()La/ia;
      // 14a: invokeinterface a/ia.K ()La/pX; 1
      // 14f: getstatic a/n_.D La/n_;
      // 152: invokeinterface a/pX.t (La/n_;)La/rq; 2
      // 157: astore 21
      // 159: aload 0
      // 15a: getfield a/wR.i La/Pq;
      // 15d: invokestatic a/ia.N ()La/ia;
      // 160: invokeinterface a/ia.K ()La/pX; 1
      // 165: invokeinterface a/pX.M ()J 1
      // 16a: invokevirtual a/Pq.K (J)Ljava/lang/Object;
      // 16d: checkcast a/PH
      // 170: astore 22
      // 172: aload 22
      // 174: aload 7
      // 176: dload 16
      // 178: dload 18
      // 17a: aload 20
      // 17c: aload 5
      // 17e: aload 8
      // 180: aload 4
      // 182: aload 21
      // 184: iload 9
      // 186: bipush 9
      // 188: anewarray 4
      // 18b: dup_x1
      // 18c: swap
      // 18d: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 190: bipush 8
      // 192: swap
      // 193: aastore
      // 194: dup_x1
      // 195: swap
      // 196: bipush 7
      // 198: swap
      // 199: aastore
      // 19a: dup_x1
      // 19b: swap
      // 19c: bipush 6
      // 19e: swap
      // 19f: aastore
      // 1a0: dup_x1
      // 1a1: swap
      // 1a2: bipush 5
      // 1a3: swap
      // 1a4: aastore
      // 1a5: dup_x1
      // 1a6: swap
      // 1a7: bipush 4
      // 1a8: swap
      // 1a9: aastore
      // 1aa: dup_x1
      // 1ab: swap
      // 1ac: bipush 3
      // 1ad: swap
      // 1ae: aastore
      // 1af: dup_x2
      // 1b0: dup_x2
      // 1b1: pop
      // 1b2: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1b5: bipush 2
      // 1b6: swap
      // 1b7: aastore
      // 1b8: dup_x2
      // 1b9: dup_x2
      // 1ba: pop
      // 1bb: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1be: bipush 1
      // 1bf: swap
      // 1c0: aastore
      // 1c1: dup_x1
      // 1c2: swap
      // 1c3: bipush 0
      // 1c4: swap
      // 1c5: aastore
      // 1c6: invokevirtual a/PH.J ([Ljava/lang/Object;)V
      // 1c9: aload 0
      // 1ca: getfield a/wR.Y La/CA;
      // 1cd: aload 3
      // 1ce: aload 7
      // 1d0: invokevirtual a/NU.Xm ()La/pL;
      // 1d3: invokevirtual a/pL.v5 ()D
      // 1d6: aload 7
      // 1d8: invokevirtual a/NU.rY ()D
      // 1db: dsub
      // 1dc: aload 7
      // 1de: invokevirtual a/NU.Xm ()La/pL;
      // 1e1: invokevirtual a/pL.vD ()D
      // 1e4: aload 7
      // 1e6: invokevirtual a/NU.rk ()D
      // 1e9: dsub
      // 1ea: dload 16
      // 1ec: dload 18
      // 1ee: iload 2
      // 1ef: bipush 6
      // 1f1: anewarray 4
      // 1f4: dup_x1
      // 1f5: swap
      // 1f6: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1f9: bipush 5
      // 1fa: swap
      // 1fb: aastore
      // 1fc: dup_x2
      // 1fd: dup_x2
      // 1fe: pop
      // 1ff: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 202: bipush 4
      // 203: swap
      // 204: aastore
      // 205: dup_x2
      // 206: dup_x2
      // 207: pop
      // 208: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 20b: bipush 3
      // 20c: swap
      // 20d: aastore
      // 20e: dup_x2
      // 20f: dup_x2
      // 210: pop
      // 211: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 214: bipush 2
      // 215: swap
      // 216: aastore
      // 217: dup_x2
      // 218: dup_x2
      // 219: pop
      // 21a: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 21d: bipush 1
      // 21e: swap
      // 21f: aastore
      // 220: dup_x1
      // 221: swap
      // 222: bipush 0
      // 223: swap
      // 224: aastore
      // 225: invokevirtual a/CA.h ([Ljava/lang/Object;)La/CA;
      // 228: fload 13
      // 22a: fload 12
      // 22c: fload 14
      // 22e: fload 6
      // 230: bipush 4
      // 231: anewarray 4
      // 234: dup_x1
      // 235: swap
      // 236: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 239: bipush 3
      // 23a: swap
      // 23b: aastore
      // 23c: dup_x1
      // 23d: swap
      // 23e: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 241: bipush 2
      // 242: swap
      // 243: aastore
      // 244: dup_x1
      // 245: swap
      // 246: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 249: bipush 1
      // 24a: swap
      // 24b: aastore
      // 24c: dup_x1
      // 24d: swap
      // 24e: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 251: bipush 0
      // 252: swap
      // 253: aastore
      // 254: invokevirtual a/CA.A ([Ljava/lang/Object;)La/CA;
      // 257: pop
      // 258: aload 0
      // 259: getstatic a/n_.D La/n_;
      // 25c: aload 22
      // 25e: bipush 2
      // 25f: anewarray 4
      // 262: dup_x1
      // 263: swap
      // 264: bipush 1
      // 265: swap
      // 266: aastore
      // 267: dup_x1
      // 268: swap
      // 269: bipush 0
      // 26a: swap
      // 26b: aastore
      // 26c: invokevirtual a/wR.C ([Ljava/lang/Object;)V
      // 26f: return
      // try (87 -> 93): 94 java/lang/IllegalArgumentException
      // try (90 -> 99): 100 java/lang/IllegalArgumentException
      // try (104 -> 108): 108 java/lang/IllegalArgumentException
      // try (112 -> 116): 117 java/lang/IllegalArgumentException
      // try (114 -> 123): 124 java/lang/IllegalArgumentException
      // try (121 -> 130): 130 java/lang/IllegalArgumentException
      // try (147 -> 151): 151 java/lang/IllegalArgumentException
   }

   private w8 S(Object[] var1) {
      this.R.D((pD)var1[0]);
      return w8.q(this.R);
   }

   private wP v(Object[] var1) {
      return this.y.K(ia.N().K().M());
   }

   private CA h(Object[] var1) {
      long var4 = (Long)var1[3];
      l3 var3 = (l3)var1[0];
      int var6 = (Integer)var1[2];
      iC var2 = (iC)var1[1];
      var4 = a ^ var4;
      long var7 = var4 ^ 58504106469929L;
      long var9 = var4 ^ 54723943756081L;
      long var11 = var4 ^ 56219173402593L;
      long var13 = var4 ^ 105303746857413L;
      double var15 = var3.u(new Object[0]);
      CA var10000 = this.Y;
      double var10002 = var3.B(new Object[]{var9}) - var15;
      double var10003 = var3.E(new Object[]{var7}) - var15;
      double var10004 = var3.n(new Object[]{var11}) + var15 * 2.0;
      double var10005 = var3.b(new Object[]{var13}) + var15 * 2.0;
      Object[] var10008 = new Object[]{null, null, null, null, null, var6};
      var10008[4] = var10005;
      var10008[3] = var10004;
      var10008[2] = var10003;
      var10008[1] = var10002;
      var10008[0] = var2;
      return var10000.h(var10008);
   }

   private void C(Object[] var1) {
      ia.N().K().v((n_)var1[0], 4, this.Y, (Consumer<So>)var1[1]);
   }

   private static void q(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 0
      // 001: dup
      // 002: bipush 1
      // 003: aaload
      // 004: checkcast a/RE
      // 007: astore 2
      // 008: dup
      // 009: bipush 2
      // 00a: aaload
      // 00b: checkcast a/l3
      // 00e: astore 3
      // 00f: dup
      // 010: bipush 4
      // 011: aaload
      // 012: checkcast java/lang/Double
      // 015: invokevirtual java/lang/Double.doubleValue ()D
      // 018: dstore 4
      // 01a: dup
      // 01b: bipush 3
      // 01c: aaload
      // 01d: checkcast java/lang/Boolean
      // 020: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 023: istore 6
      // 025: dup
      // 026: bipush 0
      // 027: aaload
      // 028: checkcast java/lang/Long
      // 02b: invokevirtual java/lang/Long.longValue ()J
      // 02e: lstore 7
      // 030: pop
      // 031: getstatic a/wR.a J
      // 034: lload 7
      // 036: lxor
      // 037: lstore 7
      // 039: lload 7
      // 03b: dup2
      // 03c: ldc2_w 39385084148832
      // 03f: lxor
      // 040: lstore 9
      // 042: pop2
      // 043: ldc2_w 7753760932885493345
      // 046: lload 7
      // 048: invokedynamic Ê (JJ)[Ljava/lang/String; bsm=a/wR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04d: astore 11
      // 04f: aload 2
      // 050: sipush 27036
      // 053: ldc2_w 1201813458537598286
      // 056: lload 7
      // 058: lxor
      // 059: invokedynamic w (IJ)Ljava/lang/String; bsm=a/wR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05e: aload 3
      // 05f: bipush 0
      // 060: anewarray 4
      // 063: invokevirtual a/l3.c ([Ljava/lang/Object;)La/lx;
      // 066: invokevirtual a/lx.f ()I
      // 069: aload 11
      // 06b: ifnonnull 0a3
      // 06e: invokevirtual a/RE.N (Ljava/lang/String;I)La/RE;
      // 071: pop
      // 072: aload 2
      // 073: sipush 25300
      // 076: ldc2_w 6815594120646903311
      // 079: lload 7
      // 07b: lxor
      // 07c: invokedynamic w (IJ)Ljava/lang/String; bsm=a/wR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 081: iload 6
      // 083: ifeq 0a6
      // 086: goto 094
      // 089: ldc2_w 7753530032716719945
      // 08c: lload 7
      // 08e: invokedynamic Ê (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/wR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 093: athrow
      // 094: bipush 1
      // 095: goto 0a3
      // 098: ldc2_w 7753530032716719945
      // 09b: lload 7
      // 09d: invokedynamic Ê (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/wR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a2: athrow
      // 0a3: goto 0a7
      // 0a6: bipush 0
      // 0a7: invokevirtual a/RE.N (Ljava/lang/String;I)La/RE;
      // 0aa: pop
      // 0ab: aload 2
      // 0ac: sipush 12285
      // 0af: ldc2_w 7759679952363555617
      // 0b2: lload 7
      // 0b4: lxor
      // 0b5: invokedynamic w (IJ)Ljava/lang/String; bsm=a/wR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ba: aload 0
      // 0bb: bipush 5
      // 0bc: aaload
      // 0bd: checkcast a/w8
      // 0c0: invokevirtual a/w8.S ()I
      // 0c3: invokevirtual a/RE.N (Ljava/lang/String;I)La/RE;
      // 0c6: pop
      // 0c7: lload 9
      // 0c9: aload 2
      // 0ca: aload 3
      // 0cb: bipush 3
      // 0cc: anewarray 4
      // 0cf: dup_x1
      // 0d0: swap
      // 0d1: bipush 2
      // 0d2: swap
      // 0d3: aastore
      // 0d4: dup_x1
      // 0d5: swap
      // 0d6: bipush 1
      // 0d7: swap
      // 0d8: aastore
      // 0d9: dup_x2
      // 0da: dup_x2
      // 0db: pop
      // 0dc: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0df: bipush 0
      // 0e0: swap
      // 0e1: aastore
      // 0e2: invokestatic a/wR.U ([Ljava/lang/Object;)V
      // 0e5: aload 2
      // 0e6: sipush 28749
      // 0e9: ldc2_w 7745349558128104594
      // 0ec: lload 7
      // 0ee: lxor
      // 0ef: invokedynamic w (IJ)Ljava/lang/String; bsm=a/wR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f4: aload 3
      // 0f5: bipush 3
      // 0f6: anewarray 4
      // 0f9: dup_x1
      // 0fa: swap
      // 0fb: bipush 2
      // 0fc: swap
      // 0fd: aastore
      // 0fe: dup_x1
      // 0ff: swap
      // 100: bipush 1
      // 101: swap
      // 102: aastore
      // 103: dup_x1
      // 104: swap
      // 105: bipush 0
      // 106: swap
      // 107: aastore
      // 108: invokestatic a/wR.R ([Ljava/lang/Object;)V
      // 10b: aload 3
      // 10c: bipush 0
      // 10d: anewarray 4
      // 110: invokevirtual a/l3.J ([Ljava/lang/Object;)D
      // 113: d2f
      // 114: fstore 12
      // 116: aload 2
      // 117: sipush 32721
      // 11a: ldc2_w 566384578537249540
      // 11d: lload 7
      // 11f: lxor
      // 120: invokedynamic w (IJ)Ljava/lang/String; bsm=a/wR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 125: fload 12
      // 127: fload 12
      // 129: fload 12
      // 12b: fload 12
      // 12d: invokevirtual a/RE.S (Ljava/lang/String;FFFF)La/RE;
      // 130: pop
      // 131: aload 2
      // 132: sipush 15608
      // 135: ldc2_w 3405469229352032303
      // 138: lload 7
      // 13a: lxor
      // 13b: invokedynamic w (IJ)Ljava/lang/String; bsm=a/wR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 140: aload 3
      // 141: bipush 0
      // 142: anewarray 4
      // 145: invokevirtual a/l3.v ([Ljava/lang/Object;)D
      // 148: d2f
      // 149: invokevirtual a/RE.O (Ljava/lang/String;F)La/RE;
      // 14c: pop
      // 14d: aload 2
      // 14e: sipush 32397
      // 151: ldc2_w 2837330004429429335
      // 154: lload 7
      // 156: lxor
      // 157: invokedynamic w (IJ)Ljava/lang/String; bsm=a/wR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15c: ldc_w 1.5
      // 15f: invokevirtual a/RE.O (Ljava/lang/String;F)La/RE;
      // 162: pop
      // 163: aload 2
      // 164: sipush 26481
      // 167: ldc2_w 5112671071086003105
      // 16a: lload 7
      // 16c: lxor
      // 16d: invokedynamic w (IJ)Ljava/lang/String; bsm=a/wR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 172: dload 4
      // 174: dconst_0
      // 175: invokestatic java/lang/Math.max (DD)D
      // 178: d2f
      // 179: invokevirtual a/RE.O (Ljava/lang/String;F)La/RE;
      // 17c: pop
      // 17d: aload 2
      // 17e: sipush 13411
      // 181: ldc2_w 2529804310025539760
      // 184: lload 7
      // 186: lxor
      // 187: invokedynamic w (IJ)Ljava/lang/String; bsm=a/wR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18c: invokestatic a/fo.d ()[F
      // 18f: invokevirtual a/RE.q (Ljava/lang/String;[F)La/RE;
      // 192: pop
      // 193: return
      // try (44 -> 67): 68 java/lang/IllegalArgumentException
      // try (57 -> 73): 74 java/lang/IllegalArgumentException
   }

   private static void y(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 0
      // 001: dup
      // 002: bipush 1
      // 003: aaload
      // 004: checkcast a/l3
      // 007: astore 2
      // 008: dup
      // 009: bipush 2
      // 00a: aaload
      // 00b: checkcast java/lang/Boolean
      // 00e: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 011: istore 1
      // 012: dup
      // 013: bipush 4
      // 014: aaload
      // 015: checkcast java/lang/Long
      // 018: invokevirtual java/lang/Long.longValue ()J
      // 01b: lstore 6
      // 01d: dup
      // 01e: bipush 3
      // 01f: aaload
      // 020: checkcast java/lang/Double
      // 023: invokevirtual java/lang/Double.doubleValue ()D
      // 026: dstore 4
      // 028: dup
      // 029: bipush 0
      // 02a: aaload
      // 02b: checkcast a/RE
      // 02e: astore 3
      // 02f: pop
      // 030: getstatic a/wR.a J
      // 033: lload 6
      // 035: lxor
      // 036: lstore 6
      // 038: lload 6
      // 03a: dup2
      // 03b: ldc2_w 138142951265083
      // 03e: lxor
      // 03f: lstore 8
      // 041: pop2
      // 042: lload 8
      // 044: aload 3
      // 045: aload 2
      // 046: bipush 3
      // 047: anewarray 4
      // 04a: dup_x1
      // 04b: swap
      // 04c: bipush 2
      // 04d: swap
      // 04e: aastore
      // 04f: dup_x1
      // 050: swap
      // 051: bipush 1
      // 052: swap
      // 053: aastore
      // 054: dup_x2
      // 055: dup_x2
      // 056: pop
      // 057: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 05a: bipush 0
      // 05b: swap
      // 05c: aastore
      // 05d: invokestatic a/wR.U ([Ljava/lang/Object;)V
      // 060: aload 3
      // 061: sipush 28749
      // 064: ldc2_w 7745448171174542281
      // 067: lload 6
      // 069: lxor
      // 06a: invokedynamic w (IJ)Ljava/lang/String; bsm=a/wR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06f: aload 2
      // 070: bipush 3
      // 071: anewarray 4
      // 074: dup_x1
      // 075: swap
      // 076: bipush 2
      // 077: swap
      // 078: aastore
      // 079: dup_x1
      // 07a: swap
      // 07b: bipush 1
      // 07c: swap
      // 07d: aastore
      // 07e: dup_x1
      // 07f: swap
      // 080: bipush 0
      // 081: swap
      // 082: aastore
      // 083: invokestatic a/wR.R ([Ljava/lang/Object;)V
      // 086: ldc2_w -8880612423698343622
      // 089: lload 6
      // 08b: invokedynamic Ê (JJ)[Ljava/lang/String; bsm=a/wR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 090: aload 2
      // 091: bipush 0
      // 092: anewarray 4
      // 095: invokevirtual a/l3.J ([Ljava/lang/Object;)D
      // 098: d2f
      // 099: fstore 11
      // 09b: aload 3
      // 09c: sipush 32721
      // 09f: ldc2_w 566448273498453087
      // 0a2: lload 6
      // 0a4: lxor
      // 0a5: invokedynamic w (IJ)Ljava/lang/String; bsm=a/wR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0aa: fload 11
      // 0ac: fload 11
      // 0ae: fload 11
      // 0b0: fload 11
      // 0b2: invokevirtual a/RE.S (Ljava/lang/String;FFFF)La/RE;
      // 0b5: pop
      // 0b6: astore 10
      // 0b8: aload 3
      // 0b9: sipush 15608
      // 0bc: ldc2_w 3405555063676467060
      // 0bf: lload 6
      // 0c1: lxor
      // 0c2: invokedynamic w (IJ)Ljava/lang/String; bsm=a/wR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c7: aload 2
      // 0c8: bipush 0
      // 0c9: anewarray 4
      // 0cc: invokevirtual a/l3.v ([Ljava/lang/Object;)D
      // 0cf: d2f
      // 0d0: invokevirtual a/RE.O (Ljava/lang/String;F)La/RE;
      // 0d3: pop
      // 0d4: aload 3
      // 0d5: sipush 32397
      // 0d8: ldc2_w 2837380924023780620
      // 0db: lload 6
      // 0dd: lxor
      // 0de: invokedynamic w (IJ)Ljava/lang/String; bsm=a/wR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e3: ldc_w 1.5
      // 0e6: invokevirtual a/RE.O (Ljava/lang/String;F)La/RE;
      // 0e9: pop
      // 0ea: aload 3
      // 0eb: sipush 26481
      // 0ee: ldc2_w 5112576450197040378
      // 0f1: lload 6
      // 0f3: lxor
      // 0f4: invokedynamic w (IJ)Ljava/lang/String; bsm=a/wR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f9: dload 4
      // 0fb: dconst_0
      // 0fc: invokestatic java/lang/Math.max (DD)D
      // 0ff: d2f
      // 100: invokevirtual a/RE.O (Ljava/lang/String;F)La/RE;
      // 103: pop
      // 104: aload 3
      // 105: sipush 27036
      // 108: ldc2_w 1201876748699968021
      // 10b: lload 6
      // 10d: lxor
      // 10e: invokedynamic w (IJ)Ljava/lang/String; bsm=a/wR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 113: aload 2
      // 114: bipush 0
      // 115: anewarray 4
      // 118: invokevirtual a/l3.c ([Ljava/lang/Object;)La/lx;
      // 11b: invokevirtual a/lx.f ()I
      // 11e: aload 10
      // 120: ifnonnull 157
      // 123: invokevirtual a/RE.N (Ljava/lang/String;I)La/RE;
      // 126: pop
      // 127: aload 3
      // 128: sipush 25300
      // 12b: ldc2_w 6815499623241394516
      // 12e: lload 6
      // 130: lxor
      // 131: invokedynamic w (IJ)Ljava/lang/String; bsm=a/wR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 136: iload 1
      // 137: ifeq 15a
      // 13a: goto 148
      // 13d: ldc2_w -8880733367199479790
      // 140: lload 6
      // 142: invokedynamic Ê (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/wR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 147: athrow
      // 148: bipush 1
      // 149: goto 157
      // 14c: ldc2_w -8880733367199479790
      // 14f: lload 6
      // 151: invokedynamic Ê (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/wR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 156: athrow
      // 157: goto 15b
      // 15a: bipush 0
      // 15b: invokevirtual a/RE.N (Ljava/lang/String;I)La/RE;
      // 15e: pop
      // 15f: return
      // try (110 -> 167): 168 java/lang/IllegalArgumentException
      // try (157 -> 173): 174 java/lang/IllegalArgumentException
   }

   private static void U(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 0
      // 001: dup
      // 002: bipush 2
      // 003: aaload
      // 004: checkcast a/l3
      // 007: astore 4
      // 009: dup
      // 00a: bipush 1
      // 00b: aaload
      // 00c: checkcast a/RE
      // 00f: astore 3
      // 010: dup
      // 011: bipush 0
      // 012: aaload
      // 013: checkcast java/lang/Long
      // 016: invokevirtual java/lang/Long.longValue ()J
      // 019: lstore 1
      // 01a: pop
      // 01b: getstatic a/wR.a J
      // 01e: lload 1
      // 01f: lxor
      // 020: lstore 1
      // 021: lload 1
      // 022: dup2
      // 023: ldc2_w 1409788636404
      // 026: lxor
      // 027: lstore 5
      // 029: dup2
      // 02a: ldc2_w 137120382320177
      // 02d: lxor
      // 02e: lstore 7
      // 030: dup2
      // 031: ldc2_w 17942898868245
      // 034: lxor
      // 035: lstore 9
      // 037: dup2
      // 038: ldc2_w 115825340370475
      // 03b: lxor
      // 03c: lstore 11
      // 03e: dup2
      // 03f: ldc2_w 83054945613090
      // 042: lxor
      // 043: lstore 13
      // 045: pop2
      // 046: ldc2_w -7566672394694292730
      // 049: lload 1
      // 04a: invokedynamic Ê (JJ)[Ljava/lang/String; bsm=a/wR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04f: aload 4
      // 051: lload 5
      // 053: bipush 1
      // 054: anewarray 4
      // 057: dup_x2
      // 058: dup_x2
      // 059: pop
      // 05a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 05d: bipush 0
      // 05e: swap
      // 05f: aastore
      // 060: invokevirtual a/l3.r ([Ljava/lang/Object;)La/RA;
      // 063: astore 16
      // 065: astore 15
      // 067: aload 16
      // 069: ifnonnull 07a
      // 06c: dconst_0
      // 06d: goto 083
      // 070: ldc2_w -7566837318847702482
      // 073: lload 1
      // 074: invokedynamic Ê (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/wR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 079: athrow
      // 07a: aload 4
      // 07c: bipush 0
      // 07d: anewarray 4
      // 080: invokevirtual a/l3.u ([Ljava/lang/Object;)D
      // 083: dstore 17
      // 085: aload 3
      // 086: sipush 25587
      // 089: ldc2_w 5839964782083390025
      // 08c: lload 1
      // 08d: lxor
      // 08e: invokedynamic w (IJ)Ljava/lang/String; bsm=a/wR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 093: aload 4
      // 095: bipush 0
      // 096: anewarray 4
      // 099: invokevirtual a/l3.k ([Ljava/lang/Object;)D
      // 09c: dload 17
      // 09e: ldc2_w 2.0
      // 0a1: dmul
      // 0a2: dadd
      // 0a3: d2f
      // 0a4: lconst_0
      // 0a5: lload 1
      // 0a6: lcmp
      // 0a7: ifgt 17a
      // 0aa: aload 4
      // 0ac: bipush 0
      // 0ad: anewarray 4
      // 0b0: invokevirtual a/l3.X ([Ljava/lang/Object;)D
      // 0b3: dload 17
      // 0b5: ldc2_w 2.0
      // 0b8: dmul
      // 0b9: dadd
      // 0ba: d2f
      // 0bb: invokevirtual a/RE.l (Ljava/lang/String;FF)La/RE;
      // 0be: pop
      // 0bf: aload 3
      // 0c0: sipush 2557
      // 0c3: ldc2_w 6046317017166041156
      // 0c6: lload 1
      // 0c7: lxor
      // 0c8: invokedynamic w (IJ)Ljava/lang/String; bsm=a/wR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cd: aload 4
      // 0cf: lload 7
      // 0d1: bipush 1
      // 0d2: anewarray 4
      // 0d5: dup_x2
      // 0d6: dup_x2
      // 0d7: pop
      // 0d8: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0db: bipush 0
      // 0dc: swap
      // 0dd: aastore
      // 0de: invokevirtual a/l3.n ([Ljava/lang/Object;)D
      // 0e1: dload 17
      // 0e3: ldc2_w 2.0
      // 0e6: dmul
      // 0e7: dadd
      // 0e8: d2f
      // 0e9: aload 4
      // 0eb: lload 9
      // 0ed: bipush 1
      // 0ee: anewarray 4
      // 0f1: dup_x2
      // 0f2: dup_x2
      // 0f3: pop
      // 0f4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0f7: bipush 0
      // 0f8: swap
      // 0f9: aastore
      // 0fa: invokevirtual a/l3.b ([Ljava/lang/Object;)D
      // 0fd: dload 17
      // 0ff: ldc2_w 2.0
      // 102: dmul
      // 103: dadd
      // 104: d2f
      // 105: aload 15
      // 107: ifnonnull 165
      // 10a: invokevirtual a/RE.l (Ljava/lang/String;FF)La/RE;
      // 10d: pop
      // 10e: aload 16
      // 110: ifnonnull 17f
      // 113: goto 120
      // 116: ldc2_w -7566837318847702482
      // 119: lload 1
      // 11a: invokedynamic Ê (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/wR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11f: athrow
      // 120: aload 3
      // 121: sipush 31200
      // 124: ldc2_w 4659429763046088787
      // 127: lload 1
      // 128: lxor
      // 129: invokedynamic w (IJ)Ljava/lang/String; bsm=a/wR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12e: fconst_0
      // 12f: fconst_0
      // 130: invokevirtual a/RE.l (Ljava/lang/String;FF)La/RE;
      // 133: pop
      // 134: aload 3
      // 135: sipush 12893
      // 138: ldc2_w 162357500338957291
      // 13b: lload 1
      // 13c: lxor
      // 13d: invokedynamic w (IJ)Ljava/lang/String; bsm=a/wR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 142: fconst_0
      // 143: fconst_0
      // 144: invokevirtual a/RE.l (Ljava/lang/String;FF)La/RE;
      // 147: pop
      // 148: aload 3
      // 149: sipush 26287
      // 14c: ldc2_w 3392174741276933918
      // 14f: lload 1
      // 150: lxor
      // 151: invokedynamic w (IJ)Ljava/lang/String; bsm=a/wR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 156: fconst_0
      // 157: fconst_0
      // 158: goto 165
      // 15b: ldc2_w -7566837318847702482
      // 15e: lload 1
      // 15f: invokedynamic Ê (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/wR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 164: athrow
      // 165: fconst_0
      // 166: fconst_0
      // 167: invokevirtual a/RE.S (Ljava/lang/String;FFFF)La/RE;
      // 16a: pop
      // 16b: aload 3
      // 16c: sipush 23830
      // 16f: ldc2_w 6945717394257347753
      // 172: lload 1
      // 173: lxor
      // 174: invokedynamic w (IJ)Ljava/lang/String; bsm=a/wR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 179: fconst_0
      // 17a: invokevirtual a/RE.O (Ljava/lang/String;F)La/RE;
      // 17d: pop
      // 17e: return
      // 17f: aload 4
      // 181: bipush 0
      // 182: anewarray 4
      // 185: invokevirtual a/l3.j ([Ljava/lang/Object;)D
      // 188: dstore 19
      // 18a: aload 16
      // 18c: invokevirtual a/RA.cX ()La/G4;
      // 18f: astore 21
      // 191: aload 3
      // 192: sipush 31200
      // 195: ldc2_w 4659429763046088787
      // 198: lload 1
      // 199: lxor
      // 19a: invokedynamic w (IJ)Ljava/lang/String; bsm=a/wR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19f: aload 4
      // 1a1: lload 13
      // 1a3: bipush 1
      // 1a4: anewarray 4
      // 1a7: dup_x2
      // 1a8: dup_x2
      // 1a9: pop
      // 1aa: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1ad: bipush 0
      // 1ae: swap
      // 1af: aastore
      // 1b0: invokevirtual a/l3.C ([Ljava/lang/Object;)D
      // 1b3: dneg
      // 1b4: d2f
      // 1b5: aload 4
      // 1b7: lload 11
      // 1b9: bipush 1
      // 1ba: anewarray 4
      // 1bd: dup_x2
      // 1be: dup_x2
      // 1bf: pop
      // 1c0: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1c3: bipush 0
      // 1c4: swap
      // 1c5: aastore
      // 1c6: invokevirtual a/l3.A ([Ljava/lang/Object;)D
      // 1c9: dneg
      // 1ca: d2f
      // 1cb: invokevirtual a/RE.l (Ljava/lang/String;FF)La/RE;
      // 1ce: pop
      // 1cf: aload 3
      // 1d0: sipush 12893
      // 1d3: ldc2_w 162357500338957291
      // 1d6: lload 1
      // 1d7: lxor
      // 1d8: invokedynamic w (IJ)Ljava/lang/String; bsm=a/wR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1dd: aload 16
      // 1df: invokevirtual a/RA._p ()D
      // 1e2: ldc2_w 0.5
      // 1e5: dmul
      // 1e6: dload 17
      // 1e8: dadd
      // 1e9: d2f
      // 1ea: aload 16
      // 1ec: invokevirtual a/RA._y ()D
      // 1ef: ldc2_w 0.5
      // 1f2: dmul
      // 1f3: dload 17
      // 1f5: dadd
      // 1f6: d2f
      // 1f7: invokevirtual a/RE.l (Ljava/lang/String;FF)La/RE;
      // 1fa: pop
      // 1fb: aload 3
      // 1fc: sipush 26287
      // 1ff: ldc2_w 3392174741276933918
      // 202: lload 1
      // 203: lxor
      // 204: invokedynamic w (IJ)Ljava/lang/String; bsm=a/wR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 209: aload 21
      // 20b: invokevirtual a/G4.ga ()D
      // 20e: dload 19
      // 210: dmul
      // 211: d2f
      // 212: aload 21
      // 214: invokevirtual a/G4.gl ()D
      // 217: dload 19
      // 219: dmul
      // 21a: d2f
      // 21b: aload 21
      // 21d: invokevirtual a/G4.gJ ()D
      // 220: dload 19
      // 222: dmul
      // 223: d2f
      // 224: aload 21
      // 226: invokevirtual a/G4.gC ()D
      // 229: dload 19
      // 22b: dmul
      // 22c: d2f
      // 22d: invokevirtual a/RE.S (Ljava/lang/String;FFFF)La/RE;
      // 230: pop
      // 231: aload 3
      // 232: sipush 23830
      // 235: ldc2_w 6945717394257347753
      // 238: lload 1
      // 239: lxor
      // 23a: invokedynamic w (IJ)Ljava/lang/String; bsm=a/wR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23f: aload 16
      // 241: invokevirtual a/RA._4 ()D
      // 244: d2f
      // 245: invokevirtual a/RE.O (Ljava/lang/String;F)La/RE;
      // 248: pop
      // 249: return
      // try (61 -> 65): 65 java/lang/IllegalArgumentException
      // try (74 -> 150): 151 java/lang/IllegalArgumentException
      // try (146 -> 183): 184 java/lang/IllegalArgumentException
   }

   private static void R(Object[] var0) {
      l3 var1 = (l3)var0[2];
      double var4 = var1.j(new Object[0]);
      ((RE)var0[0])
         .S(
            (String)var0[1],
            (float)(var1.P(new Object[0]) * var4),
            (float)(var1.O(new Object[0]) * var4),
            (float)(var1.M(new Object[0]) * var4),
            (float)(var1.w(new Object[0]) * var4)
         );
   }

   static {
      a();
      long var11 = a ^ 93621795411539L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[15];
      int var18 = 0;
      String var17 = "Y\u0015ø\u00ad\u0090\u0014\nqóû[_½4á\u007f\u008fRÎ¼â)U\u0005 ×\u0001·©\u009añöï<êÿ\u0089Å\u0006\u001eö\n\u0092C\u001a3~\u0089ã@¸\\Te\u0005\"n\u0018L)û\u00176\u0088\u0019\u0087o\u0081\u0089*%ÏJ·\u0083Ô%G\u0099jh\u009f ^&â\u008b\u0007Î(i\u0001\u0002Ù\u0085¥ âoï\u0095Q\u008a\u0012\u0091¾#£÷r9\\\u009cð4 \u0094½þ&ç¸ô\u00ad\u0097\u008a\u0089}ÿ[½\t\b\u0087Ê}4#ËD\u0090öqÌ\u0091Z\u008f¸ \t\u0013Ö\u0015x|\u000e¥$C\rw¯\u0099b-ÿe\u007f£\u0085\u0011Y<ìw)Á0¸j¡ 9\u008bÔÈ*ZÝê u\u0099!µÍsÆÍ)\u0013ÕM\u0004;hx¼t^\u0095<\u0080S ZB¿\u009aô\fîÐ:\u000b\u0096¦\n6\rø\u001b]MW\f+a\u000b%G%\u001e\t\u000eÇÕ\u0018\u008eB.º\u001a\u0015ÞK¿e¹ºÜfo\u0094\u00ad²þ,\u0012Qg\u0004 \u0014]àu;i\u001eI\t\u001c\u0081øJ>Æ£Ý-µ+DÌâ2í\u0012XM\u0007Ý\u0094a ²=µ\u0094\u00964Â\\nX\u0087CUs¶-Á\u0007\u001eE\u009aº\f7FLkp?\u0007?^\u0018Òì{udb+Ý}Áá\u0098Úí]*Cñ\u0096\u0092e\u0094_©\u0018d\u0007ÿ$Ð\u0001¤öÌ\u0002\u00ad\u008d ª¨¬×Ây.d\u0084ií";
      int var19 = "Y\u0015ø\u00ad\u0090\u0014\nqóû[_½4á\u007f\u008fRÎ¼â)U\u0005 ×\u0001·©\u009añöï<êÿ\u0089Å\u0006\u001eö\n\u0092C\u001a3~\u0089ã@¸\\Te\u0005\"n\u0018L)û\u00176\u0088\u0019\u0087o\u0081\u0089*%ÏJ·\u0083Ô%G\u0099jh\u009f ^&â\u008b\u0007Î(i\u0001\u0002Ù\u0085¥ âoï\u0095Q\u008a\u0012\u0091¾#£÷r9\\\u009cð4 \u0094½þ&ç¸ô\u00ad\u0097\u008a\u0089}ÿ[½\t\b\u0087Ê}4#ËD\u0090öqÌ\u0091Z\u008f¸ \t\u0013Ö\u0015x|\u000e¥$C\rw¯\u0099b-ÿe\u007f£\u0085\u0011Y<ìw)Á0¸j¡ 9\u008bÔÈ*ZÝê u\u0099!µÍsÆÍ)\u0013ÕM\u0004;hx¼t^\u0095<\u0080S ZB¿\u009aô\fîÐ:\u000b\u0096¦\n6\rø\u001b]MW\f+a\u000b%G%\u001e\t\u000eÇÕ\u0018\u008eB.º\u001a\u0015ÞK¿e¹ºÜfo\u0094\u00ad²þ,\u0012Qg\u0004 \u0014]àu;i\u001eI\t\u001c\u0081øJ>Æ£Ý-µ+DÌâ2í\u0012XM\u0007Ý\u0094a ²=µ\u0094\u00964Â\\nX\u0087CUs¶-Á\u0007\u001eE\u009aº\f7FLkp?\u0007?^\u0018Òì{udb+Ý}Áá\u0098Úí]*Cñ\u0096\u0092e\u0094_©\u0018d\u0007ÿ$Ð\u0001¤öÌ\u0002\u00ad\u008d ª¨¬×Ây.d\u0084ií"
         .length();
      char var16 = 24;
      int var24 = -1;

      label54:
      while (true) {
         String var25 = var17.substring(++var24, var24 + var16);
         int var10001 = -1;

         while (true) {
            byte[] var21 = var13.doFinal(var25.getBytes("ISO-8859-1"));
            String var36 = a(var21).intern();
            switch (var10001) {
               case 0:
                  var20[var18++] = var36;
                  if ((var24 += var16) >= var19) {
                     b = var20;
                     c = new ConcurrentHashMap();
                     g = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[6];
                     int var3 = 0;
                     String var4 = "Û\u009cÂ\u0085\u0085\u0012\u0018 \u0085\u0016*p×\u007f\u0083s\u009eë\u0082î\u0081ø,ºißo\u0002ÛÜ\u0098ð";
                     int var5 = "Û\u009cÂ\u0085\u0085\u0012\u0018 \u0085\u0016*p×\u007f\u0083s\u009eë\u0082î\u0081ø,ºißo\u0002ÛÜ\u0098ð".length();
                     byte var2 = 0;

                     label36:
                     while (true) {
                        var10001 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
                        long[] var28 = var6;
                        var10001 = var3++;
                        long var40 = (var7[0] & 255L) << 56
                           | (var7[1] & 255L) << 48
                           | (var7[2] & 255L) << 40
                           | (var7[3] & 255L) << 32
                           | (var7[4] & 255L) << 24
                           | (var7[5] & 255L) << 16
                           | (var7[6] & 255L) << 8
                           | var7[7] & 255L;
                        byte var43 = -1;

                        while (true) {
                           long var8 = var40;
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
                           long var45 = (var10[0] & 255L) << 56
                              | (var10[1] & 255L) << 48
                              | (var10[2] & 255L) << 40
                              | (var10[3] & 255L) << 32
                              | (var10[4] & 255L) << 24
                              | (var10[5] & 255L) << 16
                              | (var10[6] & 255L) << 8
                              | var10[7] & 255L;
                           switch (var43) {
                              case 0:
                                 var28[var10001] = var45;
                                 if (var2 >= var5) {
                                    e = var6;
                                    f = new ConcurrentHashMap();
                                    return;
                                 }
                                 break;
                              default:
                                 var28[var10001] = var45;
                                 if (var2 < var5) {
                                    continue label36;
                                 }

                                 var4 = "Áë'\u000eâñ\u0097©C\nùJ¯\u0092û ";
                                 var5 = "Áë'\u000eâñ\u0097©C\nùJ¯\u0092û ".length();
                                 var2 = 0;
                           }

                           byte var34 = var2;
                           var2 += 8;
                           var7 = var4.substring(var34, var2).getBytes("ISO-8859-1");
                           var28 = var6;
                           var10001 = var3++;
                           var40 = (var7[0] & 255L) << 56
                              | (var7[1] & 255L) << 48
                              | (var7[2] & 255L) << 40
                              | (var7[3] & 255L) << 32
                              | (var7[4] & 255L) << 24
                              | (var7[5] & 255L) << 16
                              | (var7[6] & 255L) << 8
                              | var7[7] & 255L;
                           var43 = 0;
                        }
                     }
                  }

                  var16 = var17.charAt(var24);
                  break;
               default:
                  var20[var18++] = var36;
                  if ((var24 += var16) < var19) {
                     var16 = var17.charAt(var24);
                     continue label54;
                  }

                  var17 = "$lÀ\u008e¾AûIÿ]ñI\u0005L&?½wÈOÏ\u008cX:\u0018\u0007\u001a\"×5\u0010G$\u0091Y%ùò6\u009câ\u000f§Ö\u008bGªo¹";
                  var19 = "$lÀ\u008e¾AûIÿ]ñI\u0005L&?½wÈOÏ\u008cX:\u0018\u0007\u001a\"×5\u0010G$\u0091Y%ùò6\u009câ\u000f§Ö\u008bGªo¹".length();
                  var16 = 24;
                  var24 = -1;
            }

            var25 = var17.substring(++var24, var24 + var16);
            var10001 = 0;
         }
      }
   }

   private static IllegalArgumentException a(IllegalArgumentException var0) {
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 20301;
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
         throw new RuntimeException("a/wR", var11);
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
         throw new RuntimeException("a/wR" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 29148;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = f.get(var14);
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
      long var5 = e[var3];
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
         throw new RuntimeException("a/wR", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = f.putIfAbsent(var14, var17);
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

   private static int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = b(var4, var5);
      var1.setTarget(MethodHandles.insertArguments("a", 0, var4, var5, var7));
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
         throw new RuntimeException("a/wR" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (j[var4] != null) {
         return var4;
      }

      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 61;
         case 1 -> 33;
         case 2 -> 29;
         case 3 -> 3;
         case 4 -> 22;
         case 5 -> 17;
         case 6 -> 6;
         case 7 -> 54;
         case 8 -> 35;
         case 9 -> 9;
         case 10 -> 5;
         case 11 -> 53;
         case 12 -> 19;
         case 13 -> 51;
         case 14 -> 59;
         case 15 -> 26;
         case 16 -> 4;
         case 17 -> 15;
         case 18 -> 55;
         case 19 -> 44;
         case 20 -> 18;
         case 21 -> 49;
         case 22 -> 36;
         case 23 -> 30;
         case 24 -> 32;
         case 25 -> 56;
         case 26 -> 13;
         case 27 -> 31;
         case 28 -> 27;
         case 29 -> 50;
         case 30 -> 43;
         case 31 -> 58;
         case 32 -> 57;
         case 33 -> 14;
         case 34 -> 38;
         case 35 -> 45;
         case 36 -> 52;
         case 37 -> 1;
         case 38 -> 7;
         case 39 -> 34;
         case 40 -> 40;
         case 41 -> 10;
         case 42 -> 11;
         case 43 -> 47;
         case 44 -> 42;
         case 45 -> 0;
         case 46 -> 37;
         case 47 -> 28;
         case 48 -> 62;
         case 49 -> 25;
         case 50 -> 8;
         case 51 -> 2;
         case 52 -> 48;
         case 53 -> 23;
         case 54 -> 46;
         case 55 -> 63;
         case 56 -> 39;
         case 57 -> 21;
         case 58 -> 24;
         case 59 -> 12;
         case 60 -> 60;
         case 61 -> 16;
         case 62 -> 41;
         default -> 20;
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

      j[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      h[0] = "}baC";
      h[1] = "J'\u001a\u000f\u001d\u001cA(\u000b@z\u001cL#\u000b\u000f_1R!\u0019\u0003V\u001eT\u0003\u0014\rV\u0000T/\u0003\u0000";
      h[2] = "rI3\u0012";
      h[3] = "~XKX\u000eG\u000bx@W\u001f\bv`SP\u0016A\u001e";
      h[4] = "ph%EG\u000e{g4\n&\u0000pl0P";
      h[5] = "u\u0013]\f\f\u0015{\u0002Tb\u000f/}\u0003J\u0013\u001b@.X\\Yf\u0016.\u000e\\\u001f\tEu\u0018\u0016b";
      h[6] = ";7\\ze$k!]|\u0006'\u0002kGp?<|4\u000ewdE";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = h[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(j[var4], false, wR.class.getClassLoader());
            h[var4] = var5;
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
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = j[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            h[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  h[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(345986490159645L, 0L);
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
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = j[var4];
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
            h[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(345986490159645L, 0L);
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
                  h[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(345986490159645L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'f' && var8 != 228 && var8 != 'K' && var8 != 'c') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)h[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 241) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 202) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)h[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'f') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 228) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'K') {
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

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/wR" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
