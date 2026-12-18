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

public class VR extends Vw {
   private final Uj B;
   private final Runnable O;
   private final long r;
   private static final long a = odd.HY(MethodHandles.lookup().lookupClass());
   private static final Object[] c = new Object[29];
   private static final String[] d = new String[29];

   VR(long var1, yT var3, Uj var4, Runnable var5, HQ[] var6, long var7) {
      var1 = a ^ var1;
      long var9 = var1 ^ 76505250337330L;
      long var11 = var1 ^ 133938046529016L;
      long var13 = var1 ^ 25511167855107L;
      super(var3, var9, var6);
      this.B = var4;
      this.O = var5;
      this.r = var7;
      a<"i">(this, new Object[]{var11}, -8726738766568933826L, var1);
      a<"i">(this, new Object[]{var13}, -8726132098459229189L, var1);
   }

   public void k() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/VR.a J
      // 03: ldc2_w 52041679943759
      // 06: lxor
      // 07: lstore 1
      // 08: lload 1
      // 09: dup2
      // 0a: ldc2_w 129728298258453
      // 0d: lxor
      // 0e: lstore 3
      // 0f: dup2
      // 10: ldc2_w 36390831759844
      // 13: lxor
      // 14: lstore 5
      // 16: pop2
      // 17: ldc2_w 686005194816341685
      // 1a: lload 1
      // 1b: invokedynamic ü (JJ)Z bsm=a/VR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20: istore 7
      // 22: aload 0
      // 23: iload 7
      // 25: ifeq 8a
      // 28: ldc2_w 686466735420952931
      // 2b: lload 1
      // 2c: invokedynamic ô (Ljava/lang/Object;JJ)La/yT; bsm=a/VR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31: lload 5
      // 33: bipush 1
      // 34: anewarray 36
      // 37: dup_x2
      // 38: dup_x2
      // 39: pop
      // 3a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3d: bipush 0
      // 3e: swap
      // 3f: aastore
      // 40: ldc2_w 686680373234997257
      // 43: lload 1
      // 44: invokedynamic i (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/VR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49: aload 0
      // 4a: bipush 0
      // 4b: anewarray 36
      // 4e: ldc2_w 686780029473376398
      // 51: lload 1
      // 52: invokedynamic i (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/VR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57: ifeq 72
      // 5a: goto 67
      // 5d: ldc2_w 686354744304723234
      // 60: lload 1
      // 61: invokedynamic ü (Ljava/lang/Object;JJ)La/Pl; bsm=a/VR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 66: athrow
      // 67: return
      // 68: ldc2_w 686354744304723234
      // 6b: lload 1
      // 6c: invokedynamic ü (Ljava/lang/Object;JJ)La/Pl; bsm=a/VR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 71: athrow
      // 72: aload 0
      // 73: getfield a/VR.B La/Uj;
      // 76: aload 0
      // 77: bipush 1
      // 78: anewarray 36
      // 7b: dup_x1
      // 7c: swap
      // 7d: bipush 0
      // 7e: swap
      // 7f: aastore
      // 80: ldc2_w 686302962235497683
      // 83: lload 1
      // 84: invokedynamic i (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/VR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 89: aload 0
      // 8a: lload 3
      // 8b: bipush 1
      // 8c: anewarray 36
      // 8f: dup_x2
      // 90: dup_x2
      // 91: pop
      // 92: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 95: bipush 0
      // 96: swap
      // 97: aastore
      // 98: ldc2_w 686124005927700150
      // 9b: lload 1
      // 9c: invokedynamic i (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/VR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a1: return
      // try (18 -> 44): 45 a/Pl
      // try (21 -> 50): 50 a/Pl
   }

   public boolean t() {
      long var1 = a ^ 81466520844699L;
      return a<"i">(this, new Object[0], -8623395413891331750L, var1);
   }

   long o(Object[] var1) {
      return this.r;
   }

   void I(Object[] param1) {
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
      // 0c: getstatic a/VR.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: lload 2
      // 13: dup2
      // 14: ldc2_w 132972189329927
      // 17: lxor
      // 18: lstore 4
      // 1a: dup2
      // 1b: ldc2_w 51682530140808
      // 1e: lxor
      // 1f: lstore 6
      // 21: pop2
      // 22: ldc2_w 5302271304381204133
      // 25: lload 2
      // 26: invokedynamic ü (JJ)Z bsm=a/VR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b: istore 8
      // 2d: aload 0
      // 2e: iload 8
      // 30: ifeq 5c
      // 33: bipush 0
      // 34: anewarray 36
      // 37: ldc2_w 5302904396528322718
      // 3a: lload 2
      // 3b: invokedynamic i (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/VR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40: ifeq 5b
      // 43: goto 50
      // 46: ldc2_w 5302480308947756338
      // 49: lload 2
      // 4a: invokedynamic ü (Ljava/lang/Object;JJ)La/Pl; bsm=a/VR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f: athrow
      // 50: return
      // 51: ldc2_w 5302480308947756338
      // 54: lload 2
      // 55: invokedynamic ü (Ljava/lang/Object;JJ)La/Pl; bsm=a/VR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a: athrow
      // 5b: aload 0
      // 5c: lload 4
      // 5e: bipush 1
      // 5f: anewarray 36
      // 62: dup_x2
      // 63: dup_x2
      // 64: pop
      // 65: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 68: bipush 0
      // 69: swap
      // 6a: aastore
      // 6b: ldc2_w 5302317215311207703
      // 6e: lload 2
      // 6f: invokedynamic i (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/VR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 74: istore 9
      // 76: lload 2
      // 77: lconst_1
      // 78: lcmp
      // 79: iflt 9a
      // 7c: aload 0
      // 7d: iload 8
      // 7f: ifeq ba
      // 82: lload 6
      // 84: bipush 1
      // 85: anewarray 36
      // 88: dup_x2
      // 89: dup_x2
      // 8a: pop
      // 8b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 8e: bipush 0
      // 8f: swap
      // 90: aastore
      // 91: ldc2_w 5301919296311654734
      // 94: lload 2
      // 95: invokedynamic i (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/VR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9a: iload 9
      // 9c: ifeq c2
      // 9f: goto ac
      // a2: ldc2_w 5302480308947756338
      // a5: lload 2
      // a6: invokedynamic ü (Ljava/lang/Object;JJ)La/Pl; bsm=a/VR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ab: athrow
      // ac: aload 0
      // ad: goto ba
      // b0: ldc2_w 5302480308947756338
      // b3: lload 2
      // b4: invokedynamic ü (Ljava/lang/Object;JJ)La/Pl; bsm=a/VR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b9: athrow
      // ba: getfield a/VR.O Ljava/lang/Runnable;
      // bd: invokeinterface java/lang/Runnable.run ()V 1
      // c2: return
      // try (26 -> 35): 36 a/Pl
      // try (29 -> 41): 41 a/Pl
      // try (64 -> 82): 83 a/Pl
      // try (67 -> 88): 89 a/Pl
   }

   @Override
   void g(Object[] param1) {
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
      // 00b: dup
      // 00c: bipush 1
      // 00d: aaload
      // 00e: checkcast java/lang/Long
      // 011: invokevirtual java/lang/Long.longValue ()J
      // 014: lstore 4
      // 016: pop
      // 017: lload 4
      // 019: dup2
      // 01a: ldc2_w 31081178951930
      // 01d: lxor
      // 01e: dup2
      // 01f: bipush 32
      // 021: lushr
      // 022: l2i
      // 023: istore 6
      // 025: dup2
      // 026: bipush 32
      // 028: lshl
      // 029: bipush 48
      // 02b: lushr
      // 02c: l2i
      // 02d: istore 7
      // 02f: dup2
      // 030: bipush 48
      // 032: lshl
      // 033: bipush 48
      // 035: lushr
      // 036: l2i
      // 037: istore 8
      // 039: pop2
      // 03a: dup2
      // 03b: ldc2_w 65815016901477
      // 03e: lxor
      // 03f: lstore 9
      // 041: pop2
      // 042: ldc2_w 9134733938676447081
      // 045: lload 4
      // 047: invokedynamic ü (JJ)Z bsm=a/VR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04c: istore 11
      // 04e: aload 0
      // 04f: iload 11
      // 051: ifne 082
      // 054: bipush 0
      // 055: anewarray 36
      // 058: ldc2_w 9134903199747129292
      // 05b: lload 4
      // 05d: invokedynamic i (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/VR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 062: ifne 10d
      // 065: goto 073
      // 068: ldc2_w 9134479558781276768
      // 06b: lload 4
      // 06d: invokedynamic ü (Ljava/lang/Object;JJ)La/Pl; bsm=a/VR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 072: athrow
      // 073: aload 0
      // 074: goto 082
      // 077: ldc2_w 9134479558781276768
      // 07a: lload 4
      // 07c: invokedynamic ü (Ljava/lang/Object;JJ)La/Pl; bsm=a/VR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 081: athrow
      // 082: iload 11
      // 084: lload 4
      // 086: lconst_0
      // 087: lcmp
      // 088: iflt 090
      // 08b: ifne 0e4
      // 08e: iload 6
      // 090: lload 2
      // 091: iload 7
      // 093: iload 8
      // 095: bipush 4
      // 096: anewarray 36
      // 099: dup_x1
      // 09a: swap
      // 09b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 09e: bipush 3
      // 09f: swap
      // 0a0: aastore
      // 0a1: dup_x1
      // 0a2: swap
      // 0a3: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0a6: bipush 2
      // 0a7: swap
      // 0a8: aastore
      // 0a9: dup_x2
      // 0aa: dup_x2
      // 0ab: pop
      // 0ac: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0af: bipush 1
      // 0b0: swap
      // 0b1: aastore
      // 0b2: dup_x1
      // 0b3: swap
      // 0b4: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0b7: bipush 0
      // 0b8: swap
      // 0b9: aastore
      // 0ba: ldc2_w 9135293858066689021
      // 0bd: lload 4
      // 0bf: invokedynamic i (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/VR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c4: ifeq 10d
      // 0c7: goto 0d5
      // 0ca: ldc2_w 9134479558781276768
      // 0cd: lload 4
      // 0cf: invokedynamic ü (Ljava/lang/Object;JJ)La/Pl; bsm=a/VR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d4: athrow
      // 0d5: aload 0
      // 0d6: goto 0e4
      // 0d9: ldc2_w 9134479558781276768
      // 0dc: lload 4
      // 0de: invokedynamic ü (Ljava/lang/Object;JJ)La/Pl; bsm=a/VR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e3: athrow
      // 0e4: ldc2_w 9134581079036208673
      // 0e7: lload 4
      // 0e9: invokedynamic ô (Ljava/lang/Object;JJ)La/yT; bsm=a/VR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ee: lload 9
      // 0f0: aload 0
      // 0f1: bipush 2
      // 0f2: anewarray 36
      // 0f5: dup_x1
      // 0f6: swap
      // 0f7: bipush 1
      // 0f8: swap
      // 0f9: aastore
      // 0fa: dup_x2
      // 0fb: dup_x2
      // 0fc: pop
      // 0fd: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 100: bipush 0
      // 101: swap
      // 102: aastore
      // 103: ldc2_w 9134785440986491532
      // 106: lload 4
      // 108: invokedynamic i (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/VR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10d: return
      // try (47 -> 56): 57 a/Pl
      // try (50 -> 62): 63 a/Pl
      // try (67 -> 108): 109 a/Pl
      // try (73 -> 114): 115 a/Pl
   }

   static {
      b();
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int e(long var0, long var2) {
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
         case 0 -> 63;
         case 1 -> 43;
         case 2 -> 9;
         case 3 -> 6;
         case 4 -> 27;
         case 5 -> 20;
         case 6 -> 62;
         case 7 -> 13;
         case 8 -> 10;
         case 9 -> 15;
         case 10 -> 22;
         case 11 -> 24;
         case 12 -> 50;
         case 13 -> 55;
         case 14 -> 7;
         case 15 -> 0;
         case 16 -> 21;
         case 17 -> 18;
         case 18 -> 8;
         case 19 -> 48;
         case 20 -> 3;
         case 21 -> 33;
         case 22 -> 11;
         case 23 -> 35;
         case 24 -> 30;
         case 25 -> 25;
         case 26 -> 45;
         case 27 -> 56;
         case 28 -> 16;
         case 29 -> 5;
         case 30 -> 23;
         case 31 -> 29;
         case 32 -> 1;
         case 33 -> 47;
         case 34 -> 19;
         case 35 -> 2;
         case 36 -> 28;
         case 37 -> 40;
         case 38 -> 14;
         case 39 -> 52;
         case 40 -> 41;
         case 41 -> 58;
         case 42 -> 32;
         case 43 -> 57;
         case 44 -> 42;
         case 45 -> 37;
         case 46 -> 34;
         case 47 -> 4;
         case 48 -> 60;
         case 49 -> 54;
         case 50 -> 46;
         case 51 -> 61;
         case 52 -> 53;
         case 53 -> 17;
         case 54 -> 38;
         case 55 -> 59;
         case 56 -> 12;
         case 57 -> 44;
         case 58 -> 51;
         case 59 -> 36;
         case 60 -> 31;
         case 61 -> 49;
         case 62 -> 39;
         default -> 26;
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

   private static void b() {
      c[0] = "3iN\n";
      c[1] = "AA'^JT4a,Q[\u001bUo'Z_A!";
      c[2] = boolean.class;
      d[2] = "java/lang/Boolean";
      c[3] = "ll7M";
      c[4] = "s9rEV%\u0006\u0019yJGjg\u0017rAC0\u0013";
      c[5] = void.class;
      d[5] = "java/lang/Void";
      c[6] = "qT1E";
      c[7] = "d \u000f\u0010";
      c[8] = "\u0014\u0016zb\u0000ia6qm\u0011&\u00008zf\u0015|t";
      c[9] = "Si\u0002yRg&I\tvC(GG\u0002}Gr3";
      c[10] = "\u0018SI/\u0012FmsB \u0003\t\f}I+\u0007Sx";
      c[11] = "<&\u00033XII\u0006\b<I\u0006(\b\u00037M\\\\";
      c[12] = "@w\u001b5S\u00115W\u0010:B^TY\u001b1F\u0004 ";
      c[13] = ":]^\u0002K<O}U\rZs.s^\u0006^)Z";
      c[14] = "\u00037N!n&v\u0017E.\u007fi\u0017\u0019N%{3c";
      c[15] = "\\ecwrFWjr8\u0013H\\avb";
      c[16] = "X'1\rNy\u0007a9\u0003wze$)]\u0013b\u0004sgQ\u000e\u001c";
      c[17] = "f'\u00049O28b\u001em(\u000e\\uC1K?:g\u001di\u0014M`$\r<C#1r\u00117(";
      c[18] = "[Zr,\u000flR\u000f&K\t\u0001^\u0000u(\u0004gL^-wv8HPr5\u0017o\u0006\\oK";
      c[19] = "[\u0007\u00123\u0002#\u0005B\bge\raUU;\u0006.\u0007G\u000bcY\\]\u0004\u001b6\u000e2\fR\u0007=e";
      c[20] = "~\u001c\u0013H(DwIG/8).\u0000MR.Jl\u0018GIQ\u0015jB\nP2WrH\u0011/";
      c[21] = "zsKwCu%5CyzSG \u0012*\u0019b!2LrF\u0010{q\\'\u0011~*'@,z";
      c[22] = "D.d{A:M{0\u001cWW\u0012qyw_(L4c#";
      c[23] = " 3\"\u0006Hb)fvaX\u000f%i%\u0002Ci77}]13t'(\n_b\";#a";
      c[24] = "\u000f<>\u0011\u001d\u001b\u0006ijv\nv\nf9\u0015\u0016\u0010\u00188aJdO\u001c6>\b\u0005\u0018R:#v";
      c[25] = "\u000eCfT0tQ\u0005nZ\t|3@~\u0004moR\u00170\bp\u0011";
      c[26] = "\u0000e=z|\r\t0i\u001db`\u0005?:~w\u0006\u0017ab!\u0005Y\u0013o=cd\u000e]c \u001d";
      c[27] = "T\u001eeD\u0001b]K1#)\u000fQDb@\niC\u001a:\u001fx3\u0000\noH\u0016bV\u0016d#";
      c[28] = "9M*Y\u001080\u0018~>\u0004U<\u0017-]\u001b3.Iu\u0002iimY U\u00078;E+>";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = c[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(d[var4], false, VR.class.getClassLoader());
            c[var4] = var5;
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
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = d[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = c(var12, var10, var11);
         if (var13 != null) {
            c[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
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
            var12 = f(1098493857924182L, 0L);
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
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = d[var4];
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
            c[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(1098493857924182L, 0L);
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
            var23 = f(1098493857924182L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 244 && var8 != 196 && var8 != 'H' && var8 != 'o') {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)c[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'i') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 252) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)c[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 244) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 196) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'H') {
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

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/VR" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
