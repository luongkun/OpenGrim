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

public class mv extends m2 {
   private static final vQ b;
   private final long W;
   private final aZ k;
   private boolean u;
   private final ZE g;
   private final Le y;
   private static final long c = odd.Sr(MethodHandles.lookup().lookupClass());
   private static final long[] d;
   private static final ConcurrentMap e;
   private static final Map f = new HashMap(13);
   private static final Object[] j = new Object[13];
   private static final String[] l = new String[13];

   public mv(mz var1, vi var2, mz var3, float var4) {
      long var5 = c ^ 107765369322233L;
      super(var1, var3, var2, var4);
      this.k = aZ.I();
      this.u = (boolean)a<"i">(30863, 2789076634887635482L ^ var5);
      this.g = new ZE();
      this.y = this.g.s(0.0F);
      this.W = J1.l(a<"i">(49, 2259490787520199335L ^ var5), a<"i">(21516, 6241501014962761371L ^ var5));
   }

   @Override
   public boolean t() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/mv.c J
      // 003: ldc2_w 26509201029258
      // 006: lxor
      // 007: lstore 1
      // 008: ldc2_w -5814597056016010269
      // 00b: lload 1
      // 00c: invokedynamic t (JJ)I bsm=a/mv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: istore 3
      // 012: getstatic a/an.L La/mx;
      // 015: invokeinterface a/mx.B ()La/z1; 1
      // 01a: ifnonnull 030
      // 01d: aload 0
      // 01e: getfield a/mv.g La/ZE;
      // 021: invokevirtual a/ZE.n ()V
      // 024: bipush 1
      // 025: ireturn
      // 026: ldc2_w -5814327375221449963
      // 029: lload 1
      // 02a: invokedynamic t (Ljava/lang/Object;JJ)La/Pl; bsm=a/mv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02f: athrow
      // 030: aload 0
      // 031: iload 3
      // 032: ifne 0a4
      // 035: getfield a/mv.u Z
      // 038: ifne 096
      // 03b: goto 048
      // 03e: ldc2_w -5814327375221449963
      // 041: lload 1
      // 042: invokedynamic t (Ljava/lang/Object;JJ)La/Pl; bsm=a/mv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 047: athrow
      // 048: aload 0
      // 049: iload 3
      // 04a: ifne 0eb
      // 04d: goto 05a
      // 050: ldc2_w -5814327375221449963
      // 053: lload 1
      // 054: invokedynamic t (Ljava/lang/Object;JJ)La/Pl; bsm=a/mv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 059: athrow
      // 05a: getfield a/mv.k La/aZ;
      // 05d: aload 0
      // 05e: getfield a/mv.W J
      // 061: invokevirtual a/aZ.C (J)Z
      // 064: ifeq 0d3
      // 067: goto 074
      // 06a: ldc2_w -5814327375221449963
      // 06d: lload 1
      // 06e: invokedynamic t (Ljava/lang/Object;JJ)La/Pl; bsm=a/mv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 073: athrow
      // 074: aload 0
      // 075: sipush 12568
      // 078: ldc2_w 860132535154084351
      // 07b: lload 1
      // 07c: lxor
      // 07d: invokedynamic i (IJ)I bsm=a/mv.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 082: putfield a/mv.u Z
      // 085: iload 3
      // 086: ifeq 0d3
      // 089: goto 096
      // 08c: ldc2_w -5814327375221449963
      // 08f: lload 1
      // 090: invokedynamic t (Ljava/lang/Object;JJ)La/Pl; bsm=a/mv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 095: athrow
      // 096: aload 0
      // 097: goto 0a4
      // 09a: ldc2_w -5814327375221449963
      // 09d: lload 1
      // 09e: invokedynamic t (Ljava/lang/Object;JJ)La/Pl; bsm=a/mv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a3: athrow
      // 0a4: iload 3
      // 0a5: ifne 0eb
      // 0a8: getfield a/mv.y La/Le;
      // 0ab: invokevirtual a/Le.D ()F
      // 0ae: fconst_0
      // 0af: fcmpl
      // 0b0: ifne 0d3
      // 0b3: goto 0c0
      // 0b6: ldc2_w -5814327375221449963
      // 0b9: lload 1
      // 0ba: invokedynamic t (Ljava/lang/Object;JJ)La/Pl; bsm=a/mv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bf: athrow
      // 0c0: aload 0
      // 0c1: getfield a/mv.g La/ZE;
      // 0c4: invokevirtual a/ZE.n ()V
      // 0c7: bipush 1
      // 0c8: ireturn
      // 0c9: ldc2_w -5814327375221449963
      // 0cc: lload 1
      // 0cd: invokedynamic t (Ljava/lang/Object;JJ)La/Pl; bsm=a/mv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d2: athrow
      // 0d3: aload 0
      // 0d4: aload 0
      // 0d5: getfield a/mv.Y La/mz;
      // 0d8: putfield a/mv.V La/mz;
      // 0db: aload 0
      // 0dc: aload 0
      // 0dd: getfield a/mv.Y La/mz;
      // 0e0: aload 0
      // 0e1: getfield a/mv.o La/mz;
      // 0e4: invokevirtual a/mz.u (La/mz;)La/mz;
      // 0e7: putfield a/mv.Y La/mz;
      // 0ea: aload 0
      // 0eb: aload 0
      // 0ec: getfield a/mv.o La/mz;
      // 0ef: dconst_1
      // 0f0: aload 0
      // 0f1: getfield a/mv.B La/vi;
      // 0f4: getstatic a/vi.x La/vi;
      // 0f7: if_acmpne 10a
      // 0fa: ldc2_w 0.8999999761581421
      // 0fd: goto 10b
      // 100: ldc2_w -5814327375221449963
      // 103: lload 1
      // 104: invokedynamic t (Ljava/lang/Object;JJ)La/Pl; bsm=a/mv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 109: athrow
      // 10a: dconst_1
      // 10b: dconst_1
      // 10c: invokevirtual a/mz.g (DDD)La/mz;
      // 10f: putfield a/mv.o La/mz;
      // 112: aload 0
      // 113: aload 0
      // 114: getfield a/mv.o La/mz;
      // 117: dconst_0
      // 118: ldc2_w -0.0010000000474974513
      // 11b: dconst_0
      // 11c: invokevirtual a/mz.x (DDD)La/mz;
      // 11f: putfield a/mv.o La/mz;
      // 122: bipush 0
      // 123: ireturn
      // try (8 -> 16): 16 a/Pl
      // try (20 -> 25): 26 a/Pl
      // try (23 -> 33): 34 a/Pl
      // try (30 -> 43): 44 a/Pl
      // try (38 -> 57): 58 a/Pl
      // try (48 -> 63): 64 a/Pl
      // try (68 -> 75): 76 a/Pl
      // try (70 -> 85): 85 a/Pl
      // try (101 -> 110): 110 a/Pl
   }

   @Override
   public void s(bT var1, s1 var2, float var3, od var4) {
      Le var10000;
      float var10001;
      label16: {
         try {
            var10000 = this.y;
            if (this.u) {
               var10001 = 0.0F;
               break label16;
            }
         } catch (Pl var6) {
            throw a(var6);
         }

         var10001 = 1.0F;
      }

      var10000.s(var10001, b);
      od var5 = var4.m(255.0F * this.y.D() * 0.4F);
      this.K(var1, var2, var3, var5, 0.0, 0.0, this.L, this.L);
   }

   @Override
   public void z(bT var1, s1 var2, float var3, od var4, float var5, float var6) {
      long var7 = c ^ 84102247069482L;
      int var10000 = c<"t">(-6850299432814692310L, var7);
      od var10 = var4.m(255.0F * this.y.D() * var6);
      int var9 = var10000;
      double var11 = this.L * var5;
      double var13 = (this.L - var11) / 2.0;
      double var15 = (this.L - var11) / 2.0;

      try {
         this.K(var1, var2, var3, var10, var13, var15, var11, var11);
         if (!c<"t">(-6850426522368706298L, var7)) {
            c<"t">(++var9, -6850353609218956502L, var7);
         }
      } catch (Pl var17) {
         throw c<"t">(var17, -6850247233710484299L, var7);
      }
   }

   static {
      long var18 = c ^ 38804751312640L;
      b();
      Cipher var7;
      Cipher var10000 = var7 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var18 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var8 = 1; var8 < 8; var8++) {
         var10003[var8] = (byte)(var18 << var8 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var13 = new long[4];
      int var10 = 0;
      String var11 = "<ÛCmê¾(üÿþb\u001f\u009b¬D]";
      int var12 = "<ÛCmê¾(üÿþb\u001f\u009b¬D]".length();
      byte var9 = 0;

      label33:
      while (true) {
         int var10001 = var9;
         var9 += 8;
         byte[] var14 = var11.substring(var10001, var9).getBytes("ISO-8859-1");
         long[] var21 = var13;
         var10001 = var10++;
         long var26 = (var14[0] & 255L) << 56
            | (var14[1] & 255L) << 48
            | (var14[2] & 255L) << 40
            | (var14[3] & 255L) << 32
            | (var14[4] & 255L) << 24
            | (var14[5] & 255L) << 16
            | (var14[6] & 255L) << 8
            | var14[7] & 255L;
         byte var30 = -1;

         while (true) {
            long var15 = var26;
            byte[] var17 = var7.doFinal(
               new byte[]{
                  (byte)(var15 >>> 56),
                  (byte)(var15 >>> 48),
                  (byte)(var15 >>> 40),
                  (byte)(var15 >>> 32),
                  (byte)(var15 >>> 24),
                  (byte)(var15 >>> 16),
                  (byte)(var15 >>> 8),
                  (byte)var15
               }
            );
            long var33 = (var17[0] & 255L) << 56
               | (var17[1] & 255L) << 48
               | (var17[2] & 255L) << 40
               | (var17[3] & 255L) << 32
               | (var17[4] & 255L) << 24
               | (var17[5] & 255L) << 16
               | (var17[6] & 255L) << 8
               | var17[7] & 255L;
            switch (var30) {
               case 0:
                  var21[var10001] = var33;
                  if (var9 >= var12) {
                     d = var13;
                     e = new ConcurrentHashMap();
                     Cipher var2;
                     var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var18 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var3 = 1; var3 < 8; var3++) {
                        var10003[var3] = (byte)(var18 << var3 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var4 = 2089286945408930574L;
                     byte[] var6 = var2.doFinal(
                        new byte[]{
                           (byte)(var4 >>> 56),
                           (byte)(var4 >>> 48),
                           (byte)(var4 >>> 40),
                           (byte)(var4 >>> 32),
                           (byte)(var4 >>> 24),
                           (byte)(var4 >>> 16),
                           (byte)(var4 >>> 8),
                           (byte)var4
                        }
                     );
                     long var29 = (var6[0] & 255L) << 56
                        | (var6[1] & 255L) << 48
                        | (var6[2] & 255L) << 40
                        | (var6[3] & 255L) << 32
                        | (var6[4] & 255L) << 24
                        | (var6[5] & 255L) << 16
                        | (var6[6] & 255L) << 8
                        | var6[7] & 255L;
                     byte var25 = -1;
                     long var0 = var29;
                     b = vQ.Q(var0, Lx.w);
                     return;
                  }
                  break;
               default:
                  var21[var10001] = var33;
                  if (var9 < var12) {
                     continue label33;
                  }

                  var11 = "§\u00adÌµ³»¸Ó9Þ@±¢,M¤";
                  var12 = "§\u00adÌµ³»¸Ó9Þ@±¢,M¤".length();
                  var9 = 0;
            }

            byte var24 = var9;
            var9 += 8;
            var14 = var11.substring(var24, var9).getBytes("ISO-8859-1");
            var21 = var13;
            var10001 = var10++;
            var26 = (var14[0] & 255L) << 56
               | (var14[1] & 255L) << 48
               | (var14[2] & 255L) << 40
               | (var14[3] & 255L) << 32
               | (var14[4] & 255L) << 24
               | (var14[5] & 255L) << 16
               | (var14[6] & 255L) << 8
               | var14[7] & 255L;
            var30 = 0;
         }
      }
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 6059;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = e.get(var14);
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
      long var5 = d[var3];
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
      Object[] var9 = (Object[])f.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            f.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/mv", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = e.putIfAbsent(var14, var17);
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
         throw new RuntimeException("a/mv" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (l[var4] != null) {
         return var4;
      }

      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 18;
         case 1 -> 41;
         case 2 -> 28;
         case 3 -> 12;
         case 4 -> 47;
         case 5 -> 25;
         case 6 -> 55;
         case 7 -> 48;
         case 8 -> 53;
         case 9 -> 60;
         case 10 -> 31;
         case 11 -> 8;
         case 12 -> 22;
         case 13 -> 58;
         case 14 -> 29;
         case 15 -> 20;
         case 16 -> 61;
         case 17 -> 3;
         case 18 -> 0;
         case 19 -> 24;
         case 20 -> 59;
         case 21 -> 34;
         case 22 -> 57;
         case 23 -> 1;
         case 24 -> 32;
         case 25 -> 27;
         case 26 -> 50;
         case 27 -> 5;
         case 28 -> 13;
         case 29 -> 23;
         case 30 -> 33;
         case 31 -> 45;
         case 32 -> 62;
         case 33 -> 26;
         case 34 -> 10;
         case 35 -> 2;
         case 36 -> 19;
         case 37 -> 38;
         case 38 -> 15;
         case 39 -> 11;
         case 40 -> 52;
         case 41 -> 14;
         case 42 -> 6;
         case 43 -> 35;
         case 44 -> 40;
         case 45 -> 44;
         case 46 -> 7;
         case 47 -> 42;
         case 48 -> 9;
         case 49 -> 43;
         case 50 -> 63;
         case 51 -> 17;
         case 52 -> 39;
         case 53 -> 51;
         case 54 -> 54;
         case 55 -> 56;
         case 56 -> 4;
         case 57 -> 21;
         case 58 -> 30;
         case 59 -> 37;
         case 60 -> 46;
         case 61 -> 36;
         case 62 -> 49;
         default -> 16;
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

      l[var4] = new String(var13);
      return var4;
   }

   private static void b() {
      j[0] = "P*2y";
      j[1] = boolean.class;
      l[1] = "java/lang/Boolean";
      j[2] = "\f1S\u001f";
      j[3] = int.class;
      l[3] = "java/lang/Integer";
      j[4] = void.class;
      l[4] = "java/lang/Void";
      j[5] = "\u0002\u001a&!";
      j[6] = "m0yv";
      j[7] = "\u0015 ]\\t*\u001e/L\u0013\u0015$\u0015$HI";
      j[8] = "c\u001eu\u0006K\u0015'\u0013\u007fJu\u001fZIr\u0002E\u00121\u0011\u007fD\u001b{";
      j[9] = "\u000b<ReT+\u001a*\u0005^gUR+@&Ml\u0005.\u000fn.";
      j[10] = "7R-_ixs_'\u0013Wy\u000e\u0005*[g\u007fe]'\u001d9\u00165\u0004y\u0011=sbN&\u0005W";
      j[11] = "\u0005\u000e\u0013\u0001\u0016SA\u0003\u0019M(S<Y\u0014\u0005\u0018TW\u0001\u0019CF=";
      j[12] = "\u0015H\u0015-SP\u0017C\bc0H.\u0013\u0019!OQGO\u00147U!\u0012@\u000b#@HNM\u001d90";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = j[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(l[var4], false, mv.class.getClassLoader());
            j[var4] = var5;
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
      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = l[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = c(var12, var10, var11);
         if (var13 != null) {
            j[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
               if (var13 != null) {
                  j[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = f(516320766199545L, 0L);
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
      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = l[var4];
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
            j[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(516320766199545L, 0L);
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
                  j[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = f(516320766199545L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'A' && var8 != 'H' && var8 != 'y' && var8 != 'F') {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)j[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 204) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 't') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)j[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'A') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'H') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'y') {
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

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/mv" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
