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

public class rI {
   private static boolean V;
   private static final long a = odd.hk(MethodHandles.lookup().lookupClass());
   private static final long[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[77];
   private static final String[] f = new String[77];

   public static tS X(mz var0) {
      long var1 = a ^ 76311977741432L;
      float var3 = b<"p">(
         b<"ù">(b<"p">(var0, 965221994034105866L, var1), 971930321878970771L, var1)
            - b<"ù">(b<"ù">(b<"Ñ">(968542976467109651L, var1), 970791244479806540L, var1), 971087410972355651L, var1),
         970714631308807491L,
         var1
      );
      return b<"p">(var3, 972007972793406175L, var1);
   }

   public static tS o(float param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/rI.a J
      // 003: ldc2_w 58058716221536
      // 006: lxor
      // 007: lstore 1
      // 008: ldc2_w 5864870456615155861
      // 00b: lload 1
      // 00c: invokedynamic p (JJ)Z bsm=a/rI.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: istore 3
      // 012: fload 0
      // 013: ldc -90.0
      // 015: iload 3
      // 016: ifeq 03a
      // 019: fcmpl
      // 01a: ifle 053
      // 01d: goto 02a
      // 020: ldc2_w 5865464768429075611
      // 023: lload 1
      // 024: invokedynamic p (Ljava/lang/Object;JJ)La/Pl; bsm=a/rI.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 029: athrow
      // 02a: fload 0
      // 02b: ldc 90.0
      // 02d: goto 03a
      // 030: ldc2_w 5865464768429075611
      // 033: lload 1
      // 034: invokedynamic p (Ljava/lang/Object;JJ)La/Pl; bsm=a/rI.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 039: athrow
      // 03a: fcmpg
      // 03b: iload 3
      // 03c: ifeq 050
      // 03f: ifge 053
      // 042: goto 04f
      // 045: ldc2_w 5865464768429075611
      // 048: lload 1
      // 049: invokedynamic p (Ljava/lang/Object;JJ)La/Pl; bsm=a/rI.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04e: athrow
      // 04f: bipush 1
      // 050: goto 054
      // 053: bipush 0
      // 054: istore 4
      // 056: fload 0
      // 057: ldc -90.0
      // 059: fcmpg
      // 05a: iload 3
      // 05b: ifeq 094
      // 05e: iflt 093
      // 061: goto 06e
      // 064: ldc2_w 5865464768429075611
      // 067: lload 1
      // 068: invokedynamic p (Ljava/lang/Object;JJ)La/Pl; bsm=a/rI.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06d: athrow
      // 06e: fload 0
      // 06f: ldc 90.0
      // 071: fcmpl
      // 072: iload 3
      // 073: ifeq 094
      // 076: goto 083
      // 079: ldc2_w 5865464768429075611
      // 07c: lload 1
      // 07d: invokedynamic p (Ljava/lang/Object;JJ)La/Pl; bsm=a/rI.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 082: athrow
      // 083: ifle 097
      // 086: goto 093
      // 089: ldc2_w 5865464768429075611
      // 08c: lload 1
      // 08d: invokedynamic p (Ljava/lang/Object;JJ)La/Pl; bsm=a/rI.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 092: athrow
      // 093: bipush 1
      // 094: goto 098
      // 097: bipush 0
      // 098: istore 5
      // 09a: fload 0
      // 09b: fconst_0
      // 09c: iload 3
      // 09d: ifeq 0c1
      // 0a0: fcmpl
      // 0a1: ifle 0da
      // 0a4: goto 0b1
      // 0a7: ldc2_w 5865464768429075611
      // 0aa: lload 1
      // 0ab: invokedynamic p (Ljava/lang/Object;JJ)La/Pl; bsm=a/rI.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b0: athrow
      // 0b1: fload 0
      // 0b2: ldc 180.0
      // 0b4: goto 0c1
      // 0b7: ldc2_w 5865464768429075611
      // 0ba: lload 1
      // 0bb: invokedynamic p (Ljava/lang/Object;JJ)La/Pl; bsm=a/rI.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c0: athrow
      // 0c1: fcmpg
      // 0c2: iload 3
      // 0c3: ifeq 0d7
      // 0c6: ifge 0da
      // 0c9: goto 0d6
      // 0cc: ldc2_w 5865464768429075611
      // 0cf: lload 1
      // 0d0: invokedynamic p (Ljava/lang/Object;JJ)La/Pl; bsm=a/rI.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d5: athrow
      // 0d6: bipush 1
      // 0d7: goto 0db
      // 0da: bipush 0
      // 0db: istore 6
      // 0dd: fload 0
      // 0de: iload 3
      // 0df: ifeq 103
      // 0e2: ldc -180.0
      // 0e4: fcmpl
      // 0e5: ifle 11d
      // 0e8: goto 0f5
      // 0eb: ldc2_w 5865464768429075611
      // 0ee: lload 1
      // 0ef: invokedynamic p (Ljava/lang/Object;JJ)La/Pl; bsm=a/rI.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f4: athrow
      // 0f5: fload 0
      // 0f6: goto 103
      // 0f9: ldc2_w 5865464768429075611
      // 0fc: lload 1
      // 0fd: invokedynamic p (Ljava/lang/Object;JJ)La/Pl; bsm=a/rI.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 102: athrow
      // 103: fconst_0
      // 104: fcmpg
      // 105: iload 3
      // 106: ifeq 11a
      // 109: ifge 11d
      // 10c: goto 119
      // 10f: ldc2_w 5865464768429075611
      // 112: lload 1
      // 113: invokedynamic p (Ljava/lang/Object;JJ)La/Pl; bsm=a/rI.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 118: athrow
      // 119: bipush 1
      // 11a: goto 11e
      // 11d: bipush 0
      // 11e: istore 7
      // 120: new a/tS
      // 123: dup
      // 124: iload 4
      // 126: iload 5
      // 128: iload 7
      // 12a: iload 6
      // 12c: invokespecial a/tS.<init> (ZZZZ)V
      // 12f: iload 3
      // 130: ifne 164
      // 133: ldc2_w 5865304495436125637
      // 136: lload 1
      // 137: invokedynamic p (JJ)Z bsm=a/rI.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13c: ifeq 15a
      // 13f: goto 14c
      // 142: ldc2_w 5865464768429075611
      // 145: lload 1
      // 146: invokedynamic p (Ljava/lang/Object;JJ)La/Pl; bsm=a/rI.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14b: athrow
      // 14c: bipush 0
      // 14d: goto 15b
      // 150: ldc2_w 5865464768429075611
      // 153: lload 1
      // 154: invokedynamic p (Ljava/lang/Object;JJ)La/Pl; bsm=a/rI.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 159: athrow
      // 15a: bipush 1
      // 15b: ldc2_w 5865649842318586491
      // 15e: lload 1
      // 15f: invokedynamic p (ZJJ)V bsm=a/rI.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 164: areturn
      // try (8 -> 14): 15 a/Pl
      // try (12 -> 21): 22 a/Pl
      // try (26 -> 30): 31 a/Pl
      // try (39 -> 45): 46 a/Pl
      // try (44 -> 55): 56 a/Pl
      // try (50 -> 61): 62 a/Pl
      // try (70 -> 76): 77 a/Pl
      // try (74 -> 83): 84 a/Pl
      // try (88 -> 92): 93 a/Pl
      // try (101 -> 107): 108 a/Pl
      // try (104 -> 113): 114 a/Pl
      // try (118 -> 123): 124 a/Pl
      // try (132 -> 145): 146 a/Pl
      // try (141 -> 152): 152 a/Pl
   }

   public static boolean r(tS var0, double var1) {
      long var3 = a ^ 121431349243763L;
      long var5 = var3 ^ 28786709391217L;
      Object[] var10005 = new Object[]{
         null, null, b<"ù">(b<"ù">(b<"Ñ">(-1262169376518740968L, var3), -1264426923799617721L, var3), -1266423641586874488L, var3), var5
      };
      var10005[1] = var1;
      var10005[0] = var0;
      return b<"p">(var10005, -1265795044500750774L, var3);
   }

   public static boolean Q(tS param0, double param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/rI.a J
      // 003: ldc2_w 82379517926154
      // 006: lxor
      // 007: lstore 3
      // 008: lload 3
      // 009: dup2
      // 00a: ldc2_w 31801142814987
      // 00d: lxor
      // 00e: lstore 5
      // 010: pop2
      // 011: aload 0
      // 012: ldc2_w 6489547473572250473
      // 015: lload 3
      // 016: invokedynamic ù (Ljava/lang/Object;JJ)Z bsm=a/rI.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01b: aload 0
      // 01c: ldc2_w 6489065672761063629
      // 01f: lload 3
      // 020: invokedynamic ù (Ljava/lang/Object;JJ)Z bsm=a/rI.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 025: ixor
      // 026: istore 8
      // 028: ldc2_w 6488878449456237283
      // 02b: lload 3
      // 02c: invokedynamic p (JJ)Z bsm=a/rI.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 031: aload 0
      // 032: ldc2_w 6491404728861824655
      // 035: lload 3
      // 036: invokedynamic ù (Ljava/lang/Object;JJ)Z bsm=a/rI.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03b: aload 0
      // 03c: ldc2_w 6490823951696350331
      // 03f: lload 3
      // 040: invokedynamic ù (Ljava/lang/Object;JJ)Z bsm=a/rI.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 045: ixor
      // 046: istore 9
      // 048: istore 7
      // 04a: iload 8
      // 04c: iload 7
      // 04e: ifne 086
      // 051: ifeq 085
      // 054: goto 061
      // 057: ldc2_w 6488612844408907761
      // 05a: lload 3
      // 05b: invokedynamic p (Ljava/lang/Object;JJ)La/Pl; bsm=a/rI.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 060: athrow
      // 061: iload 9
      // 063: iload 7
      // 065: ifne 086
      // 068: goto 075
      // 06b: ldc2_w 6488612844408907761
      // 06e: lload 3
      // 06f: invokedynamic p (Ljava/lang/Object;JJ)La/Pl; bsm=a/rI.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 074: athrow
      // 075: ifne 087
      // 078: goto 085
      // 07b: ldc2_w 6488612844408907761
      // 07e: lload 3
      // 07f: invokedynamic p (Ljava/lang/Object;JJ)La/Pl; bsm=a/rI.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 084: athrow
      // 085: bipush 1
      // 086: ireturn
      // 087: new a/tS
      // 08a: dup
      // 08b: aload 0
      // 08c: ldc2_w 6489547473572250473
      // 08f: lload 3
      // 090: invokedynamic ù (Ljava/lang/Object;JJ)Z bsm=a/rI.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 095: aload 0
      // 096: ldc2_w 6489065672761063629
      // 099: lload 3
      // 09a: invokedynamic ù (Ljava/lang/Object;JJ)Z bsm=a/rI.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09f: bipush 0
      // 0a0: bipush 0
      // 0a1: invokespecial a/tS.<init> (ZZZZ)V
      // 0a4: astore 10
      // 0a6: new a/tS
      // 0a9: dup
      // 0aa: bipush 0
      // 0ab: bipush 0
      // 0ac: aload 0
      // 0ad: ldc2_w 6491404728861824655
      // 0b0: lload 3
      // 0b1: invokedynamic ù (Ljava/lang/Object;JJ)Z bsm=a/rI.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b6: aload 0
      // 0b7: ldc2_w 6490823951696350331
      // 0ba: lload 3
      // 0bb: invokedynamic ù (Ljava/lang/Object;JJ)Z bsm=a/rI.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c0: invokespecial a/tS.<init> (ZZZZ)V
      // 0c3: astore 11
      // 0c5: aload 10
      // 0c7: dload 1
      // 0c8: iload 7
      // 0ca: ifne 115
      // 0cd: lload 5
      // 0cf: dup2_x2
      // 0d0: pop2
      // 0d1: bipush 3
      // 0d2: anewarray 4
      // 0d5: dup_x2
      // 0d6: dup_x2
      // 0d7: pop
      // 0d8: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0db: bipush 2
      // 0dc: swap
      // 0dd: aastore
      // 0de: dup_x2
      // 0df: dup_x2
      // 0e0: pop
      // 0e1: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0e4: bipush 1
      // 0e5: swap
      // 0e6: aastore
      // 0e7: dup_x1
      // 0e8: swap
      // 0e9: bipush 0
      // 0ea: swap
      // 0eb: aastore
      // 0ec: ldc2_w 6487525380388320893
      // 0ef: lload 3
      // 0f0: invokedynamic p (Ljava/lang/Object;JJ)Z bsm=a/rI.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f5: ifeq 156
      // 0f8: goto 105
      // 0fb: ldc2_w 6488612844408907761
      // 0fe: lload 3
      // 0ff: invokedynamic p (Ljava/lang/Object;JJ)La/Pl; bsm=a/rI.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 104: athrow
      // 105: aload 11
      // 107: dload 1
      // 108: goto 115
      // 10b: ldc2_w 6488612844408907761
      // 10e: lload 3
      // 10f: invokedynamic p (Ljava/lang/Object;JJ)La/Pl; bsm=a/rI.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 114: athrow
      // 115: lload 5
      // 117: dup2_x2
      // 118: pop2
      // 119: bipush 3
      // 11a: anewarray 4
      // 11d: dup_x2
      // 11e: dup_x2
      // 11f: pop
      // 120: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 123: bipush 2
      // 124: swap
      // 125: aastore
      // 126: dup_x2
      // 127: dup_x2
      // 128: pop
      // 129: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 12c: bipush 1
      // 12d: swap
      // 12e: aastore
      // 12f: dup_x1
      // 130: swap
      // 131: bipush 0
      // 132: swap
      // 133: aastore
      // 134: ldc2_w 6487525380388320893
      // 137: lload 3
      // 138: invokedynamic p (Ljava/lang/Object;JJ)Z bsm=a/rI.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13d: iload 7
      // 13f: ifne 153
      // 142: ifeq 156
      // 145: goto 152
      // 148: ldc2_w 6488612844408907761
      // 14b: lload 3
      // 14c: invokedynamic p (Ljava/lang/Object;JJ)La/Pl; bsm=a/rI.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 151: athrow
      // 152: bipush 1
      // 153: goto 157
      // 156: bipush 0
      // 157: ireturn
      // try (34 -> 38): 39 a/Pl
      // try (37 -> 46): 47 a/Pl
      // try (43 -> 52): 53 a/Pl
      // try (87 -> 119): 120 a/Pl
      // try (91 -> 126): 127 a/Pl
      // try (131 -> 161): 162 a/Pl
   }

   private static boolean O(Object[] param0) {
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
      // 004: checkcast a/mz
      // 007: astore 6
      // 009: dup
      // 00a: bipush 1
      // 00b: aaload
      // 00c: checkcast java/lang/Double
      // 00f: invokevirtual java/lang/Double.doubleValue ()D
      // 012: dstore 3
      // 013: dup
      // 014: bipush 0
      // 015: aaload
      // 016: checkcast a/tS
      // 019: astore 5
      // 01b: dup
      // 01c: bipush 3
      // 01d: aaload
      // 01e: checkcast java/lang/Long
      // 021: invokevirtual java/lang/Long.longValue ()J
      // 024: lstore 1
      // 025: pop
      // 026: getstatic a/rI.a J
      // 029: lload 1
      // 02a: lxor
      // 02b: lstore 1
      // 02c: lload 1
      // 02d: dup2
      // 02e: ldc2_w 89853408923078
      // 031: lxor
      // 032: lstore 7
      // 034: pop2
      // 035: ldc2_w -4032676353733484040
      // 038: lload 1
      // 039: invokedynamic p (JJ)Z bsm=a/rI.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03e: new a/Cd
      // 041: dup
      // 042: aload 5
      // 044: ldc2_w -4032756272529780370
      // 047: lload 1
      // 048: invokedynamic ù (Ljava/lang/Object;JJ)Z bsm=a/rI.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04d: aload 5
      // 04f: ldc2_w -4032253993379550518
      // 052: lload 1
      // 053: invokedynamic ù (Ljava/lang/Object;JJ)Z bsm=a/rI.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 058: ldc2_w -4031105400119924926
      // 05b: lload 1
      // 05c: invokedynamic p (ZZJJ)F bsm=a/rI.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 061: aload 5
      // 063: ldc2_w -4030336050769099640
      // 066: lload 1
      // 067: invokedynamic ù (Ljava/lang/Object;JJ)Z bsm=a/rI.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06c: aload 5
      // 06e: ldc2_w -4029792044160786820
      // 071: lload 1
      // 072: invokedynamic ù (Ljava/lang/Object;JJ)Z bsm=a/rI.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 077: ldc2_w -4031105400119924926
      // 07a: lload 1
      // 07b: invokedynamic p (ZZJJ)F bsm=a/rI.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 080: invokespecial a/Cd.<init> (FF)V
      // 083: astore 10
      // 085: ldc2_w -4031496560792776211
      // 088: lload 1
      // 089: invokedynamic p (JJ)La/ia; bsm=a/rI.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08e: ldc2_w -4029678639687707656
      // 091: lload 1
      // 092: invokedynamic ù (Ljava/lang/Object;JJ)La/Np; bsm=a/rI.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 097: bipush 1
      // 098: ldc2_w -4033607071850216858
      // 09b: lload 1
      // 09c: invokedynamic Ñ (JJ)La/mx; bsm=a/rI.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a1: ldc2_w -4031361067293607623
      // 0a4: lload 1
      // 0a5: invokedynamic ù (Ljava/lang/Object;JJ)La/z1; bsm=a/rI.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0aa: aload 10
      // 0ac: invokedynamic test ()Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, a/rI.lambda$isCloseToEdge$0 (La/z1;)Z, (La/z1;)Z ]
      // 0b1: bipush 1
      // 0b2: ldc2_w -4030106830753099889
      // 0b5: lload 1
      // 0b6: invokedynamic ù (Ljava/lang/Object;ILjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;ZJJ)La/z1; bsm=a/rI.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bb: astore 11
      // 0bd: istore 9
      // 0bf: aload 11
      // 0c1: ldc2_w -4031756329681056083
      // 0c4: lload 1
      // 0c5: invokedynamic ù (Ljava/lang/Object;JJ)La/mz; bsm=a/rI.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ca: astore 12
      // 0cc: aload 6
      // 0ce: iload 9
      // 0d0: ifeq 121
      // 0d3: ldc2_w -4033607071850216858
      // 0d6: lload 1
      // 0d7: invokedynamic Ñ (JJ)La/mx; bsm=a/rI.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dc: ldc2_w -4031361067293607623
      // 0df: lload 1
      // 0e0: invokedynamic ù (Ljava/lang/Object;JJ)La/z1; bsm=a/rI.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e5: ldc2_w -4029980084677189130
      // 0e8: lload 1
      // 0e9: invokedynamic ù (Ljava/lang/Object;JJ)La/mz; bsm=a/rI.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ee: ldc2_w -4030869277630291333
      // 0f1: lload 1
      // 0f2: invokedynamic ù (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/rI.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f7: ifeq 11f
      // 0fa: goto 107
      // 0fd: ldc2_w -4032010831374109194
      // 100: lload 1
      // 101: invokedynamic p (Ljava/lang/Object;JJ)La/Pl; bsm=a/rI.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 106: athrow
      // 107: aload 11
      // 109: ldc2_w -4029980084677189130
      // 10c: lload 1
      // 10d: invokedynamic ù (Ljava/lang/Object;JJ)La/mz; bsm=a/rI.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 112: goto 141
      // 115: ldc2_w -4032010831374109194
      // 118: lload 1
      // 119: invokedynamic p (Ljava/lang/Object;JJ)La/Pl; bsm=a/rI.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11e: athrow
      // 11f: aload 6
      // 121: aload 12
      // 123: ldc2_w -4030507862202178717
      // 126: lload 1
      // 127: invokedynamic æ (Ljava/lang/Object;JJ)D bsm=a/rI.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12c: dconst_0
      // 12d: aload 12
      // 12f: ldc2_w -4032853205893588811
      // 132: lload 1
      // 133: invokedynamic æ (Ljava/lang/Object;JJ)D bsm=a/rI.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 138: ldc2_w -4031799231465755733
      // 13b: lload 1
      // 13c: invokedynamic ù (Ljava/lang/Object;DDDJJ)La/mz; bsm=a/rI.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 141: astore 13
      // 143: aload 12
      // 145: iload 9
      // 147: ifeq 19b
      // 14a: ldc2_w -4032449674186430456
      // 14d: lload 1
      // 14e: invokedynamic ù (Ljava/lang/Object;JJ)D bsm=a/rI.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 153: ldc2_w 9.0E-6
      // 156: dcmpl
      // 157: ifle 19e
      // 15a: goto 167
      // 15d: ldc2_w -4032010831374109194
      // 160: lload 1
      // 161: invokedynamic p (Ljava/lang/Object;JJ)La/Pl; bsm=a/rI.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 166: athrow
      // 167: new a/mz
      // 16a: dup
      // 16b: aload 12
      // 16d: ldc2_w -4030507862202178717
      // 170: lload 1
      // 171: invokedynamic æ (Ljava/lang/Object;JJ)D bsm=a/rI.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 176: dconst_0
      // 177: aload 12
      // 179: ldc2_w -4032853205893588811
      // 17c: lload 1
      // 17d: invokedynamic æ (Ljava/lang/Object;JJ)D bsm=a/rI.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 182: invokespecial a/mz.<init> (DDD)V
      // 185: ldc2_w -4032178348717129423
      // 188: lload 1
      // 189: invokedynamic ù (Ljava/lang/Object;JJ)La/mz; bsm=a/rI.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18e: goto 19b
      // 191: ldc2_w -4032010831374109194
      // 194: lload 1
      // 195: invokedynamic p (Ljava/lang/Object;JJ)La/Pl; bsm=a/rI.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19a: athrow
      // 19b: goto 1ad
      // 19e: fconst_0
      // 19f: aload 5
      // 1a1: invokestatic a/yt.w (La/tS;)F
      // 1a4: ldc2_w -4031495189624381655
      // 1a7: lload 1
      // 1a8: invokedynamic p (FFJJ)La/mz; bsm=a/rI.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ad: astore 14
      // 1af: aload 6
      // 1b1: dconst_0
      // 1b2: ldc2_w -0.1
      // 1b5: dconst_0
      // 1b6: ldc2_w -4031799231465755733
      // 1b9: lload 1
      // 1ba: invokedynamic ù (Ljava/lang/Object;DDDJJ)La/mz; bsm=a/rI.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bf: astore 15
      // 1c1: new a/mz
      // 1c4: dup
      // 1c5: dload 3
      // 1c6: aload 14
      // 1c8: ldc2_w -4030507862202178717
      // 1cb: lload 1
      // 1cc: invokedynamic æ (Ljava/lang/Object;JJ)D bsm=a/rI.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d1: aload 15
      // 1d3: ldc2_w -4030507862202178717
      // 1d6: lload 1
      // 1d7: invokedynamic æ (Ljava/lang/Object;JJ)D bsm=a/rI.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1dc: invokestatic java/lang/Math.fma (DDD)D
      // 1df: dload 3
      // 1e0: aload 14
      // 1e2: ldc2_w -4031009171227139320
      // 1e5: lload 1
      // 1e6: invokedynamic æ (Ljava/lang/Object;JJ)D bsm=a/rI.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1eb: aload 15
      // 1ed: ldc2_w -4031009171227139320
      // 1f0: lload 1
      // 1f1: invokedynamic æ (Ljava/lang/Object;JJ)D bsm=a/rI.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f6: invokestatic java/lang/Math.fma (DDD)D
      // 1f9: dload 3
      // 1fa: aload 14
      // 1fc: ldc2_w -4032853205893588811
      // 1ff: lload 1
      // 200: invokedynamic æ (Ljava/lang/Object;JJ)D bsm=a/rI.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 205: aload 15
      // 207: ldc2_w -4032853205893588811
      // 20a: lload 1
      // 20b: invokedynamic æ (Ljava/lang/Object;JJ)D bsm=a/rI.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 210: invokestatic java/lang/Math.fma (DDD)D
      // 213: invokespecial a/mz.<init> (DDD)V
      // 216: astore 16
      // 218: aload 15
      // 21a: aload 16
      // 21c: ldc2_w -4032382520796557693
      // 21f: lload 1
      // 220: invokedynamic p (Ljava/lang/Object;Ljava/lang/Object;JJ)La/mz; bsm=a/rI.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 225: astore 17
      // 227: aload 17
      // 229: iload 9
      // 22b: ifeq 26c
      // 22e: ifnull 24a
      // 231: goto 23e
      // 234: ldc2_w -4032010831374109194
      // 237: lload 1
      // 238: invokedynamic p (Ljava/lang/Object;JJ)La/Pl; bsm=a/rI.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23d: athrow
      // 23e: bipush 1
      // 23f: ireturn
      // 240: ldc2_w -4032010831374109194
      // 243: lload 1
      // 244: invokedynamic p (Ljava/lang/Object;JJ)La/Pl; bsm=a/rI.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 249: athrow
      // 24a: aload 13
      // 24c: aload 12
      // 24e: ldc2_w -4030507862202178717
      // 251: lload 1
      // 252: invokedynamic æ (Ljava/lang/Object;JJ)D bsm=a/rI.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 257: dconst_0
      // 258: aload 12
      // 25a: ldc2_w -4032853205893588811
      // 25d: lload 1
      // 25e: invokedynamic æ (Ljava/lang/Object;JJ)D bsm=a/rI.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 263: ldc2_w -4031799231465755733
      // 266: lload 1
      // 267: invokedynamic ù (Ljava/lang/Object;DDDJJ)La/mz; bsm=a/rI.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26c: astore 18
      // 26e: lload 7
      // 270: aload 6
      // 272: bipush 2
      // 273: anewarray 4
      // 276: dup_x1
      // 277: swap
      // 278: bipush 1
      // 279: swap
      // 27a: aastore
      // 27b: dup_x2
      // 27c: dup_x2
      // 27d: pop
      // 27e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 281: bipush 0
      // 282: swap
      // 283: aastore
      // 284: ldc2_w -4029597829611551826
      // 287: lload 1
      // 288: invokedynamic p (Ljava/lang/Object;JJ)Z bsm=a/rI.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28d: dup
      // 28e: istore 19
      // 290: iload 9
      // 292: ifeq 2df
      // 295: ifne 2c2
      // 298: goto 2a5
      // 29b: ldc2_w -4032010831374109194
      // 29e: lload 1
      // 29f: invokedynamic p (Ljava/lang/Object;JJ)La/Pl; bsm=a/rI.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a4: athrow
      // 2a5: iload 19
      // 2a7: sipush 32070
      // 2aa: ldc2_w 1069958548266289446
      // 2ad: lload 1
      // 2ae: lxor
      // 2af: invokedynamic i (IJ)I bsm=a/rI.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b4: ixor
      // 2b5: istore 20
      // 2b7: iload 9
      // 2b9: lload 1
      // 2ba: lconst_0
      // 2bb: lcmp
      // 2bc: iflt 393
      // 2bf: ifne 380
      // 2c2: iload 19
      // 2c4: sipush 25675
      // 2c7: ldc2_w 6743344493654609960
      // 2ca: lload 1
      // 2cb: lxor
      // 2cc: invokedynamic i (IJ)I bsm=a/rI.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d1: ixor
      // 2d2: goto 2df
      // 2d5: ldc2_w -4032010831374109194
      // 2d8: lload 1
      // 2d9: invokedynamic p (Ljava/lang/Object;JJ)La/Pl; bsm=a/rI.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2de: athrow
      // 2df: istore 20
      // 2e1: iload 9
      // 2e3: lload 1
      // 2e4: lconst_1
      // 2e5: lcmp
      // 2e6: ifle 393
      // 2e9: ifne 380
      // 2ec: lload 7
      // 2ee: aload 18
      // 2f0: bipush 2
      // 2f1: anewarray 4
      // 2f4: dup_x1
      // 2f5: swap
      // 2f6: bipush 1
      // 2f7: swap
      // 2f8: aastore
      // 2f9: dup_x2
      // 2fa: dup_x2
      // 2fb: pop
      // 2fc: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2ff: bipush 0
      // 300: swap
      // 301: aastore
      // 302: ldc2_w -4029597829611551826
      // 305: lload 1
      // 306: invokedynamic p (Ljava/lang/Object;JJ)Z bsm=a/rI.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30b: dup
      // 30c: iload 9
      // 30e: ifeq 36c
      // 311: lload 1
      // 312: lconst_1
      // 313: lcmp
      // 314: ifle 392
      // 317: goto 324
      // 31a: ldc2_w -4032010831374109194
      // 31d: lload 1
      // 31e: invokedynamic p (Ljava/lang/Object;JJ)La/Pl; bsm=a/rI.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 323: athrow
      // 324: istore 19
      // 326: lload 1
      // 327: ldc2_w 2640400068637752140
      // 32a: lcmp
      // 32b: ifgt 352
      // 32e: ifeq 350
      // 331: iload 19
      // 333: sipush 28960
      // 336: ldc2_w 3867099064824661313
      // 339: lload 1
      // 33a: lxor
      // 33b: invokedynamic i (IJ)I bsm=a/rI.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 340: lload 1
      // 341: ldc2_w -8790557729311552404
      // 344: lcmp
      // 345: iflt 392
      // 348: ixor
      // 349: istore 20
      // 34b: iload 9
      // 34d: ifne 380
      // 350: iload 19
      // 352: sipush 11893
      // 355: ldc2_w 435801318979525143
      // 358: lload 1
      // 359: lxor
      // 35a: invokedynamic i (IJ)I bsm=a/rI.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35f: goto 36c
      // 362: ldc2_w -4032010831374109194
      // 365: lload 1
      // 366: invokedynamic p (Ljava/lang/Object;JJ)La/Pl; bsm=a/rI.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36b: athrow
      // 36c: ixor
      // 36d: lconst_0
      // 36e: lload 1
      // 36f: lcmp
      // 370: ifgt 393
      // 373: istore 20
      // 375: iload 9
      // 377: ifne 380
      // 37a: bipush 1
      // 37b: goto 37f
      // 37e: bipush 0
      // 37f: ireturn
      // 380: iload 20
      // 382: iload 19
      // 384: ixor
      // 385: sipush 25675
      // 388: ldc2_w 6743344493654609960
      // 38b: lload 1
      // 38c: lxor
      // 38d: invokedynamic i (IJ)I bsm=a/rI.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 392: ixor
      // 393: tableswitch 29 0 3 -25 -167 -25 -21
      // 3b0: aconst_null
      // 3b1: athrow
      // try (89 -> 105): 106 a/Pl
      // try (92 -> 115): 115 a/Pl
      // try (133 -> 142): 143 a/Pl
      // try (136 -> 162): 163 a/Pl
      // try (223 -> 227): 228 a/Pl
      // try (226 -> 234): 234 a/Pl
      // try (273 -> 276): 277 a/Pl
      // try (289 -> 302): 303 a/Pl
      // try (308 -> 336): 341 a/Pl
      // try (363 -> 371): 372 a/Pl
   }

   private static boolean f(Object[] var0) {
      long var1 = (Long)var0[1];
      var1 = a ^ var1;
      mz var6 = b<"ù">(
         b<"ù">(b<"ù">(b<"Ñ">(3604742152540764261L, var1), 3606987654594495290L, var1), 3607805687316749301L, var1), 0.0, -0.1, 0.0, 3607112458621587880L, var1
      );
      mz var7 = b<"p">(0.0F, yt.w((tS)var0[0]), 3606928252950734122L, var1);

      try {
         if (b<"p">(
               var6,
               b<"ù">(var6, b<"ù">(var7, Math.max((Double)var0[2], 1.0E-7), 3606522493621245856L, var1), 3605803578934941060L, var1),
               3605478022265812096L,
               var1
            )
            != null) {
            return true;
         }
      } catch (Pl var8) {
         throw b<"p">(var8, 3605212712204226549L, var1);
      }

      return false;
   }

   private static boolean m(Object[] var0) {
      long var2 = (Long)var0[0];
      var2 = a ^ var2;
      W5 var4 = b<"ù">(
         b<"ù">(
            b<"ù">(
               b<"ù">(
                  b<"ù">(b<"Ñ">(-4265871789941698897L, var2), -4268126019360590352L, var2),
                  b<"ù">(b<"ù">(b<"Ñ">(-4265871789941698897L, var2), -4268126019360590352L, var2), -4267773316830957012L, var2),
                  -4267580862054299615L,
                  var2
               ),
               (mz)var0[1],
               -4262353870210166213L,
               var2
            ),
            -0.05,
            0.0,
            -0.05,
            -4261728542260343186L,
            var2
         ),
         0.0,
         b<"ù">(b<"ù">(b<"Ñ">(-4265871789941698897L, var2), -4268126019360590352L, var2), -4262071428152315861L, var2)
            - b<"ù">(b<"ù">(b<"Ñ">(-4265871789941698897L, var2), -4268126019360590352L, var2), -4261558513801571729L, var2),
         0.0,
         -4267344514234326375L,
         var2
      );
      return b<"ù">(
         b<"ù">(b<"Ñ">(-4265871789941698897L, var2), -4268813069535146679L, var2),
         b<"ù">(b<"Ñ">(-4265871789941698897L, var2), -4268126019360590352L, var2),
         var4,
         -4268654082728063800L,
         var2
      );
   }

   public static void z(boolean var0) {
      V = var0;
   }

   public static boolean V() {
      return V;
   }

   public static boolean S() {
      boolean var0 = V();
      return !var0;
   }

   static {
      long var11 = a ^ 100126940742399L;
      a();
      b<"p">(true, 287180692901441643L, var11);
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
      String var4 = "ç»\u0080\u001fI ¸'.¶\u0080è\u000e+´*";
      int var5 = "ç»\u0080\u001fI ¸'.¶\u0080è\u000e+´*".length();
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
                     c = new ConcurrentHashMap();
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var21;
                  if (var2 < var5) {
                     continue label23;
                  }

                  var4 = ",õ\u0013AàooN?ö·8Ðü?ë";
                  var5 = ",õ\u0013AàooN?ö·8Ðü?ë".length();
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 15458;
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
         throw new RuntimeException("a/rI", var15);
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
         throw new RuntimeException("a/rI" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (f[var4] != null) {
         return var4;
      }

      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 9;
         case 1 -> 20;
         case 2 -> 52;
         case 3 -> 1;
         case 4 -> 59;
         case 5 -> 12;
         case 6 -> 51;
         case 7 -> 21;
         case 8 -> 0;
         case 9 -> 29;
         case 10 -> 7;
         case 11 -> 10;
         case 12 -> 24;
         case 13 -> 62;
         case 14 -> 53;
         case 15 -> 58;
         case 16 -> 56;
         case 17 -> 15;
         case 18 -> 6;
         case 19 -> 35;
         case 20 -> 40;
         case 21 -> 17;
         case 22 -> 31;
         case 23 -> 37;
         case 24 -> 27;
         case 25 -> 16;
         case 26 -> 63;
         case 27 -> 19;
         case 28 -> 2;
         case 29 -> 33;
         case 30 -> 25;
         case 31 -> 3;
         case 32 -> 26;
         case 33 -> 57;
         case 34 -> 49;
         case 35 -> 5;
         case 36 -> 23;
         case 37 -> 61;
         case 38 -> 30;
         case 39 -> 48;
         case 40 -> 60;
         case 41 -> 34;
         case 42 -> 47;
         case 43 -> 43;
         case 44 -> 41;
         case 45 -> 18;
         case 46 -> 50;
         case 47 -> 55;
         case 48 -> 14;
         case 49 -> 38;
         case 50 -> 39;
         case 51 -> 32;
         case 52 -> 42;
         case 53 -> 22;
         case 54 -> 44;
         case 55 -> 8;
         case 56 -> 45;
         case 57 -> 28;
         case 58 -> 11;
         case 59 -> 13;
         case 60 -> 54;
         case 61 -> 4;
         case 62 -> 36;
         default -> 46;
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

      f[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      e[0] = "`*\u0010{";
      e[1] = "\u0013\u001e0w";
      e[2] = "M*Y(";
      e[3] = "\t2\u001f3";
      e[4] = float.class;
      f[4] = "java/lang/Float";
      e[5] = "=mn.";
      e[6] = "#TbI";
      e[7] = boolean.class;
      f[7] = "java/lang/Boolean";
      e[8] = "\u0000ZJ^";
      e[9] = "r\u0016'\u000f";
      e[10] = "\u001c\u000eZ\u0003";
      e[11] = "<UdS";
      e[12] = int.class;
      f[12] = "java/lang/Integer";
      e[13] = "\u001eSA\u0000q";
      e[14] = "\u0006=R(";
      e[15] = "\u000e5\r8\u0018~\u0010=\u0017wP~\n7\u000f0YeJ\u0004\t<Rb\u00075\u000f<";
      e[16] = double.class;
      f[16] = "java/lang/Double";
      e[17] = "z\u000e]Y9#\u000f.VV(ln ]],6\u001a";
      e[18] = "\u0001nGf";
      e[19] = "P\u0010\u000eM\u001b\u0013[\u001f\u001f\u0002z\u001dP\u0014\u001bX";
      e[20] = "d(cS";
      e[21] = "\u00120h\t\u0013";
      e[22] = "x\u001d\u0001j";
      e[23] = "tEQ=";
      e[24] = "\u0013_\u007f\u000b";
      e[25] = "\u007fRZ\u001cso\nrQ\u0013b k|Z\u0018fz\u001f";
      e[26] = void.class;
      f[26] = "java/lang/Void";
      e[27] = "\u000f$um";
      e[28] = "=+<]";
      e[29] = "%\u0013g\u00044MP3l\u000b%\u00021=g\u0000!XE";
      e[30] = "\u007fEx\b";
      e[31] = "?#X\n\u0001\n/*Sc!5!y\u0002\u001a\u0004\\!bK";
      e[32] = "xz2u\n\u0018}*=\"nxF)mc\u001e\u001a\u007fseg\u0000#";
      e[33] = "#\u0012`N\u0011\u0003j\u0014&\rr\u001c\u001aEwT\u0019\u001b}\u001cvH\nf \u0011z\\\u000f\u0001y\u0010fOr\\t\u001crJ\u0015\u0005u\u0000a7";
      e[34] = "\u007f\u0016\u000b\u001d\u0005~&\u0017\u0017\u000exREB\u0006\u0015\u0013d\"\u001b\u0007\t\u0000\u0019";
      e[35] = "(Hgx@\u0015f\u000e1u)C\u0014\r0kY\u0015-W8oG,";
      e[36] = "PThP\nlU\u0004g\u0007n>n\u0005mC\u000b&\u0014Q9^\nWQPz[\u001f-\u0005\u0004gZn";
      e[37] = "/\u001d[\ty\u001e/\u0006\u0012pzw>\u0001ZH)\u00155E\f\n\u0018";
      e[38] = "4\btI\u0005x0\u001ei\u0019<rWJ)\rL3n\u0010!\tR\n6\u0010!O\u0004l6Or\u0014<";
      e[39] = "%KSb:\u001c.\u000f\u0005 \u000b.H[\t9h\u001c$OTc`~$KS>y\u0018(Q\u00171\u000bCxM\u001ac2\u0019pI\u0004Z";
      e[40] = "F\\\nz\u001bk\u001f]\u0016ifP|XUk\rj\u0004]\u0005pW";
      e[41] = "f5`PJ<ceo\u0007.`X`2GAw905\u0005J\u0007d#hUG>*e>X.";
      e[42] = "%#\u001a&hrkeL+\u0001\u000b\u0019fM5qr <E1oK";
      e[43] = "\u0015\u0011R`b\u000e\u0011\u0007O0[\u001cvS\u000f$+EO\t\u0007 5|";
      e[44] = "X%9\u000ed(\u0001$%\u001d\u00192bq4\u0006r2\u0005(5\u001aaOX%9\u000ed(\u0001$%\u001d\u0019";
      e[45] = "\u0005(m\fVR\u0000xb[27;{2\u001aBP\u0002!:\u001e\\i";
      e[46] = "jsn<d43rr/\u0019\u0016Pw1-r5(ra6(S";
      e[47] = "])#v\u001b!\u0006s{`c4?t~`\f.^$y\"\u0007^";
      e[48] = "*\u000e3$BP&\u0014w+0pF\u001a6:[P>\u001ff!\u00016,Lp+VN)\u001ckq0\\z\na&HY*\u0011;@\\H\u007f\u0014x&PR;\u001b\n";
      e[49] = "Hi<X;8M93\u000f_qv:cN/:O`kJ1\u0003\u0017`k\fge\u0017?8W_";
      e[50] = "dE>)$j=D\":YR^Aa82k&D1#h";
      e[51] = "Z0]d#\u0012[2\u001cj@C66T|0\u001b\u000fl\\x.\"\u000b;\u001cty\u001bQ3\u0018j@\u0019\u000br\u000bt!I\f0\u0000\u0004";
      e[52] = "\tiS;&\u0017PhO([\u001dJzY4 p_~\bn`\u001a\u0002;^([M\u0003\u007f@ib\u0017\u000b{^P";
      e[53] = "<k\u0013_Qn9;\u001c\b5;\u0002f\u001eI\u00052=4GQSU?5\u0004A\fle=\u0000_5";
      e[54] = "s\u001fnQ\\\u0010*\u001erB!(I\u001b1@J\u00111\u001ea[\u0010ws\u001fnQ\\\u0010*\u001erB!";
      e[55] = "\u000eF\u001fZh\u0018[B_\u0005\u001950\u001c\u001fK \u0006\u000f\u001cEV'j_@_Tc\u0018R\rW\b\u0019";
      e[56] = "\u0001\u0017\u001fS\thT\u0013_\fx]?\u0017I_\u0013gXNHC\u0000\u001a";
      e[57] = "bi\u007fJWk;hcY*|Xm [Aj hp@\u001b\f2;fJLt7k}\u0010*fd}wGRc4f-!\u0010b;laFIc'\u007f\u001c";
      e[58] = "+#Nz\u0011\u0018~'\u000e%`\u0000\u0015yNkY\u0006*y\u0014v^j";
      e[59] = "\u0015|\u0011\u0000M\\@xQ_<G+}\u0014\u0016S^J-\u0013TX.";
      e[60] = "t\f'\u0002\u0005\u0002-\r;\u0011x)NYy\u0010\u0017\u0015/\t~R\u001ceu_=\u0006\b\u0004%X\u007f\rx_ \u0001/\u0014\u001f\u0006!\u001d<i";
      e[61] = "UnqdX\u001d\u0017jqw%'n-t{G\u001c\u0012op{Ta";
      e[62] = "9Z\u0011\b.F\"H\u0017\u001aK.[\u000b\u0010\f$\u000f:[\u0017N/\u007f`\rT\u001a;\u001e0\n\u0016\u0011K";
      e[63] = "Q\u001d\u000b\t+zQ\u0006Bp\u0000\u0013\u0013E\u000b\u001f;aFAK@J";
      e[64] = "^Ya= \u0004RC%2R\u001a2Md#9\u0004JH48cbX\u001b\"24\u001a]K9hR\b\u000e]3?*\r^FiY>\u001c\u000bC*?2\u0006OLX";
      e[65] = "y/OM\u001d\t<4\u0019Rx\u0004FyCE\b\u0016+x\u0013N\u0005fw&M\u0018\u0006\u000f\u007f%IDxW9;H\u0016\u0005\\~0H(\u0011\u001f;qATC\u00056*(\u0015H\u001e6p\u0011O@\u001a(I\u0016\u0012@\t7;C\u0016\u0000VF";
      e[66] = "QDx!\u0002\b\u0004@8~s\u0018oE}7\u001c\n\u000e\u0015zu\u0017z";
      e[67] = "\u0019B\"QD$LFb\u000e58'Bt]^+@\u001buAMV";
      e[68] = "[\u001b](\u0016x\u0015]\u000b%\u007f<g^\n;\u000fx^\u0004\u0002?\u0011A";
      e[69] = "U5wH\u001a \u000017\u0017k7kes]\u00004\u0013`#FZR";
      e[70] = "!\u0004k\u0016\nH$TdAn\u0016\u001f\tf\u0000^\u0014 [?\u0018\bs\"Z|\bWJxRx\u0016n";
      e[71] = "\"\"[&\\\u0018`&[5!-\u0019e@#D\u0001v [u[d";
      e[72] = "=+CO\n\u0006fq\u001bYr'_wMC\u0019\u00048.L_\ny=+CO\n\u0006fq\u001bYr";
      e[73] = "\rKeOx7\u0000\u0006m\u0013\u0002(bMsMi8\u0005\u0014rQzE\u000e\t$Jp#\u0002\u0013`E\u0002";
      e[74] = "\u0001~>\u00021 X\u007f\"\u0011L#;za\u0013'!C\u007f1\b}";
      e[75] = "v#\n~y\u0018ss\u0005)\u001ddH.\u0007h-Dw|^p{#u}\u001d`$\u001a/u\u0019~\u001d";
      e[76] = "bdJOs2,\"\u001cB\u001ap^!\u001d\\j2g{\u0015Xt\u000b";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4], false, rI.class.getClassLoader());
            e[var4] = var5;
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = f[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            e[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  e[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(1393641555277237L, 0L);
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = f[var4];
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
            e[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(1393641555277237L, 0L);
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
                  e[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(1393641555277237L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 230 && var8 != 'R' && var8 != 209 && var8 != 'J') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 249) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'p') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 230) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'R') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 209) {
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
         throw new RuntimeException("a/rI" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
