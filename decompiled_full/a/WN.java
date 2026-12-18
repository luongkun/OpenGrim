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

public interface WN {
   long a = odd.fd(MethodHandles.lookup().lookupClass());
   String d;
   long[] e;
   ConcurrentMap f;
   Map g;
   Object[] h = new Object[7];
   String[] i = new String[7];

   int[] l();

   a_ Y();

   void c(CN4 var1);

   default a_ L() {
      return new yv(this);
   }

   default String Q() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/WN.a J
      // 003: ldc2_w 131560511709323
      // 006: lxor
      // 007: lstore 1
      // 008: ldc2_w 4731305291604786000
      // 00b: lload 1
      // 00c: invokedynamic ¢ (JJ)I bsm=a/WN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: aload 0
      // 012: invokeinterface a/WN.l ()[I 1
      // 017: invokestatic a/Pb.Z ([I)Ljava/lang/String;
      // 01a: astore 4
      // 01c: istore 3
      // 01d: aload 4
      // 01f: iload 3
      // 020: ifne 063
      // 023: invokevirtual java/lang/String.isBlank ()Z
      // 026: ifeq 044
      // 029: goto 036
      // 02c: ldc2_w 4731057567661042958
      // 02f: lload 1
      // 030: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/WN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 035: athrow
      // 036: getstatic a/WN.d Ljava/lang/String;
      // 039: areturn
      // 03a: ldc2_w 4731057567661042958
      // 03d: lload 1
      // 03e: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/WN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 043: athrow
      // 044: aload 4
      // 046: sipush 26527
      // 049: ldc2_w 7546911061176526549
      // 04c: lload 1
      // 04d: lxor
      // 04e: invokedynamic h (IJ)I bsm=a/WN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 053: sipush 25497
      // 056: ldc2_w 5972159457565778642
      // 059: lload 1
      // 05a: lxor
      // 05b: invokedynamic h (IJ)I bsm=a/WN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 060: invokevirtual java/lang/String.replace (CC)Ljava/lang/String;
      // 063: ldc "_"
      // 065: invokevirtual java/lang/String.split (Ljava/lang/String;)[Ljava/lang/String;
      // 068: astore 5
      // 06a: new java/lang/StringBuilder
      // 06d: dup
      // 06e: invokespecial java/lang/StringBuilder.<init> ()V
      // 071: astore 6
      // 073: aload 5
      // 075: astore 7
      // 077: aload 7
      // 079: arraylength
      // 07a: istore 8
      // 07c: bipush 0
      // 07d: istore 9
      // 07f: iload 9
      // 081: iload 8
      // 083: if_icmpge 15b
      // 086: aload 7
      // 088: iload 9
      // 08a: aaload
      // 08b: astore 10
      // 08d: iload 3
      // 08e: ifne 183
      // 091: aload 10
      // 093: invokevirtual java/lang/String.isBlank ()Z
      // 096: iload 3
      // 097: ifne 0eb
      // 09a: goto 0a7
      // 09d: ldc2_w 4731057567661042958
      // 0a0: lload 1
      // 0a1: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/WN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a6: athrow
      // 0a7: ifeq 0c8
      // 0aa: goto 0b7
      // 0ad: ldc2_w 4731057567661042958
      // 0b0: lload 1
      // 0b1: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/WN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b6: athrow
      // 0b7: iload 3
      // 0b8: ifeq 154
      // 0bb: goto 0c8
      // 0be: ldc2_w 4731057567661042958
      // 0c1: lload 1
      // 0c2: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/WN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c7: athrow
      // 0c8: aload 6
      // 0ca: iload 3
      // 0cb: ifne 11d
      // 0ce: goto 0db
      // 0d1: ldc2_w 4731057567661042958
      // 0d4: lload 1
      // 0d5: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/WN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0da: athrow
      // 0db: invokevirtual java/lang/StringBuilder.isEmpty ()Z
      // 0de: goto 0eb
      // 0e1: ldc2_w 4731057567661042958
      // 0e4: lload 1
      // 0e5: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/WN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ea: athrow
      // 0eb: ifne 10e
      // 0ee: aload 6
      // 0f0: sipush 24089
      // 0f3: ldc2_w 7015736021150539600
      // 0f6: lload 1
      // 0f7: lxor
      // 0f8: invokedynamic h (IJ)I bsm=a/WN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fd: invokevirtual java/lang/StringBuilder.append (C)Ljava/lang/StringBuilder;
      // 100: pop
      // 101: goto 10e
      // 104: ldc2_w 4731057567661042958
      // 107: lload 1
      // 108: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/WN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10d: athrow
      // 10e: aload 6
      // 110: aload 10
      // 112: bipush 0
      // 113: bipush 1
      // 114: invokevirtual java/lang/String.substring (II)Ljava/lang/String;
      // 117: invokevirtual java/lang/String.toUpperCase ()Ljava/lang/String;
      // 11a: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 11d: pop
      // 11e: iload 3
      // 11f: ifne 157
      // 122: aload 10
      // 124: invokevirtual java/lang/String.length ()I
      // 127: bipush 1
      // 128: if_icmple 154
      // 12b: goto 138
      // 12e: ldc2_w 4731057567661042958
      // 131: lload 1
      // 132: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/WN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 137: athrow
      // 138: aload 6
      // 13a: aload 10
      // 13c: bipush 1
      // 13d: invokevirtual java/lang/String.substring (I)Ljava/lang/String;
      // 140: invokevirtual java/lang/String.toLowerCase ()Ljava/lang/String;
      // 143: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 146: pop
      // 147: goto 154
      // 14a: ldc2_w 4731057567661042958
      // 14d: lload 1
      // 14e: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/WN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 153: athrow
      // 154: iinc 9 1
      // 157: iload 3
      // 158: ifeq 07f
      // 15b: aload 6
      // 15d: iload 3
      // 15e: ifne 185
      // 161: invokevirtual java/lang/StringBuilder.isEmpty ()Z
      // 164: ifeq 183
      // 167: goto 174
      // 16a: ldc2_w 4731057567661042958
      // 16d: lload 1
      // 16e: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/WN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 173: athrow
      // 174: aload 4
      // 176: goto 188
      // 179: ldc2_w 4731057567661042958
      // 17c: lload 1
      // 17d: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/WN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 182: athrow
      // 183: aload 6
      // 185: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 188: areturn
      // try (12 -> 17): 18 a/Pl
      // try (15 -> 24): 24 a/Pl
      // try (61 -> 67): 68 a/Pl
      // try (63 -> 73): 74 a/Pl
      // try (72 -> 80): 81 a/Pl
      // try (78 -> 88): 89 a/Pl
      // try (85 -> 94): 95 a/Pl
      // try (99 -> 108): 109 a/Pl
      // try (120 -> 127): 128 a/Pl
      // try (123 -> 139): 140 a/Pl
      // try (147 -> 152): 153 a/Pl
      // try (150 -> 159): 159 a/Pl
   }

   static {
      a();
      long var11 = a ^ 134437027631072L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var15 = var13.doFinal("ú\u00ad\u007f\u0013ë;BY".getBytes("ISO-8859-1"));
      String var19 = a(var15).intern();
      int var10001 = -1;
      d = var19;
      g = new HashMap(13);
      Cipher var0;
      var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var6 = new long[3];
      int var3 = 0;
      String var4 = "#[e\u001c^Z[ãË\u0084B\u001a¡.\b4¬¢eÖ¤´ij";
      int var5 = "#[e\u001c^Z[ãË\u0084B\u001a¡.\b4¬¢eÖ¤´ij".length();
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

      e = var6;
      f = new ConcurrentHashMap();
   }

   private static Pl a(Pl var0) {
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

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 226;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = f.get(var14);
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
      long var5 = e[var3];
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
      Object[] var9 = (Object[])g.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            g.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/WN", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = f.putIfAbsent(var14, var17);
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
         throw new RuntimeException("a/WN" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (i[var4] != null) {
         return var4;
      }

      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 63;
         case 1 -> 45;
         case 2 -> 11;
         case 3 -> 49;
         case 4 -> 62;
         case 5 -> 22;
         case 6 -> 59;
         case 7 -> 53;
         case 8 -> 21;
         case 9 -> 10;
         case 10 -> 47;
         case 11 -> 7;
         case 12 -> 5;
         case 13 -> 28;
         case 14 -> 18;
         case 15 -> 32;
         case 16 -> 39;
         case 17 -> 15;
         case 18 -> 38;
         case 19 -> 1;
         case 20 -> 34;
         case 21 -> 52;
         case 22 -> 46;
         case 23 -> 48;
         case 24 -> 60;
         case 25 -> 20;
         case 26 -> 0;
         case 27 -> 55;
         case 28 -> 27;
         case 29 -> 26;
         case 30 -> 16;
         case 31 -> 24;
         case 32 -> 61;
         case 33 -> 41;
         case 34 -> 51;
         case 35 -> 25;
         case 36 -> 43;
         case 37 -> 3;
         case 38 -> 56;
         case 39 -> 30;
         case 40 -> 13;
         case 41 -> 23;
         case 42 -> 19;
         case 43 -> 40;
         case 44 -> 36;
         case 45 -> 44;
         case 46 -> 6;
         case 47 -> 4;
         case 48 -> 57;
         case 49 -> 29;
         case 50 -> 58;
         case 51 -> 14;
         case 52 -> 37;
         case 53 -> 12;
         case 54 -> 42;
         case 55 -> 54;
         case 56 -> 31;
         case 57 -> 9;
         case 58 -> 17;
         case 59 -> 35;
         case 60 -> 50;
         case 61 -> 8;
         case 62 -> 33;
         default -> 2;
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

      i[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      h[0] = "\u0004c>M";
      h[1] = "\u001c\u0016\bv";
      h[2] = "t/M_";
      h[3] = int.class;
      i[3] = "java/lang/Integer";
      h[4] = "%+\u000e\u000f\\e.$\u001f@=k%/\u001b\u001a";
      h[5] = "3TM\u001bDfb\u000f\u0010cR\t`_B\u0018\\j5ULY;0bZ\u0007\u0004XehTFc";
      h[6] = "$\u0016\u0000\u000fo\u0016|EC\rV;\u001e\u0014WU/VaDFR9j";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = h[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(i[var4], false, WN.class.getClassLoader());
            h[var4] = var5;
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
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = i[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            h[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  h[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(342353495885605L, 0L);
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
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = i[var4];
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
            h[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(342353495885605L, 0L);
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
                  h[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(342353495885605L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 207 && var8 != 213 && var8 != 'd' && var8 != 'j') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)h[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 231) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 162) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)h[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 207) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 213) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'd') {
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
         throw new RuntimeException("a/WN" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
