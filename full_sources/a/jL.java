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

public class jL extends jb {
   private double[] S;
   private static final long a = odd.xc(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[7];
   private static final String[] c = new String[7];

   public jL() {
      long var1 = a ^ 4206026824356L;
      long var3 = var1 ^ 28082062015103L;
      super(var3);
      this.S = new double[this.J(new Object[0]) + 1];
   }

   public double c(long var1) {
      long var3 = a ^ 139443285689973L;
      long var5 = var3 ^ 53698916441862L;
      Object[] var10004 = new Object[]{null, var5};
      var10004[0] = var1;
      int var7 = this.W(var10004);

      try {
         if (var7 < 0) {
            return 0.0;
         }
      } catch (Pl var8) {
         throw b<"E">(var8, -9157649092259744821L, var3);
      }

      return this.S[var7];
   }

   public void s(long param1, double param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/jL.a J
      // 03: ldc2_w 111042548325318
      // 06: lxor
      // 07: lstore 5
      // 09: lload 5
      // 0b: dup2
      // 0c: ldc2_w 72276837711694
      // 0f: lxor
      // 10: lstore 7
      // 12: dup2
      // 13: ldc2_w 47255125066421
      // 16: lxor
      // 17: lstore 9
      // 19: dup2
      // 1a: ldc2_w 60574214670268
      // 1d: lxor
      // 1e: lstore 11
      // 20: pop2
      // 21: ldc2_w -2496474506420884504
      // 24: lload 5
      // 26: invokedynamic E (JJ)I bsm=a/jL.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b: istore 13
      // 2d: iload 13
      // 2f: aload 0
      // 30: lload 1
      // 31: lload 9
      // 33: bipush 2
      // 34: anewarray 25
      // 37: dup_x2
      // 38: dup_x2
      // 39: pop
      // 3a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3d: bipush 1
      // 3e: swap
      // 3f: aastore
      // 40: dup_x2
      // 41: dup_x2
      // 42: pop
      // 43: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 46: bipush 0
      // 47: swap
      // 48: aastore
      // 49: invokevirtual a/jL.W ([Ljava/lang/Object;)I
      // 4c: istore 14
      // 4e: ifne c3
      // 51: iload 14
      // 53: iflt 7b
      // 56: goto 64
      // 59: ldc2_w -2496572508983349640
      // 5c: lload 5
      // 5e: invokedynamic E (Ljava/lang/Object;JJ)La/Pl; bsm=a/jL.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 63: athrow
      // 64: aload 0
      // 65: getfield a/jL.S [D
      // 68: iload 14
      // 6a: dup2
      // 6b: daload
      // 6c: dload 3
      // 6d: dadd
      // 6e: dastore
      // 6f: return
      // 70: ldc2_w -2496572508983349640
      // 73: lload 5
      // 75: invokedynamic E (Ljava/lang/Object;JJ)La/Pl; bsm=a/jL.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7a: athrow
      // 7b: iload 14
      // 7d: bipush -1
      // 7e: ixor
      // 7f: istore 14
      // 81: aload 0
      // 82: lload 7
      // 84: iload 14
      // 86: lload 1
      // 87: bipush 3
      // 88: anewarray 25
      // 8b: dup_x2
      // 8c: dup_x2
      // 8d: pop
      // 8e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 91: bipush 2
      // 92: swap
      // 93: aastore
      // 94: dup_x1
      // 95: swap
      // 96: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 99: bipush 1
      // 9a: swap
      // 9b: aastore
      // 9c: dup_x2
      // 9d: dup_x2
      // 9e: pop
      // 9f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // a2: bipush 0
      // a3: swap
      // a4: aastore
      // a5: invokevirtual a/jL.P ([Ljava/lang/Object;)V
      // a8: aload 0
      // a9: getfield a/jL.S [D
      // ac: iload 14
      // ae: dload 3
      // af: dastore
      // b0: aload 0
      // b1: lload 11
      // b3: bipush 1
      // b4: anewarray 25
      // b7: dup_x2
      // b8: dup_x2
      // b9: pop
      // ba: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // bd: bipush 0
      // be: swap
      // bf: aastore
      // c0: invokevirtual a/jL.S ([Ljava/lang/Object;)V
      // c3: return
      // try (44 -> 47): 48 a/Pl
      // try (45 -> 61): 61 a/Pl
   }

   public void M() {
      long var1 = a ^ 91079197032263L;
      long var3 = var1 ^ 75589304549081L;
      this.a(new Object[]{var3});
   }

   @Override
   void x(Object[] var1) {
      int var2 = (Integer)var1[1];
      int var3 = (Integer)var1[0];
      this.S[var2] = this.S[var3];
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
      // 0c: bipush 2
      // 0d: aaload
      // 0e: checkcast [I
      // 11: astore 2
      // 12: dup
      // 13: bipush 0
      // 14: aaload
      // 15: checkcast java/lang/Long
      // 18: invokevirtual java/lang/Long.longValue ()J
      // 1b: lstore 4
      // 1d: pop
      // 1e: aload 0
      // 1f: getfield a/jL.S [D
      // 22: astore 7
      // 24: aload 0
      // 25: iload 3
      // 26: bipush 1
      // 27: iadd
      // 28: newarray 7
      // 2a: putfield a/jL.S [D
      // 2d: ldc2_w -8931263836144028993
      // 30: lload 4
      // 32: invokedynamic E (JJ)I bsm=a/jL.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: bipush 0
      // 38: istore 8
      // 3a: istore 6
      // 3c: iload 8
      // 3e: aload 7
      // 40: arraylength
      // 41: if_icmpge 76
      // 44: aload 2
      // 45: iload 8
      // 47: iaload
      // 48: lconst_1
      // 49: lload 4
      // 4b: lcmp
      // 4c: ifge 73
      // 4f: iflt 6e
      // 52: aload 0
      // 53: getfield a/jL.S [D
      // 56: aload 2
      // 57: iload 8
      // 59: iaload
      // 5a: aload 7
      // 5c: iload 8
      // 5e: daload
      // 5f: dastore
      // 60: goto 6e
      // 63: ldc2_w -8931447360141396177
      // 66: lload 4
      // 68: invokedynamic E (Ljava/lang/Object;JJ)La/Pl; bsm=a/jL.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6d: athrow
      // 6e: iinc 8 1
      // 71: iload 6
      // 73: ifeq 3c
      // 76: ldc2_w -715642882590382985
      // 79: lload 4
      // 7b: lcmp
      // 7c: ifgt 44
      // 7f: return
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
         case 0 -> 54;
         case 1 -> 2;
         case 2 -> 3;
         case 3 -> 33;
         case 4 -> 20;
         case 5 -> 40;
         case 6 -> 38;
         case 7 -> 0;
         case 8 -> 59;
         case 9 -> 9;
         case 10 -> 13;
         case 11 -> 22;
         case 12 -> 43;
         case 13 -> 61;
         case 14 -> 53;
         case 15 -> 36;
         case 16 -> 35;
         case 17 -> 34;
         case 18 -> 30;
         case 19 -> 24;
         case 20 -> 21;
         case 21 -> 10;
         case 22 -> 12;
         case 23 -> 26;
         case 24 -> 58;
         case 25 -> 45;
         case 26 -> 25;
         case 27 -> 8;
         case 28 -> 14;
         case 29 -> 39;
         case 30 -> 46;
         case 31 -> 37;
         case 32 -> 50;
         case 33 -> 23;
         case 34 -> 5;
         case 35 -> 44;
         case 36 -> 11;
         case 37 -> 18;
         case 38 -> 55;
         case 39 -> 62;
         case 40 -> 51;
         case 41 -> 31;
         case 42 -> 57;
         case 43 -> 1;
         case 44 -> 28;
         case 45 -> 52;
         case 46 -> 47;
         case 47 -> 32;
         case 48 -> 6;
         case 49 -> 17;
         case 50 -> 41;
         case 51 -> 27;
         case 52 -> 49;
         case 53 -> 42;
         case 54 -> 19;
         case 55 -> 15;
         case 56 -> 48;
         case 57 -> 63;
         case 58 -> 56;
         case 59 -> 29;
         case 60 -> 4;
         case 61 -> 60;
         case 62 -> 7;
         default -> 16;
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
      b[0] = "\rn\u0005V";
      b[1] = "dU\u0007x";
      b[2] = "b>\u000e\n";
      b[3] = int.class;
      c[3] = "java/lang/Integer";
      b[4] = "O's!\u001b\u000fD(bnz\u0001O#f4";
      b[5] = " |O\\>o,k~VTm<*\u0011Gi`+z~C&-!nCN1}N";
      b[6] = "xp\u000br7?<)\u0011mIrA.\u0012r4e;rCc0\u000f";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, jL.class.getClassLoader());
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
            var12 = f(284635124577689L, 0L);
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
            var23 = f(284635124577689L, 0L);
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
            var23 = f(284635124577689L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'k' && var8 != 'e' && var8 != 'b' && var8 != '$') {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 229) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'E') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'k') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'e') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'b') {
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
         throw new RuntimeException("a/jL" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
