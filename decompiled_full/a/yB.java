package a;

import com.mojang.blaze3d.systems.RenderPass;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.function.Consumer;
import org.jspecify.annotations.Nullable;

class yB extends y4 implements Consumer<RenderPass> {
   private @Nullable n_ H;
   private @Nullable Consumer<So> k;
   private static final long b = odd.To(MethodHandles.lookup().lookupClass());
   private static final Object[] e = new Object[7];
   private static final String[] h = new String[7];

   private yB() {
   }

   private Consumer I(Object[] var1) {
      this.H = (n_)var1[0];
      this.k = (Consumer<So>)var1[1];
      return this;
   }

   public void e(RenderPass param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/yB.b J
      // 03: ldc2_w 132062615446466
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -6415064801381337615
      // 0b: lload 2
      // 0c: invokedynamic Ó (JJ)I bsm=a/yB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 0
      // 12: getfield a/yB.H La/n_;
      // 15: astore 5
      // 17: aload 0
      // 18: getfield a/yB.k Ljava/util/function/Consumer;
      // 1b: astore 6
      // 1d: aload 0
      // 1e: getfield a/yB.f Lcom/mojang/blaze3d/systems/RenderPass;
      // 21: astore 7
      // 23: istore 4
      // 25: aload 0
      // 26: getfield a/yB.g La/dv;
      // 29: astore 8
      // 2b: aload 0
      // 2c: aload 1
      // 2d: putfield a/yB.f Lcom/mojang/blaze3d/systems/RenderPass;
      // 30: aload 0
      // 31: aload 5
      // 33: iload 4
      // 35: ifne 5b
      // 38: invokevirtual a/n_.s ()La/RX;
      // 3b: ifnonnull 59
      // 3e: goto 4b
      // 41: ldc2_w -6414875051259792773
      // 44: lload 2
      // 45: invokedynamic Ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/yB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a: athrow
      // 4b: aconst_null
      // 4c: goto 61
      // 4f: ldc2_w -6414875051259792773
      // 52: lload 2
      // 53: invokedynamic Ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/yB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58: athrow
      // 59: aload 5
      // 5b: invokevirtual a/n_.s ()La/RX;
      // 5e: invokestatic a/FL.R (La/RX;)La/dv;
      // 61: putfield a/yB.g La/dv;
      // 64: aload 6
      // 66: aload 0
      // 67: invokeinterface java/util/function/Consumer.accept (Ljava/lang/Object;)V 2
      // 6c: aload 0
      // 6d: aload 7
      // 6f: putfield a/yB.f Lcom/mojang/blaze3d/systems/RenderPass;
      // 72: aload 0
      // 73: aload 8
      // 75: putfield a/yB.g La/dv;
      // 78: goto 8c
      // 7b: astore 9
      // 7d: aload 0
      // 7e: aload 7
      // 80: putfield a/yB.f Lcom/mojang/blaze3d/systems/RenderPass;
      // 83: aload 0
      // 84: aload 8
      // 86: putfield a/yB.g La/dv;
      // 89: aload 9
      // 8b: athrow
      // 8c: return
      // try (27 -> 36): 36 a/Pl
      // try (20 -> 29): 30 a/Pl
      // try (44 -> 47): 54 null
      // try (54 -> 55): 54 null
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
      if (h[var4] != null) {
         return var4;
      }

      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 2;
         case 1 -> 34;
         case 2 -> 39;
         case 3 -> 5;
         case 4 -> 62;
         case 5 -> 6;
         case 6 -> 12;
         case 7 -> 56;
         case 8 -> 24;
         case 9 -> 61;
         case 10 -> 44;
         case 11 -> 23;
         case 12 -> 49;
         case 13 -> 63;
         case 14 -> 3;
         case 15 -> 4;
         case 16 -> 18;
         case 17 -> 51;
         case 18 -> 36;
         case 19 -> 35;
         case 20 -> 14;
         case 21 -> 41;
         case 22 -> 22;
         case 23 -> 0;
         case 24 -> 59;
         case 25 -> 30;
         case 26 -> 60;
         case 27 -> 13;
         case 28 -> 43;
         case 29 -> 17;
         case 30 -> 58;
         case 31 -> 7;
         case 32 -> 46;
         case 33 -> 53;
         case 34 -> 37;
         case 35 -> 45;
         case 36 -> 47;
         case 37 -> 11;
         case 38 -> 15;
         case 39 -> 54;
         case 40 -> 27;
         case 41 -> 50;
         case 42 -> 32;
         case 43 -> 8;
         case 44 -> 57;
         case 45 -> 26;
         case 46 -> 16;
         case 47 -> 31;
         case 48 -> 1;
         case 49 -> 29;
         case 50 -> 10;
         case 51 -> 33;
         case 52 -> 52;
         case 53 -> 40;
         case 54 -> 20;
         case 55 -> 9;
         case 56 -> 42;
         case 57 -> 48;
         case 58 -> 21;
         case 59 -> 38;
         case 60 -> 19;
         case 61 -> 28;
         case 62 -> 55;
         default -> 25;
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

   private static void b() {
      e[0] = "*X\u0018v";
      e[1] = "/!\f\u000e";
      e[2] = "4@E\u001a";
      e[3] = int.class;
      h[3] = "java/lang/Integer";
      e[4] = "M>@vRQF1Q93_M:Uc";
      e[5] = "&m;H\u000b'ek*C{.\u001f6#M\u0018bd|eL\u000b^";
      e[6] = "9YX\u007fCl&\\\r\u0012\u001b\\!SNx\t;9T_\u0012\u000b=\"XOu\u0013:32";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(h[var4], false, yB.class.getClassLoader());
            e[var4] = var5;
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = h[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = c(var12, var10, var11);
         if (var13 != null) {
            e[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
               if (var13 != null) {
                  e[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = f(302545525628283L, 0L);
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = h[var4];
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
            e[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(302545525628283L, 0L);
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
                  e[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = f(302545525628283L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 227 && var8 != 'A' && var8 != 243 && var8 != 't') {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)e[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'N') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 211) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)e[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 227) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'A') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 243) {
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
         throw new RuntimeException("a/yB" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
