package com.mojang.blaze3d.vulkan;

import a.c0;
import b.b;
import com.mojang.blaze3d.GpuFormat;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.pipeline.CompiledRenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.preprocessor.GlslPreprocessor;
import com.mojang.blaze3d.shaders.ShaderSource;
import com.mojang.blaze3d.shaders.ShaderType;
import com.mojang.blaze3d.systems.DeviceFeatures;
import com.mojang.blaze3d.systems.DeviceInfo;
import com.mojang.blaze3d.systems.DeviceLimits;
import com.mojang.blaze3d.systems.GpuDeviceBackend;
import com.mojang.blaze3d.systems.GpuQueryPool;
import com.mojang.blaze3d.systems.GpuSurfaceBackend;
import com.mojang.blaze3d.systems.HintsAndWorkarounds;
import com.mojang.blaze3d.textures.AddressMode;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuSampler;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vulkan.VulkanDevice.ShaderCompilationKey;
import com.mojang.blaze3d.vulkan.VulkanGpuBuffer.Direct;
import com.mojang.blaze3d.vulkan.checkpoints.CheckpointExtension;
import com.mojang.blaze3d.vulkan.glsl.GlslCompiler;
import com.mojang.blaze3d.vulkan.glsl.IntermediaryShaderModule;
import com.mojang.blaze3d.vulkan.glsl.ShaderCompileException;
import com.mojang.blaze3d.vulkan.glsl.GlslCompiler.CompiledModules;
import com.mojang.logging.LogUtils;
import it.unimi.dsi.fastutil.ints.IntIntPair;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.OptionalDouble;
import java.util.Set;
import java.util.function.Supplier;
import net.minecraft.client.renderer.ShaderDefines;
import net.minecraft.resources.Identifier;
import org.lwjgl.util.vma.Vma;
import org.lwjgl.vulkan.VK12;
import org.lwjgl.vulkan.VkDevice;
import org.lwjgl.vulkan.VkPhysicalDeviceLimits;
import org.lwjgl.vulkan.VkPhysicalDeviceVulkan11Properties;
import org.slf4j.Logger;

public class VulkanDevice implements GpuDeviceBackend {
   private static final Logger LOGGER = LogUtils.getLogger();
   private final ShaderSource defaultShaderSource;
   private final Map<RenderPipeline, VulkanRenderPipeline> pipelineCache = new IdentityHashMap<>();
   private final Map<ShaderCompilationKey, IntermediaryShaderModule> shaderCache = new HashMap<>();
   private final VulkanInstance instance;
   private final VkDevice vkDevice;
   private final long vma;
   private final GlslCompiler glslCompiler = new GlslCompiler();
   private final DeviceInfo deviceInfo;
   private final VulkanQueue graphicsQueue;
   private final VulkanQueue computeQueue;
   private final VulkanQueue transferQueue;
   private final boolean isIntegratedIntelMoltenVK;
   private final VulkanCommandEncoder commandEncoder;
   private final CheckpointExtension checkpointExtension;

   public VulkanDevice(ShaderSource var1, VulkanInstance var2, VulkanPhysicalDevice var3, Set<String> var4, VkDevice var5, long var6, CheckpointExtension var8) {
      this.defaultShaderSource = var1;
      this.instance = var2;
      this.vkDevice = var5;
      this.vma = var6;
      this.checkpointExtension = var8;
      HashSet var9 = new HashSet();

      for (String var11 : var2.getEnabledExtensions()) {
         var9.add(var11 + " (I)");
      }

      for (String var17 : var4) {
         var9.add(var17 + " (D)");
      }

      VkPhysicalDeviceLimits var16 = var3.vkPhysicalDeviceProperties().limits();
      VkPhysicalDeviceVulkan11Properties var18 = var3.vkPhysicalDeviceVulkan11Properties();
      this.deviceInfo = new DeviceInfo(
         var3.deviceName(),
         var3.vendorName(),
         var3.driverInfo(),
         true,
         "Vulkan",
         var16.timestampPeriod(),
         new DeviceLimits(
            (int)var16.maxSamplerAnisotropy(),
            (int)var16.minUniformBufferOffsetAlignment(),
            var16.maxImageDimension2D(),
            var18.maxMemoryAllocationSize() < 0L ? Long.MAX_VALUE : var18.maxMemoryAllocationSize(),
            var3.vkPhysicalDeviceMultiDrawPropertiesEXT().maxMultiDrawCount() < 0
               ? Integer.MAX_VALUE
               : var3.vkPhysicalDeviceMultiDrawPropertiesEXT().maxMultiDrawCount(),
            var16.maxColorAttachments()
         ),
         new DeviceFeatures(true, var4.contains("VK_EXT_multi_draw"), false, true, true, true, true),
         Collections.unmodifiableSet(var9),
         new HintsAndWorkarounds(false, false),
         var3.deviceType()
      );
      IntIntPair var12 = var3.graphicsQueueFamilyAndIndex();
      assert var12 != null;
      IntIntPair var13 = var3.computeQueueFamilyAndIndex();
      IntIntPair var14 = var3.transferQueueFamilyAndIndex();
      this.graphicsQueue = new VulkanQueue(this, var12.leftInt(), var12.rightInt());
      if (var13 != null) {
         this.computeQueue = new VulkanQueue(this, var13.leftInt(), var13.rightInt());
      } else {
         this.computeQueue = this.graphicsQueue;
      }

      if (var14 != null) {
         this.transferQueue = new VulkanQueue(this, var14.leftInt(), var14.rightInt());
      } else {
         this.transferQueue = this.computeQueue;
      }

      this.isIntegratedIntelMoltenVK = var3.vkPhysicalDeviceProperties().deviceType() == 1
         && var3.vkPhysicalDeviceProperties().vendorID() == 32902
         && var3.vkPhysicalDeviceDriverProperties().driverID() == 14;
      var3.close();
      this.commandEncoder = new VulkanCommandEncoder(this);
   }

   public void close() {
      this.checkpointExtension.close();
      this.commandEncoder.destroy();
      this.clearPipelineCache();
      Vma.vmaDestroyAllocator(this.vma);
      VK12.vkDestroyDevice(this.vkDevice, null);
      this.instance.close();
      this.glslCompiler.close();
   }

   public VulkanInstance instance() {
      return this.instance;
   }

   public long vma() {
      return this.vma;
   }

   public CheckpointExtension checkpointExtension() {
      return this.checkpointExtension;
   }

   public VulkanCommandEncoder createCommandEncoder() {
      return this.commandEncoder;
   }

   public GpuSampler createSampler(AddressMode var1, AddressMode var2, FilterMode var3, FilterMode var4, int var5, OptionalDouble var6) {
      return new VulkanGpuSampler(this, var1, var2, var3, var4, var5, var6);
   }

   public GpuBuffer createBuffer(Supplier<String> var1, int var2, ByteBuffer var3) {
      VulkanGpuBuffer var4 = this.createBuffer(var1, var2 | 8, var3.remaining());
      this.createCommandEncoder().writeToBuffer(var4.slice(), var3);
      return var4;
   }

   public VulkanGpuBuffer createBuffer(Supplier<String> var1, int var2, long var3) {
      return new Direct(this, var1, var2, var3, this.isIntegratedIntelMoltenVK);
   }

   public DeviceInfo getDeviceInfo() {
      return this.deviceInfo;
   }

   public GpuSurfaceBackend createSurface(long var1) {
      return new VulkanGpuSurface(this, var1);
   }

   public List<String> getLastDebugMessages() {
      return List.of();
   }

   public VkDevice vkDevice() {
      return this.vkDevice;
   }

   public GpuTexture createTexture(String var1, int var2, GpuFormat var3, int var4, int var5, int var6, int var7) {
      return new VulkanGpuTexture(this, var2, this.isDebuggingEnabled() && var1 != null ? var1 : "", var3, var4, var5, var6, var7);
   }

   public GpuTexture createTexture(Supplier<String> var1, int var2, GpuFormat var3, int var4, int var5, int var6, int var7) {
      return new VulkanGpuTexture(this, var2, this.isDebuggingEnabled() && var1 != null ? (String)var1.get() : "", var3, var4, var5, var6, var7);
   }

   public CompiledRenderPipeline precompilePipeline(RenderPipeline var1, ShaderSource var2) {
      ShaderSource var3 = var2 == null ? this.defaultShaderSource : var2;
      return (CompiledRenderPipeline)this.pipelineCache.computeIfAbsent(var1, var3x -> this.compilePipeline(var1, var3));
   }

   public GpuQueryPool createTimestampQueryPool(int var1) {
      return new VulkanQueryPool(this, var1);
   }

   public GpuTextureView createTextureView(GpuTexture var1, int var2, int var3) {
      return new VulkanGpuTextureView(this, (VulkanGpuTexture)var1, var2, var3);
   }

   public GpuTextureView createTextureView(GpuTexture var1) {
      return this.createTextureView(var1, 0, var1.getMipLevels());
   }

   public void clearPipelineCache() {
      this.graphicsQueue.waitIdle();
      this.pipelineCache.values().forEach(VulkanRenderPipeline::destroy);
      this.pipelineCache.clear();
      this.shaderCache.values().forEach(IntermediaryShaderModule::close);
      this.shaderCache.clear();
   }

   public long getTimestampNow() {
      return this.commandEncoder.getTimestampNow();
   }

   protected IntermediaryShaderModule getOrCompileShader(Identifier var1, ShaderType var2, ShaderDefines var3, ShaderSource var4) {
      b var6 = new b(true);
      var1 = var1;
      var2 = var2;
      var3 = var3;
      var4 = var4;
      IntermediaryShaderModule var7 = c0.G(var1, var2, var3);
      if (var7 != null) {
         var6.d(var7);
      }

      if (var6.a()) {
         return (IntermediaryShaderModule)var6.b();
      }

      ShaderCompilationKey var5 = new ShaderCompilationKey(var1, var2, var3);
      return this.shaderCache.computeIfAbsent(var5, var3x -> this.compileShader(var5, var4));
   }

   private IntermediaryShaderModule compileShader(ShaderCompilationKey var1, ShaderSource var2) {
      String var3 = var2.get(var1.id, var1.type);
      if (var3 == null) {
         LOGGER.error("Couldn't find source for {} shader ({})", var1.type, var1.id);
         return IntermediaryShaderModule.INVALID;
      }

      String var4 = GlslPreprocessor.injectDefines(var3, var1.defines);

      try {
         return this.glslCompiler.createIntermediary(var1.id.toDebugFileName(), var4, var1.type);
      } catch (ShaderCompileException var6) {
         LOGGER.error("Couldn't compile {} shader {}: {}", new Object[]{var1.type, var1.id, var6.getMessage()});
         return IntermediaryShaderModule.INVALID;
      }
   }

   private VulkanRenderPipeline compilePipeline(RenderPipeline var1, ShaderSource var2) {
      IntermediaryShaderModule var3 = this.getOrCompileShader(var1.getVertexShader(), ShaderType.VERTEX, var1.getShaderDefines(), var2);
      IntermediaryShaderModule var4 = this.getOrCompileShader(var1.getFragmentShader(), ShaderType.FRAGMENT, var1.getShaderDefines(), var2);
      if (var3 == IntermediaryShaderModule.INVALID) {
         LOGGER.error("Couldn't compile pipeline {}: vertex shader {} was invalid", var1.getLocation(), var1.getVertexShader());
         return new VulkanRenderPipeline(var1, this, 0L, 0L, 0L, VulkanBindGroupLayout.INVALID_LAYOUT, 0L, 0L);
      }

      if (var4 == IntermediaryShaderModule.INVALID) {
         LOGGER.error("Couldn't compile pipeline {}: fragment shader {} was invalid", var1.getLocation(), var1.getFragmentShader());
         return new VulkanRenderPipeline(var1, this, 0L, 0L, 0L, VulkanBindGroupLayout.INVALID_LAYOUT, 0L, 0L);
      }

      try {
         CompiledModules var5 = this.glslCompiler.compile(this, var1, var3, var4);
         return VulkanRenderPipeline.compile(this, var5.layout(), var1, var5.vertex(), var5.fragment());
      } catch (ShaderCompileException var6) {
         LOGGER.error("Couldn't compile pipeline {}: {}", var1.getLocation(), var6.getMessage());
         return new VulkanRenderPipeline(var1, this, 0L, 0L, 0L, VulkanBindGroupLayout.INVALID_LAYOUT, 0L, 0L);
      }
   }

   protected VulkanRenderPipeline getOrCompilePipeline(RenderPipeline var1) {
      return this.pipelineCache.computeIfAbsent(var1, var2 -> this.compilePipeline(var1, this.defaultShaderSource));
   }

   public boolean isDebuggingEnabled() {
      return this.instance.debug().enabled();
   }

   public VulkanQueue graphicsQueue() {
      return this.graphicsQueue;
   }

   public VulkanQueue computeQueue() {
      return this.computeQueue;
   }

   public VulkanQueue transferQueue() {
      return this.transferQueue;
   }
}
