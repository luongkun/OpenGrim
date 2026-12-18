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

class VQ extends Vb {
   final qD this$0;
   private static final long a = odd.QL(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[20];
   private static final String[] c = new String[20];

   private VQ(qD var1) {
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
      // 00: getstatic a/VQ.a J
      // 03: ldc2_w 39910167206947
      // 06: lxor
      // 07: lstore 1
      // 08: lload 1
      // 09: dup2
      // 0a: ldc2_w 63327902226809
      // 0d: lxor
      // 0e: lstore 3
      // 0f: pop2
      // 10: ldc2_w 4968047562084509141
      // 13: lload 1
      // 14: invokedynamic É (JJ)[I bsm=a/VQ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19: astore 5
      // 1b: aload 5
      // 1d: aload 0
      // 1e: getfield a/VQ.this$0 La/qD;
      // 21: ldc2_w 4968889747338977844
      // 24: lload 1
      // 25: invokedynamic E (Ljava/lang/Object;JJ)La/Le; bsm=a/VQ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a: astore 6
      // 2c: ifnull 98
      // 2f: aload 0
      // 30: getfield a/VQ.this$0 La/qD;
      // 33: ldc2_w 4969092944981593206
      // 36: lload 1
      // 37: invokedynamic Ï (Ljava/lang/Object;JJ)La/f; bsm=a/VQ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c: ifnull 70
      // 3f: goto 4c
      // 42: ldc2_w 4968230121639981294
      // 45: lload 1
      // 46: invokedynamic É (Ljava/lang/Object;JJ)La/Pl; bsm=a/VQ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b: athrow
      // 4c: aload 6
      // 4e: aload 5
      // 50: ifnull b4
      // 53: goto 60
      // 56: ldc2_w 4968230121639981294
      // 59: lload 1
      // 5a: invokedynamic É (Ljava/lang/Object;JJ)La/Pl; bsm=a/VQ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f: athrow
      // 60: ifnonnull 9a
      // 63: goto 70
      // 66: ldc2_w 4968230121639981294
      // 69: lload 1
      // 6a: invokedynamic É (Ljava/lang/Object;JJ)La/Pl; bsm=a/VQ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6f: athrow
      // 70: aload 0
      // 71: getfield a/VQ.this$0 La/qD;
      // 74: lload 3
      // 75: bipush 1
      // 76: anewarray 66
      // 79: dup_x2
      // 7a: dup_x2
      // 7b: pop
      // 7c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 7f: bipush 0
      // 80: swap
      // 81: aastore
      // 82: ldc2_w 4968948416174910624
      // 85: lload 1
      // 86: invokedynamic Ï (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/VQ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8b: goto 98
      // 8e: ldc2_w 4968230121639981294
      // 91: lload 1
      // 92: invokedynamic É (Ljava/lang/Object;JJ)La/Pl; bsm=a/VQ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 97: athrow
      // 98: bipush 0
      // 99: ireturn
      // 9a: aload 0
      // 9b: getfield a/VQ.this$0 La/qD;
      // 9e: aload 6
      // a0: ldc2_w 4969047306106368761
      // a3: lload 1
      // a4: invokedynamic Ï (Ljava/lang/Object;JJ)F bsm=a/VQ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a9: ldc2_w 4968111204731745566
      // ac: lload 1
      // ad: invokedynamic x (Ljava/lang/Object;FJJ)V bsm=a/VQ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b2: aload 6
      // b4: ldc2_w 4968298968180588603
      // b7: lload 1
      // b8: invokedynamic Ï (Ljava/lang/Object;JJ)Z bsm=a/VQ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bd: ireturn
      // try (21 -> 28): 29 a/Pl
      // try (22 -> 36): 37 a/Pl
      // try (33 -> 42): 43 a/Pl
      // try (41 -> 62): 63 a/Pl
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
         case 0 -> 50;
         case 1 -> 51;
         case 2 -> 32;
         case 3 -> 34;
         case 4 -> 12;
         case 5 -> 55;
         case 6 -> 6;
         case 7 -> 46;
         case 8 -> 30;
         case 9 -> 59;
         case 10 -> 61;
         case 11 -> 63;
         case 12 -> 21;
         case 13 -> 53;
         case 14 -> 38;
         case 15 -> 20;
         case 16 -> 24;
         case 17 -> 0;
         case 18 -> 23;
         case 19 -> 39;
         case 20 -> 57;
         case 21 -> 10;
         case 22 -> 40;
         case 23 -> 47;
         case 24 -> 3;
         case 25 -> 9;
         case 26 -> 49;
         case 27 -> 26;
         case 28 -> 48;
         case 29 -> 29;
         case 30 -> 19;
         case 31 -> 17;
         case 32 -> 60;
         case 33 -> 62;
         case 34 -> 52;
         case 35 -> 44;
         case 36 -> 8;
         case 37 -> 28;
         case 38 -> 4;
         case 39 -> 31;
         case 40 -> 27;
         case 41 -> 37;
         case 42 -> 33;
         case 43 -> 58;
         case 44 -> 54;
         case 45 -> 18;
         case 46 -> 25;
         case 47 -> 43;
         case 48 -> 56;
         case 49 -> 42;
         case 50 -> 7;
         case 51 -> 11;
         case 52 -> 45;
         case 53 -> 15;
         case 54 -> 1;
         case 55 -> 13;
         case 56 -> 41;
         case 57 -> 22;
         case 58 -> 14;
         case 59 -> 36;
         case 60 -> 5;
         case 61 -> 35;
         case 62 -> 2;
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

   private static void b() {
      b[0] = "I\tm^";
      b[1] = boolean.class;
      c[1] = "java/lang/Boolean";
      b[2] = "2\u0016\rs";
      b[3] = float.class;
      c[3] = "java/lang/Float";
      b[4] = ",<kq";
      b[5] = "gT";
      b[6] = "Eq~X";
      b[7] = ">[\u0010<";
      b[8] = "(loV\u0013\u0018]LdY\u0002W<BoR\u0006\rH";
      b[9] = void.class;
      c[9] = "java/lang/Void";
      b[10] = "\u001d\u000f\\";
      b[11] = "-\u0003/\u0001\r/&\f>Nl!-\u0007:\u0014";
      b[12] = "ei`\u000f.j&,~\u0015G\u0013d\u0014%\u0004w3!w!\u000f'7";
      b[13] = " LCNUqsP\u0004L-]\u001a\u0007D\u0005R?vV\u0007LP\u000f";
      b[14] = "ybz{:%z}.\u0015\u001e\u001e8epvac<?~\u0015";
      b[15] = "RD\u0014%\u000bkUBA4iyn\u0004A,\u000bpS\u0000W2\u000f\u0010STN,\t-WBP(i";
      b[16] = "%\u0017YIK\u001afRGS\"e\u001cWY\u0012L\u001fa\u0012\u001aFP#\"\u0011DM[S,[Y@\"";
      b[17] = "\u000fl(C|$L)6Y\u0015]\b\u0011jL/sQ*iS{";
      b[18] = "\u001a>.w\u0019_Y{0mp\u001f#|=p\u000e\u0018A9l}\u0000f";
      b[19] = "~5c_,l}*71\u0007Wy1iQ64}:9UK";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, VQ.class.getClassLoader());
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
            var12 = f(826113062413287L, 0L);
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
            var23 = f(826113062413287L, 0L);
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
            var23 = f(826113062413287L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'E' && var8 != 'x' && var8 != 231 && var8 != 224) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 207) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 201) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'E') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'x') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 231) {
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
         throw new RuntimeException("a/VQ" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
