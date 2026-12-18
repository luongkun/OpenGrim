package net.minecraft.client.renderer;

import a._P;
import a.u6;
import com.mojang.blaze3d.IndexType;
import com.mojang.blaze3d.PrimitiveTopology;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.systems.RenderSystem.AutoStorageIndexBuffer;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.ByteBufferBuilder;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.MeshData;
import com.mojang.blaze3d.vertex.VertexConsumer;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Optional;
import java.util.OptionalDouble;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.WeatherEffectRenderer.ColumnInstance;
import net.minecraft.client.renderer.rendertype.OutputTarget;
import net.minecraft.client.renderer.state.level.WeatherRenderState;
import net.minecraft.client.renderer.texture.AbstractTexture;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.core.BlockPos.MutableBlockPos;
import net.minecraft.resources.Identifier;
import net.minecraft.util.ARGB;
import net.minecraft.util.LightCoordsUtil;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.biome.Biome.Precipitation;
import net.minecraft.world.level.levelgen.Heightmap.Types;
import net.minecraft.world.phys.Vec3;

public class WeatherEffectRenderer implements AutoCloseable {
   private static final Identifier RAIN_LOCATION = Identifier.withDefaultNamespace("textures/environment/rain.png");
   private static final Identifier SNOW_LOCATION = Identifier.withDefaultNamespace("textures/environment/snow.png");
   private static final int RAIN_TABLE_SIZE = 32;
   private static final int HALF_RAIN_TABLE_SIZE = 16;
   private static final int INDICES_PER_COLUMN = 6;
   private final float[] columnSizeX = new float[1024];
   private final float[] columnSizeZ = new float[1024];
   private GpuBuffer vertexBuffer;

   public WeatherEffectRenderer() {
      for (int var1 = 0; var1 < 32; var1++) {
         for (int var2 = 0; var2 < 32; var2++) {
            float var3 = var2 - 16;
            float var4 = var1 - 16;
            float var5 = Mth.length(var3, var4);
            this.columnSizeX[var1 * 32 + var2] = -var4 / var5;
            this.columnSizeZ[var1 * 32 + var2] = var3 / var5;
         }
      }
   }

   @Override
   public void close() {
      if (this.vertexBuffer != null) {
         this.vertexBuffer.close();
         this.vertexBuffer = null;
      }
   }

   public void render(Vec3 var1, WeatherRenderState var2) {
      int var3 = var2.rainColumns.size() + var2.snowColumns.size();
      if (var3 != 0) {
         TextureManager var4 = Minecraft.getInstance().getTextureManager();
         AbstractTexture var5 = var4.getTexture(RAIN_LOCATION);
         AbstractTexture var6 = var4.getTexture(SNOW_LOCATION);
         RenderTarget var7 = OutputTarget.WEATHER_TARGET.getRenderTarget();
         GpuTextureView var8 = var7.getColorTextureView();
         GpuTextureView var9 = var7.getDepthTextureView();
         RenderPipeline var10 = Minecraft.getInstance().gameRenderer.gameRenderState().useShaderTransparency()
            ? RenderPipelines.WEATHER_DEPTH_WRITE
            : RenderPipelines.WEATHER_NO_DEPTH_WRITE;
         ByteBufferBuilder var14 = ByteBufferBuilder.exactlySized(var3 * DefaultVertexFormat.PARTICLE.getVertexSize() * 4);

         GpuBuffer var11;
         GpuBuffer var12;
         IndexType var13;
         try {
            BufferBuilder var15 = new BufferBuilder(var14, PrimitiveTopology.QUADS, DefaultVertexFormat.PARTICLE);
            this.renderInstances(var15, var2.rainColumns, var1, 1.0F, var2.radius, var2.intensity);
            this.renderInstances(var15, var2.snowColumns, var1, 0.8F, var2.radius, var2.intensity);
            MeshData var16 = var15.buildOrThrow();

            try {
               var11 = this.uploadVertexBuffer(var16.vertexBuffer());
               AutoStorageIndexBuffer var17 = RenderSystem.getSequentialBuffer(var16.drawState().primitiveTopology());
               var12 = var17.getBuffer(var16.drawState().indexCount());
               var13 = var17.type();
            } catch (Throwable var23) {
               if (var16 != null) {
                  try {
                     var16.close();
                  } catch (Throwable var21) {
                     var23.addSuppressed(var21);
                  }
               }

               throw var23;
            }

            if (var16 != null) {
               var16.close();
            }
         } catch (Throwable var24) {
            if (var14 != null) {
               try {
                  var14.close();
               } catch (Throwable var20) {
                  var24.addSuppressed(var20);
               }
            }

            throw var24;
         }

         if (var14 != null) {
            var14.close();
         }

         GpuBufferSlice var25 = RenderSystem.getDynamicUniforms().writeTransform(RenderSystem.getModelViewMatrixCopy());

         try (RenderPass var26 = RenderSystem.getDevice()
               .createCommandEncoder()
               .createRenderPass(() -> "Weather Effect", var8, Optional.empty(), var9, OptionalDouble.empty())) {
            var26.setPipeline(var10);
            RenderSystem.bindDefaultUniforms(var26);
            var26.setUniform("DynamicTransforms", var25);
            var26.bindTexture("Sampler2", Minecraft.getInstance().gameRenderer.lightmap(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
            var26.setIndexBuffer(var12, var13);
            var26.setVertexBuffer(0, var11.slice());
            this.renderWeather(var26, var5, 0, var2.rainColumns.size());
            this.renderWeather(var26, var6, var2.rainColumns.size(), var2.snowColumns.size());
         }
      }
   }

   public void extractRenderState(ClientLevel var1, float var2, Vec3 var3, WeatherRenderState var4) {
      var4.intensity = var1.getRainLevel(var2);
      if (!(var4.intensity <= 0.0F)) {
         var4.radius = (Integer)Minecraft.getInstance().options.weatherRadius().get();
         int var5 = Mth.floor(var3.x);
         int var6 = Mth.floor(var3.y);
         int var7 = Mth.floor(var3.z);
         MutableBlockPos var8 = new MutableBlockPos();
         RandomSource var9 = RandomSource.createThreadLocalInstance();

         for (int var10 = var7 - var4.radius; var10 <= var7 + var4.radius; var10++) {
            for (int var11 = var5 - var4.radius; var11 <= var5 + var4.radius; var11++) {
               int var12 = var1.getHeight(Types.MOTION_BLOCKING, var11, var10);
               int var13 = Math.max(var6 - var4.radius, var12);
               int var14 = Math.max(var6 + var4.radius, var12);
               if (var14 - var13 != 0) {
                  Precipitation var19 = var1.getPrecipitationAt(var8.set(var11, var6, var10));
                  u6 var20 = _P.H(u6.class);
                  Precipitation var15 = var20 != null && var20.L() && var20.w().F() && var20.L().L(3) ? Precipitation.SNOW : var19;
                  if (var15 != Precipitation.NONE) {
                     int var16 = var11 * var11 * 3121 + var11 * 45238971 ^ var10 * var10 * 418711 + var10 * 13761;
                     var9.setSeed(var16);
                     int var17 = Math.max(var6, var12);
                     int var18 = LightCoordsUtil.getLightCoords(var1, var8.set(var11, var17, var10));
                     if (var15 == Precipitation.RAIN) {
                        var4.rainColumns.add(this.createRainColumnInstance(var9, var1.getGameTime(), var11, var13, var14, var10, var18, var2));
                     } else if (var15 == Precipitation.SNOW) {
                        var4.snowColumns.add(this.createSnowColumnInstance(var9, var1.getGameTime(), var11, var13, var14, var10, var18, var2));
                     }
                  }
               }
            }
         }
      }
   }

   private ColumnInstance createRainColumnInstance(RandomSource var1, long var2, int var4, int var5, int var6, int var7, int var8, float var9) {
      int var10 = (int)(var2 & 131071L);
      int var11 = var4 * var4 * 3121 + var4 * 45238971 + var7 * var7 * 418711 + var7 * 13761 & 0xFF;
      float var12 = 3.0F + var1.nextFloat();
      float var13 = -(var10 + var11 + var9) / 32.0F * var12;
      float var14 = var13 % 32.0F;
      return new ColumnInstance(var4, var7, var5, var6, 0.0F, var14, var8);
   }

   private GpuBuffer uploadVertexBuffer(ByteBuffer var1) {
      GpuDevice var2 = RenderSystem.getDevice();
      if (this.vertexBuffer == null || this.vertexBuffer.size() < var1.remaining()) {
         if (this.vertexBuffer != null) {
            this.vertexBuffer.close();
         }

         this.vertexBuffer = var2.createBuffer(() -> "Weather Vertex Buffer", 40, var1.remaining());
      }

      var2.createCommandEncoder().writeToBuffer(this.vertexBuffer.slice(), var1);
      return this.vertexBuffer;
   }

   private void renderWeather(RenderPass var1, AbstractTexture var2, int var3, int var4) {
      var1.bindTexture("Sampler0", var2.getTextureView(), var2.getSampler());
      var1.drawIndexed(var4 * 6, 1, var3 * 6, 0, 0);
   }

   private ColumnInstance createSnowColumnInstance(RandomSource var1, long var2, int var4, int var5, int var6, int var7, int var8, float var9) {
      int var10 = (int)(var2 & 131071L);
      float var11 = var10 + var9;
      float var12 = (float)(var1.nextDouble() + var11 * 0.01F * (float)var1.nextGaussian());
      float var13 = (float)(var1.nextDouble() + var11 * (float)var1.nextGaussian() * 0.001F);
      float var14 = -((float)(var2 & 511L) + var9) / 512.0F;
      int var15 = LightCoordsUtil.pack((LightCoordsUtil.block(var8) * 3 + 15) / 4, (LightCoordsUtil.sky(var8) * 3 + 15) / 4);
      return new ColumnInstance(var4, var7, var5, var6, var12, var14 + var13, var15);
   }

   private void renderInstances(VertexConsumer var1, List<ColumnInstance> var2, Vec3 var3, float var4, int var5, float var6) {
      if (!var2.isEmpty()) {
         float var7 = var5 * var5;

         for (ColumnInstance var9 : var2) {
            float var10 = (float)(var9.x + 0.5 - var3.x);
            float var11 = (float)(var9.z + 0.5 - var3.z);
            float var12 = (float)Mth.lengthSquared(var10, var11);
            float var13 = Mth.lerp(Math.min(var12 / var7, 1.0F), var4, 0.5F) * var6;
            int var14 = ARGB.white(var13);
            int var15 = (var9.z - Mth.floor(var3.z) + 16) * 32 + var9.x - Mth.floor(var3.x) + 16;
            float var16 = this.columnSizeX[var15] / 2.0F;
            float var17 = this.columnSizeZ[var15] / 2.0F;
            float var18 = var10 - var16;
            float var19 = var10 + var16;
            float var20 = (float)(var9.topY - var3.y);
            float var21 = (float)(var9.bottomY - var3.y);
            float var22 = var11 - var17;
            float var23 = var11 + var17;
            float var24 = var9.uOffset + 0.0F;
            float var25 = var9.uOffset + 1.0F;
            float var26 = var9.bottomY * 0.25F + var9.vOffset;
            float var27 = var9.topY * 0.25F + var9.vOffset;
            var1.addVertex(var18, var20, var22).setUv(var24, var26).setColor(var14).setLight(var9.lightCoords);
            var1.addVertex(var19, var20, var23).setUv(var25, var26).setColor(var14).setLight(var9.lightCoords);
            var1.addVertex(var19, var21, var23).setUv(var25, var27).setColor(var14).setLight(var9.lightCoords);
            var1.addVertex(var18, var21, var22).setUv(var24, var27).setColor(var14).setLight(var9.lightCoords);
         }
      }
   }
}
