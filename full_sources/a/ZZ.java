package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.AbstractMap.SimpleImmutableEntry;

public class ZZ {
   private int O;
   private int m;
   private int R;
   private int t;
   private double u = 1.0;
   private long J;
   private static final long a = odd.JM(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[13];
   private static final String[] c = new String[13];

   public void h(int param1, int param2, int param3, int param4, double param5) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/ZZ.a J
      // 003: ldc2_w 37976375611634
      // 006: lxor
      // 007: lstore 7
      // 009: ldc2_w -8192412210332762668
      // 00c: lload 7
      // 00e: invokedynamic n (JJ)[Ljava/lang/String; bsm=a/ZZ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 013: astore 9
      // 015: iload 1
      // 016: aload 9
      // 018: ifnull 067
      // 01b: iload 2
      // 01c: ior
      // 01d: iload 3
      // 01e: ior
      // 01f: iload 4
      // 021: ior
      // 022: ifge 050
      // 025: goto 033
      // 028: ldc2_w -8192381947277433687
      // 02b: lload 7
      // 02d: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/ZZ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 032: athrow
      // 033: new java/lang/IllegalArgumentException
      // 036: dup
      // 037: iload 1
      // 038: iload 2
      // 039: iload 3
      // 03a: iload 4
      // 03c: pop
      // 03d: pop
      // 03e: pop
      // 03f: pop
      // 040: aconst_null
      // 041: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 044: athrow
      // 045: ldc2_w -8192381947277433687
      // 048: lload 7
      // 04a: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/ZZ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04f: athrow
      // 050: dload 5
      // 052: dconst_0
      // 053: aload 9
      // 055: ifnull 07d
      // 058: dcmpl
      // 059: goto 067
      // 05c: ldc2_w -8192381947277433687
      // 05f: lload 7
      // 061: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/ZZ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 066: athrow
      // 067: ifle 094
      // 06a: dload 5
      // 06c: ldc2_w Infinity
      // 06f: goto 07d
      // 072: ldc2_w -8192381947277433687
      // 075: lload 7
      // 077: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/ZZ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07c: athrow
      // 07d: dcmpg
      // 07e: aload 9
      // 080: ifnull 0ac
      // 083: iflt 0ab
      // 086: goto 094
      // 089: ldc2_w -8192381947277433687
      // 08c: lload 7
      // 08e: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/ZZ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 093: athrow
      // 094: new java/lang/IllegalArgumentException
      // 097: dup
      // 098: dload 5
      // 09a: pop2
      // 09b: aconst_null
      // 09c: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 09f: athrow
      // 0a0: ldc2_w -8192381947277433687
      // 0a3: lload 7
      // 0a5: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/ZZ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0aa: athrow
      // 0ab: iload 1
      // 0ac: aload 0
      // 0ad: aload 9
      // 0af: ifnull 0d6
      // 0b2: getfield a/ZZ.O I
      // 0b5: if_icmpne 15a
      // 0b8: goto 0c6
      // 0bb: ldc2_w -8192381947277433687
      // 0be: lload 7
      // 0c0: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/ZZ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c5: athrow
      // 0c6: iload 2
      // 0c7: aload 0
      // 0c8: goto 0d6
      // 0cb: ldc2_w -8192381947277433687
      // 0ce: lload 7
      // 0d0: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/ZZ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d5: athrow
      // 0d6: aload 9
      // 0d8: ifnull 112
      // 0db: getfield a/ZZ.m I
      // 0de: if_icmpne 15a
      // 0e1: goto 0ef
      // 0e4: ldc2_w -8192381947277433687
      // 0e7: lload 7
      // 0e9: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/ZZ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ee: athrow
      // 0ef: iload 3
      // 0f0: aload 9
      // 0f2: ifnull 128
      // 0f5: goto 103
      // 0f8: ldc2_w -8192381947277433687
      // 0fb: lload 7
      // 0fd: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/ZZ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 102: athrow
      // 103: aload 0
      // 104: goto 112
      // 107: ldc2_w -8192381947277433687
      // 10a: lload 7
      // 10c: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/ZZ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 111: athrow
      // 112: getfield a/ZZ.R I
      // 115: if_icmpne 15a
      // 118: iload 4
      // 11a: goto 128
      // 11d: ldc2_w -8192381947277433687
      // 120: lload 7
      // 122: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/ZZ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 127: athrow
      // 128: aload 9
      // 12a: ifnull 157
      // 12d: aload 0
      // 12e: getfield a/ZZ.t I
      // 131: if_icmpne 15a
      // 134: goto 142
      // 137: ldc2_w -8192381947277433687
      // 13a: lload 7
      // 13c: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/ZZ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 141: athrow
      // 142: dload 5
      // 144: aload 0
      // 145: getfield a/ZZ.u D
      // 148: dcmpl
      // 149: goto 157
      // 14c: ldc2_w -8192381947277433687
      // 14f: lload 7
      // 151: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/ZZ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 156: athrow
      // 157: ifeq 18d
      // 15a: aload 0
      // 15b: iload 1
      // 15c: putfield a/ZZ.O I
      // 15f: aload 0
      // 160: iload 2
      // 161: putfield a/ZZ.m I
      // 164: aload 0
      // 165: iload 3
      // 166: putfield a/ZZ.R I
      // 169: aload 0
      // 16a: iload 4
      // 16c: putfield a/ZZ.t I
      // 16f: aload 0
      // 170: dload 5
      // 172: putfield a/ZZ.u D
      // 175: aload 0
      // 176: dup
      // 177: getfield a/ZZ.J J
      // 17a: lconst_1
      // 17b: ladd
      // 17c: putfield a/ZZ.J J
      // 17f: goto 18d
      // 182: ldc2_w -8192381947277433687
      // 185: lload 7
      // 187: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/ZZ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18c: athrow
      // 18d: ldc2_w -8192565613298190000
      // 190: lload 7
      // 192: invokedynamic n (JJ)Z bsm=a/ZZ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 197: ifne 1b6
      // 19a: bipush 3
      // 19b: anewarray 73
      // 19e: ldc2_w -8192213403641394144
      // 1a1: lload 7
      // 1a3: invokedynamic n (Ljava/lang/Object;JJ)V bsm=a/ZZ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a8: goto 1b6
      // 1ab: ldc2_w -8192381947277433687
      // 1ae: lload 7
      // 1b0: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/ZZ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b5: athrow
      // 1b6: return
      // try (8 -> 18): 19 java/lang/IllegalArgumentException
      // try (11 -> 36): 36 java/lang/IllegalArgumentException
      // try (40 -> 45): 46 java/lang/IllegalArgumentException
      // try (50 -> 53): 54 java/lang/IllegalArgumentException
      // try (58 -> 62): 63 java/lang/IllegalArgumentException
      // try (61 -> 74): 74 java/lang/IllegalArgumentException
      // try (79 -> 84): 85 java/lang/IllegalArgumentException
      // try (82 -> 91): 92 java/lang/IllegalArgumentException
      // try (96 -> 100): 101 java/lang/IllegalArgumentException
      // try (98 -> 108): 109 java/lang/IllegalArgumentException
      // try (105 -> 114): 115 java/lang/IllegalArgumentException
      // try (119 -> 122): 123 java/lang/IllegalArgumentException
      // try (127 -> 132): 133 java/lang/IllegalArgumentException
      // try (129 -> 141): 142 java/lang/IllegalArgumentException
      // try (146 -> 168): 169 java/lang/IllegalArgumentException
      // try (173 -> 182): 183 java/lang/IllegalArgumentException
   }

   public float U() {
      return (float)(this.R / this.u);
   }

   public float Q() {
      return (float)(this.t / this.u);
   }

   public double l() {
      return this.u;
   }

   public float i(double var1) {
      return (float)(var1 * this.U() / Math.max(this.O, 1));
   }

   public float v(double var1) {
      return (float)(var1 * this.Q() / Math.max(this.m, 1));
   }

   public double x(float var1) {
      return var1 * this.u * this.O / Math.max(this.R, 1);
   }

   public double a(float var1) {
      return var1 * this.u * this.m / Math.max(this.t, 1);
   }

   public long D() {
      return this.J;
   }

   static {
      a();
   }

   private static IllegalArgumentException a(IllegalArgumentException var0) {
      return var0;
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (c[var4] != null) {
         return var4;
      }

      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 54;
         case 1 -> 56;
         case 2 -> 36;
         case 3 -> 11;
         case 4 -> 20;
         case 5 -> 37;
         case 6 -> 34;
         case 7 -> 4;
         case 8 -> 5;
         case 9 -> 32;
         case 10 -> 50;
         case 11 -> 61;
         case 12 -> 35;
         case 13 -> 14;
         case 14 -> 55;
         case 15 -> 62;
         case 16 -> 46;
         case 17 -> 24;
         case 18 -> 48;
         case 19 -> 58;
         case 20 -> 38;
         case 21 -> 0;
         case 22 -> 7;
         case 23 -> 27;
         case 24 -> 3;
         case 25 -> 39;
         case 26 -> 19;
         case 27 -> 25;
         case 28 -> 2;
         case 29 -> 51;
         case 30 -> 60;
         case 31 -> 8;
         case 32 -> 21;
         case 33 -> 13;
         case 34 -> 16;
         case 35 -> 23;
         case 36 -> 18;
         case 37 -> 9;
         case 38 -> 47;
         case 39 -> 52;
         case 40 -> 42;
         case 41 -> 22;
         case 42 -> 41;
         case 43 -> 49;
         case 44 -> 59;
         case 45 -> 44;
         case 46 -> 33;
         case 47 -> 45;
         case 48 -> 29;
         case 49 -> 30;
         case 50 -> 15;
         case 51 -> 28;
         case 52 -> 43;
         case 53 -> 57;
         case 54 -> 10;
         case 55 -> 17;
         case 56 -> 26;
         case 57 -> 40;
         case 58 -> 1;
         case 59 -> 63;
         case 60 -> 31;
         case 61 -> 12;
         case 62 -> 53;
         default -> 6;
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

      c[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      b[0] = "}w}\"";
      b[1] = "sP2Dw\u000b\u0006p9KfD{h*Lo\r\u0013";
      b[2] = "l!8j";
      b[3] = boolean.class;
      c[3] = "java/lang/Boolean";
      b[4] = "]\u0000!y";
      b[5] = "ktw\u0000\u001a}`{fO}}mpf\u0000XPsrt\fQ\u007fuPy\u0002Qau|n\u000f";
      b[6] = "\u00100CHN,e\u0010HG_c\u0018\b[@V*p";
      b[7] = void.class;
      c[7] = "java/lang/Void";
      b[8] = "~\u0012H\b\"\u0006u\u001dYGC\b~\u0016]\u001d";
      b[9] = "A IU:p\u00165\u001e\u0019^Ex`\u0017\u0001og\u0012f\t\u001b;\f";
      b[10] = "Xxp,F[\u000fn,p Yb?1qRJ\u0006h+~K0Y{,aZT\u000ea#x ";
      b[11] = "o.7O>afr6/\u0010\u0006:w;\u0016,gv\"eNU";
      b[12] = "d\u001371/[mO6Q;<1J;h=]}\u001fe0D\u0001gF!  \u00046\u0013=Q";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, ZZ.class.getClassLoader());
            b[var4] = var5;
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
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = c[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            b[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  b[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(621293218942328L, 0L);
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
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = c[var4];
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
            b[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(621293218942328L, 0L);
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
                  b[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(621293218942328L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'Z' && var8 != 'i' && var8 != 'V' && var8 != 'a') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'h') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'n') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'Z') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'i') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'V') {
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
         throw new RuntimeException("a/ZZ" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
