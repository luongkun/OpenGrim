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

public class Ck {
   private static final int j;
   private static final int h;
   private static final int k;
   private static final int y;
   private final int[] n;
   private long[] z;
   private long[] i;
   private int[] T;
   private int F;
   private static final long a = odd.XO(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final ConcurrentMap f;
   private static final Map g;
   private static final long l;
   private static final Object[] m = new Object[10];
   private static final String[] o = new String[10];

   public Ck() {
      long var1 = a ^ 41775630389926L;
      super();
      this.n = new int[b<"o">(12488, 6891772731174147231L ^ var1)];
      this.z = new long[b<"o">(12488, 6891772731174147231L ^ var1)];
      this.i = new long[b<"o">(12488, 6891772731174147231L ^ var1)];
      this.T = new int[b<"o">(12488, 6891772731174147231L ^ var1)];
   }

   void B(Object[] param1) {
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
      // 04: checkcast java/lang/Integer
      // 07: invokevirtual java/lang/Integer.intValue ()I
      // 0a: istore 2
      // 0b: dup
      // 0c: bipush 1
      // 0d: aaload
      // 0e: checkcast java/lang/Long
      // 11: invokevirtual java/lang/Long.longValue ()J
      // 14: lstore 3
      // 15: pop
      // 16: getstatic a/Ck.a J
      // 19: lload 3
      // 1a: lxor
      // 1b: lstore 3
      // 1c: ldc2_w -1430130746725047729
      // 1f: lload 3
      // 20: invokedynamic U (JJ)[La/AY; bsm=a/Ck.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25: astore 5
      // 27: aload 0
      // 28: aload 5
      // 2a: ifnonnull 65
      // 2d: getfield a/Ck.z [J
      // 30: arraylength
      // 31: iload 2
      // 32: if_icmpge 64
      // 35: goto 42
      // 38: ldc2_w -1430059999615690819
      // 3b: lload 3
      // 3c: invokedynamic U (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ck.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41: athrow
      // 42: aload 0
      // 43: iload 2
      // 44: newarray 11
      // 46: putfield a/Ck.z [J
      // 49: aload 0
      // 4a: iload 2
      // 4b: newarray 11
      // 4d: putfield a/Ck.i [J
      // 50: aload 0
      // 51: iload 2
      // 52: newarray 10
      // 54: putfield a/Ck.T [I
      // 57: goto 64
      // 5a: ldc2_w -1430059999615690819
      // 5d: lload 3
      // 5e: invokedynamic U (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ck.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 63: athrow
      // 64: aload 0
      // 65: sipush 27074
      // 68: ldc2_w 8094533558136161867
      // 6b: lload 3
      // 6c: lxor
      // 6d: invokedynamic o (IJ)I bsm=a/Ck.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 72: putfield a/Ck.F I
      // 75: return
      // try (22 -> 29): 30 a/Pl
      // try (25 -> 46): 47 a/Pl
   }

   void r(Object[] param1) {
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
      // 004: checkcast java/lang/Integer
      // 007: invokevirtual java/lang/Integer.intValue ()I
      // 00a: istore 6
      // 00c: dup
      // 00d: bipush 0
      // 00e: aaload
      // 00f: checkcast java/lang/Double
      // 012: invokevirtual java/lang/Double.doubleValue ()D
      // 015: dstore 2
      // 016: dup
      // 017: bipush 2
      // 018: aaload
      // 019: checkcast java/lang/Long
      // 01c: invokevirtual java/lang/Long.longValue ()J
      // 01f: lstore 4
      // 021: pop
      // 022: getstatic a/Ck.a J
      // 025: lload 4
      // 027: lxor
      // 028: lstore 4
      // 02a: ldc2_w -4833430506955033980
      // 02d: lload 4
      // 02f: invokedynamic U (JJ)[La/AY; bsm=a/Ck.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 034: astore 7
      // 036: getstatic a/Ck.E Z
      // 039: aload 7
      // 03b: ifnonnull 0c1
      // 03e: ifne 0bc
      // 041: goto 04f
      // 044: ldc2_w -4833352817847105674
      // 047: lload 4
      // 049: invokedynamic U (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ck.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04e: athrow
      // 04f: aload 0
      // 050: getfield a/Ck.F I
      // 053: aload 7
      // 055: ifnonnull 0c1
      // 058: goto 066
      // 05b: ldc2_w -4833352817847105674
      // 05e: lload 4
      // 060: invokedynamic U (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ck.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 065: athrow
      // 066: aload 0
      // 067: getfield a/Ck.z [J
      // 06a: arraylength
      // 06b: if_icmplt 0bc
      // 06e: goto 07c
      // 071: ldc2_w -4833352817847105674
      // 074: lload 4
      // 076: invokedynamic U (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ck.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07b: athrow
      // 07c: new java/lang/AssertionError
      // 07f: dup
      // 080: aload 0
      // 081: getfield a/Ck.F I
      // 084: aload 0
      // 085: getfield a/Ck.z [J
      // 088: arraylength
      // 089: sipush 8071
      // 08c: ldc2_w 2970692632184549365
      // 08f: lload 4
      // 091: lxor
      // 092: invokedynamic r (IJ)Ljava/lang/String; bsm=a/Ck.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 097: dup_x2
      // 098: pop
      // 099: sipush 23032
      // 09c: ldc2_w 6815102800460523915
      // 09f: lload 4
      // 0a1: lxor
      // 0a2: invokedynamic r (IJ)Ljava/lang/String; bsm=a/Ck.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a7: swap
      // 0a8: invokedynamic makeConcatWithConstants (Ljava/lang/String;ILjava/lang/String;I)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001\u0001\u0001" ]
      // 0ad: invokespecial java/lang/AssertionError.<init> (Ljava/lang/Object;)V
      // 0b0: athrow
      // 0b1: ldc2_w -4833352817847105674
      // 0b4: lload 4
      // 0b6: invokedynamic U (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ck.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bb: athrow
      // 0bc: dload 2
      // 0bd: d2f
      // 0be: invokestatic java/lang/Float.floatToRawIntBits (F)I
      // 0c1: istore 8
      // 0c3: iload 8
      // 0c5: aload 7
      // 0c7: ifnonnull 0ef
      // 0ca: ifge 0ed
      // 0cd: goto 0db
      // 0d0: ldc2_w -4833352817847105674
      // 0d3: lload 4
      // 0d5: invokedynamic U (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ck.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0da: athrow
      // 0db: iload 8
      // 0dd: bipush -1
      // 0de: ixor
      // 0df: goto 0fe
      // 0e2: ldc2_w -4833352817847105674
      // 0e5: lload 4
      // 0e7: invokedynamic U (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ck.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ec: athrow
      // 0ed: iload 8
      // 0ef: sipush 30816
      // 0f2: ldc2_w 3808036354799437601
      // 0f5: lload 4
      // 0f7: lxor
      // 0f8: invokedynamic o (IJ)I bsm=a/Ck.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fd: ior
      // 0fe: istore 9
      // 100: aload 0
      // 101: getfield a/Ck.z [J
      // 104: aload 0
      // 105: dup
      // 106: getfield a/Ck.F I
      // 109: dup_x1
      // 10a: bipush 1
      // 10b: iadd
      // 10c: putfield a/Ck.F I
      // 10f: iload 9
      // 111: i2l
      // 112: getstatic a/Ck.l J
      // 115: land
      // 116: sipush 23380
      // 119: ldc2_w 5082985810569733148
      // 11c: lload 4
      // 11e: lxor
      // 11f: invokedynamic o (IJ)I bsm=a/Ck.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 124: lshl
      // 125: iload 6
      // 127: i2l
      // 128: lor
      // 129: lastore
      // 12a: return
      // try (28 -> 32): 33 a/Pl
      // try (31 -> 41): 42 a/Pl
      // try (37 -> 50): 51 a/Pl
      // try (46 -> 78): 78 a/Pl
      // try (86 -> 90): 91 a/Pl
      // try (89 -> 99): 99 a/Pl
   }

   int[] a(Object[] param1) {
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
      // 00c: getstatic a/Ck.a J
      // 00f: lload 2
      // 010: lxor
      // 011: lstore 2
      // 012: lload 2
      // 013: dup2
      // 014: ldc2_w 83730265000268
      // 017: lxor
      // 018: lstore 4
      // 01a: pop2
      // 01b: ldc2_w -433691023548745837
      // 01e: lload 2
      // 01f: invokedynamic U (JJ)[La/AY; bsm=a/Ck.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 024: aload 0
      // 025: getfield a/Ck.z [J
      // 028: astore 7
      // 02a: astore 6
      // 02c: aload 0
      // 02d: getfield a/Ck.i [J
      // 030: astore 8
      // 032: bipush 0
      // 033: istore 9
      // 035: iload 9
      // 037: bipush 4
      // 038: if_icmpge 215
      // 03b: sipush 23380
      // 03e: ldc2_w 5082989985996300555
      // 041: lload 2
      // 042: lxor
      // 043: invokedynamic o (IJ)I bsm=a/Ck.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 048: iload 9
      // 04a: ldc2_w 8331925361014032432
      // 04d: lload 2
      // 04e: lcmp
      // 04f: ifle 226
      // 052: sipush 2506
      // 055: ldc2_w 4954025526863704987
      // 058: lload 2
      // 059: lxor
      // 05a: invokedynamic o (IJ)I bsm=a/Ck.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05f: imul
      // 060: iadd
      // 061: istore 10
      // 063: aload 6
      // 065: ifnonnull 220
      // 068: aload 0
      // 069: getfield a/Ck.n [I
      // 06c: bipush 0
      // 06d: invokestatic java/util/Arrays.fill ([II)V
      // 070: bipush 0
      // 071: istore 11
      // 073: iload 11
      // 075: aload 0
      // 076: getfield a/Ck.F I
      // 079: if_icmpge 0dd
      // 07c: aload 0
      // 07d: getfield a/Ck.n [I
      // 080: aload 7
      // 082: iload 11
      // 084: lload 2
      // 085: ldc2_w 2472421190917992393
      // 088: lcmp
      // 089: ifgt 0e4
      // 08c: aload 6
      // 08e: ifnonnull 0e4
      // 091: laload
      // 092: lload 4
      // 094: iload 10
      // 096: bipush 3
      // 097: anewarray 4
      // 09a: dup_x1
      // 09b: swap
      // 09c: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 09f: bipush 2
      // 0a0: swap
      // 0a1: aastore
      // 0a2: dup_x2
      // 0a3: dup_x2
      // 0a4: pop
      // 0a5: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0a8: bipush 1
      // 0a9: swap
      // 0aa: aastore
      // 0ab: dup_x2
      // 0ac: dup_x2
      // 0ad: pop
      // 0ae: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0b1: bipush 0
      // 0b2: swap
      // 0b3: aastore
      // 0b4: ldc2_w -434335435591065451
      // 0b7: lload 2
      // 0b8: invokedynamic U (Ljava/lang/Object;JJ)I bsm=a/Ck.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bd: dup2
      // 0be: iaload
      // 0bf: bipush 1
      // 0c0: iadd
      // 0c1: iastore
      // 0c2: aload 6
      // 0c4: iinc 11 1
      // 0c7: ifnull 073
      // 0ca: lconst_1
      // 0cb: lload 2
      // 0cc: lcmp
      // 0cd: ifgt 07c
      // 0d0: goto 0dd
      // 0d3: ldc2_w -433621101878820255
      // 0d6: lload 2
      // 0d7: invokedynamic U (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ck.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dc: athrow
      // 0dd: aload 0
      // 0de: getfield a/Ck.n [I
      // 0e1: aload 7
      // 0e3: bipush 0
      // 0e4: laload
      // 0e5: lload 4
      // 0e7: iload 10
      // 0e9: bipush 3
      // 0ea: anewarray 4
      // 0ed: dup_x1
      // 0ee: swap
      // 0ef: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0f2: bipush 2
      // 0f3: swap
      // 0f4: aastore
      // 0f5: dup_x2
      // 0f6: dup_x2
      // 0f7: pop
      // 0f8: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0fb: bipush 1
      // 0fc: swap
      // 0fd: aastore
      // 0fe: dup_x2
      // 0ff: dup_x2
      // 100: pop
      // 101: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 104: bipush 0
      // 105: swap
      // 106: aastore
      // 107: ldc2_w -434335435591065451
      // 10a: lload 2
      // 10b: invokedynamic U (Ljava/lang/Object;JJ)I bsm=a/Ck.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 110: iaload
      // 111: aload 6
      // 113: ifnonnull 146
      // 116: aload 0
      // 117: getfield a/Ck.F I
      // 11a: if_icmpne 142
      // 11d: goto 12a
      // 120: ldc2_w -433621101878820255
      // 123: lload 2
      // 124: invokedynamic U (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ck.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 129: athrow
      // 12a: aload 6
      // 12c: lload 2
      // 12d: lconst_1
      // 12e: lcmp
      // 12f: iflt 212
      // 132: ifnull 20d
      // 135: goto 142
      // 138: ldc2_w -433621101878820255
      // 13b: lload 2
      // 13c: invokedynamic U (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ck.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 141: athrow
      // 142: bipush 0
      // 143: istore 11
      // 145: bipush 0
      // 146: istore 12
      // 148: iload 12
      // 14a: sipush 12488
      // 14d: ldc2_w 6891740154185222806
      // 150: lload 2
      // 151: lxor
      // 152: invokedynamic o (IJ)I bsm=a/Ck.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 157: if_icmpge 186
      // 15a: aload 0
      // 15b: getfield a/Ck.n [I
      // 15e: iload 12
      // 160: iaload
      // 161: lload 2
      // 162: lconst_0
      // 163: lcmp
      // 164: iflt 191
      // 167: istore 13
      // 169: aload 6
      // 16b: aload 0
      // 16c: getfield a/Ck.n [I
      // 16f: iload 12
      // 171: iload 11
      // 173: iastore
      // 174: ifnonnull 18f
      // 177: iload 11
      // 179: iload 13
      // 17b: iadd
      // 17c: istore 11
      // 17e: aload 6
      // 180: iinc 12 1
      // 183: ifnull 148
      // 186: lconst_1
      // 187: lload 2
      // 188: lcmp
      // 189: ifgt 18f
      // 18c: bipush 0
      // 18d: istore 12
      // 18f: iload 12
      // 191: aload 0
      // 192: getfield a/Ck.F I
      // 195: if_icmpge 201
      // 198: aload 7
      // 19a: iload 12
      // 19c: laload
      // 19d: lstore 13
      // 19f: lconst_1
      // 1a0: lload 2
      // 1a1: lcmp
      // 1a2: ifgt 1e6
      // 1a5: aload 8
      // 1a7: aload 6
      // 1a9: ifnonnull 203
      // 1ac: aload 0
      // 1ad: getfield a/Ck.n [I
      // 1b0: lload 13
      // 1b2: lload 4
      // 1b4: iload 10
      // 1b6: bipush 3
      // 1b7: anewarray 4
      // 1ba: dup_x1
      // 1bb: swap
      // 1bc: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1bf: bipush 2
      // 1c0: swap
      // 1c1: aastore
      // 1c2: dup_x2
      // 1c3: dup_x2
      // 1c4: pop
      // 1c5: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1c8: bipush 1
      // 1c9: swap
      // 1ca: aastore
      // 1cb: dup_x2
      // 1cc: dup_x2
      // 1cd: pop
      // 1ce: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1d1: bipush 0
      // 1d2: swap
      // 1d3: aastore
      // 1d4: ldc2_w -434335435591065451
      // 1d7: lload 2
      // 1d8: invokedynamic U (Ljava/lang/Object;JJ)I bsm=a/Ck.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1dd: dup2
      // 1de: iaload
      // 1df: dup_x2
      // 1e0: bipush 1
      // 1e1: iadd
      // 1e2: iastore
      // 1e3: lload 13
      // 1e5: lastore
      // 1e6: aload 6
      // 1e8: iinc 12 1
      // 1eb: ifnull 18f
      // 1ee: lload 2
      // 1ef: lconst_0
      // 1f0: lcmp
      // 1f1: iflt 201
      // 1f4: goto 201
      // 1f7: ldc2_w -433621101878820255
      // 1fa: lload 2
      // 1fb: invokedynamic U (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ck.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 200: athrow
      // 201: aload 7
      // 203: astore 12
      // 205: aload 8
      // 207: astore 7
      // 209: aload 12
      // 20b: astore 8
      // 20d: iinc 9 1
      // 210: aload 6
      // 212: ifnull 035
      // 215: lload 2
      // 216: ldc2_w 8368564135453796042
      // 219: lcmp
      // 21a: ifgt 220
      // 21d: bipush 0
      // 21e: istore 9
      // 220: iload 9
      // 222: aload 0
      // 223: getfield a/Ck.F I
      // 226: if_icmpge 265
      // 229: aload 0
      // 22a: aload 6
      // 22c: ifnonnull 266
      // 22f: goto 23c
      // 232: ldc2_w -433621101878820255
      // 235: lload 2
      // 236: invokedynamic U (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ck.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23b: athrow
      // 23c: getfield a/Ck.T [I
      // 23f: iload 9
      // 241: aload 7
      // 243: iload 9
      // 245: laload
      // 246: l2i
      // 247: iastore
      // 248: aload 6
      // 24a: iinc 9 1
      // 24d: ifnull 220
      // 250: ldc2_w 2114171835311575450
      // 253: lload 2
      // 254: lcmp
      // 255: iflt 220
      // 258: goto 265
      // 25b: ldc2_w -433621101878820255
      // 25e: lload 2
      // 25f: invokedynamic U (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ck.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 264: athrow
      // 265: aload 0
      // 266: getfield a/Ck.T [I
      // 269: areturn
      // try (63 -> 109): 114 a/Pl
      // try (122 -> 156): 157 a/Pl
      // try (153 -> 167): 168 a/Pl
      // try (224 -> 268): 273 a/Pl
      // try (292 -> 299): 300 a/Pl
      // try (296 -> 314): 319 a/Pl
   }

   private static int z(Object[] var0) {
      long var2 = (Long)var0[0];
      long var4 = (Long)var0[1];
      int var1 = (Integer)var0[2];
      var4 = a ^ var4;
      return (int)(var2 >>> var1) & b<"o">(11073, 2146911605421239567L ^ var4);
   }

   static {
      a();
      long var16 = a ^ 64885521606825L;
      Cipher var18;
      Cipher var10000 = var18 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var16 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var19 = 1; var19 < 8; var19++) {
         var10003[var19] = (byte)(var16 << var19 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var25 = new String[2];
      int var23 = 0;
      String var22 = "ð\u0098W\n\u000bÛ\"¥/Çyó\u0018tñî\u0006®÷\u0006·\u0013¨´òJjÕ\u0099E\u001cÁ¸rìÂ«W¡\u0085åB\u0015m\u001bo\u0092h\u0010H\u007fzî\u008bð¤u1&¸M%£?½";
      int var24 = "ð\u0098W\n\u000bÛ\"¥/Çyó\u0018tñî\u0006®÷\u0006·\u0013¨´òJjÕ\u0099E\u001cÁ¸rìÂ«W¡\u0085åB\u0015m\u001bo\u0092h\u0010H\u007fzî\u008bð¤u1&¸M%£?½"
         .length();
      char var21 = '0';
      int var20 = -1;

      while (true) {
         byte[] var26 = var18.doFinal(var22.substring(++var20, var20 + var21).getBytes("ISO-8859-1"));
         String var39 = a(var26).intern();
         int var10001 = -1;
         var25[var23++] = var39;
         if ((var20 += var21) >= var24) {
            b = var25;
            c = new ConcurrentHashMap();
            g = new HashMap(13);
            Cipher var5;
            var10000 = var5 = Cipher.getInstance("DES/CBC/NoPadding");
            var10002 = SecretKeyFactory.getInstance("DES");
            var10003 = new byte[]{(byte)(var16 >>> 56), 0, 0, 0, 0, 0, 0, 0};

            for (int var6 = 1; var6 < 8; var6++) {
               var10003[var6] = (byte)(var16 << var6 * 8 >>> 56);
            }

            var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
            long[] var11 = new long[10];
            int var8 = 0;
            String var9 = "\u0016ÇßÃ9c¶GødIÈª¢>\u0093\u009ayOßpè.-iåf]¾ õ{GK\u001cB\u0080ÎMò¥)\u0018ä[ Ã`Á÷H¼ò¡+\u0018OfRï\u0012d¬©";
            int var10 = "\u0016ÇßÃ9c¶GødIÈª¢>\u0093\u009ayOßpè.-iåf]¾ õ{GK\u001cB\u0080ÎMò¥)\u0018ä[ Ã`Á÷H¼ò¡+\u0018OfRï\u0012d¬©".length();
            byte var7 = 0;

            label59:
            while (true) {
               var10001 = var7;
               var7 += 8;
               byte[] var12 = var9.substring(var10001, var7).getBytes("ISO-8859-1");
               long[] var31 = var11;
               var10001 = var8++;
               long var42 = (var12[0] & 255L) << 56
                  | (var12[1] & 255L) << 48
                  | (var12[2] & 255L) << 40
                  | (var12[3] & 255L) << 32
                  | (var12[4] & 255L) << 24
                  | (var12[5] & 255L) << 16
                  | (var12[6] & 255L) << 8
                  | var12[7] & 255L;
               byte var47 = -1;

               while (true) {
                  long var13 = var42;
                  byte[] var15 = var5.doFinal(
                     new byte[]{
                        (byte)(var13 >>> 56),
                        (byte)(var13 >>> 48),
                        (byte)(var13 >>> 40),
                        (byte)(var13 >>> 32),
                        (byte)(var13 >>> 24),
                        (byte)(var13 >>> 16),
                        (byte)(var13 >>> 8),
                        (byte)var13
                     }
                  );
                  long var50 = (var15[0] & 255L) << 56
                     | (var15[1] & 255L) << 48
                     | (var15[2] & 255L) << 40
                     | (var15[3] & 255L) << 32
                     | (var15[4] & 255L) << 24
                     | (var15[5] & 255L) << 16
                     | (var15[6] & 255L) << 8
                     | var15[7] & 255L;
                  switch (var47) {
                     case 0:
                        var31[var10001] = var50;
                        if (var7 >= var10) {
                           e = var11;
                           f = new ConcurrentHashMap();
                           k = b<"o">(23835, var16 ^ 5120787695260123981L);
                           y = b<"o">(22318, var16 ^ 6031716402586536319L);
                           j = b<"o">(17589, var16 ^ 2113703303760370400L);
                           h = b<"o">(28054, var16 ^ 8922751785055843266L);
                           Cipher var0;
                           var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                           var10002 = SecretKeyFactory.getInstance("DES");
                           var10003 = new byte[]{(byte)(var16 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                           for (int var1 = 1; var1 < 8; var1++) {
                              var10003[var1] = (byte)(var16 << var1 * 8 >>> 56);
                           }

                           var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                           long var2 = 2443072039586832587L;
                           byte[] var4 = var0.doFinal(
                              new byte[]{
                                 (byte)(var2 >>> 56),
                                 (byte)(var2 >>> 48),
                                 (byte)(var2 >>> 40),
                                 (byte)(var2 >>> 32),
                                 (byte)(var2 >>> 24),
                                 (byte)(var2 >>> 16),
                                 (byte)(var2 >>> 8),
                                 (byte)var2
                              }
                           );
                           long var45 = (var4[0] & 255L) << 56
                              | (var4[1] & 255L) << 48
                              | (var4[2] & 255L) << 40
                              | (var4[3] & 255L) << 32
                              | (var4[4] & 255L) << 24
                              | (var4[5] & 255L) << 16
                              | (var4[6] & 255L) << 8
                              | var4[7] & 255L;
                           byte var38 = -1;
                           l = var45;

                           label42: {
                              try {
                                 if (!Ck.class.desiredAssertionStatus()) {
                                    var33 = true;
                                    break label42;
                                 }
                              } catch (Pl var27) {
                                 throw a(var27);
                              }

                              var33 = false;
                           }

                           E = var33;
                           return;
                        }
                        break;
                     default:
                        var31[var10001] = var50;
                        if (var7 < var10) {
                           continue label59;
                        }

                        var9 = "\u0091x\\Û\u001bþ\u001fýB>Û\u0090¤¬\u0082\u00ad";
                        var10 = "\u0091x\\Û\u001bþ\u001fýB>Û\u0090¤¬\u0082\u00ad".length();
                        var7 = 0;
                  }

                  byte var37 = var7;
                  var7 += 8;
                  var12 = var9.substring(var37, var7).getBytes("ISO-8859-1");
                  var31 = var11;
                  var10001 = var8++;
                  var42 = (var12[0] & 255L) << 56
                     | (var12[1] & 255L) << 48
                     | (var12[2] & 255L) << 40
                     | (var12[3] & 255L) << 32
                     | (var12[4] & 255L) << 24
                     | (var12[5] & 255L) << 16
                     | (var12[6] & 255L) << 8
                     | var12[7] & 255L;
                  var47 = 0;
               }
            }
         }

         var21 = var22.charAt(var20);
      }
   }

   private static Pl a(Pl var0) {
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 19613;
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
         throw new RuntimeException("a/Ck", var11);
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
         throw new RuntimeException("a/Ck" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 17326;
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
         throw new RuntimeException("a/Ck", var15);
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
         throw new RuntimeException("a/Ck" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (o[var4] != null) {
         return var4;
      }

      Object var5 = m[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 46;
         case 1 -> 54;
         case 2 -> 51;
         case 3 -> 33;
         case 4 -> 53;
         case 5 -> 10;
         case 6 -> 18;
         case 7 -> 8;
         case 8 -> 62;
         case 9 -> 15;
         case 10 -> 7;
         case 11 -> 0;
         case 12 -> 13;
         case 13 -> 14;
         case 14 -> 43;
         case 15 -> 38;
         case 16 -> 61;
         case 17 -> 57;
         case 18 -> 11;
         case 19 -> 49;
         case 20 -> 50;
         case 21 -> 28;
         case 22 -> 39;
         case 23 -> 56;
         case 24 -> 22;
         case 25 -> 35;
         case 26 -> 5;
         case 27 -> 25;
         case 28 -> 41;
         case 29 -> 24;
         case 30 -> 42;
         case 31 -> 19;
         case 32 -> 37;
         case 33 -> 1;
         case 34 -> 32;
         case 35 -> 48;
         case 36 -> 27;
         case 37 -> 3;
         case 38 -> 63;
         case 39 -> 40;
         case 40 -> 34;
         case 41 -> 20;
         case 42 -> 26;
         case 43 -> 47;
         case 44 -> 23;
         case 45 -> 36;
         case 46 -> 4;
         case 47 -> 16;
         case 48 -> 44;
         case 49 -> 9;
         case 50 -> 58;
         case 51 -> 2;
         case 52 -> 31;
         case 53 -> 60;
         case 54 -> 52;
         case 55 -> 12;
         case 56 -> 17;
         case 57 -> 55;
         case 58 -> 59;
         case 59 -> 21;
         case 60 -> 30;
         case 61 -> 6;
         case 62 -> 29;
         default -> 45;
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

      o[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      m[0] = "A\u0001\u0005F";
      m[1] = "_;\u0010\u0010";
      m[2] = "n~\t\u0001";
      m[3] = "\u0016\tjgpbv";
      m[4] = "$\u000bbJY\u0002Q+iEHM0%bNL\u0017D";
      m[5] = int.class;
      o[5] = "java/lang/Integer";
      m[6] = "_r\u001c\u000e+2T}\rAJ<_v\t\u001b";
      m[7] = "VrpW\u001e\u0003_t\u000b\u001a.SJ/f\u0019SW\u0017qzh\u0015\u0015UveQAVC/\u000b";
      m[8] = "s[0L\u001eUwZuTaZJ\u0010&X[EpS:K\u000b?";
      m[9] = ">s\u000fR\u0006<7ut\u00046n#x\u0014TRn+\"\u000bm\u000f;%rM\t\u000f3\u007fmt";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = m[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(o[var4], false, Ck.class.getClassLoader());
            m[var4] = var5;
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
      Object var5 = m[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = o[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            m[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  m[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(446132979008609L, 0L);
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
      Object var5 = m[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = o[var4];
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
            m[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(446132979008609L, 0L);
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
                  m[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(446132979008609L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 238 && var8 != 203 && var8 != '$' && var8 != 206) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)m[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'L') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'U') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)m[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 238) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 203) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == '$') {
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
         throw new RuntimeException("a/Ck" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
