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
import lombok.Generated;

public class HB extends HS {
   private String A;
   private static final long d = odd.Jv(MethodHandles.lookup().lookupClass());
   private static final String i;
   private static final long[] o;
   private static final ConcurrentMap q;
   private static final Map r;
   private static final Object[] w = new Object[12];
   private static final String[] x = new String[12];

   @Generated
   public String h() {
      return this.A;
   }

   @Generated
   public HB H(String var1) {
      this.A = var1;
      return this;
   }

   @Generated
   @Override
   public String toString() {
      long var1 = d ^ 88221351363637L;
      return i;
   }

   @Generated
   @Override
   public boolean equals(Object param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/HB.d J
      // 003: ldc2_w 39073150799781
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 9098269381429670126
      // 00b: lload 2
      // 00c: invokedynamic F (JJ)I bsm=a/HB.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: istore 4
      // 013: aload 1
      // 014: iload 4
      // 016: ifeq 037
      // 019: aload 0
      // 01a: if_acmpne 036
      // 01d: goto 02a
      // 020: ldc2_w 9097473931113749322
      // 023: lload 2
      // 024: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/HB.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 029: athrow
      // 02a: bipush 1
      // 02b: ireturn
      // 02c: ldc2_w 9097473931113749322
      // 02f: lload 2
      // 030: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/HB.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 035: athrow
      // 036: aload 1
      // 037: iload 4
      // 039: ifeq 05c
      // 03c: instanceof a/HB
      // 03f: ifne 05b
      // 042: goto 04f
      // 045: ldc2_w 9097473931113749322
      // 048: lload 2
      // 049: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/HB.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04e: athrow
      // 04f: bipush 0
      // 050: ireturn
      // 051: ldc2_w 9097473931113749322
      // 054: lload 2
      // 055: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/HB.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05a: athrow
      // 05b: aload 1
      // 05c: checkcast a/HB
      // 05f: astore 5
      // 061: aload 5
      // 063: iload 4
      // 065: ifeq 08f
      // 068: aload 0
      // 069: ldc2_w 9098158772605559098
      // 06c: lload 2
      // 06d: invokedynamic Ó (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/HB.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 072: ifne 08e
      // 075: goto 082
      // 078: ldc2_w 9097473931113749322
      // 07b: lload 2
      // 07c: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/HB.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 081: athrow
      // 082: bipush 0
      // 083: ireturn
      // 084: ldc2_w 9097473931113749322
      // 087: lload 2
      // 088: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/HB.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08d: athrow
      // 08e: aload 0
      // 08f: iload 4
      // 091: ifeq 0b5
      // 094: aload 1
      // 095: invokespecial a/HS.equals (Ljava/lang/Object;)Z
      // 098: ifne 0b4
      // 09b: goto 0a8
      // 09e: ldc2_w 9097473931113749322
      // 0a1: lload 2
      // 0a2: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/HB.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a7: athrow
      // 0a8: bipush 0
      // 0a9: ireturn
      // 0aa: ldc2_w 9097473931113749322
      // 0ad: lload 2
      // 0ae: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/HB.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b3: athrow
      // 0b4: aload 0
      // 0b5: ldc2_w 9098211095853516821
      // 0b8: lload 2
      // 0b9: invokedynamic Ó (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=a/HB.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0be: astore 6
      // 0c0: aload 5
      // 0c2: ldc2_w 9098211095853516821
      // 0c5: lload 2
      // 0c6: invokedynamic Ó (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=a/HB.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cb: astore 7
      // 0cd: aload 6
      // 0cf: iload 4
      // 0d1: ifeq 105
      // 0d4: ifnonnull 103
      // 0d7: goto 0e4
      // 0da: ldc2_w 9097473931113749322
      // 0dd: lload 2
      // 0de: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/HB.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e3: athrow
      // 0e4: aload 7
      // 0e6: ifnull 12b
      // 0e9: goto 0f6
      // 0ec: ldc2_w 9097473931113749322
      // 0ef: lload 2
      // 0f0: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/HB.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f5: athrow
      // 0f6: goto 11f
      // 0f9: ldc2_w 9097473931113749322
      // 0fc: lload 2
      // 0fd: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/HB.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 102: athrow
      // 103: aload 6
      // 105: aload 7
      // 107: invokevirtual java/lang/Object.equals (Ljava/lang/Object;)Z
      // 10a: iload 4
      // 10c: ifeq 12c
      // 10f: ifne 12b
      // 112: goto 11f
      // 115: ldc2_w 9097473931113749322
      // 118: lload 2
      // 119: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/HB.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11e: athrow
      // 11f: bipush 0
      // 120: ireturn
      // 121: ldc2_w 9097473931113749322
      // 124: lload 2
      // 125: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/HB.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12a: athrow
      // 12b: bipush 1
      // 12c: ireturn
      // try (8 -> 13): 14 a/Pl
      // try (11 -> 20): 20 a/Pl
      // try (25 -> 29): 30 a/Pl
      // try (27 -> 36): 36 a/Pl
      // try (43 -> 51): 52 a/Pl
      // try (46 -> 58): 58 a/Pl
      // try (63 -> 68): 69 a/Pl
      // try (65 -> 75): 75 a/Pl
      // try (89 -> 93): 94 a/Pl
      // try (92 -> 100): 101 a/Pl
      // try (98 -> 106): 106 a/Pl
      // try (111 -> 116): 117 a/Pl
      // try (115 -> 123): 123 a/Pl
   }

   @Generated
   @Override
   protected boolean y(Object var1) {
      return var1 instanceof HB;
   }

   @Generated
   @Override
   public int hashCode() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/HB.d J
      // 03: ldc2_w 131794697186746
      // 06: lxor
      // 07: lstore 1
      // 08: sipush 15041
      // 0b: ldc2_w 90740323835587571
      // 0e: lload 1
      // 0f: lxor
      // 10: invokedynamic e (IJ)I bsm=a/HB.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15: istore 4
      // 17: aload 0
      // 18: invokespecial a/HS.hashCode ()I
      // 1b: istore 5
      // 1d: ldc2_w -7179682975650659231
      // 20: lload 1
      // 21: invokedynamic F (JJ)I bsm=a/HB.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26: aload 0
      // 27: ldc2_w -7179860831553705462
      // 2a: lload 1
      // 2b: invokedynamic Ó (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=a/HB.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30: astore 6
      // 32: istore 3
      // 33: iload 5
      // 35: sipush 15041
      // 38: ldc2_w 90740323835587571
      // 3b: lload 1
      // 3c: lxor
      // 3d: invokedynamic e (IJ)I bsm=a/HB.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42: imul
      // 43: aload 6
      // 45: iload 3
      // 46: ifne 75
      // 49: ifnonnull 73
      // 4c: goto 59
      // 4f: ldc2_w -7178759780352870059
      // 52: lload 1
      // 53: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/HB.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58: athrow
      // 59: sipush 23106
      // 5c: ldc2_w 6991007011997961073
      // 5f: lload 1
      // 60: lxor
      // 61: invokedynamic e (IJ)I bsm=a/HB.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 66: goto 78
      // 69: ldc2_w -7178759780352870059
      // 6c: lload 1
      // 6d: invokedynamic F (Ljava/lang/Object;JJ)La/Pl; bsm=a/HB.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 72: athrow
      // 73: aload 6
      // 75: invokevirtual java/lang/Object.hashCode ()I
      // 78: iadd
      // 79: istore 5
      // 7b: iload 5
      // 7d: ireturn
      // try (22 -> 33): 34 a/Pl
      // try (32 -> 44): 44 a/Pl
   }

   static {
      d();
      long var11 = d ^ 96911570944291L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var15 = var13.doFinal("&\u009dÁÃÃëkIX5>\fÝ\u0090fa\u001cãµlÊÍ´Ú".getBytes("ISO-8859-1"));
      String var19 = b(var15).intern();
      int var10001 = -1;
      i = var19;
      r = new HashMap(13);
      Cipher var0;
      var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var6 = new long[2];
      int var3 = 0;
      String var4 = "«\u0092ÿÂ\u0015sÚH Ò!\u0083ú\r»Ë";
      int var5 = "«\u0092ÿÂ\u0015sÚH Ò!\u0083ú\r»Ë".length();
      byte var2 = 0;

      do {
         var10001 = var2;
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
         byte var22 = -1;
         var6[var10001] = var10004;
      } while (var2 < var5);

      o = var6;
      q = new ConcurrentHashMap();
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static String b(byte[] var0) {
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

   private static int c(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 3436;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = q.get(var14);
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
      long var5 = o[var3];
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
      Object[] var9 = (Object[])r.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            r.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/HB", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = q.putIfAbsent(var14, var17);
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

   private static int c(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = c(var4, var5);
      var1.setTarget(MethodHandles.insertArguments("b", 0, var4, var5, var7));
      return var7;
   }

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/HB" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (x[var4] != null) {
         return var4;
      }

      Object var5 = w[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 51;
         case 1 -> 63;
         case 2 -> 56;
         case 3 -> 58;
         case 4 -> 8;
         case 5 -> 35;
         case 6 -> 60;
         case 7 -> 6;
         case 8 -> 32;
         case 9 -> 52;
         case 10 -> 5;
         case 11 -> 36;
         case 12 -> 12;
         case 13 -> 57;
         case 14 -> 61;
         case 15 -> 54;
         case 16 -> 55;
         case 17 -> 9;
         case 18 -> 19;
         case 19 -> 34;
         case 20 -> 30;
         case 21 -> 15;
         case 22 -> 33;
         case 23 -> 23;
         case 24 -> 46;
         case 25 -> 3;
         case 26 -> 43;
         case 27 -> 37;
         case 28 -> 48;
         case 29 -> 44;
         case 30 -> 7;
         case 31 -> 53;
         case 32 -> 24;
         case 33 -> 50;
         case 34 -> 2;
         case 35 -> 38;
         case 36 -> 4;
         case 37 -> 59;
         case 38 -> 42;
         case 39 -> 28;
         case 40 -> 39;
         case 41 -> 47;
         case 42 -> 10;
         case 43 -> 31;
         case 44 -> 20;
         case 45 -> 26;
         case 46 -> 22;
         case 47 -> 27;
         case 48 -> 18;
         case 49 -> 41;
         case 50 -> 21;
         case 51 -> 45;
         case 52 -> 25;
         case 53 -> 11;
         case 54 -> 49;
         case 55 -> 17;
         case 56 -> 1;
         case 57 -> 0;
         case 58 -> 13;
         case 59 -> 29;
         case 60 -> 14;
         case 61 -> 40;
         case 62 -> 16;
         default -> 62;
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

      x[var4] = new String(var13);
      return var4;
   }

   private static void d() {
      w[0] = "3g0v";
      w[1] = "Xs\u0013a";
      w[2] = "\u0012'!IZ(\u0019(0\u0006'0\n/9O";
      w[3] = "\u0015]Ia";
      w[4] = int.class;
      x[4] = "java/lang/Integer";
      w[5] = "\u000e\u000fX0uf\u0005\u0000I\u007f\u0014h\u000e\u000bM%";
      w[6] = boolean.class;
      x[6] = "java/lang/Boolean";
      w[7] = "\f\u000bL,(;T\bYP+\u0003\fN\u00182?3I\tS:B:\nAJ-r\u007fM\nBP";
      w[8] = "\u0007+Q&V,_(DZ\\\u0014\u0007)\f%A}E1\u00041<";
      w[9] = "{Cf\u001aUD#@sfN|yFb\u001c\u0005A>\u0001<\u001a?@;Dh\fCG=Dff";
      w[10] = "%t3yy\u0013o\"4e\u0019V\u001f(\"$f\u0019cj;o}(";
      w[11] = "qPa%z\u0017;\u0006f9\u001auK\fpxe\u001d7Ni3~,";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = w[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(x[var4], false, HB.class.getClassLoader());
            w[var4] = var5;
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
      Object var5 = w[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = x[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = c(var12, var10, var11);
         if (var13 != null) {
            w[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
               if (var13 != null) {
                  w[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = f(396346481640245L, 0L);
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
      Object var5 = w[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = x[var4];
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
            w[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(396346481640245L, 0L);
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
                  w[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = f(396346481640245L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'r' && var8 != 219 && var8 != 246 && var8 != 240) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)w[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 211) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'F') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)w[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'r') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 219) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 246) {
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

   private static CallSite e(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/HB" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
