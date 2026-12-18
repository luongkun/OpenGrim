package a;

import java.util.List;

public record bj(List<HS> ir, int Y3) {
   public bj(List<HS> ir, int Y3) {
      ir = List.copyOf(ir);
      this.ir = ir;
      this.Y3 = Y3;
   }
}
