package net.minecraft.client;

import a.TU;
import a.V3;
import a._P;
import a.ev;
import a.pi;
import a.po;
import a.ro;
import a.u9;
import a.uI;
import a.uf;
import b.b;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperationRuntime;
import com.mojang.blaze3d.systems.RenderSystem;
import java.util.Arrays;
import net.caffeinemc.mods.sodium.mixin.core.render.frustum.GameRendererAccessor;
import net.minecraft.client.Camera.NearPlane;
import net.minecraft.client.entity.ClientAvatarState;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.renderer.Projection;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.core.BlockPos.MutableBlockPos;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.Mth;
import net.minecraft.world.attribute.EnvironmentAttributeProbe;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.vehicle.minecart.Minecart;
import net.minecraft.world.entity.vehicle.minecart.NewMinecartBehavior;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ClipContext.Block;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.FogType;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import org.joml.Vector3fc;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

public class Camera implements net.minecraft.world.waypoints.TrackedWaypoint.Camera {
   public static final float PROJECTION_Z_NEAR = 0.05F;
   private static final float DEFAULT_CAMERA_DISTANCE = 4.0F;
   private static final Vector3fc FORWARDS = new Vector3f(0.0F, 0.0F, -1.0F);
   private static final Vector3fc UP = new Vector3f(0.0F, 1.0F, 0.0F);
   private static final Vector3fc LEFT = new Vector3f(-1.0F, 0.0F, 0.0F);
   public static final float BASE_HUD_FOV = 70.0F;
   private boolean initialized;
   private Level level;
   private Entity entity;
   private Vec3 position = Vec3.ZERO;
   private final MutableBlockPos blockPosition = new MutableBlockPos();
   private final Vector3f forwards = new Vector3f(FORWARDS);
   private final Vector3f panoramicForwards = new Vector3f(FORWARDS);
   private final Vector3f up = new Vector3f(UP);
   private final Vector3f left = new Vector3f(LEFT);
   private float xRot;
   private float yRot;
   private final Quaternionf rotation = new Quaternionf();
   private boolean detached;
   private float eyeHeight;
   private float eyeHeightOld;
   private final Projection projection = new Projection();
   private Frustum cullFrustum = new Frustum(new Matrix4f(), new Matrix4f());
   private Frustum capturedFrustum;
   private boolean captureFrustum;
   private final Matrix4f cachedViewRotMatrix = new Matrix4f();
   private final Matrix4f cachedViewRotProjMatrix = new Matrix4f();
   private long lastProjectionVersion = -1L;
   private int matrixPropertiesDirty = -1;
   private static final int DIRTY_VIEW_ROT = 1;
   private static final int DIRTY_VIEW_ROT_PROJ = 2;
   private float fovModifier;
   private float oldFovModifier;
   private float fov;
   private float hudFov;
   private float depthFar;
   private boolean isPanoramicMode;
   private final EnvironmentAttributeProbe attributeProbe = new EnvironmentAttributeProbe();
   private final Minecraft minecraft = Minecraft.getInstance();

   public void reset() {
      this.level = null;
      this.entity = null;
      this.attributeProbe.reset();
      this.initialized = false;
   }

   public void update(DeltaTracker var1) {
      float var2 = this.minecraft.options.getEffectiveRenderDistance() * 16;
      this.depthFar = Math.max(var2 * 4.0F, (Integer)this.minecraft.options.cloudRange().get() * 16);
      LocalPlayer var3 = this.minecraft.player;
      if (var3 != null && this.level != null) {
         if (this.entity == null) {
            this.setEntity(var3);
         }

         float var4 = this.getCameraEntityPartialTicks(var1);
         this.alignWithEntity(var4);
         this.fov = this.calculateFov(var4);
         this.hudFov = this.calculateHudFov(var4);
         this.prepareCullFrustum(this.getViewRotationMatrix(this.cachedViewRotMatrix), this.createProjectionMatrixForCulling(), this.position);
         float var5 = this.minecraft.getWindow().getWidth();
         float var6 = this.minecraft.getWindow().getHeight();
         this.setupPerspective(0.05F, this.depthFar, this.fov, var5, var6);
         this.initialized = true;
         b var7 = new b(false);
         var1 = var1;
         float var8 = this.getCameraEntityPartialTicks(var1);
         u9 var9 = _P.H(u9.class);
         boolean var10 = false;
         if (var9 != null && var9.L()) {
            TU var11 = var9.g(var8);
            this.setPosition(pi.m(var9.L(var8)));
            this.setRotation(var11.b(), var11.i());
            var10 = true;
         }

         po var21 = _P.U();
         if (var21 != null) {
            var21.p(var8);
            ev var12 = var21.h();
            if (!var10 && var12.u()) {
               this.setPosition(pi.m(var12.m(var8)));
               this.setRotation(var12.m(var8), var12.H(var8));
               var10 = true;
            }
         }

         uf var22 = _P.H(uf.class);
         boolean var13 = var22 != null && var22.L();
         if ((var10 || var13) && this.capturedFrustum == null) {
            float var14 = var13 ? var22.q() : (float)V3.p.getWindow().getWidth() / V3.p.getWindow().getHeight();
            float var15 = Math.max(this.getFov(), ((Integer)V3.p.options.fov().get()).floatValue());
            float var16 = this.depthFar > 0.0F ? this.depthFar : Math.max(V3.p.options.getEffectiveRenderDistance() * 4.0F, 4.0F);
            Matrix4f var17 = new Matrix4f();
            Matrix4f var18 = ro.Q(var15, var14, var16);
            Vec3 var19 = V3.p.gameRenderer.mainCamera().position();
            this.cullFrustum = new Frustum(this.getViewRotationMatrix(var17), var18);
            this.cullFrustum.prepare(var19.x, var19.y, var19.z);
         }

         if (!var7.a()) {
            ;
         }
      }
   }

   public Vec3 position() {
      return this.position;
   }

   protected void move(float var1, float var2, float var3) {
      Vector3f var4 = new Vector3f(var3, var2, -var1).rotate(this.rotation);
      this.setPosition(new Vec3(this.position.x + var4.x, this.position.y + var4.y, this.position.z + var4.z));
   }

   public void tick() {
      if (this.level != null && this.entity != null) {
         this.eyeHeightOld = this.eyeHeight;
         this.eyeHeight = this.eyeHeight + (this.entity.getEyeHeight() - this.eyeHeight) * 0.5F;
         this.attributeProbe.tick(this.level, this.position);
      }

      this.tickFov();
   }

   public void setLevel(ClientLevel var1) {
      this.level = var1;
   }

   public Entity entity() {
      return this.entity;
   }

   public boolean isInitialized() {
      return this.initialized;
   }

   protected void setRotation(float var1, float var2) {
      this.xRot = var2;
      this.yRot = var1;
      this.rotation.rotationYXZ((float) Math.PI - var1 * (float) (Math.PI / 180.0), -var2 * (float) (Math.PI / 180.0), 0.0F);
      FORWARDS.rotate(this.rotation, this.forwards);
      UP.rotate(this.rotation, this.up);
      LEFT.rotate(this.rotation, this.left);
      this.matrixPropertiesDirty |= 3;
   }

   public float yaw() {
      return Mth.wrapDegrees(this.yRot());
   }

   public Quaternionf rotation() {
      return this.rotation;
   }

   public BlockPos blockPosition() {
      return this.blockPosition;
   }

   public EnvironmentAttributeProbe attributeProbe() {
      return this.attributeProbe;
   }

   public void disablePanoramicMode() {
      this.isPanoramicMode = false;
   }

   public void enablePanoramicMode() {
      this.isPanoramicMode = true;
      this.panoramicForwards.set(this.forwards);
   }

   public void extractRenderState(CameraRenderState var1, float var2) {
      var1.initialized = this.isInitialized();
      var1.isPanoramicMode = this.isPanoramicMode;
      var1.isFrustumCaptured = this.capturedFrustum != null;
      var1.smartCull = this.minecraft.smartCull;
      boolean var7 = this.minecraft.player.isSpectator();
      po var8 = _P.U();
      if ((_P.e(u9.class) || var8 != null && var8.h().u() || var7) && this.level.getBlockState(this.blockPosition).isSolidRender()) {
         var1.smartCull = false;
      }

      var1.pos = this.position();
      var1.xRot = this.xRot;
      var1.yRot = this.yRot;
      var1.blockPos = this.blockPosition();
      var1.orientation.set(this.rotation());
      var1.cullFrustum.set(this.cullFrustum);
      var1.depthFar = this.depthFar;
      this.projection.getMatrix(var1.projectionMatrix);
      this.getViewRotationMatrix(var1.viewRotationMatrix);
      if (this.entity instanceof LivingEntity var3) {
         var1.entityRenderState.isLiving = true;
         var1.entityRenderState.isSleeping = var3.isSleeping();
         Holder var6 = MobEffects.BLINDNESS;
         LivingEntity var5 = var3;
         var1.entityRenderState.doesMobEffectBlockSky = this.wrapOperation$bgo000$sodium$preRenderSky(var5, var6, var0 -> {
            WrapOperationRuntime.checkArgumentCount(var0, 2, "[net.minecraft.world.entity.LivingEntity, net.minecraft.core.Holder]");
            return ((LivingEntity)var0[0]).hasEffect((Holder<MobEffect>)var0[1]);
         }) || var3.hasEffect(MobEffects.DARKNESS);
         var1.entityRenderState.isDeadOrDying = var3.isDeadOrDying();
         var1.entityRenderState.hurtDir = var3.getHurtDir();
         var1.entityRenderState.hurtTime = var3.hurtTime - var2;
         var1.entityRenderState.deathTime = var3.deathTime + var2;
         var1.entityRenderState.hurtDuration = var3.hurtDuration;
      } else {
         var1.entityRenderState.isLiving = false;
         var1.entityRenderState.isSleeping = false;
         var1.entityRenderState.doesMobEffectBlockSky = false;
      }

      if (this.entity instanceof AbstractClientPlayer var9) {
         var1.entityRenderState.isPlayer = true;
         ClientAvatarState var11 = var9.avatarState();
         var1.entityRenderState.backwardsInterpolatedWalkDistance = var11.getBackwardsInterpolatedWalkDistance(var2);
         var1.entityRenderState.bob = var11.getInterpolatedBob(var2);
      } else {
         var1.entityRenderState.isPlayer = false;
      }

      var1.hudFov = this.hudFov;
   }

   public Vector3fc forwardVector() {
      return this.forwards;
   }

   public void captureFrustum() {
      this.captureFrustum = true;
   }

   public void killFrustum() {
      this.capturedFrustum = null;
   }

   private void setupPerspective(float var1, float var2, float var3, float var4, float var5) {
      this.projection.setupPerspective(var1, var2, var3, var4, var5);
   }

   public float yRot() {
      return this.yRot;
   }

   public float xRot() {
      return this.xRot;
   }

   public Vector3fc upVector() {
      return this.up;
   }

   public boolean isPanoramicMode() {
      return this.isPanoramicMode;
   }

   public FogType getFluidInCamera() {
      if (!this.initialized) {
         return FogType.NONE;
      }

      FluidState var1 = this.level.getFluidState(this.blockPosition);
      if (var1.is(FluidTags.WATER) && this.position.y < this.blockPosition.getY() + var1.getHeight(this.level, this.blockPosition)) {
         return FogType.WATER;
      }

      NearPlane var2 = this.getNearPlane(((Integer)this.minecraft.options.fov().get()).intValue());

      for (Vec3 var5 : Arrays.asList(var2.forward, var2.getTopLeft(), var2.getTopRight(), var2.getBottomLeft(), var2.getBottomRight())) {
         Vec3 var6 = this.position.add(var5);
         BlockPos var7 = BlockPos.containing(var6);
         FluidState var8 = this.level.getFluidState(var7);
         if (var8.is(FluidTags.LAVA)) {
            if (var6.y <= var8.getHeight(this.level, var7) + var7.getY()) {
               return FogType.LAVA;
            }
         } else {
            BlockState var9 = this.level.getBlockState(var7);
            if (var9.is(Blocks.POWDER_SNOW)) {
               return FogType.POWDER_SNOW;
            }
         }
      }

      return FogType.NONE;
   }

   public void setEntity(Entity var1) {
      this.entity = var1;
   }

   public float getCameraEntityPartialTicks(DeltaTracker var1) {
      return this.level.tickRateManager().isEntityFrozen(this.entity) ? 1.0F : var1.getGameTimeDeltaPartialTick(true);
   }

   public Matrix4f getViewRotationProjectionMatrix(Matrix4f var1) {
      long var2 = this.projection.getMatrixVersion();
      if ((this.matrixPropertiesDirty & 2) != 0 || this.lastProjectionVersion != this.projection.getMatrixVersion()) {
         this.getViewRotationMatrix(this.cachedViewRotMatrix);
         this.projection.getMatrix(this.cachedViewRotProjMatrix);
         this.cachedViewRotProjMatrix.mul(this.cachedViewRotMatrix);
         this.matrixPropertiesDirty &= -3;
         this.lastProjectionVersion = var2;
      }

      return var1.set(this.cachedViewRotProjMatrix);
   }

   private boolean wrapOperation$bgo000$sodium$preRenderSky(LivingEntity var1, Holder var2, Operation var3) {
      return Minecraft.getInstance().gameRenderer.mainCamera().getFluidInCamera() != FogType.NONE ? true : (Boolean)var3.call(new Object[]{var1, var2});
   }

   private void handler$beo000$sodium$editMatrix(CallbackInfoReturnable var1) {
      Matrix4f var2 = (Matrix4f)var1.getReturnValue();
      GameRenderer var3 = Minecraft.getInstance().gameRenderer;
      GameRendererAccessor var4 = Minecraft.getInstance().gameRenderer;
      LocalPlayer var5 = Minecraft.getInstance().player;
      float var6 = Minecraft.getInstance().getDeltaTracker().getGameTimeDeltaPartialTick(false);
      float var7 = var3.gameRenderState().optionsRenderState.screenEffectScale;
      float var8 = Mth.lerp(var6, var5.oPortalEffectIntensity, var5.portalEffectIntensity);
      float var9 = var5.getEffectBlendFactor(MobEffects.NAUSEA, var6);
      float var10 = Math.max(var8, var9) * var7 * var7;
      if (var10 > 0.0F) {
         float var11 = 5.0F / (var10 * var10 + 5.0F) - var10 * 0.04F;
         var11 *= var11;
         Vector3f var12 = new Vector3f(0.0F, Mth.SQRT_OF_TWO / 2.0F, Mth.SQRT_OF_TWO / 2.0F);
         float var13 = (var4.getSpinningEffectTime() + var6 * var4.getSpinningEffectSpeed()) * (float) (Math.PI / 180.0);
         var2.rotate(var13, var12);
         var2.scale(1.0F / var11, 1.0F, 1.0F);
         var2.rotate(-var13, var12);
         var1.setReturnValue(var2);
      }
   }

   private float modifyFovBasedOnDeathOrFluid(float var1, float var2) {
      if (this.entity instanceof LivingEntity var3 && var3.isDeadOrDying()) {
         float var6 = Math.min(var3.deathTime + var1, 20.0F);
         var2 /= (1.0F - 500.0F / (var6 + 500.0F)) * 2.0F + 1.0F;
      }

      FogType var5 = this.getFluidInCamera();
      if (var5 == FogType.LAVA || var5 == FogType.WATER) {
         float var7 = ((Double)this.minecraft.options.fovEffectScale().get()).floatValue();
         var2 *= Mth.lerp(var7, 1.0F, 0.85714287F);
      }

      return var2;
   }

   private Matrix4f createProjectionMatrixForCulling() {
      float var1 = Math.max(this.fov, ((Integer)this.minecraft.options.fov().get()).intValue());
      Matrix4f var2 = new Matrix4f();
      Matrix4f var3;
      Matrix4f var10000 = var3 = var2.perspective(
         var1 * (float) (Math.PI / 180.0),
         (float)this.minecraft.getWindow().getWidth() / this.minecraft.getWindow().getHeight(),
         0.05F,
         this.depthFar,
         RenderSystem.getDevice().getDeviceInfo().isZZeroToOne()
      );
      CallbackInfoReturnable var4 = new CallbackInfoReturnable("createProjectionMatrixForCulling", true, var3);
      this.handler$beo000$sodium$editMatrix(var4);
      return var4.isCancelled() ? (Matrix4f)var4.getReturnValue() : var10000;
   }

   private void setupOrtho(float var1, float var2, float var3, float var4, boolean var5) {
      this.projection.setupOrtho(var1, var2, var3, var4, var5);
   }

   public Vector3fc panoramicForwards() {
      return this.panoramicForwards;
   }

   private void prepareCullFrustum(Matrix4fc var1, Matrix4f var2, Vec3 var3) {
      if (this.capturedFrustum != null && !this.captureFrustum) {
         this.cullFrustum = this.capturedFrustum;
      } else {
         this.cullFrustum = new Frustum(var1, var2);
         this.cullFrustum.prepare(var3.x(), var3.y(), var3.z());
      }

      if (this.captureFrustum) {
         this.capturedFrustum = this.cullFrustum;
         this.captureFrustum = false;
      }
   }

   public Frustum getCullFrustum() {
      return this.cullFrustum;
   }

   public Frustum getCapturedFrustum() {
      return this.capturedFrustum;
   }

   protected void setPosition(Vec3 var1) {
      this.position = var1;
      this.blockPosition.set(var1.x, var1.y, var1.z);
   }

   protected void setPosition(double var1, double var3, double var5) {
      this.setPosition(new Vec3(var1, var3, var5));
   }

   public Matrix4f getViewRotationMatrix(Matrix4f var1) {
      if ((this.matrixPropertiesDirty & 1) != 0) {
         Quaternionf var2 = this.rotation().conjugate(new Quaternionf());
         this.cachedViewRotMatrix.rotation(var2);
         this.matrixPropertiesDirty &= -2;
      }

      return var1.set(this.cachedViewRotMatrix);
   }

   private void alignWithEntity(float var1) {
      if (this.entity.isPassenger()
         && this.entity.getVehicle() instanceof Minecart var2
         && var2.getBehavior() instanceof NewMinecartBehavior var3
         && var3.cartHasPosRotLerp()) {
         Vec3 var14 = var2.getPassengerRidingPosition(this.entity)
            .subtract(var2.position())
            .subtract(this.entity.getVehicleAttachmentPoint(var2))
            .add(new Vec3(0.0, Mth.lerp(var1, this.eyeHeightOld, this.eyeHeight), 0.0));
         this.setRotation(this.entity.getViewYRot(var1), this.entity.getViewXRot(var1));
         this.setPosition(var3.getCartLerpPosition(var1).add(var14));
      } else {
         this.setRotation(this.entity.getViewYRot(var1), this.entity.getViewXRot(var1));
         this.setPosition(
            Mth.lerp(var1, this.entity.xo, this.entity.getX()),
            Mth.lerp(var1, this.entity.yo, this.entity.getY()) + Mth.lerp(var1, this.eyeHeightOld, this.eyeHeight),
            Mth.lerp(var1, this.entity.zo, this.entity.getZ())
         );
      }

      this.detached = !this.minecraft.options.getCameraType().isFirstPerson();
      if (this.detached) {
         if (this.minecraft.options.getCameraType().isMirrored()) {
            this.setRotation(this.yRot + 180.0F, -this.xRot);
         }

         float var10 = 4.0F;
         float var12 = 1.0F;
         if (this.entity instanceof LivingEntity var15) {
            var12 = var15.getScale();
            var10 = (float)var15.getAttributeValue(Attributes.CAMERA_DISTANCE);
         }

         float var16 = var12;
         float var17 = var10;
         if (this.entity.isPassenger() && this.entity.getVehicle() instanceof LivingEntity var6) {
            var16 = var6.getScale();
            var17 = (float)var6.getAttributeValue(Attributes.CAMERA_DISTANCE);
         }

         float var8 = Math.max(var12 * var10, var16 * var17);
         uI var9 = _P.H(uI.class);
         this.move(-this.getMaxZoom(var9 != null && var9.L() ? var9.F().O() : var8), 0.0F, 0.0F);
      } else if (this.entity instanceof LivingEntity && ((LivingEntity)this.entity).isSleeping()) {
         Direction var11 = ((LivingEntity)this.entity).getBedOrientation();
         this.setRotation(var11 != null ? var11.toYRot() - 180.0F : 0.0F, 0.0F);
         this.move(0.0F, 0.15F, 0.0F);
      }
   }

   private float calculateHudFov(float var1) {
      return this.modifyFovBasedOnDeathOrFluid(var1, 70.0F);
   }

   private float calculateFov(float var1) {
      if (this.isPanoramicMode) {
         return 90.0F;
      }

      float var2 = ((Integer)this.minecraft.options.fov().get()).intValue() * Mth.lerp(var1, this.oldFovModifier, this.fovModifier);
      return this.modifyFovBasedOnDeathOrFluid(var1, var2);
   }

   public NearPlane getNearPlane(float var1) {
      double var2 = (double)this.projection.width() / this.projection.height();
      double var4 = Math.tan(var1 * (float) (Math.PI / 180.0) / 2.0) * this.projection.zNear();
      double var6 = var4 * var2;
      Vec3 var8 = new Vec3(this.forwards).scale(this.projection.zNear());
      Vec3 var9 = new Vec3(this.left).scale(var6);
      Vec3 var10 = new Vec3(this.up).scale(var4);
      return new NearPlane(var8, var9, var10);
   }

   public float getFov() {
      return this.fov;
   }

   private void tickFov() {
      float var1;
      if (this.minecraft.getCameraEntity() instanceof AbstractClientPlayer var2) {
         Options var6 = this.minecraft.options;
         boolean var4 = var6.getCameraType().isFirstPerson();
         float var5 = ((Double)var6.fovEffectScale().get()).floatValue();
         var1 = var2.getFieldOfViewModifier(var4, var5);
      } else {
         var1 = 1.0F;
      }

      this.oldFovModifier = this.fovModifier;
      this.fovModifier = this.fovModifier + (var1 - this.fovModifier) * 0.5F;
      this.fovModifier = Mth.clamp(this.fovModifier, 0.1F, 1.5F);
   }

   public boolean isDetached() {
      return this.detached;
   }

   public Vector3fc leftVector() {
      return this.left;
   }

   private float getMaxZoom(float var1) {
      b var11 = new b(true);
      uI var12 = _P.H(uI.class);
      if (var12 != null && var12.L() && var12.u().f()) {
         var11.d(var1);
      }

      if (var11.a()) {
         return (Float)var11.b();
      }

      float var2 = 0.1F;

      for (int var3 = 0; var3 < 8; var3++) {
         float var4 = (var3 & 1) * 2 - 1;
         float var5 = (var3 >> 1 & 1) * 2 - 1;
         float var6 = (var3 >> 2 & 1) * 2 - 1;
         Vec3 var7 = this.position.add(var4 * 0.1F, var5 * 0.1F, var6 * 0.1F);
         Vec3 var8 = var7.add(new Vec3(this.forwards).scale(-var1));
         BlockHitResult var9 = this.level.clip(new ClipContext(var7, var8, Block.VISUAL, Fluid.NONE, this.entity));
         if (var9.getType() != Type.MISS) {
            float var10 = (float)var9.getLocation().distanceToSqr(this.position);
            if (var10 < Mth.square(var1)) {
               var1 = Mth.sqrt(var10);
            }
         }
      }

      return var1;
   }
}
