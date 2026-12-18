package a;

import net.minecraft.client.renderer.OrderedSubmitNodeCollector;
import net.minecraft.client.renderer.SubmitNodeCollector;
import org.jspecify.annotations.NonNull;

public class CJo extends CJk implements SubmitNodeCollector {
   private final SubmitNodeCollector T;

   CJo(SubmitNodeCollector var1, jm var2) {
      super(var1, var2);
      this.T = var1;
   }

   public CJo(SubmitNodeCollector var1, float var2) {
      this(var1, new jm(1.0F, 1.0F, 1.0F, Math.clamp(var2, 0.0F, 1.0F)));
   }

   public CJo(SubmitNodeCollector var1, od var2) {
      this(var1, jm.j(var2));
   }

   public @NonNull OrderedSubmitNodeCollector order(int var1) {
      return new CJk(this.T.order(var1), this.e);
   }
}
