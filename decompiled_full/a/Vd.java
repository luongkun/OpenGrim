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

class Vd extends Vb {
   final IH this$0;
   private static final long a = odd.NL(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[23];
   private static final String[] c = new String[23];

   private Vd(IH var1) {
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
      // 00: getstatic a/Vd.a J
      // 03: ldc2_w 6355379267190
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 4968221243241715642
      // 0b: lload 1
      // 0c: invokedynamic Ä (JJ)[I bsm=a/Vd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 0
      // 12: getfield a/Vd.this$0 La/IH;
      // 15: ldc2_w 4968961581334915149
      // 18: lload 1
      // 19: invokedynamic ñ (Ljava/lang/Object;JJ)La/Le; bsm=a/Vd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e: astore 4
      // 20: astore 3
      // 21: aload 4
      // 23: ifnull 43
      // 26: aload 0
      // 27: getfield a/Vd.this$0 La/IH;
      // 2a: ldc2_w 4968245202153856947
      // 2d: lload 1
      // 2e: invokedynamic É (Ljava/lang/Object;JJ)La/OB; bsm=a/Vd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33: ifnonnull 4f
      // 36: goto 43
      // 39: ldc2_w 4968670771284974638
      // 3c: lload 1
      // 3d: invokedynamic Ä (Ljava/lang/Object;JJ)La/Pl; bsm=a/Vd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42: athrow
      // 43: bipush 0
      // 44: ireturn
      // 45: ldc2_w 4968670771284974638
      // 48: lload 1
      // 49: invokedynamic Ä (Ljava/lang/Object;JJ)La/Pl; bsm=a/Vd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e: athrow
      // 4f: aload 4
      // 51: ldc2_w 4968870895430559411
      // 54: lload 1
      // 55: invokedynamic É (Ljava/lang/Object;JJ)F bsm=a/Vd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a: fstore 5
      // 5c: bipush 0
      // 5d: istore 6
      // 5f: iload 6
      // 61: aload 0
      // 62: getfield a/Vd.this$0 La/IH;
      // 65: ldc2_w 4969131052219408144
      // 68: lload 1
      // 69: invokedynamic É (Ljava/lang/Object;JJ)I bsm=a/Vd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6e: if_icmpge ae
      // 71: aload 0
      // 72: getfield a/Vd.this$0 La/IH;
      // 75: iload 6
      // 77: ldc2_w 4968636045925122236
      // 7a: lload 1
      // 7b: invokedynamic É (Ljava/lang/Object;IJJ)La/OB; bsm=a/Vd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 80: ldc2_w 4969077820122062947
      // 83: lload 1
      // 84: invokedynamic É (Ljava/lang/Object;JJ)La/Pk; bsm=a/Vd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 89: fload 5
      // 8b: fconst_0
      // 8c: fconst_1
      // 8d: invokestatic java/lang/Math.clamp (FFF)F
      // 90: fconst_0
      // 91: fconst_0
      // 92: fconst_0
      // 93: ldc 0.5
      // 95: ldc 0.5
      // 97: fload 5
      // 99: fmul
      // 9a: fadd
      // 9b: invokestatic java/lang/Math.max (FF)F
      // 9e: ldc2_w 4968068455481842377
      // a1: lload 1
      // a2: invokedynamic É (Ljava/lang/Object;FFFFJJ)V bsm=a/Vd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a7: aload 3
      // a8: iinc 6 1
      // ab: ifnonnull 5f
      // ae: aload 4
      // b0: ldc2_w 4968899626379461721
      // b3: lload 1
      // b4: invokedynamic É (Ljava/lang/Object;JJ)Z bsm=a/Vd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b9: ireturn
      // try (14 -> 22): 23 a/Pl
      // try (16 -> 29): 29 a/Pl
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
         case 0 -> 8;
         case 1 -> 42;
         case 2 -> 32;
         case 3 -> 7;
         case 4 -> 52;
         case 5 -> 11;
         case 6 -> 13;
         case 7 -> 6;
         case 8 -> 36;
         case 9 -> 49;
         case 10 -> 37;
         case 11 -> 27;
         case 12 -> 60;
         case 13 -> 1;
         case 14 -> 38;
         case 15 -> 0;
         case 16 -> 22;
         case 17 -> 62;
         case 18 -> 46;
         case 19 -> 43;
         case 20 -> 41;
         case 21 -> 44;
         case 22 -> 19;
         case 23 -> 2;
         case 24 -> 54;
         case 25 -> 16;
         case 26 -> 53;
         case 27 -> 58;
         case 28 -> 34;
         case 29 -> 15;
         case 30 -> 20;
         case 31 -> 12;
         case 32 -> 40;
         case 33 -> 28;
         case 34 -> 30;
         case 35 -> 61;
         case 36 -> 4;
         case 37 -> 10;
         case 38 -> 63;
         case 39 -> 25;
         case 40 -> 3;
         case 41 -> 9;
         case 42 -> 50;
         case 43 -> 23;
         case 44 -> 51;
         case 45 -> 14;
         case 46 -> 39;
         case 47 -> 35;
         case 48 -> 31;
         case 49 -> 45;
         case 50 -> 5;
         case 51 -> 59;
         case 52 -> 17;
         case 53 -> 56;
         case 54 -> 57;
         case 55 -> 24;
         case 56 -> 48;
         case 57 -> 33;
         case 58 -> 55;
         case 59 -> 29;
         case 60 -> 26;
         case 61 -> 21;
         case 62 -> 47;
         default -> 18;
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
      b[0] = "@7<\u0004";
      b[1] = float.class;
      c[1] = "java/lang/Float";
      b[2] = void.class;
      c[2] = "java/lang/Void";
      b[3] = "%r5a";
      b[4] = "WB\u0007\u0015";
      b[5] = "FB<\u001a";
      b[6] = "xK";
      b[7] = "]2$O";
      b[8] = boolean.class;
      c[8] = "java/lang/Boolean";
      b[9] = int.class;
      c[9] = "java/lang/Integer";
      b[10] = "gYaE";
      b[11] = "V\u00012\b";
      b[12] = "?t+)Hn4{:f)`?p><";
      b[13] = "Qkz\fU\u0019\fc.oT F.zQXRHa/oV\u001d\u000e-<\u001dXR[\u00132R\u001e\u001eHa<\u001dK F.zQXRHa/o\u001dX[}&Q\u001dY\fl@";
      b[14] = "Okh\rno\u001cn/\f\u0007Ju6$\u0014vh\u0013tl\u0019k\u0013";
      b[15] = "n\u000f\u0001${\u000b-\u000b\u0010-\u001d@UQ\n(|\u00020\u0003\u0011qz2";
      b[16] = "\u0006t{U9OUq<TPlE\u0013yU?\f^*?Co\t";
      b[17] = "-/SP&Bk9\u0003UD8\u0011bNV{\u001br'\u0003\u0014.{";
      b[18] = "R\f.j\u007f<\u0001\tik\u00160hUpckp\u000f\u000e+|{@";
      b[19] = "c\u001a\u0019\u0012}9!R\u0014\u000f\u0006<Y\r\bYe.`P\u0000\r\u0006";
      b[20] = "(+n\u0011}Ny&}\f\u0003X\u0017vw\u000by_w>.\u000f31'/x\u0017mQov|]\u0003";
      b[21] = "\u0007Ov\rg?TJ1\f\u000e\u0000=\u0016(\u0004ssZMs\u001bcC\u0007Z!\fu%E\u0012,\u0011\u000e";
      b[22] = "V\u00056Gv+\u0010\u0013fB\u0014^j\u0007dB*n\u0018\t+\u0017\u0014";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, Vd.class.getClassLoader());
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
            var12 = f(853203591399468L, 0L);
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
            var23 = f(853203591399468L, 0L);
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
            var23 = f(853203591399468L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 241 && var8 != 165 && var8 != 170 && var8 != 'C') {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 201) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 196) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 241) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 165) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 170) {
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
         throw new RuntimeException("a/Vd" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
