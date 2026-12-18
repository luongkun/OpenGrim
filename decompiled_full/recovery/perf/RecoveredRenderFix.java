package recovery.perf;

import com.mojang.blaze3d.opengl.GlProgram;
import com.mojang.blaze3d.opengl.Uniform;
import com.mojang.blaze3d.opengl.Uniform.Sampler;
import com.mojang.blaze3d.opengl.Uniform.Utb;
import java.util.ArrayList;
import java.util.Map;
import java.util.Map.Entry;
import org.lwjgl.opengl.GL20C;

public final class RecoveredRenderFix {
   private RecoveredRenderFix() {
   }

   public static void repairUniforms(GlProgram var0) {
      int var1 = var0.getProgramId();
      if (var1 > 0) {
         Map var2 = var0.getUniforms();
         int var3 = 0;

         for (Entry var5 : new ArrayList(var2.entrySet())) {
            Uniform var6 = (Uniform)var5.getValue();
            if (var6 instanceof Sampler var7) {
               int var9 = GL20C.glGetUniformLocation(var1, (CharSequence)var5.getKey());
               if (var9 < 0) {
                  var2.remove(var5.getKey());
                  var3++;
               } else if (var9 != var7.location()) {
                  var2.put((String)var5.getKey(), new Sampler(var9, var7.samplerIndex()));
                  var3++;
               }
            } else if (var6 instanceof Utb var8) {
               int var10 = GL20C.glGetUniformLocation(var1, (CharSequence)var5.getKey());
               if (var10 >= 0 && var10 != var8.location()) {
                  var2.put((String)var5.getKey(), new Utb(var10, var8.samplerIndex(), var8.format(), var8.texture()));
                  var3++;
               }
            }
         }

         if (var3 > 0) {
            System.out.println("[Recovery fix] Refreshed " + var3 + " texture uniform locations for program " + var1);
         }
      }
   }
}
