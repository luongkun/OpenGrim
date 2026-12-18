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

public non-sealed class L0 extends LN {
   private float A;
   private static final long a = odd.KY(MethodHandles.lookup().lookupClass());
   private static final Object[] c = new Object[19];
   private static final String[] h = new String[19];

   L0(long var1, yT var3, float var4) {
      var1 = a ^ var1;
      long var5 = var1 ^ 29789622029085L;
      super(var3);
      Object[] var10004 = new Object[]{null, var5};
      var10004[0] = var4;
      this.A = b<"v">(var10004, -5475708575076049777L, var1);
   }

   @Override
   public float j() {
      long var1 = a ^ 58265645186304L;
      long var3 = var1 ^ 27078225658900L;
      b<"q">(this, new Object[]{var3}, -6382561144621290997L, var1);
      return this.A;
   }

   public void T(float param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/L0.a J
      // 03: ldc2_w 21961487740711
      // 06: lxor
      // 07: lstore 2
      // 08: lload 2
      // 09: dup2
      // 0a: ldc2_w 84413686532820
      // 0d: lxor
      // 0e: lstore 4
      // 10: dup2
      // 11: ldc2_w 12387659565652
      // 14: lxor
      // 15: lstore 6
      // 17: dup2
      // 18: ldc2_w 58115195167859
      // 1b: lxor
      // 1c: lstore 8
      // 1e: pop2
      // 1f: ldc2_w 3840403525437284356
      // 22: lload 2
      // 23: invokedynamic v (JJ)Z bsm=a/L0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28: aload 0
      // 29: ldc2_w 3840584376858332581
      // 2c: lload 2
      // 2d: invokedynamic I (Ljava/lang/Object;JJ)La/yT; bsm=a/L0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32: lload 4
      // 34: bipush 1
      // 35: anewarray 23
      // 38: dup_x2
      // 39: dup_x2
      // 3a: pop
      // 3b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3e: bipush 0
      // 3f: swap
      // 40: aastore
      // 41: ldc2_w 3840658362101632083
      // 44: lload 2
      // 45: invokedynamic q (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/L0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a: istore 10
      // 4c: fload 1
      // 4d: lload 6
      // 4f: bipush 2
      // 50: anewarray 23
      // 53: dup_x2
      // 54: dup_x2
      // 55: pop
      // 56: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 59: bipush 1
      // 5a: swap
      // 5b: aastore
      // 5c: dup_x1
      // 5d: swap
      // 5e: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 61: bipush 0
      // 62: swap
      // 63: aastore
      // 64: ldc2_w 3840286543899172294
      // 67: lload 2
      // 68: invokedynamic v (Ljava/lang/Object;JJ)F bsm=a/L0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6d: fstore 11
      // 6f: iload 10
      // 71: ifne b5
      // 74: fload 11
      // 76: aload 0
      // 77: getfield a/L0.A F
      // 7a: fcmpl
      // 7b: ifne 96
      // 7e: goto 8b
      // 81: ldc2_w 3840181094202121770
      // 84: lload 2
      // 85: invokedynamic v (Ljava/lang/Object;JJ)La/Pl; bsm=a/L0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8a: athrow
      // 8b: return
      // 8c: ldc2_w 3840181094202121770
      // 8f: lload 2
      // 90: invokedynamic v (Ljava/lang/Object;JJ)La/Pl; bsm=a/L0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 95: athrow
      // 96: aload 0
      // 97: fload 11
      // 99: putfield a/L0.A F
      // 9c: aload 0
      // 9d: lload 8
      // 9f: bipush 1
      // a0: anewarray 23
      // a3: dup_x2
      // a4: dup_x2
      // a5: pop
      // a6: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // a9: bipush 0
      // aa: swap
      // ab: aastore
      // ac: ldc2_w 3840469672482328292
      // af: lload 2
      // b0: invokedynamic q (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/L0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b5: return
      // try (60 -> 67): 68 a/Pl
      // try (62 -> 73): 73 a/Pl
   }

   static {
      c();
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int i(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (h[var4] != null) {
         return var4;
      }

      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 55;
         case 1 -> 19;
         case 2 -> 31;
         case 3 -> 20;
         case 4 -> 44;
         case 5 -> 61;
         case 6 -> 54;
         case 7 -> 62;
         case 8 -> 29;
         case 9 -> 5;
         case 10 -> 35;
         case 11 -> 12;
         case 12 -> 14;
         case 13 -> 40;
         case 14 -> 11;
         case 15 -> 8;
         case 16 -> 34;
         case 17 -> 15;
         case 18 -> 7;
         case 19 -> 13;
         case 20 -> 51;
         case 21 -> 10;
         case 22 -> 43;
         case 23 -> 32;
         case 24 -> 9;
         case 25 -> 49;
         case 26 -> 48;
         case 27 -> 52;
         case 28 -> 21;
         case 29 -> 53;
         case 30 -> 42;
         case 31 -> 30;
         case 32 -> 27;
         case 33 -> 37;
         case 34 -> 58;
         case 35 -> 1;
         case 36 -> 28;
         case 37 -> 17;
         case 38 -> 23;
         case 39 -> 38;
         case 40 -> 26;
         case 41 -> 0;
         case 42 -> 2;
         case 43 -> 63;
         case 44 -> 3;
         case 45 -> 59;
         case 46 -> 36;
         case 47 -> 33;
         case 48 -> 18;
         case 49 -> 45;
         case 50 -> 60;
         case 51 -> 4;
         case 52 -> 50;
         case 53 -> 25;
         case 54 -> 57;
         case 55 -> 47;
         case 56 -> 16;
         case 57 -> 41;
         case 58 -> 56;
         case 59 -> 39;
         case 60 -> 46;
         case 61 -> 22;
         case 62 -> 24;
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

      h[var4] = new String(var13);
      return var4;
   }

   private static void c() {
      c[0] = "t!)9";
      c[1] = "\u0016oa\u001b ,cOj\u00141c\u0002Aa\u001f59v";
      c[2] = float.class;
      h[2] = "java/lang/Float";
      c[3] = "%85h\u0003\u0003P\u0018>g\u0012L1\u00165l\u0016\u0016E";
      c[4] = void.class;
      h[4] = "java/lang/Void";
      c[5] = "UZCx";
      c[6] = "-A\u007fs";
      c[7] = boolean.class;
      h[7] = "java/lang/Boolean";
      c[8] = "3\u001e=\u001d";
      c[9] = "\\\u0016\u0017n\u0016()6\u001ca\u0007gH8\u0017j\u0003=<";
      c[10] = "qv7<#%\u0004V<32jeX7860\u0011";
      c[11] = "U\u001cl9\u001e{^\u0013}v\u007fuU\u0018y,";
      c[12] = "j\u001cf5 k:\u00026^\u0001\u000en[(1-e.\u001c8\"A71\u000497&m<[;^";
      c[13] = "q' M_/!9p&WJv`$^A**et_>vwfgY^*r6f&";
      c[14] = "\u001fET\r|B\\\u0017J\u0011\u0011U#\u001bGR,VC@ISm3";
      c[15] = "r\u0003N\u001b}3\"\u001d\u001epVVvD\u0000\u001fp=6\u0003\u0010\f\u001cl;\u001b\u0010\u001db?)\u0014Ap";
      c[16] = "L\f\u001a|\n2\u001c\u0012J\u0017+WJ\n\u001d{T'\u000e\u001f[f";
      c[17] = ";^*)%lk@zB\u000f\t?\u0019d-(b\u007f^t>D3rFt/:``I%B";
      c[18] = "\u0016VI=FbRC\u000f yu+\u0015L \u0016~@U\u000b0\u0005\u0012\u0011X\u00130\u0014lBJ\u001cay";
   }

   private static Class j(long var0, long var2) {
      Class var5 = null;
      int var4 = i(var0, var2);
      Object var6 = c[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(h[var4], false, L0.class.getClassLoader());
            c[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field e(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field f(Class var0, String var1, Class var2) {
      Field var3 = e(var0, var1, var2);
      if (var3 != null) {
         return var3;
      }

      Class[] var4 = var0.getInterfaces();
      if (var4 != null) {
         for (int var5 = 0; var5 < var4.length; var5++) {
            var3 = f(var4[var5], var1, var2);
            if (var3 != null) {
               return var3;
            }
         }
      }

      return null;
   }

   private static Field k(long var0, long var2) {
      int var4 = i(var0, var2);
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = h[var4];
      int var7 = var6.indexOf(8);
      Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = j(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = e(var12, var10, var11);
         if (var13 != null) {
            c[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = f(var14[var15], var10, var11);
               if (var13 != null) {
                  c[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = j(787094008313427L, 0L);
         }
      }
   }

   private static Method e(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method f(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = e(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      }

      Class[] var6 = var0.getInterfaces();
      if (var6 != null) {
         for (int var7 = 0; var7 < var6.length; var7++) {
            var5 = f(var6[var7], var1, var2, var3, var4);
            if (var5 != null) {
               return var5;
            }
         }
      }

      return null;
   }

   private static Method l(long var0, long var2) {
      int var4 = i(var0, var2);
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = h[var4];
      int var7 = var6.indexOf(8);
      Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
         var15 = j(Long.parseLong(var6.substring(var12, var17), 36), 0L);
         if (var16 < var13) {
            var14[var16] = var15;
         }

         var12 = var17 + 1;
      }

      Class var23 = var8;

      while (true) {
         Method var26 = e(var23, var10, var15, var13, var14);
         if (var26 != null) {
            c[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = j(787094008313427L, 0L);
            break;
         }
      }

      var23 = var8;

      while (true) {
         Class[] var27;
         if ((var27 = var23.getInterfaces()) != null) {
            for (int var18 = 0; var18 < var27.length; var18++) {
               Method var19 = f(var27[var18], var10, var15, var13, var14);
               if (var19 != null) {
                  c[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = j(787094008313427L, 0L);
         }
      }
   }

   private static MethodHandle c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'I' && var8 != 'U' && var8 != 'i' && var8 != 249) {
            var11 = l(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)c[i(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'q') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'v') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)c[i(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'I') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'U') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'i') {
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

   private static Object c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = c(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/L0" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
