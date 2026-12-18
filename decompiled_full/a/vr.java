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

class vr implements QE {
   private final long Z;
   private int s;
   private long K;
   private boolean Q;
   private boolean m;
   private LM<?> v;
   private int[] y;
   private int g;
   private final List<Nn> p;
   private Io R;
   final z4 this$0;
   private static final long a = odd.CT(MethodHandles.lookup().lookupClass());
   private static final long[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[38];
   private static final String[] f = new String[38];

   vr(long var1, z4 var3, long var4) {
      var1 = a ^ var1;
      Objects.requireNonNull(var3);
      this.this$0 = var3;
      super();
      this.y = new int[a<"i">(18551, 3416130786065886942L ^ var1)];
      this.p = new ArrayList<>();
      this.Z = var4;
   }

   @Override
   public int O() {
      return this.s;
   }

   @Override
   public boolean s() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/vr.a J
      // 03: ldc2_w 113335139652119
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -7821851007702721289
      // 0b: lload 1
      // 0c: invokedynamic U (JJ)[Ljava/lang/String; bsm=a/vr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: aload 0
      // 13: aload 3
      // 14: ifnonnull 38
      // 17: getfield a/vr.v La/LM;
      // 1a: ifnull 5d
      // 1d: goto 2a
      // 20: ldc2_w -7819059804719426160
      // 23: lload 1
      // 24: invokedynamic U (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/vr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: athrow
      // 2a: aload 0
      // 2b: goto 38
      // 2e: ldc2_w -7819059804719426160
      // 31: lload 1
      // 32: invokedynamic U (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/vr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: athrow
      // 38: getfield a/vr.v La/LM;
      // 3b: ldc2_w -7821751281291808809
      // 3e: lload 1
      // 3f: invokedynamic W (Ljava/lang/Object;JJ)J bsm=a/vr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44: aload 0
      // 45: getfield a/vr.K J
      // 48: lcmp
      // 49: aload 3
      // 4a: ifnonnull 5e
      // 4d: ifne 61
      // 50: goto 5d
      // 53: ldc2_w -7819059804719426160
      // 56: lload 1
      // 57: invokedynamic U (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/vr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c: athrow
      // 5d: bipush 1
      // 5e: goto 62
      // 61: bipush 0
      // 62: ireturn
      // try (8 -> 13): 14 java/lang/IllegalArgumentException
      // try (11 -> 19): 20 java/lang/IllegalArgumentException
      // try (24 -> 34): 35 java/lang/IllegalArgumentException
   }

   void l(Object[] param1) {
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
      // 0b: dup
      // 0c: bipush 0
      // 0d: aaload
      // 0e: checkcast java/lang/Integer
      // 11: invokevirtual java/lang/Integer.intValue ()I
      // 14: istore 2
      // 15: dup
      // 16: bipush 3
      // 17: aaload
      // 18: checkcast java/lang/Integer
      // 1b: invokevirtual java/lang/Integer.intValue ()I
      // 1e: istore 5
      // 20: dup
      // 21: bipush 2
      // 22: aaload
      // 23: checkcast java/lang/Integer
      // 26: invokevirtual java/lang/Integer.intValue ()I
      // 29: istore 6
      // 2b: pop
      // 2c: getstatic a/vr.a J
      // 2f: lload 3
      // 30: lxor
      // 31: lstore 3
      // 32: lload 3
      // 33: dup2
      // 34: ldc2_w 21885706407470
      // 37: lxor
      // 38: lstore 7
      // 3a: pop2
      // 3b: ldc2_w 6388981294428575534
      // 3e: lload 3
      // 3f: invokedynamic U (JJ)[Ljava/lang/String; bsm=a/vr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44: astore 9
      // 46: bipush 3
      // 47: aload 0
      // 48: getfield a/vr.g I
      // 4b: bipush 1
      // 4c: iadd
      // 4d: imul
      // 4e: aload 9
      // 50: ifnonnull 9a
      // 53: aload 0
      // 54: lconst_1
      // 55: lload 3
      // 56: lcmp
      // 57: ifge 8f
      // 5a: getfield a/vr.y [I
      // 5d: arraylength
      // 5e: if_icmple 8d
      // 61: goto 6e
      // 64: ldc2_w 6387254192112082505
      // 67: lload 3
      // 68: invokedynamic U (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/vr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6d: athrow
      // 6e: aload 0
      // 6f: aload 0
      // 70: getfield a/vr.y [I
      // 73: bipush 2
      // 74: aload 0
      // 75: getfield a/vr.y [I
      // 78: arraylength
      // 79: imul
      // 7a: invokestatic java/util/Arrays.copyOf ([II)[I
      // 7d: putfield a/vr.y [I
      // 80: goto 8d
      // 83: ldc2_w 6387254192112082505
      // 86: lload 3
      // 87: invokedynamic U (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/vr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8c: athrow
      // 8d: bipush 3
      // 8e: aload 0
      // 8f: dup
      // 90: getfield a/vr.g I
      // 93: dup_x1
      // 94: bipush 1
      // 95: iadd
      // 96: putfield a/vr.g I
      // 99: imul
      // 9a: istore 10
      // 9c: aload 0
      // 9d: getfield a/vr.y [I
      // a0: iload 10
      // a2: iload 2
      // a3: iastore
      // a4: aload 0
      // a5: getfield a/vr.y [I
      // a8: iload 10
      // aa: bipush 1
      // ab: iadd
      // ac: iload 6
      // ae: iastore
      // af: aload 0
      // b0: getfield a/vr.y [I
      // b3: iload 10
      // b5: bipush 2
      // b6: iadd
      // b7: iload 5
      // b9: iastore
      // ba: aload 0
      // bb: lload 7
      // bd: bipush 1
      // be: anewarray 4
      // c1: dup_x2
      // c2: dup_x2
      // c3: pop
      // c4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // c7: bipush 0
      // c8: swap
      // c9: aastore
      // ca: ldc2_w 6388515807081670533
      // cd: lload 3
      // ce: invokedynamic W (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/vr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d3: return
      // try (40 -> 56): 57 java/lang/IllegalArgumentException
      // try (48 -> 71): 72 java/lang/IllegalArgumentException
   }

   void P(Object[] param1) {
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
      // 0c: getstatic a/vr.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: ldc2_w 1722064725881755746
      // 15: lload 2
      // 16: invokedynamic U (JJ)[Ljava/lang/String; bsm=a/vr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: astore 4
      // 1d: aload 0
      // 1e: aload 4
      // 20: ifnonnull 55
      // 23: getfield a/vr.Q Z
      // 26: ifne 68
      // 29: goto 36
      // 2c: ldc2_w 1722677182198272261
      // 2f: lload 2
      // 30: invokedynamic U (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/vr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: athrow
      // 36: aload 0
      // 37: sipush 2623
      // 3a: ldc2_w 1522186395350043332
      // 3d: lload 2
      // 3e: lxor
      // 3f: invokedynamic i (IJ)I bsm=a/vr.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44: putfield a/vr.Q Z
      // 47: aload 0
      // 48: goto 55
      // 4b: ldc2_w 1722677182198272261
      // 4e: lload 2
      // 4f: invokedynamic U (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/vr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54: athrow
      // 55: getfield a/vr.this$0 La/z4;
      // 58: ldc2_w 1721883873990474797
      // 5b: lload 2
      // 5c: invokedynamic Æ (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/vr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 61: aload 0
      // 62: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 67: pop
      // 68: return
      // try (16 -> 21): 22 java/lang/IllegalArgumentException
      // try (19 -> 34): 35 java/lang/IllegalArgumentException
   }

   void m(Object[] param1) {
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
      // 00c: getstatic a/vr.a J
      // 00f: lload 2
      // 010: lxor
      // 011: lstore 2
      // 012: aload 0
      // 013: sipush 23417
      // 016: ldc2_w 4845357351539546769
      // 019: lload 2
      // 01a: lxor
      // 01b: invokedynamic i (IJ)I bsm=a/vr.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 020: putfield a/vr.Q Z
      // 023: aload 0
      // 024: getfield a/vr.g I
      // 027: istore 5
      // 029: ldc2_w 6266580619492972915
      // 02c: lload 2
      // 02d: invokedynamic U (JJ)[Ljava/lang/String; bsm=a/vr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 032: aload 0
      // 033: sipush 23417
      // 036: ldc2_w 4845357351539546769
      // 039: lload 2
      // 03a: lxor
      // 03b: invokedynamic i (IJ)I bsm=a/vr.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 040: putfield a/vr.g I
      // 043: astore 4
      // 045: aload 0
      // 046: getfield a/vr.m Z
      // 049: aload 4
      // 04b: ifnonnull 0a2
      // 04e: ifeq 094
      // 051: goto 05e
      // 054: ldc2_w 6267164208501690388
      // 057: lload 2
      // 058: invokedynamic U (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/vr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05d: athrow
      // 05e: aload 0
      // 05f: lload 2
      // 060: lconst_0
      // 061: lcmp
      // 062: ifle 1f6
      // 065: sipush 23417
      // 068: ldc2_w 4845357351539546769
      // 06b: lload 2
      // 06c: lxor
      // 06d: invokedynamic i (IJ)I bsm=a/vr.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 072: putfield a/vr.m Z
      // 075: aload 4
      // 077: aload 0
      // 078: getfield a/vr.R La/Io;
      // 07b: ldc2_w 6265888390250183878
      // 07e: lload 2
      // 07f: invokedynamic W (Ljava/lang/Object;JJ)V bsm=a/vr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 084: ifnull 1ed
      // 087: goto 094
      // 08a: ldc2_w 6267164208501690388
      // 08d: lload 2
      // 08e: invokedynamic U (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/vr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 093: athrow
      // 094: bipush 0
      // 095: goto 0a2
      // 098: ldc2_w 6267164208501690388
      // 09b: lload 2
      // 09c: invokedynamic U (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/vr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a1: athrow
      // 0a2: istore 6
      // 0a4: iload 6
      // 0a6: iload 5
      // 0a8: if_icmpge 1ed
      // 0ab: bipush 3
      // 0ac: iload 6
      // 0ae: imul
      // 0af: istore 7
      // 0b1: aload 4
      // 0b3: ifnonnull 202
      // 0b6: aload 0
      // 0b7: getfield a/vr.y [I
      // 0ba: iload 7
      // 0bc: bipush 1
      // 0bd: iadd
      // 0be: iaload
      // 0bf: istore 8
      // 0c1: lload 2
      // 0c2: lconst_1
      // 0c3: lcmp
      // 0c4: iflt 123
      // 0c7: aload 4
      // 0c9: ifnonnull 123
      // 0cc: aload 0
      // 0cd: lconst_1
      // 0ce: lload 2
      // 0cf: lcmp
      // 0d0: ifge 107
      // 0d3: getfield a/vr.y [I
      // 0d6: iload 7
      // 0d8: iaload
      // 0d9: tableswitch 249 0 4 45 85 125 173 210
      // 0fc: ldc2_w 6267164208501690388
      // 0ff: lload 2
      // 100: invokedynamic U (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/vr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 105: athrow
      // 106: aload 0
      // 107: getfield a/vr.R La/Io;
      // 10a: iload 8
      // 10c: bipush 1
      // 10d: ldc2_w 6266474504246332859
      // 110: lload 2
      // 111: invokedynamic W (Ljava/lang/Object;IIJJ)V bsm=a/vr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 116: goto 123
      // 119: ldc2_w 6267164208501690388
      // 11c: lload 2
      // 11d: invokedynamic U (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/vr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 122: athrow
      // 123: aload 4
      // 125: lconst_0
      // 126: lload 2
      // 127: lcmp
      // 128: ifge 1ea
      // 12b: ifnull 1e5
      // 12e: aload 0
      // 12f: getfield a/vr.R La/Io;
      // 132: iload 8
      // 134: bipush 1
      // 135: ldc2_w 6267225805669860054
      // 138: lload 2
      // 139: invokedynamic W (Ljava/lang/Object;IIJJ)V bsm=a/vr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13e: lload 2
      // 13f: lconst_1
      // 140: lcmp
      // 141: ifle 1e8
      // 144: aload 4
      // 146: ifnull 1e5
      // 149: goto 156
      // 14c: ldc2_w 6267164208501690388
      // 14f: lload 2
      // 150: invokedynamic U (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/vr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 155: athrow
      // 156: aload 0
      // 157: getfield a/vr.R La/Io;
      // 15a: iload 8
      // 15c: aload 0
      // 15d: getfield a/vr.y [I
      // 160: iload 7
      // 162: bipush 2
      // 163: iadd
      // 164: iaload
      // 165: ldc2_w 6266249225847753568
      // 168: lload 2
      // 169: invokedynamic W (Ljava/lang/Object;IIJJ)V bsm=a/vr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16e: lload 2
      // 16f: lconst_0
      // 170: lcmp
      // 171: iflt 1e8
      // 174: aload 4
      // 176: ifnull 1e5
      // 179: goto 186
      // 17c: ldc2_w 6267164208501690388
      // 17f: lload 2
      // 180: invokedynamic U (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/vr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 185: athrow
      // 186: aload 0
      // 187: getfield a/vr.R La/Io;
      // 18a: ldc2_w 6266406160839066188
      // 18d: lload 2
      // 18e: invokedynamic W (Ljava/lang/Object;JJ)V bsm=a/vr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 193: lconst_0
      // 194: lload 2
      // 195: lcmp
      // 196: ifgt 1e8
      // 199: aload 4
      // 19b: ifnull 1e5
      // 19e: goto 1ab
      // 1a1: ldc2_w 6267164208501690388
      // 1a4: lload 2
      // 1a5: invokedynamic U (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/vr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1aa: athrow
      // 1ab: aload 0
      // 1ac: getfield a/vr.R La/Io;
      // 1af: iload 8
      // 1b1: ldc2_w 6267276931280877823
      // 1b4: lload 2
      // 1b5: invokedynamic W (Ljava/lang/Object;IJJ)V bsm=a/vr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ba: lconst_0
      // 1bb: lload 2
      // 1bc: lcmp
      // 1bd: ifgt 1e8
      // 1c0: aload 4
      // 1c2: ifnull 1e5
      // 1c5: goto 1d2
      // 1c8: ldc2_w 6267164208501690388
      // 1cb: lload 2
      // 1cc: invokedynamic U (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/vr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d1: athrow
      // 1d2: new java/lang/IllegalArgumentException
      // 1d5: dup
      // 1d6: aconst_null
      // 1d7: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 1da: athrow
      // 1db: ldc2_w 6267164208501690388
      // 1de: lload 2
      // 1df: invokedynamic U (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/vr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e4: athrow
      // 1e5: iinc 6 1
      // 1e8: aload 4
      // 1ea: ifnull 0a4
      // 1ed: ldc2_w -3145334659219466392
      // 1f0: lload 2
      // 1f1: lcmp
      // 1f2: ifgt 202
      // 1f5: aload 0
      // 1f6: getfield a/vr.R La/Io;
      // 1f9: ldc2_w 6266633464767472751
      // 1fc: lload 2
      // 1fd: invokedynamic W (Ljava/lang/Object;JJ)V bsm=a/vr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 202: return
      // try (33 -> 38): 39 java/lang/IllegalArgumentException
      // try (37 -> 61): 62 java/lang/IllegalArgumentException
      // try (43 -> 67): 68 java/lang/IllegalArgumentException
      // try (93 -> 104): 104 java/lang/IllegalArgumentException
      // try (95 -> 115): 116 java/lang/IllegalArgumentException
      // try (120 -> 139): 140 java/lang/IllegalArgumentException
      // try (126 -> 162): 163 java/lang/IllegalArgumentException
      // try (144 -> 178): 179 java/lang/IllegalArgumentException
      // try (167 -> 195): 196 java/lang/IllegalArgumentException
      // try (183 -> 205): 205 java/lang/IllegalArgumentException
   }

   @Override
   public OB S(int var1) {
      long var2 = a ^ 9226216934476L;
      long var4 = var2 ^ 94329766362224L;
      long var6 = var2 ^ 139276861973534L;
      long var8 = var2 ^ 27664726324806L;
      z4 var10000 = this.this$0;
      LH var10001 = b<"Æ">(this.this$0, -3662761658604053595L, var2);
      long var10002 = this.Z;
      Object[] var10007 = new Object[]{null, null, null, var8};
      var10007[2] = 0L;
      var10007[1] = var1;
      var10007[0] = var10002;
      long var11 = b<"W">(var10001, var10007, -3663930223732448843L, var2);
      Object[] var10004 = new Object[]{null, var4};
      var10004[0] = var11;
      Nn var10 = b<"W">(var10000, var10004, -3663668424789081581L, var2);
      this.p.add(var10);
      var10004 = new Object[]{null, var1};
      var10004[0] = var6;
      b<"W">(this, var10004, -3663875929816845978L, var2);
      return Objects.requireNonNull(b<"Æ">(var10, -3664228667512285672L, var2));
   }

   @Override
   public void Y(OB param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/vr.a J
      // 03: ldc2_w 46165591832449
      // 06: lxor
      // 07: lstore 3
      // 08: lload 3
      // 09: dup2
      // 0a: ldc2_w 104672869457875
      // 0d: lxor
      // 0e: lstore 5
      // 10: dup2
      // 11: ldc2_w 62336433835403
      // 14: lxor
      // 15: lstore 7
      // 17: pop2
      // 18: ldc2_w 8567391427113777505
      // 1b: lload 3
      // 1c: invokedynamic U (JJ)[Ljava/lang/String; bsm=a/vr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21: bipush 0
      // 22: istore 10
      // 24: astore 9
      // 26: iload 10
      // 28: aload 0
      // 29: getfield a/vr.p Ljava/util/List;
      // 2c: invokeinterface java/util/List.size ()I 1
      // 31: if_icmpge ea
      // 34: aload 0
      // 35: getfield a/vr.p Ljava/util/List;
      // 38: iload 10
      // 3a: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 3f: checkcast a/Nn
      // 42: astore 11
      // 44: aload 9
      // 46: ifnonnull e5
      // 49: aload 11
      // 4b: ldc2_w 8568989892996050389
      // 4e: lload 3
      // 4f: invokedynamic Æ (Ljava/lang/Object;JJ)La/OB; bsm=a/vr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54: aload 1
      // 55: if_acmpne e2
      // 58: goto 65
      // 5b: ldc2_w 8569031122554925062
      // 5e: lload 3
      // 5f: invokedynamic U (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/vr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 64: athrow
      // 65: aload 0
      // 66: getfield a/vr.this$0 La/z4;
      // 69: ldc2_w 8567641124539048040
      // 6c: lload 3
      // 6d: invokedynamic Æ (Ljava/lang/Object;JJ)La/LH; bsm=a/vr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 72: aload 0
      // 73: getfield a/vr.Z J
      // 76: iload 2
      // 77: aload 11
      // 79: ldc2_w 8567103405248864564
      // 7c: lload 3
      // 7d: invokedynamic Æ (Ljava/lang/Object;JJ)J bsm=a/vr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 82: lload 7
      // 84: bipush 4
      // 85: anewarray 4
      // 88: dup_x2
      // 89: dup_x2
      // 8a: pop
      // 8b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 8e: bipush 3
      // 8f: swap
      // 90: aastore
      // 91: dup_x2
      // 92: dup_x2
      // 93: pop
      // 94: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 97: bipush 2
      // 98: swap
      // 99: aastore
      // 9a: dup_x1
      // 9b: swap
      // 9c: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 9f: bipush 1
      // a0: swap
      // a1: aastore
      // a2: dup_x2
      // a3: dup_x2
      // a4: pop
      // a5: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // a8: bipush 0
      // a9: swap
      // aa: aastore
      // ab: ldc2_w 8568726418535324280
      // ae: lload 3
      // af: invokedynamic W (Ljava/lang/Object;Ljava/lang/Object;JJ)J bsm=a/vr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b4: pop2
      // b5: aload 0
      // b6: lload 5
      // b8: iload 2
      // b9: bipush 2
      // ba: anewarray 4
      // bd: dup_x1
      // be: swap
      // bf: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // c2: bipush 1
      // c3: swap
      // c4: aastore
      // c5: dup_x2
      // c6: dup_x2
      // c7: pop
      // c8: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // cb: bipush 0
      // cc: swap
      // cd: aastore
      // ce: ldc2_w 8568782015925062315
      // d1: lload 3
      // d2: invokedynamic W (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/vr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d7: return
      // d8: ldc2_w 8569031122554925062
      // db: lload 3
      // dc: invokedynamic U (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/vr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e1: athrow
      // e2: iinc 10 1
      // e5: aload 9
      // e7: ifnull 26
      // ea: new java/lang/IllegalArgumentException
      // ed: dup
      // ee: aconst_null
      // ef: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // f2: athrow
      // try (31 -> 39): 40 java/lang/IllegalArgumentException
      // try (33 -> 112): 112 java/lang/IllegalArgumentException
   }

   private void h(Object[] param1) {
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
      // 0c: getstatic a/vr.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: ldc2_w 2905958471424518096
      // 15: lload 2
      // 16: invokedynamic U (JJ)[Ljava/lang/String; bsm=a/vr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: astore 5
      // 1d: aload 0
      // 1e: aload 5
      // 20: ifnonnull 44
      // 23: getfield a/vr.v La/LM;
      // 26: ifnull 59
      // 29: goto 36
      // 2c: ldc2_w 2907676843404127927
      // 2f: lload 2
      // 30: invokedynamic U (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/vr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: athrow
      // 36: aload 0
      // 37: goto 44
      // 3a: ldc2_w 2907676843404127927
      // 3d: lload 2
      // 3e: invokedynamic U (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/vr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43: athrow
      // 44: getfield a/vr.v La/LM;
      // 47: aload 1
      // 48: bipush 1
      // 49: aaload
      // 4a: checkcast java/lang/Integer
      // 4d: invokevirtual java/lang/Integer.intValue ()I
      // 50: ldc2_w 2907041612509740035
      // 53: lload 2
      // 54: invokedynamic W (Ljava/lang/Object;IJJ)V bsm=a/vr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 59: return
      // try (16 -> 21): 22 java/lang/IllegalArgumentException
      // try (19 -> 27): 28 java/lang/IllegalArgumentException
   }

   static {
      a();
      long var0 = a ^ 52311109326870L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[3];
      int var5 = 0;
      String var6 = ",\u001eÀ@h.\u008c[P7\u001cæ\u0089\u0012Qþè\u008cEvôÀ\u00157";
      int var7 = ",\u001eÀ@h.\u008c[P7\u001cæ\u0089\u0012Qþè\u008cEvôÀ\u00157".length();
      byte var4 = 0;

      do {
         int var10001 = var4;
         var4 += 8;
         byte[] var9 = var6.substring(var10001, var4).getBytes("ISO-8859-1");
         var10001 = var5++;
         long var10 = (var9[0] & 255L) << 56
            | (var9[1] & 255L) << 48
            | (var9[2] & 255L) << 40
            | (var9[3] & 255L) << 32
            | (var9[4] & 255L) << 24
            | (var9[5] & 255L) << 16
            | (var9[6] & 255L) << 8
            | var9[7] & 255L;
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
         long var10004 = (var12[0] & 255L) << 56
            | (var12[1] & 255L) << 48
            | (var12[2] & 255L) << 40
            | (var12[3] & 255L) << 32
            | (var12[4] & 255L) << 24
            | (var12[5] & 255L) << 16
            | (var12[6] & 255L) << 8
            | var12[7] & 255L;
         byte var14 = -1;
         var8[var10001] = var10004;
      } while (var4 < var7);

      b = var8;
      c = new ConcurrentHashMap();
   }

   private static IllegalArgumentException a(IllegalArgumentException var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 5913;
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
         throw new RuntimeException("a/vr", var15);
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
         throw new RuntimeException("a/vr" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 1;
         case 1 -> 45;
         case 2 -> 63;
         case 3 -> 48;
         case 4 -> 37;
         case 5 -> 14;
         case 6 -> 25;
         case 7 -> 36;
         case 8 -> 2;
         case 9 -> 49;
         case 10 -> 40;
         case 11 -> 7;
         case 12 -> 27;
         case 13 -> 51;
         case 14 -> 19;
         case 15 -> 15;
         case 16 -> 22;
         case 17 -> 61;
         case 18 -> 32;
         case 19 -> 4;
         case 20 -> 8;
         case 21 -> 55;
         case 22 -> 44;
         case 23 -> 50;
         case 24 -> 28;
         case 25 -> 16;
         case 26 -> 26;
         case 27 -> 20;
         case 28 -> 46;
         case 29 -> 29;
         case 30 -> 52;
         case 31 -> 24;
         case 32 -> 18;
         case 33 -> 12;
         case 34 -> 42;
         case 35 -> 62;
         case 36 -> 43;
         case 37 -> 13;
         case 38 -> 3;
         case 39 -> 30;
         case 40 -> 39;
         case 41 -> 54;
         case 42 -> 59;
         case 43 -> 47;
         case 44 -> 35;
         case 45 -> 10;
         case 46 -> 53;
         case 47 -> 56;
         case 48 -> 6;
         case 49 -> 11;
         case 50 -> 34;
         case 51 -> 31;
         case 52 -> 57;
         case 53 -> 0;
         case 54 -> 23;
         case 55 -> 58;
         case 56 -> 33;
         case 57 -> 21;
         case 58 -> 5;
         case 59 -> 60;
         case 60 -> 38;
         case 61 -> 41;
         case 62 -> 9;
         default -> 17;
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
      e[0] = "\u0016%RY";
      e[1] = int.class;
      f[1] = "java/lang/Integer";
      e[2] = void.class;
      f[2] = "java/lang/Void";
      e[3] = "sdt.";
      e[4] = "\u0002\u001e8`NDw>3o_\u000b\n& hVBb";
      e[5] = "'l#\u000b";
      e[6] = "\u0003VY\u001b+-\bYHTL-\u0005RH\u001bi\u0000\u001bPZ\u0017`/\u001drW\u0019`1\u001d^@\u0014";
      e[7] = "<5mL";
      e[8] = "9\u0002R\u0003Hd'\nHL*x \u0017";
      e[9] = "9\nEx";
      e[10] = long.class;
      f[10] = "java/lang/Long";
      e[11] = "/\u0010FP";
      e[12] = "X;M\u0005";
      e[13] = "\u001aS\u0001*";
      e[14] = "33\u0005OfnF\u0013\u000e@w!'\u001d\u0005Ks{S";
      e[15] = "Bd\u000bL;w7D\u0000C*8VJ\u000bH.b\"";
      e[16] = "PbXA#1%BSN2~DLXE6$0";
      e[17] = "i!\u0005!\b}\u001c\u0001\u000e.\u00192}\u000f\u0005%\u001dh\t";
      e[18] = "f\u001fr*4Qm\u0010ceU_f\u001bg?";
      e[19] = "l\u001c/\u0016\u0007Dn^{KvyW\u000e,\u0013\u0014Y9_z\nF!n\u001dg\u000eJEfXt\u001bv";
      e[20] = "OXj\u0001a(\u001b\u001d6\u000e]*r_oJ,~\u001d\u0018-^:";
      e[21] = "\u001f+q\u0013%\fKn-\u001c\u0019\u0002\"-5\u001a#\u001cAsvIg";
      e[22] = "\u0011 ~@m2\u0000<'*}L\t)(Jr<\b'$**4\u0003$rN\"q\u00101N";
      e[23] = "\u00194Zk\u0001eW&B1:b'c]zE!Ck\u0018iP\u001d";
      e[24] = "q\u0010o0Bv%U3?~MLBib\u001ce\"\u0013?{N\u001d|O?`\u001cp4[.{~";
      e[25] = "yr)oi\u001d/xv\u007f\u000f C\"% u\u0003r`!/lb";
      e[26] = "\u0000\u001cGY\u0005\u001fN\u000e_\u0003>\u000b>K@HA[ZC\u0005[Tg";
      e[27] = "(\u0002{:\u0005j9\u001e\"P?\u0014t\u001a9\"\u0018ozE{m{";
      e[28] = "\u0004H\u001am%\u001cJZ\u00027\u001e\b:]\u0017k~\u0005J\\\u0019g\u001e\u001fH@\u0005ln\u001eFLe4f\u0015E\u001a\u0001<#\u0006P&";
      e[29] = "0?n!x_x+\u007f:\u001aH\u0000fa3hQ{h>q'";
      e[30] = "\u0016.'X8oX<?\u0002\u0003J(y I|+LqeZi\u0017";
      e[31] = "\u000f\u0003GKO`A\u0011_\u0011tI1\u0016JM\u0014yA\u0017DAtcC\u000bXJ\u0004bM\u00078\u0012\fiNQ\\\u001aIz[m";
      e[32] = "M*[edk\u0005>J~\u0006t}}Ty{9\u0016!\\xt";
      e[33] = "wz8\n|0u8lW\r<L?f\fs7 x|\u00121Upd`\u0013o97~~Q\r";
      e[34] = "\u00153J{M\r[!R!v)+&G}\u0016\u0014['Iqv\u000eY;Uz\u0006\u000fW75\"\u000e\u0004TaQ*K\u0017A]";
      e[35] = "\"{\u0018d\u0000\u0015li\u0000>;!\u001cn\u0015b[\flo\u001bn;Tdd\u00188_\\!w\r\u0004";
      e[36] = "\"wF\u00065c|4\u0015BNr\u001ddE^,xs5\u0013G~\u0000\"l\rN-{,3O\u0001N";
      e[37] = "T+z\u0012\u001dYVi.Ol\\o9y\u0017\u000eD\u0001h/\u000e\\<V*2\nPX^o!\u001fl";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4], false, vr.class.getClassLoader());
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
            var12 = b(1321037803003616L, 0L);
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
            var23 = b(1321037803003616L, 0L);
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
            var23 = b(1321037803003616L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 198 && var8 != 252 && var8 != 'S' && var8 != 199) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'W') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'U') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 198) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 252) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'S') {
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
         throw new RuntimeException("a/vr" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
