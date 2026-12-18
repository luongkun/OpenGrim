package net.minecraft.client.renderer.blockentity;

import a.C03;
import a.JQ;
import b.b;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer.CrumblingOverlay;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.phys.Vec3;

public interface BlockEntityRenderer<T extends BlockEntity, S extends BlockEntityRenderState> {
   void submit(S var1, PoseStack var2, SubmitNodeCollector var3, CameraRenderState var4);

   default int getViewDistance() {
      return 64;
   }

   default boolean shouldRender(T var1, Vec3 var2) {
      b var3 = new b(true);
      var1 = var1;
      var2 = var2;
      JQ var4 = new JQ(C03.s(var1));
      var4.R();
      if (var4.w()) {
         var3.d(false);
      }

      return var3.a() ? (Boolean)var3.b() : Vec3.atCenterOf(var1.getBlockPos()).closerThan(var2, this.getViewDistance());
   }

   default void extractRenderState(T var1, S var2, float var3, Vec3 var4, CrumblingOverlay var5) {
      BlockEntityRenderState.extractBase(var1, var2, var5);
   }

   S createRenderState();

   default boolean shouldRenderOffScreen() {
      return false;
   }
}
