package net.minecraft.client;

import a.aD;
import b.b;
import it.unimi.dsi.fastutil.floats.FloatUnaryOperator;

public class DeltaTracker$Timer implements DeltaTracker {
   private float deltaTicks;
   private float deltaTickResidual;
   private float realtimeDeltaTicks;
   private float pausedDeltaTickResidual;
   private long lastMs;
   private long lastUiMs;
   private final float msPerTick;
   private final FloatUnaryOperator targetMsptProvider;
   private boolean paused;
   private boolean frozen;

   public DeltaTracker$Timer(float var1, long var2, FloatUnaryOperator var4) {
      this.msPerTick = 1000.0F / var1;
      this.lastUiMs = this.lastMs = var2;
      this.targetMsptProvider = var4;
   }

   private void pause() {
      if (!this.paused) {
         this.pausedDeltaTickResidual = this.deltaTickResidual;
      }

      this.paused = true;
   }

   public int advanceGameTime(long var1) {
      this.deltaTicks = (float)(var1 - this.lastMs) / this.targetMsptProvider.apply(this.msPerTick);
      new b(false);
      float var5 = aD.g();
      if (var5 > 0.0F) {
         this.deltaTicks *= var5;
      }

      this.lastMs = var1;
      float var10001 = this.deltaTickResidual;
      float var10002 = this.deltaTicks;
      new b(false);
      var5 = aD.g();
      if (var5 > 0.0F) {
         this.deltaTicks *= var5;
      }

      this.deltaTickResidual = var10001 + var10002;
      int var3 = (int)this.deltaTickResidual;
      this.deltaTickResidual -= var3;
      return var3;
   }

   public void updateFrozenState(boolean var1) {
      this.frozen = var1;
   }

   public void advanceRealTime(long var1) {
      this.realtimeDeltaTicks = (float)(var1 - this.lastUiMs) / this.msPerTick;
      this.lastUiMs = var1;
   }

   public void updatePauseState(boolean var1) {
      if (var1) {
         this.pause();
      } else {
         this.unPause();
      }
   }

   public float getGameTimeDeltaPartialTick(boolean var1) {
      if (!var1 && this.frozen) {
         return 1.0F;
      } else {
         return this.paused ? this.pausedDeltaTickResidual : this.deltaTickResidual;
      }
   }

   private void unPause() {
      if (this.paused) {
         this.deltaTickResidual = this.pausedDeltaTickResidual;
      }

      this.paused = false;
   }

   public float getGameTimeDeltaTicks() {
      return this.deltaTicks;
   }

   public float getRealtimeDeltaTicks() {
      return this.realtimeDeltaTicks > 7.0F ? 0.5F : this.realtimeDeltaTicks;
   }
}
