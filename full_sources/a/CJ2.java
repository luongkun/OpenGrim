package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Objects;
import java.util.AbstractMap.SimpleImmutableEntry;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.jspecify.annotations.Nullable;

public class CJ2 {
   private final OB f;
   private CG C;
   private boolean v;
   private boolean U;
   private CPm R;
   private boolean B;
   private int e;
   private int z;
   private @Nullable tN o;
   private static boolean S;
   private static final long a = odd.HW(MethodHandles.lookup().lookupClass());
   private static final long b;
   private static final Object[] c = new Object[32];
   private static final String[] d = new String[32];

   public CJ2(OB var1) {
      long var2 = a ^ 131767610163908L;
      super();
      this.C = a<"ð">(-5359951657995775830L, var2);
      this.v = (boolean)((int)b);
      this.R = a<"ð">(-5359818303323684813L, var2);
      this.f = var1;
   }

   public OB Q() {
      return this.f;
   }

   public CG x() {
      return this.C;
   }

   public void I(CG var1) {
      long var2 = a ^ 133696802854651L;

      try {
         if (Objects.requireNonNull(var1, null) != this.C) {
            this.C = var1;
            a<"È">(this.f, 7035632905813812491L, var2);
         }
      } catch (IllegalArgumentException var4) {
         throw a<"Á">(var4, 7035508214733101257L, var2);
      }
   }

   public boolean n() {
      return this.v;
   }

   public void p(boolean param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/CJ2.a J
      // 03: ldc2_w 139683789916861
      // 06: lxor
      // 07: lstore 2
      // 08: lload 2
      // 09: dup2
      // 0a: ldc2_w 14588714599519
      // 0d: lxor
      // 0e: lstore 4
      // 10: pop2
      // 11: ldc2_w -4763605163060466036
      // 14: lload 2
      // 15: invokedynamic Á (JJ)Z bsm=a/CJ2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a: istore 6
      // 1c: iload 1
      // 1d: aload 0
      // 1e: getfield a/CJ2.v Z
      // 21: if_icmpeq 8d
      // 24: aload 0
      // 25: iload 1
      // 26: putfield a/CJ2.v Z
      // 29: aload 0
      // 2a: ldc2_w -4762703629629583152
      // 2d: lload 2
      // 2e: invokedynamic ð (JJ)La/CD; bsm=a/CJ2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33: iload 1
      // 34: iload 6
      // 36: ifne 57
      // 39: goto 46
      // 3c: ldc2_w -4763361585670486897
      // 3f: lload 2
      // 40: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CJ2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45: athrow
      // 46: ifne 5a
      // 49: goto 56
      // 4c: ldc2_w -4763361585670486897
      // 4f: lload 2
      // 50: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CJ2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55: athrow
      // 56: bipush 1
      // 57: goto 5b
      // 5a: bipush 0
      // 5b: lload 4
      // 5d: bipush 3
      // 5e: anewarray 4
      // 61: dup_x2
      // 62: dup_x2
      // 63: pop
      // 64: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 67: bipush 2
      // 68: swap
      // 69: aastore
      // 6a: dup_x1
      // 6b: swap
      // 6c: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 6f: bipush 1
      // 70: swap
      // 71: aastore
      // 72: dup_x1
      // 73: swap
      // 74: bipush 0
      // 75: swap
      // 76: aastore
      // 77: ldc2_w -4763097585470909244
      // 7a: lload 2
      // 7b: invokedynamic È (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/CJ2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 80: aload 0
      // 81: getfield a/CJ2.f La/OB;
      // 84: ldc2_w -4763242375222380211
      // 87: lload 2
      // 88: invokedynamic È (Ljava/lang/Object;JJ)V bsm=a/CJ2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8d: return
      // try (14 -> 28): 29 java/lang/IllegalArgumentException
      // try (18 -> 34): 35 java/lang/IllegalArgumentException
   }

   public boolean R() {
      return this.U;
   }

   public void O(boolean var1) {
      long var2 = a ^ 34457285024598L;
      long var4 = var2 ^ 119952794244532L;

      try {
         if (var1 != this.U) {
            this.U = var1;
            CD var10001 = a<"ð">(-6050432603511807938L, var2);
            Object[] var10005 = new Object[]{null, null, var4};
            var10005[1] = var1;
            var10005[0] = var10001;
            a<"È">(this, var10005, -6049051561245915857L, var2);
            a<"È">(this.f, -6048633263753385818L, var2);
         }
      } catch (IllegalArgumentException var6) {
         throw a<"Á">(var6, -6048822774480726684L, var2);
      }
   }

   public CPm J() {
      return this.R;
   }

   public void e(CPm var1) {
      long var2 = a ^ 6313140335744L;

      try {
         if (Objects.requireNonNull(var1, null) != this.R) {
            this.R = var1;
            a<"È">(this.f, -4334456270420883600L, var2);
         }
      } catch (IllegalArgumentException var4) {
         throw a<"Á">(var4, -4334616410013566286L, var2);
      }
   }

   public boolean D() {
      return this.B;
   }

   public void v(boolean var1) {
      long var2 = a ^ 6104460485886L;

      try {
         if (var1 != this.B) {
            this.B = var1;
            a<"È">(this.f, -7807294742083463410L, var2);
         }
      } catch (IllegalArgumentException var4) {
         throw a<"Á">(var4, -7807454601161889076L, var2);
      }
   }

   public int V() {
      return this.e;
   }

   public void Y(int var1) {
      long var2 = a ^ 68660030637415L;

      try {
         if (var1 != this.e) {
            this.e = var1;
            a<"È">(this.f, -990843374282377577L, var2);
         }
      } catch (IllegalArgumentException var4) {
         throw a<"Á">(var4, -990964985619297451L, var2);
      }
   }

   public int J() {
      return this.z;
   }

   public boolean Z(zS param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/CJ2.a J
      // 03: ldc2_w 49934462684252
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 8864513668723026029
      // 0b: lload 2
      // 0c: invokedynamic Á (JJ)Z bsm=a/CJ2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 4
      // 13: aload 0
      // 14: getfield a/CJ2.z I
      // 17: iload 4
      // 19: ifne 45
      // 1c: aload 1
      // 1d: ldc2_w 8865237245358303907
      // 20: lload 2
      // 21: invokedynamic È (Ljava/lang/Object;JJ)I bsm=a/CJ2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26: iand
      // 27: ifeq 48
      // 2a: goto 37
      // 2d: ldc2_w 8864334764935103086
      // 30: lload 2
      // 31: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CJ2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36: athrow
      // 37: bipush 1
      // 38: goto 45
      // 3b: ldc2_w 8864334764935103086
      // 3e: lload 2
      // 3f: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CJ2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44: athrow
      // 45: goto 49
      // 48: bipush 0
      // 49: ireturn
      // try (8 -> 18): 19 java/lang/IllegalArgumentException
      // try (12 -> 24): 25 java/lang/IllegalArgumentException
   }

   public void g(int param1, @Nullable tN param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/CJ2.a J
      // 03: ldc2_w 130554116018551
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w -1860461765846354618
      // 0b: lload 3
      // 0c: invokedynamic Á (JJ)Z bsm=a/CJ2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 5
      // 13: iload 1
      // 14: iload 5
      // 16: ifne 50
      // 19: bipush 1
      // 1a: ldc2_w -1860269226289096130
      // 1d: lload 3
      // 1e: invokedynamic Á (JJ)[La/zS; bsm=a/CJ2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23: arraylength
      // 24: ishl
      // 25: ineg
      // 26: iand
      // 27: ifeq 4f
      // 2a: goto 37
      // 2d: ldc2_w -1860221570744131771
      // 30: lload 3
      // 31: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CJ2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36: athrow
      // 37: new java/lang/IllegalArgumentException
      // 3a: dup
      // 3b: iload 1
      // 3c: invokestatic java/lang/Integer.toBinaryString (I)Ljava/lang/String;
      // 3f: pop
      // 40: aconst_null
      // 41: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 44: athrow
      // 45: ldc2_w -1860221570744131771
      // 48: lload 3
      // 49: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CJ2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e: athrow
      // 4f: iload 1
      // 50: iload 5
      // 52: ifne 79
      // 55: ifeq 78
      // 58: goto 65
      // 5b: ldc2_w -1860221570744131771
      // 5e: lload 3
      // 5f: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CJ2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 64: athrow
      // 65: aload 2
      // 66: aconst_null
      // 67: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 6a: pop
      // 6b: goto 78
      // 6e: ldc2_w -1860221570744131771
      // 71: lload 3
      // 72: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CJ2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 77: athrow
      // 78: iload 1
      // 79: ifne 8a
      // 7c: aconst_null
      // 7d: goto 8b
      // 80: ldc2_w -1860221570744131771
      // 83: lload 3
      // 84: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CJ2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 89: athrow
      // 8a: aload 2
      // 8b: astore 6
      // 8d: iload 5
      // 8f: ifne d5
      // 92: iload 1
      // 93: aload 0
      // 94: getfield a/CJ2.z I
      // 97: if_icmpne bd
      // 9a: goto a7
      // 9d: ldc2_w -1860221570744131771
      // a0: lload 3
      // a1: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CJ2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a6: athrow
      // a7: aload 6
      // a9: aload 0
      // aa: getfield a/CJ2.o La/tN;
      // ad: if_acmpeq e2
      // b0: goto bd
      // b3: ldc2_w -1860221570744131771
      // b6: lload 3
      // b7: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CJ2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bc: athrow
      // bd: aload 0
      // be: iload 1
      // bf: putfield a/CJ2.z I
      // c2: aload 0
      // c3: aload 6
      // c5: putfield a/CJ2.o La/tN;
      // c8: goto d5
      // cb: ldc2_w -1860221570744131771
      // ce: lload 3
      // cf: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CJ2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d4: athrow
      // d5: aload 0
      // d6: getfield a/CJ2.f La/OB;
      // d9: ldc2_w -1860098806208503161
      // dc: lload 3
      // dd: invokedynamic È (Ljava/lang/Object;JJ)V bsm=a/CJ2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e2: return
      // try (8 -> 20): 21 java/lang/IllegalArgumentException
      // try (11 -> 33): 33 java/lang/IllegalArgumentException
      // try (38 -> 41): 42 java/lang/IllegalArgumentException
      // try (40 -> 50): 51 java/lang/IllegalArgumentException
      // try (56 -> 59): 59 java/lang/IllegalArgumentException
      // try (65 -> 71): 72 java/lang/IllegalArgumentException
      // try (67 -> 80): 81 java/lang/IllegalArgumentException
      // try (76 -> 91): 92 java/lang/IllegalArgumentException
   }

   public boolean t(zS param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/CJ2.a J
      // 03: ldc2_w 20542154979667
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -3599621534781064776
      // 0b: lload 2
      // 0c: invokedynamic Á (JJ)Z bsm=a/CJ2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 0
      // 12: getfield a/CJ2.o La/tN;
      // 15: astore 5
      // 17: istore 4
      // 19: aload 0
      // 1a: iload 4
      // 1c: ifeq 40
      // 1f: getfield a/CJ2.v Z
      // 22: ifeq 96
      // 25: goto 32
      // 28: ldc2_w -3599697421305972895
      // 2b: lload 2
      // 2c: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CJ2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31: athrow
      // 32: aload 0
      // 33: goto 40
      // 36: ldc2_w -3599697421305972895
      // 39: lload 2
      // 3a: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CJ2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f: athrow
      // 40: aload 1
      // 41: ldc2_w -3600413451703801812
      // 44: lload 2
      // 45: invokedynamic È (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/CJ2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a: ifeq 96
      // 4d: aload 5
      // 4f: iload 4
      // 51: ifeq 73
      // 54: goto 61
      // 57: ldc2_w -3599697421305972895
      // 5a: lload 2
      // 5b: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CJ2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 60: athrow
      // 61: ifnull 96
      // 64: goto 71
      // 67: ldc2_w -3599697421305972895
      // 6a: lload 2
      // 6b: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CJ2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 70: athrow
      // 71: aload 5
      // 73: aload 1
      // 74: ldc2_w -3600592207754623420
      // 77: lload 2
      // 78: invokedynamic È (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/CJ2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7d: iload 4
      // 7f: ifeq 93
      // 82: ifeq 96
      // 85: goto 92
      // 88: ldc2_w -3599697421305972895
      // 8b: lload 2
      // 8c: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CJ2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 91: athrow
      // 92: bipush 1
      // 93: goto 97
      // 96: bipush 0
      // 97: ireturn
      // try (11 -> 16): 17 java/lang/IllegalArgumentException
      // try (14 -> 22): 23 java/lang/IllegalArgumentException
      // try (27 -> 35): 36 java/lang/IllegalArgumentException
      // try (32 -> 41): 42 java/lang/IllegalArgumentException
      // try (47 -> 54): 55 java/lang/IllegalArgumentException
   }

   public boolean s() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/CJ2.a J
      // 03: ldc2_w 36026824666392
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 6503375037180456435
      // 0b: lload 1
      // 0c: invokedynamic Á (JJ)Z bsm=a/CJ2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 3
      // 12: aload 0
      // 13: iload 3
      // 14: ifeq 41
      // 17: getfield a/CJ2.C La/CG;
      // 1a: ldc2_w 6503751252024475510
      // 1d: lload 1
      // 1e: invokedynamic ð (JJ)La/CG; bsm=a/CJ2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23: if_acmpne 7d
      // 26: goto 33
      // 29: ldc2_w 6503334401112630058
      // 2c: lload 1
      // 2d: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CJ2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32: athrow
      // 33: aload 0
      // 34: goto 41
      // 37: ldc2_w 6503334401112630058
      // 3a: lload 1
      // 3b: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CJ2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40: athrow
      // 41: getfield a/CJ2.B Z
      // 44: iload 3
      // 45: ifeq 7e
      // 48: ifne 7d
      // 4b: goto 58
      // 4e: ldc2_w 6503334401112630058
      // 51: lload 1
      // 52: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CJ2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57: athrow
      // 58: aload 0
      // 59: getfield a/CJ2.z I
      // 5c: iload 3
      // 5d: ifeq 7e
      // 60: goto 6d
      // 63: ldc2_w 6503334401112630058
      // 66: lload 1
      // 67: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CJ2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6c: athrow
      // 6d: ifeq 81
      // 70: goto 7d
      // 73: ldc2_w 6503334401112630058
      // 76: lload 1
      // 77: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CJ2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7c: athrow
      // 7d: bipush 1
      // 7e: goto 82
      // 81: bipush 0
      // 82: ireturn
      // try (8 -> 16): 17 java/lang/IllegalArgumentException
      // try (11 -> 22): 23 java/lang/IllegalArgumentException
      // try (27 -> 31): 32 java/lang/IllegalArgumentException
      // try (30 -> 40): 41 java/lang/IllegalArgumentException
      // try (36 -> 46): 47 java/lang/IllegalArgumentException
   }

   private void m(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 1
      // 01: dup
      // 02: bipush 2
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 2
      // 0b: pop
      // 0c: getstatic a/CJ2.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: ldc2_w 1074001294935390548
      // 15: lload 2
      // 16: invokedynamic Á (JJ)Z bsm=a/CJ2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: istore 6
      // 1d: aload 0
      // 1e: iload 6
      // 20: ifeq 4e
      // 23: getfield a/CJ2.f La/OB;
      // 26: ldc2_w 1073645648765244808
      // 29: lload 2
      // 2a: invokedynamic È (Ljava/lang/Object;JJ)La/CJ2; bsm=a/CJ2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f: aload 0
      // 30: if_acmpne 72
      // 33: goto 40
      // 36: ldc2_w 1073901191399946125
      // 39: lload 2
      // 3a: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CJ2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f: athrow
      // 40: aload 0
      // 41: goto 4e
      // 44: ldc2_w 1073901191399946125
      // 47: lload 2
      // 48: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CJ2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d: athrow
      // 4e: getfield a/CJ2.f La/OB;
      // 51: ldc2_w 1073828270423417139
      // 54: lload 2
      // 55: invokedynamic È (Ljava/lang/Object;JJ)La/C0; bsm=a/CJ2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a: aload 1
      // 5b: bipush 0
      // 5c: aaload
      // 5d: checkcast a/CD
      // 60: aload 1
      // 61: bipush 1
      // 62: aaload
      // 63: checkcast java/lang/Boolean
      // 66: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 69: ldc2_w 1073481411969454143
      // 6c: lload 2
      // 6d: invokedynamic È (Ljava/lang/Object;Ljava/lang/Object;ZJJ)V bsm=a/CJ2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 72: return
      // try (16 -> 25): 26 java/lang/IllegalArgumentException
      // try (19 -> 31): 32 java/lang/IllegalArgumentException
   }

   public static void L(boolean var0) {
      S = var0;
   }

   public static boolean b() {
      return S;
   }

   public static boolean B() {
      boolean var0 = b();
      return !var0;
   }

   static {
      long var5 = a ^ 63136244856404L;
      a();
      if (a<"Á">(75716980837962341L, var5)) {
         a<"Á">(true, 76208281441313983L, var5);
      }

      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var5 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var2 = 2906163491977661900L;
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
      long var7 = (var4[0] & 255L) << 56
         | (var4[1] & 255L) << 48
         | (var4[2] & 255L) << 40
         | (var4[3] & 255L) << 32
         | (var4[4] & 255L) << 24
         | (var4[5] & 255L) << 16
         | (var4[6] & 255L) << 8
         | var4[7] & 255L;
      byte var10001 = -1;
      b = var7;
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
         case 0 -> 32;
         case 1 -> 26;
         case 2 -> 50;
         case 3 -> 51;
         case 4 -> 0;
         case 5 -> 7;
         case 6 -> 36;
         case 7 -> 60;
         case 8 -> 9;
         case 9 -> 5;
         case 10 -> 12;
         case 11 -> 39;
         case 12 -> 37;
         case 13 -> 10;
         case 14 -> 34;
         case 15 -> 4;
         case 16 -> 1;
         case 17 -> 43;
         case 18 -> 42;
         case 19 -> 62;
         case 20 -> 44;
         case 21 -> 23;
         case 22 -> 18;
         case 23 -> 49;
         case 24 -> 54;
         case 25 -> 16;
         case 26 -> 14;
         case 27 -> 21;
         case 28 -> 22;
         case 29 -> 58;
         case 30 -> 20;
         case 31 -> 41;
         case 32 -> 17;
         case 33 -> 24;
         case 34 -> 47;
         case 35 -> 35;
         case 36 -> 28;
         case 37 -> 27;
         case 38 -> 3;
         case 39 -> 40;
         case 40 -> 59;
         case 41 -> 8;
         case 42 -> 56;
         case 43 -> 25;
         case 44 -> 52;
         case 45 -> 29;
         case 46 -> 15;
         case 47 -> 2;
         case 48 -> 46;
         case 49 -> 55;
         case 50 -> 48;
         case 51 -> 13;
         case 52 -> 30;
         case 53 -> 61;
         case 54 -> 11;
         case 55 -> 57;
         case 56 -> 45;
         case 57 -> 19;
         case 58 -> 63;
         case 59 -> 31;
         case 60 -> 53;
         case 61 -> 6;
         case 62 -> 38;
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

      d[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      c[0] = "t\u001eTa\b";
      c[1] = boolean.class;
      d[1] = "java/lang/Boolean";
      c[2] = "\u000f\u0019\nw";
      c[3] = "\u0013\u000e(J8os";
      c[4] = ",dGY1\u007f'kV\u0016V\u007f*`VYsR4bDUz}2@I[zc2l^V";
      c[5] = "&\u007f\u0017S";
      c[6] = void.class;
      d[6] = "java/lang/Void";
      c[7] = "H9s&";
      c[8] = "U-]u";
      c[9] = int.class;
      d[9] = "java/lang/Integer";
      c[10] = "\u001fW\tM;\u0014jw\u0002B*[\u000by\tI.\u0001\u007f";
      c[11] = "ew9.";
      c[12] = "{\u00183\t";
      c[13] = "G!q\u0003\u000e";
      c[14] = ")k\u0011\u0013jI\"d\u0000\\\u000bG)o\u0004\u0006";
      c[15] = "H\u00008:\nn\n\u001c` zJu^8!\u0002w\u001c\u001c$y\u0018";
      c[16] = ".e>@\u001f$.mbN\"?\u0015d3\u001e\u001c/~;3\u007f";
      c[17] = "\u0014\u0004 2~6K\u0004AF\u0007%\u0000\u001ey}\u007fe\u001c\u0014A";
      c[18] = "\u0004\f\u0003;Z\u0013O\u0015W<3b4[T4\fE\u000b\u0010M`\u000b";
      c[19] = ".\u0014F,\u001ccs]C8mw~\b\u0001;\u0016\t-\u0003\u00055\u001c2j\u001eE2m";
      c[20] = "l:hM<)3:\t\u001aExw:6\u0013y.2<es\u007f?kdiO)zm7\t";
      c[21] = "gn\\q|Agf\u0000\u007fAA\\4P#-_drNw=3";
      c[22] = "rZ5^MfrRiPpqI\u00015\u0018Jm1W!\u001cJ\u0014";
      c[23] = "\tg\u0005N!tVgd\u001aXg\u001d}\\\u0001 '\u0001wd";
      c[24] = "jG^=Cg5G?f:32K\u0001:YulA@\u0003\u0006`u\u001cF{Ptq\u001c?";
      c[25] = "\u0007Y.p> D@!\"Wt8\u00129t-`ROpq9\u0011@Y:v&i\u0000E0N";
      c[26] = "b}9\u001f;C=}XsB\u0011|&\"P(L5#6!:Z\u007f$)YzFu\u001c";
      c[27] = "zfn5im'/k!\u0018fC 7tum3q9ri\u0007";
      c[28] = "mLV\n<}1EQ\u0000CB\\\u001aT\u0006*}#F]\u0001 ";
      c[29] = "1\u001bR\b4Cs\u0007\n\u0012Dh\fER\u0013<Ze\u0007NK&";
      c[30] = "j+\u000feDp,5[u(8Wv\u0001jP8>4\u001d2JH/9\u00191Y0o%\u0013\t\u0014$.q\u001bqB0*qb";
      c[31] = "VK\u0018Q}\u0014\tKy+\u0004\u0007BQA\u001e|G^[ySh\u0006\nS\u0001\u0005|\u0002\n*";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = c[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(d[var4], false, CJ2.class.getClassLoader());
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
            var12 = b(988056135985846L, 0L);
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
            var23 = b(988056135985846L, 0L);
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
            var23 = b(988056135985846L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 237 && var8 != 242 && var8 != 240 && var8 != 'b') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)c[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 200) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 193) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)c[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 237) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 242) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 240) {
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
         throw new RuntimeException("a/CJ2" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
