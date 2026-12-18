package a;

import java.util.Objects;

public record Bl(pL end) implements Qm {
   public Bl(pL end) {
      Objects.requireNonNull(end, null);
      this.end = end;
   }
}
