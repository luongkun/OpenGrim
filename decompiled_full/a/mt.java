package a;

import java.util.Objects;

public record mt(Pg pj) {
   public mt(Pg pj) {
      Objects.requireNonNull(pj, null);
      this.pj = pj;
   }
}
