package a;

import java.util.List;
import java.util.Objects;

public record CFv(Wp X_, List<pr> Bb, long EO, int V1, wV h8) {
   public CFv(Wp X_, List<pr> Bb, long EO, int V1, wV h8) {
      Objects.requireNonNull(X_, null);
      Bb = List.copyOf(Objects.requireNonNull(Bb, null));
      Objects.requireNonNull(h8, null);
      this.X_ = X_;
      this.Bb = Bb;
      this.EO = EO;
      this.V1 = V1;
      this.h8 = h8;
   }
}
