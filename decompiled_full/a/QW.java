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

public class QW {
   private static final int t;
   private OB[] H;
   private int L;
   private OB[] z;
   private String[] B;
   private int W;
   private static final long a = odd.GW(MethodHandles.lookup().lookupClass());
   private static final long[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[31];
   private static final String[] f = new String[31];

   public QW() {
      long var1 = a ^ 110623980813682L;
      super();
      this.H = new OB[a<"f">(16427, 5714300995662229627L ^ var1)];
      this.z = new OB[a<"f">(16427, 5714300995662229627L ^ var1)];
      this.B = new String[a<"f">(16427, 5714300995662229627L ^ var1)];
   }

   void L(Object @Nullable [] param1) {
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
      // 00e: checkcast a/OB
      // 011: astore 4
      // 013: pop
      // 014: getstatic a/QW.a J
      // 017: lload 2
      // 018: lxor
      // 019: lstore 2
      // 01a: lload 2
      // 01b: dup2
      // 01c: ldc2_w 58637002324812
      // 01f: lxor
      // 020: lstore 5
      // 022: dup2
      // 023: ldc2_w 6488391462416
      // 026: lxor
      // 027: lstore 7
      // 029: dup2
      // 02a: ldc2_w 6009345471829
      // 02d: lxor
      // 02e: lstore 9
      // 030: pop2
      // 031: aload 0
      // 032: lload 7
      // 034: bipush 1
      // 035: anewarray 4
      // 038: dup_x2
      // 039: dup_x2
      // 03a: pop
      // 03b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 03e: bipush 0
      // 03f: swap
      // 040: aastore
      // 041: ldc2_w 3492942575211974714
      // 044: lload 2
      // 045: invokedynamic ï (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/QW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04a: ldc2_w 3493175878498345084
      // 04d: lload 2
      // 04e: invokedynamic ä (JJ)Z bsm=a/QW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 053: bipush 0
      // 054: istore 12
      // 056: istore 11
      // 058: aload 4
      // 05a: astore 13
      // 05c: aload 13
      // 05e: ifnull 162
      // 061: aload 13
      // 063: ldc2_w 3493525103054592523
      // 066: lload 2
      // 067: invokedynamic ï (Ljava/lang/Object;JJ)La/Pk; bsm=a/QW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06c: ldc2_w 3492695984740828649
      // 06f: lload 2
      // 070: invokedynamic ï (Ljava/lang/Object;JJ)Z bsm=a/QW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 075: lconst_1
      // 076: lload 2
      // 077: lcmp
      // 078: ifge 0b1
      // 07b: iload 11
      // 07d: ifne 0b1
      // 080: ifne 0a2
      // 083: goto 090
      // 086: ldc2_w 3494135852499525734
      // 089: lload 2
      // 08a: invokedynamic ä (Ljava/lang/Object;JJ)La/Pl; bsm=a/QW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08f: athrow
      // 090: iload 11
      // 092: ifeq 150
      // 095: goto 0a2
      // 098: ldc2_w 3494135852499525734
      // 09b: lload 2
      // 09c: invokedynamic ä (Ljava/lang/Object;JJ)La/Pl; bsm=a/QW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a1: athrow
      // 0a2: iload 12
      // 0a4: goto 0b1
      // 0a7: ldc2_w 3494135852499525734
      // 0aa: lload 2
      // 0ab: invokedynamic ä (Ljava/lang/Object;JJ)La/Pl; bsm=a/QW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b0: athrow
      // 0b1: iload 11
      // 0b3: ifne 0f4
      // 0b6: ifne 0f6
      // 0b9: goto 0c6
      // 0bc: ldc2_w 3494135852499525734
      // 0bf: lload 2
      // 0c0: invokedynamic ä (Ljava/lang/Object;JJ)La/Pl; bsm=a/QW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c5: athrow
      // 0c6: aload 0
      // 0c7: lload 9
      // 0c9: aload 13
      // 0cb: bipush 2
      // 0cc: anewarray 4
      // 0cf: dup_x1
      // 0d0: swap
      // 0d1: bipush 1
      // 0d2: swap
      // 0d3: aastore
      // 0d4: dup_x2
      // 0d5: dup_x2
      // 0d6: pop
      // 0d7: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0da: bipush 0
      // 0db: swap
      // 0dc: aastore
      // 0dd: ldc2_w 3493246138190427884
      // 0e0: lload 2
      // 0e1: invokedynamic ï (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/QW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e6: bipush 1
      // 0e7: goto 0f4
      // 0ea: ldc2_w 3494135852499525734
      // 0ed: lload 2
      // 0ee: invokedynamic ä (Ljava/lang/Object;JJ)La/Pl; bsm=a/QW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f3: athrow
      // 0f4: istore 12
      // 0f6: aload 13
      // 0f8: iload 11
      // 0fa: ifne 15b
      // 0fd: ldc2_w 3493525103054592523
      // 100: lload 2
      // 101: lconst_0
      // 102: lcmp
      // 103: iflt 155
      // 106: lload 2
      // 107: invokedynamic ï (Ljava/lang/Object;JJ)La/Pk; bsm=a/QW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10c: ldc2_w 3493060464508309634
      // 10f: lload 2
      // 110: invokedynamic ï (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=a/QW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 115: astore 14
      // 117: aload 14
      // 119: ifnull 150
      // 11c: aload 0
      // 11d: aload 13
      // 11f: lload 5
      // 121: aload 14
      // 123: bipush 3
      // 124: anewarray 4
      // 127: dup_x1
      // 128: swap
      // 129: bipush 2
      // 12a: swap
      // 12b: aastore
      // 12c: dup_x2
      // 12d: dup_x2
      // 12e: pop
      // 12f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 132: bipush 1
      // 133: swap
      // 134: aastore
      // 135: dup_x1
      // 136: swap
      // 137: bipush 0
      // 138: swap
      // 139: aastore
      // 13a: ldc2_w 3492589370750405808
      // 13d: lload 2
      // 13e: invokedynamic ï (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/QW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 143: goto 150
      // 146: ldc2_w 3494135852499525734
      // 149: lload 2
      // 14a: invokedynamic ä (Ljava/lang/Object;JJ)La/Pl; bsm=a/QW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14f: athrow
      // 150: aload 13
      // 152: ldc2_w 3492865587777201691
      // 155: lload 2
      // 156: invokedynamic ï (Ljava/lang/Object;JJ)La/OB; bsm=a/QW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15b: astore 13
      // 15d: iload 11
      // 15f: ifeq 05c
      // 162: ldc2_w 6836455975623785821
      // 165: lload 2
      // 166: lcmp
      // 167: ifle 061
      // 16a: return
      // try (55 -> 69): 70 a/Pl
      // try (68 -> 76): 77 a/Pl
      // try (74 -> 82): 83 a/Pl
      // try (87 -> 90): 91 a/Pl
      // try (89 -> 116): 117 a/Pl
      // try (136 -> 164): 165 a/Pl
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   void u(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      byte var10000 = b<"ä">(7912028773841518027L, var2);
      int var5 = 0;
      byte var4 = var10000;

      label69: {
         label68:
         while (true) {
            if (var5 < this.L) {
               try {
                  b<"ï">(b<"ï">(this.H[var5], 7911847583914356394L, var2), b<"X">(7911800308660727741L, var2), false, 7912712562721045658L, var2);
               } catch (Pl var7) {
                  throw b<"ä">(var7, 7911354221882359249L, var2);
               }

               do {
                  try {
                     var10000 = var4;
                     if (var2 <= -1113692274371831601L) {
                        break label69;
                     }

                     if (var4 != 0) {
                        break label68;
                     }

                     this.H[var5] = null;
                     var5++;
                     if (var4 == 0) {
                        continue label68;
                     }
                  } catch (Pl var9) {
                     throw b<"ä">(var9, 7911354221882359249L, var2);
                  }
               } while (var2 <= 1L);
            }

            this.L = a<"f">(25724, 726798839215454001L ^ var2);
            break;
         }

         var10000 = 0;
      }

      var5 = var10000;

      label50:
      while (var5 < this.W) {
         try {
            b<"ï">(b<"ï">(this.z[var5], 7911847583914356394L, var2), this.B[var5], false, 7912156754524931573L, var2);
         } catch (Pl var6) {
            throw b<"ä">(var6, 7911354221882359249L, var2);
         }

         do {
            try {
               var10000 = var4;
               this.z[var5] = null;
               if (var2 >= 1L) {
                  this.B[var5] = null;
                  if (var4 != 0) {
                     return;
                  }

                  var5++;
                  var10000 = var4;
               }

               if (var10000 == 0) {
                  continue label50;
               }
            } catch (Pl var8) {
               throw b<"ä">(var8, 7911354221882359249L, var2);
            }
         } while (var2 < 1L);
         break;
      }

      this.W = a<"f">(25724, 726798839215454001L ^ var2);
   }

   private void Q(Object[] param1) {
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
      // 004: checkcast a/OB
      // 007: astore 2
      // 008: dup
      // 009: bipush 0
      // 00a: aaload
      // 00b: checkcast java/lang/Long
      // 00e: invokevirtual java/lang/Long.longValue ()J
      // 011: lstore 3
      // 012: pop
      // 013: getstatic a/QW.a J
      // 016: lload 3
      // 017: lxor
      // 018: lstore 3
      // 019: lload 3
      // 01a: dup2
      // 01b: ldc2_w 115803473179559
      // 01e: lxor
      // 01f: lstore 5
      // 021: pop2
      // 022: ldc2_w 3929976103813205955
      // 025: lload 3
      // 026: invokedynamic ä (JJ)Z bsm=a/QW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02b: bipush 0
      // 02c: istore 8
      // 02e: istore 7
      // 030: iload 8
      // 032: aload 2
      // 033: ldc2_w 3929953276755468673
      // 036: lload 3
      // 037: invokedynamic ï (Ljava/lang/Object;JJ)I bsm=a/QW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03c: if_icmpge 12f
      // 03f: aload 2
      // 040: iload 8
      // 042: ldc2_w 3929473111119137666
      // 045: lload 3
      // 046: invokedynamic ï (Ljava/lang/Object;IJJ)La/OB; bsm=a/QW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04b: astore 9
      // 04d: lconst_0
      // 04e: lload 3
      // 04f: lcmp
      // 050: ifge 0e3
      // 053: iload 7
      // 055: ifeq 0e3
      // 058: aload 0
      // 059: getfield a/QW.L I
      // 05c: lload 3
      // 05d: ldc2_w 8537583601162797767
      // 060: lcmp
      // 061: ifgt 0bb
      // 064: aload 0
      // 065: getfield a/QW.H [La/OB;
      // 068: arraylength
      // 069: if_icmpne 09b
      // 06c: goto 079
      // 06f: ldc2_w 3931578901615601300
      // 072: lload 3
      // 073: invokedynamic ä (Ljava/lang/Object;JJ)La/Pl; bsm=a/QW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 078: athrow
      // 079: aload 0
      // 07a: aload 0
      // 07b: getfield a/QW.H [La/OB;
      // 07e: bipush 2
      // 07f: aload 0
      // 080: getfield a/QW.H [La/OB;
      // 083: arraylength
      // 084: imul
      // 085: invokestatic java/util/Arrays.copyOf ([Ljava/lang/Object;I)[Ljava/lang/Object;
      // 088: checkcast [La/OB;
      // 08b: putfield a/QW.H [La/OB;
      // 08e: goto 09b
      // 091: ldc2_w 3931578901615601300
      // 094: lload 3
      // 095: invokedynamic ä (Ljava/lang/Object;JJ)La/Pl; bsm=a/QW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09a: athrow
      // 09b: aload 9
      // 09d: ldc2_w 3929821567183042031
      // 0a0: lload 3
      // 0a1: invokedynamic ï (Ljava/lang/Object;JJ)La/C0; bsm=a/QW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a6: ldc2_w 3929774300439917816
      // 0a9: lload 3
      // 0aa: invokedynamic X (JJ)La/CD; bsm=a/QW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0af: bipush 1
      // 0b0: ldc2_w 3930123733932468191
      // 0b3: lload 3
      // 0b4: invokedynamic ï (Ljava/lang/Object;Ljava/lang/Object;ZJJ)V bsm=a/QW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b9: iload 7
      // 0bb: lload 3
      // 0bc: lconst_1
      // 0bd: lcmp
      // 0be: ifle 12c
      // 0c1: ifeq 12a
      // 0c4: aload 0
      // 0c5: getfield a/QW.H [La/OB;
      // 0c8: aload 0
      // 0c9: dup
      // 0ca: getfield a/QW.L I
      // 0cd: dup_x1
      // 0ce: bipush 1
      // 0cf: iadd
      // 0d0: putfield a/QW.L I
      // 0d3: aload 9
      // 0d5: aastore
      // 0d6: goto 0e3
      // 0d9: ldc2_w 3931578901615601300
      // 0dc: lload 3
      // 0dd: invokedynamic ä (Ljava/lang/Object;JJ)La/Pl; bsm=a/QW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e2: athrow
      // 0e3: aload 9
      // 0e5: ldc2_w 3929692731030215929
      // 0e8: lload 3
      // 0e9: invokedynamic ï (Ljava/lang/Object;JJ)La/Pk; bsm=a/QW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ee: ldc2_w 3930200308544570139
      // 0f1: lload 3
      // 0f2: invokedynamic ï (Ljava/lang/Object;JJ)Z bsm=a/QW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f7: ifne 127
      // 0fa: aload 0
      // 0fb: lload 5
      // 0fd: aload 9
      // 0ff: bipush 2
      // 100: anewarray 4
      // 103: dup_x1
      // 104: swap
      // 105: bipush 1
      // 106: swap
      // 107: aastore
      // 108: dup_x2
      // 109: dup_x2
      // 10a: pop
      // 10b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 10e: bipush 0
      // 10f: swap
      // 110: aastore
      // 111: ldc2_w 3929651256919814174
      // 114: lload 3
      // 115: invokedynamic ï (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/QW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11a: goto 127
      // 11d: ldc2_w 3931578901615601300
      // 120: lload 3
      // 121: invokedynamic ä (Ljava/lang/Object;JJ)La/Pl; bsm=a/QW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 126: athrow
      // 127: iinc 8 1
      // 12a: iload 7
      // 12c: ifne 030
      // 12f: return
      // try (45 -> 57): 58 a/Pl
      // try (47 -> 73): 74 a/Pl
      // try (78 -> 106): 107 a/Pl
      // try (111 -> 139): 140 a/Pl
   }

   private void M(Object[] param1) {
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
      // 004: checkcast java/lang/String
      // 007: astore 4
      // 009: dup
      // 00a: bipush 1
      // 00b: aaload
      // 00c: checkcast java/lang/Long
      // 00f: invokevirtual java/lang/Long.longValue ()J
      // 012: lstore 2
      // 013: dup
      // 014: bipush 0
      // 015: aaload
      // 016: checkcast a/OB
      // 019: astore 5
      // 01b: pop
      // 01c: getstatic a/QW.a J
      // 01f: lload 2
      // 020: lxor
      // 021: lstore 2
      // 022: lload 2
      // 023: dup2
      // 024: ldc2_w 115803473179559
      // 027: lxor
      // 028: lstore 6
      // 02a: pop2
      // 02b: ldc2_w 8687756985280178327
      // 02e: lload 2
      // 02f: invokedynamic ä (JJ)Z bsm=a/QW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 034: bipush 0
      // 035: istore 9
      // 037: istore 8
      // 039: iload 9
      // 03b: aload 5
      // 03d: ldc2_w 8687671888407900056
      // 040: lload 2
      // 041: invokedynamic ï (Ljava/lang/Object;JJ)I bsm=a/QW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 046: if_icmpge 11c
      // 049: aload 5
      // 04b: iload 9
      // 04d: ldc2_w 8687860237121865115
      // 050: lload 2
      // 051: invokedynamic ï (Ljava/lang/Object;IJJ)La/OB; bsm=a/QW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 056: astore 10
      // 058: iload 8
      // 05a: lconst_0
      // 05b: lload 2
      // 05c: lcmp
      // 05d: ifge 119
      // 060: ifne 117
      // 063: aload 0
      // 064: lconst_0
      // 065: lload 2
      // 066: lcmp
      // 067: ifgt 0ee
      // 06a: getfield a/QW.W I
      // 06d: aload 0
      // 06e: getfield a/QW.z [La/OB;
      // 071: arraylength
      // 072: if_icmpne 0b9
      // 075: goto 082
      // 078: ldc2_w 8689403068504123533
      // 07b: lload 2
      // 07c: invokedynamic ä (Ljava/lang/Object;JJ)La/Pl; bsm=a/QW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 081: athrow
      // 082: aload 0
      // 083: aload 0
      // 084: getfield a/QW.z [La/OB;
      // 087: bipush 2
      // 088: aload 0
      // 089: getfield a/QW.z [La/OB;
      // 08c: arraylength
      // 08d: imul
      // 08e: invokestatic java/util/Arrays.copyOf ([Ljava/lang/Object;I)[Ljava/lang/Object;
      // 091: checkcast [La/OB;
      // 094: putfield a/QW.z [La/OB;
      // 097: aload 0
      // 098: aload 0
      // 099: getfield a/QW.B [Ljava/lang/String;
      // 09c: bipush 2
      // 09d: aload 0
      // 09e: getfield a/QW.B [Ljava/lang/String;
      // 0a1: arraylength
      // 0a2: imul
      // 0a3: invokestatic java/util/Arrays.copyOf ([Ljava/lang/Object;I)[Ljava/lang/Object;
      // 0a6: checkcast [Ljava/lang/String;
      // 0a9: putfield a/QW.B [Ljava/lang/String;
      // 0ac: goto 0b9
      // 0af: ldc2_w 8689403068504123533
      // 0b2: lload 2
      // 0b3: invokedynamic ä (Ljava/lang/Object;JJ)La/Pl; bsm=a/QW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b8: athrow
      // 0b9: aload 10
      // 0bb: ldc2_w 8687645749674671094
      // 0be: lload 2
      // 0bf: invokedynamic ï (Ljava/lang/Object;JJ)La/C0; bsm=a/QW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c4: aload 4
      // 0c6: bipush 1
      // 0c7: ldc2_w 8687883585025183913
      // 0ca: lload 2
      // 0cb: invokedynamic ï (Ljava/lang/Object;Ljava/lang/Object;ZJJ)V bsm=a/QW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d0: aload 0
      // 0d1: getfield a/QW.z [La/OB;
      // 0d4: aload 0
      // 0d5: getfield a/QW.W I
      // 0d8: aload 10
      // 0da: aastore
      // 0db: aload 0
      // 0dc: getfield a/QW.B [Ljava/lang/String;
      // 0df: aload 0
      // 0e0: dup
      // 0e1: getfield a/QW.W I
      // 0e4: dup_x1
      // 0e5: bipush 1
      // 0e6: iadd
      // 0e7: putfield a/QW.W I
      // 0ea: aload 4
      // 0ec: aastore
      // 0ed: aload 0
      // 0ee: aload 10
      // 0f0: lload 6
      // 0f2: aload 4
      // 0f4: bipush 3
      // 0f5: anewarray 4
      // 0f8: dup_x1
      // 0f9: swap
      // 0fa: bipush 2
      // 0fb: swap
      // 0fc: aastore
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
      // 10b: ldc2_w 8688419505563649115
      // 10e: lload 2
      // 10f: invokedynamic ï (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/QW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 114: iinc 9 1
      // 117: iload 8
      // 119: ifeq 039
      // 11c: return
      // try (46 -> 62): 63 a/Pl
      // try (52 -> 89): 90 a/Pl
   }

   static {
      a();
      long var0 = a ^ 133482165544226L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[3];
      int var5 = 0;
      String var6 = "g\t¦Ë{Á\u009bÝî{\u0088\u009d®¿)B¶\u001f°ÿ£Ædf";
      int var7 = "g\t¦Ë{Á\u009bÝî{\u0088\u009d®¿)B¶\u001f°ÿ£Ædf".length();
      byte var4 = 0;

      do {
         int var10001 = var4;
         var4 += 8;
         byte[] var9 = var6.substring(var10001, var4).getBytes("ISO-8859-1");
         var10001 = var5++;
         long var10 = (var9[0] & 255L) << 56
            | (var9[1] & 255L) << 48
            | (var9[2] & 255L) << 40
            | (var9[3] & 255L) << 32
            | (var9[4] & 255L) << 24
            | (var9[5] & 255L) << 16
            | (var9[6] & 255L) << 8
            | var9[7] & 255L;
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
         long var10004 = (var12[0] & 255L) << 56
            | (var12[1] & 255L) << 48
            | (var12[2] & 255L) << 40
            | (var12[3] & 255L) << 32
            | (var12[4] & 255L) << 24
            | (var12[5] & 255L) << 16
            | (var12[6] & 255L) << 8
            | var12[7] & 255L;
         byte var14 = -1;
         var8[var10001] = var10004;
      } while (var4 < var7);

      b = var8;
      c = new ConcurrentHashMap();
      t = a<"f">(3504, var0 ^ 438458137957934514L);
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 32389;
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
         throw new RuntimeException("a/QW", var15);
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
         throw new RuntimeException("a/QW" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 36;
         case 1 -> 9;
         case 2 -> 47;
         case 3 -> 37;
         case 4 -> 27;
         case 5 -> 46;
         case 6 -> 63;
         case 7 -> 35;
         case 8 -> 59;
         case 9 -> 31;
         case 10 -> 1;
         case 11 -> 11;
         case 12 -> 6;
         case 13 -> 29;
         case 14 -> 54;
         case 15 -> 42;
         case 16 -> 32;
         case 17 -> 51;
         case 18 -> 7;
         case 19 -> 50;
         case 20 -> 34;
         case 21 -> 4;
         case 22 -> 58;
         case 23 -> 61;
         case 24 -> 44;
         case 25 -> 20;
         case 26 -> 48;
         case 27 -> 57;
         case 28 -> 33;
         case 29 -> 17;
         case 30 -> 38;
         case 31 -> 0;
         case 32 -> 45;
         case 33 -> 3;
         case 34 -> 10;
         case 35 -> 2;
         case 36 -> 12;
         case 37 -> 21;
         case 38 -> 39;
         case 39 -> 28;
         case 40 -> 40;
         case 41 -> 62;
         case 42 -> 49;
         case 43 -> 41;
         case 44 -> 53;
         case 45 -> 23;
         case 46 -> 52;
         case 47 -> 25;
         case 48 -> 14;
         case 49 -> 8;
         case 50 -> 13;
         case 51 -> 15;
         case 52 -> 56;
         case 53 -> 18;
         case 54 -> 19;
         case 55 -> 5;
         case 56 -> 60;
         case 57 -> 26;
         case 58 -> 16;
         case 59 -> 30;
         case 60 -> 43;
         case 61 -> 55;
         case 62 -> 22;
         default -> 24;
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

   private static void a() {
      e[0] = "\u001e/|g";
      e[1] = "ys0V";
      e[2] = "\u0016b;?";
      e[3] = int.class;
      f[3] = "java/lang/Integer";
      e[4] = "\u007fm\b7\nf\nM\u00038\u001b)kC\b3\u001fs\u001f";
      e[5] = void.class;
      f[5] = "java/lang/Void";
      e[6] = "\u00193B6";
      e[7] = "\u0016)\u0002\u0011";
      e[8] = "\u0019H\u000bw";
      e[9] = "*\u0006?|R";
      e[10] = boolean.class;
      f[10] = "java/lang/Boolean";
      e[11] = "}]e#lvvRtl\u0011neU}%";
      e[12] = ")\f C7w\\,+L&8=\" G\"bI";
      e[13] = "`\u0005\u0001XBD\u0015%\nWS\u000bt+\u0001\\WQ\u0000";
      e[14] = "nY/?\u0010,eV>pq\"n]:*";
      e[15] = "sf\u001dL2\u001f&5R}gva5\u001d\u001epIk8O}u\u0019'9^B\u007f\u0014uZ";
      e[16] = "x\u0019\tIM5wH@Ns\u001fFFY\u0013N3y\u0012J\u0004\u0002U";
      e[17] = "7\u000e\u001f?=nb\bW&B\u0015\u000eW\u001ag.=i\u000bC*$V7\u000e\u001f?=nb\bW&B";
      e[18] = "t.\u007f2Pj1fi\"+YJ)|/Zx.t|3\u0012\u0007uwasM8!dv?+;pd?-Em qjN";
      e[19] = "\u0006]S'JbS\u000e\u001c\u0016/\u000b^Q\u0013*\u0013gQZ\u000erv7U\u0013Wu\u0018a\u0005\u0006\u0002\u0016";
      e[20] = "\b\u0000\u000bM9_]\u0006CTF\u00041_K\u0014x\u0003V\b@S}g";
      e[21] = "@A\u000b\u000f6\r\u0000\u0018\b\u001e\f\f}FP\u0001cF\f\u0006\t\u0002r";
      e[22] = "fh\u0010\u000b?\u00153nX\u0012@__5\u0011\u0017<V2pY\u0001,-";
      e[23] = "&06Q^8s6~H!p\u001fi3\tMkx5jDG\u0000";
      e[24] = "|\u001ececZsO*b]PBA3?`\\}\u0015 (,:";
      e[25] = "h'E\tQ[=t\n8(20+\u0005\u0004\b^? \u0018\\m\u000e;iA[\u0003Xk|\u00148";
      e[26] = "=\u0002ei\u001dzxJsyfg\u0003\u0007&t\t-rG\u007fw\u0018\u0017<[{(\u0000(hHldf+9H%v\b}i]p\u0015";
      e[27] = "`X:l1f7S}iUB\\\u001eg5hgcJt\"$\u0001";
      e[28] = "[m\u001bT1h\u000e>Tep\u0001\u0003a[Yhm\fjF\u0001\r=\b#\u001f\u0006ckX6Je";
      e[29] = ";`\u0017D\u000b\u0005nf_]td\u0002:M\u0018\u0011B:oKP\b=";
      e[30] = "_\u0018iIv:\b\u0013.L\u0012\u0002c^/\u0016c\"\u0007\u0003/\n+]";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4], false, QW.class.getClassLoader());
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
            var12 = b(1013053667767015L, 0L);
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
            var23 = b(1013053667767015L, 0L);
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
            var23 = b(1013053667767015L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'M' && var8 != 217 && var8 != 'X' && var8 != 208) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 239) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 228) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'M') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 217) {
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
         throw new RuntimeException("a/QW" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
