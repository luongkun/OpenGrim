package a;

import java.util.List;

public record Rr(Bd bu, List<mi> FQ) {
   public Rr(Bd bu, List<mi> FQ) {
      FQ = List.copyOf(FQ);
      this.bu = bu;
      this.FQ = FQ;
   }
}
