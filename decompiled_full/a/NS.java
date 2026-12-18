package a;

import java.util.Objects;
import java.util.function.DoubleSupplier;

public record NS(String BU, BV Zw, DoubleSupplier E1) {
   public NS(String BU, BV Zw, DoubleSupplier E1) {
      Objects.requireNonNull(BU, null);
      Objects.requireNonNull(Zw, null);
      Objects.requireNonNull(E1, null);
      this.BU = BU;
      this.Zw = Zw;
      this.E1 = E1;
   }
}
