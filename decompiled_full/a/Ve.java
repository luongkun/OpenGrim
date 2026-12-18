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

class Ve extends V5 {
   final EQ val$compute;
   final LJ this$0;
   private static final long a = odd.AY(MethodHandles.lookup().lookupClass());
   private static final Object[] q = new Object[15];
   private static final String[] r = new String[15];

   Ve(LJ var1, long var2, yT var4, HQ var5, HQ[] var6, EQ var7) {
      var2 = a ^ var2;
      long var8 = var2 ^ 91671610554608L;
      this.val$compute = var7;
      Objects.requireNonNull(var1);
      this.this$0 = var1;
      super(var4, var5, var6, var8);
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
      // 0c: lload 2
      // 0d: dup2
      // 0e: ldc2_w 69808106688799
      // 11: lxor
      // 12: lstore 4
      // 14: pop2
      // 15: ldc2_w 7081847109846108984
      // 18: lload 2
      // 19: invokedynamic Ö (JJ)Z bsm=a/Ve.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e: istore 6
      // 20: iload 6
      // 22: aload 0
      // 23: getfield a/Ve.val$compute La/EQ;
      // 26: ldc2_w 7081828984218522682
      // 29: lload 2
      // 2a: invokedynamic Å (Ljava/lang/Object;JJ)F bsm=a/Ve.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f: fstore 7
      // 31: ifne 8b
      // 34: fload 7
      // 36: lload 2
      // 37: ldc2_w -1793328028622627422
      // 3a: lcmp
      // 3b: ifle 89
      // 3e: invokestatic java/lang/Float.isFinite (F)Z
      // 41: ifne 67
      // 44: goto 51
      // 47: ldc2_w 7081552297922180670
      // 4a: lload 2
      // 4b: invokedynamic Ö (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/Ve.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50: athrow
      // 51: new java/lang/IllegalStateException
      // 54: dup
      // 55: fload 7
      // 57: pop
      // 58: aconst_null
      // 59: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 5c: athrow
      // 5d: ldc2_w 7081552297922180670
      // 60: lload 2
      // 61: invokedynamic Ö (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/Ve.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 66: athrow
      // 67: lload 4
      // 69: fload 7
      // 6b: bipush 2
      // 6c: anewarray 87
      // 6f: dup_x1
      // 70: swap
      // 71: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 74: bipush 1
      // 75: swap
      // 76: aastore
      // 77: dup_x2
      // 78: dup_x2
      // 79: pop
      // 7a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 7d: bipush 0
      // 7e: swap
      // 7f: aastore
      // 80: ldc2_w 7081393857638695852
      // 83: lload 2
      // 84: invokedynamic Ö (Ljava/lang/Object;JJ)F bsm=a/Ve.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 89: fstore 7
      // 8b: fload 7
      // 8d: aload 0
      // 8e: getfield a/Ve.this$0 La/LJ;
      // 91: ldc2_w 7081438712645456668
      // 94: lload 2
      // 95: invokedynamic í (Ljava/lang/Object;JJ)F bsm=a/Ve.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9a: fcmpl
      // 9b: iload 6
      // 9d: ifne b1
      // a0: ifeq b4
      // a3: goto b0
      // a6: ldc2_w 7081552297922180670
      // a9: lload 2
      // aa: invokedynamic Ö (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/Ve.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // af: athrow
      // b0: bipush 1
      // b1: goto b5
      // b4: bipush 0
      // b5: istore 8
      // b7: aload 0
      // b8: getfield a/Ve.this$0 La/LJ;
      // bb: fload 7
      // bd: ldc2_w 7081438712645456668
      // c0: lload 2
      // c1: invokedynamic ù (Ljava/lang/Object;FJJ)V bsm=a/Ve.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c6: iload 8
      // c8: ireturn
      // try (25 -> 33): 34 java/lang/IllegalStateException
      // try (26 -> 45): 45 java/lang/IllegalStateException
      // try (70 -> 80): 81 java/lang/IllegalStateException
   }

   static {
      c();
   }

   private static IllegalStateException a(IllegalStateException var0) {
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
         case 0 -> 43;
         case 1 -> 56;
         case 2 -> 39;
         case 3 -> 28;
         case 4 -> 16;
         case 5 -> 41;
         case 6 -> 1;
         case 7 -> 24;
         case 8 -> 48;
         case 9 -> 18;
         case 10 -> 31;
         case 11 -> 12;
         case 12 -> 29;
         case 13 -> 27;
         case 14 -> 40;
         case 15 -> 60;
         case 16 -> 53;
         case 17 -> 2;
         case 18 -> 49;
         case 19 -> 61;
         case 20 -> 36;
         case 21 -> 59;
         case 22 -> 10;
         case 23 -> 32;
         case 24 -> 13;
         case 25 -> 62;
         case 26 -> 34;
         case 27 -> 38;
         case 28 -> 8;
         case 29 -> 22;
         case 30 -> 54;
         case 31 -> 50;
         case 32 -> 7;
         case 33 -> 45;
         case 34 -> 35;
         case 35 -> 20;
         case 36 -> 17;
         case 37 -> 58;
         case 38 -> 46;
         case 39 -> 3;
         case 40 -> 30;
         case 41 -> 52;
         case 42 -> 42;
         case 43 -> 23;
         case 44 -> 19;
         case 45 -> 26;
         case 46 -> 0;
         case 47 -> 25;
         case 48 -> 15;
         case 49 -> 44;
         case 50 -> 5;
         case 51 -> 9;
         case 52 -> 4;
         case 53 -> 37;
         case 54 -> 14;
         case 55 -> 47;
         case 56 -> 33;
         case 57 -> 11;
         case 58 -> 51;
         case 59 -> 6;
         case 60 -> 63;
         case 61 -> 57;
         case 62 -> 21;
         default -> 55;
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
      q[0] = ":w\t?";
      q[1] = boolean.class;
      r[1] = "java/lang/Boolean";
      q[2] = "_#\u0005!";
      q[3] = "@\u001d-\u0019'15=&\u00166~T3-\u001d2$ ";
      q[4] = float.class;
      r[4] = "java/lang/Float";
      q[5] = "c\u0001:y";
      q[6] = "/@' ";
      q[7] = "[ZVgtjPUG(\u0013j]^Gg6UEZTc\u001f~R^Pr3i_";
      q[8] = "K\u0016\u001d\\";
      q[9] = "[~\u001a\u0012H.Pq\u000b]) [z\u000f\u0007";
      q[10] = "\u0006XH\u00031SZI\u0012_Z\u0013;\u001bJ^e]VO\u0010\u0003<m";
      q[11] = "%,..D7\"a:MHYd-2 Q2p:}M";
      q[12] = "$\u0006\u0017aF,tX\u0019 ,\u001d\u001e\u0004\u0018u\u0014z{U\u0002n\u0013B%\u0007\u0019!\u001c/q]Dx,";
      q[13] = ";\r\u001fN[\f=\t\u0007^6T\u0000HDB\t\rm\u001c\u001e\u001fP";
      q[14] = "\u000e\u001b\u0011@N\u0002\u000b\u0006\u0003\u001d \u001a2E\f\r\\\u0003\rH\u001a\u0004Ns\u000e\u000b\f\u0003PL\u0003\u001d\u0005\u0011 ";
   }

   private static Class j(long var0, long var2) {
      Class var5 = null;
      int var4 = i(var0, var2);
      Object var6 = q[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(r[var4], false, Ve.class.getClassLoader());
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
            var12 = j(666905098896226L, 0L);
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
            var23 = j(666905098896226L, 0L);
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
            var23 = j(666905098896226L, 0L);
         }
      }
   }

   private static MethodHandle c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 237 && var8 != 249 && var8 != 245 && var8 != 248) {
            var11 = l(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)q[i(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 197) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 214) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)q[i(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 237) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 249) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 245) {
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
         throw new RuntimeException("a/Ve" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
