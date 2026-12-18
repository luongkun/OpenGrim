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
import java.util.HashMap;
import java.util.List;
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

public class CFF {
   static final int z;
   private final List<lN> R = new ArrayList<>();
   private @Nullable OB Q;
   private boolean P;
   private int d;
   private static final long a = odd.GT(MethodHandles.lookup().lookupClass());
   private static final long[] b;
   private static final ConcurrentMap c;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[35];
   private static final String[] g = new String[35];

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   static @Nullable f U(Object[] var0) {
      long var1 = (Long)var0[0];
      var1 = a ^ var1;
      String[] var10000 = b<"x">(3482869643344206334L, var1);
      f var5 = b<"e">((OB)var0[1], 3483217932761306643L, var1);
      String[] var4 = var10000;

      label31: {
         label30: {
            try {
               var10 = var5;
               if (var4 != null) {
                  break label30;
               }

               if (var5 == null) {
                  break label31;
               }
            } catch (Pl var8) {
               throw b<"x">(var8, 3482411719534493411L, var1);
            }

            var10 = var5;
         }

         try {
            if (!b<"e">(var10, 3482492174981540892L, var1)) {
               return var5;
            }
         } catch (Pl var7) {
            throw b<"x">(var7, 3482411719534493411L, var1);
         }
      }

      try {
         return null;
      } catch (Pl var6) {
         throw b<"x">(var6, 3482411719534493411L, var1);
      }
   }

   void d(Object[] var1) {
      this.Q = (OB)var1[0];
   }

   @Nullable f e(Object[] param1) {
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
      // 004: checkcast a/WA
      // 007: astore 3
      // 008: dup
      // 009: bipush 0
      // 00a: aaload
      // 00b: checkcast a/jR
      // 00e: astore 2
      // 00f: dup
      // 010: bipush 2
      // 011: aaload
      // 012: checkcast java/lang/Long
      // 015: invokevirtual java/lang/Long.longValue ()J
      // 018: lstore 4
      // 01a: pop
      // 01b: getstatic a/CFF.a J
      // 01e: lload 4
      // 020: lxor
      // 021: lstore 4
      // 023: lload 4
      // 025: dup2
      // 026: ldc2_w 134988273337623
      // 029: lxor
      // 02a: dup2
      // 02b: bipush 48
      // 02d: lushr
      // 02e: l2i
      // 02f: istore 6
      // 031: dup2
      // 032: bipush 16
      // 034: lshl
      // 035: bipush 48
      // 037: lushr
      // 038: l2i
      // 039: istore 7
      // 03b: dup2
      // 03c: bipush 32
      // 03e: lshl
      // 03f: bipush 32
      // 041: lushr
      // 042: l2i
      // 043: istore 8
      // 045: pop2
      // 046: dup2
      // 047: ldc2_w 97826694278936
      // 04a: lxor
      // 04b: lstore 9
      // 04d: pop2
      // 04e: ldc2_w 2479975678777281473
      // 051: lload 4
      // 053: invokedynamic x (JJ)[Ljava/lang/String; bsm=a/CFF.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 058: astore 11
      // 05a: aload 2
      // 05b: ldc2_w 2478132000907562521
      // 05e: lload 4
      // 060: invokedynamic ø (JJ)La/jR; bsm=a/CFF.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 065: if_acmpeq 0c2
      // 068: aload 3
      // 069: aload 11
      // 06b: lload 4
      // 06d: lconst_0
      // 06e: lcmp
      // 06f: iflt 0d4
      // 072: ifnonnull 0d0
      // 075: goto 083
      // 078: ldc2_w 2480081257428921564
      // 07b: lload 4
      // 07d: invokedynamic x (Ljava/lang/Object;JJ)La/Pl; bsm=a/CFF.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 082: athrow
      // 083: iload 6
      // 085: i2c
      // 086: iload 7
      // 088: i2s
      // 089: iload 8
      // 08b: bipush 3
      // 08c: anewarray 4
      // 08f: dup_x1
      // 090: swap
      // 091: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 094: bipush 2
      // 095: swap
      // 096: aastore
      // 097: dup_x1
      // 098: swap
      // 099: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 09c: bipush 1
      // 09d: swap
      // 09e: aastore
      // 09f: dup_x1
      // 0a0: swap
      // 0a1: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0a4: bipush 0
      // 0a5: swap
      // 0a6: aastore
      // 0a7: ldc2_w 2478297543165765290
      // 0aa: lload 4
      // 0ac: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/CFF.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b1: ifne 0cf
      // 0b4: goto 0c2
      // 0b7: ldc2_w 2480081257428921564
      // 0ba: lload 4
      // 0bc: invokedynamic x (Ljava/lang/Object;JJ)La/Pl; bsm=a/CFF.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c1: athrow
      // 0c2: aconst_null
      // 0c3: areturn
      // 0c4: ldc2_w 2480081257428921564
      // 0c7: lload 4
      // 0c9: invokedynamic x (Ljava/lang/Object;JJ)La/Pl; bsm=a/CFF.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ce: athrow
      // 0cf: aload 3
      // 0d0: bipush 0
      // 0d1: anewarray 4
      // 0d4: ldc2_w 2479861433751745879
      // 0d7: lload 4
      // 0d9: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)La/OB; bsm=a/CFF.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0de: lload 9
      // 0e0: dup2_x1
      // 0e1: pop2
      // 0e2: bipush 2
      // 0e3: anewarray 4
      // 0e6: dup_x1
      // 0e7: swap
      // 0e8: bipush 1
      // 0e9: swap
      // 0ea: aastore
      // 0eb: dup_x2
      // 0ec: dup_x2
      // 0ed: pop
      // 0ee: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0f1: bipush 0
      // 0f2: swap
      // 0f3: aastore
      // 0f4: ldc2_w 2479641082801118756
      // 0f7: lload 4
      // 0f9: invokedynamic x (Ljava/lang/Object;JJ)La/f; bsm=a/CFF.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fe: astore 12
      // 100: aload 0
      // 101: getfield a/CFF.Q La/OB;
      // 104: astore 13
      // 106: aload 12
      // 108: aload 11
      // 10a: ifnonnull 146
      // 10d: ifnonnull 144
      // 110: goto 11e
      // 113: ldc2_w 2480081257428921564
      // 116: lload 4
      // 118: invokedynamic x (Ljava/lang/Object;JJ)La/Pl; bsm=a/CFF.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11d: athrow
      // 11e: aload 13
      // 120: aload 11
      // 122: ifnonnull 14b
      // 125: goto 133
      // 128: ldc2_w 2480081257428921564
      // 12b: lload 4
      // 12d: invokedynamic x (Ljava/lang/Object;JJ)La/Pl; bsm=a/CFF.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 132: athrow
      // 133: ifnonnull 149
      // 136: goto 144
      // 139: ldc2_w 2480081257428921564
      // 13c: lload 4
      // 13e: invokedynamic x (Ljava/lang/Object;JJ)La/Pl; bsm=a/CFF.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 143: athrow
      // 144: aload 12
      // 146: goto 16b
      // 149: aload 13
      // 14b: lload 9
      // 14d: dup2_x1
      // 14e: pop2
      // 14f: bipush 2
      // 150: anewarray 4
      // 153: dup_x1
      // 154: swap
      // 155: bipush 1
      // 156: swap
      // 157: aastore
      // 158: dup_x2
      // 159: dup_x2
      // 15a: pop
      // 15b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 15e: bipush 0
      // 15f: swap
      // 160: aastore
      // 161: ldc2_w 2479641082801118756
      // 164: lload 4
      // 166: invokedynamic x (Ljava/lang/Object;JJ)La/f; bsm=a/CFF.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16b: areturn
      // try (55 -> 67): 68 a/Pl
      // try (60 -> 101): 102 a/Pl
      // try (72 -> 108): 108 a/Pl
      // try (142 -> 146): 147 a/Pl
      // try (145 -> 154): 155 a/Pl
      // try (151 -> 160): 161 a/Pl
   }

   static boolean L(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 0
      // 001: dup
      // 002: bipush 0
      // 003: aaload
      // 004: checkcast a/jR
      // 007: astore 1
      // 008: dup
      // 009: bipush 1
      // 00a: aaload
      // 00b: checkcast java/lang/Long
      // 00e: invokevirtual java/lang/Long.longValue ()J
      // 011: lstore 3
      // 012: dup
      // 013: bipush 2
      // 014: aaload
      // 015: checkcast a/WA
      // 018: astore 2
      // 019: pop
      // 01a: getstatic a/CFF.a J
      // 01d: lload 3
      // 01e: lxor
      // 01f: lstore 3
      // 020: lload 3
      // 021: dup2
      // 022: ldc2_w 63912070320363
      // 025: lxor
      // 026: dup2
      // 027: bipush 48
      // 029: lushr
      // 02a: l2i
      // 02b: istore 5
      // 02d: dup2
      // 02e: bipush 16
      // 030: lshl
      // 031: bipush 48
      // 033: lushr
      // 034: l2i
      // 035: istore 6
      // 037: dup2
      // 038: bipush 32
      // 03a: lshl
      // 03b: bipush 32
      // 03d: lushr
      // 03e: l2i
      // 03f: istore 7
      // 041: pop2
      // 042: dup2
      // 043: ldc2_w 26512119560932
      // 046: lxor
      // 047: lstore 8
      // 049: pop2
      // 04a: ldc2_w 8617326004987993661
      // 04d: lload 3
      // 04e: invokedynamic x (JJ)[Ljava/lang/String; bsm=a/CFF.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 053: astore 10
      // 055: aload 1
      // 056: ldc2_w 8617733583352945637
      // 059: lload 3
      // 05a: invokedynamic ø (JJ)La/jR; bsm=a/CFF.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05f: if_acmpeq 103
      // 062: aload 2
      // 063: lload 3
      // 064: lconst_1
      // 065: lcmp
      // 066: ifle 0c6
      // 069: aload 10
      // 06b: ifnonnull 0c6
      // 06e: goto 07b
      // 071: ldc2_w 8617431344731715872
      // 074: lload 3
      // 075: invokedynamic x (Ljava/lang/Object;JJ)La/Pl; bsm=a/CFF.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07a: athrow
      // 07b: iload 5
      // 07d: i2c
      // 07e: iload 6
      // 080: i2s
      // 081: iload 7
      // 083: bipush 3
      // 084: anewarray 4
      // 087: dup_x1
      // 088: swap
      // 089: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 08c: bipush 2
      // 08d: swap
      // 08e: aastore
      // 08f: dup_x1
      // 090: swap
      // 091: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 094: bipush 1
      // 095: swap
      // 096: aastore
      // 097: dup_x1
      // 098: swap
      // 099: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 09c: bipush 0
      // 09d: swap
      // 09e: aastore
      // 09f: ldc2_w 8617900232102196054
      // 0a2: lload 3
      // 0a3: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/CFF.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a8: ifeq 103
      // 0ab: goto 0b8
      // 0ae: ldc2_w 8617431344731715872
      // 0b1: lload 3
      // 0b2: invokedynamic x (Ljava/lang/Object;JJ)La/Pl; bsm=a/CFF.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b7: athrow
      // 0b8: aload 2
      // 0b9: goto 0c6
      // 0bc: ldc2_w 8617431344731715872
      // 0bf: lload 3
      // 0c0: invokedynamic x (Ljava/lang/Object;JJ)La/Pl; bsm=a/CFF.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c5: athrow
      // 0c6: bipush 0
      // 0c7: anewarray 4
      // 0ca: ldc2_w 8617211482936828075
      // 0cd: lload 3
      // 0ce: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)La/OB; bsm=a/CFF.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d3: lload 8
      // 0d5: dup2_x1
      // 0d6: pop2
      // 0d7: bipush 2
      // 0d8: anewarray 4
      // 0db: dup_x1
      // 0dc: swap
      // 0dd: bipush 1
      // 0de: swap
      // 0df: aastore
      // 0e0: dup_x2
      // 0e1: dup_x2
      // 0e2: pop
      // 0e3: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0e6: bipush 0
      // 0e7: swap
      // 0e8: aastore
      // 0e9: ldc2_w 8616851223162129368
      // 0ec: lload 3
      // 0ed: invokedynamic x (Ljava/lang/Object;JJ)La/f; bsm=a/CFF.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f2: ifnull 103
      // 0f5: bipush 1
      // 0f6: goto 104
      // 0f9: ldc2_w 8617431344731715872
      // 0fc: lload 3
      // 0fd: invokedynamic x (Ljava/lang/Object;JJ)La/Pl; bsm=a/CFF.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 102: athrow
      // 103: bipush 0
      // 104: ireturn
      // try (55 -> 67): 68 a/Pl
      // try (60 -> 101): 102 a/Pl
      // try (72 -> 107): 108 a/Pl
      // try (112 -> 140): 140 a/Pl
   }

   static boolean N(Object[] param0) {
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
      // 0a: lstore 2
      // 0b: dup
      // 0c: bipush 1
      // 0d: aaload
      // 0e: checkcast a/jR
      // 11: astore 4
      // 13: dup
      // 14: bipush 2
      // 15: aaload
      // 16: checkcast a/WA
      // 19: astore 1
      // 1a: pop
      // 1b: getstatic a/CFF.a J
      // 1e: lload 2
      // 1f: lxor
      // 20: lstore 2
      // 21: lload 2
      // 22: dup2
      // 23: ldc2_w 86400816112305
      // 26: lxor
      // 27: lstore 5
      // 29: dup2
      // 2a: ldc2_w 117144871059734
      // 2d: lxor
      // 2e: lstore 7
      // 30: pop2
      // 31: ldc2_w 2882574193159946667
      // 34: lload 2
      // 35: invokedynamic x (JJ)[Ljava/lang/String; bsm=a/CFF.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a: astore 9
      // 3c: aload 4
      // 3e: aload 9
      // 40: ifnonnull 85
      // 43: lload 5
      // 45: aload 1
      // 46: bipush 3
      // 47: anewarray 4
      // 4a: dup_x1
      // 4b: swap
      // 4c: bipush 2
      // 4d: swap
      // 4e: aastore
      // 4f: dup_x2
      // 50: dup_x2
      // 51: pop
      // 52: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 55: bipush 1
      // 56: swap
      // 57: aastore
      // 58: dup_x1
      // 59: swap
      // 5a: bipush 0
      // 5b: swap
      // 5c: aastore
      // 5d: ldc2_w 2882775446535251781
      // 60: lload 2
      // 61: invokedynamic x (Ljava/lang/Object;JJ)Z bsm=a/CFF.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 66: ifeq bb
      // 69: goto 76
      // 6c: ldc2_w 2882679288560527030
      // 6f: lload 2
      // 70: invokedynamic x (Ljava/lang/Object;JJ)La/Pl; bsm=a/CFF.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 75: athrow
      // 76: aload 4
      // 78: goto 85
      // 7b: ldc2_w 2882679288560527030
      // 7e: lload 2
      // 7f: invokedynamic x (Ljava/lang/Object;JJ)La/Pl; bsm=a/CFF.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 84: athrow
      // 85: lload 7
      // 87: bipush 2
      // 88: anewarray 4
      // 8b: dup_x2
      // 8c: dup_x2
      // 8d: pop
      // 8e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 91: bipush 1
      // 92: swap
      // 93: aastore
      // 94: dup_x1
      // 95: swap
      // 96: bipush 0
      // 97: swap
      // 98: aastore
      // 99: ldc2_w 2883399337010203262
      // 9c: lload 2
      // 9d: invokedynamic x (Ljava/lang/Object;JJ)Z bsm=a/CFF.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a2: aload 9
      // a4: ifnonnull b8
      // a7: ifne bb
      // aa: goto b7
      // ad: ldc2_w 2882679288560527030
      // b0: lload 2
      // b1: invokedynamic x (Ljava/lang/Object;JJ)La/Pl; bsm=a/CFF.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b6: athrow
      // b7: bipush 1
      // b8: goto bc
      // bb: bipush 0
      // bc: ireturn
      // try (36 -> 64): 65 a/Pl
      // try (39 -> 70): 71 a/Pl
      // try (75 -> 96): 97 a/Pl
   }

   void w(Object[] var1) {
      int var4 = this.d;
      this.d = var4 + Math.max(0, (Integer)var1[0]);

      try {
         ((Runnable)var1[1]).run();
      } finally {
         this.d = var4;
      }
   }

   int f(Object[] var1) {
      return this.d;
   }

   int J(Object[] var1) {
      return this.R.size();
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
      // 0a: lstore 2
      // 0b: pop
      // 0c: getstatic a/CFF.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: lload 2
      // 13: dup2
      // 14: ldc2_w 30197562170217
      // 17: lxor
      // 18: lstore 4
      // 1a: pop2
      // 1b: bipush 0
      // 1c: istore 7
      // 1e: ldc2_w -7447673313046204145
      // 21: lload 2
      // 22: invokedynamic x (JJ)[Ljava/lang/String; bsm=a/CFF.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27: bipush 0
      // 28: istore 8
      // 2a: astore 6
      // 2c: iload 8
      // 2e: aload 0
      // 2f: getfield a/CFF.R Ljava/util/List;
      // 32: invokeinterface java/util/List.size ()I 1
      // 37: if_icmpge 93
      // 3a: aload 6
      // 3c: lconst_0
      // 3d: lload 2
      // 3e: lcmp
      // 3f: ifgt 50
      // 42: ifnonnull ce
      // 45: aload 0
      // 46: getfield a/CFF.R Ljava/util/List;
      // 49: iload 8
      // 4b: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 50: checkcast a/lN
      // 53: lload 4
      // 55: bipush 1
      // 56: anewarray 4
      // 59: dup_x2
      // 5a: dup_x2
      // 5b: pop
      // 5c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 5f: bipush 0
      // 60: swap
      // 61: aastore
      // 62: ldc2_w -7447346985629735886
      // 65: lload 2
      // 66: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/CFF.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6b: ifeq 8b
      // 6e: goto 7b
      // 71: ldc2_w -7447497024200632814
      // 74: lload 2
      // 75: invokedynamic x (Ljava/lang/Object;JJ)La/Pl; bsm=a/CFF.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7a: athrow
      // 7b: iinc 7 1
      // 7e: goto 8b
      // 81: ldc2_w -7447497024200632814
      // 84: lload 2
      // 85: invokedynamic x (Ljava/lang/Object;JJ)La/Pl; bsm=a/CFF.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8a: athrow
      // 8b: iinc 8 1
      // 8e: aload 6
      // 90: ifnull 2c
      // 93: lload 2
      // 94: lconst_0
      // 95: lcmp
      // 96: ifle 3a
      // 99: iload 7
      // 9b: aload 6
      // 9d: ifnonnull cb
      // a0: sipush 1896
      // a3: ldc2_w 2168901804037898795
      // a6: lload 2
      // a7: lxor
      // a8: invokedynamic i (IJ)I bsm=a/CFF.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ad: if_icmpge ce
      // b0: goto bd
      // b3: ldc2_w -7447497024200632814
      // b6: lload 2
      // b7: invokedynamic x (Ljava/lang/Object;JJ)La/Pl; bsm=a/CFF.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bc: athrow
      // bd: bipush 1
      // be: goto cb
      // c1: ldc2_w -7447497024200632814
      // c4: lload 2
      // c5: invokedynamic x (Ljava/lang/Object;JJ)La/Pl; bsm=a/CFF.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ca: athrow
      // cb: goto cf
      // ce: bipush 0
      // cf: ireturn
      // try (31 -> 56): 57 a/Pl
      // try (37 -> 62): 63 a/Pl
      // try (74 -> 83): 84 a/Pl
      // try (77 -> 89): 90 a/Pl
   }

   void B(Object[] param1) {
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
      // 16: dup
      // 17: bipush 2
      // 18: aaload
      // 19: checkcast a/lN
      // 1c: astore 5
      // 1e: pop
      // 1f: iload 4
      // 21: i2l
      // 22: bipush 32
      // 24: lshl
      // 25: lload 2
      // 26: bipush 32
      // 28: lshl
      // 29: bipush 32
      // 2b: lushr
      // 2c: lor
      // 2d: getstatic a/CFF.a J
      // 30: lxor
      // 31: lstore 6
      // 33: ldc2_w 1877652551684780965
      // 36: lload 6
      // 38: invokedynamic x (JJ)[Ljava/lang/String; bsm=a/CFF.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d: astore 8
      // 3f: aload 0
      // 40: aload 8
      // 42: ifnonnull 6f
      // 45: getfield a/CFF.R Ljava/util/List;
      // 48: aload 5
      // 4a: invokeinterface java/util/List.contains (Ljava/lang/Object;)Z 2
      // 4f: ifne 7a
      // 52: goto 60
      // 55: ldc2_w 1877828914550772920
      // 58: lload 6
      // 5a: invokedynamic x (Ljava/lang/Object;JJ)La/Pl; bsm=a/CFF.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f: athrow
      // 60: aload 0
      // 61: goto 6f
      // 64: ldc2_w 1877828914550772920
      // 67: lload 6
      // 69: invokedynamic x (Ljava/lang/Object;JJ)La/Pl; bsm=a/CFF.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6e: athrow
      // 6f: getfield a/CFF.R Ljava/util/List;
      // 72: aload 5
      // 74: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 79: pop
      // 7a: return
      // try (36 -> 43): 44 a/Pl
      // try (39 -> 49): 50 a/Pl
   }

   void A(Object[] var1) {
      this.R.remove(var1[0]);
   }

   void f(Object[] param1) {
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
      // 00c: getstatic a/CFF.a J
      // 00f: lload 2
      // 010: lxor
      // 011: lstore 2
      // 012: lload 2
      // 013: dup2
      // 014: ldc2_w 118983075375636
      // 017: lxor
      // 018: lstore 4
      // 01a: pop2
      // 01b: ldc2_w 8395502406688415017
      // 01e: lload 2
      // 01f: invokedynamic x (JJ)[Ljava/lang/String; bsm=a/CFF.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 024: astore 6
      // 026: aload 0
      // 027: aload 6
      // 029: ifnonnull 04b
      // 02c: getfield a/CFF.P Z
      // 02f: ifeq 04a
      // 032: goto 03f
      // 035: ldc2_w 8395677876269021748
      // 038: lload 2
      // 039: invokedynamic x (Ljava/lang/Object;JJ)La/Pl; bsm=a/CFF.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03e: athrow
      // 03f: return
      // 040: ldc2_w 8395677876269021748
      // 043: lload 2
      // 044: invokedynamic x (Ljava/lang/Object;JJ)La/Pl; bsm=a/CFF.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 049: athrow
      // 04a: aload 0
      // 04b: sipush 160
      // 04e: ldc2_w 251872779339000263
      // 051: lload 2
      // 052: lxor
      // 053: invokedynamic i (IJ)I bsm=a/CFF.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 058: putfield a/CFF.P Z
      // 05b: bipush 0
      // 05c: istore 7
      // 05e: iload 7
      // 060: aload 0
      // 061: getfield a/CFF.R Ljava/util/List;
      // 064: invokeinterface java/util/List.size ()I 1
      // 069: if_icmpge 0f3
      // 06c: aload 0
      // 06d: lload 2
      // 06e: lconst_1
      // 06f: lcmp
      // 070: iflt 082
      // 073: aload 6
      // 075: ifnonnull 0fa
      // 078: getfield a/CFF.R Ljava/util/List;
      // 07b: iload 7
      // 07d: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 082: checkcast a/lN
      // 085: astore 8
      // 087: lconst_0
      // 088: lload 2
      // 089: lcmp
      // 08a: ifgt 0d3
      // 08d: aload 6
      // 08f: ifnonnull 0d3
      // 092: aload 8
      // 094: ldc2_w 8395328958186782788
      // 097: lload 2
      // 098: invokedynamic Ð (Ljava/lang/Object;JJ)La/Uj; bsm=a/CFF.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09d: ldc2_w 8395428147176678629
      // 0a0: lload 2
      // 0a1: invokedynamic e (Ljava/lang/Object;JJ)Z bsm=a/CFF.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a6: ifeq 0de
      // 0a9: goto 0b6
      // 0ac: ldc2_w 8395677876269021748
      // 0af: lload 2
      // 0b0: invokedynamic x (Ljava/lang/Object;JJ)La/Pl; bsm=a/CFF.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b5: athrow
      // 0b6: aload 8
      // 0b8: lload 4
      // 0ba: bipush 1
      // 0bb: anewarray 4
      // 0be: dup_x2
      // 0bf: dup_x2
      // 0c0: pop
      // 0c1: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0c4: bipush 0
      // 0c5: swap
      // 0c6: aastore
      // 0c7: ldc2_w 8398118709589078229
      // 0ca: lload 2
      // 0cb: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/CFF.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d0: bipush 0
      // 0d1: istore 7
      // 0d3: aload 6
      // 0d5: lconst_0
      // 0d6: lload 2
      // 0d7: lcmp
      // 0d8: ifge 0f0
      // 0db: ifnull 0ee
      // 0de: iinc 7 1
      // 0e1: goto 0ee
      // 0e4: ldc2_w 8395677876269021748
      // 0e7: lload 2
      // 0e8: invokedynamic x (Ljava/lang/Object;JJ)La/Pl; bsm=a/CFF.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ed: athrow
      // 0ee: aload 6
      // 0f0: ifnull 05e
      // 0f3: lload 2
      // 0f4: lconst_0
      // 0f5: lcmp
      // 0f6: iflt 10a
      // 0f9: aload 0
      // 0fa: sipush 657
      // 0fd: ldc2_w 2735412424627842039
      // 100: lload 2
      // 101: lxor
      // 102: invokedynamic i (IJ)I bsm=a/CFF.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 107: putfield a/CFF.P Z
      // 10a: goto 123
      // 10d: astore 9
      // 10f: aload 0
      // 110: sipush 657
      // 113: ldc2_w 2735412424627842039
      // 116: lload 2
      // 117: lxor
      // 118: invokedynamic i (IJ)I bsm=a/CFF.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11d: putfield a/CFF.P Z
      // 120: aload 9
      // 122: athrow
      // 123: return
      // try (98 -> 105): 106 a/Pl
      // try (67 -> 77): 78 a/Pl
      // try (25 -> 33): 33 a/Pl
      // try (22 -> 27): 28 a/Pl
      // try (44 -> 112): 124 null
   }

   void x(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IllegalStateException: Could not find destination nodes for stat id {Do}:16 from source 13_tail
      //   at org.jetbrains.java.decompiler.modules.decompiler.flow.FlattenStatementsHelper.setEdges(FlattenStatementsHelper.java:563)
      //   at org.jetbrains.java.decompiler.modules.decompiler.flow.FlattenStatementsHelper.buildDirectGraph(FlattenStatementsHelper.java:50)
      //   at org.jetbrains.java.decompiler.modules.decompiler.sforms.SFormsConstructor.splitVariables(SFormsConstructor.java:74)
      //   at org.jetbrains.java.decompiler.modules.decompiler.StackVarsProcessor.simplifyStackVars(StackVarsProcessor.java:54)
      //   at org.jetbrains.java.decompiler.modules.decompiler.StackVarsProcessor.simplifyStackVars(StackVarsProcessor.java:43)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:317)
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
      // 0c: getstatic a/CFF.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: lload 2
      // 13: dup2
      // 14: ldc2_w 51037303937155
      // 17: lxor
      // 18: lstore 4
      // 1a: pop2
      // 1b: ldc2_w 5050103810877796286
      // 1e: lload 2
      // 1f: invokedynamic x (JJ)[Ljava/lang/String; bsm=a/CFF.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24: astore 6
      // 26: aload 0
      // 27: getfield a/CFF.R Ljava/util/List;
      // 2a: invokeinterface java/util/List.isEmpty ()Z 1
      // 2f: ifne 5b
      // 32: aload 0
      // 33: getfield a/CFF.R Ljava/util/List;
      // 36: invokeinterface java/util/List.getLast ()Ljava/lang/Object; 1
      // 3b: checkcast a/lN
      // 3e: lload 4
      // 40: bipush 1
      // 41: anewarray 4
      // 44: dup_x2
      // 45: dup_x2
      // 46: pop
      // 47: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 4a: bipush 0
      // 4b: swap
      // 4c: aastore
      // 4d: ldc2_w 5051734921260843586
      // 50: lload 2
      // 51: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/CFF.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 56: aload 6
      // 58: ifnull 26
      // 5b: lload 2
      // 5c: lconst_1
      // 5d: lcmp
      // 5e: iflt 56
      // 61: return
   }

   static {
      a();
      long var0 = a ^ 22322462420867L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[4];
      int var5 = 0;
      String var6 = "ý~\bÆd®D^Ñ\u0089©\tFÔ8\u0091";
      int var7 = "ý~\bÆd®D^Ñ\u0089©\tFÔ8\u0091".length();
      byte var4 = 0;

      label23:
      while (true) {
         int var10001 = var4;
         var4 += 8;
         byte[] var9 = var6.substring(var10001, var4).getBytes("ISO-8859-1");
         long[] var14 = var8;
         var10001 = var5++;
         long var17 = (var9[0] & 255L) << 56
            | (var9[1] & 255L) << 48
            | (var9[2] & 255L) << 40
            | (var9[3] & 255L) << 32
            | (var9[4] & 255L) << 24
            | (var9[5] & 255L) << 16
            | (var9[6] & 255L) << 8
            | var9[7] & 255L;
         byte var19 = -1;

         while (true) {
            long var10 = var17;
            byte[] var12 = var2.doFinal(
               new byte[]{
                  (byte)(var10 >>> 56),
                  (byte)(var10 >>> 48),
                  (byte)(var10 >>> 40),
                  (byte)(var10 >>> 32),
                  (byte)(var10 >>> 24),
                  (byte)(var10 >>> 16),
                  (byte)(var10 >>> 8),
                  (byte)var10
               }
            );
            long var21 = (var12[0] & 255L) << 56
               | (var12[1] & 255L) << 48
               | (var12[2] & 255L) << 40
               | (var12[3] & 255L) << 32
               | (var12[4] & 255L) << 24
               | (var12[5] & 255L) << 16
               | (var12[6] & 255L) << 8
               | var12[7] & 255L;
            switch (var19) {
               case 0:
                  var14[var10001] = var21;
                  if (var4 >= var7) {
                     b = var8;
                     c = new ConcurrentHashMap();
                     z = a<"i">(31308, var0 ^ 3845921683674477832L);
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var21;
                  if (var4 < var7) {
                     continue label23;
                  }

                  var6 = "«Ú}\\5\u009cU\u0088áéôÂðã\u009a\u0012";
                  var7 = "«Ú}\\5\u009cU\u0088áéôÂðã\u009a\u0012".length();
                  var4 = 0;
            }

            byte var16 = var4;
            var4 += 8;
            var9 = var6.substring(var16, var4).getBytes("ISO-8859-1");
            var14 = var8;
            var10001 = var5++;
            var17 = (var9[0] & 255L) << 56
               | (var9[1] & 255L) << 48
               | (var9[2] & 255L) << 40
               | (var9[3] & 255L) << 32
               | (var9[4] & 255L) << 24
               | (var9[5] & 255L) << 16
               | (var9[6] & 255L) << 8
               | var9[7] & 255L;
            var19 = 0;
         }
      }
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 7648;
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
      Object[] var9 = (Object[])e.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            e.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/CFF", var15);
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
         throw new RuntimeException("a/CFF" + " : " + var1 + " : " + var2.toString(), var5);
      }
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
         case 0 -> 59;
         case 1 -> 48;
         case 2 -> 21;
         case 3 -> 31;
         case 4 -> 57;
         case 5 -> 28;
         case 6 -> 22;
         case 7 -> 8;
         case 8 -> 17;
         case 9 -> 54;
         case 10 -> 13;
         case 11 -> 35;
         case 12 -> 40;
         case 13 -> 7;
         case 14 -> 19;
         case 15 -> 18;
         case 16 -> 36;
         case 17 -> 29;
         case 18 -> 45;
         case 19 -> 42;
         case 20 -> 24;
         case 21 -> 10;
         case 22 -> 63;
         case 23 -> 34;
         case 24 -> 1;
         case 25 -> 52;
         case 26 -> 61;
         case 27 -> 56;
         case 28 -> 20;
         case 29 -> 46;
         case 30 -> 27;
         case 31 -> 23;
         case 32 -> 32;
         case 33 -> 51;
         case 34 -> 43;
         case 35 -> 58;
         case 36 -> 33;
         case 37 -> 12;
         case 38 -> 5;
         case 39 -> 37;
         case 40 -> 2;
         case 41 -> 6;
         case 42 -> 4;
         case 43 -> 14;
         case 44 -> 50;
         case 45 -> 9;
         case 46 -> 49;
         case 47 -> 55;
         case 48 -> 53;
         case 49 -> 25;
         case 50 -> 41;
         case 51 -> 39;
         case 52 -> 38;
         case 53 -> 62;
         case 54 -> 16;
         case 55 -> 15;
         case 56 -> 47;
         case 57 -> 44;
         case 58 -> 3;
         case 59 -> 0;
         case 60 -> 11;
         case 61 -> 30;
         case 62 -> 26;
         default -> 60;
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
      f[0] = "h]Lg4";
      f[1] = "\"CPV{`Wc[Yj/6mPRnuB";
      f[2] = "Bj!";
      f[3] = "?6\u007f1";
      f[4] = "n\t-`u\u001f\u001b)&odPz'-d`\n\u000e";
      f[5] = "\u000e\u001dbc";
      f[6] = "\u001cF\u0016a";
      f[7] = "\"\ta)A&W)j&Pi*1y!Y B";
      f[8] = "\u0003+\u000b\u0004";
      f[9] = "[RVk";
      f[10] = "gm\u0019{J4\u0012M\u0012t[{sC\u0019\u007f_!\u0007";
      f[11] = boolean.class;
      g[11] = "java/lang/Boolean";
      f[12] = "g&z\u001d";
      f[13] = "\u001fwi\u00145^jWb\u001b$\u0011\u000bYi\u0010 K\u007f";
      f[14] = "**=\u0017q9_\n6\u0018`v>\u0004=\u0013d,J";
      f[15] = void.class;
      g[15] = "java/lang/Void";
      f[16] = "\u00058/";
      f[17] = "4WDO\u0017#AwO@\u0006l yDK\u00026T";
      f[18] = "\u0002\"h\u0004;;w\u0002c\u000b*t\u0016\fh\u0000..b";
      f[19] = "\u0006w-p";
      f[20] = "0 I;\u0019[;/XtxU0$\\.";
      f[21] = "}v\u001bF9^y~Z$\u000e#, SE1\u0012:xS\u001bS\u0019\u007f>TKm^(#Y$";
      f[22] = "p\u0010D\u0010t+k\n\u000b_\u00194\u001a\u0001SYx/+\u0017\u000bY&M*P\u000fS\u007f7&\u000fKN\u0019";
      f[23] = "`\u001d02fo1\u001e<.\u0006s[Hy+yee\u000f.6t\n";
      f[24] = "nu0Vlj%-e\u0007\u0007rT%mOfve35O8\u0014o!{Wgq>\"wK\u0007";
      f[25] = "XO;\u007f\nk\u0019\u0005g#3|hQb$\be\fPa?\u000f";
      f[26] = "^?\\\u000e=T\u00187Z\bOkbaEM#W\u001f=TC4)";
      f[27] = "x7\u001b+\u0000Ty4\u0000,\u007fB\u0014fF+\rVnj\u0019o\u00100";
      f[28] = "@>\u0010yt\\D6Q\u001bw!Gm_ct\u0018\u00036\u0011~\u001e\u001c\u0018pXq'XC>E\u001b";
      f[29] = "3\u001a3*z\u0002tM.'\u0015q\t\u0012pngZs\u001e/*z<";
      f[30] = "y8\u000b\u001eZ{8rWBcMI!TZ\u0002hx7\fZ\\\nyp\bP\u0005pu/LMc";
      f[31] = "\u0002&!M\u0015i\u0006.`/;\u0014SpiN\u001d%E(i\u0010\u007f$\u0002,cI\u0005(]h~/";
      f[32] = "PRltW\t\u0015Uk+*zn\bp4\u0012JPMw3M";
      f[33] = "\u0010\u0000xmxkQJ$1A| \u0019') x\u0011\u000f\u007f)~\u001aI\u001f,)-#X\fp5A";
      f[34] = ";e\u00031\u0007Wp=V`lU\u00015^(\rK0#\u0006(S)1d\u0002\"\nS=;F?l";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, CFF.class.getClassLoader());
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
            var12 = b(1460075413597530L, 0L);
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
            var23 = b(1460075413597530L, 0L);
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
            var23 = b(1460075413597530L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 208 && var8 != 'm' && var8 != 248 && var8 != 232) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'e') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'x') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 208) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'm') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 248) {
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
         throw new RuntimeException("a/CFF" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
