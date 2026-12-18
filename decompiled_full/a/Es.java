package a;

import java.util.List;

public record Es(List<pL> yT, boolean tp) {
   public Es(List<pL> yT, boolean tp) {
      yT = List.copyOf(yT);
      if (yT.size() < 2) {
         yT.size();
         throw new IllegalArgumentException((String)null);
      }

      this.yT = yT;
      this.tp = tp;
   }
}
