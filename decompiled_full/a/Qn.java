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

public class Qn {
   private static final int x;
   private static final double b = 64.0;
   private final yd w;
   private final CC E;
   private final tJ H;
   private final MB R;
   private final Map<Object, List<yc>> B;
   private long G;
   private long U;
   private static int[] k;
   private static final long a = odd.TQ(MethodHandles.lookup().lookupClass());
   private static final long[] c;
   private static final ConcurrentMap d;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[46];
   private static final String[] g = new String[46];

   public Qn() {
      long var1 = a ^ 12878485105708L;
      super();
      this.w = new yd();
      this.E = new CC();
      this.H = new tJ();
      this.R = new MB();
      this.B = new no(this, a<"y">(16838, 8694785075797345022L ^ var1), 0.75F, true);
   }

   public synchronized List<yc> h(FO var1, Gz var2) {
      long var3 = a ^ 78632973851627L;
      long var10001 = var3 ^ 46127082265605L;
      int var5 = (int)((var3 ^ 46127082265605L) >>> 48);
      int var6 = (int)((var3 ^ 46127082265605L) << 16 >>> 48);
      int var7 = (int)(var10001 << 32 >>> 32);
      long var8 = var3 ^ 109890303144398L;
      long var10 = var3 ^ 80181844924721L;
      long var12 = var3 ^ 74904447046587L;
      Gz var14 = b<"ó">(new Object[]{var2, var12}, 1227546516281523143L, var3);
      return b<"g">(
         this,
         new Object[]{
            new aX(var1, b<"ó">(new Object[]{var14, var10}, 1228233986813824319L, var3)),
            var8,
            (rA)() -> {
               long var6x = ((long)var2x << 48 | (long)var3x << 48 >>> 16 | (long)var7 << 32 >>> 32) ^ a;
               return b<"g">(
                  this.R,
                  b<"g">(this.w, var1, b<"g">(var14, 569986673340475685L, var6x), 569645231681202986L, var6x),
                  var14,
                  Double.POSITIVE_INFINITY,
                  570016485259125102L,
                  var6x
               );
            }
         },
         1227015206449668761L,
         var3
      );
   }

   public synchronized List<yc> p(FO var1, dL var2, Gz var3) {
      long var4 = a ^ 96963956198359L;
      long var6 = var4 ^ 136639286911474L;
      long var8 = var4 ^ 96038928075021L;
      long var10 = var4 ^ 117558264572603L;
      long var12 = var4 ^ 100691358401415L;
      Gz var14 = b<"ó">(new Object[]{var3, var12}, 86976564594043899L, var4);
      return b<"g">(this, new Object[]{new NB(var1, var2, b<"ó">(new Object[]{var14, var8}, 87697020341099779L, var4)), var6, (rA)() -> {
         var10 = a ^ var10;
         long var6x = var10 ^ 57602522500207L;
         return b<"g">(this, new Object[]{var6x, var1, var2, var14}, -2205325314701340440L, var10);
      }}, 88704613711901349L, var4);
   }

   public synchronized mU N() {
      return new mU(this.G, this.U, this.B.size());
   }

   private List c(Object[] param1) {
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
      // 0a: lstore 3
      // 0b: dup
      // 0c: bipush 0
      // 0d: aaload
      // 0e: astore 5
      // 10: pop
      // 11: getstatic a/Qn.a J
      // 14: lload 3
      // 15: lxor
      // 16: lstore 3
      // 17: ldc2_w -1572644538114094783
      // 1a: lload 3
      // 1b: invokedynamic ó (JJ)[I bsm=a/Qn.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20: astore 6
      // 22: aload 6
      // 24: aload 0
      // 25: getfield a/Qn.B Ljava/util/Map;
      // 28: aload 5
      // 2a: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 2f: checkcast java/util/List
      // 32: astore 7
      // 34: ifnonnull 6a
      // 37: aload 7
      // 39: ifnull 60
      // 3c: goto 49
      // 3f: ldc2_w -1571849281837228888
      // 42: lload 3
      // 43: invokedynamic ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qn.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48: athrow
      // 49: aload 0
      // 4a: dup
      // 4b: getfield a/Qn.G J
      // 4e: lconst_1
      // 4f: ladd
      // 50: putfield a/Qn.G J
      // 53: aload 7
      // 55: areturn
      // 56: ldc2_w -1571849281837228888
      // 59: lload 3
      // 5a: invokedynamic ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qn.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f: athrow
      // 60: aload 0
      // 61: dup
      // 62: getfield a/Qn.U J
      // 65: lconst_1
      // 66: ladd
      // 67: putfield a/Qn.U J
      // 6a: aload 1
      // 6b: bipush 2
      // 6c: aaload
      // 6d: checkcast a/rA
      // 70: ldc2_w -1575147047348868869
      // 73: lload 3
      // 74: invokedynamic g (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/Qn.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 79: invokestatic java/util/List.copyOf (Ljava/util/Collection;)Ljava/util/List;
      // 7c: astore 8
      // 7e: aload 0
      // 7f: getfield a/Qn.B Ljava/util/Map;
      // 82: aload 5
      // 84: aload 8
      // 86: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 8b: pop
      // 8c: aload 8
      // 8e: areturn
      // try (27 -> 30): 31 a/Pl
      // try (28 -> 43): 43 a/Pl
   }

   private List i(Object[] param1) {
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
      // 004: checkcast a/FO
      // 007: astore 4
      // 009: dup
      // 00a: bipush 3
      // 00b: aaload
      // 00c: checkcast a/Gz
      // 00f: astore 2
      // 010: dup
      // 011: bipush 2
      // 012: aaload
      // 013: checkcast a/dL
      // 016: astore 3
      // 017: dup
      // 018: bipush 0
      // 019: aaload
      // 01a: checkcast java/lang/Long
      // 01d: invokevirtual java/lang/Long.longValue ()J
      // 020: lstore 5
      // 022: pop
      // 023: getstatic a/Qn.a J
      // 026: lload 5
      // 028: lxor
      // 029: lstore 5
      // 02b: lload 5
      // 02d: dup2
      // 02e: ldc2_w 114706462638228
      // 031: lxor
      // 032: lstore 7
      // 034: pop2
      // 035: ldc2_w -1738128105141025651
      // 038: lload 5
      // 03a: invokedynamic ó (JJ)[I bsm=a/Qn.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03f: aload 2
      // 040: ldc2_w -1734026098322601694
      // 043: lload 5
      // 045: invokedynamic g (Ljava/lang/Object;JJ)D bsm=a/Qn.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04a: dstore 10
      // 04c: astore 9
      // 04e: aload 0
      // 04f: getfield a/Qn.E La/CC;
      // 052: aload 0
      // 053: getfield a/Qn.w La/yd;
      // 056: aload 4
      // 058: dload 10
      // 05a: ldc2_w -1737911915857579983
      // 05d: lload 5
      // 05f: invokedynamic g (Ljava/lang/Object;Ljava/lang/Object;DJJ)Ljava/util/List; bsm=a/Qn.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 064: aload 3
      // 065: dload 10
      // 067: ldc2_w -1737831995940549562
      // 06a: lload 5
      // 06c: invokedynamic g (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;DJJ)Ljava/util/List; bsm=a/Qn.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 071: astore 12
      // 073: aload 4
      // 075: aload 9
      // 077: ifnonnull 09e
      // 07a: instanceof a/gH
      // 07d: ifeq 0ef
      // 080: goto 08e
      // 083: ldc2_w -1737370438422392476
      // 086: lload 5
      // 088: invokedynamic ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qn.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08d: athrow
      // 08e: aload 4
      // 090: goto 09e
      // 093: ldc2_w -1737370438422392476
      // 096: lload 5
      // 098: invokedynamic ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qn.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09d: athrow
      // 09e: checkcast a/gH
      // 0a1: astore 13
      // 0a3: lload 7
      // 0a5: aload 12
      // 0a7: aload 0
      // 0a8: getfield a/Qn.H La/tJ;
      // 0ab: aload 13
      // 0ad: aload 3
      // 0ae: ldc2_w -1738101163284243601
      // 0b1: lload 5
      // 0b3: invokedynamic g (Ljava/lang/Object;JJ)La/CJF; bsm=a/Qn.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b8: ldc2_w -1737533236976597331
      // 0bb: lload 5
      // 0bd: invokedynamic g (Ljava/lang/Object;JJ)D bsm=a/Qn.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c2: ldc2_w -1738305032941958942
      // 0c5: lload 5
      // 0c7: invokedynamic g (Ljava/lang/Object;Ljava/lang/Object;DJJ)Ljava/util/List; bsm=a/Qn.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cc: bipush 3
      // 0cd: anewarray 4
      // 0d0: dup_x1
      // 0d1: swap
      // 0d2: bipush 2
      // 0d3: swap
      // 0d4: aastore
      // 0d5: dup_x1
      // 0d6: swap
      // 0d7: bipush 1
      // 0d8: swap
      // 0d9: aastore
      // 0da: dup_x2
      // 0db: dup_x2
      // 0dc: pop
      // 0dd: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0e0: bipush 0
      // 0e1: swap
      // 0e2: aastore
      // 0e3: ldc2_w -1734415391803252941
      // 0e6: lload 5
      // 0e8: invokedynamic ó (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/Qn.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ed: astore 12
      // 0ef: aload 0
      // 0f0: getfield a/Qn.R La/MB;
      // 0f3: aload 12
      // 0f5: aload 2
      // 0f6: aload 3
      // 0f7: ldc2_w -1738101163284243601
      // 0fa: lload 5
      // 0fc: invokedynamic g (Ljava/lang/Object;JJ)La/CJF; bsm=a/Qn.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 101: ldc2_w -1737533236976597331
      // 104: lload 5
      // 106: invokedynamic g (Ljava/lang/Object;JJ)D bsm=a/Qn.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10b: dload 10
      // 10d: dmul
      // 10e: ldc2_w -1734337385192275607
      // 111: lload 5
      // 113: invokedynamic g (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;DJJ)Ljava/util/List; bsm=a/Qn.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 118: areturn
      // try (57 -> 62): 63 a/Pl
      // try (60 -> 68): 69 a/Pl
   }

   private static Gz D(Object[] var0) {
      Gz var1 = (Gz)var0[0];
      long var2 = (Long)var0[1];
      var2 = a ^ var2;
      return new Gz(
         b<"g">(var1, 602153603450767868L, var2),
         b<"g">(var1, 601142026562974168L, var2),
         0.0,
         b<"g">(var1, 601224606715090584L, var2),
         b<"g">(var1, 602132763024853444L, var2),
         0.0
      );
   }

   private static Ao O(Object[] var0) {
      long var1 = (Long)var0[1];
      Gz var3 = (Gz)var0[0];
      var1 = a ^ var1;
      return new Ao(
         Math.round(b<"g">(var3, 203026264497357686L, var1) * 64.0),
         Math.round(b<"g">(var3, 206501135283862354L, var1) * 64.0),
         Math.round(b<"g">(var3, 206592002591890450L, var1) * 64.0),
         Math.round(b<"g">(var3, 203005314347270990L, var1) * 64.0)
      );
   }

   public static void b(int[] var0) {
      k = var0;
   }

   public static int[] x() {
      return k;
   }

   static {
      long var11 = a ^ 31610689734735L;
      a();
      b<"ó">(null, -9029914150301982039L, var11);
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var6 = new long[2];
      int var3 = 0;
      String var4 = "2PAj¥Å,\u0001\u0004%«ýKB\u0094s";
      int var5 = "2PAj¥Å,\u0001\u0004%«ýKB\u0094s".length();
      byte var2 = 0;

      do {
         int var10001 = var2;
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
         byte var14 = -1;
         var6[var10001] = var10004;
      } while (var2 < var5);

      c = var6;
      d = new ConcurrentHashMap();
      x = a<"y">(28687, var11 ^ 202169939680532309L);
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 26110;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = d.get(var14);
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
      long var5 = c[var3];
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
         throw new RuntimeException("a/Qn", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = d.putIfAbsent(var14, var17);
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
         throw new RuntimeException("a/Qn" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 6;
         case 1 -> 47;
         case 2 -> 39;
         case 3 -> 40;
         case 4 -> 59;
         case 5 -> 42;
         case 6 -> 57;
         case 7 -> 36;
         case 8 -> 52;
         case 9 -> 34;
         case 10 -> 41;
         case 11 -> 5;
         case 12 -> 46;
         case 13 -> 50;
         case 14 -> 44;
         case 15 -> 28;
         case 16 -> 11;
         case 17 -> 56;
         case 18 -> 23;
         case 19 -> 58;
         case 20 -> 27;
         case 21 -> 17;
         case 22 -> 38;
         case 23 -> 62;
         case 24 -> 55;
         case 25 -> 13;
         case 26 -> 32;
         case 27 -> 0;
         case 28 -> 15;
         case 29 -> 16;
         case 30 -> 49;
         case 31 -> 51;
         case 32 -> 7;
         case 33 -> 4;
         case 34 -> 14;
         case 35 -> 31;
         case 36 -> 3;
         case 37 -> 45;
         case 38 -> 21;
         case 39 -> 22;
         case 40 -> 30;
         case 41 -> 20;
         case 42 -> 8;
         case 43 -> 53;
         case 44 -> 54;
         case 45 -> 19;
         case 46 -> 33;
         case 47 -> 9;
         case 48 -> 2;
         case 49 -> 61;
         case 50 -> 18;
         case 51 -> 29;
         case 52 -> 25;
         case 53 -> 24;
         case 54 -> 12;
         case 55 -> 60;
         case 56 -> 43;
         case 57 -> 35;
         case 58 -> 37;
         case 59 -> 63;
         case 60 -> 48;
         case 61 -> 10;
         case 62 -> 1;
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

      g[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      f[0] = "e).\u001d";
      f[1] = "3FC]\frFfHR\u001d='hCY\u0019gS";
      f[2] = "CYsZ\u0014b]Qi\u0015v~ZL";
      f[3] = "\u0000\u0018\u001d}j,u8\u0016r{c\u00146\u001dy\u007f9`";
      f[4] = "\u000fw`h";
      f[5] = ":45P2lO\u0014>_##.\u001a5T'yZ";
      f[6] = "u>\u00019";
      f[7] = "z{";
      f[8] = void.class;
      g[8] = "java/lang/Void";
      f[9] = double.class;
      g[9] = "java/lang/Double";
      f[10] = "f\u001aG\u0013";
      f[11] = ",0/V\"\fY\u0010$Y3C8\u001e/R7\u0019L";
      f[12] = ";K<8";
      f[13] = "%u\u001e:";
      f[14] = "L[%a#";
      f[15] = "Az!P";
      f[16] = "#^gE";
      f[17] = "\u0017\u000bsu";
      f[18] = "\fzF\u0018";
      f[19] = "\u001a \u001fT";
      f[20] = "ga";
      f[21] = "\u001eSsJ";
      f[22] = "\u00154w\u0016";
      f[23] = "F$\u001f\u0017U\u00003\u0004\u0014\u0018DOR\n\u001f\u0013@\u0015&";
      f[24] = "|u\u0018{\u0010:wz\t4q4|q\rn";
      f[25] = "#\f$Q\"\u0019<\u000e4-$p!\b!D0\u00197\t>\u0016OI#\fdF6\u001b/W:-";
      f[26] = "\u0000OjPh<B]1\u0012R\u001e:\rjG*-TPd\u00130@";
      f[27] = "\u00127v\\\u000et\u001705\u0007d-|d`\u0003[&\u00056lX\u0005M";
      f[28] = "x=)H0\u0001%:&\u0019AvGh)\n(E.~(\u0015z:~j-O*C,fv\u0011A";
      f[29] = "9*\u000f\u0002XG7(\u0007\u00025'\tm\u001b\u0006\n\u0013p?\u0017]Tx3(\u0011\u001c\u000f\u0004q:J^5Fn9\u000e\u000b[\u001b`m\u0014f\f\u0015ik\u001d\u001f^\u001925v";
      f[30] = "T,Ri\f'\u0016>\t+6\u0003nnR~N6\u00003\\*T[";
      f[31] = "\u0014K\u0011%\u000e3VYJg46.\t\u00112L\"@T\u001ffVO";
      f[32] = "jvUuz(:-UyG\u00128\u001c\u0003%$nkn\u001at\u007fk[";
      f[33] = "&6\u0010#~m94\u0000__\u0004$2\u00156lm23\nd\u0013>71\u0015eo|%jW_";
      f[34] = "2x6Xs\u00032h&E\u0019|[h8WrP5?1Zk2ee9^t\\8kmD\u0019\u000b6bkM`Y:95&";
      f[35] = "U\u0015DZ_2]FU\u000f:e>AB_\u0005iG\u0013N\u0004[\u0002\u000f\u0012\u0010P\u0007~_I\u0010\\:<Y\u0015WRTaWAM?\u0003o^GDFQc\u0005\u0019/";
      f[36] = "(+O\u0003;\u001e7)_\u007f7w*/J\u0016)\u001e<.UDVN(+\u000f\u0014/\u001c$pQ\u007f";
      f[37] = "\u0000\u007f.\u0000\u0017x\\ww\u001b(\u0006l+\"UD9\u0001xb\u001b\u0018ER \u007f\u0013E+\u000f.+\t(|\u0001'-\u0000Q.\r|sk";
      f[38] = "1?e''\t1/u:MxX/k(&Z6xb%?8f\"j! V;,>;M\u00015%824S9~fY";
      f[39] = "\u0016n#\u0004I+\tl3xTB\u00165,AE-\u0006hbI$";
      f[40] = "RGOg1qK\u0016\u0014b\u0001_;FK0ynU\u001bEdc\u0003";
      f[41] = "Ko4bm5Tm$\u001ej\\K4;'a3[iu/\u0000aE>{`b;O35\u001e";
      f[42] = "&iy\u0012+\u000f9kin/f%6z\u0004:^$p}\fF\btul\u0012~\t2rdn";
      f[43] = "vqqhS]isa\u0014y4tut}A]btk/>\b*.5-CNynh\u0014";
      f[44] = "\u0001\b8Rc\u0016C\u001ac\u0010Y&;J8E!\u0007U\u00176\u0011;j";
      f[45] = "~Ol\u0004y\u0000<]7FC\u0004D\rl\u0013;\u0011*PbG!|";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, Qn.class.getClassLoader());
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
            var12 = b(1699757780136701L, 0L);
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
            var23 = b(1699757780136701L, 0L);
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
            var23 = b(1699757780136701L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'N' && var8 != 'K' && var8 != 237 && var8 != 'p') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'g') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 243) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'N') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'K') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 237) {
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
         throw new RuntimeException("a/Qn" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
