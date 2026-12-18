package net.minecraft.world.level.block.state;

import a.FJ;
import a.YJ;
import a.Yx;
import b.b;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.function.BiConsumer;
import java.util.function.Function;
import net.fabricmc.fabric.mixin.content.registry.BlockBehaviourAccessor;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.InsideBlockEffectApplier;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.flag.FeatureElement;
import net.minecraft.world.flag.FeatureFlagSet;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.EmptyBlockGetter;
import net.minecraft.world.level.Explosion;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.ScheduledTickAccess;
import net.minecraft.world.level.Explosion.BlockInteraction;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockBehaviour.1;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.pathfinder.PathComputationType;
import net.minecraft.world.level.redstone.Orientation;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.LootParams.Builder;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

public abstract class BlockBehaviour implements FeatureElement, BlockBehaviourAccessor {
   protected static final Direction[] UPDATE_SHAPE_ORDER = new Direction[]{
      Direction.WEST, Direction.EAST, Direction.NORTH, Direction.SOUTH, Direction.DOWN, Direction.UP
   };
   protected final boolean hasCollision;
   protected final float explosionResistance;
   protected final boolean isRandomlyTicking;
   protected final SoundType soundType;
   protected final float friction;
   protected final float speedFactor;
   protected final float jumpFactor;
   protected final float bounceRestitution;
   protected final boolean dynamicShape;
   protected final FeatureFlagSet requiredFeatures;
   protected final Properties properties;
   protected final Optional<ResourceKey<LootTable>> drops;
   protected final String descriptionId;

   public BlockBehaviour(Properties var1) {
      this.hasCollision = var1.hasCollision;
      this.drops = var1.effectiveDrops();
      this.descriptionId = var1.effectiveDescriptionId();
      this.explosionResistance = var1.explosionResistance;
      this.isRandomlyTicking = var1.isRandomlyTicking;
      this.soundType = var1.soundType;
      this.friction = var1.friction;
      this.speedFactor = var1.speedFactor;
      this.jumpFactor = var1.jumpFactor;
      this.bounceRestitution = var1.bounceRestitution;
      this.dynamicShape = var1.dynamicShape;
      this.requiredFeatures = var1.requiredFeatures;
      this.properties = var1;
   }

   public Properties properties() {
      return this.properties;
   }

   protected BlockState rotate(BlockState var1, Rotation var2) {
      return var1;
   }

   protected long getSeed(BlockState var1, BlockPos var2) {
      return Mth.getSeed(var2);
   }

   protected void tick(BlockState var1, ServerLevel var2, BlockPos var3, RandomSource var4) {
   }

   protected VoxelShape getShape(BlockState var1, BlockGetter var2, BlockPos var3, CollisionContext var4) {
      return Shapes.block();
   }

   protected abstract MapCodec<? extends Block> codec();

   public FeatureFlagSet requiredFeatures() {
      return this.requiredFeatures;
   }

   public final String getDescriptionId() {
      return this.descriptionId;
   }

   protected boolean shouldChangedStateKeepBlockEntity(BlockState var1) {
      return false;
   }

   protected VoxelShape getEntityInsideCollisionShape(BlockState var1, BlockGetter var2, BlockPos var3, Entity var4) {
      return Shapes.block();
   }

   protected void updateIndirectNeighbourShapes(BlockState var1, LevelAccessor var2, BlockPos var3, int var4, int var5) {
   }

   protected void affectNeighborsAfterRemoval(BlockState var1, ServerLevel var2, BlockPos var3, boolean var4) {
   }

   protected BlockState updateShape(
      BlockState var1, LevelReader var2, ScheduledTickAccess var3, BlockPos var4, Direction var5, BlockPos var6, BlockState var7, RandomSource var8
   ) {
      return var1;
   }

   public static <B extends Block> MapCodec<B> simpleCodec(Function<Properties, B> var0) {
      return RecordCodecBuilder.mapCodec(var1 -> var1.group(propertiesCodec()).apply(var1, var0));
   }

   protected void entityInside(BlockState var1, Level var2, BlockPos var3, Entity var4, InsideBlockEffectApplier var5, boolean var6) {
   }

   protected VoxelShape getCollisionShape(BlockState var1, BlockGetter var2, BlockPos var3, CollisionContext var4) {
      return this.hasCollision ? var1.getShape(var2, var3) : Shapes.empty();
   }

   public final Optional<ResourceKey<LootTable>> getLootTable() {
      return this.drops;
   }

   protected void spawnAfterBreak(BlockState var1, ServerLevel var2, BlockPos var3, ItemStack var4, boolean var5) {
   }

   protected boolean skipRendering(BlockState var1, BlockState var2, Direction var3) {
      return false;
   }

   protected boolean hasAnalogOutputSignal(BlockState var1) {
      return false;
   }

   protected float getMaxHorizontalOffset() {
      return 0.25F;
   }

   protected float getMaxVerticalOffset() {
      return 0.2F;
   }

   protected boolean canBeReplaced(BlockState var1, BlockPlaceContext var2) {
      return var1.canBeReplaced() && (var2.getItemInHand().isEmpty() || !var2.getItemInHand().is(this.asItem()));
   }

   protected boolean canBeReplaced(BlockState var1, Fluid var2) {
      return var1.canBeReplaced() || !var1.isSolid();
   }

   protected VoxelShape getOcclusionShape(BlockState var1) {
      return var1.getShape(EmptyBlockGetter.INSTANCE, BlockPos.ZERO);
   }

   protected VoxelShape getBlockSupportShape(BlockState var1, BlockGetter var2, BlockPos var3) {
      return this.getCollisionShape(var1, var2, var3, CollisionContext.empty());
   }

   protected boolean isRandomlyTicking(BlockState var1) {
      return this.isRandomlyTicking;
   }

   protected static <B extends Block> RecordCodecBuilder<B, Properties> propertiesCodec() {
      return Properties.CODEC.fieldOf("properties").forGetter(BlockBehaviour::properties);
   }

   protected FluidState getFluidState(BlockState var1) {
      return Fluids.EMPTY.defaultFluidState();
   }

   protected InteractionResult useWithoutItem(BlockState var1, Level var2, BlockPos var3, Player var4, BlockHitResult var5) {
      return InteractionResult.PASS;
   }

   protected boolean triggerEvent(BlockState var1, Level var2, BlockPos var3, int var4, int var5) {
      return false;
   }

   protected RenderShape getRenderShape(BlockState var1) {
      RenderShape var4 = RenderShape.MODEL;
      b var2 = new b(true, var4);
      var1 = var1;
      Yx var3 = new Yx(FJ.I(var1));
      var3.R();
      if (var3.w()) {
         var2.d(RenderShape.INVISIBLE);
      }

      return var2.a() ? (RenderShape)var2.b() : var4;
   }

   protected boolean useShapeForLightOcclusion(BlockState var1) {
      return false;
   }

   protected void onExplosionHit(BlockState var1, ServerLevel var2, BlockPos var3, Explosion var4, BiConsumer<ItemStack, BlockPos> var5) {
      if (!var1.isAir() && var4.getBlockInteraction() != BlockInteraction.TRIGGER_BLOCK) {
         Block var6 = var1.getBlock();
         boolean var7 = var4.getIndirectSourceEntity() instanceof Player;
         if (var6.dropFromExplosion(var4)) {
            BlockEntity var8 = var1.hasBlockEntity() ? var2.getBlockEntity(var3) : null;
            Builder var9 = new Builder(var2)
               .withParameter(LootContextParams.ORIGIN, Vec3.atCenterOf(var3))
               .withParameter(LootContextParams.TOOL, ItemStack.EMPTY)
               .withOptionalParameter(LootContextParams.BLOCK_ENTITY, var8)
               .withOptionalParameter(LootContextParams.THIS_ENTITY, var4.getDirectSourceEntity());
            if (var4.getBlockInteraction() == BlockInteraction.DESTROY_WITH_DECAY) {
               var9.withParameter(LootContextParams.EXPLOSION_RADIUS, var4.radius());
            }

            var1.spawnAfterBreak(var2, var3, ItemStack.EMPTY, var7);
            var1.getDrops(var9).forEach(var2x -> var5.accept(var2x, var3));
         }

         var2.setBlock(var3, Blocks.AIR.defaultBlockState(), 3);
         var6.wasExploded(var2, var3, var4);
      }
   }

   protected boolean isCollisionShapeFullBlock(BlockState var1, BlockGetter var2, BlockPos var3) {
      return Block.isShapeFullBlock(var1.getCollisionShape(var2, var3));
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   protected boolean isPathfindable(BlockState var1, PathComputationType var2) {
      return switch (1.$SwitchMap$net$minecraft$world$level$pathfinder$PathComputationType[var2.ordinal()]) {
         case 1 -> !var1.isCollisionShapeFullBlock(EmptyBlockGetter.INSTANCE, BlockPos.ZERO);
         case 2 -> var1.getFluidState().is(FluidTags.WATER);
         case 3 -> !var1.isCollisionShapeFullBlock(EmptyBlockGetter.INSTANCE, BlockPos.ZERO);
         default -> false;
      };
   }

   protected void neighborChanged(BlockState var1, Level var2, BlockPos var3, Block var4, Orientation var5, boolean var6) {
   }

   protected VoxelShape getVisualShape(BlockState var1, BlockGetter var2, BlockPos var3, CollisionContext var4) {
      return this.getCollisionShape(var1, var2, var3, var4);
   }

   protected float getDestroyProgress(BlockState var1, Player var2, BlockGetter var3, BlockPos var4) {
      float var5 = var1.getDestroySpeed(var3, var4);
      if (var5 == -1.0F) {
         return 0.0F;
      }

      int var6 = var2.hasCorrectToolForDrops(var1) ? 30 : 100;
      return var2.getDestroySpeed(var1) / var5 / var6;
   }

   public float defaultDestroyTime() {
      return this.properties.destroyTime;
   }

   protected void onProjectileHit(Level var1, BlockState var2, BlockHitResult var3, Projectile var4) {
   }

   protected VoxelShape getInteractionShape(BlockState var1, BlockGetter var2, BlockPos var3) {
      return Shapes.empty();
   }

   protected float getShadeBrightness(BlockState var1, BlockGetter var2, BlockPos var3) {
      b var4 = new b(true);
      var1 = var1;
      var2 = var2;
      var3 = var3;
      YJ var5 = new YJ();
      var5.R();
      if (var5.w()) {
         var4.d(var5.L());
      }

      if (var4.a()) {
         return (Float)var4.b();
      } else {
         return var1.isCollisionShapeFullBlock(var2, var3) ? 0.2F : 1.0F;
      }
   }

   protected boolean isSignalSource(BlockState var1) {
      return false;
   }

   protected MenuProvider getMenuProvider(BlockState var1, Level var2, BlockPos var3) {
      return null;
   }

   protected int getLightDampening(BlockState var1) {
      if (var1.isSolidRender()) {
         return 15;
      } else {
         return var1.propagatesSkylightDown() ? 0 : 1;
      }
   }

   public boolean callIsRandomlyTicking(BlockState var1) {
      return this.isRandomlyTicking(var1);
   }

   protected int getAnalogOutputSignal(BlockState var1, Level var2, BlockPos var3, Direction var4) {
      return 0;
   }

   protected int getDirectSignal(BlockState var1, BlockGetter var2, BlockPos var3, Direction var4) {
      return 0;
   }

   protected ItemStack getCloneItemStack(LevelReader var1, BlockPos var2, BlockState var3, boolean var4) {
      return new ItemStack(this.asItem());
   }

   protected SoundType getSoundType(BlockState var1) {
      return this.soundType;
   }

   public MapColor defaultMapColor() {
      return (MapColor)this.properties.mapColor.apply(this.asBlock().defaultBlockState());
   }

   protected boolean propagatesSkylightDown(BlockState var1) {
      return !Block.isShapeFullBlock(var1.getShape(EmptyBlockGetter.INSTANCE, BlockPos.ZERO)) && var1.getFluidState().isEmpty();
   }

   protected boolean canSurvive(BlockState var1, LevelReader var2, BlockPos var3) {
      return true;
   }

   protected void onPlace(BlockState var1, Level var2, BlockPos var3, BlockState var4, boolean var5) {
   }

   protected List<ItemStack> getDrops(BlockState var1, Builder var2) {
      if (this.drops.isEmpty()) {
         return Collections.emptyList();
      }

      LootParams var3 = var2.withParameter(LootContextParams.BLOCK_STATE, var1).create(LootContextParamSets.BLOCK);
      ServerLevel var4 = var3.getLevel();
      LootTable var5 = var4.getServer().reloadableRegistries().getLootTable(this.drops.get());
      return var5.getRandomItems(var3);
   }

   protected abstract Block asBlock();

   protected InteractionResult useItemOn(ItemStack var1, BlockState var2, Level var3, BlockPos var4, Player var5, InteractionHand var6, BlockHitResult var7) {
      return InteractionResult.TRY_WITH_EMPTY_HAND;
   }

   protected void attack(BlockState var1, Level var2, BlockPos var3, Player var4) {
   }

   protected BlockState mirror(BlockState var1, Mirror var2) {
      return var1;
   }

   protected int ownSignal(BlockState var1, BlockGetter var2, BlockPos var3) {
      return 0;
   }

   public abstract Item asItem();

   protected int getSignal(BlockState var1, BlockGetter var2, BlockPos var3, Direction var4) {
      return this.ownSignal(var1, var2, var3);
   }

   protected void randomTick(BlockState var1, ServerLevel var2, BlockPos var3, RandomSource var4) {
   }
}
