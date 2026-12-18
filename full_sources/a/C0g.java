package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Map;
import java.util.AbstractMap.SimpleImmutableEntry;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EntityType;

public class C0g implements CJn {
   private static final long a = odd.fo(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[8];
   private static final String[] c = new String[8];

   @Override
   public List<CND> x() {
      return KF.L;
   }

   @Override
   public Bd h(CND var1) {
      return new CPv(O(var1).getDescription());
   }

   @Override
   public AP H(CND var1) {
      return t(O(var1).getDimensions());
   }

   @Override
   public boolean l(CND var1, Hn var2) {
      return b(KF.e.getOrDefault(O(var1), Entity.class), var2);
   }

   @Override
   public boolean k(CND var1, CNA var2) {
      return O(var1).builtInRegistryHolder().is(TagKey.create(Registries.ENTITY_TYPE, sU.X(var2.O())));
   }

   public static CND s(EntityType<?> var0) {
      return (CND)KF.H.u(new Object[]{var0});
   }

   public static EntityType<?> O(CND var0) {
      long var1 = a ^ 50770128627300L;
      long var3 = var1 ^ 32209459879925L;
      return (EntityType<?>)KF.H.F(new Object[]{var3, var0}).value();
   }

   public static AP t(EntityDimensions var0) {
      return new AP(var0.width(), var0.height());
   }

   public static boolean b(Class<?> param0, Hn param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/C0g.a J
      // 003: ldc2_w 131134384874617
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w 35956038120887
      // 00d: lxor
      // 00e: lstore 4
      // 010: pop2
      // 011: ldc2_w 895631861899181425
      // 014: lload 2
      // 015: invokedynamic Ð (JJ)I bsm=a/C0g.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01a: istore 6
      // 01c: getstatic a/tZ.w [I
      // 01f: aload 1
      // 020: invokevirtual a/Hn.ordinal ()I
      // 023: iaload
      // 024: iload 6
      // 026: ifne 10e
      // 029: tableswitch 77 1 13 97 106 115 124 133 142 151 160 169 178 187 196 205
      // 06c: ldc2_w 895459401461346278
      // 06f: lload 2
      // 070: invokedynamic Ð (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/C0g.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 075: athrow
      // 076: new java/lang/MatchException
      // 079: dup
      // 07a: aconst_null
      // 07b: aconst_null
      // 07c: invokespecial java/lang/MatchException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 07f: athrow
      // 080: ldc2_w 895459401461346278
      // 083: lload 2
      // 084: invokedynamic Ð (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/C0g.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 089: athrow
      // 08a: ldc net/minecraft/world/entity/LivingEntity
      // 08c: aload 0
      // 08d: invokevirtual java/lang/Class.isAssignableFrom (Ljava/lang/Class;)Z
      // 090: goto 1c8
      // 093: ldc net/minecraft/world/entity/projectile/Projectile
      // 095: aload 0
      // 096: invokevirtual java/lang/Class.isAssignableFrom (Ljava/lang/Class;)Z
      // 099: goto 1c8
      // 09c: ldc net/minecraft/world/entity/projectile/arrow/AbstractArrow
      // 09e: aload 0
      // 09f: invokevirtual java/lang/Class.isAssignableFrom (Ljava/lang/Class;)Z
      // 0a2: goto 1c8
      // 0a5: ldc net/minecraft/world/entity/projectile/throwableitemprojectile/ThrowableItemProjectile
      // 0a7: aload 0
      // 0a8: invokevirtual java/lang/Class.isAssignableFrom (Ljava/lang/Class;)Z
      // 0ab: goto 1c8
      // 0ae: ldc net/minecraft/world/entity/projectile/throwableitemprojectile/AbstractThrownPotion
      // 0b0: aload 0
      // 0b1: invokevirtual java/lang/Class.isAssignableFrom (Ljava/lang/Class;)Z
      // 0b4: goto 1c8
      // 0b7: ldc net/minecraft/world/entity/projectile/hurtingprojectile/windcharge/AbstractWindCharge
      // 0b9: aload 0
      // 0ba: invokevirtual java/lang/Class.isAssignableFrom (Ljava/lang/Class;)Z
      // 0bd: goto 1c8
      // 0c0: ldc net/minecraft/world/entity/decoration/HangingEntity
      // 0c2: aload 0
      // 0c3: invokevirtual java/lang/Class.isAssignableFrom (Ljava/lang/Class;)Z
      // 0c6: goto 1c8
      // 0c9: ldc net/minecraft/world/entity/decoration/ItemFrame
      // 0cb: aload 0
      // 0cc: invokevirtual java/lang/Class.isAssignableFrom (Ljava/lang/Class;)Z
      // 0cf: goto 1c8
      // 0d2: ldc net/minecraft/world/entity/vehicle/minecart/AbstractMinecart
      // 0d4: aload 0
      // 0d5: invokevirtual java/lang/Class.isAssignableFrom (Ljava/lang/Class;)Z
      // 0d8: goto 1c8
      // 0db: ldc net/minecraft/world/entity/Mob
      // 0dd: aload 0
      // 0de: invokevirtual java/lang/Class.isAssignableFrom (Ljava/lang/Class;)Z
      // 0e1: goto 1c8
      // 0e4: ldc net/minecraft/world/entity/animal/Animal
      // 0e6: aload 0
      // 0e7: invokevirtual java/lang/Class.isAssignableFrom (Ljava/lang/Class;)Z
      // 0ea: goto 1c8
      // 0ed: ldc net/minecraft/world/entity/TamableAnimal
      // 0ef: aload 0
      // 0f0: invokevirtual java/lang/Class.isAssignableFrom (Ljava/lang/Class;)Z
      // 0f3: goto 1c8
      // 0f6: ldc net/minecraft/world/entity/AgeableMob
      // 0f8: aload 0
      // 0f9: iload 6
      // 0fb: ifne 15b
      // 0fe: invokevirtual java/lang/Class.isAssignableFrom (Ljava/lang/Class;)Z
      // 101: goto 10e
      // 104: ldc2_w 895459401461346278
      // 107: lload 2
      // 108: invokedynamic Ð (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/C0g.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10d: athrow
      // 10e: ifeq 14b
      // 111: lload 4
      // 113: aload 0
      // 114: bipush 2
      // 115: anewarray 4
      // 118: dup_x1
      // 119: swap
      // 11a: bipush 1
      // 11b: swap
      // 11c: aastore
      // 11d: dup_x2
      // 11e: dup_x2
      // 11f: pop
      // 120: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 123: bipush 0
      // 124: swap
      // 125: aastore
      // 126: invokestatic a/C0g.L ([Ljava/lang/Object;)Z
      // 129: iload 6
      // 12b: ifne 1c4
      // 12e: goto 13b
      // 131: ldc2_w 895459401461346278
      // 134: lload 2
      // 135: invokedynamic Ð (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/C0g.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13a: athrow
      // 13b: ifeq 1c3
      // 13e: goto 14b
      // 141: ldc2_w 895459401461346278
      // 144: lload 2
      // 145: invokedynamic Ð (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/C0g.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14a: athrow
      // 14b: ldc net/minecraft/world/entity/monster/zombie/Zombie
      // 14d: aload 0
      // 14e: goto 15b
      // 151: ldc2_w 895459401461346278
      // 154: lload 2
      // 155: invokedynamic Ð (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/C0g.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15a: athrow
      // 15b: invokevirtual java/lang/Class.isAssignableFrom (Ljava/lang/Class;)Z
      // 15e: iload 6
      // 160: ifne 1c4
      // 163: ifne 1c3
      // 166: goto 173
      // 169: ldc2_w 895459401461346278
      // 16c: lload 2
      // 16d: invokedynamic Ð (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/C0g.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 172: athrow
      // 173: ldc net/minecraft/world/entity/monster/piglin/Piglin
      // 175: aload 0
      // 176: invokevirtual java/lang/Class.isAssignableFrom (Ljava/lang/Class;)Z
      // 179: iload 6
      // 17b: ifne 1c4
      // 17e: goto 18b
      // 181: ldc2_w 895459401461346278
      // 184: lload 2
      // 185: invokedynamic Ð (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/C0g.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18a: athrow
      // 18b: ifne 1c3
      // 18e: goto 19b
      // 191: ldc2_w 895459401461346278
      // 194: lload 2
      // 195: invokedynamic Ð (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/C0g.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19a: athrow
      // 19b: ldc net/minecraft/world/entity/monster/Zoglin
      // 19d: aload 0
      // 19e: invokevirtual java/lang/Class.isAssignableFrom (Ljava/lang/Class;)Z
      // 1a1: iload 6
      // 1a3: ifne 1c4
      // 1a6: goto 1b3
      // 1a9: ldc2_w 895459401461346278
      // 1ac: lload 2
      // 1ad: invokedynamic Ð (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/C0g.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b2: athrow
      // 1b3: ifeq 1c7
      // 1b6: goto 1c3
      // 1b9: ldc2_w 895459401461346278
      // 1bc: lload 2
      // 1bd: invokedynamic Ð (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/C0g.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c2: athrow
      // 1c3: bipush 1
      // 1c4: goto 1c8
      // 1c7: bipush 0
      // 1c8: ireturn
      // try (14 -> 21): 21 java/lang/MatchException
      // try (20 -> 31): 31 java/lang/MatchException
      // try (83 -> 88): 89 java/lang/MatchException
      // try (93 -> 113): 114 java/lang/MatchException
      // try (94 -> 119): 120 java/lang/MatchException
      // try (118 -> 126): 127 java/lang/MatchException
      // try (131 -> 135): 136 java/lang/MatchException
      // try (134 -> 145): 146 java/lang/MatchException
      // try (140 -> 151): 152 java/lang/MatchException
      // try (150 -> 161): 162 java/lang/MatchException
      // try (156 -> 167): 168 java/lang/MatchException
   }

   private static boolean L(Object[] param0) {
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
      // 0b: dup
      // 0c: bipush 1
      // 0d: aaload
      // 0e: checkcast java/lang/Class
      // 11: astore 3
      // 12: pop
      // 13: getstatic a/C0g.a J
      // 16: lload 1
      // 17: lxor
      // 18: lstore 1
      // 19: ldc2_w -7939879063004582631
      // 1c: lload 1
      // 1d: invokedynamic Ð (JJ)I bsm=a/C0g.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22: istore 4
      // 24: ldc net/minecraft/world/entity/monster/cubemob/Slime
      // 26: aload 3
      // 27: invokevirtual java/lang/Class.isAssignableFrom (Ljava/lang/Class;)Z
      // 2a: iload 4
      // 2c: ifeq 68
      // 2f: ifne 67
      // 32: goto 3f
      // 35: ldc2_w -7940092902823251388
      // 38: lload 1
      // 39: invokedynamic Ð (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/C0g.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e: athrow
      // 3f: ldc net/minecraft/world/entity/monster/cubemob/MagmaCube
      // 41: aload 3
      // 42: invokevirtual java/lang/Class.isAssignableFrom (Ljava/lang/Class;)Z
      // 45: iload 4
      // 47: ifeq 68
      // 4a: goto 57
      // 4d: ldc2_w -7940092902823251388
      // 50: lload 1
      // 51: invokedynamic Ð (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/C0g.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 56: athrow
      // 57: ifeq 6b
      // 5a: goto 67
      // 5d: ldc2_w -7940092902823251388
      // 60: lload 1
      // 61: invokedynamic Ð (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/C0g.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 66: athrow
      // 67: bipush 1
      // 68: goto 6c
      // 6b: bipush 0
      // 6c: ireturn
      // try (21 -> 27): 28 java/lang/MatchException
      // try (26 -> 37): 38 java/lang/MatchException
      // try (32 -> 43): 44 java/lang/MatchException
   }

   private static Map M(Object[] param0) {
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
      // 0c: getstatic a/C0g.a J
      // 0f: lload 1
      // 10: lxor
      // 11: lstore 1
      // 12: new java/util/IdentityHashMap
      // 15: dup
      // 16: invokespecial java/util/IdentityHashMap.<init> ()V
      // 19: astore 3
      // 1a: ldc_w net/minecraft/world/entity/EntityTypes
      // 1d: invokevirtual java/lang/Class.getDeclaredFields ()[Ljava/lang/reflect/Field;
      // 20: astore 4
      // 22: aload 4
      // 24: arraylength
      // 25: istore 5
      // 27: bipush 0
      // 28: istore 6
      // 2a: iload 6
      // 2c: iload 5
      // 2e: if_icmpge e2
      // 31: aload 4
      // 33: iload 6
      // 35: aaload
      // 36: astore 7
      // 38: lconst_0
      // 39: lload 1
      // 3a: lcmp
      // 3b: ifge da
      // 3e: aload 7
      // 40: invokevirtual java/lang/reflect/Field.getType ()Ljava/lang/Class;
      // 43: ldc net/minecraft/world/entity/EntityType
      // 45: if_acmpne d7
      // 48: aload 7
      // 4a: lload 1
      // 4b: lconst_0
      // 4c: lcmp
      // 4d: iflt 75
      // 50: invokevirtual java/lang/reflect/Field.getModifiers ()I
      // 53: invokestatic java/lang/reflect/Modifier.isStatic (I)Z
      // 56: ifne 73
      // 59: goto 66
      // 5c: ldc2_w -449770385768129975
      // 5f: lload 1
      // 60: invokedynamic Ð (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/C0g.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 65: athrow
      // 66: goto d7
      // 69: ldc2_w -449770385768129975
      // 6c: lload 1
      // 6d: invokedynamic Ð (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/C0g.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 72: athrow
      // 73: aload 7
      // 75: invokevirtual java/lang/reflect/Field.getGenericType ()Ljava/lang/reflect/Type;
      // 78: astore 8
      // 7a: lload 1
      // 7b: lconst_1
      // 7c: lcmp
      // 7d: iflt da
      // 80: aload 8
      // 82: instanceof java/lang/reflect/ParameterizedType
      // 85: ifeq d7
      // 88: aload 8
      // 8a: checkcast java/lang/reflect/ParameterizedType
      // 8d: astore 9
      // 8f: lload 1
      // 90: lconst_1
      // 91: lcmp
      // 92: iflt da
      // 95: aload 9
      // 97: invokeinterface java/lang/reflect/ParameterizedType.getActualTypeArguments ()[Ljava/lang/reflect/Type; 1
      // 9c: bipush 0
      // 9d: aaload
      // 9e: astore 11
      // a0: aload 11
      // a2: instanceof java/lang/Class
      // a5: ifeq d7
      // a8: aload 11
      // aa: checkcast java/lang/Class
      // ad: astore 10
      // af: aload 3
      // b0: aload 7
      // b2: aconst_null
      // b3: invokevirtual java/lang/reflect/Field.get (Ljava/lang/Object;)Ljava/lang/Object;
      // b6: checkcast net/minecraft/world/entity/EntityType
      // b9: aload 10
      // bb: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // c0: pop
      // c1: goto d7
      // c4: astore 11
      // c6: new java/lang/IllegalStateException
      // c9: dup
      // ca: aload 7
      // cc: invokevirtual java/lang/reflect/Field.getName ()Ljava/lang/String;
      // cf: pop
      // d0: aconst_null
      // d1: aload 11
      // d3: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // d6: athrow
      // d7: iinc 6 1
      // da: lload 1
      // db: ldc2_w 5272057750857627402
      // de: lcmp
      // df: ifle 2a
      // e2: aload 3
      // e3: areturn
      // try (39 -> 53): 53 java/lang/IllegalAccessException
      // try (35 -> 47): 48 java/lang/IllegalAccessException
      // try (85 -> 93): 94 java/lang/IllegalAccessException
   }

   static {
      a();
   }

   private static Exception a(Exception var0) {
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
         case 0 -> 1;
         case 1 -> 14;
         case 2 -> 40;
         case 3 -> 38;
         case 4 -> 7;
         case 5 -> 16;
         case 6 -> 63;
         case 7 -> 2;
         case 8 -> 12;
         case 9 -> 11;
         case 10 -> 0;
         case 11 -> 23;
         case 12 -> 8;
         case 13 -> 24;
         case 14 -> 33;
         case 15 -> 9;
         case 16 -> 37;
         case 17 -> 32;
         case 18 -> 27;
         case 19 -> 34;
         case 20 -> 20;
         case 21 -> 4;
         case 22 -> 25;
         case 23 -> 31;
         case 24 -> 50;
         case 25 -> 61;
         case 26 -> 13;
         case 27 -> 17;
         case 28 -> 22;
         case 29 -> 3;
         case 30 -> 60;
         case 31 -> 6;
         case 32 -> 29;
         case 33 -> 47;
         case 34 -> 36;
         case 35 -> 10;
         case 36 -> 46;
         case 37 -> 45;
         case 38 -> 59;
         case 39 -> 43;
         case 40 -> 44;
         case 41 -> 35;
         case 42 -> 41;
         case 43 -> 42;
         case 44 -> 55;
         case 45 -> 49;
         case 46 -> 56;
         case 47 -> 5;
         case 48 -> 58;
         case 49 -> 62;
         case 50 -> 30;
         case 51 -> 52;
         case 52 -> 26;
         case 53 -> 53;
         case 54 -> 54;
         case 55 -> 18;
         case 56 -> 15;
         case 57 -> 57;
         case 58 -> 51;
         case 59 -> 39;
         case 60 -> 21;
         case 61 -> 28;
         case 62 -> 19;
         default -> 48;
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
      b[0] = "[re&p";
      b[1] = "t=X:(\u001d\u007f2IuC\t}9^/o\u001ep";
      b[2] = "\u0014\r\u001d\u000f";
      b[3] = int.class;
      c[3] = "java/lang/Integer";
      b[4] = "#&\u0014Jp,()\u0005\u0005\u0011\"#\"\u0001_";
      b[5] = "\u0018\tDFX\u0004\u0012\tK%Mg\t\t\tBU\u001cAJ\r%TZ\u0005S\u0004^\u001c\u0019\u00014";
      b[6] = "?!Ee\"\u0011b9D8@w\u0006e\u0010&-E?9@5<.";
      b[7] = "q4**E],,+w'\u0012Hp\u007fiJ\tq,/z[b";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, C0g.class.getClassLoader());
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
            var12 = b(333177511000791L, 0L);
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
            var23 = b(333177511000791L, 0L);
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
            var23 = b(333177511000791L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 238 && var8 != 229 && var8 != 225 && var8 != 202) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'N') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 208) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 238) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 229) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 225) {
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
         throw new RuntimeException("a/C0g" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
