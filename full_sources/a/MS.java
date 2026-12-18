package a;

public record MS(double gR, double gY, double gd, int y3, double gT) {
   public MS(double gR, double gY, double gd, int y3, double gT) {
      if (!(gR <= 0.0) && !(gY < 0.0) && !(gd <= 0.0) && y3 >= 3 && !(gT <= 0.0)) {
         this.gR = gR;
         this.gY = gY;
         this.gd = gd;
         this.y3 = y3;
         this.gT = gT;
      } else {
         throw new IllegalArgumentException((String)null);
      }
   }
}
