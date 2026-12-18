package a;

import java.util.List;
import java.util.Objects;

public record S4(List<Mz> as, float ti, float tC) {
   public static final S4 i = new S4(List.of(), 0.0F, 0.0F);

   public S4(List<Mz> as, float ti, float tC) {
      as = List.copyOf(Objects.requireNonNull(as, null));
      this.as = as;
      this.ti = ti;
      this.tC = tC;
   }
}
