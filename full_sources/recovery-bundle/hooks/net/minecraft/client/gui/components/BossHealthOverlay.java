package net.minecraft.client.gui.components;

import a.Li;
import a.TV;
import a.UR;
import a._P;
import a.ia;
import b.b;
import com.google.common.collect.Maps;
import java.util.Map;
import java.util.UUID;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.BossHealthOverlay.1;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.game.ClientboundBossEventPacket;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import net.minecraft.util.profiling.Profiler;
import net.minecraft.util.profiling.ProfilerFiller;
import net.minecraft.world.BossEvent;
import net.minecraft.world.BossEvent.BossBarOverlay;

public class BossHealthOverlay {
   private static final int BAR_WIDTH = 182;
   private static final int BAR_HEIGHT = 5;
   private static final Identifier[] BAR_BACKGROUND_SPRITES = new Identifier[]{
      Identifier.withDefaultNamespace("boss_bar/pink_background"),
      Identifier.withDefaultNamespace("boss_bar/blue_background"),
      Identifier.withDefaultNamespace("boss_bar/red_background"),
      Identifier.withDefaultNamespace("boss_bar/green_background"),
      Identifier.withDefaultNamespace("boss_bar/yellow_background"),
      Identifier.withDefaultNamespace("boss_bar/purple_background"),
      Identifier.withDefaultNamespace("boss_bar/white_background")
   };
   private static final Identifier[] BAR_PROGRESS_SPRITES = new Identifier[]{
      Identifier.withDefaultNamespace("boss_bar/pink_progress"),
      Identifier.withDefaultNamespace("boss_bar/blue_progress"),
      Identifier.withDefaultNamespace("boss_bar/red_progress"),
      Identifier.withDefaultNamespace("boss_bar/green_progress"),
      Identifier.withDefaultNamespace("boss_bar/yellow_progress"),
      Identifier.withDefaultNamespace("boss_bar/purple_progress"),
      Identifier.withDefaultNamespace("boss_bar/white_progress")
   };
   private static final Identifier[] OVERLAY_BACKGROUND_SPRITES = new Identifier[]{
      Identifier.withDefaultNamespace("boss_bar/notched_6_background"),
      Identifier.withDefaultNamespace("boss_bar/notched_10_background"),
      Identifier.withDefaultNamespace("boss_bar/notched_12_background"),
      Identifier.withDefaultNamespace("boss_bar/notched_20_background")
   };
   private static final Identifier[] OVERLAY_PROGRESS_SPRITES = new Identifier[]{
      Identifier.withDefaultNamespace("boss_bar/notched_6_progress"),
      Identifier.withDefaultNamespace("boss_bar/notched_10_progress"),
      Identifier.withDefaultNamespace("boss_bar/notched_12_progress"),
      Identifier.withDefaultNamespace("boss_bar/notched_20_progress")
   };
   private final Minecraft minecraft;
   private final Map<UUID, LerpingBossEvent> events = Maps.newLinkedHashMap();

   public BossHealthOverlay(Minecraft var1) {
      this.minecraft = var1;
   }

   public void reset() {
      this.events.clear();
   }

   public void update(ClientboundBossEventPacket var1) {
      var1.dispatch(new 1(this));
   }

   public boolean shouldPlayMusic() {
      if (!this.events.isEmpty()) {
         for (BossEvent var2 : this.events.values()) {
            if (var2.shouldPlayBossMusic()) {
               return true;
            }
         }
      }

      return false;
   }

   public void extractRenderState(GuiGraphicsExtractor var1) {
      b var18 = new b(true);
      var1 = var1;
      boolean var19 = false;

      for (LerpingBossEvent var21 : this.events.values()) {
         if (TV.B(var21.getName().getString())) {
            var19 = true;
            break;
         }
      }

      UR var23 = Li.L();
      if (var19 && var23 != null && var23.M()) {
         var18.c(true);
      }

      if (!var18.a()) {
         if (!this.events.isEmpty()) {
            var1.nextStratum();
            ProfilerFiller var2 = Profiler.get();
            var2.push("bossHealth");
            int var3 = var1.guiWidth();
            byte var13 = 12;
            UR var14 = Li.L();
            float var15 = var14 == null ? 0.0F : var14.P();
            int var10000;
            if (var15 <= 0.0F) {
               var10000 = var13;
            } else {
               float var16 = ia.N().J().s() / _P.x().h();
               float var17 = var1.guiWidth() / var16;
               var10000 = var13 + (int)Math.ceil(var15 * var17);
            }

            int var4 = var10000;

            for (LerpingBossEvent var6 : this.events.values()) {
               int var7 = var3 / 2 - 91;
               int var8 = var4;
               this.extractBar(var1, var7, var8, var6);
               Component var9 = var6.getName();
               int var10 = this.minecraft.font.width(var9);
               int var11 = var3 / 2 - var10 / 2;
               int var12 = var8 - 9;
               var1.text(this.minecraft.font, var9, var11, var12, -1);
               var4 += 10 + 9;
               if (var4 >= var1.guiHeight() / 3) {
                  break;
               }
            }

            var2.pop();
         }
      }
   }

   public boolean shouldDarkenScreen() {
      if (!this.events.isEmpty()) {
         for (BossEvent var2 : this.events.values()) {
            if (var2.shouldDarkenScreen()) {
               return true;
            }
         }
      }

      return false;
   }

   public boolean shouldCreateWorldFog() {
      if (!this.events.isEmpty()) {
         for (BossEvent var2 : this.events.values()) {
            if (var2.shouldCreateWorldFog()) {
               return true;
            }
         }
      }

      return false;
   }

   private void extractBar(GuiGraphicsExtractor var1, int var2, int var3, BossEvent var4, int var5, Identifier[] var6, Identifier[] var7) {
      var1.blitSprite(RenderPipelines.GUI_TEXTURED, var6[var4.getColor().ordinal()], 182, 5, 0, 0, var2, var3, var5, 5);
      if (var4.getOverlay() != BossBarOverlay.PROGRESS) {
         var1.blitSprite(RenderPipelines.GUI_TEXTURED, var7[var4.getOverlay().ordinal() - 1], 182, 5, 0, 0, var2, var3, var5, 5);
      }
   }

   private void extractBar(GuiGraphicsExtractor var1, int var2, int var3, BossEvent var4) {
      this.extractBar(var1, var2, var3, var4, 182, BAR_BACKGROUND_SPRITES, OVERLAY_BACKGROUND_SPRITES);
      int var5 = Mth.lerpDiscrete(var4.getProgress(), 0, 182);
      if (var5 > 0) {
         this.extractBar(var1, var2, var3, var4, var5, BAR_PROGRESS_SPRITES, OVERLAY_PROGRESS_SPRITES);
      }
   }
}
