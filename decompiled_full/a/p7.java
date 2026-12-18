package a;

import java.util.Objects;

public record p7(CNv h, D7 H, double I, PE z) {
   public p7(CNv h, D7 H, double I, PE z) {
      Objects.requireNonNull(h, null);
      Objects.requireNonNull(H, null);
      Objects.requireNonNull(z, null);
      this.h = h;
      this.H = H;
      this.I = I;
      this.z = z;
   }
}
