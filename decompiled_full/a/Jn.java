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
import lombok.Generated;

public abstract class Jn {
   private boolean F;
   private static boolean U;
   private static final long g = odd.vx(MethodHandles.lookup().lookupClass());
   private static final Object[] r = new Object[12];
   private static final String[] ab = new String[12];

   public void R() {
      long var1 = g ^ 92161988019620L;
      int var10000 = a<"B">(-6004213328428897221L, var1);
      Z[] var4 = QO.i(new Object[]{this.getClass()});
      boolean var3 = (boolean)var10000;

      label40: {
         try {
            var10000 = var4.length;
            if (!var3) {
               break label40;
            }

            if (var10000 == 0) {
               return;
            }
         } catch (Throwable var11) {
            throw a<"B">(var11, -6003376878920432729L, var1);
         }

         var10000 = QO.j();
      }

      if (var10000 != 0) {
         for (Z var8 : var4) {
            try {
               this.B(var8);
            } catch (Throwable var10) {
               H9.y(var10);
            }

            if (!var3) {
               break;
            }
         }
      }
   }

   protected void B(Z param1) throws Throwable {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Jn.g J
      // 03: ldc2_w 69167530398630
      // 06: lxor
      // 07: lstore 2
      // 08: lload 2
      // 09: dup2
      // 0a: ldc2_w 26692870111053
      // 0d: lxor
      // 0e: lstore 4
      // 10: pop2
      // 11: ldc2_w 4228160035536365624
      // 14: lload 2
      // 15: invokedynamic B (JJ)Z bsm=a/Jn.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a: aload 1
      // 1b: invokevirtual a/Z.GD ()Ljava/lang/Object;
      // 1e: bipush 1
      // 1f: anewarray 4
      // 22: dup_x1
      // 23: swap
      // 24: bipush 0
      // 25: swap
      // 26: aastore
      // 27: invokestatic a/QO.h ([Ljava/lang/Object;)Ljava/lang/Object;
      // 2a: astore 7
      // 2c: aload 1
      // 2d: invokevirtual a/Z.GD ()Ljava/lang/Object;
      // 30: invokestatic a/oR.X (Ljava/lang/Object;)J
      // 33: lstore 8
      // 35: istore 6
      // 37: aload 1
      // 38: invokevirtual a/Z.MW ()La/aB;
      // 3b: aload 0
      // 3c: invokeinterface a/aB.G (La/Jn;)V 2
      // 41: lload 8
      // 43: invokestatic a/oR.D (J)V
      // 46: aload 7
      // 48: lload 4
      // 4a: bipush 2
      // 4b: anewarray 4
      // 4e: dup_x2
      // 4f: dup_x2
      // 50: pop
      // 51: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 54: bipush 1
      // 55: swap
      // 56: aastore
      // 57: dup_x1
      // 58: swap
      // 59: bipush 0
      // 5a: swap
      // 5b: aastore
      // 5c: invokestatic a/QO.C ([Ljava/lang/Object;)V
      // 5f: goto 85
      // 62: astore 10
      // 64: lload 8
      // 66: invokestatic a/oR.D (J)V
      // 69: aload 7
      // 6b: lload 4
      // 6d: bipush 2
      // 6e: anewarray 4
      // 71: dup_x2
      // 72: dup_x2
      // 73: pop
      // 74: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 77: bipush 1
      // 78: swap
      // 79: aastore
      // 7a: dup_x1
      // 7b: swap
      // 7c: bipush 0
      // 7d: swap
      // 7e: aastore
      // 7f: invokestatic a/QO.C ([Ljava/lang/Object;)V
      // 82: aload 10
      // 84: athrow
      // 85: iload 6
      // 87: ifeq bb
      // 8a: ldc2_w 4228206961077780127
      // 8d: lload 2
      // 8e: invokedynamic B (JJ)Z bsm=a/Jn.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 93: ifeq b1
      // 96: goto a3
      // 99: ldc2_w 4228270591552853413
      // 9c: lload 2
      // 9d: invokedynamic B (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Jn.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a2: athrow
      // a3: bipush 0
      // a4: goto b2
      // a7: ldc2_w 4228270591552853413
      // aa: lload 2
      // ab: invokedynamic B (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Jn.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b0: athrow
      // b1: bipush 1
      // b2: ldc2_w 4228062539365082112
      // b5: lload 2
      // b6: invokedynamic B (ZJJ)V bsm=a/Jn.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bb: return
      // try (29 -> 33): 53 null
      // try (53 -> 54): 53 null
      // try (75 -> 81): 82 java/lang/Throwable
      // try (77 -> 88): 88 java/lang/Throwable
   }

   @Generated
   public boolean w() {
      return this.F;
   }

   @Generated
   public void e(boolean var1) {
      this.F = var1;
   }

   public static void d(boolean var0) {
      U = var0;
   }

   public static boolean s() {
      return U;
   }

   public static boolean g() {
      boolean var0 = s();
      return !var0;
   }

   static {
      long var0 = g ^ 5148881198794L;
      N();
      if (!a<"B">(8629715708284417877L, var0)) {
         a<"B">(true, 8629620160557881734L, var0);
      }
   }

   private static Throwable a(Throwable var0) {
      return var0;
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (ab[var4] != null) {
         return var4;
      }

      Object var5 = r[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 51;
         case 1 -> 48;
         case 2 -> 33;
         case 3 -> 37;
         case 4 -> 43;
         case 5 -> 35;
         case 6 -> 56;
         case 7 -> 34;
         case 8 -> 26;
         case 9 -> 21;
         case 10 -> 53;
         case 11 -> 18;
         case 12 -> 62;
         case 13 -> 19;
         case 14 -> 42;
         case 15 -> 40;
         case 16 -> 54;
         case 17 -> 10;
         case 18 -> 46;
         case 19 -> 2;
         case 20 -> 11;
         case 21 -> 15;
         case 22 -> 29;
         case 23 -> 50;
         case 24 -> 7;
         case 25 -> 52;
         case 26 -> 38;
         case 27 -> 22;
         case 28 -> 13;
         case 29 -> 6;
         case 30 -> 49;
         case 31 -> 57;
         case 32 -> 4;
         case 33 -> 55;
         case 34 -> 60;
         case 35 -> 47;
         case 36 -> 31;
         case 37 -> 32;
         case 38 -> 5;
         case 39 -> 23;
         case 40 -> 24;
         case 41 -> 41;
         case 42 -> 58;
         case 43 -> 3;
         case 44 -> 30;
         case 45 -> 36;
         case 46 -> 14;
         case 47 -> 28;
         case 48 -> 44;
         case 49 -> 0;
         case 50 -> 39;
         case 51 -> 17;
         case 52 -> 1;
         case 53 -> 12;
         case 54 -> 61;
         case 55 -> 63;
         case 56 -> 16;
         case 57 -> 45;
         case 58 -> 8;
         case 59 -> 25;
         case 60 -> 20;
         case 61 -> 59;
         case 62 -> 9;
         default -> 27;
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

      ab[var4] = new String(var13);
      return var4;
   }

   private static void N() {
      r[0] = "$KRw";
      r[1] = boolean.class;
      ab[1] = "java/lang/Boolean";
      r[2] = "L<k!_\u0004G3zn%\u0000T2j!\u0013\u0004C";
      r[3] = ".tx(";
      r[4] = void.class;
      ab[4] = "java/lang/Void";
      r[5] = "\f;\u001c\u001e6t\u00074\rQWz\f?\t\u000b";
      r[6] = "~3L6<\u0017;hWP!o=3S,0\u0011;k\u0015P";
      r[7] = ".@yTOzk\u001bb2E\u0002m@fNC|k\u0018 2\u0012ihYnTT~+\u0018\u001f";
      r[8] = "G\".w}u\u0002y5\u0011t\r\u0004\"1mqs\u0002zw\u0011";
      r[9] = "-I7xZFy\u0011z1;U\u0017Qb0GGiW:v;\u0016|T{8]Pk\u0017:I";
      r[10] = "cmXbL>&6C\u0004CFejL8\u00164 rSj*\u007f?{\u00028X:'dP\u0004";
      r[11] = "n'HzaS:\u007f\u00053\u0000XT?\u001d2|R*9Et\u0000";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = r[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(ab[var4], false, Jn.class.getClassLoader());
            r[var4] = var5;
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
      Object var5 = r[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = ab[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            r[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  r[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(360117145063714L, 0L);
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
      Object var5 = r[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = ab[var4];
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
            r[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(360117145063714L, 0L);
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
                  r[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(360117145063714L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 225 && var8 != 218 && var8 != 'j' && var8 != 't') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)r[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 240) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'B') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)r[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 225) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 218) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'j') {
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
         throw new RuntimeException("a/Jn" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
