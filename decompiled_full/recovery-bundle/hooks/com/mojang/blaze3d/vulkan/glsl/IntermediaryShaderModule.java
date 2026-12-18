package com.mojang.blaze3d.vulkan.glsl;

import a.c0;
import b.b;
import com.mojang.blaze3d.vulkan.VulkanDevice;
import com.mojang.blaze3d.vulkan.VulkanUtils;
import com.mojang.blaze3d.vulkan.VulkanBindGroupLayout.Entry;
import com.mojang.blaze3d.vulkan.glsl.IntermediaryShaderModule.1;
import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import java.nio.LongBuffer;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import org.jspecify.annotations.Nullable;
import org.lwjgl.PointerBuffer;
import org.lwjgl.system.MemoryStack;
import org.lwjgl.system.MemoryUtil;
import org.lwjgl.util.spvc.Spvc;
import org.lwjgl.util.spvc.SpvcReflectedResource;
import org.lwjgl.util.spvc.SpvcReflectedResource.Buffer;
import org.lwjgl.vulkan.VK12;
import org.lwjgl.vulkan.VkShaderModuleCreateInfo;

public record IntermediaryShaderModule(
   String name,
   @Nullable ByteBuffer spirv,
   List<SpvUniformBuffer> uniformBuffers,
   List<SpvSampler> samplers,
   List<SpvVariable> outputs,
   List<SpvVariable> inputs
) implements AutoCloseable {
   public static final IntermediaryShaderModule INVALID = new IntermediaryShaderModule(
      "invalid", null, new ArrayList<>(), new ArrayList<>(), new ArrayList<>(), new ArrayList<>()
   );

   @Override
   public void close() {
      MemoryUtil.memFree(this.spirv);
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void rebind(List<String> var1, List<Entry> var2) throws ShaderCompileException {
      b var12 = new b(true);
      var1 = var1;
      var2 = var2;
      String var13 = c0.v(this);
      if (var13 != null) {
         ArrayList var14 = new ArrayList(var2.size());

         for (Entry var16 : var2) {
            var14.add(var16.name());
         }

         if (!c0.w(var13, var1, var14)) {
            throw new IllegalStateException("Failed to rebind Vulkan shader " + var13);
         }

         var12.c(true);
      }

      if (!var12.a()) {
         if (this.spirv == null) {
            throw new IllegalStateException("Attempt to use invalid shader");
         }

         IntBuffer var3 = this.spirv.asIntBuffer();
         HashSet var4 = new HashSet();
         HashSet var5 = new HashSet();
         HashSet var6 = new HashSet();

         for (SpvVariable var8 : this.inputs) {
            var4.add(var8.name());
         }

         for (SpvUniformBuffer var22 : this.uniformBuffers) {
            var6.add(var22.name());
         }

         for (SpvSampler var23 : this.samplers) {
            var5.add(var23.name());
         }

         String var21 = null;
         int var24 = 0;

         for (int var9 = 0; var9 < var1.size(); var9++) {
            String var10 = (String)var1.get(var9);
            SpvVariable var11 = this.getInputVariable(var10);
            if (var11 != null) {
               if (!var10.equals(var21)) {
                  var3.put(var11.locationOffset(), var24);
                  var4.remove(var10);
               }

               var24++;
               var21 = var10;
            }
         }

         for (int var25 = 0; var25 < var2.size(); var25++) {
            Entry var26 = (Entry)var2.get(var25);
            switch (1.$SwitchMap$com$mojang$blaze3d$vulkan$VulkanBindGroupLayout$VulkanBindGroupEntryType[var26.type().ordinal()]) {
               case 1:
                  SpvUniformBuffer var29 = this.getUniformBuffer(var26.name());
                  if (var29 != null) {
                     var3.put(var29.bindingOffset(), var25);
                     var6.remove(var26.name());
                  }
                  break;
               case 2:
                  SpvSampler var28 = this.getSampler(var26.name());
                  if (var28 != null) {
                     if (var28.dimensions() != 1 && var28.dimensions() != 3) {
                        throw new ShaderCompileException(
                           "Unsupported texture dimensions '" + SpvcUtil.imageDimensionToString(var28.dimensions()) + "' for sampler " + var26.name()
                        );
                     }

                     var3.put(var28.bindingOffset(), var25);
                     var5.remove(var26.name());
                  }
                  break;
               case 3:
                  SpvSampler var27 = this.getSampler(var26.name());
                  if (var27 != null) {
                     if (var27.dimensions() != 5) {
                        throw new ShaderCompileException(
                           "Unsupported texel buffer dimensions '" + SpvcUtil.imageDimensionToString(var27.dimensions()) + "' for sampler " + var26.name()
                        );
                     }

                     var3.put(var27.bindingOffset(), var25);
                     var5.remove(var26.name());
                  }
            }
         }

         if (!var4.isEmpty()) {
            throw new ShaderCompileException("Shader expects input variables which are not being provided: " + var4);
         }

         if (!var6.isEmpty()) {
            throw new ShaderCompileException("Shader expects uniform buffers which are not being provided: " + var6);
         }

         if (!var5.isEmpty()) {
            throw new ShaderCompileException("Shader expects samplers which are not being provided: " + var5);
         }
      }
   }

   private SpvSampler getSampler(String var1) {
      for (SpvSampler var3 : this.samplers) {
         if (var3.name().equals(var1)) {
            return var3;
         }
      }

      return null;
   }

   private SpvUniformBuffer getUniformBuffer(String var1) {
      for (SpvUniformBuffer var3 : this.uniformBuffers) {
         if (var3.name().equals(var1)) {
            return var3;
         }
      }

      return null;
   }

   public static IntermediaryShaderModule createFromSpirv(String var0, ByteBuffer var1) throws ShaderCompileException {
      ArrayList var2 = new ArrayList();
      ArrayList var3 = new ArrayList();
      ArrayList var4 = new ArrayList();
      ArrayList var5 = new ArrayList();
      MemoryStack var6 = MemoryStack.stackPush();

      try {
         PointerBuffer var7 = var6.callocPointer(1);
         IntBuffer var8 = var6.callocInt(1);
         throwIfError(Spvc.spvc_context_create(var7), "Couldn't create spvc context");
         long var9 = var7.get(0);

         try {
            throwIfError(Spvc.spvc_context_parse_spirv(var9, var1.asIntBuffer(), var1.remaining() / 4, var7), "Couldn't parse spirv");
            long var11 = var7.get(0);
            throwIfError(Spvc.spvc_context_create_compiler(var9, 0, var11, 1, var7), "Couldn't create compiler");
            long var13 = var7.get(0);
            throwIfError(Spvc.spvc_compiler_create_shader_resources(var13, var7), "Couldn't create resource list");
            long var15 = var7.get(0);
            PointerBuffer var17 = var6.callocPointer(1);
            throwIfError(Spvc.spvc_resources_get_resource_list_for_type(var15, 1, var7, var17), "Couldn't list uniform buffers");
            long var18 = var7.get(0);
            long var20 = var17.get(0);
            Buffer var22 = SpvcReflectedResource.create(var18, (int)var20);

            for (int var23 = 0; var23 < var20; var23++) {
               SpvcReflectedResource var24 = (SpvcReflectedResource)var22.get(var23);
               String var25 = var24.nameString();
               int var26 = getDecorationOffset(var13, var24, 33, var8);
               var2.add(new SpvUniformBuffer(var25, var26));
            }

            throwIfError(Spvc.spvc_resources_get_resource_list_for_type(var15, 7, var7, var17), "Couldn't list sampled images");
            var18 = var7.get(0);
            var20 = var17.get(0);
            var22 = SpvcReflectedResource.create(var18, (int)var20);

            for (int var48 = 0; var48 < var20; var48++) {
               SpvcReflectedResource var51 = (SpvcReflectedResource)var22.get(var48);
               String var54 = var51.nameString();
               int var57 = getDecorationOffset(var13, var51, 33, var8);
               long var27 = Spvc.spvc_compiler_get_type_handle(var13, var51.type_id());
               int var29 = Spvc.spvc_type_get_image_dimension(var27);
               var3.add(new SpvSampler(var54, var57, var29));
            }

            throwIfError(Spvc.spvc_resources_get_resource_list_for_type(var15, 4, var7, var17), "Couldn't list output variables");
            var18 = var7.get(0);
            var20 = var17.get(0);
            var22 = SpvcReflectedResource.create(var18, (int)var20);

            for (int var49 = 0; var49 < var20; var49++) {
               SpvcReflectedResource var52 = (SpvcReflectedResource)var22.get(var49);
               String var55 = var52.nameString();
               int var58 = getDecorationOffset(var13, var52, 30, var8);
               var4.add(new SpvVariable(var55, var58));
            }

            throwIfError(Spvc.spvc_resources_get_resource_list_for_type(var15, 3, var7, var17), "Couldn't list input variables");
            var18 = var7.get(0);
            var20 = var17.get(0);
            var22 = SpvcReflectedResource.create(var18, (int)var20);

            for (int var50 = 0; var50 < var20; var50++) {
               SpvcReflectedResource var53 = (SpvcReflectedResource)var22.get(var50);
               String var56 = var53.nameString();
               int var59 = getDecorationOffset(var13, var53, 30, var8);
               var5.add(new SpvVariable(var56, var59));
            }
         } finally {
            Spvc.spvc_context_destroy(var9);
         }
      } catch (Throwable var36) {
         if (var6 != null) {
            try {
               var6.close();
            } catch (Throwable var34) {
               var36.addSuppressed(var34);
            }
         }

         throw var36;
      }

      if (var6 != null) {
         var6.close();
      }

      IntBuffer var37 = var1.asIntBuffer();

      for (int var38 = 0; var38 < var4.size(); var38++) {
         var37.put(((SpvVariable)var4.get(var38)).locationOffset(), var38);
      }

      return new IntermediaryShaderModule(var0, var1, var2, var3, var4, var5);
   }

   private SpvVariable getInputVariable(String var1) {
      for (SpvVariable var3 : this.inputs) {
         if (var3.name().equals(var1)) {
            return var3;
         }
      }

      return null;
   }

   private static int getDecorationOffset(long var0, SpvcReflectedResource var2, int var3, IntBuffer var4) throws ShaderCompileException {
      if (!Spvc.spvc_compiler_get_binary_offset_for_decoration(var0, var2.id(), var3, var4)) {
         throw new ShaderCompileException("Couldn't find byte offset for location decoration of " + var2.nameString());
      } else {
         return var4.get(0);
      }
   }

   private static void throwIfError(int var0, String var1) throws ShaderCompileException {
      if (var0 != 0) {
         String var2 = switch (var0) {
            case -4 -> "SPVC_ERROR_INVALID_ARGUMENT";
            case -3 -> "SPVC_ERROR_OUT_OF_MEMORY";
            case -2 -> "SPVC_ERROR_UNSUPPORTED_SPIRV";
            case -1 -> "SPVC_ERROR_INVALID_SPIRV";
            default -> Integer.toString(var0);
         };
         throw new ShaderCompileException(var1 + " (" + var2 + ")");
      }
   }

   public long createVulkanShaderModule(VulkanDevice var1) {
      b var7 = new b(true);
      var1 = var1;
      String var8 = c0.v(this);
      if (var8 != null) {
         long var9 = c0.a(var8, var1.vkDevice().address());
         if (var9 == 0L) {
            throw new IllegalStateException("Failed to create Vulkan shader module " + var8);
         }

         var7.d(var9);
      }

      if (var7.a()) {
         return (Long)var7.b();
      }

      if (this.spirv == null) {
         throw new IllegalStateException("Attempt to use invalid shader");
      }

      MemoryStack var2 = MemoryStack.stackPush();

      long var5;
      try {
         VkShaderModuleCreateInfo var3 = VkShaderModuleCreateInfo.calloc(var2).sType$Default().pCode(this.spirv);
         LongBuffer var4 = var2.callocLong(1);
         VulkanUtils.crashIfFailure(var1, VK12.vkCreateShaderModule(var1.vkDevice(), var3, null, var4), "Can't compile " + this.name);
         var1.instance().debug().setObjectName(var1.vkDevice(), 15, var4.get(0), () -> this.name);
         var5 = var4.get(0);
      } catch (Throwable var12) {
         if (var2 != null) {
            try {
               var2.close();
            } catch (Throwable var11) {
               var12.addSuppressed(var11);
            }
         }

         throw var12;
      }

      if (var2 != null) {
         var2.close();
      }

      return var5;
   }
}
