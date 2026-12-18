package a;

import java.util.Objects;

public record os(G4 wn) implements dm {
   public os(G4 wn) {
      Objects.requireNonNull(wn, null);
      this.wn = wn;
   }
}
