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

class CEf {
   private final kp X = new kp(1);
   private final kp z = new kp(1);
   private final StringBuilder G = new StringBuilder(1);
   private final gP A = new gP();
   private final gP D = new gP();
   private static final long a = odd.mV(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[18];
   private static final String[] c = new String[18];

   private CEf() {
   }

   void B(Object[] var1) {
      long var3 = (Long)var1[1];
      int var2 = (Integer)var1[2];
      a1 var6 = (a1)var1[3];
      int var5 = (Integer)var1[0];
      var3 = a ^ var3;
      long var7 = var3 ^ 30546595177305L;
      Object[] var10005 = new Object[]{null, this.X, var5};
      var10005[0] = var7;
      a<"R">(this, var10005, 1322479443748896174L, var3);
      var10005 = new Object[]{null, this.z, var2};
      var10005[0] = var7;
      a<"R">(this, var10005, 1322479443748896174L, var3);
      a<"R">(this.A, this.X, var6, Float.POSITIVE_INFINITY, 1323392124974189391L, var3);
      a<"R">(this.D, this.z, var6, Float.POSITIVE_INFINITY, 1323392124974189391L, var3);
   }

   private void f(Object[] param1) {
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
      // 0b: dup
      // 0c: bipush 2
      // 0d: aaload
      // 0e: checkcast java/lang/Integer
      // 11: invokevirtual java/lang/Integer.intValue ()I
      // 14: istore 5
      // 16: pop
      // 17: getstatic a/CEf.a J
      // 1a: lload 2
      // 1b: lxor
      // 1c: lstore 2
      // 1d: ldc2_w -1694446484947804273
      // 20: lload 2
      // 21: invokedynamic ¢ (JJ)I bsm=a/CEf.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26: istore 6
      // 28: iload 6
      // 2a: aload 0
      // 2b: getfield a/CEf.G Ljava/lang/StringBuilder;
      // 2e: bipush 0
      // 2f: invokevirtual java/lang/StringBuilder.setLength (I)V
      // 32: ifne 71
      // 35: iload 5
      // 37: ifeq 5e
      // 3a: goto 47
      // 3d: ldc2_w -1694311723266830979
      // 40: lload 2
      // 41: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEf.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46: athrow
      // 47: aload 0
      // 48: getfield a/CEf.G Ljava/lang/StringBuilder;
      // 4b: iload 5
      // 4d: invokevirtual java/lang/StringBuilder.append (C)Ljava/lang/StringBuilder;
      // 50: pop
      // 51: goto 5e
      // 54: ldc2_w -1694311723266830979
      // 57: lload 2
      // 58: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEf.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5d: athrow
      // 5e: aload 1
      // 5f: bipush 1
      // 60: aaload
      // 61: checkcast a/kp
      // 64: aload 0
      // 65: getfield a/CEf.G Ljava/lang/StringBuilder;
      // 68: ldc2_w -1694639720631744533
      // 6b: lload 2
      // 6c: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/CEf.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 71: return
      // try (22 -> 30): 31 a/Pl
      // try (28 -> 40): 41 a/Pl
   }

   static {
      a();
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
         case 0 -> 20;
         case 1 -> 21;
         case 2 -> 26;
         case 3 -> 53;
         case 4 -> 15;
         case 5 -> 5;
         case 6 -> 1;
         case 7 -> 29;
         case 8 -> 23;
         case 9 -> 47;
         case 10 -> 36;
         case 11 -> 16;
         case 12 -> 7;
         case 13 -> 40;
         case 14 -> 41;
         case 15 -> 27;
         case 16 -> 14;
         case 17 -> 54;
         case 18 -> 8;
         case 19 -> 46;
         case 20 -> 49;
         case 21 -> 6;
         case 22 -> 51;
         case 23 -> 42;
         case 24 -> 13;
         case 25 -> 25;
         case 26 -> 62;
         case 27 -> 59;
         case 28 -> 58;
         case 29 -> 63;
         case 30 -> 17;
         case 31 -> 10;
         case 32 -> 48;
         case 33 -> 12;
         case 34 -> 9;
         case 35 -> 11;
         case 36 -> 31;
         case 37 -> 3;
         case 38 -> 30;
         case 39 -> 43;
         case 40 -> 61;
         case 41 -> 4;
         case 42 -> 35;
         case 43 -> 22;
         case 44 -> 45;
         case 45 -> 37;
         case 46 -> 24;
         case 47 -> 32;
         case 48 -> 0;
         case 49 -> 19;
         case 50 -> 55;
         case 51 -> 18;
         case 52 -> 52;
         case 53 -> 28;
         case 54 -> 38;
         case 55 -> 56;
         case 56 -> 60;
         case 57 -> 57;
         case 58 -> 34;
         case 59 -> 39;
         case 60 -> 44;
         case 61 -> 2;
         case 62 -> 33;
         default -> 50;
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
      b[0] = ";B,/";
      b[1] = int.class;
      c[1] = "java/lang/Integer";
      b[2] = "n\u000b\"HP";
      b[3] = "\r\t{z";
      b[4] = "\"@)\u0001";
      b[5] = "C'\u0015,;7H(\u0004cV3H40(d.L(\u0000(";
      b[6] = void.class;
      c[6] = "java/lang/Void";
      b[7] = "cU+\u007f";
      b[8] = ":)9m";
      b[9] = float.class;
      c[9] = "java/lang/Float";
      b[10] = boolean.class;
      c[10] = "java/lang/Boolean";
      b[11] = "+\r\u001cu\u001d]^-\u0017z\f\u0012?#\u001cq\bHK";
      b[12] = ")SomiM\"\\~\"\bC)Wzx";
      b[13] = "-~\u0003j\u0017\u0005+nP\u0012#jjnRb\u000eUuuR\u0012";
      b[14] = ":,soh]a4,=\u0007\f\u0006f%?h\u001fe4\u007f9lf;-p-k\b<6~k\u0007Xl,f=6\u001d~3bP8\r=!lae\f=/\u001d";
      b[15] = "3lRz_\u001dro\u0018y?\u000e\n'\u0014nOZvqOeGg0 Yn\u0002\u001bf{Rf?";
      b[16] = "k\u0000^4)f9ZX0PKP\u0003R5-y9\tR<k\u0005lD\b?;=-CX8P";
      b[17] = "\b{0{LGIxzx,S154'B\u0006Vf$~U=\rvr{G\u0005Lq\"|,";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, CEf.class.getClassLoader());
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
            var12 = b(913646222438716L, 0L);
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
            var23 = b(913646222438716L, 0L);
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
            var23 = b(913646222438716L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 201 && var8 != 'O' && var8 != 'J' && var8 != 229) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'R') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 162) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 201) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'O') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'J') {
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
         throw new RuntimeException("a/CEf" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
