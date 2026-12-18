package net.minecraft.client;

import a.Li;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.ClientClockManager.ClockInstance;
import net.minecraft.core.Holder;
import net.minecraft.util.Mth;
import net.minecraft.world.clock.ClockManager;
import net.minecraft.world.clock.ClockNetworkState;
import net.minecraft.world.clock.WorldClock;

public class ClientClockManager implements ClockManager {
   private final Map<Holder<WorldClock>, ClockInstance> clocks = new HashMap<>();
   private long lastTickGameTime;

   private ClockInstance getInstance(Holder<WorldClock> var1) {
      return this.clocks.computeIfAbsent(var1, var0 -> new ClockInstance());
   }

   public void tick(long var1) {
      long var3 = var1 - this.lastTickGameTime;
      this.lastTickGameTime = var1;

      for (ClockInstance var6 : this.clocks.values()) {
         double var7 = var6.partialTick + (double)var3 * var6.rate;
         long var9 = Mth.floor(var7);
         var6.partialTick = (float)(var7 - var9);
         var6.totalTicks += var9;
      }
   }

   public long getTotalTicks(Holder<WorldClock> var1) {
      long var2 = this.getInstance(var1).totalTicks;
      return Li.q(var1, var2);
   }

   public void handleUpdates(long var1, Map<Holder<WorldClock>, ClockNetworkState> var3) {
      this.tick(var1);
      var3.forEach((var1x, var2) -> {
         ClockInstance var3x = this.getInstance((Holder<WorldClock>)var1x);
         var3x.totalTicks = var2.totalTicks();
         var3x.partialTick = var2.partialTick();
         var3x.rate = var2.rate();
      });
   }
}
