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

public class tl {
   private boolean S;
   private long R;
   private long l;
   private long p;
   private long Q;
   private double Z;
   private double f = 1.0;
   private boolean B;
   private boolean G;
   private static final long b = odd.yN(MethodHandles.lookup().lookupClass());
   private static final String[] c;
   private static final ConcurrentMap d;
   private static final Map e = new HashMap(13);
   private static final long[] g;
   private static final ConcurrentMap h;
   private static final Map i;
   private static final long j;
   private static final Object[] k = new Object[13];
   private static final String[] m = new String[13];

   public tl() {
   }

   tl(long var1, long var3) {
      var3 = b ^ var3;
      super();
      this.f = 1.0;
      this.S = (boolean)b<"l">(12244, 9040629628860605659L ^ var3);
      this.R = var1;
   }

   public void g(long var1) {
      long var3 = b ^ 92710563709467L;
      long var5 = var3 ^ 76865460599021L;
      if (this.S) {
         long var7 = var1 - this.R;

         try {
            if (var7 >= 0L) {
               Object[] var10004 = new Object[]{null, var5};
               var10004[0] = var7;
               c<"Ë">(this, var10004, 8462732295961782854L, var3);
               this.R = var1;
            }
         } catch (IllegalArgumentException var9) {
            throw c<"ä">(var9, 8462765046229609261L, var3);
         }
      } else {
         this.S = (boolean)b<"l">(12244, 9040555987492303200L ^ var3);
         this.R = var1;
      }

      this.l++;
   }

   public long G() {
      return this.p;
   }

   public long X() {
      return this.Q;
   }

   public double e() {
      return this.f;
   }

   public void f(double param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/tl.b J
      // 03: ldc2_w 119737081060377
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w 3130855679561832866
      // 0b: lload 3
      // 0c: invokedynamic ä (JJ)Z bsm=a/tl.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 5
      // 13: dload 1
      // 14: iload 5
      // 16: ifne 3a
      // 19: invokestatic java/lang/Double.isFinite (D)Z
      // 1c: ifeq 3f
      // 1f: goto 2c
      // 22: ldc2_w 3131126882398041391
      // 25: lload 3
      // 26: invokedynamic ä (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/tl.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b: athrow
      // 2c: dload 1
      // 2d: goto 3a
      // 30: ldc2_w 3131126882398041391
      // 33: lload 3
      // 34: invokedynamic ä (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/tl.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39: athrow
      // 3a: dconst_0
      // 3b: dcmpg
      // 3c: ifge 54
      // 3f: new java/lang/IllegalArgumentException
      // 42: dup
      // 43: dload 1
      // 44: pop2
      // 45: aconst_null
      // 46: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 49: athrow
      // 4a: ldc2_w 3131126882398041391
      // 4d: lload 3
      // 4e: invokedynamic ä (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/tl.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 53: athrow
      // 54: aload 0
      // 55: dload 1
      // 56: putfield a/tl.f D
      // 59: return
      // try (8 -> 13): 14 java/lang/IllegalArgumentException
      // try (11 -> 19): 20 java/lang/IllegalArgumentException
      // try (24 -> 34): 34 java/lang/IllegalArgumentException
   }

   public boolean N() {
      return this.B;
   }

   public void K() {
      long var1 = b ^ 28875673092052L;
      this.B = (boolean)b<"l">(12244, 9040641826306477231L ^ var1);
   }

   public void Q() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/tl.b J
      // 03: ldc2_w 19348250236847
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -2250262861165637100
      // 0b: lload 1
      // 0c: invokedynamic ä (JJ)Z bsm=a/tl.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 3
      // 12: aload 0
      // 13: iload 3
      // 14: ifne 49
      // 17: getfield a/tl.B Z
      // 1a: ifeq 59
      // 1d: goto 2a
      // 20: ldc2_w -2250249288351662439
      // 23: lload 1
      // 24: invokedynamic ä (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/tl.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: athrow
      // 2a: aload 0
      // 2b: sipush 21644
      // 2e: ldc2_w 4354885197023879053
      // 31: lload 1
      // 32: lxor
      // 33: invokedynamic l (IJ)I bsm=a/tl.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38: putfield a/tl.B Z
      // 3b: aload 0
      // 3c: goto 49
      // 3f: ldc2_w -2250249288351662439
      // 42: lload 1
      // 43: invokedynamic ä (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/tl.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48: athrow
      // 49: sipush 12244
      // 4c: ldc2_w 9040628860212798676
      // 4f: lload 1
      // 50: lxor
      // 51: invokedynamic l (IJ)I bsm=a/tl.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 56: putfield a/tl.G Z
      // 59: return
      // try (8 -> 13): 14 java/lang/IllegalArgumentException
      // try (11 -> 26): 27 java/lang/IllegalArgumentException
   }

   long H(Object[] var1) {
      return this.l;
   }

   long j(Object[] var1) {
      return this.R;
   }

   private void p(Object[] param1) {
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
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 4
      // 00c: dup
      // 00d: bipush 0
      // 00e: aaload
      // 00f: checkcast java/lang/Long
      // 012: invokevirtual java/lang/Long.longValue ()J
      // 015: lstore 2
      // 016: pop
      // 017: getstatic a/tl.b J
      // 01a: lload 4
      // 01c: lxor
      // 01d: lstore 4
      // 01f: lload 4
      // 021: dup2
      // 022: ldc2_w 33220493005711
      // 025: lxor
      // 026: lstore 6
      // 028: pop2
      // 029: aload 0
      // 02a: getfield a/tl.Q J
      // 02d: lload 2
      // 02e: sipush 1849
      // 031: ldc2_w 4673846110563413582
      // 034: lload 4
      // 036: lxor
      // 037: invokedynamic f (IJ)Ljava/lang/String; bsm=a/tl.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03c: lload 6
      // 03e: bipush 4
      // 03f: anewarray 4
      // 042: dup_x2
      // 043: dup_x2
      // 044: pop
      // 045: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 048: bipush 3
      // 049: swap
      // 04a: aastore
      // 04b: dup_x1
      // 04c: swap
      // 04d: bipush 2
      // 04e: swap
      // 04f: aastore
      // 050: dup_x2
      // 051: dup_x2
      // 052: pop
      // 053: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 056: bipush 1
      // 057: swap
      // 058: aastore
      // 059: dup_x2
      // 05a: dup_x2
      // 05b: pop
      // 05c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 05f: bipush 0
      // 060: swap
      // 061: aastore
      // 062: ldc2_w -363333032398889043
      // 065: lload 4
      // 067: invokedynamic ä (Ljava/lang/Object;JJ)J bsm=a/tl.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06c: lstore 8
      // 06e: aload 0
      // 06f: getfield a/tl.B Z
      // 072: ifne 08a
      // 075: aload 0
      // 076: getfield a/tl.G Z
      // 079: ifeq 0ae
      // 07c: goto 08a
      // 07f: ldc2_w -363465334666025816
      // 082: lload 4
      // 084: invokedynamic ä (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/tl.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 089: athrow
      // 08a: aload 0
      // 08b: lload 8
      // 08d: putfield a/tl.Q J
      // 090: aload 0
      // 091: sipush 21644
      // 094: ldc2_w 4354872016312862140
      // 097: lload 4
      // 099: lxor
      // 09a: invokedynamic l (IJ)I bsm=a/tl.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09f: putfield a/tl.G Z
      // 0a2: return
      // 0a3: ldc2_w -363465334666025816
      // 0a6: lload 4
      // 0a8: invokedynamic ä (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/tl.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ad: athrow
      // 0ae: lload 2
      // 0af: l2d
      // 0b0: aload 0
      // 0b1: getfield a/tl.f D
      // 0b4: dmul
      // 0b5: aload 0
      // 0b6: getfield a/tl.Z D
      // 0b9: dadd
      // 0ba: dstore 10
      // 0bc: dload 10
      // 0be: lload 4
      // 0c0: lconst_1
      // 0c1: lcmp
      // 0c2: iflt 112
      // 0c5: ldc2_w 9.223372036854776E18
      // 0c8: dcmpg
      // 0c9: iflt 110
      // 0cc: new java/lang/ArithmeticException
      // 0cf: dup
      // 0d0: lload 2
      // 0d1: aload 0
      // 0d2: getfield a/tl.f D
      // 0d5: dstore 16
      // 0d7: lstore 18
      // 0d9: sipush 6371
      // 0dc: ldc2_w 3693604881092260241
      // 0df: lload 4
      // 0e1: lxor
      // 0e2: invokedynamic f (IJ)Ljava/lang/String; bsm=a/tl.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e7: lload 18
      // 0e9: sipush 26897
      // 0ec: ldc2_w 9184873010333237345
      // 0ef: lload 4
      // 0f1: lxor
      // 0f2: invokedynamic f (IJ)Ljava/lang/String; bsm=a/tl.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f7: dload 16
      // 0f9: sipush 26490
      // 0fc: ldc2_w 1701591003656113675
      // 0ff: lload 4
      // 101: lxor
      // 102: invokedynamic f (IJ)Ljava/lang/String; bsm=a/tl.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 107: invokedynamic makeConcatWithConstants (Ljava/lang/String;JLjava/lang/String;DLjava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001\u0001\u0001\u0001" ]
      // 10c: invokespecial java/lang/ArithmeticException.<init> (Ljava/lang/String;)V
      // 10f: athrow
      // 110: dload 10
      // 112: d2l
      // 113: lstore 12
      // 115: aload 0
      // 116: getfield a/tl.p J
      // 119: lload 12
      // 11b: sipush 28456
      // 11e: ldc2_w 5981531927577380443
      // 121: lload 4
      // 123: lxor
      // 124: invokedynamic f (IJ)Ljava/lang/String; bsm=a/tl.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 129: lload 6
      // 12b: bipush 4
      // 12c: anewarray 4
      // 12f: dup_x2
      // 130: dup_x2
      // 131: pop
      // 132: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 135: bipush 3
      // 136: swap
      // 137: aastore
      // 138: dup_x1
      // 139: swap
      // 13a: bipush 2
      // 13b: swap
      // 13c: aastore
      // 13d: dup_x2
      // 13e: dup_x2
      // 13f: pop
      // 140: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 143: bipush 1
      // 144: swap
      // 145: aastore
      // 146: dup_x2
      // 147: dup_x2
      // 148: pop
      // 149: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 14c: bipush 0
      // 14d: swap
      // 14e: aastore
      // 14f: ldc2_w -363333032398889043
      // 152: lload 4
      // 154: invokedynamic ä (Ljava/lang/Object;JJ)J bsm=a/tl.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 159: lstore 14
      // 15b: aload 0
      // 15c: lload 8
      // 15e: putfield a/tl.Q J
      // 161: aload 0
      // 162: lload 14
      // 164: putfield a/tl.p J
      // 167: aload 0
      // 168: dload 10
      // 16a: lload 12
      // 16c: l2d
      // 16d: dsub
      // 16e: putfield a/tl.Z D
      // 171: return
      // try (65 -> 71): 72 java/lang/IllegalArgumentException
      // try (68 -> 87): 87 java/lang/IllegalArgumentException
   }

   private static long w(Object[] var0) {
      long var3 = (Long)var0[0];
      String var7 = (String)var0[2];
      long var1 = (Long)var0[3];
      long var5 = (Long)var0[1];
      var1 = b ^ var1;
      if (var5 > j - var3) {
         long var8 = var5;
         long var10 = var3;
         throw new ArithmeticException(
            var7
               + a<"f">(19891, 371983622056591392L ^ var1)
               + var10
               + a<"f">(2013, 7159113188656056911L ^ var1)
               + var8
               + a<"f">(6409, 6284952874474640536L ^ var1)
         );
      } else {
         return var3 + var5;
      }
   }

   static {
      a();
      long var16 = b ^ 37694312811342L;
      Cipher var18;
      Cipher var10000 = var18 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var16 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var19 = 1; var19 < 8; var19++) {
         var10003[var19] = (byte)(var16 << var19 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var25 = new String[8];
      int var23 = 0;
      String var22 = "Þ¢Eíèä\u009aÆ\u0094Z^\u009cs/\u0013=\u001f«+æ\u0084`s==\u0013ä{>=W\u0089(¦PÍ\u009b-$íÀ.+W\u000fgñ6\u0087\u0081*\u0017\u0094K\u0001RÞy[p\u008b54O\u001d\u0084>\u007fÞ¡Ûsì\u0010\u008a¼Ì&xPªçlÚ{þÀg\u0097ÿ\u0010\u008cy>´[\u0094ñã³\u0003 çõw\u001dì(C|Ðù§;ÇøßÂÔM@\u0087fí\u008d^\u009dø\u0004]\u0096cê¤¿(u\u0007Æ³Z|\u000brÂ±kw8\u0005|¼H¥ÏbÊÑè*Vüjº\u001e\u0094|Ú¶\u0019¤²´lªOF\u0086%Å0~)T\u0092³µa\u000b$ \u008ci¡0ªi:³) â\u0096Q5";
      int var24 = "Þ¢Eíèä\u009aÆ\u0094Z^\u009cs/\u0013=\u001f«+æ\u0084`s==\u0013ä{>=W\u0089(¦PÍ\u009b-$íÀ.+W\u000fgñ6\u0087\u0081*\u0017\u0094K\u0001RÞy[p\u008b54O\u001d\u0084>\u007fÞ¡Ûsì\u0010\u008a¼Ì&xPªçlÚ{þÀg\u0097ÿ\u0010\u008cy>´[\u0094ñã³\u0003 çõw\u001dì(C|Ðù§;ÇøßÂÔM@\u0087fí\u008d^\u009dø\u0004]\u0096cê¤¿(u\u0007Æ³Z|\u000brÂ±kw8\u0005|¼H¥ÏbÊÑè*Vüjº\u001e\u0094|Ú¶\u0019¤²´lªOF\u0086%Å0~)T\u0092³µa\u000b$ \u008ci¡0ªi:³) â\u0096Q5"
         .length();
      char var21 = ' ';
      int var28 = -1;

      label56:
      while (true) {
         String var29 = var22.substring(++var28, var28 + var21);
         int var10001 = -1;

         while (true) {
            byte[] var26 = var18.doFinal(var29.getBytes("ISO-8859-1"));
            String var40 = a(var26).intern();
            switch (var10001) {
               case 0:
                  var25[var23++] = var40;
                  if ((var28 += var21) >= var24) {
                     c = var25;
                     d = new ConcurrentHashMap();
                     i = new HashMap(13);
                     Cipher var5;
                     var10000 = var5 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var16 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var6 = 1; var6 < 8; var6++) {
                        var10003[var6] = (byte)(var16 << var6 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var11 = new long[2];
                     int var8 = 0;
                     String var9 = "ñnÜÛ\u0010Ô\u008bpÐª2Ç\u0099\u000eSo";
                     int var10 = "ñnÜÛ\u0010Ô\u008bpÐª2Ç\u0099\u000eSo".length();
                     byte var7 = 0;

                     do {
                        var10001 = var7;
                        var7 += 8;
                        byte[] var12 = var9.substring(var10001, var7).getBytes("ISO-8859-1");
                        var10001 = var8++;
                        long var13 = (var12[0] & 255L) << 56
                           | (var12[1] & 255L) << 48
                           | (var12[2] & 255L) << 40
                           | (var12[3] & 255L) << 32
                           | (var12[4] & 255L) << 24
                           | (var12[5] & 255L) << 16
                           | (var12[6] & 255L) << 8
                           | var12[7] & 255L;
                        byte[] var15 = var5.doFinal(
                           new byte[]{
                              (byte)(var13 >>> 56),
                              (byte)(var13 >>> 48),
                              (byte)(var13 >>> 40),
                              (byte)(var13 >>> 32),
                              (byte)(var13 >>> 24),
                              (byte)(var13 >>> 16),
                              (byte)(var13 >>> 8),
                              (byte)var13
                           }
                        );
                        long var10004 = (var15[0] & 255L) << 56
                           | (var15[1] & 255L) << 48
                           | (var15[2] & 255L) << 40
                           | (var15[3] & 255L) << 32
                           | (var15[4] & 255L) << 24
                           | (var15[5] & 255L) << 16
                           | (var15[6] & 255L) << 8
                           | var15[7] & 255L;
                        byte var47 = -1;
                        var11[var10001] = var10004;
                     } while (var7 < var10);

                     g = var11;
                     h = new ConcurrentHashMap();
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var16 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var16 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var2 = 7895635051332688661L;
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
                     long var45 = (var4[0] & 255L) << 56
                        | (var4[1] & 255L) << 48
                        | (var4[2] & 255L) << 40
                        | (var4[3] & 255L) << 32
                        | (var4[4] & 255L) << 24
                        | (var4[5] & 255L) << 16
                        | (var4[6] & 255L) << 8
                        | var4[7] & 255L;
                     byte var38 = -1;
                     j = var45;
                     return;
                  }

                  var21 = var22.charAt(var28);
                  break;
               default:
                  var25[var23++] = var40;
                  if ((var28 += var21) < var24) {
                     var21 = var22.charAt(var28);
                     continue label56;
                  }

                  var22 = "rÒGbý\u001fy\u0080õ4÷\u009fçÂ×\u0094\u008e©ÄcÆ}|:®ÒÚ\u008d\u008bkÎ[ >áF5tb\u007fû=N<\u0090¢\u0019¿jÊ\u0084¡Ø:aÇHì!\u0080\u0081?\fà¯";
                  var24 = "rÒGbý\u001fy\u0080õ4÷\u009fçÂ×\u0094\u008e©ÄcÆ}|:®ÒÚ\u008d\u008bkÎ[ >áF5tb\u007fû=N<\u0090¢\u0019¿jÊ\u0084¡Ø:aÇHì!\u0080\u0081?\fà¯"
                     .length();
                  var21 = ' ';
                  var28 = -1;
            }

            var29 = var22.substring(++var28, var28 + var21);
            var10001 = 0;
         }
      }
   }

   private static IllegalArgumentException a(IllegalArgumentException var0) {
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 21378;
      UUID var10 = new UUID(var5, var1);
      Object var10000 = d.get(var10);
      if (var10000 != null) {
         return (String)var10000;
      }

      Object[] var4;
      try {
         Long var3 = Thread.currentThread().threadId();
         var4 = (Object[])e.get(var3);
         if (var4 == null) {
            var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            e.put(var3, var4);
         }
      } catch (Exception var11) {
         throw new RuntimeException("a/tl", var11);
      }

      byte[] var6 = new byte[8];
      var6[0] = (byte)(var1 >>> 56);

      for (int var7 = 1; var7 < 8; var7++) {
         var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
      }

      DESKeySpec var12 = new DESKeySpec(var6);
      SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var12);
      ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
      byte[] var9 = c[var5].getBytes("ISO-8859-1");
      String var13 = a(((Cipher)var4[0]).doFinal(var9));
      var10000 = d.putIfAbsent(var10, var13);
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
         throw new RuntimeException("a/tl" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 11206;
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
         throw new RuntimeException("a/tl", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = h.putIfAbsent(var14, var17);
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
         throw new RuntimeException("a/tl" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (m[var4] != null) {
         return var4;
      }

      Object var5 = k[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 26;
         case 1 -> 42;
         case 2 -> 56;
         case 3 -> 14;
         case 4 -> 24;
         case 5 -> 60;
         case 6 -> 20;
         case 7 -> 32;
         case 8 -> 1;
         case 9 -> 2;
         case 10 -> 15;
         case 11 -> 52;
         case 12 -> 50;
         case 13 -> 45;
         case 14 -> 53;
         case 15 -> 29;
         case 16 -> 23;
         case 17 -> 37;
         case 18 -> 62;
         case 19 -> 4;
         case 20 -> 19;
         case 21 -> 11;
         case 22 -> 13;
         case 23 -> 36;
         case 24 -> 17;
         case 25 -> 9;
         case 26 -> 18;
         case 27 -> 55;
         case 28 -> 49;
         case 29 -> 39;
         case 30 -> 31;
         case 31 -> 51;
         case 32 -> 28;
         case 33 -> 27;
         case 34 -> 48;
         case 35 -> 7;
         case 36 -> 0;
         case 37 -> 25;
         case 38 -> 44;
         case 39 -> 3;
         case 40 -> 6;
         case 41 -> 54;
         case 42 -> 61;
         case 43 -> 21;
         case 44 -> 30;
         case 45 -> 59;
         case 46 -> 40;
         case 47 -> 57;
         case 48 -> 34;
         case 49 -> 46;
         case 50 -> 35;
         case 51 -> 22;
         case 52 -> 8;
         case 53 -> 5;
         case 54 -> 33;
         case 55 -> 38;
         case 56 -> 16;
         case 57 -> 12;
         case 58 -> 41;
         case 59 -> 10;
         case 60 -> 58;
         case 61 -> 63;
         case 62 -> 47;
         default -> 43;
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

      m[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      k[0] = "W\u0006~)";
      k[1] = boolean.class;
      m[1] = "java/lang/Boolean";
      k[2] = "Q'\u00162";
      k[3] = "[U1\u007fu{PZ 0\u0012{]Q \u007f7VCS2s>yEq?}>gE](p";
      k[4] = "\u000e4G3J\r{\u0014L<[B\u001a\u001aG7_\u0018n";
      k[5] = long.class;
      m[5] = "java/lang/Long";
      k[6] = "P\u0001?#4\t%!4,%FD/?'!\u001c0";
      k[7] = void.class;
      m[7] = "java/lang/Void";
      k[8] = "u%!cw2~*0,\u0016<u!4v";
      k[9] = "\u0003!GJ`.\u0015+5|Z:\txTG&!\f!5";
      k[10] = "\nz  >\u001f\u000es5&\u000eI3-;-6D\u000b(\"qk \tp<uj\u0018\fi`(\u000e";
      k[11] = "\u0019\u001bs\u0003#%\u001d\u0012f\u0005\u0013b Jv\u0015.p\u001a\u000fn\n}\u001a\u001d\u001d}Ua`D\u00111\u0016\u0013";
      k[12] = "x\u0012N6\u0015\t|\u001b[0%IACK \u0018\\{\u0006S?K6z\u0007\u000bgU\f+\u001fRk%";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = k[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(m[var4], false, tl.class.getClassLoader());
            k[var4] = var5;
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
      Object var5 = k[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = m[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            k[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  k[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(614212559537810L, 0L);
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
      Object var5 = k[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = m[var4];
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
            k[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(614212559537810L, 0L);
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
                  k[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(614212559537810L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 186 && var8 != 'w' && var8 != 239 && var8 != 170) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)k[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 203) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 228) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)k[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 186) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'w') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 239) {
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
         throw new RuntimeException("a/tl" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
