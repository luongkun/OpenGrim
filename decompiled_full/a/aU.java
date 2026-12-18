package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Comparator;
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

public class aU {
   private static final wX y;
   private static final double b = 1.7;
   private final A4 r;
   private final bN k;
   private final Comparator<Pg> N;
   private static final long a = odd.Wj(MethodHandles.lookup().lookupClass());
   private static final long[] c;
   private static final ConcurrentMap d;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[92];
   private static final String[] g = new String[92];

   public aU(A4 var1, bN var2) {
      long var3 = a ^ 125169149468262L;
      int var5 = (int)((var3 ^ 122900795692074L) >>> 32);
      long var6 = (var3 ^ 122900795692074L) << 32 >>> 32;
      super();
      this.N = this::c;
      this.r = var1;
      this.k = var2;
   }

   boolean M(Object[] param1) {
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
      // 0e: checkcast a/Pg
      // 11: astore 4
      // 13: pop
      // 14: getstatic a/aU.a J
      // 17: lload 2
      // 18: lxor
      // 19: lstore 2
      // 1a: ldc2_w 2995178718984204216
      // 1d: lload 2
      // 1e: invokedynamic ô (JJ)Ljava/lang/String; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23: astore 5
      // 25: aload 4
      // 27: ldc2_w 2992762535826375153
      // 2a: lload 2
      // 2b: invokedynamic v (JJ)La/mx; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30: ldc2_w 2997059727021139890
      // 33: lload 2
      // 34: invokedynamic ä (Ljava/lang/Object;JJ)La/CE2; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39: ldc2_w 2992762535826375153
      // 3c: lload 2
      // 3d: invokedynamic v (JJ)La/mx; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42: ldc2_w 2993721899982849415
      // 45: lload 2
      // 46: invokedynamic ä (Ljava/lang/Object;JJ)La/z1; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b: ldc2_w 2996875907765057057
      // 4e: lload 2
      // 4f: invokedynamic ô (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54: aload 5
      // 56: ifnonnull 85
      // 59: ifeq 9e
      // 5c: goto 69
      // 5f: ldc2_w 2996157356755580768
      // 62: lload 2
      // 63: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 68: athrow
      // 69: aload 0
      // 6a: getfield a/aU.r La/A4;
      // 6d: aload 4
      // 6f: ldc2_w 2992983200541041839
      // 72: lload 2
      // 73: invokedynamic ä (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 78: goto 85
      // 7b: ldc2_w 2996157356755580768
      // 7e: lload 2
      // 7f: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 84: athrow
      // 85: aload 5
      // 87: ifnonnull 9b
      // 8a: ifeq 9e
      // 8d: goto 9a
      // 90: ldc2_w 2996157356755580768
      // 93: lload 2
      // 94: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 99: athrow
      // 9a: bipush 1
      // 9b: goto 9f
      // 9e: bipush 0
      // 9f: ireturn
      // try (21 -> 40): 41 a/Pl
      // try (39 -> 51): 52 a/Pl
      // try (56 -> 59): 60 a/Pl
   }

   public static boolean p(Pg param0, @Nullable bf param1, @Nullable SI param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/aU.a J
      // 003: ldc2_w 97274625998189
      // 006: lxor
      // 007: lstore 3
      // 008: ldc2_w -5240644030682992276
      // 00b: lload 3
      // 00c: invokedynamic ô (JJ)Ljava/lang/String; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: astore 5
      // 013: aload 0
      // 014: ifnonnull 025
      // 017: aconst_null
      // 018: goto 04a
      // 01b: ldc2_w -5242189880098526796
      // 01e: lload 3
      // 01f: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 024: athrow
      // 025: ldc2_w -5233238657994565044
      // 028: lload 3
      // 029: invokedynamic ô (JJ)La/ia; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02e: ldc2_w -5240283445944224334
      // 031: lload 3
      // 032: invokedynamic ä (Ljava/lang/Object;JJ)La/mE; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 037: aload 0
      // 038: ldc2_w -5241801712933429249
      // 03b: lload 3
      // 03c: invokedynamic ä (Ljava/lang/Object;JJ)La/CNH; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 041: ldc2_w -5241641933029540765
      // 044: lload 3
      // 045: invokedynamic ä (Ljava/lang/Object;Ljava/lang/Object;JJ)La/CNM; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04a: astore 6
      // 04c: aload 6
      // 04e: ifnull 073
      // 051: aload 1
      // 052: ifnull 073
      // 055: goto 062
      // 058: ldc2_w -5242189880098526796
      // 05b: lload 3
      // 05c: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 061: athrow
      // 062: aload 2
      // 063: ifnonnull 07f
      // 066: goto 073
      // 069: ldc2_w -5242189880098526796
      // 06c: lload 3
      // 06d: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 072: athrow
      // 073: bipush 0
      // 074: ireturn
      // 075: ldc2_w -5242189880098526796
      // 078: lload 3
      // 079: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07e: athrow
      // 07f: ldc2_w -5233238657994565044
      // 082: lload 3
      // 083: invokedynamic ô (JJ)La/ia; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 088: ldc2_w -5241371786405434280
      // 08b: lload 3
      // 08c: invokedynamic ä (Ljava/lang/Object;JJ)La/CE3; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 091: aload 6
      // 093: ldc2_w -5233542820512801690
      // 096: lload 3
      // 097: invokedynamic ä (Ljava/lang/Object;Ljava/lang/Object;JJ)La/i9; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09c: astore 7
      // 09e: aload 7
      // 0a0: aload 1
      // 0a1: getstatic a/aU.y La/wX;
      // 0a4: aload 2
      // 0a5: ldc2_w -5235353703942357540
      // 0a8: lload 3
      // 0a9: invokedynamic v (JJ)La/iq; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ae: ldc2_w -5241339321165130731
      // 0b1: lload 3
      // 0b2: invokedynamic ä (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b7: aload 5
      // 0b9: ifnonnull 0ff
      // 0bc: ifeq 12b
      // 0bf: goto 0cc
      // 0c2: ldc2_w -5242189880098526796
      // 0c5: lload 3
      // 0c6: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cb: athrow
      // 0cc: ldc2_w -5233238657994565044
      // 0cf: lload 3
      // 0d0: invokedynamic ô (JJ)La/ia; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d5: ldc2_w -5241371786405434280
      // 0d8: lload 3
      // 0d9: invokedynamic ä (Ljava/lang/Object;JJ)La/CE3; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0de: aload 6
      // 0e0: ldc2_w -5241900577888343027
      // 0e3: lload 3
      // 0e4: invokedynamic v (JJ)La/CPl; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e9: ldc2_w -5240138243659492624
      // 0ec: lload 3
      // 0ed: invokedynamic ä (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f2: goto 0ff
      // 0f5: ldc2_w -5242189880098526796
      // 0f8: lload 3
      // 0f9: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fe: athrow
      // 0ff: ifne 12b
      // 102: aload 6
      // 104: ldc2_w -5240427563797445081
      // 107: lload 3
      // 108: invokedynamic v (JJ)La/CNM; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10d: if_acmpeq 12b
      // 110: goto 11d
      // 113: ldc2_w -5242189880098526796
      // 116: lload 3
      // 117: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11c: athrow
      // 11d: bipush 1
      // 11e: goto 12c
      // 121: ldc2_w -5242189880098526796
      // 124: lload 3
      // 125: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12a: athrow
      // 12b: bipush 0
      // 12c: ireturn
      // try (8 -> 12): 12 a/Pl
      // try (30 -> 34): 35 a/Pl
      // try (32 -> 41): 42 a/Pl
      // try (39 -> 48): 48 a/Pl
      // try (63 -> 76): 77 a/Pl
      // try (75 -> 94): 95 a/Pl
      // try (99 -> 105): 106 a/Pl
      // try (100 -> 112): 112 a/Pl
   }

   public static boolean O(Pg param0, @Nullable bf param1, @Nullable SI param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/aU.a J
      // 03: ldc2_w 8060741220090
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w 8994287867513846523
      // 0b: lload 3
      // 0c: invokedynamic ô (JJ)Ljava/lang/String; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 5
      // 13: aload 0
      // 14: aload 1
      // 15: aload 2
      // 16: ldc2_w 8994859191321191266
      // 19: lload 3
      // 1a: invokedynamic ô (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f: aload 5
      // 21: ifnonnull 35
      // 24: ifne 36
      // 27: goto 34
      // 2a: ldc2_w 8995763475985637923
      // 2d: lload 3
      // 2e: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33: athrow
      // 34: bipush 0
      // 35: ireturn
      // 36: ldc2_w 8991597213054308827
      // 39: lload 3
      // 3a: invokedynamic ô (JJ)La/ia; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f: ldc2_w 8994140166431489573
      // 42: lload 3
      // 43: invokedynamic ä (Ljava/lang/Object;JJ)La/mE; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48: aload 0
      // 49: ldc2_w 8995445686154253416
      // 4c: lload 3
      // 4d: invokedynamic ä (Ljava/lang/Object;JJ)La/CNH; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 52: ldc2_w 8995567807515178996
      // 55: lload 3
      // 56: invokedynamic ä (Ljava/lang/Object;Ljava/lang/Object;JJ)La/CNM; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b: astore 6
      // 5d: ldc2_w 8991597213054308827
      // 60: lload 3
      // 61: invokedynamic ô (JJ)La/ia; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 66: ldc2_w 8995297097701287887
      // 69: lload 3
      // 6a: invokedynamic ä (Ljava/lang/Object;JJ)La/CE3; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6f: aload 6
      // 71: aload 5
      // 73: ifnonnull b9
      // 76: ldc2_w 8993821218424770461
      // 79: lload 3
      // 7a: invokedynamic v (JJ)La/CPl; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7f: ldc2_w 8993711733216794983
      // 82: lload 3
      // 83: invokedynamic ä (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 88: ifne e8
      // 8b: goto 98
      // 8e: ldc2_w 8995763475985637923
      // 91: lload 3
      // 92: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 97: athrow
      // 98: ldc2_w 8991597213054308827
      // 9b: lload 3
      // 9c: invokedynamic ô (JJ)La/ia; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a1: ldc2_w 8995297097701287887
      // a4: lload 3
      // a5: invokedynamic ä (Ljava/lang/Object;JJ)La/CE3; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // aa: aload 6
      // ac: goto b9
      // af: ldc2_w 8995763475985637923
      // b2: lload 3
      // b3: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b8: athrow
      // b9: ldc2_w 8991972825947641841
      // bc: lload 3
      // bd: invokedynamic ä (Ljava/lang/Object;Ljava/lang/Object;JJ)La/i9; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c2: aload 1
      // c3: getstatic a/aU.y La/wX;
      // c6: ldc2_w 8993396076543128502
      // c9: lload 3
      // ca: invokedynamic ä (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cf: aload 5
      // d1: ifnonnull e5
      // d4: ifeq e8
      // d7: goto e4
      // da: ldc2_w 8995763475985637923
      // dd: lload 3
      // de: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e3: athrow
      // e4: bipush 1
      // e5: goto e9
      // e8: bipush 0
      // e9: ireturn
      // try (8 -> 17): 18 a/Pl
      // try (38 -> 54): 55 a/Pl
      // try (47 -> 66): 67 a/Pl
      // try (71 -> 82): 83 a/Pl
   }

   boolean B(Object[] param1) {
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
      // 004: checkcast a/Pg
      // 007: astore 4
      // 009: dup
      // 00a: bipush 0
      // 00b: aaload
      // 00c: checkcast java/lang/Long
      // 00f: invokevirtual java/lang/Long.longValue ()J
      // 012: lstore 2
      // 013: pop
      // 014: getstatic a/aU.a J
      // 017: lload 2
      // 018: lxor
      // 019: lstore 2
      // 01a: ldc2_w 3750424665373209125
      // 01d: lload 2
      // 01e: invokedynamic ô (JJ)Ljava/lang/String; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 023: astore 5
      // 025: aload 4
      // 027: ifnonnull 038
      // 02a: aconst_null
      // 02b: goto 05e
      // 02e: ldc2_w 3749617559996263165
      // 031: lload 2
      // 032: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 037: athrow
      // 038: ldc2_w 3753359357762656517
      // 03b: lload 2
      // 03c: invokedynamic ô (JJ)La/ia; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 041: ldc2_w 3751380436628207355
      // 044: lload 2
      // 045: invokedynamic ä (Ljava/lang/Object;JJ)La/mE; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04a: aload 4
      // 04c: ldc2_w 3749299761507802294
      // 04f: lload 2
      // 050: invokedynamic ä (Ljava/lang/Object;JJ)La/CNH; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 055: ldc2_w 3749426146694659882
      // 058: lload 2
      // 059: invokedynamic ä (Ljava/lang/Object;Ljava/lang/Object;JJ)La/CNM; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05e: astore 6
      // 060: aload 6
      // 062: ifnull 08d
      // 065: ldc2_w 3752978276200832108
      // 068: lload 2
      // 069: lconst_1
      // 06a: lcmp
      // 06b: ifle 09c
      // 06e: lload 2
      // 06f: invokedynamic v (JJ)La/mx; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 074: ldc2_w 3749982818727066159
      // 077: lload 2
      // 078: invokedynamic ä (Ljava/lang/Object;JJ)La/CE2; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07d: ifnonnull 099
      // 080: goto 08d
      // 083: ldc2_w 3749617559996263165
      // 086: lload 2
      // 087: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08c: athrow
      // 08d: bipush 1
      // 08e: ireturn
      // 08f: ldc2_w 3749617559996263165
      // 092: lload 2
      // 093: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 098: athrow
      // 099: ldc2_w 3753359357762656517
      // 09c: lload 2
      // 09d: invokedynamic ô (JJ)La/ia; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a2: ldc2_w 3750295042636132113
      // 0a5: lload 2
      // 0a6: invokedynamic ä (Ljava/lang/Object;JJ)La/CE3; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ab: aload 6
      // 0ad: ldc2_w 3753244617241806037
      // 0b0: lload 2
      // 0b1: invokedynamic ä (Ljava/lang/Object;Ljava/lang/Object;JJ)F bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b6: ldc 0.6
      // 0b8: fcmpl
      // 0b9: aload 5
      // 0bb: ifnonnull 1f6
      // 0be: ifgt 1f5
      // 0c1: goto 0ce
      // 0c4: ldc2_w 3749617559996263165
      // 0c7: lload 2
      // 0c8: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cd: athrow
      // 0ce: ldc2_w 3753359357762656517
      // 0d1: lload 2
      // 0d2: invokedynamic ô (JJ)La/ia; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d7: ldc2_w 3750295042636132113
      // 0da: lload 2
      // 0db: invokedynamic ä (Ljava/lang/Object;JJ)La/CE3; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e0: aload 6
      // 0e2: ldc2_w 3750153124879807589
      // 0e5: lload 2
      // 0e6: invokedynamic ä (Ljava/lang/Object;Ljava/lang/Object;JJ)F bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0eb: fconst_1
      // 0ec: fcmpg
      // 0ed: aload 5
      // 0ef: ifnonnull 1f6
      // 0f2: goto 0ff
      // 0f5: ldc2_w 3749617559996263165
      // 0f8: lload 2
      // 0f9: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fe: athrow
      // 0ff: iflt 1f5
      // 102: goto 10f
      // 105: ldc2_w 3749617559996263165
      // 108: lload 2
      // 109: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10e: athrow
      // 10f: ldc2_w 3753359357762656517
      // 112: lload 2
      // 113: invokedynamic ô (JJ)La/ia; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 118: ldc2_w 3750295042636132113
      // 11b: lload 2
      // 11c: invokedynamic ä (Ljava/lang/Object;JJ)La/CE3; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 121: aload 6
      // 123: ldc2_w 3750478510567397788
      // 126: lload 2
      // 127: invokedynamic ä (Ljava/lang/Object;Ljava/lang/Object;JJ)F bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12c: fconst_1
      // 12d: fcmpg
      // 12e: aload 5
      // 130: ifnonnull 1f6
      // 133: goto 140
      // 136: ldc2_w 3749617559996263165
      // 139: lload 2
      // 13a: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13f: athrow
      // 140: iflt 1f5
      // 143: goto 150
      // 146: ldc2_w 3749617559996263165
      // 149: lload 2
      // 14a: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14f: athrow
      // 150: ldc2_w 3753359357762656517
      // 153: lload 2
      // 154: invokedynamic ô (JJ)La/ia; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 159: ldc2_w 3750295042636132113
      // 15c: lload 2
      // 15d: invokedynamic ä (Ljava/lang/Object;JJ)La/CE3; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 162: aload 6
      // 164: ldc2_w 3751066151870662467
      // 167: lload 2
      // 168: invokedynamic v (JJ)La/CPl; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16d: ldc2_w 3750965630590521785
      // 170: lload 2
      // 171: invokedynamic ä (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 176: aload 5
      // 178: ifnonnull 1f6
      // 17b: goto 188
      // 17e: ldc2_w 3749617559996263165
      // 181: lload 2
      // 182: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 187: athrow
      // 188: ifne 1f5
      // 18b: goto 198
      // 18e: ldc2_w 3749617559996263165
      // 191: lload 2
      // 192: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 197: athrow
      // 198: ldc2_w 3753359357762656517
      // 19b: lload 2
      // 19c: invokedynamic ô (JJ)La/ia; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a1: ldc2_w 3750295042636132113
      // 1a4: lload 2
      // 1a5: invokedynamic ä (Ljava/lang/Object;JJ)La/CE3; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1aa: aload 6
      // 1ac: ldc2_w 3753725900411723567
      // 1af: lload 2
      // 1b0: invokedynamic ä (Ljava/lang/Object;Ljava/lang/Object;JJ)La/i9; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b5: ldc2_w 3752978276200832108
      // 1b8: lload 2
      // 1b9: invokedynamic v (JJ)La/mx; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1be: ldc2_w 3749982818727066159
      // 1c1: lload 2
      // 1c2: invokedynamic ä (Ljava/lang/Object;JJ)La/CE2; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c7: getstatic a/aU.y La/wX;
      // 1ca: ldc2_w 3751771583284575080
      // 1cd: lload 2
      // 1ce: invokedynamic ä (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d3: aload 5
      // 1d5: ifnonnull 1f6
      // 1d8: goto 1e5
      // 1db: ldc2_w 3749617559996263165
      // 1de: lload 2
      // 1df: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e4: athrow
      // 1e5: ifne 1f9
      // 1e8: goto 1f5
      // 1eb: ldc2_w 3749617559996263165
      // 1ee: lload 2
      // 1ef: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f4: athrow
      // 1f5: bipush 1
      // 1f6: goto 1fa
      // 1f9: bipush 0
      // 1fa: ireturn
      // try (21 -> 25): 25 a/Pl
      // try (43 -> 56): 57 a/Pl
      // try (45 -> 63): 63 a/Pl
      // try (67 -> 82): 83 a/Pl
      // try (81 -> 101): 102 a/Pl
      // try (87 -> 107): 108 a/Pl
      // try (106 -> 126): 127 a/Pl
      // try (112 -> 132): 133 a/Pl
      // try (131 -> 152): 153 a/Pl
      // try (137 -> 158): 159 a/Pl
      // try (157 -> 185): 186 a/Pl
      // try (163 -> 191): 192 a/Pl
   }

   public @Nullable Integer H() {
      long var1 = a ^ 40429115854446L;
      long var3 = var1 ^ 11887599914367L;
      String var5 = b<"ô">(4919622634600104559L, var1);

      try {
         if (b<"ä">(b<"v">(4926775539342257190L, var1), 4926049177170503760L, var1) == null) {
            return null;
         }
      } catch (Pl var8) {
         throw b<"ô">(var8, 4918912286246410935L, var1);
      }

      Object[] var10004 = new Object[]{null, var3};
      var10004[0] = true;
      Integer var6 = b<"ä">(this, var10004, 4926872534541583878L, var1);

      try {
         if (var5 != null) {
            return var6;
         }

         if (var6 != null) {
            return var6;
         }
      } catch (Pl var7) {
         throw b<"ô">(var7, 4918912286246410935L, var1);
      }

      var10004 = new Object[]{null, var3};
      var10004[0] = false;
      return b<"ä">(this, var10004, 4926872534541583878L, var1);
   }

   public Pg J() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/aU.a J
      // 003: ldc2_w 98775160590785
      // 006: lxor
      // 007: lstore 1
      // 008: lload 1
      // 009: dup2
      // 00a: ldc2_w 134824108579983
      // 00d: lxor
      // 00e: lstore 3
      // 00f: pop2
      // 010: ldc2_w -7212092967433708096
      // 013: lload 1
      // 014: invokedynamic ô (JJ)Ljava/lang/String; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 019: astore 5
      // 01b: ldc2_w -7210244108921670775
      // 01e: lload 1
      // 01f: invokedynamic v (JJ)La/mx; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 024: ldc2_w -7209230904155129857
      // 027: lload 1
      // 028: invokedynamic ä (Ljava/lang/Object;JJ)La/z1; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02d: ifnonnull 044
      // 030: ldc2_w -7211164958349232039
      // 033: lload 1
      // 034: invokedynamic v (JJ)La/Pg; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 039: areturn
      // 03a: ldc2_w -7211387007395740392
      // 03d: lload 1
      // 03e: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 043: athrow
      // 044: aload 0
      // 045: aload 5
      // 047: ifnonnull 087
      // 04a: ldc2_w -7209071998009610540
      // 04d: lload 1
      // 04e: invokedynamic ä (Ljava/lang/Object;JJ)Z bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 053: ifeq 086
      // 056: goto 063
      // 059: ldc2_w -7211387007395740392
      // 05c: lload 1
      // 05d: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 062: athrow
      // 063: aload 0
      // 064: lload 3
      // 065: bipush 1
      // 066: anewarray 4
      // 069: dup_x2
      // 06a: dup_x2
      // 06b: pop
      // 06c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 06f: bipush 0
      // 070: swap
      // 071: aastore
      // 072: ldc2_w -7208868915484580911
      // 075: lload 1
      // 076: invokedynamic ä (Ljava/lang/Object;Ljava/lang/Object;JJ)La/Pg; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07b: areturn
      // 07c: ldc2_w -7211387007395740392
      // 07f: lload 1
      // 080: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 085: athrow
      // 086: aload 0
      // 087: aload 5
      // 089: ifnonnull 0d5
      // 08c: ldc2_w -7209471756647396876
      // 08f: lload 1
      // 090: invokedynamic v (JJ)La/M3; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 095: ldc2_w -7209350861986604273
      // 098: lload 1
      // 099: invokedynamic ä (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09e: ifeq 0d4
      // 0a1: goto 0ae
      // 0a4: ldc2_w -7211387007395740392
      // 0a7: lload 1
      // 0a8: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ad: athrow
      // 0ae: ldc2_w -7210244108921670775
      // 0b1: lload 1
      // 0b2: invokedynamic v (JJ)La/mx; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b7: ldc2_w -7209230904155129857
      // 0ba: lload 1
      // 0bb: invokedynamic ä (Ljava/lang/Object;JJ)La/z1; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c0: ldc2_w -7210964649126772224
      // 0c3: lload 1
      // 0c4: invokedynamic ä (Ljava/lang/Object;JJ)La/Pg; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c9: areturn
      // 0ca: ldc2_w -7211387007395740392
      // 0cd: lload 1
      // 0ce: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d3: athrow
      // 0d4: aload 0
      // 0d5: aload 5
      // 0d7: ifnonnull 114
      // 0da: getfield a/aU.r La/A4;
      // 0dd: ldc2_w -7211193348022979764
      // 0e0: lload 1
      // 0e1: invokedynamic ä (Ljava/lang/Object;JJ)La/ri; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e6: ldc2_w -7209673965061053479
      // 0e9: lload 1
      // 0ea: invokedynamic ä (Ljava/lang/Object;JJ)Z bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ef: ifeq 113
      // 0f2: goto 0ff
      // 0f5: ldc2_w -7211387007395740392
      // 0f8: lload 1
      // 0f9: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fe: athrow
      // 0ff: ldc2_w -7211164958349232039
      // 102: lload 1
      // 103: invokedynamic v (JJ)La/Pg; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 108: areturn
      // 109: ldc2_w -7211387007395740392
      // 10c: lload 1
      // 10d: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 112: athrow
      // 113: aload 0
      // 114: ldc2_w -7208626165057613064
      // 117: lload 1
      // 118: invokedynamic ä (Ljava/lang/Object;JJ)Ljava/lang/Integer; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11d: astore 6
      // 11f: aload 6
      // 121: ifnonnull 13a
      // 124: ldc2_w -7211164958349232039
      // 127: lload 1
      // 128: invokedynamic v (JJ)La/Pg; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12d: goto 163
      // 130: ldc2_w -7211387007395740392
      // 133: lload 1
      // 134: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 139: athrow
      // 13a: ldc2_w -7210244108921670775
      // 13d: lload 1
      // 13e: invokedynamic v (JJ)La/mx; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 143: ldc2_w -7209230904155129857
      // 146: lload 1
      // 147: invokedynamic ä (Ljava/lang/Object;JJ)La/z1; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14c: ldc2_w -7210380053215869886
      // 14f: lload 1
      // 150: invokedynamic ä (Ljava/lang/Object;JJ)La/CJT; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 155: aload 6
      // 157: invokevirtual java/lang/Integer.intValue ()I
      // 15a: ldc2_w -7210172836686941077
      // 15d: lload 1
      // 15e: invokedynamic ä (Ljava/lang/Object;IJJ)La/Pg; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 163: areturn
      // try (14 -> 25): 25 a/Pl
      // try (29 -> 36): 37 a/Pl
      // try (32 -> 56): 56 a/Pl
      // try (61 -> 70): 71 a/Pl
      // try (63 -> 85): 85 a/Pl
      // try (90 -> 100): 101 a/Pl
      // try (92 -> 109): 109 a/Pl
      // try (118 -> 124): 124 a/Pl
   }

   public int Z() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/aU.a J
      // 003: ldc2_w 36713579296695
      // 006: lxor
      // 007: lstore 1
      // 008: lload 1
      // 009: dup2
      // 00a: ldc2_w 119442210615910
      // 00d: lxor
      // 00e: lstore 3
      // 00f: dup2
      // 010: ldc2_w 2399924091641
      // 013: lxor
      // 014: lstore 5
      // 016: pop2
      // 017: ldc2_w -4783096472528520266
      // 01a: lload 1
      // 01b: invokedynamic ô (JJ)Ljava/lang/String; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 020: astore 7
      // 022: ldc2_w -4790025022605830657
      // 025: lload 1
      // 026: invokedynamic v (JJ)La/mx; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02b: ldc2_w -4790191723687538295
      // 02e: lload 1
      // 02f: invokedynamic ä (Ljava/lang/Object;JJ)La/z1; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 034: ifnonnull 043
      // 037: bipush 0
      // 038: ireturn
      // 039: ldc2_w -4784378576582909074
      // 03c: lload 1
      // 03d: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 042: athrow
      // 043: aload 0
      // 044: ldc2_w -4790025022605830657
      // 047: lload 1
      // 048: invokedynamic v (JJ)La/mx; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04d: ldc2_w -4790191723687538295
      // 050: lload 1
      // 051: invokedynamic ä (Ljava/lang/Object;JJ)La/z1; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 056: ldc2_w -4783955943184374666
      // 059: lload 1
      // 05a: invokedynamic ä (Ljava/lang/Object;JJ)La/Pg; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05f: lload 3
      // 060: dup2_x1
      // 061: pop2
      // 062: bipush 2
      // 063: anewarray 4
      // 066: dup_x1
      // 067: swap
      // 068: bipush 1
      // 069: swap
      // 06a: aastore
      // 06b: dup_x2
      // 06c: dup_x2
      // 06d: pop
      // 06e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 071: bipush 0
      // 072: swap
      // 073: aastore
      // 074: ldc2_w -4783505258972823448
      // 077: lload 1
      // 078: invokedynamic ä (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07d: istore 8
      // 07f: aload 0
      // 080: getfield a/aU.r La/A4;
      // 083: ldc2_w -4784290194106346182
      // 086: lload 1
      // 087: invokedynamic ä (Ljava/lang/Object;JJ)La/ri; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08c: ldc2_w -4790582007230806609
      // 08f: lload 1
      // 090: invokedynamic ä (Ljava/lang/Object;JJ)Z bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 095: aload 7
      // 097: ifnonnull 0f1
      // 09a: ifeq 0f0
      // 09d: goto 0aa
      // 0a0: ldc2_w -4784378576582909074
      // 0a3: lload 1
      // 0a4: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a9: athrow
      // 0aa: iload 8
      // 0ac: aload 0
      // 0ad: aload 0
      // 0ae: lload 5
      // 0b0: bipush 1
      // 0b1: anewarray 4
      // 0b4: dup_x2
      // 0b5: dup_x2
      // 0b6: pop
      // 0b7: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0ba: bipush 0
      // 0bb: swap
      // 0bc: aastore
      // 0bd: ldc2_w -4791113828233804377
      // 0c0: lload 1
      // 0c1: invokedynamic ä (Ljava/lang/Object;Ljava/lang/Object;JJ)La/Pg; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c6: lload 3
      // 0c7: dup2_x1
      // 0c8: pop2
      // 0c9: bipush 2
      // 0ca: anewarray 4
      // 0cd: dup_x1
      // 0ce: swap
      // 0cf: bipush 1
      // 0d0: swap
      // 0d1: aastore
      // 0d2: dup_x2
      // 0d3: dup_x2
      // 0d4: pop
      // 0d5: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0d8: bipush 0
      // 0d9: swap
      // 0da: aastore
      // 0db: ldc2_w -4783505258972823448
      // 0de: lload 1
      // 0df: invokedynamic ä (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e4: iadd
      // 0e5: ireturn
      // 0e6: ldc2_w -4784378576582909074
      // 0e9: lload 1
      // 0ea: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ef: athrow
      // 0f0: bipush 0
      // 0f1: istore 9
      // 0f3: iload 9
      // 0f5: sipush 31932
      // 0f8: ldc2_w 4118160166175652929
      // 0fb: lload 1
      // 0fc: lxor
      // 0fd: invokedynamic n (IJ)I bsm=a/aU.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 102: if_icmpge 15c
      // 105: iload 8
      // 107: aload 7
      // 109: ifnonnull 15e
      // 10c: aload 0
      // 10d: ldc2_w -4790025022605830657
      // 110: lload 1
      // 111: invokedynamic v (JJ)La/mx; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 116: ldc2_w -4790191723687538295
      // 119: lload 1
      // 11a: invokedynamic ä (Ljava/lang/Object;JJ)La/z1; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11f: ldc2_w -4784532292233616844
      // 122: lload 1
      // 123: invokedynamic ä (Ljava/lang/Object;JJ)La/CJT; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 128: iload 9
      // 12a: ldc2_w -4790094216151920099
      // 12d: lload 1
      // 12e: invokedynamic ä (Ljava/lang/Object;IJJ)La/Pg; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 133: lload 3
      // 134: dup2_x1
      // 135: pop2
      // 136: bipush 2
      // 137: anewarray 4
      // 13a: dup_x1
      // 13b: swap
      // 13c: bipush 1
      // 13d: swap
      // 13e: aastore
      // 13f: dup_x2
      // 140: dup_x2
      // 141: pop
      // 142: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 145: bipush 0
      // 146: swap
      // 147: aastore
      // 148: ldc2_w -4783505258972823448
      // 14b: lload 1
      // 14c: invokedynamic ä (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 151: iadd
      // 152: istore 8
      // 154: aload 7
      // 156: iinc 9 1
      // 159: ifnull 0f3
      // 15c: iload 8
      // 15e: ireturn
      // try (18 -> 27): 27 a/Pl
      // try (62 -> 73): 74 a/Pl
      // try (72 -> 116): 116 a/Pl
   }

   public M3 p() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/aU.a J
      // 03: ldc2_w 76765038972103
      // 06: lxor
      // 07: lstore 1
      // 08: lload 1
      // 09: dup2
      // 0a: ldc2_w 130233028650304
      // 0d: lxor
      // 0e: lstore 3
      // 0f: pop2
      // 10: ldc2_w -8723644358786006842
      // 13: lload 1
      // 14: invokedynamic ô (JJ)Ljava/lang/String; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19: astore 5
      // 1b: ldc2_w -8721769147515277681
      // 1e: lload 1
      // 1f: invokedynamic v (JJ)La/mx; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24: ldc2_w -8721864215017706759
      // 27: lload 1
      // 28: invokedynamic ä (Ljava/lang/Object;JJ)La/z1; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d: ifnonnull 3c
      // 30: aconst_null
      // 31: areturn
      // 32: ldc2_w -8725128627052455906
      // 35: lload 1
      // 36: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b: athrow
      // 3c: aload 0
      // 3d: ldc2_w -8721769147515277681
      // 40: lload 1
      // 41: invokedynamic v (JJ)La/mx; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46: aload 5
      // 48: ifnonnull a7
      // 4b: ldc2_w -8721864215017706759
      // 4e: lload 1
      // 4f: invokedynamic ä (Ljava/lang/Object;JJ)La/z1; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54: ldc2_w -8724535441995880672
      // 57: lload 1
      // 58: invokedynamic ä (Ljava/lang/Object;JJ)La/Pg; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5d: lload 3
      // 5e: bipush 2
      // 5f: anewarray 4
      // 62: dup_x2
      // 63: dup_x2
      // 64: pop
      // 65: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 68: bipush 1
      // 69: swap
      // 6a: aastore
      // 6b: dup_x1
      // 6c: swap
      // 6d: bipush 0
      // 6e: swap
      // 6f: aastore
      // 70: ldc2_w -8724398382159900392
      // 73: lload 1
      // 74: invokedynamic ä (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 79: ifeq 9d
      // 7c: goto 89
      // 7f: ldc2_w -8725128627052455906
      // 82: lload 1
      // 83: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 88: athrow
      // 89: ldc2_w -8723506279227654356
      // 8c: lload 1
      // 8d: invokedynamic v (JJ)La/M3; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 92: areturn
      // 93: ldc2_w -8725128627052455906
      // 96: lload 1
      // 97: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9c: athrow
      // 9d: aload 0
      // 9e: ldc2_w -8721769147515277681
      // a1: lload 1
      // a2: invokedynamic v (JJ)La/mx; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a7: ldc2_w -8721864215017706759
      // aa: lload 1
      // ab: invokedynamic ä (Ljava/lang/Object;JJ)La/z1; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b0: ldc2_w -8724706268736168186
      // b3: lload 1
      // b4: invokedynamic ä (Ljava/lang/Object;JJ)La/Pg; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b9: lload 3
      // ba: bipush 2
      // bb: anewarray 4
      // be: dup_x2
      // bf: dup_x2
      // c0: pop
      // c1: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // c4: bipush 1
      // c5: swap
      // c6: aastore
      // c7: dup_x1
      // c8: swap
      // c9: bipush 0
      // ca: swap
      // cb: aastore
      // cc: ldc2_w -8724398382159900392
      // cf: lload 1
      // d0: invokedynamic ä (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d5: ifeq ee
      // d8: ldc2_w -8722113864693508878
      // db: lload 1
      // dc: invokedynamic v (JJ)La/M3; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e1: goto ef
      // e4: ldc2_w -8725128627052455906
      // e7: lload 1
      // e8: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ed: athrow
      // ee: aconst_null
      // ef: areturn
      // try (14 -> 23): 23 a/Pl
      // try (27 -> 58): 59 a/Pl
      // try (33 -> 67): 67 a/Pl
      // try (75 -> 104): 104 a/Pl
   }

   public boolean I(M3 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/aU.a J
      // 03: ldc2_w 102878472141437
      // 06: lxor
      // 07: lstore 2
      // 08: lload 2
      // 09: dup2
      // 0a: ldc2_w 121162088666106
      // 0d: lxor
      // 0e: lstore 4
      // 10: pop2
      // 11: ldc2_w -1128859874058291588
      // 14: lload 2
      // 15: invokedynamic ô (JJ)Ljava/lang/String; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a: astore 6
      // 1c: ldc2_w -1131505854532839371
      // 1f: lload 2
      // 20: invokedynamic v (JJ)La/mx; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25: ldc2_w -1130492614315484093
      // 28: lload 2
      // 29: invokedynamic ä (Ljava/lang/Object;JJ)La/z1; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e: ifnull 91
      // 31: aload 0
      // 32: ldc2_w -1131505854532839371
      // 35: lload 2
      // 36: invokedynamic v (JJ)La/mx; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b: ldc2_w -1130492614315484093
      // 3e: lload 2
      // 3f: invokedynamic ä (Ljava/lang/Object;JJ)La/z1; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44: aload 1
      // 45: ldc2_w -1129801745783161293
      // 48: lload 2
      // 49: invokedynamic ä (Ljava/lang/Object;Ljava/lang/Object;JJ)La/Pg; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e: lload 4
      // 50: bipush 2
      // 51: anewarray 4
      // 54: dup_x2
      // 55: dup_x2
      // 56: pop
      // 57: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 5a: bipush 1
      // 5b: swap
      // 5c: aastore
      // 5d: dup_x1
      // 5e: swap
      // 5f: bipush 0
      // 60: swap
      // 61: aastore
      // 62: ldc2_w -1128523731581950046
      // 65: lload 2
      // 66: invokedynamic ä (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6b: aload 6
      // 6d: ifnonnull 8e
      // 70: goto 7d
      // 73: ldc2_w -1130396918814724444
      // 76: lload 2
      // 77: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7c: athrow
      // 7d: ifeq 91
      // 80: goto 8d
      // 83: ldc2_w -1130396918814724444
      // 86: lload 2
      // 87: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8c: athrow
      // 8d: bipush 1
      // 8e: goto 92
      // 91: bipush 0
      // 92: ireturn
      // try (14 -> 52): 53 a/Pl
      // try (21 -> 58): 59 a/Pl
   }

   public boolean a() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/aU.a J
      // 03: ldc2_w 58382698493755
      // 06: lxor
      // 07: lstore 1
      // 08: lload 1
      // 09: dup2
      // 0a: ldc2_w 7396831862460
      // 0d: lxor
      // 0e: lstore 3
      // 0f: dup2
      // 10: ldc2_w 24547973954165
      // 13: lxor
      // 14: lstore 5
      // 16: pop2
      // 17: ldc2_w -4822489451884676294
      // 1a: lload 1
      // 1b: invokedynamic ô (JJ)Ljava/lang/String; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20: astore 7
      // 22: ldc2_w -4824905634220354189
      // 25: lload 1
      // 26: invokedynamic v (JJ)La/mx; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b: ldc2_w -4825107285639589627
      // 2e: lload 1
      // 2f: invokedynamic ä (Ljava/lang/Object;JJ)La/z1; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34: ifnull 93
      // 37: aload 0
      // 38: aload 0
      // 39: lload 5
      // 3b: bipush 1
      // 3c: anewarray 4
      // 3f: dup_x2
      // 40: dup_x2
      // 41: pop
      // 42: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 45: bipush 0
      // 46: swap
      // 47: aastore
      // 48: ldc2_w -4823743161846037205
      // 4b: lload 1
      // 4c: invokedynamic ä (Ljava/lang/Object;Ljava/lang/Object;JJ)La/Pg; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51: lload 3
      // 52: bipush 2
      // 53: anewarray 4
      // 56: dup_x2
      // 57: dup_x2
      // 58: pop
      // 59: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 5c: bipush 1
      // 5d: swap
      // 5e: aastore
      // 5f: dup_x1
      // 60: swap
      // 61: bipush 0
      // 62: swap
      // 63: aastore
      // 64: ldc2_w -4823138402897630492
      // 67: lload 1
      // 68: invokedynamic ä (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6d: aload 7
      // 6f: ifnonnull 90
      // 72: goto 7f
      // 75: ldc2_w -4821545998485396510
      // 78: lload 1
      // 79: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7e: athrow
      // 7f: ifeq 93
      // 82: goto 8f
      // 85: ldc2_w -4821545998485396510
      // 88: lload 1
      // 89: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8e: athrow
      // 8f: bipush 1
      // 90: goto 94
      // 93: bipush 0
      // 94: ireturn
      // try (18 -> 60): 61 a/Pl
      // try (25 -> 66): 67 a/Pl
   }

   private Integer K(Object[] param1) {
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
      // 004: checkcast java/lang/Boolean
      // 007: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 00a: istore 4
      // 00c: dup
      // 00d: bipush 1
      // 00e: aaload
      // 00f: checkcast java/lang/Long
      // 012: invokevirtual java/lang/Long.longValue ()J
      // 015: lstore 2
      // 016: pop
      // 017: getstatic a/aU.a J
      // 01a: lload 2
      // 01b: lxor
      // 01c: lstore 2
      // 01d: lload 2
      // 01e: dup2
      // 01f: ldc2_w 12488686493864
      // 022: lxor
      // 023: lstore 5
      // 025: pop2
      // 026: ldc2_w 4829862683793261870
      // 029: lload 2
      // 02a: invokedynamic ô (JJ)Ljava/lang/String; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02f: aconst_null
      // 030: astore 8
      // 032: astore 7
      // 034: ldc2_w 4828609218849644727
      // 037: lload 2
      // 038: invokedynamic v (JJ)La/Pg; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03d: astore 9
      // 03f: aload 0
      // 040: getfield a/aU.k La/bN;
      // 043: ldc2_w 4835591725079640154
      // 046: lload 2
      // 047: invokedynamic ä (Ljava/lang/Object;JJ)I bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04c: istore 10
      // 04e: bipush 0
      // 04f: istore 11
      // 051: iload 11
      // 053: sipush 31932
      // 056: ldc2_w 4118187021396787929
      // 059: lload 2
      // 05a: lxor
      // 05b: invokedynamic n (IJ)I bsm=a/aU.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 060: if_icmpge 185
      // 063: ldc2_w 4836426204132289383
      // 066: lload 2
      // 067: invokedynamic v (JJ)La/mx; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06c: ldc2_w 4836245452023951121
      // 06f: lload 2
      // 070: invokedynamic ä (Ljava/lang/Object;JJ)La/z1; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 075: ldc2_w 4828409269737839788
      // 078: lload 2
      // 079: invokedynamic ä (Ljava/lang/Object;JJ)La/CJT; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07e: iload 11
      // 080: ldc2_w 4836359316941728901
      // 083: lload 2
      // 084: invokedynamic ä (Ljava/lang/Object;IJJ)La/Pg; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 089: astore 12
      // 08b: aload 7
      // 08d: lload 2
      // 08e: lconst_1
      // 08f: lcmp
      // 090: iflt 182
      // 093: ifnonnull 180
      // 096: aload 0
      // 097: aload 12
      // 099: lload 5
      // 09b: bipush 2
      // 09c: anewarray 4
      // 09f: dup_x2
      // 0a0: dup_x2
      // 0a1: pop
      // 0a2: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0a5: bipush 1
      // 0a6: swap
      // 0a7: aastore
      // 0a8: dup_x1
      // 0a9: swap
      // 0aa: bipush 0
      // 0ab: swap
      // 0ac: aastore
      // 0ad: ldc2_w 4829205481942422768
      // 0b0: lload 2
      // 0b1: invokedynamic ä (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b6: ifeq 17d
      // 0b9: goto 0c6
      // 0bc: ldc2_w 4828527940576976374
      // 0bf: lload 2
      // 0c0: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c5: athrow
      // 0c6: iload 4
      // 0c8: lload 2
      // 0c9: lconst_1
      // 0ca: lcmp
      // 0cb: iflt 108
      // 0ce: aload 7
      // 0d0: ifnonnull 108
      // 0d3: goto 0e0
      // 0d6: ldc2_w 4828527940576976374
      // 0d9: lload 2
      // 0da: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0df: athrow
      // 0e0: ifeq 11f
      // 0e3: goto 0f0
      // 0e6: ldc2_w 4828527940576976374
      // 0e9: lload 2
      // 0ea: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ef: athrow
      // 0f0: aload 12
      // 0f2: ldc2_w 4828074866370473320
      // 0f5: lload 2
      // 0f6: invokedynamic ä (Ljava/lang/Object;JJ)I bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fb: goto 108
      // 0fe: ldc2_w 4828527940576976374
      // 101: lload 2
      // 102: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 107: athrow
      // 108: iload 10
      // 10a: if_icmpgt 11f
      // 10d: aload 7
      // 10f: ifnull 17d
      // 112: goto 11f
      // 115: ldc2_w 4828527940576976374
      // 118: lload 2
      // 119: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11e: athrow
      // 11f: aload 8
      // 121: aload 7
      // 123: ifnonnull 177
      // 126: goto 133
      // 129: ldc2_w 4828527940576976374
      // 12c: lload 2
      // 12d: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 132: athrow
      // 133: ifnull 172
      // 136: goto 143
      // 139: ldc2_w 4828527940576976374
      // 13c: lload 2
      // 13d: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 142: athrow
      // 143: aload 0
      // 144: getfield a/aU.N Ljava/util/Comparator;
      // 147: aload 12
      // 149: aload 9
      // 14b: invokeinterface java/util/Comparator.compare (Ljava/lang/Object;Ljava/lang/Object;)I 3
      // 150: aload 7
      // 152: ifnonnull 174
      // 155: goto 162
      // 158: ldc2_w 4828527940576976374
      // 15b: lload 2
      // 15c: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 161: athrow
      // 162: ifle 17d
      // 165: goto 172
      // 168: ldc2_w 4828527940576976374
      // 16b: lload 2
      // 16c: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 171: athrow
      // 172: iload 11
      // 174: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 177: astore 8
      // 179: aload 12
      // 17b: astore 9
      // 17d: iinc 11 1
      // 180: aload 7
      // 182: ifnull 051
      // 185: aload 8
      // 187: areturn
      // try (63 -> 90): 91 a/Pl
      // try (69 -> 102): 103 a/Pl
      // try (95 -> 108): 109 a/Pl
      // try (107 -> 117): 118 a/Pl
      // try (122 -> 126): 127 a/Pl
      // try (124 -> 134): 135 a/Pl
      // try (131 -> 140): 141 a/Pl
      // try (139 -> 152): 153 a/Pl
      // try (145 -> 158): 159 a/Pl
   }

   private int c(int param1, long param2, Pg param4, Pg param5) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: iload 1
      // 001: i2l
      // 002: bipush 32
      // 004: lshl
      // 005: lload 2
      // 006: bipush 32
      // 008: lshl
      // 009: bipush 32
      // 00b: lushr
      // 00c: lor
      // 00d: getstatic a/aU.a J
      // 010: lxor
      // 011: lstore 6
      // 013: lload 6
      // 015: dup2
      // 016: ldc2_w 1360784199160
      // 019: lxor
      // 01a: lstore 8
      // 01c: dup2
      // 01d: ldc2_w 40411825196852
      // 020: lxor
      // 021: lstore 10
      // 023: dup2
      // 024: ldc2_w 25500760306792
      // 027: lxor
      // 028: lstore 12
      // 02a: dup2
      // 02b: ldc2_w 57481406931459
      // 02e: lxor
      // 02f: lstore 14
      // 031: pop2
      // 032: ldc2_w -3865726066913899405
      // 035: lload 6
      // 037: invokedynamic ô (JJ)Ljava/lang/String; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03c: astore 16
      // 03e: aload 0
      // 03f: lload 12
      // 041: aload 4
      // 043: bipush 2
      // 044: anewarray 4
      // 047: dup_x1
      // 048: swap
      // 049: bipush 1
      // 04a: swap
      // 04b: aastore
      // 04c: dup_x2
      // 04d: dup_x2
      // 04e: pop
      // 04f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 052: bipush 0
      // 053: swap
      // 054: aastore
      // 055: ldc2_w -3865565029782000484
      // 058: lload 6
      // 05a: invokedynamic ä (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05f: aload 16
      // 061: ifnonnull 076
      // 064: ifne 079
      // 067: goto 075
      // 06a: ldc2_w -3864281382198242133
      // 06d: lload 6
      // 06f: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 074: athrow
      // 075: bipush 1
      // 076: goto 07a
      // 079: bipush 0
      // 07a: aload 0
      // 07b: lload 12
      // 07d: aload 5
      // 07f: bipush 2
      // 080: anewarray 4
      // 083: dup_x1
      // 084: swap
      // 085: bipush 1
      // 086: swap
      // 087: aastore
      // 088: dup_x2
      // 089: dup_x2
      // 08a: pop
      // 08b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 08e: bipush 0
      // 08f: swap
      // 090: aastore
      // 091: ldc2_w -3865565029782000484
      // 094: lload 6
      // 096: invokedynamic ä (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09b: aload 16
      // 09d: ifnonnull 0b2
      // 0a0: ifne 0b5
      // 0a3: goto 0b1
      // 0a6: ldc2_w -3864281382198242133
      // 0a9: lload 6
      // 0ab: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b0: athrow
      // 0b1: bipush 1
      // 0b2: goto 0b6
      // 0b5: bipush 0
      // 0b6: invokestatic java/lang/Boolean.compare (ZZ)I
      // 0b9: istore 17
      // 0bb: iload 1
      // 0bc: iflt 133
      // 0bf: aload 16
      // 0c1: ifnonnull 133
      // 0c4: iload 17
      // 0c6: ifeq 0e5
      // 0c9: goto 0d7
      // 0cc: ldc2_w -3864281382198242133
      // 0cf: lload 6
      // 0d1: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d6: athrow
      // 0d7: iload 17
      // 0d9: ireturn
      // 0da: ldc2_w -3864281382198242133
      // 0dd: lload 6
      // 0df: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e4: athrow
      // 0e5: aload 0
      // 0e6: aload 4
      // 0e8: aload 16
      // 0ea: ifnonnull 14d
      // 0ed: lload 8
      // 0ef: dup2_x1
      // 0f0: pop2
      // 0f1: bipush 2
      // 0f2: anewarray 4
      // 0f5: dup_x1
      // 0f6: swap
      // 0f7: bipush 1
      // 0f8: swap
      // 0f9: aastore
      // 0fa: dup_x2
      // 0fb: dup_x2
      // 0fc: pop
      // 0fd: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 100: bipush 0
      // 101: swap
      // 102: aastore
      // 103: ldc2_w -3872101846055871498
      // 106: lload 6
      // 108: invokedynamic ä (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10d: aload 0
      // 10e: lload 8
      // 110: aload 5
      // 112: bipush 2
      // 113: anewarray 4
      // 116: dup_x1
      // 117: swap
      // 118: bipush 1
      // 119: swap
      // 11a: aastore
      // 11b: dup_x2
      // 11c: dup_x2
      // 11d: pop
      // 11e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 121: bipush 0
      // 122: swap
      // 123: aastore
      // 124: ldc2_w -3872101846055871498
      // 127: lload 6
      // 129: invokedynamic ä (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12e: invokestatic java/lang/Boolean.compare (ZZ)I
      // 131: istore 17
      // 133: iload 17
      // 135: iload 1
      // 136: iflt 13e
      // 139: ifeq 14a
      // 13c: iload 17
      // 13e: ireturn
      // 13f: ldc2_w -3864281382198242133
      // 142: lload 6
      // 144: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 149: athrow
      // 14a: aload 0
      // 14b: aload 4
      // 14d: lload 14
      // 14f: bipush 2
      // 150: anewarray 4
      // 153: dup_x2
      // 154: dup_x2
      // 155: pop
      // 156: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 159: bipush 1
      // 15a: swap
      // 15b: aastore
      // 15c: dup_x1
      // 15d: swap
      // 15e: bipush 0
      // 15f: swap
      // 160: aastore
      // 161: ldc2_w -3872390370016482769
      // 164: lload 6
      // 166: invokedynamic ä (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16b: lconst_1
      // 16c: lload 2
      // 16d: lcmp
      // 16e: ifge 1a2
      // 171: aload 16
      // 173: ifnonnull 1b5
      // 176: aload 0
      // 177: aload 5
      // 179: lload 14
      // 17b: bipush 2
      // 17c: anewarray 4
      // 17f: dup_x2
      // 180: dup_x2
      // 181: pop
      // 182: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 185: bipush 1
      // 186: swap
      // 187: aastore
      // 188: dup_x1
      // 189: swap
      // 18a: bipush 0
      // 18b: swap
      // 18c: aastore
      // 18d: ldc2_w -3872390370016482769
      // 190: lload 6
      // 192: invokedynamic ä (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 197: invokestatic java/lang/Boolean.compare (ZZ)I
      // 19a: iload 1
      // 19b: ifle 1a7
      // 19e: istore 17
      // 1a0: iload 17
      // 1a2: ifeq 1b6
      // 1a5: iload 17
      // 1a7: goto 1b5
      // 1aa: ldc2_w -3864281382198242133
      // 1ad: lload 6
      // 1af: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b4: athrow
      // 1b5: ireturn
      // 1b6: ldc2_w -3872922298837424301
      // 1b9: lload 6
      // 1bb: invokedynamic ô (JJ)La/ia; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c0: ldc2_w -3865894553485768531
      // 1c3: lload 6
      // 1c5: invokedynamic ä (Ljava/lang/Object;JJ)La/mE; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ca: aload 4
      // 1cc: ldc2_w -3864596970858421536
      // 1cf: lload 6
      // 1d1: invokedynamic ä (Ljava/lang/Object;JJ)La/CNH; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d6: ldc2_w -3864472259644882564
      // 1d9: lload 6
      // 1db: invokedynamic ä (Ljava/lang/Object;Ljava/lang/Object;JJ)La/CNM; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e0: astore 18
      // 1e2: ldc2_w -3872922298837424301
      // 1e5: lload 6
      // 1e7: invokedynamic ô (JJ)La/ia; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ec: ldc2_w -3865894553485768531
      // 1ef: lload 6
      // 1f1: invokedynamic ä (Ljava/lang/Object;JJ)La/mE; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f6: aload 5
      // 1f8: ldc2_w -3864596970858421536
      // 1fb: lload 6
      // 1fd: invokedynamic ä (Ljava/lang/Object;JJ)La/CNH; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 202: ldc2_w -3864472259644882564
      // 205: lload 6
      // 207: invokedynamic ä (Ljava/lang/Object;Ljava/lang/Object;JJ)La/CNM; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20c: astore 19
      // 20e: ldc2_w -3872922298837424301
      // 211: lload 6
      // 213: invokedynamic ô (JJ)La/ia; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 218: ldc2_w -3864729788191878841
      // 21b: lload 6
      // 21d: invokedynamic ä (Ljava/lang/Object;JJ)La/CE3; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 222: aload 18
      // 224: ldc2_w -3873036462893581693
      // 227: lload 6
      // 229: invokedynamic ä (Ljava/lang/Object;Ljava/lang/Object;JJ)F bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22e: ldc2_w -3872922298837424301
      // 231: lload 6
      // 233: invokedynamic ô (JJ)La/ia; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 238: ldc2_w -3864729788191878841
      // 23b: lload 6
      // 23d: invokedynamic ä (Ljava/lang/Object;JJ)La/CE3; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 242: aload 19
      // 244: ldc2_w -3873036462893581693
      // 247: lload 6
      // 249: invokedynamic ä (Ljava/lang/Object;Ljava/lang/Object;JJ)F bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24e: invokestatic java/lang/Float.compare (FF)I
      // 251: istore 17
      // 253: iload 17
      // 255: dup
      // 256: istore 20
      // 258: aload 16
      // 25a: ifnonnull 2ad
      // 25d: ifeq 28e
      // 260: goto 26e
      // 263: ldc2_w -3864281382198242133
      // 266: lload 6
      // 268: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26d: athrow
      // 26e: iload 20
      // 270: sipush 31313
      // 273: ldc2_w 7095148503561653613
      // 276: lload 6
      // 278: lxor
      // 279: lload 2
      // 27a: ldc2_w 1591207068873650767
      // 27d: lcmp
      // 27e: ifgt 299
      // 281: invokedynamic n (IJ)I bsm=a/aU.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 286: ixor
      // 287: istore 21
      // 289: aload 16
      // 28b: ifnull 540
      // 28e: iload 20
      // 290: sipush 13485
      // 293: ldc2_w 1794713530034520978
      // 296: lload 6
      // 298: lxor
      // 299: invokedynamic n (IJ)I bsm=a/aU.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29e: ixor
      // 29f: goto 2ad
      // 2a2: ldc2_w -3864281382198242133
      // 2a5: lload 6
      // 2a7: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ac: athrow
      // 2ad: istore 21
      // 2af: iload 1
      // 2b0: ifle 2b8
      // 2b3: aload 16
      // 2b5: ifnull 540
      // 2b8: iload 17
      // 2ba: ireturn
      // 2bb: ldc2_w -3864281382198242133
      // 2be: lload 6
      // 2c0: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c5: athrow
      // 2c6: ldc2_w -3872922298837424301
      // 2c9: lload 6
      // 2cb: invokedynamic ô (JJ)La/ia; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d0: ldc2_w -3864729788191878841
      // 2d3: lload 6
      // 2d5: invokedynamic ä (Ljava/lang/Object;JJ)La/CE3; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2da: aload 18
      // 2dc: ldc2_w -3865670029666883638
      // 2df: lload 6
      // 2e1: invokedynamic ä (Ljava/lang/Object;Ljava/lang/Object;JJ)F bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e6: fconst_1
      // 2e7: fsub
      // 2e8: invokestatic java/lang/Math.abs (F)F
      // 2eb: ldc2_w -3872922298837424301
      // 2ee: lload 6
      // 2f0: invokedynamic ô (JJ)La/ia; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f5: ldc2_w -3864729788191878841
      // 2f8: lload 6
      // 2fa: invokedynamic ä (Ljava/lang/Object;JJ)La/CE3; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ff: aload 19
      // 301: ldc2_w -3865670029666883638
      // 304: lload 6
      // 306: invokedynamic ä (Ljava/lang/Object;Ljava/lang/Object;JJ)F bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30b: fconst_1
      // 30c: fsub
      // 30d: invokestatic java/lang/Math.abs (F)F
      // 310: invokestatic java/lang/Float.compare (FF)I
      // 313: istore 17
      // 315: lload 2
      // 316: lconst_1
      // 317: lcmp
      // 318: ifle 371
      // 31b: iload 17
      // 31d: dup
      // 31e: aload 16
      // 320: ifnonnull 368
      // 323: istore 20
      // 325: lconst_1
      // 326: lload 2
      // 327: lcmp
      // 328: ifge 34c
      // 32b: ifeq 34a
      // 32e: iload 20
      // 330: iload 1
      // 331: iflt 554
      // 334: sipush 16285
      // 337: ldc2_w 1702944197011900583
      // 33a: lload 6
      // 33c: lxor
      // 33d: invokedynamic n (IJ)I bsm=a/aU.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 342: ixor
      // 343: istore 21
      // 345: aload 16
      // 347: ifnull 540
      // 34a: iload 20
      // 34c: sipush 13234
      // 34f: ldc2_w 2327944468893828236
      // 352: lload 6
      // 354: lxor
      // 355: invokedynamic n (IJ)I bsm=a/aU.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35a: goto 368
      // 35d: ldc2_w -3864281382198242133
      // 360: lload 6
      // 362: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 367: athrow
      // 368: ixor
      // 369: lload 2
      // 36a: lconst_1
      // 36b: lcmp
      // 36c: iflt 554
      // 36f: istore 21
      // 371: aload 16
      // 373: ifnull 540
      // 376: iload 17
      // 378: ireturn
      // 379: ldc2_w -3864281382198242133
      // 37c: lload 6
      // 37e: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 383: athrow
      // 384: ldc2_w -3872922298837424301
      // 387: lload 6
      // 389: invokedynamic ô (JJ)La/ia; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38e: ldc2_w -3864729788191878841
      // 391: lload 6
      // 393: invokedynamic ä (Ljava/lang/Object;JJ)La/CE3; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 398: aload 18
      // 39a: ldc2_w -3864869517217248717
      // 39d: lload 6
      // 39f: invokedynamic ä (Ljava/lang/Object;Ljava/lang/Object;JJ)F bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a4: fconst_1
      // 3a5: fsub
      // 3a6: invokestatic java/lang/Math.abs (F)F
      // 3a9: ldc2_w -3872922298837424301
      // 3ac: lload 6
      // 3ae: invokedynamic ô (JJ)La/ia; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b3: ldc2_w -3864729788191878841
      // 3b6: lload 6
      // 3b8: invokedynamic ä (Ljava/lang/Object;JJ)La/CE3; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3bd: aload 19
      // 3bf: ldc2_w -3864869517217248717
      // 3c2: lload 6
      // 3c4: invokedynamic ä (Ljava/lang/Object;Ljava/lang/Object;JJ)F bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c9: fconst_1
      // 3ca: fsub
      // 3cb: invokestatic java/lang/Math.abs (F)F
      // 3ce: invokestatic java/lang/Float.compare (FF)I
      // 3d1: iload 1
      // 3d2: iflt 3e2
      // 3d5: aload 16
      // 3d7: ifnonnull 45a
      // 3da: istore 17
      // 3dc: iload 1
      // 3dd: iflt 450
      // 3e0: iload 17
      // 3e2: ifeq 3f3
      // 3e5: iload 17
      // 3e7: ireturn
      // 3e8: ldc2_w -3864281382198242133
      // 3eb: lload 6
      // 3ed: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f2: athrow
      // 3f3: aload 0
      // 3f4: aload 5
      // 3f6: lload 10
      // 3f8: bipush 1
      // 3f9: bipush 3
      // 3fa: anewarray 4
      // 3fd: dup_x1
      // 3fe: swap
      // 3ff: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 402: bipush 2
      // 403: swap
      // 404: aastore
      // 405: dup_x2
      // 406: dup_x2
      // 407: pop
      // 408: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 40b: bipush 1
      // 40c: swap
      // 40d: aastore
      // 40e: dup_x1
      // 40f: swap
      // 410: bipush 0
      // 411: swap
      // 412: aastore
      // 413: ldc2_w -3870866014921306427
      // 416: lload 6
      // 418: invokedynamic ä (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41d: aload 0
      // 41e: aload 4
      // 420: lload 10
      // 422: bipush 1
      // 423: bipush 3
      // 424: anewarray 4
      // 427: dup_x1
      // 428: swap
      // 429: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 42c: bipush 2
      // 42d: swap
      // 42e: aastore
      // 42f: dup_x2
      // 430: dup_x2
      // 431: pop
      // 432: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 435: bipush 1
      // 436: swap
      // 437: aastore
      // 438: dup_x1
      // 439: swap
      // 43a: bipush 0
      // 43b: swap
      // 43c: aastore
      // 43d: ldc2_w -3870866014921306427
      // 440: lload 6
      // 442: invokedynamic ä (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 447: invokestatic java/lang/Double.compare (DD)I
      // 44a: istore 17
      // 44c: iload 1
      // 44d: ifle 49c
      // 450: iload 17
      // 452: aload 16
      // 454: ifnonnull 49a
      // 457: dup
      // 458: istore 20
      // 45a: ifeq 47b
      // 45d: iload 20
      // 45f: sipush 24946
      // 462: ldc2_w 2464424292189558345
      // 465: lload 6
      // 467: lxor
      // 468: lconst_1
      // 469: lload 2
      // 46a: lcmp
      // 46b: ifgt 54e
      // 46e: invokedynamic n (IJ)I bsm=a/aU.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 473: ixor
      // 474: istore 21
      // 476: aload 16
      // 478: ifnull 540
      // 47b: iload 20
      // 47d: sipush 7074
      // 480: ldc2_w 1016637111137807515
      // 483: lload 6
      // 485: lxor
      // 486: invokedynamic n (IJ)I bsm=a/aU.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48b: ixor
      // 48c: goto 49a
      // 48f: ldc2_w -3864281382198242133
      // 492: lload 6
      // 494: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 499: athrow
      // 49a: istore 21
      // 49c: aload 16
      // 49e: ifnull 540
      // 4a1: iload 17
      // 4a3: ireturn
      // 4a4: aload 5
      // 4a6: ldc2_w -3864663969582521291
      // 4a9: lload 6
      // 4ab: invokedynamic ä (Ljava/lang/Object;JJ)I bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b0: lconst_0
      // 4b1: lload 2
      // 4b2: lcmp
      // 4b3: ifgt 4ce
      // 4b6: aload 4
      // 4b8: ldc2_w -3864663969582521291
      // 4bb: lload 6
      // 4bd: invokedynamic ä (Ljava/lang/Object;JJ)I bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c2: invokestatic java/lang/Integer.compare (II)I
      // 4c5: aload 16
      // 4c7: ifnonnull 4e5
      // 4ca: istore 17
      // 4cc: iload 17
      // 4ce: iload 1
      // 4cf: ifle 4d7
      // 4d2: ifeq 4e8
      // 4d5: iload 17
      // 4d7: goto 4e5
      // 4da: ldc2_w -3864281382198242133
      // 4dd: lload 6
      // 4df: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e4: athrow
      // 4e5: goto 53f
      // 4e8: aload 0
      // 4e9: aload 5
      // 4eb: lload 10
      // 4ed: bipush 0
      // 4ee: bipush 3
      // 4ef: anewarray 4
      // 4f2: dup_x1
      // 4f3: swap
      // 4f4: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 4f7: bipush 2
      // 4f8: swap
      // 4f9: aastore
      // 4fa: dup_x2
      // 4fb: dup_x2
      // 4fc: pop
      // 4fd: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 500: bipush 1
      // 501: swap
      // 502: aastore
      // 503: dup_x1
      // 504: swap
      // 505: bipush 0
      // 506: swap
      // 507: aastore
      // 508: ldc2_w -3870866014921306427
      // 50b: lload 6
      // 50d: invokedynamic ä (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 512: aload 0
      // 513: aload 4
      // 515: lload 10
      // 517: bipush 0
      // 518: bipush 3
      // 519: anewarray 4
      // 51c: dup_x1
      // 51d: swap
      // 51e: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 521: bipush 2
      // 522: swap
      // 523: aastore
      // 524: dup_x2
      // 525: dup_x2
      // 526: pop
      // 527: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 52a: bipush 1
      // 52b: swap
      // 52c: aastore
      // 52d: dup_x1
      // 52e: swap
      // 52f: bipush 0
      // 530: swap
      // 531: aastore
      // 532: ldc2_w -3870866014921306427
      // 535: lload 6
      // 537: invokedynamic ä (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 53c: invokestatic java/lang/Double.compare (DD)I
      // 53f: ireturn
      // 540: iload 21
      // 542: iload 20
      // 544: ixor
      // 545: sipush 7074
      // 548: ldc2_w 1016637111137807515
      // 54b: lload 6
      // 54d: lxor
      // 54e: invokedynamic n (IJ)I bsm=a/aU.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 553: ixor
      // 554: tableswitch 40 0 5 -176 -464 -478 -179 -654 -668
      // 57c: aconst_null
      // 57d: athrow
      // try (35 -> 58): 59 a/Pl
      // try (66 -> 89): 90 a/Pl
      // try (101 -> 105): 106 a/Pl
      // try (103 -> 112): 112 a/Pl
      // try (162 -> 168): 168 a/Pl
      // try (222 -> 225): 226 a/Pl
      // try (284 -> 287): 288 a/Pl
      // try (304 -> 313): 314 a/Pl
      // try (321 -> 325): 325 a/Pl
      // try (381 -> 389): 390 a/Pl
      // try (400 -> 404): 404 a/Pl
      // try (442 -> 446): 446 a/Pl
      // try (526 -> 535): 536 a/Pl
      // try (561 -> 566): 567 a/Pl
   }

   private boolean z(Object[] var1) {
      Pg var4 = (Pg)var1[1];
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      long var5 = var2 ^ 63585605176456L;
      return b<"ä">(
         b<"ô">(new Object[]{var4, var5}, 5586450155437906463L, var2),
         b<"ä">(b<"v">(5585967490069439996L, var2), 5591935324751528895L, var2),
         y,
         5591554448608009567L,
         var2
      );
   }

   private boolean x(Object[] var1) {
      long var3 = (Long)var1[1];
      Pg var2 = (Pg)var1[0];
      var3 = a ^ var3;
      long var5 = var3 ^ 13946139485043L;
      return b<"ä">(
         b<"ô">(new Object[]{var2, var5}, 2484926699315475940L, var3),
         b<"ä">(b<"v">(2485532542202038791L, var3), 2477471239524740164L, var3),
         y,
         2484820509661981955L,
         var3
      );
   }

   private double G(Object[] param1) {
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
      // 0a: istore 5
      // 0c: dup
      // 0d: bipush 1
      // 0e: aaload
      // 0f: checkcast java/lang/Long
      // 12: invokevirtual java/lang/Long.longValue ()J
      // 15: lstore 3
      // 16: dup
      // 17: bipush 0
      // 18: aaload
      // 19: checkcast a/Pg
      // 1c: astore 2
      // 1d: pop
      // 1e: getstatic a/aU.a J
      // 21: lload 3
      // 22: lxor
      // 23: lstore 3
      // 24: lload 3
      // 25: dup2
      // 26: ldc2_w 30964098764356
      // 29: lxor
      // 2a: lstore 6
      // 2c: pop2
      // 2d: ldc2_w 1103413436312766841
      // 30: lload 3
      // 31: invokedynamic ô (JJ)Ljava/lang/String; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36: aload 2
      // 37: lload 6
      // 39: bipush 2
      // 3a: anewarray 4
      // 3d: dup_x2
      // 3e: dup_x2
      // 3f: pop
      // 40: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 43: bipush 1
      // 44: swap
      // 45: aastore
      // 46: dup_x1
      // 47: swap
      // 48: bipush 0
      // 49: swap
      // 4a: aastore
      // 4b: ldc2_w 1102022004606638291
      // 4e: lload 3
      // 4f: invokedynamic ô (Ljava/lang/Object;JJ)La/i9; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54: ldc2_w 1101537116854904624
      // 57: lload 3
      // 58: invokedynamic v (JJ)La/mx; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5d: ldc2_w 1105262559586763123
      // 60: lload 3
      // 61: invokedynamic ä (Ljava/lang/Object;JJ)La/CE2; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 66: getstatic a/aU.y La/wX;
      // 69: ldc2_w 1101365343648054977
      // 6c: lload 3
      // 6d: invokedynamic ä (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)F bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 72: f2d
      // 73: dstore 9
      // 75: astore 8
      // 77: iload 5
      // 79: aload 8
      // 7b: ifnonnull b3
      // 7e: ifeq f2
      // 81: goto 8e
      // 84: ldc2_w 1104897850507710881
      // 87: lload 3
      // 88: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8d: athrow
      // 8e: dload 9
      // 90: aload 8
      // 92: ifnonnull f8
      // 95: goto a2
      // 98: ldc2_w 1104897850507710881
      // 9b: lload 3
      // 9c: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a1: athrow
      // a2: ldc2_w 0.8
      // a5: dcmpl
      // a6: goto b3
      // a9: ldc2_w 1104897850507710881
      // ac: lload 3
      // ad: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b2: athrow
      // b3: iflt f2
      // b6: dload 9
      // b8: aload 8
      // ba: ifnonnull f8
      // bd: goto ca
      // c0: ldc2_w 1104897850507710881
      // c3: lload 3
      // c4: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c9: athrow
      // ca: ldc2_w 2.0
      // cd: lconst_0
      // ce: lload 3
      // cf: lcmp
      // d0: ifgt f7
      // d3: dcmpg
      // d4: ifgt f2
      // d7: goto e4
      // da: ldc2_w 1104897850507710881
      // dd: lload 3
      // de: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e3: athrow
      // e4: dconst_0
      // e5: goto fb
      // e8: ldc2_w 1104897850507710881
      // eb: lload 3
      // ec: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // f1: athrow
      // f2: ldc2_w 1.7
      // f5: dload 9
      // f7: dsub
      // f8: invokestatic java/lang/Math.abs (D)D
      // fb: dreturn
      // try (64 -> 68): 69 a/Pl
      // try (67 -> 76): 77 a/Pl
      // try (73 -> 83): 84 a/Pl
      // try (88 -> 92): 93 a/Pl
      // try (89 -> 104): 105 a/Pl
      // try (97 -> 111): 111 a/Pl
   }

   private int Y(Object[] param1) {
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
      // 0b: dup
      // 0c: bipush 1
      // 0d: aaload
      // 0e: checkcast a/Pg
      // 11: astore 4
      // 13: pop
      // 14: getstatic a/aU.a J
      // 17: lload 2
      // 18: lxor
      // 19: lstore 2
      // 1a: lload 2
      // 1b: dup2
      // 1c: ldc2_w 114987378370152
      // 1f: lxor
      // 20: lstore 5
      // 22: pop2
      // 23: ldc2_w -4195246769899699218
      // 26: lload 2
      // 27: invokedynamic ô (JJ)Ljava/lang/String; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c: astore 7
      // 2e: aload 0
      // 2f: aload 4
      // 31: lload 5
      // 33: bipush 2
      // 34: anewarray 4
      // 37: dup_x2
      // 38: dup_x2
      // 39: pop
      // 3a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3d: bipush 1
      // 3e: swap
      // 3f: aastore
      // 40: dup_x1
      // 41: swap
      // 42: bipush 0
      // 43: swap
      // 44: aastore
      // 45: ldc2_w -4196040920864157136
      // 48: lload 2
      // 49: invokedynamic ä (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e: aload 7
      // 50: ifnonnull 7b
      // 53: ifeq 7e
      // 56: goto 63
      // 59: ldc2_w -4196788211696264394
      // 5c: lload 2
      // 5d: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 62: athrow
      // 63: aload 4
      // 65: ldc2_w -4197170901047874648
      // 68: lload 2
      // 69: invokedynamic ä (Ljava/lang/Object;JJ)I bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6e: goto 7b
      // 71: ldc2_w -4196788211696264394
      // 74: lload 2
      // 75: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/aU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7a: athrow
      // 7b: goto 7f
      // 7e: bipush 0
      // 7f: ireturn
      // try (27 -> 50): 51 a/Pl
      // try (49 -> 59): 60 a/Pl
   }

   private Pg b(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      return b<"ä">(
         b<"ä">(b<"ä">(b<"v">(5566868337730397496L, var2), 5567230743282999630L, var2), 5575168155951911667L, var2),
         b<"ä">(b<"ä">(b<"ä">(b<"v">(5566868337730397496L, var2), 5567230743282999630L, var2), 5575168155951911667L, var2), 5566519942793573161L, var2),
         5566799250501559002L,
         var2
      );
   }

   private static i9 b(Object[] var0) {
      long var2 = (Long)var0[1];
      var2 = a ^ var2;
      return b<"ä">(
         b<"ä">(b<"ô">(806326131471738403L, var2), 805441005117771831L, var2),
         b<"ä">(b<"ä">(b<"ô">(806326131471738403L, var2), 804364819501861341L, var2), b<"ä">((Pg)var0[0], 805591758771135376L, var2), 805750828930678796L, var2),
         806655582325006345L,
         var2
      );
   }

   static {
      long var11 = a ^ 107291430473993L;
      b();
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var6 = new long[7];
      int var3 = 0;
      String var4 = "Öî'JRÚE-·8\u001a¨ \u000boòéJvD\u0099OLE¨\u0016r\u001f\bb7\u009cÌw;u8Hh÷";
      int var5 = "Öî'JRÚE-·8\u001a¨ \u000boòéJvD\u0099OLE¨\u0016r\u001f\bb7\u009cÌw;u8Hh÷".length();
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
                     c = var6;
                     d = new ConcurrentHashMap();
                     y = b<"v">(6567295275829359543L, var11);
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var21;
                  if (var2 < var5) {
                     continue label23;
                  }

                  var4 = "\tÓA6ôý9\u0095\u007f6\u0019¦ÅM²i";
                  var5 = "\tÓA6ôý9\u0095\u007f6\u0019¦ÅM²i".length();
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 32118;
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
      long var5 = c[var3];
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
         throw new RuntimeException("a/aU", var15);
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
         throw new RuntimeException("a/aU" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 55;
         case 1 -> 61;
         case 2 -> 4;
         case 3 -> 45;
         case 4 -> 38;
         case 5 -> 54;
         case 6 -> 47;
         case 7 -> 16;
         case 8 -> 17;
         case 9 -> 13;
         case 10 -> 43;
         case 11 -> 59;
         case 12 -> 10;
         case 13 -> 46;
         case 14 -> 60;
         case 15 -> 40;
         case 16 -> 58;
         case 17 -> 27;
         case 18 -> 37;
         case 19 -> 1;
         case 20 -> 3;
         case 21 -> 52;
         case 22 -> 26;
         case 23 -> 29;
         case 24 -> 19;
         case 25 -> 33;
         case 26 -> 51;
         case 27 -> 12;
         case 28 -> 31;
         case 29 -> 35;
         case 30 -> 34;
         case 31 -> 28;
         case 32 -> 49;
         case 33 -> 8;
         case 34 -> 25;
         case 35 -> 48;
         case 36 -> 62;
         case 37 -> 7;
         case 38 -> 11;
         case 39 -> 15;
         case 40 -> 56;
         case 41 -> 22;
         case 42 -> 9;
         case 43 -> 39;
         case 44 -> 63;
         case 45 -> 30;
         case 46 -> 53;
         case 47 -> 6;
         case 48 -> 20;
         case 49 -> 21;
         case 50 -> 0;
         case 51 -> 36;
         case 52 -> 24;
         case 53 -> 41;
         case 54 -> 44;
         case 55 -> 18;
         case 56 -> 5;
         case 57 -> 57;
         case 58 -> 23;
         case 59 -> 50;
         case 60 -> 32;
         case 61 -> 14;
         case 62 -> 2;
         default -> 42;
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
      f[0] = "\u000bTT\u001c";
      f[1] = "f7y\u0011";
      f[2] = "4\u0017\tuH";
      f[3] = "'%\f^";
      f[4] = "s2rybf\u0006\u0012yvs)g\u001cr}ws\u0013";
      f[5] = "KI\u000e\u0004";
      f[6] = "=@\u0012a";
      f[7] = "h'\u001f\u0002";
      f[8] = boolean.class;
      g[8] = "java/lang/Boolean";
      f[9] = "1\fAF";
      f[10] = "+R)D\u0000";
      f[11] = "\u0019GT%\u001eC\u0012HEjyA\u0007CE!B";
      f[12] = "q}2\u0007N\u000b\u0004]9\b_DeS2\u0003[\u001e\u0011";
      f[13] = "lroq";
      f[14] = "R \f\r";
      f[15] = "l\u0006UV";
      f[16] = "\b\u000b\u0015";
      f[17] = "\fm\"i^y\u0007b3&#a\u0014e:o";
      f[18] = "=huy";
      f[19] = "xJ\u0007.";
      f[20] = int.class;
      g[20] = "java/lang/Integer";
      f[21] = "5z4^";
      f[22] = ".\u0004[\u001f\r";
      f[23] = "\u0012N!)\u001e";
      f[24] = float.class;
      g[24] = "java/lang/Float";
      f[25] = ",ovH";
      f[26] = "\t6U)h";
      f[27] = "Uq7]-";
      f[28] = "-w1H\u0014\u0010XW:G\u0005_9Y1L\u0001\u0005M";
      f[29] = ",K}\u00033?Ykv\f\"p8e}\u0007&*L";
      f[30] = "\u0005b/(yDpB$'h\u000b\u0011L/,lQe";
      f[31] = double.class;
      g[31] = "java/lang/Double";
      f[32] = "QH)\u0010\u001aD$h\"\u001f\u000b\u000bEf)\u0014\u000fQ1";
      f[33] = "\u001a_Hy\u0013\u0001o\u007fCv\u0002N\u000eqH}\u0006\u0014z";
      f[34] = "\tr\u0004QtC|R\u000f^e\f\u001d\\\u0004UaVi";
      f[35] = "$!_#";
      f[36] = "\u0005\u001f\u0005\u0004\u0004\\p?\u000e\u000b\u0015\u0013\u00111\u0005\u0000\u0011Ie";
      f[37] = "zs(M";
      f[38] = "N\t''";
      f[39] = "Y$3P";
      f[40] = "MxS+3wFwBdRyM|F>";
      f[41] = "C]\u001ei!#U\n\u0014jJt$[WgwnA\u0007\u001ebz\u001f";
      f[42] = "Q#\u0003z`\f\u0006,\u001d0\u000b0kx\t.zOT?\u0003,ap";
      f[43] = "\u000ez\u0012cRN\rl\u00103mk57\u0015j\u0017\r\u000bm\u0012c\b1\t{\r2\u0011IIa\u001dwm\fEzM5\\\\\u000fg\n\n";
      f[44] = "Q[\u0015\u0014,3O\u0012S@P%+\u0010_Qn&B\u000e\u0016\u0017:";
      f[45] = "m\u001d\u0001u$|:\u0012\u001f?OiWD\u001e?r?f\u0014T\"5\u0000";
      f[46] = "!82A\t\\v7,\u000bbJ\u001b$9\u0014\u001f[{`4G\u0002 *8a\u0002\u0002L!=:\u001bb";
      f[47] = "\u0019?)\u0019\u0018\u000fN07Ss<##\"L\u000e\bCg/\u001f\u0013sFc!P\u0010\u000bC 7Ps";
      f[48] = "(2f1WT4rn5>LFm m\u0004\u001c8xwfR,&8r+F\u0013(9&1>";
      f[49] = "\u0005\u0010k\u0011\u0001%R\u001fu[j\u0018?\u001d{\u0010\u0017!QHjK\u0012Y\u0002\u0004u\u0017UhRNhPj";
      f[50] = "&.\u0004}\u001c\u0000!;\n`! K3\u0016`^[-4\u0003nCf";
      f[51] = "Hvs8'+\u00161k&\u0017\u0005qv~\u007ft1\u000byp&fO";
      f[52] = "\u0016R?\u0018\u0011,A]!Rz:,N4M\u0007+L\n9\u001e\u001aP\u0017G2JE/\u0014Q0\u001az";
      f[53] = "\u0018}\u0013#:9Ar\u0018+^\\qq\t8c;@!C%$\u0004";
      f[54] = ">]i(\u0003<kL2-{\"WK,o\u0006*9\u001e=4\u0003";
      f[55] = "T, \u0010)WHl(\u0014@q:sfLz\u001fDf1G,/\u0001m8\u001e\u007fP\u0002{:N@";
      f[56] = "fM*R'Z;\u001c'KU\b\n\u0013r\u000e-\u0003f\u0018wU4c7Rg\u000fjRg\u0018zHU";
      f[57] = "e\u00057\fY8b\b%\na0Z\t~X\\-?U7]Q\\";
      f[58] = "le\u000bsR ;j\u001599,Vy\u0000&D'6=\ruY\\kq\u0015u\u0006m;;\b29";
      f[59] = "\u000bS 2Vr\bE\"biJ0\u001e';\u00131\u000eD 2\f\r\fR?c\u0015uLH/&im\nL?#Vc\u000b\u0018%[";
      f[60] = "#<0,\u007fh$1\"*Gw\u001c0yxz}yl0}w\f-9~l'`&<%uG";
      f[61] = "B\u0007LH\n*\u0017D\u0011(\u007fQ\u0015DES\u000b5K\u0003]M";
      f[62] = "\u0001MHI{[VBV\u0003\u0010U;QC\u001cm\\[\u0015NOp'\u0006YVO/\u0016V\u0013K\b\u0010";
      f[63] = "\b\u0014~K\u0015<_\u001b`\u0001~\u00032\bu\u001e\u0003;RLxM\u001e@\r\u0015~\u0001A\u007fJ\u001f|\u001a~";
      f[64] = "B\u000f\u0005C`\u001e\u0015\u0000\u001b\t\u000b\u001axZ\u000eDs\u0002\u0014Q\u000b\u001fjbD\u000e\n\u00027\\\u001e\t\u0003\u001d\u000b\u001a\n\u001a\u0005\u00011[\tP\u0015x6\u0012\tVUIfX\u0014\u0011j";
      f[65] = "\f}6?\u0016V\u000fk4o)I7016S\u0015\tj6?L)\u000b|)nUQKf9+)QE};/\u0013\u0010F7+VS\u0018L2(?MQ\nfTkYX\n3e;\u0013EM\f";
      f[66] = "(D\u0002gShv\u0003\u001aycn\u0011C\u001aa\rn+\u0013\t$\u000e\f";
      f[67] = "\u001fL&\u007fec\u0010B\u007fm\u001b{!\u0014{n#!E\u0013v|%\u0019";
      f[68] = "\u000fc\u0000T\u0012\u0002\u0013#\bP{\u0011a<F\bAJ\u001f)\u0011\u0003\u0017z\u0001i\u0014N\u0003E\u000fh@T{";
      f[69] = "d/\u001a,\u001fOk!C>aMZ!Yu\u001cM4tH.\u00195k,\u001a7\u0001Y`)A.a";
      f[70] = "ZQXu\u0015\u001b]DVh(\u00027O\npO\u0014OSJxK}";
      f[71] = "\u0003\u0002^/-\u0006\b\u0007\u00056M\u00112\u000bY;p\u001bWW\u0010>}j";
      f[72] = "\u000e/)A~\u0015\u0005*rX\u001e ?*z\u0002d\u0013PzvR#y";
      f[73] = "{\u001fi\u0012d\fkPl\u001f\u0019v\u001a\u0001p\u001awL'\u0011?\u001fz";
      f[74] = "~Ja9 DrP\"p\u0018_\u001eWrrbHq\u0007~\"%\"q\n&s(\\d]-%\u0018";
      f[75] = "\rImPy)\u0002G4B\u0007\u001e3\u001f5\u000f\u007f3_\u00140TfS";
      f[76] = "P\u0004\u0015\\RnS\u0012\u0017\fmskI\u0012U\u0017-U\u0013\u0015\\\b\u0011W\u0005\n\r\u0011i\u0017\u001f\u001aHm,\u001b\u0004J\n\\|Q\u0019\r5";
      f[77] = "`\u0005`I_\u00127\n~\u00034\u0007Z\r7JH\u0007'\u00064\u0002Vn6Y7\u000e]\u0013=Z\u007f\u00104";
      f[78] = "0L@kWz;I\u001br7o\u0001\u0019\u0018/Ovm\u0012\u001dtV";
      f[79] = "Qy\u001b<]8\f(\u0016%/A=\u007f\u00166Ee\u0000&\u0019=M\u0001";
      f[80] = "2/fto\u0016.onp\u0006>\\p (<^\"ew#jn=`z}{S-/\u007fp\u0006S,n!,7\u0003fsf\u0013";
      f[81] = "\u0019\u001d\u001b;F\u0013\tR\u001e6;J b\u001c*]@\u0005_\feXM";
      f[82] = "7nBB\u0006?`a\\\bm\u0012\rrI\u0017\u00108m6DD\rC`1AD\u001c&<xDIm";
      f[83] = "t_\n~Y,4E\u001a;%9H\u0013\u0007;\u001d(0S\u001d+X";
      f[84] = "\u00114W\\Gv\u000fh\u000b_=\u0001h6P\u000e\u0007\u007f\u0016#\u0007\u0005Q";
      f[85] = "&A$\u0012fT)O}\u0000\u0018U\u0018\u0017|M`Nt\u001cy\u0016y.";
      f[86] = "0nf}Y&7{h`d\t]~x~\u0014x;rb=]@";
      f[87] = "-@S?\u0015\\zOMu~e\u0017\\Xj\u0003[w\u0018U9\u001e *TM9A\u0011z\u001eP~~";
      f[88] = "eWa?3Pl\tp?\n}\u000f\rk/5@t]\u007f\u007fu=";
      f[89] = "2k\u0007\u0007^\u001a.+\u000f\u00037\u000f\\4A[\rR\"!\u0016P[b<a\u0013\u001dO]2`G\u00077";
      f[90] = "l/)\u007fDp9>rz<\u007f\u00059l8Afkl}cD";
      f[91] = "|<oUXJ+3q\u001f3|F d\u0000NM&diSS6{(qS\f\u0007+bl\u00143";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, aU.class.getClassLoader());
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
            var12 = b(2844112489178698L, 0L);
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
            var23 = b(2844112489178698L, 0L);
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
            var23 = b(2844112489178698L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'l' && var8 != 'M' && var8 != 'v' && var8 != 'B') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 228) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 244) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'l') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'M') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'v') {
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
         throw new RuntimeException("a/aU" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
