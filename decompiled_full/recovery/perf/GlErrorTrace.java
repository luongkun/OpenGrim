package recovery.perf;

import java.util.concurrent.atomic.AtomicInteger;
import org.lwjgl.opengl.GL11C;
import org.lwjgl.opengl.GLDebugMessageCallback;

public final class GlErrorTrace {
   private static final AtomicInteger reports = new AtomicInteger();

   public static void report(int var0, int var1, long var2) {
      if (var0 == 1282 && reports.getAndIncrement() < 4) {
         System.err
            .println(
               "[Recovery GL trace] error="
                  + var0
                  + " currentProgram="
                  + GL11C.glGetInteger(35725)
                  + " message="
                  + GLDebugMessageCallback.getMessage(var1, var2)
            );

         for (StackTraceElement var7 : Thread.currentThread().getStackTrace()) {
            System.err.println("[Recovery GL trace]   at " + var7);
         }
      }
   }
}
