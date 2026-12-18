package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.AbstractMap.SimpleImmutableEntry;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.ItemEnchantments;

class iu implements m4 {
   private static final long a = odd.ao(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[8];
   private static final String[] c = new String[8];

   @Override
   public float W(Pg param1, SI param2, CEK param3, float param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/iu.a J
      // 03: ldc2_w 22754509733931
      // 06: lxor
      // 07: lstore 5
      // 09: lload 5
      // 0b: dup2
      // 0c: ldc2_w 80652865325489
      // 0f: lxor
      // 10: lstore 7
      // 12: pop2
      // 13: aload 1
      // 14: invokestatic a/zd.U (La/Pg;)Lnet/minecraft/world/item/ItemStack;
      // 17: astore 10
      // 19: ldc2_w -4191789517965339563
      // 1c: lload 5
      // 1e: invokedynamic c (JJ)I bsm=a/iu.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23: aload 2
      // 24: invokestatic a/su.b (La/SI;)Lnet/minecraft/world/entity/Entity;
      // 27: astore 11
      // 29: aload 3
      // 2a: invokestatic a/Av.a (La/CEK;)Lnet/minecraft/world/damagesource/DamageSource;
      // 2d: astore 12
      // 2f: istore 9
      // 31: aload 11
      // 33: invokevirtual net/minecraft/world/entity/Entity.level ()Lnet/minecraft/world/level/Level;
      // 36: astore 14
      // 38: aload 14
      // 3a: iload 9
      // 3c: ifne 63
      // 3f: instanceof net/minecraft/server/level/ServerLevel
      // 42: ifeq 76
      // 45: goto 53
      // 48: ldc2_w -4191832866273869349
      // 4b: lload 5
      // 4d: invokedynamic c (Ljava/lang/Object;JJ)La/Pl; bsm=a/iu.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 52: athrow
      // 53: aload 14
      // 55: goto 63
      // 58: ldc2_w -4191832866273869349
      // 5b: lload 5
      // 5d: invokedynamic c (Ljava/lang/Object;JJ)La/Pl; bsm=a/iu.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 62: athrow
      // 63: checkcast net/minecraft/server/level/ServerLevel
      // 66: astore 13
      // 68: aload 13
      // 6a: aload 10
      // 6c: aload 11
      // 6e: aload 12
      // 70: fload 4
      // 72: invokestatic net/minecraft/world/item/enchantment/EnchantmentHelper.modifyDamage (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/damagesource/DamageSource;F)F
      // 75: freturn
      // 76: aload 10
      // 78: getstatic net/minecraft/world/item/enchantment/EnchantmentEffectComponents.DAMAGE Lnet/minecraft/core/component/DataComponentType;
      // 7b: aload 11
      // 7d: lload 7
      // 7f: aload 12
      // 81: fload 4
      // 83: bipush 6
      // 85: anewarray 4
      // 88: dup_x1
      // 89: swap
      // 8a: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 8d: bipush 5
      // 8e: swap
      // 8f: aastore
      // 90: dup_x1
      // 91: swap
      // 92: bipush 4
      // 93: swap
      // 94: aastore
      // 95: dup_x2
      // 96: dup_x2
      // 97: pop
      // 98: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 9b: bipush 3
      // 9c: swap
      // 9d: aastore
      // 9e: dup_x1
      // 9f: swap
      // a0: bipush 2
      // a1: swap
      // a2: aastore
      // a3: dup_x1
      // a4: swap
      // a5: bipush 1
      // a6: swap
      // a7: aastore
      // a8: dup_x1
      // a9: swap
      // aa: bipush 0
      // ab: swap
      // ac: aastore
      // ad: invokestatic a/iu.U ([Ljava/lang/Object;)F
      // b0: freturn
      // try (26 -> 31): 32 a/Pl
      // try (29 -> 37): 38 a/Pl
   }

   @Override
   public float k(Pg param1, SI param2, CEK param3, float param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/iu.a J
      // 03: ldc2_w 54587566503023
      // 06: lxor
      // 07: lstore 5
      // 09: lload 5
      // 0b: dup2
      // 0c: ldc2_w 119083061853685
      // 0f: lxor
      // 10: lstore 7
      // 12: pop2
      // 13: aload 1
      // 14: invokestatic a/zd.U (La/Pg;)Lnet/minecraft/world/item/ItemStack;
      // 17: astore 10
      // 19: aload 2
      // 1a: invokestatic a/su.b (La/SI;)Lnet/minecraft/world/entity/Entity;
      // 1d: astore 11
      // 1f: ldc2_w 3573430238523991887
      // 22: lload 5
      // 24: invokedynamic c (JJ)I bsm=a/iu.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: aload 3
      // 2a: invokestatic a/Av.a (La/CEK;)Lnet/minecraft/world/damagesource/DamageSource;
      // 2d: astore 12
      // 2f: aload 11
      // 31: invokevirtual net/minecraft/world/entity/Entity.level ()Lnet/minecraft/world/level/Level;
      // 34: astore 14
      // 36: istore 9
      // 38: aload 14
      // 3a: iload 9
      // 3c: ifeq 63
      // 3f: instanceof net/minecraft/server/level/ServerLevel
      // 42: ifeq 76
      // 45: goto 53
      // 48: ldc2_w 3573530592585364895
      // 4b: lload 5
      // 4d: invokedynamic c (Ljava/lang/Object;JJ)La/Pl; bsm=a/iu.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 52: athrow
      // 53: aload 14
      // 55: goto 63
      // 58: ldc2_w 3573530592585364895
      // 5b: lload 5
      // 5d: invokedynamic c (Ljava/lang/Object;JJ)La/Pl; bsm=a/iu.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 62: athrow
      // 63: checkcast net/minecraft/server/level/ServerLevel
      // 66: astore 13
      // 68: aload 13
      // 6a: aload 10
      // 6c: aload 11
      // 6e: aload 12
      // 70: fload 4
      // 72: invokestatic net/minecraft/world/item/enchantment/EnchantmentHelper.modifyFallBasedDamage (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/damagesource/DamageSource;F)F
      // 75: freturn
      // 76: aload 10
      // 78: getstatic net/minecraft/world/item/enchantment/EnchantmentEffectComponents.SMASH_DAMAGE_PER_FALLEN_BLOCK Lnet/minecraft/core/component/DataComponentType;
      // 7b: aload 11
      // 7d: lload 7
      // 7f: aload 12
      // 81: fload 4
      // 83: bipush 6
      // 85: anewarray 4
      // 88: dup_x1
      // 89: swap
      // 8a: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 8d: bipush 5
      // 8e: swap
      // 8f: aastore
      // 90: dup_x1
      // 91: swap
      // 92: bipush 4
      // 93: swap
      // 94: aastore
      // 95: dup_x2
      // 96: dup_x2
      // 97: pop
      // 98: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 9b: bipush 3
      // 9c: swap
      // 9d: aastore
      // 9e: dup_x1
      // 9f: swap
      // a0: bipush 2
      // a1: swap
      // a2: aastore
      // a3: dup_x1
      // a4: swap
      // a5: bipush 1
      // a6: swap
      // a7: aastore
      // a8: dup_x1
      // a9: swap
      // aa: bipush 0
      // ab: swap
      // ac: aastore
      // ad: invokestatic a/iu.U ([Ljava/lang/Object;)F
      // b0: freturn
      // try (26 -> 31): 32 a/Pl
      // try (29 -> 37): 38 a/Pl
   }

   @Override
   public float I(Pg param1, SI param2, CEK param3, float param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/iu.a J
      // 03: ldc2_w 40099549533807
      // 06: lxor
      // 07: lstore 5
      // 09: lload 5
      // 0b: dup2
      // 0c: ldc2_w 133676033433589
      // 0f: lxor
      // 10: lstore 7
      // 12: pop2
      // 13: aload 1
      // 14: invokestatic a/zd.U (La/Pg;)Lnet/minecraft/world/item/ItemStack;
      // 17: astore 10
      // 19: ldc2_w 6023364406383592783
      // 1c: lload 5
      // 1e: invokedynamic c (JJ)I bsm=a/iu.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23: aload 2
      // 24: invokestatic a/su.b (La/SI;)Lnet/minecraft/world/entity/Entity;
      // 27: astore 11
      // 29: aload 3
      // 2a: invokestatic a/Av.a (La/CEK;)Lnet/minecraft/world/damagesource/DamageSource;
      // 2d: astore 12
      // 2f: istore 9
      // 31: aload 11
      // 33: invokevirtual net/minecraft/world/entity/Entity.level ()Lnet/minecraft/world/level/Level;
      // 36: astore 14
      // 38: aload 14
      // 3a: iload 9
      // 3c: ifeq 63
      // 3f: instanceof net/minecraft/server/level/ServerLevel
      // 42: ifeq 76
      // 45: goto 53
      // 48: ldc2_w 6023475433430833055
      // 4b: lload 5
      // 4d: invokedynamic c (Ljava/lang/Object;JJ)La/Pl; bsm=a/iu.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 52: athrow
      // 53: aload 14
      // 55: goto 63
      // 58: ldc2_w 6023475433430833055
      // 5b: lload 5
      // 5d: invokedynamic c (Ljava/lang/Object;JJ)La/Pl; bsm=a/iu.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 62: athrow
      // 63: checkcast net/minecraft/server/level/ServerLevel
      // 66: astore 13
      // 68: aload 13
      // 6a: aload 10
      // 6c: aload 11
      // 6e: aload 12
      // 70: fload 4
      // 72: invokestatic net/minecraft/world/item/enchantment/EnchantmentHelper.modifyArmorEffectiveness (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/damagesource/DamageSource;F)F
      // 75: freturn
      // 76: aload 10
      // 78: getstatic net/minecraft/world/item/enchantment/EnchantmentEffectComponents.ARMOR_EFFECTIVENESS Lnet/minecraft/core/component/DataComponentType;
      // 7b: aload 11
      // 7d: lload 7
      // 7f: aload 12
      // 81: fload 4
      // 83: bipush 6
      // 85: anewarray 4
      // 88: dup_x1
      // 89: swap
      // 8a: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 8d: bipush 5
      // 8e: swap
      // 8f: aastore
      // 90: dup_x1
      // 91: swap
      // 92: bipush 4
      // 93: swap
      // 94: aastore
      // 95: dup_x2
      // 96: dup_x2
      // 97: pop
      // 98: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 9b: bipush 3
      // 9c: swap
      // 9d: aastore
      // 9e: dup_x1
      // 9f: swap
      // a0: bipush 2
      // a1: swap
      // a2: aastore
      // a3: dup_x1
      // a4: swap
      // a5: bipush 1
      // a6: swap
      // a7: aastore
      // a8: dup_x1
      // a9: swap
      // aa: bipush 0
      // ab: swap
      // ac: aastore
      // ad: invokestatic a/iu.U ([Ljava/lang/Object;)F
      // b0: freturn
      // try (26 -> 31): 32 a/Pl
      // try (29 -> 37): 38 a/Pl
   }

   @Override
   public float m(zr param1, CEK param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/iu.a J
      // 003: ldc2_w 17909251059285
      // 006: lxor
      // 007: lstore 3
      // 008: lload 3
      // 009: dup2
      // 00a: ldc2_w 105262274598451
      // 00d: lxor
      // 00e: lstore 5
      // 010: pop2
      // 011: aload 1
      // 012: invokestatic a/su.U (La/zr;)Lnet/minecraft/world/entity/LivingEntity;
      // 015: astore 8
      // 017: aload 2
      // 018: invokestatic a/Av.a (La/CEK;)Lnet/minecraft/world/damagesource/DamageSource;
      // 01b: astore 9
      // 01d: ldc2_w -6075987719886194133
      // 020: lload 3
      // 021: invokedynamic c (JJ)I bsm=a/iu.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 026: aload 8
      // 028: invokevirtual net/minecraft/world/entity/LivingEntity.level ()Lnet/minecraft/world/level/Level;
      // 02b: astore 11
      // 02d: istore 7
      // 02f: aload 11
      // 031: iload 7
      // 033: ifne 058
      // 036: instanceof net/minecraft/server/level/ServerLevel
      // 039: ifeq 067
      // 03c: goto 049
      // 03f: ldc2_w -6076030106138824795
      // 042: lload 3
      // 043: invokedynamic c (Ljava/lang/Object;JJ)La/Pl; bsm=a/iu.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 048: athrow
      // 049: aload 11
      // 04b: goto 058
      // 04e: ldc2_w -6076030106138824795
      // 051: lload 3
      // 052: invokedynamic c (Ljava/lang/Object;JJ)La/Pl; bsm=a/iu.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 057: athrow
      // 058: checkcast net/minecraft/server/level/ServerLevel
      // 05b: astore 10
      // 05d: aload 10
      // 05f: aload 8
      // 061: aload 9
      // 063: invokestatic net/minecraft/world/item/enchantment/EnchantmentHelper.getDamageProtection (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/world/damagesource/DamageSource;)F
      // 066: freturn
      // 067: fconst_0
      // 068: fstore 10
      // 06a: getstatic net/minecraft/world/entity/EquipmentSlot.VALUES Ljava/util/List;
      // 06d: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 072: astore 11
      // 074: aload 11
      // 076: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 07b: ifeq 14c
      // 07e: aload 11
      // 080: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 085: checkcast net/minecraft/world/entity/EquipmentSlot
      // 088: astore 12
      // 08a: aload 8
      // 08c: aload 12
      // 08e: invokevirtual net/minecraft/world/entity/LivingEntity.getItemBySlot (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
      // 091: invokevirtual net/minecraft/world/item/ItemStack.getEnchantments ()Lnet/minecraft/world/item/enchantment/ItemEnchantments;
      // 094: astore 13
      // 096: aload 13
      // 098: invokevirtual net/minecraft/world/item/enchantment/ItemEnchantments.keySet ()Ljava/util/Set;
      // 09b: invokeinterface java/util/Set.iterator ()Ljava/util/Iterator; 1
      // 0a0: astore 14
      // 0a2: aload 14
      // 0a4: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 0a9: ifeq 147
      // 0ac: aload 14
      // 0ae: iload 7
      // 0b0: ifne 076
      // 0b3: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 0b8: checkcast net/minecraft/core/Holder
      // 0bb: astore 15
      // 0bd: aload 15
      // 0bf: invokeinterface net/minecraft/core/Holder.value ()Ljava/lang/Object; 1
      // 0c4: iload 7
      // 0c6: ifne 0f5
      // 0c9: checkcast net/minecraft/world/item/enchantment/Enchantment
      // 0cc: aload 12
      // 0ce: invokevirtual net/minecraft/world/item/enchantment/Enchantment.matchingSlot (Lnet/minecraft/world/entity/EquipmentSlot;)Z
      // 0d1: ifeq 142
      // 0d4: goto 0e1
      // 0d7: ldc2_w -6076030106138824795
      // 0da: lload 3
      // 0db: invokedynamic c (Ljava/lang/Object;JJ)La/Pl; bsm=a/iu.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e0: athrow
      // 0e1: aload 15
      // 0e3: invokeinterface net/minecraft/core/Holder.value ()Ljava/lang/Object; 1
      // 0e8: goto 0f5
      // 0eb: ldc2_w -6076030106138824795
      // 0ee: lload 3
      // 0ef: invokedynamic c (Ljava/lang/Object;JJ)La/Pl; bsm=a/iu.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f4: athrow
      // 0f5: checkcast net/minecraft/world/item/enchantment/Enchantment
      // 0f8: aload 13
      // 0fa: aload 15
      // 0fc: invokevirtual net/minecraft/world/item/enchantment/ItemEnchantments.getLevel (Lnet/minecraft/core/Holder;)I
      // 0ff: getstatic net/minecraft/world/item/enchantment/EnchantmentEffectComponents.DAMAGE_PROTECTION Lnet/minecraft/core/component/DataComponentType;
      // 102: aload 8
      // 104: lload 5
      // 106: aload 9
      // 108: fload 10
      // 10a: bipush 7
      // 10c: anewarray 4
      // 10f: dup_x1
      // 110: swap
      // 111: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 114: bipush 6
      // 116: swap
      // 117: aastore
      // 118: dup_x1
      // 119: swap
      // 11a: bipush 5
      // 11b: swap
      // 11c: aastore
      // 11d: dup_x2
      // 11e: dup_x2
      // 11f: pop
      // 120: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 123: bipush 4
      // 124: swap
      // 125: aastore
      // 126: dup_x1
      // 127: swap
      // 128: bipush 3
      // 129: swap
      // 12a: aastore
      // 12b: dup_x1
      // 12c: swap
      // 12d: bipush 2
      // 12e: swap
      // 12f: aastore
      // 130: dup_x1
      // 131: swap
      // 132: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 135: bipush 1
      // 136: swap
      // 137: aastore
      // 138: dup_x1
      // 139: swap
      // 13a: bipush 0
      // 13b: swap
      // 13c: aastore
      // 13d: invokestatic a/iu.n ([Ljava/lang/Object;)F
      // 140: fstore 10
      // 142: iload 7
      // 144: ifeq 0a2
      // 147: iload 7
      // 149: ifeq 074
      // 14c: fload 10
      // 14e: freturn
      // try (23 -> 28): 29 a/Pl
      // try (26 -> 34): 35 a/Pl
      // try (76 -> 84): 85 a/Pl
      // try (80 -> 91): 92 a/Pl
   }

   @Override
   public float z(Pg var1, zr var2) {
      return EnchantmentHelper.getTridentSpinAttackStrength(zd.U(var1), su.U(var2));
   }

   private static float U(Object[] var0) {
      long var5 = (Long)var0[3];
      DataComponentType var3 = (DataComponentType)var0[1];
      DamageSource var1 = (DamageSource)var0[4];
      Entity var4 = (Entity)var0[2];
      float var7 = (Float)var0[5];
      var5 = a ^ var5;
      long var8 = var5 ^ 28007849456645L;
      ItemEnchantments var11 = ((ItemStack)var0[0]).getEnchantments();
      int var10000 = a<"c">(692209602770804547L, var5);
      Iterator var12 = var11.keySet().iterator();
      int var10 = var10000;

      while (true) {
         if (var12.hasNext()) {
            Holder var13 = (Holder)var12.next();
            if (-2080458248971567843L <= var5) {
               Enchantment var15 = (Enchantment)var13.value();
               int var10001 = var11.getLevel(var13);
               Object[] var10008 = new Object[]{null, null, null, null, null, var1, var7};
               var10008[4] = var8;
               var10008[3] = var4;
               var10008[2] = var3;
               var10008[1] = var10001;
               var10008[0] = var15;
               var16 = n(var10008);
               if (var10 == 0) {
                  break;
               }

               var7 = var16;
            }

            if (var10 != 0) {
               continue;
            }
         }

         var16 = var7;
         break;
      }

      return var16;
   }

   private static float n(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 0
      // 01: dup
      // 02: bipush 4
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 5
      // 0c: dup
      // 0d: bipush 6
      // 0f: aaload
      // 10: checkcast java/lang/Float
      // 13: invokevirtual java/lang/Float.floatValue ()F
      // 16: fstore 2
      // 17: dup
      // 18: bipush 5
      // 19: aaload
      // 1a: checkcast net/minecraft/world/damagesource/DamageSource
      // 1d: astore 3
      // 1e: dup
      // 1f: bipush 3
      // 20: aaload
      // 21: checkcast net/minecraft/world/entity/Entity
      // 24: astore 4
      // 26: pop
      // 27: getstatic a/iu.a J
      // 2a: lload 5
      // 2c: lxor
      // 2d: lstore 5
      // 2f: lload 5
      // 31: dup2
      // 32: ldc2_w 11131883771806
      // 35: lxor
      // 36: lstore 9
      // 38: pop2
      // 39: ldc2_w 8675950388554231487
      // 3c: lload 5
      // 3e: invokedynamic c (JJ)I bsm=a/iu.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43: aload 0
      // 44: bipush 0
      // 45: aaload
      // 46: checkcast net/minecraft/world/item/enchantment/Enchantment
      // 49: aload 0
      // 4a: bipush 2
      // 4b: aaload
      // 4c: checkcast net/minecraft/core/component/DataComponentType
      // 4f: invokevirtual net/minecraft/world/item/enchantment/Enchantment.getEffects (Lnet/minecraft/core/component/DataComponentType;)Ljava/util/List;
      // 52: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 57: astore 12
      // 59: istore 11
      // 5b: aload 12
      // 5d: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 62: ifeq e7
      // 65: aload 12
      // 67: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 6c: checkcast net/minecraft/world/item/enchantment/ConditionalEffect
      // 6f: astore 13
      // 71: aload 13
      // 73: iload 11
      // 75: ifeq ca
      // 78: invokevirtual net/minecraft/world/item/enchantment/ConditionalEffect.requirements ()Ljava/util/Optional;
      // 7b: lload 9
      // 7d: aload 4
      // 7f: aload 3
      // 80: bipush 4
      // 81: anewarray 4
      // 84: dup_x1
      // 85: swap
      // 86: bipush 3
      // 87: swap
      // 88: aastore
      // 89: dup_x1
      // 8a: swap
      // 8b: bipush 2
      // 8c: swap
      // 8d: aastore
      // 8e: dup_x2
      // 8f: dup_x2
      // 90: pop
      // 91: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 94: bipush 1
      // 95: swap
      // 96: aastore
      // 97: dup_x1
      // 98: swap
      // 99: bipush 0
      // 9a: swap
      // 9b: aastore
      // 9c: invokestatic a/iu.R ([Ljava/lang/Object;)Z
      // 9f: lload 5
      // a1: lconst_0
      // a2: lcmp
      // a3: iflt e4
      // a6: ifeq e2
      // a9: goto b7
      // ac: ldc2_w 8676129795793878127
      // af: lload 5
      // b1: invokedynamic c (Ljava/lang/Object;JJ)La/Pl; bsm=a/iu.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b6: athrow
      // b7: aload 13
      // b9: invokevirtual net/minecraft/world/item/enchantment/ConditionalEffect.effect ()Ljava/lang/Object;
      // bc: goto ca
      // bf: ldc2_w 8676129795793878127
      // c2: lload 5
      // c4: invokedynamic c (Ljava/lang/Object;JJ)La/Pl; bsm=a/iu.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c9: athrow
      // ca: checkcast net/minecraft/world/item/enchantment/effects/EnchantmentValueEffect
      // cd: aload 0
      // ce: bipush 1
      // cf: aaload
      // d0: checkcast java/lang/Integer
      // d3: invokevirtual java/lang/Integer.intValue ()I
      // d6: aload 4
      // d8: invokevirtual net/minecraft/world/entity/Entity.getRandom ()Lnet/minecraft/util/RandomSource;
      // db: fload 2
      // dc: invokeinterface net/minecraft/world/item/enchantment/effects/EnchantmentValueEffect.process (ILnet/minecraft/util/RandomSource;F)F 4
      // e1: fstore 2
      // e2: iload 11
      // e4: ifne 5b
      // e7: fload 2
      // e8: freturn
      // try (56 -> 93): 94 a/Pl
      // try (59 -> 100): 101 a/Pl
   }

   private static boolean R(Object[] param0) {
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
      // 04: checkcast java/util/Optional
      // 07: astore 5
      // 09: dup
      // 0a: bipush 3
      // 0b: aaload
      // 0c: checkcast net/minecraft/world/damagesource/DamageSource
      // 0f: astore 2
      // 10: dup
      // 11: bipush 2
      // 12: aaload
      // 13: checkcast net/minecraft/world/entity/Entity
      // 16: astore 1
      // 17: dup
      // 18: bipush 1
      // 19: aaload
      // 1a: checkcast java/lang/Long
      // 1d: invokevirtual java/lang/Long.longValue ()J
      // 20: lstore 3
      // 21: pop
      // 22: getstatic a/iu.a J
      // 25: lload 3
      // 26: lxor
      // 27: lstore 3
      // 28: lload 3
      // 29: dup2
      // 2a: ldc2_w 59325285586125
      // 2d: lxor
      // 2e: lstore 6
      // 30: pop2
      // 31: ldc2_w -6196789260984894586
      // 34: lload 3
      // 35: invokedynamic c (JJ)I bsm=a/iu.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a: istore 8
      // 3c: aload 5
      // 3e: invokevirtual java/util/Optional.isEmpty ()Z
      // 41: iload 8
      // 43: ifne a4
      // 46: ifne a3
      // 49: goto 56
      // 4c: ldc2_w -6196725024087200248
      // 4f: lload 3
      // 50: invokedynamic c (Ljava/lang/Object;JJ)La/Pl; bsm=a/iu.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55: athrow
      // 56: aload 5
      // 58: invokevirtual java/util/Optional.get ()Ljava/lang/Object;
      // 5b: checkcast net/minecraft/world/level/storage/loot/predicates/LootItemCondition
      // 5e: aload 1
      // 5f: aload 2
      // 60: lload 6
      // 62: bipush 4
      // 63: anewarray 4
      // 66: dup_x2
      // 67: dup_x2
      // 68: pop
      // 69: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 6c: bipush 3
      // 6d: swap
      // 6e: aastore
      // 6f: dup_x1
      // 70: swap
      // 71: bipush 2
      // 72: swap
      // 73: aastore
      // 74: dup_x1
      // 75: swap
      // 76: bipush 1
      // 77: swap
      // 78: aastore
      // 79: dup_x1
      // 7a: swap
      // 7b: bipush 0
      // 7c: swap
      // 7d: aastore
      // 7e: invokestatic a/iu.m ([Ljava/lang/Object;)Z
      // 81: iload 8
      // 83: ifne a4
      // 86: goto 93
      // 89: ldc2_w -6196725024087200248
      // 8c: lload 3
      // 8d: invokedynamic c (Ljava/lang/Object;JJ)La/Pl; bsm=a/iu.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 92: athrow
      // 93: ifeq a7
      // 96: goto a3
      // 99: ldc2_w -6196725024087200248
      // 9c: lload 3
      // 9d: invokedynamic c (Ljava/lang/Object;JJ)La/Pl; bsm=a/iu.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a2: athrow
      // a3: bipush 1
      // a4: goto a8
      // a7: bipush 0
      // a8: ireturn
      // try (37 -> 42): 43 a/Pl
      // try (41 -> 80): 81 a/Pl
      // try (47 -> 86): 87 a/Pl
   }

   private static boolean m(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 0
      // 001: dup
      // 002: bipush 1
      // 003: aaload
      // 004: checkcast net/minecraft/world/entity/Entity
      // 007: astore 4
      // 009: dup
      // 00a: bipush 3
      // 00b: aaload
      // 00c: checkcast java/lang/Long
      // 00f: invokevirtual java/lang/Long.longValue ()J
      // 012: lstore 2
      // 013: dup
      // 014: bipush 0
      // 015: aaload
      // 016: checkcast net/minecraft/world/level/storage/loot/predicates/LootItemCondition
      // 019: astore 1
      // 01a: dup
      // 01b: bipush 2
      // 01c: aaload
      // 01d: checkcast net/minecraft/world/damagesource/DamageSource
      // 020: astore 5
      // 022: pop
      // 023: getstatic a/iu.a J
      // 026: lload 2
      // 027: lxor
      // 028: lstore 2
      // 029: ldc2_w -345463888661615950
      // 02c: lload 2
      // 02d: invokedynamic c (JJ)I bsm=a/iu.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 032: istore 6
      // 034: aload 1
      // 035: iload 6
      // 037: ifne 0af
      // 03a: instanceof net/minecraft/world/level/storage/loot/predicates/DamageSourceCondition
      // 03d: ifeq 0ae
      // 040: goto 04d
      // 043: ldc2_w -345385190961348804
      // 046: lload 2
      // 047: invokedynamic c (Ljava/lang/Object;JJ)La/Pl; bsm=a/iu.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04c: athrow
      // 04d: aload 1
      // 04e: checkcast net/minecraft/world/level/storage/loot/predicates/DamageSourceCondition
      // 051: astore 7
      // 053: aload 7
      // 055: invokevirtual net/minecraft/world/level/storage/loot/predicates/DamageSourceCondition.predicate ()Ljava/util/Optional;
      // 058: invokevirtual java/util/Optional.isEmpty ()Z
      // 05b: iload 6
      // 05d: ifne 0a9
      // 060: ifne 0a8
      // 063: goto 070
      // 066: ldc2_w -345385190961348804
      // 069: lload 2
      // 06a: invokedynamic c (Ljava/lang/Object;JJ)La/Pl; bsm=a/iu.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06f: athrow
      // 070: aload 7
      // 072: invokevirtual net/minecraft/world/level/storage/loot/predicates/DamageSourceCondition.predicate ()Ljava/util/Optional;
      // 075: invokevirtual java/util/Optional.get ()Ljava/lang/Object;
      // 078: checkcast net/minecraft/advancements/predicates/DamageSourcePredicate
      // 07b: aconst_null
      // 07c: aload 4
      // 07e: invokevirtual net/minecraft/world/entity/Entity.position ()Lnet/minecraft/world/phys/Vec3;
      // 081: aload 5
      // 083: invokevirtual net/minecraft/advancements/predicates/DamageSourcePredicate.matches (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/damagesource/DamageSource;)Z
      // 086: iload 6
      // 088: ifne 0a9
      // 08b: goto 098
      // 08e: ldc2_w -345385190961348804
      // 091: lload 2
      // 092: invokedynamic c (Ljava/lang/Object;JJ)La/Pl; bsm=a/iu.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 097: athrow
      // 098: ifeq 0ac
      // 09b: goto 0a8
      // 09e: ldc2_w -345385190961348804
      // 0a1: lload 2
      // 0a2: invokedynamic c (Ljava/lang/Object;JJ)La/Pl; bsm=a/iu.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a7: athrow
      // 0a8: bipush 1
      // 0a9: goto 0ad
      // 0ac: bipush 0
      // 0ad: ireturn
      // 0ae: aload 1
      // 0af: iload 6
      // 0b1: ifne 184
      // 0b4: instanceof net/minecraft/world/level/storage/loot/predicates/LootItemEntityPropertyCondition
      // 0b7: ifeq 183
      // 0ba: goto 0c7
      // 0bd: ldc2_w -345385190961348804
      // 0c0: lload 2
      // 0c1: invokedynamic c (Ljava/lang/Object;JJ)La/Pl; bsm=a/iu.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c6: athrow
      // 0c7: aload 1
      // 0c8: checkcast net/minecraft/world/level/storage/loot/predicates/LootItemEntityPropertyCondition
      // 0cb: astore 7
      // 0cd: getstatic a/Vy.S [I
      // 0d0: aload 7
      // 0d2: invokevirtual net/minecraft/world/level/storage/loot/predicates/LootItemEntityPropertyCondition.entityTarget ()Lnet/minecraft/world/level/storage/loot/LootContext$EntityTarget;
      // 0d5: invokevirtual net/minecraft/world/level/storage/loot/LootContext$EntityTarget.ordinal ()I
      // 0d8: iaload
      // 0d9: tableswitch 58 1 3 27 42 50
      // 0f4: aload 4
      // 0f6: goto 114
      // 0f9: ldc2_w -345385190961348804
      // 0fc: lload 2
      // 0fd: invokedynamic c (Ljava/lang/Object;JJ)La/Pl; bsm=a/iu.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 102: athrow
      // 103: aload 5
      // 105: invokevirtual net/minecraft/world/damagesource/DamageSource.getEntity ()Lnet/minecraft/world/entity/Entity;
      // 108: goto 114
      // 10b: aload 5
      // 10d: invokevirtual net/minecraft/world/damagesource/DamageSource.getDirectEntity ()Lnet/minecraft/world/entity/Entity;
      // 110: goto 114
      // 113: aconst_null
      // 114: astore 8
      // 116: aload 8
      // 118: ifnull 181
      // 11b: aload 7
      // 11d: invokevirtual net/minecraft/world/level/storage/loot/predicates/LootItemEntityPropertyCondition.predicate ()Ljava/util/Optional;
      // 120: invokevirtual java/util/Optional.isEmpty ()Z
      // 123: iload 6
      // 125: ifne 17e
      // 128: goto 135
      // 12b: ldc2_w -345385190961348804
      // 12e: lload 2
      // 12f: invokedynamic c (Ljava/lang/Object;JJ)La/Pl; bsm=a/iu.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 134: athrow
      // 135: ifne 17d
      // 138: goto 145
      // 13b: ldc2_w -345385190961348804
      // 13e: lload 2
      // 13f: invokedynamic c (Ljava/lang/Object;JJ)La/Pl; bsm=a/iu.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 144: athrow
      // 145: aload 7
      // 147: invokevirtual net/minecraft/world/level/storage/loot/predicates/LootItemEntityPropertyCondition.predicate ()Ljava/util/Optional;
      // 14a: invokevirtual java/util/Optional.get ()Ljava/lang/Object;
      // 14d: checkcast net/minecraft/advancements/predicates/entity/EntityPredicate
      // 150: aconst_null
      // 151: aload 4
      // 153: invokevirtual net/minecraft/world/entity/Entity.position ()Lnet/minecraft/world/phys/Vec3;
      // 156: aload 8
      // 158: invokevirtual net/minecraft/advancements/predicates/entity/EntityPredicate.matches (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/entity/Entity;)Z
      // 15b: iload 6
      // 15d: ifne 17e
      // 160: goto 16d
      // 163: ldc2_w -345385190961348804
      // 166: lload 2
      // 167: invokedynamic c (Ljava/lang/Object;JJ)La/Pl; bsm=a/iu.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16c: athrow
      // 16d: ifeq 181
      // 170: goto 17d
      // 173: ldc2_w -345385190961348804
      // 176: lload 2
      // 177: invokedynamic c (Ljava/lang/Object;JJ)La/Pl; bsm=a/iu.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17c: athrow
      // 17d: bipush 1
      // 17e: goto 182
      // 181: bipush 0
      // 182: ireturn
      // 183: aload 1
      // 184: instanceof net/minecraft/world/level/storage/loot/predicates/AllOfCondition
      // 187: iload 6
      // 189: ifne 1fd
      // 18c: ifeq 1fc
      // 18f: goto 19c
      // 192: ldc2_w -345385190961348804
      // 195: lload 2
      // 196: invokedynamic c (Ljava/lang/Object;JJ)La/Pl; bsm=a/iu.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19b: athrow
      // 19c: aload 5
      // 19e: getstatic net/minecraft/tags/DamageTypeTags.IS_FIRE Lnet/minecraft/tags/TagKey;
      // 1a1: lconst_1
      // 1a2: lload 2
      // 1a3: lcmp
      // 1a4: ifge 1de
      // 1a7: iload 6
      // 1a9: ifne 1de
      // 1ac: goto 1b9
      // 1af: ldc2_w -345385190961348804
      // 1b2: lload 2
      // 1b3: invokedynamic c (Ljava/lang/Object;JJ)La/Pl; bsm=a/iu.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b8: athrow
      // 1b9: invokevirtual net/minecraft/world/damagesource/DamageSource.is (Lnet/minecraft/tags/TagKey;)Z
      // 1bc: ifeq 1fa
      // 1bf: goto 1cc
      // 1c2: ldc2_w -345385190961348804
      // 1c5: lload 2
      // 1c6: invokedynamic c (Ljava/lang/Object;JJ)La/Pl; bsm=a/iu.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cb: athrow
      // 1cc: aload 5
      // 1ce: getstatic net/minecraft/tags/DamageTypeTags.BYPASSES_INVULNERABILITY Lnet/minecraft/tags/TagKey;
      // 1d1: goto 1de
      // 1d4: ldc2_w -345385190961348804
      // 1d7: lload 2
      // 1d8: invokedynamic c (Ljava/lang/Object;JJ)La/Pl; bsm=a/iu.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1dd: athrow
      // 1de: invokevirtual net/minecraft/world/damagesource/DamageSource.is (Lnet/minecraft/tags/TagKey;)Z
      // 1e1: iload 6
      // 1e3: ifne 1f7
      // 1e6: ifne 1fa
      // 1e9: goto 1f6
      // 1ec: ldc2_w -345385190961348804
      // 1ef: lload 2
      // 1f0: invokedynamic c (Ljava/lang/Object;JJ)La/Pl; bsm=a/iu.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f5: athrow
      // 1f6: bipush 1
      // 1f7: goto 1fb
      // 1fa: bipush 0
      // 1fb: ireturn
      // 1fc: bipush 0
      // 1fd: ireturn
      // try (31 -> 36): 37 a/Pl
      // try (44 -> 50): 51 a/Pl
      // try (49 -> 66): 67 a/Pl
      // try (55 -> 72): 73 a/Pl
      // try (82 -> 86): 87 a/Pl
      // try (94 -> 102): 102 a/Pl
      // try (114 -> 121): 122 a/Pl
      // try (116 -> 127): 128 a/Pl
      // try (126 -> 143): 144 a/Pl
      // try (132 -> 149): 150 a/Pl
      // try (159 -> 163): 164 a/Pl
      // try (162 -> 176): 177 a/Pl
      // try (168 -> 183): 184 a/Pl
      // try (181 -> 190): 191 a/Pl
      // try (195 -> 199): 200 a/Pl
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
         case 0 -> 37;
         case 1 -> 55;
         case 2 -> 35;
         case 3 -> 31;
         case 4 -> 17;
         case 5 -> 26;
         case 6 -> 43;
         case 7 -> 8;
         case 8 -> 7;
         case 9 -> 46;
         case 10 -> 58;
         case 11 -> 47;
         case 12 -> 14;
         case 13 -> 52;
         case 14 -> 41;
         case 15 -> 49;
         case 16 -> 38;
         case 17 -> 51;
         case 18 -> 2;
         case 19 -> 60;
         case 20 -> 42;
         case 21 -> 27;
         case 22 -> 40;
         case 23 -> 54;
         case 24 -> 50;
         case 25 -> 29;
         case 26 -> 62;
         case 27 -> 23;
         case 28 -> 30;
         case 29 -> 56;
         case 30 -> 48;
         case 31 -> 44;
         case 32 -> 22;
         case 33 -> 16;
         case 34 -> 18;
         case 35 -> 11;
         case 36 -> 53;
         case 37 -> 59;
         case 38 -> 25;
         case 39 -> 32;
         case 40 -> 57;
         case 41 -> 39;
         case 42 -> 21;
         case 43 -> 20;
         case 44 -> 13;
         case 45 -> 6;
         case 46 -> 1;
         case 47 -> 19;
         case 48 -> 36;
         case 49 -> 63;
         case 50 -> 15;
         case 51 -> 28;
         case 52 -> 0;
         case 53 -> 4;
         case 54 -> 33;
         case 55 -> 10;
         case 56 -> 61;
         case 57 -> 24;
         case 58 -> 9;
         case 59 -> 34;
         case 60 -> 12;
         case 61 -> 5;
         case 62 -> 45;
         default -> 3;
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
      b[0] = "\u0013ed\u0001";
      b[1] = int.class;
      c[1] = "java/lang/Integer";
      b[2] = "*\u001c\u0011R";
      b[3] = ")x(i";
      b[4] = "UmN}2\u0011^b_2S\u001fUi[h";
      b[5] = "o@6Y'\tp_3iA47\t,\u000e$VqTvR\u0018";
      b[6] = "\u0017\u0013${\u0013FQ\u0014>&z\u0012.M3b@@\u0010\u000b.~\u001b{\u0014\u001a$\"AER\u00078yz";
      b[7] = "Dw\u001c]5S[h\u0019mzn\u001c>\u0006\n6\fZc\\V\n";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, iu.class.getClassLoader());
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
            var12 = b(314706347233797L, 0L);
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
            var23 = b(314706347233797L, 0L);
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
            var23 = b(314706347233797L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 228 && var8 != 'D' && var8 != 201 && var8 != 198) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'K') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'c') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 228) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'D') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 201) {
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
         throw new RuntimeException("a/iu" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
