package a;

import java.util.function.Supplier;
import net.minecraft.client.renderer.OrderedSubmitNodeCollector;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.SubmitNodeStorage;
import org.jspecify.annotations.NonNull;

class Mn extends Mw implements SubmitNodeCollector {
   private final Supplier<SubmitNodeStorage> Y;

   Mn(Supplier<SubmitNodeStorage> var1, boolean var2) {
      super(var2);
      this.Y = var1;
   }

   @Override
   OrderedSubmitNodeCollector A(Object[] var1) {
      return (OrderedSubmitNodeCollector)this.Y.get();
   }

   public @NonNull OrderedSubmitNodeCollector order(int var1) {
      return new M5(this.Y.get().order(var1), this.Q);
   }
}
