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
import java.util.AbstractMap.SimpleImmutableEntry;

public class iO {
   private final SV K;
   private final int M;
   private final double[] l;
   private final double[] e;
   private final double[] a;
   private final double[] V;
   private final double[] O;
   private static final long b = odd.fO(MethodHandles.lookup().lookupClass());
   private static final Object[] c = new Object[25];
   private static final String[] d = new String[25];

   iO(int param1, int param2, char param3, SV param4, double[] param5) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: iload 1
      // 001: i2l
      // 002: bipush 32
      // 004: lshl
      // 005: iload 2
      // 006: i2l
      // 007: bipush 48
      // 009: lshl
      // 00a: bipush 32
      // 00c: lushr
      // 00d: lor
      // 00e: iload 3
      // 00f: i2l
      // 010: bipush 48
      // 012: lshl
      // 013: bipush 48
      // 015: lushr
      // 016: lor
      // 017: getstatic a/iO.b J
      // 01a: lxor
      // 01b: lstore 6
      // 01d: aload 0
      // 01e: invokespecial java/lang/Object.<init> ()V
      // 021: aload 0
      // 022: aload 4
      // 024: putfield a/iO.K La/SV;
      // 027: aload 0
      // 028: aload 5
      // 02a: arraylength
      // 02b: putfield a/iO.M I
      // 02e: aload 0
      // 02f: getfield a/iO.M I
      // 032: ifne 03e
      // 035: new java/lang/IllegalArgumentException
      // 038: dup
      // 039: aconst_null
      // 03a: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 03d: athrow
      // 03e: aload 4
      // 040: ldc2_w -7070521669235901494
      // 043: lload 6
      // 045: invokedynamic £ (Ljava/lang/Object;JJ)I bsm=a/iO.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04a: iload 1
      // 04b: ifle 0ae
      // 04e: aload 0
      // 04f: getfield a/iO.M I
      // 052: if_icmpeq 07b
      // 055: new java/lang/IllegalArgumentException
      // 058: dup
      // 059: aload 4
      // 05b: ldc2_w -7070521669235901494
      // 05e: lload 6
      // 060: invokedynamic £ (Ljava/lang/Object;JJ)I bsm=a/iO.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 065: aload 0
      // 066: getfield a/iO.M I
      // 069: pop
      // 06a: pop
      // 06b: aconst_null
      // 06c: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 06f: athrow
      // 070: ldc2_w -7070163353324027540
      // 073: lload 6
      // 075: invokedynamic ò (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/iO.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07a: athrow
      // 07b: aload 0
      // 07c: aload 0
      // 07d: getfield a/iO.M I
      // 080: newarray 7
      // 082: putfield a/iO.l [D
      // 085: aload 0
      // 086: aload 0
      // 087: getfield a/iO.M I
      // 08a: newarray 7
      // 08c: putfield a/iO.e [D
      // 08f: aload 0
      // 090: aload 0
      // 091: getfield a/iO.M I
      // 094: newarray 7
      // 096: putfield a/iO.a [D
      // 099: aload 0
      // 09a: aload 0
      // 09b: getfield a/iO.M I
      // 09e: newarray 7
      // 0a0: putfield a/iO.V [D
      // 0a3: aload 0
      // 0a4: aload 0
      // 0a5: getfield a/iO.M I
      // 0a8: newarray 7
      // 0aa: putfield a/iO.O [D
      // 0ad: bipush 0
      // 0ae: istore 8
      // 0b0: iload 8
      // 0b2: aload 0
      // 0b3: getfield a/iO.M I
      // 0b6: if_icmpge 112
      // 0b9: aload 5
      // 0bb: iload 3
      // 0bc: ifle 103
      // 0bf: iload 8
      // 0c1: daload
      // 0c2: invokestatic java/lang/Double.isFinite (D)Z
      // 0c5: ifne 0f3
      // 0c8: goto 0d6
      // 0cb: ldc2_w -7070163353324027540
      // 0ce: lload 6
      // 0d0: invokedynamic ò (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/iO.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d5: athrow
      // 0d6: new java/lang/IllegalArgumentException
      // 0d9: dup
      // 0da: iload 8
      // 0dc: aload 5
      // 0de: iload 8
      // 0e0: daload
      // 0e1: pop2
      // 0e2: pop
      // 0e3: aconst_null
      // 0e4: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 0e7: athrow
      // 0e8: ldc2_w -7070163353324027540
      // 0eb: lload 6
      // 0ed: invokedynamic ò (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/iO.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f2: athrow
      // 0f3: aload 0
      // 0f4: getfield a/iO.l [D
      // 0f7: iload 8
      // 0f9: aload 5
      // 0fb: iload 8
      // 0fd: daload
      // 0fe: dastore
      // 0ff: aload 0
      // 100: getfield a/iO.a [D
      // 103: iload 8
      // 105: aload 5
      // 107: iload 8
      // 109: daload
      // 10a: dastore
      // 10b: iload 1
      // 10c: iinc 8 1
      // 10f: ifge 0b0
      // 112: return
      // try (38 -> 60): 60 java/lang/IllegalArgumentException
      // try (91 -> 102): 103 java/lang/IllegalArgumentException
      // try (95 -> 118): 118 java/lang/IllegalArgumentException
   }

   public int d() {
      return this.M;
   }

   public double D(int var1) {
      return this.l[var1];
   }

   public double U(int var1) {
      return this.e[var1];
   }

   public double L(int var1) {
      return this.a[var1];
   }

   public double g(int var1) {
      return this.V[var1];
   }

   public double z(int var1) {
      return this.O[var1];
   }

   public void H(int var1, double var2, double var4) {
      this.l[var1] = var2;
      this.e[var1] = var4;
   }

   public double f(int var1, double var2) {
      long var4 = b ^ 130959937607800L;
      return a<"£">(a<"£">(this.K, new Object[]{var1}, 7905359542241300015L, var4), var2, 7905491723879913235L, var4);
   }

   public boolean t(int var1, double var2, double var4) {
      long var6 = b ^ 137340194455614L;
      return a<"£">(a<"£">(this.K, new Object[]{var1}, -724110402312006039L, var6), var2, var4, -723393750380174839L, var6);
   }

   public double T(int var1, double var2) {
      long var4 = b ^ 55635689368615L;
      return a<"£">(a<"£">(this.K, new Object[]{var1}, -7355997650723374480L, var4), var2, -7355530066698234047L, var4);
   }

   void r(Object[] param1) {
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
      // 0e: checkcast [D
      // 11: astore 4
      // 13: pop
      // 14: getstatic a/iO.b J
      // 17: lload 2
      // 18: lxor
      // 19: lstore 2
      // 1a: aload 4
      // 1c: arraylength
      // 1d: aload 0
      // 1e: getfield a/iO.M I
      // 21: if_icmpeq 42
      // 24: new java/lang/IllegalArgumentException
      // 27: dup
      // 28: aconst_null
      // 29: aload 4
      // 2b: arraylength
      // 2c: aload 0
      // 2d: getfield a/iO.M I
      // 30: pop
      // 31: pop
      // 32: pop
      // 33: aconst_null
      // 34: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 37: athrow
      // 38: ldc2_w -114112649431194905
      // 3b: lload 2
      // 3c: invokedynamic ò (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/iO.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41: athrow
      // 42: bipush 0
      // 43: istore 5
      // 45: iload 5
      // 47: aload 0
      // 48: getfield a/iO.M I
      // 4b: if_icmpge 8f
      // 4e: aload 4
      // 50: iload 5
      // 52: daload
      // 53: invokestatic java/lang/Double.isFinite (D)Z
      // 56: ifne 84
      // 59: goto 66
      // 5c: ldc2_w -114112649431194905
      // 5f: lload 2
      // 60: invokedynamic ò (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/iO.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 65: athrow
      // 66: new java/lang/IllegalArgumentException
      // 69: dup
      // 6a: aconst_null
      // 6b: iload 5
      // 6d: aload 4
      // 6f: iload 5
      // 71: daload
      // 72: pop2
      // 73: pop
      // 74: pop
      // 75: aconst_null
      // 76: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 79: athrow
      // 7a: ldc2_w -114112649431194905
      // 7d: lload 2
      // 7e: invokedynamic ò (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/iO.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 83: athrow
      // 84: iinc 5 1
      // 87: lload 2
      // 88: ldc2_w 4730802264026825697
      // 8b: lcmp
      // 8c: iflt 45
      // 8f: return
      // try (17 -> 35): 35 java/lang/IllegalArgumentException
      // try (41 -> 50): 51 java/lang/IllegalArgumentException
      // try (45 -> 68): 68 java/lang/IllegalArgumentException
   }

   boolean F(Object[] param1) {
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
      // 0e: checkcast [D
      // 11: astore 2
      // 12: pop
      // 13: getstatic a/iO.b J
      // 16: lload 3
      // 17: lxor
      // 18: lstore 3
      // 19: bipush 0
      // 1a: istore 5
      // 1c: iload 5
      // 1e: aload 0
      // 1f: getfield a/iO.M I
      // 22: if_icmpge 5e
      // 25: aload 2
      // 26: iload 5
      // 28: daload
      // 29: aload 0
      // 2a: getfield a/iO.a [D
      // 2d: iload 5
      // 2f: daload
      // 30: dcmpl
      // 31: ldc2_w 74162939457524946
      // 34: lload 3
      // 35: lcmp
      // 36: ifle 5f
      // 39: ifeq 55
      // 3c: goto 49
      // 3f: ldc2_w 8700254116579632176
      // 42: lload 3
      // 43: invokedynamic ò (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/iO.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48: athrow
      // 49: bipush 0
      // 4a: ireturn
      // 4b: ldc2_w 8700254116579632176
      // 4e: lload 3
      // 4f: invokedynamic ò (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/iO.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54: athrow
      // 55: iinc 5 1
      // 58: lconst_0
      // 59: lload 3
      // 5a: lcmp
      // 5b: iflt 1c
      // 5e: bipush 1
      // 5f: ireturn
      // try (19 -> 36): 37 java/lang/IllegalArgumentException
      // try (23 -> 43): 43 java/lang/IllegalArgumentException
   }

   boolean C(Object[] param1) {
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
      // 0a: lstore 3
      // 0b: dup
      // 0c: bipush 1
      // 0d: aaload
      // 0e: checkcast [D
      // 11: astore 2
      // 12: pop
      // 13: getstatic a/iO.b J
      // 16: lload 3
      // 17: lxor
      // 18: lstore 3
      // 19: bipush 0
      // 1a: istore 5
      // 1c: iload 5
      // 1e: aload 0
      // 1f: getfield a/iO.M I
      // 22: if_icmpge 7b
      // 25: aload 2
      // 26: iload 5
      // 28: daload
      // 29: aload 0
      // 2a: getfield a/iO.l [D
      // 2d: iload 5
      // 2f: daload
      // 30: dcmpl
      // 31: lload 3
      // 32: lconst_0
      // 33: lcmp
      // 34: iflt 7c
      // 37: lload 3
      // 38: lconst_0
      // 39: lcmp
      // 3a: iflt 67
      // 3d: ifne 66
      // 40: goto 4d
      // 43: ldc2_w -4238458699533166176
      // 46: lload 3
      // 47: invokedynamic ò (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/iO.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c: athrow
      // 4d: aload 0
      // 4e: getfield a/iO.e [D
      // 51: iload 5
      // 53: daload
      // 54: dconst_0
      // 55: dcmpl
      // 56: ifeq 72
      // 59: goto 66
      // 5c: ldc2_w -4238458699533166176
      // 5f: lload 3
      // 60: invokedynamic ò (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/iO.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 65: athrow
      // 66: bipush 0
      // 67: ireturn
      // 68: ldc2_w -4238458699533166176
      // 6b: lload 3
      // 6c: invokedynamic ò (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/iO.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 71: athrow
      // 72: iinc 5 1
      // 75: lload 3
      // 76: lconst_0
      // 77: lcmp
      // 78: ifgt 1c
      // 7b: bipush 1
      // 7c: ireturn
      // try (19 -> 40): 41 java/lang/IllegalArgumentException
      // try (23 -> 52): 53 java/lang/IllegalArgumentException
      // try (45 -> 59): 59 java/lang/IllegalArgumentException
   }

   public void M(double[] var1) {
      System.arraycopy(var1, 0, this.a, 0, this.M);
   }

   public void f(int var1, double var2) {
      this.a[var1] = var2;
   }

   public void L() {
      System.arraycopy(this.V, 0, this.a, 0, this.M);
   }

   void y(Object[] var1) {
      Arrays.fill(this.e, 0.0);
   }

   void T(Object[] var1) {
      double[] var4 = (double[])var1[0];
      long var2 = (Long)var1[1];
      var2 = b ^ var2;
      a<"£">(this, var4, -8363681660913311569L, var2);
      System.arraycopy(var4, 0, this.l, 0, this.M);
      a<"£">(this, new Object[0], -8363257086235918062L, var2);
   }

   void e(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = b ^ var2;
      System.arraycopy(this.a, 0, this.l, 0, this.M);
      a<"£">(this, new Object[0], 6091830784295575159L, var2);
   }

   public void Z() {
      System.arraycopy(this.l, 0, this.V, 0, this.M);
      System.arraycopy(this.e, 0, this.O, 0, this.M);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   void z(Object[] var1) {
      double[] var2 = (double[])var1[0];
      long var3 = (Long)var1[1];
      zy var5 = (zy)var1[2];
      var3 = b ^ var3;
      String[] var10000 = a<"ò">(4125375995383730982L, var3);
      int var7 = 0;
      String[] var6 = var10000;

      label20:
      while (true) {
         if (var7 < this.M) {
            this.V[var7] = this.l[var7];
         } else if (0L < var3) {
            return;
         }

         do {
            this.O[var7] = var2[var7];
            this.a[var7] = this.l[var7] + a<"£">(var5, var2[var7], 4125930128638769687L, var3);
            var7++;
            if (var6 == null) {
               continue label20;
            }
         } while (0L >= var3);

         return;
      }
   }

   public void q() {
      System.arraycopy(this.O, 0, this.e, 0, this.M);
   }

   static {
      a();
   }

   private static IllegalArgumentException a(IllegalArgumentException var0) {
      return var0;
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (d[var4] != null) {
         return var4;
      }

      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 8;
         case 1 -> 42;
         case 2 -> 17;
         case 3 -> 28;
         case 4 -> 24;
         case 5 -> 32;
         case 6 -> 19;
         case 7 -> 12;
         case 8 -> 37;
         case 9 -> 46;
         case 10 -> 62;
         case 11 -> 16;
         case 12 -> 54;
         case 13 -> 14;
         case 14 -> 39;
         case 15 -> 27;
         case 16 -> 10;
         case 17 -> 11;
         case 18 -> 18;
         case 19 -> 3;
         case 20 -> 6;
         case 21 -> 50;
         case 22 -> 33;
         case 23 -> 43;
         case 24 -> 38;
         case 25 -> 55;
         case 26 -> 40;
         case 27 -> 9;
         case 28 -> 30;
         case 29 -> 1;
         case 30 -> 7;
         case 31 -> 51;
         case 32 -> 41;
         case 33 -> 61;
         case 34 -> 5;
         case 35 -> 26;
         case 36 -> 52;
         case 37 -> 20;
         case 38 -> 36;
         case 39 -> 44;
         case 40 -> 58;
         case 41 -> 23;
         case 42 -> 29;
         case 43 -> 31;
         case 44 -> 25;
         case 45 -> 48;
         case 46 -> 35;
         case 47 -> 0;
         case 48 -> 47;
         case 49 -> 34;
         case 50 -> 57;
         case 51 -> 45;
         case 52 -> 53;
         case 53 -> 56;
         case 54 -> 4;
         case 55 -> 22;
         case 56 -> 63;
         case 57 -> 2;
         case 58 -> 60;
         case 59 -> 13;
         case 60 -> 59;
         case 61 -> 49;
         case 62 -> 21;
         default -> 15;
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

      d[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      c[0] = "\u0019?\u0010X";
      c[1] = "5I$i5\f>F5&R\f3M5iw!-O'e~\u000e+m*k~\u0010+A=f";
      c[2] = "=0\u00048";
      c[3] = int.class;
      d[3] = "java/lang/Integer";
      c[4] = "*[hMN&_{cB_i>uhI[3J";
      c[5] = void.class;
      d[5] = "java/lang/Void";
      c[6] = "/Q";
      c[7] = "|}G\u000e";
      c[8] = double.class;
      d[8] = "java/lang/Double";
      c[9] = "\u0014\r>@";
      c[10] = "\u001e#mL~bk\u0003fCo-\u0016\u001buDfd~";
      c[11] = "V-LP*\u0013#\rG_;\\B\u0003LT?\u00066";
      c[12] = "\u000bIe;";
      c[13] = boolean.class;
      d[13] = "java/lang/Boolean";
      c[14] = ";,\u00021jv0#\u0013~\u000bx;(\u0017$";
      c[15] = "Wj,dh\u001c\u001abm>\u0011\u0002g'i2(\u001a\u001ff&kcaZeqlj\u0019\u001b*('\u0011P\u0006~l$n\b\u0019jzU";
      c[16] = "kCb\u007f\u000b\u001f3\u0002#Cv\"5\u001dl3BY8\u000fg-3\u0019t\u000ey!\bM6\tdC";
      c[17] = "\fs/R\u0012:T8{\u0005u11~o\u000bL;I? R\u0007@\f<wU\u000e8Ms.\u001eu";
      c[18] = "\u001ca(\u001c\u0011\u0004QiiFh\u0000,,mJQ\u0002Tm\"\u0013\u001ay\u0011nu\u0014\u0013\u0001P!,_h";
      c[19] = "\n-PkJ\u007fRl\u0011W\u001bB\u0017mD4\u00138Rw\u0015W\r3\u0003\u007fN-H)R\u001c";
      c[20] = "\":M \u0004{\";\u001ba4f\u001bf\u0014gWg#1E/V\u0017";
      c[21] = "9duty}9e#5Iz\u0000=6s+-n|503\u00110rv80l}z7bI";
      c[22] = "\\+\u007f2B`\u0004j>\u000e\u000b]\u0001`zlF3@c9tzfCfdlA2\u0001ay\u000e";
      c[23] = ";cq\u0000\u0000jvk0Zyp\u000b.4V@lso{\u000f\u000b\u00176l,\b\u0002ow#uCy";
      c[24] = "\u0015>\u0007\u001f\u0001qZy\u0002\u0012<4+~\tMD6N3Z\u001dRH";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = c[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(d[var4], false, iO.class.getClassLoader());
            c[var4] = var5;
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
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = d[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            c[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  c[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(1042405012814410L, 0L);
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
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = d[var4];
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
            c[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(1042405012814410L, 0L);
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
                  c[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(1042405012814410L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'i' && var8 != 251 && var8 != 'X' && var8 != 225) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)c[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 163) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 242) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)c[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'i') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 251) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'X') {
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

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/iO" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
