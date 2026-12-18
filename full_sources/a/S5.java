package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.AbstractMap.SimpleImmutableEntry;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.enchantment.Enchantment;
import org.jspecify.annotations.Nullable;

public class S5 implements VW {
   private static final long a = odd.bo(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[7];
   private static final String[] c = new String[7];

   @Override
   public List<CNg> q() {
      long var1 = a ^ 77705897947709L;
      long var3 = var1 ^ 129768014887471L;
      Registry var5 = C(new Object[]{var3});

      try {
         if (var5 == null) {
            return List.of();
         }
      } catch (Pl var7) {
         throw a<"º">(var7, 5852524778849401211L, var1);
      }

      ArrayList var6 = new ArrayList(var5.size());
      var5.listElements().forEach(var1x -> var6.add(M(var1x)));
      return var6;
   }

   @Override
   public @Nullable Bd Q(CNg var1) {
      Holder var2 = O(var1);

      try {
         if (var2 == null) {
            return null;
         }
      } catch (Pl var3) {
         throw a(var3);
      }

      return new CPv(((Enchantment)var2.value()).description());
   }

   @Override
   public @Nullable Bd P(CNg var1, int var2) {
      Holder var3 = O(var1);

      try {
         if (var3 == null) {
            return null;
         }
      } catch (Pl var4) {
         throw a(var4);
      }

      return new CPv(Enchantment.getFullname(var3, var2));
   }

   public static CNg M(Holder<Enchantment> var0) {
      return CNg.K(sU.F(((ResourceKey)var0.unwrapKey().orElseThrow()).identifier()));
   }

   public static @Nullable Holder<Enchantment> O(CNg param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/S5.a J
      // 03: ldc2_w 106300213515371
      // 06: lxor
      // 07: lstore 1
      // 08: lload 1
      // 09: dup2
      // 0a: ldc2_w 87979626912889
      // 0d: lxor
      // 0e: lstore 3
      // 0f: pop2
      // 10: ldc2_w -5229097687404834519
      // 13: lload 1
      // 14: invokedynamic º (JJ)I bsm=a/S5.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19: lload 3
      // 1a: bipush 1
      // 1b: anewarray 4
      // 1e: dup_x2
      // 1f: dup_x2
      // 20: pop
      // 21: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 24: bipush 0
      // 25: swap
      // 26: aastore
      // 27: invokestatic a/S5.C ([Ljava/lang/Object;)Lnet/minecraft/core/Registry;
      // 2a: astore 6
      // 2c: istore 5
      // 2e: aload 6
      // 30: iload 5
      // 32: ifne 65
      // 35: ifnonnull 53
      // 38: goto 45
      // 3b: ldc2_w -5229103274451558611
      // 3e: lload 1
      // 3f: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/S5.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44: athrow
      // 45: aconst_null
      // 46: goto 68
      // 49: ldc2_w -5229103274451558611
      // 4c: lload 1
      // 4d: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/S5.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 52: athrow
      // 53: aload 6
      // 55: aload 0
      // 56: invokevirtual a/CNg.O ()La/D7;
      // 59: invokestatic a/sU.X (La/D7;)Lnet/minecraft/resources/Identifier;
      // 5c: invokeinterface net/minecraft/core/Registry.get (Lnet/minecraft/resources/Identifier;)Ljava/util/Optional; 2
      // 61: aconst_null
      // 62: invokevirtual java/util/Optional.orElse (Ljava/lang/Object;)Ljava/lang/Object;
      // 65: checkcast net/minecraft/core/Holder
      // 68: areturn
      // try (26 -> 30): 31 a/Pl
      // try (29 -> 37): 37 a/Pl
   }

   private static @Nullable Registry C(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 0
      // 01: dup
      // 02: bipush 0
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 1
      // 0b: pop
      // 0c: getstatic a/S5.a J
      // 0f: lload 1
      // 10: lxor
      // 11: lstore 1
      // 12: ldc2_w -8641404646928798124
      // 15: lload 1
      // 16: invokedynamic º (JJ)I bsm=a/S5.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: istore 3
      // 1c: getstatic a/V3.p Lnet/minecraft/client/Minecraft;
      // 1f: iload 3
      // 20: ifne 47
      // 23: getfield net/minecraft/client/Minecraft.level Lnet/minecraft/client/multiplayer/ClientLevel;
      // 26: ifnonnull 44
      // 29: goto 36
      // 2c: ldc2_w -8641443015179198384
      // 2f: lload 1
      // 30: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/S5.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: athrow
      // 36: aconst_null
      // 37: goto 55
      // 3a: ldc2_w -8641443015179198384
      // 3d: lload 1
      // 3e: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/S5.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43: athrow
      // 44: getstatic a/V3.p Lnet/minecraft/client/Minecraft;
      // 47: getfield net/minecraft/client/Minecraft.level Lnet/minecraft/client/multiplayer/ClientLevel;
      // 4a: invokevirtual net/minecraft/client/multiplayer/ClientLevel.registryAccess ()Lnet/minecraft/core/RegistryAccess;
      // 4d: getstatic net/minecraft/core/registries/Registries.ENCHANTMENT Lnet/minecraft/resources/ResourceKey;
      // 50: invokeinterface net/minecraft/core/RegistryAccess.lookupOrThrow (Lnet/minecraft/resources/ResourceKey;)Lnet/minecraft/core/Registry; 2
      // 55: areturn
      // try (16 -> 21): 22 a/Pl
      // try (19 -> 28): 28 a/Pl
   }

   static {
      a();
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int a(long var0, long var2) {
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
         case 0 -> 36;
         case 1 -> 1;
         case 2 -> 9;
         case 3 -> 30;
         case 4 -> 42;
         case 5 -> 27;
         case 6 -> 4;
         case 7 -> 41;
         case 8 -> 6;
         case 9 -> 50;
         case 10 -> 8;
         case 11 -> 16;
         case 12 -> 44;
         case 13 -> 7;
         case 14 -> 3;
         case 15 -> 23;
         case 16 -> 57;
         case 17 -> 21;
         case 18 -> 45;
         case 19 -> 47;
         case 20 -> 58;
         case 21 -> 35;
         case 22 -> 33;
         case 23 -> 31;
         case 24 -> 40;
         case 25 -> 34;
         case 26 -> 14;
         case 27 -> 53;
         case 28 -> 61;
         case 29 -> 15;
         case 30 -> 22;
         case 31 -> 12;
         case 32 -> 13;
         case 33 -> 46;
         case 34 -> 32;
         case 35 -> 56;
         case 36 -> 54;
         case 37 -> 29;
         case 38 -> 43;
         case 39 -> 59;
         case 40 -> 0;
         case 41 -> 19;
         case 42 -> 11;
         case 43 -> 17;
         case 44 -> 2;
         case 45 -> 37;
         case 46 -> 24;
         case 47 -> 63;
         case 48 -> 60;
         case 49 -> 26;
         case 50 -> 51;
         case 51 -> 62;
         case 52 -> 38;
         case 53 -> 20;
         case 54 -> 10;
         case 55 -> 55;
         case 56 -> 28;
         case 57 -> 49;
         case 58 -> 39;
         case 59 -> 48;
         case 60 -> 18;
         case 61 -> 25;
         case 62 -> 5;
         default -> 52;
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

   private static void a() {
      b[0] = "Ck9a";
      b[1] = "\u0018J\u00153";
      b[2] = "{?-1";
      b[3] = int.class;
      c[3] = "java/lang/Integer";
      b[4] = "1\u00074NX\u001a:\b%\u00019\u00141\u0003![";
      b[5] = "'[csAMl\u0005e\rP+.\tn=\\\u0011fZ5<9\u0012'S4h\u0003Zt\b5\r";
      b[6] = ",i(\u0014{vrv*SD>\u00157k\u000e!t|wkV;N";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, S5.class.getClassLoader());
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

      String var6 = c[var4];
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
            var12 = b(311156032732538L, 0L);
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

      String var6 = c[var4];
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
            var23 = b(311156032732538L, 0L);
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
            var23 = b(311156032732538L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != '$' && var8 != 'q' && var8 != 199 && var8 != 164) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 220) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 186) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == '$') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'q') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 199) {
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
         throw new RuntimeException("a/S5" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
