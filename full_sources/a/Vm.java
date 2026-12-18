package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Objects;
import java.util.AbstractMap.SimpleImmutableEntry;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

class Vm extends Vb {
   final Iu this$0;
   private static final long a = odd.hI(MethodHandles.lookup().lookupClass());
   private static final long b;
   private static final Object[] c = new Object[28];
   private static final String[] d = new String[28];

   private Vm(Iu var1) {
      Objects.requireNonNull(var1);
      this.this$0 = var1;
      super();
   }

   @Override
   protected boolean Z() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/Vm.a J
      // 003: ldc2_w 57244274565567
      // 006: lxor
      // 007: lstore 1
      // 008: ldc2_w 4968224487923184346
      // 00b: lload 1
      // 00c: invokedynamic Ë (JJ)I bsm=a/Vm.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: istore 3
      // 012: aload 0
      // 013: iload 3
      // 014: ifeq 041
      // 017: getfield a/Vm.this$0 La/Iu;
      // 01a: ldc2_w 4968738534914670564
      // 01d: lload 1
      // 01e: invokedynamic W (Ljava/lang/Object;JJ)La/f; bsm=a/Vm.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 023: ifnull 135
      // 026: goto 033
      // 029: ldc2_w 4968311226303858324
      // 02c: lload 1
      // 02d: invokedynamic Ë (Ljava/lang/Object;JJ)La/Pl; bsm=a/Vm.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 032: athrow
      // 033: aload 0
      // 034: goto 041
      // 037: ldc2_w 4968311226303858324
      // 03a: lload 1
      // 03b: invokedynamic Ë (Ljava/lang/Object;JJ)La/Pl; bsm=a/Vm.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 040: athrow
      // 041: getfield a/Vm.this$0 La/Iu;
      // 044: ldc2_w 4968045315752004040
      // 047: lload 1
      // 048: invokedynamic Û (Ljava/lang/Object;JJ)La/M8; bsm=a/Vm.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04d: ldc2_w 4969604890810962980
      // 050: lload 1
      // 051: invokedynamic W (Ljava/lang/Object;JJ)Z bsm=a/Vm.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 056: iload 3
      // 057: ifeq 136
      // 05a: ifeq 135
      // 05d: goto 06a
      // 060: ldc2_w 4968311226303858324
      // 063: lload 1
      // 064: invokedynamic Ë (Ljava/lang/Object;JJ)La/Pl; bsm=a/Vm.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 069: athrow
      // 06a: aload 0
      // 06b: getfield a/Vm.this$0 La/Iu;
      // 06e: ldc2_w 4969522187042730957
      // 071: lload 1
      // 072: invokedynamic Û (Ljava/lang/Object;JJ)Z bsm=a/Vm.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 077: iload 3
      // 078: ifeq 136
      // 07b: goto 088
      // 07e: ldc2_w 4968311226303858324
      // 081: lload 1
      // 082: invokedynamic Ë (Ljava/lang/Object;JJ)La/Pl; bsm=a/Vm.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 087: athrow
      // 088: ifne 135
      // 08b: goto 098
      // 08e: ldc2_w 4968311226303858324
      // 091: lload 1
      // 092: invokedynamic Ë (Ljava/lang/Object;JJ)La/Pl; bsm=a/Vm.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 097: athrow
      // 098: aload 0
      // 099: getfield a/Vm.this$0 La/Iu;
      // 09c: getstatic a/Vm.b J
      // 09f: l2i
      // 0a0: ldc2_w 4969522187042730957
      // 0a3: lload 1
      // 0a4: invokedynamic a (Ljava/lang/Object;ZJJ)V bsm=a/Vm.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a9: aload 0
      // 0aa: getfield a/Vm.this$0 La/Iu;
      // 0ad: ldc2_w 4968828518164374883
      // 0b0: lload 1
      // 0b1: invokedynamic Û (Ljava/lang/Object;JJ)La/fb; bsm=a/Vm.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b6: new a/CPw
      // 0b9: dup
      // 0ba: aload 0
      // 0bb: getfield a/Vm.this$0 La/Iu;
      // 0be: ldc2_w 4968899488448915003
      // 0c1: lload 1
      // 0c2: invokedynamic W (Ljava/lang/Object;JJ)F bsm=a/Vm.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c7: aload 0
      // 0c8: getfield a/Vm.this$0 La/Iu;
      // 0cb: ldc2_w 4968707282503055440
      // 0ce: lload 1
      // 0cf: invokedynamic W (Ljava/lang/Object;JJ)La/Pk; bsm=a/Vm.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d4: ldc2_w 4969465513391558727
      // 0d7: lload 1
      // 0d8: invokedynamic W (Ljava/lang/Object;JJ)F bsm=a/Vm.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dd: fsub
      // 0de: aload 0
      // 0df: getfield a/Vm.this$0 La/Iu;
      // 0e2: ldc2_w 4968960051361401080
      // 0e5: lload 1
      // 0e6: invokedynamic W (Ljava/lang/Object;JJ)F bsm=a/Vm.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0eb: aload 0
      // 0ec: getfield a/Vm.this$0 La/Iu;
      // 0ef: ldc2_w 4968707282503055440
      // 0f2: lload 1
      // 0f3: invokedynamic W (Ljava/lang/Object;JJ)La/Pk; bsm=a/Vm.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f8: ldc2_w 4968627095127845158
      // 0fb: lload 1
      // 0fc: invokedynamic W (Ljava/lang/Object;JJ)F bsm=a/Vm.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 101: fsub
      // 102: aload 0
      // 103: getfield a/Vm.this$0 La/Iu;
      // 106: ldc2_w 4969688090215586000
      // 109: lload 1
      // 10a: invokedynamic W (Ljava/lang/Object;JJ)F bsm=a/Vm.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10f: aload 0
      // 110: getfield a/Vm.this$0 La/Iu;
      // 113: ldc2_w 4969125296203062325
      // 116: lload 1
      // 117: invokedynamic W (Ljava/lang/Object;JJ)F bsm=a/Vm.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11c: invokespecial a/CPw.<init> (FFFF)V
      // 11f: ldc2_w 4969030949564786305
      // 122: lload 1
      // 123: invokedynamic W (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/Vm.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 128: goto 135
      // 12b: ldc2_w 4968311226303858324
      // 12e: lload 1
      // 12f: invokedynamic Ë (Ljava/lang/Object;JJ)La/Pl; bsm=a/Vm.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 134: athrow
      // 135: bipush 0
      // 136: ireturn
      // try (8 -> 16): 17 a/Pl
      // try (11 -> 22): 23 a/Pl
      // try (27 -> 37): 38 a/Pl
      // try (36 -> 49): 50 a/Pl
      // try (42 -> 55): 56 a/Pl
      // try (54 -> 116): 117 a/Pl
   }

   static {
      b();
      long var0 = a ^ 28937203780645L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var4 = 6741714946213776939L;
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

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int e(long var0, long var2) {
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
         case 0 -> 33;
         case 1 -> 21;
         case 2 -> 18;
         case 3 -> 11;
         case 4 -> 49;
         case 5 -> 56;
         case 6 -> 58;
         case 7 -> 17;
         case 8 -> 23;
         case 9 -> 12;
         case 10 -> 45;
         case 11 -> 10;
         case 12 -> 55;
         case 13 -> 42;
         case 14 -> 37;
         case 15 -> 28;
         case 16 -> 4;
         case 17 -> 13;
         case 18 -> 31;
         case 19 -> 46;
         case 20 -> 59;
         case 21 -> 24;
         case 22 -> 30;
         case 23 -> 38;
         case 24 -> 6;
         case 25 -> 44;
         case 26 -> 50;
         case 27 -> 26;
         case 28 -> 51;
         case 29 -> 63;
         case 30 -> 8;
         case 31 -> 35;
         case 32 -> 5;
         case 33 -> 9;
         case 34 -> 57;
         case 35 -> 53;
         case 36 -> 2;
         case 37 -> 54;
         case 38 -> 61;
         case 39 -> 52;
         case 40 -> 20;
         case 41 -> 32;
         case 42 -> 15;
         case 43 -> 14;
         case 44 -> 47;
         case 45 -> 62;
         case 46 -> 60;
         case 47 -> 39;
         case 48 -> 41;
         case 49 -> 22;
         case 50 -> 1;
         case 51 -> 0;
         case 52 -> 29;
         case 53 -> 40;
         case 54 -> 3;
         case 55 -> 25;
         case 56 -> 36;
         case 57 -> 48;
         case 58 -> 43;
         case 59 -> 19;
         case 60 -> 34;
         case 61 -> 27;
         case 62 -> 16;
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

   private static void b() {
      c[0] = "r\u0011^p";
      c[1] = "\u0014\u0016\\6";
      c[2] = "Gp\u0005y";
      c[3] = "p/T(";
      c[4] = "u\u0019\u007fV";
      c[5] = int.class;
      d[5] = "java/lang/Integer";
      c[6] = float.class;
      d[6] = "java/lang/Float";
      c[7] = "h\u0019\u0003T";
      c[8] = "#<mt\u000e\u0000(3|;o\u000e#8xa";
      c[9] = void.class;
      d[9] = "java/lang/Void";
      c[10] = "\u000b\u000bbo";
      c[11] = "j\u0002^";
      c[12] = boolean.class;
      d[12] = "java/lang/Boolean";
      c[13] = "YM:t\u001dl\f\u001d*J?\u007f3] #\u0006oHE/+";
      c[14] = "-/X\b\u001f2,8\\\ts=\u0014h\u0007\u001dO8n>\n\u0014\u0003T.1\nO\u001f.x<\u0003\u0003s";
      c[15] = "Rp\u007f\u001avi\tlm\rL[i&g\u0013'wVx)Rp\u000b";
      c[16] = "SB\u001bM\u001b8\u0006\u0012\u000bs&Z\u0005O\u0016\u0002\u000e1PX\u0001\u0014i";
      c[17] = "z;X!ir/kH\u001fv\u0010,6Un|{y!Bx\u001b";
      c[18] = ";\u001f%\u0019\u000emnO5'\u0007\u000fm\u0012(V\u001bd8\u0005?@|";
      c[19] = "\u0002\u001c#H\u0010\u007fZ\u0011~\f*(>^$\u0002J6X^\u007f_FF\u0000\b\u007fOD~O\u0007{V*";
      c[20] = "y\u0011D\u0000\u0012z,AT>\u0003\u0018,\u0018MP\u0001~vFVD`";
      c[21] = "1\\0LFEk\u0002+X'~\u000e\u0002/_VDeW8H@#";
      c[22] = "'YO\"Nir\t_\u001clsM\u000e@~G1tVM#\u0003";
      c[23] = "k(m\u001f\u001co>x}!\u0017\r1s\u007fN^tfx-Xn";
      c[24] = "Xko\u0012Mo\r;\u007f,or20rVP}\u0002jf]V";
      c[25] = "~Ekyfr$\u001bpm\u0007UA\u001btjvs*Nc}`\u0014";
      c[26] = "\u0012D+j\u0001\u000eG\u0014;T+lDI&%\u0014\u0007\u0011^13s";
      c[27] = "vI\u0014.g1nF\u001cG[J=N\u0007(vzgZ\f.\u0006";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = c[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(d[var4], false, Vm.class.getClassLoader());
            c[var4] = var5;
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
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = d[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = c(var12, var10, var11);
         if (var13 != null) {
            c[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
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
            var12 = f(570608518339201L, 0L);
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
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = d[var4];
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
            c[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(570608518339201L, 0L);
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
            var23 = f(570608518339201L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 219 && var8 != 'a' && var8 != 'n' && var8 != 254) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)c[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'W') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 203) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)c[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 219) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'a') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'n') {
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

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/Vm" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
