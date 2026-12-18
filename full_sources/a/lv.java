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

class lv extends Vb {
   final qh this$0;
   private static final long a = odd.nV(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[23];
   private static final String[] c = new String[23];

   private lv(qh var1) {
      Objects.requireNonNull(var1);
      this.this$0 = var1;
      super();
   }

   @Override
   protected boolean Z() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/lv.a J
      // 03: ldc2_w 508016209812
      // 06: lxor
      // 07: lstore 1
      // 08: lload 1
      // 09: dup2
      // 0a: ldc2_w 61949240673787
      // 0d: lxor
      // 0e: lstore 3
      // 0f: pop2
      // 10: ldc2_w 4969035805774239934
      // 13: lload 1
      // 14: invokedynamic d (JJ)I bsm=a/lv.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19: istore 5
      // 1b: aload 0
      // 1c: iload 5
      // 1e: ifeq 4b
      // 21: getfield a/lv.this$0 La/qh;
      // 24: ldc2_w 4968223458864211503
      // 27: lload 1
      // 28: invokedynamic ç (Ljava/lang/Object;JJ)La/cJ; bsm=a/lv.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d: ifnonnull 67
      // 30: goto 3d
      // 33: ldc2_w 4968634569308757871
      // 36: lload 1
      // 37: invokedynamic d (Ljava/lang/Object;JJ)La/Pl; bsm=a/lv.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c: athrow
      // 3d: aload 0
      // 3e: goto 4b
      // 41: ldc2_w 4968634569308757871
      // 44: lload 1
      // 45: invokedynamic d (Ljava/lang/Object;JJ)La/Pl; bsm=a/lv.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a: athrow
      // 4b: getfield a/lv.this$0 La/qh;
      // 4e: lload 3
      // 4f: bipush 1
      // 50: anewarray 60
      // 53: dup_x2
      // 54: dup_x2
      // 55: pop
      // 56: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 59: bipush 0
      // 5a: swap
      // 5b: aastore
      // 5c: ldc2_w 4968945768317125328
      // 5f: lload 1
      // 60: invokedynamic ç (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/lv.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 65: bipush 0
      // 66: ireturn
      // 67: bipush 0
      // 68: istore 6
      // 6a: bipush 0
      // 6b: istore 7
      // 6d: iload 7
      // 6f: aload 0
      // 70: getfield a/lv.this$0 La/qh;
      // 73: ldc2_w 4969017096439774884
      // 76: lload 1
      // 77: invokedynamic R (Ljava/lang/Object;JJ)I bsm=a/lv.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7c: if_icmpge db
      // 7f: aload 0
      // 80: getfield a/lv.this$0 La/qh;
      // 83: ldc2_w 4968296202310701928
      // 86: lload 1
      // 87: invokedynamic R (Ljava/lang/Object;JJ)[La/Le; bsm=a/lv.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8c: iload 7
      // 8e: aaload
      // 8f: astore 8
      // 91: iload 5
      // 93: ifeq d6
      // 96: aload 8
      // 98: ifnull d3
      // 9b: goto a8
      // 9e: ldc2_w 4968634569308757871
      // a1: lload 1
      // a2: invokedynamic d (Ljava/lang/Object;JJ)La/Pl; bsm=a/lv.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a7: athrow
      // a8: aload 0
      // a9: getfield a/lv.this$0 La/qh;
      // ac: ldc2_w 4968702234064720536
      // af: lload 1
      // b0: invokedynamic R (Ljava/lang/Object;JJ)[F bsm=a/lv.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b5: iload 7
      // b7: aload 8
      // b9: ldc2_w 4968847092912175759
      // bc: lload 1
      // bd: invokedynamic ç (Ljava/lang/Object;JJ)F bsm=a/lv.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c2: fastore
      // c3: iload 6
      // c5: aload 8
      // c7: ldc2_w 4969092134745009126
      // ca: lload 1
      // cb: invokedynamic ç (Ljava/lang/Object;JJ)Z bsm=a/lv.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d0: ior
      // d1: istore 6
      // d3: iinc 7 1
      // d6: iload 5
      // d8: ifne 6d
      // db: iload 6
      // dd: ireturn
      // try (14 -> 22): 23 a/Pl
      // try (17 -> 28): 29 a/Pl
      // try (68 -> 72): 73 a/Pl
   }

   static {
      b();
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
         case 0 -> 42;
         case 1 -> 41;
         case 2 -> 37;
         case 3 -> 27;
         case 4 -> 5;
         case 5 -> 63;
         case 6 -> 26;
         case 7 -> 62;
         case 8 -> 10;
         case 9 -> 45;
         case 10 -> 22;
         case 11 -> 13;
         case 12 -> 36;
         case 13 -> 7;
         case 14 -> 25;
         case 15 -> 0;
         case 16 -> 32;
         case 17 -> 59;
         case 18 -> 31;
         case 19 -> 29;
         case 20 -> 33;
         case 21 -> 1;
         case 22 -> 16;
         case 23 -> 11;
         case 24 -> 18;
         case 25 -> 14;
         case 26 -> 56;
         case 27 -> 52;
         case 28 -> 40;
         case 29 -> 20;
         case 30 -> 39;
         case 31 -> 6;
         case 32 -> 34;
         case 33 -> 8;
         case 34 -> 4;
         case 35 -> 46;
         case 36 -> 3;
         case 37 -> 12;
         case 38 -> 24;
         case 39 -> 30;
         case 40 -> 49;
         case 41 -> 61;
         case 42 -> 58;
         case 43 -> 48;
         case 44 -> 28;
         case 45 -> 9;
         case 46 -> 19;
         case 47 -> 50;
         case 48 -> 47;
         case 49 -> 51;
         case 50 -> 35;
         case 51 -> 60;
         case 52 -> 38;
         case 53 -> 23;
         case 54 -> 44;
         case 55 -> 21;
         case 56 -> 17;
         case 57 -> 53;
         case 58 -> 55;
         case 59 -> 2;
         case 60 -> 54;
         case 61 -> 57;
         case 62 -> 15;
         default -> 43;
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

   private static void b() {
      b[0] = ".t\u0003`";
      b[1] = "\u0003X,8\u0003\u0018c";
      b[2] = "\u0007q$\t";
      b[3] = boolean.class;
      c[3] = "java/lang/Boolean";
      b[4] = "<\u0016Ot";
      b[5] = int.class;
      c[5] = "java/lang/Integer";
      b[6] = "}]/jl\u0014\b}$e}[is/ny\u0001\u001d";
      b[7] = void.class;
      c[7] = "java/lang/Void";
      b[8] = "r#-\u0000";
      b[9] = "\u0011\u000f";
      b[10] = ".#<u";
      b[11] = "|t\u001as";
      b[12] = float.class;
      c[12] = "java/lang/Float";
      b[13] = "iPX\r(!b_IBI/iTM\u0018";
      b[14] = "&D)&Yi\"\u00031\u0016m@LG&t\u0011i#\u0011vi\u0012";
      b[15] = "z.\u001b\u0016T#~i\u0003&aO+$\u0007Z\u001c=lnG\u001a&";
      b[16] = "^OX*1HZ\b@\u001a\u0005u4NL! Z_\u001b\\ax";
      b[17] = ",GN\"+\u0002(\u0000V\u0012\u0005nz\u0005\u0016\u007f5\u000e+\u0005\u0010+YSx\rTy&\u000f=\u0016\u0015\u0012";
      b[18] = "k\u007fd7!0c'w{COR$'d{l-rjs(\f";
      b[19] = ":\u001fx)\u000b!}\u0017\"'wQ\u0004\u001d1\"\u0014`oH!bL\u001e";
      b[20] = "}0J\u0017h+ywR'\\)\u00174I\u001cv%e5G\\}";
      b[21] = "o%.\u000f_8kr)\u000e/oP\"iJOg`qsFF\u0006o`hVN6<zd_/";
      b[22] = "\"\u000e\n+4T*V\u0019gV$\u001b_\u000e~-\u0007*\u0013\u0016-6h";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, lv.class.getClassLoader());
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
            var12 = f(981088484492883L, 0L);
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
            var23 = f(981088484492883L, 0L);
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
            var23 = f(981088484492883L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'R' && var8 != 249 && var8 != 'D' && var8 != 'T') {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 231) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'd') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'R') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 249) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'D') {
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

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/lv" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
