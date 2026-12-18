import a.Wf;
import a.iZ;
import a.yJ;
import java.util.Arrays;
import java.util.Locale;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;
import net.minecraft.client.InactivityFpsLimit;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.ClientInput;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.player.Input;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.phys.Vec3;

public final class FrameProbe {
   private static final boolean ENABLED = Boolean.getBoolean("recovery.frameProbe");
   private static final long[] intervals = ENABLED ? new long[32768] : null;
   private static long lastFrame;
   private static int count;
   private static boolean sampling;

   private FrameProbe() {
   }

   public static void frame() {
      if (ENABLED && sampling) {
         long var0 = System.nanoTime();
         if (lastFrame != 0L && count < intervals.length) {
            intervals[count++] = var0 - lastFrame;
         }

         lastFrame = var0;
      }
   }

   public static void schedule() {
      if (ENABLED) {
         Thread.ofPlatform().daemon().name("Grim frame probe").start(() -> {
            Minecraft var0 = Minecraft.getInstance();

            try {
               for (int var1 = 0; var1 < 120 && (var0.level == null || var0.player == null); var1++) {
                  Thread.sleep(250L);
               }

               if (var0.level == null || var0.player == null) {
                  throw new IllegalStateException("Benchmark requires a local player");
               }

               boolean var32 = Boolean.getBoolean("recovery.fixedRoute");
               if (var32) {
                  waitForFlightWorld(var0);
               }

               Thread.sleep(5000L);
               Wf var2 = (Wf)LocalIntegrationChecks.field(LocalIntegrationChecks.root(), "o");
               iZ var3 = var2.G();
               boolean var4 = (Boolean)var0.options.enableVsync().get();
               int var5 = (Integer)var0.options.framerateLimit().get();
               InactivityFpsLimit var6 = (InactivityFpsLimit)var0.options.inactivityFpsLimit().get();
               onGameThread(var0, () -> {
                  var0.options.enableVsync().set(false);
                  var0.options.framerateLimit().set(260);
                  var0.options.inactivityFpsLimit().set(InactivityFpsLimit.MINIMIZED);
                  System.out.println("[Grim frames] framebuffer=" + var0.getWindow().getWidth() + "x" + var0.getWindow().getHeight());
               });

               try {
                  measure(var0, "world", 6000);
                  LocalPlayer var7 = var0.player;
                  if (var7 == null) {
                     throw new IllegalStateException("Local player is missing");
                  }

                  Vec3 var8 = var7.position();
                  ClientInput var9 = var7.input;
                  onGameThread(var0, () -> {
                     if (var32) {
                        System.out.println("[Grim frames] flight origin=" + var8 + " flying=" + var7.getAbilities().flying + " screen=" + var0.gui.screen());
                        var7.input = new FrameProbe.FlightInput();
                     }

                     var0.options.keyUp.setDown(true);
                     var0.options.keySprint.setDown(true);
                  });

                  try {
                     measure(var0, "moving", 15000);
                  } finally {
                     onGameThread(var0, () -> {
                        if (var32) {
                           var7.input = var9;
                        }

                        var0.options.keyUp.setDown(false);
                        var0.options.keySprint.setDown(false);
                        double var5x = var7.position().distanceTo(var8);
                        System.out.printf(Locale.ROOT, "[Grim frames] travelled=%.2f blocks%n", var5x);
                        if (var32 && var5x < 30.0) {
                           throw new IllegalStateException("Fixed flight was obstructed");
                        }
                     });
                  }

                  onGameThread(var0, () -> {
                     if (!yJ.Y()) {
                        throw new IllegalStateException("Cannot open Grim menu");
                     }
                  });

                  for (iZ var13 : new iZ[]{iZ.V, iZ.a, iZ.A}) {
                     onGameThread(var0, () -> var2.b(var13));
                     measure(var0, var13.name(), 6000);
                  }
               } finally {
                  onGameThread(var0, () -> {
                     var2.b(var3);
                     var0.options.enableVsync().set(var4);
                     var0.options.framerateLimit().set(var5);
                     var0.options.inactivityFpsLimit().set(var6);
                  });
               }
            } catch (Exception var30) {
               var30.printStackTrace();
            } finally {
               var0.execute(var0::stop);
            }
         });
      }
   }

   private static void waitForFlightWorld(Minecraft var0) throws Exception {
      if (Boolean.getBoolean("recovery.testWorld") && var0.getSingleplayerServer() != null) {
         for (int var1 = 0; var1 < 160; var1++) {
            CompletableFuture var2 = new CompletableFuture();
            var0.execute(() -> var2.complete(var0.gui.screen() == null && var0.player != null));
            if ((Boolean)var2.get(10L, TimeUnit.SECONDS)) {
               if (!(Math.abs(var0.player.getY() - 184.0) > 1.0) && var0.player.getAbilities().flying) {
                  return;
               }

               throw new IllegalStateException("Fixed route save was not prepared");
            }

            Thread.sleep(250L);
         }

         throw new IllegalStateException("Fixed route did not finish loading");
      } else {
         throw new IllegalStateException("Fixed route is only available in the local test world");
      }
   }

   private static void measure(Minecraft var0, String var1, int var2) throws Exception {
      Thread.sleep(1500L);
      onGameThread(var0, () -> {
         lastFrame = 0L;
         count = 0;
         sampling = true;
      });
      Thread.sleep(var2);
      onGameThread(
         var0,
         () -> {
            sampling = false;
            Arrays.sort(intervals, 0, count);
            if (count < 5) {
               throw new IllegalStateException("Insufficient frames in " + var1);
            }

            int var2x = 0;

            for (int var3 = count - 1; var3 >= 0 && intervals[var3] > 33333333L; var3--) {
               var2x++;
            }

            System.out
               .printf(
                  Locale.ROOT,
                  "[Grim frames] %s count=%d p50=%.2fms p95=%.2fms p99=%.2fms max=%.2fms over33ms=%d active=%b%n",
                  var1,
                  count,
                  percentile(0.5),
                  percentile(0.95),
                  percentile(0.99),
                  percentile(1.0),
                  var2x,
                  var0.isWindowActive()
               );
         }
      );
   }

   private static double percentile(double var0) {
      return intervals[(int)((count - 1) * var0)] / 1000000.0;
   }

   private static void onGameThread(Minecraft var0, Runnable var1) throws Exception {
      CompletableFuture var2 = new CompletableFuture();
      var0.execute(() -> {
         try {
            var1.run();
            var2.complete(null);
         } catch (Throwable var3) {
            var2.completeExceptionally(var3);
         }
      });
      var2.get(10L, TimeUnit.SECONDS);
   }

   private static final class FlightInput extends ClientInput {
      private static final Input FORWARD = new Input(true, false, false, false, false, false, true);
      private static final Vec2 VELOCITY = new Vec2(0.0F, 1.0F);

      @Override
      public void tick() {
         this.keyPresses = FORWARD;
         this.moveVector = VELOCITY;
      }
   }
}
