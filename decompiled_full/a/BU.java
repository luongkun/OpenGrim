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

public class BU {
   private double H;
   private double t;
   private double p;
   private double n;
   private static final long a = odd.uq(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[7];
   private static final String[] c = new String[7];

   public boolean K(k_ param1, double param2, double param4, double param6) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/BU.a J
      // 03: ldc2_w 55636066506500
      // 06: lxor
      // 07: lstore 8
      // 09: ldc2_w 4055864905330663407
      // 0c: lload 8
      // 0e: invokedynamic Q (JJ)[Ljava/lang/String; bsm=a/BU.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: aload 1
      // 14: invokevirtual a/k_.FY ()D
      // 17: dload 6
      // 19: dmul
      // 1a: dstore 11
      // 1c: astore 10
      // 1e: aload 1
      // 1f: invokevirtual a/k_.Fl ()D
      // 22: dload 6
      // 24: dmul
      // 25: dstore 13
      // 27: dload 11
      // 29: dconst_0
      // 2a: dcmpg
      // 2b: aload 10
      // 2d: ifnonnull 6a
      // 30: ifle 69
      // 33: goto 41
      // 36: ldc2_w 4055936279837060170
      // 39: lload 8
      // 3b: invokedynamic Q (Ljava/lang/Object;JJ)La/Pl; bsm=a/BU.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40: athrow
      // 41: dload 13
      // 43: dconst_0
      // 44: dcmpg
      // 45: aload 10
      // 47: ifnonnull 93
      // 4a: goto 58
      // 4d: ldc2_w 4055936279837060170
      // 50: lload 8
      // 52: invokedynamic Q (Ljava/lang/Object;JJ)La/Pl; bsm=a/BU.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57: athrow
      // 58: ifgt 6b
      // 5b: goto 69
      // 5e: ldc2_w 4055936279837060170
      // 61: lload 8
      // 63: invokedynamic Q (Ljava/lang/Object;JJ)La/Pl; bsm=a/BU.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 68: athrow
      // 69: bipush 0
      // 6a: ireturn
      // 6b: aload 0
      // 6c: dload 2
      // 6d: aload 1
      // 6e: invokevirtual a/k_.Fu ()D
      // 71: dload 6
      // 73: dmul
      // 74: dadd
      // 75: putfield a/BU.H D
      // 78: aload 0
      // 79: dload 4
      // 7b: aload 1
      // 7c: invokevirtual a/k_.Fq ()D
      // 7f: dload 6
      // 81: dmul
      // 82: dsub
      // 83: putfield a/BU.t D
      // 86: aload 0
      // 87: dload 11
      // 89: putfield a/BU.p D
      // 8c: aload 0
      // 8d: dload 13
      // 8f: putfield a/BU.n D
      // 92: bipush 1
      // 93: ireturn
      // try (18 -> 24): 25 a/Pl
      // try (23 -> 34): 35 a/Pl
      // try (29 -> 40): 41 a/Pl
   }

   double s(Object[] var1) {
      return this.H;
   }

   double a(Object[] var1) {
      return this.t;
   }

   double D(Object[] var1) {
      return this.p;
   }

   double N(Object[] var1) {
      return this.n;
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
         case 0 -> 16;
         case 1 -> 4;
         case 2 -> 23;
         case 3 -> 50;
         case 4 -> 0;
         case 5 -> 47;
         case 6 -> 60;
         case 7 -> 18;
         case 8 -> 2;
         case 9 -> 6;
         case 10 -> 43;
         case 11 -> 34;
         case 12 -> 40;
         case 13 -> 44;
         case 14 -> 12;
         case 15 -> 62;
         case 16 -> 46;
         case 17 -> 25;
         case 18 -> 17;
         case 19 -> 58;
         case 20 -> 27;
         case 21 -> 20;
         case 22 -> 63;
         case 23 -> 26;
         case 24 -> 55;
         case 25 -> 49;
         case 26 -> 41;
         case 27 -> 38;
         case 28 -> 5;
         case 29 -> 52;
         case 30 -> 57;
         case 31 -> 36;
         case 32 -> 15;
         case 33 -> 9;
         case 34 -> 21;
         case 35 -> 30;
         case 36 -> 10;
         case 37 -> 3;
         case 38 -> 11;
         case 39 -> 45;
         case 40 -> 61;
         case 41 -> 13;
         case 42 -> 33;
         case 43 -> 29;
         case 44 -> 56;
         case 45 -> 54;
         case 46 -> 24;
         case 47 -> 7;
         case 48 -> 53;
         case 49 -> 59;
         case 50 -> 37;
         case 51 -> 32;
         case 52 -> 8;
         case 53 -> 22;
         case 54 -> 42;
         case 55 -> 51;
         case 56 -> 1;
         case 57 -> 14;
         case 58 -> 28;
         case 59 -> 48;
         case 60 -> 19;
         case 61 -> 31;
         case 62 -> 35;
         default -> 39;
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
      b[0] = "1Z\u001ba";
      b[1] = "\u0018[JP";
      b[2] = "\u001ac-A";
      b[3] = "w\u007f\u00184\u0019\n\u0002_\u0013;\bE\u007fG\u0000<\u0001\f\u0017";
      b[4] = "Z\u0000$PZPQ\u000f5\u001f;^Z\u00041E";
      b[5] = "*qKtR~p'H<<f\u0010rN5[k-v]=X\u0004";
      b[6] = "8E\u00157Q\u001e6\u0011EKDw%\u0015B&V\u00078K\u001bKS\u00192\u0016P;NGk{";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, BU.class.getClassLoader());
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
            var12 = b(318404087839550L, 0L);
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
            var23 = b(318404087839550L, 0L);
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
            var23 = b(318404087839550L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'G' && var8 != 229 && var8 != 'O' && var8 != 212) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 213) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'Q') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'G') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 229) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'O') {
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
         throw new RuntimeException("a/BU" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
