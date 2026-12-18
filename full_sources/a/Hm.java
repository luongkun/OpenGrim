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

public class Hm {
   private static final ThreadLocal<s2> d;
   private static volatile cP m;
   private static final long a = odd.EO(MethodHandles.lookup().lookupClass());
   private static final long[] b;
   private static final ConcurrentMap c;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[28];
   private static final String[] g = new String[28];

   public static void C(cP var0) {
      m = Objects.requireNonNull(var0, null);
   }

   public static cP s() {
      return m;
   }

   public static void q(C0J param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Hm.a J
      // 03: ldc2_w 113881535564291
      // 06: lxor
      // 07: lstore 1
      // 08: lload 1
      // 09: dup2
      // 0a: ldc2_w 35162013452414
      // 0d: lxor
      // 0e: lstore 3
      // 0f: pop2
      // 10: ldc2_w 3033123294151595713
      // 13: lload 1
      // 14: invokedynamic í (JJ)[La/AY; bsm=a/Hm.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19: astore 5
      // 1b: aload 5
      // 1d: getstatic a/Hm.d Ljava/lang/ThreadLocal;
      // 20: invokevirtual java/lang/ThreadLocal.get ()Ljava/lang/Object;
      // 23: checkcast a/s2
      // 26: astore 6
      // 28: ifnull bf
      // 2b: aload 6
      // 2d: ifnull b5
      // 30: goto 3d
      // 33: ldc2_w 3032338931481398043
      // 36: lload 1
      // 37: invokedynamic í (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hm.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c: athrow
      // 3d: aload 6
      // 3f: aload 5
      // 41: ifnull 79
      // 44: goto 51
      // 47: ldc2_w 3032338931481398043
      // 4a: lload 1
      // 4b: invokedynamic í (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hm.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50: athrow
      // 51: ldc2_w 3032899405815739199
      // 54: lload 1
      // 55: invokedynamic ø (Ljava/lang/Object;JJ)Z bsm=a/Hm.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a: ifne b5
      // 5d: goto 6a
      // 60: ldc2_w 3032338931481398043
      // 63: lload 1
      // 64: invokedynamic í (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hm.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 69: athrow
      // 6a: aload 6
      // 6c: goto 79
      // 6f: ldc2_w 3032338931481398043
      // 72: lload 1
      // 73: invokedynamic í (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hm.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 78: athrow
      // 79: ldc2_w 3031686064865986976
      // 7c: lload 1
      // 7d: invokedynamic ø (Ljava/lang/Object;JJ)La/nl; bsm=a/Hm.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 82: aload 0
      // 83: aload 6
      // 85: ldc2_w 3031730215067231238
      // 88: lload 1
      // 89: invokedynamic ø (Ljava/lang/Object;JJ)J bsm=a/Hm.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8e: lload 3
      // 8f: bipush 3
      // 90: anewarray 4
      // 93: dup_x2
      // 94: dup_x2
      // 95: pop
      // 96: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 99: bipush 2
      // 9a: swap
      // 9b: aastore
      // 9c: dup_x2
      // 9d: dup_x2
      // 9e: pop
      // 9f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // a2: bipush 1
      // a3: swap
      // a4: aastore
      // a5: dup_x1
      // a6: swap
      // a7: bipush 0
      // a8: swap
      // a9: aastore
      // aa: ldc2_w 3032121556774627566
      // ad: lload 1
      // ae: invokedynamic i (Ljava/lang/Object;Ljava/lang/Object;JJ)La/nl; bsm=a/Hm.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b3: pop
      // b4: return
      // b5: aload 0
      // b6: ldc2_w 3033102912267298805
      // b9: lload 1
      // ba: invokedynamic i (Ljava/lang/Object;JJ)V bsm=a/Hm.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bf: return
      // try (19 -> 22): 23 a/Pl
      // try (20 -> 30): 31 a/Pl
      // try (27 -> 39): 40 a/Pl
      // try (35 -> 45): 46 a/Pl
   }

   public static void x() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Hm.a J
      // 03: ldc2_w 68189023668076
      // 06: lxor
      // 07: lstore 0
      // 08: ldc2_w -1767513286989866066
      // 0b: lload 0
      // 0c: invokedynamic í (JJ)[La/AY; bsm=a/Hm.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: getstatic a/Hm.d Ljava/lang/ThreadLocal;
      // 14: invokevirtual java/lang/ThreadLocal.get ()Ljava/lang/Object;
      // 17: checkcast a/s2
      // 1a: astore 3
      // 1b: astore 2
      // 1c: aload 3
      // 1d: aload 2
      // 1e: ifnull 32
      // 21: ifnull 72
      // 24: goto 31
      // 27: ldc2_w -1767010128982669708
      // 2a: lload 0
      // 2b: invokedynamic í (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hm.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30: athrow
      // 31: aload 3
      // 32: aload 2
      // 33: ifnull 5d
      // 36: ldc2_w -1767561253442404784
      // 39: lload 0
      // 3a: invokedynamic ø (Ljava/lang/Object;JJ)Z bsm=a/Hm.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f: ifne 72
      // 42: goto 4f
      // 45: ldc2_w -1767010128982669708
      // 48: lload 0
      // 49: invokedynamic í (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hm.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e: athrow
      // 4f: aload 3
      // 50: goto 5d
      // 53: ldc2_w -1767010128982669708
      // 56: lload 0
      // 57: invokedynamic í (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hm.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c: athrow
      // 5d: dup
      // 5e: ldc2_w -1766107018061977239
      // 61: lload 0
      // 62: invokedynamic ø (Ljava/lang/Object;JJ)J bsm=a/Hm.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 67: lconst_1
      // 68: ladd
      // 69: ldc2_w -1766107018061977239
      // 6c: lload 0
      // 6d: invokedynamic J (Ljava/lang/Object;JJJ)V bsm=a/Hm.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 72: return
      // try (12 -> 16): 17 a/Pl
      // try (22 -> 28): 29 a/Pl
      // try (24 -> 34): 35 a/Pl
   }

   public static boolean Q() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Hm.a J
      // 03: ldc2_w 96019812307287
      // 06: lxor
      // 07: lstore 0
      // 08: ldc2_w -5673443339137266283
      // 0b: lload 0
      // 0c: invokedynamic í (JJ)[La/AY; bsm=a/Hm.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: getstatic a/Hm.d Ljava/lang/ThreadLocal;
      // 14: invokevirtual java/lang/ThreadLocal.get ()Ljava/lang/Object;
      // 17: checkcast a/s2
      // 1a: astore 3
      // 1b: astore 2
      // 1c: aload 3
      // 1d: aload 2
      // 1e: ifnull 32
      // 21: ifnull 83
      // 24: goto 31
      // 27: ldc2_w -5674191424296464305
      // 2a: lload 0
      // 2b: invokedynamic í (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hm.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30: athrow
      // 31: aload 3
      // 32: ldc2_w -5673632592841709461
      // 35: lload 0
      // 36: invokedynamic ø (Ljava/lang/Object;JJ)Z bsm=a/Hm.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b: aload 2
      // 3c: ifnull 91
      // 3f: ifne 83
      // 42: goto 4f
      // 45: ldc2_w -5674191424296464305
      // 48: lload 0
      // 49: invokedynamic í (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hm.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e: athrow
      // 4f: aload 3
      // 50: aload 2
      // 51: ifnull bd
      // 54: goto 61
      // 57: ldc2_w -5674191424296464305
      // 5a: lload 0
      // 5b: invokedynamic í (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hm.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 60: athrow
      // 61: ldc2_w -5672698596321766668
      // 64: lload 0
      // 65: invokedynamic ø (Ljava/lang/Object;JJ)La/nl; bsm=a/Hm.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6a: ldc2_w -5674140480123362027
      // 6d: lload 0
      // 6e: invokedynamic i (Ljava/lang/Object;JJ)Z bsm=a/Hm.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 73: ifeq 92
      // 76: goto 83
      // 79: ldc2_w -5674191424296464305
      // 7c: lload 0
      // 7d: invokedynamic í (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hm.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 82: athrow
      // 83: bipush 0
      // 84: goto 91
      // 87: ldc2_w -5674191424296464305
      // 8a: lload 0
      // 8b: invokedynamic í (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hm.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 90: athrow
      // 91: ireturn
      // 92: aload 3
      // 93: sipush 12711
      // 96: ldc2_w 4363724891062384939
      // 99: lload 0
      // 9a: lxor
      // 9b: invokedynamic w (IJ)I bsm=a/Hm.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a0: ldc2_w -5673632592841709461
      // a3: lload 0
      // a4: invokedynamic J (Ljava/lang/Object;ZJJ)V bsm=a/Hm.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a9: aload 3
      // aa: ldc2_w -5672698596321766668
      // ad: lload 0
      // ae: invokedynamic ø (Ljava/lang/Object;JJ)La/nl; bsm=a/Hm.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b3: ldc2_w -5674019923005008641
      // b6: lload 0
      // b7: invokedynamic i (Ljava/lang/Object;JJ)V bsm=a/Hm.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bc: aload 3
      // bd: sipush 28028
      // c0: ldc2_w 5504479856628164081
      // c3: lload 0
      // c4: lxor
      // c5: invokedynamic w (IJ)I bsm=a/Hm.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ca: ldc2_w -5673632592841709461
      // cd: lload 0
      // ce: invokedynamic J (Ljava/lang/Object;ZJJ)V bsm=a/Hm.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d3: goto f2
      // d6: astore 4
      // d8: aload 3
      // d9: sipush 28028
      // dc: ldc2_w 5504479856628164081
      // df: lload 0
      // e0: lxor
      // e1: invokedynamic w (IJ)I bsm=a/Hm.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e6: ldc2_w -5673632592841709461
      // e9: lload 0
      // ea: invokedynamic J (Ljava/lang/Object;ZJJ)V bsm=a/Hm.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ef: aload 4
      // f1: athrow
      // f2: bipush 1
      // f3: ireturn
      // try (41 -> 54): 55 a/Pl
      // try (33 -> 48): 49 a/Pl
      // try (27 -> 36): 37 a/Pl
      // try (22 -> 28): 29 a/Pl
      // try (12 -> 16): 17 a/Pl
      // try (69 -> 76): 86 null
   }

   public static void U(Runnable param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/Hm.a J
      // 003: ldc2_w 29156666771558
      // 006: lxor
      // 007: lstore 1
      // 008: ldc2_w 7526267624576193700
      // 00b: lload 1
      // 00c: invokedynamic í (JJ)[La/AY; bsm=a/Hm.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: getstatic a/Hm.d Ljava/lang/ThreadLocal;
      // 014: invokevirtual java/lang/ThreadLocal.get ()Ljava/lang/Object;
      // 017: checkcast a/s2
      // 01a: astore 4
      // 01c: astore 3
      // 01d: aload 4
      // 01f: aload 3
      // 020: ifnull 080
      // 023: ifnull 076
      // 026: goto 033
      // 029: ldc2_w 7525643786579609982
      // 02c: lload 1
      // 02d: invokedynamic í (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hm.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 032: athrow
      // 033: aload 4
      // 035: aload 3
      // 036: ifnull 080
      // 039: goto 046
      // 03c: ldc2_w 7525643786579609982
      // 03f: lload 1
      // 040: invokedynamic í (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hm.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 045: athrow
      // 046: ldc2_w 7526210862023881050
      // 049: lload 1
      // 04a: invokedynamic ø (Ljava/lang/Object;JJ)Z bsm=a/Hm.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04f: ifne 076
      // 052: goto 05f
      // 055: ldc2_w 7525643786579609982
      // 058: lload 1
      // 059: invokedynamic í (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hm.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05e: athrow
      // 05f: ldc2_w 7525878559415928573
      // 062: lload 1
      // 063: invokedynamic í (JJ)Z bsm=a/Hm.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 068: pop
      // 069: goto 076
      // 06c: ldc2_w 7525643786579609982
      // 06f: lload 1
      // 070: invokedynamic í (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hm.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 075: athrow
      // 076: new a/s2
      // 079: dup
      // 07a: getstatic a/Hm.m La/cP;
      // 07d: invokespecial a/s2.<init> (La/cP;)V
      // 080: astore 5
      // 082: getstatic a/Hm.d Ljava/lang/ThreadLocal;
      // 085: aload 5
      // 087: invokevirtual java/lang/ThreadLocal.set (Ljava/lang/Object;)V
      // 08a: bipush 0
      // 08b: istore 6
      // 08d: aload 0
      // 08e: invokeinterface java/lang/Runnable.run ()V 1
      // 093: aload 3
      // 094: bipush 1
      // 095: istore 6
      // 097: ifnull 0b6
      // 09a: iload 6
      // 09c: ifeq 0eb
      // 09f: ldc2_w 7525878559415928573
      // 0a2: lload 1
      // 0a3: invokedynamic í (JJ)Z bsm=a/Hm.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a8: pop
      // 0a9: goto 0b6
      // 0ac: ldc2_w 7525643786579609982
      // 0af: lload 1
      // 0b0: invokedynamic í (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hm.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b5: athrow
      // 0b6: aload 3
      // 0b7: ifnonnull 0ff
      // 0ba: ldc2_w 7526100454466841291
      // 0bd: lload 1
      // 0be: invokedynamic í (JJ)Z bsm=a/Hm.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c3: ifeq 0e1
      // 0c6: goto 0d3
      // 0c9: ldc2_w 7525643786579609982
      // 0cc: lload 1
      // 0cd: invokedynamic í (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hm.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d2: athrow
      // 0d3: bipush 0
      // 0d4: goto 0e2
      // 0d7: ldc2_w 7525643786579609982
      // 0da: lload 1
      // 0db: invokedynamic í (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hm.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e0: athrow
      // 0e1: bipush 1
      // 0e2: ldc2_w 7525736706503171364
      // 0e5: lload 1
      // 0e6: invokedynamic í (ZJJ)V bsm=a/Hm.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0eb: aload 5
      // 0ed: ldc2_w 7527709045716388805
      // 0f0: lload 1
      // 0f1: invokedynamic ø (Ljava/lang/Object;JJ)La/nl; bsm=a/Hm.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f6: ldc2_w 7526020712616503732
      // 0f9: lload 1
      // 0fa: invokedynamic i (Ljava/lang/Object;JJ)V bsm=a/Hm.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ff: aload 4
      // 101: ifnonnull 11b
      // 104: getstatic a/Hm.d Ljava/lang/ThreadLocal;
      // 107: invokevirtual java/lang/ThreadLocal.remove ()V
      // 10a: aload 3
      // 10b: ifnonnull 16a
      // 10e: goto 11b
      // 111: ldc2_w 7525643786579609982
      // 114: lload 1
      // 115: invokedynamic í (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hm.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11a: athrow
      // 11b: getstatic a/Hm.d Ljava/lang/ThreadLocal;
      // 11e: aload 4
      // 120: invokevirtual java/lang/ThreadLocal.set (Ljava/lang/Object;)V
      // 123: goto 16a
      // 126: ldc2_w 7525643786579609982
      // 129: lload 1
      // 12a: invokedynamic í (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hm.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12f: athrow
      // 130: astore 7
      // 132: aload 3
      // 133: ifnull 14e
      // 136: aload 4
      // 138: ifnonnull 152
      // 13b: getstatic a/Hm.d Ljava/lang/ThreadLocal;
      // 13e: invokevirtual java/lang/ThreadLocal.remove ()V
      // 141: goto 14e
      // 144: ldc2_w 7525643786579609982
      // 147: lload 1
      // 148: invokedynamic í (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hm.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14d: athrow
      // 14e: aload 3
      // 14f: ifnonnull 167
      // 152: getstatic a/Hm.d Ljava/lang/ThreadLocal;
      // 155: aload 4
      // 157: invokevirtual java/lang/ThreadLocal.set (Ljava/lang/Object;)V
      // 15a: goto 167
      // 15d: ldc2_w 7525643786579609982
      // 160: lload 1
      // 161: invokedynamic í (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hm.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 166: athrow
      // 167: aload 7
      // 169: athrow
      // 16a: goto 222
      // 16d: astore 8
      // 16f: aload 3
      // 170: ifnull 18f
      // 173: iload 6
      // 175: ifeq 193
      // 178: ldc2_w 7525878559415928573
      // 17b: lload 1
      // 17c: invokedynamic í (JJ)Z bsm=a/Hm.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 181: pop
      // 182: goto 18f
      // 185: ldc2_w 7525643786579609982
      // 188: lload 1
      // 189: invokedynamic í (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hm.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18e: athrow
      // 18f: aload 3
      // 190: ifnonnull 1b4
      // 193: aload 5
      // 195: ldc2_w 7527709045716388805
      // 198: lload 1
      // 199: invokedynamic ø (Ljava/lang/Object;JJ)La/nl; bsm=a/Hm.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19e: ldc2_w 7526020712616503732
      // 1a1: lload 1
      // 1a2: invokedynamic i (Ljava/lang/Object;JJ)V bsm=a/Hm.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a7: goto 1b4
      // 1aa: ldc2_w 7525643786579609982
      // 1ad: lload 1
      // 1ae: invokedynamic í (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hm.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b3: athrow
      // 1b4: aload 4
      // 1b6: ifnonnull 1d0
      // 1b9: getstatic a/Hm.d Ljava/lang/ThreadLocal;
      // 1bc: invokevirtual java/lang/ThreadLocal.remove ()V
      // 1bf: aload 3
      // 1c0: ifnonnull 21f
      // 1c3: goto 1d0
      // 1c6: ldc2_w 7525643786579609982
      // 1c9: lload 1
      // 1ca: invokedynamic í (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hm.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cf: athrow
      // 1d0: getstatic a/Hm.d Ljava/lang/ThreadLocal;
      // 1d3: aload 4
      // 1d5: invokevirtual java/lang/ThreadLocal.set (Ljava/lang/Object;)V
      // 1d8: goto 21f
      // 1db: ldc2_w 7525643786579609982
      // 1de: lload 1
      // 1df: invokedynamic í (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hm.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e4: athrow
      // 1e5: astore 9
      // 1e7: aload 3
      // 1e8: ifnull 203
      // 1eb: aload 4
      // 1ed: ifnonnull 207
      // 1f0: getstatic a/Hm.d Ljava/lang/ThreadLocal;
      // 1f3: invokevirtual java/lang/ThreadLocal.remove ()V
      // 1f6: goto 203
      // 1f9: ldc2_w 7525643786579609982
      // 1fc: lload 1
      // 1fd: invokedynamic í (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hm.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 202: athrow
      // 203: aload 3
      // 204: ifnonnull 21c
      // 207: getstatic a/Hm.d Ljava/lang/ThreadLocal;
      // 20a: aload 4
      // 20c: invokevirtual java/lang/ThreadLocal.set (Ljava/lang/Object;)V
      // 20f: goto 21c
      // 212: ldc2_w 7525643786579609982
      // 215: lload 1
      // 216: invokedynamic í (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hm.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21b: athrow
      // 21c: aload 9
      // 21e: athrow
      // 21f: aload 8
      // 221: athrow
      // 222: return
      // try (76 -> 87): 87 a/Pl
      // try (74 -> 80): 81 a/Pl
      // try (63 -> 69): 70 a/Pl
      // try (29 -> 42): 43 a/Pl
      // try (21 -> 33): 34 a/Pl
      // try (15 -> 24): 25 a/Pl
      // try (12 -> 16): 17 a/Pl
      // try (63 -> 102): 121 null
      // try (121 -> 124): 121 null
      // try (57 -> 63): 146 null
      // try (160 -> 169): 170 a/Pl
      // try (149 -> 155): 156 a/Pl
      // try (133 -> 138): 139 a/Pl
      // try (124 -> 128): 129 a/Pl
      // try (104 -> 117): 117 a/Pl
      // try (102 -> 108): 109 a/Pl
      // try (149 -> 174): 193 null
      // try (193 -> 196): 193 null
      // try (146 -> 149): 146 null
      // try (174 -> 180): 181 a/Pl
      // try (176 -> 189): 189 a/Pl
      // try (196 -> 200): 201 a/Pl
      // try (205 -> 210): 211 a/Pl
   }

   static {
      long var11 = a ^ 37924874678685L;
      a();
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var6 = new long[2];
      int var3 = 0;
      String var4 = "K\u001d\u000bÌ2úAýrD>M_\n\u0004\u0011";
      int var5 = "K\u001d\u000bÌ2úAýrD>M_\n\u0004\u0011".length();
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

      b = var6;
      c = new ConcurrentHashMap();
      d = new ThreadLocal<>();
      m = b<"ù">(-7959389349241294104L, var11);
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 14793;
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
         throw new RuntimeException("a/Hm", var15);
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
         throw new RuntimeException("a/Hm" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 31;
         case 1 -> 0;
         case 2 -> 48;
         case 3 -> 59;
         case 4 -> 51;
         case 5 -> 12;
         case 6 -> 4;
         case 7 -> 30;
         case 8 -> 18;
         case 9 -> 26;
         case 10 -> 13;
         case 11 -> 34;
         case 12 -> 1;
         case 13 -> 61;
         case 14 -> 5;
         case 15 -> 22;
         case 16 -> 50;
         case 17 -> 62;
         case 18 -> 19;
         case 19 -> 45;
         case 20 -> 58;
         case 21 -> 11;
         case 22 -> 2;
         case 23 -> 29;
         case 24 -> 7;
         case 25 -> 37;
         case 26 -> 47;
         case 27 -> 53;
         case 28 -> 21;
         case 29 -> 32;
         case 30 -> 17;
         case 31 -> 56;
         case 32 -> 54;
         case 33 -> 33;
         case 34 -> 52;
         case 35 -> 16;
         case 36 -> 15;
         case 37 -> 14;
         case 38 -> 25;
         case 39 -> 24;
         case 40 -> 57;
         case 41 -> 49;
         case 42 -> 40;
         case 43 -> 55;
         case 44 -> 39;
         case 45 -> 35;
         case 46 -> 60;
         case 47 -> 8;
         case 48 -> 10;
         case 49 -> 38;
         case 50 -> 63;
         case 51 -> 43;
         case 52 -> 42;
         case 53 -> 27;
         case 54 -> 44;
         case 55 -> 23;
         case 56 -> 41;
         case 57 -> 46;
         case 58 -> 6;
         case 59 -> 3;
         case 60 -> 9;
         case 61 -> 28;
         case 62 -> 20;
         default -> 36;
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

   private static void a() {
      f[0] = "\u0002\u0015ag";
      f[1] = "ZM\u0016\u001a";
      f[2] = long.class;
      g[2] = "java/lang/Long";
      f[3] = "*:k\u0004";
      f[4] = "Y\u0002Cb";
      f[5] = boolean.class;
      g[5] = "java/lang/Boolean";
      f[6] = "d1\u007f\b";
      f[7] = "2%\u0013byPR";
      f[8] = "\u0017xX\u000b";
      f[9] = "~\u001dDk\"M\u000b=Od3\u0002j3Do7X\u001e";
      f[10] = "R?WI\u0017";
      f[11] = void.class;
      g[11] = "java/lang/Void";
      f[12] = "}!~\u000f";
      f[13] = "[e@NEKPjQ\u0001$E[aU[";
      f[14] = "Q_unh?\u0012\u0017z/\u0005qh\\'!<;\u0002\u0019,#z";
      f[15] = "mR\u0019*V*.\u001a\u0016k;xTULyK\u007f4\u0017PzK";
      f[16] = "}qd\u000eF$?mg\u000e,\u0015@(:\u0006N4%u=F\u0013D";
      f[17] = "OV4i4%JL9p\f-u\u000e\"ne(\rY4-eDOO$z`<\u0018Ygz\f";
      f[18] = "&\u000b\"\u000eAzd\u0017!\u000e+u\u001b^y@L+bT2NG\u001a";
      f[19] = ".\u0001#\u0003 O\u007f\bw[^L\u001eD'\u0018<D{\u0019 Xa4.A%\u0007oM$\n+\f^";
      f[20] = "\u0002\u001a4-(,@\u00067-B\u0003?Ag?=&]F-g'L\u0002\u001a4-(,@\u00067-B";
      f[21] = "\u000bZ\u00176|\u0011\u000e@\u001a/D)1\u0004F4&\u0000TYAt{p";
      f[22] = "rAO~W (PDDoFrAO~W (PD";
      f[23] = "x\nM\u0011\rD:\u0016N\u0011goE_\u0016_\u0000\u0015<U]Q\u000b$";
      f[24] = "NV\u001b\u0013\u001dV\u001f_OKcd~\u0013\u001f\b\u0001]\u001bN\u0018H\\-";
      f[25] = "A`\u007fYz,\u0002(p\u0018\u0017wxfs\u0010uc\u001d;tP(";
      f[26] = "Cu-\u000e\f@\u0005~?Tis\u007fyp\u0004\u000fI\u001f$4X\u00020";
      f[27] = "cum,u9=`,.\u001a0\\+*i}b%!agvS";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, Hm.class.getClassLoader());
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
            var12 = b(923023613580517L, 0L);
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
            var23 = b(923023613580517L, 0L);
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
            var23 = b(923023613580517L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 248 && var8 != 'J' && var8 != 249 && var8 != 'c') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'i') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 237) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 248) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'J') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 249) {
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
         throw new RuntimeException("a/Hm" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
