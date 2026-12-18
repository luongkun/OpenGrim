package net.minecraft.client.renderer.special;

import a.RW;
import a.U0;
import a._P;
import b.b;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Transformation;
import java.util.Objects;
import java.util.function.Consumer;
import net.minecraft.client.model.object.equipment.ShieldModel;
import net.minecraft.client.renderer.Sheets;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.blockentity.BannerRenderer;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.resources.model.sprite.SpriteGetter;
import net.minecraft.client.resources.model.sprite.SpriteId;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.core.component.DataComponents;
import net.minecraft.util.Unit;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BannerPatternLayers;
import org.joml.Vector3f;
import org.joml.Vector3fc;

public class ShieldSpecialRenderer implements SpecialModelRenderer<DataComponentMap> {
   public static final Transformation DEFAULT_TRANSFORMATION = new Transformation(null, null, new Vector3f(1.0F, -1.0F, -1.0F), null);
   private final SpriteGetter sprites;
   private final ShieldModel model;

   public ShieldSpecialRenderer(SpriteGetter var1, ShieldModel var2) {
      this.sprites = var1;
      this.model = var2;
   }

   public void submit(DataComponentMap var1, PoseStack var2, SubmitNodeCollector var3, int var4, int var5, boolean var6, int var7) {
      BannerPatternLayers var8 = var1 != null
         ? (BannerPatternLayers)var1.getOrDefault(DataComponents.BANNER_PATTERNS, BannerPatternLayers.EMPTY)
         : BannerPatternLayers.EMPTY;
      DyeColor var9 = var1 != null ? (DyeColor)var1.get(DataComponents.BASE_COLOR) : null;
      boolean var10 = !var8.layers().isEmpty() || var9 != null;
      SpriteId var11 = var10 ? Sheets.SHIELD_BASE : Sheets.SHIELD_BASE_NO_PATTERN;
      var3.submitModel(this.model, Unit.INSTANCE, var2, var4, var5, -1, var11, this.sprites, var7, null);
      if (var10) {
         BannerRenderer.submitPatterns(
            this.sprites, var2, var3, var4, var5, this.model, Unit.INSTANCE, false, Objects.requireNonNullElse(var9, DyeColor.WHITE), var8, null
         );
      }

      if (var6) {
         var3.order(var8.layers().size() + 1)
            .submitModel(this.model, Unit.INSTANCE, var2, RenderTypes.entityGlint(), var4, var5, -1, this.sprites.get(var11), 0, null);
      }

      b var12 = new b(false);
      var1 = var1;
      var2 = var2;
      var3 = var3;
      U0 var13 = _P.H(U0.class);
      if (var13 != null && var13.L()) {
         RW.l(this.model, var2, var3, var4, var5, var13);
      }

      if (!var12.a()) {
         ;
      }
   }

   public void getExtents(Consumer<Vector3fc> var1) {
      PoseStack var2 = new PoseStack();
      this.model.root().getExtentsForGui(var2, var1);
   }

   public DataComponentMap extractArgument(ItemStack var1) {
      return var1.immutableComponents();
   }
}
