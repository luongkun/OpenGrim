package a;

import java.util.Objects;

public record sJ(pL NR, pL end) implements Qm {
   public sJ(pL NR, pL end) {
      Objects.requireNonNull(NR, null);
      Objects.requireNonNull(end, null);
      this.NR = NR;
      this.end = end;
   }
}
