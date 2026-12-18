package com.mojang.blaze3d.opengl;

import a.c0;
import a.mg;
import b.b;
import com.mojang.blaze3d.GpuFormat;
import com.mojang.blaze3d.GpuOutOfMemoryException;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.opengl.GlDevice.ShaderCompilationKey;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.preprocessor.GlslPreprocessor;
import com.mojang.blaze3d.shaders.GpuDebugOptions;
import com.mojang.blaze3d.shaders.ShaderSource;
import com.mojang.blaze3d.shaders.ShaderType;
import com.mojang.blaze3d.systems.CommandEncoderBackend;
import com.mojang.blaze3d.systems.DeviceInfo;
import com.mojang.blaze3d.systems.GpuDeviceBackend;
import com.mojang.blaze3d.systems.GpuQueryPool;
import com.mojang.blaze3d.systems.GpuSurfaceBackend;
import com.mojang.blaze3d.textures.AddressMode;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuSampler;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.logging.LogUtils;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.OptionalDouble;
import java.util.function.Supplier;
import net.minecraft.client.renderer.ShaderDefines;
import net.minecraft.client.renderer.ShaderManager.CompilationException;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import org.apache.commons.lang3.StringUtils;
import org.lwjgl.glfw.GLFW;
import org.lwjgl.opengl.ARBClipControl;
import org.lwjgl.opengl.GL;
import org.lwjgl.opengl.GL33C;
import org.lwjgl.opengl.GLCapabilities;
import org.slf4j.Logger;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

public class GlDevice implements GpuDeviceBackend {
   private static final Logger LOGGER = LogUtils.getLogger();
   protected static boolean USE_GL_ARB_vertex_attrib_binding = true;
   protected static boolean USE_GL_KHR_debug = true;
   protected static boolean USE_GL_EXT_debug_label = true;
   protected static boolean USE_GL_ARB_debug_output = true;
   protected static boolean USE_GL_ARB_direct_state_access = true;
   protected static boolean USE_GL_ARB_buffer_storage = true;
   protected static boolean USE_GL_ARB_base_instance = true;
   protected static boolean USE_GL_ARB_draw_indirect = true;
   protected static boolean USE_GL_ARB_multi_draw_indirect = true;
   protected static boolean USE_GL_ARB_shader_draw_parameters = true;
   private final GlCommandEncoder encoder;
   private final GlDebug debugLog;
   private final GlDebugLabel debugLabels;
   private final DirectStateAccess directStateAccess;
   private final ShaderSource defaultShaderSource;
   private final Map<RenderPipeline, GlRenderPipeline> pipelineCache = new IdentityHashMap<>();
   private final Map<ShaderCompilationKey, GlShaderModule> shaderCache = new HashMap<>();
   private final FrameBufferCache frameBufferCache = new FrameBufferCache();
   private final VertexArrayCache vertexArrayCache;
   private final BufferStorage bufferStorage;
   private final DeviceInfo deviceInfo;

   public GlDevice(long var1, ShaderSource var3, GpuDebugOptions var4) {
      GLFW.glfwMakeContextCurrent(var1);
      GLCapabilities var5 = GL.createCapabilities();
      HashSet var6 = new HashSet();
      int var7;
      if (var5.GL_EXT_texture_filter_anisotropic) {
         var7 = Mth.floor(GL33C.glGetFloat(34047));
         var6.add("GL_EXT_texture_filter_anisotropic");
      } else {
         var7 = 1;
      }

      GlHeuristics var8 = new GlHeuristics(GlStateManager._getString(7937));
      this.debugLog = GlDebug.enableDebugCallback(var4.logLevel(), var4.synchronousLogs(), var6);
      this.debugLabels = GlDebugLabel.create(var5, var4.useLabels(), var6);
      this.vertexArrayCache = VertexArrayCache.create(var5, this.debugLabels, var6);
      this.handler$bef000$sodium$disableBufferStorage(var1, var3, var4, null);
      this.bufferStorage = BufferStorage.create(var5, var6);
      this.directStateAccess = DirectStateAccess.create(var5, var6, var8);
      this.defaultShaderSource = var3;
      GL33C.glEnable(34895);
      GL33C.glEnable(34370);
      if (var5.GL_ARB_clip_control) {
         ARBClipControl.glClipControl(36001, 37727);
         var6.add("GL_ARB_clip_control");
      }

      if (var5.GL_ARB_shader_draw_parameters && USE_GL_ARB_shader_draw_parameters) {
         var6.add("GL_ARB_shader_draw_parameters");
      }

      if (var5.GL_ARB_draw_indirect && USE_GL_ARB_draw_indirect) {
         var6.add("GL_ARB_draw_indirect");
         if (var5.GL_ARB_multi_draw_indirect && USE_GL_ARB_multi_draw_indirect) {
            var6.add("GL_ARB_multi_draw_indirect");
         }
      }

      if (var5.GL_ARB_base_instance && USE_GL_ARB_base_instance) {
         var6.add("GL_ARB_base_instance");
      }

      this.deviceInfo = var8.createDeviceInfo(var5, var7, var6);
      this.encoder = new GlCommandEncoder(this);
   }

   public void close() {
      this.clearPipelineCache();
      this.encoder.close();
   }

   public CommandEncoderBackend createCommandEncoder() {
      return this.encoder;
   }

   public GpuSampler createSampler(AddressMode var1, AddressMode var2, FilterMode var3, FilterMode var4, int var5, OptionalDouble var6) {
      return new GlSampler(var1, var2, var3, var4, var5, var6);
   }

   public GpuBuffer createBuffer(Supplier<String> var1, int var2, long var3) {
      GlStateManager.clearGlErrors();
      GlBuffer var5 = this.bufferStorage.createBuffer(this.directStateAccess, var2, var3);
      int var6 = GlStateManager._getError();
      if (var6 == 1285) {
         throw new GpuOutOfMemoryException("Could not allocate buffer of " + var3 + " for " + var1);
      }

      if (var6 != 0) {
         throw new IllegalStateException("OpenGL error " + var6);
      }

      this.debugLabels.applyLabel(var5, var1);
      return var5;
   }

   public GpuBuffer createBuffer(Supplier<String> var1, int var2, ByteBuffer var3) {
      GlStateManager.clearGlErrors();
      long var4 = var3.remaining();
      GlBuffer var6 = this.bufferStorage.createBuffer(this.directStateAccess, var2, var3);
      int var7 = GlStateManager._getError();
      if (var7 == 1285) {
         throw new GpuOutOfMemoryException("Could not allocate buffer of " + var4 + " for " + var1);
      }

      if (var7 != 0) {
         throw new IllegalStateException("OpenGL error " + var7);
      }

      this.debugLabels.applyLabel(var6, var1);
      return var6;
   }

   public DeviceInfo getDeviceInfo() {
      return this.deviceInfo;
   }

   public GpuSurfaceBackend createSurface(long var1) {
      return new GlSurface(var1);
   }

   public List<String> getLastDebugMessages() {
      return this.debugLog == null ? Collections.emptyList() : this.debugLog.getLastOpenGlDebugMessages();
   }

   private void handler$bef000$sodium$disableBufferStorage(long var1, ShaderSource var3, GpuDebugOptions var4, CallbackInfo var5) {
      String var6 = GlStateManager._getString(7936);
      String var7 = GlStateManager._getString(7937);
      boolean var8 = var7.toLowerCase(Locale.ROOT).contains("nvidia");
      boolean var9;
      if (!var6.contains("intel")) {
         var9 = false;
      } else if (var7.contains("2500")) {
         var9 = true;
      } else if (var7.contains("4000")) {
         var9 = true;
      } else {
         var9 = var7.contains("hd graphics (byt)") || var7.endsWith("hd graphics");
      }

      USE_GL_ARB_buffer_storage = !var8 && !var9;
   }

   private static void sacrificeShaderToOpenGlAndAmd() {
      int var0 = GlStateManager.glCreateShader(35633);
      int var1 = GlStateManager.glCreateProgram();
      GlStateManager.glAttachShader(var1, var0);
      GlStateManager.glDeleteShader(var0);
      GlStateManager.glDeleteProgram(var1);
   }

   public GpuTexture createTexture(String var1, int var2, GpuFormat var3, int var4, int var5, int var6, int var7) {
      GlStateManager.clearGlErrors();
      int var8 = GlStateManager._genTexture();
      if (var1 == null) {
         var1 = String.valueOf(var8);
      }

      boolean var10 = (var2 & 16) != 0;
      char var9;
      if (var10) {
         GL33C.glBindTexture(34067, var8);
         var9 = '蔓';
      } else {
         GlStateManager._bindTexture(var8);
         var9 = 3553;
      }

      GlStateManager._texParameter(var9, 33085, var7 - 1);
      GlStateManager._texParameter(var9, 33082, 0);
      GlStateManager._texParameter(var9, 33083, var7 - 1);
      if (var3.hasDepthAspect()) {
         GlStateManager._texParameter(var9, 34892, 0);
      }

      int var11 = GlConst.toGlInternalId(var3);
      int var12 = GlConst.toGlExternalId(var3);
      int var13 = GlConst.toGlType(var3);
      if (var11 != 0 && var12 != 0 && var13 != 0) {
         if (var10) {
            for (int var17 : GlConst.CUBEMAP_TARGETS) {
               for (int var18 = 0; var18 < var7; var18++) {
                  GlStateManager._texImage2D(var17, var18, var11, var4 >> var18, var5 >> var18, 0, var12, var13, null);
               }
            }
         } else {
            for (int var19 = 0; var19 < var7; var19++) {
               GlStateManager._texImage2D(var9, var19, var11, var4 >> var19, var5 >> var19, 0, var12, var13, null);
            }
         }

         int var20 = GlStateManager._getError();
         if (var20 == 1285) {
            throw new GpuOutOfMemoryException("Could not allocate texture of " + var4 + "x" + var5 + " for " + var1);
         }

         if (var20 != 0) {
            throw new IllegalStateException("OpenGL error " + var20);
         }

         GlTexture var21 = new GlTexture(var2, var1, var3, var4, var5, var6, var7, var8, this.frameBufferCache);
         this.debugLabels.applyLabel(var21);
         return var21;
      } else {
         throw new IllegalArgumentException(var3 + " format cannot be used to create textures");
      }
   }

   public GpuTexture createTexture(Supplier<String> var1, int var2, GpuFormat var3, int var4, int var5, int var6, int var7) {
      return this.createTexture(this.debugLabels.exists() && var1 != null ? (String)var1.get() : null, var2, var3, var4, var5, var6, var7);
   }

   public GlRenderPipeline precompilePipeline(RenderPipeline var1, ShaderSource var2) {
      ShaderSource var3 = var2 == null ? this.defaultShaderSource : var2;
      return this.pipelineCache.computeIfAbsent(var1, var2x -> this.compilePipeline(var2x, var3));
   }

   public GpuQueryPool createTimestampQueryPool(int var1) {
      return new GlQueryPool(var1);
   }

   public GpuTextureView createTextureView(GpuTexture var1, int var2, int var3) {
      return new GlTextureView((GlTexture)var1, var2, var3, this.frameBufferCache);
   }

   public GpuTextureView createTextureView(GpuTexture var1) {
      return this.createTextureView(var1, 0, var1.getMipLevels());
   }

   public void clearPipelineCache() {
      for (GlRenderPipeline var2 : this.pipelineCache.values()) {
         if (var2.program() != GlProgram.INVALID_PROGRAM) {
            var2.program().close();
         }
      }

      this.pipelineCache.clear();

      for (GlShaderModule var5 : this.shaderCache.values()) {
         if (var5 != GlShaderModule.INVALID_SHADER) {
            var5.close();
         }
      }

      this.shaderCache.clear();
      String var4 = GlStateManager._getString(7937);
      if (var4.contains("AMD")) {
         sacrificeShaderToOpenGlAndAmd();
      }
   }

   public long getTimestampNow() {
      return GL33C.glGetInteger64(36392);
   }

   private GlProgram compileProgram(RenderPipeline var1, ShaderSource var2) {
      GlShaderModule var3 = this.getOrCompileShader(var1.getVertexShader(), ShaderType.VERTEX, var1.getShaderDefines(), var2);
      GlShaderModule var4 = this.getOrCompileShader(var1.getFragmentShader(), ShaderType.FRAGMENT, var1.getShaderDefines(), var2);
      if (var3 == GlShaderModule.INVALID_SHADER) {
         LOGGER.error("Couldn't compile pipeline {}: vertex shader {} was invalid", var1.getLocation(), var1.getVertexShader());
         return GlProgram.INVALID_PROGRAM;
      }

      if (var4 == GlShaderModule.INVALID_SHADER) {
         LOGGER.error("Couldn't compile pipeline {}: fragment shader {} was invalid", var1.getLocation(), var1.getFragmentShader());
         return GlProgram.INVALID_PROGRAM;
      }

      try {
         VertexFormat[] var10002 = var1.getVertexFormatBindings();
         String var10003 = var1.getLocation().toString();
         Object var10 = null;
         String var9 = var10003;
         VertexFormat[] var8 = var10002;
         GlShaderModule var7 = var4;
         GlShaderModule var6 = var3;

         GlProgram var10000;
         try {
            Object[] var21 = new Object[]{var6, var7, var8, var9};
            var10000 = GlProgram.link((GlShaderModule)var21[0], (GlShaderModule)var21[1], (VertexFormat[])var21[2], (String)var21[3]);
         } catch (Exception var18) {
            Exception var11 = var18;
            if (!(var18 instanceof CompilationException)) {
               throw var18;
            }

            GlProgram var13;
            try (mg var12 = c0.v(var6, var7)) {
               if (var12 == null) {
                  throw var11;
               }

               Object[] var15 = new Object[]{var12.H0(), var12.Hi(), var8, var9};
               var13 = GlProgram.link((GlShaderModule)var15[0], (GlShaderModule)var15[1], (VertexFormat[])var15[2], (String)var15[3]);
            }

            var10000 = var13;
         }

         GlProgram var5 = var10000;
         var5.setupBindGroupLayouts(var1.getBindGroupLayouts());
         this.debugLabels.applyLabel(var5);
         return var5;
      } catch (IllegalArgumentException var19) {
         LOGGER.error("Couldn't compile program for pipeline {}: {}", var1.getLocation(), var19.getMessage());
         return GlProgram.INVALID_PROGRAM;
      } catch (CompilationException var20) {
         LOGGER.error("Couldn't compile program for pipeline {}: {}", var1.getLocation(), var20);
         return GlProgram.INVALID_PROGRAM;
      }
   }

   public DirectStateAccess directStateAccess() {
      return this.directStateAccess;
   }

   protected GlShaderModule getOrCompileShader(Identifier var1, ShaderType var2, ShaderDefines var3, ShaderSource var4) {
      b var6 = new b(true);
      var1 = var1;
      var2 = var2;
      var3 = var3;
      var4 = var4;
      GlShaderModule var7 = c0.p(var1, var2, var3);
      if (var7 != null) {
         var6.d(var7);
      }

      if (var6.a()) {
         return (GlShaderModule)var6.b();
      }

      ShaderCompilationKey var5 = new ShaderCompilationKey(var1, var2, var3);
      return this.shaderCache.computeIfAbsent(var5, var2x -> this.compileShader(var2x, var4));
   }

   private GlShaderModule compileShader(ShaderCompilationKey var1, ShaderSource var2) {
      String var3 = var2.get(var1.id, var1.type);
      if (var3 == null) {
         LOGGER.error("Couldn't find source for {} shader ({})", var1.type, var1.id);
         return GlShaderModule.INVALID_SHADER;
      } else {
         String var4 = GlslPreprocessor.injectDefines(var3, var1.defines);
         int var5 = GlStateManager.glCreateShader(GlConst.toGl(var1.type));
         GlStateManager.glShaderSource(var5, var4);
         GlStateManager.glCompileShader(var5);
         if (GlStateManager.glGetShaderi(var5, 35713) == 0) {
            String var7 = StringUtils.trim(GlStateManager.glGetShaderInfoLog(var5, 32768));
            LOGGER.error("Couldn't compile {} shader ({}): {}", new Object[]{var1.type.getName(), var1.id, var7});
            return GlShaderModule.INVALID_SHADER;
         } else {
            GlShaderModule var6 = new GlShaderModule(var5, var1.id, var1.type);
            this.debugLabels.applyLabel(var6);
            return var6;
         }
      }
   }

   public FrameBufferCache frameBufferCache() {
      return this.frameBufferCache;
   }

   public VertexArrayCache vertexArrayCache() {
      return this.vertexArrayCache;
   }

   private GlRenderPipeline compilePipeline(RenderPipeline var1, ShaderSource var2) {
      return new GlRenderPipeline(var1, this.compileProgram(var1, var2));
   }

   public BufferStorage getBufferStorage() {
      return this.bufferStorage;
   }

   public GlDebugLabel debugLabels() {
      return this.debugLabels;
   }

   protected GlRenderPipeline getOrCompilePipeline(RenderPipeline var1) {
      return this.pipelineCache.computeIfAbsent(var1, var1x -> this.compilePipeline(var1x, this.defaultShaderSource));
   }

   public boolean isDebuggingEnabled() {
      return this.debugLog != null;
   }
}
