package a;

import com.mojang.blaze3d.PrimitiveTopology;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import net.minecraft.client.renderer.Sheets;
import net.minecraft.client.renderer.chunk.ChunkSectionLayer;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.rendertype.RenderSetup.TextureBinding;
import net.minecraft.client.resources.model.geometry.BakedQuad;
import net.minecraft.client.resources.model.geometry.BakedQuad.MaterialInfo;
import net.minecraft.resources.Identifier;
import org.jspecify.annotations.Nullable;

record jm(float sf, float sd, float sA, float si) {
   static jm j(od var0) {
      od var1 = var0 == null ? od.T : var0;
      return new jm(var1.W() / 255.0F, var1.Z() / 255.0F, var1.e() / 255.0F, var1.S() / 255.0F);
   }

   static jm I() {
      float[] var0 = fo.d();
      return new jm(var0[0], var0[1], var0[2], var0[3]);
   }

   int Y() {
      return od.Z(this.sf * 255.0F, this.sd * 255.0F, this.sA * 255.0F, this.si * 255.0F).m();
   }

   int o(int var1) {
      return B(var1, this.sf);
   }

   int P(int var1) {
      return B(var1, this.sd);
   }

   int z(int var1) {
      return B(var1, this.sA);
   }

   int j(int var1) {
      return B(var1, this.si);
   }

   int H(int var1) {
      return od.Z(Kf.h(var1) * this.sf, Kf.f(var1) * this.sd, Kf.M(var1) * this.sA, Kf.m(var1) * this.si).m();
   }

   int[] V(int[] var1) {
      if (var1 == null) {
         return null;
      }

      int[] var2 = (int[])var1.clone();

      for (int var3 = 0; var3 < var2.length; var3++) {
         var2[var3] = this.H(var2[var3]);
      }

      return var2;
   }

   RenderType n(RenderType var1) {
      if (!(this.si >= 0.999F)
         && var1 != null
         && !var1.hasBlending()
         && var1.format().equals(DefaultVertexFormat.ENTITY)
         && var1.primitiveTopology() == PrimitiveTopology.QUADS) {
         Identifier var2 = o(var1);
         return var2 == null ? var1 : RenderTypes.entityTranslucent(var2);
      } else {
         return var1;
      }
   }

   List<BakedQuad> E(List<BakedQuad> var1) {
      if (!(this.si >= 0.999F) && var1 != null && !var1.isEmpty()) {
         ArrayList var2 = null;

         for (int var3 = 0; var3 < var1.size(); var3++) {
            BakedQuad var4 = (BakedQuad)var1.get(var3);
            MaterialInfo var5 = var4.materialInfo();
            if (var5.itemRenderType().hasBlending()) {
               if (var2 != null) {
                  var2.add(var4);
               }
            } else {
               if (var2 == null) {
                  var2 = new ArrayList(var1.size());
                  var2.addAll(var1.subList(0, var3));
               }

               MaterialInfo var6 = new MaterialInfo(var5.sprite(), ChunkSectionLayer.TRANSLUCENT, q(var5), var5.tintIndex(), var5.shade(), var5.lightEmission());
               var2.add(
                  new BakedQuad(
                     var4.position0(),
                     var4.position1(),
                     var4.position2(),
                     var4.position3(),
                     var4.packedUV0(),
                     var4.packedUV1(),
                     var4.packedUV2(),
                     var4.packedUV3(),
                     var4.direction(),
                     var6
                  )
               );
            }
         }

         return var2 == null ? var1 : var2;
      } else {
         return var1;
      }
   }

   private static RenderType q(MaterialInfo var0) {
      return var0.sprite().atlasLocation().equals(Sheets.BLOCKS_MAPPER.sheet()) ? Sheets.translucentBlockItemSheet() : Sheets.translucentItemSheet();
   }

   private static @Nullable Identifier o(RenderType var0) {
      try {
         Map var1 = var0.state.textures;
         if (var1.get("Sampler0") instanceof TextureBinding var3) {
            return var3.location;
         }
      } catch (Throwable var4) {
      }

      return null;
   }

   private static int B(int var0, float var1) {
      return Math.round(Math.clamp(var0 * var1, 0.0F, 255.0F));
   }
}
