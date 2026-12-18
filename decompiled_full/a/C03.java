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
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;

public class C03 {
   private static final fe<BlockEntity, bC> c;
   private static final long a = odd.Mn(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[7];
   private static final String[] d = new String[7];

   public static CNZ S(BlockEntityType<?> var0) {
      return (CNZ)fy.v.u(new Object[]{var0});
   }

   public static BlockEntityType<?> Y(CNZ var0) {
      long var1 = a ^ 71877716929335L;
      long var3 = var1 ^ 106299468337382L;
      return (BlockEntityType<?>)fy.v.F(new Object[]{var3, var0}).value();
   }

   public static g7 s(BlockEntity var0) {
      long var1 = a ^ 102758596478193L;
      long var3 = var1 ^ 53618248028165L;
      return (g7)c.s(new Object[]{var3, var0});
   }

   public static BlockEntity R(g7 var0) {
      return ((bC)var0).H;
   }

   private static bC D(long param0, BlockEntity param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/C03.a J
      // 03: lload 0
      // 04: lxor
      // 05: lstore 0
      // 06: aload 2
      // 07: dup
      // 08: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 0b: pop
      // 0c: astore 4
      // 0e: ldc2_w 6206085809652212906
      // 11: lload 0
      // 12: invokedynamic J (JJ)I bsm=a/C03.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17: bipush 0
      // 18: istore 5
      // 1a: istore 3
      // 1b: aload 4
      // 1d: iload 3
      // 1e: ifeq 5d
      // 21: iload 5
      // 23: invokedynamic typeSwitch (Lnet/minecraft/world/level/block/entity/BlockEntity;I)I bsm=java/lang/runtime/SwitchBootstraps.typeSwitch (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ net/minecraft/world/level/block/entity/SpawnerBlockEntity, net/minecraft/world/level/block/entity/ShulkerBoxBlockEntity ]
      // 28: lookupswitch 89 2 0 38 1 70
      // 44: ldc2_w 6206125402273157738
      // 47: lload 0
      // 48: invokedynamic J (Ljava/lang/Object;JJ)La/Pl; bsm=a/C03.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d: athrow
      // 4e: aload 4
      // 50: goto 5d
      // 53: ldc2_w 6206125402273157738
      // 56: lload 0
      // 57: invokedynamic J (Ljava/lang/Object;JJ)La/Pl; bsm=a/C03.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c: athrow
      // 5d: checkcast net/minecraft/world/level/block/entity/SpawnerBlockEntity
      // 60: astore 6
      // 62: new a/bS
      // 65: dup
      // 66: aload 6
      // 68: invokespecial a/bS.<init> (Lnet/minecraft/world/level/block/entity/SpawnerBlockEntity;)V
      // 6b: goto 89
      // 6e: aload 4
      // 70: checkcast net/minecraft/world/level/block/entity/ShulkerBoxBlockEntity
      // 73: astore 7
      // 75: new a/b4
      // 78: dup
      // 79: aload 7
      // 7b: invokespecial a/b4.<init> (Lnet/minecraft/world/level/block/entity/ShulkerBoxBlockEntity;)V
      // 7e: goto 89
      // 81: new a/bC
      // 84: dup
      // 85: aload 2
      // 86: invokespecial a/bC.<init> (Lnet/minecraft/world/level/block/entity/BlockEntity;)V
      // 89: areturn
      // try (15 -> 21): 21 a/Pl
      // try (18 -> 26): 27 a/Pl
   }

   static {
      long var0 = a ^ 94502981596972L;
      long var2 = var0 ^ 111333715779853L;
      long var4 = var0 ^ 88658684841071L;
      a();
      c = new fe<>(var4, C03::D);
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (d[var4] != null) {
         return var4;
      }

      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 7;
         case 1 -> 18;
         case 2 -> 26;
         case 3 -> 62;
         case 4 -> 60;
         case 5 -> 40;
         case 6 -> 45;
         case 7 -> 51;
         case 8 -> 1;
         case 9 -> 56;
         case 10 -> 19;
         case 11 -> 52;
         case 12 -> 49;
         case 13 -> 47;
         case 14 -> 44;
         case 15 -> 57;
         case 16 -> 20;
         case 17 -> 59;
         case 18 -> 58;
         case 19 -> 10;
         case 20 -> 28;
         case 21 -> 53;
         case 22 -> 43;
         case 23 -> 50;
         case 24 -> 27;
         case 25 -> 46;
         case 26 -> 34;
         case 27 -> 0;
         case 28 -> 30;
         case 29 -> 37;
         case 30 -> 54;
         case 31 -> 5;
         case 32 -> 35;
         case 33 -> 25;
         case 34 -> 2;
         case 35 -> 16;
         case 36 -> 21;
         case 37 -> 12;
         case 38 -> 13;
         case 39 -> 42;
         case 40 -> 9;
         case 41 -> 36;
         case 42 -> 41;
         case 43 -> 22;
         case 44 -> 8;
         case 45 -> 32;
         case 46 -> 33;
         case 47 -> 48;
         case 48 -> 63;
         case 49 -> 17;
         case 50 -> 14;
         case 51 -> 23;
         case 52 -> 39;
         case 53 -> 29;
         case 54 -> 3;
         case 55 -> 61;
         case 56 -> 15;
         case 57 -> 4;
         case 58 -> 24;
         case 59 -> 38;
         case 60 -> 31;
         case 61 -> 11;
         case 62 -> 55;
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

      d[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      b[0] = "c3O\u0010";
      b[1] = int.class;
      d[1] = "java/lang/Integer";
      b[2] = "Ay\u000fKd";
      b[3] = "Q\u0004o~";
      b[4] = "JgJd\u001dMAh[+|CJc_q";
      b[5] = "\\JO#i\u0002R\u001aEG\u0000\u007f\u000e\u0017\u001e+'G\f[R Y";
      b[6] = "\u001e9\r\u0014]\u0013Jp\fFlF'{\u0015E\u001eEL8L@V/\u001d!\u0015W\u0006D^x\u0010\u001fl";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(d[var4], false, C03.class.getClassLoader());
            b[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field a(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field b(Class var0, String var1, Class var2) {
      Field var3 = a(var0, var1, var2);
      if (var3 != null) {
         return var3;
      }

      Class[] var4 = var0.getInterfaces();
      if (var4 != null) {
         for (int var5 = 0; var5 < var4.length; var5++) {
            var3 = b(var4[var5], var1, var2);
            if (var3 != null) {
               return var3;
            }
         }
      }

      return null;
   }

   private static Field c(long var0, long var2) {
      int var4 = a(var0, var2);
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = d[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            b[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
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
            var12 = b(282818636881192L, 0L);
         }
      }
   }

   private static Method a(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method b(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = a(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      }

      Class[] var6 = var0.getInterfaces();
      if (var6 != null) {
         for (int var7 = 0; var7 < var6.length; var7++) {
            var5 = b(var6[var7], var1, var2, var3, var4);
            if (var5 != null) {
               return var5;
            }
         }
      }

      return null;
   }

   private static Method d(long var0, long var2) {
      int var4 = a(var0, var2);
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = d[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
         var15 = b(Long.parseLong(var6.substring(var12, var17), 36), 0L);
         if (var16 < var13) {
            var14[var16] = var15;
         }

         var12 = var17 + 1;
      }

      Class var23 = var8;

      while (true) {
         Method var26 = a(var23, var10, var15, var13, var14);
         if (var26 != null) {
            b[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(282818636881192L, 0L);
            break;
         }
      }

      var23 = var8;

      while (true) {
         Class[] var27;
         if ((var27 = var23.getInterfaces()) != null) {
            for (int var18 = 0; var18 < var27.length; var18++) {
               Method var19 = b(var27[var18], var10, var15, var13, var14);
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
            var23 = b(282818636881192L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'b' && var8 != 'B' && var8 != 'e' && var8 != 223) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 186) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'J') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'b') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'B') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'e') {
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

   private static Object a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = a(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/C03" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
