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
import java.util.Map;
import java.util.AbstractMap.SimpleImmutableEntry;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public class yo {
   private final Map<String, LO> C;
   private final int Q;
   private static final long a = odd.ut(MethodHandles.lookup().lookupClass());
   private static final long b;
   private static final Object[] c = new Object[16];
   private static final String[] d = new String[16];

   public yo(List<LO> param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/yo.a J
      // 03: ldc2_w 83327074969927
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 8948313315477525038
      // 0b: lload 2
      // 0c: invokedynamic Ñ (JJ)[I bsm=a/yo.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 0
      // 12: invokespecial java/lang/Object.<init> ()V
      // 15: new java/util/LinkedHashMap
      // 18: dup
      // 19: invokespecial java/util/LinkedHashMap.<init> ()V
      // 1c: astore 5
      // 1e: bipush 0
      // 1f: istore 6
      // 21: aload 1
      // 22: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 27: astore 7
      // 29: astore 4
      // 2b: aload 7
      // 2d: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 32: ifeq c8
      // 35: aload 7
      // 37: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 3c: checkcast a/LO
      // 3f: astore 8
      // 41: aload 4
      // 43: ifnonnull f8
      // 46: aload 4
      // 48: ifnonnull c3
      // 4b: goto 58
      // 4e: ldc2_w 8948525353140916551
      // 51: lload 2
      // 52: invokedynamic Ñ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/yo.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57: athrow
      // 58: aload 5
      // 5a: aload 8
      // 5c: ldc2_w 8948166658389003198
      // 5f: lload 2
      // 60: invokedynamic C (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=a/yo.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 65: aload 8
      // 67: invokevirtual java/util/LinkedHashMap.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
      // 6a: ifnull 99
      // 6d: goto 7a
      // 70: ldc2_w 8948525353140916551
      // 73: lload 2
      // 74: invokedynamic Ñ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/yo.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 79: athrow
      // 7a: new java/lang/IllegalArgumentException
      // 7d: dup
      // 7e: aload 8
      // 80: ldc2_w 8948166658389003198
      // 83: lload 2
      // 84: invokedynamic C (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=a/yo.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 89: pop
      // 8a: aconst_null
      // 8b: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 8e: athrow
      // 8f: ldc2_w 8948525353140916551
      // 92: lload 2
      // 93: invokedynamic Ñ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/yo.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 98: athrow
      // 99: iload 6
      // 9b: aload 8
      // 9d: ldc2_w 8948427231311857689
      // a0: lload 2
      // a1: invokedynamic C (Ljava/lang/Object;JJ)I bsm=a/yo.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a6: aload 8
      // a8: ldc2_w 8948292016294531013
      // ab: lload 2
      // ac: invokedynamic C (Ljava/lang/Object;JJ)I bsm=a/yo.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b1: aload 8
      // b3: ldc2_w 8948617229203455031
      // b6: lload 2
      // b7: invokedynamic C (Ljava/lang/Object;JJ)I bsm=a/yo.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bc: imul
      // bd: iadd
      // be: invokestatic java/lang/Math.max (II)I
      // c1: istore 6
      // c3: aload 4
      // c5: ifnull 2b
      // c8: aload 0
      // c9: aload 5
      // cb: invokestatic java/util/Map.copyOf (Ljava/util/Map;)Ljava/util/Map;
      // ce: putfield a/yo.C Ljava/util/Map;
      // d1: aload 0
      // d2: iload 6
      // d4: getstatic a/yo.b J
      // d7: l2i
      // d8: bipush 2
      // d9: anewarray 4
      // dc: dup_x1
      // dd: swap
      // de: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // e1: bipush 1
      // e2: swap
      // e3: aastore
      // e4: dup_x1
      // e5: swap
      // e6: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // e9: bipush 0
      // ea: swap
      // eb: aastore
      // ec: ldc2_w 8948107319117185927
      // ef: lload 2
      // f0: invokedynamic Ñ (Ljava/lang/Object;JJ)I bsm=a/yo.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // f5: putfield a/yo.Q I
      // f8: return
      // try (26 -> 30): 31 java/lang/IllegalArgumentException
      // try (28 -> 43): 44 java/lang/IllegalArgumentException
      // try (35 -> 58): 58 java/lang/IllegalArgumentException
   }

   public int O() {
      return this.Q;
   }

   public boolean k() {
      return this.C.isEmpty();
   }

   public LY h() {
      long var1 = a ^ 40645268523732L;
      long var3 = var1 ^ 55068532932752L;
      return new LY(this, var3);
   }

   LO Q(Object[] param1) {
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
      // 0a: lstore 3
      // 0b: pop
      // 0c: getstatic a/yo.a J
      // 0f: lload 3
      // 10: lxor
      // 11: lstore 3
      // 12: ldc2_w 4722191558939881352
      // 15: lload 3
      // 16: invokedynamic Ñ (JJ)[I bsm=a/yo.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: aload 0
      // 1c: getfield a/yo.C Ljava/util/Map;
      // 1f: aload 1
      // 20: bipush 1
      // 21: aaload
      // 22: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 27: checkcast a/LO
      // 2a: astore 6
      // 2c: astore 5
      // 2e: aload 6
      // 30: aload 5
      // 32: ifnonnull 5c
      // 35: ifnonnull 5a
      // 38: goto 45
      // 3b: ldc2_w 4722551826662075617
      // 3e: lload 3
      // 3f: invokedynamic Ñ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/yo.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44: athrow
      // 45: new java/lang/IllegalArgumentException
      // 48: dup
      // 49: aconst_null
      // 4a: pop
      // 4b: aconst_null
      // 4c: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 4f: athrow
      // 50: ldc2_w 4722551826662075617
      // 53: lload 3
      // 54: invokedynamic Ñ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/yo.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 59: athrow
      // 5a: aload 6
      // 5c: areturn
      // try (24 -> 28): 29 java/lang/IllegalArgumentException
      // try (27 -> 40): 40 java/lang/IllegalArgumentException
   }

   boolean A(Object[] var1) {
      return this.C.containsKey(var1[0]);
   }

   private static int z(Object[] var0) {
      int var1 = (Integer)var0[0];
      int var2 = (Integer)var0[1];
      return (var1 + var2 - 1) / var2 * var2;
   }

   static {
      a();
      long var0 = a ^ 43296256162136L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var4 = 563838859397574682L;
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
      b = var7;
   }

   private static IllegalArgumentException a(IllegalArgumentException var0) {
      return var0;
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (d[var4] != null) {
         return var4;
      }

      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 6;
         case 1 -> 60;
         case 2 -> 62;
         case 3 -> 42;
         case 4 -> 8;
         case 5 -> 5;
         case 6 -> 35;
         case 7 -> 9;
         case 8 -> 39;
         case 9 -> 32;
         case 10 -> 14;
         case 11 -> 36;
         case 12 -> 13;
         case 13 -> 28;
         case 14 -> 22;
         case 15 -> 16;
         case 16 -> 18;
         case 17 -> 1;
         case 18 -> 33;
         case 19 -> 17;
         case 20 -> 41;
         case 21 -> 20;
         case 22 -> 45;
         case 23 -> 0;
         case 24 -> 31;
         case 25 -> 21;
         case 26 -> 25;
         case 27 -> 48;
         case 28 -> 10;
         case 29 -> 53;
         case 30 -> 55;
         case 31 -> 23;
         case 32 -> 34;
         case 33 -> 38;
         case 34 -> 2;
         case 35 -> 40;
         case 36 -> 56;
         case 37 -> 43;
         case 38 -> 49;
         case 39 -> 59;
         case 40 -> 57;
         case 41 -> 24;
         case 42 -> 52;
         case 43 -> 46;
         case 44 -> 47;
         case 45 -> 11;
         case 46 -> 61;
         case 47 -> 44;
         case 48 -> 63;
         case 49 -> 15;
         case 50 -> 19;
         case 51 -> 26;
         case 52 -> 37;
         case 53 -> 30;
         case 54 -> 3;
         case 55 -> 27;
         case 56 -> 4;
         case 57 -> 50;
         case 58 -> 29;
         case 59 -> 58;
         case 60 -> 54;
         case 61 -> 12;
         case 62 -> 51;
         default -> 7;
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

      d[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      c[0] = "ye\\\u0001";
      c[1] = int.class;
      d[1] = "java/lang/Integer";
      c[2] = "^hn\\";
      c[3] = "\u0016\u0002,pU>c\"'\u007fDq\u0002,,t@+v";
      c[4] = "\u0013zw\r";
      c[5] = "\u001er";
      c[6] = "(;H={(#4Yr\u001c(.?Y=9\u00050=K10*6\u001fF?0463Q2";
      c[7] = "\u0006d\u0013K\u001b\n\rk\u0002\u0004f\u0012\u001el\u000bM";
      c[8] = "Ll70XwGc&\u007f9yLh\"%";
      c[9] = "j\u0011SU7j'\u001eU6 gW\t\u001aF?\u007fj\u0016THO";
      c[10] = "7qft\u0018{z~`\u0017\u000fx\ni/g\u0010n7vai`";
      c[11] = "mJ[R62e^D\u0016F?T\u0006W\u00076;4\u0003EW9VhGF\u001b+6mU\u0016\u0014F";
      c[12] = "$T`+/zi[fH\rh\u0019\t%\"gk#Hwqj\u000b";
      c[13] = "xKpk\u001e}p_o/nkA\u0001f4\b'<X86\u0003\u00199\nq\"\n$&D\u007fR";
      c[14] = "T\u0003gzBm\u0004\tf/%\u001dnM>)\u001a>\u0002\u001bx$_\\";
      c[15] = "\u0017\u0012@!XPZ\u001dFBOg*\n\t2PE\u0017\u0015G< ";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = c[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(d[var4], false, yo.class.getClassLoader());
            c[var4] = var5;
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
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = d[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            c[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  c[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(617486002651560L, 0L);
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
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = d[var4];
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
            c[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(617486002651560L, 0L);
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
                  c[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(617486002651560L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 244 && var8 != 'W' && var8 != 'b' && var8 != 232) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)c[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'C') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 209) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)c[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 244) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'W') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'b') {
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
         throw new RuntimeException("a/yo" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
