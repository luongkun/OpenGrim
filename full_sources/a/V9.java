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
import java.util.function.IntSupplier;

class V9 extends V5 {
   final IntSupplier val$compute;
   final LP this$0;
   private static final long a = odd.CY(MethodHandles.lookup().lookupClass());
   private static final Object[] q = new Object[10];
   private static final String[] r = new String[10];

   V9(LP var1, yT var2, HQ var3, long var4, HQ[] var6, IntSupplier var7) {
      var4 = a ^ var4;
      long var8 = var4 ^ 102313421430614L;
      this.val$compute = var7;
      Objects.requireNonNull(var1);
      this.this$0 = var1;
      super(var2, var3, var6, var8);
   }

   @Override
   boolean L(Object[] param1) {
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
      // 0c: ldc2_w 7081024621307639609
      // 0f: lload 2
      // 10: invokedynamic b (JJ)Z bsm=a/V9.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15: aload 0
      // 16: getfield a/V9.val$compute Ljava/util/function/IntSupplier;
      // 19: invokeinterface java/util/function/IntSupplier.getAsInt ()I 1
      // 1e: istore 5
      // 20: istore 4
      // 22: iload 5
      // 24: iload 4
      // 26: lconst_0
      // 27: lload 2
      // 28: lcmp
      // 29: ifgt 3c
      // 2c: ifne 5a
      // 2f: aload 0
      // 30: getfield a/V9.this$0 La/LP;
      // 33: ldc2_w 7081673452069925793
      // 36: lload 2
      // 37: invokedynamic S (Ljava/lang/Object;JJ)I bsm=a/V9.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c: if_icmpeq 5d
      // 3f: goto 4c
      // 42: ldc2_w 7081731988699676255
      // 45: lload 2
      // 46: invokedynamic b (Ljava/lang/Object;JJ)La/Pl; bsm=a/V9.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b: athrow
      // 4c: bipush 1
      // 4d: goto 5a
      // 50: ldc2_w 7081731988699676255
      // 53: lload 2
      // 54: invokedynamic b (Ljava/lang/Object;JJ)La/Pl; bsm=a/V9.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 59: athrow
      // 5a: goto 5e
      // 5d: bipush 0
      // 5e: istore 6
      // 60: aload 0
      // 61: getfield a/V9.this$0 La/LP;
      // 64: iload 5
      // 66: ldc2_w 7081673452069925793
      // 69: lload 2
      // 6a: invokedynamic u (Ljava/lang/Object;IJJ)V bsm=a/V9.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6f: iload 6
      // 71: ireturn
      // try (16 -> 29): 30 a/Pl
      // try (23 -> 35): 36 a/Pl
   }

   static {
      c();
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int i(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (r[var4] != null) {
         return var4;
      }

      Object var5 = q[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 18;
         case 1 -> 59;
         case 2 -> 61;
         case 3 -> 37;
         case 4 -> 20;
         case 5 -> 3;
         case 6 -> 54;
         case 7 -> 43;
         case 8 -> 27;
         case 9 -> 1;
         case 10 -> 47;
         case 11 -> 52;
         case 12 -> 22;
         case 13 -> 17;
         case 14 -> 60;
         case 15 -> 14;
         case 16 -> 38;
         case 17 -> 0;
         case 18 -> 55;
         case 19 -> 23;
         case 20 -> 50;
         case 21 -> 25;
         case 22 -> 41;
         case 23 -> 5;
         case 24 -> 35;
         case 25 -> 29;
         case 26 -> 24;
         case 27 -> 31;
         case 28 -> 21;
         case 29 -> 9;
         case 30 -> 19;
         case 31 -> 45;
         case 32 -> 53;
         case 33 -> 57;
         case 34 -> 46;
         case 35 -> 26;
         case 36 -> 49;
         case 37 -> 44;
         case 38 -> 63;
         case 39 -> 6;
         case 40 -> 34;
         case 41 -> 16;
         case 42 -> 36;
         case 43 -> 48;
         case 44 -> 40;
         case 45 -> 15;
         case 46 -> 42;
         case 47 -> 10;
         case 48 -> 39;
         case 49 -> 28;
         case 50 -> 11;
         case 51 -> 62;
         case 52 -> 56;
         case 53 -> 13;
         case 54 -> 2;
         case 55 -> 33;
         case 56 -> 58;
         case 57 -> 30;
         case 58 -> 7;
         case 59 -> 8;
         case 60 -> 4;
         case 61 -> 32;
         case 62 -> 12;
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

      r[var4] = new String(var13);
      return var4;
   }

   private static void c() {
      q[0] = "'\tw.";
      q[1] = boolean.class;
      r[1] = "java/lang/Boolean";
      q[2] = "|n,w";
      q[3] = "_>yF";
      q[4] = "qd}A";
      q[5] = int.class;
      r[5] = "java/lang/Integer";
      q[6] = "g=\u001c\u001e\u0000Il2\rQaGg9\t\u000b";
      q[7] = "\u0005%LD\u0019\tZxF#Fr\f~\u000bCA\u001e\u000f#D\u001c ";
      q[8] = "\u007f2^1\u0013\u0007=!\u00131|^E{PhEF\u007f8Z4B";
      q[9] = "\u000e<4N\u000bvZ1&];t7f#\u0011D,Y?*\u001cG\u001d\r;t^\nsT2y];";
   }

   private static Class j(long var0, long var2) {
      Class var5 = null;
      int var4 = i(var0, var2);
      Object var6 = q[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(r[var4], false, V9.class.getClassLoader());
            q[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field e(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field f(Class var0, String var1, Class var2) {
      Field var3 = e(var0, var1, var2);
      if (var3 != null) {
         return var3;
      }

      Class[] var4 = var0.getInterfaces();
      if (var4 != null) {
         for (int var5 = 0; var5 < var4.length; var5++) {
            var3 = f(var4[var5], var1, var2);
            if (var3 != null) {
               return var3;
            }
         }
      }

      return null;
   }

   private static Field k(long var0, long var2) {
      int var4 = i(var0, var2);
      Object var5 = q[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = r[var4];
      int var7 = var6.indexOf(8);
      Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = j(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = e(var12, var10, var11);
         if (var13 != null) {
            q[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = f(var14[var15], var10, var11);
               if (var13 != null) {
                  q[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = j(446163397045585L, 0L);
         }
      }
   }

   private static Method e(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method f(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = e(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      }

      Class[] var6 = var0.getInterfaces();
      if (var6 != null) {
         for (int var7 = 0; var7 < var6.length; var7++) {
            var5 = f(var6[var7], var1, var2, var3, var4);
            if (var5 != null) {
               return var5;
            }
         }
      }

      return null;
   }

   private static Method l(long var0, long var2) {
      int var4 = i(var0, var2);
      Object var5 = q[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = r[var4];
      int var7 = var6.indexOf(8);
      Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
         var15 = j(Long.parseLong(var6.substring(var12, var17), 36), 0L);
         if (var16 < var13) {
            var14[var16] = var15;
         }

         var12 = var17 + 1;
      }

      Class var23 = var8;

      while (true) {
         Method var26 = e(var23, var10, var15, var13, var14);
         if (var26 != null) {
            q[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = j(446163397045585L, 0L);
            break;
         }
      }

      var23 = var8;

      while (true) {
         Class[] var27;
         if ((var27 = var23.getInterfaces()) != null) {
            for (int var18 = 0; var18 < var27.length; var18++) {
               Method var19 = f(var27[var18], var10, var15, var13, var14);
               if (var19 != null) {
                  q[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = j(446163397045585L, 0L);
         }
      }
   }

   private static MethodHandle c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'S' && var8 != 'u' && var8 != 204 && var8 != 242) {
            var11 = l(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)q[i(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 241) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'b') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)q[i(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'S') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'u') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 204) {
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

   private static Object c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = c(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/V9" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
