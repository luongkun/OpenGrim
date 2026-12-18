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
import org.jspecify.annotations.Nullable;

public class yN implements lK {
   public static final float O = 40.0F;
   private static final vQ q;
   private final gF V;
   private final BV R;
   private final ZZ D;
   private final nQ E;
   private final vG i;
   private final eX B;
   private final @Nullable Pe s;
   private @Nullable Pe G;
   private @Nullable HO d;
   private @Nullable O x;
   private int g;
   private final ZE o;
   private final vb C;
   private static final long b = odd.pN(MethodHandles.lookup().lookupClass());
   private static final String c;
   private static final long[] l;
   private static final ConcurrentMap p;
   private static final Map t;
   private static final Object[] w = new Object[13];
   private static final String[] z = new String[13];

   public yN(gF var1, cJ var2, float var3, float var4) {
      this(var1, null, var2, var3, var4);
   }

   public yN(gF param1, @Nullable Pe param2, cJ param3, float param4, float param5) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/yN.b J
      // 003: ldc2_w 85240096749973
      // 006: lxor
      // 007: lstore 6
      // 009: lload 6
      // 00b: dup2
      // 00c: ldc2_w 16049034446309
      // 00f: lxor
      // 010: lstore 8
      // 012: pop2
      // 013: ldc2_w -9107010178643886203
      // 016: lload 6
      // 018: invokedynamic C (JJ)Z bsm=a/yN.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01d: aload 0
      // 01e: invokespecial java/lang/Object.<init> ()V
      // 021: istore 10
      // 023: aload 0
      // 024: new a/ZZ
      // 027: dup
      // 028: invokespecial a/ZZ.<init> ()V
      // 02b: putfield a/yN.D La/ZZ;
      // 02e: aload 0
      // 02f: invokestatic a/ia.N ()La/ia;
      // 032: invokeinterface a/ia.J ()La/nQ; 1
      // 037: putfield a/yN.E La/nQ;
      // 03a: aload 0
      // 03b: new a/vG
      // 03e: dup
      // 03f: aload 0
      // 040: getfield a/yN.E La/nQ;
      // 043: lload 8
      // 045: invokespecial a/vG.<init> (La/nQ;J)V
      // 048: putfield a/yN.i La/vG;
      // 04b: aload 0
      // 04c: sipush 15383
      // 04f: ldc2_w 8807815322335065260
      // 052: lload 6
      // 054: lxor
      // 055: invokedynamic t (IJ)I bsm=a/yN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05a: putfield a/yN.g I
      // 05d: aload 0
      // 05e: new a/ZE
      // 061: dup
      // 062: invokespecial a/ZE.<init> ()V
      // 065: putfield a/yN.o La/ZE;
      // 068: aload 0
      // 069: new a/vb
      // 06c: dup
      // 06d: aload 0
      // 06e: getfield a/yN.o La/ZE;
      // 071: fconst_0
      // 072: invokevirtual a/ZE.s (F)La/Le;
      // 075: invokespecial a/vb.<init> (La/Le;)V
      // 078: putfield a/yN.C La/vb;
      // 07b: aload 0
      // 07c: aload 1
      // 07d: aconst_null
      // 07e: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 081: checkcast a/gF
      // 084: putfield a/yN.V La/gF;
      // 087: aload 0
      // 088: aload 2
      // 089: putfield a/yN.s La/Pe;
      // 08c: aload 0
      // 08d: aload 2
      // 08e: ifnonnull 0aa
      // 091: new a/BV
      // 094: dup
      // 095: aload 1
      // 096: invokevirtual a/gF.a ()La/Po;
      // 099: invokespecial a/BV.<init> (La/Po;)V
      // 09c: goto 0b6
      // 09f: ldc2_w -9107372493948007143
      // 0a2: lload 6
      // 0a4: invokedynamic C (Ljava/lang/Object;JJ)La/Pl; bsm=a/yN.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a9: athrow
      // 0aa: new a/BV
      // 0ad: dup
      // 0ae: aload 1
      // 0af: invokevirtual a/gF.a ()La/Po;
      // 0b2: aload 2
      // 0b3: invokespecial a/BV.<init> (La/Po;La/Pe;)V
      // 0b6: putfield a/yN.R La/BV;
      // 0b9: aload 0
      // 0ba: getfield a/yN.R La/BV;
      // 0bd: getstatic a/Q.R La/Q;
      // 0c0: aload 3
      // 0c1: aconst_null
      // 0c2: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 0c5: checkcast a/cJ
      // 0c8: invokevirtual a/BV.o (La/Q;La/cJ;)V
      // 0cb: aload 0
      // 0cc: getfield a/yN.R La/BV;
      // 0cf: invokevirtual a/BV.B ()La/oB;
      // 0d2: new a/R
      // 0d5: dup
      // 0d6: invokespecial a/R.<init> ()V
      // 0d9: invokevirtual a/oB.L (La/B9;)V
      // 0dc: aload 0
      // 0dd: new a/eX
      // 0e0: dup
      // 0e1: fload 4
      // 0e3: fload 5
      // 0e5: invokespecial a/eX.<init> (FF)V
      // 0e8: putfield a/yN.B La/eX;
      // 0eb: iload 10
      // 0ed: ifeq 125
      // 0f0: ldc2_w -9106390460951375722
      // 0f3: lload 6
      // 0f5: invokedynamic C (JJ)Z bsm=a/yN.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fa: ifeq 11a
      // 0fd: goto 10b
      // 100: ldc2_w -9107372493948007143
      // 103: lload 6
      // 105: invokedynamic C (Ljava/lang/Object;JJ)La/Pl; bsm=a/yN.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10a: athrow
      // 10b: bipush 0
      // 10c: goto 11b
      // 10f: ldc2_w -9107372493948007143
      // 112: lload 6
      // 114: invokedynamic C (Ljava/lang/Object;JJ)La/Pl; bsm=a/yN.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 119: athrow
      // 11a: bipush 1
      // 11b: ldc2_w -9107304760729226377
      // 11e: lload 6
      // 120: invokedynamic C (ZJJ)V bsm=a/yN.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 125: return
      // try (16 -> 72): 72 a/Pl
      // try (82 -> 111): 112 a/Pl
      // try (107 -> 118): 118 a/Pl
   }

   public ZZ A() {
      return this.D;
   }

   public yN K(HO var1, O var2) {
      this.d = Objects.requireNonNull(var1, null);
      this.x = Objects.requireNonNull(var2, null);
      return this;
   }

   public boolean t() {
      long var1 = b ^ 95102698753021L;
      boolean var3 = d<"C">(-867911198316407105L, var1);

      try {
         if (!var3) {
            return (boolean)this.g;
         }

         if (this.g >= 0) {
            return true;
         }
      } catch (Pl var4) {
         throw d<"C">(var4, -868061129745842319L, var1);
      }

      return false;
   }

   public void T() {
      long var1 = b ^ 93731729933913L;
      boolean var10000 = d<"C">(-121176320594411447L, var1);
      this.C.p(this.a(new Object[0]));
      this.g = b<"t">(15383, 8807842299055590240L ^ var1);
      boolean var3 = var10000;
      HO var4 = this.d;

      label20: {
         try {
            var6 = var4;
            if (var3) {
               break label20;
            }

            if (var4 == null) {
               return;
            }
         } catch (Pl var5) {
            throw d<"C">(var5, -121592512136039723L, var1);
         }

         var6 = var4;
      }

      var6.B(true);
   }

   public void P() {
      _P.N().h();
      this.A();
   }

   public void A() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/yN.b J
      // 03: ldc2_w 90362743318586
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 1167429616007165304
      // 0b: lload 1
      // 0c: invokedynamic C (JJ)Z bsm=a/yN.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 3
      // 12: iload 3
      // 13: aload 0
      // 14: getfield a/yN.d La/HO;
      // 17: astore 4
      // 19: ifeq 43
      // 1c: aload 4
      // 1e: ifnonnull 47
      // 21: goto 2e
      // 24: ldc2_w 1167280377187294390
      // 27: lload 1
      // 28: invokedynamic C (Ljava/lang/Object;JJ)La/Pl; bsm=a/yN.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d: athrow
      // 2e: aload 0
      // 2f: bipush 0
      // 30: anewarray 4
      // 33: invokevirtual a/yN.I ([Ljava/lang/Object;)V
      // 36: goto 43
      // 39: ldc2_w 1167280377187294390
      // 3c: lload 1
      // 3d: invokedynamic C (Ljava/lang/Object;JJ)La/Pl; bsm=a/yN.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42: athrow
      // 43: iload 3
      // 44: ifne 90
      // 47: aload 0
      // 48: iload 3
      // 49: ifeq 7a
      // 4c: goto 59
      // 4f: ldc2_w 1167280377187294390
      // 52: lload 1
      // 53: invokedynamic C (Ljava/lang/Object;JJ)La/Pl; bsm=a/yN.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58: athrow
      // 59: getfield a/yN.g I
      // 5c: ifge 90
      // 5f: goto 6c
      // 62: ldc2_w 1167280377187294390
      // 65: lload 1
      // 66: invokedynamic C (Ljava/lang/Object;JJ)La/Pl; bsm=a/yN.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6b: athrow
      // 6c: aload 0
      // 6d: goto 7a
      // 70: ldc2_w 1167280377187294390
      // 73: lload 1
      // 74: invokedynamic C (Ljava/lang/Object;JJ)La/Pl; bsm=a/yN.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 79: athrow
      // 7a: sipush 12351
      // 7d: ldc2_w 5241461346366105903
      // 80: lload 1
      // 81: lxor
      // 82: invokedynamic t (IJ)I bsm=a/yN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 87: putfield a/yN.g I
      // 8a: aload 4
      // 8c: bipush 0
      // 8d: invokevirtual a/HO.B (Z)V
      // 90: return
      // try (12 -> 15): 16 a/Pl
      // try (13 -> 24): 25 a/Pl
      // try (29 -> 34): 35 a/Pl
      // try (31 -> 41): 42 a/Pl
      // try (39 -> 47): 48 a/Pl
   }

   public BV K() {
      return this.R;
   }

   public void R() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/yN.b J
      // 03: ldc2_w 102483958637238
      // 06: lxor
      // 07: lstore 1
      // 08: lload 1
      // 09: dup2
      // 0a: ldc2_w 24680760662185
      // 0d: lxor
      // 0e: lstore 3
      // 0f: pop2
      // 10: ldc2_w 6539090417120772084
      // 13: lload 1
      // 14: invokedynamic C (JJ)Z bsm=a/yN.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19: istore 5
      // 1b: aload 0
      // 1c: iload 5
      // 1e: ifeq cb
      // 21: getfield a/yN.s La/Pe;
      // 24: ifnonnull ac
      // 27: goto 34
      // 2a: ldc2_w 6538958703906526778
      // 2d: lload 1
      // 2e: invokedynamic C (Ljava/lang/Object;JJ)La/Pl; bsm=a/yN.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33: athrow
      // 34: aload 0
      // 35: iload 5
      // 37: ifeq a2
      // 3a: goto 47
      // 3d: ldc2_w 6538958703906526778
      // 40: lload 1
      // 41: invokedynamic C (Ljava/lang/Object;JJ)La/Pl; bsm=a/yN.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46: athrow
      // 47: getfield a/yN.G La/Pe;
      // 4a: ifnull 83
      // 4d: goto 5a
      // 50: ldc2_w 6538958703906526778
      // 53: lload 1
      // 54: invokedynamic C (Ljava/lang/Object;JJ)La/Pl; bsm=a/yN.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 59: athrow
      // 5a: aload 0
      // 5b: iload 5
      // 5d: ifeq cb
      // 60: goto 6d
      // 63: ldc2_w 6538958703906526778
      // 66: lload 1
      // 67: invokedynamic C (Ljava/lang/Object;JJ)La/Pl; bsm=a/yN.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6c: athrow
      // 6d: getfield a/yN.G La/Pe;
      // 70: invokevirtual a/Pe.r ()Z
      // 73: ifeq ac
      // 76: goto 83
      // 79: ldc2_w 6538958703906526778
      // 7c: lload 1
      // 7d: invokedynamic C (Ljava/lang/Object;JJ)La/Pl; bsm=a/yN.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 82: athrow
      // 83: aload 0
      // 84: aload 0
      // 85: getfield a/yN.V La/gF;
      // 88: invokevirtual a/gF.h ()La/U_;
      // 8b: getstatic a/ka.k La/ka;
      // 8e: invokevirtual a/U_.e (La/ka;)La/Pe;
      // 91: putfield a/yN.G La/Pe;
      // 94: aload 0
      // 95: goto a2
      // 98: ldc2_w 6538958703906526778
      // 9b: lload 1
      // 9c: invokedynamic C (Ljava/lang/Object;JJ)La/Pl; bsm=a/yN.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a1: athrow
      // a2: getfield a/yN.R La/BV;
      // a5: aload 0
      // a6: getfield a/yN.G La/Pe;
      // a9: invokevirtual a/BV.Y (La/Pe;)V
      // ac: aload 0
      // ad: getfield a/yN.i La/vG;
      // b0: bipush 1
      // b1: lload 3
      // b2: bipush 2
      // b3: anewarray 4
      // b6: dup_x2
      // b7: dup_x2
      // b8: pop
      // b9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // bc: bipush 1
      // bd: swap
      // be: aastore
      // bf: dup_x1
      // c0: swap
      // c1: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // c4: bipush 0
      // c5: swap
      // c6: aastore
      // c7: invokevirtual a/vG.s ([Ljava/lang/Object;)V
      // ca: aload 0
      // cb: getfield a/yN.V La/gF;
      // ce: new a/NS
      // d1: dup
      // d2: getstatic a/yN.c Ljava/lang/String;
      // d5: aload 0
      // d6: getfield a/yN.R La/BV;
      // d9: aload 0
      // da: invokedynamic getAsDouble (La/yN;)Ljava/util/function/DoubleSupplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()D, a/yN.L ()D, ()D ]
      // df: invokespecial a/NS.<init> (Ljava/lang/String;La/BV;Ljava/util/function/DoubleSupplier;)V
      // e2: invokevirtual a/gF.S (La/NS;)V
      // e5: return
      // try (14 -> 19): 20 a/Pl
      // try (17 -> 27): 28 a/Pl
      // try (24 -> 34): 35 a/Pl
      // try (32 -> 42): 43 a/Pl
      // try (39 -> 50): 51 a/Pl
      // try (47 -> 63): 64 a/Pl
   }

   public void Q() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/yN.b J
      // 03: ldc2_w 60615666597769
      // 06: lxor
      // 07: lstore 1
      // 08: lload 1
      // 09: dup2
      // 0a: ldc2_w 136778187900310
      // 0d: lxor
      // 0e: lstore 3
      // 0f: pop2
      // 10: ldc2_w 540745152738228633
      // 13: lload 1
      // 14: invokedynamic C (JJ)Z bsm=a/yN.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19: invokestatic java/lang/System.nanoTime ()J
      // 1c: lstore 6
      // 1e: aload 0
      // 1f: sipush 15383
      // 22: ldc2_w 8807879756825473712
      // 25: lload 1
      // 26: lxor
      // 27: invokedynamic t (IJ)I bsm=a/yN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c: putfield a/yN.g I
      // 2f: istore 5
      // 31: aload 0
      // 32: getfield a/yN.d La/HO;
      // 35: astore 8
      // 37: iload 5
      // 39: ifne ab
      // 3c: aload 8
      // 3e: ifnull 61
      // 41: goto 4e
      // 44: ldc2_w 540544515974974213
      // 47: lload 1
      // 48: invokedynamic C (Ljava/lang/Object;JJ)La/Pl; bsm=a/yN.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d: athrow
      // 4e: aload 8
      // 50: bipush 0
      // 51: invokevirtual a/HO.B (Z)V
      // 54: goto 61
      // 57: ldc2_w 540544515974974213
      // 5a: lload 1
      // 5b: invokedynamic C (Ljava/lang/Object;JJ)La/Pl; bsm=a/yN.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 60: athrow
      // 61: aload 0
      // 62: iload 5
      // 64: ifne c7
      // 67: getfield a/yN.i La/vG;
      // 6a: bipush 0
      // 6b: lload 3
      // 6c: bipush 2
      // 6d: anewarray 4
      // 70: dup_x2
      // 71: dup_x2
      // 72: pop
      // 73: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 76: bipush 1
      // 77: swap
      // 78: aastore
      // 79: dup_x1
      // 7a: swap
      // 7b: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 7e: bipush 0
      // 7f: swap
      // 80: aastore
      // 81: invokevirtual a/vG.s ([Ljava/lang/Object;)V
      // 84: aload 0
      // 85: getfield a/yN.R La/BV;
      // 88: invokevirtual a/BV.B ()La/oB;
      // 8b: aconst_null
      // 8c: lload 6
      // 8e: invokevirtual a/oB.T (La/Wj;J)Z
      // 91: pop
      // 92: aload 0
      // 93: getfield a/yN.R La/BV;
      // 96: invokevirtual a/BV.B ()La/oB;
      // 99: lload 6
      // 9b: invokevirtual a/oB.f (J)V
      // 9e: goto ab
      // a1: ldc2_w 540544515974974213
      // a4: lload 1
      // a5: invokedynamic C (Ljava/lang/Object;JJ)La/Pl; bsm=a/yN.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // aa: athrow
      // ab: aload 0
      // ac: getfield a/yN.G La/Pe;
      // af: ifnull c6
      // b2: aload 0
      // b3: getfield a/yN.G La/Pe;
      // b6: invokevirtual a/Pe.G ()V
      // b9: goto c6
      // bc: ldc2_w 540544515974974213
      // bf: lload 1
      // c0: invokedynamic C (Ljava/lang/Object;JJ)La/Pl; bsm=a/yN.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c5: athrow
      // c6: aload 0
      // c7: getfield a/yN.V La/gF;
      // ca: aload 0
      // cb: getfield a/yN.R La/BV;
      // ce: invokevirtual a/gF.f (La/BV;)V
      // d1: return
      // try (26 -> 30): 31 a/Pl
      // try (28 -> 38): 39 a/Pl
      // try (43 -> 77): 78 a/Pl
      // try (82 -> 88): 89 a/Pl
   }

   public void k(_F param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/yN.b J
      // 003: ldc2_w 9767641374275
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w 91141133555150
      // 00d: lxor
      // 00e: lstore 4
      // 010: pop2
      // 011: ldc2_w 2759337795254540371
      // 014: lload 2
      // 015: invokedynamic C (JJ)Z bsm=a/yN.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01a: aload 0
      // 01b: getfield a/yN.D La/ZZ;
      // 01e: aload 0
      // 01f: getfield a/yN.E La/nQ;
      // 022: invokeinterface a/nQ.z ()I 1
      // 027: aload 0
      // 028: getfield a/yN.E La/nQ;
      // 02b: invokeinterface a/nQ.o ()I 1
      // 030: aload 0
      // 031: getfield a/yN.E La/nQ;
      // 034: invokeinterface a/nQ.s ()I 1
      // 039: aload 0
      // 03a: getfield a/yN.E La/nQ;
      // 03d: invokeinterface a/nQ.T ()I 1
      // 042: aload 0
      // 043: invokevirtual a/yN.L ()D
      // 046: invokevirtual a/ZZ.h (IIIID)V
      // 049: aload 0
      // 04a: getfield a/yN.R La/BV;
      // 04d: aload 0
      // 04e: getfield a/yN.D La/ZZ;
      // 051: invokevirtual a/ZZ.U ()F
      // 054: aload 0
      // 055: getfield a/yN.D La/ZZ;
      // 058: invokevirtual a/ZZ.Q ()F
      // 05b: invokevirtual a/BV.J (FF)V
      // 05e: aload 0
      // 05f: getfield a/yN.i La/vG;
      // 062: aload 0
      // 063: getfield a/yN.R La/BV;
      // 066: aload 0
      // 067: getfield a/yN.D La/ZZ;
      // 06a: lload 4
      // 06c: dup2_x1
      // 06d: pop2
      // 06e: bipush 3
      // 06f: anewarray 4
      // 072: dup_x1
      // 073: swap
      // 074: bipush 2
      // 075: swap
      // 076: aastore
      // 077: dup_x2
      // 078: dup_x2
      // 079: pop
      // 07a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 07d: bipush 1
      // 07e: swap
      // 07f: aastore
      // 080: dup_x1
      // 081: swap
      // 082: bipush 0
      // 083: swap
      // 084: aastore
      // 085: invokevirtual a/vG.b ([Ljava/lang/Object;)V
      // 088: aload 0
      // 089: getfield a/yN.V La/gF;
      // 08c: invokevirtual a/gF.S ()La/cg;
      // 08f: aload 1
      // 090: aload 0
      // 091: getfield a/yN.R La/BV;
      // 094: aload 0
      // 095: invokevirtual a/yN.q ()La/LB;
      // 098: invokevirtual a/cg.T (La/_F;La/BV;La/LB;)V
      // 09b: istore 6
      // 09d: aload 0
      // 09e: getfield a/yN.x La/O;
      // 0a1: astore 7
      // 0a3: aload 0
      // 0a4: iload 6
      // 0a6: ifne 0ca
      // 0a9: getfield a/yN.g I
      // 0ac: iflt 129
      // 0af: goto 0bc
      // 0b2: ldc2_w 2759116250556951247
      // 0b5: lload 2
      // 0b6: invokedynamic C (Ljava/lang/Object;JJ)La/Pl; bsm=a/yN.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bb: athrow
      // 0bc: aload 0
      // 0bd: goto 0ca
      // 0c0: ldc2_w 2759116250556951247
      // 0c3: lload 2
      // 0c4: invokedynamic C (Ljava/lang/Object;JJ)La/Pl; bsm=a/yN.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c9: athrow
      // 0ca: dup
      // 0cb: getfield a/yN.g I
      // 0ce: dup_x1
      // 0cf: bipush 1
      // 0d0: iadd
      // 0d1: putfield a/yN.g I
      // 0d4: ifle 129
      // 0d7: aload 7
      // 0d9: iload 6
      // 0db: ifne 0fd
      // 0de: goto 0eb
      // 0e1: ldc2_w 2759116250556951247
      // 0e4: lload 2
      // 0e5: invokedynamic C (Ljava/lang/Object;JJ)La/Pl; bsm=a/yN.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ea: athrow
      // 0eb: ifnull 129
      // 0ee: goto 0fb
      // 0f1: ldc2_w 2759116250556951247
      // 0f4: lload 2
      // 0f5: invokedynamic C (Ljava/lang/Object;JJ)La/Pl; bsm=a/yN.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fa: athrow
      // 0fb: aload 7
      // 0fd: invokevirtual a/O.L ()Z
      // 100: ifne 129
      // 103: aload 0
      // 104: sipush 15383
      // 107: ldc2_w 8807880036408529786
      // 10a: lload 2
      // 10b: lxor
      // 10c: invokedynamic t (IJ)I bsm=a/yN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 111: putfield a/yN.g I
      // 114: aload 0
      // 115: bipush 0
      // 116: anewarray 4
      // 119: invokevirtual a/yN.I ([Ljava/lang/Object;)V
      // 11c: goto 129
      // 11f: ldc2_w 2759116250556951247
      // 122: lload 2
      // 123: invokedynamic C (Ljava/lang/Object;JJ)La/Pl; bsm=a/yN.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 128: athrow
      // 129: ldc2_w 2758981966812968768
      // 12c: lload 2
      // 12d: invokedynamic C (JJ)Z bsm=a/yN.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 132: ifne 15f
      // 135: iload 6
      // 137: ifeq 155
      // 13a: goto 147
      // 13d: ldc2_w 2759116250556951247
      // 140: lload 2
      // 141: invokedynamic C (Ljava/lang/Object;JJ)La/Pl; bsm=a/yN.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 146: athrow
      // 147: bipush 0
      // 148: goto 156
      // 14b: ldc2_w 2759116250556951247
      // 14e: lload 2
      // 14f: invokedynamic C (Ljava/lang/Object;JJ)La/Pl; bsm=a/yN.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 154: athrow
      // 155: bipush 1
      // 156: ldc2_w 2759165308130807255
      // 159: lload 2
      // 15a: invokedynamic C (ZJJ)V bsm=a/yN.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15f: return
      // try (81 -> 86): 87 a/Pl
      // try (84 -> 92): 93 a/Pl
      // try (97 -> 107): 108 a/Pl
      // try (104 -> 113): 114 a/Pl
      // try (119 -> 132): 133 a/Pl
      // try (137 -> 143): 144 a/Pl
      // try (141 -> 150): 150 a/Pl
   }

   public boolean c(TT param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/yN.b J
      // 03: ldc2_w 132735273498924
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 82282227801325372
      // 0b: lload 2
      // 0c: invokedynamic C (JJ)Z bsm=a/yN.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 1
      // 12: invokevirtual a/TT.oc ()La/fS;
      // 15: astore 5
      // 17: istore 4
      // 19: aload 0
      // 1a: invokevirtual a/yN.t ()Z
      // 1d: iload 4
      // 1f: ifne b7
      // 22: ifne b6
      // 25: goto 32
      // 28: ldc2_w 82518100341968288
      // 2b: lload 2
      // 2c: invokedynamic C (Ljava/lang/Object;JJ)La/Pl; bsm=a/yN.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31: athrow
      // 32: aload 5
      // 34: iload 4
      // 36: ifne 68
      // 39: goto 46
      // 3c: ldc2_w 82518100341968288
      // 3f: lload 2
      // 40: invokedynamic C (Ljava/lang/Object;JJ)La/Pl; bsm=a/yN.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45: athrow
      // 46: getstatic a/fS.NONE La/fS;
      // 49: if_acmpeq ba
      // 4c: goto 59
      // 4f: ldc2_w 82518100341968288
      // 52: lload 2
      // 53: invokedynamic C (Ljava/lang/Object;JJ)La/Pl; bsm=a/yN.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58: athrow
      // 59: aload 5
      // 5b: goto 68
      // 5e: ldc2_w 82518100341968288
      // 61: lload 2
      // 62: invokedynamic C (Ljava/lang/Object;JJ)La/Pl; bsm=a/yN.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 67: athrow
      // 68: invokevirtual a/fS.i ()Z
      // 6b: iload 4
      // 6d: ifne a1
      // 70: ifne ba
      // 73: goto 80
      // 76: ldc2_w 82518100341968288
      // 79: lload 2
      // 7a: invokedynamic C (Ljava/lang/Object;JJ)La/Pl; bsm=a/yN.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7f: athrow
      // 80: aload 0
      // 81: getfield a/yN.R La/BV;
      // 84: invokevirtual a/BV.B ()La/oB;
      // 87: aload 5
      // 89: aload 1
      // 8a: invokevirtual a/TT.Po ()I
      // 8d: bipush 0
      // 8e: invokestatic java/lang/System.nanoTime ()J
      // 91: invokevirtual a/oB.Z (La/fS;IZJ)Z
      // 94: goto a1
      // 97: ldc2_w 82518100341968288
      // 9a: lload 2
      // 9b: invokedynamic C (Ljava/lang/Object;JJ)La/Pl; bsm=a/yN.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a0: athrow
      // a1: iload 4
      // a3: ifne b7
      // a6: ifeq ba
      // a9: goto b6
      // ac: ldc2_w 82518100341968288
      // af: lload 2
      // b0: invokedynamic C (Ljava/lang/Object;JJ)La/Pl; bsm=a/yN.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b5: athrow
      // b6: bipush 1
      // b7: goto bb
      // ba: bipush 0
      // bb: ireturn
      // try (11 -> 16): 17 a/Pl
      // try (15 -> 24): 25 a/Pl
      // try (21 -> 31): 32 a/Pl
      // try (29 -> 37): 38 a/Pl
      // try (42 -> 46): 47 a/Pl
      // try (45 -> 60): 61 a/Pl
      // try (65 -> 68): 69 a/Pl
   }

   public boolean m(TT param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/yN.b J
      // 03: ldc2_w 52081718041599
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -2020140793050554897
      // 0b: lload 2
      // 0c: invokedynamic C (JJ)Z bsm=a/yN.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 1
      // 12: invokevirtual a/TT.oc ()La/fS;
      // 15: astore 5
      // 17: istore 4
      // 19: aload 5
      // 1b: iload 4
      // 1d: ifne 42
      // 20: getstatic a/fS.NONE La/fS;
      // 23: if_acmpeq 93
      // 26: goto 33
      // 29: ldc2_w -2020288704694538381
      // 2c: lload 2
      // 2d: invokedynamic C (Ljava/lang/Object;JJ)La/Pl; bsm=a/yN.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32: athrow
      // 33: aload 5
      // 35: goto 42
      // 38: ldc2_w -2020288704694538381
      // 3b: lload 2
      // 3c: invokedynamic C (Ljava/lang/Object;JJ)La/Pl; bsm=a/yN.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41: athrow
      // 42: invokevirtual a/fS.i ()Z
      // 45: iload 4
      // 47: ifne 7a
      // 4a: ifne 93
      // 4d: goto 5a
      // 50: ldc2_w -2020288704694538381
      // 53: lload 2
      // 54: invokedynamic C (Ljava/lang/Object;JJ)La/Pl; bsm=a/yN.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 59: athrow
      // 5a: aload 0
      // 5b: getfield a/yN.R La/BV;
      // 5e: invokevirtual a/BV.B ()La/oB;
      // 61: aload 5
      // 63: aload 1
      // 64: invokevirtual a/TT.Po ()I
      // 67: invokestatic java/lang/System.nanoTime ()J
      // 6a: invokevirtual a/oB.f (La/fS;IJ)Z
      // 6d: goto 7a
      // 70: ldc2_w -2020288704694538381
      // 73: lload 2
      // 74: invokedynamic C (Ljava/lang/Object;JJ)La/Pl; bsm=a/yN.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 79: athrow
      // 7a: iload 4
      // 7c: ifne 90
      // 7f: ifeq 93
      // 82: goto 8f
      // 85: ldc2_w -2020288704694538381
      // 88: lload 2
      // 89: invokedynamic C (Ljava/lang/Object;JJ)La/Pl; bsm=a/yN.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8e: athrow
      // 8f: bipush 1
      // 90: goto 94
      // 93: bipush 0
      // 94: ireturn
      // try (11 -> 16): 17 a/Pl
      // try (14 -> 22): 23 a/Pl
      // try (27 -> 31): 32 a/Pl
      // try (30 -> 44): 45 a/Pl
      // try (49 -> 52): 53 a/Pl
   }

   public boolean v(QM param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/yN.b J
      // 03: ldc2_w 129472626203269
      // 06: lxor
      // 07: lstore 2
      // 08: lload 2
      // 09: dup2
      // 0a: ldc2_w 52885497438933
      // 0d: lxor
      // 0e: lstore 4
      // 10: pop2
      // 11: ldc2_w -2121936246617203563
      // 14: lload 2
      // 15: invokedynamic C (JJ)Z bsm=a/yN.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a: lload 4
      // 1c: aload 1
      // 1d: bipush 2
      // 1e: anewarray 4
      // 21: dup_x1
      // 22: swap
      // 23: bipush 1
      // 24: swap
      // 25: aastore
      // 26: dup_x2
      // 27: dup_x2
      // 28: pop
      // 29: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2c: bipush 0
      // 2d: swap
      // 2e: aastore
      // 2f: invokestatic a/yN.T ([Ljava/lang/Object;)La/fS;
      // 32: astore 7
      // 34: istore 6
      // 36: aload 0
      // 37: invokevirtual a/yN.t ()Z
      // 3a: iload 6
      // 3c: ifne b2
      // 3f: ifne b1
      // 42: goto 4f
      // 45: ldc2_w -2122280919269396983
      // 48: lload 2
      // 49: invokedynamic C (Ljava/lang/Object;JJ)La/Pl; bsm=a/yN.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e: athrow
      // 4f: aload 7
      // 51: invokevirtual a/fS.i ()Z
      // 54: iload 6
      // 56: ifne 9c
      // 59: goto 66
      // 5c: ldc2_w -2122280919269396983
      // 5f: lload 2
      // 60: invokedynamic C (Ljava/lang/Object;JJ)La/Pl; bsm=a/yN.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 65: athrow
      // 66: ifeq b5
      // 69: goto 76
      // 6c: ldc2_w -2122280919269396983
      // 6f: lload 2
      // 70: invokedynamic C (Ljava/lang/Object;JJ)La/Pl; bsm=a/yN.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 75: athrow
      // 76: aload 0
      // 77: getfield a/yN.R La/BV;
      // 7a: invokevirtual a/BV.B ()La/oB;
      // 7d: aload 7
      // 7f: aload 1
      // 80: invokevirtual a/QM.ET ()D
      // 83: d2f
      // 84: aload 1
      // 85: invokevirtual a/QM.EF ()D
      // 88: d2f
      // 89: invokestatic java/lang/System.nanoTime ()J
      // 8c: invokevirtual a/oB.P (La/fS;FFJ)Z
      // 8f: goto 9c
      // 92: ldc2_w -2122280919269396983
      // 95: lload 2
      // 96: invokedynamic C (Ljava/lang/Object;JJ)La/Pl; bsm=a/yN.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9b: athrow
      // 9c: iload 6
      // 9e: ifne b2
      // a1: ifeq b5
      // a4: goto b1
      // a7: ldc2_w -2122280919269396983
      // aa: lload 2
      // ab: invokedynamic C (Ljava/lang/Object;JJ)La/Pl; bsm=a/yN.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b0: athrow
      // b1: bipush 1
      // b2: goto b6
      // b5: bipush 0
      // b6: ireturn
      // try (32 -> 37): 38 a/Pl
      // try (36 -> 46): 47 a/Pl
      // try (42 -> 52): 53 a/Pl
      // try (51 -> 69): 70 a/Pl
      // try (74 -> 77): 78 a/Pl
   }

   public boolean A(QM param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/yN.b J
      // 03: ldc2_w 41211444208388
      // 06: lxor
      // 07: lstore 2
      // 08: lload 2
      // 09: dup2
      // 0a: ldc2_w 106253830544212
      // 0d: lxor
      // 0e: lstore 4
      // 10: pop2
      // 11: ldc2_w 6561177689521782342
      // 14: lload 2
      // 15: invokedynamic C (JJ)Z bsm=a/yN.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a: lload 4
      // 1c: aload 1
      // 1d: bipush 2
      // 1e: anewarray 4
      // 21: dup_x1
      // 22: swap
      // 23: bipush 1
      // 24: swap
      // 25: aastore
      // 26: dup_x2
      // 27: dup_x2
      // 28: pop
      // 29: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2c: bipush 0
      // 2d: swap
      // 2e: aastore
      // 2f: invokestatic a/yN.T ([Ljava/lang/Object;)La/fS;
      // 32: astore 7
      // 34: istore 6
      // 36: aload 7
      // 38: invokevirtual a/fS.i ()Z
      // 3b: iload 6
      // 3d: ifeq 76
      // 40: ifeq 8f
      // 43: goto 50
      // 46: ldc2_w 6561027801095411592
      // 49: lload 2
      // 4a: invokedynamic C (Ljava/lang/Object;JJ)La/Pl; bsm=a/yN.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f: athrow
      // 50: aload 0
      // 51: getfield a/yN.R La/BV;
      // 54: invokevirtual a/BV.B ()La/oB;
      // 57: aload 7
      // 59: aload 1
      // 5a: invokevirtual a/QM.ET ()D
      // 5d: d2f
      // 5e: aload 1
      // 5f: invokevirtual a/QM.EF ()D
      // 62: d2f
      // 63: invokestatic java/lang/System.nanoTime ()J
      // 66: invokevirtual a/oB.F (La/fS;FFJ)Z
      // 69: goto 76
      // 6c: ldc2_w 6561027801095411592
      // 6f: lload 2
      // 70: invokedynamic C (Ljava/lang/Object;JJ)La/Pl; bsm=a/yN.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 75: athrow
      // 76: iload 6
      // 78: ifeq 8c
      // 7b: ifeq 8f
      // 7e: goto 8b
      // 81: ldc2_w 6561027801095411592
      // 84: lload 2
      // 85: invokedynamic C (Ljava/lang/Object;JJ)La/Pl; bsm=a/yN.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8a: athrow
      // 8b: bipush 1
      // 8c: goto 90
      // 8f: bipush 0
      // 90: ireturn
      // try (32 -> 37): 38 a/Pl
      // try (36 -> 54): 55 a/Pl
      // try (59 -> 62): 63 a/Pl
   }

   public boolean X(QM var1) {
      return this.R.B().a((float)var1.ET(), (float)var1.EF(), System.nanoTime());
   }

   public boolean J(QM param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/yN.b J
      // 03: ldc2_w 129525890631927
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 3530644215699394279
      // 0b: lload 2
      // 0c: invokedynamic C (JJ)Z bsm=a/yN.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 4
      // 13: aload 0
      // 14: invokevirtual a/yN.t ()Z
      // 17: iload 4
      // 19: ifne 70
      // 1c: ifne 6f
      // 1f: goto 2c
      // 22: ldc2_w 3530299509727591547
      // 25: lload 2
      // 26: invokedynamic C (Ljava/lang/Object;JJ)La/Pl; bsm=a/yN.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b: athrow
      // 2c: aload 0
      // 2d: getfield a/yN.R La/BV;
      // 30: invokevirtual a/BV.B ()La/oB;
      // 33: fconst_0
      // 34: aload 1
      // 35: invokevirtual a/QM.Es ()D
      // 38: dneg
      // 39: d2f
      // 3a: ldc 40.0
      // 3c: fmul
      // 3d: aload 1
      // 3e: invokevirtual a/QM.ET ()D
      // 41: d2f
      // 42: aload 1
      // 43: invokevirtual a/QM.EF ()D
      // 46: d2f
      // 47: invokestatic java/lang/System.nanoTime ()J
      // 4a: invokevirtual a/oB.I (FFFFJ)Z
      // 4d: iload 4
      // 4f: ifne 70
      // 52: goto 5f
      // 55: ldc2_w 3530299509727591547
      // 58: lload 2
      // 59: invokedynamic C (Ljava/lang/Object;JJ)La/Pl; bsm=a/yN.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e: athrow
      // 5f: ifeq 73
      // 62: goto 6f
      // 65: ldc2_w 3530299509727591547
      // 68: lload 2
      // 69: invokedynamic C (Ljava/lang/Object;JJ)La/Pl; bsm=a/yN.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6e: athrow
      // 6f: bipush 1
      // 70: goto 74
      // 73: bipush 0
      // 74: ireturn
      // try (8 -> 13): 14 a/Pl
      // try (12 -> 38): 39 a/Pl
      // try (18 -> 44): 45 a/Pl
   }

   public boolean o(int param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/yN.b J
      // 03: ldc2_w 130425177977363
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 5339773535142342481
      // 0b: lload 2
      // 0c: invokedynamic C (JJ)Z bsm=a/yN.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 4
      // 13: iload 1
      // 14: iload 4
      // 16: ifeq 3d
      // 19: invokestatic java/lang/Character.isValidCodePoint (I)Z
      // 1c: ifeq 86
      // 1f: goto 2c
      // 22: ldc2_w 5339624152415864479
      // 25: lload 2
      // 26: invokedynamic C (Ljava/lang/Object;JJ)La/Pl; bsm=a/yN.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b: athrow
      // 2c: aload 0
      // 2d: invokevirtual a/yN.t ()Z
      // 30: goto 3d
      // 33: ldc2_w 5339624152415864479
      // 36: lload 2
      // 37: invokedynamic C (Ljava/lang/Object;JJ)La/Pl; bsm=a/yN.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c: athrow
      // 3d: iload 4
      // 3f: ifeq 83
      // 42: ifne 82
      // 45: goto 52
      // 48: ldc2_w 5339624152415864479
      // 4b: lload 2
      // 4c: invokedynamic C (Ljava/lang/Object;JJ)La/Pl; bsm=a/yN.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51: athrow
      // 52: aload 0
      // 53: getfield a/yN.R La/BV;
      // 56: invokevirtual a/BV.B ()La/oB;
      // 59: iload 1
      // 5a: invokestatic java/lang/System.nanoTime ()J
      // 5d: invokevirtual a/oB.w (IJ)Z
      // 60: iload 4
      // 62: ifeq 83
      // 65: goto 72
      // 68: ldc2_w 5339624152415864479
      // 6b: lload 2
      // 6c: invokedynamic C (Ljava/lang/Object;JJ)La/Pl; bsm=a/yN.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 71: athrow
      // 72: ifeq 86
      // 75: goto 82
      // 78: ldc2_w 5339624152415864479
      // 7b: lload 2
      // 7c: invokedynamic C (Ljava/lang/Object;JJ)La/Pl; bsm=a/yN.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 81: athrow
      // 82: bipush 1
      // 83: goto 87
      // 86: bipush 0
      // 87: ireturn
      // try (8 -> 13): 14 a/Pl
      // try (11 -> 20): 21 a/Pl
      // try (25 -> 28): 29 a/Pl
      // try (27 -> 41): 42 a/Pl
      // try (33 -> 47): 48 a/Pl
   }

   public boolean G(@Nullable Wj param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/yN.b J
      // 03: ldc2_w 84553130114665
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -8763610019880535943
      // 0b: lload 2
      // 0c: invokedynamic C (JJ)Z bsm=a/yN.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 4
      // 13: aload 0
      // 14: invokevirtual a/yN.t ()Z
      // 17: iload 4
      // 19: ifne 5d
      // 1c: ifne 5c
      // 1f: goto 2c
      // 22: ldc2_w -8763972335318873371
      // 25: lload 2
      // 26: invokedynamic C (Ljava/lang/Object;JJ)La/Pl; bsm=a/yN.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b: athrow
      // 2c: aload 0
      // 2d: getfield a/yN.R La/BV;
      // 30: invokevirtual a/BV.B ()La/oB;
      // 33: aload 1
      // 34: invokestatic java/lang/System.nanoTime ()J
      // 37: invokevirtual a/oB.T (La/Wj;J)Z
      // 3a: iload 4
      // 3c: ifne 5d
      // 3f: goto 4c
      // 42: ldc2_w -8763972335318873371
      // 45: lload 2
      // 46: invokedynamic C (Ljava/lang/Object;JJ)La/Pl; bsm=a/yN.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b: athrow
      // 4c: ifeq 60
      // 4f: goto 5c
      // 52: ldc2_w -8763972335318873371
      // 55: lload 2
      // 56: invokedynamic C (Ljava/lang/Object;JJ)La/Pl; bsm=a/yN.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b: athrow
      // 5c: bipush 1
      // 5d: goto 61
      // 60: bipush 0
      // 61: ireturn
      // try (8 -> 13): 14 a/Pl
      // try (12 -> 26): 27 a/Pl
      // try (18 -> 32): 33 a/Pl
   }

   public boolean F() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/yN.b J
      // 03: ldc2_w 110982299836991
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -7334306568928664529
      // 0b: lload 1
      // 0c: invokedynamic C (JJ)Z bsm=a/yN.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 0
      // 12: getfield a/yN.R La/BV;
      // 15: invokevirtual a/BV.m ()La/Fg;
      // 18: invokevirtual a/Fg.g ()La/CJ2;
      // 1b: astore 4
      // 1d: istore 3
      // 1e: aload 4
      // 20: iload 3
      // 21: ifne 36
      // 24: ifnull 7f
      // 27: goto 34
      // 2a: ldc2_w -7334616056302807373
      // 2d: lload 1
      // 2e: invokedynamic C (Ljava/lang/Object;JJ)La/Pl; bsm=a/yN.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33: athrow
      // 34: aload 4
      // 36: iload 3
      // 37: ifne 61
      // 3a: aload 4
      // 3c: invokevirtual a/CJ2.Q ()La/OB;
      // 3f: invokevirtual a/OB.a ()La/CJ2;
      // 42: if_acmpne 7f
      // 45: goto 52
      // 48: ldc2_w -7334616056302807373
      // 4b: lload 1
      // 4c: invokedynamic C (Ljava/lang/Object;JJ)La/Pl; bsm=a/yN.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51: athrow
      // 52: aload 4
      // 54: goto 61
      // 57: ldc2_w -7334616056302807373
      // 5a: lload 1
      // 5b: invokedynamic C (Ljava/lang/Object;JJ)La/Pl; bsm=a/yN.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 60: athrow
      // 61: invokevirtual a/CJ2.Q ()La/OB;
      // 64: instanceof a/I_
      // 67: iload 3
      // 68: ifne 7c
      // 6b: ifeq 7f
      // 6e: goto 7b
      // 71: ldc2_w -7334616056302807373
      // 74: lload 1
      // 75: invokedynamic C (Ljava/lang/Object;JJ)La/Pl; bsm=a/yN.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7a: athrow
      // 7b: bipush 1
      // 7c: goto 80
      // 7f: bipush 0
      // 80: ireturn
      // try (13 -> 17): 18 a/Pl
      // try (23 -> 29): 30 a/Pl
      // try (25 -> 35): 36 a/Pl
      // try (40 -> 45): 46 a/Pl
   }

   private static fS T(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 0
      // 01: dup
      // 02: bipush 0
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 1
      // 0b: pop
      // 0c: getstatic a/yN.b J
      // 0f: lload 1
      // 10: lxor
      // 11: lstore 1
      // 12: ldc2_w 8670385581491783243
      // 15: lload 1
      // 16: invokedynamic C (JJ)Z bsm=a/yN.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: aload 0
      // 1c: bipush 1
      // 1d: aaload
      // 1e: checkcast a/QM
      // 21: invokevirtual a/QM.dU ()La/aW;
      // 24: astore 5
      // 26: istore 4
      // 28: aload 5
      // 2a: iload 4
      // 2c: ifne 51
      // 2f: ifnonnull 4f
      // 32: goto 3f
      // 35: ldc2_w 8670026565796246743
      // 38: lload 1
      // 39: invokedynamic C (Ljava/lang/Object;JJ)La/Pl; bsm=a/yN.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e: athrow
      // 3f: getstatic a/fS.NONE La/fS;
      // 42: goto 57
      // 45: ldc2_w 8670026565796246743
      // 48: lload 1
      // 49: invokedynamic C (Ljava/lang/Object;JJ)La/Pl; bsm=a/yN.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e: athrow
      // 4f: aload 5
      // 51: invokevirtual a/aW.w ()I
      // 54: invokestatic a/fS.O (I)La/fS;
      // 57: areturn
      // try (22 -> 26): 27 a/Pl
      // try (25 -> 33): 33 a/Pl
   }

   protected eX r() {
      return this.B;
   }

   public void U() {
   }

   public boolean Q(QM var1) {
      return false;
   }

   public double L() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/yN.b J
      // 03: ldc2_w 100825224458819
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 5353496053411722323
      // 0b: lload 1
      // 0c: invokedynamic C (JJ)Z bsm=a/yN.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 0
      // 12: getfield a/yN.C La/vb;
      // 15: aload 0
      // 16: bipush 0
      // 17: anewarray 4
      // 1a: invokevirtual a/yN.a ([Ljava/lang/Object;)F
      // 1d: getstatic a/yN.q La/vQ;
      // 20: invokevirtual a/vb.D (FLa/t;)F
      // 23: f2d
      // 24: dstore 4
      // 26: istore 3
      // 27: aload 0
      // 28: invokevirtual a/yN.r ()La/eX;
      // 2b: astore 6
      // 2d: aload 6
      // 2f: iload 3
      // 30: ifne 45
      // 33: ifnull 75
      // 36: goto 43
      // 39: ldc2_w 5353102985067955919
      // 3c: lload 1
      // 3d: invokedynamic C (Ljava/lang/Object;JJ)La/Pl; bsm=a/yN.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42: athrow
      // 43: aload 6
      // 45: getfield a/eX.R F
      // 48: iload 3
      // 49: ifne 70
      // 4c: fconst_0
      // 4d: fcmpg
      // 4e: ifle 75
      // 51: goto 5e
      // 54: ldc2_w 5353102985067955919
      // 57: lload 1
      // 58: invokedynamic C (Ljava/lang/Object;JJ)La/Pl; bsm=a/yN.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5d: athrow
      // 5e: aload 6
      // 60: getfield a/eX.b F
      // 63: goto 70
      // 66: ldc2_w 5353102985067955919
      // 69: lload 1
      // 6a: invokedynamic C (Ljava/lang/Object;JJ)La/Pl; bsm=a/yN.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6f: athrow
      // 70: fconst_0
      // 71: fcmpg
      // 72: ifgt 82
      // 75: dload 4
      // 77: dreturn
      // 78: ldc2_w 5353102985067955919
      // 7b: lload 1
      // 7c: invokedynamic C (Ljava/lang/Object;JJ)La/Pl; bsm=a/yN.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 81: athrow
      // 82: invokestatic a/G6.L ()La/nW;
      // 85: astore 7
      // 87: aload 7
      // 89: invokevirtual a/nW.sY ()F
      // 8c: aload 6
      // 8e: getfield a/eX.R F
      // 91: fdiv
      // 92: aload 7
      // 94: invokevirtual a/nW.s8 ()F
      // 97: aload 6
      // 99: getfield a/eX.b F
      // 9c: fdiv
      // 9d: invokestatic java/lang/Math.min (FF)F
      // a0: f2d
      // a1: dstore 8
      // a3: dload 8
      // a5: iload 3
      // a6: ifne d3
      // a9: invokestatic java/lang/Double.isFinite (D)Z
      // ac: ifeq d6
      // af: goto bc
      // b2: ldc2_w 5353102985067955919
      // b5: lload 1
      // b6: invokedynamic C (Ljava/lang/Object;JJ)La/Pl; bsm=a/yN.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bb: athrow
      // bc: dload 8
      // be: ldc2_w 0.25
      // c1: dload 4
      // c3: invokestatic a/wK.o (DDD)D
      // c6: goto d3
      // c9: ldc2_w 5353102985067955919
      // cc: lload 1
      // cd: invokedynamic C (Ljava/lang/Object;JJ)La/Pl; bsm=a/yN.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d2: athrow
      // d3: goto d8
      // d6: dload 4
      // d8: dreturn
      // try (21 -> 25): 26 a/Pl
      // try (31 -> 37): 38 a/Pl
      // try (34 -> 44): 45 a/Pl
      // try (49 -> 54): 54 a/Pl
      // try (73 -> 78): 79 a/Pl
      // try (76 -> 87): 88 a/Pl
   }

   protected LB q() {
      return LB.g;
   }

   @Override
   public C0B y() {
      return G6.f(this.L());
   }

   @Override
   public nW P() {
      return G6.z(this.E.s(), this.E.T(), this.L());
   }

   protected int E() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/yN.b J
      // 03: ldc2_w 867436982940
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -8461090309680761716
      // 0b: lload 1
      // 0c: invokedynamic C (JJ)Z bsm=a/yN.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 3
      // 12: invokestatic a/_P.L ()La/MO;
      // 15: iload 3
      // 16: ifne 46
      // 19: ifnonnull 43
      // 1c: goto 29
      // 1f: ldc2_w -8460766477250017776
      // 22: lload 1
      // 23: invokedynamic C (Ljava/lang/Object;JJ)La/Pl; bsm=a/yN.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28: athrow
      // 29: sipush 3188
      // 2c: ldc2_w 9072458835043061696
      // 2f: lload 1
      // 30: lxor
      // 31: invokedynamic t (IJ)I bsm=a/yN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36: goto 49
      // 39: ldc2_w -8460766477250017776
      // 3c: lload 1
      // 3d: invokedynamic C (Ljava/lang/Object;JJ)La/Pl; bsm=a/yN.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42: athrow
      // 43: invokestatic a/_P.L ()La/MO;
      // 46: invokevirtual a/MO.J ()I
      // 49: ireturn
      // try (8 -> 12): 13 a/Pl
      // try (11 -> 23): 23 a/Pl
   }

   protected void m() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/yN.b J
      // 003: ldc2_w 16749774826042
      // 006: lxor
      // 007: lstore 1
      // 008: ldc2_w -7911744721771874440
      // 00b: lload 1
      // 00c: invokedynamic C (JJ)Z bsm=a/yN.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: istore 3
      // 012: aload 0
      // 013: invokevirtual a/yN.F ()Z
      // 016: dup
      // 017: istore 9
      // 019: iload 3
      // 01a: ifeq 060
      // 01d: ifne 043
      // 020: goto 02d
      // 023: ldc2_w -7911876468288790858
      // 026: lload 1
      // 027: invokedynamic C (Ljava/lang/Object;JJ)La/Pl; bsm=a/yN.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02c: athrow
      // 02d: iload 9
      // 02f: sipush 4506
      // 032: ldc2_w 4126795311417920139
      // 035: lload 1
      // 036: lxor
      // 037: invokedynamic t (IJ)I bsm=a/yN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03c: ixor
      // 03d: istore 10
      // 03f: iload 3
      // 040: ifne 0ff
      // 043: iload 9
      // 045: sipush 19406
      // 048: ldc2_w 4060482126962315481
      // 04b: lload 1
      // 04c: lxor
      // 04d: invokedynamic t (IJ)I bsm=a/yN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 052: ixor
      // 053: goto 060
      // 056: ldc2_w -7911876468288790858
      // 059: lload 1
      // 05a: invokedynamic C (Ljava/lang/Object;JJ)La/Pl; bsm=a/yN.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05f: athrow
      // 060: istore 10
      // 062: iload 3
      // 063: ifne 0ff
      // 066: invokestatic a/_P.N ()La/CNx;
      // 069: invokevirtual a/CNx.y ()Z
      // 06c: iload 3
      // 06d: ifeq 0b6
      // 070: goto 07d
      // 073: ldc2_w -7911876468288790858
      // 076: lload 1
      // 077: invokedynamic C (Ljava/lang/Object;JJ)La/Pl; bsm=a/yN.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07c: athrow
      // 07d: dup
      // 07e: istore 9
      // 080: ifeq 099
      // 083: iload 9
      // 085: sipush 14244
      // 088: ldc2_w 8492491582278970551
      // 08b: lload 1
      // 08c: lxor
      // 08d: invokedynamic t (IJ)I bsm=a/yN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 092: ixor
      // 093: istore 10
      // 095: iload 3
      // 096: ifne 0ff
      // 099: iload 9
      // 09b: sipush 316
      // 09e: ldc2_w 1645071108716239401
      // 0a1: lload 1
      // 0a2: lxor
      // 0a3: invokedynamic t (IJ)I bsm=a/yN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a8: ixor
      // 0a9: goto 0b6
      // 0ac: ldc2_w -7911876468288790858
      // 0af: lload 1
      // 0b0: invokedynamic C (Ljava/lang/Object;JJ)La/Pl; bsm=a/yN.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b5: athrow
      // 0b6: istore 10
      // 0b8: iload 3
      // 0b9: ifne 0ff
      // 0bc: return
      // 0bd: invokestatic a/ia.N ()La/ia;
      // 0c0: invokeinterface a/ia.z ()La/JE; 1
      // 0c5: astore 4
      // 0c7: getstatic a/yt.j [La/CP;
      // 0ca: astore 5
      // 0cc: aload 5
      // 0ce: arraylength
      // 0cf: istore 6
      // 0d1: bipush 0
      // 0d2: istore 7
      // 0d4: iload 7
      // 0d6: iload 6
      // 0d8: if_icmpge 0fe
      // 0db: aload 5
      // 0dd: iload 7
      // 0df: aaload
      // 0e0: astore 8
      // 0e2: iload 3
      // 0e3: aload 4
      // 0e5: aload 8
      // 0e7: aload 4
      // 0e9: aload 8
      // 0eb: invokeinterface a/JE.s (La/CP;)La/fS; 2
      // 0f0: invokestatic a/Wh.U (La/fS;)Z
      // 0f3: invokeinterface a/JE.l (La/CP;Z)V 3
      // 0f8: iinc 7 1
      // 0fb: ifne 0d4
      // 0fe: return
      // 0ff: iload 10
      // 101: iload 9
      // 103: ixor
      // 104: sipush 14244
      // 107: ldc2_w 8492491582278970551
      // 10a: lload 1
      // 10b: lxor
      // 10c: invokedynamic t (IJ)I bsm=a/yN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 111: ixor
      // 112: tableswitch 30 0 3 -86 -172 -85 -86
      // 130: aconst_null
      // 131: athrow
      // try (12 -> 15): 16 a/Pl
      // try (28 -> 37): 38 a/Pl
      // try (43 -> 49): 50 a/Pl
      // try (65 -> 74): 75 a/Pl
   }

   private float a(Object[] var1) {
      return this.E() / 100.0F;
   }

   private void I(Object[] var1) {
      ia.N().g().V(this);
   }

   static {
      long var21 = b ^ 26776684157680L;
      a();
      Cipher var18;
      Cipher var10000 = var18 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var21 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var19 = 1; var19 < 8; var19++) {
         var10003[var19] = (byte)(var21 << var19 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var20 = var18.doFinal("íÕ\u0002\u0098ò1Õ\u009f".getBytes("ISO-8859-1"));
      String var31 = a(var20).intern();
      int var10001 = -1;
      c = var31;
      t = new HashMap(13);
      Cipher var7;
      var10000 = var7 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)(var21 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var8 = 1; var8 < 8; var8++) {
         var10003[var8] = (byte)(var21 << var8 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var13 = new long[7];
      int var10 = 0;
      String var11 = "©\u009dý\rì\u0090v/\u001f\u0081 )ÔÞ )\u0090D\u0086\fíÙ{÷-\u0013h§\u0085\u0089b¾ëçùÂ\u0088\\GÁ";
      int var12 = "©\u009dý\rì\u0090v/\u001f\u0081 )ÔÞ )\u0090D\u0086\fíÙ{÷-\u0013h§\u0085\u0089b¾ëçùÂ\u0088\\GÁ".length();
      byte var9 = 0;

      label39:
      while (true) {
         var10001 = var9;
         var9 += 8;
         byte[] var14 = var11.substring(var10001, var9).getBytes("ISO-8859-1");
         long[] var25 = var13;
         var10001 = var10++;
         long var33 = (var14[0] & 255L) << 56
            | (var14[1] & 255L) << 48
            | (var14[2] & 255L) << 40
            | (var14[3] & 255L) << 32
            | (var14[4] & 255L) << 24
            | (var14[5] & 255L) << 16
            | (var14[6] & 255L) << 8
            | var14[7] & 255L;
         byte var38 = -1;

         while (true) {
            long var15 = var33;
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
            long var41 = (var17[0] & 255L) << 56
               | (var17[1] & 255L) << 48
               | (var17[2] & 255L) << 40
               | (var17[3] & 255L) << 32
               | (var17[4] & 255L) << 24
               | (var17[5] & 255L) << 16
               | (var17[6] & 255L) << 8
               | var17[7] & 255L;
            switch (var38) {
               case 0:
                  var25[var10001] = var41;
                  if (var9 >= var12) {
                     l = var13;
                     p = new ConcurrentHashMap();
                     Cipher var2;
                     var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var21 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var3 = 1; var3 < 8; var3++) {
                        var10003[var3] = (byte)(var21 << var3 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var4 = 9151562988007378138L;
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
                     long var36 = (var6[0] & 255L) << 56
                        | (var6[1] & 255L) << 48
                        | (var6[2] & 255L) << 40
                        | (var6[3] & 255L) << 32
                        | (var6[4] & 255L) << 24
                        | (var6[5] & 255L) << 16
                        | (var6[6] & 255L) << 8
                        | var6[7] & 255L;
                     byte var30 = -1;
                     long var0 = var36;
                     q = vQ.Q(var0, Lx.z);
                     return;
                  }
                  break;
               default:
                  var25[var10001] = var41;
                  if (var9 < var12) {
                     continue label39;
                  }

                  var11 = "\u0092ÿR]¼ä5QÅèµf\u0004Pü\u0004";
                  var12 = "\u0092ÿR]¼ä5QÅèµf\u0004Pü\u0004".length();
                  var9 = 0;
            }

            byte var29 = var9;
            var9 += 8;
            var14 = var11.substring(var29, var9).getBytes("ISO-8859-1");
            var25 = var13;
            var10001 = var10++;
            var33 = (var14[0] & 255L) << 56
               | (var14[1] & 255L) << 48
               | (var14[2] & 255L) << 40
               | (var14[3] & 255L) << 32
               | (var14[4] & 255L) << 24
               | (var14[5] & 255L) << 16
               | (var14[6] & 255L) << 8
               | var14[7] & 255L;
            var38 = 0;
         }
      }
   }

   private static Pl b(Pl var0) {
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

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 2336;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = p.get(var14);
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
      long var5 = l[var3];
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
      Object[] var9 = (Object[])t.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            t.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/yN", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = p.putIfAbsent(var14, var17);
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
         throw new RuntimeException("a/yN" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (z[var4] != null) {
         return var4;
      }

      Object var5 = w[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 51;
         case 1 -> 37;
         case 2 -> 17;
         case 3 -> 22;
         case 4 -> 8;
         case 5 -> 38;
         case 6 -> 35;
         case 7 -> 16;
         case 8 -> 45;
         case 9 -> 13;
         case 10 -> 14;
         case 11 -> 36;
         case 12 -> 59;
         case 13 -> 9;
         case 14 -> 56;
         case 15 -> 6;
         case 16 -> 31;
         case 17 -> 58;
         case 18 -> 19;
         case 19 -> 1;
         case 20 -> 48;
         case 21 -> 10;
         case 22 -> 57;
         case 23 -> 15;
         case 24 -> 2;
         case 25 -> 32;
         case 26 -> 21;
         case 27 -> 7;
         case 28 -> 62;
         case 29 -> 0;
         case 30 -> 26;
         case 31 -> 29;
         case 32 -> 55;
         case 33 -> 42;
         case 34 -> 60;
         case 35 -> 49;
         case 36 -> 12;
         case 37 -> 44;
         case 38 -> 41;
         case 39 -> 34;
         case 40 -> 39;
         case 41 -> 24;
         case 42 -> 43;
         case 43 -> 40;
         case 44 -> 3;
         case 45 -> 52;
         case 46 -> 47;
         case 47 -> 27;
         case 48 -> 4;
         case 49 -> 46;
         case 50 -> 30;
         case 51 -> 63;
         case 52 -> 33;
         case 53 -> 20;
         case 54 -> 50;
         case 55 -> 23;
         case 56 -> 54;
         case 57 -> 61;
         case 58 -> 53;
         case 59 -> 5;
         case 60 -> 18;
         case 61 -> 28;
         case 62 -> 11;
         default -> 25;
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

      z[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      w[0] = "QC^x";
      w[1] = "r|R\u0007";
      w[2] = " M+";
      w[3] = boolean.class;
      z[3] = "java/lang/Boolean";
      w[4] = void.class;
      z[4] = "java/lang/Void";
      w[5] = "iNYz";
      w[6] = "\u0003jq\u000bN\u0010\be`D/\u001e\u0003nd\u001e";
      w[7] = "]y\u001bj{D\\y\u001b&\u00030a{\njy\u0014\u0007,\r1:y";
      w[8] = "5\u0010{H%l4\u0010{\u0004])\t\u0012jH'<oEm\u0013dQ2\u0017)\u0015>hd\u0015\"\u000f]";
      w[9] = "HQ\u000f;X?A\t\u001c\u0004\u0002F\u0012P\nkY:ZS\u001f9h\u007f\u0012\u000e\u00025\u00147\u0011\u001bP\u0004";
      w[10] = "O;eJY\f\u000ez{\u0016%:v|f\u0015_\u0010\u0010+aN\u001c}My%HFD\u001b{.R%";
      w[11] = "\u0007^\u0003.]QF\u001f\u001dr!f>\u0019\u0000q[MXN\u0007*\u0018 ";
      w[12] = "n:zq;\u0017/{d-G\u0019W}y.=\u000b1*~u~f";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = w[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(z[var4], false, yN.class.getClassLoader());
            w[var4] = var5;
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
      Object var5 = w[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = z[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            w[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  w[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(427277676774694L, 0L);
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
      Object var5 = w[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = z[var4];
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
            w[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(427277676774694L, 0L);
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
                  w[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(427277676774694L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'o' && var8 != 'v' && var8 != 246 && var8 != 'w') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)w[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 225) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'C') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)w[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'o') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'v') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 246) {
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

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/yN" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
