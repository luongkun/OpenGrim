package a;

import java.util.Objects;
import java.util.UUID;

public record RR(UUID E, String u) {
   public RR(UUID E, String u) {
      Objects.requireNonNull(E, null);
      Objects.requireNonNull(u, null);
      this.E = E;
      this.u = u;
   }
}
