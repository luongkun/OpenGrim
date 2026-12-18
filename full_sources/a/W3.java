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

public class W3<E> extends Wn<E> {
   private static final long a = odd.Lc(MethodHandles.lookup().lookupClass());
   private static final Object[] i = new Object[7];
   private static final String[] j = new String[7];

   public W3() {
      long var1 = a ^ 25195056056909L;
      long var10001 = var1 ^ 35088694855474L;
      int var3 = (int)((var1 ^ 35088694855474L) >>> 56);
      int var4 = (int)((var1 ^ 35088694855474L) << 8 >>> 32);
      int var5 = (int)(var10001 << 40 >>> 40);
      super((byte)var3, var4, var5);
   }

   public boolean u(E param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/W3.a J
      // 03: ldc2_w 11069305325744
      // 06: lxor
      // 07: lstore 2
      // 08: lload 2
      // 09: dup2
      // 0a: ldc2_w 4899327746011
      // 0d: lxor
      // 0e: lstore 4
      // 10: dup2
      // 11: ldc2_w 78452709437642
      // 14: lxor
      // 15: lstore 6
      // 17: pop2
      // 18: ldc2_w -7634882224861741337
      // 1b: lload 2
      // 1c: invokedynamic Ð (JJ)I bsm=a/W3.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21: istore 8
      // 23: iload 8
      // 25: aload 0
      // 26: aload 1
      // 27: lload 6
      // 29: bipush 2
      // 2a: anewarray 46
      // 2d: dup_x2
      // 2e: dup_x2
      // 2f: pop
      // 30: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 33: bipush 1
      // 34: swap
      // 35: aastore
      // 36: dup_x1
      // 37: swap
      // 38: bipush 0
      // 39: swap
      // 3a: aastore
      // 3b: invokevirtual a/W3.r ([Ljava/lang/Object;)I
      // 3e: istore 9
      // 40: ifeq 8e
      // 43: iload 9
      // 45: iflt 61
      // 48: goto 55
      // 4b: ldc2_w -7634838843231179833
      // 4e: lload 2
      // 4f: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/W3.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54: athrow
      // 55: bipush 0
      // 56: ireturn
      // 57: ldc2_w -7634838843231179833
      // 5a: lload 2
      // 5b: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/W3.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 60: athrow
      // 61: aload 0
      // 62: iload 9
      // 64: bipush -1
      // 65: ixor
      // 66: aload 1
      // 67: bipush 2
      // 68: anewarray 46
      // 6b: dup_x1
      // 6c: swap
      // 6d: bipush 1
      // 6e: swap
      // 6f: aastore
      // 70: dup_x1
      // 71: swap
      // 72: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 75: bipush 0
      // 76: swap
      // 77: aastore
      // 78: invokevirtual a/W3.s ([Ljava/lang/Object;)V
      // 7b: aload 0
      // 7c: lload 4
      // 7e: bipush 1
      // 7f: anewarray 46
      // 82: dup_x2
      // 83: dup_x2
      // 84: pop
      // 85: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 88: bipush 0
      // 89: swap
      // 8a: aastore
      // 8b: invokevirtual a/W3.D ([Ljava/lang/Object;)V
      // 8e: bipush 1
      // 8f: ireturn
      // try (38 -> 41): 42 a/Pl
      // try (39 -> 48): 48 a/Pl
   }

   public boolean M(E var1) {
      long var2 = a ^ 34670342946685L;
      long var4 = var2 ^ 90998119728903L;
      int var6 = c<"Ð">(2433745384188758314L, var2);

      try {
         int var10000 = this.r(new Object[]{var1, var4});
         if (var6 == 0) {
            return (boolean)var10000;
         }

         if (var10000 >= 0) {
            return true;
         }
      } catch (Pl var7) {
         throw c<"Ð">(var7, 2433790003233643530L, var2);
      }

      return false;
   }

   public void x() {
      long var1 = a ^ 90352373565873L;
      long var3 = var1 ^ 41654181132427L;
      this.m(new Object[]{var3});
   }

   @Override
   void N(Object[] var1) {
   }

   @Override
   void O(Object[] var1) {
   }

   @Override
   void i(Object[] var1) {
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
      if (j[var4] != null) {
         return var4;
      }

      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 20;
         case 1 -> 34;
         case 2 -> 16;
         case 3 -> 29;
         case 4 -> 23;
         case 5 -> 43;
         case 6 -> 59;
         case 7 -> 5;
         case 8 -> 14;
         case 9 -> 13;
         case 10 -> 0;
         case 11 -> 26;
         case 12 -> 2;
         case 13 -> 36;
         case 14 -> 48;
         case 15 -> 30;
         case 16 -> 17;
         case 17 -> 51;
         case 18 -> 8;
         case 19 -> 21;
         case 20 -> 54;
         case 21 -> 11;
         case 22 -> 19;
         case 23 -> 45;
         case 24 -> 60;
         case 25 -> 6;
         case 26 -> 9;
         case 27 -> 53;
         case 28 -> 55;
         case 29 -> 24;
         case 30 -> 57;
         case 31 -> 38;
         case 32 -> 15;
         case 33 -> 3;
         case 34 -> 31;
         case 35 -> 35;
         case 36 -> 1;
         case 37 -> 40;
         case 38 -> 27;
         case 39 -> 12;
         case 40 -> 47;
         case 41 -> 28;
         case 42 -> 58;
         case 43 -> 61;
         case 44 -> 62;
         case 45 -> 42;
         case 46 -> 22;
         case 47 -> 46;
         case 48 -> 25;
         case 49 -> 10;
         case 50 -> 49;
         case 51 -> 33;
         case 52 -> 32;
         case 53 -> 50;
         case 54 -> 7;
         case 55 -> 44;
         case 56 -> 18;
         case 57 -> 4;
         case 58 -> 52;
         case 59 -> 56;
         case 60 -> 37;
         case 61 -> 39;
         case 62 -> 63;
         default -> 41;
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

      j[var4] = new String(var13);
      return var4;
   }

   private static void b() {
      i[0] = "6t\u001bY";
      i[1] = int.class;
      j[1] = "java/lang/Integer";
      i[2] = "Pw\u0013^";
      i[3] = "9g)L";
      i[4] = "cQ[ugVh^J:\u0006XcUN`";
      i[5] = "\u001fn0q)V\u001b?1Ns2H3!quLM 5 \u0016";
      i[6] = "Po$\u001b\u000f\u007fYefA6qi6=\u000eS{\u0017u1G_\u0018Sl/\u0019Uf\u0010`f\u00156";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = i[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(j[var4], false, W3.class.getClassLoader());
            i[var4] = var5;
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
      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = j[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = c(var12, var10, var11);
         if (var13 != null) {
            i[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
               if (var13 != null) {
                  i[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = f(312756670981951L, 0L);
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
      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = j[var4];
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
            i[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(312756670981951L, 0L);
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
                  i[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = f(312756670981951L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'x' && var8 != 'F' && var8 != 229 && var8 != 217) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)i[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'l') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 208) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)i[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'x') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'F') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 229) {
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

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/W3" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
