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

public class I1 extends ID {
   private static final int sc;
   private static final float sK = 0.5F;
   private static final t sR;
   private static final t s8;
   private final l1 sT;
   public final M8 sM;
   private boolean sF;
   private boolean sG;
   private @Nullable f s4;
   private @Nullable Le sO;
   private static final long ab = odd.oX(MethodHandles.lookup().lookupClass());
   private static final long[] pb;
   private static final ConcurrentMap rb;
   private static final Map tb = new HashMap(13);
   private static final Object[] ub = new Object[53];
   private static final String[] vb = new String[53];

   public I1() {
      long var1 = ab ^ 49381165728780L;
      super();
      this.sT = new l1(this);
      this.sM = new M8(this, false, f<"M">(-9070714037035059893L, var1));
      f<"é">(f<"é">(this, -9071755886940471052L, var1), 0.0F, 0.0F, 0.0F, 0.5F, -9072121938196642382L, var1);
   }

   @Override
   public boolean g() {
      return true;
   }

   @Override
   public boolean l() {
      return false;
   }

   public boolean D() {
      return this.sF;
   }

   public void q(boolean param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/I1.ab J
      // 03: ldc2_w 67080241143314
      // 06: lxor
      // 07: lstore 2
      // 08: lload 2
      // 09: dup2
      // 0a: ldc2_w 68391617292013
      // 0d: lxor
      // 0e: lstore 4
      // 10: pop2
      // 11: ldc2_w -2880755063273771497
      // 14: lload 2
      // 15: invokedynamic K (JJ)Ljava/lang/String; bsm=a/I1.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a: astore 6
      // 1c: iload 1
      // 1d: aload 6
      // 1f: ifnonnull 59
      // 22: aload 0
      // 23: getfield a/I1.sF Z
      // 26: if_icmpne 41
      // 29: goto 36
      // 2c: ldc2_w -2880314801599661655
      // 2f: lload 2
      // 30: invokedynamic K (Ljava/lang/Object;JJ)La/Pl; bsm=a/I1.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: athrow
      // 36: return
      // 37: ldc2_w -2880314801599661655
      // 3a: lload 2
      // 3b: invokedynamic K (Ljava/lang/Object;JJ)La/Pl; bsm=a/I1.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40: athrow
      // 41: aload 0
      // 42: aload 6
      // 44: ifnonnull 7b
      // 47: iload 1
      // 48: putfield a/I1.sF Z
      // 4b: iload 1
      // 4c: goto 59
      // 4f: ldc2_w -2880314801599661655
      // 52: lload 2
      // 53: invokedynamic K (Ljava/lang/Object;JJ)La/Pl; bsm=a/I1.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58: athrow
      // 59: ifne 7a
      // 5c: aload 0
      // 5d: sipush 2722
      // 60: ldc2_w 2625824599786721348
      // 63: lload 2
      // 64: lxor
      // 65: invokedynamic u (IJ)I bsm=a/I1.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6a: putfield a/I1.sG Z
      // 6d: goto 7a
      // 70: ldc2_w -2880314801599661655
      // 73: lload 2
      // 74: invokedynamic K (Ljava/lang/Object;JJ)La/Pl; bsm=a/I1.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 79: athrow
      // 7a: aload 0
      // 7b: lload 4
      // 7d: bipush 1
      // 7e: anewarray 119
      // 81: dup_x2
      // 82: dup_x2
      // 83: pop
      // 84: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 87: bipush 0
      // 88: swap
      // 89: aastore
      // 8a: ldc2_w -2880347593489297330
      // 8d: lload 2
      // 8e: invokedynamic é (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/I1.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 93: return
      // try (14 -> 20): 21 a/Pl
      // try (17 -> 26): 26 a/Pl
      // try (30 -> 36): 37 a/Pl
      // try (41 -> 49): 50 a/Pl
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
      // 000: getstatic a/I1.ab J
      // 003: ldc2_w 90990786795126
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w 14002850544044
      // 00d: lxor
      // 00e: lstore 4
      // 010: dup2
      // 011: ldc2_w 90093624389257
      // 014: lxor
      // 015: lstore 6
      // 017: pop2
      // 018: ldc2_w 5792173702466446963
      // 01b: lload 2
      // 01c: invokedynamic K (JJ)Ljava/lang/String; bsm=a/I1.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 021: aload 0
      // 022: aload 1
      // 023: invokespecial a/ID.M (La/CFK;)V
      // 026: astore 8
      // 028: aload 1
      // 029: aload 8
      // 02b: ifnonnull 05e
      // 02e: ldc2_w 5795802721063343001
      // 031: lload 2
      // 032: invokedynamic é (Ljava/lang/Object;JJ)La/n8; bsm=a/I1.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 037: ldc2_w 5792310763846070633
      // 03a: lload 2
      // 03b: invokedynamic M (JJ)La/n8; bsm=a/I1.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 040: if_acmpne 14b
      // 043: goto 050
      // 046: ldc2_w 5792613398272127437
      // 049: lload 2
      // 04a: invokedynamic K (Ljava/lang/Object;JJ)La/Pl; bsm=a/I1.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04f: athrow
      // 050: aload 1
      // 051: goto 05e
      // 054: ldc2_w 5792613398272127437
      // 057: lload 2
      // 058: invokedynamic K (Ljava/lang/Object;JJ)La/Pl; bsm=a/I1.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05d: athrow
      // 05e: ldc2_w 5792678126208429838
      // 061: lload 2
      // 062: invokedynamic é (Ljava/lang/Object;JJ)La/tI; bsm=a/I1.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 067: ldc2_w 5791965978598866173
      // 06a: lload 2
      // 06b: invokedynamic M (JJ)La/tI; bsm=a/I1.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 070: if_acmpeq 14b
      // 073: aload 0
      // 074: aload 8
      // 076: ifnonnull 0b0
      // 079: goto 086
      // 07c: ldc2_w 5792613398272127437
      // 07f: lload 2
      // 080: invokedynamic K (Ljava/lang/Object;JJ)La/Pl; bsm=a/I1.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 085: athrow
      // 086: getfield a/I1.sM La/M8;
      // 089: ldc2_w 5791800044192447936
      // 08c: lload 2
      // 08d: invokedynamic é (Ljava/lang/Object;JJ)Z bsm=a/I1.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 092: ifeq 14b
      // 095: goto 0a2
      // 098: ldc2_w 5792613398272127437
      // 09b: lload 2
      // 09c: invokedynamic K (Ljava/lang/Object;JJ)La/Pl; bsm=a/I1.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a1: athrow
      // 0a2: aload 0
      // 0a3: goto 0b0
      // 0a6: ldc2_w 5792613398272127437
      // 0a9: lload 2
      // 0aa: invokedynamic K (Ljava/lang/Object;JJ)La/Pl; bsm=a/I1.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0af: athrow
      // 0b0: aload 8
      // 0b2: ifnonnull 0d6
      // 0b5: getfield a/I1.sG Z
      // 0b8: ifne 14b
      // 0bb: goto 0c8
      // 0be: ldc2_w 5792613398272127437
      // 0c1: lload 2
      // 0c2: invokedynamic K (Ljava/lang/Object;JJ)La/Pl; bsm=a/I1.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c7: athrow
      // 0c8: aload 0
      // 0c9: goto 0d6
      // 0cc: ldc2_w 5792613398272127437
      // 0cf: lload 2
      // 0d0: invokedynamic K (Ljava/lang/Object;JJ)La/Pl; bsm=a/I1.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d5: athrow
      // 0d6: aload 8
      // 0d8: ifnonnull 133
      // 0db: aload 1
      // 0dc: ldc2_w 5791629578919980982
      // 0df: lload 2
      // 0e0: invokedynamic é (Ljava/lang/Object;JJ)La/OB; bsm=a/I1.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e5: lload 4
      // 0e7: dup2_x1
      // 0e8: pop2
      // 0e9: bipush 2
      // 0ea: anewarray 119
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
      // 0fb: ldc2_w 5793297924377523212
      // 0fe: lload 2
      // 0ff: invokedynamic é (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/I1.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 104: ifeq 14b
      // 107: goto 114
      // 10a: ldc2_w 5792613398272127437
      // 10d: lload 2
      // 10e: invokedynamic K (Ljava/lang/Object;JJ)La/Pl; bsm=a/I1.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 113: athrow
      // 114: aload 0
      // 115: sipush 1880
      // 118: ldc2_w 8931651533159175640
      // 11b: lload 2
      // 11c: lxor
      // 11d: invokedynamic u (IJ)I bsm=a/I1.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 122: putfield a/I1.sG Z
      // 125: aload 0
      // 126: goto 133
      // 129: ldc2_w 5792613398272127437
      // 12c: lload 2
      // 12d: invokedynamic K (Ljava/lang/Object;JJ)La/Pl; bsm=a/I1.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 132: athrow
      // 133: lload 6
      // 135: bipush 1
      // 136: anewarray 119
      // 139: dup_x2
      // 13a: dup_x2
      // 13b: pop
      // 13c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 13f: bipush 0
      // 140: swap
      // 141: aastore
      // 142: ldc2_w 5792364543621257258
      // 145: lload 2
      // 146: invokedynamic é (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/I1.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14b: return
      // try (21 -> 31): 32 a/Pl
      // try (24 -> 37): 38 a/Pl
      // try (42 -> 52): 53 a/Pl
      // try (49 -> 62): 63 a/Pl
      // try (57 -> 68): 69 a/Pl
      // try (73 -> 77): 78 a/Pl
      // try (75 -> 83): 84 a/Pl
      // try (88 -> 115): 116 a/Pl
      // try (90 -> 128): 129 a/Pl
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
      // 00c: getstatic a/I1.ab J
      // 00f: lload 2
      // 010: lxor
      // 011: lstore 2
      // 012: lload 2
      // 013: dup2
      // 014: ldc2_w 112663056914484
      // 017: lxor
      // 018: lstore 4
      // 01a: dup2
      // 01b: ldc2_w 119715411252071
      // 01e: lxor
      // 01f: lstore 6
      // 021: dup2
      // 022: ldc2_w 117821949941320
      // 025: lxor
      // 026: lstore 8
      // 028: pop2
      // 029: ldc2_w 4104999786653372133
      // 02c: lload 2
      // 02d: invokedynamic K (JJ)Ljava/lang/String; bsm=a/I1.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 032: astore 10
      // 034: aload 10
      // 036: aload 0
      // 037: ldc2_w 4103939529655081772
      // 03a: lload 2
      // 03b: invokedynamic é (Ljava/lang/Object;JJ)La/f; bsm=a/I1.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 040: astore 11
      // 042: ifnonnull 0aa
      // 045: aload 11
      // 047: ifnull 084
      // 04a: goto 057
      // 04d: ldc2_w 4104314128291977563
      // 050: lload 2
      // 051: invokedynamic K (Ljava/lang/Object;JJ)La/Pl; bsm=a/I1.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 056: athrow
      // 057: aload 11
      // 059: aload 10
      // 05b: ifnonnull 0f9
      // 05e: goto 06b
      // 061: ldc2_w 4104314128291977563
      // 064: lload 2
      // 065: invokedynamic K (Ljava/lang/Object;JJ)La/Pl; bsm=a/I1.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06a: athrow
      // 06b: ldc2_w 4103729300624432337
      // 06e: lload 2
      // 06f: invokedynamic é (Ljava/lang/Object;JJ)Z bsm=a/I1.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 074: ifeq 0f7
      // 077: goto 084
      // 07a: ldc2_w 4104314128291977563
      // 07d: lload 2
      // 07e: invokedynamic K (Ljava/lang/Object;JJ)La/Pl; bsm=a/I1.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 083: athrow
      // 084: aload 0
      // 085: lload 4
      // 087: bipush 1
      // 088: anewarray 119
      // 08b: dup_x2
      // 08c: dup_x2
      // 08d: pop
      // 08e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 091: bipush 0
      // 092: swap
      // 093: aastore
      // 094: ldc2_w 4104867099478146247
      // 097: lload 2
      // 098: invokedynamic é (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/I1.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09d: goto 0aa
      // 0a0: ldc2_w 4104314128291977563
      // 0a3: lload 2
      // 0a4: invokedynamic K (Ljava/lang/Object;JJ)La/Pl; bsm=a/I1.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a9: athrow
      // 0aa: aload 0
      // 0ab: aload 0
      // 0ac: lload 6
      // 0ae: bipush 1
      // 0af: anewarray 119
      // 0b2: dup_x2
      // 0b3: dup_x2
      // 0b4: pop
      // 0b5: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0b8: bipush 0
      // 0b9: swap
      // 0ba: aastore
      // 0bb: ldc2_w 4104458273799384069
      // 0be: lload 2
      // 0bf: invokedynamic é (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/I1.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c4: ifeq 0d5
      // 0c7: fconst_1
      // 0c8: goto 0d6
      // 0cb: ldc2_w 4104314128291977563
      // 0ce: lload 2
      // 0cf: invokedynamic K (Ljava/lang/Object;JJ)La/Pl; bsm=a/I1.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d4: athrow
      // 0d5: fconst_0
      // 0d6: lload 8
      // 0d8: bipush 2
      // 0d9: anewarray 119
      // 0dc: dup_x2
      // 0dd: dup_x2
      // 0de: pop
      // 0df: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0e2: bipush 1
      // 0e3: swap
      // 0e4: aastore
      // 0e5: dup_x1
      // 0e6: swap
      // 0e7: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0ea: bipush 0
      // 0eb: swap
      // 0ec: aastore
      // 0ed: ldc2_w 4103650937931206547
      // 0f0: lload 2
      // 0f1: invokedynamic é (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/I1.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f6: return
      // 0f7: aload 11
      // 0f9: aload 0
      // 0fa: getfield a/I1.sT La/l1;
      // 0fd: ldc2_w 4103802438827542106
      // 100: lload 2
      // 101: invokedynamic é (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/I1.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 106: return
      // try (36 -> 39): 40 a/Pl
      // try (37 -> 47): 48 a/Pl
      // try (44 -> 56): 57 a/Pl
      // try (52 -> 75): 76 a/Pl
      // try (80 -> 98): 98 a/Pl
   }

   private boolean K(Object[] param1) {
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
      // 0c: getstatic a/I1.ab J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: ldc2_w -1328612078240752739
      // 15: lload 2
      // 16: invokedynamic K (JJ)Ljava/lang/String; bsm=a/I1.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: astore 4
      // 1d: aload 0
      // 1e: aload 4
      // 20: ifnonnull 44
      // 23: getfield a/I1.sF Z
      // 26: ifeq 60
      // 29: goto 36
      // 2c: ldc2_w -1329333609498670045
      // 2f: lload 2
      // 30: invokedynamic K (Ljava/lang/Object;JJ)La/Pl; bsm=a/I1.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: athrow
      // 36: aload 0
      // 37: goto 44
      // 3a: ldc2_w -1329333609498670045
      // 3d: lload 2
      // 3e: invokedynamic K (Ljava/lang/Object;JJ)La/Pl; bsm=a/I1.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43: athrow
      // 44: getfield a/I1.sG Z
      // 47: aload 4
      // 49: ifnonnull 5d
      // 4c: ifne 60
      // 4f: goto 5c
      // 52: ldc2_w -1329333609498670045
      // 55: lload 2
      // 56: invokedynamic K (Ljava/lang/Object;JJ)La/Pl; bsm=a/I1.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b: athrow
      // 5c: bipush 1
      // 5d: goto 61
      // 60: bipush 0
      // 61: ireturn
      // try (16 -> 21): 22 a/Pl
      // try (19 -> 27): 28 a/Pl
      // try (32 -> 36): 37 a/Pl
   }

   private void E(Object[] var1) {
      long var2 = (Long)var1[1];
      float var4 = (Float)var1[0];
      var2 = ab ^ var2;
      f<"é">(f<"é">(this, 2931659300682210755L, var2), var4, 2927483161846066589L, var2);
      f<"é">(f<"é">(this, 2927870709290527311L, var2), Math.clamp(var4, 0.0F, 1.0F), 0.0F, 0.0F, Math.max(0.0F, 0.5F + 0.5F * var4), 2927935529088478985L, var2);
   }

   private void f(Object[] param1) {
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
      // 0c: getstatic a/I1.ab J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: ldc2_w -6423020594969063218
      // 15: lload 2
      // 16: invokedynamic K (JJ)Ljava/lang/String; bsm=a/I1.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: astore 4
      // 1d: aload 4
      // 1f: aload 0
      // 20: getfield a/I1.sO La/Le;
      // 23: astore 5
      // 25: ifnonnull 5c
      // 28: aload 5
      // 2a: ifnull 52
      // 2d: goto 3a
      // 30: ldc2_w -6422616071757674640
      // 33: lload 2
      // 34: invokedynamic K (Ljava/lang/Object;JJ)La/Pl; bsm=a/I1.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39: athrow
      // 3a: aload 5
      // 3c: ldc2_w -6422864655022915762
      // 3f: lload 2
      // 40: invokedynamic é (Ljava/lang/Object;JJ)V bsm=a/I1.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45: goto 52
      // 48: ldc2_w -6422616071757674640
      // 4b: lload 2
      // 4c: invokedynamic K (Ljava/lang/Object;JJ)La/Pl; bsm=a/I1.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51: athrow
      // 52: aload 0
      // 53: aconst_null
      // 54: putfield a/I1.sO La/Le;
      // 57: aload 0
      // 58: aconst_null
      // 59: putfield a/I1.s4 La/f;
      // 5c: return
      // try (20 -> 23): 24 a/Pl
      // try (21 -> 32): 33 a/Pl
   }

   static {
      long var18 = ab ^ 91140965751289L;
      r();
      Cipher var7;
      Cipher var10000 = var7 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var18 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var8 = 1; var8 < 8; var8++) {
         var10003[var8] = (byte)(var18 << var8 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var13 = new long[3];
      int var10 = 0;
      String var11 = "lÈßK/Å\u0089sà ¥öZ\u0083âbü])ø\u0004ý©ó";
      int var12 = "lÈßK/Å\u0089sà ¥öZ\u0083âbü])ø\u0004ý©ó".length();
      byte var9 = 0;

      do {
         int var10001 = var9;
         var9 += 8;
         byte[] var14 = var11.substring(var10001, var9).getBytes("ISO-8859-1");
         var10001 = var10++;
         long var15 = (var14[0] & 255L) << 56
            | (var14[1] & 255L) << 48
            | (var14[2] & 255L) << 40
            | (var14[3] & 255L) << 32
            | (var14[4] & 255L) << 24
            | (var14[5] & 255L) << 16
            | (var14[6] & 255L) << 8
            | var14[7] & 255L;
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
         long var10004 = (var17[0] & 255L) << 56
            | (var17[1] & 255L) << 48
            | (var17[2] & 255L) << 40
            | (var17[3] & 255L) << 32
            | (var17[4] & 255L) << 24
            | (var17[5] & 255L) << 16
            | (var17[6] & 255L) << 8
            | var17[7] & 255L;
         byte var25 = -1;
         var13[var10001] = var10004;
      } while (var9 < var12);

      pb = var13;
      rb = new ConcurrentHashMap();
      sc = e<"u">(26158, var18 ^ 3860606930332908320L);
      Cipher var2;
      var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)(var18 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var18 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var4 = 7698223842936134588L;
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
      long var24 = (var6[0] & 255L) << 56
         | (var6[1] & 255L) << 48
         | (var6[2] & 255L) << 40
         | (var6[3] & 255L) << 32
         | (var6[4] & 255L) << 24
         | (var6[5] & 255L) << 16
         | (var6[6] & 255L) << 8
         | var6[7] & 255L;
      byte var22 = -1;
      long var0 = var24;
      sR = f<"K">(var0, f<"M">(6908812741857971788L, var18), 6912442543507437157L, var18);
      s8 = f<"K">(var0, f<"M">(6908988239821418363L, var18), 6912442543507437157L, var18);
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int e(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 17129;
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
      Object[] var9 = (Object[])tb.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            tb.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/I1", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = rb.putIfAbsent(var14, var17);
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

   private static int e(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = e(var4, var5);
      var1.setTarget(MethodHandles.insertArguments("c", 0, var4, var5, var7));
      return var7;
   }

   private static CallSite e(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("e".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/I1" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int q(long var0, long var2) {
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
         case 0 -> 7;
         case 1 -> 25;
         case 2 -> 62;
         case 3 -> 33;
         case 4 -> 32;
         case 5 -> 24;
         case 6 -> 20;
         case 7 -> 44;
         case 8 -> 9;
         case 9 -> 38;
         case 10 -> 18;
         case 11 -> 58;
         case 12 -> 14;
         case 13 -> 43;
         case 14 -> 41;
         case 15 -> 45;
         case 16 -> 5;
         case 17 -> 56;
         case 18 -> 31;
         case 19 -> 19;
         case 20 -> 6;
         case 21 -> 15;
         case 22 -> 48;
         case 23 -> 21;
         case 24 -> 10;
         case 25 -> 55;
         case 26 -> 49;
         case 27 -> 8;
         case 28 -> 0;
         case 29 -> 16;
         case 30 -> 12;
         case 31 -> 59;
         case 32 -> 42;
         case 33 -> 34;
         case 34 -> 46;
         case 35 -> 29;
         case 36 -> 22;
         case 37 -> 17;
         case 38 -> 60;
         case 39 -> 28;
         case 40 -> 63;
         case 41 -> 23;
         case 42 -> 51;
         case 43 -> 3;
         case 44 -> 54;
         case 45 -> 37;
         case 46 -> 39;
         case 47 -> 2;
         case 48 -> 57;
         case 49 -> 30;
         case 50 -> 27;
         case 51 -> 53;
         case 52 -> 61;
         case 53 -> 52;
         case 54 -> 1;
         case 55 -> 36;
         case 56 -> 47;
         case 57 -> 35;
         case 58 -> 26;
         case 59 -> 50;
         case 60 -> 4;
         case 61 -> 40;
         case 62 -> 13;
         default -> 11;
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

   private static void r() {
      ub[0] = "%la-";
      ub[1] = "\fX<|";
      ub[2] = "\u0012^\r\u001bc";
      ub[3] = "+z6\u001f\u00076 u'Pz.3r.\u0019";
      ub[4] = "E?q<\fb0\u001fz3\u001d-Q\u0011q8\u0019w%";
      ub[5] = void.class;
      vb[5] = "java/lang/Void";
      ub[6] = "0\"1G";
      ub[7] = "\b2\u0007\u0010";
      ub[8] = "\u0000[b_";
      ub[9] = float.class;
      vb[9] = "java/lang/Float";
      ub[10] = "V ~\u0007=\u000e#\u0000u\b,AB\u000e~\u0003(\u001b6";
      ub[11] = "1*\r9_2D\n\u00066N}%\u0004\r=J'Q";
      ub[12] = boolean.class;
      vb[12] = "java/lang/Boolean";
      ub[13] = "j\u007f(";
      ub[14] = "^Z\u0019\u0019iO+z\u0012\u0016x\u0000Jt\u0019\u001d|Z>";
      ub[15] = "\u0013Q5G";
      ub[16] = "&\u0012s\u0010p";
      ub[17] = "]\n87";
      ub[18] = "p7\n>";
      ub[19] = "C\"\u0019o#\u000b6\u0002\u0012`2DW\f\u0019k6\u001e#";
      ub[20] = "nC\u000fz";
      ub[21] = "\u000er\u0007+";
      ub[22] = "q\u001dd\u0015";
      ub[23] = "U4\u001c\u007f";
      ub[24] = "+r7q";
      ub[25] = long.class;
      vb[25] = "java/lang/Long";
      ub[26] = "pD\u0006\\";
      ub[27] = "\u001ec\bH_:\u0015l\u0019\u0007>4\u001eg\u001d]";
      ub[28] = ")T9\u0002gw\u007fK'\u0005\u0002@GU=\u0003yc8]8Dg";
      ub[29] = "I:\b4\r\u000f\u0016c\u0006\u00041k\u001b5\bfV\u0010\u0017;\u0003:j";
      ub[30] = "\u0003Ne|'`UQ{{BamOa}9t\u0012Gd:'";
      ub[31] = "\u0003\u0016'#\u00158\u0014M&bk\u0019i\u001c!a\u0017:\u0017\u000e$&\u0002D";
      ub[32] = "ki\u0004h_S|y\u0011p$\"\u0000b\u001csG\u0014<u\ff_";
      ub[33] = "n\u000e\u0002K8k1W\f{1\u000fmVB@=ta\u000e\tD_4}\u000b_\u0014>5:\u0015@{";
      ub[34] = "v\bn\u000fQcz\u0006eSmFK_3\u001dQ)0\u000e'\u000b\u0000\u0018p\u001d=\u0000\u0002yqZ#\u001fm";
      ub[35] = "Y.l]\b\u000f\u0007=j\f5\u0013`z\u007f\f\u000e\u001bY.dFLc";
      ub[36] = "0!<l(J'z=-VRZ-=k4\\;plt&6";
      ub[37] = "q\u001cpD-h/\u0012wZ\u0016WM\u0017iE{b,\u0016.[d\r";
      ub[38] = "\u001a\u001bNw.{K\u0005\u000bjBMwW\u0011,%(N]K.2\u0010";
      ub[39] = "\"\u0005]1>_}\\S\u0001:;p\u0013\u0007g'GvX\u00131Y";
      ub[40] = "94m%\u000b{?\u007fysuw\u0004zj3I6\u007f+~%\u0018\u0007:)w\u007fD|k=a.u9i4;r\u000eh}\"jCKjtx68\u001a~b)\u0007x\tdi+fyNzvD";
      ub[41] = "\u007f2<\u001f,H k2/\",ad~\u00122Pk6k/:\u001cbiuS0NwT";
      ub[42] = "uL1n/6b\u00170/Q\f\u001fF>l21#Q.y*J";
      ub[43] = "8rVVn>g+XfJZ;*\u0016]k!7r]Y\tj5*\u0001^0`o(\u0016f";
      ub[44] = "\u0005~\u0015\u0005tKZ'\u001b5j/[\u007fD\nx@\raZL\u0013";
      ub[45] = "*_Ia}?8Z\u000et\u0003\u0007A]\u0018%\u007f??O\u001dbj";
      ub[46] = "(\u0018ot\u0015AwAaD*%+@/\u007f\u0010^'\u0018d{r\u001e;\u001d2+\u0013\u001f|\u0003-D";
      ub[47] = "u0MwI. 3\u0005|,\u0005\u001a \u0007fA-|&Oa\u001c\\u*D|V#}/\u0003b,3k3Ob^fh{D\u0007";
      ub[48] = "\f\u0016\u0007.54SO\t\u001e\u001fP\u000fNG%0+\u0003\u0016\f!Rk\u001f\u0013Zq3jX\rE\u001e";
      ub[49] = "d\u0001\f.]C2\u001f\u0012h6aUV\u000f/Q\u0014l\\U-F,";
      ub[50] = "L\u0003BL]\u0001\u001a\u001d\\\n6 }\rM\fM\u0010\u000f\u0003\u0018\u000fFnF\u0018@\u001eY\u000fG_^\u00016";
      ub[51] = "p5\"XvZ/l,h@>smbSsE\u007f5)W\u0011\u000e}muP(\u0004'obh";
      ub[52] = "\u0014@<sk#\u0018E/7T\u000eu\u001dn\"kq\u0018\u0011k1/";
   }

   private static Class r(long var0, long var2) {
      Class var5 = null;
      int var4 = q(var0, var2);
      Object var6 = ub[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(vb[var4], false, I1.class.getClassLoader());
            ub[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field i(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field j(Class var0, String var1, Class var2) {
      Field var3 = i(var0, var1, var2);
      if (var3 != null) {
         return var3;
      }

      Class[] var4 = var0.getInterfaces();
      if (var4 != null) {
         for (int var5 = 0; var5 < var4.length; var5++) {
            var3 = j(var4[var5], var1, var2);
            if (var3 != null) {
               return var3;
            }
         }
      }

      return null;
   }

   private static Field s(long var0, long var2) {
      int var4 = q(var0, var2);
      Object var5 = ub[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = vb[var4];
      int var7 = var6.indexOf(8);
      Class var8 = r(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = r(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = i(var12, var10, var11);
         if (var13 != null) {
            ub[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = j(var14[var15], var10, var11);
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
            var12 = r(1904981264418804L, 0L);
         }
      }
   }

   private static Method i(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method j(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = i(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      }

      Class[] var6 = var0.getInterfaces();
      if (var6 != null) {
         for (int var7 = 0; var7 < var6.length; var7++) {
            var5 = j(var6[var7], var1, var2, var3, var4);
            if (var5 != null) {
               return var5;
            }
         }
      }

      return null;
   }

   private static Method t(long var0, long var2) {
      int var4 = q(var0, var2);
      Object var5 = ub[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = vb[var4];
      int var7 = var6.indexOf(8);
      Class var8 = r(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
         var15 = r(Long.parseLong(var6.substring(var12, var17), 36), 0L);
         if (var16 < var13) {
            var14[var16] = var15;
         }

         var12 = var17 + 1;
      }

      Class var23 = var8;

      while (true) {
         Method var26 = i(var23, var10, var15, var13, var14);
         if (var26 != null) {
            ub[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = r(1904981264418804L, 0L);
            break;
         }
      }

      var23 = var8;

      while (true) {
         Class[] var27;
         if ((var27 = var23.getInterfaces()) != null) {
            for (int var18 = 0; var18 < var27.length; var18++) {
               Method var19 = j(var27[var18], var10, var15, var13, var14);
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
            var23 = r(1904981264418804L, 0L);
         }
      }
   }

   private static MethodHandle e(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 165 && var8 != 194 && var8 != 'M' && var8 != 'd') {
            var11 = t(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)ub[q(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 233) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'K') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = s(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)ub[q(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 165) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 194) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'M') {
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

   private static Object e(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = e(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite f(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("e".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/I1" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
