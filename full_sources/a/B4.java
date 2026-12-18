package a;

import java.util.Objects;

public record B4(d1 u1) implements HH {
   public B4(d1 u1) {
      Objects.requireNonNull(u1, null);
      this.u1 = u1;
   }
}
