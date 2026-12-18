package a;

import java.util.List;

public record K4(List<mz> Hj, mz lQ, la iL, c5 Mg) {
   public K4(List<mz> Hj, mz lQ, la iL, c5 Mg) {
      Hj = List.copyOf(Hj);
      this.Hj = Hj;
      this.lQ = lQ;
      this.iL = iL;
      this.Mg = Mg;
   }

   public int f() {
      return Math.max(this.Hj.size() - 1, 0);
   }

   public boolean l() {
      return this.Mg == c5.A;
   }

   public boolean Z() {
      return this.Mg == c5.O;
   }
}
