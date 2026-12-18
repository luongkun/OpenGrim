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

public class IF extends OB {
   private mj va;
   private mj vk;
   private static final long bb = odd.gX(MethodHandles.lookup().lookupClass());
   private static final Object[] Ab = new Object[39];
   private static final String[] Bb = new String[39];

   public IF() {
      long var1 = bb ^ 101258478345252L;
      super();
      this.va = h<"I">(27592738808214615L, var1);
      this.vk = h<"I">(27592738808214615L, var1);
   }

   public mj F() {
      return this.va;
   }

   public mj j() {
      return this.vk;
   }

   public void A(mj param1, mj param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/IF.bb J
      // 03: ldc2_w 17724024486076
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w 2663279676712929622
      // 0b: lload 3
      // 0c: invokedynamic x (JJ)[Ljava/lang/String; bsm=a/IF.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 5
      // 13: aload 1
      // 14: aload 5
      // 16: ifnull 4c
      // 19: aconst_null
      // 1a: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 1d: pop
      // 1e: aload 2
      // 1f: aconst_null
      // 20: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 23: pop
      // 24: aload 1
      // 25: ldc2_w 2662808541682787513
      // 28: lload 3
      // 29: invokedynamic I (JJ)La/mj; bsm=a/IF.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e: if_acmpeq 6a
      // 31: goto 3e
      // 34: ldc2_w 2663671876929953178
      // 37: lload 3
      // 38: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/IF.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d: athrow
      // 3e: aload 2
      // 3f: goto 4c
      // 42: ldc2_w 2663671876929953178
      // 45: lload 3
      // 46: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/IF.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b: athrow
      // 4c: aload 5
      // 4e: ifnull 88
      // 51: ldc2_w 2662808541682787513
      // 54: lload 3
      // 55: invokedynamic I (JJ)La/mj; bsm=a/IF.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a: if_acmpne 87
      // 5d: goto 6a
      // 60: ldc2_w 2663671876929953178
      // 63: lload 3
      // 64: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/IF.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 69: athrow
      // 6a: new java/lang/IllegalArgumentException
      // 6d: dup
      // 6e: aload 1
      // 6f: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 72: aload 2
      // 73: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 76: pop
      // 77: pop
      // 78: aconst_null
      // 79: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 7c: athrow
      // 7d: ldc2_w 2663671876929953178
      // 80: lload 3
      // 81: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/IF.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 86: athrow
      // 87: aload 1
      // 88: aload 0
      // 89: aload 5
      // 8b: ifnull b0
      // 8e: getfield a/IF.va La/mj;
      // 91: if_acmpne b6
      // 94: goto a1
      // 97: ldc2_w 2663671876929953178
      // 9a: lload 3
      // 9b: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/IF.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a0: athrow
      // a1: aload 2
      // a2: aload 0
      // a3: goto b0
      // a6: ldc2_w 2663671876929953178
      // a9: lload 3
      // aa: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/IF.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // af: athrow
      // b0: getfield a/IF.vk La/mj;
      // b3: if_acmpeq d7
      // b6: aload 0
      // b7: aload 1
      // b8: putfield a/IF.va La/mj;
      // bb: aload 0
      // bc: aload 2
      // bd: putfield a/IF.vk La/mj;
      // c0: aload 0
      // c1: ldc2_w 2663117048778620714
      // c4: lload 3
      // c5: invokedynamic U (Ljava/lang/Object;JJ)V bsm=a/IF.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ca: goto d7
      // cd: ldc2_w 2663671876929953178
      // d0: lload 3
      // d1: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/IF.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d6: athrow
      // d7: return
      // try (8 -> 23): 24 java/lang/IllegalArgumentException
      // try (11 -> 29): 30 java/lang/IllegalArgumentException
      // try (34 -> 40): 41 java/lang/IllegalArgumentException
      // try (36 -> 56): 56 java/lang/IllegalArgumentException
      // try (61 -> 66): 67 java/lang/IllegalArgumentException
      // try (64 -> 73): 74 java/lang/IllegalArgumentException
      // try (78 -> 90): 91 java/lang/IllegalArgumentException
   }

   @Override
   protected void l(MQ param1, long param2, Po param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/IF.bb J
      // 003: ldc2_w 135272523623308
      // 006: lxor
      // 007: lstore 5
      // 009: lload 5
      // 00b: dup2
      // 00c: ldc2_w 42192711143028
      // 00f: lxor
      // 010: lstore 7
      // 012: pop2
      // 013: ldc2_w 4018818183952915046
      // 016: lload 5
      // 018: invokedynamic x (JJ)[Ljava/lang/String; bsm=a/IF.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01d: astore 9
      // 01f: lload 2
      // 020: ldc2_w 4018891217947112804
      // 023: lload 5
      // 025: invokedynamic I (JJ)La/Ko; bsm=a/IF.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02a: ldc2_w 4020355508572437942
      // 02d: lload 5
      // 02f: invokedynamic U (Ljava/lang/Object;JJ)J bsm=a/IF.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 034: land
      // 035: lconst_0
      // 036: lcmp
      // 037: aload 9
      // 039: ifnull 04e
      // 03c: ifeq 051
      // 03f: goto 04d
      // 042: ldc2_w 4019225639759548074
      // 045: lload 5
      // 047: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/IF.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04c: athrow
      // 04d: bipush 1
      // 04e: goto 052
      // 051: bipush 0
      // 052: istore 10
      // 054: lload 2
      // 055: ldc2_w 4020290283639269671
      // 058: lload 5
      // 05a: invokedynamic I (JJ)La/Ko; bsm=a/IF.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05f: ldc2_w 4020355508572437942
      // 062: lload 5
      // 064: invokedynamic U (Ljava/lang/Object;JJ)J bsm=a/IF.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 069: land
      // 06a: lconst_0
      // 06b: lcmp
      // 06c: aload 9
      // 06e: ifnull 083
      // 071: ifeq 086
      // 074: goto 082
      // 077: ldc2_w 4019225639759548074
      // 07a: lload 5
      // 07c: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/IF.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 081: athrow
      // 082: bipush 1
      // 083: goto 087
      // 086: bipush 0
      // 087: istore 11
      // 089: iload 10
      // 08b: aload 9
      // 08d: ifnull 0a3
      // 090: ifne 0a6
      // 093: goto 0a1
      // 096: ldc2_w 4019225639759548074
      // 099: lload 5
      // 09b: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/IF.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a0: athrow
      // 0a1: iload 11
      // 0a3: ifeq 149
      // 0a6: aload 0
      // 0a7: iload 10
      // 0a9: ifeq 0f6
      // 0ac: goto 0ba
      // 0af: ldc2_w 4019225639759548074
      // 0b2: lload 5
      // 0b4: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/IF.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b9: athrow
      // 0ba: aload 1
      // 0bb: ldc2_w 4018891217947112804
      // 0be: lload 5
      // 0c0: invokedynamic I (JJ)La/Ko; bsm=a/IF.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c5: lload 7
      // 0c7: bipush 3
      // 0c8: anewarray 111
      // 0cb: dup_x2
      // 0cc: dup_x2
      // 0cd: pop
      // 0ce: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0d1: bipush 2
      // 0d2: swap
      // 0d3: aastore
      // 0d4: dup_x1
      // 0d5: swap
      // 0d6: bipush 1
      // 0d7: swap
      // 0d8: aastore
      // 0d9: dup_x1
      // 0da: swap
      // 0db: bipush 0
      // 0dc: swap
      // 0dd: aastore
      // 0de: ldc2_w 4018935963822572557
      // 0e1: lload 5
      // 0e3: invokedynamic x (Ljava/lang/Object;JJ)La/mj; bsm=a/IF.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e8: goto 0fa
      // 0eb: ldc2_w 4019225639759548074
      // 0ee: lload 5
      // 0f0: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/IF.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f5: athrow
      // 0f6: aload 0
      // 0f7: getfield a/IF.va La/mj;
      // 0fa: iload 11
      // 0fc: ifeq 13b
      // 0ff: aload 1
      // 100: ldc2_w 4020290283639269671
      // 103: lload 5
      // 105: invokedynamic I (JJ)La/Ko; bsm=a/IF.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10a: lload 7
      // 10c: bipush 3
      // 10d: anewarray 111
      // 110: dup_x2
      // 111: dup_x2
      // 112: pop
      // 113: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 116: bipush 2
      // 117: swap
      // 118: aastore
      // 119: dup_x1
      // 11a: swap
      // 11b: bipush 1
      // 11c: swap
      // 11d: aastore
      // 11e: dup_x1
      // 11f: swap
      // 120: bipush 0
      // 121: swap
      // 122: aastore
      // 123: ldc2_w 4018935963822572557
      // 126: lload 5
      // 128: invokedynamic x (Ljava/lang/Object;JJ)La/mj; bsm=a/IF.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12d: goto 13f
      // 130: ldc2_w 4019225639759548074
      // 133: lload 5
      // 135: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/IF.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13a: athrow
      // 13b: aload 0
      // 13c: getfield a/IF.vk La/mj;
      // 13f: ldc2_w 4019180792184365404
      // 142: lload 5
      // 144: invokedynamic U (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/IF.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 149: return
      // try (14 -> 27): 28 java/lang/IllegalArgumentException
      // try (36 -> 49): 50 java/lang/IllegalArgumentException
      // try (58 -> 62): 63 java/lang/IllegalArgumentException
      // try (68 -> 72): 73 java/lang/IllegalArgumentException
      // try (69 -> 105): 105 java/lang/IllegalArgumentException
      // try (111 -> 141): 141 java/lang/IllegalArgumentException
   }

   @Override
   protected boolean k() {
      return true;
   }

   @Override
   protected void I(float var1, float var2, float var3, float var4) {
      long var5 = bb ^ 53954638601818L;
      String[] var10000 = h<"x">(-9073627565557387344L, var5);
      float var8 = 0.0F;
      int var9 = 0;
      String[] var7 = var10000;

      float var10001;
      while (true) {
         if (var9 < h<"U">(this, -9071110804033359444L, var5)) {
            OB var10 = h<"U">(this, var9, -9073980888466094437L, var5);
            h<"U">(var10, 0.0F, var2, 0.0F, var4, -9073866889747395688L, var5);
            var20 = var8;
            var10001 = h<"U">(var10, -9074475880366446733L, var5);
            if (var7 == null) {
               break;
            }

            var8 = Math.max(var8, var10001);
            var9++;
            if (var7 != null) {
               continue;
            }
         }

         var20 = var8;
         var10001 = var1;
         break;
      }

      float var16 = Math.clamp(var20, var10001, var2);
      float var17 = 0.0F;
      int var11 = 0;

      while (true) {
         if (var11 < h<"U">(this, -9071110804033359444L, var5)) {
            OB var12 = h<"U">(this, var11, -9073980888466094437L, var5);
            h<"x">(h<"I">(-9071370436642605774L, var5), var12, var16, 0.0F, var4, -9074090455136411208L, var5);
            var21 = var17;
            if (var7 == null) {
               break;
            }

            var17 = Math.max(var17, h<"U">(var12, -9073962089637352013L, var5));
            var11++;
            if (var7 != null) {
               continue;
            }
         }

         var21 = Math.clamp(var17, var3, var4);
         break;
      }

      float var18 = var21;
      int var19 = 0;

      while (true) {
         if (var19 < h<"U">(this, -9071110804033359444L, var5)) {
            OB var13 = h<"U">(this, var19, -9073980888466094437L, var5);
            float var14 = h<"x">(h<"I">(-9071370436642605774L, var5), var13, -9074279373773401311L, var5);

            try {
               h<"x">(
                  h<"I">(-9074253885561538845L, var5),
                  var13,
                  var18,
                  var14,
                  h<"x">(h<"I">(-9071370436642605774L, var5), var13, -9074683878468648140L, var5),
                  -9074090455136411208L,
                  var5
               );
               var22 = this;
               if (var7 == null) {
                  break;
               }

               h<"U">(
                  this,
                  var13,
                  h<"U">(this.va, var16, h<"U">(var13, -9074475880366446733L, var5), -9071041890714585393L, var5),
                  h<"U">(this.vk, var18, h<"U">(var13, -9073962089637352013L, var5), -9071041890714585393L, var5),
                  -9074454105181065728L,
                  var5
               );
               var19++;
               if (var7 != null) {
                  continue;
               }
            } catch (IllegalArgumentException var15) {
               throw h<"x">(var15, -9074363500471239812L, var5);
            }
         }

         var22 = this;
         break;
      }

      h<"U">(var22, var16, var18, -9070840359681941149L, var5);
   }

   private static mj C(Object[] var0) {
      long var1 = (Long)var0[2];
      var1 = bb ^ var1;
      String[] var10000 = h<"x">(-6485196473035175844L, var1);
      mj var6 = h<"U">((MQ)var0[0], (Ko)var0[1], -6486421692681939730L, var1);
      String[] var5 = var10000;

      try {
         if (var5 == null) {
            return var6;
         }

         if (var6 == null) {
            return h<"I">(-6489579731012906555L, var1);
         }
      } catch (IllegalArgumentException var7) {
         throw h<"x">(var7, -6485911760020104048L, var1);
      }

      return var6;
   }

   static {
      c();
   }

   private static IllegalArgumentException b(IllegalArgumentException var0) {
      return var0;
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (Bb[var4] != null) {
         return var4;
      }

      Object var5 = Ab[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 1;
         case 1 -> 45;
         case 2 -> 44;
         case 3 -> 10;
         case 4 -> 58;
         case 5 -> 41;
         case 6 -> 20;
         case 7 -> 5;
         case 8 -> 61;
         case 9 -> 51;
         case 10 -> 17;
         case 11 -> 22;
         case 12 -> 39;
         case 13 -> 54;
         case 14 -> 50;
         case 15 -> 18;
         case 16 -> 24;
         case 17 -> 46;
         case 18 -> 48;
         case 19 -> 60;
         case 20 -> 43;
         case 21 -> 63;
         case 22 -> 7;
         case 23 -> 56;
         case 24 -> 31;
         case 25 -> 9;
         case 26 -> 35;
         case 27 -> 25;
         case 28 -> 16;
         case 29 -> 49;
         case 30 -> 32;
         case 31 -> 62;
         case 32 -> 37;
         case 33 -> 19;
         case 34 -> 15;
         case 35 -> 28;
         case 36 -> 33;
         case 37 -> 30;
         case 38 -> 14;
         case 39 -> 26;
         case 40 -> 13;
         case 41 -> 11;
         case 42 -> 23;
         case 43 -> 21;
         case 44 -> 52;
         case 45 -> 47;
         case 46 -> 34;
         case 47 -> 6;
         case 48 -> 4;
         case 49 -> 27;
         case 50 -> 40;
         case 51 -> 53;
         case 52 -> 8;
         case 53 -> 38;
         case 54 -> 3;
         case 55 -> 59;
         case 56 -> 29;
         case 57 -> 57;
         case 58 -> 0;
         case 59 -> 55;
         case 60 -> 36;
         case 61 -> 12;
         case 62 -> 42;
         default -> 2;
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

      Bb[var4] = new String(var13);
      return var4;
   }

   private static void c() {
      Ab[0] = "SV,z";
      Ab[1] = "EAY\u001f";
      Ab[2] = "4\u000e H";
      Ab[3] = "s'Pd";
      Ab[4] = "9.OGD\u00002!^\b#\u0000?*^G\u0006-!(LK\u000f\u0002'\nAE\u000f\u001c'&VH";
      Ab[5] = "8\u00183L";
      Ab[6] = "%g\n=\u0000MPG\u00012\u0011\u0002-_\u00125\u0018KE";
      Ab[7] = "8\bnh";
      Ab[8] = "D\u001aJs";
      Ab[9] = float.class;
      Bb[9] = "java/lang/Float";
      Ab[10] = void.class;
      Bb[10] = "java/lang/Void";
      Ab[11] = int.class;
      Bb[11] = "java/lang/Integer";
      Ab[12] = "\u0017&\t7{lb\u0006\u00028j#\u0003\b\t3nyw";
      Ab[13] = long.class;
      Bb[13] = "java/lang/Long";
      Ab[14] = "\u00033ZbD\\\b<K-%R\u00037Ow";
      Ab[15] = "B\u007f\f\r3\u0002\u00022\u00107\u0001s\u0001sVFv\u000bFv\b7v\u0017\u001d#\u0003H4C\u0007th";
      Ab[16] = "K*b\u0019g\b\tu0H]~q\u007f#LmS\u001b51\u001035H+>D6J\n\u007f$\u0013]";
      Ab[17] = " \u000br5mHbT dW?\u001aSp>o\u0016sU$b0u'\u001f+y<\u000eh\f<=WKf\u0014\"f7M R'\u0005";
      Ab[18] = "}A\u0007TP#2R\u0010\u0010;\u0000@\u000e\u001dRT; \b[\u0014QX";
      Ab[19] = "v\tQj\"44V\u0003;\u0018@LU\n9ub3\u0017^#\"\tu\b\r7sv7\\\u0017`\u00186/W\u000ea(5.\u000e\u0005Z";
      Ab[20] = "P]\u001bh\u000e\u0007\u0012\u0002I94Pj\u0003MgQ[\u0012JV<I:QQ\u001b=UB\u0018J@%4";
      Ab[21] = "\u0015-V\u007f\u0018SWr\u0004.\"//u\u0018)^\u0005T:\u000b>\u001an\u00114\u0013 A\u000e\u0017rU%\"PS2\u0006,BV\u0015t\u0003O\u001d\r\u0014(R\u007f\u001e\fM#i";
      Ab[22] = "D\u0014 R#7B@|\r@!y\u0014&Qx=\u0010\u0012r\r'";
      Ab[23] = "l|> J>.#lqpXV$<+H`?\"hw\u0017\u0003khgl\u001bx${p(p=*cns\u0010;l%k\u0010";
      Ab[24] = "6\u007f0\u0003\u000f\u0017t bR5@\f'2\b\rIe!fTR*1kiO^Q~x~\u000b5\u0014p``PU\u00126&e3\u000bVvulS\r\u00100p\u000f\rIPcyo\u000b\u000f\u0016f\u001a0P\u000eJ7*3QWA\f";
      Ab[25] = "!\u000b\u0010X1jc_\n\u000fZW\u0018V\u0017V7~g\u0014CL`";
      Ab[26] = "-}\rg2jbn\u001a#Yj\u00102\u0017a6rp4Q'3\u0011";
      Ab[27] = "+NJ\u0000;:i\u0011\u0018Q\u0001D\u0011\u001bKJd8aBH\u000en\u0007,Z\u0013Lj|cI\u0004\b\u0001";
      Ab[28] = ")In?\u0017sk\u0016<n-.\u0013\u001324Mu#\u00103mFN";
      Ab[29] = "6Cjd`\u000fyP} \u000b\u000e\u000b\fpbd\u0017k\n6$at5Nvwh\u00143\b0r\u000bJwHc{kL1\u000ef\u00185\bq]ox3N7X\f'hOk\t<$i\u0016`2";
      Ab[30] = "$a\u0007b5b`{\u00159L~\u001f'\u0011ir8ny\u0014eq\u0005";
      Ab[31] = "\u0013qh|}\u001dTt6\r\u0003e\u0013qh|}\u001dTt6";
      Ab[32] = "79[\u00035\\umAT^O\u000ed\\\r3Hq&\b\u0017d";
      Ab[33] = "-^\u0016N(\u001a+\nJ\u0011K2\u0010^\u0010Ms\u0010yXD\u0011,";
      Ab[34] = "q\u001f.+n\u00183@|zTUKJ/a1\u001a;\u0013,%;%";
      Ab[35] = ";!_\u001d7^|$\u0001lD&;!_\u001d7^|$\u0001";
      Ab[36] = "\u001aO\u00126\\=]JLG\u0001ET\u0015P*\u00047\u000e\tK?e";
      Ab[37] = "(c^\u0000*Lj7DWA\\\u00119A\u0017.Pq?\u0007Q+3/{G\u0002\"S)=\u0001\u0007A\rm}R\u000e!\u000b+;Wm";
      Ab[38] = "i(cd v+w15\u001a\nSs .u(3ufhpKm1&;y+kw`>\u001at0v<o*w1/7T";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = Ab[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(Bb[var4], false, IF.class.getClassLoader());
            Ab[var4] = var5;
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
      Object var5 = Ab[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = Bb[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = c(var12, var10, var11);
         if (var13 != null) {
            Ab[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
               if (var13 != null) {
                  Ab[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = f(985675569170389L, 0L);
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
      Object var5 = Ab[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = Bb[var4];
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
            Ab[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(985675569170389L, 0L);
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
                  Ab[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = f(985675569170389L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 234 && var8 != 251 && var8 != 'I' && var8 != 194) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)Ab[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'U') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'x') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)Ab[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 234) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 251) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'I') {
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

   private static CallSite h(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/IF" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
