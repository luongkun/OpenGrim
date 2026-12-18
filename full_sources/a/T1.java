package a;

import java.util.Objects;

public record T1(FO V0, boolean tP) implements HH {
   public T1(FO V0, boolean tP) {
      Objects.requireNonNull(V0, null);
      this.V0 = V0;
      this.tP = tP;
   }
}
