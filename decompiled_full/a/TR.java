package a;

import com.mojang.blaze3d.systems.GpuQueryPool;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.OptionalLong;
import java.util.AbstractMap.SimpleImmutableEntry;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

class TR implements AutoCloseable {
   private final GpuQueryPool y;
   private final Qe[] D;
   private int O;
   private boolean s;
   private static final long a = odd.wO(MethodHandles.lookup().lookupClass());
   private static final long b;
   private static final Object[] c = new Object[7];
   private static final String[] d = new String[7];

   TR(GpuQueryPool var1) {
      this.y = var1;
      this.D = new Qe[var1.size() / 2];
   }

   GpuQueryPool z(Object[] var1) {
      return this.y;
   }

   int R(Object[] param1) {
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
      // 0c: getstatic a/TR.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: ldc2_w 8415073623749243481
      // 15: lload 2
      // 16: invokedynamic Þ (JJ)[La/AY; bsm=a/TR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: astore 4
      // 1d: aload 0
      // 1e: getfield a/TR.s Z
      // 21: aload 4
      // 23: ifnonnull 75
      // 26: ifne 67
      // 29: goto 36
      // 2c: ldc2_w 8415159641467680492
      // 2f: lload 2
      // 30: invokedynamic Þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/TR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: athrow
      // 36: aload 0
      // 37: getfield a/TR.O I
      // 3a: aload 4
      // 3c: ifnonnull 7a
      // 3f: goto 4c
      // 42: ldc2_w 8415159641467680492
      // 45: lload 2
      // 46: invokedynamic Þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/TR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b: athrow
      // 4c: bipush 2
      // 4d: iadd
      // 4e: aload 0
      // 4f: getfield a/TR.y Lcom/mojang/blaze3d/systems/GpuQueryPool;
      // 52: invokeinterface com/mojang/blaze3d/systems/GpuQueryPool.size ()I 1
      // 57: if_icmple 76
      // 5a: goto 67
      // 5d: ldc2_w 8415159641467680492
      // 60: lload 2
      // 61: invokedynamic Þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/TR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 66: athrow
      // 67: bipush -1
      // 68: goto 75
      // 6b: ldc2_w 8415159641467680492
      // 6e: lload 2
      // 6f: invokedynamic Þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/TR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 74: athrow
      // 75: ireturn
      // 76: aload 0
      // 77: getfield a/TR.O I
      // 7a: istore 5
      // 7c: aload 0
      // 7d: dup
      // 7e: getfield a/TR.O I
      // 81: bipush 2
      // 82: iadd
      // 83: putfield a/TR.O I
      // 86: iload 5
      // 88: ireturn
      // try (16 -> 21): 22 a/Pl
      // try (20 -> 30): 31 a/Pl
      // try (26 -> 41): 42 a/Pl
      // try (35 -> 47): 48 a/Pl
   }

   void u(Object[] var1) {
      Qe var2 = (Qe)var1[0];
      int var3 = (Integer)var1[1];
      this.D[var3 / 2] = var2;
   }

   void j(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      AY[] var4 = a<"Þ">(7301854450197210052L, var2);

      TR var10000;
      int var10001;
      label22: {
         label21: {
            try {
               var10000 = this;
               var10001 = this.O;
               if (var4 != null) {
                  break label22;
               }

               if (this.O > 0) {
                  break label21;
               }
            } catch (Pl var5) {
               throw a<"Þ">(var5, 7301911783456597873L, var2);
            }

            var10001 = 0;
            break label22;
         }

         var10001 = 1;
      }

      var10000.s = (boolean)var10001;
   }

   boolean p(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      AY[] var4 = a<"Þ">(4064897064863825656L, var2);

      try {
         if (var4 != null) {
            return this.s;
         }

         if (!this.s) {
            return true;
         }
      } catch (Pl var5) {
         throw a<"Þ">(var5, 4064944704847559245L, var2);
      }

      return false;
   }

   boolean a(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 0
      // 003: aaload
      // 004: checkcast a/QH
      // 007: astore 6
      // 009: dup
      // 00a: bipush 2
      // 00b: aaload
      // 00c: checkcast java/lang/Long
      // 00f: invokevirtual java/lang/Long.longValue ()J
      // 012: lstore 4
      // 014: dup
      // 015: bipush 1
      // 016: aaload
      // 017: checkcast java/lang/Double
      // 01a: invokevirtual java/lang/Double.doubleValue ()D
      // 01d: dstore 2
      // 01e: pop
      // 01f: getstatic a/TR.a J
      // 022: lload 4
      // 024: lxor
      // 025: lstore 4
      // 027: lload 4
      // 029: dup2
      // 02a: ldc2_w 77361094687998
      // 02d: lxor
      // 02e: lstore 7
      // 030: pop2
      // 031: ldc2_w 96112948466829252
      // 034: lload 4
      // 036: invokedynamic Þ (JJ)[La/AY; bsm=a/TR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03b: astore 9
      // 03d: aload 0
      // 03e: aload 9
      // 040: ifnonnull 065
      // 043: getfield a/TR.s Z
      // 046: ifne 064
      // 049: goto 057
      // 04c: ldc2_w 96134477735592817
      // 04f: lload 4
      // 051: invokedynamic Þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/TR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 056: athrow
      // 057: bipush 1
      // 058: ireturn
      // 059: ldc2_w 96134477735592817
      // 05c: lload 4
      // 05e: invokedynamic Þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/TR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 063: athrow
      // 064: aload 0
      // 065: getfield a/TR.y Lcom/mojang/blaze3d/systems/GpuQueryPool;
      // 068: bipush 0
      // 069: aload 0
      // 06a: getfield a/TR.O I
      // 06d: invokeinterface com/mojang/blaze3d/systems/GpuQueryPool.getValues (II)[Ljava/util/OptionalLong; 3
      // 072: astore 10
      // 074: aload 10
      // 076: astore 11
      // 078: aload 11
      // 07a: arraylength
      // 07b: istore 12
      // 07d: bipush 0
      // 07e: istore 13
      // 080: iload 13
      // 082: iload 12
      // 084: if_icmpge 0ca
      // 087: aload 11
      // 089: iload 13
      // 08b: aload 9
      // 08d: ifnonnull 0d4
      // 090: aaload
      // 091: astore 14
      // 093: aload 9
      // 095: lload 4
      // 097: lconst_1
      // 098: lcmp
      // 099: iflt 0c7
      // 09c: ifnonnull 0c5
      // 09f: aload 14
      // 0a1: invokevirtual java/util/OptionalLong.isEmpty ()Z
      // 0a4: ifeq 0c2
      // 0a7: goto 0b5
      // 0aa: ldc2_w 96134477735592817
      // 0ad: lload 4
      // 0af: invokedynamic Þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/TR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b4: athrow
      // 0b5: bipush 0
      // 0b6: ireturn
      // 0b7: ldc2_w 96134477735592817
      // 0ba: lload 4
      // 0bc: invokedynamic Þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/TR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c1: athrow
      // 0c2: iinc 13 1
      // 0c5: aload 9
      // 0c7: ifnull 080
      // 0ca: aload 10
      // 0cc: lconst_0
      // 0cd: lload 4
      // 0cf: lcmp
      // 0d0: ifge 089
      // 0d3: bipush 0
      // 0d4: aaload
      // 0d5: invokevirtual java/util/OptionalLong.getAsLong ()J
      // 0d8: lstore 11
      // 0da: bipush 0
      // 0db: istore 13
      // 0dd: iload 13
      // 0df: aload 0
      // 0e0: getfield a/TR.O I
      // 0e3: bipush 2
      // 0e4: idiv
      // 0e5: if_icmpge 17b
      // 0e8: aload 9
      // 0ea: ifnonnull 19c
      // 0ed: aload 0
      // 0ee: getfield a/TR.D [La/Qe;
      // 0f1: iload 13
      // 0f3: aaload
      // 0f4: ifnull 173
      // 0f7: goto 105
      // 0fa: ldc2_w 96134477735592817
      // 0fd: lload 4
      // 0ff: invokedynamic Þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/TR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 104: athrow
      // 105: aload 6
      // 107: aload 0
      // 108: getfield a/TR.D [La/Qe;
      // 10b: iload 13
      // 10d: aaload
      // 10e: aload 10
      // 110: iload 13
      // 112: bipush 2
      // 113: imul
      // 114: aaload
      // 115: lload 11
      // 117: dload 2
      // 118: bipush 3
      // 119: anewarray 4
      // 11c: dup_x2
      // 11d: dup_x2
      // 11e: pop
      // 11f: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 122: bipush 2
      // 123: swap
      // 124: aastore
      // 125: dup_x2
      // 126: dup_x2
      // 127: pop
      // 128: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 12b: bipush 1
      // 12c: swap
      // 12d: aastore
      // 12e: dup_x1
      // 12f: swap
      // 130: bipush 0
      // 131: swap
      // 132: aastore
      // 133: invokestatic a/TR.c ([Ljava/lang/Object;)J
      // 136: aload 10
      // 138: iload 13
      // 13a: bipush 2
      // 13b: imul
      // 13c: bipush 1
      // 13d: iadd
      // 13e: aaload
      // 13f: lload 11
      // 141: dload 2
      // 142: bipush 3
      // 143: anewarray 4
      // 146: dup_x2
      // 147: dup_x2
      // 148: pop
      // 149: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 14c: bipush 2
      // 14d: swap
      // 14e: aastore
      // 14f: dup_x2
      // 150: dup_x2
      // 151: pop
      // 152: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 155: bipush 1
      // 156: swap
      // 157: aastore
      // 158: dup_x1
      // 159: swap
      // 15a: bipush 0
      // 15b: swap
      // 15c: aastore
      // 15d: invokestatic a/TR.c ([Ljava/lang/Object;)J
      // 160: invokeinterface a/QH.O (La/Qe;JJ)V 6
      // 165: goto 173
      // 168: ldc2_w 96134477735592817
      // 16b: lload 4
      // 16d: invokedynamic Þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/TR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 172: athrow
      // 173: iinc 13 1
      // 176: aload 9
      // 178: ifnull 0dd
      // 17b: lconst_0
      // 17c: lload 4
      // 17e: lcmp
      // 17f: ifgt 0e8
      // 182: aload 6
      // 184: invokeinterface a/QH.D ()V 1
      // 189: aload 0
      // 18a: lload 7
      // 18c: bipush 1
      // 18d: anewarray 4
      // 190: dup_x2
      // 191: dup_x2
      // 192: pop
      // 193: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 196: bipush 0
      // 197: swap
      // 198: aastore
      // 199: invokevirtual a/TR.l ([Ljava/lang/Object;)V
      // 19c: bipush 1
      // 19d: ireturn
      // try (33 -> 38): 39 a/Pl
      // try (36 -> 45): 45 a/Pl
      // try (72 -> 81): 82 a/Pl
      // try (78 -> 88): 88 a/Pl
      // try (112 -> 119): 120 a/Pl
      // try (114 -> 190): 191 a/Pl
   }

   private static long c(Object[] var0) {
      long var1 = (Long)var0[1];
      double var3 = (Double)var0[2];
      OptionalLong var5 = (OptionalLong)var0[0];
      return Math.round((var5.getAsLong() - var1) * var3);
   }

   void l(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      Arrays.fill(this.D, 0, this.O / 2, null);
      this.O = (int)b;
      this.s = (boolean)((int)b);
   }

   @Override
   public void close() {
      this.y.close();
   }

   static {
      a();
      long var0 = a ^ 27891176001619L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var4 = -1906278034840567243L;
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
         case 0 -> 55;
         case 1 -> 32;
         case 2 -> 47;
         case 3 -> 15;
         case 4 -> 6;
         case 5 -> 62;
         case 6 -> 45;
         case 7 -> 37;
         case 8 -> 27;
         case 9 -> 26;
         case 10 -> 1;
         case 11 -> 54;
         case 12 -> 52;
         case 13 -> 46;
         case 14 -> 20;
         case 15 -> 0;
         case 16 -> 33;
         case 17 -> 50;
         case 18 -> 61;
         case 19 -> 41;
         case 20 -> 44;
         case 21 -> 25;
         case 22 -> 40;
         case 23 -> 9;
         case 24 -> 21;
         case 25 -> 57;
         case 26 -> 3;
         case 27 -> 53;
         case 28 -> 60;
         case 29 -> 39;
         case 30 -> 59;
         case 31 -> 24;
         case 32 -> 4;
         case 33 -> 58;
         case 34 -> 17;
         case 35 -> 13;
         case 36 -> 49;
         case 37 -> 18;
         case 38 -> 23;
         case 39 -> 29;
         case 40 -> 22;
         case 41 -> 63;
         case 42 -> 36;
         case 43 -> 2;
         case 44 -> 56;
         case 45 -> 34;
         case 46 -> 14;
         case 47 -> 28;
         case 48 -> 10;
         case 49 -> 38;
         case 50 -> 43;
         case 51 -> 42;
         case 52 -> 12;
         case 53 -> 5;
         case 54 -> 11;
         case 55 -> 31;
         case 56 -> 48;
         case 57 -> 7;
         case 58 -> 8;
         case 59 -> 51;
         case 60 -> 19;
         case 61 -> 30;
         case 62 -> 16;
         default -> 35;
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
      c[0] = "PPGa";
      c[1] = "Z3\u0013<Z#:";
      c[2] = "IVk(";
      c[3] = "\r\\\u000e\u0019";
      c[4] = "}\u000b\u0001\u0018xbv\u0004\u0010W\u0019l}\u000f\u0014\r";
      c[5] = "\u0001Y^iR\u0018DYP\u0015?`\u0004\u0001F%\u0015QF\t\u0006um";
      c[6] = "RL35+_[V78M\u0007k\u0012jjv\u0001\u0005\u0010n5$nQN7j\"\u0000SJh8M";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = c[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(d[var4], false, TR.class.getClassLoader());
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
            var12 = b(326309051804559L, 0L);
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
            var23 = b(326309051804559L, 0L);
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
            var23 = b(326309051804559L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 251 && var8 != 'K' && var8 != 'Z' && var8 != 'S') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)c[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 206) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 222) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)c[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 251) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'K') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'Z') {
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
         throw new RuntimeException("a/TR" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
