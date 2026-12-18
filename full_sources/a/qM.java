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
import org.jspecify.annotations.Nullable;

public class qM extends OB {
   public final Mo xU;
   public final MW<@Nullable nB> xu;
   public final Mo xk;
   public final Mo x_;
   public final M8 xy;
   public final Mo xO;
   public final fz xp;
   private final Tj xc;
   private final Ra x1;
   private static final long ab = odd.JI(MethodHandles.lookup().lookupClass());
   private static final Object[] bb = new Object[51];
   private static final String[] db = new String[51];

   public qM() {
      long var1 = ab ^ 136034409424047L;
      super();
      this.xU = new Mo(this, 0, b<"D">(-66570668529971649L, var1));
      this.xu = new MW<>(this, null, b<"D">(-66143513772990140L, var1));
      b<"Ç">(-65376093749177397L, var1);
      this.xk = new Mo(this, nB.v, b<"D">(-66143513772990140L, var1));
      this.x_ = new Mo(this, 1, b<"D">(-66143513772990140L, var1));
      this.xy = new M8(this, false, b<"D">(-66143513772990140L, var1));
      this.xO = new Mo(this, 0, b<"D">(-66143513772990140L, var1));
      this.xp = new fz();

      try {
         this.xc = new Tj(this);
         this.x1 = new Ra(0.0F, 0.0F, 0.0F, 0.0F);
         if (!b<"Ç">(-66372972806662787L, var1)) {
            b<"Ç">(new int[1], -65370482704206975L, var1);
         }
      } catch (Pl var4) {
         throw b<"Ç">(var4, -65738515649168569L, var1);
      }
   }

   void M(Object[] var1) {
      int var5 = (Integer)var1[2];
      int var2 = (Integer)var1[4];
      int var6 = (Integer)var1[3];
      long var7 = ((long)var5 << 48 | (long)var6 << 32 >>> 16 | (long)var2 << 48 >>> 48) ^ ab;
      b<"a">(this.x1, 0.0F, 0.0F, (Float)var1[0], (Float)var1[1], -6661032710851337397L, var7);
   }

   @Override
   protected void I(float param1, float param2, float param3, float param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/qM.ab J
      // 003: ldc2_w 4291069860260
      // 006: lxor
      // 007: lstore 5
      // 009: ldc2_w -9071159401203601728
      // 00c: lload 5
      // 00e: invokedynamic Ç (JJ)[I bsm=a/qM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 013: aload 0
      // 014: getfield a/qM.xu La/MW;
      // 017: ldc2_w -9070299531154315993
      // 01a: lload 5
      // 01c: invokedynamic a (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=a/qM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 021: checkcast a/nB
      // 024: astore 8
      // 026: astore 7
      // 028: aload 8
      // 02a: aload 7
      // 02c: ifnull 051
      // 02f: ifnonnull 04f
      // 032: goto 040
      // 035: ldc2_w -9071081477386795444
      // 038: lload 5
      // 03a: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/qM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03f: athrow
      // 040: aconst_null
      // 041: goto 058
      // 044: ldc2_w -9071081477386795444
      // 047: lload 5
      // 049: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/qM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04e: athrow
      // 04f: aload 8
      // 051: bipush 0
      // 052: anewarray 158
      // 055: invokevirtual a/nB.S ([Ljava/lang/Object;)La/x5;
      // 058: astore 9
      // 05a: aload 9
      // 05c: aload 7
      // 05e: ifnull 0a6
      // 061: instanceof a/R0
      // 064: ifeq 096
      // 067: goto 075
      // 06a: ldc2_w -9071081477386795444
      // 06d: lload 5
      // 06f: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/qM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 074: athrow
      // 075: aload 0
      // 076: fload 2
      // 077: fload 4
      // 079: ldc2_w -9070875511640475086
      // 07c: lload 5
      // 07e: invokedynamic a (Ljava/lang/Object;FFJJ)V bsm=a/qM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 083: aload 7
      // 085: ifnonnull 1f4
      // 088: goto 096
      // 08b: ldc2_w -9071081477386795444
      // 08e: lload 5
      // 090: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/qM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 095: athrow
      // 096: aload 9
      // 098: goto 0a6
      // 09b: ldc2_w -9071081477386795444
      // 09e: lload 5
      // 0a0: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/qM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a5: athrow
      // 0a6: aload 7
      // 0a8: ifnull 16e
      // 0ab: instanceof a/eV
      // 0ae: ifeq 15e
      // 0b1: goto 0bf
      // 0b4: ldc2_w -9071081477386795444
      // 0b7: lload 5
      // 0b9: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/qM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0be: athrow
      // 0bf: aload 9
      // 0c1: checkcast a/eV
      // 0c4: astore 10
      // 0c6: aload 7
      // 0c8: aload 10
      // 0ca: aconst_null
      // 0cb: aload 0
      // 0cc: getfield a/qM.x1 La/Ra;
      // 0cf: aconst_null
      // 0d0: bipush 1
      // 0d1: ldc2_w -9073799813698083385
      // 0d4: lload 5
      // 0d6: invokedynamic a (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;ZJJ)F bsm=a/qM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0db: fstore 12
      // 0dd: aload 0
      // 0de: getfield a/qM.xk La/Mo;
      // 0e1: ldc2_w -9070927234940309353
      // 0e4: lload 5
      // 0e6: invokedynamic a (Ljava/lang/Object;JJ)I bsm=a/qM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0eb: istore 13
      // 0ed: ifnull 138
      // 0f0: iload 13
      // 0f2: getstatic a/nB.v I
      // 0f5: if_icmpeq 11c
      // 0f8: goto 106
      // 0fb: ldc2_w -9071081477386795444
      // 0fe: lload 5
      // 100: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/qM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 105: athrow
      // 106: iload 13
      // 108: getstatic a/nB.o I
      // 10b: if_icmpne 13d
      // 10e: goto 11c
      // 111: ldc2_w -9071081477386795444
      // 114: lload 5
      // 116: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/qM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11b: athrow
      // 11c: aload 0
      // 11d: fload 1
      // 11e: fload 12
      // 120: ldc2_w -9070875511640475086
      // 123: lload 5
      // 125: invokedynamic a (Ljava/lang/Object;FFJJ)V bsm=a/qM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12a: goto 138
      // 12d: ldc2_w -9071081477386795444
      // 130: lload 5
      // 132: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/qM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 137: athrow
      // 138: aload 7
      // 13a: ifnonnull 159
      // 13d: aload 0
      // 13e: fload 12
      // 140: fload 3
      // 141: ldc2_w -9070875511640475086
      // 144: lload 5
      // 146: invokedynamic a (Ljava/lang/Object;FFJJ)V bsm=a/qM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14b: goto 159
      // 14e: ldc2_w -9071081477386795444
      // 151: lload 5
      // 153: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/qM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 158: athrow
      // 159: aload 7
      // 15b: ifnonnull 1f4
      // 15e: aload 9
      // 160: goto 16e
      // 163: ldc2_w -9071081477386795444
      // 166: lload 5
      // 168: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/qM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16d: athrow
      // 16e: aload 7
      // 170: ifnull 197
      // 173: instanceof a/C1
      // 176: ifeq 1d9
      // 179: goto 187
      // 17c: ldc2_w -9071081477386795444
      // 17f: lload 5
      // 181: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/qM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 186: athrow
      // 187: aload 9
      // 189: goto 197
      // 18c: ldc2_w -9071081477386795444
      // 18f: lload 5
      // 191: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/qM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 196: athrow
      // 197: checkcast a/C1
      // 19a: astore 11
      // 19c: aload 7
      // 19e: aload 11
      // 1a0: aconst_null
      // 1a1: aload 0
      // 1a2: getfield a/qM.x1 La/Ra;
      // 1a5: aconst_null
      // 1a6: bipush 1
      // 1a7: ldc2_w -9071240132825898897
      // 1aa: lload 5
      // 1ac: invokedynamic a (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;ZJJ)La/eX; bsm=a/qM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b1: astore 12
      // 1b3: aload 0
      // 1b4: aload 12
      // 1b6: ldc2_w -9074045150525668589
      // 1b9: lload 5
      // 1bb: invokedynamic e (Ljava/lang/Object;JJ)F bsm=a/qM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c0: aload 12
      // 1c2: ldc2_w -9073725935630009208
      // 1c5: lload 5
      // 1c7: invokedynamic e (Ljava/lang/Object;JJ)F bsm=a/qM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cc: ldc2_w -9070875511640475086
      // 1cf: lload 5
      // 1d1: invokedynamic a (Ljava/lang/Object;FFJJ)V bsm=a/qM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d6: ifnonnull 1f4
      // 1d9: aload 0
      // 1da: fconst_0
      // 1db: fconst_0
      // 1dc: ldc2_w -9070875511640475086
      // 1df: lload 5
      // 1e1: invokedynamic a (Ljava/lang/Object;FFJJ)V bsm=a/qM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e6: goto 1f4
      // 1e9: ldc2_w -9071081477386795444
      // 1ec: lload 5
      // 1ee: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/qM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f3: athrow
      // 1f4: return
      // try (15 -> 19): 20 a/Pl
      // try (18 -> 26): 26 a/Pl
      // try (35 -> 40): 41 a/Pl
      // try (38 -> 53): 54 a/Pl
      // try (45 -> 59): 60 a/Pl
      // try (64 -> 68): 69 a/Pl
      // try (93 -> 97): 98 a/Pl
      // try (94 -> 105): 106 a/Pl
      // try (102 -> 116): 117 a/Pl
      // try (121 -> 129): 130 a/Pl
      // try (134 -> 137): 138 a/Pl
      // try (142 -> 146): 147 a/Pl
      // try (144 -> 152): 153 a/Pl
      // try (170 -> 189): 190 a/Pl
   }

   @Override
   public void A(KN var1) {
      long var2 = ab ^ 43011581147717L;

      try {
         if (b<"a">(this.xu, -6773705916759570746L, var2) != null) {
            b<"a">(
               var1,
               this.xc,
               0.0F,
               0.0F,
               b<"a">(this, -6773788318055139647L, var2),
               b<"a">(this, -6773913771575711151L, var2),
               b<"a">(b<"a">(this, -6773494853405514846L, var2), -6777116193166615549L, var2),
               -6773445680725647876L,
               var2
            );
         }
      } catch (Pl var4) {
         throw b<"Ç">(var4, -6774487454586100307L, var2);
      }
   }

   @Override
   protected void f(CFR param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/qM.ab J
      // 03: ldc2_w 99122800822586
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 5945487442901778014
      // 0b: lload 2
      // 0c: invokedynamic Ç (JJ)[I bsm=a/qM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 4
      // 13: aload 1
      // 14: aload 4
      // 16: ifnull 49
      // 19: ldc2_w 5946623639127636509
      // 1c: lload 2
      // 1d: invokedynamic a (Ljava/lang/Object;JJ)La/tI; bsm=a/qM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22: ldc2_w 5945653349686746162
      // 25: lload 2
      // 26: invokedynamic D (JJ)La/tI; bsm=a/qM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b: if_acmpeq 9c
      // 2e: goto 3b
      // 31: ldc2_w 5945686871464531666
      // 34: lload 2
      // 35: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/qM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a: athrow
      // 3b: aload 1
      // 3c: goto 49
      // 3f: ldc2_w 5945686871464531666
      // 42: lload 2
      // 43: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/qM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48: athrow
      // 49: aload 4
      // 4b: ifnull 77
      // 4e: ldc2_w 5946498970062713656
      // 51: lload 2
      // 52: invokedynamic a (Ljava/lang/Object;JJ)F bsm=a/qM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57: fconst_0
      // 58: fcmpl
      // 59: ifeq 9c
      // 5c: goto 69
      // 5f: ldc2_w 5945686871464531666
      // 62: lload 2
      // 63: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/qM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 68: athrow
      // 69: aload 1
      // 6a: goto 77
      // 6d: ldc2_w 5945686871464531666
      // 70: lload 2
      // 71: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/qM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 76: athrow
      // 77: ldc2_w 5948517319669244823
      // 7a: lload 2
      // 7b: invokedynamic a (Ljava/lang/Object;JJ)V bsm=a/qM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 80: aload 0
      // 81: getfield a/qM.xp La/fz;
      // 84: aload 1
      // 85: ldc2_w 5946498970062713656
      // 88: lload 2
      // 89: invokedynamic a (Ljava/lang/Object;JJ)F bsm=a/qM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8e: fneg
      // 8f: ldc_w 40.0
      // 92: fdiv
      // 93: ldc2_w 5944870523524702287
      // 96: lload 2
      // 97: invokedynamic a (Ljava/lang/Object;FJJ)V bsm=a/qM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9c: return
      // try (8 -> 18): 19 a/Pl
      // try (11 -> 24): 25 a/Pl
      // try (29 -> 37): 38 a/Pl
      // try (31 -> 43): 44 a/Pl
   }

   static {
      c();
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (db[var4] != null) {
         return var4;
      }

      Object var5 = bb[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 13;
         case 1 -> 5;
         case 2 -> 24;
         case 3 -> 25;
         case 4 -> 4;
         case 5 -> 11;
         case 6 -> 50;
         case 7 -> 63;
         case 8 -> 9;
         case 9 -> 60;
         case 10 -> 27;
         case 11 -> 15;
         case 12 -> 56;
         case 13 -> 52;
         case 14 -> 17;
         case 15 -> 45;
         case 16 -> 6;
         case 17 -> 40;
         case 18 -> 51;
         case 19 -> 29;
         case 20 -> 61;
         case 21 -> 26;
         case 22 -> 32;
         case 23 -> 43;
         case 24 -> 22;
         case 25 -> 21;
         case 26 -> 20;
         case 27 -> 37;
         case 28 -> 0;
         case 29 -> 18;
         case 30 -> 7;
         case 31 -> 55;
         case 32 -> 38;
         case 33 -> 2;
         case 34 -> 49;
         case 35 -> 35;
         case 36 -> 48;
         case 37 -> 28;
         case 38 -> 41;
         case 39 -> 39;
         case 40 -> 34;
         case 41 -> 12;
         case 42 -> 10;
         case 43 -> 58;
         case 44 -> 53;
         case 45 -> 3;
         case 46 -> 59;
         case 47 -> 33;
         case 48 -> 1;
         case 49 -> 54;
         case 50 -> 57;
         case 51 -> 8;
         case 52 -> 46;
         case 53 -> 31;
         case 54 -> 14;
         case 55 -> 30;
         case 56 -> 23;
         case 57 -> 19;
         case 58 -> 36;
         case 59 -> 44;
         case 60 -> 47;
         case 61 -> 16;
         case 62 -> 62;
         default -> 42;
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

      db[var4] = new String(var13);
      return var4;
   }

   private static void c() {
      bb[0] = "\u0016Q\u0018\b";
      bb[1] = "\u0012\u0005\nm";
      bb[2] = "W\u001eAJ";
      bb[3] = "n\u0018><";
      bb[4] = "7O:~";
      bb[5] = "Crs+";
      bb[6] = float.class;
      db[6] = "java/lang/Float";
      bb[7] = void.class;
      db[7] = "java/lang/Void";
      bb[8] = "9SHs";
      bb[9] = "c@|\u001e\\khOmQ=ecDi\u000b";
      bb[10] = "*\u0005]@";
      bb[11] = "\u000e\u0006\f\b";
      bb[12] = "[9hp";
      bb[13] = "\u0000R\u0010X";
      bb[14] = "`\u0012Tx";
      bb[15] = boolean.class;
      db[15] = "java/lang/Boolean";
      bb[16] = "\u0017\u0013]F";
      bb[17] = "7]EL";
      bb[18] = "\u00190";
      bb[19] = "\u0012\u0000p.";
      bb[20] = int.class;
      db[20] = "java/lang/Integer";
      bb[21] = "$\u0014";
      bb[22] = "4\u001b\u001bJ";
      bb[23] = "jrbh";
      bb[24] = "T\u0018hy\u001a";
      bb[25] = "\\\u0014\u001a\u0011";
      bb[26] = "tt_\u0012";
      bb[27] = "\u001e}\\\u001888\u001b%L\u0018\\\u000b!&\\\u0013lkOxC\u0011b";
      bb[28] = "Gh\t9vm\u0019qJ%\u0013qw2\u000e6ox\u0010fH)r\u0017Hl\n't-\u0011c\u000e$\u0013~H8\u0007|)r\u0018~\u000eFzh\u000b:K%k*\u0016:7z~wG9Y$auI\u0003";
      bb[29] = "#2\u0013\b_\u0010}rHG5\u001bC1N\u0003\u0005\u00118o\u0010\u001eTp";
      bb[30] = ";7\u0019y\u0012Y70\u001eF\u0001ddu\u000fz\u001b\u0007\")\u0013>y";
      bb[31] = "Y\r\u0001<\"\f\\U\u0011<F\u000ffV\u00017v_\b\b\u001e5x";
      bb[32] = "A;O\u0014\u0007\u0002U0\u0015\u000b=\u000f+jJ\u000bA\u000bL>\f\u0014\\d\u00144N\u001aZ^M;J\u0019=\r\u0014`CA\u0007\u0001D&J{T\u001bWb\u000f\u0018EYJbsDZ\t@?\u001aA\u0002\u0019@[";
      bb[33] = "n\b\u000b\"\u0000\b7\u0007\u000f!gMQ[[#W\b?\u0005D!Y2m\nVs]\\3\u0015T}g\u000e<\u0007\u0006y\tP#\u0005\bC[_1W\f-\u0005@3Y6~]Ha\u0006M \u0003U0g";
      bb[34] = "w\b\t^Q\u0012\"\u000b\u000e_!b\u001d\u0018\t\u0015_LlM\nK\u001c,";
      bb[35] = "Vjk|\u0015D\u0003il}e'<zk7\u001b\u001aM/hiXz\u0001.-=\u0004\u0001_p0le";
      bb[36] = "?3\u0003TcF1!\fB\u0004b_0\u000fQnH6>\u001d^x";
      bb[37] = "?}.T3Df! \u000eUL\u0006&$\niO: zX2%<'&\u000f?\u0019:ytTU";
      bb[38] = "o(\u0001\r.\u001f6t\u000fWH?Vu]\nxD8+B\bv~j$PZr\u00104;RTHCl3\u0000\u000b3\u001d2.Qj";
      bb[39] = "{O~/\u0011p|\u001c&}lE\u0017@5<SkoK8\"\u000e\n";
      bb[40] = "\u0011Xv\\U=\u0005Gy^%)\u007fVfW^4\u0006ByX\\";
      bb[41] = ";\u0011O\\vW:\u0013W\u000bGMZ@P\u0002w\u001d4\u001eO\u0000y'gFGR&\\9\u0018Z\u0003G";
      bb[42] = "J!g\r\"1\u0016xp[@#q\"}_98\u000b v\u0010\u007fQMt}Pz?\u0013k\u007f^@m\u001cy-Z.3\u0003{#`|<\u0011)'\u000e\"#\u0013'\u001d\\-1A#s\u000223O\u0019$^-m\u0013zb\u00021)q$'\u001ap0\nzy\u0007!Q";
      bb[43] = "}Sw4 H$\u000fynFrDT:(yByX=/F";
      bb[44] = ">\u000bi\n,\u0016*\u0000n[\u001dbQ\u000ehH$W2\u001f*U$+";
      bb[45] = "\u001eU\u0016k\n\u0018G\t\u00181l\u0002'\bJl\\CIVUnRy";
      bb[46] = "7}]u?Fp)\u0013bDP\txMe#Wd?Mg:9";
      bb[47] = "&\u0002@$NO\u007f^N~(v\u001f_\u001c#\u0018\u0014q\u0001\u0003!\u0016.";
      bb[48] = "]CZJPI\u0003\u0003\u0001\u0005:S=AP[\n\u0013S\u001fOY\u0004)";
      bb[49] = "?cdK]\u0012+|kI-+Qmt@V\u001b(ykOT";
      bb[50] = "GG\u0018t%e\u0019\u0007C;OC'\u0019\u001cj%bN\u0017\u000ee3\u0005";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = bb[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(db[var4], false, qM.class.getClassLoader());
            bb[var4] = var5;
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
      Object var5 = bb[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = db[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = c(var12, var10, var11);
         if (var13 != null) {
            bb[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
               if (var13 != null) {
                  bb[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = f(661133262833959L, 0L);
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
      Object var5 = bb[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = db[var4];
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
            bb[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(661133262833959L, 0L);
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
                  bb[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = f(661133262833959L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'e' && var8 != 201 && var8 != 'D' && var8 != 238) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)bb[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'a') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 199) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)bb[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'e') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 201) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'D') {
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

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/qM" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
