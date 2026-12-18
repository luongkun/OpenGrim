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

class Vx extends Vb {
   final IP this$0;
   private static final long a = odd.QG(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[7];
   private static final String[] c = new String[7];

   private Vx(IP var1) {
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
      // 00: getstatic a/Vx.a J
      // 03: ldc2_w 39933101557107
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 4967518892050057404
      // 0b: lload 1
      // 0c: invokedynamic è (JJ)[I bsm=a/Vx.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 0
      // 12: getfield a/Vx.this$0 La/IP;
      // 15: getfield a/IP.kc La/V0;
      // 18: astore 4
      // 1a: astore 3
      // 1b: aload 0
      // 1c: aload 3
      // 1d: ifnonnull 56
      // 20: getfield a/Vx.this$0 La/IP;
      // 23: invokevirtual a/IP.q ()La/f;
      // 26: ifnull 48
      // 29: goto 36
      // 2c: ldc2_w 4967724602972887222
      // 2f: lload 1
      // 30: invokedynamic è (Ljava/lang/Object;JJ)La/Pl; bsm=a/Vx.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: athrow
      // 36: aload 4
      // 38: ifnonnull 5f
      // 3b: goto 48
      // 3e: ldc2_w 4967724602972887222
      // 41: lload 1
      // 42: invokedynamic è (Ljava/lang/Object;JJ)La/Pl; bsm=a/Vx.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47: athrow
      // 48: aload 0
      // 49: goto 56
      // 4c: ldc2_w 4967724602972887222
      // 4f: lload 1
      // 50: invokedynamic è (Ljava/lang/Object;JJ)La/Pl; bsm=a/Vx.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55: athrow
      // 56: getfield a/Vx.this$0 La/IP;
      // 59: aconst_null
      // 5a: putfield a/IP.kd La/f;
      // 5d: bipush 0
      // 5e: ireturn
      // 5f: aload 0
      // 60: getfield a/Vx.this$0 La/IP;
      // 63: invokevirtual a/IP.Q ()I
      // 66: aload 3
      // 67: ifnonnull 8f
      // 6a: getstatic a/CD.y La/CD;
      // 6d: invokevirtual a/CD.Y ()I
      // 70: iand
      // 71: ifeq 92
      // 74: goto 81
      // 77: ldc2_w 4967724602972887222
      // 7a: lload 1
      // 7b: invokedynamic è (Ljava/lang/Object;JJ)La/Pl; bsm=a/Vx.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 80: athrow
      // 81: bipush 1
      // 82: goto 8f
      // 85: ldc2_w 4967724602972887222
      // 88: lload 1
      // 89: invokedynamic è (Ljava/lang/Object;JJ)La/Pl; bsm=a/Vx.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8e: athrow
      // 8f: goto 93
      // 92: bipush 0
      // 93: istore 5
      // 95: aload 4
      // 97: iload 5
      // 99: aload 0
      // 9a: getfield a/Vx.this$0 La/IP;
      // 9d: getfield a/IP.kk Z
      // a0: invokevirtual a/V0.Y (ZZ)V
      // a3: aload 0
      // a4: getfield a/Vx.this$0 La/IP;
      // a7: invokevirtual a/IP.k ()La/Pk;
      // aa: aload 4
      // ac: invokevirtual a/V0.p ()F
      // af: invokevirtual a/Pk.u (F)V
      // b2: aload 0
      // b3: getfield a/Vx.this$0 La/IP;
      // b6: invokevirtual a/IP.k ()La/Pk;
      // b9: aload 4
      // bb: invokevirtual a/V0.p ()F
      // be: invokevirtual a/Pk.G (F)V
      // c1: aload 0
      // c2: getfield a/Vx.this$0 La/IP;
      // c5: invokevirtual a/IP.k ()La/Pk;
      // c8: aload 4
      // ca: invokevirtual a/V0.A ()F
      // cd: invokevirtual a/Pk.q (F)V
      // d0: bipush 1
      // d1: ireturn
      // try (12 -> 18): 19 a/Pl
      // try (15 -> 25): 26 a/Pl
      // try (23 -> 31): 32 a/Pl
      // try (41 -> 50): 51 a/Pl
      // try (46 -> 56): 57 a/Pl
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
         case 0 -> 48;
         case 1 -> 17;
         case 2 -> 51;
         case 3 -> 18;
         case 4 -> 42;
         case 5 -> 44;
         case 6 -> 9;
         case 7 -> 36;
         case 8 -> 58;
         case 9 -> 5;
         case 10 -> 55;
         case 11 -> 21;
         case 12 -> 20;
         case 13 -> 32;
         case 14 -> 46;
         case 15 -> 49;
         case 16 -> 40;
         case 17 -> 11;
         case 18 -> 12;
         case 19 -> 63;
         case 20 -> 30;
         case 21 -> 2;
         case 22 -> 41;
         case 23 -> 14;
         case 24 -> 29;
         case 25 -> 19;
         case 26 -> 13;
         case 27 -> 56;
         case 28 -> 33;
         case 29 -> 0;
         case 30 -> 24;
         case 31 -> 22;
         case 32 -> 54;
         case 33 -> 26;
         case 34 -> 10;
         case 35 -> 52;
         case 36 -> 1;
         case 37 -> 61;
         case 38 -> 4;
         case 39 -> 47;
         case 40 -> 31;
         case 41 -> 3;
         case 42 -> 25;
         case 43 -> 15;
         case 44 -> 45;
         case 45 -> 38;
         case 46 -> 34;
         case 47 -> 37;
         case 48 -> 27;
         case 49 -> 62;
         case 50 -> 60;
         case 51 -> 50;
         case 52 -> 7;
         case 53 -> 16;
         case 54 -> 59;
         case 55 -> 43;
         case 56 -> 53;
         case 57 -> 23;
         case 58 -> 35;
         case 59 -> 8;
         case 60 -> 57;
         case 61 -> 39;
         case 62 -> 28;
         default -> 6;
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
      b[0] = "\u001de3=";
      b[1] = "\u0000i";
      b[2] = "NKT5";
      b[3] = "tTW1";
      b[4] = "\u000bT\\I@\u0011\u0000[M\u0006!\u001f\u000bPI\\";
      b[5] = "A\u001c15/&DQq\u0005bCX\u000bpnw9J\u00128\u0005";
      b[6] = "\u0014_\u0012\u001f8(_T\u000b\r\u0001y-\u0007\u0004^~mARS\u001eg\u0010\u0017QU\u001c||B\u0006\u0015\u0005\u0001";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, Vx.class.getClassLoader());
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
            var12 = f(312457156561185L, 0L);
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
            var23 = f(312457156561185L, 0L);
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
            var23 = f(312457156561185L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 224 && var8 != 164 && var8 != 'f' && var8 != 't') {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'b') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 232) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 224) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 164) {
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
         throw new RuntimeException("a/Vx" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
