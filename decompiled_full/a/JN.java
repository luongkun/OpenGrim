package a;

import com.mojang.brigadier.exceptions.CommandSyntaxException;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.commands.arguments.blocks.BlockStateParser;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtUtils;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.AbstractBannerBlock;
import net.minecraft.world.level.block.AbstractCandleBlock;
import net.minecraft.world.level.block.AbstractChestBlock;
import net.minecraft.world.level.block.AbstractFurnaceBlock;
import net.minecraft.world.level.block.AmethystClusterBlock;
import net.minecraft.world.level.block.AnvilBlock;
import net.minecraft.world.level.block.BambooStalkBlock;
import net.minecraft.world.level.block.BarrelBlock;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.BaseFireBlock;
import net.minecraft.world.level.block.BaseRailBlock;
import net.minecraft.world.level.block.BeaconBlock;
import net.minecraft.world.level.block.BedBlock;
import net.minecraft.world.level.block.BeehiveBlock;
import net.minecraft.world.level.block.BellBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.BrewingStandBlock;
import net.minecraft.world.level.block.BubbleColumnBlock;
import net.minecraft.world.level.block.ButtonBlock;
import net.minecraft.world.level.block.CactusBlock;
import net.minecraft.world.level.block.CakeBlock;
import net.minecraft.world.level.block.CartographyTableBlock;
import net.minecraft.world.level.block.CaveVines;
import net.minecraft.world.level.block.ChestBlock;
import net.minecraft.world.level.block.ChorusFlowerBlock;
import net.minecraft.world.level.block.CocoaBlock;
import net.minecraft.world.level.block.CommandBlock;
import net.minecraft.world.level.block.ComparatorBlock;
import net.minecraft.world.level.block.CoralPlantBlock;
import net.minecraft.world.level.block.CraftingTableBlock;
import net.minecraft.world.level.block.CropBlock;
import net.minecraft.world.level.block.DecoratedPotBlock;
import net.minecraft.world.level.block.DispenserBlock;
import net.minecraft.world.level.block.DoorBlock;
import net.minecraft.world.level.block.DragonEggBlock;
import net.minecraft.world.level.block.EnchantingTableBlock;
import net.minecraft.world.level.block.EnderChestBlock;
import net.minecraft.world.level.block.FaceAttachedHorizontalDirectionalBlock;
import net.minecraft.world.level.block.FallingBlock;
import net.minecraft.world.level.block.FenceGateBlock;
import net.minecraft.world.level.block.FireBlock;
import net.minecraft.world.level.block.FlowerPotBlock;
import net.minecraft.world.level.block.GrindstoneBlock;
import net.minecraft.world.level.block.GrowingPlantBlock;
import net.minecraft.world.level.block.HopperBlock;
import net.minecraft.world.level.block.IceBlock;
import net.minecraft.world.level.block.JukeboxBlock;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.LecternBlock;
import net.minecraft.world.level.block.LeverBlock;
import net.minecraft.world.level.block.LoomBlock;
import net.minecraft.world.level.block.MultifaceBlock;
import net.minecraft.world.level.block.NetherWartBlock;
import net.minecraft.world.level.block.NoteBlock;
import net.minecraft.world.level.block.PointedDripstoneBlock;
import net.minecraft.world.level.block.PowderSnowBlock;
import net.minecraft.world.level.block.RedStoneWireBlock;
import net.minecraft.world.level.block.RepeaterBlock;
import net.minecraft.world.level.block.SaplingBlock;
import net.minecraft.world.level.block.ScaffoldingBlock;
import net.minecraft.world.level.block.ShulkerBoxBlock;
import net.minecraft.world.level.block.SignBlock;
import net.minecraft.world.level.block.SmithingTableBlock;
import net.minecraft.world.level.block.SnifferEggBlock;
import net.minecraft.world.level.block.SnowLayerBlock;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.StemBlock;
import net.minecraft.world.level.block.StonecutterBlock;
import net.minecraft.world.level.block.SugarCaneBlock;
import net.minecraft.world.level.block.SweetBerryBushBlock;
import net.minecraft.world.level.block.TallGrassBlock;
import net.minecraft.world.level.block.TrapDoorBlock;
import net.minecraft.world.level.block.TurtleEggBlock;
import net.minecraft.world.level.block.VegetationBlock;
import net.minecraft.world.level.block.VineBlock;
import net.minecraft.world.level.block.WebBlock;
import org.jspecify.annotations.Nullable;

public class JN implements CE3 {
   private static final long a = odd.Tn(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[8];
   private static final String[] f = new String[8];

   @Override
   public List<CNM> V() {
      long var1 = a ^ 86559358225251L;
      ArrayList var4 = new ArrayList(BuiltInRegistries.BLOCK.size());
      int var10000 = b<"ô">(8572751543726963165L, var1);
      Iterator var5 = BuiltInRegistries.BLOCK.iterator();
      int var3 = var10000;

      while (true) {
         if (var5.hasNext()) {
            Block var6 = (Block)var5.next();

            try {
               var8 = var4;
               if (var3 == 0) {
                  break;
               }

               var4.add(s(var6));
               if (var3 != 0) {
                  continue;
               }
            } catch (MatchException var7) {
               throw b<"ô">(var7, 8572709215155430127L, var1);
            }
         }

         var8 = var4;
         break;
      }

      return var8;
   }

   @Override
   public boolean E(CNM var1) {
      return jA.C.Y(new Object[]{var1});
   }

   @Override
   public Bd F(CNM var1) {
      return new CPv(Y(var1).getName());
   }

   @Override
   public i9 V(CNM var1) {
      return FJ.I(Y(var1).defaultBlockState());
   }

   @Override
   public CNH z(CNM var1) {
      return CuZ.U(Y(var1).asItem());
   }

   @Override
   public boolean X(CNM var1, CPl var2) {
      return G(Y(var1), var2);
   }

   @Override
   public boolean U(CNM var1, CNu var2) {
      return Y(var1).builtInRegistryHolder().is(TagKey.create(Registries.BLOCK, sU.X(var2.O())));
   }

   @Override
   public float h(CNM var1) {
      return Y(var1).getFriction();
   }

   @Override
   public float c(CNM var1) {
      return Y(var1).getSpeedFactor();
   }

   @Override
   public float e(CNM var1) {
      return Y(var1).getJumpFactor();
   }

   @Override
   public float q(CNM var1) {
      return Y(var1).getExplosionResistance();
   }

   @Override
   public float T(CNM var1) {
      return Y(var1).defaultDestroyTime();
   }

   @Override
   public CNM d(CNM param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/JN.a J
      // 03: ldc2_w 104060910698561
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -154559806748641979
      // 0b: lload 2
      // 0c: invokedynamic ô (JJ)I bsm=a/JN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 1
      // 12: invokestatic a/JN.Y (La/CNM;)Lnet/minecraft/world/level/block/Block;
      // 15: astore 6
      // 17: istore 4
      // 19: aload 6
      // 1b: iload 4
      // 1d: ifne 42
      // 20: instanceof net/minecraft/world/level/block/FlowerPotBlock
      // 23: ifeq 4f
      // 26: goto 33
      // 29: ldc2_w -154686436877260339
      // 2c: lload 2
      // 2d: invokedynamic ô (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/JN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32: athrow
      // 33: aload 6
      // 35: goto 42
      // 38: ldc2_w -154686436877260339
      // 3b: lload 2
      // 3c: invokedynamic ô (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/JN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41: athrow
      // 42: checkcast net/minecraft/world/level/block/FlowerPotBlock
      // 45: astore 5
      // 47: aload 5
      // 49: invokevirtual net/minecraft/world/level/block/FlowerPotBlock.getPotted ()Lnet/minecraft/world/level/block/Block;
      // 4c: goto 52
      // 4f: getstatic net/minecraft/world/level/block/Blocks.AIR Lnet/minecraft/world/level/block/Block;
      // 52: invokestatic a/JN.s (Lnet/minecraft/world/level/block/Block;)La/CNM;
      // 55: areturn
      // try (11 -> 16): 17 java/lang/MatchException
      // try (14 -> 22): 23 java/lang/MatchException
   }

   @Override
   public int x() {
      return FJ.p();
   }

   @Override
   public i9 F(int var1) {
      return FJ.m(var1);
   }

   @Override
   public i9 Y(sG var1) {
      long var2 = a ^ 28417504694142L;
      long var4 = var2 ^ 52000571085282L;
      int var10000 = b<"ô">(3667583186961939904L, var2);
      CompoundTag var7 = new CompoundTag();
      int var6 = var10000;
      var1.y(a<"t">(15362, 3458136159600216884L ^ var2)).ifPresent(var3 -> {
         var4 = a ^ var4;
         var7.putString(a<"t">(15362, 3458098195820324684L ^ var4), var3);
      });
      sG var8 = var1.s(a<"t">(26938, 5511234367951461901L ^ var2));
      CompoundTag var9 = new CompoundTag();
      Iterator var10 = var8.v().iterator();

      while (true) {
         if (var10.hasNext()) {
            String var11 = (String)var10.next();

            try {
               if (var6 == 0) {
                  break;
               }

               var8.y(var11).ifPresent(var2x -> var9.putString(var11, var2x));
               if (var6 != 0) {
                  continue;
               }
            } catch (MatchException var12) {
               throw b<"ô">(var12, 3667397934779459314L, var2);
            }
         }

         var7.put(a<"t">(26938, 5511234367951461901L ^ var2), var9);
         break;
      }

      return FJ.I(NbtUtils.readBlockState(BuiltInRegistries.BLOCK, var7));
   }

   @Override
   public @Nullable i9 O(String var1) {
      try {
         return FJ.I(BlockStateParser.parseForBlock(BuiltInRegistries.BLOCK, var1, false).blockState());
      } catch (CommandSyntaxException var3) {
         return null;
      }
   }

   @Override
   public bf p() {
      return z8.V;
   }

   public static CNM s(Block var0) {
      return (CNM)jA.C.u(new Object[]{var0});
   }

   public static Block Y(CNM var0) {
      long var1 = a ^ 129969861007087L;
      long var3 = var1 ^ 140542819482353L;
      return (Block)jA.C.F(new Object[]{var3, var0}).value();
   }

   public static boolean G(Block var0, CPl var1) {
      try {
         switch (sF.d[var1.ordinal()]) {
            case 1:
               return var0 instanceof AbstractBannerBlock;
            case 2:
               return var0 instanceof AbstractCandleBlock;
            case 3:
               return var0 instanceof AbstractChestBlock;
            case 4:
               return var0 instanceof AbstractFurnaceBlock;
            case 5:
               return var0 instanceof AmethystClusterBlock;
            case 6:
               return var0 instanceof AnvilBlock;
            case 7:
               return var0 instanceof BambooStalkBlock;
            case 8:
               return var0 instanceof BarrelBlock;
            case 9:
               return var0 instanceof BaseEntityBlock;
            case 10:
               return var0 instanceof BaseFireBlock;
            case 11:
               return var0 instanceof BaseRailBlock;
            case 12:
               return var0 instanceof BeaconBlock;
            case 13:
               return var0 instanceof BedBlock;
            case 14:
               return var0 instanceof BeehiveBlock;
            case 15:
               return var0 instanceof BellBlock;
            case 16:
               return var0 instanceof BrewingStandBlock;
            case 17:
               return var0 instanceof BubbleColumnBlock;
            case 18:
               return var0 instanceof ButtonBlock;
            case 19:
               return var0 instanceof CactusBlock;
            case 20:
               return var0 instanceof CakeBlock;
            case 21:
               return var0 instanceof CartographyTableBlock;
            case 22:
               return var0 instanceof CaveVines;
            case 23:
               return var0 instanceof ChestBlock;
            case 24:
               return var0 instanceof ChorusFlowerBlock;
            case 25:
               return var0 instanceof CocoaBlock;
            case 26:
               return var0 instanceof CommandBlock;
            case 27:
               return var0 instanceof ComparatorBlock;
            case 28:
               return var0 instanceof CoralPlantBlock;
            case 29:
               return var0 instanceof CraftingTableBlock;
            case 30:
               return var0 instanceof CropBlock;
            case 31:
               return var0 instanceof DecoratedPotBlock;
            case 32:
               return var0 instanceof DispenserBlock;
            case 33:
               return var0 instanceof DoorBlock;
            case 34:
               return var0 instanceof DragonEggBlock;
            case 35:
               return var0 instanceof EnchantingTableBlock;
            case 36:
               return var0 instanceof EnderChestBlock;
            case 37:
               return var0 instanceof FaceAttachedHorizontalDirectionalBlock;
            case 38:
               return var0 instanceof FallingBlock;
            case 39:
               return var0 instanceof FenceGateBlock;
            case 40:
               return var0 instanceof FireBlock;
            case 41:
               return var0 instanceof FlowerPotBlock;
            case 42:
               return var0 instanceof GrindstoneBlock;
            case 43:
               return var0 instanceof GrowingPlantBlock;
            case 44:
               return var0 instanceof HopperBlock;
            case 45:
               return var0 instanceof IceBlock;
            case 46:
               return var0 instanceof JukeboxBlock;
            case 47:
               return var0 instanceof LeavesBlock;
            case 48:
               return var0 instanceof LecternBlock;
            case 49:
               return var0 instanceof LeverBlock;
            case 50:
               return var0 instanceof LoomBlock;
            case 51:
               return var0 instanceof MultifaceBlock;
            case 52:
               return var0 instanceof NetherWartBlock;
            case 53:
               return var0 instanceof NoteBlock;
            case 54:
               return var0 instanceof PointedDripstoneBlock;
            case 55:
               return var0 instanceof PowderSnowBlock;
            case 56:
               return var0 instanceof RedStoneWireBlock;
            case 57:
               return var0 instanceof RepeaterBlock;
            case 58:
               return var0 instanceof SaplingBlock;
            case 59:
               return var0 instanceof ScaffoldingBlock;
            case 60:
               return var0 instanceof ShulkerBoxBlock;
            case 61:
               return var0 instanceof SignBlock;
            case 62:
               return var0 instanceof SmithingTableBlock;
            case 63:
               return var0 instanceof SnifferEggBlock;
            case 64:
               return var0 instanceof SnowLayerBlock;
            case 65:
               return var0 instanceof StairBlock;
            case 66:
               return var0 instanceof StemBlock;
            case 67:
               return var0 instanceof StonecutterBlock;
            case 68:
               return var0 instanceof SugarCaneBlock;
            case 69:
               return var0 instanceof SweetBerryBushBlock;
            case 70:
               return var0 instanceof TallGrassBlock;
            case 71:
               return var0 instanceof TrapDoorBlock;
            case 72:
               return var0 instanceof TurtleEggBlock;
            case 73:
               return var0 instanceof VegetationBlock;
            case 74:
               return var0 instanceof VineBlock;
            case 75:
               return var0 instanceof WebBlock;
            default:
               throw new MatchException(null, null);
         }
      } catch (MatchException var2) {
         throw a(var2);
      }
   }

   static {
      a();
      long var0 = a ^ 124294983007744L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[2];
      int var7 = 0;
      String var6 = "}u¶·UÓu\u008e\u0011\u00003\u0016\u0099\u009cr\u0012 e§êµ\u0090\u009d;¤\u0019v\u009f\u008dÒHÎÃ$\u0012ü\u008d|Û\u0082ÝÐ|é];~¡\u000b";
      int var8 = "}u¶·UÓu\u008e\u0011\u00003\u0016\u0099\u009cr\u0012 e§êµ\u0090\u009d;¤\u0019v\u009f\u008dÒHÎÃ$\u0012ü\u008d|Û\u0082ÝÐ|é];~¡\u000b".length();
      char var5 = 16;
      int var4 = -1;

      while (true) {
         byte[] var10 = var2.doFinal(var6.substring(++var4, var4 + var5).getBytes("ISO-8859-1"));
         String var13 = a(var10).intern();
         byte var10001 = -1;
         var9[var7++] = var13;
         if ((var4 += var5) >= var8) {
            b = var9;
            c = new ConcurrentHashMap();
            return;
         }

         var5 = var6.charAt(var4);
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

   private static String a(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 1490;
      UUID var10 = new UUID(var5, var1);
      Object var10000 = c.get(var10);
      if (var10000 != null) {
         return (String)var10000;
      }

      Object[] var4;
      try {
         Long var3 = Thread.currentThread().threadId();
         var4 = (Object[])d.get(var3);
         if (var4 == null) {
            var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            d.put(var3, var4);
         }
      } catch (Exception var11) {
         throw new RuntimeException("a/JN", var11);
      }

      byte[] var6 = new byte[8];
      var6[0] = (byte)(var1 >>> 56);

      for (int var7 = 1; var7 < 8; var7++) {
         var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
      }

      DESKeySpec var12 = new DESKeySpec(var6);
      SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var12);
      ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
      byte[] var9 = b[var5].getBytes("ISO-8859-1");
      String var13 = a(((Cipher)var4[0]).doFinal(var9));
      var10000 = c.putIfAbsent(var10, var13);
      if (var10000 == null) {
         var10000 = var13;
      }

      return (String)var10000;
   }

   private static String a(int var0, long var1, String var3, int var4, long var5) {
      if (var0 == var4 && var1 == var5) {
         return var3;
      } else {
         throw new IllegalArgumentException();
      }
   }

   private static Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = a(var4, var5);
      var1.setTarget(MethodHandles.insertArguments("a", 0, var4, var5, var7));
      return var7;
   }

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/JN" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (f[var4] != null) {
         return var4;
      }

      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 55;
         case 1 -> 16;
         case 2 -> 34;
         case 3 -> 1;
         case 4 -> 43;
         case 5 -> 51;
         case 6 -> 38;
         case 7 -> 31;
         case 8 -> 40;
         case 9 -> 33;
         case 10 -> 18;
         case 11 -> 36;
         case 12 -> 47;
         case 13 -> 0;
         case 14 -> 27;
         case 15 -> 60;
         case 16 -> 48;
         case 17 -> 28;
         case 18 -> 42;
         case 19 -> 7;
         case 20 -> 39;
         case 21 -> 49;
         case 22 -> 50;
         case 23 -> 56;
         case 24 -> 12;
         case 25 -> 54;
         case 26 -> 26;
         case 27 -> 35;
         case 28 -> 58;
         case 29 -> 61;
         case 30 -> 57;
         case 31 -> 20;
         case 32 -> 5;
         case 33 -> 59;
         case 34 -> 8;
         case 35 -> 15;
         case 36 -> 24;
         case 37 -> 10;
         case 38 -> 44;
         case 39 -> 52;
         case 40 -> 19;
         case 41 -> 45;
         case 42 -> 4;
         case 43 -> 37;
         case 44 -> 13;
         case 45 -> 62;
         case 46 -> 30;
         case 47 -> 11;
         case 48 -> 32;
         case 49 -> 29;
         case 50 -> 53;
         case 51 -> 6;
         case 52 -> 9;
         case 53 -> 17;
         case 54 -> 3;
         case 55 -> 46;
         case 56 -> 63;
         case 57 -> 21;
         case 58 -> 25;
         case 59 -> 22;
         case 60 -> 2;
         case 61 -> 41;
         case 62 -> 23;
         default -> 14;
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

   private static void a() {
      e[0] = "f>*x";
      e[1] = "8\\Y\u0013l*3SH\\\u000f'&^G7:%7M[\u001b-(";
      e[2] = "S\rGp";
      e[3] = int.class;
      f[3] = "java/lang/Integer";
      e[4] = "\u0003CHxd\u0004\bLY7\u0005\n\u0003G]m";
      e[5] = "\u000e\u0001\u00166B\n\r\u0006\fM\u0013h]VK?\u0014X\n\u0007\u0015*zQ_W\u0003#J\u0006\u000e\t\u0016M";
      e[6] = "2:T9aqgj\u0011{\u0007D\u000b`\u0012!ne3!C\"{\u001d";
      e[7] = "4+Z9axa{\u001f{\u0007d\rq\u001c!nl50M\"{\u0014";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4], false, JN.class.getClassLoader());
            e[var4] = var5;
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = f[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            e[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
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
            var12 = b(343201628893827L, 0L);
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = f[var4];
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
            e[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(343201628893827L, 0L);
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
            var23 = b(343201628893827L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 198 && var8 != 'w' && var8 != 235 && var8 != 'D') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 245) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 244) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 198) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'w') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 235) {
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

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/JN" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
