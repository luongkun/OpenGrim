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
import net.minecraft.world.entity.projectile.Projectile;
import org.jspecify.annotations.Nullable;

public class td extends tf implements ff {
   private final Projectile l;
   private static final long b = odd.Oo(MethodHandles.lookup().lookupClass());
   private static final Object[] c = new Object[7];
   private static final String[] f = new String[7];

   td(Projectile var1) {
      super(var1);
      this.l = var1;
   }

   public Projectile C() {
      return this.l;
   }

   @Override
   public @Nullable SI W() {
      return su.f(this.l.getOwner());
   }

   @Override
   public double e() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/td.b J
      // 03: ldc2_w 28849458942995
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 7338336663638247074
      // 0b: lload 1
      // 0c: invokedynamic Z (JJ)I bsm=a/td.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 0
      // 12: getfield a/td.l Lnet/minecraft/world/entity/projectile/Projectile;
      // 15: astore 5
      // 17: istore 3
      // 18: aload 5
      // 1a: iload 3
      // 1b: ifne 40
      // 1e: instanceof net/minecraft/world/entity/projectile/hurtingprojectile/AbstractHurtingProjectile
      // 21: ifeq 4d
      // 24: goto 31
      // 27: ldc2_w 7338601343209654764
      // 2a: lload 1
      // 2b: invokedynamic Z (Ljava/lang/Object;JJ)La/Pl; bsm=a/td.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30: athrow
      // 31: aload 5
      // 33: goto 40
      // 36: ldc2_w 7338601343209654764
      // 39: lload 1
      // 3a: invokedynamic Z (Ljava/lang/Object;JJ)La/Pl; bsm=a/td.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f: athrow
      // 40: checkcast net/minecraft/world/entity/projectile/hurtingprojectile/AbstractHurtingProjectile
      // 43: astore 4
      // 45: aload 4
      // 47: getfield net/minecraft/world/entity/projectile/hurtingprojectile/AbstractHurtingProjectile.accelerationPower D
      // 4a: goto 4e
      // 4d: dconst_0
      // 4e: dreturn
      // try (11 -> 16): 17 a/Pl
      // try (14 -> 22): 23 a/Pl
   }

   @Override
   public boolean a() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/td.b J
      // 03: ldc2_w 75396314087559
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 3549783182207767094
      // 0b: lload 1
      // 0c: invokedynamic Z (JJ)I bsm=a/td.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 0
      // 12: getfield a/td.l Lnet/minecraft/world/entity/projectile/Projectile;
      // 15: astore 5
      // 17: istore 3
      // 18: aload 5
      // 1a: iload 3
      // 1b: ifne 40
      // 1e: instanceof net/minecraft/world/entity/projectile/arrow/ThrownTrident
      // 21: ifeq 62
      // 24: goto 31
      // 27: ldc2_w 3549871859127491960
      // 2a: lload 1
      // 2b: invokedynamic Z (Ljava/lang/Object;JJ)La/Pl; bsm=a/td.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30: athrow
      // 31: aload 5
      // 33: goto 40
      // 36: ldc2_w 3549871859127491960
      // 39: lload 1
      // 3a: invokedynamic Z (Ljava/lang/Object;JJ)La/Pl; bsm=a/td.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f: athrow
      // 40: checkcast net/minecraft/world/entity/projectile/arrow/ThrownTrident
      // 43: astore 4
      // 45: aload 4
      // 47: getfield net/minecraft/world/entity/projectile/arrow/ThrownTrident.clientSideReturnTridentTickCount I
      // 4a: iload 3
      // 4b: ifne 5f
      // 4e: ifle 62
      // 51: goto 5e
      // 54: ldc2_w 3549871859127491960
      // 57: lload 1
      // 58: invokedynamic Z (Ljava/lang/Object;JJ)La/Pl; bsm=a/td.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5d: athrow
      // 5e: bipush 1
      // 5f: goto 63
      // 62: bipush 0
      // 63: ireturn
      // try (11 -> 16): 17 a/Pl
      // try (14 -> 22): 23 a/Pl
      // try (29 -> 34): 35 a/Pl
   }

   static {
      l();
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (f[var4] != null) {
         return var4;
      }

      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 22;
         case 1 -> 9;
         case 2 -> 17;
         case 3 -> 12;
         case 4 -> 31;
         case 5 -> 4;
         case 6 -> 23;
         case 7 -> 56;
         case 8 -> 43;
         case 9 -> 10;
         case 10 -> 35;
         case 11 -> 8;
         case 12 -> 2;
         case 13 -> 1;
         case 14 -> 19;
         case 15 -> 0;
         case 16 -> 46;
         case 17 -> 28;
         case 18 -> 54;
         case 19 -> 62;
         case 20 -> 7;
         case 21 -> 27;
         case 22 -> 30;
         case 23 -> 41;
         case 24 -> 21;
         case 25 -> 57;
         case 26 -> 59;
         case 27 -> 58;
         case 28 -> 51;
         case 29 -> 49;
         case 30 -> 33;
         case 31 -> 25;
         case 32 -> 45;
         case 33 -> 16;
         case 34 -> 32;
         case 35 -> 14;
         case 36 -> 63;
         case 37 -> 40;
         case 38 -> 37;
         case 39 -> 47;
         case 40 -> 13;
         case 41 -> 53;
         case 42 -> 36;
         case 43 -> 18;
         case 44 -> 52;
         case 45 -> 5;
         case 46 -> 50;
         case 47 -> 61;
         case 48 -> 11;
         case 49 -> 48;
         case 50 -> 38;
         case 51 -> 39;
         case 52 -> 15;
         case 53 -> 20;
         case 54 -> 26;
         case 55 -> 6;
         case 56 -> 42;
         case 57 -> 24;
         case 58 -> 29;
         case 59 -> 60;
         case 60 -> 55;
         case 61 -> 3;
         case 62 -> 34;
         default -> 44;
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

      f[var4] = new String(var13);
      return var4;
   }

   private static void l() {
      c[0] = "H\u0000[\u0012";
      c[1] = int.class;
      f[1] = "java/lang/Integer";
      c[2] = "\u0012\u000e.\u0007";
      c[3] = "\"\u001c%s";
      c[4] = "WUo]L\b\\Z~\u0012-\u0006WQzH";
      c[5] = "w}\u000f<F97/\u0001\\IWt{[?P*6\u007fU;9";
      c[6] = "\u0003}_\u0013,\u001fUj\u0015\u0007\u0011\u001a:\"\b\u0013)C@j\u0017\u0007|s\u0000w\u0001M!\tHh\u0015\u0018\u0011";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = c[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4], false, td.class.getClassLoader());
            c[var4] = var5;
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
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = f[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = c(var12, var10, var11);
         if (var13 != null) {
            c[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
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
            var12 = f(340794167751141L, 0L);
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
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = f[var4];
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
            c[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(340794167751141L, 0L);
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
            var23 = f(340794167751141L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 231 && var8 != 245 && var8 != 'O' && var8 != 'X') {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)c[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 219) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'Z') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)c[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 231) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 245) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'O') {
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
         throw new RuntimeException("a/td" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
