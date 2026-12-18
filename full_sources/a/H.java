package a;

import java.util.List;
import net.minecraft.resources.Identifier;
import org.jspecify.annotations.Nullable;

record H(List<Identifier> Ei, int @Nullable [] zH) {
   Identifier t(long var1, Fx var3) {
      int var4 = !var3.l() && this.zH != null ? ES.S(var1, this.zH) : ES.v(var1, var3.s(100), this.Ei.size());
      return this.Ei.get(var4);
   }
}
