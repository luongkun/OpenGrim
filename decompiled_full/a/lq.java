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

class lq extends Vb {
   final qV this$0;
   private static final long a = odd.EV(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[21];
   private static final String[] c = new String[21];

   private lq(qV var1) {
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
      // 00: getstatic a/lq.a J
      // 03: ldc2_w 76443787780689
      // 06: lxor
      // 07: lstore 1
      // 08: lload 1
      // 09: dup2
      // 0a: ldc2_w 96914812009301
      // 0d: lxor
      // 0e: lstore 3
      // 0f: pop2
      // 10: ldc2_w 4968159840567394959
      // 13: lload 1
      // 14: invokedynamic D (JJ)I bsm=a/lq.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19: istore 5
      // 1b: aload 0
      // 1c: iload 5
      // 1e: ifne 65
      // 21: getfield a/lq.this$0 La/qV;
      // 24: ldc2_w 4968076499030373043
      // 27: lload 1
      // 28: invokedynamic s (Ljava/lang/Object;JJ)La/cJ; bsm=a/lq.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d: ifnonnull 64
      // 30: goto 3d
      // 33: ldc2_w 4968274055910643515
      // 36: lload 1
      // 37: invokedynamic D (Ljava/lang/Object;JJ)La/Pl; bsm=a/lq.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c: athrow
      // 3d: aload 0
      // 3e: getfield a/lq.this$0 La/qV;
      // 41: lload 3
      // 42: bipush 1
      // 43: anewarray 60
      // 46: dup_x2
      // 47: dup_x2
      // 48: pop
      // 49: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 4c: bipush 0
      // 4d: swap
      // 4e: aastore
      // 4f: ldc2_w 4968199532376192107
      // 52: lload 1
      // 53: invokedynamic s (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/lq.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58: bipush 0
      // 59: ireturn
      // 5a: ldc2_w 4968274055910643515
      // 5d: lload 1
      // 5e: invokedynamic D (Ljava/lang/Object;JJ)La/Pl; bsm=a/lq.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 63: athrow
      // 64: aload 0
      // 65: getfield a/lq.this$0 La/qV;
      // 68: ldc2_w 4968945430279005782
      // 6b: lload 1
      // 6c: invokedynamic Ô (Ljava/lang/Object;JJ)La/Le; bsm=a/lq.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 71: astore 6
      // 73: aload 6
      // 75: iload 5
      // 77: ifne 98
      // 7a: ifnonnull 96
      // 7d: goto 8a
      // 80: ldc2_w 4968274055910643515
      // 83: lload 1
      // 84: invokedynamic D (Ljava/lang/Object;JJ)La/Pl; bsm=a/lq.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 89: athrow
      // 8a: bipush 0
      // 8b: ireturn
      // 8c: ldc2_w 4968274055910643515
      // 8f: lload 1
      // 90: invokedynamic D (Ljava/lang/Object;JJ)La/Pl; bsm=a/lq.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 95: athrow
      // 96: aload 6
      // 98: ldc2_w 4968736269382070664
      // 9b: lload 1
      // 9c: invokedynamic s (Ljava/lang/Object;JJ)F bsm=a/lq.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a1: fstore 7
      // a3: fload 7
      // a5: aload 0
      // a6: getfield a/lq.this$0 La/qV;
      // a9: ldc2_w 4969040685756917982
      // ac: lload 1
      // ad: invokedynamic Ô (Ljava/lang/Object;JJ)F bsm=a/lq.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b2: fcmpl
      // b3: iload 5
      // b5: ifne fc
      // b8: ifeq f1
      // bb: goto c8
      // be: ldc2_w 4968274055910643515
      // c1: lload 1
      // c2: invokedynamic D (Ljava/lang/Object;JJ)La/Pl; bsm=a/lq.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c7: athrow
      // c8: aload 0
      // c9: getfield a/lq.this$0 La/qV;
      // cc: fload 7
      // ce: ldc2_w 4969040685756917982
      // d1: lload 1
      // d2: invokedynamic Õ (Ljava/lang/Object;FJJ)V bsm=a/lq.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d7: aload 0
      // d8: getfield a/lq.this$0 La/qV;
      // db: ldc2_w 4968987813234807746
      // de: lload 1
      // df: invokedynamic D (Ljava/lang/Object;JJ)V bsm=a/lq.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e4: goto f1
      // e7: ldc2_w 4968274055910643515
      // ea: lload 1
      // eb: invokedynamic D (Ljava/lang/Object;JJ)La/Pl; bsm=a/lq.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // f0: athrow
      // f1: aload 6
      // f3: ldc2_w 4969094953560553539
      // f6: lload 1
      // f7: invokedynamic s (Ljava/lang/Object;JJ)Z bsm=a/lq.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // fc: ireturn
      // try (14 -> 22): 23 a/Pl
      // try (17 -> 44): 44 a/Pl
      // try (54 -> 58): 59 a/Pl
      // try (57 -> 65): 65 a/Pl
      // try (74 -> 84): 85 a/Pl
      // try (83 -> 100): 101 a/Pl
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
         case 0 -> 32;
         case 1 -> 60;
         case 2 -> 23;
         case 3 -> 51;
         case 4 -> 4;
         case 5 -> 53;
         case 6 -> 57;
         case 7 -> 52;
         case 8 -> 16;
         case 9 -> 26;
         case 10 -> 17;
         case 11 -> 37;
         case 12 -> 30;
         case 13 -> 10;
         case 14 -> 0;
         case 15 -> 3;
         case 16 -> 55;
         case 17 -> 19;
         case 18 -> 29;
         case 19 -> 24;
         case 20 -> 49;
         case 21 -> 9;
         case 22 -> 6;
         case 23 -> 21;
         case 24 -> 38;
         case 25 -> 43;
         case 26 -> 63;
         case 27 -> 45;
         case 28 -> 41;
         case 29 -> 62;
         case 30 -> 27;
         case 31 -> 35;
         case 32 -> 50;
         case 33 -> 56;
         case 34 -> 33;
         case 35 -> 40;
         case 36 -> 44;
         case 37 -> 31;
         case 38 -> 54;
         case 39 -> 18;
         case 40 -> 48;
         case 41 -> 25;
         case 42 -> 8;
         case 43 -> 36;
         case 44 -> 5;
         case 45 -> 1;
         case 46 -> 47;
         case 47 -> 28;
         case 48 -> 15;
         case 49 -> 11;
         case 50 -> 14;
         case 51 -> 12;
         case 52 -> 61;
         case 53 -> 58;
         case 54 -> 7;
         case 55 -> 13;
         case 56 -> 22;
         case 57 -> 2;
         case 58 -> 59;
         case 59 -> 20;
         case 60 -> 46;
         case 61 -> 39;
         case 62 -> 34;
         default -> 42;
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
      b[0] = "_??i";
      b[1] = int.class;
      c[1] = "java/lang/Integer";
      b[2] = "FG'W";
      b[3] = "X\u000bZQ";
      b[4] = "\u0014PEEGYapNJV\u0016\u0000~EARLt";
      b[5] = void.class;
      c[5] = "java/lang/Void";
      b[6] = ";Wly";
      b[7] = boolean.class;
      c[7] = "java/lang/Boolean";
      b[8] = float.class;
      c[8] = "java/lang/Float";
      b[9] = "JXkk";
      b[10] = "\u0012N5v";
      b[11] = "6=\u00155<@=2\u0004z]N69\u0000 ";
      b[12] = "[\u0002<M\u0016TS\u0003\"(7oI\u00064Z\u0014\b\u000b\u001c5(";
      b[13] = "t\u007f\u0014hd[/k\u0013p_bM K1gCtzG9/%";
      b[14] = "\t\u007flS\u0014([+pI\u007f{7+n\n\u001e{\u000f+iD\u001b\u0012\bv0W\u0016*\bq~R\u007f";
      b[15] = "s_li~p(KkqEBJ\u0000q=|44\u00032b7\u000ev\u0001bm}wwSbrE";
      b[16] = "M|\bHI\t\u0016h\u000fPr\u001bt \u000fC\u001bL\n{\u001bD\u0003wH\"\u0006LJ\u000eIp\u0006Sr";
      b[17] = "A\u001f\u00011\u0001b\u001a\u000b\u0006):REz_5J\u007f\u0006G_#\u0003g";
      b[18] = "Swk\u0010+#Sa\"\bU]o'%J$f\u0010\"a\ro\u001e";
      b[19] = "\u0012\n(@wmI\u001e/XL]\u0012ot\u0015&)AR$['#";
      b[20] = "+r2fX\b+d{~&y\u0017!~o\u001c_*q0n\u00165";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, lq.class.getClassLoader());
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
            var12 = f(790851889925944L, 0L);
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
            var23 = f(790851889925944L, 0L);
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
            var23 = f(790851889925944L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 212 && var8 != 213 && var8 != 234 && var8 != 223) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 's') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'D') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 212) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 213) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 234) {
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
         throw new RuntimeException("a/lq" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
