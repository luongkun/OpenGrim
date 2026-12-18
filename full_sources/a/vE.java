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

public class vE {
   float z;
   float B;
   float y;
   private static int I;
   private static final long a = odd.wd(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[13];
   private static final String[] c = new String[13];

   vE(float var1, float var2) {
      this(var1, var2, 0.0F);
   }

   vE(float var1, float var2, float var3) {
      this.z = var1;
      this.B = var2;
      this.y = var3;
   }

   vE o(Object[] var1) {
      return new vE(this.z, this.B, this.y);
   }

   vE O(Object[] var1) {
      vE var2 = (vE)var1[0];
      this.z = var2.z;
      this.B = var2.B;
      this.y = var2.y;
      return this;
   }

   vE A(Object[] var1) {
      vE var2 = (vE)var1[0];
      this.z = this.z + var2.z;
      this.B = this.B + var2.B;
      this.y = this.y + var2.y;
      return this;
   }

   vE e(Object[] var1) {
      vE var2 = (vE)var1[0];
      this.z = this.z - var2.z;
      this.B = this.B - var2.B;
      this.y = this.y - var2.y;
      return this;
   }

   vE b(Object[] var1) {
      float var2 = (Float)var1[0];
      this.z *= var2;
      this.B *= var2;
      this.y *= var2;
      return this;
   }

   vE J(Object[] var1) {
      float var2 = (Float)var1[0];
      this.z /= var2;
      this.B /= var2;
      this.y /= var2;
      return this;
   }

   vE z(Object[] param1) {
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
      // 0c: getstatic a/vE.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: ldc2_w 243697469935373162
      // 15: lload 2
      // 16: invokedynamic z (JJ)I bsm=a/vE.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: istore 4
      // 1d: iload 4
      // 1f: aload 0
      // 20: getfield a/vE.z F
      // 23: aload 0
      // 24: getfield a/vE.z F
      // 27: fmul
      // 28: aload 0
      // 29: getfield a/vE.B F
      // 2c: aload 0
      // 2d: getfield a/vE.B F
      // 30: fmul
      // 31: fadd
      // 32: f2d
      // 33: invokestatic java/lang/Math.sqrt (D)D
      // 36: d2f
      // 37: fstore 5
      // 39: ifne 8b
      // 3c: fload 5
      // 3e: ldc 1.0E-4
      // 40: fcmpg
      // 41: ifge 73
      // 44: goto 51
      // 47: ldc2_w 243612573436801964
      // 4a: lload 2
      // 4b: invokedynamic z (Ljava/lang/Object;JJ)La/Pl; bsm=a/vE.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50: athrow
      // 51: aload 0
      // 52: lload 2
      // 53: lconst_0
      // 54: lcmp
      // 55: ifle 97
      // 58: fconst_0
      // 59: putfield a/vE.z F
      // 5c: iload 4
      // 5e: aload 0
      // 5f: fconst_0
      // 60: putfield a/vE.B F
      // 63: ifeq 96
      // 66: goto 73
      // 69: ldc2_w 243612573436801964
      // 6c: lload 2
      // 6d: invokedynamic z (Ljava/lang/Object;JJ)La/Pl; bsm=a/vE.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 72: athrow
      // 73: aload 0
      // 74: dup
      // 75: getfield a/vE.z F
      // 78: fload 5
      // 7a: fdiv
      // 7b: putfield a/vE.z F
      // 7e: goto 8b
      // 81: ldc2_w 243612573436801964
      // 84: lload 2
      // 85: invokedynamic z (Ljava/lang/Object;JJ)La/Pl; bsm=a/vE.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8a: athrow
      // 8b: aload 0
      // 8c: dup
      // 8d: getfield a/vE.B F
      // 90: fload 5
      // 92: fdiv
      // 93: putfield a/vE.B F
      // 96: aload 0
      // 97: areturn
      // try (32 -> 37): 38 a/Pl
      // try (33 -> 54): 55 a/Pl
      // try (42 -> 65): 66 a/Pl
   }

   vE h(Object[] param1) {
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
      // 0c: getstatic a/vE.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: ldc2_w 2537991787042069653
      // 15: lload 2
      // 16: invokedynamic z (JJ)I bsm=a/vE.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: istore 4
      // 1d: iload 4
      // 1f: aload 0
      // 20: getfield a/vE.z F
      // 23: aload 0
      // 24: getfield a/vE.z F
      // 27: fmul
      // 28: aload 0
      // 29: getfield a/vE.B F
      // 2c: aload 0
      // 2d: getfield a/vE.B F
      // 30: fmul
      // 31: fadd
      // 32: aload 0
      // 33: getfield a/vE.y F
      // 36: aload 0
      // 37: getfield a/vE.y F
      // 3a: fmul
      // 3b: fadd
      // 3c: f2d
      // 3d: invokestatic java/lang/Math.sqrt (D)D
      // 40: d2f
      // 41: fstore 5
      // 43: ifeq a5
      // 46: fload 5
      // 48: ldc 1.0E-4
      // 4a: fcmpg
      // 4b: ifge 82
      // 4e: goto 5b
      // 51: ldc2_w 2538648991895835638
      // 54: lload 2
      // 55: invokedynamic z (Ljava/lang/Object;JJ)La/Pl; bsm=a/vE.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a: athrow
      // 5b: aload 0
      // 5c: lload 2
      // 5d: lconst_1
      // 5e: lcmp
      // 5f: iflt b1
      // 62: fconst_0
      // 63: putfield a/vE.z F
      // 66: iload 4
      // 68: aload 0
      // 69: fconst_0
      // 6a: putfield a/vE.B F
      // 6d: aload 0
      // 6e: fconst_0
      // 6f: putfield a/vE.y F
      // 72: ifne b0
      // 75: goto 82
      // 78: ldc2_w 2538648991895835638
      // 7b: lload 2
      // 7c: invokedynamic z (Ljava/lang/Object;JJ)La/Pl; bsm=a/vE.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 81: athrow
      // 82: aload 0
      // 83: dup
      // 84: getfield a/vE.z F
      // 87: fload 5
      // 89: fdiv
      // 8a: putfield a/vE.z F
      // 8d: aload 0
      // 8e: dup
      // 8f: getfield a/vE.B F
      // 92: fload 5
      // 94: fdiv
      // 95: putfield a/vE.B F
      // 98: goto a5
      // 9b: ldc2_w 2538648991895835638
      // 9e: lload 2
      // 9f: invokedynamic z (Ljava/lang/Object;JJ)La/Pl; bsm=a/vE.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a4: athrow
      // a5: aload 0
      // a6: dup
      // a7: getfield a/vE.y F
      // aa: fload 5
      // ac: fdiv
      // ad: putfield a/vE.y F
      // b0: aload 0
      // b1: areturn
      // try (38 -> 43): 44 a/Pl
      // try (39 -> 63): 64 a/Pl
      // try (48 -> 80): 81 a/Pl
   }

   vE C(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 1
      // 01: dup
      // 02: bipush 1
      // 03: aaload
      // 04: checkcast a/vE
      // 07: astore 2
      // 08: dup
      // 09: bipush 0
      // 0a: aaload
      // 0b: checkcast java/lang/Long
      // 0e: invokevirtual java/lang/Long.longValue ()J
      // 11: lstore 3
      // 12: pop
      // 13: getstatic a/vE.a J
      // 16: lload 3
      // 17: lxor
      // 18: lstore 3
      // 19: aload 0
      // 1a: getfield a/vE.B F
      // 1d: aload 2
      // 1e: getfield a/vE.y F
      // 21: fmul
      // 22: aload 0
      // 23: getfield a/vE.y F
      // 26: aload 2
      // 27: getfield a/vE.B F
      // 2a: fmul
      // 2b: fsub
      // 2c: fstore 6
      // 2e: ldc2_w -1326313352025173446
      // 31: lload 3
      // 32: invokedynamic z (JJ)I bsm=a/vE.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: aload 0
      // 38: getfield a/vE.y F
      // 3b: aload 2
      // 3c: getfield a/vE.z F
      // 3f: fmul
      // 40: aload 0
      // 41: getfield a/vE.z F
      // 44: aload 2
      // 45: getfield a/vE.y F
      // 48: fmul
      // 49: fsub
      // 4a: fstore 7
      // 4c: aload 0
      // 4d: getfield a/vE.z F
      // 50: aload 2
      // 51: getfield a/vE.B F
      // 54: fmul
      // 55: aload 0
      // 56: getfield a/vE.B F
      // 59: aload 2
      // 5a: getfield a/vE.z F
      // 5d: fmul
      // 5e: fsub
      // 5f: fstore 8
      // 61: aload 0
      // 62: fload 6
      // 64: putfield a/vE.z F
      // 67: istore 5
      // 69: aload 0
      // 6a: fload 7
      // 6c: putfield a/vE.B F
      // 6f: aload 0
      // 70: fload 8
      // 72: putfield a/vE.y F
      // 75: aload 0
      // 76: iload 5
      // 78: ifne ac
      // 7b: ldc2_w -1327135432048599052
      // 7e: lload 3
      // 7f: invokedynamic z (JJ)Z bsm=a/vE.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 84: ifeq a2
      // 87: goto 94
      // 8a: ldc2_w -1327391103037203111
      // 8d: lload 3
      // 8e: invokedynamic z (Ljava/lang/Object;JJ)La/Pl; bsm=a/vE.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 93: athrow
      // 94: bipush 0
      // 95: goto a3
      // 98: ldc2_w -1327391103037203111
      // 9b: lload 3
      // 9c: invokedynamic z (Ljava/lang/Object;JJ)La/Pl; bsm=a/vE.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a1: athrow
      // a2: bipush 1
      // a3: ldc2_w -1327303750167300926
      // a6: lload 3
      // a7: invokedynamic z (ZJJ)V bsm=a/vE.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ac: areturn
      // try (60 -> 73): 74 a/Pl
      // try (69 -> 80): 80 a/Pl
   }

   vE t(Object[] var1) {
      float var2 = (Float)var1[0];
      float var3 = this.z;
      float var4 = this.B;
      float var5 = (float)Math.toRadians(var2);
      this.z = (float)(Math.cos(var5) * var3 - Math.sin(var5) * var4);
      this.B = (float)(Math.sin(var5) * var3 + Math.cos(var5) * var4);
      return this;
   }

   public static void K(int var0) {
      I = var0;
   }

   public static int U() {
      return I;
   }

   public static int E() {
      int var0 = U();
      return var0 == 0 ? 14 : 0;
   }

   static {
      long var0 = a ^ 25193285527398L;
      a();
      if (a<"z">(358221020894952277L, var0) == 0) {
         a<"z">(36, 359074167297470724L, var0);
      }
   }

   private static Pl a(Pl var0) {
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
         case 0 -> 2;
         case 1 -> 7;
         case 2 -> 17;
         case 3 -> 1;
         case 4 -> 60;
         case 5 -> 20;
         case 6 -> 51;
         case 7 -> 25;
         case 8 -> 29;
         case 9 -> 38;
         case 10 -> 62;
         case 11 -> 21;
         case 12 -> 59;
         case 13 -> 23;
         case 14 -> 58;
         case 15 -> 56;
         case 16 -> 30;
         case 17 -> 49;
         case 18 -> 11;
         case 19 -> 28;
         case 20 -> 52;
         case 21 -> 40;
         case 22 -> 44;
         case 23 -> 9;
         case 24 -> 48;
         case 25 -> 5;
         case 26 -> 50;
         case 27 -> 47;
         case 28 -> 18;
         case 29 -> 35;
         case 30 -> 19;
         case 31 -> 27;
         case 32 -> 13;
         case 33 -> 53;
         case 34 -> 0;
         case 35 -> 36;
         case 36 -> 57;
         case 37 -> 61;
         case 38 -> 4;
         case 39 -> 37;
         case 40 -> 12;
         case 41 -> 3;
         case 42 -> 46;
         case 43 -> 34;
         case 44 -> 45;
         case 45 -> 6;
         case 46 -> 22;
         case 47 -> 31;
         case 48 -> 26;
         case 49 -> 14;
         case 50 -> 32;
         case 51 -> 55;
         case 52 -> 15;
         case 53 -> 10;
         case 54 -> 16;
         case 55 -> 43;
         case 56 -> 24;
         case 57 -> 33;
         case 58 -> 41;
         case 59 -> 54;
         case 60 -> 8;
         case 61 -> 63;
         case 62 -> 42;
         default -> 39;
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
      b[0] = "\u0015\u0017Sn";
      b[1] = int.class;
      c[1] = "java/lang/Integer";
      b[2] = "+Y't";
      b[3] = void.class;
      c[3] = "java/lang/Void";
      b[4] = "WF$G";
      b[5] = boolean.class;
      c[5] = "java/lang/Boolean";
      b[6] = "7G<LH\"<H-\u0003),7C)Y";
      b[7] = "\u001f~\u0000b\u001dg\u0019/\u0019\u0013 \u001a\u001d)\u0015p\fx\u0014)Zrm";
      b[8] = "ZqD25N\\ ]C,3X Q<*T\n=D}E\n\u000e=\\,\"X\u0013(\u001dC";
      b[9] = "\r2zJ2GIgs\u0016\tS62{H`KLxv\u001ey+\fo\u007fF7\u001bU{x\u001d\t";
      b[10] = "\b\u0011Q\u001a|\b\u000e@HkQu\nFD\bm\u0017\u0003F\u000b\n\f";
      b[11] = "\u0007~\u0014\n#\u0018\u0001/\r{\u0010e\u0005)\u0001\u00182\u0007\f)N\u001aS_Z#\u0012Ec\u0006N$I{";
      b[12] = "\u0004p8}|)@%1!G%?p9\u007f.%E:4)7E";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, vE.class.getClassLoader());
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
            var12 = b(461018212759898L, 0L);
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
            var23 = b(461018212759898L, 0L);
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
            var23 = b(461018212759898L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 204 && var8 != 249 && var8 != 208 && var8 != 'n') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 181) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'z') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 204) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 249) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 208) {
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
         throw new RuntimeException("a/vE" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
