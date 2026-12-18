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
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.AbstractMap.SimpleImmutableEntry;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.jspecify.annotations.Nullable;

class Nn {
   final long r;
   Nn/* @Nullable */ B;
   final @Nullable OB z;
   final WA u;
   final @Nullable Z2<?> w;
   final List<Integer> N;
   final List<Integer> v;
   final List<aI> b;
   int n;
   int G;
   int e;
   private My[] x;
   private @Nullable t5[] c;
   lJ/* @Nullable */ k;
   vr/* @Nullable */ S;
   boolean A;
   int Q;
   final z4 this$0;
   private static final long a = odd.DT(MethodHandles.lookup().lookupClass());
   private static final long d;
   private static final Object[] f = new Object[51];
   private static final String[] g = new String[51];

   Nn(z4 var1, long/* @Nullable */ var2, @Nullable Nn var4, long var5, @Nullable OB var7, WA var8, Z2 var9) {
      var5 = a ^ var5;
      Objects.requireNonNull(var1);
      this.this$0 = var1;
      super();
      this.N = new ArrayList<>(0);
      this.v = new ArrayList<>(0);
      this.b = new ArrayList<>(0);
      this.n = (int)d;
      this.x = a<"È">(6554381770885500009L, var5);
      this.c = a<"È">(6554983240212515595L, var5);
      this.r = var2;
      this.B = var4;
      this.z = var7;
      this.u = var8;
      this.w = var9;
   }

   Object k(Object[] param1) {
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
      // 0c: getstatic a/Nn.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: ldc2_w -9143717018203464419
      // 15: lload 2
      // 16: invokedynamic t (JJ)[Ljava/lang/String; bsm=a/Nn.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: astore 4
      // 1d: aload 0
      // 1e: aload 4
      // 20: ifnonnull 48
      // 23: getfield a/Nn.z La/OB;
      // 26: ifnonnull 47
      // 29: goto 36
      // 2c: ldc2_w -9144117043786587690
      // 2f: lload 2
      // 30: invokedynamic t (Ljava/lang/Object;JJ)La/Pl; bsm=a/Nn.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: athrow
      // 36: aload 0
      // 37: getfield a/Nn.u La/WA;
      // 3a: goto 4b
      // 3d: ldc2_w -9144117043786587690
      // 40: lload 2
      // 41: invokedynamic t (Ljava/lang/Object;JJ)La/Pl; bsm=a/Nn.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46: athrow
      // 47: aload 0
      // 48: getfield a/Nn.z La/OB;
      // 4b: areturn
      // try (16 -> 21): 22 a/Pl
      // try (19 -> 29): 29 a/Pl
   }

   void f(Object[] var1) {
      long var4 = (Long)var1[1];
      t5 var3 = (t5)var1[2];
      int var2 = (Integer)var1[0];
      var4 = a ^ var4;

      try {
         if (var2 >= this.c.length) {
            this.c = Arrays.copyOf(this.c, var2 + 1);
         }
      } catch (Pl var6) {
         throw a<"t">(var6, 6697103873904786495L, var4);
      }

      this.c[var2] = var3;
   }

   void J(Object[] var1) {
      int var4 = (Integer)var1[0];
      long var2 = (Long)var1[1];
      var2 = a ^ var2;

      try {
         if (var4 < this.c.length) {
            this.c[var4] = null;
         }
      } catch (Pl var5) {
         throw a<"t">(var5, 2095275348858043868L, var2);
      }
   }

   @Nullable t5 n(Object[] var1) {
      int var2 = (Integer)var1[1];
      long var3 = (Long)var1[0];
      var3 = a ^ var3;

      try {
         if (var2 < this.c.length) {
            return this.c[var2];
         }
      } catch (Pl var5) {
         throw a<"t">(var5, -8538025656368666291L, var3);
      }

      return null;
   }

   My N(Object[] var1) {
      long var3 = (Long)var1[1];
      int var2 = (Integer)var1[0];
      var3 = a ^ var3;
      long var5 = var3 ^ 29000437998951L;
      String[] var7 = a<"t">(-8702110085508048068L, var3);

      try {
         if (var2 >= this.x.length) {
            this.x = Arrays.copyOf(this.x, var2 + 1);
         }
      } catch (Pl var10) {
         throw a<"t">(var10, -8703055827537598473L, var3);
      }

      My var8 = this.x[var2];

      try {
         if (var7 != null) {
            return var8;
         }

         if (var8 != null) {
            return var8;
         }
      } catch (Pl var9) {
         throw a<"t">(var9, -8703055827537598473L, var3);
      }

      Object[] var10004 = new Object[]{null, var5};
      var10004[0] = var2;
      var8 = a<"Ã">(this, var10004, -8703875814013168897L, var3);
      this.x[var2] = var8;
      return var8;
   }

   private My r(Object[] param1) {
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
      // 15: pop
      // 16: getstatic a/Nn.a J
      // 19: lload 3
      // 1a: lxor
      // 1b: lstore 3
      // 1c: ldc2_w -2956466546902988033
      // 1f: lload 3
      // 20: invokedynamic t (JJ)[Ljava/lang/String; bsm=a/Nn.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25: aload 0
      // 26: getfield a/Nn.z La/OB;
      // 29: astore 7
      // 2b: astore 5
      // 2d: aload 7
      // 2f: aload 5
      // 31: ifnonnull 56
      // 34: instanceof a/Io
      // 37: ifeq 71
      // 3a: goto 47
      // 3d: ldc2_w -2955512025640520140
      // 40: lload 3
      // 41: invokedynamic t (Ljava/lang/Object;JJ)La/Pl; bsm=a/Nn.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46: athrow
      // 47: aload 7
      // 49: goto 56
      // 4c: ldc2_w -2955512025640520140
      // 4f: lload 3
      // 50: invokedynamic t (Ljava/lang/Object;JJ)La/Pl; bsm=a/Nn.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55: athrow
      // 56: checkcast a/Io
      // 59: astore 6
      // 5b: ldc2_w -2956347323258509897
      // 5e: lload 3
      // 5f: invokedynamic È (JJ)La/kR; bsm=a/Nn.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 64: aload 6
      // 66: iload 2
      // 67: ldc2_w -2955810596020634905
      // 6a: lload 3
      // 6b: invokedynamic Ã (Ljava/lang/Object;Ljava/lang/Object;IJJ)La/My; bsm=a/Nn.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 70: areturn
      // 71: aload 0
      // 72: getfield a/Nn.w La/Z2;
      // 75: astore 6
      // 77: aload 6
      // 79: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 7c: checkcast a/Z2
      // 7f: aload 6
      // 81: ldc2_w -2956104663821594244
      // 84: lload 3
      // 85: invokedynamic Ã (Ljava/lang/Object;JJ)Ljava/lang/Class; bsm=a/Nn.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8a: aload 0
      // 8b: getfield a/Nn.z La/OB;
      // 8e: invokevirtual java/lang/Class.cast (Ljava/lang/Object;)Ljava/lang/Object;
      // 91: checkcast a/OB
      // 94: iload 2
      // 95: ldc2_w -2956031120985935685
      // 98: lload 3
      // 99: invokedynamic Ã (Ljava/lang/Object;Ljava/lang/Object;IJJ)La/My; bsm=a/Nn.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9e: areturn
      // try (25 -> 30): 31 a/Pl
      // try (28 -> 36): 37 a/Pl
   }

   f3 t(Object[] param1) {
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
      // 0b: pop
      // 0c: getstatic a/Nn.a J
      // 0f: lload 3
      // 10: lxor
      // 11: lstore 3
      // 12: ldc2_w 2224650312905933528
      // 15: lload 3
      // 16: invokedynamic t (JJ)[Ljava/lang/String; bsm=a/Nn.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: aload 0
      // 1c: getfield a/Nn.z La/OB;
      // 1f: astore 7
      // 21: astore 5
      // 23: aload 7
      // 25: aload 5
      // 27: ifnonnull 4c
      // 2a: instanceof a/It
      // 2d: ifeq 5d
      // 30: goto 3d
      // 33: ldc2_w 2223906861779844627
      // 36: lload 3
      // 37: invokedynamic t (Ljava/lang/Object;JJ)La/Pl; bsm=a/Nn.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c: athrow
      // 3d: aload 7
      // 3f: goto 4c
      // 42: ldc2_w 2223906861779844627
      // 45: lload 3
      // 46: invokedynamic t (Ljava/lang/Object;JJ)La/Pl; bsm=a/Nn.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b: athrow
      // 4c: checkcast a/It
      // 4f: astore 6
      // 51: aload 6
      // 53: ldc2_w 2223716991913737065
      // 56: lload 3
      // 57: invokedynamic Ã (Ljava/lang/Object;JJ)La/fb; bsm=a/Nn.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c: areturn
      // 5d: aload 0
      // 5e: getfield a/Nn.w La/Z2;
      // 61: astore 6
      // 63: aload 6
      // 65: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 68: checkcast a/Z2
      // 6b: aload 6
      // 6d: ldc2_w 2224426934198344027
      // 70: lload 3
      // 71: invokedynamic Ã (Ljava/lang/Object;JJ)Ljava/lang/Class; bsm=a/Nn.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 76: aload 0
      // 77: getfield a/Nn.z La/OB;
      // 7a: invokevirtual java/lang/Class.cast (Ljava/lang/Object;)Ljava/lang/Object;
      // 7d: checkcast a/OB
      // 80: aload 1
      // 81: bipush 0
      // 82: aaload
      // 83: checkcast java/lang/Integer
      // 86: invokevirtual java/lang/Integer.intValue ()I
      // 89: ldc2_w 2220755448856913280
      // 8c: lload 3
      // 8d: invokedynamic Ã (Ljava/lang/Object;Ljava/lang/Object;IJJ)La/f3; bsm=a/Nn.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 92: areturn
      // try (19 -> 24): 25 a/Pl
      // try (22 -> 30): 31 a/Pl
   }

   int W(Object[] param1) {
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
      // 0b: pop
      // 0c: getstatic a/Nn.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: lload 2
      // 13: dup2
      // 14: ldc2_w 15117795595576
      // 17: lxor
      // 18: lstore 5
      // 1a: pop2
      // 1b: ldc2_w 3500663812953762963
      // 1e: lload 2
      // 1f: invokedynamic t (JJ)[Ljava/lang/String; bsm=a/Nn.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24: astore 7
      // 26: aload 0
      // 27: aload 7
      // 29: ifnonnull 77
      // 2c: getfield a/Nn.w La/Z2;
      // 2f: lconst_1
      // 30: lload 2
      // 31: lcmp
      // 32: ifgt 57
      // 35: ifnonnull 53
      // 38: goto 45
      // 3b: ldc2_w 3501468577043894360
      // 3e: lload 2
      // 3f: invokedynamic t (Ljava/lang/Object;JJ)La/Pl; bsm=a/Nn.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44: athrow
      // 45: aconst_null
      // 46: goto 83
      // 49: ldc2_w 3501468577043894360
      // 4c: lload 2
      // 4d: invokedynamic t (Ljava/lang/Object;JJ)La/Pl; bsm=a/Nn.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 52: athrow
      // 53: aload 0
      // 54: getfield a/Nn.w La/Z2;
      // 57: ldc2_w 3500774096293918494
      // 5a: lload 2
      // 5b: invokedynamic Ã (Ljava/lang/Object;JJ)La/C7; bsm=a/Nn.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 60: ldc2_w 3499853697321107603
      // 63: lload 2
      // 64: invokedynamic Ã (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/Nn.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 69: aload 1
      // 6a: bipush 0
      // 6b: aaload
      // 6c: checkcast java/lang/Integer
      // 6f: invokevirtual java/lang/Integer.intValue ()I
      // 72: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 77: checkcast a/Bn
      // 7a: ldc2_w 3500479205712579589
      // 7d: lload 2
      // 7e: invokedynamic Ã (Ljava/lang/Object;JJ)La/lR; bsm=a/Nn.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 83: astore 8
      // 85: aload 8
      // 87: lconst_1
      // 88: lload 2
      // 89: lcmp
      // 8a: ifge a4
      // 8d: aload 7
      // 8f: ifnonnull a4
      // 92: ifnull b0
      // 95: goto a2
      // 98: ldc2_w 3501468577043894360
      // 9b: lload 2
      // 9c: invokedynamic t (Ljava/lang/Object;JJ)La/Pl; bsm=a/Nn.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a1: athrow
      // a2: aload 8
      // a4: ldc2_w 3499592005381479778
      // a7: lload 2
      // a8: invokedynamic Ã (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=a/Nn.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ad: ifnonnull c1
      // b0: aload 0
      // b1: getfield a/Nn.Q I
      // b4: goto f6
      // b7: ldc2_w 3501468577043894360
      // ba: lload 2
      // bb: invokedynamic t (Ljava/lang/Object;JJ)La/Pl; bsm=a/Nn.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c0: athrow
      // c1: aload 0
      // c2: getfield a/Nn.this$0 La/z4;
      // c5: ldc2_w 3500829757236508717
      // c8: lload 2
      // c9: invokedynamic ý (Ljava/lang/Object;JJ)La/LH; bsm=a/Nn.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ce: aload 8
      // d0: ldc2_w 3499592005381479778
      // d3: lload 2
      // d4: invokedynamic Ã (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=a/Nn.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d9: lload 5
      // db: bipush 2
      // dc: anewarray 4
      // df: dup_x2
      // e0: dup_x2
      // e1: pop
      // e2: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // e5: bipush 1
      // e6: swap
      // e7: aastore
      // e8: dup_x1
      // e9: swap
      // ea: bipush 0
      // eb: swap
      // ec: aastore
      // ed: ldc2_w 3501214116068705660
      // f0: lload 2
      // f1: invokedynamic Ã (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/Nn.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // f6: ireturn
      // try (22 -> 31): 32 a/Pl
      // try (25 -> 38): 38 a/Pl
      // try (61 -> 69): 70 a/Pl
      // try (75 -> 82): 82 a/Pl
   }

   int I(Object[] param1) {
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
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 3
      // 00b: dup
      // 00c: bipush 2
      // 00d: aaload
      // 00e: checkcast java/lang/Integer
      // 011: invokevirtual java/lang/Integer.intValue ()I
      // 014: istore 2
      // 015: pop
      // 016: lload 3
      // 017: bipush 32
      // 019: lshl
      // 01a: iload 2
      // 01b: i2l
      // 01c: bipush 32
      // 01e: lshl
      // 01f: bipush 32
      // 021: lushr
      // 022: lor
      // 023: getstatic a/Nn.a J
      // 026: lxor
      // 027: lstore 6
      // 029: lload 6
      // 02b: dup2
      // 02c: ldc2_w 113981127290095
      // 02f: lxor
      // 030: lstore 8
      // 032: pop2
      // 033: ldc2_w 5279257962414609732
      // 036: lload 6
      // 038: invokedynamic t (JJ)[Ljava/lang/String; bsm=a/Nn.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03d: astore 10
      // 03f: aload 0
      // 040: aload 10
      // 042: ifnonnull 092
      // 045: getfield a/Nn.w La/Z2;
      // 048: iload 2
      // 049: iflt 070
      // 04c: ifnonnull 06c
      // 04f: goto 05d
      // 052: ldc2_w 5278461803274742159
      // 055: lload 6
      // 057: invokedynamic t (Ljava/lang/Object;JJ)La/Pl; bsm=a/Nn.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05c: athrow
      // 05d: aconst_null
      // 05e: goto 09f
      // 061: ldc2_w 5278461803274742159
      // 064: lload 6
      // 066: invokedynamic t (Ljava/lang/Object;JJ)La/Pl; bsm=a/Nn.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06b: athrow
      // 06c: aload 0
      // 06d: getfield a/Nn.w La/Z2;
      // 070: ldc2_w 5278875633667051209
      // 073: lload 6
      // 075: invokedynamic Ã (Ljava/lang/Object;JJ)La/C7; bsm=a/Nn.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07a: ldc2_w 5278588660221598327
      // 07d: lload 6
      // 07f: invokedynamic Ã (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/Nn.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 084: aload 1
      // 085: bipush 0
      // 086: aaload
      // 087: checkcast java/lang/Integer
      // 08a: invokevirtual java/lang/Integer.intValue ()I
      // 08d: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 092: checkcast a/rr
      // 095: ldc2_w 5278328674545616459
      // 098: lload 6
      // 09a: invokedynamic Ã (Ljava/lang/Object;JJ)La/lR; bsm=a/Nn.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09f: astore 11
      // 0a1: aload 11
      // 0a3: lload 3
      // 0a4: lconst_0
      // 0a5: lcmp
      // 0a6: iflt 0c1
      // 0a9: aload 10
      // 0ab: ifnonnull 0c1
      // 0ae: ifnull 0ce
      // 0b1: goto 0bf
      // 0b4: ldc2_w 5278461803274742159
      // 0b7: lload 6
      // 0b9: invokedynamic t (Ljava/lang/Object;JJ)La/Pl; bsm=a/Nn.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0be: athrow
      // 0bf: aload 11
      // 0c1: ldc2_w 5280020272509035701
      // 0c4: lload 6
      // 0c6: invokedynamic Ã (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=a/Nn.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cb: ifnonnull 0dd
      // 0ce: bipush 0
      // 0cf: goto 115
      // 0d2: ldc2_w 5278461803274742159
      // 0d5: lload 6
      // 0d7: invokedynamic t (Ljava/lang/Object;JJ)La/Pl; bsm=a/Nn.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dc: athrow
      // 0dd: aload 0
      // 0de: getfield a/Nn.this$0 La/z4;
      // 0e1: ldc2_w 5278808136365277690
      // 0e4: lload 6
      // 0e6: invokedynamic ý (Ljava/lang/Object;JJ)La/LH; bsm=a/Nn.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0eb: aload 11
      // 0ed: ldc2_w 5280020272509035701
      // 0f0: lload 6
      // 0f2: invokedynamic Ã (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=a/Nn.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f7: lload 8
      // 0f9: bipush 2
      // 0fa: anewarray 4
      // 0fd: dup_x2
      // 0fe: dup_x2
      // 0ff: pop
      // 100: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 103: bipush 1
      // 104: swap
      // 105: aastore
      // 106: dup_x1
      // 107: swap
      // 108: bipush 0
      // 109: swap
      // 10a: aastore
      // 10b: ldc2_w 5278682368903199915
      // 10e: lload 6
      // 110: invokedynamic Ã (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/Nn.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 115: ireturn
      // try (37 -> 44): 45 a/Pl
      // try (40 -> 51): 51 a/Pl
      // try (74 -> 82): 83 a/Pl
      // try (88 -> 94): 94 a/Pl
   }

   void T(Object[] param1) {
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
      // 00c: getstatic a/Nn.a J
      // 00f: lload 2
      // 010: lxor
      // 011: lstore 2
      // 012: lload 2
      // 013: dup2
      // 014: ldc2_w 20949261536241
      // 017: lxor
      // 018: dup2
      // 019: bipush 32
      // 01b: lushr
      // 01c: lstore 4
      // 01e: dup2
      // 01f: bipush 32
      // 021: lshl
      // 022: bipush 32
      // 024: lushr
      // 025: l2i
      // 026: istore 6
      // 028: pop2
      // 029: dup2
      // 02a: ldc2_w 132407236963031
      // 02d: lxor
      // 02e: lstore 7
      // 030: pop2
      // 031: ldc2_w -5611596711781011944
      // 034: lload 2
      // 035: invokedynamic t (JJ)[Ljava/lang/String; bsm=a/Nn.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03a: astore 9
      // 03c: aload 0
      // 03d: getfield a/Nn.N Ljava/util/List;
      // 040: invokeinterface java/util/List.isEmpty ()Z 1
      // 045: ifne 0af
      // 048: aload 0
      // 049: getfield a/Nn.this$0 La/z4;
      // 04c: aload 0
      // 04d: aload 9
      // 04f: lload 2
      // 050: ldc2_w 2378084009608873786
      // 053: lcmp
      // 054: ifge 0f9
      // 057: ifnonnull 0c0
      // 05a: aload 0
      // 05b: getfield a/Nn.N Ljava/util/List;
      // 05e: invokeinterface java/util/List.getLast ()Ljava/lang/Object; 1
      // 063: checkcast java/lang/Integer
      // 066: invokevirtual java/lang/Integer.intValue ()I
      // 069: bipush 0
      // 06a: lload 7
      // 06c: bipush 4
      // 06d: anewarray 4
      // 070: dup_x2
      // 071: dup_x2
      // 072: pop
      // 073: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 076: bipush 3
      // 077: swap
      // 078: aastore
      // 079: dup_x1
      // 07a: swap
      // 07b: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 07e: bipush 2
      // 07f: swap
      // 080: aastore
      // 081: dup_x1
      // 082: swap
      // 083: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 086: bipush 1
      // 087: swap
      // 088: aastore
      // 089: dup_x1
      // 08a: swap
      // 08b: bipush 0
      // 08c: swap
      // 08d: aastore
      // 08e: ldc2_w -5611762210044165049
      // 091: lload 2
      // 092: invokedynamic Ã (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/Nn.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 097: aload 9
      // 099: ifnull 03c
      // 09c: lload 2
      // 09d: lconst_0
      // 09e: lcmp
      // 09f: iflt 048
      // 0a2: goto 0af
      // 0a5: ldc2_w -5612339817481088301
      // 0a8: lload 2
      // 0a9: invokedynamic t (Ljava/lang/Object;JJ)La/Pl; bsm=a/Nn.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ae: athrow
      // 0af: aload 0
      // 0b0: getfield a/Nn.v Ljava/util/List;
      // 0b3: invokeinterface java/util/List.isEmpty ()Z 1
      // 0b8: ifne 10c
      // 0bb: aload 0
      // 0bc: getfield a/Nn.this$0 La/z4;
      // 0bf: aload 0
      // 0c0: aload 0
      // 0c1: getfield a/Nn.v Ljava/util/List;
      // 0c4: invokeinterface java/util/List.getLast ()Ljava/lang/Object; 1
      // 0c9: checkcast java/lang/Integer
      // 0cc: invokevirtual java/lang/Integer.intValue ()I
      // 0cf: bipush 0
      // 0d0: lload 4
      // 0d2: iload 6
      // 0d4: bipush 5
      // 0d5: anewarray 4
      // 0d8: dup_x1
      // 0d9: swap
      // 0da: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0dd: bipush 4
      // 0de: swap
      // 0df: aastore
      // 0e0: dup_x2
      // 0e1: dup_x2
      // 0e2: pop
      // 0e3: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0e6: bipush 3
      // 0e7: swap
      // 0e8: aastore
      // 0e9: dup_x1
      // 0ea: swap
      // 0eb: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 0ee: bipush 2
      // 0ef: swap
      // 0f0: aastore
      // 0f1: dup_x1
      // 0f2: swap
      // 0f3: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0f6: bipush 1
      // 0f7: swap
      // 0f8: aastore
      // 0f9: dup_x1
      // 0fa: swap
      // 0fb: bipush 0
      // 0fc: swap
      // 0fd: aastore
      // 0fe: ldc2_w -5613172917721551676
      // 101: lload 2
      // 102: invokedynamic Ã (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/Nn.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 107: aload 9
      // 109: ifnull 0af
      // 10c: lconst_1
      // 10d: lload 2
      // 10e: lcmp
      // 10f: ifgt 107
      // 112: return
      // try (41 -> 88): 93 a/Pl
   }

   static {
      a();
      long var0 = a ^ 60130594641785L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var4 = 3761045859042761666L;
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
      long var7 = (var6[0] & 255L) << 56
         | (var6[1] & 255L) << 48
         | (var6[2] & 255L) << 40
         | (var6[3] & 255L) << 32
         | (var6[4] & 255L) << 24
         | (var6[5] & 255L) << 16
         | (var6[6] & 255L) << 8
         | var6[7] & 255L;
      byte var10001 = -1;
      d = var7;
   }

   private static Pl a(Pl var0) {
      return var0;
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
         case 0 -> 41;
         case 1 -> 62;
         case 2 -> 5;
         case 3 -> 4;
         case 4 -> 55;
         case 5 -> 58;
         case 6 -> 61;
         case 7 -> 35;
         case 8 -> 6;
         case 9 -> 10;
         case 10 -> 24;
         case 11 -> 45;
         case 12 -> 13;
         case 13 -> 44;
         case 14 -> 54;
         case 15 -> 60;
         case 16 -> 26;
         case 17 -> 53;
         case 18 -> 1;
         case 19 -> 50;
         case 20 -> 17;
         case 21 -> 29;
         case 22 -> 47;
         case 23 -> 57;
         case 24 -> 31;
         case 25 -> 18;
         case 26 -> 30;
         case 27 -> 37;
         case 28 -> 49;
         case 29 -> 12;
         case 30 -> 48;
         case 31 -> 52;
         case 32 -> 19;
         case 33 -> 63;
         case 34 -> 23;
         case 35 -> 0;
         case 36 -> 59;
         case 37 -> 42;
         case 38 -> 21;
         case 39 -> 15;
         case 40 -> 40;
         case 41 -> 28;
         case 42 -> 34;
         case 43 -> 16;
         case 44 -> 33;
         case 45 -> 2;
         case 46 -> 36;
         case 47 -> 20;
         case 48 -> 22;
         case 49 -> 8;
         case 50 -> 25;
         case 51 -> 27;
         case 52 -> 32;
         case 53 -> 43;
         case 54 -> 46;
         case 55 -> 56;
         case 56 -> 11;
         case 57 -> 51;
         case 58 -> 38;
         case 59 -> 3;
         case 60 -> 39;
         case 61 -> 7;
         case 62 -> 9;
         default -> 14;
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
      f[0] = "=dr\u001e";
      f[1] = "F\fS&\u001b>3,X)\nqN4K.\u00038&";
      f[2] = ">_P\u0007";
      f[3] = "zn\u0005@";
      f[4] = "\u0005\n\\Z";
      f[5] = "\u0002o,\u0000";
      f[6] = int.class;
      g[6] = "java/lang/Integer";
      f[7] = "\nf.M";
      f[8] = "\u0015]T@d\n\u001eRE\u000f\t\n\u001eOQ";
      f[9] = "F\u0003\u007fF";
      f[10] = "\u0017`;x";
      f[11] = "0%\rD";
      f[12] = "*g%Q!Z_G.^0\u0015>I%U4OJ";
      f[13] = void.class;
      g[13] = "java/lang/Void";
      f[14] = "\u000e\u0011/Xq\u0016{1$W`Y\u001a?/\\d\u0003n";
      f[15] = "*U&U";
      f[16] = "w;\u001ff";
      f[17] = "&\u0012J\u001d";
      f[18] = "\u0019\\N\u0004\u0017Zl|E\u000b\u0006\u0015\rrN\u0000\u0002Oy";
      f[19] = "\u000fyPzhKo";
      f[20] = "eXZ%:\t\u0005";
      f[21] = "E-4{";
      f[22] = "\u000f)y=";
      f[23] = "P\n*\u0016";
      f[24] = "hmd\u001a";
      f[25] = "6t^4\fpCTU;\u001d?\"Z^0\u0019eV";
      f[26] = "9J\u00161>Y2E\u0007~CA!B\u000e7";
      f[27] = "$p\u0000TPg:x\u001a\u001b2{=e";
      f[28] = "P'\u001cW";
      f[29] = "PkZ60([dKyQ&PoO#";
      f[30] = "g\u0013\u0014\u001cy\u001a1T\u0012\u000fDT]WU\u001c9A0\u0001S\u001a|$a\u0000M\u000fxF,\u001cK\u001dD\u0019m\rVL.\\d\b\u001av";
      f[31] = "\u000f\u0001\u001a\u0004|\u0018\u000f\u0010\u001d\t\u0003_6\u000f\u0002\u0001e\u0015J\u0016\n\u000fl%\\T\u0018\u0004c\u001fW\u001d\u0016\u0005\u0003";
      f[32] = "d\\4|Pj(\u001fa|`jT\t k\u00051%T2\u007f\u001a";
      f[33] = "E\r\u0002?hg\u0013J\u0004,U2\u007f\u001cA8n!\u0014\rU+.Y";
      f[34] = "g\\yx:>+\u001f,x\n\u001bW\bu;x4+\nx=7";
      f[35] = "\bWS\u001314^\u0010U\u0000\fI2\u0015\u0014\u0016g2QK\b@t\n";
      f[36] = "|U\u0011-xH0\u0016D-HRL\r\u001a>.\u001d0\u0014\u00120'-}\u000f\u00197tK%\nOfH";
      f[37] = "rt=3-\u0013q=+=W\f-E- l\n&=)o%J\u001d";
      f[38] = "HG~^d\u001a\nPk#\\d\u0004\u0018oQq\u001b\u0015Y<#";
      f[39] = "\u001bBmX@=M\n{\u001a&LrYq\n\u001a`I\u000f9\u001cX";
      f[40] = "d\u0012snem1F:8\u0006zZFpp>4<\u001f&xd\n";
      f[41] = " :\u0000$\b>3+E'f ;G\u00107]%y?\u0014x\u0014eB";
      f[42] = "\bFzx&jD\u0005/x\u0016\u007f8\u0013xbifCC$hf";
      f[43] = ",x>\u0003N\b,i9\u000e1\\\u0015,~\u0013TL|l/PN5/*>\nH\\o{}\u00101";
      f[44] = "W)_u%8\u0001nYf\u0018Kmm\u001euec\u0000;\u0018s \u0006Q:\u0006f$d\u001c&\u0000t\u0018lV(\r\u007f\"g\u001f&\f\u001f";
      f[45] = "nUBZU_\u007fAQ\u001a-\u007f>(MYFV`KM\u0011\u0016\b\u0000";
      f[46] = "yJZ\u0012a4$XN\r_\u0006\u0014QS\u001e9uhH[\u00100E(]P\u000ec'eAV\u001c_";
      f[47] = "Q\u001e9\u001e?<\u0007V/\\Y|8\u0007<\u001d+<X\u0013,Ce\u0007\u0004\u00000[eeI\u001c6IYm\u0003\u0012;BcfJ\u001c:\"";
      f[48] = "Z5\u0002w\b(\u0016vWw8\u0001jm\td^}\u0016t\u0001jWM[o\nm\u0004+\u0003j\\<8";
      f[49] = "q1vy\u0014;u~?9/\u001d@@,;\u001f~x-,dN/\u001e";
      f[50] = "\u0015r|p9\u0014\u0004fo0A4\u0019\u000fss*\u001d\u001bls;zC{";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, Nn.class.getClassLoader());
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
            var12 = b(2082894987810902L, 0L);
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
            var23 = b(2082894987810902L, 0L);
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
            var23 = b(2082894987810902L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 253 && var8 != 235 && var8 != 200 && var8 != 'T') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 195) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 't') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 253) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 235) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 200) {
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
         throw new RuntimeException("a/Nn" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
