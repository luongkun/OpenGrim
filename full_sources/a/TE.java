package a;

import java.util.Objects;

public record TE(Zu ia, boolean nq, boolean nJ) {
   public TE(Zu ia, boolean nq, boolean nJ) {
      Objects.requireNonNull(ia, null);
      this.ia = ia;
      this.nq = nq;
      this.nJ = nJ;
   }
}
