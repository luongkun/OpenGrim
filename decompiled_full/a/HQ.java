package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.AbstractMap.SimpleImmutableEntry;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public abstract sealed class HQ permits HG, LF, LN, LZ, LA, LM {
   final yT H;
   long F;
   boolean I;
   private final List<Vw> E = new ArrayList<>(0);
   private static final long b = odd.vY(MethodHandles.lookup().lookupClass());
   private static final String e;
   private static final Object[] u = new Object[21];
   private static final String[] w = new String[21];

   HQ(yT var1) {
      this.H = var1;
   }

   public long L() {
      long var1 = b ^ 16622030774344L;
      long var3 = var1 ^ 9877090901479L;
      c<"M">(this, new Object[]{var3}, -4712995949097060695L, var1);
      return this.F;
   }

   void B(Object[] param1) {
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
      // 0c: getstatic a/HQ.b J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: lload 2
      // 13: dup2
      // 14: ldc2_w 95343452751804
      // 17: lxor
      // 18: lstore 4
      // 1a: dup2
      // 1b: ldc2_w 55188602013290
      // 1e: lxor
      // 1f: lstore 6
      // 21: pop2
      // 22: ldc2_w -167564213266076566
      // 25: lload 2
      // 26: invokedynamic f (JJ)Z bsm=a/HQ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b: istore 8
      // 2d: getstatic a/HQ.t Z
      // 30: iload 8
      // 32: ifne 86
      // 35: ifne 9e
      // 38: goto 45
      // 3b: ldc2_w -167807993176941201
      // 3e: lload 2
      // 3f: invokedynamic f (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/HQ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44: athrow
      // 45: aload 0
      // 46: iload 8
      // 48: ifne 9f
      // 4b: goto 58
      // 4e: ldc2_w -167807993176941201
      // 51: lload 2
      // 52: invokedynamic f (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/HQ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57: athrow
      // 58: getfield a/HQ.H La/yT;
      // 5b: lload 6
      // 5d: aload 0
      // 5e: bipush 2
      // 5f: anewarray 4
      // 62: dup_x1
      // 63: swap
      // 64: bipush 1
      // 65: swap
      // 66: aastore
      // 67: dup_x2
      // 68: dup_x2
      // 69: pop
      // 6a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 6d: bipush 0
      // 6e: swap
      // 6f: aastore
      // 70: ldc2_w -168297838227730970
      // 73: lload 2
      // 74: invokedynamic M (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/HQ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 79: goto 86
      // 7c: ldc2_w -167807993176941201
      // 7f: lload 2
      // 80: invokedynamic f (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/HQ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 85: athrow
      // 86: ifne 9e
      // 89: new java/lang/AssertionError
      // 8c: dup
      // 8d: getstatic a/HQ.e Ljava/lang/String;
      // 90: invokespecial java/lang/AssertionError.<init> (Ljava/lang/Object;)V
      // 93: athrow
      // 94: ldc2_w -167807993176941201
      // 97: lload 2
      // 98: invokedynamic f (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/HQ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9d: athrow
      // 9e: aload 0
      // 9f: lload 4
      // a1: bipush 1
      // a2: anewarray 4
      // a5: dup_x2
      // a6: dup_x2
      // a7: pop
      // a8: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // ab: bipush 0
      // ac: swap
      // ad: aastore
      // ae: ldc2_w -167880442109222727
      // b1: lload 2
      // b2: invokedynamic M (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/HQ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b7: return
      // try (26 -> 30): 31 java/lang/IllegalArgumentException
      // try (29 -> 38): 39 java/lang/IllegalArgumentException
      // try (35 -> 63): 64 java/lang/IllegalArgumentException
      // try (68 -> 74): 74 java/lang/IllegalArgumentException
   }

   void m(Object[] var1) {
   }

   void C(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = b ^ var2;
      long var4 = var2 ^ 103824622939036L;
      this.F++;
      c<"M">(this.H, new Object[]{var4, this}, -8076007589553141213L, var2);
   }

   void I(Object[] var1) {
   }

   void t(Object[] var1) {
      this.E.add((Vw)var1[0]);
   }

   void b(Object[] var1) {
      this.E.remove(var1[0]);
   }

   static int I(Object[] param0) {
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
      // 04: checkcast java/lang/Integer
      // 07: invokevirtual java/lang/Integer.intValue ()I
      // 0a: istore 1
      // 0b: dup
      // 0c: bipush 1
      // 0d: aaload
      // 0e: checkcast java/lang/Integer
      // 11: invokevirtual java/lang/Integer.intValue ()I
      // 14: istore 3
      // 15: dup
      // 16: bipush 3
      // 17: aaload
      // 18: checkcast java/lang/Integer
      // 1b: invokevirtual java/lang/Integer.intValue ()I
      // 1e: istore 2
      // 1f: dup
      // 20: bipush 2
      // 21: aaload
      // 22: checkcast java/lang/Integer
      // 25: invokevirtual java/lang/Integer.intValue ()I
      // 28: istore 4
      // 2a: pop
      // 2b: iload 1
      // 2c: i2l
      // 2d: bipush 48
      // 2f: lshl
      // 30: iload 4
      // 32: i2l
      // 33: bipush 32
      // 35: lshl
      // 36: bipush 16
      // 38: lushr
      // 39: lor
      // 3a: iload 2
      // 3b: i2l
      // 3c: bipush 48
      // 3e: lshl
      // 3f: bipush 48
      // 41: lushr
      // 42: lor
      // 43: getstatic a/HQ.b J
      // 46: lxor
      // 47: lstore 5
      // 49: ldc2_w 8956704133257407882
      // 4c: lload 5
      // 4e: invokedynamic f (JJ)Z bsm=a/HQ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 53: istore 7
      // 55: iload 3
      // 56: iload 7
      // 58: ifne 83
      // 5b: ifge 82
      // 5e: goto 6c
      // 61: ldc2_w 8956525293319101583
      // 64: lload 5
      // 66: invokedynamic f (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/HQ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6b: athrow
      // 6c: new java/lang/IllegalArgumentException
      // 6f: dup
      // 70: iload 3
      // 71: pop
      // 72: aconst_null
      // 73: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 76: athrow
      // 77: ldc2_w 8956525293319101583
      // 7a: lload 5
      // 7c: invokedynamic f (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/HQ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 81: athrow
      // 82: iload 3
      // 83: ireturn
      // try (51 -> 55): 56 java/lang/IllegalArgumentException
      // try (54 -> 67): 67 java/lang/IllegalArgumentException
   }

   int t(Object[] var1) {
      return this.E.size();
   }

   void r(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IllegalStateException: Could not find destination nodes for stat id {Do}:16 from source 13_tail
      //   at org.jetbrains.java.decompiler.modules.decompiler.flow.FlattenStatementsHelper.setEdges(FlattenStatementsHelper.java:563)
      //   at org.jetbrains.java.decompiler.modules.decompiler.flow.FlattenStatementsHelper.buildDirectGraph(FlattenStatementsHelper.java:50)
      //   at org.jetbrains.java.decompiler.modules.decompiler.sforms.SFormsConstructor.splitVariables(SFormsConstructor.java:74)
      //   at org.jetbrains.java.decompiler.modules.decompiler.StackVarsProcessor.simplifyStackVars(StackVarsProcessor.java:54)
      //   at org.jetbrains.java.decompiler.modules.decompiler.StackVarsProcessor.simplifyStackVars(StackVarsProcessor.java:43)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:317)
      //
      // Bytecode:
      // 00: aload 1
      // 01: dup
      // 02: bipush 1
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 4
      // 0c: dup
      // 0d: bipush 0
      // 0e: aaload
      // 0f: checkcast java/lang/Long
      // 12: invokevirtual java/lang/Long.longValue ()J
      // 15: lstore 2
      // 16: pop
      // 17: getstatic a/HQ.b J
      // 1a: lload 4
      // 1c: lxor
      // 1d: lstore 4
      // 1f: lload 4
      // 21: dup2
      // 22: ldc2_w 47567272441467
      // 25: lxor
      // 26: lstore 6
      // 28: pop2
      // 29: ldc2_w 628764280132884128
      // 2c: lload 4
      // 2e: invokedynamic f (JJ)Z bsm=a/HQ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33: bipush 0
      // 34: istore 9
      // 36: istore 8
      // 38: iload 9
      // 3a: aload 0
      // 3b: getfield a/HQ.E Ljava/util/List;
      // 3e: invokeinterface java/util/List.size ()I 1
      // 43: if_icmpge 7f
      // 46: aload 0
      // 47: getfield a/HQ.E Ljava/util/List;
      // 4a: iload 9
      // 4c: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 51: checkcast a/Vw
      // 54: lload 2
      // 55: lload 6
      // 57: bipush 2
      // 58: anewarray 4
      // 5b: dup_x2
      // 5c: dup_x2
      // 5d: pop
      // 5e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 61: bipush 1
      // 62: swap
      // 63: aastore
      // 64: dup_x2
      // 65: dup_x2
      // 66: pop
      // 67: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 6a: bipush 0
      // 6b: swap
      // 6c: aastore
      // 6d: ldc2_w 630003230165476809
      // 70: lload 4
      // 72: invokedynamic M (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/HQ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 77: iload 8
      // 79: iinc 9 1
      // 7c: ifne 38
      // 7f: lload 4
      // 81: lconst_0
      // 82: lcmp
      // 83: iflt 77
      // 86: return
   }

   static {
      a();
      long var0 = b ^ 93882956838297L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var4 = var2.doFinal(
         "\u0002OS|ª\t}\u008c@\u0017äºa¡¦\u0095/_´íº\u0014>ý\u0019}\u0002\u0016\u0002\u0001uëï\u0084å¹q»\u0010\b\u009aÇS¹\u0094/\u0090ÃÜ\u001d\u0091µ8\fá\tKÕäåÏø\u0080\u0015\u009fMÁ÷±öÈO"
            .getBytes("ISO-8859-1")
      );
      String var7 = a(var4).intern();
      byte var10001 = -1;
      e = var7;

      label22: {
         try {
            if (!HQ.class.desiredAssertionStatus()) {
               var6 = true;
               break label22;
            }
         } catch (IllegalArgumentException var5) {
            throw b(var5);
         }

         var6 = false;
      }

      t = var6;
   }

   private static IllegalArgumentException b(IllegalArgumentException var0) {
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
      if (w[var4] != null) {
         return var4;
      }

      Object var5 = u[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 55;
         case 1 -> 16;
         case 2 -> 23;
         case 3 -> 13;
         case 4 -> 9;
         case 5 -> 20;
         case 6 -> 56;
         case 7 -> 38;
         case 8 -> 26;
         case 9 -> 52;
         case 10 -> 41;
         case 11 -> 25;
         case 12 -> 8;
         case 13 -> 35;
         case 14 -> 61;
         case 15 -> 45;
         case 16 -> 4;
         case 17 -> 36;
         case 18 -> 6;
         case 19 -> 48;
         case 20 -> 47;
         case 21 -> 39;
         case 22 -> 22;
         case 23 -> 17;
         case 24 -> 49;
         case 25 -> 32;
         case 26 -> 43;
         case 27 -> 2;
         case 28 -> 19;
         case 29 -> 34;
         case 30 -> 14;
         case 31 -> 58;
         case 32 -> 3;
         case 33 -> 46;
         case 34 -> 21;
         case 35 -> 37;
         case 36 -> 31;
         case 37 -> 15;
         case 38 -> 59;
         case 39 -> 11;
         case 40 -> 30;
         case 41 -> 42;
         case 42 -> 18;
         case 43 -> 10;
         case 44 -> 53;
         case 45 -> 62;
         case 46 -> 24;
         case 47 -> 44;
         case 48 -> 5;
         case 49 -> 54;
         case 50 -> 28;
         case 51 -> 33;
         case 52 -> 27;
         case 53 -> 60;
         case 54 -> 57;
         case 55 -> 51;
         case 56 -> 50;
         case 57 -> 7;
         case 58 -> 29;
         case 59 -> 0;
         case 60 -> 12;
         case 61 -> 40;
         case 62 -> 63;
         default -> 1;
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

      w[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      u[0] = "^q{u";
      u[1] = "Yt_\u0002\u0018\u0010,TT\r\t_MZ_\u0006\r\u00059";
      u[2] = void.class;
      w[2] = "java/lang/Void";
      u[3] = "[2g{";
      u[4] = boolean.class;
      w[4] = "java/lang/Boolean";
      u[5] = "*kNT";
      u[6] = "o1\u0012\\P\u001b\u001a\u0011\u0019SAT{\u001f\u0012XE\u000e\u000f";
      u[7] = "%\u000b9~E\f.\u0004(1\"\f#\u000f(~\u0007!=\r:r\u000e\u000e;/7|\u000e\u0010;\u0003 q";
      u[8] = "tC)p\u0015r\u0001c\"\u007f\u0004=`m)t\u0000g\u0014";
      u[9] = "d\u0010q\u000f\u001c^\u00110z\u0000\r\u0011p>q\u000b\tK\u0004";
      u[10] = "J\u001d1\u0013";
      u[11] = "}bFH\u0007U\bBMG\u0016\u001aiLFL\u0012@\u001d";
      u[12] = "]Z\bJ>\tVU\u0019\u0005_\u0007]^\u001d_";
      u[13] = "KAz8:rN\u001bxH-\u0014G\u0016!3<s\u0007An,S-\r\u0003q,\"%M\u0011{H";
      u[14] = "/\u0002\u007fv\t6u\t))mi\u0015Rx\u007f\nb)\u00064i\u0004\u000f";
      u[15] = "\u0019+iZxCC ?\u0005\u001c\u0017#{nS{\u0017\u001f/\"Euz";
      u[16] = "e:\u0019>Q'kt@o<*[{H4G*<;\u001f{XEb1]dX4jqOn<";
      u[17] = "\u000f{7v\n}]:e`mH3q4\"\u0016mT1cm\t\u0002\n;!r\ts\u0002{3xm";
      u[18] = "\rv{\fDp_7)\u001a#j1|xXX`V</\u0017G\u000f\b6m\bG~\u0000v\u007f\u0002#";
      u[19] = "dkUyjs6*\u0007o\rfXl\u0005!vf1*Xoc\fek\u0003fge#6Ms\r";
      u[20] = "\u0007\ng\u001d6.\u0002Pem H\u000b]<\u00160/K\ns\t_s\u0006^k\u0000c'JHem";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = u[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(w[var4], false, HQ.class.getClassLoader());
            u[var4] = var5;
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
      Object var5 = u[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = w[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            u[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  u[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(864234408578286L, 0L);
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
      Object var5 = u[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = w[var4];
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
            u[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(864234408578286L, 0L);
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
                  u[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(864234408578286L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 230 && var8 != 243 && var8 != 255 && var8 != 'o') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)u[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'M') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'f') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)u[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 230) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 243) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 255) {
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
         throw new RuntimeException("a/HQ" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
