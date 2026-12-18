package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentMap;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import native.Loader;

public class nw {
   private long[] q;
   private int[] B;
   private long[] M;
   private int c;
   private int b;
   private static long a;
   private static String[] d;
   private static ConcurrentMap e;
   private static Map f;
   private static long[] g;
   private static ConcurrentMap h;
   private static Map i;
   private static Object[] j;
   private static String[] k;

   public nw() {
      long var1 = a ^ 24078030013336L;
      super();
      this.q = new long[b<"i">(1935, 4911583052070075324L ^ var1)];
      this.B = new int[b<"i">(1935, 4911583052070075324L ^ var1)];
      this.M = new long[b<"i">(2984, 8065064782798763928L ^ var1)];
      this.c = b<"i">(18412, 2990535317339012061L ^ var1);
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
      // 004: checkcast java/lang/Integer
      // 007: invokevirtual java/lang/Integer.intValue ()I
      // 00a: istore 4
      // 00c: dup
      // 00d: bipush 3
      // 00e: aaload
      // 00f: checkcast java/lang/Long
      // 012: invokevirtual java/lang/Long.longValue ()J
      // 015: lstore 5
      // 017: pop
      // 018: getstatic a/nw.a J
      // 01b: lload 5
      // 01d: lxor
      // 01e: lstore 5
      // 020: lload 5
      // 022: dup2
      // 023: ldc2_w 1315665124183
      // 026: lxor
      // 027: lstore 7
      // 029: dup2
      // 02a: ldc2_w 123412885412245
      // 02d: lxor
      // 02e: dup2
      // 02f: bipush 48
      // 031: lushr
      // 032: l2i
      // 033: istore 9
      // 035: dup2
      // 036: bipush 16
      // 038: lshl
      // 039: bipush 32
      // 03b: lushr
      // 03c: l2i
      // 03d: istore 10
      // 03f: dup2
      // 040: bipush 48
      // 042: lshl
      // 043: bipush 48
      // 045: lushr
      // 046: l2i
      // 047: istore 11
      // 049: pop2
      // 04a: pop2
      // 04b: ldc2_w 6069825883060836498
      // 04e: lload 5
      // 050: invokedynamic l (JJ)[I bsm=a/nw.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 055: astore 12
      // 057: aload 12
      // 059: iload 4
      // 05b: aload 1
      // 05c: bipush 1
      // 05d: aaload
      // 05e: checkcast java/lang/Integer
      // 061: invokevirtual java/lang/Integer.intValue ()I
      // 064: aload 1
      // 065: bipush 2
      // 066: aaload
      // 067: checkcast java/lang/Integer
      // 06a: invokevirtual java/lang/Integer.intValue ()I
      // 06d: ldc2_w 6069472485046699830
      // 070: lload 5
      // 072: invokedynamic l (IIIJJ)J bsm=a/nw.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 077: lstore 13
      // 079: ifnull 108
      // 07c: aload 0
      // 07d: lload 5
      // 07f: lconst_1
      // 080: lcmp
      // 081: iflt 0c3
      // 084: getfield a/nw.b I
      // 087: bipush 1
      // 088: iadd
      // 089: bipush 2
      // 08a: imul
      // 08b: aload 0
      // 08c: getfield a/nw.q [J
      // 08f: arraylength
      // 090: if_icmple 0c2
      // 093: goto 0a1
      // 096: ldc2_w 6069758466910327299
      // 099: lload 5
      // 09b: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/nw.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a0: athrow
      // 0a1: aload 0
      // 0a2: lload 7
      // 0a4: bipush 1
      // 0a5: anewarray 4
      // 0a8: dup_x2
      // 0a9: dup_x2
      // 0aa: pop
      // 0ab: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0ae: bipush 0
      // 0af: swap
      // 0b0: aastore
      // 0b1: invokevirtual a/nw.z ([Ljava/lang/Object;)V
      // 0b4: goto 0c2
      // 0b7: ldc2_w 6069758466910327299
      // 0ba: lload 5
      // 0bc: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/nw.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c1: athrow
      // 0c2: aload 0
      // 0c3: aload 12
      // 0c5: ifnull 13d
      // 0c8: lload 13
      // 0ca: iload 9
      // 0cc: i2c
      // 0cd: iload 10
      // 0cf: iload 11
      // 0d1: i2c
      // 0d2: bipush 4
      // 0d3: anewarray 4
      // 0d6: dup_x1
      // 0d7: swap
      // 0d8: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0db: bipush 3
      // 0dc: swap
      // 0dd: aastore
      // 0de: dup_x1
      // 0df: swap
      // 0e0: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0e3: bipush 2
      // 0e4: swap
      // 0e5: aastore
      // 0e6: dup_x1
      // 0e7: swap
      // 0e8: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0eb: bipush 1
      // 0ec: swap
      // 0ed: aastore
      // 0ee: dup_x2
      // 0ef: dup_x2
      // 0f0: pop
      // 0f1: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0f4: bipush 0
      // 0f5: swap
      // 0f6: aastore
      // 0f7: invokevirtual a/nw.l ([Ljava/lang/Object;)V
      // 0fa: goto 108
      // 0fd: ldc2_w 6069758466910327299
      // 100: lload 5
      // 102: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/nw.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 107: athrow
      // 108: aload 0
      // 109: ldc2_w -3212191613246315631
      // 10c: lload 5
      // 10e: lcmp
      // 10f: ifgt 11e
      // 112: getfield a/nw.b I
      // 115: aload 0
      // 116: getfield a/nw.M [J
      // 119: arraylength
      // 11a: if_icmpne 13c
      // 11d: aload 0
      // 11e: aload 0
      // 11f: getfield a/nw.M [J
      // 122: aload 0
      // 123: getfield a/nw.b I
      // 126: bipush 2
      // 127: imul
      // 128: invokestatic java/util/Arrays.copyOf ([JI)[J
      // 12b: putfield a/nw.M [J
      // 12e: goto 13c
      // 131: ldc2_w 6069758466910327299
      // 134: lload 5
      // 136: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/nw.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13b: athrow
      // 13c: aload 0
      // 13d: getfield a/nw.M [J
      // 140: aload 0
      // 141: dup
      // 142: getfield a/nw.b I
      // 145: dup_x1
      // 146: bipush 1
      // 147: iadd
      // 148: putfield a/nw.b I
      // 14b: lload 13
      // 14d: lastore
      // 14e: return
      // try (67 -> 82): 83 a/Pl
      // try (68 -> 99): 100 a/Pl
      // try (104 -> 141): 142 a/Pl
      // try (146 -> 165): 166 a/Pl
   }

   boolean x(Object[] param1) {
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
      // 04: checkcast java/lang/Integer
      // 07: invokevirtual java/lang/Integer.intValue ()I
      // 0a: istore 4
      // 0c: dup
      // 0d: bipush 3
      // 0e: aaload
      // 0f: checkcast java/lang/Long
      // 12: invokevirtual java/lang/Long.longValue ()J
      // 15: lstore 5
      // 17: pop
      // 18: getstatic a/nw.a J
      // 1b: lload 5
      // 1d: lxor
      // 1e: lstore 5
      // 20: lload 5
      // 22: dup2
      // 23: ldc2_w 122036958741214
      // 26: lxor
      // 27: lstore 7
      // 29: pop2
      // 2a: ldc2_w 1395656781417439216
      // 2d: lload 5
      // 2f: invokedynamic l (JJ)[I bsm=a/nw.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34: astore 9
      // 36: aload 0
      // 37: aload 9
      // 39: ifnull 5f
      // 3c: getfield a/nw.b I
      // 3f: ifle b9
      // 42: goto 50
      // 45: ldc2_w 1395580573317879137
      // 48: lload 5
      // 4a: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/nw.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f: athrow
      // 50: aload 0
      // 51: goto 5f
      // 54: ldc2_w 1395580573317879137
      // 57: lload 5
      // 59: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/nw.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e: athrow
      // 5f: iload 4
      // 61: aload 1
      // 62: bipush 1
      // 63: aaload
      // 64: checkcast java/lang/Integer
      // 67: invokevirtual java/lang/Integer.intValue ()I
      // 6a: aload 1
      // 6b: bipush 2
      // 6c: aaload
      // 6d: checkcast java/lang/Integer
      // 70: invokevirtual java/lang/Integer.intValue ()I
      // 73: ldc2_w 1394177552081682516
      // 76: lload 5
      // 78: invokedynamic l (IIIJJ)J bsm=a/nw.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7d: lload 7
      // 7f: bipush 2
      // 80: anewarray 4
      // 83: dup_x2
      // 84: dup_x2
      // 85: pop
      // 86: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 89: bipush 1
      // 8a: swap
      // 8b: aastore
      // 8c: dup_x2
      // 8d: dup_x2
      // 8e: pop
      // 8f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 92: bipush 0
      // 93: swap
      // 94: aastore
      // 95: ldc2_w 1394138292914005290
      // 98: lload 5
      // 9a: invokedynamic m (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/nw.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9f: aload 9
      // a1: ifnull b6
      // a4: ifeq b9
      // a7: goto b5
      // aa: ldc2_w 1395580573317879137
      // ad: lload 5
      // af: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/nw.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b4: athrow
      // b5: bipush 1
      // b6: goto ba
      // b9: bipush 0
      // ba: ireturn
      // try (28 -> 33): 34 a/Pl
      // try (31 -> 39): 40 a/Pl
      // try (44 -> 81): 82 a/Pl
   }

   boolean r(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 2
      // 003: aaload
      // 004: checkcast java/lang/Integer
      // 007: invokevirtual java/lang/Integer.intValue ()I
      // 00a: istore 3
      // 00b: dup
      // 00c: bipush 3
      // 00d: aaload
      // 00e: checkcast java/lang/Long
      // 011: invokevirtual java/lang/Long.longValue ()J
      // 014: lstore 4
      // 016: dup
      // 017: bipush 1
      // 018: aaload
      // 019: checkcast java/lang/Integer
      // 01c: invokevirtual java/lang/Integer.intValue ()I
      // 01f: istore 2
      // 020: dup
      // 021: bipush 0
      // 022: aaload
      // 023: checkcast java/lang/Integer
      // 026: invokevirtual java/lang/Integer.intValue ()I
      // 029: istore 6
      // 02b: pop
      // 02c: getstatic a/nw.a J
      // 02f: lload 4
      // 031: lxor
      // 032: lstore 4
      // 034: ldc2_w 1778141900323705859
      // 037: lload 4
      // 039: invokedynamic l (JJ)[I bsm=a/nw.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03e: bipush 0
      // 03f: istore 8
      // 041: astore 7
      // 043: iload 8
      // 045: aload 0
      // 046: getfield a/nw.b I
      // 049: if_icmpge 114
      // 04c: aload 0
      // 04d: getfield a/nw.M [J
      // 050: iload 8
      // 052: laload
      // 053: lstore 9
      // 055: aload 7
      // 057: lload 4
      // 059: lconst_1
      // 05a: lcmp
      // 05b: iflt 111
      // 05e: ifnull 10f
      // 061: lload 9
      // 063: ldc2_w 1778292787693259111
      // 066: lload 4
      // 068: invokedynamic l (JJJ)I bsm=a/nw.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06d: aload 7
      // 06f: ifnull 115
      // 072: goto 080
      // 075: ldc2_w 1778215909400534674
      // 078: lload 4
      // 07a: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/nw.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07f: athrow
      // 080: iload 3
      // 081: if_icmpgt 10c
      // 084: goto 092
      // 087: ldc2_w 1778215909400534674
      // 08a: lload 4
      // 08c: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/nw.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 091: athrow
      // 092: lload 9
      // 094: lload 4
      // 096: lconst_1
      // 097: lcmp
      // 098: ifle 0db
      // 09b: aload 7
      // 09d: ifnull 0db
      // 0a0: goto 0ae
      // 0a3: ldc2_w 1778215909400534674
      // 0a6: lload 4
      // 0a8: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/nw.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ad: athrow
      // 0ae: ldc2_w 1777375734127053597
      // 0b1: lload 4
      // 0b3: invokedynamic l (JJJ)I bsm=a/nw.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b8: iload 6
      // 0ba: if_icmpne 10c
      // 0bd: goto 0cb
      // 0c0: ldc2_w 1778215909400534674
      // 0c3: lload 4
      // 0c5: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/nw.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ca: athrow
      // 0cb: lload 9
      // 0cd: goto 0db
      // 0d0: ldc2_w 1778215909400534674
      // 0d3: lload 4
      // 0d5: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/nw.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0da: athrow
      // 0db: ldc2_w 1777455574436829383
      // 0de: lload 4
      // 0e0: invokedynamic l (JJJ)I bsm=a/nw.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e5: aload 7
      // 0e7: ifnull 10b
      // 0ea: iload 2
      // 0eb: if_icmpne 10c
      // 0ee: goto 0fc
      // 0f1: ldc2_w 1778215909400534674
      // 0f4: lload 4
      // 0f6: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/nw.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fb: athrow
      // 0fc: bipush 1
      // 0fd: goto 10b
      // 100: ldc2_w 1778215909400534674
      // 103: lload 4
      // 105: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/nw.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10a: athrow
      // 10b: ireturn
      // 10c: iinc 8 1
      // 10f: aload 7
      // 111: ifnonnull 043
      // 114: bipush 0
      // 115: ireturn
      // try (45 -> 57): 58 a/Pl
      // try (51 -> 64): 65 a/Pl
      // try (62 -> 76): 77 a/Pl
      // try (69 -> 86): 87 a/Pl
      // try (81 -> 92): 93 a/Pl
      // try (97 -> 104): 105 a/Pl
      // try (102 -> 110): 111 a/Pl
   }

   int K(Object[] var1) {
      return this.b;
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   long D(Object[] var1) {
      long var3 = (Long)var1[0];
      int var2 = (Integer)var1[1];
      var3 = a ^ var3;
      int[] var5 = c<"l">(4601123675784115060L, var3);

      int var10000;
      label43: {
         try {
            var10000 = H;
            if (var5 == null) {
               break label43;
            }

            if (H) {
               return this.M[var2];
            }
         } catch (Pl var9) {
            throw c<"l">(var9, 4601059012556650981L, var3);
         }

         var10000 = var2;
      }

      label37: {
         label36: {
            try {
               if (var5 == null) {
                  break label36;
               }

               if (var10000 < 0) {
                  break label37;
               }
            } catch (Pl var8) {
               throw c<"l">(var8, 4601059012556650981L, var3);
            }

            var10000 = var2;
         }

         try {
            if (var10000 < this.b) {
               return this.M[var2];
            }
         } catch (Pl var7) {
            throw c<"l">(var7, 4601059012556650981L, var3);
         }
      }

      try {
         int var10003 = this.b;
         throw new AssertionError(a<"d">(7299, 5009701029494542793L ^ var3) + var2 + a<"d">(24734, 6490644872182017493L ^ var3) + var10003);
      } catch (Pl var6) {
         throw c<"l">(var6, 4601059012556650981L, var3);
      }
   }

   void D(Object[] param1) {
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
      // 0c: getstatic a/nw.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: ldc2_w -8656663118968403085
      // 15: lload 2
      // 16: invokedynamic l (JJ)[I bsm=a/nw.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: aload 0
      // 1c: sipush 30725
      // 1f: ldc2_w 2260465839016383543
      // 22: lload 2
      // 23: lxor
      // 24: invokedynamic i (IJ)I bsm=a/nw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: putfield a/nw.b I
      // 2c: astore 4
      // 2e: aload 0
      // 2f: dup
      // 30: getfield a/nw.c I
      // 33: aload 4
      // 35: ifnull 65
      // 38: bipush 1
      // 39: iadd
      // 3a: dup_x1
      // 3b: putfield a/nw.c I
      // 3e: ifne 68
      // 41: goto 4e
      // 44: ldc2_w -8656730389233679902
      // 47: lload 2
      // 48: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/nw.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d: athrow
      // 4e: aload 0
      // 4f: getfield a/nw.B [I
      // 52: bipush 0
      // 53: invokestatic java/util/Arrays.fill ([II)V
      // 56: aload 0
      // 57: bipush 1
      // 58: goto 65
      // 5b: ldc2_w -8656730389233679902
      // 5e: lload 2
      // 5f: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/nw.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 64: athrow
      // 65: putfield a/nw.c I
      // 68: return
      // try (23 -> 33): 34 a/Pl
      // try (28 -> 44): 45 a/Pl
   }

   private boolean Z(Object[] param1) {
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
      // 0a: lstore 4
      // 0c: dup
      // 0d: bipush 0
      // 0e: aaload
      // 0f: checkcast java/lang/Long
      // 12: invokevirtual java/lang/Long.longValue ()J
      // 15: lstore 2
      // 16: pop
      // 17: getstatic a/nw.a J
      // 1a: lload 4
      // 1c: lxor
      // 1d: lstore 4
      // 1f: aload 0
      // 20: getfield a/nw.q [J
      // 23: arraylength
      // 24: bipush 1
      // 25: isub
      // 26: istore 7
      // 28: ldc2_w -8808665477646136977
      // 2b: lload 4
      // 2d: invokedynamic l (JJ)[I bsm=a/nw.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32: lload 2
      // 33: ldc2_w -8807231520961519452
      // 36: lload 4
      // 38: invokedynamic l (JJJ)I bsm=a/nw.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d: iload 7
      // 3f: iand
      // 40: istore 8
      // 42: astore 6
      // 44: aload 0
      // 45: getfield a/nw.B [I
      // 48: iload 8
      // 4a: iaload
      // 4b: aload 0
      // 4c: getfield a/nw.c I
      // 4f: if_icmpne a6
      // 52: aload 0
      // 53: getfield a/nw.q [J
      // 56: iload 8
      // 58: laload
      // 59: lload 2
      // 5a: lcmp
      // 5b: aload 6
      // 5d: lconst_0
      // 5e: lload 4
      // 60: lcmp
      // 61: ifge 69
      // 64: ifnull b0
      // 67: aload 6
      // 69: ifnull 9f
      // 6c: goto 7a
      // 6f: ldc2_w -8808739353436371970
      // 72: lload 4
      // 74: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/nw.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 79: athrow
      // 7a: ifne 98
      // 7d: goto 8b
      // 80: ldc2_w -8808739353436371970
      // 83: lload 4
      // 85: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/nw.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8a: athrow
      // 8b: bipush 1
      // 8c: ireturn
      // 8d: ldc2_w -8808739353436371970
      // 90: lload 4
      // 92: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/nw.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 97: athrow
      // 98: iload 8
      // 9a: bipush 1
      // 9b: iadd
      // 9c: iload 7
      // 9e: iand
      // 9f: istore 8
      // a1: aload 6
      // a3: ifnonnull 44
      // a6: ldc2_w 2920812083406533485
      // a9: lload 4
      // ab: lcmp
      // ac: ifle 52
      // af: bipush 0
      // b0: ireturn
      // try (42 -> 56): 57 a/Pl
      // try (54 -> 62): 63 a/Pl
      // try (61 -> 69): 69 a/Pl
   }

   private native void l(Object[] var1);

   private native void z(Object[] var1);

   static {
      Loader.initClass(nw.class);
      _ea84c91c88fdf61d757fc0fe0c9ce369();
   }

   private static native Pl a(Pl var0);

   private static native String a(byte[] var0);

   private static native String a(int var0, long var1);

   private static native String a(int var0, long var1, String var3, int var4, long var5);

   private static native Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite a(Lookup var0, String var1, MethodType var2);

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 27627;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = h.get(var14);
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
      long var5 = g[var3];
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
      Object[] var9 = (Object[])i.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            i.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/nw", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = h.putIfAbsent(var14, var17);
      if (var10000 == null) {
         var10000 = var17;
      }

      return (Integer)var10000;
   }

   private static native int a(int var0, long var1, int var3, int var4, long var5);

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
         throw new RuntimeException("a/nw" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static native int a(long var0, long var2);

   private static native void a();

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = j[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(k[var4], false, nw.class.getClassLoader());
            j[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static native Field a(Class var0, String var1, Class var2);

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

   private static native Field c(long var0, long var2);

   private static native Method a(Class var0, String var1, Class var2, int var3, Class[] var4);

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

   private static native Method d(long var0, long var2);

   private static native MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6);

   private static native Object a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4);

   private static native CallSite c(Lookup var0, String var1, MethodType var2);

   private static native void _ea84c91c88fdf61d757fc0fe0c9ce369();
}
