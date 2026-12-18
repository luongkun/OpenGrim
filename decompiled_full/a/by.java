package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.AbstractMap.SimpleImmutableEntry;

public non-sealed class by implements CNk {
   private double O = 1.0;
   private double X;
   private double x;
   private double c;
   private double o = 1.0;
   private double r;
   private static boolean C;
   private static final long b = odd.qR(MethodHandles.lookup().lookupClass());
   private static final Object[] f = new Object[24];
   private static final String[] g = new String[24];

   public by i(CNk var1) {
      long var2 = b ^ 56696817656084L;
      return b<"â">(
         this,
         b<"â">(var1, 8537244768102130026L, var2),
         b<"â">(var1, 8537736779803014383L, var2),
         b<"â">(var1, 8537848796121591167L, var2),
         b<"â">(var1, 8537925458722050958L, var2),
         b<"â">(var1, 8537624276948044297L, var2),
         b<"â">(var1, 8537434479639094310L, var2),
         8538032111402240022L,
         var2
      );
   }

   public by j(double var1, double var3, double var5, double var7, double var9, double var11) {
      this.O = var1;
      this.X = var3;
      this.x = var5;
      this.c = var7;
      this.o = var9;
      this.r = var11;
      return this;
   }

   public by H(CNk param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/by.b J
      // 03: ldc2_w 1888618857175
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -7658235351197644711
      // 0b: lload 2
      // 0c: invokedynamic O (JJ)Z bsm=a/by.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 4
      // 13: aload 0
      // 14: aload 1
      // 15: ldc2_w -7658000883915701591
      // 18: lload 2
      // 19: invokedynamic â (Ljava/lang/Object;JJ)D bsm=a/by.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e: aload 1
      // 1f: ldc2_w -7656382722345281748
      // 22: lload 2
      // 23: invokedynamic â (Ljava/lang/Object;JJ)D bsm=a/by.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28: aload 1
      // 29: ldc2_w -7656196221126897988
      // 2c: lload 2
      // 2d: invokedynamic â (Ljava/lang/Object;JJ)D bsm=a/by.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32: aload 1
      // 33: ldc2_w -7656119506145791923
      // 36: lload 2
      // 37: invokedynamic â (Ljava/lang/Object;JJ)D bsm=a/by.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c: aload 1
      // 3d: ldc2_w -7658214843108513334
      // 40: lload 2
      // 41: invokedynamic â (Ljava/lang/Object;JJ)D bsm=a/by.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46: aload 1
      // 47: ldc2_w -7658303776296106011
      // 4a: lload 2
      // 4b: invokedynamic â (Ljava/lang/Object;JJ)D bsm=a/by.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50: ldc2_w -7656288665902121288
      // 53: lload 2
      // 54: invokedynamic â (Ljava/lang/Object;DDDDDDJJ)La/by; bsm=a/by.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 59: ldc2_w -7656508069837041405
      // 5c: lload 2
      // 5d: invokedynamic O (JJ)Z bsm=a/by.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 62: ifne 8f
      // 65: iload 4
      // 67: ifeq 85
      // 6a: goto 77
      // 6d: ldc2_w -7657911108178609509
      // 70: lload 2
      // 71: invokedynamic O (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/by.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 76: athrow
      // 77: bipush 0
      // 78: goto 86
      // 7b: ldc2_w -7657911108178609509
      // 7e: lload 2
      // 7f: invokedynamic O (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/by.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 84: athrow
      // 85: bipush 1
      // 86: ldc2_w -7656454846011077824
      // 89: lload 2
      // 8a: invokedynamic O (ZJJ)V bsm=a/by.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8f: areturn
      // try (8 -> 42): 43 java/lang/IllegalStateException
      // try (40 -> 49): 49 java/lang/IllegalStateException
   }

   public by s(double param1, double param3, double param5, double param7, double param9, double param11) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/by.b J
      // 03: ldc2_w 79080276519844
      // 06: lxor
      // 07: lstore 13
      // 09: ldc2_w 4380499321497427063
      // 0c: lload 13
      // 0e: invokedynamic O (JJ)Z bsm=a/by.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: istore 15
      // 15: aload 0
      // 16: aload 0
      // 17: getfield a/by.O D
      // 1a: dload 1
      // 1b: dmul
      // 1c: aload 0
      // 1d: getfield a/by.X D
      // 20: dload 7
      // 22: dmul
      // 23: dadd
      // 24: aload 0
      // 25: getfield a/by.O D
      // 28: dload 3
      // 29: dmul
      // 2a: aload 0
      // 2b: getfield a/by.X D
      // 2e: dload 9
      // 30: dmul
      // 31: dadd
      // 32: aload 0
      // 33: getfield a/by.O D
      // 36: dload 5
      // 38: dmul
      // 39: aload 0
      // 3a: getfield a/by.X D
      // 3d: dload 11
      // 3f: dmul
      // 40: dadd
      // 41: aload 0
      // 42: getfield a/by.x D
      // 45: dadd
      // 46: aload 0
      // 47: getfield a/by.c D
      // 4a: dload 1
      // 4b: dmul
      // 4c: aload 0
      // 4d: getfield a/by.o D
      // 50: dload 7
      // 52: dmul
      // 53: dadd
      // 54: aload 0
      // 55: getfield a/by.c D
      // 58: dload 3
      // 59: dmul
      // 5a: aload 0
      // 5b: getfield a/by.o D
      // 5e: dload 9
      // 60: dmul
      // 61: dadd
      // 62: aload 0
      // 63: getfield a/by.c D
      // 66: dload 5
      // 68: dmul
      // 69: aload 0
      // 6a: getfield a/by.o D
      // 6d: dload 11
      // 6f: dmul
      // 70: dadd
      // 71: aload 0
      // 72: getfield a/by.r D
      // 75: dadd
      // 76: ldc2_w 4381257537755087526
      // 79: lload 13
      // 7b: invokedynamic â (Ljava/lang/Object;DDDDDDJJ)La/by; bsm=a/by.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 80: iload 15
      // 82: ifeq ba
      // 85: ldc2_w 4381215930751715561
      // 88: lload 13
      // 8a: invokedynamic O (JJ)Z bsm=a/by.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8f: ifeq af
      // 92: goto a0
      // 95: ldc2_w 4380564483836236776
      // 98: lload 13
      // 9a: invokedynamic O (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/by.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9f: athrow
      // a0: bipush 0
      // a1: goto b0
      // a4: ldc2_w 4380564483836236776
      // a7: lload 13
      // a9: invokedynamic O (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/by.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ae: athrow
      // af: bipush 1
      // b0: ldc2_w 4380401174659451963
      // b3: lload 13
      // b5: invokedynamic O (ZJJ)V bsm=a/by.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ba: areturn
      // try (8 -> 78): 79 java/lang/IllegalStateException
      // try (74 -> 85): 85 java/lang/IllegalStateException
   }

   public by k(CNk param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/by.b J
      // 03: ldc2_w 63252930868456
      // 06: lxor
      // 07: lstore 2
      // 08: aload 1
      // 09: ldc2_w -2051452470235947496
      // 0c: lload 2
      // 0d: invokedynamic â (Ljava/lang/Object;JJ)D bsm=a/by.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12: dstore 4
      // 14: dload 4
      // 16: invokestatic java/lang/Double.isFinite (D)Z
      // 19: ifeq 35
      // 1c: dload 4
      // 1e: invokestatic java/lang/Math.abs (D)D
      // 21: ldc2_w 1.0E-12
      // 24: dcmpg
      // 25: ifgt 4b
      // 28: goto 35
      // 2b: ldc2_w -2051782864026760028
      // 2e: lload 2
      // 2f: invokedynamic O (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/by.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34: athrow
      // 35: new java/lang/IllegalStateException
      // 38: dup
      // 39: dload 4
      // 3b: pop2
      // 3c: aconst_null
      // 3d: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 40: athrow
      // 41: ldc2_w -2051782864026760028
      // 44: lload 2
      // 45: invokedynamic O (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/by.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a: athrow
      // 4b: dconst_1
      // 4c: dload 4
      // 4e: ddiv
      // 4f: dstore 6
      // 51: aload 1
      // 52: ldc2_w -2051837176150313834
      // 55: lload 2
      // 56: invokedynamic â (Ljava/lang/Object;JJ)D bsm=a/by.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b: dstore 8
      // 5d: aload 1
      // 5e: ldc2_w -2053597130980417261
      // 61: lload 2
      // 62: invokedynamic â (Ljava/lang/Object;JJ)D bsm=a/by.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 67: dstore 10
      // 69: aload 1
      // 6a: ldc2_w -2053498315747198845
      // 6d: lload 2
      // 6e: invokedynamic â (Ljava/lang/Object;JJ)D bsm=a/by.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 73: dstore 12
      // 75: aload 1
      // 76: ldc2_w -2053421596538780046
      // 79: lload 2
      // 7a: invokedynamic â (Ljava/lang/Object;JJ)D bsm=a/by.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7f: dstore 14
      // 81: aload 1
      // 82: ldc2_w -2051470872444018699
      // 85: lload 2
      // 86: invokedynamic â (Ljava/lang/Object;JJ)D bsm=a/by.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8b: dstore 16
      // 8d: aload 1
      // 8e: ldc2_w -2051665079574990374
      // 91: lload 2
      // 92: invokedynamic â (Ljava/lang/Object;JJ)D bsm=a/by.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 97: dstore 18
      // 99: aload 0
      // 9a: dload 16
      // 9c: dload 6
      // 9e: dmul
      // 9f: putfield a/by.O D
      // a2: aload 0
      // a3: dload 10
      // a5: dneg
      // a6: dload 6
      // a8: dmul
      // a9: putfield a/by.X D
      // ac: aload 0
      // ad: dload 10
      // af: dload 18
      // b1: dmul
      // b2: dload 16
      // b4: dload 12
      // b6: dmul
      // b7: dsub
      // b8: dload 6
      // ba: dmul
      // bb: putfield a/by.x D
      // be: aload 0
      // bf: dload 14
      // c1: dneg
      // c2: dload 6
      // c4: dmul
      // c5: putfield a/by.c D
      // c8: aload 0
      // c9: dload 8
      // cb: dload 6
      // cd: dmul
      // ce: putfield a/by.o D
      // d1: aload 0
      // d2: dload 14
      // d4: dload 12
      // d6: dmul
      // d7: dload 8
      // d9: dload 18
      // db: dmul
      // dc: dsub
      // dd: dload 6
      // df: dmul
      // e0: putfield a/by.r D
      // e3: aload 0
      // e4: areturn
      // try (9 -> 17): 18 java/lang/IllegalStateException
      // try (12 -> 29): 29 java/lang/IllegalStateException
   }

   public boolean r(CNk param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/by.b J
      // 03: ldc2_w 93326978026662
      // 06: lxor
      // 07: lstore 2
      // 08: aload 0
      // 09: getfield a/by.O D
      // 0c: aload 1
      // 0d: ldc2_w -2609829851859219240
      // 10: lload 2
      // 11: invokedynamic â (Ljava/lang/Object;JJ)D bsm=a/by.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16: invokestatic java/lang/Double.compare (DD)I
      // 19: ifne cf
      // 1c: aload 0
      // 1d: getfield a/by.X D
      // 20: aload 1
      // 21: ldc2_w -2608071077158413987
      // 24: lload 2
      // 25: invokedynamic â (Ljava/lang/Object;JJ)D bsm=a/by.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a: invokestatic java/lang/Double.compare (DD)I
      // 2d: ifne cf
      // 30: goto 3d
      // 33: ldc2_w -2609564140677253910
      // 36: lload 2
      // 37: invokedynamic O (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/by.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c: athrow
      // 3d: aload 0
      // 3e: getfield a/by.x D
      // 41: aload 1
      // 42: ldc2_w -2607884010577182515
      // 45: lload 2
      // 46: invokedynamic â (Ljava/lang/Object;JJ)D bsm=a/by.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b: invokestatic java/lang/Double.compare (DD)I
      // 4e: ifne cf
      // 51: goto 5e
      // 54: ldc2_w -2609564140677253910
      // 57: lload 2
      // 58: invokedynamic O (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/by.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5d: athrow
      // 5e: aload 0
      // 5f: getfield a/by.c D
      // 62: aload 1
      // 63: ldc2_w -2607959626043949508
      // 66: lload 2
      // 67: invokedynamic â (Ljava/lang/Object;JJ)D bsm=a/by.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6c: invokestatic java/lang/Double.compare (DD)I
      // 6f: ifne cf
      // 72: goto 7f
      // 75: ldc2_w -2609564140677253910
      // 78: lload 2
      // 79: invokedynamic O (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/by.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7e: athrow
      // 7f: aload 0
      // 80: getfield a/by.o D
      // 83: aload 1
      // 84: ldc2_w -2609313191820269637
      // 87: lload 2
      // 88: invokedynamic â (Ljava/lang/Object;JJ)D bsm=a/by.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8d: invokestatic java/lang/Double.compare (DD)I
      // 90: ifne cf
      // 93: goto a0
      // 96: ldc2_w -2609564140677253910
      // 99: lload 2
      // 9a: invokedynamic O (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/by.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9f: athrow
      // a0: aload 0
      // a1: getfield a/by.r D
      // a4: aload 1
      // a5: ldc2_w -2609440036713805420
      // a8: lload 2
      // a9: invokedynamic â (Ljava/lang/Object;JJ)D bsm=a/by.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ae: invokestatic java/lang/Double.compare (DD)I
      // b1: ifne cf
      // b4: goto c1
      // b7: ldc2_w -2609564140677253910
      // ba: lload 2
      // bb: invokedynamic O (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/by.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c0: athrow
      // c1: bipush 1
      // c2: goto d0
      // c5: ldc2_w -2609564140677253910
      // c8: lload 2
      // c9: invokedynamic O (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/by.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ce: athrow
      // cf: bipush 0
      // d0: ireturn
      // try (4 -> 20): 21 java/lang/IllegalStateException
      // try (12 -> 33): 34 java/lang/IllegalStateException
      // try (25 -> 46): 47 java/lang/IllegalStateException
      // try (38 -> 59): 60 java/lang/IllegalStateException
      // try (51 -> 72): 73 java/lang/IllegalStateException
      // try (64 -> 79): 79 java/lang/IllegalStateException
   }

   @Override
   public double p() {
      return this.O;
   }

   @Override
   public double P() {
      return this.X;
   }

   @Override
   public double A() {
      return this.x;
   }

   @Override
   public double q() {
      return this.c;
   }

   @Override
   public double D() {
      return this.o;
   }

   @Override
   public double L() {
      return this.r;
   }

   public static void Q(boolean var0) {
      C = var0;
   }

   public static boolean h() {
      return C;
   }

   public static boolean I() {
      boolean var0 = h();
      return !var0;
   }

   static {
      long var0 = b ^ 103838481075280L;
      c();
      if (!b<"O">(1963327830862661342L, var0)) {
         b<"O">(true, 1961758702491043271L, var0);
      }
   }

   private static IllegalStateException a(IllegalStateException var0) {
      return var0;
   }

   private static int e(long var0, long var2) {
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
         case 0 -> 45;
         case 1 -> 39;
         case 2 -> 6;
         case 3 -> 14;
         case 4 -> 42;
         case 5 -> 58;
         case 6 -> 1;
         case 7 -> 56;
         case 8 -> 5;
         case 9 -> 55;
         case 10 -> 7;
         case 11 -> 0;
         case 12 -> 31;
         case 13 -> 26;
         case 14 -> 11;
         case 15 -> 19;
         case 16 -> 8;
         case 17 -> 46;
         case 18 -> 17;
         case 19 -> 4;
         case 20 -> 60;
         case 21 -> 29;
         case 22 -> 54;
         case 23 -> 47;
         case 24 -> 32;
         case 25 -> 49;
         case 26 -> 3;
         case 27 -> 52;
         case 28 -> 16;
         case 29 -> 22;
         case 30 -> 38;
         case 31 -> 63;
         case 32 -> 13;
         case 33 -> 33;
         case 34 -> 57;
         case 35 -> 53;
         case 36 -> 18;
         case 37 -> 24;
         case 38 -> 15;
         case 39 -> 25;
         case 40 -> 37;
         case 41 -> 20;
         case 42 -> 40;
         case 43 -> 34;
         case 44 -> 9;
         case 45 -> 28;
         case 46 -> 41;
         case 47 -> 2;
         case 48 -> 48;
         case 49 -> 10;
         case 50 -> 50;
         case 51 -> 51;
         case 52 -> 36;
         case 53 -> 61;
         case 54 -> 12;
         case 55 -> 59;
         case 56 -> 62;
         case 57 -> 30;
         case 58 -> 43;
         case 59 -> 23;
         case 60 -> 21;
         case 61 -> 27;
         case 62 -> 44;
         default -> 35;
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

   private static void c() {
      f[0] = "n\u0001~\\J";
      f[1] = double.class;
      g[1] = "java/lang/Double";
      f[2] = ",WN[";
      f[3] = boolean.class;
      g[3] = "java/lang/Boolean";
      f[4] = "aOIo\nZj@X mZgKXoHe\u007fOKkaNhKOzMYe";
      f[5] = "Yb\u0015x";
      f[6] = void.class;
      g[6] = "java/lang/Void";
      f[7] = "\r}\f!HT\u0006r\u001dn)Z\ry\u00194";
      f[8] = "N8+Ue}A.(*FMS95L2)]{-*";
      f[9] = "g|*\u0000\u0012':ex\u0019#\u001a^?w\u001a\u0012j'`x\u0004E[";
      f[10] = "Y\u001f;$8wV\t8[\u0013GD\u001e%=o#J\\=[";
      f[11] = "[Xi{\u000f:TNj\u0004\u0002\nFYwbXnH\u001bo\u0004";
      f[12] = "H-b0\\)\u0018)vc<5st\u007f \r|\n+p>ZMO q:^'\u001f# .<";
      f[13] = "3.9\u0004\u0017e<8:{\bU./'\u001d@1 m?{";
      f[14] = "\u0002 \u0005\u0019\u000f\r_9W\u0000>\u0018;b\u0002\u0018WJ\u0007(L\u0012Bq\u0000gY\u0014\u0005MJ)S\u0001>";
      f[15] = "\u0013g@P\u001aTN~\u0012I+H*$\u001dJ\u001a\u0019S{\u0012TM(";
      f[16] = "b\u000b&\"{A?\u0012t;J_[\fd$,\r?\u0002&<JC \u0010yv.Mb\b\u001f81_=B{6sG[\fd$,\r?\u0002&<JC \u0010yv.Mb\b\u001f81_=B{6sG[Kf\u007f.\f'\u0016\u007f-7=";
      f[17] = "\u0011cX$*\u0016AgLwJ\u0012*:E4{CSeJ*,r";
      f[18] = "r/%v\u0019M\"+1%y`Iv8fH\u00180)7x\u001f)";
      f[19] = "q)It\n\u0004,0\u001bm;!Hj\u0014n\nI15\u001bp]xt>\u001atY\u0012$=K`;";
      f[20] = "s\u0015!?k-|\u0003\"@T\u001dn\u0014?&<y`V'@";
      f[21] = "\u0013\u0018Zq\u001b:N\u0001\bh*=*\u001f\u0018wLvN\u0011Zo*8Q\u0003\u0005%N6\u0013\u001bckQ$LQ\u0007e\u0013<*\u001f\u0018wLvN\u0011Zo*8Q\u0003\u0005%N6\u0013\u001bckQ$LQ\u0007e\u0013<*X\u001a,NwV\u0005\u0003~WF";
      f[22] = "'&\u00126BE(0\u0011Ilu:'\f/\u0015\u00114e\u0014I";
      f[23] = "9ko\u0002_d6}l}AT$jq\u001b\b0*(i}";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, by.class.getClassLoader());
            f[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field c(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field d(Class var0, String var1, Class var2) {
      Field var3 = c(var0, var1, var2);
      if (var3 != null) {
         return var3;
      }

      Class[] var4 = var0.getInterfaces();
      if (var4 != null) {
         for (int var5 = 0; var5 < var4.length; var5++) {
            var3 = d(var4[var5], var1, var2);
            if (var3 != null) {
               return var3;
            }
         }
      }

      return null;
   }

   private static Field g(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = g[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = c(var12, var10, var11);
         if (var13 != null) {
            f[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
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
            var12 = f(510568596833628L, 0L);
         }
      }
   }

   private static Method c(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method d(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = c(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      }

      Class[] var6 = var0.getInterfaces();
      if (var6 != null) {
         for (int var7 = 0; var7 < var6.length; var7++) {
            var5 = d(var6[var7], var1, var2, var3, var4);
            if (var5 != null) {
               return var5;
            }
         }
      }

      return null;
   }

   private static Method h(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = g[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
         var15 = f(Long.parseLong(var6.substring(var12, var17), 36), 0L);
         if (var16 < var13) {
            var14[var16] = var15;
         }

         var12 = var17 + 1;
      }

      Class var23 = var8;

      while (true) {
         Method var26 = c(var23, var10, var15, var13, var14);
         if (var26 != null) {
            f[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(510568596833628L, 0L);
            break;
         }
      }

      var23 = var8;

      while (true) {
         Class[] var27;
         if ((var27 = var23.getInterfaces()) != null) {
            for (int var18 = 0; var18 < var27.length; var18++) {
               Method var19 = d(var27[var18], var10, var15, var13, var14);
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
            var23 = f(510568596833628L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'x' && var8 != 209 && var8 != 235 && var8 != 'J') {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 226) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'O') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'x') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 209) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 235) {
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

   private static Object b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = b(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/by" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
