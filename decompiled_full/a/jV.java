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

public class jV extends jb {
   private final int y;
   private int[] A;
   private static final long a = odd.zc(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[7];
   private static final String[] c = new String[7];

   public jV(int var1, int var2) {
      long var3 = a ^ 14314255869429L;
      long var10001 = var3 ^ 116164917678212L;
      int var5 = (int)((var3 ^ 116164917678212L) >>> 48);
      int var6 = (int)((var3 ^ 116164917678212L) << 16 >>> 48);
      int var7 = (int)(var10001 << 32 >>> 32);
      super(var1, (char)var5, (char)var6, var7);
      this.y = var2;
      this.A = new int[this.J(new Object[0]) + 1];
   }

   public int r(long param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/jV.a J
      // 03: ldc2_w 60440621900887
      // 06: lxor
      // 07: lstore 3
      // 08: lload 3
      // 09: dup2
      // 0a: ldc2_w 74192778219364
      // 0d: lxor
      // 0e: lstore 5
      // 10: pop2
      // 11: ldc2_w -8031054544079562715
      // 14: lload 3
      // 15: invokedynamic À (JJ)I bsm=a/jV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a: aload 0
      // 1b: lload 1
      // 1c: lload 5
      // 1e: bipush 2
      // 1f: anewarray 29
      // 22: dup_x2
      // 23: dup_x2
      // 24: pop
      // 25: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 28: bipush 1
      // 29: swap
      // 2a: aastore
      // 2b: dup_x2
      // 2c: dup_x2
      // 2d: pop
      // 2e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 31: bipush 0
      // 32: swap
      // 33: aastore
      // 34: invokevirtual a/jV.W ([Ljava/lang/Object;)I
      // 37: istore 8
      // 39: istore 7
      // 3b: iload 8
      // 3d: iload 7
      // 3f: ifne 63
      // 42: ifge 66
      // 45: goto 52
      // 48: ldc2_w -8031271686599872503
      // 4b: lload 3
      // 4c: invokedynamic À (Ljava/lang/Object;JJ)La/Pl; bsm=a/jV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51: athrow
      // 52: aload 0
      // 53: getfield a/jV.y I
      // 56: goto 63
      // 59: ldc2_w -8031271686599872503
      // 5c: lload 3
      // 5d: invokedynamic À (Ljava/lang/Object;JJ)La/Pl; bsm=a/jV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 62: athrow
      // 63: goto 6d
      // 66: aload 0
      // 67: getfield a/jV.A [I
      // 6a: iload 8
      // 6c: iaload
      // 6d: ireturn
      // try (35 -> 39): 40 a/Pl
      // try (38 -> 46): 47 a/Pl
   }

   public int g(long var1, int var3) {
      long var4 = a ^ 122387172840536L;
      long var6 = var4 ^ 124843958190736L;
      long var8 = var4 ^ 29469046407019L;
      long var10 = var4 ^ 7837048060514L;
      int var12 = b<"À">(-6880181064193284054L, var4);
      int var10000 = var12;
      Object[] var10005 = new Object[]{null, var8};
      var10005[0] = var1;
      int var13 = this.W(var10005);

      label27: {
         try {
            if (var10000 != 0) {
               return this.y;
            }

            if (var13 >= 0) {
               break label27;
            }
         } catch (Pl var15) {
            throw b<"À">(var15, -6880258586451787770L, var4);
         }

         var13 = ~var13;
         var10005 = new Object[]{null, null, var1};
         var10005[1] = var13;
         var10005[0] = var6;
         this.P(var10005);
         this.A[var13] = var3;
         this.S(new Object[]{var10});
         return this.y;
      }

      int var14 = this.A[var13];
      this.A[var13] = var3;
      return var14;
   }

   public void H() {
      long var1 = a ^ 107577417431502L;
      long var3 = var1 ^ 83805748759056L;
      this.a(new Object[]{var3});
   }

   @Override
   void x(Object[] var1) {
      int var2 = (Integer)var1[0];
      int var3 = (Integer)var1[1];
      this.A[var3] = this.A[var2];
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
      // 02: bipush 1
      // 03: aaload
      // 04: checkcast java/lang/Integer
      // 07: invokevirtual java/lang/Integer.intValue ()I
      // 0a: istore 3
      // 0b: dup
      // 0c: bipush 0
      // 0d: aaload
      // 0e: checkcast java/lang/Long
      // 11: invokevirtual java/lang/Long.longValue ()J
      // 14: lstore 4
      // 16: dup
      // 17: bipush 2
      // 18: aaload
      // 19: checkcast [I
      // 1c: astore 2
      // 1d: pop
      // 1e: aload 0
      // 1f: getfield a/jV.A [I
      // 22: astore 7
      // 24: ldc2_w -8931231226992669533
      // 27: lload 4
      // 29: invokedynamic À (JJ)I bsm=a/jV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e: aload 0
      // 2f: iload 3
      // 30: bipush 1
      // 31: iadd
      // 32: newarray 10
      // 34: putfield a/jV.A [I
      // 37: istore 6
      // 39: bipush 0
      // 3a: istore 8
      // 3c: iload 8
      // 3e: aload 7
      // 40: arraylength
      // 41: if_icmpge 90
      // 44: aload 2
      // 45: iload 6
      // 47: lload 4
      // 49: lconst_0
      // 4a: lcmp
      // 4b: ifle 82
      // 4e: ifne 7e
      // 51: iload 8
      // 53: iaload
      // 54: lload 4
      // 56: lconst_0
      // 57: lcmp
      // 58: iflt 8d
      // 5b: iflt 88
      // 5e: goto 6c
      // 61: ldc2_w -8931445075264674673
      // 64: lload 4
      // 66: invokedynamic À (Ljava/lang/Object;JJ)La/Pl; bsm=a/jV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6b: athrow
      // 6c: aload 0
      // 6d: getfield a/jV.A [I
      // 70: goto 7e
      // 73: ldc2_w -8931445075264674673
      // 76: lload 4
      // 78: invokedynamic À (Ljava/lang/Object;JJ)La/Pl; bsm=a/jV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7d: athrow
      // 7e: aload 2
      // 7f: iload 8
      // 81: iaload
      // 82: aload 7
      // 84: iload 8
      // 86: iaload
      // 87: iastore
      // 88: iinc 8 1
      // 8b: iload 6
      // 8d: ifeq 3c
      // 90: lload 4
      // 92: lconst_0
      // 93: lcmp
      // 94: iflt 44
      // 97: return
      // try (38 -> 52): 53 a/Pl
      // try (45 -> 59): 60 a/Pl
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
         case 0 -> 37;
         case 1 -> 42;
         case 2 -> 16;
         case 3 -> 60;
         case 4 -> 21;
         case 5 -> 17;
         case 6 -> 24;
         case 7 -> 53;
         case 8 -> 23;
         case 9 -> 0;
         case 10 -> 48;
         case 11 -> 46;
         case 12 -> 38;
         case 13 -> 54;
         case 14 -> 55;
         case 15 -> 45;
         case 16 -> 5;
         case 17 -> 36;
         case 18 -> 13;
         case 19 -> 2;
         case 20 -> 56;
         case 21 -> 51;
         case 22 -> 12;
         case 23 -> 9;
         case 24 -> 58;
         case 25 -> 4;
         case 26 -> 20;
         case 27 -> 31;
         case 28 -> 27;
         case 29 -> 41;
         case 30 -> 19;
         case 31 -> 59;
         case 32 -> 40;
         case 33 -> 62;
         case 34 -> 30;
         case 35 -> 18;
         case 36 -> 14;
         case 37 -> 33;
         case 38 -> 50;
         case 39 -> 61;
         case 40 -> 3;
         case 41 -> 25;
         case 42 -> 11;
         case 43 -> 6;
         case 44 -> 47;
         case 45 -> 15;
         case 46 -> 29;
         case 47 -> 34;
         case 48 -> 32;
         case 49 -> 22;
         case 50 -> 1;
         case 51 -> 8;
         case 52 -> 39;
         case 53 -> 7;
         case 54 -> 35;
         case 55 -> 49;
         case 56 -> 63;
         case 57 -> 10;
         case 58 -> 26;
         case 59 -> 57;
         case 60 -> 44;
         case 61 -> 43;
         case 62 -> 52;
         default -> 28;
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
      b[0] = "s\u0001?M";
      b[1] = "SV%Z";
      b[2] = "i\u007f\u000fA";
      b[3] = int.class;
      c[3] = "java/lang/Integer";
      b[4] = "a'\rpz\u0013j(\u001c?\u001b\u001da#\u0018e";
      b[5] = "bo`PF\b\"<25Lg-?eIX\u0019-1e5Z\u0007i##KZ\ti_";
      b[6] = "\tW;fz@@R-k\u0003\\0\u000egh`@\\D4r~!";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, jV.class.getClassLoader());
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
            var12 = f(291221891740175L, 0L);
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
            var23 = f(291221891740175L, 0L);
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
            var23 = f(291221891740175L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 251 && var8 != 'b' && var8 != 248 && var8 != 231) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 245) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 192) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 251) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'b') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 248) {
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
         throw new RuntimeException("a/jV" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
