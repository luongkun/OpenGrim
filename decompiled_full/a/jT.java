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

public class jT extends jb {
   private final float X;
   private float[] e;
   private static final long a = odd.yc(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[8];
   private static final String[] c = new String[8];

   public jT(int var1, float var2) {
      long var3 = a ^ 99886208094409L;
      long var10001 = var3 ^ 57320865416856L;
      int var5 = (int)((var3 ^ 57320865416856L) >>> 48);
      int var6 = (int)((var3 ^ 57320865416856L) << 16 >>> 48);
      int var7 = (int)(var10001 << 32 >>> 32);
      super(var1, (char)var5, (char)var6, var7);
      this.X = var2;
      this.e = new float[this.J(new Object[0]) + 1];
   }

   public float j(long var1) {
      long var3 = a ^ 4496491636778L;
      long var5 = var3 ^ 136117388156985L;
      Object[] var10004 = new Object[]{null, var5};
      var10004[0] = var1;
      int var7 = this.W(var10004);

      try {
         if (var7 < 0) {
            return this.X;
         }
      } catch (Pl var8) {
         throw b<"Õ">(var8, -11802468607146561L, var3);
      }

      return this.e[var7];
   }

   public float k(long var1, float var3) {
      long var4 = a ^ 94381598098797L;
      long var6 = var4 ^ 71788116914309L;
      long var8 = var4 ^ 46232285744510L;
      long var10 = var4 ^ 61442502281335L;
      int var12 = b<"Õ">(5949710659178557894L, var4);
      int var10000 = var12;
      Object[] var10005 = new Object[]{null, var8};
      var10005[0] = var1;
      int var13 = this.W(var10005);

      label27: {
         try {
            if (var10000 == 0) {
               return this.X;
            }

            if (var13 >= 0) {
               break label27;
            }
         } catch (Pl var15) {
            throw b<"Õ">(var15, 5949607465352653048L, var4);
         }

         var13 = ~var13;
         var10005 = new Object[]{null, null, var1};
         var10005[1] = var13;
         var10005[0] = var6;
         this.P(var10005);
         this.e[var13] = var3;
         this.S(new Object[]{var10});
         return this.X;
      }

      float var14 = this.e[var13];
      this.e[var13] = var3;
      return var14;
   }

   public void Z() {
      long var1 = a ^ 52801105784686L;
      long var3 = var1 ^ 26057526869904L;
      this.a(new Object[]{var3});
   }

   @Override
   void x(Object[] var1) {
      int var3 = (Integer)var1[1];
      int var2 = (Integer)var1[0];
      this.e[var3] = this.e[var2];
   }

   @Override
   void s(Object[] var1) {
   }

   @Override
   void C(Object[] param1) {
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
      // 0c: bipush 1
      // 0d: aaload
      // 0e: checkcast java/lang/Integer
      // 11: invokevirtual java/lang/Integer.intValue ()I
      // 14: istore 4
      // 16: dup
      // 17: bipush 2
      // 18: aaload
      // 19: checkcast [I
      // 1c: astore 5
      // 1e: pop
      // 1f: ldc2_w -8931338971812245007
      // 22: lload 2
      // 23: invokedynamic Õ (JJ)I bsm=a/jT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28: aload 0
      // 29: getfield a/jT.e [F
      // 2c: astore 7
      // 2e: aload 0
      // 2f: iload 4
      // 31: bipush 1
      // 32: iadd
      // 33: newarray 6
      // 35: putfield a/jT.e [F
      // 38: istore 6
      // 3a: bipush 0
      // 3b: istore 8
      // 3d: iload 8
      // 3f: aload 7
      // 41: arraylength
      // 42: if_icmpge 79
      // 45: aload 5
      // 47: iload 8
      // 49: iaload
      // 4a: lload 2
      // 4b: ldc2_w 3830229562454641630
      // 4e: lcmp
      // 4f: ifgt 76
      // 52: iflt 71
      // 55: aload 0
      // 56: getfield a/jT.e [F
      // 59: aload 5
      // 5b: iload 8
      // 5d: iaload
      // 5e: aload 7
      // 60: iload 8
      // 62: faload
      // 63: fastore
      // 64: goto 71
      // 67: ldc2_w -8931416566009708956
      // 6a: lload 2
      // 6b: invokedynamic Õ (Ljava/lang/Object;JJ)La/Pl; bsm=a/jT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 70: athrow
      // 71: iinc 8 1
      // 74: iload 6
      // 76: ifeq 3d
      // 79: ldc2_w -216456976759934192
      // 7c: lload 2
      // 7d: lcmp
      // 7e: ifgt 45
      // 81: return
      // try (38 -> 55): 56 a/Pl
   }

   static {
      a();
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int e(long var0, long var2) {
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
         case 0 -> 58;
         case 1 -> 40;
         case 2 -> 36;
         case 3 -> 34;
         case 4 -> 48;
         case 5 -> 38;
         case 6 -> 0;
         case 7 -> 61;
         case 8 -> 43;
         case 9 -> 12;
         case 10 -> 63;
         case 11 -> 1;
         case 12 -> 46;
         case 13 -> 49;
         case 14 -> 23;
         case 15 -> 25;
         case 16 -> 8;
         case 17 -> 30;
         case 18 -> 19;
         case 19 -> 35;
         case 20 -> 56;
         case 21 -> 59;
         case 22 -> 42;
         case 23 -> 32;
         case 24 -> 18;
         case 25 -> 27;
         case 26 -> 14;
         case 27 -> 45;
         case 28 -> 17;
         case 29 -> 39;
         case 30 -> 9;
         case 31 -> 33;
         case 32 -> 3;
         case 33 -> 37;
         case 34 -> 53;
         case 35 -> 26;
         case 36 -> 24;
         case 37 -> 6;
         case 38 -> 7;
         case 39 -> 28;
         case 40 -> 60;
         case 41 -> 4;
         case 42 -> 15;
         case 43 -> 16;
         case 44 -> 20;
         case 45 -> 50;
         case 46 -> 51;
         case 47 -> 22;
         case 48 -> 55;
         case 49 -> 52;
         case 50 -> 13;
         case 51 -> 41;
         case 52 -> 21;
         case 53 -> 5;
         case 54 -> 47;
         case 55 -> 57;
         case 56 -> 11;
         case 57 -> 44;
         case 58 -> 54;
         case 59 -> 29;
         case 60 -> 62;
         case 61 -> 10;
         case 62 -> 2;
         default -> 31;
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
      b[0] = "lpy\u0013";
      b[1] = "\n<b\r";
      b[2] = "KA3y";
      b[3] = int.class;
      c[3] = "java/lang/Integer";
      b[4] = "Iho1\u001bnBg~~z`Ilz$";
      b[5] = "XU\u0017b\u0015eJJ\u000e\u0007\u0002_\u000e_\u00116Z4M\u0005\bjkf\\T@6\u0000%\u0006M\u001c\u0007";
      b[6] = "5z\u0016\u0015\u000e?w6@\f>+\f0M\b\u0000rogC\u001dON";
      b[7] = "@!\u0017\u000b&\t\u0002mA\u0012\u0016\u0005ykL\u0016(D\u001a<B\u0003gx";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, jT.class.getClassLoader());
            b[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field c(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field d(Class var0, String var1, Class var2) {
      Field var3 = c(var0, var1, var2);
      if (var3 != null) {
         return var3;
      }

      Class[] var4 = var0.getInterfaces();
      if (var4 != null) {
         for (int var5 = 0; var5 < var4.length; var5++) {
            var3 = d(var4[var5], var1, var2);
            if (var3 != null) {
               return var3;
            }
         }
      }

      return null;
   }

   private static Field g(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = c[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = c(var12, var10, var11);
         if (var13 != null) {
            b[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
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
            var12 = f(341551523853107L, 0L);
         }
      }
   }

   private static Method c(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method d(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = c(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      }

      Class[] var6 = var0.getInterfaces();
      if (var6 != null) {
         for (int var7 = 0; var7 < var6.length; var7++) {
            var5 = d(var6[var7], var1, var2, var3, var4);
            if (var5 != null) {
               return var5;
            }
         }
      }

      return null;
   }

   private static Method h(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = c[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
         var15 = f(Long.parseLong(var6.substring(var12, var17), 36), 0L);
         if (var16 < var13) {
            var14[var16] = var15;
         }

         var12 = var17 + 1;
      }

      Class var23 = var8;

      while (true) {
         Method var26 = c(var23, var10, var15, var13, var14);
         if (var26 != null) {
            b[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(341551523853107L, 0L);
            break;
         }
      }

      var23 = var8;

      while (true) {
         Class[] var27;
         if ((var27 = var23.getInterfaces()) != null) {
            for (int var18 = 0; var18 < var27.length; var18++) {
               Method var19 = d(var27[var18], var10, var15, var13, var14);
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
            var23 = f(341551523853107L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'H' && var8 != 'F' && var8 != 246 && var8 != 'r') {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 235) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 213) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'H') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'F') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 246) {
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

   private static Object b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = b(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/jT" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
