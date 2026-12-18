package a;

import java.util.Objects;

public record Bh<S>(String Ag, S ad) {
   public Bh(String Ag, S ad) {
      Objects.requireNonNull(Ag, null);
      Objects.requireNonNull(ad, (String)null);
      this.Ag = Ag;
      this.ad = (S)ad;
   }
}
