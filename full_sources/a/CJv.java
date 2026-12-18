package a;

import java.util.concurrent.CompletableFuture;
import java.util.function.Supplier;

class CJv implements jp {
   @Override
   public void execute(Runnable var1) {
      V3.p.execute(var1);
   }

   @Override
   public CompletableFuture<Void> D(Runnable var1) {
      return V3.p.submit(var1);
   }

   @Override
   public <T> CompletableFuture<T> C(Supplier<T> var1) {
      return V3.p.submit(var1);
   }

   @Override
   public void O(Runnable var1) {
      V3.p.schedule(var1);
   }

   @Override
   public boolean r() {
      return V3.p.isSameThread();
   }

   @Override
   public float x(boolean var1) {
      return V3.p.getDeltaTracker().getGameTimeDeltaPartialTick(var1);
   }
}
