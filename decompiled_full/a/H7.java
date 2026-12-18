package a;

import com.mojang.blaze3d.buffers.GpuBufferSlice;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.AbstractMap.SimpleImmutableEntry;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.client.renderer.DynamicUniformStorage;
import org.jspecify.annotations.Nullable;

class H7 {
   private final LY z;
   private final DynamicUniformStorage<Gv> e;
   private final Gv g;
   private final Gv X;
   private Gv/* @Nullable */ y;
   private static final long a = odd.mt(MethodHandles.lookup().lookupClass());
   private static final long b;
   private static final Object[] c = new Object[17];
   private static final String[] d = new String[17];

   H7(String param1, yo param2, long param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/H7.a J
      // 03: lload 3
      // 04: lxor
      // 05: lstore 3
      // 06: ldc2_w 6492418886553195867
      // 09: lload 3
      // 0a: invokedynamic A (JJ)Z bsm=a/H7.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f: aload 0
      // 10: invokespecial java/lang/Object.<init> ()V
      // 13: aload 0
      // 14: new a/Gv
      // 17: dup
      // 18: aload 0
      // 19: invokespecial a/Gv.<init> (La/H7;)V
      // 1c: putfield a/H7.g La/Gv;
      // 1f: aload 0
      // 20: new a/Gv
      // 23: dup
      // 24: aload 0
      // 25: invokespecial a/Gv.<init> (La/H7;)V
      // 28: putfield a/H7.X La/Gv;
      // 2b: aload 0
      // 2c: aload 2
      // 2d: ldc2_w 6492241072277469376
      // 30: lload 3
      // 31: invokedynamic þ (Ljava/lang/Object;JJ)La/LY; bsm=a/H7.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36: putfield a/H7.z La/LY;
      // 39: istore 5
      // 3b: aload 0
      // 3c: new net/minecraft/client/renderer/DynamicUniformStorage
      // 3f: dup
      // 40: aload 1
      // 41: aload 2
      // 42: ldc2_w 6492499445016631049
      // 45: lload 3
      // 46: invokedynamic þ (Ljava/lang/Object;JJ)I bsm=a/H7.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b: getstatic a/H7.b J
      // 4e: l2i
      // 4f: invokespecial net/minecraft/client/renderer/DynamicUniformStorage.<init> (Ljava/lang/String;II)V
      // 52: putfield a/H7.e Lnet/minecraft/client/renderer/DynamicUniformStorage;
      // 55: ldc2_w 6492197310571672358
      // 58: lload 3
      // 59: invokedynamic A (JJ)Z bsm=a/H7.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e: ifne 8b
      // 61: iload 5
      // 63: ifeq 81
      // 66: goto 73
      // 69: ldc2_w 6492122145182876618
      // 6c: lload 3
      // 6d: invokedynamic A (Ljava/lang/Object;JJ)La/Pl; bsm=a/H7.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 72: athrow
      // 73: bipush 0
      // 74: goto 82
      // 77: ldc2_w 6492122145182876618
      // 7a: lload 3
      // 7b: invokedynamic A (Ljava/lang/Object;JJ)La/Pl; bsm=a/H7.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 80: athrow
      // 81: bipush 1
      // 82: ldc2_w 6492304072313064846
      // 85: lload 3
      // 86: invokedynamic A (ZJJ)V bsm=a/H7.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8b: return
      // try (28 -> 46): 47 a/Pl
      // try (44 -> 53): 53 a/Pl
   }

   void b(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      a<"þ">(this.z, 42261261280421497L, var2);
   }

   GpuBufferSlice U(Object[] param1) {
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
      // 0c: getstatic a/H7.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: ldc2_w -8922864753521030295
      // 15: lload 2
      // 16: invokedynamic A (JJ)Z bsm=a/H7.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: istore 4
      // 1d: aload 0
      // 1e: iload 4
      // 20: ifeq 4c
      // 23: getfield a/H7.y La/Gv;
      // 26: aload 0
      // 27: getfield a/H7.g La/Gv;
      // 2a: if_acmpne 4b
      // 2d: goto 3a
      // 30: ldc2_w -8923161460530586120
      // 33: lload 2
      // 34: invokedynamic A (Ljava/lang/Object;JJ)La/Pl; bsm=a/H7.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39: athrow
      // 3a: aload 0
      // 3b: getfield a/H7.X La/Gv;
      // 3e: goto 4f
      // 41: ldc2_w -8923161460530586120
      // 44: lload 2
      // 45: invokedynamic A (Ljava/lang/Object;JJ)La/Pl; bsm=a/H7.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a: athrow
      // 4b: aload 0
      // 4c: getfield a/H7.g La/Gv;
      // 4f: astore 5
      // 51: aload 0
      // 52: getfield a/H7.e Lnet/minecraft/client/renderer/DynamicUniformStorage;
      // 55: aload 5
      // 57: invokevirtual net/minecraft/client/renderer/DynamicUniformStorage.writeUniform (Lnet/minecraft/client/renderer/DynamicUniformStorage$DynamicUniform;)Lcom/mojang/blaze3d/buffers/GpuBufferSlice;
      // 5a: astore 6
      // 5c: aload 0
      // 5d: aload 5
      // 5f: putfield a/H7.y La/Gv;
      // 62: aload 6
      // 64: areturn
      // try (16 -> 23): 24 a/Pl
      // try (19 -> 31): 31 a/Pl
   }

   void Y(Object[] var1) {
      this.e.endFrame();
   }

   void f(Object[] var1) {
      this.e.close();
   }

   static {
      a();
      long var0 = a ^ 17824256547707L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var4 = 5596817750935749259L;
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
         case 0 -> 36;
         case 1 -> 55;
         case 2 -> 54;
         case 3 -> 37;
         case 4 -> 61;
         case 5 -> 47;
         case 6 -> 12;
         case 7 -> 34;
         case 8 -> 19;
         case 9 -> 20;
         case 10 -> 7;
         case 11 -> 29;
         case 12 -> 42;
         case 13 -> 62;
         case 14 -> 25;
         case 15 -> 16;
         case 16 -> 39;
         case 17 -> 32;
         case 18 -> 26;
         case 19 -> 56;
         case 20 -> 17;
         case 21 -> 50;
         case 22 -> 31;
         case 23 -> 59;
         case 24 -> 18;
         case 25 -> 11;
         case 26 -> 38;
         case 27 -> 63;
         case 28 -> 23;
         case 29 -> 44;
         case 30 -> 51;
         case 31 -> 24;
         case 32 -> 52;
         case 33 -> 4;
         case 34 -> 60;
         case 35 -> 49;
         case 36 -> 48;
         case 37 -> 57;
         case 38 -> 10;
         case 39 -> 3;
         case 40 -> 22;
         case 41 -> 35;
         case 42 -> 6;
         case 43 -> 13;
         case 44 -> 41;
         case 45 -> 30;
         case 46 -> 1;
         case 47 -> 15;
         case 48 -> 33;
         case 49 -> 0;
         case 50 -> 5;
         case 51 -> 9;
         case 52 -> 43;
         case 53 -> 2;
         case 54 -> 27;
         case 55 -> 40;
         case 56 -> 58;
         case 57 -> 21;
         case 58 -> 46;
         case 59 -> 14;
         case 60 -> 53;
         case 61 -> 28;
         case 62 -> 45;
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

      d[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      c[0] = ",\u001f\u0006_";
      c[1] = boolean.class;
      d[1] = "java/lang/Boolean";
      c[2] = "m\bV8";
      c[3] = "Li_5";
      c[4] = "i]\u0013J";
      c[5] = void.class;
      d[5] = "java/lang/Void";
      c[6] = "\"\u0014q(";
      c[7] = "\u0015\u0006K_";
      c[8] = int.class;
      d[8] = "java/lang/Integer";
      c[9] = "D\t\u00135hwO\u0006\u0002z\tyD\r\u0006 ";
      c[10] = "c[\bW>\u0004=WSR@s_\u000e_\u0017~\u0007&^\u000b\u00159:";
      c[11] = "eS\u0012lT!%M\u000509/\\\n\u0015+\b?<P\u0015>RFfI\u0012d@&<I\u0007>9";
      c[12] = "G{QW*k\u00039_&o\fE{U\u0018*u\u0015/W_\u00177\u001b JCit\f,J&";
      c[13] = "|7R#\u0001$qj\u0003%; A4\u0013`@&q?\u001c,P@";
      c[14] = "?H:^[\u000e2\u0015kXa-\u0002L{\u001f\u0001\u0013<\u001ec\t\\j";
      c[15] = "!W1E+.e\u0015?4WI#W5\n+0s\u00037M\u0016";
      c[16] = "P\u0006\u0018d~\u0016[\tTt\u0018AjL\u0002y|C\u0014\u000f\u0015u|&";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = c[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(d[var4], false, H7.class.getClassLoader());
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
            var12 = b(698231541595342L, 0L);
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
            var23 = b(698231541595342L, 0L);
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
            var23 = b(698231541595342L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != '$' && var8 != 't' && var8 != 'V' && var8 != 206) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)c[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 254) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'A') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)c[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == '$') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 't') {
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
         throw new RuntimeException("a/H7" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
