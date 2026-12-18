package a;

import com.mojang.blaze3d.ProjectionType;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.systems.RenderSystem;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.AbstractMap.SimpleImmutableEntry;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.joml.Matrix4f;
import org.lwjgl.system.MemoryStack;

public class CF {
   private static GpuBuffer N;
   private static GpuBufferSlice o;
   private static final long a = odd.Pp(MethodHandles.lookup().lookupClass());
   private static final String b;
   private static final long c;
   private static final Object[] d = new Object[7];
   private static final String[] e = new String[7];

   private static void W(Object[] param0) {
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
      // 14: istore 2
      // 15: dup
      // 16: bipush 2
      // 17: aaload
      // 18: checkcast java/lang/Integer
      // 1b: invokevirtual java/lang/Integer.intValue ()I
      // 1e: istore 3
      // 1f: pop
      // 20: iload 1
      // 21: i2l
      // 22: bipush 48
      // 24: lshl
      // 25: iload 2
      // 26: i2l
      // 27: bipush 32
      // 29: lshl
      // 2a: bipush 16
      // 2c: lushr
      // 2d: lor
      // 2e: iload 3
      // 2f: i2l
      // 30: bipush 48
      // 32: lshl
      // 33: bipush 48
      // 35: lushr
      // 36: lor
      // 37: getstatic a/CF.a J
      // 3a: lxor
      // 3b: lstore 4
      // 3d: lload 4
      // 3f: dup2
      // 40: ldc2_w 105396755552025
      // 43: lxor
      // 44: lstore 6
      // 46: pop2
      // 47: ldc2_w -8207791159423894756
      // 4a: lload 4
      // 4c: invokedynamic æ (JJ)[Ljava/lang/String; bsm=a/CF.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51: astore 8
      // 53: getstatic a/CF.N Lcom/mojang/blaze3d/buffers/GpuBuffer;
      // 56: aload 8
      // 58: ifnonnull 95
      // 5b: ifnonnull a0
      // 5e: goto 6c
      // 61: ldc2_w -8207585634575850897
      // 64: lload 4
      // 66: invokedynamic æ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/CF.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6b: athrow
      // 6c: invokestatic com/mojang/blaze3d/systems/RenderSystem.getDevice ()Lcom/mojang/blaze3d/systems/GpuDevice;
      // 6f: lload 6
      // 71: invokedynamic get (J)Ljava/util/function/Supplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, a/CF.lambda$ensureBuffer$0 (J)Ljava/lang/String;, ()Ljava/lang/String; ]
      // 76: getstatic a/CF.c J
      // 79: l2i
      // 7a: getstatic com/mojang/blaze3d/systems/RenderSystem.PROJECTION_MATRIX_UBO_SIZE I
      // 7d: i2l
      // 7e: invokevirtual com/mojang/blaze3d/systems/GpuDevice.createBuffer (Ljava/util/function/Supplier;IJ)Lcom/mojang/blaze3d/buffers/GpuBuffer;
      // 81: putstatic a/CF.N Lcom/mojang/blaze3d/buffers/GpuBuffer;
      // 84: getstatic a/CF.N Lcom/mojang/blaze3d/buffers/GpuBuffer;
      // 87: goto 95
      // 8a: ldc2_w -8207585634575850897
      // 8d: lload 4
      // 8f: invokedynamic æ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/CF.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 94: athrow
      // 95: lconst_0
      // 96: getstatic com/mojang/blaze3d/systems/RenderSystem.PROJECTION_MATRIX_UBO_SIZE I
      // 99: i2l
      // 9a: invokevirtual com/mojang/blaze3d/buffers/GpuBuffer.slice (JJ)Lcom/mojang/blaze3d/buffers/GpuBufferSlice;
      // 9d: putstatic a/CF.o Lcom/mojang/blaze3d/buffers/GpuBufferSlice;
      // a0: return
      // try (51 -> 55): 56 a/Pl
      // try (54 -> 70): 71 a/Pl
   }

   private static void O(Object[] var0) {
      long var3 = (Long)var0[0];
      var3 = a ^ var3;
      long var10001 = var3 ^ 20510964568596L;
      int var5 = (int)((var3 ^ 20510964568596L) >>> 48);
      int var6 = (int)((var3 ^ 20510964568596L) << 16 >>> 32);
      int var7 = (int)(var10001 << 48 >>> 48);
      String[] var10000 = a<"æ">(-454804006002684748L, var3);
      char var16 = (char)var5;
      Object[] var10005 = new Object[]{null, null, Integer.valueOf((char)var7)};
      var10005[1] = var6;
      var10005[0] = Integer.valueOf(var16);
      W(var10005);
      String[] var8 = var10000;
      MemoryStack var9 = MemoryStack.stackPush();

      try {
         ByteBuffer var10 = Std140Builder.onStack(var9, RenderSystem.PROJECTION_MATRIX_UBO_SIZE).putMat4f((Matrix4f)var0[1]).get();
         if (var8 != null) {
            return;
         }

         RenderSystem.getDevice().createCommandEncoder().writeToBuffer(N.slice(), var10);
         if (var3 < 0L) {
            return;
         }
      } catch (Throwable var14) {
         try {
            if (var8 != null || var9 == null) {
               throw var14;
            }
         } catch (Throwable var13) {
            throw a<"æ">(var13, -454605048018987577L, var3);
         }

         try {
            var9.close();
         } catch (Throwable var12) {
            var14.addSuppressed(var12);
         }

         throw var14;
      }

      if (var9 != null) {
         var9.close();
      }

      RenderSystem.setProjectionMatrix(o, (ProjectionType)var0[2]);
   }

   public static void K() {
      L(1.0);
   }

   public static void L(double var0) {
      long var2 = a ^ 111679094169025L;
      long var4 = var2 ^ 47494500672624L;
      Matrix4f var6 = new Matrix4f()
         .setOrtho(0.0F, (float)(V3.p.getWindow().getWidth() / var0), (float)(V3.p.getWindow().getHeight() / var0), 0.0F, 1000.0F, 21000.0F);
      ProjectionType var10002 = ProjectionType.ORTHOGRAPHIC;
      O(new Object[]{var4, var6, var10002});
      G6.c(var0);
   }

   public static void n() {
      long var0 = a ^ 11901944791504L;
      long var2 = var0 ^ 75262311725153L;
      Matrix4f var4 = new Matrix4f()
         .setOrtho(
            0.0F,
            V3.p.getWindow().getWidth() / V3.p.getWindow().getGuiScale(),
            V3.p.getWindow().getHeight() / V3.p.getWindow().getGuiScale(),
            0.0F,
            1000.0F,
            21000.0F
         );
      ProjectionType var10002 = ProjectionType.ORTHOGRAPHIC;
      O(new Object[]{var2, var4, var10002});
      G6.u();
   }

   public static void P(Runnable var0) {
      RenderSystem.backupProjectionMatrix();

      try {
         K();
         var0.run();
      } finally {
         try {
            n();
         } finally {
            RenderSystem.restoreProjectionMatrix();
         }
      }
   }

   static {
      a();
      long var5 = a ^ 10925969604654L;
      Cipher var7;
      Cipher var10000 = var7 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var8 = 1; var8 < 8; var8++) {
         var10003[var8] = (byte)(var5 << var8 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var9 = var7.doFinal("Z½øè+Ëàól\u0093I_¹?Q¯".getBytes("ISO-8859-1"));
      String var12 = a(var9).intern();
      byte var10001 = -1;
      b = var12;
      Cipher var0;
      var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var5 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var2 = -6651713841867872870L;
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
      c = var14;
   }

   private static Throwable a(Throwable var0) {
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
      if (e[var4] != null) {
         return var4;
      }

      Object var5 = d[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 53;
         case 1 -> 31;
         case 2 -> 8;
         case 3 -> 48;
         case 4 -> 14;
         case 5 -> 33;
         case 6 -> 10;
         case 7 -> 36;
         case 8 -> 11;
         case 9 -> 50;
         case 10 -> 61;
         case 11 -> 62;
         case 12 -> 5;
         case 13 -> 30;
         case 14 -> 18;
         case 15 -> 21;
         case 16 -> 40;
         case 17 -> 2;
         case 18 -> 15;
         case 19 -> 22;
         case 20 -> 49;
         case 21 -> 59;
         case 22 -> 0;
         case 23 -> 3;
         case 24 -> 56;
         case 25 -> 4;
         case 26 -> 19;
         case 27 -> 9;
         case 28 -> 51;
         case 29 -> 34;
         case 30 -> 43;
         case 31 -> 1;
         case 32 -> 41;
         case 33 -> 58;
         case 34 -> 16;
         case 35 -> 23;
         case 36 -> 54;
         case 37 -> 63;
         case 38 -> 57;
         case 39 -> 29;
         case 40 -> 45;
         case 41 -> 26;
         case 42 -> 47;
         case 43 -> 35;
         case 44 -> 38;
         case 45 -> 55;
         case 46 -> 39;
         case 47 -> 17;
         case 48 -> 44;
         case 49 -> 32;
         case 50 -> 27;
         case 51 -> 28;
         case 52 -> 24;
         case 53 -> 46;
         case 54 -> 60;
         case 55 -> 7;
         case 56 -> 37;
         case 57 -> 13;
         case 58 -> 6;
         case 59 -> 12;
         case 60 -> 42;
         case 61 -> 25;
         case 62 -> 20;
         default -> 52;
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
      d[0] = "*w\u001c\u0014";
      d[1] = "Z\u0015P\u0006\nq/5[\t\u001b>R-H\u000e\u0012w:";
      d[2] = "\u007f\u0016\u0018}";
      d[3] = "`J\u000fv`1kE\u001e9\u001a5xD\u000ev,1o";
      d[4] = "\u0000b\u007f\u0003; \u000bmnLZ.\u0000fj\u0016";
      d[5] = "R0hQ^<Se{hwR\u0015=~YHk\u000f5`h";
      d[6] = ",!1E\u000bn~4q_6=\u0015\u007ffIZ&r=r\u001d\rT//fOD3m;2\u00186";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = d[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(e[var4], false, CF.class.getClassLoader());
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
            var12 = b(294191070088916L, 0L);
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
            var23 = b(294191070088916L, 0L);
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
            var23 = b(294191070088916L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 162 && var8 != 'N' && var8 != 252 && var8 != 214) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)d[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'Z') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 230) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)d[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 162) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'N') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 252) {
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
         throw new RuntimeException("a/CF" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
