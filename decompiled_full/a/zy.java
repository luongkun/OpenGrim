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

public non-sealed class zy implements t {
   private static final double L = 1.0E-9;
   private static final double N = 1.0E-12;
   private final double C;
   private final long A;
   private static final long a = odd.hO(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final long e;
   private static final Object[] f = new Object[19];
   private static final String[] g = new String[19];

   private zy(double var1, long var3) {
      this.C = var1;
      this.A = var3;
   }

   public static zy l(double var0) {
      long var2 = a ^ 116325613562484L;
      return new zy(b<"R">(var0, null, -4923178878729100946L, var2), 0L);
   }

   public static zy O(double param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/zy.a J
      // 03: ldc2_w 138354391978922
      // 06: lxor
      // 07: lstore 2
      // 08: dload 0
      // 09: dconst_0
      // 0a: dcmpl
      // 0b: ifle 21
      // 0e: dload 0
      // 0f: dconst_1
      // 10: dcmpg
      // 11: iflt 36
      // 14: goto 21
      // 17: ldc2_w 4788039109531328984
      // 1a: lload 2
      // 1b: invokedynamic R (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/zy.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20: athrow
      // 21: new java/lang/IllegalArgumentException
      // 24: dup
      // 25: dload 0
      // 26: pop2
      // 27: aconst_null
      // 28: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 2b: athrow
      // 2c: ldc2_w 4788039109531328984
      // 2f: lload 2
      // 30: invokedynamic R (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/zy.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: athrow
      // 36: ldc2_w -1000.0
      // 39: dload 0
      // 3a: invokestatic java/lang/Math.log (D)D
      // 3d: dmul
      // 3e: ldc2_w 4788720090977181883
      // 41: lload 2
      // 42: invokedynamic R (DJJ)La/zy; bsm=a/zy.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47: areturn
      // try (4 -> 12): 13 java/lang/IllegalArgumentException
      // try (8 -> 24): 24 java/lang/IllegalArgumentException
   }

   public double n() {
      return this.C;
   }

   @Override
   public boolean Y() {
      return true;
   }

   @Override
   public long I() {
      return this.A;
   }

   public zy i(long var1) {
      long var3 = a ^ 53624604601795L;
      return new zy(this.C, b<"R">(var1, a<"u">(16937, 7729043195794088826L ^ var3), 8943408124315095754L, var3));
   }

   public double y(double var1) {
      return var1 / this.C;
   }

   public double x(double param1, double param3, double param5) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/zy.a J
      // 03: ldc2_w 64104969556264
      // 06: lxor
      // 07: lstore 7
      // 09: ldc2_w 68056820785584892
      // 0c: lload 7
      // 0e: invokedynamic R (JJ)[I bsm=a/zy.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: astore 9
      // 15: dload 3
      // 16: aload 9
      // 18: ifnull 48
      // 1b: dconst_0
      // 1c: dcmpl
      // 1d: ifne 3d
      // 20: goto 2e
      // 23: ldc2_w 67782327955727194
      // 26: lload 7
      // 28: invokedynamic R (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/zy.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d: athrow
      // 2e: ldc2_w Infinity
      // 31: dreturn
      // 32: ldc2_w 67782327955727194
      // 35: lload 7
      // 37: invokedynamic R (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/zy.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c: athrow
      // 3d: aload 0
      // 3e: getfield a/zy.C D
      // 41: dload 5
      // 43: dload 1
      // 44: dsub
      // 45: dmul
      // 46: dload 3
      // 47: ddiv
      // 48: dstore 10
      // 4a: dload 10
      // 4c: aload 9
      // 4e: ifnull 9c
      // 51: dconst_0
      // 52: dcmpl
      // 53: ifle 8c
      // 56: goto 64
      // 59: ldc2_w 67782327955727194
      // 5c: lload 7
      // 5e: invokedynamic R (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/zy.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 63: athrow
      // 64: dload 10
      // 66: aload 9
      // 68: ifnull d6
      // 6b: goto 79
      // 6e: ldc2_w 67782327955727194
      // 71: lload 7
      // 73: invokedynamic R (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/zy.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 78: athrow
      // 79: dconst_1
      // 7a: dcmpg
      // 7b: iflt ca
      // 7e: goto 8c
      // 81: ldc2_w 67782327955727194
      // 84: lload 7
      // 86: invokedynamic R (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/zy.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8b: athrow
      // 8c: dload 10
      // 8e: goto 9c
      // 91: ldc2_w 67782327955727194
      // 94: lload 7
      // 96: invokedynamic R (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/zy.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9b: athrow
      // 9c: aload 9
      // 9e: ifnull c3
      // a1: dconst_0
      // a2: dcmpl
      // a3: ifne c6
      // a6: goto b4
      // a9: ldc2_w 67782327955727194
      // ac: lload 7
      // ae: invokedynamic R (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/zy.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b3: athrow
      // b4: dconst_0
      // b5: goto c3
      // b8: ldc2_w 67782327955727194
      // bb: lload 7
      // bd: invokedynamic R (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/zy.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c2: athrow
      // c3: goto c9
      // c6: ldc2_w Infinity
      // c9: dreturn
      // ca: dload 10
      // cc: dneg
      // cd: invokestatic java/lang/Math.log1p (D)D
      // d0: dneg
      // d1: aload 0
      // d2: getfield a/zy.C D
      // d5: ddiv
      // d6: dreturn
      // try (8 -> 14): 15 java/lang/IllegalArgumentException
      // try (11 -> 21): 21 java/lang/IllegalArgumentException
      // try (34 -> 40): 41 java/lang/IllegalArgumentException
      // try (37 -> 48): 49 java/lang/IllegalArgumentException
      // try (45 -> 56): 57 java/lang/IllegalArgumentException
      // try (53 -> 62): 63 java/lang/IllegalArgumentException
      // try (67 -> 72): 73 java/lang/IllegalArgumentException
      // try (69 -> 78): 79 java/lang/IllegalArgumentException
   }

   public double B(double param1, MH param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/zy.a J
      // 03: ldc2_w 136570734121386
      // 06: lxor
      // 07: lstore 4
      // 09: ldc2_w 4644213047552891518
      // 0c: lload 4
      // 0e: invokedynamic R (JJ)[I bsm=a/zy.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: aload 3
      // 14: aload 0
      // 15: getfield a/zy.C D
      // 18: ldc2_w 4644075566648939567
      // 1b: lload 4
      // 1d: invokedynamic ô (Ljava/lang/Object;DJJ)D bsm=a/zy.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22: dstore 7
      // 24: astore 6
      // 26: dload 1
      // 27: invokestatic java/lang/Math.abs (D)D
      // 2a: dstore 9
      // 2c: dload 9
      // 2e: aload 6
      // 30: ifnull 6e
      // 33: dload 7
      // 35: dcmpg
      // 36: ifgt 54
      // 39: goto 47
      // 3c: ldc2_w 4643925706314736600
      // 3f: lload 4
      // 41: invokedynamic R (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/zy.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46: athrow
      // 47: dconst_0
      // 48: dreturn
      // 49: ldc2_w 4643925706314736600
      // 4c: lload 4
      // 4e: invokedynamic R (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/zy.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 53: athrow
      // 54: dload 9
      // 56: dload 7
      // 58: ddiv
      // 59: invokestatic java/lang/Math.log (D)D
      // 5c: aload 0
      // 5d: getfield a/zy.C D
      // 60: ddiv
      // 61: ldc2_w 1.000000001
      // 64: dmul
      // 65: ldc2_w 1.0E-12
      // 68: aload 0
      // 69: getfield a/zy.C D
      // 6c: ddiv
      // 6d: dadd
      // 6e: dreturn
      // try (18 -> 24): 25 java/lang/IllegalArgumentException
      // try (21 -> 31): 31 java/lang/IllegalArgumentException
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
      // 00: getstatic a/zy.a J
      // 03: ldc2_w 110931885597527
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -968669775525484413
      // 0b: lload 2
      // 0c: invokedynamic R (JJ)[I bsm=a/zy.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 4
      // 13: aload 1
      // 14: aload 4
      // 16: ifnull 3a
      // 19: instanceof a/zy
      // 1c: ifeq 8e
      // 1f: goto 2c
      // 22: ldc2_w -968395953771163355
      // 25: lload 2
      // 26: invokedynamic R (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/zy.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b: athrow
      // 2c: aload 1
      // 2d: goto 3a
      // 30: ldc2_w -968395953771163355
      // 33: lload 2
      // 34: invokedynamic R (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/zy.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39: athrow
      // 3a: checkcast a/zy
      // 3d: astore 5
      // 3f: aload 5
      // 41: aload 4
      // 43: ifnull 6d
      // 46: getfield a/zy.C D
      // 49: aload 0
      // 4a: getfield a/zy.C D
      // 4d: dcmpl
      // 4e: ifne 8e
      // 51: goto 5e
      // 54: ldc2_w -968395953771163355
      // 57: lload 2
      // 58: invokedynamic R (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/zy.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5d: athrow
      // 5e: aload 5
      // 60: goto 6d
      // 63: ldc2_w -968395953771163355
      // 66: lload 2
      // 67: invokedynamic R (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/zy.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6c: athrow
      // 6d: getfield a/zy.A J
      // 70: aload 0
      // 71: getfield a/zy.A J
      // 74: lcmp
      // 75: aload 4
      // 77: ifnull 8b
      // 7a: ifne 8e
      // 7d: goto 8a
      // 80: ldc2_w -968395953771163355
      // 83: lload 2
      // 84: invokedynamic R (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/zy.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 89: athrow
      // 8a: bipush 1
      // 8b: goto 8f
      // 8e: bipush 0
      // 8f: ireturn
      // try (8 -> 13): 14 java/lang/IllegalArgumentException
      // try (11 -> 19): 20 java/lang/IllegalArgumentException
      // try (26 -> 34): 35 java/lang/IllegalArgumentException
      // try (29 -> 40): 41 java/lang/IllegalArgumentException
      // try (45 -> 52): 53 java/lang/IllegalArgumentException
   }

   @Override
   public int hashCode() {
      long var1 = a ^ 2311596298261L;
      return (int)e * Double.hashCode(this.C) + Long.hashCode(this.A);
   }

   @Override
   public String toString() {
      long var1 = a ^ 126070423127303L;
      long var3 = this.A;
      double var5 = this.C;
      return a<"u">(14464, 8043267859644330261L ^ var1) + var5 + a<"u">(3327, 4233582228351485289L ^ var1) + var3 + a<"u">(7735, 6048561436945127331L ^ var1);
   }

   public boolean A(double param1, double param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/zy.a J
      // 03: ldc2_w 102625829090168
      // 06: lxor
      // 07: lstore 5
      // 09: ldc2_w 2495467303715584172
      // 0c: lload 5
      // 0e: invokedynamic R (JJ)[I bsm=a/zy.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: aload 0
      // 14: dload 3
      // 15: ldc2_w 2495518819442470722
      // 18: lload 5
      // 1a: invokedynamic ô (Ljava/lang/Object;DJJ)D bsm=a/zy.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f: dstore 8
      // 21: astore 7
      // 23: dload 1
      // 24: aload 7
      // 26: ifnull 4c
      // 29: invokestatic java/lang/Double.isFinite (D)Z
      // 2c: ifeq 94
      // 2f: goto 3d
      // 32: ldc2_w 2495179671226777866
      // 35: lload 5
      // 37: invokedynamic R (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/zy.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c: athrow
      // 3d: dload 3
      // 3e: goto 4c
      // 41: ldc2_w 2495179671226777866
      // 44: lload 5
      // 46: invokedynamic R (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/zy.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b: athrow
      // 4c: aload 7
      // 4e: ifnull 77
      // 51: invokestatic java/lang/Double.isFinite (D)Z
      // 54: ifeq 94
      // 57: goto 65
      // 5a: ldc2_w 2495179671226777866
      // 5d: lload 5
      // 5f: invokedynamic R (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/zy.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 64: athrow
      // 65: dload 1
      // 66: dload 8
      // 68: dadd
      // 69: goto 77
      // 6c: ldc2_w 2495179671226777866
      // 6f: lload 5
      // 71: invokedynamic R (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/zy.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 76: athrow
      // 77: invokestatic java/lang/Double.isFinite (D)Z
      // 7a: aload 7
      // 7c: ifnull 91
      // 7f: ifeq 94
      // 82: goto 90
      // 85: ldc2_w 2495179671226777866
      // 88: lload 5
      // 8a: invokedynamic R (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/zy.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8f: athrow
      // 90: bipush 1
      // 91: goto 95
      // 94: bipush 0
      // 95: ireturn
      // try (14 -> 19): 20 java/lang/IllegalArgumentException
      // try (17 -> 25): 26 java/lang/IllegalArgumentException
      // try (30 -> 34): 35 java/lang/IllegalArgumentException
      // try (32 -> 42): 43 java/lang/IllegalArgumentException
      // try (47 -> 51): 52 java/lang/IllegalArgumentException
   }

   public void m(double var1, double[] var3) {
      double var4 = -this.C * var1;
      var3[0] = Math.exp(var4);
      var3[1] = -Math.expm1(var4) / this.C;
   }

   static {
      a();
      long var5 = a ^ 109217838217891L;
      Cipher var7;
      Cipher var10000 = var7 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var8 = 1; var8 < 8; var8++) {
         var10003[var8] = (byte)(var5 << var8 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var14 = new String[4];
      int var12 = 0;
      String var11 = ")b´ré)·ÉZ4\u0091¨Á\u001c\u000bPW¦\u0097×Åt\u0084DºûQª\bÕø: Ü\u008dQ\u0005Pìý\u0001®.OúR¾k\u0014\u001a\u0083\u0000ÕïÀ\\f·P±2ö\u0085\u0097Ï";
      int var13 = ")b´ré)·ÉZ4\u0091¨Á\u001c\u000bPW¦\u0097×Åt\u0084DºûQª\bÕø: Ü\u008dQ\u0005Pìý\u0001®.OúR¾k\u0014\u001a\u0083\u0000ÕïÀ\\f·P±2ö\u0085\u0097Ï"
         .length();
      char var10 = ' ';
      int var17 = -1;

      label37:
      while (true) {
         String var18 = var11.substring(++var17, var17 + var10);
         byte var10001 = -1;

         while (true) {
            byte[] var15 = var7.doFinal(var18.getBytes("ISO-8859-1"));
            String var26 = a(var15).intern();
            switch (var10001) {
               case 0:
                  var14[var12++] = var26;
                  if ((var17 += var10) >= var13) {
                     b = var14;
                     c = new ConcurrentHashMap();
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var5 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var2 = 3065940180985221284L;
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
                     long var30 = (var4[0] & 255L) << 56
                        | (var4[1] & 255L) << 48
                        | (var4[2] & 255L) << 40
                        | (var4[3] & 255L) << 32
                        | (var4[4] & 255L) << 24
                        | (var4[5] & 255L) << 16
                        | (var4[6] & 255L) << 8
                        | var4[7] & 255L;
                     var10001 = -1;
                     e = var30;
                     return;
                  }

                  var10 = var11.charAt(var17);
                  break;
               default:
                  var14[var12++] = var26;
                  if ((var17 += var10) < var13) {
                     var10 = var11.charAt(var17);
                     continue label37;
                  }

                  var11 = "£\u0007~i=\u0096q\u0014\u001bÄRÐÊ\u0094Åc )|>iÑè\u008d\u009b\u009e¸\u0090\u000bª\u00920\r\u001dãÖ9\u008dH\u0014¾¯\u001e1<Î[Ô¿";
                  var13 = "£\u0007~i=\u0096q\u0014\u001bÄRÐÊ\u0094Åc )|>iÑè\u008d\u009b\u009e¸\u0090\u000bª\u00920\r\u001dãÖ9\u008dH\u0014¾¯\u001e1<Î[Ô¿"
                     .length();
                  var10 = 16;
                  var17 = -1;
            }

            var18 = var11.substring(++var17, var17 + var10);
            var10001 = 0;
         }
      }
   }

   private static IllegalArgumentException a(IllegalArgumentException var0) {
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 23883;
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
         throw new RuntimeException("a/zy", var11);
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
         throw new RuntimeException("a/zy" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 5;
         case 1 -> 21;
         case 2 -> 56;
         case 3 -> 61;
         case 4 -> 42;
         case 5 -> 11;
         case 6 -> 15;
         case 7 -> 46;
         case 8 -> 30;
         case 9 -> 19;
         case 10 -> 40;
         case 11 -> 8;
         case 12 -> 62;
         case 13 -> 28;
         case 14 -> 13;
         case 15 -> 16;
         case 16 -> 41;
         case 17 -> 6;
         case 18 -> 24;
         case 19 -> 10;
         case 20 -> 4;
         case 21 -> 31;
         case 22 -> 35;
         case 23 -> 12;
         case 24 -> 60;
         case 25 -> 43;
         case 26 -> 51;
         case 27 -> 54;
         case 28 -> 47;
         case 29 -> 3;
         case 30 -> 52;
         case 31 -> 45;
         case 32 -> 17;
         case 33 -> 39;
         case 34 -> 59;
         case 35 -> 23;
         case 36 -> 2;
         case 37 -> 14;
         case 38 -> 44;
         case 39 -> 37;
         case 40 -> 49;
         case 41 -> 58;
         case 42 -> 18;
         case 43 -> 48;
         case 44 -> 38;
         case 45 -> 29;
         case 46 -> 9;
         case 47 -> 0;
         case 48 -> 55;
         case 49 -> 20;
         case 50 -> 7;
         case 51 -> 36;
         case 52 -> 53;
         case 53 -> 25;
         case 54 -> 26;
         case 55 -> 32;
         case 56 -> 22;
         case 57 -> 63;
         case 58 -> 27;
         case 59 -> 34;
         case 60 -> 50;
         case 61 -> 1;
         case 62 -> 57;
         default -> 33;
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
      f[0] = "~\ng6";
      f[1] = "=fC2Zr6iR}=r;bR2\u0018_%`@>\u0011p#BM0\u0011n#nZ=";
      f[2] = "x\u0004db";
      f[3] = "m%";
      f[4] = "\u0001`4p";
      f[5] = double.class;
      g[5] = "java/lang/Double";
      f[6] = "`\"9[";
      f[7] = long.class;
      g[7] = "java/lang/Long";
      f[8] = "\r\u0000\u0000]Yv\u0006\u000f\u0011\u0012$n\u0015\b\u0018[";
      f[9] = "\b\u0010X\u000f";
      f[10] = "+rlnhR }}!\t\\+vy{";
      f[11] = "wV.\rg\n\u007f\b*ms{!P4\u0014#\u0002|U{\u001c\u001aBqF2Tc\u001ft\t:m";
      f[12] = "'\u0000E4\u0018\u0005|\u0012\u00189\"s\u0019AB/AV{\u0019E+\u001a=$\u0006\u0006=AM&AF}\"\u0001$\u0016\u001c/@Y#\u0012GD";
      f[13] = "\u0016x4|q$A7v\u007f\u00186,;u/{$Ncr+ O\u0010:#'s-H='|\u0018";
      f[14] = "Z\n\u001bx\u0014_RT\u001f\u0018\u0018.\tX\u0015{\u0002LQ_\u0011 i\u0012\b\u000e\u001ds\u000bJ\u000f\nF\u0018";
      f[15] = "0_@ksM1LEg\u00139\t\u0015Fe-\u001a2@\u0015d,}";
      f[16] = "V[\u001a^I ^\u0005\u001e>UQ\u0004TB\u0002_-@]\u001fZ4>VQ\u001fCE6\bU\u007f";
      f[17] = "$\u0015bz,P'\u0013|{Ms\u0018\u0015|;qXdQuf)3%Se\u007f.C'\u0014%?M\u000ex\u0015 m1JqHx\u0006";
      f[18] = "G\u001cr)F@OBvI_1\u0014N|*PSLIxq;^G\u0016w4JV\u0019\u0012\u0017";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, zy.class.getClassLoader());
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
            var12 = b(750529790110800L, 0L);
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
            var23 = b(750529790110800L, 0L);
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
            var23 = b(750529790110800L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 236 && var8 != 'a' && var8 != 165 && var8 != 'U') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 244) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'R') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 236) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'a') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 165) {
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
         throw new RuntimeException("a/zy" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
