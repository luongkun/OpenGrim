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

class qS extends q4 {
   final qQ this$0;
   private static final long ab = odd.cL(MethodHandles.lookup().lookupClass());
   private static final long[] ib;
   private static final ConcurrentMap kb;
   private static final Map lb = new HashMap(13);
   private static final Object[] ub = new Object[61];
   private static final String[] vb = new String[61];

   private qS(qQ var1, long var2) {
      var2 = ab ^ var2;
      long var4 = var2 ^ 96099417242806L;
      Objects.requireNonNull(var1);
      this.this$0 = var1;
      super();
      h<"g">(h<"v">(this, 5864892894570580883L, var2), d<"t">(11571, 9159839721619608514L ^ var2), 5868188216982373683L, var2);
      h<"g">(h<"v">(this, 5866062177918836016L, var2), 12.0F, 5867814725628008999L, var2);
      h<"g">(h<"v">(this, 5866648062177874956L, var2), true, 5866935522751859009L, var2);
      h<"g">(this, h<"T">(5866347005234398495L, var2), 5868034036474937403L, var2);
      h<"g">(h<"v">(this, 5867721297597912979L, var2), this::lambda$new$0, 5865352735315068407L, var2);
   }

   @Override
   protected void Z(CFn param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/qS.ab J
      // 03: ldc2_w 46210565924380
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 4699331456701019086
      // 0b: lload 2
      // 0c: invokedynamic â (JJ)[La/AY; bsm=a/qS.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 0
      // 12: aload 1
      // 13: invokespecial a/q4.Z (La/CFn;)V
      // 16: astore 4
      // 18: aload 1
      // 19: aload 4
      // 1b: ifnull 4e
      // 1e: ldc2_w 4699677559119923164
      // 21: lload 2
      // 22: invokedynamic g (Ljava/lang/Object;JJ)La/tI; bsm=a/qS.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27: ldc2_w 4698149470489107591
      // 2a: lload 2
      // 2b: invokedynamic T (JJ)La/tI; bsm=a/qS.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30: if_acmpne a6
      // 33: goto 40
      // 36: ldc2_w 4697521904265659993
      // 39: lload 2
      // 3a: invokedynamic â (Ljava/lang/Object;JJ)La/Pl; bsm=a/qS.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f: athrow
      // 40: aload 1
      // 41: goto 4e
      // 44: ldc2_w 4697521904265659993
      // 47: lload 2
      // 48: invokedynamic â (Ljava/lang/Object;JJ)La/Pl; bsm=a/qS.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d: athrow
      // 4e: ldc2_w 4700068480430267858
      // 51: lload 2
      // 52: invokedynamic g (Ljava/lang/Object;JJ)La/s3; bsm=a/qS.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57: ldc2_w 4698707400398559717
      // 5a: lload 2
      // 5b: invokedynamic T (JJ)La/s3; bsm=a/qS.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 60: if_acmpne a6
      // 63: aload 0
      // 64: ldc2_w 4698864302024735994
      // 67: lload 2
      // 68: invokedynamic T (JJ)La/i2; bsm=a/qS.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6d: ldc2_w 4697892799763288166
      // 70: lload 2
      // 71: invokedynamic g (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/qS.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 76: aload 0
      // 77: bipush 0
      // 78: aload 0
      // 79: ldc2_w 4697306271167884842
      // 7c: lload 2
      // 7d: invokedynamic v (Ljava/lang/Object;JJ)La/MY; bsm=a/qS.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 82: ldc2_w 4697869187795196867
      // 85: lload 2
      // 86: invokedynamic g (Ljava/lang/Object;JJ)Ljava/lang/CharSequence; bsm=a/qS.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8b: invokeinterface java/lang/CharSequence.length ()I 1
      // 90: ldc2_w 4698644150142213445
      // 93: lload 2
      // 94: invokedynamic g (Ljava/lang/Object;IIJJ)V bsm=a/qS.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 99: goto a6
      // 9c: ldc2_w 4697521904265659993
      // 9f: lload 2
      // a0: invokedynamic â (Ljava/lang/Object;JJ)La/Pl; bsm=a/qS.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a5: athrow
      // a6: return
      // try (11 -> 21): 22 a/Pl
      // try (14 -> 27): 28 a/Pl
      // try (32 -> 59): 60 a/Pl
   }

   @Override
   protected void t(CFe param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/qS.ab J
      // 003: ldc2_w 24781351534280
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w 117868860492795
      // 00d: lxor
      // 00e: lstore 4
      // 010: pop2
      // 011: ldc2_w 1865437479990061850
      // 014: lload 2
      // 015: invokedynamic â (JJ)[La/AY; bsm=a/qS.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01a: astore 6
      // 01c: aload 1
      // 01d: aload 6
      // 01f: ifnull 052
      // 022: ldc2_w 1866325994623600737
      // 025: lload 2
      // 026: invokedynamic g (Ljava/lang/Object;JJ)La/tI; bsm=a/qS.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02b: ldc2_w 1866480928005227603
      // 02e: lload 2
      // 02f: invokedynamic T (JJ)La/tI; bsm=a/qS.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 034: if_acmpne 1db
      // 037: goto 044
      // 03a: ldc2_w 1865844596754701965
      // 03d: lload 2
      // 03e: invokedynamic â (Ljava/lang/Object;JJ)La/Pl; bsm=a/qS.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 043: athrow
      // 044: aload 1
      // 045: goto 052
      // 048: ldc2_w 1865844596754701965
      // 04b: lload 2
      // 04c: invokedynamic â (Ljava/lang/Object;JJ)La/Pl; bsm=a/qS.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 051: athrow
      // 052: aload 6
      // 054: ifnull 08c
      // 057: ldc2_w 1865557211563711246
      // 05a: lload 2
      // 05b: invokedynamic g (Ljava/lang/Object;JJ)La/CEa; bsm=a/qS.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 060: ldc2_w 1865777973231419337
      // 063: lload 2
      // 064: invokedynamic T (JJ)La/CEa; bsm=a/qS.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 069: if_acmpne 1db
      // 06c: goto 079
      // 06f: ldc2_w 1865844596754701965
      // 072: lload 2
      // 073: invokedynamic â (Ljava/lang/Object;JJ)La/Pl; bsm=a/qS.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 078: athrow
      // 079: aload 1
      // 07a: aload 6
      // 07c: ifnull 180
      // 07f: goto 08c
      // 082: ldc2_w 1865844596754701965
      // 085: lload 2
      // 086: invokedynamic â (Ljava/lang/Object;JJ)La/Pl; bsm=a/qS.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08b: athrow
      // 08c: ldc2_w 1865273655417185134
      // 08f: lload 2
      // 090: invokedynamic g (Ljava/lang/Object;JJ)La/fS; bsm=a/qS.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 095: ldc2_w 1865342921554667354
      // 098: lload 2
      // 099: invokedynamic T (JJ)La/fS; bsm=a/qS.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09e: if_acmpeq 168
      // 0a1: aload 1
      // 0a2: aload 6
      // 0a4: ifnull 180
      // 0a7: goto 0b4
      // 0aa: ldc2_w 1865844596754701965
      // 0ad: lload 2
      // 0ae: invokedynamic â (Ljava/lang/Object;JJ)La/Pl; bsm=a/qS.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b3: athrow
      // 0b4: ldc2_w 1865273655417185134
      // 0b7: lload 2
      // 0b8: invokedynamic g (Ljava/lang/Object;JJ)La/fS; bsm=a/qS.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bd: ldc2_w 1868328285437237523
      // 0c0: lload 2
      // 0c1: invokedynamic T (JJ)La/fS; bsm=a/qS.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c6: if_acmpeq 168
      // 0c9: goto 0d6
      // 0cc: ldc2_w 1865844596754701965
      // 0cf: lload 2
      // 0d0: invokedynamic â (Ljava/lang/Object;JJ)La/Pl; bsm=a/qS.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d5: athrow
      // 0d6: aload 1
      // 0d7: aload 6
      // 0d9: ifnull 180
      // 0dc: goto 0e9
      // 0df: ldc2_w 1865844596754701965
      // 0e2: lload 2
      // 0e3: invokedynamic â (Ljava/lang/Object;JJ)La/Pl; bsm=a/qS.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e8: athrow
      // 0e9: ldc2_w 1865273655417185134
      // 0ec: lload 2
      // 0ed: invokedynamic g (Ljava/lang/Object;JJ)La/fS; bsm=a/qS.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f2: ldc2_w 1865102951663268642
      // 0f5: lload 2
      // 0f6: invokedynamic T (JJ)La/fS; bsm=a/qS.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fb: if_acmpeq 168
      // 0fe: goto 10b
      // 101: ldc2_w 1865844596754701965
      // 104: lload 2
      // 105: invokedynamic â (Ljava/lang/Object;JJ)La/Pl; bsm=a/qS.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10a: athrow
      // 10b: aload 1
      // 10c: ldc2_w 1865273655417185134
      // 10f: lload 2
      // 110: invokedynamic g (Ljava/lang/Object;JJ)La/fS; bsm=a/qS.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 115: ldc2_w 1864522758114520230
      // 118: lload 2
      // 119: invokedynamic T (JJ)La/fS; bsm=a/qS.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11e: if_acmpne 1db
      // 121: goto 12e
      // 124: ldc2_w 1865844596754701965
      // 127: lload 2
      // 128: invokedynamic â (Ljava/lang/Object;JJ)La/Pl; bsm=a/qS.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12d: athrow
      // 12e: aload 0
      // 12f: aload 6
      // 131: ifnull 1dc
      // 134: goto 141
      // 137: ldc2_w 1865844596754701965
      // 13a: lload 2
      // 13b: invokedynamic â (Ljava/lang/Object;JJ)La/Pl; bsm=a/qS.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 140: athrow
      // 141: ldc2_w 1865637742509520638
      // 144: lload 2
      // 145: invokedynamic v (Ljava/lang/Object;JJ)La/MY; bsm=a/qS.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14a: ldc2_w 1866200725788508951
      // 14d: lload 2
      // 14e: invokedynamic g (Ljava/lang/Object;JJ)Ljava/lang/CharSequence; bsm=a/qS.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 153: invokeinterface java/lang/CharSequence.isEmpty ()Z 1
      // 158: ifeq 1db
      // 15b: goto 168
      // 15e: ldc2_w 1865844596754701965
      // 161: lload 2
      // 162: invokedynamic â (Ljava/lang/Object;JJ)La/Pl; bsm=a/qS.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 167: athrow
      // 168: aload 1
      // 169: ldc2_w 1865003400583861106
      // 16c: lload 2
      // 16d: invokedynamic g (Ljava/lang/Object;JJ)V bsm=a/qS.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 172: aload 1
      // 173: goto 180
      // 176: ldc2_w 1865844596754701965
      // 179: lload 2
      // 17a: invokedynamic â (Ljava/lang/Object;JJ)La/Pl; bsm=a/qS.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17f: athrow
      // 180: ldc2_w 1865164314088299740
      // 183: lload 2
      // 184: invokedynamic g (Ljava/lang/Object;JJ)V bsm=a/qS.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 189: aload 0
      // 18a: getfield a/qS.this$0 La/qQ;
      // 18d: aload 0
      // 18e: aload 1
      // 18f: ldc2_w 1865273655417185134
      // 192: lload 2
      // 193: invokedynamic g (Ljava/lang/Object;JJ)La/fS; bsm=a/qS.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 198: ldc2_w 1865342921554667354
      // 19b: lload 2
      // 19c: invokedynamic T (JJ)La/fS; bsm=a/qS.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a1: if_acmpeq 1b2
      // 1a4: bipush 1
      // 1a5: goto 1b3
      // 1a8: ldc2_w 1865844596754701965
      // 1ab: lload 2
      // 1ac: invokedynamic â (Ljava/lang/Object;JJ)La/Pl; bsm=a/qS.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b1: athrow
      // 1b2: bipush 0
      // 1b3: lload 4
      // 1b5: dup2_x1
      // 1b6: pop2
      // 1b7: bipush 3
      // 1b8: anewarray 249
      // 1bb: dup_x1
      // 1bc: swap
      // 1bd: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 1c0: bipush 2
      // 1c1: swap
      // 1c2: aastore
      // 1c3: dup_x2
      // 1c4: dup_x2
      // 1c5: pop
      // 1c6: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1c9: bipush 1
      // 1ca: swap
      // 1cb: aastore
      // 1cc: dup_x1
      // 1cd: swap
      // 1ce: bipush 0
      // 1cf: swap
      // 1d0: aastore
      // 1d1: ldc2_w 1868193322516048199
      // 1d4: lload 2
      // 1d5: invokedynamic g (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/qS.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1da: return
      // 1db: aload 0
      // 1dc: aload 1
      // 1dd: invokespecial a/q4.t (La/CFe;)V
      // 1e0: return
      // try (14 -> 24): 25 a/Pl
      // try (17 -> 30): 31 a/Pl
      // try (35 -> 44): 45 a/Pl
      // try (37 -> 52): 53 a/Pl
      // try (57 -> 67): 68 a/Pl
      // try (64 -> 79): 80 a/Pl
      // try (72 -> 87): 88 a/Pl
      // try (84 -> 99): 100 a/Pl
      // try (92 -> 112): 113 a/Pl
      // try (104 -> 120): 121 a/Pl
      // try (117 -> 133): 134 a/Pl
      // try (125 -> 143): 144 a/Pl
      // try (148 -> 164): 164 a/Pl
   }

   @Override
   protected void U(CF3 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/qS.ab J
      // 003: ldc2_w 96480636048196
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -5445101850750859626
      // 00b: lload 2
      // 00c: invokedynamic â (JJ)[La/AY; bsm=a/qS.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: aload 1
      // 012: ldc2_w -5447090504456369232
      // 015: lload 2
      // 016: invokedynamic g (Ljava/lang/Object;JJ)I bsm=a/qS.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01b: istore 5
      // 01d: astore 4
      // 01f: iload 5
      // 021: aload 4
      // 023: ifnull 083
      // 026: sipush 11901
      // 029: ldc2_w 8965439749314164110
      // 02c: lload 2
      // 02d: lxor
      // 02e: invokedynamic t (IJ)I bsm=a/qS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 033: if_icmplt 074
      // 036: goto 043
      // 039: ldc2_w -5446946587491634431
      // 03c: lload 2
      // 03d: invokedynamic â (Ljava/lang/Object;JJ)La/Pl; bsm=a/qS.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 042: athrow
      // 043: iload 5
      // 045: aload 4
      // 047: ifnull 083
      // 04a: goto 057
      // 04d: ldc2_w -5446946587491634431
      // 050: lload 2
      // 051: invokedynamic â (Ljava/lang/Object;JJ)La/Pl; bsm=a/qS.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 056: athrow
      // 057: sipush 27363
      // 05a: ldc2_w 8811806185399775505
      // 05d: lload 2
      // 05e: lxor
      // 05f: invokedynamic t (IJ)I bsm=a/qS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 064: if_icmple 141
      // 067: goto 074
      // 06a: ldc2_w -5446946587491634431
      // 06d: lload 2
      // 06e: invokedynamic â (Ljava/lang/Object;JJ)La/Pl; bsm=a/qS.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 073: athrow
      // 074: iload 5
      // 076: goto 083
      // 079: ldc2_w -5446946587491634431
      // 07c: lload 2
      // 07d: invokedynamic â (Ljava/lang/Object;JJ)La/Pl; bsm=a/qS.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 082: athrow
      // 083: aload 4
      // 085: ifnull 0b4
      // 088: sipush 14246
      // 08b: ldc2_w 6913387218961247319
      // 08e: lload 2
      // 08f: lxor
      // 090: invokedynamic t (IJ)I bsm=a/qS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 095: if_icmpeq 141
      // 098: goto 0a5
      // 09b: ldc2_w -5446946587491634431
      // 09e: lload 2
      // 09f: invokedynamic â (Ljava/lang/Object;JJ)La/Pl; bsm=a/qS.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a4: athrow
      // 0a5: iload 5
      // 0a7: goto 0b4
      // 0aa: ldc2_w -5446946587491634431
      // 0ad: lload 2
      // 0ae: invokedynamic â (Ljava/lang/Object;JJ)La/Pl; bsm=a/qS.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b3: athrow
      // 0b4: aload 4
      // 0b6: ifnull 0e5
      // 0b9: sipush 26628
      // 0bc: ldc2_w 5196687468928365553
      // 0bf: lload 2
      // 0c0: lxor
      // 0c1: invokedynamic t (IJ)I bsm=a/qS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c6: if_icmpeq 141
      // 0c9: goto 0d6
      // 0cc: ldc2_w -5446946587491634431
      // 0cf: lload 2
      // 0d0: invokedynamic â (Ljava/lang/Object;JJ)La/Pl; bsm=a/qS.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d5: athrow
      // 0d6: iload 5
      // 0d8: goto 0e5
      // 0db: ldc2_w -5446946587491634431
      // 0de: lload 2
      // 0df: invokedynamic â (Ljava/lang/Object;JJ)La/Pl; bsm=a/qS.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e4: athrow
      // 0e5: aload 4
      // 0e7: ifnull 13e
      // 0ea: sipush 20521
      // 0ed: ldc2_w 5707646183209389017
      // 0f0: lload 2
      // 0f1: lxor
      // 0f2: invokedynamic t (IJ)I bsm=a/qS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f7: if_icmpne 14b
      // 0fa: goto 107
      // 0fd: ldc2_w -5446946587491634431
      // 100: lload 2
      // 101: invokedynamic â (Ljava/lang/Object;JJ)La/Pl; bsm=a/qS.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 106: athrow
      // 107: aload 0
      // 108: aload 4
      // 10a: ifnull 142
      // 10d: goto 11a
      // 110: ldc2_w -5446946587491634431
      // 113: lload 2
      // 114: invokedynamic â (Ljava/lang/Object;JJ)La/Pl; bsm=a/qS.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 119: athrow
      // 11a: getfield a/qS.this$0 La/qQ;
      // 11d: ldc2_w -5445728613273724922
      // 120: lload 2
      // 121: invokedynamic v (Ljava/lang/Object;JJ)La/Mk; bsm=a/qS.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 126: ldc2_w -5446103499344448311
      // 129: lload 2
      // 12a: invokedynamic g (Ljava/lang/Object;JJ)F bsm=a/qS.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12f: fconst_0
      // 130: fcmpg
      // 131: goto 13e
      // 134: ldc2_w -5446946587491634431
      // 137: lload 2
      // 138: invokedynamic â (Ljava/lang/Object;JJ)La/Pl; bsm=a/qS.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13d: athrow
      // 13e: ifge 14b
      // 141: aload 0
      // 142: aload 1
      // 143: invokespecial a/q4.U (La/CF3;)V
      // 146: aload 4
      // 148: ifnonnull 162
      // 14b: aload 1
      // 14c: ldc2_w -5446785588221554498
      // 14f: lload 2
      // 150: invokedynamic g (Ljava/lang/Object;JJ)V bsm=a/qS.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 155: goto 162
      // 158: ldc2_w -5446946587491634431
      // 15b: lload 2
      // 15c: invokedynamic â (Ljava/lang/Object;JJ)La/Pl; bsm=a/qS.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 161: athrow
      // 162: return
      // try (13 -> 22): 23 a/Pl
      // try (16 -> 30): 31 a/Pl
      // try (27 -> 41): 42 a/Pl
      // try (35 -> 47): 48 a/Pl
      // try (52 -> 60): 61 a/Pl
      // try (54 -> 66): 67 a/Pl
      // try (71 -> 79): 80 a/Pl
      // try (73 -> 85): 86 a/Pl
      // try (90 -> 98): 99 a/Pl
      // try (92 -> 106): 107 a/Pl
      // try (103 -> 120): 121 a/Pl
      // try (127 -> 135): 136 a/Pl
   }

   private void lambda$new$0(long var1, qQ var3) {
      var1 = ab ^ var1;
      long var4 = var1 ^ 129290207762662L;
      Object[] var10005 = new Object[]{null, null, true};
      var10005[1] = var4;
      var10005[0] = this;
      h<"g">(var3, var10005, 5399878934671407706L, var1);
   }

   static {
      f();
      long var0 = ab ^ 74513624456782L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[6];
      int var5 = 0;
      String var6 = "<Hk\u0000ç\u0002]\u0006½\u0087ì\"²ïª\u0092\u008b3ÇÄb|ÈË!ÆZ¢Îøb¨";
      int var7 = "<Hk\u0000ç\u0002]\u0006½\u0087ì\"²ïª\u0092\u008b3ÇÄb|ÈË!ÆZ¢Îøb¨".length();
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
                     ib = var8;
                     kb = new ConcurrentHashMap();
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var21;
                  if (var4 < var7) {
                     continue label23;
                  }

                  var6 = "8{Ó>¹\u008e\u000e¾ûO\u0084\u0017Oð¼\u0003";
                  var7 = "8{Ó>¹\u008e\u000e¾ûO\u0084\u0017Oð¼\u0003".length();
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

   private static Pl b(Pl var0) {
      return var0;
   }

   private static int d(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 12182;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = kb.get(var14);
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
      long var5 = ib[var3];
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
      Object[] var9 = (Object[])lb.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            lb.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/qS", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = kb.putIfAbsent(var14, var17);
      if (var10000 == null) {
         var10000 = var17;
      }

      return (Integer)var10000;
   }

   private static int c(int var0, long var1, int var3, int var4, long var5) {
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
      var1.setTarget(MethodHandles.insertArguments("c", 0, var4, var5, var7));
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
         throw new RuntimeException("a/qS" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int i(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (vb[var4] != null) {
         return var4;
      }

      Object var5 = ub[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 44;
         case 1 -> 0;
         case 2 -> 35;
         case 3 -> 23;
         case 4 -> 41;
         case 5 -> 24;
         case 6 -> 16;
         case 7 -> 51;
         case 8 -> 54;
         case 9 -> 43;
         case 10 -> 18;
         case 11 -> 1;
         case 12 -> 48;
         case 13 -> 45;
         case 14 -> 30;
         case 15 -> 4;
         case 16 -> 56;
         case 17 -> 25;
         case 18 -> 12;
         case 19 -> 2;
         case 20 -> 14;
         case 21 -> 8;
         case 22 -> 27;
         case 23 -> 53;
         case 24 -> 58;
         case 25 -> 11;
         case 26 -> 57;
         case 27 -> 28;
         case 28 -> 36;
         case 29 -> 7;
         case 30 -> 32;
         case 31 -> 6;
         case 32 -> 42;
         case 33 -> 17;
         case 34 -> 38;
         case 35 -> 22;
         case 36 -> 26;
         case 37 -> 34;
         case 38 -> 52;
         case 39 -> 9;
         case 40 -> 55;
         case 41 -> 59;
         case 42 -> 61;
         case 43 -> 21;
         case 44 -> 31;
         case 45 -> 37;
         case 46 -> 62;
         case 47 -> 33;
         case 48 -> 49;
         case 49 -> 19;
         case 50 -> 46;
         case 51 -> 5;
         case 52 -> 60;
         case 53 -> 15;
         case 54 -> 47;
         case 55 -> 39;
         case 56 -> 50;
         case 57 -> 13;
         case 58 -> 3;
         case 59 -> 10;
         case 60 -> 29;
         case 61 -> 63;
         case 62 -> 40;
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

      vb[var4] = new String(var13);
      return var4;
   }

   private static void f() {
      ub[0] = "\u0014STZ";
      ub[1] = "X~\u0001_]^-^\nPL\u0011LP\u0001[HK8";
      ub[2] = void.class;
      vb[2] = "java/lang/Void";
      ub[3] = "]b@S";
      ub[4] = ")\u0017^\u001eDw\"\u0018OQ8n-\u0018I\u001d\u0006~";
      ub[5] = "0neD";
      ub[6] = "\u000b\u001cKH";
      ub[7] = "U\f+/";
      ub[8] = "\u0005\f>\u0012";
      ub[9] = "\u0013c\u0005n";
      ub[10] = boolean.class;
      vb[10] = "java/lang/Boolean";
      ub[11] = int.class;
      vb[11] = "java/lang/Integer";
      ub[12] = float.class;
      vb[12] = "java/lang/Float";
      ub[13] = "S\t(\u000f,";
      ub[14] = "H0E7";
      ub[15] = "3\u007fZ!";
      ub[16] = "m/\n;";
      ub[17] = "O\u0000(8-\u000bD\u000f9w@\u000fD\u0013\r<r\u0012@\u000f=<";
      ub[18] = "\u000b\u0019\u0019Q";
      ub[19] = ";mY\u0017\ft[";
      ub[20] = "\u0002>\u000b2";
      ub[21] = "\u000f5S\bO";
      ub[22] = "<[&\u000e";
      ub[23] = "7>3gC";
      ub[24] = "\u0006\b[lF";
      ub[25] = ",> /UM'11`4C,:5:";
      ub[26] = "[ b\u0015q\r\u00030=\u0015\f\u001aas|\u0010kY\u001a4gC3gX-kLq]\u000f;l\u0010\f";
      ub[27] = "'\u0011#)\u0013t(\u0016/\u007fx\u000b\u0016D$d\t7*\u0017`i\u0000M";
      ub[28] = "\u0005N\u0002=+0\u0001\u0004\u001cw\u0015\u000eVvC%d;\u0001\u001d\u0014u(a";
      ub[29] = "ci.GSsf1<9m\u0001\u007f9n\u0000Tm=eb9\fej4.\u0003[smhS";
      ub[30] = "2<u\u001et{=;yH\u001f,\u0003i9Kx.}x7_.B";
      ub[31] = " \"@\t-L3 J\u0014J\u007f\b\u001d}?J\\-1\\\u00024O/;A";
      ub[32] = "'B[mmm1EI RpIAFt2ss\u0016Psn\u000e";
      ub[33] = ">\\^sZ^-^Tn=f\rzvVqw\u001dyrRg >\\^sZ^-^Tn";
      ub[34] = "Q\u0005EI[\u0010G\u0002W\u0004d\u0001?Q_K\b\u0014AB]A\u0015s";
      ub[35] = "\u00145?\u0004LwI)i\u001e)}*we\u0007\u0010$S9~\u000fV\u001b\u0013,d\u0003T!D:c_)";
      ub[36] = "Y\u0018lIv=[\u0019d\bJ/5Og\u0011/\u007fJ\u0012h\ruE";
      ub[37] = "tU\u000bv\u0000TgW\u0001kggA}2B**tU\u000bv\u0000TgW\u0001k";
      ub[38] = "u\u0002LZK0c\u0005^\u0017t5\u001bWZ\u0010\n> F_B\tS";
      ub[39] = " \n\u001fNm($@\u0001\u0004S\u0016P2\\Ac/y^\u0001]55";
      ub[40] = "rI,YI\u0001w\u0011>'RO\u0010I!]W\u000f\u007fD?_P";
      ub[41] = "0]\u0011x16#_\u001beV\u0002\u0017u\"O\u000e\u0001\u0015saz582Y\u001fi72/";
      ub[42] = "\u001am\u001f\\\u0011\u0002\u001e'\u0001\u0016/>&j\u0019OA]\u001a+\u0007\u0013Tb\u0019.\u0003@\u0010^X0_U/[B>\u0002S\u0015\fT9^.";
      ub[43] = "\u000e\u001dS\u0017w[\u000bEAil\u0019l\u001d\u001f\u0007rHRNL\fx";
      ub[44] = "Q\u0015d+!:U_za\u001f\u0004\u0014-$hq9\f\u0013w;z3";
      ub[45] = "WEeS\u001dUFKq\u0005qF>]qQ\u0016G@L\u007fE@";
      ub[46] = "\u0013\u001fv:3l\u0005\u0018dw\fd}\u001ck#lrGK}$0\u000f";
      ub[47] = "b%d\tQrg}vwJE\u0000%i\rO|o(w\u000fH";
      ub[48] = "eC&\f\u0017?a\t8F)\u0001YF+\u0004Q#6K5\u0006V_`\u001f0\u001eTe7\t7B)";
      ub[49] = "n=4_/\u0001jvgY\u0014!\u0004f5S-\\9|lJql";
      ub[50] = "@|;!Az\u0017,w{yJ|)1+\u0017.@h/w\u0002\u0011Er!*\u0004+\u0012d&vy";
      ub[51] = "A\u000b\f^P$W\f\u001e\u0013o\u0001/XOQ\u001e=\u0013\u000b\u000b\\\u0017G";
      ub[52] = "\u0015\u0014C[\\%\u0011^]\u0011b\u001bI,\u0004@\u0000|TF\\P_|";
      ub[53] = "\u0006zObP\u0014U>Bk*Fo)\bn[RSzLcR";
      ub[54] = "8;\u001e6$Mkh\u0015<E-\u0005:\u0000''\u0014?q@+7s";
      ub[55] = "S#8]>3\u0000p3W_Rn\"&L=jTif@-\rWv=^\"7\u0000`:\u0002_";
      ub[56] = "\u0000\u001a%@_tUD=Zg\u001fo@ Q\tqS\u0001>\r\u001cN";
      ub[57] = "?1oVs\u0013;{q\u001cM-X\tx\u0014r\u00188d|_!\u001e";
      ub[58] = "@6\u0019#l[D|\u0007iRQ|cXoiG\u0004b\u0005l,;\u00112Zj.C\u0010oY/R";
      ub[59] = "E@9N\\#TEkM1E*@n\bOu\u0011QkZL";
      ub[60] = "WY\u00032,\u0019\u0002\u0007\u001b(\u0014H8\u0005\u0019)t^\u0002R\u000f.(#";
   }

   private static Class j(long var0, long var2) {
      Class var5 = null;
      int var4 = i(var0, var2);
      Object var6 = ub[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(vb[var4], false, qS.class.getClassLoader());
            ub[var4] = var5;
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
      Object var5 = ub[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = vb[var4];
      int var7 = var6.indexOf(8);
      Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = j(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = e(var12, var10, var11);
         if (var13 != null) {
            ub[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = f(var14[var15], var10, var11);
               if (var13 != null) {
                  ub[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = j(1794409721109211L, 0L);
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
      Object var5 = ub[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = vb[var4];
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
            ub[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = j(1794409721109211L, 0L);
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
                  ub[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = j(1794409721109211L, 0L);
         }
      }
   }

   private static MethodHandle c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'v' && var8 != 208 && var8 != 'T' && var8 != 234) {
            var11 = l(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)ub[i(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'g') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 226) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)ub[i(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'v') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 208) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'T') {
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
         throw new RuntimeException("a/qS" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
