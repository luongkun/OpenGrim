package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Objects;
import native.Loader;
import org.jspecify.annotations.Nullable;

public class ov {
   private static iq[] K;
   private static boolean[] G;
   private static boolean[] D;
   private static boolean[] C;
   private static boolean[] i;
   private static byte U;
   private static byte I;
   private static byte u;
   private static int z;
   private final WV T;
   private final byte[] F;
   private final lz[] X;
   private static long a;
   private static Object[] b;
   private static String[] c;

   public ov(WV var1) {
      this.F = new byte[z];
      this.X = new lz[z];
      this.T = Objects.requireNonNull(var1, null);
   }

   public @Nullable C0K Y(CEs var1, wX var2, i9 var3) {
      long var4 = a ^ 56151341507125L;
      return a<"à">(this, var1, a<"à">(var1, -4096846614969528900L, var4), var2, var3, -4097207720034236006L, var4);
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public @Nullable C0K O(CEs var1, mz var2, wX var3, i9 var4) {
      long var5 = a ^ 60144482290844L;
      long var7 = var5 ^ 99686655413557L;
      i9 var10 = a<"D">(var4, -1618734825917189617L, var5);
      String[] var10000 = a<"D">(-1615161886669852626L, var5);
      C01 var11 = (C01)a<"à">(
         a<"D">(var1, -1616889876670825597L, var5),
         a<"à">(
            a<"à">(a<"D">(-1614841526240802127L, var5), -1617585655189651970L, var5), a<"à">(var10, -1616028600203059065L, var5), -1615085312429292147L, var5
         ),
         -1617723712397974781L,
         var5
      );
      String[] var9 = var10000;

      label51: {
         label43: {
            try {
               var17 = var11;
               if (var9 != null) {
                  break label43;
               }

               if (var11 == null) {
                  break label51;
               }
            } catch (Pl var16) {
               throw a<"D">(var16, -1616948818156887083L, var5);
            }

            var17 = var11;
         }

         try {
            if (a<"à">(var17, -1616112094196275179L, var5)) {
               break label51;
            }
         } catch (Pl var15) {
            throw a<"D">(var15, -1616948818156887083L, var5);
         }

         Cc var12 = this.x(new Object[]{var1, var2, var7, var3, var10, a<"à">(var11, -1621046370072195381L, var5)});

         try {
            if (var12 == null) {
               return null;
            }
         } catch (Pl var14) {
            throw a<"D">(var14, -1616948818156887083L, var5);
         }

         return new C0K(
            a<"à">(var3, -1618090852448236529L, var5), a<"à">(var12, -1617331049406280996L, var5), var10, a<"à">(var12, -1620999153711846661L, var5), var11
         );
      }

      try {
         return null;
      } catch (Pl var13) {
         throw a<"D">(var13, -1616948818156887083L, var5);
      }
   }

   public boolean J(CEs param1, mz param2, wX param3, i9 param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/ov.a J
      // 03: ldc2_w 73316511444120
      // 06: lxor
      // 07: lstore 5
      // 09: lload 5
      // 0b: dup2
      // 0c: ldc2_w 51364414696753
      // 0f: lxor
      // 10: lstore 7
      // 12: dup2
      // 13: ldc2_w 92433867495672
      // 16: lxor
      // 17: lstore 9
      // 19: pop2
      // 1a: aload 4
      // 1c: ldc2_w -8535045469414845941
      // 1f: lload 5
      // 21: invokedynamic D (Ljava/lang/Object;JJ)La/i9; bsm=a/ov.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26: astore 11
      // 28: aload 1
      // 29: ldc2_w -8533588825216095563
      // 2c: lload 5
      // 2e: invokedynamic D (JJ)La/ia; bsm=a/ov.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33: ldc2_w -8536192149094834694
      // 36: lload 5
      // 38: invokedynamic à (Ljava/lang/Object;JJ)La/CE3; bsm=a/ov.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d: aload 11
      // 3f: ldc2_w -8532418511885565821
      // 42: lload 5
      // 44: invokedynamic à (Ljava/lang/Object;JJ)La/CNM; bsm=a/ov.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49: ldc2_w -8533647937338743415
      // 4c: lload 5
      // 4e: invokedynamic à (Ljava/lang/Object;Ljava/lang/Object;JJ)La/CNH; bsm=a/ov.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 53: lload 9
      // 55: bipush 3
      // 56: anewarray 4
      // 59: dup_x2
      // 5a: dup_x2
      // 5b: pop
      // 5c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 5f: bipush 2
      // 60: swap
      // 61: aastore
      // 62: dup_x1
      // 63: swap
      // 64: bipush 1
      // 65: swap
      // 66: aastore
      // 67: dup_x1
      // 68: swap
      // 69: bipush 0
      // 6a: swap
      // 6b: aastore
      // 6c: invokestatic a/ov.s ([Ljava/lang/Object;)La/Pg;
      // 6f: astore 12
      // 71: aload 12
      // 73: ifnull ca
      // 76: aload 0
      // 77: aload 1
      // 78: aload 2
      // 79: lload 7
      // 7b: aload 3
      // 7c: aload 11
      // 7e: aload 12
      // 80: bipush 6
      // 82: anewarray 4
      // 85: dup_x1
      // 86: swap
      // 87: bipush 5
      // 88: swap
      // 89: aastore
      // 8a: dup_x1
      // 8b: swap
      // 8c: bipush 4
      // 8d: swap
      // 8e: aastore
      // 8f: dup_x1
      // 90: swap
      // 91: bipush 3
      // 92: swap
      // 93: aastore
      // 94: dup_x2
      // 95: dup_x2
      // 96: pop
      // 97: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 9a: bipush 2
      // 9b: swap
      // 9c: aastore
      // 9d: dup_x1
      // 9e: swap
      // 9f: bipush 1
      // a0: swap
      // a1: aastore
      // a2: dup_x1
      // a3: swap
      // a4: bipush 0
      // a5: swap
      // a6: aastore
      // a7: invokevirtual a/ov.x ([Ljava/lang/Object;)La/Cc;
      // aa: ifnull ca
      // ad: goto bb
      // b0: ldc2_w -8535722618083671087
      // b3: lload 5
      // b5: invokedynamic D (Ljava/lang/Object;JJ)La/Pl; bsm=a/ov.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ba: athrow
      // bb: bipush 1
      // bc: goto cb
      // bf: ldc2_w -8535722618083671087
      // c2: lload 5
      // c4: invokedynamic D (Ljava/lang/Object;JJ)La/Pl; bsm=a/ov.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c9: athrow
      // ca: bipush 0
      // cb: ireturn
      // try (55 -> 100): 101 a/Pl
      // try (57 -> 107): 107 a/Pl
   }

   private native @Nullable Cc x(Object[] var1);

   public static boolean C(CEs var0, wX var1) {
      long var2 = a ^ 18306664218817L;
      return a<"à">(a<"à">(var0, -6498697932230080443L, var2), new W5(var1), -6498923819859895910L, var2);
   }

   private static native @Nullable Pg s(Object[] var0);

   public static native boolean L(bf var0, wX var1);

   public native boolean I(CEs var1, C0K var2, yX var3);

   private @Nullable Cc e(Object[] param1) {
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
      // 004: checkcast a/Rb
      // 007: astore 2
      // 008: dup
      // 009: bipush 1
      // 00a: aaload
      // 00b: checkcast java/lang/Long
      // 00e: invokevirtual java/lang/Long.longValue ()J
      // 011: lstore 3
      // 012: dup
      // 013: bipush 2
      // 014: aaload
      // 015: checkcast java/util/function/BiPredicate
      // 018: astore 5
      // 01a: pop
      // 01b: getstatic a/ov.a J
      // 01e: lload 3
      // 01f: lxor
      // 020: lstore 3
      // 021: lload 3
      // 022: dup2
      // 023: ldc2_w 85218462052081
      // 026: lxor
      // 027: lstore 6
      // 029: dup2
      // 02a: ldc2_w 46577349588079
      // 02d: lxor
      // 02e: lstore 8
      // 030: dup2
      // 031: ldc2_w 74053861339672
      // 034: lxor
      // 035: lstore 10
      // 037: pop2
      // 038: aload 2
      // 039: invokevirtual a/Rb.oH ()La/il;
      // 03c: astore 13
      // 03e: ldc2_w 3443838420296005233
      // 041: lload 3
      // 042: invokedynamic D (JJ)[Ljava/lang/String; bsm=a/ov.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 047: aload 2
      // 048: invokevirtual a/Rb.LC ()La/wX;
      // 04b: astore 14
      // 04d: astore 12
      // 04f: aload 2
      // 050: invokevirtual a/Rb.ms ()La/CEs;
      // 053: ldc2_w 3449564046159635479
      // 056: lload 3
      // 057: invokedynamic à (Ljava/lang/Object;JJ)Z bsm=a/ov.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05c: istore 15
      // 05e: aload 13
      // 060: aload 14
      // 062: ldc2_w 3449642609563785895
      // 065: lload 3
      // 066: invokedynamic à (Ljava/lang/Object;Ljava/lang/Object;JJ)La/i9; bsm=a/ov.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06b: aload 13
      // 06d: aload 14
      // 06f: ldc2_w 3446542294172605291
      // 072: lload 3
      // 073: invokedynamic à (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)La/Kr; bsm=a/ov.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 078: ldc2_w 3446796922187987291
      // 07b: lload 3
      // 07c: invokedynamic à (Ljava/lang/Object;JJ)Z bsm=a/ov.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 081: aload 12
      // 083: ifnonnull 097
      // 086: ifne 09a
      // 089: goto 096
      // 08c: ldc2_w 3445327947846362506
      // 08f: lload 3
      // 090: invokedynamic D (Ljava/lang/Object;JJ)La/Pl; bsm=a/ov.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 095: athrow
      // 096: bipush 1
      // 097: goto 09b
      // 09a: bipush 0
      // 09b: istore 16
      // 09d: lload 6
      // 09f: aload 13
      // 0a1: aload 14
      // 0a3: aload 14
      // 0a5: iload 15
      // 0a7: bipush 5
      // 0a8: anewarray 4
      // 0ab: dup_x1
      // 0ac: swap
      // 0ad: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 0b0: bipush 4
      // 0b1: swap
      // 0b2: aastore
      // 0b3: dup_x1
      // 0b4: swap
      // 0b5: bipush 3
      // 0b6: swap
      // 0b7: aastore
      // 0b8: dup_x1
      // 0b9: swap
      // 0ba: bipush 2
      // 0bb: swap
      // 0bc: aastore
      // 0bd: dup_x1
      // 0be: swap
      // 0bf: bipush 1
      // 0c0: swap
      // 0c1: aastore
      // 0c2: dup_x2
      // 0c3: dup_x2
      // 0c4: pop
      // 0c5: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0c8: bipush 0
      // 0c9: swap
      // 0ca: aastore
      // 0cb: invokestatic a/ov.Z ([Ljava/lang/Object;)[Z
      // 0ce: astore 17
      // 0d0: bipush 0
      // 0d1: istore 18
      // 0d3: getstatic a/ov.K [La/iq;
      // 0d6: astore 19
      // 0d8: aload 19
      // 0da: arraylength
      // 0db: istore 20
      // 0dd: bipush 0
      // 0de: istore 21
      // 0e0: iload 21
      // 0e2: iload 20
      // 0e4: if_icmpge 2f2
      // 0e7: aload 19
      // 0e9: iload 21
      // 0eb: aaload
      // 0ec: astore 22
      // 0ee: aload 14
      // 0f0: aload 22
      // 0f2: ldc2_w 3447360116412892811
      // 0f5: lload 3
      // 0f6: invokedynamic à (Ljava/lang/Object;Ljava/lang/Object;JJ)La/wX; bsm=a/ov.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fb: astore 23
      // 0fd: aload 13
      // 0ff: aload 23
      // 101: ldc2_w 3443485163849679618
      // 104: lload 3
      // 105: invokedynamic D (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/ov.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10a: istore 24
      // 10c: lload 6
      // 10e: aload 13
      // 110: aload 23
      // 112: aload 14
      // 114: iload 15
      // 116: bipush 5
      // 117: anewarray 4
      // 11a: dup_x1
      // 11b: swap
      // 11c: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 11f: bipush 4
      // 120: swap
      // 121: aastore
      // 122: dup_x1
      // 123: swap
      // 124: bipush 3
      // 125: swap
      // 126: aastore
      // 127: dup_x1
      // 128: swap
      // 129: bipush 2
      // 12a: swap
      // 12b: aastore
      // 12c: dup_x1
      // 12d: swap
      // 12e: bipush 1
      // 12f: swap
      // 130: aastore
      // 131: dup_x2
      // 132: dup_x2
      // 133: pop
      // 134: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 137: bipush 0
      // 138: swap
      // 139: aastore
      // 13a: invokestatic a/ov.Z ([Ljava/lang/Object;)[Z
      // 13d: astore 25
      // 13f: lload 10
      // 141: aload 13
      // 143: aload 23
      // 145: aload 22
      // 147: ldc2_w 3447129969338493129
      // 14a: lload 3
      // 14b: invokedynamic à (Ljava/lang/Object;JJ)La/iq; bsm=a/ov.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 150: bipush 4
      // 151: anewarray 4
      // 154: dup_x1
      // 155: swap
      // 156: bipush 3
      // 157: swap
      // 158: aastore
      // 159: dup_x1
      // 15a: swap
      // 15b: bipush 2
      // 15c: swap
      // 15d: aastore
      // 15e: dup_x1
      // 15f: swap
      // 160: bipush 1
      // 161: swap
      // 162: aastore
      // 163: dup_x2
      // 164: dup_x2
      // 165: pop
      // 166: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 169: bipush 0
      // 16a: swap
      // 16b: aastore
      // 16c: ldc2_w 3443989747107164646
      // 16f: lload 3
      // 170: invokedynamic D (Ljava/lang/Object;JJ)La/CPd; bsm=a/ov.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 175: astore 26
      // 177: lload 10
      // 179: aload 13
      // 17b: aload 14
      // 17d: aload 22
      // 17f: bipush 4
      // 180: anewarray 4
      // 183: dup_x1
      // 184: swap
      // 185: bipush 3
      // 186: swap
      // 187: aastore
      // 188: dup_x1
      // 189: swap
      // 18a: bipush 2
      // 18b: swap
      // 18c: aastore
      // 18d: dup_x1
      // 18e: swap
      // 18f: bipush 1
      // 190: swap
      // 191: aastore
      // 192: dup_x2
      // 193: dup_x2
      // 194: pop
      // 195: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 198: bipush 0
      // 199: swap
      // 19a: aastore
      // 19b: ldc2_w 3443989747107164646
      // 19e: lload 3
      // 19f: invokedynamic D (Ljava/lang/Object;JJ)La/CPd; bsm=a/ov.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a4: astore 27
      // 1a6: bipush 0
      // 1a7: istore 28
      // 1a9: iload 28
      // 1ab: bipush 4
      // 1ac: if_icmpge 2e2
      // 1af: aload 12
      // 1b1: lload 3
      // 1b2: lconst_1
      // 1b3: lcmp
      // 1b4: iflt 2ef
      // 1b7: ifnonnull 2ed
      // 1ba: iload 24
      // 1bc: aload 12
      // 1be: ifnonnull 259
      // 1c1: goto 1ce
      // 1c4: ldc2_w 3445327947846362506
      // 1c7: lload 3
      // 1c8: invokedynamic D (Ljava/lang/Object;JJ)La/Pl; bsm=a/ov.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cd: athrow
      // 1ce: ifeq 257
      // 1d1: goto 1de
      // 1d4: ldc2_w 3445327947846362506
      // 1d7: lload 3
      // 1d8: invokedynamic D (Ljava/lang/Object;JJ)La/Pl; bsm=a/ov.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1dd: athrow
      // 1de: new a/lz
      // 1e1: dup
      // 1e2: aload 26
      // 1e4: iload 28
      // 1e6: ldc2_w 3447196875028998050
      // 1e9: lload 3
      // 1ea: invokedynamic à (Ljava/lang/Object;IJJ)La/mz; bsm=a/ov.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ef: aload 22
      // 1f1: ldc2_w 3447129969338493129
      // 1f4: lload 3
      // 1f5: invokedynamic à (Ljava/lang/Object;JJ)La/iq; bsm=a/ov.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fa: aload 23
      // 1fc: bipush 0
      // 1fd: invokespecial a/lz.<init> (La/mz;La/iq;La/wX;Z)V
      // 200: astore 29
      // 202: aload 0
      // 203: aload 2
      // 204: lload 8
      // 206: aload 29
      // 208: iload 18
      // 20a: aload 25
      // 20c: aload 5
      // 20e: bipush 6
      // 210: anewarray 4
      // 213: dup_x1
      // 214: swap
      // 215: bipush 5
      // 216: swap
      // 217: aastore
      // 218: dup_x1
      // 219: swap
      // 21a: bipush 4
      // 21b: swap
      // 21c: aastore
      // 21d: dup_x1
      // 21e: swap
      // 21f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 222: bipush 3
      // 223: swap
      // 224: aastore
      // 225: dup_x1
      // 226: swap
      // 227: bipush 2
      // 228: swap
      // 229: aastore
      // 22a: dup_x2
      // 22b: dup_x2
      // 22c: pop
      // 22d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 230: bipush 1
      // 231: swap
      // 232: aastore
      // 233: dup_x1
      // 234: swap
      // 235: bipush 0
      // 236: swap
      // 237: aastore
      // 238: invokevirtual a/ov.p ([Ljava/lang/Object;)La/Cc;
      // 23b: astore 30
      // 23d: aload 30
      // 23f: aload 12
      // 241: ifnonnull 256
      // 244: ifnull 257
      // 247: goto 254
      // 24a: ldc2_w 3445327947846362506
      // 24d: lload 3
      // 24e: invokedynamic D (Ljava/lang/Object;JJ)La/Pl; bsm=a/ov.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 253: athrow
      // 254: aload 30
      // 256: areturn
      // 257: iload 16
      // 259: ifeq 2d7
      // 25c: new a/lz
      // 25f: dup
      // 260: aload 27
      // 262: iload 28
      // 264: ldc2_w 3447196875028998050
      // 267: lload 3
      // 268: invokedynamic à (Ljava/lang/Object;IJJ)La/mz; bsm=a/ov.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26d: aload 22
      // 26f: aload 14
      // 271: bipush 0
      // 272: invokespecial a/lz.<init> (La/mz;La/iq;La/wX;Z)V
      // 275: astore 29
      // 277: aload 12
      // 279: lconst_1
      // 27a: lload 3
      // 27b: lcmp
      // 27c: ifge 2df
      // 27f: ifnonnull 2dd
      // 282: aload 0
      // 283: aload 2
      // 284: lload 8
      // 286: aload 29
      // 288: iload 18
      // 28a: bipush 1
      // 28b: iadd
      // 28c: aload 17
      // 28e: aload 5
      // 290: bipush 6
      // 292: anewarray 4
      // 295: dup_x1
      // 296: swap
      // 297: bipush 5
      // 298: swap
      // 299: aastore
      // 29a: dup_x1
      // 29b: swap
      // 29c: bipush 4
      // 29d: swap
      // 29e: aastore
      // 29f: dup_x1
      // 2a0: swap
      // 2a1: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 2a4: bipush 3
      // 2a5: swap
      // 2a6: aastore
      // 2a7: dup_x1
      // 2a8: swap
      // 2a9: bipush 2
      // 2aa: swap
      // 2ab: aastore
      // 2ac: dup_x2
      // 2ad: dup_x2
      // 2ae: pop
      // 2af: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2b2: bipush 1
      // 2b3: swap
      // 2b4: aastore
      // 2b5: dup_x1
      // 2b6: swap
      // 2b7: bipush 0
      // 2b8: swap
      // 2b9: aastore
      // 2ba: invokevirtual a/ov.p ([Ljava/lang/Object;)La/Cc;
      // 2bd: astore 30
      // 2bf: lconst_1
      // 2c0: lload 3
      // 2c1: lcmp
      // 2c2: ifge 2da
      // 2c5: aload 30
      // 2c7: ifnull 2d7
      // 2ca: aload 30
      // 2cc: areturn
      // 2cd: ldc2_w 3445327947846362506
      // 2d0: lload 3
      // 2d1: invokedynamic D (Ljava/lang/Object;JJ)La/Pl; bsm=a/ov.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d6: athrow
      // 2d7: iinc 28 1
      // 2da: iinc 18 2
      // 2dd: aload 12
      // 2df: ifnull 1a9
      // 2e2: ldc2_w -6360352081818387634
      // 2e5: lload 3
      // 2e6: lcmp
      // 2e7: ifgt 1af
      // 2ea: iinc 21 1
      // 2ed: aload 12
      // 2ef: ifnull 0e0
      // 2f2: aconst_null
      // 2f3: areturn
      // try (52 -> 68): 69 a/Pl
      // try (251 -> 260): 261 a/Pl
      // try (257 -> 266): 267 a/Pl
      // try (330 -> 334): 335 a/Pl
      // try (411 -> 415): 415 a/Pl
   }

   private native @Nullable Cc p(Object[] var1);

   private native boolean L(Object[] var1);

   private native @Nullable lz k(Object[] var1);

   private native @Nullable i9 q(Object[] var1);

   private static native boolean[] Z(Object[] var0);

   static {
      Loader.initClass(ov.class);
      _9b60b1b9a35c0faeb2609cd32fff6cdc();
   }

   private static native Pl a(Pl var0);

   private static native int a(long var0, long var2);

   private static native void a();

   private static native Class b(long var0, long var2);

   private static native Field a(Class var0, String var1, Class var2);

   private static native Field b(Class var0, String var1, Class var2);

   private static native Field c(long var0, long var2);

   private static native Method a(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method b(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method d(long var0, long var2);

   private static native MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6);

   private static native Object a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4);

   private static native CallSite a(Lookup var0, String var1, MethodType var2);

   private static native void _9b60b1b9a35c0faeb2609cd32fff6cdc();
}
