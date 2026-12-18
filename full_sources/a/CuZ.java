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
import java.util.Iterator;
import java.util.List;
import java.util.AbstractMap.SimpleImmutableEntry;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BowItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.alchemy.Potion;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import org.jspecify.annotations.Nullable;

public class CuZ implements vW {
   private static final ClassValue<Boolean> G;
   private static final ClassValue<Boolean> n;
   private static final ClassValue<Boolean> h;
   private static final long a = odd.zo(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[8];
   private static final String[] c = new String[8];

   @Override
   public Pg F(CNH var1) {
      long var2 = a ^ 74257853644259L;
      long var4 = var2 ^ 22325812484664L;
      Object[] var10006 = new Object[]{null, null, 1};
      var10006[1] = var4;
      var10006[0] = var1;
      return new zd(b(var10006));
   }

   @Override
   public Pg k(CNH var1, int var2) {
      long var3 = a ^ 58007333704925L;
      long var5 = var3 ^ 108878501425926L;
      Object[] var10006 = new Object[]{null, null, var2};
      var10006[1] = var5;
      var10006[0] = var1;
      return new zd(b(var10006));
   }

   @Override
   public Pg K(CNH var1, CN1 var2) {
      long var3 = a ^ 130271862517956L;
      long var5 = var3 ^ 118438473201851L;
      long var7 = var3 ^ 37095279515423L;
      Object[] var10004 = new Object[]{null, null, 1};
      var10004[1] = var7;
      var10004[0] = var1;
      ItemStack var9 = b(var10004);
      var9.set(DataComponents.POTION_CONTENTS, new PotionContents(a.G.i.F(new Object[]{var5, var2})));
      return new zd(var9);
   }

   private static ItemStack b(Object[] param0) {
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
      // 04: checkcast a/CNH
      // 07: astore 1
      // 08: dup
      // 09: bipush 1
      // 0a: aaload
      // 0b: checkcast java/lang/Long
      // 0e: invokevirtual java/lang/Long.longValue ()J
      // 11: lstore 3
      // 12: pop
      // 13: getstatic a/CuZ.a J
      // 16: lload 3
      // 17: lxor
      // 18: lstore 3
      // 19: lload 3
      // 1a: dup2
      // 1b: ldc2_w 22082766141023
      // 1e: lxor
      // 1f: lstore 5
      // 21: pop2
      // 22: ldc2_w -6351503496799863322
      // 25: lload 3
      // 26: invokedynamic I (JJ)I bsm=a/CuZ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b: getstatic a/G.u La/GU;
      // 2e: lload 5
      // 30: aload 1
      // 31: bipush 2
      // 32: anewarray 4
      // 35: dup_x1
      // 36: swap
      // 37: bipush 1
      // 38: swap
      // 39: aastore
      // 3a: dup_x2
      // 3b: dup_x2
      // 3c: pop
      // 3d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 40: bipush 0
      // 41: swap
      // 42: aastore
      // 43: invokevirtual a/GU.F ([Ljava/lang/Object;)Lnet/minecraft/core/Holder;
      // 46: astore 8
      // 48: istore 7
      // 4a: aload 8
      // 4c: iload 7
      // 4e: ifeq 8d
      // 51: invokeinterface net/minecraft/core/Holder.areComponentsBound ()Z 1
      // 56: ifne 8f
      // 59: goto 66
      // 5c: ldc2_w -6351742746476394153
      // 5f: lload 3
      // 60: invokedynamic I (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/CuZ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 65: athrow
      // 66: aload 8
      // 68: invokeinterface net/minecraft/core/Holder.value ()Ljava/lang/Object; 1
      // 6d: checkcast net/minecraft/world/item/Item
      // 70: aload 8
      // 72: invokeinterface net/minecraft/core/Holder.value ()Ljava/lang/Object; 1
      // 77: checkcast net/minecraft/world/item/Item
      // 7a: invokevirtual net/minecraft/world/item/Item.components ()Lnet/minecraft/core/component/DataComponentMap;
      // 7d: invokestatic net/minecraft/core/Holder.direct (Ljava/lang/Object;Lnet/minecraft/core/component/DataComponentMap;)Lnet/minecraft/core/Holder;
      // 80: goto 8d
      // 83: ldc2_w -6351742746476394153
      // 86: lload 3
      // 87: invokedynamic I (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/CuZ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8c: athrow
      // 8d: astore 8
      // 8f: new net/minecraft/world/item/ItemStack
      // 92: dup
      // 93: aload 8
      // 95: aload 0
      // 96: bipush 2
      // 97: aaload
      // 98: checkcast java/lang/Integer
      // 9b: invokevirtual java/lang/Integer.intValue ()I
      // 9e: invokespecial net/minecraft/world/item/ItemStack.<init> (Lnet/minecraft/core/Holder;I)V
      // a1: areturn
      // try (46 -> 51): 52 java/lang/MatchException
      // try (49 -> 64): 65 java/lang/MatchException
   }

   @Override
   public List<CNH> P() {
      long var1 = a ^ 97690128269804L;
      int var10000 = a<"I">(-7487551316157892733L, var1);
      ArrayList var4 = new ArrayList(BuiltInRegistries.ITEM.size());
      int var3 = var10000;
      Iterator var5 = BuiltInRegistries.ITEM.iterator();

      while (true) {
         if (var5.hasNext()) {
            Item var6 = (Item)var5.next();

            try {
               var8 = var4;
               if (var3 != 0) {
                  break;
               }

               var4.add(U(var6));
               if (var3 == 0) {
                  continue;
               }
            } catch (MatchException var7) {
               throw a<"I">(var7, -7487724008476019045L, var1);
            }
         }

         var8 = var4;
         break;
      }

      return var8;
   }

   @Override
   public boolean N(CNH var1) {
      return a.G.u.Y(new Object[]{var1});
   }

   @Override
   public String f(CNH var1) {
      return g(var1).getDescriptionId();
   }

   @Override
   public boolean n(CNH var1, E5 var2) {
      return k(g(var1), var2);
   }

   @Override
   public boolean y(CNH var1, CNc var2) {
      return g(var1).builtInRegistryHolder().is(z(var2));
   }

   @Override
   public int T(CNH var1) {
      return Item.getId(g(var1));
   }

   @Override
   public @Nullable CNH r(int param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/CuZ.a J
      // 03: ldc2_w 26586981550309
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 1233982725298785059
      // 0b: lload 2
      // 0c: invokedynamic I (JJ)I bsm=a/CuZ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 4
      // 13: iload 1
      // 14: iload 4
      // 16: ifeq 2a
      // 19: iflt 47
      // 1c: goto 29
      // 1f: ldc2_w 1233707402460462994
      // 22: lload 2
      // 23: invokedynamic I (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/CuZ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28: athrow
      // 29: iload 1
      // 2a: iload 4
      // 2c: ifeq 56
      // 2f: getstatic net/minecraft/core/registries/BuiltInRegistries.ITEM Lnet/minecraft/core/DefaultedRegistry;
      // 32: invokeinterface net/minecraft/core/DefaultedRegistry.size ()I 1
      // 37: if_icmplt 55
      // 3a: goto 47
      // 3d: ldc2_w 1233707402460462994
      // 40: lload 2
      // 41: invokedynamic I (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/CuZ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46: athrow
      // 47: aconst_null
      // 48: goto 5c
      // 4b: ldc2_w 1233707402460462994
      // 4e: lload 2
      // 4f: invokedynamic I (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/CuZ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54: athrow
      // 55: iload 1
      // 56: invokestatic net/minecraft/world/item/Item.byId (I)Lnet/minecraft/world/item/Item;
      // 59: invokestatic a/CuZ.U (Lnet/minecraft/world/item/Item;)La/CNH;
      // 5c: areturn
      // try (8 -> 12): 13 java/lang/MatchException
      // try (18 -> 23): 24 java/lang/MatchException
      // try (20 -> 30): 30 java/lang/MatchException
   }

   @Override
   public List<CN1> E() {
      long var1 = a ^ 58809335380837L;
      int var10000 = a<"I">(2494908545305791754L, var1);
      ArrayList var4 = new ArrayList(BuiltInRegistries.POTION.size());
      int var3 = var10000;
      Iterator var5 = BuiltInRegistries.POTION.iterator();

      while (true) {
         if (var5.hasNext()) {
            Potion var6 = (Potion)var5.next();

            try {
               var8 = var4;
               if (var3 != 0) {
                  break;
               }

               var4.add((CN1)a.G.i.u(new Object[]{var6}));
               if (var3 == 0) {
                  continue;
               }
            } catch (MatchException var7) {
               throw a<"I">(var7, 2494764439764519954L, var1);
            }
         }

         var8 = var4;
         break;
      }

      return var8;
   }

   @Override
   public List<rE> K(CN1 var1) {
      long var2 = a ^ 18471845781502L;
      long var4 = var2 ^ 14360706013057L;
      ArrayList var6 = new ArrayList();
      ((Potion)a.G.i.F(new Object[]{var4, var1}).value()).getEffects().forEach(var1x -> var6.add(q.f(var1x)));
      return var6;
   }

   @Override
   public float Y(int var1) {
      return BowItem.getPowerForTime(var1);
   }

   public static CNH U(Item var0) {
      return (CNH)a.G.u.u(new Object[]{var0});
   }

   public static Item g(CNH var0) {
      long var1 = a ^ 99186654633808L;
      long var3 = var1 ^ 79125685032751L;
      return (Item)a.G.u.F(new Object[]{var3, var0}).value();
   }

   public static TagKey<Item> z(CNc var0) {
      return TagKey.create(Registries.ITEM, sU.X(var0.O()));
   }

   public static boolean k(Item param0, E5 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/CuZ.a J
      // 003: ldc2_w 93354821734230
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -7589458720090851015
      // 00b: lload 2
      // 00c: invokedynamic I (JJ)I bsm=a/CuZ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: istore 4
      // 013: getstatic a/Sb.T [I
      // 016: iload 4
      // 018: ifne 102
      // 01b: aload 1
      // 01c: invokevirtual a/E5.ordinal ()I
      // 01f: iaload
      // 020: tableswitch 74 1 12 94 101 129 136 143 150 157 164 171 178 197 216
      // 060: ldc2_w -7589604887230973919
      // 063: lload 2
      // 064: invokedynamic I (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/CuZ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 069: athrow
      // 06a: new java/lang/MatchException
      // 06d: dup
      // 06e: aconst_null
      // 06f: aconst_null
      // 070: invokespecial java/lang/MatchException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 073: athrow
      // 074: ldc2_w -7589604887230973919
      // 077: lload 2
      // 078: invokedynamic I (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/CuZ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07d: athrow
      // 07e: aload 0
      // 07f: instanceof net/minecraft/world/item/BlockItem
      // 082: goto 108
      // 085: aload 0
      // 086: invokevirtual java/lang/Object.getClass ()Ljava/lang/Class;
      // 089: ldc_w net/minecraft/world/item/BlockItem
      // 08c: if_acmpne 09d
      // 08f: bipush 1
      // 090: goto 108
      // 093: ldc2_w -7589604887230973919
      // 096: lload 2
      // 097: invokedynamic I (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/CuZ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09c: athrow
      // 09d: bipush 0
      // 09e: goto 108
      // 0a1: aload 0
      // 0a2: instanceof net/minecraft/world/item/StandingAndWallBlockItem
      // 0a5: goto 108
      // 0a8: aload 0
      // 0a9: instanceof net/minecraft/world/item/BowItem
      // 0ac: goto 108
      // 0af: aload 0
      // 0b0: instanceof net/minecraft/world/item/CrossbowItem
      // 0b3: goto 108
      // 0b6: aload 0
      // 0b7: instanceof net/minecraft/world/item/ProjectileWeaponItem
      // 0ba: goto 108
      // 0bd: aload 0
      // 0be: instanceof net/minecraft/world/item/AxeItem
      // 0c1: goto 108
      // 0c4: aload 0
      // 0c5: instanceof net/minecraft/world/item/MaceItem
      // 0c8: goto 108
      // 0cb: aload 0
      // 0cc: instanceof net/minecraft/world/item/BundleItem
      // 0cf: goto 108
      // 0d2: getstatic a/CuZ.G Ljava/lang/ClassValue;
      // 0d5: aload 0
      // 0d6: invokevirtual java/lang/Object.getClass ()Ljava/lang/Class;
      // 0d9: invokevirtual java/lang/ClassValue.get (Ljava/lang/Class;)Ljava/lang/Object;
      // 0dc: checkcast java/lang/Boolean
      // 0df: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 0e2: goto 108
      // 0e5: getstatic a/CuZ.n Ljava/lang/ClassValue;
      // 0e8: aload 0
      // 0e9: invokevirtual java/lang/Object.getClass ()Ljava/lang/Class;
      // 0ec: invokevirtual java/lang/ClassValue.get (Ljava/lang/Class;)Ljava/lang/Object;
      // 0ef: checkcast java/lang/Boolean
      // 0f2: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 0f5: goto 108
      // 0f8: getstatic a/CuZ.h Ljava/lang/ClassValue;
      // 0fb: aload 0
      // 0fc: invokevirtual java/lang/Object.getClass ()Ljava/lang/Class;
      // 0ff: invokevirtual java/lang/ClassValue.get (Ljava/lang/Class;)Ljava/lang/Object;
      // 102: checkcast java/lang/Boolean
      // 105: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 108: ireturn
      // try (8 -> 15): 15 java/lang/MatchException
      // try (11 -> 25): 25 java/lang/MatchException
      // try (32 -> 38): 38 java/lang/MatchException
   }

   private static ClassValue o(Object... var0) {
      return new GQ((String)var0[0], (Class[])var0[1]);
   }

   static {
      long var9 = a ^ 96515442046182L;
      a();
      Cipher var1;
      Cipher var10000 = var1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var9 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var2 = 1; var2 < 8; var2++) {
         var10003[var2] = (byte)(var9 << var2 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var0 = new String[3];
      int var6 = 0;
      String var5 = "zMÁ\u0083Lk3U½ÿ\u0093È\u00ad%#KSí\u000eàvûÉ¹\b®\u0010 ÃX£«0\b+7N60ñd\u0080";
      int var7 = "zMÁ\u0083Lk3U½ÿ\u0093È\u00ad%#KSí\u000eàvûÉ¹\b®\u0010 ÃX£«0\b+7N60ñd\u0080".length();
      char var4 = 24;
      int var3 = -1;

      while (true) {
         byte[] var8 = var1.doFinal(var5.substring(++var3, var3 + var4).getBytes("ISO-8859-1"));
         String var13 = a(var8).intern();
         byte var10001 = -1;
         var0[var6++] = var13;
         if ((var3 += var4) >= var7) {
            G = o(var0[2], new Class[]{Level.class, Player.class, InteractionHand.class});
            n = o(var0[1], new Class[]{UseOnContext.class});
            h = o(var0[0], new Class[]{ItemStack.class, Player.class, LivingEntity.class, InteractionHand.class});
            return;
         }

         var4 = var5.charAt(var3);
      }
   }

   private static MatchException a(MatchException var0) {
      return var0;
   }

   private static String a(byte[] var0) {
      int var1 = 0;
      int var2;
      char[] var3 = new char[var2 = var0.length];

      for (int var4 = 0; var4 < var2; var4++) {
         int var5;
         if ((var5 = 255 & var0[var4]) < 192) {
            var3[var1++] = (char)var5;
         } else if (var5 < 224) {
            char var6 = (char)((char)(var5 & 31) << 6);
            byte var8 = var0[++var4];
            var6 = (char)(var6 | (char)(var8 & 63));
            var3[var1++] = var6;
         } else if (var4 < var2 - 2) {
            char var12 = (char)((char)(var5 & 15) << '\f');
            byte var9 = var0[++var4];
            var12 = (char)(var12 | (char)(var9 & 63) << 6);
            var9 = var0[++var4];
            var12 = (char)(var12 | (char)(var9 & 63));
            var3[var1++] = var12;
         }
      }

      return new String(var3, 0, var1);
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
         case 0 -> 20;
         case 1 -> 53;
         case 2 -> 59;
         case 3 -> 4;
         case 4 -> 39;
         case 5 -> 15;
         case 6 -> 62;
         case 7 -> 31;
         case 8 -> 25;
         case 9 -> 7;
         case 10 -> 0;
         case 11 -> 56;
         case 12 -> 11;
         case 13 -> 5;
         case 14 -> 3;
         case 15 -> 48;
         case 16 -> 40;
         case 17 -> 28;
         case 18 -> 26;
         case 19 -> 34;
         case 20 -> 42;
         case 21 -> 23;
         case 22 -> 33;
         case 23 -> 54;
         case 24 -> 43;
         case 25 -> 52;
         case 26 -> 35;
         case 27 -> 49;
         case 28 -> 50;
         case 29 -> 37;
         case 30 -> 58;
         case 31 -> 36;
         case 32 -> 46;
         case 33 -> 8;
         case 34 -> 30;
         case 35 -> 22;
         case 36 -> 47;
         case 37 -> 55;
         case 38 -> 24;
         case 39 -> 9;
         case 40 -> 57;
         case 41 -> 17;
         case 42 -> 29;
         case 43 -> 19;
         case 44 -> 41;
         case 45 -> 27;
         case 46 -> 14;
         case 47 -> 45;
         case 48 -> 51;
         case 49 -> 18;
         case 50 -> 44;
         case 51 -> 38;
         case 52 -> 32;
         case 53 -> 61;
         case 54 -> 12;
         case 55 -> 10;
         case 56 -> 13;
         case 57 -> 6;
         case 58 -> 1;
         case 59 -> 21;
         case 60 -> 16;
         case 61 -> 2;
         case 62 -> 60;
         default -> 63;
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
      b[0] = "{V\u00024B";
      b[1] = "f]TB\n{mRE\rivx_Jf\\tiLVJKy";
      b[2] = "L\u0002T\u0000";
      b[3] = int.class;
      c[3] = "java/lang/Integer";
      b[4] = "vF\u001f\u0006y\\}I\u000eI\u0018RvB\n\u0013";
      b[5] = "\u001f?\t\u000e+\u0001\u001bgVk x\u0001$\u0017\f0\tF0\u0001k0\n\b1\u001e\u001aw\u001e\u001eV";
      b[6] = "`\nE REa\u000bV8.~YPM.\u0015Ig\u0006UsV'";
      b[7] = "\u0013\u0005\u0004m'b\u0012\u0004\u0017u[p*_\fc`n\u0014\t\u0014>#\u0000";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, CuZ.class.getClassLoader());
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
            var12 = b(288680921466469L, 0L);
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
            var23 = b(288680921466469L, 0L);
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
            var23 = b(288680921466469L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 203 && var8 != 205 && var8 != 192 && var8 != 'M') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'q') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'I') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 203) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 205) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 192) {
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
         throw new RuntimeException("a/CuZ" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
