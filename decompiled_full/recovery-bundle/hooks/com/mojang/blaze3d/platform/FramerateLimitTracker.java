package com.mojang.blaze3d.platform;

import a.Q8;
import com.mojang.blaze3d.platform.FramerateLimitTracker.FramerateThrottleReason;
import net.minecraft.client.InactivityFpsLimit;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Options;
import net.minecraft.util.Util;

public class FramerateLimitTracker {
   private static final int OUT_OF_LEVEL_MENU_LIMIT = 60;
   private static final int ICONIFIED_WINDOW_LIMIT = 10;
   private static final int AFK_LIMIT = 30;
   private static final int LONG_AFK_LIMIT = 10;
   private static final long AFK_THRESHOLD_MS = 60000L;
   private static final long LONG_AFK_THRESHOLD_MS = 600000L;
   private final Options options;
   private final Minecraft minecraft;
   private int framerateLimit;
   private long latestInputTime;

   public FramerateLimitTracker(Options var1, Minecraft var2) {
      this.options = var1;
      this.minecraft = var2;
      this.framerateLimit = (Integer)var1.framerateLimit().get();
   }

   public void setFramerateLimit(int var1) {
      this.framerateLimit = var1;
   }

   public boolean isHeavilyThrottled() {
      FramerateThrottleReason var1 = this.getThrottleReason();
      return var1 == FramerateThrottleReason.WINDOW_ICONIFIED || var1 == FramerateThrottleReason.LONG_AFK;
   }

   // $VF: Unable to simplify switch-on-enum, as the enum class was not able to be found.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public int getFramerateLimit() {
      int var1 = switch (this.getThrottleReason().ordinal()) {
         case 0 -> this.framerateLimit;
         case 1 -> 10;
         case 2 -> 10;
         case 3 -> Math.min(this.framerateLimit, 30);
         case 4 -> 60;
         default -> throw new MatchException(null, null);
      };
      int var3;
      if (this.getThrottleReason() == FramerateThrottleReason.OUT_OF_LEVEL_MENU
         && this.minecraft.gui.overlay() == null
         && this.minecraft.gui.screen() instanceof Q8) {
         int var2 = this.minecraft.getWindow().getRefreshRate();
         var3 = var2 <= 0 ? var1 : Math.min(this.framerateLimit, Math.min(var2, 259));
      } else {
         var3 = var1;
      }

      return var3;
   }

   public void onInputReceived() {
      this.latestInputTime = Util.getMillis();
   }

   public FramerateThrottleReason getThrottleReason() {
      InactivityFpsLimit var1 = (InactivityFpsLimit)this.options.inactivityFpsLimit().get();
      if (this.minecraft.getWindow().isIconified()) {
         return FramerateThrottleReason.WINDOW_ICONIFIED;
      }

      if (var1 == InactivityFpsLimit.AFK) {
         long var2 = Util.getMillis() - this.latestInputTime;
         if (var2 > 600000L) {
            return FramerateThrottleReason.LONG_AFK;
         }

         if (var2 > 60000L) {
            return FramerateThrottleReason.SHORT_AFK;
         }
      }

      return this.minecraft.level != null || this.minecraft.gui.screen() == null && this.minecraft.gui.overlay() == null
         ? FramerateThrottleReason.NONE
         : FramerateThrottleReason.OUT_OF_LEVEL_MENU;
   }
}
