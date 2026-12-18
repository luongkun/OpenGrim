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

class l8 extends Vb {
   final Il this$0;
   private static final long a = odd.BX(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[23];
   private static final String[] c = new String[23];

   private l8(Il var1) {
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
      // 000: getstatic a/l8.a J
      // 003: ldc2_w 54560095528172
      // 006: lxor
      // 007: lstore 1
      // 008: lload 1
      // 009: dup2
      // 00a: ldc2_w 89408843799891
      // 00d: lxor
      // 00e: lstore 3
      // 00f: dup2
      // 010: ldc2_w 12753974311062
      // 013: lxor
      // 014: lstore 5
      // 016: pop2
      // 017: ldc2_w 4968081014597640918
      // 01a: lload 1
      // 01b: invokedynamic V (JJ)I bsm=a/l8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 020: aload 0
      // 021: getfield a/l8.this$0 La/Il;
      // 024: ldc2_w 4968176297623870803
      // 027: lload 1
      // 028: invokedynamic K (Ljava/lang/Object;JJ)La/Le; bsm=a/l8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02d: astore 8
      // 02f: istore 7
      // 031: aload 0
      // 032: iload 7
      // 034: ifeq 061
      // 037: getfield a/l8.this$0 La/Il;
      // 03a: ldc2_w 4968269474620487522
      // 03d: lload 1
      // 03e: invokedynamic z (Ljava/lang/Object;JJ)La/cJ; bsm=a/l8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 043: ifnonnull 07e
      // 046: goto 053
      // 049: ldc2_w 4969076057538728543
      // 04c: lload 1
      // 04d: invokedynamic V (Ljava/lang/Object;JJ)La/Pl; bsm=a/l8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 052: athrow
      // 053: aload 0
      // 054: goto 061
      // 057: ldc2_w 4969076057538728543
      // 05a: lload 1
      // 05b: invokedynamic V (Ljava/lang/Object;JJ)La/Pl; bsm=a/l8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 060: athrow
      // 061: getfield a/l8.this$0 La/Il;
      // 064: lload 5
      // 066: bipush 1
      // 067: anewarray 68
      // 06a: dup_x2
      // 06b: dup_x2
      // 06c: pop
      // 06d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 070: bipush 0
      // 071: swap
      // 072: aastore
      // 073: ldc2_w 4968713274781754874
      // 076: lload 1
      // 077: invokedynamic z (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/l8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07c: bipush 0
      // 07d: ireturn
      // 07e: aload 8
      // 080: ifnonnull 08f
      // 083: bipush 0
      // 084: ireturn
      // 085: ldc2_w 4969076057538728543
      // 088: lload 1
      // 089: invokedynamic V (Ljava/lang/Object;JJ)La/Pl; bsm=a/l8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08e: athrow
      // 08f: aload 0
      // 090: iload 7
      // 092: ifeq 0e1
      // 095: getfield a/l8.this$0 La/Il;
      // 098: ldc2_w 4969152420587462993
      // 09b: lload 1
      // 09c: invokedynamic K (Ljava/lang/Object;JJ)Z bsm=a/l8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a1: ifeq 0e0
      // 0a4: goto 0b1
      // 0a7: ldc2_w 4969076057538728543
      // 0aa: lload 1
      // 0ab: invokedynamic V (Ljava/lang/Object;JJ)La/Pl; bsm=a/l8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b0: athrow
      // 0b1: aload 0
      // 0b2: getfield a/l8.this$0 La/Il;
      // 0b5: lload 3
      // 0b6: aload 8
      // 0b8: bipush 2
      // 0b9: anewarray 68
      // 0bc: dup_x1
      // 0bd: swap
      // 0be: bipush 1
      // 0bf: swap
      // 0c0: aastore
      // 0c1: dup_x2
      // 0c2: dup_x2
      // 0c3: pop
      // 0c4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0c7: bipush 0
      // 0c8: swap
      // 0c9: aastore
      // 0ca: ldc2_w 4968917241148173667
      // 0cd: lload 1
      // 0ce: invokedynamic z (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/l8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d3: goto 0e0
      // 0d6: ldc2_w 4969076057538728543
      // 0d9: lload 1
      // 0da: invokedynamic V (Ljava/lang/Object;JJ)La/Pl; bsm=a/l8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0df: athrow
      // 0e0: aload 0
      // 0e1: getfield a/l8.this$0 La/Il;
      // 0e4: aload 8
      // 0e6: ldc2_w 4968877155008413332
      // 0e9: lload 1
      // 0ea: invokedynamic z (Ljava/lang/Object;JJ)F bsm=a/l8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ef: ldc2_w 4968637497157874397
      // 0f2: lload 1
      // 0f3: invokedynamic z (Ljava/lang/Object;FJJ)V bsm=a/l8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f8: aload 8
      // 0fa: ldc2_w 4969015290494383604
      // 0fd: lload 1
      // 0fe: invokedynamic z (Ljava/lang/Object;JJ)Z bsm=a/l8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 103: ireturn
      // try (24 -> 32): 33 a/Pl
      // try (27 -> 38): 39 a/Pl
      // try (59 -> 63): 63 a/Pl
      // try (67 -> 75): 76 a/Pl
      // try (70 -> 101): 102 a/Pl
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
         case 0 -> 0;
         case 1 -> 55;
         case 2 -> 51;
         case 3 -> 46;
         case 4 -> 40;
         case 5 -> 54;
         case 6 -> 19;
         case 7 -> 18;
         case 8 -> 26;
         case 9 -> 6;
         case 10 -> 4;
         case 11 -> 49;
         case 12 -> 50;
         case 13 -> 56;
         case 14 -> 41;
         case 15 -> 22;
         case 16 -> 31;
         case 17 -> 52;
         case 18 -> 33;
         case 19 -> 9;
         case 20 -> 60;
         case 21 -> 16;
         case 22 -> 45;
         case 23 -> 17;
         case 24 -> 34;
         case 25 -> 61;
         case 26 -> 29;
         case 27 -> 10;
         case 28 -> 8;
         case 29 -> 12;
         case 30 -> 62;
         case 31 -> 3;
         case 32 -> 5;
         case 33 -> 21;
         case 34 -> 14;
         case 35 -> 57;
         case 36 -> 30;
         case 37 -> 28;
         case 38 -> 44;
         case 39 -> 13;
         case 40 -> 38;
         case 41 -> 27;
         case 42 -> 37;
         case 43 -> 11;
         case 44 -> 15;
         case 45 -> 39;
         case 46 -> 2;
         case 47 -> 36;
         case 48 -> 59;
         case 49 -> 23;
         case 50 -> 42;
         case 51 -> 35;
         case 52 -> 7;
         case 53 -> 24;
         case 54 -> 25;
         case 55 -> 1;
         case 56 -> 63;
         case 57 -> 47;
         case 58 -> 32;
         case 59 -> 53;
         case 60 -> 58;
         case 61 -> 43;
         case 62 -> 48;
         default -> 20;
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
      b[0] = "*\\vf";
      b[1] = int.class;
      c[1] = "java/lang/Integer";
      b[2] = "B\u001cC3";
      b[3] = "I)w\"";
      b[4] = boolean.class;
      c[4] = "java/lang/Boolean";
      b[5] = "\u00127X\"~ g\u0017S-oo\u0006\u0019X&k5r";
      b[6] = void.class;
      c[6] = "java/lang/Void";
      b[7] = "P?M,x&%\u001fF#iiD\u0011M(m30";
      b[8] = float.class;
      c[8] = "java/lang/Float";
      b[9] = "\u007f&-Y";
      b[10] = "F6*c";
      b[11] = "]sb\u0000";
      b[12] = "-\u0017\u0001AT2&\u0018\u0010\u000e5<-\u0013\u0014T";
      b[13] = "vSC\u001d&\tsR\u0016,yc,\u0005\u0013Af\u0004)R\u0010A\u0018";
      b[14] = "ntE,7j9c\faTGW0E,1l;?\u001beh\u0000";
      b[15] = "s8<2h\u0010$/u\u007f\u000b+uB72e\u0010#)j>;\n";
      b[16] = "k\u000f\u0018\u0011J-6\u0003F\u000b#\u0005Q\u0004\u001cFQ=5\u000f\u000bBHF";
      b[17] = "\u0010Q\u0015wM\u0007GF\\:.+)\u0016\u0018*BWY\u0017F,\u0016m\u0015GFvUWXG\u001a*.";
      b[18] = "7\u0018E\u000f-y`\u000f\fBNBLbOUsau\u0006DBwx";
      b[19] = "!4\u0013^y\u007fr;MJ\u0002j\u001e:\u0013X{r';GOm\u0003.3RYs:/gEO\u0002";
      b[20] = "g<\u001e(q\u00010+We\u0012\u0012^{\u0013u~Q.zMs*kb*M)iQ/*\u0011u\u0012";
      b[21] = "=\u001d6%0yj\n\u007fhSW\u0004Z{x*\"g_nvc\u00138\u000be$()u\u000b9xS";
      b[22] = "uNe)>3(B;3W\u0014OCw..i,Fb gX";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, l8.class.getClassLoader());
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
            var12 = f(846896397040990L, 0L);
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
            var23 = f(846896397040990L, 0L);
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
            var23 = f(846896397040990L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'K' && var8 != 251 && var8 != 'f' && var8 != 227) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'z') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'V') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'K') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 251) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'f') {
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
         throw new RuntimeException("a/l8" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
