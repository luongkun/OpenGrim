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

class l2 extends Vb {
   final qz this$0;
   private static final long a = odd.jV(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[20];
   private static final String[] c = new String[20];

   private l2(qz var1) {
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
      // 00: getstatic a/l2.a J
      // 03: ldc2_w 13206075147101
      // 06: lxor
      // 07: lstore 1
      // 08: lload 1
      // 09: dup2
      // 0a: ldc2_w 79687287718097
      // 0d: lxor
      // 0e: lstore 3
      // 0f: pop2
      // 10: ldc2_w 4968067570296339885
      // 13: lload 1
      // 14: invokedynamic t (JJ)[I bsm=a/l2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19: astore 5
      // 1b: aload 0
      // 1c: aload 5
      // 1e: ifnull 65
      // 21: getfield a/l2.this$0 La/qz;
      // 24: ldc2_w 4968893756294855891
      // 27: lload 1
      // 28: invokedynamic Á (Ljava/lang/Object;JJ)La/cJ; bsm=a/l2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d: ifnonnull 64
      // 30: goto 3d
      // 33: ldc2_w 4969017944392731355
      // 36: lload 1
      // 37: invokedynamic t (Ljava/lang/Object;JJ)La/Pl; bsm=a/l2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c: athrow
      // 3d: aload 0
      // 3e: getfield a/l2.this$0 La/qz;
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
      // 4f: ldc2_w 4968141118272036468
      // 52: lload 1
      // 53: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/l2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58: bipush 0
      // 59: ireturn
      // 5a: ldc2_w 4969017944392731355
      // 5d: lload 1
      // 5e: invokedynamic t (Ljava/lang/Object;JJ)La/Pl; bsm=a/l2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 63: athrow
      // 64: aload 0
      // 65: getfield a/l2.this$0 La/qz;
      // 68: ldc2_w 4968262219183196437
      // 6b: lload 1
      // 6c: invokedynamic Ë (Ljava/lang/Object;JJ)La/Le; bsm=a/l2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 71: astore 6
      // 73: aload 5
      // 75: ifnull ae
      // 78: aload 6
      // 7a: ifnonnull 96
      // 7d: goto 8a
      // 80: ldc2_w 4969017944392731355
      // 83: lload 1
      // 84: invokedynamic t (Ljava/lang/Object;JJ)La/Pl; bsm=a/l2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 89: athrow
      // 8a: bipush 0
      // 8b: ireturn
      // 8c: ldc2_w 4969017944392731355
      // 8f: lload 1
      // 90: invokedynamic t (Ljava/lang/Object;JJ)La/Pl; bsm=a/l2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 95: athrow
      // 96: aload 0
      // 97: getfield a/l2.this$0 La/qz;
      // 9a: aload 6
      // 9c: ldc2_w 4969082216913609574
      // 9f: lload 1
      // a0: invokedynamic Á (Ljava/lang/Object;JJ)F bsm=a/l2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a5: ldc2_w 4969132853848204362
      // a8: lload 1
      // a9: invokedynamic õ (Ljava/lang/Object;FJJ)V bsm=a/l2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ae: aload 6
      // b0: ldc2_w 4968241024198497051
      // b3: lload 1
      // b4: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=a/l2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b9: ireturn
      // try (14 -> 22): 23 a/Pl
      // try (17 -> 44): 44 a/Pl
      // try (54 -> 58): 59 a/Pl
      // try (56 -> 65): 65 a/Pl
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
         case 0 -> 12;
         case 1 -> 14;
         case 2 -> 37;
         case 3 -> 8;
         case 4 -> 58;
         case 5 -> 53;
         case 6 -> 24;
         case 7 -> 51;
         case 8 -> 13;
         case 9 -> 34;
         case 10 -> 47;
         case 11 -> 5;
         case 12 -> 15;
         case 13 -> 9;
         case 14 -> 26;
         case 15 -> 16;
         case 16 -> 56;
         case 17 -> 6;
         case 18 -> 43;
         case 19 -> 57;
         case 20 -> 31;
         case 21 -> 49;
         case 22 -> 7;
         case 23 -> 30;
         case 24 -> 40;
         case 25 -> 50;
         case 26 -> 3;
         case 27 -> 41;
         case 28 -> 36;
         case 29 -> 23;
         case 30 -> 11;
         case 31 -> 4;
         case 32 -> 46;
         case 33 -> 20;
         case 34 -> 44;
         case 35 -> 18;
         case 36 -> 1;
         case 37 -> 22;
         case 38 -> 33;
         case 39 -> 48;
         case 40 -> 10;
         case 41 -> 63;
         case 42 -> 61;
         case 43 -> 17;
         case 44 -> 54;
         case 45 -> 19;
         case 46 -> 2;
         case 47 -> 59;
         case 48 -> 29;
         case 49 -> 60;
         case 50 -> 32;
         case 51 -> 28;
         case 52 -> 21;
         case 53 -> 52;
         case 54 -> 42;
         case 55 -> 38;
         case 56 -> 45;
         case 57 -> 39;
         case 58 -> 0;
         case 59 -> 55;
         case 60 -> 27;
         case 61 -> 25;
         case 62 -> 62;
         default -> 35;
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
      b[0] = "FY>i";
      b[1] = boolean.class;
      c[1] = "java/lang/Boolean";
      b[2] = "<lul";
      b[3] = "\u0002lD\b";
      b[4] = "E\u0004^&";
      b[5] = "\u000bGzfm;~gqi|t\u001fizbx.k";
      b[6] = void.class;
      c[6] = "java/lang/Void";
      b[7] = "tI\f&";
      b[8] = "DY";
      b[9] = "\u000e8'\u0004";
      b[10] = float.class;
      c[10] = "java/lang/Float";
      b[11] = "\u0010\u001e\u0003\u000fdr\u001b\u0011\u0012@\u0005|\u0010\u001a\u0016\u001a";
      b[12] = "hOwVl\u001a D%I\u00154R\u00067@p\u001fi\u0006/\u001clenFuAx]#[vE\u0015";
      b[13] = "\u0011>\u001eA(\u001dR\"D\u0015HD,b\u0005\u00122M@$\u0019\u000f2\"";
      b[14] = "H*-./P\u0000!\u007f1Vv\u000eXr2hE\u000eer9g";
      b[15] = "\u0018\u0007bp\u0007\u001b\u0018\fm\u001a8&CV\"aF\u001cK\u0016<q{";
      b[16] = "~M\r\bc-,LVY\u0006}G\rT\u0018<$$E\f\u001eo\u0014}\u000b\u0013Y6w5S\u0015\n\u0006";
      b[17] = "~\u0003\u0006Q(|6\bTNQDDOKHjf+\u001eYL-\u0003";
      b[18] = "\u0003YV71MKR\u0004(HkC+T()\u000f\u0004Z\u00048/P";
      b[19] = "\u0005\r]TFO\u0005\u0006R>vrX\u000e\u0002\u0003\u0007\u0003\b\u001e\u0004\\:";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, l2.class.getClassLoader());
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
            var12 = f(831890097566135L, 0L);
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
            var23 = f(831890097566135L, 0L);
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
            var23 = f(831890097566135L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 203 && var8 != 245 && var8 != 'f' && var8 != 239) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 193) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 't') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 203) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 245) {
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
         throw new RuntimeException("a/l2" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
