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
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.jspecify.annotations.Nullable;

public class qq extends OB {
   private static final float M1 = 20.0F;
   public final MY MV;
   public final MW<@Nullable od> Mu;
   private final Sf MH;
   private @Nullable od M2;
   private @Nullable Ln Mb;
   private @Nullable f MX;
   private long Mf;
   private static final long ab = odd.TL(MethodHandles.lookup().lookupClass());
   private static final long bb;
   private static final long db;
   private static final Object[] eb = new Object[72];
   private static final String[] gb = new String[72];

   public qq() {
      long var1 = ab ^ 109989040969800L;
      b<"Û">(-5817750824037253313L, var1);
      super();

      try {
         this.MV = new MY(this, (int)bb, b<"R">(-5810000139816807812L, var1));
         this.Mu = new MW<>(this, null, b<"R">(-5810000139816807812L, var1));
         this.MH = new Sf(this);
         this.Mf = db;
         if (!b<"Û">(-5817400355544243390L, var1)) {
            b<"Û">(new int[2], -5818508153136075810L, var1);
         }
      } catch (Pl var4) {
         throw b<"Û">(var4, -5817368719198260591L, var1);
      }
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
      // 000: getstatic a/qq.ab J
      // 003: ldc2_w 111355039629509
      // 006: lxor
      // 007: lstore 5
      // 009: lload 5
      // 00b: dup2
      // 00c: ldc2_w 57603082771901
      // 00f: lxor
      // 010: lstore 7
      // 012: dup2
      // 013: ldc2_w 3842277333917
      // 016: lxor
      // 017: lstore 9
      // 019: pop2
      // 01a: ldc2_w 4021207854536353714
      // 01d: lload 5
      // 01f: invokedynamic Û (JJ)[I bsm=a/qq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 024: astore 11
      // 026: lload 2
      // 027: ldc2_w 4022278818798493989
      // 02a: lload 5
      // 02c: invokedynamic R (JJ)La/Ko; bsm=a/qq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 031: ldc2_w 4021429169934124420
      // 034: lload 5
      // 036: invokedynamic W (Ljava/lang/Object;JJ)J bsm=a/qq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03b: land
      // 03c: lconst_0
      // 03d: aload 11
      // 03f: ifnull 072
      // 042: lcmp
      // 043: ifne 082
      // 046: goto 054
      // 049: ldc2_w 4019898858679331356
      // 04c: lload 5
      // 04e: invokedynamic Û (Ljava/lang/Object;JJ)La/Pl; bsm=a/qq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 053: athrow
      // 054: aload 4
      // 056: ldc2_w 4020659228008083448
      // 059: lload 5
      // 05b: invokedynamic W (Ljava/lang/Object;JJ)J bsm=a/qq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 060: aload 0
      // 061: getfield a/qq.Mf J
      // 064: goto 072
      // 067: ldc2_w 4019898858679331356
      // 06a: lload 5
      // 06c: invokedynamic Û (Ljava/lang/Object;JJ)La/Pl; bsm=a/qq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 071: athrow
      // 072: lcmp
      // 073: ifne 082
      // 076: return
      // 077: ldc2_w 4019898858679331356
      // 07a: lload 5
      // 07c: invokedynamic Û (Ljava/lang/Object;JJ)La/Pl; bsm=a/qq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 081: athrow
      // 082: aload 0
      // 083: aload 4
      // 085: ldc2_w 4020659228008083448
      // 088: lload 5
      // 08a: invokedynamic W (Ljava/lang/Object;JJ)J bsm=a/qq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08f: putfield a/qq.Mf J
      // 092: aload 1
      // 093: ldc2_w 4022278818798493989
      // 096: lload 5
      // 098: invokedynamic R (JJ)La/Ko; bsm=a/qq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09d: ldc2_w 4020815377575262860
      // 0a0: lload 5
      // 0a2: invokedynamic W (Ljava/lang/Object;Ljava/lang/Object;JJ)La/IO; bsm=a/qq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a7: astore 12
      // 0a9: aload 12
      // 0ab: ifnonnull 0bd
      // 0ae: aconst_null
      // 0af: goto 0e9
      // 0b2: ldc2_w 4019898858679331356
      // 0b5: lload 5
      // 0b7: invokedynamic Û (Ljava/lang/Object;JJ)La/Pl; bsm=a/qq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bc: athrow
      // 0bd: aload 4
      // 0bf: aload 12
      // 0c1: ldc2_w 4019533825621336490
      // 0c4: lload 5
      // 0c6: invokedynamic W (Ljava/lang/Object;Ljava/lang/Object;JJ)La/pD; bsm=a/qq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cb: lload 9
      // 0cd: bipush 2
      // 0ce: anewarray 138
      // 0d1: dup_x2
      // 0d2: dup_x2
      // 0d3: pop
      // 0d4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0d7: bipush 1
      // 0d8: swap
      // 0d9: aastore
      // 0da: dup_x1
      // 0db: swap
      // 0dc: bipush 0
      // 0dd: swap
      // 0de: aastore
      // 0df: ldc2_w 4021321802892233105
      // 0e2: lload 5
      // 0e4: invokedynamic Û (Ljava/lang/Object;JJ)La/od; bsm=a/qq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e9: astore 13
      // 0eb: aload 11
      // 0ed: ifnull 164
      // 0f0: aload 13
      // 0f2: aload 0
      // 0f3: getfield a/qq.M2 La/od;
      // 0f6: invokestatic java/util/Objects.equals (Ljava/lang/Object;Ljava/lang/Object;)Z
      // 0f9: ifne 16f
      // 0fc: goto 10a
      // 0ff: ldc2_w 4019898858679331356
      // 102: lload 5
      // 104: invokedynamic Û (Ljava/lang/Object;JJ)La/Pl; bsm=a/qq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 109: athrow
      // 10a: aload 0
      // 10b: aload 0
      // 10c: getfield a/qq.M2 La/od;
      // 10f: aload 13
      // 111: aload 1
      // 112: ldc2_w 4021705424183771040
      // 115: lload 5
      // 117: invokedynamic R (JJ)La/Ko; bsm=a/qq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11c: ldc2_w 4021627306733559978
      // 11f: lload 5
      // 121: invokedynamic W (Ljava/lang/Object;Ljava/lang/Object;JJ)La/t; bsm=a/qq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 126: lload 7
      // 128: dup2_x1
      // 129: pop2
      // 12a: bipush 4
      // 12b: anewarray 138
      // 12e: dup_x1
      // 12f: swap
      // 130: bipush 3
      // 131: swap
      // 132: aastore
      // 133: dup_x2
      // 134: dup_x2
      // 135: pop
      // 136: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 139: bipush 2
      // 13a: swap
      // 13b: aastore
      // 13c: dup_x1
      // 13d: swap
      // 13e: bipush 1
      // 13f: swap
      // 140: aastore
      // 141: dup_x1
      // 142: swap
      // 143: bipush 0
      // 144: swap
      // 145: aastore
      // 146: ldc2_w 4019672239418927733
      // 149: lload 5
      // 14b: invokedynamic W (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/qq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 150: aload 0
      // 151: aload 13
      // 153: putfield a/qq.M2 La/od;
      // 156: goto 164
      // 159: ldc2_w 4019898858679331356
      // 15c: lload 5
      // 15e: invokedynamic Û (Ljava/lang/Object;JJ)La/Pl; bsm=a/qq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 163: athrow
      // 164: aload 0
      // 165: ldc2_w 4020426047709531647
      // 168: lload 5
      // 16a: invokedynamic W (Ljava/lang/Object;JJ)V bsm=a/qq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16f: return
      // try (18 -> 31): 32 a/Pl
      // try (29 -> 42): 43 a/Pl
      // try (47 -> 50): 50 a/Pl
      // try (68 -> 72): 72 a/Pl
      // try (100 -> 107): 108 a/Pl
      // try (102 -> 156): 157 a/Pl
   }

   @Override
   public void i(cJ var1) {
      long var2 = ab ^ 62458105054062L;
      long var10001 = var2 ^ 15871212839566L;
      int var4 = (int)((var2 ^ 15871212839566L) >>> 48);
      int var5 = (int)((var2 ^ 15871212839566L) << 16 >>> 48);
      int var6 = (int)(var10001 << 32 >>> 32);
      short var7 = (short)var4;
      short var10002 = (short)var5;
      Object[] var10005 = new Object[]{null, null, var6};
      var10005[1] = Integer.valueOf(var10002);
      var10005[0] = Integer.valueOf(var7);
      b<"W">(this, var10005, -5447508326456034434L, var2);
   }

   int m(Object[] param1) {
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
      // 0c: getstatic a/qq.ab J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: ldc2_w -6556949817920588419
      // 15: lload 2
      // 16: invokedynamic Û (JJ)[I bsm=a/qq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: aload 0
      // 1c: getfield a/qq.Mu La/MW;
      // 1f: ldc2_w -6548852051851845109
      // 22: lload 2
      // 23: invokedynamic W (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=a/qq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28: checkcast a/od
      // 2b: astore 5
      // 2d: astore 4
      // 2f: aload 5
      // 31: aload 4
      // 33: ifnull 48
      // 36: ifnull 52
      // 39: goto 46
      // 3c: ldc2_w -6555350538375530285
      // 3f: lload 2
      // 40: invokedynamic Û (Ljava/lang/Object;JJ)La/Pl; bsm=a/qq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45: athrow
      // 46: aload 5
      // 48: ldc2_w -6548959325239413110
      // 4b: lload 2
      // 4c: invokedynamic W (Ljava/lang/Object;JJ)I bsm=a/qq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51: ireturn
      // 52: aload 0
      // 53: getfield a/qq.Mb La/Ln;
      // 56: astore 6
      // 58: aload 6
      // 5a: aload 4
      // 5c: ifnull 95
      // 5f: ifnull 85
      // 62: goto 6f
      // 65: ldc2_w -6555350538375530285
      // 68: lload 2
      // 69: invokedynamic Û (Ljava/lang/Object;JJ)La/Pl; bsm=a/qq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6e: athrow
      // 6f: aload 6
      // 71: ldc2_w -6555208856482681353
      // 74: lload 2
      // 75: invokedynamic W (Ljava/lang/Object;JJ)I bsm=a/qq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7a: ireturn
      // 7b: ldc2_w -6555350538375530285
      // 7e: lload 2
      // 7f: invokedynamic Û (Ljava/lang/Object;JJ)La/Pl; bsm=a/qq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 84: athrow
      // 85: aload 0
      // 86: getfield a/qq.M2 La/od;
      // 89: ldc2_w -6557211084520645382
      // 8c: lload 2
      // 8d: invokedynamic R (JJ)La/od; bsm=a/qq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 92: invokestatic java/util/Objects.requireNonNullElse (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
      // 95: checkcast a/od
      // 98: ldc2_w -6548959325239413110
      // 9b: lload 2
      // 9c: invokedynamic W (Ljava/lang/Object;JJ)I bsm=a/qq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a1: ireturn
      // try (23 -> 27): 28 a/Pl
      // try (40 -> 44): 45 a/Pl
      // try (43 -> 54): 54 a/Pl
   }

   private void n(Object @Nullable [] param1) {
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
      // 004: checkcast a/od
      // 007: astore 2
      // 008: dup
      // 009: bipush 0
      // 00a: aaload
      // 00b: checkcast a/od
      // 00e: astore 6
      // 010: dup
      // 011: bipush 2
      // 012: aaload
      // 013: checkcast java/lang/Long
      // 016: invokevirtual java/lang/Long.longValue ()J
      // 019: lstore 3
      // 01a: dup
      // 01b: bipush 3
      // 01c: aaload
      // 01d: checkcast a/t
      // 020: astore 5
      // 022: pop
      // 023: getstatic a/qq.ab J
      // 026: lload 3
      // 027: lxor
      // 028: lstore 3
      // 029: lload 3
      // 02a: dup2
      // 02b: ldc2_w 33434074401695
      // 02e: lxor
      // 02f: dup2
      // 030: bipush 48
      // 032: lushr
      // 033: l2i
      // 034: istore 7
      // 036: dup2
      // 037: bipush 16
      // 039: lshl
      // 03a: bipush 48
      // 03c: lushr
      // 03d: l2i
      // 03e: istore 8
      // 040: dup2
      // 041: bipush 32
      // 043: lshl
      // 044: bipush 32
      // 046: lushr
      // 047: l2i
      // 048: istore 9
      // 04a: pop2
      // 04b: pop2
      // 04c: ldc2_w -7100911406111208184
      // 04f: lload 3
      // 050: invokedynamic Û (JJ)[I bsm=a/qq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 055: astore 10
      // 057: aload 10
      // 059: aload 0
      // 05a: ldc2_w -7100254583558335147
      // 05d: lload 3
      // 05e: invokedynamic W (Ljava/lang/Object;JJ)La/f; bsm=a/qq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 063: astore 11
      // 065: ifnull 110
      // 068: aload 6
      // 06a: ifnull 0d5
      // 06d: goto 07a
      // 070: ldc2_w -7101119734996090714
      // 073: lload 3
      // 074: invokedynamic Û (Ljava/lang/Object;JJ)La/Pl; bsm=a/qq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 079: athrow
      // 07a: aload 2
      // 07b: ifnull 0d5
      // 07e: goto 08b
      // 081: ldc2_w -7101119734996090714
      // 084: lload 3
      // 085: invokedynamic Û (Ljava/lang/Object;JJ)La/Pl; bsm=a/qq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08a: athrow
      // 08b: aload 5
      // 08d: ifnull 0d5
      // 090: goto 09d
      // 093: ldc2_w -7101119734996090714
      // 096: lload 3
      // 097: invokedynamic Û (Ljava/lang/Object;JJ)La/Pl; bsm=a/qq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09c: athrow
      // 09d: aload 11
      // 09f: lload 3
      // 0a0: lconst_0
      // 0a1: lcmp
      // 0a2: ifle 0c9
      // 0a5: aload 10
      // 0a7: ifnull 0c9
      // 0aa: goto 0b7
      // 0ad: ldc2_w -7101119734996090714
      // 0b0: lload 3
      // 0b1: invokedynamic Û (Ljava/lang/Object;JJ)La/Pl; bsm=a/qq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b6: athrow
      // 0b7: ifnull 0d5
      // 0ba: goto 0c7
      // 0bd: ldc2_w -7101119734996090714
      // 0c0: lload 3
      // 0c1: invokedynamic Û (Ljava/lang/Object;JJ)La/Pl; bsm=a/qq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c6: athrow
      // 0c7: aload 11
      // 0c9: ldc2_w -7104204154536343980
      // 0cc: lload 3
      // 0cd: invokedynamic W (Ljava/lang/Object;JJ)Z bsm=a/qq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d2: ifeq 111
      // 0d5: aload 0
      // 0d6: iload 7
      // 0d8: i2s
      // 0d9: iload 8
      // 0db: i2s
      // 0dc: iload 9
      // 0de: bipush 3
      // 0df: anewarray 138
      // 0e2: dup_x1
      // 0e3: swap
      // 0e4: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0e7: bipush 2
      // 0e8: swap
      // 0e9: aastore
      // 0ea: dup_x1
      // 0eb: swap
      // 0ec: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0ef: bipush 1
      // 0f0: swap
      // 0f1: aastore
      // 0f2: dup_x1
      // 0f3: swap
      // 0f4: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0f7: bipush 0
      // 0f8: swap
      // 0f9: aastore
      // 0fa: ldc2_w -7100065493150936465
      // 0fd: lload 3
      // 0fe: invokedynamic W (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/qq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 103: goto 110
      // 106: ldc2_w -7101119734996090714
      // 109: lload 3
      // 10a: invokedynamic Û (Ljava/lang/Object;JJ)La/Pl; bsm=a/qq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10f: athrow
      // 110: return
      // 111: aload 0
      // 112: getfield a/qq.Mb La/Ln;
      // 115: astore 12
      // 117: lload 3
      // 118: lconst_1
      // 119: lcmp
      // 11a: iflt 122
      // 11d: aload 10
      // 11f: ifnull 1c4
      // 122: aload 12
      // 124: lload 3
      // 125: ldc2_w 8807289447208836038
      // 128: lcmp
      // 129: ifge 1bc
      // 12c: ifnull 164
      // 12f: goto 13c
      // 132: ldc2_w -7101119734996090714
      // 135: lload 3
      // 136: invokedynamic Û (Ljava/lang/Object;JJ)La/Pl; bsm=a/qq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13b: athrow
      // 13c: aload 0
      // 13d: aload 10
      // 13f: ifnull 1c5
      // 142: goto 14f
      // 145: ldc2_w -7101119734996090714
      // 148: lload 3
      // 149: invokedynamic Û (Ljava/lang/Object;JJ)La/Pl; bsm=a/qq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14e: athrow
      // 14f: getfield a/qq.MX La/f;
      // 152: aload 11
      // 154: if_acmpeq 1ca
      // 157: goto 164
      // 15a: ldc2_w -7101119734996090714
      // 15d: lload 3
      // 15e: invokedynamic Û (Ljava/lang/Object;JJ)La/Pl; bsm=a/qq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 163: athrow
      // 164: aload 0
      // 165: iload 7
      // 167: i2s
      // 168: iload 8
      // 16a: i2s
      // 16b: iload 9
      // 16d: bipush 3
      // 16e: anewarray 138
      // 171: dup_x1
      // 172: swap
      // 173: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 176: bipush 2
      // 177: swap
      // 178: aastore
      // 179: dup_x1
      // 17a: swap
      // 17b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 17e: bipush 1
      // 17f: swap
      // 180: aastore
      // 181: dup_x1
      // 182: swap
      // 183: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 186: bipush 0
      // 187: swap
      // 188: aastore
      // 189: ldc2_w -7100065493150936465
      // 18c: lload 3
      // 18d: invokedynamic W (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/qq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 192: aload 11
      // 194: ldc2_w -7100704779675363236
      // 197: lload 3
      // 198: invokedynamic W (Ljava/lang/Object;JJ)La/A1; bsm=a/qq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19d: aload 6
      // 19f: ldc2_w -7104399400757080321
      // 1a2: lload 3
      // 1a3: invokedynamic W (Ljava/lang/Object;JJ)I bsm=a/qq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a8: aload 11
      // 1aa: ldc2_w -7101252384292705101
      // 1ad: lload 3
      // 1ae: invokedynamic W (Ljava/lang/Object;JJ)La/vZ; bsm=a/qq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b3: ldc2_w -7104141551396441026
      // 1b6: lload 3
      // 1b7: invokedynamic Û (Ljava/lang/Object;ILjava/lang/Object;JJ)La/Ln; bsm=a/qq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bc: astore 12
      // 1be: aload 0
      // 1bf: aload 12
      // 1c1: putfield a/qq.Mb La/Ln;
      // 1c4: aload 0
      // 1c5: aload 11
      // 1c7: putfield a/qq.MX La/f;
      // 1ca: aload 12
      // 1cc: aload 2
      // 1cd: ldc2_w -7104399400757080321
      // 1d0: lload 3
      // 1d1: invokedynamic W (Ljava/lang/Object;JJ)I bsm=a/qq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d6: aload 5
      // 1d8: ldc2_w -7101413150848060276
      // 1db: lload 3
      // 1dc: invokedynamic W (Ljava/lang/Object;ILjava/lang/Object;JJ)V bsm=a/qq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e1: return
      // try (62 -> 65): 66 a/Pl
      // try (63 -> 72): 73 a/Pl
      // try (70 -> 79): 80 a/Pl
      // try (77 -> 91): 92 a/Pl
      // try (84 -> 97): 98 a/Pl
      // try (103 -> 136): 137 a/Pl
      // try (149 -> 157): 158 a/Pl
      // try (151 -> 165): 166 a/Pl
      // try (162 -> 173): 174 a/Pl
   }

   private void M(Object[] param1) {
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
      // 04: checkcast java/lang/Integer
      // 07: invokevirtual java/lang/Integer.intValue ()I
      // 0a: istore 4
      // 0c: dup
      // 0d: bipush 0
      // 0e: aaload
      // 0f: checkcast java/lang/Integer
      // 12: invokevirtual java/lang/Integer.intValue ()I
      // 15: istore 3
      // 16: dup
      // 17: bipush 2
      // 18: aaload
      // 19: checkcast java/lang/Integer
      // 1c: invokevirtual java/lang/Integer.intValue ()I
      // 1f: istore 2
      // 20: pop
      // 21: iload 3
      // 22: i2l
      // 23: bipush 48
      // 25: lshl
      // 26: iload 4
      // 28: i2l
      // 29: bipush 48
      // 2b: lshl
      // 2c: bipush 16
      // 2e: lushr
      // 2f: lor
      // 30: iload 2
      // 31: i2l
      // 32: bipush 32
      // 34: lshl
      // 35: bipush 32
      // 37: lushr
      // 38: lor
      // 39: getstatic a/qq.ab J
      // 3c: lxor
      // 3d: lstore 5
      // 3f: ldc2_w -6779015616414092912
      // 42: lload 5
      // 44: invokedynamic Û (JJ)[I bsm=a/qq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49: astore 7
      // 4b: aload 7
      // 4d: aload 0
      // 4e: getfield a/qq.Mb La/Ln;
      // 51: astore 8
      // 53: ifnull 8d
      // 56: aload 8
      // 58: ifnull 83
      // 5b: goto 69
      // 5e: ldc2_w -6779141483229479874
      // 61: lload 5
      // 63: invokedynamic Û (Ljava/lang/Object;JJ)La/Pl; bsm=a/qq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 68: athrow
      // 69: aload 8
      // 6b: ldc2_w -6778953974451342156
      // 6e: lload 5
      // 70: invokedynamic W (Ljava/lang/Object;JJ)V bsm=a/qq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 75: goto 83
      // 78: ldc2_w -6779141483229479874
      // 7b: lload 5
      // 7d: invokedynamic Û (Ljava/lang/Object;JJ)La/Pl; bsm=a/qq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 82: athrow
      // 83: aload 0
      // 84: aconst_null
      // 85: putfield a/qq.Mb La/Ln;
      // 88: aload 0
      // 89: aconst_null
      // 8a: putfield a/qq.MX La/f;
      // 8d: return
      // try (49 -> 52): 53 a/Pl
      // try (50 -> 61): 62 a/Pl
   }

   @Override
   protected void I(float var1, float var2, float var3, float var4) {
      long var5 = ab ^ 52033532097811L;
      b<"W">(this, Math.clamp(20.0F, var1, var2), Math.clamp(20.0F, var3, var4), -9077670778372146840L, var5);
   }

   @Override
   protected int W() {
      return 0;
   }

   @Override
   public void A(KN var1) {
      long var2 = ab ^ 12826877908722L;
      b<"W">(
         var1,
         this.MH,
         0.0F,
         0.0F,
         b<"W">(this, -6774722880805974833L, var2),
         b<"W">(this, -6774265188937767187L, var2),
         b<"W">(b<"W">(this, -6774439545529270068L, var2), -6774386843565400265L, var2),
         -6774974164649964023L,
         var2
      );
   }

   private static @Nullable od Q(Object[] param0) {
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
      // 04: checkcast a/pD
      // 07: astore 3
      // 08: dup
      // 09: bipush 1
      // 0a: aaload
      // 0b: checkcast java/lang/Long
      // 0e: invokevirtual java/lang/Long.longValue ()J
      // 11: lstore 1
      // 12: pop
      // 13: getstatic a/qq.ab J
      // 16: lload 1
      // 17: lxor
      // 18: lstore 1
      // 19: ldc2_w -7254092081337808088
      // 1c: lload 1
      // 1d: invokedynamic Û (JJ)[I bsm=a/qq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22: astore 4
      // 24: aload 3
      // 25: aload 4
      // 27: ifnull 4b
      // 2a: instanceof a/sz
      // 2d: ifeq 55
      // 30: goto 3d
      // 33: ldc2_w -7254183939566156154
      // 36: lload 1
      // 37: invokedynamic Û (Ljava/lang/Object;JJ)La/Pl; bsm=a/qq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c: athrow
      // 3d: aload 3
      // 3e: goto 4b
      // 41: ldc2_w -7254183939566156154
      // 44: lload 1
      // 45: invokedynamic Û (Ljava/lang/Object;JJ)La/Pl; bsm=a/qq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a: athrow
      // 4b: checkcast a/sz
      // 4e: astore 5
      // 50: aload 4
      // 52: ifnonnull 61
      // 55: aconst_null
      // 56: areturn
      // 57: ldc2_w -7254183939566156154
      // 5a: lload 1
      // 5b: invokedynamic Û (Ljava/lang/Object;JJ)La/Pl; bsm=a/qq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 60: athrow
      // 61: aload 5
      // 63: ldc2_w -7253289527367349890
      // 66: lload 1
      // 67: invokedynamic W (Ljava/lang/Object;JJ)La/od; bsm=a/qq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6c: aload 3
      // 6d: ldc2_w -7255132758054920382
      // 70: lload 1
      // 71: invokedynamic W (Ljava/lang/Object;JJ)La/m; bsm=a/qq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 76: ldc2_w -7254262623381950340
      // 79: lload 1
      // 7a: invokedynamic W (Ljava/lang/Object;JJ)D bsm=a/qq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7f: ldc2_w -7257168439734507360
      // 82: lload 1
      // 83: invokedynamic W (Ljava/lang/Object;DJJ)La/od; bsm=a/qq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 88: areturn
      // try (21 -> 26): 27 a/Pl
      // try (24 -> 32): 33 a/Pl
      // try (39 -> 43): 43 a/Pl
   }

   static {
      c();
      long var5 = ab ^ 87965468121785L;
      Cipher var7;
      Cipher var10000 = var7 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var8 = 1; var8 < 8; var8++) {
         var10003[var8] = (byte)(var5 << var8 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var9 = -3943572143502114937L;
      byte[] var11 = var7.doFinal(
         new byte[]{
            (byte)(var9 >>> 56),
            (byte)(var9 >>> 48),
            (byte)(var9 >>> 40),
            (byte)(var9 >>> 32),
            (byte)(var9 >>> 24),
            (byte)(var9 >>> 16),
            (byte)(var9 >>> 8),
            (byte)var9
         }
      );
      long var14 = (var11[0] & 255L) << 56
         | (var11[1] & 255L) << 48
         | (var11[2] & 255L) << 40
         | (var11[3] & 255L) << 32
         | (var11[4] & 255L) << 24
         | (var11[5] & 255L) << 16
         | (var11[6] & 255L) << 8
         | var11[7] & 255L;
      byte var10001 = -1;
      bb = var14;
      Cipher var0;
      var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var5 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var2 = 570431575055261105L;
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
      long var16 = (var4[0] & 255L) << 56
         | (var4[1] & 255L) << 48
         | (var4[2] & 255L) << 40
         | (var4[3] & 255L) << 32
         | (var4[4] & 255L) << 24
         | (var4[5] & 255L) << 16
         | (var4[6] & 255L) << 8
         | var4[7] & 255L;
      var10001 = -1;
      db = var16;
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (gb[var4] != null) {
         return var4;
      }

      Object var5 = eb[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 31;
         case 1 -> 25;
         case 2 -> 52;
         case 3 -> 50;
         case 4 -> 14;
         case 5 -> 16;
         case 6 -> 2;
         case 7 -> 42;
         case 8 -> 56;
         case 9 -> 35;
         case 10 -> 37;
         case 11 -> 28;
         case 12 -> 22;
         case 13 -> 7;
         case 14 -> 40;
         case 15 -> 59;
         case 16 -> 21;
         case 17 -> 55;
         case 18 -> 3;
         case 19 -> 29;
         case 20 -> 1;
         case 21 -> 60;
         case 22 -> 8;
         case 23 -> 33;
         case 24 -> 53;
         case 25 -> 47;
         case 26 -> 62;
         case 27 -> 38;
         case 28 -> 36;
         case 29 -> 44;
         case 30 -> 4;
         case 31 -> 11;
         case 32 -> 18;
         case 33 -> 17;
         case 34 -> 13;
         case 35 -> 20;
         case 36 -> 61;
         case 37 -> 6;
         case 38 -> 23;
         case 39 -> 45;
         case 40 -> 32;
         case 41 -> 12;
         case 42 -> 54;
         case 43 -> 63;
         case 44 -> 39;
         case 45 -> 34;
         case 46 -> 48;
         case 47 -> 10;
         case 48 -> 57;
         case 49 -> 58;
         case 50 -> 30;
         case 51 -> 24;
         case 52 -> 0;
         case 53 -> 26;
         case 54 -> 15;
         case 55 -> 27;
         case 56 -> 43;
         case 57 -> 19;
         case 58 -> 51;
         case 59 -> 5;
         case 60 -> 41;
         case 61 -> 9;
         case 62 -> 49;
         default -> 46;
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

      gb[var4] = new String(var13);
      return var4;
   }

   private static void c() {
      eb[0] = "Y`C";
      eb[1] = "\u0011` ,";
      eb[2] = "4ywg";
      eb[3] = int.class;
      gb[3] = "java/lang/Integer";
      eb[4] = "N\u0017c";
      eb[5] = void.class;
      gb[5] = "java/lang/Void";
      eb[6] = "\u0004},.";
      eb[7] = "4vzi}=AVqflr Xzmh(T";
      eb[8] = "*Y%%";
      eb[9] = "8w\u0011*";
      eb[10] = "%u&-";
      eb[11] = "T,";
      eb[12] = "\u0000V\u0000c";
      eb[13] = boolean.class;
      gb[13] = "java/lang/Boolean";
      eb[14] = "~\r\u0010\u0001";
      eb[15] = "\u0013\u0018\u001b<";
      eb[16] = "qHJ_";
      eb[17] = "\u001cw~w";
      eb[18] = "&\u0005By";
      eb[19] = "ckqhzE\u0016Kzgk\nwEqloP\u0003";
      eb[20] = long.class;
      gb[20] = "java/lang/Long";
      eb[21] = "E~+Y!Q0^ V0\u001eQP+]4D%";
      eb[22] = "\"4H\u001c";
      eb[23] = float.class;
      gb[23] = "java/lang/Float";
      eb[24] = "4Q\u0015%";
      eb[25] = ")K\"s";
      eb[26] = "F\u000e\u00059";
      eb[27] = "D+}+";
      eb[28] = "/+\u00127\u000fa$$\u0003xno//\u0007\"";
      eb[29] = "(,";
      eb[30] = "$m!\u0013";
      eb[31] = "\u0014(]J";
      eb[32] = "'+x";
      eb[33] = "c:\\\b";
      eb[34] = double.class;
      gb[34] = "java/lang/Double";
      eb[35] = "\u001b\u0010\u0017d.\u0010\u001a\u0007\\|W\u0001\n\u0012\u0015x-\u0005\u0011\u0018\u0016\u00152\u0017I\u001a\u0011dl\u0007\u0010\u001cm";
      eb[36] = "3Xa\u001eir3Th\u000e\u0015G\u000fYgNvei\f8Gh\u001c";
      eb[37] = "[a/X$\u007f[m&HXNg53Oiz\u0006\u007f(Ta\u0011";
      eb[38] = "E)WmumE%^}\txy)_zfrCzIx8\u0003";
      eb[39] = "\u001e5C5=\u007fKjJ+Dap1Gh-b\b>\u0010=z\u0019";
      eb[40] = "\r,\u0018\u0003\u001e`\t.\u001f\u0007o!4d\u001aY\u0011'R;\u0000YQX";
      eb[41] = "\u0000[\u0010\u0017}6\u0017\u0006UC\u0003\u0006jS\u0007Wq*\u000e\u0006\u001aK?O\u0001]\u0011Xz&\u0000JZ@\u0003";
      eb[42] = "\u0012\u0006xLoq\u0012\nq\\\u0013y.\u0007!N(e\u001e\u0013bEl\u001f\u0015\u0017d\u0014x~_\f\u007f\u001c\u0013";
      eb[43] = "m\u0015o\n9Qi\u0017h\u000eH\u0016T]mP6\u00162\u0002wPvioWg\u00071Ti\u001ae\fHR*\u0019;])\u00181\u000236";
      eb[44] = "R#sO\b(Dda%-A\u0001a$\u0015X0^u|Ai";
      eb[45] = "\u0018Y\nm\u001d\u000e\u0018\b^\u007fz&|\u0003P~\u0014\u0005B\t\b;Co";
      eb[46] = "rnSA\nGrbZQv@N?S\u0011\u001dB#eZG\u0019)pc\bC\u001dD*j^Gv";
      eb[47] = "\u001aN`hL\u007fD^9n0N\u0004 >?Wl\u001f\u00114f\u0001t\u007f";
      eb[48] = "a\u0004N\u001e|  \u0016A\u0017\f\u000e^\nD\u001bv!>\u0000INo\\";
      eb[49] = "|6\u0007&\u0002\u0015x4\u0000\"swE\u007f\u001cdBF$5\u0007\u007fJ-";
      eb[50] = "\t\".O\u001f$\t.'_c\u00135#wMX0\u000574F\u001cJ\u00053,M\u0018r\\-rYc";
      eb[51] = ";X\u0005|Z#nW\r+1wRF\bgCvlW\u0019,I\u0013";
      eb[52] = "s~\u0013>K\f*`M*0hC0\r5[O{i\u0013kO";
      eb[53] = "_ZQz%\u0007I\u001dC\u0010<n\b^B.9\u0012\u000e_DwD";
      eb[54] = "z;6B\u0015O!1=MgcK(/B\rJ{} JZ!pq0\u0003\u001e\u001cv<2\bg";
      eb[55] = "[m$+>\u0017\u000eb,|U@^\u001f=3%MY/h<-\u001a";
      eb[56] = "t\u0016]wAst\u001aTg=EH\u0016U`RlrECb\f\u001d";
      eb[57] = "\u001e\u001a|\u001eyh\tG9J\u0007Kt\u0015zQutJ\u0004k\u001a\u007f\u0011";
      eb[58] = "!6,*\u000bz!:%:wm\u001d7s.\u001dut!4<w";
      eb[59] = "eZo@`(>PdO\u0012/TIv@x-d\u001cyH/F?LzBw\"jQf\f\u0012";
      eb[60] = "Ss\u0015_ \u0017\fnP\\N/3\u007f\rP,\u0010Xn\u0017X+k\\t\u0013\u000e?Q\u000fb\u0011PN\u0004Y`\u0002\u0010tWOb\\a!\u0001Mq\u001c[r\u0017O/m\u000e$\u0015\\oW]2\u0017\u0002\u001e\r\\p\u0002Hf\u0002\u000b%U3%\u0013\u001f\u007f\u0000Ro\b\u0004wk";
      eb[61] = "\u0010\u0001h\u007f[\u001f\u001e\u001e{~e\u0005u@||\u000e\u001cM\u0019b\"\u001ag";
      eb[62] = "kB_\"$\u0010*PP+T\u0003TLU'.\u00114FXr7loQD|?\r%J_tT";
      eb[63] = "\u0011ei|jq\u0011i`l\u0016Z-d0~-e\u001dpsui\u001f\u0016tu$}~\\on,\u0016";
      eb[64] = "rd`k`\u0005'kh<\u000bR~\u0016ys{_p&,|s\b";
      eb[65] = "]\u0001b\u0017W4\u0004\u001f<\u0003,imEe\u001aRs\u000b\u001a\u007f\u001a\u0012\f";
      eb[66] = "%/b8vt3hpRZ\u001dz#v<}#p{3k\u0017";
      eb[67] = "Iq*Ai`G'p\u001bS2+*o\u001d!8G1s\t/[";
      eb[68] = "<,\u0010y_\re2Nm$V\f5HuFU=?\u0011#^5<,\u0010y_\re2Nm$";
      eb[69] = "M(\b>o:I*\u000f:\u001eMtcT| \u007f\beUzy\u0002N=\u000b|ad\u0011'\u000b<\u001e?\u000b`]3o`\u001f8\t\u0002'p\u0011f\u001c:#r\u0016bm";
      eb[70] = "PI=H\u001bNTC7Dfo4HcBWRULiH[";
      eb[71] = "JDW@\u0019\u0015JH^Pe:vD_W\n\nL\u0017IUT{\u0019AKF\u0014AJWI\u0018e@\bU\u0004B\u0004\n\u0013N\f)";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = eb[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(gb[var4], false, qq.class.getClassLoader());
            eb[var4] = var5;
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
      Object var5 = eb[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = gb[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = c(var12, var10, var11);
         if (var13 != null) {
            eb[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
               if (var13 != null) {
                  eb[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = f(2009804772191429L, 0L);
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
      Object var5 = eb[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = gb[var4];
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
            eb[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(2009804772191429L, 0L);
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
                  eb[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = f(2009804772191429L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'F' && var8 != '$' && var8 != 'R' && var8 != 236) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)eb[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'W') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 219) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)eb[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'F') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == '$') {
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
         throw new RuntimeException("a/qq" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
