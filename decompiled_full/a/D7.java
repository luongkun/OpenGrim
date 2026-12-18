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
import org.jspecify.annotations.Nullable;

public class D7 {
   public static final String F;
   private final String P;
   private final String j;
   private static boolean w;
   private static final long a = odd.Pb(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final ConcurrentMap f;
   private static final Map g;
   private static final Object[] h = new Object[13];
   private static final String[] i = new String[13];

   private D7(String var1, String var2) {
      this.P = var1;
      this.j = var2;
   }

   public static D7 d(String var0) {
      long var1 = a ^ 30574183502660L;
      int var3 = var0.indexOf(b<"h">(26144, 5576988344493336851L ^ var1));

      try {
         if (var3 < 0) {
            return h(var0);
         }
      } catch (vg var6) {
         throw c<"ü">(var6, 1770873662881956204L, var1);
      }

      String var4 = var0.substring(var3 + 1);

      try {
         if (var3 == 0) {
            return h(var4);
         }
      } catch (vg var5) {
         throw c<"ü">(var5, 1770873662881956204L, var1);
      }

      return I(var0.substring(0, var3), var4);
   }

   public static D7 I(String var0, String var1) {
      long var2 = a ^ 2246032721792L;
      long var4 = var2 ^ 132073304770915L;

      try {
         if (!j(var0)) {
            throw new vg(a<"f">(13299, 5753103231070070810L ^ var2) + var0 + ":" + var1);
         }
      } catch (vg var6) {
         throw c<"ü">(var6, 5500990756880373160L, var2);
      }

      return new D7(var0, N(new Object[]{var0, var1, var4}));
   }

   public static @Nullable D7 m(String param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/D7.a J
      // 003: ldc2_w 68244918397907
      // 006: lxor
      // 007: lstore 1
      // 008: ldc2_w -6916207052825003326
      // 00b: lload 1
      // 00c: invokedynamic ü (JJ)I bsm=a/D7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: aload 0
      // 012: sipush 26144
      // 015: ldc2_w 5576956652353114500
      // 018: lload 1
      // 019: lxor
      // 01a: invokedynamic h (IJ)I bsm=a/D7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01f: invokevirtual java/lang/String.indexOf (I)I
      // 022: istore 4
      // 024: istore 3
      // 025: iload 4
      // 027: iload 3
      // 028: ifne 04c
      // 02b: ifge 073
      // 02e: goto 03b
      // 031: ldc2_w -6916317460930348549
      // 034: lload 1
      // 035: invokedynamic ü (Ljava/lang/Object;JJ)La/vg; bsm=a/D7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03a: athrow
      // 03b: aload 0
      // 03c: invokestatic a/D7.R (Ljava/lang/String;)Z
      // 03f: goto 04c
      // 042: ldc2_w -6916317460930348549
      // 045: lload 1
      // 046: invokedynamic ü (Ljava/lang/Object;JJ)La/vg; bsm=a/D7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04b: athrow
      // 04c: ifeq 071
      // 04f: new a/D7
      // 052: dup
      // 053: sipush 20860
      // 056: ldc2_w 4068601101506668231
      // 059: lload 1
      // 05a: lxor
      // 05b: invokedynamic f (IJ)Ljava/lang/String; bsm=a/D7.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 060: aload 0
      // 061: invokespecial a/D7.<init> (Ljava/lang/String;Ljava/lang/String;)V
      // 064: goto 072
      // 067: ldc2_w -6916317460930348549
      // 06a: lload 1
      // 06b: invokedynamic ü (Ljava/lang/Object;JJ)La/vg; bsm=a/D7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 070: athrow
      // 071: aconst_null
      // 072: areturn
      // 073: aload 0
      // 074: iload 4
      // 076: bipush 1
      // 077: iadd
      // 078: invokevirtual java/lang/String.substring (I)Ljava/lang/String;
      // 07b: astore 5
      // 07d: aload 5
      // 07f: invokestatic a/D7.R (Ljava/lang/String;)Z
      // 082: iload 3
      // 083: ifne 0a4
      // 086: ifne 0a2
      // 089: goto 096
      // 08c: ldc2_w -6916317460930348549
      // 08f: lload 1
      // 090: invokedynamic ü (Ljava/lang/Object;JJ)La/vg; bsm=a/D7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 095: athrow
      // 096: aconst_null
      // 097: areturn
      // 098: ldc2_w -6916317460930348549
      // 09b: lload 1
      // 09c: invokedynamic ü (Ljava/lang/Object;JJ)La/vg; bsm=a/D7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a1: athrow
      // 0a2: iload 4
      // 0a4: ifne 0c8
      // 0a7: new a/D7
      // 0aa: dup
      // 0ab: sipush 20860
      // 0ae: ldc2_w 4068601101506668231
      // 0b1: lload 1
      // 0b2: lxor
      // 0b3: invokedynamic f (IJ)Ljava/lang/String; bsm=a/D7.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b8: aload 5
      // 0ba: invokespecial a/D7.<init> (Ljava/lang/String;Ljava/lang/String;)V
      // 0bd: areturn
      // 0be: ldc2_w -6916317460930348549
      // 0c1: lload 1
      // 0c2: invokedynamic ü (Ljava/lang/Object;JJ)La/vg; bsm=a/D7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c7: athrow
      // 0c8: aload 0
      // 0c9: bipush 0
      // 0ca: iload 4
      // 0cc: invokevirtual java/lang/String.substring (II)Ljava/lang/String;
      // 0cf: astore 6
      // 0d1: aload 6
      // 0d3: invokestatic a/D7.j (Ljava/lang/String;)Z
      // 0d6: ifeq 0f1
      // 0d9: new a/D7
      // 0dc: dup
      // 0dd: aload 6
      // 0df: aload 5
      // 0e1: invokespecial a/D7.<init> (Ljava/lang/String;Ljava/lang/String;)V
      // 0e4: goto 0f2
      // 0e7: ldc2_w -6916317460930348549
      // 0ea: lload 1
      // 0eb: invokedynamic ü (Ljava/lang/Object;JJ)La/vg; bsm=a/D7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f0: athrow
      // 0f1: aconst_null
      // 0f2: iload 3
      // 0f3: ifeq 127
      // 0f6: ldc2_w -6916021985076640215
      // 0f9: lload 1
      // 0fa: invokedynamic ü (JJ)Z bsm=a/D7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ff: ifeq 11d
      // 102: goto 10f
      // 105: ldc2_w -6916317460930348549
      // 108: lload 1
      // 109: invokedynamic ü (Ljava/lang/Object;JJ)La/vg; bsm=a/D7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10e: athrow
      // 10f: bipush 0
      // 110: goto 11e
      // 113: ldc2_w -6916317460930348549
      // 116: lload 1
      // 117: invokedynamic ü (Ljava/lang/Object;JJ)La/vg; bsm=a/D7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11c: athrow
      // 11d: bipush 1
      // 11e: ldc2_w -6916178695444665544
      // 121: lload 1
      // 122: invokedynamic ü (ZJJ)V bsm=a/D7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 127: areturn
      // try (16 -> 20): 21 a/vg
      // try (19 -> 27): 28 a/vg
      // try (32 -> 43): 43 a/vg
      // try (55 -> 60): 61 a/vg
      // try (59 -> 67): 67 a/vg
      // try (72 -> 83): 83 a/vg
      // try (92 -> 101): 101 a/vg
      // try (106 -> 112): 113 a/vg
      // try (108 -> 119): 119 a/vg
   }

   public static D7 h(String var0) {
      long var1 = a ^ 4622422361906L;
      long var3 = var1 ^ 138677955463633L;
      return new D7(a<"f">(20860, 4068625133052938790L ^ var1), N(new Object[]{a<"f">(20860, 4068625133052938790L ^ var1), var0, var3}));
   }

   public static boolean R(String param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: bipush 0
      // 01: istore 1
      // 02: iload 1
      // 03: aload 0
      // 04: invokevirtual java/lang/String.length ()I
      // 07: if_icmpge 28
      // 0a: aload 0
      // 0b: iload 1
      // 0c: invokevirtual java/lang/String.charAt (I)C
      // 0f: invokestatic a/D7.p (C)Z
      // 12: ifne 22
      // 15: goto 1c
      // 18: invokestatic a/D7.a (La/vg;)La/vg;
      // 1b: athrow
      // 1c: bipush 0
      // 1d: ireturn
      // 1e: invokestatic a/D7.a (La/vg;)La/vg;
      // 21: athrow
      // 22: iinc 1 1
      // 25: goto 02
      // 28: bipush 1
      // 29: ireturn
      // try (2 -> 11): 12 a/vg
      // try (6 -> 16): 16 a/vg
   }

   public static boolean j(String param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/D7.a J
      // 03: ldc2_w 114334361794310
      // 06: lxor
      // 07: lstore 1
      // 08: aload 0
      // 09: sipush 10358
      // 0c: ldc2_w 4161796546171781918
      // 0f: lload 1
      // 10: lxor
      // 11: invokedynamic f (IJ)Ljava/lang/String; bsm=a/D7.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 19: ifeq 28
      // 1c: bipush 0
      // 1d: ireturn
      // 1e: ldc2_w -229380095076113106
      // 21: lload 1
      // 22: invokedynamic ü (Ljava/lang/Object;JJ)La/vg; bsm=a/D7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27: athrow
      // 28: bipush 0
      // 29: istore 3
      // 2a: iload 3
      // 2b: aload 0
      // 2c: invokevirtual java/lang/String.length ()I
      // 2f: if_icmpge 72
      // 32: aload 0
      // 33: iload 3
      // 34: invokevirtual java/lang/String.charAt (I)C
      // 37: istore 4
      // 39: iload 4
      // 3b: sipush 31697
      // 3e: ldc2_w 6178248549496688801
      // 41: lload 1
      // 42: lxor
      // 43: invokedynamic h (IJ)I bsm=a/D7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48: if_icmpeq 60
      // 4b: iload 4
      // 4d: invokestatic a/D7.p (C)Z
      // 50: ifne 6c
      // 53: goto 60
      // 56: ldc2_w -229380095076113106
      // 59: lload 1
      // 5a: invokedynamic ü (Ljava/lang/Object;JJ)La/vg; bsm=a/D7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f: athrow
      // 60: bipush 0
      // 61: ireturn
      // 62: ldc2_w -229380095076113106
      // 65: lload 1
      // 66: invokedynamic ü (Ljava/lang/Object;JJ)La/vg; bsm=a/D7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6b: athrow
      // 6c: iinc 3 1
      // 6f: goto 2a
      // 72: bipush 1
      // 73: ireturn
      // try (4 -> 14): 14 a/vg
      // try (28 -> 38): 39 a/vg
      // try (35 -> 45): 45 a/vg
   }

   public static boolean p(char param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/D7.a J
      // 03: ldc2_w 45084639809514
      // 06: lxor
      // 07: lstore 1
      // 08: iload 0
      // 09: sipush 16900
      // 0c: ldc2_w 8690293694723150224
      // 0f: lload 1
      // 10: lxor
      // 11: invokedynamic h (IJ)I bsm=a/D7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16: if_icmpeq eb
      // 19: iload 0
      // 1a: sipush 5602
      // 1d: ldc2_w 4253713433311544956
      // 20: lload 1
      // 21: lxor
      // 22: invokedynamic h (IJ)I bsm=a/D7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27: if_icmpeq eb
      // 2a: goto 37
      // 2d: ldc2_w 305500376508177858
      // 30: lload 1
      // 31: invokedynamic ü (Ljava/lang/Object;JJ)La/vg; bsm=a/D7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36: athrow
      // 37: iload 0
      // 38: sipush 26070
      // 3b: ldc2_w 1370791148912506444
      // 3e: lload 1
      // 3f: lxor
      // 40: invokedynamic h (IJ)I bsm=a/D7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45: if_icmplt 73
      // 48: goto 55
      // 4b: ldc2_w 305500376508177858
      // 4e: lload 1
      // 4f: invokedynamic ü (Ljava/lang/Object;JJ)La/vg; bsm=a/D7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54: athrow
      // 55: iload 0
      // 56: sipush 10800
      // 59: ldc2_w 5345524890161396133
      // 5c: lload 1
      // 5d: lxor
      // 5e: invokedynamic h (IJ)I bsm=a/D7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 63: if_icmple eb
      // 66: goto 73
      // 69: ldc2_w 305500376508177858
      // 6c: lload 1
      // 6d: invokedynamic ü (Ljava/lang/Object;JJ)La/vg; bsm=a/D7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 72: athrow
      // 73: iload 0
      // 74: sipush 12419
      // 77: ldc2_w 4584548025332605724
      // 7a: lload 1
      // 7b: lxor
      // 7c: invokedynamic h (IJ)I bsm=a/D7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 81: if_icmplt af
      // 84: goto 91
      // 87: ldc2_w 305500376508177858
      // 8a: lload 1
      // 8b: invokedynamic ü (Ljava/lang/Object;JJ)La/vg; bsm=a/D7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 90: athrow
      // 91: iload 0
      // 92: sipush 15566
      // 95: ldc2_w 4345633443744493397
      // 98: lload 1
      // 99: lxor
      // 9a: invokedynamic h (IJ)I bsm=a/D7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9f: if_icmple eb
      // a2: goto af
      // a5: ldc2_w 305500376508177858
      // a8: lload 1
      // a9: invokedynamic ü (Ljava/lang/Object;JJ)La/vg; bsm=a/D7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ae: athrow
      // af: iload 0
      // b0: sipush 31697
      // b3: ldc2_w 6178308324726368333
      // b6: lload 1
      // b7: lxor
      // b8: invokedynamic h (IJ)I bsm=a/D7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bd: if_icmpeq eb
      // c0: goto cd
      // c3: ldc2_w 305500376508177858
      // c6: lload 1
      // c7: invokedynamic ü (Ljava/lang/Object;JJ)La/vg; bsm=a/D7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cc: athrow
      // cd: iload 0
      // ce: sipush 17609
      // d1: ldc2_w 817228581257107281
      // d4: lload 1
      // d5: lxor
      // d6: invokedynamic h (IJ)I bsm=a/D7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // db: if_icmpne f9
      // de: goto eb
      // e1: ldc2_w 305500376508177858
      // e4: lload 1
      // e5: invokedynamic ü (Ljava/lang/Object;JJ)La/vg; bsm=a/D7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ea: athrow
      // eb: bipush 1
      // ec: goto fa
      // ef: ldc2_w 305500376508177858
      // f2: lload 1
      // f3: invokedynamic ü (Ljava/lang/Object;JJ)La/vg; bsm=a/D7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // f8: athrow
      // f9: bipush 0
      // fa: ireturn
      // try (4 -> 18): 19 a/vg
      // try (11 -> 30): 31 a/vg
      // try (23 -> 42): 43 a/vg
      // try (35 -> 54): 55 a/vg
      // try (47 -> 66): 67 a/vg
      // try (59 -> 78): 79 a/vg
      // try (71 -> 90): 91 a/vg
      // try (83 -> 97): 97 a/vg
   }

   private static String N(Object[] var0) {
      String var4 = (String)var0[0];
      String var1 = (String)var0[1];
      long var2 = (Long)var0[2];
      var2 = a ^ var2;

      try {
         if (!R(var1)) {
            throw new vg(a<"f">(24036, 3709515324228666553L ^ var2) + var4 + ":" + var1);
         } else {
            return var1;
         }
      } catch (vg var5) {
         throw c<"ü">(var5, -3539411472714606818L, var2);
      }
   }

   public String C() {
      return this.P;
   }

   public String E() {
      return this.j;
   }

   @Override
   public boolean equals(Object param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/D7.a J
      // 03: ldc2_w 81345406258888
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -8854140922397106215
      // 0b: lload 2
      // 0c: invokedynamic ü (JJ)I bsm=a/D7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 4
      // 13: aload 0
      // 14: iload 4
      // 16: ifne 37
      // 19: aload 1
      // 1a: if_acmpne 36
      // 1d: goto 2a
      // 20: ldc2_w -8854294553843262240
      // 23: lload 2
      // 24: invokedynamic ü (Ljava/lang/Object;JJ)La/vg; bsm=a/D7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: athrow
      // 2a: bipush 1
      // 2b: ireturn
      // 2c: ldc2_w -8854294553843262240
      // 2f: lload 2
      // 30: invokedynamic ü (Ljava/lang/Object;JJ)La/vg; bsm=a/D7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: athrow
      // 36: aload 1
      // 37: iload 4
      // 39: ifne 5d
      // 3c: instanceof a/D7
      // 3f: ifeq b5
      // 42: goto 4f
      // 45: ldc2_w -8854294553843262240
      // 48: lload 2
      // 49: invokedynamic ü (Ljava/lang/Object;JJ)La/vg; bsm=a/D7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e: athrow
      // 4f: aload 1
      // 50: goto 5d
      // 53: ldc2_w -8854294553843262240
      // 56: lload 2
      // 57: invokedynamic ü (Ljava/lang/Object;JJ)La/vg; bsm=a/D7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c: athrow
      // 5d: checkcast a/D7
      // 60: astore 5
      // 62: aload 0
      // 63: getfield a/D7.P Ljava/lang/String;
      // 66: aload 5
      // 68: getfield a/D7.P Ljava/lang/String;
      // 6b: iload 4
      // 6d: ifne 99
      // 70: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 73: ifeq b5
      // 76: goto 83
      // 79: ldc2_w -8854294553843262240
      // 7c: lload 2
      // 7d: invokedynamic ü (Ljava/lang/Object;JJ)La/vg; bsm=a/D7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 82: athrow
      // 83: aload 0
      // 84: getfield a/D7.j Ljava/lang/String;
      // 87: aload 5
      // 89: getfield a/D7.j Ljava/lang/String;
      // 8c: goto 99
      // 8f: ldc2_w -8854294553843262240
      // 92: lload 2
      // 93: invokedynamic ü (Ljava/lang/Object;JJ)La/vg; bsm=a/D7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 98: athrow
      // 99: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 9c: iload 4
      // 9e: ifne b2
      // a1: ifeq b5
      // a4: goto b1
      // a7: ldc2_w -8854294553843262240
      // aa: lload 2
      // ab: invokedynamic ü (Ljava/lang/Object;JJ)La/vg; bsm=a/D7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b0: athrow
      // b1: bipush 1
      // b2: goto b6
      // b5: bipush 0
      // b6: ireturn
      // try (8 -> 13): 14 a/vg
      // try (11 -> 20): 20 a/vg
      // try (25 -> 29): 30 a/vg
      // try (27 -> 35): 36 a/vg
      // try (42 -> 50): 51 a/vg
      // try (48 -> 59): 60 a/vg
      // try (64 -> 68): 69 a/vg
   }

   @Override
   public int hashCode() {
      long var1 = a ^ 89077418421244L;
      return b<"h">(10833, 1391941479571627486L ^ var1) * this.P.hashCode() + this.j.hashCode();
   }

   @Override
   public String toString() {
      return this.P + ":" + this.j;
   }

   public static void z(boolean var0) {
      w = var0;
   }

   public static boolean G() {
      return w;
   }

   public static boolean Q() {
      boolean var0 = G();
      return !var0;
   }

   static {
      long var20 = a ^ 116957176765894L;
      a();
      c<"ü">(false, 6201875919108107205L, var20);
      Cipher var11;
      Cipher var10000 = var11 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)(var20 << var12 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var18 = new String[5];
      int var16 = 0;
      String var15 = "·f}ã\u0092±í§½\u0090^Õâö\u009f\u008a¶\u008eãÞmýTs`WGõãùn¶k\u008b\u00adSùâ\u0000F»\u000evC7gNåÒ)Æ¸ÿé]:çLtµ\u0092ðM*\u0090¯UàÖà\u0083©E`4\u008d8Ða÷½\u009at\u0089÷\u009fwdW\u001bi\u001a\nóRÄì}7¼?a\tAVÏ\u001f}$oÙÆ\u009f?gÑ\u001d!OË\u0086 6½Í\u00adÞnÄ\u00916ü\u0093 \u0097`r/\u0017\u0002Ä\u0012Bâè°\u0014K°Jë&9R";
      int var17 = "·f}ã\u0092±í§½\u0090^Õâö\u009f\u008a¶\u008eãÞmýTs`WGõãùn¶k\u008b\u00adSùâ\u0000F»\u000evC7gNåÒ)Æ¸ÿé]:çLtµ\u0092ðM*\u0090¯UàÖà\u0083©E`4\u008d8Ða÷½\u009at\u0089÷\u009fwdW\u001bi\u001a\nóRÄì}7¼?a\tAVÏ\u001f}$oÙÆ\u009f?gÑ\u001d!OË\u0086 6½Í\u00adÞnÄ\u00916ü\u0093 \u0097`r/\u0017\u0002Ä\u0012Bâè°\u0014K°Jë&9R"
         .length();
      char var14 = 24;
      int var24 = -1;

      label54:
      while (true) {
         String var25 = var15.substring(++var24, var24 + var14);
         int var10001 = -1;

         while (true) {
            byte[] var19 = var11.doFinal(var25.getBytes("ISO-8859-1"));
            String var36 = a(var19).intern();
            switch (var10001) {
               case 0:
                  var18[var16++] = var36;
                  if ((var24 += var14) >= var17) {
                     b = var18;
                     c = new ConcurrentHashMap();
                     F = a<"f">(16833, 7296402665756328045L ^ var20);
                     g = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var20 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[10];
                     int var3 = 0;
                     String var4 = "\u00916HL\u0003Ãz\u009f++Â·4L\u0003û¸w<Þ\tý\u0097ñÛ¨6\u001cÙÂ\u0017£\u0085}è\r#ÈO¶\u0012h~Z@àÐ#\u0081_¬ØµfÑ+\u0017+Û\n\u0011µã\u0090";
                     int var5 = "\u00916HL\u0003Ãz\u009f++Â·4L\u0003û¸w<Þ\tý\u0097ñÛ¨6\u001cÙÂ\u0017£\u0085}è\r#ÈO¶\u0012h~Z@àÐ#\u0081_¬ØµfÑ+\u0017+Û\n\u0011µã\u0090"
                        .length();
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

                                 var4 = "N\u0098 ¶#\u0001vXZ\u001c+p=\u0083k¡";
                                 var5 = "N\u0098 ¶#\u0001vXZ\u001c+p=\u0083k¡".length();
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

                  var14 = var15.charAt(var24);
                  break;
               default:
                  var18[var16++] = var36;
                  if ((var24 += var14) < var17) {
                     var14 = var15.charAt(var24);
                     continue label54;
                  }

                  var15 = "{\u008d¾É_\u0098\u001cÝ®\u0007°´aÇüîÈ\u0007\u0003sË\u001cZ ý×àÉ$\u000e'\u001a[¹$<Uñ\u0002\u0001m>Þ\u000fD{\u0006¿q[¿\u0099~_ÚÈ#\nå`\u0006\u008f¶¹@ÈÂC¦v0§\u000fÅ \u0000Aý\u0089l\u0010Ë *àâ\u0085r9\u000e®èÄÖ~Å¥";
                  var17 = "{\u008d¾É_\u0098\u001cÝ®\u0007°´aÇüîÈ\u0007\u0003sË\u001cZ ý×àÉ$\u000e'\u001a[¹$<Uñ\u0002\u0001m>Þ\u000fD{\u0006¿q[¿\u0099~_ÚÈ#\nå`\u0006\u008f¶¹@ÈÂC¦v0§\u000fÅ \u0000Aý\u0089l\u0010Ë *àâ\u0085r9\u000e®èÄÖ~Å¥"
                     .length();
                  var14 = 'P';
                  var24 = -1;
            }

            var25 = var15.substring(++var24, var24 + var14);
            var10001 = 0;
         }
      }
   }

   private static vg a(vg var0) {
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 6079;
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
         throw new RuntimeException("a/D7", var11);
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
         throw new RuntimeException("a/D7" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 6051;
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
         throw new RuntimeException("a/D7", var15);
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
         throw new RuntimeException("a/D7" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (i[var4] != null) {
         return var4;
      }

      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 54;
         case 1 -> 55;
         case 2 -> 28;
         case 3 -> 37;
         case 4 -> 11;
         case 5 -> 62;
         case 6 -> 36;
         case 7 -> 20;
         case 8 -> 60;
         case 9 -> 34;
         case 10 -> 48;
         case 11 -> 63;
         case 12 -> 43;
         case 13 -> 32;
         case 14 -> 16;
         case 15 -> 40;
         case 16 -> 30;
         case 17 -> 9;
         case 18 -> 10;
         case 19 -> 47;
         case 20 -> 15;
         case 21 -> 6;
         case 22 -> 41;
         case 23 -> 25;
         case 24 -> 50;
         case 25 -> 53;
         case 26 -> 59;
         case 27 -> 7;
         case 28 -> 33;
         case 29 -> 42;
         case 30 -> 31;
         case 31 -> 35;
         case 32 -> 0;
         case 33 -> 8;
         case 34 -> 1;
         case 35 -> 5;
         case 36 -> 19;
         case 37 -> 17;
         case 38 -> 58;
         case 39 -> 3;
         case 40 -> 22;
         case 41 -> 44;
         case 42 -> 52;
         case 43 -> 24;
         case 44 -> 27;
         case 45 -> 2;
         case 46 -> 46;
         case 47 -> 18;
         case 48 -> 23;
         case 49 -> 57;
         case 50 -> 13;
         case 51 -> 51;
         case 52 -> 14;
         case 53 -> 29;
         case 54 -> 38;
         case 55 -> 12;
         case 56 -> 45;
         case 57 -> 21;
         case 58 -> 39;
         case 59 -> 61;
         case 60 -> 4;
         case 61 -> 56;
         case 62 -> 49;
         default -> 26;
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

      i[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      h[0] = "EC(]";
      h[1] = boolean.class;
      i[1] = "java/lang/Boolean";
      h[2] = void.class;
      i[2] = "java/lang/Void";
      h[3] = "L\u0002h~";
      h[4] = "#\fx6";
      h[5] = "}B9l$";
      h[6] = int.class;
      i[6] = "java/lang/Integer";
      h[7] = "V\u0004h;\"a]\u000bytCoV\u0000}.";
      h[8] = "922Z\u0010$f83Ft'\u0003dgR\u0012w3`-\u0010\u001dN8d%MM~<.gBt";
      h[9] = "\u001fB\u001c\u0015%F@H\u001d\tA^%T\u0012\u0007yCJ\u0014\u001dTA\u0015TQ\u0017\u00069T\u0015\u0013\u0019d";
      h[10] = "F\u001fj==R\u0011@2W~>\u0007\u00184oiQG\u0017gW?O\u0002\u001d5/~\u000e@\u0013W";
      h[11] = "0.\f:7ye,\u0013c\fy\f+\u001ak3\"0o\u001fqn\u001b";
      h[12] = "\u0012R\u007fAr@E\r'+),SU!\u0013&C\u0013Zr+";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = h[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(i[var4], false, D7.class.getClassLoader());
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

      String var6 = i[var4];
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
            var12 = b(522339838073139L, 0L);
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

      String var6 = i[var4];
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
            var23 = b(522339838073139L, 0L);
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
            var23 = b(522339838073139L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 245 && var8 != 198 && var8 != 236 && var8 != 'K') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)h[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 237) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 252) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)h[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 245) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 198) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 236) {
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
         throw new RuntimeException("a/D7" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
