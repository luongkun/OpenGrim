package a;

import java.util.Objects;

public record cA(pL iP, pL iQ, pL end) implements Qm {
   public cA(pL iP, pL iQ, pL end) {
      Objects.requireNonNull(iP, null);
      Objects.requireNonNull(iQ, null);
      Objects.requireNonNull(end, null);
      this.iP = iP;
      this.iQ = iQ;
      this.end = end;
   }
}
