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

public non-sealed class Mk extends My {
   private final float r;
   private float u;
   private static int[] m;
   private static final long a = odd.gU(MethodHandles.lookup().lookupClass());
   private static final Object[] d = new Object[20];
   private static final String[] g = new String[20];

   public Mk(OB var1, float var2, Kw var3) {
      long var4 = a ^ 81335682213886L;
      long var6 = var4 ^ 85754872953805L;
      super(var1, var3);
      Object[] var10004 = new Object[]{null, var2};
      var10004[0] = var6;
      this.r = b<"U">(var10004, 4590582810570776871L, var4);
      this.u = this.r;
   }

   @Override
   public void Z() {
      long var1 = a ^ 95206711501341L;
      b<"b">(this, this.r, 4202290989558416686L, var1);
   }

   public float V() {
      return this.u;
   }

   public void W(float param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Mk.a J
      // 03: ldc2_w 52376287307921
      // 06: lxor
      // 07: lstore 2
      // 08: lload 2
      // 09: dup2
      // 0a: ldc2_w 47991447663778
      // 0d: lxor
      // 0e: lstore 4
      // 10: dup2
      // 11: ldc2_w 71636345270603
      // 14: lxor
      // 15: dup2
      // 16: bipush 32
      // 18: lushr
      // 19: l2i
      // 1a: istore 6
      // 1c: dup2
      // 1d: bipush 32
      // 1f: lshl
      // 20: bipush 40
      // 22: lushr
      // 23: l2i
      // 24: istore 7
      // 26: dup2
      // 27: bipush 56
      // 29: lshl
      // 2a: bipush 56
      // 2c: lushr
      // 2d: l2i
      // 2e: istore 8
      // 30: pop2
      // 31: pop2
      // 32: ldc2_w -1091373198337111035
      // 35: lload 2
      // 36: invokedynamic U (JJ)Ljava/lang/String; bsm=a/Mk.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b: astore 9
      // 3d: aload 9
      // 3f: lload 4
      // 41: fload 1
      // 42: bipush 2
      // 43: anewarray 33
      // 46: dup_x1
      // 47: swap
      // 48: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 4b: bipush 1
      // 4c: swap
      // 4d: aastore
      // 4e: dup_x2
      // 4f: dup_x2
      // 50: pop
      // 51: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 54: bipush 0
      // 55: swap
      // 56: aastore
      // 57: ldc2_w -1091453422120980920
      // 5a: lload 2
      // 5b: invokedynamic U (Ljava/lang/Object;JJ)F bsm=a/Mk.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 60: fstore 10
      // 62: ifnonnull 8f
      // 65: fload 10
      // 67: aload 0
      // 68: getfield a/Mk.u F
      // 6b: fcmpl
      // 6c: ifeq bc
      // 6f: goto 7c
      // 72: ldc2_w -1091504855347529130
      // 75: lload 2
      // 76: invokedynamic U (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Mk.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7b: athrow
      // 7c: aload 0
      // 7d: fload 10
      // 7f: putfield a/Mk.u F
      // 82: goto 8f
      // 85: ldc2_w -1091504855347529130
      // 88: lload 2
      // 89: invokedynamic U (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Mk.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8e: athrow
      // 8f: aload 0
      // 90: iload 6
      // 92: iload 7
      // 94: iload 8
      // 96: i2b
      // 97: bipush 3
      // 98: anewarray 33
      // 9b: dup_x1
      // 9c: swap
      // 9d: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // a0: bipush 2
      // a1: swap
      // a2: aastore
      // a3: dup_x1
      // a4: swap
      // a5: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // a8: bipush 1
      // a9: swap
      // aa: aastore
      // ab: dup_x1
      // ac: swap
      // ad: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // b0: bipush 0
      // b1: swap
      // b2: aastore
      // b3: ldc2_w -1090609447230328943
      // b6: lload 2
      // b7: invokedynamic b (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/Mk.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bc: return
      // try (59 -> 65): 66 java/lang/IllegalArgumentException
      // try (60 -> 73): 74 java/lang/IllegalArgumentException
   }

   public void D(float param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Mk.a J
      // 03: ldc2_w 3323189410858
      // 06: lxor
      // 07: lstore 2
      // 08: lload 2
      // 09: dup2
      // 0a: ldc2_w 7707608834073
      // 0d: lxor
      // 0e: lstore 4
      // 10: dup2
      // 11: ldc2_w 15986837476700
      // 14: lxor
      // 15: lstore 6
      // 17: pop2
      // 18: ldc2_w 2621523228744865982
      // 1b: lload 2
      // 1c: invokedynamic U (JJ)Ljava/lang/String; bsm=a/Mk.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21: astore 8
      // 23: aload 8
      // 25: lload 4
      // 27: fload 1
      // 28: bipush 2
      // 29: anewarray 33
      // 2c: dup_x1
      // 2d: swap
      // 2e: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 31: bipush 1
      // 32: swap
      // 33: aastore
      // 34: dup_x2
      // 35: dup_x2
      // 36: pop
      // 37: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3a: bipush 0
      // 3b: swap
      // 3c: aastore
      // 3d: ldc2_w 2621460305630329587
      // 40: lload 2
      // 41: invokedynamic U (Ljava/lang/Object;JJ)F bsm=a/Mk.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46: fstore 9
      // 48: ifnonnull 75
      // 4b: fload 9
      // 4d: aload 0
      // 4e: getfield a/Mk.u F
      // 51: fcmpl
      // 52: ifeq 8e
      // 55: goto 62
      // 58: ldc2_w 2621410244636225261
      // 5b: lload 2
      // 5c: invokedynamic U (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Mk.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 61: athrow
      // 62: aload 0
      // 63: fload 9
      // 65: putfield a/Mk.u F
      // 68: goto 75
      // 6b: ldc2_w 2621410244636225261
      // 6e: lload 2
      // 6f: invokedynamic U (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Mk.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 74: athrow
      // 75: aload 0
      // 76: lload 6
      // 78: bipush 1
      // 79: anewarray 33
      // 7c: dup_x2
      // 7d: dup_x2
      // 7e: pop
      // 7f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 82: bipush 0
      // 83: swap
      // 84: aastore
      // 85: ldc2_w 2622841377144810977
      // 88: lload 2
      // 89: invokedynamic b (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/Mk.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8e: return
      // try (40 -> 46): 47 java/lang/IllegalArgumentException
      // try (41 -> 54): 55 java/lang/IllegalArgumentException
   }

   private static float o(Object[] param0) {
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
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 2
      // 0b: dup
      // 0c: bipush 1
      // 0d: aaload
      // 0e: checkcast java/lang/Float
      // 11: invokevirtual java/lang/Float.floatValue ()F
      // 14: fstore 1
      // 15: pop
      // 16: getstatic a/Mk.a J
      // 19: lload 2
      // 1a: lxor
      // 1b: lstore 2
      // 1c: ldc2_w 6643089777395605743
      // 1f: lload 2
      // 20: invokedynamic U (JJ)Ljava/lang/String; bsm=a/Mk.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25: astore 4
      // 27: fload 1
      // 28: aload 4
      // 2a: ifnonnull 58
      // 2d: invokestatic java/lang/Float.isFinite (F)Z
      // 30: ifne 55
      // 33: goto 40
      // 36: ldc2_w 6642920717965383356
      // 39: lload 2
      // 3a: invokedynamic U (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Mk.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f: athrow
      // 40: new java/lang/IllegalArgumentException
      // 43: dup
      // 44: fload 1
      // 45: pop
      // 46: aconst_null
      // 47: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 4a: athrow
      // 4b: ldc2_w 6642920717965383356
      // 4e: lload 2
      // 4f: invokedynamic U (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Mk.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54: athrow
      // 55: fload 1
      // 56: fconst_0
      // 57: fadd
      // 58: freturn
      // try (22 -> 27): 28 java/lang/IllegalArgumentException
      // try (25 -> 39): 39 java/lang/IllegalArgumentException
   }

   public static void e(int[] var0) {
      m = var0;
   }

   public static int[] U() {
      return m;
   }

   static {
      long var0 = a ^ 136212250600674L;
      a();
      if (b<"U">(-4850685325329901567L, var0) != null) {
         b<"U">(new int[1], -4852178779960497060L, var0);
      }
   }

   private static IllegalArgumentException a(IllegalArgumentException var0) {
      return var0;
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (g[var4] != null) {
         return var4;
      }

      Object var5 = d[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 10;
         case 1 -> 31;
         case 2 -> 46;
         case 3 -> 36;
         case 4 -> 22;
         case 5 -> 4;
         case 6 -> 12;
         case 7 -> 55;
         case 8 -> 42;
         case 9 -> 37;
         case 10 -> 61;
         case 11 -> 3;
         case 12 -> 23;
         case 13 -> 25;
         case 14 -> 20;
         case 15 -> 19;
         case 16 -> 26;
         case 17 -> 16;
         case 18 -> 50;
         case 19 -> 29;
         case 20 -> 18;
         case 21 -> 41;
         case 22 -> 2;
         case 23 -> 56;
         case 24 -> 43;
         case 25 -> 47;
         case 26 -> 54;
         case 27 -> 39;
         case 28 -> 45;
         case 29 -> 59;
         case 30 -> 14;
         case 31 -> 15;
         case 32 -> 32;
         case 33 -> 38;
         case 34 -> 52;
         case 35 -> 30;
         case 36 -> 40;
         case 37 -> 48;
         case 38 -> 44;
         case 39 -> 13;
         case 40 -> 6;
         case 41 -> 35;
         case 42 -> 24;
         case 43 -> 0;
         case 44 -> 27;
         case 45 -> 11;
         case 46 -> 60;
         case 47 -> 57;
         case 48 -> 63;
         case 49 -> 21;
         case 50 -> 33;
         case 51 -> 51;
         case 52 -> 9;
         case 53 -> 58;
         case 54 -> 1;
         case 55 -> 62;
         case 56 -> 34;
         case 57 -> 5;
         case 58 -> 53;
         case 59 -> 17;
         case 60 -> 28;
         case 61 -> 49;
         case 62 -> 7;
         default -> 8;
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

      g[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      d[0] = "\\\u0003'@";
      d[1] = "\u0016<";
      d[2] = "mh";
      d[3] = void.class;
      g[3] = "java/lang/Void";
      d[4] = "\u0003FrPIvvfy_X9\u0017hrT\\cc";
      d[5] = float.class;
      g[5] = "java/lang/Float";
      d[6] = "b\u001dV\u001agri\u0012GU\u0000rd\u0019G\u001a%_z\u001bU\u0016,p|9X\u0018,n|\u0015O\u0015";
      d[7] = "-RGJ";
      d[8] = "\u001a2S2T&\u0011=B})>\u0002:K4";
      d[9] = "Yq^\u001d@!,QU\u0012QnM_^\u0019U49";
      d[10] = "\b%R\u0001L\u0001}\u0005Y\u000e]N\u001c\u000bR\u0005Y\u0014h";
      d[11] = "KM\u0007cmH@B\u0016,\fFKI\u0012v";
      d[12] = "\u0006N\u001ceJ\u0017\rX\u0015\\IrUU\u001ca\u0014\t\u0017G\f7.NVFI#L\u0003\t\u0007\u0019\\";
      d[13] = "\u001f^%B\u0006\t\u0014H,{\u000blOH6\u000b\u000f\f\u001d^w\u001dbP\u001c[:\u0016\u0002\u0002\n\u001a,{";
      d[14] = "%[\u001b|x\u0004.M\u0012EqapZ\u0011.,\r.\\\u001d<\u001c[y\u0012\u000f>z\u001e'O\u0013E";
      d[15] = "b\u000bq\u0012\u00132fA/\u0012z:_\u0004*\u000e\u0013`o_\u007f\u0003\u0006]";
      d[16] = "7]'KK\\<K.rA9dF'O\u0015B&T7\u0019/\u0003k\u00143\tIF5I/r";
      d[17] = "-\u0011_)\r<&\u0007V\u0010\u0006Y~\n_-S\"<\u0018O{icqXKk\u000f&/\u0005W\u0010";
      d[18] = "\r\u00102\u000e\u0014\u0018\u0006\u0006;7/}]U,\r\u000f\u001f\u0010\nm]pGQY&L\u0016\u0002\u000f\u0004:7";
      d[19] = ";D\u0016.Kd0R\u001f\u0017r\u0001nE\u001c|\u001fm0C\u0010n/";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = d[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, Mk.class.getClassLoader());
            d[var4] = var5;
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
      Object var5 = d[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = g[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = c(var12, var10, var11);
         if (var13 != null) {
            d[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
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
            var12 = f(801625014854181L, 0L);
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
      Object var5 = d[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = g[var4];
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
            d[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(801625014854181L, 0L);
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
            var23 = f(801625014854181L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'I' && var8 != 196 && var8 != 'o' && var8 != 254) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)d[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'b') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'U') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)d[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'I') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 196) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'o') {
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

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/Mk" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
