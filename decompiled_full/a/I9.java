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

public class I9 {
   private static final int n;
   private CJ2[] N = new CJ2[4];
   private @Nullable CJ2[] W = new CJ2[4];
   private CJ2[][] R = new CJ2[4][];
   private int[] z = new int[4];
   private int C;
   private static final long a = odd.FW(MethodHandles.lookup().lookupClass());
   private static final String b;
   private static final long[] c;
   private static final ConcurrentMap d;
   private static final Map e;
   private static final Object[] f = new Object[12];
   private static final String[] g = new String[12];

   int F(Object[] var1) {
      return this.C;
   }

   CJ2 x(Object[] param1) {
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
      // 0c: getstatic a/I9.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: ldc2_w 3199063193700921101
      // 15: lload 2
      // 16: invokedynamic T (JJ)Z bsm=a/I9.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: istore 4
      // 1d: getstatic a/I9.w Z
      // 20: iload 4
      // 22: ifne 58
      // 25: ifne 70
      // 28: goto 35
      // 2b: ldc2_w 3199450587808407335
      // 2e: lload 2
      // 2f: invokedynamic T (Ljava/lang/Object;JJ)La/Pl; bsm=a/I9.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34: athrow
      // 35: aload 0
      // 36: iload 4
      // 38: ifne 71
      // 3b: goto 48
      // 3e: ldc2_w 3199450587808407335
      // 41: lload 2
      // 42: invokedynamic T (Ljava/lang/Object;JJ)La/Pl; bsm=a/I9.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47: athrow
      // 48: getfield a/I9.C I
      // 4b: goto 58
      // 4e: ldc2_w 3199450587808407335
      // 51: lload 2
      // 52: invokedynamic T (Ljava/lang/Object;JJ)La/Pl; bsm=a/I9.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57: athrow
      // 58: ifgt 70
      // 5b: new java/lang/AssertionError
      // 5e: dup
      // 5f: getstatic a/I9.b Ljava/lang/String;
      // 62: invokespecial java/lang/AssertionError.<init> (Ljava/lang/Object;)V
      // 65: athrow
      // 66: ldc2_w 3199450587808407335
      // 69: lload 2
      // 6a: invokedynamic T (Ljava/lang/Object;JJ)La/Pl; bsm=a/I9.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6f: athrow
      // 70: aload 0
      // 71: getfield a/I9.N [La/CJ2;
      // 74: aload 0
      // 75: getfield a/I9.C I
      // 78: bipush 1
      // 79: isub
      // 7a: aaload
      // 7b: areturn
      // try (16 -> 20): 21 a/Pl
      // try (19 -> 28): 29 a/Pl
      // try (25 -> 34): 35 a/Pl
      // try (39 -> 45): 45 a/Pl
   }

   @Nullable CJ2 b(Object[] param1) {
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
      // 0c: getstatic a/I9.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: ldc2_w -2877501284614595719
      // 15: lload 2
      // 16: invokedynamic T (JJ)Z bsm=a/I9.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: istore 4
      // 1d: getstatic a/I9.w Z
      // 20: iload 4
      // 22: ifne 58
      // 25: ifne 70
      // 28: goto 35
      // 2b: ldc2_w -2876973818738578605
      // 2e: lload 2
      // 2f: invokedynamic T (Ljava/lang/Object;JJ)La/Pl; bsm=a/I9.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34: athrow
      // 35: aload 0
      // 36: iload 4
      // 38: ifne 71
      // 3b: goto 48
      // 3e: ldc2_w -2876973818738578605
      // 41: lload 2
      // 42: invokedynamic T (Ljava/lang/Object;JJ)La/Pl; bsm=a/I9.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47: athrow
      // 48: getfield a/I9.C I
      // 4b: goto 58
      // 4e: ldc2_w -2876973818738578605
      // 51: lload 2
      // 52: invokedynamic T (Ljava/lang/Object;JJ)La/Pl; bsm=a/I9.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57: athrow
      // 58: ifgt 70
      // 5b: new java/lang/AssertionError
      // 5e: dup
      // 5f: getstatic a/I9.b Ljava/lang/String;
      // 62: invokespecial java/lang/AssertionError.<init> (Ljava/lang/Object;)V
      // 65: athrow
      // 66: ldc2_w -2876973818738578605
      // 69: lload 2
      // 6a: invokedynamic T (Ljava/lang/Object;JJ)La/Pl; bsm=a/I9.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6f: athrow
      // 70: aload 0
      // 71: getfield a/I9.W [La/CJ2;
      // 74: aload 0
      // 75: getfield a/I9.C I
      // 78: bipush 1
      // 79: isub
      // 7a: aaload
      // 7b: areturn
      // try (16 -> 20): 21 a/Pl
      // try (19 -> 28): 29 a/Pl
      // try (25 -> 34): 35 a/Pl
      // try (39 -> 45): 45 a/Pl
   }

   CJ2[] n(Object[] param1) {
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
      // 0c: getstatic a/I9.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: ldc2_w -6029127154225478170
      // 15: lload 2
      // 16: invokedynamic T (JJ)Z bsm=a/I9.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: istore 4
      // 1d: getstatic a/I9.w Z
      // 20: iload 4
      // 22: ifeq 58
      // 25: ifne 70
      // 28: goto 35
      // 2b: ldc2_w -6028196702892286186
      // 2e: lload 2
      // 2f: invokedynamic T (Ljava/lang/Object;JJ)La/Pl; bsm=a/I9.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34: athrow
      // 35: aload 0
      // 36: iload 4
      // 38: ifeq 71
      // 3b: goto 48
      // 3e: ldc2_w -6028196702892286186
      // 41: lload 2
      // 42: invokedynamic T (Ljava/lang/Object;JJ)La/Pl; bsm=a/I9.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47: athrow
      // 48: getfield a/I9.C I
      // 4b: goto 58
      // 4e: ldc2_w -6028196702892286186
      // 51: lload 2
      // 52: invokedynamic T (Ljava/lang/Object;JJ)La/Pl; bsm=a/I9.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57: athrow
      // 58: ifgt 70
      // 5b: new java/lang/AssertionError
      // 5e: dup
      // 5f: getstatic a/I9.b Ljava/lang/String;
      // 62: invokespecial java/lang/AssertionError.<init> (Ljava/lang/Object;)V
      // 65: athrow
      // 66: ldc2_w -6028196702892286186
      // 69: lload 2
      // 6a: invokedynamic T (Ljava/lang/Object;JJ)La/Pl; bsm=a/I9.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6f: athrow
      // 70: aload 0
      // 71: getfield a/I9.R [[La/CJ2;
      // 74: aload 0
      // 75: getfield a/I9.C I
      // 78: bipush 1
      // 79: isub
      // 7a: aaload
      // 7b: areturn
      // try (16 -> 20): 21 a/Pl
      // try (19 -> 28): 29 a/Pl
      // try (25 -> 34): 35 a/Pl
      // try (39 -> 45): 45 a/Pl
   }

   int s(Object[] param1) {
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
      // 0c: getstatic a/I9.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: ldc2_w 4574346135176746697
      // 15: lload 2
      // 16: invokedynamic T (JJ)Z bsm=a/I9.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: istore 4
      // 1d: getstatic a/I9.w Z
      // 20: iload 4
      // 22: ifeq 7b
      // 25: ifne 70
      // 28: goto 35
      // 2b: ldc2_w 4573652087601237049
      // 2e: lload 2
      // 2f: invokedynamic T (Ljava/lang/Object;JJ)La/Pl; bsm=a/I9.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34: athrow
      // 35: aload 0
      // 36: iload 4
      // 38: ifeq 71
      // 3b: goto 48
      // 3e: ldc2_w 4573652087601237049
      // 41: lload 2
      // 42: invokedynamic T (Ljava/lang/Object;JJ)La/Pl; bsm=a/I9.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47: athrow
      // 48: getfield a/I9.C I
      // 4b: ifgt 70
      // 4e: goto 5b
      // 51: ldc2_w 4573652087601237049
      // 54: lload 2
      // 55: invokedynamic T (Ljava/lang/Object;JJ)La/Pl; bsm=a/I9.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a: athrow
      // 5b: new java/lang/AssertionError
      // 5e: dup
      // 5f: getstatic a/I9.b Ljava/lang/String;
      // 62: invokespecial java/lang/AssertionError.<init> (Ljava/lang/Object;)V
      // 65: athrow
      // 66: ldc2_w 4573652087601237049
      // 69: lload 2
      // 6a: invokedynamic T (Ljava/lang/Object;JJ)La/Pl; bsm=a/I9.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6f: athrow
      // 70: aload 0
      // 71: getfield a/I9.z [I
      // 74: aload 0
      // 75: getfield a/I9.C I
      // 78: bipush 1
      // 79: isub
      // 7a: iaload
      // 7b: ireturn
      // try (16 -> 20): 21 a/Pl
      // try (19 -> 28): 29 a/Pl
      // try (25 -> 35): 36 a/Pl
      // try (33 -> 45): 45 a/Pl
   }

   void C(Object[] param1) {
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
      // 00d: bipush 4
      // 00e: aaload
      // 00f: checkcast java/lang/Integer
      // 012: invokevirtual java/lang/Integer.intValue ()I
      // 015: istore 3
      // 016: dup
      // 017: bipush 2
      // 018: aaload
      // 019: checkcast a/CJ2
      // 01c: astore 2
      // 01d: dup
      // 01e: bipush 5
      // 01f: aaload
      // 020: checkcast java/lang/Integer
      // 023: invokevirtual java/lang/Integer.intValue ()I
      // 026: istore 7
      // 028: dup
      // 029: bipush 6
      // 02b: aaload
      // 02c: checkcast java/lang/Integer
      // 02f: invokevirtual java/lang/Integer.intValue ()I
      // 032: istore 8
      // 034: dup
      // 035: bipush 0
      // 036: aaload
      // 037: checkcast a/CJ2
      // 03a: astore 4
      // 03c: pop
      // 03d: iload 6
      // 03f: i2l
      // 040: bipush 48
      // 042: lshl
      // 043: iload 7
      // 045: i2l
      // 046: bipush 48
      // 048: lshl
      // 049: bipush 16
      // 04b: lushr
      // 04c: lor
      // 04d: iload 8
      // 04f: i2l
      // 050: bipush 32
      // 052: lshl
      // 053: bipush 32
      // 055: lushr
      // 056: lor
      // 057: getstatic a/I9.a J
      // 05a: lxor
      // 05b: lstore 9
      // 05d: ldc2_w -7606473850772040424
      // 060: lload 9
      // 062: invokedynamic T (JJ)Z bsm=a/I9.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 067: istore 11
      // 069: aload 0
      // 06a: iload 11
      // 06c: ifne 0e4
      // 06f: getfield a/I9.C I
      // 072: aload 0
      // 073: getfield a/I9.N [La/CJ2;
      // 076: arraylength
      // 077: if_icmpne 0e3
      // 07a: goto 088
      // 07d: ldc2_w -7605594570977270478
      // 080: lload 9
      // 082: invokedynamic T (Ljava/lang/Object;JJ)La/Pl; bsm=a/I9.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 087: athrow
      // 088: aload 0
      // 089: aload 0
      // 08a: getfield a/I9.N [La/CJ2;
      // 08d: bipush 2
      // 08e: aload 0
      // 08f: getfield a/I9.C I
      // 092: imul
      // 093: invokestatic java/util/Arrays.copyOf ([Ljava/lang/Object;I)[Ljava/lang/Object;
      // 096: checkcast [La/CJ2;
      // 099: putfield a/I9.N [La/CJ2;
      // 09c: aload 0
      // 09d: aload 0
      // 09e: getfield a/I9.W [La/CJ2;
      // 0a1: bipush 2
      // 0a2: aload 0
      // 0a3: getfield a/I9.C I
      // 0a6: imul
      // 0a7: invokestatic java/util/Arrays.copyOf ([Ljava/lang/Object;I)[Ljava/lang/Object;
      // 0aa: checkcast [La/CJ2;
      // 0ad: putfield a/I9.W [La/CJ2;
      // 0b0: aload 0
      // 0b1: aload 0
      // 0b2: getfield a/I9.R [[La/CJ2;
      // 0b5: bipush 2
      // 0b6: aload 0
      // 0b7: getfield a/I9.C I
      // 0ba: imul
      // 0bb: invokestatic java/util/Arrays.copyOf ([Ljava/lang/Object;I)[Ljava/lang/Object;
      // 0be: checkcast [[La/CJ2;
      // 0c1: putfield a/I9.R [[La/CJ2;
      // 0c4: aload 0
      // 0c5: aload 0
      // 0c6: getfield a/I9.z [I
      // 0c9: bipush 2
      // 0ca: aload 0
      // 0cb: getfield a/I9.C I
      // 0ce: imul
      // 0cf: invokestatic java/util/Arrays.copyOf ([II)[I
      // 0d2: putfield a/I9.z [I
      // 0d5: goto 0e3
      // 0d8: ldc2_w -7605594570977270478
      // 0db: lload 9
      // 0dd: invokedynamic T (Ljava/lang/Object;JJ)La/Pl; bsm=a/I9.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e2: athrow
      // 0e3: aload 0
      // 0e4: getfield a/I9.R [[La/CJ2;
      // 0e7: aload 0
      // 0e8: getfield a/I9.C I
      // 0eb: aaload
      // 0ec: astore 12
      // 0ee: iload 6
      // 0f0: iflt 0f8
      // 0f3: iload 11
      // 0f5: ifne 154
      // 0f8: aload 12
      // 0fa: iload 8
      // 0fc: ifle 152
      // 0ff: ifnull 13d
      // 102: goto 110
      // 105: ldc2_w -7605594570977270478
      // 108: lload 9
      // 10a: invokedynamic T (Ljava/lang/Object;JJ)La/Pl; bsm=a/I9.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10f: athrow
      // 110: aload 12
      // 112: iload 6
      // 114: iflt 179
      // 117: iload 11
      // 119: ifne 179
      // 11c: goto 12a
      // 11f: ldc2_w -7605594570977270478
      // 122: lload 9
      // 124: invokedynamic T (Ljava/lang/Object;JJ)La/Pl; bsm=a/I9.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 129: athrow
      // 12a: arraylength
      // 12b: iload 3
      // 12c: if_icmpge 15f
      // 12f: goto 13d
      // 132: ldc2_w -7605594570977270478
      // 135: lload 9
      // 137: invokedynamic T (Ljava/lang/Object;JJ)La/Pl; bsm=a/I9.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13c: athrow
      // 13d: iload 3
      // 13e: sipush 32200
      // 141: ldc2_w 2845463915751265127
      // 144: lload 9
      // 146: lxor
      // 147: invokedynamic s (IJ)I bsm=a/I9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14c: invokestatic java/lang/Math.max (II)I
      // 14f: anewarray 37
      // 152: astore 12
      // 154: aload 0
      // 155: getfield a/I9.R [[La/CJ2;
      // 158: aload 0
      // 159: getfield a/I9.C I
      // 15c: aload 12
      // 15e: aastore
      // 15f: aload 1
      // 160: bipush 3
      // 161: aaload
      // 162: bipush 0
      // 163: aload 12
      // 165: bipush 0
      // 166: iload 3
      // 167: invokestatic java/lang/System.arraycopy (Ljava/lang/Object;ILjava/lang/Object;II)V
      // 16a: aload 0
      // 16b: getfield a/I9.N [La/CJ2;
      // 16e: aload 0
      // 16f: getfield a/I9.C I
      // 172: aload 4
      // 174: aastore
      // 175: aload 0
      // 176: getfield a/I9.W [La/CJ2;
      // 179: aload 0
      // 17a: getfield a/I9.C I
      // 17d: aload 2
      // 17e: aastore
      // 17f: aload 0
      // 180: getfield a/I9.z [I
      // 183: aload 0
      // 184: getfield a/I9.C I
      // 187: iload 3
      // 188: iastore
      // 189: aload 0
      // 18a: dup
      // 18b: getfield a/I9.C I
      // 18e: bipush 1
      // 18f: iadd
      // 190: putfield a/I9.C I
      // 193: ldc2_w -7606397150494904748
      // 196: lload 9
      // 198: invokedynamic T (JJ)Z bsm=a/I9.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19d: iload 6
      // 19f: iflt 1a7
      // 1a2: ifeq 1d2
      // 1a5: iload 11
      // 1a7: ifeq 1c7
      // 1aa: goto 1b8
      // 1ad: ldc2_w -7605594570977270478
      // 1b0: lload 9
      // 1b2: invokedynamic T (Ljava/lang/Object;JJ)La/Pl; bsm=a/I9.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b7: athrow
      // 1b8: bipush 0
      // 1b9: goto 1c8
      // 1bc: ldc2_w -7605594570977270478
      // 1bf: lload 9
      // 1c1: invokedynamic T (Ljava/lang/Object;JJ)La/Pl; bsm=a/I9.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c6: athrow
      // 1c7: bipush 1
      // 1c8: ldc2_w -7606354238595662961
      // 1cb: lload 9
      // 1cd: invokedynamic T (ZJJ)V bsm=a/I9.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d2: return
      // try (61 -> 69): 70 a/Pl
      // try (64 -> 113): 114 a/Pl
      // try (126 -> 132): 133 a/Pl
      // try (128 -> 142): 143 a/Pl
      // try (137 -> 150): 151 a/Pl
      // try (186 -> 210): 211 a/Pl
      // try (208 -> 217): 217 a/Pl
   }

   void H(Object[] param1) {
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
      // 0c: getstatic a/I9.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: ldc2_w 4789658362448341962
      // 15: lload 2
      // 16: invokedynamic T (JJ)Z bsm=a/I9.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: istore 4
      // 1d: getstatic a/I9.w Z
      // 20: iload 4
      // 22: ifeq 58
      // 25: ifne 70
      // 28: goto 35
      // 2b: ldc2_w 4790703154366804282
      // 2e: lload 2
      // 2f: invokedynamic T (Ljava/lang/Object;JJ)La/Pl; bsm=a/I9.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34: athrow
      // 35: aload 0
      // 36: iload 4
      // 38: ifeq a6
      // 3b: goto 48
      // 3e: ldc2_w 4790703154366804282
      // 41: lload 2
      // 42: invokedynamic T (Ljava/lang/Object;JJ)La/Pl; bsm=a/I9.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47: athrow
      // 48: getfield a/I9.C I
      // 4b: goto 58
      // 4e: ldc2_w 4790703154366804282
      // 51: lload 2
      // 52: invokedynamic T (Ljava/lang/Object;JJ)La/Pl; bsm=a/I9.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57: athrow
      // 58: ifgt 70
      // 5b: new java/lang/AssertionError
      // 5e: dup
      // 5f: getstatic a/I9.b Ljava/lang/String;
      // 62: invokespecial java/lang/AssertionError.<init> (Ljava/lang/Object;)V
      // 65: athrow
      // 66: ldc2_w 4790703154366804282
      // 69: lload 2
      // 6a: invokedynamic T (Ljava/lang/Object;JJ)La/Pl; bsm=a/I9.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6f: athrow
      // 70: aload 0
      // 71: dup
      // 72: getfield a/I9.C I
      // 75: bipush 1
      // 76: isub
      // 77: putfield a/I9.C I
      // 7a: aload 0
      // 7b: getfield a/I9.R [[La/CJ2;
      // 7e: aload 0
      // 7f: getfield a/I9.C I
      // 82: aaload
      // 83: bipush 0
      // 84: aload 0
      // 85: getfield a/I9.z [I
      // 88: aload 0
      // 89: getfield a/I9.C I
      // 8c: iaload
      // 8d: aconst_null
      // 8e: invokestatic java/util/Arrays.fill ([Ljava/lang/Object;IILjava/lang/Object;)V
      // 91: aload 0
      // 92: getfield a/I9.N [La/CJ2;
      // 95: aload 0
      // 96: getfield a/I9.C I
      // 99: aconst_null
      // 9a: aastore
      // 9b: aload 0
      // 9c: getfield a/I9.W [La/CJ2;
      // 9f: aload 0
      // a0: getfield a/I9.C I
      // a3: aconst_null
      // a4: aastore
      // a5: aload 0
      // a6: getfield a/I9.z [I
      // a9: aload 0
      // aa: getfield a/I9.C I
      // ad: bipush 0
      // ae: iastore
      // af: return
      // try (16 -> 20): 21 a/Pl
      // try (19 -> 28): 29 a/Pl
      // try (25 -> 34): 35 a/Pl
      // try (39 -> 45): 45 a/Pl
   }

   static {
      a();
      long var11 = a ^ 134943356033303L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var15 = var13.doFinal("\u000f!r-\fp\u0010\u009a\u0087ª´Ô\u0083&{DòX;U\\°HLL Ü>½\u0083\u009eÇ".getBytes("ISO-8859-1"));
      String var21 = a(var15).intern();
      int var10001 = -1;
      b = var21;
      e = new HashMap(13);
      Cipher var0;
      var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var6 = new long[2];
      int var3 = 0;
      String var4 = "\u0092Ð\r¬U Wä0R>ÖÄò\u009c§";
      int var5 = "\u0092Ð\r¬U Wä0R>ÖÄò\u009c§".length();
      byte var2 = 0;

      do {
         var10001 = var2;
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
         byte var24 = -1;
         var6[var10001] = var10004;
      } while (var2 < var5);

      c = var6;
      d = new ConcurrentHashMap();
      n = a<"s">(12345, var11 ^ 4004289126274802578L);

      label30: {
         try {
            if (!I9.class.desiredAssertionStatus()) {
               var18 = true;
               break label30;
            }
         } catch (Pl var16) {
            throw a(var16);
         }

         var18 = false;
      }

      w = var18;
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

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 14557;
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
         throw new RuntimeException("a/I9", var15);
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
         throw new RuntimeException("a/I9" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 10;
         case 1 -> 20;
         case 2 -> 11;
         case 3 -> 47;
         case 4 -> 43;
         case 5 -> 40;
         case 6 -> 57;
         case 7 -> 55;
         case 8 -> 61;
         case 9 -> 50;
         case 10 -> 7;
         case 11 -> 45;
         case 12 -> 60;
         case 13 -> 0;
         case 14 -> 14;
         case 15 -> 12;
         case 16 -> 27;
         case 17 -> 6;
         case 18 -> 9;
         case 19 -> 31;
         case 20 -> 35;
         case 21 -> 56;
         case 22 -> 24;
         case 23 -> 2;
         case 24 -> 54;
         case 25 -> 46;
         case 26 -> 49;
         case 27 -> 3;
         case 28 -> 38;
         case 29 -> 33;
         case 30 -> 21;
         case 31 -> 23;
         case 32 -> 8;
         case 33 -> 22;
         case 34 -> 18;
         case 35 -> 5;
         case 36 -> 28;
         case 37 -> 30;
         case 38 -> 15;
         case 39 -> 41;
         case 40 -> 4;
         case 41 -> 16;
         case 42 -> 25;
         case 43 -> 17;
         case 44 -> 52;
         case 45 -> 63;
         case 46 -> 37;
         case 47 -> 34;
         case 48 -> 19;
         case 49 -> 62;
         case 50 -> 1;
         case 51 -> 26;
         case 52 -> 44;
         case 53 -> 59;
         case 54 -> 51;
         case 55 -> 36;
         case 56 -> 32;
         case 57 -> 58;
         case 58 -> 48;
         case 59 -> 53;
         case 60 -> 39;
         case 61 -> 13;
         case 62 -> 29;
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

   private static void a() {
      f[0] = "\n\u007f\u000b\u0014";
      f[1] = "X\b\u007f}";
      f[2] = "Q\u0019d`*";
      f[3] = boolean.class;
      g[3] = "java/lang/Boolean";
      f[4] = "MX\u0003\u0000";
      f[5] = void.class;
      g[5] = "java/lang/Void";
      f[6] = ">8\u0013KQi57\u0002\u00040g><\u0006^";
      f[7] = "\u000e^'\u0006C=ZZ=9J\r\u0006\u001f>IR|T@ Y#4\u0005_4HRfZA$9";
      f[8] = "HG68s\u0003\u0003\u0002qk\u000e(q\u000661?\u001c\f\u00044:vb";
      f[9] = "e\b\u0007\u001dh\u0013.M@N\u0015\u0018\\I\u0007\u0014$\f!K\u0005\u001fmr";
      f[10] = "p\f\u0019I9\u0007;I^\u001aD\"IM\u0019@u\u00184O\u001bK<fr\b\u0011Z*\u0003&\u0007\u001e\u0012D";
      f[11] = "9BLh#I?\u0017\u0005qA\u0017\u0002FEap\t\u007fDGj9w";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, I9.class.getClassLoader());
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
            var12 = b(492270645350567L, 0L);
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
            var23 = b(492270645350567L, 0L);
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
            var23 = b(492270645350567L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'V' && var8 != 192 && var8 != 236 && var8 != 212) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'J') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'T') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'V') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 192) {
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
         throw new RuntimeException("a/I9" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
