package com.mojang.blaze3d.opengl;

import a.c0;
import b.b;
import com.google.common.annotations.VisibleForTesting;
import com.google.common.collect.Sets;
import com.mojang.blaze3d.opengl.GlProgram.1;
import com.mojang.blaze3d.opengl.Uniform.Sampler;
import com.mojang.blaze3d.opengl.Uniform.Ubo;
import com.mojang.blaze3d.opengl.Uniform.Utb;
import com.mojang.blaze3d.pipeline.BindGroupLayout;
import com.mojang.blaze3d.pipeline.BindGroupLayout.UniformDescription;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.blaze3d.vertex.VertexFormatElement;
import com.mojang.logging.LogUtils;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import net.minecraft.client.renderer.ShaderManager.CompilationException;
import org.lwjgl.opengl.GL33C;
import org.slf4j.Logger;
import recovery.perf.RecoveredRenderFix;

public class GlProgram implements AutoCloseable {
   private static final Logger LOGGER = LogUtils.getLogger();
   public static final Set<String> BUILT_IN_UNIFORMS = Sets.newHashSet(new String[]{"Projection", "Lighting", "Fog", "Globals"});
   public static final GlProgram INVALID_PROGRAM = new GlProgram(-1, "invalid");
   private final Map<String, Uniform> uniformsByName = new HashMap<>();
   private final int programId;
   private final String debugLabel;

   private GlProgram(int var1, String var2) {
      this.programId = var1;
      this.debugLabel = var2;
   }

   @Override
   public String toString() {
      return this.debugLabel;
   }

   @Override
   public void close() {
      new b(false);
      c0.d(this);
      this.uniformsByName.values().forEach(Uniform::close);
      GlStateManager.glDeleteProgram(this.programId);
   }

   public static GlProgram link(GlShaderModule var0, GlShaderModule var1, VertexFormat[] var2, String var3) throws CompilationException {
      int var4 = GlStateManager.glCreateProgram();
      if (var4 <= 0) {
         throw new CompilationException("Could not create shader program (returned program ID " + var4 + ")");
      }

      int var5 = 0;
      String var6 = null;

      for (VertexFormat var10 : var2) {
         if (var10 != null) {
            for (VertexFormatElement var12 : var10.getElements()) {
               String var13 = var12.name();
               if (!var13.equals(var6)) {
                  GlStateManager._glBindAttribLocation(var4, var5, var13);
               }

               var6 = var13;
               var5++;
            }
         }
      }

      GlStateManager.glAttachShader(var4, var0.getShaderId());
      GlStateManager.glAttachShader(var4, var1.getShaderId());
      GlStateManager.glLinkProgram(var4);
      int var20 = GlStateManager.glGetProgrami(var4, 35714);
      String var21 = GlStateManager.glGetProgramInfoLog(var4, 32768);
      if (var20 != 0 && !var21.contains("Failed for unknown reason")) {
         if (!var21.isEmpty()) {
            LOGGER.info("Info log when linking program containing VS {} and FS {}. Log output: {}", new Object[]{var0.getId(), var1.getId(), var21});
         }

         GlProgram var15 = new GlProgram(var4, var3);
         b var14 = new b(false, var15);
         var0 = var0;
         var1 = var1;
         var2 = var2;
         var3 = var3;
         c0.C((GlProgram)var14.b(), var0, var1);
         return var14.a() ? (GlProgram)var14.b() : var15;
      } else {
         throw new CompilationException(
            "Error encountered when linking program containing VS " + var0.getId() + " and FS " + var1.getId() + ". Log output: " + var21
         );
      }
   }

   public String getDebugLabel() {
      return this.debugLabel;
   }

   public Map<String, Uniform> getUniforms() {
      return this.uniformsByName;
   }

   @VisibleForTesting
   public int getProgramId() {
      return this.programId;
   }

   public Uniform getUniform(String var1) {
      RenderSystem.assertOnRenderThread();
      return this.uniformsByName.get(var1);
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void setupBindGroupLayouts(List<BindGroupLayout> var1) {
      b var12 = new b(true);
      var1 = var1;
      if (c0.h(this, var1)) {
         var12.c(true);
      }

      if (var12.a()) {
         RecoveredRenderFix.repairUniforms(this);
      } else {
         BindGroupLayout.ensureCompatible(var1);
         List var2 = BindGroupLayout.flattenUniforms(var1);
         List var3 = BindGroupLayout.flattenSamplers(var1);
         int var4 = 0;
         int var5 = 0;

         for (UniformDescription var7 : var2) {
            String var8 = var7.name();

            Object var9 = switch (1.$SwitchMap$com$mojang$blaze3d$shaders$UniformType[var7.type().ordinal()]) {
               case 1 -> {
                  int var22 = GL33C.glGetUniformBlockIndex(this.programId, var8);
                  if (var22 == -1) {
                     yield null;
                  } else {
                     int var23 = var4++;
                     GL33C.glUniformBlockBinding(this.programId, var22, var23);
                     yield new Ubo(var23);
                  }
               }
               case 2 -> {
                  int var10 = GlStateManager._glGetUniformLocation(this.programId, var8);
                  if (var10 == -1) {
                     LOGGER.warn("{} shader program does not use utb {} defined in the pipeline. This might be a bug.", this.debugLabel, var8);
                     yield null;
                  } else {
                     int var11 = var5++;
                     yield new Utb(var10, var11, Objects.requireNonNull(var7.gpuFormat()));
                  }
               }
               default -> throw new MatchException(null, null);
            };
            if (var9 != null) {
               this.uniformsByName.put(var8, (Uniform)var9);
            }
         }

         for (String var16 : var3) {
            int var18 = GlStateManager._glGetUniformLocation(this.programId, var16);
            if (var18 == -1) {
               LOGGER.warn("{} shader program does not use sampler {} defined in the pipeline. This might be a bug.", this.debugLabel, var16);
            } else {
               int var20 = var5++;
               this.uniformsByName.put(var16, new Sampler(var18, var20));
            }
         }

         int var15 = GlStateManager.glGetProgrami(this.programId, 35382);

         for (int var17 = 0; var17 < var15; var17++) {
            String var19 = GL33C.glGetActiveUniformBlockName(this.programId, var17);
            if (!this.uniformsByName.containsKey(var19)) {
               if (!var3.contains(var19) && BUILT_IN_UNIFORMS.contains(var19)) {
                  int var21 = var4++;
                  GL33C.glUniformBlockBinding(this.programId, var17, var21);
                  this.uniformsByName.put(var19, new Ubo(var21));
               } else {
                  LOGGER.warn("Found unknown and unsupported uniform {} in {}", var19, this.debugLabel);
               }
            }
         }

         RecoveredRenderFix.repairUniforms(this);
      }
   }
}
