package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;
import java.util.AbstractMap.SimpleImmutableEntry;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public class U_ {
   private final rG H;
   private final A1 A;
   private final yT Z;
   private final CJj N;
   private final List<Pe> W;
   private boolean a;
   private static final long b = odd.NX(MethodHandles.lookup().lookupClass());
   private static final String c;
   private static final long d;
   private static final Object[] e = new Object[34];
   private static final String[] f = new String[34];

   public U_(A1 param1, Thread param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/U_.b J
      // 03: ldc2_w 45837453362110
      // 06: lxor
      // 07: lstore 3
      // 08: aload 0
      // 09: invokespecial java/lang/Object.<init> ()V
      // 0c: aload 0
      // 0d: new java/util/ArrayList
      // 10: dup
      // 11: invokespecial java/util/ArrayList.<init> ()V
      // 14: putfield a/U_.W Ljava/util/List;
      // 17: aload 0
      // 18: aload 1
      // 19: aconst_null
      // 1a: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 1d: checkcast a/A1
      // 20: putfield a/U_.A La/A1;
      // 23: aload 0
      // 24: new a/rG
      // 27: dup
      // 28: aload 2
      // 29: getstatic a/U_.c Ljava/lang/String;
      // 2c: invokespecial a/rG.<init> (Ljava/lang/Thread;Ljava/lang/String;)V
      // 2f: putfield a/U_.H La/rG;
      // 32: ldc2_w -5302706900952837302
      // 35: lload 3
      // 36: invokedynamic Y (JJ)[La/AY; bsm=a/U_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b: aload 0
      // 3c: new a/yT
      // 3f: dup
      // 40: aload 2
      // 41: invokespecial a/yT.<init> (Ljava/lang/Thread;)V
      // 44: putfield a/U_.Z La/yT;
      // 47: astore 5
      // 49: aload 0
      // 4a: new a/CJj
      // 4d: dup
      // 4e: aload 2
      // 4f: invokespecial a/CJj.<init> (Ljava/lang/Thread;)V
      // 52: putfield a/U_.N La/CJj;
      // 55: aload 5
      // 57: ifnull 8b
      // 5a: ldc2_w -5302634563960634015
      // 5d: lload 3
      // 5e: invokedynamic Y (JJ)Z bsm=a/U_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 63: ifeq 81
      // 66: goto 73
      // 69: ldc2_w -5302866097554014310
      // 6c: lload 3
      // 6d: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/U_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 72: athrow
      // 73: bipush 0
      // 74: goto 82
      // 77: ldc2_w -5302866097554014310
      // 7a: lload 3
      // 7b: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/U_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 80: athrow
      // 81: bipush 1
      // 82: ldc2_w -5302410589466682739
      // 85: lload 3
      // 86: invokedynamic Y (ZJJ)V bsm=a/U_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8b: return
      // try (34 -> 46): 47 java/lang/IllegalStateException
      // try (42 -> 53): 53 java/lang/IllegalStateException
   }

   public A1 H() {
      return this.A;
   }

   public yT p() {
      return this.Z;
   }

   public CJj P() {
      return this.N;
   }

   public Pe e(ka var1) {
      long var2 = b ^ 14582304891613L;
      long var10001 = var2 ^ 88257381350341L;
      int var4 = (int)((var2 ^ 88257381350341L) >>> 32);
      int var5 = (int)((var2 ^ 88257381350341L) << 32 >>> 48);
      int var6 = (int)(var10001 << 48 >>> 48);
      a<"Y">(-2951506094372163031L, var2);
      short var10003 = (short)var5;
      Object[] var10006 = new Object[]{null, null, Integer.valueOf((short)var6)};
      var10006[1] = Integer.valueOf(var10003);
      var10006[0] = var4;
      a<"a">(this, var10006, -2951270084480223839L, var2);

      try {
         if (this.a) {
            throw new IllegalStateException((String)null);
         }
      } catch (IllegalStateException var10) {
         throw a<"Y">(var10, -2951182039771062535L, var2);
      }

      Pe var8 = new Pe(this, a<"a">(this.Z, -2951855638184249923L, var2), new vZ(var1));

      try {
         this.W.add(var8);
         if (!a<"Y">(-2951400950393477877L, var2)) {
            a<"Y">(new AY[5], -2953196145673704420L, var2);
         }

         return var8;
      } catch (IllegalStateException var9) {
         throw a<"Y">(var9, -2951182039771062535L, var2);
      }
   }

   public void T() {
      long var1 = b ^ 109446062426557L;
      long var10001 = var1 ^ 68772449423525L;
      int var3 = (int)((var1 ^ 68772449423525L) >>> 32);
      int var4 = (int)((var1 ^ 68772449423525L) << 32 >>> 48);
      int var5 = (int)(var10001 << 48 >>> 48);
      AY[] var10000 = a<"Y">(-258312591271667383L, var1);
      short var10003 = (short)var4;
      Object[] var10006 = new Object[]{null, null, Integer.valueOf((short)var5)};
      var10006[1] = Integer.valueOf(var10003);
      var10006[0] = var3;
      a<"a">(this, var10006, -258229411333562687L, var1);
      AY[] var6 = var10000;

      try {
         if (this.a) {
            return;
         }
      } catch (RuntimeException var13) {
         throw a<"Y">(var13, -258071478936210023L, var1);
      }

      RuntimeException var7 = null;

      try {
         a<"a">(this.N, -258507062288721136L, var1);
      } catch (RuntimeException var11) {
         var7 = var11;
      }

      try {
         a<"a">(this.Z, -258675841134177924L, var1);
      } catch (RuntimeException var10) {
         var7 = (RuntimeException)a<"Y">(var7, var10, -258633135547129956L, var1);
      }

      try {
         a<"a">(this.A, -257903076136768352L, var1);
      } catch (RuntimeException var9) {
         var7 = (RuntimeException)a<"Y">(var7, var9, -258633135547129956L, var1);
      }

      try {
         if (var6 != null) {
            throw var7;
         }

         if (var7 == null) {
            return;
         }
      } catch (RuntimeException var12) {
         throw a<"Y">(var12, -258071478936210023L, var1);
      }

      throw var7;
   }

   public void h() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/U_.b J
      // 003: ldc2_w 120181637219654
      // 006: lxor
      // 007: lstore 1
      // 008: lload 1
      // 009: dup2
      // 00a: ldc2_w 53102020189278
      // 00d: lxor
      // 00e: dup2
      // 00f: bipush 32
      // 011: lushr
      // 012: l2i
      // 013: istore 3
      // 014: dup2
      // 015: bipush 32
      // 017: lshl
      // 018: bipush 48
      // 01a: lushr
      // 01b: l2i
      // 01c: istore 4
      // 01e: dup2
      // 01f: bipush 48
      // 021: lshl
      // 022: bipush 48
      // 024: lushr
      // 025: l2i
      // 026: istore 5
      // 028: pop2
      // 029: pop2
      // 02a: ldc2_w 3499654073745544626
      // 02d: lload 1
      // 02e: invokedynamic Y (JJ)[La/AY; bsm=a/U_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 033: astore 6
      // 035: aload 6
      // 037: aload 0
      // 038: iload 3
      // 039: iload 4
      // 03b: i2s
      // 03c: iload 5
      // 03e: i2s
      // 03f: bipush 3
      // 040: anewarray 4
      // 043: dup_x1
      // 044: swap
      // 045: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 048: bipush 2
      // 049: swap
      // 04a: aastore
      // 04b: dup_x1
      // 04c: swap
      // 04d: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 050: bipush 1
      // 051: swap
      // 052: aastore
      // 053: dup_x1
      // 054: swap
      // 055: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 058: bipush 0
      // 059: swap
      // 05a: aastore
      // 05b: ldc2_w 3499749292401250874
      // 05e: lload 1
      // 05f: invokedynamic a (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/U_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 064: ifnonnull 09b
      // 067: aload 0
      // 068: getfield a/U_.a Z
      // 06b: ifeq 086
      // 06e: goto 07b
      // 071: ldc2_w 3499344863260784994
      // 074: lload 1
      // 075: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/U_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07a: athrow
      // 07b: return
      // 07c: ldc2_w 3499344863260784994
      // 07f: lload 1
      // 080: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/U_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 085: athrow
      // 086: aload 0
      // 087: getfield a/U_.Z La/yT;
      // 08a: ldc2_w 3499430759209795675
      // 08d: lload 1
      // 08e: invokedynamic a (Ljava/lang/Object;JJ)V bsm=a/U_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 093: aload 0
      // 094: getstatic a/U_.d J
      // 097: l2i
      // 098: putfield a/U_.a Z
      // 09b: aconst_null
      // 09c: astore 7
      // 09e: aload 0
      // 09f: getfield a/U_.W Ljava/util/List;
      // 0a2: invokeinterface java/util/List.size ()I 1
      // 0a7: bipush 1
      // 0a8: isub
      // 0a9: istore 8
      // 0ab: iload 8
      // 0ad: iflt 0eb
      // 0b0: aload 0
      // 0b1: getfield a/U_.W Ljava/util/List;
      // 0b4: iload 8
      // 0b6: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 0bb: checkcast a/Pe
      // 0be: ldc2_w 3503521729021260646
      // 0c1: lload 1
      // 0c2: invokedynamic a (Ljava/lang/Object;JJ)V bsm=a/U_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c7: aload 6
      // 0c9: ifnonnull 0f8
      // 0cc: goto 0e3
      // 0cf: astore 9
      // 0d1: aload 7
      // 0d3: aload 9
      // 0d5: ldc2_w 3499904180304647015
      // 0d8: lload 1
      // 0d9: invokedynamic Y (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/U_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0de: checkcast java/lang/RuntimeException
      // 0e1: astore 7
      // 0e3: iinc 8 -1
      // 0e6: aload 6
      // 0e8: ifnull 0ab
      // 0eb: aload 0
      // 0ec: getfield a/U_.N La/CJj;
      // 0ef: ldc2_w 3500102134485248490
      // 0f2: lload 1
      // 0f3: invokedynamic a (Ljava/lang/Object;JJ)V bsm=a/U_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f8: goto 10f
      // 0fb: astore 8
      // 0fd: aload 7
      // 0ff: aload 8
      // 101: ldc2_w 3499904180304647015
      // 104: lload 1
      // 105: invokedynamic Y (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/U_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10a: checkcast java/lang/RuntimeException
      // 10d: astore 7
      // 10f: aload 7
      // 111: aload 6
      // 113: ifnonnull 128
      // 116: ifnull 129
      // 119: goto 126
      // 11c: ldc2_w 3499344863260784994
      // 11f: lload 1
      // 120: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/U_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 125: athrow
      // 126: aload 7
      // 128: athrow
      // 129: return
      // try (64 -> 73): 73 java/lang/RuntimeException
      // try (33 -> 67): 68 java/lang/RuntimeException
      // try (96 -> 106): 107 java/lang/RuntimeException
      // try (118 -> 123): 124 java/lang/RuntimeException
      // try (132 -> 136): 137 java/lang/RuntimeException
   }

   public boolean l() {
      return this.a;
   }

   void b(Object[] var1) {
      int var4 = (Integer)var1[0];
      int var3 = (Integer)var1[2];
      int var2 = (Integer)var1[1];
      long var5 = ((long)var4 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ b;
      a<"a">(this.H, 6422082755039238163L, var5);
   }

   void S(Object[] var1) {
      this.W.remove(var1[0]);
   }

   static {
      a();
      long var5 = b ^ 87526970920036L;
      Cipher var7;
      Cipher var10000 = var7 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var8 = 1; var8 < 8; var8++) {
         var10003[var8] = (byte)(var5 << var8 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var9 = var7.doFinal("7¶ã\u008b&\u009b\u0081âS¬^í\u00adìÎ\u0087".getBytes("ISO-8859-1"));
      String var12 = a(var9).intern();
      byte var10001 = -1;
      c = var12;
      Cipher var0;
      var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var5 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var2 = -70566362461584676L;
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
      long var14 = (var4[0] & 255L) << 56
         | (var4[1] & 255L) << 48
         | (var4[2] & 255L) << 40
         | (var4[3] & 255L) << 32
         | (var4[4] & 255L) << 24
         | (var4[5] & 255L) << 16
         | (var4[6] & 255L) << 8
         | var4[7] & 255L;
      var10001 = -1;
      d = var14;
   }

   private static RuntimeException a(RuntimeException var0) {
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
         case 0 -> 63;
         case 1 -> 48;
         case 2 -> 39;
         case 3 -> 59;
         case 4 -> 35;
         case 5 -> 12;
         case 6 -> 58;
         case 7 -> 11;
         case 8 -> 1;
         case 9 -> 25;
         case 10 -> 47;
         case 11 -> 13;
         case 12 -> 33;
         case 13 -> 61;
         case 14 -> 53;
         case 15 -> 51;
         case 16 -> 7;
         case 17 -> 19;
         case 18 -> 60;
         case 19 -> 43;
         case 20 -> 38;
         case 21 -> 49;
         case 22 -> 21;
         case 23 -> 45;
         case 24 -> 32;
         case 25 -> 0;
         case 26 -> 37;
         case 27 -> 31;
         case 28 -> 4;
         case 29 -> 8;
         case 30 -> 52;
         case 31 -> 17;
         case 32 -> 27;
         case 33 -> 2;
         case 34 -> 23;
         case 35 -> 18;
         case 36 -> 3;
         case 37 -> 15;
         case 38 -> 30;
         case 39 -> 62;
         case 40 -> 42;
         case 41 -> 54;
         case 42 -> 5;
         case 43 -> 16;
         case 44 -> 57;
         case 45 -> 56;
         case 46 -> 22;
         case 47 -> 14;
         case 48 -> 40;
         case 49 -> 20;
         case 50 -> 28;
         case 51 -> 36;
         case 52 -> 41;
         case 53 -> 6;
         case 54 -> 10;
         case 55 -> 34;
         case 56 -> 24;
         case 57 -> 9;
         case 58 -> 46;
         case 59 -> 44;
         case 60 -> 50;
         case 61 -> 29;
         case 62 -> 26;
         default -> 55;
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
      e[0] = "pbbi";
      e[1] = void.class;
      f[1] = "java/lang/Void";
      e[2] = "\f\u0006\u000b\u0012";
      e[3] = "6E>+\u001c\u0018=J/df\u001c.K?+P\u00189";
      e[4] = "\u0011`\u000eu=";
      e[5] = int.class;
      f[5] = "java/lang/Integer";
      e[6] = "e\r{D";
      e[7] = "Y\u000e@/;/9";
      e[8] = "\u001ez\u0012\u0016";
      e[9] = "\r\u0011\u0013+A+x1\u0018$Pd\u0019?\u0013/T>m";
      e[10] = "EX\u0004\u001b\f}NW\u0015TpdAM\u001b\u0017GTWZ\u0017\nVx@W";
      e[11] = "b&TB";
      e[12] = "\"g\u0010T";
      e[13] = "_Yi\u001d";
      e[14] = boolean.class;
      f[14] = "java/lang/Boolean";
      e[15] = "~B;dNj\u001e";
      e[16] = "iE48";
      e[17] = "\u00042PL[\f\u000f=A\u0003:\u0002\u00046EY";
      e[18] = "SV\u00199E^\u0011BEBenPVN9\u0007\u000fPH@%8";
      e[19] = "Ay{.J\u0013\u0003m'UF#Kr'-WM\u001d(.07";
      e[20] = "lV4UpGfGoN\u0017X]Vj\u0016uIcTjP' dS?U(AdM1I\u0017";
      e[21] = "J=yi|S\u000f|`t\u001bNp=b-tR\u0012;\u007fs\u007f4Jf8y}VL{fr\u001b\u000e\u0011<lpy\b\fbg\u0016";
      e[22] = "/I32B_hV2!(\u0001\u0014\u001df!S\\u\u001dx/Oc";
      e[23] = "t?T)X\\3 U:2+Oi\f5\b\\vb\b4\t`";
      e[24] = "\u0007?Z0\u0007)\\|\u0005.6};.\u0004%\n/J*\u0016m\r\u0011";
      e[25] = "jo\u000e*Z2`~U1=5[oPi_<emP/\rU";
      e[26] = "Jv{[C @g @$\u000e{v%\u0018F.Et%^\u0014G";
      e[27] = "\u001anA\\F Mp\u0005\u000f!s'/\u001aXZ)M(G\u000fS\u0019\u001e}\u0016\u001e\u001ex\u001ec\u0018\u0002!";
      e[28] = "Q'>\u0010G%\u00133bky\u0015R'i\u0010\u0005tR9g\f:";
      e[29] = "\u0017>|q0p@ 8\"W *~+#'3N{81/I\u0015/.8--\u0010<<0W";
      e[30] = "7\u0017q\u0017C\u001f1Wq\u0012x\u001e]\u0013v\u0013\u0003N<\u0013h\u001d\u001fq";
      e[31] = "\"\u001aun\u007f\rs\u000426\u0001]\u001d_$ez\u0003|_:kf<";
      e[32] = "\rCG\rj]V\u0000\u0018\u0013[\u000b1R\u0019\u0018g[@V\u000bP`e\bW\u0015\u001ad\u0004\bI\u001b\u0006[";
      e[33] = "q*/pX{*ipni\fMk\u007fr\u0012|,ka|\u000eC";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4], false, U_.class.getClassLoader());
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
            var12 = b(1222788051404149L, 0L);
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
            var23 = b(1222788051404149L, 0L);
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
            var23 = b(1222788051404149L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'P' && var8 != 'B' && var8 != 248 && var8 != 195) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'a') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'Y') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'P') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'B') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 248) {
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

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/U_" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
