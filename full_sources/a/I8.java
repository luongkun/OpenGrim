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

public class I8 extends IF {
   private static final long ab = odd.rZ(MethodHandles.lookup().lookupClass());
   private static final long[] db;
   private static final ConcurrentMap eb;
   private static final Map gb = new HashMap(13);
   private static final Object[] ib = new Object[19];
   private static final String[] kb = new String[19];

   @Override
   protected void I(float param1, float param2, float param3, float param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/I8.ab J
      // 003: ldc2_w 20934285794403
      // 006: lxor
      // 007: lstore 5
      // 009: aload 0
      // 00a: fload 1
      // 00b: fload 2
      // 00c: fload 3
      // 00d: fload 4
      // 00f: invokespecial a/IF.I (FFFF)V
      // 012: aload 0
      // 013: ldc2_w -9072744965766851883
      // 016: lload 5
      // 018: invokedynamic w (Ljava/lang/Object;JJ)F bsm=a/I8.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01d: fstore 8
      // 01f: ldc2_w -9072555640482804429
      // 022: lload 5
      // 024: invokedynamic A (JJ)I bsm=a/I8.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 029: aload 0
      // 02a: ldc2_w -9072995066037330748
      // 02d: lload 5
      // 02f: invokedynamic w (Ljava/lang/Object;JJ)F bsm=a/I8.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 034: fstore 9
      // 036: bipush 0
      // 037: istore 10
      // 039: istore 7
      // 03b: iload 10
      // 03d: aload 0
      // 03e: ldc2_w -9072824600446783381
      // 041: lload 5
      // 043: invokedynamic w (Ljava/lang/Object;JJ)I bsm=a/I8.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 048: if_icmpge 0a7
      // 04b: aload 0
      // 04c: iload 10
      // 04e: ldc2_w -9072649448985291213
      // 051: lload 5
      // 053: invokedynamic w (Ljava/lang/Object;IJJ)La/OB; bsm=a/I8.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 058: astore 11
      // 05a: fload 8
      // 05c: aload 11
      // 05e: ldc2_w -9072926776944995715
      // 061: lload 5
      // 063: invokedynamic w (Ljava/lang/Object;JJ)F bsm=a/I8.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 068: aload 11
      // 06a: ldc2_w -9072858512728193503
      // 06d: lload 5
      // 06f: invokedynamic w (Ljava/lang/Object;JJ)F bsm=a/I8.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 074: fadd
      // 075: iload 7
      // 077: ifeq 0b4
      // 07a: invokestatic java/lang/Math.max (FF)F
      // 07d: fstore 8
      // 07f: iload 7
      // 081: fload 9
      // 083: aload 11
      // 085: ldc2_w -9072632220778269195
      // 088: lload 5
      // 08a: invokedynamic w (Ljava/lang/Object;JJ)F bsm=a/I8.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08f: aload 11
      // 091: ldc2_w -9074626383282397808
      // 094: lload 5
      // 096: invokedynamic w (Ljava/lang/Object;JJ)F bsm=a/I8.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09b: fadd
      // 09c: invokestatic java/lang/Math.max (FF)F
      // 09f: fstore 9
      // 0a1: iinc 10 1
      // 0a4: ifne 03b
      // 0a7: fload 8
      // 0a9: aload 0
      // 0aa: ldc2_w -9072744965766851883
      // 0ad: lload 5
      // 0af: invokedynamic w (Ljava/lang/Object;JJ)F bsm=a/I8.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b4: fcmpl
      // 0b5: dup
      // 0b6: istore 12
      // 0b8: iload 7
      // 0ba: ifeq 105
      // 0bd: ifne 0e6
      // 0c0: goto 0ce
      // 0c3: ldc2_w -9074503232071562275
      // 0c6: lload 5
      // 0c8: invokedynamic A (Ljava/lang/Object;JJ)La/Pl; bsm=a/I8.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cd: athrow
      // 0ce: iload 12
      // 0d0: sipush 8873
      // 0d3: ldc2_w 296065247544503238
      // 0d6: lload 5
      // 0d8: lxor
      // 0d9: invokedynamic a (IJ)I bsm=a/I8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0de: ixor
      // 0df: istore 13
      // 0e1: iload 7
      // 0e3: ifne 18a
      // 0e6: iload 12
      // 0e8: sipush 13836
      // 0eb: ldc2_w 6734014838024372064
      // 0ee: lload 5
      // 0f0: lxor
      // 0f1: invokedynamic a (IJ)I bsm=a/I8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f6: ixor
      // 0f7: goto 105
      // 0fa: ldc2_w -9074503232071562275
      // 0fd: lload 5
      // 0ff: invokedynamic A (Ljava/lang/Object;JJ)La/Pl; bsm=a/I8.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 104: athrow
      // 105: istore 13
      // 107: iload 7
      // 109: ifne 18a
      // 10c: fload 9
      // 10e: aload 0
      // 10f: ldc2_w -9072995066037330748
      // 112: lload 5
      // 114: invokedynamic w (Ljava/lang/Object;JJ)F bsm=a/I8.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 119: fcmpl
      // 11a: iload 7
      // 11c: ifeq 16a
      // 11f: goto 12d
      // 122: ldc2_w -9074503232071562275
      // 125: lload 5
      // 127: invokedynamic A (Ljava/lang/Object;JJ)La/Pl; bsm=a/I8.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12c: athrow
      // 12d: dup
      // 12e: istore 12
      // 130: ifeq 14b
      // 133: iload 12
      // 135: sipush 17164
      // 138: ldc2_w 4825264892516141665
      // 13b: lload 5
      // 13d: lxor
      // 13e: invokedynamic a (IJ)I bsm=a/I8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 143: ixor
      // 144: istore 13
      // 146: iload 7
      // 148: ifne 18a
      // 14b: iload 12
      // 14d: sipush 4279
      // 150: ldc2_w 8944325589978995161
      // 153: lload 5
      // 155: lxor
      // 156: invokedynamic a (IJ)I bsm=a/I8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15b: ixor
      // 15c: goto 16a
      // 15f: ldc2_w -9074503232071562275
      // 162: lload 5
      // 164: invokedynamic A (Ljava/lang/Object;JJ)La/Pl; bsm=a/I8.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 169: athrow
      // 16a: istore 13
      // 16c: iload 7
      // 16e: ifne 18a
      // 171: aload 0
      // 172: fload 8
      // 174: fload 2
      // 175: invokestatic java/lang/Math.min (FF)F
      // 178: fload 9
      // 17a: fload 4
      // 17c: invokestatic java/lang/Math.min (FF)F
      // 17f: ldc2_w -9074743494403181246
      // 182: lload 5
      // 184: invokedynamic w (Ljava/lang/Object;FFJJ)V bsm=a/I8.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 189: return
      // 18a: iload 13
      // 18c: iload 12
      // 18e: ixor
      // 18f: sipush 17164
      // 192: ldc2_w 4825264892516141665
      // 195: lload 5
      // 197: lxor
      // 198: invokedynamic a (IJ)I bsm=a/I8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19d: ixor
      // 19e: tableswitch 30 0 3 -45 -45 -146 -21
      // 1bc: aconst_null
      // 1bd: athrow
      // try (75 -> 78): 79 a/Pl
      // try (91 -> 100): 101 a/Pl
      // try (106 -> 116): 117 a/Pl
      // try (132 -> 141): 142 a/Pl
   }

   static {
      f();
      long var0 = ab ^ 104597209739118L;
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
      String var6 = "Un\b4ÅgÒS\nL&\u000eí\u0019J\u009b";
      int var7 = "Un\b4ÅgÒS\nL&\u000eí\u0019J\u009b".length();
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
                     db = var8;
                     eb = new ConcurrentHashMap();
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var21;
                  if (var4 < var7) {
                     continue label23;
                  }

                  var6 = "=Ód\u0094¹{ÒKû ¾\u0097ê\u000bð\u0091";
                  var7 = "=Ód\u0094¹{ÒKû ¾\u0097ê\u000bð\u0091".length();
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

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 19321;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = eb.get(var14);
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
      long var5 = db[var3];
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
      Object[] var9 = (Object[])gb.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            gb.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/I8", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = eb.putIfAbsent(var14, var17);
      if (var10000 == null) {
         var10000 = var17;
      }

      return (Integer)var10000;
   }

   private static int b(int var0, long var1, int var3, int var4, long var5) {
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
      var1.setTarget(MethodHandles.insertArguments("b", 0, var4, var5, var7));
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
         throw new RuntimeException("a/I8" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int i(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (kb[var4] != null) {
         return var4;
      }

      Object var5 = ib[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 49;
         case 1 -> 59;
         case 2 -> 32;
         case 3 -> 62;
         case 4 -> 58;
         case 5 -> 16;
         case 6 -> 4;
         case 7 -> 6;
         case 8 -> 28;
         case 9 -> 10;
         case 10 -> 54;
         case 11 -> 12;
         case 12 -> 9;
         case 13 -> 31;
         case 14 -> 57;
         case 15 -> 11;
         case 16 -> 35;
         case 17 -> 5;
         case 18 -> 52;
         case 19 -> 61;
         case 20 -> 2;
         case 21 -> 60;
         case 22 -> 55;
         case 23 -> 17;
         case 24 -> 53;
         case 25 -> 50;
         case 26 -> 44;
         case 27 -> 37;
         case 28 -> 13;
         case 29 -> 20;
         case 30 -> 23;
         case 31 -> 48;
         case 32 -> 25;
         case 33 -> 41;
         case 34 -> 3;
         case 35 -> 14;
         case 36 -> 8;
         case 37 -> 56;
         case 38 -> 43;
         case 39 -> 24;
         case 40 -> 18;
         case 41 -> 21;
         case 42 -> 40;
         case 43 -> 22;
         case 44 -> 27;
         case 45 -> 38;
         case 46 -> 15;
         case 47 -> 0;
         case 48 -> 19;
         case 49 -> 26;
         case 50 -> 7;
         case 51 -> 39;
         case 52 -> 1;
         case 53 -> 46;
         case 54 -> 29;
         case 55 -> 34;
         case 56 -> 30;
         case 57 -> 51;
         case 58 -> 47;
         case 59 -> 36;
         case 60 -> 42;
         case 61 -> 45;
         case 62 -> 63;
         default -> 33;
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

      kb[var4] = new String(var13);
      return var4;
   }

   private static void f() {
      ib[0] = "w:T ";
      ib[1] = float.class;
      kb[1] = "java/lang/Float";
      ib[2] = "\u0002KOR";
      ib[3] = "/?\u0002<";
      ib[4] = int.class;
      kb[4] = "java/lang/Integer";
      ib[5] = void.class;
      kb[5] = "java/lang/Void";
      ib[6] = "G(SR";
      ib[7] = "\u0001v@K(~\nyQ\u0004Ip\u0001rU^";
      ib[8] = "TN5G\u0010PJDc)\u0000;\r\u0010!\u0019]WDC;Rb";
      ib[9] = ";\u0018\r\u007f#S8\u001aBr\u0019W\u0002CA6)\u0013n\n\u0012,b,";
      ib[10] = "7\u0000S{d\u00064\u0002\u001cv^>\u000eYMv#@gSYt&y";
      ib[11] = "s<\u0004x\u001erm6R\u00164\u0019*b\u0010&Suc1\nml";
      ib[12] = "^|^y.l]~\u0011t\u0014qg%@ti*\u000e/Tvl\u0013\u0007}C&fx\u0019w\u0015H";
      ib[13] = "BpD8?ZAr\u000b5\u0005}{+\bq5\u001a\u0017b[k~%";
      ib[14] = "d[$o\u001aN0\u000eav{\u0014^\\s0\u0006M7Vg2\u0003t";
      ib[15] = ";?l/7\\%5:A,7baxqz[+2b:E";
      ib[16] = "Y!\u0019,O\u0019G+OBFr\u0000\u007f\rr\u0002\u001eI,\u00179=";
      ib[17] = "\n\u0018U.o2\t\u001a\u001a#U\f3C\u0019ger_\nJ}.M\nG\\/j!C\u0014FdUvQ\u0011NslpSK\u0015\u001f";
      ib[18] = "$N\u0019\u0003_T'LV\u000eeB\u001d\u0010\r\r\bYdOSJZ+!IW_\u0017R~\u0017\u0010\re";
   }

   private static Class j(long var0, long var2) {
      Class var5 = null;
      int var4 = i(var0, var2);
      Object var6 = ib[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(kb[var4], false, I8.class.getClassLoader());
            ib[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field e(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field f(Class var0, String var1, Class var2) {
      Field var3 = e(var0, var1, var2);
      if (var3 != null) {
         return var3;
      }

      Class[] var4 = var0.getInterfaces();
      if (var4 != null) {
         for (int var5 = 0; var5 < var4.length; var5++) {
            var3 = f(var4[var5], var1, var2);
            if (var3 != null) {
               return var3;
            }
         }
      }

      return null;
   }

   private static Field k(long var0, long var2) {
      int var4 = i(var0, var2);
      Object var5 = ib[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = kb[var4];
      int var7 = var6.indexOf(8);
      Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = j(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = e(var12, var10, var11);
         if (var13 != null) {
            ib[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = f(var14[var15], var10, var11);
               if (var13 != null) {
                  ib[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = j(496921964661925L, 0L);
         }
      }
   }

   private static Method e(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method f(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = e(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      }

      Class[] var6 = var0.getInterfaces();
      if (var6 != null) {
         for (int var7 = 0; var7 < var6.length; var7++) {
            var5 = f(var6[var7], var1, var2, var3, var4);
            if (var5 != null) {
               return var5;
            }
         }
      }

      return null;
   }

   private static Method l(long var0, long var2) {
      int var4 = i(var0, var2);
      Object var5 = ib[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = kb[var4];
      int var7 = var6.indexOf(8);
      Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
         var15 = j(Long.parseLong(var6.substring(var12, var17), 36), 0L);
         if (var16 < var13) {
            var14[var16] = var15;
         }

         var12 = var17 + 1;
      }

      Class var23 = var8;

      while (true) {
         Method var26 = e(var23, var10, var15, var13, var14);
         if (var26 != null) {
            ib[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = j(496921964661925L, 0L);
            break;
         }
      }

      var23 = var8;

      while (true) {
         Class[] var27;
         if ((var27 = var23.getInterfaces()) != null) {
            for (int var18 = 0; var18 < var27.length; var18++) {
               Method var19 = f(var27[var18], var10, var15, var13, var14);
               if (var19 != null) {
                  ib[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = j(496921964661925L, 0L);
         }
      }
   }

   private static MethodHandle c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 205 && var8 != 250 && var8 != 'p' && var8 != 'b') {
            var11 = l(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)ib[i(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'w') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'A') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)ib[i(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 205) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 250) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'p') {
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

   private static Object c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = c(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/I8" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
