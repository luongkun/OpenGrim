package a;

import com.mojang.blaze3d.vertex.ByteBufferBuilder;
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

public class ir implements AutoCloseable {
   private final ByteBufferBuilder B;
   private final int X;
   private boolean M;
   private static String f;
   private static final long a = odd.yr(MethodHandles.lookup().lookupClass());
   private static final long b;
   private static final Object[] c = new Object[8];
   private static final String[] d = new String[8];

   ir(ByteBufferBuilder var1, int var2) {
      this.B = var1;
      this.X = var2;
   }

   public ByteBufferBuilder j() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/ir.a J
      // 03: ldc2_w 69832238530897
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 5221712003733083883
      // 0b: lload 1
      // 0c: invokedynamic r (JJ)Ljava/lang/String; bsm=a/ir.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: aload 0
      // 13: aload 3
      // 14: ifnonnull 3e
      // 17: getfield a/ir.M Z
      // 1a: ifeq 3d
      // 1d: goto 2a
      // 20: ldc2_w 5221824680194017779
      // 23: lload 1
      // 24: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/ir.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: athrow
      // 2a: new java/lang/IllegalStateException
      // 2d: dup
      // 2e: aconst_null
      // 2f: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 32: athrow
      // 33: ldc2_w 5221824680194017779
      // 36: lload 1
      // 37: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/ir.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c: athrow
      // 3d: aload 0
      // 3e: getfield a/ir.B Lcom/mojang/blaze3d/vertex/ByteBufferBuilder;
      // 41: areturn
      // try (8 -> 13): 14 java/lang/IllegalStateException
      // try (11 -> 23): 23 java/lang/IllegalStateException
   }

   @Override
   public void close() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/ir.a J
      // 03: ldc2_w 26692338216403
      // 06: lxor
      // 07: lstore 1
      // 08: lload 1
      // 09: dup2
      // 0a: ldc2_w 58640095102812
      // 0d: lxor
      // 0e: lstore 3
      // 0f: pop2
      // 10: ldc2_w -6560310193510106519
      // 13: lload 1
      // 14: invokedynamic r (JJ)Ljava/lang/String; bsm=a/ir.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19: astore 5
      // 1b: aload 0
      // 1c: aload 5
      // 1e: ifnonnull 6a
      // 21: getfield a/ir.M Z
      // 24: ifne 71
      // 27: goto 34
      // 2a: ldc2_w -6560194188770089615
      // 2d: lload 1
      // 2e: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/ir.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33: athrow
      // 34: aload 0
      // 35: getfield a/ir.B Lcom/mojang/blaze3d/vertex/ByteBufferBuilder;
      // 38: aload 0
      // 39: getfield a/ir.X I
      // 3c: lload 3
      // 3d: dup2_x1
      // 3e: pop2
      // 3f: bipush 3
      // 40: anewarray 4
      // 43: dup_x1
      // 44: swap
      // 45: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 48: bipush 2
      // 49: swap
      // 4a: aastore
      // 4b: dup_x2
      // 4c: dup_x2
      // 4d: pop
      // 4e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 51: bipush 1
      // 52: swap
      // 53: aastore
      // 54: dup_x1
      // 55: swap
      // 56: bipush 0
      // 57: swap
      // 58: aastore
      // 59: invokestatic a/s9.w ([Ljava/lang/Object;)V
      // 5c: aload 0
      // 5d: goto 6a
      // 60: ldc2_w -6560194188770089615
      // 63: lload 1
      // 64: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/ir.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 69: athrow
      // 6a: getstatic a/ir.b J
      // 6d: l2i
      // 6e: putfield a/ir.M Z
      // 71: return
      // try (14 -> 19): 20 java/lang/IllegalStateException
      // try (17 -> 53): 54 java/lang/IllegalStateException
   }

   public static void k(String var0) {
      f = var0;
   }

   public static String U() {
      return f;
   }

   static {
      long var5 = a ^ 105109946037684L;
      a();
      if (a<"r">(4364655979499627022L, var5) != null) {
         a<"r">("g4PWSb", 4364703178173135532L, var5);
      }

      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var5 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var2 = 6798178340438852971L;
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
      long var7 = (var4[0] & 255L) << 56
         | (var4[1] & 255L) << 48
         | (var4[2] & 255L) << 40
         | (var4[3] & 255L) << 32
         | (var4[4] & 255L) << 24
         | (var4[5] & 255L) << 16
         | (var4[6] & 255L) << 8
         | var4[7] & 255L;
      byte var10001 = -1;
      b = var7;
   }

   private static IllegalStateException a(IllegalStateException var0) {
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
         case 0 -> 2;
         case 1 -> 15;
         case 2 -> 6;
         case 3 -> 54;
         case 4 -> 52;
         case 5 -> 33;
         case 6 -> 56;
         case 7 -> 47;
         case 8 -> 61;
         case 9 -> 8;
         case 10 -> 5;
         case 11 -> 30;
         case 12 -> 42;
         case 13 -> 23;
         case 14 -> 20;
         case 15 -> 34;
         case 16 -> 22;
         case 17 -> 49;
         case 18 -> 10;
         case 19 -> 57;
         case 20 -> 26;
         case 21 -> 7;
         case 22 -> 12;
         case 23 -> 62;
         case 24 -> 59;
         case 25 -> 0;
         case 26 -> 35;
         case 27 -> 45;
         case 28 -> 28;
         case 29 -> 41;
         case 30 -> 39;
         case 31 -> 40;
         case 32 -> 17;
         case 33 -> 1;
         case 34 -> 14;
         case 35 -> 48;
         case 36 -> 3;
         case 37 -> 38;
         case 38 -> 46;
         case 39 -> 25;
         case 40 -> 9;
         case 41 -> 55;
         case 42 -> 53;
         case 43 -> 44;
         case 44 -> 11;
         case 45 -> 13;
         case 46 -> 16;
         case 47 -> 4;
         case 48 -> 18;
         case 49 -> 19;
         case 50 -> 51;
         case 51 -> 58;
         case 52 -> 50;
         case 53 -> 36;
         case 54 -> 32;
         case 55 -> 31;
         case 56 -> 43;
         case 57 -> 21;
         case 58 -> 27;
         case 59 -> 37;
         case 60 -> 63;
         case 61 -> 60;
         case 62 -> 29;
         default -> 24;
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
      c[0] = "\\\\K\u0001";
      c[1] = "\u0010:\u0006N:\u0005\u001b5\u0017\u0001G\u001d\b2\u001eH";
      c[2] = void.class;
      d[2] = "java/lang/Void";
      c[3] = "\u0012)\u0018NO3\u0019&\t\u0001(3\u0014-\tN\r\f\f)\u001aJ$'\u001b-\u001e[\b0\u0016";
      c[4] = "I\u001c\ff^\u0014B\u0013\u001d)?\u001aI\u0018\u0019s";
      c[5] = "\u0007s.\u0019fT\u001cl&}Wj\u001a)?\u001b1\n\n{0}";
      c[6] = "\u001b~\n#\u001b\u0004\u0000a\u0002G\u0014:\u0006$\u001b!LZ\u0016v\u0014GND\u0006{\u0015)\u001eZ\u0006xi";
      c[7] = "9z+0\u0002^\"e#T\u0007`d$*jS\u0001,(x5nZbzvi\u000f\u0012n()T";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = c[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(d[var4], false, ir.class.getClassLoader());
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
            var12 = b(315090698866599L, 0L);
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
            var23 = b(315090698866599L, 0L);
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
            var23 = b(315090698866599L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 255 && var8 != 'c' && var8 != 253 && var8 != 'K') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)c[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'y') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'r') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)c[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 255) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'c') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 253) {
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
         throw new RuntimeException("a/ir" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
