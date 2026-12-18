package net.minecraft.client.renderer.fog;

import a.Dr;
import a.Ex;
import a._P;
import a.u6;
import b.b;
import com.google.common.collect.Lists;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.buffers.Std140SizeCalculator;
import com.mojang.blaze3d.buffers.GpuBufferSlice.MappedView;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderSystem;
import java.nio.ByteBuffer;
import java.util.List;
import net.caffeinemc.mods.sodium.client.util.FogParameters;
import net.caffeinemc.mods.sodium.client.util.FogStorage;
import net.minecraft.client.Camera;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.renderer.MappableRingBuffer;
import net.minecraft.client.renderer.fog.FogRenderer.FogMode;
import net.minecraft.client.renderer.fog.environment.AtmosphericFogEnvironment;
import net.minecraft.client.renderer.fog.environment.BlindnessFogEnvironment;
import net.minecraft.client.renderer.fog.environment.DarknessFogEnvironment;
import net.minecraft.client.renderer.fog.environment.FogEnvironment;
import net.minecraft.client.renderer.fog.environment.LavaFogEnvironment;
import net.minecraft.client.renderer.fog.environment.PowderedSnowFogEnvironment;
import net.minecraft.client.renderer.fog.environment.WaterFogEnvironment;
import net.minecraft.util.ARGB;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.material.FogType;
import org.joml.Vector4f;
import org.lwjgl.system.MemoryStack;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

public class FogRenderer implements AutoCloseable, FogStorage {
   public static final int FOG_UBO_SIZE = new Std140SizeCalculator().putVec4().putFloat().putFloat().putFloat().putFloat().putFloat().putFloat().get();
   private static final List<FogEnvironment> FOG_ENVIRONMENTS = Lists.newArrayList(
      new FogEnvironment[]{
         new LavaFogEnvironment(),
         new PowderedSnowFogEnvironment(),
         new BlindnessFogEnvironment(),
         new DarknessFogEnvironment(),
         new WaterFogEnvironment(),
         new AtmosphericFogEnvironment()
      }
   );
   private static boolean fogEnabled = true;
   private final GpuBuffer emptyBuffer;
   private final MappableRingBuffer regularBuffer;
   private FogParameters parameters = FogParameters.NONE;

   public FogRenderer() {
      GpuDevice var1 = RenderSystem.getDevice();
      this.regularBuffer = new MappableRingBuffer(() -> "Fog UBO", 130, FOG_UBO_SIZE);
      MemoryStack var2 = MemoryStack.stackPush();

      try {
         ByteBuffer var3 = var2.malloc(FOG_UBO_SIZE);
         this.updateBuffer(var3, 0, new Vector4f(0.0F), Float.MAX_VALUE, Float.MAX_VALUE, Float.MAX_VALUE, Float.MAX_VALUE, Float.MAX_VALUE, Float.MAX_VALUE);
         this.emptyBuffer = var1.createBuffer(() -> "Empty fog", 128, var3.flip());
      } catch (Throwable var6) {
         if (var2 != null) {
            try {
               var2.close();
            } catch (Throwable var5) {
               var6.addSuppressed(var5);
            }
         }

         throw var6;
      }

      if (var2 != null) {
         var2.close();
      }

      RenderSystem.setShaderFog(this.getBuffer(FogMode.NONE));
   }

   @Override
   public void close() {
      this.emptyBuffer.close();
      this.regularBuffer.close();
   }

   // $VF: Unable to simplify switch-on-enum, as the enum class was not able to be found.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public GpuBufferSlice getBuffer(FogMode var1) {
      b var2 = new b(true);
      var1 = var1;
      if (Dr.Y()) {
         Ex var3 = new Ex();
         FOG_ENVIRONMENTS.addFirst(var3);
         FOG_ENVIRONMENTS.add(var3);
      }

      u6 var5 = _P.H(u6.class);
      if (var5 != null && var5.L() && var5.b()) {
         var2.d(this.emptyBuffer.slice(0L, FOG_UBO_SIZE));
      }

      if (var2.a()) {
         return (GpuBufferSlice)var2.b();
      }

      if (!fogEnabled) {
         return this.emptyBuffer.slice(0L, FOG_UBO_SIZE);
      }

      return switch (var1.ordinal()) {
         case 0 -> this.emptyBuffer.slice(0L, FOG_UBO_SIZE);
         case 1 -> this.regularBuffer.currentBuffer().slice(0L, FOG_UBO_SIZE);
         default -> throw new MatchException(null, null);
      };
   }

   public void updateBuffer(FogData var1) {
      MappedView var2 = this.regularBuffer.currentBuffer().map(false, true);

      try {
         this.updateBuffer(
            var2.data(),
            0,
            var1.color,
            var1.environmentalStart,
            var1.environmentalEnd,
            var1.renderDistanceStart,
            var1.renderDistanceEnd,
            var1.skyEnd,
            var1.cloudEnd
         );
      } catch (Throwable var6) {
         if (var2 != null) {
            try {
               var2.close();
            } catch (Throwable var5) {
               var6.addSuppressed(var5);
            }
         }

         throw var6;
      }

      if (var2 != null) {
         var2.close();
      }
   }

   private void updateBuffer(ByteBuffer var1, int var2, Vector4f var3, float var4, float var5, float var6, float var7, float var8, float var9) {
      var1.position(var2);
      Std140Builder.intoBuffer(var1).putVec4(var3).putFloat(var4).putFloat(var5).putFloat(var6).putFloat(var7).putFloat(var8).putFloat(var9);
   }

   public FogParameters sodium$getFogParameters() {
      return this.parameters;
   }

   public void endFrame() {
      this.regularBuffer.rotate();
   }

   private void handler$bfc000$sodium$storeFogParameters(
      Camera var1, int var2, DeltaTracker var3, float var4, ClientLevel var5, CallbackInfoReturnable var6, FogData var7
   ) {
      this.parameters = new FogParameters(
         var7.color.x,
         var7.color.y,
         var7.color.z,
         var7.color.w,
         var7.environmentalStart,
         var7.environmentalEnd,
         var7.renderDistanceStart,
         var7.renderDistanceEnd
      );
   }

   public static boolean toggleFog() {
      return fogEnabled = !fogEnabled;
   }

   private void computeFogColor(Camera var1, float var2, ClientLevel var3, int var4, float var5, Vector4f var6) {
      FogType var7 = this.getFogType(var1);
      Entity var8 = var1.entity();
      FogEnvironment var9 = null;
      FogEnvironment var10 = null;

      for (FogEnvironment var12 : FOG_ENVIRONMENTS) {
         if (var12.isApplicable(var7, var8)) {
            if (var9 == null && var12.providesColor()) {
               var9 = var12;
            }

            if (var10 == null && var12.modifiesDarkness()) {
               var10 = var12;
            }
         }
      }

      if (var9 == null) {
         throw new IllegalStateException("No color source environment found");
      }

      int var22 = var9.getBaseColor(var3, var1, var4, var2);
      float var23 = var3.getLevelData().voidDarknessOnsetRange();
      float var13 = Mth.clamp((var23 + var3.getMinY() - (float)var1.position().y) / var23, 0.0F, 1.0F);
      if (var10 != null) {
         LivingEntity var14 = (LivingEntity)var8;
         var13 = var10.getModifiedDarkness(var14, var13, var2);
      }

      float var24 = ARGB.redFloat(var22);
      float var15 = ARGB.greenFloat(var22);
      float var16 = ARGB.blueFloat(var22);
      if (var13 > 0.0F && var7 != FogType.LAVA && var7 != FogType.POWDER_SNOW) {
         float var17 = Mth.square(1.0F - var13);
         var24 *= var17;
         var15 *= var17;
         var16 *= var17;
      }

      if (var5 > 0.0F) {
         var24 = Mth.lerp(var5, var24, var24 * 0.7F);
         var15 = Mth.lerp(var5, var15, var15 * 0.6F);
         var16 = Mth.lerp(var5, var16, var16 * 0.6F);
      }

      float var25;
      if (var7 == FogType.WATER) {
         if (var8 instanceof LocalPlayer var19) {
            var25 = var19.getWaterVision();
         } else {
            var25 = 1.0F;
         }
      } else if (var8 instanceof LivingEntity var18 && var18.hasEffect(MobEffects.NIGHT_VISION) && !var18.hasEffect(MobEffects.DARKNESS)) {
         var25 = GameRenderer.nightVisionScale(var18, var2);
      } else {
         var25 = 0.0F;
      }

      if (var24 != 0.0F && var15 != 0.0F && var16 != 0.0F) {
         float var26 = Math.max(var24, Math.max(var15, var16));
         float var27 = 1.0F / Math.clamp(var26, 0.07F, 1.0F);
         float var20 = 1.0F / var26;
         float var21 = var26 != var24 ? var27 : var20;
         var24 = Mth.lerp(var25, var24, var24 * var21);
         var21 = var26 != var15 ? var27 : var20;
         var15 = Mth.lerp(var25, var15, var15 * var21);
         var21 = var26 != var16 ? var27 : var20;
         var16 = Mth.lerp(var25, var16, var16 * var21);
      }

      var6.set(var24, var15, var16, 1.0F);
   }

   public FogData setupFog(Camera var1, int var2, DeltaTracker var3, float var4, ClientLevel var5) {
      float var6 = var3.getGameTimeDeltaPartialTick(false);
      float var7 = var2 * 16;
      FogType var8 = this.getFogType(var1);
      Entity var9 = var1.entity();
      FogData var10 = new FogData();
      this.computeFogColor(var1, var6, var5, var2, var4, var10.color);

      for (FogEnvironment var12 : FOG_ENVIRONMENTS) {
         if (var12.isApplicable(var8, var9)) {
            var12.setupFog(var10, var1, var5, var7, var3);
            break;
         }
      }

      float var13 = Mth.clamp(var7 / 10.0F, 4.0F, 64.0F);
      var10.renderDistanceStart = var7 - var13;
      var10.renderDistanceEnd = var7;
      this.handler$bfc000$sodium$storeFogParameters(var1, var2, var3, var4, var5, null, var10);
      return var10;
   }

   private FogType getFogType(Camera var1) {
      FogType var2 = var1.getFluidInCamera();
      return var2 == FogType.NONE ? FogType.ATMOSPHERIC : var2;
   }
}
