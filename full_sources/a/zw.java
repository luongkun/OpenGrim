package a;

import java.util.Map;
import java.util.Objects;

public record zw(wX k3, double ym, double yC, Map<CNM, Integer> PN) {
   public zw(wX k3, double ym, double yC, Map<CNM, Integer> PN) {
      Objects.requireNonNull(k3, null);
      PN = Map.copyOf(Objects.requireNonNull(PN, null));
      this.k3 = k3;
      this.ym = ym;
      this.yC = yC;
      this.PN = PN;
   }

   public int d(CNM var1) {
      return this.PN.getOrDefault(var1, 0);
   }
}
