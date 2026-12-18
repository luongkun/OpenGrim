package a;

import java.util.Objects;

public record Q2(float T2, od Kj) {
   public Q2(float T2, od Kj) {
      T2 = Math.clamp(T2, 0.0F, 1.0F);
      Kj = Objects.requireNonNull(Kj, null);
      this.T2 = T2;
      this.Kj = Kj;
   }
}
