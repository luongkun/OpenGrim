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
import org.jspecify.annotations.Nullable;

public abstract class qB extends OB {
   private final List<OB> Ld = new ArrayList<>();
   private float LS;
   private static final long bb = odd.IW(MethodHandles.lookup().lookupClass());
   private static final String ib;
   private static final long[] pb;
   private static final ConcurrentMap rb;
   private static final Map sb;
   private static final Object[] wb = new Object[33];
   private static final String[] xb = new String[33];

   public float Z() {
      return this.LS;
   }

   public void y(float var1) {
      long var2 = bb ^ 56223391127678L;

      try {
         if (f<"v">(var1, ib, -8467259437067432164L, var2) != this.LS) {
            this.LS = var1;
            f<"x">(this, -8467323331457096610L, var2);
         }
      } catch (Pl var4) {
         throw f<"v">(var4, -8470351355352919654L, var2);
      }
   }

   protected List<OB> R(@Nullable OB param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/qB.bb J
      // 003: ldc2_w 99078799719839
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w 134725983362514
      // 00d: lxor
      // 00e: lstore 4
      // 010: dup2
      // 011: ldc2_w 5305563900751
      // 014: lxor
      // 015: lstore 6
      // 017: pop2
      // 018: ldc2_w 8043410810940550840
      // 01b: lload 2
      // 01c: invokedynamic v (JJ)[Ljava/lang/String; bsm=a/qB.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 021: aload 0
      // 022: getfield a/qB.Ld Ljava/util/List;
      // 025: invokeinterface java/util/List.clear ()V 1
      // 02a: bipush -1
      // 02b: istore 9
      // 02d: astore 8
      // 02f: bipush 0
      // 030: istore 10
      // 032: iload 10
      // 034: aload 0
      // 035: ldc2_w 8042535264516869204
      // 038: lload 2
      // 039: invokedynamic x (Ljava/lang/Object;JJ)I bsm=a/qB.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03e: if_icmpge 0fa
      // 041: aload 0
      // 042: aload 8
      // 044: ifnull 20d
      // 047: iload 10
      // 049: ldc2_w 8043329093921111027
      // 04c: lload 2
      // 04d: invokedynamic x (Ljava/lang/Object;IJJ)La/OB; bsm=a/qB.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 052: astore 11
      // 054: aload 8
      // 056: ifnull 0f5
      // 059: aload 11
      // 05b: ldc2_w 8043046212180501353
      // 05e: lload 2
      // 05f: invokedynamic x (Ljava/lang/Object;JJ)F bsm=a/qB.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 064: fconst_0
      // 065: fcmpl
      // 066: ifeq 0f2
      // 069: goto 076
      // 06c: ldc2_w 8039538243443111035
      // 06f: lload 2
      // 070: invokedynamic v (Ljava/lang/Object;JJ)La/Pl; bsm=a/qB.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 075: athrow
      // 076: aload 0
      // 077: lload 6
      // 079: aload 11
      // 07b: aload 1
      // 07c: bipush 3
      // 07d: anewarray 107
      // 080: dup_x1
      // 081: swap
      // 082: bipush 2
      // 083: swap
      // 084: aastore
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
      // 093: ldc2_w 8042309058805620331
      // 096: lload 2
      // 097: invokedynamic x (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/qB.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09c: aload 8
      // 09e: ifnull 0f0
      // 0a1: goto 0ae
      // 0a4: ldc2_w 8039538243443111035
      // 0a7: lload 2
      // 0a8: invokedynamic v (Ljava/lang/Object;JJ)La/Pl; bsm=a/qB.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ad: athrow
      // 0ae: ifeq 0f2
      // 0b1: goto 0be
      // 0b4: ldc2_w 8039538243443111035
      // 0b7: lload 2
      // 0b8: invokedynamic v (Ljava/lang/Object;JJ)La/Pl; bsm=a/qB.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bd: athrow
      // 0be: iload 9
      // 0c0: aload 0
      // 0c1: aload 11
      // 0c3: lload 4
      // 0c5: bipush 2
      // 0c6: anewarray 107
      // 0c9: dup_x2
      // 0ca: dup_x2
      // 0cb: pop
      // 0cc: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0cf: bipush 1
      // 0d0: swap
      // 0d1: aastore
      // 0d2: dup_x1
      // 0d3: swap
      // 0d4: bipush 0
      // 0d5: swap
      // 0d6: aastore
      // 0d7: ldc2_w 8042994622629392846
      // 0da: lload 2
      // 0db: invokedynamic x (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/qB.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e0: invokestatic java/lang/Math.max (II)I
      // 0e3: goto 0f0
      // 0e6: ldc2_w 8039538243443111035
      // 0e9: lload 2
      // 0ea: invokedynamic v (Ljava/lang/Object;JJ)La/Pl; bsm=a/qB.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ef: athrow
      // 0f0: istore 9
      // 0f2: iinc 10 1
      // 0f5: aload 8
      // 0f7: ifnonnull 032
      // 0fa: iload 9
      // 0fc: istore 10
      // 0fe: iload 10
      // 100: iflt 20c
      // 103: bipush 0
      // 104: istore 11
      // 106: iload 11
      // 108: aload 0
      // 109: ldc2_w 8042535264516869204
      // 10c: lload 2
      // 10d: invokedynamic x (Ljava/lang/Object;JJ)I bsm=a/qB.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 112: if_icmpge 204
      // 115: aload 0
      // 116: iload 11
      // 118: ldc2_w 8043329093921111027
      // 11b: lload 2
      // 11c: invokedynamic x (Ljava/lang/Object;IJJ)La/OB; bsm=a/qB.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 121: astore 12
      // 123: aload 8
      // 125: ifnull 1ff
      // 128: aload 8
      // 12a: ifnull 207
      // 12d: goto 13a
      // 130: ldc2_w 8039538243443111035
      // 133: lload 2
      // 134: invokedynamic v (Ljava/lang/Object;JJ)La/Pl; bsm=a/qB.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 139: athrow
      // 13a: aload 12
      // 13c: ldc2_w 8043046212180501353
      // 13f: lload 2
      // 140: invokedynamic x (Ljava/lang/Object;JJ)F bsm=a/qB.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 145: fconst_0
      // 146: fcmpl
      // 147: ifeq 1fc
      // 14a: goto 157
      // 14d: ldc2_w 8039538243443111035
      // 150: lload 2
      // 151: invokedynamic v (Ljava/lang/Object;JJ)La/Pl; bsm=a/qB.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 156: athrow
      // 157: aload 0
      // 158: aload 8
      // 15a: ifnull 1ad
      // 15d: goto 16a
      // 160: ldc2_w 8039538243443111035
      // 163: lload 2
      // 164: invokedynamic v (Ljava/lang/Object;JJ)La/Pl; bsm=a/qB.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 169: athrow
      // 16a: lload 6
      // 16c: aload 12
      // 16e: aload 1
      // 16f: bipush 3
      // 170: anewarray 107
      // 173: dup_x1
      // 174: swap
      // 175: bipush 2
      // 176: swap
      // 177: aastore
      // 178: dup_x1
      // 179: swap
      // 17a: bipush 1
      // 17b: swap
      // 17c: aastore
      // 17d: dup_x2
      // 17e: dup_x2
      // 17f: pop
      // 180: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 183: bipush 0
      // 184: swap
      // 185: aastore
      // 186: ldc2_w 8042309058805620331
      // 189: lload 2
      // 18a: invokedynamic x (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/qB.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18f: ifeq 1fc
      // 192: goto 19f
      // 195: ldc2_w 8039538243443111035
      // 198: lload 2
      // 199: invokedynamic v (Ljava/lang/Object;JJ)La/Pl; bsm=a/qB.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19e: athrow
      // 19f: aload 0
      // 1a0: goto 1ad
      // 1a3: ldc2_w 8039538243443111035
      // 1a6: lload 2
      // 1a7: invokedynamic v (Ljava/lang/Object;JJ)La/Pl; bsm=a/qB.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ac: athrow
      // 1ad: aload 8
      // 1af: ifnull 1f1
      // 1b2: aload 12
      // 1b4: lload 4
      // 1b6: bipush 2
      // 1b7: anewarray 107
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
      // 1c8: ldc2_w 8042994622629392846
      // 1cb: lload 2
      // 1cc: invokedynamic x (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/qB.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d1: iload 10
      // 1d3: if_icmpne 1fc
      // 1d6: goto 1e3
      // 1d9: ldc2_w 8039538243443111035
      // 1dc: lload 2
      // 1dd: invokedynamic v (Ljava/lang/Object;JJ)La/Pl; bsm=a/qB.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e2: athrow
      // 1e3: aload 0
      // 1e4: goto 1f1
      // 1e7: ldc2_w 8039538243443111035
      // 1ea: lload 2
      // 1eb: invokedynamic v (Ljava/lang/Object;JJ)La/Pl; bsm=a/qB.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f0: athrow
      // 1f1: getfield a/qB.Ld Ljava/util/List;
      // 1f4: aload 12
      // 1f6: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 1fb: pop
      // 1fc: iinc 11 1
      // 1ff: aload 8
      // 201: ifnonnull 106
      // 204: iinc 10 -1
      // 207: aload 8
      // 209: ifnonnull 0fe
      // 20c: aload 0
      // 20d: getfield a/qB.Ld Ljava/util/List;
      // 210: areturn
      // try (39 -> 48): 49 a/Pl
      // try (41 -> 81): 82 a/Pl
      // try (53 -> 87): 88 a/Pl
      // try (86 -> 114): 115 a/Pl
      // try (141 -> 145): 146 a/Pl
      // try (143 -> 157): 158 a/Pl
      // try (150 -> 165): 166 a/Pl
      // try (162 -> 196): 197 a/Pl
      // try (170 -> 202): 203 a/Pl
      // try (207 -> 230): 231 a/Pl
      // try (209 -> 236): 237 a/Pl
   }

   private boolean s(Object[] param1) {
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
      // 00a: lstore 3
      // 00b: dup
      // 00c: bipush 2
      // 00d: aaload
      // 00e: checkcast a/OB
      // 011: astore 2
      // 012: pop
      // 013: getstatic a/qB.bb J
      // 016: lload 3
      // 017: lxor
      // 018: lstore 3
      // 019: ldc2_w 1645366854787176434
      // 01c: lload 3
      // 01d: invokedynamic v (JJ)[Ljava/lang/String; bsm=a/qB.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 022: aload 1
      // 023: bipush 1
      // 024: aaload
      // 025: checkcast a/OB
      // 028: ldc2_w 1645521582297783107
      // 02b: lload 3
      // 02c: invokedynamic x (Ljava/lang/Object;JJ)La/OB; bsm=a/qB.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 031: astore 7
      // 033: astore 6
      // 035: aload 7
      // 037: ifnull 0b8
      // 03a: aload 7
      // 03c: lload 3
      // 03d: lconst_0
      // 03e: lcmp
      // 03f: iflt 050
      // 042: aload 6
      // 044: ifnull 0c0
      // 047: ldc2_w 1645965325002760280
      // 04a: lload 3
      // 04b: invokedynamic x (Ljava/lang/Object;JJ)La/OB; bsm=a/qB.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 050: aload 6
      // 052: ifnull 0c0
      // 055: goto 062
      // 058: ldc2_w 1646143198549462321
      // 05b: lload 3
      // 05c: invokedynamic v (Ljava/lang/Object;JJ)La/Pl; bsm=a/qB.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 061: athrow
      // 062: aload 0
      // 063: if_acmpne 0b8
      // 066: goto 073
      // 069: ldc2_w 1646143198549462321
      // 06c: lload 3
      // 06d: invokedynamic v (Ljava/lang/Object;JJ)La/Pl; bsm=a/qB.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 072: athrow
      // 073: aload 7
      // 075: lload 3
      // 076: lconst_1
      // 077: lcmp
      // 078: ifle 0c0
      // 07b: aload 6
      // 07d: ifnull 0c0
      // 080: goto 08d
      // 083: ldc2_w 1646143198549462321
      // 086: lload 3
      // 087: invokedynamic v (Ljava/lang/Object;JJ)La/Pl; bsm=a/qB.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08c: athrow
      // 08d: ldc2_w 1645124923743800760
      // 090: lload 3
      // 091: invokedynamic x (Ljava/lang/Object;JJ)Z bsm=a/qB.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 096: ifeq 0b8
      // 099: goto 0a6
      // 09c: ldc2_w 1646143198549462321
      // 09f: lload 3
      // 0a0: invokedynamic v (Ljava/lang/Object;JJ)La/Pl; bsm=a/qB.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a5: athrow
      // 0a6: aload 7
      // 0a8: ldc2_w 1645521582297783107
      // 0ab: lload 3
      // 0ac: invokedynamic x (Ljava/lang/Object;JJ)La/OB; bsm=a/qB.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b1: astore 7
      // 0b3: aload 6
      // 0b5: ifnonnull 035
      // 0b8: lload 3
      // 0b9: lconst_1
      // 0ba: lcmp
      // 0bb: ifle 13a
      // 0be: aload 7
      // 0c0: aload 6
      // 0c2: ifnull 105
      // 0c5: ifnull 13a
      // 0c8: goto 0d5
      // 0cb: ldc2_w 1646143198549462321
      // 0ce: lload 3
      // 0cf: invokedynamic v (Ljava/lang/Object;JJ)La/Pl; bsm=a/qB.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d4: athrow
      // 0d5: aload 7
      // 0d7: lconst_0
      // 0d8: lload 3
      // 0d9: lcmp
      // 0da: ifge 118
      // 0dd: aload 6
      // 0df: ifnull 118
      // 0e2: goto 0ef
      // 0e5: ldc2_w 1646143198549462321
      // 0e8: lload 3
      // 0e9: invokedynamic v (Ljava/lang/Object;JJ)La/Pl; bsm=a/qB.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ee: athrow
      // 0ef: ldc2_w 1645965325002760280
      // 0f2: lload 3
      // 0f3: invokedynamic x (Ljava/lang/Object;JJ)La/OB; bsm=a/qB.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f8: goto 105
      // 0fb: ldc2_w 1646143198549462321
      // 0fe: lload 3
      // 0ff: invokedynamic v (Ljava/lang/Object;JJ)La/Pl; bsm=a/qB.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 104: athrow
      // 105: aload 0
      // 106: if_acmpne 13a
      // 109: aload 7
      // 10b: goto 118
      // 10e: ldc2_w 1646143198549462321
      // 111: lload 3
      // 112: invokedynamic v (Ljava/lang/Object;JJ)La/Pl; bsm=a/qB.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 117: athrow
      // 118: ldc2_w 1645124923743800760
      // 11b: lload 3
      // 11c: invokedynamic x (Ljava/lang/Object;JJ)Z bsm=a/qB.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 121: aload 6
      // 123: ifnull 137
      // 126: ifne 13a
      // 129: goto 136
      // 12c: ldc2_w 1646143198549462321
      // 12f: lload 3
      // 130: invokedynamic v (Ljava/lang/Object;JJ)La/Pl; bsm=a/qB.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 135: athrow
      // 136: bipush 1
      // 137: goto 13b
      // 13a: bipush 0
      // 13b: istore 8
      // 13d: aload 2
      // 13e: aload 6
      // 140: ifnull 1c5
      // 143: ifnonnull 1c3
      // 146: goto 153
      // 149: ldc2_w 1646143198549462321
      // 14c: lload 3
      // 14d: invokedynamic v (Ljava/lang/Object;JJ)La/Pl; bsm=a/qB.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 152: athrow
      // 153: iload 8
      // 155: dup
      // 156: istore 9
      // 158: aload 6
      // 15a: ifnull 1a7
      // 15d: ifne 18a
      // 160: goto 16d
      // 163: ldc2_w 1646143198549462321
      // 166: lload 3
      // 167: invokedynamic v (Ljava/lang/Object;JJ)La/Pl; bsm=a/qB.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16c: athrow
      // 16d: iload 9
      // 16f: sipush 22079
      // 172: lload 3
      // 173: lconst_0
      // 174: lcmp
      // 175: ifle 199
      // 178: ldc2_w 2702862205933357281
      // 17b: lload 3
      // 17c: lxor
      // 17d: invokedynamic e (IJ)I bsm=a/qB.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 182: ixor
      // 183: istore 10
      // 185: aload 6
      // 187: ifnonnull 234
      // 18a: iload 9
      // 18c: sipush 5578
      // 18f: ldc2_w 9219978851463318295
      // 192: lload 3
      // 193: lxor
      // 194: invokedynamic e (IJ)I bsm=a/qB.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 199: ixor
      // 19a: goto 1a7
      // 19d: ldc2_w 1646143198549462321
      // 1a0: lload 3
      // 1a1: invokedynamic v (Ljava/lang/Object;JJ)La/Pl; bsm=a/qB.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a6: athrow
      // 1a7: istore 10
      // 1a9: aload 6
      // 1ab: ifnonnull 234
      // 1ae: bipush 1
      // 1af: goto 1bc
      // 1b2: ldc2_w 1646143198549462321
      // 1b5: lload 3
      // 1b6: invokedynamic v (Ljava/lang/Object;JJ)La/Pl; bsm=a/qB.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bb: athrow
      // 1bc: goto 233
      // 1bf: bipush 0
      // 1c0: goto 233
      // 1c3: aload 7
      // 1c5: aload 2
      // 1c6: if_acmpne 232
      // 1c9: iload 8
      // 1cb: dup
      // 1cc: istore 9
      // 1ce: aload 6
      // 1d0: ifnull 21d
      // 1d3: ifeq 200
      // 1d6: goto 1e3
      // 1d9: ldc2_w 1646143198549462321
      // 1dc: lload 3
      // 1dd: invokedynamic v (Ljava/lang/Object;JJ)La/Pl; bsm=a/qB.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e2: athrow
      // 1e3: iload 9
      // 1e5: sipush 17518
      // 1e8: ldc2_w 8210923544747383474
      // 1eb: lload 3
      // 1ec: lxor
      // 1ed: invokedynamic e (IJ)I bsm=a/qB.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f2: lconst_1
      // 1f3: lload 3
      // 1f4: lcmp
      // 1f5: ifgt 20f
      // 1f8: ixor
      // 1f9: istore 10
      // 1fb: aload 6
      // 1fd: ifnonnull 234
      // 200: iload 9
      // 202: sipush 32060
      // 205: ldc2_w 2792135578568893411
      // 208: lload 3
      // 209: lxor
      // 20a: invokedynamic e (IJ)I bsm=a/qB.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20f: ixor
      // 210: goto 21d
      // 213: ldc2_w 1646143198549462321
      // 216: lload 3
      // 217: invokedynamic v (Ljava/lang/Object;JJ)La/Pl; bsm=a/qB.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21c: athrow
      // 21d: istore 10
      // 21f: aload 6
      // 221: ifnonnull 234
      // 224: bipush 1
      // 225: goto 233
      // 228: ldc2_w 1646143198549462321
      // 22b: lload 3
      // 22c: invokedynamic v (Ljava/lang/Object;JJ)La/Pl; bsm=a/qB.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 231: athrow
      // 232: bipush 0
      // 233: ireturn
      // 234: iload 10
      // 236: lconst_1
      // 237: lload 3
      // 238: lcmp
      // 239: ifgt 252
      // 23c: iload 9
      // 23e: ixor
      // 23f: aload 6
      // 241: ifnull 1bc
      // 244: sipush 32060
      // 247: ldc2_w 2792135578568893411
      // 24a: lload 3
      // 24b: lxor
      // 24c: invokedynamic e (IJ)I bsm=a/qB.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 251: ixor
      // 252: lconst_0
      // 253: lload 3
      // 254: lcmp
      // 255: ifge 1af
      // 258: tableswitch 32 0 3 -38 -153 -170 -52
      // 278: aconst_null
      // 279: athrow
      // try (31 -> 43): 44 a/Pl
      // try (38 -> 50): 51 a/Pl
      // try (48 -> 62): 63 a/Pl
      // try (55 -> 71): 72 a/Pl
      // try (88 -> 91): 92 a/Pl
      // try (90 -> 103): 104 a/Pl
      // try (96 -> 111): 112 a/Pl
      // try (116 -> 119): 120 a/Pl
      // try (124 -> 130): 131 a/Pl
      // try (139 -> 143): 144 a/Pl
      // try (151 -> 154): 155 a/Pl
      // try (171 -> 180): 181 a/Pl
      // try (186 -> 189): 190 a/Pl
      // try (203 -> 206): 207 a/Pl
      // try (223 -> 232): 233 a/Pl
      // try (238 -> 242): 242 a/Pl
   }

   private int S(Object[] param1) {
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
      // 0c: getstatic a/qB.bb J
      // 0f: lload 3
      // 10: lxor
      // 11: lstore 3
      // 12: ldc2_w 2326384312052326767
      // 15: lload 3
      // 16: invokedynamic v (JJ)[Ljava/lang/String; bsm=a/qB.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: bipush 0
      // 1c: istore 6
      // 1e: astore 5
      // 20: aload 1
      // 21: bipush 0
      // 22: aaload
      // 23: checkcast a/OB
      // 26: ldc2_w 2327076168911039966
      // 29: lload 3
      // 2a: invokedynamic x (Ljava/lang/Object;JJ)La/OB; bsm=a/qB.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f: astore 7
      // 31: aload 7
      // 33: ifnull 9f
      // 36: aload 7
      // 38: lconst_1
      // 39: lload 3
      // 3a: lcmp
      // 3b: ifgt 6c
      // 3e: aload 5
      // 40: ifnull 6c
      // 43: ldc2_w 2326912834963199685
      // 46: lload 3
      // 47: invokedynamic x (Ljava/lang/Object;JJ)La/OB; bsm=a/qB.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c: aload 0
      // 4d: if_acmpne 9f
      // 50: goto 5d
      // 53: ldc2_w 2325327314861587372
      // 56: lload 3
      // 57: invokedynamic v (Ljava/lang/Object;JJ)La/Pl; bsm=a/qB.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c: athrow
      // 5d: aload 7
      // 5f: goto 6c
      // 62: ldc2_w 2325327314861587372
      // 65: lload 3
      // 66: invokedynamic v (Ljava/lang/Object;JJ)La/Pl; bsm=a/qB.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6b: athrow
      // 6c: ldc2_w 2326626244168596261
      // 6f: lload 3
      // 70: invokedynamic x (Ljava/lang/Object;JJ)Z bsm=a/qB.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 75: aload 5
      // 77: ifnull a7
      // 7a: ifeq 9f
      // 7d: goto 8a
      // 80: ldc2_w 2325327314861587372
      // 83: lload 3
      // 84: invokedynamic v (Ljava/lang/Object;JJ)La/Pl; bsm=a/qB.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 89: athrow
      // 8a: iinc 6 1
      // 8d: aload 5
      // 8f: aload 7
      // 91: ldc2_w 2327076168911039966
      // 94: lload 3
      // 95: invokedynamic x (Ljava/lang/Object;JJ)La/OB; bsm=a/qB.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9a: astore 7
      // 9c: ifnonnull 31
      // 9f: lload 3
      // a0: lconst_0
      // a1: lcmp
      // a2: ifle 7d
      // a5: iload 6
      // a7: ireturn
      // try (28 -> 40): 41 a/Pl
      // try (35 -> 46): 47 a/Pl
      // try (51 -> 57): 58 a/Pl
   }

   @Override
   protected void l(MQ var1, long var2, Po var4) {
      long var5 = bb ^ 127070943061447L;

      try {
         if ((var2 & f<"x">(f<"H">(4018531216034028025L, var5), 4018754397886632088L, var5)) != 0L) {
            f<"x">(this, f<"x">(var1, f<"H">(4018531216034028025L, var5), 0.0F, 4018793596274707661L, var5), 4018659776721590523L, var5);
         }
      } catch (Pl var7) {
         throw f<"v">(var7, 4020030983680912419L, var5);
      }
   }

   static {
      c();
      long var11 = bb ^ 17148967442410L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var15 = var13.doFinal("\b\u0019Î]\u0086\u001c}?".getBytes("ISO-8859-1"));
      String var22 = b(var15).intern();
      int var10001 = -1;
      ib = var22;
      sb = new HashMap(13);
      Cipher var0;
      var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var6 = new long[4];
      int var3 = 0;
      String var4 = "ñ:#\u001a\u0088-.\u0083fº0\u0080æ¾y®";
      int var5 = "ñ:#\u001a\u0088-.\u0083fº0\u0080æ¾y®".length();
      byte var2 = 0;

      label29:
      while (true) {
         var10001 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
         long[] var18 = var6;
         var10001 = var3++;
         long var24 = (var7[0] & 255L) << 56
            | (var7[1] & 255L) << 48
            | (var7[2] & 255L) << 40
            | (var7[3] & 255L) << 32
            | (var7[4] & 255L) << 24
            | (var7[5] & 255L) << 16
            | (var7[6] & 255L) << 8
            | var7[7] & 255L;
         byte var27 = -1;

         while (true) {
            long var8 = var24;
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
            long var29 = (var10[0] & 255L) << 56
               | (var10[1] & 255L) << 48
               | (var10[2] & 255L) << 40
               | (var10[3] & 255L) << 32
               | (var10[4] & 255L) << 24
               | (var10[5] & 255L) << 16
               | (var10[6] & 255L) << 8
               | var10[7] & 255L;
            switch (var27) {
               case 0:
                  var18[var10001] = var29;
                  if (var2 >= var5) {
                     pb = var6;
                     rb = new ConcurrentHashMap();
                     return;
                  }
                  break;
               default:
                  var18[var10001] = var29;
                  if (var2 < var5) {
                     continue label29;
                  }

                  var4 = "\u0002_(\u008e\u0080\u008c ®\u009el^ýýtml";
                  var5 = "\u0002_(\u008e\u0080\u008c ®\u009el^ýýtml".length();
                  var2 = 0;
            }

            byte var21 = var2;
            var2 += 8;
            var7 = var4.substring(var21, var2).getBytes("ISO-8859-1");
            var18 = var6;
            var10001 = var3++;
            var24 = (var7[0] & 255L) << 56
               | (var7[1] & 255L) << 48
               | (var7[2] & 255L) << 40
               | (var7[3] & 255L) << 32
               | (var7[4] & 255L) << 24
               | (var7[5] & 255L) << 16
               | (var7[6] & 255L) << 8
               | var7[7] & 255L;
            var27 = 0;
         }
      }
   }

   private static Pl b(Pl var0) {
      return var0;
   }

   private static String b(byte[] var0) {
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

   private static int d(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 18447;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = rb.get(var14);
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
      long var5 = pb[var3];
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
      Object[] var9 = (Object[])sb.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            sb.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/qB", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = rb.putIfAbsent(var14, var17);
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

   private static int d(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = d(var4, var5);
      var1.setTarget(MethodHandles.insertArguments("b", 0, var4, var5, var7));
      return var7;
   }

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("d".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/qB" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (xb[var4] != null) {
         return var4;
      }

      Object var5 = wb[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 17;
         case 1 -> 48;
         case 2 -> 29;
         case 3 -> 46;
         case 4 -> 37;
         case 5 -> 25;
         case 6 -> 50;
         case 7 -> 23;
         case 8 -> 27;
         case 9 -> 57;
         case 10 -> 3;
         case 11 -> 30;
         case 12 -> 51;
         case 13 -> 19;
         case 14 -> 33;
         case 15 -> 28;
         case 16 -> 53;
         case 17 -> 42;
         case 18 -> 5;
         case 19 -> 41;
         case 20 -> 22;
         case 21 -> 39;
         case 22 -> 40;
         case 23 -> 61;
         case 24 -> 20;
         case 25 -> 59;
         case 26 -> 8;
         case 27 -> 47;
         case 28 -> 4;
         case 29 -> 52;
         case 30 -> 14;
         case 31 -> 18;
         case 32 -> 55;
         case 33 -> 10;
         case 34 -> 43;
         case 35 -> 24;
         case 36 -> 26;
         case 37 -> 56;
         case 38 -> 15;
         case 39 -> 2;
         case 40 -> 16;
         case 41 -> 0;
         case 42 -> 7;
         case 43 -> 32;
         case 44 -> 63;
         case 45 -> 45;
         case 46 -> 11;
         case 47 -> 36;
         case 48 -> 54;
         case 49 -> 1;
         case 50 -> 12;
         case 51 -> 35;
         case 52 -> 62;
         case 53 -> 44;
         case 54 -> 6;
         case 55 -> 9;
         case 56 -> 60;
         case 57 -> 31;
         case 58 -> 21;
         case 59 -> 49;
         case 60 -> 34;
         case 61 -> 38;
         case 62 -> 13;
         default -> 58;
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

      xb[var4] = new String(var13);
      return var4;
   }

   private static void c() {
      wb[0] = "\u0017m*V";
      wb[1] = boolean.class;
      xb[1] = "java/lang/Boolean";
      wb[2] = "w\u0014c!";
      wb[3] = "Tz^\u0017fq!ZU\u0018w>\\BF\u001f~w4";
      wb[4] = "\u0017k+,";
      wb[5] = "g\u0001Rq";
      wb[6] = "\u0012oyr";
      wb[7] = float.class;
      xb[7] = "java/lang/Float";
      wb[8] = void.class;
      xb[8] = "java/lang/Void";
      wb[9] = long.class;
      xb[9] = "java/lang/Long";
      wb[10] = "Cd]T";
      wb[11] = "-*M'";
      wb[12] = "?\u000f\u007f*\u001c\u000f4\u0000nea\u0017'\u0007g,";
      wb[13] = "~k\u0004#N-\u000bK\u000f,_bjE\u0004'[8\u001e";
      wb[14] = int.class;
      xb[14] = "java/lang/Integer";
      wb[15] = "#^\"\u001f*|V~)\u0010;37p\"\u001b?iC";
      wb[16] = "c\u0000E}wih\u000fT2\u0016gc\u0004Ph";
      wb[17] = "4\u0003\u0004QtpnGIZ\u000fL\u000e\u0014FV3qo\u0016I@~\u0017gFDL3p|\u0007[T\u000f";
      wb[18] = "OY\u0006E\u0018MM\f\u0001.\f3\u0014WB\u0013\u0000\u000e\u0011CRLi";
      wb[19] = "A\u0000\u0018mi4CU\u001f\u0006qJ\u001e]\u001bih!\u001e\u0019]|\u0018";
      wb[20] = "OWmg\u0012d\u0000\rz~{\u001cp\u000fkcF1M\n\u007fs\u0019X@Jb$KgJWbr{e\u001bL=tF`\u000f\\b\u001d";
      wb[21] = "\u0010\u0010wlG\u0012JT:g<\u0015*S:+_O\u0011Tqm^u";
      wb[22] = "Z<#)} \u0000xn\"\u0006%`+$.`{\u00070e1xG\u0006'%9w9\u0004r\"R";
      wb[23] = "\u007f\u001c\u000ej\tf'KBgtoFHHg\u0016z,\n\rd\u0005\u0014";
      wb[24] = "jM%\u0010CQ0\th\u001b8MPZg\u0017\u0004P1Xh\u0001I6i\u000b \u0004H]iOf\u00118";
      wb[25] = "=+dt\u000b\u001c?~c\u001f\u001eb=+dt\u000b\u001c?~c\u001f";
      wb[26] = "Zxu\u001cDo[x\"D4bf *DWc\u001a!*\u0013\u000f";
      wb[27] = "\u0011~)_[@K:dT `+i.XF\u001bLroG^'";
      wb[28] = ">_b\bNwd\u001b/\u00035a\u0004\u001c5\r\by9\u0019!\u001dW\u00109Pb\u0010\u000f+>\u001b$\u00115";
      wb[29] = "\u0000(\u0010akk\u0001(G9\u001bs<rF\u007fxj\u00017N{b\u0017";
      wb[30] = "u%\u001dvHj/'Dq7=Kk\u001b T 7j\u001bw\fPv<\u0001&^ms(\u0011y7m )Br\nh49\u001d\u001b";
      wb[31] = "/}-S\u0019\r-(*81s/}-S\u0019\r-(*8";
      wb[32] = "e~\n4v@?:G?\rM_;R=1Z;q\n!|'ddDspC.<X>\r";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = wb[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(xb[var4], false, qB.class.getClassLoader());
            wb[var4] = var5;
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
      Object var5 = wb[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = xb[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = c(var12, var10, var11);
         if (var13 != null) {
            wb[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
               if (var13 != null) {
                  wb[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = f(1149091279894814L, 0L);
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
      Object var5 = wb[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = xb[var4];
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
            wb[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(1149091279894814L, 0L);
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
                  wb[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = f(1149091279894814L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'C' && var8 != 209 && var8 != 'H' && var8 != 'a') {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)wb[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'x') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'v') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)wb[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'C') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 209) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'H') {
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

   private static CallSite f(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/qB" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
