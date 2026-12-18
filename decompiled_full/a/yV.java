package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.List;
import java.util.AbstractMap.SimpleImmutableEntry;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public class yV {
   private static final i9 I;
   private final M a;
   private final rN[] N;
   private final int y;
   private static final long b = odd.Wl(MethodHandles.lookup().lookupClass());
   private static final long c;
   private static final Object[] d = new Object[7];
   private static final String[] e = new String[7];

   private yV(M var1, rN[] var2, int var3) {
      this.a = var1;
      this.N = var2;
      this.y = var3;
   }

   public static yV E(oH param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/yV.b J
      // 03: ldc2_w 74270195604457
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 5322583982566512489
      // 0b: lload 1
      // 0c: invokedynamic ï (JJ)Ljava/lang/String; bsm=a/yV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 0
      // 12: aconst_null
      // 13: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 16: pop
      // 17: aload 0
      // 18: invokeinterface a/oH.W ()Ljava/util/List; 1
      // 1d: astore 4
      // 1f: aload 4
      // 21: invokeinterface java/util/List.size ()I 1
      // 26: anewarray 67
      // 29: astore 5
      // 2b: bipush 0
      // 2c: istore 6
      // 2e: astore 3
      // 2f: iload 6
      // 31: aload 5
      // 33: arraylength
      // 34: if_icmpge 92
      // 37: aload 4
      // 39: iload 6
      // 3b: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 40: checkcast a/rN
      // 43: astore 7
      // 45: aload 3
      // 46: ifnonnull 8e
      // 49: aload 7
      // 4b: ifnull 8b
      // 4e: goto 5b
      // 51: ldc2_w 5322497439969718932
      // 54: lload 1
      // 55: invokedynamic ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/yV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a: athrow
      // 5b: aload 7
      // 5d: invokeinterface a/rN.B ()Z 1
      // 62: ifne 8b
      // 65: goto 72
      // 68: ldc2_w 5322497439969718932
      // 6b: lload 1
      // 6c: invokedynamic ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/yV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 71: athrow
      // 72: aload 5
      // 74: iload 6
      // 76: aload 7
      // 78: invokeinterface a/rN.f ()La/rN; 1
      // 7d: aastore
      // 7e: goto 8b
      // 81: ldc2_w 5322497439969718932
      // 84: lload 1
      // 85: invokedynamic ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/yV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8a: athrow
      // 8b: iinc 6 1
      // 8e: aload 3
      // 8f: ifnull 2f
      // 92: new a/yV
      // 95: dup
      // 96: aload 0
      // 97: invokeinterface a/oH.h ()La/M; 1
      // 9c: aload 5
      // 9e: aload 0
      // 9f: invokeinterface a/oH.z ()I 1
      // a4: invokespecial a/yV.<init> (La/M;[La/rN;I)V
      // a7: areturn
      // try (30 -> 34): 35 a/Pl
      // try (32 -> 42): 43 a/Pl
      // try (39 -> 52): 53 a/Pl
   }

   public M W() {
      return this.a;
   }

   public int f() {
      return this.y;
   }

   public int B() {
      return this.y + (this.N.length << 4) - 1;
   }

   List s(Object[] var1) {
      return Arrays.asList(this.N);
   }

   public i9 o(int param1, int param2, int param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/yV.b J
      // 03: ldc2_w 56827209340004
      // 06: lxor
      // 07: lstore 4
      // 09: ldc2_w 5066811049493108964
      // 0c: lload 4
      // 0e: invokedynamic ï (JJ)Ljava/lang/String; bsm=a/yV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: iload 2
      // 14: aload 0
      // 15: getfield a/yV.y I
      // 18: isub
      // 19: bipush 4
      // 1a: ishr
      // 1b: istore 7
      // 1d: astore 6
      // 1f: iload 7
      // 21: aload 6
      // 23: ifnonnull 39
      // 26: iflt 41
      // 29: goto 37
      // 2c: ldc2_w 5066618969047317785
      // 2f: lload 4
      // 31: invokedynamic ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/yV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36: athrow
      // 37: iload 7
      // 39: aload 0
      // 3a: getfield a/yV.N [La/rN;
      // 3d: arraylength
      // 3e: if_icmplt 50
      // 41: getstatic a/yV.I La/i9;
      // 44: areturn
      // 45: ldc2_w 5066618969047317785
      // 48: lload 4
      // 4a: invokedynamic ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/yV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f: athrow
      // 50: aload 0
      // 51: getfield a/yV.N [La/rN;
      // 54: iload 7
      // 56: aaload
      // 57: astore 8
      // 59: aload 8
      // 5b: aload 6
      // 5d: ifnonnull 84
      // 60: ifnonnull 82
      // 63: goto 71
      // 66: ldc2_w 5066618969047317785
      // 69: lload 4
      // 6b: invokedynamic ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/yV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 70: athrow
      // 71: getstatic a/yV.I La/i9;
      // 74: goto 9b
      // 77: ldc2_w 5066618969047317785
      // 7a: lload 4
      // 7c: invokedynamic ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/yV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 81: athrow
      // 82: aload 8
      // 84: iload 1
      // 85: getstatic a/yV.c J
      // 88: l2i
      // 89: iand
      // 8a: iload 2
      // 8b: getstatic a/yV.c J
      // 8e: l2i
      // 8f: iand
      // 90: iload 3
      // 91: getstatic a/yV.c J
      // 94: l2i
      // 95: iand
      // 96: invokeinterface a/rN.l (III)La/i9; 4
      // 9b: areturn
      // try (15 -> 19): 20 a/Pl
      // try (25 -> 31): 31 a/Pl
      // try (40 -> 44): 45 a/Pl
      // try (43 -> 51): 51 a/Pl
   }

   public int T(int param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/yV.b J
      // 03: ldc2_w 100204123707466
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w -3855497719319817014
      // 0b: lload 3
      // 0c: invokedynamic ï (JJ)Ljava/lang/String; bsm=a/yV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 0
      // 12: getfield a/yV.N [La/rN;
      // 15: arraylength
      // 16: bipush 1
      // 17: isub
      // 18: istore 6
      // 1a: astore 5
      // 1c: iload 6
      // 1e: iflt e3
      // 21: aload 0
      // 22: aload 5
      // 24: ifnonnull e4
      // 27: getfield a/yV.N [La/rN;
      // 2a: iload 6
      // 2c: aaload
      // 2d: astore 7
      // 2f: aload 7
      // 31: ifnonnull 46
      // 34: aload 5
      // 36: ifnull db
      // 39: goto 46
      // 3c: ldc2_w -3855547928206593737
      // 3f: lload 3
      // 40: invokedynamic ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/yV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45: athrow
      // 46: getstatic a/yV.c J
      // 49: l2i
      // 4a: istore 8
      // 4c: iload 8
      // 4e: iflt db
      // 51: aload 5
      // 53: ifnonnull de
      // 56: aload 7
      // 58: iload 1
      // 59: getstatic a/yV.c J
      // 5c: l2i
      // 5d: iand
      // 5e: iload 8
      // 60: iload 2
      // 61: getstatic a/yV.c J
      // 64: l2i
      // 65: iand
      // 66: invokeinterface a/rN.l (III)La/i9; 4
      // 6b: astore 9
      // 6d: aload 9
      // 6f: invokeinterface a/i9.K ()Z 1
      // 74: aload 5
      // 76: ifnonnull d2
      // 79: ifne b7
      // 7c: goto 89
      // 7f: ldc2_w -3855547928206593737
      // 82: lload 3
      // 83: invokedynamic ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/yV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 88: athrow
      // 89: aload 9
      // 8b: invokeinterface a/i9.p ()La/n4; 1
      // 90: invokeinterface a/n4.T ()Z 1
      // 95: aload 5
      // 97: ifnonnull d2
      // 9a: goto a7
      // 9d: ldc2_w -3855547928206593737
      // a0: lload 3
      // a1: invokedynamic ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/yV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a6: athrow
      // a7: ifne d3
      // aa: goto b7
      // ad: ldc2_w -3855547928206593737
      // b0: lload 3
      // b1: invokedynamic ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/yV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b6: athrow
      // b7: aload 0
      // b8: getfield a/yV.y I
      // bb: iload 6
      // bd: bipush 4
      // be: ishl
      // bf: iadd
      // c0: iload 8
      // c2: iadd
      // c3: bipush 1
      // c4: iadd
      // c5: goto d2
      // c8: ldc2_w -3855547928206593737
      // cb: lload 3
      // cc: invokedynamic ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/yV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d1: athrow
      // d2: ireturn
      // d3: iinc 8 -1
      // d6: aload 5
      // d8: ifnull 4c
      // db: iinc 6 -1
      // de: aload 5
      // e0: ifnull 1c
      // e3: aload 0
      // e4: getfield a/yV.y I
      // e7: ireturn
      // try (23 -> 27): 28 a/Pl
      // try (51 -> 56): 57 a/Pl
      // try (55 -> 66): 67 a/Pl
      // try (61 -> 72): 73 a/Pl
      // try (71 -> 87): 88 a/Pl
   }

   static {
      a();
      long var0 = b ^ 33838421298116L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var4 = -2441489394449477657L;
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
      long var7 = (var6[0] & 255L) << 56
         | (var6[1] & 255L) << 48
         | (var6[2] & 255L) << 40
         | (var6[3] & 255L) << 32
         | (var6[4] & 255L) << 24
         | (var6[5] & 255L) << 16
         | (var6[6] & 255L) << 8
         | var6[7] & 255L;
      byte var10001 = -1;
      c = var7;
      I = ia.N().w().V(iY.Os);
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (e[var4] != null) {
         return var4;
      }

      Object var5 = d[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 51;
         case 1 -> 29;
         case 2 -> 34;
         case 3 -> 62;
         case 4 -> 53;
         case 5 -> 58;
         case 6 -> 31;
         case 7 -> 35;
         case 8 -> 43;
         case 9 -> 50;
         case 10 -> 27;
         case 11 -> 10;
         case 12 -> 2;
         case 13 -> 39;
         case 14 -> 37;
         case 15 -> 4;
         case 16 -> 33;
         case 17 -> 46;
         case 18 -> 55;
         case 19 -> 42;
         case 20 -> 14;
         case 21 -> 11;
         case 22 -> 40;
         case 23 -> 20;
         case 24 -> 26;
         case 25 -> 30;
         case 26 -> 36;
         case 27 -> 57;
         case 28 -> 32;
         case 29 -> 59;
         case 30 -> 38;
         case 31 -> 1;
         case 32 -> 24;
         case 33 -> 41;
         case 34 -> 22;
         case 35 -> 28;
         case 36 -> 16;
         case 37 -> 15;
         case 38 -> 6;
         case 39 -> 8;
         case 40 -> 12;
         case 41 -> 52;
         case 42 -> 5;
         case 43 -> 54;
         case 44 -> 23;
         case 45 -> 49;
         case 46 -> 19;
         case 47 -> 21;
         case 48 -> 0;
         case 49 -> 56;
         case 50 -> 45;
         case 51 -> 47;
         case 52 -> 25;
         case 53 -> 61;
         case 54 -> 7;
         case 55 -> 44;
         case 56 -> 60;
         case 57 -> 13;
         case 58 -> 63;
         case 59 -> 17;
         case 60 -> 3;
         case 61 -> 18;
         case 62 -> 9;
         default -> 48;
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

      e[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      d[0] = "~\u001a\u0000E";
      d[1] = "i\u0014\n>";
      d[2] = ":@oD";
      d[3] = "g_\f/=\rlP\u001d`@\u0015\u007fW\u0014)";
      d[4] = "-k\u0016K1W&d\u0007\u0004PY-o\u0003^";
      d[5] = "\fD-R`^ROd79\"Z\u001d`^*_\u001a\u0017mGP\u001bS\u00104M-[Y\u001d-7";
      d[6] = "\u0013\u0004H\u00174a\u0010@J\u0019\u0004G*G\t\u0003zqPAO\u001c9\f";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = d[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(e[var4], false, yV.class.getClassLoader());
            d[var4] = var5;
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
      Object var5 = d[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = e[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            d[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  d[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(350026623324607L, 0L);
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
      Object var5 = d[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = e[var4];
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
            d[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(350026623324607L, 0L);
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
                  d[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(350026623324607L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 242 && var8 != 'L' && var8 != '$' && var8 != 'W') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)d[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'A') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 239) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)d[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 242) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'L') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == '$') {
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
         throw new RuntimeException("a/yV" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
