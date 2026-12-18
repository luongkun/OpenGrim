package a;

public record zY(int g_, int g2, double xC, double xG, double xt) {
   public zY(int g_, int g2, double xC, double xG, double xt) {
      assert xG <= xC && xC <= xt : "a column stands from " + xG + " to " + xt + ", round " + xC;
      this.g_ = g_;
      this.g2 = g2;
      this.xC = xC;
      this.xG = xG;
      this.xt = xt;
   }
}
