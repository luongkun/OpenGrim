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

public class vb {
   private final Le e;
   private boolean F;
   private static final long a = odd.uN(MethodHandles.lookup().lookupClass());
   private static final long b;
   private static final Object[] c = new Object[15];
   private static final String[] d = new String[15];

   public vb(Le var1) {
      this.e = Objects.requireNonNull(var1, null);
   }

   public float D(float param1, t param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/vb.a J
      // 03: ldc2_w 41803329991150
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w -7346713957002958750
      // 0b: lload 3
      // 0c: invokedynamic ñ (JJ)Z bsm=a/vb.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 5
      // 13: aload 0
      // 14: iload 5
      // 16: ifeq 5b
      // 19: getfield a/vb.F Z
      // 1c: ifeq 4d
      // 1f: goto 2c
      // 22: ldc2_w -7346588895809904253
      // 25: lload 3
      // 26: invokedynamic ñ (Ljava/lang/Object;JJ)La/Pl; bsm=a/vb.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b: athrow
      // 2c: aload 0
      // 2d: getfield a/vb.e La/Le;
      // 30: fload 1
      // 31: aload 2
      // 32: ldc2_w -7346556707920753957
      // 35: lload 3
      // 36: invokedynamic ê (Ljava/lang/Object;FLjava/lang/Object;JJ)V bsm=a/vb.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b: iload 5
      // 3d: ifne 65
      // 40: goto 4d
      // 43: ldc2_w -7346588895809904253
      // 46: lload 3
      // 47: invokedynamic ñ (Ljava/lang/Object;JJ)La/Pl; bsm=a/vb.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c: athrow
      // 4d: aload 0
      // 4e: goto 5b
      // 51: ldc2_w -7346588895809904253
      // 54: lload 3
      // 55: invokedynamic ñ (Ljava/lang/Object;JJ)La/Pl; bsm=a/vb.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a: athrow
      // 5b: fload 1
      // 5c: ldc2_w -7346849132623911150
      // 5f: lload 3
      // 60: invokedynamic ê (Ljava/lang/Object;FJJ)V bsm=a/vb.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 65: aload 0
      // 66: getfield a/vb.e La/Le;
      // 69: ldc2_w -7346965865755676249
      // 6c: lload 3
      // 6d: invokedynamic ê (Ljava/lang/Object;JJ)F bsm=a/vb.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 72: freturn
      // try (8 -> 13): 14 a/Pl
      // try (11 -> 27): 28 a/Pl
      // try (18 -> 33): 34 a/Pl
   }

   public void p(float var1) {
      long var2 = a ^ 106544738546157L;
      a<"ê">(this.e, var1, -2735888489789602493L, var2);
      this.F = (boolean)((int)b);
   }

   public float D() {
      long var1 = a ^ 22132543463063L;
      return a<"ê">(this.e, -760150264434909474L, var1);
   }

   public void O() {
      long var1 = a ^ 81273787534368L;
      a<"ê">(this.e, -6357835595493710689L, var1);
   }

   static {
      a();
      long var0 = a ^ 5570519310768L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var4 = -2917580945349673858L;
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
         case 0 -> 35;
         case 1 -> 3;
         case 2 -> 63;
         case 3 -> 45;
         case 4 -> 24;
         case 5 -> 48;
         case 6 -> 47;
         case 7 -> 28;
         case 8 -> 54;
         case 9 -> 49;
         case 10 -> 51;
         case 11 -> 42;
         case 12 -> 10;
         case 13 -> 21;
         case 14 -> 59;
         case 15 -> 13;
         case 16 -> 56;
         case 17 -> 53;
         case 18 -> 40;
         case 19 -> 1;
         case 20 -> 18;
         case 21 -> 2;
         case 22 -> 15;
         case 23 -> 58;
         case 24 -> 8;
         case 25 -> 25;
         case 26 -> 39;
         case 27 -> 14;
         case 28 -> 61;
         case 29 -> 31;
         case 30 -> 22;
         case 31 -> 50;
         case 32 -> 17;
         case 33 -> 27;
         case 34 -> 43;
         case 35 -> 37;
         case 36 -> 26;
         case 37 -> 11;
         case 38 -> 33;
         case 39 -> 30;
         case 40 -> 9;
         case 41 -> 34;
         case 42 -> 55;
         case 43 -> 36;
         case 44 -> 0;
         case 45 -> 20;
         case 46 -> 38;
         case 47 -> 41;
         case 48 -> 32;
         case 49 -> 7;
         case 50 -> 12;
         case 51 -> 62;
         case 52 -> 4;
         case 53 -> 29;
         case 54 -> 23;
         case 55 -> 44;
         case 56 -> 5;
         case 57 -> 60;
         case 58 -> 57;
         case 59 -> 19;
         case 60 -> 52;
         case 61 -> 46;
         case 62 -> 16;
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

      d[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      c[0] = "x$k\u0001";
      c[1] = float.class;
      d[1] = "java/lang/Float";
      c[2] = void.class;
      d[2] = "java/lang/Void";
      c[3] = "\bcpk";
      c[4] = "j\u00181\u0006";
      c[5] = boolean.class;
      d[5] = "java/lang/Boolean";
      c[6] = "ilf";
      c[7] = "q\u007fB[$=zpS\u0014E3q{WN";
      c[8] = "p<G0T\u001ak6I\u000fu$\"~D~T]\"bD4-";
      c[9] = "\bW\u0016-u9\u0013]\u0018\u0012M\u0007\u0011\\Il<a\u001e\u0015\u0011\u00125w\u001f\u0007Gw7a\u0002[w";
      c[10] = "Xe\u001f^,\u0002\u000bw\u001d\u0003Q\rb6\u0019D#[\u0007=\u0002E8dXr\u001cMn\u0001Si\u001dVQ";
      c[11] = "@1wF`t[;yybJY:(\u0007),Vspy%#Vh-\u0019iu[j\u0016@i4I1sB\u007f)\u0015\u0001";
      c[12] = "NF/2\rxUL!\r.F\u001e\u00060mD#\u001c\u0010-1t";
      c[13] = "u_[=O#nUU\u0002z\u001dlT\u0004|\u0006{c\u001d\\\u0002";
      c[14] = "cj\rz \u00180x\u000f']\u0006YsN%#N?|\u0007}]G)}\u0015+8E?`I\u001b";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = c[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(d[var4], false, vb.class.getClassLoader());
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
            var12 = b(511247792441173L, 0L);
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
            var23 = b(511247792441173L, 0L);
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
            var23 = b(511247792441173L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'U' && var8 != 230 && var8 != 199 && var8 != '$') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)c[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 234) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 241) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)c[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'U') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 230) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 199) {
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
         throw new RuntimeException("a/vb" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
