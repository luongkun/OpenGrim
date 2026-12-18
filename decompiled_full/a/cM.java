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
import java.util.Optional;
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

public class cM {
   private final String O;
   private final C0E L;
   private static final long a = odd.Iv(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[11];
   private static final String[] f = new String[11];

   public cM(String var1) {
      long var2 = a ^ 9087998278561L;
      long var4 = var2 ^ 46950370536963L;
      int var10000 = b<"S">(-4841851306336909890L, var2);
      super();
      int var6 = var10000;

      String var10001;
      label22: {
         label21: {
            try {
               var8 = this;
               var10001 = var1;
               if (var6 == 0) {
                  break label22;
               }

               if (var1 == null) {
                  break label21;
               }
            } catch (Pl var7) {
               throw b<"S">(var7, -4841865608353576379L, var2);
            }

            var10001 = var1;
            break label22;
         }

         var10001 = a<"v">(26158, 962176808881932002L ^ var2);
      }

      var8.O = var10001;
      this.L = b<"S">(new Object[]{this.O, var4}, -4841733850729976263L, var2);
   }

   public C0E l() {
      return this.L.O();
   }

   public Optional<CJQ> Q(String param1, String param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/cM.a J
      // 003: ldc2_w 140199190552555
      // 006: lxor
      // 007: lstore 3
      // 008: ldc2_w 6378291290204594676
      // 00b: lload 3
      // 00c: invokedynamic S (JJ)I bsm=a/cM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: istore 5
      // 013: aload 1
      // 014: iload 5
      // 016: ifeq 02a
      // 019: ifnull 053
      // 01c: goto 029
      // 01f: ldc2_w 6378305576161275407
      // 022: lload 3
      // 023: invokedynamic S (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/cM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 028: athrow
      // 029: aload 1
      // 02a: iload 5
      // 02c: ifeq 050
      // 02f: invokevirtual java/lang/String.isBlank ()Z
      // 032: ifne 053
      // 035: goto 042
      // 038: ldc2_w 6378305576161275407
      // 03b: lload 3
      // 03c: invokedynamic S (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/cM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 041: athrow
      // 042: aload 2
      // 043: goto 050
      // 046: ldc2_w 6378305576161275407
      // 049: lload 3
      // 04a: invokedynamic S (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/cM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04f: athrow
      // 050: ifnonnull 061
      // 053: invokestatic java/util/Optional.empty ()Ljava/util/Optional;
      // 056: areturn
      // 057: ldc2_w 6378305576161275407
      // 05a: lload 3
      // 05b: invokedynamic S (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/cM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 060: athrow
      // 061: aload 0
      // 062: getfield a/cM.L La/C0E;
      // 065: aload 1
      // 066: invokevirtual a/C0E.k (Ljava/lang/String;)La/CJQ;
      // 069: astore 6
      // 06b: aload 6
      // 06d: iload 5
      // 06f: ifeq 084
      // 072: ifnull 09c
      // 075: goto 082
      // 078: ldc2_w 6378305576161275407
      // 07b: lload 3
      // 07c: invokedynamic S (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/cM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 081: athrow
      // 082: aload 6
      // 084: iload 5
      // 086: ifeq 0ac
      // 089: invokevirtual a/CJQ.p ()Z
      // 08c: ifne 0aa
      // 08f: goto 09c
      // 092: ldc2_w 6378305576161275407
      // 095: lload 3
      // 096: invokedynamic S (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/cM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09b: athrow
      // 09c: invokestatic java/util/Optional.empty ()Ljava/util/Optional;
      // 09f: areturn
      // 0a0: ldc2_w 6378305576161275407
      // 0a3: lload 3
      // 0a4: invokedynamic S (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/cM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a9: athrow
      // 0aa: aload 6
      // 0ac: invokevirtual a/CJQ.e ()La/C0E;
      // 0af: astore 7
      // 0b1: aload 7
      // 0b3: sipush 8033
      // 0b6: ldc2_w 1635898823609048038
      // 0b9: lload 3
      // 0ba: lxor
      // 0bb: invokedynamic v (IJ)Ljava/lang/String; bsm=a/cM.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c0: invokevirtual a/C0E.k (Ljava/lang/String;)La/CJQ;
      // 0c3: astore 8
      // 0c5: aload 8
      // 0c7: iload 5
      // 0c9: ifeq 0de
      // 0cc: ifnull 0f6
      // 0cf: goto 0dc
      // 0d2: ldc2_w 6378305576161275407
      // 0d5: lload 3
      // 0d6: invokedynamic S (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/cM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0db: athrow
      // 0dc: aload 8
      // 0de: iload 5
      // 0e0: ifeq 106
      // 0e3: invokevirtual a/CJQ.G ()Z
      // 0e6: ifne 104
      // 0e9: goto 0f6
      // 0ec: ldc2_w 6378305576161275407
      // 0ef: lload 3
      // 0f0: invokedynamic S (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/cM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f5: athrow
      // 0f6: invokestatic java/util/Optional.empty ()Ljava/util/Optional;
      // 0f9: areturn
      // 0fa: ldc2_w 6378305576161275407
      // 0fd: lload 3
      // 0fe: invokedynamic S (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/cM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 103: athrow
      // 104: aload 8
      // 106: invokevirtual a/CJQ.n ()La/CJG;
      // 109: astore 9
      // 10b: aload 9
      // 10d: invokevirtual a/CJG.iterator ()Ljava/util/Iterator;
      // 110: astore 10
      // 112: aload 10
      // 114: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 119: ifeq 1c0
      // 11c: aload 10
      // 11e: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 123: checkcast a/CJQ
      // 126: astore 11
      // 128: aload 11
      // 12a: iload 5
      // 12c: ifeq 156
      // 12f: invokevirtual a/CJQ.p ()Z
      // 132: ifne 154
      // 135: goto 142
      // 138: ldc2_w 6378305576161275407
      // 13b: lload 3
      // 13c: invokedynamic S (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/cM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 141: athrow
      // 142: iload 5
      // 144: ifne 112
      // 147: goto 154
      // 14a: ldc2_w 6378305576161275407
      // 14d: lload 3
      // 14e: invokedynamic S (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/cM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 153: athrow
      // 154: aload 11
      // 156: invokevirtual a/CJQ.e ()La/C0E;
      // 159: astore 12
      // 15b: aload 12
      // 15d: iload 5
      // 15f: ifeq 18e
      // 162: aload 2
      // 163: invokevirtual a/C0E.M (Ljava/lang/String;)Z
      // 166: ifne 188
      // 169: goto 176
      // 16c: ldc2_w 6378305576161275407
      // 16f: lload 3
      // 170: invokedynamic S (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/cM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 175: athrow
      // 176: iload 5
      // 178: ifne 112
      // 17b: goto 188
      // 17e: ldc2_w 6378305576161275407
      // 181: lload 3
      // 182: invokedynamic S (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/cM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 187: athrow
      // 188: aload 12
      // 18a: aload 2
      // 18b: invokevirtual a/C0E.k (Ljava/lang/String;)La/CJQ;
      // 18e: astore 13
      // 190: aload 13
      // 192: iload 5
      // 194: ifeq 1bc
      // 197: ifnonnull 1b7
      // 19a: goto 1a7
      // 19d: ldc2_w 6378305576161275407
      // 1a0: lload 3
      // 1a1: invokedynamic S (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/cM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a6: athrow
      // 1a7: invokestatic java/util/Optional.empty ()Ljava/util/Optional;
      // 1aa: goto 1bf
      // 1ad: ldc2_w 6378305576161275407
      // 1b0: lload 3
      // 1b1: invokedynamic S (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/cM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b6: athrow
      // 1b7: aload 13
      // 1b9: invokevirtual a/CJQ.x ()La/CJQ;
      // 1bc: invokestatic java/util/Optional.of (Ljava/lang/Object;)Ljava/util/Optional;
      // 1bf: areturn
      // 1c0: invokestatic java/util/Optional.empty ()Ljava/util/Optional;
      // 1c3: areturn
      // try (8 -> 12): 13 a/Pl
      // try (18 -> 22): 23 a/Pl
      // try (20 -> 28): 29 a/Pl
      // try (33 -> 36): 36 a/Pl
      // try (45 -> 49): 50 a/Pl
      // try (55 -> 59): 60 a/Pl
      // try (57 -> 66): 66 a/Pl
      // try (81 -> 85): 86 a/Pl
      // try (91 -> 95): 96 a/Pl
      // try (93 -> 102): 102 a/Pl
      // try (119 -> 124): 125 a/Pl
      // try (122 -> 131): 132 a/Pl
      // try (139 -> 145): 146 a/Pl
      // try (142 -> 152): 153 a/Pl
      // try (161 -> 165): 166 a/Pl
      // try (164 -> 172): 172 a/Pl
   }

   private static C0E X(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 0
      // 01: dup
      // 02: bipush 1
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 2
      // 0b: pop
      // 0c: getstatic a/cM.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: ldc2_w -3052321119870150847
      // 15: lload 2
      // 16: invokedynamic S (JJ)I bsm=a/cM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: istore 4
      // 1d: aload 0
      // 1e: bipush 0
      // 1f: aaload
      // 20: checkcast java/lang/String
      // 23: invokestatic a/e0.i (Ljava/lang/String;)La/CJQ;
      // 26: astore 5
      // 28: aload 5
      // 2a: iload 4
      // 2c: ifne 41
      // 2f: ifnull 6c
      // 32: goto 3f
      // 35: ldc2_w -3053391843241893077
      // 38: lload 2
      // 39: invokedynamic S (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/cM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e: athrow
      // 3f: aload 5
      // 41: iload 4
      // 43: ifne 68
      // 46: invokevirtual a/CJQ.p ()Z
      // 49: ifeq 6c
      // 4c: goto 59
      // 4f: ldc2_w -3053391843241893077
      // 52: lload 2
      // 53: invokedynamic S (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/cM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58: athrow
      // 59: aload 5
      // 5b: goto 68
      // 5e: ldc2_w -3053391843241893077
      // 61: lload 2
      // 62: invokedynamic S (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/cM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 67: athrow
      // 68: invokevirtual a/CJQ.e ()La/C0E;
      // 6b: areturn
      // 6c: goto 71
      // 6f: astore 5
      // 71: new a/C0E
      // 74: dup
      // 75: invokespecial a/C0E.<init> ()V
      // 78: areturn
      // try (34 -> 42): 43 java/lang/Exception
      // try (32 -> 36): 37 java/lang/Exception
      // try (22 -> 26): 27 java/lang/Exception
      // try (16 -> 48): 50 java/lang/Exception
   }

   @Generated
   public String G() {
      return this.O;
   }

   @Generated
   public C0E t() {
      return this.L;
   }

   static {
      a();
      long var0 = a ^ 29467359887177L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[2];
      int var7 = 0;
      String var6 = "ô/tsvÀ©ßÏ9K\u000fþ\u0006ô»\u0010`ÊÝ´\u008djv\u00adB\u0006îô( à[";
      int var8 = "ô/tsvÀ©ßÏ9K\u000fþ\u0006ô»\u0010`ÊÝ´\u008djv\u00adB\u0006îô( à[".length();
      char var5 = 16;
      int var4 = -1;

      while (true) {
         byte[] var10 = var2.doFinal(var6.substring(++var4, var4 + var5).getBytes("ISO-8859-1"));
         String var13 = a(var10).intern();
         byte var10001 = -1;
         var9[var7++] = var13;
         if ((var4 += var5) >= var8) {
            b = var9;
            c = new ConcurrentHashMap();
            return;
         }

         var5 = var6.charAt(var4);
      }
   }

   private static Exception a(Exception var0) {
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 7169;
      UUID var10 = new UUID(var5, var1);
      Object var10000 = c.get(var10);
      if (var10000 != null) {
         return (String)var10000;
      }

      Object[] var4;
      try {
         Long var3 = Thread.currentThread().threadId();
         var4 = (Object[])d.get(var3);
         if (var4 == null) {
            var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            d.put(var3, var4);
         }
      } catch (Exception var11) {
         throw new RuntimeException("a/cM", var11);
      }

      byte[] var6 = new byte[8];
      var6[0] = (byte)(var1 >>> 56);

      for (int var7 = 1; var7 < 8; var7++) {
         var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
      }

      DESKeySpec var12 = new DESKeySpec(var6);
      SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var12);
      ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
      byte[] var9 = b[var5].getBytes("ISO-8859-1");
      String var13 = a(((Cipher)var4[0]).doFinal(var9));
      var10000 = c.putIfAbsent(var10, var13);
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
         throw new RuntimeException("a/cM" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 49;
         case 1 -> 43;
         case 2 -> 33;
         case 3 -> 8;
         case 4 -> 39;
         case 5 -> 27;
         case 6 -> 42;
         case 7 -> 19;
         case 8 -> 0;
         case 9 -> 35;
         case 10 -> 37;
         case 11 -> 9;
         case 12 -> 32;
         case 13 -> 10;
         case 14 -> 40;
         case 15 -> 52;
         case 16 -> 58;
         case 17 -> 28;
         case 18 -> 17;
         case 19 -> 3;
         case 20 -> 53;
         case 21 -> 24;
         case 22 -> 1;
         case 23 -> 2;
         case 24 -> 18;
         case 25 -> 26;
         case 26 -> 46;
         case 27 -> 48;
         case 28 -> 15;
         case 29 -> 11;
         case 30 -> 22;
         case 31 -> 47;
         case 32 -> 6;
         case 33 -> 59;
         case 34 -> 44;
         case 35 -> 12;
         case 36 -> 51;
         case 37 -> 61;
         case 38 -> 63;
         case 39 -> 38;
         case 40 -> 7;
         case 41 -> 16;
         case 42 -> 30;
         case 43 -> 34;
         case 44 -> 54;
         case 45 -> 25;
         case 46 -> 36;
         case 47 -> 13;
         case 48 -> 23;
         case 49 -> 60;
         case 50 -> 56;
         case 51 -> 57;
         case 52 -> 21;
         case 53 -> 14;
         case 54 -> 41;
         case 55 -> 55;
         case 56 -> 4;
         case 57 -> 20;
         case 58 -> 62;
         case 59 -> 50;
         case 60 -> 29;
         case 61 -> 5;
         case 62 -> 31;
         default -> 45;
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
      e[0] = ";I\fT";
      e[1] = "$(C-8a/'RbSu-,E8\u007fb ";
      e[2] = "'\\lG";
      e[3] = int.class;
      f[3] = "java/lang/Integer";
      e[4] = "e\u0012#H(9\u00102(G9vq<#L=,\u0005";
      e[5] = "TRT\u001ei";
      e[6] = "I9\u0014DV<B6\u0005\u000b72I=\u0001Q";
      e[7] = "EVaL:M\u001dN9RTL|\u001d0Q,^\u0015[#\u0002?2";
      e[8] = "'\u0018\\\u0004\u00139#\\Dd\u0004\t~\u0014V\u0006W6yU@Xm0w_O^R76I\u0011d";
      e[9] = "PxC\u0018:+\b`\u001b\u0006T\ri3\u0012\u0005,8\u0000u\u0001V?T";
      e[10] = "J)\\\\\u001c\u0002NmD<22\u0011-KL\u001f_\u001agTFb\tO.\u0012D\u000eV\u0012l\u0014<";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4], false, cM.class.getClassLoader());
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
            var12 = b(442762586887555L, 0L);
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
            var23 = b(442762586887555L, 0L);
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
            var23 = b(442762586887555L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'R' && var8 != 'K' && var8 != 222 && var8 != 't') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 242) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'S') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'R') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'K') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 222) {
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
         throw new RuntimeException("a/cM" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
