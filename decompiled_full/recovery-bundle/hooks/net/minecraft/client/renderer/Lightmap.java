package net.minecraft.client.renderer;

import a.UZ;
import a._P;
import a.uK;
import b.b;
import com.mojang.blaze3d.GpuFormat;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.buffers.Std140SizeCalculator;
import com.mojang.blaze3d.buffers.GpuBufferSlice.MappedView;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import java.util.Optional;
import net.minecraft.client.renderer.state.LightmapRenderState;
import net.minecraft.util.ARGB;
import net.minecraft.util.Mth;
import net.minecraft.util.profiling.Profiler;
import net.minecraft.util.profiling.ProfilerFiller;
import net.minecraft.world.level.dimension.DimensionType;
import org.joml.Vector4fc;

public class Lightmap implements AutoCloseable {
   public static final int TEXTURE_SIZE = 16;
   private static final Vector4fc CLEAR_COLOR = ARGB.vector4fFromARGB32(-1);
   private static final int LIGHTMAP_UBO_SIZE = new Std140SizeCalculator()
      .putFloat()
      .putFloat()
      .putFloat()
      .putFloat()
      .putFloat()
      .putFloat()
      .putVec3()
      .putVec3()
      .putVec3()
      .putVec3()
      .get();
   private final GpuTexture texture;
   private final GpuTextureView textureView;
   private final MappableRingBuffer ubo;

   public Lightmap() {
      GpuDevice var1 = RenderSystem.getDevice();
      this.texture = var1.createTexture("Lightmap", 13, GpuFormat.RGBA8_UNORM, 16, 16, 1, 1);
      this.textureView = var1.createTextureView(this.texture);
      var1.createCommandEncoder().clearColorTexture(this.texture, CLEAR_COLOR);
      this.ubo = new MappableRingBuffer(() -> "Lightmap UBO", 130, LIGHTMAP_UBO_SIZE);
   }

   @Override
   public void close() {
      this.texture.close();
      this.textureView.close();
      this.ubo.close();
   }

   public void render(LightmapRenderState var1) {
      new b(false);
      var1 = var1;
      UZ var8 = _P.H(UZ.class);
      uK var9 = _P.H(uK.class);
      if (var8 != null && var8.L() || var9 != null && var9.L() && var9.I()) {
         var1.brightness = 100.0F;
      }

      if (var1.needsUpdate) {
         ProfilerFiller var2 = Profiler.get();
         var2.push("lightmap");
         CommandEncoder var3 = RenderSystem.getDevice().createCommandEncoder();
         MappedView var4 = this.ubo.currentBuffer().map(false, true);

         try {
            Std140Builder.intoBuffer(var4.data())
               .putFloat(var1.skyFactor)
               .putFloat(var1.blockFactor)
               .putFloat(var1.nightVisionEffectIntensity)
               .putFloat(var1.darknessEffectScale)
               .putFloat(var1.bossOverlayWorldDarkening)
               .putFloat(var1.brightness)
               .putVec3(var1.blockLightTint)
               .putVec3(var1.skyLightColor)
               .putVec3(var1.ambientColor)
               .putVec3(var1.nightVisionColor);
         } catch (Throwable var13) {
            if (var4 != null) {
               try {
                  var4.close();
               } catch (Throwable var11) {
                  var13.addSuppressed(var11);
               }
            }

            throw var13;
         }

         if (var4 != null) {
            var4.close();
         }

         try (RenderPass var15 = var3.createRenderPass(() -> "Update light", this.textureView, Optional.empty())) {
            var15.setPipeline(RenderPipelines.LIGHTMAP);
            RenderSystem.bindDefaultUniforms(var15);
            var15.setUniform("LightmapInfo", this.ubo.currentBuffer());
            var15.draw(3, 1, 0, 0);
         }

         this.ubo.rotate();
         var2.pop();
      }
   }

   public static float getBrightness(DimensionType var0, int var1) {
      float var2 = var1 / 15.0F;
      float var3 = var2 / (4.0F - 3.0F * var2);
      return Mth.lerp(var0.ambientLight(), var3, 1.0F);
   }

   public GpuTextureView getTextureView() {
      return this.textureView;
   }
}
