package a;

public record mC(Pg HG, String sn) {
   public mC(Pg HG, String sn) {
      sn = sn == null ? "" : sn;
      this.HG = HG;
      this.sn = sn;
   }
}
