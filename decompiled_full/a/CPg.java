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

public class CPg {
   private static final int R;
   private final tO x;
   private OB[] J;
   private int[] B;
   private int L;
   private static final long a = odd.bW(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final ConcurrentMap g;
   private static final Map h;
   private static final Object[] i = new Object[38];
   private static final String[] j = new String[38];

   public CPg(tO var1) {
      long var2 = a ^ 6310905455783L;
      super();
      this.J = new OB[b<"y">(1196, 6089999821938776904L ^ var2)];
      this.B = new int[b<"y">(1196, 6089999821938776904L ^ var2)];
      this.x = var1;
   }

   public int x() {
      return this.L;
   }

   public OB T(int var1) {
      long var2 = a ^ 10184567092456L;
      int var4 = c<"L">(-8665418722647388024L, var2);

      int var10000;
      label25: {
         try {
            var10000 = f;
            if (var4 == 0) {
               break label25;
            }

            if (f) {
               return this.J[var1];
            }
         } catch (Pl var6) {
            throw c<"L">(var6, -8668971582429651343L, var2);
         }

         var10000 = var1;
      }

      try {
         if (var10000 >= this.L) {
            int var10003 = this.L;
            throw new AssertionError(a<"x">(3884, 8424165407841031071L ^ var2) + var1 + a<"x">(28317, 5415901292177879599L ^ var2) + var10003);
         }
      } catch (Pl var5) {
         throw c<"L">(var5, -8668971582429651343L, var2);
      }

      return this.J[var1];
   }

   public int h(int param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/CPg.a J
      // 03: ldc2_w 45763903639709
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 2579189611002459389
      // 0b: lload 2
      // 0c: invokedynamic L (JJ)I bsm=a/CPg.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 4
      // 13: getstatic a/CPg.f Z
      // 16: iload 4
      // 18: ifeq 91
      // 1b: ifne 8b
      // 1e: goto 2b
      // 21: ldc2_w 2577326289432852996
      // 24: lload 2
      // 25: invokedynamic L (Ljava/lang/Object;JJ)La/Pl; bsm=a/CPg.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a: athrow
      // 2b: iload 1
      // 2c: iload 4
      // 2e: ifeq 91
      // 31: goto 3e
      // 34: ldc2_w 2577326289432852996
      // 37: lload 2
      // 38: invokedynamic L (Ljava/lang/Object;JJ)La/Pl; bsm=a/CPg.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d: athrow
      // 3e: aload 0
      // 3f: getfield a/CPg.L I
      // 42: if_icmplt 8b
      // 45: goto 52
      // 48: ldc2_w 2577326289432852996
      // 4b: lload 2
      // 4c: invokedynamic L (Ljava/lang/Object;JJ)La/Pl; bsm=a/CPg.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51: athrow
      // 52: new java/lang/AssertionError
      // 55: dup
      // 56: iload 1
      // 57: aload 0
      // 58: getfield a/CPg.L I
      // 5b: sipush 3884
      // 5e: ldc2_w 8424129416925755370
      // 61: lload 2
      // 62: lxor
      // 63: invokedynamic x (IJ)Ljava/lang/String; bsm=a/CPg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 68: dup_x2
      // 69: pop
      // 6a: sipush 28317
      // 6d: ldc2_w 5415865918115796570
      // 70: lload 2
      // 71: lxor
      // 72: invokedynamic x (IJ)Ljava/lang/String; bsm=a/CPg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 77: swap
      // 78: invokedynamic makeConcatWithConstants (Ljava/lang/String;ILjava/lang/String;I)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001\u0001\u0001" ]
      // 7d: invokespecial java/lang/AssertionError.<init> (Ljava/lang/Object;)V
      // 80: athrow
      // 81: ldc2_w 2577326289432852996
      // 84: lload 2
      // 85: invokedynamic L (Ljava/lang/Object;JJ)La/Pl; bsm=a/CPg.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8a: athrow
      // 8b: aload 0
      // 8c: getfield a/CPg.B [I
      // 8f: iload 1
      // 90: iaload
      // 91: ireturn
      // try (8 -> 12): 13 a/Pl
      // try (11 -> 20): 21 a/Pl
      // try (17 -> 28): 29 a/Pl
      // try (25 -> 54): 54 a/Pl
   }

   public boolean m(@Nullable OB var1) {
      long var2 = a ^ 44225499031629L;
      int var10000 = c<"L">(-7271535146721977858L, var2);
      int var5 = 0;
      int var4 = var10000;

      while (var5 < this.L) {
         try {
            if (this.J[var5] == var1) {
               return true;
            }
         } catch (Pl var6) {
            throw c<"L">(var6, -7272045399572282668L, var2);
         }

         var5++;
         if (var4 != 0) {
            break;
         }
      }

      return false;
   }

   public void S(int var1) {
      long var2 = a ^ 32717515573506L;
      long var4 = var2 ^ 107656491756240L;
      this.L = b<"y">(11339, 8290426441299303944L ^ var2);
      int var10000 = c<"L">(-5018869569346701135L, var2);
      int var7 = var1;
      int var6 = var10000;

      while (var7 >= 0) {
         OB var10001 = c<"b">(this.x, var7, -5018589392204542146L, var2);
         Object[] var10005 = new Object[]{null, null, var7};
         var10005[1] = var4;
         var10005[0] = var10001;
         c<"b">(this, var10005, -5019035772412197571L, var2);
         var7 = c<"b">(this.x, var7, -5018781642389266870L, var2);
         if (var6 != 0) {
            break;
         }
      }
   }

   public void q(OB var1) {
      long var2 = a ^ 130121298275347L;
      long var4 = var2 ^ 11476703432641L;
      int var10000 = c<"L">(-6970093868702807949L, var2);
      this.L = b<"y">(11339, 8290539181604649753L ^ var2);
      int var6 = var10000;
      OB var7 = var1;

      while (var7 != null) {
         Object[] var10005 = new Object[]{null, null, -1};
         var10005[1] = var4;
         var10005[0] = var7;
         c<"b">(this, var10005, -6968856330458980308L, var2);
         var7 = c<"b">(var7, -6970130549753534942L, var2);
         if (var6 == 0) {
            break;
         }
      }
   }

   public void x(CFw param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/CPg.a J
      // 003: ldc2_w 27807617169558
      // 006: lxor
      // 007: lstore 3
      // 008: lload 3
      // 009: dup2
      // 00a: ldc2_w 138171330552598
      // 00d: lxor
      // 00e: lstore 5
      // 010: dup2
      // 011: ldc2_w 94488760254516
      // 014: lxor
      // 015: lstore 7
      // 017: pop2
      // 018: ldc2_w -3761244302604105435
      // 01b: lload 3
      // 01c: invokedynamic L (JJ)I bsm=a/CPg.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 021: aload 1
      // 022: aload 0
      // 023: getfield a/CPg.J [La/OB;
      // 026: iload 2
      // 027: aaload
      // 028: lload 7
      // 02a: bipush 2
      // 02b: anewarray 4
      // 02e: dup_x2
      // 02f: dup_x2
      // 030: pop
      // 031: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 034: bipush 1
      // 035: swap
      // 036: aastore
      // 037: dup_x1
      // 038: swap
      // 039: bipush 0
      // 03a: swap
      // 03b: aastore
      // 03c: ldc2_w -3764726465608502336
      // 03f: lload 3
      // 040: invokedynamic b (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/CPg.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 045: istore 9
      // 047: aload 0
      // 048: getfield a/CPg.L I
      // 04b: bipush 1
      // 04c: isub
      // 04d: istore 10
      // 04f: iload 10
      // 051: iload 2
      // 052: if_icmple 0d2
      // 055: aload 1
      // 056: iload 9
      // 058: ifne 0d3
      // 05b: iload 9
      // 05d: ifne 0d3
      // 060: goto 06d
      // 063: ldc2_w -3760593307966156273
      // 066: lload 3
      // 067: invokedynamic L (Ljava/lang/Object;JJ)La/Pl; bsm=a/CPg.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06c: athrow
      // 06d: ldc2_w -3760570450901256559
      // 070: lload 3
      // 071: invokedynamic b (Ljava/lang/Object;JJ)Z bsm=a/CPg.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 076: ifne 0d2
      // 079: goto 086
      // 07c: ldc2_w -3760593307966156273
      // 07f: lload 3
      // 080: invokedynamic L (Ljava/lang/Object;JJ)La/Pl; bsm=a/CPg.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 085: athrow
      // 086: aload 0
      // 087: aload 1
      // 088: lload 5
      // 08a: iload 10
      // 08c: ldc2_w -3761436623666621919
      // 08f: lload 3
      // 090: invokedynamic R (JJ)La/tI; bsm=a/CPg.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 095: bipush 4
      // 096: anewarray 4
      // 099: dup_x1
      // 09a: swap
      // 09b: bipush 3
      // 09c: swap
      // 09d: aastore
      // 09e: dup_x1
      // 09f: swap
      // 0a0: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0a3: bipush 2
      // 0a4: swap
      // 0a5: aastore
      // 0a6: dup_x2
      // 0a7: dup_x2
      // 0a8: pop
      // 0a9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0ac: bipush 1
      // 0ad: swap
      // 0ae: aastore
      // 0af: dup_x1
      // 0b0: swap
      // 0b1: bipush 0
      // 0b2: swap
      // 0b3: aastore
      // 0b4: ldc2_w -3760853611184681734
      // 0b7: lload 3
      // 0b8: invokedynamic b (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/CPg.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bd: iload 9
      // 0bf: iinc 10 -1
      // 0c2: ifeq 04f
      // 0c5: goto 0d2
      // 0c8: ldc2_w -3760593307966156273
      // 0cb: lload 3
      // 0cc: invokedynamic L (Ljava/lang/Object;JJ)La/Pl; bsm=a/CPg.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d1: athrow
      // 0d2: aload 1
      // 0d3: ldc2_w -3760570450901256559
      // 0d6: lload 3
      // 0d7: invokedynamic b (Ljava/lang/Object;JJ)Z bsm=a/CPg.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dc: iload 9
      // 0de: ifne 137
      // 0e1: ifne 134
      // 0e4: goto 0f1
      // 0e7: ldc2_w -3760593307966156273
      // 0ea: lload 3
      // 0eb: invokedynamic L (Ljava/lang/Object;JJ)La/Pl; bsm=a/CPg.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f0: athrow
      // 0f1: aload 0
      // 0f2: aload 1
      // 0f3: lload 5
      // 0f5: iload 2
      // 0f6: ldc2_w -3764609904967212691
      // 0f9: lload 3
      // 0fa: invokedynamic R (JJ)La/tI; bsm=a/CPg.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ff: bipush 4
      // 100: anewarray 4
      // 103: dup_x1
      // 104: swap
      // 105: bipush 3
      // 106: swap
      // 107: aastore
      // 108: dup_x1
      // 109: swap
      // 10a: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 10d: bipush 2
      // 10e: swap
      // 10f: aastore
      // 110: dup_x2
      // 111: dup_x2
      // 112: pop
      // 113: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 116: bipush 1
      // 117: swap
      // 118: aastore
      // 119: dup_x1
      // 11a: swap
      // 11b: bipush 0
      // 11c: swap
      // 11d: aastore
      // 11e: ldc2_w -3760853611184681734
      // 121: lload 3
      // 122: invokedynamic b (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/CPg.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 127: goto 134
      // 12a: ldc2_w -3760593307966156273
      // 12d: lload 3
      // 12e: invokedynamic L (Ljava/lang/Object;JJ)La/Pl; bsm=a/CPg.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 133: athrow
      // 134: iload 2
      // 135: bipush 1
      // 136: iadd
      // 137: istore 10
      // 139: iload 10
      // 13b: aload 0
      // 13c: getfield a/CPg.L I
      // 13f: if_icmpge 1bf
      // 142: aload 1
      // 143: iload 9
      // 145: ifne 1c0
      // 148: iload 9
      // 14a: ifne 1c0
      // 14d: goto 15a
      // 150: ldc2_w -3760593307966156273
      // 153: lload 3
      // 154: invokedynamic L (Ljava/lang/Object;JJ)La/Pl; bsm=a/CPg.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 159: athrow
      // 15a: ldc2_w -3760570450901256559
      // 15d: lload 3
      // 15e: invokedynamic b (Ljava/lang/Object;JJ)Z bsm=a/CPg.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 163: ifne 1bf
      // 166: goto 173
      // 169: ldc2_w -3760593307966156273
      // 16c: lload 3
      // 16d: invokedynamic L (Ljava/lang/Object;JJ)La/Pl; bsm=a/CPg.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 172: athrow
      // 173: aload 0
      // 174: aload 1
      // 175: lload 5
      // 177: iload 10
      // 179: ldc2_w -3764568042893557267
      // 17c: lload 3
      // 17d: invokedynamic R (JJ)La/tI; bsm=a/CPg.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 182: bipush 4
      // 183: anewarray 4
      // 186: dup_x1
      // 187: swap
      // 188: bipush 3
      // 189: swap
      // 18a: aastore
      // 18b: dup_x1
      // 18c: swap
      // 18d: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 190: bipush 2
      // 191: swap
      // 192: aastore
      // 193: dup_x2
      // 194: dup_x2
      // 195: pop
      // 196: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 199: bipush 1
      // 19a: swap
      // 19b: aastore
      // 19c: dup_x1
      // 19d: swap
      // 19e: bipush 0
      // 19f: swap
      // 1a0: aastore
      // 1a1: ldc2_w -3760853611184681734
      // 1a4: lload 3
      // 1a5: invokedynamic b (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/CPg.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1aa: iload 9
      // 1ac: iinc 10 1
      // 1af: ifeq 139
      // 1b2: goto 1bf
      // 1b5: ldc2_w -3760593307966156273
      // 1b8: lload 3
      // 1b9: invokedynamic L (Ljava/lang/Object;JJ)La/Pl; bsm=a/CPg.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1be: athrow
      // 1bf: aload 1
      // 1c0: bipush 0
      // 1c1: anewarray 4
      // 1c4: ldc2_w -3760722930633237581
      // 1c7: lload 3
      // 1c8: invokedynamic b (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/CPg.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cd: return
      // try (49 -> 54): 55 a/Pl
      // try (52 -> 63): 64 a/Pl
      // try (59 -> 106): 107 a/Pl
      // try (112 -> 118): 119 a/Pl
      // try (117 -> 158): 159 a/Pl
      // try (171 -> 176): 177 a/Pl
      // try (174 -> 185): 186 a/Pl
      // try (181 -> 228): 229 a/Pl
   }

   private void t(Object[] var1) {
      tI var4 = (tI)var1[3];
      int var3 = (Integer)var1[2];
      CFw var2 = (CFw)var1[0];
      long var5 = (Long)var1[1];
      var5 = a ^ var5;
      int var7 = c<"L">(-2627436281543324481L, var5);
      int var10000 = var7;
      OB var8 = this.J[var3];

      label23: {
         try {
            if (var10000 == 0) {
               return;
            }

            c<"b">(var2, new Object[]{var8, var4}, -2628690584198075656L, var5);
            if (1L >= var5) {
               return;
            }

            if (!(var2 instanceof CF9)) {
               break label23;
            }
         } catch (Pl var10) {
            throw c<"L">(var10, -2628159016581905850L, var5);
         }

         CF9 var9 = (CF9)var2;
         c<"b">(
            var9,
            c<"b">(this.x, this.B[var3], c<"b">(var9, -2628001790621754775L, var5), c<"b">(var9, -2627875733235038751L, var5), -2628405922526679151L, var5),
            c<"b">(this.x, this.B[var3], c<"b">(var9, -2628001790621754775L, var5), c<"b">(var9, -2627875733235038751L, var5), -2627649342508434100L, var5),
            -2628834868053951808L,
            var5
         );
      }

      c<"b">(var8, var2, -2628582826052064163L, var5);
   }

   private void V(Object[] param1) {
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
      // 04: checkcast a/OB
      // 07: astore 5
      // 09: dup
      // 0a: bipush 2
      // 0b: aaload
      // 0c: checkcast java/lang/Integer
      // 0f: invokevirtual java/lang/Integer.intValue ()I
      // 12: istore 4
      // 14: dup
      // 15: bipush 1
      // 16: aaload
      // 17: checkcast java/lang/Long
      // 1a: invokevirtual java/lang/Long.longValue ()J
      // 1d: lstore 2
      // 1e: pop
      // 1f: getstatic a/CPg.a J
      // 22: lload 2
      // 23: lxor
      // 24: lstore 2
      // 25: ldc2_w 2583764740211930349
      // 28: lload 2
      // 29: invokedynamic L (JJ)I bsm=a/CPg.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e: istore 6
      // 30: aload 0
      // 31: iload 6
      // 33: ifeq 97
      // 36: getfield a/CPg.L I
      // 39: aload 0
      // 3a: getfield a/CPg.J [La/OB;
      // 3d: arraylength
      // 3e: if_icmpne 80
      // 41: goto 4e
      // 44: ldc2_w 2581969430406019604
      // 47: lload 2
      // 48: invokedynamic L (Ljava/lang/Object;JJ)La/Pl; bsm=a/CPg.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d: athrow
      // 4e: aload 0
      // 4f: aload 0
      // 50: getfield a/CPg.J [La/OB;
      // 53: bipush 2
      // 54: aload 0
      // 55: getfield a/CPg.L I
      // 58: imul
      // 59: invokestatic java/util/Arrays.copyOf ([Ljava/lang/Object;I)[Ljava/lang/Object;
      // 5c: checkcast [La/OB;
      // 5f: putfield a/CPg.J [La/OB;
      // 62: aload 0
      // 63: aload 0
      // 64: getfield a/CPg.B [I
      // 67: bipush 2
      // 68: aload 0
      // 69: getfield a/CPg.L I
      // 6c: imul
      // 6d: invokestatic java/util/Arrays.copyOf ([II)[I
      // 70: putfield a/CPg.B [I
      // 73: goto 80
      // 76: ldc2_w 2581969430406019604
      // 79: lload 2
      // 7a: invokedynamic L (Ljava/lang/Object;JJ)La/Pl; bsm=a/CPg.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7f: athrow
      // 80: aload 0
      // 81: getfield a/CPg.J [La/OB;
      // 84: aload 0
      // 85: getfield a/CPg.L I
      // 88: aload 5
      // 8a: aastore
      // 8b: aload 0
      // 8c: getfield a/CPg.B [I
      // 8f: aload 0
      // 90: getfield a/CPg.L I
      // 93: iload 4
      // 95: iastore
      // 96: aload 0
      // 97: dup
      // 98: getfield a/CPg.L I
      // 9b: bipush 1
      // 9c: iadd
      // 9d: putfield a/CPg.L I
      // a0: return
      // try (27 -> 35): 36 a/Pl
      // try (30 -> 59): 60 a/Pl
   }

   static {
      a();
      long var11 = a ^ 122535222379845L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[2];
      int var18 = 0;
      String var17 = "b\fqHÖ8O\u0095ý\u0004\"´\u0091\u009e\u0097Þ(ã\u0011Ç`¯ \u0093kú\u001d\u0086õ{ÅÀÂ\u0087\u0003.g£\u009d[~i{fÄ¯Ó\u000f°\b\fv¶$V]·";
      int var19 = "b\fqHÖ8O\u0095ý\u0004\"´\u0091\u009e\u0097Þ(ã\u0011Ç`¯ \u0093kú\u001d\u0086õ{ÅÀÂ\u0087\u0003.g£\u009d[~i{fÄ¯Ó\u000f°\b\fv¶$V]·".length();
      char var16 = 16;
      int var15 = -1;

      while (true) {
         byte[] var21 = var13.doFinal(var17.substring(++var15, var15 + var16).getBytes("ISO-8859-1"));
         String var29 = a(var21).intern();
         int var10001 = -1;
         var20[var18++] = var29;
         if ((var15 += var16) >= var19) {
            b = var20;
            c = new ConcurrentHashMap();
            h = new HashMap(13);
            Cipher var0;
            var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
            var10002 = SecretKeyFactory.getInstance("DES");
            var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

            for (int var1 = 1; var1 < 8; var1++) {
               var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
            }

            var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
            long[] var6 = new long[3];
            int var3 = 0;
            String var4 = "÷'¦ÞY{]j\b\u0017ß\u0006/\u0083Xþ|å\u0011!¥\u000e\u009eZ";
            int var5 = "÷'¦ÞY{]j\b\u0017ß\u0006/\u0083Xþ|å\u0011!¥\u000e\u009eZ".length();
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
               byte var33 = -1;
               var6[var10001] = var10004;
            } while (var2 < var5);

            e = var6;
            g = new ConcurrentHashMap();
            R = b<"y">(21579, var11 ^ 4312419352391199310L);

            label33: {
               try {
                  if (!CPg.class.desiredAssertionStatus()) {
                     var25 = true;
                     break label33;
                  }
               } catch (Pl var22) {
                  throw a(var22);
               }

               var25 = false;
            }

            f = var25;
            return;
         }

         var16 = var17.charAt(var15);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 6916;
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
         throw new RuntimeException("a/CPg", var11);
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
         throw new RuntimeException("a/CPg" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 2078;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = g.get(var14);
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
      Object[] var9 = (Object[])h.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            h.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/CPg", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = g.putIfAbsent(var14, var17);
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
         throw new RuntimeException("a/CPg" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (j[var4] != null) {
         return var4;
      }

      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 14;
         case 1 -> 30;
         case 2 -> 4;
         case 3 -> 21;
         case 4 -> 39;
         case 5 -> 44;
         case 6 -> 41;
         case 7 -> 43;
         case 8 -> 24;
         case 9 -> 46;
         case 10 -> 50;
         case 11 -> 38;
         case 12 -> 42;
         case 13 -> 20;
         case 14 -> 29;
         case 15 -> 16;
         case 16 -> 22;
         case 17 -> 52;
         case 18 -> 36;
         case 19 -> 18;
         case 20 -> 35;
         case 21 -> 34;
         case 22 -> 19;
         case 23 -> 13;
         case 24 -> 12;
         case 25 -> 49;
         case 26 -> 25;
         case 27 -> 3;
         case 28 -> 51;
         case 29 -> 62;
         case 30 -> 2;
         case 31 -> 37;
         case 32 -> 26;
         case 33 -> 53;
         case 34 -> 23;
         case 35 -> 7;
         case 36 -> 32;
         case 37 -> 9;
         case 38 -> 8;
         case 39 -> 17;
         case 40 -> 6;
         case 41 -> 60;
         case 42 -> 63;
         case 43 -> 56;
         case 44 -> 55;
         case 45 -> 54;
         case 46 -> 27;
         case 47 -> 33;
         case 48 -> 40;
         case 49 -> 59;
         case 50 -> 58;
         case 51 -> 1;
         case 52 -> 45;
         case 53 -> 47;
         case 54 -> 15;
         case 55 -> 61;
         case 56 -> 28;
         case 57 -> 5;
         case 58 -> 0;
         case 59 -> 57;
         case 60 -> 10;
         case 61 -> 48;
         case 62 -> 31;
         default -> 11;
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

      j[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      i[0] = "c\u0003(|j";
      i[1] = "mH^9^:\u0018hU6Ouyf^=K/\r";
      i[2] = void.class;
      j[2] = "java/lang/Void";
      i[3] = "fR\u001c/W";
      i[4] = int.class;
      j[4] = "java/lang/Integer";
      i[5] = "#^\u0015:";
      i[6] = "\u00118h3";
      i[7] = "\u001c(&\n";
      i[8] = "%:\u000b=8nP\u001a\u00002)!1\u0014\u000b9-{E";
      i[9] = boolean.class;
      j[9] = "java/lang/Boolean";
      i[10] = "\u0013\\cHKAf|hGZ\u000e\u0007rcL^Ts";
      i[11] = "+u]\u000bH\u0005^UV\u0004YJ?[]\u000f]\u0010K";
      i[12] = "M@O ";
      i[13] = "\f\b r{";
      i[14] = float.class;
      j[14] = "java/lang/Float";
      i[15] = "N\u0001WsY/;!\\|H`Z/WwL:.";
      i[16] = "m1Dfm~f>U)\fpm5Qs";
      i[17] = "j2ZOVy`+\\Ej'Pn_FV(ao\u001bU\u000fA";
      i[18] = "f\u000f^{T\u0015k\u0011Za&\u0016VV\u001fy\u001a\u001cgW[jCul\u0013\u00127ODmW\u0001n&";
      i[19] = "3g\u0005ZYM`g\u000bI5Z\u0002h\u0014VEX=2\bDH33(\u0017T^\fi4\u0005Y5\n}:ZCP_gfU$";
      i[20] = "*\u0004'Z\u000b9}AcXi,\u0011Dz^\u0012{)NcX\u0018G(\u0001\u007f\u001b\u000e\"}\u001b#\u0014i";
      i[21] = "\u0007'\u0013+\u0005w\r>\u0015!9\u0006=(\u0004/A7Y;\u00195TO\u0004>\no^*Q$V`9";
      i[22] = "\t1|^u:\b8!N\u0011\u000b4<*Dm\"H=#\u0019}";
      i[23] = "\t2>\r1&N<=m\tI\\.&\u0015/-O3<\u0000WpJ f\n2%P|im";
      i[24] = "\u001fkL\"(F\u0015rJ(\u0014\u0005%d[&l\u0006AwF<y~\u001crUfs\u001bIh\ti\u0014";
      i[25] = "\u0007$!=&m\n:%'TB7}`?hd\u0006|$,1\r\u00066m=?2\\*\u007f0T<F5o&kfZ'bMe|E7tr?`W:\u001f";
      i[26] = "oT_XwK(Z\\8x$oCQJtJb\u001a\u0006T\u0011\u00185LJ]\u007f\u0015l\u001bT8";
      i[27] = "\u001d\u0016\u000eX~\u0018\u0017\u000f\bRBr'N\bFy\u001a\u001d\u0000\u0014^x ";
      i[28] = "\u00179\u0007i84D9\tzT\u0012&6\u0016e$!\u0019l\nw)J";
      i[29] = "B\u0013w#2)O\rs9@\u0004rJ6!| CKr2%II\nr-\"7\u001eO6/@";
      i[30] = "B9u\u000eQ,\u00119{\u001d=-s6d\u0002M9Llx\u0010@R";
      i[31] = "0],WjNwS/7p!eA4OtEv\\.Z\f\u0018sOtPiMi\u0013{7";
      i[32] = "\u0003\u0017j(ro\t\u000el\"N\n9\u0018},6/]\u000b`6#W\u0000\u000esl)2U\u0014/cN";
      i[33] = "=Z`|.e<S=lJw\u0000W6f6}|V?;&";
      i[34] = "z{eBbj{r8R\u0006zGv3Xzr;w:\u0005j";
      i[35] = "\"5\u001b\u000fZw/+\u001f\u0015(}\u0012lZ\r\u0014~#m\u001e\u001eM\u0017#'W\u000fC(y;E\u0002(&c$U\u0014\u0017|\u007f6X\u007f\u0019f`&N@Czr+%";
      i[36] = "V [[7$\\9]Q\u000b~l|^R7u]}\u001aAn\u001c";
      i[37] = "Q\u0019eL6.\u0006\\!NT\tjX$\t*2\u0014\u000faM(P";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = i[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(j[var4], false, CPg.class.getClassLoader());
            i[var4] = var5;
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
      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = j[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            i[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  i[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(1192686787094946L, 0L);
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
      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = j[var4];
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
            i[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(1192686787094946L, 0L);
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
                  i[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(1192686787094946L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'Q' && var8 != 'Y' && var8 != 'R' && var8 != 242) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)i[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'b') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'L') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)i[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'Q') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'Y') {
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
         throw new RuntimeException("a/CPg" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
