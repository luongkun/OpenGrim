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
import org.jspecify.annotations.Nullable;

public class it {
   private static final long a = odd.np(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[8];
   private static final String[] c = new String[8];

   public static @Nullable DB m(zr var0, Pg var1, TU var2) {
      try {
         if (!pN.C(var1.Q())) {
            return null;
         }
      } catch (Pl var4) {
         throw a(var4);
      }

      eT var3 = O(var0, var1);
      return g(var3, var2, var0.f(), var0.e(var0.b()), J(var0, var3));
   }

   public static DB q(zr var0, eT var1, TU var2) {
      return g(var1, var2, var0.f(), var0.e(var0.b()), J(var0, var1));
   }

   public static DB p(zr var0, eT var1, TU var2, mz var3, mz var4) {
      return g(var1, var2, var3, var0.e(var0.b()), var4);
   }

   public static DB g(eT var0, TU var1, mz var2, double var3, mz var5) {
      long var6 = a ^ 9582897886084L;
      boolean var10000 = a<"Ü">(-3652496211494871423L, var6);
      GH var9 = GH.E();
      boolean var8 = var10000;

      DB var10;
      try {
         var9.m(var0).w(var1).f(var2).r(var3).f(var5);
         var9.I(vI.P(var9.K()));
         var10 = new DB(var0, var9.R(0), var9.R(3));
      } catch (Throwable var14) {
         try {
            if (!var8 || var9 == null) {
               throw var14;
            }
         } catch (Throwable var13) {
            throw a<"Ü">(var13, -3652488282078279476L, var6);
         }

         try {
            var9.close();
         } catch (Throwable var12) {
            var14.addSuppressed(var12);
         }

         throw var14;
      }

      label44: {
         try {
            var16 = var9;
            if (!var8) {
               break label44;
            }

            if (var9 == null) {
               return var10;
            }
         } catch (Throwable var15) {
            throw a<"Ü">(var15, -3652488282078279476L, var6);
         }

         var16 = var9;
      }

      var16.close();
      return var10;
   }

   public static mz J(zr var0, eT var1) {
      try {
         if (var1 == pN.d) {
            return mz.g;
         }
      } catch (Pl var4) {
         throw a(var4);
      }

      mz var2 = var0.f().b(var0.j());

      mz var10000;
      mz var10001;
      double var10002;
      double var10003;
      label21: {
         try {
            var10000 = new mz;
            var10001 = var10000;
            var10002 = var2.l;
            if (var0.S()) {
               var10003 = 0.0;
               break label21;
            }
         } catch (Pl var3) {
            throw a(var3);
         }

         var10003 = var2.W;
      }

      var10001./* $VF: Unable to resugar constructor */<init>(var10002, var10003, var2.T);
      return var10000;
   }

   public static eT O(zr param0, Pg param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/it.a J
      // 03: ldc2_w 69471599197122
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 4974573974622924669
      // 0b: lload 2
      // 0c: invokedynamic Ü (JJ)Z bsm=a/it.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 1
      // 12: invokeinterface a/Pg.Q ()La/CNH; 1
      // 17: invokestatic a/pN.c (La/CNH;)La/eT;
      // 1a: astore 5
      // 1c: istore 4
      // 1e: aload 1
      // 1f: iload 4
      // 21: ifne 61
      // 24: getstatic a/E5.W La/E5;
      // 27: invokeinterface a/Pg.k (La/E5;)Z 2
      // 2c: ifne 49
      // 2f: goto 3c
      // 32: ldc2_w 4974778681528811658
      // 35: lload 2
      // 36: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/it.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b: athrow
      // 3c: aload 5
      // 3e: areturn
      // 3f: ldc2_w 4974778681528811658
      // 42: lload 2
      // 43: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/it.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48: athrow
      // 49: aload 0
      // 4a: iload 4
      // 4c: ifne 78
      // 4f: invokeinterface a/zr.N ()La/Pg; 1
      // 54: goto 61
      // 57: ldc2_w 4974778681528811658
      // 5a: lload 2
      // 5b: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/it.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 60: athrow
      // 61: aload 1
      // 62: invokeinterface a/Pg.equals (Ljava/lang/Object;)Z 2
      // 67: ifeq 80
      // 6a: aload 0
      // 6b: goto 78
      // 6e: ldc2_w 4974778681528811658
      // 71: lload 2
      // 72: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/it.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 77: athrow
      // 78: invokeinterface a/zr.r ()I 1
      // 7d: goto 81
      // 80: bipush 0
      // 81: istore 6
      // 83: iload 6
      // 85: ifgt 97
      // 88: aload 5
      // 8a: goto ab
      // 8d: ldc2_w 4974778681528811658
      // 90: lload 2
      // 91: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/it.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 96: athrow
      // 97: aload 5
      // 99: invokestatic a/ia.N ()La/ia;
      // 9c: invokeinterface a/ia.J ()La/vW; 1
      // a1: iload 6
      // a3: invokeinterface a/vW.Y (I)F 2
      // a8: invokevirtual a/eT.V (F)La/eT;
      // ab: areturn
      // try (12 -> 18): 19 a/Pl
      // try (15 -> 25): 25 a/Pl
      // try (29 -> 33): 34 a/Pl
      // try (38 -> 42): 43 a/Pl
      // try (51 -> 55): 55 a/Pl
   }

   static {
      a();
   }

   private static Throwable a(Throwable var0) {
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
         case 0 -> 19;
         case 1 -> 9;
         case 2 -> 43;
         case 3 -> 59;
         case 4 -> 10;
         case 5 -> 35;
         case 6 -> 42;
         case 7 -> 28;
         case 8 -> 63;
         case 9 -> 61;
         case 10 -> 25;
         case 11 -> 6;
         case 12 -> 1;
         case 13 -> 7;
         case 14 -> 2;
         case 15 -> 60;
         case 16 -> 13;
         case 17 -> 23;
         case 18 -> 3;
         case 19 -> 20;
         case 20 -> 49;
         case 21 -> 34;
         case 22 -> 50;
         case 23 -> 22;
         case 24 -> 11;
         case 25 -> 26;
         case 26 -> 53;
         case 27 -> 62;
         case 28 -> 40;
         case 29 -> 17;
         case 30 -> 18;
         case 31 -> 27;
         case 32 -> 29;
         case 33 -> 32;
         case 34 -> 21;
         case 35 -> 15;
         case 36 -> 12;
         case 37 -> 33;
         case 38 -> 16;
         case 39 -> 58;
         case 40 -> 36;
         case 41 -> 45;
         case 42 -> 5;
         case 43 -> 31;
         case 44 -> 46;
         case 45 -> 24;
         case 46 -> 4;
         case 47 -> 44;
         case 48 -> 56;
         case 49 -> 47;
         case 50 -> 52;
         case 51 -> 51;
         case 52 -> 8;
         case 53 -> 54;
         case 54 -> 37;
         case 55 -> 48;
         case 56 -> 30;
         case 57 -> 57;
         case 58 -> 14;
         case 59 -> 41;
         case 60 -> 39;
         case 61 -> 55;
         case 62 -> 0;
         default -> 38;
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
      b[0] = "\u0013[7\u001a";
      b[1] = "?4\u0014\u0007Z\u00104;\u0005H \u0014':\u0015\u0007\u0016\u00100";
      b[2] = "\t\u000b&L";
      b[3] = boolean.class;
      c[3] = "java/lang/Boolean";
      b[4] = "PZ\u0006]P)[U\u0017\u00121'P^\u0013H";
      b[5] = "8.,\u001aKy|*t\u001c$:\u0001ohE_x;i+F\u0014E";
      b[6] = "\u0010TSBbM\u001d\u0017\u0006yfv\u0002W\u0007G`\u0006\nXDy~IMVV\tvF\u000eh";
      b[7] = "o8\u001b\u0010\b#+<C\u0016gAVy_O\u001c\"l\u007f\u001cLW\u001f";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, it.class.getClassLoader());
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
            var12 = b(351532161572097L, 0L);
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
            var23 = b(351532161572097L, 0L);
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
            var23 = b(351532161572097L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'Y' && var8 != 'H' && var8 != 229 && var8 != 216) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 202) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 220) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'Y') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'H') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 229) {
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
         throw new RuntimeException("a/it" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
