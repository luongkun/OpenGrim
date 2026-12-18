package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Arrays;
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

public class vJ implements Ft {
   private static final int D;
   private final float g;
   private float[] B;
   private double[] F;
   private int H;
   private static int[] n;
   private static final long a = odd.IX(MethodHandles.lookup().lookupClass());
   private static final long[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[17];
   private static final String[] f = new String[17];

   vJ(long var1, float var3, int var4) {
      var1 = a ^ var1;
      super();
      this.B = new float[a<"k">(21187, 7015137637970860171L ^ var1)];
      this.F = new double[a<"k">(31010, 6381010396236051305L ^ var1)];
      this.g = var3;
      b<"Û">(this, var4, 3155848590385166384L, var1);
   }

   @Override
   public int a() {
      return this.H;
   }

   @Override
   public double h() {
      long var1 = a ^ 95330063462056L;
      return b<"Û">(this, this.H, 1448351615179033603L, var1);
   }

   @Override
   public double r(int var1) {
      long var2 = a ^ 93718399025355L;
      int[] var10000 = b<"ª">(-5008795602437514880L, var2);
      double var5 = 0.0;
      int var7 = var1;
      int[] var4 = var10000;

      while (true) {
         if (var7 > 0) {
            var8 = var5;
            if (var4 != null) {
               break;
            }

            var5 += this.F[var7];
            var7 -= var7 & -var7;
            if (var4 == null) {
               continue;
            }
         }

         var8 = var5;
         break;
      }

      return var8;
   }

   @Override
   public int V(double param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/vJ.a J
      // 03: ldc2_w 26216405690911
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w -3411076475967622316
      // 0b: lload 3
      // 0c: invokedynamic ª (JJ)[I bsm=a/vJ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 5
      // 13: aload 0
      // 14: getfield a/vJ.H I
      // 17: aload 5
      // 19: ifnonnull 39
      // 1c: ifne 38
      // 1f: goto 2c
      // 22: ldc2_w -3409308673930068017
      // 25: lload 3
      // 26: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/vJ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b: athrow
      // 2c: bipush 0
      // 2d: ireturn
      // 2e: ldc2_w -3409308673930068017
      // 31: lload 3
      // 32: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/vJ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: athrow
      // 38: bipush 0
      // 39: istore 6
      // 3b: dload 1
      // 3c: dstore 7
      // 3e: aload 0
      // 3f: getfield a/vJ.H I
      // 42: invokestatic java/lang/Integer.highestOneBit (I)I
      // 45: istore 9
      // 47: iload 9
      // 49: ifle c7
      // 4c: iload 6
      // 4e: iload 9
      // 50: iadd
      // 51: istore 10
      // 53: aload 5
      // 55: ifnonnull c2
      // 58: iload 10
      // 5a: aload 0
      // 5b: aload 5
      // 5d: ifnonnull ca
      // 60: goto 6d
      // 63: ldc2_w -3409308673930068017
      // 66: lload 3
      // 67: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/vJ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6c: athrow
      // 6d: getfield a/vJ.H I
      // 70: if_icmpgt bc
      // 73: goto 80
      // 76: ldc2_w -3409308673930068017
      // 79: lload 3
      // 7a: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/vJ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7f: athrow
      // 80: aload 0
      // 81: getfield a/vJ.F [D
      // 84: iload 10
      // 86: daload
      // 87: dload 7
      // 89: dcmpg
      // 8a: aload 5
      // 8c: ifnonnull c0
      // 8f: goto 9c
      // 92: ldc2_w -3409308673930068017
      // 95: lload 3
      // 96: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/vJ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9b: athrow
      // 9c: ifgt bc
      // 9f: goto ac
      // a2: ldc2_w -3409308673930068017
      // a5: lload 3
      // a6: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/vJ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ab: athrow
      // ac: iload 10
      // ae: istore 6
      // b0: dload 7
      // b2: aload 0
      // b3: getfield a/vJ.F [D
      // b6: iload 10
      // b8: daload
      // b9: dsub
      // ba: dstore 7
      // bc: iload 9
      // be: bipush 1
      // bf: ishr
      // c0: istore 9
      // c2: aload 5
      // c4: ifnull 47
      // c7: iload 6
      // c9: aload 0
      // ca: getfield a/vJ.H I
      // cd: bipush 1
      // ce: isub
      // cf: invokestatic java/lang/Math.min (II)I
      // d2: ireturn
      // try (8 -> 13): 14 a/Pl
      // try (12 -> 20): 20 a/Pl
      // try (38 -> 44): 45 a/Pl
      // try (40 -> 51): 52 a/Pl
      // try (49 -> 64): 65 a/Pl
      // try (56 -> 70): 71 a/Pl
   }

   @Override
   public float o() {
      return Float.NaN;
   }

   @Override
   public void e(int param1, float param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/vJ.a J
      // 03: ldc2_w 125394923912729
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w -4274186695078107310
      // 0b: lload 3
      // 0c: invokedynamic ª (JJ)[I bsm=a/vJ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 5
      // 13: aload 5
      // 15: fload 2
      // 16: aload 0
      // 17: getfield a/vJ.B [F
      // 1a: iload 1
      // 1b: faload
      // 1c: fsub
      // 1d: fstore 6
      // 1f: ifnonnull 48
      // 22: fload 6
      // 24: fconst_0
      // 25: fcmpl
      // 26: ifne 41
      // 29: goto 36
      // 2c: ldc2_w -4275651010412385335
      // 2f: lload 3
      // 30: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/vJ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: athrow
      // 36: return
      // 37: ldc2_w -4275651010412385335
      // 3a: lload 3
      // 3b: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/vJ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40: athrow
      // 41: aload 0
      // 42: getfield a/vJ.B [F
      // 45: iload 1
      // 46: fload 2
      // 47: fastore
      // 48: iload 1
      // 49: bipush 1
      // 4a: iadd
      // 4b: istore 7
      // 4d: iload 7
      // 4f: aload 0
      // 50: getfield a/vJ.H I
      // 53: if_icmpgt 73
      // 56: aload 0
      // 57: getfield a/vJ.F [D
      // 5a: iload 7
      // 5c: dup2
      // 5d: daload
      // 5e: fload 6
      // 60: f2d
      // 61: dadd
      // 62: dastore
      // 63: aload 5
      // 65: iload 7
      // 67: iload 7
      // 69: iload 7
      // 6b: ineg
      // 6c: iand
      // 6d: iadd
      // 6e: istore 7
      // 70: ifnull 4d
      // 73: return
      // try (16 -> 21): 22 a/Pl
      // try (17 -> 27): 27 a/Pl
   }

   @Override
   public void Q(int var1) {
      long var2 = a ^ 64494577172199L;
      long var4 = var2 ^ 74808354012146L;
      long var6 = var2 ^ 18866428851564L;
      Object[] var10004 = new Object[]{null, var6};
      var10004[0] = var1;
      b<"Û">(this, var10004, 312566384274455193L, var2);
      Arrays.fill(this.B, 0, var1, this.g);
      this.H = var1;
      b<"Û">(this, new Object[]{var4}, 312617164803085769L, var2);
   }

   @Override
   public void t(int var1, int var2) {
      long var3 = a ^ 4303399950718L;
      long var5 = var3 ^ 137748386241643L;
      long var7 = var3 ^ 44431574471413L;
      int var10001 = this.H + var2;
      Object[] var10004 = new Object[]{null, var7};
      var10004[0] = var10001;
      b<"Û">(this, var10004, -6643007114269385472L, var3);
      System.arraycopy(this.B, var1, this.B, var1 + var2, this.H - var1);
      Arrays.fill(this.B, var1, var1 + var2, this.g);
      this.H += var2;
      b<"Û">(this, new Object[]{var5}, -6642920612375580080L, var3);
   }

   @Override
   public void r(int var1, int var2) {
      long var3 = a ^ 30451278986384L;
      long var5 = var3 ^ 111119405152645L;
      System.arraycopy(this.B, var1 + var2, this.B, var1, this.H - var1 - var2);
      this.H -= var2;
      b<"Û">(this, new Object[]{var5}, 441777991537727422L, var3);
   }

   @Override
   public void B(int param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/vJ.a J
      // 03: ldc2_w 55230144837665
      // 06: lxor
      // 07: lstore 3
      // 08: lload 3
      // 09: dup2
      // 0a: ldc2_w 84227398352180
      // 0d: lxor
      // 0e: lstore 5
      // 10: pop2
      // 11: ldc2_w 4798385189621834090
      // 14: lload 3
      // 15: invokedynamic ª (JJ)[I bsm=a/vJ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a: astore 7
      // 1c: aload 7
      // 1e: aload 0
      // 1f: getfield a/vJ.B [F
      // 22: iload 1
      // 23: faload
      // 24: fstore 8
      // 26: ifnonnull 5a
      // 29: iload 1
      // 2a: iload 2
      // 2b: if_icmpge 5f
      // 2e: goto 3b
      // 31: ldc2_w 4796780278508482033
      // 34: lload 3
      // 35: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/vJ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a: athrow
      // 3b: aload 0
      // 3c: getfield a/vJ.B [F
      // 3f: iload 1
      // 40: bipush 1
      // 41: iadd
      // 42: aload 0
      // 43: getfield a/vJ.B [F
      // 46: iload 1
      // 47: iload 2
      // 48: iload 1
      // 49: isub
      // 4a: invokestatic java/lang/System.arraycopy (Ljava/lang/Object;ILjava/lang/Object;II)V
      // 4d: goto 5a
      // 50: ldc2_w 4796780278508482033
      // 53: lload 3
      // 54: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/vJ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 59: athrow
      // 5a: aload 7
      // 5c: ifnull 7e
      // 5f: aload 0
      // 60: getfield a/vJ.B [F
      // 63: iload 2
      // 64: aload 0
      // 65: getfield a/vJ.B [F
      // 68: iload 2
      // 69: bipush 1
      // 6a: iadd
      // 6b: iload 1
      // 6c: iload 2
      // 6d: isub
      // 6e: invokestatic java/lang/System.arraycopy (Ljava/lang/Object;ILjava/lang/Object;II)V
      // 71: goto 7e
      // 74: ldc2_w 4796780278508482033
      // 77: lload 3
      // 78: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/vJ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7d: athrow
      // 7e: aload 0
      // 7f: getfield a/vJ.B [F
      // 82: iload 2
      // 83: fload 8
      // 85: fastore
      // 86: aload 0
      // 87: lload 5
      // 89: bipush 1
      // 8a: anewarray 4
      // 8d: dup_x2
      // 8e: dup_x2
      // 8f: pop
      // 90: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 93: bipush 0
      // 94: swap
      // 95: aastore
      // 96: ldc2_w 4796521845789709071
      // 99: lload 3
      // 9a: invokedynamic Û (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/vJ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9f: return
      // try (20 -> 24): 25 a/Pl
      // try (21 -> 41): 42 a/Pl
      // try (46 -> 60): 61 a/Pl
   }

   private void a(Object[] param1) {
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
      // 0e: checkcast java/lang/Integer
      // 11: invokevirtual java/lang/Integer.intValue ()I
      // 14: istore 4
      // 16: pop
      // 17: getstatic a/vJ.a J
      // 1a: lload 2
      // 1b: lxor
      // 1c: lstore 2
      // 1d: ldc2_w -8390441751335507854
      // 20: lload 2
      // 21: invokedynamic ª (JJ)[I bsm=a/vJ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26: astore 5
      // 28: aload 0
      // 29: getfield a/vJ.B [F
      // 2c: arraylength
      // 2d: aload 5
      // 2f: ifnonnull 5d
      // 32: iload 4
      // 34: if_icmpge 7b
      // 37: goto 44
      // 3a: ldc2_w -8391905426849585943
      // 3d: lload 2
      // 3e: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/vJ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43: athrow
      // 44: iload 4
      // 46: bipush 2
      // 47: aload 0
      // 48: getfield a/vJ.B [F
      // 4b: arraylength
      // 4c: imul
      // 4d: invokestatic java/lang/Math.max (II)I
      // 50: goto 5d
      // 53: ldc2_w -8391905426849585943
      // 56: lload 2
      // 57: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/vJ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c: athrow
      // 5d: istore 6
      // 5f: aload 0
      // 60: aload 0
      // 61: getfield a/vJ.B [F
      // 64: iload 6
      // 66: invokestatic java/util/Arrays.copyOf ([FI)[F
      // 69: putfield a/vJ.B [F
      // 6c: aload 0
      // 6d: aload 0
      // 6e: getfield a/vJ.F [D
      // 71: iload 6
      // 73: bipush 1
      // 74: iadd
      // 75: invokestatic java/util/Arrays.copyOf ([DI)[D
      // 78: putfield a/vJ.F [D
      // 7b: return
      // try (22 -> 29): 30 a/Pl
      // try (27 -> 41): 42 a/Pl
   }

   private void l(Object[] param1) {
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
      // 0c: getstatic a/vJ.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: ldc2_w 4976896018933982956
      // 15: lload 2
      // 16: invokedynamic ª (JJ)[I bsm=a/vJ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: bipush 1
      // 1c: istore 5
      // 1e: astore 4
      // 20: iload 5
      // 22: aload 0
      // 23: getfield a/vJ.H I
      // 26: if_icmpgt 60
      // 29: aload 4
      // 2b: lconst_0
      // 2c: lload 2
      // 2d: lcmp
      // 2e: ifgt 4a
      // 31: ifnonnull 63
      // 34: aload 0
      // 35: getfield a/vJ.F [D
      // 38: iload 5
      // 3a: aload 0
      // 3b: getfield a/vJ.B [F
      // 3e: iload 5
      // 40: bipush 1
      // 41: isub
      // 42: faload
      // 43: f2d
      // 44: dastore
      // 45: aload 4
      // 47: iinc 5 1
      // 4a: ifnull 20
      // 4d: lload 2
      // 4e: lconst_1
      // 4f: lcmp
      // 50: iflt 29
      // 53: goto 60
      // 56: ldc2_w 4978627515601054327
      // 59: lload 2
      // 5a: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/vJ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f: athrow
      // 60: bipush 1
      // 61: istore 5
      // 63: iload 5
      // 65: lload 2
      // 66: ldc2_w -2780226218482689780
      // 69: lcmp
      // 6a: ifle 7d
      // 6d: aload 0
      // 6e: getfield a/vJ.H I
      // 71: if_icmpgt c6
      // 74: iload 5
      // 76: iload 5
      // 78: iload 5
      // 7a: ineg
      // 7b: iand
      // 7c: iadd
      // 7d: istore 6
      // 7f: aload 4
      // 81: lload 2
      // 82: lconst_1
      // 83: lcmp
      // 84: ifle c3
      // 87: ifnonnull c1
      // 8a: iload 6
      // 8c: aload 0
      // 8d: getfield a/vJ.H I
      // 90: if_icmpgt be
      // 93: goto a0
      // 96: ldc2_w 4978627515601054327
      // 99: lload 2
      // 9a: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/vJ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9f: athrow
      // a0: aload 0
      // a1: getfield a/vJ.F [D
      // a4: iload 6
      // a6: dup2
      // a7: daload
      // a8: aload 0
      // a9: getfield a/vJ.F [D
      // ac: iload 5
      // ae: daload
      // af: dadd
      // b0: dastore
      // b1: goto be
      // b4: ldc2_w 4978627515601054327
      // b7: lload 2
      // b8: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/vJ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bd: athrow
      // be: iinc 5 1
      // c1: aload 4
      // c3: ifnull 63
      // c6: lconst_1
      // c7: lload 2
      // c8: lcmp
      // c9: ifgt 74
      // cc: return
      // try (22 -> 42): 47 a/Pl
      // try (68 -> 78): 79 a/Pl
      // try (74 -> 94): 95 a/Pl
   }

   public static void C(int[] var0) {
      n = var0;
   }

   public static int[] q() {
      return n;
   }

   static {
      long var11 = a ^ 5600950768770L;
      b();
      b<"ª">(null, -1282640862915685843L, var11);
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var6 = new long[3];
      int var3 = 0;
      String var4 = "\u0095úu\f\u0095\u009d\u0006? \u0088E\u0001Ê\u0010½Ví8Pð`Ig\u0093";
      int var5 = "\u0095úu\f\u0095\u009d\u0006? \u0088E\u0001Ê\u0010½Ví8Pð`Ig\u0093".length();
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
      D = a<"k">(28617, var11 ^ 116457470307082361L);
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 8576;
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
         throw new RuntimeException("a/vJ", var15);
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
         throw new RuntimeException("a/vJ" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 29;
         case 1 -> 33;
         case 2 -> 2;
         case 3 -> 21;
         case 4 -> 5;
         case 5 -> 13;
         case 6 -> 20;
         case 7 -> 34;
         case 8 -> 54;
         case 9 -> 50;
         case 10 -> 57;
         case 11 -> 22;
         case 12 -> 51;
         case 13 -> 17;
         case 14 -> 32;
         case 15 -> 12;
         case 16 -> 18;
         case 17 -> 60;
         case 18 -> 26;
         case 19 -> 3;
         case 20 -> 46;
         case 21 -> 35;
         case 22 -> 37;
         case 23 -> 30;
         case 24 -> 39;
         case 25 -> 41;
         case 26 -> 7;
         case 27 -> 56;
         case 28 -> 55;
         case 29 -> 63;
         case 30 -> 0;
         case 31 -> 59;
         case 32 -> 31;
         case 33 -> 24;
         case 34 -> 15;
         case 35 -> 43;
         case 36 -> 62;
         case 37 -> 53;
         case 38 -> 9;
         case 39 -> 42;
         case 40 -> 52;
         case 41 -> 48;
         case 42 -> 8;
         case 43 -> 25;
         case 44 -> 4;
         case 45 -> 61;
         case 46 -> 19;
         case 47 -> 49;
         case 48 -> 11;
         case 49 -> 16;
         case 50 -> 38;
         case 51 -> 47;
         case 52 -> 28;
         case 53 -> 40;
         case 54 -> 44;
         case 55 -> 6;
         case 56 -> 27;
         case 57 -> 45;
         case 58 -> 23;
         case 59 -> 58;
         case 60 -> 14;
         case 61 -> 36;
         case 62 -> 1;
         default -> 10;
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

   private static void b() {
      e[0] = "H#R3";
      e[1] = int.class;
      f[1] = "java/lang/Integer";
      e[2] = void.class;
      f[2] = "java/lang/Void";
      e[3] = "ad\u000b*J`\u0014D\u0000%[/uJ\u000b._u\u0001";
      e[4] = "b;`H";
      e[5] = "x?";
      e[6] = double.class;
      f[6] = "java/lang/Double";
      e[7] = "\u000148\u000e\f>t\u00143\u0001\u001dq\u0015\u001a8\n\u0019+a";
      e[8] = "8/";
      e[9] = ")Zq\u0019E^\"U`V$P)^d\f";
      e[10] = "\u001d\u001aKr&\u001b\u0002\u0013\t\u0000Ny\u0007SV;~\tI\u0013\f\u0000.\tI\u000fDex\u0000\u0018\u00025";
      e[11] = "TzSra6Ks\u0011\u00009T\u000by\u0013;nn\u00002LyPnJ<\u0016>je\u0001cT\u0000";
      e[12] = "Y;L}UQF2\u000e\u000f\r3\u0001\u007f\u000bf\u0007\rR2Wmd\nLr_~\u0001\\E#R\u000f";
      e[13] = "1e@.j\u0012.l\u0002\\\u0010pj-W;1\u001b1~X;[I$,S->\u001f-}^\\";
      e[14] = ":\fY\u0013$l%\u0005\u001bao\u000e EDZ|~n\u0005\u001ea)>b\u001a\u001d\u000bn6\"O'";
      e[15] = "nv}s1kq\u007f?\u0001d\t62:hc7e\u007ffc\u00000{?npefrnc\u0001";
      e[16] = "E;\u0019,\u00136Z2[^[T\u001es\u000e9H?E \u00019\"";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4], false, vJ.class.getClassLoader());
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
            var12 = b(645333132804812L, 0L);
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
            var23 = b(645333132804812L, 0L);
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
            var23 = b(645333132804812L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'l' && var8 != 220 && var8 != 'R' && var8 != 254) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 219) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 170) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'l') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 220) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'R') {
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
         throw new RuntimeException("a/vJ" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
