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
import java.util.function.IntSupplier;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public abstract class og implements a_ {
   private static final vQ P;
   private final WN u;
   private final IntSupplier A;
   private final aZ r;
   private final ZE t;
   private final Le k;
   private static final long a = odd.ed(MethodHandles.lookup().lookupClass());
   private static final Object[] f = new Object[13];
   private static final String[] g = new String[13];

   protected og(WN param1, IntSupplier param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/og.a J
      // 03: ldc2_w 88660934890234
      // 06: lxor
      // 07: lstore 3
      // 08: aload 0
      // 09: invokespecial java/lang/Object.<init> ()V
      // 0c: aload 0
      // 0d: invokestatic a/aZ.I ()La/aZ;
      // 10: putfield a/og.r La/aZ;
      // 13: aload 0
      // 14: new a/ZE
      // 17: dup
      // 18: invokespecial a/ZE.<init> ()V
      // 1b: putfield a/og.t La/ZE;
      // 1e: aload 0
      // 1f: aload 0
      // 20: getfield a/og.t La/ZE;
      // 23: fconst_0
      // 24: invokevirtual a/ZE.s (F)La/Le;
      // 27: putfield a/og.k La/Le;
      // 2a: aload 0
      // 2b: aload 1
      // 2c: putfield a/og.u La/WN;
      // 2f: ldc2_w -1568454484686496141
      // 32: lload 3
      // 33: invokedynamic d (JJ)I bsm=a/og.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38: aload 0
      // 39: aload 2
      // 3a: putfield a/og.A Ljava/util/function/IntSupplier;
      // 3d: istore 5
      // 3f: iload 5
      // 41: ifeq 75
      // 44: ldc2_w -1568529641105003502
      // 47: lload 3
      // 48: invokedynamic d (JJ)Z bsm=a/og.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d: ifeq 6b
      // 50: goto 5d
      // 53: ldc2_w -1568833061956215312
      // 56: lload 3
      // 57: invokedynamic d (Ljava/lang/Object;JJ)La/Pl; bsm=a/og.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c: athrow
      // 5d: bipush 0
      // 5e: goto 6c
      // 61: ldc2_w -1568833061956215312
      // 64: lload 3
      // 65: invokedynamic d (Ljava/lang/Object;JJ)La/Pl; bsm=a/og.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6a: athrow
      // 6b: bipush 1
      // 6c: ldc2_w -1568387656234136336
      // 6f: lload 3
      // 70: invokedynamic d (ZJJ)V bsm=a/og.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 75: return
      // try (30 -> 36): 37 a/Pl
      // try (32 -> 43): 43 a/Pl
   }

   @Override
   public final WN z() {
      return this.u;
   }

   @Override
   public final boolean Z() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/og.a J
      // 03: ldc2_w 9625284198121
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 5055539720927720032
      // 0b: lload 1
      // 0c: invokedynamic d (JJ)I bsm=a/og.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 3
      // 12: aload 0
      // 13: iload 3
      // 14: ifne 45
      // 17: getfield a/og.r La/aZ;
      // 1a: aload 0
      // 1b: getfield a/og.A Ljava/util/function/IntSupplier;
      // 1e: invokeinterface java/util/function/IntSupplier.getAsInt ()I 1
      // 23: i2l
      // 24: invokevirtual a/aZ.C (J)Z
      // 27: ifeq 8d
      // 2a: goto 37
      // 2d: ldc2_w 5055636685523825123
      // 30: lload 1
      // 31: invokedynamic d (Ljava/lang/Object;JJ)La/Pl; bsm=a/og.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36: athrow
      // 37: aload 0
      // 38: goto 45
      // 3b: ldc2_w 5055636685523825123
      // 3e: lload 1
      // 3f: invokedynamic d (Ljava/lang/Object;JJ)La/Pl; bsm=a/og.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44: athrow
      // 45: getfield a/og.k La/Le;
      // 48: iload 3
      // 49: ifne 70
      // 4c: invokevirtual a/Le.K ()Z
      // 4f: ifne 8d
      // 52: goto 5f
      // 55: ldc2_w 5055636685523825123
      // 58: lload 1
      // 59: invokedynamic d (Ljava/lang/Object;JJ)La/Pl; bsm=a/og.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e: athrow
      // 5f: aload 0
      // 60: getfield a/og.k La/Le;
      // 63: goto 70
      // 66: ldc2_w 5055636685523825123
      // 69: lload 1
      // 6a: invokedynamic d (Ljava/lang/Object;JJ)La/Pl; bsm=a/og.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6f: athrow
      // 70: invokevirtual a/Le.D ()F
      // 73: fconst_0
      // 74: fcmpg
      // 75: iload 3
      // 76: ifne 8a
      // 79: ifgt 8d
      // 7c: goto 89
      // 7f: ldc2_w 5055636685523825123
      // 82: lload 1
      // 83: invokedynamic d (Ljava/lang/Object;JJ)La/Pl; bsm=a/og.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 88: athrow
      // 89: bipush 1
      // 8a: goto 8e
      // 8d: bipush 0
      // 8e: ireturn
      // try (8 -> 18): 19 a/Pl
      // try (11 -> 24): 25 a/Pl
      // try (29 -> 34): 35 a/Pl
      // try (32 -> 41): 42 a/Pl
      // try (46 -> 52): 53 a/Pl
   }

   @Override
   public final void U() {
      Le var10000;
      float var10001;
      label16: {
         try {
            var10000 = this.k;
            if (this.r.C(this.A.getAsInt())) {
               var10001 = 0.0F;
               break label16;
            }
         } catch (Pl var1) {
            throw b(var1);
         }

         var10001 = 1.0F;
      }

      var10000.s(var10001, P);
      this.O();
   }

   @Override
   public final void T(CN4 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/og.a J
      // 03: ldc2_w 19692997822388
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -4650693766267493323
      // 0b: lload 2
      // 0c: invokedynamic d (JJ)I bsm=a/og.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 4
      // 13: aload 0
      // 14: iload 4
      // 16: ifeq 74
      // 19: invokevirtual a/og.U ()V
      // 1c: aload 0
      // 1d: getfield a/og.k La/Le;
      // 20: invokevirtual a/Le.D ()F
      // 23: fconst_0
      // 24: fcmpg
      // 25: ifgt 73
      // 28: goto 35
      // 2b: ldc2_w -4651053002548688706
      // 2e: lload 2
      // 2f: invokedynamic d (Ljava/lang/Object;JJ)La/Pl; bsm=a/og.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34: athrow
      // 35: aload 0
      // 36: iload 4
      // 38: ifeq 74
      // 3b: goto 48
      // 3e: ldc2_w -4651053002548688706
      // 41: lload 2
      // 42: invokedynamic d (Ljava/lang/Object;JJ)La/Pl; bsm=a/og.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47: athrow
      // 48: getfield a/og.r La/aZ;
      // 4b: aload 0
      // 4c: getfield a/og.A Ljava/util/function/IntSupplier;
      // 4f: invokeinterface java/util/function/IntSupplier.getAsInt ()I 1
      // 54: i2l
      // 55: invokevirtual a/aZ.C (J)Z
      // 58: ifeq 73
      // 5b: goto 68
      // 5e: ldc2_w -4651053002548688706
      // 61: lload 2
      // 62: invokedynamic d (Ljava/lang/Object;JJ)La/Pl; bsm=a/og.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 67: athrow
      // 68: return
      // 69: ldc2_w -4651053002548688706
      // 6c: lload 2
      // 6d: invokedynamic d (Ljava/lang/Object;JJ)La/Pl; bsm=a/og.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 72: athrow
      // 73: aload 0
      // 74: aload 1
      // 75: new a/LU
      // 78: dup
      // 79: aload 1
      // 7a: aload 0
      // 7b: getfield a/og.k La/Le;
      // 7e: invokevirtual a/Le.D ()F
      // 81: invokespecial a/LU.<init> (La/CN4;F)V
      // 84: invokevirtual a/og.s (La/CN4;La/LU;)V
      // 87: return
      // try (8 -> 18): 19 a/Pl
      // try (11 -> 26): 27 a/Pl
      // try (23 -> 38): 39 a/Pl
      // try (31 -> 44): 44 a/Pl
   }

   protected void O() {
   }

   protected abstract void s(CN4 var1, LU var2);

   static {
      long var7 = a ^ 47799804936615L;
      a();
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var7 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var7 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var4 = -3530474795003971604L;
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
      long var9 = (var6[0] & 255L) << 56
         | (var6[1] & 255L) << 48
         | (var6[2] & 255L) << 40
         | (var6[3] & 255L) << 32
         | (var6[4] & 255L) << 24
         | (var6[5] & 255L) << 16
         | (var6[6] & 255L) << 8
         | var6[7] & 255L;
      byte var10001 = -1;
      long var0 = var9;
      P = vQ.Q(var0, Lx.w);
   }

   private static Pl b(Pl var0) {
      return var0;
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (g[var4] != null) {
         return var4;
      }

      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 19;
         case 1 -> 16;
         case 2 -> 34;
         case 3 -> 29;
         case 4 -> 17;
         case 5 -> 18;
         case 6 -> 25;
         case 7 -> 41;
         case 8 -> 21;
         case 9 -> 53;
         case 10 -> 49;
         case 11 -> 15;
         case 12 -> 36;
         case 13 -> 46;
         case 14 -> 11;
         case 15 -> 26;
         case 16 -> 1;
         case 17 -> 2;
         case 18 -> 20;
         case 19 -> 52;
         case 20 -> 35;
         case 21 -> 7;
         case 22 -> 57;
         case 23 -> 50;
         case 24 -> 55;
         case 25 -> 24;
         case 26 -> 45;
         case 27 -> 4;
         case 28 -> 37;
         case 29 -> 31;
         case 30 -> 58;
         case 31 -> 40;
         case 32 -> 61;
         case 33 -> 60;
         case 34 -> 5;
         case 35 -> 56;
         case 36 -> 8;
         case 37 -> 13;
         case 38 -> 22;
         case 39 -> 44;
         case 40 -> 3;
         case 41 -> 30;
         case 42 -> 12;
         case 43 -> 6;
         case 44 -> 59;
         case 45 -> 54;
         case 46 -> 63;
         case 47 -> 0;
         case 48 -> 23;
         case 49 -> 48;
         case 50 -> 62;
         case 51 -> 9;
         case 52 -> 43;
         case 53 -> 38;
         case 54 -> 39;
         case 55 -> 10;
         case 56 -> 28;
         case 57 -> 14;
         case 58 -> 32;
         case 59 -> 33;
         case 60 -> 47;
         case 61 -> 27;
         case 62 -> 42;
         default -> 51;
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
      f[0] = "\u0018'[\u007f";
      f[1] = int.class;
      g[1] = "java/lang/Integer";
      f[2] = "~kj7";
      f[3] = "$\b\u0000`";
      f[4] = "\u0004/\u0016\u0003";
      f[5] = boolean.class;
      g[5] = "java/lang/Boolean";
      f[6] = void.class;
      g[6] = "java/lang/Void";
      f[7] = "tor\"{S\u007f`cm\u001a]tkg7";
      f[8] = "\u0004NF\u0001X~\u0004\bIZ`F?OXH\u00023\u000eE\u0001V\u001c\u000f";
      f[9] = "DV\u000e%ER\u0004I\\Ly6A\u001d\u00036YZ\u001cNY<:";
      f[10] = "w<}\u0017\"wwzrL\u001a~L=c^x:}7:@f\u0006pcy\u0017!=<z<O\u001a";
      f[11] = "\u0017ccwB{W|1\u001el\u001f\u0012(nd^sO{4n=";
      f[12] = "\u0016huvRuDd862v/ 3~V%\u0016t.\"\t\u001c\u0015cr\"\u000b%A~.}2";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, og.class.getClassLoader());
            f[var4] = var5;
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
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = g[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            f[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  f[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(494412265600598L, 0L);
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
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = g[var4];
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
            f[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(494412265600598L, 0L);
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
                  f[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(494412265600598L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 163 && var8 != 254 && var8 != 250 && var8 != 241) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 238) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'd') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 163) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 254) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 250) {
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
         throw new RuntimeException("a/og" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
